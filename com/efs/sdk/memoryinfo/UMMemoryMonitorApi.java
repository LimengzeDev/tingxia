package com.efs.sdk.memoryinfo;

import android.app.Activity;
import android.content.Context;
import com.efs.sdk.base.EfsReporter;

public interface UMMemoryMonitorApi {
   String getCurrentActivity();

   boolean isEnable();

   boolean isForeground();

   void onActivityResumed(Activity var1);

   void onActivityStarted(Activity var1);

   void onActivityStopped(Activity var1);

   void setEnable(boolean var1);

   void start(Context var1, EfsReporter var2);
}
