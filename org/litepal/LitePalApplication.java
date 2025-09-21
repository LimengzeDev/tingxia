package org.litepal;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import org.litepal.exceptions.GlobalException;

public class LitePalApplication extends Application {
   public static Context sContext;
   public static Handler sHandler = new Handler(Looper.getMainLooper());

   public LitePalApplication() {
      sContext = this;
   }

   public static Context getContext() {
      Context var0 = sContext;
      if (var0 != null) {
         return var0;
      } else {
         throw new GlobalException(
            "Application context is null. Maybe you neither configured your application name with \"org.litepal.LitePalApplication\" in your AndroidManifest.xml, nor called LitePal.initialize(Context) method."
         );
      }
   }
}
