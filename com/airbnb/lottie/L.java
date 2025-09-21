package com.airbnb.lottie;

import android.content.Context;
import androidx.core.os.TraceCompat;
import com.airbnb.lottie.network.DefaultLottieNetworkFetcher;
import com.airbnb.lottie.network.LottieNetworkCacheProvider;
import com.airbnb.lottie.network.LottieNetworkFetcher;
import com.airbnb.lottie.network.NetworkCache;
import com.airbnb.lottie.network.NetworkFetcher;
import java.io.File;

public class L {
   public static boolean DBG;
   private static final int MAX_DEPTH = 20;
   public static final String TAG = "LOTTIE";
   private static LottieNetworkCacheProvider cacheProvider;
   private static int depthPastMaxDepth;
   private static LottieNetworkFetcher fetcher;
   private static volatile NetworkCache networkCache;
   private static volatile NetworkFetcher networkFetcher;
   private static String[] sections;
   private static long[] startTimeNs;
   private static int traceDepth;
   private static boolean traceEnabled;

   private L() {
   }

   public static void beginSection(String var0) {
      if (traceEnabled) {
         int var1 = traceDepth;
         if (var1 == 20) {
            depthPastMaxDepth++;
         } else {
            sections[var1] = var0;
            startTimeNs[var1] = System.nanoTime();
            TraceCompat.beginSection(var0);
            traceDepth++;
         }
      }
   }

   public static float endSection(String var0) {
      int var1 = depthPastMaxDepth;
      if (var1 > 0) {
         depthPastMaxDepth = var1 - 1;
         return 0.0F;
      } else if (!traceEnabled) {
         return 0.0F;
      } else {
         var1 = traceDepth - 1;
         traceDepth = var1;
         if (var1 != -1) {
            if (var0.equals(sections[var1])) {
               TraceCompat.endSection();
               return (float)(System.nanoTime() - startTimeNs[traceDepth]) / 1000000.0F;
            } else {
               StringBuilder var2 = new StringBuilder();
               var2.append("Unbalanced trace call ");
               var2.append(var0);
               var2.append(". Expected ");
               var2.append(sections[traceDepth]);
               var2.append(".");
               throw new IllegalStateException(var2.toString());
            }
         } else {
            throw new IllegalStateException("Can't end trace section. There are none.");
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static NetworkCache networkCache(Context var0) {
      Context var3 = var0.getApplicationContext();
      NetworkCache var1 = networkCache;
      if (var1 == null) {
         Class<NetworkCache> var2 = NetworkCache.class;
         synchronized (var2){} // $VF: monitorenter 

         Throwable var10000;
         label259: {
            try {
               var1 = networkCache;
            } catch (Throwable var45) {
               var10000 = var45;
               boolean var10001 = false;
               break label259;
            }

            NetworkCache var46 = var1;
            if (var1 == null) {
               try {
                  var1 = new NetworkCache;
                  var47 = cacheProvider;
               } catch (Throwable var44) {
                  var10000 = var44;
                  boolean var51 = false;
                  break label259;
               }

               if (var47 == null) {
                  try {
                     var47 = new LottieNetworkCacheProvider(var3) {
                        final Context val$appContext;

                        {
                           this.val$appContext = var1;
                        }

                        @Override
                        public File getCacheDir() {
                           return new File(this.val$appContext.getCacheDir(), "lottie_network_cache");
                        }
                     };
                  } catch (Throwable var43) {
                     var10000 = var43;
                     boolean var52 = false;
                     break label259;
                  }
               }

               try {
                  var1./* $VF: Unable to resugar constructor */<init>(var47);
                  networkCache = var1;
               } catch (Throwable var42) {
                  var10000 = var42;
                  boolean var53 = false;
                  break label259;
               }

               var46 = var1;
            }

            label240:
            try {
               // $VF: monitorexit
               return var46;
            } catch (Throwable var41) {
               var10000 = var41;
               boolean var54 = false;
               break label240;
            }
         }

         while (true) {
            Throwable var48 = var10000;

            try {
               // $VF: monitorexit
               throw var48;
            } catch (Throwable var40) {
               var10000 = var40;
               boolean var55 = false;
               continue;
            }
         }
      } else {
         return var1;
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static NetworkFetcher networkFetcher(Context var0) {
      NetworkFetcher var2 = networkFetcher;
      if (var2 == null) {
         Class<NetworkFetcher> var3 = NetworkFetcher.class;
         synchronized (var3){} // $VF: monitorenter 

         Throwable var10000;
         label251: {
            try {
               var2 = networkFetcher;
            } catch (Throwable var45) {
               var10000 = var45;
               boolean var10001 = false;
               break label251;
            }

            NetworkFetcher var1 = var2;
            if (var2 == null) {
               try {
                  var1 = new NetworkFetcher;
                  var49 = networkCache(var0);
                  var46 = fetcher;
               } catch (Throwable var44) {
                  var10000 = var44;
                  boolean var50 = false;
                  break label251;
               }

               if (var46 == null) {
                  try {
                     var46 = new DefaultLottieNetworkFetcher();
                  } catch (Throwable var43) {
                     var10000 = var43;
                     boolean var51 = false;
                     break label251;
                  }
               }

               try {
                  var1./* $VF: Unable to resugar constructor */<init>(var49, (LottieNetworkFetcher)var46);
                  networkFetcher = var1;
               } catch (Throwable var42) {
                  var10000 = var42;
                  boolean var52 = false;
                  break label251;
               }
            }

            label233:
            try {
               // $VF: monitorexit
               return var1;
            } catch (Throwable var41) {
               var10000 = var41;
               boolean var53 = false;
               break label233;
            }
         }

         while (true) {
            Throwable var47 = var10000;

            try {
               // $VF: monitorexit
               throw var47;
            } catch (Throwable var40) {
               var10000 = var40;
               boolean var54 = false;
               continue;
            }
         }
      } else {
         return var2;
      }
   }

   public static void setCacheProvider(LottieNetworkCacheProvider var0) {
      cacheProvider = var0;
   }

   public static void setFetcher(LottieNetworkFetcher var0) {
      fetcher = var0;
   }

   public static void setTraceEnabled(boolean var0) {
      if (traceEnabled != var0) {
         traceEnabled = var0;
         if (var0) {
            sections = new String[20];
            startTimeNs = new long[20];
         }
      }
   }
}
