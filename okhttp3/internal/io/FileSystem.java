package okhttp3.internal.io

import java.io.File
import java.io.FileNotFoundException
import java.io.IOException
import okio.Okio
import okio.Sink
import okio.Source

interface FileSystem {
   @JvmStatic
   FileSystem.Companion Companion = new FileSystem.Companion(null);
   @JvmStatic
   FileSystem SYSTEM = new FileSystem.Companion.SystemFileSystem();

   @Throws(java/io/FileNotFoundException::class)
   public abstract fun appendingSink(file: File): Sink {
   }

   @Throws(java/io/IOException::class)
   public abstract fun delete(file: File) {
   }

   @Throws(java/io/IOException::class)
   public abstract fun deleteContents(directory: File) {
   }

   public abstract fun exists(file: File): Boolean {
   }

   @Throws(java/io/IOException::class)
   public abstract fun rename(from: File, to: File) {
   }

   @Throws(java/io/FileNotFoundException::class)
   public abstract fun sink(file: File): Sink {
   }

   public abstract fun size(file: File): Long {
   }

   @Throws(java/io/FileNotFoundException::class)
   public abstract fun source(file: File): Source {
   }

   companion object Companion private constructor() {
      @JvmStatic
      FileSystem.Companion $$INSTANCE;

      public final val SYSTEM: FileSystem


      private class SystemFileSystem : FileSystem {
         @Throws(java/io/FileNotFoundException::class)
         public override fun appendingSink(file: File): Sink {
            var var2: Sink;
            try {
               var2 = Okio.appendingSink(var1);
            } catch (FileNotFoundException var3) {
               var1.getParentFile().mkdirs();
               return Okio.appendingSink(var1);
            }

            return var2;
         }

         @Throws(java/io/IOException::class)
         public override fun delete(file: File) {
            if (!var1.delete() && var1.exists()) {
               var var2: StringBuilder = new StringBuilder();
               var2.append("failed to delete ");
               var2.append(var1);
               throw (new IOException(var2.toString())) as java.lang.Throwable;
            }
         }

         @Throws(java/io/IOException::class)
         public override fun deleteContents(directory: File) {
            var var4: Array<File> = var1.listFiles();
            if (var4 != null) {
               var var3: Int = var4.length;

               for (int var2 = 0; var2 < var3; var2++) {
                  var1 = var4[var2];
                  if (var1.isDirectory()) {
                     this.deleteContents(var1);
                  }

                  if (!var1.delete()) {
                     var var7: StringBuilder = new StringBuilder();
                     var7.append("failed to delete ");
                     var7.append(var1);
                     throw (new IOException(var7.toString())) as java.lang.Throwable;
                  }
               }
            } else {
               var var6: StringBuilder = new StringBuilder();
               var6.append("not a readable directory: ");
               var6.append(var1);
               throw (new IOException(var6.toString())) as java.lang.Throwable;
            }
         }

         public override fun exists(file: File): Boolean {
            return var1.exists();
         }

         @Throws(java/io/IOException::class)
         public override fun rename(from: File, to: File) {
            this.delete(var2);
            if (!var1.renameTo(var2)) {
               var var3: StringBuilder = new StringBuilder();
               var3.append("failed to rename ");
               var3.append(var1);
               var3.append(" to ");
               var3.append(var2);
               throw (new IOException(var3.toString())) as java.lang.Throwable;
            }
         }

         @Throws(java/io/FileNotFoundException::class)
         public override fun sink(file: File): Sink {
            var var2: Sink;
            try {
               var2 = Okio.sink$default(var1, false, 1, null);
            } catch (FileNotFoundException var3) {
               var1.getParentFile().mkdirs();
               return Okio.sink$default(var1, false, 1, null);
            }

            return var2;
         }

         public override fun size(file: File): Long {
            return var1.length();
         }

         @Throws(java/io/FileNotFoundException::class)
         public override fun source(file: File): Source {
            return Okio.source(var1);
         }

         public override fun toString(): String {
            return "FileSystem.SYSTEM";
         }
      }
   }
}
