package com.efs.sdk.base.newsharedpreferences;

import android.content.SharedPreferences;
import android.content.SharedPreferences.Editor;
import android.content.SharedPreferences.OnSharedPreferenceChangeListener;
import android.os.FileObserver;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.os.SystemClock;
import android.util.Log;
import android.util.Pair;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.channels.FileChannel.MapMode;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.Vector;
import java.util.Map.Entry;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public final class SharedPreferencesNewImpl implements SharedPreferences {
   private static final String BACKUP_FILE_SUFFIX = ".bak";
   private static final int CONTENT_LENGTH_LOST = 1;
   private static final int CONTENT_OVER_SIZE = 7;
   private static final int DATA_TYPE_ERROR = 8;
   private static final int DATA_TYPE_INVALID = 9;
   private static final long DELAY_TIME_TO_SAVE = 1000L;
   private static final byte FINISH_MARK = 18;
   private static final int FINISH_MARK_LENGTH = 1;
   private static final int ID_LENGTH = 4;
   private static final int INIT_EXCEPTION = 10;
   private static final int LOAD_BAK_FILE = 12;
   private static final int MAPPED_BUFFER_ERROR = 4;
   private static final int MAX_HANDLERTHREAD = 3;
   private static final long MAX_LOCK_FILE_TIME = 10000L;
   private static final int MAX_NUM = Integer.MAX_VALUE;
   private static final int MAX_TRY_TIME = 6;
   private static final int MIN_INCREASE_LENGTH = 1024;
   private static final int MODIFY_ID_LOST = 2;
   private static final int OTHER_EXCEPTION = 11;
   private static final String TAG = "SharedPreferencesNew";
   private static final long TRY_RELOAD_INTERVAL = 60L;
   private static final int TRY_SAVE_TIME_DELAY = 2000;
   private static final int TYPE_CAST_EXCEPTION = 13;
   private static final int VALUE_LOST = 3;
   private static final Object mFileMonitorSyncObj = new Object();
   private static HandlerThread[] mHandlerThreadPool = new HandlerThread[3];
   private static final int mSaveMessageID = 21310;
   private static ExecutorService sCachedThreadPool;
   private String mBackupFilePath;
   private int mCurTryTime;
   private Vector<Editor> mEditorList;
   private SharedPreferencesNewImpl.OnSharedPreferenceErrorListener mErrorListener;
   private File mFile;
   private FileChannel mFileChannel;
   private SharedPreferencesNewImpl.FileMonitor mFileMonitor;
   private Handler mHandler;
   private boolean mIsSaving;
   private final ArrayList<OnSharedPreferenceChangeListener> mListeners;
   private boolean mLoaded;
   private final LinkedHashMap<String, Object> mMap = new LinkedHashMap<>();
   private MappedByteBuffer mMappedByteBuffer;
   private int mModifyErrorCnt;
   private int mModifyID;
   private SharedPreferencesNewImpl.RunnableEx mSaveRunnable;
   private final Object mSyncObj;
   private final Object mSyncSaveObj;
   private final Runnable mTryReloadRunnable;
   private long mTryReloadStartTime;

   static {
      for (int var0 = 0; var0 < 3; var0++) {
         mHandlerThreadPool[var0] = new HandlerThread("newsp".concat(String.valueOf(var0)));
         mHandlerThreadPool[var0].start();
      }

      sCachedThreadPool = Executors.newCachedThreadPool();
   }

   public SharedPreferencesNewImpl(File var1) {
      this(var1, 0, null, false);
   }

   public SharedPreferencesNewImpl(File var1, int var2, SharedPreferencesNewImpl.OnSharedPreferenceErrorListener var3) {
      this(var1, var2, var3, false);
   }

   public SharedPreferencesNewImpl(File var1, int var2, SharedPreferencesNewImpl.OnSharedPreferenceErrorListener var3, boolean var4) {
      this.mListeners = new ArrayList<>();
      this.mLoaded = true;
      this.mSyncObj = new Object();
      this.mSyncSaveObj = new Object();
      this.mEditorList = new Vector<>();
      this.mIsSaving = false;
      this.mTryReloadRunnable = new Runnable(this) {
         final SharedPreferencesNewImpl this$0;

         {
            this.this$0 = var1;
         }

         @Override
         public void run() {
            int var1 = this.this$0.getModifyID();
            if (var1 > 0 && var1 != this.this$0.mModifyID) {
               this.this$0.saveInner(false);
            }
         }
      };
      this.mSaveRunnable = new SharedPreferencesNewImpl.RunnableEx(this) {
         final SharedPreferencesNewImpl this$0;

         {
            this.this$0 = var1;
         }

         @Override
         public void run() {
            this.this$0.saveInner((Boolean)this.getArg());
         }
      };
      this.mErrorListener = var3;
      this.mHandler = new Handler(this.getHandlerThread().getLooper());
      this.mFile = var1;
      StringBuilder var5 = new StringBuilder();
      var5.append(var1.getAbsolutePath());
      var5.append(".bak");
      this.mBackupFilePath = var5.toString();
      if (this.initBuffer()) {
         this.startLoadFromDisk(var4);
      }

      this.mHandler.post(new Runnable(this) {
         final SharedPreferencesNewImpl this$0;

         {
            this.this$0 = var1;
         }

         @Override
         public void run() {
            try {
               File var1 = new File(this.this$0.mBackupFilePath);
               if (!var1.exists()) {
                  var1.createNewFile();
               }
            } catch (Exception var2) {
               var2.printStackTrace();
            }
         }
      });
   }

   public SharedPreferencesNewImpl(File var1, SharedPreferencesNewImpl.OnSharedPreferenceErrorListener var2) {
      this(var1, 0, var2, false);
   }

   public SharedPreferencesNewImpl(File var1, boolean var2) {
      this(var1, 0, null, var2);
   }

   private MappedByteBuffer allocBuffer(int var1) {
      MappedByteBuffer var3 = this.mMappedByteBuffer;
      int var2;
      if (var3 != null) {
         var2 = var3.position();
      } else {
         var2 = 0;
      }

      try {
         this.mMappedByteBuffer = this.mFileChannel.map(MapMode.READ_WRITE, 0L, (long)var1);
      } catch (Exception var4) {
         var4.printStackTrace();
      }

      var3 = this.mMappedByteBuffer;
      if (var3 != null) {
         ((Buffer)var3).position(var2);
      }

      return this.mMappedByteBuffer;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void awaitLoadedLocked() {
      label185:
      if (!this.mLoaded) {
         synchronized (this){} // $VF: monitorenter 

         Throwable var10000;
         while (true) {
            boolean var1;
            try {
               var1 = this.mLoaded;
            } catch (Throwable var32) {
               var10000 = var32;
               boolean var10001 = false;
               break;
            }

            if (!var1) {
               try {
                  this.wait();
               } catch (Throwable var30) {
                  Throwable var2 = var30;

                  try {
                     var2.printStackTrace();
                     continue;
                  } catch (Throwable var29) {
                     var10000 = var29;
                     boolean var34 = false;
                     break;
                  }
               }
            } else {
               try {
                  // $VF: monitorexit
                  break label185;
               } catch (Throwable var31) {
                  var10000 = var31;
                  boolean var35 = false;
                  break;
               }
            }
         }

         while (true) {
            Throwable var33 = var10000;

            try {
               // $VF: monitorexit
               throw var33;
            } catch (Throwable var28) {
               var10000 = var28;
               boolean var36 = false;
               continue;
            }
         }
      }

      this.tryReload();
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void backup() {
      FileOutputStream var2 = null;
      FileChannel var1 = null;

      FileOutputStream var36;
      label213: {
         label214: {
            label207: {
               Throwable var10000;
               label206: {
                  File var4;
                  try {
                     var4 = new File(this.mBackupFilePath);
                     if (!var4.exists()) {
                        var4.createNewFile();
                     }
                  } catch (Throwable var34) {
                     var10000 = var34;
                     boolean var10001 = false;
                     break label206;
                  }

                  label203:
                  try {
                     var36 = new FileOutputStream(var4);
                     break label207;
                  } catch (Throwable var33) {
                     var10000 = var33;
                     boolean var39 = false;
                     break label203;
                  }
               }

               var3 = var10000;
               var1 = null;
               break label214;
            }

            Throwable var38;
            label215: {
               try {
                  var35 = var36.getChannel();
               } catch (Throwable var32) {
                  var38 = var32;
                  boolean var40 = false;
                  break label215;
               }

               var1 = var35;

               label194:
               try {
                  this.mFileChannel.transferTo(0L, (long)this.mMappedByteBuffer.capacity(), var35);
                  break label213;
               } catch (Throwable var31) {
                  var38 = var31;
                  boolean var41 = false;
                  break label194;
               }
            }

            Throwable var37 = var38;
            var2 = var36;
            var3 = var37;
         }

         try {
            var3.printStackTrace();
         } finally {
            this.safeClose(var2);
            this.safeClose(var1);
         }

         return;
      }

      this.safeClose(var36);
      this.safeClose(var35);
   }

   private byte getBCCCode(byte[] var1) {
      int var4 = var1.length;
      int var3 = 0;

      byte var2;
      for (var2 = 0; var3 < var4; var3++) {
         var2 ^= var1[var3];
      }

      return var2;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private byte[] getBytes(Object var1) {
      if (var1 != null) {
         Throwable var10000;
         label328: {
            try {
               if (var1 instanceof String) {
                  return ((String)var1).getBytes();
               }
            } catch (Throwable var43) {
               var10000 = var43;
               boolean var10001 = false;
               break label328;
            }

            boolean var3;
            label325: {
               try {
                  if (var1 instanceof Boolean) {
                     var3 = (Boolean)var1;
                     break label325;
                  }
               } catch (Throwable var45) {
                  var10000 = var45;
                  boolean var47 = false;
                  break label328;
               }

               try {
                  if (var1 instanceof Float) {
                     return SharedPreferencesNewImpl.ByteFloatUtils.floatToBytes((Float)var1);
                  }
               } catch (Throwable var42) {
                  var10000 = var42;
                  boolean var48 = false;
                  break label328;
               }

               try {
                  if (var1 instanceof Integer) {
                     return SharedPreferencesNewImpl.ByteIntUtils.intToBytes((Integer)var1);
                  }
               } catch (Throwable var44) {
                  var10000 = var44;
                  boolean var49 = false;
                  break label328;
               }

               try {
                  if (var1 instanceof Long) {
                     return SharedPreferencesNewImpl.ByteLongUtils.longToBytes((Long)var1);
                  }

                  return null;
               } catch (Throwable var41) {
                  var10000 = var41;
                  boolean var50 = false;
                  break label328;
               }
            }

            byte var2 = 1;
            if (!var3) {
               var2 = 0;
            }

            label294:
            try {
               return new byte[]{(byte)var2};
            } catch (Throwable var40) {
               var10000 = var40;
               boolean var51 = false;
               break label294;
            }
         }

         var1 = var10000;
         var1.printStackTrace();
      }

      return null;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private int getContentLength() {
      if (this.mMappedByteBuffer != null && this.mFileChannel != null) {
         Object var6 = this.mSyncObj;
         synchronized (var6){} // $VF: monitorenter 

         Throwable var10000;
         label713: {
            byte var1;
            int var2;
            byte[] var5;
            try {
               ((Buffer)this.mMappedByteBuffer).position(0);
               var5 = new byte[4];
               this.safeBufferGet(this.mMappedByteBuffer, var5);
               var2 = SharedPreferencesNewImpl.ByteIntUtils.bytesToInt(var5);
               ((Buffer)this.mMappedByteBuffer).position(4);
               var1 = this.mMappedByteBuffer.get();
            } catch (Throwable var140) {
               var10000 = var140;
               boolean var10001 = false;
               break label713;
            }

            label702: {
               if (var1 != 18) {
                  try {
                     if (var1 != this.getMaskByte(var5)) {
                        break label702;
                     }
                  } catch (Throwable var139) {
                     var10000 = var139;
                     boolean var145 = false;
                     break label713;
                  }
               }

               if (var2 >= 0) {
                  var1 = var2;
                  if (var2 > Integer.MAX_VALUE) {
                     var1 = Integer.MAX_VALUE;
                  }

                  try {
                     // $VF: monitorexit
                     return var1;
                  } catch (Throwable var138) {
                     var10000 = var138;
                     boolean var146 = false;
                     break label713;
                  }
               }
            }

            SharedPreferencesNewImpl.OnSharedPreferenceErrorListener var7;
            try {
               var7 = this.mErrorListener;
            } catch (Throwable var137) {
               var10000 = var137;
               boolean var147 = false;
               break label713;
            }

            if (var7 != null) {
               try {
                  var142 = this.mFile;
               } catch (Throwable var136) {
                  var10000 = var136;
                  boolean var148 = false;
                  break label713;
               }

               String var143;
               if (var142 != null) {
                  try {
                     var143 = var142.getAbsolutePath();
                  } catch (Throwable var135) {
                     var10000 = var135;
                     boolean var149 = false;
                     break label713;
                  }
               } else {
                  var143 = null;
               }

               File var8;
               try {
                  var8 = this.mFile;
               } catch (Throwable var134) {
                  var10000 = var134;
                  boolean var150 = false;
                  break label713;
               }

               long var3;
               if (var8 != null) {
                  try {
                     var3 = var8.length();
                  } catch (Throwable var133) {
                     var10000 = var133;
                     boolean var151 = false;
                     break label713;
                  }
               } else {
                  var3 = 0L;
               }

               try {
                  var7.onError(var143, 1, var3);
               } catch (Throwable var132) {
                  var10000 = var132;
                  boolean var152 = false;
                  break label713;
               }
            }

            label673:
            try {
               // $VF: monitorexit
               return -1;
            } catch (Throwable var131) {
               var10000 = var131;
               boolean var153 = false;
               break label673;
            }
         }

         while (true) {
            Throwable var144 = var10000;

            try {
               // $VF: monitorexit
               throw var144;
            } catch (Throwable var130) {
               var10000 = var130;
               boolean var154 = false;
               continue;
            }
         }
      } else {
         return -1;
      }
   }

   private Pair<Integer, byte[][]> getDataBytes() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 000: aload 0
      // 001: getfield com/efs/sdk/base/newsharedpreferences/SharedPreferencesNewImpl.mMap Ljava/util/LinkedHashMap;
      // 004: astore 10
      // 006: aload 10
      // 008: monitorenter
      // 009: aload 0
      // 00a: getfield com/efs/sdk/base/newsharedpreferences/SharedPreferencesNewImpl.mMap Ljava/util/LinkedHashMap;
      // 00d: invokevirtual java/util/LinkedHashMap.size ()I
      // 010: bipush 5
      // 011: imul
      // 012: anewarray 428
      // 015: astore 8
      // 017: new java/util/ArrayList
      // 01a: astore 9
      // 01c: aload 9
      // 01e: aload 0
      // 01f: getfield com/efs/sdk/base/newsharedpreferences/SharedPreferencesNewImpl.mMap Ljava/util/LinkedHashMap;
      // 022: invokevirtual java/util/LinkedHashMap.entrySet ()Ljava/util/Set;
      // 025: invokespecial java/util/ArrayList.<init> (Ljava/util/Collection;)V
      // 028: aload 0
      // 029: getfield com/efs/sdk/base/newsharedpreferences/SharedPreferencesNewImpl.mEditorList Ljava/util/Vector;
      // 02c: invokevirtual java/util/Vector.clear ()V
      // 02f: aload 10
      // 031: monitorexit
      // 032: aload 9
      // 034: invokevirtual java/util/ArrayList.size ()I
      // 037: bipush 1
      // 038: isub
      // 039: istore 2
      // 03a: bipush 0
      // 03b: istore 3
      // 03c: bipush 0
      // 03d: istore 1
      // 03e: iload 2
      // 03f: iflt 10f
      // 042: aload 9
      // 044: iload 2
      // 045: invokevirtual java/util/ArrayList.get (I)Ljava/lang/Object;
      // 048: checkcast java/util/Map$Entry
      // 04b: astore 10
      // 04d: aload 10
      // 04f: invokeinterface java/util/Map$Entry.getKey ()Ljava/lang/Object; 1
      // 054: checkcast java/lang/String
      // 057: astore 11
      // 059: aload 10
      // 05b: invokeinterface java/util/Map$Entry.getValue ()Ljava/lang/Object; 1
      // 060: astore 10
      // 062: iload 3
      // 063: istore 5
      // 065: iload 1
      // 066: istore 4
      // 068: aload 11
      // 06a: ifnull 103
      // 06d: iload 3
      // 06e: istore 5
      // 070: iload 1
      // 071: istore 4
      // 073: aload 11
      // 075: invokevirtual java/lang/String.trim ()Ljava/lang/String;
      // 078: invokevirtual java/lang/String.length ()I
      // 07b: ifle 103
      // 07e: iload 3
      // 07f: istore 5
      // 081: iload 1
      // 082: istore 4
      // 084: aload 10
      // 086: ifnull 103
      // 089: aload 11
      // 08b: invokevirtual java/lang/String.getBytes ()[B
      // 08e: astore 12
      // 090: aload 12
      // 092: arraylength
      // 093: invokestatic com/efs/sdk/base/newsharedpreferences/SharedPreferencesNewImpl$ByteIntUtils.intToBytes (I)[B
      // 096: astore 11
      // 098: aload 8
      // 09a: iload 1
      // 09b: aload 11
      // 09d: aastore
      // 09e: aload 8
      // 0a0: iload 1
      // 0a1: bipush 1
      // 0a2: iadd
      // 0a3: aload 12
      // 0a5: aastore
      // 0a6: aload 11
      // 0a8: arraylength
      // 0a9: istore 4
      // 0ab: aload 12
      // 0ad: arraylength
      // 0ae: istore 5
      // 0b0: aload 0
      // 0b1: aload 10
      // 0b3: invokespecial com/efs/sdk/base/newsharedpreferences/SharedPreferencesNewImpl.getBytes (Ljava/lang/Object;)[B
      // 0b6: astore 12
      // 0b8: aload 12
      // 0ba: arraylength
      // 0bb: invokestatic com/efs/sdk/base/newsharedpreferences/SharedPreferencesNewImpl$ByteIntUtils.intToBytes (I)[B
      // 0be: astore 11
      // 0c0: aload 8
      // 0c2: iload 1
      // 0c3: bipush 2
      // 0c4: iadd
      // 0c5: aload 11
      // 0c7: aastore
      // 0c8: aload 8
      // 0ca: iload 1
      // 0cb: bipush 3
      // 0cc: iadd
      // 0cd: aload 12
      // 0cf: aastore
      // 0d0: aload 11
      // 0d2: arraylength
      // 0d3: istore 6
      // 0d5: aload 12
      // 0d7: arraylength
      // 0d8: istore 7
      // 0da: aload 8
      // 0dc: iload 1
      // 0dd: bipush 4
      // 0de: iadd
      // 0df: bipush 1
      // 0e0: newarray 8
      // 0e2: dup
      // 0e3: bipush 0
      // 0e4: aload 0
      // 0e5: aload 10
      // 0e7: invokespecial com/efs/sdk/base/newsharedpreferences/SharedPreferencesNewImpl.getObjectType (Ljava/lang/Object;)I
      // 0ea: i2b
      // 0eb: bastore
      // 0ec: aastore
      // 0ed: iload 3
      // 0ee: iload 4
      // 0f0: iload 5
      // 0f2: iadd
      // 0f3: iadd
      // 0f4: iload 6
      // 0f6: iload 7
      // 0f8: iadd
      // 0f9: iadd
      // 0fa: bipush 1
      // 0fb: iadd
      // 0fc: istore 5
      // 0fe: iload 1
      // 0ff: bipush 5
      // 100: iadd
      // 101: istore 4
      // 103: iinc 2 -1
      // 106: iload 5
      // 108: istore 3
      // 109: iload 4
      // 10b: istore 1
      // 10c: goto 03e
      // 10f: new android/util/Pair
      // 112: dup
      // 113: iload 3
      // 114: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 117: aload 8
      // 119: invokespecial android/util/Pair.<init> (Ljava/lang/Object;Ljava/lang/Object;)V
      // 11c: areturn
      // 11d: astore 8
      // 11f: aload 10
      // 121: monitorexit
      // 122: aload 8
      // 124: athrow
   }

   private HandlerThread getHandlerThread() {
      int var2 = new Random().nextInt();
      int var1 = var2;
      if (var2 < 0) {
         var1 = -var2;
      }

      return mHandlerThreadPool[var1 % 3];
   }

   private byte getMaskByte(byte[] var1) {
      return this.getBCCCode(var1);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private Object getObjectByType(byte[] var1, int var2) {
      if (var1 != null && var1.length > 0) {
         Throwable var10000;
         if (var2 == 5) {
            label191:
            try {
               return new String(var1);
            } catch (Throwable var32) {
               var10000 = var32;
               boolean var10001 = false;
               break label191;
            }
         } else {
            boolean var3 = true;
            if (var2 == 4) {
               if (var1[0] != 1) {
                  var3 = false;
               }

               label193:
               try {
                  return var3;
               } catch (Throwable var33) {
                  var10000 = var33;
                  boolean var37 = false;
                  break label193;
               }
            } else if (var2 == 2) {
               label198:
               try {
                  return SharedPreferencesNewImpl.ByteFloatUtils.bytesToFloat(var1);
               } catch (Throwable var35) {
                  var10000 = var35;
                  boolean var38 = false;
                  break label198;
               }
            } else if (var2 == 1) {
               label196:
               try {
                  return SharedPreferencesNewImpl.ByteIntUtils.bytesToInt(var1);
               } catch (Throwable var34) {
                  var10000 = var34;
                  boolean var39 = false;
                  break label196;
               }
            } else {
               label210: {
                  if (var2 != 3) {
                     return null;
                  }

                  long var4;
                  try {
                     var4 = SharedPreferencesNewImpl.ByteLongUtils.bytesToLong(var1);
                  } catch (Throwable var31) {
                     var10000 = var31;
                     boolean var40 = false;
                     break label210;
                  }

                  return var4;
               }
            }
         }

         Throwable var36 = var10000;
         var36.printStackTrace();
      }

      return null;
   }

   private int getObjectType(Object var1) {
      if (var1 instanceof String) {
         return 5;
      } else if (var1 instanceof Boolean) {
         return 4;
      } else if (var1 instanceof Float) {
         return 2;
      } else if (var1 instanceof Integer) {
         return 1;
      } else {
         return var1 instanceof Long ? 3 : 0;
      }
   }

   private Pair<byte[], Integer> getOneString(byte[] var1, int var2) {
      byte[] var6 = new byte[4];
      System.arraycopy(var1, var2, var6, 0, 4);
      var2 += 4;
      if (var1[var2] != 18 && var1[var2] != this.getMaskByte(var6)) {
         throw new Exception("length string's finish mark missing");
      } else {
         int var4 = var2 + 1;
         int var5 = SharedPreferencesNewImpl.ByteIntUtils.bytesToInt(var6);
         if (var5 >= 0) {
            int var3 = var4 + var5;
            if (var3 < var1.length && var5 <= Integer.MAX_VALUE) {
               var6 = null;
               var2 = var4;
               if (var5 != 0) {
                  var6 = new byte[var5];
                  System.arraycopy(var1, var4, var6, 0, var5);
                  if (var1[var3] != 18 && var1[var3] != this.getMaskByte(var6)) {
                     throw new Exception("Stored bytes' finish mark missing");
                  }

                  var2 = var3;
               }

               return new Pair(var6, var2 + 1);
            }
         }

         throw new Exception("length string is invalid");
      }
   }

   private int increaseModifyID() {
      int var1 = (this.mModifyID + 1) % Integer.MAX_VALUE;
      this.mModifyID = var1;
      return var1;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   private boolean initBuffer() {
      MappedByteBuffer var3 = this.mMappedByteBuffer;
      boolean var2 = false;
      boolean var1 = true;
      if (var3 == null) {
         Exception var10000;
         label63: {
            label62: {
               try {
                  if (!this.mFile.exists()) {
                     this.mFile.getParentFile().mkdirs();
                     this.mFile.createNewFile();
                     File var12 = new File(this.mBackupFilePath);
                     var1 = var12.exists();
                     break label62;
                  }
               } catch (Exception var10) {
                  var10000 = var10;
                  boolean var10001 = false;
                  break label63;
               }

               try {
                  if (this.mFile.length() != 0L) {
                     break label62;
                  }

                  var11 = this.mErrorListener;
               } catch (Exception var9) {
                  var10000 = var9;
                  boolean var15 = false;
                  break label63;
               }

               if (var11 != null) {
                  try {
                     var11.onError(this.mFile.getAbsolutePath(), 4, this.mFile.length());
                  } catch (Exception var8) {
                     var10000 = var8;
                     boolean var16 = false;
                     break label63;
                  }
               }

               var1 = false;
            }

            try {
               RandomAccessFile var13 = new RandomAccessFile(this.mFile, "rw");
               this.mFileChannel = var13.getChannel();
               this.allocBuffer(10);
            } catch (Exception var7) {
               var10000 = var7;
               boolean var17 = false;
               break label63;
            }

            if (var1) {
               return var1;
            }

            try {
               this.initFileHeader();
               return var1;
            } catch (Exception var6) {
               var10000 = var6;
               boolean var18 = false;
            }
         }

         Exception var5 = var10000;
         var5.printStackTrace();
         SharedPreferencesNewImpl.OnSharedPreferenceErrorListener var14 = this.mErrorListener;
         var1 = var2;
         if (var14 != null) {
            StringBuilder var4 = new StringBuilder();
            var4.append(this.mFile.getAbsolutePath());
            var4.append(" ");
            var4.append(var5.getCause());
            var14.onError(var4.toString(), 10, -1L);
            var1 = var2;
         }
      } else {
         var1 = true;
      }

      return var1;
   }

   private void initFileHeader() {
      if (this.mMappedByteBuffer != null) {
         byte[] var1 = new byte[10];
         byte[] var2 = SharedPreferencesNewImpl.ByteIntUtils.intToBytes(0);
         System.arraycopy(var2, 0, var1, 0, 4);
         var1[4] = this.getMaskByte(var2);
         var2 = SharedPreferencesNewImpl.ByteIntUtils.intToBytes(0);
         System.arraycopy(var2, 0, var1, 5, 4);
         var1[9] = this.getMaskByte(var2);
         ((Buffer)this.mMappedByteBuffer).position(0);
         this.mMappedByteBuffer.put(var1);
      }
   }

   private void load(boolean param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aconst_null
      // 001: astore 12
      // 003: aconst_null
      // 004: astore 11
      // 006: aconst_null
      // 007: astore 10
      // 009: iload 1
      // 00a: ifeq 013
      // 00d: aconst_null
      // 00e: astore 9
      // 010: goto 01a
      // 013: aload 0
      // 014: bipush 1
      // 015: invokespecial com/efs/sdk/base/newsharedpreferences/SharedPreferencesNewImpl.lockFile (Z)Ljava/nio/channels/FileLock;
      // 018: astore 9
      // 01a: aload 9
      // 01c: ifnonnull 030
      // 01f: iload 1
      // 020: ifeq 026
      // 023: goto 030
      // 026: iload 1
      // 027: ifne 02f
      // 02a: aload 0
      // 02b: invokespecial com/efs/sdk/base/newsharedpreferences/SharedPreferencesNewImpl.loadFromBakFile ()Z
      // 02e: pop
      // 02f: return
      // 030: bipush 0
      // 031: istore 3
      // 032: bipush 0
      // 033: istore 5
      // 035: bipush 0
      // 036: istore 4
      // 038: bipush 0
      // 039: istore 1
      // 03a: aload 11
      // 03c: astore 8
      // 03e: aload 0
      // 03f: invokespecial com/efs/sdk/base/newsharedpreferences/SharedPreferencesNewImpl.reallocBuffer ()V
      // 042: aload 11
      // 044: astore 8
      // 046: aload 0
      // 047: getfield com/efs/sdk/base/newsharedpreferences/SharedPreferencesNewImpl.mMappedByteBuffer Ljava/nio/MappedByteBuffer;
      // 04a: astore 13
      // 04c: aload 13
      // 04e: ifnull 158
      // 051: aload 11
      // 053: astore 8
      // 055: aload 13
      // 057: invokevirtual java/nio/MappedByteBuffer.capacity ()I
      // 05a: ifne 060
      // 05d: goto 158
      // 060: aload 11
      // 062: astore 8
      // 064: aload 0
      // 065: invokespecial com/efs/sdk/base/newsharedpreferences/SharedPreferencesNewImpl.getContentLength ()I
      // 068: istore 2
      // 069: iload 2
      // 06a: i2l
      // 06b: lstore 6
      // 06d: lload 6
      // 06f: ldc2_w 10
      // 072: lcmp
      // 073: ifgt 0ae
      // 076: aload 0
      // 077: aconst_null
      // 078: bipush 1
      // 079: invokespecial com/efs/sdk/base/newsharedpreferences/SharedPreferencesNewImpl.parseBytesIntoMap ([BZ)Z
      // 07c: istore 3
      // 07d: iload 3
      // 07e: istore 1
      // 07f: goto 089
      // 082: astore 8
      // 084: aload 8
      // 086: invokevirtual java/lang/Exception.printStackTrace ()V
      // 089: iload 1
      // 08a: ifeq 094
      // 08d: aload 0
      // 08e: getfield com/efs/sdk/base/newsharedpreferences/SharedPreferencesNewImpl.mModifyID I
      // 091: ifge 099
      // 094: aload 0
      // 095: invokespecial com/efs/sdk/base/newsharedpreferences/SharedPreferencesNewImpl.loadFromBakFile ()Z
      // 098: pop
      // 099: aload 9
      // 09b: ifnull 0ad
      // 09e: aload 9
      // 0a0: invokevirtual java/nio/channels/FileLock.release ()V
      // 0a3: goto 0ad
      // 0a6: astore 8
      // 0a8: aload 8
      // 0aa: invokevirtual java/lang/Exception.printStackTrace ()V
      // 0ad: return
      // 0ae: aload 11
      // 0b0: astore 8
      // 0b2: aload 0
      // 0b3: invokevirtual com/efs/sdk/base/newsharedpreferences/SharedPreferencesNewImpl.getModifyID ()I
      // 0b6: istore 2
      // 0b7: aload 11
      // 0b9: astore 8
      // 0bb: aload 0
      // 0bc: iload 2
      // 0bd: putfield com/efs/sdk/base/newsharedpreferences/SharedPreferencesNewImpl.mModifyID I
      // 0c0: aload 12
      // 0c2: astore 8
      // 0c4: iload 2
      // 0c5: ifle 11a
      // 0c8: aload 11
      // 0ca: astore 8
      // 0cc: aload 0
      // 0cd: getfield com/efs/sdk/base/newsharedpreferences/SharedPreferencesNewImpl.mSyncObj Ljava/lang/Object;
      // 0d0: astore 12
      // 0d2: aload 11
      // 0d4: astore 8
      // 0d6: aload 12
      // 0d8: monitorenter
      // 0d9: aload 10
      // 0db: astore 8
      // 0dd: aload 0
      // 0de: getfield com/efs/sdk/base/newsharedpreferences/SharedPreferencesNewImpl.mMappedByteBuffer Ljava/nio/MappedByteBuffer;
      // 0e1: bipush 10
      // 0e3: invokevirtual java/nio/MappedByteBuffer.position (I)Ljava/nio/Buffer;
      // 0e6: pop
      // 0e7: aload 10
      // 0e9: astore 8
      // 0eb: lload 6
      // 0ed: l2i
      // 0ee: bipush 10
      // 0f0: isub
      // 0f1: newarray 8
      // 0f3: astore 10
      // 0f5: aload 10
      // 0f7: astore 8
      // 0f9: aload 0
      // 0fa: aload 0
      // 0fb: getfield com/efs/sdk/base/newsharedpreferences/SharedPreferencesNewImpl.mMappedByteBuffer Ljava/nio/MappedByteBuffer;
      // 0fe: aload 10
      // 100: invokespecial com/efs/sdk/base/newsharedpreferences/SharedPreferencesNewImpl.safeBufferGet (Ljava/nio/MappedByteBuffer;[B)Z
      // 103: pop
      // 104: aload 10
      // 106: astore 8
      // 108: aload 12
      // 10a: monitorexit
      // 10b: aload 10
      // 10d: astore 8
      // 10f: goto 11a
      // 112: astore 10
      // 114: aload 12
      // 116: monitorexit
      // 117: aload 10
      // 119: athrow
      // 11a: aload 0
      // 11b: aload 8
      // 11d: bipush 1
      // 11e: invokespecial com/efs/sdk/base/newsharedpreferences/SharedPreferencesNewImpl.parseBytesIntoMap ([BZ)Z
      // 121: istore 1
      // 122: goto 12e
      // 125: astore 10
      // 127: aload 10
      // 129: invokevirtual java/lang/Exception.printStackTrace ()V
      // 12c: iload 3
      // 12d: istore 1
      // 12e: iload 1
      // 12f: ifeq 13e
      // 132: aload 8
      // 134: ifnonnull 143
      // 137: aload 0
      // 138: getfield com/efs/sdk/base/newsharedpreferences/SharedPreferencesNewImpl.mModifyID I
      // 13b: ifge 143
      // 13e: aload 0
      // 13f: invokespecial com/efs/sdk/base/newsharedpreferences/SharedPreferencesNewImpl.loadFromBakFile ()Z
      // 142: pop
      // 143: aload 9
      // 145: ifnull 157
      // 148: aload 9
      // 14a: invokevirtual java/nio/channels/FileLock.release ()V
      // 14d: goto 157
      // 150: astore 8
      // 152: aload 8
      // 154: invokevirtual java/lang/Exception.printStackTrace ()V
      // 157: return
      // 158: aload 0
      // 159: aconst_null
      // 15a: bipush 1
      // 15b: invokespecial com/efs/sdk/base/newsharedpreferences/SharedPreferencesNewImpl.parseBytesIntoMap ([BZ)Z
      // 15e: istore 1
      // 15f: goto 16c
      // 162: astore 8
      // 164: aload 8
      // 166: invokevirtual java/lang/Exception.printStackTrace ()V
      // 169: iload 5
      // 16b: istore 1
      // 16c: iload 1
      // 16d: ifeq 177
      // 170: aload 0
      // 171: getfield com/efs/sdk/base/newsharedpreferences/SharedPreferencesNewImpl.mModifyID I
      // 174: ifge 17c
      // 177: aload 0
      // 178: invokespecial com/efs/sdk/base/newsharedpreferences/SharedPreferencesNewImpl.loadFromBakFile ()Z
      // 17b: pop
      // 17c: aload 9
      // 17e: ifnull 190
      // 181: aload 9
      // 183: invokevirtual java/nio/channels/FileLock.release ()V
      // 186: goto 190
      // 189: astore 8
      // 18b: aload 8
      // 18d: invokevirtual java/lang/Exception.printStackTrace ()V
      // 190: return
      // 191: astore 10
      // 193: aload 0
      // 194: aload 8
      // 196: bipush 1
      // 197: invokespecial com/efs/sdk/base/newsharedpreferences/SharedPreferencesNewImpl.parseBytesIntoMap ([BZ)Z
      // 19a: istore 1
      // 19b: goto 1a8
      // 19e: astore 11
      // 1a0: aload 11
      // 1a2: invokevirtual java/lang/Exception.printStackTrace ()V
      // 1a5: iload 4
      // 1a7: istore 1
      // 1a8: iload 1
      // 1a9: ifeq 1b8
      // 1ac: aload 8
      // 1ae: ifnonnull 1bd
      // 1b1: aload 0
      // 1b2: getfield com/efs/sdk/base/newsharedpreferences/SharedPreferencesNewImpl.mModifyID I
      // 1b5: ifge 1bd
      // 1b8: aload 0
      // 1b9: invokespecial com/efs/sdk/base/newsharedpreferences/SharedPreferencesNewImpl.loadFromBakFile ()Z
      // 1bc: pop
      // 1bd: aload 9
      // 1bf: ifnull 1d1
      // 1c2: aload 9
      // 1c4: invokevirtual java/nio/channels/FileLock.release ()V
      // 1c7: goto 1d1
      // 1ca: astore 8
      // 1cc: aload 8
      // 1ce: invokevirtual java/lang/Exception.printStackTrace ()V
      // 1d1: aload 10
      // 1d3: athrow
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private boolean loadFromBakFile() {
      StringBuilder var13 = null;
      Throwable var11 = null;
      byte var3 = 0;
      byte var2 = 0;
      boolean var6 = true;
      boolean var7 = true;
      boolean var5 = true;
      boolean var156 = false /* VF: Semaphore variable */;

      long var177;
      String var178;
      label985: {
         RandomAccessFile var12;
         int var171;
         label986: {
            label987: {
               try {
                  var156 = true;
                  var12 = new RandomAccessFile(this.mBackupFilePath, "r");
                  var156 = false;
               } finally {
                  if (var156) {
                     var178 = null;
                     var12 = var13;
                     break label987;
                  }
               }

               var178 = var11;

               Throwable var10000;
               label992: {
                  try {
                     var13 = new byte[4];
                  } catch (Throwable var168) {
                     var10000 = var168;
                     boolean var10001 = false;
                     break label992;
                  }

                  var178 = var11;

                  try {
                     var12.read((byte[])var13, 0, 4);
                  } catch (Throwable var167) {
                     var10000 = var167;
                     boolean var192 = false;
                     break label992;
                  }

                  var178 = var11;

                  int var4;
                  try {
                     var4 = SharedPreferencesNewImpl.ByteIntUtils.bytesToInt((byte[])var13);
                  } catch (Throwable var166) {
                     var10000 = var166;
                     boolean var193 = false;
                     break label992;
                  }

                  if (var4 <= 10) {
                     this.safeClose(var12);

                     try {
                        this.parseBytesIntoMap(null, false);
                     } catch (Exception var158) {
                        var158.printStackTrace();
                     }

                     return false;
                  }

                  var171 = var4;
                  if (var4 > Integer.MAX_VALUE) {
                     var171 = Integer.MAX_VALUE;
                  }

                  var177 = (long)var171;
                  var178 = var11;

                  label990: {
                     try {
                        if (var177 <= var12.length()) {
                           break label990;
                        }
                     } catch (Throwable var169) {
                        var10000 = var169;
                        boolean var194 = false;
                        break label992;
                     }

                     var178 = var11;

                     try {
                        var171 = (int)var12.length();
                     } catch (Throwable var165) {
                        var10000 = var165;
                        boolean var195 = false;
                        break label992;
                     }
                  }

                  var171 -= 10;
                  var178 = var11;

                  try {
                     var180 = new byte[var171];
                  } catch (Throwable var164) {
                     var10000 = var164;
                     boolean var196 = false;
                     break label992;
                  }

                  var178 = var180;

                  try {
                     var12.seek(10L);
                  } catch (Throwable var163) {
                     var10000 = var163;
                     boolean var197 = false;
                     break label992;
                  }

                  var178 = var180;

                  label949:
                  try {
                     var12.read(var180);
                     break label986;
                  } catch (Throwable var162) {
                     var10000 = var162;
                     boolean var198 = false;
                     break label949;
                  }
               }

               var11 = var10000;
            }

            boolean var29 = false /* VF: Semaphore variable */;

            try {
               var29 = true;
               var11.printStackTrace();
               var29 = false;
            } finally {
               if (var29) {
                  this.safeClose(var12);

                  try {
                     var5 = this.parseBytesIntoMap((byte[])var178, false);
                  } catch (Exception var157) {
                     var157.printStackTrace();
                     var5 = var7;
                  }

                  SharedPreferencesNewImpl.OnSharedPreferenceErrorListener var184 = this.mErrorListener;
                  if (var184 != null) {
                     StringBuilder var14 = new StringBuilder();
                     var14.append(this.mBackupFilePath);
                     var14.append("#");
                     var14.append(var11.getCause());
                     var14.append("#");
                     var14.append(var5);
                     String var181 = var14.toString();
                     if (var178 == null) {
                        var171 = var3;
                     } else {
                        var171 = ((Object[])var178).length;
                     }

                     var184.onError(var181, 12, (long)var171);
                  }
               }
            }

            this.safeClose(var12);

            try {
               var5 = this.parseBytesIntoMap((byte[])var178, false);
            } catch (Exception var159) {
               var159.printStackTrace();
               var5 = var6;
            }

            SharedPreferencesNewImpl.OnSharedPreferenceErrorListener var185 = this.mErrorListener;
            if (var185 == null) {
               return var5;
            }

            var13 = new StringBuilder();
            var13.append(this.mBackupFilePath);
            var13.append("#");
            var13.append(var11.getCause());
            var13.append("#");
            var13.append(var5);
            String var182 = var13.toString();
            if (var178 == null) {
               var171 = var2;
            } else {
               var171 = ((Object[])var178).length;
            }

            var177 = (long)var171;
            var178 = var182;
            var183 = var185;
            break label985;
         }

         this.safeClose(var12);

         label938: {
            try {
               var6 = this.parseBytesIntoMap(var180, false);
            } catch (Exception var161) {
               var161.printStackTrace();
               break label938;
            }

            var5 = var6;
         }

         var183 = this.mErrorListener;
         if (var183 == null) {
            return var5;
         }

         StringBuilder var179 = new StringBuilder();
         var179.append(this.mBackupFilePath);
         var179.append("#");
         var179.append("");
         var179.append("#");
         var179.append(var5);
         var178 = var179.toString();
         var177 = (long)var171;
      }

      var183.onError(var178, 12, var177);
      return var5;
   }

   private void loadFromDiskLocked() {
      if (!this.mLoaded) {
         this.load(false);
         this.mLoaded = true;
         this.notifyAll();
      }
   }

   private FileLock lockFile(boolean var1) {
      FileChannel var6 = this.mFileChannel;
      FileLock var4 = null;
      FileLock var5 = null;
      if (var6 == null) {
         return null;
      } else {
         if (var1) {
            long var2 = SystemClock.uptimeMillis();

            do {
               var4 = var5;
               if (var5 != null) {
                  break;
               }

               try {
                  var4 = this.mFileChannel.tryLock();
               } catch (Exception var8) {
                  var8.printStackTrace();
                  var4 = var5;
               }

               if (var4 == null) {
                  try {
                     Thread.sleep(100L);
                  } catch (Exception var7) {
                     var7.printStackTrace();
                  }
               }

               var5 = var4;
            } while (SystemClock.uptimeMillis() - var2 <= 10000L);
         } else {
            try {
               var5 = var6.tryLock();
            } catch (Exception var9) {
               var9.printStackTrace();
               return var4;
            }

            var4 = var5;
         }

         return var4;
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private boolean merge(Editor var1, Map var2, boolean var3) {
      if (var1 == null) {
         return false;
      } else {
         SharedPreferencesNewImpl.EditorImpl var5 = (SharedPreferencesNewImpl.EditorImpl)var1;
         boolean var4 = var5.doClear();
         if (var4) {
            var2.clear();
            this.mEditorList.clear();
         }

         HashMap var81 = var5.getAll();
         if (var81.size() == 0) {
            return var4;
         } else {
            synchronized (var1){} // $VF: monitorenter 

            Throwable var10000;
            label465: {
               try {
                  var82 = var81.entrySet().iterator();
               } catch (Throwable var77) {
                  var10000 = var77;
                  boolean var10001 = false;
                  break label465;
               }

               while (true) {
                  String var6;
                  Entry var83;
                  try {
                     if (!var82.hasNext()) {
                        break;
                     }

                     var83 = (Entry)var82.next();
                     var6 = (String)var83.getKey();
                     var83 = (Entry)var83.getValue();
                  } catch (Throwable var79) {
                     var10000 = var79;
                     boolean var84 = false;
                     break label465;
                  }

                  if (var83 == null) {
                     try {
                        var2.remove(var6);
                     } catch (Throwable var76) {
                        var10000 = var76;
                        boolean var85 = false;
                        break label465;
                     }
                  } else {
                     try {
                        if (var2.containsKey(var6)) {
                           var2.remove(var6);
                        }
                     } catch (Throwable var78) {
                        var10000 = var78;
                        boolean var86 = false;
                        break label465;
                     }

                     try {
                        var2.put(var6, var83);
                     } catch (Throwable var75) {
                        var10000 = var75;
                        boolean var87 = false;
                        break label465;
                     }
                  }

                  if (!var3) {
                     try {
                        this.notifyDataChanged(var6);
                     } catch (Throwable var74) {
                        var10000 = var74;
                        boolean var88 = false;
                        break label465;
                     }
                  }
               }

               label433:
               try {
                  // $VF: monitorexit
                  return true;
               } catch (Throwable var73) {
                  var10000 = var73;
                  boolean var89 = false;
                  break label433;
               }
            }

            while (true) {
               Throwable var80 = var10000;

               try {
                  // $VF: monitorexit
                  throw var80;
               } catch (Throwable var72) {
                  var10000 = var72;
                  boolean var90 = false;
                  continue;
               }
            }
         }
      }
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void mergeWhenReload() {
      LinkedHashMap var1 = this.mMap;
      synchronized (var1){} // $VF: monitorenter 

      Throwable var10000;
      label201: {
         label196: {
            Iterator var2;
            try {
               if (this.mEditorList.size() <= 0) {
                  break label196;
               }

               var2 = this.mEditorList.iterator();
            } catch (Throwable var32) {
               var10000 = var32;
               boolean var10001 = false;
               break label201;
            }

            while (true) {
               try {
                  if (!var2.hasNext()) {
                     break;
                  }

                  this.merge((Editor)var2.next(), this.mMap, true);
               } catch (Throwable var31) {
                  var10000 = var31;
                  boolean var34 = false;
                  break label201;
               }
            }
         }

         try {
            // $VF: monitorexit
         } catch (Throwable var30) {
            var10000 = var30;
            boolean var35 = false;
            break label201;
         }

         label182:
         try {
            return;
         } catch (Throwable var29) {
            var10000 = var29;
            boolean var36 = false;
            break label182;
         }
      }

      while (true) {
         Throwable var33 = var10000;

         try {
            // $VF: monitorexit
            throw var33;
         } catch (Throwable var28) {
            var10000 = var28;
            boolean var37 = false;
            continue;
         }
      }
   }

   private void notifyDataChanged(String var1) {
      if (this.mListeners.size() > 0) {
         for (int var2 = 0; var2 < this.mListeners.size(); var2++) {
            OnSharedPreferenceChangeListener var3 = this.mListeners.get(var2);
            if (var3 != null) {
               var3.onSharedPreferenceChanged(this, var1);
            }
         }
      }
   }

   private byte[] obtainTotalBytes() {
      Pair var5 = this.getDataBytes();
      int var1 = ((byte[][])var5.second).length;
      int var2 = (Integer)var5.first + 10 + var1 * 1;
      var1 = var2;
      if (var2 > Integer.MAX_VALUE) {
         var1 = Integer.MAX_VALUE;
      }

      byte[] var7 = new byte[var1];
      byte[] var6 = SharedPreferencesNewImpl.ByteIntUtils.intToBytes(var1);
      System.arraycopy(var6, 0, var7, 0, var6.length);
      var1 = var6.length + 0;
      var7[var1] = this.getMaskByte(var6);
      var1++;
      var6 = SharedPreferencesNewImpl.ByteIntUtils.intToBytes(this.increaseModifyID());
      System.arraycopy(var6, 0, var7, var1, var6.length);
      var1 += var6.length;
      var7[var1] = this.getMaskByte(var6);
      var2 = var1 + 1;
      byte[][] var17 = (byte[][])var5.second;
      int var4 = var17.length;
      var1 = 0;

      while (var1 < var4) {
         var6 = var17[var1];
         int var3 = var2;
         if (var6 != null) {
            if (var6.length + var2 + 1 > Integer.MAX_VALUE) {
               StringBuilder var8 = new StringBuilder("Write too much data in ");
               File var18 = this.mFile;
               var6 = null;
               String var19;
               if (var18 != null) {
                  var19 = var18.getAbsolutePath();
               } else {
                  var19 = null;
               }

               var8.append(var19);
               Log.e("SharedPreferencesNew", var8.toString());
               SharedPreferencesNewImpl.OnSharedPreferenceErrorListener var24 = this.mErrorListener;
               if (var24 != null) {
                  File var9 = this.mFile;
                  String var20 = var6;
                  if (var9 != null) {
                     var20 = var9.getAbsolutePath();
                  }

                  var24.onError(var20, 7, -1L);
               }
               break;
            }

            System.arraycopy(var6, 0, var7, var2, var6.length);
            var2 += var6.length;
            var7[var2] = this.getMaskByte(var6);
            var3 = var2 + 1;
         }

         var1++;
         var2 = var3;
      }

      return var7;
   }

   private boolean parseBytesIntoMap(byte[] param1, boolean param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 0
      // 001: getfield com/efs/sdk/base/newsharedpreferences/SharedPreferencesNewImpl.mMap Ljava/util/LinkedHashMap;
      // 004: astore 11
      // 006: aload 11
      // 008: monitorenter
      // 009: aconst_null
      // 00a: astore 10
      // 00c: iload 2
      // 00d: ifeq 025
      // 010: new java/util/LinkedHashMap
      // 013: astore 8
      // 015: aload 8
      // 017: aload 0
      // 018: getfield com/efs/sdk/base/newsharedpreferences/SharedPreferencesNewImpl.mMap Ljava/util/LinkedHashMap;
      // 01b: invokespecial java/util/LinkedHashMap.<init> (Ljava/util/Map;)V
      // 01e: goto 028
      // 021: astore 1
      // 022: goto 204
      // 025: aconst_null
      // 026: astore 8
      // 028: iload 2
      // 029: ifeq 03a
      // 02c: aload 0
      // 02d: getfield com/efs/sdk/base/newsharedpreferences/SharedPreferencesNewImpl.mModifyID I
      // 030: ifle 03a
      // 033: aload 0
      // 034: getfield com/efs/sdk/base/newsharedpreferences/SharedPreferencesNewImpl.mMap Ljava/util/LinkedHashMap;
      // 037: invokevirtual java/util/LinkedHashMap.clear ()V
      // 03a: aload 1
      // 03b: ifnull 1ff
      // 03e: aload 1
      // 03f: arraylength
      // 040: ifne 046
      // 043: goto 1ff
      // 046: bipush 0
      // 047: istore 7
      // 049: bipush 0
      // 04a: istore 4
      // 04c: bipush 1
      // 04d: istore 6
      // 04f: aload 1
      // 050: arraylength
      // 051: istore 5
      // 053: iload 4
      // 055: iload 5
      // 057: if_icmpge 1e7
      // 05a: aload 0
      // 05b: aload 1
      // 05c: iload 4
      // 05e: invokespecial com/efs/sdk/base/newsharedpreferences/SharedPreferencesNewImpl.getOneString ([BI)Landroid/util/Pair;
      // 061: astore 9
      // 063: aload 0
      // 064: aload 1
      // 065: aload 9
      // 067: getfield android/util/Pair.second Ljava/lang/Object;
      // 06a: checkcast java/lang/Integer
      // 06d: invokevirtual java/lang/Integer.intValue ()I
      // 070: invokespecial com/efs/sdk/base/newsharedpreferences/SharedPreferencesNewImpl.getOneString ([BI)Landroid/util/Pair;
      // 073: astore 12
      // 075: aload 12
      // 077: getfield android/util/Pair.second Ljava/lang/Object;
      // 07a: checkcast java/lang/Integer
      // 07d: invokevirtual java/lang/Integer.intValue ()I
      // 080: istore 4
      // 082: aload 1
      // 083: iload 4
      // 085: baload
      // 086: istore 3
      // 087: iinc 4 1
      // 08a: aload 1
      // 08b: iload 4
      // 08d: baload
      // 08e: istore 5
      // 090: iinc 4 1
      // 093: iload 5
      // 095: bipush 18
      // 097: if_icmpeq 0e6
      // 09a: iload 5
      // 09c: aload 0
      // 09d: bipush 1
      // 09e: newarray 8
      // 0a0: dup
      // 0a1: bipush 0
      // 0a2: iload 3
      // 0a3: bastore
      // 0a4: invokespecial com/efs/sdk/base/newsharedpreferences/SharedPreferencesNewImpl.getMaskByte ([B)B
      // 0a7: if_icmpeq 0e6
      // 0aa: aload 0
      // 0ab: getfield com/efs/sdk/base/newsharedpreferences/SharedPreferencesNewImpl.mErrorListener Lcom/efs/sdk/base/newsharedpreferences/SharedPreferencesNewImpl$OnSharedPreferenceErrorListener;
      // 0ae: astore 12
      // 0b0: iload 7
      // 0b2: istore 6
      // 0b4: aload 12
      // 0b6: ifnull 1e7
      // 0b9: aload 0
      // 0ba: getfield com/efs/sdk/base/newsharedpreferences/SharedPreferencesNewImpl.mFile Ljava/io/File;
      // 0bd: astore 9
      // 0bf: aload 9
      // 0c1: ifnull 0ce
      // 0c4: aload 9
      // 0c6: invokevirtual java/io/File.getAbsolutePath ()Ljava/lang/String;
      // 0c9: astore 9
      // 0cb: goto 0d1
      // 0ce: aconst_null
      // 0cf: astore 9
      // 0d1: aload 12
      // 0d3: aload 9
      // 0d5: bipush 8
      // 0d7: aload 1
      // 0d8: arraylength
      // 0d9: i2l
      // 0da: invokeinterface com/efs/sdk/base/newsharedpreferences/SharedPreferencesNewImpl$OnSharedPreferenceErrorListener.onError (Ljava/lang/String;IJ)V 5
      // 0df: iload 7
      // 0e1: istore 6
      // 0e3: goto 1e7
      // 0e6: aload 0
      // 0e7: iload 3
      // 0e8: invokevirtual com/efs/sdk/base/newsharedpreferences/SharedPreferencesNewImpl.checkTypeValid (B)Z
      // 0eb: ifne 125
      // 0ee: aload 0
      // 0ef: getfield com/efs/sdk/base/newsharedpreferences/SharedPreferencesNewImpl.mErrorListener Lcom/efs/sdk/base/newsharedpreferences/SharedPreferencesNewImpl$OnSharedPreferenceErrorListener;
      // 0f2: astore 12
      // 0f4: aload 12
      // 0f6: ifnull 11f
      // 0f9: aload 0
      // 0fa: getfield com/efs/sdk/base/newsharedpreferences/SharedPreferencesNewImpl.mFile Ljava/io/File;
      // 0fd: astore 9
      // 0ff: aload 9
      // 101: ifnull 10e
      // 104: aload 9
      // 106: invokevirtual java/io/File.getAbsolutePath ()Ljava/lang/String;
      // 109: astore 9
      // 10b: goto 111
      // 10e: aconst_null
      // 10f: astore 9
      // 111: aload 12
      // 113: aload 9
      // 115: bipush 9
      // 117: aload 1
      // 118: arraylength
      // 119: i2l
      // 11a: invokeinterface com/efs/sdk/base/newsharedpreferences/SharedPreferencesNewImpl$OnSharedPreferenceErrorListener.onError (Ljava/lang/String;IJ)V 5
      // 11f: bipush 0
      // 120: istore 6
      // 122: goto 04f
      // 125: aload 0
      // 126: aload 12
      // 128: getfield android/util/Pair.first Ljava/lang/Object;
      // 12b: checkcast [B
      // 12e: iload 3
      // 12f: invokespecial com/efs/sdk/base/newsharedpreferences/SharedPreferencesNewImpl.getObjectByType ([BI)Ljava/lang/Object;
      // 132: astore 12
      // 134: aload 9
      // 136: getfield android/util/Pair.first Ljava/lang/Object;
      // 139: ifnull 17b
      // 13c: aload 9
      // 13e: getfield android/util/Pair.first Ljava/lang/Object;
      // 141: checkcast [B
      // 144: arraylength
      // 145: ifle 17b
      // 148: aload 12
      // 14a: ifnull 17b
      // 14d: new java/lang/String
      // 150: astore 13
      // 152: aload 13
      // 154: aload 9
      // 156: getfield android/util/Pair.first Ljava/lang/Object;
      // 159: checkcast [B
      // 15c: invokespecial java/lang/String.<init> ([B)V
      // 15f: iload 2
      // 160: ifne 16f
      // 163: aload 0
      // 164: getfield com/efs/sdk/base/newsharedpreferences/SharedPreferencesNewImpl.mMap Ljava/util/LinkedHashMap;
      // 167: aload 13
      // 169: invokevirtual java/util/LinkedHashMap.containsKey (Ljava/lang/Object;)Z
      // 16c: ifne 17b
      // 16f: aload 0
      // 170: getfield com/efs/sdk/base/newsharedpreferences/SharedPreferencesNewImpl.mMap Ljava/util/LinkedHashMap;
      // 173: aload 13
      // 175: aload 12
      // 177: invokevirtual java/util/LinkedHashMap.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
      // 17a: pop
      // 17b: goto 04f
      // 17e: astore 12
      // 180: aload 12
      // 182: invokevirtual java/lang/Exception.printStackTrace ()V
      // 185: aload 0
      // 186: getfield com/efs/sdk/base/newsharedpreferences/SharedPreferencesNewImpl.mErrorListener Lcom/efs/sdk/base/newsharedpreferences/SharedPreferencesNewImpl$OnSharedPreferenceErrorListener;
      // 189: astore 14
      // 18b: iload 7
      // 18d: istore 6
      // 18f: aload 14
      // 191: ifnull 1e7
      // 194: new java/lang/StringBuilder
      // 197: astore 13
      // 199: aload 13
      // 19b: invokespecial java/lang/StringBuilder.<init> ()V
      // 19e: aload 0
      // 19f: getfield com/efs/sdk/base/newsharedpreferences/SharedPreferencesNewImpl.mFile Ljava/io/File;
      // 1a2: astore 15
      // 1a4: aload 10
      // 1a6: astore 9
      // 1a8: aload 15
      // 1aa: ifnull 1b4
      // 1ad: aload 15
      // 1af: invokevirtual java/io/File.getAbsolutePath ()Ljava/lang/String;
      // 1b2: astore 9
      // 1b4: aload 13
      // 1b6: aload 9
      // 1b8: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 1bb: pop
      // 1bc: aload 13
      // 1be: ldc_w "#"
      // 1c1: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 1c4: pop
      // 1c5: aload 13
      // 1c7: aload 12
      // 1c9: invokevirtual java/lang/Exception.getCause ()Ljava/lang/Throwable;
      // 1cc: invokevirtual java/lang/StringBuilder.append (Ljava/lang/Object;)Ljava/lang/StringBuilder;
      // 1cf: pop
      // 1d0: aload 14
      // 1d2: aload 13
      // 1d4: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 1d7: bipush 3
      // 1d8: aload 1
      // 1d9: arraylength
      // 1da: i2l
      // 1db: invokeinterface com/efs/sdk/base/newsharedpreferences/SharedPreferencesNewImpl$OnSharedPreferenceErrorListener.onError (Ljava/lang/String;IJ)V 5
      // 1e0: iload 7
      // 1e2: istore 6
      // 1e4: goto 1e7
      // 1e7: iload 6
      // 1e9: ifne 1f9
      // 1ec: iload 2
      // 1ed: ifeq 1f9
      // 1f0: aload 0
      // 1f1: getfield com/efs/sdk/base/newsharedpreferences/SharedPreferencesNewImpl.mMap Ljava/util/LinkedHashMap;
      // 1f4: aload 8
      // 1f6: invokevirtual java/util/LinkedHashMap.putAll (Ljava/util/Map;)V
      // 1f9: aload 11
      // 1fb: monitorexit
      // 1fc: iload 6
      // 1fe: ireturn
      // 1ff: aload 11
      // 201: monitorexit
      // 202: bipush 1
      // 203: ireturn
      // 204: aload 11
      // 206: monitorexit
      // 207: aload 1
      // 208: athrow
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void reallocBuffer() {
      if (this.mMappedByteBuffer != null) {
         Object var2 = this.mSyncObj;
         synchronized (var2){} // $VF: monitorenter 

         Throwable var10000;
         label164: {
            label156: {
               Exception var3;
               try {
                  try {
                     int var1 = this.getContentLength();
                     if (var1 > this.mMappedByteBuffer.capacity()) {
                        this.allocBuffer(var1 + 1024);
                     }
                     break label156;
                  } catch (Exception var27) {
                     var3 = var27;
                  }
               } catch (Throwable var28) {
                  var10000 = var28;
                  boolean var10001 = false;
                  break label164;
               }

               try {
                  var3.printStackTrace();
               } catch (Throwable var26) {
                  var10000 = var26;
                  boolean var30 = false;
                  break label164;
               }
            }

            label146:
            try {
               // $VF: monitorexit
               return;
            } catch (Throwable var25) {
               var10000 = var25;
               boolean var31 = false;
               break label146;
            }
         }

         while (true) {
            Throwable var29 = var10000;

            try {
               // $VF: monitorexit
               throw var29;
            } catch (Throwable var24) {
               var10000 = var24;
               boolean var32 = false;
               continue;
            }
         }
      }
   }

   private boolean safeBufferGet(MappedByteBuffer var1, byte[] var2) {
      if (var1 != null && var2 != null && var2.length != 0) {
         Arrays.fill(var2, (byte)0);
         int var3 = var1.position();
         int var4 = var1.capacity();
         if (var3 + var2.length > var4) {
            return false;
         } else {
            var1.get(var2);
            return true;
         }
      } else {
         return false;
      }
   }

   private void safeBufferPut(MappedByteBuffer var1, byte[] var2) {
      if (var1 != null && var2 != null && var2.length != 0) {
         int var3 = var1.capacity();
         MappedByteBuffer var4 = var1;
         if (var1.position() + var2.length >= var3) {
            var4 = this.allocBuffer(var1.position() + var2.length + 1024);
         }

         var4.put(var2);
      }
   }

   private void safeClose(Closeable var1) {
      if (var1 != null) {
         try {
            var1.close();
            return;
         } catch (IOException var2) {
            var2.printStackTrace();
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void save(Editor var1, boolean var2, boolean var3, boolean var4) {
      if (var1 != null) {
         LinkedHashMap var8 = this.mMap;
         synchronized (var8){} // $VF: monitorenter 
         boolean var5 = false;

         label252: {
            Throwable var10000;
            label253: {
               label244: {
                  label243: {
                     try {
                        this.mCurTryTime = 0;
                        if (this.merge(var1, this.mMap, false)) {
                           break label243;
                        }
                     } catch (Throwable var38) {
                        var10000 = var38;
                        boolean var10001 = false;
                        break label253;
                     }

                     try {
                        if (this.mEditorList.size() == 0) {
                           // $VF: monitorexit
                           return;
                        }
                        break label244;
                     } catch (Throwable var37) {
                        var10000 = var37;
                        boolean var41 = false;
                        break label253;
                     }
                  }

                  var5 = true;
               }

               if (var5) {
                  try {
                     this.mEditorList.add(var1);
                  } catch (Throwable var36) {
                     var10000 = var36;
                     boolean var42 = false;
                     break label253;
                  }
               }

               label232:
               try {
                  // $VF: monitorexit
                  break label252;
               } catch (Throwable var35) {
                  var10000 = var35;
                  boolean var43 = false;
                  break label232;
               }
            }

            while (true) {
               Throwable var39 = var10000;

               try {
                  // $VF: monitorexit
                  throw var39;
               } catch (Throwable var34) {
                  var10000 = var34;
                  boolean var44 = false;
                  continue;
               }
            }
         }

         if (var3) {
            this.saveInner(var2);
         } else {
            long var6;
            if (var4) {
               var6 = 1000L;
            } else {
               var6 = 0L;
            }

            this.mSaveRunnable.setArg(var2);
            Message var40 = Message.obtain(this.mHandler, this.mSaveRunnable);
            var40.what = 21310;
            this.mHandler.sendMessageDelayed(var40, var6);
         }
      }
   }

   private void saveInner(boolean param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 000: aload 0
      // 001: getfield com/efs/sdk/base/newsharedpreferences/SharedPreferencesNewImpl.mSyncSaveObj Ljava/lang/Object;
      // 004: astore 3
      // 005: aload 3
      // 006: monitorenter
      // 007: aload 0
      // 008: bipush 0
      // 009: invokespecial com/efs/sdk/base/newsharedpreferences/SharedPreferencesNewImpl.lockFile (Z)Ljava/nio/channels/FileLock;
      // 00c: astore 4
      // 00e: aload 4
      // 010: ifnull 0d2
      // 013: aload 0
      // 014: bipush 1
      // 015: putfield com/efs/sdk/base/newsharedpreferences/SharedPreferencesNewImpl.mIsSaving Z
      // 018: aload 0
      // 019: invokespecial com/efs/sdk/base/newsharedpreferences/SharedPreferencesNewImpl.tryReloadWhenSave ()Z
      // 01c: ifeq 028
      // 01f: aload 0
      // 020: invokespecial com/efs/sdk/base/newsharedpreferences/SharedPreferencesNewImpl.mergeWhenReload ()V
      // 023: aload 0
      // 024: aconst_null
      // 025: invokespecial com/efs/sdk/base/newsharedpreferences/SharedPreferencesNewImpl.notifyDataChanged (Ljava/lang/String;)V
      // 028: aload 0
      // 029: getfield com/efs/sdk/base/newsharedpreferences/SharedPreferencesNewImpl.mMap Ljava/util/LinkedHashMap;
      // 02c: astore 5
      // 02e: aload 5
      // 030: monitorenter
      // 031: aload 0
      // 032: getfield com/efs/sdk/base/newsharedpreferences/SharedPreferencesNewImpl.mEditorList Ljava/util/Vector;
      // 035: invokevirtual java/util/Vector.size ()I
      // 038: ifgt 055
      // 03b: aload 5
      // 03d: monitorexit
      // 03e: aload 4
      // 040: invokevirtual java/nio/channels/FileLock.release ()V
      // 043: goto 04d
      // 046: astore 4
      // 048: aload 4
      // 04a: invokevirtual java/io/IOException.printStackTrace ()V
      // 04d: aload 0
      // 04e: bipush 0
      // 04f: putfield com/efs/sdk/base/newsharedpreferences/SharedPreferencesNewImpl.mIsSaving Z
      // 052: aload 3
      // 053: monitorexit
      // 054: return
      // 055: aload 5
      // 057: monitorexit
      // 058: aload 0
      // 059: aload 0
      // 05a: invokespecial com/efs/sdk/base/newsharedpreferences/SharedPreferencesNewImpl.obtainTotalBytes ()[B
      // 05d: iload 1
      // 05e: invokespecial com/efs/sdk/base/newsharedpreferences/SharedPreferencesNewImpl.saveToMappedBuffer ([BZ)V
      // 061: aload 0
      // 062: invokespecial com/efs/sdk/base/newsharedpreferences/SharedPreferencesNewImpl.backup ()V
      // 065: aload 4
      // 067: invokevirtual java/nio/channels/FileLock.release ()V
      // 06a: goto 074
      // 06d: astore 4
      // 06f: aload 4
      // 071: invokevirtual java/io/IOException.printStackTrace ()V
      // 074: aload 0
      // 075: bipush 0
      // 076: putfield com/efs/sdk/base/newsharedpreferences/SharedPreferencesNewImpl.mIsSaving Z
      // 079: goto 101
      // 07c: astore 6
      // 07e: aload 5
      // 080: monitorexit
      // 081: aload 6
      // 083: athrow
      // 084: astore 6
      // 086: aload 6
      // 088: invokevirtual java/lang/Throwable.printStackTrace ()V
      // 08b: aload 0
      // 08c: getfield com/efs/sdk/base/newsharedpreferences/SharedPreferencesNewImpl.mErrorListener Lcom/efs/sdk/base/newsharedpreferences/SharedPreferencesNewImpl$OnSharedPreferenceErrorListener;
      // 08f: astore 5
      // 091: aload 5
      // 093: ifnull 0a7
      // 096: aload 5
      // 098: aload 6
      // 09a: invokevirtual java/lang/Throwable.getMessage ()Ljava/lang/String;
      // 09d: bipush 11
      // 09f: ldc2_w -1
      // 0a2: invokeinterface com/efs/sdk/base/newsharedpreferences/SharedPreferencesNewImpl$OnSharedPreferenceErrorListener.onError (Ljava/lang/String;IJ)V 5
      // 0a7: aload 4
      // 0a9: invokevirtual java/nio/channels/FileLock.release ()V
      // 0ac: goto 074
      // 0af: astore 4
      // 0b1: aload 4
      // 0b3: invokevirtual java/io/IOException.printStackTrace ()V
      // 0b6: goto 074
      // 0b9: astore 5
      // 0bb: aload 4
      // 0bd: invokevirtual java/nio/channels/FileLock.release ()V
      // 0c0: goto 0ca
      // 0c3: astore 4
      // 0c5: aload 4
      // 0c7: invokevirtual java/io/IOException.printStackTrace ()V
      // 0ca: aload 0
      // 0cb: bipush 0
      // 0cc: putfield com/efs/sdk/base/newsharedpreferences/SharedPreferencesNewImpl.mIsSaving Z
      // 0cf: aload 5
      // 0d1: athrow
      // 0d2: aload 0
      // 0d3: getfield com/efs/sdk/base/newsharedpreferences/SharedPreferencesNewImpl.mCurTryTime I
      // 0d6: istore 2
      // 0d7: aload 0
      // 0d8: iload 2
      // 0d9: bipush 1
      // 0da: iadd
      // 0db: putfield com/efs/sdk/base/newsharedpreferences/SharedPreferencesNewImpl.mCurTryTime I
      // 0de: iload 2
      // 0df: bipush 6
      // 0e1: if_icmpge 101
      // 0e4: aload 0
      // 0e5: getfield com/efs/sdk/base/newsharedpreferences/SharedPreferencesNewImpl.mHandler Landroid/os/Handler;
      // 0e8: astore 5
      // 0ea: new com/efs/sdk/base/newsharedpreferences/SharedPreferencesNewImpl$3
      // 0ed: astore 4
      // 0ef: aload 4
      // 0f1: aload 0
      // 0f2: iload 1
      // 0f3: invokespecial com/efs/sdk/base/newsharedpreferences/SharedPreferencesNewImpl$3.<init> (Lcom/efs/sdk/base/newsharedpreferences/SharedPreferencesNewImpl;Z)V
      // 0f6: aload 5
      // 0f8: aload 4
      // 0fa: ldc2_w 2000
      // 0fd: invokevirtual android/os/Handler.postDelayed (Ljava/lang/Runnable;J)Z
      // 100: pop
      // 101: aload 3
      // 102: monitorexit
      // 103: return
      // 104: astore 4
      // 106: aload 3
      // 107: monitorexit
      // 108: aload 4
      // 10a: athrow
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void saveToMappedBuffer(byte[] var1, boolean var2) {
      Object var3 = this.mSyncObj;
      synchronized (var3){} // $VF: monitorenter 

      Throwable var10000;
      label128: {
         try {
            ((Buffer)this.mMappedByteBuffer).position(0);
            this.safeBufferPut(this.mMappedByteBuffer, var1);
         } catch (Throwable var23) {
            var10000 = var23;
            boolean var10001 = false;
            break label128;
         }

         if (var2) {
            try {
               this.mMappedByteBuffer.force();
            } catch (Throwable var22) {
               var10000 = var22;
               boolean var25 = false;
               break label128;
            }
         }

         label117:
         try {
            // $VF: monitorexit
            return;
         } catch (Throwable var21) {
            var10000 = var21;
            boolean var26 = false;
            break label117;
         }
      }

      while (true) {
         Throwable var24 = var10000;

         try {
            // $VF: monitorexit
            throw var24;
         } catch (Throwable var20) {
            var10000 = var20;
            boolean var27 = false;
            continue;
         }
      }
   }

   private void startLoadFromDisk(boolean param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: aload 0
      // 01: monitorenter
      // 02: aload 0
      // 03: bipush 0
      // 04: putfield com/efs/sdk/base/newsharedpreferences/SharedPreferencesNewImpl.mLoaded Z
      // 07: aload 0
      // 08: monitorexit
      // 09: new com/efs/sdk/base/newsharedpreferences/SharedPreferencesNewImpl$5
      // 0c: dup
      // 0d: aload 0
      // 0e: invokespecial com/efs/sdk/base/newsharedpreferences/SharedPreferencesNewImpl$5.<init> (Lcom/efs/sdk/base/newsharedpreferences/SharedPreferencesNewImpl;)V
      // 11: astore 2
      // 12: iload 1
      // 13: ifeq 1d
      // 16: aload 2
      // 17: invokeinterface java/lang/Runnable.run ()V 1
      // 1c: return
      // 1d: getstatic com/efs/sdk/base/newsharedpreferences/SharedPreferencesNewImpl.sCachedThreadPool Ljava/util/concurrent/ExecutorService;
      // 20: aload 2
      // 21: invokeinterface java/util/concurrent/ExecutorService.execute (Ljava/lang/Runnable;)V 2
      // 26: return
      // 27: astore 2
      // 28: aload 0
      // 29: monitorexit
      // 2a: aload 2
      // 2b: athrow
   }

   private void tryReload() {
      if (SystemClock.uptimeMillis() - this.mTryReloadStartTime > 60L) {
         this.mTryReloadStartTime = SystemClock.uptimeMillis();
         this.mHandler.removeCallbacks(this.mTryReloadRunnable);
         this.mHandler.post(this.mTryReloadRunnable);
      }
   }

   private boolean tryReloadWhenSave() {
      int var1 = this.getModifyID();
      if (var1 > 0 && var1 != this.mModifyID) {
         this.load(true);
         return true;
      } else {
         return false;
      }
   }

   final boolean checkTypeValid(byte var1) {
      return var1 == 4 || var1 == 2 || var1 == 1 || var1 == 3 || var1 == 5;
   }

   public final boolean contains(String param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: aload 0
      // 01: invokespecial com/efs/sdk/base/newsharedpreferences/SharedPreferencesNewImpl.awaitLoadedLocked ()V
      // 04: aload 0
      // 05: getfield com/efs/sdk/base/newsharedpreferences/SharedPreferencesNewImpl.mMap Ljava/util/LinkedHashMap;
      // 08: astore 3
      // 09: aload 3
      // 0a: monitorenter
      // 0b: aload 0
      // 0c: getfield com/efs/sdk/base/newsharedpreferences/SharedPreferencesNewImpl.mMap Ljava/util/LinkedHashMap;
      // 0f: aload 1
      // 10: invokevirtual java/util/LinkedHashMap.containsKey (Ljava/lang/Object;)Z
      // 13: istore 2
      // 14: aload 3
      // 15: monitorexit
      // 16: iload 2
      // 17: ireturn
      // 18: astore 1
      // 19: aload 3
      // 1a: monitorexit
      // 1b: aload 1
      // 1c: athrow
   }

   public final Editor edit() {
      this.awaitLoadedLocked();
      return new SharedPreferencesNewImpl.EditorImpl(this);
   }

   public final Map<String, ?> getAll() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: aload 0
      // 01: invokespecial com/efs/sdk/base/newsharedpreferences/SharedPreferencesNewImpl.awaitLoadedLocked ()V
      // 04: aload 0
      // 05: getfield com/efs/sdk/base/newsharedpreferences/SharedPreferencesNewImpl.mMap Ljava/util/LinkedHashMap;
      // 08: astore 1
      // 09: aload 1
      // 0a: monitorenter
      // 0b: new java/util/HashMap
      // 0e: astore 2
      // 0f: aload 2
      // 10: aload 0
      // 11: getfield com/efs/sdk/base/newsharedpreferences/SharedPreferencesNewImpl.mMap Ljava/util/LinkedHashMap;
      // 14: invokespecial java/util/HashMap.<init> (Ljava/util/Map;)V
      // 17: aload 1
      // 18: monitorexit
      // 19: aload 2
      // 1a: areturn
      // 1b: astore 2
      // 1c: aload 1
      // 1d: monitorexit
      // 1e: aload 2
      // 1f: athrow
   }

   public final boolean getBoolean(String param1, boolean param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 0
      // 01: invokespecial com/efs/sdk/base/newsharedpreferences/SharedPreferencesNewImpl.awaitLoadedLocked ()V
      // 04: aload 0
      // 05: getfield com/efs/sdk/base/newsharedpreferences/SharedPreferencesNewImpl.mMap Ljava/util/LinkedHashMap;
      // 08: astore 7
      // 0a: aload 7
      // 0c: monitorenter
      // 0d: aload 0
      // 0e: getfield com/efs/sdk/base/newsharedpreferences/SharedPreferencesNewImpl.mMap Ljava/util/LinkedHashMap;
      // 11: aload 1
      // 12: invokevirtual java/util/LinkedHashMap.get (Ljava/lang/Object;)Ljava/lang/Object;
      // 15: checkcast java/lang/Boolean
      // 18: astore 6
      // 1a: iload 2
      // 1b: istore 3
      // 1c: aload 6
      // 1e: ifnull 27
      // 21: aload 6
      // 23: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 26: istore 3
      // 27: aload 7
      // 29: monitorexit
      // 2a: iload 3
      // 2b: ireturn
      // 2c: astore 1
      // 2d: goto ad
      // 30: astore 9
      // 32: aload 0
      // 33: getfield com/efs/sdk/base/newsharedpreferences/SharedPreferencesNewImpl.mErrorListener Lcom/efs/sdk/base/newsharedpreferences/SharedPreferencesNewImpl$OnSharedPreferenceErrorListener;
      // 36: astore 8
      // 38: aload 8
      // 3a: ifnull a8
      // 3d: new java/lang/StringBuilder
      // 40: astore 10
      // 42: aload 10
      // 44: invokespecial java/lang/StringBuilder.<init> ()V
      // 47: aload 0
      // 48: getfield com/efs/sdk/base/newsharedpreferences/SharedPreferencesNewImpl.mFile Ljava/io/File;
      // 4b: astore 6
      // 4d: aload 6
      // 4f: ifnull 5c
      // 52: aload 6
      // 54: invokevirtual java/io/File.getAbsolutePath ()Ljava/lang/String;
      // 57: astore 6
      // 59: goto 5f
      // 5c: aconst_null
      // 5d: astore 6
      // 5f: aload 10
      // 61: aload 6
      // 63: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 66: pop
      // 67: aload 10
      // 69: ldc_w "#"
      // 6c: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 6f: pop
      // 70: aload 10
      // 72: aload 1
      // 73: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 76: pop
      // 77: aload 10
      // 79: aload 9
      // 7b: invokevirtual java/lang/StringBuilder.append (Ljava/lang/Object;)Ljava/lang/StringBuilder;
      // 7e: pop
      // 7f: aload 10
      // 81: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 84: astore 6
      // 86: aload 0
      // 87: getfield com/efs/sdk/base/newsharedpreferences/SharedPreferencesNewImpl.mFile Ljava/io/File;
      // 8a: astore 1
      // 8b: aload 1
      // 8c: ifnull 98
      // 8f: aload 1
      // 90: invokevirtual java/io/File.length ()J
      // 93: lstore 4
      // 95: goto 9b
      // 98: lconst_0
      // 99: lstore 4
      // 9b: aload 8
      // 9d: aload 6
      // 9f: bipush 13
      // a1: lload 4
      // a3: invokeinterface com/efs/sdk/base/newsharedpreferences/SharedPreferencesNewImpl$OnSharedPreferenceErrorListener.onError (Ljava/lang/String;IJ)V 5
      // a8: aload 7
      // aa: monitorexit
      // ab: iload 2
      // ac: ireturn
      // ad: aload 7
      // af: monitorexit
      // b0: aload 1
      // b1: athrow
   }

   public final float getFloat(String param1, float param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 0
      // 01: invokespecial com/efs/sdk/base/newsharedpreferences/SharedPreferencesNewImpl.awaitLoadedLocked ()V
      // 04: aload 0
      // 05: getfield com/efs/sdk/base/newsharedpreferences/SharedPreferencesNewImpl.mMap Ljava/util/LinkedHashMap;
      // 08: astore 7
      // 0a: aload 7
      // 0c: monitorenter
      // 0d: aload 0
      // 0e: getfield com/efs/sdk/base/newsharedpreferences/SharedPreferencesNewImpl.mMap Ljava/util/LinkedHashMap;
      // 11: aload 1
      // 12: invokevirtual java/util/LinkedHashMap.get (Ljava/lang/Object;)Ljava/lang/Object;
      // 15: checkcast java/lang/Float
      // 18: astore 6
      // 1a: fload 2
      // 1b: fstore 3
      // 1c: aload 6
      // 1e: ifnull 27
      // 21: aload 6
      // 23: invokevirtual java/lang/Float.floatValue ()F
      // 26: fstore 3
      // 27: aload 7
      // 29: monitorexit
      // 2a: fload 3
      // 2b: freturn
      // 2c: astore 1
      // 2d: goto ae
      // 30: astore 9
      // 32: aload 0
      // 33: getfield com/efs/sdk/base/newsharedpreferences/SharedPreferencesNewImpl.mErrorListener Lcom/efs/sdk/base/newsharedpreferences/SharedPreferencesNewImpl$OnSharedPreferenceErrorListener;
      // 36: astore 8
      // 38: aload 8
      // 3a: ifnull a9
      // 3d: new java/lang/StringBuilder
      // 40: astore 10
      // 42: aload 10
      // 44: invokespecial java/lang/StringBuilder.<init> ()V
      // 47: aload 0
      // 48: getfield com/efs/sdk/base/newsharedpreferences/SharedPreferencesNewImpl.mFile Ljava/io/File;
      // 4b: astore 6
      // 4d: aload 6
      // 4f: ifnull 5c
      // 52: aload 6
      // 54: invokevirtual java/io/File.getAbsolutePath ()Ljava/lang/String;
      // 57: astore 6
      // 59: goto 5f
      // 5c: aconst_null
      // 5d: astore 6
      // 5f: aload 10
      // 61: aload 6
      // 63: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 66: pop
      // 67: aload 10
      // 69: ldc_w "#"
      // 6c: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 6f: pop
      // 70: aload 10
      // 72: aload 1
      // 73: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 76: pop
      // 77: aload 10
      // 79: aload 9
      // 7b: invokevirtual java/lang/StringBuilder.append (Ljava/lang/Object;)Ljava/lang/StringBuilder;
      // 7e: pop
      // 7f: aload 10
      // 81: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 84: astore 1
      // 85: aload 0
      // 86: getfield com/efs/sdk/base/newsharedpreferences/SharedPreferencesNewImpl.mFile Ljava/io/File;
      // 89: astore 6
      // 8b: aload 6
      // 8d: ifnull 9a
      // 90: aload 6
      // 92: invokevirtual java/io/File.length ()J
      // 95: lstore 4
      // 97: goto 9d
      // 9a: lconst_0
      // 9b: lstore 4
      // 9d: aload 8
      // 9f: aload 1
      // a0: bipush 13
      // a2: lload 4
      // a4: invokeinterface com/efs/sdk/base/newsharedpreferences/SharedPreferencesNewImpl$OnSharedPreferenceErrorListener.onError (Ljava/lang/String;IJ)V 5
      // a9: aload 7
      // ab: monitorexit
      // ac: fload 2
      // ad: freturn
      // ae: aload 7
      // b0: monitorexit
      // b1: aload 1
      // b2: athrow
   }

   public final int getInt(String param1, int param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 0
      // 01: invokespecial com/efs/sdk/base/newsharedpreferences/SharedPreferencesNewImpl.awaitLoadedLocked ()V
      // 04: aload 0
      // 05: getfield com/efs/sdk/base/newsharedpreferences/SharedPreferencesNewImpl.mMap Ljava/util/LinkedHashMap;
      // 08: astore 7
      // 0a: aload 7
      // 0c: monitorenter
      // 0d: aload 0
      // 0e: getfield com/efs/sdk/base/newsharedpreferences/SharedPreferencesNewImpl.mMap Ljava/util/LinkedHashMap;
      // 11: aload 1
      // 12: invokevirtual java/util/LinkedHashMap.get (Ljava/lang/Object;)Ljava/lang/Object;
      // 15: checkcast java/lang/Integer
      // 18: astore 6
      // 1a: iload 2
      // 1b: istore 3
      // 1c: aload 6
      // 1e: ifnull 27
      // 21: aload 6
      // 23: invokevirtual java/lang/Integer.intValue ()I
      // 26: istore 3
      // 27: aload 7
      // 29: monitorexit
      // 2a: iload 3
      // 2b: ireturn
      // 2c: astore 1
      // 2d: goto ae
      // 30: astore 10
      // 32: aload 0
      // 33: getfield com/efs/sdk/base/newsharedpreferences/SharedPreferencesNewImpl.mErrorListener Lcom/efs/sdk/base/newsharedpreferences/SharedPreferencesNewImpl$OnSharedPreferenceErrorListener;
      // 36: astore 8
      // 38: aload 8
      // 3a: ifnull a9
      // 3d: new java/lang/StringBuilder
      // 40: astore 9
      // 42: aload 9
      // 44: invokespecial java/lang/StringBuilder.<init> ()V
      // 47: aload 0
      // 48: getfield com/efs/sdk/base/newsharedpreferences/SharedPreferencesNewImpl.mFile Ljava/io/File;
      // 4b: astore 6
      // 4d: aload 6
      // 4f: ifnull 5c
      // 52: aload 6
      // 54: invokevirtual java/io/File.getAbsolutePath ()Ljava/lang/String;
      // 57: astore 6
      // 59: goto 5f
      // 5c: aconst_null
      // 5d: astore 6
      // 5f: aload 9
      // 61: aload 6
      // 63: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 66: pop
      // 67: aload 9
      // 69: ldc_w "#"
      // 6c: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 6f: pop
      // 70: aload 9
      // 72: aload 1
      // 73: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 76: pop
      // 77: aload 9
      // 79: aload 10
      // 7b: invokevirtual java/lang/StringBuilder.append (Ljava/lang/Object;)Ljava/lang/StringBuilder;
      // 7e: pop
      // 7f: aload 9
      // 81: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 84: astore 1
      // 85: aload 0
      // 86: getfield com/efs/sdk/base/newsharedpreferences/SharedPreferencesNewImpl.mFile Ljava/io/File;
      // 89: astore 6
      // 8b: aload 6
      // 8d: ifnull 9a
      // 90: aload 6
      // 92: invokevirtual java/io/File.length ()J
      // 95: lstore 4
      // 97: goto 9d
      // 9a: lconst_0
      // 9b: lstore 4
      // 9d: aload 8
      // 9f: aload 1
      // a0: bipush 13
      // a2: lload 4
      // a4: invokeinterface com/efs/sdk/base/newsharedpreferences/SharedPreferencesNewImpl$OnSharedPreferenceErrorListener.onError (Ljava/lang/String;IJ)V 5
      // a9: aload 7
      // ab: monitorexit
      // ac: iload 2
      // ad: ireturn
      // ae: aload 7
      // b0: monitorexit
      // b1: aload 1
      // b2: athrow
   }

   public final long getLong(String param1, long param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 0
      // 01: invokespecial com/efs/sdk/base/newsharedpreferences/SharedPreferencesNewImpl.awaitLoadedLocked ()V
      // 04: aload 0
      // 05: getfield com/efs/sdk/base/newsharedpreferences/SharedPreferencesNewImpl.mMap Ljava/util/LinkedHashMap;
      // 08: astore 7
      // 0a: aload 7
      // 0c: monitorenter
      // 0d: aload 0
      // 0e: getfield com/efs/sdk/base/newsharedpreferences/SharedPreferencesNewImpl.mMap Ljava/util/LinkedHashMap;
      // 11: aload 1
      // 12: invokevirtual java/util/LinkedHashMap.get (Ljava/lang/Object;)Ljava/lang/Object;
      // 15: checkcast java/lang/Long
      // 18: astore 6
      // 1a: lload 2
      // 1b: lstore 4
      // 1d: aload 6
      // 1f: ifnull 29
      // 22: aload 6
      // 24: invokevirtual java/lang/Long.longValue ()J
      // 27: lstore 4
      // 29: aload 7
      // 2b: monitorexit
      // 2c: lload 4
      // 2e: lreturn
      // 2f: astore 1
      // 30: goto b1
      // 33: astore 9
      // 35: aload 0
      // 36: getfield com/efs/sdk/base/newsharedpreferences/SharedPreferencesNewImpl.mErrorListener Lcom/efs/sdk/base/newsharedpreferences/SharedPreferencesNewImpl$OnSharedPreferenceErrorListener;
      // 39: astore 8
      // 3b: aload 8
      // 3d: ifnull ac
      // 40: new java/lang/StringBuilder
      // 43: astore 10
      // 45: aload 10
      // 47: invokespecial java/lang/StringBuilder.<init> ()V
      // 4a: aload 0
      // 4b: getfield com/efs/sdk/base/newsharedpreferences/SharedPreferencesNewImpl.mFile Ljava/io/File;
      // 4e: astore 6
      // 50: aload 6
      // 52: ifnull 5f
      // 55: aload 6
      // 57: invokevirtual java/io/File.getAbsolutePath ()Ljava/lang/String;
      // 5a: astore 6
      // 5c: goto 62
      // 5f: aconst_null
      // 60: astore 6
      // 62: aload 10
      // 64: aload 6
      // 66: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 69: pop
      // 6a: aload 10
      // 6c: ldc_w "#"
      // 6f: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 72: pop
      // 73: aload 10
      // 75: aload 1
      // 76: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 79: pop
      // 7a: aload 10
      // 7c: aload 9
      // 7e: invokevirtual java/lang/StringBuilder.append (Ljava/lang/Object;)Ljava/lang/StringBuilder;
      // 81: pop
      // 82: aload 10
      // 84: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 87: astore 1
      // 88: aload 0
      // 89: getfield com/efs/sdk/base/newsharedpreferences/SharedPreferencesNewImpl.mFile Ljava/io/File;
      // 8c: astore 6
      // 8e: aload 6
      // 90: ifnull 9d
      // 93: aload 6
      // 95: invokevirtual java/io/File.length ()J
      // 98: lstore 4
      // 9a: goto a0
      // 9d: lconst_0
      // 9e: lstore 4
      // a0: aload 8
      // a2: aload 1
      // a3: bipush 13
      // a5: lload 4
      // a7: invokeinterface com/efs/sdk/base/newsharedpreferences/SharedPreferencesNewImpl$OnSharedPreferenceErrorListener.onError (Ljava/lang/String;IJ)V 5
      // ac: aload 7
      // ae: monitorexit
      // af: lload 2
      // b0: lreturn
      // b1: aload 7
      // b3: monitorexit
      // b4: aload 1
      // b5: athrow
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   final int getModifyID() {
      if (this.mMappedByteBuffer == null) {
         return -1;
      } else {
         Object var6 = this.mSyncObj;
         synchronized (var6){} // $VF: monitorenter 

         Throwable var10000;
         label742: {
            int var1;
            byte var2;
            byte[] var5;
            try {
               ((Buffer)this.mMappedByteBuffer).position(5);
               var5 = new byte[4];
               this.safeBufferGet(this.mMappedByteBuffer, var5);
               var1 = SharedPreferencesNewImpl.ByteIntUtils.bytesToInt(var5);
               ((Buffer)this.mMappedByteBuffer).position(9);
               var2 = this.mMappedByteBuffer.get();
            } catch (Throwable var164) {
               var10000 = var164;
               boolean var10001 = false;
               break label742;
            }

            label732: {
               if (var2 != 18) {
                  try {
                     if (var2 != this.getMaskByte(var5)) {
                        break label732;
                     }
                  } catch (Throwable var163) {
                     var10000 = var163;
                     boolean var169 = false;
                     break label742;
                  }
               }

               if (var1 >= 0) {
                  try {
                     // $VF: monitorexit
                     return var1;
                  } catch (Throwable var162) {
                     var10000 = var162;
                     boolean var170 = false;
                     break label742;
                  }
               }
            }

            try {
               var1 = this.mModifyErrorCnt + 1;
               this.mModifyErrorCnt = var1;
            } catch (Throwable var161) {
               var10000 = var161;
               boolean var171 = false;
               break label742;
            }

            if (var1 < 3) {
               SharedPreferencesNewImpl.OnSharedPreferenceErrorListener var7;
               try {
                  var7 = this.mErrorListener;
               } catch (Throwable var160) {
                  var10000 = var160;
                  boolean var172 = false;
                  break label742;
               }

               if (var7 != null) {
                  try {
                     var166 = this.mFile;
                  } catch (Throwable var159) {
                     var10000 = var159;
                     boolean var173 = false;
                     break label742;
                  }

                  String var167;
                  if (var166 != null) {
                     try {
                        var167 = var166.getAbsolutePath();
                     } catch (Throwable var158) {
                        var10000 = var158;
                        boolean var174 = false;
                        break label742;
                     }
                  } else {
                     var167 = null;
                  }

                  File var8;
                  try {
                     var8 = this.mFile;
                  } catch (Throwable var157) {
                     var10000 = var157;
                     boolean var175 = false;
                     break label742;
                  }

                  long var3;
                  if (var8 != null) {
                     try {
                        var3 = var8.length();
                     } catch (Throwable var156) {
                        var10000 = var156;
                        boolean var176 = false;
                        break label742;
                     }
                  } else {
                     var3 = 0L;
                  }

                  try {
                     var7.onError(var167, 2, var3);
                  } catch (Throwable var155) {
                     var10000 = var155;
                     boolean var177 = false;
                     break label742;
                  }
               }
            }

            label701:
            try {
               // $VF: monitorexit
               return -1;
            } catch (Throwable var154) {
               var10000 = var154;
               boolean var178 = false;
               break label701;
            }
         }

         while (true) {
            Throwable var168 = var10000;

            try {
               // $VF: monitorexit
               throw var168;
            } catch (Throwable var153) {
               var10000 = var153;
               boolean var179 = false;
               continue;
            }
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public final String getString(String var1, String var2) {
      this.awaitLoadedLocked();
      LinkedHashMap var6 = this.mMap;
      synchronized (var6){} // $VF: monitorenter 

      Throwable var10000;
      label587: {
         String var135;
         label585: {
            ClassCastException var8;
            try {
               try {
                  var135 = (String)this.mMap.get(var1);
                  break label585;
               } catch (ClassCastException var129) {
                  var8 = var129;
               }
            } catch (Throwable var130) {
               var10000 = var130;
               boolean var10001 = false;
               break label587;
            }

            SharedPreferencesNewImpl.OnSharedPreferenceErrorListener var7;
            try {
               var7 = this.mErrorListener;
            } catch (Throwable var127) {
               var10000 = var127;
               boolean var136 = false;
               break label587;
            }

            if (var7 != null) {
               StringBuilder var9;
               try {
                  var9 = new StringBuilder();
                  var5 = this.mFile;
               } catch (Throwable var126) {
                  var10000 = var126;
                  boolean var137 = false;
                  break label587;
               }

               if (var5 != null) {
                  try {
                     var135 = var5.getAbsolutePath();
                  } catch (Throwable var125) {
                     var10000 = var125;
                     boolean var138 = false;
                     break label587;
                  }
               } else {
                  var135 = null;
               }

               try {
                  var9.append(var135);
                  var9.append("#");
                  var9.append(var1);
                  var9.append(var8);
                  var1 = var9.toString();
                  var134 = this.mFile;
               } catch (Throwable var124) {
                  var10000 = var124;
                  boolean var139 = false;
                  break label587;
               }

               long var3;
               if (var134 != null) {
                  try {
                     var3 = var134.length();
                  } catch (Throwable var123) {
                     var10000 = var123;
                     boolean var140 = false;
                     break label587;
                  }
               } else {
                  var3 = 0L;
               }

               try {
                  var7.onError(var1, 13, var3);
               } catch (Throwable var122) {
                  var10000 = var122;
                  boolean var141 = false;
                  break label587;
               }
            }

            try {
               // $VF: monitorexit
               return var2;
            } catch (Throwable var121) {
               var10000 = var121;
               boolean var142 = false;
               break label587;
            }
         }

         if (var135 != null) {
            var2 = var135;
         }

         label572:
         try {
            // $VF: monitorexit
            return var2;
         } catch (Throwable var128) {
            var10000 = var128;
            boolean var143 = false;
            break label572;
         }
      }

      while (true) {
         Throwable var132 = var10000;

         try {
            // $VF: monitorexit
            throw var132;
         } catch (Throwable var120) {
            var10000 = var120;
            boolean var144 = false;
            continue;
         }
      }
   }

   public final Set<String> getStringSet(String var1, Set<String> var2) {
      throw new RuntimeException("putStringSet is not supported!");
   }

   final void onDestroy() {
      if (this.mIsSaving || this.mHandler.hasMessages(21310)) {
         this.saveInner(false);
      }
   }

   public final void registerOnSharedPreferenceChangeListener(OnSharedPreferenceChangeListener param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 1
      // 01: ifnull 6c
      // 04: aload 0
      // 05: getfield com/efs/sdk/base/newsharedpreferences/SharedPreferencesNewImpl.mListeners Ljava/util/ArrayList;
      // 08: astore 2
      // 09: aload 2
      // 0a: monitorenter
      // 0b: aload 0
      // 0c: getfield com/efs/sdk/base/newsharedpreferences/SharedPreferencesNewImpl.mListeners Ljava/util/ArrayList;
      // 0f: aload 1
      // 10: invokevirtual java/util/ArrayList.add (Ljava/lang/Object;)Z
      // 13: pop
      // 14: aload 0
      // 15: getfield com/efs/sdk/base/newsharedpreferences/SharedPreferencesNewImpl.mFileMonitor Lcom/efs/sdk/base/newsharedpreferences/SharedPreferencesNewImpl$FileMonitor;
      // 18: astore 1
      // 19: aload 1
      // 1a: ifnonnull 50
      // 1d: new java/io/File
      // 20: astore 1
      // 21: aload 1
      // 22: aload 0
      // 23: getfield com/efs/sdk/base/newsharedpreferences/SharedPreferencesNewImpl.mBackupFilePath Ljava/lang/String;
      // 26: invokespecial java/io/File.<init> (Ljava/lang/String;)V
      // 29: aload 1
      // 2a: invokevirtual java/io/File.exists ()Z
      // 2d: ifne 3d
      // 30: aload 1
      // 31: invokevirtual java/io/File.createNewFile ()Z
      // 34: pop
      // 35: goto 3d
      // 38: astore 1
      // 39: aload 1
      // 3a: invokevirtual java/lang/Exception.printStackTrace ()V
      // 3d: new com/efs/sdk/base/newsharedpreferences/SharedPreferencesNewImpl$FileMonitor
      // 40: astore 1
      // 41: aload 1
      // 42: aload 0
      // 43: aload 0
      // 44: getfield com/efs/sdk/base/newsharedpreferences/SharedPreferencesNewImpl.mBackupFilePath Ljava/lang/String;
      // 47: bipush 2
      // 48: invokespecial com/efs/sdk/base/newsharedpreferences/SharedPreferencesNewImpl$FileMonitor.<init> (Lcom/efs/sdk/base/newsharedpreferences/SharedPreferencesNewImpl;Ljava/lang/String;I)V
      // 4b: aload 0
      // 4c: aload 1
      // 4d: putfield com/efs/sdk/base/newsharedpreferences/SharedPreferencesNewImpl.mFileMonitor Lcom/efs/sdk/base/newsharedpreferences/SharedPreferencesNewImpl$FileMonitor;
      // 50: aload 2
      // 51: monitorexit
      // 52: getstatic com/efs/sdk/base/newsharedpreferences/SharedPreferencesNewImpl.mFileMonitorSyncObj Ljava/lang/Object;
      // 55: astore 2
      // 56: aload 2
      // 57: monitorenter
      // 58: aload 0
      // 59: getfield com/efs/sdk/base/newsharedpreferences/SharedPreferencesNewImpl.mFileMonitor Lcom/efs/sdk/base/newsharedpreferences/SharedPreferencesNewImpl$FileMonitor;
      // 5c: invokevirtual com/efs/sdk/base/newsharedpreferences/SharedPreferencesNewImpl$FileMonitor.startWatching ()V
      // 5f: aload 2
      // 60: monitorexit
      // 61: return
      // 62: astore 1
      // 63: aload 2
      // 64: monitorexit
      // 65: aload 1
      // 66: athrow
      // 67: astore 1
      // 68: aload 2
      // 69: monitorexit
      // 6a: aload 1
      // 6b: athrow
      // 6c: return
   }

   public final void setSharedPreferenceErrorListener(SharedPreferencesNewImpl.OnSharedPreferenceErrorListener var1) {
      this.mErrorListener = var1;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public final void unregisterOnSharedPreferenceChangeListener(OnSharedPreferenceChangeListener var1) {
      if (var1 != null) {
         ArrayList var2 = this.mListeners;
         synchronized (var2){} // $VF: monitorenter 

         Throwable var10000;
         label109: {
            try {
               this.mListeners.remove(var1);
               if (this.mFileMonitor != null && this.mListeners.size() <= 0) {
                  this.mFileMonitor.stopWatching();
               }
            } catch (Throwable var14) {
               var10000 = var14;
               boolean var10001 = false;
               break label109;
            }

            label106:
            try {
               // $VF: monitorexit
               return;
            } catch (Throwable var13) {
               var10000 = var13;
               boolean var16 = false;
               break label106;
            }
         }

         while (true) {
            Throwable var15 = var10000;

            try {
               // $VF: monitorexit
               throw var15;
            } catch (Throwable var12) {
               var10000 = var12;
               boolean var17 = false;
               continue;
            }
         }
      }
   }

   static class ByteFloatUtils {
      private ByteFloatUtils() {
      }

      public static float bytesToFloat(byte[] var0) {
         return ByteBuffer.wrap(var0).getFloat();
      }

      public static byte[] floatToBytes(float var0) {
         return ByteBuffer.allocate(4).putFloat(var0).array();
      }
   }

   static class ByteIntUtils {
      private ByteIntUtils() {
      }

      public static int bytesToInt(byte[] var0) {
         return ByteBuffer.wrap(var0).getInt();
      }

      public static byte[] intToBytes(int var0) {
         return ByteBuffer.allocate(4).putInt(var0).array();
      }
   }

   static class ByteLongUtils {
      private ByteLongUtils() {
      }

      public static long bytesToLong(byte[] var0) {
         return ByteBuffer.wrap(var0).getLong();
      }

      public static byte[] longToBytes(long var0) {
         return ByteBuffer.allocate(8).putLong(var0).array();
      }
   }

   public final class EditorImpl implements Editor {
      private boolean mClear;
      private HashMap<String, Object> mModified;
      final SharedPreferencesNewImpl this$0;

      public EditorImpl(SharedPreferencesNewImpl var1) {
         this.this$0 = var1;
         this.mModified = new HashMap<>();
      }

      public final void apply() {
         this.this$0.save(this, false, false, true);
      }

      public final Editor clear() {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 0: aload 0
         // 1: monitorenter
         // 2: aload 0
         // 3: bipush 1
         // 4: putfield com/efs/sdk/base/newsharedpreferences/SharedPreferencesNewImpl$EditorImpl.mClear Z
         // 7: aload 0
         // 8: monitorexit
         // 9: aload 0
         // a: areturn
         // b: astore 1
         // c: aload 0
         // d: monitorexit
         // e: aload 1
         // f: athrow
      }

      public final boolean commit() {
         this.this$0.save(this, false, true, false);
         return true;
      }

      final boolean doClear() {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: monitorenter
         // 02: aload 0
         // 03: getfield com/efs/sdk/base/newsharedpreferences/SharedPreferencesNewImpl$EditorImpl.mClear Z
         // 06: istore 1
         // 07: aload 0
         // 08: bipush 0
         // 09: putfield com/efs/sdk/base/newsharedpreferences/SharedPreferencesNewImpl$EditorImpl.mClear Z
         // 0c: aload 0
         // 0d: monitorexit
         // 0e: iload 1
         // 0f: ireturn
         // 10: astore 2
         // 11: aload 0
         // 12: monitorexit
         // 13: aload 2
         // 14: athrow
      }

      final HashMap<String, Object> getAll() {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 0: aload 0
         // 1: monitorenter
         // 2: aload 0
         // 3: getfield com/efs/sdk/base/newsharedpreferences/SharedPreferencesNewImpl$EditorImpl.mModified Ljava/util/HashMap;
         // 6: astore 1
         // 7: aload 0
         // 8: monitorexit
         // 9: aload 1
         // a: areturn
         // b: astore 1
         // c: aload 0
         // d: monitorexit
         // e: aload 1
         // f: athrow
      }

      public final Editor putBoolean(String param1, boolean param2) {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: monitorenter
         // 02: aload 0
         // 03: getfield com/efs/sdk/base/newsharedpreferences/SharedPreferencesNewImpl$EditorImpl.mModified Ljava/util/HashMap;
         // 06: aload 1
         // 07: iload 2
         // 08: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
         // 0b: invokevirtual java/util/HashMap.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
         // 0e: pop
         // 0f: aload 0
         // 10: monitorexit
         // 11: aload 0
         // 12: areturn
         // 13: astore 1
         // 14: aload 0
         // 15: monitorexit
         // 16: aload 1
         // 17: athrow
      }

      public final Editor putFloat(String param1, float param2) {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: monitorenter
         // 02: aload 0
         // 03: getfield com/efs/sdk/base/newsharedpreferences/SharedPreferencesNewImpl$EditorImpl.mModified Ljava/util/HashMap;
         // 06: aload 1
         // 07: fload 2
         // 08: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
         // 0b: invokevirtual java/util/HashMap.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
         // 0e: pop
         // 0f: aload 0
         // 10: monitorexit
         // 11: aload 0
         // 12: areturn
         // 13: astore 1
         // 14: aload 0
         // 15: monitorexit
         // 16: aload 1
         // 17: athrow
      }

      public final Editor putInt(String param1, int param2) {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: monitorenter
         // 02: aload 0
         // 03: getfield com/efs/sdk/base/newsharedpreferences/SharedPreferencesNewImpl$EditorImpl.mModified Ljava/util/HashMap;
         // 06: aload 1
         // 07: iload 2
         // 08: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
         // 0b: invokevirtual java/util/HashMap.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
         // 0e: pop
         // 0f: aload 0
         // 10: monitorexit
         // 11: aload 0
         // 12: areturn
         // 13: astore 1
         // 14: aload 0
         // 15: monitorexit
         // 16: aload 1
         // 17: athrow
      }

      public final Editor putLong(String param1, long param2) {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: monitorenter
         // 02: aload 0
         // 03: getfield com/efs/sdk/base/newsharedpreferences/SharedPreferencesNewImpl$EditorImpl.mModified Ljava/util/HashMap;
         // 06: aload 1
         // 07: lload 2
         // 08: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
         // 0b: invokevirtual java/util/HashMap.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
         // 0e: pop
         // 0f: aload 0
         // 10: monitorexit
         // 11: aload 0
         // 12: areturn
         // 13: astore 1
         // 14: aload 0
         // 15: monitorexit
         // 16: aload 1
         // 17: athrow
      }

      public final Editor putString(String param1, String param2) {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: monitorenter
         // 02: aload 0
         // 03: getfield com/efs/sdk/base/newsharedpreferences/SharedPreferencesNewImpl$EditorImpl.mModified Ljava/util/HashMap;
         // 06: aload 1
         // 07: aload 2
         // 08: invokevirtual java/util/HashMap.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
         // 0b: pop
         // 0c: aload 0
         // 0d: monitorexit
         // 0e: aload 0
         // 0f: areturn
         // 10: astore 1
         // 11: aload 0
         // 12: monitorexit
         // 13: aload 1
         // 14: athrow
      }

      public final Editor putStringSet(String var1, Set<String> var2) {
         throw new RuntimeException("putStringSet is not supported!");
      }

      public final Editor remove(String param1) {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: monitorenter
         // 02: aload 0
         // 03: getfield com/efs/sdk/base/newsharedpreferences/SharedPreferencesNewImpl$EditorImpl.mModified Ljava/util/HashMap;
         // 06: aload 1
         // 07: aconst_null
         // 08: invokevirtual java/util/HashMap.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
         // 0b: pop
         // 0c: aload 0
         // 0d: monitorexit
         // 0e: aload 0
         // 0f: areturn
         // 10: astore 1
         // 11: aload 0
         // 12: monitorexit
         // 13: aload 1
         // 14: athrow
      }
   }

   final class FileMonitor extends FileObserver {
      final SharedPreferencesNewImpl this$0;

      public FileMonitor(SharedPreferencesNewImpl var1, String var2, int var3) {
         super(var2, var3);
         this.this$0 = var1;
      }

      public final void onEvent(int var1, String var2) {
         if (this.this$0.mListeners.size() > 0) {
            this.this$0.tryReload();
         } else {
            this.stopWatching();
         }
      }
   }

   public interface OnSharedPreferenceErrorListener {
      void onError(String var1, int var2, long var3);
   }

   public abstract static class RunnableEx implements Runnable {
      private Object mArg;

      public Object getArg() {
         return this.mArg;
      }

      public void setArg(Object var1) {
         this.mArg = var1;
      }
   }

   class SUPPORTED_TYPE {
      static final byte TYPE_BOOLEAN = 4;
      static final byte TYPE_FLOAT = 2;
      static final byte TYPE_INT = 1;
      static final byte TYPE_LONG = 3;
      static final byte TYPE_STRING = 5;
      final SharedPreferencesNewImpl this$0;

      private SUPPORTED_TYPE(SharedPreferencesNewImpl var1) {
         this.this$0 = var1;
      }
   }
}
