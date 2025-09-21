package com.uc.crashsdk.export;

import java.io.File;

public interface ICrashClient {
   int EVENT_TYPE_ADD_CRASH_STATS = 3;
   int EVENT_TYPE_CLIENT_PROCESS_LOG_GENERATED = 4;
   int EVENT_TYPE_CRASH_RESTARTING = 2;
   int EVENT_TYPE_LOG_GENERATED = 1;

   void onAddCrashStats(String var1, int var2, int var3);

   File onBeforeUploadLog(File var1);

   void onClientProcessLogGenerated(String var1, File var2, String var3);

   void onCrashRestarting(boolean var1);

   String onGetCallbackInfo(String var1, boolean var2);

   void onLogGenerated(File var1, String var2);
}
