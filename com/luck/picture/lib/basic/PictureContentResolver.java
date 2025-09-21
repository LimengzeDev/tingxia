package com.luck.picture.lib.basic;

import android.content.Context;
import android.net.Uri;
import java.io.InputStream;
import java.io.OutputStream;

public final class PictureContentResolver {
   public static InputStream getContentResolverOpenInputStream(Context var0, Uri var1) {
      try {
         return var0.getContentResolver().openInputStream(var1);
      } catch (Exception var2) {
         var2.printStackTrace();
         return null;
      }
   }

   public static OutputStream getContentResolverOpenOutputStream(Context var0, Uri var1) {
      try {
         return var0.getContentResolver().openOutputStream(var1);
      } catch (Exception var2) {
         var2.printStackTrace();
         return null;
      }
   }
}
