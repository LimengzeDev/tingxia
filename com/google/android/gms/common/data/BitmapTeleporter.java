package com.google.android.gms.common.data;

import android.graphics.Bitmap;
import android.graphics.Bitmap.Config;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.ParcelFileDescriptor.AutoCloseInputStream;
import android.os.Parcelable.Creator;
import android.util.Log;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Objects;

public class BitmapTeleporter extends AbstractSafeParcelable implements ReflectedParcelable {
   public static final Creator<BitmapTeleporter> CREATOR = new zaa();
   final int zaa;
   ParcelFileDescriptor zab;
   final int zac;
   private Bitmap zad;
   private boolean zae;
   private File zaf;

   BitmapTeleporter(int var1, ParcelFileDescriptor var2, int var3) {
      this.zaa = var1;
      this.zab = var2;
      this.zac = var3;
      this.zad = null;
      this.zae = false;
   }

   public BitmapTeleporter(Bitmap var1) {
      this.zaa = 1;
      this.zab = null;
      this.zac = 0;
      this.zad = var1;
      this.zae = true;
   }

   private static final void zaa(Closeable var0) {
      try {
         var0.close();
      } catch (IOException var1) {
         Log.w("BitmapTeleporter", "Could not close stream", var1);
      }
   }

   public Bitmap get() {
      if (!this.zae) {
         DataInputStream var3 = new DataInputStream(new AutoCloseInputStream(Preconditions.checkNotNull(this.zab)));

         int var1;
         int var2;
         Config var4;
         byte[] var12;
         try {
            var12 = new byte[var3.readInt()];
            var2 = var3.readInt();
            var1 = var3.readInt();
            var4 = Config.valueOf(var3.readUTF());
            var3.read(var12);
         } catch (IOException var8) {
            IllegalStateException var5 = new IllegalStateException("Could not read from parcel file descriptor", var8);
            throw var5;
         } finally {
            zaa(var3);
         }

         ByteBuffer var10 = ByteBuffer.wrap(var12);
         Bitmap var11 = Bitmap.createBitmap(var2, var1, var4);
         var11.copyPixelsFromBuffer(var10);
         this.zad = var11;
         this.zae = true;
      }

      return this.zad;
   }

   public void release() {
      if (!this.zae) {
         try {
            Preconditions.checkNotNull(this.zab).close();
            return;
         } catch (IOException var2) {
            Log.w("BitmapTeleporter", "Could not close PFD", var2);
         }
      }
   }

   public void setTempDir(File var1) {
      Objects.requireNonNull(var1, "Cannot set null temp directory");
      this.zaf = var1;
   }

   public final void writeToParcel(Parcel var1, int var2) {
      if (this.zab == null) {
         Bitmap var4 = Preconditions.checkNotNull(this.zad);
         ByteBuffer var5 = ByteBuffer.allocate(var4.getRowBytes() * var4.getHeight());
         var4.copyPixelsToBuffer(var5);
         byte[] var6 = var5.array();
         File var17 = this.zaf;
         if (var17 == null) {
            throw new IllegalStateException("setTempDir() must be called before writing this object to a parcel");
         }

         File var7;
         try {
            var7 = File.createTempFile("teleporter", ".tmp", var17);
         } catch (IOException var15) {
            throw new IllegalStateException("Could not create temporary file", var15);
         }

         try {
            var18 = new FileOutputStream(var7);
            this.zab = ParcelFileDescriptor.open(var7, 268435456);
         } catch (FileNotFoundException var14) {
            throw new IllegalStateException("Temporary file is somehow already deleted");
         }

         var7.delete();
         DataOutputStream var19 = new DataOutputStream(new BufferedOutputStream(var18));

         try {
            var19.writeInt(var6.length);
            var19.writeInt(var4.getWidth());
            var19.writeInt(var4.getHeight());
            var19.writeUTF(var4.getConfig().toString());
            var19.write(var6);
         } catch (IOException var12) {
            IllegalStateException var16 = new IllegalStateException("Could not write into unlinked file", var12);
            throw var16;
         } finally {
            zaa(var19);
         }
      }

      int var3 = SafeParcelWriter.beginObjectHeader(var1);
      SafeParcelWriter.writeInt(var1, 1, this.zaa);
      SafeParcelWriter.writeParcelable(var1, 2, this.zab, var2 | 1, false);
      SafeParcelWriter.writeInt(var1, 3, this.zac);
      SafeParcelWriter.finishObjectHeader(var1, var3);
      this.zab = null;
   }
}
