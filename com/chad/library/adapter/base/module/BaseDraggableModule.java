package com.chad.library.adapter.base.module

import android.graphics.Canvas
import android.view.MotionEvent
import android.view.View
import android.view.View.OnLongClickListener
import android.view.View.OnTouchListener
import androidx.recyclerview.widget.ItemTouchHelper
import androidx.recyclerview.widget.RecyclerView
import androidx.recyclerview.widget.RecyclerView.ViewHolder
import com.chad.library.R
import com.chad.library.adapter.base.BaseQuickAdapter
import com.chad.library.adapter.base.dragswipe.DragAndSwipeCallback
import com.chad.library.adapter.base.listener.DraggableListenerImp
import com.chad.library.adapter.base.listener.OnItemDragListener
import com.chad.library.adapter.base.listener.OnItemSwipeListener
import com.chad.library.adapter.base.viewholder.BaseViewHolder
import java.util.Collections
import java.util.Objects

open class BaseDraggableModule(baseQuickAdapter: BaseQuickAdapter<*, *>) : DraggableListenerImp {
   @JvmStatic
   public BaseDraggableModule.Companion Companion = new BaseDraggableModule.Companion(null);
   @JvmStatic
   private int NO_TOGGLE_VIEW = 0;

   private final val baseQuickAdapter: BaseQuickAdapter<*, *>
   public final var isDragEnabled: Boolean
      internal set
   public open var isDragOnLongPressEnabled: Boolean
      internal open set(value) {
         this.isDragOnLongPressEnabled = var1;
         if (var1) {
            this.mOnToggleViewTouchListener = null;
            this.mOnToggleViewLongClickListener = new BaseDraggableModule$$ExternalSyntheticLambda0(this);
         } else {
            this.mOnToggleViewTouchListener = new BaseDraggableModule$$ExternalSyntheticLambda1(this);
            this.mOnToggleViewLongClickListener = null;
         }
      }

   public final var isSwipeEnabled: Boolean
      internal set
   public final lateinit var itemTouchHelper: ItemTouchHelper
      internal set
   public final lateinit var itemTouchHelperCallback: DragAndSwipeCallback
      internal set
   protected final var mOnItemDragListener: OnItemDragListener?
      internal set
   protected final var mOnItemSwipeListener: OnItemSwipeListener?
      internal set
   protected final var mOnToggleViewLongClickListener: OnLongClickListener?
      internal set
   protected final var mOnToggleViewTouchListener: OnTouchListener?
      internal set
   public final var toggleViewId: Int
      internal set

   init {
      this.baseQuickAdapter = var1;
      this.initItemTouch();
      this.isDragOnLongPressEnabled = true;
   }

   @JvmStatic
   fun `_set_isDragOnLongPressEnabled_$lambda-0`(var0: BaseDraggableModule, var1: View): Boolean {
      if (var0.isDragEnabled()) {
         var var2: ItemTouchHelper = var0.getItemTouchHelper();
         var var3: Any = var1.getTag(R.id.BaseQuickAdapter_viewholder_support);
         Objects.requireNonNull(var3, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.ViewHolder");
         var2.startDrag(var3 as RecyclerView.ViewHolder);
      }

      return true;
   }

   @JvmStatic
   fun `_set_isDragOnLongPressEnabled_$lambda-1`(var0: BaseDraggableModule, var1: View, var2: MotionEvent): Boolean {
      var var3: Boolean;
      if (var2.getAction() == 0 && !var0.isDragOnLongPressEnabled()) {
         if (var0.isDragEnabled()) {
            var var4: ItemTouchHelper = var0.getItemTouchHelper();
            var var5: Any = var1.getTag(R.id.BaseQuickAdapter_viewholder_support);
            Objects.requireNonNull(var5, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.ViewHolder");
            var4.startDrag(var5 as RecyclerView.ViewHolder);
         }

         var3 = true;
      } else {
         var3 = false;
      }

      return var3;
   }

   private fun inRange(position: Int): Boolean {
      var var2: Boolean;
      if (var1 >= 0 && var1 < this.baseQuickAdapter.getData().size()) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   private fun initItemTouch() {
      this.setItemTouchHelperCallback(new DragAndSwipeCallback(this));
      this.setItemTouchHelper(new ItemTouchHelper(this.getItemTouchHelperCallback()));
   }

   public fun attachToRecyclerView(recyclerView: RecyclerView) {
      this.getItemTouchHelper().attachToRecyclerView(var1);
   }

   protected fun getViewHolderPosition(viewHolder: ViewHolder): Int {
      return var1.getAdapterPosition() - this.baseQuickAdapter.getHeaderLayoutCount();
   }

   public open fun hasToggleView(): Boolean {
      var var1: Boolean;
      if (this.toggleViewId != 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   internal fun initView(holder: BaseViewHolder) {
      if (this.isDragEnabled && this.hasToggleView()) {
         var var2: View = var1.itemView.findViewById(this.toggleViewId);
         if (var2 != null) {
            var2.setTag(R.id.BaseQuickAdapter_viewholder_support, var1);
            if (this.isDragOnLongPressEnabled()) {
               var2.setOnLongClickListener(this.mOnToggleViewLongClickListener);
            } else {
               var2.setOnTouchListener(this.mOnToggleViewTouchListener);
            }
         }
      }
   }

   public open fun onItemDragEnd(viewHolder: ViewHolder) {
      if (this.mOnItemDragListener != null) {
         this.mOnItemDragListener.onItemDragEnd(var1, this.getViewHolderPosition(var1));
      }
   }

   public open fun onItemDragMoving(source: ViewHolder, target: ViewHolder) {
      var var3: Int = this.getViewHolderPosition(var1);
      var var6: Int = this.getViewHolderPosition(var2);
      if (this.inRange(var3) && this.inRange(var6)) {
         if (var3 < var6) {
            if (var3 < var6) {
               var var8: Int = var3;

               while (true) {
                  var var9: Int = var8 + 1;
                  Collections.swap(this.baseQuickAdapter.getData(), var8, var8 + 1);
                  if (var9 >= var6) {
                     break;
                  }

                  var8 = var9;
               }
            }
         } else {
            var var5: Int = var6 + 1;
            if (var6 + 1 <= var3) {
               var var4: Int = var3;

               while (true) {
                  Collections.swap(this.baseQuickAdapter.getData(), var4, var4 - 1);
                  if (var4 == var5) {
                     break;
                  }

                  var4--;
               }
            }
         }

         this.baseQuickAdapter.notifyItemMoved(var1.getAdapterPosition(), var2.getAdapterPosition());
      }

      if (this.mOnItemDragListener != null) {
         this.mOnItemDragListener.onItemDragMoving(var1, var3, var2, var6);
      }
   }

   public open fun onItemDragStart(viewHolder: ViewHolder) {
      if (this.mOnItemDragListener != null) {
         this.mOnItemDragListener.onItemDragStart(var1, this.getViewHolderPosition(var1));
      }
   }

   public open fun onItemSwipeClear(viewHolder: ViewHolder) {
      if (this.isSwipeEnabled && this.mOnItemSwipeListener != null) {
         this.mOnItemSwipeListener.clearView(var1, this.getViewHolderPosition(var1));
      }
   }

   public open fun onItemSwipeStart(viewHolder: ViewHolder) {
      if (this.isSwipeEnabled && this.mOnItemSwipeListener != null) {
         this.mOnItemSwipeListener.onItemSwipeStart(var1, this.getViewHolderPosition(var1));
      }
   }

   public open fun onItemSwiped(viewHolder: ViewHolder) {
      var var2: Int = this.getViewHolderPosition(var1);
      if (this.inRange(var2)) {
         this.baseQuickAdapter.getData().remove(var2);
         this.baseQuickAdapter.notifyItemRemoved(var1.getAdapterPosition());
         if (this.isSwipeEnabled && this.mOnItemSwipeListener != null) {
            this.mOnItemSwipeListener.onItemSwiped(var1, var2);
         }
      }
   }

   public open fun onItemSwiping(canvas: Canvas?, viewHolder: ViewHolder?, dX: Float, dY: Float, isCurrentlyActive: Boolean) {
      if (this.isSwipeEnabled && this.mOnItemSwipeListener != null) {
         this.mOnItemSwipeListener.onItemSwipeMoving(var1, var2, var3, var4, var5);
      }
   }

   public override fun setOnItemDragListener(onItemDragListener: OnItemDragListener?) {
      this.mOnItemDragListener = var1;
   }

   public override fun setOnItemSwipeListener(onItemSwipeListener: OnItemSwipeListener?) {
      this.mOnItemSwipeListener = var1;
   }

   companion object Companion private constructor() {
      private const val NO_TOGGLE_VIEW: Int

   }
}
