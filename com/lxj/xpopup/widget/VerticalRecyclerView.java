package com.lxj.xpopup.widget;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.lxj.xpopup.R;
import com.lxj.xpopup.util.XPopupUtils;

public class VerticalRecyclerView extends RecyclerView {
   public VerticalRecyclerView(Context var1) {
      this(var1, null);
   }

   public VerticalRecyclerView(Context var1, AttributeSet var2) {
      this(var1, var2, 0);
   }

   public VerticalRecyclerView(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3);
      this.setLayoutManager(new LinearLayoutManager(this.getContext()));
   }

   public void setupDivider(Boolean var1) {
      SmartDivider var3 = new SmartDivider(this.getContext(), 1);
      GradientDrawable var4 = new GradientDrawable();
      var4.setShape(0);
      Resources var5 = this.getResources();
      int var2;
      if (var1) {
         var2 = R.color._xpopup_list_dark_divider;
      } else {
         var2 = R.color._xpopup_list_divider;
      }

      var4.setColor(var5.getColor(var2));
      var4.setSize(10, XPopupUtils.dp2px(this.getContext(), 0.5F));
      var3.setDrawable(var4);
      this.addItemDecoration(var3);
   }
}
