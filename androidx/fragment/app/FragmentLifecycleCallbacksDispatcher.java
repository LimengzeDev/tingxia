package androidx.fragment.app;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import java.util.concurrent.CopyOnWriteArrayList;

class FragmentLifecycleCallbacksDispatcher {
   private final FragmentManager mFragmentManager;
   private final CopyOnWriteArrayList<FragmentLifecycleCallbacksDispatcher.FragmentLifecycleCallbacksHolder> mLifecycleCallbacks = new CopyOnWriteArrayList<>();

   FragmentLifecycleCallbacksDispatcher(FragmentManager var1) {
      this.mFragmentManager = var1;
   }

   void dispatchOnFragmentActivityCreated(Fragment var1, Bundle var2, boolean var3) {
      Fragment var4 = this.mFragmentManager.getParent();
      if (var4 != null) {
         var4.getParentFragmentManager().getLifecycleCallbacksDispatcher().dispatchOnFragmentActivityCreated(var1, var2, true);
      }

      for (FragmentLifecycleCallbacksDispatcher.FragmentLifecycleCallbacksHolder var6 : this.mLifecycleCallbacks) {
         if (!var3 || var6.mRecursive) {
            var6.mCallback.onFragmentActivityCreated(this.mFragmentManager, var1, var2);
         }
      }
   }

   void dispatchOnFragmentAttached(Fragment var1, boolean var2) {
      Context var3 = this.mFragmentManager.getHost().getContext();
      Fragment var4 = this.mFragmentManager.getParent();
      if (var4 != null) {
         var4.getParentFragmentManager().getLifecycleCallbacksDispatcher().dispatchOnFragmentAttached(var1, true);
      }

      for (FragmentLifecycleCallbacksDispatcher.FragmentLifecycleCallbacksHolder var6 : this.mLifecycleCallbacks) {
         if (!var2 || var6.mRecursive) {
            var6.mCallback.onFragmentAttached(this.mFragmentManager, var1, var3);
         }
      }
   }

   void dispatchOnFragmentCreated(Fragment var1, Bundle var2, boolean var3) {
      Fragment var4 = this.mFragmentManager.getParent();
      if (var4 != null) {
         var4.getParentFragmentManager().getLifecycleCallbacksDispatcher().dispatchOnFragmentCreated(var1, var2, true);
      }

      for (FragmentLifecycleCallbacksDispatcher.FragmentLifecycleCallbacksHolder var5 : this.mLifecycleCallbacks) {
         if (!var3 || var5.mRecursive) {
            var5.mCallback.onFragmentCreated(this.mFragmentManager, var1, var2);
         }
      }
   }

   void dispatchOnFragmentDestroyed(Fragment var1, boolean var2) {
      Fragment var3 = this.mFragmentManager.getParent();
      if (var3 != null) {
         var3.getParentFragmentManager().getLifecycleCallbacksDispatcher().dispatchOnFragmentDestroyed(var1, true);
      }

      for (FragmentLifecycleCallbacksDispatcher.FragmentLifecycleCallbacksHolder var4 : this.mLifecycleCallbacks) {
         if (!var2 || var4.mRecursive) {
            var4.mCallback.onFragmentDestroyed(this.mFragmentManager, var1);
         }
      }
   }

   void dispatchOnFragmentDetached(Fragment var1, boolean var2) {
      Fragment var3 = this.mFragmentManager.getParent();
      if (var3 != null) {
         var3.getParentFragmentManager().getLifecycleCallbacksDispatcher().dispatchOnFragmentDetached(var1, true);
      }

      for (FragmentLifecycleCallbacksDispatcher.FragmentLifecycleCallbacksHolder var4 : this.mLifecycleCallbacks) {
         if (!var2 || var4.mRecursive) {
            var4.mCallback.onFragmentDetached(this.mFragmentManager, var1);
         }
      }
   }

   void dispatchOnFragmentPaused(Fragment var1, boolean var2) {
      Fragment var3 = this.mFragmentManager.getParent();
      if (var3 != null) {
         var3.getParentFragmentManager().getLifecycleCallbacksDispatcher().dispatchOnFragmentPaused(var1, true);
      }

      for (FragmentLifecycleCallbacksDispatcher.FragmentLifecycleCallbacksHolder var4 : this.mLifecycleCallbacks) {
         if (!var2 || var4.mRecursive) {
            var4.mCallback.onFragmentPaused(this.mFragmentManager, var1);
         }
      }
   }

   void dispatchOnFragmentPreAttached(Fragment var1, boolean var2) {
      Context var3 = this.mFragmentManager.getHost().getContext();
      Fragment var4 = this.mFragmentManager.getParent();
      if (var4 != null) {
         var4.getParentFragmentManager().getLifecycleCallbacksDispatcher().dispatchOnFragmentPreAttached(var1, true);
      }

      for (FragmentLifecycleCallbacksDispatcher.FragmentLifecycleCallbacksHolder var5 : this.mLifecycleCallbacks) {
         if (!var2 || var5.mRecursive) {
            var5.mCallback.onFragmentPreAttached(this.mFragmentManager, var1, var3);
         }
      }
   }

   void dispatchOnFragmentPreCreated(Fragment var1, Bundle var2, boolean var3) {
      Fragment var4 = this.mFragmentManager.getParent();
      if (var4 != null) {
         var4.getParentFragmentManager().getLifecycleCallbacksDispatcher().dispatchOnFragmentPreCreated(var1, var2, true);
      }

      for (FragmentLifecycleCallbacksDispatcher.FragmentLifecycleCallbacksHolder var6 : this.mLifecycleCallbacks) {
         if (!var3 || var6.mRecursive) {
            var6.mCallback.onFragmentPreCreated(this.mFragmentManager, var1, var2);
         }
      }
   }

   void dispatchOnFragmentResumed(Fragment var1, boolean var2) {
      Fragment var3 = this.mFragmentManager.getParent();
      if (var3 != null) {
         var3.getParentFragmentManager().getLifecycleCallbacksDispatcher().dispatchOnFragmentResumed(var1, true);
      }

      for (FragmentLifecycleCallbacksDispatcher.FragmentLifecycleCallbacksHolder var4 : this.mLifecycleCallbacks) {
         if (!var2 || var4.mRecursive) {
            var4.mCallback.onFragmentResumed(this.mFragmentManager, var1);
         }
      }
   }

   void dispatchOnFragmentSaveInstanceState(Fragment var1, Bundle var2, boolean var3) {
      Fragment var4 = this.mFragmentManager.getParent();
      if (var4 != null) {
         var4.getParentFragmentManager().getLifecycleCallbacksDispatcher().dispatchOnFragmentSaveInstanceState(var1, var2, true);
      }

      for (FragmentLifecycleCallbacksDispatcher.FragmentLifecycleCallbacksHolder var6 : this.mLifecycleCallbacks) {
         if (!var3 || var6.mRecursive) {
            var6.mCallback.onFragmentSaveInstanceState(this.mFragmentManager, var1, var2);
         }
      }
   }

   void dispatchOnFragmentStarted(Fragment var1, boolean var2) {
      Fragment var3 = this.mFragmentManager.getParent();
      if (var3 != null) {
         var3.getParentFragmentManager().getLifecycleCallbacksDispatcher().dispatchOnFragmentStarted(var1, true);
      }

      for (FragmentLifecycleCallbacksDispatcher.FragmentLifecycleCallbacksHolder var5 : this.mLifecycleCallbacks) {
         if (!var2 || var5.mRecursive) {
            var5.mCallback.onFragmentStarted(this.mFragmentManager, var1);
         }
      }
   }

   void dispatchOnFragmentStopped(Fragment var1, boolean var2) {
      Fragment var3 = this.mFragmentManager.getParent();
      if (var3 != null) {
         var3.getParentFragmentManager().getLifecycleCallbacksDispatcher().dispatchOnFragmentStopped(var1, true);
      }

      for (FragmentLifecycleCallbacksDispatcher.FragmentLifecycleCallbacksHolder var5 : this.mLifecycleCallbacks) {
         if (!var2 || var5.mRecursive) {
            var5.mCallback.onFragmentStopped(this.mFragmentManager, var1);
         }
      }
   }

   void dispatchOnFragmentViewCreated(Fragment var1, View var2, Bundle var3, boolean var4) {
      Fragment var5 = this.mFragmentManager.getParent();
      if (var5 != null) {
         var5.getParentFragmentManager().getLifecycleCallbacksDispatcher().dispatchOnFragmentViewCreated(var1, var2, var3, true);
      }

      for (FragmentLifecycleCallbacksDispatcher.FragmentLifecycleCallbacksHolder var6 : this.mLifecycleCallbacks) {
         if (!var4 || var6.mRecursive) {
            var6.mCallback.onFragmentViewCreated(this.mFragmentManager, var1, var2, var3);
         }
      }
   }

   void dispatchOnFragmentViewDestroyed(Fragment var1, boolean var2) {
      Fragment var3 = this.mFragmentManager.getParent();
      if (var3 != null) {
         var3.getParentFragmentManager().getLifecycleCallbacksDispatcher().dispatchOnFragmentViewDestroyed(var1, true);
      }

      for (FragmentLifecycleCallbacksDispatcher.FragmentLifecycleCallbacksHolder var5 : this.mLifecycleCallbacks) {
         if (!var2 || var5.mRecursive) {
            var5.mCallback.onFragmentViewDestroyed(this.mFragmentManager, var1);
         }
      }
   }

   public void registerFragmentLifecycleCallbacks(FragmentManager.FragmentLifecycleCallbacks var1, boolean var2) {
      this.mLifecycleCallbacks.add(new FragmentLifecycleCallbacksDispatcher.FragmentLifecycleCallbacksHolder(var1, var2));
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void unregisterFragmentLifecycleCallbacks(FragmentManager.FragmentLifecycleCallbacks var1) {
      CopyOnWriteArrayList var4 = this.mLifecycleCallbacks;
      synchronized (var4){} // $VF: monitorenter 
      int var2 = 0;

      Throwable var10000;
      label158: {
         int var3;
         try {
            var3 = this.mLifecycleCallbacks.size();
         } catch (Throwable var23) {
            var10000 = var23;
            boolean var10001 = false;
            break label158;
         }

         while (var2 < var3) {
            label153: {
               try {
                  if (this.mLifecycleCallbacks.get(var2).mCallback == var1) {
                     this.mLifecycleCallbacks.remove(var2);
                     break label153;
                  }
               } catch (Throwable var24) {
                  var10000 = var24;
                  boolean var26 = false;
                  break;
               }

               var2++;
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
         Throwable var25 = var10000;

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

   private static final class FragmentLifecycleCallbacksHolder {
      final FragmentManager.FragmentLifecycleCallbacks mCallback;
      final boolean mRecursive;

      FragmentLifecycleCallbacksHolder(FragmentManager.FragmentLifecycleCallbacks var1, boolean var2) {
         this.mCallback = var1;
         this.mRecursive = var2;
      }
   }
}
