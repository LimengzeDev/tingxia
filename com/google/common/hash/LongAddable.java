package com.google.common.hash;

@ElementTypesAreNonnullByDefault
interface LongAddable {
   void add(long var1);

   void increment();

   long sum();
}
