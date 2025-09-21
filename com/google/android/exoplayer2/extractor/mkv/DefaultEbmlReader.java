package com.google.android.exoplayer2.extractor.mkv;

import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.util.Assertions;
import java.io.IOException;
import java.util.ArrayDeque;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

final class DefaultEbmlReader implements EbmlReader {
   private static final int ELEMENT_STATE_READ_CONTENT = 2;
   private static final int ELEMENT_STATE_READ_CONTENT_SIZE = 1;
   private static final int ELEMENT_STATE_READ_ID = 0;
   private static final int MAX_ID_BYTES = 4;
   private static final int MAX_INTEGER_ELEMENT_SIZE_BYTES = 8;
   private static final int MAX_LENGTH_BYTES = 8;
   private static final int VALID_FLOAT32_ELEMENT_SIZE_BYTES = 4;
   private static final int VALID_FLOAT64_ELEMENT_SIZE_BYTES = 8;
   private long elementContentSize;
   private int elementId;
   private int elementState;
   private final ArrayDeque<DefaultEbmlReader.MasterElement> masterElementsStack;
   private EbmlProcessor processor;
   private final byte[] scratch = new byte[8];
   private final VarintReader varintReader;

   public DefaultEbmlReader() {
      this.masterElementsStack = new ArrayDeque<>();
      this.varintReader = new VarintReader();
   }

   @RequiresNonNull({"processor"})
   private long maybeResyncToNextLevel1Element(ExtractorInput var1) throws IOException {
      var1.resetPeekPosition();

      while (true) {
         var1.peekFully(this.scratch, 0, 4);
         int var2 = VarintReader.parseUnsignedVarintLength(this.scratch[0]);
         if (var2 != -1 && var2 <= 4) {
            int var3 = (int)VarintReader.assembleVarint(this.scratch, var2, false);
            if (this.processor.isLevel1Element(var3)) {
               var1.skipFully(var2);
               return (long)var3;
            }
         }

         var1.skipFully(1);
      }
   }

   private double readFloat(ExtractorInput var1, int var2) throws IOException {
      long var5 = this.readInteger(var1, var2);
      double var3;
      if (var2 == 4) {
         var3 = (double)Float.intBitsToFloat((int)var5);
      } else {
         var3 = Double.longBitsToDouble(var5);
      }

      return var3;
   }

   private long readInteger(ExtractorInput var1, int var2) throws IOException {
      byte[] var6 = this.scratch;
      int var3 = 0;
      var1.readFully(var6, 0, var2);

      long var4;
      for (var4 = 0L; var3 < var2; var3++) {
         var4 = var4 << 8 | (long)(this.scratch[var3] & 255);
      }

      return var4;
   }

   private static String readString(ExtractorInput var0, int var1) throws IOException {
      if (var1 == 0) {
         return "";
      } else {
         byte[] var2 = new byte[var1];
         var0.readFully(var2, 0, var1);

         while (var1 > 0 && var2[var1 - 1] == 0) {
            var1--;
         }

         return new String(var2, 0, var1);
      }
   }

   @Override
   public void init(EbmlProcessor var1) {
      this.processor = var1;
   }

   @Override
   public boolean read(ExtractorInput var1) throws IOException {
      Assertions.checkStateNotNull(this.processor);

      while (true) {
         DefaultEbmlReader.MasterElement var7 = this.masterElementsStack.peek();
         if (var7 != null && var1.getPosition() >= var7.elementEndPosition) {
            this.processor.endMasterElement(this.masterElementsStack.pop().elementId);
            return true;
         }

         if (this.elementState == 0) {
            long var5 = this.varintReader.readUnsignedVarint(var1, true, false, 4);
            long var3 = var5;
            if (var5 == -2L) {
               var3 = this.maybeResyncToNextLevel1Element(var1);
            }

            if (var3 == -1L) {
               return false;
            }

            this.elementId = (int)var3;
            this.elementState = 1;
         }

         if (this.elementState == 1) {
            this.elementContentSize = this.varintReader.readUnsignedVarint(var1, false, true, 8);
            this.elementState = 2;
         }

         int var2 = this.processor.getElementType(this.elementId);
         if (var2 != 0) {
            if (var2 != 1) {
               if (var2 != 2) {
                  if (var2 != 3) {
                     if (var2 != 4) {
                        if (var2 == 5) {
                           long var15 = this.elementContentSize;
                           if (var15 != 4L && var15 != 8L) {
                              StringBuilder var11 = new StringBuilder(40);
                              var11.append("Invalid float size: ");
                              var11.append(var15);
                              throw ParserException.createForMalformedContainer(var11.toString(), null);
                           }

                           this.processor.floatElement(this.elementId, this.readFloat(var1, (int)var15));
                           this.elementState = 0;
                           return true;
                        }

                        StringBuilder var10 = new StringBuilder(32);
                        var10.append("Invalid element type ");
                        var10.append(var2);
                        throw ParserException.createForMalformedContainer(var10.toString(), null);
                     }

                     this.processor.binaryElement(this.elementId, (int)this.elementContentSize, var1);
                     this.elementState = 0;
                     return true;
                  }

                  long var14 = this.elementContentSize;
                  if (var14 <= 2147483647L) {
                     this.processor.stringElement(this.elementId, readString(var1, (int)var14));
                     this.elementState = 0;
                     return true;
                  }

                  StringBuilder var9 = new StringBuilder(41);
                  var9.append("String element size: ");
                  var9.append(var14);
                  throw ParserException.createForMalformedContainer(var9.toString(), null);
               }

               long var13 = this.elementContentSize;
               if (var13 <= 8L) {
                  this.processor.integerElement(this.elementId, this.readInteger(var1, (int)var13));
                  this.elementState = 0;
                  return true;
               }

               StringBuilder var8 = new StringBuilder(42);
               var8.append("Invalid integer size: ");
               var8.append(var13);
               throw ParserException.createForMalformedContainer(var8.toString(), null);
            }

            long var16 = var1.getPosition();
            long var12 = this.elementContentSize;
            this.masterElementsStack.push(new DefaultEbmlReader.MasterElement(this.elementId, var12 + var16));
            this.processor.startMasterElement(this.elementId, var16, this.elementContentSize);
            this.elementState = 0;
            return true;
         }

         var1.skipFully((int)this.elementContentSize);
         this.elementState = 0;
      }
   }

   @Override
   public void reset() {
      this.elementState = 0;
      this.masterElementsStack.clear();
      this.varintReader.reset();
   }

   private static final class MasterElement {
      private final long elementEndPosition;
      private final int elementId;

      private MasterElement(int var1, long var2) {
         this.elementId = var1;
         this.elementEndPosition = var2;
      }
   }
}
