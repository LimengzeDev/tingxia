package com.chad.library.adapter.base.diff

import android.os.Handler
import android.os.Looper
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListUpdateCallback
import androidx.recyclerview.widget.DiffUtil.DiffResult
import com.chad.library.adapter.base.BaseQuickAdapter
import java.util.ArrayList
import java.util.concurrent.CopyOnWriteArrayList
import java.util.concurrent.Executor

class BrvahAsyncDiffer<T>(adapter: BaseQuickAdapter<Any, *>, config: BrvahAsyncDifferConfig<Any>) : DifferImp<T> {
   private final val adapter: BaseQuickAdapter<Any, *>
   private final val config: BrvahAsyncDifferConfig<Any>
   private final val mListeners: MutableList<ListChangeListener<Any>>
   private final var mMainThreadExecutor: Executor
   private final var mMaxScheduledGeneration: Int
   private final val mUpdateCallback: ListUpdateCallback
   private final val sMainThreadExecutor: Executor

   init {
      this.adapter = var1;
      this.config = var2;
      this.mUpdateCallback = new BrvahListUpdateCallback(var1);
      var var3: Executor = new BrvahAsyncDiffer.MainThreadExecutor();
      this.sMainThreadExecutor = var3;
      var var4: Executor = var2.getMainThreadExecutor();
      if (var4 != null) {
         var3 = var4;
      }

      this.mMainThreadExecutor = var3;
      this.mListeners = new CopyOnWriteArrayList<>();
   }

   private fun latchList(newList: MutableList<Any>, diffResult: DiffResult, commitCallback: Runnable?) {
      var var4: java.util.List = this.adapter.getData();
      this.adapter.setData$com_github_CymChad_brvah(var1);
      var2.dispatchUpdatesTo(this.mUpdateCallback);
      this.onCurrentListChanged(var4, var3);
   }

   private fun onCurrentListChanged(previousList: List<Any>, commitCallback: Runnable?) {
      var var3: java.util.Iterator = this.mListeners.iterator();

      while (var3.hasNext()) {
         (var3.next() as ListChangeListener).onCurrentListChanged(var1, this.adapter.getData());
      }

      if (var2 != null) {
         var2.run();
      }
   }

   @JvmStatic
   fun `submitList$lambda-1`(var0: BrvahAsyncDiffer, var1: java.util.List, var2: java.util.List, var3: Int, var4: Runnable) {
      var var5: DiffUtil.DiffResult = DiffUtil.calculateDiff(new DiffUtil.Callback(var1, var2, var0) {
         final java.util.List<T> $newList;
         final java.util.List<T> $oldList;
         final BrvahAsyncDiffer<T> this$0;

         {
            this.$oldList = var1;
            this.$newList = var2;
            this.this$0 = var3;
         }

         @Override
         public boolean areContentsTheSame(int var1, int var2) {
            var var4: Any = this.$oldList.get(var1);
            var var3: Any = this.$newList.get(var2);
            if (var4 != null && var3 != null) {
               return BrvahAsyncDiffer.access$getConfig$p(this.this$0).getDiffCallback().areContentsTheSame(var4, var3);
            } else if (var4 == null && var3 == null) {
               return true;
            } else {
               throw new AssertionError();
            }
         }

         @Override
         public boolean areItemsTheSame(int var1, int var2) {
            var var5: Any = this.$oldList.get(var1);
            var var4: Any = this.$newList.get(var2);
            var var3: Boolean;
            if (var5 != null && var4 != null) {
               var3 = BrvahAsyncDiffer.access$getConfig$p(this.this$0).getDiffCallback().areItemsTheSame(var5, var4);
            } else if (var5 == null && var4 == null) {
               var3 = true;
            } else {
               var3 = false;
            }

            return var3;
         }

         @Override
         public Object getChangePayload(int var1, int var2) {
            var var4: Any = this.$oldList.get(var1);
            var var3: Any = this.$newList.get(var2);
            if (var4 != null && var3 != null) {
               return BrvahAsyncDiffer.access$getConfig$p(this.this$0).getDiffCallback().getChangePayload(var4, var3);
            } else {
               throw new AssertionError();
            }
         }

         @Override
         public int getNewListSize() {
            return this.$newList.size();
         }

         @Override
         public int getOldListSize() {
            return this.$oldList.size();
         }
      });
      var0.mMainThreadExecutor.execute(new BrvahAsyncDiffer$$ExternalSyntheticLambda0(var0, var3, var2, var5, var4));
   }

   @JvmStatic
   fun `submitList$lambda-1$lambda-0`(var0: BrvahAsyncDiffer, var1: Int, var2: java.util.List, var3: DiffUtil.DiffResult, var4: Runnable) {
      if (var0.mMaxScheduledGeneration == var1) {
         var0.latchList(var2, var3, var4);
      }
   }

   public fun addData(index: Int, data: Any) {
      var var3: java.util.List = this.adapter.getData();
      this.adapter.getData().add(var1, (T)var2);
      this.mUpdateCallback.onInserted(var1, 1);
      this.onCurrentListChanged(var3, null);
   }

   public fun addData(data: Any) {
      var var2: java.util.List = this.adapter.getData();
      this.adapter.getData().add((T)var1);
      this.mUpdateCallback.onInserted(var2.size(), 1);
      this.onCurrentListChanged(var2, null);
   }

   public fun addList(list: List<Any>?) {
      if (var1 != null) {
         var var2: java.util.List = this.adapter.getData();
         this.adapter.getData().addAll(var1);
         this.mUpdateCallback.onInserted(var2.size(), var1.size());
         this.onCurrentListChanged(var2, null);
      }
   }

   public override fun addListListener(listener: ListChangeListener<Any>) {
      this.mListeners.add(var1);
   }

   public fun changeData(index: Int, newData: Any, payload: Any?) {
      var var4: java.util.List = this.adapter.getData();
      this.adapter.getData().set(var1, (T)var2);
      this.mUpdateCallback.onChanged(var1, 1, var3);
      this.onCurrentListChanged(var4, null);
   }

   public fun clearAllListListener() {
      this.mListeners.clear();
   }

   public fun remove(t: Any) {
      var var3: java.util.List = this.adapter.getData();
      var var2: Int = this.adapter.getData().indexOf(var1);
      if (var2 != -1) {
         this.adapter.getData().remove(var2);
         this.mUpdateCallback.onRemoved(var2, 1);
         this.onCurrentListChanged(var3, null);
      }
   }

   public fun removeAt(index: Int) {
      var var2: java.util.List = this.adapter.getData();
      this.adapter.getData().remove(var1);
      this.mUpdateCallback.onRemoved(var1, 1);
      this.onCurrentListChanged(var2, null);
   }

   public fun removeListListener(listener: ListChangeListener<Any>) {
      this.mListeners.remove(var1);
   }

   fun submitList(var1: MutableList<T>) {
      submitList$default(this, var1, null, 2, null);
   }

   public fun submitList(newList: MutableList<Any>?, commitCallback: Runnable?) {
      var var3: Int = this.mMaxScheduledGeneration + 1;
      this.mMaxScheduledGeneration += 1;
      if (var1 === this.adapter.getData()) {
         if (var2 != null) {
            var2.run();
         }
      } else {
         var var4: java.util.List = this.adapter.getData();
         if (var1 == null) {
            var3 = this.adapter.getData().size();
            this.adapter.setData$com_github_CymChad_brvah(new ArrayList<>());
            this.mUpdateCallback.onRemoved(0, var3);
            this.onCurrentListChanged(var4, var2);
         } else if (this.adapter.getData().isEmpty()) {
            this.adapter.setData$com_github_CymChad_brvah(var1);
            this.mUpdateCallback.onInserted(0, var1.size());
            this.onCurrentListChanged(var4, var2);
         } else {
            this.config.getBackgroundThreadExecutor().execute(new BrvahAsyncDiffer$$ExternalSyntheticLambda1(this, var4, var1, var3, var2));
         }
      }
   }

   private class MainThreadExecutor internal constructor() : Executor {
      public final val mHandler: Handler = new Handler(Looper.getMainLooper())


      public override fun execute(command: Runnable) {
         this.mHandler.post(var1);
      }
   }
}
