package androidx.fragment.app;

import android.util.Log;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;

final class FragmentManagerViewModel extends ViewModel {
   private static final ViewModelProvider.Factory FACTORY = new ViewModelProvider.Factory() {
      @Override
      public <T extends ViewModel> T create(Class<T> var1) {
         return (T)(new FragmentManagerViewModel(true));
      }
   };
   private static final String TAG = "FragmentManager";
   private final HashMap<String, FragmentManagerViewModel> mChildNonConfigs;
   private boolean mHasBeenCleared;
   private boolean mHasSavedSnapshot;
   private boolean mIsStateSaved;
   private final HashMap<String, Fragment> mRetainedFragments = new HashMap<>();
   private final boolean mStateAutomaticallySaved;
   private final HashMap<String, ViewModelStore> mViewModelStores;

   FragmentManagerViewModel(boolean var1) {
      this.mChildNonConfigs = new HashMap<>();
      this.mViewModelStores = new HashMap<>();
      this.mHasBeenCleared = false;
      this.mHasSavedSnapshot = false;
      this.mIsStateSaved = false;
      this.mStateAutomaticallySaved = var1;
   }

   private void clearNonConfigStateInternal(String var1) {
      FragmentManagerViewModel var2 = this.mChildNonConfigs.get(var1);
      if (var2 != null) {
         var2.onCleared();
         this.mChildNonConfigs.remove(var1);
      }

      ViewModelStore var3 = this.mViewModelStores.get(var1);
      if (var3 != null) {
         var3.clear();
         this.mViewModelStores.remove(var1);
      }
   }

   static FragmentManagerViewModel getInstance(ViewModelStore var0) {
      return new ViewModelProvider(var0, FACTORY).get(FragmentManagerViewModel.class);
   }

   void addRetainedFragment(Fragment var1) {
      if (this.mIsStateSaved) {
         if (FragmentManager.isLoggingEnabled(2)) {
            Log.v("FragmentManager", "Ignoring addRetainedFragment as the state is already saved");
         }
      } else if (!this.mRetainedFragments.containsKey(var1.mWho)) {
         this.mRetainedFragments.put(var1.mWho, var1);
         if (FragmentManager.isLoggingEnabled(2)) {
            StringBuilder var2 = new StringBuilder();
            var2.append("Updating retained Fragments: Added ");
            var2.append(var1);
            Log.v("FragmentManager", var2.toString());
         }
      }
   }

   void clearNonConfigState(Fragment var1) {
      if (FragmentManager.isLoggingEnabled(3)) {
         StringBuilder var2 = new StringBuilder();
         var2.append("Clearing non-config state for ");
         var2.append(var1);
         Log.d("FragmentManager", var2.toString());
      }

      this.clearNonConfigStateInternal(var1.mWho);
   }

   void clearNonConfigState(String var1) {
      if (FragmentManager.isLoggingEnabled(3)) {
         StringBuilder var2 = new StringBuilder();
         var2.append("Clearing non-config state for saved state of Fragment ");
         var2.append(var1);
         Log.d("FragmentManager", var2.toString());
      }

      this.clearNonConfigStateInternal(var1);
   }

   @Override
   public boolean equals(Object var1) {
      boolean var2 = true;
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         var1 = var1;
         if (!this.mRetainedFragments.equals(var1.mRetainedFragments)
            || !this.mChildNonConfigs.equals(var1.mChildNonConfigs)
            || !this.mViewModelStores.equals(var1.mViewModelStores)) {
            var2 = false;
         }

         return var2;
      } else {
         return false;
      }
   }

   Fragment findRetainedFragmentByWho(String var1) {
      return this.mRetainedFragments.get(var1);
   }

   FragmentManagerViewModel getChildNonConfig(Fragment var1) {
      FragmentManagerViewModel var3 = this.mChildNonConfigs.get(var1.mWho);
      FragmentManagerViewModel var2 = var3;
      if (var3 == null) {
         var2 = new FragmentManagerViewModel(this.mStateAutomaticallySaved);
         this.mChildNonConfigs.put(var1.mWho, var2);
      }

      return var2;
   }

   Collection<Fragment> getRetainedFragments() {
      return new ArrayList<>(this.mRetainedFragments.values());
   }

   @Deprecated
   FragmentManagerNonConfig getSnapshot() {
      if (this.mRetainedFragments.isEmpty() && this.mChildNonConfigs.isEmpty() && this.mViewModelStores.isEmpty()) {
         return null;
      } else {
         HashMap var3 = new HashMap();

         for (Entry var2 : this.mChildNonConfigs.entrySet()) {
            FragmentManagerNonConfig var4 = ((FragmentManagerViewModel)var2.getValue()).getSnapshot();
            if (var4 != null) {
               var3.put((String)var2.getKey(), var4);
            }
         }

         this.mHasSavedSnapshot = true;
         return this.mRetainedFragments.isEmpty() && var3.isEmpty() && this.mViewModelStores.isEmpty()
            ? null
            : new FragmentManagerNonConfig(new ArrayList<>(this.mRetainedFragments.values()), var3, new HashMap<>(this.mViewModelStores));
      }
   }

   ViewModelStore getViewModelStore(Fragment var1) {
      ViewModelStore var3 = this.mViewModelStores.get(var1.mWho);
      ViewModelStore var2 = var3;
      if (var3 == null) {
         var2 = new ViewModelStore();
         this.mViewModelStores.put(var1.mWho, var2);
      }

      return var2;
   }

   @Override
   public int hashCode() {
      return (this.mRetainedFragments.hashCode() * 31 + this.mChildNonConfigs.hashCode()) * 31 + this.mViewModelStores.hashCode();
   }

   boolean isCleared() {
      return this.mHasBeenCleared;
   }

   @Override
   protected void onCleared() {
      if (FragmentManager.isLoggingEnabled(3)) {
         StringBuilder var1 = new StringBuilder();
         var1.append("onCleared called for ");
         var1.append(this);
         Log.d("FragmentManager", var1.toString());
      }

      this.mHasBeenCleared = true;
   }

   void removeRetainedFragment(Fragment var1) {
      if (this.mIsStateSaved) {
         if (FragmentManager.isLoggingEnabled(2)) {
            Log.v("FragmentManager", "Ignoring removeRetainedFragment as the state is already saved");
         }
      } else {
         boolean var2;
         if (this.mRetainedFragments.remove(var1.mWho) != null) {
            var2 = true;
         } else {
            var2 = false;
         }

         if (var2 && FragmentManager.isLoggingEnabled(2)) {
            StringBuilder var3 = new StringBuilder();
            var3.append("Updating retained Fragments: Removed ");
            var3.append(var1);
            Log.v("FragmentManager", var3.toString());
         }
      }
   }

   @Deprecated
   void restoreFromSnapshot(FragmentManagerNonConfig var1) {
      this.mRetainedFragments.clear();
      this.mChildNonConfigs.clear();
      this.mViewModelStores.clear();
      if (var1 != null) {
         Collection var2 = var1.getFragments();
         if (var2 != null) {
            for (Fragment var3 : var2) {
               if (var3 != null) {
                  this.mRetainedFragments.put(var3.mWho, var3);
               }
            }
         }

         Map var7 = var1.getChildNonConfigs();
         if (var7 != null) {
            for (Entry var8 : var7.entrySet()) {
               FragmentManagerViewModel var9 = new FragmentManagerViewModel(this.mStateAutomaticallySaved);
               var9.restoreFromSnapshot((FragmentManagerNonConfig)var8.getValue());
               this.mChildNonConfigs.put((String)var8.getKey(), var9);
            }
         }

         Map var5 = var1.getViewModelStores();
         if (var5 != null) {
            this.mViewModelStores.putAll(var5);
         }
      }

      this.mHasSavedSnapshot = false;
   }

   void setIsStateSaved(boolean var1) {
      this.mIsStateSaved = var1;
   }

   boolean shouldDestroy(Fragment var1) {
      if (!this.mRetainedFragments.containsKey(var1.mWho)) {
         return true;
      } else {
         return this.mStateAutomaticallySaved ? this.mHasBeenCleared : this.mHasSavedSnapshot ^ true;
      }
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder("FragmentManagerViewModel{");
      var1.append(Integer.toHexString(System.identityHashCode(this)));
      var1.append("} Fragments (");
      Iterator var2 = this.mRetainedFragments.values().iterator();

      while (var2.hasNext()) {
         var1.append(var2.next());
         if (var2.hasNext()) {
            var1.append(", ");
         }
      }

      var1.append(") Child Non Config (");
      var2 = this.mChildNonConfigs.keySet().iterator();

      while (var2.hasNext()) {
         var1.append((String)var2.next());
         if (var2.hasNext()) {
            var1.append(", ");
         }
      }

      var1.append(") ViewModelStores (");
      var2 = this.mViewModelStores.keySet().iterator();

      while (var2.hasNext()) {
         var1.append((String)var2.next());
         if (var2.hasNext()) {
            var1.append(", ");
         }
      }

      var1.append(')');
      return var1.toString();
   }
}
