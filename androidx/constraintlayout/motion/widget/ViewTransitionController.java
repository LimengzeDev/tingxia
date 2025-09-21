package androidx.constraintlayout.motion.widget;

import android.graphics.Rect;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.constraintlayout.widget.SharedValues;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

public class ViewTransitionController {
   private String TAG;
   ArrayList<ViewTransition.Animate> animations;
   private final MotionLayout mMotionLayout;
   private HashSet<View> mRelatedViews;
   ArrayList<ViewTransition.Animate> removeList;
   private ArrayList<ViewTransition> viewTransitions = new ArrayList<>();

   public ViewTransitionController(MotionLayout var1) {
      this.TAG = "ViewTransitionController";
      this.removeList = new ArrayList<>();
      this.mMotionLayout = var1;
   }

   private void listenForSharedVariable(ViewTransition var1, boolean var2) {
      int var3 = var1.getSharedValueID();
      int var4 = var1.getSharedValue();
      ConstraintLayout.getSharedValues().addListener(var1.getSharedValueID(), new SharedValues.SharedValuesListener(this, var1, var3, var2, var4) {
         final ViewTransitionController this$0;
         final boolean val$isSet;
         final int val$listen_for_id;
         final int val$listen_for_value;
         final ViewTransition val$viewTransition;

         {
            this.this$0 = var1;
            this.val$viewTransition = var2;
            this.val$listen_for_id = var3;
            this.val$isSet = var4;
            this.val$listen_for_value = var5;
         }

         @Override
         public void onNewValue(int var1, int var2, int var3) {
            var3 = this.val$viewTransition.getSharedValueCurrent();
            this.val$viewTransition.setSharedValueCurrent(var2);
            if (this.val$listen_for_id == var1 && var3 != var2) {
               if (this.val$isSet) {
                  if (this.val$listen_for_value == var2) {
                     var2 = this.this$0.mMotionLayout.getChildCount();

                     for (int var8 = 0; var8 < var2; var8++) {
                        View var5 = this.this$0.mMotionLayout.getChildAt(var8);
                        if (this.val$viewTransition.matchesView(var5)) {
                           var3 = this.this$0.mMotionLayout.getCurrentState();
                           ConstraintSet var4 = this.this$0.mMotionLayout.getConstraintSet(var3);
                           ViewTransition var7 = this.val$viewTransition;
                           ViewTransitionController var6 = this.this$0;
                           var7.applyTransition(var6, var6.mMotionLayout, var3, var4, var5);
                        }
                     }
                  }
               } else if (this.val$listen_for_value != var2) {
                  var2 = this.this$0.mMotionLayout.getChildCount();

                  for (int var9 = 0; var9 < var2; var9++) {
                     View var15 = this.this$0.mMotionLayout.getChildAt(var9);
                     if (this.val$viewTransition.matchesView(var15)) {
                        var3 = this.this$0.mMotionLayout.getCurrentState();
                        ConstraintSet var16 = this.this$0.mMotionLayout.getConstraintSet(var3);
                        ViewTransition var17 = this.val$viewTransition;
                        ViewTransitionController var18 = this.this$0;
                        var17.applyTransition(var18, var18.mMotionLayout, var3, var16, var15);
                     }
                  }
               }
            }
         }
      });
   }

   private void viewTransition(ViewTransition var1, View... var2) {
      int var3 = this.mMotionLayout.getCurrentState();
      if (var1.mViewTransitionMode != 2) {
         if (var3 == -1) {
            String var5 = this.TAG;
            StringBuilder var6 = new StringBuilder();
            var6.append("No support for ViewTransition within transition yet. Currently: ");
            var6.append(this.mMotionLayout.toString());
            Log.w(var5, var6.toString());
            return;
         }

         ConstraintSet var4 = this.mMotionLayout.getConstraintSet(var3);
         if (var4 == null) {
            return;
         }

         var1.applyTransition(this, this.mMotionLayout, var3, var4, var2);
      } else {
         var1.applyTransition(this, this.mMotionLayout, var3, null, var2);
      }
   }

   public void add(ViewTransition var1) {
      this.viewTransitions.add(var1);
      this.mRelatedViews = null;
      if (var1.getStateTransition() == 4) {
         this.listenForSharedVariable(var1, true);
      } else if (var1.getStateTransition() == 5) {
         this.listenForSharedVariable(var1, false);
      }
   }

   void addAnimation(ViewTransition.Animate var1) {
      if (this.animations == null) {
         this.animations = new ArrayList<>();
      }

      this.animations.add(var1);
   }

   void animate() {
      ArrayList var1 = this.animations;
      if (var1 != null) {
         Iterator var2 = var1.iterator();

         while (var2.hasNext()) {
            ((ViewTransition.Animate)var2.next()).mutate();
         }

         this.animations.removeAll(this.removeList);
         this.removeList.clear();
         if (this.animations.isEmpty()) {
            this.animations = null;
         }
      }
   }

   boolean applyViewTransition(int var1, MotionController var2) {
      for (ViewTransition var4 : this.viewTransitions) {
         if (var4.getId() == var1) {
            var4.mKeyFrames.addAllFrames(var2);
            return true;
         }
      }

      return false;
   }

   void enableViewTransition(int var1, boolean var2) {
      for (ViewTransition var3 : this.viewTransitions) {
         if (var3.getId() == var1) {
            var3.setEnabled(var2);
            break;
         }
      }
   }

   void invalidate() {
      this.mMotionLayout.invalidate();
   }

   boolean isViewTransitionEnabled(int var1) {
      for (ViewTransition var3 : this.viewTransitions) {
         if (var3.getId() == var1) {
            return var3.isEnabled();
         }
      }

      return false;
   }

   void remove(int var1) {
      Iterator var3 = this.viewTransitions.iterator();

      ViewTransition var2;
      do {
         if (!var3.hasNext()) {
            var2 = null;
            break;
         }

         var2 = (ViewTransition)var3.next();
      } while (var2.getId() != var1);

      if (var2 != null) {
         this.mRelatedViews = null;
         this.viewTransitions.remove(var2);
      }
   }

   void removeAnimation(ViewTransition.Animate var1) {
      this.removeList.add(var1);
   }

   void touchEvent(MotionEvent var1) {
      int var5 = this.mMotionLayout.getCurrentState();
      if (var5 != -1) {
         if (this.mRelatedViews == null) {
            this.mRelatedViews = new HashSet<>();

            for (ViewTransition var7 : this.viewTransitions) {
               int var6 = this.mMotionLayout.getChildCount();

               for (int var4 = 0; var4 < var6; var4++) {
                  View var9 = this.mMotionLayout.getChildAt(var4);
                  if (var7.matchesView(var9)) {
                     var9.getId();
                     this.mRelatedViews.add(var9);
                  }
               }
            }
         }

         float var3 = var1.getX();
         float var2 = var1.getY();
         Rect var16 = new Rect();
         int var15 = var1.getAction();
         ArrayList var12 = this.animations;
         if (var12 != null && !var12.isEmpty()) {
            Iterator var13 = this.animations.iterator();

            while (var13.hasNext()) {
               ((ViewTransition.Animate)var13.next()).reactTo(var15, var3, var2);
            }
         }

         if (var15 == 0 || var15 == 1) {
            ConstraintSet var18 = this.mMotionLayout.getConstraintSet(var5);

            for (ViewTransition var14 : this.viewTransitions) {
               if (var14.supports(var15)) {
                  for (View var11 : this.mRelatedViews) {
                     if (var14.matchesView(var11)) {
                        var11.getHitRect(var16);
                        if (var16.contains((int)var3, (int)var2)) {
                           var14.applyTransition(this, this.mMotionLayout, var5, var18, var11);
                        }
                     }
                  }
               }
            }
         }
      }
   }

   void viewTransition(int var1, View... var2) {
      ArrayList var7 = new ArrayList();
      Iterator var8 = this.viewTransitions.iterator();
      ViewTransition var5 = null;

      while (var8.hasNext()) {
         ViewTransition var6 = (ViewTransition)var8.next();
         if (var6.getId() == var1) {
            for (View var9 : var2) {
               if (var6.checkTags(var9)) {
                  var7.add(var9);
               }
            }

            if (!var7.isEmpty()) {
               this.viewTransition(var6, var7.toArray(new View[0]));
               var7.clear();
            }

            var5 = var6;
         }
      }

      if (var5 == null) {
         Log.e(this.TAG, " Could not find ViewTransition");
      }
   }
}
