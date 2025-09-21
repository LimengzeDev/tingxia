package com.google.common.io;

import com.google.common.base.Ascii;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.google.common.math.IntMath;
import com.google.errorprone.annotations.concurrent.LazyInit;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.Reader;
import java.io.Writer;
import java.math.RoundingMode;
import java.util.Arrays;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
public abstract class BaseEncoding {
   private static final BaseEncoding BASE16 = new BaseEncoding.Base16Encoding("base16()", "0123456789ABCDEF");
   private static final BaseEncoding BASE32;
   private static final BaseEncoding BASE32_HEX;
   private static final BaseEncoding BASE64;
   private static final BaseEncoding BASE64_URL;

   static {
      Character var0 = '=';
      BASE64 = new BaseEncoding.Base64Encoding("base64()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/", var0);
      BASE64_URL = new BaseEncoding.Base64Encoding("base64Url()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_", var0);
      BASE32 = new BaseEncoding.StandardBaseEncoding("base32()", "ABCDEFGHIJKLMNOPQRSTUVWXYZ234567", var0);
      BASE32_HEX = new BaseEncoding.StandardBaseEncoding("base32Hex()", "0123456789ABCDEFGHIJKLMNOPQRSTUV", var0);
   }

   BaseEncoding() {
   }

   public static BaseEncoding base16() {
      return BASE16;
   }

   public static BaseEncoding base32() {
      return BASE32;
   }

   public static BaseEncoding base32Hex() {
      return BASE32_HEX;
   }

   public static BaseEncoding base64() {
      return BASE64;
   }

   public static BaseEncoding base64Url() {
      return BASE64_URL;
   }

   private static byte[] extract(byte[] var0, int var1) {
      if (var1 == var0.length) {
         return var0;
      } else {
         byte[] var2 = new byte[var1];
         System.arraycopy(var0, 0, var2, 0, var1);
         return var2;
      }
   }

   static Reader ignoringReader(Reader var0, String var1) {
      Preconditions.checkNotNull(var0);
      Preconditions.checkNotNull(var1);
      return new Reader(var0, var1) {
         final Reader val$delegate;
         final String val$toIgnore;

         {
            this.val$delegate = var1;
            this.val$toIgnore = var2;
         }

         @Override
         public void close() throws IOException {
            this.val$delegate.close();
         }

         @Override
         public int read() throws IOException {
            int var1;
            do {
               var1 = this.val$delegate.read();
            } while (var1 != -1 && this.val$toIgnore.indexOf((char)var1) >= 0);

            return var1;
         }

         @Override
         public int read(char[] var1, int var2, int var3) throws IOException {
            throw new UnsupportedOperationException();
         }
      };
   }

   static Appendable separatingAppendable(Appendable var0, String var1, int var2) {
      Preconditions.checkNotNull(var0);
      Preconditions.checkNotNull(var1);
      boolean var3;
      if (var2 > 0) {
         var3 = true;
      } else {
         var3 = false;
      }

      Preconditions.checkArgument(var3);
      return new Appendable(var2, var0, var1) {
         int charsUntilSeparator;
         final int val$afterEveryChars;
         final Appendable val$delegate;
         final String val$separator;

         {
            this.val$afterEveryChars = var1;
            this.val$delegate = var2;
            this.val$separator = var3;
            this.charsUntilSeparator = var1;
         }

         @Override
         public Appendable append(char var1) throws IOException {
            if (this.charsUntilSeparator == 0) {
               this.val$delegate.append(this.val$separator);
               this.charsUntilSeparator = this.val$afterEveryChars;
            }

            this.val$delegate.append(var1);
            this.charsUntilSeparator--;
            return this;
         }

         @Override
         public Appendable append(@CheckForNull CharSequence var1) {
            throw new UnsupportedOperationException();
         }

         @Override
         public Appendable append(@CheckForNull CharSequence var1, int var2, int var3) {
            throw new UnsupportedOperationException();
         }
      };
   }

   static Writer separatingWriter(Writer var0, String var1, int var2) {
      return new Writer(separatingAppendable(var0, var1, var2), var0) {
         final Writer val$delegate;
         final Appendable val$separatingAppendable;

         {
            this.val$separatingAppendable = var1;
            this.val$delegate = var2;
         }

         @Override
         public void close() throws IOException {
            this.val$delegate.close();
         }

         @Override
         public void flush() throws IOException {
            this.val$delegate.flush();
         }

         @Override
         public void write(int var1) throws IOException {
            this.val$separatingAppendable.append((char)var1);
         }

         @Override
         public void write(char[] var1, int var2, int var3) throws IOException {
            throw new UnsupportedOperationException();
         }
      };
   }

   public abstract boolean canDecode(CharSequence var1);

   public final byte[] decode(CharSequence var1) {
      try {
         return this.decodeChecked(var1);
      } catch (BaseEncoding.DecodingException var2) {
         throw new IllegalArgumentException(var2);
      }
   }

   final byte[] decodeChecked(CharSequence var1) throws BaseEncoding.DecodingException {
      var1 = this.trimTrailingPadding(var1);
      byte[] var2 = new byte[this.maxDecodedSize(var1.length())];
      return extract(var2, this.decodeTo(var2, var1));
   }

   abstract int decodeTo(byte[] var1, CharSequence var2) throws BaseEncoding.DecodingException;

   public final ByteSource decodingSource(CharSource var1) {
      Preconditions.checkNotNull(var1);
      return new ByteSource(this, var1) {
         final BaseEncoding this$0;
         final CharSource val$encodedSource;

         {
            this.this$0 = var1;
            this.val$encodedSource = var2;
         }

         @Override
         public InputStream openStream() throws IOException {
            return this.this$0.decodingStream(this.val$encodedSource.openStream());
         }
      };
   }

   public abstract InputStream decodingStream(Reader var1);

   public String encode(byte[] var1) {
      return this.encode(var1, 0, var1.length);
   }

   public final String encode(byte[] var1, int var2, int var3) {
      Preconditions.checkPositionIndexes(var2, var2 + var3, var1.length);
      StringBuilder var4 = new StringBuilder(this.maxEncodedSize(var3));

      try {
         this.encodeTo(var4, var1, var2, var3);
      } catch (IOException var5) {
         throw new AssertionError(var5);
      }

      return var4.toString();
   }

   abstract void encodeTo(Appendable var1, byte[] var2, int var3, int var4) throws IOException;

   public final ByteSink encodingSink(CharSink var1) {
      Preconditions.checkNotNull(var1);
      return new ByteSink(this, var1) {
         final BaseEncoding this$0;
         final CharSink val$encodedSink;

         {
            this.this$0 = var1;
            this.val$encodedSink = var2;
         }

         @Override
         public OutputStream openStream() throws IOException {
            return this.this$0.encodingStream(this.val$encodedSink.openStream());
         }
      };
   }

   public abstract OutputStream encodingStream(Writer var1);

   public abstract BaseEncoding lowerCase();

   abstract int maxDecodedSize(int var1);

   abstract int maxEncodedSize(int var1);

   public abstract BaseEncoding omitPadding();

   CharSequence trimTrailingPadding(CharSequence var1) {
      return Preconditions.checkNotNull(var1);
   }

   public abstract BaseEncoding upperCase();

   public abstract BaseEncoding withPadChar(char var1);

   public abstract BaseEncoding withSeparator(String var1, int var2);

   private static final class Alphabet {
      final int bitsPerChar;
      final int bytesPerChunk;
      private final char[] chars;
      final int charsPerChunk;
      private final byte[] decodabet;
      final int mask;
      private final String name;
      private final boolean[] validPadding;

      Alphabet(String var1, char[] var2) {
         this.name = Preconditions.checkNotNull(var1);
         this.chars = Preconditions.checkNotNull(var2);

         int var5;
         try {
            var5 = IntMath.log2(var2.length, RoundingMode.UNNECESSARY);
            this.bitsPerChar = var5;
         } catch (ArithmeticException var8) {
            int var4 = var2.length;
            StringBuilder var14 = new StringBuilder(35);
            var14.append("Illegal alphabet length ");
            var14.append(var4);
            throw new IllegalArgumentException(var14.toString(), var8);
         }

         int var15 = Math.min(8, Integer.lowestOneBit(var5));

         try {
            this.charsPerChunk = 8 / var15;
            this.bytesPerChunk = var5 / var15;
         } catch (ArithmeticException var9) {
            var1 = new String(var2);
            if (var1.length() != 0) {
               var1 = "Illegal alphabet ".concat(var1);
            } else {
               var1 = new String("Illegal alphabet ");
            }

            throw new IllegalArgumentException(var1, var9);
         }

         this.mask = var2.length - 1;
         byte[] var12 = new byte[128];
         Arrays.fill(var12, (byte)-1);
         byte var18 = 0;

         for (int var16 = 0; var16 < var2.length; var16++) {
            char var3 = var2[var16];
            boolean var6;
            if (var3 < 128) {
               var6 = true;
            } else {
               var6 = false;
            }

            Preconditions.checkArgument(var6, "Non-ASCII character: %s", var3);
            if (var12[var3] == -1) {
               var6 = true;
            } else {
               var6 = false;
            }

            Preconditions.checkArgument(var6, "Duplicate character: %s", var3);
            var12[var3] = (byte)var16;
         }

         this.decodabet = var12;
         boolean[] var13 = new boolean[this.charsPerChunk];

         for (int var17 = var18; var17 < this.bytesPerChunk; var17++) {
            var13[IntMath.divide(var17 * 8, this.bitsPerChar, RoundingMode.CEILING)] = true;
         }

         this.validPadding = var13;
      }

      private boolean hasLowerCase() {
         char[] var3 = this.chars;
         int var2 = var3.length;

         for (int var1 = 0; var1 < var2; var1++) {
            if (Ascii.isLowerCase(var3[var1])) {
               return true;
            }
         }

         return false;
      }

      private boolean hasUpperCase() {
         char[] var3 = this.chars;
         int var2 = var3.length;

         for (int var1 = 0; var1 < var2; var1++) {
            if (Ascii.isUpperCase(var3[var1])) {
               return true;
            }
         }

         return false;
      }

      boolean canDecode(char var1) {
         boolean var2;
         if (var1 <= 127 && this.decodabet[var1] != -1) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      }

      int decode(char var1) throws BaseEncoding.DecodingException {
         if (var1 > 127) {
            String var6 = String.valueOf(Integer.toHexString(var1));
            if (var6.length() != 0) {
               var6 = "Unrecognized character: 0x".concat(var6);
            } else {
               var6 = new String("Unrecognized character: 0x");
            }

            throw new BaseEncoding.DecodingException(var6);
         } else {
            byte var2 = this.decodabet[var1];
            if (var2 == -1) {
               if (var1 > ' ' && var1 != 127) {
                  StringBuilder var5 = new StringBuilder(25);
                  var5.append("Unrecognized character: ");
                  var5.append(var1);
                  throw new BaseEncoding.DecodingException(var5.toString());
               } else {
                  String var3 = String.valueOf(Integer.toHexString(var1));
                  if (var3.length() != 0) {
                     var3 = "Unrecognized character: 0x".concat(var3);
                  } else {
                     var3 = new String("Unrecognized character: 0x");
                  }

                  throw new BaseEncoding.DecodingException(var3);
               }
            } else {
               return var2;
            }
         }
      }

      char encode(int var1) {
         return this.chars[var1];
      }

      @Override
      public boolean equals(@CheckForNull Object var1) {
         if (var1 instanceof BaseEncoding.Alphabet) {
            var1 = var1;
            return Arrays.equals(this.chars, var1.chars);
         } else {
            return false;
         }
      }

      @Override
      public int hashCode() {
         return Arrays.hashCode(this.chars);
      }

      boolean isValidPaddingStartPosition(int var1) {
         return this.validPadding[var1 % this.charsPerChunk];
      }

      BaseEncoding.Alphabet lowerCase() {
         if (!this.hasUpperCase()) {
            return this;
         } else {
            Preconditions.checkState(this.hasLowerCase() ^ true, "Cannot call lowerCase() on a mixed-case alphabet");
            char[] var2 = new char[this.chars.length];
            int var1 = 0;

            while (true) {
               char[] var3 = this.chars;
               if (var1 >= var3.length) {
                  return new BaseEncoding.Alphabet(String.valueOf(this.name).concat(".lowerCase()"), var2);
               }

               var2[var1] = Ascii.toLowerCase(var3[var1]);
               var1++;
            }
         }
      }

      public boolean matches(char var1) {
         byte[] var3 = this.decodabet;
         boolean var2;
         if (var1 < var3.length && var3[var1] != -1) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      }

      @Override
      public String toString() {
         return this.name;
      }

      BaseEncoding.Alphabet upperCase() {
         if (!this.hasLowerCase()) {
            return this;
         } else {
            Preconditions.checkState(this.hasUpperCase() ^ true, "Cannot call upperCase() on a mixed-case alphabet");
            char[] var3 = new char[this.chars.length];
            int var1 = 0;

            while (true) {
               char[] var2 = this.chars;
               if (var1 >= var2.length) {
                  return new BaseEncoding.Alphabet(String.valueOf(this.name).concat(".upperCase()"), var3);
               }

               var3[var1] = Ascii.toUpperCase(var2[var1]);
               var1++;
            }
         }
      }
   }

   static final class Base16Encoding extends BaseEncoding.StandardBaseEncoding {
      final char[] encoding = new char[512];

      private Base16Encoding(BaseEncoding.Alphabet var1) {
         super(var1, null);
         int var3 = var1.chars.length;
         int var2 = 0;
         boolean var4;
         if (var3 == 16) {
            var4 = true;
         } else {
            var4 = false;
         }

         Preconditions.checkArgument(var4);

         while (var2 < 256) {
            this.encoding[var2] = var1.encode(var2 >>> 4);
            this.encoding[var2 | 256] = var1.encode(var2 & 15);
            var2++;
         }
      }

      Base16Encoding(String var1, String var2) {
         this(new BaseEncoding.Alphabet(var1, var2.toCharArray()));
      }

      @Override
      int decodeTo(byte[] var1, CharSequence var2) throws BaseEncoding.DecodingException {
         Preconditions.checkNotNull(var1);
         if (var2.length() % 2 == 1) {
            int var6 = var2.length();
            StringBuilder var5 = new StringBuilder(32);
            var5.append("Invalid input length ");
            var5.append(var6);
            throw new BaseEncoding.DecodingException(var5.toString());
         } else {
            byte var4 = 0;

            int var3;
            for (var3 = 0; var4 < var2.length(); var3++) {
               var1[var3] = (byte)(this.alphabet.decode(var2.charAt(var4)) << 4 | this.alphabet.decode(var2.charAt(var4 + 1)));
               var4 += 2;
            }

            return var3;
         }
      }

      @Override
      void encodeTo(Appendable var1, byte[] var2, int var3, int var4) throws IOException {
         Preconditions.checkNotNull(var1);
         Preconditions.checkPositionIndexes(var3, var3 + var4, var2.length);

         for (int var5 = 0; var5 < var4; var5++) {
            int var6 = var2[var3 + var5] & 255;
            var1.append(this.encoding[var6]);
            var1.append(this.encoding[var6 | 256]);
         }
      }

      @Override
      BaseEncoding newInstance(BaseEncoding.Alphabet var1, @CheckForNull Character var2) {
         return new BaseEncoding.Base16Encoding(var1);
      }
   }

   static final class Base64Encoding extends BaseEncoding.StandardBaseEncoding {
      private Base64Encoding(BaseEncoding.Alphabet var1, @CheckForNull Character var2) {
         super(var1, var2);
         boolean var3;
         if (var1.chars.length == 64) {
            var3 = true;
         } else {
            var3 = false;
         }

         Preconditions.checkArgument(var3);
      }

      Base64Encoding(String var1, String var2, @CheckForNull Character var3) {
         this(new BaseEncoding.Alphabet(var1, var2.toCharArray()), var3);
      }

      @Override
      int decodeTo(byte[] var1, CharSequence var2) throws BaseEncoding.DecodingException {
         Preconditions.checkNotNull(var1);
         var2 = this.trimTrailingPadding(var2);
         if (!this.alphabet.isValidPaddingStartPosition(var2.length())) {
            int var12 = var2.length();
            StringBuilder var9 = new StringBuilder(32);
            var9.append("Invalid input length ");
            var9.append(var12);
            throw new BaseEncoding.DecodingException(var9.toString());
         } else {
            int var4 = 0;
            int var3 = 0;

            while (var4 < var2.length()) {
               BaseEncoding.Alphabet var8 = this.alphabet;
               int var6 = var4 + 1;
               var4 = var8.decode(var2.charAt(var4));
               var8 = this.alphabet;
               int var5 = var6 + 1;
               int var7 = var4 << 18 | var8.decode(var2.charAt(var6)) << 12;
               var6 = var3 + 1;
               var1[var3] = (byte)(var7 >>> 16);
               var4 = var6;
               var3 = var5;
               if (var5 < var2.length()) {
                  var8 = this.alphabet;
                  var4 = var5 + 1;
                  var7 |= var8.decode(var2.charAt(var5)) << 6;
                  var3 = var6 + 1;
                  var1[var6] = (byte)(var7 >>> 8 & 0xFF);
                  if (var4 >= var2.length()) {
                     continue;
                  }

                  var8 = this.alphabet;
                  var5 = var4 + 1;
                  var6 = var8.decode(var2.charAt(var4));
                  var4 = var3 + 1;
                  var1[var3] = (byte)((var7 | var6) & 0xFF);
                  var3 = var5;
               }

               var4 = var3;
               var3 = var4;
            }

            return var3;
         }
      }

      @Override
      void encodeTo(Appendable var1, byte[] var2, int var3, int var4) throws IOException {
         Preconditions.checkNotNull(var1);
         int var5 = var3 + var4;
         Preconditions.checkPositionIndexes(var3, var5, var2.length);

         while (var4 >= 3) {
            int var6 = var3 + 1;
            byte var7 = var2[var3];
            var3 = var6 + 1;
            var6 = (var7 & 255) << 16 | (var2[var6] & 255) << 8 | var2[var3] & 255;
            var1.append(this.alphabet.encode(var6 >>> 18));
            var1.append(this.alphabet.encode(var6 >>> 12 & 63));
            var1.append(this.alphabet.encode(var6 >>> 6 & 63));
            var1.append(this.alphabet.encode(var6 & 63));
            var4 -= 3;
            var3++;
         }

         if (var3 < var5) {
            this.encodeChunkTo(var1, var2, var3, var5 - var3);
         }
      }

      @Override
      BaseEncoding newInstance(BaseEncoding.Alphabet var1, @CheckForNull Character var2) {
         return new BaseEncoding.Base64Encoding(var1, var2);
      }
   }

   public static final class DecodingException extends IOException {
      DecodingException(String var1) {
         super(var1);
      }

      DecodingException(Throwable var1) {
         super(var1);
      }
   }

   static final class SeparatedBaseEncoding extends BaseEncoding {
      private final int afterEveryChars;
      private final BaseEncoding delegate;
      private final String separator;

      SeparatedBaseEncoding(BaseEncoding var1, String var2, int var3) {
         this.delegate = Preconditions.checkNotNull(var1);
         this.separator = Preconditions.checkNotNull(var2);
         this.afterEveryChars = var3;
         boolean var4;
         if (var3 > 0) {
            var4 = true;
         } else {
            var4 = false;
         }

         Preconditions.checkArgument(var4, "Cannot add a separator after every %s chars", var3);
      }

      @Override
      public boolean canDecode(CharSequence var1) {
         StringBuilder var4 = new StringBuilder();

         for (int var3 = 0; var3 < var1.length(); var3++) {
            char var2 = var1.charAt(var3);
            if (this.separator.indexOf(var2) < 0) {
               var4.append(var2);
            }
         }

         return this.delegate.canDecode(var4);
      }

      @Override
      int decodeTo(byte[] var1, CharSequence var2) throws BaseEncoding.DecodingException {
         StringBuilder var5 = new StringBuilder(var2.length());

         for (int var4 = 0; var4 < var2.length(); var4++) {
            char var3 = var2.charAt(var4);
            if (this.separator.indexOf(var3) < 0) {
               var5.append(var3);
            }
         }

         return this.delegate.decodeTo(var1, var5);
      }

      @Override
      public InputStream decodingStream(Reader var1) {
         return this.delegate.decodingStream(ignoringReader(var1, this.separator));
      }

      @Override
      void encodeTo(Appendable var1, byte[] var2, int var3, int var4) throws IOException {
         this.delegate.encodeTo(separatingAppendable(var1, this.separator, this.afterEveryChars), var2, var3, var4);
      }

      @Override
      public OutputStream encodingStream(Writer var1) {
         return this.delegate.encodingStream(separatingWriter(var1, this.separator, this.afterEveryChars));
      }

      @Override
      public BaseEncoding lowerCase() {
         return this.delegate.lowerCase().withSeparator(this.separator, this.afterEveryChars);
      }

      @Override
      int maxDecodedSize(int var1) {
         return this.delegate.maxDecodedSize(var1);
      }

      @Override
      int maxEncodedSize(int var1) {
         var1 = this.delegate.maxEncodedSize(var1);
         return var1 + this.separator.length() * IntMath.divide(Math.max(0, var1 - 1), this.afterEveryChars, RoundingMode.FLOOR);
      }

      @Override
      public BaseEncoding omitPadding() {
         return this.delegate.omitPadding().withSeparator(this.separator, this.afterEveryChars);
      }

      @Override
      public String toString() {
         String var2 = String.valueOf(this.delegate);
         String var4 = this.separator;
         int var1 = this.afterEveryChars;
         StringBuilder var3 = new StringBuilder(String.valueOf(var2).length() + 31 + String.valueOf(var4).length());
         var3.append(var2);
         var3.append(".withSeparator(\"");
         var3.append(var4);
         var3.append("\", ");
         var3.append(var1);
         var3.append(")");
         return var3.toString();
      }

      @Override
      CharSequence trimTrailingPadding(CharSequence var1) {
         return this.delegate.trimTrailingPadding(var1);
      }

      @Override
      public BaseEncoding upperCase() {
         return this.delegate.upperCase().withSeparator(this.separator, this.afterEveryChars);
      }

      @Override
      public BaseEncoding withPadChar(char var1) {
         return this.delegate.withPadChar(var1).withSeparator(this.separator, this.afterEveryChars);
      }

      @Override
      public BaseEncoding withSeparator(String var1, int var2) {
         throw new UnsupportedOperationException("Already have a separator");
      }
   }

   static class StandardBaseEncoding extends BaseEncoding {
      final BaseEncoding.Alphabet alphabet;
      @LazyInit
      @CheckForNull
      private transient BaseEncoding lowerCase;
      @CheckForNull
      final Character paddingChar;
      @LazyInit
      @CheckForNull
      private transient BaseEncoding upperCase;

      StandardBaseEncoding(BaseEncoding.Alphabet var1, @CheckForNull Character var2) {
         this.alphabet = Preconditions.checkNotNull(var1);
         boolean var3;
         if (var2 != null && var1.matches(var2)) {
            var3 = false;
         } else {
            var3 = true;
         }

         Preconditions.checkArgument(var3, "Padding character %s was already in alphabet", var2);
         this.paddingChar = var2;
      }

      StandardBaseEncoding(String var1, String var2, @CheckForNull Character var3) {
         this(new BaseEncoding.Alphabet(var1, var2.toCharArray()), var3);
      }

      @Override
      public boolean canDecode(CharSequence var1) {
         Preconditions.checkNotNull(var1);
         var1 = this.trimTrailingPadding(var1);
         if (!this.alphabet.isValidPaddingStartPosition(var1.length())) {
            return false;
         } else {
            for (int var2 = 0; var2 < var1.length(); var2++) {
               if (!this.alphabet.canDecode(var1.charAt(var2))) {
                  return false;
               }
            }

            return true;
         }
      }

      @Override
      int decodeTo(byte[] var1, CharSequence var2) throws BaseEncoding.DecodingException {
         Preconditions.checkNotNull(var1);
         var2 = this.trimTrailingPadding(var2);
         if (!this.alphabet.isValidPaddingStartPosition(var2.length())) {
            int var15 = var2.length();
            StringBuilder var13 = new StringBuilder(32);
            var13.append("Invalid input length ");
            var13.append(var15);
            throw new BaseEncoding.DecodingException(var13.toString());
         } else {
            int var3 = 0;

            int var4;
            for (var4 = 0; var3 < var2.length(); var3 += this.alphabet.charsPerChunk) {
               long var9 = 0L;
               int var6 = 0;
               int var5 = 0;

               while (var6 < this.alphabet.charsPerChunk) {
                  long var11 = var9 << this.alphabet.bitsPerChar;
                  var9 = var11;
                  int var7 = var5;
                  if (var3 + var6 < var2.length()) {
                     var9 = var11 | (long)this.alphabet.decode(var2.charAt(var5 + var3));
                     var7 = var5 + 1;
                  }

                  var6++;
                  var5 = var7;
               }

               int var8 = this.alphabet.bytesPerChunk;
               int var17 = this.alphabet.bitsPerChar;

               for (int var16 = (this.alphabet.bytesPerChunk - 1) * 8; var16 >= var8 * 8 - var5 * var17; var4++) {
                  var1[var4] = (byte)((int)(var9 >>> var16 & 255L));
                  var16 -= 8;
               }
            }

            return var4;
         }
      }

      @Override
      public InputStream decodingStream(Reader var1) {
         Preconditions.checkNotNull(var1);
         return new InputStream(this, var1) {
            int bitBuffer;
            int bitBufferLength;
            boolean hitPadding;
            int readChars;
            final BaseEncoding.StandardBaseEncoding this$0;
            final Reader val$reader;

            {
               this.this$0 = var1;
               this.val$reader = var2;
               this.bitBuffer = 0;
               this.bitBufferLength = 0;
               this.readChars = 0;
               this.hitPadding = false;
            }

            @Override
            public void close() throws IOException {
               this.val$reader.close();
            }

            @Override
            public int read() throws IOException {
               while (true) {
                  int var2 = this.val$reader.read();
                  if (var2 == -1) {
                     if (!this.hitPadding && !this.this$0.alphabet.isValidPaddingStartPosition(this.readChars)) {
                        var2 = this.readChars;
                        StringBuilder var11 = new StringBuilder(32);
                        var11.append("Invalid input length ");
                        var11.append(var2);
                        throw new BaseEncoding.DecodingException(var11.toString());
                     }

                     return -1;
                  }

                  this.readChars++;
                  char var1 = (char)var2;
                  if (this.this$0.paddingChar != null && this.this$0.paddingChar == var1) {
                     if (!this.hitPadding && (this.readChars == 1 || !this.this$0.alphabet.isValidPaddingStartPosition(this.readChars - 1))) {
                        var2 = this.readChars;
                        StringBuilder var10 = new StringBuilder(41);
                        var10.append("Padding cannot start at index ");
                        var10.append(var2);
                        throw new BaseEncoding.DecodingException(var10.toString());
                     }

                     this.hitPadding = true;
                  } else {
                     if (!this.hitPadding) {
                        var2 = this.bitBuffer << this.this$0.alphabet.bitsPerChar;
                        this.bitBuffer = var2;
                        this.bitBuffer = this.this$0.alphabet.decode(var1) | var2;
                        var2 = this.bitBufferLength + this.this$0.alphabet.bitsPerChar;
                        this.bitBufferLength = var2;
                        if (var2 < 8) {
                           continue;
                        }

                        var2 -= 8;
                        this.bitBufferLength = var2;
                        return this.bitBuffer >> var2 & 0xFF;
                     }

                     var2 = this.readChars;
                     StringBuilder var3 = new StringBuilder(61);
                     var3.append("Expected padding character but found '");
                     var3.append(var1);
                     var3.append("' at index ");
                     var3.append(var2);
                     throw new BaseEncoding.DecodingException(var3.toString());
                  }
               }
            }

            @Override
            public int read(byte[] var1, int var2, int var3) throws IOException {
               int var5 = var3 + var2;
               Preconditions.checkPositionIndexes(var2, var5, var1.length);

               for (var3 = var2; var3 < var5; var3++) {
                  int var6 = this.read();
                  byte var4 = -1;
                  if (var6 == -1) {
                     var2 = var3 - var2;
                     if (var2 == 0) {
                        var2 = var4;
                     }

                     return var2;
                  }

                  var1[var3] = (byte)var6;
               }

               return var3 - var2;
            }
         };
      }

      void encodeChunkTo(Appendable var1, byte[] var2, int var3, int var4) throws IOException {
         Preconditions.checkNotNull(var1);
         Preconditions.checkPositionIndexes(var3, var3 + var4, var2.length);
         int var5 = this.alphabet.bytesPerChunk;
         int var6 = 0;
         boolean var8;
         if (var4 <= var5) {
            var8 = true;
         } else {
            var8 = false;
         }

         Preconditions.checkArgument(var8);
         long var9 = 0L;

         for (int var12 = 0; var12 < var4; var12++) {
            var9 = (var9 | (long)(var2[var3 + var12] & 255)) << 8;
         }

         var5 = this.alphabet.bitsPerChar;

         for (var3 = var6; var3 < var4 * 8; var3 += this.alphabet.bitsPerChar) {
            int var7 = (int)(var9 >>> (var4 + 1) * 8 - var5 - var3);
            var6 = this.alphabet.mask;
            var1.append(this.alphabet.encode(var7 & var6));
         }

         if (this.paddingChar != null) {
            while (var3 < this.alphabet.bytesPerChunk * 8) {
               var1.append(this.paddingChar);
               var3 += this.alphabet.bitsPerChar;
            }
         }
      }

      @Override
      void encodeTo(Appendable var1, byte[] var2, int var3, int var4) throws IOException {
         Preconditions.checkNotNull(var1);
         Preconditions.checkPositionIndexes(var3, var3 + var4, var2.length);
         int var5 = 0;

         while (var5 < var4) {
            this.encodeChunkTo(var1, var2, var3 + var5, Math.min(this.alphabet.bytesPerChunk, var4 - var5));
            var5 += this.alphabet.bytesPerChunk;
         }
      }

      @Override
      public OutputStream encodingStream(Writer var1) {
         Preconditions.checkNotNull(var1);
         return new OutputStream(this, var1) {
            int bitBuffer;
            int bitBufferLength;
            final BaseEncoding.StandardBaseEncoding this$0;
            final Writer val$out;
            int writtenChars;

            {
               this.this$0 = var1;
               this.val$out = var2;
               this.bitBuffer = 0;
               this.bitBufferLength = 0;
               this.writtenChars = 0;
            }

            @Override
            public void close() throws IOException {
               if (this.bitBufferLength > 0) {
                  int var2 = this.bitBuffer;
                  int var4 = this.this$0.alphabet.bitsPerChar;
                  int var1 = this.bitBufferLength;
                  int var3 = this.this$0.alphabet.mask;
                  this.val$out.write(this.this$0.alphabet.encode(var2 << var4 - var1 & var3));
                  this.writtenChars++;
                  if (this.this$0.paddingChar != null) {
                     while (this.writtenChars % this.this$0.alphabet.charsPerChunk != 0) {
                        this.val$out.write(this.this$0.paddingChar);
                        this.writtenChars++;
                     }
                  }
               }

               this.val$out.close();
            }

            @Override
            public void flush() throws IOException {
               this.val$out.flush();
            }

            @Override
            public void write(int var1) throws IOException {
               int var2 = this.bitBuffer << 8;
               this.bitBuffer = var2;
               this.bitBuffer = var1 & 0xFF | var2;

               for (this.bitBufferLength += 8;
                  this.bitBufferLength >= this.this$0.alphabet.bitsPerChar;
                  this.bitBufferLength = this.bitBufferLength - this.this$0.alphabet.bitsPerChar
               ) {
                  int var3 = this.bitBuffer;
                  var1 = this.bitBufferLength;
                  int var4 = this.this$0.alphabet.bitsPerChar;
                  var2 = this.this$0.alphabet.mask;
                  this.val$out.write(this.this$0.alphabet.encode(var3 >> var1 - var4 & var2));
                  this.writtenChars++;
               }
            }
         };
      }

      @Override
      public boolean equals(@CheckForNull Object var1) {
         boolean var4 = var1 instanceof BaseEncoding.StandardBaseEncoding;
         boolean var3 = false;
         boolean var2 = var3;
         if (var4) {
            var1 = var1;
            var2 = var3;
            if (this.alphabet.equals(var1.alphabet)) {
               var2 = var3;
               if (Objects.equal(this.paddingChar, var1.paddingChar)) {
                  var2 = true;
               }
            }
         }

         return var2;
      }

      @Override
      public int hashCode() {
         return this.alphabet.hashCode() ^ Objects.hashCode(this.paddingChar);
      }

      @Override
      public BaseEncoding lowerCase() {
         BaseEncoding var2 = this.lowerCase;
         Object var1 = var2;
         if (var2 == null) {
            BaseEncoding.Alphabet var3 = this.alphabet.lowerCase();
            if (var3 == this.alphabet) {
               var1 = this;
            } else {
               var1 = this.newInstance(var3, this.paddingChar);
            }

            this.lowerCase = (BaseEncoding)var1;
         }

         return (BaseEncoding)var1;
      }

      @Override
      int maxDecodedSize(int var1) {
         return (int)(((long)this.alphabet.bitsPerChar * (long)var1 + 7L) / 8L);
      }

      @Override
      int maxEncodedSize(int var1) {
         return this.alphabet.charsPerChunk * IntMath.divide(var1, this.alphabet.bytesPerChunk, RoundingMode.CEILING);
      }

      BaseEncoding newInstance(BaseEncoding.Alphabet var1, @CheckForNull Character var2) {
         return new BaseEncoding.StandardBaseEncoding(var1, var2);
      }

      @Override
      public BaseEncoding omitPadding() {
         Object var1;
         if (this.paddingChar == null) {
            var1 = this;
         } else {
            var1 = this.newInstance(this.alphabet, null);
         }

         return (BaseEncoding)var1;
      }

      @Override
      public String toString() {
         StringBuilder var1 = new StringBuilder("BaseEncoding.");
         var1.append(this.alphabet.toString());
         if (8 % this.alphabet.bitsPerChar != 0) {
            if (this.paddingChar == null) {
               var1.append(".omitPadding()");
            } else {
               var1.append(".withPadChar('");
               var1.append(this.paddingChar);
               var1.append("')");
            }
         }

         return var1.toString();
      }

      @Override
      CharSequence trimTrailingPadding(CharSequence var1) {
         Preconditions.checkNotNull(var1);
         Character var4 = this.paddingChar;
         if (var4 == null) {
            return var1;
         } else {
            char var3 = var4;
            int var2 = var1.length() - 1;

            while (var2 >= 0 && var1.charAt(var2) == var3) {
               var2--;
            }

            return var1.subSequence(0, var2 + 1);
         }
      }

      @Override
      public BaseEncoding upperCase() {
         BaseEncoding var2 = this.upperCase;
         Object var1 = var2;
         if (var2 == null) {
            BaseEncoding.Alphabet var3 = this.alphabet.upperCase();
            if (var3 == this.alphabet) {
               var1 = this;
            } else {
               var1 = this.newInstance(var3, this.paddingChar);
            }

            this.upperCase = (BaseEncoding)var1;
         }

         return (BaseEncoding)var1;
      }

      @Override
      public BaseEncoding withPadChar(char var1) {
         if (8 % this.alphabet.bitsPerChar != 0) {
            Character var2 = this.paddingChar;
            if (var2 == null || var2 != var1) {
               return this.newInstance(this.alphabet, var1);
            }
         }

         return this;
      }

      @Override
      public BaseEncoding withSeparator(String var1, int var2) {
         boolean var4 = false;

         for (int var3 = 0; var3 < var1.length(); var3++) {
            Preconditions.checkArgument(this.alphabet.matches(var1.charAt(var3)) ^ true, "Separator (%s) cannot contain alphabet characters", var1);
         }

         Character var5 = this.paddingChar;
         if (var5 != null) {
            if (var1.indexOf(var5) < 0) {
               var4 = true;
            }

            Preconditions.checkArgument(var4, "Separator (%s) cannot contain padding character", var1);
         }

         return new BaseEncoding.SeparatedBaseEncoding(this, var1, var2);
      }
   }
}
