package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.Bitmap.Config;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.res.TypedArrayUtils;
import androidx.core.view.ViewCompat;
import java.util.Map;

public class ChangeBounds extends Transition {
   private static final Property<View, PointF> BOTTOM_RIGHT_ONLY_PROPERTY = new Property<View, PointF>(PointF.class, "bottomRight") {
      public PointF get(View var1) {
         return null;
      }

      public void set(View var1, PointF var2) {
         ViewUtils.setLeftTopRightBottom(var1, var1.getLeft(), var1.getTop(), Math.round(var2.x), Math.round(var2.y));
      }
   };
   private static final Property<ChangeBounds.ViewBounds, PointF> BOTTOM_RIGHT_PROPERTY = new Property<ChangeBounds.ViewBounds, PointF>(
      PointF.class, "bottomRight"
   ) {
      public PointF get(ChangeBounds.ViewBounds var1) {
         return null;
      }

      public void set(ChangeBounds.ViewBounds var1, PointF var2) {
         var1.setBottomRight(var2);
      }
   };
   private static final Property<Drawable, PointF> DRAWABLE_ORIGIN_PROPERTY = new Property<Drawable, PointF>(PointF.class, "boundsOrigin") {
      private Rect mBounds = new Rect();

      public PointF get(Drawable var1) {
         var1.copyBounds(this.mBounds);
         return new PointF((float)this.mBounds.left, (float)this.mBounds.top);
      }

      public void set(Drawable var1, PointF var2) {
         var1.copyBounds(this.mBounds);
         this.mBounds.offsetTo(Math.round(var2.x), Math.round(var2.y));
         var1.setBounds(this.mBounds);
      }
   };
   private static final Property<View, PointF> POSITION_PROPERTY = new Property<View, PointF>(PointF.class, "position") {
      public PointF get(View var1) {
         return null;
      }

      public void set(View var1, PointF var2) {
         int var3 = Math.round(var2.x);
         int var4 = Math.round(var2.y);
         ViewUtils.setLeftTopRightBottom(var1, var3, var4, var1.getWidth() + var3, var1.getHeight() + var4);
      }
   };
   private static final String PROPNAME_BOUNDS = "android:changeBounds:bounds";
   private static final String PROPNAME_CLIP = "android:changeBounds:clip";
   private static final String PROPNAME_PARENT = "android:changeBounds:parent";
   private static final String PROPNAME_WINDOW_X = "android:changeBounds:windowX";
   private static final String PROPNAME_WINDOW_Y = "android:changeBounds:windowY";
   private static final Property<View, PointF> TOP_LEFT_ONLY_PROPERTY = new Property<View, PointF>(PointF.class, "topLeft") {
      public PointF get(View var1) {
         return null;
      }

      public void set(View var1, PointF var2) {
         ViewUtils.setLeftTopRightBottom(var1, Math.round(var2.x), Math.round(var2.y), var1.getRight(), var1.getBottom());
      }
   };
   private static final Property<ChangeBounds.ViewBounds, PointF> TOP_LEFT_PROPERTY = new Property<ChangeBounds.ViewBounds, PointF>(PointF.class, "topLeft") {
      public PointF get(ChangeBounds.ViewBounds var1) {
         return null;
      }

      public void set(ChangeBounds.ViewBounds var1, PointF var2) {
         var1.setTopLeft(var2);
      }
   };
   private static RectEvaluator sRectEvaluator = new RectEvaluator();
   private static final String[] sTransitionProperties = new String[]{
      "android:changeBounds:bounds", "android:changeBounds:clip", "android:changeBounds:parent", "android:changeBounds:windowX", "android:changeBounds:windowY"
   };
   private boolean mReparent;
   private boolean mResizeClip;
   private int[] mTempLocation = new int[2];

   public ChangeBounds() {
      this.mResizeClip = false;
      this.mReparent = false;
   }

   public ChangeBounds(Context var1, AttributeSet var2) {
      super(var1, var2);
      this.mResizeClip = false;
      this.mReparent = false;
      TypedArray var4 = var1.obtainStyledAttributes(var2, Styleable.CHANGE_BOUNDS);
      boolean var3 = TypedArrayUtils.getNamedBoolean(var4, (XmlResourceParser)var2, "resizeClip", 0, false);
      var4.recycle();
      this.setResizeClip(var3);
   }

   private void captureValues(TransitionValues var1) {
      View var2 = var1.view;
      if (ViewCompat.isLaidOut(var2) || var2.getWidth() != 0 || var2.getHeight() != 0) {
         var1.values.put("android:changeBounds:bounds", new Rect(var2.getLeft(), var2.getTop(), var2.getRight(), var2.getBottom()));
         var1.values.put("android:changeBounds:parent", var1.view.getParent());
         if (this.mReparent) {
            var1.view.getLocationInWindow(this.mTempLocation);
            var1.values.put("android:changeBounds:windowX", this.mTempLocation[0]);
            var1.values.put("android:changeBounds:windowY", this.mTempLocation[1]);
         }

         if (this.mResizeClip) {
            var1.values.put("android:changeBounds:clip", ViewCompat.getClipBounds(var2));
         }
      }
   }

   private boolean parentMatches(View var1, View var2) {
      boolean var5 = this.mReparent;
      boolean var4 = true;
      boolean var3 = var4;
      if (var5) {
         TransitionValues var6 = this.getMatchedTransitionValues(var1, true);
         if (var6 == null) {
            if (var1 == var2) {
               return var4;
            }
         } else if (var2 == var6.view) {
            return var4;
         }

         var3 = false;
      }

      return var3;
   }

   @Override
   public void captureEndValues(TransitionValues var1) {
      this.captureValues(var1);
   }

   @Override
   public void captureStartValues(TransitionValues var1) {
      this.captureValues(var1);
   }

   @Override
   public Animator createAnimator(ViewGroup var1, TransitionValues var2, TransitionValues var3) {
      if (var2 != null && var3 != null) {
         Map var19 = var2.values;
         Map var20 = var3.values;
         ViewGroup var47 = (ViewGroup)var19.get("android:changeBounds:parent");
         ViewGroup var21 = (ViewGroup)var20.get("android:changeBounds:parent");
         if (var47 != null && var21 != null) {
            View var52 = var3.view;
            if (this.parentMatches(var47, var21)) {
               int var9;
               int var10;
               int var11;
               int var12;
               int var13;
               int var14;
               int var15;
               int var16;
               int var17;
               int var18;
               int var42;
               int var45;
               int var46;
               Rect var49 = (Rect)var2.values.get("android:changeBounds:bounds");
               Rect var22 = (Rect)var3.values.get("android:changeBounds:bounds");
               var18 = var49.left;
               var14 = var22.left;
               var17 = var49.top;
               var9 = var22.top;
               var12 = var49.right;
               var46 = var22.right;
               var11 = var49.bottom;
               var45 = var22.bottom;
               var10 = var12 - var18;
               var13 = var11 - var17;
               var16 = var46 - var14;
               var15 = var45 - var9;
               var33 = (Rect)var2.values.get("android:changeBounds:clip");
               var50 = (Rect)var3.values.get("android:changeBounds:clip");
               label115:
               if (var10 != 0 && var13 != 0 || var16 != 0 && var15 != 0) {
                  byte var43;
                  if (var18 == var14 && var17 == var9) {
                     var43 = 0;
                  } else {
                     var43 = 1;
                  }

                  if (var12 == var46) {
                     var42 = var43;
                     if (var11 == var45) {
                        break label115;
                     }
                  }

                  var42 = var43 + 1;
               } else {
                  var42 = 0;
               }

               int var44;
               label146: {
                  if (var33 == null || var33.equals(var50)) {
                     var44 = var42;
                     if (var33 != null) {
                        break label146;
                     }

                     var44 = var42;
                     if (var50 == null) {
                        break label146;
                     }
                  }

                  var44 = var42 + 1;
               }

               if (var44 > 0) {
                  Object var25;
                  if (!this.mResizeClip) {
                     ViewUtils.setLeftTopRightBottom(var52, var18, var17, var12, var11);
                     if (var44 == 2) {
                        if (var10 == var16 && var13 == var15) {
                           Path var26 = this.getPathMotion().getPath((float)var18, (float)var17, (float)var14, (float)var9);
                           var25 = ObjectAnimatorUtils.ofPointF(var52, POSITION_PROPERTY, var26);
                        } else {
                           ChangeBounds.ViewBounds var34 = new ChangeBounds.ViewBounds(var52);
                           Path var23 = this.getPathMotion().getPath((float)var18, (float)var17, (float)var14, (float)var9);
                           ObjectAnimator var40 = ObjectAnimatorUtils.ofPointF(var34, TOP_LEFT_PROPERTY, var23);
                           Path var24 = this.getPathMotion().getPath((float)var12, (float)var11, (float)var46, (float)var45);
                           ObjectAnimator var51 = ObjectAnimatorUtils.ofPointF(var34, BOTTOM_RIGHT_PROPERTY, var24);
                           var25 = new AnimatorSet();
                           var25.playTogether(new Animator[]{var40, var51});
                           var25.addListener(new AnimatorListenerAdapter(this, var34) {
                              private ChangeBounds.ViewBounds mViewBounds;
                              final ChangeBounds this$0;
                              final ChangeBounds.ViewBounds val$viewBounds;

                              {
                                 this.this$0 = var1;
                                 this.val$viewBounds = var2;
                                 this.mViewBounds = var2;
                              }
                           });
                        }
                     } else if (var18 == var14 && var17 == var9) {
                        Path var28 = this.getPathMotion().getPath((float)var12, (float)var11, (float)var46, (float)var45);
                        var25 = ObjectAnimatorUtils.ofPointF(var52, BOTTOM_RIGHT_ONLY_PROPERTY, var28);
                     } else {
                        Path var27 = this.getPathMotion().getPath((float)var18, (float)var17, (float)var14, (float)var9);
                        var25 = ObjectAnimatorUtils.ofPointF(var52, TOP_LEFT_ONLY_PROPERTY, var27);
                     }
                  } else {
                     ViewUtils.setLeftTopRightBottom(var52, var18, var17, Math.max(var10, var16) + var18, Math.max(var13, var15) + var17);
                     ObjectAnimator var30;
                     if (var18 == var14 && var17 == var9) {
                        var30 = null;
                     } else {
                        Path var29 = this.getPathMotion().getPath((float)var18, (float)var17, (float)var14, (float)var9);
                        var30 = ObjectAnimatorUtils.ofPointF(var52, POSITION_PROPERTY, var29);
                     }

                     if (var33 == null) {
                        var33 = new Rect(0, 0, var10, var13);
                     }

                     Rect var41;
                     if (var50 == null) {
                        var41 = new Rect(0, 0, var16, var15);
                     } else {
                        var41 = var50;
                     }

                     ObjectAnimator var35;
                     if (!var33.equals(var41)) {
                        ViewCompat.setClipBounds(var52, var33);
                        var35 = ObjectAnimator.ofObject(var52, "clipBounds", sRectEvaluator, new Object[]{var33, var41});
                        var35.addListener(new AnimatorListenerAdapter(this, var52, var50, var14, var9, var46, var45) {
                           private boolean mIsCanceled;
                           final ChangeBounds this$0;
                           final int val$endBottom;
                           final int val$endLeft;
                           final int val$endRight;
                           final int val$endTop;
                           final Rect val$finalClip;
                           final View val$view;

                           {
                              this.this$0 = var1;
                              this.val$view = var2;
                              this.val$finalClip = var3;
                              this.val$endLeft = var4;
                              this.val$endTop = var5;
                              this.val$endRight = var6;
                              this.val$endBottom = var7;
                           }

                           public void onAnimationCancel(Animator var1) {
                              this.mIsCanceled = true;
                           }

                           public void onAnimationEnd(Animator var1) {
                              if (!this.mIsCanceled) {
                                 ViewCompat.setClipBounds(this.val$view, this.val$finalClip);
                                 ViewUtils.setLeftTopRightBottom(this.val$view, this.val$endLeft, this.val$endTop, this.val$endRight, this.val$endBottom);
                              }
                           }
                        });
                     } else {
                        var35 = null;
                     }

                     var25 = TransitionUtils.mergeAnimators(var30, var35);
                  }

                  if (var52.getParent() instanceof ViewGroup) {
                     ViewGroup var36 = (ViewGroup)var52.getParent();
                     ViewGroupUtils.suppressLayout(var36, true);
                     this.addListener(new TransitionListenerAdapter(this, var36) {
                        boolean mCanceled;
                        final ChangeBounds this$0;
                        final ViewGroup val$parent;

                        {
                           this.this$0 = var1;
                           this.val$parent = var2;
                           this.mCanceled = false;
                        }

                        @Override
                        public void onTransitionCancel(Transition var1) {
                           ViewGroupUtils.suppressLayout(this.val$parent, false);
                           this.mCanceled = true;
                        }

                        @Override
                        public void onTransitionEnd(Transition var1) {
                           if (!this.mCanceled) {
                              ViewGroupUtils.suppressLayout(this.val$parent, false);
                           }

                           var1.removeListener(this);
                        }

                        @Override
                        public void onTransitionPause(Transition var1) {
                           ViewGroupUtils.suppressLayout(this.val$parent, false);
                        }

                        @Override
                        public void onTransitionResume(Transition var1) {
                           ViewGroupUtils.suppressLayout(this.val$parent, true);
                        }
                     });
                  }

                  return (Animator)var25;
               }
            } else {
               int var5 = (Integer)var2.values.get("android:changeBounds:windowX");
               int var6 = (Integer)var2.values.get("android:changeBounds:windowY");
               int var8 = (Integer)var3.values.get("android:changeBounds:windowX");
               int var7 = (Integer)var3.values.get("android:changeBounds:windowY");
               if (var5 != var8 || var6 != var7) {
                  var1.getLocationInWindow(this.mTempLocation);
                  Bitmap var31 = Bitmap.createBitmap(var52.getWidth(), var52.getHeight(), Config.ARGB_8888);
                  var52.draw(new Canvas(var31));
                  BitmapDrawable var32 = new BitmapDrawable(var31);
                  float var4 = ViewUtils.getTransitionAlpha(var52);
                  ViewUtils.setTransitionAlpha(var52, 0.0F);
                  ViewUtils.getOverlay(var1).add(var32);
                  PathMotion var37 = this.getPathMotion();
                  int[] var48 = this.mTempLocation;
                  Path var38 = var37.getPath((float)(var5 - var48[0]), (float)(var6 - var48[1]), (float)(var8 - var48[0]), (float)(var7 - var48[1]));
                  ObjectAnimator var39 = ObjectAnimator.ofPropertyValuesHolder(
                     var32, new PropertyValuesHolder[]{PropertyValuesHolderUtils.ofPointF(DRAWABLE_ORIGIN_PROPERTY, var38)}
                  );
                  var39.addListener(new AnimatorListenerAdapter(this, var1, var32, var52, var4) {
                     final ChangeBounds this$0;
                     final BitmapDrawable val$drawable;
                     final ViewGroup val$sceneRoot;
                     final float val$transitionAlpha;
                     final View val$view;

                     {
                        this.this$0 = var1;
                        this.val$sceneRoot = var2;
                        this.val$drawable = var3;
                        this.val$view = var4;
                        this.val$transitionAlpha = var5;
                     }

                     public void onAnimationEnd(Animator var1) {
                        ViewUtils.getOverlay(this.val$sceneRoot).remove(this.val$drawable);
                        ViewUtils.setTransitionAlpha(this.val$view, this.val$transitionAlpha);
                     }
                  });
                  return var39;
               }
            }

            return null;
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   public boolean getResizeClip() {
      return this.mResizeClip;
   }

   @Override
   public String[] getTransitionProperties() {
      return sTransitionProperties;
   }

   public void setResizeClip(boolean var1) {
      this.mResizeClip = var1;
   }

   private static class ViewBounds {
      private int mBottom;
      private int mBottomRightCalls;
      private int mLeft;
      private int mRight;
      private int mTop;
      private int mTopLeftCalls;
      private View mView;

      ViewBounds(View var1) {
         this.mView = var1;
      }

      private void setLeftTopRightBottom() {
         ViewUtils.setLeftTopRightBottom(this.mView, this.mLeft, this.mTop, this.mRight, this.mBottom);
         this.mTopLeftCalls = 0;
         this.mBottomRightCalls = 0;
      }

      void setBottomRight(PointF var1) {
         this.mRight = Math.round(var1.x);
         this.mBottom = Math.round(var1.y);
         int var2 = this.mBottomRightCalls + 1;
         this.mBottomRightCalls = var2;
         if (this.mTopLeftCalls == var2) {
            this.setLeftTopRightBottom();
         }
      }

      void setTopLeft(PointF var1) {
         this.mLeft = Math.round(var1.x);
         this.mTop = Math.round(var1.y);
         int var2 = this.mTopLeftCalls + 1;
         this.mTopLeftCalls = var2;
         if (var2 == this.mBottomRightCalls) {
            this.setLeftTopRightBottom();
         }
      }
   }
}
