package com.luck.picture.lib.utils;

import android.content.Context;
import android.net.Uri;
import com.luck.picture.lib.basic.PictureContentResolver;
import com.luck.picture.lib.config.PictureMimeType;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;

public class SandboxTransformUtils {
   public static String copyPathToSandbox(Context var0, String var1, String var2) {
      return copyPathToSandbox(var0, var1, var2, "");
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public static String copyPathToSandbox(Context var0, String var1, String var2, String var3) {
      Exception var10000;
      label39: {
         label33: {
            try {
               var2 = PictureFileUtils.createFilePath(var0, "", var2, var3);
               if (PictureMimeType.isContent(var1)) {
                  var8 = PictureContentResolver.getContentResolverOpenInputStream(var0, Uri.parse(var1));
                  break label33;
               }
            } catch (Exception var7) {
               var10000 = var7;
               boolean var10001 = false;
               break label39;
            }

            try {
               var8 = new FileInputStream(var1);
            } catch (Exception var6) {
               var10000 = var6;
               boolean var12 = false;
               break label39;
            }
         }

         try {
            FileOutputStream var10 = new FileOutputStream(var2);
            boolean var4 = PictureFileUtils.writeFileFromIS((InputStream)var8, var10);
            return var4 ? var2 : null;
         } catch (Exception var5) {
            var10000 = var5;
            boolean var13 = false;
         }
      }

      Exception var9 = var10000;
      var9.printStackTrace();
      return null;
   }
}
