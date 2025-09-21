package okhttp3.internal.connection

import java.util.LinkedHashSet
import okhttp3.Route

class RouteDatabase {
   private final val failedRoutes: MutableSet<Route> = (new LinkedHashSet()) as java.util.Set


   public fun connected(route: Route) {
      label13: {
         synchronized (this){} // $VF: monitorenter 

         try {
            this.failedRoutes.remove(var1);
         } catch (java.lang.Throwable var2) {
            // $VF: monitorexit
         }

         // $VF: monitorexit
      }
   }

   public fun failed(failedRoute: Route) {
      label13: {
         synchronized (this){} // $VF: monitorenter 

         try {
            this.failedRoutes.add(var1);
         } catch (java.lang.Throwable var2) {
            // $VF: monitorexit
         }

         // $VF: monitorexit
      }
   }

   public fun shouldPostpone(route: Route): Boolean {
      label13: {
         synchronized (this){} // $VF: monitorenter 

         try {
            var var2: Boolean = this.failedRoutes.contains(var1);
         } catch (java.lang.Throwable var3) {
            // $VF: monitorexit
         }

         // $VF: monitorexit
      }
   }
}
