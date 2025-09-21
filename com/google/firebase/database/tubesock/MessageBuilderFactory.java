package com.google.firebase.database.tubesock;

import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.CoderResult;
import java.nio.charset.CodingErrorAction;
import java.util.ArrayList;
import java.util.List;

class MessageBuilderFactory {
   static MessageBuilderFactory.Builder builder(byte var0) {
      return (MessageBuilderFactory.Builder)(var0 == 2 ? new MessageBuilderFactory.BinaryBuilder() : new MessageBuilderFactory.TextBuilder());
   }

   static class BinaryBuilder implements MessageBuilderFactory.Builder {
      private int pendingByteCount = 0;
      private List<byte[]> pendingBytes = new ArrayList<>();

      @Override
      public boolean appendBytes(byte[] var1) {
         this.pendingBytes.add(var1);
         this.pendingByteCount += var1.length;
         return true;
      }

      @Override
      public WebSocketMessage toMessage() {
         byte[] var4 = new byte[this.pendingByteCount];
         int var1 = 0;

         for (int var2 = 0; var1 < this.pendingBytes.size(); var1++) {
            byte[] var3 = this.pendingBytes.get(var1);
            System.arraycopy(var3, 0, var4, var2, var3.length);
            var2 += var3.length;
         }

         return new WebSocketMessage(var4);
      }
   }

   interface Builder {
      boolean appendBytes(byte[] var1);

      WebSocketMessage toMessage();
   }

   static class TextBuilder implements MessageBuilderFactory.Builder {
      private static ThreadLocal<CharsetDecoder> localDecoder = new ThreadLocal<CharsetDecoder>() {
         protected CharsetDecoder initialValue() {
            CharsetDecoder var1 = Charset.forName("UTF8").newDecoder();
            var1.onMalformedInput(CodingErrorAction.REPORT);
            var1.onUnmappableCharacter(CodingErrorAction.REPORT);
            return var1;
         }
      };
      private static ThreadLocal<CharsetEncoder> localEncoder = new ThreadLocal<CharsetEncoder>() {
         protected CharsetEncoder initialValue() {
            CharsetEncoder var1 = Charset.forName("UTF8").newEncoder();
            var1.onMalformedInput(CodingErrorAction.REPORT);
            var1.onUnmappableCharacter(CodingErrorAction.REPORT);
            return var1;
         }
      };
      private StringBuilder builder = new StringBuilder();
      private ByteBuffer carryOver;

      private String decodeString(byte[] var1) {
         try {
            ByteBuffer var3 = ByteBuffer.wrap(var1);
            return localDecoder.get().decode(var3).toString();
         } catch (CharacterCodingException var2) {
            return null;
         }
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      private String decodeStringStreaming(byte[] var1) {
         int var2;
         ByteBuffer var4;
         try {
            var4 = this.getBuffer(var1);
            var2 = (int)((float)var4.remaining() * localDecoder.get().averageCharsPerByte());
            var11 = CharBuffer.allocate(var2);
         } catch (CharacterCodingException var8) {
            boolean var10001 = false;
            return null;
         }

         while (true) {
            CoderResult var3;
            try {
               var3 = localDecoder.get().decode(var4, var11, false);
               if (var3.isError()) {
                  return null;
               }
            } catch (CharacterCodingException var6) {
               boolean var14 = false;
               break;
            }

            label57: {
               try {
                  if (var3.isUnderflow()) {
                     if (var4.remaining() > 0) {
                        this.carryOver = var4;
                     }
                     break label57;
                  }
               } catch (CharacterCodingException var10) {
                  boolean var15 = false;
                  break;
               }

               try {
                  if (!var3.isOverflow()) {
                     continue;
                  }
               } catch (CharacterCodingException var9) {
                  boolean var16 = false;
                  break;
               }

               var2 = var2 * 2 + 1;

               try {
                  var12 = CharBuffer.allocate(var2);
                  ((Buffer)var11).flip();
                  var12.put(var11);
               } catch (CharacterCodingException var7) {
                  boolean var17 = false;
                  break;
               }

               var11 = var12;
               continue;
            }

            try {
               CharBuffer var13 = CharBuffer.wrap(var11);
               localEncoder.get().encode(var13);
               ((Buffer)var11).flip();
               return var11.toString();
            } catch (CharacterCodingException var5) {
               boolean var18 = false;
               break;
            }
         }

         return null;
      }

      private ByteBuffer getBuffer(byte[] var1) {
         ByteBuffer var2 = this.carryOver;
         if (var2 != null) {
            var2 = ByteBuffer.allocate(var1.length + var2.remaining());
            var2.put(this.carryOver);
            this.carryOver = null;
            var2.put(var1);
            ((Buffer)var2).flip();
            return var2;
         } else {
            return ByteBuffer.wrap(var1);
         }
      }

      @Override
      public boolean appendBytes(byte[] var1) {
         String var2 = this.decodeString(var1);
         if (var2 != null) {
            this.builder.append(var2);
            return true;
         } else {
            return false;
         }
      }

      @Override
      public WebSocketMessage toMessage() {
         return this.carryOver != null ? null : new WebSocketMessage(this.builder.toString());
      }
   }
}
