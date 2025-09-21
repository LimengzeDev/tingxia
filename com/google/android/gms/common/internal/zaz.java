package com.google.android.gms.common.internal;

import android.content.Context;
import android.view.View;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.dynamic.RemoteCreator;

public final class zaz extends RemoteCreator<zam> {
   private static final zaz zaa = new zaz();

   private zaz() {
      super("com.google.android.gms.common.ui.SignInButtonCreatorImpl");
   }

   public static View zaa(Context var0, int var1, int var2) throws RemoteCreator.RemoteCreatorException {
      zaz var5 = zaa;

      try {
         zax var4 = new zax(1, var1, var2, null);
         IObjectWrapper var7 = ObjectWrapper.wrap(var0);
         return ObjectWrapper.unwrap(var5.getRemoteCreatorInstance(var0).zae(var7, var4));
      } catch (Exception var6) {
         StringBuilder var3 = new StringBuilder(64);
         var3.append("Could not get button with size ");
         var3.append(var1);
         var3.append(" and color ");
         var3.append(var2);
         throw new RemoteCreator.RemoteCreatorException(var3.toString(), var6);
      }
   }
}
