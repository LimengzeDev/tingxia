package com.danikula.videocache;

import com.danikula.videocache.file.DiskUsage;
import com.danikula.videocache.file.FileNameGenerator;
import com.danikula.videocache.headers.HeaderInjector;
import com.danikula.videocache.sourcestorage.SourceInfoStorage;
import java.io.File;

class Config {
   public final File cacheRoot;
   public final DiskUsage diskUsage;
   public final FileNameGenerator fileNameGenerator;
   public final HeaderInjector headerInjector;
   public final SourceInfoStorage sourceInfoStorage;

   Config(File var1, FileNameGenerator var2, DiskUsage var3, SourceInfoStorage var4, HeaderInjector var5) {
      this.cacheRoot = var1;
      this.fileNameGenerator = var2;
      this.diskUsage = var3;
      this.sourceInfoStorage = var4;
      this.headerInjector = var5;
   }

   File generateCacheFile(String var1) {
      var1 = this.fileNameGenerator.generate(var1);
      return new File(this.cacheRoot, var1);
   }
}
