package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.Resources.NotFoundException;
import android.graphics.drawable.Drawable;
import java.lang.ref.WeakReference;

class TintResources extends ResourcesWrapper {
   private final WeakReference<Context> mContextRef;

   public TintResources(Context var1, Resources var2) {
      super(var2);
      this.mContextRef = new WeakReference<>(var1);
   }

   @Override
   public Drawable getDrawable(int var1) throws NotFoundException {
      Drawable var3 = this.getDrawableCanonical(var1);
      Context var2 = this.mContextRef.get();
      if (var3 != null && var2 != null) {
         ResourceManagerInternal.get().tintDrawableUsingColorFilter(var2, var1, var3);
      }

      return var3;
   }
}
