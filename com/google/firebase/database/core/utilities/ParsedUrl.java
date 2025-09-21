package com.google.firebase.database.core.utilities;

import com.google.firebase.database.core.Path;
import com.google.firebase.database.core.RepoInfo;

public final class ParsedUrl {
   public Path path;
   public RepoInfo repoInfo;

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         var1 = var1;
         return !this.repoInfo.equals(var1.repoInfo) ? false : this.path.equals(var1.path);
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      return this.repoInfo.hashCode() * 31 + this.path.hashCode();
   }
}
