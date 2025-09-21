package com.airbnb.lottie.network;

import com.airbnb.lottie.utils.Logger;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;

public class DefaultLottieFetchResult implements LottieFetchResult {
   private final HttpURLConnection connection;

   public DefaultLottieFetchResult(HttpURLConnection var1) {
      this.connection = var1;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private String getErrorFromConnection(HttpURLConnection var1) throws IOException {
      BufferedReader var16 = new BufferedReader(new InputStreamReader(var1.getErrorStream()));
      StringBuilder var2 = new StringBuilder();

      while (true) {
         Throwable var10000;
         label94: {
            String var3;
            try {
               var3 = var16.readLine();
            } catch (Throwable var15) {
               var10000 = var15;
               boolean var10001 = false;
               break label94;
            }

            if (var3 == null) {
               try {
                  var16.close();
               } catch (Exception var13) {
               }

               return var2.toString();
            }

            label82:
            try {
               var2.append(var3);
               var2.append('\n');
               continue;
            } catch (Throwable var14) {
               var10000 = var14;
               boolean var18 = false;
               break label82;
            }
         }

         Throwable var17 = var10000;

         try {
            var16.close();
         } catch (Exception var12) {
         }

         throw var17;
      }
   }

   @Override
   public InputStream bodyByteStream() throws IOException {
      return this.connection.getInputStream();
   }

   @Override
   public void close() {
      this.connection.disconnect();
   }

   @Override
   public String contentType() {
      return this.connection.getContentType();
   }

   @Override
   public String error() {
      try {
         if (!this.isSuccessful()) {
            StringBuilder var3 = new StringBuilder();
            var3.append("Unable to fetch ");
            var3.append(this.connection.getURL());
            var3.append(". Failed with ");
            var3.append(this.connection.getResponseCode());
            var3.append("\n");
            var3.append(this.getErrorFromConnection(this.connection));
            return var3.toString();
         }
      } catch (IOException var2) {
         Logger.warning("get error failed ", var2);
         return var2.getMessage();
      }

      return null;
   }

   @Override
   public boolean isSuccessful() {
      boolean var2 = false;

      int var1;
      try {
         var1 = this.connection.getResponseCode() / 100;
      } catch (IOException var4) {
         return var2;
      }

      if (var1 == 2) {
         var2 = true;
      }

      return var2;
   }
}
