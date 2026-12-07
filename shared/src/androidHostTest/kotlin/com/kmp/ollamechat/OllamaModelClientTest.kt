package com.kmp.ollamechat

import com.kmp.ollamechat.network.client.OllamaModelClient
import io.ktor.client.HttpClient
import kotlinx.coroutines.runBlocking
import kotlin.test.Test
import kotlin.test.assertTrue

class OllamaModelClientTest {
    @Test
    fun serverDownReturnsFailureNotThrow() = runBlocking {
        val client = HttpClient()
        try {
            val modelClient = OllamaModelClient(client)

            // Connection refused on port 1 simulates a local Ollama server that is not running.
            val result = modelClient.getModelsTag("http://127.0.0.1:1")

            assertTrue(result.isFailure)
        } finally {
            client.close()
        }
    }
}
