package com.google.ar.core.dependencies;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.List;

public final class g extends d implements i {
   g(IBinder var1) {
      super(var1, "com.google.android.play.core.install.protocol.IInstallService");
   }

   @Override
   public final void d(String var1, Bundle var2, k var3) throws RemoteException {
      Parcel var4 = this.a();
      var4.writeString(var1);
      f.b(var4, var2);
      f.c(var4, var3);
      this.c(2, var4);
   }

   @Override
   public final void e(String var1, List var2, Bundle var3, k var4) throws RemoteException {
      Parcel var5 = this.a();
      var5.writeString(var1);
      var5.writeTypedList(var2);
      f.b(var5, var3);
      f.c(var5, var4);
      this.c(1, var5);
   }
}
