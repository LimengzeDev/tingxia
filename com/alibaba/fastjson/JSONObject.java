package com.alibaba.fastjson;

import com.alibaba.fastjson.annotation.JSONField;
import com.alibaba.fastjson.parser.Feature;
import com.alibaba.fastjson.parser.ParserConfig;
import com.alibaba.fastjson.util.TypeUtils;
import java.io.IOException;
import java.io.NotActiveException;
import java.io.ObjectInputStream;
import java.io.ObjectStreamClass;
import java.io.Serializable;
import java.io.StreamCorruptedException;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.Map.Entry;

public class JSONObject extends JSON implements Map<String, Object>, Cloneable, Serializable, InvocationHandler {
   private static final int DEFAULT_INITIAL_CAPACITY = 16;
   private static final long serialVersionUID = 1L;
   private final Map<String, Object> map;

   public JSONObject() {
      this(16, false);
   }

   public JSONObject(int var1) {
      this(var1, false);
   }

   public JSONObject(int var1, boolean var2) {
      if (var2) {
         this.map = new LinkedHashMap<>(var1);
      } else {
         this.map = new HashMap<>(var1);
      }
   }

   public JSONObject(Map<String, Object> var1) {
      if (var1 != null) {
         this.map = var1;
      } else {
         throw new IllegalArgumentException("map is null.");
      }
   }

   public JSONObject(boolean var1) {
      this(16, var1);
   }

   private void readObject(ObjectInputStream var1) throws IOException, ClassNotFoundException {
      JSONObject.SecureObjectInputStream.ensureFields();
      if (JSONObject.SecureObjectInputStream.fields != null && !JSONObject.SecureObjectInputStream.fields_error) {
         JSONObject.SecureObjectInputStream var2 = new JSONObject.SecureObjectInputStream(var1);

         try {
            var2.defaultReadObject();
            return;
         } catch (NotActiveException var4) {
         }
      }

      var1.defaultReadObject();

      for (Entry var6 : this.map.entrySet()) {
         Object var3 = var6.getKey();
         if (var3 != null) {
            ParserConfig.global.checkAutoType(var3.getClass());
         }

         Object var7 = var6.getValue();
         if (var7 != null) {
            ParserConfig.global.checkAutoType(var7.getClass());
         }
      }
   }

   @Override
   public void clear() {
      this.map.clear();
   }

   public JSONObject clone() {
      Object var1;
      if (this.map instanceof LinkedHashMap) {
         var1 = new LinkedHashMap<>(this.map);
      } else {
         var1 = new HashMap<>(this.map);
      }

      return new JSONObject((Map<String, Object>)var1);
   }

   @Override
   public boolean containsKey(Object var1) {
      boolean var3 = this.map.containsKey(var1);
      boolean var2 = var3;
      if (!var3) {
         if (!(var1 instanceof Number) && !(var1 instanceof Character) && !(var1 instanceof Boolean) && !(var1 instanceof UUID)) {
            return var3;
         }

         var2 = this.map.containsKey(var1.toString());
      }

      return var2;
   }

   @Override
   public boolean containsValue(Object var1) {
      return this.map.containsValue(var1);
   }

   @Override
   public Set<Entry<String, Object>> entrySet() {
      return this.map.entrySet();
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else {
         return var1 instanceof JSONObject ? this.map.equals(((JSONObject)var1).map) : this.map.equals(var1);
      }
   }

   public JSONObject fluentClear() {
      this.map.clear();
      return this;
   }

   public JSONObject fluentPut(String var1, Object var2) {
      this.map.put(var1, var2);
      return this;
   }

   public JSONObject fluentPutAll(Map<? extends String, ?> var1) {
      this.map.putAll(var1);
      return this;
   }

   public JSONObject fluentRemove(Object var1) {
      this.map.remove(var1);
      return this;
   }

   @Override
   public Object get(Object var1) {
      Object var3 = this.map.get(var1);
      Object var2 = var3;
      if (var3 == null) {
         if (!(var1 instanceof Number) && !(var1 instanceof Character) && !(var1 instanceof Boolean) && !(var1 instanceof UUID)) {
            return var3;
         }

         var2 = this.map.get(var1.toString());
      }

      return var2;
   }

   public BigDecimal getBigDecimal(String var1) {
      return TypeUtils.castToBigDecimal(this.get(var1));
   }

   public BigInteger getBigInteger(String var1) {
      return TypeUtils.castToBigInteger(this.get(var1));
   }

   public Boolean getBoolean(String var1) {
      Object var2 = this.get(var1);
      return var2 == null ? null : TypeUtils.castToBoolean(var2);
   }

   public boolean getBooleanValue(String var1) {
      Boolean var2 = TypeUtils.castToBoolean(this.get(var1));
      return var2 == null ? false : var2;
   }

   public Byte getByte(String var1) {
      return TypeUtils.castToByte(this.get(var1));
   }

   public byte getByteValue(String var1) {
      Byte var2 = TypeUtils.castToByte(this.get(var1));
      return var2 == null ? 0 : var2;
   }

   public byte[] getBytes(String var1) {
      Object var2 = this.get(var1);
      return var2 == null ? null : TypeUtils.castToBytes(var2);
   }

   public Date getDate(String var1) {
      return TypeUtils.castToDate(this.get(var1));
   }

   public Double getDouble(String var1) {
      return TypeUtils.castToDouble(this.get(var1));
   }

   public double getDoubleValue(String var1) {
      Double var2 = TypeUtils.castToDouble(this.get(var1));
      return var2 == null ? 0.0 : var2;
   }

   public Float getFloat(String var1) {
      return TypeUtils.castToFloat(this.get(var1));
   }

   public float getFloatValue(String var1) {
      Float var2 = TypeUtils.castToFloat(this.get(var1));
      return var2 == null ? 0.0F : var2;
   }

   public Map<String, Object> getInnerMap() {
      return this.map;
   }

   public int getIntValue(String var1) {
      Integer var2 = TypeUtils.castToInt(this.get(var1));
      return var2 == null ? 0 : var2;
   }

   public Integer getInteger(String var1) {
      return TypeUtils.castToInt(this.get(var1));
   }

   public JSONArray getJSONArray(String var1) {
      Object var2 = this.map.get(var1);
      if (var2 instanceof JSONArray) {
         return (JSONArray)var2;
      } else if (var2 instanceof List) {
         return new JSONArray((List<Object>)var2);
      } else {
         return var2 instanceof String ? (JSONArray)JSON.parse((String)var2) : (JSONArray)toJSON(var2);
      }
   }

   public JSONObject getJSONObject(String var1) {
      Object var2 = this.map.get(var1);
      if (var2 instanceof JSONObject) {
         return (JSONObject)var2;
      } else if (var2 instanceof Map) {
         return new JSONObject((Map<String, Object>)var2);
      } else {
         return var2 instanceof String ? JSON.parseObject((String)var2) : (JSONObject)toJSON(var2);
      }
   }

   public Long getLong(String var1) {
      return TypeUtils.castToLong(this.get(var1));
   }

   public long getLongValue(String var1) {
      Long var2 = TypeUtils.castToLong(this.get(var1));
      return var2 == null ? 0L : var2;
   }

   public <T> T getObject(String var1, TypeReference var2) {
      Object var3 = this.map.get(var1);
      return (T)(var2 == null ? var3 : TypeUtils.cast(var3, var2.getType(), ParserConfig.getGlobalInstance()));
   }

   public <T> T getObject(String var1, Class<T> var2) {
      return TypeUtils.castToJavaBean(this.map.get(var1), var2);
   }

   public <T> T getObject(String var1, Type var2) {
      return TypeUtils.cast(this.map.get(var1), var2, ParserConfig.getGlobalInstance());
   }

   @Override
   public Object getOrDefault(Object var1, Object var2) {
      var1 = this.get(var1);
      if (var1 != null) {
         var2 = var1;
      }

      return var2;
   }

   public Short getShort(String var1) {
      return TypeUtils.castToShort(this.get(var1));
   }

   public short getShortValue(String var1) {
      Short var2 = TypeUtils.castToShort(this.get(var1));
      return var2 == null ? 0 : var2;
   }

   public Object getSqlDate(String var1) {
      return TypeUtils.castToSqlDate(this.get(var1));
   }

   public String getString(String var1) {
      Object var2 = this.get(var1);
      return var2 == null ? null : var2.toString();
   }

   public Object getTimestamp(String var1) {
      return TypeUtils.castToTimestamp(this.get(var1));
   }

   @Override
   public int hashCode() {
      return this.map.hashCode();
   }

   @Override
   public Object invoke(Object var1, Method var2, Object[] var3) throws Throwable {
      var1 = var2.getParameterTypes();
      int var4 = var1.length;
      Object var5 = null;
      if (var4 != 1) {
         if (var1.length == 0) {
            if (var2.getReturnType() != void.class) {
               JSONField var16 = TypeUtils.getAnnotation(var2, JSONField.class);
               String var11 = (String)var5;
               if (var16 != null) {
                  var11 = (String)var5;
                  if (var16.name().length() != 0) {
                     var11 = var16.name();
                  }
               }

               String var17 = var11;
               if (var11 == null) {
                  String var12 = var2.getName();
                  if (var12.startsWith("get")) {
                     String var18 = var12.substring(3);
                     if (var18.length() == 0) {
                        throw new JSONException("illegal getter");
                     }

                     StringBuilder var13 = new StringBuilder();
                     var13.append(Character.toLowerCase(var18.charAt(0)));
                     var13.append(var18.substring(1));
                     var17 = var13.toString();
                  } else {
                     if (!var12.startsWith("is")) {
                        if (var12.startsWith("hashCode")) {
                           return this.hashCode();
                        }

                        if (var12.startsWith("toString")) {
                           return this.toString();
                        }

                        throw new JSONException("illegal getter");
                     }

                     String var19 = var12.substring(2);
                     if (var19.length() == 0) {
                        throw new JSONException("illegal getter");
                     }

                     StringBuilder var14 = new StringBuilder();
                     var14.append(Character.toLowerCase(var19.charAt(0)));
                     var14.append(var19.substring(1));
                     var17 = var14.toString();
                  }
               }

               return TypeUtils.cast(this.map.get(var17), var2.getGenericReturnType(), ParserConfig.getGlobalInstance());
            } else {
               throw new JSONException("illegal getter");
            }
         } else {
            throw new UnsupportedOperationException(var2.toGenericString());
         }
      } else if (var2.getName().equals("equals")) {
         return this.equals(var3[0]);
      } else if (var2.getReturnType() != void.class) {
         throw new JSONException("illegal setter");
      } else {
         JSONField var7 = TypeUtils.getAnnotation(var2, JSONField.class);
         String var8;
         if (var7 != null && var7.name().length() != 0) {
            var8 = var7.name();
         } else {
            var8 = null;
         }

         var5 = var8;
         if (var8 == null) {
            String var9 = var2.getName();
            if (!var9.startsWith("set")) {
               throw new JSONException("illegal setter");
            }

            String var15 = var9.substring(3);
            if (var15.length() == 0) {
               throw new JSONException("illegal setter");
            }

            StringBuilder var10 = new StringBuilder();
            var10.append(Character.toLowerCase(var15.charAt(0)));
            var10.append(var15.substring(1));
            var5 = var10.toString();
         }

         this.map.put((String)var5, var3[0]);
         return null;
      }
   }

   @Override
   public boolean isEmpty() {
      return this.map.isEmpty();
   }

   @Override
   public Set<String> keySet() {
      return this.map.keySet();
   }

   public Object put(String var1, Object var2) {
      return this.map.put(var1, var2);
   }

   @Override
   public void putAll(Map<? extends String, ?> var1) {
      this.map.putAll(var1);
   }

   @Override
   public Object remove(Object var1) {
      return this.map.remove(var1);
   }

   @Override
   public int size() {
      return this.map.size();
   }

   @Override
   public <T> T toJavaObject(Class<T> var1) {
      if (var1 == Map.class || var1 == JSONObject.class || var1 == JSON.class) {
         return (T)this;
      } else {
         return (T)(var1 == Object.class && !this.containsKey(JSON.DEFAULT_TYPE_KEY)
            ? this
            : TypeUtils.castToJavaBean(this, var1, ParserConfig.getGlobalInstance()));
      }
   }

   public <T> T toJavaObject(Class<T> var1, ParserConfig var2, int var3) {
      if (var1 == Map.class) {
         return (T)this;
      } else {
         return (T)(var1 == Object.class && !this.containsKey(JSON.DEFAULT_TYPE_KEY) ? this : TypeUtils.castToJavaBean(this, var1, var2));
      }
   }

   @Override
   public Collection<Object> values() {
      return this.map.values();
   }

   static class SecureObjectInputStream extends ObjectInputStream {
      static Field[] fields;
      static volatile boolean fields_error;

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      public SecureObjectInputStream(ObjectInputStream var1) throws IOException {
         super(var1);
         int var2 = 0;

         while (true) {
            label25: {
               label31: {
                  Field[] var3;
                  try {
                     var3 = fields;
                     if (var2 >= var3.length) {
                        break;
                     }
                  } catch (IllegalAccessException var5) {
                     boolean var10001 = false;
                     break label31;
                  }

                  Field var6 = var3[var2];

                  try {
                     var6.set(this, var6.get(var1));
                     break label25;
                  } catch (IllegalAccessException var4) {
                     boolean var7 = false;
                  }
               }

               fields_error = true;
               break;
            }

            var2++;
         }
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      // $VF: Could not inline inconsistent finally blocks
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static void ensureFields() {
         if (fields == null && !fields_error) {
            label113: {
               Field[] var1;
               Field[] var2;
               try {
                  var2 = ObjectInputStream.class.getDeclaredFields();
                  var1 = new Field[4];
               } catch (Throwable var15) {
                  boolean var10001 = false;
                  break label113;
               }

               for (int var0 = 0; var0 < 4; var0++) {
                  Field var3;
                  try {
                     var3 = TypeUtils.getField(ObjectInputStream.class, new String[]{"bin", "passHandle", "handles", "curContext"}[var0], var2);
                     var3.setAccessible(true);
                  } catch (Throwable var14) {
                     boolean var16 = false;
                     break label113;
                  }

                  var1[var0] = var3;
               }

               label96:
               try {
                  fields = var1;
                  return;
               } catch (Throwable var13) {
                  boolean var17 = false;
                  break label96;
               }
            }

            fields_error = true;
         }
      }

      @Override
      protected void readStreamHeader() throws IOException, StreamCorruptedException {
      }

      @Override
      protected Class<?> resolveClass(ObjectStreamClass var1) throws IOException, ClassNotFoundException {
         String var4 = var1.getName();
         if (var4.length() > 2) {
            int var2 = var4.lastIndexOf(91);
            String var3 = var4;
            if (var2 != -1) {
               var3 = var4.substring(var2 + 1);
            }

            var4 = var3;
            if (var3.length() > 2) {
               var4 = var3;
               if (var3.charAt(0) == 'L') {
                  var4 = var3;
                  if (var3.charAt(var3.length() - 1) == ';') {
                     var4 = var3.substring(1, var3.length() - 1);
                  }
               }
            }

            if (TypeUtils.getClassFromMapping(var4) == null) {
               ParserConfig.global.checkAutoType(var4, null, Feature.SupportAutoType.mask);
            }
         }

         return super.resolveClass(var1);
      }

      @Override
      protected Class<?> resolveProxyClass(String[] var1) throws IOException, ClassNotFoundException {
         for (String var4 : var1) {
            if (TypeUtils.getClassFromMapping(var4) == null) {
               ParserConfig.global.checkAutoType(var4, null);
            }
         }

         return super.resolveProxyClass(var1);
      }
   }
}
