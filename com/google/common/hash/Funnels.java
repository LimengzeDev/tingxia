package com.google.common.hash;

import com.google.common.base.Preconditions;
import java.io.OutputStream;
import java.io.Serializable;
import java.nio.charset.Charset;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
public final class Funnels {
   private Funnels() {
   }

   public static OutputStream asOutputStream(PrimitiveSink var0) {
      return new Funnels.SinkAsStream(var0);
   }

   public static Funnel<byte[]> byteArrayFunnel() {
      return Funnels.ByteArrayFunnel.INSTANCE;
   }

   public static Funnel<Integer> integerFunnel() {
      return Funnels.IntegerFunnel.INSTANCE;
   }

   public static Funnel<Long> longFunnel() {
      return Funnels.LongFunnel.INSTANCE;
   }

   public static <E> Funnel<Iterable<? extends E>> sequentialFunnel(Funnel<E> var0) {
      return new Funnels.SequentialFunnel<>(var0);
   }

   public static Funnel<CharSequence> stringFunnel(Charset var0) {
      return new Funnels.StringCharsetFunnel(var0);
   }

   public static Funnel<CharSequence> unencodedCharsFunnel() {
      return Funnels.UnencodedCharsFunnel.INSTANCE;
   }

   private static enum ByteArrayFunnel implements Funnel<byte[]> {
      INSTANCE;
      private static final Funnels.ByteArrayFunnel[] $VALUES = $values();

      public void funnel(byte[] var1, PrimitiveSink var2) {
         var2.putBytes(var1);
      }

      @Override
      public String toString() {
         return "Funnels.byteArrayFunnel()";
      }
   }

   private static enum IntegerFunnel implements Funnel<Integer> {
      INSTANCE;
      private static final Funnels.IntegerFunnel[] $VALUES = $values();

      public void funnel(Integer var1, PrimitiveSink var2) {
         var2.putInt(var1);
      }

      @Override
      public String toString() {
         return "Funnels.integerFunnel()";
      }
   }

   private static enum LongFunnel implements Funnel<Long> {
      INSTANCE;
      private static final Funnels.LongFunnel[] $VALUES = $values();

      public void funnel(Long var1, PrimitiveSink var2) {
         var2.putLong(var1);
      }

      @Override
      public String toString() {
         return "Funnels.longFunnel()";
      }
   }

   private static class SequentialFunnel<E> implements Funnel<Iterable<? extends E>>, Serializable {
      private final Funnel<E> elementFunnel;

      SequentialFunnel(Funnel<E> var1) {
         this.elementFunnel = Preconditions.checkNotNull(var1);
      }

      @Override
      public boolean equals(@CheckForNull Object var1) {
         if (var1 instanceof Funnels.SequentialFunnel) {
            var1 = var1;
            return this.elementFunnel.equals(var1.elementFunnel);
         } else {
            return false;
         }
      }

      public void funnel(Iterable<? extends E> var1, PrimitiveSink var2) {
         for (Object var4 : var1) {
            this.elementFunnel.funnel((E)var4, var2);
         }
      }

      @Override
      public int hashCode() {
         return Funnels.SequentialFunnel.class.hashCode() ^ this.elementFunnel.hashCode();
      }

      @Override
      public String toString() {
         String var2 = String.valueOf(this.elementFunnel);
         StringBuilder var1 = new StringBuilder(String.valueOf(var2).length() + 26);
         var1.append("Funnels.sequentialFunnel(");
         var1.append(var2);
         var1.append(")");
         return var1.toString();
      }
   }

   private static class SinkAsStream extends OutputStream {
      final PrimitiveSink sink;

      SinkAsStream(PrimitiveSink var1) {
         this.sink = Preconditions.checkNotNull(var1);
      }

      @Override
      public String toString() {
         String var2 = String.valueOf(this.sink);
         StringBuilder var1 = new StringBuilder(String.valueOf(var2).length() + 24);
         var1.append("Funnels.asOutputStream(");
         var1.append(var2);
         var1.append(")");
         return var1.toString();
      }

      @Override
      public void write(int var1) {
         this.sink.putByte((byte)var1);
      }

      @Override
      public void write(byte[] var1) {
         this.sink.putBytes(var1);
      }

      @Override
      public void write(byte[] var1, int var2, int var3) {
         this.sink.putBytes(var1, var2, var3);
      }
   }

   private static class StringCharsetFunnel implements Funnel<CharSequence>, Serializable {
      private final Charset charset;

      StringCharsetFunnel(Charset var1) {
         this.charset = Preconditions.checkNotNull(var1);
      }

      @Override
      public boolean equals(@CheckForNull Object var1) {
         if (var1 instanceof Funnels.StringCharsetFunnel) {
            var1 = var1;
            return this.charset.equals(var1.charset);
         } else {
            return false;
         }
      }

      public void funnel(CharSequence var1, PrimitiveSink var2) {
         var2.putString(var1, this.charset);
      }

      @Override
      public int hashCode() {
         return Funnels.StringCharsetFunnel.class.hashCode() ^ this.charset.hashCode();
      }

      @Override
      public String toString() {
         String var1 = this.charset.name();
         StringBuilder var2 = new StringBuilder(String.valueOf(var1).length() + 22);
         var2.append("Funnels.stringFunnel(");
         var2.append(var1);
         var2.append(")");
         return var2.toString();
      }

      Object writeReplace() {
         return new Funnels.StringCharsetFunnel.SerializedForm(this.charset);
      }

      private static class SerializedForm implements Serializable {
         private static final long serialVersionUID = 0L;
         private final String charsetCanonicalName;

         SerializedForm(Charset var1) {
            this.charsetCanonicalName = var1.name();
         }

         private Object readResolve() {
            return Funnels.stringFunnel(Charset.forName(this.charsetCanonicalName));
         }
      }
   }

   private static enum UnencodedCharsFunnel implements Funnel<CharSequence> {
      INSTANCE;
      private static final Funnels.UnencodedCharsFunnel[] $VALUES = $values();

      public void funnel(CharSequence var1, PrimitiveSink var2) {
         var2.putUnencodedChars(var1);
      }

      @Override
      public String toString() {
         return "Funnels.unencodedCharsFunnel()";
      }
   }
}
