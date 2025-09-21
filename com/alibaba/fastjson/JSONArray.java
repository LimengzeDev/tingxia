package com.alibaba.fastjson;

import com.alibaba.fastjson.parser.ParserConfig;
import com.alibaba.fastjson.util.TypeUtils;
import java.io.IOException;
import java.io.NotActiveException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.RandomAccess;

public class JSONArray extends JSON implements List<Object>, Cloneable, RandomAccess, Serializable {
   private static final long serialVersionUID = 1L;
   protected transient Type componentType;
   private final List<Object> list;
   protected transient Object relatedArray;

   public JSONArray() {
      this.list = new ArrayList<>();
   }

   public JSONArray(int var1) {
      this.list = new ArrayList<>(var1);
   }

   public JSONArray(List<Object> var1) {
      if (var1 != null) {
         this.list = var1;
      } else {
         throw new IllegalArgumentException("list is null.");
      }
   }

   private void readObject(ObjectInputStream var1) throws IOException, ClassNotFoundException {
      JSONObject.SecureObjectInputStream.ensureFields();
      if (JSONObject.SecureObjectInputStream.fields != null && !JSONObject.SecureObjectInputStream.fields_error) {
         JSONObject.SecureObjectInputStream var2 = new JSONObject.SecureObjectInputStream(var1);

         try {
            var2.defaultReadObject();
            return;
         } catch (NotActiveException var3) {
         }
      }

      var1.defaultReadObject();

      for (Object var5 : this.list) {
         if (var5 != null) {
            var5 = var5.getClass().getName();
            if (TypeUtils.getClassFromMapping((String)var5) == null) {
               ParserConfig.global.checkAutoType((String)var5, null);
            }
         }
      }
   }

   @Override
   public void add(int var1, Object var2) {
      this.list.add(var1, var2);
   }

   @Override
   public boolean add(Object var1) {
      return this.list.add(var1);
   }

   @Override
   public boolean addAll(int var1, Collection<?> var2) {
      return this.list.addAll(var1, var2);
   }

   @Override
   public boolean addAll(Collection<?> var1) {
      return this.list.addAll(var1);
   }

   @Override
   public void clear() {
      this.list.clear();
   }

   @Override
   public Object clone() {
      return new JSONArray(new ArrayList<>(this.list));
   }

   @Override
   public boolean contains(Object var1) {
      return this.list.contains(var1);
   }

   @Override
   public boolean containsAll(Collection<?> var1) {
      return this.list.containsAll(var1);
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else {
         return var1 instanceof JSONArray ? this.list.equals(((JSONArray)var1).list) : this.list.equals(var1);
      }
   }

   public JSONArray fluentAdd(int var1, Object var2) {
      this.list.add(var1, var2);
      return this;
   }

   public JSONArray fluentAdd(Object var1) {
      this.list.add(var1);
      return this;
   }

   public JSONArray fluentAddAll(int var1, Collection<?> var2) {
      this.list.addAll(var1, var2);
      return this;
   }

   public JSONArray fluentAddAll(Collection<?> var1) {
      this.list.addAll(var1);
      return this;
   }

   public JSONArray fluentClear() {
      this.list.clear();
      return this;
   }

   public JSONArray fluentRemove(int var1) {
      this.list.remove(var1);
      return this;
   }

   public JSONArray fluentRemove(Object var1) {
      this.list.remove(var1);
      return this;
   }

   public JSONArray fluentRemoveAll(Collection<?> var1) {
      this.list.removeAll(var1);
      return this;
   }

   public JSONArray fluentRetainAll(Collection<?> var1) {
      this.list.retainAll(var1);
      return this;
   }

   public JSONArray fluentSet(int var1, Object var2) {
      this.set(var1, var2);
      return this;
   }

   @Override
   public Object get(int var1) {
      return this.list.get(var1);
   }

   public BigDecimal getBigDecimal(int var1) {
      return TypeUtils.castToBigDecimal(this.get(var1));
   }

   public BigInteger getBigInteger(int var1) {
      return TypeUtils.castToBigInteger(this.get(var1));
   }

   public Boolean getBoolean(int var1) {
      Object var2 = this.get(var1);
      return var2 == null ? null : TypeUtils.castToBoolean(var2);
   }

   public boolean getBooleanValue(int var1) {
      Object var2 = this.get(var1);
      return var2 == null ? false : TypeUtils.castToBoolean(var2);
   }

   public Byte getByte(int var1) {
      return TypeUtils.castToByte(this.get(var1));
   }

   public byte getByteValue(int var1) {
      Byte var2 = TypeUtils.castToByte(this.get(var1));
      return var2 == null ? 0 : var2;
   }

   public Type getComponentType() {
      return this.componentType;
   }

   public Date getDate(int var1) {
      return TypeUtils.castToDate(this.get(var1));
   }

   public Double getDouble(int var1) {
      return TypeUtils.castToDouble(this.get(var1));
   }

   public double getDoubleValue(int var1) {
      Double var2 = TypeUtils.castToDouble(this.get(var1));
      return var2 == null ? 0.0 : var2;
   }

   public Float getFloat(int var1) {
      return TypeUtils.castToFloat(this.get(var1));
   }

   public float getFloatValue(int var1) {
      Float var2 = TypeUtils.castToFloat(this.get(var1));
      return var2 == null ? 0.0F : var2;
   }

   public int getIntValue(int var1) {
      Integer var2 = TypeUtils.castToInt(this.get(var1));
      return var2 == null ? 0 : var2;
   }

   public Integer getInteger(int var1) {
      return TypeUtils.castToInt(this.get(var1));
   }

   public JSONArray getJSONArray(int var1) {
      Object var2 = this.list.get(var1);
      if (var2 instanceof JSONArray) {
         return (JSONArray)var2;
      } else {
         return var2 instanceof List ? new JSONArray((List<Object>)var2) : (JSONArray)toJSON(var2);
      }
   }

   public JSONObject getJSONObject(int var1) {
      Object var2 = this.list.get(var1);
      if (var2 instanceof JSONObject) {
         return (JSONObject)var2;
      } else {
         return var2 instanceof Map ? new JSONObject((Map<String, Object>)var2) : (JSONObject)toJSON(var2);
      }
   }

   public Long getLong(int var1) {
      return TypeUtils.castToLong(this.get(var1));
   }

   public long getLongValue(int var1) {
      Long var2 = TypeUtils.castToLong(this.get(var1));
      return var2 == null ? 0L : var2;
   }

   public <T> T getObject(int var1, Class<T> var2) {
      return TypeUtils.castToJavaBean(this.list.get(var1), var2);
   }

   public <T> T getObject(int var1, Type var2) {
      Object var3 = this.list.get(var1);
      return var2 instanceof Class ? TypeUtils.castToJavaBean(var3, (Class<T>)var2) : JSON.parseObject(JSON.toJSONString(var3), var2);
   }

   public Object getRelatedArray() {
      return this.relatedArray;
   }

   public Short getShort(int var1) {
      return TypeUtils.castToShort(this.get(var1));
   }

   public short getShortValue(int var1) {
      Short var2 = TypeUtils.castToShort(this.get(var1));
      return var2 == null ? 0 : var2;
   }

   public Object getSqlDate(int var1) {
      return TypeUtils.castToSqlDate(this.get(var1));
   }

   public String getString(int var1) {
      return TypeUtils.castToString(this.get(var1));
   }

   public Object getTimestamp(int var1) {
      return TypeUtils.castToTimestamp(this.get(var1));
   }

   @Override
   public int hashCode() {
      return this.list.hashCode();
   }

   @Override
   public int indexOf(Object var1) {
      return this.list.indexOf(var1);
   }

   @Override
   public boolean isEmpty() {
      return this.list.isEmpty();
   }

   @Override
   public Iterator<Object> iterator() {
      return this.list.iterator();
   }

   @Override
   public int lastIndexOf(Object var1) {
      return this.list.lastIndexOf(var1);
   }

   @Override
   public ListIterator<Object> listIterator() {
      return this.list.listIterator();
   }

   @Override
   public ListIterator<Object> listIterator(int var1) {
      return this.list.listIterator(var1);
   }

   @Override
   public Object remove(int var1) {
      return this.list.remove(var1);
   }

   @Override
   public boolean remove(Object var1) {
      return this.list.remove(var1);
   }

   @Override
   public boolean removeAll(Collection<?> var1) {
      return this.list.removeAll(var1);
   }

   @Override
   public boolean retainAll(Collection<?> var1) {
      return this.list.retainAll(var1);
   }

   @Override
   public Object set(int var1, Object var2) {
      if (var1 == -1) {
         this.list.add(var2);
         return null;
      } else if (this.list.size() > var1) {
         return this.list.set(var1, var2);
      } else {
         for (int var3 = this.list.size(); var3 < var1; var3++) {
            this.list.add(null);
         }

         this.list.add(var2);
         return null;
      }
   }

   public void setComponentType(Type var1) {
      this.componentType = var1;
   }

   public void setRelatedArray(Object var1) {
      this.relatedArray = var1;
   }

   @Override
   public int size() {
      return this.list.size();
   }

   @Override
   public List<Object> subList(int var1, int var2) {
      return this.list.subList(var1, var2);
   }

   @Override
   public Object[] toArray() {
      return this.list.toArray();
   }

   @Override
   public <T> T[] toArray(T[] var1) {
      return (T[])this.list.toArray(var1);
   }

   public <T> List<T> toJavaList(Class<T> var1) {
      ArrayList var3 = new ArrayList(this.size());
      ParserConfig var4 = ParserConfig.getGlobalInstance();
      Iterator var2 = this.iterator();

      while (var2.hasNext()) {
         var3.add(TypeUtils.cast(var2.next(), var1, var4));
      }

      return var3;
   }
}
