package top.zibin.luban;

import java.io.File;

public interface OnCompressListener {
   void onError(int var1, Throwable var2);

   void onStart();

   void onSuccess(int var1, File var2);
}
