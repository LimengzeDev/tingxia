package androidx.constraintlayout.core.motion.utils;

public class StopLogicEngine implements StopEngine {
   private static final float EPSILON = 1.0E-5F;
   private boolean mBackwards = false;
   private boolean mDone = false;
   private float mLastPosition;
   private int mNumberOfStages;
   private float mStage1Duration;
   private float mStage1EndPosition;
   private float mStage1Velocity;
   private float mStage2Duration;
   private float mStage2EndPosition;
   private float mStage2Velocity;
   private float mStage3Duration;
   private float mStage3EndPosition;
   private float mStage3Velocity;
   private float mStartPosition;
   private String mType;

   private float calcY(float var1) {
      this.mDone = false;
      float var2 = this.mStage1Duration;
      if (var1 <= var2) {
         float var11 = this.mStage1Velocity;
         return var11 * var1 + (this.mStage2Velocity - var11) * var1 * var1 / (var2 * 2.0F);
      } else {
         int var5 = this.mNumberOfStages;
         if (var5 == 1) {
            return this.mStage1EndPosition;
         } else {
            float var4 = var1 - var2;
            var2 = this.mStage2Duration;
            if (var4 < var2) {
               float var10 = this.mStage1EndPosition;
               var1 = this.mStage2Velocity;
               return var10 + var1 * var4 + (this.mStage3Velocity - var1) * var4 * var4 / (var2 * 2.0F);
            } else if (var5 == 2) {
               return this.mStage2EndPosition;
            } else {
               var4 -= var2;
               float var3 = this.mStage3Duration;
               if (var4 <= var3) {
                  var2 = this.mStage2EndPosition;
                  var1 = this.mStage3Velocity;
                  return var2 + var1 * var4 - var1 * var4 * var4 / (var3 * 2.0F);
               } else {
                  this.mDone = true;
                  return this.mStage3EndPosition;
               }
            }
         }
      }
   }

   private void setup(float var1, float var2, float var3, float var4, float var5) {
      this.mDone = false;
      float var6 = var1;
      if (var1 == 0.0F) {
         var6 = 1.0E-4F;
      }

      this.mStage1Velocity = var6;
      var1 = var6 / var3;
      float var7 = var1 * var6 / 2.0F;
      if (var6 < 0.0F) {
         var1 = (float)Math.sqrt((double)((var2 - -var6 / var3 * var6 / 2.0F) * var3));
         if (var1 < var4) {
            this.mType = "backward accelerate, decelerate";
            this.mNumberOfStages = 2;
            this.mStage1Velocity = var6;
            this.mStage2Velocity = var1;
            this.mStage3Velocity = 0.0F;
            var4 = (var1 - var6) / var3;
            this.mStage1Duration = var4;
            this.mStage2Duration = var1 / var3;
            this.mStage1EndPosition = (var6 + var1) * var4 / 2.0F;
            this.mStage2EndPosition = var2;
            this.mStage3EndPosition = var2;
         } else {
            this.mType = "backward accelerate cruse decelerate";
            this.mNumberOfStages = 3;
            this.mStage1Velocity = var6;
            this.mStage2Velocity = var4;
            this.mStage3Velocity = var4;
            var5 = (var4 - var6) / var3;
            this.mStage1Duration = var5;
            var1 = var4 / var3;
            this.mStage3Duration = var1;
            var3 = (var6 + var4) * var5 / 2.0F;
            var1 = var1 * var4 / 2.0F;
            this.mStage2Duration = (var2 - var3 - var1) / var4;
            this.mStage1EndPosition = var3;
            this.mStage2EndPosition = var2 - var1;
            this.mStage3EndPosition = var2;
         }
      } else if (var7 >= var2) {
         this.mType = "hard stop";
         var1 = 2.0F * var2 / var6;
         this.mNumberOfStages = 1;
         this.mStage1Velocity = var6;
         this.mStage2Velocity = 0.0F;
         this.mStage1EndPosition = var2;
         this.mStage1Duration = var1;
      } else {
         float var8 = var2 - var7;
         var7 = var8 / var6;
         if (var7 + var1 < var5) {
            this.mType = "cruse decelerate";
            this.mNumberOfStages = 2;
            this.mStage1Velocity = var6;
            this.mStage2Velocity = var6;
            this.mStage3Velocity = 0.0F;
            this.mStage1EndPosition = var8;
            this.mStage2EndPosition = var2;
            this.mStage1Duration = var7;
            this.mStage2Duration = var1;
         } else {
            var7 = (float)Math.sqrt((double)(var3 * var2 + var6 * var6 / 2.0F));
            var5 = (var7 - var6) / var3;
            this.mStage1Duration = var5;
            var1 = var7 / var3;
            this.mStage2Duration = var1;
            if (var7 < var4) {
               this.mType = "accelerate decelerate";
               this.mNumberOfStages = 2;
               this.mStage1Velocity = var6;
               this.mStage2Velocity = var7;
               this.mStage3Velocity = 0.0F;
               this.mStage1Duration = var5;
               this.mStage2Duration = var1;
               this.mStage1EndPosition = (var6 + var7) * var5 / 2.0F;
               this.mStage2EndPosition = var2;
            } else {
               this.mType = "accelerate cruse decelerate";
               this.mNumberOfStages = 3;
               this.mStage1Velocity = var6;
               this.mStage2Velocity = var4;
               this.mStage3Velocity = var4;
               var1 = (var4 - var6) / var3;
               this.mStage1Duration = var1;
               var3 = var4 / var3;
               this.mStage3Duration = var3;
               var1 = (var6 + var4) * var1 / 2.0F;
               var3 = var3 * var4 / 2.0F;
               this.mStage2Duration = (var2 - var1 - var3) / var4;
               this.mStage1EndPosition = var1;
               this.mStage2EndPosition = var2 - var3;
               this.mStage3EndPosition = var2;
            }
         }
      }
   }

   public void config(float var1, float var2, float var3, float var4, float var5, float var6) {
      boolean var7 = false;
      this.mDone = false;
      this.mStartPosition = var1;
      if (var1 > var2) {
         var7 = true;
      }

      this.mBackwards = var7;
      if (var7) {
         this.setup(-var3, var1 - var2, var5, var6, var4);
      } else {
         this.setup(var3, var2 - var1, var5, var6, var4);
      }
   }

   @Override
   public String debug(String var1, float var2) {
      StringBuilder var5 = new StringBuilder();
      var5.append(var1);
      var5.append(" ===== ");
      var5.append(this.mType);
      var5.append("\n");
      String var9 = var5.toString();
      StringBuilder var6 = new StringBuilder();
      var6.append(var9);
      var6.append(var1);
      String var10;
      if (this.mBackwards) {
         var10 = "backwards";
      } else {
         var10 = "forward ";
      }

      var6.append(var10);
      var6.append(" time = ");
      var6.append(var2);
      var6.append("  stages ");
      var6.append(this.mNumberOfStages);
      var6.append("\n");
      String var20 = var6.toString();
      var5 = new StringBuilder();
      var5.append(var20);
      var5.append(var1);
      var5.append(" dur ");
      var5.append(this.mStage1Duration);
      var5.append(" vel ");
      var5.append(this.mStage1Velocity);
      var5.append(" pos ");
      var5.append(this.mStage1EndPosition);
      var5.append("\n");
      String var21 = var5.toString();
      String var12 = var21;
      if (this.mNumberOfStages > 1) {
         var5 = new StringBuilder();
         var5.append(var21);
         var5.append(var1);
         var5.append(" dur ");
         var5.append(this.mStage2Duration);
         var5.append(" vel ");
         var5.append(this.mStage2Velocity);
         var5.append(" pos ");
         var5.append(this.mStage2EndPosition);
         var5.append("\n");
         var12 = var5.toString();
      }

      String var22 = var12;
      if (this.mNumberOfStages > 2) {
         var6 = new StringBuilder();
         var6.append(var12);
         var6.append(var1);
         var6.append(" dur ");
         var6.append(this.mStage3Duration);
         var6.append(" vel ");
         var6.append(this.mStage3Velocity);
         var6.append(" pos ");
         var6.append(this.mStage3EndPosition);
         var6.append("\n");
         var22 = var6.toString();
      }

      float var3 = this.mStage1Duration;
      if (var2 <= var3) {
         var5 = new StringBuilder();
         var5.append(var22);
         var5.append(var1);
         var5.append("stage 0\n");
         return var5.toString();
      } else {
         int var4 = this.mNumberOfStages;
         if (var4 == 1) {
            var5 = new StringBuilder();
            var5.append(var22);
            var5.append(var1);
            var5.append("end stage 0\n");
            return var5.toString();
         } else {
            var2 -= var3;
            var3 = this.mStage2Duration;
            if (var2 < var3) {
               var5 = new StringBuilder();
               var5.append(var22);
               var5.append(var1);
               var5.append(" stage 1\n");
               return var5.toString();
            } else if (var4 == 2) {
               var5 = new StringBuilder();
               var5.append(var22);
               var5.append(var1);
               var5.append("end stage 1\n");
               return var5.toString();
            } else if (var2 - var3 < this.mStage3Duration) {
               var5 = new StringBuilder();
               var5.append(var22);
               var5.append(var1);
               var5.append(" stage 2\n");
               return var5.toString();
            } else {
               var5 = new StringBuilder();
               var5.append(var22);
               var5.append(var1);
               var5.append(" end stage 2\n");
               return var5.toString();
            }
         }
      }
   }

   @Override
   public float getInterpolation(float var1) {
      float var2 = this.calcY(var1);
      this.mLastPosition = var1;
      if (this.mBackwards) {
         var1 = this.mStartPosition - var2;
      } else {
         var1 = this.mStartPosition + var2;
      }

      return var1;
   }

   @Override
   public float getVelocity() {
      float var1;
      if (this.mBackwards) {
         var1 = -this.getVelocity(this.mLastPosition);
      } else {
         var1 = this.getVelocity(this.mLastPosition);
      }

      return var1;
   }

   @Override
   public float getVelocity(float var1) {
      float var3 = this.mStage1Duration;
      if (var1 <= var3) {
         float var8 = this.mStage1Velocity;
         return var8 + (this.mStage2Velocity - var8) * var1 / var3;
      } else {
         int var4 = this.mNumberOfStages;
         if (var4 == 1) {
            return 0.0F;
         } else {
            var3 = var1 - var3;
            var1 = this.mStage2Duration;
            if (var3 < var1) {
               float var7 = this.mStage2Velocity;
               return var7 + (this.mStage3Velocity - var7) * var3 / var1;
            } else if (var4 == 2) {
               return this.mStage2EndPosition;
            } else {
               var3 -= var1;
               float var2 = this.mStage3Duration;
               if (var3 < var2) {
                  var1 = this.mStage3Velocity;
                  return var1 - var3 * var1 / var2;
               } else {
                  return this.mStage3EndPosition;
               }
            }
         }
      }
   }

   @Override
   public boolean isStopped() {
      boolean var1;
      if (this.getVelocity() < 1.0E-5F && Math.abs(this.mStage3EndPosition - this.mLastPosition) < 1.0E-5F) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }
}
