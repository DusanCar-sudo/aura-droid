package dev.aura.auradroid.ui.screens.chat

import kotlinx.coroutines.CompletableDeferred

/** One chat turn. Desktop may supply a final replacement for streamed text. */
internal class LiveReply {
    private val chunks = StringBuilder()
    private val result = CompletableDeferred<String>()

    fun append(text: String) {
        if (!result.isCompleted) chunks.append(text)
    }

    fun finish(summary: String? = null) {
        result.complete(summary?.takeIf { it.isNotBlank() } ?: chunks.toString())
    }

    suspend fun await(): String = result.await()
}
