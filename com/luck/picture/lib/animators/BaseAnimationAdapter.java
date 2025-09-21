package com.luck.picture.lib.animators;

import android.animation.Animator;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.Adapter;
import androidx.recyclerview.widget.RecyclerView.AdapterDataObserver;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;

public abstract class BaseAnimationAdapter extends Adapter<ViewHolder> {
   private boolean isFirstOnly;
   private Adapter<ViewHolder> mAdapter;
   private int mDuration = 250;
   private Interpolator mInterpolator = new LinearInterpolator();
   private int mLastPosition = -1;

   public BaseAnimationAdapter(Adapter<ViewHolder> var1) {
      this.isFirstOnly = true;
      this.mAdapter = var1;
   }

   protected abstract Animator[] getAnimators(View var1);

   public int getItemCount() {
      return this.mAdapter.getItemCount();
   }

   public long getItemId(int var1) {
      return this.mAdapter.getItemId(var1);
   }

   public int getItemViewType(int var1) {
      return this.mAdapter.getItemViewType(var1);
   }

   public Adapter<ViewHolder> getWrappedAdapter() {
      return this.mAdapter;
   }

   public void onAttachedToRecyclerView(RecyclerView var1) {
      super.onAttachedToRecyclerView(var1);
      this.mAdapter.onAttachedToRecyclerView(var1);
   }

   public void onBindViewHolder(ViewHolder var1, int var2) {
      this.mAdapter.onBindViewHolder(var1, var2);
      int var3 = var1.getAdapterPosition();
      if (this.isFirstOnly && var3 <= this.mLastPosition) {
         ViewHelper.clear(var1.itemView);
      } else {
         for (Animator var6 : this.getAnimators(var1.itemView)) {
            var6.setDuration((long)this.mDuration).start();
            var6.setInterpolator(this.mInterpolator);
         }

         this.mLastPosition = var3;
      }
   }

   public ViewHolder onCreateViewHolder(ViewGroup var1, int var2) {
      return this.mAdapter.onCreateViewHolder(var1, var2);
   }

   public void onDetachedFromRecyclerView(RecyclerView var1) {
      super.onDetachedFromRecyclerView(var1);
      this.mAdapter.onDetachedFromRecyclerView(var1);
   }

   public void onViewAttachedToWindow(ViewHolder var1) {
      super.onViewAttachedToWindow(var1);
      this.mAdapter.onViewAttachedToWindow(var1);
   }

   public void onViewDetachedFromWindow(ViewHolder var1) {
      super.onViewDetachedFromWindow(var1);
      this.mAdapter.onViewDetachedFromWindow(var1);
   }

   public void onViewRecycled(ViewHolder var1) {
      this.mAdapter.onViewRecycled(var1);
      super.onViewRecycled(var1);
   }

   public void registerAdapterDataObserver(AdapterDataObserver var1) {
      super.registerAdapterDataObserver(var1);
      this.mAdapter.registerAdapterDataObserver(var1);
   }

   public void setDuration(int var1) {
      this.mDuration = var1;
   }

   public void setFirstOnly(boolean var1) {
      this.isFirstOnly = var1;
   }

   public void setInterpolator(Interpolator var1) {
      this.mInterpolator = var1;
   }

   public void setStartPosition(int var1) {
      this.mLastPosition = var1;
   }

   public void unregisterAdapterDataObserver(AdapterDataObserver var1) {
      super.unregisterAdapterDataObserver(var1);
      this.mAdapter.unregisterAdapterDataObserver(var1);
   }
}
