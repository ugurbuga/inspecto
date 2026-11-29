package com.ugurbuga.inspecto

import androidx.compose.runtime.Composable
import androidx.compose.ui.text.font.FontFamily
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

object InspectoTag {
    const val HTTP = "HTTP"
    const val KTOR = "Ktor"
    const val OKHTTP = "OkHttp"
    const val GRAPHQL = "GraphQL"
    const val NSURLSESSION = "NSURLSession"
}

data class InspectoLogEntry(
    val id: Long = 0L,
    val url: String = "",
    val method: String = "",
    val statusCode: Int = 0,
    val durationMs: Long = 0L,
    val timestampMs: Long = 0L,
    val requestHeaders: Map<String, String> = emptyMap(),
    val requestQueryParams: Map<String, String> = emptyMap(),
    val requestBody: String? = null,
    val responseHeaders: Map<String, String> = emptyMap(),
    val responseBody: String? = null,
    val tag: String = InspectoTag.HTTP
) {
    val isSuccess: Boolean get() = statusCode in 200..299
    val isError: Boolean get() = statusCode >= 400 || statusCode == 0
    val responseSizeByte: Long get() = responseBody?.length?.toLong() ?: 0L
}

object Inspecto {
    val logs: StateFlow<List<InspectoLogEntry>> = MutableStateFlow<List<InspectoLogEntry>>(emptyList()).asStateFlow()

    fun launch() {}
    fun dismiss() {}
    fun clear() {}
    fun addLog(
        url: String,
        method: String,
        statusCode: Int,
        durationMs: Long,
        requestHeaders: Map<String, String> = emptyMap(),
        requestQueryParams: Map<String, String> = emptyMap(),
        requestBody: String? = null,
        responseHeaders: Map<String, String> = emptyMap(),
        responseBody: String? = null,
        tag: String = InspectoTag.HTTP
    ) {}
}

@Composable
fun InspectoOverlay(
    fontFamily: FontFamily? = null,
    content: @Composable () -> Unit
) {
    content()
}
