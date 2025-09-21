package com.lxj.xpopup.util;

import android.os.Build.VERSION;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

public final class PermissionConstants {
   public static final String ACTIVITY_RECOGNITION = "ACTIVITY_RECOGNITION";
   public static final String CALENDAR = "CALENDAR";
   public static final String CAMERA = "CAMERA";
   public static final String CONTACTS = "CONTACTS";
   private static final String[] GROUP_ACTIVITY_RECOGNITION = new String[]{"android.permission.ACTIVITY_RECOGNITION"};
   private static final String[] GROUP_CALENDAR = new String[]{"android.permission.READ_CALENDAR", "android.permission.WRITE_CALENDAR"};
   private static final String[] GROUP_CAMERA = new String[]{"android.permission.CAMERA"};
   private static final String[] GROUP_CONTACTS = new String[]{
      "android.permission.READ_CONTACTS", "android.permission.WRITE_CONTACTS", "android.permission.GET_ACCOUNTS"
   };
   private static final String[] GROUP_LOCATION = new String[]{
      "android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_BACKGROUND_LOCATION"
   };
   private static final String[] GROUP_MICROPHONE = new String[]{"android.permission.RECORD_AUDIO"};
   private static final String[] GROUP_PHONE = new String[]{
      "android.permission.READ_PHONE_STATE",
      "android.permission.READ_PHONE_NUMBERS",
      "android.permission.CALL_PHONE",
      "android.permission.READ_CALL_LOG",
      "android.permission.WRITE_CALL_LOG",
      "com.android.voicemail.permission.ADD_VOICEMAIL",
      "android.permission.USE_SIP",
      "android.permission.PROCESS_OUTGOING_CALLS",
      "android.permission.ANSWER_PHONE_CALLS"
   };
   private static final String[] GROUP_PHONE_BELOW_O = new String[]{
      "android.permission.READ_PHONE_STATE",
      "android.permission.READ_PHONE_NUMBERS",
      "android.permission.CALL_PHONE",
      "android.permission.READ_CALL_LOG",
      "android.permission.WRITE_CALL_LOG",
      "com.android.voicemail.permission.ADD_VOICEMAIL",
      "android.permission.USE_SIP",
      "android.permission.PROCESS_OUTGOING_CALLS"
   };
   private static final String[] GROUP_SENSORS = new String[]{"android.permission.BODY_SENSORS"};
   private static final String[] GROUP_SMS = new String[]{
      "android.permission.SEND_SMS",
      "android.permission.RECEIVE_SMS",
      "android.permission.READ_SMS",
      "android.permission.RECEIVE_WAP_PUSH",
      "android.permission.RECEIVE_MMS"
   };
   private static final String[] GROUP_STORAGE = new String[]{"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"};
   public static final String LOCATION = "LOCATION";
   public static final String MICROPHONE = "MICROPHONE";
   public static final String PHONE = "PHONE";
   public static final String SENSORS = "SENSORS";
   public static final String SMS = "SMS";
   public static final String STORAGE = "STORAGE";

   public static String[] getPermissions(String var0) {
      if (var0 == null) {
         return new String[0];
      } else {
         var0.hashCode();
         switch (var0) {
            case "LOCATION":
               return GROUP_LOCATION;
            case "SENSORS":
               return GROUP_SENSORS;
            case "STORAGE":
               return GROUP_STORAGE;
            case "SMS":
               return GROUP_SMS;
            case "PHONE":
               if (VERSION.SDK_INT < 26) {
                  return GROUP_PHONE_BELOW_O;
               }

               return GROUP_PHONE;
            case "ACTIVITY_RECOGNITION":
               return GROUP_ACTIVITY_RECOGNITION;
            case "CONTACTS":
               return GROUP_CONTACTS;
            case "CALENDAR":
               return GROUP_CALENDAR;
            case "MICROPHONE":
               return GROUP_MICROPHONE;
            case "CAMERA":
               return GROUP_CAMERA;
            default:
               return new String[]{var0};
         }
      }
   }

   @Retention(RetentionPolicy.SOURCE)
   public @interface PermissionGroup {
   }
}
