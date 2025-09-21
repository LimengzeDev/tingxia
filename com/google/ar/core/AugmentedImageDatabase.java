package com.google.ar.core;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.channels.Channels;

public class AugmentedImageDatabase {
   long nativeHandle;
   private final long nativeSymbolTableHandle;
   private final Session session;

   public AugmentedImageDatabase(Session var1) {
      this(var1, nativeCreate(var1.nativeWrapperHandle));
   }

   AugmentedImageDatabase(Session var1, long var2) {
      this.session = var1;
      this.nativeHandle = var2;
      this.nativeSymbolTableHandle = var1.nativeSymbolTableHandle;
   }

   static ByteBuffer convertBitmapToGrayscaleDirectBuffer(Bitmap var0) {
      ColorMatrix var3 = new ColorMatrix();
      var3.setSaturation(0.0F);
      ColorMatrixColorFilter var5 = new ColorMatrixColorFilter(var3);
      Paint var4 = new Paint();
      var4.setColorFilter(var5);
      Bitmap var6 = Bitmap.createBitmap(var0.getWidth(), var0.getHeight(), android.graphics.Bitmap.Config.ARGB_8888);
      new Canvas(var6).drawBitmap(var0, 0.0F, 0.0F, var4);
      ByteBuffer var7 = ByteBuffer.allocateDirect(var0.getWidth() * var0.getHeight());

      for (int var1 = 0; var1 < var0.getHeight(); var1++) {
         for (int var2 = 0; var2 < var0.getWidth(); var2++) {
            var7.put(var0.getWidth() * var1 + var2, (byte)Color.red(var6.getPixel(var2, var1)));
         }
      }

      return var7;
   }

   public static AugmentedImageDatabase deserialize(Session var0, InputStream var1) throws IOException {
      ByteBuffer var2 = loadDirectByteBuffer(var1);
      return new AugmentedImageDatabase(var0, nativeDeserialize(var0.nativeWrapperHandle, var2));
   }

   private static ByteBuffer loadDirectByteBuffer(InputStream var0) throws IOException {
      ByteArrayOutputStream var3 = new ByteArrayOutputStream(Math.max(32, var0.available()));
      byte[] var2 = new byte[8192];

      while (true) {
         int var1 = var0.read(var2);
         if (var1 == -1) {
            var2 = var3.toByteArray();
            ByteBuffer var4 = ByteBuffer.allocateDirect(var2.length);
            var4.put(var2);
            return var4;
         }

         var3.write(var2, 0, var1);
      }
   }

   private native int nativeAddImage(long var1, long var3, String var5, ByteBuffer var6, int var7, int var8, int var9);

   private native int nativeAddImageWithPhysicalSize(long var1, long var3, String var5, ByteBuffer var6, int var7, int var8, int var9, float var10);

   private static native long nativeCreate(long var0);

   private static native long nativeDeserialize(long var0, ByteBuffer var2);

   private native int nativeGetNumImages(long var1, long var3);

   private native void nativeReleaseDatabase(long var1, long var3);

   private native ByteBuffer nativeSerialize(long var1, long var3);

   public int addImage(String var1, Bitmap var2) {
      ByteBuffer var4 = convertBitmapToGrayscaleDirectBuffer(var2);
      int var3 = var2.getWidth();
      return this.nativeAddImage(this.session.nativeWrapperHandle, this.nativeHandle, var1, var4, var2.getWidth(), var2.getHeight(), var3);
   }

   public int addImage(String var1, Bitmap var2, float var3) {
      ByteBuffer var5 = convertBitmapToGrayscaleDirectBuffer(var2);
      int var4 = var2.getWidth();
      return this.nativeAddImageWithPhysicalSize(this.session.nativeWrapperHandle, this.nativeHandle, var1, var5, var2.getWidth(), var2.getHeight(), var4, var3);
   }

   @Override
   protected void finalize() throws Throwable {
      long var1 = this.nativeHandle;
      if (var1 != 0L) {
         this.nativeReleaseDatabase(this.nativeSymbolTableHandle, var1);
      }

      super.finalize();
   }

   public int getNumImages() {
      return this.nativeGetNumImages(this.session.nativeWrapperHandle, this.nativeHandle);
   }

   public void serialize(OutputStream var1) throws IOException {
      ByteBuffer var2 = this.nativeSerialize(this.session.nativeWrapperHandle, this.nativeHandle);
      Channels.newChannel(var1).write(var2);
   }
}
