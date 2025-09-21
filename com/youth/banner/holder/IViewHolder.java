package com.youth.banner.holder;

import android.view.ViewGroup;

public interface IViewHolder<T, VH> {
   void onBindView(VH var1, T var2, int var3, int var4);

   VH onCreateHolder(ViewGroup var1, int var2);
}
