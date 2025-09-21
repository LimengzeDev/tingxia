package com.efs.sdk.pa;

import android.content.Context;
import android.view.View;

public interface PA {
   void enableDumpToFile(String var1);

   void enableLog(boolean var1);

   int endCalFPS(String var1);

   long endCalTime(String var1);

   void registerPAANRListener(Context var1, PAANRListener var2);

   void registerPAANRListener(Context var1, PAANRListener var2, long var3);

   void registerPAANRListener(Context var1, PAANRListener var2, long var3, Thread var5);

   void registerPAMsgListener(PAMsgListener var1);

   void start();

   void startCalFPS(String var1, View var2);

   void startCalTime(String var1);

   void stop();

   void unRegisterPAMsgListener();

   void unregisterPAANRListener();
}
