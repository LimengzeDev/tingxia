package com.alibaba.fastjson.support.spring;

import java.util.regex.Pattern;
import javax.servlet.http.HttpServletRequest;
import org.springframework.core.MethodParameter;
import org.springframework.core.annotation.Order;
import org.springframework.http.MediaType;
import org.springframework.http.converter.HttpMessageConverter;
import org.springframework.http.server.ServerHttpRequest;
import org.springframework.http.server.ServerHttpResponse;
import org.springframework.http.server.ServletServerHttpRequest;
import org.springframework.util.Assert;
import org.springframework.util.ObjectUtils;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.servlet.mvc.method.annotation.ResponseBodyAdvice;

@Deprecated
@Order(Integer.MIN_VALUE)
@ControllerAdvice
public class FastJsonpResponseBodyAdvice implements ResponseBodyAdvice<Object> {
   private static final Pattern CALLBACK_PARAM_PATTERN = Pattern.compile("[0-9A-Za-z_\\.]*");
   public static final String[] DEFAULT_JSONP_QUERY_PARAM_NAMES = new String[]{"callback", "jsonp"};
   private final String[] jsonpQueryParamNames;

   public FastJsonpResponseBodyAdvice() {
      this.jsonpQueryParamNames = DEFAULT_JSONP_QUERY_PARAM_NAMES;
   }

   public FastJsonpResponseBodyAdvice(String... var1) {
      Assert.isTrue(ObjectUtils.isEmpty(var1) ^ true, "At least one query param name is required");
      this.jsonpQueryParamNames = var1;
   }

   public Object beforeBodyWrite(
      Object var1, MethodParameter var2, MediaType var3, Class<? extends HttpMessageConverter<?>> var4, ServerHttpRequest var5, ServerHttpResponse var6
   ) {
      var1 = this.getOrCreateContainer(var1);
      this.beforeBodyWriteInternal(var1, var3, var2, var5, var6);
      return var1;
   }

   public void beforeBodyWriteInternal(MappingFastJsonValue var1, MediaType var2, MethodParameter var3, ServerHttpRequest var4, ServerHttpResponse var5) {
      HttpServletRequest var10 = ((ServletServerHttpRequest)var4).getServletRequest();
      String[] var9 = this.jsonpQueryParamNames;
      int var7 = var9.length;

      for (int var6 = 0; var6 < var7; var6++) {
         String var8 = var10.getParameter(var9[var6]);
         if (var8 != null && this.isValidJsonpQueryParam(var8)) {
            var1.setJsonpFunction(var8);
            break;
         }
      }
   }

   protected MediaType getContentType(MediaType var1, ServerHttpRequest var2, ServerHttpResponse var3) {
      return new MediaType("application", "javascript");
   }

   protected MappingFastJsonValue getOrCreateContainer(Object var1) {
      if (var1 instanceof MappingFastJsonValue) {
         var1 = var1;
      } else {
         var1 = new MappingFastJsonValue(var1);
      }

      return var1;
   }

   protected boolean isValidJsonpQueryParam(String var1) {
      return CALLBACK_PARAM_PATTERN.matcher(var1).matches();
   }

   public boolean supports(MethodParameter var1, Class<? extends HttpMessageConverter<?>> var2) {
      return FastJsonHttpMessageConverter.class.isAssignableFrom(var2);
   }
}
