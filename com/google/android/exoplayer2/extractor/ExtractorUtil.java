package com.google.android.exoplayer2.extractor;

import com.google.android.exoplayer2.ParserException;
import java.io.EOFException;
import java.io.IOException;
import org.checkerframework.dataflow.qual.Pure;

public final class ExtractorUtil {
   private ExtractorUtil() {
   }

   @Pure
   public static void checkContainerInput(boolean var0, String var1) throws ParserException {
      if (!var0) {
         throw ParserException.createForMalformedContainer(var1, null);
      }
   }

   public static boolean peekFullyQuietly(ExtractorInput var0, byte[] var1, int var2, int var3, boolean var4) throws IOException {
      try {
         return var0.peekFully(var1, var2, var3, var4);
      } catch (EOFException var6) {
         if (var4) {
            return false;
         } else {
            throw var6;
         }
      }
   }

   public static int peekToLength(ExtractorInput var0, byte[] var1, int var2, int var3) throws IOException {
      int var4 = 0;

      while (var4 < var3) {
         int var5 = var0.peek(var1, var2 + var4, var3 - var4);
         if (var5 == -1) {
            break;
         }

         var4 += var5;
      }

      return var4;
   }

   public static boolean readFullyQuietly(ExtractorInput var0, byte[] var1, int var2, int var3) throws IOException {
      try {
         var0.readFully(var1, var2, var3);
         return true;
      } catch (EOFException var4) {
         return false;
      }
   }

   public static boolean skipFullyQuietly(ExtractorInput var0, int var1) throws IOException {
      try {
         var0.skipFully(var1);
         return true;
      } catch (EOFException var2) {
         return false;
      }
   }
}
