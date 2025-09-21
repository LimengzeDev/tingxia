package com.google.android.gms.common;

public final class GooglePlayServicesIncorrectManifestValueException extends GooglePlayServicesManifestException {
   public GooglePlayServicesIncorrectManifestValueException(int var1) {
      int var2 = GoogleApiAvailabilityLight.GOOGLE_PLAY_SERVICES_VERSION_CODE;
      StringBuilder var3 = new StringBuilder(320);
      var3.append("The meta-data tag in your app's AndroidManifest.xml does not have the right value.  Expected ");
      var3.append(var2);
      var3.append(" but found ");
      var3.append(var1);
      var3.append(
         ".  You must have the following declaration within the <application> element:     <meta-data android:name=\"com.google.android.gms.version\" android:value=\"@integer/google_play_services_version\" />"
      );
      super(var1, var3.toString());
   }
}
