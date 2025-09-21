package com.gyf.immersionbar;

import android.app.Activity;
import android.os.Build.VERSION;
import android.view.View;
import android.view.Window;
import android.view.WindowManager.LayoutParams;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

class SpecialBarFontUtils {
   private static int SYSTEM_UI_FLAG_LIGHT_STATUS_BAR;
   private static Method mSetStatusBarColorIcon;
   private static Method mSetStatusBarDarkIcon;
   private static Field mStatusBarColorFiled;

   static {
      try {
         mSetStatusBarColorIcon = Activity.class.getMethod("setStatusBarDarkIcon", int.class);
      } catch (NoSuchMethodException var4) {
      }

      try {
         mSetStatusBarDarkIcon = Activity.class.getMethod("setStatusBarDarkIcon", boolean.class);
      } catch (NoSuchMethodException var3) {
      }

      try {
         mStatusBarColorFiled = LayoutParams.class.getField("statusBarColor");
      } catch (NoSuchFieldException var2) {
      }

      try {
         SYSTEM_UI_FLAG_LIGHT_STATUS_BAR = View.class.getField("SYSTEM_UI_FLAG_LIGHT_STATUS_BAR").getInt(null);
      } catch (IllegalAccessException | NoSuchFieldException var1) {
      }
   }

   private static boolean changeMeizuFlag(LayoutParams param0, String param1, boolean param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 0
      // 01: invokevirtual java/lang/Object.getClass ()Ljava/lang/Class;
      // 04: aload 1
      // 05: invokevirtual java/lang/Class.getDeclaredField (Ljava/lang/String;)Ljava/lang/reflect/Field;
      // 08: astore 1
      // 09: aload 1
      // 0a: bipush 1
      // 0b: invokevirtual java/lang/reflect/Field.setAccessible (Z)V
      // 0e: aload 1
      // 0f: aload 0
      // 10: invokevirtual java/lang/reflect/Field.getInt (Ljava/lang/Object;)I
      // 13: istore 3
      // 14: aload 0
      // 15: invokevirtual java/lang/Object.getClass ()Ljava/lang/Class;
      // 18: ldc "meizuFlags"
      // 1a: invokevirtual java/lang/Class.getDeclaredField (Ljava/lang/String;)Ljava/lang/reflect/Field;
      // 1d: astore 1
      // 1e: aload 1
      // 1f: bipush 1
      // 20: invokevirtual java/lang/reflect/Field.setAccessible (Z)V
      // 23: aload 1
      // 24: aload 0
      // 25: invokevirtual java/lang/reflect/Field.getInt (Ljava/lang/Object;)I
      // 28: istore 4
      // 2a: iload 2
      // 2b: ifeq 36
      // 2e: iload 3
      // 2f: iload 4
      // 31: ior
      // 32: istore 3
      // 33: goto 3d
      // 36: iload 3
      // 37: bipush -1
      // 38: ixor
      // 39: iload 4
      // 3b: iand
      // 3c: istore 3
      // 3d: iload 4
      // 3f: iload 3
      // 40: if_icmpeq 68
      // 43: aload 1
      // 44: aload 0
      // 45: iload 3
      // 46: invokevirtual java/lang/reflect/Field.setInt (Ljava/lang/Object;I)V
      // 49: bipush 1
      // 4a: ireturn
      // 4b: astore 0
      // 4c: aload 0
      // 4d: invokevirtual java/lang/Throwable.printStackTrace ()V
      // 50: goto 68
      // 53: astore 0
      // 54: aload 0
      // 55: invokevirtual java/lang/IllegalArgumentException.printStackTrace ()V
      // 58: goto 68
      // 5b: astore 0
      // 5c: aload 0
      // 5d: invokevirtual java/lang/IllegalAccessException.printStackTrace ()V
      // 60: goto 68
      // 63: astore 0
      // 64: aload 0
      // 65: invokevirtual java/lang/NoSuchFieldException.printStackTrace ()V
      // 68: bipush 0
      // 69: ireturn
   }

   static boolean isBlackColor(int var0, int var1) {
      boolean var2;
      if (toGrey(var0) < var1) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   static void setMIUIBarDark(Window var0, String var1, boolean var2) {
      if (var0 != null) {
         Class var4 = var0.getClass();

         int var3;
         try {
            Class var5 = Class.forName("android.view.MiuiWindowManager$LayoutParams");
            var3 = var5.getField(var1).getInt(var5);
            var9 = var4.getMethod("setExtraFlags", int.class, int.class);
         } catch (Exception var8) {
            boolean var10001 = false;
            return;
         }

         if (var2) {
            try {
               var9.invoke(var0, var3, var3);
            } catch (Exception var6) {
               boolean var10 = false;
            }
         } else {
            try {
               var9.invoke(var0, 0, var3);
            } catch (Exception var7) {
               boolean var11 = false;
            }
         }
      }
   }

   private static void setStatusBarColor(Window var0, int var1) {
      LayoutParams var2 = var0.getAttributes();
      Field var3 = mStatusBarColorFiled;
      if (var3 != null) {
         try {
            if (var3.getInt(var2) != var1) {
               mStatusBarColorFiled.set(var2, var1);
               var0.setAttributes(var2);
            }
         } catch (IllegalAccessException var4) {
            var4.printStackTrace();
         }
      }
   }

   public static void setStatusBarDarkIcon(Activity var0, int var1) {
      Method var3 = mSetStatusBarColorIcon;
      if (var3 != null) {
         try {
            var3.invoke(var0, var1);
         } catch (IllegalAccessException var4) {
            var4.printStackTrace();
         } catch (InvocationTargetException var5) {
            var5.printStackTrace();
         }
      } else {
         boolean var2 = isBlackColor(var1, 50);
         if (mStatusBarColorFiled != null) {
            setStatusBarDarkIcon(var0, var2, var2);
            setStatusBarDarkIcon(var0.getWindow(), var1);
         } else {
            setStatusBarDarkIcon(var0, var2);
         }
      }
   }

   public static void setStatusBarDarkIcon(Activity var0, boolean var1) {
      setStatusBarDarkIcon(var0, var1, true);
   }

   private static void setStatusBarDarkIcon(Activity var0, boolean var1, boolean var2) {
      Method var3 = mSetStatusBarDarkIcon;
      if (var3 != null) {
         try {
            var3.invoke(var0, var1);
         } catch (IllegalAccessException var4) {
            var4.printStackTrace();
         } catch (InvocationTargetException var5) {
            var5.printStackTrace();
         }
      } else if (var2) {
         setStatusBarDarkIcon(var0.getWindow(), var1);
      }
   }

   private static void setStatusBarDarkIcon(View var0, boolean var1) {
      int var3 = var0.getSystemUiVisibility();
      int var2;
      if (var1) {
         var2 = SYSTEM_UI_FLAG_LIGHT_STATUS_BAR | var3;
      } else {
         var2 = ~SYSTEM_UI_FLAG_LIGHT_STATUS_BAR & var3;
      }

      if (var2 != var3) {
         var0.setSystemUiVisibility(var2);
      }
   }

   public static void setStatusBarDarkIcon(Window var0, int var1) {
      try {
         setStatusBarColor(var0, var1);
         if (VERSION.SDK_INT > 22) {
            setStatusBarDarkIcon(var0.getDecorView(), true);
         }
      } catch (Exception var2) {
         var2.printStackTrace();
      }
   }

   public static void setStatusBarDarkIcon(Window var0, boolean var1) {
      if (VERSION.SDK_INT < 23) {
         changeMeizuFlag(var0.getAttributes(), "MEIZU_FLAG_DARK_STATUS_BAR_ICON", var1);
      } else {
         setStatusBarDarkIcon(var0.getDecorView(), var1);
         setStatusBarColor(var0, 0);
      }
   }

   static int toGrey(int var0) {
      return ((var0 & 0xFF0000) >> 16) * 38 + ((0xFF00 & var0) >> 8) * 75 + (var0 & 0xFF) * 15 >> 7;
   }
}
