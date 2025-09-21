package com.google.firebase.database.connection;

import com.google.android.gms.tasks.Task;
import java.util.List;
import java.util.Map;

public interface PersistentConnection {
   void compareAndPut(List<String> var1, Object var2, String var3, RequestResultCallback var4);

   Task<Object> get(List<String> var1, Map<String, Object> var2);

   void initialize();

   void interrupt(String var1);

   boolean isInterrupted(String var1);

   void listen(List<String> var1, Map<String, Object> var2, ListenHashProvider var3, Long var4, RequestResultCallback var5);

   void merge(List<String> var1, Map<String, Object> var2, RequestResultCallback var3);

   void onDisconnectCancel(List<String> var1, RequestResultCallback var2);

   void onDisconnectMerge(List<String> var1, Map<String, Object> var2, RequestResultCallback var3);

   void onDisconnectPut(List<String> var1, Object var2, RequestResultCallback var3);

   void purgeOutstandingWrites();

   void put(List<String> var1, Object var2, RequestResultCallback var3);

   void refreshAppCheckToken();

   void refreshAppCheckToken(String var1);

   void refreshAuthToken();

   void refreshAuthToken(String var1);

   void resume(String var1);

   void shutdown();

   void unlisten(List<String> var1, Map<String, Object> var2);

   public interface Delegate {
      void onConnect();

      void onConnectionStatus(boolean var1);

      void onDataUpdate(List<String> var1, Object var2, boolean var3, Long var4);

      void onDisconnect();

      void onRangeMergeUpdate(List<String> var1, List<RangeMerge> var2, Long var3);

      void onServerInfoUpdate(Map<String, Object> var1);
   }
}
