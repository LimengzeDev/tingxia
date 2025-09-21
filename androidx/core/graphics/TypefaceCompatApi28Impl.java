package androidx.core.graphics;

import android.graphics.Typeface;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public class TypefaceCompatApi28Impl extends TypefaceCompatApi26Impl {
   private static final String CREATE_FROM_FAMILIES_WITH_DEFAULT_METHOD = "createFromFamiliesWithDefault";
   private static final String DEFAULT_FAMILY = "sans-serif";
   private static final int RESOLVE_BY_FONT_TABLE = -1;

   @Override
   protected Typeface createFromFamiliesWithDefault(Object var1) {
      try {
         Object var2 = Array.newInstance(this.mFontFamily, 1);
         Array.set(var2, 0, var1);
         return (Typeface)this.mCreateFromFamiliesWithDefault.invoke(null, var2, "sans-serif", -1, -1);
      } catch (IllegalAccessException var3) {
         var1 = var3;
      } catch (InvocationTargetException var4) {
         var1 = var4;
      }

      throw new RuntimeException((Throwable)var1);
   }

   @Override
   protected Method obtainCreateFromFamiliesWithDefaultMethod(Class<?> var1) throws NoSuchMethodException {
      Method var2 = Typeface.class
         .getDeclaredMethod("createFromFamiliesWithDefault", Array.newInstance(var1, 1).getClass(), String.class, int.class, int.class);
      var2.setAccessible(true);
      return var2;
   }
}
