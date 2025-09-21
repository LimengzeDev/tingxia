package org.jaudiotagger.tag.datatype;

import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.CoderResult;
import java.nio.charset.CodingErrorAction;
import java.util.logging.Logger;
import org.jaudiotagger.tag.InvalidDataTypeException;
import org.jaudiotagger.tag.TagOptionSingleton;
import org.jaudiotagger.tag.id3.AbstractTagFrameBody;
import org.jaudiotagger.tag.id3.valuepair.TextEncoding;

public class TextEncodedStringNullTerminated extends AbstractString {
   public TextEncodedStringNullTerminated(String var1, AbstractTagFrameBody var2) {
      super(var1, var2);
   }

   public TextEncodedStringNullTerminated(String var1, AbstractTagFrameBody var2, String var3) {
      super(var1, var2, var3);
   }

   public TextEncodedStringNullTerminated(TextEncodedStringNullTerminated var1) {
      super(var1);
   }

   @Override
   public boolean equals(Object var1) {
      boolean var2;
      if (var1 instanceof TextEncodedStringNullTerminated && super.equals(var1)) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   protected String getTextEncodingCharSet() {
      byte var1 = this.getBody().getTextEncoding();
      String var2 = TextEncoding.getInstanceOf().getValueForId(var1);
      Logger var4 = logger;
      StringBuilder var3 = new StringBuilder();
      var3.append("text encoding:");
      var3.append((int)var1);
      var3.append(" charset:");
      var3.append(var2);
      var4.finest(var3.toString());
      return var2;
   }

   @Override
   public void readByteArray(byte[] var1, int var2) throws InvalidDataTypeException {
      if (var2 >= var1.length) {
         throw new InvalidDataTypeException("Unable to find null terminated string");
      } else {
         Logger var8 = logger;
         StringBuilder var9 = new StringBuilder();
         var9.append("Reading from array starting from offset:");
         var9.append(var2);
         var8.finer(var9.toString());
         String var18 = this.getTextEncodingCharSet();
         CharsetDecoder var16 = Charset.forName(var18).newDecoder();
         ByteBuffer var10 = ByteBuffer.wrap(var1, var2, var1.length - var2);
         boolean var7 = var18.equals("ISO-8859-1");
         int var5 = 0;
         boolean var4;
         if (!var7 && !var18.equals("UTF-8")) {
            var4 = false;
         } else {
            var4 = true;
         }

         int var3;
         while (true) {
            if (!var10.hasRemaining()) {
               var3 = 0;
               break;
            }

            if (var10.get() == 0) {
               if (var4) {
                  ((Buffer)var10).mark();
                  ((Buffer)var10).reset();
                  var3 = var10.position() - 1;
                  Logger var26 = logger;
                  var9 = new StringBuilder();
                  var9.append("Null terminator found starting at:");
                  var9.append(var3);
                  var26.finest(var9.toString());
               } else if (var10.hasRemaining()) {
                  if (var10.get() != 0) {
                     continue;
                  }

                  ((Buffer)var10).mark();
                  ((Buffer)var10).reset();
                  var3 = var10.position() - 2;
                  Logger var20 = logger;
                  StringBuilder var27 = new StringBuilder();
                  var27.append("UTF16:Null terminator found starting  at:");
                  var27.append(var3);
                  var20.finest(var27.toString());
               } else {
                  ((Buffer)var10).mark();
                  ((Buffer)var10).reset();
                  var3 = var10.position() - 1;
                  Logger var28 = logger;
                  var9 = new StringBuilder();
                  var9.append("UTF16:Should be two null terminator marks but only found one starting at:");
                  var9.append(var3);
                  var28.warning(var9.toString());
               }

               var5 = 1;
               break;
            } else if (!var4 && var10.hasRemaining()) {
               var10.get();
            }
         }

         if (var5) {
            Logger var29 = logger;
            var9 = new StringBuilder();
            var9.append("End Position is:");
            var9.append(var3);
            var9.append("Offset:");
            var9.append(var2);
            var29.finest(var9.toString());
            int var6 = var3 - var2;
            var5 = var6 + 1;
            var3 = var5;
            if (!var4) {
               var3 = var5 + 1;
            }

            this.setSize(var3);
            Logger var30 = logger;
            var9 = new StringBuilder();
            var9.append("Text size is:");
            var9.append(var6);
            var30.finest(var9.toString());
            if (var6 == 0) {
               this.value = "";
            } else {
               ByteBuffer var24 = ByteBuffer.wrap(var1, var2, var6).slice();
               CharBuffer var12 = CharBuffer.allocate(var6);
               var16.reset();
               CoderResult var25 = var16.decode(var24, var12, true);
               if (var25.isError()) {
                  Logger var31 = logger;
                  StringBuilder var11 = new StringBuilder();
                  var11.append("Problem decoding text encoded null terminated string:");
                  var11.append(var25.toString());
                  var31.warning(var11.toString());
               }

               var16.flush(var12);
               ((Buffer)var12).flip();
               this.value = var12.toString();
            }

            Logger var13 = logger;
            StringBuilder var17 = new StringBuilder();
            var17.append("Read NullTerminatedString:");
            var17.append(this.value);
            var17.append(" size inc terminator:");
            var17.append(var3);
            var13.config(var17.toString());
         } else {
            throw new InvalidDataTypeException("Unable to find null terminated string");
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   @Override
   public byte[] writeByteArray() {
      Logger var2 = logger;
      StringBuilder var1 = new StringBuilder();
      var1.append("Writing NullTerminatedString.");
      var1.append(this.value);
      var2.config(var1.toString());
      String var41 = this.getTextEncodingCharSet();
      String var39 = var41;

      label288: {
         CharacterCodingException var10000;
         label292: {
            label293: {
               try {
                  if (var41.equals("UTF-16")) {
                     break label293;
                  }
               } catch (CharacterCodingException var38) {
                  var10000 = var38;
                  boolean var10001 = false;
                  break label292;
               }

               var39 = var41;

               CharsetEncoder var3;
               try {
                  var3 = Charset.forName(var41).newEncoder();
               } catch (CharacterCodingException var37) {
                  var10000 = var37;
                  boolean var57 = false;
                  break label292;
               }

               var39 = var41;

               try {
                  var3.onMalformedInput(CodingErrorAction.IGNORE);
               } catch (CharacterCodingException var36) {
                  var10000 = var36;
                  boolean var58 = false;
                  break label292;
               }

               var39 = var41;

               try {
                  var3.onUnmappableCharacter(CodingErrorAction.IGNORE);
               } catch (CharacterCodingException var35) {
                  var10000 = var35;
                  boolean var59 = false;
                  break label292;
               }

               var39 = var41;

               StringBuilder var4;
               try {
                  var4 = new StringBuilder;
               } catch (CharacterCodingException var34) {
                  var10000 = var34;
                  boolean var60 = false;
                  break label292;
               }

               var39 = var41;

               try {
                  var4./* $VF: Unable to resugar constructor */<init>();
               } catch (CharacterCodingException var33) {
                  var10000 = var33;
                  boolean var61 = false;
                  break label292;
               }

               var39 = var41;

               try {
                  var4.append((String)this.value);
               } catch (CharacterCodingException var32) {
                  var10000 = var32;
                  boolean var62 = false;
                  break label292;
               }

               var39 = var41;

               try {
                  var4.append('\u0000');
               } catch (CharacterCodingException var31) {
                  var10000 = var31;
                  boolean var63 = false;
                  break label292;
               }

               var39 = var41;

               try {
                  var51 = var3.encode(CharBuffer.wrap(var4.toString()));
               } catch (CharacterCodingException var30) {
                  var10000 = var30;
                  boolean var64 = false;
                  break label292;
               }

               var39 = var41;

               try {
                  var45 = new byte[var51.limit()];
               } catch (CharacterCodingException var29) {
                  var10000 = var29;
                  boolean var65 = false;
                  break label292;
               }

               var39 = var41;

               try {
                  var51.get(var45, 0, var51.limit());
               } catch (CharacterCodingException var28) {
                  var10000 = var28;
                  boolean var66 = false;
                  break label292;
               }

               var40 = var45;
               break label288;
            }

            var39 = var41;

            label294: {
               try {
                  if (TagOptionSingleton.getInstance().isEncodeUTF16BomAsLittleEndian()) {
                     break label294;
                  }
               } catch (CharacterCodingException var27) {
                  var10000 = var27;
                  boolean var67 = false;
                  break label292;
               }

               String var42 = "UTF-16BE";
               var39 = var42;

               CharsetEncoder var52;
               try {
                  var52 = Charset.forName("UTF-16BE").newEncoder();
               } catch (CharacterCodingException var26) {
                  var10000 = var26;
                  boolean var68 = false;
                  break label292;
               }

               var39 = var42;

               try {
                  var52.onMalformedInput(CodingErrorAction.IGNORE);
               } catch (CharacterCodingException var25) {
                  var10000 = var25;
                  boolean var69 = false;
                  break label292;
               }

               var39 = var42;

               try {
                  var52.onUnmappableCharacter(CodingErrorAction.IGNORE);
               } catch (CharacterCodingException var24) {
                  var10000 = var24;
                  boolean var70 = false;
                  break label292;
               }

               var39 = var42;

               StringBuilder var46;
               try {
                  var46 = new StringBuilder;
               } catch (CharacterCodingException var23) {
                  var10000 = var23;
                  boolean var71 = false;
                  break label292;
               }

               var39 = var42;

               try {
                  var46./* $VF: Unable to resugar constructor */<init>();
               } catch (CharacterCodingException var22) {
                  var10000 = var22;
                  boolean var72 = false;
                  break label292;
               }

               var39 = var42;

               try {
                  var46.append('\ufeff');
               } catch (CharacterCodingException var21) {
                  var10000 = var21;
                  boolean var73 = false;
                  break label292;
               }

               var39 = var42;

               try {
                  var46.append((String)this.value);
               } catch (CharacterCodingException var20) {
                  var10000 = var20;
                  boolean var74 = false;
                  break label292;
               }

               var39 = var42;

               try {
                  var46.append('\u0000');
               } catch (CharacterCodingException var19) {
                  var10000 = var19;
                  boolean var75 = false;
                  break label292;
               }

               var39 = var42;

               try {
                  var53 = var52.encode(CharBuffer.wrap(var46.toString()));
               } catch (CharacterCodingException var18) {
                  var10000 = var18;
                  boolean var76 = false;
                  break label292;
               }

               var39 = var42;

               try {
                  var47 = new byte[var53.limit()];
               } catch (CharacterCodingException var17) {
                  var10000 = var17;
                  boolean var77 = false;
                  break label292;
               }

               var39 = var42;

               try {
                  var53.get(var47, 0, var53.limit());
               } catch (CharacterCodingException var16) {
                  var10000 = var16;
                  boolean var78 = false;
                  break label292;
               }

               var40 = var47;
               break label288;
            }

            String var43 = "UTF-16LE";
            var39 = var43;

            CharsetEncoder var54;
            try {
               var54 = Charset.forName("UTF-16LE").newEncoder();
            } catch (CharacterCodingException var15) {
               var10000 = var15;
               boolean var79 = false;
               break label292;
            }

            var39 = var43;

            try {
               var54.onMalformedInput(CodingErrorAction.IGNORE);
            } catch (CharacterCodingException var14) {
               var10000 = var14;
               boolean var80 = false;
               break label292;
            }

            var39 = var43;

            try {
               var54.onUnmappableCharacter(CodingErrorAction.IGNORE);
            } catch (CharacterCodingException var13) {
               var10000 = var13;
               boolean var81 = false;
               break label292;
            }

            var39 = var43;

            StringBuilder var48;
            try {
               var48 = new StringBuilder;
            } catch (CharacterCodingException var12) {
               var10000 = var12;
               boolean var82 = false;
               break label292;
            }

            var39 = var43;

            try {
               var48./* $VF: Unable to resugar constructor */<init>();
            } catch (CharacterCodingException var11) {
               var10000 = var11;
               boolean var83 = false;
               break label292;
            }

            var39 = var43;

            try {
               var48.append('\ufeff');
            } catch (CharacterCodingException var10) {
               var10000 = var10;
               boolean var84 = false;
               break label292;
            }

            var39 = var43;

            try {
               var48.append((String)this.value);
            } catch (CharacterCodingException var9) {
               var10000 = var9;
               boolean var85 = false;
               break label292;
            }

            var39 = var43;

            try {
               var48.append('\u0000');
            } catch (CharacterCodingException var8) {
               var10000 = var8;
               boolean var86 = false;
               break label292;
            }

            var39 = var43;

            try {
               var55 = var54.encode(CharBuffer.wrap(var48.toString()));
            } catch (CharacterCodingException var7) {
               var10000 = var7;
               boolean var87 = false;
               break label292;
            }

            var39 = var43;

            try {
               var49 = new byte[var55.limit()];
            } catch (CharacterCodingException var6) {
               var10000 = var6;
               boolean var88 = false;
               break label292;
            }

            var39 = var43;

            try {
               var55.get(var49, 0, var55.limit());
            } catch (CharacterCodingException var5) {
               var10000 = var5;
               boolean var89 = false;
               break label292;
            }

            var40 = var49;
            break label288;
         }

         CharacterCodingException var50 = var10000;
         Logger var56 = logger;
         StringBuilder var44 = new StringBuilder();
         var44.append(var50.getMessage());
         var44.append(":");
         var44.append(var39);
         var44.append(":");
         var44.append(this.value);
         var56.severe(var44.toString());
         throw new RuntimeException(var50);
      }

      this.setSize(var40.length);
      return var40;
   }
}
