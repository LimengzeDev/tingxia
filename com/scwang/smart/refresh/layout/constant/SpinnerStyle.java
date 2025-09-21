package com.scwang.smart.refresh.layout.constant;

public class SpinnerStyle {
   public static final SpinnerStyle FixedBehind;
   public static final SpinnerStyle FixedFront;
   public static final SpinnerStyle MatchLayout;
   @Deprecated
   public static final SpinnerStyle Scale;
   public static final SpinnerStyle Translate;
   public static final SpinnerStyle[] values;
   public final boolean front;
   public final int ordinal;
   public final boolean scale;

   static {
      SpinnerStyle var3 = new SpinnerStyle(0, true, false);
      Translate = var3;
      SpinnerStyle var0 = new SpinnerStyle(1, true, true);
      Scale = var0;
      SpinnerStyle var4 = new SpinnerStyle(2, false, false);
      FixedBehind = var4;
      SpinnerStyle var2 = new SpinnerStyle(3, true, false);
      FixedFront = var2;
      SpinnerStyle var1 = new SpinnerStyle(4, true, false);
      MatchLayout = var1;
      values = new SpinnerStyle[]{var3, var0, var4, var2, var1};
   }

   protected SpinnerStyle(int var1, boolean var2, boolean var3) {
      this.ordinal = var1;
      this.front = var2;
      this.scale = var3;
   }
}
