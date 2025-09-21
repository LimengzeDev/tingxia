package com.lxj.xpopup.impl;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.lxj.easyadapter.EasyAdapter;
import com.lxj.easyadapter.MultiItemTypeAdapter$SimpleOnItemClickListener;
import com.lxj.easyadapter.ViewHolder;
import com.lxj.xpopup.R;
import com.lxj.xpopup.XPopup;
import com.lxj.xpopup.core.CenterPopupView;
import com.lxj.xpopup.interfaces.OnSelectListener;
import com.lxj.xpopup.widget.CheckView;
import com.lxj.xpopup.widget.VerticalRecyclerView;
import java.util.Arrays;
import java.util.List;

public class CenterListPopupView extends CenterPopupView {
   int checkedPosition = -1;
   String[] data;
   int[] iconIds;
   RecyclerView recyclerView;
   private OnSelectListener selectListener;
   CharSequence title;
   TextView tv_title;

   public CenterListPopupView(Context var1, int var2, int var3) {
      super(var1);
      this.bindLayoutId = var2;
      this.bindItemLayoutId = var3;
      this.addInnerContent();
   }

   protected void applyDarkTheme() {
      super.applyDarkTheme();
      ((VerticalRecyclerView)this.recyclerView).setupDivider(true);
      this.tv_title.setTextColor(this.getResources().getColor(R.color._xpopup_white_color));
      this.findViewById(R.id.xpopup_divider).setBackgroundColor(this.getResources().getColor(R.color._xpopup_list_dark_divider));
   }

   protected void applyLightTheme() {
      super.applyLightTheme();
      ((VerticalRecyclerView)this.recyclerView).setupDivider(false);
      this.tv_title.setTextColor(this.getResources().getColor(R.color._xpopup_dark_color));
      this.findViewById(R.id.xpopup_divider).setBackgroundColor(this.getResources().getColor(R.color._xpopup_list_divider));
   }

   protected int getImplLayoutId() {
      int var1;
      if (this.bindLayoutId == 0) {
         var1 = R.layout._xpopup_center_impl_list;
      } else {
         var1 = this.bindLayoutId;
      }

      return var1;
   }

   protected int getMaxWidth() {
      int var1;
      if (this.popupInfo.maxWidth == 0) {
         var1 = (int)((float)super.getMaxWidth() * 0.8F);
      } else {
         var1 = this.popupInfo.maxWidth;
      }

      return var1;
   }

   protected void onCreate() {
      super.onCreate();
      this.recyclerView = (RecyclerView)this.findViewById(R.id.recyclerView);
      if (this.bindLayoutId != 0) {
         this.recyclerView.setLayoutManager(new LinearLayoutManager(this.getContext()));
      }

      TextView var2 = (TextView)this.findViewById(R.id.tv_title);
      this.tv_title = var2;
      if (var2 != null) {
         if (TextUtils.isEmpty(this.title)) {
            this.tv_title.setVisibility(8);
            if (this.findViewById(R.id.xpopup_divider) != null) {
               this.findViewById(R.id.xpopup_divider).setVisibility(8);
            }
         } else {
            this.tv_title.setText(this.title);
         }
      }

      List var3 = Arrays.asList(this.data);
      int var1;
      if (this.bindItemLayoutId == 0) {
         var1 = R.layout._xpopup_adapter_text_match;
      } else {
         var1 = this.bindItemLayoutId;
      }

      EasyAdapter var4 = new EasyAdapter<String>(this, var3, var1) {
         final CenterListPopupView this$0;

         {
            this.this$0 = var1;
         }

         protected void bind(ViewHolder var1, String var2, int var3) {
            var1.setText(R.id.tv_text, var2);
            int[] var5 = this.this$0.iconIds;
            byte var4 = 0;
            if (var5 != null && this.this$0.iconIds.length > var3) {
               var1.<View>getView(R.id.iv_image).setVisibility(0);
               var1.<View>getView(R.id.iv_image).setBackgroundResource(this.this$0.iconIds[var3]);
            } else {
               var1.<View>getView(R.id.iv_image).setVisibility(8);
            }

            if (this.this$0.checkedPosition != -1) {
               if (var1.getViewOrNull(R.id.check_view) != null) {
                  View var6 = var1.getView(R.id.check_view);
                  if (var3 != this.this$0.checkedPosition) {
                     var4 = 8;
                  }

                  var6.setVisibility(var4);
                  var1.<CheckView>getView(R.id.check_view).setColor(XPopup.getPrimaryColor());
               }

               TextView var7 = var1.getView(R.id.tv_text);
               if (var3 == this.this$0.checkedPosition) {
                  var3 = XPopup.getPrimaryColor();
               } else {
                  var3 = this.this$0.getResources().getColor(R.color._xpopup_title_color);
               }

               var7.setTextColor(var3);
            } else {
               if (var1.getViewOrNull(R.id.check_view) != null) {
                  var1.<View>getView(R.id.check_view).setVisibility(8);
               }

               ((TextView)var1.getView(R.id.tv_text)).setGravity(17);
            }

            if (this.this$0.bindItemLayoutId == 0) {
               if (this.this$0.popupInfo.isDarkTheme) {
                  ((TextView)var1.getView(R.id.tv_text)).setTextColor(this.this$0.getResources().getColor(R.color._xpopup_white_color));
               } else {
                  ((TextView)var1.getView(R.id.tv_text)).setTextColor(this.this$0.getResources().getColor(R.color._xpopup_dark_color));
               }
            }
         }
      };
      var4.setOnItemClickListener(new MultiItemTypeAdapter$SimpleOnItemClickListener(this, var4) {
         final CenterListPopupView this$0;
         final EasyAdapter val$adapter;

         {
            this.this$0 = var1;
            this.val$adapter = var2;
         }

         @Override
         public void onItemClick(View var1, androidx.recyclerview.widget.RecyclerView.ViewHolder var2, int var3) {
            if (this.this$0.selectListener != null && var3 >= 0 && var3 < this.val$adapter.getData().size()) {
               this.this$0.selectListener.onSelect(var3, (String)this.val$adapter.getData().get(var3));
            }

            if (this.this$0.checkedPosition != -1) {
               this.this$0.checkedPosition = var3;
               this.val$adapter.notifyDataSetChanged();
            }

            if (this.this$0.popupInfo.autoDismiss) {
               this.this$0.dismiss();
            }
         }
      });
      this.recyclerView.setAdapter(var4);
      this.applyTheme();
   }

   public CenterListPopupView setCheckedPosition(int var1) {
      this.checkedPosition = var1;
      return this;
   }

   public CenterListPopupView setOnSelectListener(OnSelectListener var1) {
      this.selectListener = var1;
      return this;
   }

   public CenterListPopupView setStringData(CharSequence var1, String[] var2, int[] var3) {
      this.title = var1;
      this.data = var2;
      this.iconIds = var3;
      return this;
   }
}
