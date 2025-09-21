package okhttp3.internal

import java.io.Closeable
import java.io.File
import java.io.IOException
import java.lang.reflect.Field
import java.net.InetSocketAddress
import java.net.ServerSocket
import java.net.Socket
import java.net.SocketAddress
import java.net.SocketTimeoutException
import java.nio.charset.Charset
import java.nio.charset.StandardCharsets
import java.util.ArrayList
import java.util.Arrays
import java.util.Collections
import java.util.Comparator
import java.util.LinkedHashMap
import java.util.Locale
import java.util.Objects
import java.util.TimeZone
import java.util.concurrent.ThreadFactory
import java.util.concurrent.TimeUnit
import kotlin.jvm.internal.InlineMarker
import kotlin.jvm.internal.Intrinsics
import kotlin.jvm.internal.StringCompanionObject
import kotlin.jvm.internal.TypeIntrinsics
import okhttp3.Call
import okhttp3.EventListener
import okhttp3.Headers
import okhttp3.HttpUrl
import okhttp3.RequestBody
import okhttp3.Response
import okhttp3.ResponseBody
import okhttp3.EventListener.Factory
import okhttp3.internal.http2.Header
import okhttp3.internal.io.FileSystem
import okio.Buffer
import okio.BufferedSink
import okio.BufferedSource
import okio.ByteString
import okio.Options
import okio.Sink
import okio.Source

public final val EMPTY_BYTE_ARRAY: ByteArray
public final val EMPTY_HEADERS: Headers = Headers.Companion.of()
public final val EMPTY_REQUEST: RequestBody
public final val EMPTY_RESPONSE: ResponseBody
private final val UNICODE_BOMS: Options =
   Options.Companion
      .of(
         ByteString.Companion.decodeHex("efbbbf"),
         ByteString.Companion.decodeHex("feff"),
         ByteString.Companion.decodeHex("fffe"),
         ByteString.Companion.decodeHex("0000ffff"),
         ByteString.Companion.decodeHex("ffff0000")
      )
      public final val UTC: TimeZone
private final val VERIFY_AS_IP_ADDRESS: Regex = new Regex("([0-9a-fA-F]*:[0-9a-fA-F:.]*)|([\\d.]+)")
internal final val assertionsEnabled: Boolean = false
internal final val okHttpName: String
public const val userAgent: String = "okhttp/4.9.3"

internal fun <E> MutableList<E>.addIfAbsent(element: E) {
   if (!var0.contains(var1)) {
      var0.add(var1);
   }
}

public infix fun Byte.and(mask: Int): Int {
   return var0 and var1;
}

public infix fun Short.and(mask: Int): Int {
   return var0 and var1;
}

public infix fun Int.and(mask: Long): Long {
   return (long)var0 and var1;
}

public fun EventListener.asFactory(): Factory {
   return new EventListener.Factory(var0) {
      final EventListener $this_asFactory;

      {
         this.$this_asFactory = var1;
      }

      @Override
      public final EventListener create(Call var1) {
         return this.$this_asFactory;
      }
   };
}

internal inline fun Any.assertThreadDoesntHoldLock() {
   if (assertionsEnabled && Thread.holdsLock(var0)) {
      var var1: StringBuilder = new StringBuilder();
      var1.append("Thread ");
      var var2: Thread = Thread.currentThread();
      var1.append(var2.getName());
      var1.append(" MUST NOT hold lock on ");
      var1.append(var0);
      throw (new AssertionError(var1.toString())) as java.lang.Throwable;
   }
}

internal inline fun Any.assertThreadHoldsLock() {
   if (assertionsEnabled && !Thread.holdsLock(var0)) {
      var var1: StringBuilder = new StringBuilder();
      var1.append("Thread ");
      var var2: Thread = Thread.currentThread();
      var1.append(var2.getName());
      var1.append(" MUST hold lock on ");
      var1.append(var0);
      throw (new AssertionError(var1.toString())) as java.lang.Throwable;
   }
}

public fun String.canParseAsIpAddress(): Boolean {
   return VERIFY_AS_IP_ADDRESS.matches(var0);
}

public fun HttpUrl.canReuseConnectionFor(other: HttpUrl): Boolean {
   var var2: Boolean;
   if (var0.host() == var1.host() && var0.port() == var1.port() && var0.scheme() == var1.scheme()) {
      var2 = true;
   } else {
      var2 = false;
   }

   return var2;
}

public fun checkDuration(name: String, duration: Long, unit: TimeUnit?): Int {
   var var14: Long;
   var var6: Byte = (byte)(if ((var14 = var1 - 0L) == 0L) 0 else (if (var14 < 0L) -1 else 1));
   var var4: Boolean;
   if (var1 >= 0L) {
      var4 = true;
   } else {
      var4 = false;
   }

   if (var4) {
      if (var3 != null) {
         var4 = true;
      } else {
         var4 = false;
      }

      if (var4) {
         var1 = var3.toMillis(var1);
         if (var1 <= (long)Integer.MAX_VALUE) {
            var4 = true;
         } else {
            var4 = false;
         }

         if (var4) {
            var4 = true;
            if (var1 == 0L) {
               if (var6 <= 0) {
                  var4 = true;
               } else {
                  var4 = false;
               }
            }

            if (var4) {
               return (int)var1;
            } else {
               var var10: StringBuilder = new StringBuilder();
               var10.append(var0);
               var10.append(" too small.");
               throw (new IllegalArgumentException(var10.toString().toString())) as java.lang.Throwable;
            }
         } else {
            var var9: StringBuilder = new StringBuilder();
            var9.append(var0);
            var9.append(" too large.");
            throw (new IllegalArgumentException(var9.toString().toString())) as java.lang.Throwable;
         }
      } else {
         throw (new IllegalStateException("unit == null".toString())) as java.lang.Throwable;
      }
   } else {
      var var8: StringBuilder = new StringBuilder();
      var8.append(var0);
      var8.append(" < 0");
      throw (new IllegalStateException(var8.toString().toString())) as java.lang.Throwable;
   }
}

public fun checkOffsetAndCount(arrayLength: Long, offset: Long, count: Long) {
   if ((var2 or var4) < 0L || var2 > var0 || var0 - var2 < var4) {
      throw (new ArrayIndexOutOfBoundsException()) as java.lang.Throwable;
   }
}

public fun Closeable.closeQuietly() {
   try {
      var0.close();
   } catch (RuntimeException var1) {
      throw var1 as java.lang.Throwable;
   } catch (Exception var2) {
   }
}

public fun ServerSocket.closeQuietly() {
   try {
      var0.close();
   } catch (RuntimeException var1) {
      throw var1 as java.lang.Throwable;
   } catch (Exception var2) {
   }
}

public fun Socket.closeQuietly() {
   try {
      var0.close();
   } catch (AssertionError var1) {
      throw var1 as java.lang.Throwable;
   } catch (RuntimeException var2) {
      if (var2.getMessage() == "bio == null") {
         return;
      }

      throw var2 as java.lang.Throwable;
   } catch (Exception var3) {
   }
}

public fun Array<String>.concat(value: String): Array<String> {
   var var2: Array<Any> = Arrays.copyOf(var0, var0.length + 1);
   var0 = var2 as java.lang.String[];
   (var2 as java.lang.String[])[ArraysKt.getLastIndex(var2 as java.lang.String[])] = var1;
   Objects.requireNonNull(var0, "null cannot be cast to non-null type kotlin.Array<kotlin.String>");
   return var0;
}

public fun String.delimiterOffset(delimiter: Char, startIndex: Int, endIndex: Int): Int {
   while (var2 < var3) {
      if (var0.charAt(var2) == var1) {
         return var2;
      }

      var2++;
   }

   return var3;
}

public fun String.delimiterOffset(delimiters: String, startIndex: Int, endIndex: Int): Int {
   while (var2 < var3) {
      if (StringsKt.contains$default(var1, var0.charAt(var2), false, 2, null)) {
         return var2;
      }

      var2++;
   }

   return var3;
}

@JvmSynthetic
fun `delimiterOffset$default`(var0: java.lang.String, var1: Char, var2: Int, var3: Int, var4: Int, var5: Any): Int {
   if ((var4 and 2) != 0) {
      var2 = 0;
   }

   if ((var4 and 4) != 0) {
      var3 = var0.length();
   }

   return delimiterOffset(var0, var1, var2, var3);
}

@JvmSynthetic
fun `delimiterOffset$default`(var0: java.lang.String, var1: java.lang.String, var2: Int, var3: Int, var4: Int, var5: Any): Int {
   if ((var4 and 2) != 0) {
      var2 = 0;
   }

   if ((var4 and 4) != 0) {
      var3 = var0.length();
   }

   return delimiterOffset(var0, var1, var2, var3);
}

public fun Source.discard(timeout: Int, timeUnit: TimeUnit): Boolean {
   var var3: Boolean;
   try {
      var3 = skipAll(var0, var1, var2);
   } catch (IOException var4) {
      var3 = false;
   }

   return var3;
}

public inline fun <T> Iterable<T>.filterList(predicate: (T) -> Boolean): List<T> {
   var var2: java.util.List = CollectionsKt.emptyList();
   var var3: java.util.Iterator = var0.iterator();
   var var5: java.util.List = var2;

   while (var3.hasNext()) {
      var var4: Any = var3.next();
      if (var1.invoke(var4) as java.lang.Boolean) {
         var2 = var5;
         if (var5.isEmpty()) {
            var2 = new ArrayList();
         }

         Objects.requireNonNull(var2, "null cannot be cast to non-null type kotlin.collections.MutableList<T>");
         TypeIntrinsics.asMutableList(var2).add(var4);
         var5 = var2;
      }
   }

   return var5;
}

public fun format(format: String, vararg args: Any): String {
   var var2: StringCompanionObject = StringCompanionObject.INSTANCE;
   var var5: Locale = Locale.US;
   var1 = Arrays.copyOf(var1, var1.length);
   var0 = java.lang.String.format(var5, var0, Arrays.copyOf(var1, var1.length));
   return var0;
}

public fun Array<String>.hasIntersection(other: Array<String>?, comparator: Comparator<in String>): Boolean {
   var var3: Boolean;
   if (var0.length == 0) {
      var3 = true;
   } else {
      var3 = false;
   }

   if (!var3 && var1 != null) {
      if (var1.length == 0) {
         var3 = true;
      } else {
         var3 = false;
      }

      if (!var3) {
         var var5: Int = var0.length;

         for (int var9 = 0; var9 < var5; var9++) {
            var var7: java.lang.String = var0[var9];
            var var6: Int = var1.length;

            for (int var4 = 0; var4 < var6; var4++) {
               if (var2.compare(var7, var1[var4]) == 0) {
                  return true;
               }
            }
         }
      }
   }

   return false;
}

public fun Response.headersContentLength(): Long {
   var var3: java.lang.String = var0.headers().get("Content-Length");
   var var1: Long = -1L;
   if (var3 != null) {
      var1 = toLongOrDefault(var3, -1L);
   }

   return var1;
}

public inline fun ignoreIoExceptions(block: () -> Unit) {
   try {
      var0.invoke();
   } catch (IOException var1) {
   }
}

@SafeVarargs
public fun <T> immutableListOf(vararg elements: T): List<T> {
   var0 = var0.clone() as Object[];
   var var2: java.util.List = Collections.unmodifiableList(CollectionsKt.listOf(Arrays.copyOf(var0, var0.length)));
   return var2;
}

public fun Array<String>.indexOf(value: String, comparator: Comparator<String>): Int {
   var var5: Int = var0.length;
   var var3: Int = 0;

   while (true) {
      if (var3 >= var5) {
         var3 = -1;
         break;
      }

      var var4: Boolean;
      if (var2.compare(var0[var3], var1) == 0) {
         var4 = true;
      } else {
         var4 = false;
      }

      if (var4) {
         break;
      }

      var3++;
   }

   return var3;
}

public fun String.indexOfControlOrNonAscii(): Int {
   var var2: Int = var0.length();

   for (int var1 = 0; var1 < var2; var1++) {
      var var3: Char = var0.charAt(var1);
      if (Intrinsics.compare(var3, 31) <= 0 || Intrinsics.compare(var3, 127) >= 0) {
         return var1;
      }
   }

   return -1;
}

public fun String.indexOfFirstNonAsciiWhitespace(startIndex: Int, endIndex: Int): Int {
   while (var1 < var2) {
      var var3: Char = var0.charAt(var1);
      if (var3 != '\t' && var3 != '\n' && var3 != '\f' && var3 != '\r' && var3 != ' ') {
         return var1;
      }

      var1++;
   }

   return var2;
}

@JvmSynthetic
fun `indexOfFirstNonAsciiWhitespace$default`(var0: java.lang.String, var1: Int, var2: Int, var3: Int, var4: Any): Int {
   if ((var3 and 1) != 0) {
      var1 = 0;
   }

   if ((var3 and 2) != 0) {
      var2 = var0.length();
   }

   return indexOfFirstNonAsciiWhitespace(var0, var1, var2);
}

public fun String.indexOfLastNonAsciiWhitespace(startIndex: Int, endIndex: Int): Int {
   if (--var2 >= var1) {
      while (true) {
         var var3: Char = var0.charAt(var2);
         if (var3 != '\t' && var3 != '\n' && var3 != '\f' && var3 != '\r' && var3 != ' ') {
            return var2 + 1;
         }

         if (var2 == var1) {
            break;
         }

         var2--;
      }
   }

   return var1;
}

@JvmSynthetic
fun `indexOfLastNonAsciiWhitespace$default`(var0: java.lang.String, var1: Int, var2: Int, var3: Int, var4: Any): Int {
   if ((var3 and 1) != 0) {
      var1 = 0;
   }

   if ((var3 and 2) != 0) {
      var2 = var0.length();
   }

   return indexOfLastNonAsciiWhitespace(var0, var1, var2);
}

public fun String.indexOfNonWhitespace(startIndex: Int): Int {
   var var2: Int = var0.length();

   while (var1 < var2) {
      var var3: Char = var0.charAt(var1);
      if (var3 != ' ' && var3 != '\t') {
         return var1;
      }

      var1++;
   }

   return var0.length();
}

@JvmSynthetic
fun `indexOfNonWhitespace$default`(var0: java.lang.String, var1: Int, var2: Int, var3: Any): Int {
   if ((var2 and 1) != 0) {
      var1 = 0;
   }

   return indexOfNonWhitespace(var0, var1);
}

public fun Array<String>.intersect(other: Array<String>, comparator: Comparator<in String>): Array<String> {
   var var8: java.util.List = new ArrayList();
   var var5: Int = var0.length;

   for (int var3 = 0; var3 < var5; var3++) {
      var var7: java.lang.String = var0[var3];
      var var6: Int = var1.length;

      for (int var4 = 0; var4 < var6; var4++) {
         if (var2.compare(var7, var1[var4]) == 0) {
            var8.add(var7);
            break;
         }
      }
   }

   var var9: Array<Any> = var8.toArray(new java.lang.String[0]);
   Objects.requireNonNull(var9, "null cannot be cast to non-null type kotlin.Array<T>");
   return var9 as java.lang.String[];
}

public fun FileSystem.isCivilized(file: File): Boolean {
   label31: {
      var var2: Closeable = var0.sink(var1);

      label28: {
         try {
            var var4: Sink = var2 as Sink;

            try {
               var0.delete(var1);
               break label28;
            } catch (IOException var6) {
            }
         } catch (java.lang.Throwable var7) {
            var var14: java.lang.Throwable = var7;

            try {
               throw var14;
            } catch (java.lang.Throwable var5) {
               CloseableKt.closeFinally(var2, var7);
            }
         }

         CloseableKt.closeFinally(var2, null as java.lang.Throwable);
         var0.delete(var1);
         return false;
      }

      CloseableKt.closeFinally(var2, null as java.lang.Throwable);
      return true;
   }
}

public fun Socket.isHealthy(source: BufferedSource): Boolean {
   label87: {
      var var2: Int;
      try {
         var2 = var0.getSoTimeout();
      } catch (SocketTimeoutException var10) {
         return true;
      } catch (IOException var11) {
         return false;
      }

      var var4: Boolean;
      try {
         var0.setSoTimeout(1);
         var4 = var1.exhausted();
      } catch (java.lang.Throwable var9) {
         try {
            var0.setSoTimeout(var2);
         } catch (SocketTimeoutException var5) {
            return true;
         } catch (IOException var6) {
            return false;
         }
      }

      try {
         var0.setSoTimeout(var2);
         return var4 xor true;
      } catch (SocketTimeoutException var7) {
         return true;
      } catch (IOException var8) {
         return false;
      }
   }
}

public fun isSensitiveHeader(name: String): Boolean {
   var var1: Boolean = true;
   if (!StringsKt.equals(var0, "Authorization", true)) {
      var1 = true;
      if (!StringsKt.equals(var0, "Cookie", true)) {
         var1 = true;
         if (!StringsKt.equals(var0, "Proxy-Authorization", true)) {
            if (StringsKt.equals(var0, "Set-Cookie", true)) {
               var1 = true;
            } else {
               var1 = false;
            }
         }
      }
   }

   return var1;
}

public inline fun Any.notify() {
   var0.notify();
}

public inline fun Any.notifyAll() {
   var0.notifyAll();
}

public fun Char.parseHexDigit(): Int {
   if (48 <= var0 && 57 >= var0) {
      var0 = var0 - 48;
   } else {
      var var1: Byte = 97;
      if (97 > var0 || 102 < var0) {
         var1 = 65;
         if (65 > var0 || 70 < var0) {
            return -1;
         }
      }

      var0 = var0 - var1 + 10;
   }

   return var0;
}

public fun Socket.peerName(): String {
   var var1: SocketAddress = var0.getRemoteSocketAddress();
   var var2: java.lang.String;
   if (var1 is InetSocketAddress) {
      var2 = (var1 as InetSocketAddress).getHostName();
   } else {
      var2 = var1.toString();
   }

   return var2;
}

@Throws(java/io/IOException::class)
public fun BufferedSource.readBomAsCharset(default: Charset): Charset {
   var var2: Int = var0.select(UNICODE_BOMS);
   if (var2 != -1) {
      if (var2 != 0) {
         if (var2 != 1) {
            if (var2 != 2) {
               if (var2 != 3) {
                  if (var2 != 4) {
                     throw (new AssertionError()) as java.lang.Throwable;
                  }

                  var1 = Charsets.INSTANCE.UTF32_LE();
               } else {
                  var1 = Charsets.INSTANCE.UTF32_BE();
               }
            } else {
               var1 = StandardCharsets.UTF_16LE;
            }
         } else {
            var1 = StandardCharsets.UTF_16BE;
         }
      } else {
         var1 = StandardCharsets.UTF_8;
      }
   }

   return var1;
}

public fun <T> readFieldOrNull(instance: Any, fieldType: Class<T>, fieldName: String): T? {
   var var4: Class = var0.getClass();

   while (true) {
      if (!(var4 == Object::class.java xor true)) {
         if (var2 == "delegate" xor true) {
            var0 = readFieldOrNull(var0, Object.class, "delegate");
            if (var0 != null) {
               return (T)readFieldOrNull(var0, var1, var2);
            }
         }

         return null;
      }

      label29: {
         var var10: Any;
         try {
            var var6: Field = var4.getDeclaredField(var2);
            var6.setAccessible(true);
            var var11: Any = var6.get(var0);
            if (!var1.isInstance(var11)) {
               break label29;
            }

            var10 = var1.cast(var11);
         } catch (NoSuchFieldException var7) {
            var4 = var4.getSuperclass();
            continue;
         }

         var0 = var10;
         break;
      }

      var0 = null;
      break;
   }

   return (T)var0;
}

@Throws(java/io/IOException::class)
public fun BufferedSource.readMedium(): Int {
   return and(var0.readByte(), 255) or and(var0.readByte(), 255) shl 16 or and(var0.readByte(), 255) shl 8;
}

public fun Buffer.skipAll(b: Byte): Int {
   var var2: Int = 0;

   while (!var0.exhausted() && var0.getByte(0L) == var1) {
      var2++;
      var0.readByte();
   }

   return var2;
}

@Throws(java/io/IOException::class)
public fun Source.skipAll(duration: Int, timeUnit: TimeUnit): Boolean {
   // $VF: Couldn't be decompiled
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   // java.lang.RuntimeException: parsing failure!
   //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
   //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.createStatement(DomHelper.java:27)
   //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:157)
   //
   // Bytecode:
   // 00: aload 0
   // 01: ldc_w "$this$skipAll"
   // 04: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNullParameter (Ljava/lang/Object;Ljava/lang/String;)V
   // 07: aload 2
   // 08: ldc_w "timeUnit"
   // 0b: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNullParameter (Ljava/lang/Object;Ljava/lang/String;)V
   // 0e: invokestatic java/lang/System.nanoTime ()J
   // 11: lstore 5
   // 13: aload 0
   // 14: invokeinterface okio/Source.timeout ()Lokio/Timeout; 1
   // 19: invokevirtual okio/Timeout.hasDeadline ()Z
   // 1c: ifeq 2f
   // 1f: aload 0
   // 20: invokeinterface okio/Source.timeout ()Lokio/Timeout; 1
   // 25: invokevirtual okio/Timeout.deadlineNanoTime ()J
   // 28: lload 5
   // 2a: lsub
   // 2b: lstore 3
   // 2c: goto 33
   // 2f: ldc2_w 9223372036854775807
   // 32: lstore 3
   // 33: aload 0
   // 34: invokeinterface okio/Source.timeout ()Lokio/Timeout; 1
   // 39: lload 3
   // 3a: aload 2
   // 3b: iload 1
   // 3c: i2l
   // 3d: invokevirtual java/util/concurrent/TimeUnit.toNanos (J)J
   // 40: invokestatic java/lang/Math.min (JJ)J
   // 43: lload 5
   // 45: ladd
   // 46: invokevirtual okio/Timeout.deadlineNanoTime (J)Lokio/Timeout;
   // 49: pop
   // 4a: new okio/Buffer
   // 4d: astore 2
   // 4e: aload 2
   // 4f: invokespecial okio/Buffer.<init> ()V
   // 52: aload 0
   // 53: aload 2
   // 54: ldc2_w 8192
   // 57: invokeinterface okio/Source.read (Lokio/Buffer;J)J 4
   // 5c: ldc2_w -1
   // 5f: lcmp
   // 60: ifeq 6a
   // 63: aload 2
   // 64: invokevirtual okio/Buffer.clear ()V
   // 67: goto 52
   // 6a: bipush 1
   // 6b: istore 7
   // 6d: bipush 1
   // 6e: istore 8
   // 70: lload 3
   // 71: ldc2_w 9223372036854775807
   // 74: lcmp
   // 75: ifne 89
   // 78: iload 8
   // 7a: istore 7
   // 7c: aload 0
   // 7d: invokeinterface okio/Source.timeout ()Lokio/Timeout; 1
   // 82: invokevirtual okio/Timeout.clearDeadline ()Lokio/Timeout;
   // 85: pop
   // 86: goto d6
   // 89: aload 0
   // 8a: invokeinterface okio/Source.timeout ()Lokio/Timeout; 1
   // 8f: lload 5
   // 91: lload 3
   // 92: ladd
   // 93: invokevirtual okio/Timeout.deadlineNanoTime (J)Lokio/Timeout;
   // 96: pop
   // 97: goto d6
   // 9a: astore 2
   // 9b: lload 3
   // 9c: ldc2_w 9223372036854775807
   // 9f: lcmp
   // a0: ifne b0
   // a3: aload 0
   // a4: invokeinterface okio/Source.timeout ()Lokio/Timeout; 1
   // a9: invokevirtual okio/Timeout.clearDeadline ()Lokio/Timeout;
   // ac: pop
   // ad: goto be
   // b0: aload 0
   // b1: invokeinterface okio/Source.timeout ()Lokio/Timeout; 1
   // b6: lload 5
   // b8: lload 3
   // b9: ladd
   // ba: invokevirtual okio/Timeout.deadlineNanoTime (J)Lokio/Timeout;
   // bd: pop
   // be: aload 2
   // bf: athrow
   // c0: astore 2
   // c1: bipush 0
   // c2: istore 7
   // c4: bipush 0
   // c5: istore 8
   // c7: lload 3
   // c8: ldc2_w 9223372036854775807
   // cb: lcmp
   // cc: ifne 89
   // cf: iload 8
   // d1: istore 7
   // d3: goto 7c
   // d6: iload 7
   // d8: ireturn
}

public fun threadFactory(name: String, daemon: Boolean): ThreadFactory {
   return new ThreadFactory(var0, var1) {
      final boolean $daemon;
      final java.lang.String $name;

      {
         this.$name = var1;
         this.$daemon = var2;
      }

      @Override
      public final Thread newThread(Runnable var1) {
         var var2: Thread = new Thread(var1, this.$name);
         var2.setDaemon(this.$daemon);
         return var2;
      }
   };
}

public inline fun threadName(name: String, block: () -> Unit) {
   label13: {
      var var2: Thread = Thread.currentThread();
      var var3: java.lang.String = var2.getName();
      var2.setName(var0);

      try {
         var1.invoke();
      } catch (java.lang.Throwable var4) {
         InlineMarker.finallyStart(1);
         var2.setName(var3);
         InlineMarker.finallyEnd(1);
      }

      InlineMarker.finallyStart(1);
      var2.setName(var3);
      InlineMarker.finallyEnd(1);
   }
}

public fun Headers.toHeaderList(): List<Header> {
   var var3: java.lang.Iterable = RangesKt.until(0, var0.size());
   var var2: java.util.Collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(var3, 10));
   var var4: java.util.Iterator = var3.iterator();

   while (var4.hasNext()) {
      var var1: Int = (var4 as IntIterator).nextInt();
      var2.add(new Header(var0.name(var1), var0.value(var1)));
   }

   return var2 as java.util.List<Header>;
}

public fun List<Header>.toHeaders(): Headers {
   var var1: Headers.Builder = new Headers.Builder();

   for (Header var3 : var0) {
      var1.addLenient$okhttp(var3.component1().utf8(), var3.component2().utf8());
   }

   return var1.build();
}

public fun Int.toHexString(): String {
   var var1: java.lang.String = Integer.toHexString(var0);
   return var1;
}

public fun Long.toHexString(): String {
   var var2: java.lang.String = java.lang.Long.toHexString(var0);
   return var2;
}

public fun HttpUrl.toHostHeader(includeDefaultPort: Boolean): String {
   var var4: java.lang.String;
   if (StringsKt.contains$default(var0.host(), ":", false, 2, null)) {
      var var2: StringBuilder = new StringBuilder();
      var2.append('[');
      var2.append(var0.host());
      var2.append(']');
      var4 = var2.toString();
   } else {
      var4 = var0.host();
   }

   if (!var1 && var0.port() == HttpUrl.Companion.defaultPort(var0.scheme())) {
      return var4;
   } else {
      var var5: StringBuilder = new StringBuilder();
      var5.append(var4);
      var5.append(':');
      var5.append(var0.port());
      return var5.toString();
   }
}

@JvmSynthetic
fun `toHostHeader$default`(var0: HttpUrl, var1: Boolean, var2: Int, var3: Any): java.lang.String {
   if ((var2 and 1) != 0) {
      var1 = false;
   }

   return toHostHeader(var0, var1);
}

public fun <T> List<T>.toImmutableList(): List<T> {
   var0 = Collections.unmodifiableList(CollectionsKt.toMutableList(var0));
   return var0;
}

public fun <K, V> Map<K, V>.toImmutableMap(): Map<K, V> {
   if (var0.isEmpty()) {
      var0 = MapsKt.emptyMap();
   } else {
      var0 = Collections.unmodifiableMap(new LinkedHashMap(var0));
   }

   return var0;
}

public fun String.toLongOrDefault(defaultValue: Long): Long {
   var var3: Long;
   try {
      var3 = java.lang.Long.parseLong(var0);
   } catch (NumberFormatException var5) {
      return var1;
   }

   return var3;
}

public fun String?.toNonNegativeInt(defaultValue: Int): Int {
   if (var0 != null) {
      var var2: Long;
      try {
         var2 = java.lang.Long.parseLong(var0);
      } catch (NumberFormatException var4) {
         return var1;
      }

      var1 = Integer.MAX_VALUE;
      if (var2 <= (long)Integer.MAX_VALUE) {
         if (var2 < 0L) {
            var1 = 0;
         } else {
            var1 = (int)var2;
         }
      }

      return var1;
   } else {
      return var1;
   }
}

public fun String.trimSubstring(startIndex: Int, endIndex: Int): String {
   var1 = indexOfFirstNonAsciiWhitespace(var0, var1, var2);
   var0 = var0.substring(var1, indexOfLastNonAsciiWhitespace(var0, var1, var2));
   return var0;
}

@JvmSynthetic
fun `trimSubstring$default`(var0: java.lang.String, var1: Int, var2: Int, var3: Int, var4: Any): java.lang.String {
   if ((var3 and 1) != 0) {
      var1 = 0;
   }

   if ((var3 and 2) != 0) {
      var2 = var0.length();
   }

   return trimSubstring(var0, var1, var2);
}

public inline fun Any.wait() {
   var0.wait();
}

public fun Exception.withSuppressed(suppressed: List<Exception>): Throwable {
   if (var1.size() > 1) {
      System.out.println(var1);
   }

   for (Exception var2 : var1) {
      ExceptionsKt.addSuppressed(var0, var2);
   }

   return var0;
}

@Throws(java/io/IOException::class)
public fun BufferedSink.writeMedium(medium: Int) {
   var0.writeByte(var1 ushr 16 and 255);
   var0.writeByte(var1 ushr 8 and 255);
   var0.writeByte(var1 and 255);
}

