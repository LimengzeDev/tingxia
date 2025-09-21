package com.hjq.gson.factory.element;

import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;

public abstract class ReflectiveFieldBound {
   private final boolean mDeserialized;
   private final String mFieldName;
   private final boolean mSerialized;

   public ReflectiveFieldBound(String var1, boolean var2, boolean var3) {
      this.mFieldName = var1;
      this.mSerialized = var2;
      this.mDeserialized = var3;
   }

   public String getFieldName() {
      return this.mFieldName;
   }

   public boolean isDeserialized() {
      return this.mDeserialized;
   }

   public boolean isSerialized() {
      return this.mSerialized;
   }

   public abstract void read(JsonReader var1, Object var2) throws IOException, IllegalAccessException;

   public abstract void write(JsonWriter var1, Object var2) throws IOException, IllegalAccessException;

   public abstract boolean writeField(Object var1) throws IOException, IllegalAccessException;
}
