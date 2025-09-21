package com.google.common.cache;

@ElementTypesAreNonnullByDefault
public enum RemovalCause {
   COLLECTED {
      @Override
      boolean wasEvicted() {
         return true;
      }
   },
   EXPIRED {
      @Override
      boolean wasEvicted() {
         return true;
      }
   },
   EXPLICIT {
      @Override
      boolean wasEvicted() {
         return false;
      }
   },
   REPLACED {
      @Override
      boolean wasEvicted() {
         return false;
      }
   },
   SIZE {
      @Override
      boolean wasEvicted() {
         return true;
      }
   };
   private static final RemovalCause[] $VALUES = $values();

   private RemovalCause() {
   }

   abstract boolean wasEvicted();
}
