package com.google.ar.core;

import com.google.ar.core.exceptions.FatalException;
import java.nio.ByteBuffer;

final class k extends com.google.ar.core.dependencies.a {
   final ArImage a;
   private final long b;
   private final int c;

   public k(ArImage var1, long var2, int var4) {
      this.a = var1;
      this.b = var2;
      this.c = var4;
   }

   public final ByteBuffer getBuffer() {
      ArImage var1 = this.a;
      return ArImage.-$$Nest$mnativeGetBuffer(var1, ArImage.-$$Nest$fgetsession(var1).nativeWrapperHandle, this.b, this.c).asReadOnlyBuffer();
   }

   public final int getPixelStride() {
      ArImage var2 = this.a;
      int var1 = ArImage.-$$Nest$mnativeGetPixelStride(var2, ArImage.-$$Nest$fgetsession(var2).nativeWrapperHandle, this.b, this.c);
      if (var1 != -1) {
         return var1;
      } else {
         throw new FatalException("Unknown error in ArImage.Plane.getPixelStride().");
      }
   }

   public final int getRowStride() {
      ArImage var2 = this.a;
      int var1 = ArImage.-$$Nest$mnativeGetRowStride(var2, ArImage.-$$Nest$fgetsession(var2).nativeWrapperHandle, this.b, this.c);
      if (var1 != -1) {
         return var1;
      } else {
         throw new FatalException("Unknown error in ArImage.Plane.getRowStride().");
      }
   }
}
