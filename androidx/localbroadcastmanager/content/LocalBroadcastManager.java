package androidx.localbroadcastmanager.content;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Set;

public final class LocalBroadcastManager {
   private static final boolean DEBUG = false;
   static final int MSG_EXEC_PENDING_BROADCASTS = 1;
   private static final String TAG = "LocalBroadcastManager";
   private static LocalBroadcastManager mInstance;
   private static final Object mLock = new Object();
   private final HashMap<String, ArrayList<LocalBroadcastManager.ReceiverRecord>> mActions;
   private final Context mAppContext;
   private final Handler mHandler;
   private final ArrayList<LocalBroadcastManager.BroadcastRecord> mPendingBroadcasts;
   private final HashMap<BroadcastReceiver, ArrayList<LocalBroadcastManager.ReceiverRecord>> mReceivers = new HashMap<>();

   private LocalBroadcastManager(Context var1) {
      this.mActions = new HashMap<>();
      this.mPendingBroadcasts = new ArrayList<>();
      this.mAppContext = var1;
      this.mHandler = new Handler(this, var1.getMainLooper()) {
         final LocalBroadcastManager this$0;

         {
            this.this$0 = var1;
         }

         public void handleMessage(Message var1) {
            if (var1.what != 1) {
               super.handleMessage(var1);
            } else {
               this.this$0.executePendingBroadcasts();
            }
         }
      };
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static LocalBroadcastManager getInstance(Context var0) {
      Object var1 = mLock;
      synchronized (var1){} // $VF: monitorenter 

      Throwable var10000;
      label96: {
         try {
            if (mInstance == null) {
               LocalBroadcastManager var2 = new LocalBroadcastManager(var0.getApplicationContext());
               mInstance = var2;
            }

            var15 = mInstance;
            // $VF: monitorexit
         } catch (Throwable var14) {
            var10000 = var14;
            boolean var10001 = false;
            break label96;
         }

         label93:
         try {
            return var15;
         } catch (Throwable var13) {
            var10000 = var13;
            boolean var17 = false;
            break label93;
         }
      }

      while (true) {
         Throwable var16 = var10000;

         try {
            // $VF: monitorexit
            throw var16;
         } catch (Throwable var12) {
            var10000 = var12;
            boolean var18 = false;
            continue;
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   void executePendingBroadcasts() {
      label207:
      while (true) {
         HashMap var6 = this.mReceivers;
         synchronized (var6){} // $VF: monitorenter 

         Throwable var10000;
         label204: {
            int var3;
            try {
               var3 = this.mPendingBroadcasts.size();
            } catch (Throwable var27) {
               var10000 = var27;
               boolean var10001 = false;
               break label204;
            }

            if (var3 <= 0) {
               label197:
               try {
                  // $VF: monitorexit
                  return;
               } catch (Throwable var25) {
                  var10000 = var25;
                  boolean var30 = false;
                  break label197;
               }
            } else {
               label209: {
                  LocalBroadcastManager.BroadcastRecord[] var28;
                  try {
                     var28 = new LocalBroadcastManager.BroadcastRecord[var3];
                     this.mPendingBroadcasts.toArray(var28);
                     this.mPendingBroadcasts.clear();
                     // $VF: monitorexit
                  } catch (Throwable var26) {
                     var10000 = var26;
                     boolean var31 = false;
                     break label209;
                  }

                  int var1 = 0;

                  while (true) {
                     if (var1 >= var3) {
                        continue label207;
                     }

                     LocalBroadcastManager.BroadcastRecord var29 = var28[var1];
                     int var4 = var29.receivers.size();

                     for (int var2 = 0; var2 < var4; var2++) {
                        LocalBroadcastManager.ReceiverRecord var7 = var29.receivers.get(var2);
                        if (!var7.dead) {
                           var7.receiver.onReceive(this.mAppContext, var29.intent);
                        }
                     }

                     var1++;
                  }
               }
            }
         }

         while (true) {
            Throwable var5 = var10000;

            try {
               // $VF: monitorexit
               throw var5;
            } catch (Throwable var24) {
               var10000 = var24;
               boolean var32 = false;
               continue;
            }
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void registerReceiver(BroadcastReceiver var1, IntentFilter var2) {
      HashMap var6 = this.mReceivers;
      synchronized (var6){} // $VF: monitorenter 

      Throwable var10000;
      label393: {
         ArrayList var5;
         LocalBroadcastManager.ReceiverRecord var7;
         try {
            var7 = new LocalBroadcastManager.ReceiverRecord(var2, var1);
            var5 = this.mReceivers.get(var1);
         } catch (Throwable var79) {
            var10000 = var79;
            boolean var10001 = false;
            break label393;
         }

         ArrayList var4 = var5;
         if (var5 == null) {
            try {
               var4 = new ArrayList(1);
               this.mReceivers.put(var1, var4);
            } catch (Throwable var78) {
               var10000 = var78;
               boolean var84 = false;
               break label393;
            }
         }

         try {
            var4.add(var7);
         } catch (Throwable var77) {
            var10000 = var77;
            boolean var85 = false;
            break label393;
         }

         int var3 = 0;

         while (true) {
            try {
               if (var3 >= var2.countActions()) {
                  break;
               }

               var83 = var2.getAction(var3);
               var4 = this.mActions.get(var83);
            } catch (Throwable var76) {
               var10000 = var76;
               boolean var86 = false;
               break label393;
            }

            ArrayList var80 = var4;
            if (var4 == null) {
               try {
                  var80 = new ArrayList(1);
                  this.mActions.put(var83, var80);
               } catch (Throwable var75) {
                  var10000 = var75;
                  boolean var87 = false;
                  break label393;
               }
            }

            try {
               var80.add(var7);
            } catch (Throwable var74) {
               var10000 = var74;
               boolean var88 = false;
               break label393;
            }

            var3++;
         }

         label365:
         try {
            // $VF: monitorexit
            return;
         } catch (Throwable var73) {
            var10000 = var73;
            boolean var89 = false;
            break label365;
         }
      }

      while (true) {
         Throwable var81 = var10000;

         try {
            // $VF: monitorexit
            throw var81;
         } catch (Throwable var72) {
            var10000 = var72;
            boolean var90 = false;
            continue;
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public boolean sendBroadcast(Intent var1) {
      HashMap var10 = this.mReceivers;
      synchronized (var10){} // $VF: monitorenter 

      Throwable var10000;
      label1948: {
         boolean var2;
         String var7;
         String var9;
         Uri var11;
         Set var12;
         String var13;
         label1943: {
            label1942: {
               try {
                  var9 = var1.getAction();
                  var7 = var1.resolveTypeIfNeeded(this.mAppContext.getContentResolver());
                  var11 = var1.getData();
                  var13 = var1.getScheme();
                  var12 = var1.getCategories();
                  if ((var1.getFlags() & 8) != 0) {
                     break label1942;
                  }
               } catch (Throwable var356) {
                  var10000 = var356;
                  boolean var10001 = false;
                  break label1948;
               }

               var2 = 0;
               break label1943;
            }

            var2 = 1;
         }

         if (var2) {
            try {
               StringBuilder var5 = new StringBuilder();
               var5.append("Resolving type ");
               var5.append(var7);
               var5.append(" scheme ");
               var5.append(var13);
               var5.append(" of intent ");
               var5.append(var1);
               Log.v("LocalBroadcastManager", var5.toString());
            } catch (Throwable var355) {
               var10000 = var355;
               boolean var367 = false;
               break label1948;
            }
         }

         ArrayList var8;
         try {
            var8 = this.mActions.get(var1.getAction());
         } catch (Throwable var354) {
            var10000 = var354;
            boolean var368 = false;
            break label1948;
         }

         if (var8 != null) {
            if (var2) {
               try {
                  StringBuilder var359 = new StringBuilder();
                  var359.append("Action list: ");
                  var359.append(var8);
                  Log.v("LocalBroadcastManager", var359.toString());
               } catch (Throwable var351) {
                  var10000 = var351;
                  boolean var369 = false;
                  break label1948;
               }
            }

            ArrayList var6 = null;
            int var3 = 0;

            while (true) {
               LocalBroadcastManager.ReceiverRecord var360;
               try {
                  if (var3 >= var8.size()) {
                     break;
                  }

                  var360 = (LocalBroadcastManager.ReceiverRecord)var8.get(var3);
               } catch (Throwable var352) {
                  var10000 = var352;
                  boolean var370 = false;
                  break label1948;
               }

               if (var2) {
                  try {
                     StringBuilder var14 = new StringBuilder();
                     var14.append("Matching against filter ");
                     var14.append(var360.filter);
                     Log.v("LocalBroadcastManager", var14.toString());
                  } catch (Throwable var350) {
                     var10000 = var350;
                     boolean var371 = false;
                     break label1948;
                  }
               }

               label1951: {
                  label1921: {
                     try {
                        if (!var360.broadcasting) {
                           break label1921;
                        }
                     } catch (Throwable var353) {
                        var10000 = var353;
                        boolean var372 = false;
                        break label1948;
                     }

                     if (var2) {
                        try {
                           Log.v("LocalBroadcastManager", "  Filter's target already added");
                        } catch (Throwable var349) {
                           var10000 = var349;
                           boolean var373 = false;
                           break label1948;
                        }
                     }
                     break label1951;
                  }

                  int var4;
                  try {
                     IntentFilter var364 = var360.filter;
                     var4 = var364.match(var9, var7, var13, var11, var12, "LocalBroadcastManager");
                  } catch (Throwable var348) {
                     var10000 = var348;
                     boolean var374 = false;
                     break label1948;
                  }

                  if (var4 >= 0) {
                     if (var2) {
                        try {
                           StringBuilder var365 = new StringBuilder();
                           var365.append("  Filter matched!  match=0x");
                           var365.append(Integer.toHexString(var4));
                           Log.v("LocalBroadcastManager", var365.toString());
                        } catch (Throwable var347) {
                           var10000 = var347;
                           boolean var375 = false;
                           break label1948;
                        }
                     }

                     if (var6 == null) {
                        try {
                           var6 = new ArrayList();
                        } catch (Throwable var346) {
                           var10000 = var346;
                           boolean var376 = false;
                           break label1948;
                        }
                     }

                     try {
                        var6.add(var360);
                        var360.broadcasting = true;
                     } catch (Throwable var345) {
                        var10000 = var345;
                        boolean var377 = false;
                        break label1948;
                     }
                  } else if (var2) {
                     String var361;
                     if (var4 != -4) {
                        if (var4 != -3) {
                           if (var4 != -2) {
                              if (var4 != -1) {
                                 var361 = "unknown reason";
                              } else {
                                 var361 = "type";
                              }
                           } else {
                              var361 = "data";
                           }
                        } else {
                           var361 = "action";
                        }
                     } else {
                        var361 = "category";
                     }

                     try {
                        StringBuilder var366 = new StringBuilder();
                        var366.append("  Filter did not match: ");
                        var366.append(var361);
                        Log.v("LocalBroadcastManager", var366.toString());
                     } catch (Throwable var344) {
                        var10000 = var344;
                        boolean var378 = false;
                        break label1948;
                     }
                  }
               }

               var3++;
            }

            if (var6 != null) {
               var2 = 0;

               while (true) {
                  try {
                     if (var2 >= var6.size()) {
                        break;
                     }

                     ((LocalBroadcastManager.ReceiverRecord)var6.get(var2)).broadcasting = false;
                  } catch (Throwable var342) {
                     var10000 = var342;
                     boolean var380 = false;
                     break label1948;
                  }

                  var2++;
               }

               try {
                  ArrayList var362 = this.mPendingBroadcasts;
                  LocalBroadcastManager.BroadcastRecord var363 = new LocalBroadcastManager.BroadcastRecord(var1, var6);
                  var362.add(var363);
                  if (!this.mHandler.hasMessages(1)) {
                     this.mHandler.sendEmptyMessage(1);
                  }
               } catch (Throwable var341) {
                  var10000 = var341;
                  boolean var381 = false;
                  break label1948;
               }

               try {
                  // $VF: monitorexit
                  return true;
               } catch (Throwable var340) {
                  var10000 = var340;
                  boolean var382 = false;
                  break label1948;
               }
            }
         }

         label1887:
         try {
            // $VF: monitorexit
            return false;
         } catch (Throwable var343) {
            var10000 = var343;
            boolean var379 = false;
            break label1887;
         }
      }

      while (true) {
         Throwable var357 = var10000;

         try {
            // $VF: monitorexit
            throw var357;
         } catch (Throwable var339) {
            var10000 = var339;
            boolean var383 = false;
            continue;
         }
      }
   }

   public void sendBroadcastSync(Intent var1) {
      if (this.sendBroadcast(var1)) {
         this.executePendingBroadcasts();
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void unregisterReceiver(BroadcastReceiver var1) {
      HashMap var5 = this.mReceivers;
      synchronized (var5){} // $VF: monitorenter 

      Throwable var10000;
      label657: {
         ArrayList var10;
         try {
            var10 = this.mReceivers.remove(var1);
         } catch (Throwable var120) {
            var10000 = var120;
            boolean var10001 = false;
            break label657;
         }

         if (var10 == null) {
            label619:
            try {
               // $VF: monitorexit
               return;
            } catch (Throwable var112) {
               var10000 = var112;
               boolean var122 = false;
               break label619;
            }
         } else {
            label653: {
               int var2;
               try {
                  var2 = var10.size() - 1;
               } catch (Throwable var117) {
                  var10000 = var117;
                  boolean var123 = false;
                  break label653;
               }

               label652:
               while (true) {
                  if (var2 < 0) {
                     try {
                        // $VF: monitorexit
                        return;
                     } catch (Throwable var113) {
                        var10000 = var113;
                        boolean var129 = false;
                        break;
                     }
                  }

                  LocalBroadcastManager.ReceiverRecord var6;
                  try {
                     var6 = (LocalBroadcastManager.ReceiverRecord)var10.get(var2);
                     var6.dead = true;
                  } catch (Throwable var116) {
                     var10000 = var116;
                     boolean var124 = false;
                     break;
                  }

                  int var3 = 0;

                  while (true) {
                     String var8;
                     ArrayList var9;
                     try {
                        if (var3 >= var6.filter.countActions()) {
                           break;
                        }

                        var8 = var6.filter.getAction(var3);
                        var9 = this.mActions.get(var8);
                     } catch (Throwable var118) {
                        var10000 = var118;
                        boolean var125 = false;
                        break label652;
                     }

                     if (var9 != null) {
                        int var4;
                        try {
                           var4 = var9.size() - 1;
                        } catch (Throwable var115) {
                           var10000 = var115;
                           boolean var126 = false;
                           break label652;
                        }

                        for (; var4 >= 0; var4--) {
                           try {
                              LocalBroadcastManager.ReceiverRecord var7 = (LocalBroadcastManager.ReceiverRecord)var9.get(var4);
                              if (var7.receiver == var1) {
                                 var7.dead = true;
                                 var9.remove(var4);
                              }
                           } catch (Throwable var119) {
                              var10000 = var119;
                              boolean var127 = false;
                              break label652;
                           }
                        }

                        try {
                           if (var9.size() <= 0) {
                              this.mActions.remove(var8);
                           }
                        } catch (Throwable var114) {
                           var10000 = var114;
                           boolean var128 = false;
                           break label652;
                        }
                     }

                     var3++;
                  }

                  var2--;
               }
            }
         }
      }

      while (true) {
         Throwable var121 = var10000;

         try {
            // $VF: monitorexit
            throw var121;
         } catch (Throwable var111) {
            var10000 = var111;
            boolean var130 = false;
            continue;
         }
      }
   }

   private static final class BroadcastRecord {
      final Intent intent;
      final ArrayList<LocalBroadcastManager.ReceiverRecord> receivers;

      BroadcastRecord(Intent var1, ArrayList<LocalBroadcastManager.ReceiverRecord> var2) {
         this.intent = var1;
         this.receivers = var2;
      }
   }

   private static final class ReceiverRecord {
      boolean broadcasting;
      boolean dead;
      final IntentFilter filter;
      final BroadcastReceiver receiver;

      ReceiverRecord(IntentFilter var1, BroadcastReceiver var2) {
         this.filter = var1;
         this.receiver = var2;
      }

      @Override
      public String toString() {
         StringBuilder var1 = new StringBuilder(128);
         var1.append("Receiver{");
         var1.append(this.receiver);
         var1.append(" filter=");
         var1.append(this.filter);
         if (this.dead) {
            var1.append(" DEAD");
         }

         var1.append("}");
         return var1.toString();
      }
   }
}
