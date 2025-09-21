package androidx.print;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Bitmap.Config;
import android.graphics.BitmapFactory.Options;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import android.os.Build.VERSION;
import android.print.PageRange;
import android.print.PrintAttributes;
import android.print.PrintDocumentAdapter;
import android.print.PrintManager;
import android.print.PrintAttributes.Builder;
import android.print.PrintAttributes.Margins;
import android.print.PrintAttributes.MediaSize;
import android.print.PrintDocumentAdapter.LayoutResultCallback;
import android.print.PrintDocumentAdapter.WriteResultCallback;
import android.util.Log;
import java.io.FileNotFoundException;
import java.io.IOException;

public final class PrintHelper {
   public static final int COLOR_MODE_COLOR = 2;
   public static final int COLOR_MODE_MONOCHROME = 1;
   static final boolean IS_MIN_MARGINS_HANDLING_CORRECT;
   private static final String LOG_TAG = "PrintHelper";
   private static final int MAX_PRINT_SIZE = 3500;
   public static final int ORIENTATION_LANDSCAPE = 1;
   public static final int ORIENTATION_PORTRAIT = 2;
   static final boolean PRINT_ACTIVITY_RESPECTS_ORIENTATION;
   public static final int SCALE_MODE_FILL = 2;
   public static final int SCALE_MODE_FIT = 1;
   int mColorMode;
   final Context mContext;
   Options mDecodeOptions = null;
   final Object mLock = new Object();
   int mOrientation;
   int mScaleMode = 2;

   static {
      int var0 = VERSION.SDK_INT;
      boolean var2 = false;
      boolean var1;
      if (var0 >= 20 && VERSION.SDK_INT <= 23) {
         var1 = false;
      } else {
         var1 = true;
      }

      PRINT_ACTIVITY_RESPECTS_ORIENTATION = var1;
      var1 = var2;
      if (VERSION.SDK_INT != 23) {
         var1 = true;
      }

      IS_MIN_MARGINS_HANDLING_CORRECT = var1;
   }

   public PrintHelper(Context var1) {
      this.mColorMode = 2;
      this.mOrientation = 1;
      this.mContext = var1;
   }

   static Bitmap convertBitmapForColorMode(Bitmap var0, int var1) {
      if (var1 != 1) {
         return var0;
      } else {
         Bitmap var2 = Bitmap.createBitmap(var0.getWidth(), var0.getHeight(), Config.ARGB_8888);
         Canvas var3 = new Canvas(var2);
         Paint var4 = new Paint();
         ColorMatrix var5 = new ColorMatrix();
         var5.setSaturation(0.0F);
         var4.setColorFilter(new ColorMatrixColorFilter(var5));
         var3.drawBitmap(var0, 0.0F, 0.0F, var4);
         var3.setBitmap(null);
         return var2;
      }
   }

   private static Builder copyAttributes(PrintAttributes var0) {
      Builder var1 = new Builder().setMediaSize(var0.getMediaSize()).setResolution(var0.getResolution()).setMinMargins(var0.getMinMargins());
      if (var0.getColorMode() != 0) {
         var1.setColorMode(var0.getColorMode());
      }

      if (VERSION.SDK_INT >= 23 && var0.getDuplexMode() != 0) {
         var1.setDuplexMode(var0.getDuplexMode());
      }

      return var1;
   }

   static Matrix getMatrix(int var0, int var1, RectF var2, int var3) {
      Matrix var6 = new Matrix();
      float var4 = var2.width();
      float var5 = (float)var0;
      var4 /= var5;
      if (var3 == 2) {
         var4 = Math.max(var4, var2.height() / (float)var1);
      } else {
         var4 = Math.min(var4, var2.height() / (float)var1);
      }

      var6.postScale(var4, var4);
      var6.postTranslate((var2.width() - var5 * var4) / 2.0F, (var2.height() - (float)var1 * var4) / 2.0F);
      return var6;
   }

   static boolean isPortrait(Bitmap var0) {
      boolean var1;
      if (var0.getWidth() <= var0.getHeight()) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private Bitmap loadBitmap(Uri var1, Options var2) throws FileNotFoundException {
      if (var1 != null) {
         Context var4 = this.mContext;
         if (var4 != null) {
            Object var3 = null;
            boolean var13 = false /* VF: Semaphore variable */;

            try {
               var13 = true;
               var20 = var4.getContentResolver().openInputStream(var1);
               var13 = false;
            } finally {
               if (var13) {
                  Object var19 = var3;
                  if (var3 != null) {
                     try {
                        var19.close();
                     } catch (IOException var14) {
                        Log.w("PrintHelper", "close fail ", var14);
                     }
                  }
               }
            }

            try {
               var18 = BitmapFactory.decodeStream(var20, null, var2);
            } finally {
               ;
            }

            if (var20 != null) {
               try {
                  var20.close();
               } catch (IOException var15) {
                  Log.w("PrintHelper", "close fail ", var15);
               }
            }

            return var18;
         }
      }

      throw new IllegalArgumentException("bad argument to loadBitmap");
   }

   public static boolean systemSupportsPrint() {
      boolean var0;
      if (VERSION.SDK_INT >= 19) {
         var0 = true;
      } else {
         var0 = false;
      }

      return var0;
   }

   public int getColorMode() {
      return this.mColorMode;
   }

   public int getOrientation() {
      return VERSION.SDK_INT >= 19 && this.mOrientation == 0 ? 1 : this.mOrientation;
   }

   public int getScaleMode() {
      return this.mScaleMode;
   }

   Bitmap loadConstrainedBitmap(Uri param1) throws FileNotFoundException {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: aload 1
      // 01: ifnull df
      // 04: aload 0
      // 05: getfield androidx/print/PrintHelper.mContext Landroid/content/Context;
      // 08: ifnull df
      // 0b: new android/graphics/BitmapFactory$Options
      // 0e: dup
      // 0f: invokespecial android/graphics/BitmapFactory$Options.<init> ()V
      // 12: astore 6
      // 14: aload 6
      // 16: bipush 1
      // 17: putfield android/graphics/BitmapFactory$Options.inJustDecodeBounds Z
      // 1a: aload 0
      // 1b: aload 1
      // 1c: aload 6
      // 1e: invokespecial androidx/print/PrintHelper.loadBitmap (Landroid/net/Uri;Landroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;
      // 21: pop
      // 22: aload 6
      // 24: getfield android/graphics/BitmapFactory$Options.outWidth I
      // 27: istore 5
      // 29: aload 6
      // 2b: getfield android/graphics/BitmapFactory$Options.outHeight I
      // 2e: istore 4
      // 30: iload 5
      // 32: ifle dd
      // 35: iload 4
      // 37: ifgt 3d
      // 3a: goto dd
      // 3d: iload 5
      // 3f: iload 4
      // 41: invokestatic java/lang/Math.max (II)I
      // 44: istore 3
      // 45: bipush 1
      // 46: istore 2
      // 47: iload 3
      // 48: sipush 3500
      // 4b: if_icmple 59
      // 4e: iload 3
      // 4f: bipush 1
      // 50: iushr
      // 51: istore 3
      // 52: iload 2
      // 53: bipush 1
      // 54: ishl
      // 55: istore 2
      // 56: goto 47
      // 59: iload 2
      // 5a: ifle dd
      // 5d: iload 5
      // 5f: iload 4
      // 61: invokestatic java/lang/Math.min (II)I
      // 64: iload 2
      // 65: idiv
      // 66: ifgt 6c
      // 69: goto dd
      // 6c: aload 0
      // 6d: getfield androidx/print/PrintHelper.mLock Ljava/lang/Object;
      // 70: astore 6
      // 72: aload 6
      // 74: monitorenter
      // 75: new android/graphics/BitmapFactory$Options
      // 78: astore 7
      // 7a: aload 7
      // 7c: invokespecial android/graphics/BitmapFactory$Options.<init> ()V
      // 7f: aload 0
      // 80: aload 7
      // 82: putfield androidx/print/PrintHelper.mDecodeOptions Landroid/graphics/BitmapFactory$Options;
      // 85: aload 7
      // 87: bipush 1
      // 88: putfield android/graphics/BitmapFactory$Options.inMutable Z
      // 8b: aload 0
      // 8c: getfield androidx/print/PrintHelper.mDecodeOptions Landroid/graphics/BitmapFactory$Options;
      // 8f: iload 2
      // 90: putfield android/graphics/BitmapFactory$Options.inSampleSize I
      // 93: aload 0
      // 94: getfield androidx/print/PrintHelper.mDecodeOptions Landroid/graphics/BitmapFactory$Options;
      // 97: astore 7
      // 99: aload 6
      // 9b: monitorexit
      // 9c: aload 0
      // 9d: aload 1
      // 9e: aload 7
      // a0: invokespecial androidx/print/PrintHelper.loadBitmap (Landroid/net/Uri;Landroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;
      // a3: astore 6
      // a5: aload 0
      // a6: getfield androidx/print/PrintHelper.mLock Ljava/lang/Object;
      // a9: astore 1
      // aa: aload 1
      // ab: monitorenter
      // ac: aload 0
      // ad: aconst_null
      // ae: putfield androidx/print/PrintHelper.mDecodeOptions Landroid/graphics/BitmapFactory$Options;
      // b1: aload 1
      // b2: monitorexit
      // b3: aload 6
      // b5: areturn
      // b6: astore 6
      // b8: aload 1
      // b9: monitorexit
      // ba: aload 6
      // bc: athrow
      // bd: astore 6
      // bf: aload 0
      // c0: getfield androidx/print/PrintHelper.mLock Ljava/lang/Object;
      // c3: astore 1
      // c4: aload 1
      // c5: monitorenter
      // c6: aload 0
      // c7: aconst_null
      // c8: putfield androidx/print/PrintHelper.mDecodeOptions Landroid/graphics/BitmapFactory$Options;
      // cb: aload 1
      // cc: monitorexit
      // cd: aload 6
      // cf: athrow
      // d0: astore 6
      // d2: aload 1
      // d3: monitorexit
      // d4: aload 6
      // d6: athrow
      // d7: astore 1
      // d8: aload 6
      // da: monitorexit
      // db: aload 1
      // dc: athrow
      // dd: aconst_null
      // de: areturn
      // df: new java/lang/IllegalArgumentException
      // e2: dup
      // e3: ldc_w "bad argument to getScaledBitmap"
      // e6: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // e9: athrow
   }

   public void printBitmap(String var1, Bitmap var2) {
      this.printBitmap(var1, var2, null);
   }

   public void printBitmap(String var1, Bitmap var2, PrintHelper.OnPrintFinishCallback var3) {
      if (VERSION.SDK_INT >= 19 && var2 != null) {
         PrintManager var5 = (PrintManager)this.mContext.getSystemService("print");
         MediaSize var4;
         if (isPortrait(var2)) {
            var4 = MediaSize.UNKNOWN_PORTRAIT;
         } else {
            var4 = MediaSize.UNKNOWN_LANDSCAPE;
         }

         PrintAttributes var6 = new Builder().setMediaSize(var4).setColorMode(this.mColorMode).build();
         var5.print(var1, new PrintHelper.PrintBitmapAdapter(this, var1, this.mScaleMode, var2, var3), var6);
      }
   }

   public void printBitmap(String var1, Uri var2) throws FileNotFoundException {
      this.printBitmap(var1, var2, null);
   }

   public void printBitmap(String var1, Uri var2, PrintHelper.OnPrintFinishCallback var3) throws FileNotFoundException {
      if (VERSION.SDK_INT >= 19) {
         PrintHelper.PrintUriAdapter var6 = new PrintHelper.PrintUriAdapter(this, var1, var2, var3, this.mScaleMode);
         PrintManager var5 = (PrintManager)this.mContext.getSystemService("print");
         Builder var7 = new Builder();
         var7.setColorMode(this.mColorMode);
         int var4 = this.mOrientation;
         if (var4 == 1 || var4 == 0) {
            var7.setMediaSize(MediaSize.UNKNOWN_LANDSCAPE);
         } else if (var4 == 2) {
            var7.setMediaSize(MediaSize.UNKNOWN_PORTRAIT);
         }

         var5.print(var1, var6, var7.build());
      }
   }

   public void setColorMode(int var1) {
      this.mColorMode = var1;
   }

   public void setOrientation(int var1) {
      this.mOrientation = var1;
   }

   public void setScaleMode(int var1) {
      this.mScaleMode = var1;
   }

   void writeBitmap(PrintAttributes var1, int var2, Bitmap var3, ParcelFileDescriptor var4, CancellationSignal var5, WriteResultCallback var6) {
      PrintAttributes var7;
      if (IS_MIN_MARGINS_HANDLING_CORRECT) {
         var7 = var1;
      } else {
         var7 = copyAttributes(var1).setMinMargins(new Margins(0, 0, 0, 0)).build();
      }

      (new AsyncTask<Void, Void, Throwable>(this, var5, var7, var3, var1, var2, var4, var6) {
            final PrintHelper this$0;
            final PrintAttributes val$attributes;
            final Bitmap val$bitmap;
            final CancellationSignal val$cancellationSignal;
            final ParcelFileDescriptor val$fileDescriptor;
            final int val$fittingMode;
            final PrintAttributes val$pdfAttributes;
            final WriteResultCallback val$writeResultCallback;

            {
               this.this$0 = var1;
               this.val$cancellationSignal = var2;
               this.val$pdfAttributes = var3;
               this.val$bitmap = var4;
               this.val$attributes = var5;
               this.val$fittingMode = var6;
               this.val$fileDescriptor = var7;
               this.val$writeResultCallback = var8;
            }

            protected Throwable doInBackground(Void... param1) {
               // $VF: Couldn't be decompiled
               // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
               // java.lang.RuntimeException: parsing failure!
               //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
               //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
               //
               // Bytecode:
               // 000: aload 0
               // 001: getfield androidx/print/PrintHelper$1.val$cancellationSignal Landroid/os/CancellationSignal;
               // 004: invokevirtual android/os/CancellationSignal.isCanceled ()Z
               // 007: ifeq 00c
               // 00a: aconst_null
               // 00b: areturn
               // 00c: new android/print/pdf/PrintedPdfDocument
               // 00f: astore 4
               // 011: aload 4
               // 013: aload 0
               // 014: getfield androidx/print/PrintHelper$1.this$0 Landroidx/print/PrintHelper;
               // 017: getfield androidx/print/PrintHelper.mContext Landroid/content/Context;
               // 01a: aload 0
               // 01b: getfield androidx/print/PrintHelper$1.val$pdfAttributes Landroid/print/PrintAttributes;
               // 01e: invokespecial android/print/pdf/PrintedPdfDocument.<init> (Landroid/content/Context;Landroid/print/PrintAttributes;)V
               // 021: aload 0
               // 022: getfield androidx/print/PrintHelper$1.val$bitmap Landroid/graphics/Bitmap;
               // 025: aload 0
               // 026: getfield androidx/print/PrintHelper$1.val$pdfAttributes Landroid/print/PrintAttributes;
               // 029: invokevirtual android/print/PrintAttributes.getColorMode ()I
               // 02c: invokestatic androidx/print/PrintHelper.convertBitmapForColorMode (Landroid/graphics/Bitmap;I)Landroid/graphics/Bitmap;
               // 02f: astore 3
               // 030: aload 0
               // 031: getfield androidx/print/PrintHelper$1.val$cancellationSignal Landroid/os/CancellationSignal;
               // 034: invokevirtual android/os/CancellationSignal.isCanceled ()Z
               // 037: istore 2
               // 038: iload 2
               // 039: ifeq 03e
               // 03c: aconst_null
               // 03d: areturn
               // 03e: aload 4
               // 040: bipush 1
               // 041: invokevirtual android/print/pdf/PrintedPdfDocument.startPage (I)Landroid/graphics/pdf/PdfDocument$Page;
               // 044: astore 5
               // 046: getstatic androidx/print/PrintHelper.IS_MIN_MARGINS_HANDLING_CORRECT Z
               // 049: ifeq 05f
               // 04c: new android/graphics/RectF
               // 04f: astore 1
               // 050: aload 1
               // 051: aload 5
               // 053: invokevirtual android/graphics/pdf/PdfDocument$Page.getInfo ()Landroid/graphics/pdf/PdfDocument$PageInfo;
               // 056: invokevirtual android/graphics/pdf/PdfDocument$PageInfo.getContentRect ()Landroid/graphics/Rect;
               // 059: invokespecial android/graphics/RectF.<init> (Landroid/graphics/Rect;)V
               // 05c: goto 098
               // 05f: new android/print/pdf/PrintedPdfDocument
               // 062: astore 7
               // 064: aload 7
               // 066: aload 0
               // 067: getfield androidx/print/PrintHelper$1.this$0 Landroidx/print/PrintHelper;
               // 06a: getfield androidx/print/PrintHelper.mContext Landroid/content/Context;
               // 06d: aload 0
               // 06e: getfield androidx/print/PrintHelper$1.val$attributes Landroid/print/PrintAttributes;
               // 071: invokespecial android/print/pdf/PrintedPdfDocument.<init> (Landroid/content/Context;Landroid/print/PrintAttributes;)V
               // 074: aload 7
               // 076: bipush 1
               // 077: invokevirtual android/print/pdf/PrintedPdfDocument.startPage (I)Landroid/graphics/pdf/PdfDocument$Page;
               // 07a: astore 6
               // 07c: new android/graphics/RectF
               // 07f: astore 1
               // 080: aload 1
               // 081: aload 6
               // 083: invokevirtual android/graphics/pdf/PdfDocument$Page.getInfo ()Landroid/graphics/pdf/PdfDocument$PageInfo;
               // 086: invokevirtual android/graphics/pdf/PdfDocument$PageInfo.getContentRect ()Landroid/graphics/Rect;
               // 089: invokespecial android/graphics/RectF.<init> (Landroid/graphics/Rect;)V
               // 08c: aload 7
               // 08e: aload 6
               // 090: invokevirtual android/print/pdf/PrintedPdfDocument.finishPage (Landroid/graphics/pdf/PdfDocument$Page;)V
               // 093: aload 7
               // 095: invokevirtual android/print/pdf/PrintedPdfDocument.close ()V
               // 098: aload 3
               // 099: invokevirtual android/graphics/Bitmap.getWidth ()I
               // 09c: aload 3
               // 09d: invokevirtual android/graphics/Bitmap.getHeight ()I
               // 0a0: aload 1
               // 0a1: aload 0
               // 0a2: getfield androidx/print/PrintHelper$1.val$fittingMode I
               // 0a5: invokestatic androidx/print/PrintHelper.getMatrix (IILandroid/graphics/RectF;I)Landroid/graphics/Matrix;
               // 0a8: astore 6
               // 0aa: getstatic androidx/print/PrintHelper.IS_MIN_MARGINS_HANDLING_CORRECT Z
               // 0ad: ifeq 0b3
               // 0b0: goto 0cb
               // 0b3: aload 6
               // 0b5: aload 1
               // 0b6: getfield android/graphics/RectF.left F
               // 0b9: aload 1
               // 0ba: getfield android/graphics/RectF.top F
               // 0bd: invokevirtual android/graphics/Matrix.postTranslate (FF)Z
               // 0c0: pop
               // 0c1: aload 5
               // 0c3: invokevirtual android/graphics/pdf/PdfDocument$Page.getCanvas ()Landroid/graphics/Canvas;
               // 0c6: aload 1
               // 0c7: invokevirtual android/graphics/Canvas.clipRect (Landroid/graphics/RectF;)Z
               // 0ca: pop
               // 0cb: aload 5
               // 0cd: invokevirtual android/graphics/pdf/PdfDocument$Page.getCanvas ()Landroid/graphics/Canvas;
               // 0d0: aload 3
               // 0d1: aload 6
               // 0d3: aconst_null
               // 0d4: invokevirtual android/graphics/Canvas.drawBitmap (Landroid/graphics/Bitmap;Landroid/graphics/Matrix;Landroid/graphics/Paint;)V
               // 0d7: aload 4
               // 0d9: aload 5
               // 0db: invokevirtual android/print/pdf/PrintedPdfDocument.finishPage (Landroid/graphics/pdf/PdfDocument$Page;)V
               // 0de: aload 0
               // 0df: getfield androidx/print/PrintHelper$1.val$cancellationSignal Landroid/os/CancellationSignal;
               // 0e2: invokevirtual android/os/CancellationSignal.isCanceled ()Z
               // 0e5: istore 2
               // 0e6: iload 2
               // 0e7: ifeq 10a
               // 0ea: aload 4
               // 0ec: invokevirtual android/print/pdf/PrintedPdfDocument.close ()V
               // 0ef: aload 0
               // 0f0: getfield androidx/print/PrintHelper$1.val$fileDescriptor Landroid/os/ParcelFileDescriptor;
               // 0f3: astore 1
               // 0f4: aload 1
               // 0f5: ifnull 0fc
               // 0f8: aload 1
               // 0f9: invokevirtual android/os/ParcelFileDescriptor.close ()V
               // 0fc: aload 3
               // 0fd: aload 0
               // 0fe: getfield androidx/print/PrintHelper$1.val$bitmap Landroid/graphics/Bitmap;
               // 101: if_acmpeq 108
               // 104: aload 3
               // 105: invokevirtual android/graphics/Bitmap.recycle ()V
               // 108: aconst_null
               // 109: areturn
               // 10a: new java/io/FileOutputStream
               // 10d: astore 1
               // 10e: aload 1
               // 10f: aload 0
               // 110: getfield androidx/print/PrintHelper$1.val$fileDescriptor Landroid/os/ParcelFileDescriptor;
               // 113: invokevirtual android/os/ParcelFileDescriptor.getFileDescriptor ()Ljava/io/FileDescriptor;
               // 116: invokespecial java/io/FileOutputStream.<init> (Ljava/io/FileDescriptor;)V
               // 119: aload 4
               // 11b: aload 1
               // 11c: invokevirtual android/print/pdf/PrintedPdfDocument.writeTo (Ljava/io/OutputStream;)V
               // 11f: aload 4
               // 121: invokevirtual android/print/pdf/PrintedPdfDocument.close ()V
               // 124: aload 0
               // 125: getfield androidx/print/PrintHelper$1.val$fileDescriptor Landroid/os/ParcelFileDescriptor;
               // 128: astore 1
               // 129: aload 1
               // 12a: ifnull 131
               // 12d: aload 1
               // 12e: invokevirtual android/os/ParcelFileDescriptor.close ()V
               // 131: aload 3
               // 132: aload 0
               // 133: getfield androidx/print/PrintHelper$1.val$bitmap Landroid/graphics/Bitmap;
               // 136: if_acmpeq 13d
               // 139: aload 3
               // 13a: invokevirtual android/graphics/Bitmap.recycle ()V
               // 13d: aconst_null
               // 13e: areturn
               // 13f: astore 1
               // 140: aload 4
               // 142: invokevirtual android/print/pdf/PrintedPdfDocument.close ()V
               // 145: aload 0
               // 146: getfield androidx/print/PrintHelper$1.val$fileDescriptor Landroid/os/ParcelFileDescriptor;
               // 149: astore 4
               // 14b: aload 4
               // 14d: ifnull 155
               // 150: aload 4
               // 152: invokevirtual android/os/ParcelFileDescriptor.close ()V
               // 155: aload 3
               // 156: aload 0
               // 157: getfield androidx/print/PrintHelper$1.val$bitmap Landroid/graphics/Bitmap;
               // 15a: if_acmpeq 161
               // 15d: aload 3
               // 15e: invokevirtual android/graphics/Bitmap.recycle ()V
               // 161: aload 1
               // 162: athrow
               // 163: astore 1
               // 164: aload 1
               // 165: areturn
               // 166: astore 1
               // 167: goto 0fc
               // 16a: astore 1
               // 16b: goto 131
               // 16e: astore 4
               // 170: goto 155
            }

            protected void onPostExecute(Throwable var1) {
               if (this.val$cancellationSignal.isCanceled()) {
                  this.val$writeResultCallback.onWriteCancelled();
               } else if (var1 == null) {
                  this.val$writeResultCallback.onWriteFinished(new PageRange[]{PageRange.ALL_PAGES});
               } else {
                  Log.e("PrintHelper", "Error writing printed content", var1);
                  this.val$writeResultCallback.onWriteFailed(null);
               }
            }
         })
         .execute(new Void[0]);
   }

   public interface OnPrintFinishCallback {
      void onFinish();
   }

   private class PrintBitmapAdapter extends PrintDocumentAdapter {
      private PrintAttributes mAttributes;
      private final Bitmap mBitmap;
      private final PrintHelper.OnPrintFinishCallback mCallback;
      private final int mFittingMode;
      private final String mJobName;
      final PrintHelper this$0;

      PrintBitmapAdapter(PrintHelper var1, String var2, int var3, Bitmap var4, PrintHelper.OnPrintFinishCallback var5) {
         this.this$0 = var1;
         this.mJobName = var2;
         this.mFittingMode = var3;
         this.mBitmap = var4;
         this.mCallback = var5;
      }

      public void onFinish() {
         PrintHelper.OnPrintFinishCallback var1 = this.mCallback;
         if (var1 != null) {
            var1.onFinish();
         }
      }

      public void onLayout(PrintAttributes var1, PrintAttributes var2, CancellationSignal var3, LayoutResultCallback var4, Bundle var5) {
         this.mAttributes = var2;
         var4.onLayoutFinished(new android.print.PrintDocumentInfo.Builder(this.mJobName).setContentType(1).setPageCount(1).build(), var2.equals(var1) ^ true);
      }

      public void onWrite(PageRange[] var1, ParcelFileDescriptor var2, CancellationSignal var3, WriteResultCallback var4) {
         this.this$0.writeBitmap(this.mAttributes, this.mFittingMode, this.mBitmap, var2, var3, var4);
      }
   }

   private class PrintUriAdapter extends PrintDocumentAdapter {
      PrintAttributes mAttributes;
      Bitmap mBitmap;
      final PrintHelper.OnPrintFinishCallback mCallback;
      final int mFittingMode;
      final Uri mImageFile;
      final String mJobName;
      AsyncTask<Uri, Boolean, Bitmap> mLoadBitmap;
      final PrintHelper this$0;

      PrintUriAdapter(PrintHelper var1, String var2, Uri var3, PrintHelper.OnPrintFinishCallback var4, int var5) {
         this.this$0 = var1;
         this.mJobName = var2;
         this.mImageFile = var3;
         this.mCallback = var4;
         this.mFittingMode = var5;
         this.mBitmap = null;
      }

      void cancelLoad() {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield androidx/print/PrintHelper$PrintUriAdapter.this$0 Landroidx/print/PrintHelper;
         // 04: getfield androidx/print/PrintHelper.mLock Ljava/lang/Object;
         // 07: astore 1
         // 08: aload 1
         // 09: monitorenter
         // 0a: aload 0
         // 0b: getfield androidx/print/PrintHelper$PrintUriAdapter.this$0 Landroidx/print/PrintHelper;
         // 0e: getfield androidx/print/PrintHelper.mDecodeOptions Landroid/graphics/BitmapFactory$Options;
         // 11: ifnull 2e
         // 14: getstatic android/os/Build$VERSION.SDK_INT I
         // 17: bipush 24
         // 19: if_icmpge 26
         // 1c: aload 0
         // 1d: getfield androidx/print/PrintHelper$PrintUriAdapter.this$0 Landroidx/print/PrintHelper;
         // 20: getfield androidx/print/PrintHelper.mDecodeOptions Landroid/graphics/BitmapFactory$Options;
         // 23: invokevirtual android/graphics/BitmapFactory$Options.requestCancelDecode ()V
         // 26: aload 0
         // 27: getfield androidx/print/PrintHelper$PrintUriAdapter.this$0 Landroidx/print/PrintHelper;
         // 2a: aconst_null
         // 2b: putfield androidx/print/PrintHelper.mDecodeOptions Landroid/graphics/BitmapFactory$Options;
         // 2e: aload 1
         // 2f: monitorexit
         // 30: return
         // 31: astore 2
         // 32: aload 1
         // 33: monitorexit
         // 34: aload 2
         // 35: athrow
      }

      public void onFinish() {
         super.onFinish();
         this.cancelLoad();
         AsyncTask var1 = this.mLoadBitmap;
         if (var1 != null) {
            var1.cancel(true);
         }

         PrintHelper.OnPrintFinishCallback var2 = this.mCallback;
         if (var2 != null) {
            var2.onFinish();
         }

         Bitmap var3 = this.mBitmap;
         if (var3 != null) {
            var3.recycle();
            this.mBitmap = null;
         }
      }

      public void onLayout(PrintAttributes param1, PrintAttributes param2, CancellationSignal param3, LayoutResultCallback param4, Bundle param5) {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: monitorenter
         // 02: aload 0
         // 03: aload 2
         // 04: putfield androidx/print/PrintHelper$PrintUriAdapter.mAttributes Landroid/print/PrintAttributes;
         // 07: aload 0
         // 08: monitorexit
         // 09: aload 3
         // 0a: invokevirtual android/os/CancellationSignal.isCanceled ()Z
         // 0d: ifeq 16
         // 10: aload 4
         // 12: invokevirtual android/print/PrintDocumentAdapter$LayoutResultCallback.onLayoutCancelled ()V
         // 15: return
         // 16: aload 0
         // 17: getfield androidx/print/PrintHelper$PrintUriAdapter.mBitmap Landroid/graphics/Bitmap;
         // 1a: ifnull 40
         // 1d: aload 4
         // 1f: new android/print/PrintDocumentInfo$Builder
         // 22: dup
         // 23: aload 0
         // 24: getfield androidx/print/PrintHelper$PrintUriAdapter.mJobName Ljava/lang/String;
         // 27: invokespecial android/print/PrintDocumentInfo$Builder.<init> (Ljava/lang/String;)V
         // 2a: bipush 1
         // 2b: invokevirtual android/print/PrintDocumentInfo$Builder.setContentType (I)Landroid/print/PrintDocumentInfo$Builder;
         // 2e: bipush 1
         // 2f: invokevirtual android/print/PrintDocumentInfo$Builder.setPageCount (I)Landroid/print/PrintDocumentInfo$Builder;
         // 32: invokevirtual android/print/PrintDocumentInfo$Builder.build ()Landroid/print/PrintDocumentInfo;
         // 35: aload 2
         // 36: aload 1
         // 37: invokevirtual android/print/PrintAttributes.equals (Ljava/lang/Object;)Z
         // 3a: bipush 1
         // 3b: ixor
         // 3c: invokevirtual android/print/PrintDocumentAdapter$LayoutResultCallback.onLayoutFinished (Landroid/print/PrintDocumentInfo;Z)V
         // 3f: return
         // 40: aload 0
         // 41: new androidx/print/PrintHelper$PrintUriAdapter$1
         // 44: dup
         // 45: aload 0
         // 46: aload 3
         // 47: aload 2
         // 48: aload 1
         // 49: aload 4
         // 4b: invokespecial androidx/print/PrintHelper$PrintUriAdapter$1.<init> (Landroidx/print/PrintHelper$PrintUriAdapter;Landroid/os/CancellationSignal;Landroid/print/PrintAttributes;Landroid/print/PrintAttributes;Landroid/print/PrintDocumentAdapter$LayoutResultCallback;)V
         // 4e: bipush 0
         // 4f: anewarray 132
         // 52: invokevirtual androidx/print/PrintHelper$PrintUriAdapter$1.execute ([Ljava/lang/Object;)Landroid/os/AsyncTask;
         // 55: putfield androidx/print/PrintHelper$PrintUriAdapter.mLoadBitmap Landroid/os/AsyncTask;
         // 58: return
         // 59: astore 1
         // 5a: aload 0
         // 5b: monitorexit
         // 5c: aload 1
         // 5d: athrow
      }

      public void onWrite(PageRange[] var1, ParcelFileDescriptor var2, CancellationSignal var3, WriteResultCallback var4) {
         this.this$0.writeBitmap(this.mAttributes, this.mFittingMode, this.mBitmap, var2, var3, var4);
      }
   }
}
