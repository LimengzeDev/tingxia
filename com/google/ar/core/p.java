package com.google.ar.core;

import android.view.View;
import android.view.View.OnClickListener;
import com.google.ar.core.exceptions.UnavailableUserDeclinedInstallationException;

final class p implements OnClickListener {
   final InstallActivity a;
   private final int b;

   p(InstallActivity var1, int var2) {
      this.b = var2;
      this.a = var1;
   }

   public final void onClick(View var1) {
      if (this.b != 0) {
         InstallActivity.-$$Nest$mfinishWithFailure(this.a, new UnavailableUserDeclinedInstallationException());
      } else {
         InstallActivity.-$$Nest$manimateToSpinner(this.a);
         InstallActivity.-$$Nest$mstartInstaller(this.a);
      }
   }
}
