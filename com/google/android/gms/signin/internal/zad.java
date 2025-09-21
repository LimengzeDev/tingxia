package com.google.android.gms.signin.internal;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Status;

public abstract class zad extends com.google.android.gms.internal.base.zab implements zae {
   public zad() {
      super("com.google.android.gms.signin.internal.ISignInCallbacks");
   }

   @Override
   protected final boolean zaa(int var1, Parcel var2, Parcel var3, int var4) throws RemoteException {
      switch (var1) {
         case 3:
            ConnectionResult var11 = com.google.android.gms.internal.base.zac.zaa(var2, ConnectionResult.CREATOR);
            zaa var10 = com.google.android.gms.internal.base.zac.zaa(var2, zaa.CREATOR);
            break;
         case 4:
            Status var9 = com.google.android.gms.internal.base.zac.zaa(var2, Status.CREATOR);
            break;
         case 5:
         default:
            return false;
         case 6:
            Status var8 = com.google.android.gms.internal.base.zac.zaa(var2, Status.CREATOR);
            break;
         case 7:
            Status var5 = com.google.android.gms.internal.base.zac.zaa(var2, Status.CREATOR);
            GoogleSignInAccount var7 = com.google.android.gms.internal.base.zac.zaa(var2, GoogleSignInAccount.CREATOR);
            break;
         case 8:
            this.zab(com.google.android.gms.internal.base.zac.zaa(var2, zak.CREATOR));
            break;
         case 9:
            zag var6 = com.google.android.gms.internal.base.zac.zaa(var2, zag.CREATOR);
      }

      var3.writeNoException();
      return true;
   }
}
