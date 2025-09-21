package com.listendown.music.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.Adapter;
import androidx.recyclerview.widget.RecyclerView.AdapterDataObserver;
import com.nmmedit.protect.NativeUtil;

public class RecyclerViewEmptySupport extends RecyclerView {
   private static final String TAG = "RecyclerViewEmptySupport";
   private final AdapterDataObserver emptyObserver = new AdapterDataObserver(this) {
      final RecyclerViewEmptySupport this$0;

      static {
         NativeUtil.classes2Init0(483);
      }

      {
         this.this$0 = var1;
      }

      public native void onChanged();
   };
   private View mEmptyView;

   static {
      NativeUtil.classes2Init0(86);
   }

   public RecyclerViewEmptySupport(Context var1) {
      super(var1);
   }

   public RecyclerViewEmptySupport(Context var1, AttributeSet var2) {
      super(var1, var2);
   }

   public RecyclerViewEmptySupport(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3);
   }

   public native void setAdapter(Adapter var1);

   public native void setEmptyView(View var1);
}
