package kotlin.io.encoding

import java.io.IOException
import java.io.OutputStream

private class EncodeOutputStream(output: OutputStream, base64: Base64) : OutputStream {
   private final val base64: Base64
   private final val byteBuffer: ByteArray
   private final var byteBufferLength: Int
   private final var isClosed: Boolean
   private final var lineLength: Int
   private final val output: OutputStream
   private final val symbolBuffer: ByteArray

   init {
      this.output = var1;
      this.base64 = var2;
      var var3: Byte;
      if (var2.isMimeScheme$kotlin_stdlib()) {
         var3 = 76;
      } else {
         var3 = -1;
      }

      this.lineLength = var3;
      this.symbolBuffer = new byte[1024];
      this.byteBuffer = new byte[3];
   }

   private fun checkOpen() {
      if (this.isClosed) {
         throw new IOException("The output stream is closed.");
      }
   }

   private fun copyIntoByteBuffer(source: ByteArray, startIndex: Int, endIndex: Int): Int {
      var3 = Math.min(3 - this.byteBufferLength, var3 - var2);
      ArraysKt.copyInto(var1, this.byteBuffer, this.byteBufferLength, var2, var2 + var3);
      var2 = this.byteBufferLength + var3;
      this.byteBufferLength += var3;
      if (var2 == 3) {
         this.encodeByteBufferIntoOutput();
      }

      return var3;
   }

   private fun encodeByteBufferIntoOutput() {
      var var1: Boolean;
      if (this.encodeIntoOutput(this.byteBuffer, 0, this.byteBufferLength) == 4) {
         var1 = true;
      } else {
         var1 = false;
      }

      if (var1) {
         this.byteBufferLength = 0;
      } else {
         throw new IllegalStateException("Check failed.".toString());
      }
   }

   private fun encodeIntoOutput(source: ByteArray, startIndex: Int, endIndex: Int): Int {
      var3 = this.base64.encodeIntoByteArray(var1, this.symbolBuffer, 0, var2, var3);
      if (this.lineLength == 0) {
         this.output.write(Base64.Default.getMimeLineSeparatorSymbols$kotlin_stdlib());
         this.lineLength = 76;
         var var4: Boolean;
         if (var3 <= 76) {
            var4 = true;
         } else {
            var4 = false;
         }

         if (!var4) {
            throw new IllegalStateException("Check failed.".toString());
         }
      }

      this.output.write(this.symbolBuffer, 0, var3);
      this.lineLength -= var3;
      return var3;
   }

   public override fun close() {
      if (!this.isClosed) {
         this.isClosed = true;
         if (this.byteBufferLength != 0) {
            this.encodeByteBufferIntoOutput();
         }

         this.output.close();
      }
   }

   public override fun flush() {
      this.checkOpen();
      this.output.flush();
   }

   public override fun write(b: Int) {
      this.checkOpen();
      var var4: ByteArray = this.byteBuffer;
      var var2: Int = this.byteBufferLength;
      var var3: Int = this.byteBufferLength + 1;
      this.byteBufferLength++;
      var4[var2] = (byte)var1;
      if (var3 == 3) {
         this.encodeByteBufferIntoOutput();
      }
   }

   public override fun write(source: ByteArray, offset: Int, length: Int) {
      this.checkOpen();
      if (var2 >= 0 && var3 >= 0) {
         var var5: Int = var2 + var3;
         if (var2 + var3 <= var1.length) {
            if (var3 == 0) {
               return;
            }

            var var10: Boolean;
            if (this.byteBufferLength < 3) {
               var10 = 1;
            } else {
               var10 = 0;
            }

            if (var10) {
               var10 = var2;
               if (this.byteBufferLength != 0) {
                  var10 = var2 + this.copyIntoByteBuffer(var1, var2, var5);
                  if (this.byteBufferLength != 0) {
                     return;
                  }
               }

               while (var10 + 3 <= var5) {
                  if (this.base64.isMimeScheme$kotlin_stdlib()) {
                     var2 = this.lineLength;
                  } else {
                     var2 = this.symbolBuffer.length;
                  }

                  var2 = Math.min(var2 / 4, (var5 - var10) / 3);
                  var var12: Int = var2 * 3 + var10;
                  var var9: Boolean;
                  if (this.encodeIntoOutput(var1, var10, var2 * 3 + var10) == var2 * 4) {
                     var9 = true;
                  } else {
                     var9 = false;
                  }

                  if (!var9) {
                     throw new IllegalStateException("Check failed.".toString());
                  }

                  var10 = var12;
               }

               ArraysKt.copyInto(var1, this.byteBuffer, 0, var10, var5);
               this.byteBufferLength = var5 - var10;
               return;
            }

            throw new IllegalStateException("Check failed.".toString());
         }
      }

      var var6: StringBuilder = new StringBuilder();
      var6.append("offset: ");
      var6.append(var2);
      var6.append(", length: ");
      var6.append(var3);
      var6.append(", source size: ");
      var6.append(var1.length);
      throw new IndexOutOfBoundsException(var6.toString());
   }
}
