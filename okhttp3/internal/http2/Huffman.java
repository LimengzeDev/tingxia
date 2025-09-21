package okhttp3.internal.http2

import okhttp3.internal.Util
import okio.BufferedSink
import okio.BufferedSource
import okio.ByteString

object Huffman private constructor() {
   @JvmStatic
   public Huffman INSTANCE;

   private final val CODES: IntArray =
      new int[]{
         8184,
         8388568,
         268435426,
         268435427,
         268435428,
         268435429,
         268435430,
         268435431,
         268435432,
         16777194,
         1073741820,
         268435433,
         268435434,
         1073741821,
         268435435,
         268435436,
         268435437,
         268435438,
         268435439,
         268435440,
         268435441,
         268435442,
         1073741822,
         268435443,
         268435444,
         268435445,
         268435446,
         268435447,
         268435448,
         268435449,
         268435450,
         268435451,
         20,
         1016,
         1017,
         4090,
         8185,
         21,
         248,
         2042,
         1018,
         1019,
         249,
         2043,
         250,
         22,
         23,
         24,
         0,
         1,
         2,
         25,
         26,
         27,
         28,
         29,
         30,
         31,
         92,
         251,
         32764,
         32,
         4091,
         1020,
         8186,
         33,
         93,
         94,
         95,
         96,
         97,
         98,
         99,
         100,
         101,
         102,
         103,
         104,
         105,
         106,
         107,
         108,
         109,
         110,
         111,
         112,
         113,
         114,
         252,
         115,
         253,
         8187,
         524272,
         8188,
         16380,
         34,
         32765,
         3,
         35,
         4,
         36,
         5,
         37,
         38,
         39,
         6,
         116,
         117,
         40,
         41,
         42,
         7,
         43,
         118,
         44,
         8,
         9,
         45,
         119,
         120,
         121,
         122,
         123,
         32766,
         2044,
         16381,
         8189,
         268435452,
         1048550,
         4194258,
         1048551,
         1048552,
         4194259,
         4194260,
         4194261,
         8388569,
         4194262,
         8388570,
         8388571,
         8388572,
         8388573,
         8388574,
         16777195,
         8388575,
         16777196,
         16777197,
         4194263,
         8388576,
         16777198,
         8388577,
         8388578,
         8388579,
         8388580,
         2097116,
         4194264,
         8388581,
         4194265,
         8388582,
         8388583,
         16777199,
         4194266,
         2097117,
         1048553,
         4194267,
         4194268,
         8388584,
         8388585,
         2097118,
         8388586,
         4194269,
         4194270,
         16777200,
         2097119,
         4194271,
         8388587,
         8388588,
         2097120,
         2097121,
         4194272,
         2097122,
         8388589,
         4194273,
         8388590,
         8388591,
         1048554,
         4194274,
         4194275,
         4194276,
         8388592,
         4194277,
         4194278,
         8388593,
         67108832,
         67108833,
         1048555,
         524273,
         4194279,
         8388594,
         4194280,
         33554412,
         67108834,
         67108835,
         67108836,
         134217694,
         134217695,
         67108837,
         16777201,
         33554413,
         524274,
         2097123,
         67108838,
         134217696,
         134217697,
         67108839,
         134217698,
         16777202,
         2097124,
         2097125,
         67108840,
         67108841,
         268435453,
         134217699,
         134217700,
         134217701,
         1048556,
         16777203,
         1048557,
         2097126,
         4194281,
         2097127,
         2097128,
         8388595,
         4194282,
         4194283,
         33554414,
         33554415,
         16777204,
         16777205,
         67108842,
         8388596,
         67108843,
         134217702,
         67108844,
         67108845,
         134217703,
         134217704,
         134217705,
         134217706,
         134217707,
         268435454,
         134217708,
         134217709,
         134217710,
         134217711,
         134217712,
         67108846
      }
      private final val CODE_BIT_COUNTS: ByteArray
   private final val root: okhttp3.internal.http2.Huffman.Node = new Huffman.Node()

   @JvmStatic
   fun {
      var var2: Huffman = new Huffman();
      INSTANCE = var2;
      var var3: ByteArray = new byte[]{
         13,
         23,
         28,
         28,
         28,
         28,
         28,
         28,
         28,
         24,
         30,
         28,
         28,
         30,
         28,
         28,
         28,
         28,
         28,
         28,
         28,
         28,
         30,
         28,
         28,
         28,
         28,
         28,
         28,
         28,
         28,
         28,
         6,
         10,
         10,
         12,
         13,
         6,
         8,
         11,
         10,
         10,
         8,
         11,
         8,
         6,
         6,
         6,
         5,
         5,
         5,
         6,
         6,
         6,
         6,
         6,
         6,
         6,
         7,
         8,
         15,
         6,
         12,
         10,
         13,
         6,
         7,
         7,
         7,
         7,
         7,
         7,
         7,
         7,
         7,
         7,
         7,
         7,
         7,
         7,
         7,
         7,
         7,
         7,
         7,
         7,
         7,
         7,
         8,
         7,
         8,
         13,
         19,
         13,
         14,
         6,
         15,
         5,
         6,
         5,
         6,
         5,
         6,
         6,
         6,
         5,
         7,
         7,
         6,
         6,
         6,
         5,
         6,
         7,
         6,
         5,
         5,
         6,
         7,
         7,
         7,
         7,
         7,
         15,
         11,
         14,
         13,
         28,
         20,
         22,
         20,
         20,
         22,
         22,
         22,
         23,
         22,
         23,
         23,
         23,
         23,
         23,
         24,
         23,
         24,
         24,
         22,
         23,
         24,
         23,
         23,
         23,
         23,
         21,
         22,
         23,
         22,
         23,
         23,
         24,
         22,
         21,
         20,
         22,
         22,
         23,
         23,
         21,
         23,
         22,
         22,
         24,
         21,
         22,
         23,
         23,
         21,
         21,
         22,
         21,
         23,
         22,
         23,
         23,
         20,
         22,
         22,
         22,
         23,
         22,
         22,
         23,
         26,
         26,
         20,
         19,
         22,
         23,
         22,
         25,
         26,
         26,
         26,
         27,
         27,
         26,
         24,
         25,
         19,
         21,
         26,
         27,
         27,
         26,
         27,
         24,
         21,
         21,
         26,
         26,
         28,
         27,
         27,
         27,
         20,
         24,
         20,
         21,
         22,
         21,
         21,
         23,
         22,
         22,
         25,
         25,
         24,
         24,
         26,
         23,
         26,
         27,
         26,
         26,
         27,
         27,
         27,
         27,
         27,
         28,
         27,
         27,
         27,
         27,
         27,
         26
      };
      CODE_BIT_COUNTS = var3;
      var var1: Int = var3.length;

      for (int var0 = 0; var0 < var1; var0++) {
         var2.addCode(var0, CODES[var0], CODE_BIT_COUNTS[var0]);
      }
   }


   private fun addCode(symbol: Int, code: Int, codeBitCount: Int) {
      var var6: Huffman.Node = new Huffman.Node(var1, var3);
      var var4: Huffman.Node = root;

      while (var3 > 8) {
         var3 -= 8;
         var1 = var2 ushr var3 and 255;
         var var7: Array<Huffman.Node> = var4.getChildren();
         var var5: Huffman.Node = var7[var1];
         var4 = var7[var1];
         if (var5 == null) {
            var4 = new Huffman.Node();
            var7[var1] = var4;
         }
      }

      var1 = 8 - var3;
      var2 = var2 shl 8 - var3 and 255;
      var var11: Array<Huffman.Node> = var4.getChildren();
      ArraysKt.fill(var11, var6, var2, (1 shl var1) + var2);
   }

   public fun decode(source: BufferedSource, byteCount: Long, sink: BufferedSink) {
      var var10: Huffman.Node = root;
      var var6: Int = 0;
      var var8: Long = 0L;
      var var5: Int = 0;

      while (true) {
         var var11: Huffman.Node = var10;
         var var7: Int = var5;
         if (var8 >= var2) {
            while (var7 > 0) {
               var var12: Array<Huffman.Node> = var11.getChildren();
               var var13: Huffman.Node = var12[var6 shl 8 - var7 and 255];
               if (var13.getChildren() != null || var13.getTerminalBitCount() > var7) {
                  break;
               }

               var4.writeByte(var13.getSymbol());
               var7 -= var13.getTerminalBitCount();
               var11 = root;
            }

            return;
         }

         var6 = var6 shl 8 or Util.and(var1.readByte(), 255);
         var5 += 8;

         while (var5 >= 8) {
            var7 = var5 - 8;
            var var15: Array<Huffman.Node> = var10.getChildren();
            var10 = var15[var6 ushr var7 and 255];
            if (var10.getChildren() == null) {
               var4.writeByte(var10.getSymbol());
               var5 -= var10.getTerminalBitCount();
               var10 = root;
            } else {
               var5 = var7;
            }
         }

         var8++;
      }
   }

   @Throws(java/io/IOException::class)
   public fun encode(source: ByteString, sink: BufferedSink) {
      var var5: Int = var1.size();
      var var4: Int = 0;
      var var8: Long = 0L;

      var var3: Int;
      for (var3 = 0; var4 < var5; var4++) {
         var var7: Int = Util.and(var1.getByte(var4), 255);
         var8 = var8 shl CODE_BIT_COUNTS[var7] or (long)CODES[var7];
         var3 += CODE_BIT_COUNTS[var7];

         while (var3 >= 8) {
            var3 -= 8;
            var2.writeByte((int)(var8 shr var3));
         }
      }

      if (var3 > 0) {
         var2.writeByte((int)(var8 shl 8 - var3 or 255L ushr var3));
      }
   }

   public fun encodedLength(bytes: ByteString): Int {
      var var3: Int = var1.size();
      var var5: Long = 0L;

      for (int var2 = 0; var2 < var3; var2++) {
         var5 += (long)CODE_BIT_COUNTS[Util.and(var1.getByte(var2), 255)];
      }

      return (int)(var5 + (long)7 shr 3);
   }

   private class Node {
      private Huffman.Node[] children;

      public final val children: Array<okhttp3.internal.http2.Huffman.Node?>?
      public final val symbol: Int
      public final val terminalBitCount: Int

      public constructor()  {
         this.children = new Huffman.Node[256];
         this.symbol = 0;
         this.terminalBitCount = 0;
      }

      public constructor(symbol: Int, bits: Int)  {
         this.children = null as Huffman.Node[];
         this.symbol = var1;
         var var4: Int = var2 and 7;
         var1 = var2 and 7;
         if (var4 == 0) {
            var1 = 8;
         }

         this.terminalBitCount = var1;
      }
   }
}
