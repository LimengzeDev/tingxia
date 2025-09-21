package androidx.appcompat.widget;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.content.res.Resources.Theme;
import android.os.Build.VERSION;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

public class TintContextWrapper extends ContextWrapper {
   private static final Object CACHE_LOCK = new Object();
   private static ArrayList<WeakReference<TintContextWrapper>> sCache;
   private final Resources mResources;
   private final Theme mTheme;

   private TintContextWrapper(Context var1) {
      super(var1);
      if (VectorEnabledTintResources.shouldBeUsed()) {
         VectorEnabledTintResources var2 = new VectorEnabledTintResources(this, var1.getResources());
         this.mResources = var2;
         Theme var3 = var2.newTheme();
         this.mTheme = var3;
         var3.setTo(var1.getTheme());
      } else {
         this.mResources = new TintResources(this, var1.getResources());
         this.mTheme = null;
      }
   }

   private static boolean shouldWrap(Context var0) {
      boolean var3 = var0 instanceof TintContextWrapper;
      boolean var2 = false;
      boolean var1 = var2;
      if (!var3) {
         var1 = var2;
         if (!(var0.getResources() instanceof TintResources)) {
            if (var0.getResources() instanceof VectorEnabledTintResources) {
               var1 = var2;
            } else {
               if (VERSION.SDK_INT >= 21 && !VectorEnabledTintResources.shouldBeUsed()) {
                  return var2;
               }

               var1 = true;
            }
         }
      }

      return var1;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static Context wrap(Context var0) {
      if (shouldWrap(var0)) {
         Object var3 = CACHE_LOCK;
         synchronized (var3){} // $VF: monitorenter 

         Throwable var10000;
         label833: {
            ArrayList var2;
            try {
               var2 = sCache;
            } catch (Throwable var160) {
               var10000 = var160;
               boolean var10001 = false;
               break label833;
            }

            if (var2 == null) {
               try {
                  var2 = new ArrayList();
                  sCache = var2;
               } catch (Throwable var158) {
                  var10000 = var158;
                  boolean var169 = false;
                  break label833;
               }
            } else {
               int var1;
               try {
                  var1 = var2.size() - 1;
               } catch (Throwable var157) {
                  var10000 = var157;
                  boolean var170 = false;
                  break label833;
               }

               for (; var1 >= 0; var1--) {
                  try {
                     var165 = sCache.get(var1);
                  } catch (Throwable var156) {
                     var10000 = var156;
                     boolean var171 = false;
                     break label833;
                  }

                  if (var165 != null) {
                     try {
                        if (var165.get() != null) {
                           continue;
                        }
                     } catch (Throwable var159) {
                        var10000 = var159;
                        boolean var172 = false;
                        break label833;
                     }
                  }

                  try {
                     sCache.remove(var1);
                  } catch (Throwable var155) {
                     var10000 = var155;
                     boolean var173 = false;
                     break label833;
                  }
               }

               try {
                  var1 = sCache.size() - 1;
               } catch (Throwable var154) {
                  var10000 = var154;
                  boolean var174 = false;
                  break label833;
               }

               for (; var1 >= 0; var1--) {
                  try {
                     var166 = sCache.get(var1);
                  } catch (Throwable var153) {
                     var10000 = var153;
                     boolean var175 = false;
                     break label833;
                  }

                  TintContextWrapper var167;
                  if (var166 != null) {
                     try {
                        var167 = (TintContextWrapper)var166.get();
                     } catch (Throwable var152) {
                        var10000 = var152;
                        boolean var176 = false;
                        break label833;
                     }
                  } else {
                     var167 = null;
                  }

                  if (var167 != null) {
                     try {
                        if (var167.getBaseContext() == var0) {
                           // $VF: monitorexit
                           return var167;
                        }
                     } catch (Throwable var151) {
                        var10000 = var151;
                        boolean var177 = false;
                        break label833;
                     }
                  }
               }
            }

            label788:
            try {
               TintContextWrapper var168 = new TintContextWrapper(var0);
               ArrayList var162 = sCache;
               WeakReference var4 = new WeakReference<>(var168);
               var162.add(var4);
               // $VF: monitorexit
               return var168;
            } catch (Throwable var150) {
               var10000 = var150;
               boolean var178 = false;
               break label788;
            }
         }

         while (true) {
            Throwable var161 = var10000;

            try {
               // $VF: monitorexit
               throw var161;
            } catch (Throwable var149) {
               var10000 = var149;
               boolean var179 = false;
               continue;
            }
         }
      } else {
         return var0;
      }
   }

   public AssetManager getAssets() {
      return this.mResources.getAssets();
   }

   public Resources getResources() {
      return this.mResources;
   }

   public Theme getTheme() {
      Theme var2 = this.mTheme;
      Theme var1 = var2;
      if (var2 == null) {
         var1 = super.getTheme();
      }

      return var1;
   }

   public void setTheme(int var1) {
      Theme var2 = this.mTheme;
      if (var2 == null) {
         super.setTheme(var1);
      } else {
         var2.applyStyle(var1, true);
      }
   }
}
