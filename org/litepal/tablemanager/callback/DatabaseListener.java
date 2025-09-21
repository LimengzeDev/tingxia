package org.litepal.tablemanager.callback;

public interface DatabaseListener {
   void onCreate();

   void onUpgrade(int var1, int var2);
}
