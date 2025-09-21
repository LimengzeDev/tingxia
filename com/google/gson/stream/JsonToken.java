package com.google.gson.stream;

public enum JsonToken {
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
   private static final JsonToken[] $VALUES;

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      JsonToken var7 = new JsonToken();
      BEGIN_ARRAY = var7;
      JsonToken var5 = new JsonToken();
      END_ARRAY = var5;
      JsonToken var3 = new JsonToken();
      BEGIN_OBJECT = var3;
      JsonToken var6 = new JsonToken();
      END_OBJECT = var6;
      JsonToken var4 = new JsonToken();
      NAME = var4;
      JsonToken var8 = new JsonToken();
      STRING = var8;
      JsonToken var9 = new JsonToken();
      NUMBER = var9;
      JsonToken var0 = new JsonToken();
      BOOLEAN = var0;
      JsonToken var2 = new JsonToken();
      NULL = var2;
      JsonToken var1 = new JsonToken();
      END_DOCUMENT = var1;
      $VALUES = new JsonToken[]{var7, var5, var3, var6, var4, var8, var9, var0, var2, var1};
   }
}
