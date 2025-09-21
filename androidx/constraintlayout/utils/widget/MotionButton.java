package androidx.constraintlayout.utils.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Outline;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Path.Direction;
import android.os.Build.VERSION;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewOutlineProvider;
import androidx.appcompat.widget.AppCompatButton;
import androidx.constraintlayout.widget.R;

public class MotionButton extends AppCompatButton {
   private Path mPath;
   RectF mRect;
   private float mRound;
   private float mRoundPercent = 0.0F;
   ViewOutlineProvider mViewOutlineProvider;

   public MotionButton(Context var1) {
      super(var1);
      this.mRound = Float.NaN;
      this.init(var1, null);
   }

   public MotionButton(Context var1, AttributeSet var2) {
      super(var1, var2);
      this.mRound = Float.NaN;
      this.init(var1, var2);
   }

   public MotionButton(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3);
      this.mRound = Float.NaN;
      this.init(var1, var2);
   }

   private void init(Context var1, AttributeSet var2) {
      int var3 = 0;
      this.setPadding(0, 0, 0, 0);
      if (var2 != null) {
         TypedArray var6 = this.getContext().obtainStyledAttributes(var2, R.styleable.ImageFilterView);

         for (int var4 = var6.getIndexCount(); var3 < var4; var3++) {
            int var5 = var6.getIndex(var3);
            if (var5 == R.styleable.ImageFilterView_round) {
               if (VERSION.SDK_INT >= 21) {
                  this.setRound(var6.getDimension(var5, 0.0F));
               }
            } else if (var5 == R.styleable.ImageFilterView_roundPercent && VERSION.SDK_INT >= 21) {
               this.setRoundPercent(var6.getFloat(var5, 0.0F));
            }
         }

         var6.recycle();
      }
   }

   public void draw(Canvas var1) {
      boolean var2;
      if (VERSION.SDK_INT < 21 && this.mRound != 0.0F && this.mPath != null) {
         var2 = true;
         var1.save();
         var1.clipPath(this.mPath);
      } else {
         var2 = false;
      }

      super.draw(var1);
      if (var2) {
         var1.restore();
      }
   }

   public float getRound() {
      return this.mRound;
   }

   public float getRoundPercent() {
      return this.mRoundPercent;
   }

   public void setRound(float var1) {
      if (Float.isNaN(var1)) {
         this.mRound = var1;
         var1 = this.mRoundPercent;
         this.mRoundPercent = -1.0F;
         this.setRoundPercent(var1);
      } else {
         boolean var2;
         if (this.mRound != var1) {
            var2 = true;
         } else {
            var2 = false;
         }

         this.mRound = var1;
         if (var1 != 0.0F) {
            if (this.mPath == null) {
               this.mPath = new Path();
            }

            if (this.mRect == null) {
               this.mRect = new RectF();
            }

            if (VERSION.SDK_INT >= 21) {
               if (this.mViewOutlineProvider == null) {
                  ViewOutlineProvider var5 = new ViewOutlineProvider(this) {
                     final MotionButton this$0;

                     {
                        this.this$0 = var1;
                     }

                     public void getOutline(View var1, Outline var2) {
                        var2.setRoundRect(0, 0, this.this$0.getWidth(), this.this$0.getHeight(), this.this$0.mRound);
                     }
                  };
                  this.mViewOutlineProvider = var5;
                  this.setOutlineProvider(var5);
               }

               this.setClipToOutline(true);
            }

            int var4 = this.getWidth();
            int var3 = this.getHeight();
            this.mRect.set(0.0F, 0.0F, (float)var4, (float)var3);
            this.mPath.reset();
            Path var9 = this.mPath;
            RectF var6 = this.mRect;
            var1 = this.mRound;
            var9.addRoundRect(var6, var1, var1, Direction.CW);
         } else if (VERSION.SDK_INT >= 21) {
            this.setClipToOutline(false);
         }

         if (var2 && VERSION.SDK_INT >= 21) {
            this.invalidateOutline();
         }
      }
   }

   public void setRoundPercent(float var1) {
      boolean var2;
      if (this.mRoundPercent != var1) {
         var2 = true;
      } else {
         var2 = false;
      }

      this.mRoundPercent = var1;
      if (var1 != 0.0F) {
         if (this.mPath == null) {
            this.mPath = new Path();
         }

         if (this.mRect == null) {
            this.mRect = new RectF();
         }

         if (VERSION.SDK_INT >= 21) {
            if (this.mViewOutlineProvider == null) {
               ViewOutlineProvider var5 = new ViewOutlineProvider(this) {
                  final MotionButton this$0;

                  {
                     this.this$0 = var1;
                  }

                  public void getOutline(View var1, Outline var2) {
                     int var3 = this.this$0.getWidth();
                     int var4 = this.this$0.getHeight();
                     var2.setRoundRect(0, 0, var3, var4, (float)Math.min(var3, var4) * this.this$0.mRoundPercent / 2.0F);
                  }
               };
               this.mViewOutlineProvider = var5;
               this.setOutlineProvider(var5);
            }

            this.setClipToOutline(true);
         }

         int var4 = this.getWidth();
         int var3 = this.getHeight();
         var1 = (float)Math.min(var4, var3) * this.mRoundPercent / 2.0F;
         this.mRect.set(0.0F, 0.0F, (float)var4, (float)var3);
         this.mPath.reset();
         this.mPath.addRoundRect(this.mRect, var1, var1, Direction.CW);
      } else if (VERSION.SDK_INT >= 21) {
         this.setClipToOutline(false);
      }

      if (var2 && VERSION.SDK_INT >= 21) {
         this.invalidateOutline();
      }
   }
}
