package kotlin.io

import java.io.BufferedReader
import java.io.BufferedWriter
import java.io.Closeable
import java.io.File
import java.io.FileInputStream
import java.io.FileOutputStream
import java.io.InputStreamReader
import java.io.OutputStreamWriter
import java.io.PrintWriter
import java.io.Reader
import java.io.Writer
import java.nio.charset.Charset
import java.util.ArrayList
import java.util.Arrays
import kotlin.jvm.functions.Function1
import kotlin.jvm.internal.InlineMarker

// $VF: Class flags could not be determined
internal class FilesKt__FileReadWriteKt : FilesKt__FilePathComponentsKt {
   open fun FilesKt__FileReadWriteKt() {
   }

   @JvmStatic
   public fun File.appendBytes(array: ByteArray) {
      label18: {
         var var9: Closeable = new FileOutputStream(var0, true);

         try {
            (var9 as FileOutputStream).write(var1);
         } catch (java.lang.Throwable var4) {
            var var10: java.lang.Throwable = var4;

            try {
               throw var10;
            } catch (java.lang.Throwable var3) {
               CloseableKt.closeFinally(var9, var4);
            }
         }

         CloseableKt.closeFinally(var9, null);
      }
   }

   @JvmStatic
   public fun File.appendText(text: String, charset: Charset) {
      var var3: ByteArray = var1.getBytes(var2);
      FilesKt.appendBytes(var0, var3);
   }

   @JvmStatic
   public inline fun File.bufferedReader(charset: Charset, bufferSize: Int): BufferedReader {
      var var3: Reader = new InputStreamReader(new FileInputStream(var0), var1);
      var var4: BufferedReader;
      if (var3 is BufferedReader) {
         var4 = var3 as BufferedReader;
      } else {
         var4 = new BufferedReader(var3, var2);
      }

      return var4;
   }

   @JvmStatic
   public inline fun File.bufferedWriter(charset: Charset, bufferSize: Int): BufferedWriter {
      var var3: Writer = new OutputStreamWriter(new FileOutputStream(var0), var1);
      var var4: BufferedWriter;
      if (var3 is BufferedWriter) {
         var4 = var3 as BufferedWriter;
      } else {
         var4 = new BufferedWriter(var3, var2);
      }

      return var4;
   }

   @JvmStatic
   public fun File.forEachBlock(blockSize: Int, action: (ByteArray, Int) -> Unit) {
      label43: {
         var var3: ByteArray = new byte[RangesKt.coerceAtLeast(var1, 512)];
         var var35: Closeable = new FileInputStream(var0);

         label44: {
            var var10000: java.lang.Throwable;
            label39: {
               var var4: FileInputStream;
               try {
                  var4 = var35 as FileInputStream;
               } catch (java.lang.Throwable var9) {
                  var10000 = var9;
                  break label39;
               }

               while (true) {
                  try {
                     var1 = var4.read(var3);
                  } catch (java.lang.Throwable var7) {
                     var10000 = var7;
                     break;
                  }

                  if (var1 <= 0) {
                     try {
                        break label44;
                     } catch (java.lang.Throwable var6) {
                        var10000 = var6;
                        break;
                     }
                  }

                  try {
                     var2.invoke(var3, var1);
                  } catch (java.lang.Throwable var8) {
                     var10000 = var8;
                     break;
                  }
               }
            }

            var var38: java.lang.Throwable = var10000;

            try {
               throw var38;
            } catch (java.lang.Throwable var5) {
               CloseableKt.closeFinally(var35, var10000);
            }
         }

         CloseableKt.closeFinally(var35, null);
      }
   }

   @JvmStatic
   public fun File.forEachBlock(action: (ByteArray, Int) -> Unit) {
      FilesKt.forEachBlock(var0, 4096, var1);
   }

   @JvmStatic
   public fun File.forEachLine(charset: Charset, action: (String) -> Unit) {
      TextStreamsKt.forEachLine(new BufferedReader(new InputStreamReader(new FileInputStream(var0), var1)), var2);
   }

   @JvmStatic
   public inline fun File.inputStream(): FileInputStream {
      return new FileInputStream(var0);
   }

   @JvmStatic
   public inline fun File.outputStream(): FileOutputStream {
      return new FileOutputStream(var0);
   }

   @JvmStatic
   public inline fun File.printWriter(charset: Charset): PrintWriter {
      var var2: Writer = new OutputStreamWriter(new FileOutputStream(var0), var1);
      var var3: BufferedWriter;
      if (var2 is BufferedWriter) {
         var3 = var2 as BufferedWriter;
      } else {
         var3 = new BufferedWriter(var2, 8192);
      }

      return new PrintWriter(var3);
   }

   @JvmStatic
   public fun File.readBytes(): ByteArray {
      label93: {
         var var8: Closeable = new FileInputStream(var0);

         label94: {
            var var10000: java.lang.Throwable;
            label89: {
               var var5: Long;
               var var10: FileInputStream;
               try {
                  var10 = var8 as FileInputStream;
                  var5 = var0.length();
               } catch (java.lang.Throwable var20) {
                  var10000 = var20;
                  break label89;
               }

               label86:
               if (var5 <= 2147483647L) {
                  var var3: Int = (int)var5;

                  var var7: ByteArray;
                  try {
                     var7 = new byte[var3];
                  } catch (java.lang.Throwable var19) {
                     var10000 = var19;
                     break label86;
                  }

                  var var2: Int = (int)var5;
                  var var1: Int = 0;

                  while (var2 > 0) {
                     var var4: Int;
                     try {
                        var4 = var10.read(var7, var1, var2);
                     } catch (java.lang.Throwable var18) {
                        var10000 = var18;
                        break label86;
                     }

                     if (var4 < 0) {
                        break;
                     }

                     var2 -= var4;
                     var1 += var4;
                  }

                  if (var2 > 0) {
                     label69:
                     try {
                        var121 = Arrays.copyOf(var7, var1);
                        break label94;
                     } catch (java.lang.Throwable var17) {
                        var10000 = var17;
                        break label69;
                     }
                  } else {
                     label97: {
                        try {
                           var1 = var10.read();
                        } catch (java.lang.Throwable var16) {
                           var10000 = var16;
                           break label97;
                        }

                        if (var1 == -1) {
                           var121 = var7;
                           break label94;
                        }

                        var var9: ExposingBufferByteArrayOutputStream;
                        try {
                           var9 = new ExposingBufferByteArrayOutputStream(8193);
                           var9.write(var1);
                           ByteStreamsKt.copyTo$default(var10, var9, 0, 2, null);
                           var1 = var9.size() + var3;
                        } catch (java.lang.Throwable var15) {
                           var10000 = var15;
                           break label97;
                        }

                        if (var1 >= 0) {
                           label58:
                           try {
                              var var122: ByteArray = var9.getBuffer();
                              var7 = Arrays.copyOf(var7, var1);
                              var121 = ArraysKt.copyInto(var122, var7, var3, 0, var9.size());
                              break label94;
                           } catch (java.lang.Throwable var14) {
                              var10000 = var14;
                              break label58;
                           }
                        } else {
                           label53:
                           try {
                              var var129: StringBuilder = new StringBuilder();
                              var129.append("File ");
                              var129.append(var0);
                              var129.append(" is too big to fit in memory.");
                              throw new OutOfMemoryError(var129.toString());
                           } catch (java.lang.Throwable var12) {
                              var10000 = var12;
                              break label53;
                           }
                        }
                     }
                  }
               } else {
                  label55:
                  try {
                     var var130: StringBuilder = new StringBuilder();
                     var130.append("File ");
                     var130.append(var0);
                     var130.append(" is too big (");
                     var130.append(var5);
                     var130.append(" bytes) to fit in memory.");
                     throw new OutOfMemoryError(var130.toString());
                  } catch (java.lang.Throwable var13) {
                     var10000 = var13;
                     break label55;
                  }
               }
            }

            var var123: java.lang.Throwable = var10000;

            try {
               throw var123;
            } catch (java.lang.Throwable var11) {
               CloseableKt.closeFinally(var8, var10000);
            }
         }

         CloseableKt.closeFinally(var8, null);
         return var121;
      }
   }

   @JvmStatic
   public fun File.readLines(charset: Charset): List<String> {
      var var2: ArrayList = new ArrayList();
      FilesKt.forEachLine(var0, var1, (new Function1<java.lang.String, Unit>(var2) {
         final ArrayList<java.lang.String> $result;

         {
            super(1);
            this.$result = var1;
         }

         public final void invoke(java.lang.String var1) {
            this.$result.add(var1);
         }
      }) as Function1<? super java.lang.String, Unit>);
      return var2;
   }

   @JvmStatic
   public fun File.readText(charset: Charset): String {
      label18: {
         var var9: Closeable = new InputStreamReader(new FileInputStream(var0), var1);

         try {
            var11 = TextStreamsKt.readText(var9 as InputStreamReader);
         } catch (java.lang.Throwable var4) {
            var var10: java.lang.Throwable = var4;

            try {
               throw var10;
            } catch (java.lang.Throwable var3) {
               CloseableKt.closeFinally(var9, var4);
            }
         }

         CloseableKt.closeFinally(var9, null);
         return var11;
      }
   }

   @JvmStatic
   public inline fun File.reader(charset: Charset): InputStreamReader {
      return new InputStreamReader(new FileInputStream(var0), var1);
   }

   @JvmStatic
   public inline fun <T> File.useLines(charset: Charset, block: (Sequence<String>) -> T): T {
      label23: {
         var var9: Reader = new InputStreamReader(new FileInputStream(var0), var1);
         var var10: BufferedReader;
         if (var9 is BufferedReader) {
            var10 = var9 as BufferedReader;
         } else {
            var10 = new BufferedReader(var9, 8192);
         }

         var var11: Closeable = var10;

         try {
            var12 = var2.invoke(TextStreamsKt.lineSequence(var11 as BufferedReader));
         } catch (java.lang.Throwable var4) {
            var var13: java.lang.Throwable = var4;

            try {
               throw var13;
            } catch (java.lang.Throwable var3) {
               InlineMarker.finallyStart(1);
               CloseableKt.closeFinally(var10, var4);
               InlineMarker.finallyEnd(1);
            }
         }

         InlineMarker.finallyStart(1);
         CloseableKt.closeFinally(var10, null);
         InlineMarker.finallyEnd(1);
         return (T)var12;
      }
   }

   @JvmStatic
   public fun File.writeBytes(array: ByteArray) {
      label18: {
         var var9: Closeable = new FileOutputStream(var0);

         try {
            (var9 as FileOutputStream).write(var1);
         } catch (java.lang.Throwable var4) {
            var var10: java.lang.Throwable = var4;

            try {
               throw var10;
            } catch (java.lang.Throwable var3) {
               CloseableKt.closeFinally(var9, var4);
            }
         }

         CloseableKt.closeFinally(var9, null);
      }
   }

   @JvmStatic
   public fun File.writeText(text: String, charset: Charset) {
      var var3: ByteArray = var1.getBytes(var2);
      FilesKt.writeBytes(var0, var3);
   }

   @JvmStatic
   public inline fun File.writer(charset: Charset): OutputStreamWriter {
      return new OutputStreamWriter(new FileOutputStream(var0), var1);
   }
}
