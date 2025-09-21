package androidx.constraintlayout.core.motion.utils;

import androidx.constraintlayout.core.motion.CustomAttribute;
import androidx.constraintlayout.core.motion.CustomVariable;
import java.io.PrintStream;
import java.util.Arrays;

public class KeyFrameArray {
   public static class CustomArray {
      private static final int EMPTY = 999;
      int count;
      int[] keys = new int[101];
      CustomAttribute[] values = new CustomAttribute[101];

      public CustomArray() {
         this.clear();
      }

      public void append(int var1, CustomAttribute var2) {
         if (this.values[var1] != null) {
            this.remove(var1);
         }

         this.values[var1] = var2;
         int[] var4 = this.keys;
         int var3 = this.count++;
         var4[var3] = var1;
         Arrays.sort(var4);
      }

      public void clear() {
         Arrays.fill(this.keys, 999);
         Arrays.fill(this.values, null);
         this.count = 0;
      }

      public void dump() {
         PrintStream var3 = System.out;
         StringBuilder var2 = new StringBuilder();
         var2.append("V: ");
         var2.append(Arrays.toString(Arrays.copyOf(this.keys, this.count)));
         var3.println(var2.toString());
         System.out.print("K: [");

         for (int var1 = 0; var1 < this.count; var1++) {
            PrintStream var4 = System.out;
            StringBuilder var6 = new StringBuilder();
            String var5;
            if (var1 == 0) {
               var5 = "";
            } else {
               var5 = ", ";
            }

            var6.append(var5);
            var6.append(this.valueAt(var1));
            var4.print(var6.toString());
         }

         System.out.println("]");
      }

      public int keyAt(int var1) {
         return this.keys[var1];
      }

      public void remove(int var1) {
         this.values[var1] = null;
         int var3 = 0;
         int var2 = 0;

         while (true) {
            int var4 = this.count;
            if (var3 >= var4) {
               this.count = var4 - 1;
               return;
            }

            int[] var5 = this.keys;
            var4 = var2;
            if (var1 == var5[var3]) {
               var5[var3] = 999;
               var4 = var2 + 1;
            }

            if (var3 != var4) {
               var5[var3] = var5[var4];
            }

            var2 = var4 + 1;
            var3++;
         }
      }

      public int size() {
         return this.count;
      }

      public CustomAttribute valueAt(int var1) {
         return this.values[this.keys[var1]];
      }
   }

   public static class CustomVar {
      private static final int EMPTY = 999;
      int count;
      int[] keys = new int[101];
      CustomVariable[] values = new CustomVariable[101];

      public CustomVar() {
         this.clear();
      }

      public void append(int var1, CustomVariable var2) {
         if (this.values[var1] != null) {
            this.remove(var1);
         }

         this.values[var1] = var2;
         int[] var4 = this.keys;
         int var3 = this.count++;
         var4[var3] = var1;
         Arrays.sort(var4);
      }

      public void clear() {
         Arrays.fill(this.keys, 999);
         Arrays.fill(this.values, null);
         this.count = 0;
      }

      public void dump() {
         PrintStream var3 = System.out;
         StringBuilder var2 = new StringBuilder();
         var2.append("V: ");
         var2.append(Arrays.toString(Arrays.copyOf(this.keys, this.count)));
         var3.println(var2.toString());
         System.out.print("K: [");

         for (int var1 = 0; var1 < this.count; var1++) {
            PrintStream var4 = System.out;
            StringBuilder var6 = new StringBuilder();
            String var5;
            if (var1 == 0) {
               var5 = "";
            } else {
               var5 = ", ";
            }

            var6.append(var5);
            var6.append(this.valueAt(var1));
            var4.print(var6.toString());
         }

         System.out.println("]");
      }

      public int keyAt(int var1) {
         return this.keys[var1];
      }

      public void remove(int var1) {
         this.values[var1] = null;
         int var3 = 0;
         int var2 = 0;

         while (true) {
            int var4 = this.count;
            if (var3 >= var4) {
               this.count = var4 - 1;
               return;
            }

            int[] var5 = this.keys;
            var4 = var2;
            if (var1 == var5[var3]) {
               var5[var3] = 999;
               var4 = var2 + 1;
            }

            if (var3 != var4) {
               var5[var3] = var5[var4];
            }

            var2 = var4 + 1;
            var3++;
         }
      }

      public int size() {
         return this.count;
      }

      public CustomVariable valueAt(int var1) {
         return this.values[this.keys[var1]];
      }
   }

   static class FloatArray {
      private static final int EMPTY = 999;
      int count;
      int[] keys = new int[101];
      float[][] values = new float[101][];

      public FloatArray() {
         this.clear();
      }

      public void append(int var1, float[] var2) {
         if (this.values[var1] != null) {
            this.remove(var1);
         }

         this.values[var1] = var2;
         int[] var4 = this.keys;
         int var3 = this.count++;
         var4[var3] = var1;
         Arrays.sort(var4);
      }

      public void clear() {
         Arrays.fill(this.keys, 999);
         Arrays.fill(this.values, null);
         this.count = 0;
      }

      public void dump() {
         PrintStream var2 = System.out;
         StringBuilder var3 = new StringBuilder();
         var3.append("V: ");
         var3.append(Arrays.toString(Arrays.copyOf(this.keys, this.count)));
         var2.println(var3.toString());
         System.out.print("K: [");

         for (int var1 = 0; var1 < this.count; var1++) {
            PrintStream var6 = System.out;
            StringBuilder var4 = new StringBuilder();
            String var5;
            if (var1 == 0) {
               var5 = "";
            } else {
               var5 = ", ";
            }

            var4.append(var5);
            var4.append(Arrays.toString(this.valueAt(var1)));
            var6.print(var4.toString());
         }

         System.out.println("]");
      }

      public int keyAt(int var1) {
         return this.keys[var1];
      }

      public void remove(int var1) {
         this.values[var1] = null;
         int var3 = 0;
         int var2 = 0;

         while (true) {
            int var4 = this.count;
            if (var3 >= var4) {
               this.count = var4 - 1;
               return;
            }

            int[] var5 = this.keys;
            var4 = var2;
            if (var1 == var5[var3]) {
               var5[var3] = 999;
               var4 = var2 + 1;
            }

            if (var3 != var4) {
               var5[var3] = var5[var4];
            }

            var2 = var4 + 1;
            var3++;
         }
      }

      public int size() {
         return this.count;
      }

      public float[] valueAt(int var1) {
         return this.values[this.keys[var1]];
      }
   }
}
