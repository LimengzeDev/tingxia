package com.efs.sdk.base.integrationtesting;

public class IntegrationTestingUtil {
   private static boolean sIsInPeriod;

   public static boolean isIntegrationTestingInPeriod() {
      return sIsInPeriod;
   }

   public static void setIntegrationTestingInPeriod(boolean var0) {
      sIsInPeriod = var0;
   }
}
