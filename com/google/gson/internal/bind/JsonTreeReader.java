package com.google.gson.internal.bind;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.MalformedJsonException;
import java.io.IOException;
import java.io.Reader;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map.Entry;

public final class JsonTreeReader extends JsonReader {
   private static final Object SENTINEL_CLOSED = new Object();
   private static final Reader UNREADABLE_READER = new Reader() {
      @Override
      public void close() {
         throw new AssertionError();
      }

      @Override
      public int read(char[] var1, int var2, int var3) {
         throw new AssertionError();
      }
   };
   private int[] pathIndices;
   private String[] pathNames;
   private Object[] stack = new Object[32];
   private int stackSize = 0;

   public JsonTreeReader(JsonElement var1) {
      super(UNREADABLE_READER);
      this.pathNames = new String[32];
      this.pathIndices = new int[32];
      this.push(var1);
   }

   private void expect(JsonToken var1) throws IOException {
      if (this.peek() != var1) {
         StringBuilder var2 = new StringBuilder();
         var2.append("Expected ");
         var2.append(var1);
         var2.append(" but was ");
         var2.append(this.peek());
         var2.append(this.locationString());
         throw new IllegalStateException(var2.toString());
      }
   }

   private String getPath(boolean var1) {
      StringBuilder var6 = new StringBuilder();
      var6.append('$');
      int var3 = 0;

      while (true) {
         int var5 = this.stackSize;
         if (var3 >= var5) {
            return var6.toString();
         }

         Object[] var7 = this.stack;
         int var2;
         if (var7[var3] instanceof JsonArray) {
            var2 = ++var3;
            if (var3 < var5) {
               var2 = var3;
               if (var7[var3] instanceof Iterator) {
                  int var4 = this.pathIndices[var3];
                  var2 = var4;
                  if (var1) {
                     var2 = var4;
                     label32:
                     if (var4 > 0) {
                        if (var3 != var5 - 1) {
                           var2 = var4;
                           if (var3 != var5 - 2) {
                              break label32;
                           }
                        }

                        var2 = var4 - 1;
                     }
                  }

                  var6.append('[');
                  var6.append(var2);
                  var6.append(']');
                  var2 = var3;
               }
            }
         } else {
            var2 = var3;
            if (var7[var3] instanceof JsonObject) {
               var2 = ++var3;
               if (var3 < var5) {
                  var2 = var3;
                  if (var7[var3] instanceof Iterator) {
                     var6.append('.');
                     String[] var11 = this.pathNames;
                     var2 = var3;
                     if (var11[var3] != null) {
                        var6.append(var11[var3]);
                        var2 = var3;
                     }
                  }
               }
            }
         }

         var3 = var2 + 1;
      }
   }

   private String locationString() {
      StringBuilder var1 = new StringBuilder();
      var1.append(" at path ");
      var1.append(this.getPath());
      return var1.toString();
   }

   private String nextName(boolean var1) throws IOException {
      this.expect(JsonToken.NAME);
      Entry var6 = (Entry)((Iterator)this.peekStack()).next();
      String var4 = (String)var6.getKey();
      String[] var5 = this.pathNames;
      int var2 = this.stackSize;
      String var3;
      if (var1) {
         var3 = "<skipped>";
      } else {
         var3 = var4;
      }

      var5[var2 - 1] = var3;
      this.push(var6.getValue());
      return var4;
   }

   private Object peekStack() {
      return this.stack[this.stackSize - 1];
   }

   private Object popStack() {
      Object[] var3 = this.stack;
      int var1 = this.stackSize - 1;
      this.stackSize = var1;
      Object var2 = var3[var1];
      var3[var1] = null;
      return var2;
   }

   private void push(Object var1) {
      int var2 = this.stackSize;
      Object[] var3 = this.stack;
      if (var2 == var3.length) {
         var2 *= 2;
         this.stack = Arrays.copyOf(var3, var2);
         this.pathIndices = Arrays.copyOf(this.pathIndices, var2);
         this.pathNames = Arrays.copyOf(this.pathNames, var2);
      }

      var3 = this.stack;
      var2 = this.stackSize++;
      var3[var2] = var1;
   }

   @Override
   public void beginArray() throws IOException {
      this.expect(JsonToken.BEGIN_ARRAY);
      this.push(((JsonArray)this.peekStack()).iterator());
      this.pathIndices[this.stackSize - 1] = 0;
   }

   @Override
   public void beginObject() throws IOException {
      this.expect(JsonToken.BEGIN_OBJECT);
      this.push(((JsonObject)this.peekStack()).entrySet().iterator());
   }

   @Override
   public void close() throws IOException {
      this.stack = new Object[]{SENTINEL_CLOSED};
      this.stackSize = 1;
   }

   @Override
   public void endArray() throws IOException {
      this.expect(JsonToken.END_ARRAY);
      this.popStack();
      this.popStack();
      int var1 = this.stackSize;
      if (var1 > 0) {
         int[] var2 = this.pathIndices;
         var1--;
         var2[var1]++;
      }
   }

   @Override
   public void endObject() throws IOException {
      this.expect(JsonToken.END_OBJECT);
      this.pathNames[this.stackSize - 1] = null;
      this.popStack();
      this.popStack();
      int var1 = this.stackSize;
      if (var1 > 0) {
         int[] var2 = this.pathIndices;
         var1--;
         var2[var1]++;
      }
   }

   @Override
   public String getPath() {
      return this.getPath(false);
   }

   @Override
   public String getPreviousPath() {
      return this.getPath(true);
   }

   @Override
   public boolean hasNext() throws IOException {
      JsonToken var2 = this.peek();
      boolean var1;
      if (var2 != JsonToken.END_OBJECT && var2 != JsonToken.END_ARRAY && var2 != JsonToken.END_DOCUMENT) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   @Override
   public boolean nextBoolean() throws IOException {
      this.expect(JsonToken.BOOLEAN);
      boolean var2 = ((JsonPrimitive)this.popStack()).getAsBoolean();
      int var1 = this.stackSize;
      if (var1 > 0) {
         int[] var3 = this.pathIndices;
         var1--;
         var3[var1]++;
      }

      return var2;
   }

   @Override
   public double nextDouble() throws IOException {
      JsonToken var5 = this.peek();
      if (var5 != JsonToken.NUMBER && var5 != JsonToken.STRING) {
         StringBuilder var8 = new StringBuilder();
         var8.append("Expected ");
         var8.append(JsonToken.NUMBER);
         var8.append(" but was ");
         var8.append(var5);
         var8.append(this.locationString());
         throw new IllegalStateException(var8.toString());
      } else {
         double var1 = ((JsonPrimitive)this.peekStack()).getAsDouble();
         if (this.isLenient() || !Double.isNaN(var1) && !Double.isInfinite(var1)) {
            this.popStack();
            int var3 = this.stackSize;
            if (var3 > 0) {
               int[] var7 = this.pathIndices;
               var3--;
               var7[var3]++;
            }

            return var1;
         } else {
            StringBuilder var4 = new StringBuilder();
            var4.append("JSON forbids NaN and infinities: ");
            var4.append(var1);
            throw new MalformedJsonException(var4.toString());
         }
      }
   }

   @Override
   public int nextInt() throws IOException {
      JsonToken var3 = this.peek();
      if (var3 != JsonToken.NUMBER && var3 != JsonToken.STRING) {
         StringBuilder var4 = new StringBuilder();
         var4.append("Expected ");
         var4.append(JsonToken.NUMBER);
         var4.append(" but was ");
         var4.append(var3);
         var4.append(this.locationString());
         throw new IllegalStateException(var4.toString());
      } else {
         int var1 = ((JsonPrimitive)this.peekStack()).getAsInt();
         this.popStack();
         int var2 = this.stackSize;
         if (var2 > 0) {
            int[] var6 = this.pathIndices;
            var2--;
            var6[var2]++;
         }

         return var1;
      }
   }

   JsonElement nextJsonElement() throws IOException {
      JsonToken var1 = this.peek();
      if (var1 != JsonToken.NAME && var1 != JsonToken.END_ARRAY && var1 != JsonToken.END_OBJECT && var1 != JsonToken.END_DOCUMENT) {
         JsonElement var3 = (JsonElement)this.peekStack();
         this.skipValue();
         return var3;
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append("Unexpected ");
         var2.append(var1);
         var2.append(" when reading a JsonElement.");
         throw new IllegalStateException(var2.toString());
      }
   }

   @Override
   public long nextLong() throws IOException {
      JsonToken var4 = this.peek();
      if (var4 != JsonToken.NUMBER && var4 != JsonToken.STRING) {
         StringBuilder var5 = new StringBuilder();
         var5.append("Expected ");
         var5.append(JsonToken.NUMBER);
         var5.append(" but was ");
         var5.append(var4);
         var5.append(this.locationString());
         throw new IllegalStateException(var5.toString());
      } else {
         long var2 = ((JsonPrimitive)this.peekStack()).getAsLong();
         this.popStack();
         int var1 = this.stackSize;
         if (var1 > 0) {
            int[] var7 = this.pathIndices;
            var1--;
            var7[var1]++;
         }

         return var2;
      }
   }

   @Override
   public String nextName() throws IOException {
      return this.nextName(false);
   }

   @Override
   public void nextNull() throws IOException {
      this.expect(JsonToken.NULL);
      this.popStack();
      int var1 = this.stackSize;
      if (var1 > 0) {
         int[] var2 = this.pathIndices;
         var1--;
         var2[var1]++;
      }
   }

   @Override
   public String nextString() throws IOException {
      JsonToken var2 = this.peek();
      if (var2 != JsonToken.STRING && var2 != JsonToken.NUMBER) {
         StringBuilder var6 = new StringBuilder();
         var6.append("Expected ");
         var6.append(JsonToken.STRING);
         var6.append(" but was ");
         var6.append(var2);
         var6.append(this.locationString());
         throw new IllegalStateException(var6.toString());
      } else {
         String var5 = ((JsonPrimitive)this.popStack()).getAsString();
         int var1 = this.stackSize;
         if (var1 > 0) {
            int[] var3 = this.pathIndices;
            var1--;
            var3[var1]++;
         }

         return var5;
      }
   }

   @Override
   public JsonToken peek() throws IOException {
      if (this.stackSize == 0) {
         return JsonToken.END_DOCUMENT;
      } else {
         JsonToken var2 = (JsonToken)this.peekStack();
         if (var2 instanceof Iterator) {
            boolean var1 = this.stack[this.stackSize - 2] instanceof JsonObject;
            var2 = (Iterator)var2;
            if (var2.hasNext()) {
               if (var1) {
                  return JsonToken.NAME;
               } else {
                  this.push(var2.next());
                  return this.peek();
               }
            } else {
               if (var1) {
                  var2 = JsonToken.END_OBJECT;
               } else {
                  var2 = JsonToken.END_ARRAY;
               }

               return var2;
            }
         } else if (var2 instanceof JsonObject) {
            return JsonToken.BEGIN_OBJECT;
         } else if (var2 instanceof JsonArray) {
            return JsonToken.BEGIN_ARRAY;
         } else if (var2 instanceof JsonPrimitive) {
            JsonPrimitive var4 = (JsonPrimitive)var2;
            if (var4.isString()) {
               return JsonToken.STRING;
            } else if (var4.isBoolean()) {
               return JsonToken.BOOLEAN;
            } else if (var4.isNumber()) {
               return JsonToken.NUMBER;
            } else {
               throw new AssertionError();
            }
         } else if (var2 instanceof JsonNull) {
            return JsonToken.NULL;
         } else if (var2 == SENTINEL_CLOSED) {
            throw new IllegalStateException("JsonReader is closed");
         } else {
            StringBuilder var3 = new StringBuilder();
            var3.append("Custom JsonElement subclass ");
            var3.append(var2.getClass().getName());
            var3.append(" is not supported");
            throw new MalformedJsonException(var3.toString());
         }
      }
   }

   public void promoteNameToValue() throws IOException {
      this.expect(JsonToken.NAME);
      Entry var1 = (Entry)((Iterator)this.peekStack()).next();
      this.push(var1.getValue());
      this.push(new JsonPrimitive((String)var1.getKey()));
   }

   @Override
   public void skipValue() throws IOException {
      JsonToken var2 = this.peek();
      int var1 = <unrepresentable>.$SwitchMap$com$google$gson$stream$JsonToken[var2.ordinal()];
      if (var1 != 1) {
         if (var1 != 2) {
            if (var1 != 3) {
               if (var1 != 4) {
                  this.popStack();
                  var1 = this.stackSize;
                  if (var1 > 0) {
                     int[] var5 = this.pathIndices;
                     var1--;
                     var5[var1]++;
                  }
               }
            } else {
               this.endObject();
            }
         } else {
            this.endArray();
         }
      } else {
         this.nextName(true);
      }
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append(this.getClass().getSimpleName());
      var1.append(this.locationString());
      return var1.toString();
   }
}
