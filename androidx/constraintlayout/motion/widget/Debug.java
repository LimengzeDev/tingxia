package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewGroup.LayoutParams;
import java.io.PrintStream;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.nio.CharBuffer;

public class Debug {
   public static void dumpLayoutParams(LayoutParams var0, String var1) {
      StackTraceElement var3 = new Throwable().getStackTrace()[1];
      StringBuilder var4 = new StringBuilder();
      var4.append(".(");
      var4.append(var3.getFileName());
      var4.append(":");
      var4.append(var3.getLineNumber());
      var4.append(") ");
      var4.append(var1);
      var4.append("  ");
      var1 = var4.toString();
      PrintStream var11 = System.out;
      var4 = new StringBuilder();
      var4.append(" >>>>>>>>>>>>>>>>>>. dump ");
      var4.append(var1);
      var4.append("  ");
      var4.append(var0.getClass().getName());
      var11.println(var4.toString());
      Field[] var12 = var0.getClass().getFields();

      for (int var2 = 0; var2 < var12.length; var2++) {
         Field var5 = var12[var2];

         try {
            Object var15 = var5.get(var0);
            String var16 = var5.getName();
            if (var16.contains("To") && !var15.toString().equals("-1")) {
               PrintStream var7 = System.out;
               StringBuilder var6 = new StringBuilder();
               var6.append(var1);
               var6.append("       ");
               var6.append(var16);
               var6.append(" ");
               var6.append(var15);
               var7.println(var6.toString());
            }
         } catch (IllegalAccessException var8) {
         }
      }

      PrintStream var13 = System.out;
      StringBuilder var9 = new StringBuilder();
      var9.append(" <<<<<<<<<<<<<<<<< dump ");
      var9.append(var1);
      var13.println(var9.toString());
   }

   public static void dumpLayoutParams(ViewGroup var0, String var1) {
      StackTraceElement var6 = new Throwable().getStackTrace()[1];
      StringBuilder var5 = new StringBuilder();
      var5.append(".(");
      var5.append(var6.getFileName());
      var5.append(":");
      var5.append(var6.getLineNumber());
      var5.append(") ");
      var5.append(var1);
      var5.append("  ");
      String var14 = var5.toString();
      int var4 = var0.getChildCount();
      PrintStream var15 = System.out;
      StringBuilder var7 = new StringBuilder();
      var7.append(var1);
      var7.append(" children ");
      var7.append(var4);
      var15.println(var7.toString());

      for (int var2 = 0; var2 < var4; var2++) {
         View var16 = var0.getChildAt(var2);
         PrintStream var12 = System.out;
         var7 = new StringBuilder();
         var7.append(var14);
         var7.append("     ");
         var7.append(getName(var16));
         var12.println(var7.toString());
         LayoutParams var17 = var16.getLayoutParams();
         Field[] var13 = var17.getClass().getFields();

         for (int var3 = 0; var3 < var13.length; var3++) {
            Field var8 = var13[var3];

            try {
               Object var19 = var8.get(var17);
               if (var8.getName().contains("To") && !var19.toString().equals("-1")) {
                  PrintStream var10 = System.out;
                  StringBuilder var9 = new StringBuilder();
                  var9.append(var14);
                  var9.append("       ");
                  var9.append(var8.getName());
                  var9.append(" ");
                  var9.append(var19);
                  var10.println(var9.toString());
               }
            } catch (IllegalAccessException var11) {
            }
         }
      }
   }

   public static void dumpPoc(Object var0) {
      StackTraceElement var3 = new Throwable().getStackTrace()[1];
      StringBuilder var2 = new StringBuilder();
      var2.append(".(");
      var2.append(var3.getFileName());
      var2.append(":");
      var2.append(var3.getLineNumber());
      var2.append(")");
      String var12 = var2.toString();
      Class var11 = var0.getClass();
      PrintStream var4 = System.out;
      StringBuilder var5 = new StringBuilder();
      var5.append(var12);
      var5.append("------------- ");
      var5.append(var11.getName());
      var5.append(" --------------------");
      var4.println(var5.toString());
      Field[] var13 = var11.getFields();

      for (int var1 = 0; var1 < var13.length; var1++) {
         Field var8 = var13[var1];

         try {
            Object var6 = var8.get(var0);
            if (var8.getName().startsWith("layout_constraint")
               && (!(var6 instanceof Integer) || !var6.toString().equals("-1"))
               && (!(var6 instanceof Integer) || !var6.toString().equals("0"))
               && (!(var6 instanceof Float) || !var6.toString().equals("1.0"))
               && (!(var6 instanceof Float) || !var6.toString().equals("0.5"))) {
               PrintStream var7 = System.out;
               var5 = new StringBuilder();
               var5.append(var12);
               var5.append("    ");
               var5.append(var8.getName());
               var5.append(" ");
               var5.append(var6);
               var7.println(var5.toString());
            }
         } catch (IllegalAccessException var9) {
         }
      }

      var0 = System.out;
      StringBuilder var14 = new StringBuilder();
      var14.append(var12);
      var14.append("------------- ");
      var14.append(var11.getSimpleName());
      var14.append(" --------------------");
      var0.println(var14.toString());
   }

   public static String getActionType(MotionEvent var0) {
      int var2 = var0.getAction();
      Field[] var5 = MotionEvent.class.getFields();

      for (int var1 = 0; var1 < var5.length; var1++) {
         Field var3 = var5[var1];

         try {
            if (Modifier.isStatic(var3.getModifiers()) && var3.getType().equals(int.class) && var3.getInt(null) == var2) {
               return var3.getName();
            }
         } catch (IllegalAccessException var4) {
         }
      }

      return "---";
   }

   public static String getCallFrom(int var0) {
      StackTraceElement var1 = new Throwable().getStackTrace()[var0 + 2];
      StringBuilder var2 = new StringBuilder();
      var2.append(".(");
      var2.append(var1.getFileName());
      var2.append(":");
      var2.append(var1.getLineNumber());
      var2.append(")");
      return var2.toString();
   }

   public static String getLoc() {
      StackTraceElement var1 = new Throwable().getStackTrace()[1];
      StringBuilder var0 = new StringBuilder();
      var0.append(".(");
      var0.append(var1.getFileName());
      var0.append(":");
      var0.append(var1.getLineNumber());
      var0.append(") ");
      var0.append(var1.getMethodName());
      var0.append("()");
      return var0.toString();
   }

   public static String getLocation() {
      StackTraceElement var0 = new Throwable().getStackTrace()[1];
      StringBuilder var1 = new StringBuilder();
      var1.append(".(");
      var1.append(var0.getFileName());
      var1.append(":");
      var1.append(var0.getLineNumber());
      var1.append(")");
      return var1.toString();
   }

   public static String getLocation2() {
      StackTraceElement var1 = new Throwable().getStackTrace()[2];
      StringBuilder var0 = new StringBuilder();
      var0.append(".(");
      var0.append(var1.getFileName());
      var0.append(":");
      var0.append(var1.getLineNumber());
      var0.append(")");
      return var0.toString();
   }

   public static String getName(Context var0, int var1) {
      if (var1 != -1) {
         try {
            return var0.getResources().getResourceEntryName(var1);
         } catch (Exception var2) {
            StringBuilder var3 = new StringBuilder();
            var3.append("?");
            var3.append(var1);
            return var3.toString();
         }
      } else {
         return "UNKNOWN";
      }
   }

   public static String getName(Context param0, int[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: new java/lang/StringBuilder
      // 03: astore 3
      // 04: aload 3
      // 05: invokespecial java/lang/StringBuilder.<init> ()V
      // 08: aload 3
      // 09: aload 1
      // 0a: arraylength
      // 0b: invokevirtual java/lang/StringBuilder.append (I)Ljava/lang/StringBuilder;
      // 0e: pop
      // 0f: aload 3
      // 10: ldc "["
      // 12: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 15: pop
      // 16: aload 3
      // 17: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 1a: astore 3
      // 1b: bipush 0
      // 1c: istore 2
      // 1d: iload 2
      // 1e: aload 1
      // 1f: arraylength
      // 20: if_icmpge a6
      // 23: new java/lang/StringBuilder
      // 26: astore 4
      // 28: aload 4
      // 2a: invokespecial java/lang/StringBuilder.<init> ()V
      // 2d: aload 4
      // 2f: aload 3
      // 30: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 33: pop
      // 34: iload 2
      // 35: ifne 3e
      // 38: ldc ""
      // 3a: astore 3
      // 3b: goto 41
      // 3e: ldc " "
      // 40: astore 3
      // 41: aload 4
      // 43: aload 3
      // 44: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 47: pop
      // 48: aload 4
      // 4a: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 4d: astore 4
      // 4f: aload 0
      // 50: invokevirtual android/content/Context.getResources ()Landroid/content/res/Resources;
      // 53: aload 1
      // 54: iload 2
      // 55: iaload
      // 56: invokevirtual android/content/res/Resources.getResourceEntryName (I)Ljava/lang/String;
      // 59: astore 3
      // 5a: goto 81
      // 5d: astore 3
      // 5e: new java/lang/StringBuilder
      // 61: astore 3
      // 62: aload 3
      // 63: invokespecial java/lang/StringBuilder.<init> ()V
      // 66: aload 3
      // 67: ldc "? "
      // 69: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 6c: pop
      // 6d: aload 3
      // 6e: aload 1
      // 6f: iload 2
      // 70: iaload
      // 71: invokevirtual java/lang/StringBuilder.append (I)Ljava/lang/StringBuilder;
      // 74: pop
      // 75: aload 3
      // 76: ldc " "
      // 78: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 7b: pop
      // 7c: aload 3
      // 7d: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 80: astore 3
      // 81: new java/lang/StringBuilder
      // 84: astore 5
      // 86: aload 5
      // 88: invokespecial java/lang/StringBuilder.<init> ()V
      // 8b: aload 5
      // 8d: aload 4
      // 8f: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 92: pop
      // 93: aload 5
      // 95: aload 3
      // 96: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 99: pop
      // 9a: aload 5
      // 9c: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 9f: astore 3
      // a0: iinc 2 1
      // a3: goto 1d
      // a6: new java/lang/StringBuilder
      // a9: astore 0
      // aa: aload 0
      // ab: invokespecial java/lang/StringBuilder.<init> ()V
      // ae: aload 0
      // af: aload 3
      // b0: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // b3: pop
      // b4: aload 0
      // b5: ldc "]"
      // b7: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // ba: pop
      // bb: aload 0
      // bc: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // bf: astore 0
      // c0: aload 0
      // c1: areturn
      // c2: astore 0
      // c3: ldc "DEBUG"
      // c5: aload 0
      // c6: invokevirtual java/lang/Exception.toString ()Ljava/lang/String;
      // c9: invokestatic android/util/Log.v (Ljava/lang/String;Ljava/lang/String;)I
      // cc: pop
      // cd: ldc "UNKNOWN"
      // cf: areturn
   }

   public static String getName(View var0) {
      try {
         return var0.getContext().getResources().getResourceEntryName(var0.getId());
      } catch (Exception var1) {
         return "UNKNOWN";
      }
   }

   public static String getState(MotionLayout var0, int var1) {
      return getState(var0, var1, -1);
   }

   public static String getState(MotionLayout var0, int var1, int var2) {
      if (var1 == -1) {
         return "UNDEFINED";
      } else {
         String var4 = var0.getContext().getResources().getResourceEntryName(var1);
         String var3 = var4;
         if (var2 != -1) {
            String var5 = var4;
            if (var4.length() > var2) {
               var5 = var4.replaceAll("([^_])[aeiou]+", "$1");
            }

            var3 = var5;
            if (var5.length() > var2) {
               var1 = var5.replaceAll("[^_]", "").length();
               var3 = var5;
               if (var1 > 0) {
                  var1 = (var5.length() - var2) / var1;
                  StringBuilder var8 = new StringBuilder();
                  var8.append(CharBuffer.allocate(var1).toString().replace('\u0000', '.'));
                  var8.append("_");
                  var3 = var5.replaceAll(var8.toString(), "_");
               }
            }
         }

         return var3;
      }
   }

   public static void logStack(String var0, String var1, int var2) {
      StackTraceElement[] var6 = new Throwable().getStackTrace();
      int var4 = var6.length;
      byte var3 = 1;
      var4 = Math.min(var2, var4 - 1);
      String var5 = " ";

      for (int var9 = var3; var9 <= var4; var9++) {
         StackTraceElement var7 = var6[var9];
         StringBuilder var11 = new StringBuilder();
         var11.append(".(");
         var11.append(var6[var9].getFileName());
         var11.append(":");
         var11.append(var6[var9].getLineNumber());
         var11.append(") ");
         var11.append(var6[var9].getMethodName());
         String var12 = var11.toString();
         StringBuilder var8 = new StringBuilder();
         var8.append(var5);
         var8.append(" ");
         var5 = var8.toString();
         var8 = new StringBuilder();
         var8.append(var1);
         var8.append(var5);
         var8.append(var12);
         var8.append(var5);
         Log.v(var0, var8.toString());
      }
   }

   public static void printStack(String var0, int var1) {
      StackTraceElement[] var5 = new Throwable().getStackTrace();
      int var3 = var5.length;
      byte var2 = 1;
      var3 = Math.min(var1, var3 - 1);
      String var4 = " ";

      for (int var9 = var2; var9 <= var3; var9++) {
         StackTraceElement var6 = var5[var9];
         StringBuilder var11 = new StringBuilder();
         var11.append(".(");
         var11.append(var5[var9].getFileName());
         var11.append(":");
         var11.append(var5[var9].getLineNumber());
         var11.append(") ");
         String var12 = var11.toString();
         StringBuilder var7 = new StringBuilder();
         var7.append(var4);
         var7.append(" ");
         var4 = var7.toString();
         PrintStream var13 = System.out;
         StringBuilder var8 = new StringBuilder();
         var8.append(var0);
         var8.append(var4);
         var8.append(var12);
         var8.append(var4);
         var13.println(var8.toString());
      }
   }
}
