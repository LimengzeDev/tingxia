package com.alibaba.fastjson.support.spring;

import com.alibaba.fastjson.support.spring.annotation.FastJsonFilter;
import com.alibaba.fastjson.support.spring.annotation.FastJsonView;
import org.springframework.core.MethodParameter;
import org.springframework.core.annotation.Order;
import org.springframework.http.MediaType;
import org.springframework.http.converter.HttpMessageConverter;
import org.springframework.http.server.ServerHttpRequest;
import org.springframework.http.server.ServerHttpResponse;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.servlet.mvc.method.annotation.ResponseBodyAdvice;

@Order
@ControllerAdvice
public class FastJsonViewResponseBodyAdvice implements ResponseBodyAdvice<Object> {
   private FastJsonContainer getOrCreateContainer(Object var1) {
      if (var1 instanceof FastJsonContainer) {
         var1 = var1;
      } else {
         var1 = new FastJsonContainer(var1);
      }

      return var1;
   }

   public FastJsonContainer beforeBodyWrite(
      Object var1, MethodParameter var2, MediaType var3, Class<? extends HttpMessageConverter<?>> var4, ServerHttpRequest var5, ServerHttpResponse var6
   ) {
      var1 = this.getOrCreateContainer(var1);
      this.beforeBodyWriteInternal(var1, var3, var2, var5, var6);
      return var1;
   }

   protected void beforeBodyWriteInternal(FastJsonContainer var1, MediaType var2, MethodParameter var3, ServerHttpRequest var4, ServerHttpResponse var5) {
      FastJsonView var8 = (FastJsonView)var3.getMethodAnnotation(FastJsonView.class);
      FastJsonFilter[] var10 = var8.include();
      FastJsonFilter[] var9 = var8.exclude();
      PropertyPreFilters var12 = new PropertyPreFilters();

      for (FastJsonFilter var13 : var10) {
         var12.addFilter(var13.clazz(), var13.props());
      }

      for (FastJsonFilter var11 : var9) {
         var12.addFilter(var11.clazz()).addExcludes(var11.props());
      }

      var1.setFilters(var12);
   }

   public boolean supports(MethodParameter var1, Class<? extends HttpMessageConverter<?>> var2) {
      boolean var3;
      if (FastJsonHttpMessageConverter.class.isAssignableFrom(var2) && var1.hasMethodAnnotation(FastJsonView.class)) {
         var3 = true;
      } else {
         var3 = false;
      }

      return var3;
   }
}
