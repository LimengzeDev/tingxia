package com.google.firebase.heartbeatinfo;

public interface HeartBeatInfo {
   HeartBeatInfo.HeartBeat getHeartBeatCode(String var1);

   public static enum HeartBeat {
      COMBINED,
      GLOBAL,
      NONE,
      SDK;

      private static final HeartBeatInfo.HeartBeat[] $VALUES;
      private final int code;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         HeartBeatInfo.HeartBeat var0 = new HeartBeatInfo.HeartBeat(0);
         NONE = var0;
         HeartBeatInfo.HeartBeat var1 = new HeartBeatInfo.HeartBeat(1);
         SDK = var1;
         HeartBeatInfo.HeartBeat var3 = new HeartBeatInfo.HeartBeat(2);
         GLOBAL = var3;
         HeartBeatInfo.HeartBeat var2 = new HeartBeatInfo.HeartBeat(3);
         COMBINED = var2;
         $VALUES = new HeartBeatInfo.HeartBeat[]{var0, var1, var3, var2};
      }

      private HeartBeat(int var3) {
         this.code = var3;
      }

      public int getCode() {
         return this.code;
      }
   }
}
