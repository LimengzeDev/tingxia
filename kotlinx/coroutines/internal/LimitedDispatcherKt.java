package kotlinx.coroutines.internal

internal fun Int.checkParallelism() {
   var var1: Boolean = true;
   if (var0 < 1) {
      var1 = false;
   }

   if (!var1) {
      var var2: StringBuilder = new StringBuilder();
      var2.append("Expected positive parallelism level, but got ");
      var2.append(var0);
      throw new IllegalArgumentException(var2.toString().toString());
   }
}

