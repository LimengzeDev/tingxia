package androidx.core.graphics;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.Typeface.Builder;
import android.graphics.fonts.FontVariationAxis;
import android.os.CancellationSignal;
import android.util.Log;
import androidx.core.content.res.FontResourcesParserCompat;
import androidx.core.provider.FontsContractCompat;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.Map;

public class TypefaceCompatApi26Impl extends TypefaceCompatApi21Impl {
   private static final String ABORT_CREATION_METHOD = "abortCreation";
   private static final String ADD_FONT_FROM_ASSET_MANAGER_METHOD = "addFontFromAssetManager";
   private static final String ADD_FONT_FROM_BUFFER_METHOD = "addFontFromBuffer";
   private static final String CREATE_FROM_FAMILIES_WITH_DEFAULT_METHOD = "createFromFamiliesWithDefault";
   private static final String FONT_FAMILY_CLASS = "android.graphics.FontFamily";
   private static final String FREEZE_METHOD = "freeze";
   private static final int RESOLVE_BY_FONT_TABLE = -1;
   private static final String TAG = "TypefaceCompatApi26Impl";
   protected final Method mAbortCreation;
   protected final Method mAddFontFromAssetManager;
   protected final Method mAddFontFromBuffer;
   protected final Method mCreateFromFamiliesWithDefault;
   protected final Class<?> mFontFamily;
   protected final Constructor<?> mFontFamilyCtor;
   protected final Method mFreeze;

   public TypefaceCompatApi26Impl() {
      Object var8 = null;

      Constructor var3;
      Method var4;
      Method var6;
      Method var7;
      Class var12;
      Method var13;
      Method var14;
      label16: {
         try {
            var12 = this.obtainFontFamily();
            var3 = this.obtainFontFamilyCtor(var12);
            var13 = this.obtainAddFontFromAssetManagerMethod(var12);
            var7 = this.obtainAddFontFromBufferMethod(var12);
            var6 = this.obtainFreezeMethod(var12);
            var4 = this.obtainAbortCreationMethod(var12);
            var14 = this.obtainCreateFromFamiliesWithDefaultMethod(var12);
            break label16;
         } catch (ClassNotFoundException var10) {
            var12 = var10;
         } catch (NoSuchMethodException var11) {
            var12 = var11;
         }

         StringBuilder var2 = new StringBuilder();
         var2.append("Unable to collect necessary methods for class ");
         var2.append(var12.getClass().getName());
         Log.e("TypefaceCompatApi26Impl", var2.toString(), var12);
         Object var9 = null;
         var14 = null;
         var4 = var14;
         var6 = var14;
         var7 = var14;
         var13 = var14;
         var3 = var14;
         var14 = (Method)var9;
         var12 = (Class)var8;
      }

      this.mFontFamily = var12;
      this.mFontFamilyCtor = var3;
      this.mAddFontFromAssetManager = var13;
      this.mAddFontFromBuffer = var7;
      this.mFreeze = var6;
      this.mAbortCreation = var4;
      this.mCreateFromFamiliesWithDefault = var14;
   }

   private void abortCreation(Object var1) {
      try {
         this.mAbortCreation.invoke(var1);
      } catch (InvocationTargetException | IllegalAccessException var2) {
      }
   }

   private boolean addFontFromAssetManager(Context var1, Object var2, String var3, int var4, int var5, int var6, FontVariationAxis[] var7) {
      try {
         return (Boolean)this.mAddFontFromAssetManager.invoke(var2, var1.getAssets(), var3, 0, false, var4, var5, var6, var7);
      } catch (InvocationTargetException | IllegalAccessException var9) {
         return false;
      }
   }

   private boolean addFontFromBuffer(Object var1, ByteBuffer var2, int var3, int var4, int var5) {
      try {
         return (Boolean)this.mAddFontFromBuffer.invoke(var1, var2, var3, null, var4, var5);
      } catch (InvocationTargetException | IllegalAccessException var7) {
         return false;
      }
   }

   private boolean freeze(Object var1) {
      try {
         return (Boolean)this.mFreeze.invoke(var1);
      } catch (InvocationTargetException | IllegalAccessException var3) {
         return false;
      }
   }

   private boolean isFontFamilyPrivateAPIAvailable() {
      if (this.mAddFontFromAssetManager == null) {
         Log.w("TypefaceCompatApi26Impl", "Unable to collect necessary private methods. Fallback to legacy implementation.");
      }

      boolean var1;
      if (this.mAddFontFromAssetManager != null) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   private Object newFamily() {
      try {
         return this.mFontFamilyCtor.newInstance();
      } catch (InstantiationException | InvocationTargetException | IllegalAccessException var2) {
         return null;
      }
   }

   protected Typeface createFromFamiliesWithDefault(Object var1) {
      try {
         Object var2 = Array.newInstance(this.mFontFamily, 1);
         Array.set(var2, 0, var1);
         return (Typeface)this.mCreateFromFamiliesWithDefault.invoke(null, var2, -1, -1);
      } catch (InvocationTargetException | IllegalAccessException var3) {
         return null;
      }
   }

   @Override
   public Typeface createFromFontFamilyFilesResourceEntry(Context var1, FontResourcesParserCompat.FontFamilyFilesResourceEntry var2, Resources var3, int var4) {
      if (!this.isFontFamilyPrivateAPIAvailable()) {
         return super.createFromFontFamilyFilesResourceEntry(var1, var2, var3, var4);
      } else {
         Object var8 = this.newFamily();
         if (var8 == null) {
            return null;
         } else {
            for (FontResourcesParserCompat.FontFileResourceEntry var6 : var2.getEntries()) {
               if (!this.addFontFromAssetManager(
                  var1,
                  var8,
                  var6.getFileName(),
                  var6.getTtcIndex(),
                  var6.getWeight(),
                  var6.isItalic(),
                  FontVariationAxis.fromFontVariationSettings(var6.getVariationSettings())
               )) {
                  this.abortCreation(var8);
                  return null;
               }
            }

            return !this.freeze(var8) ? null : this.createFromFamiliesWithDefault(var8);
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public Typeface createFromFontInfo(Context var1, CancellationSignal var2, FontsContractCompat.FontInfo[] var3, int var4) {
      if (var3.length < 1) {
         return null;
      } else if (!this.isFontFamilyPrivateAPIAvailable()) {
         FontsContractCompat.FontInfo var40 = this.findBestInfo(var3, var4);
         ContentResolver var33 = var1.getContentResolver();

         try {
            var34 = var33.openFileDescriptor(var40.getUri(), "r", var2);
         } catch (IOException var30) {
            boolean var10001 = false;
            return null;
         }

         if (var34 == null) {
            if (var34 != null) {
               try {
                  var34.close();
               } catch (IOException var27) {
                  boolean var41 = false;
                  return null;
               }
            }

            return null;
         } else {
            try {
               Builder var38 = new Builder(var34.getFileDescriptor());
               var39 = var38.setWeight(var40.getWeight()).setItalic(var40.isItalic()).build();
            } catch (Throwable var29) {
               Throwable var37 = var29;
               if (var34 != null) {
                  try {
                     var34.close();
                  } catch (Throwable var26) {
                     Throwable var35 = var26;

                     label185:
                     try {
                        var37.addSuppressed(var35);
                        break label185;
                     } catch (IOException var25) {
                        boolean var42 = false;
                        return null;
                     }
                  }
               }

               try {
                  throw var37;
               } catch (IOException var24) {
                  boolean var43 = false;
                  return null;
               }
            }

            if (var34 != null) {
               try {
                  var34.close();
               } catch (IOException var28) {
                  boolean var44 = false;
                  return null;
               }
            }

            return var39;
         }
      } else {
         Map var8 = TypefaceCompatUtil.readFontInfoIntoByteBuffer(var1, var3, var2);
         Object var36 = this.newFamily();
         if (var36 == null) {
            return null;
         } else {
            int var7 = var3.length;
            boolean var6 = false;

            for (int var5 = 0; var5 < var7; var5++) {
               FontsContractCompat.FontInfo var9 = var3[var5];
               ByteBuffer var31 = (ByteBuffer)var8.get(var9.getUri());
               if (var31 != null) {
                  if (!this.addFontFromBuffer(var36, var31, var9.getTtcIndex(), var9.getWeight(), var9.isItalic())) {
                     this.abortCreation(var36);
                     return null;
                  }

                  var6 = true;
               }
            }

            if (!var6) {
               this.abortCreation(var36);
               return null;
            } else if (!this.freeze(var36)) {
               return null;
            } else {
               Typeface var32 = this.createFromFamiliesWithDefault(var36);
               return var32 == null ? null : Typeface.create(var32, var4);
            }
         }
      }
   }

   @Override
   public Typeface createFromResourcesFontFile(Context var1, Resources var2, int var3, String var4, int var5) {
      if (!this.isFontFamilyPrivateAPIAvailable()) {
         return super.createFromResourcesFontFile(var1, var2, var3, var4, var5);
      } else {
         Object var6 = this.newFamily();
         if (var6 == null) {
            return null;
         } else if (!this.addFontFromAssetManager(var1, var6, var4, 0, -1, -1, null)) {
            this.abortCreation(var6);
            return null;
         } else {
            return !this.freeze(var6) ? null : this.createFromFamiliesWithDefault(var6);
         }
      }
   }

   protected Method obtainAbortCreationMethod(Class<?> var1) throws NoSuchMethodException {
      return var1.getMethod("abortCreation");
   }

   protected Method obtainAddFontFromAssetManagerMethod(Class<?> var1) throws NoSuchMethodException {
      return var1.getMethod(
         "addFontFromAssetManager", AssetManager.class, String.class, int.class, boolean.class, int.class, int.class, int.class, FontVariationAxis[].class
      );
   }

   protected Method obtainAddFontFromBufferMethod(Class<?> var1) throws NoSuchMethodException {
      return var1.getMethod("addFontFromBuffer", ByteBuffer.class, int.class, FontVariationAxis[].class, int.class, int.class);
   }

   protected Method obtainCreateFromFamiliesWithDefaultMethod(Class<?> var1) throws NoSuchMethodException {
      Method var2 = Typeface.class.getDeclaredMethod("createFromFamiliesWithDefault", Array.newInstance(var1, 1).getClass(), int.class, int.class);
      var2.setAccessible(true);
      return var2;
   }

   protected Class<?> obtainFontFamily() throws ClassNotFoundException {
      return Class.forName("android.graphics.FontFamily");
   }

   protected Constructor<?> obtainFontFamilyCtor(Class<?> var1) throws NoSuchMethodException {
      return var1.getConstructor();
   }

   protected Method obtainFreezeMethod(Class<?> var1) throws NoSuchMethodException {
      return var1.getMethod("freeze");
   }
}
