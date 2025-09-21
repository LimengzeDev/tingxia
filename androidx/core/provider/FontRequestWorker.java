package androidx.core.provider;

import android.content.Context;
import android.content.pm.PackageManager.NameNotFoundException;
import android.graphics.Typeface;
import androidx.collection.LruCache;
import androidx.collection.SimpleArrayMap;
import androidx.core.graphics.TypefaceCompat;
import androidx.core.util.Consumer;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

class FontRequestWorker {
   private static final ExecutorService DEFAULT_EXECUTOR_SERVICE = RequestExecutor.createDefaultExecutor("fonts-androidx", 10, 10000);
   static final Object LOCK = new Object();
   static final SimpleArrayMap<String, ArrayList<Consumer<FontRequestWorker.TypefaceResult>>> PENDING_REPLIES = new SimpleArrayMap<>();
   static final LruCache<String, Typeface> sTypefaceCache = new LruCache<>(16);

   private FontRequestWorker() {
   }

   private static String createCacheId(FontRequest var0, int var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append(var0.getId());
      var2.append("-");
      var2.append(var1);
      return var2.toString();
   }

   private static int getFontFamilyResultStatus(FontsContractCompat.FontFamilyResult var0) {
      int var2 = var0.getStatusCode();
      byte var3 = -3;
      int var1 = 1;
      if (var2 != 0) {
         return var0.getStatusCode() != 1 ? -3 : -2;
      } else {
         FontsContractCompat.FontInfo[] var6 = var0.getFonts();
         int var9 = var1;
         if (var6 != null) {
            if (var6.length == 0) {
               var9 = var1;
            } else {
               int var5 = var6.length;
               byte var4 = 0;
               var1 = 0;

               while (true) {
                  var9 = var4;
                  if (var1 >= var5) {
                     break;
                  }

                  var9 = var6[var1].getResultCode();
                  if (var9 != 0) {
                     if (var9 < 0) {
                        var1 = var3;
                     } else {
                        var1 = var9;
                     }

                     return var1;
                  }

                  var1++;
               }
            }
         }

         return var9;
      }
   }

   static FontRequestWorker.TypefaceResult getFontSync(String var0, Context var1, FontRequest var2, int var3) {
      LruCache var5 = sTypefaceCache;
      Typeface var6 = (Typeface)var5.get(var0);
      if (var6 != null) {
         return new FontRequestWorker.TypefaceResult(var6);
      } else {
         try {
            var9 = FontProvider.getFontFamilyResult(var1, var2, null);
         } catch (NameNotFoundException var7) {
            return new FontRequestWorker.TypefaceResult(-1);
         }

         int var4 = getFontFamilyResultStatus(var9);
         if (var4 != 0) {
            return new FontRequestWorker.TypefaceResult(var4);
         } else {
            Typeface var8 = TypefaceCompat.createFromFontInfo(var1, null, var9.getFonts(), var3);
            if (var8 != null) {
               var5.put(var0, var8);
               return new FontRequestWorker.TypefaceResult(var8);
            } else {
               return new FontRequestWorker.TypefaceResult(-3);
            }
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static Typeface requestFontAsync(Context var0, FontRequest var1, int var2, Executor var3, CallbackWithHandler var4) {
      String var5 = createCacheId(var1, var2);
      Typeface var6 = sTypefaceCache.get(var5);
      if (var6 != null) {
         var4.onTypefaceResult(new FontRequestWorker.TypefaceResult(var6));
         return var6;
      } else {
         Consumer var33 = new Consumer<FontRequestWorker.TypefaceResult>(var4) {
            final CallbackWithHandler val$callback;

            {
               this.val$callback = var1;
            }

            public void accept(FontRequestWorker.TypefaceResult var1) {
               FontRequestWorker.TypefaceResult var2 = var1;
               if (var1 == null) {
                  var2 = new FontRequestWorker.TypefaceResult(-3);
               }

               this.val$callback.onTypefaceResult(var2);
            }
         };
         Object var32 = LOCK;
         synchronized (var32){} // $VF: monitorenter 

         Throwable var10000;
         label147: {
            SimpleArrayMap var7;
            ArrayList var8;
            try {
               var7 = PENDING_REPLIES;
               var8 = (ArrayList)var7.get(var5);
            } catch (Throwable var28) {
               var10000 = var28;
               boolean var10001 = false;
               break label147;
            }

            if (var8 != null) {
               label140:
               try {
                  var8.add(var33);
                  // $VF: monitorexit
                  return null;
               } catch (Throwable var26) {
                  var10000 = var26;
                  boolean var35 = false;
                  break label140;
               }
            } else {
               label153: {
                  try {
                     var8 = new ArrayList();
                     var8.add(var33);
                     var7.put(var5, var8);
                     // $VF: monitorexit
                  } catch (Throwable var27) {
                     var10000 = var27;
                     boolean var36 = false;
                     break label153;
                  }

                  Callable var31 = new Callable<FontRequestWorker.TypefaceResult>(var5, var0, var1, var2) {
                     final Context val$context;
                     final String val$id;
                     final FontRequest val$request;
                     final int val$style;

                     {
                        this.val$id = var1;
                        this.val$context = var2;
                        this.val$request = var3;
                        this.val$style = var4;
                     }

                     public FontRequestWorker.TypefaceResult call() {
                        try {
                           return FontRequestWorker.getFontSync(this.val$id, this.val$context, this.val$request, this.val$style);
                        } finally {
                           return new FontRequestWorker.TypefaceResult(-3);
                        }
                     }
                  };
                  Object var30 = var3;
                  if (var3 == null) {
                     var30 = DEFAULT_EXECUTOR_SERVICE;
                  }

                  RequestExecutor.execute(
                     (Executor)var30,
                     var31,
                     new Consumer<FontRequestWorker.TypefaceResult>(var5) {
                        final String val$id;

                        {
                           this.val$id = var1;
                        }

                        // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
                        // $VF: Could not inline inconsistent finally blocks
                        // $VF: Could not create synchronized statement, marking monitor enters and exits
                        // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
                        public void accept(FontRequestWorker.TypefaceResult var1) {
                           Object var3 = FontRequestWorker.LOCK;
                           synchronized (var3){} // $VF: monitorenter 

                           Throwable var10000;
                           label158: {
                              ArrayList var4;
                              try {
                                 var4 = FontRequestWorker.PENDING_REPLIES.get(this.val$id);
                              } catch (Throwable var24) {
                                 var10000 = var24;
                                 boolean var10001 = false;
                                 break label158;
                              }

                              if (var4 == null) {
                                 label151:
                                 try {
                                    // $VF: monitorexit
                                    return;
                                 } catch (Throwable var22) {
                                    var10000 = var22;
                                    boolean var26 = false;
                                    break label151;
                                 }
                              } else {
                                 label162: {
                                    try {
                                       FontRequestWorker.PENDING_REPLIES.remove(this.val$id);
                                       // $VF: monitorexit
                                    } catch (Throwable var23) {
                                       var10000 = var23;
                                       boolean var27 = false;
                                       break label162;
                                    }

                                    for (int var2 = 0; var2 < var4.size(); var2++) {
                                       ((Consumer)var4.get(var2)).accept(var1);
                                    }

                                    return;
                                 }
                              }
                           }

                           while (true) {
                              Throwable var25 = var10000;

                              try {
                                 // $VF: monitorexit
                                 throw var25;
                              } catch (Throwable var21) {
                                 var10000 = var21;
                                 boolean var28 = false;
                                 continue;
                              }
                           }
                        }
                     }
                  );
                  return null;
               }
            }
         }

         while (true) {
            Throwable var29 = var10000;

            try {
               // $VF: monitorexit
               throw var29;
            } catch (Throwable var25) {
               var10000 = var25;
               boolean var37 = false;
               continue;
            }
         }
      }
   }

   static Typeface requestFontSync(Context var0, FontRequest var1, CallbackWithHandler var2, int var3, int var4) {
      String var5 = createCacheId(var1, var3);
      Typeface var6 = sTypefaceCache.get(var5);
      if (var6 != null) {
         var2.onTypefaceResult(new FontRequestWorker.TypefaceResult(var6));
         return var6;
      } else if (var4 == -1) {
         FontRequestWorker.TypefaceResult var10 = getFontSync(var5, var0, var1, var3);
         var2.onTypefaceResult(var10);
         return var10.mTypeface;
      } else {
         Callable var8 = new Callable<FontRequestWorker.TypefaceResult>(var5, var0, var1, var3) {
            final Context val$context;
            final String val$id;
            final FontRequest val$request;
            final int val$style;

            {
               this.val$id = var1;
               this.val$context = var2;
               this.val$request = var3;
               this.val$style = var4;
            }

            public FontRequestWorker.TypefaceResult call() {
               return FontRequestWorker.getFontSync(this.val$id, this.val$context, this.val$request, this.val$style);
            }
         };

         try {
            FontRequestWorker.TypefaceResult var9 = RequestExecutor.submit(DEFAULT_EXECUTOR_SERVICE, var8, var4);
            var2.onTypefaceResult(var9);
            return var9.mTypeface;
         } catch (InterruptedException var7) {
            var2.onTypefaceResult(new FontRequestWorker.TypefaceResult(-3));
            return null;
         }
      }
   }

   static void resetTypefaceCache() {
      sTypefaceCache.evictAll();
   }

   static final class TypefaceResult {
      final int mResult;
      final Typeface mTypeface;

      TypefaceResult(int var1) {
         this.mTypeface = null;
         this.mResult = var1;
      }

      TypefaceResult(Typeface var1) {
         this.mTypeface = var1;
         this.mResult = 0;
      }

      boolean isSuccess() {
         boolean var1;
         if (this.mResult == 0) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }
   }
}
