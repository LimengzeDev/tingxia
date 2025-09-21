package com.listendown.music.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import com.nmmedit.protect.NativeUtil;

public class ScanView extends View {
   private static final String TAG = "ScanView";
   private int angle;
   private Bitmap bitmap;
   private Paint circlePaint;
   private ScanView.ScanThread mThread;
   private Matrix matrix;
   private Paint sectorPaint;
   private boolean start;
   private boolean threadFlag = false;
   private int viewSize;

   static {
      NativeUtil.classes2Init0(987);
   }

   public ScanView(Context var1) {
      this(var1, null);
   }

   public ScanView(Context var1, AttributeSet var2) {
      super(var1, var2);
      this.start = false;
      this.angle = 0;
      this.initBitmap();
   }

   private native void initBitmap();

   protected native void onDraw(Canvas var1);

   protected native void onMeasure(int var1, int var2);

   public native void start();

   public native void stop();

   class ScanThread extends Thread {
      final ScanView this$0;
      private ScanView view;

      static {
         NativeUtil.classes2Init0(492);
      }

      public ScanThread(ScanView var1, ScanView var2) {
         this.this$0 = var1;
         this.view = var2;
      }

      @Override
      public native void run();
   }
}
