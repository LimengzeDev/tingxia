package com.efs.sdk.base.core.config;

import android.content.Context;
import com.efs.sdk.base.core.controller.ControllerCenter;

public final class b {
   public com.efs.sdk.base.core.config.a a;
   public Context b = ControllerCenter.getGlobalEnvStruct().mAppContext;

   private b() {
   }

   public final String a() {
      return this.a.b("net", "disconnected").toString();
   }

   public static final class a {
      private static final b a = new b((byte)0);
   }
}
