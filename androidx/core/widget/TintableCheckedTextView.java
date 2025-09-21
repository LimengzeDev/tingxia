package androidx.core.widget;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff.Mode;

public interface TintableCheckedTextView {
   ColorStateList getSupportCheckMarkTintList();

   Mode getSupportCheckMarkTintMode();

   void setSupportCheckMarkTintList(ColorStateList var1);

   void setSupportCheckMarkTintMode(Mode var1);
}
