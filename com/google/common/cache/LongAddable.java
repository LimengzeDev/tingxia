package com.google.common.cache;

@ElementTypesAreNonnullByDefault
interface LongAddable {
   void add(long var1);

   void increment();

   long sum();
}
