package com.umeng.commonsdk.statistics.idtracking;

import android.content.Context;
import android.content.SharedPreferences;
import com.umeng.analytics.pro.al;
import com.umeng.analytics.pro.bc;
import com.umeng.commonsdk.framework.UMEnvelopeBuild;
import com.umeng.commonsdk.internal.crash.UMCrashManager;
import com.umeng.commonsdk.statistics.common.DataHelper;
import com.umeng.commonsdk.statistics.common.HelperUtils;
import com.umeng.commonsdk.statistics.internal.PreferenceWrapper;
import com.umeng.commonsdk.utils.UMUtils;
import java.io.File;
import org.json.JSONObject;

public class Envelope {
   private static final String dummyID1 = "1234567890987654321";
   private static final String dummyID2 = "02:00:00:00:00:00";
   private final int CODEX_ENCRYPT;
   private final int CODEX_NORMAL;
   private final byte[] SEED = new byte[]{0, 0, 0, 0, 0, 0, 0, 0};
   private boolean encrypt;
   private byte[] identity;
   private String mAddress;
   private byte[] mChecksum;
   private byte[] mEntity;
   private byte[] mGuid;
   private int mLength;
   private int mSerialNo;
   private byte[] mSignature;
   private int mTimestamp;
   private String mVersion;

   private Envelope(byte[] var1, String var2, byte[] var3) throws Exception {
      this.CODEX_ENCRYPT = 1;
      this.CODEX_NORMAL = 0;
      this.mVersion = "1.0";
      this.mAddress = null;
      this.mSignature = null;
      this.mGuid = null;
      this.mChecksum = null;
      this.mSerialNo = 0;
      this.mTimestamp = 0;
      this.mLength = 0;
      this.mEntity = null;
      this.identity = null;
      this.encrypt = false;
      if (var1 != null && var1.length != 0) {
         this.mAddress = var2;
         this.mLength = var1.length;
         this.mEntity = com.umeng.commonsdk.statistics.common.b.a(var1);
         this.mTimestamp = (int)(System.currentTimeMillis() / 1000L);
         this.identity = var3;
      } else {
         throw new Exception("entity is null or empty");
      }
   }

   private byte[] genCheckSum() {
      StringBuilder var1 = new StringBuilder();
      var1.append(DataHelper.toHexString(this.mSignature));
      var1.append(this.mSerialNo);
      var1.append(this.mTimestamp);
      var1.append(this.mLength);
      var1.append(DataHelper.toHexString(this.mGuid));
      return DataHelper.hash(var1.toString().getBytes());
   }

   public static Envelope genEncryptEnvelope(Context var0, String var1, byte[] var2) {
      try {
         SharedPreferences var4 = PreferenceWrapper.getDefault(var0);
         String var6 = var4.getString("signature", null);
         int var3 = var4.getInt("serial", 1);
         Envelope var5 = new Envelope(var2, var1, "123456789098765432102:00:00:00:00:00".getBytes());
         var5.setEncrypt(true);
         var5.setSignature(var6);
         var5.setSerialNumber(var3);
         var5.seal();
         var4.edit().putInt("serial", var3 + 1).putString("signature", var5.getSignature()).commit();
         var5.export(var0);
         return var5;
      } catch (Exception var7) {
         UMCrashManager.reportCrash(var0, var7);
         return null;
      }
   }

   public static Envelope genEnvelope(Context var0, String var1, byte[] var2) {
      try {
         SharedPreferences var4 = PreferenceWrapper.getDefault(var0);
         String var6 = var4.getString("signature", null);
         int var3 = var4.getInt("serial", 1);
         Envelope var5 = new Envelope(var2, var1, "123456789098765432102:00:00:00:00:00".getBytes());
         var5.setSignature(var6);
         var5.setSerialNumber(var3);
         var5.seal();
         var4.edit().putInt("serial", var3 + 1).putString("signature", var5.getSignature()).commit();
         var5.export(var0);
         return var5;
      } catch (Exception var7) {
         UMCrashManager.reportCrash(var0, var7);
         return null;
      }
   }

   private byte[] genGuid(byte[] var1, int var2) {
      byte[] var12 = DataHelper.hash(this.identity);
      byte[] var13 = DataHelper.hash(this.mEntity);
      int var10 = var12.length;
      int var9 = var10 * 2;
      byte[] var14 = new byte[var9];
      byte var8 = 0;

      for (int var7 = 0; var7 < var10; var7++) {
         int var11 = var7 * 2;
         var14[var11] = var13[var7];
         var14[var11 + 1] = var12[var7];
      }

      for (int var16 = 0; var16 < 2; var16++) {
         var14[var16] = var1[var16];
         var14[var9 - var16 - 1] = var1[var1.length - var16 - 1];
      }

      byte var3 = (byte)(var2 & 0xFF);
      byte var6 = (byte)(var2 >> 8 & 0xFF);
      byte var4 = (byte)(var2 >> 16 & 0xFF);
      byte var5 = (byte)(var2 >>> 24);

      for (int var15 = var8; var15 < var9; var15++) {
         var14[var15] ^= new byte[]{var3, var6, var4, var5}[var15 % 4];
      }

      return var14;
   }

   private byte[] genSignature() {
      return this.genGuid(this.SEED, (int)(System.currentTimeMillis() / 1000L));
   }

   public static String getSignature(Context var0) {
      SharedPreferences var1 = PreferenceWrapper.getDefault(var0);
      return var1 == null ? null : var1.getString("signature", null);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void export(Context var1) {
      String var2 = this.mAddress;
      String var3 = UMEnvelopeBuild.imprintProperty(var1, "umid", null);
      String var5 = DataHelper.toHexString(this.mSignature);
      byte[] var4 = new byte[16];
      System.arraycopy(this.mSignature, 2, var4, 0, 16);
      String var6 = DataHelper.toHexString(DataHelper.hash(var4));

      label322: {
         Throwable var10000;
         label326: {
            try {
               var65 = new JSONObject();
               var65.put("appkey", var2);
            } catch (Throwable var62) {
               var10000 = var62;
               boolean var10001 = false;
               break label326;
            }

            if (var3 != null) {
               try {
                  var65.put("umid", var3);
               } catch (Throwable var61) {
                  var10000 = var61;
                  boolean var71 = false;
                  break label326;
               }
            }

            try {
               var65.put("signature", var5);
               var65.put("checksum", var6);
               var68 = new File(var1.getFilesDir(), ".umeng");
               if (!var68.exists()) {
                  var68.mkdir();
               }
            } catch (Throwable var60) {
               var10000 = var60;
               boolean var72 = false;
               break label326;
            }

            label311:
            try {
               File var69 = new File(var68, "exchangeIdentity.json");
               HelperUtils.writeFile(var69, var65.toString());
               break label322;
            } catch (Throwable var59) {
               var10000 = var59;
               boolean var73 = false;
               break label311;
            }
         }

         Throwable var66 = var10000;
         var66.printStackTrace();
      }

      Throwable var70;
      label327: {
         try {
            var67 = new JSONObject();
            var67.put("appkey", var2);
            var67.put("channel", UMUtils.getChannel(var1));
         } catch (Throwable var58) {
            var70 = var58;
            boolean var74 = false;
            break label327;
         }

         if (var3 != null) {
            try {
               var67.put("umid", HelperUtils.getUmengMD5(var3));
            } catch (Throwable var57) {
               var70 = var57;
               boolean var75 = false;
               break label327;
            }
         }

         label296:
         try {
            File var64 = new File(var1.getFilesDir(), "exid.dat");
            HelperUtils.writeFile(var64, var67.toString());
            return;
         } catch (Throwable var56) {
            var70 = var56;
            boolean var76 = false;
            break label296;
         }
      }

      Throwable var63 = var70;
      var63.printStackTrace();
   }

   public String getSignature() {
      return DataHelper.toHexString(this.mSignature);
   }

   public void seal() {
      if (this.mSignature == null) {
         this.mSignature = this.genSignature();
      }

      if (this.encrypt) {
         byte[] var1 = new byte[16];

         try {
            System.arraycopy(this.mSignature, 1, var1, 0, 16);
            this.mEntity = DataHelper.encrypt(this.mEntity, var1);
         } catch (Exception var2) {
         }
      }

      this.mGuid = this.genGuid(this.mSignature, this.mTimestamp);
      this.mChecksum = this.genCheckSum();
   }

   public void setEncrypt(boolean var1) {
      this.encrypt = var1;
   }

   public void setSerialNumber(int var1) {
      this.mSerialNo = var1;
   }

   public void setSignature(String var1) {
      this.mSignature = DataHelper.reverseHexString(var1);
   }

   public byte[] toBinary() {
      al var2 = new al();
      var2.a(this.mVersion);
      var2.b(this.mAddress);
      var2.c(DataHelper.toHexString(this.mSignature));
      var2.a(this.mSerialNo);
      var2.b(this.mTimestamp);
      var2.c(this.mLength);
      var2.a(this.mEntity);
      var2.d(this.encrypt);
      var2.d(DataHelper.toHexString(this.mGuid));
      var2.e(DataHelper.toHexString(this.mChecksum));

      try {
         bc var1 = new bc();
         return var1.a(var2);
      } catch (Exception var3) {
         var3.printStackTrace();
         return null;
      }
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append(String.format("version : %s\n", this.mVersion));
      var1.append(String.format("address : %s\n", this.mAddress));
      var1.append(String.format("signature : %s\n", DataHelper.toHexString(this.mSignature)));
      var1.append(String.format("serial : %s\n", this.mSerialNo));
      var1.append(String.format("timestamp : %d\n", this.mTimestamp));
      var1.append(String.format("length : %d\n", this.mLength));
      var1.append(String.format("guid : %s\n", DataHelper.toHexString(this.mGuid)));
      var1.append(String.format("checksum : %s ", DataHelper.toHexString(this.mChecksum)));
      var1.append(String.format("codex : %d", Integer.valueOf(this.encrypt)));
      return var1.toString();
   }
}
