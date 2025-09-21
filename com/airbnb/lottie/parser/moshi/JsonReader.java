package com.airbnb.lottie.parser.moshi;

import java.io.Closeable;
import java.io.IOException;
import java.util.Arrays;
import okio.Buffer;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.ByteString;

public abstract class JsonReader implements Closeable {
   private static final String[] REPLACEMENT_CHARS = new String[128];
   boolean failOnUnknown;
   boolean lenient;
   int[] pathIndices;
   String[] pathNames;
   int[] scopes = new int[32];
   int stackSize;

   static {
      for (int var0 = 0; var0 <= 31; var0++) {
         REPLACEMENT_CHARS[var0] = String.format("\\u%04x", var0);
      }

      String[] var1 = REPLACEMENT_CHARS;
      var1[34] = "\\\"";
      var1[92] = "\\\\";
      var1[9] = "\\t";
      var1[8] = "\\b";
      var1[10] = "\\n";
      var1[13] = "\\r";
      var1[12] = "\\f";
   }

   JsonReader() {
      this.pathNames = new String[32];
      this.pathIndices = new int[32];
   }

   public static JsonReader of(BufferedSource var0) {
      return new JsonUtf8Reader(var0);
   }

   private static void string(BufferedSink var0, String var1) throws IOException {
      String[] var9 = REPLACEMENT_CHARS;
      var0.writeByte(34);
      int var5 = var1.length();
      int var2 = 0;
      int var4 = 0;

      while (var2 < var5) {
         int var3;
         label38: {
            char var6 = var1.charAt(var2);
            String var7;
            if (var6 < 128) {
               String var8 = var9[var6];
               var7 = var8;
               if (var8 == null) {
                  var3 = var4;
                  break label38;
               }
            } else if (var6 == 8232) {
               var7 = "\\u2028";
            } else {
               var3 = var4;
               if (var6 != 8233) {
                  break label38;
               }

               var7 = "\\u2029";
            }

            if (var4 < var2) {
               var0.writeUtf8(var1, var4, var2);
            }

            var0.writeUtf8(var7);
            var3 = var2 + 1;
         }

         var2++;
         var4 = var3;
      }

      if (var4 < var5) {
         var0.writeUtf8(var1, var4, var5);
      }

      var0.writeByte(34);
   }

   public abstract void beginArray() throws IOException;

   public abstract void beginObject() throws IOException;

   public abstract void endArray() throws IOException;

   public abstract void endObject() throws IOException;

   public final String getPath() {
      return JsonScope.getPath(this.stackSize, this.scopes, this.pathNames, this.pathIndices);
   }

   public abstract boolean hasNext() throws IOException;

   public abstract boolean nextBoolean() throws IOException;

   public abstract double nextDouble() throws IOException;

   public abstract int nextInt() throws IOException;

   public abstract String nextName() throws IOException;

   public abstract String nextString() throws IOException;

   public abstract JsonReader.Token peek() throws IOException;

   final void pushScope(int var1) {
      int var2 = this.stackSize;
      int[] var3 = this.scopes;
      if (var2 == var3.length) {
         if (var2 == 256) {
            StringBuilder var8 = new StringBuilder();
            var8.append("Nesting too deep at ");
            var8.append(this.getPath());
            throw new JsonDataException(var8.toString());
         }

         this.scopes = Arrays.copyOf(var3, var3.length * 2);
         String[] var5 = this.pathNames;
         this.pathNames = Arrays.copyOf(var5, var5.length * 2);
         var3 = this.pathIndices;
         this.pathIndices = Arrays.copyOf(var3, var3.length * 2);
      }

      var3 = this.scopes;
      var2 = this.stackSize++;
      var3[var2] = var1;
   }

   public abstract int selectName(JsonReader.Options var1) throws IOException;

   public abstract void skipName() throws IOException;

   public abstract void skipValue() throws IOException;

   final JsonEncodingException syntaxError(String var1) throws JsonEncodingException {
      StringBuilder var2 = new StringBuilder();
      var2.append(var1);
      var2.append(" at path ");
      var2.append(this.getPath());
      throw new JsonEncodingException(var2.toString());
   }

   public static final class Options {
      final okio.Options doubleQuoteSuffix;
      final String[] strings;

      private Options(String[] var1, okio.Options var2) {
         this.strings = var1;
         this.doubleQuoteSuffix = var2;
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      public static JsonReader.Options of(String... var0) {
         IOException var10000;
         label34: {
            ByteString[] var2;
            Buffer var3;
            try {
               var2 = new ByteString[var0.length];
               var3 = new Buffer();
            } catch (IOException var6) {
               var10000 = var6;
               boolean var10001 = false;
               break label34;
            }

            int var1 = 0;

            while (true) {
               try {
                  if (var1 >= var0.length) {
                     break;
                  }

                  JsonReader.string(var3, var0[var1]);
                  var3.readByte();
                  var2[var1] = var3.readByteString();
               } catch (IOException var5) {
                  var10000 = var5;
                  boolean var8 = false;
                  break label34;
               }

               var1++;
            }

            try {
               return new JsonReader.Options((String[])var0.clone(), okio.Options.of(var2));
            } catch (IOException var4) {
               var10000 = var4;
               boolean var9 = false;
            }
         }

         IOException var7 = var10000;
         throw new AssertionError(var7);
      }
   }

   public static enum Token {
      BEGIN_ARRAY,
      BEGIN_OBJECT,
      BOOLEAN,
      END_ARRAY,
      END_DOCUMENT,
      END_OBJECT,
      NAME,
      NULL,
      NUMBER,
      STRING;
      private static final JsonReader.Token[] $VALUES;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         JsonReader.Token var5 = new JsonReader.Token();
         BEGIN_ARRAY = var5;
         JsonReader.Token var8 = new JsonReader.Token();
         END_ARRAY = var8;
         JsonReader.Token var9 = new JsonReader.Token();
         BEGIN_OBJECT = var9;
         JsonReader.Token var0 = new JsonReader.Token();
         END_OBJECT = var0;
         JsonReader.Token var3 = new JsonReader.Token();
         NAME = var3;
         JsonReader.Token var2 = new JsonReader.Token();
         STRING = var2;
         JsonReader.Token var4 = new JsonReader.Token();
         NUMBER = var4;
         JsonReader.Token var6 = new JsonReader.Token();
         BOOLEAN = var6;
         JsonReader.Token var1 = new JsonReader.Token();
         NULL = var1;
         JsonReader.Token var7 = new JsonReader.Token();
         END_DOCUMENT = var7;
         $VALUES = new JsonReader.Token[]{var5, var8, var9, var0, var3, var2, var4, var6, var1, var7};
      }
   }
}
