package com.google.firebase.heartbeatinfo;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.SharedPreferences.Editor;
import android.os.Build.VERSION;
import java.text.SimpleDateFormat;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.Map.Entry;

class HeartBeatInfoStorage {
   private static final String GLOBAL = "fire-global";
   private static final String HEARTBEAT_PREFERENCES_NAME = "FirebaseHeartBeat";
   private static final int HEART_BEAT_COUNT_LIMIT = 30;
   private static final String HEART_BEAT_COUNT_TAG = "fire-count";
   private static final String LAST_STORED_DATE = "last-used-date";
   private static final String PREFERENCES_NAME = "FirebaseAppHeartBeat";
   private static HeartBeatInfoStorage instance;
   private final SharedPreferences firebaseSharedPreferences;

   public HeartBeatInfoStorage(Context var1, String var2) {
      StringBuilder var3 = new StringBuilder();
      var3.append("FirebaseHeartBeat");
      var3.append(var2);
      this.firebaseSharedPreferences = var1.getSharedPreferences(var3.toString(), 0);
   }

   HeartBeatInfoStorage(SharedPreferences var1) {
      this.firebaseSharedPreferences = var1;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void cleanUpStoredHeartBeats() {
      synchronized (this){} // $VF: monitorenter 

      label394: {
         Throwable var10000;
         label398: {
            long var1;
            try {
               var1 = this.firebaseSharedPreferences.getLong("fire-count", 0L);
            } catch (Throwable var65) {
               var10000 = var65;
               boolean var10001 = false;
               break label398;
            }

            String var4 = null;
            String var3 = "";

            Iterator var7;
            try {
               var7 = this.firebaseSharedPreferences.getAll().entrySet().iterator();
            } catch (Throwable var61) {
               var10000 = var61;
               boolean var71 = false;
               break label398;
            }

            label387:
            while (true) {
               Entry var8;
               Iterator var9;
               try {
                  while (true) {
                     if (!var7.hasNext()) {
                        break label387;
                     }

                     var8 = (Entry)var7.next();
                     if (var8.getValue() instanceof Set) {
                        var9 = ((Set)var8.getValue()).iterator();
                        break;
                     }
                  }
               } catch (Throwable var64) {
                  var10000 = var64;
                  boolean var72 = false;
                  break label398;
               }

               String var6 = var3;
               String var5 = var4;

               while (true) {
                  var4 = var5;
                  var3 = var6;

                  try {
                     if (!var9.hasNext()) {
                        break;
                     }

                     var3 = (String)var9.next();
                  } catch (Throwable var62) {
                     var10000 = var62;
                     boolean var73 = false;
                     break label398;
                  }

                  if (var5 != null) {
                     try {
                        if (var5.compareTo(var3) <= 0) {
                           continue;
                        }
                     } catch (Throwable var63) {
                        var10000 = var63;
                        boolean var74 = false;
                        break label398;
                     }
                  }

                  try {
                     var6 = (String)var8.getKey();
                  } catch (Throwable var60) {
                     var10000 = var60;
                     boolean var75 = false;
                     break label398;
                  }

                  var5 = var3;
               }
            }

            label361:
            try {
               SharedPreferences var68 = this.firebaseSharedPreferences;
               HashSet var70 = new HashSet();
               HashSet var69 = new HashSet(var68.getStringSet(var3, var70));
               var69.remove(var4);
               this.firebaseSharedPreferences.edit().putStringSet(var3, var69).putLong("fire-count", var1 - 1L).commit();
               break label394;
            } catch (Throwable var59) {
               var10000 = var59;
               boolean var76 = false;
               break label361;
            }
         }

         Throwable var67 = var10000;
         // $VF: monitorexit
         throw var67;
      }

      // $VF: monitorexit
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private String getFormattedDate(long var1) {
      synchronized (this){} // $VF: monitorenter 

      String var7;
      try {
         if (VERSION.SDK_INT < 26) {
            SimpleDateFormat var8 = new SimpleDateFormat("yyyy-MM-dd", Locale.UK);
            Date var4 = new Date(var1);
            return var8.format(var4);
         }

         Date var3 = new Date(var1);
         var7 = var3.toInstant().atOffset(ZoneOffset.UTC).toLocalDateTime().format(DateTimeFormatter.ISO_LOCAL_DATE);
      } finally {
         // $VF: monitorexit
      }

      return var7;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private String getStoredUserAgentString(String var1) {
      synchronized (this){} // $VF: monitorenter 

      try {
         for (Entry var2 : this.firebaseSharedPreferences.getAll().entrySet()) {
            if (var2.getValue() instanceof Set) {
               Iterator var4 = ((Set)var2.getValue()).iterator();

               while (var4.hasNext()) {
                  if (var1.equals((String)var4.next())) {
                     return (String)var2.getKey();
                  }
               }
            }
         }

         return null;
      } finally {
         // $VF: monitorexit
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void removeStoredDate(String var1) {
      synchronized (this){} // $VF: monitorenter 

      label101: {
         Throwable var10000;
         label105: {
            String var3;
            try {
               var3 = this.getStoredUserAgentString(var1);
            } catch (Throwable var16) {
               var10000 = var16;
               boolean var10001 = false;
               break label105;
            }

            if (var3 == null) {
               // $VF: monitorexit
               return;
            }

            HashSet var4;
            try {
               SharedPreferences var2 = this.firebaseSharedPreferences;
               HashSet var5 = new HashSet();
               var4 = new HashSet(var2.getStringSet(var3, var5));
               var4.remove(var1);
               if (var4.isEmpty()) {
                  this.firebaseSharedPreferences.edit().remove(var3).commit();
                  break label101;
               }
            } catch (Throwable var17) {
               var10000 = var17;
               boolean var19 = false;
               break label105;
            }

            label90:
            try {
               this.firebaseSharedPreferences.edit().putStringSet(var3, var4).commit();
               break label101;
            } catch (Throwable var15) {
               var10000 = var15;
               boolean var20 = false;
               break label90;
            }
         }

         Throwable var18 = var10000;
         // $VF: monitorexit
         throw var18;
      }

      // $VF: monitorexit
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   void deleteAllHeartBeats() {
      synchronized (this){} // $VF: monitorenter 

      label116: {
         Throwable var10000;
         label115: {
            Iterator var1;
            Editor var2;
            try {
               var2 = this.firebaseSharedPreferences.edit();
               var1 = this.firebaseSharedPreferences.getAll().entrySet().iterator();
            } catch (Throwable var14) {
               var10000 = var14;
               boolean var10001 = false;
               break label115;
            }

            while (true) {
               try {
                  while (var1.hasNext()) {
                     Entry var3 = (Entry)var1.next();
                     if (var3.getValue() instanceof Set) {
                        var2.remove((String)var3.getKey());
                     }
                  }
               } catch (Throwable var15) {
                  var10000 = var15;
                  boolean var17 = false;
                  break;
               }

               try {
                  var2.remove("fire-count");
                  var2.commit();
                  break label116;
               } catch (Throwable var13) {
                  var10000 = var13;
                  boolean var18 = false;
                  break;
               }
            }
         }

         Throwable var16 = var10000;
         // $VF: monitorexit
         throw var16;
      }

      // $VF: monitorexit
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   List<HeartBeatResult> getAllHeartBeats() {
      synchronized (this){} // $VF: monitorenter 

      ArrayList var3;
      label116: {
         Throwable var10000;
         label115: {
            Iterator var2;
            try {
               var3 = new ArrayList();
               var2 = this.firebaseSharedPreferences.getAll().entrySet().iterator();
            } catch (Throwable var16) {
               var10000 = var16;
               boolean var10001 = false;
               break label115;
            }

            while (true) {
               try {
                  while (var2.hasNext()) {
                     Entry var4 = (Entry)var2.next();
                     if (var4.getValue() instanceof Set) {
                        String var1 = (String)var4.getKey();
                        ArrayList var5 = new ArrayList((Set)var4.getValue());
                        var3.add(HeartBeatResult.create(var1, var5));
                     }
                  }
               } catch (Throwable var17) {
                  var10000 = var17;
                  boolean var19 = false;
                  break;
               }

               try {
                  this.updateGlobalHeartBeat(System.currentTimeMillis());
                  break label116;
               } catch (Throwable var15) {
                  var10000 = var15;
                  boolean var20 = false;
                  break;
               }
            }
         }

         Throwable var18 = var10000;
         // $VF: monitorexit
         throw var18;
      }

      // $VF: monitorexit
      return var3;
   }

   int getHeartBeatCount() {
      return (int)this.firebaseSharedPreferences.getLong("fire-count", 0L);
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   long getLastGlobalHeartBeat() {
      synchronized (this){} // $VF: monitorenter 

      long var1;
      try {
         var1 = this.firebaseSharedPreferences.getLong("fire-global", -1L);
      } finally {
         // $VF: monitorexit
      }

      return var1;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   boolean isSameDateUtc(long var1, long var3) {
      synchronized (this){} // $VF: monitorenter 

      boolean var5;
      try {
         var5 = this.getFormattedDate(var1).equals(this.getFormattedDate(var3));
      } finally {
         // $VF: monitorexit
      }

      return var5;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   void postHeartBeatCleanUp() {
      synchronized (this){} // $VF: monitorenter 

      try {
         String var1 = this.getFormattedDate(System.currentTimeMillis());
         this.firebaseSharedPreferences.edit().putString("last-used-date", var1).commit();
         this.removeStoredDate(var1);
      } finally {
         // $VF: monitorexit
      }
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   boolean shouldSendGlobalHeartBeat(long var1) {
      synchronized (this){} // $VF: monitorenter 

      boolean var3;
      try {
         var3 = this.shouldSendSdkHeartBeat("fire-global", var1);
      } finally {
         // $VF: monitorexit
      }

      return var3;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   boolean shouldSendSdkHeartBeat(String var1, long var2) {
      synchronized (this){} // $VF: monitorenter 

      try {
         if (!this.firebaseSharedPreferences.contains(var1)) {
            this.firebaseSharedPreferences.edit().putLong(var1, var2).commit();
            return true;
         }

         if (!this.isSameDateUtc(this.firebaseSharedPreferences.getLong(var1, -1L), var2)) {
            this.firebaseSharedPreferences.edit().putLong(var1, var2).commit();
            return true;
         }
      } finally {
         // $VF: monitorexit
      }

      return false;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   void storeHeartBeat(long var1, String var3) {
      synchronized (this){} // $VF: monitorenter 

      Throwable var10000;
      label134: {
         boolean var6;
         String var10;
         try {
            var10 = this.getFormattedDate(var1);
            var6 = this.firebaseSharedPreferences.getString("last-used-date", "").equals(var10);
         } catch (Throwable var30) {
            var10000 = var30;
            boolean var10001 = false;
            break label134;
         }

         if (var6) {
            // $VF: monitorexit
            return;
         }

         long var4;
         try {
            var4 = this.firebaseSharedPreferences.getLong("fire-count", 0L);
         } catch (Throwable var29) {
            var10000 = var29;
            boolean var33 = false;
            break label134;
         }

         var1 = var4;
         if (var4 + 1L == 30L) {
            try {
               this.cleanUpStoredHeartBeats();
               var1 = this.firebaseSharedPreferences.getLong("fire-count", 0L);
            } catch (Throwable var28) {
               var10000 = var28;
               boolean var34 = false;
               break label134;
            }
         }

         try {
            SharedPreferences var9 = this.firebaseSharedPreferences;
            HashSet var7 = new HashSet();
            HashSet var8 = new HashSet(var9.getStringSet(var3, var7));
            var8.add(var10);
            this.firebaseSharedPreferences.edit().putStringSet(var3, var8).putLong("fire-count", var1 + 1L).putString("last-used-date", var10).commit();
         } catch (Throwable var27) {
            var10000 = var27;
            boolean var35 = false;
            break label134;
         }

         // $VF: monitorexit
         return;
      }

      Throwable var32 = var10000;
      // $VF: monitorexit
      throw var32;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   void updateGlobalHeartBeat(long var1) {
      synchronized (this){} // $VF: monitorenter 

      try {
         this.firebaseSharedPreferences.edit().putLong("fire-global", var1).commit();
      } finally {
         // $VF: monitorexit
      }
   }
}
