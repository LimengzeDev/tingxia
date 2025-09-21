package com.davemorrissey.labs.subscaleview;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Bitmap.Config;
import android.graphics.Paint.Style;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Handler;
import android.os.Message;
import android.os.Handler.Callback;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.TypedValue;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.GestureDetector.SimpleOnGestureListener;
import android.view.View.MeasureSpec;
import android.view.View.OnLongClickListener;
import com.davemorrissey.labs.subscaleview.decoder.CompatDecoderFactory;
import com.davemorrissey.labs.subscaleview.decoder.DecoderFactory;
import com.davemorrissey.labs.subscaleview.decoder.ImageDecoder;
import com.davemorrissey.labs.subscaleview.decoder.ImageRegionDecoder;
import com.davemorrissey.labs.subscaleview.decoder.SkiaImageDecoder;
import com.davemorrissey.labs.subscaleview.decoder.SkiaImageRegionDecoder;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Map.Entry;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

public class SubsamplingScaleImageView extends View {
   public static final int EASE_IN_OUT_QUAD = 2;
   public static final int EASE_OUT_QUAD = 1;
   private static final int MESSAGE_LONG_CLICK = 1;
   public static final int ORIENTATION_0 = 0;
   public static final int ORIENTATION_180 = 180;
   public static final int ORIENTATION_270 = 270;
   public static final int ORIENTATION_90 = 90;
   public static final int ORIENTATION_USE_EXIF = -1;
   public static final int ORIGIN_ANIM = 1;
   public static final int ORIGIN_DOUBLE_TAP_ZOOM = 4;
   public static final int ORIGIN_FLING = 3;
   public static final int ORIGIN_TOUCH = 2;
   public static final int PAN_LIMIT_CENTER = 3;
   public static final int PAN_LIMIT_INSIDE = 1;
   public static final int PAN_LIMIT_OUTSIDE = 2;
   public static final int SCALE_TYPE_CENTER_CROP = 2;
   public static final int SCALE_TYPE_CENTER_INSIDE = 1;
   public static final int SCALE_TYPE_CUSTOM = 3;
   public static final int SCALE_TYPE_START = 4;
   private static final String TAG = "SubsamplingScaleImageView";
   public static final int TILE_SIZE_AUTO = Integer.MAX_VALUE;
   private static final List<Integer> VALID_EASING_STYLES;
   private static final List<Integer> VALID_ORIENTATIONS = Arrays.asList(0, 90, 180, 270, -1);
   private static final List<Integer> VALID_PAN_LIMITS;
   private static final List<Integer> VALID_SCALE_TYPES;
   private static final List<Integer> VALID_ZOOM_STYLES;
   public static final int ZOOM_FOCUS_CENTER = 2;
   public static final int ZOOM_FOCUS_CENTER_IMMEDIATE = 3;
   public static final int ZOOM_FOCUS_FIXED = 1;
   private static Config preferredBitmapConfig;
   private SubsamplingScaleImageView.Anim anim;
   private Bitmap bitmap;
   private DecoderFactory<? extends ImageDecoder> bitmapDecoderFactory;
   private boolean bitmapIsCached;
   private boolean bitmapIsPreview;
   private Paint bitmapPaint;
   private boolean debug;
   private Paint debugLinePaint;
   private Paint debugTextPaint;
   private ImageRegionDecoder decoder;
   private final ReadWriteLock decoderLock;
   private final float density;
   private GestureDetector detector;
   private int doubleTapZoomDuration;
   private float doubleTapZoomScale;
   private int doubleTapZoomStyle;
   private final float[] dstArray;
   private boolean eagerLoadingEnabled;
   private Executor executor;
   private int fullImageSampleSize;
   private final Handler handler;
   private boolean imageLoadedSent;
   private boolean isPanning;
   private boolean isQuickScaling;
   private boolean isZooming;
   private Matrix matrix;
   private float maxScale;
   private int maxTileHeight;
   private int maxTileWidth;
   private int maxTouchCount;
   private float minScale;
   private int minimumScaleType;
   private int minimumTileDpi;
   private SubsamplingScaleImageView.OnImageEventListener onImageEventListener;
   private OnLongClickListener onLongClickListener;
   private SubsamplingScaleImageView.OnStateChangedListener onStateChangedListener;
   private int orientation = 0;
   private Rect pRegion;
   private boolean panEnabled;
   private int panLimit;
   private Float pendingScale;
   private boolean quickScaleEnabled;
   private float quickScaleLastDistance;
   private boolean quickScaleMoved;
   private PointF quickScaleSCenter;
   private final float quickScaleThreshold;
   private PointF quickScaleVLastPoint;
   private PointF quickScaleVStart;
   private boolean readySent;
   private DecoderFactory<? extends ImageRegionDecoder> regionDecoderFactory;
   private int sHeight;
   private int sOrientation;
   private PointF sPendingCenter;
   private RectF sRect;
   private Rect sRegion;
   private PointF sRequestedCenter;
   private int sWidth;
   private SubsamplingScaleImageView.ScaleAndTranslate satTemp;
   private float scale;
   private float scaleStart;
   private GestureDetector singleDetector;
   private final float[] srcArray;
   private Paint tileBgPaint;
   private Map<Integer, List<SubsamplingScaleImageView.Tile>> tileMap;
   private Uri uri;
   private PointF vCenterStart;
   private float vDistStart;
   private PointF vTranslate;
   private PointF vTranslateBefore;
   private PointF vTranslateStart;
   private boolean zoomEnabled;

   static {
      Integer var2 = 1;
      Integer var0 = 2;
      Integer var1 = 3;
      VALID_ZOOM_STYLES = Arrays.asList(var2, var0, var1);
      VALID_EASING_STYLES = Arrays.asList(var0, var2);
      VALID_PAN_LIMITS = Arrays.asList(var2, var0, var1);
      VALID_SCALE_TYPES = Arrays.asList(var0, var2, var1, 4);
   }

   public SubsamplingScaleImageView(Context var1) {
      this(var1, null);
   }

   public SubsamplingScaleImageView(Context var1, AttributeSet var2) {
      super(var1, var2);
      this.maxScale = 2.0F;
      this.minScale = this.minScale();
      this.minimumTileDpi = -1;
      this.panLimit = 1;
      this.minimumScaleType = 1;
      this.maxTileWidth = Integer.MAX_VALUE;
      this.maxTileHeight = Integer.MAX_VALUE;
      this.executor = AsyncTask.THREAD_POOL_EXECUTOR;
      this.eagerLoadingEnabled = true;
      this.panEnabled = true;
      this.zoomEnabled = true;
      this.quickScaleEnabled = true;
      this.doubleTapZoomScale = 1.0F;
      this.doubleTapZoomStyle = 1;
      this.doubleTapZoomDuration = 500;
      this.decoderLock = new ReentrantReadWriteLock(true);
      this.bitmapDecoderFactory = new CompatDecoderFactory<>(SkiaImageDecoder.class);
      this.regionDecoderFactory = new CompatDecoderFactory<>(SkiaImageRegionDecoder.class);
      this.srcArray = new float[8];
      this.dstArray = new float[8];
      this.density = this.getResources().getDisplayMetrics().density;
      this.setMinimumDpi(160);
      this.setDoubleTapZoomDpi(160);
      this.setMinimumTileDpi(320);
      this.setGestureDetector(var1);
      this.handler = new Handler(new Callback(this) {
         final SubsamplingScaleImageView this$0;

         {
            this.this$0 = var1;
         }

         public boolean handleMessage(Message var1) {
            if (var1.what == 1 && this.this$0.onLongClickListener != null) {
               this.this$0.maxTouchCount = 0;
               SubsamplingScaleImageView var2 = this.this$0;
               var2.setOnLongClickListener(var2.onLongClickListener);
               this.this$0.performLongClick();
               this.this$0.setOnLongClickListener(null);
            }

            return true;
         }
      });
      if (var2 != null) {
         TypedArray var4 = this.getContext().obtainStyledAttributes(var2, R.styleable.SubsamplingScaleImageView);
         if (var4.hasValue(R.styleable.SubsamplingScaleImageView_assetName)) {
            String var5 = var4.getString(R.styleable.SubsamplingScaleImageView_assetName);
            if (var5 != null && var5.length() > 0) {
               this.setImage(ImageSource.asset(var5).tilingEnabled());
            }
         }

         if (var4.hasValue(R.styleable.SubsamplingScaleImageView_src)) {
            int var3 = var4.getResourceId(R.styleable.SubsamplingScaleImageView_src, 0);
            if (var3 > 0) {
               this.setImage(ImageSource.resource(var3).tilingEnabled());
            }
         }

         if (var4.hasValue(R.styleable.SubsamplingScaleImageView_panEnabled)) {
            this.setPanEnabled(var4.getBoolean(R.styleable.SubsamplingScaleImageView_panEnabled, true));
         }

         if (var4.hasValue(R.styleable.SubsamplingScaleImageView_zoomEnabled)) {
            this.setZoomEnabled(var4.getBoolean(R.styleable.SubsamplingScaleImageView_zoomEnabled, true));
         }

         if (var4.hasValue(R.styleable.SubsamplingScaleImageView_quickScaleEnabled)) {
            this.setQuickScaleEnabled(var4.getBoolean(R.styleable.SubsamplingScaleImageView_quickScaleEnabled, true));
         }

         if (var4.hasValue(R.styleable.SubsamplingScaleImageView_tileBackgroundColor)) {
            this.setTileBackgroundColor(var4.getColor(R.styleable.SubsamplingScaleImageView_tileBackgroundColor, Color.argb(0, 0, 0, 0)));
         }

         var4.recycle();
      }

      this.quickScaleThreshold = TypedValue.applyDimension(1, 20.0F, var1.getResources().getDisplayMetrics());
   }

   private int calculateInSampleSize(float var1) {
      float var2 = var1;
      if (this.minimumTileDpi > 0) {
         DisplayMetrics var7 = this.getResources().getDisplayMetrics();
         var2 = (var7.xdpi + var7.ydpi) / 2.0F;
         var2 = var1 * ((float)this.minimumTileDpi / var2);
      }

      int var5 = (int)((float)this.sWidth() * var2);
      int var6 = (int)((float)this.sHeight() * var2);
      if (var5 != 0 && var6 != 0) {
         int var3 = this.sHeight();
         int var4 = 1;
         if (var3 <= var6 && this.sWidth() <= var5) {
            var3 = 1;
         } else {
            var3 = Math.round((float)this.sHeight() / (float)var6);
            var5 = Math.round((float)this.sWidth() / (float)var5);
            if (var3 >= var5) {
               var3 = var5;
            }
         }

         while (true) {
            var5 = var4 * 2;
            if (var5 >= var3) {
               return var4;
            }

            var4 = var5;
         }
      } else {
         return 32;
      }
   }

   private boolean checkImageLoaded() {
      boolean var1 = this.isBaseLayerReady();
      if (!this.imageLoadedSent && var1) {
         this.preDraw();
         this.imageLoadedSent = true;
         this.onImageLoaded();
         SubsamplingScaleImageView.OnImageEventListener var2 = this.onImageEventListener;
         if (var2 != null) {
            var2.onImageLoaded();
         }
      }

      return var1;
   }

   private boolean checkReady() {
      boolean var1;
      if (this.getWidth() <= 0 || this.getHeight() <= 0 || this.sWidth <= 0 || this.sHeight <= 0 || this.bitmap == null && !this.isBaseLayerReady()) {
         var1 = false;
      } else {
         var1 = true;
      }

      if (!this.readySent && var1) {
         this.preDraw();
         this.readySent = true;
         this.onReady();
         SubsamplingScaleImageView.OnImageEventListener var2 = this.onImageEventListener;
         if (var2 != null) {
            var2.onReady();
         }
      }

      return var1;
   }

   private void createPaints() {
      if (this.bitmapPaint == null) {
         Paint var1 = new Paint();
         this.bitmapPaint = var1;
         var1.setAntiAlias(true);
         this.bitmapPaint.setFilterBitmap(true);
         this.bitmapPaint.setDither(true);
      }

      if ((this.debugTextPaint == null || this.debugLinePaint == null) && this.debug) {
         Paint var2 = new Paint();
         this.debugTextPaint = var2;
         var2.setTextSize((float)this.px(12));
         this.debugTextPaint.setColor(-65281);
         this.debugTextPaint.setStyle(Style.FILL);
         var2 = new Paint();
         this.debugLinePaint = var2;
         var2.setColor(-65281);
         this.debugLinePaint.setStyle(Style.STROKE);
         this.debugLinePaint.setStrokeWidth((float)this.px(1));
      }
   }

   private void debug(String var1, Object... var2) {
      if (this.debug) {
         Log.d(TAG, String.format(var1, var2));
      }
   }

   private float distance(float var1, float var2, float var3, float var4) {
      var1 -= var2;
      var2 = var3 - var4;
      return (float)Math.sqrt((double)(var1 * var1 + var2 * var2));
   }

   private void doubleTapZoom(PointF var1, PointF var2) {
      if (!this.panEnabled) {
         PointF var7 = this.sRequestedCenter;
         if (var7 != null) {
            var1.x = var7.x;
            var1.y = this.sRequestedCenter.y;
         } else {
            var1.x = (float)(this.sWidth() / 2);
            var1.y = (float)(this.sHeight() / 2);
         }
      }

      float var3 = Math.min(this.maxScale, this.doubleTapZoomScale);
      float var4 = this.scale;
      boolean var5;
      if (!((double)var4 <= (double)var3 * 0.9) && var4 != this.minScale) {
         var5 = false;
      } else {
         var5 = true;
      }

      if (!var5) {
         var3 = this.minScale();
      }

      int var6 = this.doubleTapZoomStyle;
      if (var6 == 3) {
         this.setScaleAndCenter(var3, var1);
      } else if (var6 == 2 || !var5 || !this.panEnabled) {
         new SubsamplingScaleImageView.AnimationBuilder(this, var3, var1)
            .withInterruptible(false)
            .withDuration((long)this.doubleTapZoomDuration)
            .withOrigin(4)
            .start();
      } else if (var6 == 1) {
         new SubsamplingScaleImageView.AnimationBuilder(this, var3, var1, var2)
            .withInterruptible(false)
            .withDuration((long)this.doubleTapZoomDuration)
            .withOrigin(4)
            .start();
      }

      this.invalidate();
   }

   private float ease(int var1, long var2, float var4, float var5, long var6) {
      if (var1 != 1) {
         if (var1 == 2) {
            return this.easeInOutQuad(var2, var4, var5, var6);
         } else {
            StringBuilder var8 = new StringBuilder();
            var8.append("Unexpected easing type: ");
            var8.append(var1);
            throw new IllegalStateException(var8.toString());
         }
      } else {
         return this.easeOutQuad(var2, var4, var5, var6);
      }
   }

   private float easeInOutQuad(long var1, float var3, float var4, long var5) {
      float var8 = (float)var1 / ((float)var5 / 2.0F);
      float var7;
      if (var8 < 1.0F) {
         var7 = var4 / 2.0F * var8;
         var4 = var8;
      } else {
         var8--;
         var7 = -var4 / 2.0F;
         var4 = var8 * (var8 - 2.0F) - 1.0F;
      }

      return var7 * var4 + var3;
   }

   private float easeOutQuad(long var1, float var3, float var4, long var5) {
      float var7 = (float)var1 / (float)var5;
      return -var4 * var7 * (var7 - 2.0F) + var3;
   }

   private void execute(AsyncTask<Void, Void, ?> var1) {
      var1.executeOnExecutor(this.executor, new Void[0]);
   }

   private void fileSRect(Rect var1, Rect var2) {
      if (this.getRequiredRotation() == 0) {
         var2.set(var1);
      } else if (this.getRequiredRotation() == 90) {
         var2.set(var1.top, this.sHeight - var1.right, var1.bottom, this.sHeight - var1.left);
      } else if (this.getRequiredRotation() == 180) {
         var2.set(this.sWidth - var1.right, this.sHeight - var1.bottom, this.sWidth - var1.left, this.sHeight - var1.top);
      } else {
         var2.set(this.sWidth - var1.bottom, var1.left, this.sWidth - var1.top, var1.right);
      }
   }

   private void fitToBounds(boolean var1) {
      boolean var2;
      if (this.vTranslate == null) {
         var2 = true;
         this.vTranslate = new PointF(0.0F, 0.0F);
      } else {
         var2 = false;
      }

      if (this.satTemp == null) {
         this.satTemp = new SubsamplingScaleImageView.ScaleAndTranslate(0.0F, new PointF(0.0F, 0.0F));
      }

      this.satTemp.scale = this.scale;
      this.satTemp.vTranslate.set(this.vTranslate);
      this.fitToBounds(var1, this.satTemp);
      this.scale = this.satTemp.scale;
      this.vTranslate.set(this.satTemp.vTranslate);
      if (var2 && this.minimumScaleType != 4) {
         this.vTranslate.set(this.vTranslateForSCenter((float)(this.sWidth() / 2), (float)(this.sHeight() / 2), this.scale));
      }
   }

   private void fitToBounds(boolean var1, SubsamplingScaleImageView.ScaleAndTranslate var2) {
      boolean var9 = var1;
      if (this.panLimit == 2) {
         var9 = var1;
         if (this.isReady()) {
            var9 = false;
         }
      }

      PointF var10 = var2.vTranslate;
      float var6 = this.limitedScale(var2.scale);
      float var5 = (float)this.sWidth() * var6;
      float var7 = (float)this.sHeight() * var6;
      if (this.panLimit == 3 && this.isReady()) {
         var10.x = Math.max(var10.x, (float)(this.getWidth() / 2) - var5);
         var10.y = Math.max(var10.y, (float)(this.getHeight() / 2) - var7);
      } else if (var9) {
         var10.x = Math.max(var10.x, (float)this.getWidth() - var5);
         var10.y = Math.max(var10.y, (float)this.getHeight() - var7);
      } else {
         var10.x = Math.max(var10.x, -var5);
         var10.y = Math.max(var10.y, -var7);
      }

      int var8 = this.getPaddingLeft();
      float var4 = 0.5F;
      float var3;
      if (var8 <= 0 && this.getPaddingRight() <= 0) {
         var3 = 0.5F;
      } else {
         var3 = (float)this.getPaddingLeft() / (float)(this.getPaddingLeft() + this.getPaddingRight());
      }

      if (this.getPaddingTop() > 0 || this.getPaddingBottom() > 0) {
         var4 = (float)this.getPaddingTop() / (float)(this.getPaddingTop() + this.getPaddingBottom());
      }

      label61: {
         if (this.panLimit == 3 && this.isReady()) {
            var3 = (float)Math.max(0, this.getWidth() / 2);
            var8 = Math.max(0, this.getHeight() / 2);
         } else {
            if (var9) {
               var5 = Math.max(0.0F, ((float)this.getWidth() - var5) * var3);
               var3 = Math.max(0.0F, ((float)this.getHeight() - var7) * var4);
               var4 = var5;
               break label61;
            }

            var3 = (float)Math.max(0, this.getWidth());
            var8 = Math.max(0, this.getHeight());
         }

         var5 = (float)var8;
         var4 = var3;
         var3 = var5;
      }

      var10.x = Math.min(var10.x, var4);
      var10.y = Math.min(var10.y, var3);
      var2.scale = var6;
   }

   private int getExifOrientation(Context param1, String param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 2
      // 001: ldc_w "content"
      // 004: invokevirtual java/lang/String.startsWith (Ljava/lang/String;)Z
      // 007: istore 7
      // 009: bipush 0
      // 00a: istore 6
      // 00c: bipush 0
      // 00d: istore 5
      // 00f: bipush 0
      // 010: istore 3
      // 011: iload 7
      // 013: ifeq 111
      // 016: aconst_null
      // 017: astore 8
      // 019: aconst_null
      // 01a: astore 9
      // 01c: aload 1
      // 01d: invokevirtual android/content/Context.getContentResolver ()Landroid/content/ContentResolver;
      // 020: aload 2
      // 021: invokestatic android/net/Uri.parse (Ljava/lang/String;)Landroid/net/Uri;
      // 024: bipush 1
      // 025: anewarray 356
      // 028: dup
      // 029: bipush 0
      // 02a: ldc_w "orientation"
      // 02d: aastore
      // 02e: aconst_null
      // 02f: aconst_null
      // 030: aconst_null
      // 031: invokevirtual android/content/ContentResolver.query (Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;
      // 034: astore 1
      // 035: iload 3
      // 036: istore 4
      // 038: aload 1
      // 039: ifnull 0cc
      // 03c: iload 3
      // 03d: istore 4
      // 03f: aload 1
      // 040: astore 9
      // 042: aload 1
      // 043: astore 8
      // 045: aload 1
      // 046: invokeinterface android/database/Cursor.moveToFirst ()Z 1
      // 04b: ifeq 0cc
      // 04e: aload 1
      // 04f: astore 9
      // 051: aload 1
      // 052: astore 8
      // 054: aload 1
      // 055: bipush 0
      // 056: invokeinterface android/database/Cursor.getInt (I)I 2
      // 05b: istore 4
      // 05d: aload 1
      // 05e: astore 9
      // 060: aload 1
      // 061: astore 8
      // 063: getstatic com/davemorrissey/labs/subscaleview/SubsamplingScaleImageView.VALID_ORIENTATIONS Ljava/util/List;
      // 066: iload 4
      // 068: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 06b: invokeinterface java/util/List.contains (Ljava/lang/Object;)Z 2
      // 070: ifeq 07c
      // 073: iload 4
      // 075: bipush -1
      // 076: if_icmpeq 07c
      // 079: goto 0cc
      // 07c: aload 1
      // 07d: astore 9
      // 07f: aload 1
      // 080: astore 8
      // 082: getstatic com/davemorrissey/labs/subscaleview/SubsamplingScaleImageView.TAG Ljava/lang/String;
      // 085: astore 2
      // 086: aload 1
      // 087: astore 9
      // 089: aload 1
      // 08a: astore 8
      // 08c: new java/lang/StringBuilder
      // 08f: astore 10
      // 091: aload 1
      // 092: astore 9
      // 094: aload 1
      // 095: astore 8
      // 097: aload 10
      // 099: invokespecial java/lang/StringBuilder.<init> ()V
      // 09c: aload 1
      // 09d: astore 9
      // 09f: aload 1
      // 0a0: astore 8
      // 0a2: aload 10
      // 0a4: ldc_w "Unsupported orientation: "
      // 0a7: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0aa: pop
      // 0ab: aload 1
      // 0ac: astore 9
      // 0ae: aload 1
      // 0af: astore 8
      // 0b1: aload 10
      // 0b3: iload 4
      // 0b5: invokevirtual java/lang/StringBuilder.append (I)Ljava/lang/StringBuilder;
      // 0b8: pop
      // 0b9: aload 1
      // 0ba: astore 9
      // 0bc: aload 1
      // 0bd: astore 8
      // 0bf: aload 2
      // 0c0: aload 10
      // 0c2: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 0c5: invokestatic android/util/Log.w (Ljava/lang/String;Ljava/lang/String;)I
      // 0c8: pop
      // 0c9: iload 3
      // 0ca: istore 4
      // 0cc: iload 4
      // 0ce: istore 3
      // 0cf: aload 1
      // 0d0: ifnull 1b7
      // 0d3: iload 4
      // 0d5: istore 3
      // 0d6: aload 1
      // 0d7: invokeinterface android/database/Cursor.close ()V 1
      // 0dc: goto 1b7
      // 0df: astore 1
      // 0e0: goto 103
      // 0e3: astore 1
      // 0e4: aload 8
      // 0e6: astore 9
      // 0e8: getstatic com/davemorrissey/labs/subscaleview/SubsamplingScaleImageView.TAG Ljava/lang/String;
      // 0eb: ldc_w "Could not get orientation of image from media store"
      // 0ee: invokestatic android/util/Log.w (Ljava/lang/String;Ljava/lang/String;)I
      // 0f1: pop
      // 0f2: iload 5
      // 0f4: istore 3
      // 0f5: aload 8
      // 0f7: ifnull 1b7
      // 0fa: aload 8
      // 0fc: astore 1
      // 0fd: iload 6
      // 0ff: istore 3
      // 100: goto 0d6
      // 103: aload 9
      // 105: ifnull 10f
      // 108: aload 9
      // 10a: invokeinterface android/database/Cursor.close ()V 1
      // 10f: aload 1
      // 110: athrow
      // 111: iload 5
      // 113: istore 3
      // 114: aload 2
      // 115: ldc_w "file:///"
      // 118: invokevirtual java/lang/String.startsWith (Ljava/lang/String;)Z
      // 11b: ifeq 1b7
      // 11e: iload 5
      // 120: istore 3
      // 121: aload 2
      // 122: ldc_w "file:///android_asset/"
      // 125: invokevirtual java/lang/String.startsWith (Ljava/lang/String;)Z
      // 128: ifne 1b7
      // 12b: new androidx/exifinterface/media/ExifInterface
      // 12e: astore 1
      // 12f: aload 1
      // 130: aload 2
      // 131: bipush 7
      // 133: invokevirtual java/lang/String.substring (I)Ljava/lang/String;
      // 136: invokespecial androidx/exifinterface/media/ExifInterface.<init> (Ljava/lang/String;)V
      // 139: aload 1
      // 13a: ldc_w "Orientation"
      // 13d: bipush 1
      // 13e: invokevirtual androidx/exifinterface/media/ExifInterface.getAttributeInt (Ljava/lang/String;I)I
      // 141: istore 4
      // 143: iload 5
      // 145: istore 3
      // 146: iload 4
      // 148: bipush 1
      // 149: if_icmpeq 1b7
      // 14c: iload 4
      // 14e: ifne 157
      // 151: iload 5
      // 153: istore 3
      // 154: goto 1b7
      // 157: iload 4
      // 159: bipush 6
      // 15b: if_icmpne 164
      // 15e: bipush 90
      // 160: istore 3
      // 161: goto 1b7
      // 164: iload 4
      // 166: bipush 3
      // 167: if_icmpne 171
      // 16a: sipush 180
      // 16d: istore 3
      // 16e: goto 1b7
      // 171: iload 4
      // 173: bipush 8
      // 175: if_icmpne 17f
      // 178: sipush 270
      // 17b: istore 3
      // 17c: goto 1b7
      // 17f: getstatic com/davemorrissey/labs/subscaleview/SubsamplingScaleImageView.TAG Ljava/lang/String;
      // 182: astore 2
      // 183: new java/lang/StringBuilder
      // 186: astore 1
      // 187: aload 1
      // 188: invokespecial java/lang/StringBuilder.<init> ()V
      // 18b: aload 1
      // 18c: ldc_w "Unsupported EXIF orientation: "
      // 18f: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 192: pop
      // 193: aload 1
      // 194: iload 4
      // 196: invokevirtual java/lang/StringBuilder.append (I)Ljava/lang/StringBuilder;
      // 199: pop
      // 19a: aload 2
      // 19b: aload 1
      // 19c: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 19f: invokestatic android/util/Log.w (Ljava/lang/String;Ljava/lang/String;)I
      // 1a2: pop
      // 1a3: iload 5
      // 1a5: istore 3
      // 1a6: goto 1b7
      // 1a9: astore 1
      // 1aa: getstatic com/davemorrissey/labs/subscaleview/SubsamplingScaleImageView.TAG Ljava/lang/String;
      // 1ad: ldc_w "Could not get EXIF orientation of image"
      // 1b0: invokestatic android/util/Log.w (Ljava/lang/String;Ljava/lang/String;)I
      // 1b3: pop
      // 1b4: iload 5
      // 1b6: istore 3
      // 1b7: iload 3
      // 1b8: ireturn
   }

   private Point getMaxBitmapDimensions(Canvas var1) {
      return new Point(Math.min(var1.getMaximumBitmapWidth(), this.maxTileWidth), Math.min(var1.getMaximumBitmapHeight(), this.maxTileHeight));
   }

   public static Config getPreferredBitmapConfig() {
      return preferredBitmapConfig;
   }

   private int getRequiredRotation() {
      int var2 = this.orientation;
      int var1 = var2;
      if (var2 == -1) {
         var1 = this.sOrientation;
      }

      return var1;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void initialiseBaseLayer(Point var1) {
      synchronized (this){} // $VF: monitorenter 

      label285: {
         Throwable var10000;
         label289: {
            int var2;
            try {
               this.debug("initialiseBaseLayer maxTileDimensions=%dx%d", var1.x, var1.y);
               PointF var3 = new PointF(0.0F, 0.0F);
               SubsamplingScaleImageView.ScaleAndTranslate var4 = new SubsamplingScaleImageView.ScaleAndTranslate(0.0F, var3);
               this.satTemp = var4;
               this.fitToBounds(true, var4);
               var2 = this.calculateInSampleSize(this.satTemp.scale);
               this.fullImageSampleSize = var2;
            } catch (Throwable var46) {
               var10000 = var46;
               boolean var10001 = false;
               break label289;
            }

            if (var2 > 1) {
               try {
                  this.fullImageSampleSize = var2 / 2;
               } catch (Throwable var45) {
                  var10000 = var45;
                  boolean var52 = false;
                  break label289;
               }
            }

            try {
               if (this.fullImageSampleSize == 1 && this.sRegion == null && this.sWidth() < var1.x && this.sHeight() < var1.y) {
                  this.decoder.recycle();
                  this.decoder = null;
                  SubsamplingScaleImageView.BitmapLoadTask var49 = new SubsamplingScaleImageView.BitmapLoadTask(
                     this, this.getContext(), this.bitmapDecoderFactory, this.uri, false
                  );
                  this.execute(var49);
                  break label285;
               }
            } catch (Throwable var44) {
               var10000 = var44;
               boolean var53 = false;
               break label289;
            }

            Iterator var50;
            try {
               this.initialiseTileMap(var1);
               var50 = this.tileMap.get(this.fullImageSampleSize).iterator();
            } catch (Throwable var42) {
               var10000 = var42;
               boolean var54 = false;
               break label289;
            }

            while (true) {
               try {
                  if (!var50.hasNext()) {
                     break;
                  }

                  SubsamplingScaleImageView.Tile var47 = (SubsamplingScaleImageView.Tile)var50.next();
                  SubsamplingScaleImageView.TileLoadTask var51 = new SubsamplingScaleImageView.TileLoadTask(this, this.decoder, var47);
                  this.execute(var51);
               } catch (Throwable var43) {
                  var10000 = var43;
                  boolean var55 = false;
                  break label289;
               }
            }

            label264:
            try {
               this.refreshRequiredTiles(true);
               break label285;
            } catch (Throwable var41) {
               var10000 = var41;
               boolean var56 = false;
               break label264;
            }
         }

         Throwable var48 = var10000;
         // $VF: monitorexit
         throw var48;
      }

      // $VF: monitorexit
   }

   private void initialiseTileMap(Point var1) {
      this.debug("initialiseTileMap maxTileDimensions=%dx%d", var1.x, var1.y);
      this.tileMap = new LinkedHashMap<>();
      int var2 = this.fullImageSampleSize;
      int var3 = 1;
      int var7 = 1;

      while (true) {
         int var4 = this.sWidth() / var3;
         int var10 = this.sHeight() / var7;
         int var8 = var4 / var2;
         int var11 = var10 / var2;

         int var5;
         int var6;
         int var9;
         while (true) {
            if (var8 + var3 + 1 <= var1.x) {
               var5 = var7;
               var6 = var10;
               var9 = var11;
               if (!((double)var8 > (double)this.getWidth() * 1.25)) {
                  break;
               }

               var5 = var7;
               var6 = var10;
               var9 = var11;
               if (var2 >= this.fullImageSampleSize) {
                  break;
               }
            }

            var3++;
            var4 = this.sWidth() / var3;
            var8 = var4 / var2;
         }

         while (var9 + var5 + 1 > var1.y || (double)var9 > (double)this.getHeight() * 1.25 && var2 < this.fullImageSampleSize) {
            var5++;
            var6 = this.sHeight() / var5;
            var9 = var6 / var2;
         }

         ArrayList var14 = new ArrayList(var3 * var5);

         for (int var15 = 0; var15 < var3; var15++) {
            for (int var16 = 0; var16 < var5; var16++) {
               SubsamplingScaleImageView.Tile var13 = new SubsamplingScaleImageView.Tile();
               var13.sampleSize = var2;
               boolean var12;
               if (var2 == this.fullImageSampleSize) {
                  var12 = true;
               } else {
                  var12 = false;
               }

               var13.visible = var12;
               if (var15 == var3 - 1) {
                  var9 = this.sWidth();
               } else {
                  var9 = (var15 + 1) * var4;
               }

               if (var16 == var5 - 1) {
                  var10 = this.sHeight();
               } else {
                  var10 = (var16 + 1) * var6;
               }

               var13.sRect = new Rect(var15 * var4, var16 * var6, var9, var10);
               var13.vRect = new Rect(0, 0, 0, 0);
               var13.fileSRect = new Rect(var13.sRect);
               var14.add(var13);
            }
         }

         this.tileMap.put(var2, var14);
         if (var2 == 1) {
            return;
         }

         var2 /= 2;
         var7 = var5;
      }
   }

   private boolean isBaseLayerReady() {
      Bitmap var3 = this.bitmap;
      boolean var2 = true;
      if (var3 != null && !this.bitmapIsPreview) {
         return true;
      } else {
         Map var6 = this.tileMap;
         if (var6 == null) {
            return false;
         } else {
            for (Entry var4 : var6.entrySet()) {
               if ((Integer)var4.getKey() == this.fullImageSampleSize) {
                  Iterator var8 = ((List)var4.getValue()).iterator();
                  boolean var1 = var2;

                  while (true) {
                     var2 = var1;
                     if (!var8.hasNext()) {
                        break;
                     }

                     SubsamplingScaleImageView.Tile var5 = (SubsamplingScaleImageView.Tile)var8.next();
                     if (var5.loading || var5.bitmap == null) {
                        var1 = false;
                     }
                  }
               }
            }

            return var2;
         }
      }
   }

   private PointF limitedSCenter(float var1, float var2, float var3, PointF var4) {
      PointF var9 = this.vTranslateForSCenter(var1, var2, var3);
      int var8 = this.getPaddingLeft();
      int var6 = (this.getWidth() - this.getPaddingRight() - this.getPaddingLeft()) / 2;
      int var7 = this.getPaddingTop();
      int var5 = (this.getHeight() - this.getPaddingBottom() - this.getPaddingTop()) / 2;
      var4.set(((float)(var8 + var6) - var9.x) / var3, ((float)(var7 + var5) - var9.y) / var3);
      return var4;
   }

   private float limitedScale(float var1) {
      var1 = Math.max(this.minScale(), var1);
      return Math.min(this.maxScale, var1);
   }

   private float minScale() {
      int var2 = this.getPaddingBottom() + this.getPaddingTop();
      int var3 = this.getPaddingLeft() + this.getPaddingRight();
      int var4 = this.minimumScaleType;
      if (var4 != 2 && var4 != 4) {
         if (var4 == 3) {
            float var1 = this.minScale;
            if (var1 > 0.0F) {
               return var1;
            }
         }

         return Math.min((float)(this.getWidth() - var3) / (float)this.sWidth(), (float)(this.getHeight() - var2) / (float)this.sHeight());
      } else {
         return Math.max((float)(this.getWidth() - var3) / (float)this.sWidth(), (float)(this.getHeight() - var2) / (float)this.sHeight());
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void onImageLoaded(Bitmap var1, int var2, boolean var3) {
      synchronized (this){} // $VF: monitorenter 

      label595: {
         Throwable var10000;
         label602: {
            int var4;
            try {
               this.debug("onImageLoaded");
               var4 = this.sWidth;
            } catch (Throwable var96) {
               var10000 = var96;
               boolean var10001 = false;
               break label602;
            }

            label590:
            if (var4 > 0) {
               try {
                  if (this.sHeight <= 0 || var4 == var1.getWidth() && this.sHeight == var1.getHeight()) {
                     break label590;
                  }
               } catch (Throwable var95) {
                  var10000 = var95;
                  boolean var100 = false;
                  break label602;
               }

               try {
                  this.reset(false);
               } catch (Throwable var94) {
                  var10000 = var94;
                  boolean var101 = false;
                  break label602;
               }
            }

            Bitmap var6;
            try {
               var6 = this.bitmap;
            } catch (Throwable var93) {
               var10000 = var93;
               boolean var102 = false;
               break label602;
            }

            if (var6 != null) {
               try {
                  if (!this.bitmapIsCached) {
                     var6.recycle();
                  }
               } catch (Throwable var92) {
                  var10000 = var92;
                  boolean var103 = false;
                  break label602;
               }
            }

            label570: {
               try {
                  if (this.bitmap == null || !this.bitmapIsCached) {
                     break label570;
                  }

                  var99 = this.onImageEventListener;
               } catch (Throwable var91) {
                  var10000 = var91;
                  boolean var104 = false;
                  break label602;
               }

               if (var99 != null) {
                  try {
                     var99.onPreviewReleased();
                  } catch (Throwable var90) {
                     var10000 = var90;
                     boolean var105 = false;
                     break label602;
                  }
               }
            }

            boolean var5;
            try {
               this.bitmapIsPreview = false;
               this.bitmapIsCached = var3;
               this.bitmap = var1;
               this.sWidth = var1.getWidth();
               this.sHeight = var1.getHeight();
               this.sOrientation = var2;
               var5 = this.checkReady();
               var3 = this.checkImageLoaded();
            } catch (Throwable var89) {
               var10000 = var89;
               boolean var106 = false;
               break label602;
            }

            if (!var5 && !var3) {
               break label595;
            }

            label556:
            try {
               this.invalidate();
               this.requestLayout();
               break label595;
            } catch (Throwable var88) {
               var10000 = var88;
               boolean var107 = false;
               break label556;
            }
         }

         Throwable var97 = var10000;
         // $VF: monitorexit
         throw var97;
      }

      // $VF: monitorexit
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void onPreviewLoaded(Bitmap var1) {
      synchronized (this){} // $VF: monitorenter 

      Throwable var10000;
      label286: {
         label288: {
            try {
               this.debug("onPreviewLoaded");
               if (this.bitmap == null && !this.imageLoadedSent) {
                  break label288;
               }
            } catch (Throwable var44) {
               var10000 = var44;
               boolean var10001 = false;
               break label286;
            }

            try {
               var1.recycle();
            } catch (Throwable var43) {
               var10000 = var43;
               boolean var46 = false;
               break label286;
            }

            // $VF: monitorexit
            return;
         }

         Rect var2;
         try {
            var2 = this.pRegion;
         } catch (Throwable var42) {
            var10000 = var42;
            boolean var47 = false;
            break label286;
         }

         if (var2 != null) {
            try {
               this.bitmap = Bitmap.createBitmap(var1, var2.left, this.pRegion.top, this.pRegion.width(), this.pRegion.height());
            } catch (Throwable var41) {
               var10000 = var41;
               boolean var48 = false;
               break label286;
            }
         } else {
            try {
               this.bitmap = var1;
            } catch (Throwable var40) {
               var10000 = var40;
               boolean var49 = false;
               break label286;
            }
         }

         try {
            this.bitmapIsPreview = true;
            if (this.checkReady()) {
               this.invalidate();
               this.requestLayout();
            }
         } catch (Throwable var39) {
            var10000 = var39;
            boolean var50 = false;
            break label286;
         }

         // $VF: monitorexit
         return;
      }

      Throwable var45 = var10000;
      // $VF: monitorexit
      throw var45;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void onTileLoaded() {
      synchronized (this){} // $VF: monitorenter 

      label254: {
         Throwable var10000;
         label253: {
            label258: {
               Bitmap var1;
               try {
                  this.debug("onTileLoaded");
                  this.checkReady();
                  this.checkImageLoaded();
                  if (!this.isBaseLayerReady()) {
                     break label258;
                  }

                  var1 = this.bitmap;
               } catch (Throwable var42) {
                  var10000 = var42;
                  boolean var10001 = false;
                  break label253;
               }

               if (var1 != null) {
                  try {
                     if (!this.bitmapIsCached) {
                        var1.recycle();
                     }
                  } catch (Throwable var43) {
                     var10000 = var43;
                     boolean var46 = false;
                     break label253;
                  }

                  try {
                     this.bitmap = null;
                     var44 = this.onImageEventListener;
                  } catch (Throwable var41) {
                     var10000 = var41;
                     boolean var47 = false;
                     break label253;
                  }

                  if (var44 != null) {
                     try {
                        if (this.bitmapIsCached) {
                           var44.onPreviewReleased();
                        }
                     } catch (Throwable var40) {
                        var10000 = var40;
                        boolean var48 = false;
                        break label253;
                     }
                  }

                  try {
                     this.bitmapIsPreview = false;
                     this.bitmapIsCached = false;
                  } catch (Throwable var39) {
                     var10000 = var39;
                     boolean var49 = false;
                     break label253;
                  }
               }
            }

            label232:
            try {
               this.invalidate();
               break label254;
            } catch (Throwable var38) {
               var10000 = var38;
               boolean var50 = false;
               break label232;
            }
         }

         Throwable var45 = var10000;
         // $VF: monitorexit
         throw var45;
      }

      // $VF: monitorexit
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void onTilesInited(ImageRegionDecoder var1, int var2, int var3, int var4) {
      synchronized (this){} // $VF: monitorenter 

      label730: {
         Throwable var10000;
         label734: {
            int var5;
            try {
               this.debug("onTilesInited sWidth=%d, sHeight=%d, sOrientation=%d", var2, var3, this.orientation);
               var5 = this.sWidth;
            } catch (Throwable var139) {
               var10000 = var139;
               boolean var10001 = false;
               break label734;
            }

            if (var5 > 0) {
               int var6;
               try {
                  var6 = this.sHeight;
               } catch (Throwable var137) {
                  var10000 = var137;
                  boolean var145 = false;
                  break label734;
               }

               if (var6 > 0 && (var5 != var2 || var6 != var3)) {
                  Bitmap var7;
                  try {
                     this.reset(false);
                     var7 = this.bitmap;
                  } catch (Throwable var136) {
                     var10000 = var136;
                     boolean var146 = false;
                     break label734;
                  }

                  if (var7 != null) {
                     try {
                        if (!this.bitmapIsCached) {
                           var7.recycle();
                        }
                     } catch (Throwable var138) {
                        var10000 = var138;
                        boolean var147 = false;
                        break label734;
                     }

                     try {
                        this.bitmap = null;
                        var144 = this.onImageEventListener;
                     } catch (Throwable var135) {
                        var10000 = var135;
                        boolean var148 = false;
                        break label734;
                     }

                     if (var144 != null) {
                        try {
                           if (this.bitmapIsCached) {
                              var144.onPreviewReleased();
                           }
                        } catch (Throwable var134) {
                           var10000 = var134;
                           boolean var149 = false;
                           break label734;
                        }
                     }

                     try {
                        this.bitmapIsPreview = false;
                        this.bitmapIsCached = false;
                     } catch (Throwable var133) {
                        var10000 = var133;
                        boolean var150 = false;
                        break label734;
                     }
                  }
               }
            }

            label701: {
               try {
                  this.decoder = var1;
                  this.sWidth = var2;
                  this.sHeight = var3;
                  this.sOrientation = var4;
                  this.checkReady();
                  if (this.checkImageLoaded()) {
                     break label701;
                  }

                  var2 = this.maxTileWidth;
               } catch (Throwable var132) {
                  var10000 = var132;
                  boolean var151 = false;
                  break label734;
               }

               if (var2 > 0 && var2 != Integer.MAX_VALUE) {
                  try {
                     var2 = this.maxTileHeight;
                  } catch (Throwable var131) {
                     var10000 = var131;
                     boolean var152 = false;
                     break label734;
                  }

                  if (var2 > 0 && var2 != Integer.MAX_VALUE) {
                     try {
                        if (this.getWidth() > 0 && this.getHeight() > 0) {
                           Point var140 = new Point(this.maxTileWidth, this.maxTileHeight);
                           this.initialiseBaseLayer(var140);
                        }
                     } catch (Throwable var130) {
                        var10000 = var130;
                        boolean var153 = false;
                        break label734;
                     }
                  }
               }
            }

            label688:
            try {
               this.invalidate();
               this.requestLayout();
               break label730;
            } catch (Throwable var129) {
               var10000 = var129;
               boolean var154 = false;
               break label688;
            }
         }

         Throwable var141 = var10000;
         // $VF: monitorexit
         throw var141;
      }

      // $VF: monitorexit
   }

   private boolean onTouchEventInternal(MotionEvent var1) {
      int var15;
      var15 = var1.getPointerCount();
      int var14 = var1.getAction();
      label262:
      if (var14 != 0) {
         if (var14 != 1) {
            if (var14 == 2) {
               label239: {
                  label288: {
                     if (this.maxTouchCount > 0) {
                        if (var15 >= 2) {
                           float var27 = this.distance(var1.getX(0), var1.getX(1), var1.getY(0), var1.getY(1));
                           float var32 = (var1.getX(0) + var1.getX(1)) / 2.0F;
                           float var29 = (var1.getY(0) + var1.getY(1)) / 2.0F;
                           if (this.zoomEnabled
                              && (
                                 this.distance(this.vCenterStart.x, var32, this.vCenterStart.y, var29) > 5.0F
                                    || Math.abs(var27 - this.vDistStart) > 5.0F
                                    || this.isPanning
                              )) {
                              this.isZooming = true;
                              this.isPanning = true;
                              double var21 = (double)this.scale;
                              float var35 = Math.min(this.maxScale, var27 / this.vDistStart * this.scaleStart);
                              this.scale = var35;
                              if (var35 <= this.minScale()) {
                                 this.vDistStart = var27;
                                 this.scaleStart = this.minScale();
                                 this.vCenterStart.set(var32, var29);
                                 this.vTranslateStart.set(this.vTranslate);
                              } else if (!this.panEnabled) {
                                 if (this.sRequestedCenter != null) {
                                    this.vTranslate.x = (float)(this.getWidth() / 2) - this.scale * this.sRequestedCenter.x;
                                    this.vTranslate.y = (float)(this.getHeight() / 2) - this.scale * this.sRequestedCenter.y;
                                 } else {
                                    this.vTranslate.x = (float)(this.getWidth() / 2) - this.scale * (float)(this.sWidth() / 2);
                                    this.vTranslate.y = (float)(this.getHeight() / 2) - this.scale * (float)(this.sHeight() / 2);
                                 }
                              } else {
                                 float var39 = this.vCenterStart.x;
                                 float var41 = this.vTranslateStart.x;
                                 var35 = this.vCenterStart.y;
                                 float var38 = this.vTranslateStart.y;
                                 float var13 = this.scale;
                                 float var12 = this.scaleStart;
                                 float var42 = var13 / var12;
                                 var12 = var13 / var12;
                                 this.vTranslate.x = var32 - (var39 - var41) * var42;
                                 this.vTranslate.y = var29 - (var35 - var38) * var12;
                                 if ((double)this.sHeight() * var21 < (double)this.getHeight() && this.scale * (float)this.sHeight() >= (float)this.getHeight()
                                    || var21 * (double)this.sWidth() < (double)this.getWidth() && this.scale * (float)this.sWidth() >= (float)this.getWidth()) {
                                    this.fitToBounds(true);
                                    this.vCenterStart.set(var32, var29);
                                    this.vTranslateStart.set(this.vTranslate);
                                    this.scaleStart = this.scale;
                                    this.vDistStart = var27;
                                 }
                              }

                              this.fitToBounds(true);
                              this.refreshRequiredTiles(this.eagerLoadingEnabled);
                              break label288;
                           }
                        } else {
                           if (this.isQuickScaling) {
                              float var28 = Math.abs(this.quickScaleVStart.y - var1.getY()) * 2.0F + this.quickScaleThreshold;
                              if (this.quickScaleLastDistance == -1.0F) {
                                 this.quickScaleLastDistance = var28;
                              }

                              boolean var45;
                              if (var1.getY() > this.quickScaleVLastPoint.y) {
                                 var45 = true;
                              } else {
                                 var45 = false;
                              }

                              float var24;
                              label274: {
                                 this.quickScaleVLastPoint.set(0.0F, var1.getY());
                                 var24 = var28 / this.quickScaleLastDistance;
                                 float var30 = 1.0F;
                                 float var33 = Math.abs(1.0F - var24) * 0.5F;
                                 if (!(var33 > 0.03F)) {
                                    var24 = var28;
                                    if (!this.quickScaleMoved) {
                                       break label274;
                                    }
                                 }

                                 this.quickScaleMoved = true;
                                 var24 = var30;
                                 if (this.quickScaleLastDistance > 0.0F) {
                                    if (var45) {
                                       var24 = var33 + 1.0F;
                                    } else {
                                       var24 = 1.0F - var33;
                                    }
                                 }

                                 double var2 = (double)this.scale;
                                 this.scale = Math.max(this.minScale(), Math.min(this.maxScale, this.scale * var24));
                                 if (!this.panEnabled) {
                                    if (this.sRequestedCenter != null) {
                                       this.vTranslate.x = (float)(this.getWidth() / 2) - this.scale * this.sRequestedCenter.x;
                                       this.vTranslate.y = (float)(this.getHeight() / 2) - this.scale * this.sRequestedCenter.y;
                                       var24 = var28;
                                    } else {
                                       this.vTranslate.x = (float)(this.getWidth() / 2) - this.scale * (float)(this.sWidth() / 2);
                                       this.vTranslate.y = (float)(this.getHeight() / 2) - this.scale * (float)(this.sHeight() / 2);
                                       var24 = var28;
                                    }
                                 } else {
                                    label296: {
                                       var24 = this.vCenterStart.x;
                                       var33 = this.vTranslateStart.x;
                                       var30 = this.vCenterStart.y;
                                       float var37 = this.vTranslateStart.y;
                                       float var10 = this.scale;
                                       float var11 = this.scaleStart;
                                       float var9 = var10 / var11;
                                       var10 /= var11;
                                       this.vTranslate.x = this.vCenterStart.x - (var24 - var33) * var9;
                                       this.vTranslate.y = this.vCenterStart.y - (var30 - var37) * var10;
                                       if (!((double)this.sHeight() * var2 < (double)this.getHeight())
                                          || !(this.scale * (float)this.sHeight() >= (float)this.getHeight())) {
                                          var24 = var28;
                                          if (!(var2 * (double)this.sWidth() < (double)this.getWidth())) {
                                             break label296;
                                          }

                                          var24 = var28;
                                          if (!(this.scale * (float)this.sWidth() >= (float)this.getWidth())) {
                                             break label296;
                                          }
                                       }

                                       this.fitToBounds(true);
                                       this.vCenterStart.set(this.sourceToViewCoord(this.quickScaleSCenter));
                                       this.vTranslateStart.set(this.vTranslate);
                                       this.scaleStart = this.scale;
                                       var24 = 0.0F;
                                    }
                                 }
                              }

                              this.quickScaleLastDistance = var24;
                              this.fitToBounds(true);
                              this.refreshRequiredTiles(this.eagerLoadingEnabled);
                              break label288;
                           }

                           if (!this.isZooming) {
                              float var22 = Math.abs(var1.getX() - this.vCenterStart.x);
                              float var8 = Math.abs(var1.getY() - this.vCenterStart.y);
                              float var7 = this.density * 5.0F;
                              float var48;
                              int var19 = (var48 = var22 - var7) == 0.0F ? 0 : (var48 < 0.0F ? -1 : 1);
                              if (var19 > 0 || var8 > var7 || this.isPanning) {
                                 this.vTranslate.x = this.vTranslateStart.x + (var1.getX() - this.vCenterStart.x);
                                 this.vTranslate.y = this.vTranslateStart.y + (var1.getY() - this.vCenterStart.y);
                                 float var5 = this.vTranslate.x;
                                 float var6 = this.vTranslate.y;
                                 this.fitToBounds(true);
                                 boolean var44;
                                 if (var5 != this.vTranslate.x) {
                                    var44 = true;
                                 } else {
                                    var44 = false;
                                 }

                                 boolean var47;
                                 if (var6 != this.vTranslate.y) {
                                    var47 = true;
                                 } else {
                                    var47 = false;
                                 }

                                 boolean var16;
                                 if (var44 && var22 > var8 && !this.isPanning) {
                                    var16 = true;
                                 } else {
                                    var16 = false;
                                 }

                                 boolean var17;
                                 if (var47 && var8 > var22 && !this.isPanning) {
                                    var17 = true;
                                 } else {
                                    var17 = false;
                                 }

                                 boolean var18;
                                 if (var6 == this.vTranslate.y && var8 > 3.0F * var7) {
                                    var18 = true;
                                 } else {
                                    var18 = false;
                                 }

                                 if (var16 || var17 || var44 && var47 && !var18 && !this.isPanning) {
                                    if (var19 > 0 || var8 > var7) {
                                       this.maxTouchCount = 0;
                                       this.handler.removeMessages(1);
                                       this.requestDisallowInterceptTouchEvent(false);
                                    }
                                 } else {
                                    this.isPanning = true;
                                 }

                                 if (!this.panEnabled) {
                                    this.vTranslate.x = this.vTranslateStart.x;
                                    this.vTranslate.y = this.vTranslateStart.y;
                                    this.requestDisallowInterceptTouchEvent(false);
                                 }

                                 this.refreshRequiredTiles(this.eagerLoadingEnabled);
                                 break label288;
                              }
                           }
                        }
                     }

                     var46 = false;
                     break label239;
                  }

                  var46 = true;
               }

               if (var46) {
                  this.handler.removeMessages(1);
                  this.invalidate();
                  return true;
               }

               return false;
            }

            if (var14 == 5) {
               break label262;
            }

            if (var14 != 6) {
               if (var14 == 261) {
                  break label262;
               }

               if (var14 != 262) {
                  return false;
               }
            }
         }

         this.handler.removeMessages(1);
         if (this.isQuickScaling) {
            this.isQuickScaling = false;
            if (!this.quickScaleMoved) {
               this.doubleTapZoom(this.quickScaleSCenter, this.vCenterStart);
            }
         }

         if (this.maxTouchCount > 0) {
            boolean var20 = this.isZooming;
            if (var20 || this.isPanning) {
               if (var20 && var15 == 2) {
                  this.isPanning = true;
                  this.vTranslateStart.set(this.vTranslate.x, this.vTranslate.y);
                  if (var1.getActionIndex() == 1) {
                     this.vCenterStart.set(var1.getX(0), var1.getY(0));
                  } else {
                     this.vCenterStart.set(var1.getX(1), var1.getY(1));
                  }
               }

               if (var15 < 3) {
                  this.isZooming = false;
               }

               if (var15 < 2) {
                  this.isPanning = false;
                  this.maxTouchCount = 0;
               }

               this.refreshRequiredTiles(true);
               return true;
            }
         }

         if (var15 == 1) {
            this.isZooming = false;
            this.isPanning = false;
            this.maxTouchCount = 0;
         }

         return true;
      }

      this.anim = null;
      this.requestDisallowInterceptTouchEvent(true);
      this.maxTouchCount = Math.max(this.maxTouchCount, var15);
      if (var15 >= 2) {
         if (this.zoomEnabled) {
            float var4 = this.distance(var1.getX(0), var1.getX(1), var1.getY(0), var1.getY(1));
            this.scaleStart = this.scale;
            this.vDistStart = var4;
            this.vTranslateStart.set(this.vTranslate.x, this.vTranslate.y);
            this.vCenterStart.set((var1.getX(0) + var1.getX(1)) / 2.0F, (var1.getY(0) + var1.getY(1)) / 2.0F);
         } else {
            this.maxTouchCount = 0;
         }

         this.handler.removeMessages(1);
      } else if (!this.isQuickScaling) {
         this.vTranslateStart.set(this.vTranslate.x, this.vTranslate.y);
         this.vCenterStart.set(var1.getX(), var1.getY());
         this.handler.sendEmptyMessageDelayed(1, 600L);
      }

      return true;
   }

   private void preDraw() {
      if (this.getWidth() != 0 && this.getHeight() != 0 && this.sWidth > 0 && this.sHeight > 0) {
         if (this.sPendingCenter != null) {
            Float var1 = this.pendingScale;
            if (var1 != null) {
               this.scale = var1;
               if (this.vTranslate == null) {
                  this.vTranslate = new PointF();
               }

               this.vTranslate.x = (float)(this.getWidth() / 2) - this.scale * this.sPendingCenter.x;
               this.vTranslate.y = (float)(this.getHeight() / 2) - this.scale * this.sPendingCenter.y;
               this.sPendingCenter = null;
               this.pendingScale = null;
               this.fitToBounds(true);
               this.refreshRequiredTiles(true);
            }
         }

         this.fitToBounds(false);
      }
   }

   private int px(int var1) {
      return (int)(this.density * (float)var1);
   }

   private void refreshRequiredTiles(boolean var1) {
      if (this.decoder != null && this.tileMap != null) {
         int var2 = Math.min(this.fullImageSampleSize, this.calculateInSampleSize(this.scale));
         Iterator var4 = this.tileMap.entrySet().iterator();

         while (var4.hasNext()) {
            for (SubsamplingScaleImageView.Tile var5 : (List)((Entry)var4.next()).getValue()) {
               if (var5.sampleSize < var2 || var5.sampleSize > var2 && var5.sampleSize != this.fullImageSampleSize) {
                  var5.visible = false;
                  if (var5.bitmap != null) {
                     var5.bitmap.recycle();
                     var5.bitmap = null;
                  }
               }

               if (var5.sampleSize == var2) {
                  if (this.tileVisible(var5)) {
                     var5.visible = true;
                     if (!var5.loading && var5.bitmap == null && var1) {
                        this.execute(new SubsamplingScaleImageView.TileLoadTask(this, this.decoder, var5));
                     }
                  } else if (var5.sampleSize != this.fullImageSampleSize) {
                     var5.visible = false;
                     if (var5.bitmap != null) {
                        var5.bitmap.recycle();
                        var5.bitmap = null;
                     }
                  }
               } else if (var5.sampleSize == this.fullImageSampleSize) {
                  var5.visible = true;
               }
            }
         }
      }
   }

   private void requestDisallowInterceptTouchEvent(boolean var1) {
      ViewParent var2 = this.getParent();
      if (var2 != null) {
         var2.requestDisallowInterceptTouchEvent(var1);
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void reset(boolean var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append("reset newImage=");
      var2.append(var1);
      this.debug(var2.toString());
      this.scale = 0.0F;
      this.scaleStart = 0.0F;
      this.vTranslate = null;
      this.vTranslateStart = null;
      this.vTranslateBefore = null;
      this.pendingScale = 0.0F;
      this.sPendingCenter = null;
      this.sRequestedCenter = null;
      this.isZooming = false;
      this.isPanning = false;
      this.isQuickScaling = false;
      this.maxTouchCount = 0;
      this.fullImageSampleSize = 0;
      this.vCenterStart = null;
      this.vDistStart = 0.0F;
      this.quickScaleLastDistance = 0.0F;
      this.quickScaleMoved = false;
      this.quickScaleSCenter = null;
      this.quickScaleVLastPoint = null;
      this.quickScaleVStart = null;
      this.anim = null;
      this.satTemp = null;
      this.matrix = null;
      this.sRect = null;
      if (var1) {
         this.uri = null;
         this.decoderLock.writeLock().lock();

         label155: {
            Throwable var10000;
            label161: {
               try {
                  var11 = this.decoder;
               } catch (Throwable var10) {
                  var10000 = var10;
                  boolean var10001 = false;
                  break label161;
               }

               if (var11 == null) {
                  break label155;
               }

               label150:
               try {
                  var11.recycle();
                  this.decoder = null;
                  break label155;
               } catch (Throwable var9) {
                  var10000 = var9;
                  boolean var17 = false;
                  break label150;
               }
            }

            Throwable var12 = var10000;
            this.decoderLock.writeLock().unlock();
            throw var12;
         }

         this.decoderLock.writeLock().unlock();
         Bitmap var13 = this.bitmap;
         if (var13 != null && !this.bitmapIsCached) {
            var13.recycle();
         }

         if (this.bitmap != null && this.bitmapIsCached) {
            SubsamplingScaleImageView.OnImageEventListener var14 = this.onImageEventListener;
            if (var14 != null) {
               var14.onPreviewReleased();
            }
         }

         this.sWidth = 0;
         this.sHeight = 0;
         this.sOrientation = 0;
         this.sRegion = null;
         this.pRegion = null;
         this.readySent = false;
         this.imageLoadedSent = false;
         this.bitmap = null;
         this.bitmapIsPreview = false;
         this.bitmapIsCached = false;
      }

      Map var15 = this.tileMap;
      if (var15 != null) {
         Iterator var3 = var15.entrySet().iterator();

         while (var3.hasNext()) {
            for (SubsamplingScaleImageView.Tile var4 : (List)((Entry)var3.next()).getValue()) {
               var4.visible = false;
               if (var4.bitmap != null) {
                  var4.bitmap.recycle();
                  var4.bitmap = null;
               }
            }
         }

         this.tileMap = null;
      }

      this.setGestureDetector(this.getContext());
   }

   private void restoreState(ImageViewState var1) {
      if (var1 != null && VALID_ORIENTATIONS.contains(var1.getOrientation())) {
         this.orientation = var1.getOrientation();
         this.pendingScale = var1.getScale();
         this.sPendingCenter = var1.getCenter();
         this.invalidate();
      }
   }

   private int sHeight() {
      int var1 = this.getRequiredRotation();
      return var1 != 90 && var1 != 270 ? this.sHeight : this.sWidth;
   }

   private int sWidth() {
      int var1 = this.getRequiredRotation();
      return var1 != 90 && var1 != 270 ? this.sWidth : this.sHeight;
   }

   private void sendStateChanged(float var1, PointF var2, int var3) {
      SubsamplingScaleImageView.OnStateChangedListener var5 = this.onStateChangedListener;
      if (var5 != null) {
         float var4 = this.scale;
         if (var4 != var1) {
            var5.onScaleChanged(var4, var3);
         }
      }

      if (this.onStateChangedListener != null && !this.vTranslate.equals(var2)) {
         this.onStateChangedListener.onCenterChanged(this.getCenter(), var3);
      }
   }

   private void setGestureDetector(Context var1) {
      this.detector = new GestureDetector(
         var1,
         new SimpleOnGestureListener(this, var1) {
            final SubsamplingScaleImageView this$0;
            final Context val$context;

            {
               this.this$0 = var1;
               this.val$context = var2;
            }

            public boolean onDoubleTap(MotionEvent var1) {
               if (this.this$0.zoomEnabled && this.this$0.readySent && this.this$0.vTranslate != null) {
                  this.this$0.setGestureDetector(this.val$context);
                  if (this.this$0.quickScaleEnabled) {
                     this.this$0.vCenterStart = new PointF(var1.getX(), var1.getY());
                     this.this$0.vTranslateStart = new PointF(this.this$0.vTranslate.x, this.this$0.vTranslate.y);
                     SubsamplingScaleImageView var3 = this.this$0;
                     var3.scaleStart = var3.scale;
                     this.this$0.isQuickScaling = true;
                     this.this$0.isZooming = true;
                     this.this$0.quickScaleLastDistance = -1.0F;
                     var3 = this.this$0;
                     var3.quickScaleSCenter = var3.viewToSourceCoord(var3.vCenterStart);
                     this.this$0.quickScaleVStart = new PointF(var1.getX(), var1.getY());
                     this.this$0.quickScaleVLastPoint = new PointF(this.this$0.quickScaleSCenter.x, this.this$0.quickScaleSCenter.y);
                     this.this$0.quickScaleMoved = false;
                     return false;
                  } else {
                     SubsamplingScaleImageView var2 = this.this$0;
                     var2.doubleTapZoom(var2.viewToSourceCoord(new PointF(var1.getX(), var1.getY())), new PointF(var1.getX(), var1.getY()));
                     return true;
                  }
               } else {
                  return super.onDoubleTapEvent(var1);
               }
            }

            public boolean onFling(MotionEvent var1, MotionEvent var2, float var3, float var4) {
               if (this.this$0.panEnabled
                  && this.this$0.readySent
                  && this.this$0.vTranslate != null
                  && var1 != null
                  && var2 != null
                  && (Math.abs(var1.getX() - var2.getX()) > 50.0F || Math.abs(var1.getY() - var2.getY()) > 50.0F)
                  && (Math.abs(var3) > 500.0F || Math.abs(var4) > 500.0F)
                  && !this.this$0.isZooming) {
                  PointF var5 = new PointF(this.this$0.vTranslate.x + var3 * 0.25F, this.this$0.vTranslate.y + var4 * 0.25F);
                  var4 = ((float)(this.this$0.getWidth() / 2) - var5.x) / this.this$0.scale;
                  var3 = ((float)(this.this$0.getHeight() / 2) - var5.y) / this.this$0.scale;
                  this.this$0.new AnimationBuilder(this.this$0, new PointF(var4, var3)).withEasing(1).withPanLimited(false).withOrigin(3).start();
                  return true;
               } else {
                  return super.onFling(var1, var2, var3, var4);
               }
            }

            public boolean onSingleTapConfirmed(MotionEvent var1) {
               this.this$0.performClick();
               return true;
            }
         }
      );
      this.singleDetector = new GestureDetector(var1, new SimpleOnGestureListener(this) {
         final SubsamplingScaleImageView this$0;

         {
            this.this$0 = var1;
         }

         public boolean onSingleTapConfirmed(MotionEvent var1) {
            this.this$0.performClick();
            return true;
         }
      });
   }

   private void setMatrixArray(float[] var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9) {
      var1[0] = var2;
      var1[1] = var3;
      var1[2] = var4;
      var1[3] = var5;
      var1[4] = var6;
      var1[5] = var7;
      var1[6] = var8;
      var1[7] = var9;
   }

   public static void setPreferredBitmapConfig(Config var0) {
      preferredBitmapConfig = var0;
   }

   private void sourceToViewRect(Rect var1, Rect var2) {
      var2.set(
         (int)this.sourceToViewX((float)var1.left),
         (int)this.sourceToViewY((float)var1.top),
         (int)this.sourceToViewX((float)var1.right),
         (int)this.sourceToViewY((float)var1.bottom)
      );
   }

   private float sourceToViewX(float var1) {
      PointF var2 = this.vTranslate;
      return var2 == null ? Float.NaN : var1 * this.scale + var2.x;
   }

   private float sourceToViewY(float var1) {
      PointF var2 = this.vTranslate;
      return var2 == null ? Float.NaN : var1 * this.scale + var2.y;
   }

   private boolean tileVisible(SubsamplingScaleImageView.Tile var1) {
      float var5 = this.viewToSourceX(0.0F);
      float var4 = this.viewToSourceX((float)this.getWidth());
      float var3 = this.viewToSourceY(0.0F);
      float var2 = this.viewToSourceY((float)this.getHeight());
      boolean var6;
      if (!(var5 > (float)var1.sRect.right) && !((float)var1.sRect.left > var4) && !(var3 > (float)var1.sRect.bottom) && !((float)var1.sRect.top > var2)) {
         var6 = true;
      } else {
         var6 = false;
      }

      return var6;
   }

   private PointF vTranslateForSCenter(float var1, float var2, float var3) {
      int var6 = this.getPaddingLeft();
      int var7 = (this.getWidth() - this.getPaddingRight() - this.getPaddingLeft()) / 2;
      int var5 = this.getPaddingTop();
      int var4 = (this.getHeight() - this.getPaddingBottom() - this.getPaddingTop()) / 2;
      if (this.satTemp == null) {
         this.satTemp = new SubsamplingScaleImageView.ScaleAndTranslate(0.0F, new PointF(0.0F, 0.0F));
      }

      this.satTemp.scale = var3;
      this.satTemp.vTranslate.set((float)(var6 + var7) - var1 * var3, (float)(var5 + var4) - var2 * var3);
      this.fitToBounds(true, this.satTemp);
      return this.satTemp.vTranslate;
   }

   private float viewToSourceX(float var1) {
      PointF var2 = this.vTranslate;
      return var2 == null ? Float.NaN : (var1 - var2.x) / this.scale;
   }

   private float viewToSourceY(float var1) {
      PointF var2 = this.vTranslate;
      return var2 == null ? Float.NaN : (var1 - var2.y) / this.scale;
   }

   public SubsamplingScaleImageView.AnimationBuilder animateCenter(PointF var1) {
      return !this.isReady() ? null : new SubsamplingScaleImageView.AnimationBuilder(this, var1);
   }

   public SubsamplingScaleImageView.AnimationBuilder animateScale(float var1) {
      return !this.isReady() ? null : new SubsamplingScaleImageView.AnimationBuilder(this, var1);
   }

   public SubsamplingScaleImageView.AnimationBuilder animateScaleAndCenter(float var1, PointF var2) {
      return !this.isReady() ? null : new SubsamplingScaleImageView.AnimationBuilder(this, var1, var2);
   }

   public final int getAppliedOrientation() {
      return this.getRequiredRotation();
   }

   public final PointF getCenter() {
      int var1 = this.getWidth() / 2;
      int var2 = this.getHeight() / 2;
      return this.viewToSourceCoord((float)var1, (float)var2);
   }

   public float getMaxScale() {
      return this.maxScale;
   }

   public final float getMinScale() {
      return this.minScale();
   }

   public final int getOrientation() {
      return this.orientation;
   }

   public final void getPanRemaining(RectF var1) {
      if (this.isReady()) {
         float var2 = this.scale * (float)this.sWidth();
         float var3 = this.scale * (float)this.sHeight();
         int var4 = this.panLimit;
         if (var4 == 3) {
            var1.top = Math.max(0.0F, -(this.vTranslate.y - (float)(this.getHeight() / 2)));
            var1.left = Math.max(0.0F, -(this.vTranslate.x - (float)(this.getWidth() / 2)));
            var1.bottom = Math.max(0.0F, this.vTranslate.y - ((float)(this.getHeight() / 2) - var3));
            var1.right = Math.max(0.0F, this.vTranslate.x - ((float)(this.getWidth() / 2) - var2));
         } else if (var4 == 2) {
            var1.top = Math.max(0.0F, -(this.vTranslate.y - (float)this.getHeight()));
            var1.left = Math.max(0.0F, -(this.vTranslate.x - (float)this.getWidth()));
            var1.bottom = Math.max(0.0F, this.vTranslate.y + var3);
            var1.right = Math.max(0.0F, this.vTranslate.x + var2);
         } else {
            var1.top = Math.max(0.0F, -this.vTranslate.y);
            var1.left = Math.max(0.0F, -this.vTranslate.x);
            var1.bottom = Math.max(0.0F, var3 + this.vTranslate.y - (float)this.getHeight());
            var1.right = Math.max(0.0F, var2 + this.vTranslate.x - (float)this.getWidth());
         }
      }
   }

   public final int getSHeight() {
      return this.sHeight;
   }

   public final int getSWidth() {
      return this.sWidth;
   }

   public final float getScale() {
      return this.scale;
   }

   public final ImageViewState getState() {
      return this.vTranslate != null && this.sWidth > 0 && this.sHeight > 0
         ? new ImageViewState(this.getScale(), this.getCenter(), this.getOrientation())
         : null;
   }

   public boolean hasImage() {
      boolean var1;
      if (this.uri == null && this.bitmap == null) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   public final boolean isImageLoaded() {
      return this.imageLoadedSent;
   }

   public final boolean isPanEnabled() {
      return this.panEnabled;
   }

   public final boolean isQuickScaleEnabled() {
      return this.quickScaleEnabled;
   }

   public final boolean isReady() {
      return this.readySent;
   }

   public final boolean isZoomEnabled() {
      return this.zoomEnabled;
   }

   protected void onDraw(Canvas var1) {
      super.onDraw(var1);
      this.createPaints();
      if (this.sWidth != 0 && this.sHeight != 0 && this.getWidth() != 0 && this.getHeight() != 0) {
         if (this.tileMap == null && this.decoder != null) {
            this.initialiseBaseLayer(this.getMaxBitmapDimensions(var1));
         }

         if (!this.checkReady()) {
            return;
         }

         this.preDraw();
         SubsamplingScaleImageView.Anim var12 = this.anim;
         if (var12 != null && var12.vFocusStart != null) {
            float var2 = this.scale;
            if (this.vTranslateBefore == null) {
               this.vTranslateBefore = new PointF(0.0F, 0.0F);
            }

            this.vTranslateBefore.set(this.vTranslate);
            long var10 = System.currentTimeMillis() - this.anim.time;
            boolean var8;
            if (var10 > this.anim.duration) {
               var8 = true;
            } else {
               var8 = false;
            }

            var10 = Math.min(var10, this.anim.duration);
            this.scale = this.ease(this.anim.easing, var10, this.anim.scaleStart, this.anim.scaleEnd - this.anim.scaleStart, this.anim.duration);
            float var4 = this.ease(this.anim.easing, var10, this.anim.vFocusStart.x, this.anim.vFocusEnd.x - this.anim.vFocusStart.x, this.anim.duration);
            float var3 = this.ease(this.anim.easing, var10, this.anim.vFocusStart.y, this.anim.vFocusEnd.y - this.anim.vFocusStart.y, this.anim.duration);
            PointF var24 = this.vTranslate;
            var24.x = var24.x - (this.sourceToViewX(this.anim.sCenterEnd.x) - var4);
            PointF var25 = this.vTranslate;
            var25.y = var25.y - (this.sourceToViewY(this.anim.sCenterEnd.y) - var3);
            boolean var9;
            if (!var8 && this.anim.scaleStart != this.anim.scaleEnd) {
               var9 = false;
            } else {
               var9 = true;
            }

            this.fitToBounds(var9);
            this.sendStateChanged(var2, this.vTranslateBefore, this.anim.origin);
            this.refreshRequiredTiles(var8);
            if (var8) {
               if (this.anim.listener != null) {
                  try {
                     this.anim.listener.onComplete();
                  } catch (Exception var16) {
                     Log.w(TAG, "Error thrown by animation listener", var16);
                  }
               }

               this.anim = null;
            }

            this.invalidate();
         }

         if (this.tileMap != null && this.isBaseLayerReady()) {
            int var7 = Math.min(this.fullImageSampleSize, this.calculateInSampleSize(this.scale));
            Iterator var29 = this.tileMap.entrySet().iterator();
            boolean var22 = false;

            while (var29.hasNext()) {
               Entry var13 = (Entry)var29.next();
               if ((Integer)var13.getKey() == var7) {
                  Iterator var14 = ((List)var13.getValue()).iterator();
                  boolean var6 = var22;

                  while (true) {
                     var22 = var6;
                     if (!var14.hasNext()) {
                        break;
                     }

                     SubsamplingScaleImageView.Tile var36 = (SubsamplingScaleImageView.Tile)var14.next();
                     if (var36.visible && (var36.loading || var36.bitmap == null)) {
                        var6 = true;
                     }
                  }
               }
            }

            for (Entry var37 : this.tileMap.entrySet()) {
               if ((Integer)var37.getKey() == var7 || var22) {
                  for (SubsamplingScaleImageView.Tile var15 : (List)var37.getValue()) {
                     this.sourceToViewRect(var15.sRect, var15.vRect);
                     if (!var15.loading && var15.bitmap != null) {
                        if (this.tileBgPaint != null) {
                           var1.drawRect(var15.vRect, this.tileBgPaint);
                        }

                        if (this.matrix == null) {
                           this.matrix = new Matrix();
                        }

                        this.matrix.reset();
                        this.setMatrixArray(
                           this.srcArray,
                           0.0F,
                           0.0F,
                           (float)var15.bitmap.getWidth(),
                           0.0F,
                           (float)var15.bitmap.getWidth(),
                           (float)var15.bitmap.getHeight(),
                           0.0F,
                           (float)var15.bitmap.getHeight()
                        );
                        if (this.getRequiredRotation() == 0) {
                           this.setMatrixArray(
                              this.dstArray,
                              (float)var15.vRect.left,
                              (float)var15.vRect.top,
                              (float)var15.vRect.right,
                              (float)var15.vRect.top,
                              (float)var15.vRect.right,
                              (float)var15.vRect.bottom,
                              (float)var15.vRect.left,
                              (float)var15.vRect.bottom
                           );
                        } else if (this.getRequiredRotation() == 90) {
                           this.setMatrixArray(
                              this.dstArray,
                              (float)var15.vRect.right,
                              (float)var15.vRect.top,
                              (float)var15.vRect.right,
                              (float)var15.vRect.bottom,
                              (float)var15.vRect.left,
                              (float)var15.vRect.bottom,
                              (float)var15.vRect.left,
                              (float)var15.vRect.top
                           );
                        } else if (this.getRequiredRotation() == 180) {
                           this.setMatrixArray(
                              this.dstArray,
                              (float)var15.vRect.right,
                              (float)var15.vRect.bottom,
                              (float)var15.vRect.left,
                              (float)var15.vRect.bottom,
                              (float)var15.vRect.left,
                              (float)var15.vRect.top,
                              (float)var15.vRect.right,
                              (float)var15.vRect.top
                           );
                        } else if (this.getRequiredRotation() == 270) {
                           this.setMatrixArray(
                              this.dstArray,
                              (float)var15.vRect.left,
                              (float)var15.vRect.bottom,
                              (float)var15.vRect.left,
                              (float)var15.vRect.top,
                              (float)var15.vRect.right,
                              (float)var15.vRect.top,
                              (float)var15.vRect.right,
                              (float)var15.vRect.bottom
                           );
                        }

                        this.matrix.setPolyToPoly(this.srcArray, 0, this.dstArray, 0, 4);
                        var1.drawBitmap(var15.bitmap, this.matrix, this.bitmapPaint);
                        if (this.debug) {
                           var1.drawRect(var15.vRect, this.debugLinePaint);
                        }
                     } else if (var15.loading && this.debug) {
                        var1.drawText("LOADING", (float)(var15.vRect.left + this.px(5)), (float)(var15.vRect.top + this.px(35)), this.debugTextPaint);
                     }

                     if (var15.visible && this.debug) {
                        StringBuilder var38 = new StringBuilder();
                        var38.append("ISS ");
                        var38.append(var15.sampleSize);
                        var38.append(" RECT ");
                        var38.append(var15.sRect.top);
                        var38.append(",");
                        var38.append(var15.sRect.left);
                        var38.append(",");
                        var38.append(var15.sRect.bottom);
                        var38.append(",");
                        var38.append(var15.sRect.right);
                        var1.drawText(var38.toString(), (float)(var15.vRect.left + this.px(5)), (float)(var15.vRect.top + this.px(15)), this.debugTextPaint);
                     }
                  }
               }
            }
         } else {
            Bitmap var26 = this.bitmap;
            if (var26 != null) {
               float var20 = this.scale;
               float var17;
               if (this.bitmapIsPreview) {
                  var20 *= (float)this.sWidth / (float)var26.getWidth();
                  var17 = this.scale * ((float)this.sHeight / (float)this.bitmap.getHeight());
               } else {
                  var17 = var20;
               }

               if (this.matrix == null) {
                  this.matrix = new Matrix();
               }

               this.matrix.reset();
               this.matrix.postScale(var20, var17);
               this.matrix.postRotate((float)this.getRequiredRotation());
               this.matrix.postTranslate(this.vTranslate.x, this.vTranslate.y);
               if (this.getRequiredRotation() == 180) {
                  Matrix var27 = this.matrix;
                  var17 = this.scale;
                  var27.postTranslate((float)this.sWidth * var17, var17 * (float)this.sHeight);
               } else if (this.getRequiredRotation() == 90) {
                  this.matrix.postTranslate(this.scale * (float)this.sHeight, 0.0F);
               } else if (this.getRequiredRotation() == 270) {
                  this.matrix.postTranslate(0.0F, this.scale * (float)this.sWidth);
               }

               if (this.tileBgPaint != null) {
                  if (this.sRect == null) {
                     this.sRect = new RectF();
                  }

                  RectF var28 = this.sRect;
                  int var5;
                  if (this.bitmapIsPreview) {
                     var5 = this.bitmap.getWidth();
                  } else {
                     var5 = this.sWidth;
                  }

                  var17 = (float)var5;
                  if (this.bitmapIsPreview) {
                     var5 = this.bitmap.getHeight();
                  } else {
                     var5 = this.sHeight;
                  }

                  var28.set(0.0F, 0.0F, var17, (float)var5);
                  this.matrix.mapRect(this.sRect);
                  var1.drawRect(this.sRect, this.tileBgPaint);
               }

               var1.drawBitmap(this.bitmap, this.matrix, this.bitmapPaint);
            }
         }

         if (this.debug) {
            StringBuilder var31 = new StringBuilder();
            var31.append("Scale: ");
            var31.append(String.format(Locale.ENGLISH, "%.2f", this.scale));
            var31.append(" (");
            var31.append(String.format(Locale.ENGLISH, "%.2f", this.minScale()));
            var31.append(" - ");
            var31.append(String.format(Locale.ENGLISH, "%.2f", this.maxScale));
            var31.append(")");
            var1.drawText(var31.toString(), (float)this.px(5), (float)this.px(15), this.debugTextPaint);
            StringBuilder var32 = new StringBuilder();
            var32.append("Translate: ");
            var32.append(String.format(Locale.ENGLISH, "%.2f", this.vTranslate.x));
            var32.append(":");
            var32.append(String.format(Locale.ENGLISH, "%.2f", this.vTranslate.y));
            var1.drawText(var32.toString(), (float)this.px(5), (float)this.px(30), this.debugTextPaint);
            PointF var33 = this.getCenter();
            StringBuilder var39 = new StringBuilder();
            var39.append("Source center: ");
            var39.append(String.format(Locale.ENGLISH, "%.2f", var33.x));
            var39.append(":");
            var39.append(String.format(Locale.ENGLISH, "%.2f", var33.y));
            var1.drawText(var39.toString(), (float)this.px(5), (float)this.px(45), this.debugTextPaint);
            var12 = this.anim;
            if (var12 != null) {
               PointF var42 = this.sourceToViewCoord(var12.sCenterStart);
               PointF var35 = this.sourceToViewCoord(this.anim.sCenterEndRequested);
               PointF var40 = this.sourceToViewCoord(this.anim.sCenterEnd);
               var1.drawCircle(var42.x, var42.y, (float)this.px(10), this.debugLinePaint);
               this.debugLinePaint.setColor(-65536);
               var1.drawCircle(var35.x, var35.y, (float)this.px(20), this.debugLinePaint);
               this.debugLinePaint.setColor(-16776961);
               var1.drawCircle(var40.x, var40.y, (float)this.px(25), this.debugLinePaint);
               this.debugLinePaint.setColor(-16711681);
               var1.drawCircle((float)(this.getWidth() / 2), (float)(this.getHeight() / 2), (float)this.px(30), this.debugLinePaint);
            }

            if (this.vCenterStart != null) {
               this.debugLinePaint.setColor(-65536);
               var1.drawCircle(this.vCenterStart.x, this.vCenterStart.y, (float)this.px(20), this.debugLinePaint);
            }

            if (this.quickScaleSCenter != null) {
               this.debugLinePaint.setColor(-16776961);
               var1.drawCircle(
                  this.sourceToViewX(this.quickScaleSCenter.x), this.sourceToViewY(this.quickScaleSCenter.y), (float)this.px(35), this.debugLinePaint
               );
            }

            if (this.quickScaleVStart != null && this.isQuickScaling) {
               this.debugLinePaint.setColor(-16711681);
               var1.drawCircle(this.quickScaleVStart.x, this.quickScaleVStart.y, (float)this.px(30), this.debugLinePaint);
            }

            this.debugLinePaint.setColor(-65281);
         }
      }
   }

   protected void onImageLoaded() {
   }

   protected void onMeasure(int var1, int var2) {
      int var3 = MeasureSpec.getMode(var1);
      int var7 = MeasureSpec.getMode(var2);
      int var5 = MeasureSpec.getSize(var1);
      int var6 = MeasureSpec.getSize(var2);
      boolean var4 = true;
      boolean var10;
      if (var3 != 1073741824) {
         var10 = true;
      } else {
         var10 = false;
      }

      if (var7 == 1073741824) {
         var4 = false;
      }

      var1 = var5;
      var2 = var6;
      if (this.sWidth > 0) {
         var1 = var5;
         var2 = var6;
         if (this.sHeight > 0) {
            if (var10 && var4) {
               var1 = this.sWidth();
               var2 = this.sHeight();
            } else if (var4) {
               var2 = (int)((double)this.sHeight() / (double)this.sWidth() * (double)var5);
               var1 = var5;
            } else {
               var1 = var5;
               var2 = var6;
               if (var10) {
                  var1 = (int)((double)this.sWidth() / (double)this.sHeight() * (double)var6);
                  var2 = var6;
               }
            }
         }
      }

      this.setMeasuredDimension(Math.max(var1, this.getSuggestedMinimumWidth()), Math.max(var2, this.getSuggestedMinimumHeight()));
   }

   protected void onReady() {
   }

   protected void onSizeChanged(int var1, int var2, int var3, int var4) {
      this.debug("onSizeChanged %dx%d -> %dx%d", var3, var4, var1, var2);
      PointF var5 = this.getCenter();
      if (this.readySent && var5 != null) {
         this.anim = null;
         this.pendingScale = this.scale;
         this.sPendingCenter = var5;
      }
   }

   public boolean onTouchEvent(MotionEvent var1) {
      SubsamplingScaleImageView.Anim var6 = this.anim;
      boolean var4 = true;
      if (var6 != null && !var6.interruptible) {
         this.requestDisallowInterceptTouchEvent(true);
         return true;
      } else {
         var6 = this.anim;
         if (var6 != null && var6.listener != null) {
            try {
               this.anim.listener.onInterruptedByUser();
            } catch (Exception var7) {
               Log.w(TAG, "Error thrown by animation listener", var7);
            }
         }

         this.anim = null;
         if (this.vTranslate == null) {
            GestureDetector var10 = this.singleDetector;
            if (var10 != null) {
               var10.onTouchEvent(var1);
            }

            return true;
         } else {
            if (!this.isQuickScaling) {
               GestureDetector var9 = this.detector;
               if (var9 == null || var9.onTouchEvent(var1)) {
                  this.isZooming = false;
                  this.isPanning = false;
                  this.maxTouchCount = 0;
                  return true;
               }
            }

            if (this.vTranslateStart == null) {
               this.vTranslateStart = new PointF(0.0F, 0.0F);
            }

            if (this.vTranslateBefore == null) {
               this.vTranslateBefore = new PointF(0.0F, 0.0F);
            }

            if (this.vCenterStart == null) {
               this.vCenterStart = new PointF(0.0F, 0.0F);
            }

            float var2 = this.scale;
            this.vTranslateBefore.set(this.vTranslate);
            boolean var5 = this.onTouchEventInternal(var1);
            this.sendStateChanged(var2, this.vTranslateBefore, 2);
            boolean var3 = var4;
            if (!var5) {
               if (super.onTouchEvent(var1)) {
                  var3 = var4;
               } else {
                  var3 = false;
               }
            }

            return var3;
         }
      }
   }

   public void recycle() {
      this.reset(true);
      this.bitmapPaint = null;
      this.debugTextPaint = null;
      this.debugLinePaint = null;
      this.tileBgPaint = null;
   }

   public final void resetScaleAndCenter() {
      this.anim = null;
      this.pendingScale = this.limitedScale(0.0F);
      if (this.isReady()) {
         this.sPendingCenter = new PointF((float)(this.sWidth() / 2), (float)(this.sHeight() / 2));
      } else {
         this.sPendingCenter = new PointF(0.0F, 0.0F);
      }

      this.invalidate();
   }

   public final void setBitmapDecoderClass(Class<? extends ImageDecoder> var1) {
      if (var1 != null) {
         this.bitmapDecoderFactory = new CompatDecoderFactory<>(var1);
      } else {
         throw new IllegalArgumentException("Decoder class cannot be set to null");
      }
   }

   public final void setBitmapDecoderFactory(DecoderFactory<? extends ImageDecoder> var1) {
      if (var1 != null) {
         this.bitmapDecoderFactory = var1;
      } else {
         throw new IllegalArgumentException("Decoder factory cannot be set to null");
      }
   }

   public final void setDebug(boolean var1) {
      this.debug = var1;
   }

   public final void setDoubleTapZoomDpi(int var1) {
      DisplayMetrics var2 = this.getResources().getDisplayMetrics();
      this.setDoubleTapZoomScale((var2.xdpi + var2.ydpi) / 2.0F / (float)var1);
   }

   public final void setDoubleTapZoomDuration(int var1) {
      this.doubleTapZoomDuration = Math.max(0, var1);
   }

   public final void setDoubleTapZoomScale(float var1) {
      this.doubleTapZoomScale = var1;
   }

   public final void setDoubleTapZoomStyle(int var1) {
      if (VALID_ZOOM_STYLES.contains(var1)) {
         this.doubleTapZoomStyle = var1;
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append("Invalid zoom style: ");
         var2.append(var1);
         throw new IllegalArgumentException(var2.toString());
      }
   }

   public void setEagerLoadingEnabled(boolean var1) {
      this.eagerLoadingEnabled = var1;
   }

   public void setExecutor(Executor var1) {
      Objects.requireNonNull(var1, "Executor must not be null");
      this.executor = var1;
   }

   public final void setImage(ImageSource var1) {
      this.setImage(var1, null, null);
   }

   public final void setImage(ImageSource var1, ImageSource var2) {
      this.setImage(var1, var2, null);
   }

   public final void setImage(ImageSource var1, ImageSource var2, ImageViewState var3) {
      Objects.requireNonNull(var1, "imageSource must not be null");
      this.reset(true);
      if (var3 != null) {
         this.restoreState(var3);
      }

      if (var2 != null) {
         if (var1.getBitmap() != null) {
            throw new IllegalArgumentException("Preview image cannot be used when a bitmap is provided for the main image");
         }

         if (var1.getSWidth() <= 0 || var1.getSHeight() <= 0) {
            throw new IllegalArgumentException("Preview image cannot be used unless dimensions are provided for the main image");
         }

         this.sWidth = var1.getSWidth();
         this.sHeight = var1.getSHeight();
         this.pRegion = var2.getSRegion();
         if (var2.getBitmap() != null) {
            this.bitmapIsCached = var2.isCached();
            this.onPreviewLoaded(var2.getBitmap());
         } else {
            Uri var4 = var2.getUri();
            Uri var7 = var4;
            if (var4 == null) {
               var7 = var4;
               if (var2.getResource() != null) {
                  StringBuilder var8 = new StringBuilder();
                  var8.append("android.resource://");
                  var8.append(this.getContext().getPackageName());
                  var8.append("/");
                  var8.append(var2.getResource());
                  var7 = Uri.parse(var8.toString());
               }
            }

            this.execute(new SubsamplingScaleImageView.BitmapLoadTask(this, this.getContext(), this.bitmapDecoderFactory, var7, true));
         }
      }

      if (var1.getBitmap() != null && var1.getSRegion() != null) {
         this.onImageLoaded(
            Bitmap.createBitmap(var1.getBitmap(), var1.getSRegion().left, var1.getSRegion().top, var1.getSRegion().width(), var1.getSRegion().height()),
            0,
            false
         );
      } else if (var1.getBitmap() != null) {
         this.onImageLoaded(var1.getBitmap(), 0, var1.isCached());
      } else {
         this.sRegion = var1.getSRegion();
         Uri var5 = var1.getUri();
         this.uri = var5;
         if (var5 == null && var1.getResource() != null) {
            StringBuilder var6 = new StringBuilder();
            var6.append("android.resource://");
            var6.append(this.getContext().getPackageName());
            var6.append("/");
            var6.append(var1.getResource());
            this.uri = Uri.parse(var6.toString());
         }

         if (!var1.getTile() && this.sRegion == null) {
            this.execute(new SubsamplingScaleImageView.BitmapLoadTask(this, this.getContext(), this.bitmapDecoderFactory, this.uri, false));
         } else {
            this.execute(new SubsamplingScaleImageView.TilesInitTask(this, this.getContext(), this.regionDecoderFactory, this.uri));
         }
      }
   }

   public final void setImage(ImageSource var1, ImageViewState var2) {
      this.setImage(var1, null, var2);
   }

   public final void setMaxScale(float var1) {
      this.maxScale = var1;
   }

   public void setMaxTileSize(int var1) {
      this.maxTileWidth = var1;
      this.maxTileHeight = var1;
   }

   public void setMaxTileSize(int var1, int var2) {
      this.maxTileWidth = var1;
      this.maxTileHeight = var2;
   }

   public final void setMaximumDpi(int var1) {
      DisplayMetrics var2 = this.getResources().getDisplayMetrics();
      this.setMinScale((var2.xdpi + var2.ydpi) / 2.0F / (float)var1);
   }

   public final void setMinScale(float var1) {
      this.minScale = var1;
   }

   public final void setMinimumDpi(int var1) {
      DisplayMetrics var2 = this.getResources().getDisplayMetrics();
      this.setMaxScale((var2.xdpi + var2.ydpi) / 2.0F / (float)var1);
   }

   public final void setMinimumScaleType(int var1) {
      if (VALID_SCALE_TYPES.contains(var1)) {
         this.minimumScaleType = var1;
         if (this.isReady()) {
            this.fitToBounds(true);
            this.invalidate();
         }
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append("Invalid scale type: ");
         var2.append(var1);
         throw new IllegalArgumentException(var2.toString());
      }
   }

   public void setMinimumTileDpi(int var1) {
      DisplayMetrics var2 = this.getResources().getDisplayMetrics();
      this.minimumTileDpi = (int)Math.min((var2.xdpi + var2.ydpi) / 2.0F, (float)var1);
      if (this.isReady()) {
         this.reset(false);
         this.invalidate();
      }
   }

   public void setOnImageEventListener(SubsamplingScaleImageView.OnImageEventListener var1) {
      this.onImageEventListener = var1;
   }

   public void setOnLongClickListener(OnLongClickListener var1) {
      this.onLongClickListener = var1;
   }

   public void setOnStateChangedListener(SubsamplingScaleImageView.OnStateChangedListener var1) {
      this.onStateChangedListener = var1;
   }

   public final void setOrientation(int var1) {
      if (VALID_ORIENTATIONS.contains(var1)) {
         this.orientation = var1;
         this.reset(false);
         this.invalidate();
         this.requestLayout();
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append("Invalid orientation: ");
         var2.append(var1);
         throw new IllegalArgumentException(var2.toString());
      }
   }

   public final void setPanEnabled(boolean var1) {
      this.panEnabled = var1;
      if (!var1) {
         PointF var2 = this.vTranslate;
         if (var2 != null) {
            var2.x = (float)(this.getWidth() / 2) - this.scale * (float)(this.sWidth() / 2);
            this.vTranslate.y = (float)(this.getHeight() / 2) - this.scale * (float)(this.sHeight() / 2);
            if (this.isReady()) {
               this.refreshRequiredTiles(true);
               this.invalidate();
            }
         }
      }
   }

   public final void setPanLimit(int var1) {
      if (VALID_PAN_LIMITS.contains(var1)) {
         this.panLimit = var1;
         if (this.isReady()) {
            this.fitToBounds(true);
            this.invalidate();
         }
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append("Invalid pan limit: ");
         var2.append(var1);
         throw new IllegalArgumentException(var2.toString());
      }
   }

   public final void setQuickScaleEnabled(boolean var1) {
      this.quickScaleEnabled = var1;
   }

   public final void setRegionDecoderClass(Class<? extends ImageRegionDecoder> var1) {
      if (var1 != null) {
         this.regionDecoderFactory = new CompatDecoderFactory<>(var1);
      } else {
         throw new IllegalArgumentException("Decoder class cannot be set to null");
      }
   }

   public final void setRegionDecoderFactory(DecoderFactory<? extends ImageRegionDecoder> var1) {
      if (var1 != null) {
         this.regionDecoderFactory = var1;
      } else {
         throw new IllegalArgumentException("Decoder factory cannot be set to null");
      }
   }

   public final void setScaleAndCenter(float var1, PointF var2) {
      this.anim = null;
      this.pendingScale = var1;
      this.sPendingCenter = var2;
      this.sRequestedCenter = var2;
      this.invalidate();
   }

   public final void setTileBackgroundColor(int var1) {
      if (Color.alpha(var1) == 0) {
         this.tileBgPaint = null;
      } else {
         Paint var2 = new Paint();
         this.tileBgPaint = var2;
         var2.setStyle(Style.FILL);
         this.tileBgPaint.setColor(var1);
      }

      this.invalidate();
   }

   public final void setZoomEnabled(boolean var1) {
      this.zoomEnabled = var1;
   }

   public final PointF sourceToViewCoord(float var1, float var2) {
      return this.sourceToViewCoord(var1, var2, new PointF());
   }

   public final PointF sourceToViewCoord(float var1, float var2, PointF var3) {
      if (this.vTranslate == null) {
         return null;
      } else {
         var3.set(this.sourceToViewX(var1), this.sourceToViewY(var2));
         return var3;
      }
   }

   public final PointF sourceToViewCoord(PointF var1) {
      return this.sourceToViewCoord(var1.x, var1.y, new PointF());
   }

   public final PointF sourceToViewCoord(PointF var1, PointF var2) {
      return this.sourceToViewCoord(var1.x, var1.y, var2);
   }

   public void viewToFileRect(Rect var1, Rect var2) {
      if (this.vTranslate != null && this.readySent) {
         var2.set(
            (int)this.viewToSourceX((float)var1.left),
            (int)this.viewToSourceY((float)var1.top),
            (int)this.viewToSourceX((float)var1.right),
            (int)this.viewToSourceY((float)var1.bottom)
         );
         this.fileSRect(var2, var2);
         var2.set(Math.max(0, var2.left), Math.max(0, var2.top), Math.min(this.sWidth, var2.right), Math.min(this.sHeight, var2.bottom));
         var1 = this.sRegion;
         if (var1 != null) {
            var2.offset(var1.left, this.sRegion.top);
         }
      }
   }

   public final PointF viewToSourceCoord(float var1, float var2) {
      return this.viewToSourceCoord(var1, var2, new PointF());
   }

   public final PointF viewToSourceCoord(float var1, float var2, PointF var3) {
      if (this.vTranslate == null) {
         return null;
      } else {
         var3.set(this.viewToSourceX(var1), this.viewToSourceY(var2));
         return var3;
      }
   }

   public final PointF viewToSourceCoord(PointF var1) {
      return this.viewToSourceCoord(var1.x, var1.y, new PointF());
   }

   public final PointF viewToSourceCoord(PointF var1, PointF var2) {
      return this.viewToSourceCoord(var1.x, var1.y, var2);
   }

   public void visibleFileRect(Rect var1) {
      if (this.vTranslate != null && this.readySent) {
         var1.set(0, 0, this.getWidth(), this.getHeight());
         this.viewToFileRect(var1, var1);
      }
   }

   private static class Anim {
      private long duration = 500L;
      private int easing;
      private boolean interruptible = true;
      private SubsamplingScaleImageView.OnAnimationEventListener listener;
      private int origin;
      private PointF sCenterEnd;
      private PointF sCenterEndRequested;
      private PointF sCenterStart;
      private float scaleEnd;
      private float scaleStart;
      private long time;
      private PointF vFocusEnd;
      private PointF vFocusStart;

      private Anim() {
         this.easing = 2;
         this.origin = 1;
         this.time = System.currentTimeMillis();
      }
   }

   public final class AnimationBuilder {
      private long duration;
      private int easing;
      private boolean interruptible;
      private SubsamplingScaleImageView.OnAnimationEventListener listener;
      private int origin;
      private boolean panLimited;
      private final PointF targetSCenter;
      private final float targetScale;
      final SubsamplingScaleImageView this$0;
      private final PointF vFocus;

      private AnimationBuilder(SubsamplingScaleImageView var1, float var2) {
         this.this$0 = var1;
         this.duration = 500L;
         this.easing = 2;
         this.origin = 1;
         this.interruptible = true;
         this.panLimited = true;
         this.targetScale = var2;
         this.targetSCenter = var1.getCenter();
         this.vFocus = null;
      }

      private AnimationBuilder(SubsamplingScaleImageView var1, float var2, PointF var3) {
         this.this$0 = var1;
         this.duration = 500L;
         this.easing = 2;
         this.origin = 1;
         this.interruptible = true;
         this.panLimited = true;
         this.targetScale = var2;
         this.targetSCenter = var3;
         this.vFocus = null;
      }

      private AnimationBuilder(SubsamplingScaleImageView var1, float var2, PointF var3, PointF var4) {
         this.this$0 = var1;
         this.duration = 500L;
         this.easing = 2;
         this.origin = 1;
         this.interruptible = true;
         this.panLimited = true;
         this.targetScale = var2;
         this.targetSCenter = var3;
         this.vFocus = var4;
      }

      private AnimationBuilder(SubsamplingScaleImageView var1, PointF var2) {
         this.this$0 = var1;
         this.duration = 500L;
         this.easing = 2;
         this.origin = 1;
         this.interruptible = true;
         this.panLimited = true;
         this.targetScale = var1.scale;
         this.targetSCenter = var2;
         this.vFocus = null;
      }

      private SubsamplingScaleImageView.AnimationBuilder withOrigin(int var1) {
         this.origin = var1;
         return this;
      }

      private SubsamplingScaleImageView.AnimationBuilder withPanLimited(boolean var1) {
         this.panLimited = var1;
         return this;
      }

      public void start() {
         if (this.this$0.anim != null && this.this$0.anim.listener != null) {
            try {
               this.this$0.anim.listener.onInterruptedByNewAnim();
            } catch (Exception var9) {
               Log.w(SubsamplingScaleImageView.TAG, "Error thrown by animation listener", var9);
            }
         }

         int var5 = this.this$0.getPaddingLeft();
         int var7 = (this.this$0.getWidth() - this.this$0.getPaddingRight() - this.this$0.getPaddingLeft()) / 2;
         int var4 = this.this$0.getPaddingTop();
         int var6 = (this.this$0.getHeight() - this.this$0.getPaddingBottom() - this.this$0.getPaddingTop()) / 2;
         float var3 = this.this$0.limitedScale(this.targetScale);
         PointF var8;
         if (this.panLimited) {
            var8 = this.this$0.limitedSCenter(this.targetSCenter.x, this.targetSCenter.y, var3, new PointF());
         } else {
            var8 = this.targetSCenter;
         }

         this.this$0.anim = new SubsamplingScaleImageView.Anim();
         this.this$0.anim.scaleStart = this.this$0.scale;
         this.this$0.anim.scaleEnd = var3;
         this.this$0.anim.time = System.currentTimeMillis();
         this.this$0.anim.sCenterEndRequested = var8;
         this.this$0.anim.sCenterStart = this.this$0.getCenter();
         this.this$0.anim.sCenterEnd = var8;
         this.this$0.anim.vFocusStart = this.this$0.sourceToViewCoord(var8);
         this.this$0.anim.vFocusEnd = new PointF((float)(var5 + var7), (float)(var4 + var6));
         this.this$0.anim.duration = this.duration;
         this.this$0.anim.interruptible = this.interruptible;
         this.this$0.anim.easing = this.easing;
         this.this$0.anim.origin = this.origin;
         this.this$0.anim.time = System.currentTimeMillis();
         this.this$0.anim.listener = this.listener;
         var8 = this.vFocus;
         if (var8 != null) {
            float var2 = var8.x - this.this$0.anim.sCenterStart.x * var3;
            float var1 = this.vFocus.y - this.this$0.anim.sCenterStart.y * var3;
            SubsamplingScaleImageView.ScaleAndTranslate var11 = new SubsamplingScaleImageView.ScaleAndTranslate(var3, new PointF(var2, var1));
            this.this$0.fitToBounds(true, var11);
            this.this$0.anim.vFocusEnd = new PointF(this.vFocus.x + (var11.vTranslate.x - var2), this.vFocus.y + (var11.vTranslate.y - var1));
         }

         this.this$0.invalidate();
      }

      public SubsamplingScaleImageView.AnimationBuilder withDuration(long var1) {
         this.duration = var1;
         return this;
      }

      public SubsamplingScaleImageView.AnimationBuilder withEasing(int var1) {
         if (SubsamplingScaleImageView.VALID_EASING_STYLES.contains(var1)) {
            this.easing = var1;
            return this;
         } else {
            StringBuilder var2 = new StringBuilder();
            var2.append("Unknown easing type: ");
            var2.append(var1);
            throw new IllegalArgumentException(var2.toString());
         }
      }

      public SubsamplingScaleImageView.AnimationBuilder withInterruptible(boolean var1) {
         this.interruptible = var1;
         return this;
      }

      public SubsamplingScaleImageView.AnimationBuilder withOnAnimationEventListener(SubsamplingScaleImageView.OnAnimationEventListener var1) {
         this.listener = var1;
         return this;
      }
   }

   private static class BitmapLoadTask extends AsyncTask<Void, Void, Integer> {
      private Bitmap bitmap;
      private final WeakReference<Context> contextRef;
      private final WeakReference<DecoderFactory<? extends ImageDecoder>> decoderFactoryRef;
      private Exception exception;
      private final boolean preview;
      private final Uri source;
      private final WeakReference<SubsamplingScaleImageView> viewRef;

      BitmapLoadTask(SubsamplingScaleImageView var1, Context var2, DecoderFactory<? extends ImageDecoder> var3, Uri var4, boolean var5) {
         this.viewRef = new WeakReference<>(var1);
         this.contextRef = new WeakReference<>(var2);
         this.decoderFactoryRef = new WeakReference<>(var3);
         this.source = var4;
         this.preview = var5;
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      protected Integer doInBackground(Void... var1) {
         Exception var13;
         label47: {
            label40: {
               Context var3;
               String var4;
               SubsamplingScaleImageView var5;
               try {
                  var4 = this.source.toString();
                  var3 = this.contextRef.get();
                  var10 = this.decoderFactoryRef.get();
                  var5 = this.viewRef.get();
               } catch (Exception var8) {
                  var13 = var8;
                  boolean var14 = false;
                  break label47;
               } catch (OutOfMemoryError var9) {
                  var10000 = var9;
                  boolean var10001 = false;
                  break label40;
               }

               if (var3 == null || var10 == null || var5 == null) {
                  return null;
               }

               try {
                  var5.debug("BitmapLoadTask.doInBackground");
                  this.bitmap = ((ImageDecoder)var10.make()).decode(var3, this.source);
                  int var2 = var5.getExifOrientation(var3, var4);
                  return var2;
               } catch (Exception var6) {
                  var13 = var6;
                  boolean var16 = false;
                  break label47;
               } catch (OutOfMemoryError var7) {
                  var10000 = var7;
                  boolean var15 = false;
               }
            }

            OutOfMemoryError var11 = var10000;
            Log.e(SubsamplingScaleImageView.TAG, "Failed to load bitmap - OutOfMemoryError", var11);
            this.exception = new RuntimeException(var11);
            return null;
         }

         Exception var12 = var13;
         Log.e(SubsamplingScaleImageView.TAG, "Failed to load bitmap", var12);
         this.exception = var12;
         return null;
      }

      protected void onPostExecute(Integer var1) {
         SubsamplingScaleImageView var2 = this.viewRef.get();
         if (var2 != null) {
            Bitmap var3 = this.bitmap;
            if (var3 != null && var1 != null) {
               if (this.preview) {
                  var2.onPreviewLoaded(var3);
               } else {
                  var2.onImageLoaded(var3, var1, false);
               }
            } else if (this.exception != null && var2.onImageEventListener != null) {
               if (this.preview) {
                  var2.onImageEventListener.onPreviewLoadError(this.exception);
               } else {
                  var2.onImageEventListener.onImageLoadError(this.exception);
               }
            }
         }
      }
   }

   public static class DefaultOnAnimationEventListener implements SubsamplingScaleImageView.OnAnimationEventListener {
      @Override
      public void onComplete() {
      }

      @Override
      public void onInterruptedByNewAnim() {
      }

      @Override
      public void onInterruptedByUser() {
      }
   }

   public static class DefaultOnImageEventListener implements SubsamplingScaleImageView.OnImageEventListener {
      @Override
      public void onImageLoadError(Exception var1) {
      }

      @Override
      public void onImageLoaded() {
      }

      @Override
      public void onPreviewLoadError(Exception var1) {
      }

      @Override
      public void onPreviewReleased() {
      }

      @Override
      public void onReady() {
      }

      @Override
      public void onTileLoadError(Exception var1) {
      }
   }

   public static class DefaultOnStateChangedListener implements SubsamplingScaleImageView.OnStateChangedListener {
      @Override
      public void onCenterChanged(PointF var1, int var2) {
      }

      @Override
      public void onScaleChanged(float var1, int var2) {
      }
   }

   public interface OnAnimationEventListener {
      void onComplete();

      void onInterruptedByNewAnim();

      void onInterruptedByUser();
   }

   public interface OnImageEventListener {
      void onImageLoadError(Exception var1);

      void onImageLoaded();

      void onPreviewLoadError(Exception var1);

      void onPreviewReleased();

      void onReady();

      void onTileLoadError(Exception var1);
   }

   public interface OnStateChangedListener {
      void onCenterChanged(PointF var1, int var2);

      void onScaleChanged(float var1, int var2);
   }

   private static class ScaleAndTranslate {
      private float scale;
      private final PointF vTranslate;

      private ScaleAndTranslate(float var1, PointF var2) {
         this.scale = var1;
         this.vTranslate = var2;
      }
   }

   private static class Tile {
      private Bitmap bitmap;
      private Rect fileSRect;
      private boolean loading;
      private Rect sRect;
      private int sampleSize;
      private Rect vRect;
      private boolean visible;

      private Tile() {
      }
   }

   private static class TileLoadTask extends AsyncTask<Void, Void, Bitmap> {
      private final WeakReference<ImageRegionDecoder> decoderRef;
      private Exception exception;
      private final WeakReference<SubsamplingScaleImageView.Tile> tileRef;
      private final WeakReference<SubsamplingScaleImageView> viewRef;

      TileLoadTask(SubsamplingScaleImageView var1, ImageRegionDecoder var2, SubsamplingScaleImageView.Tile var3) {
         this.viewRef = new WeakReference<>(var1);
         this.decoderRef = new WeakReference<>(var2);
         this.tileRef = new WeakReference<>(var3);
         var3.loading = true;
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      // $VF: Could not inline inconsistent finally blocks
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      protected Bitmap doInBackground(Void... var1) {
         Exception var69;
         label289: {
            label275: {
               SubsamplingScaleImageView.Tile var2;
               ImageRegionDecoder var3;
               try {
                  var64 = this.viewRef.get();
                  var3 = this.decoderRef.get();
                  var2 = this.tileRef.get();
               } catch (Exception var62) {
                  var69 = var62;
                  boolean var71 = false;
                  break label289;
               } catch (OutOfMemoryError var63) {
                  var10000 = var63;
                  boolean var10001 = false;
                  break label275;
               }

               label276: {
                  if (var3 != null && var2 != null && var64 != null) {
                     try {
                        if (var3.isReady() && var2.visible) {
                           var64.debug("TileLoadTask.doInBackground, tile.sRect=%s, tile.sampleSize=%d", var2.sRect, var2.sampleSize);
                           var64.decoderLock.readLock().lock();
                           break label276;
                        }
                     } catch (Exception var60) {
                        var69 = var60;
                        boolean var73 = false;
                        break label289;
                     } catch (OutOfMemoryError var61) {
                        var10000 = var61;
                        boolean var72 = false;
                        break label275;
                     }
                  }

                  if (var2 == null) {
                     return null;
                  }

                  try {
                     var2.loading = false;
                     return null;
                  } catch (Exception var58) {
                     var69 = var58;
                     boolean var75 = false;
                     break label289;
                  } catch (OutOfMemoryError var59) {
                     var10000 = var59;
                     boolean var74 = false;
                     break label275;
                  }
               }

               label277: {
                  label278: {
                     try {
                        if (var3.isReady()) {
                           var64.fileSRect(var2.sRect, var2.fileSRect);
                           if (var64.sRegion != null) {
                              var2.fileSRect.offset(var64.sRegion.left, var64.sRegion.top);
                           }
                           break label278;
                        }
                     } catch (Throwable var57) {
                        var69 = var57;
                        boolean var76 = false;
                        break label277;
                     }

                     try {
                        var2.loading = false;
                     } catch (Throwable var56) {
                        var69 = var56;
                        boolean var77 = false;
                        break label277;
                     }

                     try {
                        var64.decoderLock.readLock().unlock();
                        return null;
                     } catch (Exception var53) {
                        var69 = var53;
                        boolean var79 = false;
                        break label289;
                     } catch (OutOfMemoryError var54) {
                        var10000 = var54;
                        boolean var78 = false;
                        break label275;
                     }
                  }

                  try {
                     var68 = var3.decodeRegion(var2.fileSRect, var2.sampleSize);
                  } catch (Throwable var55) {
                     var69 = var55;
                     boolean var80 = false;
                     break label277;
                  }

                  try {
                     var64.decoderLock.readLock().unlock();
                     return var68;
                  } catch (Exception var51) {
                     var69 = var51;
                     boolean var84 = false;
                     break label289;
                  } catch (OutOfMemoryError var52) {
                     var10000 = var52;
                     boolean var83 = false;
                     break label275;
                  }
               }

               Throwable var67 = var69;

               try {
                  var64.decoderLock.readLock().unlock();
                  throw var67;
               } catch (Exception var49) {
                  var69 = var49;
                  boolean var82 = false;
                  break label289;
               } catch (OutOfMemoryError var50) {
                  var10000 = var50;
                  boolean var81 = false;
               }
            }

            OutOfMemoryError var65 = var10000;
            Log.e(SubsamplingScaleImageView.TAG, "Failed to decode tile - OutOfMemoryError", var65);
            this.exception = new RuntimeException(var65);
            return null;
         }

         Exception var66 = var69;
         Log.e(SubsamplingScaleImageView.TAG, "Failed to decode tile", var66);
         this.exception = var66;
         return null;
      }

      protected void onPostExecute(Bitmap var1) {
         SubsamplingScaleImageView var3 = this.viewRef.get();
         SubsamplingScaleImageView.Tile var2 = this.tileRef.get();
         if (var3 != null && var2 != null) {
            if (var1 != null) {
               var2.bitmap = var1;
               var2.loading = false;
               var3.onTileLoaded();
            } else if (this.exception != null && var3.onImageEventListener != null) {
               var3.onImageEventListener.onTileLoadError(this.exception);
            }
         }
      }
   }

   private static class TilesInitTask extends AsyncTask<Void, Void, int[]> {
      private final WeakReference<Context> contextRef;
      private ImageRegionDecoder decoder;
      private final WeakReference<DecoderFactory<? extends ImageRegionDecoder>> decoderFactoryRef;
      private Exception exception;
      private final Uri source;
      private final WeakReference<SubsamplingScaleImageView> viewRef;

      TilesInitTask(SubsamplingScaleImageView var1, Context var2, DecoderFactory<? extends ImageRegionDecoder> var3, Uri var4) {
         this.viewRef = new WeakReference<>(var1);
         this.contextRef = new WeakReference<>(var2);
         this.decoderFactoryRef = new WeakReference<>(var3);
         this.source = var4;
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      protected int[] doInBackground(Void... var1) {
         Exception var10000;
         label44: {
            Context var7;
            SubsamplingScaleImageView var8;
            DecoderFactory var9;
            try {
               var13 = this.source.toString();
               var7 = this.contextRef.get();
               var9 = this.decoderFactoryRef.get();
               var8 = this.viewRef.get();
            } catch (Exception var12) {
               var10000 = var12;
               boolean var10001 = false;
               break label44;
            }

            if (var7 == null || var9 == null || var8 == null) {
               return null;
            }

            int var4;
            int var5;
            int var6;
            try {
               var8.debug("TilesInitTask.doInBackground");
               ImageRegionDecoder var15 = (ImageRegionDecoder)var9.make();
               this.decoder = var15;
               Point var16 = var15.init(var7, this.source);
               var4 = var16.x;
               var5 = var16.y;
               var6 = var8.getExifOrientation(var7, var13);
            } catch (Exception var11) {
               var10000 = var11;
               boolean var17 = false;
               break label44;
            }

            int var3 = var5;
            int var2 = var4;

            try {
               if (var8.sRegion != null) {
                  var8.sRegion.left = Math.max(0, var8.sRegion.left);
                  var8.sRegion.top = Math.max(0, var8.sRegion.top);
                  var8.sRegion.right = Math.min(var4, var8.sRegion.right);
                  var8.sRegion.bottom = Math.min(var5, var8.sRegion.bottom);
                  var2 = var8.sRegion.width();
                  var3 = var8.sRegion.height();
               }
            } catch (Exception var10) {
               var10000 = var10;
               boolean var18 = false;
               break label44;
            }

            return new int[]{var2, var3, var6};
         }

         Exception var14 = var10000;
         Log.e(SubsamplingScaleImageView.TAG, "Failed to initialise bitmap decoder", var14);
         this.exception = var14;
         return null;
      }

      protected void onPostExecute(int[] var1) {
         SubsamplingScaleImageView var3 = this.viewRef.get();
         if (var3 != null) {
            ImageRegionDecoder var2 = this.decoder;
            if (var2 != null && var1 != null && var1.length == 3) {
               var3.onTilesInited(var2, var1[0], var1[1], var1[2]);
            } else if (this.exception != null && var3.onImageEventListener != null) {
               var3.onImageEventListener.onImageLoadError(this.exception);
            }
         }
      }
   }
}
