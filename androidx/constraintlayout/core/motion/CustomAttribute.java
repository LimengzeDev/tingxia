package androidx.constraintlayout.core.motion;

public class CustomAttribute {
   private static final String TAG = "TransitionLayout";
   boolean mBooleanValue;
   private int mColorValue;
   private float mFloatValue;
   private int mIntegerValue;
   private boolean mMethod = false;
   String mName;
   private String mStringValue;
   private CustomAttribute.AttributeType mType;

   public CustomAttribute(CustomAttribute var1, Object var2) {
      this.mName = var1.mName;
      this.mType = var1.mType;
      this.setValue(var2);
   }

   public CustomAttribute(String var1, CustomAttribute.AttributeType var2) {
      this.mName = var1;
      this.mType = var2;
   }

   public CustomAttribute(String var1, CustomAttribute.AttributeType var2, Object var3, boolean var4) {
      this.mName = var1;
      this.mType = var2;
      this.mMethod = var4;
      this.setValue(var3);
   }

   private static int clamp(int var0) {
      var0 = (var0 & ~(var0 >> 31)) - 255;
      return (var0 & var0 >> 31) + 255;
   }

   public static int hsvToRgb(float var0, float var1, float var2) {
      var0 *= 6.0F;
      int var4 = (int)var0;
      var0 -= (float)var4;
      var2 *= 255.0F;
      int var3 = (int)((1.0F - var1) * var2 + 0.5F);
      int var7 = (int)((1.0F - var0 * var1) * var2 + 0.5F);
      int var5 = (int)((1.0F - (1.0F - var0) * var1) * var2 + 0.5F);
      int var6 = (int)(var2 + 0.5F);
      if (var4 != 0) {
         if (var4 != 1) {
            if (var4 != 2) {
               if (var4 != 3) {
                  if (var4 != 4) {
                     return var4 != 5 ? 0 : (var6 << 16) + (var3 << 8) + var7 | 0xFF000000;
                  } else {
                     return (var5 << 16) + (var3 << 8) + var6 | 0xFF000000;
                  }
               } else {
                  return (var3 << 16) + (var7 << 8) + var6 | 0xFF000000;
               }
            } else {
               return (var3 << 16) + (var6 << 8) + var5 | 0xFF000000;
            }
         } else {
            return (var7 << 16) + (var6 << 8) + var3 | 0xFF000000;
         }
      } else {
         return (var6 << 16) + (var5 << 8) + var3 | 0xFF000000;
      }
   }

   public boolean diff(CustomAttribute var1) {
      boolean var7 = false;
      boolean var8 = false;
      boolean var5 = false;
      boolean var3 = false;
      boolean var6 = false;
      boolean var4 = false;
      boolean var2 = var6;
      if (var1 != null) {
         if (this.mType != var1.mType) {
            var2 = var6;
         } else {
            switch (<unrepresentable>.$SwitchMap$androidx$constraintlayout$core$motion$CustomAttribute$AttributeType[this.mType.ordinal()]) {
               case 1:
               case 6:
                  var2 = var6;
                  if (this.mIntegerValue == var1.mIntegerValue) {
                     var2 = true;
                  }
                  break;
               case 2:
                  var2 = var3;
                  if (this.mBooleanValue == var1.mBooleanValue) {
                     var2 = true;
                  }

                  return var2;
               case 3:
                  var2 = var5;
                  if (this.mIntegerValue == var1.mIntegerValue) {
                     var2 = true;
                  }

                  return var2;
               case 4:
               case 5:
                  var2 = var8;
                  if (this.mColorValue == var1.mColorValue) {
                     var2 = true;
                  }

                  return var2;
               case 7:
                  var2 = var7;
                  if (this.mFloatValue == var1.mFloatValue) {
                     var2 = true;
                  }

                  return var2;
               case 8:
                  var2 = var4;
                  if (this.mFloatValue == var1.mFloatValue) {
                     var2 = true;
                  }

                  return var2;
               default:
                  return false;
            }
         }
      }

      return var2;
   }

   public CustomAttribute.AttributeType getType() {
      return this.mType;
   }

   public float getValueToInterpolate() {
      switch (<unrepresentable>.$SwitchMap$androidx$constraintlayout$core$motion$CustomAttribute$AttributeType[this.mType.ordinal()]) {
         case 2:
            float var1;
            if (this.mBooleanValue) {
               var1 = 1.0F;
            } else {
               var1 = 0.0F;
            }

            return var1;
         case 3:
            throw new RuntimeException("Cannot interpolate String");
         case 4:
         case 5:
            throw new RuntimeException("Color does not have a single color to interpolate");
         case 6:
            return (float)this.mIntegerValue;
         case 7:
            return this.mFloatValue;
         case 8:
            return this.mFloatValue;
         default:
            return Float.NaN;
      }
   }

   public void getValuesToInterpolate(float[] var1) {
      switch (<unrepresentable>.$SwitchMap$androidx$constraintlayout$core$motion$CustomAttribute$AttributeType[this.mType.ordinal()]) {
         case 2:
            float var6;
            if (this.mBooleanValue) {
               var6 = 1.0F;
            } else {
               var6 = 0.0F;
            }

            var1[0] = var6;
            break;
         case 3:
            throw new RuntimeException("Color does not have a single color to interpolate");
         case 4:
         case 5:
            int var5 = this.mColorValue;
            float var2 = (float)Math.pow((double)((float)(var5 >> 16 & 0xFF) / 255.0F), 2.2);
            float var4 = (float)Math.pow((double)((float)(var5 >> 8 & 0xFF) / 255.0F), 2.2);
            float var3 = (float)Math.pow((double)((float)(var5 & 0xFF) / 255.0F), 2.2);
            var1[0] = var2;
            var1[1] = var4;
            var1[2] = var3;
            var1[3] = (float)(var5 >> 24 & 0xFF) / 255.0F;
            break;
         case 6:
            var1[0] = (float)this.mIntegerValue;
            break;
         case 7:
            var1[0] = this.mFloatValue;
            break;
         case 8:
            var1[0] = this.mFloatValue;
      }
   }

   public boolean isContinuous() {
      int var1 = <unrepresentable>.$SwitchMap$androidx$constraintlayout$core$motion$CustomAttribute$AttributeType[this.mType.ordinal()];
      return var1 != 1 && var1 != 2 && var1 != 3;
   }

   public int numberOfInterpolatedValues() {
      int var1 = <unrepresentable>.$SwitchMap$androidx$constraintlayout$core$motion$CustomAttribute$AttributeType[this.mType.ordinal()];
      return var1 != 4 && var1 != 5 ? 1 : 4;
   }

   public void setColorValue(int var1) {
      this.mColorValue = var1;
   }

   public void setFloatValue(float var1) {
      this.mFloatValue = var1;
   }

   public void setIntValue(int var1) {
      this.mIntegerValue = var1;
   }

   public void setStringValue(String var1) {
      this.mStringValue = var1;
   }

   public void setValue(Object var1) {
      switch (<unrepresentable>.$SwitchMap$androidx$constraintlayout$core$motion$CustomAttribute$AttributeType[this.mType.ordinal()]) {
         case 1:
         case 6:
            this.mIntegerValue = (Integer)var1;
            break;
         case 2:
            this.mBooleanValue = (Boolean)var1;
            break;
         case 3:
            this.mStringValue = (String)var1;
            break;
         case 4:
         case 5:
            this.mColorValue = (Integer)var1;
            break;
         case 7:
            this.mFloatValue = (Float)var1;
            break;
         case 8:
            this.mFloatValue = (Float)var1;
      }
   }

   public void setValue(float[] var1) {
      int var2 = <unrepresentable>.$SwitchMap$androidx$constraintlayout$core$motion$CustomAttribute$AttributeType[this.mType.ordinal()];
      boolean var3 = true;
      switch (var2) {
         case 1:
         case 6:
            this.mIntegerValue = (int)var1[0];
            break;
         case 2:
            if (!((double)var1[0] > 0.5)) {
               var3 = false;
            }

            this.mBooleanValue = var3;
            break;
         case 3:
            throw new RuntimeException("Color does not have a single color to interpolate");
         case 4:
         case 5:
            var2 = hsvToRgb(var1[0], var1[1], var1[2]);
            this.mColorValue = var2;
            this.mColorValue = clamp((int)(var1[3] * 255.0F)) << 24 | var2 & 16777215;
            break;
         case 7:
            this.mFloatValue = var1[0];
            break;
         case 8:
            this.mFloatValue = var1[0];
      }
   }

   public static enum AttributeType {
      BOOLEAN_TYPE,
      COLOR_DRAWABLE_TYPE,
      COLOR_TYPE,
      DIMENSION_TYPE,
      FLOAT_TYPE,
      INT_TYPE,
      REFERENCE_TYPE,
      STRING_TYPE;
      private static final CustomAttribute.AttributeType[] $VALUES;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         CustomAttribute.AttributeType var6 = new CustomAttribute.AttributeType();
         INT_TYPE = var6;
         CustomAttribute.AttributeType var2 = new CustomAttribute.AttributeType();
         FLOAT_TYPE = var2;
         CustomAttribute.AttributeType var4 = new CustomAttribute.AttributeType();
         COLOR_TYPE = var4;
         CustomAttribute.AttributeType var3 = new CustomAttribute.AttributeType();
         COLOR_DRAWABLE_TYPE = var3;
         CustomAttribute.AttributeType var0 = new CustomAttribute.AttributeType();
         STRING_TYPE = var0;
         CustomAttribute.AttributeType var5 = new CustomAttribute.AttributeType();
         BOOLEAN_TYPE = var5;
         CustomAttribute.AttributeType var7 = new CustomAttribute.AttributeType();
         DIMENSION_TYPE = var7;
         CustomAttribute.AttributeType var1 = new CustomAttribute.AttributeType();
         REFERENCE_TYPE = var1;
         $VALUES = new CustomAttribute.AttributeType[]{var6, var2, var4, var3, var0, var5, var7, var1};
      }
   }
}
