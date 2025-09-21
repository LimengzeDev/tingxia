package com.yfoo.appupdate;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView.Adapter;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.yfoo.appupdate.util.GlideRoundTransform;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

public class WeChatOfficialAccountUpdateListAdapter extends Adapter<WeChatOfficialAccountUpdateListAdapter.ItemHolder> {
   private Context context;
   private final List<WeChatOfficialAccountUpdateListAdapter.Item> list = new ArrayList<>();
   private WeChatOfficialAccountUpdateListAdapter.OnItemClickListen onItemClickListen;

   public void add(WeChatOfficialAccountUpdateListAdapter.Item var1) {
      this.list.add(var1);
   }

   public int getItemCount() {
      return this.list.size();
   }

   public void onBindViewHolder(WeChatOfficialAccountUpdateListAdapter.ItemHolder var1, int var2) {
      String var3 = this.list.get(var2).title;
      String var4 = this.list.get(var2).info;
      var1.tvTitle.setText(var3);
      var1.tvInfo.setText(var4);
      var3 = this.list.get(var2).imageUrl;
      ((RequestBuilder)((RequestBuilder)((RequestBuilder)((RequestBuilder)Glide.with(this.context).load(var3).placeholder(R.drawable.bg_gray4))
                  .error(R.drawable.bg_gray4))
               .diskCacheStrategy(DiskCacheStrategy.ALL))
            .transform(new GlideRoundTransform(this.context, 100)))
         .into(var1.imageView);
      var1.itemView.setOnClickListener(new WeChatOfficialAccountUpdateListAdapter$$ExternalSyntheticLambda0(this, var2));
   }

   public WeChatOfficialAccountUpdateListAdapter.ItemHolder onCreateViewHolder(ViewGroup var1, int var2) {
      View var3 = LayoutInflater.from(var1.getContext()).inflate(R.layout.item_we_chat_official_account_update, var1, false);
      this.context = var3.getContext();
      return new WeChatOfficialAccountUpdateListAdapter.ItemHolder(var3);
   }

   public void setOnItemClickListen(WeChatOfficialAccountUpdateListAdapter.OnItemClickListen var1) {
      this.onItemClickListen = var1;
   }

   public static class Item {
      public String imageUrl;
      public String info;
      public String revert;
      public String title = "";
      public String url;

      public Item() {
         this.info = "";
         this.url = "";
         this.imageUrl = "";
         this.revert = "";
      }

      public static WeChatOfficialAccountUpdateListAdapter.Item toItem(JSONObject var0) throws JSONException {
         WeChatOfficialAccountUpdateListAdapter.Item var5 = new WeChatOfficialAccountUpdateListAdapter.Item();
         String var2 = var0.getString("name");
         String var4 = var0.getString("info");
         String var3 = var0.getString("url");
         String var1 = var0.getString("image");
         String var6 = var0.getString("revert");
         var5.title = var2;
         var5.info = var4;
         var5.url = var3;
         var5.imageUrl = var1;
         var5.revert = var6;
         return var5;
      }
   }

   public static class ItemHolder extends ViewHolder {
      public ImageView imageView;
      public TextView tvInfo;
      public TextView tvTitle;

      public ItemHolder(View var1) {
         super(var1);
         this.imageView = (ImageView)var1.findViewById(R.id.imageView);
         this.tvTitle = (TextView)var1.findViewById(R.id.tvTitle);
         this.tvInfo = (TextView)var1.findViewById(R.id.tvInfo);
      }
   }

   public interface OnItemClickListen {
      void onItemClick(WeChatOfficialAccountUpdateListAdapter.Item var1);
   }
}
