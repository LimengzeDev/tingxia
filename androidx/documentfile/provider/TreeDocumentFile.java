package androidx.documentfile.provider;

import android.content.Context;
import android.net.Uri;
import android.provider.DocumentsContract;

class TreeDocumentFile extends DocumentFile {
   private Context mContext;
   private Uri mUri;

   TreeDocumentFile(DocumentFile var1, Context var2, Uri var3) {
      super(var1);
      this.mContext = var2;
      this.mUri = var3;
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

   private static Uri createFile(Context var0, Uri var1, String var2, String var3) {
      try {
         return DocumentsContract.createDocument(var0.getContentResolver(), var1, var2, var3);
      } catch (Exception var4) {
         return null;
      }
   }

   @Override
   public boolean canRead() {
      return DocumentsContractApi19.canRead(this.mContext, this.mUri);
   }

   @Override
   public boolean canWrite() {
      return DocumentsContractApi19.canWrite(this.mContext, this.mUri);
   }

   @Override
   public DocumentFile createDirectory(String var1) {
      Uri var2 = createFile(this.mContext, this.mUri, "vnd.android.document/directory", var1);
      TreeDocumentFile var3;
      if (var2 != null) {
         var3 = new TreeDocumentFile(this, this.mContext, var2);
      } else {
         var3 = null;
      }

      return var3;
   }

   @Override
   public DocumentFile createFile(String var1, String var2) {
      Uri var3 = createFile(this.mContext, this.mUri, var1, var2);
      TreeDocumentFile var4;
      if (var3 != null) {
         var4 = new TreeDocumentFile(this, this.mContext, var3);
      } else {
         var4 = null;
      }

      return var4;
   }

   @Override
   public boolean delete() {
      try {
         return DocumentsContract.deleteDocument(this.mContext.getContentResolver(), this.mUri);
      } catch (Exception var3) {
         return false;
      }
   }

   @Override
   public boolean exists() {
      return DocumentsContractApi19.exists(this.mContext, this.mUri);
   }

   @Override
   public String getName() {
      return DocumentsContractApi19.getName(this.mContext, this.mUri);
   }

   @Override
   public String getType() {
      return DocumentsContractApi19.getType(this.mContext, this.mUri);
   }

   @Override
   public Uri getUri() {
      return this.mUri;
   }

   @Override
   public boolean isDirectory() {
      return DocumentsContractApi19.isDirectory(this.mContext, this.mUri);
   }

   @Override
   public boolean isFile() {
      return DocumentsContractApi19.isFile(this.mContext, this.mUri);
   }

   @Override
   public boolean isVirtual() {
      return DocumentsContractApi19.isVirtual(this.mContext, this.mUri);
   }

   @Override
   public long lastModified() {
      return DocumentsContractApi19.lastModified(this.mContext, this.mUri);
   }

   @Override
   public long length() {
      return DocumentsContractApi19.length(this.mContext, this.mUri);
   }

   @Override
   public DocumentFile[] listFiles() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 0
      // 01: getfield androidx/documentfile/provider/TreeDocumentFile.mContext Landroid/content/Context;
      // 04: invokevirtual android/content/Context.getContentResolver ()Landroid/content/ContentResolver;
      // 07: astore 4
      // 09: aload 0
      // 0a: getfield androidx/documentfile/provider/TreeDocumentFile.mUri Landroid/net/Uri;
      // 0d: astore 2
      // 0e: aload 2
      // 0f: aload 2
      // 10: invokestatic android/provider/DocumentsContract.getDocumentId (Landroid/net/Uri;)Ljava/lang/String;
      // 13: invokestatic android/provider/DocumentsContract.buildChildDocumentsUriUsingTree (Landroid/net/Uri;Ljava/lang/String;)Landroid/net/Uri;
      // 16: astore 5
      // 18: new java/util/ArrayList
      // 1b: dup
      // 1c: invokespecial java/util/ArrayList.<init> ()V
      // 1f: astore 6
      // 21: bipush 0
      // 22: istore 1
      // 23: aconst_null
      // 24: astore 2
      // 25: aconst_null
      // 26: astore 3
      // 27: aload 4
      // 29: aload 5
      // 2b: bipush 1
      // 2c: anewarray 114
      // 2f: dup
      // 30: bipush 0
      // 31: ldc "document_id"
      // 33: aastore
      // 34: aconst_null
      // 35: aconst_null
      // 36: aconst_null
      // 37: invokevirtual android/content/ContentResolver.query (Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;
      // 3a: astore 4
      // 3c: aload 4
      // 3e: astore 5
      // 40: aload 4
      // 42: astore 3
      // 43: aload 4
      // 45: astore 2
      // 46: aload 4
      // 48: invokeinterface android/database/Cursor.moveToNext ()Z 1
      // 4d: ifeq 78
      // 50: aload 4
      // 52: astore 3
      // 53: aload 4
      // 55: astore 2
      // 56: aload 4
      // 58: bipush 0
      // 59: invokeinterface android/database/Cursor.getString (I)Ljava/lang/String; 2
      // 5e: astore 5
      // 60: aload 4
      // 62: astore 3
      // 63: aload 4
      // 65: astore 2
      // 66: aload 6
      // 68: aload 0
      // 69: getfield androidx/documentfile/provider/TreeDocumentFile.mUri Landroid/net/Uri;
      // 6c: aload 5
      // 6e: invokestatic android/provider/DocumentsContract.buildDocumentUriUsingTree (Landroid/net/Uri;Ljava/lang/String;)Landroid/net/Uri;
      // 71: invokevirtual java/util/ArrayList.add (Ljava/lang/Object;)Z
      // 74: pop
      // 75: goto 3c
      // 78: aload 5
      // 7a: invokestatic androidx/documentfile/provider/TreeDocumentFile.closeQuietly (Ljava/lang/AutoCloseable;)V
      // 7d: goto bb
      // 80: astore 2
      // 81: goto f2
      // 84: astore 4
      // 86: aload 2
      // 87: astore 3
      // 88: new java/lang/StringBuilder
      // 8b: astore 5
      // 8d: aload 2
      // 8e: astore 3
      // 8f: aload 5
      // 91: invokespecial java/lang/StringBuilder.<init> ()V
      // 94: aload 2
      // 95: astore 3
      // 96: aload 5
      // 98: ldc "Failed query: "
      // 9a: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 9d: pop
      // 9e: aload 2
      // 9f: astore 3
      // a0: aload 5
      // a2: aload 4
      // a4: invokevirtual java/lang/StringBuilder.append (Ljava/lang/Object;)Ljava/lang/StringBuilder;
      // a7: pop
      // a8: aload 2
      // a9: astore 3
      // aa: ldc "DocumentFile"
      // ac: aload 5
      // ae: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // b1: invokestatic android/util/Log.w (Ljava/lang/String;Ljava/lang/String;)I
      // b4: pop
      // b5: aload 2
      // b6: astore 5
      // b8: goto 78
      // bb: aload 6
      // bd: aload 6
      // bf: invokevirtual java/util/ArrayList.size ()I
      // c2: anewarray 169
      // c5: invokevirtual java/util/ArrayList.toArray ([Ljava/lang/Object;)[Ljava/lang/Object;
      // c8: checkcast [Landroid/net/Uri;
      // cb: astore 2
      // cc: aload 2
      // cd: arraylength
      // ce: anewarray 4
      // d1: astore 3
      // d2: iload 1
      // d3: aload 2
      // d4: arraylength
      // d5: if_icmpge f0
      // d8: aload 3
      // d9: iload 1
      // da: new androidx/documentfile/provider/TreeDocumentFile
      // dd: dup
      // de: aload 0
      // df: aload 0
      // e0: getfield androidx/documentfile/provider/TreeDocumentFile.mContext Landroid/content/Context;
      // e3: aload 2
      // e4: iload 1
      // e5: aaload
      // e6: invokespecial androidx/documentfile/provider/TreeDocumentFile.<init> (Landroidx/documentfile/provider/DocumentFile;Landroid/content/Context;Landroid/net/Uri;)V
      // e9: aastore
      // ea: iinc 1 1
      // ed: goto d2
      // f0: aload 3
      // f1: areturn
      // f2: aload 3
      // f3: invokestatic androidx/documentfile/provider/TreeDocumentFile.closeQuietly (Ljava/lang/AutoCloseable;)V
      // f6: aload 2
      // f7: athrow
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   @Override
   public boolean renameTo(String var1) {
      try {
         var4 = DocumentsContract.renameDocument(this.mContext.getContentResolver(), this.mUri, var1);
      } catch (Exception var3) {
         boolean var10001 = false;
         return false;
      }

      if (var4 != null) {
         try {
            this.mUri = var4;
            return true;
         } catch (Exception var2) {
            boolean var5 = false;
         }
      }

      return false;
   }
}
