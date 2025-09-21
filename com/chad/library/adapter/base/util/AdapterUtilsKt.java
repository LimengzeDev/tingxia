package com.chad.library.adapter.base.util

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup

public fun ViewGroup.getItemView(layoutResId: Int): View {
   var var2: View = LayoutInflater.from(var0.getContext()).inflate(var1, var0, false);
   return var2;
}

