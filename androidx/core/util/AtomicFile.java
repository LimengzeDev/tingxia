package androidx.core.util;

import android.util.Log;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

public class AtomicFile {
   private static final String LOG_TAG = "AtomicFile";
   private final File mBaseName;
   private final File mLegacyBackupName;
   private final File mNewName;

   public AtomicFile(File var1) {
      this.mBaseName = var1;
      StringBuilder var2 = new StringBuilder();
      var2.append(var1.getPath());
      var2.append(".new");
      this.mNewName = new File(var2.toString());
      var2 = new StringBuilder();
      var2.append(var1.getPath());
      var2.append(".bak");
      this.mLegacyBackupName = new File(var2.toString());
   }

   private static void rename(File var0, File var1) {
      if (var1.isDirectory() && !var1.delete()) {
         StringBuilder var2 = new StringBuilder();
         var2.append("Failed to delete file which is a directory ");
         var2.append(var1);
         Log.e("AtomicFile", var2.toString());
      }

      if (!var0.renameTo(var1)) {
         StringBuilder var3 = new StringBuilder();
         var3.append("Failed to rename ");
         var3.append(var0);
         var3.append(" to ");
         var3.append(var1);
         Log.e("AtomicFile", var3.toString());
      }
   }

   private static boolean sync(FileOutputStream var0) {
      try {
         var0.getFD().sync();
         return true;
      } catch (IOException var1) {
         return false;
      }
   }

   public void delete() {
      this.mBaseName.delete();
      this.mNewName.delete();
      this.mLegacyBackupName.delete();
   }

   public void failWrite(FileOutputStream var1) {
      if (var1 != null) {
         if (!sync(var1)) {
            Log.e("AtomicFile", "Failed to sync file output stream");
         }

         try {
            var1.close();
         } catch (IOException var2) {
            Log.e("AtomicFile", "Failed to close file output stream", var2);
         }

         if (!this.mNewName.delete()) {
            StringBuilder var3 = new StringBuilder();
            var3.append("Failed to delete new file ");
            var3.append(this.mNewName);
            Log.e("AtomicFile", var3.toString());
         }
      }
   }

   public void finishWrite(FileOutputStream var1) {
      if (var1 != null) {
         if (!sync(var1)) {
            Log.e("AtomicFile", "Failed to sync file output stream");
         }

         try {
            var1.close();
         } catch (IOException var2) {
            Log.e("AtomicFile", "Failed to close file output stream", var2);
         }

         rename(this.mNewName, this.mBaseName);
      }
   }

   public File getBaseFile() {
      return this.mBaseName;
   }

   public FileInputStream openRead() throws FileNotFoundException {
      if (this.mLegacyBackupName.exists()) {
         rename(this.mLegacyBackupName, this.mBaseName);
      }

      if (this.mNewName.exists() && this.mBaseName.exists() && !this.mNewName.delete()) {
         StringBuilder var1 = new StringBuilder();
         var1.append("Failed to delete outdated new file ");
         var1.append(this.mNewName);
         Log.e("AtomicFile", var1.toString());
      }

      return new FileInputStream(this.mBaseName);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public byte[] readFully() throws IOException {
      FileInputStream var6 = this.openRead();

      Throwable var10000;
      label161: {
         byte[] var4;
         try {
            var4 = new byte[var6.available()];
         } catch (Throwable var26) {
            var10000 = var26;
            boolean var10001 = false;
            break label161;
         }

         int var1 = 0;

         while (true) {
            int var2;
            try {
               var2 = var6.read(var4, var1, var4.length - var1);
            } catch (Throwable var25) {
               var10000 = var25;
               boolean var29 = false;
               break;
            }

            if (var2 <= 0) {
               var6.close();
               return var4;
            }

            var2 = var1 + var2;

            int var3;
            try {
               var3 = var6.available();
            } catch (Throwable var24) {
               var10000 = var24;
               boolean var30 = false;
               break;
            }

            var1 = var2;

            byte[] var5;
            try {
               if (var3 <= var4.length - var2) {
                  continue;
               }

               var5 = new byte[var3 + var2];
               System.arraycopy(var4, 0, var5, 0, var2);
            } catch (Throwable var23) {
               var10000 = var23;
               boolean var31 = false;
               break;
            }

            var4 = var5;
            var1 = var2;
         }
      }

      Throwable var28 = var10000;
      var6.close();
      throw var28;
   }

   public FileOutputStream startWrite() throws IOException {
      if (this.mLegacyBackupName.exists()) {
         rename(this.mLegacyBackupName, this.mBaseName);
      }

      try {
         return new FileOutputStream(this.mNewName);
      } catch (FileNotFoundException var4) {
         if (this.mNewName.getParentFile().mkdirs()) {
            try {
               return new FileOutputStream(this.mNewName);
            } catch (FileNotFoundException var3) {
               StringBuilder var5 = new StringBuilder();
               var5.append("Failed to create new file ");
               var5.append(this.mNewName);
               throw new IOException(var5.toString(), var3);
            }
         } else {
            StringBuilder var1 = new StringBuilder();
            var1.append("Failed to create directory for ");
            var1.append(this.mNewName);
            throw new IOException(var1.toString());
         }
      }
   }
}
