package com.just.agentweb;

public class AgentWebPermissions {
   public static final String ACTION_CAMERA = "Camera";
   public static final String ACTION_LOCATION = "Location";
   public static final String ACTION_STORAGE = "Storage";
   public static final String[] CAMERA = new String[]{"android.permission.CAMERA"};
   public static final String[] LOCATION = new String[]{"android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION"};
   public static final String[] STORAGE = new String[]{"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"};
}
