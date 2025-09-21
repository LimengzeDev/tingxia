package androidx.fragment.app;

import android.util.Log;
import android.view.ViewGroup;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

class FragmentStore {
   private static final String TAG = "FragmentManager";
   private final HashMap<String, FragmentStateManager> mActive;
   private final ArrayList<Fragment> mAdded = new ArrayList<>();
   private FragmentManagerViewModel mNonConfig;
   private final HashMap<String, FragmentState> mSavedState;

   FragmentStore() {
      this.mActive = new HashMap<>();
      this.mSavedState = new HashMap<>();
   }

   void addFragment(Fragment param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: aload 0
      // 01: getfield androidx/fragment/app/FragmentStore.mAdded Ljava/util/ArrayList;
      // 04: aload 1
      // 05: invokevirtual java/util/ArrayList.contains (Ljava/lang/Object;)Z
      // 08: ifne 28
      // 0b: aload 0
      // 0c: getfield androidx/fragment/app/FragmentStore.mAdded Ljava/util/ArrayList;
      // 0f: astore 2
      // 10: aload 2
      // 11: monitorenter
      // 12: aload 0
      // 13: getfield androidx/fragment/app/FragmentStore.mAdded Ljava/util/ArrayList;
      // 16: aload 1
      // 17: invokevirtual java/util/ArrayList.add (Ljava/lang/Object;)Z
      // 1a: pop
      // 1b: aload 2
      // 1c: monitorexit
      // 1d: aload 1
      // 1e: bipush 1
      // 1f: putfield androidx/fragment/app/Fragment.mAdded Z
      // 22: return
      // 23: astore 1
      // 24: aload 2
      // 25: monitorexit
      // 26: aload 1
      // 27: athrow
      // 28: new java/lang/StringBuilder
      // 2b: dup
      // 2c: invokespecial java/lang/StringBuilder.<init> ()V
      // 2f: astore 2
      // 30: aload 2
      // 31: ldc "Fragment already added: "
      // 33: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 36: pop
      // 37: aload 2
      // 38: aload 1
      // 39: invokevirtual java/lang/StringBuilder.append (Ljava/lang/Object;)Ljava/lang/StringBuilder;
      // 3c: pop
      // 3d: new java/lang/IllegalStateException
      // 40: dup
      // 41: aload 2
      // 42: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 45: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 48: athrow
   }

   void burpActive() {
      this.mActive.values().removeAll(Collections.singleton(null));
   }

   boolean containsActiveFragment(String var1) {
      boolean var2;
      if (this.mActive.get(var1) != null) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   void dispatchStateChange(int var1) {
      for (FragmentStateManager var3 : this.mActive.values()) {
         if (var3 != null) {
            var3.setFragmentManagerState(var1);
         }
      }
   }

   void dump(String var1, FileDescriptor var2, PrintWriter var3, String[] var4) {
      StringBuilder var7 = new StringBuilder();
      var7.append(var1);
      var7.append("    ");
      String var11 = var7.toString();
      if (!this.mActive.isEmpty()) {
         var3.print(var1);
         var3.println("Active Fragments:");

         for (FragmentStateManager var9 : this.mActive.values()) {
            var3.print(var1);
            if (var9 != null) {
               Fragment var12 = var9.getFragment();
               var3.println(var12);
               var12.dump(var11, var2, var3, var4);
            } else {
               var3.println("null");
            }
         }
      }

      int var6 = this.mAdded.size();
      if (var6 > 0) {
         var3.print(var1);
         var3.println("Added Fragments:");

         for (int var5 = 0; var5 < var6; var5++) {
            Fragment var10 = this.mAdded.get(var5);
            var3.print(var1);
            var3.print("  #");
            var3.print(var5);
            var3.print(": ");
            var3.println(var10.toString());
         }
      }
   }

   Fragment findActiveFragment(String var1) {
      FragmentStateManager var2 = this.mActive.get(var1);
      return var2 != null ? var2.getFragment() : null;
   }

   Fragment findFragmentById(int var1) {
      for (int var2 = this.mAdded.size() - 1; var2 >= 0; var2--) {
         Fragment var3 = this.mAdded.get(var2);
         if (var3 != null && var3.mFragmentId == var1) {
            return var3;
         }
      }

      for (FragmentStateManager var4 : this.mActive.values()) {
         if (var4 != null) {
            Fragment var6 = var4.getFragment();
            if (var6.mFragmentId == var1) {
               return var6;
            }
         }
      }

      return null;
   }

   Fragment findFragmentByTag(String var1) {
      if (var1 != null) {
         for (int var2 = this.mAdded.size() - 1; var2 >= 0; var2--) {
            Fragment var3 = this.mAdded.get(var2);
            if (var3 != null && var1.equals(var3.mTag)) {
               return var3;
            }
         }
      }

      if (var1 != null) {
         for (FragmentStateManager var4 : this.mActive.values()) {
            if (var4 != null) {
               Fragment var6 = var4.getFragment();
               if (var1.equals(var6.mTag)) {
                  return var6;
               }
            }
         }
      }

      return null;
   }

   Fragment findFragmentByWho(String var1) {
      for (FragmentStateManager var3 : this.mActive.values()) {
         if (var3 != null) {
            Fragment var4 = var3.getFragment().findFragmentByWho(var1);
            if (var4 != null) {
               return var4;
            }
         }
      }

      return null;
   }

   int findFragmentIndexInContainer(Fragment var1) {
      ViewGroup var5 = var1.mContainer;
      if (var5 == null) {
         return -1;
      } else {
         int var4 = this.mAdded.indexOf(var1);
         int var3 = var4 - 1;

         while (true) {
            int var2 = var4;
            if (var3 < 0) {
               while (++var2 < this.mAdded.size()) {
                  var1 = this.mAdded.get(var2);
                  if (var1.mContainer == var5 && var1.mView != null) {
                     return var5.indexOfChild(var1.mView);
                  }
               }

               return -1;
            }

            var1 = this.mAdded.get(var3);
            if (var1.mContainer == var5 && var1.mView != null) {
               return var5.indexOfChild(var1.mView) + 1;
            }

            var3--;
         }
      }
   }

   int getActiveFragmentCount() {
      return this.mActive.size();
   }

   List<FragmentStateManager> getActiveFragmentStateManagers() {
      ArrayList var3 = new ArrayList();

      for (FragmentStateManager var2 : this.mActive.values()) {
         if (var2 != null) {
            var3.add(var2);
         }
      }

      return var3;
   }

   List<Fragment> getActiveFragments() {
      ArrayList var1 = new ArrayList();

      for (FragmentStateManager var3 : this.mActive.values()) {
         if (var3 != null) {
            var1.add(var3.getFragment());
         } else {
            var1.add(null);
         }
      }

      return var1;
   }

   ArrayList<FragmentState> getAllSavedState() {
      return new ArrayList<>(this.mSavedState.values());
   }

   FragmentStateManager getFragmentStateManager(String var1) {
      return this.mActive.get(var1);
   }

   List<Fragment> getFragments() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: aload 0
      // 01: getfield androidx/fragment/app/FragmentStore.mAdded Ljava/util/ArrayList;
      // 04: invokevirtual java/util/ArrayList.isEmpty ()Z
      // 07: ifeq 0e
      // 0a: invokestatic java/util/Collections.emptyList ()Ljava/util/List;
      // 0d: areturn
      // 0e: aload 0
      // 0f: getfield androidx/fragment/app/FragmentStore.mAdded Ljava/util/ArrayList;
      // 12: astore 1
      // 13: aload 1
      // 14: monitorenter
      // 15: new java/util/ArrayList
      // 18: astore 2
      // 19: aload 2
      // 1a: aload 0
      // 1b: getfield androidx/fragment/app/FragmentStore.mAdded Ljava/util/ArrayList;
      // 1e: invokespecial java/util/ArrayList.<init> (Ljava/util/Collection;)V
      // 21: aload 1
      // 22: monitorexit
      // 23: aload 2
      // 24: areturn
      // 25: astore 2
      // 26: aload 1
      // 27: monitorexit
      // 28: aload 2
      // 29: athrow
   }

   FragmentManagerViewModel getNonConfig() {
      return this.mNonConfig;
   }

   FragmentState getSavedState(String var1) {
      return this.mSavedState.get(var1);
   }

   void makeActive(FragmentStateManager var1) {
      Fragment var2 = var1.getFragment();
      if (!this.containsActiveFragment(var2.mWho)) {
         this.mActive.put(var2.mWho, var1);
         if (var2.mRetainInstanceChangedWhileDetached) {
            if (var2.mRetainInstance) {
               this.mNonConfig.addRetainedFragment(var2);
            } else {
               this.mNonConfig.removeRetainedFragment(var2);
            }

            var2.mRetainInstanceChangedWhileDetached = false;
         }

         if (FragmentManager.isLoggingEnabled(2)) {
            StringBuilder var3 = new StringBuilder();
            var3.append("Added fragment to active set ");
            var3.append(var2);
            Log.v("FragmentManager", var3.toString());
         }
      }
   }

   void makeInactive(FragmentStateManager var1) {
      Fragment var2 = var1.getFragment();
      if (var2.mRetainInstance) {
         this.mNonConfig.removeRetainedFragment(var2);
      }

      if (this.mActive.put(var2.mWho, null) != null) {
         if (FragmentManager.isLoggingEnabled(2)) {
            StringBuilder var3 = new StringBuilder();
            var3.append("Removed fragment from active set ");
            var3.append(var2);
            Log.v("FragmentManager", var3.toString());
         }
      }
   }

   void moveToExpectedState() {
      for (Fragment var3 : this.mAdded) {
         FragmentStateManager var6 = this.mActive.get(var3.mWho);
         if (var6 != null) {
            var6.moveToExpectedState();
         }
      }

      for (FragmentStateManager var7 : this.mActive.values()) {
         if (var7 != null) {
            var7.moveToExpectedState();
            Fragment var4 = var7.getFragment();
            boolean var1;
            if (var4.mRemoving && !var4.isInBackStack()) {
               var1 = true;
            } else {
               var1 = false;
            }

            if (var1) {
               if (var4.mBeingSaved && !this.mSavedState.containsKey(var4.mWho)) {
                  var7.saveState();
               }

               this.makeInactive(var7);
            }
         }
      }
   }

   void removeFragment(Fragment param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: aload 0
      // 01: getfield androidx/fragment/app/FragmentStore.mAdded Ljava/util/ArrayList;
      // 04: astore 2
      // 05: aload 2
      // 06: monitorenter
      // 07: aload 0
      // 08: getfield androidx/fragment/app/FragmentStore.mAdded Ljava/util/ArrayList;
      // 0b: aload 1
      // 0c: invokevirtual java/util/ArrayList.remove (Ljava/lang/Object;)Z
      // 0f: pop
      // 10: aload 2
      // 11: monitorexit
      // 12: aload 1
      // 13: bipush 0
      // 14: putfield androidx/fragment/app/Fragment.mAdded Z
      // 17: return
      // 18: astore 1
      // 19: aload 2
      // 1a: monitorexit
      // 1b: aload 1
      // 1c: athrow
   }

   void resetActiveFragments() {
      this.mActive.clear();
   }

   void restoreAddedFragments(List<String> var1) {
      this.mAdded.clear();
      if (var1 != null) {
         for (String var5 : var1) {
            Fragment var2 = this.findActiveFragment(var5);
            if (var2 == null) {
               StringBuilder var6 = new StringBuilder();
               var6.append("No instantiated fragment for (");
               var6.append(var5);
               var6.append(")");
               throw new IllegalStateException(var6.toString());
            }

            if (FragmentManager.isLoggingEnabled(2)) {
               StringBuilder var3 = new StringBuilder();
               var3.append("restoreSaveState: added (");
               var3.append(var5);
               var3.append("): ");
               var3.append(var2);
               Log.v("FragmentManager", var3.toString());
            }

            this.addFragment(var2);
         }
      }
   }

   void restoreSaveState(ArrayList<FragmentState> var1) {
      this.mSavedState.clear();

      for (FragmentState var3 : var1) {
         this.mSavedState.put(var3.mWho, var3);
      }
   }

   ArrayList<String> saveActiveFragments() {
      ArrayList var2 = new ArrayList(this.mActive.size());

      for (FragmentStateManager var4 : this.mActive.values()) {
         if (var4 != null) {
            Fragment var3 = var4.getFragment();
            var4.saveState();
            var2.add(var3.mWho);
            if (FragmentManager.isLoggingEnabled(2)) {
               StringBuilder var5 = new StringBuilder();
               var5.append("Saved state of ");
               var5.append(var3);
               var5.append(": ");
               var5.append(var3.mSavedFragmentState);
               Log.v("FragmentManager", var5.toString());
            }
         }
      }

      return var2;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   ArrayList<String> saveAddedFragments() {
      ArrayList var1 = this.mAdded;
      synchronized (var1){} // $VF: monitorenter 

      Throwable var10000;
      label240: {
         try {
            if (this.mAdded.isEmpty()) {
               // $VF: monitorexit
               return null;
            }
         } catch (Throwable var35) {
            var10000 = var35;
            boolean var10001 = false;
            break label240;
         }

         Iterator var2;
         ArrayList var4;
         try {
            var4 = new ArrayList(this.mAdded.size());
            var2 = this.mAdded.iterator();
         } catch (Throwable var33) {
            var10000 = var33;
            boolean var37 = false;
            break label240;
         }

         while (true) {
            try {
               if (!var2.hasNext()) {
                  break;
               }

               Fragment var5 = (Fragment)var2.next();
               var4.add(var5.mWho);
               if (FragmentManager.isLoggingEnabled(2)) {
                  StringBuilder var3 = new StringBuilder();
                  var3.append("saveAllState: adding fragment (");
                  var3.append(var5.mWho);
                  var3.append("): ");
                  var3.append(var5);
                  Log.v("FragmentManager", var3.toString());
               }
            } catch (Throwable var34) {
               var10000 = var34;
               boolean var38 = false;
               break label240;
            }
         }

         label216:
         try {
            // $VF: monitorexit
            return var4;
         } catch (Throwable var32) {
            var10000 = var32;
            boolean var39 = false;
            break label216;
         }
      }

      while (true) {
         Throwable var36 = var10000;

         try {
            // $VF: monitorexit
            throw var36;
         } catch (Throwable var31) {
            var10000 = var31;
            boolean var40 = false;
            continue;
         }
      }
   }

   void setNonConfig(FragmentManagerViewModel var1) {
      this.mNonConfig = var1;
   }

   FragmentState setSavedState(String var1, FragmentState var2) {
      return var2 != null ? this.mSavedState.put(var1, var2) : this.mSavedState.remove(var1);
   }
}
