package com.oxygen.weather.timeline.data.scenepack

import java.io.File
import java.io.FileInputStream
import java.io.IOException
import java.nio.charset.StandardCharsets
import java.security.MessageDigest

/** Shared OX-54 identity calculation for validated bytes and persisted resources. */
internal object ScenePackContentIdentity {
    private val DOMAIN = "oxygen-scene-pack-content-v1\u0000".toByteArray(StandardCharsets.UTF_8)
    private const val MANIFEST_PATH = "manifest.json"
    private const val STREAM_BUFFER_BYTES = 16_384

    fun calculateFromBytes(manifestBytes: ByteArray, resourcesByPath: Map<String, ByteArray>): String {
        val members = (listOf(Member(MANIFEST_PATH, manifestBytes.size.toLong(), manifestBytes = manifestBytes)) +
            resourcesByPath.map { (path, bytes) -> Member(path, bytes.size.toLong(), manifestBytes = bytes) })
            .sortedWith { left, right -> compareUtf8(left.path, right.path) }

        val digest = MessageDigest.getInstance("SHA-256")
        digest.update(DOMAIN)
        digest.update(unsignedIntBytes(members.size.toLong()))
        members.forEach { member ->
            updateMemberHeader(digest, member.path, member.size)
            digest.update(member.manifestBytes!!)
        }
        return "sha256:${digest.digest().toLowerHex()}"
    }

    @Throws(IOException::class)
    fun calculateFromFiles(manifestBytes: ByteArray, resourcesByPath: Map<String, File>): String {
        val members = (listOf(Member(MANIFEST_PATH, manifestBytes.size.toLong(), manifestBytes = manifestBytes)) +
            resourcesByPath.map { (path, file) ->
                val length = file.length()
                if (length < 0L || !file.isFile) throw IOException("Stored resource is not a regular file")
                Member(path, length, file = file)
            }).sortedWith { left, right -> compareUtf8(left.path, right.path) }

        val digest = MessageDigest.getInstance("SHA-256")
        digest.update(DOMAIN)
        digest.update(unsignedIntBytes(members.size.toLong()))
        val buffer = ByteArray(STREAM_BUFFER_BYTES)
        members.forEach { member ->
            updateMemberHeader(digest, member.path, member.size)
            val bytes = member.manifestBytes
            if (bytes != null) {
                digest.update(bytes)
            } else {
                var remaining = member.size
                FileInputStream(member.file!!).use { input ->
                    while (remaining > 0L) {
                        val count = input.read(buffer, 0, minOf(buffer.size.toLong(), remaining).toInt())
                        if (count < 0) throw IOException("Stored resource changed while computing content identity")
                        digest.update(buffer, 0, count)
                        remaining -= count
                    }
                    if (input.read() != -1) throw IOException("Stored resource grew while computing content identity")
                }
            }
        }
        return "sha256:${digest.digest().toLowerHex()}"
    }

    private fun updateMemberHeader(digest: MessageDigest, path: String, size: Long) {
        val pathBytes = path.toByteArray(StandardCharsets.UTF_8)
        digest.update(unsignedIntBytes(pathBytes.size.toLong()))
        digest.update(pathBytes)
        digest.update(unsignedLongBytes(size))
    }

    private fun compareUtf8(left: String, right: String): Int {
        val leftBytes = left.toByteArray(StandardCharsets.UTF_8)
        val rightBytes = right.toByteArray(StandardCharsets.UTF_8)
        for (index in 0 until minOf(leftBytes.size, rightBytes.size)) {
            val comparison = (leftBytes[index].toInt() and 0xff).compareTo(rightBytes[index].toInt() and 0xff)
            if (comparison != 0) return comparison
        }
        return leftBytes.size.compareTo(rightBytes.size)
    }

    private fun unsignedIntBytes(value: Long): ByteArray = ByteArray(4) { index ->
        (value ushr (24 - index * 8)).toByte()
    }

    private fun unsignedLongBytes(value: Long): ByteArray = ByteArray(8) { index ->
        (value ushr (56 - index * 8)).toByte()
    }

    private fun ByteArray.toLowerHex(): String = joinToString("") { byte -> "%02x".format(byte.toInt() and 0xff) }

    private data class Member(
        val path: String,
        val size: Long,
        val manifestBytes: ByteArray? = null,
        val file: File? = null,
    )
}
