package androidx.constraintlayout.core;

import java.util.ArrayList;

public class ArrayRow implements LinearSystem.Row {
   private static final boolean DEBUG = false;
   private static final boolean FULL_NEW_CHECK = false;
   float constantValue;
   boolean isSimpleDefinition;
   boolean used;
   SolverVariable variable = null;
   public ArrayRow.ArrayRowVariables variables;
   ArrayList<SolverVariable> variablesToUpdate;

   public ArrayRow() {
      this.constantValue = 0.0F;
      this.used = false;
      this.variablesToUpdate = new ArrayList<>();
      this.isSimpleDefinition = false;
   }

   public ArrayRow(Cache var1) {
      this.constantValue = 0.0F;
      this.used = false;
      this.variablesToUpdate = new ArrayList<>();
      this.isSimpleDefinition = false;
      this.variables = new ArrayLinkedVariables(this, var1);
   }

   private boolean isNew(SolverVariable var1, LinearSystem var2) {
      int var3 = var1.usageInRowCount;
      boolean var4 = true;
      if (var3 > 1) {
         var4 = false;
      }

      return var4;
   }

   private SolverVariable pickPivotInVariables(boolean[] var1, SolverVariable var2) {
      int var7 = this.variables.getCurrentSize();
      SolverVariable var9 = null;
      int var6 = 0;
      float var3 = 0.0F;

      while (var6 < var7) {
         float var4;
         SolverVariable var8;
         float var5 = this.variables.getVariableValue(var6);
         var8 = var9;
         var4 = var3;
         label28:
         if (var5 < 0.0F) {
            SolverVariable var10 = this.variables.getVariable(var6);
            if (var1 != null) {
               var8 = var9;
               var4 = var3;
               if (var1[var10.id]) {
                  break label28;
               }
            }

            var8 = var9;
            var4 = var3;
            label23:
            if (var10 != var2) {
               if (var10.mType != SolverVariable.Type.SLACK) {
                  var8 = var9;
                  var4 = var3;
                  if (var10.mType != SolverVariable.Type.ERROR) {
                     break label23;
                  }
               }

               var8 = var9;
               var4 = var3;
               if (var5 < var3) {
                  var4 = var5;
                  var8 = var10;
               }
            }
         }

         var6++;
         var9 = var8;
         var3 = var4;
      }

      return var9;
   }

   public ArrayRow addError(LinearSystem var1, int var2) {
      this.variables.put(var1.createErrorVariable(var2, "ep"), 1.0F);
      this.variables.put(var1.createErrorVariable(var2, "em"), -1.0F);
      return this;
   }

   @Override
   public void addError(SolverVariable var1) {
      int var3 = var1.strength;
      float var2 = 1.0F;
      if (var3 != 1) {
         if (var1.strength == 2) {
            var2 = 1000.0F;
         } else if (var1.strength == 3) {
            var2 = 1000000.0F;
         } else if (var1.strength == 4) {
            var2 = 1.0E9F;
         } else if (var1.strength == 5) {
            var2 = 1.0E12F;
         }
      }

      this.variables.put(var1, var2);
   }

   ArrayRow addSingleError(SolverVariable var1, int var2) {
      this.variables.put(var1, (float)var2);
      return this;
   }

   boolean chooseSubject(LinearSystem var1) {
      SolverVariable var3 = this.chooseSubjectInVariables(var1);
      boolean var2;
      if (var3 == null) {
         var2 = true;
      } else {
         this.pivot(var3);
         var2 = false;
      }

      if (this.variables.getCurrentSize() == 0) {
         this.isSimpleDefinition = true;
      }

      return var2;
   }

   SolverVariable chooseSubjectInVariables(LinearSystem var1) {
      int var8 = this.variables.getCurrentSize();
      SolverVariable var17 = null;
      SolverVariable var16 = null;
      int var7 = 0;
      boolean var12 = false;
      boolean var11 = false;
      float var6 = 0.0F;
      float var5 = 0.0F;

      while (var7 < var8) {
         float var3;
         float var4;
         boolean var9;
         boolean var10;
         SolverVariable var14;
         SolverVariable var15;
         float var2 = this.variables.getVariableValue(var7);
         SolverVariable var13 = this.variables.getVariable(var7);
         label49:
         if (var13.mType == SolverVariable.Type.UNRESTRICTED) {
            if (var17 == null) {
               var9 = this.isNew(var13, var1);
            } else {
               if (!(var6 > var2)) {
                  var14 = var17;
                  var15 = var16;
                  var9 = var12;
                  var10 = var11;
                  var3 = var6;
                  var4 = var5;
                  if (!var12) {
                     var14 = var17;
                     var15 = var16;
                     var9 = var12;
                     var10 = var11;
                     var3 = var6;
                     var4 = var5;
                     if (this.isNew(var13, var1)) {
                        var9 = true;
                        var14 = var13;
                        var15 = var16;
                        var10 = var11;
                        var3 = var2;
                        var4 = var5;
                     }
                  }
                  break label49;
               }

               var9 = this.isNew(var13, var1);
            }

            var14 = var13;
            var15 = var16;
            var10 = var11;
            var3 = var2;
            var4 = var5;
         } else {
            var14 = var17;
            var15 = var16;
            var9 = var12;
            var10 = var11;
            var3 = var6;
            var4 = var5;
            if (var17 == null) {
               var14 = var17;
               var15 = var16;
               var9 = var12;
               var10 = var11;
               var3 = var6;
               var4 = var5;
               label42:
               if (var2 < 0.0F) {
                  if (var16 == null) {
                     var9 = this.isNew(var13, var1);
                  } else {
                     if (!(var5 > var2)) {
                        var14 = var17;
                        var15 = var16;
                        var9 = var12;
                        var10 = var11;
                        var3 = var6;
                        var4 = var5;
                        if (!var11) {
                           var14 = var17;
                           var15 = var16;
                           var9 = var12;
                           var10 = var11;
                           var3 = var6;
                           var4 = var5;
                           if (this.isNew(var13, var1)) {
                              var10 = true;
                              var4 = var2;
                              var3 = var6;
                              var9 = var12;
                              var15 = var13;
                              var14 = var17;
                           }
                        }
                        break label42;
                     }

                     var9 = this.isNew(var13, var1);
                  }

                  var10 = var9;
                  var14 = var17;
                  var15 = var13;
                  var9 = var12;
                  var3 = var6;
                  var4 = var2;
               }
            }
         }

         var7++;
         var17 = var14;
         var16 = var15;
         var12 = var9;
         var11 = var10;
         var6 = var3;
         var5 = var4;
      }

      return var17 != null ? var17 : var16;
   }

   @Override
   public void clear() {
      this.variables.clear();
      this.variable = null;
      this.constantValue = 0.0F;
   }

   ArrayRow createRowCentering(SolverVariable var1, SolverVariable var2, int var3, float var4, SolverVariable var5, SolverVariable var6, int var7) {
      if (var2 == var5) {
         this.variables.put(var1, 1.0F);
         this.variables.put(var6, 1.0F);
         this.variables.put(var2, -2.0F);
         return this;
      } else {
         if (var4 == 0.5F) {
            this.variables.put(var1, 1.0F);
            this.variables.put(var2, -1.0F);
            this.variables.put(var5, -1.0F);
            this.variables.put(var6, 1.0F);
            if (var3 > 0 || var7 > 0) {
               this.constantValue = (float)(-var3 + var7);
            }
         } else if (var4 <= 0.0F) {
            this.variables.put(var1, -1.0F);
            this.variables.put(var2, 1.0F);
            this.constantValue = (float)var3;
         } else if (var4 >= 1.0F) {
            this.variables.put(var6, -1.0F);
            this.variables.put(var5, 1.0F);
            this.constantValue = (float)(-var7);
         } else {
            ArrayRow.ArrayRowVariables var9 = this.variables;
            float var8 = 1.0F - var4;
            var9.put(var1, var8 * 1.0F);
            this.variables.put(var2, var8 * -1.0F);
            this.variables.put(var5, -1.0F * var4);
            this.variables.put(var6, 1.0F * var4);
            if (var3 > 0 || var7 > 0) {
               this.constantValue = (float)(-var3) * var8 + (float)var7 * var4;
            }
         }

         return this;
      }
   }

   ArrayRow createRowDefinition(SolverVariable var1, int var2) {
      this.variable = var1;
      float var3 = (float)var2;
      var1.computedValue = var3;
      this.constantValue = var3;
      this.isSimpleDefinition = true;
      return this;
   }

   ArrayRow createRowDimensionPercent(SolverVariable var1, SolverVariable var2, float var3) {
      this.variables.put(var1, -1.0F);
      this.variables.put(var2, var3);
      return this;
   }

   public ArrayRow createRowDimensionRatio(SolverVariable var1, SolverVariable var2, SolverVariable var3, SolverVariable var4, float var5) {
      this.variables.put(var1, -1.0F);
      this.variables.put(var2, 1.0F);
      this.variables.put(var3, var5);
      this.variables.put(var4, -var5);
      return this;
   }

   public ArrayRow createRowEqualDimension(
      float var1,
      float var2,
      float var3,
      SolverVariable var4,
      int var5,
      SolverVariable var6,
      int var7,
      SolverVariable var8,
      int var9,
      SolverVariable var10,
      int var11
   ) {
      if (var2 != 0.0F && var1 != var3) {
         var1 = var1 / var2 / (var3 / var2);
         this.constantValue = (float)(-var5 - var7) + (float)var9 * var1 + (float)var11 * var1;
         this.variables.put(var4, 1.0F);
         this.variables.put(var6, -1.0F);
         this.variables.put(var10, var1);
         this.variables.put(var8, -var1);
      } else {
         this.constantValue = (float)(-var5 - var7 + var9 + var11);
         this.variables.put(var4, 1.0F);
         this.variables.put(var6, -1.0F);
         this.variables.put(var10, 1.0F);
         this.variables.put(var8, -1.0F);
      }

      return this;
   }

   public ArrayRow createRowEqualMatchDimensions(
      float var1, float var2, float var3, SolverVariable var4, SolverVariable var5, SolverVariable var6, SolverVariable var7
   ) {
      this.constantValue = 0.0F;
      if (var2 == 0.0F || var1 == var3) {
         this.variables.put(var4, 1.0F);
         this.variables.put(var5, -1.0F);
         this.variables.put(var7, 1.0F);
         this.variables.put(var6, -1.0F);
      } else if (var1 == 0.0F) {
         this.variables.put(var4, 1.0F);
         this.variables.put(var5, -1.0F);
      } else if (var3 == 0.0F) {
         this.variables.put(var6, 1.0F);
         this.variables.put(var7, -1.0F);
      } else {
         var1 = var1 / var2 / (var3 / var2);
         this.variables.put(var4, 1.0F);
         this.variables.put(var5, -1.0F);
         this.variables.put(var7, var1);
         this.variables.put(var6, -var1);
      }

      return this;
   }

   public ArrayRow createRowEquals(SolverVariable var1, int var2) {
      if (var2 < 0) {
         this.constantValue = (float)(var2 * -1);
         this.variables.put(var1, 1.0F);
      } else {
         this.constantValue = (float)var2;
         this.variables.put(var1, -1.0F);
      }

      return this;
   }

   public ArrayRow createRowEquals(SolverVariable var1, SolverVariable var2, int var3) {
      boolean var4 = false;
      int var5 = 0;
      if (var3 != 0) {
         var4 = (boolean)var5;
         var5 = var3;
         if (var3 < 0) {
            var5 = var3 * -1;
            var4 = true;
         }

         this.constantValue = (float)var5;
      }

      if (!var4) {
         this.variables.put(var1, -1.0F);
         this.variables.put(var2, 1.0F);
      } else {
         this.variables.put(var1, 1.0F);
         this.variables.put(var2, -1.0F);
      }

      return this;
   }

   public ArrayRow createRowGreaterThan(SolverVariable var1, int var2, SolverVariable var3) {
      this.constantValue = (float)var2;
      this.variables.put(var1, -1.0F);
      return this;
   }

   public ArrayRow createRowGreaterThan(SolverVariable var1, SolverVariable var2, SolverVariable var3, int var4) {
      boolean var5 = false;
      int var6 = 0;
      if (var4 != 0) {
         var5 = (boolean)var6;
         var6 = var4;
         if (var4 < 0) {
            var6 = var4 * -1;
            var5 = true;
         }

         this.constantValue = (float)var6;
      }

      if (!var5) {
         this.variables.put(var1, -1.0F);
         this.variables.put(var2, 1.0F);
         this.variables.put(var3, 1.0F);
      } else {
         this.variables.put(var1, 1.0F);
         this.variables.put(var2, -1.0F);
         this.variables.put(var3, -1.0F);
      }

      return this;
   }

   public ArrayRow createRowLowerThan(SolverVariable var1, SolverVariable var2, SolverVariable var3, int var4) {
      boolean var5 = false;
      int var6 = 0;
      if (var4 != 0) {
         var5 = (boolean)var6;
         var6 = var4;
         if (var4 < 0) {
            var6 = var4 * -1;
            var5 = true;
         }

         this.constantValue = (float)var6;
      }

      if (!var5) {
         this.variables.put(var1, -1.0F);
         this.variables.put(var2, 1.0F);
         this.variables.put(var3, -1.0F);
      } else {
         this.variables.put(var1, 1.0F);
         this.variables.put(var2, -1.0F);
         this.variables.put(var3, 1.0F);
      }

      return this;
   }

   public ArrayRow createRowWithAngle(SolverVariable var1, SolverVariable var2, SolverVariable var3, SolverVariable var4, float var5) {
      this.variables.put(var3, 0.5F);
      this.variables.put(var4, 0.5F);
      this.variables.put(var1, -0.5F);
      this.variables.put(var2, -0.5F);
      this.constantValue = -var5;
      return this;
   }

   void ensurePositiveConstant() {
      float var1 = this.constantValue;
      if (var1 < 0.0F) {
         this.constantValue = var1 * -1.0F;
         this.variables.invert();
      }
   }

   @Override
   public SolverVariable getKey() {
      return this.variable;
   }

   @Override
   public SolverVariable getPivotCandidate(LinearSystem var1, boolean[] var2) {
      return this.pickPivotInVariables(var2, null);
   }

   boolean hasKeyVariable() {
      SolverVariable var2 = this.variable;
      boolean var1;
      if (var2 == null || var2.mType != SolverVariable.Type.UNRESTRICTED && this.constantValue < 0.0F) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   boolean hasVariable(SolverVariable var1) {
      return this.variables.contains(var1);
   }

   @Override
   public void initFromRow(LinearSystem.Row var1) {
      if (var1 instanceof ArrayRow) {
         ArrayRow var4 = (ArrayRow)var1;
         this.variable = null;
         this.variables.clear();

         for (int var3 = 0; var3 < var4.variables.getCurrentSize(); var3++) {
            SolverVariable var5 = var4.variables.getVariable(var3);
            float var2 = var4.variables.getVariableValue(var3);
            this.variables.add(var5, var2, true);
         }
      }
   }

   @Override
   public boolean isEmpty() {
      boolean var1;
      if (this.variable == null && this.constantValue == 0.0F && this.variables.getCurrentSize() == 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public SolverVariable pickPivot(SolverVariable var1) {
      return this.pickPivotInVariables(null, var1);
   }

   void pivot(SolverVariable var1) {
      SolverVariable var3 = this.variable;
      if (var3 != null) {
         this.variables.put(var3, -1.0F);
         this.variable.definitionId = -1;
         this.variable = null;
      }

      float var2 = this.variables.remove(var1, true) * -1.0F;
      this.variable = var1;
      if (var2 != 1.0F) {
         this.constantValue /= var2;
         this.variables.divideByAmount(var2);
      }
   }

   public void reset() {
      this.variable = null;
      this.variables.clear();
      this.constantValue = 0.0F;
      this.isSimpleDefinition = false;
   }

   int sizeInBytes() {
      byte var1;
      if (this.variable != null) {
         var1 = 4;
      } else {
         var1 = 0;
      }

      return var1 + 4 + 4 + this.variables.sizeInBytes();
   }

   String toReadableString() {
      String var7;
      if (this.variable == null) {
         var7 = "0";
      } else {
         StringBuilder var11 = new StringBuilder();
         var11.append("");
         var11.append(this.variable);
         var7 = var11.toString();
      }

      StringBuilder var8 = new StringBuilder();
      var8.append(var7);
      var8.append(" = ");
      var7 = var8.toString();
      float var1 = this.constantValue;
      int var4 = 0;
      boolean var3;
      if (var1 != 0.0F) {
         var8 = new StringBuilder();
         var8.append(var7);
         var8.append(this.constantValue);
         var7 = var8.toString();
         var3 = true;
      } else {
         var3 = false;
      }

      for (int var5 = this.variables.getCurrentSize(); var4 < var5; var4++) {
         SolverVariable var16 = this.variables.getVariable(var4);
         if (var16 != null) {
            float var2 = this.variables.getVariableValue(var4);
            float var23;
            int var6 = (var23 = var2 - 0.0F) == 0.0F ? 0 : (var23 < 0.0F ? -1 : 1);
            if (var6 != 0) {
               String var9;
               label47: {
                  var9 = var16.toString();
                  if (!var3) {
                     var17 = var7;
                     var1 = var2;
                     if (!(var2 < 0.0F)) {
                        break label47;
                     }

                     var8 = new StringBuilder();
                     var8.append(var7);
                     var8.append("- ");
                     var17 = var8.toString();
                  } else {
                     if (var6 > 0) {
                        var8 = new StringBuilder();
                        var8.append(var7);
                        var8.append(" + ");
                        var17 = var8.toString();
                        var1 = var2;
                        break label47;
                     }

                     var8 = new StringBuilder();
                     var8.append(var7);
                     var8.append(" - ");
                     var17 = var8.toString();
                  }

                  var1 = var2 * -1.0F;
               }

               if (var1 == 1.0F) {
                  StringBuilder var13 = new StringBuilder();
                  var13.append(var17);
                  var13.append(var9);
                  var7 = var13.toString();
               } else {
                  StringBuilder var14 = new StringBuilder();
                  var14.append(var17);
                  var14.append(var1);
                  var14.append(" ");
                  var14.append(var9);
                  var7 = var14.toString();
               }

               var3 = true;
            }
         }
      }

      String var21 = var7;
      if (!var3) {
         var8 = new StringBuilder();
         var8.append(var7);
         var8.append("0.0");
         var21 = var8.toString();
      }

      return var21;
   }

   @Override
   public String toString() {
      return this.toReadableString();
   }

   @Override
   public void updateFromFinalVariable(LinearSystem var1, SolverVariable var2, boolean var3) {
      if (var2 != null && var2.isFinalValue) {
         float var4 = this.variables.get(var2);
         this.constantValue = this.constantValue + var2.computedValue * var4;
         this.variables.remove(var2, var3);
         if (var3) {
            var2.removeFromRow(this);
         }

         if (LinearSystem.SIMPLIFY_SYNONYMS && this.variables.getCurrentSize() == 0) {
            this.isSimpleDefinition = true;
            var1.hasSimpleDefinition = true;
         }
      }
   }

   @Override
   public void updateFromRow(LinearSystem var1, ArrayRow var2, boolean var3) {
      float var4 = this.variables.use(var2, var3);
      this.constantValue = this.constantValue + var2.constantValue * var4;
      if (var3) {
         var2.variable.removeFromRow(this);
      }

      if (LinearSystem.SIMPLIFY_SYNONYMS && this.variable != null && this.variables.getCurrentSize() == 0) {
         this.isSimpleDefinition = true;
         var1.hasSimpleDefinition = true;
      }
   }

   public void updateFromSynonymVariable(LinearSystem var1, SolverVariable var2, boolean var3) {
      if (var2 != null && var2.isSynonym) {
         float var4 = this.variables.get(var2);
         this.constantValue = this.constantValue + var2.synonymDelta * var4;
         this.variables.remove(var2, var3);
         if (var3) {
            var2.removeFromRow(this);
         }

         this.variables.add(var1.mCache.mIndexedVariables[var2.synonym], var4, var3);
         if (LinearSystem.SIMPLIFY_SYNONYMS && this.variables.getCurrentSize() == 0) {
            this.isSimpleDefinition = true;
            var1.hasSimpleDefinition = true;
         }
      }
   }

   @Override
   public void updateFromSystem(LinearSystem var1) {
      if (var1.mRows.length != 0) {
         boolean var2 = false;

         while (!var2) {
            int var4 = this.variables.getCurrentSize();

            for (int var3 = 0; var3 < var4; var3++) {
               SolverVariable var5 = this.variables.getVariable(var3);
               if (var5.definitionId != -1 || var5.isFinalValue || var5.isSynonym) {
                  this.variablesToUpdate.add(var5);
               }
            }

            var4 = this.variablesToUpdate.size();
            if (var4 > 0) {
               for (int var6 = 0; var6 < var4; var6++) {
                  SolverVariable var8 = this.variablesToUpdate.get(var6);
                  if (var8.isFinalValue) {
                     this.updateFromFinalVariable(var1, var8, true);
                  } else if (var8.isSynonym) {
                     this.updateFromSynonymVariable(var1, var8, true);
                  } else {
                     this.updateFromRow(var1, var1.mRows[var8.definitionId], true);
                  }
               }

               this.variablesToUpdate.clear();
            } else {
               var2 = true;
            }
         }

         if (LinearSystem.SIMPLIFY_SYNONYMS && this.variable != null && this.variables.getCurrentSize() == 0) {
            this.isSimpleDefinition = true;
            var1.hasSimpleDefinition = true;
         }
      }
   }

   public interface ArrayRowVariables {
      void add(SolverVariable var1, float var2, boolean var3);

      void clear();

      boolean contains(SolverVariable var1);

      void display();

      void divideByAmount(float var1);

      float get(SolverVariable var1);

      int getCurrentSize();

      SolverVariable getVariable(int var1);

      float getVariableValue(int var1);

      int indexOf(SolverVariable var1);

      void invert();

      void put(SolverVariable var1, float var2);

      float remove(SolverVariable var1, boolean var2);

      int sizeInBytes();

      float use(ArrayRow var1, boolean var2);
   }
}
