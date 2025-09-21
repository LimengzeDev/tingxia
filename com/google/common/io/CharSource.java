package com.google.common.io;

import com.google.common.base.Ascii;
import com.google.common.base.Optional;
import com.google.common.base.Preconditions;
import com.google.common.base.Splitter;
import com.google.common.collect.AbstractIterator;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Lists;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.io.StringReader;
import java.io.Writer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
public abstract class CharSource {
   protected CharSource() {
   }

   public static CharSource concat(Iterable<? extends CharSource> var0) {
      return new CharSource.ConcatenatedCharSource(var0);
   }

   public static CharSource concat(Iterator<? extends CharSource> var0) {
      return concat(ImmutableList.copyOf(var0));
   }

   public static CharSource concat(CharSource... var0) {
      return concat(ImmutableList.copyOf(var0));
   }

   private long countBySkipping(Reader var1) throws IOException {
      long var2 = 0L;

      while (true) {
         long var4 = var1.skip(Long.MAX_VALUE);
         if (var4 == 0L) {
            return var2;
         }

         var2 += var4;
      }
   }

   public static CharSource empty() {
      return CharSource.EmptyCharSource.INSTANCE;
   }

   public static CharSource wrap(CharSequence var0) {
      Object var1;
      if (var0 instanceof String) {
         var1 = new CharSource.StringCharSource((String)var0);
      } else {
         var1 = new CharSource.CharSequenceCharSource(var0);
      }

      return (CharSource)var1;
   }

   public ByteSource asByteSource(Charset var1) {
      return new CharSource.AsByteSource(this, var1);
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public long copyTo(CharSink var1) throws IOException {
      Preconditions.checkNotNull(var1);
      Closer var4 = Closer.create();

      long var2;
      try {
         var2 = CharStreams.copy((Reader)var4.register(this.openStream()), (Writer)var4.register(var1.openStream()));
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
   public long copyTo(Appendable var1) throws IOException {
      Preconditions.checkNotNull(var1);
      Closer var4 = Closer.create();

      long var2;
      try {
         var2 = CharStreams.copy((Reader)var4.register(this.openStream()), var1);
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
   public boolean isEmpty() throws IOException {
      Optional var5 = this.lengthIfKnown();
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

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public long length() throws IOException {
      Optional var3 = this.lengthIfKnown();
      if (var3.isPresent()) {
         return (Long)var3.get();
      } else {
         Closer var11 = Closer.create();

         long var1;
         try {
            var1 = this.countBySkipping(var11.register(this.openStream()));
         } catch (Throwable var10) {
            Throwable var4 = var10;

            try {
               throw var11.rethrow(var4);
            } finally {
               var11.close();
            }
         }

         var11.close();
         return var1;
      }
   }

   public Optional<Long> lengthIfKnown() {
      return Optional.absent();
   }

   public BufferedReader openBufferedStream() throws IOException {
      Reader var1 = this.openStream();
      BufferedReader var2;
      if (var1 instanceof BufferedReader) {
         var2 = (BufferedReader)var1;
      } else {
         var2 = new BufferedReader(var1);
      }

      return var2;
   }

   public abstract Reader openStream() throws IOException;

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public String read() throws IOException {
      Closer var1 = Closer.create();

      String var9;
      try {
         var9 = CharStreams.toString((Reader)var1.register(this.openStream()));
      } catch (Throwable var8) {
         Throwable var2 = var8;

         try {
            throw var1.rethrow(var2);
         } finally {
            var1.close();
         }
      }

      var1.close();
      return var9;
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @CheckForNull
   public String readFirstLine() throws IOException {
      Closer var1 = Closer.create();

      String var9;
      try {
         var9 = var1.register(this.openBufferedStream()).readLine();
      } catch (Throwable var8) {
         Throwable var2 = var8;

         try {
            throw var1.rethrow(var2);
         } finally {
            var1.close();
         }
      }

      var1.close();
      return var9;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public ImmutableList<String> readLines() throws IOException {
      Closer var1 = Closer.create();

      ImmutableList var36;
      label159: {
         Throwable var10000;
         label154: {
            ArrayList var3;
            BufferedReader var4;
            try {
               var4 = var1.register(this.openBufferedStream());
               var3 = Lists.newArrayList();
            } catch (Throwable var34) {
               var10000 = var34;
               boolean var10001 = false;
               break label154;
            }

            while (true) {
               try {
                  var2 = var4.readLine();
               } catch (Throwable var32) {
                  var10000 = var32;
                  boolean var37 = false;
                  break;
               }

               if (var2 == null) {
                  try {
                     var36 = ImmutableList.copyOf(var3);
                     break label159;
                  } catch (Throwable var31) {
                     var10000 = var31;
                     boolean var39 = false;
                     break;
                  }
               }

               try {
                  var3.add(var2);
               } catch (Throwable var33) {
                  var10000 = var33;
                  boolean var38 = false;
                  break;
               }
            }
         }

         Throwable var35 = var10000;

         try {
            throw var1.rethrow(var35);
         } finally {
            var1.close();
         }
      }

      var1.close();
      return var36;
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @ParametricNullness
   public <T> T readLines(LineProcessor<T> var1) throws IOException {
      Preconditions.checkNotNull(var1);
      Closer var2 = Closer.create();

      try {
         var10 = CharStreams.readLines((Reader)var2.register(this.openStream()), var1);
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

   private final class AsByteSource extends ByteSource {
      final Charset charset;
      final CharSource this$0;

      AsByteSource(CharSource var1, Charset var2) {
         this.this$0 = var1;
         this.charset = Preconditions.checkNotNull(var2);
      }

      @Override
      public CharSource asCharSource(Charset var1) {
         return var1.equals(this.charset) ? this.this$0 : super.asCharSource(var1);
      }

      @Override
      public InputStream openStream() throws IOException {
         return new ReaderInputStream(this.this$0.openStream(), this.charset, 8192);
      }

      @Override
      public String toString() {
         String var2 = this.this$0.toString();
         String var1 = String.valueOf(this.charset);
         StringBuilder var3 = new StringBuilder(String.valueOf(var2).length() + 15 + String.valueOf(var1).length());
         var3.append(var2);
         var3.append(".asByteSource(");
         var3.append(var1);
         var3.append(")");
         return var3.toString();
      }
   }

   private static class CharSequenceCharSource extends CharSource {
      private static final Splitter LINE_SPLITTER = Splitter.onPattern("\r\n|\n|\r");
      protected final CharSequence seq;

      protected CharSequenceCharSource(CharSequence var1) {
         this.seq = Preconditions.checkNotNull(var1);
      }

      private Iterator<String> linesIterator() {
         return new AbstractIterator<String>(this) {
            Iterator<String> lines;
            final CharSource.CharSequenceCharSource this$0;

            {
               this.this$0 = var1;
               this.lines = CharSource.CharSequenceCharSource.LINE_SPLITTER.split(var1.seq).iterator();
            }

            @CheckForNull
            protected String computeNext() {
               if (this.lines.hasNext()) {
                  String var1 = this.lines.next();
                  if (this.lines.hasNext() || !var1.isEmpty()) {
                     return var1;
                  }
               }

               return this.endOfData();
            }
         };
      }

      @Override
      public boolean isEmpty() {
         boolean var1;
         if (this.seq.length() == 0) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      @Override
      public long length() {
         return (long)this.seq.length();
      }

      @Override
      public Optional<Long> lengthIfKnown() {
         return Optional.of((long)this.seq.length());
      }

      @Override
      public Reader openStream() {
         return new CharSequenceReader(this.seq);
      }

      @Override
      public String read() {
         return this.seq.toString();
      }

      @CheckForNull
      @Override
      public String readFirstLine() {
         Iterator var1 = this.linesIterator();
         String var2;
         if (var1.hasNext()) {
            var2 = (String)var1.next();
         } else {
            var2 = null;
         }

         return var2;
      }

      @Override
      public ImmutableList<String> readLines() {
         return ImmutableList.copyOf(this.linesIterator());
      }

      @ParametricNullness
      @Override
      public <T> T readLines(LineProcessor<T> var1) throws IOException {
         Iterator var2 = this.linesIterator();

         while (var2.hasNext() && var1.processLine((String)var2.next())) {
         }

         return (T)var1.getResult();
      }

      @Override
      public String toString() {
         String var2 = Ascii.truncate(this.seq, 30, "...");
         StringBuilder var1 = new StringBuilder(String.valueOf(var2).length() + 17);
         var1.append("CharSource.wrap(");
         var1.append(var2);
         var1.append(")");
         return var1.toString();
      }
   }

   private static final class ConcatenatedCharSource extends CharSource {
      private final Iterable<? extends CharSource> sources;

      ConcatenatedCharSource(Iterable<? extends CharSource> var1) {
         this.sources = Preconditions.checkNotNull(var1);
      }

      @Override
      public boolean isEmpty() throws IOException {
         Iterator var1 = this.sources.iterator();

         while (var1.hasNext()) {
            if (!((CharSource)var1.next()).isEmpty()) {
               return false;
            }
         }

         return true;
      }

      @Override
      public long length() throws IOException {
         Iterator var3 = this.sources.iterator();
         long var1 = 0L;

         while (var3.hasNext()) {
            var1 += ((CharSource)var3.next()).length();
         }

         return var1;
      }

      @Override
      public Optional<Long> lengthIfKnown() {
         Iterator var4 = this.sources.iterator();
         long var1 = 0L;

         while (var4.hasNext()) {
            Optional var3 = ((CharSource)var4.next()).lengthIfKnown();
            if (!var3.isPresent()) {
               return Optional.absent();
            }

            var1 += var3.get();
         }

         return Optional.of(var1);
      }

      @Override
      public Reader openStream() throws IOException {
         return new MultiReader(this.sources.iterator());
      }

      @Override
      public String toString() {
         String var2 = String.valueOf(this.sources);
         StringBuilder var1 = new StringBuilder(String.valueOf(var2).length() + 19);
         var1.append("CharSource.concat(");
         var1.append(var2);
         var1.append(")");
         return var1.toString();
      }
   }

   private static final class EmptyCharSource extends CharSource.StringCharSource {
      private static final CharSource.EmptyCharSource INSTANCE = new CharSource.EmptyCharSource();

      private EmptyCharSource() {
         super("");
      }

      @Override
      public String toString() {
         return "CharSource.empty()";
      }
   }

   private static class StringCharSource extends CharSource.CharSequenceCharSource {
      protected StringCharSource(String var1) {
         super(var1);
      }

      // $VF: Could not inline inconsistent finally blocks
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      @Override
      public long copyTo(CharSink var1) throws IOException {
         Preconditions.checkNotNull(var1);
         Closer var5 = Closer.create();

         int var2;
         try {
            var5.register(var1.openStream()).write((String)this.seq);
            var2 = this.seq.length();
         } catch (Throwable var11) {
            Throwable var12 = var11;

            try {
               throw var5.rethrow(var12);
            } finally {
               var5.close();
            }
         }

         long var3 = (long)var2;
         var5.close();
         return var3;
      }

      @Override
      public long copyTo(Appendable var1) throws IOException {
         var1.append(this.seq);
         return (long)this.seq.length();
      }

      @Override
      public Reader openStream() {
         return new StringReader((String)this.seq);
      }
   }
}
