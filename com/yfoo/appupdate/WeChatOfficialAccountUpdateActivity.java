package com.yfoo.appupdate;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.yfoo.appupdate.util.HttpUtil;

public class WeChatOfficialAccountUpdateActivity extends AppCompatActivity {
   public static String updateContent;
   public static String url;
   private WeChatOfficialAccountUpdateListAdapter adapter;
   private boolean isGoToUrl = false;
   private TextView tvRevert;

   private void initUpdate() {
      new HttpUtil().get(url, new WeChatOfficialAccountUpdateActivity$$ExternalSyntheticLambda1(this));
   }

   public static void setUrl(String var0) {
      url = var0;
   }

   public static void update(Context var0, String var1) {
      var0.startActivity(new Intent(var0, WeChatOfficialAccountUpdateActivity.class));
      updateContent = var1;
   }

   protected void onCreate(Bundle var1) {
      super.onCreate(var1);
      this.setContentView(R.layout.activity_we_chat_official_account_update);
      ((TextView)this.findViewById(R.id.tv_content)).setText(updateContent);
      this.tvRevert = (TextView)this.findViewById(R.id.tvRevert);
      RecyclerView var3 = (RecyclerView)this.findViewById(R.id.recyclerView);
      var3.setLayoutManager(new LinearLayoutManager(this));
      WeChatOfficialAccountUpdateListAdapter var2 = new WeChatOfficialAccountUpdateListAdapter();
      this.adapter = var2;
      var3.setAdapter(var2);
      this.adapter.setOnItemClickListen(new WeChatOfficialAccountUpdateActivity$$ExternalSyntheticLambda0(this));
      this.initUpdate();
   }

   public boolean onKeyDown(int var1, KeyEvent var2) {
      return var1 == 4 ? false : super.onKeyDown(var1, var2);
   }
}
