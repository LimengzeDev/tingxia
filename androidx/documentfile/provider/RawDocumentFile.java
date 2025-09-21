package androidx.documentfile.provider;

import android.net.Uri;
import android.util.Log;
import android.webkit.MimeTypeMap;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

class RawDocumentFile extends DocumentFile {
   private File mFile;

   RawDocumentFile(DocumentFile var1, File var2) {
      super(var1);
      this.mFile = var2;
   }

   private static boolean deleteContents(File var0) {
      File[] var7 = var0.listFiles();
      boolean var4 = true;
      boolean var3 = true;
      if (var7 != null) {
         int var2 = var7.length;
         int var1 = 0;

         while (true) {
            var4 = var3;
            if (var1 >= var2) {
               break;
            }

            File var5 = var7[var1];
            var4 = var3;
            if (var5.isDirectory()) {
               var4 = var3 & deleteContents(var5);
            }

            var3 = var4;
            if (!var5.delete()) {
               StringBuilder var6 = new StringBuilder();
               var6.append("Failed to delete ");
               var6.append(var5);
               Log.w("DocumentFile", var6.toString());
               var3 = false;
            }

            var1++;
         }
      }

      return var4;
   }

   private static String getTypeForName(String var0) {
      int var1 = var0.lastIndexOf(46);
      if (var1 >= 0) {
         var0 = var0.substring(var1 + 1).toLowerCase();
         var0 = MimeTypeMap.getSingleton().getMimeTypeFromExtension(var0);
         if (var0 != null) {
            return var0;
         }
      }

      return "application/octet-stream";
   }

   @Override
   public boolean canRead() {
      return this.mFile.canRead();
   }

   @Override
   public boolean canWrite() {
      return this.mFile.canWrite();
   }

   @Override
   public DocumentFile createDirectory(String var1) {
      File var2 = new File(this.mFile, var1);
      return !var2.isDirectory() && !var2.mkdir() ? null : new RawDocumentFile(this, var2);
   }

   @Override
   public DocumentFile createFile(String var1, String var2) {
      String var3 = MimeTypeMap.getSingleton().getExtensionFromMimeType(var1);
      var1 = var2;
      if (var3 != null) {
         StringBuilder var6 = new StringBuilder();
         var6.append(var2);
         var6.append(".");
         var6.append(var3);
         var1 = var6.toString();
      }

      File var7 = new File(this.mFile, var1);

      try {
         var7.createNewFile();
         return new RawDocumentFile(this, var7);
      } catch (IOException var4) {
         StringBuilder var8 = new StringBuilder();
         var8.append("Failed to createFile: ");
         var8.append(var4);
         Log.w("DocumentFile", var8.toString());
         return null;
      }
   }

   @Override
   public boolean delete() {
      deleteContents(this.mFile);
      return this.mFile.delete();
   }

   @Override
   public boolean exists() {
      return this.mFile.exists();
   }

   @Override
   public String getName() {
      return this.mFile.getName();
   }

   @Override
   public String getType() {
      return this.mFile.isDirectory() ? null : getTypeForName(this.mFile.getName());
   }

   @Override
   public Uri getUri() {
      return Uri.fromFile(this.mFile);
   }

   @Override
   public boolean isDirectory() {
      return this.mFile.isDirectory();
   }

   @Override
   public boolean isFile() {
      return this.mFile.isFile();
   }

   @Override
   public boolean isVirtual() {
      return false;
   }

   @Override
   public long lastModified() {
      return this.mFile.lastModified();
   }

   @Override
   public long length() {
      return this.mFile.length();
   }

   @Override
   public DocumentFile[] listFiles() {
      ArrayList var3 = new ArrayList();
      File[] var4 = this.mFile.listFiles();
      if (var4 != null) {
         int var2 = var4.length;

         for (int var1 = 0; var1 < var2; var1++) {
            var3.add(new RawDocumentFile(this, var4[var1]));
         }
      }

      return var3.toArray(new DocumentFile[var3.size()]);
   }

   @Override
   public boolean renameTo(String var1) {
      File var2 = new File(this.mFile.getParentFile(), var1);
      if (this.mFile.renameTo(var2)) {
         this.mFile = var2;
         return true;
      } else {
         return false;
      }
   }
}
