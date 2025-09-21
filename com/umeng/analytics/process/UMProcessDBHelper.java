package com.umeng.analytics.process;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import com.umeng.commonsdk.framework.UMWorkDispatch;
import com.umeng.commonsdk.statistics.AnalyticsConstants;
import com.umeng.commonsdk.utils.FileLockCallback;
import com.umeng.commonsdk.utils.FileLockUtil;
import com.umeng.commonsdk.utils.UMUtils;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

public class UMProcessDBHelper {
   private static UMProcessDBHelper mInstance;
   private UMProcessDBHelper.InsertEventCallback ekvCallBack;
   private Context mContext;
   private FileLockUtil mFileLock = new FileLockUtil();

   private UMProcessDBHelper() {
      this.ekvCallBack = new UMProcessDBHelper.InsertEventCallback(this);
   }

   private UMProcessDBHelper(Context var1) {
      this.ekvCallBack = new UMProcessDBHelper.InsertEventCallback(this);
      com.umeng.common.a.a().a(var1);
   }

   private List<UMProcessDBHelper.a> datasAdapter(String var1, JSONArray var2) {
      ArrayList var4 = new ArrayList();
      if (TextUtils.isEmpty(var1)) {
         return var4;
      } else {
         for (int var3 = 0; var3 < var2.length(); var3++) {
            try {
               JSONObject var6 = var2.getJSONObject(var3);
               UMProcessDBHelper.a var5 = new UMProcessDBHelper.a(this);
               var5.c = var6.optString("id");
               var5.g = UMUtils.getAppVersionName(this.mContext);
               var5.h = UMUtils.getAppVersionCode(this.mContext);
               var5.b = var6.optString("__i");
               var5.e = var6.optInt("__t");
               var5.f = var1;
               if (var6.has("ds")) {
                  var6.remove("ds");
               }

               var6.put("ds", this.getDataSource());
               var6.remove("__i");
               var6.remove("__t");
               var5.d = com.umeng.common.a.a().a(var6.toString());
               var6.remove("ds");
               var4.add(var5);
            } catch (Exception var7) {
            }
         }

         return var4;
      }
   }

   private boolean dbIsExists(String var1) {
      boolean var2;
      try {
         File var3 = new File(b.b(this.mContext, var1));
         var2 = var3.exists();
      } finally {
         return false;
      }

      return var2;
   }

   private int getDataSource() {
      return 0;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static UMProcessDBHelper getInstance(Context var0) {
      label99:
      if (mInstance == null) {
         Class<UMProcessDBHelper> var1 = UMProcessDBHelper.class;
         synchronized (var1){} // $VF: monitorenter 

         Throwable var10000;
         label108: {
            try {
               if (mInstance == null) {
                  UMProcessDBHelper var2 = new UMProcessDBHelper(var0);
                  mInstance = var2;
               }
            } catch (Throwable var14) {
               var10000 = var14;
               boolean var10001 = false;
               break label108;
            }

            label105:
            try {
               // $VF: monitorexit
               break label99;
            } catch (Throwable var13) {
               var10000 = var13;
               boolean var17 = false;
               break label105;
            }
         }

         while (true) {
            Throwable var15 = var10000;

            try {
               // $VF: monitorexit
               throw var15;
            } catch (Throwable var12) {
               var10000 = var12;
               boolean var18 = false;
               continue;
            }
         }
      }

      UMProcessDBHelper var16 = mInstance;
      var16.mContext = var0;
      return var16;
   }

   private boolean insertEvents_(String param1, List<UMProcessDBHelper.a> param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 1
      // 001: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
      // 004: ifne 105
      // 007: aload 2
      // 008: ifnull 105
      // 00b: aload 2
      // 00c: invokeinterface java/util/List.isEmpty ()Z 1
      // 011: ifeq 017
      // 014: goto 105
      // 017: aconst_null
      // 018: astore 5
      // 01a: aconst_null
      // 01b: astore 4
      // 01d: aload 0
      // 01e: getfield com/umeng/analytics/process/UMProcessDBHelper.mContext Landroid/content/Context;
      // 021: invokestatic com/umeng/analytics/process/c.a (Landroid/content/Context;)Lcom/umeng/analytics/process/c;
      // 024: aload 1
      // 025: invokevirtual com/umeng/analytics/process/c.a (Ljava/lang/String;)Landroid/database/sqlite/SQLiteDatabase;
      // 028: astore 3
      // 029: aload 3
      // 02a: invokevirtual android/database/sqlite/SQLiteDatabase.beginTransaction ()V
      // 02d: aload 2
      // 02e: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 033: astore 2
      // 034: aload 2
      // 035: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 03a: ifeq 0b6
      // 03d: aload 2
      // 03e: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 043: checkcast com/umeng/analytics/process/UMProcessDBHelper$a
      // 046: astore 4
      // 048: new android/content/ContentValues
      // 04b: astore 5
      // 04d: aload 5
      // 04f: invokespecial android/content/ContentValues.<init> ()V
      // 052: aload 5
      // 054: ldc "__i"
      // 056: aload 4
      // 058: getfield com/umeng/analytics/process/UMProcessDBHelper$a.b Ljava/lang/String;
      // 05b: invokevirtual android/content/ContentValues.put (Ljava/lang/String;Ljava/lang/String;)V
      // 05e: aload 5
      // 060: ldc "__e"
      // 062: aload 4
      // 064: getfield com/umeng/analytics/process/UMProcessDBHelper$a.c Ljava/lang/String;
      // 067: invokevirtual android/content/ContentValues.put (Ljava/lang/String;Ljava/lang/String;)V
      // 06a: aload 5
      // 06c: ldc "__t"
      // 06e: aload 4
      // 070: getfield com/umeng/analytics/process/UMProcessDBHelper$a.e I
      // 073: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 076: invokevirtual android/content/ContentValues.put (Ljava/lang/String;Ljava/lang/Integer;)V
      // 079: aload 5
      // 07b: ldc "__pn"
      // 07d: aload 4
      // 07f: getfield com/umeng/analytics/process/UMProcessDBHelper$a.f Ljava/lang/String;
      // 082: invokevirtual android/content/ContentValues.put (Ljava/lang/String;Ljava/lang/String;)V
      // 085: aload 5
      // 087: ldc "__av"
      // 089: aload 4
      // 08b: getfield com/umeng/analytics/process/UMProcessDBHelper$a.g Ljava/lang/String;
      // 08e: invokevirtual android/content/ContentValues.put (Ljava/lang/String;Ljava/lang/String;)V
      // 091: aload 5
      // 093: ldc "__vc"
      // 095: aload 4
      // 097: getfield com/umeng/analytics/process/UMProcessDBHelper$a.h Ljava/lang/String;
      // 09a: invokevirtual android/content/ContentValues.put (Ljava/lang/String;Ljava/lang/String;)V
      // 09d: aload 5
      // 09f: ldc "__s"
      // 0a1: aload 4
      // 0a3: getfield com/umeng/analytics/process/UMProcessDBHelper$a.d Ljava/lang/String;
      // 0a6: invokevirtual android/content/ContentValues.put (Ljava/lang/String;Ljava/lang/String;)V
      // 0a9: aload 3
      // 0aa: ldc "__et_p"
      // 0ac: aconst_null
      // 0ad: aload 5
      // 0af: invokevirtual android/database/sqlite/SQLiteDatabase.insert (Ljava/lang/String;Ljava/lang/String;Landroid/content/ContentValues;)J
      // 0b2: pop2
      // 0b3: goto 034
      // 0b6: aload 3
      // 0b7: invokevirtual android/database/sqlite/SQLiteDatabase.setTransactionSuccessful ()V
      // 0ba: aload 3
      // 0bb: ifnull 0c2
      // 0be: aload 3
      // 0bf: invokevirtual android/database/sqlite/SQLiteDatabase.endTransaction ()V
      // 0c2: aload 0
      // 0c3: getfield com/umeng/analytics/process/UMProcessDBHelper.mContext Landroid/content/Context;
      // 0c6: invokestatic com/umeng/analytics/process/c.a (Landroid/content/Context;)Lcom/umeng/analytics/process/c;
      // 0c9: aload 1
      // 0ca: invokevirtual com/umeng/analytics/process/c.b (Ljava/lang/String;)V
      // 0cd: bipush 1
      // 0ce: ireturn
      // 0cf: astore 2
      // 0d0: goto 0db
      // 0d3: astore 2
      // 0d4: goto 0f0
      // 0d7: astore 2
      // 0d8: aload 4
      // 0da: astore 3
      // 0db: aload 3
      // 0dc: ifnull 0e3
      // 0df: aload 3
      // 0e0: invokevirtual android/database/sqlite/SQLiteDatabase.endTransaction ()V
      // 0e3: aload 0
      // 0e4: getfield com/umeng/analytics/process/UMProcessDBHelper.mContext Landroid/content/Context;
      // 0e7: invokestatic com/umeng/analytics/process/c.a (Landroid/content/Context;)Lcom/umeng/analytics/process/c;
      // 0ea: aload 1
      // 0eb: invokevirtual com/umeng/analytics/process/c.b (Ljava/lang/String;)V
      // 0ee: aload 2
      // 0ef: athrow
      // 0f0: aload 3
      // 0f1: ifnull 0f8
      // 0f4: aload 3
      // 0f5: invokevirtual android/database/sqlite/SQLiteDatabase.endTransaction ()V
      // 0f8: aload 0
      // 0f9: getfield com/umeng/analytics/process/UMProcessDBHelper.mContext Landroid/content/Context;
      // 0fc: invokestatic com/umeng/analytics/process/c.a (Landroid/content/Context;)Lcom/umeng/analytics/process/c;
      // 0ff: aload 1
      // 100: invokevirtual com/umeng/analytics/process/c.b (Ljava/lang/String;)V
      // 103: bipush 0
      // 104: ireturn
      // 105: bipush 1
      // 106: ireturn
      // 107: astore 2
      // 108: aload 5
      // 10a: astore 3
      // 10b: goto 0f0
      // 10e: astore 4
      // 110: goto 034
      // 113: astore 2
      // 114: goto 0c2
      // 117: astore 3
      // 118: goto 0e3
      // 11b: astore 2
      // 11c: goto 0f8
   }

   private boolean processIsService(Context var1) {
      ComponentName var2 = new ComponentName(var1, this.mContext.getClass());
      PackageManager var4 = var1.getPackageManager();

      try {
         var5 = var4.getServiceInfo(var2, 0);
      } catch (Exception var3) {
         return false;
      }

      return var5 != null;
   }

   private void processToMain(String var1) {
      if (this.dbIsExists(var1)) {
         List var2 = this.readEventByProcess(var1);
         if (!var2.isEmpty()) {
            if (this.insertEvents_("_main_", var2)) {
               this.deleteEventDatas(var1, null, var2);
            }
         }
      }
   }

   private List<UMProcessDBHelper.a> readEventByProcess(String param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: new java/util/ArrayList
      // 003: dup
      // 004: invokespecial java/util/ArrayList.<init> ()V
      // 007: astore 7
      // 009: aconst_null
      // 00a: astore 4
      // 00c: aload 0
      // 00d: getfield com/umeng/analytics/process/UMProcessDBHelper.mContext Landroid/content/Context;
      // 010: invokestatic com/umeng/analytics/process/c.a (Landroid/content/Context;)Lcom/umeng/analytics/process/c;
      // 013: aload 1
      // 014: invokevirtual com/umeng/analytics/process/c.a (Ljava/lang/String;)Landroid/database/sqlite/SQLiteDatabase;
      // 017: astore 2
      // 018: aload 2
      // 019: invokevirtual android/database/sqlite/SQLiteDatabase.beginTransaction ()V
      // 01c: aload 2
      // 01d: ldc "__et_p"
      // 01f: aconst_null
      // 020: aconst_null
      // 021: aconst_null
      // 022: aconst_null
      // 023: aconst_null
      // 024: aconst_null
      // 025: invokevirtual android/database/sqlite/SQLiteDatabase.query (Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;
      // 028: astore 3
      // 029: aload 3
      // 02a: ifnull 12d
      // 02d: aload 2
      // 02e: astore 4
      // 030: aload 3
      // 031: astore 5
      // 033: aload 3
      // 034: invokeinterface android/database/Cursor.moveToNext ()Z 1
      // 039: ifeq 12d
      // 03c: aload 2
      // 03d: astore 4
      // 03f: aload 3
      // 040: astore 5
      // 042: new com/umeng/analytics/process/UMProcessDBHelper$a
      // 045: astore 6
      // 047: aload 2
      // 048: astore 4
      // 04a: aload 3
      // 04b: astore 5
      // 04d: aload 6
      // 04f: aload 0
      // 050: aconst_null
      // 051: invokespecial com/umeng/analytics/process/UMProcessDBHelper$a.<init> (Lcom/umeng/analytics/process/UMProcessDBHelper;Lcom/umeng/analytics/process/UMProcessDBHelper$1;)V
      // 054: aload 2
      // 055: astore 4
      // 057: aload 3
      // 058: astore 5
      // 05a: aload 6
      // 05c: aload 3
      // 05d: bipush 0
      // 05e: invokeinterface android/database/Cursor.getInt (I)I 2
      // 063: putfield com/umeng/analytics/process/UMProcessDBHelper$a.a I
      // 066: aload 2
      // 067: astore 4
      // 069: aload 3
      // 06a: astore 5
      // 06c: aload 6
      // 06e: aload 3
      // 06f: aload 3
      // 070: ldc "__i"
      // 072: invokeinterface android/database/Cursor.getColumnIndex (Ljava/lang/String;)I 2
      // 077: invokeinterface android/database/Cursor.getString (I)Ljava/lang/String; 2
      // 07c: putfield com/umeng/analytics/process/UMProcessDBHelper$a.b Ljava/lang/String;
      // 07f: aload 2
      // 080: astore 4
      // 082: aload 3
      // 083: astore 5
      // 085: aload 6
      // 087: aload 3
      // 088: aload 3
      // 089: ldc "__e"
      // 08b: invokeinterface android/database/Cursor.getColumnIndex (Ljava/lang/String;)I 2
      // 090: invokeinterface android/database/Cursor.getString (I)Ljava/lang/String; 2
      // 095: putfield com/umeng/analytics/process/UMProcessDBHelper$a.c Ljava/lang/String;
      // 098: aload 2
      // 099: astore 4
      // 09b: aload 3
      // 09c: astore 5
      // 09e: aload 6
      // 0a0: aload 3
      // 0a1: aload 3
      // 0a2: ldc "__s"
      // 0a4: invokeinterface android/database/Cursor.getColumnIndex (Ljava/lang/String;)I 2
      // 0a9: invokeinterface android/database/Cursor.getString (I)Ljava/lang/String; 2
      // 0ae: putfield com/umeng/analytics/process/UMProcessDBHelper$a.d Ljava/lang/String;
      // 0b1: aload 2
      // 0b2: astore 4
      // 0b4: aload 3
      // 0b5: astore 5
      // 0b7: aload 6
      // 0b9: aload 3
      // 0ba: aload 3
      // 0bb: ldc "__t"
      // 0bd: invokeinterface android/database/Cursor.getColumnIndex (Ljava/lang/String;)I 2
      // 0c2: invokeinterface android/database/Cursor.getInt (I)I 2
      // 0c7: putfield com/umeng/analytics/process/UMProcessDBHelper$a.e I
      // 0ca: aload 2
      // 0cb: astore 4
      // 0cd: aload 3
      // 0ce: astore 5
      // 0d0: aload 6
      // 0d2: aload 3
      // 0d3: aload 3
      // 0d4: ldc "__pn"
      // 0d6: invokeinterface android/database/Cursor.getColumnIndex (Ljava/lang/String;)I 2
      // 0db: invokeinterface android/database/Cursor.getString (I)Ljava/lang/String; 2
      // 0e0: putfield com/umeng/analytics/process/UMProcessDBHelper$a.f Ljava/lang/String;
      // 0e3: aload 2
      // 0e4: astore 4
      // 0e6: aload 3
      // 0e7: astore 5
      // 0e9: aload 6
      // 0eb: aload 3
      // 0ec: aload 3
      // 0ed: ldc "__av"
      // 0ef: invokeinterface android/database/Cursor.getColumnIndex (Ljava/lang/String;)I 2
      // 0f4: invokeinterface android/database/Cursor.getString (I)Ljava/lang/String; 2
      // 0f9: putfield com/umeng/analytics/process/UMProcessDBHelper$a.g Ljava/lang/String;
      // 0fc: aload 2
      // 0fd: astore 4
      // 0ff: aload 3
      // 100: astore 5
      // 102: aload 6
      // 104: aload 3
      // 105: aload 3
      // 106: ldc "__vc"
      // 108: invokeinterface android/database/Cursor.getColumnIndex (Ljava/lang/String;)I 2
      // 10d: invokeinterface android/database/Cursor.getString (I)Ljava/lang/String; 2
      // 112: putfield com/umeng/analytics/process/UMProcessDBHelper$a.h Ljava/lang/String;
      // 115: aload 2
      // 116: astore 4
      // 118: aload 3
      // 119: astore 5
      // 11b: aload 7
      // 11d: aload 6
      // 11f: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 124: pop
      // 125: goto 02d
      // 128: astore 6
      // 12a: goto 155
      // 12d: aload 3
      // 12e: ifnull 137
      // 131: aload 3
      // 132: invokeinterface android/database/Cursor.close ()V 1
      // 137: aload 2
      // 138: ifnull 172
      // 13b: goto 16e
      // 13e: astore 3
      // 13f: goto 188
      // 142: astore 6
      // 144: aconst_null
      // 145: astore 3
      // 146: goto 155
      // 149: astore 3
      // 14a: aconst_null
      // 14b: astore 2
      // 14c: goto 188
      // 14f: astore 6
      // 151: aconst_null
      // 152: astore 3
      // 153: aconst_null
      // 154: astore 2
      // 155: aload 2
      // 156: astore 4
      // 158: aload 3
      // 159: astore 5
      // 15b: aload 6
      // 15d: invokevirtual java/lang/Exception.printStackTrace ()V
      // 160: aload 3
      // 161: ifnull 16a
      // 164: aload 3
      // 165: invokeinterface android/database/Cursor.close ()V 1
      // 16a: aload 2
      // 16b: ifnull 172
      // 16e: aload 2
      // 16f: invokevirtual android/database/sqlite/SQLiteDatabase.endTransaction ()V
      // 172: aload 0
      // 173: getfield com/umeng/analytics/process/UMProcessDBHelper.mContext Landroid/content/Context;
      // 176: invokestatic com/umeng/analytics/process/c.a (Landroid/content/Context;)Lcom/umeng/analytics/process/c;
      // 179: aload 1
      // 17a: invokevirtual com/umeng/analytics/process/c.b (Ljava/lang/String;)V
      // 17d: aload 7
      // 17f: areturn
      // 180: astore 3
      // 181: aload 4
      // 183: astore 2
      // 184: aload 5
      // 186: astore 4
      // 188: aload 4
      // 18a: ifnull 194
      // 18d: aload 4
      // 18f: invokeinterface android/database/Cursor.close ()V 1
      // 194: aload 2
      // 195: ifnull 19c
      // 198: aload 2
      // 199: invokevirtual android/database/sqlite/SQLiteDatabase.endTransaction ()V
      // 19c: aload 0
      // 19d: getfield com/umeng/analytics/process/UMProcessDBHelper.mContext Landroid/content/Context;
      // 1a0: invokestatic com/umeng/analytics/process/c.a (Landroid/content/Context;)Lcom/umeng/analytics/process/c;
      // 1a3: aload 1
      // 1a4: invokevirtual com/umeng/analytics/process/c.b (Ljava/lang/String;)V
      // 1a7: aload 3
      // 1a8: athrow
      // 1a9: astore 2
      // 1aa: goto 172
      // 1ad: astore 2
      // 1ae: goto 19c
   }

   public void createDBByProcess(String var1) {
      try {
         c.a(this.mContext).a(var1);
         c.a(this.mContext).b(var1);
      } catch (Exception var2) {
         var2.printStackTrace();
      }
   }

   public void deleteEventDatas(String param1, String param2, List<UMProcessDBHelper.a> param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 1
      // 01: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
      // 04: ifeq 08
      // 07: return
      // 08: aconst_null
      // 09: astore 6
      // 0b: aload 0
      // 0c: getfield com/umeng/analytics/process/UMProcessDBHelper.mContext Landroid/content/Context;
      // 0f: invokestatic com/umeng/analytics/process/c.a (Landroid/content/Context;)Lcom/umeng/analytics/process/c;
      // 12: aload 1
      // 13: invokevirtual com/umeng/analytics/process/c.a (Ljava/lang/String;)Landroid/database/sqlite/SQLiteDatabase;
      // 16: astore 2
      // 17: aload 2
      // 18: invokevirtual android/database/sqlite/SQLiteDatabase.beginTransaction ()V
      // 1b: aload 3
      // 1c: invokeinterface java/util/List.size ()I 1
      // 21: istore 5
      // 23: aload 3
      // 24: ifnull 6c
      // 27: iload 5
      // 29: ifle 6c
      // 2c: bipush 0
      // 2d: istore 4
      // 2f: iload 4
      // 31: iload 5
      // 33: if_icmpge 75
      // 36: new java/lang/StringBuilder
      // 39: astore 6
      // 3b: aload 6
      // 3d: invokespecial java/lang/StringBuilder.<init> ()V
      // 40: aload 6
      // 42: ldc_w "delete from __et_p where rowid="
      // 45: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 48: pop
      // 49: aload 6
      // 4b: aload 3
      // 4c: iload 4
      // 4e: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 53: checkcast com/umeng/analytics/process/UMProcessDBHelper$a
      // 56: getfield com/umeng/analytics/process/UMProcessDBHelper$a.a I
      // 59: invokevirtual java/lang/StringBuilder.append (I)Ljava/lang/StringBuilder;
      // 5c: pop
      // 5d: aload 2
      // 5e: aload 6
      // 60: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 63: invokevirtual android/database/sqlite/SQLiteDatabase.execSQL (Ljava/lang/String;)V
      // 66: iinc 4 1
      // 69: goto 2f
      // 6c: aload 2
      // 6d: ldc "__et_p"
      // 6f: aconst_null
      // 70: aconst_null
      // 71: invokevirtual android/database/sqlite/SQLiteDatabase.delete (Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I
      // 74: pop
      // 75: aload 2
      // 76: invokevirtual android/database/sqlite/SQLiteDatabase.setTransactionSuccessful ()V
      // 79: aload 2
      // 7a: ifnull b0
      // 7d: aload 2
      // 7e: invokevirtual android/database/sqlite/SQLiteDatabase.endTransaction ()V
      // 81: goto b0
      // 84: astore 3
      // 85: goto 8f
      // 88: astore 3
      // 89: goto a8
      // 8c: astore 3
      // 8d: aconst_null
      // 8e: astore 2
      // 8f: aload 2
      // 90: ifnull 97
      // 93: aload 2
      // 94: invokevirtual android/database/sqlite/SQLiteDatabase.endTransaction ()V
      // 97: aload 0
      // 98: getfield com/umeng/analytics/process/UMProcessDBHelper.mContext Landroid/content/Context;
      // 9b: invokestatic com/umeng/analytics/process/c.a (Landroid/content/Context;)Lcom/umeng/analytics/process/c;
      // 9e: aload 1
      // 9f: invokevirtual com/umeng/analytics/process/c.b (Ljava/lang/String;)V
      // a2: aload 3
      // a3: athrow
      // a4: astore 2
      // a5: aload 6
      // a7: astore 2
      // a8: aload 2
      // a9: ifnull b0
      // ac: aload 2
      // ad: invokevirtual android/database/sqlite/SQLiteDatabase.endTransaction ()V
      // b0: aload 0
      // b1: getfield com/umeng/analytics/process/UMProcessDBHelper.mContext Landroid/content/Context;
      // b4: invokestatic com/umeng/analytics/process/c.a (Landroid/content/Context;)Lcom/umeng/analytics/process/c;
      // b7: aload 1
      // b8: invokevirtual com/umeng/analytics/process/c.b (Ljava/lang/String;)V
      // bb: return
   }

   public void deleteMainProcessEventDatasByIds(List<Integer> param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aconst_null
      // 01: astore 2
      // 02: aconst_null
      // 03: astore 4
      // 05: aload 0
      // 06: getfield com/umeng/analytics/process/UMProcessDBHelper.mContext Landroid/content/Context;
      // 09: invokestatic com/umeng/analytics/process/c.a (Landroid/content/Context;)Lcom/umeng/analytics/process/c;
      // 0c: ldc_w "_main_"
      // 0f: invokevirtual com/umeng/analytics/process/c.a (Ljava/lang/String;)Landroid/database/sqlite/SQLiteDatabase;
      // 12: astore 3
      // 13: aload 3
      // 14: astore 4
      // 16: aload 3
      // 17: astore 2
      // 18: aload 3
      // 19: invokevirtual android/database/sqlite/SQLiteDatabase.beginTransaction ()V
      // 1c: aload 3
      // 1d: astore 4
      // 1f: aload 3
      // 20: astore 2
      // 21: aload 1
      // 22: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 27: astore 1
      // 28: aload 3
      // 29: astore 4
      // 2b: aload 3
      // 2c: astore 2
      // 2d: aload 1
      // 2e: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 33: ifeq 5b
      // 36: aload 3
      // 37: astore 4
      // 39: aload 3
      // 3a: astore 2
      // 3b: aload 3
      // 3c: ldc "__et_p"
      // 3e: ldc_w "id=?"
      // 41: bipush 1
      // 42: anewarray 351
      // 45: dup
      // 46: bipush 0
      // 47: aload 1
      // 48: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 4d: checkcast java/lang/Integer
      // 50: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 53: aastore
      // 54: invokevirtual android/database/sqlite/SQLiteDatabase.delete (Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I
      // 57: pop
      // 58: goto 28
      // 5b: aload 3
      // 5c: astore 4
      // 5e: aload 3
      // 5f: astore 2
      // 60: aload 3
      // 61: invokevirtual android/database/sqlite/SQLiteDatabase.setTransactionSuccessful ()V
      // 64: aload 3
      // 65: ifnull 90
      // 68: aload 3
      // 69: astore 2
      // 6a: goto 8c
      // 6d: astore 1
      // 6e: aload 4
      // 70: ifnull 78
      // 73: aload 4
      // 75: invokevirtual android/database/sqlite/SQLiteDatabase.endTransaction ()V
      // 78: aload 0
      // 79: getfield com/umeng/analytics/process/UMProcessDBHelper.mContext Landroid/content/Context;
      // 7c: invokestatic com/umeng/analytics/process/c.a (Landroid/content/Context;)Lcom/umeng/analytics/process/c;
      // 7f: ldc_w "_main_"
      // 82: invokevirtual com/umeng/analytics/process/c.b (Ljava/lang/String;)V
      // 85: aload 1
      // 86: athrow
      // 87: astore 1
      // 88: aload 2
      // 89: ifnull 90
      // 8c: aload 2
      // 8d: invokevirtual android/database/sqlite/SQLiteDatabase.endTransaction ()V
      // 90: aload 0
      // 91: getfield com/umeng/analytics/process/UMProcessDBHelper.mContext Landroid/content/Context;
      // 94: invokestatic com/umeng/analytics/process/c.a (Landroid/content/Context;)Lcom/umeng/analytics/process/c;
      // 97: ldc_w "_main_"
      // 9a: invokevirtual com/umeng/analytics/process/c.b (Ljava/lang/String;)V
      // 9d: return
   }

   public void insertEvents(String var1, JSONArray var2) {
      if (AnalyticsConstants.SUB_PROCESS_EVENT) {
         if (!TextUtils.isEmpty(var1)) {
            this.insertEvents_(var1, this.datasAdapter(var1, var2));
         }
      }
   }

   public void insertEventsInSubProcess(String var1, JSONArray var2) {
      if (AnalyticsConstants.SUB_PROCESS_EVENT) {
         if (!TextUtils.isEmpty(var1)) {
            File var3 = new File(b.b(this.mContext, var1));
            if (var3.exists()) {
               this.mFileLock.doFileOperateion(var3, this.ekvCallBack, var2);
            } else {
               this.insertEvents(var1, var2);
            }
         }
      }
   }

   public void processDBToMain() {
      try {
         String var1 = b.a(this.mContext);
         UMProcessDBHelper.ProcessToMainCallback var2 = new UMProcessDBHelper.ProcessToMainCallback(this);
         DBFileTraversalUtil.a var3 = new DBFileTraversalUtil.a(this) {
            final UMProcessDBHelper a;

            {
               this.a = var1;
            }

            @Override
            public void a() {
               if (AnalyticsConstants.SUB_PROCESS_EVENT) {
                  UMWorkDispatch.sendEvent(this.a.mContext, 36946, UMProcessDBDatasSender.getInstance(this.a.mContext), null);
               }
            }
         };
         DBFileTraversalUtil.traverseDBFiles(var1, var2, var3);
      } catch (Exception var4) {
      }
   }

   public JSONObject readMainEvents(long param1, List<Integer> param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: new org/json/JSONObject
      // 003: dup
      // 004: invokespecial org/json/JSONObject.<init> ()V
      // 007: astore 15
      // 009: aconst_null
      // 00a: astore 11
      // 00c: aconst_null
      // 00d: astore 9
      // 00f: aconst_null
      // 010: astore 8
      // 012: aconst_null
      // 013: astore 12
      // 015: aload 0
      // 016: getfield com/umeng/analytics/process/UMProcessDBHelper.mContext Landroid/content/Context;
      // 019: invokestatic com/umeng/analytics/process/c.a (Landroid/content/Context;)Lcom/umeng/analytics/process/c;
      // 01c: ldc_w "_main_"
      // 01f: invokevirtual com/umeng/analytics/process/c.a (Ljava/lang/String;)Landroid/database/sqlite/SQLiteDatabase;
      // 022: astore 10
      // 024: aload 12
      // 026: astore 8
      // 028: aload 11
      // 02a: astore 9
      // 02c: aload 10
      // 02e: invokevirtual android/database/sqlite/SQLiteDatabase.beginTransaction ()V
      // 031: aload 12
      // 033: astore 8
      // 035: aload 11
      // 037: astore 9
      // 039: aload 10
      // 03b: ldc "__et_p"
      // 03d: aconst_null
      // 03e: aconst_null
      // 03f: aconst_null
      // 040: aconst_null
      // 041: aconst_null
      // 042: aconst_null
      // 043: invokevirtual android/database/sqlite/SQLiteDatabase.query (Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;
      // 046: astore 11
      // 048: aload 11
      // 04a: ifnull 3ca
      // 04d: aload 11
      // 04f: astore 8
      // 051: aload 11
      // 053: astore 9
      // 055: new org/json/JSONObject
      // 058: astore 16
      // 05a: aload 11
      // 05c: astore 8
      // 05e: aload 11
      // 060: astore 9
      // 062: aload 16
      // 064: invokespecial org/json/JSONObject.<init> ()V
      // 067: ldc_w ""
      // 06a: astore 13
      // 06c: aload 11
      // 06e: astore 8
      // 070: aload 11
      // 072: astore 9
      // 074: aload 11
      // 076: invokeinterface android/database/Cursor.moveToNext ()Z 1
      // 07b: ifeq 2d1
      // 07e: aload 11
      // 080: astore 8
      // 082: aload 11
      // 084: astore 9
      // 086: aload 11
      // 088: aload 11
      // 08a: ldc "id"
      // 08c: invokeinterface android/database/Cursor.getColumnIndex (Ljava/lang/String;)I 2
      // 091: invokeinterface android/database/Cursor.getInt (I)I 2
      // 096: istore 4
      // 098: aload 11
      // 09a: astore 8
      // 09c: aload 11
      // 09e: astore 9
      // 0a0: aload 11
      // 0a2: aload 11
      // 0a4: ldc "__t"
      // 0a6: invokeinterface android/database/Cursor.getColumnIndex (Ljava/lang/String;)I 2
      // 0ab: invokeinterface android/database/Cursor.getInt (I)I 2
      // 0b0: istore 5
      // 0b2: aload 11
      // 0b4: astore 8
      // 0b6: aload 11
      // 0b8: astore 9
      // 0ba: aload 11
      // 0bc: aload 11
      // 0be: ldc "__i"
      // 0c0: invokeinterface android/database/Cursor.getColumnIndex (Ljava/lang/String;)I 2
      // 0c5: invokeinterface android/database/Cursor.getString (I)Ljava/lang/String; 2
      // 0ca: astore 17
      // 0cc: aload 11
      // 0ce: astore 8
      // 0d0: aload 11
      // 0d2: astore 9
      // 0d4: aload 11
      // 0d6: aload 11
      // 0d8: ldc "__s"
      // 0da: invokeinterface android/database/Cursor.getColumnIndex (Ljava/lang/String;)I 2
      // 0df: invokeinterface android/database/Cursor.getString (I)Ljava/lang/String; 2
      // 0e4: astore 20
      // 0e6: aload 11
      // 0e8: astore 8
      // 0ea: aload 11
      // 0ec: astore 9
      // 0ee: aload 11
      // 0f0: aload 11
      // 0f2: ldc "__pn"
      // 0f4: invokeinterface android/database/Cursor.getColumnIndex (Ljava/lang/String;)I 2
      // 0f9: invokeinterface android/database/Cursor.getString (I)Ljava/lang/String; 2
      // 0fe: astore 19
      // 100: aload 11
      // 102: astore 8
      // 104: aload 11
      // 106: astore 9
      // 108: aload 11
      // 10a: aload 11
      // 10c: ldc "__av"
      // 10e: invokeinterface android/database/Cursor.getColumnIndex (Ljava/lang/String;)I 2
      // 113: invokeinterface android/database/Cursor.getString (I)Ljava/lang/String; 2
      // 118: astore 14
      // 11a: aload 11
      // 11c: astore 8
      // 11e: aload 11
      // 120: astore 9
      // 122: aload 17
      // 124: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
      // 127: ifeq 12d
      // 12a: goto 06c
      // 12d: aload 13
      // 12f: astore 12
      // 131: aload 11
      // 133: astore 8
      // 135: aload 11
      // 137: astore 9
      // 139: aload 13
      // 13b: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
      // 13e: ifeq 145
      // 141: aload 14
      // 143: astore 12
      // 145: aload 11
      // 147: astore 8
      // 149: aload 11
      // 14b: astore 9
      // 14d: aload 20
      // 14f: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
      // 152: ifne 2ca
      // 155: iload 5
      // 157: sipush 2049
      // 15a: if_icmpne 2ca
      // 15d: aload 11
      // 15f: astore 8
      // 161: aload 11
      // 163: astore 9
      // 165: new org/json/JSONObject
      // 168: astore 18
      // 16a: aload 11
      // 16c: astore 8
      // 16e: aload 11
      // 170: astore 9
      // 172: aload 18
      // 174: invokestatic com/umeng/common/a.a ()Lcom/umeng/common/a;
      // 177: aload 20
      // 179: invokevirtual com/umeng/common/a.b (Ljava/lang/String;)Ljava/lang/String;
      // 17c: invokespecial org/json/JSONObject.<init> (Ljava/lang/String;)V
      // 17f: aload 11
      // 181: astore 8
      // 183: aload 11
      // 185: astore 9
      // 187: aload 18
      // 189: ldc_w "pn"
      // 18c: invokevirtual org/json/JSONObject.optString (Ljava/lang/String;)Ljava/lang/String;
      // 18f: astore 13
      // 191: aload 11
      // 193: astore 8
      // 195: aload 11
      // 197: astore 9
      // 199: aload 13
      // 19b: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
      // 19e: ifne 1b4
      // 1a1: aload 11
      // 1a3: astore 8
      // 1a5: aload 11
      // 1a7: astore 9
      // 1a9: ldc_w "unknown"
      // 1ac: aload 13
      // 1ae: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 1b1: ifeq 21a
      // 1b4: aload 11
      // 1b6: astore 8
      // 1b8: aload 11
      // 1ba: astore 9
      // 1bc: new java/lang/StringBuilder
      // 1bf: astore 13
      // 1c1: aload 11
      // 1c3: astore 8
      // 1c5: aload 11
      // 1c7: astore 9
      // 1c9: aload 13
      // 1cb: invokespecial java/lang/StringBuilder.<init> ()V
      // 1ce: aload 11
      // 1d0: astore 8
      // 1d2: aload 11
      // 1d4: astore 9
      // 1d6: aload 13
      // 1d8: aload 0
      // 1d9: getfield com/umeng/analytics/process/UMProcessDBHelper.mContext Landroid/content/Context;
      // 1dc: invokevirtual android/content/Context.getPackageName ()Ljava/lang/String;
      // 1df: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 1e2: pop
      // 1e3: aload 11
      // 1e5: astore 8
      // 1e7: aload 11
      // 1e9: astore 9
      // 1eb: aload 13
      // 1ed: ldc_w ":"
      // 1f0: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 1f3: pop
      // 1f4: aload 11
      // 1f6: astore 8
      // 1f8: aload 11
      // 1fa: astore 9
      // 1fc: aload 13
      // 1fe: aload 19
      // 200: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 203: pop
      // 204: aload 11
      // 206: astore 8
      // 208: aload 11
      // 20a: astore 9
      // 20c: aload 18
      // 20e: ldc_w "pn"
      // 211: aload 13
      // 213: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 216: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 219: pop
      // 21a: aload 11
      // 21c: astore 8
      // 21e: aload 11
      // 220: astore 9
      // 222: aload 16
      // 224: aload 17
      // 226: invokevirtual org/json/JSONObject.has (Ljava/lang/String;)Z
      // 229: ifeq 240
      // 22c: aload 11
      // 22e: astore 8
      // 230: aload 11
      // 232: astore 9
      // 234: aload 16
      // 236: aload 17
      // 238: invokevirtual org/json/JSONObject.optJSONArray (Ljava/lang/String;)Lorg/json/JSONArray;
      // 23b: astore 13
      // 23d: goto 251
      // 240: aload 11
      // 242: astore 8
      // 244: aload 11
      // 246: astore 9
      // 248: new org/json/JSONArray
      // 24b: dup
      // 24c: invokespecial org/json/JSONArray.<init> ()V
      // 24f: astore 13
      // 251: aload 11
      // 253: astore 8
      // 255: aload 11
      // 257: astore 9
      // 259: aload 13
      // 25b: invokestatic com/umeng/analytics/pro/q.a (Lorg/json/JSONArray;)J
      // 25e: lstore 6
      // 260: aload 11
      // 262: astore 8
      // 264: aload 11
      // 266: astore 9
      // 268: aload 18
      // 26a: invokestatic com/umeng/analytics/pro/q.a (Lorg/json/JSONObject;)J
      // 26d: lload 6
      // 26f: ladd
      // 270: lload 1
      // 271: lcmp
      // 272: ifle 278
      // 275: goto 2d1
      // 278: aload 11
      // 27a: astore 8
      // 27c: aload 11
      // 27e: astore 9
      // 280: aload 12
      // 282: aload 14
      // 284: invokevirtual java/lang/String.equalsIgnoreCase (Ljava/lang/String;)Z
      // 287: ifne 28d
      // 28a: goto 2d1
      // 28d: aload 11
      // 28f: astore 8
      // 291: aload 11
      // 293: astore 9
      // 295: aload 3
      // 296: iload 4
      // 298: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 29b: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 2a0: pop
      // 2a1: aload 11
      // 2a3: astore 8
      // 2a5: aload 11
      // 2a7: astore 9
      // 2a9: aload 13
      // 2ab: aload 18
      // 2ad: invokevirtual org/json/JSONArray.put (Ljava/lang/Object;)Lorg/json/JSONArray;
      // 2b0: pop
      // 2b1: aload 11
      // 2b3: astore 8
      // 2b5: aload 11
      // 2b7: astore 9
      // 2b9: aload 16
      // 2bb: aload 17
      // 2bd: aload 13
      // 2bf: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 2c2: pop
      // 2c3: aload 12
      // 2c5: astore 13
      // 2c7: goto 06c
      // 2ca: aload 12
      // 2cc: astore 13
      // 2ce: goto 06c
      // 2d1: aload 11
      // 2d3: astore 8
      // 2d5: aload 11
      // 2d7: astore 9
      // 2d9: aload 16
      // 2db: invokevirtual org/json/JSONObject.length ()I
      // 2de: ifle 3ca
      // 2e1: aload 11
      // 2e3: astore 8
      // 2e5: aload 11
      // 2e7: astore 9
      // 2e9: new org/json/JSONArray
      // 2ec: astore 17
      // 2ee: aload 11
      // 2f0: astore 8
      // 2f2: aload 11
      // 2f4: astore 9
      // 2f6: aload 17
      // 2f8: invokespecial org/json/JSONArray.<init> ()V
      // 2fb: aload 11
      // 2fd: astore 8
      // 2ff: aload 11
      // 301: astore 9
      // 303: aload 16
      // 305: invokevirtual org/json/JSONObject.keys ()Ljava/util/Iterator;
      // 308: astore 13
      // 30a: aload 11
      // 30c: astore 8
      // 30e: aload 11
      // 310: astore 9
      // 312: aload 13
      // 314: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 319: ifeq 3a7
      // 31c: aload 11
      // 31e: astore 8
      // 320: aload 11
      // 322: astore 9
      // 324: new org/json/JSONObject
      // 327: astore 3
      // 328: aload 11
      // 32a: astore 8
      // 32c: aload 11
      // 32e: astore 9
      // 330: aload 3
      // 331: invokespecial org/json/JSONObject.<init> ()V
      // 334: aload 11
      // 336: astore 8
      // 338: aload 11
      // 33a: astore 9
      // 33c: aload 13
      // 33e: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 343: checkcast java/lang/String
      // 346: astore 12
      // 348: aload 11
      // 34a: astore 8
      // 34c: aload 11
      // 34e: astore 9
      // 350: aload 16
      // 352: aload 12
      // 354: invokevirtual org/json/JSONObject.optString (Ljava/lang/String;)Ljava/lang/String;
      // 357: astore 14
      // 359: aload 11
      // 35b: astore 8
      // 35d: aload 11
      // 35f: astore 9
      // 361: new org/json/JSONArray
      // 364: astore 18
      // 366: aload 11
      // 368: astore 8
      // 36a: aload 11
      // 36c: astore 9
      // 36e: aload 18
      // 370: aload 14
      // 372: invokespecial org/json/JSONArray.<init> (Ljava/lang/String;)V
      // 375: aload 11
      // 377: astore 8
      // 379: aload 11
      // 37b: astore 9
      // 37d: aload 3
      // 37e: aload 12
      // 380: aload 18
      // 382: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 385: pop
      // 386: aload 11
      // 388: astore 8
      // 38a: aload 11
      // 38c: astore 9
      // 38e: aload 3
      // 38f: invokevirtual org/json/JSONObject.length ()I
      // 392: ifle 30a
      // 395: aload 11
      // 397: astore 8
      // 399: aload 11
      // 39b: astore 9
      // 39d: aload 17
      // 39f: aload 3
      // 3a0: invokevirtual org/json/JSONArray.put (Ljava/lang/Object;)Lorg/json/JSONArray;
      // 3a3: pop
      // 3a4: goto 30a
      // 3a7: aload 11
      // 3a9: astore 8
      // 3ab: aload 11
      // 3ad: astore 9
      // 3af: aload 17
      // 3b1: invokevirtual org/json/JSONArray.length ()I
      // 3b4: ifle 3ca
      // 3b7: aload 11
      // 3b9: astore 8
      // 3bb: aload 11
      // 3bd: astore 9
      // 3bf: aload 15
      // 3c1: ldc_w "ekv"
      // 3c4: aload 17
      // 3c6: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 3c9: pop
      // 3ca: aload 11
      // 3cc: astore 8
      // 3ce: aload 11
      // 3d0: astore 9
      // 3d2: aload 10
      // 3d4: invokevirtual android/database/sqlite/SQLiteDatabase.setTransactionSuccessful ()V
      // 3d7: aload 11
      // 3d9: ifnull 3e3
      // 3dc: aload 11
      // 3de: invokeinterface android/database/Cursor.close ()V 1
      // 3e3: aload 10
      // 3e5: ifnull 43b
      // 3e8: aload 10
      // 3ea: invokevirtual android/database/sqlite/SQLiteDatabase.endTransaction ()V
      // 3ed: goto 43b
      // 3f0: astore 3
      // 3f1: aload 10
      // 3f3: astore 9
      // 3f5: goto 457
      // 3f8: astore 3
      // 3f9: aload 9
      // 3fb: astore 3
      // 3fc: aload 10
      // 3fe: astore 8
      // 400: goto 411
      // 403: astore 3
      // 404: aconst_null
      // 405: astore 9
      // 407: goto 457
      // 40a: astore 3
      // 40b: aconst_null
      // 40c: astore 3
      // 40d: aload 9
      // 40f: astore 8
      // 411: ldc_w "MobclickRT"
      // 414: ldc_w "--->>> 构建子进程事件数据异常，清除数据库数据。"
      // 417: invokestatic com/umeng/commonsdk/debug/UMRTLog.e (Ljava/lang/String;Ljava/lang/String;)V
      // 41a: aload 8
      // 41c: ldc_w "delete from __et_p"
      // 41f: invokevirtual android/database/sqlite/SQLiteDatabase.execSQL (Ljava/lang/String;)V
      // 422: aload 8
      // 424: invokevirtual android/database/sqlite/SQLiteDatabase.setTransactionSuccessful ()V
      // 427: aload 3
      // 428: ifnull 431
      // 42b: aload 3
      // 42c: invokeinterface android/database/Cursor.close ()V 1
      // 431: aload 8
      // 433: ifnull 43b
      // 436: aload 8
      // 438: invokevirtual android/database/sqlite/SQLiteDatabase.endTransaction ()V
      // 43b: aload 0
      // 43c: getfield com/umeng/analytics/process/UMProcessDBHelper.mContext Landroid/content/Context;
      // 43f: invokestatic com/umeng/analytics/process/c.a (Landroid/content/Context;)Lcom/umeng/analytics/process/c;
      // 442: ldc_w "_main_"
      // 445: invokevirtual com/umeng/analytics/process/c.b (Ljava/lang/String;)V
      // 448: aload 15
      // 44a: areturn
      // 44b: astore 10
      // 44d: aload 8
      // 44f: astore 9
      // 451: aload 3
      // 452: astore 8
      // 454: aload 10
      // 456: astore 3
      // 457: aload 8
      // 459: ifnull 463
      // 45c: aload 8
      // 45e: invokeinterface android/database/Cursor.close ()V 1
      // 463: aload 9
      // 465: ifnull 46d
      // 468: aload 9
      // 46a: invokevirtual android/database/sqlite/SQLiteDatabase.endTransaction ()V
      // 46d: aload 0
      // 46e: getfield com/umeng/analytics/process/UMProcessDBHelper.mContext Landroid/content/Context;
      // 471: invokestatic com/umeng/analytics/process/c.a (Landroid/content/Context;)Lcom/umeng/analytics/process/c;
      // 474: ldc_w "_main_"
      // 477: invokevirtual com/umeng/analytics/process/c.b (Ljava/lang/String;)V
      // 47a: aload 3
      // 47b: athrow
      // 47c: astore 3
      // 47d: goto 43b
      // 480: astore 8
      // 482: goto 46d
   }

   public JSONObject readVersionInfoFromColumId(Integer param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aconst_null
      // 001: astore 7
      // 003: aconst_null
      // 004: astore 6
      // 006: aconst_null
      // 007: astore 3
      // 008: aconst_null
      // 009: astore 5
      // 00b: aload 0
      // 00c: getfield com/umeng/analytics/process/UMProcessDBHelper.mContext Landroid/content/Context;
      // 00f: invokestatic com/umeng/analytics/process/c.a (Landroid/content/Context;)Lcom/umeng/analytics/process/c;
      // 012: ldc_w "_main_"
      // 015: invokevirtual com/umeng/analytics/process/c.a (Ljava/lang/String;)Landroid/database/sqlite/SQLiteDatabase;
      // 018: astore 2
      // 019: aload 6
      // 01b: astore 3
      // 01c: aload 2
      // 01d: astore 4
      // 01f: aload 2
      // 020: invokevirtual android/database/sqlite/SQLiteDatabase.beginTransaction ()V
      // 023: aload 6
      // 025: astore 3
      // 026: aload 2
      // 027: astore 4
      // 029: aload 2
      // 02a: ldc "__et_p"
      // 02c: aconst_null
      // 02d: ldc_w "rowid=?"
      // 030: bipush 1
      // 031: anewarray 351
      // 034: dup
      // 035: bipush 0
      // 036: aload 1
      // 037: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 03a: aastore
      // 03b: aconst_null
      // 03c: aconst_null
      // 03d: aconst_null
      // 03e: invokevirtual android/database/sqlite/SQLiteDatabase.query (Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;
      // 041: astore 6
      // 043: aload 5
      // 045: astore 1
      // 046: aload 6
      // 048: ifnull 0b9
      // 04b: aload 5
      // 04d: astore 1
      // 04e: aload 6
      // 050: invokeinterface android/database/Cursor.moveToNext ()Z 1
      // 055: ifeq 0b9
      // 058: new org/json/JSONObject
      // 05b: astore 1
      // 05c: aload 1
      // 05d: invokespecial org/json/JSONObject.<init> ()V
      // 060: aload 6
      // 062: aload 6
      // 064: ldc "__av"
      // 066: invokeinterface android/database/Cursor.getColumnIndex (Ljava/lang/String;)I 2
      // 06b: invokeinterface android/database/Cursor.getString (I)Ljava/lang/String; 2
      // 070: astore 3
      // 071: aload 6
      // 073: aload 6
      // 075: ldc "__vc"
      // 077: invokeinterface android/database/Cursor.getColumnIndex (Ljava/lang/String;)I 2
      // 07c: invokeinterface android/database/Cursor.getString (I)Ljava/lang/String; 2
      // 081: astore 4
      // 083: aload 3
      // 084: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
      // 087: ifne 092
      // 08a: aload 1
      // 08b: ldc "__av"
      // 08d: aload 3
      // 08e: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 091: pop
      // 092: aload 4
      // 094: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
      // 097: ifne 0a3
      // 09a: aload 1
      // 09b: ldc "__vc"
      // 09d: aload 4
      // 09f: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 0a2: pop
      // 0a3: goto 0b9
      // 0a6: astore 5
      // 0a8: goto 0b6
      // 0ab: astore 1
      // 0ac: aload 6
      // 0ae: astore 3
      // 0af: goto 12a
      // 0b2: astore 5
      // 0b4: aconst_null
      // 0b5: astore 1
      // 0b6: goto 0f8
      // 0b9: aload 6
      // 0bb: ifnull 0c5
      // 0be: aload 6
      // 0c0: invokeinterface android/database/Cursor.close ()V 1
      // 0c5: aload 2
      // 0c6: ifnull 0cd
      // 0c9: aload 2
      // 0ca: invokevirtual android/database/sqlite/SQLiteDatabase.endTransaction ()V
      // 0cd: aload 0
      // 0ce: getfield com/umeng/analytics/process/UMProcessDBHelper.mContext Landroid/content/Context;
      // 0d1: invokestatic com/umeng/analytics/process/c.a (Landroid/content/Context;)Lcom/umeng/analytics/process/c;
      // 0d4: ldc_w "_main_"
      // 0d7: invokevirtual com/umeng/analytics/process/c.b (Ljava/lang/String;)V
      // 0da: goto 124
      // 0dd: astore 5
      // 0df: aconst_null
      // 0e0: astore 1
      // 0e1: aload 7
      // 0e3: astore 6
      // 0e5: goto 0f8
      // 0e8: astore 1
      // 0e9: aconst_null
      // 0ea: astore 2
      // 0eb: goto 12a
      // 0ee: astore 5
      // 0f0: aconst_null
      // 0f1: astore 2
      // 0f2: aconst_null
      // 0f3: astore 1
      // 0f4: aload 7
      // 0f6: astore 6
      // 0f8: aload 6
      // 0fa: astore 3
      // 0fb: aload 2
      // 0fc: astore 4
      // 0fe: aload 5
      // 100: invokevirtual java/lang/Exception.printStackTrace ()V
      // 103: aload 6
      // 105: ifnull 10f
      // 108: aload 6
      // 10a: invokeinterface android/database/Cursor.close ()V 1
      // 10f: aload 2
      // 110: ifnull 117
      // 113: aload 2
      // 114: invokevirtual android/database/sqlite/SQLiteDatabase.endTransaction ()V
      // 117: aload 0
      // 118: getfield com/umeng/analytics/process/UMProcessDBHelper.mContext Landroid/content/Context;
      // 11b: invokestatic com/umeng/analytics/process/c.a (Landroid/content/Context;)Lcom/umeng/analytics/process/c;
      // 11e: ldc_w "_main_"
      // 121: invokevirtual com/umeng/analytics/process/c.b (Ljava/lang/String;)V
      // 124: aload 1
      // 125: areturn
      // 126: astore 1
      // 127: aload 4
      // 129: astore 2
      // 12a: aload 3
      // 12b: ifnull 134
      // 12e: aload 3
      // 12f: invokeinterface android/database/Cursor.close ()V 1
      // 134: aload 2
      // 135: ifnull 13c
      // 138: aload 2
      // 139: invokevirtual android/database/sqlite/SQLiteDatabase.endTransaction ()V
      // 13c: aload 0
      // 13d: getfield com/umeng/analytics/process/UMProcessDBHelper.mContext Landroid/content/Context;
      // 140: invokestatic com/umeng/analytics/process/c.a (Landroid/content/Context;)Lcom/umeng/analytics/process/c;
      // 143: ldc_w "_main_"
      // 146: invokevirtual com/umeng/analytics/process/c.b (Ljava/lang/String;)V
      // 149: aload 1
      // 14a: athrow
      // 14b: astore 2
      // 14c: goto 0cd
      // 14f: astore 2
      // 150: goto 117
      // 153: astore 2
      // 154: goto 13c
   }

   private class InsertEventCallback implements FileLockCallback {
      final UMProcessDBHelper a;

      private InsertEventCallback(UMProcessDBHelper var1) {
         this.a = var1;
      }

      @Override
      public boolean onFileLock(File var1, int var2) {
         return false;
      }

      @Override
      public boolean onFileLock(String var1) {
         return false;
      }

      @Override
      public boolean onFileLock(String var1, Object var2) {
         if (TextUtils.isEmpty(var1)) {
            return true;
         } else {
            String var3 = var1;
            if (var1.startsWith("ua_")) {
               var3 = var1.replaceFirst("ua_", "");
            }

            var1 = var3.replace(".db", "");
            this.a.insertEvents(var1, (JSONArray)var2);
            return true;
         }
      }
   }

   private class ProcessToMainCallback implements FileLockCallback {
      final UMProcessDBHelper a;

      private ProcessToMainCallback(UMProcessDBHelper var1) {
         this.a = var1;
      }

      @Override
      public boolean onFileLock(File var1, int var2) {
         return false;
      }

      @Override
      public boolean onFileLock(String var1) {
         if (TextUtils.isEmpty(var1)) {
            return true;
         } else {
            String var2 = var1;
            if (var1.startsWith("ua_")) {
               var2 = var1.replaceFirst("ua_", "");
            }

            var1 = var2.replace(".db", "");
            this.a.processToMain(var1);
            return true;
         }
      }

      @Override
      public boolean onFileLock(String var1, Object var2) {
         return false;
      }
   }

   private class a implements Serializable {
      int a;
      String b;
      String c;
      String d;
      int e;
      String f;
      String g;
      String h;
      final UMProcessDBHelper i;

      private a(UMProcessDBHelper var1) {
         this.i = var1;
      }
   }
}
