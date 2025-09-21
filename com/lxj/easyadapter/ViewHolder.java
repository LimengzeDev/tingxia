package com.lxj.easyadapter

import android.content.Context
import android.util.SparseArray
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import kotlin.jvm.internal.Intrinsics

class ViewHolder(convertView: View) : androidx.recyclerview.widget.RecyclerView.ViewHolder {
   @JvmStatic
   public ViewHolder.Companion Companion = new ViewHolder.Companion(null);

   public final val convertView: View
   private final val mViews: SparseArray<View>

   init {
      Intrinsics.checkParameterIsNotNull(var1, "convertView");
      super(var1);
      this.convertView = var1;
      this.mViews = new SparseArray();
   }

   public fun <T : View> getView(viewId: Int): T {
      var var3: View = this.mViews.get(var1) as View;
      var var2: View = var3;
      if (var3 == null) {
         var2 = this.convertView.findViewById(var1);
         this.mViews.put(var1, var2);
      }

      if (var2 != null) {
         return (T)var2;
      } else {
         throw new TypeCastException("null cannot be cast to non-null type T");
      }
   }

   public fun <T : View> getViewOrNull(viewId: Int): T? {
      var var3: View = this.mViews.get(var1) as View;
      var var2: View = var3;
      if (var3 == null) {
         var2 = this.convertView.findViewById(var1);
         this.mViews.put(var1, var2);
      }

      var3 = var2;
      if (var2 !is View) {
         var3 = null;
      }

      return (T)var3;
   }

   public fun setImageResource(viewId: Int, resId: Int): ViewHolder {
      var var3: ImageView = this.getView(var1);
      if (var3 != null) {
         var3.setImageResource(var2);
      }

      return this;
   }

   public fun setText(viewId: Int, text: CharSequence): ViewHolder {
      Intrinsics.checkParameterIsNotNull(var2, "text");
      var var3: TextView = this.getView(var1);
      if (var3 != null) {
         var3.setText(var2);
      }

      return this;
   }

   companion object Companion private constructor() {
      public fun createViewHolder(context: Context, parent: ViewGroup, layoutId: Int): ViewHolder {
         Intrinsics.checkParameterIsNotNull(var1, "context");
         Intrinsics.checkParameterIsNotNull(var2, "parent");
         var var4: View = LayoutInflater.from(var1).inflate(var3, var2, false);
         Intrinsics.checkExpressionValueIsNotNull(var4, "itemView");
         return new ViewHolder(var4);
      }

      public fun createViewHolder(itemView: View): ViewHolder {
         Intrinsics.checkParameterIsNotNull(var1, "itemView");
         return new ViewHolder(var1);
      }
   }
}
