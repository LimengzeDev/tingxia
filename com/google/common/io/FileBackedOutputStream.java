package com.google.common.io;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Objects;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
public final class FileBackedOutputStream extends OutputStream {
   @CheckForNull
   private File file;
   private final int fileThreshold;
   @CheckForNull
   private FileBackedOutputStream.MemoryOutput memory;
   private OutputStream out;
   @CheckForNull
   private final File parentDirectory;
   private final boolean resetOnFinalize;
   private final ByteSource source;

   public FileBackedOutputStream(int var1) {
      this(var1, false);
   }

   public FileBackedOutputStream(int var1, boolean var2) {
      this(var1, var2, null);
   }

   private FileBackedOutputStream(int var1, boolean var2, @CheckForNull File var3) {
      this.fileThreshold = var1;
      this.resetOnFinalize = var2;
      this.parentDirectory = var3;
      FileBackedOutputStream.MemoryOutput var4 = new FileBackedOutputStream.MemoryOutput();
      this.memory = var4;
      this.out = var4;
      if (var2) {
         this.source = new ByteSource(this) {
            final FileBackedOutputStream this$0;

            {
               this.this$0 = var1;
            }

            // $VF: Could not inline inconsistent finally blocks
            // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
            @Override
            protected void finalize() {
               try {
                  this.this$0.reset();
               } catch (Throwable var3) {
                  var3.printStackTrace(System.err);
                  return;
               }
            }

            @Override
            public InputStream openStream() throws IOException {
               return this.this$0.openInputStream();
            }
         };
      } else {
         this.source = new ByteSource(this) {
            final FileBackedOutputStream this$0;

            {
               this.this$0 = var1;
            }

            @Override
            public InputStream openStream() throws IOException {
               return this.this$0.openInputStream();
            }
         };
      }
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private InputStream openInputStream() throws IOException {
      synchronized (this){} // $VF: monitorenter 

      FileInputStream var1;
      try {
         if (this.file == null) {
            Objects.requireNonNull(this.memory);
            return new ByteArrayInputStream(this.memory.getBuffer(), 0, this.memory.getCount());
         }

         var1 = new FileInputStream(this.file);
      } finally {
         // $VF: monitorexit
      }

      return var1;
   }

   private void update(int var1) throws IOException {
      FileBackedOutputStream.MemoryOutput var2 = this.memory;
      if (var2 != null && var2.getCount() + var1 > this.fileThreshold) {
         File var5 = File.createTempFile("FileBackedOutputStream", null, this.parentDirectory);
         if (this.resetOnFinalize) {
            var5.deleteOnExit();
         }

         try {
            FileOutputStream var3 = new FileOutputStream(var5);
            var3.write(this.memory.getBuffer(), 0, this.memory.getCount());
            var3.flush();
            this.out = var3;
         } catch (IOException var4) {
            var5.delete();
            throw var4;
         }

         this.file = var5;
         this.memory = null;
      }
   }

   public ByteSource asByteSource() {
      return this.source;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void close() throws IOException {
      synchronized (this){} // $VF: monitorenter 

      try {
         this.out.close();
      } finally {
         // $VF: monitorexit
      }
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void flush() throws IOException {
      synchronized (this){} // $VF: monitorenter 

      try {
         this.out.flush();
      } finally {
         // $VF: monitorexit
      }
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @CheckForNull
   File getFile() {
      synchronized (this){} // $VF: monitorenter 

      File var1;
      try {
         var1 = this.file;
      } finally {
         // $VF: monitorexit
      }

      return var1;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void reset() throws IOException {
      synchronized (this){} // $VF: monitorenter 
      boolean var149 = false /* VF: Semaphore variable */;

      label769: {
         Throwable var10000;
         label773: {
            try {
               var149 = true;
               this.close();
               var149 = false;
            } finally {
               if (var149) {
                  label743: {
                     try {
                        if (this.memory == null) {
                           FileBackedOutputStream.MemoryOutput var3 = new FileBackedOutputStream.MemoryOutput();
                           this.memory = var3;
                           break label743;
                        }
                     } catch (Throwable var154) {
                        var10000 = var154;
                        boolean var10001 = false;
                        break label773;
                     }

                     try {
                        this.memory.reset();
                     } catch (Throwable var153) {
                        var10000 = var153;
                        boolean var174 = false;
                        break label773;
                     }
                  }

                  File var167;
                  try {
                     this.out = this.memory;
                     var167 = this.file;
                  } catch (Throwable var152) {
                     var10000 = var152;
                     boolean var175 = false;
                     break label773;
                  }

                  if (var167 != null) {
                     try {
                        this.file = null;
                        if (!var167.delete()) {
                           String var168 = String.valueOf(var167);
                           int var1 = String.valueOf(var168).length();
                           StringBuilder var4 = new StringBuilder(var1 + 18);
                           var4.append("Could not delete: ");
                           var4.append(var168);
                           IOException var2 = new IOException(var4.toString());
                           throw var2;
                        }
                     } catch (Throwable var151) {
                        var10000 = var151;
                        boolean var176 = false;
                        break label773;
                     }
                  }

                  try {
                     ;
                  } catch (Throwable var150) {
                     var10000 = var150;
                     boolean var177 = false;
                     break label773;
                  }
               }
            }

            FileBackedOutputStream.MemoryOutput var163;
            try {
               var163 = this.memory;
            } catch (Throwable var160) {
               var10000 = var160;
               boolean var178 = false;
               break label773;
            }

            if (var163 == null) {
               try {
                  var163 = new FileBackedOutputStream.MemoryOutput();
                  this.memory = var163;
               } catch (Throwable var159) {
                  var10000 = var159;
                  boolean var179 = false;
                  break label773;
               }
            } else {
               try {
                  var163.reset();
               } catch (Throwable var158) {
                  var10000 = var158;
                  boolean var180 = false;
                  break label773;
               }
            }

            File var169;
            try {
               this.out = this.memory;
               var169 = this.file;
            } catch (Throwable var157) {
               var10000 = var157;
               boolean var181 = false;
               break label773;
            }

            if (var169 == null) {
               break label769;
            }

            try {
               this.file = null;
               if (var169.delete()) {
                  break label769;
               }
            } catch (Throwable var156) {
               var10000 = var156;
               boolean var182 = false;
               break label773;
            }

            label747:
            try {
               String var170 = String.valueOf(var169);
               int var162 = String.valueOf(var170).length();
               StringBuilder var171 = new StringBuilder(var162 + 18);
               var171.append("Could not delete: ");
               var171.append(var170);
               IOException var166 = new IOException(var171.toString());
               throw var166;
            } catch (Throwable var155) {
               var10000 = var155;
               boolean var183 = false;
               break label747;
            }
         }

         Throwable var165 = var10000;
         // $VF: monitorexit
         throw var165;
      }

      // $VF: monitorexit
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void write(int var1) throws IOException {
      synchronized (this){} // $VF: monitorenter 

      try {
         this.update(1);
         this.out.write(var1);
      } finally {
         // $VF: monitorexit
      }
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void write(byte[] var1) throws IOException {
      synchronized (this){} // $VF: monitorenter 

      try {
         this.write(var1, 0, var1.length);
      } finally {
         // $VF: monitorexit
      }
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void write(byte[] var1, int var2, int var3) throws IOException {
      synchronized (this){} // $VF: monitorenter 

      try {
         this.update(var3);
         this.out.write(var1, var2, var3);
      } finally {
         // $VF: monitorexit
      }
   }

   private static class MemoryOutput extends ByteArrayOutputStream {
      private MemoryOutput() {
      }

      byte[] getBuffer() {
         return this.buf;
      }

      int getCount() {
         return this.count;
      }
   }
}
