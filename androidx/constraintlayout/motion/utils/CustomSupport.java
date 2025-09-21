package androidx.constraintlayout.motion.utils;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.View;
import androidx.constraintlayout.motion.widget.Debug;
import androidx.constraintlayout.widget.ConstraintAttribute;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public class CustomSupport {
   private static final String TAG = "CustomSupport";

   private static int clamp(int var0) {
      var0 = (var0 & ~(var0 >> 31)) - 255;
      return (var0 & var0 >> 31) + 255;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public static void setInterpolatedValue(ConstraintAttribute var0, View var1, float[] var2) {
      Class var9 = var1.getClass();
      StringBuilder var8 = new StringBuilder();
      var8.append("set");
      var8.append(var0.getName());
      String var51 = var8.toString();

      NoSuchMethodException var54;
      label138: {
         label139: {
            label113: {
               int var3;
               try {
                  var3 = <unrepresentable>.$SwitchMap$androidx$constraintlayout$widget$ConstraintAttribute$AttributeType[var0.getType().ordinal()];
               } catch (NoSuchMethodException var34) {
                  var54 = var34;
                  boolean var56 = false;
                  break label138;
               } catch (IllegalAccessException var35) {
                  var53 = var35;
                  boolean var55 = false;
                  break label139;
               } catch (InvocationTargetException var36) {
                  var10000 = var36;
                  boolean var10001 = false;
                  break label113;
               }

               boolean var7 = true;
               switch (var3) {
                  case 1:
                     try {
                        var9.getMethod(var51, int.class).invoke(var1, (int)var2[0]);
                        return;
                     } catch (NoSuchMethodException var31) {
                        var54 = var31;
                        boolean var80 = false;
                        break label138;
                     } catch (IllegalAccessException var32) {
                        var53 = var32;
                        boolean var79 = false;
                        break label139;
                     } catch (InvocationTargetException var33) {
                        var10000 = var33;
                        boolean var78 = false;
                        break;
                     }
                  case 2:
                     try {
                        var9.getMethod(var51, float.class).invoke(var1, var2[0]);
                        return;
                     } catch (NoSuchMethodException var28) {
                        var54 = var28;
                        boolean var77 = false;
                        break label138;
                     } catch (IllegalAccessException var29) {
                        var53 = var29;
                        boolean var76 = false;
                        break label139;
                     } catch (InvocationTargetException var30) {
                        var10000 = var30;
                        boolean var75 = false;
                        break;
                     }
                  case 3:
                     try {
                        Method var39 = var9.getMethod(var51, Drawable.class);
                        int var49 = clamp((int)((float)Math.pow((double)var2[0], 0.45454545454545453) * 255.0F));
                        int var6 = clamp((int)((float)Math.pow((double)var2[1], 0.45454545454545453) * 255.0F));
                        var3 = clamp((int)((float)Math.pow((double)var2[2], 0.45454545454545453) * 255.0F));
                        int var50 = clamp((int)(var2[3] * 255.0F));
                        ColorDrawable var44 = new ColorDrawable();
                        var44.setColor(var49 << 16 | var50 << 24 | var6 << 8 | var3);
                        var39.invoke(var1, var44);
                        return;
                     } catch (NoSuchMethodException var25) {
                        var54 = var25;
                        boolean var74 = false;
                        break label138;
                     } catch (IllegalAccessException var26) {
                        var53 = var26;
                        boolean var73 = false;
                        break label139;
                     } catch (InvocationTargetException var27) {
                        var10000 = var27;
                        boolean var72 = false;
                        break;
                     }
                  case 4:
                     try {
                        Method var38 = var9.getMethod(var51, int.class);
                        int var4 = clamp((int)((float)Math.pow((double)var2[0], 0.45454545454545453) * 255.0F));
                        int var5 = clamp((int)((float)Math.pow((double)var2[1], 0.45454545454545453) * 255.0F));
                        var3 = clamp((int)((float)Math.pow((double)var2[2], 0.45454545454545453) * 255.0F));
                        var38.invoke(var1, var4 << 16 | clamp((int)(var2[3] * 255.0F)) << 24 | var5 << 8 | var3);
                        return;
                     } catch (NoSuchMethodException var22) {
                        var54 = var22;
                        boolean var71 = false;
                        break label138;
                     } catch (IllegalAccessException var23) {
                        var53 = var23;
                        boolean var70 = false;
                        break label139;
                     } catch (InvocationTargetException var24) {
                        var10000 = var24;
                        boolean var69 = false;
                        break;
                     }
                  case 5:
                     try {
                        StringBuilder var52 = new StringBuilder();
                        var52.append("unable to interpolate strings ");
                        var52.append(var0.getName());
                        RuntimeException var43 = new RuntimeException(var52.toString());
                        throw var43;
                     } catch (NoSuchMethodException var19) {
                        var54 = var19;
                        boolean var68 = false;
                        break label138;
                     } catch (IllegalAccessException var20) {
                        var53 = var20;
                        boolean var67 = false;
                        break label139;
                     } catch (InvocationTargetException var21) {
                        var10000 = var21;
                        boolean var66 = false;
                        break;
                     }
                  case 6:
                     try {
                        var37 = var9.getMethod(var51, boolean.class);
                     } catch (NoSuchMethodException var16) {
                        var54 = var16;
                        boolean var62 = false;
                        break label138;
                     } catch (IllegalAccessException var17) {
                        var53 = var17;
                        boolean var61 = false;
                        break label139;
                     } catch (InvocationTargetException var18) {
                        var10000 = var18;
                        boolean var60 = false;
                        break;
                     }

                     if (!(var2[0] > 0.5F)) {
                        var7 = false;
                     }

                     try {
                        var37.invoke(var1, var7);
                        return;
                     } catch (NoSuchMethodException var13) {
                        var54 = var13;
                        boolean var65 = false;
                        break label138;
                     } catch (IllegalAccessException var14) {
                        var53 = var14;
                        boolean var64 = false;
                        break label139;
                     } catch (InvocationTargetException var15) {
                        var10000 = var15;
                        boolean var63 = false;
                        break;
                     }
                  case 7:
                     try {
                        var9.getMethod(var51, float.class).invoke(var1, var2[0]);
                        return;
                     } catch (NoSuchMethodException var10) {
                        var54 = var10;
                        boolean var59 = false;
                        break label138;
                     } catch (IllegalAccessException var11) {
                        var53 = var11;
                        boolean var58 = false;
                        break label139;
                     } catch (InvocationTargetException var12) {
                        var10000 = var12;
                        boolean var57 = false;
                        break;
                     }
                  default:
                     return;
               }
            }

            InvocationTargetException var40 = var10000;
            var40.printStackTrace();
            return;
         }

         IllegalAccessException var45 = var53;
         StringBuilder var41 = new StringBuilder();
         var41.append("cannot access method ");
         var41.append(var51);
         var41.append(" on View \"");
         var41.append(Debug.getName(var1));
         var41.append("\"");
         Log.e("CustomSupport", var41.toString());
         var45.printStackTrace();
         return;
      }

      NoSuchMethodException var42 = var54;
      StringBuilder var46 = new StringBuilder();
      var46.append("no method ");
      var46.append(var51);
      var46.append(" on View \"");
      var46.append(Debug.getName(var1));
      var46.append("\"");
      Log.e("CustomSupport", var46.toString());
      var42.printStackTrace();
   }
}
