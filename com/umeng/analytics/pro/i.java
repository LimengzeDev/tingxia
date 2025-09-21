package com.umeng.analytics.pro;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Build.VERSION;
import android.text.TextUtils;
import android.util.Base64;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.service.UMGlobalContext;
import com.umeng.commonsdk.statistics.common.DataHelper;
import com.umeng.commonsdk.statistics.internal.PreferenceWrapper;
import com.umeng.commonsdk.utils.UMUtils;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class i {
   public static final int a = 2049;
   public static final int b = 2050;
   private static final int c = 1000;
   private static Context d;
   private static String e;
   private static final String f = "umeng+";
   private static final String g = "ek__id";
   private static final String h = "ek_key";
   private List<String> i = new ArrayList<>();
   private List<Integer> j = new ArrayList<>();
   private String k = null;
   private List<String> l = new ArrayList<>();

   private i() {
   }

   private Cursor a(String var1, SQLiteDatabase var2, String[] var3, String var4, String[] var5, String var6, String var7, String var8, String var9) {
      Object var11 = null;
      Cursor var10 = (Cursor)var11;
      if (var2 != null) {
         var10 = (Cursor)var11;

         try {
            if (var2.isOpen()) {
               var10 = var2.query(var1, var3, var4, var5, var6, var7, var8, var9);
            }
         } finally {
            ;
         }
      }

      return var10;
   }

   public static i a(Context var0) {
      i var1 = i.b.a;
      if (d == null && var0 != null) {
         d = var0.getApplicationContext();
         var1.k();
      }

      return var1;
   }

   private String a(JSONObject param1, boolean param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aconst_null
      // 001: astore 10
      // 003: aconst_null
      // 004: astore 7
      // 006: aconst_null
      // 007: astore 8
      // 009: aconst_null
      // 00a: astore 5
      // 00c: aconst_null
      // 00d: astore 15
      // 00f: aconst_null
      // 010: astore 14
      // 012: getstatic com/umeng/analytics/pro/i.d Landroid/content/Context;
      // 015: invokestatic com/umeng/analytics/pro/g.a (Landroid/content/Context;)Lcom/umeng/analytics/pro/g;
      // 018: invokevirtual com/umeng/analytics/pro/g.a ()Landroid/database/sqlite/SQLiteDatabase;
      // 01b: astore 9
      // 01d: aload 9
      // 01f: invokevirtual android/database/sqlite/SQLiteDatabase.beginTransaction ()V
      // 022: aload 0
      // 023: ldc "__sd"
      // 025: aload 9
      // 027: aconst_null
      // 028: aconst_null
      // 029: aconst_null
      // 02a: aconst_null
      // 02b: aconst_null
      // 02c: aconst_null
      // 02d: aconst_null
      // 02e: invokespecial com/umeng/analytics/pro/i.a (Ljava/lang/String;Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;
      // 031: astore 6
      // 033: aload 6
      // 035: ifnull 458
      // 038: aload 5
      // 03a: astore 12
      // 03c: aload 6
      // 03e: astore 11
      // 040: aload 15
      // 042: astore 13
      // 044: aload 6
      // 046: astore 10
      // 048: new org/json/JSONArray
      // 04b: astore 7
      // 04d: aload 5
      // 04f: astore 12
      // 051: aload 6
      // 053: astore 11
      // 055: aload 15
      // 057: astore 13
      // 059: aload 6
      // 05b: astore 10
      // 05d: aload 7
      // 05f: invokespecial org/json/JSONArray.<init> ()V
      // 062: aload 7
      // 064: astore 5
      // 066: aload 14
      // 068: astore 7
      // 06a: aload 7
      // 06c: astore 12
      // 06e: aload 6
      // 070: astore 11
      // 072: aload 7
      // 074: astore 13
      // 076: aload 6
      // 078: astore 10
      // 07a: aload 6
      // 07c: invokeinterface android/database/Cursor.moveToNext ()Z 1
      // 081: ifeq 3b1
      // 084: aload 7
      // 086: astore 12
      // 088: aload 6
      // 08a: astore 11
      // 08c: aload 7
      // 08e: astore 13
      // 090: aload 6
      // 092: astore 10
      // 094: new org/json/JSONObject
      // 097: astore 14
      // 099: aload 7
      // 09b: astore 12
      // 09d: aload 6
      // 09f: astore 11
      // 0a1: aload 7
      // 0a3: astore 13
      // 0a5: aload 6
      // 0a7: astore 10
      // 0a9: aload 14
      // 0ab: invokespecial org/json/JSONObject.<init> ()V
      // 0ae: aload 7
      // 0b0: astore 12
      // 0b2: aload 6
      // 0b4: astore 11
      // 0b6: aload 7
      // 0b8: astore 13
      // 0ba: aload 6
      // 0bc: astore 10
      // 0be: aload 6
      // 0c0: aload 6
      // 0c2: ldc "__f"
      // 0c4: invokeinterface android/database/Cursor.getColumnIndex (Ljava/lang/String;)I 2
      // 0c9: invokeinterface android/database/Cursor.getString (I)Ljava/lang/String; 2
      // 0ce: astore 16
      // 0d0: aload 7
      // 0d2: astore 12
      // 0d4: aload 6
      // 0d6: astore 11
      // 0d8: aload 7
      // 0da: astore 13
      // 0dc: aload 6
      // 0de: astore 10
      // 0e0: aload 6
      // 0e2: aload 6
      // 0e4: ldc "__e"
      // 0e6: invokeinterface android/database/Cursor.getColumnIndex (Ljava/lang/String;)I 2
      // 0eb: invokeinterface android/database/Cursor.getString (I)Ljava/lang/String; 2
      // 0f0: astore 18
      // 0f2: aload 7
      // 0f4: astore 12
      // 0f6: aload 6
      // 0f8: astore 11
      // 0fa: aload 7
      // 0fc: astore 13
      // 0fe: aload 6
      // 100: astore 10
      // 102: aload 6
      // 104: aload 6
      // 106: ldc "__g"
      // 108: invokeinterface android/database/Cursor.getColumnIndex (Ljava/lang/String;)I 2
      // 10d: invokeinterface android/database/Cursor.getString (I)Ljava/lang/String; 2
      // 112: astore 17
      // 114: aload 7
      // 116: astore 12
      // 118: aload 6
      // 11a: astore 11
      // 11c: aload 7
      // 11e: astore 13
      // 120: aload 6
      // 122: astore 10
      // 124: aload 6
      // 126: aload 6
      // 128: ldc "__ii"
      // 12a: invokeinterface android/database/Cursor.getColumnIndex (Ljava/lang/String;)I 2
      // 12f: invokeinterface android/database/Cursor.getString (I)Ljava/lang/String; 2
      // 134: astore 8
      // 136: aload 8
      // 138: astore 7
      // 13a: aload 16
      // 13c: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
      // 13f: ifne 398
      // 142: aload 18
      // 144: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
      // 147: ifne 398
      // 14a: aload 16
      // 14c: invokestatic java/lang/Long.parseLong (Ljava/lang/String;)J
      // 14f: aload 18
      // 151: invokestatic java/lang/Long.parseLong (Ljava/lang/String;)J
      // 154: lsub
      // 155: lconst_0
      // 156: lcmp
      // 157: ifle 385
      // 15a: aload 6
      // 15c: aload 6
      // 15e: ldc "__a"
      // 160: invokeinterface android/database/Cursor.getColumnIndex (Ljava/lang/String;)I 2
      // 165: invokeinterface android/database/Cursor.getString (I)Ljava/lang/String; 2
      // 16a: astore 19
      // 16c: aload 6
      // 16e: aload 6
      // 170: ldc "__b"
      // 172: invokeinterface android/database/Cursor.getColumnIndex (Ljava/lang/String;)I 2
      // 177: invokeinterface android/database/Cursor.getString (I)Ljava/lang/String; 2
      // 17c: astore 10
      // 17e: aload 6
      // 180: aload 6
      // 182: ldc "__c"
      // 184: invokeinterface android/database/Cursor.getColumnIndex (Ljava/lang/String;)I 2
      // 189: invokeinterface android/database/Cursor.getString (I)Ljava/lang/String; 2
      // 18e: astore 15
      // 190: aload 6
      // 192: aload 6
      // 194: ldc "__d"
      // 196: invokeinterface android/database/Cursor.getColumnIndex (Ljava/lang/String;)I 2
      // 19b: invokeinterface android/database/Cursor.getString (I)Ljava/lang/String; 2
      // 1a0: astore 13
      // 1a2: aload 0
      // 1a3: getfield com/umeng/analytics/pro/i.i Ljava/util/List;
      // 1a6: aload 7
      // 1a8: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 1ad: pop
      // 1ae: aload 6
      // 1b0: aload 6
      // 1b2: ldc "__sp"
      // 1b4: invokeinterface android/database/Cursor.getColumnIndex (Ljava/lang/String;)I 2
      // 1b9: invokeinterface android/database/Cursor.getString (I)Ljava/lang/String; 2
      // 1be: astore 12
      // 1c0: aload 6
      // 1c2: aload 6
      // 1c4: ldc "__pp"
      // 1c6: invokeinterface android/database/Cursor.getColumnIndex (Ljava/lang/String;)I 2
      // 1cb: invokeinterface android/database/Cursor.getString (I)Ljava/lang/String; 2
      // 1d0: astore 11
      // 1d2: aload 14
      // 1d4: ldc "id"
      // 1d6: aload 7
      // 1d8: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 1db: pop
      // 1dc: aload 14
      // 1de: ldc "start_time"
      // 1e0: aload 18
      // 1e2: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 1e5: pop
      // 1e6: aload 14
      // 1e8: ldc "end_time"
      // 1ea: aload 16
      // 1ec: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 1ef: pop
      // 1f0: ldc "header_foreground_count"
      // 1f2: invokestatic com/umeng/commonsdk/config/FieldManager.allow (Ljava/lang/String;)Z
      // 1f5: istore 4
      // 1f7: iload 4
      // 1f9: ifeq 25d
      // 1fc: aload 17
      // 1fe: invokestatic java/lang/Long.parseLong (Ljava/lang/String;)J
      // 201: lconst_0
      // 202: lcmp
      // 203: ifgt 21c
      // 206: aload 14
      // 208: ldc "duration"
      // 20a: aload 16
      // 20c: invokestatic java/lang/Long.parseLong (Ljava/lang/String;)J
      // 20f: aload 18
      // 211: invokestatic java/lang/Long.parseLong (Ljava/lang/String;)J
      // 214: lsub
      // 215: invokevirtual org/json/JSONObject.put (Ljava/lang/String;J)Lorg/json/JSONObject;
      // 218: pop
      // 219: goto 270
      // 21c: aload 14
      // 21e: ldc "duration"
      // 220: aload 17
      // 222: invokestatic java/lang/Long.parseLong (Ljava/lang/String;)J
      // 225: invokevirtual org/json/JSONObject.put (Ljava/lang/String;J)Lorg/json/JSONObject;
      // 228: pop
      // 229: aload 14
      // 22b: ldc "duration_old"
      // 22d: aload 16
      // 22f: invokestatic java/lang/Long.parseLong (Ljava/lang/String;)J
      // 232: aload 18
      // 234: invokestatic java/lang/Long.parseLong (Ljava/lang/String;)J
      // 237: lsub
      // 238: invokevirtual org/json/JSONObject.put (Ljava/lang/String;J)Lorg/json/JSONObject;
      // 23b: pop
      // 23c: goto 270
      // 23f: astore 1
      // 240: aload 6
      // 242: astore 5
      // 244: aload 7
      // 246: astore 1
      // 247: aload 9
      // 249: astore 6
      // 24b: goto 4b6
      // 24e: astore 1
      // 24f: aload 6
      // 251: astore 5
      // 253: aload 7
      // 255: astore 1
      // 256: aload 9
      // 258: astore 6
      // 25a: goto 4e5
      // 25d: aload 14
      // 25f: ldc "duration"
      // 261: aload 16
      // 263: invokestatic java/lang/Long.parseLong (Ljava/lang/String;)J
      // 266: aload 18
      // 268: invokestatic java/lang/Long.parseLong (Ljava/lang/String;)J
      // 26b: lsub
      // 26c: invokevirtual org/json/JSONObject.put (Ljava/lang/String;J)Lorg/json/JSONObject;
      // 26f: pop
      // 270: aload 19
      // 272: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
      // 275: ifne 292
      // 278: new org/json/JSONArray
      // 27b: astore 16
      // 27d: aload 16
      // 27f: aload 0
      // 280: aload 19
      // 282: invokevirtual com/umeng/analytics/pro/i.d (Ljava/lang/String;)Ljava/lang/String;
      // 285: invokespecial org/json/JSONArray.<init> (Ljava/lang/String;)V
      // 288: aload 14
      // 28a: ldc "pages"
      // 28c: aload 16
      // 28e: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 291: pop
      // 292: bipush 0
      // 293: istore 3
      // 294: getstatic com/umeng/commonsdk/UMConfigure.AUTO_ACTIVITY_PAGE_COLLECTION Lcom/umeng/analytics/MobclickAgent$PageMode;
      // 297: getstatic com/umeng/analytics/MobclickAgent$PageMode.AUTO Lcom/umeng/analytics/MobclickAgent$PageMode;
      // 29a: if_acmpne 29f
      // 29d: bipush 1
      // 29e: istore 3
      // 29f: aload 10
      // 2a1: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
      // 2a4: ifne 2df
      // 2a7: iload 3
      // 2a8: ifeq 2df
      // 2ab: new org/json/JSONArray
      // 2ae: astore 16
      // 2b0: aload 16
      // 2b2: aload 0
      // 2b3: aload 10
      // 2b5: invokevirtual com/umeng/analytics/pro/i.d (Ljava/lang/String;)Ljava/lang/String;
      // 2b8: invokespecial org/json/JSONArray.<init> (Ljava/lang/String;)V
      // 2bb: new org/json/JSONArray
      // 2be: astore 10
      // 2c0: aload 10
      // 2c2: invokespecial org/json/JSONArray.<init> ()V
      // 2c5: aload 16
      // 2c7: invokevirtual org/json/JSONArray.length ()I
      // 2ca: ifle 2d5
      // 2cd: aload 0
      // 2ce: aload 16
      // 2d0: invokespecial com/umeng/analytics/pro/i.b (Lorg/json/JSONArray;)Lorg/json/JSONArray;
      // 2d3: astore 10
      // 2d5: aload 14
      // 2d7: ldc "autopages"
      // 2d9: aload 10
      // 2db: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 2de: pop
      // 2df: aload 15
      // 2e1: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
      // 2e4: ifne 301
      // 2e7: new org/json/JSONObject
      // 2ea: astore 10
      // 2ec: aload 10
      // 2ee: aload 0
      // 2ef: aload 15
      // 2f1: invokevirtual com/umeng/analytics/pro/i.d (Ljava/lang/String;)Ljava/lang/String;
      // 2f4: invokespecial org/json/JSONObject.<init> (Ljava/lang/String;)V
      // 2f7: aload 14
      // 2f9: ldc "traffic"
      // 2fb: aload 10
      // 2fd: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 300: pop
      // 301: aload 13
      // 303: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
      // 306: ifne 323
      // 309: new org/json/JSONArray
      // 30c: astore 10
      // 30e: aload 10
      // 310: aload 0
      // 311: aload 13
      // 313: invokevirtual com/umeng/analytics/pro/i.d (Ljava/lang/String;)Ljava/lang/String;
      // 316: invokespecial org/json/JSONArray.<init> (Ljava/lang/String;)V
      // 319: aload 14
      // 31b: ldc "locations"
      // 31d: aload 10
      // 31f: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 322: pop
      // 323: aload 12
      // 325: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
      // 328: ifne 345
      // 32b: new org/json/JSONObject
      // 32e: astore 10
      // 330: aload 10
      // 332: aload 0
      // 333: aload 12
      // 335: invokevirtual com/umeng/analytics/pro/i.d (Ljava/lang/String;)Ljava/lang/String;
      // 338: invokespecial org/json/JSONObject.<init> (Ljava/lang/String;)V
      // 33b: aload 14
      // 33d: ldc "_$sp"
      // 33f: aload 10
      // 341: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 344: pop
      // 345: aload 11
      // 347: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
      // 34a: ifne 367
      // 34d: new org/json/JSONObject
      // 350: astore 10
      // 352: aload 10
      // 354: aload 0
      // 355: aload 11
      // 357: invokevirtual com/umeng/analytics/pro/i.d (Ljava/lang/String;)Ljava/lang/String;
      // 35a: invokespecial org/json/JSONObject.<init> (Ljava/lang/String;)V
      // 35d: aload 14
      // 35f: ldc "_$pp"
      // 361: aload 10
      // 363: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 366: pop
      // 367: aload 14
      // 369: invokevirtual org/json/JSONObject.length ()I
      // 36c: ifle 37e
      // 36f: aload 5
      // 371: astore 10
      // 373: aload 10
      // 375: aload 14
      // 377: invokevirtual org/json/JSONArray.put (Ljava/lang/Object;)Lorg/json/JSONArray;
      // 37a: pop
      // 37b: goto 389
      // 37e: aload 5
      // 380: astore 7
      // 382: goto 389
      // 385: aload 5
      // 387: astore 7
      // 389: aload 5
      // 38b: astore 7
      // 38d: iload 2
      // 38e: ifeq 39c
      // 391: aload 8
      // 393: astore 7
      // 395: goto 3b5
      // 398: aload 5
      // 39a: astore 7
      // 39c: aload 8
      // 39e: astore 7
      // 3a0: goto 06a
      // 3a3: astore 1
      // 3a4: aload 7
      // 3a6: astore 1
      // 3a7: goto 442
      // 3aa: astore 1
      // 3ab: aload 7
      // 3ad: astore 1
      // 3ae: goto 44d
      // 3b1: aload 5
      // 3b3: astore 8
      // 3b5: aload 5
      // 3b7: astore 14
      // 3b9: aload 6
      // 3bb: astore 8
      // 3bd: aload 7
      // 3bf: astore 12
      // 3c1: aload 8
      // 3c3: astore 10
      // 3c5: aload 7
      // 3c7: astore 13
      // 3c9: aload 8
      // 3cb: astore 11
      // 3cd: aload 0
      // 3ce: getfield com/umeng/analytics/pro/i.i Ljava/util/List;
      // 3d1: invokeinterface java/util/List.size ()I 1
      // 3d6: istore 3
      // 3d7: iload 3
      // 3d8: bipush 1
      // 3d9: if_icmpge 3fe
      // 3dc: aload 8
      // 3de: ifnull 3e8
      // 3e1: aload 8
      // 3e3: invokeinterface android/database/Cursor.close ()V 1
      // 3e8: aload 9
      // 3ea: ifnull 3f2
      // 3ed: aload 9
      // 3ef: invokevirtual android/database/sqlite/SQLiteDatabase.endTransaction ()V
      // 3f2: getstatic com/umeng/analytics/pro/i.d Landroid/content/Context;
      // 3f5: invokestatic com/umeng/analytics/pro/g.a (Landroid/content/Context;)Lcom/umeng/analytics/pro/g;
      // 3f8: invokevirtual com/umeng/analytics/pro/g.b ()V
      // 3fb: aload 7
      // 3fd: areturn
      // 3fe: aload 7
      // 400: astore 5
      // 402: aload 8
      // 404: astore 6
      // 406: aload 7
      // 408: astore 12
      // 40a: aload 8
      // 40c: astore 10
      // 40e: aload 7
      // 410: astore 13
      // 412: aload 8
      // 414: astore 11
      // 416: aload 14
      // 418: invokevirtual org/json/JSONArray.length ()I
      // 41b: ifle 45c
      // 41e: aload 7
      // 420: astore 12
      // 422: aload 8
      // 424: astore 10
      // 426: aload 7
      // 428: astore 13
      // 42a: aload 8
      // 42c: astore 11
      // 42e: aload 1
      // 42f: ldc "sessions"
      // 431: aload 14
      // 433: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 436: pop
      // 437: aload 7
      // 439: astore 5
      // 43b: aload 8
      // 43d: astore 6
      // 43f: goto 45c
      // 442: aload 6
      // 444: astore 5
      // 446: aload 9
      // 448: astore 6
      // 44a: goto 4b6
      // 44d: aload 6
      // 44f: astore 5
      // 451: aload 9
      // 453: astore 6
      // 455: goto 4e5
      // 458: aload 10
      // 45a: astore 5
      // 45c: aload 5
      // 45e: astore 12
      // 460: aload 6
      // 462: astore 10
      // 464: aload 5
      // 466: astore 13
      // 468: aload 6
      // 46a: astore 11
      // 46c: aload 9
      // 46e: invokevirtual android/database/sqlite/SQLiteDatabase.setTransactionSuccessful ()V
      // 471: aload 6
      // 473: ifnull 47d
      // 476: aload 6
      // 478: invokeinterface android/database/Cursor.close ()V 1
      // 47d: aload 5
      // 47f: astore 7
      // 481: aload 9
      // 483: ifnull 50f
      // 486: aload 5
      // 488: astore 1
      // 489: aload 9
      // 48b: astore 6
      // 48d: goto 507
      // 490: astore 1
      // 491: aconst_null
      // 492: astore 5
      // 494: aload 7
      // 496: astore 1
      // 497: aload 9
      // 499: astore 6
      // 49b: goto 4b6
      // 49e: astore 1
      // 49f: aconst_null
      // 4a0: astore 5
      // 4a2: aload 8
      // 4a4: astore 1
      // 4a5: aload 9
      // 4a7: astore 6
      // 4a9: goto 4e5
      // 4ac: astore 1
      // 4ad: aconst_null
      // 4ae: astore 6
      // 4b0: aconst_null
      // 4b1: astore 5
      // 4b3: aload 7
      // 4b5: astore 1
      // 4b6: aload 6
      // 4b8: astore 8
      // 4ba: aload 5
      // 4bc: astore 7
      // 4be: getstatic com/umeng/analytics/pro/i.d Landroid/content/Context;
      // 4c1: invokestatic com/umeng/analytics/pro/h.a (Landroid/content/Context;)V
      // 4c4: aload 5
      // 4c6: ifnull 4d0
      // 4c9: aload 5
      // 4cb: invokeinterface android/database/Cursor.close ()V 1
      // 4d0: aload 1
      // 4d1: astore 7
      // 4d3: aload 6
      // 4d5: ifnull 50f
      // 4d8: goto 507
      // 4db: astore 1
      // 4dc: aconst_null
      // 4dd: astore 6
      // 4df: aconst_null
      // 4e0: astore 5
      // 4e2: aload 8
      // 4e4: astore 1
      // 4e5: aload 6
      // 4e7: astore 8
      // 4e9: aload 5
      // 4eb: astore 7
      // 4ed: getstatic com/umeng/analytics/pro/i.d Landroid/content/Context;
      // 4f0: invokestatic com/umeng/analytics/pro/h.a (Landroid/content/Context;)V
      // 4f3: aload 5
      // 4f5: ifnull 4ff
      // 4f8: aload 5
      // 4fa: invokeinterface android/database/Cursor.close ()V 1
      // 4ff: aload 1
      // 500: astore 7
      // 502: aload 6
      // 504: ifnull 50f
      // 507: aload 6
      // 509: invokevirtual android/database/sqlite/SQLiteDatabase.endTransaction ()V
      // 50c: aload 1
      // 50d: astore 7
      // 50f: getstatic com/umeng/analytics/pro/i.d Landroid/content/Context;
      // 512: invokestatic com/umeng/analytics/pro/g.a (Landroid/content/Context;)Lcom/umeng/analytics/pro/g;
      // 515: invokevirtual com/umeng/analytics/pro/g.b ()V
      // 518: aload 7
      // 51a: areturn
      // 51b: astore 1
      // 51c: aload 7
      // 51e: ifnull 528
      // 521: aload 7
      // 523: invokeinterface android/database/Cursor.close ()V 1
      // 528: aload 8
      // 52a: ifnull 532
      // 52d: aload 8
      // 52f: invokevirtual android/database/sqlite/SQLiteDatabase.endTransaction ()V
      // 532: getstatic com/umeng/analytics/pro/i.d Landroid/content/Context;
      // 535: invokestatic com/umeng/analytics/pro/g.a (Landroid/content/Context;)Lcom/umeng/analytics/pro/g;
      // 538: invokevirtual com/umeng/analytics/pro/g.b ()V
      // 53b: aload 1
      // 53c: athrow
      // 53d: astore 1
      // 53e: aload 12
      // 540: astore 1
      // 541: aload 11
      // 543: astore 6
      // 545: goto 44d
      // 548: astore 1
      // 549: aload 13
      // 54b: astore 1
      // 54c: aload 10
      // 54e: astore 6
      // 550: goto 442
      // 553: astore 1
      // 554: goto 24f
      // 557: astore 1
      // 558: goto 240
      // 55b: astore 1
      // 55c: aload 12
      // 55e: astore 1
      // 55f: aload 9
      // 561: astore 6
      // 563: aload 10
      // 565: astore 5
      // 567: goto 4e5
      // 56a: astore 1
      // 56b: aload 13
      // 56d: astore 1
      // 56e: aload 9
      // 570: astore 6
      // 572: aload 11
      // 574: astore 5
      // 576: goto 4b6
      // 579: astore 1
      // 57a: goto 3f2
      // 57d: astore 5
      // 57f: aload 1
      // 580: astore 7
      // 582: goto 50f
      // 585: astore 5
      // 587: goto 532
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void a(String var1, JSONObject var2, SQLiteDatabase var3) {
      long var8;
      try {
         var8 = (Long)var2.opt("__f");
      } catch (Throwable var68) {
         boolean var10001 = false;
         return;
      }

      long var6 = 0L;

      Object var10;
      try {
         var10 = var2.opt("__g");
      } catch (Throwable var67) {
         boolean var73 = false;
         return;
      }

      long var4 = var6;
      if (var10 != null) {
         var4 = var6;

         try {
            if (var10 instanceof Long) {
               var4 = (Long)var10;
            }
         } catch (Throwable var66) {
            boolean var74 = false;
            return;
         }
      }

      JSONObject var12;
      try {
         var10 = var2.optJSONObject("__sp");
         var12 = var2.optJSONObject("__pp");
      } catch (Throwable var65) {
         boolean var75 = false;
         return;
      }

      String var11;
      label320: {
         var11 = "";
         if (var10 != null) {
            try {
               if (var10.length() > 0) {
                  var69 = this.c(var10.toString());
                  break label320;
               }
            } catch (Throwable var64) {
               boolean var76 = false;
               return;
            }
         }

         var69 = "";
      }

      var10 = var11;
      if (var12 != null) {
         var10 = var11;

         try {
            if (var12.length() > 0) {
               var10 = this.c(var12.toString());
            }
         } catch (Throwable var63) {
            boolean var77 = false;
            return;
         }
      }

      try {
         StringBuilder var72 = new StringBuilder();
         var72.append("update __sd set __f=\"");
         var72.append(var8);
         var72.append("\", ");
         var72.append("__g");
         var72.append("=\"");
         var72.append(var4);
         var72.append("\", ");
         var72.append("__sp");
         var72.append("=\"");
         var72.append(var69);
         var72.append("\", ");
         var72.append("__pp");
         var72.append("=\"");
         var72.append((String)var10);
         var72.append("\" where ");
         var72.append("__ii");
         var72.append("=\"");
         var72.append(var1);
         var72.append("\"");
         var3.execSQL(var72.toString());
      } catch (Throwable var62) {
         boolean var78 = false;
         return;
      }
   }

   private void a(String param1, JSONObject param2, SQLiteDatabase param3, String param4) throws JSONException {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aconst_null
      // 001: astore 11
      // 003: aconst_null
      // 004: astore 10
      // 006: aconst_null
      // 007: astore 8
      // 009: ldc "__a"
      // 00b: aload 4
      // 00d: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 010: ifeq 035
      // 013: aload 2
      // 014: ldc "__a"
      // 016: invokevirtual org/json/JSONObject.optJSONArray (Ljava/lang/String;)Lorg/json/JSONArray;
      // 019: astore 7
      // 01b: aload 7
      // 01d: ifnull 034
      // 020: aload 7
      // 022: astore 2
      // 023: aload 7
      // 025: invokevirtual org/json/JSONArray.length ()I
      // 028: ifgt 02e
      // 02b: goto 034
      // 02e: aload 2
      // 02f: astore 7
      // 031: goto 05b
      // 034: return
      // 035: ldc "__b"
      // 037: aload 4
      // 039: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 03c: ifeq 058
      // 03f: aload 2
      // 040: ldc "__b"
      // 042: invokevirtual org/json/JSONObject.optJSONArray (Ljava/lang/String;)Lorg/json/JSONArray;
      // 045: astore 7
      // 047: aload 7
      // 049: ifnull 057
      // 04c: aload 7
      // 04e: astore 2
      // 04f: aload 7
      // 051: invokevirtual org/json/JSONArray.length ()I
      // 054: ifgt 02e
      // 057: return
      // 058: aconst_null
      // 059: astore 7
      // 05b: aload 0
      // 05c: ldc "__sd"
      // 05e: aload 3
      // 05f: bipush 1
      // 060: anewarray 293
      // 063: dup
      // 064: bipush 0
      // 065: aload 4
      // 067: aastore
      // 068: ldc_w "__ii=? "
      // 06b: bipush 1
      // 06c: anewarray 293
      // 06f: dup
      // 070: bipush 0
      // 071: aload 1
      // 072: aastore
      // 073: aconst_null
      // 074: aconst_null
      // 075: aconst_null
      // 076: aconst_null
      // 077: invokespecial com/umeng/analytics/pro/i.a (Ljava/lang/String;Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;
      // 07a: astore 9
      // 07c: aload 11
      // 07e: astore 2
      // 07f: aload 9
      // 081: ifnull 0b0
      // 084: aload 8
      // 086: astore 2
      // 087: aload 9
      // 089: invokeinterface android/database/Cursor.moveToNext ()Z 1
      // 08e: ifeq 0b0
      // 091: aload 0
      // 092: aload 9
      // 094: aload 9
      // 096: aload 4
      // 098: invokeinterface android/database/Cursor.getColumnIndex (Ljava/lang/String;)I 2
      // 09d: invokeinterface android/database/Cursor.getString (I)Ljava/lang/String; 2
      // 0a2: invokevirtual com/umeng/analytics/pro/i.d (Ljava/lang/String;)Ljava/lang/String;
      // 0a5: astore 2
      // 0a6: goto 087
      // 0a9: astore 1
      // 0aa: aload 9
      // 0ac: astore 1
      // 0ad: goto 18b
      // 0b0: new org/json/JSONArray
      // 0b3: astore 8
      // 0b5: aload 8
      // 0b7: invokespecial org/json/JSONArray.<init> ()V
      // 0ba: aload 2
      // 0bb: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
      // 0be: ifne 0cc
      // 0c1: new org/json/JSONArray
      // 0c4: astore 8
      // 0c6: aload 8
      // 0c8: aload 2
      // 0c9: invokespecial org/json/JSONArray.<init> (Ljava/lang/String;)V
      // 0cc: aload 8
      // 0ce: invokevirtual org/json/JSONArray.length ()I
      // 0d1: istore 5
      // 0d3: iload 5
      // 0d5: sipush 1000
      // 0d8: if_icmple 0e8
      // 0db: aload 9
      // 0dd: ifnull 0e7
      // 0e0: aload 9
      // 0e2: invokeinterface android/database/Cursor.close ()V 1
      // 0e7: return
      // 0e8: bipush 0
      // 0e9: istore 5
      // 0eb: aload 7
      // 0ed: invokevirtual org/json/JSONArray.length ()I
      // 0f0: istore 6
      // 0f2: iload 5
      // 0f4: iload 6
      // 0f6: if_icmpge 112
      // 0f9: aload 7
      // 0fb: iload 5
      // 0fd: invokevirtual org/json/JSONArray.getJSONObject (I)Lorg/json/JSONObject;
      // 100: astore 2
      // 101: aload 2
      // 102: ifnull 10c
      // 105: aload 8
      // 107: aload 2
      // 108: invokevirtual org/json/JSONArray.put (Ljava/lang/Object;)Lorg/json/JSONArray;
      // 10b: pop
      // 10c: iinc 5 1
      // 10f: goto 0eb
      // 112: aload 0
      // 113: aload 8
      // 115: invokevirtual org/json/JSONArray.toString ()Ljava/lang/String;
      // 118: invokevirtual com/umeng/analytics/pro/i.c (Ljava/lang/String;)Ljava/lang/String;
      // 11b: astore 7
      // 11d: aload 7
      // 11f: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
      // 122: ifne 178
      // 125: new java/lang/StringBuilder
      // 128: astore 2
      // 129: aload 2
      // 12a: invokespecial java/lang/StringBuilder.<init> ()V
      // 12d: aload 2
      // 12e: ldc_w "update __sd set "
      // 131: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 134: pop
      // 135: aload 2
      // 136: aload 4
      // 138: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 13b: pop
      // 13c: aload 2
      // 13d: ldc_w "=\""
      // 140: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 143: pop
      // 144: aload 2
      // 145: aload 7
      // 147: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 14a: pop
      // 14b: aload 2
      // 14c: ldc_w "\" where "
      // 14f: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 152: pop
      // 153: aload 2
      // 154: ldc "__ii"
      // 156: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 159: pop
      // 15a: aload 2
      // 15b: ldc_w "=\""
      // 15e: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 161: pop
      // 162: aload 2
      // 163: aload 1
      // 164: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 167: pop
      // 168: aload 2
      // 169: ldc_w "\""
      // 16c: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 16f: pop
      // 170: aload 3
      // 171: aload 2
      // 172: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 175: invokevirtual android/database/sqlite/SQLiteDatabase.execSQL (Ljava/lang/String;)V
      // 178: aload 9
      // 17a: ifnull 195
      // 17d: aload 9
      // 17f: invokeinterface android/database/Cursor.close ()V 1
      // 184: goto 195
      // 187: astore 1
      // 188: aload 10
      // 18a: astore 1
      // 18b: aload 1
      // 18c: ifnull 195
      // 18f: aload 1
      // 190: invokeinterface android/database/Cursor.close ()V 1
      // 195: return
      // 196: astore 2
      // 197: goto 10c
   }

   private void a(JSONObject param1, String param2) {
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
      // 004: astore 9
      // 006: aconst_null
      // 007: astore 8
      // 009: aconst_null
      // 00a: astore 6
      // 00c: getstatic com/umeng/analytics/pro/i.d Landroid/content/Context;
      // 00f: invokestatic com/umeng/analytics/pro/g.a (Landroid/content/Context;)Lcom/umeng/analytics/pro/g;
      // 012: invokevirtual com/umeng/analytics/pro/g.a ()Landroid/database/sqlite/SQLiteDatabase;
      // 015: astore 5
      // 017: aload 9
      // 019: astore 7
      // 01b: aload 8
      // 01d: astore 6
      // 01f: aload 5
      // 021: invokevirtual android/database/sqlite/SQLiteDatabase.beginTransaction ()V
      // 024: aload 9
      // 026: astore 7
      // 028: aload 8
      // 02a: astore 6
      // 02c: aload 2
      // 02d: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
      // 030: ifne 058
      // 033: aload 9
      // 035: astore 7
      // 037: aload 8
      // 039: astore 6
      // 03b: aload 0
      // 03c: ldc_w "__et"
      // 03f: aload 5
      // 041: aconst_null
      // 042: ldc_w "__i=? "
      // 045: bipush 1
      // 046: anewarray 293
      // 049: dup
      // 04a: bipush 0
      // 04b: aload 2
      // 04c: aastore
      // 04d: aconst_null
      // 04e: aconst_null
      // 04f: aconst_null
      // 050: aconst_null
      // 051: invokespecial com/umeng/analytics/pro/i.a (Ljava/lang/String;Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;
      // 054: astore 2
      // 055: goto 071
      // 058: aload 9
      // 05a: astore 7
      // 05c: aload 8
      // 05e: astore 6
      // 060: aload 0
      // 061: ldc_w "__et"
      // 064: aload 5
      // 066: aconst_null
      // 067: aconst_null
      // 068: aconst_null
      // 069: aconst_null
      // 06a: aconst_null
      // 06b: aconst_null
      // 06c: aconst_null
      // 06d: invokespecial com/umeng/analytics/pro/i.a (Ljava/lang/String;Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;
      // 070: astore 2
      // 071: aload 2
      // 072: ifnull 41e
      // 075: aload 2
      // 076: astore 7
      // 078: aload 2
      // 079: astore 6
      // 07b: new org/json/JSONObject
      // 07e: astore 12
      // 080: aload 2
      // 081: astore 7
      // 083: aload 2
      // 084: astore 6
      // 086: aload 12
      // 088: invokespecial org/json/JSONObject.<init> ()V
      // 08b: aload 2
      // 08c: astore 7
      // 08e: aload 2
      // 08f: astore 6
      // 091: new org/json/JSONObject
      // 094: astore 11
      // 096: aload 2
      // 097: astore 7
      // 099: aload 2
      // 09a: astore 6
      // 09c: aload 11
      // 09e: invokespecial org/json/JSONObject.<init> ()V
      // 0a1: aload 2
      // 0a2: astore 7
      // 0a4: aload 2
      // 0a5: astore 6
      // 0a7: invokestatic com/umeng/analytics/pro/u.a ()Lcom/umeng/analytics/pro/u;
      // 0aa: invokevirtual com/umeng/analytics/pro/u.b ()Ljava/lang/String;
      // 0ad: astore 10
      // 0af: aload 2
      // 0b0: astore 7
      // 0b2: aload 2
      // 0b3: astore 6
      // 0b5: aload 2
      // 0b6: invokeinterface android/database/Cursor.moveToNext ()Z 1
      // 0bb: ifeq 264
      // 0be: aload 2
      // 0bf: astore 7
      // 0c1: aload 2
      // 0c2: astore 6
      // 0c4: aload 2
      // 0c5: aload 2
      // 0c6: ldc_w "__t"
      // 0c9: invokeinterface android/database/Cursor.getColumnIndex (Ljava/lang/String;)I 2
      // 0ce: invokeinterface android/database/Cursor.getInt (I)I 2
      // 0d3: istore 3
      // 0d4: aload 2
      // 0d5: astore 7
      // 0d7: aload 2
      // 0d8: astore 6
      // 0da: aload 2
      // 0db: aload 2
      // 0dc: ldc_w "__i"
      // 0df: invokeinterface android/database/Cursor.getColumnIndex (Ljava/lang/String;)I 2
      // 0e4: invokeinterface android/database/Cursor.getString (I)Ljava/lang/String; 2
      // 0e9: astore 9
      // 0eb: aload 2
      // 0ec: astore 7
      // 0ee: aload 2
      // 0ef: astore 6
      // 0f1: aload 2
      // 0f2: aload 2
      // 0f3: ldc_w "__s"
      // 0f6: invokeinterface android/database/Cursor.getColumnIndex (Ljava/lang/String;)I 2
      // 0fb: invokeinterface android/database/Cursor.getString (I)Ljava/lang/String; 2
      // 100: astore 13
      // 102: aload 2
      // 103: astore 7
      // 105: aload 2
      // 106: astore 6
      // 108: aload 9
      // 10a: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
      // 10d: ifne 125
      // 110: aload 9
      // 112: astore 8
      // 114: aload 2
      // 115: astore 7
      // 117: aload 2
      // 118: astore 6
      // 11a: ldc_w "-1"
      // 11d: aload 9
      // 11f: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 122: ifeq 137
      // 125: aload 2
      // 126: astore 7
      // 128: aload 2
      // 129: astore 6
      // 12b: aload 10
      // 12d: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
      // 130: ifne 0af
      // 133: aload 10
      // 135: astore 8
      // 137: aload 2
      // 138: astore 7
      // 13a: aload 2
      // 13b: astore 6
      // 13d: aload 2
      // 13e: bipush 0
      // 13f: invokeinterface android/database/Cursor.getInt (I)I 2
      // 144: istore 4
      // 146: aload 2
      // 147: astore 7
      // 149: aload 2
      // 14a: astore 6
      // 14c: aload 0
      // 14d: getfield com/umeng/analytics/pro/i.j Ljava/util/List;
      // 150: iload 4
      // 152: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 155: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 15a: pop
      // 15b: iload 3
      // 15c: sipush 2049
      // 15f: if_icmpeq 1e8
      // 162: iload 3
      // 163: sipush 2050
      // 166: if_icmpeq 16c
      // 169: goto 0af
      // 16c: aload 2
      // 16d: astore 7
      // 16f: aload 2
      // 170: astore 6
      // 172: aload 13
      // 174: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
      // 177: ifne 0af
      // 17a: aload 2
      // 17b: astore 7
      // 17d: aload 2
      // 17e: astore 6
      // 180: new org/json/JSONObject
      // 183: astore 14
      // 185: aload 2
      // 186: astore 7
      // 188: aload 2
      // 189: astore 6
      // 18b: aload 14
      // 18d: aload 0
      // 18e: aload 13
      // 190: invokevirtual com/umeng/analytics/pro/i.d (Ljava/lang/String;)Ljava/lang/String;
      // 193: invokespecial org/json/JSONObject.<init> (Ljava/lang/String;)V
      // 196: aload 2
      // 197: astore 7
      // 199: aload 2
      // 19a: astore 6
      // 19c: aload 11
      // 19e: aload 8
      // 1a0: invokevirtual org/json/JSONObject.has (Ljava/lang/String;)Z
      // 1a3: ifeq 1b8
      // 1a6: aload 2
      // 1a7: astore 7
      // 1a9: aload 2
      // 1aa: astore 6
      // 1ac: aload 11
      // 1ae: aload 8
      // 1b0: invokevirtual org/json/JSONObject.optJSONArray (Ljava/lang/String;)Lorg/json/JSONArray;
      // 1b3: astore 9
      // 1b5: goto 1c7
      // 1b8: aload 2
      // 1b9: astore 7
      // 1bb: aload 2
      // 1bc: astore 6
      // 1be: new org/json/JSONArray
      // 1c1: dup
      // 1c2: invokespecial org/json/JSONArray.<init> ()V
      // 1c5: astore 9
      // 1c7: aload 2
      // 1c8: astore 7
      // 1ca: aload 2
      // 1cb: astore 6
      // 1cd: aload 9
      // 1cf: aload 14
      // 1d1: invokevirtual org/json/JSONArray.put (Ljava/lang/Object;)Lorg/json/JSONArray;
      // 1d4: pop
      // 1d5: aload 2
      // 1d6: astore 7
      // 1d8: aload 2
      // 1d9: astore 6
      // 1db: aload 11
      // 1dd: aload 8
      // 1df: aload 9
      // 1e1: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 1e4: pop
      // 1e5: goto 0af
      // 1e8: aload 2
      // 1e9: astore 7
      // 1eb: aload 2
      // 1ec: astore 6
      // 1ee: aload 13
      // 1f0: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
      // 1f3: ifne 0af
      // 1f6: aload 2
      // 1f7: astore 7
      // 1f9: aload 2
      // 1fa: astore 6
      // 1fc: new org/json/JSONObject
      // 1ff: astore 14
      // 201: aload 2
      // 202: astore 7
      // 204: aload 2
      // 205: astore 6
      // 207: aload 14
      // 209: aload 0
      // 20a: aload 13
      // 20c: invokevirtual com/umeng/analytics/pro/i.d (Ljava/lang/String;)Ljava/lang/String;
      // 20f: invokespecial org/json/JSONObject.<init> (Ljava/lang/String;)V
      // 212: aload 2
      // 213: astore 7
      // 215: aload 2
      // 216: astore 6
      // 218: aload 12
      // 21a: aload 8
      // 21c: invokevirtual org/json/JSONObject.has (Ljava/lang/String;)Z
      // 21f: ifeq 234
      // 222: aload 2
      // 223: astore 7
      // 225: aload 2
      // 226: astore 6
      // 228: aload 12
      // 22a: aload 8
      // 22c: invokevirtual org/json/JSONObject.optJSONArray (Ljava/lang/String;)Lorg/json/JSONArray;
      // 22f: astore 9
      // 231: goto 243
      // 234: aload 2
      // 235: astore 7
      // 237: aload 2
      // 238: astore 6
      // 23a: new org/json/JSONArray
      // 23d: dup
      // 23e: invokespecial org/json/JSONArray.<init> ()V
      // 241: astore 9
      // 243: aload 2
      // 244: astore 7
      // 246: aload 2
      // 247: astore 6
      // 249: aload 9
      // 24b: aload 14
      // 24d: invokevirtual org/json/JSONArray.put (Ljava/lang/Object;)Lorg/json/JSONArray;
      // 250: pop
      // 251: aload 2
      // 252: astore 7
      // 254: aload 2
      // 255: astore 6
      // 257: aload 12
      // 259: aload 8
      // 25b: aload 9
      // 25d: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 260: pop
      // 261: goto 0af
      // 264: aload 2
      // 265: astore 7
      // 267: aload 2
      // 268: astore 6
      // 26a: aload 12
      // 26c: invokevirtual org/json/JSONObject.length ()I
      // 26f: ifle 341
      // 272: aload 2
      // 273: astore 7
      // 275: aload 2
      // 276: astore 6
      // 278: new org/json/JSONArray
      // 27b: astore 15
      // 27d: aload 2
      // 27e: astore 7
      // 280: aload 2
      // 281: astore 6
      // 283: aload 15
      // 285: invokespecial org/json/JSONArray.<init> ()V
      // 288: aload 2
      // 289: astore 7
      // 28b: aload 2
      // 28c: astore 6
      // 28e: aload 12
      // 290: invokevirtual org/json/JSONObject.keys ()Ljava/util/Iterator;
      // 293: astore 13
      // 295: aload 2
      // 296: astore 7
      // 298: aload 2
      // 299: astore 6
      // 29b: aload 13
      // 29d: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 2a2: ifeq 323
      // 2a5: aload 2
      // 2a6: astore 7
      // 2a8: aload 2
      // 2a9: astore 6
      // 2ab: new org/json/JSONObject
      // 2ae: astore 9
      // 2b0: aload 2
      // 2b1: astore 7
      // 2b3: aload 2
      // 2b4: astore 6
      // 2b6: aload 9
      // 2b8: invokespecial org/json/JSONObject.<init> ()V
      // 2bb: aload 2
      // 2bc: astore 7
      // 2be: aload 2
      // 2bf: astore 6
      // 2c1: aload 13
      // 2c3: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 2c8: checkcast java/lang/String
      // 2cb: astore 8
      // 2cd: aload 2
      // 2ce: astore 7
      // 2d0: aload 2
      // 2d1: astore 6
      // 2d3: aload 12
      // 2d5: aload 8
      // 2d7: invokevirtual org/json/JSONObject.optString (Ljava/lang/String;)Ljava/lang/String;
      // 2da: astore 14
      // 2dc: aload 2
      // 2dd: astore 7
      // 2df: aload 2
      // 2e0: astore 6
      // 2e2: new org/json/JSONArray
      // 2e5: astore 10
      // 2e7: aload 2
      // 2e8: astore 7
      // 2ea: aload 2
      // 2eb: astore 6
      // 2ed: aload 10
      // 2ef: aload 14
      // 2f1: invokespecial org/json/JSONArray.<init> (Ljava/lang/String;)V
      // 2f4: aload 2
      // 2f5: astore 7
      // 2f7: aload 2
      // 2f8: astore 6
      // 2fa: aload 9
      // 2fc: aload 8
      // 2fe: aload 10
      // 300: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 303: pop
      // 304: aload 2
      // 305: astore 7
      // 307: aload 2
      // 308: astore 6
      // 30a: aload 9
      // 30c: invokevirtual org/json/JSONObject.length ()I
      // 30f: ifle 295
      // 312: aload 2
      // 313: astore 7
      // 315: aload 2
      // 316: astore 6
      // 318: aload 15
      // 31a: aload 9
      // 31c: invokevirtual org/json/JSONArray.put (Ljava/lang/Object;)Lorg/json/JSONArray;
      // 31f: pop
      // 320: goto 295
      // 323: aload 2
      // 324: astore 7
      // 326: aload 2
      // 327: astore 6
      // 329: aload 15
      // 32b: invokevirtual org/json/JSONArray.length ()I
      // 32e: ifle 341
      // 331: aload 2
      // 332: astore 7
      // 334: aload 2
      // 335: astore 6
      // 337: aload 1
      // 338: ldc_w "ekv"
      // 33b: aload 15
      // 33d: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 340: pop
      // 341: aload 2
      // 342: astore 7
      // 344: aload 2
      // 345: astore 6
      // 347: aload 11
      // 349: invokevirtual org/json/JSONObject.length ()I
      // 34c: ifle 41e
      // 34f: aload 2
      // 350: astore 7
      // 352: aload 2
      // 353: astore 6
      // 355: new org/json/JSONArray
      // 358: astore 13
      // 35a: aload 2
      // 35b: astore 7
      // 35d: aload 2
      // 35e: astore 6
      // 360: aload 13
      // 362: invokespecial org/json/JSONArray.<init> ()V
      // 365: aload 2
      // 366: astore 7
      // 368: aload 2
      // 369: astore 6
      // 36b: aload 11
      // 36d: invokevirtual org/json/JSONObject.keys ()Ljava/util/Iterator;
      // 370: astore 8
      // 372: aload 2
      // 373: astore 7
      // 375: aload 2
      // 376: astore 6
      // 378: aload 8
      // 37a: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 37f: ifeq 400
      // 382: aload 2
      // 383: astore 7
      // 385: aload 2
      // 386: astore 6
      // 388: new org/json/JSONObject
      // 38b: astore 10
      // 38d: aload 2
      // 38e: astore 7
      // 390: aload 2
      // 391: astore 6
      // 393: aload 10
      // 395: invokespecial org/json/JSONObject.<init> ()V
      // 398: aload 2
      // 399: astore 7
      // 39b: aload 2
      // 39c: astore 6
      // 39e: aload 8
      // 3a0: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 3a5: checkcast java/lang/String
      // 3a8: astore 12
      // 3aa: aload 2
      // 3ab: astore 7
      // 3ad: aload 2
      // 3ae: astore 6
      // 3b0: aload 11
      // 3b2: aload 12
      // 3b4: invokevirtual org/json/JSONObject.optString (Ljava/lang/String;)Ljava/lang/String;
      // 3b7: astore 9
      // 3b9: aload 2
      // 3ba: astore 7
      // 3bc: aload 2
      // 3bd: astore 6
      // 3bf: new org/json/JSONArray
      // 3c2: astore 14
      // 3c4: aload 2
      // 3c5: astore 7
      // 3c7: aload 2
      // 3c8: astore 6
      // 3ca: aload 14
      // 3cc: aload 9
      // 3ce: invokespecial org/json/JSONArray.<init> (Ljava/lang/String;)V
      // 3d1: aload 2
      // 3d2: astore 7
      // 3d4: aload 2
      // 3d5: astore 6
      // 3d7: aload 10
      // 3d9: aload 12
      // 3db: aload 14
      // 3dd: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 3e0: pop
      // 3e1: aload 2
      // 3e2: astore 7
      // 3e4: aload 2
      // 3e5: astore 6
      // 3e7: aload 10
      // 3e9: invokevirtual org/json/JSONObject.length ()I
      // 3ec: ifle 372
      // 3ef: aload 2
      // 3f0: astore 7
      // 3f2: aload 2
      // 3f3: astore 6
      // 3f5: aload 13
      // 3f7: aload 10
      // 3f9: invokevirtual org/json/JSONArray.put (Ljava/lang/Object;)Lorg/json/JSONArray;
      // 3fc: pop
      // 3fd: goto 372
      // 400: aload 2
      // 401: astore 7
      // 403: aload 2
      // 404: astore 6
      // 406: aload 13
      // 408: invokevirtual org/json/JSONArray.length ()I
      // 40b: ifle 41e
      // 40e: aload 2
      // 40f: astore 7
      // 411: aload 2
      // 412: astore 6
      // 414: aload 1
      // 415: ldc_w "gkv"
      // 418: aload 13
      // 41a: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 41d: pop
      // 41e: aload 2
      // 41f: astore 7
      // 421: aload 2
      // 422: astore 6
      // 424: aload 5
      // 426: invokevirtual android/database/sqlite/SQLiteDatabase.setTransactionSuccessful ()V
      // 429: aload 2
      // 42a: ifnull 433
      // 42d: aload 2
      // 42e: invokeinterface android/database/Cursor.close ()V 1
      // 433: aload 5
      // 435: ifnull 483
      // 438: aload 5
      // 43a: astore 1
      // 43b: goto 47f
      // 43e: astore 1
      // 43f: aconst_null
      // 440: astore 1
      // 441: aload 6
      // 443: astore 2
      // 444: aload 1
      // 445: astore 5
      // 447: getstatic com/umeng/analytics/pro/i.d Landroid/content/Context;
      // 44a: invokestatic com/umeng/analytics/pro/h.a (Landroid/content/Context;)V
      // 44d: aload 6
      // 44f: ifnull 459
      // 452: aload 6
      // 454: invokeinterface android/database/Cursor.close ()V 1
      // 459: aload 1
      // 45a: ifnull 483
      // 45d: goto 47f
      // 460: astore 1
      // 461: aconst_null
      // 462: astore 1
      // 463: aload 7
      // 465: astore 2
      // 466: aload 1
      // 467: astore 5
      // 469: getstatic com/umeng/analytics/pro/i.d Landroid/content/Context;
      // 46c: invokestatic com/umeng/analytics/pro/h.a (Landroid/content/Context;)V
      // 46f: aload 7
      // 471: ifnull 47b
      // 474: aload 7
      // 476: invokeinterface android/database/Cursor.close ()V 1
      // 47b: aload 1
      // 47c: ifnull 483
      // 47f: aload 1
      // 480: invokevirtual android/database/sqlite/SQLiteDatabase.endTransaction ()V
      // 483: getstatic com/umeng/analytics/pro/i.d Landroid/content/Context;
      // 486: invokestatic com/umeng/analytics/pro/g.a (Landroid/content/Context;)Lcom/umeng/analytics/pro/g;
      // 489: invokevirtual com/umeng/analytics/pro/g.b ()V
      // 48c: return
      // 48d: astore 1
      // 48e: aload 2
      // 48f: ifnull 498
      // 492: aload 2
      // 493: invokeinterface android/database/Cursor.close ()V 1
      // 498: aload 5
      // 49a: ifnull 4a2
      // 49d: aload 5
      // 49f: invokevirtual android/database/sqlite/SQLiteDatabase.endTransaction ()V
      // 4a2: getstatic com/umeng/analytics/pro/i.d Landroid/content/Context;
      // 4a5: invokestatic com/umeng/analytics/pro/g.a (Landroid/content/Context;)Lcom/umeng/analytics/pro/g;
      // 4a8: invokevirtual com/umeng/analytics/pro/g.b ()V
      // 4ab: aload 1
      // 4ac: athrow
      // 4ad: astore 1
      // 4ae: aload 5
      // 4b0: astore 1
      // 4b1: goto 463
      // 4b4: astore 1
      // 4b5: aload 5
      // 4b7: astore 1
      // 4b8: goto 441
      // 4bb: astore 1
      // 4bc: goto 483
      // 4bf: astore 2
      // 4c0: goto 4a2
   }

   private String b(JSONObject param1, boolean param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aconst_null
      // 001: astore 3
      // 002: aconst_null
      // 003: astore 9
      // 005: aconst_null
      // 006: astore 10
      // 008: aconst_null
      // 009: astore 5
      // 00b: aconst_null
      // 00c: astore 4
      // 00e: aconst_null
      // 00f: astore 6
      // 011: getstatic com/umeng/analytics/pro/i.d Landroid/content/Context;
      // 014: invokestatic com/umeng/analytics/pro/g.a (Landroid/content/Context;)Lcom/umeng/analytics/pro/g;
      // 017: invokevirtual com/umeng/analytics/pro/g.a ()Landroid/database/sqlite/SQLiteDatabase;
      // 01a: astore 7
      // 01c: aload 7
      // 01e: invokevirtual android/database/sqlite/SQLiteDatabase.beginTransaction ()V
      // 021: aload 0
      // 022: ldc_w "__is"
      // 025: aload 7
      // 027: aconst_null
      // 028: aconst_null
      // 029: aconst_null
      // 02a: aconst_null
      // 02b: aconst_null
      // 02c: aconst_null
      // 02d: aconst_null
      // 02e: invokespecial com/umeng/analytics/pro/i.a (Ljava/lang/String;Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;
      // 031: astore 8
      // 033: aload 3
      // 034: astore 5
      // 036: aload 8
      // 038: ifnull 1f9
      // 03b: aload 9
      // 03d: astore 3
      // 03e: aload 10
      // 040: astore 4
      // 042: new org/json/JSONArray
      // 045: astore 11
      // 047: aload 9
      // 049: astore 3
      // 04a: aload 10
      // 04c: astore 4
      // 04e: aload 11
      // 050: invokespecial org/json/JSONArray.<init> ()V
      // 053: aload 6
      // 055: astore 5
      // 057: aload 5
      // 059: astore 6
      // 05b: aload 5
      // 05d: astore 3
      // 05e: aload 5
      // 060: astore 4
      // 062: aload 8
      // 064: invokeinterface android/database/Cursor.moveToNext ()Z 1
      // 069: ifeq 1d2
      // 06c: aload 5
      // 06e: astore 3
      // 06f: aload 5
      // 071: astore 4
      // 073: new org/json/JSONObject
      // 076: astore 10
      // 078: aload 5
      // 07a: astore 3
      // 07b: aload 5
      // 07d: astore 4
      // 07f: aload 10
      // 081: invokespecial org/json/JSONObject.<init> ()V
      // 084: aload 5
      // 086: astore 3
      // 087: aload 5
      // 089: astore 4
      // 08b: aload 8
      // 08d: aload 8
      // 08f: ldc "__e"
      // 091: invokeinterface android/database/Cursor.getColumnIndex (Ljava/lang/String;)I 2
      // 096: invokeinterface android/database/Cursor.getString (I)Ljava/lang/String; 2
      // 09b: astore 9
      // 09d: aload 5
      // 09f: astore 3
      // 0a0: aload 5
      // 0a2: astore 4
      // 0a4: aload 8
      // 0a6: aload 8
      // 0a8: ldc "__ii"
      // 0aa: invokeinterface android/database/Cursor.getColumnIndex (Ljava/lang/String;)I 2
      // 0af: invokeinterface android/database/Cursor.getString (I)Ljava/lang/String; 2
      // 0b4: astore 6
      // 0b6: aload 6
      // 0b8: astore 3
      // 0b9: aload 6
      // 0bb: astore 4
      // 0bd: aload 0
      // 0be: getfield com/umeng/analytics/pro/i.l Ljava/util/List;
      // 0c1: aload 6
      // 0c3: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 0c8: pop
      // 0c9: aload 6
      // 0cb: astore 3
      // 0cc: aload 6
      // 0ce: astore 4
      // 0d0: aload 8
      // 0d2: aload 8
      // 0d4: ldc "__sp"
      // 0d6: invokeinterface android/database/Cursor.getColumnIndex (Ljava/lang/String;)I 2
      // 0db: invokeinterface android/database/Cursor.getString (I)Ljava/lang/String; 2
      // 0e0: astore 13
      // 0e2: aload 6
      // 0e4: astore 3
      // 0e5: aload 6
      // 0e7: astore 4
      // 0e9: aload 8
      // 0eb: aload 8
      // 0ed: ldc "__pp"
      // 0ef: invokeinterface android/database/Cursor.getColumnIndex (Ljava/lang/String;)I 2
      // 0f4: invokeinterface android/database/Cursor.getString (I)Ljava/lang/String; 2
      // 0f9: astore 5
      // 0fb: aload 6
      // 0fd: astore 3
      // 0fe: aload 6
      // 100: astore 4
      // 102: aload 13
      // 104: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
      // 107: ifne 139
      // 10a: aload 6
      // 10c: astore 3
      // 10d: aload 6
      // 10f: astore 4
      // 111: new org/json/JSONObject
      // 114: astore 12
      // 116: aload 6
      // 118: astore 3
      // 119: aload 6
      // 11b: astore 4
      // 11d: aload 12
      // 11f: aload 0
      // 120: aload 13
      // 122: invokevirtual com/umeng/analytics/pro/i.d (Ljava/lang/String;)Ljava/lang/String;
      // 125: invokespecial org/json/JSONObject.<init> (Ljava/lang/String;)V
      // 128: aload 6
      // 12a: astore 3
      // 12b: aload 6
      // 12d: astore 4
      // 12f: aload 10
      // 131: ldc "_$sp"
      // 133: aload 12
      // 135: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 138: pop
      // 139: aload 6
      // 13b: astore 3
      // 13c: aload 6
      // 13e: astore 4
      // 140: aload 5
      // 142: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
      // 145: ifne 177
      // 148: aload 6
      // 14a: astore 3
      // 14b: aload 6
      // 14d: astore 4
      // 14f: new org/json/JSONObject
      // 152: astore 12
      // 154: aload 6
      // 156: astore 3
      // 157: aload 6
      // 159: astore 4
      // 15b: aload 12
      // 15d: aload 0
      // 15e: aload 5
      // 160: invokevirtual com/umeng/analytics/pro/i.d (Ljava/lang/String;)Ljava/lang/String;
      // 163: invokespecial org/json/JSONObject.<init> (Ljava/lang/String;)V
      // 166: aload 6
      // 168: astore 3
      // 169: aload 6
      // 16b: astore 4
      // 16d: aload 10
      // 16f: ldc "_$pp"
      // 171: aload 12
      // 173: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 176: pop
      // 177: aload 6
      // 179: astore 5
      // 17b: aload 6
      // 17d: astore 3
      // 17e: aload 6
      // 180: astore 4
      // 182: aload 9
      // 184: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
      // 187: ifne 057
      // 18a: aload 6
      // 18c: astore 3
      // 18d: aload 6
      // 18f: astore 4
      // 191: aload 10
      // 193: ldc "id"
      // 195: aload 6
      // 197: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 19a: pop
      // 19b: aload 6
      // 19d: astore 3
      // 19e: aload 6
      // 1a0: astore 4
      // 1a2: aload 10
      // 1a4: ldc "start_time"
      // 1a6: aload 9
      // 1a8: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 1ab: pop
      // 1ac: aload 6
      // 1ae: astore 3
      // 1af: aload 6
      // 1b1: astore 4
      // 1b3: aload 10
      // 1b5: invokevirtual org/json/JSONObject.length ()I
      // 1b8: ifle 1ca
      // 1bb: aload 6
      // 1bd: astore 3
      // 1be: aload 6
      // 1c0: astore 4
      // 1c2: aload 11
      // 1c4: aload 10
      // 1c6: invokevirtual org/json/JSONArray.put (Ljava/lang/Object;)Lorg/json/JSONArray;
      // 1c9: pop
      // 1ca: aload 6
      // 1cc: astore 5
      // 1ce: iload 2
      // 1cf: ifeq 057
      // 1d2: aload 6
      // 1d4: astore 5
      // 1d6: aload 6
      // 1d8: astore 3
      // 1d9: aload 6
      // 1db: astore 4
      // 1dd: aload 11
      // 1df: invokevirtual org/json/JSONArray.length ()I
      // 1e2: ifle 1f9
      // 1e5: aload 6
      // 1e7: astore 3
      // 1e8: aload 6
      // 1ea: astore 4
      // 1ec: aload 1
      // 1ed: ldc "sessions"
      // 1ef: aload 11
      // 1f1: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 1f4: pop
      // 1f5: aload 6
      // 1f7: astore 5
      // 1f9: aload 5
      // 1fb: astore 3
      // 1fc: aload 5
      // 1fe: astore 4
      // 200: aload 7
      // 202: invokevirtual android/database/sqlite/SQLiteDatabase.setTransactionSuccessful ()V
      // 205: aload 8
      // 207: ifnull 211
      // 20a: aload 8
      // 20c: invokeinterface android/database/Cursor.close ()V 1
      // 211: aload 7
      // 213: ifnull 21b
      // 216: aload 7
      // 218: invokevirtual android/database/sqlite/SQLiteDatabase.endTransaction ()V
      // 21b: getstatic com/umeng/analytics/pro/i.d Landroid/content/Context;
      // 21e: invokestatic com/umeng/analytics/pro/g.a (Landroid/content/Context;)Lcom/umeng/analytics/pro/g;
      // 221: invokevirtual com/umeng/analytics/pro/g.b ()V
      // 224: goto 2bd
      // 227: astore 1
      // 228: aload 3
      // 229: astore 1
      // 22a: aload 8
      // 22c: astore 4
      // 22e: aload 7
      // 230: astore 3
      // 231: goto 261
      // 234: astore 1
      // 235: aload 4
      // 237: astore 1
      // 238: aload 8
      // 23a: astore 4
      // 23c: aload 7
      // 23e: astore 3
      // 23f: goto 289
      // 242: astore 1
      // 243: aconst_null
      // 244: astore 1
      // 245: aload 5
      // 247: astore 4
      // 249: aload 7
      // 24b: astore 3
      // 24c: goto 261
      // 24f: astore 1
      // 250: aconst_null
      // 251: astore 1
      // 252: aload 7
      // 254: astore 3
      // 255: goto 289
      // 258: astore 1
      // 259: aconst_null
      // 25a: astore 1
      // 25b: aconst_null
      // 25c: astore 3
      // 25d: aload 5
      // 25f: astore 4
      // 261: aload 4
      // 263: astore 5
      // 265: aload 3
      // 266: astore 6
      // 268: getstatic com/umeng/analytics/pro/i.d Landroid/content/Context;
      // 26b: invokestatic com/umeng/analytics/pro/h.a (Landroid/content/Context;)V
      // 26e: aload 4
      // 270: ifnull 27a
      // 273: aload 4
      // 275: invokeinterface android/database/Cursor.close ()V 1
      // 27a: aload 1
      // 27b: astore 4
      // 27d: aload 3
      // 27e: ifnull 2b0
      // 281: goto 2a9
      // 284: astore 1
      // 285: aconst_null
      // 286: astore 1
      // 287: aconst_null
      // 288: astore 3
      // 289: aload 4
      // 28b: astore 5
      // 28d: aload 3
      // 28e: astore 6
      // 290: getstatic com/umeng/analytics/pro/i.d Landroid/content/Context;
      // 293: invokestatic com/umeng/analytics/pro/h.a (Landroid/content/Context;)V
      // 296: aload 4
      // 298: ifnull 2a2
      // 29b: aload 4
      // 29d: invokeinterface android/database/Cursor.close ()V 1
      // 2a2: aload 1
      // 2a3: astore 4
      // 2a5: aload 3
      // 2a6: ifnull 2b0
      // 2a9: aload 3
      // 2aa: invokevirtual android/database/sqlite/SQLiteDatabase.endTransaction ()V
      // 2ad: aload 1
      // 2ae: astore 4
      // 2b0: getstatic com/umeng/analytics/pro/i.d Landroid/content/Context;
      // 2b3: invokestatic com/umeng/analytics/pro/g.a (Landroid/content/Context;)Lcom/umeng/analytics/pro/g;
      // 2b6: invokevirtual com/umeng/analytics/pro/g.b ()V
      // 2b9: aload 4
      // 2bb: astore 5
      // 2bd: aload 5
      // 2bf: areturn
      // 2c0: astore 1
      // 2c1: aload 5
      // 2c3: ifnull 2cd
      // 2c6: aload 5
      // 2c8: invokeinterface android/database/Cursor.close ()V 1
      // 2cd: aload 6
      // 2cf: ifnull 2d7
      // 2d2: aload 6
      // 2d4: invokevirtual android/database/sqlite/SQLiteDatabase.endTransaction ()V
      // 2d7: getstatic com/umeng/analytics/pro/i.d Landroid/content/Context;
      // 2da: invokestatic com/umeng/analytics/pro/g.a (Landroid/content/Context;)Lcom/umeng/analytics/pro/g;
      // 2dd: invokevirtual com/umeng/analytics/pro/g.b ()V
      // 2e0: aload 1
      // 2e1: athrow
      // 2e2: astore 1
      // 2e3: goto 21b
      // 2e6: astore 3
      // 2e7: aload 1
      // 2e8: astore 4
      // 2ea: goto 2b0
      // 2ed: astore 3
      // 2ee: goto 2d7
   }

   private JSONArray b(JSONArray var1) {
      JSONArray var4 = new JSONArray();
      int var3 = var1.length();

      for (int var2 = 0; var2 < var3; var2++) {
         JSONObject var5 = var1.optJSONObject(var2);
         if (var5 != null && var5.optLong("duration") > 0L) {
            var4.put(var5);
         }
      }

      return var4;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void b(String var1, JSONObject var2, SQLiteDatabase var3) {
      long var4;
      JSONObject var6;
      JSONObject var8;
      try {
         var4 = (Long)var2.get("__e");
         var6 = var2.optJSONObject("__sp");
         var8 = var2.optJSONObject("__pp");
      } catch (Throwable var28) {
         boolean var10001 = false;
         return;
      }

      String var7;
      label140: {
         var7 = "";
         if (var6 != null) {
            try {
               if (var6.length() > 0) {
                  var29 = this.c(var6.toString());
                  break label140;
               }
            } catch (Throwable var27) {
               boolean var32 = false;
               return;
            }
         }

         var29 = "";
      }

      String var30 = var7;
      if (var8 != null) {
         var30 = var7;

         try {
            if (var8.length() > 0) {
               var30 = this.c(var8.toString());
            }
         } catch (Throwable var26) {
            boolean var33 = false;
            return;
         }
      }

      try {
         ContentValues var31 = new ContentValues();
         var31.put("__ii", var1);
         var31.put("__e", String.valueOf(var4));
         var31.put("__sp", var29);
         var31.put("__pp", var30);
         var31.put("__av", UMGlobalContext.getInstance(d).getAppVersion());
         var31.put("__vc", UMUtils.getAppVersionCode(d));
         var3.insert("__is", null, var31);
      } catch (Throwable var25) {
         boolean var34 = false;
         return;
      }
   }

   private void b(JSONObject param1, String param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aconst_null
      // 001: astore 5
      // 003: aconst_null
      // 004: astore 7
      // 006: aconst_null
      // 007: astore 6
      // 009: aconst_null
      // 00a: astore 4
      // 00c: getstatic com/umeng/analytics/pro/i.d Landroid/content/Context;
      // 00f: invokestatic com/umeng/analytics/pro/g.a (Landroid/content/Context;)Lcom/umeng/analytics/pro/g;
      // 012: invokevirtual com/umeng/analytics/pro/g.a ()Landroid/database/sqlite/SQLiteDatabase;
      // 015: astore 3
      // 016: aload 7
      // 018: astore 5
      // 01a: aload 6
      // 01c: astore 4
      // 01e: aload 3
      // 01f: invokevirtual android/database/sqlite/SQLiteDatabase.beginTransaction ()V
      // 022: aload 7
      // 024: astore 5
      // 026: aload 6
      // 028: astore 4
      // 02a: aload 2
      // 02b: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
      // 02e: ifne 055
      // 031: aload 7
      // 033: astore 5
      // 035: aload 6
      // 037: astore 4
      // 039: aload 0
      // 03a: ldc_w "__er"
      // 03d: aload 3
      // 03e: aconst_null
      // 03f: ldc_w "__i=? "
      // 042: bipush 1
      // 043: anewarray 293
      // 046: dup
      // 047: bipush 0
      // 048: aload 2
      // 049: aastore
      // 04a: aconst_null
      // 04b: aconst_null
      // 04c: aconst_null
      // 04d: aconst_null
      // 04e: invokespecial com/umeng/analytics/pro/i.a (Ljava/lang/String;Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;
      // 051: astore 2
      // 052: goto 06d
      // 055: aload 7
      // 057: astore 5
      // 059: aload 6
      // 05b: astore 4
      // 05d: aload 0
      // 05e: ldc_w "__er"
      // 061: aload 3
      // 062: aconst_null
      // 063: aconst_null
      // 064: aconst_null
      // 065: aconst_null
      // 066: aconst_null
      // 067: aconst_null
      // 068: aconst_null
      // 069: invokespecial com/umeng/analytics/pro/i.a (Ljava/lang/String;Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;
      // 06c: astore 2
      // 06d: aload 2
      // 06e: ifnull 105
      // 071: aload 2
      // 072: astore 5
      // 074: aload 2
      // 075: astore 4
      // 077: new org/json/JSONArray
      // 07a: astore 6
      // 07c: aload 2
      // 07d: astore 5
      // 07f: aload 2
      // 080: astore 4
      // 082: aload 6
      // 084: invokespecial org/json/JSONArray.<init> ()V
      // 087: aload 2
      // 088: astore 5
      // 08a: aload 2
      // 08b: astore 4
      // 08d: aload 2
      // 08e: invokeinterface android/database/Cursor.moveToNext ()Z 1
      // 093: ifeq 0e7
      // 096: aload 2
      // 097: astore 5
      // 099: aload 2
      // 09a: astore 4
      // 09c: aload 2
      // 09d: aload 2
      // 09e: ldc "__a"
      // 0a0: invokeinterface android/database/Cursor.getColumnIndex (Ljava/lang/String;)I 2
      // 0a5: invokeinterface android/database/Cursor.getString (I)Ljava/lang/String; 2
      // 0aa: astore 8
      // 0ac: aload 2
      // 0ad: astore 5
      // 0af: aload 2
      // 0b0: astore 4
      // 0b2: aload 8
      // 0b4: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
      // 0b7: ifne 087
      // 0ba: aload 2
      // 0bb: astore 5
      // 0bd: aload 2
      // 0be: astore 4
      // 0c0: new org/json/JSONObject
      // 0c3: astore 7
      // 0c5: aload 2
      // 0c6: astore 5
      // 0c8: aload 2
      // 0c9: astore 4
      // 0cb: aload 7
      // 0cd: aload 0
      // 0ce: aload 8
      // 0d0: invokevirtual com/umeng/analytics/pro/i.d (Ljava/lang/String;)Ljava/lang/String;
      // 0d3: invokespecial org/json/JSONObject.<init> (Ljava/lang/String;)V
      // 0d6: aload 2
      // 0d7: astore 5
      // 0d9: aload 2
      // 0da: astore 4
      // 0dc: aload 6
      // 0de: aload 7
      // 0e0: invokevirtual org/json/JSONArray.put (Ljava/lang/Object;)Lorg/json/JSONArray;
      // 0e3: pop
      // 0e4: goto 087
      // 0e7: aload 2
      // 0e8: astore 5
      // 0ea: aload 2
      // 0eb: astore 4
      // 0ed: aload 6
      // 0ef: invokevirtual org/json/JSONArray.length ()I
      // 0f2: ifle 105
      // 0f5: aload 2
      // 0f6: astore 5
      // 0f8: aload 2
      // 0f9: astore 4
      // 0fb: aload 1
      // 0fc: ldc_w "error"
      // 0ff: aload 6
      // 101: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 104: pop
      // 105: aload 2
      // 106: astore 5
      // 108: aload 2
      // 109: astore 4
      // 10b: aload 3
      // 10c: invokevirtual android/database/sqlite/SQLiteDatabase.setTransactionSuccessful ()V
      // 10f: aload 2
      // 110: ifnull 119
      // 113: aload 2
      // 114: invokeinterface android/database/Cursor.close ()V 1
      // 119: aload 3
      // 11a: ifnull 165
      // 11d: aload 3
      // 11e: astore 1
      // 11f: goto 161
      // 122: astore 1
      // 123: aconst_null
      // 124: astore 1
      // 125: aload 4
      // 127: astore 3
      // 128: aload 1
      // 129: astore 2
      // 12a: getstatic com/umeng/analytics/pro/i.d Landroid/content/Context;
      // 12d: invokestatic com/umeng/analytics/pro/h.a (Landroid/content/Context;)V
      // 130: aload 4
      // 132: ifnull 13c
      // 135: aload 4
      // 137: invokeinterface android/database/Cursor.close ()V 1
      // 13c: aload 1
      // 13d: ifnull 165
      // 140: goto 161
      // 143: astore 1
      // 144: aconst_null
      // 145: astore 1
      // 146: aload 5
      // 148: astore 3
      // 149: aload 1
      // 14a: astore 2
      // 14b: getstatic com/umeng/analytics/pro/i.d Landroid/content/Context;
      // 14e: invokestatic com/umeng/analytics/pro/h.a (Landroid/content/Context;)V
      // 151: aload 5
      // 153: ifnull 15d
      // 156: aload 5
      // 158: invokeinterface android/database/Cursor.close ()V 1
      // 15d: aload 1
      // 15e: ifnull 165
      // 161: aload 1
      // 162: invokevirtual android/database/sqlite/SQLiteDatabase.endTransaction ()V
      // 165: getstatic com/umeng/analytics/pro/i.d Landroid/content/Context;
      // 168: invokestatic com/umeng/analytics/pro/g.a (Landroid/content/Context;)Lcom/umeng/analytics/pro/g;
      // 16b: invokevirtual com/umeng/analytics/pro/g.b ()V
      // 16e: return
      // 16f: astore 1
      // 170: aload 3
      // 171: ifnull 17a
      // 174: aload 3
      // 175: invokeinterface android/database/Cursor.close ()V 1
      // 17a: aload 2
      // 17b: ifnull 182
      // 17e: aload 2
      // 17f: invokevirtual android/database/sqlite/SQLiteDatabase.endTransaction ()V
      // 182: getstatic com/umeng/analytics/pro/i.d Landroid/content/Context;
      // 185: invokestatic com/umeng/analytics/pro/g.a (Landroid/content/Context;)Lcom/umeng/analytics/pro/g;
      // 188: invokevirtual com/umeng/analytics/pro/g.b ()V
      // 18b: aload 1
      // 18c: athrow
      // 18d: astore 1
      // 18e: aload 3
      // 18f: astore 1
      // 190: goto 146
      // 193: astore 1
      // 194: aload 3
      // 195: astore 1
      // 196: goto 125
      // 199: astore 1
      // 19a: goto 165
      // 19d: astore 2
      // 19e: goto 182
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void c(String var1, JSONObject var2, SQLiteDatabase var3) {
      Cursor var6;
      label602: {
         label595: {
            String var7;
            JSONObject var9;
            label590: {
               label596: {
                  try {
                     var9 = var2.optJSONObject("__d");
                  } catch (Throwable var99) {
                     boolean var10001 = false;
                     break label596;
                  }

                  if (var9 == null) {
                     var7 = null;
                     var6 = null;
                     break label590;
                  }

                  try {
                     var6 = this.a("__sd", var3, new String[]{"__d"}, "__ii=? ", new String[]{var1}, null, null, null, null);
                  } catch (Throwable var98) {
                     boolean var107 = false;
                     break label596;
                  }

                  if (var6 != null) {
                     var7 = null;

                     while (true) {
                        try {
                           if (!var6.moveToNext()) {
                              break label590;
                           }

                           var7 = this.d(var6.getString(var6.getColumnIndex("__d")));
                        } finally {
                           ;
                        }
                     }
                  }

                  var7 = null;
                  break label590;
               }

               var100 = null;
               break label595;
            }

            label597: {
               if (var9 != null) {
                  JSONArray var8;
                  try {
                     var8 = new JSONArray();
                  } catch (Throwable var95) {
                     boolean var108 = false;
                     break label597;
                  }

                  try {
                     if (!TextUtils.isEmpty(var7)) {
                        var8 = new JSONArray(var7);
                     }
                  } catch (Throwable var96) {
                     boolean var109 = false;
                     break label597;
                  }

                  try {
                     var8.put(var9);
                     var7 = this.c(var8.toString());
                     if (!TextUtils.isEmpty(var7)) {
                        StringBuilder var105 = new StringBuilder();
                        var105.append("update  __sd set __d=\"");
                        var105.append(var7);
                        var105.append("\" where ");
                        var105.append("__ii");
                        var105.append("=\"");
                        var105.append(var1);
                        var105.append("\"");
                        var3.execSQL(var105.toString());
                     }
                  } catch (Throwable var94) {
                     boolean var110 = false;
                     break label597;
                  }
               }

               try {
                  var103 = var2.optJSONObject("__c");
               } catch (Throwable var93) {
                  boolean var111 = false;
                  break label597;
               }

               if (var103 != null) {
                  try {
                     String var106 = this.c(var103.toString());
                     if (!TextUtils.isEmpty(var106)) {
                        StringBuilder var104 = new StringBuilder();
                        var104.append("update  __sd set __c=\"");
                        var104.append(var106);
                        var104.append("\" where ");
                        var104.append("__ii");
                        var104.append("=\"");
                        var104.append(var1);
                        var104.append("\"");
                        var3.execSQL(var104.toString());
                     }
                  } catch (Throwable var92) {
                     boolean var112 = false;
                     break label597;
                  }
               }

               label554:
               try {
                  long var4 = var2.optLong("__f");
                  StringBuilder var101 = new StringBuilder();
                  var101.append("update  __sd set __f=\"");
                  var101.append(String.valueOf(var4));
                  var101.append("\" where ");
                  var101.append("__ii");
                  var101.append("=\"");
                  var101.append(var1);
                  var101.append("\"");
                  var3.execSQL(var101.toString());
                  break label602;
               } catch (Throwable var91) {
                  boolean var113 = false;
                  break label554;
               }
            }

            var100 = var6;
         }

         if (var100 != null) {
            var100.close();
         }

         return;
      }

      if (var6 != null) {
         var6.close();
      }
   }

   private void k() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: aload 0
      // 01: monitorenter
      // 02: aload 0
      // 03: invokespecial com/umeng/analytics/pro/i.l ()V
      // 06: aload 0
      // 07: getfield com/umeng/analytics/pro/i.i Ljava/util/List;
      // 0a: invokeinterface java/util/List.clear ()V 1
      // 0f: aload 0
      // 10: getfield com/umeng/analytics/pro/i.l Ljava/util/List;
      // 13: invokeinterface java/util/List.clear ()V 1
      // 18: aload 0
      // 19: getfield com/umeng/analytics/pro/i.j Ljava/util/List;
      // 1c: invokeinterface java/util/List.clear ()V 1
      // 21: aload 0
      // 22: monitorexit
      // 23: return
      // 24: astore 1
      // 25: aload 0
      // 26: monitorexit
      // 27: aload 1
      // 28: athrow
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void l() {
      String var4;
      try {
         if (!TextUtils.isEmpty(e)) {
            return;
         }

         var4 = UMUtils.getMultiProcessSP(d, "ek__id");
      } catch (Throwable var161) {
         boolean var10001 = false;
         return;
      }

      String var5 = var4;

      label1006: {
         try {
            if (!TextUtils.isEmpty(var4)) {
               break label1006;
            }

            var5 = PreferenceWrapper.getDefault(d).getString("ek__id", null);
         } catch (Throwable var160) {
            boolean var169 = false;
            return;
         }

         var4 = var5;

         try {
            if (TextUtils.isEmpty(var5)) {
               var4 = UMUtils.genId();
            }
         } catch (Throwable var159) {
            boolean var170 = false;
            return;
         }

         var5 = var4;

         try {
            if (TextUtils.isEmpty(var4)) {
               break label1006;
            }

            UMUtils.setMultiProcessSP(d, "ek__id", var4);
         } catch (Throwable var158) {
            boolean var171 = false;
            return;
         }

         var5 = var4;
      }

      label1007: {
         try {
            if (TextUtils.isEmpty(var5)) {
               break label1007;
            }

            var4 = var5.substring(1, 9);
            var167 = new StringBuilder();
         } catch (Throwable var157) {
            boolean var172 = false;
            return;
         }

         int var2 = 0;

         while (true) {
            label969: {
               char var1;
               label968: {
                  try {
                     if (var2 >= var4.length()) {
                        break;
                     }

                     var1 = var4.charAt(var2);
                     if (!Character.isDigit(var1)) {
                        break label968;
                     }

                     if (Integer.parseInt(Character.toString(var1)) == 0) {
                        var167.append(0);
                        break label969;
                     }
                  } catch (Throwable var156) {
                     boolean var173 = false;
                     return;
                  }

                  try {
                     var167.append(10 - Integer.parseInt(Character.toString(var1)));
                     break label969;
                  } catch (Throwable var155) {
                     boolean var174 = false;
                     return;
                  }
               }

               try {
                  var167.append(var1);
               } catch (Throwable var154) {
                  boolean var175 = false;
                  return;
               }
            }

            var2++;
         }

         try {
            e = var167.toString();
         } catch (Throwable var153) {
            boolean var176 = false;
            return;
         }
      }

      boolean var3;
      try {
         if (TextUtils.isEmpty(e)) {
            return;
         }

         StringBuilder var164 = new StringBuilder();
         var164.append(e);
         StringBuilder var168 = new StringBuilder(e);
         var164.append(var168.reverse().toString());
         e = var164.toString();
         var4 = UMUtils.getMultiProcessSP(d, "ek_key");
         var3 = TextUtils.isEmpty(var4);
      } catch (Throwable var152) {
         boolean var177 = false;
         return;
      }

      if (var3) {
         try {
            UMUtils.setMultiProcessSP(d, "ek_key", this.c("umeng+"));
         } catch (Throwable var150) {
            boolean var178 = false;
            return;
         }
      } else {
         try {
            if (!"umeng+".equals(this.d(var4))) {
               this.b(true, false);
               this.a(true, false);
               this.h();
               this.i();
            }
         } catch (Throwable var151) {
            boolean var179 = false;
            return;
         }
      }
   }

   public long a(String param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aconst_null
      // 01: astore 9
      // 03: aconst_null
      // 04: astore 10
      // 06: aconst_null
      // 07: astore 12
      // 09: aconst_null
      // 0a: astore 11
      // 0c: lconst_0
      // 0d: lstore 4
      // 0f: getstatic com/umeng/analytics/pro/i.d Landroid/content/Context;
      // 12: invokestatic com/umeng/analytics/pro/g.a (Landroid/content/Context;)Lcom/umeng/analytics/pro/g;
      // 15: invokevirtual com/umeng/analytics/pro/g.a ()Landroid/database/sqlite/SQLiteDatabase;
      // 18: astore 8
      // 1a: aload 11
      // 1c: astore 9
      // 1e: aload 12
      // 20: astore 10
      // 22: aload 8
      // 24: invokevirtual android/database/sqlite/SQLiteDatabase.beginTransaction ()V
      // 27: aload 11
      // 29: astore 9
      // 2b: aload 12
      // 2d: astore 10
      // 2f: aload 0
      // 30: ldc "__sd"
      // 32: aload 8
      // 34: bipush 1
      // 35: anewarray 293
      // 38: dup
      // 39: bipush 0
      // 3a: ldc "__f"
      // 3c: aastore
      // 3d: ldc_w "__ii=? "
      // 40: bipush 1
      // 41: anewarray 293
      // 44: dup
      // 45: bipush 0
      // 46: aload 1
      // 47: aastore
      // 48: aconst_null
      // 49: aconst_null
      // 4a: aconst_null
      // 4b: aconst_null
      // 4c: invokespecial com/umeng/analytics/pro/i.a (Ljava/lang/String;Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;
      // 4f: astore 1
      // 50: lload 4
      // 52: lstore 2
      // 53: aload 1
      // 54: ifnull 79
      // 57: aload 1
      // 58: astore 9
      // 5a: aload 1
      // 5b: astore 10
      // 5d: aload 1
      // 5e: invokeinterface android/database/Cursor.moveToFirst ()Z 1
      // 63: pop
      // 64: aload 1
      // 65: astore 9
      // 67: aload 1
      // 68: astore 10
      // 6a: aload 1
      // 6b: aload 1
      // 6c: ldc "__f"
      // 6e: invokeinterface android/database/Cursor.getColumnIndex (Ljava/lang/String;)I 2
      // 73: invokeinterface android/database/Cursor.getLong (I)J 2
      // 78: lstore 2
      // 79: aload 1
      // 7a: ifnull 86
      // 7d: lload 2
      // 7e: lstore 6
      // 80: aload 1
      // 81: invokeinterface android/database/Cursor.close ()V 1
      // 86: lload 2
      // 87: lstore 6
      // 89: aload 8
      // 8b: ifnull e5
      // 8e: goto da
      // 91: astore 1
      // 92: goto 99
      // 95: astore 1
      // 96: aconst_null
      // 97: astore 8
      // 99: aload 9
      // 9b: ifnull a5
      // 9e: aload 9
      // a0: invokeinterface android/database/Cursor.close ()V 1
      // a5: aload 8
      // a7: ifnull af
      // aa: aload 8
      // ac: invokevirtual android/database/sqlite/SQLiteDatabase.endTransaction ()V
      // af: getstatic com/umeng/analytics/pro/i.d Landroid/content/Context;
      // b2: invokestatic com/umeng/analytics/pro/g.a (Landroid/content/Context;)Lcom/umeng/analytics/pro/g;
      // b5: invokevirtual com/umeng/analytics/pro/g.b ()V
      // b8: aload 1
      // b9: athrow
      // ba: astore 1
      // bb: aconst_null
      // bc: astore 8
      // be: aload 10
      // c0: ifnull ce
      // c3: lload 4
      // c5: lstore 6
      // c7: aload 10
      // c9: invokeinterface android/database/Cursor.close ()V 1
      // ce: lload 4
      // d0: lstore 6
      // d2: aload 8
      // d4: ifnull e5
      // d7: lload 4
      // d9: lstore 2
      // da: lload 2
      // db: lstore 6
      // dd: aload 8
      // df: invokevirtual android/database/sqlite/SQLiteDatabase.endTransaction ()V
      // e2: lload 2
      // e3: lstore 6
      // e5: getstatic com/umeng/analytics/pro/i.d Landroid/content/Context;
      // e8: invokestatic com/umeng/analytics/pro/g.a (Landroid/content/Context;)Lcom/umeng/analytics/pro/g;
      // eb: invokevirtual com/umeng/analytics/pro/g.b ()V
      // ee: lload 6
      // f0: lreturn
      // f1: astore 1
      // f2: goto be
      // f5: astore 1
      // f6: goto e5
      // f9: astore 8
      // fb: goto af
   }

   public JSONObject a(boolean var1) {
      this.a();
      this.j.clear();
      JSONObject var3 = new JSONObject();
      if (!var1) {
         this.a(var3, var1);
         this.b(var3, null);
         this.a(var3, null);
      } else {
         String var2 = this.a(var3, var1);
         if (!TextUtils.isEmpty(var2)) {
            this.b(var3, var2);
            this.a(var3, var2);
         }
      }

      return var3;
   }

   public void a() {
      this.i.clear();
   }

   public void a(JSONArray param1) {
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
      // 004: astore 5
      // 006: getstatic com/umeng/analytics/pro/i.d Landroid/content/Context;
      // 009: invokestatic com/umeng/analytics/pro/g.a (Landroid/content/Context;)Lcom/umeng/analytics/pro/g;
      // 00c: invokevirtual com/umeng/analytics/pro/g.a ()Landroid/database/sqlite/SQLiteDatabase;
      // 00f: astore 6
      // 011: aload 6
      // 013: invokevirtual android/database/sqlite/SQLiteDatabase.beginTransaction ()V
      // 016: bipush 0
      // 017: istore 2
      // 018: aload 1
      // 019: invokevirtual org/json/JSONArray.length ()I
      // 01c: istore 3
      // 01d: iload 2
      // 01e: iload 3
      // 01f: if_icmpge 0ed
      // 022: aload 1
      // 023: iload 2
      // 024: invokevirtual org/json/JSONArray.getJSONObject (I)Lorg/json/JSONObject;
      // 027: astore 9
      // 029: new android/content/ContentValues
      // 02c: astore 8
      // 02e: aload 8
      // 030: invokespecial android/content/ContentValues.<init> ()V
      // 033: aload 9
      // 035: ldc_w "__i"
      // 038: invokevirtual org/json/JSONObject.optString (Ljava/lang/String;)Ljava/lang/String;
      // 03b: astore 7
      // 03d: aload 7
      // 03f: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
      // 042: istore 4
      // 044: iload 4
      // 046: ifne 058
      // 049: aload 7
      // 04b: astore 5
      // 04d: ldc_w "-1"
      // 050: aload 7
      // 052: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 055: ifeq 071
      // 058: invokestatic com/umeng/analytics/pro/u.a ()Lcom/umeng/analytics/pro/u;
      // 05b: invokevirtual com/umeng/analytics/pro/u.b ()Ljava/lang/String;
      // 05e: astore 7
      // 060: aload 7
      // 062: astore 5
      // 064: aload 7
      // 066: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
      // 069: ifeq 071
      // 06c: ldc_w "-1"
      // 06f: astore 5
      // 071: aload 8
      // 073: ldc_w "__i"
      // 076: aload 5
      // 078: invokevirtual android/content/ContentValues.put (Ljava/lang/String;Ljava/lang/String;)V
      // 07b: aload 8
      // 07d: ldc "__e"
      // 07f: aload 9
      // 081: ldc "id"
      // 083: invokevirtual org/json/JSONObject.optString (Ljava/lang/String;)Ljava/lang/String;
      // 086: invokevirtual android/content/ContentValues.put (Ljava/lang/String;Ljava/lang/String;)V
      // 089: aload 8
      // 08b: ldc_w "__t"
      // 08e: aload 9
      // 090: ldc_w "__t"
      // 093: invokevirtual org/json/JSONObject.optInt (Ljava/lang/String;)I
      // 096: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 099: invokevirtual android/content/ContentValues.put (Ljava/lang/String;Ljava/lang/Integer;)V
      // 09c: aload 8
      // 09e: ldc_w "__av"
      // 0a1: getstatic com/umeng/analytics/pro/i.d Landroid/content/Context;
      // 0a4: invokestatic com/umeng/commonsdk/utils/UMUtils.getAppVersionName (Landroid/content/Context;)Ljava/lang/String;
      // 0a7: invokevirtual android/content/ContentValues.put (Ljava/lang/String;Ljava/lang/String;)V
      // 0aa: aload 8
      // 0ac: ldc_w "__vc"
      // 0af: getstatic com/umeng/analytics/pro/i.d Landroid/content/Context;
      // 0b2: invokestatic com/umeng/commonsdk/utils/UMUtils.getAppVersionCode (Landroid/content/Context;)Ljava/lang/String;
      // 0b5: invokevirtual android/content/ContentValues.put (Ljava/lang/String;Ljava/lang/String;)V
      // 0b8: aload 9
      // 0ba: ldc_w "__i"
      // 0bd: invokevirtual org/json/JSONObject.remove (Ljava/lang/String;)Ljava/lang/Object;
      // 0c0: pop
      // 0c1: aload 9
      // 0c3: ldc_w "__t"
      // 0c6: invokevirtual org/json/JSONObject.remove (Ljava/lang/String;)Ljava/lang/Object;
      // 0c9: pop
      // 0ca: aload 8
      // 0cc: ldc_w "__s"
      // 0cf: aload 0
      // 0d0: aload 9
      // 0d2: invokevirtual org/json/JSONObject.toString ()Ljava/lang/String;
      // 0d5: invokevirtual com/umeng/analytics/pro/i.c (Ljava/lang/String;)Ljava/lang/String;
      // 0d8: invokevirtual android/content/ContentValues.put (Ljava/lang/String;Ljava/lang/String;)V
      // 0db: aload 6
      // 0dd: ldc_w "__et"
      // 0e0: aconst_null
      // 0e1: aload 8
      // 0e3: invokevirtual android/database/sqlite/SQLiteDatabase.insert (Ljava/lang/String;Ljava/lang/String;Landroid/content/ContentValues;)J
      // 0e6: pop2
      // 0e7: iinc 2 1
      // 0ea: goto 018
      // 0ed: aload 6
      // 0ef: invokevirtual android/database/sqlite/SQLiteDatabase.setTransactionSuccessful ()V
      // 0f2: aload 6
      // 0f4: ifnull 115
      // 0f7: aload 6
      // 0f9: invokevirtual android/database/sqlite/SQLiteDatabase.endTransaction ()V
      // 0fc: goto 115
      // 0ff: astore 1
      // 100: aload 6
      // 102: astore 1
      // 103: goto 10d
      // 106: astore 1
      // 107: aload 6
      // 109: astore 1
      // 10a: goto 121
      // 10d: aload 1
      // 10e: ifnull 115
      // 111: aload 1
      // 112: invokevirtual android/database/sqlite/SQLiteDatabase.endTransaction ()V
      // 115: getstatic com/umeng/analytics/pro/i.d Landroid/content/Context;
      // 118: invokestatic com/umeng/analytics/pro/g.a (Landroid/content/Context;)Lcom/umeng/analytics/pro/g;
      // 11b: invokevirtual com/umeng/analytics/pro/g.b ()V
      // 11e: goto 12e
      // 121: getstatic com/umeng/analytics/pro/i.d Landroid/content/Context;
      // 124: invokestatic com/umeng/analytics/pro/h.a (Landroid/content/Context;)V
      // 127: aload 1
      // 128: ifnull 115
      // 12b: goto 111
      // 12e: return
      // 12f: astore 5
      // 131: aload 1
      // 132: ifnull 139
      // 135: aload 1
      // 136: invokevirtual android/database/sqlite/SQLiteDatabase.endTransaction ()V
      // 139: getstatic com/umeng/analytics/pro/i.d Landroid/content/Context;
      // 13c: invokestatic com/umeng/analytics/pro/g.a (Landroid/content/Context;)Lcom/umeng/analytics/pro/g;
      // 13f: invokevirtual com/umeng/analytics/pro/g.b ()V
      // 142: aload 5
      // 144: athrow
      // 145: astore 1
      // 146: aload 7
      // 148: astore 1
      // 149: goto 121
      // 14c: astore 1
      // 14d: aload 5
      // 14f: astore 1
      // 150: goto 10d
      // 153: astore 5
      // 155: goto 0e7
      // 158: astore 1
      // 159: goto 115
      // 15c: astore 1
      // 15d: goto 139
   }

   public void a(boolean param1, String param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aconst_null
      // 001: astore 3
      // 002: aconst_null
      // 003: astore 4
      // 005: getstatic com/umeng/analytics/pro/i.d Landroid/content/Context;
      // 008: invokestatic com/umeng/analytics/pro/g.a (Landroid/content/Context;)Lcom/umeng/analytics/pro/g;
      // 00b: invokevirtual com/umeng/analytics/pro/g.a ()Landroid/database/sqlite/SQLiteDatabase;
      // 00e: astore 5
      // 010: aload 5
      // 012: astore 4
      // 014: aload 5
      // 016: astore 3
      // 017: aload 5
      // 019: invokevirtual android/database/sqlite/SQLiteDatabase.beginTransaction ()V
      // 01c: aload 5
      // 01e: astore 4
      // 020: aload 5
      // 022: astore 3
      // 023: aload 2
      // 024: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
      // 027: ifne 13f
      // 02a: aload 5
      // 02c: astore 4
      // 02e: aload 5
      // 030: astore 3
      // 031: new java/lang/StringBuilder
      // 034: astore 6
      // 036: aload 5
      // 038: astore 4
      // 03a: aload 5
      // 03c: astore 3
      // 03d: aload 6
      // 03f: invokespecial java/lang/StringBuilder.<init> ()V
      // 042: aload 5
      // 044: astore 4
      // 046: aload 5
      // 048: astore 3
      // 049: aload 6
      // 04b: ldc_w "delete from __er where __i=\""
      // 04e: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 051: pop
      // 052: aload 5
      // 054: astore 4
      // 056: aload 5
      // 058: astore 3
      // 059: aload 6
      // 05b: aload 2
      // 05c: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 05f: pop
      // 060: aload 5
      // 062: astore 4
      // 064: aload 5
      // 066: astore 3
      // 067: aload 6
      // 069: ldc_w "\""
      // 06c: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 06f: pop
      // 070: aload 5
      // 072: astore 4
      // 074: aload 5
      // 076: astore 3
      // 077: aload 5
      // 079: aload 6
      // 07b: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 07e: invokevirtual android/database/sqlite/SQLiteDatabase.execSQL (Ljava/lang/String;)V
      // 081: aload 5
      // 083: astore 4
      // 085: aload 5
      // 087: astore 3
      // 088: new java/lang/StringBuilder
      // 08b: astore 6
      // 08d: aload 5
      // 08f: astore 4
      // 091: aload 5
      // 093: astore 3
      // 094: aload 6
      // 096: invokespecial java/lang/StringBuilder.<init> ()V
      // 099: aload 5
      // 09b: astore 4
      // 09d: aload 5
      // 09f: astore 3
      // 0a0: aload 6
      // 0a2: ldc_w "delete from __et where __i=\""
      // 0a5: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0a8: pop
      // 0a9: aload 5
      // 0ab: astore 4
      // 0ad: aload 5
      // 0af: astore 3
      // 0b0: aload 6
      // 0b2: aload 2
      // 0b3: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0b6: pop
      // 0b7: aload 5
      // 0b9: astore 4
      // 0bb: aload 5
      // 0bd: astore 3
      // 0be: aload 6
      // 0c0: ldc_w "\""
      // 0c3: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0c6: pop
      // 0c7: aload 5
      // 0c9: astore 4
      // 0cb: aload 5
      // 0cd: astore 3
      // 0ce: aload 5
      // 0d0: aload 6
      // 0d2: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 0d5: invokevirtual android/database/sqlite/SQLiteDatabase.execSQL (Ljava/lang/String;)V
      // 0d8: aload 5
      // 0da: astore 4
      // 0dc: aload 5
      // 0de: astore 3
      // 0df: aload 0
      // 0e0: getfield com/umeng/analytics/pro/i.j Ljava/util/List;
      // 0e3: invokeinterface java/util/List.clear ()V 1
      // 0e8: aload 5
      // 0ea: astore 4
      // 0ec: aload 5
      // 0ee: astore 3
      // 0ef: new java/lang/StringBuilder
      // 0f2: astore 6
      // 0f4: aload 5
      // 0f6: astore 4
      // 0f8: aload 5
      // 0fa: astore 3
      // 0fb: aload 6
      // 0fd: invokespecial java/lang/StringBuilder.<init> ()V
      // 100: aload 5
      // 102: astore 4
      // 104: aload 5
      // 106: astore 3
      // 107: aload 6
      // 109: ldc_w "delete from __sd where __ii=\""
      // 10c: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 10f: pop
      // 110: aload 5
      // 112: astore 4
      // 114: aload 5
      // 116: astore 3
      // 117: aload 6
      // 119: aload 2
      // 11a: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 11d: pop
      // 11e: aload 5
      // 120: astore 4
      // 122: aload 5
      // 124: astore 3
      // 125: aload 6
      // 127: ldc_w "\""
      // 12a: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 12d: pop
      // 12e: aload 5
      // 130: astore 4
      // 132: aload 5
      // 134: astore 3
      // 135: aload 5
      // 137: aload 6
      // 139: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 13c: invokevirtual android/database/sqlite/SQLiteDatabase.execSQL (Ljava/lang/String;)V
      // 13f: aload 5
      // 141: astore 4
      // 143: aload 5
      // 145: astore 3
      // 146: aload 5
      // 148: invokevirtual android/database/sqlite/SQLiteDatabase.setTransactionSuccessful ()V
      // 14b: aload 5
      // 14d: ifnull 163
      // 150: aload 5
      // 152: astore 3
      // 153: goto 15f
      // 156: astore 2
      // 157: aload 4
      // 159: ifnull 163
      // 15c: aload 4
      // 15e: astore 3
      // 15f: aload 3
      // 160: invokevirtual android/database/sqlite/SQLiteDatabase.endTransaction ()V
      // 163: getstatic com/umeng/analytics/pro/i.d Landroid/content/Context;
      // 166: invokestatic com/umeng/analytics/pro/g.a (Landroid/content/Context;)Lcom/umeng/analytics/pro/g;
      // 169: invokevirtual com/umeng/analytics/pro/g.b ()V
      // 16c: goto 17d
      // 16f: astore 2
      // 170: getstatic com/umeng/analytics/pro/i.d Landroid/content/Context;
      // 173: invokestatic com/umeng/analytics/pro/h.a (Landroid/content/Context;)V
      // 176: aload 3
      // 177: ifnull 163
      // 17a: goto 15f
      // 17d: return
      // 17e: astore 2
      // 17f: aload 3
      // 180: ifnull 187
      // 183: aload 3
      // 184: invokevirtual android/database/sqlite/SQLiteDatabase.endTransaction ()V
      // 187: getstatic com/umeng/analytics/pro/i.d Landroid/content/Context;
      // 18a: invokestatic com/umeng/analytics/pro/g.a (Landroid/content/Context;)Lcom/umeng/analytics/pro/g;
      // 18d: invokevirtual com/umeng/analytics/pro/g.b ()V
      // 190: aload 2
      // 191: athrow
      // 192: astore 2
      // 193: goto 163
      // 196: astore 3
      // 197: goto 187
   }

   public void a(boolean param1, boolean param2) {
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
      // 006: getstatic com/umeng/analytics/pro/i.d Landroid/content/Context;
      // 009: invokestatic com/umeng/analytics/pro/g.a (Landroid/content/Context;)Lcom/umeng/analytics/pro/g;
      // 00c: invokevirtual com/umeng/analytics/pro/g.a ()Landroid/database/sqlite/SQLiteDatabase;
      // 00f: astore 8
      // 011: aload 8
      // 013: astore 6
      // 015: aload 8
      // 017: astore 7
      // 019: aload 8
      // 01b: invokevirtual android/database/sqlite/SQLiteDatabase.beginTransaction ()V
      // 01e: iload 2
      // 01f: ifeq 039
      // 022: iload 1
      // 023: ifeq 0f6
      // 026: aload 8
      // 028: astore 6
      // 02a: aload 8
      // 02c: astore 7
      // 02e: aload 8
      // 030: ldc_w "delete from __is"
      // 033: invokevirtual android/database/sqlite/SQLiteDatabase.execSQL (Ljava/lang/String;)V
      // 036: goto 0f6
      // 039: aload 8
      // 03b: astore 6
      // 03d: aload 8
      // 03f: astore 7
      // 041: aload 0
      // 042: getfield com/umeng/analytics/pro/i.l Ljava/util/List;
      // 045: invokeinterface java/util/List.size ()I 1
      // 04a: istore 5
      // 04c: bipush 0
      // 04d: istore 3
      // 04e: bipush 0
      // 04f: istore 4
      // 051: iload 5
      // 053: ifle 0e2
      // 056: bipush 0
      // 057: istore 3
      // 058: iload 4
      // 05a: iload 5
      // 05c: if_icmpge 0e2
      // 05f: aload 8
      // 061: astore 6
      // 063: aload 8
      // 065: astore 7
      // 067: aload 0
      // 068: getfield com/umeng/analytics/pro/i.l Ljava/util/List;
      // 06b: iload 4
      // 06d: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 072: checkcast java/lang/String
      // 075: astore 9
      // 077: aload 9
      // 079: ifnonnull 07e
      // 07c: bipush 1
      // 07d: istore 3
      // 07e: aload 8
      // 080: astore 6
      // 082: aload 8
      // 084: astore 7
      // 086: new java/lang/StringBuilder
      // 089: astore 10
      // 08b: aload 8
      // 08d: astore 6
      // 08f: aload 8
      // 091: astore 7
      // 093: aload 10
      // 095: invokespecial java/lang/StringBuilder.<init> ()V
      // 098: aload 8
      // 09a: astore 6
      // 09c: aload 8
      // 09e: astore 7
      // 0a0: aload 10
      // 0a2: ldc_w "delete from __is where __ii=\""
      // 0a5: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0a8: pop
      // 0a9: aload 8
      // 0ab: astore 6
      // 0ad: aload 8
      // 0af: astore 7
      // 0b1: aload 10
      // 0b3: aload 9
      // 0b5: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0b8: pop
      // 0b9: aload 8
      // 0bb: astore 6
      // 0bd: aload 8
      // 0bf: astore 7
      // 0c1: aload 10
      // 0c3: ldc_w "\""
      // 0c6: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0c9: pop
      // 0ca: aload 8
      // 0cc: astore 6
      // 0ce: aload 8
      // 0d0: astore 7
      // 0d2: aload 8
      // 0d4: aload 10
      // 0d6: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 0d9: invokevirtual android/database/sqlite/SQLiteDatabase.execSQL (Ljava/lang/String;)V
      // 0dc: iinc 4 1
      // 0df: goto 058
      // 0e2: iload 3
      // 0e3: ifeq 0f6
      // 0e6: aload 8
      // 0e8: astore 6
      // 0ea: aload 8
      // 0ec: astore 7
      // 0ee: aload 8
      // 0f0: ldc_w "delete from __is where __ii is null"
      // 0f3: invokevirtual android/database/sqlite/SQLiteDatabase.execSQL (Ljava/lang/String;)V
      // 0f6: aload 8
      // 0f8: astore 6
      // 0fa: aload 8
      // 0fc: astore 7
      // 0fe: aload 8
      // 100: invokevirtual android/database/sqlite/SQLiteDatabase.setTransactionSuccessful ()V
      // 103: aload 8
      // 105: ifnull 13d
      // 108: aload 8
      // 10a: astore 6
      // 10c: goto 138
      // 10f: astore 7
      // 111: aload 6
      // 113: astore 8
      // 115: getstatic com/umeng/analytics/pro/i.d Landroid/content/Context;
      // 118: invokestatic com/umeng/analytics/pro/h.a (Landroid/content/Context;)V
      // 11b: aload 6
      // 11d: ifnull 13d
      // 120: goto 138
      // 123: astore 6
      // 125: aload 7
      // 127: astore 8
      // 129: getstatic com/umeng/analytics/pro/i.d Landroid/content/Context;
      // 12c: invokestatic com/umeng/analytics/pro/h.a (Landroid/content/Context;)V
      // 12f: aload 7
      // 131: ifnull 13d
      // 134: aload 7
      // 136: astore 6
      // 138: aload 6
      // 13a: invokevirtual android/database/sqlite/SQLiteDatabase.endTransaction ()V
      // 13d: getstatic com/umeng/analytics/pro/i.d Landroid/content/Context;
      // 140: invokestatic com/umeng/analytics/pro/g.a (Landroid/content/Context;)Lcom/umeng/analytics/pro/g;
      // 143: invokevirtual com/umeng/analytics/pro/g.b ()V
      // 146: return
      // 147: astore 6
      // 149: aload 8
      // 14b: ifnull 153
      // 14e: aload 8
      // 150: invokevirtual android/database/sqlite/SQLiteDatabase.endTransaction ()V
      // 153: getstatic com/umeng/analytics/pro/i.d Landroid/content/Context;
      // 156: invokestatic com/umeng/analytics/pro/g.a (Landroid/content/Context;)Lcom/umeng/analytics/pro/g;
      // 159: invokevirtual com/umeng/analytics/pro/g.b ()V
      // 15c: aload 6
      // 15e: athrow
      // 15f: astore 6
      // 161: goto 13d
      // 164: astore 7
      // 166: goto 153
   }

   public boolean a(String param1, String param2, int param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aconst_null
      // 01: astore 5
      // 03: aconst_null
      // 04: astore 6
      // 06: getstatic com/umeng/analytics/pro/i.d Landroid/content/Context;
      // 09: invokestatic com/umeng/analytics/pro/g.a (Landroid/content/Context;)Lcom/umeng/analytics/pro/g;
      // 0c: invokevirtual com/umeng/analytics/pro/g.a ()Landroid/database/sqlite/SQLiteDatabase;
      // 0f: astore 4
      // 11: aload 4
      // 13: invokevirtual android/database/sqlite/SQLiteDatabase.beginTransaction ()V
      // 16: new android/content/ContentValues
      // 19: astore 5
      // 1b: aload 5
      // 1d: invokespecial android/content/ContentValues.<init> ()V
      // 20: aload 5
      // 22: ldc_w "__i"
      // 25: aload 1
      // 26: invokevirtual android/content/ContentValues.put (Ljava/lang/String;Ljava/lang/String;)V
      // 29: aload 0
      // 2a: aload 2
      // 2b: invokevirtual com/umeng/analytics/pro/i.c (Ljava/lang/String;)Ljava/lang/String;
      // 2e: astore 1
      // 2f: aload 1
      // 30: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
      // 33: ifne 72
      // 36: aload 5
      // 38: ldc "__a"
      // 3a: aload 1
      // 3b: invokevirtual android/content/ContentValues.put (Ljava/lang/String;Ljava/lang/String;)V
      // 3e: aload 5
      // 40: ldc_w "__t"
      // 43: iload 3
      // 44: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 47: invokevirtual android/content/ContentValues.put (Ljava/lang/String;Ljava/lang/Integer;)V
      // 4a: aload 5
      // 4c: ldc_w "__av"
      // 4f: getstatic com/umeng/analytics/pro/i.d Landroid/content/Context;
      // 52: invokestatic com/umeng/commonsdk/utils/UMUtils.getAppVersionName (Landroid/content/Context;)Ljava/lang/String;
      // 55: invokevirtual android/content/ContentValues.put (Ljava/lang/String;Ljava/lang/String;)V
      // 58: aload 5
      // 5a: ldc_w "__vc"
      // 5d: getstatic com/umeng/analytics/pro/i.d Landroid/content/Context;
      // 60: invokestatic com/umeng/commonsdk/utils/UMUtils.getAppVersionCode (Landroid/content/Context;)Ljava/lang/String;
      // 63: invokevirtual android/content/ContentValues.put (Ljava/lang/String;Ljava/lang/String;)V
      // 66: aload 4
      // 68: ldc_w "__er"
      // 6b: aconst_null
      // 6c: aload 5
      // 6e: invokevirtual android/database/sqlite/SQLiteDatabase.insert (Ljava/lang/String;Ljava/lang/String;Landroid/content/ContentValues;)J
      // 71: pop2
      // 72: aload 4
      // 74: invokevirtual android/database/sqlite/SQLiteDatabase.setTransactionSuccessful ()V
      // 77: aload 4
      // 79: ifnull 9a
      // 7c: aload 4
      // 7e: invokevirtual android/database/sqlite/SQLiteDatabase.endTransaction ()V
      // 81: goto 9a
      // 84: astore 1
      // 85: aload 4
      // 87: astore 1
      // 88: goto 92
      // 8b: astore 1
      // 8c: aload 4
      // 8e: astore 1
      // 8f: goto a6
      // 92: aload 1
      // 93: ifnull 9a
      // 96: aload 1
      // 97: invokevirtual android/database/sqlite/SQLiteDatabase.endTransaction ()V
      // 9a: getstatic com/umeng/analytics/pro/i.d Landroid/content/Context;
      // 9d: invokestatic com/umeng/analytics/pro/g.a (Landroid/content/Context;)Lcom/umeng/analytics/pro/g;
      // a0: invokevirtual com/umeng/analytics/pro/g.b ()V
      // a3: goto b3
      // a6: getstatic com/umeng/analytics/pro/i.d Landroid/content/Context;
      // a9: invokestatic com/umeng/analytics/pro/h.a (Landroid/content/Context;)V
      // ac: aload 1
      // ad: ifnull 9a
      // b0: goto 96
      // b3: bipush 0
      // b4: ireturn
      // b5: astore 2
      // b6: aload 1
      // b7: ifnull be
      // ba: aload 1
      // bb: invokevirtual android/database/sqlite/SQLiteDatabase.endTransaction ()V
      // be: getstatic com/umeng/analytics/pro/i.d Landroid/content/Context;
      // c1: invokestatic com/umeng/analytics/pro/g.a (Landroid/content/Context;)Lcom/umeng/analytics/pro/g;
      // c4: invokevirtual com/umeng/analytics/pro/g.b ()V
      // c7: aload 2
      // c8: athrow
      // c9: astore 1
      // ca: aload 5
      // cc: astore 1
      // cd: goto a6
      // d0: astore 1
      // d1: aload 6
      // d3: astore 1
      // d4: goto 92
      // d7: astore 1
      // d8: goto 9a
      // db: astore 1
      // dc: goto be
   }

   public boolean a(String param1, JSONObject param2, i.a param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 2
      // 001: ifnonnull 006
      // 004: bipush 0
      // 005: ireturn
      // 006: aconst_null
      // 007: astore 7
      // 009: aconst_null
      // 00a: astore 8
      // 00c: getstatic com/umeng/analytics/pro/i.d Landroid/content/Context;
      // 00f: invokestatic com/umeng/analytics/pro/g.a (Landroid/content/Context;)Lcom/umeng/analytics/pro/g;
      // 012: invokevirtual com/umeng/analytics/pro/g.a ()Landroid/database/sqlite/SQLiteDatabase;
      // 015: astore 6
      // 017: aload 6
      // 019: invokevirtual android/database/sqlite/SQLiteDatabase.beginTransaction ()V
      // 01c: aload 3
      // 01d: getstatic com/umeng/analytics/pro/i$a.c Lcom/umeng/analytics/pro/i$a;
      // 020: if_acmpne 072
      // 023: aload 2
      // 024: ldc "__e"
      // 026: invokevirtual org/json/JSONObject.opt (Ljava/lang/String;)Ljava/lang/Object;
      // 029: checkcast java/lang/Long
      // 02c: invokevirtual java/lang/Long.longValue ()J
      // 02f: lstore 4
      // 031: new android/content/ContentValues
      // 034: astore 2
      // 035: aload 2
      // 036: invokespecial android/content/ContentValues.<init> ()V
      // 039: aload 2
      // 03a: ldc "__ii"
      // 03c: aload 1
      // 03d: invokevirtual android/content/ContentValues.put (Ljava/lang/String;Ljava/lang/String;)V
      // 040: aload 2
      // 041: ldc "__e"
      // 043: lload 4
      // 045: invokestatic java/lang/String.valueOf (J)Ljava/lang/String;
      // 048: invokevirtual android/content/ContentValues.put (Ljava/lang/String;Ljava/lang/String;)V
      // 04b: aload 2
      // 04c: ldc_w "__av"
      // 04f: getstatic com/umeng/analytics/pro/i.d Landroid/content/Context;
      // 052: invokestatic com/umeng/commonsdk/utils/UMUtils.getAppVersionName (Landroid/content/Context;)Ljava/lang/String;
      // 055: invokevirtual android/content/ContentValues.put (Ljava/lang/String;Ljava/lang/String;)V
      // 058: aload 2
      // 059: ldc_w "__vc"
      // 05c: getstatic com/umeng/analytics/pro/i.d Landroid/content/Context;
      // 05f: invokestatic com/umeng/commonsdk/utils/UMUtils.getAppVersionCode (Landroid/content/Context;)Ljava/lang/String;
      // 062: invokevirtual android/content/ContentValues.put (Ljava/lang/String;Ljava/lang/String;)V
      // 065: aload 6
      // 067: ldc "__sd"
      // 069: aconst_null
      // 06a: aload 2
      // 06b: invokevirtual android/database/sqlite/SQLiteDatabase.insert (Ljava/lang/String;Ljava/lang/String;Landroid/content/ContentValues;)J
      // 06e: pop2
      // 06f: goto 0cd
      // 072: aload 3
      // 073: getstatic com/umeng/analytics/pro/i$a.f Lcom/umeng/analytics/pro/i$a;
      // 076: if_acmpne 084
      // 079: aload 0
      // 07a: aload 1
      // 07b: aload 2
      // 07c: aload 6
      // 07e: invokespecial com/umeng/analytics/pro/i.b (Ljava/lang/String;Lorg/json/JSONObject;Landroid/database/sqlite/SQLiteDatabase;)V
      // 081: goto 0cd
      // 084: aload 3
      // 085: getstatic com/umeng/analytics/pro/i$a.d Lcom/umeng/analytics/pro/i$a;
      // 088: if_acmpne 096
      // 08b: aload 0
      // 08c: aload 1
      // 08d: aload 2
      // 08e: aload 6
      // 090: invokespecial com/umeng/analytics/pro/i.a (Ljava/lang/String;Lorg/json/JSONObject;Landroid/database/sqlite/SQLiteDatabase;)V
      // 093: goto 0cd
      // 096: aload 3
      // 097: getstatic com/umeng/analytics/pro/i$a.b Lcom/umeng/analytics/pro/i$a;
      // 09a: if_acmpne 0aa
      // 09d: aload 0
      // 09e: aload 1
      // 09f: aload 2
      // 0a0: aload 6
      // 0a2: ldc "__a"
      // 0a4: invokespecial com/umeng/analytics/pro/i.a (Ljava/lang/String;Lorg/json/JSONObject;Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;)V
      // 0a7: goto 0cd
      // 0aa: aload 3
      // 0ab: getstatic com/umeng/analytics/pro/i$a.a Lcom/umeng/analytics/pro/i$a;
      // 0ae: if_acmpne 0be
      // 0b1: aload 0
      // 0b2: aload 1
      // 0b3: aload 2
      // 0b4: aload 6
      // 0b6: ldc "__b"
      // 0b8: invokespecial com/umeng/analytics/pro/i.a (Ljava/lang/String;Lorg/json/JSONObject;Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;)V
      // 0bb: goto 0cd
      // 0be: aload 3
      // 0bf: getstatic com/umeng/analytics/pro/i$a.e Lcom/umeng/analytics/pro/i$a;
      // 0c2: if_acmpne 0cd
      // 0c5: aload 0
      // 0c6: aload 1
      // 0c7: aload 2
      // 0c8: aload 6
      // 0ca: invokespecial com/umeng/analytics/pro/i.c (Ljava/lang/String;Lorg/json/JSONObject;Landroid/database/sqlite/SQLiteDatabase;)V
      // 0cd: aload 6
      // 0cf: invokevirtual android/database/sqlite/SQLiteDatabase.setTransactionSuccessful ()V
      // 0d2: aload 6
      // 0d4: ifnull 0f5
      // 0d7: aload 6
      // 0d9: invokevirtual android/database/sqlite/SQLiteDatabase.endTransaction ()V
      // 0dc: goto 0f5
      // 0df: astore 1
      // 0e0: aload 6
      // 0e2: astore 1
      // 0e3: goto 0ed
      // 0e6: astore 1
      // 0e7: aload 6
      // 0e9: astore 1
      // 0ea: goto 101
      // 0ed: aload 1
      // 0ee: ifnull 0f5
      // 0f1: aload 1
      // 0f2: invokevirtual android/database/sqlite/SQLiteDatabase.endTransaction ()V
      // 0f5: getstatic com/umeng/analytics/pro/i.d Landroid/content/Context;
      // 0f8: invokestatic com/umeng/analytics/pro/g.a (Landroid/content/Context;)Lcom/umeng/analytics/pro/g;
      // 0fb: invokevirtual com/umeng/analytics/pro/g.b ()V
      // 0fe: goto 10e
      // 101: getstatic com/umeng/analytics/pro/i.d Landroid/content/Context;
      // 104: invokestatic com/umeng/analytics/pro/h.a (Landroid/content/Context;)V
      // 107: aload 1
      // 108: ifnull 0f5
      // 10b: goto 0f1
      // 10e: bipush 0
      // 10f: ireturn
      // 110: astore 2
      // 111: aload 1
      // 112: ifnull 119
      // 115: aload 1
      // 116: invokevirtual android/database/sqlite/SQLiteDatabase.endTransaction ()V
      // 119: getstatic com/umeng/analytics/pro/i.d Landroid/content/Context;
      // 11c: invokestatic com/umeng/analytics/pro/g.a (Landroid/content/Context;)Lcom/umeng/analytics/pro/g;
      // 11f: invokevirtual com/umeng/analytics/pro/g.b ()V
      // 122: aload 2
      // 123: athrow
      // 124: astore 1
      // 125: aload 7
      // 127: astore 1
      // 128: goto 101
      // 12b: astore 1
      // 12c: aload 8
      // 12e: astore 1
      // 12f: goto 0ed
      // 132: astore 1
      // 133: goto 0f5
      // 136: astore 1
      // 137: goto 119
   }

   public JSONObject b(boolean var1) {
      JSONObject var2 = new JSONObject();
      this.b(var2, var1);
      return var2;
   }

   public void b() {
      this.l.clear();
   }

   public void b(String param1) {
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
      // 03: astore 3
      // 04: getstatic com/umeng/analytics/pro/i.d Landroid/content/Context;
      // 07: invokestatic com/umeng/analytics/pro/g.a (Landroid/content/Context;)Lcom/umeng/analytics/pro/g;
      // 0a: invokevirtual com/umeng/analytics/pro/g.a ()Landroid/database/sqlite/SQLiteDatabase;
      // 0d: astore 4
      // 0f: aload 4
      // 11: astore 3
      // 12: aload 4
      // 14: astore 2
      // 15: aload 4
      // 17: invokevirtual android/database/sqlite/SQLiteDatabase.beginTransaction ()V
      // 1a: aload 4
      // 1c: astore 3
      // 1d: aload 4
      // 1f: astore 2
      // 20: aload 1
      // 21: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
      // 24: ifne 78
      // 27: aload 4
      // 29: astore 3
      // 2a: aload 4
      // 2c: astore 2
      // 2d: new java/lang/StringBuilder
      // 30: astore 5
      // 32: aload 4
      // 34: astore 3
      // 35: aload 4
      // 37: astore 2
      // 38: aload 5
      // 3a: invokespecial java/lang/StringBuilder.<init> ()V
      // 3d: aload 4
      // 3f: astore 3
      // 40: aload 4
      // 42: astore 2
      // 43: aload 5
      // 45: ldc_w "delete from __is where __ii=\""
      // 48: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 4b: pop
      // 4c: aload 4
      // 4e: astore 3
      // 4f: aload 4
      // 51: astore 2
      // 52: aload 5
      // 54: aload 1
      // 55: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 58: pop
      // 59: aload 4
      // 5b: astore 3
      // 5c: aload 4
      // 5e: astore 2
      // 5f: aload 5
      // 61: ldc_w "\""
      // 64: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 67: pop
      // 68: aload 4
      // 6a: astore 3
      // 6b: aload 4
      // 6d: astore 2
      // 6e: aload 4
      // 70: aload 5
      // 72: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 75: invokevirtual android/database/sqlite/SQLiteDatabase.execSQL (Ljava/lang/String;)V
      // 78: aload 4
      // 7a: astore 3
      // 7b: aload 4
      // 7d: astore 2
      // 7e: aload 4
      // 80: invokevirtual android/database/sqlite/SQLiteDatabase.setTransactionSuccessful ()V
      // 83: aload 4
      // 85: ifnull 99
      // 88: aload 4
      // 8a: astore 2
      // 8b: goto 95
      // 8e: astore 1
      // 8f: aload 3
      // 90: ifnull 99
      // 93: aload 3
      // 94: astore 2
      // 95: aload 2
      // 96: invokevirtual android/database/sqlite/SQLiteDatabase.endTransaction ()V
      // 99: getstatic com/umeng/analytics/pro/i.d Landroid/content/Context;
      // 9c: invokestatic com/umeng/analytics/pro/g.a (Landroid/content/Context;)Lcom/umeng/analytics/pro/g;
      // 9f: invokevirtual com/umeng/analytics/pro/g.b ()V
      // a2: goto b3
      // a5: astore 1
      // a6: getstatic com/umeng/analytics/pro/i.d Landroid/content/Context;
      // a9: invokestatic com/umeng/analytics/pro/h.a (Landroid/content/Context;)V
      // ac: aload 2
      // ad: ifnull 99
      // b0: goto 95
      // b3: return
      // b4: astore 1
      // b5: aload 2
      // b6: ifnull bd
      // b9: aload 2
      // ba: invokevirtual android/database/sqlite/SQLiteDatabase.endTransaction ()V
      // bd: getstatic com/umeng/analytics/pro/i.d Landroid/content/Context;
      // c0: invokestatic com/umeng/analytics/pro/g.a (Landroid/content/Context;)Lcom/umeng/analytics/pro/g;
      // c3: invokevirtual com/umeng/analytics/pro/g.b ()V
      // c6: aload 1
      // c7: athrow
      // c8: astore 1
      // c9: goto 99
      // cc: astore 2
      // cd: goto bd
   }

   public void b(boolean param1, boolean param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aconst_null
      // 001: astore 5
      // 003: aconst_null
      // 004: astore 4
      // 006: getstatic com/umeng/analytics/pro/i.d Landroid/content/Context;
      // 009: invokestatic com/umeng/analytics/pro/g.a (Landroid/content/Context;)Lcom/umeng/analytics/pro/g;
      // 00c: invokevirtual com/umeng/analytics/pro/g.a ()Landroid/database/sqlite/SQLiteDatabase;
      // 00f: astore 6
      // 011: aload 6
      // 013: astore 4
      // 015: aload 6
      // 017: astore 5
      // 019: aload 6
      // 01b: invokevirtual android/database/sqlite/SQLiteDatabase.beginTransaction ()V
      // 01e: iload 2
      // 01f: ifeq 039
      // 022: iload 1
      // 023: ifeq 0d3
      // 026: aload 6
      // 028: astore 4
      // 02a: aload 6
      // 02c: astore 5
      // 02e: aload 6
      // 030: ldc_w "delete from __sd"
      // 033: invokevirtual android/database/sqlite/SQLiteDatabase.execSQL (Ljava/lang/String;)V
      // 036: goto 0d3
      // 039: aload 6
      // 03b: astore 4
      // 03d: aload 6
      // 03f: astore 5
      // 041: aload 0
      // 042: getfield com/umeng/analytics/pro/i.i Ljava/util/List;
      // 045: invokeinterface java/util/List.size ()I 1
      // 04a: ifle 0d3
      // 04d: bipush 0
      // 04e: istore 3
      // 04f: aload 6
      // 051: astore 4
      // 053: aload 6
      // 055: astore 5
      // 057: iload 3
      // 058: aload 0
      // 059: getfield com/umeng/analytics/pro/i.i Ljava/util/List;
      // 05c: invokeinterface java/util/List.size ()I 1
      // 061: if_icmpge 0d3
      // 064: aload 6
      // 066: astore 4
      // 068: aload 6
      // 06a: astore 5
      // 06c: new java/lang/StringBuilder
      // 06f: astore 7
      // 071: aload 6
      // 073: astore 4
      // 075: aload 6
      // 077: astore 5
      // 079: aload 7
      // 07b: invokespecial java/lang/StringBuilder.<init> ()V
      // 07e: aload 6
      // 080: astore 4
      // 082: aload 6
      // 084: astore 5
      // 086: aload 7
      // 088: ldc_w "delete from __sd where __ii=\""
      // 08b: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 08e: pop
      // 08f: aload 6
      // 091: astore 4
      // 093: aload 6
      // 095: astore 5
      // 097: aload 7
      // 099: aload 0
      // 09a: getfield com/umeng/analytics/pro/i.i Ljava/util/List;
      // 09d: iload 3
      // 09e: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 0a3: checkcast java/lang/String
      // 0a6: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0a9: pop
      // 0aa: aload 6
      // 0ac: astore 4
      // 0ae: aload 6
      // 0b0: astore 5
      // 0b2: aload 7
      // 0b4: ldc_w "\""
      // 0b7: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0ba: pop
      // 0bb: aload 6
      // 0bd: astore 4
      // 0bf: aload 6
      // 0c1: astore 5
      // 0c3: aload 6
      // 0c5: aload 7
      // 0c7: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 0ca: invokevirtual android/database/sqlite/SQLiteDatabase.execSQL (Ljava/lang/String;)V
      // 0cd: iinc 3 1
      // 0d0: goto 04f
      // 0d3: aload 6
      // 0d5: astore 4
      // 0d7: aload 6
      // 0d9: astore 5
      // 0db: aload 6
      // 0dd: invokevirtual android/database/sqlite/SQLiteDatabase.setTransactionSuccessful ()V
      // 0e0: aload 6
      // 0e2: ifnull 0f8
      // 0e5: aload 6
      // 0e7: astore 4
      // 0e9: goto 0f3
      // 0ec: astore 5
      // 0ee: aload 4
      // 0f0: ifnull 0f8
      // 0f3: aload 4
      // 0f5: invokevirtual android/database/sqlite/SQLiteDatabase.endTransaction ()V
      // 0f8: getstatic com/umeng/analytics/pro/i.d Landroid/content/Context;
      // 0fb: invokestatic com/umeng/analytics/pro/g.a (Landroid/content/Context;)Lcom/umeng/analytics/pro/g;
      // 0fe: invokevirtual com/umeng/analytics/pro/g.b ()V
      // 101: goto 118
      // 104: astore 4
      // 106: getstatic com/umeng/analytics/pro/i.d Landroid/content/Context;
      // 109: invokestatic com/umeng/analytics/pro/h.a (Landroid/content/Context;)V
      // 10c: aload 5
      // 10e: ifnull 0f8
      // 111: aload 5
      // 113: astore 4
      // 115: goto 0f3
      // 118: return
      // 119: astore 4
      // 11b: aload 5
      // 11d: ifnull 125
      // 120: aload 5
      // 122: invokevirtual android/database/sqlite/SQLiteDatabase.endTransaction ()V
      // 125: getstatic com/umeng/analytics/pro/i.d Landroid/content/Context;
      // 128: invokestatic com/umeng/analytics/pro/g.a (Landroid/content/Context;)Lcom/umeng/analytics/pro/g;
      // 12b: invokevirtual com/umeng/analytics/pro/g.b ()V
      // 12e: aload 4
      // 130: athrow
      // 131: astore 4
      // 133: goto 0f8
      // 136: astore 5
      // 138: goto 125
   }

   public String c(String var1) {
      try {
         if (!TextUtils.isEmpty(e)) {
            var1 = Base64.encodeToString(DataHelper.encrypt(var1.getBytes(), e.getBytes()), 0);
         }
      } catch (Exception var2) {
         var1 = null;
      }

      return var1;
   }

   public boolean c() {
      return this.l.isEmpty();
   }

   public String d(String var1) {
      String var2;
      try {
         if (TextUtils.isEmpty(e)) {
            return var1;
         }

         byte[] var3 = Base64.decode(var1.getBytes(), 0);
         var2 = new String(DataHelper.decrypt(var3, e.getBytes()));
      } catch (Exception var7) {
         if (VERSION.SDK_INT >= 29 && !TextUtils.isEmpty(var1)) {
            label36:
            try {
               new JSONObject(var1);
               UMRTLog.e("MobclickRT", "--->>> UMStoreManager decrypt failed, return origin data.");
               return var1;
            } finally {
               break label36;
            }
         }

         var1 = null;
         return var1;
      }

      return var2;
   }

   public void d() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aconst_null
      // 001: astore 3
      // 002: aconst_null
      // 003: astore 4
      // 005: getstatic com/umeng/analytics/pro/i.d Landroid/content/Context;
      // 008: invokestatic com/umeng/analytics/pro/g.a (Landroid/content/Context;)Lcom/umeng/analytics/pro/g;
      // 00b: invokevirtual com/umeng/analytics/pro/g.a ()Landroid/database/sqlite/SQLiteDatabase;
      // 00e: astore 5
      // 010: aload 5
      // 012: astore 4
      // 014: aload 5
      // 016: astore 3
      // 017: aload 5
      // 019: invokevirtual android/database/sqlite/SQLiteDatabase.beginTransaction ()V
      // 01c: aload 5
      // 01e: astore 4
      // 020: aload 5
      // 022: astore 3
      // 023: invokestatic com/umeng/analytics/pro/u.a ()Lcom/umeng/analytics/pro/u;
      // 026: invokevirtual com/umeng/analytics/pro/u.c ()Ljava/lang/String;
      // 029: astore 7
      // 02b: aload 5
      // 02d: astore 4
      // 02f: aload 5
      // 031: astore 3
      // 032: aload 7
      // 034: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
      // 037: istore 2
      // 038: iload 2
      // 039: ifeq 050
      // 03c: aload 5
      // 03e: ifnull 046
      // 041: aload 5
      // 043: invokevirtual android/database/sqlite/SQLiteDatabase.endTransaction ()V
      // 046: getstatic com/umeng/analytics/pro/i.d Landroid/content/Context;
      // 049: invokestatic com/umeng/analytics/pro/g.a (Landroid/content/Context;)Lcom/umeng/analytics/pro/g;
      // 04c: invokevirtual com/umeng/analytics/pro/g.b ()V
      // 04f: return
      // 050: bipush 0
      // 051: istore 1
      // 052: iload 1
      // 053: bipush 2
      // 054: if_icmpge 104
      // 057: aload 5
      // 059: astore 4
      // 05b: aload 5
      // 05d: astore 3
      // 05e: new java/lang/StringBuilder
      // 061: astore 6
      // 063: aload 5
      // 065: astore 4
      // 067: aload 5
      // 069: astore 3
      // 06a: aload 6
      // 06c: invokespecial java/lang/StringBuilder.<init> ()V
      // 06f: aload 5
      // 071: astore 4
      // 073: aload 5
      // 075: astore 3
      // 076: aload 6
      // 078: ldc_w "update __et set __i=\""
      // 07b: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 07e: pop
      // 07f: aload 5
      // 081: astore 4
      // 083: aload 5
      // 085: astore 3
      // 086: aload 6
      // 088: aload 7
      // 08a: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 08d: pop
      // 08e: aload 5
      // 090: astore 4
      // 092: aload 5
      // 094: astore 3
      // 095: aload 6
      // 097: ldc_w "\" where "
      // 09a: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 09d: pop
      // 09e: aload 5
      // 0a0: astore 4
      // 0a2: aload 5
      // 0a4: astore 3
      // 0a5: aload 6
      // 0a7: ldc_w "__i"
      // 0aa: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0ad: pop
      // 0ae: aload 5
      // 0b0: astore 4
      // 0b2: aload 5
      // 0b4: astore 3
      // 0b5: aload 6
      // 0b7: ldc_w "=\""
      // 0ba: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0bd: pop
      // 0be: aload 5
      // 0c0: astore 4
      // 0c2: aload 5
      // 0c4: astore 3
      // 0c5: aload 6
      // 0c7: bipush 2
      // 0c8: anewarray 293
      // 0cb: dup
      // 0cc: bipush 0
      // 0cd: ldc_w ""
      // 0d0: aastore
      // 0d1: dup
      // 0d2: bipush 1
      // 0d3: ldc_w "-1"
      // 0d6: aastore
      // 0d7: iload 1
      // 0d8: aaload
      // 0d9: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0dc: pop
      // 0dd: aload 5
      // 0df: astore 4
      // 0e1: aload 5
      // 0e3: astore 3
      // 0e4: aload 6
      // 0e6: ldc_w "\""
      // 0e9: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0ec: pop
      // 0ed: aload 5
      // 0ef: astore 4
      // 0f1: aload 5
      // 0f3: astore 3
      // 0f4: aload 5
      // 0f6: aload 6
      // 0f8: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 0fb: invokevirtual android/database/sqlite/SQLiteDatabase.execSQL (Ljava/lang/String;)V
      // 0fe: iinc 1 1
      // 101: goto 052
      // 104: aload 5
      // 106: astore 4
      // 108: aload 5
      // 10a: astore 3
      // 10b: aload 5
      // 10d: invokevirtual android/database/sqlite/SQLiteDatabase.setTransactionSuccessful ()V
      // 110: aload 5
      // 112: ifnull 128
      // 115: aload 5
      // 117: astore 3
      // 118: goto 124
      // 11b: astore 3
      // 11c: aload 4
      // 11e: ifnull 128
      // 121: aload 4
      // 123: astore 3
      // 124: aload 3
      // 125: invokevirtual android/database/sqlite/SQLiteDatabase.endTransaction ()V
      // 128: getstatic com/umeng/analytics/pro/i.d Landroid/content/Context;
      // 12b: invokestatic com/umeng/analytics/pro/g.a (Landroid/content/Context;)Lcom/umeng/analytics/pro/g;
      // 12e: invokevirtual com/umeng/analytics/pro/g.b ()V
      // 131: goto 143
      // 134: astore 4
      // 136: getstatic com/umeng/analytics/pro/i.d Landroid/content/Context;
      // 139: invokestatic com/umeng/analytics/pro/h.a (Landroid/content/Context;)V
      // 13c: aload 3
      // 13d: ifnull 128
      // 140: goto 124
      // 143: return
      // 144: astore 4
      // 146: aload 3
      // 147: ifnull 14e
      // 14a: aload 3
      // 14b: invokevirtual android/database/sqlite/SQLiteDatabase.endTransaction ()V
      // 14e: getstatic com/umeng/analytics/pro/i.d Landroid/content/Context;
      // 151: invokestatic com/umeng/analytics/pro/g.a (Landroid/content/Context;)Lcom/umeng/analytics/pro/g;
      // 154: invokevirtual com/umeng/analytics/pro/g.b ()V
      // 157: aload 4
      // 159: athrow
      // 15a: astore 3
      // 15b: goto 046
      // 15e: astore 3
      // 15f: goto 128
      // 162: astore 3
      // 163: goto 14e
   }

   public boolean e() {
      return this.i.isEmpty();
   }

   public JSONObject f() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 0
      // 001: getfield com/umeng/analytics/pro/i.l Ljava/util/List;
      // 004: invokeinterface java/util/List.isEmpty ()Z 1
      // 009: istore 1
      // 00a: aconst_null
      // 00b: astore 9
      // 00d: aconst_null
      // 00e: astore 8
      // 010: aconst_null
      // 011: astore 3
      // 012: aconst_null
      // 013: astore 7
      // 015: aconst_null
      // 016: astore 4
      // 018: iload 1
      // 019: ifeq 01e
      // 01c: aconst_null
      // 01d: areturn
      // 01e: getstatic com/umeng/analytics/pro/i.d Landroid/content/Context;
      // 021: invokestatic com/umeng/analytics/pro/g.a (Landroid/content/Context;)Lcom/umeng/analytics/pro/g;
      // 024: invokevirtual com/umeng/analytics/pro/g.a ()Landroid/database/sqlite/SQLiteDatabase;
      // 027: astore 5
      // 029: aload 5
      // 02b: invokevirtual android/database/sqlite/SQLiteDatabase.beginTransaction ()V
      // 02e: aload 0
      // 02f: ldc_w "__is"
      // 032: aload 5
      // 034: aconst_null
      // 035: ldc_w "__ii=? "
      // 038: bipush 1
      // 039: anewarray 293
      // 03c: dup
      // 03d: bipush 0
      // 03e: aload 0
      // 03f: getfield com/umeng/analytics/pro/i.l Ljava/util/List;
      // 042: bipush 0
      // 043: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 048: checkcast java/lang/String
      // 04b: aastore
      // 04c: aconst_null
      // 04d: aconst_null
      // 04e: aconst_null
      // 04f: aconst_null
      // 050: invokespecial com/umeng/analytics/pro/i.a (Ljava/lang/String;Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;
      // 053: astore 6
      // 055: aload 4
      // 057: astore 2
      // 058: aload 6
      // 05a: ifnull 0bf
      // 05d: aload 4
      // 05f: astore 2
      // 060: aload 9
      // 062: astore 3
      // 063: aload 8
      // 065: astore 4
      // 067: aload 6
      // 069: invokeinterface android/database/Cursor.moveToNext ()Z 1
      // 06e: ifeq 0bf
      // 071: aload 9
      // 073: astore 3
      // 074: aload 8
      // 076: astore 4
      // 078: new org/json/JSONObject
      // 07b: astore 2
      // 07c: aload 9
      // 07e: astore 3
      // 07f: aload 8
      // 081: astore 4
      // 083: aload 2
      // 084: invokespecial org/json/JSONObject.<init> ()V
      // 087: aload 6
      // 089: aload 6
      // 08b: ldc_w "__av"
      // 08e: invokeinterface android/database/Cursor.getColumnIndex (Ljava/lang/String;)I 2
      // 093: invokeinterface android/database/Cursor.getString (I)Ljava/lang/String; 2
      // 098: astore 4
      // 09a: aload 6
      // 09c: aload 6
      // 09e: ldc_w "__vc"
      // 0a1: invokeinterface android/database/Cursor.getColumnIndex (Ljava/lang/String;)I 2
      // 0a6: invokeinterface android/database/Cursor.getString (I)Ljava/lang/String; 2
      // 0ab: astore 3
      // 0ac: aload 2
      // 0ad: ldc_w "__av"
      // 0b0: aload 4
      // 0b2: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 0b5: pop
      // 0b6: aload 2
      // 0b7: ldc_w "__vc"
      // 0ba: aload 3
      // 0bb: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 0be: pop
      // 0bf: aload 2
      // 0c0: astore 3
      // 0c1: aload 2
      // 0c2: astore 4
      // 0c4: aload 5
      // 0c6: invokevirtual android/database/sqlite/SQLiteDatabase.setTransactionSuccessful ()V
      // 0c9: aload 6
      // 0cb: ifnull 0d5
      // 0ce: aload 6
      // 0d0: invokeinterface android/database/Cursor.close ()V 1
      // 0d5: aload 5
      // 0d7: ifnull 0df
      // 0da: aload 5
      // 0dc: invokevirtual android/database/sqlite/SQLiteDatabase.endTransaction ()V
      // 0df: getstatic com/umeng/analytics/pro/i.d Landroid/content/Context;
      // 0e2: invokestatic com/umeng/analytics/pro/g.a (Landroid/content/Context;)Lcom/umeng/analytics/pro/g;
      // 0e5: invokevirtual com/umeng/analytics/pro/g.b ()V
      // 0e8: goto 16c
      // 0eb: astore 2
      // 0ec: aload 3
      // 0ed: astore 2
      // 0ee: aload 6
      // 0f0: astore 3
      // 0f1: aload 5
      // 0f3: astore 4
      // 0f5: goto 123
      // 0f8: astore 2
      // 0f9: aload 4
      // 0fb: astore 2
      // 0fc: aload 6
      // 0fe: astore 3
      // 0ff: aload 5
      // 101: astore 4
      // 103: goto 152
      // 106: astore 2
      // 107: aconst_null
      // 108: astore 2
      // 109: aload 5
      // 10b: astore 4
      // 10d: goto 123
      // 110: astore 2
      // 111: aconst_null
      // 112: astore 2
      // 113: aload 5
      // 115: astore 4
      // 117: aload 7
      // 119: astore 3
      // 11a: goto 152
      // 11d: astore 2
      // 11e: aconst_null
      // 11f: astore 4
      // 121: aconst_null
      // 122: astore 2
      // 123: aload 3
      // 124: ifnull 12d
      // 127: aload 3
      // 128: invokeinterface android/database/Cursor.close ()V 1
      // 12d: aload 2
      // 12e: astore 3
      // 12f: aload 4
      // 131: ifnull 13b
      // 134: aload 4
      // 136: invokevirtual android/database/sqlite/SQLiteDatabase.endTransaction ()V
      // 139: aload 2
      // 13a: astore 3
      // 13b: getstatic com/umeng/analytics/pro/i.d Landroid/content/Context;
      // 13e: invokestatic com/umeng/analytics/pro/g.a (Landroid/content/Context;)Lcom/umeng/analytics/pro/g;
      // 141: invokevirtual com/umeng/analytics/pro/g.b ()V
      // 144: aload 3
      // 145: astore 2
      // 146: goto 16c
      // 149: astore 2
      // 14a: aconst_null
      // 14b: astore 4
      // 14d: aconst_null
      // 14e: astore 2
      // 14f: aload 7
      // 151: astore 3
      // 152: getstatic com/umeng/analytics/pro/i.d Landroid/content/Context;
      // 155: invokestatic com/umeng/analytics/pro/h.a (Landroid/content/Context;)V
      // 158: aload 3
      // 159: ifnull 162
      // 15c: aload 3
      // 15d: invokeinterface android/database/Cursor.close ()V 1
      // 162: aload 2
      // 163: astore 3
      // 164: aload 4
      // 166: ifnull 13b
      // 169: goto 134
      // 16c: aload 2
      // 16d: areturn
      // 16e: astore 2
      // 16f: aload 3
      // 170: ifnull 179
      // 173: aload 3
      // 174: invokeinterface android/database/Cursor.close ()V 1
      // 179: aload 4
      // 17b: ifnull 183
      // 17e: aload 4
      // 180: invokevirtual android/database/sqlite/SQLiteDatabase.endTransaction ()V
      // 183: getstatic com/umeng/analytics/pro/i.d Landroid/content/Context;
      // 186: invokestatic com/umeng/analytics/pro/g.a (Landroid/content/Context;)Lcom/umeng/analytics/pro/g;
      // 189: invokevirtual com/umeng/analytics/pro/g.b ()V
      // 18c: aload 2
      // 18d: athrow
      // 18e: astore 3
      // 18f: goto 0fc
      // 192: astore 3
      // 193: goto 0ee
      // 196: astore 3
      // 197: goto 0df
      // 19a: astore 3
      // 19b: aload 2
      // 19c: astore 3
      // 19d: goto 13b
      // 1a0: astore 3
      // 1a1: goto 183
   }

   public JSONObject g() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 0
      // 001: getfield com/umeng/analytics/pro/i.i Ljava/util/List;
      // 004: invokeinterface java/util/List.isEmpty ()Z 1
      // 009: istore 1
      // 00a: aconst_null
      // 00b: astore 9
      // 00d: aconst_null
      // 00e: astore 8
      // 010: aconst_null
      // 011: astore 3
      // 012: aconst_null
      // 013: astore 7
      // 015: aconst_null
      // 016: astore 4
      // 018: iload 1
      // 019: ifeq 01e
      // 01c: aconst_null
      // 01d: areturn
      // 01e: getstatic com/umeng/analytics/pro/i.d Landroid/content/Context;
      // 021: invokestatic com/umeng/analytics/pro/g.a (Landroid/content/Context;)Lcom/umeng/analytics/pro/g;
      // 024: invokevirtual com/umeng/analytics/pro/g.a ()Landroid/database/sqlite/SQLiteDatabase;
      // 027: astore 5
      // 029: aload 5
      // 02b: invokevirtual android/database/sqlite/SQLiteDatabase.beginTransaction ()V
      // 02e: aload 0
      // 02f: ldc "__sd"
      // 031: aload 5
      // 033: aconst_null
      // 034: ldc_w "__ii=? "
      // 037: bipush 1
      // 038: anewarray 293
      // 03b: dup
      // 03c: bipush 0
      // 03d: aload 0
      // 03e: getfield com/umeng/analytics/pro/i.i Ljava/util/List;
      // 041: bipush 0
      // 042: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 047: checkcast java/lang/String
      // 04a: aastore
      // 04b: aconst_null
      // 04c: aconst_null
      // 04d: aconst_null
      // 04e: aconst_null
      // 04f: invokespecial com/umeng/analytics/pro/i.a (Ljava/lang/String;Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;
      // 052: astore 6
      // 054: aload 4
      // 056: astore 2
      // 057: aload 6
      // 059: ifnull 0be
      // 05c: aload 4
      // 05e: astore 2
      // 05f: aload 9
      // 061: astore 4
      // 063: aload 8
      // 065: astore 3
      // 066: aload 6
      // 068: invokeinterface android/database/Cursor.moveToNext ()Z 1
      // 06d: ifeq 0be
      // 070: aload 9
      // 072: astore 4
      // 074: aload 8
      // 076: astore 3
      // 077: new org/json/JSONObject
      // 07a: astore 2
      // 07b: aload 9
      // 07d: astore 4
      // 07f: aload 8
      // 081: astore 3
      // 082: aload 2
      // 083: invokespecial org/json/JSONObject.<init> ()V
      // 086: aload 6
      // 088: aload 6
      // 08a: ldc_w "__av"
      // 08d: invokeinterface android/database/Cursor.getColumnIndex (Ljava/lang/String;)I 2
      // 092: invokeinterface android/database/Cursor.getString (I)Ljava/lang/String; 2
      // 097: astore 4
      // 099: aload 6
      // 09b: aload 6
      // 09d: ldc_w "__vc"
      // 0a0: invokeinterface android/database/Cursor.getColumnIndex (Ljava/lang/String;)I 2
      // 0a5: invokeinterface android/database/Cursor.getString (I)Ljava/lang/String; 2
      // 0aa: astore 3
      // 0ab: aload 2
      // 0ac: ldc_w "__av"
      // 0af: aload 4
      // 0b1: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 0b4: pop
      // 0b5: aload 2
      // 0b6: ldc_w "__vc"
      // 0b9: aload 3
      // 0ba: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 0bd: pop
      // 0be: aload 2
      // 0bf: astore 4
      // 0c1: aload 2
      // 0c2: astore 3
      // 0c3: aload 5
      // 0c5: invokevirtual android/database/sqlite/SQLiteDatabase.setTransactionSuccessful ()V
      // 0c8: aload 6
      // 0ca: ifnull 0d4
      // 0cd: aload 6
      // 0cf: invokeinterface android/database/Cursor.close ()V 1
      // 0d4: aload 5
      // 0d6: ifnull 0de
      // 0d9: aload 5
      // 0db: invokevirtual android/database/sqlite/SQLiteDatabase.endTransaction ()V
      // 0de: getstatic com/umeng/analytics/pro/i.d Landroid/content/Context;
      // 0e1: invokestatic com/umeng/analytics/pro/g.a (Landroid/content/Context;)Lcom/umeng/analytics/pro/g;
      // 0e4: invokevirtual com/umeng/analytics/pro/g.b ()V
      // 0e7: goto 16b
      // 0ea: astore 2
      // 0eb: aload 4
      // 0ed: astore 2
      // 0ee: aload 6
      // 0f0: astore 3
      // 0f1: aload 5
      // 0f3: astore 4
      // 0f5: goto 122
      // 0f8: astore 2
      // 0f9: aload 3
      // 0fa: astore 2
      // 0fb: aload 6
      // 0fd: astore 3
      // 0fe: aload 5
      // 100: astore 4
      // 102: goto 151
      // 105: astore 2
      // 106: aconst_null
      // 107: astore 2
      // 108: aload 5
      // 10a: astore 4
      // 10c: goto 122
      // 10f: astore 2
      // 110: aconst_null
      // 111: astore 2
      // 112: aload 5
      // 114: astore 4
      // 116: aload 7
      // 118: astore 3
      // 119: goto 151
      // 11c: astore 2
      // 11d: aconst_null
      // 11e: astore 4
      // 120: aconst_null
      // 121: astore 2
      // 122: aload 3
      // 123: ifnull 12c
      // 126: aload 3
      // 127: invokeinterface android/database/Cursor.close ()V 1
      // 12c: aload 2
      // 12d: astore 3
      // 12e: aload 4
      // 130: ifnull 13a
      // 133: aload 4
      // 135: invokevirtual android/database/sqlite/SQLiteDatabase.endTransaction ()V
      // 138: aload 2
      // 139: astore 3
      // 13a: getstatic com/umeng/analytics/pro/i.d Landroid/content/Context;
      // 13d: invokestatic com/umeng/analytics/pro/g.a (Landroid/content/Context;)Lcom/umeng/analytics/pro/g;
      // 140: invokevirtual com/umeng/analytics/pro/g.b ()V
      // 143: aload 3
      // 144: astore 2
      // 145: goto 16b
      // 148: astore 2
      // 149: aconst_null
      // 14a: astore 4
      // 14c: aconst_null
      // 14d: astore 2
      // 14e: aload 7
      // 150: astore 3
      // 151: getstatic com/umeng/analytics/pro/i.d Landroid/content/Context;
      // 154: invokestatic com/umeng/analytics/pro/h.a (Landroid/content/Context;)V
      // 157: aload 3
      // 158: ifnull 161
      // 15b: aload 3
      // 15c: invokeinterface android/database/Cursor.close ()V 1
      // 161: aload 2
      // 162: astore 3
      // 163: aload 4
      // 165: ifnull 13a
      // 168: goto 133
      // 16b: aload 2
      // 16c: areturn
      // 16d: astore 2
      // 16e: aload 3
      // 16f: ifnull 178
      // 172: aload 3
      // 173: invokeinterface android/database/Cursor.close ()V 1
      // 178: aload 4
      // 17a: ifnull 182
      // 17d: aload 4
      // 17f: invokevirtual android/database/sqlite/SQLiteDatabase.endTransaction ()V
      // 182: getstatic com/umeng/analytics/pro/i.d Landroid/content/Context;
      // 185: invokestatic com/umeng/analytics/pro/g.a (Landroid/content/Context;)Lcom/umeng/analytics/pro/g;
      // 188: invokevirtual com/umeng/analytics/pro/g.b ()V
      // 18b: aload 2
      // 18c: athrow
      // 18d: astore 3
      // 18e: goto 0fb
      // 191: astore 3
      // 192: goto 0ee
      // 195: astore 3
      // 196: goto 0de
      // 199: astore 3
      // 19a: aload 2
      // 19b: astore 3
      // 19c: goto 13a
      // 19f: astore 3
      // 1a0: goto 182
   }

   public void h() {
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
      // 03: astore 3
      // 04: getstatic com/umeng/analytics/pro/i.d Landroid/content/Context;
      // 07: invokestatic com/umeng/analytics/pro/g.a (Landroid/content/Context;)Lcom/umeng/analytics/pro/g;
      // 0a: invokevirtual com/umeng/analytics/pro/g.a ()Landroid/database/sqlite/SQLiteDatabase;
      // 0d: astore 4
      // 0f: aload 4
      // 11: astore 3
      // 12: aload 4
      // 14: astore 2
      // 15: aload 4
      // 17: invokevirtual android/database/sqlite/SQLiteDatabase.beginTransaction ()V
      // 1a: aload 4
      // 1c: astore 3
      // 1d: aload 4
      // 1f: astore 2
      // 20: aload 0
      // 21: getfield com/umeng/analytics/pro/i.j Ljava/util/List;
      // 24: invokeinterface java/util/List.size ()I 1
      // 29: ifle 92
      // 2c: bipush 0
      // 2d: istore 1
      // 2e: aload 4
      // 30: astore 3
      // 31: aload 4
      // 33: astore 2
      // 34: iload 1
      // 35: aload 0
      // 36: getfield com/umeng/analytics/pro/i.j Ljava/util/List;
      // 39: invokeinterface java/util/List.size ()I 1
      // 3e: if_icmpge 92
      // 41: aload 4
      // 43: astore 3
      // 44: aload 4
      // 46: astore 2
      // 47: new java/lang/StringBuilder
      // 4a: astore 5
      // 4c: aload 4
      // 4e: astore 3
      // 4f: aload 4
      // 51: astore 2
      // 52: aload 5
      // 54: invokespecial java/lang/StringBuilder.<init> ()V
      // 57: aload 4
      // 59: astore 3
      // 5a: aload 4
      // 5c: astore 2
      // 5d: aload 5
      // 5f: ldc_w "delete from __et where rowid="
      // 62: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 65: pop
      // 66: aload 4
      // 68: astore 3
      // 69: aload 4
      // 6b: astore 2
      // 6c: aload 5
      // 6e: aload 0
      // 6f: getfield com/umeng/analytics/pro/i.j Ljava/util/List;
      // 72: iload 1
      // 73: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 78: invokevirtual java/lang/StringBuilder.append (Ljava/lang/Object;)Ljava/lang/StringBuilder;
      // 7b: pop
      // 7c: aload 4
      // 7e: astore 3
      // 7f: aload 4
      // 81: astore 2
      // 82: aload 4
      // 84: aload 5
      // 86: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 89: invokevirtual android/database/sqlite/SQLiteDatabase.execSQL (Ljava/lang/String;)V
      // 8c: iinc 1 1
      // 8f: goto 2e
      // 92: aload 4
      // 94: astore 3
      // 95: aload 4
      // 97: astore 2
      // 98: aload 0
      // 99: getfield com/umeng/analytics/pro/i.j Ljava/util/List;
      // 9c: invokeinterface java/util/List.clear ()V 1
      // a1: aload 4
      // a3: astore 3
      // a4: aload 4
      // a6: astore 2
      // a7: aload 4
      // a9: invokevirtual android/database/sqlite/SQLiteDatabase.setTransactionSuccessful ()V
      // ac: aload 4
      // ae: ifnull c2
      // b1: aload 4
      // b3: astore 2
      // b4: goto be
      // b7: astore 2
      // b8: aload 3
      // b9: ifnull c2
      // bc: aload 3
      // bd: astore 2
      // be: aload 2
      // bf: invokevirtual android/database/sqlite/SQLiteDatabase.endTransaction ()V
      // c2: getstatic com/umeng/analytics/pro/i.d Landroid/content/Context;
      // c5: invokestatic com/umeng/analytics/pro/g.a (Landroid/content/Context;)Lcom/umeng/analytics/pro/g;
      // c8: invokevirtual com/umeng/analytics/pro/g.b ()V
      // cb: goto dc
      // ce: astore 3
      // cf: getstatic com/umeng/analytics/pro/i.d Landroid/content/Context;
      // d2: invokestatic com/umeng/analytics/pro/h.a (Landroid/content/Context;)V
      // d5: aload 2
      // d6: ifnull c2
      // d9: goto be
      // dc: return
      // dd: astore 3
      // de: aload 2
      // df: ifnull e6
      // e2: aload 2
      // e3: invokevirtual android/database/sqlite/SQLiteDatabase.endTransaction ()V
      // e6: getstatic com/umeng/analytics/pro/i.d Landroid/content/Context;
      // e9: invokestatic com/umeng/analytics/pro/g.a (Landroid/content/Context;)Lcom/umeng/analytics/pro/g;
      // ec: invokevirtual com/umeng/analytics/pro/g.b ()V
      // ef: aload 3
      // f0: athrow
      // f1: astore 2
      // f2: goto c2
      // f5: astore 2
      // f6: goto e6
   }

   public void i() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aconst_null
      // 01: astore 1
      // 02: aconst_null
      // 03: astore 2
      // 04: getstatic com/umeng/analytics/pro/i.d Landroid/content/Context;
      // 07: invokestatic com/umeng/analytics/pro/g.a (Landroid/content/Context;)Lcom/umeng/analytics/pro/g;
      // 0a: invokevirtual com/umeng/analytics/pro/g.a ()Landroid/database/sqlite/SQLiteDatabase;
      // 0d: astore 3
      // 0e: aload 3
      // 0f: astore 2
      // 10: aload 3
      // 11: astore 1
      // 12: aload 3
      // 13: invokevirtual android/database/sqlite/SQLiteDatabase.beginTransaction ()V
      // 16: aload 3
      // 17: astore 2
      // 18: aload 3
      // 19: astore 1
      // 1a: aload 3
      // 1b: ldc_w "delete from __er"
      // 1e: invokevirtual android/database/sqlite/SQLiteDatabase.execSQL (Ljava/lang/String;)V
      // 21: aload 3
      // 22: astore 2
      // 23: aload 3
      // 24: astore 1
      // 25: aload 3
      // 26: invokevirtual android/database/sqlite/SQLiteDatabase.setTransactionSuccessful ()V
      // 29: aload 3
      // 2a: ifnull 3d
      // 2d: aload 3
      // 2e: astore 1
      // 2f: goto 39
      // 32: astore 1
      // 33: aload 2
      // 34: ifnull 3d
      // 37: aload 2
      // 38: astore 1
      // 39: aload 1
      // 3a: invokevirtual android/database/sqlite/SQLiteDatabase.endTransaction ()V
      // 3d: getstatic com/umeng/analytics/pro/i.d Landroid/content/Context;
      // 40: invokestatic com/umeng/analytics/pro/g.a (Landroid/content/Context;)Lcom/umeng/analytics/pro/g;
      // 43: invokevirtual com/umeng/analytics/pro/g.b ()V
      // 46: goto 57
      // 49: astore 2
      // 4a: getstatic com/umeng/analytics/pro/i.d Landroid/content/Context;
      // 4d: invokestatic com/umeng/analytics/pro/h.a (Landroid/content/Context;)V
      // 50: aload 1
      // 51: ifnull 3d
      // 54: goto 39
      // 57: return
      // 58: astore 2
      // 59: aload 1
      // 5a: ifnull 61
      // 5d: aload 1
      // 5e: invokevirtual android/database/sqlite/SQLiteDatabase.endTransaction ()V
      // 61: getstatic com/umeng/analytics/pro/i.d Landroid/content/Context;
      // 64: invokestatic com/umeng/analytics/pro/g.a (Landroid/content/Context;)Lcom/umeng/analytics/pro/g;
      // 67: invokevirtual com/umeng/analytics/pro/g.b ()V
      // 6a: aload 2
      // 6b: athrow
      // 6c: astore 1
      // 6d: goto 3d
      // 70: astore 1
      // 71: goto 61
   }

   public void j() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.IndexOutOfBoundsException: Index 1 out of bounds for length 0
      //   at java.base/jdk.internal.util.Preconditions.outOfBounds(Preconditions.java:64)
      //   at java.base/jdk.internal.util.Preconditions.outOfBoundsCheckIndex(Preconditions.java:70)
      //   at java.base/jdk.internal.util.Preconditions.checkIndex(Preconditions.java:266)
      //   at java.base/java.util.Objects.checkIndex(Objects.java:359)
      //   at java.base/java.util.ArrayList.get(ArrayList.java:427)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.IfStatement.<init>(IfStatement.java:130)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.IfStatement.isHead(IfStatement.java:190)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.detectStatement(DomHelper.java:775)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.findSimpleStatements(DomHelper.java:704)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.processStatement(DomHelper.java:439)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.processStatement(DomHelper.java:358)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:208)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:184)
      //
      // Bytecode:
      // 00: aload 0
      // 01: getfield com/umeng/analytics/pro/i.k Ljava/lang/String;
      // 04: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
      // 07: ifne b0
      // 0a: getstatic com/umeng/analytics/pro/i.d Landroid/content/Context;
      // 0d: invokestatic com/umeng/analytics/pro/g.a (Landroid/content/Context;)Lcom/umeng/analytics/pro/g;
      // 10: invokevirtual com/umeng/analytics/pro/g.a ()Landroid/database/sqlite/SQLiteDatabase;
      // 13: astore 1
      // 14: aload 1
      // 15: invokevirtual android/database/sqlite/SQLiteDatabase.beginTransaction ()V
      // 18: new java/lang/StringBuilder
      // 1b: astore 2
      // 1c: aload 2
      // 1d: invokespecial java/lang/StringBuilder.<init> ()V
      // 20: aload 2
      // 21: ldc_w "delete from __er where __i=\""
      // 24: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 27: pop
      // 28: aload 2
      // 29: aload 0
      // 2a: getfield com/umeng/analytics/pro/i.k Ljava/lang/String;
      // 2d: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 30: pop
      // 31: aload 2
      // 32: ldc_w "\""
      // 35: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 38: pop
      // 39: aload 1
      // 3a: aload 2
      // 3b: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 3e: invokevirtual android/database/sqlite/SQLiteDatabase.execSQL (Ljava/lang/String;)V
      // 41: new java/lang/StringBuilder
      // 44: astore 2
      // 45: aload 2
      // 46: invokespecial java/lang/StringBuilder.<init> ()V
      // 49: aload 2
      // 4a: ldc_w "delete from __et where __i=\""
      // 4d: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 50: pop
      // 51: aload 2
      // 52: aload 0
      // 53: getfield com/umeng/analytics/pro/i.k Ljava/lang/String;
      // 56: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 59: pop
      // 5a: aload 2
      // 5b: ldc_w "\""
      // 5e: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 61: pop
      // 62: aload 1
      // 63: aload 2
      // 64: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 67: invokevirtual android/database/sqlite/SQLiteDatabase.execSQL (Ljava/lang/String;)V
      // 6a: aload 1
      // 6b: invokevirtual android/database/sqlite/SQLiteDatabase.setTransactionSuccessful ()V
      // 6e: aload 1
      // 6f: ifnull 80
      // 72: goto 7c
      // 75: astore 1
      // 76: aconst_null
      // 77: astore 1
      // 78: aload 1
      // 79: ifnull 80
      // 7c: aload 1
      // 7d: invokevirtual android/database/sqlite/SQLiteDatabase.endTransaction ()V
      // 80: getstatic com/umeng/analytics/pro/i.d Landroid/content/Context;
      // 83: invokestatic com/umeng/analytics/pro/g.a (Landroid/content/Context;)Lcom/umeng/analytics/pro/g;
      // 86: invokevirtual com/umeng/analytics/pro/g.b ()V
      // 89: goto b0
      // 8c: astore 1
      // 8d: aconst_null
      // 8e: astore 1
      // 8f: getstatic com/umeng/analytics/pro/i.d Landroid/content/Context;
      // 92: invokestatic com/umeng/analytics/pro/h.a (Landroid/content/Context;)V
      // 95: aload 1
      // 96: ifnull 80
      // 99: goto 7c
      // 9c: astore 2
      // 9d: aload 1
      // 9e: ifnull a5
      // a1: aload 1
      // a2: invokevirtual android/database/sqlite/SQLiteDatabase.endTransaction ()V
      // a5: getstatic com/umeng/analytics/pro/i.d Landroid/content/Context;
      // a8: invokestatic com/umeng/analytics/pro/g.a (Landroid/content/Context;)Lcom/umeng/analytics/pro/g;
      // ab: invokevirtual com/umeng/analytics/pro/g.b ()V
      // ae: aload 2
      // af: athrow
      // b0: aload 0
      // b1: aconst_null
      // b2: putfield com/umeng/analytics/pro/i.k Ljava/lang/String;
      // b5: return
      // b6: astore 2
      // b7: goto 8f
      // ba: astore 2
      // bb: goto 78
      // be: astore 1
      // bf: goto 80
      // c2: astore 1
      // c3: goto a5
   }

   public static enum a {
      a,
      b,
      c,
      d,
      e,
      f;

      private static final i.a[] g;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         i.a var3 = new i.a();
         a = var3;
         i.a var4 = new i.a();
         b = var4;
         i.a var0 = new i.a();
         c = var0;
         i.a var5 = new i.a();
         d = var5;
         i.a var1 = new i.a();
         e = var1;
         i.a var2 = new i.a();
         f = var2;
         g = new i.a[]{var3, var4, var0, var5, var1, var2};
      }
   }

   private static class b {
      private static final i a = new i();
   }
}
