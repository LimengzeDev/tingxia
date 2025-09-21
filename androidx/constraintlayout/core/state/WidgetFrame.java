package androidx.constraintlayout.core.state;

import androidx.constraintlayout.core.motion.CustomAttribute;
import androidx.constraintlayout.core.motion.CustomVariable;
import androidx.constraintlayout.core.parser.CLElement;
import androidx.constraintlayout.core.parser.CLKey;
import androidx.constraintlayout.core.parser.CLNumber;
import androidx.constraintlayout.core.parser.CLObject;
import androidx.constraintlayout.core.parser.CLParsingException;
import androidx.constraintlayout.core.widgets.ConstraintAnchor;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import java.io.PrintStream;
import java.util.HashMap;
import java.util.Set;

public class WidgetFrame {
   private static final boolean OLD_SYSTEM = true;
   public static float phone_orientation;
   public float alpha;
   public int bottom;
   public float interpolatedPos;
   public int left;
   public final HashMap<String, CustomVariable> mCustom;
   public String name;
   public float pivotX;
   public float pivotY;
   public int right;
   public float rotationX;
   public float rotationY;
   public float rotationZ;
   public float scaleX;
   public float scaleY;
   public int top;
   public float translationX;
   public float translationY;
   public float translationZ;
   public int visibility;
   public ConstraintWidget widget = null;

   public WidgetFrame() {
      this.left = 0;
      this.top = 0;
      this.right = 0;
      this.bottom = 0;
      this.pivotX = Float.NaN;
      this.pivotY = Float.NaN;
      this.rotationX = Float.NaN;
      this.rotationY = Float.NaN;
      this.rotationZ = Float.NaN;
      this.translationX = Float.NaN;
      this.translationY = Float.NaN;
      this.translationZ = Float.NaN;
      this.scaleX = Float.NaN;
      this.scaleY = Float.NaN;
      this.alpha = Float.NaN;
      this.interpolatedPos = Float.NaN;
      this.visibility = 0;
      this.mCustom = new HashMap<>();
      this.name = null;
   }

   public WidgetFrame(WidgetFrame var1) {
      this.left = 0;
      this.top = 0;
      this.right = 0;
      this.bottom = 0;
      this.pivotX = Float.NaN;
      this.pivotY = Float.NaN;
      this.rotationX = Float.NaN;
      this.rotationY = Float.NaN;
      this.rotationZ = Float.NaN;
      this.translationX = Float.NaN;
      this.translationY = Float.NaN;
      this.translationZ = Float.NaN;
      this.scaleX = Float.NaN;
      this.scaleY = Float.NaN;
      this.alpha = Float.NaN;
      this.interpolatedPos = Float.NaN;
      this.visibility = 0;
      this.mCustom = new HashMap<>();
      this.name = null;
      this.widget = var1.widget;
      this.left = var1.left;
      this.top = var1.top;
      this.right = var1.right;
      this.bottom = var1.bottom;
      this.updateAttributes(var1);
   }

   public WidgetFrame(ConstraintWidget var1) {
      this.left = 0;
      this.top = 0;
      this.right = 0;
      this.bottom = 0;
      this.pivotX = Float.NaN;
      this.pivotY = Float.NaN;
      this.rotationX = Float.NaN;
      this.rotationY = Float.NaN;
      this.rotationZ = Float.NaN;
      this.translationX = Float.NaN;
      this.translationY = Float.NaN;
      this.translationZ = Float.NaN;
      this.scaleX = Float.NaN;
      this.scaleY = Float.NaN;
      this.alpha = Float.NaN;
      this.interpolatedPos = Float.NaN;
      this.visibility = 0;
      this.mCustom = new HashMap<>();
      this.name = null;
      this.widget = var1;
   }

   private static void add(StringBuilder var0, String var1, float var2) {
      if (!Float.isNaN(var2)) {
         var0.append(var1);
         var0.append(": ");
         var0.append(var2);
         var0.append(",\n");
      }
   }

   private static void add(StringBuilder var0, String var1, int var2) {
      var0.append(var1);
      var0.append(": ");
      var0.append(var2);
      var0.append(",\n");
   }

   private static float interpolate(float var0, float var1, float var2, float var3) {
      boolean var5 = Float.isNaN(var0);
      boolean var4 = Float.isNaN(var1);
      if (var5 && var4) {
         return Float.NaN;
      } else {
         if (var5) {
            var0 = var2;
         }

         if (var4) {
            var1 = var2;
         }

         return var0 + var3 * (var1 - var0);
      }
   }

   public static void interpolate(int var0, int var1, WidgetFrame var2, WidgetFrame var3, WidgetFrame var4, Transition var5, float var6) {
      float var10 = 100.0F * var6;
      int var23 = (int)var10;
      int var16 = var3.left;
      int var15 = var3.top;
      int var20 = var4.left;
      int var19 = var4.top;
      int var12 = var3.right;
      int var11 = var3.bottom;
      int var17 = var4.right - var20;
      int var18 = var4.bottom - var19;
      float var7 = var3.alpha;
      float var9 = var4.alpha;
      if (var3.visibility == 8) {
         var16 = (int)((float)var16 - (float)var17 / 2.0F);
         var15 = (int)((float)var15 - (float)var18 / 2.0F);
         if (Float.isNaN(var7)) {
            var11 = var18;
            var12 = var17;
            var7 = 0.0F;
         } else {
            var12 = var17;
            var11 = var18;
         }
      } else {
         var12 -= var16;
         var11 -= var15;
      }

      float var8 = var9;
      int var13 = var20;
      int var14 = var19;
      if (var4.visibility == 8) {
         int var21 = (int)((float)var20 - (float)var12 / 2.0F);
         int var22 = (int)((float)var19 - (float)var11 / 2.0F);
         boolean var24 = Float.isNaN(var9);
         var8 = var9;
         var13 = var21;
         var14 = var22;
         var18 = var11;
         var17 = var12;
         if (var24) {
            var8 = 0.0F;
            var17 = var12;
            var18 = var11;
            var14 = var22;
            var13 = var21;
         }
      }

      var9 = var7;
      if (Float.isNaN(var7)) {
         var9 = var7;
         if (!Float.isNaN(var8)) {
            var9 = 1.0F;
         }
      }

      var7 = var8;
      if (!Float.isNaN(var9)) {
         var7 = var8;
         if (Float.isNaN(var8)) {
            var7 = 1.0F;
         }
      }

      if (var3.visibility == 4) {
         var8 = 0.0F;
      } else {
         var8 = var9;
      }

      if (var4.visibility == 4) {
         var7 = 0.0F;
      }

      if (var2.widget != null && var5.hasPositionKeyframes()) {
         Transition.KeyPosition var26 = var5.findPreviousPosition(var2.widget.stringId, var23);
         Transition.KeyPosition var25 = var5.findNextPosition(var2.widget.stringId, var23);
         Transition.KeyPosition var35 = var25;
         if (var26 == var25) {
            var35 = null;
         }

         if (var26 != null) {
            var16 = (int)(var26.x * (float)var0);
            var9 = var26.y;
            var15 = (int)(var9 * (float)var1);
            var19 = var26.frame;
         } else {
            var19 = 0;
         }

         if (var35 != null) {
            var13 = (int)(var35.x * (float)var0);
            var14 = (int)(var35.y * (float)var1);
            var0 = var35.frame;
         } else {
            var0 = 100;
         }

         var9 = (var10 - (float)var19) / (float)(var0 - var19);
      } else {
         var9 = var6;
      }

      var2.widget = var3.widget;
      var0 = (int)((float)var16 + (float)(var13 - var16) * var9);
      var2.left = var0;
      var1 = (int)((float)var15 + var9 * (float)(var14 - var15));
      var2.top = var1;
      var9 = 1.0F - var6;
      var12 = (int)((float)var12 * var9 + (float)var17 * var6);
      var11 = (int)(var9 * (float)var11 + (float)var18 * var6);
      var2.right = var0 + var12;
      var2.bottom = var1 + var11;
      var2.pivotX = interpolate(var3.pivotX, var4.pivotX, 0.5F, var6);
      var2.pivotY = interpolate(var3.pivotY, var4.pivotY, 0.5F, var6);
      var2.rotationX = interpolate(var3.rotationX, var4.rotationX, 0.0F, var6);
      var2.rotationY = interpolate(var3.rotationY, var4.rotationY, 0.0F, var6);
      var2.rotationZ = interpolate(var3.rotationZ, var4.rotationZ, 0.0F, var6);
      var2.scaleX = interpolate(var3.scaleX, var4.scaleX, 1.0F, var6);
      var2.scaleY = interpolate(var3.scaleY, var4.scaleY, 1.0F, var6);
      var2.translationX = interpolate(var3.translationX, var4.translationX, 0.0F, var6);
      var2.translationY = interpolate(var3.translationY, var4.translationY, 0.0F, var6);
      var2.translationZ = interpolate(var3.translationZ, var4.translationZ, 0.0F, var6);
      var2.alpha = interpolate(var8, var7, 1.0F, var6);
      Set var36 = var4.mCustom.keySet();
      var2.mCustom.clear();

      for (String var28 : var36) {
         if (var3.mCustom.containsKey(var28)) {
            CustomVariable var27 = var3.mCustom.get(var28);
            CustomVariable var50 = var4.mCustom.get(var28);
            CustomVariable var49 = new CustomVariable(var27);
            var2.mCustom.put(var28, var49);
            if (var27.numberOfInterpolatedValues() == 1) {
               var49.setValue(interpolate(var27.getValueToInterpolate(), var50.getValueToInterpolate(), 0.0F, var6));
            } else {
               var1 = var27.numberOfInterpolatedValues();
               float[] var29 = new float[var1];
               float[] var51 = new float[var1];
               var27.getValuesToInterpolate(var29);
               var50.getValuesToInterpolate(var51);

               for (int var32 = 0; var32 < var1; var32++) {
                  var29[var32] = interpolate(var29[var32], var51[var32], 0.0F, var6);
                  var49.setValue(var29);
               }
            }
         }
      }
   }

   private void serializeAnchor(StringBuilder var1, ConstraintAnchor.Type var2) {
      ConstraintAnchor var4 = this.widget.getAnchor(var2);
      if (var4 != null && var4.mTarget != null) {
         var1.append("Anchor");
         var1.append(var2.name());
         var1.append(": ['");
         String var3 = var4.mTarget.getOwner().stringId;
         String var5 = var3;
         if (var3 == null) {
            var5 = "#PARENT";
         }

         var1.append(var5);
         var1.append("', '");
         var1.append(var4.mTarget.getType().name());
         var1.append("', '");
         var1.append(var4.mMargin);
         var1.append("'],\n");
      }
   }

   public void addCustomColor(String var1, int var2) {
      this.setCustomAttribute(var1, 902, var2);
   }

   public void addCustomFloat(String var1, float var2) {
      this.setCustomAttribute(var1, 901, var2);
   }

   public float centerX() {
      int var1 = this.left;
      return (float)var1 + (float)(this.right - var1) / 2.0F;
   }

   public float centerY() {
      int var1 = this.top;
      return (float)var1 + (float)(this.bottom - var1) / 2.0F;
   }

   public CustomVariable getCustomAttribute(String var1) {
      return this.mCustom.get(var1);
   }

   public Set<String> getCustomAttributeNames() {
      return this.mCustom.keySet();
   }

   public int getCustomColor(String var1) {
      return this.mCustom.containsKey(var1) ? this.mCustom.get(var1).getColorValue() : -21880;
   }

   public float getCustomFloat(String var1) {
      return this.mCustom.containsKey(var1) ? this.mCustom.get(var1).getFloatValue() : Float.NaN;
   }

   public String getId() {
      ConstraintWidget var1 = this.widget;
      return var1 == null ? "unknown" : var1.stringId;
   }

   public int height() {
      return Math.max(0, this.bottom - this.top);
   }

   public boolean isDefaultTransform() {
      boolean var1;
      if (Float.isNaN(this.rotationX)
         && Float.isNaN(this.rotationY)
         && Float.isNaN(this.rotationZ)
         && Float.isNaN(this.translationX)
         && Float.isNaN(this.translationY)
         && Float.isNaN(this.translationZ)
         && Float.isNaN(this.scaleX)
         && Float.isNaN(this.scaleY)
         && Float.isNaN(this.alpha)) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   void logv(String var1) {
      StackTraceElement var3 = new Throwable().getStackTrace()[1];
      StringBuilder var2 = new StringBuilder();
      var2.append(".(");
      var2.append(var3.getFileName());
      var2.append(":");
      var2.append(var3.getLineNumber());
      var2.append(") ");
      var2.append(var3.getMethodName());
      String var5 = var2.toString();
      StringBuilder var8 = new StringBuilder();
      var8.append(var5);
      var8.append(" ");
      var8.append(this.hashCode() % 1000);
      String var6 = var8.toString();
      String var7;
      if (this.widget != null) {
         StringBuilder var9 = new StringBuilder();
         var9.append(var6);
         var9.append("/");
         var9.append(this.widget.hashCode() % 1000);
         var7 = var9.toString();
      } else {
         StringBuilder var10 = new StringBuilder();
         var10.append(var6);
         var10.append("/NULL");
         var7 = var10.toString();
      }

      PrintStream var4 = System.out;
      StringBuilder var11 = new StringBuilder();
      var11.append(var7);
      var11.append(" ");
      var11.append(var1);
      var4.println(var11.toString());
   }

   void parseCustom(CLElement var1) throws CLParsingException {
      CLObject var6 = (CLObject)var1;
      int var3 = var6.size();

      for (int var2 = 0; var2 < var3; var2++) {
         CLKey var7 = (CLKey)var6.get(var2);
         var7.content();
         CLElement var5 = var7.getValue();
         String var8 = var5.content();
         if (var8.matches("#[0-9a-fA-F]+")) {
            int var4 = Integer.parseInt(var8.substring(1), 16);
            this.setCustomAttribute(var7.content(), 902, var4);
         } else if (var5 instanceof CLNumber) {
            this.setCustomAttribute(var7.content(), 901, var5.getFloat());
         } else {
            this.setCustomAttribute(var7.content(), 903, var8);
         }
      }
   }

   void printCustomAttributes() {
      StackTraceElement var2 = new Throwable().getStackTrace()[1];
      StringBuilder var1 = new StringBuilder();
      var1.append(".(");
      var1.append(var2.getFileName());
      var1.append(":");
      var1.append(var2.getLineNumber());
      var1.append(") ");
      var1.append(var2.getMethodName());
      String var9 = var1.toString();
      var1 = new StringBuilder();
      var1.append(var9);
      var1.append(" ");
      var1.append(this.hashCode() % 1000);
      String var7 = var1.toString();
      String var8;
      if (this.widget != null) {
         StringBuilder var10 = new StringBuilder();
         var10.append(var7);
         var10.append("/");
         var10.append(this.widget.hashCode() % 1000);
         var10.append(" ");
         var8 = var10.toString();
      } else {
         StringBuilder var11 = new StringBuilder();
         var11.append(var7);
         var11.append("/NULL ");
         var8 = var11.toString();
      }

      HashMap var12 = this.mCustom;
      if (var12 != null) {
         for (String var4 : var12.keySet()) {
            PrintStream var5 = System.out;
            StringBuilder var3 = new StringBuilder();
            var3.append(var8);
            var3.append(this.mCustom.get(var4).toString());
            var5.println(var3.toString());
         }
      }
   }

   public StringBuilder serialize(StringBuilder var1) {
      return this.serialize(var1, false);
   }

   public StringBuilder serialize(StringBuilder var1, boolean var2) {
      var1.append("{\n");
      add(var1, "left", this.left);
      add(var1, "top", this.top);
      add(var1, "right", this.right);
      add(var1, "bottom", this.bottom);
      add(var1, "pivotX", this.pivotX);
      add(var1, "pivotY", this.pivotY);
      add(var1, "rotationX", this.rotationX);
      add(var1, "rotationY", this.rotationY);
      add(var1, "rotationZ", this.rotationZ);
      add(var1, "translationX", this.translationX);
      add(var1, "translationY", this.translationY);
      add(var1, "translationZ", this.translationZ);
      add(var1, "scaleX", this.scaleX);
      add(var1, "scaleY", this.scaleY);
      add(var1, "alpha", this.alpha);
      add(var1, "visibility", this.visibility);
      add(var1, "interpolatedPos", this.interpolatedPos);
      if (this.widget != null) {
         ConstraintAnchor.Type[] var5 = ConstraintAnchor.Type.values();
         int var4 = var5.length;

         for (int var3 = 0; var3 < var4; var3++) {
            this.serializeAnchor(var1, var5[var3]);
         }
      }

      if (var2) {
         add(var1, "phone_orientation", phone_orientation);
      }

      if (var2) {
         add(var1, "phone_orientation", phone_orientation);
      }

      if (this.mCustom.size() != 0) {
         var1.append("custom : {\n");

         for (String var6 : this.mCustom.keySet()) {
            CustomVariable var7 = this.mCustom.get(var6);
            var1.append(var6);
            var1.append(": ");
            switch (var7.getType()) {
               case 900:
                  var1.append(var7.getIntegerValue());
                  var1.append(",\n");
                  break;
               case 901:
               case 905:
                  var1.append(var7.getFloatValue());
                  var1.append(",\n");
                  break;
               case 902:
                  var1.append("'");
                  var1.append(CustomVariable.colorString(var7.getIntegerValue()));
                  var1.append("',\n");
                  break;
               case 903:
                  var1.append("'");
                  var1.append(var7.getStringValue());
                  var1.append("',\n");
                  break;
               case 904:
                  var1.append("'");
                  var1.append(var7.getBooleanValue());
                  var1.append("',\n");
            }
         }

         var1.append("}\n");
      }

      var1.append("}\n");
      return var1;
   }

   public void setCustomAttribute(String var1, int var2, float var3) {
      if (this.mCustom.containsKey(var1)) {
         this.mCustom.get(var1).setFloatValue(var3);
      } else {
         this.mCustom.put(var1, new CustomVariable(var1, var2, var3));
      }
   }

   public void setCustomAttribute(String var1, int var2, int var3) {
      if (this.mCustom.containsKey(var1)) {
         this.mCustom.get(var1).setIntValue(var3);
      } else {
         this.mCustom.put(var1, new CustomVariable(var1, var2, var3));
      }
   }

   public void setCustomAttribute(String var1, int var2, String var3) {
      if (this.mCustom.containsKey(var1)) {
         this.mCustom.get(var1).setStringValue(var3);
      } else {
         this.mCustom.put(var1, new CustomVariable(var1, var2, var3));
      }
   }

   public void setCustomAttribute(String var1, int var2, boolean var3) {
      if (this.mCustom.containsKey(var1)) {
         this.mCustom.get(var1).setBooleanValue(var3);
      } else {
         this.mCustom.put(var1, new CustomVariable(var1, var2, var3));
      }
   }

   public void setCustomValue(CustomAttribute var1, float[] var2) {
   }

   public boolean setValue(String var1, CLElement var2) throws CLParsingException {
      var1.hashCode();
      int var4 = var1.hashCode();
      byte var3 = -1;
      switch (var4) {
         case -1881940865:
            if (var1.equals("phone_orientation")) {
               var3 = 0;
            }
            break;
         case -1383228885:
            if (var1.equals("bottom")) {
               var3 = 1;
            }
            break;
         case -1349088399:
            if (var1.equals("custom")) {
               var3 = 2;
            }
            break;
         case -1249320806:
            if (var1.equals("rotationX")) {
               var3 = 3;
            }
            break;
         case -1249320805:
            if (var1.equals("rotationY")) {
               var3 = 4;
            }
            break;
         case -1249320804:
            if (var1.equals("rotationZ")) {
               var3 = 5;
            }
            break;
         case -1225497657:
            if (var1.equals("translationX")) {
               var3 = 6;
            }
            break;
         case -1225497656:
            if (var1.equals("translationY")) {
               var3 = 7;
            }
            break;
         case -1225497655:
            if (var1.equals("translationZ")) {
               var3 = 8;
            }
            break;
         case -987906986:
            if (var1.equals("pivotX")) {
               var3 = 9;
            }
            break;
         case -987906985:
            if (var1.equals("pivotY")) {
               var3 = 10;
            }
            break;
         case -908189618:
            if (var1.equals("scaleX")) {
               var3 = 11;
            }
            break;
         case -908189617:
            if (var1.equals("scaleY")) {
               var3 = 12;
            }
            break;
         case 115029:
            if (var1.equals("top")) {
               var3 = 13;
            }
            break;
         case 3317767:
            if (var1.equals("left")) {
               var3 = 14;
            }
            break;
         case 92909918:
            if (var1.equals("alpha")) {
               var3 = 15;
            }
            break;
         case 108511772:
            if (var1.equals("right")) {
               var3 = 16;
            }
            break;
         case 642850769:
            if (var1.equals("interpolatedPos")) {
               var3 = 17;
            }
      }

      switch (var3) {
         case 0:
            phone_orientation = var2.getFloat();
            break;
         case 1:
            this.bottom = var2.getInt();
            break;
         case 2:
            this.parseCustom(var2);
            break;
         case 3:
            this.rotationX = var2.getFloat();
            break;
         case 4:
            this.rotationY = var2.getFloat();
            break;
         case 5:
            this.rotationZ = var2.getFloat();
            break;
         case 6:
            this.translationX = var2.getFloat();
            break;
         case 7:
            this.translationY = var2.getFloat();
            break;
         case 8:
            this.translationZ = var2.getFloat();
            break;
         case 9:
            this.pivotX = var2.getFloat();
            break;
         case 10:
            this.pivotY = var2.getFloat();
            break;
         case 11:
            this.scaleX = var2.getFloat();
            break;
         case 12:
            this.scaleY = var2.getFloat();
            break;
         case 13:
            this.top = var2.getInt();
            break;
         case 14:
            this.left = var2.getInt();
            break;
         case 15:
            this.alpha = var2.getFloat();
            break;
         case 16:
            this.right = var2.getInt();
            break;
         case 17:
            this.interpolatedPos = var2.getFloat();
            break;
         default:
            return false;
      }

      return true;
   }

   public WidgetFrame update() {
      ConstraintWidget var1 = this.widget;
      if (var1 != null) {
         this.left = var1.getLeft();
         this.top = this.widget.getTop();
         this.right = this.widget.getRight();
         this.bottom = this.widget.getBottom();
         this.updateAttributes(this.widget.frame);
      }

      return this;
   }

   public WidgetFrame update(ConstraintWidget var1) {
      if (var1 == null) {
         return this;
      } else {
         this.widget = var1;
         this.update();
         return this;
      }
   }

   public void updateAttributes(WidgetFrame var1) {
      this.pivotX = var1.pivotX;
      this.pivotY = var1.pivotY;
      this.rotationX = var1.rotationX;
      this.rotationY = var1.rotationY;
      this.rotationZ = var1.rotationZ;
      this.translationX = var1.translationX;
      this.translationY = var1.translationY;
      this.translationZ = var1.translationZ;
      this.scaleX = var1.scaleX;
      this.scaleY = var1.scaleY;
      this.alpha = var1.alpha;
      this.visibility = var1.visibility;
      this.mCustom.clear();
      if (var1 != null) {
         for (CustomVariable var3 : var1.mCustom.values()) {
            this.mCustom.put(var3.getName(), var3.copy());
         }
      }
   }

   public int width() {
      return Math.max(0, this.right - this.left);
   }
}
