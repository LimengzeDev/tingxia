package io.objectbox.reactive;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class DataSubscriptionList implements DataSubscription {
   private boolean canceled;
   private final List<DataSubscription> subscriptions = new ArrayList<>();

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void add(DataSubscription var1) {
      synchronized (this){} // $VF: monitorenter 

      try {
         this.subscriptions.add(var1);
         this.canceled = false;
      } finally {
         // $VF: monitorexit
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void cancel() {
      synchronized (this){} // $VF: monitorenter 

      label100: {
         Throwable var10000;
         label99: {
            Iterator var1;
            try {
               this.canceled = true;
               var1 = this.subscriptions.iterator();
            } catch (Throwable var12) {
               var10000 = var12;
               boolean var10001 = false;
               break label99;
            }

            while (true) {
               try {
                  if (var1.hasNext()) {
                     ((DataSubscription)var1.next()).cancel();
                     continue;
                  }
               } catch (Throwable var13) {
                  var10000 = var13;
                  boolean var15 = false;
                  break;
               }

               try {
                  this.subscriptions.clear();
                  break label100;
               } catch (Throwable var11) {
                  var10000 = var11;
                  boolean var16 = false;
                  break;
               }
            }
         }

         Throwable var14 = var10000;
         // $VF: monitorexit
         throw var14;
      }

      // $VF: monitorexit
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public int getActiveSubscriptionCount() {
      synchronized (this){} // $VF: monitorenter 

      int var1;
      try {
         var1 = this.subscriptions.size();
      } finally {
         // $VF: monitorexit
      }

      return var1;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public boolean isCanceled() {
      synchronized (this){} // $VF: monitorenter 

      boolean var1;
      try {
         var1 = this.canceled;
      } finally {
         // $VF: monitorexit
      }

      return var1;
   }
}
