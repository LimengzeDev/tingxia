package androidx.core.graphics;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.CancellationSignal;
import android.util.Log;
import androidx.collection.SimpleArrayMap;
import androidx.core.content.res.FontResourcesParserCompat;
import androidx.core.provider.FontsContractCompat;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.List;

class TypefaceCompatApi24Impl extends TypefaceCompatBaseImpl {
   private static final String ADD_FONT_WEIGHT_STYLE_METHOD = "addFontWeightStyle";
   private static final String CREATE_FROM_FAMILIES_WITH_DEFAULT_METHOD = "createFromFamiliesWithDefault";
   private static final String FONT_FAMILY_CLASS = "android.graphics.FontFamily";
   private static final String TAG = "TypefaceCompatApi24Impl";
   private static final Method sAddFontWeightStyle;
   private static final Method sCreateFromFamiliesWithDefault;
   private static final Class<?> sFontFamily;
   private static final Constructor<?> sFontFamilyCtor;

   static {
      Constructor var2 = null;

      Class var1;
      Method var3;
      Method var7;
      label18: {
         Constructor var4;
         label17: {
            try {
               var1 = Class.forName("android.graphics.FontFamily");
               var4 = var1.getConstructor();
               var3 = var1.getMethod("addFontWeightStyle", ByteBuffer.class, int.class, List.class, int.class, boolean.class);
               var7 = Typeface.class.getMethod("createFromFamiliesWithDefault", Array.newInstance(var1, 1).getClass());
               break label17;
            } catch (ClassNotFoundException var5) {
               var7 = var5;
            } catch (NoSuchMethodException var6) {
               var7 = var6;
            }

            Log.e("TypefaceCompatApi24Impl", var7.getClass().getName(), var7);
            var1 = null;
            var7 = null;
            var3 = var7;
            break label18;
         }

         var2 = var4;
      }

      sFontFamilyCtor = var2;
      sFontFamily = var1;
      sAddFontWeightStyle = var3;
      sCreateFromFamiliesWithDefault = var7;
   }

   private static boolean addFontWeightStyle(Object var0, ByteBuffer var1, int var2, int var3, boolean var4) {
      try {
         return (Boolean)sAddFontWeightStyle.invoke(var0, var1, var2, null, var3, var4);
      } catch (InvocationTargetException | IllegalAccessException var5) {
         return false;
      }
   }

   private static Typeface createFromFamiliesWithDefault(Object var0) {
      try {
         Object var1 = Array.newInstance(sFontFamily, 1);
         Array.set(var1, 0, var0);
         return (Typeface)sCreateFromFamiliesWithDefault.invoke(null, var1);
      } catch (InvocationTargetException | IllegalAccessException var2) {
         return null;
      }
   }

   public static boolean isUsable() {
      Method var1 = sAddFontWeightStyle;
      if (var1 == null) {
         Log.w("TypefaceCompatApi24Impl", "Unable to collect necessary private methods.Fallback to legacy implementation.");
      }

      boolean var0;
      if (var1 != null) {
         var0 = true;
      } else {
         var0 = false;
      }

      return var0;
   }

   private static Object newFamily() {
      try {
         return sFontFamilyCtor.newInstance();
      } catch (InstantiationException | InvocationTargetException | IllegalAccessException var1) {
         return null;
      }
   }

   @Override
   public Typeface createFromFontFamilyFilesResourceEntry(Context var1, FontResourcesParserCompat.FontFamilyFilesResourceEntry var2, Resources var3, int var4) {
      Object var6 = newFamily();
      if (var6 == null) {
         return null;
      } else {
         for (FontResourcesParserCompat.FontFileResourceEntry var7 : var2.getEntries()) {
            ByteBuffer var8 = TypefaceCompatUtil.copyToDirectBuffer(var1, var3, var7.getResourceId());
            if (var8 == null) {
               return null;
            }

            if (!addFontWeightStyle(var6, var8, var7.getTtcIndex(), var7.getWeight(), var7.isItalic())) {
               return null;
            }
         }

         return createFromFamiliesWithDefault(var6);
      }
   }

   @Override
   public Typeface createFromFontInfo(Context var1, CancellationSignal var2, FontsContractCompat.FontInfo[] var3, int var4) {
      Object var11 = newFamily();
      if (var11 == null) {
         return null;
      } else {
         SimpleArrayMap var12 = new SimpleArrayMap();

         for (FontsContractCompat.FontInfo var10 : var3) {
            Uri var9 = var10.getUri();
            ByteBuffer var8 = (ByteBuffer)var12.get(var9);
            ByteBuffer var7 = var8;
            if (var8 == null) {
               var7 = TypefaceCompatUtil.mmap(var1, var2, var9);
               var12.put(var9, var7);
            }

            if (var7 == null) {
               return null;
            }

            if (!addFontWeightStyle(var11, var7, var10.getTtcIndex(), var10.getWeight(), var10.isItalic())) {
               return null;
            }
         }

         Typeface var13 = createFromFamiliesWithDefault(var11);
         return var13 == null ? null : Typeface.create(var13, var4);
      }
   }
}
