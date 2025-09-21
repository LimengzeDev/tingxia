package com.lxj.xpopup.impl;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.lxj.easyadapter.EasyAdapter;
import com.lxj.easyadapter.MultiItemTypeAdapter$SimpleOnItemClickListener;
import com.lxj.easyadapter.ViewHolder;
import com.lxj.xpopup.R;
import com.lxj.xpopup.core.AttachPopupView;
import com.lxj.xpopup.interfaces.OnSelectListener;
import com.lxj.xpopup.util.XPopupUtils;
import com.lxj.xpopup.widget.VerticalRecyclerView;
import java.util.Arrays;
import java.util.List;

public class AttachListPopupView extends AttachPopupView {
   protected int bindItemLayoutId;
   protected int bindLayoutId;
   protected int contentGravity = 17;
   String[] data;
   int[] iconIds;
   RecyclerView recyclerView;
   private OnSelectListener selectListener;

   public AttachListPopupView(Context var1, int var2, int var3) {
      super(var1);
      this.bindLayoutId = var2;
      this.bindItemLayoutId = var3;
      this.addInnerContent();
   }

   protected void applyDarkTheme() {
      super.applyDarkTheme();
      ((VerticalRecyclerView)this.recyclerView).setupDivider(true);
   }

   protected void applyLightTheme() {
      super.applyLightTheme();
      ((VerticalRecyclerView)this.recyclerView).setupDivider(false);
   }

   protected void applyTheme() {
      if (this.bindLayoutId == 0) {
         if (this.popupInfo.isDarkTheme) {
            this.applyDarkTheme();
         } else {
            this.applyLightTheme();
         }

         FrameLayout var2 = this.attachPopupContainer;
         Resources var3 = this.getResources();
         int var1;
         if (this.popupInfo.isDarkTheme) {
            var1 = R.color._xpopup_dark_color;
         } else {
            var1 = R.color._xpopup_light_color;
         }

         var2.setBackground(XPopupUtils.createDrawable(var3.getColor(var1), this.popupInfo.borderRadius));
      }
   }

   protected int getImplLayoutId() {
      int var2 = this.bindLayoutId;
      int var1 = var2;
      if (var2 == 0) {
         var1 = R.layout._xpopup_attach_impl_list;
      }

      return var1;
   }

   protected void onCreate() {
      super.onCreate();
      RecyclerView var3 = (RecyclerView)this.findViewById(R.id.recyclerView);
      this.recyclerView = var3;
      if (this.bindLayoutId != 0) {
         var3.setLayoutManager(new LinearLayoutManager(this.getContext()));
      }

      List var4 = Arrays.asList(this.data);
      int var2 = this.bindItemLayoutId;
      int var1 = var2;
      if (var2 == 0) {
         var1 = R.layout._xpopup_adapter_text;
      }

      EasyAdapter var5 = new EasyAdapter<String>(this, var4, var1) {
         final AttachListPopupView this$0;

         {
            this.this$0 = var1;
         }

         protected void bind(ViewHolder var1, String var2, int var3) {
            var1.setText(R.id.tv_text, var2);
            if (this.this$0.iconIds != null && this.this$0.iconIds.length > var3) {
               var1.<View>getView(R.id.iv_image).setVisibility(0);
               var1.<View>getView(R.id.iv_image).setBackgroundResource(this.this$0.iconIds[var3]);
            } else {
               var1.<View>getView(R.id.iv_image).setVisibility(8);
            }

            if (this.this$0.bindItemLayoutId == 0) {
               if (this.this$0.popupInfo.isDarkTheme) {
                  ((TextView)var1.getView(R.id.tv_text)).setTextColor(this.this$0.getResources().getColor(R.color._xpopup_white_color));
               } else {
                  ((TextView)var1.getView(R.id.tv_text)).setTextColor(this.this$0.getResources().getColor(R.color._xpopup_dark_color));
               }

               ((LinearLayout)var1.getView(R.id._ll_temp)).setGravity(this.this$0.contentGravity);
            }
         }
      };
      var5.setOnItemClickListener(new MultiItemTypeAdapter$SimpleOnItemClickListener(this, var5) {
         final AttachListPopupView this$0;
         final EasyAdapter val$adapter;

         {
            this.this$0 = var1;
            this.val$adapter = var2;
         }

         @Override
         public void onItemClick(View var1, androidx.recyclerview.widget.RecyclerView.ViewHolder var2, int var3) {
            if (this.this$0.selectListener != null) {
               this.this$0.selectListener.onSelect(var3, (String)this.val$adapter.getData().get(var3));
            }

            if (this.this$0.popupInfo.autoDismiss) {
               this.this$0.dismiss();
            }
         }
      });
      this.recyclerView.setAdapter(var5);
      this.applyTheme();
   }

   public AttachListPopupView setContentGravity(int var1) {
      this.contentGravity = var1;
      return this;
   }

   public AttachListPopupView setOnSelectListener(OnSelectListener var1) {
      this.selectListener = var1;
      return this;
   }

   public AttachListPopupView setStringData(String[] var1, int[] var2) {
      this.data = var1;
      this.iconIds = var2;
      return this;
   }
}
