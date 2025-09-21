package com.listendown.music.dialog;

import android.content.Context;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView.Adapter;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import com.lxj.xpopup.core.BasePopupView;
import com.lxj.xpopup.core.BottomPopupView;
import com.nmmedit.protect.NativeUtil;
import java.util.ArrayList;
import java.util.List;

public class MenuDialog2 {
   private static final String TAG = "MenuDialog2";
   private final MenuDialog2.CommentPopup commentPopup;
   private final Context context;
   private View root;
   private BasePopupView xp;

   static {
      NativeUtil.classes2Init0(47);
   }

   public MenuDialog2(Context var1, List<Integer> var2, List<String> var3, List<String> var4, List<String> var5) {
      this.context = var1;
      ArrayList var7 = new ArrayList();

      for (int var6 = 0; var6 < var3.size(); var6++) {
         MenuDialog2.Data var8 = new MenuDialog2.Data();
         var8.setTitle((String)var3.get(var6));
         var8.setContent((String)var4.get(var6));
         var8.setId((Integer)var2.get(var6));
         var8.setValue((String)var5.get(var6));
         var7.add(var8);
         Log.d("MenuDialog2", var8.toString());
      }

      this.commentPopup = new MenuDialog2.CommentPopup(var1, var7);
   }

   public MenuDialog2(Context var1, int[] var2, String[] var3, String[] var4) {
      this.context = var1;
      ArrayList var7 = new ArrayList();

      for (int var5 = 0; var5 < var3.length; var5++) {
         MenuDialog2.Data var6 = new MenuDialog2.Data();
         var6.setTitle(var3[var5]);
         var6.setContent(var4[var5]);
         var6.setId(var2[var5]);
         var7.add(var6);
      }

      this.commentPopup = new MenuDialog2.CommentPopup(var1, var7);
   }

   public native void dismiss();

   public native void setOnClickListener(MenuDialog2.OnClickCallBack var1);

   public native void show();

   public static class CommentPopup extends BottomPopupView {
      private List<MenuDialog2.Data> list;
      private MenuDialog2.OnClickCallBack onClickCallBack;

      static {
         NativeUtil.classes2Init0(158);
      }

      public CommentPopup(Context var1) {
         super(var1);
      }

      public CommentPopup(Context var1, List<MenuDialog2.Data> var2) {
         super(var1);
         this.list = var2;
      }

      @Override
      protected native int getImplLayoutId();

      @Override
      protected native void onCreate();

      public native void setOnClickListener(MenuDialog2.OnClickCallBack var1);
   }

   public static class Data {
      String content;
      int id;
      String title = "";
      String value;

      static {
         NativeUtil.classes2Init0(547);
      }

      public Data() {
         this.content = "";
         this.value = "";
         this.id = 2131231092;
      }

      public native String getContent();

      public native int getId();

      public native String getTitle();

      public native String getValue();

      public native void setContent(String var1);

      public native void setId(int var1);

      public native void setTitle(String var1);

      public native void setValue(String var1);

      @Override
      public native String toString();
   }

   public static class MenuAdapter extends Adapter<MenuDialog2.MenuViewHolder> {
      private final List<MenuDialog2.Data> list;
      private MenuDialog2.OnClickCallBack onClickCallBack;

      static {
         NativeUtil.classes2Init0(32);
      }

      public MenuAdapter(List<MenuDialog2.Data> var1) {
         this.list = var1;
      }

      public native int getItemCount();

      public native void onBindViewHolder(MenuDialog2.MenuViewHolder var1, int var2);

      public native MenuDialog2.MenuViewHolder onCreateViewHolder(ViewGroup var1, int var2);

      public native void setOnClickListener(MenuDialog2.OnClickCallBack var1);
   }

   public static class MenuViewHolder extends ViewHolder {
      ImageView img_icon;
      TextView tv_name;

      public MenuViewHolder(View var1) {
         super(var1);
         this.img_icon = (ImageView)var1.findViewById(2131362209);
         this.tv_name = (TextView)var1.findViewById(2131362775);
      }
   }

   public interface OnClickCallBack {
      void OnClick(int var1, String var2, String var3, String var4);
   }
}
