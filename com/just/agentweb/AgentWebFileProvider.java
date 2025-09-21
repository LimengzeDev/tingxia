package com.just.agentweb;

import android.content.Context;
import android.content.pm.ProviderInfo;
import androidx.core.content.FileProvider;

public class AgentWebFileProvider extends FileProvider {
   public void attachInfo(Context var1, ProviderInfo var2) {
      super.attachInfo(var1, var2);
   }
}
