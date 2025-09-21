package com.davemorrissey.labs.subscaleview.decoder;

import android.app.ActivityManager;
import android.app.ActivityManager.MemoryInfo;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapRegionDecoder;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.Bitmap.Config;
import android.graphics.BitmapFactory.Options;
import android.net.Uri;
import android.os.Build.VERSION;
import android.util.Log;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import java.io.File;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

public class SkiaPooledImageRegionDecoder implements ImageRegionDecoder {
   private static final String ASSET_PREFIX = "file:///android_asset/";
   private static final String FILE_PREFIX = "file://";
   private static final String RESOURCE_PREFIX = "android.resource://";
   private static final String TAG = "SkiaPooledImageRegionDecoder";
   private static boolean debug;
   private final Config bitmapConfig;
   private Context context;
   private final ReadWriteLock decoderLock;
   private SkiaPooledImageRegionDecoder.DecoderPool decoderPool = new SkiaPooledImageRegionDecoder.DecoderPool();
   private long fileLength;
   private final Point imageDimensions;
   private final AtomicBoolean lazyInited;
   private Uri uri;

   public SkiaPooledImageRegionDecoder() {
      this(null);
   }

   public SkiaPooledImageRegionDecoder(Config var1) {
      this.decoderLock = new ReentrantReadWriteLock(true);
      this.fileLength = Long.MAX_VALUE;
      this.imageDimensions = new Point(0, 0);
      this.lazyInited = new AtomicBoolean(false);
      Config var2 = SubsamplingScaleImageView.getPreferredBitmapConfig();
      if (var1 != null) {
         this.bitmapConfig = var1;
      } else if (var2 != null) {
         this.bitmapConfig = var2;
      } else {
         this.bitmapConfig = Config.RGB_565;
      }
   }

   private void debug(String var1) {
      if (debug) {
         Log.d(TAG, var1);
      }
   }

   private int getNumCoresOldPhones() {
      try {
         File var2 = new File("/sys/devices/system/cpu/");
         SkiaPooledImageRegionDecoder$1CpuFilter var3 = new SkiaPooledImageRegionDecoder$1CpuFilter(this);
         return var2.listFiles(var3).length;
      } catch (Exception var4) {
         return 1;
      }
   }

   private int getNumberOfCores() {
      return VERSION.SDK_INT >= 17 ? Runtime.getRuntime().availableProcessors() : this.getNumCoresOldPhones();
   }

   private void initialiseDecoder() throws Exception {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 0
      // 001: getfield com/davemorrissey/labs/subscaleview/decoder/SkiaPooledImageRegionDecoder.uri Landroid/net/Uri;
      // 004: invokevirtual android/net/Uri.toString ()Ljava/lang/String;
      // 007: astore 8
      // 009: aload 8
      // 00b: ldc "android.resource://"
      // 00d: invokevirtual java/lang/String.startsWith (Ljava/lang/String;)Z
      // 010: istore 6
      // 012: ldc2_w 9223372036854775807
      // 015: lstore 2
      // 016: iload 6
      // 018: ifeq 0df
      // 01b: aload 0
      // 01c: getfield com/davemorrissey/labs/subscaleview/decoder/SkiaPooledImageRegionDecoder.uri Landroid/net/Uri;
      // 01f: invokevirtual android/net/Uri.getAuthority ()Ljava/lang/String;
      // 022: astore 8
      // 024: aload 0
      // 025: getfield com/davemorrissey/labs/subscaleview/decoder/SkiaPooledImageRegionDecoder.context Landroid/content/Context;
      // 028: invokevirtual android/content/Context.getPackageName ()Ljava/lang/String;
      // 02b: aload 8
      // 02d: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 030: ifeq 03f
      // 033: aload 0
      // 034: getfield com/davemorrissey/labs/subscaleview/decoder/SkiaPooledImageRegionDecoder.context Landroid/content/Context;
      // 037: invokevirtual android/content/Context.getResources ()Landroid/content/res/Resources;
      // 03a: astore 7
      // 03c: goto 04d
      // 03f: aload 0
      // 040: getfield com/davemorrissey/labs/subscaleview/decoder/SkiaPooledImageRegionDecoder.context Landroid/content/Context;
      // 043: invokevirtual android/content/Context.getPackageManager ()Landroid/content/pm/PackageManager;
      // 046: aload 8
      // 048: invokevirtual android/content/pm/PackageManager.getResourcesForApplication (Ljava/lang/String;)Landroid/content/res/Resources;
      // 04b: astore 7
      // 04d: aload 0
      // 04e: getfield com/davemorrissey/labs/subscaleview/decoder/SkiaPooledImageRegionDecoder.uri Landroid/net/Uri;
      // 051: invokevirtual android/net/Uri.getPathSegments ()Ljava/util/List;
      // 054: astore 9
      // 056: aload 9
      // 058: invokeinterface java/util/List.size ()I 1
      // 05d: istore 1
      // 05e: iload 1
      // 05f: bipush 2
      // 060: if_icmpne 08e
      // 063: aload 9
      // 065: bipush 0
      // 066: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 06b: checkcast java/lang/String
      // 06e: ldc "drawable"
      // 070: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 073: ifeq 08e
      // 076: aload 7
      // 078: aload 9
      // 07a: bipush 1
      // 07b: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 080: checkcast java/lang/String
      // 083: ldc "drawable"
      // 085: aload 8
      // 087: invokevirtual android/content/res/Resources.getIdentifier (Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I
      // 08a: istore 1
      // 08b: goto 0b8
      // 08e: iload 1
      // 08f: bipush 1
      // 090: if_icmpne 0b6
      // 093: aload 9
      // 095: bipush 0
      // 096: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 09b: checkcast java/lang/CharSequence
      // 09e: invokestatic android/text/TextUtils.isDigitsOnly (Ljava/lang/CharSequence;)Z
      // 0a1: ifeq 0b6
      // 0a4: aload 9
      // 0a6: bipush 0
      // 0a7: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 0ac: checkcast java/lang/String
      // 0af: invokestatic java/lang/Integer.parseInt (Ljava/lang/String;)I
      // 0b2: istore 1
      // 0b3: goto 0b8
      // 0b6: bipush 0
      // 0b7: istore 1
      // 0b8: aload 0
      // 0b9: getfield com/davemorrissey/labs/subscaleview/decoder/SkiaPooledImageRegionDecoder.context Landroid/content/Context;
      // 0bc: invokevirtual android/content/Context.getResources ()Landroid/content/res/Resources;
      // 0bf: iload 1
      // 0c0: invokevirtual android/content/res/Resources.openRawResourceFd (I)Landroid/content/res/AssetFileDescriptor;
      // 0c3: invokevirtual android/content/res/AssetFileDescriptor.getLength ()J
      // 0c6: lstore 4
      // 0c8: lload 4
      // 0ca: lstore 2
      // 0cb: aload 0
      // 0cc: getfield com/davemorrissey/labs/subscaleview/decoder/SkiaPooledImageRegionDecoder.context Landroid/content/Context;
      // 0cf: invokevirtual android/content/Context.getResources ()Landroid/content/res/Resources;
      // 0d2: iload 1
      // 0d3: invokevirtual android/content/res/Resources.openRawResource (I)Ljava/io/InputStream;
      // 0d6: bipush 0
      // 0d7: invokestatic android/graphics/BitmapRegionDecoder.newInstance (Ljava/io/InputStream;Z)Landroid/graphics/BitmapRegionDecoder;
      // 0da: astore 7
      // 0dc: goto 1c0
      // 0df: aload 8
      // 0e1: ldc "file:///android_asset/"
      // 0e3: invokevirtual java/lang/String.startsWith (Ljava/lang/String;)Z
      // 0e6: ifeq 11c
      // 0e9: aload 8
      // 0eb: bipush 22
      // 0ed: invokevirtual java/lang/String.substring (I)Ljava/lang/String;
      // 0f0: astore 8
      // 0f2: aload 0
      // 0f3: getfield com/davemorrissey/labs/subscaleview/decoder/SkiaPooledImageRegionDecoder.context Landroid/content/Context;
      // 0f6: invokevirtual android/content/Context.getAssets ()Landroid/content/res/AssetManager;
      // 0f9: aload 8
      // 0fb: invokevirtual android/content/res/AssetManager.openFd (Ljava/lang/String;)Landroid/content/res/AssetFileDescriptor;
      // 0fe: invokevirtual android/content/res/AssetFileDescriptor.getLength ()J
      // 101: lstore 4
      // 103: lload 4
      // 105: lstore 2
      // 106: aload 0
      // 107: getfield com/davemorrissey/labs/subscaleview/decoder/SkiaPooledImageRegionDecoder.context Landroid/content/Context;
      // 10a: invokevirtual android/content/Context.getAssets ()Landroid/content/res/AssetManager;
      // 10d: aload 8
      // 10f: bipush 1
      // 110: invokevirtual android/content/res/AssetManager.open (Ljava/lang/String;I)Ljava/io/InputStream;
      // 113: bipush 0
      // 114: invokestatic android/graphics/BitmapRegionDecoder.newInstance (Ljava/io/InputStream;Z)Landroid/graphics/BitmapRegionDecoder;
      // 117: astore 7
      // 119: goto 1c0
      // 11c: aload 8
      // 11e: ldc "file://"
      // 120: invokevirtual java/lang/String.startsWith (Ljava/lang/String;)Z
      // 123: ifeq 157
      // 126: aload 8
      // 128: bipush 7
      // 12a: invokevirtual java/lang/String.substring (I)Ljava/lang/String;
      // 12d: bipush 0
      // 12e: invokestatic android/graphics/BitmapRegionDecoder.newInstance (Ljava/lang/String;Z)Landroid/graphics/BitmapRegionDecoder;
      // 131: astore 7
      // 133: new java/io/File
      // 136: astore 9
      // 138: aload 9
      // 13a: aload 8
      // 13c: invokespecial java/io/File.<init> (Ljava/lang/String;)V
      // 13f: lload 2
      // 140: lstore 4
      // 142: aload 9
      // 144: invokevirtual java/io/File.exists ()Z
      // 147: ifeq 151
      // 14a: aload 9
      // 14c: invokevirtual java/io/File.length ()J
      // 14f: lstore 4
      // 151: lload 4
      // 153: lstore 2
      // 154: goto 1c0
      // 157: aconst_null
      // 158: astore 8
      // 15a: aload 8
      // 15c: astore 7
      // 15e: aload 0
      // 15f: getfield com/davemorrissey/labs/subscaleview/decoder/SkiaPooledImageRegionDecoder.context Landroid/content/Context;
      // 162: invokevirtual android/content/Context.getContentResolver ()Landroid/content/ContentResolver;
      // 165: astore 10
      // 167: aload 8
      // 169: astore 7
      // 16b: aload 10
      // 16d: aload 0
      // 16e: getfield com/davemorrissey/labs/subscaleview/decoder/SkiaPooledImageRegionDecoder.uri Landroid/net/Uri;
      // 171: invokevirtual android/content/ContentResolver.openInputStream (Landroid/net/Uri;)Ljava/io/InputStream;
      // 174: astore 9
      // 176: aload 9
      // 178: astore 7
      // 17a: aload 9
      // 17c: bipush 0
      // 17d: invokestatic android/graphics/BitmapRegionDecoder.newInstance (Ljava/io/InputStream;Z)Landroid/graphics/BitmapRegionDecoder;
      // 180: astore 8
      // 182: aload 9
      // 184: astore 7
      // 186: aload 10
      // 188: aload 0
      // 189: getfield com/davemorrissey/labs/subscaleview/decoder/SkiaPooledImageRegionDecoder.uri Landroid/net/Uri;
      // 18c: ldc_w "r"
      // 18f: invokevirtual android/content/ContentResolver.openAssetFileDescriptor (Landroid/net/Uri;Ljava/lang/String;)Landroid/content/res/AssetFileDescriptor;
      // 192: astore 10
      // 194: lload 2
      // 195: lstore 4
      // 197: aload 10
      // 199: ifnull 1af
      // 19c: aload 9
      // 19e: astore 7
      // 1a0: aload 10
      // 1a2: invokevirtual android/content/res/AssetFileDescriptor.getLength ()J
      // 1a5: lstore 4
      // 1a7: goto 1af
      // 1aa: astore 7
      // 1ac: lload 2
      // 1ad: lstore 4
      // 1af: aload 9
      // 1b1: ifnull 1b9
      // 1b4: aload 9
      // 1b6: invokevirtual java/io/InputStream.close ()V
      // 1b9: aload 8
      // 1bb: astore 7
      // 1bd: lload 4
      // 1bf: lstore 2
      // 1c0: aload 0
      // 1c1: lload 2
      // 1c2: putfield com/davemorrissey/labs/subscaleview/decoder/SkiaPooledImageRegionDecoder.fileLength J
      // 1c5: aload 0
      // 1c6: getfield com/davemorrissey/labs/subscaleview/decoder/SkiaPooledImageRegionDecoder.imageDimensions Landroid/graphics/Point;
      // 1c9: aload 7
      // 1cb: invokevirtual android/graphics/BitmapRegionDecoder.getWidth ()I
      // 1ce: aload 7
      // 1d0: invokevirtual android/graphics/BitmapRegionDecoder.getHeight ()I
      // 1d3: invokevirtual android/graphics/Point.set (II)V
      // 1d6: aload 0
      // 1d7: getfield com/davemorrissey/labs/subscaleview/decoder/SkiaPooledImageRegionDecoder.decoderLock Ljava/util/concurrent/locks/ReadWriteLock;
      // 1da: invokeinterface java/util/concurrent/locks/ReadWriteLock.writeLock ()Ljava/util/concurrent/locks/Lock; 1
      // 1df: invokeinterface java/util/concurrent/locks/Lock.lock ()V 1
      // 1e4: aload 0
      // 1e5: getfield com/davemorrissey/labs/subscaleview/decoder/SkiaPooledImageRegionDecoder.decoderPool Lcom/davemorrissey/labs/subscaleview/decoder/SkiaPooledImageRegionDecoder$DecoderPool;
      // 1e8: astore 8
      // 1ea: aload 8
      // 1ec: ifnull 1f6
      // 1ef: aload 8
      // 1f1: aload 7
      // 1f3: invokestatic com/davemorrissey/labs/subscaleview/decoder/SkiaPooledImageRegionDecoder$DecoderPool.access$600 (Lcom/davemorrissey/labs/subscaleview/decoder/SkiaPooledImageRegionDecoder$DecoderPool;Landroid/graphics/BitmapRegionDecoder;)V
      // 1f6: aload 0
      // 1f7: getfield com/davemorrissey/labs/subscaleview/decoder/SkiaPooledImageRegionDecoder.decoderLock Ljava/util/concurrent/locks/ReadWriteLock;
      // 1fa: invokeinterface java/util/concurrent/locks/ReadWriteLock.writeLock ()Ljava/util/concurrent/locks/Lock; 1
      // 1ff: invokeinterface java/util/concurrent/locks/Lock.unlock ()V 1
      // 204: return
      // 205: astore 7
      // 207: aload 0
      // 208: getfield com/davemorrissey/labs/subscaleview/decoder/SkiaPooledImageRegionDecoder.decoderLock Ljava/util/concurrent/locks/ReadWriteLock;
      // 20b: invokeinterface java/util/concurrent/locks/ReadWriteLock.writeLock ()Ljava/util/concurrent/locks/Lock; 1
      // 210: invokeinterface java/util/concurrent/locks/Lock.unlock ()V 1
      // 215: aload 7
      // 217: athrow
      // 218: astore 8
      // 21a: aload 7
      // 21c: ifnull 224
      // 21f: aload 7
      // 221: invokevirtual java/io/InputStream.close ()V
      // 224: aload 8
      // 226: athrow
      // 227: astore 7
      // 229: goto 0b6
      // 22c: astore 7
      // 22e: goto 0cb
      // 231: astore 7
      // 233: goto 106
      // 236: astore 8
      // 238: lload 2
      // 239: lstore 4
      // 23b: goto 151
      // 23e: astore 7
      // 240: goto 1b9
      // 243: astore 7
      // 245: goto 224
   }

   private boolean isLowMemory() {
      ActivityManager var2 = (ActivityManager)this.context.getSystemService("activity");
      if (var2 != null) {
         MemoryInfo var1 = new MemoryInfo();
         var2.getMemoryInfo(var1);
         return var1.lowMemory;
      } else {
         return true;
      }
   }

   private void lazyInit() {
      if (this.lazyInited.compareAndSet(false, true) && this.fileLength < Long.MAX_VALUE) {
         this.debug("Starting lazy init of additional decoders");
         (new Thread(this) {
            final SkiaPooledImageRegionDecoder this$0;

            {
               this.this$0 = var1;
            }

            @Override
            public void run() {
               while (this.this$0.decoderPool != null) {
                  SkiaPooledImageRegionDecoder var5 = this.this$0;
                  if (var5.allowAdditionalDecoder(var5.decoderPool.size(), this.this$0.fileLength)) {
                     try {
                        if (this.this$0.decoderPool != null) {
                           long var3 = System.currentTimeMillis();
                           this.this$0.debug("Starting decoder");
                           this.this$0.initialiseDecoder();
                           long var1 = System.currentTimeMillis();
                           var5 = this.this$0;
                           StringBuilder var6 = new StringBuilder();
                           var6.append("Started decoder, took ");
                           var6.append(var1 - var3);
                           var6.append("ms");
                           var5.debug(var6.toString());
                        }
                     } catch (Exception var8) {
                        SkiaPooledImageRegionDecoder var7 = this.this$0;
                        StringBuilder var9 = new StringBuilder();
                        var9.append("Failed to start decoder: ");
                        var9.append(var8.getMessage());
                        var7.debug(var9.toString());
                     }
                     continue;
                  }
                  break;
               }
            }
         }).start();
      }
   }

   public static void setDebug(boolean var0) {
      debug = var0;
   }

   protected boolean allowAdditionalDecoder(int var1, long var2) {
      if (var1 >= 4) {
         this.debug("No additional decoders allowed, reached hard limit (4)");
         return false;
      } else {
         var2 = (long)var1 * var2;
         if (var2 > 20971520L) {
            this.debug("No additional encoders allowed, reached hard memory limit (20Mb)");
            return false;
         } else if (var1 >= this.getNumberOfCores()) {
            StringBuilder var6 = new StringBuilder();
            var6.append("No additional encoders allowed, limited by CPU cores (");
            var6.append(this.getNumberOfCores());
            var6.append(")");
            this.debug(var6.toString());
            return false;
         } else if (this.isLowMemory()) {
            this.debug("No additional encoders allowed, memory is low");
            return false;
         } else {
            StringBuilder var4 = new StringBuilder();
            var4.append("Additional decoder allowed, current count is ");
            var4.append(var1);
            var4.append(", estimated native memory ");
            var4.append(var2 / 1048576L);
            var4.append("Mb");
            this.debug(var4.toString());
            return true;
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public Bitmap decodeRegion(Rect var1, int var2) {
      StringBuilder var3 = new StringBuilder();
      var3.append("Decode region ");
      var3.append(var1);
      var3.append(" on thread ");
      var3.append(Thread.currentThread().getName());
      this.debug(var3.toString());
      if (var1.width() < this.imageDimensions.x || var1.height() < this.imageDimensions.y) {
         this.lazyInit();
      }

      this.decoderLock.readLock().lock();

      Throwable var10000;
      label550: {
         try {
            var100 = this.decoderPool;
         } catch (Throwable var94) {
            var10000 = var94;
            boolean var10001 = false;
            break label550;
         }

         label553: {
            label527:
            if (var100 != null) {
               try {
                  var101 = var100.acquire();
               } catch (Throwable var92) {
                  var10000 = var92;
                  boolean var103 = false;
                  break label550;
               }

               label534: {
                  if (var101 != null) {
                     try {
                        if (!var101.isRecycled()) {
                           Options var4 = new Options();
                           var4.inSampleSize = var2;
                           var4.inPreferredConfig = this.bitmapConfig;
                           var96 = var101.decodeRegion(var1, var4);
                           break label534;
                        }
                     } catch (Throwable var93) {
                        var10000 = var93;
                        boolean var104 = false;
                        break label553;
                     }
                  }

                  if (var101 != null) {
                     try {
                        this.decoderPool.release(var101);
                     } catch (Throwable var91) {
                        var10000 = var91;
                        boolean var105 = false;
                        break label550;
                     }
                  }
                  break label527;
               }

               if (var96 != null) {
                  if (var101 != null) {
                     try {
                        this.decoderPool.release(var101);
                     } catch (Throwable var88) {
                        var10000 = var88;
                        boolean var110 = false;
                        break label550;
                     }
                  }

                  this.decoderLock.readLock().unlock();
                  return var96;
               }

               try {
                  RuntimeException var98 = new RuntimeException("Skia image decoder returned null bitmap - image format may not be supported");
                  throw var98;
               } catch (Throwable var89) {
                  var10000 = var89;
                  boolean var107 = false;
                  break label553;
               }
            }

            try {
               IllegalStateException var95 = new IllegalStateException("Cannot decode region after decoder has been recycled");
               throw var95;
            } catch (Throwable var90) {
               var10000 = var90;
               boolean var106 = false;
               break label550;
            }
         }

         Throwable var97 = var10000;
         if (var101 != null) {
            try {
               this.decoderPool.release(var101);
            } catch (Throwable var87) {
               var10000 = var87;
               boolean var108 = false;
               break label550;
            }
         }

         label506:
         try {
            throw var97;
         } catch (Throwable var86) {
            var10000 = var86;
            boolean var109 = false;
            break label506;
         }
      }

      Throwable var99 = var10000;
      this.decoderLock.readLock().unlock();
      throw var99;
   }

   @Override
   public Point init(Context var1, Uri var2) throws Exception {
      this.context = var1;
      this.uri = var2;
      this.initialiseDecoder();
      return this.imageDimensions;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public boolean isReady() {
      synchronized (this){} // $VF: monitorenter 

      boolean var9;
      label70: {
         label69: {
            Throwable var10000;
            label74: {
               SkiaPooledImageRegionDecoder.DecoderPool var2;
               try {
                  var2 = this.decoderPool;
               } catch (Throwable var8) {
                  var10000 = var8;
                  boolean var10001 = false;
                  break label74;
               }

               if (var2 == null) {
                  break label69;
               }

               try {
                  var9 = var2.isEmpty();
               } catch (Throwable var7) {
                  var10000 = var7;
                  boolean var11 = false;
                  break label74;
               }

               if (!var9) {
                  var9 = true;
                  break label70;
               }
               break label69;
            }

            Throwable var10 = var10000;
            // $VF: monitorexit
            throw var10;
         }

         var9 = false;
      }

      // $VF: monitorexit
      return var9;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void recycle() {
      synchronized (this){} // $VF: monitorenter 

      label195: {
         Throwable var10000;
         label199: {
            try {
               this.decoderLock.writeLock().lock();
            } catch (Throwable var31) {
               var10000 = var31;
               boolean var10001 = false;
               break label199;
            }

            label200: {
               label201: {
                  SkiaPooledImageRegionDecoder.DecoderPool var1;
                  try {
                     var1 = this.decoderPool;
                  } catch (Throwable var30) {
                     var10000 = var30;
                     boolean var35 = false;
                     break label201;
                  }

                  if (var1 == null) {
                     break label200;
                  }

                  label185:
                  try {
                     var1.recycle();
                     this.decoderPool = null;
                     this.context = null;
                     this.uri = null;
                     break label200;
                  } catch (Throwable var29) {
                     var10000 = var29;
                     boolean var36 = false;
                     break label185;
                  }
               }

               Throwable var32 = var10000;

               try {
                  this.decoderLock.writeLock().unlock();
                  throw var32;
               } catch (Throwable var27) {
                  var10000 = var27;
                  boolean var37 = false;
                  break label199;
               }
            }

            label180:
            try {
               this.decoderLock.writeLock().unlock();
               break label195;
            } catch (Throwable var28) {
               var10000 = var28;
               boolean var38 = false;
               break label180;
            }
         }

         Throwable var33 = var10000;
         // $VF: monitorexit
         throw var33;
      }

      // $VF: monitorexit
   }

   private static class DecoderPool {
      private final Semaphore available = new Semaphore(0, true);
      private final Map<BitmapRegionDecoder, Boolean> decoders = new ConcurrentHashMap<>();

      private DecoderPool() {
      }

      private BitmapRegionDecoder acquire() {
         this.available.acquireUninterruptibly();
         return this.getNextAvailable();
      }

      // $VF: Could not create synchronized statement, marking monitor enters and exits
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      private void add(BitmapRegionDecoder var1) {
         synchronized (this){} // $VF: monitorenter 

         try {
            this.decoders.put(var1, false);
            this.available.release();
         } finally {
            // $VF: monitorexit
         }
      }

      // $VF: Could not create synchronized statement, marking monitor enters and exits
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      private BitmapRegionDecoder getNextAvailable() {
         synchronized (this){} // $VF: monitorenter 

         BitmapRegionDecoder var5;
         try {
            Iterator var1 = this.decoders.entrySet().iterator();

            Entry var2;
            do {
               if (!var1.hasNext()) {
                  return null;
               }

               var2 = (Entry)var1.next();
            } while (var2.getValue());

            var2.setValue(true);
            var5 = (BitmapRegionDecoder)var2.getKey();
         } finally {
            // $VF: monitorexit
         }

         return var5;
      }

      // $VF: Could not create synchronized statement, marking monitor enters and exits
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      private boolean isEmpty() {
         synchronized (this){} // $VF: monitorenter 

         boolean var1;
         try {
            var1 = this.decoders.isEmpty();
         } finally {
            // $VF: monitorexit
         }

         return var1;
      }

      // $VF: Could not create synchronized statement, marking monitor enters and exits
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      private boolean markAsUnused(BitmapRegionDecoder var1) {
         synchronized (this){} // $VF: monitorenter 

         try {
            Iterator var2 = this.decoders.entrySet().iterator();

            Entry var3;
            do {
               if (!var2.hasNext()) {
                  return false;
               }

               var3 = (Entry)var2.next();
            } while (var1 != var3.getKey());

            if ((Boolean)var3.getValue()) {
               var3.setValue(false);
               return true;
            }
         } finally {
            // $VF: monitorexit
         }

         return false;
      }

      // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
      // $VF: Could not create synchronized statement, marking monitor enters and exits
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      private void recycle() {
         synchronized (this){} // $VF: monitorenter 

         while (true) {
            boolean var3 = false /* VF: Semaphore variable */;

            try {
               var3 = true;
               if (this.decoders.isEmpty()) {
                  var3 = false;
                  break;
               }

               BitmapRegionDecoder var1 = this.acquire();
               var1.recycle();
               this.decoders.remove(var1);
               var3 = false;
            } finally {
               if (var3) {
                  // $VF: monitorexit
               }
            }
         }

         // $VF: monitorexit
      }

      private void release(BitmapRegionDecoder var1) {
         if (this.markAsUnused(var1)) {
            this.available.release();
         }
      }

      // $VF: Could not create synchronized statement, marking monitor enters and exits
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      private int size() {
         synchronized (this){} // $VF: monitorenter 

         int var1;
         try {
            var1 = this.decoders.size();
         } finally {
            // $VF: monitorexit
         }

         return var1;
      }
   }
}
