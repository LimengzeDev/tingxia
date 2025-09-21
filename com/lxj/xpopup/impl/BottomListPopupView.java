package com.lxj.xpopup.impl;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.lxj.easyadapter.EasyAdapter;
import com.lxj.easyadapter.MultiItemTypeAdapter$SimpleOnItemClickListener;
import com.lxj.easyadapter.ViewHolder;
import com.lxj.xpopup.R;
import com.lxj.xpopup.XPopup;
import com.lxj.xpopup.core.BottomPopupView;
import com.lxj.xpopup.interfaces.OnSelectListener;
import com.lxj.xpopup.util.XPopupUtils;
import com.lxj.xpopup.widget.CheckView;
import com.lxj.xpopup.widget.VerticalRecyclerView;
import java.util.Arrays;
import java.util.List;

public class BottomListPopupView extends BottomPopupView {
   protected int bindItemLayoutId;
   protected int bindLayoutId;
   int checkedPosition = -1;
   String[] data;
   int[] iconIds;
   RecyclerView recyclerView;
   private OnSelectListener selectListener;
   CharSequence title;
   TextView tv_cancel;
   TextView tv_title;
   View vv_divider;

   public BottomListPopupView(Context var1, int var2, int var3) {
      super(var1);
      this.bindLayoutId = var2;
      this.bindItemLayoutId = var3;
      this.addInnerContent();
   }

   protected void applyDarkTheme() {
      super.applyDarkTheme();
      ((VerticalRecyclerView)this.recyclerView).setupDivider(true);
      this.tv_title.setTextColor(this.getResources().getColor(R.color._xpopup_white_color));
      TextView var1 = this.tv_cancel;
      if (var1 != null) {
         var1.setTextColor(this.getResources().getColor(R.color._xpopup_white_color));
      }

      this.findViewById(R.id.xpopup_divider).setBackgroundColor(this.getResources().getColor(R.color._xpopup_list_dark_divider));
      View var2 = this.vv_divider;
      if (var2 != null) {
         var2.setBackgroundColor(Color.parseColor("#1B1B1B"));
      }

      this.getPopupImplView()
         .setBackground(
            XPopupUtils.createDrawable(
               this.getResources().getColor(R.color._xpopup_dark_color), this.popupInfo.borderRadius, this.popupInfo.borderRadius, 0.0F, 0.0F
            )
         );
   }

   protected void applyLightTheme() {
      super.applyLightTheme();
      ((VerticalRecyclerView)this.recyclerView).setupDivider(false);
      this.tv_title.setTextColor(this.getResources().getColor(R.color._xpopup_dark_color));
      TextView var1 = this.tv_cancel;
      if (var1 != null) {
         var1.setTextColor(this.getResources().getColor(R.color._xpopup_dark_color));
      }

      this.findViewById(R.id.xpopup_divider).setBackgroundColor(this.getResources().getColor(R.color._xpopup_list_divider));
      View var2 = this.vv_divider;
      if (var2 != null) {
         var2.setBackgroundColor(this.getResources().getColor(R.color._xpopup_white_color));
      }

      this.getPopupImplView()
         .setBackground(
            XPopupUtils.createDrawable(
               this.getResources().getColor(R.color._xpopup_light_color), this.popupInfo.borderRadius, this.popupInfo.borderRadius, 0.0F, 0.0F
            )
         );
   }

   protected void applyTheme() {
      if (this.bindLayoutId == 0) {
         if (this.popupInfo.isDarkTheme) {
            this.applyDarkTheme();
         } else {
            this.applyLightTheme();
         }
      }
   }

   protected int getImplLayoutId() {
      int var2 = this.bindLayoutId;
      int var1 = var2;
      if (var2 == 0) {
         var1 = R.layout._xpopup_bottom_impl_list;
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

      this.tv_title = (TextView)this.findViewById(R.id.tv_title);
      this.tv_cancel = (TextView)this.findViewById(R.id.tv_cancel);
      this.vv_divider = this.findViewById(R.id.vv_divider);
      TextView var4 = this.tv_cancel;
      if (var4 != null) {
         var4.setOnClickListener(new OnClickListener(this) {
            final BottomListPopupView this$0;

            {
               this.this$0 = var1;
            }

            public void onClick(View var1) {
               this.this$0.dismiss();
            }
         });
      }

      if (this.tv_title != null) {
         if (TextUtils.isEmpty(this.title)) {
            this.tv_title.setVisibility(8);
            if (this.findViewById(R.id.xpopup_divider) != null) {
               this.findViewById(R.id.xpopup_divider).setVisibility(8);
            }
         } else {
            this.tv_title.setText(this.title);
         }
      }

      List var5 = Arrays.asList(this.data);
      int var2 = this.bindItemLayoutId;
      int var1 = var2;
      if (var2 == 0) {
         var1 = R.layout._xpopup_adapter_text_match;
      }

      EasyAdapter var6 = new EasyAdapter<String>(this, var5, var1) {
         final BottomListPopupView this$0;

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
      var6.setOnItemClickListener(new MultiItemTypeAdapter$SimpleOnItemClickListener(this, var6) {
         final BottomListPopupView this$0;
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

            if (this.this$0.checkedPosition != -1) {
               this.this$0.checkedPosition = var3;
               this.val$adapter.notifyDataSetChanged();
            }

            this.this$0.postDelayed(new Runnable(this) {
               final <unrepresentable> this$1;

               {
                  this.this$1 = var1;
               }

               @Override
               public void run() {
                  if (this.this$1.this$0.popupInfo.autoDismiss) {
                     this.this$1.this$0.dismiss();
                  }
               }
            }, 100L);
         }
      });
      this.recyclerView.setAdapter(var6);
      this.applyTheme();
   }

   public BottomListPopupView setCheckedPosition(int var1) {
      this.checkedPosition = var1;
      return this;
   }

   public BottomListPopupView setOnSelectListener(OnSelectListener var1) {
      this.selectListener = var1;
      return this;
   }

   public BottomListPopupView setStringData(CharSequence var1, String[] var2, int[] var3) {
      this.title = var1;
      this.data = var2;
      this.iconIds = var3;
      return this;
   }
}
