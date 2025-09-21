package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.util.TypedValue;
import android.util.Xml;
import android.view.View;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;
import org.xmlpull.v1.XmlPullParser;

public class ConstraintAttribute {
   private static final String TAG = "TransitionLayout";
   boolean mBooleanValue;
   private int mColorValue;
   private float mFloatValue;
   private int mIntegerValue;
   private boolean mMethod = false;
   String mName;
   private String mStringValue;
   private ConstraintAttribute.AttributeType mType;

   public ConstraintAttribute(ConstraintAttribute var1, Object var2) {
      this.mName = var1.mName;
      this.mType = var1.mType;
      this.setValue(var2);
   }

   public ConstraintAttribute(String var1, ConstraintAttribute.AttributeType var2) {
      this.mName = var1;
      this.mType = var2;
   }

   public ConstraintAttribute(String var1, ConstraintAttribute.AttributeType var2, Object var3, boolean var4) {
      this.mName = var1;
      this.mType = var2;
      this.mMethod = var4;
      this.setValue(var3);
   }

   private static int clamp(int var0) {
      var0 = (var0 & ~(var0 >> 31)) - 255;
      return (var0 & var0 >> 31) + 255;
   }

   public static HashMap<String, ConstraintAttribute> extractAttributes(HashMap<String, ConstraintAttribute> var0, View var1) {
      HashMap var3 = new HashMap();
      Class var4 = var1.getClass();

      for (String var6 : var0.keySet()) {
         ConstraintAttribute var7 = (ConstraintAttribute)var0.get(var6);

         try {
            if (var6.equals("BackgroundColor")) {
               int var2 = ((ColorDrawable)var1.getBackground()).getColor();
               ConstraintAttribute var8 = new ConstraintAttribute(var7, var2);
               var3.put(var6, var8);
            } else {
               StringBuilder var13 = new StringBuilder();
               var13.append("getMap");
               var13.append(var6);
               Object var9 = var4.getMethod(var13.toString()).invoke(var1);
               ConstraintAttribute var14 = new ConstraintAttribute(var7, var9);
               var3.put(var6, var14);
            }
         } catch (NoSuchMethodException var10) {
            var10.printStackTrace();
         } catch (IllegalAccessException var11) {
            var11.printStackTrace();
         } catch (InvocationTargetException var12) {
            var12.printStackTrace();
         }
      }

      return var3;
   }

   public static void parse(Context var0, XmlPullParser var1, HashMap<String, ConstraintAttribute> var2) {
      TypedArray var15 = var0.obtainStyledAttributes(Xml.asAttributeSet(var1), R.styleable.CustomAttribute);
      int var6 = var15.getIndexCount();
      String var12 = null;
      Object var14 = null;
      ConstraintAttribute.AttributeType var13 = null;
      int var3 = 0;
      boolean var8 = false;

      while (var3 < var6) {
         int var7 = var15.getIndex(var3);
         boolean var9;
         Object var10;
         ConstraintAttribute.AttributeType var11;
         String var16;
         if (var7 == R.styleable.CustomAttribute_attributeName) {
            var12 = var15.getString(var7);
            var16 = var12;
            var10 = var14;
            var11 = var13;
            var9 = var8;
            if (var12 != null) {
               var16 = var12;
               var10 = var14;
               var11 = var13;
               var9 = var8;
               if (var12.length() > 0) {
                  StringBuilder var17 = new StringBuilder();
                  var17.append(Character.toUpperCase(var12.charAt(0)));
                  var17.append(var12.substring(1));
                  var16 = var17.toString();
                  var10 = var14;
                  var11 = var13;
                  var9 = var8;
               }
            }
         } else if (var7 == R.styleable.CustomAttribute_methodName) {
            var16 = var15.getString(var7);
            var9 = true;
            var10 = var14;
            var11 = var13;
         } else if (var7 == R.styleable.CustomAttribute_customBoolean) {
            var10 = var15.getBoolean(var7, false);
            var11 = ConstraintAttribute.AttributeType.BOOLEAN_TYPE;
            var16 = var12;
            var9 = var8;
         } else {
            label57: {
               ConstraintAttribute.AttributeType var18;
               if (var7 == R.styleable.CustomAttribute_customColorValue) {
                  var18 = ConstraintAttribute.AttributeType.COLOR_TYPE;
                  var10 = var15.getColor(var7, 0);
               } else if (var7 == R.styleable.CustomAttribute_customColorDrawableValue) {
                  var18 = ConstraintAttribute.AttributeType.COLOR_DRAWABLE_TYPE;
                  var10 = var15.getColor(var7, 0);
               } else if (var7 == R.styleable.CustomAttribute_customPixelDimension) {
                  var18 = ConstraintAttribute.AttributeType.DIMENSION_TYPE;
                  var10 = TypedValue.applyDimension(1, var15.getDimension(var7, 0.0F), var0.getResources().getDisplayMetrics());
               } else if (var7 == R.styleable.CustomAttribute_customDimension) {
                  var18 = ConstraintAttribute.AttributeType.DIMENSION_TYPE;
                  var10 = var15.getDimension(var7, 0.0F);
               } else if (var7 == R.styleable.CustomAttribute_customFloatValue) {
                  var18 = ConstraintAttribute.AttributeType.FLOAT_TYPE;
                  var10 = var15.getFloat(var7, Float.NaN);
               } else if (var7 == R.styleable.CustomAttribute_customIntegerValue) {
                  var18 = ConstraintAttribute.AttributeType.INT_TYPE;
                  var10 = var15.getInteger(var7, -1);
               } else if (var7 == R.styleable.CustomAttribute_customStringValue) {
                  var18 = ConstraintAttribute.AttributeType.STRING_TYPE;
                  var10 = var15.getString(var7);
               } else {
                  var16 = var12;
                  var10 = var14;
                  var11 = var13;
                  var9 = var8;
                  if (var7 != R.styleable.CustomAttribute_customReference) {
                     break label57;
                  }

                  var18 = ConstraintAttribute.AttributeType.REFERENCE_TYPE;
                  int var5 = var15.getResourceId(var7, -1);
                  int var4 = var5;
                  if (var5 == -1) {
                     var4 = var15.getInt(var7, -1);
                  }

                  var10 = var4;
               }

               var11 = var18;
               var16 = var12;
               var9 = var8;
            }
         }

         var3++;
         var12 = var16;
         var14 = var10;
         var13 = var11;
         var8 = var9;
      }

      if (var12 != null && var14 != null) {
         var2.put(var12, new ConstraintAttribute(var12, var13, var14, var8));
      }

      var15.recycle();
   }

   public static void setAttributes(View var0, HashMap<String, ConstraintAttribute> var1) {
      Class var4 = var0.getClass();

      for (String var3 : var1.keySet()) {
         ConstraintAttribute var6 = (ConstraintAttribute)var1.get(var3);
         String var12;
         if (!var6.mMethod) {
            StringBuilder var2 = new StringBuilder();
            var2.append("set");
            var2.append(var3);
            var12 = var2.toString();
         } else {
            var12 = var3;
         }

         try {
            switch (<unrepresentable>.$SwitchMap$androidx$constraintlayout$widget$ConstraintAttribute$AttributeType[var6.mType.ordinal()]) {
               case 1:
                  var4.getMethod(var12, int.class).invoke(var0, var6.mIntegerValue);
                  break;
               case 2:
                  var4.getMethod(var12, boolean.class).invoke(var0, var6.mBooleanValue);
                  break;
               case 3:
                  var4.getMethod(var12, CharSequence.class).invoke(var0, var6.mStringValue);
                  break;
               case 4:
                  var4.getMethod(var12, int.class).invoke(var0, var6.mColorValue);
                  break;
               case 5:
                  Method var7 = var4.getMethod(var12, Drawable.class);
                  ColorDrawable var8 = new ColorDrawable();
                  var8.setColor(var6.mColorValue);
                  var7.invoke(var0, var8);
                  break;
               case 6:
                  var4.getMethod(var12, int.class).invoke(var0, var6.mIntegerValue);
                  break;
               case 7:
                  var4.getMethod(var12, float.class).invoke(var0, var6.mFloatValue);
                  break;
               case 8:
                  var4.getMethod(var12, float.class).invoke(var0, var6.mFloatValue);
            }
         } catch (NoSuchMethodException var9) {
            Log.e("TransitionLayout", var9.getMessage());
            StringBuilder var16 = new StringBuilder();
            var16.append(" Custom Attribute \"");
            var16.append(var3);
            var16.append("\" not found on ");
            var16.append(var4.getName());
            Log.e("TransitionLayout", var16.toString());
            StringBuilder var13 = new StringBuilder();
            var13.append(var4.getName());
            var13.append(" must have a method ");
            var13.append(var12);
            Log.e("TransitionLayout", var13.toString());
         } catch (IllegalAccessException var10) {
            StringBuilder var15 = new StringBuilder();
            var15.append(" Custom Attribute \"");
            var15.append(var3);
            var15.append("\" not found on ");
            var15.append(var4.getName());
            Log.e("TransitionLayout", var15.toString());
            var10.printStackTrace();
         } catch (InvocationTargetException var11) {
            StringBuilder var14 = new StringBuilder();
            var14.append(" Custom Attribute \"");
            var14.append(var3);
            var14.append("\" not found on ");
            var14.append(var4.getName());
            Log.e("TransitionLayout", var14.toString());
            var11.printStackTrace();
         }
      }
   }

   public void applyCustom(View var1) {
      Class var4 = var1.getClass();
      String var3 = this.mName;
      String var13;
      if (!this.mMethod) {
         StringBuilder var2 = new StringBuilder();
         var2.append("set");
         var2.append(var3);
         var13 = var2.toString();
      } else {
         var13 = var3;
      }

      try {
         switch (<unrepresentable>.$SwitchMap$androidx$constraintlayout$widget$ConstraintAttribute$AttributeType[this.mType.ordinal()]) {
            case 1:
            case 6:
               var4.getMethod(var13, int.class).invoke(var1, this.mIntegerValue);
               break;
            case 2:
               var4.getMethod(var13, boolean.class).invoke(var1, this.mBooleanValue);
               break;
            case 3:
               var4.getMethod(var13, CharSequence.class).invoke(var1, this.mStringValue);
               break;
            case 4:
               var4.getMethod(var13, int.class).invoke(var1, this.mColorValue);
               break;
            case 5:
               Method var5 = var4.getMethod(var13, Drawable.class);
               ColorDrawable var6 = new ColorDrawable();
               var6.setColor(this.mColorValue);
               var5.invoke(var1, var6);
               break;
            case 7:
               var4.getMethod(var13, float.class).invoke(var1, this.mFloatValue);
               break;
            case 8:
               var4.getMethod(var13, float.class).invoke(var1, this.mFloatValue);
         }
      } catch (NoSuchMethodException var7) {
         Log.e("TransitionLayout", var7.getMessage());
         StringBuilder var11 = new StringBuilder();
         var11.append(" Custom Attribute \"");
         var11.append(var3);
         var11.append("\" not found on ");
         var11.append(var4.getName());
         Log.e("TransitionLayout", var11.toString());
         StringBuilder var12 = new StringBuilder();
         var12.append(var4.getName());
         var12.append(" must have a method ");
         var12.append(var13);
         Log.e("TransitionLayout", var12.toString());
      } catch (IllegalAccessException var8) {
         StringBuilder var10 = new StringBuilder();
         var10.append(" Custom Attribute \"");
         var10.append(var3);
         var10.append("\" not found on ");
         var10.append(var4.getName());
         Log.e("TransitionLayout", var10.toString());
         var8.printStackTrace();
      } catch (InvocationTargetException var9) {
         StringBuilder var14 = new StringBuilder();
         var14.append(" Custom Attribute \"");
         var14.append(var3);
         var14.append("\" not found on ");
         var14.append(var4.getName());
         Log.e("TransitionLayout", var14.toString());
         var9.printStackTrace();
      }
   }

   public boolean diff(ConstraintAttribute var1) {
      boolean var6 = false;
      boolean var4 = false;
      boolean var3 = false;
      boolean var7 = false;
      boolean var8 = false;
      boolean var5 = false;
      boolean var2 = var8;
      if (var1 != null) {
         if (this.mType != var1.mType) {
            var2 = var8;
         } else {
            switch (<unrepresentable>.$SwitchMap$androidx$constraintlayout$widget$ConstraintAttribute$AttributeType[this.mType.ordinal()]) {
               case 1:
               case 6:
                  var2 = var8;
                  if (this.mIntegerValue == var1.mIntegerValue) {
                     var2 = true;
                  }
                  break;
               case 2:
                  var2 = var7;
                  if (this.mBooleanValue == var1.mBooleanValue) {
                     var2 = true;
                  }

                  return var2;
               case 3:
                  var2 = var3;
                  if (this.mIntegerValue == var1.mIntegerValue) {
                     var2 = true;
                  }

                  return var2;
               case 4:
               case 5:
                  var2 = var4;
                  if (this.mColorValue == var1.mColorValue) {
                     var2 = true;
                  }

                  return var2;
               case 7:
                  var2 = var6;
                  if (this.mFloatValue == var1.mFloatValue) {
                     var2 = true;
                  }

                  return var2;
               case 8:
                  var2 = var5;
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

   public int getColorValue() {
      return this.mColorValue;
   }

   public float getFloatValue() {
      return this.mFloatValue;
   }

   public int getIntegerValue() {
      return this.mIntegerValue;
   }

   public String getName() {
      return this.mName;
   }

   public String getStringValue() {
      return this.mStringValue;
   }

   public ConstraintAttribute.AttributeType getType() {
      return this.mType;
   }

   public float getValueToInterpolate() {
      switch (<unrepresentable>.$SwitchMap$androidx$constraintlayout$widget$ConstraintAttribute$AttributeType[this.mType.ordinal()]) {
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
      switch (<unrepresentable>.$SwitchMap$androidx$constraintlayout$widget$ConstraintAttribute$AttributeType[this.mType.ordinal()]) {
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
            float var4 = (float)Math.pow((double)((float)(var5 >> 16 & 0xFF) / 255.0F), 2.2);
            float var2 = (float)Math.pow((double)((float)(var5 >> 8 & 0xFF) / 255.0F), 2.2);
            float var3 = (float)Math.pow((double)((float)(var5 & 0xFF) / 255.0F), 2.2);
            var1[0] = var4;
            var1[1] = var2;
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

   public boolean isBooleanValue() {
      return this.mBooleanValue;
   }

   public boolean isContinuous() {
      int var1 = <unrepresentable>.$SwitchMap$androidx$constraintlayout$widget$ConstraintAttribute$AttributeType[this.mType.ordinal()];
      return var1 != 1 && var1 != 2 && var1 != 3;
   }

   public boolean isMethod() {
      return this.mMethod;
   }

   public int numberOfInterpolatedValues() {
      int var1 = <unrepresentable>.$SwitchMap$androidx$constraintlayout$widget$ConstraintAttribute$AttributeType[this.mType.ordinal()];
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
      switch (<unrepresentable>.$SwitchMap$androidx$constraintlayout$widget$ConstraintAttribute$AttributeType[this.mType.ordinal()]) {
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
      int var2 = <unrepresentable>.$SwitchMap$androidx$constraintlayout$widget$ConstraintAttribute$AttributeType[this.mType.ordinal()];
      boolean var3 = false;
      switch (var2) {
         case 1:
         case 6:
            this.mIntegerValue = (int)var1[0];
            break;
         case 2:
            if ((double)var1[0] > 0.5) {
               var3 = true;
            }

            this.mBooleanValue = var3;
            break;
         case 3:
            throw new RuntimeException("Color does not have a single color to interpolate");
         case 4:
         case 5:
            var2 = Color.HSVToColor(var1);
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
      private static final ConstraintAttribute.AttributeType[] $VALUES;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         ConstraintAttribute.AttributeType var3 = new ConstraintAttribute.AttributeType();
         INT_TYPE = var3;
         ConstraintAttribute.AttributeType var5 = new ConstraintAttribute.AttributeType();
         FLOAT_TYPE = var5;
         ConstraintAttribute.AttributeType var7 = new ConstraintAttribute.AttributeType();
         COLOR_TYPE = var7;
         ConstraintAttribute.AttributeType var4 = new ConstraintAttribute.AttributeType();
         COLOR_DRAWABLE_TYPE = var4;
         ConstraintAttribute.AttributeType var0 = new ConstraintAttribute.AttributeType();
         STRING_TYPE = var0;
         ConstraintAttribute.AttributeType var6 = new ConstraintAttribute.AttributeType();
         BOOLEAN_TYPE = var6;
         ConstraintAttribute.AttributeType var1 = new ConstraintAttribute.AttributeType();
         DIMENSION_TYPE = var1;
         ConstraintAttribute.AttributeType var2 = new ConstraintAttribute.AttributeType();
         REFERENCE_TYPE = var2;
         $VALUES = new ConstraintAttribute.AttributeType[]{var3, var5, var7, var4, var0, var6, var1, var2};
      }
   }
}
