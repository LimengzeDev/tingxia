package org.jaudiotagger.audio.asf.io;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

class CountingInputStream extends FilterInputStream {
   private long markPos = 0L;
   private long readCount = 0L;

   public CountingInputStream(InputStream var1) {
      super(var1);
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void bytesRead(long var1) {
      synchronized (this){} // $VF: monitorenter 
      if (var1 >= 0L) {
         try {
            this.readCount += var1;
         } finally {
            // $VF: monitorexit
         }
      }
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public long getReadCount() {
      synchronized (this){} // $VF: monitorenter 

      long var1;
      try {
         var1 = this.readCount;
      } finally {
         // $VF: monitorexit
      }

      return var1;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void mark(int var1) {
      synchronized (this){} // $VF: monitorenter 

      try {
         super.mark(var1);
         this.markPos = this.readCount;
      } finally {
         // $VF: monitorexit
      }
   }

   @Override
   public int read() throws IOException {
      int var1 = super.read();
      this.bytesRead(1L);
      return var1;
   }

   @Override
   public int read(byte[] var1, int var2, int var3) throws IOException {
      var2 = super.read(var1, var2, var3);
      this.bytesRead((long)var2);
      return var2;
   }

   @Override
   public void reset() throws IOException {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 0
      // 01: monitorenter
      // 02: aload 0
      // 03: invokespecial java/io/FilterInputStream.reset ()V
      // 06: aload 0
      // 07: monitorenter
      // 08: aload 0
      // 09: aload 0
      // 0a: getfield org/jaudiotagger/audio/asf/io/CountingInputStream.markPos J
      // 0d: putfield org/jaudiotagger/audio/asf/io/CountingInputStream.readCount J
      // 10: aload 0
      // 11: monitorexit
      // 12: aload 0
      // 13: monitorexit
      // 14: return
      // 15: astore 1
      // 16: aload 0
      // 17: monitorexit
      // 18: aload 1
      // 19: athrow
      // 1a: astore 1
      // 1b: aload 0
      // 1c: monitorexit
      // 1d: aload 1
      // 1e: athrow
   }

   @Override
   public long skip(long var1) throws IOException {
      var1 = super.skip(var1);
      this.bytesRead(var1);
      return var1;
   }
}
