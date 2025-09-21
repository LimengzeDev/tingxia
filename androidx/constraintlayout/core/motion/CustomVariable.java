package androidx.constraintlayout.core.motion;

public class CustomVariable {
   private static final String TAG = "TransitionLayout";
   boolean mBooleanValue;
   private float mFloatValue;
   private int mIntegerValue = Integer.MIN_VALUE;
   String mName;
   private String mStringValue;
   private int mType;

   public CustomVariable(CustomVariable var1) {
      this.mFloatValue = Float.NaN;
      this.mStringValue = null;
      this.mName = var1.mName;
      this.mType = var1.mType;
      this.mIntegerValue = var1.mIntegerValue;
      this.mFloatValue = var1.mFloatValue;
      this.mStringValue = var1.mStringValue;
      this.mBooleanValue = var1.mBooleanValue;
   }

   public CustomVariable(CustomVariable var1, Object var2) {
      this.mFloatValue = Float.NaN;
      this.mStringValue = null;
      this.mName = var1.mName;
      this.mType = var1.mType;
      this.setValue(var2);
   }

   public CustomVariable(String var1, int var2) {
      this.mFloatValue = Float.NaN;
      this.mStringValue = null;
      this.mName = var1;
      this.mType = var2;
   }

   public CustomVariable(String var1, int var2, float var3) {
      this.mFloatValue = Float.NaN;
      this.mStringValue = null;
      this.mName = var1;
      this.mType = var2;
      this.mFloatValue = var3;
   }

   public CustomVariable(String var1, int var2, int var3) {
      this.mFloatValue = Float.NaN;
      this.mStringValue = null;
      this.mName = var1;
      this.mType = var2;
      if (var2 == 901) {
         this.mFloatValue = (float)var3;
      } else {
         this.mIntegerValue = var3;
      }
   }

   public CustomVariable(String var1, int var2, Object var3) {
      this.mFloatValue = Float.NaN;
      this.mStringValue = null;
      this.mName = var1;
      this.mType = var2;
      this.setValue(var3);
   }

   public CustomVariable(String var1, int var2, String var3) {
      this.mFloatValue = Float.NaN;
      this.mStringValue = null;
      this.mName = var1;
      this.mType = var2;
      this.mStringValue = var3;
   }

   public CustomVariable(String var1, int var2, boolean var3) {
      this.mFloatValue = Float.NaN;
      this.mStringValue = null;
      this.mName = var1;
      this.mType = var2;
      this.mBooleanValue = var3;
   }

   private static int clamp(int var0) {
      var0 = (var0 & ~(var0 >> 31)) - 255;
      return (var0 & var0 >> 31) + 255;
   }

   public static String colorString(int var0) {
      StringBuilder var1 = new StringBuilder();
      var1.append("00000000");
      var1.append(Integer.toHexString(var0));
      String var2 = var1.toString();
      var1 = new StringBuilder();
      var1.append("#");
      var1.append(var2.substring(var2.length() - 8));
      return var1.toString();
   }

   public static int hsvToRgb(float var0, float var1, float var2) {
      var0 *= 6.0F;
      int var3 = (int)var0;
      var0 -= (float)var3;
      var2 *= 255.0F;
      int var5 = (int)((1.0F - var1) * var2 + 0.5F);
      int var4 = (int)((1.0F - var0 * var1) * var2 + 0.5F);
      int var6 = (int)((1.0F - (1.0F - var0) * var1) * var2 + 0.5F);
      int var7 = (int)(var2 + 0.5F);
      if (var3 != 0) {
         if (var3 != 1) {
            if (var3 != 2) {
               if (var3 != 3) {
                  if (var3 != 4) {
                     return var3 != 5 ? 0 : (var7 << 16) + (var5 << 8) + var4 | 0xFF000000;
                  } else {
                     return (var6 << 16) + (var5 << 8) + var7 | 0xFF000000;
                  }
               } else {
                  return (var5 << 16) + (var4 << 8) + var7 | 0xFF000000;
               }
            } else {
               return (var5 << 16) + (var7 << 8) + var6 | 0xFF000000;
            }
         } else {
            return (var4 << 16) + (var7 << 8) + var5 | 0xFF000000;
         }
      } else {
         return (var7 << 16) + (var6 << 8) + var5 | 0xFF000000;
      }
   }

   public static int rgbaTocColor(float var0, float var1, float var2, float var3) {
      int var5 = clamp((int)(var0 * 255.0F));
      int var6 = clamp((int)(var1 * 255.0F));
      int var4 = clamp((int)(var2 * 255.0F));
      return var5 << 16 | clamp((int)(var3 * 255.0F)) << 24 | var6 << 8 | var4;
   }

   public void applyToWidget(MotionWidget var1) {
      int var2 = this.mType;
      switch (var2) {
         case 900:
         case 902:
         case 906:
            var1.setCustomAttribute(this.mName, var2, this.mIntegerValue);
            break;
         case 901:
         case 905:
            var1.setCustomAttribute(this.mName, var2, this.mFloatValue);
            break;
         case 903:
            var1.setCustomAttribute(this.mName, var2, this.mStringValue);
            break;
         case 904:
            var1.setCustomAttribute(this.mName, var2, this.mBooleanValue);
      }
   }

   public CustomVariable copy() {
      return new CustomVariable(this);
   }

   public boolean diff(CustomVariable var1) {
      boolean var6 = false;
      boolean var5 = false;
      boolean var9 = false;
      boolean var7 = false;
      boolean var4 = false;
      boolean var8 = false;
      boolean var3 = var4;
      if (var1 != null) {
         int var2 = this.mType;
         if (var2 != var1.mType) {
            var3 = var4;
         } else {
            switch (var2) {
               case 900:
               case 906:
                  var3 = var4;
                  if (this.mIntegerValue == var1.mIntegerValue) {
                     var3 = true;
                  }
                  break;
               case 901:
                  var3 = var7;
                  if (this.mFloatValue == var1.mFloatValue) {
                     var3 = true;
                  }

                  return var3;
               case 902:
                  var3 = var9;
                  if (this.mIntegerValue == var1.mIntegerValue) {
                     var3 = true;
                  }

                  return var3;
               case 903:
                  var3 = var5;
                  if (this.mIntegerValue == var1.mIntegerValue) {
                     var3 = true;
                  }

                  return var3;
               case 904:
                  var3 = var6;
                  if (this.mBooleanValue == var1.mBooleanValue) {
                     var3 = true;
                  }

                  return var3;
               case 905:
                  var3 = var8;
                  if (this.mFloatValue == var1.mFloatValue) {
                     var3 = true;
                  }

                  return var3;
               default:
                  return false;
            }
         }
      }

      return var3;
   }

   public boolean getBooleanValue() {
      return this.mBooleanValue;
   }

   public int getColorValue() {
      return this.mIntegerValue;
   }

   public float getFloatValue() {
      return this.mFloatValue;
   }

   public int getIntegerValue() {
      return this.mIntegerValue;
   }

   public int getInterpolatedColor(float[] var1) {
      int var4 = clamp((int)((float)Math.pow((double)var1[0], 0.45454545454545453) * 255.0F));
      int var2 = clamp((int)((float)Math.pow((double)var1[1], 0.45454545454545453) * 255.0F));
      int var3 = clamp((int)((float)Math.pow((double)var1[2], 0.45454545454545453) * 255.0F));
      return clamp((int)(var1[3] * 255.0F)) << 24 | var4 << 16 | var2 << 8 | var3;
   }

   public String getName() {
      return this.mName;
   }

   public String getStringValue() {
      return this.mStringValue;
   }

   public int getType() {
      return this.mType;
   }

   public float getValueToInterpolate() {
      switch (this.mType) {
         case 900:
            return (float)this.mIntegerValue;
         case 901:
            return this.mFloatValue;
         case 902:
            throw new RuntimeException("Color does not have a single color to interpolate");
         case 903:
            throw new RuntimeException("Cannot interpolate String");
         case 904:
            float var1;
            if (this.mBooleanValue) {
               var1 = 1.0F;
            } else {
               var1 = 0.0F;
            }

            return var1;
         case 905:
            return this.mFloatValue;
         default:
            return Float.NaN;
      }
   }

   public void getValuesToInterpolate(float[] var1) {
      switch (this.mType) {
         case 900:
            var1[0] = (float)this.mIntegerValue;
            break;
         case 901:
            var1[0] = this.mFloatValue;
            break;
         case 902:
            int var5 = this.mIntegerValue;
            float var6 = (float)Math.pow((double)((float)(var5 >> 16 & 0xFF) / 255.0F), 2.2);
            float var3 = (float)Math.pow((double)((float)(var5 >> 8 & 0xFF) / 255.0F), 2.2);
            float var4 = (float)Math.pow((double)((float)(var5 & 0xFF) / 255.0F), 2.2);
            var1[0] = var6;
            var1[1] = var3;
            var1[2] = var4;
            var1[3] = (float)(var5 >> 24 & 0xFF) / 255.0F;
            break;
         case 903:
            throw new RuntimeException("Cannot interpolate String");
         case 904:
            float var2;
            if (this.mBooleanValue) {
               var2 = 1.0F;
            } else {
               var2 = 0.0F;
            }

            var1[0] = var2;
            break;
         case 905:
            var1[0] = this.mFloatValue;
      }
   }

   public boolean isContinuous() {
      int var1 = this.mType;
      return var1 != 903 && var1 != 904 && var1 != 906;
   }

   public int numberOfInterpolatedValues() {
      return this.mType != 902 ? 1 : 4;
   }

   public void setBooleanValue(boolean var1) {
      this.mBooleanValue = var1;
   }

   public void setFloatValue(float var1) {
      this.mFloatValue = var1;
   }

   public void setIntValue(int var1) {
      this.mIntegerValue = var1;
   }

   public void setInterpolatedValue(MotionWidget var1, float[] var2) {
      int var3 = this.mType;
      boolean var7 = true;
      switch (var3) {
         case 900:
            var1.setCustomAttribute(this.mName, var3, (int)var2[0]);
            break;
         case 901:
         case 905:
            var1.setCustomAttribute(this.mName, var3, var2[0]);
            break;
         case 902:
            var3 = clamp((int)((float)Math.pow((double)var2[0], 0.45454545454545453) * 255.0F));
            int var6 = clamp((int)((float)Math.pow((double)var2[1], 0.45454545454545453) * 255.0F));
            int var4 = clamp((int)((float)Math.pow((double)var2[2], 0.45454545454545453) * 255.0F));
            int var5 = clamp((int)(var2[3] * 255.0F));
            var1.setCustomAttribute(this.mName, this.mType, var5 << 24 | var3 << 16 | var6 << 8 | var4);
            break;
         case 903:
         case 906:
            StringBuilder var9 = new StringBuilder();
            var9.append("unable to interpolate ");
            var9.append(this.mName);
            throw new RuntimeException(var9.toString());
         case 904:
            String var8 = this.mName;
            if (!(var2[0] > 0.5F)) {
               var7 = false;
            }

            var1.setCustomAttribute(var8, var3, var7);
      }
   }

   public void setStringValue(String var1) {
      this.mStringValue = var1;
   }

   public void setValue(Object var1) {
      switch (this.mType) {
         case 900:
         case 906:
            this.mIntegerValue = (Integer)var1;
            break;
         case 901:
            this.mFloatValue = (Float)var1;
            break;
         case 902:
            this.mIntegerValue = (Integer)var1;
            break;
         case 903:
            this.mStringValue = (String)var1;
            break;
         case 904:
            this.mBooleanValue = (Boolean)var1;
            break;
         case 905:
            this.mFloatValue = (Float)var1;
      }
   }

   public void setValue(float[] var1) {
      int var5 = this.mType;
      boolean var8 = true;
      switch (var5) {
         case 900:
         case 906:
            this.mIntegerValue = (int)var1[0];
            break;
         case 901:
         case 905:
            this.mFloatValue = var1[0];
            break;
         case 902:
            float var2 = var1[0];
            float var4 = var1[1];
            float var3 = var1[2];
            var5 = Math.round((float)Math.pow((double)var2, 0.5) * 255.0F);
            int var7 = Math.round((float)Math.pow((double)var4, 0.5) * 255.0F);
            int var6 = Math.round((float)Math.pow((double)var3, 0.5) * 255.0F);
            this.mIntegerValue = (Math.round(var1[3] * 255.0F) & 0xFF) << 24 | (var5 & 0xFF) << 16 | (var7 & 0xFF) << 8 | var6 & 0xFF;
            break;
         case 903:
            throw new RuntimeException("Cannot interpolate String");
         case 904:
            if (!((double)var1[0] > 0.5)) {
               var8 = false;
            }

            this.mBooleanValue = var8;
      }
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append(this.mName);
      var1.append(':');
      String var3 = var1.toString();
      switch (this.mType) {
         case 900:
            StringBuilder var9 = new StringBuilder();
            var9.append(var3);
            var9.append(this.mIntegerValue);
            return var9.toString();
         case 901:
            StringBuilder var8 = new StringBuilder();
            var8.append(var3);
            var8.append(this.mFloatValue);
            return var8.toString();
         case 902:
            StringBuilder var7 = new StringBuilder();
            var7.append(var3);
            var7.append(colorString(this.mIntegerValue));
            return var7.toString();
         case 903:
            StringBuilder var6 = new StringBuilder();
            var6.append(var3);
            var6.append(this.mStringValue);
            return var6.toString();
         case 904:
            StringBuilder var5 = new StringBuilder();
            var5.append(var3);
            var5.append(Boolean.valueOf(this.mBooleanValue));
            return var5.toString();
         case 905:
            StringBuilder var4 = new StringBuilder();
            var4.append(var3);
            var4.append(this.mFloatValue);
            return var4.toString();
         default:
            StringBuilder var2 = new StringBuilder();
            var2.append(var3);
            var2.append("????");
            return var2.toString();
      }
   }
}
