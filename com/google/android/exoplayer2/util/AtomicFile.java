package com.google.android.exoplayer2.util;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

public final class AtomicFile {
   private static final String TAG = "AtomicFile";
   private final File backupName;
   private final File baseName;

   public AtomicFile(File var1) {
      this.baseName = var1;
      this.backupName = new File(String.valueOf(var1.getPath()).concat(".bak"));
   }

   private void restoreBackup() {
      if (this.backupName.exists()) {
         this.baseName.delete();
         this.backupName.renameTo(this.baseName);
      }
   }

   public void delete() {
      this.baseName.delete();
      this.backupName.delete();
   }

   public void endWrite(OutputStream var1) throws IOException {
      var1.close();
      this.backupName.delete();
   }

   public boolean exists() {
      boolean var1;
      if (!this.baseName.exists() && !this.backupName.exists()) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   public InputStream openRead() throws FileNotFoundException {
      this.restoreBackup();
      return new FileInputStream(this.baseName);
   }

   public OutputStream startWrite() throws IOException {
      if (this.baseName.exists()) {
         if (!this.backupName.exists()) {
            if (!this.baseName.renameTo(this.backupName)) {
               String var3 = String.valueOf(this.baseName);
               String var1 = String.valueOf(this.backupName);
               StringBuilder var2 = new StringBuilder(String.valueOf(var3).length() + 37 + String.valueOf(var1).length());
               var2.append("Couldn't rename file ");
               var2.append(var3);
               var2.append(" to backup file ");
               var2.append(var1);
               Log.w("AtomicFile", var2.toString());
            }
         } else {
            this.baseName.delete();
         }
      }

      AtomicFile.AtomicFileOutputStream var7;
      try {
         var7 = new AtomicFile.AtomicFileOutputStream(this.baseName);
      } catch (FileNotFoundException var5) {
         File var8 = this.baseName.getParentFile();
         if (var8 == null || !var8.mkdirs()) {
            String var11 = String.valueOf(this.baseName);
            StringBuilder var9 = new StringBuilder(String.valueOf(var11).length() + 16);
            var9.append("Couldn't create ");
            var9.append(var11);
            throw new IOException(var9.toString(), var5);
         }

         try {
            var7 = new AtomicFile.AtomicFileOutputStream(this.baseName);
         } catch (FileNotFoundException var4) {
            String var6 = String.valueOf(this.baseName);
            StringBuilder var10 = new StringBuilder(String.valueOf(var6).length() + 16);
            var10.append("Couldn't create ");
            var10.append(var6);
            throw new IOException(var10.toString(), var4);
         }
      }

      return var7;
   }

   private static final class AtomicFileOutputStream extends OutputStream {
      private boolean closed = false;
      private final FileOutputStream fileOutputStream;

      public AtomicFileOutputStream(File var1) throws FileNotFoundException {
         this.fileOutputStream = new FileOutputStream(var1);
      }

      @Override
      public void close() throws IOException {
         if (!this.closed) {
            this.closed = true;
            this.flush();

            try {
               this.fileOutputStream.getFD().sync();
            } catch (IOException var2) {
               Log.w("AtomicFile", "Failed to sync file descriptor:", var2);
            }

            this.fileOutputStream.close();
         }
      }

      @Override
      public void flush() throws IOException {
         this.fileOutputStream.flush();
      }

      @Override
      public void write(int var1) throws IOException {
         this.fileOutputStream.write(var1);
      }

      @Override
      public void write(byte[] var1) throws IOException {
         this.fileOutputStream.write(var1);
      }

      @Override
      public void write(byte[] var1, int var2, int var3) throws IOException {
         this.fileOutputStream.write(var1, var2, var3);
      }
   }
}
