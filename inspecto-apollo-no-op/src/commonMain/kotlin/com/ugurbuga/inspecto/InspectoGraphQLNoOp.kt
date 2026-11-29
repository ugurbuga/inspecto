package com.ugurbuga.inspecto

internal object InspectoGraphQL {
    fun logOperation(
        operationName: String,
        operationType: String = "QUERY",
        endpointUrl: String,
        queryDocument: String? = null,
        queryVariables: String? = null,
        responseDataBody: String? = null,
        statusCode: Int = 200,
        durationMs: Long = 0L,
        isError: Boolean = false
    ) {}
}
