package com.ugurbuga.inspecto

import kotlinx.cinterop.BetaInteropApi
import kotlinx.cinterop.ExperimentalForeignApi
import platform.Foundation.*
import platform.darwin.NSObject

@OptIn(ExperimentalForeignApi::class, BetaInteropApi::class)
fun NSURLSession.dataTaskWithRequestAndLog(
    request: NSURLRequest,
    onComplete: (NSData?, NSURLResponse?, NSError?) -> Unit
): NSURLSessionDataTask = dataTaskWithRequest(request, onComplete)

@OptIn(ExperimentalForeignApi::class, BetaInteropApi::class)
class InspectoURLSessionDataDelegate(
    delegate: NSURLSessionDataDelegateProtocol? = null
) : NSObject(), NSURLSessionDataDelegateProtocol
