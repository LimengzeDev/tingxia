package com.umeng.analytics.filter;

import com.umeng.commonsdk.statistics.internal.UMImprintChangeCallback;
import com.umeng.commonsdk.statistics.internal.UMImprintPreProcessCallback;

public class c implements UMImprintChangeCallback, UMImprintPreProcessCallback {
   @Override
   public void onImprintValueChanged(String var1, String var2) {
   }

   @Override
   public boolean onPreProcessImprintKey(String var1, String var2) {
      return false;
   }
}
