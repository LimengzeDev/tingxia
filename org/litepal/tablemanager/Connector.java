package org.litepal.tablemanager;

import android.database.sqlite.SQLiteDatabase;
import android.os.Environment;
import android.text.TextUtils;
import java.io.File;
import org.litepal.LitePalApplication;
import org.litepal.parser.LitePalAttr;

public class Connector {
   private static LitePalOpenHelper mLitePalHelper;

   private static LitePalOpenHelper buildConnection() {
      LitePalAttr var2 = LitePalAttr.getInstance();
      var2.checkSelfValid();
      if (mLitePalHelper == null) {
         String var1 = var2.getDbName();
         String var4;
         if ("external".equalsIgnoreCase(var2.getStorage())) {
            StringBuilder var0 = new StringBuilder();
            var0.append(LitePalApplication.getContext().getExternalFilesDir(""));
            var0.append("/databases/");
            var0.append(var1);
            var4 = var0.toString();
         } else {
            var4 = var1;
            if (!"internal".equalsIgnoreCase(var2.getStorage())) {
               var4 = var1;
               if (!TextUtils.isEmpty(var2.getStorage())) {
                  StringBuilder var5 = new StringBuilder();
                  var5.append(Environment.getExternalStorageDirectory().getPath());
                  var5.append("/");
                  var5.append(var2.getStorage());
                  var4 = var5.toString().replace("//", "/");
                  File var3 = new File(var4);
                  if (!var3.exists()) {
                     var3.mkdirs();
                  }

                  StringBuilder var7 = new StringBuilder();
                  var7.append(var4);
                  var7.append("/");
                  var7.append(var1);
                  var4 = var7.toString();
               }
            }
         }

         mLitePalHelper = new LitePalOpenHelper(var4, var2.getVersion());
      }

      return mLitePalHelper;
   }

   public static void clearLitePalOpenHelperInstance() {
      LitePalOpenHelper var0 = mLitePalHelper;
      if (var0 != null) {
         var0.getWritableDatabase().close();
         mLitePalHelper = null;
      }
   }

   public static SQLiteDatabase getDatabase() {
      return getWritableDatabase();
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static SQLiteDatabase getWritableDatabase() {
      Class<Connector> var0 = Connector.class;
      synchronized (var0){} // $VF: monitorenter 

      SQLiteDatabase var1;
      try {
         var1 = buildConnection().getWritableDatabase();
      } finally {
         // $VF: monitorexit
      }

      return var1;
   }
}
