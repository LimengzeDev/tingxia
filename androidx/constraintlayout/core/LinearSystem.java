package androidx.constraintlayout.core;

import androidx.constraintlayout.core.widgets.ConstraintAnchor;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import java.io.PrintStream;
import java.util.Arrays;
import java.util.HashMap;

public class LinearSystem {
   public static long ARRAY_ROW_CREATION;
   public static final boolean DEBUG = false;
   private static final boolean DEBUG_CONSTRAINTS = false;
   public static final boolean FULL_DEBUG = false;
   public static final boolean MEASURE = false;
   public static long OPTIMIZED_ARRAY_ROW_CREATION;
   public static boolean OPTIMIZED_ENGINE;
   private static int POOL_SIZE;
   public static boolean SIMPLIFY_SYNONYMS;
   public static boolean SKIP_COLUMNS;
   public static boolean USE_BASIC_SYNONYMS;
   public static boolean USE_DEPENDENCY_ORDERING;
   public static boolean USE_SYNONYMS;
   public static Metrics sMetrics;
   private int TABLE_SIZE;
   public boolean graphOptimizer;
   public boolean hasSimpleDefinition = false;
   private boolean[] mAlreadyTestedCandidates;
   final Cache mCache;
   private LinearSystem.Row mGoal;
   private int mMaxColumns;
   private int mMaxRows;
   int mNumColumns;
   int mNumRows;
   private SolverVariable[] mPoolVariables;
   private int mPoolVariablesCount;
   ArrayRow[] mRows;
   private LinearSystem.Row mTempGoal;
   private HashMap<String, SolverVariable> mVariables;
   int mVariablesID = 0;
   public boolean newgraphOptimizer;

   public LinearSystem() {
      this.mVariables = null;
      this.TABLE_SIZE = 32;
      this.mMaxColumns = 32;
      this.mRows = null;
      this.graphOptimizer = false;
      this.newgraphOptimizer = false;
      this.mAlreadyTestedCandidates = new boolean[32];
      this.mNumColumns = 1;
      this.mNumRows = 0;
      this.mMaxRows = 32;
      this.mPoolVariables = new SolverVariable[POOL_SIZE];
      this.mPoolVariablesCount = 0;
      this.mRows = new ArrayRow[32];
      this.releaseRows();
      Cache var1 = new Cache();
      this.mCache = var1;
      this.mGoal = new PriorityGoalRow(var1);
      if (OPTIMIZED_ENGINE) {
         this.mTempGoal = new LinearSystem.ValuesRow(this, var1);
      } else {
         this.mTempGoal = new ArrayRow(var1);
      }
   }

   private SolverVariable acquireSolverVariable(SolverVariable.Type var1, String var2) {
      SolverVariable var5 = this.mCache.solverVariablePool.acquire();
      SolverVariable var6;
      if (var5 == null) {
         var5 = new SolverVariable(var1, var2);
         var5.setType(var1, var2);
         var6 = var5;
      } else {
         var5.reset();
         var5.setType(var1, var2);
         var6 = var5;
      }

      int var3 = this.mPoolVariablesCount;
      int var4 = POOL_SIZE;
      if (var3 >= var4) {
         var3 = var4 * 2;
         POOL_SIZE = var3;
         this.mPoolVariables = Arrays.copyOf(this.mPoolVariables, var3);
      }

      SolverVariable[] var7 = this.mPoolVariables;
      var3 = this.mPoolVariablesCount++;
      var7[var3] = var6;
      return var6;
   }

   private void addError(ArrayRow var1) {
      var1.addError(this, 0);
   }

   private final void addRow(ArrayRow var1) {
      if (SIMPLIFY_SYNONYMS && var1.isSimpleDefinition) {
         var1.variable.setFinalValue(this, var1.constantValue);
      } else {
         this.mRows[this.mNumRows] = var1;
         var1.variable.definitionId = this.mNumRows++;
         var1.variable.updateReferencesWithNewDefinition(this, var1);
      }

      if (SIMPLIFY_SYNONYMS && this.hasSimpleDefinition) {
         int var2 = 0;

         while (var2 < this.mNumRows) {
            if (this.mRows[var2] == null) {
               System.out.println("WTF");
            }

            ArrayRow[] var6 = this.mRows;
            int var3 = var2;
            if (var6[var2] != null) {
               var3 = var2;
               if (var6[var2].isSimpleDefinition) {
                  var1 = this.mRows[var2];
                  var1.variable.setFinalValue(this, var1.constantValue);
                  if (OPTIMIZED_ENGINE) {
                     this.mCache.optimizedArrayRowPool.release(var1);
                  } else {
                     this.mCache.arrayRowPool.release(var1);
                  }

                  this.mRows[var2] = null;
                  var3 = var2 + 1;
                  int var4 = var3;

                  while (true) {
                     int var5 = this.mNumRows;
                     if (var3 >= var5) {
                        if (var4 < var5) {
                           this.mRows[var4] = null;
                        }

                        this.mNumRows = var5 - 1;
                        var3 = var2 - 1;
                        break;
                     }

                     ArrayRow[] var8 = this.mRows;
                     var4 = var3 - 1;
                     var8[var4] = var8[var3];
                     if (var8[var4].variable.definitionId == var3) {
                        this.mRows[var4].variable.definitionId = var4;
                     }

                     var4 = var3++;
                  }
               }
            }

            var2 = var3 + 1;
         }

         this.hasSimpleDefinition = false;
      }
   }

   private void addSingleError(ArrayRow var1, int var2) {
      this.addSingleError(var1, var2, 0);
   }

   private void computeValues() {
      for (int var1 = 0; var1 < this.mNumRows; var1++) {
         ArrayRow var2 = this.mRows[var1];
         var2.variable.computedValue = var2.constantValue;
      }
   }

   public static ArrayRow createRowDimensionPercent(LinearSystem var0, SolverVariable var1, SolverVariable var2, float var3) {
      return var0.createRow().createRowDimensionPercent(var1, var2, var3);
   }

   private SolverVariable createVariable(String var1, SolverVariable.Type var2) {
      Metrics var4 = sMetrics;
      if (var4 != null) {
         var4.variables++;
      }

      if (this.mNumColumns + 1 >= this.mMaxColumns) {
         this.increaseTableSize();
      }

      SolverVariable var5 = this.acquireSolverVariable(var2, null);
      var5.setName(var1);
      int var3 = this.mVariablesID + 1;
      this.mVariablesID = var3;
      this.mNumColumns++;
      var5.id = var3;
      if (this.mVariables == null) {
         this.mVariables = new HashMap<>();
      }

      this.mVariables.put(var1, var5);
      this.mCache.mIndexedVariables[this.mVariablesID] = var5;
      return var5;
   }

   private void displayRows() {
      this.displaySolverVariables();
      String var2 = "";

      for (int var1 = 0; var1 < this.mNumRows; var1++) {
         StringBuilder var3 = new StringBuilder();
         var3.append(var2);
         var3.append(this.mRows[var1]);
         String var6 = var3.toString();
         StringBuilder var4 = new StringBuilder();
         var4.append(var6);
         var4.append("\n");
         var2 = var4.toString();
      }

      StringBuilder var7 = new StringBuilder();
      var7.append(var2);
      var7.append(this.mGoal);
      var7.append("\n");
      var2 = var7.toString();
      System.out.println(var2);
   }

   private void displaySolverVariables() {
      StringBuilder var1 = new StringBuilder();
      var1.append("Display Rows (");
      var1.append(this.mNumRows);
      var1.append("x");
      var1.append(this.mNumColumns);
      var1.append(")\n");
      String var2 = var1.toString();
      System.out.println(var2);
   }

   private int enforceBFS(LinearSystem.Row var1) throws Exception {
      int var5 = 0;

      while (true) {
         if (var5 >= this.mNumRows) {
            var26 = false;
            break;
         }

         if (this.mRows[var5].variable.mType != SolverVariable.Type.UNRESTRICTED && this.mRows[var5].constantValue < 0.0F) {
            var26 = true;
            break;
         }

         var5++;
      }

      if (var26) {
         boolean var9 = false;
         var5 = 0;

         while (!var9) {
            Metrics var18 = sMetrics;
            if (var18 != null) {
               var18.bfs++;
            }

            int var15 = var5 + 1;
            float var2 = Float.MAX_VALUE;
            var5 = 0;
            int var6 = -1;
            int var7 = -1;
            int var8 = 0;

            while (var5 < this.mNumRows) {
               ArrayRow var19 = this.mRows[var5];
               float var3;
               int var11;
               int var12;
               int var13;
               if (var19.variable.mType == SolverVariable.Type.UNRESTRICTED) {
                  var3 = var2;
                  var11 = var6;
                  var12 = var7;
                  var13 = var8;
               } else if (var19.isSimpleDefinition) {
                  var3 = var2;
                  var11 = var6;
                  var12 = var7;
                  var13 = var8;
               } else {
                  var3 = var2;
                  var11 = var6;
                  var12 = var7;
                  var13 = var8;
                  if (var19.constantValue < 0.0F) {
                     if (SKIP_COLUMNS) {
                        int var16 = var19.variables.getCurrentSize();
                        int var42 = 0;

                        while (true) {
                           var3 = var2;
                           var11 = var6;
                           var12 = var7;
                           var13 = var8;
                           if (var42 >= var16) {
                              break;
                           }

                           SolverVariable var43 = var19.variables.getVariable(var42);
                           float var25 = var19.variables.get(var43);
                           if (var25 <= 0.0F) {
                              var3 = var2;
                              var12 = var6;
                              var13 = var7;
                              var11 = var8;
                           } else {
                              int var33 = 0;
                              int var31 = var6;
                              var6 = var33;

                              while (true) {
                                 var3 = var2;
                                 var12 = var31;
                                 var13 = var7;
                                 var11 = var8;
                                 if (var6 >= 9) {
                                    break;
                                 }

                                 label158: {
                                    var3 = var43.strengthVector[var6] / var25;
                                    if (!(var3 < var2) || var6 != var8) {
                                       var33 = var8;
                                       if (var6 <= var8) {
                                          break label158;
                                       }
                                    }

                                    var7 = var43.id;
                                    var33 = var6;
                                    var31 = var5;
                                    var2 = var3;
                                 }

                                 var6++;
                                 var8 = var33;
                              }
                           }

                           var42++;
                           var2 = var3;
                           var6 = var12;
                           var7 = var13;
                           var8 = var11;
                        }
                     } else {
                        int var10 = 1;

                        while (true) {
                           var3 = var2;
                           var11 = var6;
                           var12 = var7;
                           var13 = var8;
                           if (var10 >= this.mNumColumns) {
                              break;
                           }

                           SolverVariable var17 = this.mCache.mIndexedVariables[var10];
                           float var4 = var19.variables.get(var17);
                           int var14;
                           if (var4 <= 0.0F) {
                              var3 = var2;
                              var14 = var6;
                              var12 = var7;
                              var13 = var8;
                           } else {
                              int var36 = 0;
                              var11 = var6;
                              var6 = var36;

                              while (true) {
                                 var3 = var2;
                                 var14 = var11;
                                 var12 = var7;
                                 var13 = var8;
                                 if (var6 >= 9) {
                                    break;
                                 }

                                 label159: {
                                    var3 = var17.strengthVector[var6] / var4;
                                    if (!(var3 < var2) || var6 != var8) {
                                       var36 = var8;
                                       if (var6 <= var8) {
                                          break label159;
                                       }
                                    }

                                    var7 = var10;
                                    var36 = var6;
                                    var11 = var5;
                                    var2 = var3;
                                 }

                                 var6++;
                                 var8 = var36;
                              }
                           }

                           var10++;
                           var2 = var3;
                           var6 = var14;
                           var7 = var12;
                           var8 = var13;
                        }
                     }
                  }
               }

               var5++;
               var2 = var3;
               var6 = var11;
               var7 = var12;
               var8 = var13;
            }

            if (var6 != -1) {
               ArrayRow var44 = this.mRows[var6];
               var44.variable.definitionId = -1;
               Metrics var20 = sMetrics;
               if (var20 != null) {
                  var20.pivots++;
               }

               var44.pivot(this.mCache.mIndexedVariables[var7]);
               var44.variable.definitionId = var6;
               var44.variable.updateReferencesWithNewDefinition(this, var44);
            } else {
               var9 = true;
            }

            var5 = var15;
            if (var15 > this.mNumColumns / 2) {
               var9 = true;
               var5 = var15;
            }
         }
      } else {
         var5 = 0;
      }

      return var5;
   }

   private String getDisplaySize(int var1) {
      var1 *= 4;
      int var3 = var1 / 1024;
      int var2 = var3 / 1024;
      if (var2 > 0) {
         StringBuilder var7 = new StringBuilder();
         var7.append("");
         var7.append(var2);
         var7.append(" Mb");
         return var7.toString();
      } else if (var3 > 0) {
         StringBuilder var6 = new StringBuilder();
         var6.append("");
         var6.append(var3);
         var6.append(" Kb");
         return var6.toString();
      } else {
         StringBuilder var4 = new StringBuilder();
         var4.append("");
         var4.append(var1);
         var4.append(" bytes");
         return var4.toString();
      }
   }

   private String getDisplayStrength(int var1) {
      if (var1 == 1) {
         return "LOW";
      } else if (var1 == 2) {
         return "MEDIUM";
      } else if (var1 == 3) {
         return "HIGH";
      } else if (var1 == 4) {
         return "HIGHEST";
      } else if (var1 == 5) {
         return "EQUALITY";
      } else if (var1 == 8) {
         return "FIXED";
      } else {
         return var1 == 6 ? "BARRIER" : "NONE";
      }
   }

   public static Metrics getMetrics() {
      return sMetrics;
   }

   private void increaseTableSize() {
      int var1 = this.TABLE_SIZE * 2;
      this.TABLE_SIZE = var1;
      this.mRows = Arrays.copyOf(this.mRows, var1);
      Cache var2 = this.mCache;
      var2.mIndexedVariables = Arrays.copyOf(var2.mIndexedVariables, this.TABLE_SIZE);
      var1 = this.TABLE_SIZE;
      this.mAlreadyTestedCandidates = new boolean[var1];
      this.mMaxColumns = var1;
      this.mMaxRows = var1;
      Metrics var4 = sMetrics;
      if (var4 != null) {
         var4.tableSizeIncrease++;
         Metrics var5 = sMetrics;
         var5.maxTableSize = Math.max(var5.maxTableSize, (long)this.TABLE_SIZE);
         Metrics var6 = sMetrics;
         var6.lastTableSize = var6.maxTableSize;
      }
   }

   private final int optimize(LinearSystem.Row var1, boolean var2) {
      Metrics var11 = sMetrics;
      if (var11 != null) {
         var11.optimize++;
      }

      for (int var6 = 0; var6 < this.mNumColumns; var6++) {
         this.mAlreadyTestedCandidates[var6] = false;
      }

      boolean var7 = false;
      int var15 = 0;

      while (!var7) {
         var11 = sMetrics;
         if (var11 != null) {
            var11.iterations++;
         }

         int var10 = var15 + 1;
         if (var10 >= this.mNumColumns * 2) {
            return var10;
         }

         if (var1.getKey() != null) {
            this.mAlreadyTestedCandidates[var1.getKey().id] = true;
         }

         SolverVariable var18 = var1.getPivotCandidate(this, this.mAlreadyTestedCandidates);
         if (var18 != null) {
            if (this.mAlreadyTestedCandidates[var18.id]) {
               return var10;
            }

            this.mAlreadyTestedCandidates[var18.id] = true;
         }

         if (var18 != null) {
            float var4 = Float.MAX_VALUE;
            var15 = 0;
            int var8 = -1;

            while (var15 < this.mNumRows) {
               ArrayRow var12 = this.mRows[var15];
               float var3;
               int var9;
               if (var12.variable.mType == SolverVariable.Type.UNRESTRICTED) {
                  var3 = var4;
                  var9 = var8;
               } else if (var12.isSimpleDefinition) {
                  var3 = var4;
                  var9 = var8;
               } else {
                  var3 = var4;
                  var9 = var8;
                  if (var12.hasVariable(var18)) {
                     float var5 = var12.variables.get(var18);
                     var3 = var4;
                     var9 = var8;
                     if (var5 < 0.0F) {
                        var5 = -var12.constantValue / var5;
                        var3 = var4;
                        var9 = var8;
                        if (var5 < var4) {
                           var9 = var15;
                           var3 = var5;
                        }
                     }
                  }
               }

               var15++;
               var4 = var3;
               var8 = var9;
            }

            var15 = var10;
            if (var8 > -1) {
               ArrayRow var19 = this.mRows[var8];
               var19.variable.definitionId = -1;
               Metrics var13 = sMetrics;
               if (var13 != null) {
                  var13.pivots++;
               }

               var19.pivot(var18);
               var19.variable.definitionId = var8;
               var19.variable.updateReferencesWithNewDefinition(this, var19);
               var15 = var10;
            }
         } else {
            var7 = true;
            var15 = var10;
         }
      }

      return var15;
   }

   private void releaseRows() {
      boolean var3 = OPTIMIZED_ENGINE;
      int var1 = 0;
      byte var2 = 0;
      if (var3) {
         for (int var5 = var2; var5 < this.mNumRows; var5++) {
            ArrayRow var6 = this.mRows[var5];
            if (var6 != null) {
               this.mCache.optimizedArrayRowPool.release(var6);
            }

            this.mRows[var5] = null;
         }
      } else {
         while (var1 < this.mNumRows) {
            ArrayRow var4 = this.mRows[var1];
            if (var4 != null) {
               this.mCache.arrayRowPool.release(var4);
            }

            this.mRows[var1] = null;
            var1++;
         }
      }
   }

   public void addCenterPoint(ConstraintWidget var1, ConstraintWidget var2, float var3, int var4) {
      SolverVariable var12 = this.createObjectVariable(var1.getAnchor(ConstraintAnchor.Type.LEFT));
      SolverVariable var14 = this.createObjectVariable(var1.getAnchor(ConstraintAnchor.Type.TOP));
      SolverVariable var11 = this.createObjectVariable(var1.getAnchor(ConstraintAnchor.Type.RIGHT));
      SolverVariable var16 = this.createObjectVariable(var1.getAnchor(ConstraintAnchor.Type.BOTTOM));
      SolverVariable var13 = this.createObjectVariable(var2.getAnchor(ConstraintAnchor.Type.LEFT));
      SolverVariable var15 = this.createObjectVariable(var2.getAnchor(ConstraintAnchor.Type.TOP));
      SolverVariable var18 = this.createObjectVariable(var2.getAnchor(ConstraintAnchor.Type.RIGHT));
      SolverVariable var19 = this.createObjectVariable(var2.getAnchor(ConstraintAnchor.Type.BOTTOM));
      ArrayRow var17 = this.createRow();
      double var7 = (double)var3;
      double var9 = Math.sin(var7);
      double var5 = (double)var4;
      var17.createRowWithAngle(var14, var16, var15, var19, (float)(var9 * var5));
      this.addConstraint(var17);
      ArrayRow var20 = this.createRow();
      var20.createRowWithAngle(var12, var11, var13, var18, (float)(Math.cos(var7) * var5));
      this.addConstraint(var20);
   }

   public void addCentering(SolverVariable var1, SolverVariable var2, int var3, float var4, SolverVariable var5, SolverVariable var6, int var7, int var8) {
      ArrayRow var9 = this.createRow();
      var9.createRowCentering(var1, var2, var3, var4, var5, var6, var7);
      if (var8 != 8) {
         var9.addError(this, var8);
      }

      this.addConstraint(var9);
   }

   public void addConstraint(ArrayRow var1) {
      if (var1 != null) {
         Metrics var4 = sMetrics;
         if (var4 != null) {
            var4.constraints++;
            if (var1.isSimpleDefinition) {
               var4 = sMetrics;
               var4.simpleconstraints++;
            }
         }

         int var2 = this.mNumRows;
         boolean var3 = true;
         if (var2 + 1 >= this.mMaxRows || this.mNumColumns + 1 >= this.mMaxColumns) {
            this.increaseTableSize();
         }

         int var6 = 0;
         if (!var1.isSimpleDefinition) {
            var1.updateFromSystem(this);
            if (var1.isEmpty()) {
               return;
            }

            label54: {
               var1.ensurePositiveConstant();
               if (var1.chooseSubject(this)) {
                  SolverVariable var9 = this.createExtraVariable();
                  var1.variable = var9;
                  var6 = this.mNumRows;
                  this.addRow(var1);
                  if (this.mNumRows == var6 + 1) {
                     this.mTempGoal.initFromRow(var1);
                     this.optimize(this.mTempGoal, true);
                     var6 = var3;
                     if (var9.definitionId == -1) {
                        if (var1.variable == var9) {
                           SolverVariable var10 = var1.pickPivot(var9);
                           if (var10 != null) {
                              Metrics var5 = sMetrics;
                              if (var5 != null) {
                                 var5.pivots++;
                              }

                              var1.pivot(var10);
                           }
                        }

                        if (!var1.isSimpleDefinition) {
                           var1.variable.updateReferencesWithNewDefinition(this, var1);
                        }

                        if (OPTIMIZED_ENGINE) {
                           this.mCache.optimizedArrayRowPool.release(var1);
                        } else {
                           this.mCache.arrayRowPool.release(var1);
                        }

                        this.mNumRows--;
                        var6 = var3;
                     }
                     break label54;
                  }
               }

               var6 = 0;
            }

            if (!var1.hasKeyVariable()) {
               return;
            }
         }

         if (!var6) {
            this.addRow(var1);
         }
      }
   }

   public ArrayRow addEquality(SolverVariable var1, SolverVariable var2, int var3, int var4) {
      if (USE_BASIC_SYNONYMS && var4 == 8 && var2.isFinalValue && var1.definitionId == -1) {
         var1.setFinalValue(this, var2.computedValue + (float)var3);
         return null;
      } else {
         ArrayRow var5 = this.createRow();
         var5.createRowEquals(var1, var2, var3);
         if (var4 != 8) {
            var5.addError(this, var4);
         }

         this.addConstraint(var5);
         return var5;
      }
   }

   public void addEquality(SolverVariable var1, int var2) {
      if (USE_BASIC_SYNONYMS && var1.definitionId == -1) {
         float var3 = (float)var2;
         var1.setFinalValue(this, var3);

         for (int var6 = 0; var6 < this.mVariablesID + 1; var6++) {
            SolverVariable var9 = this.mCache.mIndexedVariables[var6];
            if (var9 != null && var9.isSynonym && var9.synonym == var1.id) {
               var9.setFinalValue(this, var9.synonymDelta + var3);
            }
         }
      } else {
         int var4 = var1.definitionId;
         if (var1.definitionId != -1) {
            ArrayRow var5 = this.mRows[var4];
            if (var5.isSimpleDefinition) {
               var5.constantValue = (float)var2;
            } else if (var5.variables.getCurrentSize() == 0) {
               var5.isSimpleDefinition = true;
               var5.constantValue = (float)var2;
            } else {
               var5 = this.createRow();
               var5.createRowEquals(var1, var2);
               this.addConstraint(var5);
            }
         } else {
            ArrayRow var8 = this.createRow();
            var8.createRowDefinition(var1, var2);
            this.addConstraint(var8);
         }
      }
   }

   public void addGreaterBarrier(SolverVariable var1, SolverVariable var2, int var3, boolean var4) {
      ArrayRow var5 = this.createRow();
      SolverVariable var6 = this.createSlackVariable();
      var6.strength = 0;
      var5.createRowGreaterThan(var1, var2, var6, var3);
      this.addConstraint(var5);
   }

   public void addGreaterThan(SolverVariable var1, SolverVariable var2, int var3, int var4) {
      ArrayRow var6 = this.createRow();
      SolverVariable var5 = this.createSlackVariable();
      var5.strength = 0;
      var6.createRowGreaterThan(var1, var2, var5, var3);
      if (var4 != 8) {
         this.addSingleError(var6, (int)(var6.variables.get(var5) * -1.0F), var4);
      }

      this.addConstraint(var6);
   }

   public void addLowerBarrier(SolverVariable var1, SolverVariable var2, int var3, boolean var4) {
      ArrayRow var5 = this.createRow();
      SolverVariable var6 = this.createSlackVariable();
      var6.strength = 0;
      var5.createRowLowerThan(var1, var2, var6, var3);
      this.addConstraint(var5);
   }

   public void addLowerThan(SolverVariable var1, SolverVariable var2, int var3, int var4) {
      ArrayRow var6 = this.createRow();
      SolverVariable var5 = this.createSlackVariable();
      var5.strength = 0;
      var6.createRowLowerThan(var1, var2, var5, var3);
      if (var4 != 8) {
         this.addSingleError(var6, (int)(var6.variables.get(var5) * -1.0F), var4);
      }

      this.addConstraint(var6);
   }

   public void addRatio(SolverVariable var1, SolverVariable var2, SolverVariable var3, SolverVariable var4, float var5, int var6) {
      ArrayRow var7 = this.createRow();
      var7.createRowDimensionRatio(var1, var2, var3, var4, var5);
      if (var6 != 8) {
         var7.addError(this, var6);
      }

      this.addConstraint(var7);
   }

   void addSingleError(ArrayRow var1, int var2, int var3) {
      var1.addSingleError(this.createErrorVariable(var3, null), var2);
   }

   public void addSynonym(SolverVariable var1, SolverVariable var2, int var3) {
      if (var1.definitionId == -1 && var3 == 0) {
         SolverVariable var5 = var2;
         if (var2.isSynonym) {
            float var4 = var2.synonymDelta;
            var5 = this.mCache.mIndexedVariables[var2.synonym];
         }

         if (var1.isSynonym) {
            float var7 = var1.synonymDelta;
            var1 = this.mCache.mIndexedVariables[var1.synonym];
         } else {
            var1.setSynonym(this, var5, 0.0F);
         }
      } else {
         this.addEquality(var1, var2, var3, 8);
      }
   }

   final void cleanupRows() {
      int var1 = 0;

      while (var1 < this.mNumRows) {
         ArrayRow var5 = this.mRows[var1];
         if (var5.variables.getCurrentSize() == 0) {
            var5.isSimpleDefinition = true;
         }

         int var2 = var1;
         if (var5.isSimpleDefinition) {
            var5.variable.computedValue = var5.constantValue;
            var5.variable.removeFromRow(var5);
            var2 = var1;

            while (true) {
               int var3 = this.mNumRows;
               if (var2 >= var3 - 1) {
                  this.mRows[var3 - 1] = null;
                  this.mNumRows = var3 - 1;
                  var2 = var1 - 1;
                  if (OPTIMIZED_ENGINE) {
                     this.mCache.optimizedArrayRowPool.release(var5);
                  } else {
                     this.mCache.arrayRowPool.release(var5);
                  }
                  break;
               }

               ArrayRow[] var4 = this.mRows;
               var3 = var2 + 1;
               var4[var2] = var4[var3];
               var2 = var3;
            }
         }

         var1 = var2 + 1;
      }
   }

   public SolverVariable createErrorVariable(int var1, String var2) {
      Metrics var4 = sMetrics;
      if (var4 != null) {
         var4.errors++;
      }

      if (this.mNumColumns + 1 >= this.mMaxColumns) {
         this.increaseTableSize();
      }

      SolverVariable var5 = this.acquireSolverVariable(SolverVariable.Type.ERROR, var2);
      int var3 = this.mVariablesID + 1;
      this.mVariablesID = var3;
      this.mNumColumns++;
      var5.id = var3;
      var5.strength = var1;
      this.mCache.mIndexedVariables[this.mVariablesID] = var5;
      this.mGoal.addError(var5);
      return var5;
   }

   public SolverVariable createExtraVariable() {
      Metrics var2 = sMetrics;
      if (var2 != null) {
         var2.extravariables++;
      }

      if (this.mNumColumns + 1 >= this.mMaxColumns) {
         this.increaseTableSize();
      }

      SolverVariable var3 = this.acquireSolverVariable(SolverVariable.Type.SLACK, null);
      int var1 = this.mVariablesID + 1;
      this.mVariablesID = var1;
      this.mNumColumns++;
      var3.id = var1;
      this.mCache.mIndexedVariables[this.mVariablesID] = var3;
      return var3;
   }

   public SolverVariable createObjectVariable(Object var1) {
      SolverVariable var3 = null;
      if (var1 == null) {
         return null;
      } else {
         if (this.mNumColumns + 1 >= this.mMaxColumns) {
            this.increaseTableSize();
         }

         if (var1 instanceof ConstraintAnchor) {
            ConstraintAnchor var4 = (ConstraintAnchor)var1;
            var3 = var4.getSolverVariable();
            var1 = var3;
            if (var3 == null) {
               var4.resetSolverVariable(this.mCache);
               var1 = var4.getSolverVariable();
            }

            if (var1.id != -1 && var1.id <= this.mVariablesID && this.mCache.mIndexedVariables[var1.id] != null) {
               return var1;
            }

            if (var1.id != -1) {
               var1.reset();
            }

            int var2 = this.mVariablesID + 1;
            this.mVariablesID = var2;
            this.mNumColumns++;
            var1.id = var2;
            var1.mType = SolverVariable.Type.UNRESTRICTED;
            this.mCache.mIndexedVariables[this.mVariablesID] = var1;
            var3 = var1;
         }

         return var3;
      }
   }

   public ArrayRow createRow() {
      Object var1;
      if (OPTIMIZED_ENGINE) {
         var1 = this.mCache.optimizedArrayRowPool.acquire();
         if (var1 == null) {
            var1 = new LinearSystem.ValuesRow(this, this.mCache);
            OPTIMIZED_ARRAY_ROW_CREATION++;
         } else {
            ((ArrayRow)var1).reset();
         }
      } else {
         var1 = this.mCache.arrayRowPool.acquire();
         if (var1 == null) {
            var1 = new ArrayRow(this.mCache);
            ARRAY_ROW_CREATION++;
         } else {
            ((ArrayRow)var1).reset();
         }
      }

      SolverVariable.increaseErrorId();
      return (ArrayRow)var1;
   }

   public SolverVariable createSlackVariable() {
      Metrics var2 = sMetrics;
      if (var2 != null) {
         var2.slackvariables++;
      }

      if (this.mNumColumns + 1 >= this.mMaxColumns) {
         this.increaseTableSize();
      }

      SolverVariable var3 = this.acquireSolverVariable(SolverVariable.Type.SLACK, null);
      int var1 = this.mVariablesID + 1;
      this.mVariablesID = var1;
      this.mNumColumns++;
      var3.id = var1;
      this.mCache.mIndexedVariables[this.mVariablesID] = var3;
      return var3;
   }

   public void displayReadableRows() {
      this.displaySolverVariables();
      StringBuilder var3 = new StringBuilder();
      var3.append(" num vars ");
      var3.append(this.mVariablesID);
      var3.append("\n");
      String var9 = var3.toString();
      byte var2 = 0;
      int var1 = 0;

      while (var1 < this.mVariablesID + 1) {
         SolverVariable var5 = this.mCache.mIndexedVariables[var1];
         String var4 = var9;
         if (var5 != null) {
            var4 = var9;
            if (var5.isFinalValue) {
               StringBuilder var13 = new StringBuilder();
               var13.append(var9);
               var13.append(" $[");
               var13.append(var1);
               var13.append("] => ");
               var13.append(var5);
               var13.append(" = ");
               var13.append(var5.computedValue);
               var13.append("\n");
               var4 = var13.toString();
            }
         }

         var1++;
         var9 = var4;
      }

      StringBuilder var14 = new StringBuilder();
      var14.append(var9);
      var14.append("\n");
      String var10 = var14.toString();
      var1 = 0;

      while (var1 < this.mVariablesID + 1) {
         SolverVariable var22 = this.mCache.mIndexedVariables[var1];
         String var15 = var10;
         if (var22 != null) {
            var15 = var10;
            if (var22.isSynonym) {
               SolverVariable var6 = this.mCache.mIndexedVariables[var22.synonym];
               var14 = new StringBuilder();
               var14.append(var10);
               var14.append(" ~[");
               var14.append(var1);
               var14.append("] => ");
               var14.append(var22);
               var14.append(" = ");
               var14.append(var6);
               var14.append(" + ");
               var14.append(var22.synonymDelta);
               var14.append("\n");
               var15 = var14.toString();
            }
         }

         var1++;
         var10 = var15;
      }

      var14 = new StringBuilder();
      var14.append(var10);
      var14.append("\n\n #  ");
      String var11 = var14.toString();

      for (int var8 = var2; var8 < this.mNumRows; var8++) {
         var14 = new StringBuilder();
         var14.append(var11);
         var14.append(this.mRows[var8].toReadableString());
         String var19 = var14.toString();
         var3 = new StringBuilder();
         var3.append(var19);
         var3.append("\n #  ");
         var11 = var3.toString();
      }

      String var20 = var11;
      if (this.mGoal != null) {
         var14 = new StringBuilder();
         var14.append(var11);
         var14.append("Goal: ");
         var14.append(this.mGoal);
         var14.append("\n");
         var20 = var14.toString();
      }

      System.out.println(var20);
   }

   void displaySystemInformation() {
      int var3 = 0;
      int var1 = 0;

      while (var3 < this.TABLE_SIZE) {
         ArrayRow[] var5 = this.mRows;
         int var2 = var1;
         if (var5[var3] != null) {
            var2 = var1 + var5[var3].sizeInBytes();
         }

         var3++;
         var1 = var2;
      }

      var3 = 0;
      int var7 = 0;

      while (var3 < this.mNumRows) {
         ArrayRow[] var10 = this.mRows;
         int var4 = var7;
         if (var10[var3] != null) {
            var4 = var7 + var10[var3].sizeInBytes();
         }

         var3++;
         var7 = var4;
      }

      PrintStream var11 = System.out;
      StringBuilder var6 = new StringBuilder();
      var6.append("Linear System -> Table size: ");
      var6.append(this.TABLE_SIZE);
      var6.append(" (");
      var3 = this.TABLE_SIZE;
      var6.append(this.getDisplaySize(var3 * var3));
      var6.append(") -- row sizes: ");
      var6.append(this.getDisplaySize(var1));
      var6.append(", actual size: ");
      var6.append(this.getDisplaySize(var7));
      var6.append(" rows: ");
      var6.append(this.mNumRows);
      var6.append("/");
      var6.append(this.mMaxRows);
      var6.append(" cols: ");
      var6.append(this.mNumColumns);
      var6.append("/");
      var6.append(this.mMaxColumns);
      var6.append(" ");
      var6.append(0);
      var6.append(" occupied cells, ");
      var6.append(this.getDisplaySize(0));
      var11.println(var6.toString());
   }

   public void displayVariablesReadableRows() {
      this.displaySolverVariables();
      String var2 = "";
      int var1 = 0;

      while (var1 < this.mNumRows) {
         String var3 = var2;
         if (this.mRows[var1].variable.mType == SolverVariable.Type.UNRESTRICTED) {
            StringBuilder var6 = new StringBuilder();
            var6.append(var2);
            var6.append(this.mRows[var1].toReadableString());
            var2 = var6.toString();
            StringBuilder var7 = new StringBuilder();
            var7.append(var2);
            var7.append("\n");
            var3 = var7.toString();
         }

         var1++;
         var2 = var3;
      }

      StringBuilder var8 = new StringBuilder();
      var8.append(var2);
      var8.append(this.mGoal);
      var8.append("\n");
      var2 = var8.toString();
      System.out.println(var2);
   }

   public void fillMetrics(Metrics var1) {
      sMetrics = var1;
   }

   public Cache getCache() {
      return this.mCache;
   }

   LinearSystem.Row getGoal() {
      return this.mGoal;
   }

   public int getMemoryUsed() {
      int var2 = 0;
      int var1 = 0;

      while (var2 < this.mNumRows) {
         ArrayRow[] var4 = this.mRows;
         int var3 = var1;
         if (var4[var2] != null) {
            var3 = var1 + var4[var2].sizeInBytes();
         }

         var2++;
         var1 = var3;
      }

      return var1;
   }

   public int getNumEquations() {
      return this.mNumRows;
   }

   public int getNumVariables() {
      return this.mVariablesID;
   }

   public int getObjectVariableValue(Object var1) {
      var1 = ((ConstraintAnchor)var1).getSolverVariable();
      return var1 != null ? (int)(var1.computedValue + 0.5F) : 0;
   }

   ArrayRow getRow(int var1) {
      return this.mRows[var1];
   }

   float getValueFor(String var1) {
      SolverVariable var2 = this.getVariable(var1, SolverVariable.Type.UNRESTRICTED);
      return var2 == null ? 0.0F : var2.computedValue;
   }

   SolverVariable getVariable(String var1, SolverVariable.Type var2) {
      if (this.mVariables == null) {
         this.mVariables = new HashMap<>();
      }

      SolverVariable var4 = this.mVariables.get(var1);
      SolverVariable var3 = var4;
      if (var4 == null) {
         var3 = this.createVariable(var1, var2);
      }

      return var3;
   }

   public void minimize() throws Exception {
      Metrics var3 = sMetrics;
      if (var3 != null) {
         var3.minimize++;
      }

      if (this.mGoal.isEmpty()) {
         this.computeValues();
      } else {
         if (!this.graphOptimizer && !this.newgraphOptimizer) {
            this.minimizeGoal(this.mGoal);
         } else {
            var3 = sMetrics;
            if (var3 != null) {
               var3.graphOptimizer++;
            }

            boolean var2 = false;
            int var1 = 0;

            while (true) {
               if (var1 >= this.mNumRows) {
                  var4 = true;
                  break;
               }

               if (!this.mRows[var1].isSimpleDefinition) {
                  var4 = var2;
                  break;
               }

               var1++;
            }

            if (!var4) {
               this.minimizeGoal(this.mGoal);
            } else {
               var3 = sMetrics;
               if (var3 != null) {
                  var3.fullySolved++;
               }

               this.computeValues();
            }
         }
      }
   }

   void minimizeGoal(LinearSystem.Row var1) throws Exception {
      Metrics var2 = sMetrics;
      if (var2 != null) {
         var2.minimizeGoal++;
         var2 = sMetrics;
         var2.maxVariables = Math.max(var2.maxVariables, (long)this.mNumColumns);
         var2 = sMetrics;
         var2.maxRows = Math.max(var2.maxRows, (long)this.mNumRows);
      }

      this.enforceBFS(var1);
      this.optimize(var1, false);
      this.computeValues();
   }

   public void removeRow(ArrayRow var1) {
      if (var1.isSimpleDefinition && var1.variable != null) {
         if (var1.variable.definitionId != -1) {
            int var2 = var1.variable.definitionId;

            while (true) {
               int var3 = this.mNumRows;
               if (var2 >= var3 - 1) {
                  this.mNumRows = var3 - 1;
                  break;
               }

               ArrayRow[] var4 = this.mRows;
               var3 = var2 + 1;
               SolverVariable var6 = var4[var3].variable;
               if (var6.definitionId == var3) {
                  var6.definitionId = var2;
               }

               var4 = this.mRows;
               var4[var2] = var4[var3];
               var2 = var3;
            }
         }

         if (!var1.variable.isFinalValue) {
            var1.variable.setFinalValue(this, var1.constantValue);
         }

         if (OPTIMIZED_ENGINE) {
            this.mCache.optimizedArrayRowPool.release(var1);
         } else {
            this.mCache.arrayRowPool.release(var1);
         }
      }
   }

   public void reset() {
      for (int var1 = 0; var1 < this.mCache.mIndexedVariables.length; var1++) {
         SolverVariable var2 = this.mCache.mIndexedVariables[var1];
         if (var2 != null) {
            var2.reset();
         }
      }

      this.mCache.solverVariablePool.releaseAll(this.mPoolVariables, this.mPoolVariablesCount);
      this.mPoolVariablesCount = 0;
      Arrays.fill(this.mCache.mIndexedVariables, null);
      HashMap var4 = this.mVariables;
      if (var4 != null) {
         var4.clear();
      }

      this.mVariablesID = 0;
      this.mGoal.clear();
      this.mNumColumns = 1;

      for (int var3 = 0; var3 < this.mNumRows; var3++) {
         ArrayRow[] var5 = this.mRows;
         if (var5[var3] != null) {
            var5[var3].used = false;
         }
      }

      this.releaseRows();
      this.mNumRows = 0;
      if (OPTIMIZED_ENGINE) {
         this.mTempGoal = new LinearSystem.ValuesRow(this, this.mCache);
      } else {
         this.mTempGoal = new ArrayRow(this.mCache);
      }
   }

   interface Row {
      void addError(SolverVariable var1);

      void clear();

      SolverVariable getKey();

      SolverVariable getPivotCandidate(LinearSystem var1, boolean[] var2);

      void initFromRow(LinearSystem.Row var1);

      boolean isEmpty();

      void updateFromFinalVariable(LinearSystem var1, SolverVariable var2, boolean var3);

      void updateFromRow(LinearSystem var1, ArrayRow var2, boolean var3);

      void updateFromSystem(LinearSystem var1);
   }

   class ValuesRow extends ArrayRow {
      final LinearSystem this$0;

      public ValuesRow(LinearSystem var1, Cache var2) {
         this.this$0 = var1;
         this.variables = new SolverVariableValues(this, var2);
      }
   }
}
