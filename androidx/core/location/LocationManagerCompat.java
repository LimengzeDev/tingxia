package androidx.core.location;

import android.content.Context;
import android.location.GnssStatus;
import android.location.GpsStatus;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.location.LocationRequest;
import android.location.GnssStatus.Callback;
import android.location.GpsStatus.Listener;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.os.Build.VERSION;
import android.provider.Settings.Secure;
import android.text.TextUtils;
import androidx.collection.SimpleArrayMap;
import androidx.core.os.CancellationSignal;
import androidx.core.os.ExecutorCompat;
import androidx.core.util.Consumer;
import androidx.core.util.ObjectsCompat;
import androidx.core.util.Preconditions;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.WeakHashMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.FutureTask;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public final class LocationManagerCompat {
   private static final long GET_CURRENT_LOCATION_TIMEOUT_MS = 30000L;
   private static final long MAX_CURRENT_LOCATION_AGE_MS = 10000L;
   private static final long PRE_N_LOOPER_TIMEOUT_S = 5L;
   private static Field sContextField;
   static final WeakHashMap<LocationListener, List<WeakReference<LocationManagerCompat.LocationListenerTransport>>> sLocationListeners = new WeakHashMap<>();
   private static Method sRequestLocationUpdatesExecutorMethod;
   private static Method sRequestLocationUpdatesLooperMethod;

   private LocationManagerCompat() {
   }

   public static void getCurrentLocation(LocationManager var0, String var1, CancellationSignal var2, Executor var3, Consumer<Location> var4) {
      if (VERSION.SDK_INT >= 30) {
         LocationManagerCompat.Api30Impl.getCurrentLocation(var0, var1, var2, var3, var4);
      } else {
         if (var2 != null) {
            var2.throwIfCanceled();
         }

         Location var5 = var0.getLastKnownLocation(var1);
         if (var5 != null && SystemClock.elapsedRealtime() - LocationCompat.getElapsedRealtimeMillis(var5) < 10000L) {
            var3.execute(new LocationManagerCompat$$ExternalSyntheticLambda0(var4, var5));
         } else {
            LocationManagerCompat.CancellableLocationListener var6 = new LocationManagerCompat.CancellableLocationListener(var0, var3, var4);
            var0.requestLocationUpdates(var1, 0L, 0.0F, var6, Looper.getMainLooper());
            if (var2 != null) {
               var2.setOnCancelListener(new CancellationSignal.OnCancelListener(var6) {
                  final LocationManagerCompat.CancellableLocationListener val$listener;

                  {
                     this.val$listener = var1;
                  }

                  @Override
                  public void onCancel() {
                     this.val$listener.cancel();
                  }
               });
            }

            var6.startTimeout(30000L);
         }
      }
   }

   public static String getGnssHardwareModelName(LocationManager var0) {
      return VERSION.SDK_INT >= 28 ? LocationManagerCompat.Api28Impl.getGnssHardwareModelName(var0) : null;
   }

   public static int getGnssYearOfHardware(LocationManager var0) {
      return VERSION.SDK_INT >= 28 ? LocationManagerCompat.Api28Impl.getGnssYearOfHardware(var0) : 0;
   }

   public static boolean hasProvider(LocationManager var0, String var1) {
      if (VERSION.SDK_INT >= 31) {
         return LocationManagerCompat.Api31Impl.hasProvider(var0, var1);
      } else {
         boolean var3 = var0.getAllProviders().contains(var1);
         boolean var2 = true;
         if (var3) {
            return true;
         } else {
            try {
               var5 = var0.getProvider(var1);
            } catch (SecurityException var4) {
               return false;
            }

            if (var5 == null) {
               var2 = false;
            }

            return var2;
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public static boolean isLocationEnabled(LocationManager var0) {
      if (VERSION.SDK_INT >= 28) {
         return LocationManagerCompat.Api28Impl.isLocationEnabled(var0);
      } else {
         int var1 = VERSION.SDK_INT;
         boolean var3 = false;
         boolean var2 = false;
         if (var1 <= 19) {
            try {
               if (sContextField == null) {
                  Field var4 = LocationManager.class.getDeclaredField("mContext");
                  sContextField = var4;
                  var4.setAccessible(true);
               }
            } catch (SecurityException | NoSuchFieldException | IllegalAccessException | ClassCastException var9) {
               boolean var10001 = false;
               return !var0.isProviderEnabled("network") && !var0.isProviderEnabled("gps") ? var3 : true;
            }

            Context var12;
            try {
               var12 = (Context)sContextField.get(var0);
            } catch (SecurityException | NoSuchFieldException | IllegalAccessException | ClassCastException var8) {
               boolean var13 = false;
               return !var0.isProviderEnabled("network") && !var0.isProviderEnabled("gps") ? var3 : true;
            }

            if (var12 != null) {
               label79: {
                  try {
                     if (VERSION.SDK_INT != 19) {
                        break label79;
                     }
                  } catch (SecurityException | NoSuchFieldException | IllegalAccessException | ClassCastException var7) {
                     boolean var14 = false;
                     return !var0.isProviderEnabled("network") && !var0.isProviderEnabled("gps") ? var3 : true;
                  }

                  try {
                     if (Secure.getInt(var12.getContentResolver(), "location_mode", 0) == 0) {
                        return var2;
                     }
                  } catch (SecurityException | NoSuchFieldException | IllegalAccessException | ClassCastException var6) {
                     boolean var15 = false;
                     return !var0.isProviderEnabled("network") && !var0.isProviderEnabled("gps") ? var3 : true;
                  }

                  return true;
               }

               try {
                  var2 = TextUtils.isEmpty(Secure.getString(var12.getContentResolver(), "location_providers_allowed"));
               } catch (SecurityException | NoSuchFieldException | IllegalAccessException | ClassCastException var5) {
                  boolean var16 = false;
                  return !var0.isProviderEnabled("network") && !var0.isProviderEnabled("gps") ? var3 : true;
               }

               return var2 ^ true;
            }
         }

         return !var0.isProviderEnabled("network") && !var0.isProviderEnabled("gps") ? var3 : true;
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static boolean registerGnssStatusCallback(LocationManager var0, Handler var1, Executor var2, GnssStatusCompat.Callback var3) {
      int var4 = VERSION.SDK_INT;
      boolean var7 = true;
      boolean var5 = true;
      boolean var6 = true;
      if (var4 >= 30) {
         SimpleArrayMap var2053 = LocationManagerCompat.GnssLazyLoader.sGnssStatusListeners;
         synchronized (var2053){} // $VF: monitorenter 

         Throwable var2056;
         label9179: {
            LocationManagerCompat.GnssStatusTransport var2051;
            try {
               var2051 = (LocationManagerCompat.GnssStatusTransport)LocationManagerCompat.GnssLazyLoader.sGnssStatusListeners.get(var3);
            } catch (Throwable var1991) {
               var2056 = var1991;
               boolean var2090 = false;
               break label9179;
            }

            LocationManagerCompat.GnssStatusTransport var2039 = var2051;
            if (var2051 == null) {
               try {
                  var2039 = new LocationManagerCompat.GnssStatusTransport(var3);
               } catch (Throwable var1990) {
                  var2056 = var1990;
                  boolean var2091 = false;
                  break label9179;
               }
            }

            try {
               if (var0.registerGnssStatusCallback(var2, var2039)) {
                  LocationManagerCompat.GnssLazyLoader.sGnssStatusListeners.put(var3, var2039);
                  // $VF: monitorexit
                  return true;
               }
            } catch (Throwable var1992) {
               var2056 = var1992;
               boolean var2092 = false;
               break label9179;
            }

            label9001:
            try {
               // $VF: monitorexit
               return false;
            } catch (Throwable var1989) {
               var2056 = var1989;
               boolean var2093 = false;
               break label9001;
            }
         }

         while (true) {
            Throwable var2037 = var2056;

            try {
               // $VF: monitorexit
               throw var2037;
            } catch (Throwable var1986) {
               var2056 = var1986;
               boolean var2094 = false;
               continue;
            }
         }
      } else if (VERSION.SDK_INT >= 24) {
         boolean var2048;
         if (var1 != null) {
            var2048 = true;
         } else {
            var2048 = false;
         }

         Preconditions.checkArgument(var2048);
         SimpleArrayMap var2052 = LocationManagerCompat.GnssLazyLoader.sGnssStatusListeners;
         synchronized (var2052){} // $VF: monitorenter 

         Throwable var2055;
         label9181: {
            LocationManagerCompat.PreRGnssStatusTransport var2050;
            try {
               var2050 = (LocationManagerCompat.PreRGnssStatusTransport)LocationManagerCompat.GnssLazyLoader.sGnssStatusListeners.get(var3);
            } catch (Throwable var1996) {
               var2055 = var1996;
               boolean var2084 = false;
               break label9181;
            }

            if (var2050 == null) {
               try {
                  var2050 = new LocationManagerCompat.PreRGnssStatusTransport(var3);
               } catch (Throwable var1995) {
                  var2055 = var1995;
                  boolean var2085 = false;
                  break label9181;
               }
            } else {
               try {
                  var2050.unregister();
               } catch (Throwable var1994) {
                  var2055 = var1994;
                  boolean var2086 = false;
                  break label9181;
               }
            }

            try {
               var2050.register(var2);
               if (var0.registerGnssStatusCallback(var2050, var1)) {
                  LocationManagerCompat.GnssLazyLoader.sGnssStatusListeners.put(var3, var2050);
                  // $VF: monitorexit
                  return true;
               }
            } catch (Throwable var1997) {
               var2055 = var1997;
               boolean var2087 = false;
               break label9181;
            }

            label9019:
            try {
               // $VF: monitorexit
               return false;
            } catch (Throwable var1993) {
               var2055 = var1993;
               boolean var2088 = false;
               break label9019;
            }
         }

         while (true) {
            Throwable var2036 = var2055;

            try {
               // $VF: monitorexit
               throw var2036;
            } catch (Throwable var1987) {
               var2055 = var1987;
               boolean var2089 = false;
               continue;
            }
         }
      } else {
         boolean var8;
         if (var1 != null) {
            var8 = true;
         } else {
            var8 = false;
         }

         Preconditions.checkArgument(var8);
         SimpleArrayMap var16 = LocationManagerCompat.GnssLazyLoader.sGnssStatusListeners;
         synchronized (var16){} // $VF: monitorenter 

         Throwable var10000;
         label9182: {
            LocationManagerCompat.GpsStatusTransport var15;
            try {
               var15 = (LocationManagerCompat.GpsStatusTransport)LocationManagerCompat.GnssLazyLoader.sGnssStatusListeners.get(var3);
            } catch (Throwable var2033) {
               var10000 = var2033;
               boolean var10001 = false;
               break label9182;
            }

            if (var15 == null) {
               try {
                  var15 = new LocationManagerCompat.GpsStatusTransport((LocationManager)var0, var3);
               } catch (Throwable var2032) {
                  var10000 = var2032;
                  boolean var2057 = false;
                  break label9182;
               }
            } else {
               try {
                  var15.unregister();
               } catch (Throwable var2031) {
                  var10000 = var2031;
                  boolean var2058 = false;
                  break label9182;
               }
            }

            label9183: {
               try {
                  var15.register(var2);
                  LocationManagerCompat$$ExternalSyntheticLambda1 var17 = new LocationManagerCompat$$ExternalSyntheticLambda1((LocationManager)var0, var15);
                  var2040 = new FutureTask(var17);
                  if (Looper.myLooper() == var1.getLooper()) {
                     var2040.run();
                     break label9183;
                  }
               } catch (Throwable var2030) {
                  var10000 = var2030;
                  boolean var2059 = false;
                  break label9182;
               }

               try {
                  var8 = var1.post(var2040);
               } catch (Throwable var2029) {
                  var10000 = var2029;
                  boolean var2060 = false;
                  break label9182;
               }

               if (!var8) {
                  try {
                     StringBuilder var2034 = new StringBuilder();
                     var2034.append(var1);
                     var2034.append(" is shutting down");
                     IllegalStateException var2041 = new IllegalStateException(var2034.toString());
                     throw var2041;
                  } catch (Throwable var2028) {
                     var10000 = var2028;
                     boolean var2061 = false;
                     break label9182;
                  }
               }
            }

            label9148: {
               label9184: {
                  label9185: {
                     label9186: {
                        label9144: {
                           label9187: {
                              label9188: {
                                 long var11;
                                 long var13;
                                 label9141: {
                                    try {
                                       var11 = TimeUnit.SECONDS.toNanos(5L);
                                       var13 = System.nanoTime();
                                       break label9141;
                                    } catch (ExecutionException var2025) {
                                       var0 = var2025;
                                    } catch (TimeoutException var2026) {
                                       var0 = var2026;
                                       break label9187;
                                    } finally {
                                       ;
                                    }

                                    var5 = false;
                                    break label9188;
                                 }

                                 var2044 = false;
                                 long var9 = var11;

                                 label9132: {
                                    while (true) {
                                       try {
                                          if ((Boolean)var2040.get(var9, TimeUnit.NANOSECONDS)) {
                                             LocationManagerCompat.GnssLazyLoader.sGnssStatusListeners.put(var3, var15);
                                             break label9185;
                                          }
                                          break label9186;
                                       } catch (InterruptedException var2021) {
                                          var0 = var2021;
                                       } catch (ExecutionException var2022) {
                                          var0 = var2022;
                                          break label9132;
                                       } catch (TimeoutException var2023) {
                                          var0 = var2023;
                                          break;
                                       } finally {
                                          break label9148;
                                       }

                                       var2044 = var5;

                                       label9122: {
                                          label9121: {
                                             try {
                                                try {
                                                   var9 = System.nanoTime();
                                                   break label9122;
                                                } catch (ExecutionException var2018) {
                                                   var0 = var2018;
                                                } catch (TimeoutException var2019) {
                                                   var0 = var2019;
                                                   break label9121;
                                                }
                                             } catch (Throwable var2020) {
                                                var10000 = var2020;
                                                boolean var2062 = false;
                                                break label9184;
                                             }

                                             var5 = var7;
                                             break label9188;
                                          }

                                          var5 = var6;
                                          break label9144;
                                       }

                                       var9 = var13 + var11 - var9;
                                       var2044 = true;
                                    }

                                    var5 = var2044;
                                    break label9144;
                                 }

                                 var5 = var2044;
                              }

                              var2044 = var5;

                              label9190: {
                                 try {
                                    if (var0.getCause() instanceof RuntimeException) {
                                       break label9190;
                                    }
                                 } catch (Throwable var2017) {
                                    var10000 = var2017;
                                    boolean var2070 = false;
                                    break label9184;
                                 }

                                 var2044 = var5;

                                 label9191: {
                                    try {
                                       if (var0.getCause() instanceof Error) {
                                          break label9191;
                                       }
                                    } catch (Throwable var2016) {
                                       var10000 = var2016;
                                       boolean var2071 = false;
                                       break label9184;
                                    }

                                    var2044 = var5;

                                    try {
                                       var2038 = new IllegalStateException;
                                    } catch (Throwable var2015) {
                                       var10000 = var2015;
                                       boolean var2072 = false;
                                       break label9184;
                                    }

                                    var2044 = var5;

                                    try {
                                       var2038./* $VF: Unable to resugar constructor */<init>((Throwable)var0);
                                    } catch (Throwable var2014) {
                                       var10000 = var2014;
                                       boolean var2073 = false;
                                       break label9184;
                                    }

                                    var2044 = var5;

                                    try {
                                       throw var2038;
                                    } catch (Throwable var2003) {
                                       var10000 = var2003;
                                       boolean var2074 = false;
                                       break label9184;
                                    }
                                 }

                                 var2044 = var5;

                                 try {
                                    throw (Error)var0.getCause();
                                 } catch (Throwable var2002) {
                                    var10000 = var2002;
                                    boolean var2075 = false;
                                    break label9184;
                                 }
                              }

                              var2044 = var5;

                              try {
                                 throw (RuntimeException)var0.getCause();
                              } catch (Throwable var2001) {
                                 var10000 = var2001;
                                 boolean var2076 = false;
                                 break label9184;
                              }
                           }

                           var5 = false;
                        }

                        var2044 = var5;

                        try {
                           var2043 = new IllegalStateException;
                        } catch (Throwable var2013) {
                           var10000 = var2013;
                           boolean var2063 = false;
                           break label9184;
                        }

                        var2044 = var5;

                        try {
                           var2042 = new StringBuilder;
                        } catch (Throwable var2012) {
                           var10000 = var2012;
                           boolean var2064 = false;
                           break label9184;
                        }

                        var2044 = var5;

                        try {
                           var2042./* $VF: Unable to resugar constructor */<init>();
                        } catch (Throwable var2011) {
                           var10000 = var2011;
                           boolean var2065 = false;
                           break label9184;
                        }

                        var2044 = var5;

                        try {
                           var2042.append(var1);
                        } catch (Throwable var2010) {
                           var10000 = var2010;
                           boolean var2066 = false;
                           break label9184;
                        }

                        var2044 = var5;

                        try {
                           var2042.append(
                              " appears to be blocked, please run registerGnssStatusCallback() directly on a Looper thread or ensure the main Looper is not blocked by this thread"
                           );
                        } catch (Throwable var2009) {
                           var10000 = var2009;
                           boolean var2067 = false;
                           break label9184;
                        }

                        var2044 = var5;

                        try {
                           var2043./* $VF: Unable to resugar constructor */<init>(var2042.toString(), (Throwable)var0);
                        } catch (Throwable var2008) {
                           var10000 = var2008;
                           boolean var2068 = false;
                           break label9184;
                        }

                        var2044 = var5;

                        try {
                           throw var2043;
                        } catch (Throwable var2000) {
                           var10000 = var2000;
                           boolean var2069 = false;
                           break label9184;
                        }
                     }

                     if (var2044) {
                        try {
                           Thread.currentThread().interrupt();
                        } catch (Throwable var2007) {
                           var10000 = var2007;
                           boolean var2079 = false;
                           break label9182;
                        }
                     }

                     try {
                        // $VF: monitorexit
                        return false;
                     } catch (Throwable var2006) {
                        var10000 = var2006;
                        boolean var2080 = false;
                        break label9182;
                     }
                  }

                  if (var2044) {
                     try {
                        Thread.currentThread().interrupt();
                     } catch (Throwable var2005) {
                        var10000 = var2005;
                        boolean var2081 = false;
                        break label9182;
                     }
                  }

                  try {
                     // $VF: monitorexit
                     return true;
                  } catch (Throwable var2004) {
                     var10000 = var2004;
                     boolean var2082 = false;
                     break label9182;
                  }
               }

               var0 = var10000;
            }

            if (var2044) {
               try {
                  Thread.currentThread().interrupt();
               } catch (Throwable var1999) {
                  var10000 = var1999;
                  boolean var2077 = false;
                  break label9182;
               }
            }

            label9038:
            try {
               throw var0;
            } catch (Throwable var1998) {
               var10000 = var1998;
               boolean var2078 = false;
               break label9038;
            }
         }

         while (true) {
            Throwable var2035 = var10000;

            try {
               // $VF: monitorexit
               throw var2035;
            } catch (Throwable var1988) {
               var10000 = var1988;
               boolean var2083 = false;
               continue;
            }
         }
      }
   }

   public static boolean registerGnssStatusCallback(LocationManager var0, GnssStatusCompat.Callback var1, Handler var2) {
      return VERSION.SDK_INT >= 30
         ? registerGnssStatusCallback(var0, ExecutorCompat.create(var2), var1)
         : registerGnssStatusCallback(var0, new LocationManagerCompat.InlineHandlerExecutor(var2), var1);
   }

   public static boolean registerGnssStatusCallback(LocationManager var0, Executor var1, GnssStatusCompat.Callback var2) {
      if (VERSION.SDK_INT >= 30) {
         return registerGnssStatusCallback(var0, null, var1, var2);
      } else {
         Looper var4 = Looper.myLooper();
         Looper var3 = var4;
         if (var4 == null) {
            var3 = Looper.getMainLooper();
         }

         return registerGnssStatusCallback(var0, new Handler(var3), var1, var2);
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static void removeUpdates(LocationManager var0, LocationListenerCompat var1) {
      WeakHashMap var2 = sLocationListeners;
      synchronized (var2){} // $VF: monitorenter 

      label286: {
         Throwable var10000;
         label287: {
            List var3;
            try {
               var3 = (List)var2.remove(var1);
            } catch (Throwable var46) {
               var10000 = var46;
               boolean var10001 = false;
               break label287;
            }

            if (var3 != null) {
               try {
                  var48 = var3.iterator();
               } catch (Throwable var43) {
                  var10000 = var43;
                  boolean var49 = false;
                  break label287;
               }

               while (true) {
                  LocationManagerCompat.LocationListenerTransport var4;
                  try {
                     if (!var48.hasNext()) {
                        break;
                     }

                     var4 = (LocationManagerCompat.LocationListenerTransport)((WeakReference)var48.next()).get();
                  } catch (Throwable var44) {
                     var10000 = var44;
                     boolean var50 = false;
                     break label287;
                  }

                  if (var4 != null) {
                     try {
                        if (var4.unregister()) {
                           var0.removeUpdates(var4);
                        }
                     } catch (Throwable var45) {
                        var10000 = var45;
                        boolean var51 = false;
                        break label287;
                     }
                  }
               }
            }

            label261:
            try {
               // $VF: monitorexit
               break label286;
            } catch (Throwable var42) {
               var10000 = var42;
               boolean var52 = false;
               break label261;
            }
         }

         while (true) {
            Throwable var47 = var10000;

            try {
               // $VF: monitorexit
               throw var47;
            } catch (Throwable var41) {
               var10000 = var41;
               boolean var53 = false;
               continue;
            }
         }
      }

      var0.removeUpdates(var1);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public static void requestLocationUpdates(LocationManager var0, String var1, LocationRequestCompat var2, LocationListenerCompat var3, Looper var4) {
      if (VERSION.SDK_INT >= 31) {
         LocationManagerCompat.Api31Impl.requestLocationUpdates(var0, var1, var2.toLocationRequest(), ExecutorCompat.create(new Handler(var4)), var3);
      } else {
         label39:
         if (VERSION.SDK_INT >= 19) {
            try {
               if (sRequestLocationUpdatesLooperMethod == null) {
                  Method var5 = LocationManager.class.getDeclaredMethod("requestLocationUpdates", LocationRequest.class, LocationListener.class, Looper.class);
                  sRequestLocationUpdatesLooperMethod = var5;
                  var5.setAccessible(true);
               }
            } catch (InvocationTargetException | IllegalAccessException | UnsupportedOperationException | NoSuchMethodException var8) {
               break label39;
            }

            LocationRequest var9;
            try {
               var9 = var2.toLocationRequest(var1);
            } catch (InvocationTargetException | IllegalAccessException | UnsupportedOperationException | NoSuchMethodException var7) {
               boolean var10001 = false;
               break label39;
            }

            if (var9 != null) {
               try {
                  sRequestLocationUpdatesLooperMethod.invoke(var0, var9, var3, var4);
                  return;
               } catch (InvocationTargetException | IllegalAccessException | UnsupportedOperationException | NoSuchMethodException var6) {
                  boolean var10 = false;
               }
            }
         }

         var0.requestLocationUpdates(var1, var2.getIntervalMillis(), var2.getMinUpdateDistanceMeters(), var3, var4);
      }
   }

   public static void requestLocationUpdates(
      LocationManager param0, String param1, LocationRequestCompat param2, Executor param3, LocationListenerCompat param4
   ) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic android/os/Build$VERSION.SDK_INT I
      // 003: bipush 31
      // 005: if_icmplt 015
      // 008: aload 0
      // 009: aload 1
      // 00a: aload 2
      // 00b: invokevirtual androidx/core/location/LocationRequestCompat.toLocationRequest ()Landroid/location/LocationRequest;
      // 00e: aload 3
      // 00f: aload 4
      // 011: invokestatic androidx/core/location/LocationManagerCompat$Api31Impl.requestLocationUpdates (Landroid/location/LocationManager;Ljava/lang/String;Landroid/location/LocationRequest;Ljava/util/concurrent/Executor;Landroid/location/LocationListener;)V
      // 014: return
      // 015: getstatic android/os/Build$VERSION.SDK_INT I
      // 018: bipush 30
      // 01a: if_icmplt 076
      // 01d: getstatic androidx/core/location/LocationManagerCompat.sRequestLocationUpdatesExecutorMethod Ljava/lang/reflect/Method;
      // 020: ifnonnull 04d
      // 023: ldc android/location/LocationManager
      // 025: ldc_w "requestLocationUpdates"
      // 028: bipush 3
      // 029: anewarray 181
      // 02c: dup
      // 02d: bipush 0
      // 02e: ldc_w android/location/LocationRequest
      // 031: aastore
      // 032: dup
      // 033: bipush 1
      // 034: ldc java/util/concurrent/Executor
      // 036: aastore
      // 037: dup
      // 038: bipush 2
      // 039: ldc_w android/location/LocationListener
      // 03c: aastore
      // 03d: invokevirtual java/lang/Class.getDeclaredMethod (Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;
      // 040: astore 5
      // 042: aload 5
      // 044: putstatic androidx/core/location/LocationManagerCompat.sRequestLocationUpdatesExecutorMethod Ljava/lang/reflect/Method;
      // 047: aload 5
      // 049: bipush 1
      // 04a: invokevirtual java/lang/reflect/Method.setAccessible (Z)V
      // 04d: aload 2
      // 04e: aload 1
      // 04f: invokevirtual androidx/core/location/LocationRequestCompat.toLocationRequest (Ljava/lang/String;)Landroid/location/LocationRequest;
      // 052: astore 5
      // 054: aload 5
      // 056: ifnull 076
      // 059: getstatic androidx/core/location/LocationManagerCompat.sRequestLocationUpdatesExecutorMethod Ljava/lang/reflect/Method;
      // 05c: aload 0
      // 05d: bipush 3
      // 05e: anewarray 4
      // 061: dup
      // 062: bipush 0
      // 063: aload 5
      // 065: aastore
      // 066: dup
      // 067: bipush 1
      // 068: aload 3
      // 069: aastore
      // 06a: dup
      // 06b: bipush 2
      // 06c: aload 4
      // 06e: aastore
      // 06f: invokevirtual java/lang/reflect/Method.invoke (Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
      // 072: pop
      // 073: return
      // 074: astore 5
      // 076: new androidx/core/location/LocationManagerCompat$LocationListenerTransport
      // 079: dup
      // 07a: aload 4
      // 07c: aload 3
      // 07d: invokespecial androidx/core/location/LocationManagerCompat$LocationListenerTransport.<init> (Landroidx/core/location/LocationListenerCompat;Ljava/util/concurrent/Executor;)V
      // 080: astore 3
      // 081: getstatic android/os/Build$VERSION.SDK_INT I
      // 084: bipush 19
      // 086: if_icmplt 0f8
      // 089: getstatic androidx/core/location/LocationManagerCompat.sRequestLocationUpdatesLooperMethod Ljava/lang/reflect/Method;
      // 08c: ifnonnull 0b9
      // 08f: ldc android/location/LocationManager
      // 091: ldc_w "requestLocationUpdates"
      // 094: bipush 3
      // 095: anewarray 181
      // 098: dup
      // 099: bipush 0
      // 09a: ldc_w android/location/LocationRequest
      // 09d: aastore
      // 09e: dup
      // 09f: bipush 1
      // 0a0: ldc_w android/location/LocationListener
      // 0a3: aastore
      // 0a4: dup
      // 0a5: bipush 2
      // 0a6: ldc android/os/Looper
      // 0a8: aastore
      // 0a9: invokevirtual java/lang/Class.getDeclaredMethod (Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;
      // 0ac: astore 4
      // 0ae: aload 4
      // 0b0: putstatic androidx/core/location/LocationManagerCompat.sRequestLocationUpdatesLooperMethod Ljava/lang/reflect/Method;
      // 0b3: aload 4
      // 0b5: bipush 1
      // 0b6: invokevirtual java/lang/reflect/Method.setAccessible (Z)V
      // 0b9: aload 2
      // 0ba: aload 1
      // 0bb: invokevirtual androidx/core/location/LocationRequestCompat.toLocationRequest (Ljava/lang/String;)Landroid/location/LocationRequest;
      // 0be: astore 5
      // 0c0: aload 5
      // 0c2: ifnull 0f8
      // 0c5: getstatic androidx/core/location/LocationManagerCompat.sLocationListeners Ljava/util/WeakHashMap;
      // 0c8: astore 4
      // 0ca: aload 4
      // 0cc: monitorenter
      // 0cd: getstatic androidx/core/location/LocationManagerCompat.sRequestLocationUpdatesLooperMethod Ljava/lang/reflect/Method;
      // 0d0: aload 0
      // 0d1: bipush 3
      // 0d2: anewarray 4
      // 0d5: dup
      // 0d6: bipush 0
      // 0d7: aload 5
      // 0d9: aastore
      // 0da: dup
      // 0db: bipush 1
      // 0dc: aload 3
      // 0dd: aastore
      // 0de: dup
      // 0df: bipush 2
      // 0e0: invokestatic android/os/Looper.getMainLooper ()Landroid/os/Looper;
      // 0e3: aastore
      // 0e4: invokevirtual java/lang/reflect/Method.invoke (Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
      // 0e7: pop
      // 0e8: aload 3
      // 0e9: invokevirtual androidx/core/location/LocationManagerCompat$LocationListenerTransport.register ()V
      // 0ec: aload 4
      // 0ee: monitorexit
      // 0ef: return
      // 0f0: astore 5
      // 0f2: aload 4
      // 0f4: monitorexit
      // 0f5: aload 5
      // 0f7: athrow
      // 0f8: getstatic androidx/core/location/LocationManagerCompat.sLocationListeners Ljava/util/WeakHashMap;
      // 0fb: astore 4
      // 0fd: aload 4
      // 0ff: monitorenter
      // 100: aload 0
      // 101: aload 1
      // 102: aload 2
      // 103: invokevirtual androidx/core/location/LocationRequestCompat.getIntervalMillis ()J
      // 106: aload 2
      // 107: invokevirtual androidx/core/location/LocationRequestCompat.getMinUpdateDistanceMeters ()F
      // 10a: aload 3
      // 10b: invokestatic android/os/Looper.getMainLooper ()Landroid/os/Looper;
      // 10e: invokevirtual android/location/LocationManager.requestLocationUpdates (Ljava/lang/String;JFLandroid/location/LocationListener;Landroid/os/Looper;)V
      // 111: aload 3
      // 112: invokevirtual androidx/core/location/LocationManagerCompat$LocationListenerTransport.register ()V
      // 115: aload 4
      // 117: monitorexit
      // 118: return
      // 119: astore 0
      // 11a: aload 4
      // 11c: monitorexit
      // 11d: aload 0
      // 11e: athrow
      // 11f: astore 4
      // 121: goto 0f8
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static void unregisterGnssStatusCallback(LocationManager var0, GnssStatusCompat.Callback var1) {
      if (VERSION.SDK_INT >= 30) {
         SimpleArrayMap var166 = LocationManagerCompat.GnssLazyLoader.sGnssStatusListeners;
         synchronized (var166){} // $VF: monitorenter 

         Throwable var168;
         label909: {
            try {
               var164 = (LocationManagerCompat.GnssStatusTransport)LocationManagerCompat.GnssLazyLoader.sGnssStatusListeners.remove(var1);
            } catch (Throwable var152) {
               var168 = var152;
               boolean var176 = false;
               break label909;
            }

            if (var164 != null) {
               try {
                  var0.unregisterGnssStatusCallback(var164);
               } catch (Throwable var151) {
                  var168 = var151;
                  boolean var177 = false;
                  break label909;
               }
            }

            label868:
            try {
               // $VF: monitorexit
               return;
            } catch (Throwable var150) {
               var168 = var150;
               boolean var178 = false;
               break label868;
            }
         }

         while (true) {
            Throwable var161 = var168;

            try {
               // $VF: monitorexit
               throw var161;
            } catch (Throwable var148) {
               var168 = var148;
               boolean var179 = false;
               continue;
            }
         }
      } else if (VERSION.SDK_INT >= 24) {
         SimpleArrayMap var165 = LocationManagerCompat.GnssLazyLoader.sGnssStatusListeners;
         synchronized (var165){} // $VF: monitorenter 

         Throwable var167;
         label911: {
            try {
               var163 = (LocationManagerCompat.PreRGnssStatusTransport)LocationManagerCompat.GnssLazyLoader.sGnssStatusListeners.remove(var1);
            } catch (Throwable var155) {
               var167 = var155;
               boolean var172 = false;
               break label911;
            }

            if (var163 != null) {
               try {
                  var163.unregister();
                  var0.unregisterGnssStatusCallback(var163);
               } catch (Throwable var154) {
                  var167 = var154;
                  boolean var173 = false;
                  break label911;
               }
            }

            label881:
            try {
               // $VF: monitorexit
               return;
            } catch (Throwable var153) {
               var167 = var153;
               boolean var174 = false;
               break label881;
            }
         }

         while (true) {
            Throwable var160 = var167;

            try {
               // $VF: monitorexit
               throw var160;
            } catch (Throwable var147) {
               var167 = var147;
               boolean var175 = false;
               continue;
            }
         }
      } else {
         SimpleArrayMap var2 = LocationManagerCompat.GnssLazyLoader.sGnssStatusListeners;
         synchronized (var2){} // $VF: monitorenter 

         Throwable var10000;
         label912: {
            try {
               var162 = (LocationManagerCompat.GpsStatusTransport)LocationManagerCompat.GnssLazyLoader.sGnssStatusListeners.remove(var1);
            } catch (Throwable var158) {
               var10000 = var158;
               boolean var10001 = false;
               break label912;
            }

            if (var162 != null) {
               try {
                  var162.unregister();
                  var0.removeGpsStatusListener(var162);
               } catch (Throwable var157) {
                  var10000 = var157;
                  boolean var169 = false;
                  break label912;
               }
            }

            label893:
            try {
               // $VF: monitorexit
               return;
            } catch (Throwable var156) {
               var10000 = var156;
               boolean var170 = false;
               break label893;
            }
         }

         while (true) {
            Throwable var159 = var10000;

            try {
               // $VF: monitorexit
               throw var159;
            } catch (Throwable var149) {
               var10000 = var149;
               boolean var171 = false;
               continue;
            }
         }
      }
   }

   private static class Api28Impl {
      static String getGnssHardwareModelName(LocationManager var0) {
         return var0.getGnssHardwareModelName();
      }

      static int getGnssYearOfHardware(LocationManager var0) {
         return var0.getGnssYearOfHardware();
      }

      static boolean isLocationEnabled(LocationManager var0) {
         return var0.isLocationEnabled();
      }
   }

   private static class Api30Impl {
      static void getCurrentLocation(LocationManager var0, String var1, CancellationSignal var2, Executor var3, Consumer<Location> var4) {
         android.os.CancellationSignal var5;
         if (var2 != null) {
            var5 = (android.os.CancellationSignal)var2.getCancellationSignalObject();
         } else {
            var5 = null;
         }

         Objects.requireNonNull(var4);
         var0.getCurrentLocation(var1, var5, var3, new LocationManagerCompat$Api30Impl$$ExternalSyntheticLambda0(var4));
      }
   }

   private static class Api31Impl {
      static boolean hasProvider(LocationManager var0, String var1) {
         return var0.hasProvider(var1);
      }

      static void requestLocationUpdates(LocationManager var0, String var1, LocationRequest var2, Executor var3, LocationListener var4) {
         var0.requestLocationUpdates(var1, var2, var3, var4);
      }
   }

   private static final class CancellableLocationListener implements LocationListener {
      private Consumer<Location> mConsumer;
      private final Executor mExecutor;
      private final LocationManager mLocationManager;
      private final Handler mTimeoutHandler;
      Runnable mTimeoutRunnable;
      private boolean mTriggered;

      CancellableLocationListener(LocationManager var1, Executor var2, Consumer<Location> var3) {
         this.mLocationManager = var1;
         this.mExecutor = var2;
         this.mTimeoutHandler = new Handler(Looper.getMainLooper());
         this.mConsumer = var3;
      }

      private void cleanup() {
         this.mConsumer = null;
         this.mLocationManager.removeUpdates(this);
         Runnable var1 = this.mTimeoutRunnable;
         if (var1 != null) {
            this.mTimeoutHandler.removeCallbacks(var1);
            this.mTimeoutRunnable = null;
         }
      }

      public void cancel() {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: monitorenter
         // 02: aload 0
         // 03: getfield androidx/core/location/LocationManagerCompat$CancellableLocationListener.mTriggered Z
         // 06: ifeq 0c
         // 09: aload 0
         // 0a: monitorexit
         // 0b: return
         // 0c: aload 0
         // 0d: bipush 1
         // 0e: putfield androidx/core/location/LocationManagerCompat$CancellableLocationListener.mTriggered Z
         // 11: aload 0
         // 12: monitorexit
         // 13: aload 0
         // 14: invokespecial androidx/core/location/LocationManagerCompat$CancellableLocationListener.cleanup ()V
         // 17: return
         // 18: astore 1
         // 19: aload 0
         // 1a: monitorexit
         // 1b: aload 1
         // 1c: athrow
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      // $VF: Could not inline inconsistent finally blocks
      // $VF: Could not create synchronized statement, marking monitor enters and exits
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      public void onLocationChanged(Location var1) {
         synchronized (this){} // $VF: monitorenter 

         Throwable var10000;
         label104: {
            try {
               if (this.mTriggered) {
                  // $VF: monitorexit
                  return;
               }
            } catch (Throwable var14) {
               var10000 = var14;
               boolean var10001 = false;
               break label104;
            }

            try {
               this.mTriggered = true;
               // $VF: monitorexit
            } catch (Throwable var13) {
               var10000 = var13;
               boolean var16 = false;
               break label104;
            }

            Consumer var2 = this.mConsumer;
            this.mExecutor.execute(new LocationManagerCompat$CancellableLocationListener$$ExternalSyntheticLambda0(var2, var1));
            this.cleanup();
            return;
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

      public void onProviderDisabled(String var1) {
         this.onLocationChanged((Location)null);
      }

      public void onProviderEnabled(String var1) {
      }

      public void onStatusChanged(String var1, int var2, Bundle var3) {
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      // $VF: Could not inline inconsistent finally blocks
      // $VF: Could not create synchronized statement, marking monitor enters and exits
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      public void startTimeout(long var1) {
         synchronized (this){} // $VF: monitorenter 

         Throwable var10000;
         label97: {
            try {
               if (this.mTriggered) {
                  // $VF: monitorexit
                  return;
               }
            } catch (Throwable var15) {
               var10000 = var15;
               boolean var10001 = false;
               break label97;
            }

            label91:
            try {
               Runnable var16 = new Runnable(this) {
                  final LocationManagerCompat.CancellableLocationListener this$0;

                  {
                     this.this$0 = var1;
                  }

                  @Override
                  public void run() {
                     this.this$0.mTimeoutRunnable = null;
                     this.this$0.onLocationChanged((Location)null);
                  }
               };
               this.mTimeoutRunnable = var16;
               this.mTimeoutHandler.postDelayed(var16, var1);
               // $VF: monitorexit
               return;
            } catch (Throwable var14) {
               var10000 = var14;
               boolean var17 = false;
               break label91;
            }
         }

         while (true) {
            Throwable var3 = var10000;

            try {
               // $VF: monitorexit
               throw var3;
            } catch (Throwable var13) {
               var10000 = var13;
               boolean var18 = false;
               continue;
            }
         }
      }
   }

   private static class GnssLazyLoader {
      static final SimpleArrayMap<Object, Object> sGnssStatusListeners = new SimpleArrayMap<>();
   }

   private static class GnssStatusTransport extends Callback {
      final GnssStatusCompat.Callback mCallback;

      GnssStatusTransport(GnssStatusCompat.Callback var1) {
         boolean var2;
         if (var1 != null) {
            var2 = true;
         } else {
            var2 = false;
         }

         Preconditions.checkArgument(var2, "invalid null callback");
         this.mCallback = var1;
      }

      public void onFirstFix(int var1) {
         this.mCallback.onFirstFix(var1);
      }

      public void onSatelliteStatusChanged(GnssStatus var1) {
         this.mCallback.onSatelliteStatusChanged(GnssStatusCompat.wrap(var1));
      }

      public void onStarted() {
         this.mCallback.onStarted();
      }

      public void onStopped() {
         this.mCallback.onStopped();
      }
   }

   private static class GpsStatusTransport implements Listener {
      final GnssStatusCompat.Callback mCallback;
      volatile Executor mExecutor;
      private final LocationManager mLocationManager;

      GpsStatusTransport(LocationManager var1, GnssStatusCompat.Callback var2) {
         boolean var3;
         if (var2 != null) {
            var3 = true;
         } else {
            var3 = false;
         }

         Preconditions.checkArgument(var3, "invalid null callback");
         this.mLocationManager = var1;
         this.mCallback = var2;
      }

      public void onGpsStatusChanged(int var1) {
         Executor var2 = this.mExecutor;
         if (var2 != null) {
            if (var1 != 1) {
               if (var1 != 2) {
                  if (var1 != 3) {
                     if (var1 == 4) {
                        GpsStatus var3 = this.mLocationManager.getGpsStatus(null);
                        if (var3 != null) {
                           var2.execute(new LocationManagerCompat$GpsStatusTransport$$ExternalSyntheticLambda3(this, var2, GnssStatusCompat.wrap(var3)));
                        }
                     }
                  } else {
                     GpsStatus var4 = this.mLocationManager.getGpsStatus(null);
                     if (var4 != null) {
                        var2.execute(new LocationManagerCompat$GpsStatusTransport$$ExternalSyntheticLambda2(this, var2, var4.getTimeToFirstFix()));
                     }
                  }
               } else {
                  var2.execute(new LocationManagerCompat$GpsStatusTransport$$ExternalSyntheticLambda1(this, var2));
               }
            } else {
               var2.execute(new LocationManagerCompat$GpsStatusTransport$$ExternalSyntheticLambda0(this, var2));
            }
         }
      }

      public void register(Executor var1) {
         boolean var2;
         if (this.mExecutor == null) {
            var2 = true;
         } else {
            var2 = false;
         }

         Preconditions.checkState(var2);
         this.mExecutor = var1;
      }

      public void unregister() {
         this.mExecutor = null;
      }
   }

   private static final class InlineHandlerExecutor implements Executor {
      private final Handler mHandler;

      InlineHandlerExecutor(Handler var1) {
         this.mHandler = Preconditions.checkNotNull(var1);
      }

      @Override
      public void execute(Runnable var1) {
         if (Looper.myLooper() == this.mHandler.getLooper()) {
            var1.run();
         } else if (!this.mHandler.post(Preconditions.checkNotNull(var1))) {
            StringBuilder var2 = new StringBuilder();
            var2.append(this.mHandler);
            var2.append(" is shutting down");
            throw new RejectedExecutionException(var2.toString());
         }
      }
   }

   private static class LocationListenerTransport implements LocationListener {
      final Executor mExecutor;
      volatile LocationListenerCompat mListener;

      LocationListenerTransport(LocationListenerCompat var1, Executor var2) {
         this.mListener = ObjectsCompat.requireNonNull(var1, "invalid null listener");
         this.mExecutor = var2;
      }

      public void onFlushComplete(int var1) {
         LocationListenerCompat var2 = this.mListener;
         if (var2 != null) {
            this.mExecutor.execute(new LocationManagerCompat$LocationListenerTransport$$ExternalSyntheticLambda0(this, var2, var1));
         }
      }

      public void onLocationChanged(Location var1) {
         LocationListenerCompat var2 = this.mListener;
         if (var2 != null) {
            this.mExecutor.execute(new LocationManagerCompat$LocationListenerTransport$$ExternalSyntheticLambda1(this, var2, var1));
         }
      }

      public void onLocationChanged(List<Location> var1) {
         LocationListenerCompat var2 = this.mListener;
         if (var2 != null) {
            this.mExecutor.execute(new LocationManagerCompat$LocationListenerTransport$$ExternalSyntheticLambda5(this, var2, var1));
         }
      }

      public void onProviderDisabled(String var1) {
         LocationListenerCompat var2 = this.mListener;
         if (var2 != null) {
            this.mExecutor.execute(new LocationManagerCompat$LocationListenerTransport$$ExternalSyntheticLambda2(this, var2, var1));
         }
      }

      public void onProviderEnabled(String var1) {
         LocationListenerCompat var2 = this.mListener;
         if (var2 != null) {
            this.mExecutor.execute(new LocationManagerCompat$LocationListenerTransport$$ExternalSyntheticLambda3(this, var2, var1));
         }
      }

      public void onStatusChanged(String var1, int var2, Bundle var3) {
         LocationListenerCompat var4 = this.mListener;
         if (var4 != null) {
            this.mExecutor.execute(new LocationManagerCompat$LocationListenerTransport$$ExternalSyntheticLambda4(this, var4, var1, var2, var3));
         }
      }

      public void register() {
         List var2 = LocationManagerCompat.sLocationListeners.get(this.mListener);
         Object var1;
         if (var2 == null) {
            var1 = new ArrayList(1);
            LocationManagerCompat.sLocationListeners.put(this.mListener, (List<WeakReference<LocationManagerCompat.LocationListenerTransport>>)var1);
         } else if (VERSION.SDK_INT >= 24) {
            var2.removeIf(LocationManagerCompat$LocationListenerTransport$$ExternalSyntheticLambda6.INSTANCE);
            var1 = var2;
         } else {
            Iterator var3 = var2.iterator();

            while (true) {
               var1 = var2;
               if (!var3.hasNext()) {
                  break;
               }

               if (((WeakReference)var3.next()).get() == null) {
                  var3.remove();
               }
            }
         }

         var1.add(new WeakReference<>(this));
      }

      public boolean unregister() {
         LocationListenerCompat var1 = this.mListener;
         if (var1 == null) {
            return false;
         } else {
            this.mListener = null;
            List var2 = LocationManagerCompat.sLocationListeners.get(var1);
            if (var2 != null) {
               if (VERSION.SDK_INT >= 24) {
                  var2.removeIf(LocationManagerCompat$LocationListenerTransport$$ExternalSyntheticLambda7.INSTANCE);
               } else {
                  Iterator var3 = var2.iterator();

                  while (var3.hasNext()) {
                     if (((WeakReference)var3.next()).get() == null) {
                        var3.remove();
                     }
                  }
               }

               if (var2.isEmpty()) {
                  LocationManagerCompat.sLocationListeners.remove(var1);
               }
            }

            return true;
         }
      }
   }

   private static class PreRGnssStatusTransport extends Callback {
      final GnssStatusCompat.Callback mCallback;
      volatile Executor mExecutor;

      PreRGnssStatusTransport(GnssStatusCompat.Callback var1) {
         boolean var2;
         if (var1 != null) {
            var2 = true;
         } else {
            var2 = false;
         }

         Preconditions.checkArgument(var2, "invalid null callback");
         this.mCallback = var1;
      }

      public void onFirstFix(int var1) {
         Executor var2 = this.mExecutor;
         if (var2 != null) {
            var2.execute(new LocationManagerCompat$PreRGnssStatusTransport$$ExternalSyntheticLambda2(this, var2, var1));
         }
      }

      public void onSatelliteStatusChanged(GnssStatus var1) {
         Executor var2 = this.mExecutor;
         if (var2 != null) {
            var2.execute(new LocationManagerCompat$PreRGnssStatusTransport$$ExternalSyntheticLambda3(this, var2, var1));
         }
      }

      public void onStarted() {
         Executor var1 = this.mExecutor;
         if (var1 != null) {
            var1.execute(new LocationManagerCompat$PreRGnssStatusTransport$$ExternalSyntheticLambda0(this, var1));
         }
      }

      public void onStopped() {
         Executor var1 = this.mExecutor;
         if (var1 != null) {
            var1.execute(new LocationManagerCompat$PreRGnssStatusTransport$$ExternalSyntheticLambda1(this, var1));
         }
      }

      public void register(Executor var1) {
         boolean var3 = true;
         boolean var2;
         if (var1 != null) {
            var2 = true;
         } else {
            var2 = false;
         }

         Preconditions.checkArgument(var2, "invalid null executor");
         if (this.mExecutor == null) {
            var2 = var3;
         } else {
            var2 = false;
         }

         Preconditions.checkState(var2);
         this.mExecutor = var1;
      }

      public void unregister() {
         this.mExecutor = null;
      }
   }
}
