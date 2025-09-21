package com.umeng.commonsdk.statistics.common;

public enum DeviceTypeEnum {
   ANDROIDID,
   DEFAULT,
   IDFA,
   IMEI,
   MAC,
   OAID,
   SERIALNO;

   private static final DeviceTypeEnum[] $VALUES;
   private String description;
   private String deviceIdType;

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      DeviceTypeEnum var6 = new DeviceTypeEnum("imei", "imei");
      IMEI = var6;
      DeviceTypeEnum var3 = new DeviceTypeEnum("oaid", "oaid");
      OAID = var3;
      DeviceTypeEnum var1 = new DeviceTypeEnum("android_id", "android_id");
      ANDROIDID = var1;
      DeviceTypeEnum var4 = new DeviceTypeEnum("mac", "mac");
      MAC = var4;
      DeviceTypeEnum var2 = new DeviceTypeEnum("serial_no", "serial_no");
      SERIALNO = var2;
      DeviceTypeEnum var0 = new DeviceTypeEnum("idfa", "idfa");
      IDFA = var0;
      DeviceTypeEnum var5 = new DeviceTypeEnum("null", "null");
      DEFAULT = var5;
      $VALUES = new DeviceTypeEnum[]{var6, var3, var1, var4, var2, var0, var5};
   }

   private DeviceTypeEnum(String var3, String var4) {
      this.deviceIdType = var3;
      this.description = var4;
   }

   public String getDescription() {
      return this.description;
   }

   public String getDeviceIdType() {
      return this.deviceIdType;
   }
}
