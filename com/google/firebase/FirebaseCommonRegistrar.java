package com.google.firebase;

import android.os.Build;
import android.os.Build.VERSION;
import com.google.firebase.components.Component;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.heartbeatinfo.DefaultHeartBeatController;
import com.google.firebase.platforminfo.DefaultUserAgentPublisher;
import com.google.firebase.platforminfo.KotlinDetector;
import com.google.firebase.platforminfo.LibraryVersionComponent;
import java.util.ArrayList;
import java.util.List;

public class FirebaseCommonRegistrar implements ComponentRegistrar {
   private static final String ANDROID_INSTALLER = "android-installer";
   private static final String ANDROID_PLATFORM = "android-platform";
   private static final String DEVICE_BRAND = "device-brand";
   private static final String DEVICE_MODEL = "device-model";
   private static final String DEVICE_NAME = "device-name";
   private static final String FIREBASE_ANDROID = "fire-android";
   private static final String FIREBASE_COMMON = "fire-core";
   private static final String KOTLIN = "kotlin";
   private static final String MIN_SDK = "android-min-sdk";
   private static final String TARGET_SDK = "android-target-sdk";

   private static String safeValue(String var0) {
      return var0.replace(' ', '_').replace('/', '_');
   }

   @Override
   public List<Component<?>> getComponents() {
      ArrayList var1 = new ArrayList();
      var1.add(DefaultUserAgentPublisher.component());
      var1.add(DefaultHeartBeatController.component());
      var1.add(LibraryVersionComponent.create("fire-android", String.valueOf(VERSION.SDK_INT)));
      var1.add(LibraryVersionComponent.create("fire-core", "20.1.0"));
      var1.add(LibraryVersionComponent.create("device-name", safeValue(Build.PRODUCT)));
      var1.add(LibraryVersionComponent.create("device-model", safeValue(Build.DEVICE)));
      var1.add(LibraryVersionComponent.create("device-brand", safeValue(Build.BRAND)));
      var1.add(LibraryVersionComponent.fromContext("android-target-sdk", FirebaseCommonRegistrar$$ExternalSyntheticLambda0.INSTANCE));
      var1.add(LibraryVersionComponent.fromContext("android-min-sdk", FirebaseCommonRegistrar$$ExternalSyntheticLambda1.INSTANCE));
      var1.add(LibraryVersionComponent.fromContext("android-platform", FirebaseCommonRegistrar$$ExternalSyntheticLambda2.INSTANCE));
      var1.add(LibraryVersionComponent.fromContext("android-installer", FirebaseCommonRegistrar$$ExternalSyntheticLambda3.INSTANCE));
      String var2 = KotlinDetector.detectVersion();
      if (var2 != null) {
         var1.add(LibraryVersionComponent.create("kotlin", var2));
      }

      return var1;
   }
}
