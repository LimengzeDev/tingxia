package kotlin.reflect.jvm.internal.impl.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Stack;

class RopeByteString extends ByteString {
   private static final int[] minLengthByDepth;
   private int hash = 0;
   private final ByteString left;
   private final int leftLength;
   private final ByteString right;
   private final int totalLength;
   private final int treeDepth;

   static {
      ArrayList var4 = new ArrayList();
      int var0 = 1;
      byte var1 = 1;

      while (true) {
         byte var2 = var1;
         if (var0 <= 0) {
            var4.add(Integer.MAX_VALUE);
            minLengthByDepth = new int[var4.size()];
            var0 = 0;

            while (true) {
               int[] var3 = minLengthByDepth;
               if (var0 >= var3.length) {
                  return;
               }

               var3[var0] = (Integer)var4.get(var0);
               var0++;
            }
         }

         var4.add(var0);
         var1 = (byte)var0;
         var0 += var2;
      }
   }

   private RopeByteString(ByteString var1, ByteString var2) {
      this.left = var1;
      this.right = var2;
      int var3 = var1.size();
      this.leftLength = var3;
      this.totalLength = var3 + var2.size();
      this.treeDepth = Math.max(var1.getTreeDepth(), var2.getTreeDepth()) + 1;
   }

   static ByteString concatenate(ByteString var0, ByteString var1) {
      RopeByteString var4;
      if (var0 instanceof RopeByteString) {
         var4 = (RopeByteString)var0;
      } else {
         var4 = null;
      }

      if (((ByteString)var1).size() != 0) {
         if (var0.size() != 0) {
            int var2 = var0.size() + ((ByteString)var1).size();
            if (var2 < 128) {
               var0 = concatenateBytes(var0, (ByteString)var1);
               return var0;
            }

            if (var4 != null && var4.right.size() + ((ByteString)var1).size() < 128) {
               LiteralByteString var6 = concatenateBytes(var4.right, (ByteString)var1);
               var1 = new RopeByteString(var4.left, var6);
            } else {
               if (var4 == null || var4.left.getTreeDepth() <= var4.right.getTreeDepth() || var4.getTreeDepth() <= ((ByteString)var1).getTreeDepth()) {
                  int var3 = Math.max(var0.getTreeDepth(), ((ByteString)var1).getTreeDepth());
                  if (var2 >= minLengthByDepth[var3 + 1]) {
                     var0 = new RopeByteString(var0, (ByteString)var1);
                  } else {
                     var0 = new RopeByteString.Balancer().balance(var0, (ByteString)var1);
                  }

                  return var0;
               }

               RopeByteString var5 = new RopeByteString(var4.right, (ByteString)var1);
               var1 = new RopeByteString(var4.left, var5);
            }
         }

         var0 = (ByteString)var1;
      }

      return var0;
   }

   private static LiteralByteString concatenateBytes(ByteString var0, ByteString var1) {
      int var2 = var0.size();
      int var3 = var1.size();
      byte[] var4 = new byte[var2 + var3];
      var0.copyTo(var4, 0, 0, var2);
      var1.copyTo(var4, 0, var2, var3);
      return new LiteralByteString(var4);
   }

   private boolean equalsFragments(ByteString var1) {
      RopeByteString.PieceIterator var11 = new RopeByteString.PieceIterator(this);
      LiteralByteString var10 = (LiteralByteString)var11.next();
      RopeByteString.PieceIterator var12 = new RopeByteString.PieceIterator(var1);
      LiteralByteString var13 = (LiteralByteString)var12.next();
      int var3 = 0;
      int var2 = 0;
      int var4 = 0;

      while (true) {
         int var7 = var10.size() - var3;
         int var6 = var13.size() - var2;
         int var5 = Math.min(var7, var6);
         boolean var9;
         if (var3 == 0) {
            var9 = var10.equalsRange(var13, var2, var5);
         } else {
            var9 = var13.equalsRange(var10, var3, var5);
         }

         if (!var9) {
            return false;
         }

         var4 += var5;
         int var8 = this.totalLength;
         if (var4 >= var8) {
            if (var4 == var8) {
               return true;
            }

            throw new IllegalStateException();
         }

         if (var5 == var7) {
            var10 = (LiteralByteString)var11.next();
            var3 = 0;
         } else {
            var3 += var5;
         }

         if (var5 == var6) {
            var13 = (LiteralByteString)var12.next();
            var2 = 0;
         } else {
            var2 += var5;
         }
      }
   }

   @Override
   protected void copyToInternal(byte[] var1, int var2, int var3, int var4) {
      int var5 = this.leftLength;
      if (var2 + var4 <= var5) {
         this.left.copyToInternal(var1, var2, var3, var4);
      } else if (var2 >= var5) {
         this.right.copyToInternal(var1, var2 - var5, var3, var4);
      } else {
         var5 -= var2;
         this.left.copyToInternal(var1, var2, var3, var5);
         this.right.copyToInternal(var1, 0, var3 + var5, var4 - var5);
      }
   }

   @Override
   public boolean equals(Object var1) {
      if (var1 == this) {
         return true;
      } else if (!(var1 instanceof ByteString)) {
         return false;
      } else {
         var1 = var1;
         if (this.totalLength != var1.size()) {
            return false;
         } else if (this.totalLength == 0) {
            return true;
         } else {
            if (this.hash != 0) {
               int var2 = var1.peekCachedHashCode();
               if (var2 != 0 && this.hash != var2) {
                  return false;
               }
            }

            return this.equalsFragments(var1);
         }
      }
   }

   @Override
   protected int getTreeDepth() {
      return this.treeDepth;
   }

   @Override
   public int hashCode() {
      int var2 = this.hash;
      int var1 = var2;
      if (var2 == 0) {
         var1 = this.totalLength;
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
      boolean var1;
      if (this.totalLength >= minLengthByDepth[this.treeDepth]) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   @Override
   public boolean isValidUtf8() {
      ByteString var3 = this.left;
      int var1 = this.leftLength;
      boolean var2 = false;
      var1 = var3.partialIsValidUtf8(0, 0, var1);
      var3 = this.right;
      if (var3.partialIsValidUtf8(var1, 0, var3.size()) == 0) {
         var2 = true;
      }

      return var2;
   }

   @Override
   public ByteString.ByteIterator iterator() {
      return new RopeByteString.RopeByteIterator(this);
   }

   @Override
   public CodedInputStream newCodedInput() {
      return CodedInputStream.newInstance(new RopeByteString.RopeInputStream(this));
   }

   @Override
   protected int partialHash(int var1, int var2, int var3) {
      int var4 = this.leftLength;
      if (var2 + var3 <= var4) {
         return this.left.partialHash(var1, var2, var3);
      } else if (var2 >= var4) {
         return this.right.partialHash(var1, var2 - var4, var3);
      } else {
         var4 -= var2;
         var1 = this.left.partialHash(var1, var2, var4);
         return this.right.partialHash(var1, 0, var3 - var4);
      }
   }

   @Override
   protected int partialIsValidUtf8(int var1, int var2, int var3) {
      int var4 = this.leftLength;
      if (var2 + var3 <= var4) {
         return this.left.partialIsValidUtf8(var1, var2, var3);
      } else if (var2 >= var4) {
         return this.right.partialIsValidUtf8(var1, var2 - var4, var3);
      } else {
         var4 -= var2;
         var1 = this.left.partialIsValidUtf8(var1, var2, var4);
         return this.right.partialIsValidUtf8(var1, 0, var3 - var4);
      }
   }

   @Override
   protected int peekCachedHashCode() {
      return this.hash;
   }

   @Override
   public int size() {
      return this.totalLength;
   }

   @Override
   public String toString(String var1) throws UnsupportedEncodingException {
      return new String(this.toByteArray(), var1);
   }

   @Override
   void writeToInternal(OutputStream var1, int var2, int var3) throws IOException {
      int var4 = this.leftLength;
      if (var2 + var3 <= var4) {
         this.left.writeToInternal(var1, var2, var3);
      } else if (var2 >= var4) {
         this.right.writeToInternal(var1, var2 - var4, var3);
      } else {
         var4 -= var2;
         this.left.writeToInternal(var1, var2, var4);
         this.right.writeToInternal(var1, 0, var3 - var4);
      }
   }

   private static class Balancer {
      private final Stack<ByteString> prefixesStack = new Stack<>();

      private Balancer() {
      }

      private ByteString balance(ByteString var1, ByteString var2) {
         this.doBalance(var1);
         this.doBalance(var2);
         var1 = this.prefixesStack.pop();

         while (!this.prefixesStack.isEmpty()) {
            var1 = new RopeByteString(this.prefixesStack.pop(), var1);
         }

         return var1;
      }

      private void doBalance(ByteString var1) {
         if (var1.isBalanced()) {
            this.insert(var1);
         } else {
            if (!(var1 instanceof RopeByteString)) {
               String var4 = String.valueOf(String.valueOf(var1.getClass()));
               StringBuilder var2 = new StringBuilder(var4.length() + 49);
               var2.append("Has a new type of ByteString been created? Found ");
               var2.append(var4);
               throw new IllegalArgumentException(var2.toString());
            }

            RopeByteString var3 = (RopeByteString)var1;
            this.doBalance(var3.left);
            this.doBalance(var3.right);
         }
      }

      private int getDepthBinForLength(int var1) {
         int var2 = Arrays.binarySearch(RopeByteString.minLengthByDepth, var1);
         var1 = var2;
         if (var2 < 0) {
            var1 = -(var2 + 1) - 1;
         }

         return var1;
      }

      private void insert(ByteString var1) {
         int var3 = this.getDepthBinForLength(var1.size());
         int var2 = RopeByteString.minLengthByDepth[var3 + 1];
         if (!this.prefixesStack.isEmpty() && this.prefixesStack.peek().size() < var2) {
            var2 = RopeByteString.minLengthByDepth[var3];
            Object var4 = this.prefixesStack.pop();

            while (!this.prefixesStack.isEmpty() && this.prefixesStack.peek().size() < var2) {
               var4 = new RopeByteString(this.prefixesStack.pop(), (ByteString)var4);
            }

            for (var1 = new RopeByteString((ByteString)var4, var1); !this.prefixesStack.isEmpty(); var1 = new RopeByteString(this.prefixesStack.pop(), var1)) {
               var2 = this.getDepthBinForLength(var1.size());
               var2 = RopeByteString.minLengthByDepth[var2 + 1];
               if (this.prefixesStack.peek().size() >= var2) {
                  break;
               }
            }

            this.prefixesStack.push(var1);
         } else {
            this.prefixesStack.push(var1);
         }
      }
   }

   private static class PieceIterator implements Iterator<LiteralByteString> {
      private final Stack<RopeByteString> breadCrumbs = new Stack<>();
      private LiteralByteString next;

      private PieceIterator(ByteString var1) {
         this.next = this.getLeafByLeft(var1);
      }

      private LiteralByteString getLeafByLeft(ByteString var1) {
         while (var1 instanceof RopeByteString) {
            RopeByteString var2 = (RopeByteString)var1;
            this.breadCrumbs.push(var2);
            var1 = var2.left;
         }

         return (LiteralByteString)var1;
      }

      private LiteralByteString getNextNonEmptyLeaf() {
         while (!this.breadCrumbs.isEmpty()) {
            LiteralByteString var1 = this.getLeafByLeft(this.breadCrumbs.pop().right);
            if (!var1.isEmpty()) {
               return var1;
            }
         }

         return null;
      }

      @Override
      public boolean hasNext() {
         boolean var1;
         if (this.next != null) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public LiteralByteString next() {
         LiteralByteString var1 = this.next;
         if (var1 != null) {
            this.next = this.getNextNonEmptyLeaf();
            return var1;
         } else {
            throw new NoSuchElementException();
         }
      }

      @Override
      public void remove() {
         throw new UnsupportedOperationException();
      }
   }

   private class RopeByteIterator implements ByteString.ByteIterator {
      private ByteString.ByteIterator bytes;
      int bytesRemaining;
      private final RopeByteString.PieceIterator pieces;
      final RopeByteString this$0;

      private RopeByteIterator(RopeByteString var1) {
         this.this$0 = var1;
         RopeByteString.PieceIterator var2 = new RopeByteString.PieceIterator(var1);
         this.pieces = var2;
         this.bytes = var2.next().iterator();
         this.bytesRemaining = var1.size();
      }

      @Override
      public boolean hasNext() {
         boolean var1;
         if (this.bytesRemaining > 0) {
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
         if (!this.bytes.hasNext()) {
            this.bytes = this.pieces.next().iterator();
         }

         this.bytesRemaining--;
         return this.bytes.nextByte();
      }

      @Override
      public void remove() {
         throw new UnsupportedOperationException();
      }
   }

   private class RopeInputStream extends InputStream {
      private LiteralByteString currentPiece;
      private int currentPieceIndex;
      private int currentPieceOffsetInRope;
      private int currentPieceSize;
      private int mark;
      private RopeByteString.PieceIterator pieceIterator;
      final RopeByteString this$0;

      public RopeInputStream(RopeByteString var1) {
         this.this$0 = var1;
         this.initialize();
      }

      private void advanceIfCurrentPieceFullyRead() {
         if (this.currentPiece != null) {
            int var1 = this.currentPieceIndex;
            int var2 = this.currentPieceSize;
            if (var1 == var2) {
               this.currentPieceOffsetInRope += var2;
               this.currentPieceIndex = 0;
               if (this.pieceIterator.hasNext()) {
                  LiteralByteString var3 = this.pieceIterator.next();
                  this.currentPiece = var3;
                  this.currentPieceSize = var3.size();
               } else {
                  this.currentPiece = null;
                  this.currentPieceSize = 0;
               }
            }
         }
      }

      private void initialize() {
         RopeByteString.PieceIterator var1 = new RopeByteString.PieceIterator(this.this$0);
         this.pieceIterator = var1;
         LiteralByteString var2 = var1.next();
         this.currentPiece = var2;
         this.currentPieceSize = var2.size();
         this.currentPieceIndex = 0;
         this.currentPieceOffsetInRope = 0;
      }

      private int readSkipInternal(byte[] var1, int var2, int var3) {
         int var5 = var3;

         while (var5 > 0) {
            this.advanceIfCurrentPieceFullyRead();
            if (this.currentPiece == null) {
               if (var5 == var3) {
                  return -1;
               }
               break;
            }

            int var6 = Math.min(this.currentPieceSize - this.currentPieceIndex, var5);
            int var4 = var2;
            if (var1 != null) {
               this.currentPiece.copyTo(var1, this.currentPieceIndex, var2, var6);
               var4 = var2 + var6;
            }

            this.currentPieceIndex += var6;
            var5 -= var6;
            var2 = var4;
         }

         return var3 - var5;
      }

      @Override
      public int available() throws IOException {
         int var2 = this.currentPieceOffsetInRope;
         int var1 = this.currentPieceIndex;
         return this.this$0.size() - (var2 + var1);
      }

      @Override
      public void mark(int var1) {
         this.mark = this.currentPieceOffsetInRope + this.currentPieceIndex;
      }

      @Override
      public boolean markSupported() {
         return true;
      }

      @Override
      public int read() throws IOException {
         this.advanceIfCurrentPieceFullyRead();
         LiteralByteString var2 = this.currentPiece;
         if (var2 == null) {
            return -1;
         } else {
            int var1 = this.currentPieceIndex++;
            return var2.byteAt(var1) & 0xFF;
         }
      }

      @Override
      public int read(byte[] var1, int var2, int var3) {
         Objects.requireNonNull(var1);
         if (var2 >= 0 && var3 >= 0 && var3 <= var1.length - var2) {
            return this.readSkipInternal(var1, var2, var3);
         } else {
            throw new IndexOutOfBoundsException();
         }
      }

      // $VF: Could not create synchronized statement, marking monitor enters and exits
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      @Override
      public void reset() {
         synchronized (this){} // $VF: monitorenter 

         try {
            this.initialize();
            this.readSkipInternal(null, 0, this.mark);
         } finally {
            // $VF: monitorexit
         }
      }

      @Override
      public long skip(long var1) {
         if (var1 >= 0L) {
            long var3 = var1;
            if (var1 > 2147483647L) {
               var3 = 2147483647L;
            }

            return (long)this.readSkipInternal(null, 0, (int)var3);
         } else {
            throw new IndexOutOfBoundsException();
         }
      }
   }
}
