package androidx.core.content.res;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.content.res.Resources.NotFoundException;
import android.content.res.Resources.Theme;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Build.VERSION;
import android.util.Log;
import android.util.SparseArray;
import android.util.TypedValue;
import androidx.core.graphics.TypefaceCompat;
import androidx.core.util.ObjectsCompat;
import androidx.core.util.Preconditions;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.WeakHashMap;
import org.xmlpull.v1.XmlPullParserException;

public final class ResourcesCompat {
   public static final int ID_NULL = 0;
   private static final String TAG = "ResourcesCompat";
   private static final Object sColorStateCacheLock = new Object();
   private static final WeakHashMap<ResourcesCompat.ColorStateListCacheKey, SparseArray<ResourcesCompat.ColorStateListCacheEntry>> sColorStateCaches = new WeakHashMap<>(
      0
   );
   private static final ThreadLocal<TypedValue> sTempTypedValue = new ThreadLocal<>();

   private ResourcesCompat() {
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static void addColorStateListToCache(ResourcesCompat.ColorStateListCacheKey var0, int var1, ColorStateList var2) {
      Object var5 = sColorStateCacheLock;
      synchronized (var5){} // $VF: monitorenter 

      Throwable var10000;
      label128: {
         SparseArray var4;
         WeakHashMap var6;
         try {
            var6 = sColorStateCaches;
            var4 = (SparseArray)var6.get(var0);
         } catch (Throwable var26) {
            var10000 = var26;
            boolean var10001 = false;
            break label128;
         }

         SparseArray var3 = var4;
         if (var4 == null) {
            try {
               var3 = new SparseArray();
               var6.put(var0, var3);
            } catch (Throwable var25) {
               var10000 = var25;
               boolean var29 = false;
               break label128;
            }
         }

         label117:
         try {
            ResourcesCompat.ColorStateListCacheEntry var28 = new ResourcesCompat.ColorStateListCacheEntry(var2, var0.mResources.getConfiguration());
            var3.append(var1, var28);
            // $VF: monitorexit
            return;
         } catch (Throwable var24) {
            var10000 = var24;
            boolean var30 = false;
            break label117;
         }
      }

      while (true) {
         Throwable var27 = var10000;

         try {
            // $VF: monitorexit
            throw var27;
         } catch (Throwable var23) {
            var10000 = var23;
            boolean var31 = false;
            continue;
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static ColorStateList getCachedColorStateList(ResourcesCompat.ColorStateListCacheKey var0, int var1) {
      Object var2 = sColorStateCacheLock;
      synchronized (var2){} // $VF: monitorenter 

      Throwable var10000;
      label290: {
         SparseArray var3;
         try {
            var3 = sColorStateCaches.get(var0);
         } catch (Throwable var44) {
            var10000 = var44;
            boolean var10001 = false;
            break label290;
         }

         label272:
         if (var3 != null) {
            ResourcesCompat.ColorStateListCacheEntry var4;
            try {
               if (var3.size() <= 0) {
                  break label272;
               }

               var4 = (ResourcesCompat.ColorStateListCacheEntry)var3.get(var1);
            } catch (Throwable var45) {
               var10000 = var45;
               boolean var49 = false;
               break label290;
            }

            if (var4 != null) {
               try {
                  if (var4.mConfiguration.equals(var0.mResources.getConfiguration())) {
                     ColorStateList var47 = var4.mValue;
                     // $VF: monitorexit
                     return var47;
                  }
               } catch (Throwable var46) {
                  var10000 = var46;
                  boolean var50 = false;
                  break label290;
               }

               try {
                  var3.remove(var1);
               } catch (Throwable var43) {
                  var10000 = var43;
                  boolean var51 = false;
                  break label290;
               }
            }
         }

         label261:
         try {
            // $VF: monitorexit
            return null;
         } catch (Throwable var42) {
            var10000 = var42;
            boolean var52 = false;
            break label261;
         }
      }

      while (true) {
         Throwable var48 = var10000;

         try {
            // $VF: monitorexit
            throw var48;
         } catch (Throwable var41) {
            var10000 = var41;
            boolean var53 = false;
            continue;
         }
      }
   }

   public static Typeface getCachedFont(Context var0, int var1) throws NotFoundException {
      return var0.isRestricted() ? null : loadFont(var0, var1, new TypedValue(), 0, null, null, false, true);
   }

   public static int getColor(Resources var0, int var1, Theme var2) throws NotFoundException {
      return VERSION.SDK_INT >= 23 ? var0.getColor(var1, var2) : var0.getColor(var1);
   }

   public static ColorStateList getColorStateList(Resources var0, int var1, Theme var2) throws NotFoundException {
      ResourcesCompat.ColorStateListCacheKey var3 = new ResourcesCompat.ColorStateListCacheKey(var0, var2);
      ColorStateList var4 = getCachedColorStateList(var3, var1);
      if (var4 != null) {
         return var4;
      } else {
         var4 = inflateColorStateList(var0, var1, var2);
         if (var4 != null) {
            addColorStateListToCache(var3, var1, var4);
            return var4;
         } else {
            return VERSION.SDK_INT >= 23 ? ResourcesCompat.Api23Impl.getColorStateList(var0, var1, var2) : var0.getColorStateList(var1);
         }
      }
   }

   public static Drawable getDrawable(Resources var0, int var1, Theme var2) throws NotFoundException {
      return VERSION.SDK_INT >= 21 ? var0.getDrawable(var1, var2) : var0.getDrawable(var1);
   }

   public static Drawable getDrawableForDensity(Resources var0, int var1, int var2, Theme var3) throws NotFoundException {
      if (VERSION.SDK_INT >= 21) {
         return var0.getDrawableForDensity(var1, var2, var3);
      } else {
         return VERSION.SDK_INT >= 15 ? var0.getDrawableForDensity(var1, var2) : var0.getDrawable(var1);
      }
   }

   public static float getFloat(Resources var0, int var1) {
      if (VERSION.SDK_INT >= 29) {
         return ResourcesCompat.ImplApi29.getFloat(var0, var1);
      } else {
         TypedValue var2 = getTypedValue();
         var0.getValue(var1, var2, true);
         if (var2.type == 4) {
            return var2.getFloat();
         } else {
            StringBuilder var3 = new StringBuilder();
            var3.append("Resource ID #0x");
            var3.append(Integer.toHexString(var1));
            var3.append(" type #0x");
            var3.append(Integer.toHexString(var2.type));
            var3.append(" is not valid");
            throw new NotFoundException(var3.toString());
         }
      }
   }

   public static Typeface getFont(Context var0, int var1) throws NotFoundException {
      return var0.isRestricted() ? null : loadFont(var0, var1, new TypedValue(), 0, null, null, false, false);
   }

   public static Typeface getFont(Context var0, int var1, TypedValue var2, int var3, ResourcesCompat.FontCallback var4) throws NotFoundException {
      return var0.isRestricted() ? null : loadFont(var0, var1, var2, var3, var4, null, true, false);
   }

   public static void getFont(Context var0, int var1, ResourcesCompat.FontCallback var2, Handler var3) throws NotFoundException {
      Preconditions.checkNotNull(var2);
      if (var0.isRestricted()) {
         var2.callbackFailAsync(-4, var3);
      } else {
         loadFont(var0, var1, new TypedValue(), 0, var2, var3, false, false);
      }
   }

   private static TypedValue getTypedValue() {
      ThreadLocal var2 = sTempTypedValue;
      TypedValue var1 = (TypedValue)var2.get();
      TypedValue var0 = var1;
      if (var1 == null) {
         var0 = new TypedValue();
         var2.set(var0);
      }

      return var0;
   }

   private static ColorStateList inflateColorStateList(Resources var0, int var1, Theme var2) {
      if (isColorInt(var0, var1)) {
         return null;
      } else {
         XmlResourceParser var3 = var0.getXml(var1);

         try {
            return ColorStateListInflaterCompat.createFromXml(var0, var3, var2);
         } catch (Exception var4) {
            Log.w("ResourcesCompat", "Failed to inflate ColorStateList, leaving it to the framework", var4);
            return null;
         }
      }
   }

   private static boolean isColorInt(Resources var0, int var1) {
      TypedValue var3 = getTypedValue();
      boolean var2 = true;
      var0.getValue(var1, var3, true);
      if (var3.type < 28 || var3.type > 31) {
         var2 = false;
      }

      return var2;
   }

   private static Typeface loadFont(
      Context var0, int var1, TypedValue var2, int var3, ResourcesCompat.FontCallback var4, Handler var5, boolean var6, boolean var7
   ) {
      Resources var8 = var0.getResources();
      var8.getValue(var1, var2, true);
      Typeface var9 = loadFont(var0, var8, var2, var1, var3, var4, var5, var6, var7);
      if (var9 == null && var4 == null && !var7) {
         StringBuilder var10 = new StringBuilder();
         var10.append("Font resource ID #0x");
         var10.append(Integer.toHexString(var1));
         var10.append(" could not be retrieved.");
         throw new NotFoundException(var10.toString());
      } else {
         return var9;
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   private static Typeface loadFont(
      Context var0, Resources var1, TypedValue var2, int var3, int var4, ResourcesCompat.FontCallback var5, Handler var6, boolean var7, boolean var8
   ) {
      if (var2.string != null) {
         String var30 = var2.string.toString();
         if (!var30.startsWith("res/")) {
            if (var5 != null) {
               var5.callbackFailAsync(-3, var6);
            }

            return null;
         } else {
            Typeface var9 = TypefaceCompat.findFromCache(var1, var3, var4);
            if (var9 != null) {
               if (var5 != null) {
                  var5.callbackSuccessAsync(var9, var6);
               }

               return var9;
            } else if (var8) {
               return null;
            } else {
               label107: {
                  XmlPullParserException var32;
                  label106: {
                     label105: {
                        label119: {
                           try {
                              if (var30.toLowerCase().endsWith(".xml")) {
                                 var31 = FontResourcesParserCompat.parse(var1.getXml(var3), var1);
                                 break label119;
                              }
                           } catch (XmlPullParserException var22) {
                              var32 = var22;
                              boolean var33 = false;
                              break label106;
                           } catch (IOException var23) {
                              var10000 = var23;
                              boolean var10001 = false;
                              break label105;
                           }

                           try {
                              var25 = TypefaceCompat.createFromResourcesFontFile(var0, var1, var3, var30, var4);
                           } catch (XmlPullParserException var20) {
                              var32 = var20;
                              boolean var35 = false;
                              break label106;
                           } catch (IOException var21) {
                              var10000 = var21;
                              boolean var34 = false;
                              break label105;
                           }

                           if (var5 == null) {
                              return var25;
                           }

                           if (var25 != null) {
                              try {
                                 var5.callbackSuccessAsync(var25, var6);
                                 return var25;
                              } catch (XmlPullParserException var16) {
                                 var32 = var16;
                                 boolean var37 = false;
                                 break label106;
                              } catch (IOException var17) {
                                 var10000 = var17;
                                 boolean var36 = false;
                                 break label105;
                              }
                           } else {
                              try {
                                 var5.callbackFailAsync(-3, var6);
                                 return var25;
                              } catch (XmlPullParserException var18) {
                                 var32 = var18;
                                 boolean var39 = false;
                                 break label106;
                              } catch (IOException var19) {
                                 var10000 = var19;
                                 boolean var38 = false;
                                 break label105;
                              }
                           }
                        }

                        label88:
                        if (var31 == null) {
                           try {
                              Log.e("ResourcesCompat", "Failed to find font-family tag");
                           } catch (XmlPullParserException var12) {
                              var32 = var12;
                              boolean var41 = false;
                              break label106;
                           } catch (IOException var13) {
                              var10000 = var13;
                              boolean var40 = false;
                              break label88;
                           }

                           if (var5 == null) {
                              return null;
                           }

                           try {
                              var5.callbackFailAsync(-3, var6);
                              return null;
                           } catch (XmlPullParserException var10) {
                              var32 = var10;
                              boolean var43 = false;
                              break label106;
                           } catch (IOException var11) {
                              var10000 = var11;
                              boolean var42 = false;
                           }
                        } else {
                           try {
                              return TypefaceCompat.createFromResourcesFamilyXml(var0, var31, var1, var3, var4, var5, var6, var7);
                           } catch (XmlPullParserException var14) {
                              var32 = var14;
                              boolean var45 = false;
                              break label106;
                           } catch (IOException var15) {
                              var10000 = var15;
                              boolean var44 = false;
                           }
                        }
                     }

                     IOException var26 = var10000;
                     StringBuilder var28 = new StringBuilder();
                     var28.append("Failed to read xml resource ");
                     var28.append(var30);
                     Log.e("ResourcesCompat", var28.toString(), var26);
                     break label107;
                  }

                  XmlPullParserException var29 = var32;
                  StringBuilder var27 = new StringBuilder();
                  var27.append("Failed to parse xml resource ");
                  var27.append(var30);
                  Log.e("ResourcesCompat", var27.toString(), var29);
               }

               if (var5 != null) {
                  var5.callbackFailAsync(-3, var6);
               }

               return null;
            }
         }
      } else {
         StringBuilder var24 = new StringBuilder();
         var24.append("Resource \"");
         var24.append(var1.getResourceName(var3));
         var24.append("\" (");
         var24.append(Integer.toHexString(var3));
         var24.append(") is not a Font: ");
         var24.append(var2);
         throw new NotFoundException(var24.toString());
      }
   }

   static class Api23Impl {
      private Api23Impl() {
      }

      static ColorStateList getColorStateList(Resources var0, int var1, Theme var2) {
         return var0.getColorStateList(var1, var2);
      }
   }

   private static class ColorStateListCacheEntry {
      final Configuration mConfiguration;
      final ColorStateList mValue;

      ColorStateListCacheEntry(ColorStateList var1, Configuration var2) {
         this.mValue = var1;
         this.mConfiguration = var2;
      }
   }

   private static final class ColorStateListCacheKey {
      final Resources mResources;
      final Theme mTheme;

      ColorStateListCacheKey(Resources var1, Theme var2) {
         this.mResources = var1;
         this.mTheme = var2;
      }

      @Override
      public boolean equals(Object var1) {
         boolean var2 = true;
         if (this == var1) {
            return true;
         } else if (var1 != null && this.getClass() == var1.getClass()) {
            var1 = var1;
            if (!this.mResources.equals(var1.mResources) || !ObjectsCompat.equals(this.mTheme, var1.mTheme)) {
               var2 = false;
            }

            return var2;
         } else {
            return false;
         }
      }

      @Override
      public int hashCode() {
         return ObjectsCompat.hash(this.mResources, this.mTheme);
      }
   }

   public abstract static class FontCallback {
      public static Handler getHandler(Handler var0) {
         Handler var1 = var0;
         if (var0 == null) {
            var1 = new Handler(Looper.getMainLooper());
         }

         return var1;
      }

      public final void callbackFailAsync(int var1, Handler var2) {
         getHandler(var2).post(new Runnable(this, var1) {
            final ResourcesCompat.FontCallback this$0;
            final int val$reason;

            {
               this.this$0 = var1;
               this.val$reason = var2;
            }

            @Override
            public void run() {
               this.this$0.onFontRetrievalFailed(this.val$reason);
            }
         });
      }

      public final void callbackSuccessAsync(Typeface var1, Handler var2) {
         getHandler(var2).post(new Runnable(this, var1) {
            final ResourcesCompat.FontCallback this$0;
            final Typeface val$typeface;

            {
               this.this$0 = var1;
               this.val$typeface = var2;
            }

            @Override
            public void run() {
               this.this$0.onFontRetrieved(this.val$typeface);
            }
         });
      }

      public abstract void onFontRetrievalFailed(int var1);

      public abstract void onFontRetrieved(Typeface var1);
   }

   static class ImplApi29 {
      private ImplApi29() {
      }

      static float getFloat(Resources var0, int var1) {
         return var0.getFloat(var1);
      }
   }

   public static final class ThemeCompat {
      private ThemeCompat() {
      }

      public static void rebase(Theme var0) {
         if (VERSION.SDK_INT >= 29) {
            ResourcesCompat.ThemeCompat.ImplApi29.rebase(var0);
         } else if (VERSION.SDK_INT >= 23) {
            ResourcesCompat.ThemeCompat.ImplApi23.rebase(var0);
         }
      }

      static class ImplApi23 {
         private static Method sRebaseMethod;
         private static boolean sRebaseMethodFetched;
         private static final Object sRebaseMethodLock = new Object();

         private ImplApi23() {
         }

         static void rebase(Theme param0) {
            // $VF: Couldn't be decompiled
            // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
            // java.lang.RuntimeException: parsing failure!
            //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
            //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
            //
            // Bytecode:
            // 00: getstatic androidx/core/content/res/ResourcesCompat$ThemeCompat$ImplApi23.sRebaseMethodLock Ljava/lang/Object;
            // 03: astore 2
            // 04: aload 2
            // 05: monitorenter
            // 06: getstatic androidx/core/content/res/ResourcesCompat$ThemeCompat$ImplApi23.sRebaseMethodFetched Z
            // 09: istore 1
            // 0a: iload 1
            // 0b: ifne 34
            // 0e: ldc android/content/res/Resources$Theme
            // 10: ldc "rebase"
            // 12: bipush 0
            // 13: anewarray 39
            // 16: invokevirtual java/lang/Class.getDeclaredMethod (Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;
            // 19: astore 3
            // 1a: aload 3
            // 1b: putstatic androidx/core/content/res/ResourcesCompat$ThemeCompat$ImplApi23.sRebaseMethod Ljava/lang/reflect/Method;
            // 1e: aload 3
            // 1f: bipush 1
            // 20: invokevirtual java/lang/reflect/Method.setAccessible (Z)V
            // 23: goto 30
            // 26: astore 3
            // 27: ldc "ResourcesCompat"
            // 29: ldc "Failed to retrieve rebase() method"
            // 2b: aload 3
            // 2c: invokestatic android/util/Log.i (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
            // 2f: pop
            // 30: bipush 1
            // 31: putstatic androidx/core/content/res/ResourcesCompat$ThemeCompat$ImplApi23.sRebaseMethodFetched Z
            // 34: getstatic androidx/core/content/res/ResourcesCompat$ThemeCompat$ImplApi23.sRebaseMethod Ljava/lang/reflect/Method;
            // 37: astore 3
            // 38: aload 3
            // 39: ifnull 5b
            // 3c: aload 3
            // 3d: aload 0
            // 3e: bipush 0
            // 3f: anewarray 4
            // 42: invokevirtual java/lang/reflect/Method.invoke (Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
            // 45: pop
            // 46: goto 5b
            // 49: astore 0
            // 4a: goto 4e
            // 4d: astore 0
            // 4e: ldc "ResourcesCompat"
            // 50: ldc "Failed to invoke rebase() method via reflection"
            // 52: aload 0
            // 53: invokestatic android/util/Log.i (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
            // 56: pop
            // 57: aconst_null
            // 58: putstatic androidx/core/content/res/ResourcesCompat$ThemeCompat$ImplApi23.sRebaseMethod Ljava/lang/reflect/Method;
            // 5b: aload 2
            // 5c: monitorexit
            // 5d: return
            // 5e: astore 0
            // 5f: aload 2
            // 60: monitorexit
            // 61: aload 0
            // 62: athrow
         }
      }

      static class ImplApi29 {
         private ImplApi29() {
         }

         static void rebase(Theme var0) {
            var0.rebase();
         }
      }
   }
}
