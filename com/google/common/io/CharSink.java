package com.google.common.io;

import com.google.common.base.Preconditions;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.Writer;

@ElementTypesAreNonnullByDefault
public abstract class CharSink {
   protected CharSink() {
   }

   public Writer openBufferedStream() throws IOException {
      Writer var1 = this.openStream();
      BufferedWriter var2;
      if (var1 instanceof BufferedWriter) {
         var2 = (BufferedWriter)var1;
      } else {
         var2 = new BufferedWriter(var1);
      }

      return var2;
   }

   public abstract Writer openStream() throws IOException;

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void write(CharSequence var1) throws IOException {
      Preconditions.checkNotNull(var1);
      Closer var2 = Closer.create();

      try {
         Writer var3 = var2.register(this.openStream());
         var3.append(var1);
         var3.flush();
      } catch (Throwable var9) {
         Throwable var10 = var9;

         try {
            throw var2.rethrow(var10);
         } finally {
            var2.close();
         }
      }

      var2.close();
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public long writeFrom(Readable var1) throws IOException {
      Preconditions.checkNotNull(var1);
      Closer var4 = Closer.create();

      long var2;
      try {
         Writer var5 = var4.register(this.openStream());
         var2 = CharStreams.copy(var1, var5);
         var5.flush();
      } catch (Throwable var11) {
         Throwable var12 = var11;

         try {
            throw var4.rethrow(var12);
         } finally {
            var4.close();
         }
      }

      var4.close();
      return var2;
   }

   public void writeLines(Iterable<? extends CharSequence> var1) throws IOException {
      this.writeLines(var1, System.getProperty("line.separator"));
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void writeLines(Iterable<? extends CharSequence> var1, String var2) throws IOException {
      Preconditions.checkNotNull(var1);
      Preconditions.checkNotNull(var2);
      Closer var3 = Closer.create();

      label143: {
         Throwable var10000;
         label138: {
            Writer var4;
            try {
               var4 = var3.register(this.openBufferedStream());
               var25 = var1.iterator();
            } catch (Throwable var23) {
               var10000 = var23;
               boolean var10001 = false;
               break label138;
            }

            while (true) {
               try {
                  if (var25.hasNext()) {
                     var4.append((CharSequence)var25.next()).append(var2);
                     continue;
                  }
               } catch (Throwable var24) {
                  var10000 = var24;
                  boolean var27 = false;
                  break;
               }

               try {
                  var4.flush();
                  break label143;
               } catch (Throwable var22) {
                  var10000 = var22;
                  boolean var28 = false;
                  break;
               }
            }
         }

         Throwable var26 = var10000;

         try {
            throw var3.rethrow(var26);
         } finally {
            var3.close();
         }
      }

      var3.close();
   }
}
