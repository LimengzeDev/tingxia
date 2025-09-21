package com.google.android.gms.common.internal;

import com.google.android.gms.common.api.Scope;
import java.util.Collections;
import java.util.Set;

public final class zab {
   public final Set<Scope> zaa;

   public zab(Set<Scope> var1) {
      Preconditions.checkNotNull(var1);
      this.zaa = Collections.unmodifiableSet(var1);
   }
}
