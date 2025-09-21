package androidx.constraintlayout.core;

import java.io.PrintStream;
import java.util.Arrays;

public class SolverVariableValues implements ArrayRow.ArrayRowVariables {
   private static final boolean DEBUG = false;
   private static final boolean HASH = true;
   private static float epsilon;
   private int HASH_SIZE;
   private final int NONE = -1;
   private int SIZE = 16;
   int head;
   int[] keys;
   protected final Cache mCache;
   int mCount;
   private final ArrayRow mRow;
   int[] next;
   int[] nextKeys;
   int[] previous;
   float[] values;
   int[] variables;

   SolverVariableValues(ArrayRow var1, Cache var2) {
      this.HASH_SIZE = 16;
      this.keys = new int[16];
      this.nextKeys = new int[16];
      this.variables = new int[16];
      this.values = new float[16];
      this.previous = new int[16];
      this.next = new int[16];
      this.mCount = 0;
      this.head = -1;
      this.mRow = var1;
      this.mCache = var2;
      this.clear();
   }

   private void addToHashMap(SolverVariable var1, int var2) {
      int var5 = var1.id % this.HASH_SIZE;
      int[] var6 = this.keys;
      int var4 = var6[var5];
      int var3 = var4;
      if (var4 == -1) {
         var6[var5] = var2;
      } else {
         while (true) {
            int[] var7 = this.nextKeys;
            if (var7[var3] == -1) {
               var7[var3] = var2;
               break;
            }

            var3 = var7[var3];
         }
      }

      this.nextKeys[var2] = -1;
   }

   private void addVariable(int var1, SolverVariable var2, float var3) {
      this.variables[var1] = var2.id;
      this.values[var1] = var3;
      this.previous[var1] = -1;
      this.next[var1] = -1;
      var2.addToRow(this.mRow);
      var2.usageInRowCount++;
      this.mCount++;
   }

   private void displayHash() {
      for (int var1 = 0; var1 < this.HASH_SIZE; var1++) {
         if (this.keys[var1] != -1) {
            StringBuilder var4 = new StringBuilder();
            var4.append(this.hashCode());
            var4.append(" hash [");
            var4.append(var1);
            var4.append("] => ");
            String var6 = var4.toString();
            int var3 = this.keys[var1];
            boolean var2 = false;

            while (!var2) {
               StringBuilder var5 = new StringBuilder();
               var5.append(var6);
               var5.append(" ");
               var5.append(this.variables[var3]);
               var6 = var5.toString();
               int[] var7 = this.nextKeys;
               if (var7[var3] != -1) {
                  var3 = var7[var3];
               } else {
                  var2 = true;
               }
            }

            System.out.println(var6);
         }
      }
   }

   private int findEmptySlot() {
      for (int var1 = 0; var1 < this.SIZE; var1++) {
         if (this.variables[var1] == -1) {
            return var1;
         }
      }

      return -1;
   }

   private void increaseSize() {
      int var2 = this.SIZE * 2;
      this.variables = Arrays.copyOf(this.variables, var2);
      this.values = Arrays.copyOf(this.values, var2);
      this.previous = Arrays.copyOf(this.previous, var2);
      this.next = Arrays.copyOf(this.next, var2);
      this.nextKeys = Arrays.copyOf(this.nextKeys, var2);

      for (int var1 = this.SIZE; var1 < var2; var1++) {
         this.variables[var1] = -1;
         this.nextKeys[var1] = -1;
      }

      this.SIZE = var2;
   }

   private void insertVariable(int var1, SolverVariable var2, float var3) {
      int var4 = this.findEmptySlot();
      this.addVariable(var4, var2, var3);
      if (var1 != -1) {
         this.previous[var4] = var1;
         int[] var5 = this.next;
         var5[var4] = var5[var1];
         var5[var1] = var4;
      } else {
         this.previous[var4] = -1;
         if (this.mCount > 0) {
            this.next[var4] = this.head;
            this.head = var4;
         } else {
            this.next[var4] = -1;
         }
      }

      int[] var6 = this.next;
      if (var6[var4] != -1) {
         this.previous[var6[var4]] = var4;
      }

      this.addToHashMap(var2, var4);
   }

   private void removeFromHashMap(SolverVariable var1) {
      int var5 = var1.id % this.HASH_SIZE;
      int var3 = this.keys[var5];
      if (var3 != -1) {
         int var4 = var1.id;
         int var2 = var3;
         if (this.variables[var3] == var4) {
            int[] var6 = this.keys;
            int[] var8 = this.nextKeys;
            var6[var5] = var8[var3];
            var8[var3] = -1;
         } else {
            while (true) {
               int[] var7 = this.nextKeys;
               if (var7[var2] == -1 || this.variables[var7[var2]] == var4) {
                  var3 = var7[var2];
                  if (var3 != -1 && this.variables[var3] == var4) {
                     var7[var2] = var7[var3];
                     var7[var3] = -1;
                  }
                  break;
               }

               var2 = var7[var2];
            }
         }
      }
   }

   @Override
   public void add(SolverVariable var1, float var2, boolean var3) {
      float var4 = epsilon;
      if (!(var2 > -var4) || !(var2 < var4)) {
         int var5 = this.indexOf(var1);
         if (var5 == -1) {
            this.put(var1, var2);
         } else {
            float[] var6 = this.values;
            var6[var5] += var2;
            var2 = var6[var5];
            var4 = epsilon;
            if (var2 > -var4 && var6[var5] < var4) {
               var6[var5] = 0.0F;
               this.remove(var1, var3);
            }
         }
      }
   }

   @Override
   public void clear() {
      int var2 = this.mCount;

      for (int var1 = 0; var1 < var2; var1++) {
         SolverVariable var3 = this.getVariable(var1);
         if (var3 != null) {
            var3.removeFromRow(this.mRow);
         }
      }

      for (int var4 = 0; var4 < this.SIZE; var4++) {
         this.variables[var4] = -1;
         this.nextKeys[var4] = -1;
      }

      for (int var5 = 0; var5 < this.HASH_SIZE; var5++) {
         this.keys[var5] = -1;
      }

      this.mCount = 0;
      this.head = -1;
   }

   @Override
   public boolean contains(SolverVariable var1) {
      boolean var2;
      if (this.indexOf(var1) != -1) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   @Override
   public void display() {
      int var2 = this.mCount;
      System.out.print("{ ");

      for (int var1 = 0; var1 < var2; var1++) {
         SolverVariable var4 = this.getVariable(var1);
         if (var4 != null) {
            PrintStream var5 = System.out;
            StringBuilder var3 = new StringBuilder();
            var3.append(var4);
            var3.append(" = ");
            var3.append(this.getVariableValue(var1));
            var3.append(" ");
            var5.print(var3.toString());
         }
      }

      System.out.println(" }");
   }

   @Override
   public void divideByAmount(float var1) {
      int var4 = this.mCount;
      int var3 = this.head;

      for (int var2 = 0; var2 < var4; var2++) {
         float[] var5 = this.values;
         var5[var3] /= var1;
         var3 = this.next[var3];
         if (var3 == -1) {
            break;
         }
      }
   }

   @Override
   public float get(SolverVariable var1) {
      int var2 = this.indexOf(var1);
      return var2 != -1 ? this.values[var2] : 0.0F;
   }

   @Override
   public int getCurrentSize() {
      return this.mCount;
   }

   @Override
   public SolverVariable getVariable(int var1) {
      int var4 = this.mCount;
      if (var4 == 0) {
         return null;
      } else {
         int var3 = this.head;

         for (int var2 = 0; var2 < var4; var2++) {
            if (var2 == var1 && var3 != -1) {
               return this.mCache.mIndexedVariables[this.variables[var3]];
            }

            var3 = this.next[var3];
            if (var3 == -1) {
               break;
            }
         }

         return null;
      }
   }

   @Override
   public float getVariableValue(int var1) {
      int var4 = this.mCount;
      int var3 = this.head;

      for (int var2 = 0; var2 < var4; var2++) {
         if (var2 == var1) {
            return this.values[var3];
         }

         var3 = this.next[var3];
         if (var3 == -1) {
            break;
         }
      }

      return 0.0F;
   }

   @Override
   public int indexOf(SolverVariable var1) {
      if (this.mCount != 0 && var1 != null) {
         int var4 = var1.id;
         int var2 = this.HASH_SIZE;
         int var3 = this.keys[var4 % var2];
         if (var3 == -1) {
            return -1;
         }

         var2 = var3;
         if (this.variables[var3] == var4) {
            return var3;
         }

         while (true) {
            int[] var5 = this.nextKeys;
            if (var5[var2] == -1 || this.variables[var5[var2]] == var4) {
               if (var5[var2] == -1) {
                  return -1;
               }

               if (this.variables[var5[var2]] == var4) {
                  return var5[var2];
               }
               break;
            }

            var2 = var5[var2];
         }
      }

      return -1;
   }

   @Override
   public void invert() {
      int var3 = this.mCount;
      int var2 = this.head;

      for (int var1 = 0; var1 < var3; var1++) {
         float[] var4 = this.values;
         var4[var2] *= -1.0F;
         var2 = this.next[var2];
         if (var2 == -1) {
            break;
         }
      }
   }

   @Override
   public void put(SolverVariable var1, float var2) {
      float var3 = epsilon;
      if (var2 > -var3 && var2 < var3) {
         this.remove(var1, true);
      } else {
         int var4 = this.mCount;
         int var6 = 0;
         if (var4 == 0) {
            this.addVariable(0, var1, var2);
            this.addToHashMap(var1, 0);
            this.head = 0;
         } else {
            var4 = this.indexOf(var1);
            if (var4 != -1) {
               this.values[var4] = var2;
            } else {
               if (this.mCount + 1 >= this.SIZE) {
                  this.increaseSize();
               }

               int var8 = this.mCount;
               var4 = this.head;
               int var5 = -1;

               while (true) {
                  int var7 = var5;
                  if (var6 < var8) {
                     if (this.variables[var4] == var1.id) {
                        this.values[var4] = var2;
                        return;
                     }

                     if (this.variables[var4] < var1.id) {
                        var5 = var4;
                     }

                     var4 = this.next[var4];
                     if (var4 != -1) {
                        var6++;
                        continue;
                     }

                     var7 = var5;
                  }

                  this.insertVariable(var7, var1, var2);
                  break;
               }
            }
         }
      }
   }

   @Override
   public float remove(SolverVariable var1, boolean var2) {
      int var4 = this.indexOf(var1);
      if (var4 == -1) {
         return 0.0F;
      } else {
         this.removeFromHashMap(var1);
         float var3 = this.values[var4];
         if (this.head == var4) {
            this.head = this.next[var4];
         }

         this.variables[var4] = -1;
         int[] var5 = this.previous;
         if (var5[var4] != -1) {
            int[] var6 = this.next;
            var6[var5[var4]] = var6[var4];
         }

         int[] var7 = this.next;
         if (var7[var4] != -1) {
            var5[var7[var4]] = var5[var4];
         }

         this.mCount--;
         var1.usageInRowCount--;
         if (var2) {
            var1.removeFromRow(this.mRow);
         }

         return var3;
      }
   }

   @Override
   public int sizeInBytes() {
      return 0;
   }

   @Override
   public String toString() {
      StringBuilder var4 = new StringBuilder();
      var4.append(this.hashCode());
      var4.append(" { ");
      String var7 = var4.toString();
      int var2 = this.mCount;

      for (int var1 = 0; var1 < var2; var1++) {
         SolverVariable var5 = this.getVariable(var1);
         if (var5 != null) {
            StringBuilder var6 = new StringBuilder();
            var6.append(var7);
            var6.append(var5);
            var6.append(" = ");
            var6.append(this.getVariableValue(var1));
            var6.append(" ");
            String var8 = var6.toString();
            int var3 = this.indexOf(var5);
            StringBuilder var13 = new StringBuilder();
            var13.append(var8);
            var13.append("[p: ");
            String var9 = var13.toString();
            String var10;
            if (this.previous[var3] != -1) {
               StringBuilder var14 = new StringBuilder();
               var14.append(var9);
               var14.append(this.mCache.mIndexedVariables[this.variables[this.previous[var3]]]);
               var10 = var14.toString();
            } else {
               StringBuilder var15 = new StringBuilder();
               var15.append(var9);
               var15.append("none");
               var10 = var15.toString();
            }

            StringBuilder var16 = new StringBuilder();
            var16.append(var10);
            var16.append(", n: ");
            String var11 = var16.toString();
            String var12;
            if (this.next[var3] != -1) {
               StringBuilder var17 = new StringBuilder();
               var17.append(var11);
               var17.append(this.mCache.mIndexedVariables[this.variables[this.next[var3]]]);
               var12 = var17.toString();
            } else {
               StringBuilder var18 = new StringBuilder();
               var18.append(var11);
               var18.append("none");
               var12 = var18.toString();
            }

            StringBuilder var19 = new StringBuilder();
            var19.append(var12);
            var19.append("]");
            var7 = var19.toString();
         }
      }

      StringBuilder var20 = new StringBuilder();
      var20.append(var7);
      var20.append(" }");
      return var20.toString();
   }

   @Override
   public float use(ArrayRow var1, boolean var2) {
      float var4 = this.get(var1.variable);
      this.remove(var1.variable, var2);
      SolverVariableValues var9 = (SolverVariableValues)var1.variables;
      int var8 = var9.getCurrentSize();
      int var5 = var9.head;
      int var6 = 0;
      var5 = 0;

      while (var6 < var8) {
         int var7 = var6;
         if (var9.variables[var5] != -1) {
            float var3 = var9.values[var5];
            this.add(this.mCache.mIndexedVariables[var9.variables[var5]], var3 * var4, var2);
            var7 = var6 + 1;
         }

         var5++;
         var6 = var7;
      }

      return var4;
   }
}
