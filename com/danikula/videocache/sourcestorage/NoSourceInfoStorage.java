package com.danikula.videocache.sourcestorage;

import com.danikula.videocache.SourceInfo;

public class NoSourceInfoStorage implements SourceInfoStorage {
   @Override
   public SourceInfo get(String var1) {
      return null;
   }

   @Override
   public void put(String var1, SourceInfo var2) {
   }

   @Override
   public void release() {
   }
}
