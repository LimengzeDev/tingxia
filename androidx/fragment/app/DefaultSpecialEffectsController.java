package androidx.fragment.app;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.graphics.Rect;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.Animation.AnimationListener;
import androidx.collection.ArrayMap;
import androidx.core.app.SharedElementCallback;
import androidx.core.os.CancellationSignal;
import androidx.core.util.Preconditions;
import androidx.core.view.OneShotPreDrawListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewGroupCompat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

class DefaultSpecialEffectsController extends SpecialEffectsController {
   DefaultSpecialEffectsController(ViewGroup var1) {
      super(var1);
   }

   private void startAnimations(
      List<DefaultSpecialEffectsController.AnimationInfo> var1,
      List<SpecialEffectsController.Operation> var2,
      boolean var3,
      Map<SpecialEffectsController.Operation, Boolean> var4
   ) {
      ViewGroup var8 = this.getContainer();
      Context var7 = var8.getContext();
      ArrayList var9 = new ArrayList();
      Iterator var10 = var1.iterator();
      boolean var5 = false;

      while (var10.hasNext()) {
         DefaultSpecialEffectsController.AnimationInfo var14 = (DefaultSpecialEffectsController.AnimationInfo)var10.next();
         if (var14.isVisibilityUnchanged()) {
            var14.completeSpecialEffect();
         } else {
            FragmentAnim.AnimationOrAnimator var11 = var14.getAnimation(var7);
            if (var11 == null) {
               var14.completeSpecialEffect();
            } else {
               Animator var12 = var11.animator;
               if (var12 == null) {
                  var9.add(var14);
               } else {
                  SpecialEffectsController.Operation var25 = var14.getOperation();
                  Fragment var13 = var25.getFragment();
                  if (Boolean.TRUE.equals(var4.get(var25))) {
                     if (FragmentManager.isLoggingEnabled(2)) {
                        StringBuilder var26 = new StringBuilder();
                        var26.append("Ignoring Animator set on ");
                        var26.append(var13);
                        var26.append(" as this Fragment was involved in a Transition.");
                        Log.v("FragmentManager", var26.toString());
                     }

                     var14.completeSpecialEffect();
                  } else {
                     boolean var6;
                     if (var25.getFinalState() == SpecialEffectsController.Operation.State.GONE) {
                        var6 = true;
                     } else {
                        var6 = false;
                     }

                     if (var6) {
                        var2.remove(var25);
                     }

                     View var27 = var13.mView;
                     var8.startViewTransition(var27);
                     var12.addListener(new AnimatorListenerAdapter(this, var8, var27, var6, var25, var14) {
                        final DefaultSpecialEffectsController this$0;
                        final DefaultSpecialEffectsController.AnimationInfo val$animationInfo;
                        final ViewGroup val$container;
                        final boolean val$isHideOperation;
                        final SpecialEffectsController.Operation val$operation;
                        final View val$viewToAnimate;

                        {
                           this.this$0 = var1;
                           this.val$container = var2;
                           this.val$viewToAnimate = var3;
                           this.val$isHideOperation = var4;
                           this.val$operation = var5;
                           this.val$animationInfo = var6;
                        }

                        public void onAnimationEnd(Animator var1) {
                           this.val$container.endViewTransition(this.val$viewToAnimate);
                           if (this.val$isHideOperation) {
                              this.val$operation.getFinalState().applyState(this.val$viewToAnimate);
                           }

                           this.val$animationInfo.completeSpecialEffect();
                           if (FragmentManager.isLoggingEnabled(2)) {
                              StringBuilder var2 = new StringBuilder();
                              var2.append("Animator from operation ");
                              var2.append(this.val$operation);
                              var2.append(" has ended.");
                              Log.v("FragmentManager", var2.toString());
                           }
                        }
                     });
                     var12.setTarget(var27);
                     var12.start();
                     if (FragmentManager.isLoggingEnabled(2)) {
                        StringBuilder var28 = new StringBuilder();
                        var28.append("Animator from operation ");
                        var28.append(var25);
                        var28.append(" has started.");
                        Log.v("FragmentManager", var28.toString());
                     }

                     var14.getSignal().setOnCancelListener(new CancellationSignal.OnCancelListener(this, var12, var25) {
                        final DefaultSpecialEffectsController this$0;
                        final Animator val$animator;
                        final SpecialEffectsController.Operation val$operation;

                        {
                           this.this$0 = var1;
                           this.val$animator = var2;
                           this.val$operation = var3;
                        }

                        @Override
                        public void onCancel() {
                           this.val$animator.end();
                           if (FragmentManager.isLoggingEnabled(2)) {
                              StringBuilder var1 = new StringBuilder();
                              var1.append("Animator from operation ");
                              var1.append(this.val$operation);
                              var1.append(" has been canceled.");
                              Log.v("FragmentManager", var1.toString());
                           }
                        }
                     });
                     var5 = true;
                  }
               }
            }
         }
      }

      for (DefaultSpecialEffectsController.AnimationInfo var16 : var9) {
         SpecialEffectsController.Operation var17 = var16.getOperation();
         Fragment var20 = var17.getFragment();
         if (var3) {
            if (FragmentManager.isLoggingEnabled(2)) {
               StringBuilder var18 = new StringBuilder();
               var18.append("Ignoring Animation set on ");
               var18.append(var20);
               var18.append(" as Animations cannot run alongside Transitions.");
               Log.v("FragmentManager", var18.toString());
            }

            var16.completeSpecialEffect();
         } else if (var5) {
            if (FragmentManager.isLoggingEnabled(2)) {
               StringBuilder var19 = new StringBuilder();
               var19.append("Ignoring Animation set on ");
               var19.append(var20);
               var19.append(" as Animations cannot run alongside Animators.");
               Log.v("FragmentManager", var19.toString());
            }

            var16.completeSpecialEffect();
         } else {
            View var21 = var20.mView;
            Animation var22 = Preconditions.checkNotNull(Preconditions.checkNotNull(var16.getAnimation(var7)).animation);
            if (var17.getFinalState() != SpecialEffectsController.Operation.State.REMOVED) {
               var21.startAnimation(var22);
               var16.completeSpecialEffect();
            } else {
               var8.startViewTransition(var21);
               FragmentAnim.EndViewTransitionAnimation var23 = new FragmentAnim.EndViewTransitionAnimation(var22, var8, var21);
               var23.setAnimationListener(new AnimationListener(this, var17, var8, var21, var16) {
                  final DefaultSpecialEffectsController this$0;
                  final DefaultSpecialEffectsController.AnimationInfo val$animationInfo;
                  final ViewGroup val$container;
                  final SpecialEffectsController.Operation val$operation;
                  final View val$viewToAnimate;

                  {
                     this.this$0 = var1;
                     this.val$operation = var2;
                     this.val$container = var3;
                     this.val$viewToAnimate = var4;
                     this.val$animationInfo = var5;
                  }

                  public void onAnimationEnd(Animation var1) {
                     this.val$container.post(new Runnable(this) {
                        final <unrepresentable> this$1;

                        {
                           this.this$1 = var1;
                        }

                        @Override
                        public void run() {
                           this.this$1.val$container.endViewTransition(this.this$1.val$viewToAnimate);
                           this.this$1.val$animationInfo.completeSpecialEffect();
                        }
                     });
                     if (FragmentManager.isLoggingEnabled(2)) {
                        StringBuilder var2 = new StringBuilder();
                        var2.append("Animation from operation ");
                        var2.append(this.val$operation);
                        var2.append(" has ended.");
                        Log.v("FragmentManager", var2.toString());
                     }
                  }

                  public void onAnimationRepeat(Animation var1) {
                  }

                  public void onAnimationStart(Animation var1) {
                     if (FragmentManager.isLoggingEnabled(2)) {
                        StringBuilder var2 = new StringBuilder();
                        var2.append("Animation from operation ");
                        var2.append(this.val$operation);
                        var2.append(" has reached onAnimationStart.");
                        Log.v("FragmentManager", var2.toString());
                     }
                  }
               });
               var21.startAnimation(var23);
               if (FragmentManager.isLoggingEnabled(2)) {
                  StringBuilder var24 = new StringBuilder();
                  var24.append("Animation from operation ");
                  var24.append(var17);
                  var24.append(" has started.");
                  Log.v("FragmentManager", var24.toString());
               }
            }

            var16.getSignal().setOnCancelListener(new CancellationSignal.OnCancelListener(this, var21, var8, var16, var17) {
               final DefaultSpecialEffectsController this$0;
               final DefaultSpecialEffectsController.AnimationInfo val$animationInfo;
               final ViewGroup val$container;
               final SpecialEffectsController.Operation val$operation;
               final View val$viewToAnimate;

               {
                  this.this$0 = var1;
                  this.val$viewToAnimate = var2;
                  this.val$container = var3;
                  this.val$animationInfo = var4;
                  this.val$operation = var5;
               }

               @Override
               public void onCancel() {
                  this.val$viewToAnimate.clearAnimation();
                  this.val$container.endViewTransition(this.val$viewToAnimate);
                  this.val$animationInfo.completeSpecialEffect();
                  if (FragmentManager.isLoggingEnabled(2)) {
                     StringBuilder var1 = new StringBuilder();
                     var1.append("Animation from operation ");
                     var1.append(this.val$operation);
                     var1.append(" has been cancelled.");
                     Log.v("FragmentManager", var1.toString());
                  }
               }
            });
         }
      }
   }

   private Map<SpecialEffectsController.Operation, Boolean> startTransitions(
      List<DefaultSpecialEffectsController.TransitionInfo> var1,
      List<SpecialEffectsController.Operation> var2,
      boolean var3,
      SpecialEffectsController.Operation var4,
      SpecialEffectsController.Operation var5
   ) {
      SpecialEffectsController.Operation var20 = var4;
      SpecialEffectsController.Operation var13 = var5;
      HashMap var12 = new HashMap();
      Iterator var14 = var1.iterator();
      FragmentTransitionImpl var10 = null;

      while (var14.hasNext()) {
         DefaultSpecialEffectsController.TransitionInfo var15 = (DefaultSpecialEffectsController.TransitionInfo)var14.next();
         if (!var15.isVisibilityUnchanged()) {
            FragmentTransitionImpl var11 = var15.getHandlingImpl();
            if (var10 == null) {
               var10 = var11;
            } else if (var11 != null && var10 != var11) {
               StringBuilder var29 = new StringBuilder();
               var29.append("Mixing framework transitions and AndroidX transitions is not allowed. Fragment ");
               var29.append(var15.getOperation().getFragment());
               var29.append(" returned Transition ");
               var29.append(var15.getTransition());
               var29.append(" which uses a different Transition  type than other Fragments.");
               throw new IllegalArgumentException(var29.toString());
            }
         }
      }

      if (var10 == null) {
         for (DefaultSpecialEffectsController.TransitionInfo var31 : var1) {
            var12.put(var31.getOperation(), false);
            var31.completeSpecialEffect();
         }

         return var12;
      } else {
         View var17 = new View(this.getContainer().getContext());
         Rect var64 = new Rect();
         ArrayList var66 = new ArrayList();
         ArrayList var16 = new ArrayList();
         ArrayMap var19 = new ArrayMap();
         Iterator var25 = var1.iterator();
         SharedElementCallback var21 = null;
         View var53 = null;
         boolean var6 = false;
         FragmentTransitionImpl var18 = var10;
         View var47 = var17;

         while (true) {
            boolean var9 = var25.hasNext();
            String var23 = "FragmentManager";
            if (!var9) {
               View var81 = var47;
               ArrayList var88 = new ArrayList();
               Iterator var86 = var1.iterator();
               Iterator var34 = null;
               DefaultSpecialEffectsController.TransitionInfo var37 = null;
               var17 = var53;
               Iterator var54 = var86;

               while (var54.hasNext()) {
                  DefaultSpecialEffectsController.TransitionInfo var89 = (DefaultSpecialEffectsController.TransitionInfo)var54.next();
                  if (var89.isVisibilityUnchanged()) {
                     var12.put(var89.getOperation(), false);
                     var89.completeSpecialEffect();
                  } else {
                     var86 = (Iterator)var18.cloneTransition(var89.getTransition());
                     SpecialEffectsController.Operation var97 = var89.getOperation();
                     boolean var45;
                     if (var21 == null || var97 != var20 && var97 != var13) {
                        var45 = false;
                     } else {
                        var45 = true;
                     }

                     if (var86 == null) {
                        if (!var45) {
                           var12.put(var97, false);
                           var89.completeSpecialEffect();
                        }

                        var34 = var34;
                     } else {
                        ArrayList var85 = new ArrayList();
                        this.captureTransitioningViews(var85, var97.getFragment().mView);
                        if (var45) {
                           if (var97 == var20) {
                              var85.removeAll(var66);
                           } else {
                              var85.removeAll(var16);
                           }
                        }

                        if (var85.isEmpty()) {
                           var18.addTarget(var86, var81);
                        } else {
                           var18.addTargets(var86, var85);
                           var18.scheduleRemoveTargets(var86, var86, var85, null, null, null, null);
                           if (var97.getFinalState() == SpecialEffectsController.Operation.State.GONE) {
                              var2.remove(var97);
                              ArrayList var99 = new ArrayList(var85);
                              var99.remove(var97.getFragment().mView);
                              var18.scheduleHideFragmentView(var86, var97.getFragment().mView, var99);
                              OneShotPreDrawListener.add(this.getContainer(), new Runnable(this, var85) {
                                 final DefaultSpecialEffectsController this$0;
                                 final ArrayList val$transitioningViews;

                                 {
                                    this.this$0 = var1;
                                    this.val$transitioningViews = var2;
                                 }

                                 @Override
                                 public void run() {
                                    FragmentTransition.setViewVisibility(this.val$transitioningViews, 4);
                                 }
                              });
                           }
                        }

                        if (var97.getFinalState() == SpecialEffectsController.Operation.State.VISIBLE) {
                           var88.addAll(var85);
                           if (var6) {
                              var18.setEpicenter(var86, var64);
                           }
                        } else {
                           var18.setEpicenter(var86, var17);
                        }

                        var12.put(var97, true);
                        if (var89.isOverlapAllowed()) {
                           var37 = (DefaultSpecialEffectsController.TransitionInfo)var18.mergeTransitionsTogether(var37, var86, null);
                        } else {
                           var34 = (Iterator)var18.mergeTransitionsTogether(var34, var86, null);
                        }
                     }
                  }
               }

               Object var32 = var18.mergeTransitionsInSequence(var37, var34, var21);
               if (var32 == null) {
                  return var12;
               }

               var34 = var1.iterator();
               String var30 = var23;

               while (var34.hasNext()) {
                  var37 = (DefaultSpecialEffectsController.TransitionInfo)var34.next();
                  if (!var37.isVisibilityUnchanged()) {
                     var53 = (View)var37.getTransition();
                     SpecialEffectsController.Operation var50 = var37.getOperation();
                     if (var21 == null || var50 != var20 && var50 != var13) {
                        var6 = false;
                     } else {
                        var6 = true;
                     }

                     if (var53 != null || var6) {
                        if (!ViewCompat.isLaidOut(this.getContainer())) {
                           if (FragmentManager.isLoggingEnabled(2)) {
                              StringBuilder var56 = new StringBuilder();
                              var56.append("SpecialEffectsController: Container ");
                              var56.append(this.getContainer());
                              var56.append(" has not been laid out. Completing operation ");
                              var56.append(var50);
                              Log.v(var30, var56.toString());
                           }

                           var37.completeSpecialEffect();
                        } else {
                           var18.setListenerForTransitionEnd(var37.getOperation().getFragment(), var32, var37.getSignal(), new Runnable(this, var37, var50) {
                              final DefaultSpecialEffectsController this$0;
                              final SpecialEffectsController.Operation val$operation;
                              final DefaultSpecialEffectsController.TransitionInfo val$transitionInfo;

                              {
                                 this.this$0 = var1;
                                 this.val$transitionInfo = var2;
                                 this.val$operation = var3;
                              }

                              @Override
                              public void run() {
                                 this.val$transitionInfo.completeSpecialEffect();
                                 if (FragmentManager.isLoggingEnabled(2)) {
                                    StringBuilder var1 = new StringBuilder();
                                    var1.append("Transition for operation ");
                                    var1.append(this.val$operation);
                                    var1.append("has completed");
                                    Log.v("FragmentManager", var1.toString());
                                 }
                              }
                           });
                        }
                     }
                  }
               }

               if (!ViewCompat.isLaidOut(this.getContainer())) {
                  return var12;
               }

               FragmentTransition.setViewVisibility(var88, 4);
               ArrayList var36 = var18.prepareSetNameOverridesReordered(var16);
               if (FragmentManager.isLoggingEnabled(2)) {
                  Log.v(var30, ">>>>> Beginning transition <<<<<");
                  Log.v(var30, ">>>>> SharedElementFirstOutViews <<<<<");

                  for (View var51 : var66) {
                     StringBuilder var39 = new StringBuilder();
                     var39.append("View: ");
                     var39.append(var51);
                     var39.append(" Name: ");
                     var39.append(ViewCompat.getTransitionName(var51));
                     Log.v(var30, var39.toString());
                  }

                  Log.v(var30, ">>>>> SharedElementLastInViews <<<<<");

                  for (View var40 : var16) {
                     StringBuilder var52 = new StringBuilder();
                     var52.append("View: ");
                     var52.append(var40);
                     var52.append(" Name: ");
                     var52.append(ViewCompat.getTransitionName(var40));
                     Log.v(var30, var52.toString());
                  }
               }

               var18.beginDelayedTransition(this.getContainer(), var32);
               var18.setNameOverridesReordered(this.getContainer(), var66, var16, var36, var19);
               FragmentTransition.setViewVisibility(var88, 0);
               var18.swapSharedElementTargets(var21, var66, var16);
               return var12;
            }

            DefaultSpecialEffectsController.TransitionInfo var67 = (DefaultSpecialEffectsController.TransitionInfo)var25.next();
            SpecialEffectsController.Operation var59;
            Rect var61;
            Object var65;
            HashMap var68;
            if (var67.hasSharedElementTransition() && var20 != null && var13 != null) {
               Object var24 = var18.wrapTransitionInSet(var18.cloneTransition(var67.getSharedElementTransition()));
               ArrayList var69 = var5.getFragment().getSharedElementSourceNames();
               ArrayList var76 = var4.getFragment().getSharedElementSourceNames();
               var21 = var4.getFragment().getSharedElementTargetNames();

               for (int var7 = 0; var7 < var21.size(); var7++) {
                  int var8 = var69.indexOf(var21.get(var7));
                  if (var8 != -1) {
                     var69.set(var8, (String)var76.get(var7));
                  }
               }

               ArrayList var26 = var5.getFragment().getSharedElementTargetNames();
               SharedElementCallback var77;
               if (!var3) {
                  var77 = var4.getFragment().getExitTransitionCallback();
                  var21 = var5.getFragment().getEnterTransitionCallback();
               } else {
                  var77 = var4.getFragment().getEnterTransitionCallback();
                  var21 = var5.getFragment().getExitTransitionCallback();
               }

               int var42 = var69.size();

               for (int var46 = 0; var46 < var42; var46++) {
                  var19.put((String)var69.get(var46), (String)var26.get(var46));
               }

               if (FragmentManager.isLoggingEnabled(2)) {
                  Log.v("FragmentManager", ">>> entering view names <<<");

                  for (String var27 : var26) {
                     StringBuilder var28 = new StringBuilder();
                     var28.append("Name: ");
                     var28.append(var27);
                     Log.v("FragmentManager", var28.toString());
                  }

                  Log.v("FragmentManager", ">>> exiting view names <<<");

                  for (String var98 : var69) {
                     StringBuilder var90 = new StringBuilder();
                     var90.append("Name: ");
                     var90.append(var98);
                     Log.v("FragmentManager", var90.toString());
                  }
               }

               ArrayMap var84 = new ArrayMap();
               this.findNamedViews(var84, var4.getFragment().mView);
               var84.retainAll(var69);
               if (var77 != null) {
                  if (FragmentManager.isLoggingEnabled(2)) {
                     StringBuilder var91 = new StringBuilder();
                     var91.append("Executing exit callback for operation ");
                     var91.append(var20);
                     Log.v("FragmentManager", var91.toString());
                  }

                  var77.onMapSharedElements(var69, var84);

                  for (int var43 = var69.size() - 1; var43 >= 0; var43--) {
                     String var92 = (String)var69.get(var43);
                     View var78 = (View)var84.get(var92);
                     if (var78 == null) {
                        var19.remove(var92);
                     } else if (!var92.equals(ViewCompat.getTransitionName(var78))) {
                        var92 = (String)var19.remove(var92);
                        var19.put(ViewCompat.getTransitionName(var78), var92);
                     }
                  }
               } else {
                  var19.retainAll(var84.keySet());
               }

               ArrayMap var79 = new ArrayMap();
               this.findNamedViews(var79, var5.getFragment().mView);
               var79.retainAll(var26);
               var79.retainAll(var19.values());
               if (var21 != null) {
                  if (FragmentManager.isLoggingEnabled(2)) {
                     StringBuilder var94 = new StringBuilder();
                     var94.append("Executing enter callback for operation ");
                     var94.append(var13);
                     Log.v("FragmentManager", var94.toString());
                  }

                  var21.onMapSharedElements(var26, var79);

                  for (int var44 = var26.size() - 1; var44 >= 0; var44--) {
                     String var95 = (String)var26.get(var44);
                     View var73 = (View)var79.get(var95);
                     if (var73 == null) {
                        String var74 = FragmentTransition.findKeyForValue(var19, var95);
                        if (var74 != null) {
                           var19.remove(var74);
                        }
                     } else if (!var95.equals(ViewCompat.getTransitionName(var73))) {
                        var95 = FragmentTransition.findKeyForValue(var19, var95);
                        if (var95 != null) {
                           var19.put(var95, ViewCompat.getTransitionName(var73));
                        }
                     }
                  }
               } else {
                  FragmentTransition.retainValues(var19, var79);
               }

               this.retainMatchingViews(var84, var19.keySet());
               this.retainMatchingViews(var79, var19.values());
               if (var19.isEmpty()) {
                  var66.clear();
                  var16.clear();
                  var68 = var12;
                  Object var60 = null;
                  var65 = var60;
                  var59 = var13;
                  var61 = var64;
               } else {
                  FragmentTransition.callSharedElementStartEnd(var5.getFragment(), var4.getFragment(), var3, var84, true);
                  ViewGroup var62 = this.getContainer();
                  OneShotPreDrawListener.add(
                     var62,
                     new Runnable(this, var5, var4, var3, var79) {
                        final DefaultSpecialEffectsController this$0;
                        final SpecialEffectsController.Operation val$firstOut;
                        final boolean val$isPop;
                        final SpecialEffectsController.Operation val$lastIn;
                        final ArrayMap val$lastInViews;

                        {
                           this.this$0 = var1;
                           this.val$lastIn = var2;
                           this.val$firstOut = var3;
                           this.val$isPop = var4;
                           this.val$lastInViews = var5;
                        }

                        @Override
                        public void run() {
                           FragmentTransition.callSharedElementStartEnd(
                              this.val$lastIn.getFragment(), this.val$firstOut.getFragment(), this.val$isPop, this.val$lastInViews, false
                           );
                        }
                     }
                  );
                  var66.addAll(var84.values());
                  if (!var69.isEmpty()) {
                     var53 = (View)var84.get((String)var69.get(0));
                     var18.setEpicenter(var24, var53);
                  }

                  var16.addAll(var79.values());
                  if (!var26.isEmpty()) {
                     View var63 = (View)var79.get((String)var26.get(0));
                     if (var63 != null) {
                        OneShotPreDrawListener.add(this.getContainer(), new Runnable(this, var18, var63, var64) {
                           final DefaultSpecialEffectsController this$0;
                           final FragmentTransitionImpl val$impl;
                           final Rect val$lastInEpicenterRect;
                           final View val$lastInEpicenterView;

                           {
                              this.this$0 = var1;
                              this.val$impl = var2;
                              this.val$lastInEpicenterView = var3;
                              this.val$lastInEpicenterRect = var4;
                           }

                           @Override
                           public void run() {
                              this.val$impl.getBoundsOnScreen(this.val$lastInEpicenterView, this.val$lastInEpicenterRect);
                           }
                        });
                        var6 = true;
                     }
                  }

                  var18.setSharedElementTargets(var24, var47, var66);
                  var61 = var64;
                  var18.scheduleRemoveTargets(var24, null, null, null, null, var24, var16);
                  var68 = var12;
                  var20 = var4;
                  var12.put(var4, true);
                  var59 = var5;
                  var12.put(var5, true);
                  var65 = var24;
               }
            } else {
               var61 = var64;
               var68 = var12;
               var59 = var13;
               var65 = var21;
            }

            var21 = (SharedElementCallback)var65;
            var13 = var59;
            var12 = var68;
            var64 = var61;
            var47 = var47;
         }
      }
   }

   void applyContainerChanges(SpecialEffectsController.Operation var1) {
      View var2 = var1.getFragment().mView;
      var1.getFinalState().applyState(var2);
   }

   void captureTransitioningViews(ArrayList<View> var1, View var2) {
      if (var2 instanceof ViewGroup) {
         ViewGroup var5 = (ViewGroup)var2;
         if (ViewGroupCompat.isTransitionGroup(var5)) {
            if (!var1.contains(var2)) {
               var1.add(var5);
            }
         } else {
            int var4 = var5.getChildCount();

            for (int var3 = 0; var3 < var4; var3++) {
               var2 = var5.getChildAt(var3);
               if (var2.getVisibility() == 0) {
                  this.captureTransitioningViews(var1, var2);
               }
            }
         }
      } else if (!var1.contains(var2)) {
         var1.add(var2);
      }
   }

   @Override
   void executeOperations(List<SpecialEffectsController.Operation> var1, boolean var2) {
      Iterator var8 = var1.iterator();
      SpecialEffectsController.Operation var6 = null;
      SpecialEffectsController.Operation var5 = null;

      while (var8.hasNext()) {
         SpecialEffectsController.Operation var7 = (SpecialEffectsController.Operation)var8.next();
         SpecialEffectsController.Operation.State var9 = SpecialEffectsController.Operation.State.from(var7.getFragment().mView);
         int var3 = <unrepresentable>.$SwitchMap$androidx$fragment$app$SpecialEffectsController$Operation$State[var7.getFinalState().ordinal()];
         if (var3 != 1 && var3 != 2 && var3 != 3) {
            if (var3 == 4 && var9 != SpecialEffectsController.Operation.State.VISIBLE) {
               var5 = var7;
            }
         } else if (var9 == SpecialEffectsController.Operation.State.VISIBLE && var6 == null) {
            var6 = var7;
         }
      }

      if (FragmentManager.isLoggingEnabled(2)) {
         StringBuilder var16 = new StringBuilder();
         var16.append("Executing operations from ");
         var16.append(var6);
         var16.append(" to ");
         var16.append(var5);
         Log.v("FragmentManager", var16.toString());
      }

      ArrayList var18 = new ArrayList();
      ArrayList var19 = new ArrayList();
      ArrayList var17 = new ArrayList(var1);

      for (SpecialEffectsController.Operation var12 : var1) {
         CancellationSignal var11 = new CancellationSignal();
         var12.markStartedSpecialEffect(var11);
         var18.add(new DefaultSpecialEffectsController.AnimationInfo(var12, var11, var2));
         var11 = new CancellationSignal();
         var12.markStartedSpecialEffect(var11);
         boolean var4 = false;
         if (var2 ? var12 == var6 : var12 == var5) {
            var4 = true;
         }

         var19.add(new DefaultSpecialEffectsController.TransitionInfo(var12, var11, var2, var4));
         var12.addCompletionListener(new Runnable(this, var17, var12) {
            final DefaultSpecialEffectsController this$0;
            final List val$awaitingContainerChanges;
            final SpecialEffectsController.Operation val$operation;

            {
               this.this$0 = var1;
               this.val$awaitingContainerChanges = var2;
               this.val$operation = var3;
            }

            @Override
            public void run() {
               if (this.val$awaitingContainerChanges.contains(this.val$operation)) {
                  this.val$awaitingContainerChanges.remove(this.val$operation);
                  this.this$0.applyContainerChanges(this.val$operation);
               }
            }
         });
      }

      Map var13 = this.startTransitions(var19, var17, var2, var6, var5);
      this.startAnimations(var18, var17, var13.containsValue(true), var13);
      Iterator var14 = var17.iterator();

      while (var14.hasNext()) {
         this.applyContainerChanges((SpecialEffectsController.Operation)var14.next());
      }

      var17.clear();
      if (FragmentManager.isLoggingEnabled(2)) {
         StringBuilder var15 = new StringBuilder();
         var15.append("Completed executing operations from ");
         var15.append(var6);
         var15.append(" to ");
         var15.append(var5);
         Log.v("FragmentManager", var15.toString());
      }
   }

   void findNamedViews(Map<String, View> var1, View var2) {
      String var5 = ViewCompat.getTransitionName(var2);
      if (var5 != null) {
         var1.put(var5, var2);
      }

      if (var2 instanceof ViewGroup) {
         ViewGroup var7 = (ViewGroup)var2;
         int var4 = var7.getChildCount();

         for (int var3 = 0; var3 < var4; var3++) {
            var2 = var7.getChildAt(var3);
            if (var2.getVisibility() == 0) {
               this.findNamedViews(var1, var2);
            }
         }
      }
   }

   void retainMatchingViews(ArrayMap<String, View> var1, Collection<String> var2) {
      Iterator var3 = var1.entrySet().iterator();

      while (var3.hasNext()) {
         if (!var2.contains(ViewCompat.getTransitionName((View)((Entry)var3.next()).getValue()))) {
            var3.remove();
         }
      }
   }

   private static class AnimationInfo extends DefaultSpecialEffectsController.SpecialEffectsInfo {
      private FragmentAnim.AnimationOrAnimator mAnimation;
      private boolean mIsPop;
      private boolean mLoadedAnim = false;

      AnimationInfo(SpecialEffectsController.Operation var1, CancellationSignal var2, boolean var3) {
         super(var1, var2);
         this.mIsPop = var3;
      }

      FragmentAnim.AnimationOrAnimator getAnimation(Context var1) {
         if (this.mLoadedAnim) {
            return this.mAnimation;
         } else {
            Fragment var3 = this.getOperation().getFragment();
            boolean var2;
            if (this.getOperation().getFinalState() == SpecialEffectsController.Operation.State.VISIBLE) {
               var2 = true;
            } else {
               var2 = false;
            }

            FragmentAnim.AnimationOrAnimator var4 = FragmentAnim.loadAnimation(var1, var3, var2, this.mIsPop);
            this.mAnimation = var4;
            this.mLoadedAnim = true;
            return var4;
         }
      }
   }

   private static class SpecialEffectsInfo {
      private final SpecialEffectsController.Operation mOperation;
      private final CancellationSignal mSignal;

      SpecialEffectsInfo(SpecialEffectsController.Operation var1, CancellationSignal var2) {
         this.mOperation = var1;
         this.mSignal = var2;
      }

      void completeSpecialEffect() {
         this.mOperation.completeSpecialEffect(this.mSignal);
      }

      SpecialEffectsController.Operation getOperation() {
         return this.mOperation;
      }

      CancellationSignal getSignal() {
         return this.mSignal;
      }

      boolean isVisibilityUnchanged() {
         SpecialEffectsController.Operation.State var2 = SpecialEffectsController.Operation.State.from(this.mOperation.getFragment().mView);
         SpecialEffectsController.Operation.State var3 = this.mOperation.getFinalState();
         boolean var1;
         if (var2 == var3 || var2 != SpecialEffectsController.Operation.State.VISIBLE && var3 != SpecialEffectsController.Operation.State.VISIBLE) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }
   }

   private static class TransitionInfo extends DefaultSpecialEffectsController.SpecialEffectsInfo {
      private final boolean mOverlapAllowed;
      private final Object mSharedElementTransition;
      private final Object mTransition;

      TransitionInfo(SpecialEffectsController.Operation var1, CancellationSignal var2, boolean var3, boolean var4) {
         super(var1, var2);
         if (var1.getFinalState() == SpecialEffectsController.Operation.State.VISIBLE) {
            Object var6;
            if (var3) {
               var6 = var1.getFragment().getReenterTransition();
            } else {
               var6 = var1.getFragment().getEnterTransition();
            }

            this.mTransition = var6;
            boolean var5;
            if (var3) {
               var5 = var1.getFragment().getAllowReturnTransitionOverlap();
            } else {
               var5 = var1.getFragment().getAllowEnterTransitionOverlap();
            }

            this.mOverlapAllowed = var5;
         } else {
            Object var7;
            if (var3) {
               var7 = var1.getFragment().getReturnTransition();
            } else {
               var7 = var1.getFragment().getExitTransition();
            }

            this.mTransition = var7;
            this.mOverlapAllowed = true;
         }

         if (var4) {
            if (var3) {
               this.mSharedElementTransition = var1.getFragment().getSharedElementReturnTransition();
            } else {
               this.mSharedElementTransition = var1.getFragment().getSharedElementEnterTransition();
            }
         } else {
            this.mSharedElementTransition = null;
         }
      }

      private FragmentTransitionImpl getHandlingImpl(Object var1) {
         if (var1 == null) {
            return null;
         } else if (FragmentTransition.PLATFORM_IMPL != null && FragmentTransition.PLATFORM_IMPL.canHandle(var1)) {
            return FragmentTransition.PLATFORM_IMPL;
         } else if (FragmentTransition.SUPPORT_IMPL != null && FragmentTransition.SUPPORT_IMPL.canHandle(var1)) {
            return FragmentTransition.SUPPORT_IMPL;
         } else {
            StringBuilder var2 = new StringBuilder();
            var2.append("Transition ");
            var2.append(var1);
            var2.append(" for fragment ");
            var2.append(this.getOperation().getFragment());
            var2.append(" is not a valid framework Transition or AndroidX Transition");
            throw new IllegalArgumentException(var2.toString());
         }
      }

      FragmentTransitionImpl getHandlingImpl() {
         FragmentTransitionImpl var2 = this.getHandlingImpl(this.mTransition);
         FragmentTransitionImpl var1 = this.getHandlingImpl(this.mSharedElementTransition);
         if (var2 != null && var1 != null && var2 != var1) {
            StringBuilder var3 = new StringBuilder();
            var3.append("Mixing framework transitions and AndroidX transitions is not allowed. Fragment ");
            var3.append(this.getOperation().getFragment());
            var3.append(" returned Transition ");
            var3.append(this.mTransition);
            var3.append(" which uses a different Transition  type than its shared element transition ");
            var3.append(this.mSharedElementTransition);
            throw new IllegalArgumentException(var3.toString());
         } else {
            if (var2 != null) {
               var1 = var2;
            }

            return var1;
         }
      }

      public Object getSharedElementTransition() {
         return this.mSharedElementTransition;
      }

      Object getTransition() {
         return this.mTransition;
      }

      public boolean hasSharedElementTransition() {
         boolean var1;
         if (this.mSharedElementTransition != null) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      boolean isOverlapAllowed() {
         return this.mOverlapAllowed;
      }
   }
}
