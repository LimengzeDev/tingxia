package com.google.common.collect;

@ElementTypesAreNonnullByDefault
public enum BoundType {
   CLOSED(true),
   OPEN(false);

   private static final BoundType[] $VALUES = $values();
   final boolean inclusive;

   private BoundType(boolean var3) {
      this.inclusive = var3;
   }

   static BoundType forBoolean(boolean var0) {
      BoundType var1;
      if (var0) {
         var1 = CLOSED;
      } else {
         var1 = OPEN;
      }

      return var1;
   }
}
