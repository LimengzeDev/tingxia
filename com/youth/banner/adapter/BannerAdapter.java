package com.youth.banner.adapter;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView.Adapter;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import com.youth.banner.R.id;
import com.youth.banner.adapter.BannerAdapter..ExternalSyntheticLambda0;
import com.youth.banner.adapter.BannerAdapter..ExternalSyntheticLambda1;
import com.youth.banner.holder.IViewHolder;
import com.youth.banner.listener.OnBannerListener;
import com.youth.banner.util.BannerUtils;
import java.util.ArrayList;
import java.util.List;

public abstract class BannerAdapter<T, VH extends ViewHolder> extends Adapter<VH> implements IViewHolder<T, VH> {
   protected List<T> mDatas = new ArrayList<>();
   private int mIncreaseCount = 2;
   private OnBannerListener<T> mOnBannerListener;
   private VH mViewHolder;

   public BannerAdapter(List<T> var1) {
      this.setDatas(var1);
   }

   public T getData(int var1) {
      return this.mDatas.get(var1);
   }

   public int getItemCount() {
      int var1;
      if (this.getRealCount() > 1) {
         var1 = this.getRealCount() + this.mIncreaseCount;
      } else {
         var1 = this.getRealCount();
      }

      return var1;
   }

   public int getRealCount() {
      List var2 = this.mDatas;
      int var1;
      if (var2 == null) {
         var1 = 0;
      } else {
         var1 = var2.size();
      }

      return var1;
   }

   public T getRealData(int var1) {
      return this.mDatas.get(this.getRealPosition(var1));
   }

   public int getRealPosition(int var1) {
      boolean var2;
      if (this.mIncreaseCount == 2) {
         var2 = true;
      } else {
         var2 = false;
      }

      return BannerUtils.getRealPosition(var2, var1, this.getRealCount());
   }

   public VH getViewHolder() {
      return this.mViewHolder;
   }

   public final void onBindViewHolder(VH var1, int var2) {
      this.mViewHolder = (VH)var1;
      var2 = this.getRealPosition(var2);
      Object var3 = this.mDatas.get(var2);
      var1.itemView.setTag(id.banner_data_key, var3);
      var1.itemView.setTag(id.banner_pos_key, var2);
      this.onBindView((VH)var1, this.mDatas.get(var2), var2, this.getRealCount());
      if (this.mOnBannerListener != null) {
         var1.itemView.setOnClickListener(new ExternalSyntheticLambda1(this, var3, var2));
      }
   }

   public VH onCreateViewHolder(ViewGroup var1, int var2) {
      ViewHolder var3 = this.onCreateHolder(var1, var2);
      var3.itemView.setOnClickListener(new ExternalSyntheticLambda0(this, var3));
      return (VH)var3;
   }

   public void setDatas(List<T> var1) {
      Object var2 = var1;
      if (var1 == null) {
         var2 = new ArrayList();
      }

      this.mDatas = (List<T>)var2;
      this.notifyDataSetChanged();
   }

   public void setIncreaseCount(int var1) {
      this.mIncreaseCount = var1;
   }

   public void setOnBannerListener(OnBannerListener<T> var1) {
      this.mOnBannerListener = var1;
   }
}
