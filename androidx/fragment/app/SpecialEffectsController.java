package androidx.fragment.app;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.os.CancellationSignal;
import androidx.core.view.ViewCompat;
import androidx.fragment.R;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

abstract class SpecialEffectsController {
   private final ViewGroup mContainer;
   boolean mIsContainerPostponed;
   boolean mOperationDirectionIsPop;
   final ArrayList<SpecialEffectsController.Operation> mPendingOperations = new ArrayList<>();
   final ArrayList<SpecialEffectsController.Operation> mRunningOperations = new ArrayList<>();

   SpecialEffectsController(ViewGroup var1) {
      this.mOperationDirectionIsPop = false;
      this.mIsContainerPostponed = false;
      this.mContainer = var1;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void enqueue(SpecialEffectsController.Operation.State var1, SpecialEffectsController.Operation.LifecycleImpact var2, FragmentStateManager var3) {
      ArrayList var4 = this.mPendingOperations;
      synchronized (var4){} // $VF: monitorenter 

      Throwable var10000;
      label116: {
         SpecialEffectsController.Operation var5;
         CancellationSignal var6;
         try {
            var6 = new CancellationSignal();
            var5 = this.findPendingOperation(var3.getFragment());
         } catch (Throwable var26) {
            var10000 = var26;
            boolean var10001 = false;
            break label116;
         }

         if (var5 != null) {
            label110:
            try {
               var5.mergeWith(var1, var2);
               // $VF: monitorexit
               return;
            } catch (Throwable var24) {
               var10000 = var24;
               boolean var31 = false;
               break label110;
            }
         } else {
            label112:
            try {
               SpecialEffectsController.FragmentStateManagerOperation var30 = new SpecialEffectsController.FragmentStateManagerOperation(var1, var2, var3, var6);
               this.mPendingOperations.add(var30);
               Runnable var28 = new Runnable(this, var30) {
                  final SpecialEffectsController this$0;
                  final SpecialEffectsController.FragmentStateManagerOperation val$operation;

                  {
                     this.this$0 = var1;
                     this.val$operation = var2;
                  }

                  @Override
                  public void run() {
                     if (this.this$0.mPendingOperations.contains(this.val$operation)) {
                        this.val$operation.getFinalState().applyState(this.val$operation.getFragment().mView);
                     }
                  }
               };
               var30.addCompletionListener(var28);
               Runnable var29 = new Runnable(this, var30) {
                  final SpecialEffectsController this$0;
                  final SpecialEffectsController.FragmentStateManagerOperation val$operation;

                  {
                     this.this$0 = var1;
                     this.val$operation = var2;
                  }

                  @Override
                  public void run() {
                     this.this$0.mPendingOperations.remove(this.val$operation);
                     this.this$0.mRunningOperations.remove(this.val$operation);
                  }
               };
               var30.addCompletionListener(var29);
               // $VF: monitorexit
               return;
            } catch (Throwable var25) {
               var10000 = var25;
               boolean var32 = false;
               break label112;
            }
         }
      }

      while (true) {
         Throwable var27 = var10000;

         try {
            // $VF: monitorexit
            throw var27;
         } catch (Throwable var23) {
            var10000 = var23;
            boolean var33 = false;
            continue;
         }
      }
   }

   private SpecialEffectsController.Operation findPendingOperation(Fragment var1) {
      for (SpecialEffectsController.Operation var2 : this.mPendingOperations) {
         if (var2.getFragment().equals(var1) && !var2.isCanceled()) {
            return var2;
         }
      }

      return null;
   }

   private SpecialEffectsController.Operation findRunningOperation(Fragment var1) {
      for (SpecialEffectsController.Operation var3 : this.mRunningOperations) {
         if (var3.getFragment().equals(var1) && !var3.isCanceled()) {
            return var3;
         }
      }

      return null;
   }

   static SpecialEffectsController getOrCreateController(ViewGroup var0, FragmentManager var1) {
      return getOrCreateController(var0, var1.getSpecialEffectsControllerFactory());
   }

   static SpecialEffectsController getOrCreateController(ViewGroup var0, SpecialEffectsControllerFactory var1) {
      Object var2 = var0.getTag(R.id.special_effects_controller_view_tag);
      if (var2 instanceof SpecialEffectsController) {
         return (SpecialEffectsController)var2;
      } else {
         SpecialEffectsController var3 = var1.createController(var0);
         var0.setTag(R.id.special_effects_controller_view_tag, var3);
         return var3;
      }
   }

   private void updateFinalState() {
      for (SpecialEffectsController.Operation var1 : this.mPendingOperations) {
         if (var1.getLifecycleImpact() == SpecialEffectsController.Operation.LifecycleImpact.ADDING) {
            var1.mergeWith(
               SpecialEffectsController.Operation.State.from(var1.getFragment().requireView().getVisibility()),
               SpecialEffectsController.Operation.LifecycleImpact.NONE
            );
         }
      }
   }

   void enqueueAdd(SpecialEffectsController.Operation.State var1, FragmentStateManager var2) {
      if (FragmentManager.isLoggingEnabled(2)) {
         StringBuilder var3 = new StringBuilder();
         var3.append("SpecialEffectsController: Enqueuing add operation for fragment ");
         var3.append(var2.getFragment());
         Log.v("FragmentManager", var3.toString());
      }

      this.enqueue(var1, SpecialEffectsController.Operation.LifecycleImpact.ADDING, var2);
   }

   void enqueueHide(FragmentStateManager var1) {
      if (FragmentManager.isLoggingEnabled(2)) {
         StringBuilder var2 = new StringBuilder();
         var2.append("SpecialEffectsController: Enqueuing hide operation for fragment ");
         var2.append(var1.getFragment());
         Log.v("FragmentManager", var2.toString());
      }

      this.enqueue(SpecialEffectsController.Operation.State.GONE, SpecialEffectsController.Operation.LifecycleImpact.NONE, var1);
   }

   void enqueueRemove(FragmentStateManager var1) {
      if (FragmentManager.isLoggingEnabled(2)) {
         StringBuilder var2 = new StringBuilder();
         var2.append("SpecialEffectsController: Enqueuing remove operation for fragment ");
         var2.append(var1.getFragment());
         Log.v("FragmentManager", var2.toString());
      }

      this.enqueue(SpecialEffectsController.Operation.State.REMOVED, SpecialEffectsController.Operation.LifecycleImpact.REMOVING, var1);
   }

   void enqueueShow(FragmentStateManager var1) {
      if (FragmentManager.isLoggingEnabled(2)) {
         StringBuilder var2 = new StringBuilder();
         var2.append("SpecialEffectsController: Enqueuing show operation for fragment ");
         var2.append(var1.getFragment());
         Log.v("FragmentManager", var2.toString());
      }

      this.enqueue(SpecialEffectsController.Operation.State.VISIBLE, SpecialEffectsController.Operation.LifecycleImpact.NONE, var1);
   }

   abstract void executeOperations(List<SpecialEffectsController.Operation> var1, boolean var2);

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   void executePendingOperations() {
      if (!this.mIsContainerPostponed) {
         if (!ViewCompat.isAttachedToWindow(this.mContainer)) {
            this.forceCompleteAllOperations();
            this.mOperationDirectionIsPop = false;
         } else {
            ArrayList var1 = this.mPendingOperations;
            synchronized (var1){} // $VF: monitorenter 

            Throwable var10000;
            label726: {
               label718: {
                  Iterator var3;
                  try {
                     if (this.mPendingOperations.isEmpty()) {
                        break label718;
                     }

                     ArrayList var2 = new ArrayList<>(this.mRunningOperations);
                     this.mRunningOperations.clear();
                     var3 = var2.iterator();
                  } catch (Throwable var113) {
                     var10000 = var113;
                     boolean var10001 = false;
                     break label726;
                  }

                  while (true) {
                     SpecialEffectsController.Operation var4;
                     label728: {
                        try {
                           if (var3.hasNext()) {
                              var4 = (SpecialEffectsController.Operation)var3.next();
                              if (FragmentManager.isLoggingEnabled(2)) {
                                 StringBuilder var116 = new StringBuilder();
                                 var116.append("SpecialEffectsController: Cancelling operation ");
                                 var116.append(var4);
                                 Log.v("FragmentManager", var116.toString());
                              }
                              break label728;
                           }
                        } catch (Throwable var114) {
                           var10000 = var114;
                           boolean var119 = false;
                           break label726;
                        }

                        ArrayList var115;
                        try {
                           this.updateFinalState();
                           var115 = new ArrayList<>(this.mPendingOperations);
                           this.mPendingOperations.clear();
                           this.mRunningOperations.addAll(var115);
                           if (FragmentManager.isLoggingEnabled(2)) {
                              Log.v("FragmentManager", "SpecialEffectsController: Executing pending operations");
                           }
                        } catch (Throwable var112) {
                           var10000 = var112;
                           boolean var120 = false;
                           break label726;
                        }

                        try {
                           var3 = var115.iterator();
                        } catch (Throwable var109) {
                           var10000 = var109;
                           boolean var121 = false;
                           break label726;
                        }

                        while (true) {
                           try {
                              if (!var3.hasNext()) {
                                 break;
                              }

                              ((SpecialEffectsController.Operation)var3.next()).onStart();
                           } catch (Throwable var111) {
                              var10000 = var111;
                              boolean var122 = false;
                              break label726;
                           }
                        }

                        try {
                           this.executeOperations(var115, this.mOperationDirectionIsPop);
                           this.mOperationDirectionIsPop = false;
                           if (FragmentManager.isLoggingEnabled(2)) {
                              Log.v("FragmentManager", "SpecialEffectsController: Finished executing pending operations");
                           }
                           break;
                        } catch (Throwable var108) {
                           var10000 = var108;
                           boolean var123 = false;
                           break label726;
                        }
                     }

                     try {
                        var4.cancel();
                        if (!var4.isComplete()) {
                           this.mRunningOperations.add(var4);
                        }
                     } catch (Throwable var110) {
                        var10000 = var110;
                        boolean var124 = false;
                        break label726;
                     }
                  }
               }

               try {
                  // $VF: monitorexit
               } catch (Throwable var107) {
                  var10000 = var107;
                  boolean var125 = false;
                  break label726;
               }

               label680:
               try {
                  return;
               } catch (Throwable var106) {
                  var10000 = var106;
                  boolean var126 = false;
                  break label680;
               }
            }

            while (true) {
               Throwable var117 = var10000;

               try {
                  // $VF: monitorexit
                  throw var117;
               } catch (Throwable var105) {
                  var10000 = var105;
                  boolean var127 = false;
                  continue;
               }
            }
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   void forceCompleteAllOperations() {
      if (FragmentManager.isLoggingEnabled(2)) {
         Log.v("FragmentManager", "SpecialEffectsController: Forcing all operations to complete");
      }

      boolean var1 = ViewCompat.isAttachedToWindow(this.mContainer);
      ArrayList var3 = this.mPendingOperations;
      synchronized (var3){} // $VF: monitorenter 

      Throwable var10000;
      label1174: {
         Iterator var2;
         try {
            this.updateFinalState();
            var2 = this.mPendingOperations.iterator();
         } catch (Throwable var215) {
            var10000 = var215;
            boolean var10001 = false;
            break label1174;
         }

         label1173:
         while (true) {
            try {
               if (var2.hasNext()) {
                  ((SpecialEffectsController.Operation)var2.next()).onStart();
                  continue;
               }
            } catch (Throwable var216) {
               var10000 = var216;
               boolean var227 = false;
               break;
            }

            Iterator var5;
            try {
               ArrayList var217 = new ArrayList<>(this.mRunningOperations);
               var5 = var217.iterator();
            } catch (Throwable var213) {
               var10000 = var213;
               boolean var228 = false;
               break;
            }

            while (true) {
               SpecialEffectsController.Operation var6;
               label1182: {
                  StringBuilder var4;
                  try {
                     if (!var5.hasNext()) {
                        break;
                     }

                     var6 = (SpecialEffectsController.Operation)var5.next();
                     if (!FragmentManager.isLoggingEnabled(2)) {
                        break label1182;
                     }

                     var4 = new StringBuilder();
                     var4.append("SpecialEffectsController: ");
                  } catch (Throwable var214) {
                     var10000 = var214;
                     boolean var229 = false;
                     break label1173;
                  }

                  String var218;
                  if (var1) {
                     var218 = "";
                  } else {
                     try {
                        StringBuilder var219 = new StringBuilder();
                        var219.append("Container ");
                        var219.append(this.mContainer);
                        var219.append(" is not attached to window. ");
                        var218 = var219.toString();
                     } catch (Throwable var212) {
                        var10000 = var212;
                        boolean var230 = false;
                        break label1173;
                     }
                  }

                  try {
                     var4.append(var218);
                     var4.append("Cancelling running operation ");
                     var4.append(var6);
                     Log.v("FragmentManager", var4.toString());
                  } catch (Throwable var211) {
                     var10000 = var211;
                     boolean var231 = false;
                     break label1173;
                  }
               }

               try {
                  var6.cancel();
               } catch (Throwable var210) {
                  var10000 = var210;
                  boolean var232 = false;
                  break label1173;
               }
            }

            Iterator var224;
            try {
               ArrayList var220 = new ArrayList<>(this.mPendingOperations);
               var224 = var220.iterator();
            } catch (Throwable var208) {
               var10000 = var208;
               boolean var233 = false;
               break;
            }

            while (true) {
               SpecialEffectsController.Operation var226;
               label1185: {
                  try {
                     if (!var224.hasNext()) {
                        break;
                     }

                     var226 = (SpecialEffectsController.Operation)var224.next();
                     if (!FragmentManager.isLoggingEnabled(2)) {
                        break label1185;
                     }

                     var225 = new StringBuilder();
                     var225.append("SpecialEffectsController: ");
                  } catch (Throwable var209) {
                     var10000 = var209;
                     boolean var234 = false;
                     break label1173;
                  }

                  String var221;
                  if (var1) {
                     var221 = "";
                  } else {
                     try {
                        StringBuilder var222 = new StringBuilder();
                        var222.append("Container ");
                        var222.append(this.mContainer);
                        var222.append(" is not attached to window. ");
                        var221 = var222.toString();
                     } catch (Throwable var207) {
                        var10000 = var207;
                        boolean var235 = false;
                        break label1173;
                     }
                  }

                  try {
                     var225.append(var221);
                     var225.append("Cancelling pending operation ");
                     var225.append(var226);
                     Log.v("FragmentManager", var225.toString());
                  } catch (Throwable var206) {
                     var10000 = var206;
                     boolean var236 = false;
                     break label1173;
                  }
               }

               try {
                  var226.cancel();
               } catch (Throwable var205) {
                  var10000 = var205;
                  boolean var237 = false;
                  break label1173;
               }
            }

            try {
               // $VF: monitorexit
               return;
            } catch (Throwable var204) {
               var10000 = var204;
               boolean var238 = false;
               break;
            }
         }
      }

      while (true) {
         Throwable var223 = var10000;

         try {
            // $VF: monitorexit
            throw var223;
         } catch (Throwable var203) {
            var10000 = var203;
            boolean var239 = false;
            continue;
         }
      }
   }

   void forcePostponedExecutePendingOperations() {
      if (this.mIsContainerPostponed) {
         if (FragmentManager.isLoggingEnabled(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Forcing postponed operations");
         }

         this.mIsContainerPostponed = false;
         this.executePendingOperations();
      }
   }

   SpecialEffectsController.Operation.LifecycleImpact getAwaitingCompletionLifecycleImpact(FragmentStateManager var1) {
      SpecialEffectsController.Operation var2 = this.findPendingOperation(var1.getFragment());
      SpecialEffectsController.Operation.LifecycleImpact var4;
      if (var2 != null) {
         var4 = var2.getLifecycleImpact();
      } else {
         var4 = null;
      }

      SpecialEffectsController.Operation var3 = this.findRunningOperation(var1.getFragment());
      return var3 == null || var4 != null && var4 != SpecialEffectsController.Operation.LifecycleImpact.NONE ? var4 : var3.getLifecycleImpact();
   }

   public ViewGroup getContainer() {
      return this.mContainer;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // $VF: Could not properly define all variable types!
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   void markPostponedState() {
      ArrayList var2 = this.mPendingOperations;
      synchronized (var2){} // $VF: monitorenter 

      Throwable var10000;
      label164: {
         int var1;
         try {
            this.updateFinalState();
            this.mIsContainerPostponed = false;
            var1 = this.mPendingOperations.size() - 1;
         } catch (Throwable var23) {
            var10000 = var23;
            boolean var10001 = false;
            break label164;
         }

         while (var1 >= 0) {
            label159: {
               try {
                  SpecialEffectsController.Operation var3 = this.mPendingOperations.get(var1);
                  SpecialEffectsController.Operation.State var4 = SpecialEffectsController.Operation.State.from(var3.getFragment().mView);
                  if (var3.getFinalState() == SpecialEffectsController.Operation.State.VISIBLE && var4 != SpecialEffectsController.Operation.State.VISIBLE) {
                     this.mIsContainerPostponed = var3.getFragment().isPostponed();
                     break label159;
                  }
               } catch (Throwable var24) {
                  var10000 = var24;
                  boolean var26 = false;
                  break;
               }

               var1--;
            }

            try {
               // $VF: monitorexit
               return;
            } catch (Throwable var22) {
               var10000 = var22;
               boolean var27 = false;
               break;
            }
         }
      }

      while (true) {
         <unknown> var25 = (<unknown>)var10000;

         try {
            // $VF: monitorexit
            throw var25;
         } catch (Throwable var21) {
            var10000 = var21;
            boolean var28 = false;
            continue;
         }
      }
   }

   void updateOperationDirection(boolean var1) {
      this.mOperationDirectionIsPop = var1;
   }

   private static class FragmentStateManagerOperation extends SpecialEffectsController.Operation {
      private final FragmentStateManager mFragmentStateManager;

      FragmentStateManagerOperation(
         SpecialEffectsController.Operation.State var1,
         SpecialEffectsController.Operation.LifecycleImpact var2,
         FragmentStateManager var3,
         CancellationSignal var4
      ) {
         super(var1, var2, var3.getFragment(), var4);
         this.mFragmentStateManager = var3;
      }

      @Override
      public void complete() {
         super.complete();
         this.mFragmentStateManager.moveToExpectedState();
      }

      @Override
      void onStart() {
         if (this.getLifecycleImpact() == SpecialEffectsController.Operation.LifecycleImpact.ADDING) {
            Fragment var1 = this.mFragmentStateManager.getFragment();
            View var3 = var1.mView.findFocus();
            if (var3 != null) {
               var1.setFocusedView(var3);
               if (FragmentManager.isLoggingEnabled(2)) {
                  StringBuilder var2 = new StringBuilder();
                  var2.append("requestFocus: Saved focused view ");
                  var2.append(var3);
                  var2.append(" for Fragment ");
                  var2.append(var1);
                  Log.v("FragmentManager", var2.toString());
               }
            }

            View var5 = this.getFragment().requireView();
            if (var5.getParent() == null) {
               this.mFragmentStateManager.addViewToContainer();
               var5.setAlpha(0.0F);
            }

            if (var5.getAlpha() == 0.0F && var5.getVisibility() == 0) {
               var5.setVisibility(4);
            }

            var5.setAlpha(var1.getPostOnViewCreatedAlpha());
         } else if (this.getLifecycleImpact() == SpecialEffectsController.Operation.LifecycleImpact.REMOVING) {
            Fragment var4 = this.mFragmentStateManager.getFragment();
            View var7 = var4.requireView();
            if (FragmentManager.isLoggingEnabled(2)) {
               StringBuilder var6 = new StringBuilder();
               var6.append("Clearing focus ");
               var6.append(var7.findFocus());
               var6.append(" on view ");
               var6.append(var7);
               var6.append(" for Fragment ");
               var6.append(var4);
               Log.v("FragmentManager", var6.toString());
            }

            var7.clearFocus();
         }
      }
   }

   static class Operation {
      private final List<Runnable> mCompletionListeners = new ArrayList<>();
      private SpecialEffectsController.Operation.State mFinalState;
      private final Fragment mFragment;
      private boolean mIsCanceled;
      private boolean mIsComplete;
      private SpecialEffectsController.Operation.LifecycleImpact mLifecycleImpact;
      private final HashSet<CancellationSignal> mSpecialEffectsSignals = new HashSet<>();

      Operation(SpecialEffectsController.Operation.State var1, SpecialEffectsController.Operation.LifecycleImpact var2, Fragment var3, CancellationSignal var4) {
         this.mIsCanceled = false;
         this.mIsComplete = false;
         this.mFinalState = var1;
         this.mLifecycleImpact = var2;
         this.mFragment = var3;
         var4.setOnCancelListener(new CancellationSignal.OnCancelListener(this) {
            final SpecialEffectsController.Operation this$0;

            {
               this.this$0 = var1;
            }

            @Override
            public void onCancel() {
               this.this$0.cancel();
            }
         });
      }

      final void addCompletionListener(Runnable var1) {
         this.mCompletionListeners.add(var1);
      }

      final void cancel() {
         if (!this.isCanceled()) {
            this.mIsCanceled = true;
            if (this.mSpecialEffectsSignals.isEmpty()) {
               this.complete();
            } else {
               Iterator var1 = new ArrayList<>(this.mSpecialEffectsSignals).iterator();

               while (var1.hasNext()) {
                  ((CancellationSignal)var1.next()).cancel();
               }
            }
         }
      }

      public void complete() {
         if (!this.mIsComplete) {
            if (FragmentManager.isLoggingEnabled(2)) {
               StringBuilder var1 = new StringBuilder();
               var1.append("SpecialEffectsController: ");
               var1.append(this);
               var1.append(" has called complete.");
               Log.v("FragmentManager", var1.toString());
            }

            this.mIsComplete = true;
            Iterator var2 = this.mCompletionListeners.iterator();

            while (var2.hasNext()) {
               ((Runnable)var2.next()).run();
            }
         }
      }

      public final void completeSpecialEffect(CancellationSignal var1) {
         if (this.mSpecialEffectsSignals.remove(var1) && this.mSpecialEffectsSignals.isEmpty()) {
            this.complete();
         }
      }

      public SpecialEffectsController.Operation.State getFinalState() {
         return this.mFinalState;
      }

      public final Fragment getFragment() {
         return this.mFragment;
      }

      SpecialEffectsController.Operation.LifecycleImpact getLifecycleImpact() {
         return this.mLifecycleImpact;
      }

      final boolean isCanceled() {
         return this.mIsCanceled;
      }

      final boolean isComplete() {
         return this.mIsComplete;
      }

      public final void markStartedSpecialEffect(CancellationSignal var1) {
         this.onStart();
         this.mSpecialEffectsSignals.add(var1);
      }

      final void mergeWith(SpecialEffectsController.Operation.State var1, SpecialEffectsController.Operation.LifecycleImpact var2) {
         int var3 = <unrepresentable>.$SwitchMap$androidx$fragment$app$SpecialEffectsController$Operation$LifecycleImpact[var2.ordinal()];
         if (var3 != 1) {
            if (var3 != 2) {
               if (var3 == 3 && this.mFinalState != SpecialEffectsController.Operation.State.REMOVED) {
                  if (FragmentManager.isLoggingEnabled(2)) {
                     StringBuilder var6 = new StringBuilder();
                     var6.append("SpecialEffectsController: For fragment ");
                     var6.append(this.mFragment);
                     var6.append(" mFinalState = ");
                     var6.append(this.mFinalState);
                     var6.append(" -> ");
                     var6.append(var1);
                     var6.append(". ");
                     Log.v("FragmentManager", var6.toString());
                  }

                  this.mFinalState = var1;
               }
            } else {
               if (FragmentManager.isLoggingEnabled(2)) {
                  StringBuilder var4 = new StringBuilder();
                  var4.append("SpecialEffectsController: For fragment ");
                  var4.append(this.mFragment);
                  var4.append(" mFinalState = ");
                  var4.append(this.mFinalState);
                  var4.append(" -> REMOVED. mLifecycleImpact  = ");
                  var4.append(this.mLifecycleImpact);
                  var4.append(" to REMOVING.");
                  Log.v("FragmentManager", var4.toString());
               }

               this.mFinalState = SpecialEffectsController.Operation.State.REMOVED;
               this.mLifecycleImpact = SpecialEffectsController.Operation.LifecycleImpact.REMOVING;
            }
         } else if (this.mFinalState == SpecialEffectsController.Operation.State.REMOVED) {
            if (FragmentManager.isLoggingEnabled(2)) {
               StringBuilder var5 = new StringBuilder();
               var5.append("SpecialEffectsController: For fragment ");
               var5.append(this.mFragment);
               var5.append(" mFinalState = REMOVED -> VISIBLE. mLifecycleImpact = ");
               var5.append(this.mLifecycleImpact);
               var5.append(" to ADDING.");
               Log.v("FragmentManager", var5.toString());
            }

            this.mFinalState = SpecialEffectsController.Operation.State.VISIBLE;
            this.mLifecycleImpact = SpecialEffectsController.Operation.LifecycleImpact.ADDING;
         }
      }

      void onStart() {
      }

      @Override
      public String toString() {
         StringBuilder var1 = new StringBuilder();
         var1.append("Operation ");
         var1.append("{");
         var1.append(Integer.toHexString(System.identityHashCode(this)));
         var1.append("} ");
         var1.append("{");
         var1.append("mFinalState = ");
         var1.append(this.mFinalState);
         var1.append("} ");
         var1.append("{");
         var1.append("mLifecycleImpact = ");
         var1.append(this.mLifecycleImpact);
         var1.append("} ");
         var1.append("{");
         var1.append("mFragment = ");
         var1.append(this.mFragment);
         var1.append("}");
         return var1.toString();
      }

      static enum LifecycleImpact {
         ADDING,
         NONE,
         REMOVING;
         private static final SpecialEffectsController.Operation.LifecycleImpact[] $VALUES;

         // $VF: Failed to inline enum fields
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         static {
            SpecialEffectsController.Operation.LifecycleImpact var1 = new SpecialEffectsController.Operation.LifecycleImpact();
            NONE = var1;
            SpecialEffectsController.Operation.LifecycleImpact var2 = new SpecialEffectsController.Operation.LifecycleImpact();
            ADDING = var2;
            SpecialEffectsController.Operation.LifecycleImpact var0 = new SpecialEffectsController.Operation.LifecycleImpact();
            REMOVING = var0;
            $VALUES = new SpecialEffectsController.Operation.LifecycleImpact[]{var1, var2, var0};
         }
      }

      static enum State {
         GONE,
         INVISIBLE,
         REMOVED,
         VISIBLE;
         private static final SpecialEffectsController.Operation.State[] $VALUES;

         // $VF: Failed to inline enum fields
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         static {
            SpecialEffectsController.Operation.State var1 = new SpecialEffectsController.Operation.State();
            REMOVED = var1;
            SpecialEffectsController.Operation.State var2 = new SpecialEffectsController.Operation.State();
            VISIBLE = var2;
            SpecialEffectsController.Operation.State var3 = new SpecialEffectsController.Operation.State();
            GONE = var3;
            SpecialEffectsController.Operation.State var0 = new SpecialEffectsController.Operation.State();
            INVISIBLE = var0;
            $VALUES = new SpecialEffectsController.Operation.State[]{var1, var2, var3, var0};
         }

         static SpecialEffectsController.Operation.State from(int var0) {
            if (var0 != 0) {
               if (var0 != 4) {
                  if (var0 == 8) {
                     return GONE;
                  } else {
                     StringBuilder var1 = new StringBuilder();
                     var1.append("Unknown visibility ");
                     var1.append(var0);
                     throw new IllegalArgumentException(var1.toString());
                  }
               } else {
                  return INVISIBLE;
               }
            } else {
               return VISIBLE;
            }
         }

         static SpecialEffectsController.Operation.State from(View var0) {
            return var0.getAlpha() == 0.0F && var0.getVisibility() == 0 ? INVISIBLE : from(var0.getVisibility());
         }

         void applyState(View var1) {
            int var2 = <unrepresentable>.$SwitchMap$androidx$fragment$app$SpecialEffectsController$Operation$State[this.ordinal()];
            if (var2 != 1) {
               if (var2 != 2) {
                  if (var2 != 3) {
                     if (var2 == 4) {
                        if (FragmentManager.isLoggingEnabled(2)) {
                           StringBuilder var3 = new StringBuilder();
                           var3.append("SpecialEffectsController: Setting view ");
                           var3.append(var1);
                           var3.append(" to INVISIBLE");
                           Log.v("FragmentManager", var3.toString());
                        }

                        var1.setVisibility(4);
                     }
                  } else {
                     if (FragmentManager.isLoggingEnabled(2)) {
                        StringBuilder var5 = new StringBuilder();
                        var5.append("SpecialEffectsController: Setting view ");
                        var5.append(var1);
                        var5.append(" to GONE");
                        Log.v("FragmentManager", var5.toString());
                     }

                     var1.setVisibility(8);
                  }
               } else {
                  if (FragmentManager.isLoggingEnabled(2)) {
                     StringBuilder var6 = new StringBuilder();
                     var6.append("SpecialEffectsController: Setting view ");
                     var6.append(var1);
                     var6.append(" to VISIBLE");
                     Log.v("FragmentManager", var6.toString());
                  }

                  var1.setVisibility(0);
               }
            } else {
               ViewGroup var4 = (ViewGroup)var1.getParent();
               if (var4 != null) {
                  if (FragmentManager.isLoggingEnabled(2)) {
                     StringBuilder var7 = new StringBuilder();
                     var7.append("SpecialEffectsController: Removing view ");
                     var7.append(var1);
                     var7.append(" from container ");
                     var7.append(var4);
                     Log.v("FragmentManager", var7.toString());
                  }

                  var4.removeView(var1);
               }
            }
         }
      }
   }
}
