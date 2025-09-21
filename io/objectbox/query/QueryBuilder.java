package io.objectbox.query;

import io.objectbox.Box;
import io.objectbox.EntityInfo;
import io.objectbox.Property;
import io.objectbox.exception.DbException;
import io.objectbox.relation.RelationInfo;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import javax.annotation.Nullable;

public class QueryBuilder<T> {
   public static final int CASE_SENSITIVE = 2;
   public static final int DESCENDING = 1;
   public static final int NULLS_LAST = 8;
   public static final int NULLS_ZERO = 16;
   public static final int UNSIGNED = 4;
   private final Box<T> box;
   private QueryBuilder.Operator combineNextWith = QueryBuilder.Operator.NONE;
   @Nullable
   private Comparator<T> comparator;
   @Nullable
   private List<EagerRelation<T, ?>> eagerRelations;
   @Nullable
   private QueryFilter<T> filter;
   private long handle;
   private final boolean isSubQuery;
   private long lastCondition;
   private long lastPropertyCondition;
   private final long storeHandle;

   private QueryBuilder(long var1, long var3) {
      this.box = null;
      this.storeHandle = var1;
      this.handle = var3;
      this.isSubQuery = true;
   }

   public QueryBuilder(Box<T> var1, long var2, String var4) {
      this.box = var1;
      this.storeHandle = var2;
      var2 = this.nativeCreate(var2, var4);
      this.handle = var2;
      if (var2 != 0L) {
         this.isSubQuery = false;
      } else {
         throw new DbException("Could not create native query builder");
      }
   }

   private void checkCombineCondition(long var1) {
      if (this.combineNextWith != QueryBuilder.Operator.NONE) {
         boolean var3;
         if (this.combineNextWith == QueryBuilder.Operator.OR) {
            var3 = true;
         } else {
            var3 = false;
         }

         this.lastCondition = this.nativeCombine(this.handle, this.lastCondition, var1, var3);
         this.combineNextWith = QueryBuilder.Operator.NONE;
      } else {
         this.lastCondition = var1;
      }

      this.lastPropertyCondition = var1;
   }

   private void checkNoOperatorPending() {
      if (this.combineNextWith != QueryBuilder.Operator.NONE) {
         throw new IllegalStateException("Another operator is pending. Use operators like and() and or() only between two conditions.");
      }
   }

   private void combineOperator(QueryBuilder.Operator var1) {
      this.verifyHandle();
      if (this.lastCondition != 0L) {
         this.checkNoOperatorPending();
         this.combineNextWith = var1;
      } else {
         throw new IllegalStateException("No previous condition. Use operators like and() and or() only between two conditions.");
      }
   }

   private <TARGET> QueryBuilder<TARGET> link(RelationInfo<?, ?> var1, EntityInfo<?> var2, EntityInfo<?> var3, boolean var4) {
      int var5;
      if (var1.targetIdProperty != null) {
         var5 = var1.targetIdProperty.id;
      } else {
         var5 = 0;
      }

      int var6;
      if (var1.targetRelationId != 0) {
         var6 = var1.targetRelationId;
      } else {
         var6 = var1.relationId;
      }

      long var7 = this.nativeLink(this.handle, this.storeHandle, var2.getEntityId(), var3.getEntityId(), var5, var6, var4);
      return new QueryBuilder(this.storeHandle, var7);
   }

   private native long nativeBetween(long var1, int var3, double var4, double var6);

   private native long nativeBetween(long var1, int var3, long var4, long var6);

   private native long nativeBuild(long var1);

   private native long nativeCombine(long var1, long var3, long var5, boolean var7);

   private native long nativeContains(long var1, int var3, String var4, boolean var5);

   private native long nativeContainsElement(long var1, int var3, String var4, boolean var5);

   private native long nativeContainsKeyValue(long var1, int var3, String var4, String var5, boolean var6);

   private native long nativeCreate(long var1, String var3);

   private native void nativeDestroy(long var1);

   private native long nativeEndsWith(long var1, int var3, String var4, boolean var5);

   private native long nativeEqual(long var1, int var3, long var4);

   private native long nativeEqual(long var1, int var3, String var4, boolean var5);

   private native long nativeEqual(long var1, int var3, byte[] var4);

   private native long nativeGreater(long var1, int var3, double var4, boolean var6);

   private native long nativeGreater(long var1, int var3, long var4, boolean var6);

   private native long nativeGreater(long var1, int var3, String var4, boolean var5, boolean var6);

   private native long nativeGreater(long var1, int var3, byte[] var4, boolean var5);

   private native long nativeIn(long var1, int var3, int[] var4, boolean var5);

   private native long nativeIn(long var1, int var3, long[] var4, boolean var5);

   private native long nativeIn(long var1, int var3, String[] var4, boolean var5);

   private native long nativeLess(long var1, int var3, double var4, boolean var6);

   private native long nativeLess(long var1, int var3, long var4, boolean var6);

   private native long nativeLess(long var1, int var3, String var4, boolean var5, boolean var6);

   private native long nativeLess(long var1, int var3, byte[] var4, boolean var5);

   private native long nativeLink(long var1, long var3, int var5, int var6, int var7, int var8, boolean var9);

   private native long nativeNotEqual(long var1, int var3, long var4);

   private native long nativeNotEqual(long var1, int var3, String var4, boolean var5);

   private native long nativeNotNull(long var1, int var3);

   private native long nativeNull(long var1, int var3);

   private native void nativeOrder(long var1, int var3, int var4);

   private native long nativeRelationCount(long var1, long var3, int var5, int var6, int var7);

   private native void nativeSetParameterAlias(long var1, String var3);

   private native long nativeStartsWith(long var1, int var3, String var4, boolean var5);

   private void verifyHandle() {
      if (this.handle == 0L) {
         throw new IllegalStateException("This QueryBuilder has already been closed. Please use a new instance.");
      }
   }

   private void verifyNotSubQuery() {
      if (this.isSubQuery) {
         throw new IllegalStateException("This call is not supported on sub query builders (links)");
      }
   }

   public QueryBuilder<T> and() {
      this.combineOperator(QueryBuilder.Operator.AND);
      return this;
   }

   public QueryBuilder<T> apply(QueryCondition<T> var1) {
      ((QueryConditionImpl)var1).apply(this);
      return this;
   }

   public <TARGET> QueryBuilder<TARGET> backlink(RelationInfo<TARGET, ?> var1) {
      if (!var1.isBacklink()) {
         return this.link(var1, var1.sourceInfo, var1.sourceInfo, true);
      } else {
         throw new IllegalArgumentException("Double backlink: The relation is already a backlink, please use a regular link on the original relation instead.");
      }
   }

   public QueryBuilder<T> between(Property<T> var1, double var2, double var4) {
      this.verifyHandle();
      this.checkCombineCondition(this.nativeBetween(this.handle, var1.getId(), var2, var4));
      return this;
   }

   public QueryBuilder<T> between(Property<T> var1, long var2, long var4) {
      this.verifyHandle();
      this.checkCombineCondition(this.nativeBetween(this.handle, var1.getId(), var2, var4));
      return this;
   }

   public QueryBuilder<T> between(Property<T> var1, Date var2, Date var3) {
      this.verifyHandle();
      this.checkCombineCondition(this.nativeBetween(this.handle, var1.getId(), var2.getTime(), var3.getTime()));
      return this;
   }

   public Query<T> build() {
      this.verifyNotSubQuery();
      this.verifyHandle();
      if (this.combineNextWith == QueryBuilder.Operator.NONE) {
         long var1 = this.nativeBuild(this.handle);
         if (var1 != 0L) {
            Query var3 = new Query<>(this.box, var1, this.eagerRelations, this.filter, this.comparator);
            this.close();
            return var3;
         } else {
            throw new DbException("Could not create native query");
         }
      } else {
         throw new IllegalStateException("Incomplete logic condition. Use or()/and() between two conditions only.");
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void close() {
      synchronized (this){} // $VF: monitorenter 

      label59: {
         Throwable var10000;
         label63: {
            long var1;
            try {
               var1 = this.handle;
            } catch (Throwable var9) {
               var10000 = var9;
               boolean var10001 = false;
               break label63;
            }

            if (var1 == 0L) {
               break label59;
            }

            label54:
            try {
               this.handle = 0L;
               if (!this.isSubQuery) {
                  this.nativeDestroy(var1);
               }
               break label59;
            } catch (Throwable var8) {
               var10000 = var8;
               boolean var10 = false;
               break label54;
            }
         }

         Throwable var3 = var10000;
         // $VF: monitorexit
         throw var3;
      }

      // $VF: monitorexit
   }

   public QueryBuilder<T> contains(Property<T> var1, String var2, QueryBuilder.StringOrder var3) {
      if (String[].class != var1.type) {
         this.verifyHandle();
         long var6 = this.handle;
         int var4 = var1.getId();
         boolean var5;
         if (var3 == QueryBuilder.StringOrder.CASE_SENSITIVE) {
            var5 = true;
         } else {
            var5 = false;
         }

         this.checkCombineCondition(this.nativeContains(var6, var4, var2, var5));
         return this;
      } else {
         throw new UnsupportedOperationException("For String[] only containsElement() is supported at this time.");
      }
   }

   public QueryBuilder<T> containsElement(Property<T> var1, String var2, QueryBuilder.StringOrder var3) {
      this.verifyHandle();
      long var6 = this.handle;
      int var4 = var1.getId();
      boolean var5;
      if (var3 == QueryBuilder.StringOrder.CASE_SENSITIVE) {
         var5 = true;
      } else {
         var5 = false;
      }

      this.checkCombineCondition(this.nativeContainsElement(var6, var4, var2, var5));
      return this;
   }

   public QueryBuilder<T> containsKeyValue(Property<T> var1, String var2, String var3, QueryBuilder.StringOrder var4) {
      this.verifyHandle();
      long var7 = this.handle;
      int var5 = var1.getId();
      boolean var6;
      if (var4 == QueryBuilder.StringOrder.CASE_SENSITIVE) {
         var6 = true;
      } else {
         var6 = false;
      }

      this.checkCombineCondition(this.nativeContainsKeyValue(var7, var5, var2, var3, var6));
      return this;
   }

   public QueryBuilder<T> eager(int var1, RelationInfo var2, @Nullable RelationInfo... var3) {
      this.verifyNotSubQuery();
      if (this.eagerRelations == null) {
         this.eagerRelations = new ArrayList<>();
      }

      this.eagerRelations.add(new EagerRelation<>(var1, var2));
      if (var3 != null) {
         for (RelationInfo var6 : var3) {
            this.eagerRelations.add(new EagerRelation<>(var1, var6));
         }
      }

      return this;
   }

   public QueryBuilder<T> eager(RelationInfo var1, RelationInfo... var2) {
      return this.eager(0, var1, var2);
   }

   public QueryBuilder<T> endsWith(Property<T> var1, String var2, QueryBuilder.StringOrder var3) {
      this.verifyHandle();
      long var5 = this.handle;
      int var4 = var1.getId();
      boolean var7;
      if (var3 == QueryBuilder.StringOrder.CASE_SENSITIVE) {
         var7 = true;
      } else {
         var7 = false;
      }

      this.checkCombineCondition(this.nativeEndsWith(var5, var4, var2, var7));
      return this;
   }

   public QueryBuilder<T> equal(Property<T> var1, double var2, double var4) {
      return this.between(var1, var2 - var4, var2 + var4);
   }

   public QueryBuilder<T> equal(Property<T> var1, long var2) {
      this.verifyHandle();
      this.checkCombineCondition(this.nativeEqual(this.handle, var1.getId(), var2));
      return this;
   }

   public QueryBuilder<T> equal(Property<T> var1, String var2, QueryBuilder.StringOrder var3) {
      this.verifyHandle();
      long var6 = this.handle;
      int var4 = var1.getId();
      boolean var5;
      if (var3 == QueryBuilder.StringOrder.CASE_SENSITIVE) {
         var5 = true;
      } else {
         var5 = false;
      }

      this.checkCombineCondition(this.nativeEqual(var6, var4, var2, var5));
      return this;
   }

   public QueryBuilder<T> equal(Property<T> var1, Date var2) {
      this.verifyHandle();
      this.checkCombineCondition(this.nativeEqual(this.handle, var1.getId(), var2.getTime()));
      return this;
   }

   public QueryBuilder<T> equal(Property<T> var1, boolean var2) {
      this.verifyHandle();
      long var6 = this.handle;
      int var3 = var1.getId();
      long var4;
      if (var2) {
         var4 = 1L;
      } else {
         var4 = 0L;
      }

      this.checkCombineCondition(this.nativeEqual(var6, var3, var4));
      return this;
   }

   public QueryBuilder<T> equal(Property<T> var1, byte[] var2) {
      this.verifyHandle();
      this.checkCombineCondition(this.nativeEqual(this.handle, var1.getId(), var2));
      return this;
   }

   public QueryBuilder<T> filter(QueryFilter<T> var1) {
      this.verifyNotSubQuery();
      if (this.filter == null) {
         this.filter = var1;
         return this;
      } else {
         throw new IllegalStateException("A filter was already defined, you can only assign one filter");
      }
   }

   @Override
   protected void finalize() throws Throwable {
      this.close();
      super.finalize();
   }

   public QueryBuilder<T> greater(Property<T> var1, double var2) {
      this.verifyHandle();
      this.checkCombineCondition(this.nativeGreater(this.handle, var1.getId(), var2, false));
      return this;
   }

   public QueryBuilder<T> greater(Property<T> var1, long var2) {
      this.verifyHandle();
      this.checkCombineCondition(this.nativeGreater(this.handle, var1.getId(), var2, false));
      return this;
   }

   public QueryBuilder<T> greater(Property<T> var1, String var2, QueryBuilder.StringOrder var3) {
      this.verifyHandle();
      long var6 = this.handle;
      int var4 = var1.getId();
      boolean var5;
      if (var3 == QueryBuilder.StringOrder.CASE_SENSITIVE) {
         var5 = true;
      } else {
         var5 = false;
      }

      this.checkCombineCondition(this.nativeGreater(var6, var4, var2, var5, false));
      return this;
   }

   public QueryBuilder<T> greater(Property<T> var1, Date var2) {
      this.verifyHandle();
      this.checkCombineCondition(this.nativeGreater(this.handle, var1.getId(), var2.getTime(), false));
      return this;
   }

   public QueryBuilder<T> greater(Property<T> var1, byte[] var2) {
      this.verifyHandle();
      this.checkCombineCondition(this.nativeGreater(this.handle, var1.getId(), var2, false));
      return this;
   }

   public QueryBuilder<T> greaterOrEqual(Property<T> var1, double var2) {
      this.verifyHandle();
      this.checkCombineCondition(this.nativeGreater(this.handle, var1.getId(), var2, true));
      return this;
   }

   public QueryBuilder<T> greaterOrEqual(Property<T> var1, long var2) {
      this.verifyHandle();
      this.checkCombineCondition(this.nativeGreater(this.handle, var1.getId(), var2, true));
      return this;
   }

   public QueryBuilder<T> greaterOrEqual(Property<T> var1, String var2, QueryBuilder.StringOrder var3) {
      this.verifyHandle();
      long var6 = this.handle;
      int var4 = var1.getId();
      boolean var5;
      if (var3 == QueryBuilder.StringOrder.CASE_SENSITIVE) {
         var5 = true;
      } else {
         var5 = false;
      }

      this.checkCombineCondition(this.nativeGreater(var6, var4, var2, var5, true));
      return this;
   }

   public QueryBuilder<T> greaterOrEqual(Property<T> var1, Date var2) {
      this.verifyHandle();
      this.checkCombineCondition(this.nativeGreater(this.handle, var1.getId(), var2.getTime(), true));
      return this;
   }

   public QueryBuilder<T> greaterOrEqual(Property<T> var1, byte[] var2) {
      this.verifyHandle();
      this.checkCombineCondition(this.nativeGreater(this.handle, var1.getId(), var2, true));
      return this;
   }

   public QueryBuilder<T> in(Property<T> var1, int[] var2) {
      this.verifyHandle();
      this.checkCombineCondition(this.nativeIn(this.handle, var1.getId(), var2, false));
      return this;
   }

   public QueryBuilder<T> in(Property<T> var1, long[] var2) {
      this.verifyHandle();
      this.checkCombineCondition(this.nativeIn(this.handle, var1.getId(), var2, false));
      return this;
   }

   public QueryBuilder<T> in(Property<T> var1, String[] var2, QueryBuilder.StringOrder var3) {
      this.verifyHandle();
      long var6 = this.handle;
      int var4 = var1.getId();
      boolean var5;
      if (var3 == QueryBuilder.StringOrder.CASE_SENSITIVE) {
         var5 = true;
      } else {
         var5 = false;
      }

      this.checkCombineCondition(this.nativeIn(var6, var4, var2, var5));
      return this;
   }

   void internalAnd(long var1, long var3) {
      this.lastCondition = this.nativeCombine(this.handle, var1, var3, false);
   }

   long internalGetLastCondition() {
      return this.lastCondition;
   }

   void internalOr(long var1, long var3) {
      this.lastCondition = this.nativeCombine(this.handle, var1, var3, true);
   }

   public QueryBuilder<T> isNull(Property<T> var1) {
      this.verifyHandle();
      this.checkCombineCondition(this.nativeNull(this.handle, var1.getId()));
      return this;
   }

   public QueryBuilder<T> less(Property<T> var1, double var2) {
      this.verifyHandle();
      this.checkCombineCondition(this.nativeLess(this.handle, var1.getId(), var2, false));
      return this;
   }

   public QueryBuilder<T> less(Property<T> var1, long var2) {
      this.verifyHandle();
      this.checkCombineCondition(this.nativeLess(this.handle, var1.getId(), var2, false));
      return this;
   }

   public QueryBuilder<T> less(Property<T> var1, String var2, QueryBuilder.StringOrder var3) {
      this.verifyHandle();
      long var6 = this.handle;
      int var4 = var1.getId();
      boolean var5;
      if (var3 == QueryBuilder.StringOrder.CASE_SENSITIVE) {
         var5 = true;
      } else {
         var5 = false;
      }

      this.checkCombineCondition(this.nativeLess(var6, var4, var2, var5, false));
      return this;
   }

   public QueryBuilder<T> less(Property<T> var1, Date var2) {
      this.verifyHandle();
      this.checkCombineCondition(this.nativeLess(this.handle, var1.getId(), var2.getTime(), false));
      return this;
   }

   public QueryBuilder<T> less(Property<T> var1, byte[] var2) {
      this.verifyHandle();
      this.checkCombineCondition(this.nativeLess(this.handle, var1.getId(), var2, false));
      return this;
   }

   public QueryBuilder<T> lessOrEqual(Property<T> var1, double var2) {
      this.verifyHandle();
      this.checkCombineCondition(this.nativeLess(this.handle, var1.getId(), var2, true));
      return this;
   }

   public QueryBuilder<T> lessOrEqual(Property<T> var1, long var2) {
      this.verifyHandle();
      this.checkCombineCondition(this.nativeLess(this.handle, var1.getId(), var2, true));
      return this;
   }

   public QueryBuilder<T> lessOrEqual(Property<T> var1, String var2, QueryBuilder.StringOrder var3) {
      this.verifyHandle();
      long var6 = this.handle;
      int var4 = var1.getId();
      boolean var5;
      if (var3 == QueryBuilder.StringOrder.CASE_SENSITIVE) {
         var5 = true;
      } else {
         var5 = false;
      }

      this.checkCombineCondition(this.nativeLess(var6, var4, var2, var5, true));
      return this;
   }

   public QueryBuilder<T> lessOrEqual(Property<T> var1, Date var2) {
      this.verifyHandle();
      this.checkCombineCondition(this.nativeLess(this.handle, var1.getId(), var2.getTime(), true));
      return this;
   }

   public QueryBuilder<T> lessOrEqual(Property<T> var1, byte[] var2) {
      this.verifyHandle();
      this.checkCombineCondition(this.nativeLess(this.handle, var1.getId(), var2, true));
      return this;
   }

   public <TARGET> QueryBuilder<TARGET> link(RelationInfo<?, TARGET> var1) {
      boolean var2 = var1.isBacklink();
      EntityInfo var3;
      if (var2) {
         var3 = var1.targetInfo;
      } else {
         var3 = var1.sourceInfo;
      }

      return this.link(var1, var3, var1.targetInfo, var2);
   }

   public QueryBuilder<T> notEqual(Property<T> var1, long var2) {
      this.verifyHandle();
      this.checkCombineCondition(this.nativeNotEqual(this.handle, var1.getId(), var2));
      return this;
   }

   public QueryBuilder<T> notEqual(Property<T> var1, String var2, QueryBuilder.StringOrder var3) {
      this.verifyHandle();
      long var6 = this.handle;
      int var4 = var1.getId();
      boolean var5;
      if (var3 == QueryBuilder.StringOrder.CASE_SENSITIVE) {
         var5 = true;
      } else {
         var5 = false;
      }

      this.checkCombineCondition(this.nativeNotEqual(var6, var4, var2, var5));
      return this;
   }

   public QueryBuilder<T> notEqual(Property<T> var1, Date var2) {
      this.verifyHandle();
      this.checkCombineCondition(this.nativeNotEqual(this.handle, var1.getId(), var2.getTime()));
      return this;
   }

   public QueryBuilder<T> notEqual(Property<T> var1, boolean var2) {
      this.verifyHandle();
      long var6 = this.handle;
      int var3 = var1.getId();
      long var4;
      if (var2) {
         var4 = 1L;
      } else {
         var4 = 0L;
      }

      this.checkCombineCondition(this.nativeNotEqual(var6, var3, var4));
      return this;
   }

   public QueryBuilder<T> notIn(Property<T> var1, int[] var2) {
      this.verifyHandle();
      this.checkCombineCondition(this.nativeIn(this.handle, var1.getId(), var2, true));
      return this;
   }

   public QueryBuilder<T> notIn(Property<T> var1, long[] var2) {
      this.verifyHandle();
      this.checkCombineCondition(this.nativeIn(this.handle, var1.getId(), var2, true));
      return this;
   }

   public QueryBuilder<T> notNull(Property<T> var1) {
      this.verifyHandle();
      this.checkCombineCondition(this.nativeNotNull(this.handle, var1.getId()));
      return this;
   }

   public QueryBuilder<T> or() {
      this.combineOperator(QueryBuilder.Operator.OR);
      return this;
   }

   public QueryBuilder<T> order(Property<T> var1) {
      return this.order(var1, 0);
   }

   public QueryBuilder<T> order(Property<T> var1, int var2) {
      this.verifyNotSubQuery();
      this.verifyHandle();
      this.checkNoOperatorPending();
      this.nativeOrder(this.handle, var1.getId(), var2);
      return this;
   }

   public QueryBuilder<T> orderDesc(Property<T> var1) {
      return this.order(var1, 1);
   }

   public QueryBuilder<T> parameterAlias(String var1) {
      this.verifyHandle();
      long var2 = this.lastPropertyCondition;
      if (var2 != 0L) {
         this.nativeSetParameterAlias(var2, var1);
         return this;
      } else {
         throw new IllegalStateException("No previous condition. Before you can assign an alias, you must first have a condition.");
      }
   }

   public QueryBuilder<T> relationCount(RelationInfo<T, ?> var1, int var2) {
      this.verifyHandle();
      this.checkCombineCondition(this.nativeRelationCount(this.handle, this.storeHandle, var1.targetInfo.getEntityId(), var1.targetIdProperty.id, var2));
      return this;
   }

   public QueryBuilder<T> sort(Comparator<T> var1) {
      this.comparator = var1;
      return this;
   }

   public QueryBuilder<T> startsWith(Property<T> var1, String var2, QueryBuilder.StringOrder var3) {
      this.verifyHandle();
      long var5 = this.handle;
      int var4 = var1.getId();
      boolean var7;
      if (var3 == QueryBuilder.StringOrder.CASE_SENSITIVE) {
         var7 = true;
      } else {
         var7 = false;
      }

      this.checkCombineCondition(this.nativeStartsWith(var5, var4, var2, var7));
      return this;
   }

   static enum Operator {
      AND,
      NONE,
      OR;
      private static final QueryBuilder.Operator[] $VALUES;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         QueryBuilder.Operator var1 = new QueryBuilder.Operator();
         NONE = var1;
         QueryBuilder.Operator var0 = new QueryBuilder.Operator();
         AND = var0;
         QueryBuilder.Operator var2 = new QueryBuilder.Operator();
         OR = var2;
         $VALUES = new QueryBuilder.Operator[]{var1, var0, var2};
      }
   }

   public static enum StringOrder {
      CASE_INSENSITIVE,
      CASE_SENSITIVE;
      private static final QueryBuilder.StringOrder[] $VALUES;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         QueryBuilder.StringOrder var1 = new QueryBuilder.StringOrder();
         CASE_INSENSITIVE = var1;
         QueryBuilder.StringOrder var0 = new QueryBuilder.StringOrder();
         CASE_SENSITIVE = var0;
         $VALUES = new QueryBuilder.StringOrder[]{var1, var0};
      }
   }
}
