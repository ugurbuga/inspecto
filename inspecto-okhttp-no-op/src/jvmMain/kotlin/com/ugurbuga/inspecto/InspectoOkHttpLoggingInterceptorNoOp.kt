package com.ugurbuga.inspecto

import okhttp3.Interceptor
import okhttp3.Response

class InspectoOkHttpLoggingInterceptor : Interceptor {
    override fun intercept(chain: Interceptor.Chain): Response = chain.proceed(chain.request())
}
