package okhttp3.internal.http2

import kotlin.jvm.internal.Intrinsics
import okhttp3.internal.Util
import okio.ByteString

object Http2 private constructor() {
   @JvmStatic
   private java.lang.String[] BINARY;
   @JvmStatic
   private java.lang.String[] FLAGS = new java.lang.String[64];
   @JvmStatic
   private java.lang.String[] FRAME_NAMES = new java.lang.String[]{
      "DATA", "HEADERS", "PRIORITY", "RST_STREAM", "SETTINGS", "PUSH_PROMISE", "PING", "GOAWAY", "WINDOW_UPDATE", "CONTINUATION"
   };
   @JvmStatic
   public Http2 INSTANCE = new Http2();

   private final val BINARY: Array<String>
   public final val CONNECTION_PREFACE: ByteString = ByteString.Companion.encodeUtf8("PRI * HTTP/2.0\r\n\r\nSM\r\n\r\n")
   private final val FLAGS: Array<String?>
   public const val FLAG_ACK: Int = 1
   public const val FLAG_COMPRESSED: Int = 32
   public const val FLAG_END_HEADERS: Int = 4
   public const val FLAG_END_PUSH_PROMISE: Int = 4
   public const val FLAG_END_STREAM: Int = 1
   public const val FLAG_NONE: Int = 0
   public const val FLAG_PADDED: Int = 8
   public const val FLAG_PRIORITY: Int = 32
   private final val FRAME_NAMES: Array<String>
   public const val INITIAL_MAX_FRAME_SIZE: Int = 16384
   public const val TYPE_CONTINUATION: Int = 9
   public const val TYPE_DATA: Int = 0
   public const val TYPE_GOAWAY: Int = 7
   public const val TYPE_HEADERS: Int = 1
   public const val TYPE_PING: Int = 6
   public const val TYPE_PRIORITY: Int = 2
   public const val TYPE_PUSH_PROMISE: Int = 5
   public const val TYPE_RST_STREAM: Int = 3
   public const val TYPE_SETTINGS: Int = 4
   public const val TYPE_WINDOW_UPDATE: Int = 8

   @JvmStatic
   fun {
      var var6: Array<java.lang.String> = new java.lang.String[256];

      for (int var0 = 0; var0 < 256; var0++) {
         var var7: java.lang.String = Integer.toBinaryString(var0);
         var6[var0] = StringsKt.replace$default(Util.format("%8s", var7), ' ', '0', false, 4, null);
      }

      BINARY = var6;
      FLAGS[0] = "";
      FLAGS[1] = "END_STREAM";
      var var14: IntArray = new int[]{1};
      FLAGS[8] = "PADDED";

      for (int var9 = 0; var9 < 1; var9++) {
         FLAGS[var14[var9] or 8] = Intrinsics.stringPlus(FLAGS[var14[var9]], "|PADDED");
      }

      FLAGS[4] = "END_HEADERS";
      FLAGS[32] = "PRIORITY";
      FLAGS[36] = "END_HEADERS|PRIORITY";

      for (int var10 = 0; var10 < 3; var10++) {
         var var3: Int = new int[]{4, 32, 36}[var10];

         for (int var12 = 0; var12 < 1; var12++) {
            var var5: Int = var14[var12];
            var var19: Array<java.lang.String> = FLAGS;
            var var4: Int = var5 or var3;
            var var8: StringBuilder = new StringBuilder();
            var8.append(var19[var5]);
            var8.append("|");
            var8.append(var19[var3]);
            var19[var4] = var8.toString();
            var8 = new StringBuilder();
            var8.append(var19[var5]);
            var8.append("|");
            var8.append(var19[var3]);
            var8.append("|PADDED");
            var19[var4 or 8] = var8.toString();
         }
      }

      var var13: Int = FLAGS.length;

      for (int var11 = 0; var11 < var13; var11++) {
         if (FLAGS[var11] == null) {
            FLAGS[var11] = BINARY[var11];
         }
      }
   }


   public fun formatFlags(type: Int, flags: Int): String {
      if (var2 == 0) {
         return "";
      } else {
         if (var1 != 2 && var1 != 3) {
            if (var1 == 4 || var1 == 6) {
               var var7: java.lang.String;
               if (var2 == 1) {
                  var7 = "ACK";
               } else {
                  var7 = BINARY[var2];
               }

               return var7;
            }

            if (var1 != 7 && var1 != 8) {
               var var5: java.lang.String;
               if (var2 < FLAGS.length) {
                  var5 = FLAGS[var2];
               } else {
                  var5 = BINARY[var2];
               }

               if (var1 == 5 && (var2 and 4) != 0) {
                  var5 = StringsKt.replace$default(var5, "HEADERS", "PUSH_PROMISE", false, 4, null);
               } else {
                  var5 = var5;
                  if (var1 == 0) {
                     var5 = var5;
                     if ((var2 and 32) != 0) {
                        var5 = StringsKt.replace$default(var5, "PRIORITY", "COMPRESSED", false, 4, null);
                     }
                  }
               }

               return var5;
            }
         }

         return BINARY[var2];
      }
   }

   internal fun formattedType(type: Int): String {
      var var3: java.lang.String;
      if (var1 < FRAME_NAMES.length) {
         var3 = FRAME_NAMES[var1];
      } else {
         var3 = Util.format("0x%02x", var1);
      }

      return var3;
   }

   public fun frameLog(inbound: Boolean, streamId: Int, length: Int, type: Int, flags: Int): String {
      var var8: java.lang.String = this.formattedType$okhttp(var4);
      var var7: java.lang.String = this.formatFlags(var4, var5);
      var var6: java.lang.String;
      if (var1) {
         var6 = "<<";
      } else {
         var6 = ">>";
      }

      return Util.format("%s 0x%08x %5d %-13s %s", var6, var2, var3, var8, var7);
   }
}
