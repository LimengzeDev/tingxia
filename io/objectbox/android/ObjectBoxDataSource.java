package io.objectbox.android;

import androidx.paging.DataSource;
import androidx.paging.PositionalDataSource;
import androidx.paging.PositionalDataSource.LoadInitialCallback;
import androidx.paging.PositionalDataSource.LoadInitialParams;
import androidx.paging.PositionalDataSource.LoadRangeCallback;
import androidx.paging.PositionalDataSource.LoadRangeParams;
import io.objectbox.query.Query;
import io.objectbox.reactive.DataObserver;
import java.util.Collections;
import java.util.List;

public class ObjectBoxDataSource<T> extends PositionalDataSource<T> {
   private final DataObserver<List<T>> observer;
   private final Query<T> query;

   public ObjectBoxDataSource(Query<T> var1) {
      this.query = var1;
      ObjectBoxDataSource$$ExternalSyntheticLambda0 var2 = new ObjectBoxDataSource$$ExternalSyntheticLambda0(this);
      this.observer = var2;
      var1.subscribe().onlyChanges().weak().observer(var2);
   }

   private List<T> loadRange(int var1, int var2) {
      return this.query.find((long)var1, (long)var2);
   }

   public void loadInitial(LoadInitialParams var1, LoadInitialCallback<T> var2) {
      int var4 = (int)this.query.count();
      if (var4 == 0) {
         var2.onResult(Collections.emptyList(), 0, 0);
      } else {
         int var3 = computeInitialLoadPosition(var1, var4);
         int var5 = computeInitialLoadSize(var1, var3, var4);
         List var6 = this.loadRange(var3, var5);
         if (var6.size() == var5) {
            var2.onResult(var6, var3, var4);
         } else {
            this.invalidate();
         }
      }
   }

   public void loadRange(LoadRangeParams var1, LoadRangeCallback<T> var2) {
      var2.onResult(this.loadRange(var1.startPosition, var1.loadSize));
   }

   public static class Factory<Item> extends androidx.paging.DataSource.Factory<Integer, Item> {
      private final Query<Item> query;

      public Factory(Query<Item> var1) {
         this.query = var1;
      }

      public DataSource<Integer, Item> create() {
         return new ObjectBoxDataSource<Item>(this.query);
      }
   }
}
