package com.drake.net.exception

import okhttp3.Request

open class HttpFailureException(request: Request, message: String?, cause: Throwable?) : NetException(var1, var2, var3) {
}
