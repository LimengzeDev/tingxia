package com.google.android.gms.auth.api.signin;

import com.google.android.gms.common.api.Scope;
import java.util.Comparator;

// $VF: synthetic class
public final class zaa implements Comparator {
   public static final zaa zaa = new zaa();

   @Override
   public final int compare(Object var1, Object var2) {
      var1 = var1;
      Scope var3 = (Scope)var2;
      var2 = GoogleSignInAccount.CREATOR;
      return var1.getScopeUri().compareTo(var3.getScopeUri());
   }
}
