package androidx.constraintlayout.core;

import java.util.Arrays;
import java.util.HashSet;

public class SolverVariable implements Comparable<SolverVariable> {
   private static final boolean INTERNAL_DEBUG = false;
   static final int MAX_STRENGTH = 9;
   public static final int STRENGTH_BARRIER = 6;
   public static final int STRENGTH_CENTERING = 7;
   public static final int STRENGTH_EQUALITY = 5;
   public static final int STRENGTH_FIXED = 8;
   public static final int STRENGTH_HIGH = 3;
   public static final int STRENGTH_HIGHEST = 4;
   public static final int STRENGTH_LOW = 1;
   public static final int STRENGTH_MEDIUM = 2;
   public static final int STRENGTH_NONE = 0;
   private static final boolean VAR_USE_HASH = false;
   private static int uniqueConstantId;
   private static int uniqueErrorId;
   private static int uniqueId;
   private static int uniqueSlackId;
   private static int uniqueUnrestrictedId;
   public float computedValue;
   int definitionId;
   float[] goalStrengthVector;
   public int id = -1;
   public boolean inGoal;
   HashSet<ArrayRow> inRows;
   public boolean isFinalValue;
   boolean isSynonym;
   ArrayRow[] mClientEquations;
   int mClientEquationsCount;
   private String mName;
   SolverVariable.Type mType;
   public int strength;
   float[] strengthVector;
   int synonym;
   float synonymDelta;
   public int usageInRowCount;

   public SolverVariable(SolverVariable.Type var1, String var2) {
      this.definitionId = -1;
      this.strength = 0;
      this.isFinalValue = false;
      this.strengthVector = new float[9];
      this.goalStrengthVector = new float[9];
      this.mClientEquations = new ArrayRow[16];
      this.mClientEquationsCount = 0;
      this.usageInRowCount = 0;
      this.isSynonym = false;
      this.synonym = -1;
      this.synonymDelta = 0.0F;
      this.inRows = null;
      this.mType = var1;
   }

   public SolverVariable(String var1, SolverVariable.Type var2) {
      this.definitionId = -1;
      this.strength = 0;
      this.isFinalValue = false;
      this.strengthVector = new float[9];
      this.goalStrengthVector = new float[9];
      this.mClientEquations = new ArrayRow[16];
      this.mClientEquationsCount = 0;
      this.usageInRowCount = 0;
      this.isSynonym = false;
      this.synonym = -1;
      this.synonymDelta = 0.0F;
      this.inRows = null;
      this.mName = var1;
      this.mType = var2;
   }

   private static String getUniqueName(SolverVariable.Type var0, String var1) {
      if (var1 != null) {
         StringBuilder var8 = new StringBuilder();
         var8.append(var1);
         var8.append(uniqueErrorId);
         return var8.toString();
      } else {
         int var2 = <unrepresentable>.$SwitchMap$androidx$constraintlayout$core$SolverVariable$Type[var0.ordinal()];
         if (var2 != 1) {
            if (var2 != 2) {
               if (var2 != 3) {
                  if (var2 != 4) {
                     if (var2 == 5) {
                        StringBuilder var7 = new StringBuilder();
                        var7.append("V");
                        var2 = uniqueId + 1;
                        uniqueId = var2;
                        var7.append(var2);
                        return var7.toString();
                     } else {
                        throw new AssertionError(var0.name());
                     }
                  } else {
                     StringBuilder var6 = new StringBuilder();
                     var6.append("e");
                     var2 = uniqueErrorId + 1;
                     uniqueErrorId = var2;
                     var6.append(var2);
                     return var6.toString();
                  }
               } else {
                  StringBuilder var5 = new StringBuilder();
                  var5.append("S");
                  var2 = uniqueSlackId + 1;
                  uniqueSlackId = var2;
                  var5.append(var2);
                  return var5.toString();
               }
            } else {
               StringBuilder var4 = new StringBuilder();
               var4.append("C");
               var2 = uniqueConstantId + 1;
               uniqueConstantId = var2;
               var4.append(var2);
               return var4.toString();
            }
         } else {
            StringBuilder var3 = new StringBuilder();
            var3.append("U");
            var2 = uniqueUnrestrictedId + 1;
            uniqueUnrestrictedId = var2;
            var3.append(var2);
            return var3.toString();
         }
      }
   }

   static void increaseErrorId() {
      uniqueErrorId++;
   }

   public final void addToRow(ArrayRow var1) {
      int var2 = 0;

      while (true) {
         int var3 = this.mClientEquationsCount;
         if (var2 >= var3) {
            ArrayRow[] var4 = this.mClientEquations;
            if (var3 >= var4.length) {
               this.mClientEquations = Arrays.copyOf(var4, var4.length * 2);
            }

            var4 = this.mClientEquations;
            var2 = this.mClientEquationsCount;
            var4[var2] = var1;
            this.mClientEquationsCount = var2 + 1;
            return;
         }

         if (this.mClientEquations[var2] == var1) {
            return;
         }

         var2++;
      }
   }

   void clearStrengths() {
      for (int var1 = 0; var1 < 9; var1++) {
         this.strengthVector[var1] = 0.0F;
      }
   }

   public int compareTo(SolverVariable var1) {
      return this.id - var1.id;
   }

   public String getName() {
      return this.mName;
   }

   public final void removeFromRow(ArrayRow var1) {
      int var4 = this.mClientEquationsCount;

      for (int var2 = 0; var2 < var4; var2++) {
         if (this.mClientEquations[var2] == var1) {
            while (var2 < var4 - 1) {
               ArrayRow[] var5 = this.mClientEquations;
               int var3 = var2 + 1;
               var5[var2] = var5[var3];
               var2 = var3;
            }

            this.mClientEquationsCount--;
            return;
         }
      }
   }

   public void reset() {
      this.mName = null;
      this.mType = SolverVariable.Type.UNKNOWN;
      this.strength = 0;
      this.id = -1;
      this.definitionId = -1;
      this.computedValue = 0.0F;
      this.isFinalValue = false;
      this.isSynonym = false;
      this.synonym = -1;
      this.synonymDelta = 0.0F;
      int var2 = this.mClientEquationsCount;

      for (int var1 = 0; var1 < var2; var1++) {
         this.mClientEquations[var1] = null;
      }

      this.mClientEquationsCount = 0;
      this.usageInRowCount = 0;
      this.inGoal = false;
      Arrays.fill(this.goalStrengthVector, 0.0F);
   }

   public void setFinalValue(LinearSystem var1, float var2) {
      this.computedValue = var2;
      this.isFinalValue = true;
      this.isSynonym = false;
      this.synonym = -1;
      this.synonymDelta = 0.0F;
      int var4 = this.mClientEquationsCount;
      this.definitionId = -1;

      for (int var3 = 0; var3 < var4; var3++) {
         this.mClientEquations[var3].updateFromFinalVariable(var1, this, false);
      }

      this.mClientEquationsCount = 0;
   }

   public void setName(String var1) {
      this.mName = var1;
   }

   public void setSynonym(LinearSystem var1, SolverVariable var2, float var3) {
      this.isSynonym = true;
      this.synonym = var2.id;
      this.synonymDelta = var3;
      int var5 = this.mClientEquationsCount;
      this.definitionId = -1;

      for (int var4 = 0; var4 < var5; var4++) {
         this.mClientEquations[var4].updateFromSynonymVariable(var1, this, false);
      }

      this.mClientEquationsCount = 0;
      var1.displayReadableRows();
   }

   public void setType(SolverVariable.Type var1, String var2) {
      this.mType = var1;
   }

   String strengthsToString() {
      StringBuilder var4 = new StringBuilder();
      var4.append(this);
      var4.append("[");
      String var6 = var4.toString();
      int var3 = 0;
      boolean var1 = false;

      boolean var2;
      for (var2 = true; var3 < this.strengthVector.length; var3++) {
         StringBuilder var5 = new StringBuilder();
         var5.append(var6);
         var5.append(this.strengthVector[var3]);
         String var7 = var5.toString();
         float[] var10 = this.strengthVector;
         if (var10[var3] > 0.0F) {
            var1 = false;
         } else if (var10[var3] < 0.0F) {
            var1 = true;
         }

         if (var10[var3] != 0.0F) {
            var2 = false;
         }

         if (var3 < var10.length - 1) {
            var5 = new StringBuilder();
            var5.append(var7);
            var5.append(", ");
            var6 = var5.toString();
         } else {
            var5 = new StringBuilder();
            var5.append(var7);
            var5.append("] ");
            var6 = var5.toString();
         }
      }

      String var13 = var6;
      if (var1) {
         StringBuilder var14 = new StringBuilder();
         var14.append(var6);
         var14.append(" (-)");
         var13 = var14.toString();
      }

      String var8 = var13;
      if (var2) {
         var4 = new StringBuilder();
         var4.append(var13);
         var4.append(" (*)");
         var8 = var4.toString();
      }

      return var8;
   }

   @Override
   public String toString() {
      String var2;
      if (this.mName != null) {
         StringBuilder var1 = new StringBuilder();
         var1.append("");
         var1.append(this.mName);
         var2 = var1.toString();
      } else {
         StringBuilder var3 = new StringBuilder();
         var3.append("");
         var3.append(this.id);
         var2 = var3.toString();
      }

      return var2;
   }

   public final void updateReferencesWithNewDefinition(LinearSystem var1, ArrayRow var2) {
      int var4 = this.mClientEquationsCount;

      for (int var3 = 0; var3 < var4; var3++) {
         this.mClientEquations[var3].updateFromRow(var1, var2, false);
      }

      this.mClientEquationsCount = 0;
   }

   public static enum Type {
      CONSTANT,
      ERROR,
      SLACK,
      UNKNOWN,
      UNRESTRICTED;
      private static final SolverVariable.Type[] $VALUES;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         SolverVariable.Type var0 = new SolverVariable.Type();
         UNRESTRICTED = var0;
         SolverVariable.Type var4 = new SolverVariable.Type();
         CONSTANT = var4;
         SolverVariable.Type var3 = new SolverVariable.Type();
         SLACK = var3;
         SolverVariable.Type var1 = new SolverVariable.Type();
         ERROR = var1;
         SolverVariable.Type var2 = new SolverVariable.Type();
         UNKNOWN = var2;
         $VALUES = new SolverVariable.Type[]{var0, var4, var3, var1, var2};
      }
   }
}
