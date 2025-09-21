package com.google.android.gms.common.api;

import android.util.Log;

public abstract class ResultCallbacks<R extends Result> implements ResultCallback<R> {
   public abstract void onFailure(Status var1);

   @Override
   public final void onResult(R var1) {
      Status var2 = var1.getStatus();
      if (var2.isSuccess()) {
         this.onSuccess((R)var1);
      } else {
         this.onFailure(var2);
         if (var1 instanceof Releasable) {
            try {
               ((Releasable)var1).release();
               return;
            } catch (RuntimeException var3) {
               String var4 = String.valueOf(var1);
               String.valueOf(var4).length();
               Log.w("ResultCallbacks", "Unable to release ".concat(String.valueOf(var4)), var3);
            }
         }
      }
   }

   public abstract void onSuccess(R var1);
}
