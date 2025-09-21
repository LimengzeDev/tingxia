package com.google.ar.core;

import java.util.LinkedHashMap;
import java.util.Map.Entry;

final class l extends LinkedHashMap {
   l() {
      super(1, 0.75F, true);
   }

   @Override
   protected final boolean removeEldestEntry(Entry var1) {
      return this.size() > 10;
   }
}
