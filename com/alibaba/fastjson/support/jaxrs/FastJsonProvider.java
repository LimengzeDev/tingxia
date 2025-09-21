package com.alibaba.fastjson.support.jaxrs;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.serializer.SerializeFilter;
import com.alibaba.fastjson.serializer.SerializerFeature;
import com.alibaba.fastjson.support.config.FastJsonConfig;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.Reader;
import java.io.Writer;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import javax.ws.rs.Consumes;
import javax.ws.rs.Produces;
import javax.ws.rs.WebApplicationException;
import javax.ws.rs.core.Context;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.MultivaluedMap;
import javax.ws.rs.core.Response;
import javax.ws.rs.core.StreamingOutput;
import javax.ws.rs.ext.ContextResolver;
import javax.ws.rs.ext.MessageBodyReader;
import javax.ws.rs.ext.MessageBodyWriter;
import javax.ws.rs.ext.Provider;
import javax.ws.rs.ext.Providers;

@Consumes({"*/*"})
@Produces({"*/*"})
@Provider
public class FastJsonProvider implements MessageBodyReader<Object>, MessageBodyWriter<Object> {
   public static final Class<?>[] DEFAULT_UNREADABLES = new Class[]{InputStream.class, Reader.class};
   public static final Class<?>[] DEFAULT_UNWRITABLES = new Class[]{InputStream.class, OutputStream.class, Writer.class, StreamingOutput.class, Response.class};
   @Deprecated
   protected Charset charset = Charset.forName("UTF-8");
   private Class<?>[] clazzes;
   @Deprecated
   protected String dateFormat;
   private FastJsonConfig fastJsonConfig;
   @Deprecated
   protected SerializerFeature[] features = new SerializerFeature[0];
   @Deprecated
   protected SerializeFilter[] filters = new SerializeFilter[0];
   private boolean pretty;
   @Context
   protected Providers providers;

   public FastJsonProvider() {
      this.fastJsonConfig = new FastJsonConfig();
      this.clazzes = null;
   }

   @Deprecated
   public FastJsonProvider(String var1) {
      FastJsonConfig var2 = new FastJsonConfig();
      this.fastJsonConfig = var2;
      this.clazzes = null;
      var2.setCharset(Charset.forName(var1));
   }

   public FastJsonProvider(Class<?>[] var1) {
      this.fastJsonConfig = new FastJsonConfig();
      this.clazzes = null;
      this.clazzes = var1;
   }

   @Deprecated
   public Charset getCharset() {
      return this.fastJsonConfig.getCharset();
   }

   @Deprecated
   public String getDateFormat() {
      return this.fastJsonConfig.getDateFormat();
   }

   public FastJsonConfig getFastJsonConfig() {
      return this.fastJsonConfig;
   }

   @Deprecated
   public SerializerFeature[] getFeatures() {
      return this.fastJsonConfig.getSerializerFeatures();
   }

   @Deprecated
   public SerializeFilter[] getFilters() {
      return this.fastJsonConfig.getSerializeFilters();
   }

   public long getSize(Object var1, Class<?> var2, Type var3, Annotation[] var4, MediaType var5) {
      return -1L;
   }

   protected boolean hasMatchingMediaType(MediaType var1) {
      boolean var3 = true;
      boolean var2 = var3;
      if (var1 != null) {
         String var4 = var1.getSubtype();
         var2 = var3;
         if (!"json".equalsIgnoreCase(var4)) {
            var2 = var3;
            if (!var4.endsWith("+json")) {
               var2 = var3;
               if (!"javascript".equals(var4)) {
                  var2 = var3;
                  if (!"x-javascript".equals(var4)) {
                     var2 = var3;
                     if (!"x-json".equals(var4)) {
                        var2 = var3;
                        if (!"x-www-form-urlencoded".equalsIgnoreCase(var4)) {
                           if (var4.endsWith("x-www-form-urlencoded")) {
                              var2 = var3;
                           } else {
                              var2 = false;
                           }
                        }
                     }
                  }
               }
            }
         }
      }

      return var2;
   }

   protected boolean isAssignableFrom(Class<?> var1, Class<?>[] var2) {
      if (var1 == null) {
         return false;
      } else {
         int var4 = var2.length;

         for (int var3 = 0; var3 < var4; var3++) {
            if (var2[var3].isAssignableFrom(var1)) {
               return false;
            }
         }

         return true;
      }
   }

   public boolean isReadable(Class<?> var1, Type var2, Annotation[] var3, MediaType var4) {
      if (!this.hasMatchingMediaType(var4)) {
         return false;
      } else {
         return !this.isAssignableFrom(var1, DEFAULT_UNREADABLES) ? false : this.isValidType(var1, var3);
      }
   }

   protected boolean isValidType(Class<?> var1, Annotation[] var2) {
      if (var1 == null) {
         return false;
      } else {
         Class[] var5 = this.clazzes;
         if (var5 != null) {
            int var4 = var5.length;

            for (int var3 = 0; var3 < var4; var3++) {
               if (var5[var3] == var1) {
                  return true;
               }
            }

            return false;
         } else {
            return true;
         }
      }
   }

   public boolean isWriteable(Class<?> var1, Type var2, Annotation[] var3, MediaType var4) {
      if (!this.hasMatchingMediaType(var4)) {
         return false;
      } else {
         return !this.isAssignableFrom(var1, DEFAULT_UNWRITABLES) ? false : this.isValidType(var1, var3);
      }
   }

   protected FastJsonConfig locateConfigProvider(Class<?> var1, MediaType var2) {
      Providers var3 = this.providers;
      if (var3 != null) {
         ContextResolver var5 = var3.getContextResolver(FastJsonConfig.class, var2);
         ContextResolver var4 = var5;
         if (var5 == null) {
            var4 = this.providers.getContextResolver(FastJsonConfig.class, null);
         }

         if (var4 != null) {
            return (FastJsonConfig)var4.getContext(var1);
         }
      }

      return this.fastJsonConfig;
   }

   public Object readFrom(Class<Object> var1, Type var2, Annotation[] var3, MediaType var4, MultivaluedMap<String, String> var5, InputStream var6) throws IOException, WebApplicationException {
      try {
         FastJsonConfig var8 = this.locateConfigProvider(var1, var4);
         return JSON.parseObject(var6, var8.getCharset(), var2, var8.getParserConfig(), var8.getParseProcess(), JSON.DEFAULT_PARSER_FEATURE, var8.getFeatures());
      } catch (JSONException var7) {
         throw new WebApplicationException(var7);
      }
   }

   @Deprecated
   public void setCharset(Charset var1) {
      this.fastJsonConfig.setCharset(var1);
   }

   @Deprecated
   public void setDateFormat(String var1) {
      this.fastJsonConfig.setDateFormat(var1);
   }

   public void setFastJsonConfig(FastJsonConfig var1) {
      this.fastJsonConfig = var1;
   }

   @Deprecated
   public void setFeatures(SerializerFeature... var1) {
      this.fastJsonConfig.setSerializerFeatures(var1);
   }

   @Deprecated
   public void setFilters(SerializeFilter... var1) {
      this.fastJsonConfig.setSerializeFilters(var1);
   }

   public FastJsonProvider setPretty(boolean var1) {
      this.pretty = var1;
      return this;
   }

   public void writeTo(Object var1, Class<?> var2, Type var3, Annotation[] var4, MediaType var5, MultivaluedMap<String, Object> var6, OutputStream var7) throws IOException, WebApplicationException {
      FastJsonConfig var11 = this.locateConfigProvider(var2, var5);
      SerializerFeature[] var9 = var11.getSerializerFeatures();
      if (this.pretty) {
         SerializerFeature[] var10;
         if (var9 == null) {
            var10 = new SerializerFeature[]{SerializerFeature.PrettyFormat};
         } else {
            ArrayList var12 = new ArrayList<>(Arrays.asList(var9));
            var12.add(SerializerFeature.PrettyFormat);
            var10 = var12.toArray(var9);
         }

         var11.setSerializerFeatures(var10);
      }

      try {
         JSON.writeJSONStringWithFastJsonConfig(
            var7,
            var11.getCharset(),
            var1,
            var11.getSerializeConfig(),
            var11.getSerializeFilters(),
            var11.getDateFormat(),
            JSON.DEFAULT_GENERATE_FEATURE,
            var11.getSerializerFeatures()
         );
         var7.flush();
      } catch (JSONException var8) {
         throw new WebApplicationException(var8);
      }
   }
}
