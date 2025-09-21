package com.bumptech.glide.load.engine.prefill;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

final class PreFillQueue {
   private final Map<PreFillType, Integer> bitmapsPerType;
   private int bitmapsRemaining;
   private int keyIndex;
   private final List<PreFillType> keyList;

   public PreFillQueue(Map<PreFillType, Integer> var1) {
      this.bitmapsPerType = var1;
      this.keyList = new ArrayList<>(var1.keySet());

      for (Integer var2 : var1.values()) {
         this.bitmapsRemaining = this.bitmapsRemaining + var2;
      }
   }

   public int getSize() {
      return this.bitmapsRemaining;
   }

   public boolean isEmpty() {
      boolean var1;
      if (this.bitmapsRemaining == 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public PreFillType remove() {
      PreFillType var3 = this.keyList.get(this.keyIndex);
      Integer var2 = this.bitmapsPerType.get(var3);
      if (var2 == 1) {
         this.bitmapsPerType.remove(var3);
         this.keyList.remove(this.keyIndex);
      } else {
         this.bitmapsPerType.put(var3, var2 - 1);
      }

      this.bitmapsRemaining--;
      int var1;
      if (this.keyList.isEmpty()) {
         var1 = 0;
      } else {
         var1 = (this.keyIndex + 1) % this.keyList.size();
      }

      this.keyIndex = var1;
      return var3;
   }
}
