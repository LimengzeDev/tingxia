package io.objectbox;

import io.objectbox.converter.PropertyConverter;
import io.objectbox.exception.DbException;
import io.objectbox.query.PropertyQueryCondition;
import io.objectbox.query.PropertyQueryConditionImpl;
import io.objectbox.query.QueryBuilder;
import java.io.Serializable;
import java.util.Collection;
import java.util.Date;
import javax.annotation.Nullable;

public class Property<ENTITY> implements Serializable {
   private static final long serialVersionUID = 8613291105982758093L;
   public final Class<? extends PropertyConverter> converterClass;
   public final Class<?> customType;
   public final String dbName;
   public final EntityInfo<ENTITY> entity;
   public final int id;
   private boolean idVerified;
   public final boolean isId;
   public final boolean isVirtual;
   public final String name;
   public final int ordinal;
   public final Class<?> type;

   public Property(EntityInfo<ENTITY> var1, int var2, int var3, Class<?> var4, String var5) {
      this(var1, var2, var3, var4, var5, false, var5, null, null);
   }

   public Property(EntityInfo<ENTITY> var1, int var2, int var3, Class<?> var4, String var5, boolean var6) {
      this(var1, var2, var3, var4, var5, false, var6, var5, null, null);
   }

   public Property(EntityInfo<ENTITY> var1, int var2, int var3, Class<?> var4, String var5, boolean var6, @Nullable String var7) {
      this(var1, var2, var3, var4, var5, var6, var7, null, null);
   }

   public Property(
      EntityInfo<ENTITY> var1,
      int var2,
      int var3,
      Class<?> var4,
      String var5,
      boolean var6,
      @Nullable String var7,
      @Nullable Class<? extends PropertyConverter> var8,
      @Nullable Class<?> var9
   ) {
      this(var1, var2, var3, var4, var5, var6, false, var7, var8, var9);
   }

   public Property(
      EntityInfo<ENTITY> var1,
      int var2,
      int var3,
      Class<?> var4,
      String var5,
      boolean var6,
      boolean var7,
      @Nullable String var8,
      @Nullable Class<? extends PropertyConverter> var9,
      @Nullable Class<?> var10
   ) {
      this.entity = var1;
      this.ordinal = var2;
      this.id = var3;
      this.type = var4;
      this.name = var5;
      this.isId = var6;
      this.isVirtual = var7;
      this.dbName = var8;
      this.converterClass = var9;
      this.customType = var10;
   }

   private void checkNotStringArray() {
      if (String[].class == this.type) {
         throw new IllegalArgumentException("For a String[] property use containsElement() instead.");
      }
   }

   public PropertyQueryCondition<ENTITY> between(double var1, double var3) {
      return new PropertyQueryConditionImpl.DoubleDoubleCondition<>(this, PropertyQueryConditionImpl.DoubleDoubleCondition.Operation.BETWEEN, var1, var3);
   }

   public PropertyQueryCondition<ENTITY> between(int var1, int var2) {
      return this.between((long)var1, (long)var2);
   }

   public PropertyQueryCondition<ENTITY> between(long var1, long var3) {
      return new PropertyQueryConditionImpl.LongLongCondition<>(this, PropertyQueryConditionImpl.LongLongCondition.Operation.BETWEEN, var1, var3);
   }

   public PropertyQueryCondition<ENTITY> between(Date var1, Date var2) {
      return new PropertyQueryConditionImpl.LongLongCondition<>(this, PropertyQueryConditionImpl.LongLongCondition.Operation.BETWEEN, var1, var2);
   }

   public PropertyQueryCondition<ENTITY> between(short var1, short var2) {
      return this.between((long)var1, (long)var2);
   }

   public PropertyQueryCondition<ENTITY> contains(String var1) {
      this.checkNotStringArray();
      return new PropertyQueryConditionImpl.StringCondition<>(this, PropertyQueryConditionImpl.StringCondition.Operation.CONTAINS, var1);
   }

   public PropertyQueryCondition<ENTITY> contains(String var1, QueryBuilder.StringOrder var2) {
      this.checkNotStringArray();
      return new PropertyQueryConditionImpl.StringCondition<>(this, PropertyQueryConditionImpl.StringCondition.Operation.CONTAINS, var1, var2);
   }

   public PropertyQueryCondition<ENTITY> containsElement(String var1) {
      return new PropertyQueryConditionImpl.StringCondition<>(this, PropertyQueryConditionImpl.StringCondition.Operation.CONTAINS_ELEMENT, var1);
   }

   public PropertyQueryCondition<ENTITY> containsElement(String var1, QueryBuilder.StringOrder var2) {
      return new PropertyQueryConditionImpl.StringCondition<>(this, PropertyQueryConditionImpl.StringCondition.Operation.CONTAINS_ELEMENT, var1, var2);
   }

   public PropertyQueryCondition<ENTITY> containsKeyValue(String var1, String var2) {
      return new PropertyQueryConditionImpl.StringStringCondition<>(
         this, PropertyQueryConditionImpl.StringStringCondition.Operation.CONTAINS_KEY_VALUE, var1, var2, QueryBuilder.StringOrder.CASE_SENSITIVE
      );
   }

   public PropertyQueryCondition<ENTITY> containsKeyValue(String var1, String var2, QueryBuilder.StringOrder var3) {
      return new PropertyQueryConditionImpl.StringStringCondition<>(
         this, PropertyQueryConditionImpl.StringStringCondition.Operation.CONTAINS_KEY_VALUE, var1, var2, var3
      );
   }

   public PropertyQueryCondition<ENTITY> endsWith(String var1) {
      return new PropertyQueryConditionImpl.StringCondition<>(this, PropertyQueryConditionImpl.StringCondition.Operation.ENDS_WITH, var1);
   }

   public PropertyQueryCondition<ENTITY> endsWith(String var1, QueryBuilder.StringOrder var2) {
      return new PropertyQueryConditionImpl.StringCondition<>(this, PropertyQueryConditionImpl.StringCondition.Operation.ENDS_WITH, var1, var2);
   }

   @Deprecated
   public PropertyQueryCondition<ENTITY> eq(Object var1) {
      if (var1 instanceof Long) {
         return this.equal((Long)var1);
      } else if (var1 instanceof Integer) {
         return this.equal((Integer)var1);
      } else if (var1 instanceof String) {
         return this.equal((String)var1);
      } else {
         throw new IllegalArgumentException("Only LONG, INTEGER or STRING values are supported.");
      }
   }

   public PropertyQueryCondition<ENTITY> equal(double var1, double var3) {
      return new PropertyQueryConditionImpl.DoubleDoubleCondition<>(
         this, PropertyQueryConditionImpl.DoubleDoubleCondition.Operation.BETWEEN, var1 - var3, var1 + var3
      );
   }

   public PropertyQueryCondition<ENTITY> equal(int var1) {
      return this.equal((long)var1);
   }

   public PropertyQueryCondition<ENTITY> equal(long var1) {
      return new PropertyQueryConditionImpl.LongCondition<>(this, PropertyQueryConditionImpl.LongCondition.Operation.EQUAL, var1);
   }

   public PropertyQueryCondition<ENTITY> equal(String var1) {
      return new PropertyQueryConditionImpl.StringCondition<>(this, PropertyQueryConditionImpl.StringCondition.Operation.EQUAL, var1);
   }

   public PropertyQueryCondition<ENTITY> equal(String var1, QueryBuilder.StringOrder var2) {
      return new PropertyQueryConditionImpl.StringCondition<>(this, PropertyQueryConditionImpl.StringCondition.Operation.EQUAL, var1, var2);
   }

   public PropertyQueryCondition<ENTITY> equal(Date var1) {
      return new PropertyQueryConditionImpl.LongCondition<>(this, PropertyQueryConditionImpl.LongCondition.Operation.EQUAL, var1);
   }

   public PropertyQueryCondition<ENTITY> equal(short var1) {
      return this.equal((long)var1);
   }

   public PropertyQueryCondition<ENTITY> equal(boolean var1) {
      return new PropertyQueryConditionImpl.LongCondition<>(this, PropertyQueryConditionImpl.LongCondition.Operation.EQUAL, var1);
   }

   public PropertyQueryCondition<ENTITY> equal(byte[] var1) {
      return new PropertyQueryConditionImpl.ByteArrayCondition<>(this, PropertyQueryConditionImpl.ByteArrayCondition.Operation.EQUAL, var1);
   }

   public int getEntityId() {
      return this.entity.getEntityId();
   }

   public int getId() {
      int var1 = this.id;
      if (var1 > 0) {
         return var1;
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append("Illegal property ID ");
         var2.append(this.id);
         var2.append(" for ");
         var2.append(this);
         throw new IllegalStateException(var2.toString());
      }
   }

   public PropertyQueryCondition<ENTITY> greater(double var1) {
      return new PropertyQueryConditionImpl.DoubleCondition<>(this, PropertyQueryConditionImpl.DoubleCondition.Operation.GREATER, var1);
   }

   public PropertyQueryCondition<ENTITY> greater(int var1) {
      return this.greater((long)var1);
   }

   public PropertyQueryCondition<ENTITY> greater(long var1) {
      return new PropertyQueryConditionImpl.LongCondition<>(this, PropertyQueryConditionImpl.LongCondition.Operation.GREATER, var1);
   }

   public PropertyQueryCondition<ENTITY> greater(String var1) {
      return new PropertyQueryConditionImpl.StringCondition<>(this, PropertyQueryConditionImpl.StringCondition.Operation.GREATER, var1);
   }

   public PropertyQueryCondition<ENTITY> greater(String var1, QueryBuilder.StringOrder var2) {
      return new PropertyQueryConditionImpl.StringCondition<>(this, PropertyQueryConditionImpl.StringCondition.Operation.GREATER, var1, var2);
   }

   public PropertyQueryCondition<ENTITY> greater(Date var1) {
      return new PropertyQueryConditionImpl.LongCondition<>(this, PropertyQueryConditionImpl.LongCondition.Operation.GREATER, var1);
   }

   public PropertyQueryCondition<ENTITY> greater(short var1) {
      return this.greater((long)var1);
   }

   public PropertyQueryCondition<ENTITY> greater(byte[] var1) {
      return new PropertyQueryConditionImpl.ByteArrayCondition<>(this, PropertyQueryConditionImpl.ByteArrayCondition.Operation.GREATER, var1);
   }

   public PropertyQueryCondition<ENTITY> greaterOrEqual(double var1) {
      return new PropertyQueryConditionImpl.DoubleCondition<>(this, PropertyQueryConditionImpl.DoubleCondition.Operation.GREATER_OR_EQUAL, var1);
   }

   public PropertyQueryCondition<ENTITY> greaterOrEqual(int var1) {
      return this.greaterOrEqual((long)var1);
   }

   public PropertyQueryCondition<ENTITY> greaterOrEqual(long var1) {
      return new PropertyQueryConditionImpl.LongCondition<>(this, PropertyQueryConditionImpl.LongCondition.Operation.GREATER_OR_EQUAL, var1);
   }

   public PropertyQueryCondition<ENTITY> greaterOrEqual(String var1, QueryBuilder.StringOrder var2) {
      return new PropertyQueryConditionImpl.StringCondition<>(this, PropertyQueryConditionImpl.StringCondition.Operation.GREATER_OR_EQUAL, var1, var2);
   }

   public PropertyQueryCondition<ENTITY> greaterOrEqual(Date var1) {
      return new PropertyQueryConditionImpl.LongCondition<>(this, PropertyQueryConditionImpl.LongCondition.Operation.GREATER_OR_EQUAL, var1);
   }

   public PropertyQueryCondition<ENTITY> greaterOrEqual(short var1) {
      return this.greaterOrEqual((long)var1);
   }

   public PropertyQueryCondition<ENTITY> greaterOrEqual(byte[] var1) {
      return new PropertyQueryConditionImpl.ByteArrayCondition<>(this, PropertyQueryConditionImpl.ByteArrayCondition.Operation.GREATER_OR_EQUAL, var1);
   }

   @Deprecated
   public PropertyQueryCondition<ENTITY> gt(Object var1) {
      if (var1 instanceof Long) {
         return this.greater((Long)var1);
      } else if (var1 instanceof Integer) {
         return this.greater((Integer)var1);
      } else if (var1 instanceof Double) {
         return this.greater((Double)var1);
      } else if (var1 instanceof Float) {
         return this.greater((double)((Float)var1).floatValue());
      } else {
         throw new IllegalArgumentException("Only LONG, INTEGER, DOUBLE or FLOAT values are supported.");
      }
   }

   @Deprecated
   public PropertyQueryCondition<ENTITY> in(Collection<?> var1) {
      return this.in(var1.toArray());
   }

   @Deprecated
   public PropertyQueryCondition<ENTITY> in(Object... var1) {
      byte var3 = 0;
      int var2 = 0;
      if (var1[0] instanceof Long) {
         long[] var6;
         for (var6 = new long[var1.length]; var2 < var1.length; var2++) {
            var6[var2] = (Long)var1[var2];
         }

         return this.oneOf(var6);
      } else if (!(var1[0] instanceof Integer)) {
         throw new IllegalArgumentException("The IN condition only supports LONG or INTEGER values.");
      } else {
         int[] var4 = new int[var1.length];

         for (int var5 = var3; var5 < var1.length; var5++) {
            var4[var5] = (Integer)var1[var5];
         }

         return this.oneOf(var4);
      }
   }

   boolean isIdVerified() {
      return this.idVerified;
   }

   @Deprecated
   public PropertyQueryCondition<ENTITY> isNotNull() {
      return this.notNull();
   }

   public PropertyQueryCondition<ENTITY> isNull() {
      return new PropertyQueryConditionImpl.NullCondition<>(this, PropertyQueryConditionImpl.NullCondition.Operation.IS_NULL);
   }

   public PropertyQueryCondition<ENTITY> less(double var1) {
      return new PropertyQueryConditionImpl.DoubleCondition<>(this, PropertyQueryConditionImpl.DoubleCondition.Operation.LESS, var1);
   }

   public PropertyQueryCondition<ENTITY> less(int var1) {
      return this.less((long)var1);
   }

   public PropertyQueryCondition<ENTITY> less(long var1) {
      return new PropertyQueryConditionImpl.LongCondition<>(this, PropertyQueryConditionImpl.LongCondition.Operation.LESS, var1);
   }

   public PropertyQueryCondition<ENTITY> less(String var1) {
      return new PropertyQueryConditionImpl.StringCondition<>(this, PropertyQueryConditionImpl.StringCondition.Operation.LESS, var1);
   }

   public PropertyQueryCondition<ENTITY> less(String var1, QueryBuilder.StringOrder var2) {
      return new PropertyQueryConditionImpl.StringCondition<>(this, PropertyQueryConditionImpl.StringCondition.Operation.LESS, var1, var2);
   }

   public PropertyQueryCondition<ENTITY> less(Date var1) {
      return new PropertyQueryConditionImpl.LongCondition<>(this, PropertyQueryConditionImpl.LongCondition.Operation.LESS, var1);
   }

   public PropertyQueryCondition<ENTITY> less(short var1) {
      return this.less((long)var1);
   }

   public PropertyQueryCondition<ENTITY> less(byte[] var1) {
      return new PropertyQueryConditionImpl.ByteArrayCondition<>(this, PropertyQueryConditionImpl.ByteArrayCondition.Operation.LESS, var1);
   }

   public PropertyQueryCondition<ENTITY> lessOrEqual(double var1) {
      return new PropertyQueryConditionImpl.DoubleCondition<>(this, PropertyQueryConditionImpl.DoubleCondition.Operation.LESS_OR_EQUAL, var1);
   }

   public PropertyQueryCondition<ENTITY> lessOrEqual(int var1) {
      return this.lessOrEqual((long)var1);
   }

   public PropertyQueryCondition<ENTITY> lessOrEqual(long var1) {
      return new PropertyQueryConditionImpl.LongCondition<>(this, PropertyQueryConditionImpl.LongCondition.Operation.LESS_OR_EQUAL, var1);
   }

   public PropertyQueryCondition<ENTITY> lessOrEqual(String var1, QueryBuilder.StringOrder var2) {
      return new PropertyQueryConditionImpl.StringCondition<>(this, PropertyQueryConditionImpl.StringCondition.Operation.LESS_OR_EQUAL, var1, var2);
   }

   public PropertyQueryCondition<ENTITY> lessOrEqual(Date var1) {
      return new PropertyQueryConditionImpl.LongCondition<>(this, PropertyQueryConditionImpl.LongCondition.Operation.LESS_OR_EQUAL, var1);
   }

   public PropertyQueryCondition<ENTITY> lessOrEqual(short var1) {
      return this.lessOrEqual((long)var1);
   }

   public PropertyQueryCondition<ENTITY> lessOrEqual(byte[] var1) {
      return new PropertyQueryConditionImpl.ByteArrayCondition<>(this, PropertyQueryConditionImpl.ByteArrayCondition.Operation.LESS_OR_EQUAL, var1);
   }

   @Deprecated
   public PropertyQueryCondition<ENTITY> lt(Object var1) {
      if (var1 instanceof Long) {
         return this.less((Long)var1);
      } else if (var1 instanceof Integer) {
         return this.less((Integer)var1);
      } else if (var1 instanceof Double) {
         return this.less((Double)var1);
      } else if (var1 instanceof Float) {
         return this.less((double)((Float)var1).floatValue());
      } else {
         throw new IllegalArgumentException("Only LONG, INTEGER, DOUBLE or FLOAT values are supported.");
      }
   }

   @Deprecated
   public PropertyQueryCondition<ENTITY> notEq(Object var1) {
      if (var1 instanceof Long) {
         return this.notEqual((Long)var1);
      } else if (var1 instanceof Integer) {
         return this.notEqual((Integer)var1);
      } else if (var1 instanceof String) {
         return this.notEqual((String)var1);
      } else {
         throw new IllegalArgumentException("Only LONG, INTEGER or STRING values are supported.");
      }
   }

   public PropertyQueryCondition<ENTITY> notEqual(int var1) {
      return this.notEqual((long)var1);
   }

   public PropertyQueryCondition<ENTITY> notEqual(long var1) {
      return new PropertyQueryConditionImpl.LongCondition<>(this, PropertyQueryConditionImpl.LongCondition.Operation.NOT_EQUAL, var1);
   }

   public PropertyQueryCondition<ENTITY> notEqual(String var1) {
      return new PropertyQueryConditionImpl.StringCondition<>(this, PropertyQueryConditionImpl.StringCondition.Operation.NOT_EQUAL, var1);
   }

   public PropertyQueryCondition<ENTITY> notEqual(String var1, QueryBuilder.StringOrder var2) {
      return new PropertyQueryConditionImpl.StringCondition<>(this, PropertyQueryConditionImpl.StringCondition.Operation.NOT_EQUAL, var1, var2);
   }

   public PropertyQueryCondition<ENTITY> notEqual(Date var1) {
      return new PropertyQueryConditionImpl.LongCondition<>(this, PropertyQueryConditionImpl.LongCondition.Operation.NOT_EQUAL, var1);
   }

   public PropertyQueryCondition<ENTITY> notEqual(short var1) {
      return this.notEqual((long)var1);
   }

   public PropertyQueryCondition<ENTITY> notEqual(boolean var1) {
      return new PropertyQueryConditionImpl.LongCondition<>(this, PropertyQueryConditionImpl.LongCondition.Operation.NOT_EQUAL, var1);
   }

   public PropertyQueryCondition<ENTITY> notNull() {
      return new PropertyQueryConditionImpl.NullCondition<>(this, PropertyQueryConditionImpl.NullCondition.Operation.NOT_NULL);
   }

   public PropertyQueryCondition<ENTITY> notOneOf(int[] var1) {
      return new PropertyQueryConditionImpl.IntArrayCondition<>(this, PropertyQueryConditionImpl.IntArrayCondition.Operation.NOT_IN, var1);
   }

   public PropertyQueryCondition<ENTITY> notOneOf(long[] var1) {
      return new PropertyQueryConditionImpl.LongArrayCondition<>(this, PropertyQueryConditionImpl.LongArrayCondition.Operation.NOT_IN, var1);
   }

   public PropertyQueryCondition<ENTITY> oneOf(int[] var1) {
      return new PropertyQueryConditionImpl.IntArrayCondition<>(this, PropertyQueryConditionImpl.IntArrayCondition.Operation.IN, var1);
   }

   public PropertyQueryCondition<ENTITY> oneOf(long[] var1) {
      return new PropertyQueryConditionImpl.LongArrayCondition<>(this, PropertyQueryConditionImpl.LongArrayCondition.Operation.IN, var1);
   }

   public PropertyQueryCondition<ENTITY> oneOf(String[] var1) {
      return new PropertyQueryConditionImpl.StringArrayCondition<>(this, PropertyQueryConditionImpl.StringArrayCondition.Operation.IN, var1);
   }

   public PropertyQueryCondition<ENTITY> oneOf(String[] var1, QueryBuilder.StringOrder var2) {
      return new PropertyQueryConditionImpl.StringArrayCondition<>(this, PropertyQueryConditionImpl.StringArrayCondition.Operation.IN, var1, var2);
   }

   public PropertyQueryCondition<ENTITY> startsWith(String var1) {
      return new PropertyQueryConditionImpl.StringCondition<>(this, PropertyQueryConditionImpl.StringCondition.Operation.STARTS_WITH, var1);
   }

   public PropertyQueryCondition<ENTITY> startsWith(String var1, QueryBuilder.StringOrder var2) {
      return new PropertyQueryConditionImpl.StringCondition<>(this, PropertyQueryConditionImpl.StringCondition.Operation.STARTS_WITH, var1, var2);
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("Property \"");
      var1.append(this.name);
      var1.append("\" (ID: ");
      var1.append(this.id);
      var1.append(")");
      return var1.toString();
   }

   void verifyId(int var1) {
      int var2 = this.id;
      if (var2 > 0) {
         if (var2 == var1) {
            this.idVerified = true;
         } else {
            StringBuilder var4 = new StringBuilder();
            var4.append(this);
            var4.append(" does not match ID in DB: ");
            var4.append(var1);
            throw new DbException(var4.toString());
         }
      } else {
         StringBuilder var3 = new StringBuilder();
         var3.append("Illegal property ID ");
         var3.append(this.id);
         var3.append(" for ");
         var3.append(this);
         throw new IllegalStateException(var3.toString());
      }
   }
}
