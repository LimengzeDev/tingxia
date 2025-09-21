package com.airbnb.lottie.parser.moshi;

import java.io.EOFException;
import java.io.IOException;
import java.util.Objects;
import okio.Buffer;
import okio.BufferedSource;
import okio.ByteString;

final class JsonUtf8Reader extends JsonReader {
   private static final ByteString CLOSING_BLOCK_COMMENT = ByteString.encodeUtf8("*/");
   private static final ByteString DOUBLE_QUOTE_OR_SLASH = ByteString.encodeUtf8("\"\\");
   private static final ByteString LINEFEED_OR_CARRIAGE_RETURN = ByteString.encodeUtf8("\n\r");
   private static final long MIN_INCOMPLETE_INTEGER = -922337203685477580L;
   private static final int NUMBER_CHAR_DECIMAL = 3;
   private static final int NUMBER_CHAR_DIGIT = 2;
   private static final int NUMBER_CHAR_EXP_DIGIT = 7;
   private static final int NUMBER_CHAR_EXP_E = 5;
   private static final int NUMBER_CHAR_EXP_SIGN = 6;
   private static final int NUMBER_CHAR_FRACTION_DIGIT = 4;
   private static final int NUMBER_CHAR_NONE = 0;
   private static final int NUMBER_CHAR_SIGN = 1;
   private static final int PEEKED_BEGIN_ARRAY = 3;
   private static final int PEEKED_BEGIN_OBJECT = 1;
   private static final int PEEKED_BUFFERED = 11;
   private static final int PEEKED_BUFFERED_NAME = 15;
   private static final int PEEKED_DOUBLE_QUOTED = 9;
   private static final int PEEKED_DOUBLE_QUOTED_NAME = 13;
   private static final int PEEKED_END_ARRAY = 4;
   private static final int PEEKED_END_OBJECT = 2;
   private static final int PEEKED_EOF = 18;
   private static final int PEEKED_FALSE = 6;
   private static final int PEEKED_LONG = 16;
   private static final int PEEKED_NONE = 0;
   private static final int PEEKED_NULL = 7;
   private static final int PEEKED_NUMBER = 17;
   private static final int PEEKED_SINGLE_QUOTED = 8;
   private static final int PEEKED_SINGLE_QUOTED_NAME = 12;
   private static final int PEEKED_TRUE = 5;
   private static final int PEEKED_UNQUOTED = 10;
   private static final int PEEKED_UNQUOTED_NAME = 14;
   private static final ByteString SINGLE_QUOTE_OR_SLASH = ByteString.encodeUtf8("'\\");
   private static final ByteString UNQUOTED_STRING_TERMINALS = ByteString.encodeUtf8("{}[]:, \n\t\r\f/\\;#=");
   private final Buffer buffer;
   private int peeked = 0;
   private long peekedLong;
   private int peekedNumberLength;
   private String peekedString;
   private final BufferedSource source;

   JsonUtf8Reader(BufferedSource var1) {
      Objects.requireNonNull(var1, "source == null");
      this.source = var1;
      this.buffer = var1.buffer();
      this.pushScope(6);
   }

   private void checkLenient() throws IOException {
      if (!this.lenient) {
         throw this.syntaxError("Use JsonReader.setLenient(true) to accept malformed JSON");
      }
   }

   private int doPeek() throws IOException {
      int var1 = this.scopes[this.stackSize - 1];
      if (var1 == 1) {
         this.scopes[this.stackSize - 1] = 2;
      } else if (var1 == 2) {
         int var7 = this.nextNonWhitespace(true);
         this.buffer.readByte();
         if (var7 != 44) {
            if (var7 != 59) {
               if (var7 == 93) {
                  this.peeked = 4;
                  return 4;
               }

               throw this.syntaxError("Unterminated array");
            }

            this.checkLenient();
         }
      } else {
         if (var1 == 3 || var1 == 5) {
            this.scopes[this.stackSize - 1] = 4;
            if (var1 == 5) {
               int var5 = this.nextNonWhitespace(true);
               this.buffer.readByte();
               if (var5 != 44) {
                  if (var5 != 59) {
                     if (var5 == 125) {
                        this.peeked = 2;
                        return 2;
                     }

                     throw this.syntaxError("Unterminated object");
                  }

                  this.checkLenient();
               }
            }

            int var6 = this.nextNonWhitespace(true);
            if (var6 != 34) {
               if (var6 != 39) {
                  if (var6 != 125) {
                     this.checkLenient();
                     if (this.isLiteral((char)var6)) {
                        this.peeked = 14;
                        return 14;
                     }

                     throw this.syntaxError("Expected name");
                  }

                  if (var1 != 5) {
                     this.buffer.readByte();
                     this.peeked = 2;
                     return 2;
                  }

                  throw this.syntaxError("Expected name");
               }

               this.buffer.readByte();
               this.checkLenient();
               this.peeked = 12;
               return 12;
            }

            this.buffer.readByte();
            this.peeked = 13;
            return 13;
         }

         if (var1 == 4) {
            this.scopes[this.stackSize - 1] = 5;
            int var2 = this.nextNonWhitespace(true);
            this.buffer.readByte();
            if (var2 != 58) {
               if (var2 != 61) {
                  throw this.syntaxError("Expected ':'");
               }

               this.checkLenient();
               if (this.source.request(1L) && this.buffer.getByte(0L) == 62) {
                  this.buffer.readByte();
               }
            }
         } else if (var1 == 6) {
            this.scopes[this.stackSize - 1] = 7;
         } else if (var1 == 7) {
            if (this.nextNonWhitespace(false) == -1) {
               this.peeked = 18;
               return 18;
            }

            this.checkLenient();
         } else if (var1 == 8) {
            throw new IllegalStateException("JsonReader is closed");
         }
      }

      int var8 = this.nextNonWhitespace(true);
      if (var8 != 34) {
         if (var8 != 39) {
            if (var8 != 44 && var8 != 59) {
               if (var8 == 91) {
                  this.buffer.readByte();
                  this.peeked = 3;
                  return 3;
               }

               if (var8 != 93) {
                  if (var8 != 123) {
                     var1 = this.peekKeyword();
                     if (var1 != 0) {
                        return var1;
                     }

                     var1 = this.peekNumber();
                     if (var1 != 0) {
                        return var1;
                     }

                     if (this.isLiteral(this.buffer.getByte(0L))) {
                        this.checkLenient();
                        this.peeked = 10;
                        return 10;
                     }

                     throw this.syntaxError("Expected value");
                  }

                  this.buffer.readByte();
                  this.peeked = 1;
                  return 1;
               }

               if (var1 == 1) {
                  this.buffer.readByte();
                  this.peeked = 4;
                  return 4;
               }
            }

            if (var1 != 1 && var1 != 2) {
               throw this.syntaxError("Unexpected value");
            } else {
               this.checkLenient();
               this.peeked = 7;
               return 7;
            }
         } else {
            this.checkLenient();
            this.buffer.readByte();
            this.peeked = 8;
            return 8;
         }
      } else {
         this.buffer.readByte();
         this.peeked = 9;
         return 9;
      }
   }

   private int findName(String var1, JsonReader.Options var2) {
      int var4 = var2.strings.length;

      for (int var3 = 0; var3 < var4; var3++) {
         if (var1.equals(var2.strings[var3])) {
            this.peeked = 0;
            this.pathNames[this.stackSize - 1] = var1;
            return var3;
         }
      }

      return -1;
   }

   private boolean isLiteral(int var1) throws IOException {
      if (var1 != 9 && var1 != 10 && var1 != 12 && var1 != 13 && var1 != 32) {
         if (var1 != 35) {
            if (var1 == 44) {
               return false;
            }

            if (var1 != 47 && var1 != 61) {
               if (var1 == 123 || var1 == 125 || var1 == 58) {
                  return false;
               }

               if (var1 != 59) {
                  switch (var1) {
                     case 91:
                     case 93:
                        return false;
                     case 92:
                        break;
                     default:
                        return true;
                  }
               }
            }
         }

         this.checkLenient();
      }

      return false;
   }

   private int nextNonWhitespace(boolean var1) throws IOException {
      while (true) {
         int var2 = 0;

         while (true) {
            BufferedSource var4 = this.source;
            int var3 = var2 + 1;
            if (!var4.request((long)var3)) {
               if (!var1) {
                  return -1;
               }

               throw new EOFException("End of input");
            }

            byte var5 = this.buffer.getByte((long)var2);
            if (var5 != 10 && var5 != 32 && var5 != 13 && var5 != 9) {
               this.buffer.skip((long)(var3 - 1));
               if (var5 == 47) {
                  if (!this.source.request(2L)) {
                     return var5;
                  }

                  this.checkLenient();
                  byte var6 = this.buffer.getByte(1L);
                  if (var6 != 42) {
                     if (var6 != 47) {
                        return var5;
                     }

                     this.buffer.readByte();
                     this.buffer.readByte();
                     this.skipToEndOfLine();
                     break;
                  }

                  this.buffer.readByte();
                  this.buffer.readByte();
                  if (this.skipToEndOfBlockComment()) {
                     break;
                  }

                  throw this.syntaxError("Unterminated comment");
               }

               if (var5 == 35) {
                  this.checkLenient();
                  this.skipToEndOfLine();
                  break;
               }

               return var5;
            }

            var2 = var3;
         }
      }
   }

   private String nextQuotedValue(ByteString var1) throws IOException {
      StringBuilder var4 = null;

      while (true) {
         long var2 = this.source.indexOfElement(var1);
         if (var2 == -1L) {
            throw this.syntaxError("Unterminated string");
         }

         if (this.buffer.getByte(var2) != 92) {
            if (var4 == null) {
               String var6 = this.buffer.readUtf8(var2);
               this.buffer.readByte();
               return var6;
            }

            var4.append(this.buffer.readUtf8(var2));
            this.buffer.readByte();
            return var4.toString();
         }

         StringBuilder var5 = var4;
         if (var4 == null) {
            var5 = new StringBuilder();
         }

         var5.append(this.buffer.readUtf8(var2));
         this.buffer.readByte();
         var5.append(this.readEscapeCharacter());
         var4 = var5;
      }
   }

   private String nextUnquotedValue() throws IOException {
      long var1 = this.source.indexOfElement(UNQUOTED_STRING_TERMINALS);
      String var3;
      if (var1 != -1L) {
         var3 = this.buffer.readUtf8(var1);
      } else {
         var3 = this.buffer.readUtf8();
      }

      return var3;
   }

   private int peekKeyword() throws IOException {
      byte var1 = this.buffer.getByte(0L);
      String var6;
      String var7;
      if (var1 == 116 || var1 == 84) {
         var1 = 5;
         var6 = "true";
         var7 = "TRUE";
      } else if (var1 != 102 && var1 != 70) {
         if (var1 != 110 && var1 != 78) {
            return 0;
         }

         var1 = 7;
         var6 = "null";
         var7 = "NULL";
      } else {
         var1 = 6;
         var6 = "false";
         var7 = "FALSE";
      }

      int var4 = var6.length();
      int var2 = 1;

      while (var2 < var4) {
         BufferedSource var8 = this.source;
         int var3 = var2 + 1;
         if (!var8.request((long)var3)) {
            return 0;
         }

         byte var5 = this.buffer.getByte((long)var2);
         if (var5 != var6.charAt(var2) && var5 != var7.charAt(var2)) {
            return 0;
         }

         var2 = var3;
      }

      if (this.source.request((long)(var4 + 1)) && this.isLiteral(this.buffer.getByte((long)var4))) {
         return 0;
      } else {
         this.buffer.skip((long)var4);
         this.peeked = var1;
         return var1;
      }
   }

   private int peekNumber() throws IOException {
      int var2 = 0;
      long var8 = 0L;
      int var4 = 0;
      byte var1 = 0;
      boolean var3 = true;
      boolean var5 = false;

      while (true) {
         BufferedSource var12 = this.source;
         int var6 = var4 + 1;
         if (!var12.request((long)var6)) {
            break;
         }

         label144: {
            byte var7 = this.buffer.getByte((long)var4);
            if (var7 != 43) {
               if (var7 == 69 || var7 == 101) {
                  if (var1 != 2 && var1 != 4) {
                     return var2;
                  }

                  var1 = 5;
                  break label144;
               }

               if (var7 != 45) {
                  if (var7 != 46) {
                     if (var7 >= 48 && var7 <= 57) {
                        if (var1 != 1 && var1 != 0) {
                           long var10;
                           boolean var15;
                           if (var1 == 2) {
                              if (var8 == 0L) {
                                 return var2;
                              }

                              var10 = 10L * var8 - (long)(var7 - 48);
                              long var16;
                              var2 = (var16 = var8 - -922337203685477580L) == 0L ? 0 : (var16 < 0L ? -1 : 1);
                              boolean var14;
                              if (var2 > 0 || var2 == 0 && var10 < var8) {
                                 var14 = true;
                              } else {
                                 var14 = false;
                              }

                              var15 = var3 & var14;
                           } else {
                              label159: {
                                 if (var1 == 3) {
                                    var2 = 0;
                                    var1 = 4;
                                    break label144;
                                 }

                                 if (var1 != 5) {
                                    var15 = var3;
                                    var10 = var8;
                                    if (var1 != 6) {
                                       break label159;
                                    }
                                 }

                                 var2 = 0;
                                 var1 = 7;
                                 break label144;
                              }
                           }

                           var2 = 0;
                           var3 = var15;
                           var8 = var10;
                        } else {
                           var8 = (long)(-(var7 - 48));
                           var2 = 0;
                           var1 = 2;
                        }
                        break label144;
                     }

                     if (this.isLiteral(var7)) {
                        return 0;
                     }
                     break;
                  }

                  if (var1 != 2) {
                     return var2;
                  }

                  var1 = 3;
                  break label144;
               }

               if (var1 == 0) {
                  var1 = 1;
                  var5 = true;
                  break label144;
               }

               if (var1 != 5) {
                  return var2;
               }
            } else if (var1 != 5) {
               return var2;
            }

            var1 = 6;
         }

         var4 = var6;
      }

      if (var1 != 2 || !var3 || var8 == Long.MIN_VALUE && !var5 || var8 == 0L && var5) {
         if (var1 != 2 && var1 != 4 && var1 != 7) {
            return 0;
         } else {
            this.peekedNumberLength = var4;
            this.peeked = 17;
            return 17;
         }
      } else {
         if (!var5) {
            var8 = -var8;
         }

         this.peekedLong = var8;
         this.buffer.skip((long)var4);
         this.peeked = 16;
         return 16;
      }
   }

   private char readEscapeCharacter() throws IOException {
      if (!this.source.request(1L)) {
         throw this.syntaxError("Unterminated escape sequence");
      } else {
         int var2 = this.buffer.readByte();
         if (var2 == 10 || var2 == 34 || var2 == 39 || var2 == 47 || var2 == 92) {
            return (char)var2;
         } else if (var2 == 98) {
            return '\b';
         } else if (var2 == 102) {
            return '\f';
         } else if (var2 == 110) {
            return '\n';
         } else if (var2 == 114) {
            return '\r';
         } else if (var2 == 116) {
            return '\t';
         } else if (var2 != 117) {
            if (this.lenient) {
               return (char)var2;
            } else {
               StringBuilder var10 = new StringBuilder();
               var10.append("Invalid escape sequence: \\");
               var10.append((char)var2);
               throw this.syntaxError(var10.toString());
            }
         } else if (!this.source.request(4L)) {
            StringBuilder var9 = new StringBuilder();
            var9.append("Unterminated escape sequence at path ");
            var9.append(this.getPath());
            throw new EOFException(var9.toString());
         } else {
            var2 = 0;

            char var1;
            for (var1 = 0; var2 < 4; var2++) {
               int var3 = this.buffer.getByte((long)var2);
               char var4 = (char)(var1 << 4);
               if (var3 >= 48 && var3 <= 57) {
                  var3 -= 48;
               } else {
                  if (var3 >= 97 && var3 <= 102) {
                     var3 -= 97;
                  } else {
                     if (var3 < 65 || var3 > 70) {
                        StringBuilder var5 = new StringBuilder();
                        var5.append("\\u");
                        var5.append(this.buffer.readUtf8(4L));
                        throw this.syntaxError(var5.toString());
                     }

                     var3 -= 65;
                  }

                  var3 += 10;
               }

               var1 = (char)(var4 + var3);
            }

            this.buffer.skip(4L);
            return var1;
         }
      }
   }

   private void skipQuotedValue(ByteString var1) throws IOException {
      while (true) {
         long var2 = this.source.indexOfElement(var1);
         if (var2 != -1L) {
            if (this.buffer.getByte(var2) == 92) {
               this.buffer.skip(var2 + 1L);
               this.readEscapeCharacter();
               continue;
            }

            this.buffer.skip(var2 + 1L);
            return;
         }

         throw this.syntaxError("Unterminated string");
      }
   }

   private boolean skipToEndOfBlockComment() throws IOException {
      BufferedSource var5 = this.source;
      ByteString var4 = CLOSING_BLOCK_COMMENT;
      long var1 = var5.indexOf(var4);
      boolean var3;
      if (var1 != -1L) {
         var3 = true;
      } else {
         var3 = false;
      }

      Buffer var7 = this.buffer;
      if (var3) {
         var1 += (long)var4.size();
      } else {
         var1 = var7.size();
      }

      var7.skip(var1);
      return var3;
   }

   private void skipToEndOfLine() throws IOException {
      long var1 = this.source.indexOfElement(LINEFEED_OR_CARRIAGE_RETURN);
      Buffer var3 = this.buffer;
      if (var1 != -1L) {
         var1++;
      } else {
         var1 = var3.size();
      }

      var3.skip(var1);
   }

   private void skipUnquotedValue() throws IOException {
      long var1 = this.source.indexOfElement(UNQUOTED_STRING_TERMINALS);
      Buffer var3 = this.buffer;
      if (var1 == -1L) {
         var1 = var3.size();
      }

      var3.skip(var1);
   }

   @Override
   public void beginArray() throws IOException {
      int var2 = this.peeked;
      int var1 = var2;
      if (var2 == 0) {
         var1 = this.doPeek();
      }

      if (var1 == 3) {
         this.pushScope(1);
         this.pathIndices[this.stackSize - 1] = 0;
         this.peeked = 0;
      } else {
         StringBuilder var3 = new StringBuilder();
         var3.append("Expected BEGIN_ARRAY but was ");
         var3.append(this.peek());
         var3.append(" at path ");
         var3.append(this.getPath());
         throw new JsonDataException(var3.toString());
      }
   }

   @Override
   public void beginObject() throws IOException {
      int var2 = this.peeked;
      int var1 = var2;
      if (var2 == 0) {
         var1 = this.doPeek();
      }

      if (var1 == 1) {
         this.pushScope(3);
         this.peeked = 0;
      } else {
         StringBuilder var3 = new StringBuilder();
         var3.append("Expected BEGIN_OBJECT but was ");
         var3.append(this.peek());
         var3.append(" at path ");
         var3.append(this.getPath());
         throw new JsonDataException(var3.toString());
      }
   }

   @Override
   public void close() throws IOException {
      this.peeked = 0;
      this.scopes[0] = 8;
      this.stackSize = 1;
      this.buffer.clear();
      this.source.close();
   }

   @Override
   public void endArray() throws IOException {
      int var2 = this.peeked;
      int var1 = var2;
      if (var2 == 0) {
         var1 = this.doPeek();
      }

      if (var1 == 4) {
         this.stackSize--;
         int[] var5 = this.pathIndices;
         var1 = this.stackSize - 1;
         var5[var1]++;
         this.peeked = 0;
      } else {
         StringBuilder var3 = new StringBuilder();
         var3.append("Expected END_ARRAY but was ");
         var3.append(this.peek());
         var3.append(" at path ");
         var3.append(this.getPath());
         throw new JsonDataException(var3.toString());
      }
   }

   @Override
   public void endObject() throws IOException {
      int var2 = this.peeked;
      int var1 = var2;
      if (var2 == 0) {
         var1 = this.doPeek();
      }

      if (var1 == 2) {
         this.stackSize--;
         this.pathNames[this.stackSize] = null;
         int[] var5 = this.pathIndices;
         var1 = this.stackSize - 1;
         var5[var1]++;
         this.peeked = 0;
      } else {
         StringBuilder var3 = new StringBuilder();
         var3.append("Expected END_OBJECT but was ");
         var3.append(this.peek());
         var3.append(" at path ");
         var3.append(this.getPath());
         throw new JsonDataException(var3.toString());
      }
   }

   @Override
   public boolean hasNext() throws IOException {
      int var2 = this.peeked;
      int var1 = var2;
      if (var2 == 0) {
         var1 = this.doPeek();
      }

      boolean var3;
      if (var1 != 2 && var1 != 4 && var1 != 18) {
         var3 = true;
      } else {
         var3 = false;
      }

      return var3;
   }

   @Override
   public boolean nextBoolean() throws IOException {
      int var2 = this.peeked;
      int var1 = var2;
      if (var2 == 0) {
         var1 = this.doPeek();
      }

      if (var1 == 5) {
         this.peeked = 0;
         int[] var7 = this.pathIndices;
         var1 = this.stackSize - 1;
         var7[var1]++;
         return true;
      } else if (var1 == 6) {
         this.peeked = 0;
         int[] var6 = this.pathIndices;
         var1 = this.stackSize - 1;
         var6[var1]++;
         return false;
      } else {
         StringBuilder var3 = new StringBuilder();
         var3.append("Expected a boolean but was ");
         var3.append(this.peek());
         var3.append(" at path ");
         var3.append(this.getPath());
         throw new JsonDataException(var3.toString());
      }
   }

   @Override
   public double nextDouble() throws IOException {
      int var4 = this.peeked;
      int var3 = var4;
      if (var4 == 0) {
         var3 = this.doPeek();
      }

      if (var3 == 16) {
         this.peeked = 0;
         int[] var12 = this.pathIndices;
         var3 = this.stackSize - 1;
         var12[var3]++;
         return (double)this.peekedLong;
      } else {
         if (var3 == 17) {
            this.peekedString = this.buffer.readUtf8((long)this.peekedNumberLength);
         } else if (var3 == 9) {
            this.peekedString = this.nextQuotedValue(DOUBLE_QUOTE_OR_SLASH);
         } else if (var3 == 8) {
            this.peekedString = this.nextQuotedValue(SINGLE_QUOTE_OR_SLASH);
         } else if (var3 == 10) {
            this.peekedString = this.nextUnquotedValue();
         } else if (var3 != 11) {
            StringBuilder var11 = new StringBuilder();
            var11.append("Expected a double but was ");
            var11.append(this.peek());
            var11.append(" at path ");
            var11.append(this.getPath());
            throw new JsonDataException(var11.toString());
         }

         this.peeked = 11;

         double var1;
         try {
            var1 = Double.parseDouble(this.peekedString);
         } catch (NumberFormatException var6) {
            StringBuilder var5 = new StringBuilder();
            var5.append("Expected a double but was ");
            var5.append(this.peekedString);
            var5.append(" at path ");
            var5.append(this.getPath());
            throw new JsonDataException(var5.toString());
         }

         if (this.lenient || !Double.isNaN(var1) && !Double.isInfinite(var1)) {
            this.peekedString = null;
            this.peeked = 0;
            int[] var10 = this.pathIndices;
            var3 = this.stackSize - 1;
            var10[var3]++;
            return var1;
         } else {
            StringBuilder var9 = new StringBuilder();
            var9.append("JSON forbids NaN and infinities: ");
            var9.append(var1);
            var9.append(" at path ");
            var9.append(this.getPath());
            throw new JsonEncodingException(var9.toString());
         }
      }
   }

   @Override
   public int nextInt() throws IOException {
      int var4 = this.peeked;
      int var3 = var4;
      if (var4 == 0) {
         var3 = this.doPeek();
      }

      if (var3 == 16) {
         long var5 = this.peekedLong;
         var3 = (int)var5;
         if (var5 == (long)var3) {
            this.peeked = 0;
            int[] var22 = this.pathIndices;
            var4 = this.stackSize - 1;
            var22[var4]++;
            return var3;
         } else {
            StringBuilder var21 = new StringBuilder();
            var21.append("Expected an int but was ");
            var21.append(this.peekedLong);
            var21.append(" at path ");
            var21.append(this.getPath());
            throw new JsonDataException(var21.toString());
         }
      } else {
         if (var3 == 17) {
            this.peekedString = this.buffer.readUtf8((long)this.peekedNumberLength);
         } else if (var3 != 9 && var3 != 8) {
            if (var3 != 11) {
               StringBuilder var20 = new StringBuilder();
               var20.append("Expected an int but was ");
               var20.append(this.peek());
               var20.append(" at path ");
               var20.append(this.getPath());
               throw new JsonDataException(var20.toString());
            }
         } else {
            label62: {
               String var7;
               if (var3 == 9) {
                  var7 = this.nextQuotedValue(DOUBLE_QUOTE_OR_SLASH);
               } else {
                  var7 = this.nextQuotedValue(SINGLE_QUOTE_OR_SLASH);
               }

               this.peekedString = var7;

               try {
                  var3 = Integer.parseInt(var7);
                  this.peeked = 0;
                  var16 = this.pathIndices;
                  var4 = this.stackSize - 1;
               } catch (NumberFormatException var9) {
                  break label62;
               }

               var16[var4]++;
               return var3;
            }
         }

         this.peeked = 11;

         double var1;
         try {
            var1 = Double.parseDouble(this.peekedString);
         } catch (NumberFormatException var8) {
            StringBuilder var17 = new StringBuilder();
            var17.append("Expected an int but was ");
            var17.append(this.peekedString);
            var17.append(" at path ");
            var17.append(this.getPath());
            throw new JsonDataException(var17.toString());
         }

         var4 = (int)var1;
         if ((double)var4 == var1) {
            this.peekedString = null;
            this.peeked = 0;
            int[] var19 = this.pathIndices;
            var3 = this.stackSize - 1;
            var19[var3]++;
            return var4;
         } else {
            StringBuilder var18 = new StringBuilder();
            var18.append("Expected an int but was ");
            var18.append(this.peekedString);
            var18.append(" at path ");
            var18.append(this.getPath());
            throw new JsonDataException(var18.toString());
         }
      }
   }

   @Override
   public String nextName() throws IOException {
      int var2 = this.peeked;
      int var1 = var2;
      if (var2 == 0) {
         var1 = this.doPeek();
      }

      String var3;
      if (var1 == 14) {
         var3 = this.nextUnquotedValue();
      } else if (var1 == 13) {
         var3 = this.nextQuotedValue(DOUBLE_QUOTE_OR_SLASH);
      } else if (var1 == 12) {
         var3 = this.nextQuotedValue(SINGLE_QUOTE_OR_SLASH);
      } else {
         if (var1 != 15) {
            StringBuilder var4 = new StringBuilder();
            var4.append("Expected a name but was ");
            var4.append(this.peek());
            var4.append(" at path ");
            var4.append(this.getPath());
            throw new JsonDataException(var4.toString());
         }

         var3 = this.peekedString;
      }

      this.peeked = 0;
      this.pathNames[this.stackSize - 1] = var3;
      return var3;
   }

   @Override
   public String nextString() throws IOException {
      int var2 = this.peeked;
      int var1 = var2;
      if (var2 == 0) {
         var1 = this.doPeek();
      }

      String var3;
      if (var1 == 10) {
         var3 = this.nextUnquotedValue();
      } else if (var1 == 9) {
         var3 = this.nextQuotedValue(DOUBLE_QUOTE_OR_SLASH);
      } else if (var1 == 8) {
         var3 = this.nextQuotedValue(SINGLE_QUOTE_OR_SLASH);
      } else if (var1 == 11) {
         var3 = this.peekedString;
         this.peekedString = null;
      } else if (var1 == 16) {
         var3 = Long.toString(this.peekedLong);
      } else {
         if (var1 != 17) {
            StringBuilder var6 = new StringBuilder();
            var6.append("Expected a string but was ");
            var6.append(this.peek());
            var6.append(" at path ");
            var6.append(this.getPath());
            throw new JsonDataException(var6.toString());
         }

         var3 = this.buffer.readUtf8((long)this.peekedNumberLength);
      }

      this.peeked = 0;
      int[] var4 = this.pathIndices;
      var1 = this.stackSize - 1;
      var4[var1]++;
      return var3;
   }

   @Override
   public JsonReader.Token peek() throws IOException {
      int var2 = this.peeked;
      int var1 = var2;
      if (var2 == 0) {
         var1 = this.doPeek();
      }

      switch (var1) {
         case 1:
            return JsonReader.Token.BEGIN_OBJECT;
         case 2:
            return JsonReader.Token.END_OBJECT;
         case 3:
            return JsonReader.Token.BEGIN_ARRAY;
         case 4:
            return JsonReader.Token.END_ARRAY;
         case 5:
         case 6:
            return JsonReader.Token.BOOLEAN;
         case 7:
            return JsonReader.Token.NULL;
         case 8:
         case 9:
         case 10:
         case 11:
            return JsonReader.Token.STRING;
         case 12:
         case 13:
         case 14:
         case 15:
            return JsonReader.Token.NAME;
         case 16:
         case 17:
            return JsonReader.Token.NUMBER;
         case 18:
            return JsonReader.Token.END_DOCUMENT;
         default:
            throw new AssertionError();
      }
   }

   @Override
   public int selectName(JsonReader.Options var1) throws IOException {
      int var3 = this.peeked;
      int var2 = var3;
      if (var3 == 0) {
         var2 = this.doPeek();
      }

      if (var2 < 12 || var2 > 15) {
         return -1;
      } else if (var2 == 15) {
         return this.findName(this.peekedString, var1);
      } else {
         var2 = this.source.select(var1.doubleQuoteSuffix);
         if (var2 != -1) {
            this.peeked = 0;
            this.pathNames[this.stackSize - 1] = var1.strings[var2];
            return var2;
         } else {
            String var5 = this.pathNames[this.stackSize - 1];
            String var4 = this.nextName();
            var2 = this.findName(var4, var1);
            if (var2 == -1) {
               this.peeked = 15;
               this.peekedString = var4;
               this.pathNames[this.stackSize - 1] = var5;
            }

            return var2;
         }
      }
   }

   @Override
   public void skipName() throws IOException {
      if (!this.failOnUnknown) {
         int var2 = this.peeked;
         int var1 = var2;
         if (var2 == 0) {
            var1 = this.doPeek();
         }

         if (var1 == 14) {
            this.skipUnquotedValue();
         } else if (var1 == 13) {
            this.skipQuotedValue(DOUBLE_QUOTE_OR_SLASH);
         } else if (var1 == 12) {
            this.skipQuotedValue(SINGLE_QUOTE_OR_SLASH);
         } else if (var1 != 15) {
            StringBuilder var4 = new StringBuilder();
            var4.append("Expected a name but was ");
            var4.append(this.peek());
            var4.append(" at path ");
            var4.append(this.getPath());
            throw new JsonDataException(var4.toString());
         }

         this.peeked = 0;
         this.pathNames[this.stackSize - 1] = "null";
      } else {
         StringBuilder var3 = new StringBuilder();
         var3.append("Cannot skip unexpected ");
         var3.append(this.peek());
         var3.append(" at ");
         var3.append(this.getPath());
         throw new JsonDataException(var3.toString());
      }
   }

   @Override
   public void skipValue() throws IOException {
      if (this.failOnUnknown) {
         StringBuilder var10 = new StringBuilder();
         var10.append("Cannot skip unexpected ");
         var10.append(this.peek());
         var10.append(" at ");
         var10.append(this.getPath());
         throw new JsonDataException(var10.toString());
      } else {
         int var2 = 0;

         int var5;
         do {
            int var3 = this.peeked;
            var5 = var3;
            if (var3 == 0) {
               var5 = this.doPeek();
            }

            label71: {
               if (var5 == 3) {
                  this.pushScope(1);
               } else {
                  if (var5 != 1) {
                     if (var5 == 4) {
                        var5 = var2 - 1;
                        if (var5 < 0) {
                           StringBuilder var4 = new StringBuilder();
                           var4.append("Expected a value but was ");
                           var4.append(this.peek());
                           var4.append(" at path ");
                           var4.append(this.getPath());
                           throw new JsonDataException(var4.toString());
                        }

                        this.stackSize--;
                     } else if (var5 == 2) {
                        var5 = var2 - 1;
                        if (var5 < 0) {
                           StringBuilder var7 = new StringBuilder();
                           var7.append("Expected a value but was ");
                           var7.append(this.peek());
                           var7.append(" at path ");
                           var7.append(this.getPath());
                           throw new JsonDataException(var7.toString());
                        }

                        this.stackSize--;
                     } else if (var5 == 14 || var5 == 10) {
                        this.skipUnquotedValue();
                        var5 = var2;
                     } else if (var5 == 9 || var5 == 13) {
                        this.skipQuotedValue(DOUBLE_QUOTE_OR_SLASH);
                        var5 = var2;
                     } else if (var5 == 8 || var5 == 12) {
                        this.skipQuotedValue(SINGLE_QUOTE_OR_SLASH);
                        var5 = var2;
                     } else if (var5 == 17) {
                        this.buffer.skip((long)this.peekedNumberLength);
                        var5 = var2;
                     } else {
                        if (var5 == 18) {
                           StringBuilder var8 = new StringBuilder();
                           var8.append("Expected a value but was ");
                           var8.append(this.peek());
                           var8.append(" at path ");
                           var8.append(this.getPath());
                           throw new JsonDataException(var8.toString());
                        }

                        var5 = var2;
                     }
                     break label71;
                  }

                  this.pushScope(3);
               }

               var5 = var2 + 1;
            }

            this.peeked = 0;
            var2 = var5;
         } while (var5 != 0);

         int[] var9 = this.pathIndices;
         var5 = this.stackSize - 1;
         var9[var5]++;
         this.pathNames[this.stackSize - 1] = "null";
      }
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("JsonReader(");
      var1.append(this.source);
      var1.append(")");
      return var1.toString();
   }
}
