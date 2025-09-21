package androidx.constraintlayout.helper.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.constraintlayout.widget.R;
import androidx.constraintlayout.widget.VirtualLayout;
import java.util.Arrays;

public class CircularFlow extends VirtualLayout {
   private static float DEFAULT_ANGLE;
   private static int DEFAULT_RADIUS;
   private static final String TAG = "CircularFlow";
   private float[] mAngles;
   ConstraintLayout mContainer;
   private int mCountAngle;
   private int mCountRadius;
   private int[] mRadius;
   private String mReferenceAngles;
   private Float mReferenceDefaultAngle;
   private Integer mReferenceDefaultRadius;
   private String mReferenceRadius;
   int mViewCenter;

   public CircularFlow(Context var1) {
      super(var1);
   }

   public CircularFlow(Context var1, AttributeSet var2) {
      super(var1, var2);
   }

   public CircularFlow(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3);
   }

   private void addAngle(String var1) {
      if (var1 != null && var1.length() != 0) {
         if (this.myContext == null) {
            return;
         }

         float[] var2 = this.mAngles;
         if (var2 == null) {
            return;
         }

         if (this.mCountAngle + 1 > var2.length) {
            this.mAngles = Arrays.copyOf(var2, var2.length + 1);
         }

         this.mAngles[this.mCountAngle] = (float)Integer.parseInt(var1);
         this.mCountAngle++;
      }
   }

   private void addRadius(String var1) {
      if (var1 != null && var1.length() != 0) {
         if (this.myContext == null) {
            return;
         }

         int[] var2 = this.mRadius;
         if (var2 == null) {
            return;
         }

         if (this.mCountRadius + 1 > var2.length) {
            this.mRadius = Arrays.copyOf(var2, var2.length + 1);
         }

         this.mRadius[this.mCountRadius] = (int)((float)Integer.parseInt(var1) * this.myContext.getResources().getDisplayMetrics().density);
         this.mCountRadius++;
      }
   }

   private void anchorReferences() {
      this.mContainer = (ConstraintLayout)this.getParent();

      for (int var2 = 0; var2 < this.mCount; var2++) {
         View var4 = this.mContainer.getViewById(this.mIds[var2]);
         if (var4 != null) {
            int var3 = DEFAULT_RADIUS;
            float var1 = DEFAULT_ANGLE;
            int[] var5 = this.mRadius;
            if (var5 != null && var2 < var5.length) {
               var3 = var5[var2];
            } else {
               Integer var6 = this.mReferenceDefaultRadius;
               if (var6 != null && var6 != -1) {
                  this.mCountRadius++;
                  if (this.mRadius == null) {
                     this.mRadius = new int[1];
                  }

                  var5 = this.getRadius();
                  this.mRadius = var5;
                  var5[this.mCountRadius - 1] = var3;
               } else {
                  StringBuilder var7 = new StringBuilder();
                  var7.append("Added radius to view with id: ");
                  var7.append(this.mMap.get(var4.getId()));
                  Log.e("CircularFlow", var7.toString());
               }
            }

            float[] var9 = this.mAngles;
            if (var9 != null && var2 < var9.length) {
               var1 = var9[var2];
            } else {
               Float var10 = this.mReferenceDefaultAngle;
               if (var10 != null && var10 != -1.0F) {
                  this.mCountAngle++;
                  if (this.mAngles == null) {
                     this.mAngles = new float[1];
                  }

                  float[] var12 = this.getAngles();
                  this.mAngles = var12;
                  var12[this.mCountAngle - 1] = var1;
               } else {
                  StringBuilder var11 = new StringBuilder();
                  var11.append("Added angle to view with id: ");
                  var11.append(this.mMap.get(var4.getId()));
                  Log.e("CircularFlow", var11.toString());
               }
            }

            ConstraintLayout.LayoutParams var13 = (ConstraintLayout.LayoutParams)var4.getLayoutParams();
            var13.circleAngle = var1;
            var13.circleConstraint = this.mViewCenter;
            var13.circleRadius = var3;
            var4.setLayoutParams(var13);
         }
      }

      this.applyLayoutFeatures();
   }

   private float[] removeAngle(float[] var1, int var2) {
      float[] var3 = var1;
      if (var1 != null) {
         var3 = var1;
         if (var2 >= 0) {
            if (var2 >= this.mCountAngle) {
               var3 = var1;
            } else {
               var3 = removeElementFromArray(var1, var2);
            }
         }
      }

      return var3;
   }

   public static float[] removeElementFromArray(float[] var0, int var1) {
      float[] var4 = new float[var0.length - 1];
      int var2 = 0;

      for (int var3 = 0; var2 < var0.length; var2++) {
         if (var2 != var1) {
            var4[var3] = var0[var2];
            var3++;
         }
      }

      return var4;
   }

   public static int[] removeElementFromArray(int[] var0, int var1) {
      int[] var4 = new int[var0.length - 1];
      int var2 = 0;

      for (int var3 = 0; var2 < var0.length; var2++) {
         if (var2 != var1) {
            var4[var3] = var0[var2];
            var3++;
         }
      }

      return var4;
   }

   private int[] removeRadius(int[] var1, int var2) {
      int[] var3 = var1;
      if (var1 != null) {
         var3 = var1;
         if (var2 >= 0) {
            if (var2 >= this.mCountRadius) {
               var3 = var1;
            } else {
               var3 = removeElementFromArray(var1, var2);
            }
         }
      }

      return var3;
   }

   private void setAngles(String var1) {
      if (var1 != null) {
         int var2 = 0;
         this.mCountAngle = 0;

         while (true) {
            int var3 = var1.indexOf(44, var2);
            if (var3 == -1) {
               this.addAngle(var1.substring(var2).trim());
               return;
            }

            this.addAngle(var1.substring(var2, var3).trim());
            var2 = var3 + 1;
         }
      }
   }

   private void setRadius(String var1) {
      if (var1 != null) {
         int var2 = 0;
         this.mCountRadius = 0;

         while (true) {
            int var3 = var1.indexOf(44, var2);
            if (var3 == -1) {
               this.addRadius(var1.substring(var2).trim());
               return;
            }

            this.addRadius(var1.substring(var2, var3).trim());
            var2 = var3 + 1;
         }
      }
   }

   public void addViewToCircularFlow(View var1, int var2, float var3) {
      if (!this.containsId(var1.getId())) {
         this.addView(var1);
         this.mCountAngle++;
         float[] var4 = this.getAngles();
         this.mAngles = var4;
         var4[this.mCountAngle - 1] = var3;
         this.mCountRadius++;
         int[] var5 = this.getRadius();
         this.mRadius = var5;
         var5[this.mCountRadius - 1] = (int)((float)var2 * this.myContext.getResources().getDisplayMetrics().density);
         this.anchorReferences();
      }
   }

   public float[] getAngles() {
      return Arrays.copyOf(this.mAngles, this.mCountAngle);
   }

   public int[] getRadius() {
      return Arrays.copyOf(this.mRadius, this.mCountRadius);
   }

   @Override
   protected void init(AttributeSet var1) {
      super.init(var1);
      if (var1 != null) {
         TypedArray var6 = this.getContext().obtainStyledAttributes(var1, R.styleable.ConstraintLayout_Layout);
         int var3 = var6.getIndexCount();

         for (int var2 = 0; var2 < var3; var2++) {
            int var4 = var6.getIndex(var2);
            if (var4 == R.styleable.ConstraintLayout_Layout_circularflow_viewCenter) {
               this.mViewCenter = var6.getResourceId(var4, 0);
            } else if (var4 == R.styleable.ConstraintLayout_Layout_circularflow_angles) {
               String var5 = var6.getString(var4);
               this.mReferenceAngles = var5;
               this.setAngles(var5);
            } else if (var4 == R.styleable.ConstraintLayout_Layout_circularflow_radiusInDP) {
               String var7 = var6.getString(var4);
               this.mReferenceRadius = var7;
               this.setRadius(var7);
            } else if (var4 == R.styleable.ConstraintLayout_Layout_circularflow_defaultAngle) {
               Float var8 = var6.getFloat(var4, DEFAULT_ANGLE);
               this.mReferenceDefaultAngle = var8;
               this.setDefaultAngle(var8);
            } else if (var4 == R.styleable.ConstraintLayout_Layout_circularflow_defaultRadius) {
               Integer var9 = var6.getDimensionPixelSize(var4, DEFAULT_RADIUS);
               this.mReferenceDefaultRadius = var9;
               this.setDefaultRadius(var9);
            }
         }

         var6.recycle();
      }
   }

   public boolean isUpdatable(View var1) {
      boolean var3 = this.containsId(var1.getId());
      boolean var2 = false;
      if (!var3) {
         return false;
      } else {
         if (this.indexFromId(var1.getId()) != -1) {
            var2 = true;
         }

         return var2;
      }
   }

   @Override
   public void onAttachedToWindow() {
      super.onAttachedToWindow();
      String var1 = this.mReferenceAngles;
      if (var1 != null) {
         this.mAngles = new float[1];
         this.setAngles(var1);
      }

      var1 = this.mReferenceRadius;
      if (var1 != null) {
         this.mRadius = new int[1];
         this.setRadius(var1);
      }

      Float var3 = this.mReferenceDefaultAngle;
      if (var3 != null) {
         this.setDefaultAngle(var3);
      }

      Integer var4 = this.mReferenceDefaultRadius;
      if (var4 != null) {
         this.setDefaultRadius(var4);
      }

      this.anchorReferences();
   }

   @Override
   public int removeView(View var1) {
      int var2 = super.removeView(var1);
      if (var2 == -1) {
         return var2;
      } else {
         ConstraintSet var3 = new ConstraintSet();
         var3.clone(this.mContainer);
         var3.clear(var1.getId(), 8);
         var3.applyTo(this.mContainer);
         float[] var4 = this.mAngles;
         if (var2 < var4.length) {
            this.mAngles = this.removeAngle(var4, var2);
            this.mCountAngle--;
         }

         int[] var5 = this.mRadius;
         if (var2 < var5.length) {
            this.mRadius = this.removeRadius(var5, var2);
            this.mCountRadius--;
         }

         this.anchorReferences();
         return var2;
      }
   }

   public void setDefaultAngle(float var1) {
      DEFAULT_ANGLE = var1;
   }

   public void setDefaultRadius(int var1) {
      DEFAULT_RADIUS = var1;
   }

   public void updateAngle(View var1, float var2) {
      if (!this.isUpdatable(var1)) {
         StringBuilder var4 = new StringBuilder();
         var4.append("It was not possible to update angle to view with id: ");
         var4.append(var1.getId());
         Log.e("CircularFlow", var4.toString());
      } else {
         int var3 = this.indexFromId(var1.getId());
         if (var3 <= this.mAngles.length) {
            float[] var5 = this.getAngles();
            this.mAngles = var5;
            var5[var3] = var2;
            this.anchorReferences();
         }
      }
   }

   public void updateRadius(View var1, int var2) {
      if (!this.isUpdatable(var1)) {
         StringBuilder var4 = new StringBuilder();
         var4.append("It was not possible to update radius to view with id: ");
         var4.append(var1.getId());
         Log.e("CircularFlow", var4.toString());
      } else {
         int var3 = this.indexFromId(var1.getId());
         if (var3 <= this.mRadius.length) {
            int[] var5 = this.getRadius();
            this.mRadius = var5;
            var5[var3] = (int)((float)var2 * this.myContext.getResources().getDisplayMetrics().density);
            this.anchorReferences();
         }
      }
   }

   public void updateReference(View var1, int var2, float var3) {
      if (!this.isUpdatable(var1)) {
         StringBuilder var5 = new StringBuilder();
         var5.append("It was not possible to update radius and angle to view with id: ");
         var5.append(var1.getId());
         Log.e("CircularFlow", var5.toString());
      } else {
         int var4 = this.indexFromId(var1.getId());
         if (this.getAngles().length > var4) {
            float[] var6 = this.getAngles();
            this.mAngles = var6;
            var6[var4] = var3;
         }

         if (this.getRadius().length > var4) {
            int[] var7 = this.getRadius();
            this.mRadius = var7;
            var7[var4] = (int)((float)var2 * this.myContext.getResources().getDisplayMetrics().density);
         }

         this.anchorReferences();
      }
   }
}
