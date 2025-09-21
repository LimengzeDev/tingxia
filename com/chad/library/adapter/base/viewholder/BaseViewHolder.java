package com.chad.library.adapter.base.viewholder

import android.graphics.Bitmap
import android.graphics.drawable.Drawable
import android.util.SparseArray
import android.view.View
import android.widget.ImageView
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.databinding.DataBindingUtil
import androidx.databinding.ViewDataBinding
import androidx.recyclerview.widget.RecyclerView
import kotlin.jvm.internal.Intrinsics

open class BaseViewHolder(view: View) : RecyclerView.ViewHolder(var1) {
   private final val views: SparseArray<View> = new SparseArray()


   public open fun <T : View> Int.findView(): T? {
      return (T)this.itemView.findViewById(var1);
   }

   @Deprecated(message = "Please use BaseDataBindingHolder class", replaceWith = @ReplaceWith(expression = "DataBindingUtil.getBinding(itemView)", imports = ["androidx.databinding.DataBindingUtil"]))
   public open fun <B : ViewDataBinding> getBinding(): B? {
      return (B)DataBindingUtil.getBinding(this.itemView);
   }

   public open fun <T : View> getView(viewId: Int): T {
      var var2: View = this.getViewOrNull(var1);
      if (var2 != null) {
         return (T)var2;
      } else {
         throw (new IllegalStateException(Intrinsics.stringPlus("No view found with id ", var1).toString())) as java.lang.Throwable;
      }
   }

   public open fun <T : View> getViewOrNull(viewId: Int): T? {
      var var2: View = this.views.get(var1) as View;
      if (var2 == null) {
         var var3: View = this.itemView.findViewById(var1);
         if (var3 != null) {
            this.views.put(var1, var3);
            return (T)var3;
         }
      }

      if (var2 == null) {
         var2 = null;
      }

      return (T)var2;
   }

   public open fun setBackgroundColor(viewId: Int, color: Int): BaseViewHolder {
      this.<View>getView(var1).setBackgroundColor(var2);
      return this;
   }

   public open fun setBackgroundResource(viewId: Int, backgroundRes: Int): BaseViewHolder {
      this.<View>getView(var1).setBackgroundResource(var2);
      return this;
   }

   public open fun setEnabled(viewId: Int, isEnabled: Boolean): BaseViewHolder {
      this.<View>getView(var1).setEnabled(var2);
      return this;
   }

   public open fun setGone(viewId: Int, isGone: Boolean): BaseViewHolder {
      var var3: View = this.getView(var1);
      var var4: Byte;
      if (var2) {
         var4 = 8;
      } else {
         var4 = 0;
      }

      var3.setVisibility(var4);
      return this;
   }

   public open fun setImageBitmap(viewId: Int, bitmap: Bitmap?): BaseViewHolder {
      (this.getView(var1) as ImageView).setImageBitmap(var2);
      return this;
   }

   public open fun setImageDrawable(viewId: Int, drawable: Drawable?): BaseViewHolder {
      (this.getView(var1) as ImageView).setImageDrawable(var2);
      return this;
   }

   public open fun setImageResource(viewId: Int, imageResId: Int): BaseViewHolder {
      (this.getView(var1) as ImageView).setImageResource(var2);
      return this;
   }

   public open fun setText(viewId: Int, strId: Int): BaseViewHolder? {
      (this.getView(var1) as TextView).setText(var2);
      return this;
   }

   public open fun setText(viewId: Int, value: CharSequence?): BaseViewHolder {
      (this.getView(var1) as TextView).setText(var2);
      return this;
   }

   public open fun setTextColor(viewId: Int, color: Int): BaseViewHolder {
      (this.getView(var1) as TextView).setTextColor(var2);
      return this;
   }

   public open fun setTextColorRes(viewId: Int, colorRes: Int): BaseViewHolder {
      (this.getView(var1) as TextView).setTextColor(ContextCompat.getColor(this.itemView.getContext(), var2));
      return this;
   }

   public open fun setVisible(viewId: Int, isVisible: Boolean): BaseViewHolder {
      var var3: View = this.getView(var1);
      var var4: Byte;
      if (var2) {
         var4 = 0;
      } else {
         var4 = 4;
      }

      var3.setVisibility(var4);
      return this;
   }
}
