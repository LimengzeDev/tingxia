package io.objectbox.query;

import io.objectbox.Box;
import io.objectbox.BoxStore;
import io.objectbox.InternalAccess;
import io.objectbox.Property;
import io.objectbox.reactive.DataSubscriptionList;
import io.objectbox.reactive.SubscriptionBuilder;
import io.objectbox.relation.RelationInfo;
import java.io.Closeable;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;

public class Query<T> implements Closeable {
   private static final int INITIAL_RETRY_BACK_OFF_IN_MS = 10;
   final Box<T> box;
   @Nullable
   private final Comparator<T> comparator;
   @Nullable
   private final List<EagerRelation<T, ?>> eagerRelations;
   @Nullable
   private final QueryFilter<T> filter;
   volatile long handle;
   private final QueryPublisher<T> publisher;
   private final int queryAttempts;
   private final BoxStore store;

   Query(Box<T> var1, long var2, @Nullable List<EagerRelation<T, ?>> var4, @Nullable QueryFilter<T> var5, @Nullable Comparator<T> var6) {
      this.box = var1;
      BoxStore var7 = var1.getStore();
      this.store = var7;
      this.queryAttempts = var7.internalQueryAttempts();
      this.handle = var2;
      this.publisher = new QueryPublisher<>(this, var1);
      this.eagerRelations = var4;
      this.filter = var5;
      this.comparator = var6;
   }

   private Query(Query<T> var1, long var2) {
      this(var1.box, var2, var1.eagerRelations, var1.filter, var1.comparator);
   }

   private void checkOpen() {
      if (this.handle == 0L) {
         throw new IllegalStateException("This query is closed. Build and use a new one.");
      }
   }

   private void ensureNoComparator() {
      if (this.comparator != null) {
         throw new UnsupportedOperationException("Does not work with a sorting comparator. Only find() supports sorting with a comparator.");
      }
   }

   private void ensureNoFilter() {
      if (this.filter != null) {
         throw new UnsupportedOperationException("Does not work with a filter. Only find() and forEach() support filters.");
      }
   }

   private void ensureNoFilterNoComparator() {
      this.ensureNoFilter();
      this.ensureNoComparator();
   }

   private native void nativeSetParameters(long var1, int var3, int var4, @Nullable String var5, String var6, String var7);

   <R> R callInReadTx(Callable<R> var1) {
      this.checkOpen();
      return this.store.callInReadTxWithRetry(var1, this.queryAttempts, 10, true);
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void close() {
      synchronized (this){} // $VF: monitorenter 

      try {
         if (this.handle != 0L) {
            long var1 = this.handle;
            this.handle = 0L;
            this.nativeDestroy(var1);
         }
      } finally {
         // $VF: monitorexit
      }
   }

   public Query<T> copy() {
      return new Query<>(this, this.nativeClone(this.handle));
   }

   public long count() {
      this.checkOpen();
      this.ensureNoFilter();
      return this.box.internalCallWithReaderHandle(new Query$$ExternalSyntheticLambda0(this));
   }

   long cursorHandle() {
      return InternalAccess.getActiveTxCursorHandle(this.box);
   }

   public String describe() {
      this.checkOpen();
      return this.nativeToString(this.handle);
   }

   public String describeParameters() {
      this.checkOpen();
      return this.nativeDescribeParameters(this.handle);
   }

   @Override
   protected void finalize() throws Throwable {
      this.close();
      super.finalize();
   }

   @Nonnull
   public List<T> find() {
      return this.callInReadTx(new Query$$ExternalSyntheticLambda6(this));
   }

   @Nonnull
   public List<T> find(long var1, long var3) {
      this.ensureNoFilterNoComparator();
      return this.callInReadTx(new Query$$ExternalSyntheticLambda9(this, var1, var3));
   }

   @Nullable
   public T findFirst() {
      this.ensureNoFilterNoComparator();
      return this.callInReadTx(new Query$$ExternalSyntheticLambda7(this));
   }

   public long findFirstId() {
      this.checkOpen();
      return this.box.internalCallWithReaderHandle(new Query$$ExternalSyntheticLambda1(this));
   }

   @Nonnull
   public long[] findIds() {
      return this.findIds(0L, 0L);
   }

   @Nonnull
   public long[] findIds(long var1, long var3) {
      this.checkOpen();
      return this.box.internalCallWithReaderHandle(new Query$$ExternalSyntheticLambda4(this, var1, var3));
   }

   @Nonnull
   public LazyList<T> findLazy() {
      this.ensureNoFilterNoComparator();
      return new LazyList<>(this.box, this.findIds(), false);
   }

   @Nonnull
   public LazyList<T> findLazyCached() {
      this.ensureNoFilterNoComparator();
      return new LazyList<>(this.box, this.findIds(), true);
   }

   @Nullable
   public T findUnique() {
      this.ensureNoFilter();
      return this.callInReadTx(new Query$$ExternalSyntheticLambda8(this));
   }

   public long findUniqueId() {
      this.checkOpen();
      return this.box.internalCallWithReaderHandle(new Query$$ExternalSyntheticLambda2(this));
   }

   public void forEach(QueryConsumer<T> var1) {
      this.ensureNoComparator();
      this.checkOpen();
      this.box.getStore().runInReadTx(new Query$$ExternalSyntheticLambda5(this, var1));
   }

   native long nativeClone(long var1);

   native long nativeCount(long var1, long var3);

   native String nativeDescribeParameters(long var1);

   native void nativeDestroy(long var1);

   native List<T> nativeFind(long var1, long var3, long var5, long var7) throws Exception;

   native Object nativeFindFirst(long var1, long var3);

   native long nativeFindFirstId(long var1, long var3);

   native long[] nativeFindIds(long var1, long var3, long var5, long var7);

   native Object nativeFindUnique(long var1, long var3);

   native long nativeFindUniqueId(long var1, long var3);

   native long nativeRemove(long var1, long var3);

   native void nativeSetParameter(long var1, int var3, int var4, @Nullable String var5, double var6);

   native void nativeSetParameter(long var1, int var3, int var4, @Nullable String var5, long var6);

   native void nativeSetParameter(long var1, int var3, int var4, @Nullable String var5, String var6);

   native void nativeSetParameter(long var1, int var3, int var4, @Nullable String var5, byte[] var6);

   native void nativeSetParameters(long var1, int var3, int var4, @Nullable String var5, double var6, double var8);

   native void nativeSetParameters(long var1, int var3, int var4, @Nullable String var5, long var6, long var8);

   native void nativeSetParameters(long var1, int var3, int var4, @Nullable String var5, int[] var6);

   native void nativeSetParameters(long var1, int var3, int var4, @Nullable String var5, long[] var6);

   native void nativeSetParameters(long var1, int var3, int var4, @Nullable String var5, String[] var6);

   native String nativeToString(long var1);

   public PropertyQuery property(Property<T> var1) {
      return new PropertyQuery(this, var1);
   }

   public void publish() {
      this.publisher.publish();
   }

   public long remove() {
      this.checkOpen();
      this.ensureNoFilter();
      return this.box.internalCallWithWriterHandle(new Query$$ExternalSyntheticLambda3(this));
   }

   void resolveEagerRelation(@Nullable T var1) {
      List var2 = this.eagerRelations;
      if (var2 != null && var1 != null) {
         Iterator var3 = var2.iterator();

         while (var3.hasNext()) {
            this.resolveEagerRelation((T)var1, (EagerRelation<T, ?>)var3.next());
         }
      }
   }

   void resolveEagerRelation(@Nonnull T var1, EagerRelation<T, ?> var2) {
      if (this.eagerRelations != null) {
         RelationInfo var6 = var2.relationInfo;
         if (var6.toOneGetter != null) {
            var1 = var6.toOneGetter.getToOne(var1);
            if (var1 != null) {
               var1.getTarget();
            }
         } else {
            if (var6.toManyGetter == null) {
               StringBuilder var5 = new StringBuilder();
               var5.append("Relation info without relation getter: ");
               var5.append(var6);
               throw new IllegalStateException(var5.toString());
            }

            List var4 = var6.toManyGetter.getToMany(var1);
            if (var4 != null) {
               var4.size();
            }
         }
      }
   }

   void resolveEagerRelationForNonNullEagerRelations(@Nonnull T var1, int var2) {
      for (EagerRelation var4 : this.eagerRelations) {
         if (var4.limit == 0 || var2 < var4.limit) {
            this.resolveEagerRelation((T)var1, var4);
         }
      }
   }

   void resolveEagerRelations(List<T> var1) {
      if (this.eagerRelations != null) {
         int var2 = 0;

         for (Iterator var3 = var1.iterator(); var3.hasNext(); var2++) {
            this.resolveEagerRelationForNonNullEagerRelations((T)var3.next(), var2);
         }
      }
   }

   public Query<T> setParameter(Property<?> var1, double var2) {
      this.checkOpen();
      this.nativeSetParameter(this.handle, var1.getEntityId(), var1.getId(), null, var2);
      return this;
   }

   public Query<T> setParameter(Property<?> var1, long var2) {
      this.checkOpen();
      this.nativeSetParameter(this.handle, var1.getEntityId(), var1.getId(), null, var2);
      return this;
   }

   public Query<T> setParameter(Property<?> var1, String var2) {
      this.checkOpen();
      this.nativeSetParameter(this.handle, var1.getEntityId(), var1.getId(), null, var2);
      return this;
   }

   public Query<T> setParameter(Property<?> var1, Date var2) {
      return this.setParameter(var1, var2.getTime());
   }

   public Query<T> setParameter(Property<?> var1, boolean var2) {
      long var3;
      if (var2) {
         var3 = 1L;
      } else {
         var3 = 0L;
      }

      return this.setParameter(var1, var3);
   }

   public Query<T> setParameter(Property<?> var1, byte[] var2) {
      this.checkOpen();
      this.nativeSetParameter(this.handle, var1.getEntityId(), var1.getId(), null, var2);
      return this;
   }

   public Query<T> setParameter(String var1, double var2) {
      this.checkOpen();
      this.nativeSetParameter(this.handle, 0, 0, var1, var2);
      return this;
   }

   public Query<T> setParameter(String var1, long var2) {
      this.checkOpen();
      this.nativeSetParameter(this.handle, 0, 0, var1, var2);
      return this;
   }

   public Query<T> setParameter(String var1, String var2) {
      this.checkOpen();
      this.nativeSetParameter(this.handle, 0, 0, var1, var2);
      return this;
   }

   public Query<T> setParameter(String var1, Date var2) {
      return this.setParameter(var1, var2.getTime());
   }

   public Query<T> setParameter(String var1, boolean var2) {
      long var3;
      if (var2) {
         var3 = 1L;
      } else {
         var3 = 0L;
      }

      return this.setParameter(var1, var3);
   }

   public Query<T> setParameter(String var1, byte[] var2) {
      this.checkOpen();
      this.nativeSetParameter(this.handle, 0, 0, var1, var2);
      return this;
   }

   public Query<T> setParameters(Property<?> var1, double var2, double var4) {
      this.checkOpen();
      this.nativeSetParameters(this.handle, var1.getEntityId(), var1.getId(), null, var2, var4);
      return this;
   }

   public Query<T> setParameters(Property<?> var1, long var2, long var4) {
      this.checkOpen();
      this.nativeSetParameters(this.handle, var1.getEntityId(), var1.getId(), null, var2, var4);
      return this;
   }

   public Query<T> setParameters(Property<?> var1, String var2, String var3) {
      this.checkOpen();
      this.nativeSetParameters(this.handle, var1.getEntityId(), var1.getId(), null, var2, var3);
      return this;
   }

   public Query<T> setParameters(Property<?> var1, int[] var2) {
      this.checkOpen();
      this.nativeSetParameters(this.handle, var1.getEntityId(), var1.getId(), null, var2);
      return this;
   }

   public Query<T> setParameters(Property<?> var1, long[] var2) {
      this.checkOpen();
      this.nativeSetParameters(this.handle, var1.getEntityId(), var1.getId(), null, var2);
      return this;
   }

   public Query<T> setParameters(Property<?> var1, String[] var2) {
      this.checkOpen();
      this.nativeSetParameters(this.handle, var1.getEntityId(), var1.getId(), null, var2);
      return this;
   }

   public Query<T> setParameters(String var1, double var2, double var4) {
      this.checkOpen();
      this.nativeSetParameters(this.handle, 0, 0, var1, var2, var4);
      return this;
   }

   public Query<T> setParameters(String var1, long var2, long var4) {
      this.checkOpen();
      this.nativeSetParameters(this.handle, 0, 0, var1, var2, var4);
      return this;
   }

   public Query<T> setParameters(String var1, String var2, String var3) {
      this.checkOpen();
      this.nativeSetParameters(this.handle, 0, 0, var1, var2, var3);
      return this;
   }

   public Query<T> setParameters(String var1, int[] var2) {
      this.checkOpen();
      this.nativeSetParameters(this.handle, 0, 0, var1, var2);
      return this;
   }

   public Query<T> setParameters(String var1, long[] var2) {
      this.checkOpen();
      this.nativeSetParameters(this.handle, 0, 0, var1, var2);
      return this;
   }

   public Query<T> setParameters(String var1, String[] var2) {
      this.checkOpen();
      this.nativeSetParameters(this.handle, 0, 0, var1, var2);
      return this;
   }

   public SubscriptionBuilder<List<T>> subscribe() {
      this.checkOpen();
      return new SubscriptionBuilder<>(this.publisher, null);
   }

   public SubscriptionBuilder<List<T>> subscribe(DataSubscriptionList var1) {
      SubscriptionBuilder var2 = this.subscribe();
      var2.dataSubscriptionList(var1);
      return var2;
   }
}
