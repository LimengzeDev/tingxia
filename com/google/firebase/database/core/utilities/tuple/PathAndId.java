package com.google.firebase.database.core.utilities.tuple;

import com.google.firebase.database.core.Path;

public class PathAndId {
   private long id;
   private Path path;

   public PathAndId(Path var1, long var2) {
      this.path = var1;
      this.id = var2;
   }

   public long getId() {
      return this.id;
   }

   public Path getPath() {
      return this.path;
   }
}
