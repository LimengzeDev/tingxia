package com.google.firebase.database.connection;

import java.util.Collections;
import java.util.List;

public class CompoundHash {
   private final List<String> hashes;
   private final List<List<String>> posts;

   public CompoundHash(List<List<String>> var1, List<String> var2) {
      if (var1.size() == var2.size() - 1) {
         this.posts = var1;
         this.hashes = var2;
      } else {
         throw new IllegalArgumentException("Number of posts need to be n-1 for n hashes in CompoundHash");
      }
   }

   public List<String> getHashes() {
      return Collections.unmodifiableList(this.hashes);
   }

   public List<List<String>> getPosts() {
      return Collections.unmodifiableList(this.posts);
   }
}
