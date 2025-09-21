package kotlin.reflect.jvm.internal.impl.protobuf;

import java.io.IOException;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.util.NoSuchElementException;

class LiteralByteString extends ByteString {
   protected final byte[] bytes;
   private int hash = 0;

   LiteralByteString(byte[] var1) {
      this.bytes = var1;
   }

   static int hashCode(int var0, byte[] var1, int var2, int var3) {
      for (int var4 = var2; var4 < var2 + var3; var4++) {
         var0 = var0 * 31 + var1[var4];
      }

      return var0;
   }

   public byte byteAt(int var1) {
      return this.bytes[var1];
   }

   @Override
   protected void copyToInternal(byte[] var1, int var2, int var3, int var4) {
      System.arraycopy(this.bytes, var2, var1, var3, var4);
   }

   @Override
   public boolean equals(Object var1) {
      if (var1 == this) {
         return true;
      } else if (!(var1 instanceof ByteString)) {
         return false;
      } else if (this.size() != ((ByteString)var1).size()) {
         return false;
      } else if (this.size() == 0) {
         return true;
      } else if (var1 instanceof LiteralByteString) {
         return this.equalsRange((LiteralByteString)var1, 0, this.size());
      } else if (var1 instanceof RopeByteString) {
         return var1.equals(this);
      } else {
         String var2 = String.valueOf(String.valueOf(var1.getClass()));
         var1 = new StringBuilder(var2.length() + 49);
         var1.append("Has a new type of ByteString been created? Found ");
         var1.append(var2);
         throw new IllegalArgumentException(var1.toString());
      }
   }

   boolean equalsRange(LiteralByteString var1, int var2, int var3) {
      if (var3 <= var1.size()) {
         if (var2 + var3 <= var1.size()) {
            byte[] var7 = this.bytes;
            byte[] var6 = var1.bytes;
            int var5 = this.getOffsetIntoBytes();
            int var12 = this.getOffsetIntoBytes();

            for (int var11 = var1.getOffsetIntoBytes() + var2; var12 < var5 + var3; var11++) {
               if (var7[var12] != var6[var11]) {
                  return false;
               }

               var12++;
            }

            return true;
         } else {
            int var4 = var1.size();
            StringBuilder var9 = new StringBuilder(59);
            var9.append("Ran off end of other: ");
            var9.append(var2);
            var9.append(", ");
            var9.append(var3);
            var9.append(", ");
            var9.append(var4);
            throw new IllegalArgumentException(var9.toString());
         }
      } else {
         var2 = this.size();
         StringBuilder var8 = new StringBuilder(40);
         var8.append("Length too large: ");
         var8.append(var3);
         var8.append(var2);
         throw new IllegalArgumentException(var8.toString());
      }
   }

   protected int getOffsetIntoBytes() {
      return 0;
   }

   @Override
   protected int getTreeDepth() {
      return 0;
   }

   @Override
   public int hashCode() {
      int var2 = this.hash;
      int var1 = var2;
      if (var2 == 0) {
         var1 = this.size();
         var2 = this.partialHash(var1, 0, var1);
         var1 = var2;
         if (var2 == 0) {
            var1 = 1;
         }

         this.hash = var1;
      }

      return var1;
   }

   @Override
   protected boolean isBalanced() {
      return true;
   }

   @Override
   public boolean isValidUtf8() {
      int var1 = this.getOffsetIntoBytes();
      return Utf8.isValidUtf8(this.bytes, var1, this.size() + var1);
   }

   @Override
   public ByteString.ByteIterator iterator() {
      return new LiteralByteString.LiteralByteIterator(this);
   }

   @Override
   public CodedInputStream newCodedInput() {
      return CodedInputStream.newInstance(this);
   }

   @Override
   protected int partialHash(int var1, int var2, int var3) {
      return hashCode(var1, this.bytes, this.getOffsetIntoBytes() + var2, var3);
   }

   @Override
   protected int partialIsValidUtf8(int var1, int var2, int var3) {
      var2 = this.getOffsetIntoBytes() + var2;
      return Utf8.partialIsValidUtf8(var1, this.bytes, var2, var3 + var2);
   }

   @Override
   protected int peekCachedHashCode() {
      return this.hash;
   }

   @Override
   public int size() {
      return this.bytes.length;
   }

   @Override
   public String toString(String var1) throws UnsupportedEncodingException {
      return new String(this.bytes, this.getOffsetIntoBytes(), this.size(), var1);
   }

   @Override
   void writeToInternal(OutputStream var1, int var2, int var3) throws IOException {
      var1.write(this.bytes, this.getOffsetIntoBytes() + var2, var3);
   }

   private class LiteralByteIterator implements ByteString.ByteIterator {
      private final int limit;
      private int position;
      final LiteralByteString this$0;

      private LiteralByteIterator(LiteralByteString var1) {
         this.this$0 = var1;
         this.position = 0;
         this.limit = var1.size();
      }

      @Override
      public boolean hasNext() {
         boolean var1;
         if (this.position < this.limit) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public Byte next() {
         return this.nextByte();
      }

      @Override
      public byte nextByte() {
         int var2;
         byte[] var3;
         try {
            var3 = this.this$0.bytes;
            var2 = this.position++;
         } catch (ArrayIndexOutOfBoundsException var4) {
            throw new NoSuchElementException(var4.getMessage());
         }

         return var3[var2];
      }

      @Override
      public void remove() {
         throw new UnsupportedOperationException();
      }
   }
}
