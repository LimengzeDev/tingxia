package androidx.documentfile.provider;

import android.content.Context;
import android.net.Uri;
import android.provider.DocumentsContract;
import android.text.TextUtils;

class DocumentsContractApi19 {
   private static final int FLAG_VIRTUAL_DOCUMENT = 512;
   private static final String TAG = "DocumentFile";

   private DocumentsContractApi19() {
   }

   public static boolean canRead(Context var0, Uri var1) {
      return var0.checkCallingOrSelfUriPermission(var1, 1) != 0 ? false : !TextUtils.isEmpty(getRawType(var0, var1));
   }

   public static boolean canWrite(Context var0, Uri var1) {
      if (var0.checkCallingOrSelfUriPermission(var1, 2) != 0) {
         return false;
      } else {
         String var3 = getRawType(var0, var1);
         int var2 = queryForInt(var0, var1, "flags", 0);
         if (TextUtils.isEmpty(var3)) {
            return false;
         } else if ((var2 & 4) != 0) {
            return true;
         } else {
            return "vnd.android.document/directory".equals(var3) && (var2 & 8) != 0 ? true : !TextUtils.isEmpty(var3) && (var2 & 2) != 0;
         }
      }
   }

   private static void closeQuietly(AutoCloseable var0) {
      if (var0 != null) {
         try {
            var0.close();
         } catch (RuntimeException var1) {
            throw var1;
         } catch (Exception var2) {
         }
      }
   }

   public static boolean exists(Context param0, Uri param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 0
      // 01: invokevirtual android/content/Context.getContentResolver ()Landroid/content/ContentResolver;
      // 04: astore 5
      // 06: bipush 0
      // 07: istore 3
      // 08: aconst_null
      // 09: astore 4
      // 0b: aconst_null
      // 0c: astore 0
      // 0d: aload 5
      // 0f: aload 1
      // 10: bipush 1
      // 11: anewarray 45
      // 14: dup
      // 15: bipush 0
      // 16: ldc "document_id"
      // 18: aastore
      // 19: aconst_null
      // 1a: aconst_null
      // 1b: aconst_null
      // 1c: invokevirtual android/content/ContentResolver.query (Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;
      // 1f: astore 1
      // 20: aload 1
      // 21: astore 0
      // 22: aload 1
      // 23: astore 4
      // 25: aload 1
      // 26: invokeinterface android/database/Cursor.getCount ()I 1
      // 2b: istore 2
      // 2c: iload 2
      // 2d: ifle 32
      // 30: bipush 1
      // 31: istore 3
      // 32: aload 1
      // 33: invokestatic androidx/documentfile/provider/DocumentsContractApi19.closeQuietly (Ljava/lang/AutoCloseable;)V
      // 36: iload 3
      // 37: ireturn
      // 38: astore 1
      // 39: goto 77
      // 3c: astore 1
      // 3d: aload 4
      // 3f: astore 0
      // 40: new java/lang/StringBuilder
      // 43: astore 5
      // 45: aload 4
      // 47: astore 0
      // 48: aload 5
      // 4a: invokespecial java/lang/StringBuilder.<init> ()V
      // 4d: aload 4
      // 4f: astore 0
      // 50: aload 5
      // 52: ldc "Failed query: "
      // 54: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 57: pop
      // 58: aload 4
      // 5a: astore 0
      // 5b: aload 5
      // 5d: aload 1
      // 5e: invokevirtual java/lang/StringBuilder.append (Ljava/lang/Object;)Ljava/lang/StringBuilder;
      // 61: pop
      // 62: aload 4
      // 64: astore 0
      // 65: ldc "DocumentFile"
      // 67: aload 5
      // 69: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 6c: invokestatic android/util/Log.w (Ljava/lang/String;Ljava/lang/String;)I
      // 6f: pop
      // 70: aload 4
      // 72: invokestatic androidx/documentfile/provider/DocumentsContractApi19.closeQuietly (Ljava/lang/AutoCloseable;)V
      // 75: bipush 0
      // 76: ireturn
      // 77: aload 0
      // 78: invokestatic androidx/documentfile/provider/DocumentsContractApi19.closeQuietly (Ljava/lang/AutoCloseable;)V
      // 7b: aload 1
      // 7c: athrow
   }

   public static long getFlags(Context var0, Uri var1) {
      return queryForLong(var0, var1, "flags", 0L);
   }

   public static String getName(Context var0, Uri var1) {
      return queryForString(var0, var1, "_display_name", null);
   }

   private static String getRawType(Context var0, Uri var1) {
      return queryForString(var0, var1, "mime_type", null);
   }

   public static String getType(Context var0, Uri var1) {
      String var3 = getRawType(var0, var1);
      String var2 = var3;
      if ("vnd.android.document/directory".equals(var3)) {
         var2 = null;
      }

      return var2;
   }

   public static boolean isDirectory(Context var0, Uri var1) {
      return "vnd.android.document/directory".equals(getRawType(var0, var1));
   }

   public static boolean isFile(Context var0, Uri var1) {
      String var2 = getRawType(var0, var1);
      return !"vnd.android.document/directory".equals(var2) && !TextUtils.isEmpty(var2);
   }

   public static boolean isVirtual(Context var0, Uri var1) {
      boolean var3 = DocumentsContract.isDocumentUri(var0, var1);
      boolean var2 = false;
      if (!var3) {
         return false;
      } else {
         if ((getFlags(var0, var1) & 512L) != 0L) {
            var2 = true;
         }

         return var2;
      }
   }

   public static long lastModified(Context var0, Uri var1) {
      return queryForLong(var0, var1, "last_modified", 0L);
   }

   public static long length(Context var0, Uri var1) {
      return queryForLong(var0, var1, "_size", 0L);
   }

   private static int queryForInt(Context var0, Uri var1, String var2, int var3) {
      return (int)queryForLong(var0, var1, var2, (long)var3);
   }

   private static long queryForLong(Context param0, Uri param1, String param2, long param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 0
      // 01: invokevirtual android/content/Context.getContentResolver ()Landroid/content/ContentResolver;
      // 04: astore 8
      // 06: aconst_null
      // 07: astore 7
      // 09: aconst_null
      // 0a: astore 0
      // 0b: aload 8
      // 0d: aload 1
      // 0e: bipush 1
      // 0f: anewarray 45
      // 12: dup
      // 13: bipush 0
      // 14: aload 2
      // 15: aastore
      // 16: aconst_null
      // 17: aconst_null
      // 18: aconst_null
      // 19: invokevirtual android/content/ContentResolver.query (Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;
      // 1c: astore 1
      // 1d: aload 1
      // 1e: astore 0
      // 1f: aload 1
      // 20: astore 7
      // 22: aload 1
      // 23: invokeinterface android/database/Cursor.moveToFirst ()Z 1
      // 28: ifeq 4f
      // 2b: aload 1
      // 2c: astore 0
      // 2d: aload 1
      // 2e: astore 7
      // 30: aload 1
      // 31: bipush 0
      // 32: invokeinterface android/database/Cursor.isNull (I)Z 2
      // 37: ifne 4f
      // 3a: aload 1
      // 3b: astore 0
      // 3c: aload 1
      // 3d: astore 7
      // 3f: aload 1
      // 40: bipush 0
      // 41: invokeinterface android/database/Cursor.getLong (I)J 2
      // 46: lstore 5
      // 48: aload 1
      // 49: invokestatic androidx/documentfile/provider/DocumentsContractApi19.closeQuietly (Ljava/lang/AutoCloseable;)V
      // 4c: lload 5
      // 4e: lreturn
      // 4f: aload 1
      // 50: invokestatic androidx/documentfile/provider/DocumentsContractApi19.closeQuietly (Ljava/lang/AutoCloseable;)V
      // 53: lload 3
      // 54: lreturn
      // 55: astore 1
      // 56: goto 8f
      // 59: astore 1
      // 5a: aload 7
      // 5c: astore 0
      // 5d: new java/lang/StringBuilder
      // 60: astore 2
      // 61: aload 7
      // 63: astore 0
      // 64: aload 2
      // 65: invokespecial java/lang/StringBuilder.<init> ()V
      // 68: aload 7
      // 6a: astore 0
      // 6b: aload 2
      // 6c: ldc "Failed query: "
      // 6e: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 71: pop
      // 72: aload 7
      // 74: astore 0
      // 75: aload 2
      // 76: aload 1
      // 77: invokevirtual java/lang/StringBuilder.append (Ljava/lang/Object;)Ljava/lang/StringBuilder;
      // 7a: pop
      // 7b: aload 7
      // 7d: astore 0
      // 7e: ldc "DocumentFile"
      // 80: aload 2
      // 81: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 84: invokestatic android/util/Log.w (Ljava/lang/String;Ljava/lang/String;)I
      // 87: pop
      // 88: aload 7
      // 8a: invokestatic androidx/documentfile/provider/DocumentsContractApi19.closeQuietly (Ljava/lang/AutoCloseable;)V
      // 8d: lload 3
      // 8e: lreturn
      // 8f: aload 0
      // 90: invokestatic androidx/documentfile/provider/DocumentsContractApi19.closeQuietly (Ljava/lang/AutoCloseable;)V
      // 93: aload 1
      // 94: athrow
   }

   private static String queryForString(Context param0, Uri param1, String param2, String param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 0
      // 01: invokevirtual android/content/Context.getContentResolver ()Landroid/content/ContentResolver;
      // 04: astore 5
      // 06: aconst_null
      // 07: astore 4
      // 09: aconst_null
      // 0a: astore 0
      // 0b: aload 5
      // 0d: aload 1
      // 0e: bipush 1
      // 0f: anewarray 45
      // 12: dup
      // 13: bipush 0
      // 14: aload 2
      // 15: aastore
      // 16: aconst_null
      // 17: aconst_null
      // 18: aconst_null
      // 19: invokevirtual android/content/ContentResolver.query (Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;
      // 1c: astore 1
      // 1d: aload 1
      // 1e: astore 0
      // 1f: aload 1
      // 20: astore 4
      // 22: aload 1
      // 23: invokeinterface android/database/Cursor.moveToFirst ()Z 1
      // 28: ifeq 4d
      // 2b: aload 1
      // 2c: astore 0
      // 2d: aload 1
      // 2e: astore 4
      // 30: aload 1
      // 31: bipush 0
      // 32: invokeinterface android/database/Cursor.isNull (I)Z 2
      // 37: ifne 4d
      // 3a: aload 1
      // 3b: astore 0
      // 3c: aload 1
      // 3d: astore 4
      // 3f: aload 1
      // 40: bipush 0
      // 41: invokeinterface android/database/Cursor.getString (I)Ljava/lang/String; 2
      // 46: astore 2
      // 47: aload 1
      // 48: invokestatic androidx/documentfile/provider/DocumentsContractApi19.closeQuietly (Ljava/lang/AutoCloseable;)V
      // 4b: aload 2
      // 4c: areturn
      // 4d: aload 1
      // 4e: invokestatic androidx/documentfile/provider/DocumentsContractApi19.closeQuietly (Ljava/lang/AutoCloseable;)V
      // 51: aload 3
      // 52: areturn
      // 53: astore 1
      // 54: goto 8d
      // 57: astore 1
      // 58: aload 4
      // 5a: astore 0
      // 5b: new java/lang/StringBuilder
      // 5e: astore 2
      // 5f: aload 4
      // 61: astore 0
      // 62: aload 2
      // 63: invokespecial java/lang/StringBuilder.<init> ()V
      // 66: aload 4
      // 68: astore 0
      // 69: aload 2
      // 6a: ldc "Failed query: "
      // 6c: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 6f: pop
      // 70: aload 4
      // 72: astore 0
      // 73: aload 2
      // 74: aload 1
      // 75: invokevirtual java/lang/StringBuilder.append (Ljava/lang/Object;)Ljava/lang/StringBuilder;
      // 78: pop
      // 79: aload 4
      // 7b: astore 0
      // 7c: ldc "DocumentFile"
      // 7e: aload 2
      // 7f: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 82: invokestatic android/util/Log.w (Ljava/lang/String;Ljava/lang/String;)I
      // 85: pop
      // 86: aload 4
      // 88: invokestatic androidx/documentfile/provider/DocumentsContractApi19.closeQuietly (Ljava/lang/AutoCloseable;)V
      // 8b: aload 3
      // 8c: areturn
      // 8d: aload 0
      // 8e: invokestatic androidx/documentfile/provider/DocumentsContractApi19.closeQuietly (Ljava/lang/AutoCloseable;)V
      // 91: aload 1
      // 92: athrow
   }
}
