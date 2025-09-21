package androidx.constraintlayout.core.motion.utils;

import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintStream;
import java.net.Socket;

public class Utils {
   static Utils.DebugHandle ourHandle;

   private static int clamp(int var0) {
      var0 = (var0 & ~(var0 >> 31)) - 255;
      return (var0 & var0 >> 31) + 255;
   }

   public static void log(String var0) {
      StackTraceElement var1 = new Throwable().getStackTrace()[1];
      String var2 = var1.getMethodName();
      StringBuilder var3 = new StringBuilder();
      var3.append(var2);
      var3.append("                  ");
      var2 = var3.toString().substring(0, 17);
      String var9 = "    ".substring(Integer.toString(var1.getLineNumber()).length());
      StringBuilder var4 = new StringBuilder();
      var4.append(".(");
      var4.append(var1.getFileName());
      var4.append(":");
      var4.append(var1.getLineNumber());
      var4.append(")");
      var4.append(var9);
      var4.append(var2);
      String var5 = var4.toString();
      PrintStream var7 = System.out;
      var3 = new StringBuilder();
      var3.append(var5);
      var3.append(" ");
      var3.append(var0);
      var7.println(var3.toString());
      Utils.DebugHandle var8 = ourHandle;
      if (var8 != null) {
         var3 = new StringBuilder();
         var3.append(var5);
         var3.append(" ");
         var3.append(var0);
         var8.message(var3.toString());
      }
   }

   public static void log(String var0, String var1) {
      PrintStream var2 = System.out;
      StringBuilder var3 = new StringBuilder();
      var3.append(var0);
      var3.append(" : ");
      var3.append(var1);
      var2.println(var3.toString());
   }

   public static void logStack(String var0, int var1) {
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
         var11.append(var5[var9].getMethodName());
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

   public static void loge(String var0, String var1) {
      PrintStream var3 = System.err;
      StringBuilder var2 = new StringBuilder();
      var2.append(var0);
      var2.append(" : ");
      var2.append(var1);
      var3.println(var2.toString());
   }

   public static int rgbaTocColor(float var0, float var1, float var2, float var3) {
      int var4 = clamp((int)(var0 * 255.0F));
      int var6 = clamp((int)(var1 * 255.0F));
      int var5 = clamp((int)(var2 * 255.0F));
      return var4 << 16 | clamp((int)(var3 * 255.0F)) << 24 | var6 << 8 | var5;
   }

   public static void setDebugHandle(Utils.DebugHandle var0) {
      ourHandle = var0;
   }

   public static void socketSend(String var0) {
      try {
         Socket var1 = new Socket("127.0.0.1", 5327);
         OutputStream var3 = var1.getOutputStream();
         var3.write(var0.getBytes());
         var3.close();
      } catch (IOException var2) {
         var2.printStackTrace();
      }
   }

   public int getInterpolatedColor(float[] var1) {
      int var3 = clamp((int)((float)Math.pow((double)var1[0], 0.45454545454545453) * 255.0F));
      int var2 = clamp((int)((float)Math.pow((double)var1[1], 0.45454545454545453) * 255.0F));
      int var4 = clamp((int)((float)Math.pow((double)var1[2], 0.45454545454545453) * 255.0F));
      return clamp((int)(var1[3] * 255.0F)) << 24 | var3 << 16 | var2 << 8 | var4;
   }

   public interface DebugHandle {
      void message(String var1);
   }
}
