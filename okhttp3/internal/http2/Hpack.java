package okhttp3.internal.http2

import java.io.IOException
import java.util.ArrayList
import java.util.Arrays
import java.util.Collections
import java.util.LinkedHashMap
import okhttp3.internal.Util
import okio.Buffer
import okio.BufferedSource
import okio.ByteString
import okio.Okio
import okio.Source

object Hpack private constructor() {
   @JvmStatic
   public Hpack INSTANCE;
   @JvmStatic
   private Header[] STATIC_HEADER_TABLE = new Header[]{
      new Header(Header.TARGET_AUTHORITY, ""),
      new Header(Header.TARGET_METHOD, "GET"),
      new Header(Header.TARGET_METHOD, "POST"),
      new Header(Header.TARGET_PATH, "/"),
      new Header(Header.TARGET_PATH, "/index.html"),
      new Header(Header.TARGET_SCHEME, "http"),
      new Header(Header.TARGET_SCHEME, "https"),
      new Header(Header.RESPONSE_STATUS, "200"),
      new Header(Header.RESPONSE_STATUS, "204"),
      new Header(Header.RESPONSE_STATUS, "206"),
      new Header(Header.RESPONSE_STATUS, "304"),
      new Header(Header.RESPONSE_STATUS, "400"),
      new Header(Header.RESPONSE_STATUS, "404"),
      new Header(Header.RESPONSE_STATUS, "500"),
      new Header("accept-charset", ""),
      new Header("accept-encoding", "gzip, deflate"),
      new Header("accept-language", ""),
      new Header("accept-ranges", ""),
      new Header("accept", ""),
      new Header("access-control-allow-origin", ""),
      new Header("age", ""),
      new Header("allow", ""),
      new Header("authorization", ""),
      new Header("cache-control", ""),
      new Header("content-disposition", ""),
      new Header("content-encoding", ""),
      new Header("content-language", ""),
      new Header("content-length", ""),
      new Header("content-location", ""),
      new Header("content-range", ""),
      new Header("content-type", ""),
      new Header("cookie", ""),
      new Header("date", ""),
      new Header("etag", ""),
      new Header("expect", ""),
      new Header("expires", ""),
      new Header("from", ""),
      new Header("host", ""),
      new Header("if-match", ""),
      new Header("if-modified-since", ""),
      new Header("if-none-match", ""),
      new Header("if-range", ""),
      new Header("if-unmodified-since", ""),
      new Header("last-modified", ""),
      new Header("link", ""),
      new Header("location", ""),
      new Header("max-forwards", ""),
      new Header("proxy-authenticate", ""),
      new Header("proxy-authorization", ""),
      new Header("range", ""),
      new Header("referer", ""),
      new Header("refresh", ""),
      new Header("retry-after", ""),
      new Header("server", ""),
      new Header("set-cookie", ""),
      new Header("strict-transport-security", ""),
      new Header("transfer-encoding", ""),
      new Header("user-agent", ""),
      new Header("vary", ""),
      new Header("via", ""),
      new Header("www-authenticate", "")
   };

   public final val NAME_TO_FIRST_INDEX: Map<ByteString, Int>
   private const val PREFIX_4_BITS: Int = 15
   private const val PREFIX_5_BITS: Int = 31
   private const val PREFIX_6_BITS: Int = 63
   private const val PREFIX_7_BITS: Int = 127
   private const val SETTINGS_HEADER_TABLE_SIZE: Int = 4096
   private const val SETTINGS_HEADER_TABLE_SIZE_LIMIT: Int = 16384
   public final val STATIC_HEADER_TABLE: Array<Header>

   @JvmStatic
   fun {
      var var0: Hpack = new Hpack();
      INSTANCE = var0;
      NAME_TO_FIRST_INDEX = var0.nameToFirstIndex();
   }


   private fun nameToFirstIndex(): Map<ByteString, Int> {
      var var4: Array<Header> = STATIC_HEADER_TABLE;
      var var3: LinkedHashMap = new LinkedHashMap(STATIC_HEADER_TABLE.length);
      var var2: Int = var4.length;

      for (int var1 = 0; var1 < var2; var1++) {
         var4 = STATIC_HEADER_TABLE;
         if (!var3.containsKey(STATIC_HEADER_TABLE[var1].name)) {
            var3.put(var4[var1].name, var1);
         }
      }

      var var5: java.util.Map = Collections.unmodifiableMap(var3);
      return var5;
   }

   @Throws(java/io/IOException::class)
   public fun checkLowercase(name: ByteString): ByteString {
      var var3: Int = var1.size();

      for (int var2 = 0; var2 < var3; var2++) {
         var var4: Byte = (byte)65;
         var var5: Byte = (byte)90;
         var var6: Byte = var1.getByte(var2);
         if (var4 <= var6 && var5 >= var6) {
            var var7: StringBuilder = new StringBuilder();
            var7.append("PROTOCOL_ERROR response malformed: mixed case name: ");
            var7.append(var1.utf8());
            throw (new IOException(var7.toString())) as java.lang.Throwable;
         }
      }

      return var1;
   }

   class Reader  public constructor(source: Source, headerTableSizeSetting: Int, maxDynamicTableByteCount: Int) {
      open public Header[] dynamicTable;

      public final var dynamicTable: Array<Header?>
         private set
      public final var dynamicTableByteCount: Int
         private set
      public final var headerCount: Int
         private set
      private final val headerList: MutableList<Header>
      private final val headerTableSizeSetting: Int
      private final var maxDynamicTableByteCount: Int
      private final var nextHeaderIndex: Int
      private final val source: BufferedSource

      fun Reader(var1: Source, var2: Int) {
         this(var1, var2, 0, 4, null);
      }

      init {
         this.headerTableSizeSetting = var2;
         this.maxDynamicTableByteCount = var3;
         this.headerList = new ArrayList<>();
         this.source = Okio.buffer(var1);
         var var4: Array<Header> = new Header[8];
         this.dynamicTable = var4;
         this.nextHeaderIndex = var4.length - 1;
      }

      private fun adjustDynamicTableByteCount() {
         if (this.maxDynamicTableByteCount < this.dynamicTableByteCount) {
            if (this.maxDynamicTableByteCount == 0) {
               this.clearDynamicTable();
            } else {
               this.evictToRecoverBytes(this.dynamicTableByteCount - this.maxDynamicTableByteCount);
            }
         }
      }

      private fun clearDynamicTable() {
         ArraysKt.fill$default(this.dynamicTable, null, 0, 0, 6, null);
         this.nextHeaderIndex = this.dynamicTable.length - 1;
         this.headerCount = 0;
         this.dynamicTableByteCount = 0;
      }

      private fun dynamicTableIndex(index: Int): Int {
         return this.nextHeaderIndex + 1 + var1;
      }

      private fun evictToRecoverBytes(bytesToRecover: Int): Int {
         var var2: Int = 0;
         if (var1 > 0) {
            var2 = this.dynamicTable.length - 1;
            var var3: Int = var1;
            var1 = 0;

            while (true) {
               if (var2 < this.nextHeaderIndex || var3 <= 0) {
                  System.arraycopy(this.dynamicTable, this.nextHeaderIndex + 1, this.dynamicTable, this.nextHeaderIndex + 1 + var1, this.headerCount);
                  this.nextHeaderIndex += var1;
                  var2 = var1;
                  break;
               }

               var var5: Header = this.dynamicTable[var2];
               var3 -= var5.hpackSize;
               this.dynamicTableByteCount = this.dynamicTableByteCount - var5.hpackSize;
               this.headerCount--;
               var1++;
               var2--;
            }
         }

         return var2;
      }

      @Throws(java/io/IOException::class)
      private fun getName(index: Int): ByteString {
         if (this.isStaticHeader(var1)) {
            return Hpack.INSTANCE.getSTATIC_HEADER_TABLE()[var1].name;
         } else {
            var var2: Int = this.dynamicTableIndex(var1 - Hpack.INSTANCE.getSTATIC_HEADER_TABLE().length);
            if (var2 >= 0 && var2 < this.dynamicTable.length) {
               var var5: Header = this.dynamicTable[var2];
               return var5.name;
            } else {
               var var4: StringBuilder = new StringBuilder();
               var4.append("Header index too large ");
               var4.append(var1 + 1);
               throw (new IOException(var4.toString())) as java.lang.Throwable;
            }
         }
      }

      private fun insertIntoDynamicTable(index: Int, entry: Header) {
         this.headerList.add(var2);
         var var4: Int = var2.hpackSize;
         var var3: Int = var2.hpackSize;
         if (var1 != -1) {
            var var6: Header = this.dynamicTable[this.dynamicTableIndex(var1)];
            var3 = var4 - var6.hpackSize;
         }

         if (var3 > this.maxDynamicTableByteCount) {
            this.clearDynamicTable();
         } else {
            var var5: Int = this.evictToRecoverBytes(this.dynamicTableByteCount + var3 - this.maxDynamicTableByteCount);
            if (var1 == -1) {
               var var12: Array<Header> = this.dynamicTable;
               if (this.headerCount + 1 > this.dynamicTable.length) {
                  var var7: Array<Header> = new Header[this.dynamicTable.length * 2];
                  System.arraycopy(var12, 0, var7, var12.length, var12.length);
                  this.nextHeaderIndex = this.dynamicTable.length - 1;
                  this.dynamicTable = var7;
               }

               this.dynamicTable[this.nextHeaderIndex--] = var2;
               this.headerCount++;
            } else {
               this.dynamicTable[var1 + this.dynamicTableIndex(var1) + var5] = var2;
            }

            this.dynamicTableByteCount += var3;
         }
      }

      private fun isStaticHeader(index: Int): Boolean {
         var var2: Boolean = true;
         if (var1 < 0 || var1 > Hpack.INSTANCE.getSTATIC_HEADER_TABLE().length - 1) {
            var2 = false;
         }

         return var2;
      }

      @Throws(java/io/IOException::class)
      private fun readByte(): Int {
         return Util.and(this.source.readByte(), 255);
      }

      @Throws(java/io/IOException::class)
      private fun readIndexedHeader(index: Int) {
         if (this.isStaticHeader(var1)) {
            this.headerList.add(Hpack.INSTANCE.getSTATIC_HEADER_TABLE()[var1]);
         } else {
            var var2: Int = this.dynamicTableIndex(var1 - Hpack.INSTANCE.getSTATIC_HEADER_TABLE().length);
            if (var2 >= 0 && var2 < this.dynamicTable.length) {
               var var5: java.util.Collection = this.headerList;
               var var7: Header = this.dynamicTable[var2];
               var5.add(var7);
               return;
            } else {
               var var3: StringBuilder = new StringBuilder();
               var3.append("Header index too large ");
               var3.append(var1 + 1);
               throw (new IOException(var3.toString())) as java.lang.Throwable;
            }
         }
      }

      @Throws(java/io/IOException::class)
      private fun readLiteralHeaderWithIncrementalIndexingIndexedName(nameIndex: Int) {
         this.insertIntoDynamicTable(-1, new Header(this.getName(var1), this.readByteString()));
      }

      @Throws(java/io/IOException::class)
      private fun readLiteralHeaderWithIncrementalIndexingNewName() {
         this.insertIntoDynamicTable(-1, new Header(Hpack.INSTANCE.checkLowercase(this.readByteString()), this.readByteString()));
      }

      @Throws(java/io/IOException::class)
      private fun readLiteralHeaderWithoutIndexingIndexedName(index: Int) {
         this.headerList.add(new Header(this.getName(var1), this.readByteString()));
      }

      @Throws(java/io/IOException::class)
      private fun readLiteralHeaderWithoutIndexingNewName() {
         this.headerList.add(new Header(Hpack.INSTANCE.checkLowercase(this.readByteString()), this.readByteString()));
      }

      public fun getAndResetHeaderList(): List<Header> {
         var var1: java.util.List = CollectionsKt.toList(this.headerList);
         this.headerList.clear();
         return var1;
      }

      public fun maxDynamicTableByteCount(): Int {
         return this.maxDynamicTableByteCount;
      }

      @Throws(java/io/IOException::class)
      public fun readByteString(): ByteString {
         var var2: Int = this.readByte();
         var var1: Boolean;
         if ((var2 and 128) == 128) {
            var1 = true;
         } else {
            var1 = false;
         }

         var var3: Long = (long)this.readInt(var2, 127);
         var var6: ByteString;
         if (var1) {
            var var5: Buffer = new Buffer();
            Huffman.INSTANCE.decode(this.source, var3, var5);
            var6 = var5.readByteString();
         } else {
            var6 = this.source.readByteString(var3);
         }

         return var6;
      }

      @Throws(java/io/IOException::class)
      public fun readHeaders() {
         while (!this.source.exhausted()) {
            var var1: Int = Util.and(this.source.readByte(), 255);
            if (var1 == 128) {
               throw (new IOException("index == 0")) as java.lang.Throwable;
            }

            if ((var1 and 128) == 128) {
               this.readIndexedHeader(this.readInt(var1, 127) - 1);
            } else if (var1 == 64) {
               this.readLiteralHeaderWithIncrementalIndexingNewName();
            } else if ((var1 and 64) == 64) {
               this.readLiteralHeaderWithIncrementalIndexingIndexedName(this.readInt(var1, 63) - 1);
            } else if ((var1 and 32) == 32) {
               var1 = this.readInt(var1, 31);
               this.maxDynamicTableByteCount = var1;
               if (var1 < 0 || var1 > this.headerTableSizeSetting) {
                  var var2: StringBuilder = new StringBuilder();
                  var2.append("Invalid dynamic table size update ");
                  var2.append(this.maxDynamicTableByteCount);
                  throw (new IOException(var2.toString())) as java.lang.Throwable;
               }

               this.adjustDynamicTableByteCount();
            } else if (var1 != 16 && var1 != 0) {
               this.readLiteralHeaderWithoutIndexingIndexedName(this.readInt(var1, 15) - 1);
            } else {
               this.readLiteralHeaderWithoutIndexingNewName();
            }
         }
      }

      @Throws(java/io/IOException::class)
      public fun readInt(firstByte: Int, prefixMask: Int): Int {
         var1 = var1 and var2;
         if ((var1 and var2) < var2) {
            return var1;
         } else {
            var1 = 0;

            while (true) {
               var var3: Int = this.readByte();
               if ((var3 and 128) == 0) {
                  return var2 + (var3 shl var1);
               }

               var2 += (var3 and 127) shl var1;
               var1 += 7;
            }
         }
      }
   }

   class Writer  public constructor(headerTableSizeSetting: Int, useCompression: Boolean, out: Buffer) {
      open public Header[] dynamicTable;

      public final var dynamicTable: Array<Header?>
         private set
      public final var dynamicTableByteCount: Int
         private set
      private final var emitDynamicTableSizeUpdate: Boolean
      public final var headerCount: Int
         private set
      public final var headerTableSizeSetting: Int
         private set
      public final var maxDynamicTableByteCount: Int
         private set
      private final var nextHeaderIndex: Int
      private final val out: Buffer
      private final var smallestHeaderTableSizeSetting: Int
      private final val useCompression: Boolean

      fun Writer(var1: Int, var2: Buffer) {
         this(var1, false, var2, 2, null);
      }

      init {
         this.headerTableSizeSetting = var1;
         this.useCompression = var2;
         this.out = var3;
         this.smallestHeaderTableSizeSetting = Integer.MAX_VALUE;
         this.maxDynamicTableByteCount = var1;
         var var4: Array<Header> = new Header[8];
         this.dynamicTable = var4;
         this.nextHeaderIndex = var4.length - 1;
      }

      fun Writer(var1: Buffer) {
         this(0, false, var1, 3, null);
      }

      private fun adjustDynamicTableByteCount() {
         if (this.maxDynamicTableByteCount < this.dynamicTableByteCount) {
            if (this.maxDynamicTableByteCount == 0) {
               this.clearDynamicTable();
            } else {
               this.evictToRecoverBytes(this.dynamicTableByteCount - this.maxDynamicTableByteCount);
            }
         }
      }

      private fun clearDynamicTable() {
         ArraysKt.fill$default(this.dynamicTable, null, 0, 0, 6, null);
         this.nextHeaderIndex = this.dynamicTable.length - 1;
         this.headerCount = 0;
         this.dynamicTableByteCount = 0;
      }

      private fun evictToRecoverBytes(bytesToRecover: Int): Int {
         var var2: Int = 0;
         if (var1 > 0) {
            var2 = this.dynamicTable.length - 1;
            var var3: Int = var1;
            var1 = 0;

            while (true) {
               if (var2 < this.nextHeaderIndex || var3 <= 0) {
                  System.arraycopy(this.dynamicTable, this.nextHeaderIndex + 1, this.dynamicTable, this.nextHeaderIndex + 1 + var1, this.headerCount);
                  Arrays.fill(this.dynamicTable, this.nextHeaderIndex + 1, this.nextHeaderIndex + 1 + var1, null);
                  this.nextHeaderIndex += var1;
                  var2 = var1;
                  break;
               }

               var var5: Header = this.dynamicTable[var2];
               var3 -= var5.hpackSize;
               var var10: Int = this.dynamicTableByteCount;
               var5 = this.dynamicTable[var2];
               this.dynamicTableByteCount = var10 - var5.hpackSize;
               this.headerCount--;
               var1++;
               var2--;
            }
         }

         return var2;
      }

      private fun insertIntoDynamicTable(entry: Header) {
         var var2: Int = var1.hpackSize;
         if (var1.hpackSize > this.maxDynamicTableByteCount) {
            this.clearDynamicTable();
         } else {
            this.evictToRecoverBytes(this.dynamicTableByteCount + var1.hpackSize - this.maxDynamicTableByteCount);
            var var5: Array<Header> = this.dynamicTable;
            if (this.headerCount + 1 > this.dynamicTable.length) {
               var var4: Array<Header> = new Header[this.dynamicTable.length * 2];
               System.arraycopy(var5, 0, var4, var5.length, var5.length);
               this.nextHeaderIndex = this.dynamicTable.length - 1;
               this.dynamicTable = var4;
            }

            this.dynamicTable[this.nextHeaderIndex--] = var1;
            this.headerCount++;
            this.dynamicTableByteCount += var2;
         }
      }

      public fun resizeHeaderTable(headerTableSizeSetting: Int) {
         this.headerTableSizeSetting = var1;
         var1 = Math.min(var1, 16384);
         if (this.maxDynamicTableByteCount != var1) {
            if (var1 < this.maxDynamicTableByteCount) {
               this.smallestHeaderTableSizeSetting = Math.min(this.smallestHeaderTableSizeSetting, var1);
            }

            this.emitDynamicTableSizeUpdate = true;
            this.maxDynamicTableByteCount = var1;
            this.adjustDynamicTableByteCount();
         }
      }

      @Throws(java/io/IOException::class)
      public fun writeByteString(data: ByteString) {
         if (this.useCompression && Huffman.INSTANCE.encodedLength(var1) < var1.size()) {
            var var2: Buffer = new Buffer();
            Huffman.INSTANCE.encode(var1, var2);
            var1 = var2.readByteString();
            this.writeInt(var1.size(), 127, 128);
            this.out.write(var1);
         } else {
            this.writeInt(var1.size(), 127, 0);
            this.out.write(var1);
         }
      }

      @Throws(java/io/IOException::class)
      public fun writeHeaders(headerBlock: List<Header>) {
         if (this.emitDynamicTableSizeUpdate) {
            if (this.smallestHeaderTableSizeSetting < this.maxDynamicTableByteCount) {
               this.writeInt(this.smallestHeaderTableSizeSetting, 31, 32);
            }

            this.emitDynamicTableSizeUpdate = false;
            this.smallestHeaderTableSizeSetting = Integer.MAX_VALUE;
            this.writeInt(this.maxDynamicTableByteCount, 31, 32);
         }

         var var8: Int = var1.size();

         for (int var4 = 0; var4 < var8; var4++) {
            var var3: Int;
            var var10: ByteString;
            var var11: Header;
            var var12: ByteString;
            var var14: Int;
            var11 = var1.get(var4) as Header;
            var10 = var11.name.toAsciiLowercase();
            var12 = var11.value;
            var var13: Int = Hpack.INSTANCE.getNAME_TO_FIRST_INDEX().get(var10);
            label52:
            if (var13 != null) {
               var3 = var13 + 1;
               if (2 <= var3 && 7 >= var3) {
                  if (Hpack.INSTANCE.getSTATIC_HEADER_TABLE()[var3 - 1].value == var12) {
                     var14 = var3;
                     break label52;
                  }

                  if (Hpack.INSTANCE.getSTATIC_HEADER_TABLE()[var3].value == var12) {
                     var14 = var3++;
                     break label52;
                  }
               }

               var14 = var3;
               var3 = -1;
            } else {
               var3 = -1;
               var14 = -1;
            }

            var var7: Int = var3;
            var var6: Int = var14;
            if (var3 == -1) {
               var var5: Int = this.nextHeaderIndex + 1;
               var var9: Int = this.dynamicTable.length;

               while (true) {
                  var7 = var3;
                  var6 = var14;
                  if (var5 >= var9) {
                     break;
                  }

                  var var17: Header = this.dynamicTable[var5];
                  var6 = var14;
                  if (var17.name == var10) {
                     var var18: Header = this.dynamicTable[var5];
                     if (var18.value == var12) {
                        var3 = this.nextHeaderIndex;
                        var7 = Hpack.INSTANCE.getSTATIC_HEADER_TABLE().length + (var5 - var3);
                        var6 = var14;
                        break;
                     }

                     var6 = var14;
                     if (var14 == -1) {
                        var6 = var5 - this.nextHeaderIndex + Hpack.INSTANCE.getSTATIC_HEADER_TABLE().length;
                     }
                  }

                  var5++;
                  var14 = var6;
               }
            }

            if (var7 != -1) {
               this.writeInt(var7, 127, 128);
            } else if (var6 == -1) {
               this.out.writeByte(64);
               this.writeByteString(var10);
               this.writeByteString(var12);
               this.insertIntoDynamicTable(var11);
            } else if (var10.startsWith(Header.PSEUDO_PREFIX) && Header.TARGET_AUTHORITY == var10 xor true) {
               this.writeInt(var6, 15, 0);
               this.writeByteString(var12);
            } else {
               this.writeInt(var6, 63, 64);
               this.writeByteString(var12);
               this.insertIntoDynamicTable(var11);
            }
         }
      }

      public fun writeInt(value: Int, prefixMask: Int, bits: Int) {
         if (var1 < var2) {
            this.out.writeByte(var1 or var3);
         } else {
            this.out.writeByte(var3 or var2);

            for (var1 = var1 - var2; var1 >= 128; var1 >>>= 7) {
               this.out.writeByte(128 or var1 and 127);
            }

            this.out.writeByte(var1);
         }
      }
   }
}
