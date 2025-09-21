package top.zibin.luban;

import java.io.File;

public interface OnNewCompressListener {
   void onError(String var1, Throwable var2);

   void onStart();

   void onSuccess(String var1, File var2);
}
