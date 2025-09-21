package com.lxj.easyadapter

import android.view.View

interface `MultiItemTypeAdapter$OnItemClickListener` {
   public abstract fun onItemClick(view: View, holder: androidx.recyclerview.widget.RecyclerView.ViewHolder, position: Int) {
   }

   public abstract fun onItemLongClick(view: View, holder: androidx.recyclerview.widget.RecyclerView.ViewHolder, position: Int): Boolean {
   }
}
