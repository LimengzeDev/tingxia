package com.drake.net.exception

import okhttp3.Request

class NetSocketTimeoutException(request: Request, message: String?, cause: Throwable?) : HttpFailureException(var1, var2, var3) {
}
