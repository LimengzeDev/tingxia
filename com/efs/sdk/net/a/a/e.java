package com.efs.sdk.net.a.a;

import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.PipedInputStream;
import java.io.PipedOutputStream;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.zip.GZIPInputStream;

public final class e extends FilterOutputStream {
   private static final ExecutorService b = Executors.newCachedThreadPool();
   private final Future<Void> a;

   private e(OutputStream var1, Future<Void> var2) {
      super(var1);
      this.a = var2;
   }

   public static e a(OutputStream var0) {
      PipedInputStream var1 = new PipedInputStream();
      return new e(new PipedOutputStream(var1), b.submit(new e.a(var1, var0)));
   }

   private static <T> T a(Future<T> var0) {
      while (true) {
         try {
            return (T)var0.get();
         } catch (InterruptedException var2) {
         } catch (ExecutionException var3) {
            Throwable var4 = var3.getCause();
            d.a(var4, IOException.class);
            d.a(var4, Error.class);
            d.a(var4, RuntimeException.class);
            throw new RuntimeException(var4);
         }
      }
   }

   @Override
   public final void close() {
      try {
         super.close();
      } finally {
         try {
            a(this.a);
         } catch (IOException var6) {
         }
      }
   }

   static final class a implements Callable<Void> {
      private final InputStream a;
      private final OutputStream b;

      public a(InputStream var1, OutputStream var2) {
         this.a = var1;
         this.b = var2;
      }

      private Void a() {
         GZIPInputStream var2 = new GZIPInputStream(this.a);

         try {
            i.a(var2, this.b, new byte[1024]);
         } finally {
            var2.close();
            this.b.close();
         }

         return null;
      }
   }
}
