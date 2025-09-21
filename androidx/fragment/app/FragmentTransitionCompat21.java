package androidx.fragment.app;

import android.graphics.Rect;
import android.transition.Transition;
import android.transition.TransitionManager;
import android.transition.TransitionSet;
import android.transition.Transition.EpicenterCallback;
import android.transition.Transition.TransitionListener;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.os.CancellationSignal;
import java.util.ArrayList;
import java.util.List;

class FragmentTransitionCompat21 extends FragmentTransitionImpl {
   private static boolean hasSimpleTarget(Transition var0) {
      boolean var1;
      if (isNullOrEmpty(var0.getTargetIds()) && isNullOrEmpty(var0.getTargetNames()) && isNullOrEmpty(var0.getTargetTypes())) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   @Override
   public void addTarget(Object var1, View var2) {
      if (var1 != null) {
         ((Transition)var1).addTarget(var2);
      }
   }

   @Override
   public void addTargets(Object var1, ArrayList<View> var2) {
      var1 = var1;
      if (var1 != null) {
         boolean var6 = var1 instanceof TransitionSet;
         int var3 = 0;
         byte var4 = 0;
         if (var6) {
            TransitionSet var8 = (TransitionSet)var1;
            int var5 = var8.getTransitionCount();

            for (int var9 = var4; var9 < var5; var9++) {
               this.addTargets(var8.getTransitionAt(var9), var2);
            }
         } else if (!hasSimpleTarget(var1) && isNullOrEmpty(var1.getTargets())) {
            for (int var10 = var2.size(); var3 < var10; var3++) {
               var1.addTarget((View)var2.get(var3));
            }
         }
      }
   }

   @Override
   public void beginDelayedTransition(ViewGroup var1, Object var2) {
      TransitionManager.beginDelayedTransition(var1, (Transition)var2);
   }

   @Override
   public boolean canHandle(Object var1) {
      return var1 instanceof Transition;
   }

   @Override
   public Object cloneTransition(Object var1) {
      if (var1 != null) {
         var1 = var1.clone();
      } else {
         var1 = null;
      }

      return var1;
   }

   @Override
   public Object mergeTransitionsInSequence(Object var1, Object var2, Object var3) {
      var1 = (Transition)var1;
      var2 = var2;
      var3 = var3;
      if (var1 != null && var2 != null) {
         var1 = new TransitionSet().addTransition((Transition)var1).addTransition(var2).setOrdering(1);
      } else if (var1 == null) {
         if (var2 != null) {
            var1 = var2;
         } else {
            var1 = null;
         }
      }

      if (var3 != null) {
         TransitionSet var6 = new TransitionSet();
         if (var1 != null) {
            var6.addTransition((Transition)var1);
         }

         var6.addTransition(var3);
         return var6;
      } else {
         return var1;
      }
   }

   @Override
   public Object mergeTransitionsTogether(Object var1, Object var2, Object var3) {
      TransitionSet var4 = new TransitionSet();
      if (var1 != null) {
         var4.addTransition((Transition)var1);
      }

      if (var2 != null) {
         var4.addTransition((Transition)var2);
      }

      if (var3 != null) {
         var4.addTransition((Transition)var3);
      }

      return var4;
   }

   @Override
   public void removeTarget(Object var1, View var2) {
      if (var1 != null) {
         ((Transition)var1).removeTarget(var2);
      }
   }

   @Override
   public void replaceTargets(Object var1, ArrayList<View> var2, ArrayList<View> var3) {
      var1 = var1;
      boolean var6 = var1 instanceof TransitionSet;
      int var5 = 0;
      int var4 = 0;
      if (var6) {
         TransitionSet var9 = (TransitionSet)var1;

         for (int var12 = var9.getTransitionCount(); var4 < var12; var4++) {
            this.replaceTargets(var9.getTransitionAt(var4), var2, var3);
         }
      } else if (!hasSimpleTarget(var1)) {
         List var7 = var1.getTargets();
         if (var7 != null && var7.size() == var2.size() && var7.containsAll(var2)) {
            if (var3 == null) {
               var4 = 0;
            } else {
               var4 = var3.size();
            }

            while (var5 < var4) {
               var1.addTarget((View)var3.get(var5));
               var5++;
            }

            for (int var11 = var2.size() - 1; var11 >= 0; var11--) {
               var1.removeTarget((View)var2.get(var11));
            }
         }
      }
   }

   @Override
   public void scheduleHideFragmentView(Object var1, View var2, ArrayList<View> var3) {
      ((Transition)var1).addListener(new TransitionListener(this, var2, var3) {
         final FragmentTransitionCompat21 this$0;
         final ArrayList val$exitingViews;
         final View val$fragmentView;

         {
            this.this$0 = var1;
            this.val$fragmentView = var2;
            this.val$exitingViews = var3;
         }

         public void onTransitionCancel(Transition var1) {
         }

         public void onTransitionEnd(Transition var1) {
            FragmentTransitionCompat21.Api19Impl.removeListener(var1, this);
            this.val$fragmentView.setVisibility(8);
            int var3 = this.val$exitingViews.size();

            for (int var2 = 0; var2 < var3; var2++) {
               ((View)this.val$exitingViews.get(var2)).setVisibility(0);
            }
         }

         public void onTransitionPause(Transition var1) {
         }

         public void onTransitionResume(Transition var1) {
         }

         public void onTransitionStart(Transition var1) {
            FragmentTransitionCompat21.Api19Impl.removeListener(var1, this);
            FragmentTransitionCompat21.Api19Impl.addListener(var1, this);
         }
      });
   }

   @Override
   public void scheduleRemoveTargets(Object var1, Object var2, ArrayList<View> var3, Object var4, ArrayList<View> var5, Object var6, ArrayList<View> var7) {
      ((Transition)var1).addListener(new TransitionListener(this, var2, var3, var4, var5, var6, var7) {
         final FragmentTransitionCompat21 this$0;
         final Object val$enterTransition;
         final ArrayList val$enteringViews;
         final Object val$exitTransition;
         final ArrayList val$exitingViews;
         final Object val$sharedElementTransition;
         final ArrayList val$sharedElementsIn;

         {
            this.this$0 = var1;
            this.val$enterTransition = var2;
            this.val$enteringViews = var3;
            this.val$exitTransition = var4;
            this.val$exitingViews = var5;
            this.val$sharedElementTransition = var6;
            this.val$sharedElementsIn = var7;
         }

         public void onTransitionCancel(Transition var1) {
         }

         public void onTransitionEnd(Transition var1) {
            FragmentTransitionCompat21.Api19Impl.removeListener(var1, this);
         }

         public void onTransitionPause(Transition var1) {
         }

         public void onTransitionResume(Transition var1) {
         }

         public void onTransitionStart(Transition var1) {
            Object var2 = this.val$enterTransition;
            if (var2 != null) {
               this.this$0.replaceTargets(var2, this.val$enteringViews, null);
            }

            var2 = this.val$exitTransition;
            if (var2 != null) {
               this.this$0.replaceTargets(var2, this.val$exitingViews, null);
            }

            var2 = this.val$sharedElementTransition;
            if (var2 != null) {
               this.this$0.replaceTargets(var2, this.val$sharedElementsIn, null);
            }
         }
      });
   }

   @Override
   public void setEpicenter(Object var1, Rect var2) {
      if (var1 != null) {
         ((Transition)var1).setEpicenterCallback(new EpicenterCallback(this, var2) {
            final FragmentTransitionCompat21 this$0;
            final Rect val$epicenter;

            {
               this.this$0 = var1;
               this.val$epicenter = var2;
            }

            public Rect onGetEpicenter(Transition var1) {
               Rect var2 = this.val$epicenter;
               return var2 != null && !var2.isEmpty() ? this.val$epicenter : null;
            }
         });
      }
   }

   @Override
   public void setEpicenter(Object var1, View var2) {
      if (var2 != null) {
         var1 = var1;
         Rect var3 = new Rect();
         this.getBoundsOnScreen(var2, var3);
         var1.setEpicenterCallback(new EpicenterCallback(this, var3) {
            final FragmentTransitionCompat21 this$0;
            final Rect val$epicenter;

            {
               this.this$0 = var1;
               this.val$epicenter = var2;
            }

            public Rect onGetEpicenter(Transition var1) {
               return this.val$epicenter;
            }
         });
      }
   }

   @Override
   public void setListenerForTransitionEnd(Fragment var1, Object var2, CancellationSignal var3, Runnable var4) {
      ((Transition)var2).addListener(new TransitionListener(this, var4) {
         final FragmentTransitionCompat21 this$0;
         final Runnable val$transitionCompleteRunnable;

         {
            this.this$0 = var1;
            this.val$transitionCompleteRunnable = var2;
         }

         public void onTransitionCancel(Transition var1) {
         }

         public void onTransitionEnd(Transition var1) {
            this.val$transitionCompleteRunnable.run();
         }

         public void onTransitionPause(Transition var1) {
         }

         public void onTransitionResume(Transition var1) {
         }

         public void onTransitionStart(Transition var1) {
         }
      });
   }

   @Override
   public void setSharedElementTargets(Object var1, View var2, ArrayList<View> var3) {
      var1 = var1;
      List var6 = var1.getTargets();
      var6.clear();
      int var5 = var3.size();

      for (int var4 = 0; var4 < var5; var4++) {
         bfsAddViewChildren(var6, (View)var3.get(var4));
      }

      var6.add(var2);
      var3.add(var2);
      this.addTargets(var1, var3);
   }

   @Override
   public void swapSharedElementTargets(Object var1, ArrayList<View> var2, ArrayList<View> var3) {
      var1 = var1;
      if (var1 != null) {
         var1.getTargets().clear();
         var1.getTargets().addAll(var3);
         this.replaceTargets(var1, var2, var3);
      }
   }

   @Override
   public Object wrapTransitionInSet(Object var1) {
      if (var1 == null) {
         return null;
      } else {
         TransitionSet var2 = new TransitionSet();
         var2.addTransition((Transition)var1);
         return var2;
      }
   }

   static class Api19Impl {
      private Api19Impl() {
      }

      static void addListener(Transition var0, TransitionListener var1) {
         var0.addListener(var1);
      }

      static void removeListener(Transition var0, TransitionListener var1) {
         var0.removeListener(var1);
      }
   }
}
