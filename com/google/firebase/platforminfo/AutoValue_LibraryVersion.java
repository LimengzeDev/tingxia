package com.google.firebase.platforminfo;

import java.util.Objects;
import javax.annotation.Nonnull;

final class AutoValue_LibraryVersion extends LibraryVersion {
   private final String libraryName;
   private final String version;

   AutoValue_LibraryVersion(String var1, String var2) {
      Objects.requireNonNull(var1, "Null libraryName");
      this.libraryName = var1;
      Objects.requireNonNull(var2, "Null version");
      this.version = var2;
   }

   @Override
   public boolean equals(Object var1) {
      boolean var2 = true;
      if (var1 == this) {
         return true;
      } else if (!(var1 instanceof LibraryVersion)) {
         return false;
      } else {
         var1 = var1;
         if (!this.libraryName.equals(var1.getLibraryName()) || !this.version.equals(var1.getVersion())) {
            var2 = false;
         }

         return var2;
      }
   }

   @Nonnull
   @Override
   public String getLibraryName() {
      return this.libraryName;
   }

   @Nonnull
   @Override
   public String getVersion() {
      return this.version;
   }

   @Override
   public int hashCode() {
      return (this.libraryName.hashCode() ^ 1000003) * 1000003 ^ this.version.hashCode();
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("LibraryVersion{libraryName=");
      var1.append(this.libraryName);
      var1.append(", version=");
      var1.append(this.version);
      var1.append("}");
      return var1.toString();
   }
}
