package com.google.firebase.database.connection;

import java.util.List;

public class RangeMerge {
   private final List<String> optExclusiveStart;
   private final List<String> optInclusiveEnd;
   private final Object snap;

   public RangeMerge(List<String> var1, List<String> var2, Object var3) {
      this.optExclusiveStart = var1;
      this.optInclusiveEnd = var2;
      this.snap = var3;
   }

   public List<String> getOptExclusiveStart() {
      return this.optExclusiveStart;
   }

   public List<String> getOptInclusiveEnd() {
      return this.optInclusiveEnd;
   }

   public Object getSnap() {
      return this.snap;
   }
}
