package com.google.android.material.timepicker;

import android.content.Context;
import android.view.View;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat.AccessibilityActionCompat;

class ClickActionDelegate extends AccessibilityDelegateCompat {
   private final AccessibilityActionCompat clickAction;

   public ClickActionDelegate(Context var1, int var2) {
      this.clickAction = new AccessibilityActionCompat(16, var1.getString(var2));
   }

   public void onInitializeAccessibilityNodeInfo(View var1, AccessibilityNodeInfoCompat var2) {
      super.onInitializeAccessibilityNodeInfo(var1, var2);
      var2.addAction(this.clickAction);
   }
}
