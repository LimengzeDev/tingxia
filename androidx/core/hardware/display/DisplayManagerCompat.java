package androidx.core.hardware.display;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Build.VERSION;
import android.view.Display;
import android.view.WindowManager;
import java.util.WeakHashMap;

public final class DisplayManagerCompat {
   public static final String DISPLAY_CATEGORY_PRESENTATION = "android.hardware.display.category.PRESENTATION";
   private static final WeakHashMap<Context, DisplayManagerCompat> sInstances = new WeakHashMap<>();
   private final Context mContext;

   private DisplayManagerCompat(Context var1) {
      this.mContext = var1;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static DisplayManagerCompat getInstance(Context var0) {
      WeakHashMap var3 = sInstances;
      synchronized (var3){} // $VF: monitorenter 

      Throwable var10000;
      label128: {
         DisplayManagerCompat var2;
         try {
            var2 = (DisplayManagerCompat)var3.get(var0);
         } catch (Throwable var23) {
            var10000 = var23;
            boolean var10001 = false;
            break label128;
         }

         DisplayManagerCompat var1 = var2;
         if (var2 == null) {
            try {
               var1 = new DisplayManagerCompat(var0);
               var3.put(var0, var1);
            } catch (Throwable var22) {
               var10000 = var22;
               boolean var25 = false;
               break label128;
            }
         }

         label117:
         try {
            // $VF: monitorexit
            return var1;
         } catch (Throwable var21) {
            var10000 = var21;
            boolean var26 = false;
            break label117;
         }
      }

      while (true) {
         Throwable var24 = var10000;

         try {
            // $VF: monitorexit
            throw var24;
         } catch (Throwable var20) {
            var10000 = var20;
            boolean var27 = false;
            continue;
         }
      }
   }

   public Display getDisplay(int var1) {
      if (VERSION.SDK_INT >= 17) {
         return ((DisplayManager)this.mContext.getSystemService("display")).getDisplay(var1);
      } else {
         Display var2 = ((WindowManager)this.mContext.getSystemService("window")).getDefaultDisplay();
         return var2.getDisplayId() == var1 ? var2 : null;
      }
   }

   public Display[] getDisplays() {
      return VERSION.SDK_INT >= 17
         ? ((DisplayManager)this.mContext.getSystemService("display")).getDisplays()
         : new Display[]{((WindowManager)this.mContext.getSystemService("window")).getDefaultDisplay()};
   }

   public Display[] getDisplays(String var1) {
      if (VERSION.SDK_INT >= 17) {
         return ((DisplayManager)this.mContext.getSystemService("display")).getDisplays(var1);
      } else {
         return var1 == null ? new Display[0] : new Display[]{((WindowManager)this.mContext.getSystemService("window")).getDefaultDisplay()};
      }
   }
}
