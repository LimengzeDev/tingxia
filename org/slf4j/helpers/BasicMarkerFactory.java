package org.slf4j.helpers;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import org.slf4j.IMarkerFactory;
import org.slf4j.Marker;

public class BasicMarkerFactory implements IMarkerFactory {
   private final ConcurrentMap<String, Marker> markerMap = new ConcurrentHashMap<>();

   @Override
   public boolean detachMarker(String var1) {
      boolean var2 = false;
      if (var1 == null) {
         return false;
      } else {
         if (this.markerMap.remove(var1) != null) {
            var2 = true;
         }

         return var2;
      }
   }

   @Override
   public boolean exists(String var1) {
      return var1 == null ? false : this.markerMap.containsKey(var1);
   }

   @Override
   public Marker getDetachedMarker(String var1) {
      return new BasicMarker(var1);
   }

   @Override
   public Marker getMarker(String var1) {
      if (var1 != null) {
         Marker var3 = this.markerMap.get(var1);
         Object var2 = var3;
         if (var3 == null) {
            var2 = new BasicMarker(var1);
            Marker var4 = this.markerMap.putIfAbsent(var1, (Marker)var2);
            if (var4 != null) {
               var2 = var4;
            }
         }

         return (Marker)var2;
      } else {
         throw new IllegalArgumentException("Marker name cannot be null");
      }
   }
}
