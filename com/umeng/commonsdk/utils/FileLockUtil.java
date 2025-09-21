package com.umeng.commonsdk.utils;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileLock;

public class FileLockUtil {
   private final Object lockObject = new Object();

   private static FileLock getFileLock(String var0) {
      label35: {
         FileNotFoundException var1;
         label34: {
            label33: {
               try {
                  RandomAccessFile var9 = new RandomAccessFile(var0, "rw");
                  var7 = var9.getChannel();
               } catch (FileNotFoundException var5) {
                  var1 = var5;
                  var7 = null;
                  break label33;
               } catch (IOException var6) {
                  var1 = var6;
                  var7 = null;
                  break label34;
               }

               try {
                  return var7.lock();
               } catch (FileNotFoundException var3) {
                  var1 = var3;
               } catch (IOException var4) {
                  var1 = var4;
                  break label34;
               }
            }

            var1.printStackTrace();
            break label35;
         }

         var1.printStackTrace();
      }

      if (var7 != null) {
         try {
            var7.close();
         } catch (IOException var2) {
            var2.printStackTrace();
         }
      }

      return null;
   }

   public void doFileOperateion(File param1, FileLockCallback param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 1
      // 01: invokevirtual java/io/File.exists ()Z
      // 04: ifne 08
      // 07: return
      // 08: aload 0
      // 09: getfield com/umeng/commonsdk/utils/FileLockUtil.lockObject Ljava/lang/Object;
      // 0c: astore 3
      // 0d: aload 3
      // 0e: monitorenter
      // 0f: aload 1
      // 10: invokevirtual java/io/File.getAbsolutePath ()Ljava/lang/String;
      // 13: invokestatic com/umeng/commonsdk/utils/FileLockUtil.getFileLock (Ljava/lang/String;)Ljava/nio/channels/FileLock;
      // 16: astore 4
      // 18: aload 4
      // 1a: ifnull 74
      // 1d: aload 2
      // 1e: aload 1
      // 1f: invokevirtual java/io/File.getName ()Ljava/lang/String;
      // 22: invokeinterface com/umeng/commonsdk/utils/FileLockCallback.onFileLock (Ljava/lang/String;)Z 2
      // 27: pop
      // 28: aload 4
      // 2a: invokevirtual java/nio/channels/FileLock.release ()V
      // 2d: aload 4
      // 2f: invokevirtual java/nio/channels/FileLock.channel ()Ljava/nio/channels/FileChannel;
      // 32: invokevirtual java/nio/channels/FileChannel.close ()V
      // 35: goto 74
      // 38: astore 1
      // 39: aload 1
      // 3a: invokevirtual java/io/IOException.printStackTrace ()V
      // 3d: goto 74
      // 40: astore 1
      // 41: goto 5d
      // 44: astore 1
      // 45: aload 1
      // 46: invokevirtual java/lang/Exception.printStackTrace ()V
      // 49: aload 4
      // 4b: invokevirtual java/nio/channels/FileLock.release ()V
      // 4e: aload 4
      // 50: invokevirtual java/nio/channels/FileLock.channel ()Ljava/nio/channels/FileChannel;
      // 53: invokevirtual java/nio/channels/FileChannel.close ()V
      // 56: goto 74
      // 59: astore 1
      // 5a: goto 39
      // 5d: aload 4
      // 5f: invokevirtual java/nio/channels/FileLock.release ()V
      // 62: aload 4
      // 64: invokevirtual java/nio/channels/FileLock.channel ()Ljava/nio/channels/FileChannel;
      // 67: invokevirtual java/nio/channels/FileChannel.close ()V
      // 6a: goto 72
      // 6d: astore 2
      // 6e: aload 2
      // 6f: invokevirtual java/io/IOException.printStackTrace ()V
      // 72: aload 1
      // 73: athrow
      // 74: aload 3
      // 75: monitorexit
      // 76: return
      // 77: astore 1
      // 78: aload 3
      // 79: monitorexit
      // 7a: aload 1
      // 7b: athrow
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void doFileOperateion(File var1, FileLockCallback var2, int var3) {
      if (var1.exists()) {
         Object var4 = this.lockObject;
         synchronized (var4){} // $VF: monitorenter 

         Throwable var10000;
         label713: {
            FileLock var5;
            try {
               var5 = getFileLock(var1.getAbsolutePath());
            } catch (Throwable var149) {
               var10000 = var149;
               boolean var10001 = false;
               break label713;
            }

            label680:
            if (var5 != null) {
               label696: {
                  label695: {
                     label710: {
                        try {
                           try {
                              var2.onFileLock((File)var1, var3);
                              break label710;
                           } catch (Exception var147) {
                              var1 = var147;
                           }
                        } catch (Throwable var148) {
                           var10000 = var148;
                           boolean var154 = false;
                           break label696;
                        }

                        try {
                           var1.printStackTrace();
                        } catch (Throwable var146) {
                           var10000 = var146;
                           boolean var155 = false;
                           break label696;
                        }

                        try {
                           var5.release();
                           var5.channel().close();
                           break label680;
                        } finally {
                           break label695;
                        }
                     }

                     label685:
                     try {
                        var5.release();
                        var5.channel().close();
                        break label680;
                     } finally {
                        break label685;
                     }
                  }

                  try {
                     var1.printStackTrace();
                     break label680;
                  } catch (Throwable var143) {
                     var10000 = var143;
                     boolean var158 = false;
                     break label713;
                  }
               }

               Throwable var150 = var10000;

               try {
                  var5.release();
                  var5.channel().close();
               } catch (Throwable var141) {
                  Throwable var152 = var141;

                  label669:
                  try {
                     var152.printStackTrace();
                     break label669;
                  } catch (Throwable var140) {
                     var10000 = var140;
                     boolean var156 = false;
                     break label713;
                  }
               }

               try {
                  throw var150;
               } catch (Throwable var139) {
                  var10000 = var139;
                  boolean var157 = false;
                  break label713;
               }
            }

            label676:
            try {
               // $VF: monitorexit
               return;
            } catch (Throwable var142) {
               var10000 = var142;
               boolean var159 = false;
               break label676;
            }
         }

         while (true) {
            Throwable var151 = var10000;

            try {
               // $VF: monitorexit
               throw var151;
            } catch (Throwable var138) {
               var10000 = var138;
               boolean var160 = false;
               continue;
            }
         }
      }
   }

   public void doFileOperateion(File param1, FileLockCallback param2, Object param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 1
      // 01: invokevirtual java/io/File.exists ()Z
      // 04: ifne 08
      // 07: return
      // 08: aload 0
      // 09: getfield com/umeng/commonsdk/utils/FileLockUtil.lockObject Ljava/lang/Object;
      // 0c: astore 4
      // 0e: aload 4
      // 10: monitorenter
      // 11: aload 1
      // 12: invokevirtual java/io/File.getAbsolutePath ()Ljava/lang/String;
      // 15: invokestatic com/umeng/commonsdk/utils/FileLockUtil.getFileLock (Ljava/lang/String;)Ljava/nio/channels/FileLock;
      // 18: astore 5
      // 1a: aload 5
      // 1c: ifnull 77
      // 1f: aload 2
      // 20: aload 1
      // 21: invokevirtual java/io/File.getName ()Ljava/lang/String;
      // 24: aload 3
      // 25: invokeinterface com/umeng/commonsdk/utils/FileLockCallback.onFileLock (Ljava/lang/String;Ljava/lang/Object;)Z 3
      // 2a: pop
      // 2b: aload 5
      // 2d: invokevirtual java/nio/channels/FileLock.release ()V
      // 30: aload 5
      // 32: invokevirtual java/nio/channels/FileLock.channel ()Ljava/nio/channels/FileChannel;
      // 35: invokevirtual java/nio/channels/FileChannel.close ()V
      // 38: goto 77
      // 3b: astore 1
      // 3c: aload 1
      // 3d: invokevirtual java/io/IOException.printStackTrace ()V
      // 40: goto 77
      // 43: astore 1
      // 44: goto 60
      // 47: astore 1
      // 48: aload 1
      // 49: invokevirtual java/lang/Exception.printStackTrace ()V
      // 4c: aload 5
      // 4e: invokevirtual java/nio/channels/FileLock.release ()V
      // 51: aload 5
      // 53: invokevirtual java/nio/channels/FileLock.channel ()Ljava/nio/channels/FileChannel;
      // 56: invokevirtual java/nio/channels/FileChannel.close ()V
      // 59: goto 77
      // 5c: astore 1
      // 5d: goto 3c
      // 60: aload 5
      // 62: invokevirtual java/nio/channels/FileLock.release ()V
      // 65: aload 5
      // 67: invokevirtual java/nio/channels/FileLock.channel ()Ljava/nio/channels/FileChannel;
      // 6a: invokevirtual java/nio/channels/FileChannel.close ()V
      // 6d: goto 75
      // 70: astore 2
      // 71: aload 2
      // 72: invokevirtual java/io/IOException.printStackTrace ()V
      // 75: aload 1
      // 76: athrow
      // 77: aload 4
      // 79: monitorexit
      // 7a: return
      // 7b: astore 1
      // 7c: aload 4
      // 7e: monitorexit
      // 7f: aload 1
      // 80: athrow
   }

   public void doFileOperateion(String param1, FileLockCallback param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: new java/io/File
      // 03: dup
      // 04: aload 1
      // 05: invokespecial java/io/File.<init> (Ljava/lang/String;)V
      // 08: astore 4
      // 0a: aload 4
      // 0c: invokevirtual java/io/File.exists ()Z
      // 0f: ifne 13
      // 12: return
      // 13: aload 0
      // 14: getfield com/umeng/commonsdk/utils/FileLockUtil.lockObject Ljava/lang/Object;
      // 17: astore 3
      // 18: aload 3
      // 19: monitorenter
      // 1a: aload 1
      // 1b: invokestatic com/umeng/commonsdk/utils/FileLockUtil.getFileLock (Ljava/lang/String;)Ljava/nio/channels/FileLock;
      // 1e: astore 1
      // 1f: aload 1
      // 20: ifnull 75
      // 23: aload 2
      // 24: aload 4
      // 26: invokevirtual java/io/File.getName ()Ljava/lang/String;
      // 29: invokeinterface com/umeng/commonsdk/utils/FileLockCallback.onFileLock (Ljava/lang/String;)Z 2
      // 2e: pop
      // 2f: aload 1
      // 30: invokevirtual java/nio/channels/FileLock.release ()V
      // 33: aload 1
      // 34: invokevirtual java/nio/channels/FileLock.channel ()Ljava/nio/channels/FileChannel;
      // 37: invokevirtual java/nio/channels/FileChannel.close ()V
      // 3a: goto 75
      // 3d: astore 1
      // 3e: aload 1
      // 3f: invokevirtual java/io/IOException.printStackTrace ()V
      // 42: goto 75
      // 45: astore 2
      // 46: goto 60
      // 49: astore 2
      // 4a: aload 2
      // 4b: invokevirtual java/lang/Exception.printStackTrace ()V
      // 4e: aload 1
      // 4f: invokevirtual java/nio/channels/FileLock.release ()V
      // 52: aload 1
      // 53: invokevirtual java/nio/channels/FileLock.channel ()Ljava/nio/channels/FileChannel;
      // 56: invokevirtual java/nio/channels/FileChannel.close ()V
      // 59: goto 75
      // 5c: astore 1
      // 5d: goto 3e
      // 60: aload 1
      // 61: invokevirtual java/nio/channels/FileLock.release ()V
      // 64: aload 1
      // 65: invokevirtual java/nio/channels/FileLock.channel ()Ljava/nio/channels/FileChannel;
      // 68: invokevirtual java/nio/channels/FileChannel.close ()V
      // 6b: goto 73
      // 6e: astore 1
      // 6f: aload 1
      // 70: invokevirtual java/io/IOException.printStackTrace ()V
      // 73: aload 2
      // 74: athrow
      // 75: aload 3
      // 76: monitorexit
      // 77: return
      // 78: astore 1
      // 79: aload 3
      // 7a: monitorexit
      // 7b: aload 1
      // 7c: athrow
   }
}
