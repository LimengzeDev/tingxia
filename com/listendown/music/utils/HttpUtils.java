package com.listendown.music.utils;

import com.nmmedit.protect.NativeUtil;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.zip.GZIPInputStream;

public class HttpUtils {
   private static Map<String, String> cookiesMap = new HashMap<>();

   static {
      NativeUtil.classes2Init0(161);
   }

   public static native String Get(String var0);

   public static native String Get(String var0, List<String> var1);

   public static native HttpUtils.Response GetToResponse(String var0);

   public static native String Post(String var0, String var1);

   public static native String Post(String var0, String var1, Map<String, String> var2);

   public static native String Post2(String var0, String var1);

   private static native void buildCookie(HttpURLConnection var0);

   private static native void getCookie(HttpURLConnection var0);

   public static class Request {
      public static final String WWW_ENCODE = "application/x-www-form-urlencoded";
      public static final String WWW_ENCODE_utf_8 = "application/x-www-form-urlencoded; charset=UTF-8";
      private byte[] contents;
      private Map<String, String> header;
      private String method = "GET";
      private String url;

      static {
         NativeUtil.classes2Init0(923);
      }

      public Request() {
         this.contents = new byte[0];
         this.header = new HashMap<>();
      }

      public native HttpUtils.Request contentByte(byte[] var1);

      public native HttpUtils.Request contentString(String var1);

      public native HttpUtils.Response exec();

      public native HttpUtils.Request get();

      public native HttpUtils.Request header(String var1, String var2);

      public native HttpUtils.Request header(Map<String, String> var1);

      public native HttpUtils.Request post();

      public native HttpUtils.Request url(String var1);
   }

   public static class Response {
      private HttpUtils.Response.Body body;
      public int code = 200;
      private HttpUtils.Response.Header header;
      public String message = "";

      static {
         NativeUtil.classes2Init0(623);
      }

      private Response(Exception var1) {
         this.code = -1;
         this.message = var1.getMessage();
         this.body = new HttpUtils.Response.Body(var1);
         this.header = new HttpUtils.Response.Header(var1);
      }

      private Response(HttpURLConnection var1) throws IOException {
         this.code = var1.getResponseCode();
         this.message = var1.getResponseMessage();
         this.body = new HttpUtils.Response.Body(var1);
         this.header = new HttpUtils.Response.Header(var1);
      }

      public native HttpUtils.Response.Body body();

      public native int code();

      public native HttpUtils.Response.Header header();

      public native String message();

      public static class Body {
         private byte[] bytes;
         private String string;

         static {
            NativeUtil.classes2Init0(258);
         }

         private Body(Exception var1) {
            var1.printStackTrace();
            this.bytes = var1.toString().getBytes();
            this.string = var1.toString();
         }

         private Body(HttpURLConnection var1) throws IOException {
            if (var1.getHeaderFields().get("Content-Encoding") != null && var1.getHeaderFields().get("Content-Encoding").get(0).equals("gzip")) {
               InputStream var3;
               if (var1.getResponseCode() == 200) {
                  var3 = var1.getInputStream();
               } else {
                  var3 = var1.getErrorStream();
               }

               this.bytes = this.readIO(new GZIPInputStream(var3));
            } else {
               InputStream var2;
               if (var1.getResponseCode() == 200) {
                  var2 = var1.getInputStream();
               } else {
                  var2 = var1.getErrorStream();
               }

               this.bytes = this.readIO(var2);
            }

            this.string = new String(this.bytes);
         }

         private native byte[] readIO(InputStream var1) throws IOException;

         public native byte[] bytes();

         public native String string();

         public native String string(String var1) throws UnsupportedEncodingException;
      }

      public static class Header {
         public List<String> cookies;
         public Map<String, List<String>> header;

         static {
            NativeUtil.classes2Init0(36);
         }

         private Header(Exception var1) {
            this.header = new HashMap<>();
            this.cookies = new ArrayList<>();
         }

         private Header(HttpURLConnection var1) throws IOException {
            Map var2 = var1.getHeaderFields();
            this.header = var2;
            this.cookies = (List<String>)var2.get("Set-Cookie");
         }

         public native List<String> cookies();

         public native List<String> header(String var1);

         public native Map<String, List<String>> header();
      }
   }
}
