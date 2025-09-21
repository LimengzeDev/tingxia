package com.google.android.gms.common.api.internal;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import android.util.Log;
import androidx.fragment.app.FragmentActivity;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.ClientSettings;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.service.Common;
import com.google.android.gms.common.util.ClientLibraryUtils;
import com.google.android.gms.signin.SignInOptions;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.Lock;

public final class zabe extends GoogleApiClient implements zabz {
   final Queue<BaseImplementation.ApiMethodImpl<?, ?>> zaa;
   zabx zab;
   final Map<Api.AnyClientKey<?>, Api.Client> zac;
   Set<Scope> zad;
   final ClientSettings zae;
   final Map<Api<?>, Boolean> zaf;
   final Api.AbstractClientBuilder<? extends com.google.android.gms.signin.zae, SignInOptions> zag;
   Set<zada> zah;
   final zadc zai;
   private final Lock zaj;
   private final com.google.android.gms.common.internal.zak zak;
   private zaca zal = null;
   private final int zam;
   private final Context zan;
   private final Looper zao;
   private volatile boolean zap;
   private long zaq;
   private long zar;
   private final zabc zas;
   private final GoogleApiAvailability zat;
   private final ListenerHolders zau;
   private final ArrayList<zat> zav;
   private Integer zaw;
   private final com.google.android.gms.common.internal.zaj zax;

   public zabe(
      Context var1,
      Lock var2,
      Looper var3,
      ClientSettings var4,
      GoogleApiAvailability var5,
      Api.AbstractClientBuilder<? extends com.google.android.gms.signin.zae, SignInOptions> var6,
      Map<Api<?>, Boolean> var7,
      List<GoogleApiClient.ConnectionCallbacks> var8,
      List<GoogleApiClient.OnConnectionFailedListener> var9,
      Map<Api.AnyClientKey<?>, Api.Client> var10,
      int var11,
      int var12,
      ArrayList<zat> var13
   ) {
      this.zaa = new LinkedList<>();
      long var14;
      if (!ClientLibraryUtils.isPackageSide()) {
         var14 = 120000L;
      } else {
         var14 = 10000L;
      }

      this.zaq = var14;
      this.zar = 5000L;
      this.zad = new HashSet<>();
      this.zau = new ListenerHolders();
      this.zaw = null;
      this.zah = null;
      zaay var16 = new zaay(this);
      this.zax = var16;
      this.zan = var1;
      this.zaj = var2;
      this.zak = new com.google.android.gms.common.internal.zak(var3, var16);
      this.zao = var3;
      this.zas = new zabc(this, var3);
      this.zat = var5;
      this.zam = var11;
      if (var11 >= 0) {
         this.zaw = var12;
      }

      this.zaf = var7;
      this.zac = var10;
      this.zav = var13;
      this.zai = new zadc();

      for (GoogleApiClient.ConnectionCallbacks var19 : var8) {
         this.zak.zaf(var19);
      }

      for (GoogleApiClient.OnConnectionFailedListener var18 : var9) {
         this.zak.zag(var18);
      }

      this.zae = var4;
      this.zag = var6;
   }

   public static int zad(Iterable<Api.Client> var0, boolean var1) {
      Iterator var4 = var0.iterator();
      boolean var3 = false;
      boolean var2 = false;

      while (var4.hasNext()) {
         Api.Client var5 = (Api.Client)var4.next();
         var3 |= var5.requiresSignIn();
         var2 |= var5.providesSignIn();
      }

      if (var3) {
         return var2 && var1 ? 2 : 1;
      } else {
         return 3;
      }
   }

   static String zag(int var0) {
      if (var0 != 1) {
         if (var0 != 2) {
            return var0 != 3 ? "UNKNOWN" : "SIGN_IN_MODE_NONE";
         } else {
            return "SIGN_IN_MODE_OPTIONAL";
         }
      } else {
         return "SIGN_IN_MODE_REQUIRED";
      }
   }

   private final void zal(int var1) {
      Integer var4 = this.zaw;
      if (var4 == null) {
         this.zaw = var1;
      } else if (var4 != var1) {
         String var10 = zag(var1);
         String var6 = zag(this.zaw);
         StringBuilder var9 = new StringBuilder(var10.length() + 51 + var6.length());
         var9.append("Cannot use sign-in mode: ");
         var9.append(var10);
         var9.append(". Mode was already set to ");
         var9.append(var6);
         throw new IllegalStateException(var9.toString());
      }

      if (this.zal == null) {
         Iterator var8 = this.zac.values().iterator();
         boolean var2 = false;
         boolean var7 = false;

         while (var8.hasNext()) {
            Api.Client var5 = (Api.Client)var8.next();
            var2 |= var5.requiresSignIn();
            var7 |= var5.providesSignIn();
         }

         int var3 = this.zaw;
         if (var3 != 1) {
            if (var3 == 2 && var2) {
               this.zal = zaaa.zag(this.zan, this, this.zaj, this.zao, this.zat, this.zac, this.zae, this.zaf, this.zag, this.zav);
               return;
            }
         } else {
            if (!var2) {
               throw new IllegalStateException(
                  "SIGN_IN_MODE_REQUIRED cannot be used on a GoogleApiClient that does not contain any authenticated APIs. Use connect() instead."
               );
            }

            if (var7) {
               throw new IllegalStateException("Cannot use SIGN_IN_MODE_REQUIRED with GOOGLE_SIGN_IN_API. Use connect(SIGN_IN_MODE_OPTIONAL) instead.");
            }
         }

         this.zal = new zabi(this.zan, this, this.zaj, this.zao, this.zat, this.zac, this.zae, this.zaf, this.zag, this.zav, this);
      }
   }

   private final void zam(GoogleApiClient var1, StatusPendingResult var2, boolean var3) {
      Common.zaa.zaa(var1).setResultCallback(new zabb(this, var2, var3, var1));
   }

   private final void zan() {
      this.zak.zab();
      Preconditions.checkNotNull(this.zal).zaq();
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public final ConnectionResult blockingConnect() {
      Looper var3 = Looper.myLooper();
      Looper var4 = Looper.getMainLooper();
      boolean var2 = true;
      boolean var1;
      if (var3 != var4) {
         var1 = true;
      } else {
         var1 = false;
      }

      Preconditions.checkState(var1, "blockingConnect must not be called on the UI thread");
      this.zaj.lock();

      Throwable var10000;
      label368: {
         label369: {
            label370: {
               label361: {
                  label360: {
                     try {
                        if (this.zam < 0) {
                           break label370;
                        }

                        if (this.zaw != null) {
                           break label360;
                        }
                     } catch (Throwable var60) {
                        var10000 = var60;
                        boolean var10001 = false;
                        break label368;
                     }

                     var1 = false;
                     break label361;
                  }

                  var1 = var2;
               }

               try {
                  Preconditions.checkState(var1, "Sign-in mode should have been set explicitly by auto-manage.");
                  break label369;
               } catch (Throwable var57) {
                  var10000 = var57;
                  boolean var66 = false;
                  break label368;
               }
            }

            try {
               var62 = this.zaw;
            } catch (Throwable var58) {
               var10000 = var58;
               boolean var67 = false;
               break label368;
            }

            if (var62 == null) {
               try {
                  this.zaw = zad(this.zac.values(), false);
               } catch (Throwable var56) {
                  var10000 = var56;
                  boolean var70 = false;
                  break label368;
               }
            } else {
               label371: {
                  try {
                     if (var62 != 2) {
                        break label371;
                     }
                  } catch (Throwable var59) {
                     var10000 = var59;
                     boolean var68 = false;
                     break label368;
                  }

                  try {
                     IllegalStateException var63 = new IllegalStateException(
                        "Cannot call blockingConnect() when sign-in mode is set to SIGN_IN_MODE_OPTIONAL. Call connect(SIGN_IN_MODE_OPTIONAL) instead."
                     );
                     throw var63;
                  } catch (Throwable var55) {
                     var10000 = var55;
                     boolean var69 = false;
                     break label368;
                  }
               }
            }
         }

         try {
            this.zal(Preconditions.checkNotNull(this.zaw));
            this.zak.zab();
            var65 = Preconditions.checkNotNull(this.zal).zab();
         } catch (Throwable var54) {
            var10000 = var54;
            boolean var71 = false;
            break label368;
         }

         this.zaj.unlock();
         return var65;
      }

      Throwable var64 = var10000;
      this.zaj.unlock();
      throw var64;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public final ConnectionResult blockingConnect(long var1, TimeUnit var3) {
      boolean var4;
      if (Looper.myLooper() != Looper.getMainLooper()) {
         var4 = true;
      } else {
         var4 = false;
      }

      Preconditions.checkState(var4, "blockingConnect must not be called on the UI thread");
      Preconditions.checkNotNull(var3, "TimeUnit must not be null");
      this.zaj.lock();

      Throwable var10000;
      label200: {
         Integer var5;
         try {
            var5 = this.zaw;
         } catch (Throwable var35) {
            var10000 = var35;
            boolean var10001 = false;
            break label200;
         }

         if (var5 == null) {
            try {
               this.zaw = zad(this.zac.values(), false);
            } catch (Throwable var33) {
               var10000 = var33;
               boolean var41 = false;
               break label200;
            }
         } else {
            label199: {
               try {
                  if (var5 != 2) {
                     break label199;
                  }
               } catch (Throwable var34) {
                  var10000 = var34;
                  boolean var39 = false;
                  break label200;
               }

               try {
                  IllegalStateException var36 = new IllegalStateException(
                     "Cannot call blockingConnect() when sign-in mode is set to SIGN_IN_MODE_OPTIONAL. Call connect(SIGN_IN_MODE_OPTIONAL) instead."
                  );
                  throw var36;
               } catch (Throwable var32) {
                  var10000 = var32;
                  boolean var40 = false;
                  break label200;
               }
            }
         }

         try {
            this.zal(Preconditions.checkNotNull(this.zaw));
            this.zak.zab();
            var38 = Preconditions.checkNotNull(this.zal).zac(var1, var3);
         } catch (Throwable var31) {
            var10000 = var31;
            boolean var42 = false;
            break label200;
         }

         this.zaj.unlock();
         return var38;
      }

      Throwable var37 = var10000;
      this.zaj.unlock();
      throw var37;
   }

   @Override
   public final PendingResult<Status> clearDefaultAccountAndReconnect() {
      Preconditions.checkState(this.isConnected(), "GoogleApiClient is not connected yet.");
      Integer var3 = this.zaw;
      boolean var2 = true;
      boolean var1 = var2;
      if (var3 != null) {
         if (var3 != 2) {
            var1 = var2;
         } else {
            var1 = false;
         }
      }

      Preconditions.checkState(var1, "Cannot use clearDefaultAccountAndReconnect with GOOGLE_SIGN_IN_API");
      StatusPendingResult var8 = new StatusPendingResult(this);
      if (this.zac.containsKey(Common.CLIENT_KEY)) {
         this.zam(this, var8, false);
      } else {
         AtomicReference var4 = new AtomicReference();
         zaaz var7 = new zaaz(this, var4, var8);
         zaba var5 = new zaba(this, var8);
         GoogleApiClient.Builder var6 = new GoogleApiClient.Builder(this.zan);
         var6.addApi(Common.API);
         var6.addConnectionCallbacks(var7);
         var6.addOnConnectionFailedListener(var5);
         var6.setHandler(this.zas);
         GoogleApiClient var9 = var6.build();
         var4.set(var9);
         var9.connect();
      }

      return var8;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public final void connect() {
      this.zaj.lock();

      Throwable var10000;
      label682: {
         int var1;
         try {
            var1 = this.zam;
         } catch (Throwable var128) {
            var10000 = var128;
            boolean var10001 = false;
            break label682;
         }

         byte var2 = 2;
         boolean var4 = false;
         if (var1 >= 0) {
            boolean var3;
            label660: {
               label659: {
                  try {
                     if (this.zaw != null) {
                        break label659;
                     }
                  } catch (Throwable var126) {
                     var10000 = var126;
                     boolean var138 = false;
                     break label682;
                  }

                  var3 = false;
                  break label660;
               }

               var3 = true;
            }

            try {
               Preconditions.checkState(var3, "Sign-in mode should have been set explicitly by auto-manage.");
            } catch (Throwable var124) {
               var10000 = var124;
               boolean var139 = false;
               break label682;
            }
         } else {
            Integer var5;
            try {
               var5 = this.zaw;
            } catch (Throwable var125) {
               var10000 = var125;
               boolean var134 = false;
               break label682;
            }

            if (var5 == null) {
               try {
                  this.zaw = zad(this.zac.values(), false);
               } catch (Throwable var123) {
                  var10000 = var123;
                  boolean var137 = false;
                  break label682;
               }
            } else {
               label681: {
                  try {
                     if (var5 != 2) {
                        break label681;
                     }
                  } catch (Throwable var127) {
                     var10000 = var127;
                     boolean var135 = false;
                     break label682;
                  }

                  try {
                     IllegalStateException var131 = new IllegalStateException(
                        "Cannot call connect() when SignInMode is set to SIGN_IN_MODE_OPTIONAL. Call connect(SIGN_IN_MODE_OPTIONAL) instead."
                     );
                     throw var131;
                  } catch (Throwable var122) {
                     var10000 = var122;
                     boolean var136 = false;
                     break label682;
                  }
               }
            }
         }

         try {
            var1 = Preconditions.checkNotNull(this.zaw);
            this.zaj.lock();
         } catch (Throwable var121) {
            var10000 = var121;
            boolean var140 = false;
            break label682;
         }

         boolean var130;
         label637: {
            if (var1 != 3 && var1 != 1) {
               if (var1 != 2) {
                  var130 = var4;
                  break label637;
               }

               var1 = var2;
            }

            var130 = true;
         }

         try {
            StringBuilder var133 = new StringBuilder(33);
            var133.append("Illegal sign-in mode: ");
            var133.append(var1);
            Preconditions.checkArgument(var130, var133.toString());
            this.zal(var1);
            this.zan();
         } finally {
            try {
               this.zaj.unlock();
            } catch (Throwable var119) {
               var10000 = var119;
               boolean var141 = false;
               break label682;
            }
         }

         this.zaj.unlock();
         return;
      }

      Throwable var132 = var10000;
      this.zaj.unlock();
      throw var132;
   }

   @Override
   public final void connect(int var1) {
      this.zaj.lock();
      boolean var4 = true;
      boolean var3 = var4;
      int var2 = var1;
      if (var1 != 3) {
         var3 = var4;
         var2 = var1;
         if (var1 != 1) {
            if (var1 == 2) {
               var2 = 2;
               var3 = var4;
            } else {
               var3 = false;
               var2 = var1;
            }
         }
      }

      try {
         StringBuilder var5 = new StringBuilder(33);
         var5.append("Illegal sign-in mode: ");
         var5.append(var2);
         Preconditions.checkArgument(var3, var5.toString());
         this.zal(var2);
         this.zan();
      } finally {
         this.zaj.unlock();
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public final void disconnect() {
      this.zaj.lock();

      Lock var48;
      label262: {
         Throwable var10000;
         label266: {
            try {
               this.zai.zab();
               var1 = this.zal;
            } catch (Throwable var44) {
               var10000 = var44;
               boolean var10001 = false;
               break label266;
            }

            if (var1 != null) {
               try {
                  var1.zar();
               } catch (Throwable var43) {
                  var10000 = var43;
                  boolean var49 = false;
                  break label266;
               }
            }

            try {
               this.zau.zab();
               var45 = this.zaa.iterator();
            } catch (Throwable var41) {
               var10000 = var41;
               boolean var50 = false;
               break label266;
            }

            while (true) {
               try {
                  if (!var45.hasNext()) {
                     break;
                  }

                  BaseImplementation.ApiMethodImpl var2 = (BaseImplementation.ApiMethodImpl)var45.next();
                  var2.zan(null);
                  var2.cancel();
               } catch (Throwable var42) {
                  var10000 = var42;
                  boolean var51 = false;
                  break label266;
               }
            }

            try {
               this.zaa.clear();
               var46 = this.zal;
            } catch (Throwable var40) {
               var10000 = var40;
               boolean var52 = false;
               break label266;
            }

            if (var46 == null) {
               var48 = this.zaj;
               break label262;
            }

            try {
               this.zak();
               this.zak.zaa();
            } catch (Throwable var39) {
               var10000 = var39;
               boolean var53 = false;
               break label266;
            }

            var48 = this.zaj;
            break label262;
         }

         Throwable var47 = var10000;
         this.zaj.unlock();
         throw var47;
      }

      var48.unlock();
   }

   @Override
   public final void dump(String var1, FileDescriptor var2, PrintWriter var3, String[] var4) {
      var3.append(var1).append("mContext=").println(this.zan);
      var3.append(var1).append("mResuming=").print(this.zap);
      var3.append(" mWorkQueue.size()=").print(this.zaa.size());
      zadc var5 = this.zai;
      var3.append(" mUnconsumedApiCalls.size()=").println(var5.zab.size());
      zaca var6 = this.zal;
      if (var6 != null) {
         var6.zas(var1, var2, var3, var4);
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public final <A extends Api.AnyClient, R extends Result, T extends BaseImplementation.ApiMethodImpl<R, A>> T enqueue(T var1) {
      Api var3 = var1.getApi();
      boolean var2 = this.zac.containsKey(var1.getClientKey());
      String var18;
      if (var3 != null) {
         var18 = var3.zad();
      } else {
         var18 = "the API";
      }

      StringBuilder var4 = new StringBuilder(String.valueOf(var18).length() + 65);
      var4.append("GoogleApiClient is not configured to use ");
      var4.append(var18);
      var4.append(" required for this call.");
      Preconditions.checkArgument(var2, var4.toString());
      this.zaj.lock();

      label96: {
         Throwable var10000;
         label95: {
            try {
               var19 = this.zal;
            } catch (Throwable var16) {
               var10000 = var16;
               boolean var10001 = false;
               break label95;
            }

            if (var19 == null) {
               label88: {
                  try {
                     this.zaa.add(var1);
                  } catch (Throwable var14) {
                     var10000 = var14;
                     boolean var21 = false;
                     break label88;
                  }

                  var20 = this.zaj;
               }
            } else {
               label91: {
                  try {
                     var1 = var19.zae(var1);
                  } catch (Throwable var15) {
                     var10000 = var15;
                     boolean var22 = false;
                     break label91;
                  }

                  var20 = this.zaj;
               }
            }
            break label96;
         }

         Throwable var17 = var10000;
         this.zaj.unlock();
         throw var17;
      }

      var20.unlock();
      return (T)var1;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public final <A extends Api.AnyClient, T extends BaseImplementation.ApiMethodImpl<? extends Result, A>> T execute(T var1) {
      Api var3 = var1.getApi();
      boolean var2 = this.zac.containsKey(var1.getClientKey());
      String var37;
      if (var3 != null) {
         var37 = var3.zad();
      } else {
         var37 = "the API";
      }

      StringBuilder var4 = new StringBuilder(String.valueOf(var37).length() + 65);
      var4.append("GoogleApiClient is not configured to use ");
      var4.append(var37);
      var4.append(" required for this call.");
      Preconditions.checkArgument(var2, var4.toString());
      this.zaj.lock();

      Throwable var10000;
      label240: {
         try {
            var38 = this.zal;
         } catch (Throwable var34) {
            var10000 = var34;
            boolean var10001 = false;
            break label240;
         }

         label237:
         if (var38 != null) {
            label244: {
               label232: {
                  try {
                     if (!this.zap) {
                        break label232;
                     }

                     this.zaa.add(var1);
                  } catch (Throwable var32) {
                     var10000 = var32;
                     boolean var41 = false;
                     break label237;
                  }

                  while (true) {
                     try {
                        if (!this.zaa.isEmpty()) {
                           BaseImplementation.ApiMethodImpl var40 = this.zaa.remove();
                           this.zai.zaa(var40);
                           var40.setFailedResult(Status.RESULT_INTERNAL_ERROR);
                           continue;
                        }
                     } catch (Throwable var31) {
                        var10000 = var31;
                        boolean var42 = false;
                        break label237;
                     }

                     var39 = this.zaj;
                     break label244;
                  }
               }

               try {
                  var1 = var38.zaf(var1);
               } catch (Throwable var30) {
                  var10000 = var30;
                  boolean var43 = false;
                  break label237;
               }

               var39 = this.zaj;
            }

            var39.unlock();
            return (T)var1;
         } else {
            label236:
            try {
               IllegalStateException var36 = new IllegalStateException("GoogleApiClient is not connected yet.");
               throw var36;
            } catch (Throwable var33) {
               var10000 = var33;
               boolean var44 = false;
               break label236;
            }
         }
      }

      Throwable var35 = var10000;
      this.zaj.unlock();
      throw var35;
   }

   @Override
   public final <C extends Api.Client> C getClient(Api.AnyClientKey<C> var1) {
      Api.Client var2 = this.zac.get(var1);
      Preconditions.checkNotNull(var2, "Appropriate Api was not requested.");
      return (C)var2;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public final ConnectionResult getConnectionResult(Api<?> var1) {
      this.zaj.lock();

      Throwable var10000;
      label340: {
         label346: {
            try {
               if (!this.isConnected() && !this.zap) {
                  break label346;
               }
            } catch (Throwable var44) {
               var10000 = var44;
               boolean var10001 = false;
               break label340;
            }

            ConnectionResult var49;
            label329: {
               try {
                  if (this.zac.containsKey(var1.zab())) {
                     var49 = Preconditions.checkNotNull(this.zal).zad(var1);
                     break label329;
                  }
               } catch (Throwable var43) {
                  var10000 = var43;
                  boolean var52 = false;
                  break label340;
               }

               try {
                  IllegalArgumentException var2 = new IllegalArgumentException(String.valueOf(var1.zad()).concat(" was never registered with GoogleApiClient"));
                  throw var2;
               } catch (Throwable var42) {
                  var10000 = var42;
                  boolean var53 = false;
                  break label340;
               }
            }

            if (var49 != null) {
               this.zaj.unlock();
               return var49;
            }

            label318: {
               label345: {
                  try {
                     if (this.zap) {
                        var49 = ConnectionResult.RESULT_SUCCESS;
                        break label345;
                     }
                  } catch (Throwable var41) {
                     var10000 = var41;
                     boolean var54 = false;
                     break label340;
                  }

                  try {
                     Log.w("GoogleApiClientImpl", this.zaf());
                     String var45 = String.valueOf(var1.zad())
                        .concat(" requested in getConnectionResult is not connected but is not present in the failed  connections map");
                     Exception var50 = new Exception();
                     Log.wtf("GoogleApiClientImpl", var45, var50);
                     var49 = new ConnectionResult(8, null);
                  } catch (Throwable var40) {
                     var10000 = var40;
                     boolean var55 = false;
                     break label340;
                  }

                  var46 = this.zaj;
                  break label318;
               }

               var46 = this.zaj;
            }

            var46.unlock();
            return var49;
         }

         label307:
         try {
            IllegalStateException var48 = new IllegalStateException("Cannot invoke getConnectionResult unless GoogleApiClient is connected");
            throw var48;
         } catch (Throwable var39) {
            var10000 = var39;
            boolean var56 = false;
            break label307;
         }
      }

      Throwable var47 = var10000;
      this.zaj.unlock();
      throw var47;
   }

   @Override
   public final Context getContext() {
      return this.zan;
   }

   @Override
   public final Looper getLooper() {
      return this.zao;
   }

   @Override
   public final boolean hasApi(Api<?> var1) {
      return this.zac.containsKey(var1.zab());
   }

   @Override
   public final boolean hasConnectedApi(Api<?> var1) {
      if (!this.isConnected()) {
         return false;
      } else {
         Api.Client var2 = this.zac.get(var1.zab());
         return var2 != null && var2.isConnected();
      }
   }

   @Override
   public final boolean isConnected() {
      zaca var1 = this.zal;
      return var1 != null && var1.zaw();
   }

   @Override
   public final boolean isConnecting() {
      zaca var1 = this.zal;
      return var1 != null && var1.zax();
   }

   @Override
   public final boolean isConnectionCallbacksRegistered(GoogleApiClient.ConnectionCallbacks var1) {
      return this.zak.zaj(var1);
   }

   @Override
   public final boolean isConnectionFailedListenerRegistered(GoogleApiClient.OnConnectionFailedListener var1) {
      return this.zak.zak(var1);
   }

   @Override
   public final boolean maybeSignIn(SignInConnectionListener var1) {
      zaca var2 = this.zal;
      return var2 != null && var2.zay(var1);
   }

   @Override
   public final void maybeSignOut() {
      zaca var1 = this.zal;
      if (var1 != null) {
         var1.zau();
      }
   }

   @Override
   public final void reconnect() {
      this.disconnect();
      this.connect();
   }

   @Override
   public final void registerConnectionCallbacks(GoogleApiClient.ConnectionCallbacks var1) {
      this.zak.zaf(var1);
   }

   @Override
   public final void registerConnectionFailedListener(GoogleApiClient.OnConnectionFailedListener var1) {
      this.zak.zag(var1);
   }

   @Override
   public final <L> ListenerHolder<L> registerListener(L var1) {
      this.zaj.lock();

      try {
         var1 = this.zau.zaa(var1, this.zao, "NO_TYPE");
      } finally {
         this.zaj.unlock();
      }

      return var1;
   }

   @Override
   public final void stopAutoManage(FragmentActivity var1) {
      LifecycleActivity var2 = new LifecycleActivity(var1);
      if (this.zam >= 0) {
         com.google.android.gms.common.api.internal.zak.zaa(var2).zae(this.zam);
      } else {
         throw new IllegalStateException("Called stopAutoManage but automatic lifecycle management is not enabled.");
      }
   }

   @Override
   public final void unregisterConnectionCallbacks(GoogleApiClient.ConnectionCallbacks var1) {
      this.zak.zah(var1);
   }

   @Override
   public final void unregisterConnectionFailedListener(GoogleApiClient.OnConnectionFailedListener var1) {
      this.zak.zai(var1);
   }

   @Override
   public final void zaa(ConnectionResult var1) {
      if (!this.zat.isPlayServicesPossiblyUpdating(this.zan, var1.getErrorCode())) {
         this.zak();
      }

      if (!this.zap) {
         this.zak.zac(var1);
         this.zak.zaa();
      }
   }

   @Override
   public final void zab(Bundle var1) {
      while (!this.zaa.isEmpty()) {
         this.execute(this.zaa.remove());
      }

      this.zak.zad(var1);
   }

   @Override
   public final void zac(int var1, boolean var2) {
      int var3 = var1;
      if (var1 == 1) {
         if (!var2 && !this.zap) {
            this.zap = true;
            if (this.zab == null && !ClientLibraryUtils.isPackageSide()) {
               try {
                  GoogleApiAvailability var6 = this.zat;
                  Context var7 = this.zan.getApplicationContext();
                  zabd var5 = new zabd(this);
                  this.zab = var6.zac(var7, var5);
               } catch (SecurityException var8) {
               }
            }

            zabc var10 = this.zas;
            var10.sendMessageDelayed(var10.obtainMessage(1), this.zaq);
            var10 = this.zas;
            var10.sendMessageDelayed(var10.obtainMessage(2), this.zar);
         }

         var3 = 1;
      }

      Set var12 = this.zai.zab;
      var1 = 0;
      BasePendingResult[] var13 = var12.toArray(new BasePendingResult[0]);

      for (int var4 = var13.length; var1 < var4; var1++) {
         var13[var1].forceFailureUnlessReady(zadc.zaa);
      }

      this.zak.zae(var3);
      this.zak.zaa();
      if (var3 == 2) {
         this.zan();
      }
   }

   final String zaf() {
      StringWriter var1 = new StringWriter();
      this.dump("", null, new PrintWriter(var1), null);
      return var1.toString();
   }

   final boolean zak() {
      if (!this.zap) {
         return false;
      } else {
         this.zap = false;
         this.zas.removeMessages(2);
         this.zas.removeMessages(1);
         zabx var1 = this.zab;
         if (var1 != null) {
            var1.zab();
            this.zab = null;
         }

         return true;
      }
   }

   @Override
   public final void zao(zada var1) {
      this.zaj.lock();

      try {
         if (this.zah == null) {
            HashSet var2 = new HashSet();
            this.zah = var2;
         }

         this.zah.add(var1);
      } finally {
         this.zaj.unlock();
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public final void zap(zada var1) {
      this.zaj.lock();

      label688: {
         Throwable var10000;
         label692: {
            Set var3;
            try {
               var3 = this.zah;
            } catch (Throwable var134) {
               var10000 = var134;
               boolean var10001 = false;
               break label692;
            }

            if (var3 == null) {
               label651:
               try {
                  Exception var141 = new Exception();
                  Log.wtf("GoogleApiClientImpl", "Attempted to remove pending transform when no transforms are registered.", var141);
               } catch (Throwable var126) {
                  var10000 = var126;
                  boolean var152 = false;
                  break label651;
               }
            } else {
               label695: {
                  try {
                     if (!var3.remove(var1)) {
                        Exception var139 = new Exception();
                        Log.wtf("GoogleApiClientImpl", "Failed to remove pending transform - this may lead to memory leaks!", var139);
                        break label688;
                     }
                  } catch (Throwable var135) {
                     var10000 = var135;
                     boolean var143 = false;
                     break label695;
                  }

                  try {
                     this.zaj.lock();
                  } catch (Throwable var133) {
                     var10000 = var133;
                     boolean var144 = false;
                     break label695;
                  }

                  label693: {
                     label694: {
                        try {
                           var136 = this.zah;
                        } catch (Throwable var132) {
                           var10000 = var132;
                           boolean var145 = false;
                           break label694;
                        }

                        if (var136 == null) {
                           try {
                              this.zaj.unlock();
                              break label693;
                           } catch (Throwable var130) {
                              var10000 = var130;
                              boolean var149 = false;
                              break label695;
                           }
                        }

                        boolean var2;
                        try {
                           var2 = var136.isEmpty();
                        } catch (Throwable var131) {
                           var10000 = var131;
                           boolean var146 = false;
                           break label694;
                        }

                        try {
                           this.zaj.unlock();
                        } catch (Throwable var129) {
                           var10000 = var129;
                           boolean var148 = false;
                           break label695;
                        }

                        if (var2 ^ true) {
                           break label688;
                        }
                        break label693;
                     }

                     Throwable var137 = var10000;

                     try {
                        this.zaj.unlock();
                        throw var137;
                     } catch (Throwable var125) {
                        var10000 = var125;
                        boolean var147 = false;
                        break label695;
                     }
                  }

                  try {
                     var138 = this.zal;
                  } catch (Throwable var128) {
                     var10000 = var128;
                     boolean var150 = false;
                     break label695;
                  }

                  if (var138 == null) {
                     break label688;
                  }

                  label653:
                  try {
                     var138.zat();
                  } catch (Throwable var127) {
                     var10000 = var127;
                     boolean var151 = false;
                     break label653;
                  }
               }
            }
            break label688;
         }

         Throwable var140 = var10000;
         this.zaj.unlock();
         throw var140;
      }

      this.zaj.unlock();
   }
}
