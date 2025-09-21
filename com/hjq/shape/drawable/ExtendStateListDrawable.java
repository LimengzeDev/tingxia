package com.hjq.shape.drawable;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import java.util.HashMap;

public class ExtendStateListDrawable extends StateListDrawable {
   private static final int[] STATE_CHECKED = new int[]{16842912};
   private static final int[] STATE_DEFAULT = new int[0];
   private static final int[] STATE_DISABLED = new int[]{-16842910};
   private static final int[] STATE_FOCUSED = new int[]{16842908};
   private static final int[] STATE_PRESSED = new int[]{16842919};
   private static final int[] STATE_SELECTED = new int[]{16842913};
   private final HashMap<int[], Drawable> mDrawableMap = new HashMap<>();

   public void addState(int[] var1, Drawable var2) {
      super.addState(var1, var2);
      if (var2 != null) {
         this.mDrawableMap.put(var1, var2);
      }
   }

   public Drawable getCheckDrawable() {
      return this.mDrawableMap.get(STATE_CHECKED);
   }

   public Drawable getDefaultDrawable() {
      return this.mDrawableMap.get(STATE_DEFAULT);
   }

   public Drawable getDisabledDrawable() {
      return this.mDrawableMap.get(STATE_DISABLED);
   }

   public Drawable getFocusedDrawable() {
      return this.mDrawableMap.get(STATE_FOCUSED);
   }

   public Drawable getPressedDrawable() {
      return this.mDrawableMap.get(STATE_PRESSED);
   }

   public Drawable getSelectDrawable() {
      return this.mDrawableMap.get(STATE_SELECTED);
   }

   public void setCheckDrawable(Drawable var1) {
      this.addState(STATE_CHECKED, var1);
   }

   public void setDefaultDrawable(Drawable var1) {
      this.addState(STATE_DEFAULT, var1);
   }

   public void setDisabledDrawable(Drawable var1) {
      this.addState(STATE_DISABLED, var1);
   }

   public void setFocusedDrawable(Drawable var1) {
      this.addState(STATE_FOCUSED, var1);
   }

   public void setPressedDrawable(Drawable var1) {
      this.addState(STATE_PRESSED, var1);
   }

   public void setSelectDrawable(Drawable var1) {
      this.addState(STATE_SELECTED, var1);
   }
}
