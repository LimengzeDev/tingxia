package com.tencent.bugly.proguard;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import com.tencent.bugly.BuglyStrategy;
import com.tencent.bugly.crashreport.common.strategy.StrategyBean;

public abstract class o {
   public int id;
   public String moduleName;
   public String version;
   public String versionKey;

   public abstract String[] getTables();

   public abstract void init(Context var1, boolean var2, BuglyStrategy var3);

   public void onDbCreate(SQLiteDatabase var1) {
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void onDbDowngrade(SQLiteDatabase var1, int var2, int var3) {
      Throwable var10000;
      label165: {
         try {
            if (this.getTables() == null) {
               return;
            }
         } catch (Throwable var24) {
            var10000 = var24;
            boolean var10001 = false;
            break label165;
         }

         String[] var4;
         try {
            var4 = this.getTables();
            var3 = var4.length;
         } catch (Throwable var23) {
            var10000 = var23;
            boolean var28 = false;
            break label165;
         }

         for (int var26 = 0; var26 < var3; var26++) {
            try {
               var1.execSQL("DROP TABLE IF EXISTS ".concat(String.valueOf(var4[var26])));
            } catch (Throwable var22) {
               var10000 = var22;
               boolean var29 = false;
               break label165;
            }
         }

         label144:
         try {
            this.onDbCreate(var1);
            return;
         } catch (Throwable var21) {
            var10000 = var21;
            boolean var30 = false;
            break label144;
         }
      }

      Throwable var25 = var10000;
      if (!al.b(var25)) {
         var25.printStackTrace();
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void onDbUpgrade(SQLiteDatabase var1, int var2, int var3) {
      Throwable var10000;
      label165: {
         try {
            if (this.getTables() == null) {
               return;
            }
         } catch (Throwable var24) {
            var10000 = var24;
            boolean var10001 = false;
            break label165;
         }

         String[] var4;
         try {
            var4 = this.getTables();
            var3 = var4.length;
         } catch (Throwable var23) {
            var10000 = var23;
            boolean var28 = false;
            break label165;
         }

         for (int var26 = 0; var26 < var3; var26++) {
            try {
               var1.execSQL("DROP TABLE IF EXISTS ".concat(String.valueOf(var4[var26])));
            } catch (Throwable var22) {
               var10000 = var22;
               boolean var29 = false;
               break label165;
            }
         }

         label144:
         try {
            this.onDbCreate(var1);
            return;
         } catch (Throwable var21) {
            var10000 = var21;
            boolean var30 = false;
            break label144;
         }
      }

      Throwable var25 = var10000;
      if (!al.b(var25)) {
         var25.printStackTrace();
      }
   }

   public void onServerStrategyChanged(StrategyBean var1) {
   }
}
