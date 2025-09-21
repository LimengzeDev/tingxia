package androidx.constraintlayout.helper.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import androidx.constraintlayout.motion.widget.Debug;
import androidx.constraintlayout.motion.widget.KeyAttributes;
import androidx.constraintlayout.motion.widget.KeyPosition;
import androidx.constraintlayout.motion.widget.MotionController;
import androidx.constraintlayout.motion.widget.MotionHelper;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.R;
import java.util.HashMap;

public class MotionEffect extends MotionHelper {
   public static final int AUTO = -1;
   public static final int EAST = 2;
   public static final int NORTH = 0;
   public static final int SOUTH = 1;
   public static final String TAG = "FadeMove";
   private static final int UNSET = -1;
   public static final int WEST = 3;
   private int fadeMove;
   private float motionEffectAlpha = 0.1F;
   private int motionEffectEnd;
   private int motionEffectStart = 49;
   private boolean motionEffectStrictMove;
   private int motionEffectTranslationX;
   private int motionEffectTranslationY;
   private int viewTransitionId;

   public MotionEffect(Context var1) {
      super(var1);
      this.motionEffectEnd = 50;
      this.motionEffectTranslationX = 0;
      this.motionEffectTranslationY = 0;
      this.motionEffectStrictMove = true;
      this.viewTransitionId = -1;
      this.fadeMove = -1;
   }

   public MotionEffect(Context var1, AttributeSet var2) {
      super(var1, var2);
      this.motionEffectEnd = 50;
      this.motionEffectTranslationX = 0;
      this.motionEffectTranslationY = 0;
      this.motionEffectStrictMove = true;
      this.viewTransitionId = -1;
      this.fadeMove = -1;
      this.init(var1, var2);
   }

   public MotionEffect(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3);
      this.motionEffectEnd = 50;
      this.motionEffectTranslationX = 0;
      this.motionEffectTranslationY = 0;
      this.motionEffectStrictMove = true;
      this.viewTransitionId = -1;
      this.fadeMove = -1;
      this.init(var1, var2);
   }

   private void init(Context var1, AttributeSet var2) {
      if (var2 != null) {
         TypedArray var6 = var1.obtainStyledAttributes(var2, R.styleable.MotionEffect);
         int var4 = var6.getIndexCount();

         for (int var3 = 0; var3 < var4; var3++) {
            int var5 = var6.getIndex(var3);
            if (var5 == R.styleable.MotionEffect_motionEffect_start) {
               var5 = var6.getInt(var5, this.motionEffectStart);
               this.motionEffectStart = var5;
               this.motionEffectStart = Math.max(Math.min(var5, 99), 0);
            } else if (var5 == R.styleable.MotionEffect_motionEffect_end) {
               var5 = var6.getInt(var5, this.motionEffectEnd);
               this.motionEffectEnd = var5;
               this.motionEffectEnd = Math.max(Math.min(var5, 99), 0);
            } else if (var5 == R.styleable.MotionEffect_motionEffect_translationX) {
               this.motionEffectTranslationX = var6.getDimensionPixelOffset(var5, this.motionEffectTranslationX);
            } else if (var5 == R.styleable.MotionEffect_motionEffect_translationY) {
               this.motionEffectTranslationY = var6.getDimensionPixelOffset(var5, this.motionEffectTranslationY);
            } else if (var5 == R.styleable.MotionEffect_motionEffect_alpha) {
               this.motionEffectAlpha = var6.getFloat(var5, this.motionEffectAlpha);
            } else if (var5 == R.styleable.MotionEffect_motionEffect_move) {
               this.fadeMove = var6.getInt(var5, this.fadeMove);
            } else if (var5 == R.styleable.MotionEffect_motionEffect_strict) {
               this.motionEffectStrictMove = var6.getBoolean(var5, this.motionEffectStrictMove);
            } else if (var5 == R.styleable.MotionEffect_motionEffect_viewTransition) {
               this.viewTransitionId = var6.getResourceId(var5, this.viewTransitionId);
            }
         }

         var4 = this.motionEffectStart;
         int var7 = this.motionEffectEnd;
         if (var4 == var7) {
            if (var4 > 0) {
               this.motionEffectStart = var4 - 1;
            } else {
               this.motionEffectEnd = var7 + 1;
            }
         }

         var6.recycle();
      }
   }

   @Override
   public boolean isDecorator() {
      return true;
   }

   @Override
   public void onPreSetup(MotionLayout var1, HashMap<View, MotionController> var2) {
      View[] var13 = this.getViews((ConstraintLayout)this.getParent());
      if (var13 == null) {
         StringBuilder var20 = new StringBuilder();
         var20.append(Debug.getLoc());
         var20.append(" views = null");
         Log.v("FadeMove", var20.toString());
      } else {
         KeyAttributes var15 = new KeyAttributes();
         KeyAttributes var17 = new KeyAttributes();
         var15.setValue("alpha", this.motionEffectAlpha);
         var17.setValue("alpha", this.motionEffectAlpha);
         var15.setFramePosition(this.motionEffectStart);
         var17.setFramePosition(this.motionEffectEnd);
         KeyPosition var14 = new KeyPosition();
         var14.setFramePosition(this.motionEffectStart);
         var14.setType(0);
         var14.setValue("percentX", 0);
         var14.setValue("percentY", 0);
         KeyPosition var16 = new KeyPosition();
         var16.setFramePosition(this.motionEffectEnd);
         var16.setType(0);
         var16.setValue("percentX", 1);
         var16.setValue("percentY", 1);
         int var5 = this.motionEffectTranslationX;
         KeyAttributes var12 = null;
         KeyAttributes var9;
         KeyAttributes var10;
         if (var5 > 0) {
            var9 = new KeyAttributes();
            var10 = new KeyAttributes();
            var9.setValue("translationX", this.motionEffectTranslationX);
            var9.setFramePosition(this.motionEffectEnd);
            var10.setValue("translationX", 0);
            var10.setFramePosition(this.motionEffectEnd - 1);
         } else {
            var9 = null;
            var10 = null;
         }

         KeyAttributes var11;
         if (this.motionEffectTranslationY > 0) {
            var12 = new KeyAttributes();
            var11 = new KeyAttributes();
            var12.setValue("translationY", this.motionEffectTranslationY);
            var12.setFramePosition(this.motionEffectEnd);
            var11.setValue("translationY", 0);
            var11.setFramePosition(this.motionEffectEnd - 1);
         } else {
            var11 = null;
         }

         var5 = this.fadeMove;
         int var7 = var5;
         if (var5 == -1) {
            int[] var19 = new int[4];

            for (int var24 = 0; var24 < var13.length; var24++) {
               MotionController var18 = (MotionController)var2.get(var13[var24]);
               if (var18 != null) {
                  float var4 = var18.getFinalX() - var18.getStartX();
                  float var3 = var18.getFinalY() - var18.getStartY();
                  if (var3 < 0.0F) {
                     var19[1]++;
                  }

                  if (var3 > 0.0F) {
                     var19[0]++;
                  }

                  if (var4 > 0.0F) {
                     var19[3]++;
                  }

                  if (var4 < 0.0F) {
                     var19[2]++;
                  }
               }
            }

            int var8 = var19[0];
            var5 = 1;
            int var6 = 0;

            while (true) {
               var7 = var6;
               if (var5 >= 4) {
                  break;
               }

               var7 = var8;
               if (var8 < var19[var5]) {
                  var7 = var19[var5];
                  var6 = var5;
               }

               var5++;
               var8 = var7;
            }
         }

         for (int var26 = 0; var26 < var13.length; var26++) {
            MotionController var30 = (MotionController)var2.get(var13[var26]);
            if (var30 != null) {
               float var21 = var30.getFinalX() - var30.getStartX();
               float var22 = var30.getFinalY() - var30.getStartY();
               boolean var27;
               if (var7 == 0
                  ? !(var22 > 0.0F) || this.motionEffectStrictMove && var21 != 0.0F
                  : (
                     var7 == 1
                        ? !(var22 < 0.0F) || this.motionEffectStrictMove && var21 != 0.0F
                        : (
                           var7 == 2
                              ? !(var21 < 0.0F) || this.motionEffectStrictMove && var22 != 0.0F
                              : var7 != 3 || !(var21 > 0.0F) || this.motionEffectStrictMove && var22 != 0.0F
                        )
                  )) {
                  var27 = 1;
               } else {
                  var27 = 0;
               }

               if (var27) {
                  var27 = this.viewTransitionId;
                  if (var27 == -1) {
                     var30.addKey(var15);
                     var30.addKey(var17);
                     var30.addKey(var14);
                     var30.addKey(var16);
                     if (this.motionEffectTranslationX > 0) {
                        var30.addKey(var9);
                        var30.addKey(var10);
                     }

                     if (this.motionEffectTranslationY > 0) {
                        var30.addKey(var12);
                        var30.addKey(var11);
                     }
                  } else {
                     var1.applyViewTransition(var27, var30);
                  }
               }
            }
         }
      }
   }
}
