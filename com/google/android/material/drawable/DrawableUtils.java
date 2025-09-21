package com.google.android.material.drawable;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources.NotFoundException;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuff.Mode;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build.VERSION;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Xml;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import org.xmlpull.v1.XmlPullParserException;

public final class DrawableUtils {
   private DrawableUtils() {
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public static AttributeSet parseDrawableXml(Context var0, int var1, CharSequence var2) {
      label61: {
         XmlPullParserException var21;
         label60: {
            label59: {
               try {
                  var15 = var0.getResources().getXml(var1);
               } catch (XmlPullParserException var13) {
                  var21 = var13;
                  boolean var22 = false;
                  break label60;
               } catch (IOException var14) {
                  var10000 = var14;
                  boolean var10001 = false;
                  break label59;
               }

               while (true) {
                  int var3;
                  try {
                     var3 = var15.next();
                  } catch (XmlPullParserException var11) {
                     var21 = var11;
                     boolean var24 = false;
                     break label60;
                  } catch (IOException var12) {
                     var10000 = var12;
                     boolean var23 = false;
                     break;
                  }

                  if (var3 == 2 || var3 == 1) {
                     if (var3 == 2) {
                        try {
                           if (TextUtils.equals(var15.getName(), var2)) {
                              return Xml.asAttributeSet(var15);
                           }
                        } catch (XmlPullParserException var7) {
                           var21 = var7;
                           boolean var26 = false;
                           break label60;
                        } catch (IOException var8) {
                           var10000 = var8;
                           boolean var25 = false;
                           break;
                        }

                        try {
                           StringBuilder var4 = new StringBuilder();
                           var4.append("Must have a <");
                           var4.append((Object)var2);
                           var4.append("> start tag");
                           XmlPullParserException var16 = new XmlPullParserException(var4.toString());
                           throw var16;
                        } catch (XmlPullParserException var5) {
                           var21 = var5;
                           boolean var28 = false;
                           break label60;
                        } catch (IOException var6) {
                           var10000 = var6;
                           boolean var27 = false;
                           break;
                        }
                     } else {
                        try {
                           XmlPullParserException var18 = new XmlPullParserException("No start tag found");
                           throw var18;
                        } catch (XmlPullParserException var9) {
                           var21 = var9;
                           boolean var30 = false;
                           break label60;
                        } catch (IOException var10) {
                           var10000 = var10;
                           boolean var29 = false;
                           break;
                        }
                     }
                  }
               }
            }

            var17 = var10000;
            break label61;
         }

         var17 = var21;
      }

      StringBuilder var19 = new StringBuilder();
      var19.append("Can't load badge resource ID #0x");
      var19.append(Integer.toHexString(var1));
      NotFoundException var20 = new NotFoundException(var19.toString());
      var20.initCause((Throwable)var17);
      throw var20;
   }

   public static void setRippleDrawableRadius(RippleDrawable var0, int var1) {
      if (VERSION.SDK_INT >= 23) {
         var0.setRadius(var1);
      } else {
         try {
            RippleDrawable.class.getDeclaredMethod("setMaxRadius", int.class).invoke(var0, var1);
            return;
         } catch (NoSuchMethodException var2) {
            var5 = var2;
         } catch (InvocationTargetException var3) {
            var5 = var3;
         } catch (IllegalAccessException var4) {
            var5 = var4;
         }

         throw new IllegalStateException("Couldn't set RippleDrawable radius", (Throwable)var5);
      }
   }

   public static PorterDuffColorFilter updateTintFilter(Drawable var0, ColorStateList var1, Mode var2) {
      return var1 != null && var2 != null ? new PorterDuffColorFilter(var1.getColorForState(var0.getState(), 0), var2) : null;
   }
}
