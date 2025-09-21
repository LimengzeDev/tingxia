package kotlin.reflect.jvm.internal.impl.protobuf;

import java.util.NoSuchElementException;

class BoundedByteString extends LiteralByteString {
   private final int bytesLength;
   private final int bytesOffset;

   BoundedByteString(byte[] var1, int var2, int var3) {
      super(var1);
      if (var2 >= 0) {
         if (var3 >= 0) {
            if ((long)var2 + (long)var3 <= (long)var1.length) {
               this.bytesOffset = var2;
               this.bytesLength = var3;
            } else {
               StringBuilder var6 = new StringBuilder(48);
               var6.append("Offset+Length too large: ");
               var6.append(var2);
               var6.append("+");
               var6.append(var3);
               throw new IllegalArgumentException(var6.toString());
            }
         } else {
            StringBuilder var5 = new StringBuilder(29);
            var5.append("Length too small: ");
            var5.append(var2);
            throw new IllegalArgumentException(var5.toString());
         }
      } else {
         StringBuilder var4 = new StringBuilder(29);
         var4.append("Offset too small: ");
         var4.append(var2);
         throw new IllegalArgumentException(var4.toString());
      }
   }

   @Override
   public byte byteAt(int var1) {
      if (var1 >= 0) {
         if (var1 < this.size()) {
            return this.bytes[this.bytesOffset + var1];
         } else {
            int var2 = this.size();
            StringBuilder var4 = new StringBuilder(41);
            var4.append("Index too large: ");
            var4.append(var1);
            var4.append(", ");
            var4.append(var2);
            throw new ArrayIndexOutOfBoundsException(var4.toString());
         }
      } else {
         StringBuilder var3 = new StringBuilder(28);
         var3.append("Index too small: ");
         var3.append(var1);
         throw new ArrayIndexOutOfBoundsException(var3.toString());
      }
   }

   @Override
   protected void copyToInternal(byte[] var1, int var2, int var3, int var4) {
      System.arraycopy(this.bytes, this.getOffsetIntoBytes() + var2, var1, var3, var4);
   }

   @Override
   protected int getOffsetIntoBytes() {
      return this.bytesOffset;
   }

   @Override
   public ByteString.ByteIterator iterator() {
      return new BoundedByteString.BoundedByteIterator(this);
   }

   @Override
   public int size() {
      return this.bytesLength;
   }

   private class BoundedByteIterator implements ByteString.ByteIterator {
      private final int limit;
      private int position;
      final BoundedByteString this$0;

      private BoundedByteIterator(BoundedByteString var1) {
         this.this$0 = var1;
         int var2 = var1.getOffsetIntoBytes();
         this.position = var2;
         this.limit = var2 + var1.size();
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
         if (this.position < this.limit) {
            byte[] var2 = this.this$0.bytes;
            int var1 = this.position++;
            return var2[var1];
         } else {
            throw new NoSuchElementException();
         }
      }

      @Override
      public void remove() {
         throw new UnsupportedOperationException();
      }
   }
}
