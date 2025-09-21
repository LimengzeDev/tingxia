package com.efs.sdk.pa;

public interface PATraceListener {
   void onAnrTrace();

   void onCheck(boolean var1);

   void onUnexcept(Object var1);
}
