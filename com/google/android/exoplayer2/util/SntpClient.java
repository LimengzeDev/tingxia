package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.upstream.Loader;
import com.google.android.exoplayer2.upstream.Loader.Callback;
import com.google.android.exoplayer2.upstream.Loader.Loadable;
import com.google.android.exoplayer2.util.SntpClient.InitializationCallback;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.Arrays;
import java.util.ConcurrentModificationException;

public final class SntpClient {
   public static final String DEFAULT_NTP_HOST = "time.android.com";
   private static final int NTP_LEAP_NOSYNC = 3;
   private static final int NTP_MODE_BROADCAST = 5;
   private static final int NTP_MODE_CLIENT = 3;
   private static final int NTP_MODE_SERVER = 4;
   private static final int NTP_PACKET_SIZE = 48;
   private static final int NTP_PORT = 123;
   private static final int NTP_STRATUM_DEATH = 0;
   private static final int NTP_STRATUM_MAX = 15;
   private static final int NTP_VERSION = 3;
   private static final long OFFSET_1900_TO_1970 = 2208988800L;
   private static final int ORIGINATE_TIME_OFFSET = 24;
   private static final int RECEIVE_TIME_OFFSET = 32;
   private static final int TIMEOUT_MS = 10000;
   private static final int TRANSMIT_TIME_OFFSET = 40;
   private static long elapsedRealtimeOffsetMs;
   private static boolean isInitialized;
   private static final Object loaderLock = new Object();
   private static String ntpHost;
   private static final Object valueLock = new Object();

   private SntpClient() {
   }

   private static void checkValidServerReply(byte var0, byte var1, int var2, long var3) throws IOException {
      if (var0 != 3) {
         if (var1 != 4 && var1 != 5) {
            StringBuilder var6 = new StringBuilder(26);
            var6.append("SNTP: Untrusted mode: ");
            var6.append((int)var1);
            throw new IOException(var6.toString());
         } else if (var2 == 0 || var2 > 15) {
            StringBuilder var5 = new StringBuilder(36);
            var5.append("SNTP: Untrusted stratum: ");
            var5.append(var2);
            throw new IOException(var5.toString());
         } else if (var3 == 0L) {
            throw new IOException("SNTP: Zero transmitTime");
         }
      } else {
         throw new IOException("SNTP: Unsynchronized server");
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static long getElapsedRealtimeOffsetMs() {
      Object var3 = valueLock;
      synchronized (var3){} // $VF: monitorenter 

      Throwable var10000;
      label114: {
         long var0;
         label108: {
            try {
               if (isInitialized) {
                  var0 = elapsedRealtimeOffsetMs;
                  break label108;
               }
            } catch (Throwable var15) {
               var10000 = var15;
               boolean var10001 = false;
               break label114;
            }

            var0 = -9223372036854775807L;
         }

         label100:
         try {
            // $VF: monitorexit
            return var0;
         } catch (Throwable var14) {
            var10000 = var14;
            boolean var16 = false;
            break label100;
         }
      }

      while (true) {
         Throwable var2 = var10000;

         try {
            // $VF: monitorexit
            throw var2;
         } catch (Throwable var13) {
            var10000 = var13;
            boolean var17 = false;
            continue;
         }
      }
   }

   public static String getNtpHost() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.NullPointerException: Cannot read field "id" because the return value of "org.jetbrains.java.decompiler.modules.decompiler.flow.FlattenStatementsHelper.getDirectNode(org.jetbrains.java.decompiler.modules.decompiler.stats.Statement)" is null
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:179)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.processStatement(ExprProcessor.java:112)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.getFinallyInformation(FinallyProcessor.java:136)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.iterateGraph(FinallyProcessor.java:85)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:178)
      //
      // Bytecode:
      // 00: getstatic com/google/android/exoplayer2/util/SntpClient.valueLock Ljava/lang/Object;
      // 03: astore 0
      // 04: aload 0
      // 05: monitorenter
      // 06: getstatic com/google/android/exoplayer2/util/SntpClient.ntpHost Ljava/lang/String;
      // 09: astore 1
      // 0a: aload 0
      // 0b: monitorexit
      // 0c: aload 1
      // 0d: areturn
      // 0e: astore 1
      // 0f: aload 0
      // 10: monitorexit
      // 11: aload 1
      // 12: athrow
   }

   public static void initialize(Loader var0, InitializationCallback var1) {
      if (isInitialized()) {
         if (var1 != null) {
            var1.onInitialized();
         }
      } else {
         Loader var2 = var0;
         if (var0 == null) {
            var2 = new Loader("SntpClient");
         }

         var2.startLoading(new SntpClient.NtpTimeLoadable(), new SntpClient.NtpTimeCallback(var1), 1);
      }
   }

   public static boolean isInitialized() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.NullPointerException: Cannot read field "id" because the return value of "org.jetbrains.java.decompiler.modules.decompiler.flow.FlattenStatementsHelper.getDirectNode(org.jetbrains.java.decompiler.modules.decompiler.stats.Statement)" is null
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:179)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.processStatement(ExprProcessor.java:112)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.getFinallyInformation(FinallyProcessor.java:136)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.iterateGraph(FinallyProcessor.java:85)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:178)
      //
      // Bytecode:
      // 00: getstatic com/google/android/exoplayer2/util/SntpClient.valueLock Ljava/lang/Object;
      // 03: astore 1
      // 04: aload 1
      // 05: monitorenter
      // 06: getstatic com/google/android/exoplayer2/util/SntpClient.isInitialized Z
      // 09: istore 0
      // 0a: aload 1
      // 0b: monitorexit
      // 0c: iload 0
      // 0d: ireturn
      // 0e: astore 2
      // 0f: aload 1
      // 10: monitorexit
      // 11: aload 2
      // 12: athrow
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static long loadNtpTimeOffsetMs() throws IOException {
      InetAddress var16 = InetAddress.getByName(getNtpHost());
      DatagramSocket var13 = new DatagramSocket();

      long var3;
      long var37;
      long var39;
      label139: {
         Throwable var10000;
         label140: {
            byte[] var14;
            DatagramPacket var15;
            try {
               var13.setSoTimeout(10000);
               var14 = new byte[48];
               var15 = new DatagramPacket(var14, 48, var16, 123);
            } catch (Throwable var36) {
               var10000 = var36;
               boolean var10001 = false;
               break label140;
            }

            var14[0] = 27;

            try {
               var39 = System.currentTimeMillis();
               var37 = android.os.SystemClock.elapsedRealtime();
               writeTimestamp(var14, 40, var39);
               var13.send(var15);
               var15 = new DatagramPacket(var14, 48);
               var13.receive(var15);
               var3 = android.os.SystemClock.elapsedRealtime();
            } catch (Throwable var35) {
               var10000 = var35;
               boolean var42 = false;
               break label140;
            }

            var37 = var39 + (var3 - var37);
            byte var0 = (byte)(var14[0] >> 6 & 3);
            byte var1 = (byte)(var14[0] & 7);
            byte var2 = var14[1];

            label126:
            try {
               long var9 = readTimestamp(var14, 24);
               var39 = readTimestamp(var14, 32);
               long var11 = readTimestamp(var14, 40);
               checkValidServerReply(var0, var1, var2 & 255, var11);
               var39 = (var39 - var9 + (var11 - var37)) / 2L;
               break label139;
            } catch (Throwable var34) {
               var10000 = var34;
               boolean var43 = false;
               break label126;
            }
         }

         Throwable var40 = var10000;

         try {
            var13.close();
         } catch (Throwable var33) {
            var40.addSuppressed(var33);
            throw var40;
         }

         throw var40;
      }

      var13.close();
      return var37 + var39 - var3;
   }

   private static long read32(byte[] var0, int var1) {
      int var2 = var0[var1];
      int var3 = var0[var1 + 1];
      int var4 = var0[var1 + 2];
      byte var5 = var0[var1 + 3];
      var1 = var2;
      if ((var2 & 128) == 128) {
         var1 = (var2 & 127) + 128;
      }

      var2 = var3;
      if ((var3 & 128) == 128) {
         var2 = (var3 & 127) + 128;
      }

      var3 = var4;
      if ((var4 & 128) == 128) {
         var3 = (var4 & 127) + 128;
      }

      var4 = var5;
      if ((var5 & 128) == 128) {
         var4 = (var5 & 127) + 128;
      }

      return ((long)var1 << 24) + ((long)var2 << 16) + ((long)var3 << 8) + (long)var4;
   }

   private static long readTimestamp(byte[] var0, int var1) {
      long var2 = read32(var0, var1);
      long var4 = read32(var0, var1 + 4);
      return var2 == 0L && var4 == 0L ? 0L : (var2 - 2208988800L) * 1000L + var4 * 1000L / 4294967296L;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static void setNtpHost(String var0) {
      Object var1 = valueLock;
      synchronized (var1){} // $VF: monitorenter 

      Throwable var10000;
      label96: {
         try {
            if (!ntpHost.equals(var0)) {
               ntpHost = var0;
               isInitialized = false;
            }

            // $VF: monitorexit
         } catch (Throwable var13) {
            var10000 = var13;
            boolean var10001 = false;
            break label96;
         }

         label93:
         try {
            return;
         } catch (Throwable var12) {
            var10000 = var12;
            boolean var15 = false;
            break label93;
         }
      }

      while (true) {
         Throwable var14 = var10000;

         try {
            // $VF: monitorexit
            throw var14;
         } catch (Throwable var11) {
            var10000 = var11;
            boolean var16 = false;
            continue;
         }
      }
   }

   private static void writeTimestamp(byte[] var0, int var1, long var2) {
      if (var2 == 0L) {
         Arrays.fill(var0, var1, var1 + 8, (byte)0);
      } else {
         long var8 = var2 / 1000L;
         long var6 = var8 + 2208988800L;
         int var5 = var1 + 1;
         var0[var1] = (byte)((int)(var6 >> 24));
         int var4 = var5 + 1;
         var0[var5] = (byte)((int)(var6 >> 16));
         var1 = var4 + 1;
         var0[var4] = (byte)((int)(var6 >> 8));
         var4 = var1 + 1;
         var0[var1] = (byte)((int)(var6 >> 0));
         var2 = (var2 - var8 * 1000L) * 4294967296L / 1000L;
         var1 = var4 + 1;
         var0[var4] = (byte)((int)(var2 >> 24));
         var4 = var1 + 1;
         var0[var1] = (byte)((int)(var2 >> 16));
         var0[var4] = (byte)((int)(var2 >> 8));
         var0[var4 + 1] = (byte)((int)(Math.random() * 255.0));
      }
   }

   private static final class NtpTimeCallback implements Callback<Loadable> {
      private final InitializationCallback callback;

      public NtpTimeCallback(InitializationCallback var1) {
         this.callback = var1;
      }

      public void onLoadCanceled(Loadable var1, long var2, long var4, boolean var6) {
      }

      public void onLoadCompleted(Loadable var1, long var2, long var4) {
         if (this.callback != null) {
            if (!SntpClient.isInitialized()) {
               this.callback.onInitializationFailed(new IOException(new ConcurrentModificationException()));
            } else {
               this.callback.onInitialized();
            }
         }
      }

      public Loader.LoadErrorAction onLoadError(Loadable var1, long var2, long var4, IOException var6, int var7) {
         InitializationCallback var8 = this.callback;
         if (var8 != null) {
            var8.onInitializationFailed(var6);
         }

         return Loader.DONT_RETRY;
      }
   }

   private static final class NtpTimeLoadable implements Loadable {
      private NtpTimeLoadable() {
      }

      public void cancelLoad() {
      }

      public void load() throws IOException {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         // java.lang.RuntimeException: parsing failure!
         //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
         //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
         //
         // Bytecode:
         // 00: invokestatic com/google/android/exoplayer2/util/SntpClient.access$100 ()Ljava/lang/Object;
         // 03: astore 3
         // 04: aload 3
         // 05: monitorenter
         // 06: invokestatic com/google/android/exoplayer2/util/SntpClient.access$200 ()Ljava/lang/Object;
         // 09: astore 5
         // 0b: aload 5
         // 0d: monitorenter
         // 0e: invokestatic com/google/android/exoplayer2/util/SntpClient.access$300 ()Z
         // 11: ifeq 1a
         // 14: aload 5
         // 16: monitorexit
         // 17: aload 3
         // 18: monitorexit
         // 19: return
         // 1a: aload 5
         // 1c: monitorexit
         // 1d: invokestatic com/google/android/exoplayer2/util/SntpClient.access$400 ()J
         // 20: lstore 1
         // 21: invokestatic com/google/android/exoplayer2/util/SntpClient.access$200 ()Ljava/lang/Object;
         // 24: astore 5
         // 26: aload 5
         // 28: monitorenter
         // 29: lload 1
         // 2a: invokestatic com/google/android/exoplayer2/util/SntpClient.access$502 (J)J
         // 2d: pop2
         // 2e: bipush 1
         // 2f: invokestatic com/google/android/exoplayer2/util/SntpClient.access$302 (Z)Z
         // 32: pop
         // 33: aload 5
         // 35: monitorexit
         // 36: aload 3
         // 37: monitorexit
         // 38: return
         // 39: astore 4
         // 3b: aload 5
         // 3d: monitorexit
         // 3e: aload 4
         // 40: athrow
         // 41: astore 4
         // 43: aload 5
         // 45: monitorexit
         // 46: aload 4
         // 48: athrow
         // 49: astore 4
         // 4b: aload 3
         // 4c: monitorexit
         // 4d: aload 4
         // 4f: athrow
      }
   }
}
