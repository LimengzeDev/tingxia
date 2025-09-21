package com.google.common.base;

@ElementTypesAreNonnullByDefault
interface PatternCompiler {
   CommonPattern compile(String var1);

   boolean isPcreLike();
}
