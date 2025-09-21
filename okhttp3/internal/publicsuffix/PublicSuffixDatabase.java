package okhttp3.internal.publicsuffix

import java.io.Closeable
import java.io.IOException
import java.io.InputStream
import java.io.InterruptedIOException
import java.net.IDN
import java.nio.charset.Charset
import java.nio.charset.StandardCharsets
import java.util.Objects
import java.util.concurrent.CountDownLatch
import java.util.concurrent.atomic.AtomicBoolean
import kotlin.jvm.internal.Intrinsics
import okhttp3.internal.Util
import okhttp3.internal.platform.Platform
import okio.BufferedSource
import okio.GzipSource
import okio.Okio

class PublicSuffixDatabase {
   @JvmStatic
   public PublicSuffixDatabase.Companion Companion = new PublicSuffixDatabase.Companion(null);
   @JvmStatic
   private char EXCEPTION_MARKER = '!';
   @JvmStatic
   private java.util.List<java.lang.String> PREVAILING_RULE = CollectionsKt.listOf("*");
   @JvmStatic
   public java.lang.String PUBLIC_SUFFIX_RESOURCE = "publicsuffixes.gz";
   @JvmStatic
   private byte[] WILDCARD_LABEL = new byte[]{(byte)42};
   @JvmStatic
   private PublicSuffixDatabase instance = new PublicSuffixDatabase();

   private final val listRead: AtomicBoolean = new AtomicBoolean(false)
   private final lateinit var publicSuffixExceptionListBytes: ByteArray
   private final lateinit var publicSuffixListBytes: ByteArray
   private final val readCompleteLatch: CountDownLatch = new CountDownLatch(1)


   private fun findMatchingRule(domainLabels: List<String>): List<String> {
      if (!this.listRead.get() && this.listRead.compareAndSet(false, true)) {
         this.readTheListUninterruptibly();
      } else {
         try {
            this.readCompleteLatch.await();
         } catch (InterruptedException var10) {
            Thread.currentThread().interrupt();
         }
      }

      var var2: Boolean;
      if (this.publicSuffixListBytes != null) {
         var2 = 1;
      } else {
         var2 = 0;
      }

      if (!var2) {
         throw (new IllegalStateException("Unable to load publicsuffixes.gz resource from the classpath.".toString())) as java.lang.Throwable;
      } else {
         var var3: Int = var1.size();
         var var4: Array<ByteArray> = new byte[var3][];

         for (int var14 = 0; var14 < var3; var14++) {
            var var6: java.lang.String = var1.get(var14) as java.lang.String;
            var var5: Charset = StandardCharsets.UTF_8;
            Objects.requireNonNull(var6, "null cannot be cast to non-null type java.lang.String");
            var var24: ByteArray = var6.getBytes(var5);
            var4[var14] = var24;
         }

         var var7: Array<ByteArray> = var4;
         var var11: java.lang.String = null as java.lang.String;
         var3 = var7.length;
         var2 = 0;

         while (true) {
            if (var2 >= var3) {
               var22 = var11;
               break;
            }

            if (this.publicSuffixListBytes == null) {
               Intrinsics.throwUninitializedPropertyAccessException("publicSuffixListBytes");
            }

            var22 = PublicSuffixDatabase.Companion.access$binarySearch(Companion, this.publicSuffixListBytes, var7, var2);
            if (var22 != null) {
               break;
            }

            var2++;
         }

         var var8: Array<Any>;
         var var27: java.lang.String;
         label107: {
            var8 = var7 as Object[];
            if ((var7 as Object[]).length > 1) {
               var var28: Array<ByteArray> = var8.clone() as byte[][];
               var3 = (var28 as Object[]).length;

               for (int var16 = 0; var16 < var3 - 1; var16++) {
                  var28[var16] = WILDCARD_LABEL;
                  if (this.publicSuffixListBytes == null) {
                     Intrinsics.throwUninitializedPropertyAccessException("publicSuffixListBytes");
                  }

                  var27 = PublicSuffixDatabase.Companion.access$binarySearch(Companion, this.publicSuffixListBytes, var28, var16);
                  if (var27 != null) {
                     break label107;
                  }
               }
            }

            var27 = var11;
         }

         var var29: java.lang.String = var11;
         if (var27 != null) {
            var3 = var8.length;
            var2 = 0;

            while (true) {
               var29 = var11;
               if (var2 >= var3 - 1) {
                  break;
               }

               if (this.publicSuffixExceptionListBytes == null) {
                  Intrinsics.throwUninitializedPropertyAccessException("publicSuffixExceptionListBytes");
               }

               var29 = PublicSuffixDatabase.Companion.access$binarySearch(Companion, this.publicSuffixExceptionListBytes, var7, var2);
               if (var29 != null) {
                  break;
               }

               var2++;
            }
         }

         if (var29 != null) {
            var var13: StringBuilder = new StringBuilder();
            var13.append('!');
            var13.append(var29);
            return StringsKt.split$default(var13.toString(), new char[]{'.'}, false, 0, 6, null);
         } else if (var22 == null && var27 == null) {
            return PREVAILING_RULE;
         } else {
            label82: {
               if (var22 != null) {
                  var1 = StringsKt.split$default(var22, new char[]{'.'}, false, 0, 6, null);
                  if (var1 != null) {
                     break label82;
                  }
               }

               var1 = CollectionsKt.emptyList();
            }

            label77: {
               if (var27 != null) {
                  var23 = StringsKt.split$default(var27, new char[]{'.'}, false, 0, 6, null);
                  if (var23 != null) {
                     break label77;
                  }
               }

               var23 = CollectionsKt.emptyList();
            }

            if (var1.size() <= var23.size()) {
               var1 = var23;
            }

            return var1;
         }
      }
   }

   @Throws(java/io/IOException::class)
   private fun readTheList() {
      var var1: InputStream = PublicSuffixDatabase.class.getResourceAsStream("publicsuffixes.gz");
      label27:
      if (var1 != null) {
         var var18: Closeable = Okio.buffer(new GzipSource(Okio.source(var1)));

         var var5: ByteArray;
         var var20: ByteArray;
         try {
            var20 = (var18 as BufferedSource).readByteArray((long)(var18 as BufferedSource).readInt());
            var5 = (var18 as BufferedSource).readByteArray((long)(var18 as BufferedSource).readInt());
         } catch (java.lang.Throwable var8) {
            var var3: java.lang.Throwable = var8;

            try {
               throw var3;
            } catch (java.lang.Throwable var6) {
               CloseableKt.closeFinally(var18, var8);
            }
         }

         CloseableKt.closeFinally(var18, null as java.lang.Throwable);
         synchronized (this){} // $VF: monitorenter 

         try {
            this.publicSuffixListBytes = var20;
            this.publicSuffixExceptionListBytes = var5;
         } catch (java.lang.Throwable var7) {
            // $VF: monitorexit
         }

         // $VF: monitorexit
      }
   }

   private fun readTheListUninterruptibly() {
      label47: {
         var var1: Boolean = false;

         while (true) {
            label48: {
               try {
                  try {
                     break;
                  } catch (InterruptedIOException var3) {
                     Thread.interrupted();
                     break label48;
                  } catch (IOException var4) {
                     var var2: <unknown>;
                     Platform.Companion.get().log("Failed to read public suffix list", 5, var2 as java.lang.Throwable);
                  }
               } catch (java.lang.Throwable var5) {
                  if (var1) {
                     Thread.currentThread().interrupt();
                  }
               }

               if (var1) {
                  Thread.currentThread().interrupt();
               }

               return;
            }

            var1 = true;
         }

         if (var1) {
            Thread.currentThread().interrupt();
         }
      }
   }

   private fun splitDomain(domain: String): List<String> {
      var var2: java.util.List = StringsKt.split$default(var1, new char[]{'.'}, false, 0, 6, null);
      return if (CollectionsKt.last(var2) as java.lang.String == "") CollectionsKt.dropLast(var2, 1) else var2;
   }

   public fun getEffectiveTldPlusOne(domain: String): String? {
      var var4: java.lang.String = IDN.toUnicode(var1);
      var var6: java.util.List = this.splitDomain(var4);
      var var5: java.util.List = this.findMatchingRule(var6);
      if (var6.size() == var5.size() && (var5.get(0) as java.lang.String).charAt(0) != '!') {
         return null;
      } else {
         var var2: Int;
         var var3: Int;
         if ((var5.get(0) as java.lang.String).charAt(0) == '!') {
            var2 = var6.size();
            var3 = var5.size();
         } else {
            var2 = var6.size();
            var3 = var5.size() + 1;
         }

         return SequencesKt.joinToString$default(
            SequencesKt.drop(CollectionsKt.asSequence(this.splitDomain(var1)), var2 - var3), ".", null, null, 0, null, null, 62, null
         );
      }
   }

   public fun setListBytes(publicSuffixListBytes: ByteArray, publicSuffixExceptionListBytes: ByteArray) {
      this.publicSuffixListBytes = var1;
      this.publicSuffixExceptionListBytes = var2;
      this.listRead.set(true);
      this.readCompleteLatch.countDown();
   }

   companion object Companion private constructor() {
      private const val EXCEPTION_MARKER: Char
      private final val PREVAILING_RULE: List<String>
      public const val PUBLIC_SUFFIX_RESOURCE: String
      private final val WILDCARD_LABEL: ByteArray
      private final val instance: PublicSuffixDatabase


      private fun ByteArray.binarySearch(labels: Array<ByteArray>, labelIndex: Int): String? {
         var var8: Int = var1.length;
         var var15: java.lang.String = null as java.lang.String;
         var var7: Int = 0;

         while (true) {
            if (var7 >= var8) {
               return var15;
            }

            var var4: Int = (var7 + var8) / 2;

            while (var4 > -1 && var1[var4] != (byte)10) {
               var4--;
            }

            var var11: Int = var4 + 1;
            var4 = 1;

            while (true) {
               var var12: Int = var11 + var4;
               if (var1[var11 + var4] == (byte)10) {
                  var var13: Int = var12 - var11;
                  var var9: Int = var3;
                  var var5: Int = 0;
                  var4 = 0;
                  var var6: Int = 0;

                  var var23: Int;
                  while (true) {
                     if (var5) {
                        var23 = 46;
                        var5 = 0;
                     } else {
                        var23 = Util.and(var2[var9][var4], 255);
                     }

                     var23 = var23 - Util.and(var1[var11 + var6], 255);
                     if (var23 != 0) {
                        break;
                     }

                     var6++;
                     var4++;
                     if (var6 == var13) {
                        break;
                     }

                     if (var2[var9].length == var4) {
                        if (var9 == (var2 as Object[]).length - 1) {
                           break;
                        }

                        var9++;
                        var5 = 1;
                        var4 = -1;
                     }
                  }

                  label47:
                  if (var23 >= 0) {
                     if (var23 <= 0) {
                        var6 = var13 - var6;
                        var5 = var2[var9].length - var4;
                        var4 = var9 + 1;

                        for (int var22 = ((Object[])var2).length; var4 < var22; var4++) {
                           var5 += var2[var4].length;
                        }

                        if (var5 < var6) {
                           break label47;
                        }

                        if (var5 <= var6) {
                           var var16: Charset = StandardCharsets.UTF_8;
                           return new java.lang.String(var1, var11, var13, var16);
                        }
                     }

                     var7 = var12 + 1;
                     break;
                  }

                  var8 = var11 - 1;
                  break;
               }

               var4++;
            }
         }
      }

      public fun get(): PublicSuffixDatabase {
         return PublicSuffixDatabase.access$getInstance$cp();
      }
   }
}
