package com.google.firebase.platforminfo;

import javax.annotation.Nonnull;

abstract class LibraryVersion {
   static LibraryVersion create(String var0, String var1) {
      return new AutoValue_LibraryVersion(var0, var1);
   }

   @Nonnull
   public abstract String getLibraryName();

   @Nonnull
   public abstract String getVersion();
}
