package androidx.core.location;

import android.location.GnssStatus;
import java.util.concurrent.Executor;

// $VF: synthetic class
public final class LocationManagerCompat$PreRGnssStatusTransport$$ExternalSyntheticLambda3 implements Runnable {
   public final LocationManagerCompat.PreRGnssStatusTransport f$0;
   public final Executor f$1;
   public final GnssStatus f$2;

   @Override
   public final void run() {
      this.f$0.lambda$onSatelliteStatusChanged$3$LocationManagerCompat$PreRGnssStatusTransport(this.f$1, this.f$2);
   }
}
