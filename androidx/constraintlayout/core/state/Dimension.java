package androidx.constraintlayout.core.state;

import androidx.constraintlayout.core.widgets.ConstraintWidget;

public class Dimension {
   public static final Object FIXED_DIMENSION = new Object();
   public static final Object PARENT_DIMENSION = new Object();
   public static final Object PERCENT_DIMENSION = new Object();
   public static final Object RATIO_DIMENSION = new Object();
   public static final Object SPREAD_DIMENSION = new Object();
   public static final Object WRAP_DIMENSION = new Object();
   private final int WRAP_CONTENT = -2;
   Object mInitialValue;
   boolean mIsSuggested;
   int mMax;
   int mMin = 0;
   float mPercent;
   String mRatioString;
   int mValue;

   private Dimension() {
      this.mMax = Integer.MAX_VALUE;
      this.mPercent = 1.0F;
      this.mValue = 0;
      this.mRatioString = null;
      this.mInitialValue = WRAP_DIMENSION;
      this.mIsSuggested = false;
   }

   private Dimension(Object var1) {
      this.mMax = Integer.MAX_VALUE;
      this.mPercent = 1.0F;
      this.mValue = 0;
      this.mRatioString = null;
      this.mInitialValue = WRAP_DIMENSION;
      this.mIsSuggested = false;
      this.mInitialValue = var1;
   }

   public static Dimension Fixed(int var0) {
      Dimension var1 = new Dimension(FIXED_DIMENSION);
      var1.fixed(var0);
      return var1;
   }

   public static Dimension Fixed(Object var0) {
      Dimension var1 = new Dimension(FIXED_DIMENSION);
      var1.fixed(var0);
      return var1;
   }

   public static Dimension Parent() {
      return new Dimension(PARENT_DIMENSION);
   }

   public static Dimension Percent(Object var0, float var1) {
      Dimension var2 = new Dimension(PERCENT_DIMENSION);
      var2.percent(var0, var1);
      return var2;
   }

   public static Dimension Ratio(String var0) {
      Dimension var1 = new Dimension(RATIO_DIMENSION);
      var1.ratio(var0);
      return var1;
   }

   public static Dimension Spread() {
      return new Dimension(SPREAD_DIMENSION);
   }

   public static Dimension Suggested(int var0) {
      Dimension var1 = new Dimension();
      var1.suggested(var0);
      return var1;
   }

   public static Dimension Suggested(Object var0) {
      Dimension var1 = new Dimension();
      var1.suggested(var0);
      return var1;
   }

   public static Dimension Wrap() {
      return new Dimension(WRAP_DIMENSION);
   }

   public void apply(State var1, ConstraintWidget var2, int var3) {
      String var5 = this.mRatioString;
      if (var5 != null) {
         var2.setDimensionRatio(var5);
      }

      byte var4 = 2;
      if (var3 == 0) {
         if (this.mIsSuggested) {
            var2.setHorizontalDimensionBehaviour(ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT);
            Object var6 = this.mInitialValue;
            byte var10;
            if (var6 == WRAP_DIMENSION) {
               var10 = 1;
            } else if (var6 == PERCENT_DIMENSION) {
               var10 = var4;
            } else {
               var10 = 0;
            }

            var2.setHorizontalMatchStyle(var10, this.mMin, this.mMax, this.mPercent);
         } else {
            var3 = this.mMin;
            if (var3 > 0) {
               var2.setMinWidth(var3);
            }

            var3 = this.mMax;
            if (var3 < Integer.MAX_VALUE) {
               var2.setMaxWidth(var3);
            }

            Object var7 = this.mInitialValue;
            if (var7 == WRAP_DIMENSION) {
               var2.setHorizontalDimensionBehaviour(ConstraintWidget.DimensionBehaviour.WRAP_CONTENT);
            } else if (var7 == PARENT_DIMENSION) {
               var2.setHorizontalDimensionBehaviour(ConstraintWidget.DimensionBehaviour.MATCH_PARENT);
            } else if (var7 == null) {
               var2.setHorizontalDimensionBehaviour(ConstraintWidget.DimensionBehaviour.FIXED);
               var2.setWidth(this.mValue);
            }
         }
      } else if (this.mIsSuggested) {
         var2.setVerticalDimensionBehaviour(ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT);
         Object var8 = this.mInitialValue;
         byte var13;
         if (var8 == WRAP_DIMENSION) {
            var13 = 1;
         } else if (var8 == PERCENT_DIMENSION) {
            var13 = var4;
         } else {
            var13 = 0;
         }

         var2.setVerticalMatchStyle(var13, this.mMin, this.mMax, this.mPercent);
      } else {
         var3 = this.mMin;
         if (var3 > 0) {
            var2.setMinHeight(var3);
         }

         var3 = this.mMax;
         if (var3 < Integer.MAX_VALUE) {
            var2.setMaxHeight(var3);
         }

         Object var9 = this.mInitialValue;
         if (var9 == WRAP_DIMENSION) {
            var2.setVerticalDimensionBehaviour(ConstraintWidget.DimensionBehaviour.WRAP_CONTENT);
         } else if (var9 == PARENT_DIMENSION) {
            var2.setVerticalDimensionBehaviour(ConstraintWidget.DimensionBehaviour.MATCH_PARENT);
         } else if (var9 == null) {
            var2.setVerticalDimensionBehaviour(ConstraintWidget.DimensionBehaviour.FIXED);
            var2.setHeight(this.mValue);
         }
      }
   }

   public boolean equalsFixedValue(int var1) {
      return this.mInitialValue == null && this.mValue == var1;
   }

   public Dimension fixed(int var1) {
      this.mInitialValue = null;
      this.mValue = var1;
      return this;
   }

   public Dimension fixed(Object var1) {
      this.mInitialValue = var1;
      if (var1 instanceof Integer) {
         this.mValue = (Integer)var1;
         this.mInitialValue = null;
      }

      return this;
   }

   int getValue() {
      return this.mValue;
   }

   public Dimension max(int var1) {
      if (this.mMax >= 0) {
         this.mMax = var1;
      }

      return this;
   }

   public Dimension max(Object var1) {
      Object var2 = WRAP_DIMENSION;
      if (var1 == var2 && this.mIsSuggested) {
         this.mInitialValue = var2;
         this.mMax = Integer.MAX_VALUE;
      }

      return this;
   }

   public Dimension min(int var1) {
      if (var1 >= 0) {
         this.mMin = var1;
      }

      return this;
   }

   public Dimension min(Object var1) {
      if (var1 == WRAP_DIMENSION) {
         this.mMin = -2;
      }

      return this;
   }

   public Dimension percent(Object var1, float var2) {
      this.mPercent = var2;
      return this;
   }

   public Dimension ratio(String var1) {
      this.mRatioString = var1;
      return this;
   }

   void setValue(int var1) {
      this.mIsSuggested = false;
      this.mInitialValue = null;
      this.mValue = var1;
   }

   public Dimension suggested(int var1) {
      this.mIsSuggested = true;
      if (var1 >= 0) {
         this.mMax = var1;
      }

      return this;
   }

   public Dimension suggested(Object var1) {
      this.mInitialValue = var1;
      this.mIsSuggested = true;
      return this;
   }

   public static enum Type {
      FIXED,
      MATCH_CONSTRAINT,
      MATCH_PARENT,
      WRAP;
      private static final Dimension.Type[] $VALUES;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         Dimension.Type var2 = new Dimension.Type();
         FIXED = var2;
         Dimension.Type var3 = new Dimension.Type();
         WRAP = var3;
         Dimension.Type var0 = new Dimension.Type();
         MATCH_PARENT = var0;
         Dimension.Type var1 = new Dimension.Type();
         MATCH_CONSTRAINT = var1;
         $VALUES = new Dimension.Type[]{var2, var3, var0, var1};
      }
   }
}
