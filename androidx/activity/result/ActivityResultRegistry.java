package androidx.activity.result;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import androidx.activity.result.contract.ActivityResultContract;
import androidx.core.app.ActivityOptionsCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

public abstract class ActivityResultRegistry {
   private static final int INITIAL_REQUEST_CODE_VALUE = 65536;
   private static final String KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS = "KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS";
   private static final String KEY_COMPONENT_ACTIVITY_PENDING_RESULTS = "KEY_COMPONENT_ACTIVITY_PENDING_RESULT";
   private static final String KEY_COMPONENT_ACTIVITY_RANDOM_OBJECT = "KEY_COMPONENT_ACTIVITY_RANDOM_OBJECT";
   private static final String KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS = "KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS";
   private static final String KEY_COMPONENT_ACTIVITY_REGISTERED_RCS = "KEY_COMPONENT_ACTIVITY_REGISTERED_RCS";
   private static final String LOG_TAG = "ActivityResultRegistry";
   final transient Map<String, ActivityResultRegistry.CallbackAndContract<?>> mKeyToCallback;
   private final Map<String, ActivityResultRegistry.LifecycleContainer> mKeyToLifecycleContainers;
   final Map<String, Integer> mKeyToRc;
   ArrayList<String> mLaunchedKeys;
   final Map<String, Object> mParsedPendingResults;
   final Bundle mPendingResults;
   private Random mRandom = new Random();
   private final Map<Integer, String> mRcToKey = new HashMap<>();

   public ActivityResultRegistry() {
      this.mKeyToRc = new HashMap<>();
      this.mKeyToLifecycleContainers = new HashMap<>();
      this.mLaunchedKeys = new ArrayList<>();
      this.mKeyToCallback = new HashMap<>();
      this.mParsedPendingResults = new HashMap<>();
      this.mPendingResults = new Bundle();
   }

   private void bindRcKey(int var1, String var2) {
      this.mRcToKey.put(var1, var2);
      this.mKeyToRc.put(var2, var1);
   }

   private <O> void doDispatch(String var1, int var2, Intent var3, ActivityResultRegistry.CallbackAndContract<O> var4) {
      if (var4 != null && var4.mCallback != null && this.mLaunchedKeys.contains(var1)) {
         var4.mCallback.onActivityResult(var4.mContract.parseResult(var2, var3));
         this.mLaunchedKeys.remove(var1);
      } else {
         this.mParsedPendingResults.remove(var1);
         this.mPendingResults.putParcelable(var1, new ActivityResult(var2, var3));
      }
   }

   private int generateRandomNumber() {
      int var1 = this.mRandom.nextInt(2147418112);

      while (true) {
         var1 += 65536;
         if (!this.mRcToKey.containsKey(var1)) {
            return var1;
         }

         var1 = this.mRandom.nextInt(2147418112);
      }
   }

   private void registerKey(String var1) {
      if (this.mKeyToRc.get(var1) == null) {
         this.bindRcKey(this.generateRandomNumber(), var1);
      }
   }

   public final boolean dispatchResult(int var1, int var2, Intent var3) {
      String var4 = this.mRcToKey.get(var1);
      if (var4 == null) {
         return false;
      } else {
         this.doDispatch(var4, var2, var3, this.mKeyToCallback.get(var4));
         return true;
      }
   }

   public final <O> boolean dispatchResult(int var1, O var2) {
      String var3 = this.mRcToKey.get(var1);
      if (var3 == null) {
         return false;
      } else {
         ActivityResultRegistry.CallbackAndContract var4 = this.mKeyToCallback.get(var3);
         if (var4 != null && var4.mCallback != null) {
            ActivityResultCallback var5 = var4.mCallback;
            if (this.mLaunchedKeys.remove(var3)) {
               var5.onActivityResult(var2);
            }
         } else {
            this.mPendingResults.remove(var3);
            this.mParsedPendingResults.put(var3, var2);
         }

         return true;
      }
   }

   public abstract <I, O> void onLaunch(int var1, ActivityResultContract<I, O> var2, I var3, ActivityOptionsCompat var4);

   public final void onRestoreInstanceState(Bundle var1) {
      if (var1 != null) {
         ArrayList var3 = var1.getIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS");
         ArrayList var4 = var1.getStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS");
         if (var4 != null && var3 != null) {
            this.mLaunchedKeys = var1.getStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS");
            this.mRandom = (Random)var1.getSerializable("KEY_COMPONENT_ACTIVITY_RANDOM_OBJECT");
            this.mPendingResults.putAll(var1.getBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT"));

            for (int var2 = 0; var2 < var4.size(); var2++) {
               String var6 = (String)var4.get(var2);
               if (this.mKeyToRc.containsKey(var6)) {
                  Integer var5 = this.mKeyToRc.remove(var6);
                  if (!this.mPendingResults.containsKey(var6)) {
                     this.mRcToKey.remove(var5);
                  }
               }

               this.bindRcKey((Integer)var3.get(var2), (String)var4.get(var2));
            }
         }
      }
   }

   public final void onSaveInstanceState(Bundle var1) {
      var1.putIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS", new ArrayList<>(this.mKeyToRc.values()));
      var1.putStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS", new ArrayList<>(this.mKeyToRc.keySet()));
      var1.putStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS", new ArrayList<>(this.mLaunchedKeys));
      var1.putBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT", (Bundle)this.mPendingResults.clone());
      var1.putSerializable("KEY_COMPONENT_ACTIVITY_RANDOM_OBJECT", this.mRandom);
   }

   public final <I, O> ActivityResultLauncher<I> register(String var1, ActivityResultContract<I, O> var2, ActivityResultCallback<O> var3) {
      this.registerKey(var1);
      this.mKeyToCallback.put(var1, new ActivityResultRegistry.CallbackAndContract(var3, var2));
      if (this.mParsedPendingResults.containsKey(var1)) {
         Object var4 = this.mParsedPendingResults.get(var1);
         this.mParsedPendingResults.remove(var1);
         var3.onActivityResult(var4);
      }

      ActivityResult var5 = (ActivityResult)this.mPendingResults.getParcelable(var1);
      if (var5 != null) {
         this.mPendingResults.remove(var1);
         var3.onActivityResult(var2.parseResult(var5.getResultCode(), var5.getData()));
      }

      return new ActivityResultLauncher<I>(this, var1, var2) {
         final ActivityResultRegistry this$0;
         final ActivityResultContract val$contract;
         final String val$key;

         {
            this.this$0 = var1;
            this.val$key = var2;
            this.val$contract = var3;
         }

         @Override
         public ActivityResultContract<I, ?> getContract() {
            return this.val$contract;
         }

         @Override
         public void launch(I var1, ActivityOptionsCompat var2) {
            Integer var3 = this.this$0.mKeyToRc.get(this.val$key);
            if (var3 != null) {
               this.this$0.mLaunchedKeys.add(this.val$key);
               this.this$0.onLaunch(var3, this.val$contract, var1, var2);
            } else {
               StringBuilder var4 = new StringBuilder();
               var4.append("Attempting to launch an unregistered ActivityResultLauncher with contract ");
               var4.append(this.val$contract);
               var4.append(" and input ");
               var4.append(var1);
               var4.append(". You must ensure the ActivityResultLauncher is registered before calling launch().");
               throw new IllegalStateException(var4.toString());
            }
         }

         @Override
         public void unregister() {
            this.this$0.unregister(this.val$key);
         }
      };
   }

   public final <I, O> ActivityResultLauncher<I> register(String var1, LifecycleOwner var2, ActivityResultContract<I, O> var3, ActivityResultCallback<O> var4) {
      Lifecycle var6 = var2.getLifecycle();
      if (!var6.getCurrentState().isAtLeast(Lifecycle.State.STARTED)) {
         this.registerKey(var1);
         ActivityResultRegistry.LifecycleContainer var5 = this.mKeyToLifecycleContainers.get(var1);
         ActivityResultRegistry.LifecycleContainer var8 = var5;
         if (var5 == null) {
            var8 = new ActivityResultRegistry.LifecycleContainer(var6);
         }

         var8.addObserver(new LifecycleEventObserver(this, var1, var4, var3) {
            final ActivityResultRegistry this$0;
            final ActivityResultCallback val$callback;
            final ActivityResultContract val$contract;
            final String val$key;

            {
               this.this$0 = var1;
               this.val$key = var2;
               this.val$callback = var3;
               this.val$contract = var4;
            }

            @Override
            public void onStateChanged(LifecycleOwner var1, Lifecycle.Event var2) {
               if (Lifecycle.Event.ON_START.equals(var2)) {
                  this.this$0.mKeyToCallback.put(this.val$key, new ActivityResultRegistry.CallbackAndContract(this.val$callback, this.val$contract));
                  if (this.this$0.mParsedPendingResults.containsKey(this.val$key)) {
                     Object var3 = this.this$0.mParsedPendingResults.get(this.val$key);
                     this.this$0.mParsedPendingResults.remove(this.val$key);
                     this.val$callback.onActivityResult(var3);
                  }

                  ActivityResult var4 = (ActivityResult)this.this$0.mPendingResults.getParcelable(this.val$key);
                  if (var4 != null) {
                     this.this$0.mPendingResults.remove(this.val$key);
                     this.val$callback.onActivityResult(this.val$contract.parseResult(var4.getResultCode(), var4.getData()));
                  }
               } else if (Lifecycle.Event.ON_STOP.equals(var2)) {
                  this.this$0.mKeyToCallback.remove(this.val$key);
               } else if (Lifecycle.Event.ON_DESTROY.equals(var2)) {
                  this.this$0.unregister(this.val$key);
               }
            }
         });
         this.mKeyToLifecycleContainers.put(var1, var8);
         return new ActivityResultLauncher<I>(this, var1, var3) {
            final ActivityResultRegistry this$0;
            final ActivityResultContract val$contract;
            final String val$key;

            {
               this.this$0 = var1;
               this.val$key = var2;
               this.val$contract = var3;
            }

            @Override
            public ActivityResultContract<I, ?> getContract() {
               return this.val$contract;
            }

            @Override
            public void launch(I var1, ActivityOptionsCompat var2) {
               Integer var3 = this.this$0.mKeyToRc.get(this.val$key);
               if (var3 != null) {
                  this.this$0.mLaunchedKeys.add(this.val$key);

                  try {
                     this.this$0.onLaunch(var3, this.val$contract, var1, var2);
                  } catch (Exception var4) {
                     this.this$0.mLaunchedKeys.remove(this.val$key);
                     throw var4;
                  }
               } else {
                  StringBuilder var5 = new StringBuilder();
                  var5.append("Attempting to launch an unregistered ActivityResultLauncher with contract ");
                  var5.append(this.val$contract);
                  var5.append(" and input ");
                  var5.append(var1);
                  var5.append(". You must ensure the ActivityResultLauncher is registered before calling launch().");
                  throw new IllegalStateException(var5.toString());
               }
            }

            @Override
            public void unregister() {
               this.this$0.unregister(this.val$key);
            }
         };
      } else {
         StringBuilder var7 = new StringBuilder();
         var7.append("LifecycleOwner ");
         var7.append(var2);
         var7.append(" is attempting to register while current state is ");
         var7.append(var6.getCurrentState());
         var7.append(". LifecycleOwners must call register before they are STARTED.");
         throw new IllegalStateException(var7.toString());
      }
   }

   final void unregister(String var1) {
      if (!this.mLaunchedKeys.contains(var1)) {
         Integer var2 = this.mKeyToRc.remove(var1);
         if (var2 != null) {
            this.mRcToKey.remove(var2);
         }
      }

      this.mKeyToCallback.remove(var1);
      if (this.mParsedPendingResults.containsKey(var1)) {
         StringBuilder var3 = new StringBuilder();
         var3.append("Dropping pending result for request ");
         var3.append(var1);
         var3.append(": ");
         var3.append(this.mParsedPendingResults.get(var1));
         Log.w("ActivityResultRegistry", var3.toString());
         this.mParsedPendingResults.remove(var1);
      }

      if (this.mPendingResults.containsKey(var1)) {
         StringBuilder var4 = new StringBuilder();
         var4.append("Dropping pending result for request ");
         var4.append(var1);
         var4.append(": ");
         var4.append(this.mPendingResults.getParcelable(var1));
         Log.w("ActivityResultRegistry", var4.toString());
         this.mPendingResults.remove(var1);
      }

      ActivityResultRegistry.LifecycleContainer var5 = this.mKeyToLifecycleContainers.get(var1);
      if (var5 != null) {
         var5.clearObservers();
         this.mKeyToLifecycleContainers.remove(var1);
      }
   }

   private static class CallbackAndContract<O> {
      final ActivityResultCallback<O> mCallback;
      final ActivityResultContract<?, O> mContract;

      CallbackAndContract(ActivityResultCallback<O> var1, ActivityResultContract<?, O> var2) {
         this.mCallback = var1;
         this.mContract = var2;
      }
   }

   private static class LifecycleContainer {
      final Lifecycle mLifecycle;
      private final ArrayList<LifecycleEventObserver> mObservers;

      LifecycleContainer(Lifecycle var1) {
         this.mLifecycle = var1;
         this.mObservers = new ArrayList<>();
      }

      void addObserver(LifecycleEventObserver var1) {
         this.mLifecycle.addObserver(var1);
         this.mObservers.add(var1);
      }

      void clearObservers() {
         for (LifecycleEventObserver var1 : this.mObservers) {
            this.mLifecycle.removeObserver(var1);
         }

         this.mObservers.clear();
      }
   }
}
