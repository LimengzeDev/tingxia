package com.google.firebase.database.core;

import com.google.firebase.database.core.utilities.Utilities;
import com.google.firebase.database.core.view.QuerySpec;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

public class ZombieEventManager implements EventRegistrationZombieListener {
   private static ZombieEventManager defaultInstance = new ZombieEventManager();
   final HashMap<EventRegistration, List<EventRegistration>> globalEventRegistrations = new HashMap<>();

   private ZombieEventManager() {
   }

   public static ZombieEventManager getInstance() {
      return defaultInstance;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void unRecordEventRegistration(EventRegistration var1) {
      HashMap var7 = this.globalEventRegistrations;
      synchronized (var7){} // $VF: monitorenter 

      Throwable var10000;
      label855: {
         List var8;
         try {
            var8 = this.globalEventRegistrations.get(var1);
         } catch (Throwable var99) {
            var10000 = var99;
            boolean var10001 = false;
            break label855;
         }

         boolean var6 = true;
         byte var4 = 0;
         boolean var3 = false;
         int var2 = 0;
         if (var8 != null) {
            while (true) {
               label849: {
                  label836: {
                     label835: {
                        try {
                           if (var2 < var8.size()) {
                              if (var8.get(var2) != var1) {
                                 break label849;
                              }

                              var8.remove(var2);
                              break label835;
                           }
                        } catch (Throwable var98) {
                           var10000 = var98;
                           boolean var104 = false;
                           break label855;
                        }

                        var101 = false;
                        break label836;
                     }

                     var101 = true;
                  }

                  var3 = var101;

                  try {
                     if (!var8.isEmpty()) {
                        break;
                     }

                     this.globalEventRegistrations.remove(var1);
                  } catch (Throwable var97) {
                     var10000 = var97;
                     boolean var105 = false;
                     break label855;
                  }

                  var3 = var101;
                  break;
               }

               var2++;
            }
         }

         boolean var5;
         var5 = var6;
         label814:
         if (!var3) {
            label812: {
               try {
                  if (!var1.isUserInitiated()) {
                     break label812;
                  }
               } catch (Throwable var96) {
                  var10000 = var96;
                  boolean var106 = false;
                  break label855;
               }

               var5 = false;
               break label814;
            }

            var5 = var6;
         }

         label805: {
            EventRegistration var9;
            try {
               Utilities.hardAssert(var5);
               if (var1.getQuerySpec().isDefault()) {
                  break label805;
               }

               var9 = var1.clone(QuerySpec.defaultQueryAtPath(var1.getQuerySpec().getPath()));
               var8 = this.globalEventRegistrations.get(var9);
            } catch (Throwable var95) {
               var10000 = var95;
               boolean var107 = false;
               break label855;
            }

            if (var8 != null) {
               var2 = var4;

               while (true) {
                  try {
                     if (var2 >= var8.size()) {
                        break;
                     }

                     if (var8.get(var2) == var1) {
                        var8.remove(var2);
                        break;
                     }
                  } catch (Throwable var94) {
                     var10000 = var94;
                     boolean var108 = false;
                     break label855;
                  }

                  var2++;
               }

               try {
                  if (var8.isEmpty()) {
                     this.globalEventRegistrations.remove(var9);
                  }
               } catch (Throwable var93) {
                  var10000 = var93;
                  boolean var109 = false;
                  break label855;
               }
            }
         }

         label784:
         try {
            // $VF: monitorexit
            return;
         } catch (Throwable var92) {
            var10000 = var92;
            boolean var110 = false;
            break label784;
         }
      }

      while (true) {
         Throwable var100 = var10000;

         try {
            // $VF: monitorexit
            throw var100;
         } catch (Throwable var91) {
            var10000 = var91;
            boolean var111 = false;
            continue;
         }
      }
   }

   @Override
   public void onZombied(EventRegistration var1) {
      this.unRecordEventRegistration(var1);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void recordEventRegistration(EventRegistration var1) {
      HashMap var4 = this.globalEventRegistrations;
      synchronized (var4){} // $VF: monitorenter 

      Throwable var10000;
      label300: {
         List var3;
         try {
            var3 = this.globalEventRegistrations.get(var1);
         } catch (Throwable var61) {
            var10000 = var61;
            boolean var10001 = false;
            break label300;
         }

         Object var2 = var3;
         if (var3 == null) {
            try {
               var2 = new ArrayList();
               this.globalEventRegistrations.put(var1, (List<EventRegistration>)var2);
            } catch (Throwable var60) {
               var10000 = var60;
               boolean var65 = false;
               break label300;
            }
         }

         label301: {
            EventRegistration var5;
            try {
               var2.add(var1);
               if (var1.getQuerySpec().isDefault()) {
                  break label301;
               }

               var5 = var1.clone(QuerySpec.defaultQueryAtPath(var1.getQuerySpec().getPath()));
               var3 = this.globalEventRegistrations.get(var5);
            } catch (Throwable var59) {
               var10000 = var59;
               boolean var66 = false;
               break label300;
            }

            var2 = var3;
            if (var3 == null) {
               try {
                  var2 = new ArrayList();
                  this.globalEventRegistrations.put(var5, (List<EventRegistration>)var2);
               } catch (Throwable var58) {
                  var10000 = var58;
                  boolean var67 = false;
                  break label300;
               }
            }

            try {
               var2.add(var1);
            } catch (Throwable var57) {
               var10000 = var57;
               boolean var68 = false;
               break label300;
            }
         }

         label278:
         try {
            var1.setIsUserInitiated(true);
            var1.setOnZombied(this);
            // $VF: monitorexit
            return;
         } catch (Throwable var56) {
            var10000 = var56;
            boolean var69 = false;
            break label278;
         }
      }

      while (true) {
         Throwable var62 = var10000;

         try {
            // $VF: monitorexit
            throw var62;
         } catch (Throwable var55) {
            var10000 = var55;
            boolean var70 = false;
            continue;
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void zombifyForRemove(EventRegistration var1) {
      HashMap var3 = this.globalEventRegistrations;
      synchronized (var3){} // $VF: monitorenter 

      Throwable var10000;
      label321: {
         List var4;
         try {
            var4 = this.globalEventRegistrations.get(var1);
         } catch (Throwable var47) {
            var10000 = var47;
            boolean var10001 = false;
            break label321;
         }

         label313:
         if (var4 != null) {
            label311: {
               int var2;
               try {
                  if (var4.isEmpty()) {
                     break label313;
                  }

                  if (!var1.getQuerySpec().isDefault()) {
                     break label311;
                  }

                  var48 = new HashSet();
                  var2 = var4.size() - 1;
               } catch (Throwable var46) {
                  var10000 = var46;
                  boolean var50 = false;
                  break label321;
               }

               while (true) {
                  if (var2 < 0) {
                     break label313;
                  }

                  try {
                     EventRegistration var5 = (EventRegistration)var4.get(var2);
                     if (!var48.contains(var5.getQuerySpec())) {
                        var48.add(var5.getQuerySpec());
                        var5.zombify();
                     }
                  } catch (Throwable var45) {
                     var10000 = var45;
                     boolean var51 = false;
                     break label321;
                  }

                  var2--;
               }
            }

            try {
               ((EventRegistration)var4.get(0)).zombify();
            } catch (Throwable var44) {
               var10000 = var44;
               boolean var52 = false;
               break label321;
            }
         }

         label292:
         try {
            // $VF: monitorexit
            return;
         } catch (Throwable var43) {
            var10000 = var43;
            boolean var53 = false;
            break label292;
         }
      }

      while (true) {
         Throwable var49 = var10000;

         try {
            // $VF: monitorexit
            throw var49;
         } catch (Throwable var42) {
            var10000 = var42;
            boolean var54 = false;
            continue;
         }
      }
   }
}
