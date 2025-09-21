package com.alibaba.fastjson.support.spring;

import com.alibaba.fastjson.JSONPObject;
import com.alibaba.fastjson.support.spring.annotation.ResponseJSONP;
import com.alibaba.fastjson.util.IOUtils;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.core.MethodParameter;
import org.springframework.core.annotation.Order;
import org.springframework.http.MediaType;
import org.springframework.http.converter.HttpMessageConverter;
import org.springframework.http.server.ServerHttpRequest;
import org.springframework.http.server.ServerHttpResponse;
import org.springframework.http.server.ServletServerHttpRequest;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.servlet.mvc.method.annotation.ResponseBodyAdvice;

@Order(Integer.MIN_VALUE)
@ControllerAdvice
public class JSONPResponseBodyAdvice implements ResponseBodyAdvice<Object> {
   public final Log logger = LogFactory.getLog(this.getClass());

   public Object beforeBodyWrite(
      Object var1, MethodParameter var2, MediaType var3, Class<? extends HttpMessageConverter<?>> var4, ServerHttpRequest var5, ServerHttpResponse var6
   ) {
      ResponseJSONP var7 = (ResponseJSONP)var2.getMethodAnnotation(ResponseJSONP.class);
      ResponseJSONP var9 = var7;
      if (var7 == null) {
         var9 = var2.getContainingClass().getAnnotation(ResponseJSONP.class);
      }

      String var13 = ((ServletServerHttpRequest)var5).getServletRequest().getParameter(var9.callback());
      String var10 = var13;
      if (!IOUtils.isValidJsonpQueryParam(var13)) {
         if (this.logger.isDebugEnabled()) {
            Log var8 = this.logger;
            StringBuilder var11 = new StringBuilder();
            var11.append("Invalid jsonp parameter value:");
            var11.append(var13);
            var8.debug(var11.toString());
         }

         var10 = null;
      }

      JSONPObject var12 = new JSONPObject(var10);
      var12.addParameter(var1);
      this.beforeBodyWriteInternal(var12, var3, var2, var5, var6);
      return var12;
   }

   public void beforeBodyWriteInternal(JSONPObject var1, MediaType var2, MethodParameter var3, ServerHttpRequest var4, ServerHttpResponse var5) {
   }

   protected MediaType getContentType(MediaType var1, ServerHttpRequest var2, ServerHttpResponse var3) {
      return FastJsonHttpMessageConverter.APPLICATION_JAVASCRIPT;
   }

   public boolean supports(MethodParameter var1, Class<? extends HttpMessageConverter<?>> var2) {
      boolean var3;
      if (!FastJsonHttpMessageConverter.class.isAssignableFrom(var2)
         || !var1.getContainingClass().isAnnotationPresent(ResponseJSONP.class) && !var1.hasMethodAnnotation(ResponseJSONP.class)) {
         var3 = false;
      } else {
         var3 = true;
      }

      return var3;
   }
}
