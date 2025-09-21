package com.umeng.commonsdk.utils;

import java.io.File;

public interface FileLockCallback {
   boolean onFileLock(File var1, int var2);

   boolean onFileLock(String var1);

   boolean onFileLock(String var1, Object var2);
}
