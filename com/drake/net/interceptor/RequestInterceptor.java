package com.drake.net.interceptor

import com.drake.net.request.BaseRequest

interface RequestInterceptor {
   public abstract fun interceptor(request: BaseRequest) {
   }
}
