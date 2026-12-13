package dev.aura.auradroid.ui.screens.chat

import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Test

class LiveReplyTest {
    @Test fun streamedReplyIsSpokenOnce() = runBlocking {
        val reply = LiveReply()
        reply.append("Hello ")
        reply.append("world")
        reply.finish(" ")
        reply.append("extra")
        reply.finish("duplicate")
        assertEquals("Hello world", reply.await())
    }

    @Test fun desktopFinalReplacesStream() = runBlocking {
        val reply = LiveReply()
        reply.append("draft")
        reply.finish("final")
        assertEquals("final", reply.await())
    }
}
