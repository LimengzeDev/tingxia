package com.luck.picture.lib.decoration;

import android.content.Context;
import android.util.AttributeSet;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView.Recycler;
import androidx.recyclerview.widget.RecyclerView.State;

public class WrapContentLinearLayoutManager extends LinearLayoutManager {
   public WrapContentLinearLayoutManager(Context var1) {
      super(var1);
   }

   public WrapContentLinearLayoutManager(Context var1, int var2, boolean var3) {
      super(var1, var2, var3);
   }

   public WrapContentLinearLayoutManager(Context var1, AttributeSet var2, int var3, int var4) {
      super(var1, var2, var3, var4);
   }

   public void onLayoutChildren(Recycler var1, State var2) {
      try {
         super.onLayoutChildren(var1, var2);
      } catch (IndexOutOfBoundsException var3) {
         var3.printStackTrace();
      }
   }
}
