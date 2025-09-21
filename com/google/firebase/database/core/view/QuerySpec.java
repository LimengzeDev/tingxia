package com.google.firebase.database.core.view;

import com.google.firebase.database.core.Path;
import com.google.firebase.database.snapshot.Index;
import java.util.Map;

public final class QuerySpec {
   private final QueryParams params;
   private final Path path;

   public QuerySpec(Path var1, QueryParams var2) {
      this.path = var1;
      this.params = var2;
   }

   public static QuerySpec defaultQueryAtPath(Path var0) {
      return new QuerySpec(var0, QueryParams.DEFAULT_PARAMS);
   }

   public static QuerySpec fromPathAndQueryObject(Path var0, Map<String, Object> var1) {
      return new QuerySpec(var0, QueryParams.fromQueryObject(var1));
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         var1 = var1;
         return !this.path.equals(var1.path) ? false : this.params.equals(var1.params);
      } else {
         return false;
      }
   }

   public Index getIndex() {
      return this.params.getIndex();
   }

   public QueryParams getParams() {
      return this.params;
   }

   public Path getPath() {
      return this.path;
   }

   @Override
   public int hashCode() {
      return this.path.hashCode() * 31 + this.params.hashCode();
   }

   public boolean isDefault() {
      return this.params.isDefault();
   }

   public boolean loadsAllData() {
      return this.params.loadsAllData();
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append(this.path);
      var1.append(":");
      var1.append(this.params);
      return var1.toString();
   }
}
