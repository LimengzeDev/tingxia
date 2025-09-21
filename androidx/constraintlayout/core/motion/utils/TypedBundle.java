package androidx.constraintlayout.core.motion.utils;

import java.util.Arrays;

public class TypedBundle {
   private static final int INITIAL_BOOLEAN = 4;
   private static final int INITIAL_FLOAT = 10;
   private static final int INITIAL_INT = 10;
   private static final int INITIAL_STRING = 5;
   int mCountBoolean;
   int mCountFloat;
   int mCountInt;
   int mCountString;
   int[] mTypeBoolean;
   int[] mTypeFloat;
   int[] mTypeInt = new int[10];
   int[] mTypeString;
   boolean[] mValueBoolean;
   float[] mValueFloat;
   int[] mValueInt = new int[10];
   String[] mValueString;

   public TypedBundle() {
      this.mCountInt = 0;
      this.mTypeFloat = new int[10];
      this.mValueFloat = new float[10];
      this.mCountFloat = 0;
      this.mTypeString = new int[5];
      this.mValueString = new String[5];
      this.mCountString = 0;
      this.mTypeBoolean = new int[4];
      this.mValueBoolean = new boolean[4];
      this.mCountBoolean = 0;
   }

   public void add(int var1, float var2) {
      int var3 = this.mCountFloat;
      int[] var4 = this.mTypeFloat;
      if (var3 >= var4.length) {
         this.mTypeFloat = Arrays.copyOf(var4, var4.length * 2);
         float[] var6 = this.mValueFloat;
         this.mValueFloat = Arrays.copyOf(var6, var6.length * 2);
      }

      var4 = this.mTypeFloat;
      var3 = this.mCountFloat;
      var4[var3] = var1;
      float[] var8 = this.mValueFloat;
      this.mCountFloat = var3 + 1;
      var8[var3] = var2;
   }

   public void add(int var1, int var2) {
      int var3 = this.mCountInt;
      int[] var4 = this.mTypeInt;
      if (var3 >= var4.length) {
         this.mTypeInt = Arrays.copyOf(var4, var4.length * 2);
         var4 = this.mValueInt;
         this.mValueInt = Arrays.copyOf(var4, var4.length * 2);
      }

      var4 = this.mTypeInt;
      var3 = this.mCountInt;
      var4[var3] = var1;
      var4 = this.mValueInt;
      this.mCountInt = var3 + 1;
      var4[var3] = var2;
   }

   public void add(int var1, String var2) {
      int var3 = this.mCountString;
      int[] var4 = this.mTypeString;
      if (var3 >= var4.length) {
         this.mTypeString = Arrays.copyOf(var4, var4.length * 2);
         String[] var6 = this.mValueString;
         this.mValueString = Arrays.copyOf(var6, var6.length * 2);
      }

      var4 = this.mTypeString;
      var3 = this.mCountString;
      var4[var3] = var1;
      String[] var8 = this.mValueString;
      this.mCountString = var3 + 1;
      var8[var3] = var2;
   }

   public void add(int var1, boolean var2) {
      int var3 = this.mCountBoolean;
      int[] var4 = this.mTypeBoolean;
      if (var3 >= var4.length) {
         this.mTypeBoolean = Arrays.copyOf(var4, var4.length * 2);
         boolean[] var6 = this.mValueBoolean;
         this.mValueBoolean = Arrays.copyOf(var6, var6.length * 2);
      }

      var4 = this.mTypeBoolean;
      var3 = this.mCountBoolean;
      var4[var3] = var1;
      boolean[] var8 = this.mValueBoolean;
      this.mCountBoolean = var3 + 1;
      var8[var3] = var2;
   }

   public void addIfNotNull(int var1, String var2) {
      if (var2 != null) {
         this.add(var1, var2);
      }
   }

   public void applyDelta(TypedBundle var1) {
      byte var4 = 0;

      for (int var2 = 0; var2 < this.mCountInt; var2++) {
         var1.add(this.mTypeInt[var2], this.mValueInt[var2]);
      }

      for (int var5 = 0; var5 < this.mCountFloat; var5++) {
         var1.add(this.mTypeFloat[var5], this.mValueFloat[var5]);
      }

      int var6 = 0;

      while (true) {
         int var3 = var4;
         if (var6 >= this.mCountString) {
            while (var3 < this.mCountBoolean) {
               var1.add(this.mTypeBoolean[var3], this.mValueBoolean[var3]);
               var3++;
            }

            return;
         }

         var1.add(this.mTypeString[var6], this.mValueString[var6]);
         var6++;
      }
   }

   public void applyDelta(TypedValues var1) {
      byte var4 = 0;

      for (int var2 = 0; var2 < this.mCountInt; var2++) {
         var1.setValue(this.mTypeInt[var2], this.mValueInt[var2]);
      }

      for (int var5 = 0; var5 < this.mCountFloat; var5++) {
         var1.setValue(this.mTypeFloat[var5], this.mValueFloat[var5]);
      }

      int var6 = 0;

      while (true) {
         int var3 = var4;
         if (var6 >= this.mCountString) {
            while (var3 < this.mCountBoolean) {
               var1.setValue(this.mTypeBoolean[var3], this.mValueBoolean[var3]);
               var3++;
            }

            return;
         }

         var1.setValue(this.mTypeString[var6], this.mValueString[var6]);
         var6++;
      }
   }

   public void clear() {
      this.mCountBoolean = 0;
      this.mCountString = 0;
      this.mCountFloat = 0;
      this.mCountInt = 0;
   }

   public int getInteger(int var1) {
      for (int var2 = 0; var2 < this.mCountInt; var2++) {
         if (this.mTypeInt[var2] == var1) {
            return this.mValueInt[var2];
         }
      }

      return -1;
   }
}
