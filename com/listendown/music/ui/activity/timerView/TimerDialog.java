package com.listendown.music.ui.activity.timerView;

import android.content.Context;
import android.view.View;
import com.listendown.music.service.MusicBinder;
import com.lxj.xpopup.core.BasePopupView;
import com.lxj.xpopup.core.BottomPopupView;
import com.nmmedit.protect.NativeUtil;
import java.lang.ref.WeakReference;

public class TimerDialog {
   private static final String TAG = "TimerDialog";
   public static long TotalMilliseconds;
   private final TimerDialog.CommentPopup commentPopup;
   public final Context context;
   public int hour = 0;
   public int min = 0;
   public WeakReference<MusicBinder> playerPresenter;
   private View root;
   private BasePopupView xp;

   static {
      NativeUtil.classes2Init0(61);
   }

   public TimerDialog(Context var1) {
      this.context = var1;
      this.commentPopup = new TimerDialog.CommentPopup(this, var1);
   }

   private native int hour2second(int var1);

   private native int min2second(int var1);

   public static native String secToTime(int var0);

   public static native String unitFormat(int var0);

   public native void dismiss();

   public native void setOnClickListener(TimerDialog.OnClickCallBack var1);

   public native void setPresenter(MusicBinder var1);

   public native void show();

   public class CommentPopup extends BottomPopupView {
      final TimerDialog this$0;

      static {
         NativeUtil.classes2Init0(928);
      }

      public CommentPopup(TimerDialog var1, Context var2) {
         super(var2);
         this.this$0 = var1;
      }

      @Override
      protected native int getImplLayoutId();

      @Override
      protected native void onCreate();

      public native void setOnClickListener(TimerDialog.OnClickCallBack var1);
   }

   public static class Data {
      String content;
      int id;
      String title = "";

      static {
         NativeUtil.classes2Init0(881);
      }

      public Data() {
         this.content = "";
         this.id = 2131231048;
      }

      public native String getContent();

      public native int getId();

      public native String getTitle();

      public native void setContent(String var1);

      public native void setId(int var1);

      public native void setTitle(String var1);
   }

   public interface OnClickCallBack {
      void OnClick(int var1, String var2, String var3);
   }
}
