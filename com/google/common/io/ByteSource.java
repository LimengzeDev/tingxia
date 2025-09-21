package com.google.common.io;

import com.google.common.base.Ascii;
import com.google.common.base.Optional;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.hash.Funnels;
import com.google.common.hash.HashCode;
import com.google.common.hash.HashFunction;
import com.google.common.hash.Hasher;
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.Reader;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;

@ElementTypesAreNonnullByDefault
public abstract class ByteSource {
   protected ByteSource() {
   }

   public static ByteSource concat(Iterable<? extends ByteSource> var0) {
      return new ByteSource.ConcatenatedByteSource(var0);
   }

   public static ByteSource concat(Iterator<? extends ByteSource> var0) {
      return concat(ImmutableList.copyOf(var0));
   }

   public static ByteSource concat(ByteSource... var0) {
      return concat(ImmutableList.copyOf(var0));
   }

   private long countBySkipping(InputStream var1) throws IOException {
      long var2 = 0L;

      while (true) {
         long var4 = ByteStreams.skipUpTo(var1, 2147483647L);
         if (var4 <= 0L) {
            return var2;
         }

         var2 += var4;
      }
   }

   public static ByteSource empty() {
      return ByteSource.EmptyByteSource.INSTANCE;
   }

   public static ByteSource wrap(byte[] var0) {
      return new ByteSource.ByteArrayByteSource(var0);
   }

   public CharSource asCharSource(Charset var1) {
      return new ByteSource.AsCharSource(this, var1);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public boolean contentEquals(ByteSource var1) throws IOException {
      Preconditions.checkNotNull(var1);
      byte[] var7 = ByteStreams.createBuffer();
      byte[] var6 = ByteStreams.createBuffer();
      Closer var4 = Closer.create();

      label144: {
         Throwable var10000;
         label139: {
            InputStream var5;
            try {
               var5 = var4.register(this.openStream());
               var28 = var4.register(var1.openStream());
            } catch (Throwable var27) {
               var10000 = var27;
               boolean var10001 = false;
               break label139;
            }

            while (true) {
               int var2;
               try {
                  var2 = ByteStreams.read(var5, var7, 0, var7.length);
                  if (var2 != ByteStreams.read(var28, var6, 0, var6.length) || !Arrays.equals(var7, var6)) {
                     break label144;
                  }
               } catch (Throwable var26) {
                  var10000 = var26;
                  boolean var30 = false;
                  break;
               }

               int var3;
               try {
                  var3 = var7.length;
               } catch (Throwable var25) {
                  var10000 = var25;
                  boolean var31 = false;
                  break;
               }

               if (var2 != var3) {
                  var4.close();
                  return true;
               }
            }
         }

         Throwable var29 = var10000;

         try {
            throw var4.rethrow(var29);
         } finally {
            var4.close();
         }
      }

      var4.close();
      return false;
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public long copyTo(ByteSink var1) throws IOException {
      Preconditions.checkNotNull(var1);
      Closer var4 = Closer.create();

      long var2;
      try {
         var2 = ByteStreams.copy(var4.register(this.openStream()), var4.register(var1.openStream()));
      } catch (Throwable var10) {
         Throwable var11 = var10;

         try {
            throw var4.rethrow(var11);
         } finally {
            var4.close();
         }
      }

      var4.close();
      return var2;
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public long copyTo(OutputStream var1) throws IOException {
      Preconditions.checkNotNull(var1);
      Closer var4 = Closer.create();

      long var2;
      try {
         var2 = ByteStreams.copy(var4.register(this.openStream()), var1);
      } catch (Throwable var10) {
         Throwable var11 = var10;

         try {
            throw var4.rethrow(var11);
         } finally {
            var4.close();
         }
      }

      var4.close();
      return var2;
   }

   public HashCode hash(HashFunction var1) throws IOException {
      Hasher var2 = var1.newHasher();
      this.copyTo(Funnels.asOutputStream(var2));
      return var2.hash();
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public boolean isEmpty() throws IOException {
      Optional var5 = this.sizeIfKnown();
      boolean var4 = var5.isPresent();
      boolean var3 = true;
      boolean var2 = true;
      if (var4) {
         if ((Long)var5.get() != 0L) {
            var2 = false;
         }

         return var2;
      } else {
         Closer var14 = Closer.create();

         int var1;
         try {
            var1 = var14.register(this.openStream()).read();
         } catch (Throwable var12) {
            Throwable var6 = var12;

            try {
               throw var14.rethrow(var6);
            } finally {
               var14.close();
            }
         }

         if (var1 == -1) {
            var2 = var3;
         } else {
            var2 = false;
         }

         var14.close();
         return var2;
      }
   }

   public InputStream openBufferedStream() throws IOException {
      InputStream var1 = this.openStream();
      BufferedInputStream var2;
      if (var1 instanceof BufferedInputStream) {
         var2 = (BufferedInputStream)var1;
      } else {
         var2 = new BufferedInputStream(var1);
      }

      return var2;
   }

   public abstract InputStream openStream() throws IOException;

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public <T> T read(ByteProcessor<T> var1) throws IOException {
      Preconditions.checkNotNull(var1);
      Closer var2 = Closer.create();

      try {
         var10 = ByteStreams.readBytes(var2.register(this.openStream()), var1);
      } catch (Throwable var8) {
         Throwable var9 = var8;

         try {
            throw var2.rethrow(var9);
         } finally {
            var2.close();
         }
      }

      var2.close();
      return (T)var10;
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public byte[] read() throws IOException {
      Closer var2 = Closer.create();

      byte[] var11;
      try {
         InputStream var10 = var2.register(this.openStream());
         Optional var3 = this.sizeIfKnown();
         if (var3.isPresent()) {
            var11 = ByteStreams.toByteArray(var10, (Long)var3.get());
         } else {
            var11 = ByteStreams.toByteArray(var10);
         }
      } catch (Throwable var9) {
         Throwable var1 = var9;

         try {
            throw var2.rethrow(var1);
         } finally {
            var2.close();
         }
      }

      var2.close();
      return var11;
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public long size() throws IOException {
      Optional var3 = this.sizeIfKnown();
      if (var3.isPresent()) {
         return (Long)var3.get();
      } else {
         Closer var22 = Closer.create();

         try {
            return this.countBySkipping(var22.register(this.openStream()));
         } catch (IOException var19) {
         } finally {
            var22.close();
         }

         Closer var23 = Closer.create();

         long var1;
         try {
            var1 = ByteStreams.exhaust(var23.register(this.openStream()));
         } catch (Throwable var18) {
            Throwable var4 = var18;

            try {
               throw var23.rethrow(var4);
            } finally {
               var23.close();
            }
         }

         var23.close();
         return var1;
      }
   }

   public Optional<Long> sizeIfKnown() {
      return Optional.absent();
   }

   public ByteSource slice(long var1, long var3) {
      return new ByteSource.SlicedByteSource(this, var1, var3);
   }

   class AsCharSource extends CharSource {
      final Charset charset;
      final ByteSource this$0;

      AsCharSource(ByteSource var1, Charset var2) {
         this.this$0 = var1;
         this.charset = Preconditions.checkNotNull(var2);
      }

      @Override
      public ByteSource asByteSource(Charset var1) {
         return var1.equals(this.charset) ? this.this$0 : super.asByteSource(var1);
      }

      @Override
      public Reader openStream() throws IOException {
         return new InputStreamReader(this.this$0.openStream(), this.charset);
      }

      @Override
      public String read() throws IOException {
         return new String(this.this$0.read(), this.charset);
      }

      @Override
      public String toString() {
         String var1 = this.this$0.toString();
         String var2 = String.valueOf(this.charset);
         StringBuilder var3 = new StringBuilder(String.valueOf(var1).length() + 15 + String.valueOf(var2).length());
         var3.append(var1);
         var3.append(".asCharSource(");
         var3.append(var2);
         var3.append(")");
         return var3.toString();
      }
   }

   private static class ByteArrayByteSource extends ByteSource {
      final byte[] bytes;
      final int length;
      final int offset;

      ByteArrayByteSource(byte[] var1) {
         this(var1, 0, var1.length);
      }

      ByteArrayByteSource(byte[] var1, int var2, int var3) {
         this.bytes = var1;
         this.offset = var2;
         this.length = var3;
      }

      @Override
      public long copyTo(OutputStream var1) throws IOException {
         var1.write(this.bytes, this.offset, this.length);
         return (long)this.length;
      }

      @Override
      public HashCode hash(HashFunction var1) throws IOException {
         return var1.hashBytes(this.bytes, this.offset, this.length);
      }

      @Override
      public boolean isEmpty() {
         boolean var1;
         if (this.length == 0) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      @Override
      public InputStream openBufferedStream() throws IOException {
         return this.openStream();
      }

      @Override
      public InputStream openStream() {
         return new ByteArrayInputStream(this.bytes, this.offset, this.length);
      }

      @ParametricNullness
      @Override
      public <T> T read(ByteProcessor<T> var1) throws IOException {
         var1.processBytes(this.bytes, this.offset, this.length);
         return (T)var1.getResult();
      }

      @Override
      public byte[] read() {
         byte[] var2 = this.bytes;
         int var1 = this.offset;
         return Arrays.copyOfRange(var2, var1, this.length + var1);
      }

      @Override
      public long size() {
         return (long)this.length;
      }

      @Override
      public Optional<Long> sizeIfKnown() {
         return Optional.of((long)this.length);
      }

      @Override
      public ByteSource slice(long var1, long var3) {
         boolean var8 = true;
         boolean var7;
         if (var1 >= 0L) {
            var7 = true;
         } else {
            var7 = false;
         }

         Preconditions.checkArgument(var7, "offset (%s) may not be negative", var1);
         if (var3 >= 0L) {
            var7 = var8;
         } else {
            var7 = false;
         }

         Preconditions.checkArgument(var7, "length (%s) may not be negative", var3);
         var1 = Math.min(var1, (long)this.length);
         var3 = Math.min(var3, (long)this.length - var1);
         int var5 = this.offset;
         int var6 = (int)var1;
         return new ByteSource.ByteArrayByteSource(this.bytes, var5 + var6, (int)var3);
      }

      @Override
      public String toString() {
         String var1 = Ascii.truncate(BaseEncoding.base16().encode(this.bytes, this.offset, this.length), 30, "...");
         StringBuilder var2 = new StringBuilder(String.valueOf(var1).length() + 17);
         var2.append("ByteSource.wrap(");
         var2.append(var1);
         var2.append(")");
         return var2.toString();
      }
   }

   private static final class ConcatenatedByteSource extends ByteSource {
      final Iterable<? extends ByteSource> sources;

      ConcatenatedByteSource(Iterable<? extends ByteSource> var1) {
         this.sources = Preconditions.checkNotNull(var1);
      }

      @Override
      public boolean isEmpty() throws IOException {
         Iterator var1 = this.sources.iterator();

         while (var1.hasNext()) {
            if (!((ByteSource)var1.next()).isEmpty()) {
               return false;
            }
         }

         return true;
      }

      @Override
      public InputStream openStream() throws IOException {
         return new MultiInputStream(this.sources.iterator());
      }

      @Override
      public long size() throws IOException {
         Iterator var5 = this.sources.iterator();
         long var1 = 0L;

         while (var5.hasNext()) {
            long var3 = var1 + ((ByteSource)var5.next()).size();
            var1 = var3;
            if (var3 < 0L) {
               return Long.MAX_VALUE;
            }
         }

         return var1;
      }

      @Override
      public Optional<Long> sizeIfKnown() {
         Iterable var5 = this.sources;
         if (!(var5 instanceof Collection)) {
            return Optional.absent();
         } else {
            Iterator var6 = var5.iterator();
            long var1 = 0L;

            while (var6.hasNext()) {
               Optional var7 = ((ByteSource)var6.next()).sizeIfKnown();
               if (!var7.isPresent()) {
                  return Optional.absent();
               }

               long var3 = var1 + (Long)var7.get();
               var1 = var3;
               if (var3 < 0L) {
                  return Optional.of(Long.MAX_VALUE);
               }
            }

            return Optional.of(var1);
         }
      }

      @Override
      public String toString() {
         String var1 = String.valueOf(this.sources);
         StringBuilder var2 = new StringBuilder(String.valueOf(var1).length() + 19);
         var2.append("ByteSource.concat(");
         var2.append(var1);
         var2.append(")");
         return var2.toString();
      }
   }

   private static final class EmptyByteSource extends ByteSource.ByteArrayByteSource {
      static final ByteSource.EmptyByteSource INSTANCE = new ByteSource.EmptyByteSource();

      EmptyByteSource() {
         super(new byte[0]);
      }

      @Override
      public CharSource asCharSource(Charset var1) {
         Preconditions.checkNotNull(var1);
         return CharSource.empty();
      }

      @Override
      public byte[] read() {
         return this.bytes;
      }

      @Override
      public String toString() {
         return "ByteSource.empty()";
      }
   }

   private final class SlicedByteSource extends ByteSource {
      final long length;
      final long offset;
      final ByteSource this$0;

      SlicedByteSource(ByteSource var1, long var2, long var4) {
         this.this$0 = var1;
         boolean var7 = true;
         boolean var6;
         if (var2 >= 0L) {
            var6 = true;
         } else {
            var6 = false;
         }

         Preconditions.checkArgument(var6, "offset (%s) may not be negative", var2);
         if (var4 >= 0L) {
            var6 = var7;
         } else {
            var6 = false;
         }

         Preconditions.checkArgument(var6, "length (%s) may not be negative", var4);
         this.offset = var2;
         this.length = var4;
      }

      // $VF: Could not inline inconsistent finally blocks
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      private InputStream sliceStream(InputStream var1) throws IOException {
         long var2 = this.offset;
         if (var2 > 0L) {
            try {
               var2 = ByteStreams.skipUpTo(var1, var2);
            } catch (Throwable var11) {
               Throwable var5 = var11;
               Closer var4 = Closer.create();
               var4.register(var1);

               try {
                  throw var4.rethrow(var5);
               } finally {
                  var4.close();
               }
            }

            if (var2 < this.offset) {
               var1.close();
               return new ByteArrayInputStream(new byte[0]);
            }
         }

         return ByteStreams.limit(var1, this.length);
      }

      @Override
      public boolean isEmpty() throws IOException {
         boolean var1;
         if (this.length != 0L && !super.isEmpty()) {
            var1 = false;
         } else {
            var1 = true;
         }

         return var1;
      }

      @Override
      public InputStream openBufferedStream() throws IOException {
         return this.sliceStream(this.this$0.openBufferedStream());
      }

      @Override
      public InputStream openStream() throws IOException {
         return this.sliceStream(this.this$0.openStream());
      }

      @Override
      public Optional<Long> sizeIfKnown() {
         Optional var5 = this.this$0.sizeIfKnown();
         if (var5.isPresent()) {
            long var3 = (Long)var5.get();
            long var1 = Math.min(this.offset, var3);
            return Optional.of(Math.min(this.length, var3 - var1));
         } else {
            return Optional.absent();
         }
      }

      @Override
      public ByteSource slice(long var1, long var3) {
         boolean var6 = true;
         boolean var5;
         if (var1 >= 0L) {
            var5 = true;
         } else {
            var5 = false;
         }

         Preconditions.checkArgument(var5, "offset (%s) may not be negative", var1);
         if (var3 >= 0L) {
            var5 = var6;
         } else {
            var5 = false;
         }

         Preconditions.checkArgument(var5, "length (%s) may not be negative", var3);
         long var7 = this.length - var1;
         ByteSource var9;
         if (var7 <= 0L) {
            var9 = ByteSource.empty();
         } else {
            var9 = this.this$0.slice(this.offset + var1, Math.min(var3, var7));
         }

         return var9;
      }

      @Override
      public String toString() {
         String var6 = this.this$0.toString();
         long var3 = this.offset;
         long var1 = this.length;
         StringBuilder var5 = new StringBuilder(String.valueOf(var6).length() + 50);
         var5.append(var6);
         var5.append(".slice(");
         var5.append(var3);
         var5.append(", ");
         var5.append(var1);
         var5.append(")");
         return var5.toString();
      }
   }
}
