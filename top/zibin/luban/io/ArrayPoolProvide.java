package top.zibin.luban.io;

import android.content.ContentResolver;
import android.net.Uri;
import java.io.Closeable;
import java.io.FileInputStream;
import java.io.InputStream;
import java.util.HashSet;
import java.util.concurrent.ConcurrentHashMap;

public class ArrayPoolProvide {
   private static ArrayPoolProvide mInstance;
   private final LruArrayPool arrayPool;
   private final ConcurrentHashMap<String, BufferedInputStreamWrap> bufferedLruCache;
   private final HashSet<String> keyCache = new HashSet<>();

   public ArrayPoolProvide() {
      this.bufferedLruCache = new ConcurrentHashMap<>();
      this.arrayPool = new LruArrayPool(4194304);
   }

   public static void close(Closeable var0) {
      if (var0 instanceof Closeable) {
         try {
            var0.close();
         } catch (Exception var1) {
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static ArrayPoolProvide getInstance() {
      if (mInstance == null) {
         Class<ArrayPoolProvide> var0 = ArrayPoolProvide.class;
         synchronized (var0){} // $VF: monitorenter 

         Throwable var10000;
         label108: {
            try {
               if (mInstance == null) {
                  ArrayPoolProvide var1 = new ArrayPoolProvide();
                  mInstance = var1;
               }
            } catch (Throwable var13) {
               var10000 = var13;
               boolean var10001 = false;
               break label108;
            }

            label105:
            try {
               // $VF: monitorexit
               return mInstance;
            } catch (Throwable var12) {
               var10000 = var12;
               boolean var15 = false;
               break label105;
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
      } else {
         return mInstance;
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   private BufferedInputStreamWrap wrapInputStream(ContentResolver var1, Uri var2) {
      Object var5 = null;

      label41: {
         BufferedInputStreamWrap var4;
         try {
            var4 = new BufferedInputStreamWrap(var1.openInputStream(var2));
         } catch (Exception var8) {
            var10 = var8;
            var9 = (BufferedInputStreamWrap)var5;
            break label41;
         }

         Exception var10000;
         label43: {
            int var3;
            try {
               var3 = var4.available();
            } catch (Exception var7) {
               var10000 = var7;
               boolean var10001 = false;
               break label43;
            }

            if (var3 <= 0) {
               var3 = 8388608;
            }

            try {
               var4.mark(var3);
               this.bufferedLruCache.put(var2.toString(), var4);
               this.keyCache.add(var2.toString());
               return var4;
            } catch (Exception var6) {
               var10000 = var6;
               boolean var11 = false;
            }
         }

         var10 = var10000;
         var9 = var4;
      }

      var10.printStackTrace();
      return var9;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   private BufferedInputStreamWrap wrapInputStream(String var1) {
      Object var5 = null;

      Exception var4;
      label43: {
         BufferedInputStreamWrap var3;
         try {
            FileInputStream var10 = new FileInputStream(var1);
            var3 = new BufferedInputStreamWrap(var10);
         } catch (Exception var8) {
            var4 = var8;
            var9 = (BufferedInputStreamWrap)var5;
            break label43;
         }

         Exception var10000;
         label45: {
            int var2;
            try {
               var2 = var3.available();
            } catch (Exception var7) {
               var10000 = var7;
               boolean var10001 = false;
               break label45;
            }

            if (var2 <= 0) {
               var2 = 8388608;
            }

            try {
               var3.mark(var2);
               this.bufferedLruCache.put(var1, var3);
               this.keyCache.add(var1);
               return var3;
            } catch (Exception var6) {
               var10000 = var6;
               boolean var11 = false;
            }
         }

         var4 = var10000;
         var9 = var3;
      }

      var4.printStackTrace();
      return var9;
   }

   public void clearMemory() {
      for (String var2 : this.keyCache) {
         close(this.bufferedLruCache.get(var2));
         this.bufferedLruCache.remove(var2);
      }

      this.keyCache.clear();
      this.arrayPool.clearMemory();
   }

   public byte[] get(int var1) {
      return this.arrayPool.get(var1, byte[].class);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public InputStream openInputStream(ContentResolver var1, Uri var2) {
      label42: {
         BufferedInputStreamWrap var3;
         try {
            var3 = this.bufferedLruCache.get(var2.toString());
         } catch (Exception var7) {
            boolean var10001 = false;
            break label42;
         }

         BufferedInputStreamWrap var8;
         if (var3 != null) {
            try {
               var3.reset();
            } catch (Exception var5) {
               boolean var10 = false;
               break label42;
            }

            var8 = var3;
         } else {
            try {
               var3 = this.wrapInputStream(var1, var2);
            } catch (Exception var6) {
               boolean var11 = false;
               break label42;
            }

            var8 = var3;
         }

         return var8;
      }

      try {
         return var1.openInputStream(var2);
      } catch (Exception var4) {
         var4.printStackTrace();
         return this.wrapInputStream(var1, var2);
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public InputStream openInputStream(String var1) {
      BufferedInputStreamWrap var2;
      try {
         var2 = this.bufferedLruCache.get(var1);
      } catch (Exception var5) {
         boolean var10001 = false;
         return this.wrapInputStream(var1);
      }

      BufferedInputStreamWrap var6;
      if (var2 != null) {
         try {
            var2.reset();
         } catch (Exception var3) {
            boolean var8 = false;
            return this.wrapInputStream(var1);
         }

         var6 = var2;
      } else {
         try {
            var2 = this.wrapInputStream(var1);
         } catch (Exception var4) {
            boolean var9 = false;
            return this.wrapInputStream(var1);
         }

         var6 = var2;
      }

      return var6;
   }

   public void put(byte[] var1) {
      this.arrayPool.put(var1);
   }
}
