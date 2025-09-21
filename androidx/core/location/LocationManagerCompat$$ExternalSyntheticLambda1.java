package androidx.core.location;

import android.location.LocationManager;
import java.util.concurrent.Callable;

// $VF: synthetic class
public final class LocationManagerCompat$$ExternalSyntheticLambda1 implements Callable {
   public final LocationManager f$0;
   public final LocationManagerCompat.GpsStatusTransport f$1;

   @Override
   public final Object call() {
      return LocationManagerCompat.lambda$registerGnssStatusCallback$1(this.f$0, this.f$1);
   }
}
