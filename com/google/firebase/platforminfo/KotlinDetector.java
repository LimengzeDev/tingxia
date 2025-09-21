package com.google.firebase.platforminfo;

import kotlin.KotlinVersion;

public final class KotlinDetector {
   private KotlinDetector() {
   }

   public static String detectVersion() {
      try {
         return KotlinVersion.CURRENT.toString();
      } catch (NoClassDefFoundError var1) {
         return null;
      }
   }
}
