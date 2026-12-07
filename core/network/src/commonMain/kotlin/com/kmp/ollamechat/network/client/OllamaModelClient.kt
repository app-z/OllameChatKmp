package com.kmp.ollamechat.network.client

import com.kmp.ollamechat.network.client.model.OllamaModelDto
import com.kmp.ollamechat.network.client.model.OllamaTagsResponseDto
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.statement.HttpResponse
import io.ktor.http.ContentType
import io.ktor.http.contentType
import io.ktor.http.isSuccess
import kotlinx.coroutines.CancellationException
import kotlinx.io.IOException

class OllamaModelClient(
    private val httpClient: HttpClient
) {
    suspend fun getModelsTag(serverUrl: String) : Result<List<OllamaModelDto>> {
        return try {
            val response : HttpResponse = httpClient.get("${serverUrl}/api/tags") {
                contentType(ContentType.Application.Json)
            }
            if (response.status.isSuccess()) {
                Result.success(response.body<OllamaTagsResponseDto>().models)
            } else {
                Result.failure(IOException("Ollama returned ${response.status}"))
            }
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            Result.failure(e) // Network error, and other
        }
    }
}
