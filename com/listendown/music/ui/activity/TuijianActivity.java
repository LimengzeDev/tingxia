package com.listendown.music.ui.activity;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.nmmedit.protect.NativeUtil;

public class TuijianActivity extends AppCompatActivity {
   private Button button_weixinghao;
   private Button fanhui;
   private ImageView imageView_erweima;
   private ImageView imageView_putian;
   private LinearLayout linearLayout;
   private LinearLayout linearLayout1;
   private ImageView roundImageView;
   private TextView textView_weixinghao;
   private TextView textview_jieshao;

   static {
      NativeUtil.classes2Init0(265);
   }

   private native void copyTextToClipboard(String var1);

   private native Uri getImageUri(Context var1, Bitmap var2);

   protected native void onCreate(Bundle var1);
}
