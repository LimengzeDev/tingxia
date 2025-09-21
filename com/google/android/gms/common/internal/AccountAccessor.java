package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.os.Binder;
import android.os.RemoteException;
import android.util.Log;

public class AccountAccessor extends IAccountAccessor.Stub {
   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static Account getAccountBinderSafe(IAccountAccessor var0) {
      Account var3 = null;
      Object var4 = null;
      if (var0 != null) {
         long var1 = Binder.clearCallingIdentity();
         boolean var7 = false /* VF: Semaphore variable */;

         label37: {
            try {
               var7 = true;
               var10 = var0.zzb();
               var7 = false;
               break label37;
            } catch (RemoteException var8) {
               Log.w("AccountAccessor", "Remote account accessor probably died");
               var7 = false;
            } finally {
               if (var7) {
                  Binder.restoreCallingIdentity(var1);
               }
            }

            var10 = (Account)var4;
         }

         Binder.restoreCallingIdentity(var1);
         var3 = var10;
      }

      return var3;
   }

   @Override
   public final boolean equals(Object var1) {
      throw null;
   }

   @Override
   public final Account zzb() {
      throw null;
   }
}
