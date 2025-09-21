package com.danikula.videocache.sourcestorage;

import com.danikula.videocache.SourceInfo;

public interface SourceInfoStorage {
   SourceInfo get(String var1);

   void put(String var1, SourceInfo var2);

   void release();
}
