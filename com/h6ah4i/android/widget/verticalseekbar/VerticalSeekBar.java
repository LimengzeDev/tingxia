package com.h6ah4i.android.widget.verticalseekbar;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.os.Build.VERSION;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.ViewParent;
import android.view.ViewGroup.LayoutParams;
import androidx.appcompat.widget.AppCompatSeekBar;
import androidx.core.view.ViewCompat;
import java.lang.reflect.Method;

public class VerticalSeekBar extends AppCompatSeekBar {
   public static final int ROTATION_ANGLE_CW_270 = 270;
   public static final int ROTATION_ANGLE_CW_90 = 90;
   private boolean mIsDragging;
   private Method mMethodSetProgress;
   private int mRotationAngle = 90;
   private Drawable mThumb_;

   public VerticalSeekBar(Context var1) {
      super(var1);
      this.initialize(var1, null, 0, 0);
   }

   public VerticalSeekBar(Context var1, AttributeSet var2) {
      super(var1, var2);
      this.initialize(var1, var2, 0, 0);
   }

   public VerticalSeekBar(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3);
      this.initialize(var1, var2, var3, 0);
   }

   private void attemptClaimDrag(boolean var1) {
      ViewParent var2 = this.getParent();
      if (var2 != null) {
         var2.requestDisallowInterceptTouchEvent(var1);
      }
   }

   private VerticalSeekBarWrapper getWrapper() {
      ViewParent var1 = this.getParent();
      return var1 instanceof VerticalSeekBarWrapper ? (VerticalSeekBarWrapper)var1 : null;
   }

   private void initialize(Context var1, AttributeSet var2, int var3, int var4) {
      ViewCompat.setLayoutDirection(this, 0);
      if (var2 != null) {
         TypedArray var5 = var1.obtainStyledAttributes(var2, R.styleable.VerticalSeekBar, var3, var4);
         var3 = var5.getInteger(R.styleable.VerticalSeekBar_seekBarRotation, 0);
         if (isValidRotationAngle(var3)) {
            this.mRotationAngle = var3;
         }

         var5.recycle();
      }
   }

   private static boolean isValidRotationAngle(int var0) {
      boolean var1;
      if (var0 != 90 && var0 != 270) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   private void onStartTrackingTouch() {
      this.mIsDragging = true;
   }

   private void onStopTrackingTouch() {
      this.mIsDragging = false;
   }

   private boolean onTouchEventTraditionalRotation(MotionEvent var1) {
      if (!this.isEnabled()) {
         return false;
      } else {
         int var2 = var1.getAction();
         if (var2 != 0) {
            if (var2 != 1) {
               if (var2 != 2) {
                  if (var2 == 3) {
                     if (this.mIsDragging) {
                        this.onStopTrackingTouch();
                        this.setPressed(false);
                     }

                     this.invalidate();
                  }
               } else if (this.mIsDragging) {
                  this.trackTouchEvent(var1);
               }
            } else {
               if (this.mIsDragging) {
                  this.trackTouchEvent(var1);
                  this.onStopTrackingTouch();
                  this.setPressed(false);
               } else {
                  this.onStartTrackingTouch();
                  this.trackTouchEvent(var1);
                  this.onStopTrackingTouch();
                  this.attemptClaimDrag(false);
               }

               this.invalidate();
            }
         } else {
            this.setPressed(true);
            this.onStartTrackingTouch();
            this.trackTouchEvent(var1);
            this.attemptClaimDrag(true);
            this.invalidate();
         }

         return true;
      }
   }

   private boolean onTouchEventUseViewRotation(MotionEvent var1) {
      int var2 = var1.getAction();
      if (var2 != 0) {
         if (var2 == 1) {
            this.attemptClaimDrag(false);
         }
      } else {
         this.attemptClaimDrag(true);
      }

      return super.onTouchEvent(var1);
   }

   private void refreshThumb() {
      this.onSizeChanged(super.getWidth(), super.getHeight(), 0, 0);
   }

   private void setProgress(int param1, boolean param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 0
      // 01: monitorenter
      // 02: aload 0
      // 03: getfield com/h6ah4i/android/widget/verticalseekbar/VerticalSeekBar.mMethodSetProgress Ljava/lang/reflect/Method;
      // 06: astore 3
      // 07: aload 3
      // 08: ifnonnull 2f
      // 0b: aload 0
      // 0c: invokevirtual java/lang/Object.getClass ()Ljava/lang/Class;
      // 0f: ldc "setProgress"
      // 11: bipush 2
      // 12: anewarray 151
      // 15: dup
      // 16: bipush 0
      // 17: getstatic java/lang/Integer.TYPE Ljava/lang/Class;
      // 1a: aastore
      // 1b: dup
      // 1c: bipush 1
      // 1d: getstatic java/lang/Boolean.TYPE Ljava/lang/Class;
      // 20: aastore
      // 21: invokevirtual java/lang/Class.getMethod (Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;
      // 24: astore 3
      // 25: aload 3
      // 26: bipush 1
      // 27: invokevirtual java/lang/reflect/Method.setAccessible (Z)V
      // 2a: aload 0
      // 2b: aload 3
      // 2c: putfield com/h6ah4i/android/widget/verticalseekbar/VerticalSeekBar.mMethodSetProgress Ljava/lang/reflect/Method;
      // 2f: aload 0
      // 30: getfield com/h6ah4i/android/widget/verticalseekbar/VerticalSeekBar.mMethodSetProgress Ljava/lang/reflect/Method;
      // 33: astore 3
      // 34: aload 3
      // 35: ifnull 53
      // 38: aload 3
      // 39: aload 0
      // 3a: bipush 2
      // 3b: anewarray 144
      // 3e: dup
      // 3f: bipush 0
      // 40: iload 1
      // 41: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 44: aastore
      // 45: dup
      // 46: bipush 1
      // 47: iload 2
      // 48: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 4b: aastore
      // 4c: invokevirtual java/lang/reflect/Method.invoke (Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
      // 4f: pop
      // 50: goto 58
      // 53: aload 0
      // 54: iload 1
      // 55: invokespecial androidx/appcompat/widget/AppCompatSeekBar.setProgress (I)V
      // 58: aload 0
      // 59: invokespecial com/h6ah4i/android/widget/verticalseekbar/VerticalSeekBar.refreshThumb ()V
      // 5c: aload 0
      // 5d: monitorexit
      // 5e: return
      // 5f: astore 3
      // 60: aload 0
      // 61: monitorexit
      // 62: aload 3
      // 63: athrow
      // 64: astore 3
      // 65: goto 2f
      // 68: astore 3
      // 69: goto 58
   }

   private void trackTouchEvent(MotionEvent var1) {
      int var6 = super.getPaddingLeft();
      int var7 = super.getPaddingRight();
      int var5 = this.getHeight() - var6;
      var7 = var5 - var7;
      int var9 = (int)var1.getY();
      int var8 = this.mRotationAngle;
      float var4 = 0.0F;
      float var2;
      if (var8 != 90) {
         if (var8 != 270) {
            var2 = 0.0F;
         } else {
            var2 = (float)(var5 - var9);
         }
      } else {
         var2 = (float)(var9 - var6);
      }

      float var3 = var4;
      if (!(var2 < 0.0F)) {
         if (var7 == 0) {
            var3 = var4;
         } else {
            var3 = (float)var7;
            if (var2 > var3) {
               var3 = 1.0F;
            } else {
               var3 = var2 / var3;
            }
         }
      }

      this.setProgress((int)(var3 * (float)this.getMax()), true);
   }

   public int getRotationAngle() {
      return this.mRotationAngle;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   protected void onDraw(Canvas var1) {
      synchronized (this){} // $VF: monitorenter 

      label128: {
         Throwable var10000;
         label127: {
            label126: {
               int var2;
               try {
                  if (this.useViewRotation()) {
                     break label126;
                  }

                  var2 = this.mRotationAngle;
               } catch (Throwable var22) {
                  var10000 = var22;
                  boolean var10001 = false;
                  break label127;
               }

               if (var2 != 90) {
                  if (var2 == 270) {
                     try {
                        var1.rotate(-90.0F);
                        var1.translate((float)(-super.getHeight()), 0.0F);
                     } catch (Throwable var21) {
                        var10000 = var21;
                        boolean var24 = false;
                        break label127;
                     }
                  }
               } else {
                  try {
                     var1.rotate(90.0F);
                     var1.translate(0.0F, (float)(-super.getWidth()));
                  } catch (Throwable var20) {
                     var10000 = var20;
                     boolean var25 = false;
                     break label127;
                  }
               }
            }

            label115:
            try {
               super.onDraw(var1);
               break label128;
            } catch (Throwable var19) {
               var10000 = var19;
               boolean var26 = false;
               break label115;
            }
         }

         Throwable var23 = var10000;
         // $VF: monitorexit
         throw var23;
      }

      // $VF: monitorexit
   }

   public boolean onKeyDown(int var1, KeyEvent var2) {
      if (this.isEnabled()) {
         byte var3;
         boolean var4;
         label31: {
            label30: {
               var3 = -1;
               var4 = false;
               switch (var1) {
                  case 19:
                     if (this.mRotationAngle != 270) {
                        break label30;
                     }
                     break;
                  case 20:
                     if (this.mRotationAngle != 90) {
                        break label30;
                     }
                     break;
                  case 21:
                  case 22:
                     var3 = 0;
                     break label30;
                  default:
                     var3 = 0;
                     break label31;
               }

               var3 = 1;
            }

            var4 = true;
         }

         if (var4) {
            var1 = this.getKeyProgressIncrement();
            var3 = this.getProgress() + var3 * var1;
            if (var3 >= 0 && var3 <= this.getMax()) {
               this.setProgress(var3 - var1, true);
            }

            return true;
         }
      }

      return super.onKeyDown(var1, var2);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   protected void onMeasure(int var1, int var2) {
      synchronized (this){} // $VF: monitorenter 

      label137: {
         Throwable var10000;
         label141: {
            try {
               if (this.useViewRotation()) {
                  super.onMeasure(var1, var2);
                  break label137;
               }
            } catch (Throwable var23) {
               var10000 = var23;
               boolean var10001 = false;
               break label141;
            }

            label132: {
               LayoutParams var3;
               try {
                  super.onMeasure(var2, var1);
                  var3 = this.getLayoutParams();
                  if (!this.isInEditMode()) {
                     break label132;
                  }
               } catch (Throwable var22) {
                  var10000 = var22;
                  boolean var25 = false;
                  break label141;
               }

               if (var3 != null) {
                  try {
                     if (var3.height >= 0) {
                        this.setMeasuredDimension(super.getMeasuredHeight(), var3.height);
                        break label137;
                     }
                  } catch (Throwable var21) {
                     var10000 = var21;
                     boolean var26 = false;
                     break label141;
                  }
               }
            }

            label125:
            try {
               this.setMeasuredDimension(super.getMeasuredHeight(), super.getMeasuredWidth());
               break label137;
            } catch (Throwable var20) {
               var10000 = var20;
               boolean var27 = false;
               break label125;
            }
         }

         Throwable var24 = var10000;
         // $VF: monitorexit
         throw var24;
      }

      // $VF: monitorexit
   }

   protected void onSizeChanged(int var1, int var2, int var3, int var4) {
      if (this.useViewRotation()) {
         super.onSizeChanged(var1, var2, var3, var4);
      } else {
         super.onSizeChanged(var2, var1, var4, var3);
      }
   }

   public boolean onTouchEvent(MotionEvent var1) {
      return this.useViewRotation() ? this.onTouchEventUseViewRotation(var1) : this.onTouchEventTraditionalRotation(var1);
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void setProgress(int var1) {
      synchronized (this){} // $VF: monitorenter 

      try {
         super.setProgress(var1);
         if (!this.useViewRotation()) {
            this.refreshThumb();
         }
      } finally {
         // $VF: monitorexit
      }
   }

   public void setRotationAngle(int var1) {
      if (isValidRotationAngle(var1)) {
         if (this.mRotationAngle != var1) {
            this.mRotationAngle = var1;
            if (this.useViewRotation()) {
               VerticalSeekBarWrapper var3 = this.getWrapper();
               if (var3 != null) {
                  var3.applyViewRotation();
               }
            } else {
               this.requestLayout();
            }
         }
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append("Invalid angle specified :");
         var2.append(var1);
         throw new IllegalArgumentException(var2.toString());
      }
   }

   public void setThumb(Drawable var1) {
      this.mThumb_ = var1;
      super.setThumb(var1);
   }

   boolean useViewRotation() {
      int var1 = VERSION.SDK_INT;
      boolean var2 = true;
      boolean var4;
      if (var1 >= 11) {
         var4 = true;
      } else {
         var4 = false;
      }

      boolean var3 = this.isInEditMode();
      if (!var4 || var3) {
         var2 = false;
      }

      return var2;
   }
}
