package com.google.firebase.database.core;

import com.google.firebase.FirebaseApp;
import com.google.firebase.database.DatabaseException;
import com.google.firebase.database.Logger;
import java.util.List;

public class DatabaseConfig extends Context {
   public void setAppCheckTokenProvider(TokenProvider var1) {
      this.appCheckTokenProvider = var1;
   }

   public void setAuthTokenProvider(TokenProvider var1) {
      this.authTokenProvider = var1;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void setDebugLogComponents(List<String> var1) {
      synchronized (this){} // $VF: monitorenter 

      try {
         this.assertUnfrozen();
         this.setLogLevel(Logger.Level.DEBUG);
         this.loggedComponents = var1;
      } finally {
         // $VF: monitorexit
      }
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void setEventTarget(EventTarget var1) {
      synchronized (this){} // $VF: monitorenter 

      try {
         this.assertUnfrozen();
         this.eventTarget = var1;
      } finally {
         // $VF: monitorexit
      }
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void setFirebaseApp(FirebaseApp var1) {
      synchronized (this){} // $VF: monitorenter 

      try {
         this.firebaseApp = var1;
      } finally {
         // $VF: monitorexit
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void setLogLevel(Logger.Level var1) {
      synchronized (this){} // $VF: monitorenter 

      label263: {
         Throwable var10000;
         label262: {
            int var2;
            try {
               this.assertUnfrozen();
               var2 = <unrepresentable>.$SwitchMap$com$google$firebase$database$Logger$Level[var1.ordinal()];
            } catch (Throwable var60) {
               var10000 = var60;
               boolean var10001 = false;
               break label262;
            }

            if (var2 != 1) {
               if (var2 != 2) {
                  if (var2 != 3) {
                     if (var2 != 4) {
                        if (var2 == 5) {
                           label246:
                           try {
                              this.logLevel = com.google.firebase.database.logging.Logger.Level.NONE;
                              break label263;
                           } catch (Throwable var55) {
                              var10000 = var55;
                              boolean var62 = false;
                              break label246;
                           }
                        } else {
                           label243:
                           try {
                              StringBuilder var3 = new StringBuilder();
                              var3.append("Unknown log level: ");
                              var3.append(var1);
                              IllegalArgumentException var4 = new IllegalArgumentException(var3.toString());
                              throw var4;
                           } catch (Throwable var54) {
                              var10000 = var54;
                              boolean var63 = false;
                              break label243;
                           }
                        }
                     } else {
                        label249:
                        try {
                           this.logLevel = com.google.firebase.database.logging.Logger.Level.ERROR;
                           break label263;
                        } catch (Throwable var56) {
                           var10000 = var56;
                           boolean var64 = false;
                           break label249;
                        }
                     }
                  } else {
                     label252:
                     try {
                        this.logLevel = com.google.firebase.database.logging.Logger.Level.WARN;
                        break label263;
                     } catch (Throwable var57) {
                        var10000 = var57;
                        boolean var65 = false;
                        break label252;
                     }
                  }
               } else {
                  label255:
                  try {
                     this.logLevel = com.google.firebase.database.logging.Logger.Level.INFO;
                     break label263;
                  } catch (Throwable var58) {
                     var10000 = var58;
                     boolean var66 = false;
                     break label255;
                  }
               }
            } else {
               label258:
               try {
                  this.logLevel = com.google.firebase.database.logging.Logger.Level.DEBUG;
                  break label263;
               } catch (Throwable var59) {
                  var10000 = var59;
                  boolean var67 = false;
                  break label258;
               }
            }
         }

         Throwable var61 = var10000;
         // $VF: monitorexit
         throw var61;
      }

      // $VF: monitorexit
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void setLogger(com.google.firebase.database.logging.Logger var1) {
      synchronized (this){} // $VF: monitorenter 

      try {
         this.assertUnfrozen();
         this.logger = var1;
      } finally {
         // $VF: monitorexit
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void setPersistenceCacheSizeBytes(long var1) {
      synchronized (this){} // $VF: monitorenter 

      Throwable var10000;
      label110: {
         try {
            this.assertUnfrozen();
         } catch (Throwable var23) {
            var10000 = var23;
            boolean var10001 = false;
            break label110;
         }

         if (var1 >= 1048576L) {
            label104:
            if (var1 <= 104857600L) {
               try {
                  this.cacheSize = var1;
               } catch (Throwable var20) {
                  var10000 = var20;
                  boolean var26 = false;
                  break label104;
               }

               // $VF: monitorexit
               return;
            } else {
               label103:
               try {
                  DatabaseException var3 = new DatabaseException("Firebase Database currently doesn't support a cache size larger than 100MB");
                  throw var3;
               } catch (Throwable var21) {
                  var10000 = var21;
                  boolean var27 = false;
                  break label103;
               }
            }
         } else {
            label106:
            try {
               DatabaseException var25 = new DatabaseException("The minimum cache size must be at least 1MB");
               throw var25;
            } catch (Throwable var22) {
               var10000 = var22;
               boolean var28 = false;
               break label106;
            }
         }
      }

      Throwable var24 = var10000;
      // $VF: monitorexit
      throw var24;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void setPersistenceEnabled(boolean var1) {
      synchronized (this){} // $VF: monitorenter 

      try {
         this.assertUnfrozen();
         this.persistenceEnabled = var1;
      } finally {
         // $VF: monitorexit
      }
   }

   public void setRunLoop(RunLoop var1) {
      this.runLoop = var1;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void setSessionPersistenceKey(String var1) {
      synchronized (this){} // $VF: monitorenter 

      label87: {
         Throwable var10000;
         label91: {
            try {
               this.assertUnfrozen();
            } catch (Throwable var13) {
               var10000 = var13;
               boolean var10001 = false;
               break label91;
            }

            if (var1 != null) {
               try {
                  if (!var1.isEmpty()) {
                     this.persistenceKey = var1;
                     break label87;
                  }
               } catch (Throwable var12) {
                  var10000 = var12;
                  boolean var16 = false;
                  break label91;
               }
            }

            label78:
            try {
               IllegalArgumentException var15 = new IllegalArgumentException("Session identifier is not allowed to be empty or null!");
               throw var15;
            } catch (Throwable var11) {
               var10000 = var11;
               boolean var17 = false;
               break label78;
            }
         }

         Throwable var14 = var10000;
         // $VF: monitorexit
         throw var14;
      }

      // $VF: monitorexit
   }
}
