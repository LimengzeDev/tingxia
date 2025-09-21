package com.danikula.videocache.sourcestorage;

import android.content.Context;

public class SourceInfoStorageFactory {
   public static SourceInfoStorage newEmptySourceInfoStorage() {
      return new NoSourceInfoStorage();
   }

   public static SourceInfoStorage newSourceInfoStorage(Context var0) {
      return new DatabaseSourceInfoStorage(var0);
   }
}
