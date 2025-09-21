package androidx.versionedparcelable;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcelable;
import androidx.collection.ArrayMap;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.reflect.Method;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.Set;

class VersionedParcelStream extends VersionedParcel {
   private static final int TYPE_BOOLEAN = 5;
   private static final int TYPE_BOOLEAN_ARRAY = 6;
   private static final int TYPE_DOUBLE = 7;
   private static final int TYPE_DOUBLE_ARRAY = 8;
   private static final int TYPE_FLOAT = 13;
   private static final int TYPE_FLOAT_ARRAY = 14;
   private static final int TYPE_INT = 9;
   private static final int TYPE_INT_ARRAY = 10;
   private static final int TYPE_LONG = 11;
   private static final int TYPE_LONG_ARRAY = 12;
   private static final int TYPE_NULL = 0;
   private static final int TYPE_STRING = 3;
   private static final int TYPE_STRING_ARRAY = 4;
   private static final int TYPE_SUB_BUNDLE = 1;
   private static final int TYPE_SUB_PERSISTABLE_BUNDLE = 2;
   private static final Charset UTF_16 = Charset.forName("UTF-16");
   int mCount = 0;
   private DataInputStream mCurrentInput;
   private DataOutputStream mCurrentOutput;
   private VersionedParcelStream.FieldBuffer mFieldBuffer;
   private int mFieldId = -1;
   int mFieldSize = -1;
   private boolean mIgnoreParcelables;
   private final DataInputStream mMasterInput;
   private final DataOutputStream mMasterOutput;

   public VersionedParcelStream(InputStream var1, OutputStream var2) {
      this(var1, var2, new ArrayMap<>(), new ArrayMap<>(), new ArrayMap<>());
   }

   private VersionedParcelStream(
      InputStream var1, OutputStream var2, ArrayMap<String, Method> var3, ArrayMap<String, Method> var4, ArrayMap<String, Class> var5
   ) {
      super(var3, var4, var5);
      DataOutputStream var7 = null;
      DataInputStream var6;
      if (var1 != null) {
         var6 = new DataInputStream(new FilterInputStream(this, var1) {
            final VersionedParcelStream this$0;

            {
               this.this$0 = var1;
            }

            @Override
            public int read() throws IOException {
               if (this.this$0.mFieldSize != -1 && this.this$0.mCount >= this.this$0.mFieldSize) {
                  throw new IOException();
               } else {
                  int var1 = super.read();
                  VersionedParcelStream var2 = this.this$0;
                  var2.mCount++;
                  return var1;
               }
            }

            @Override
            public int read(byte[] var1, int var2, int var3) throws IOException {
               if (this.this$0.mFieldSize != -1 && this.this$0.mCount >= this.this$0.mFieldSize) {
                  throw new IOException();
               } else {
                  var2 = super.read(var1, var2, var3);
                  if (var2 > 0) {
                     VersionedParcelStream var4 = this.this$0;
                     var4.mCount += var2;
                  }

                  return var2;
               }
            }

            @Override
            public long skip(long var1) throws IOException {
               if (this.this$0.mFieldSize != -1 && this.this$0.mCount >= this.this$0.mFieldSize) {
                  throw new IOException();
               } else {
                  var1 = super.skip(var1);
                  if (var1 > 0L) {
                     VersionedParcelStream var3 = this.this$0;
                     var3.mCount += (int)var1;
                  }

                  return var1;
               }
            }
         });
      } else {
         var6 = null;
      }

      this.mMasterInput = var6;
      if (var2 != null) {
         var7 = new DataOutputStream(var2);
      }

      this.mMasterOutput = var7;
      this.mCurrentInput = var6;
      this.mCurrentOutput = var7;
   }

   private void readObject(int var1, String var2, Bundle var3) {
      switch (var1) {
         case 0:
            var3.putParcelable(var2, null);
            break;
         case 1:
            var3.putBundle(var2, this.readBundle());
            break;
         case 2:
            var3.putBundle(var2, this.readBundle());
            break;
         case 3:
            var3.putString(var2, this.readString());
            break;
         case 4:
            var3.putStringArray(var2, this.readArray(new String[0]));
            break;
         case 5:
            var3.putBoolean(var2, this.readBoolean());
            break;
         case 6:
            var3.putBooleanArray(var2, this.readBooleanArray());
            break;
         case 7:
            var3.putDouble(var2, this.readDouble());
            break;
         case 8:
            var3.putDoubleArray(var2, this.readDoubleArray());
            break;
         case 9:
            var3.putInt(var2, this.readInt());
            break;
         case 10:
            var3.putIntArray(var2, this.readIntArray());
            break;
         case 11:
            var3.putLong(var2, this.readLong());
            break;
         case 12:
            var3.putLongArray(var2, this.readLongArray());
            break;
         case 13:
            var3.putFloat(var2, this.readFloat());
            break;
         case 14:
            var3.putFloatArray(var2, this.readFloatArray());
            break;
         default:
            StringBuilder var4 = new StringBuilder();
            var4.append("Unknown type ");
            var4.append(var1);
            throw new RuntimeException(var4.toString());
      }
   }

   private void writeObject(Object var1) {
      if (var1 == null) {
         this.writeInt(0);
      } else if (var1 instanceof Bundle) {
         this.writeInt(1);
         this.writeBundle((Bundle)var1);
      } else if (var1 instanceof String) {
         this.writeInt(3);
         this.writeString((String)var1);
      } else if (var1 instanceof String[]) {
         this.writeInt(4);
         this.writeArray((String[])var1);
      } else if (var1 instanceof Boolean) {
         this.writeInt(5);
         this.writeBoolean((Boolean)var1);
      } else if (var1 instanceof boolean[]) {
         this.writeInt(6);
         this.writeBooleanArray((boolean[])var1);
      } else if (var1 instanceof Double) {
         this.writeInt(7);
         this.writeDouble((Double)var1);
      } else if (var1 instanceof double[]) {
         this.writeInt(8);
         this.writeDoubleArray((double[])var1);
      } else if (var1 instanceof Integer) {
         this.writeInt(9);
         this.writeInt((Integer)var1);
      } else if (var1 instanceof int[]) {
         this.writeInt(10);
         this.writeIntArray((int[])var1);
      } else if (var1 instanceof Long) {
         this.writeInt(11);
         this.writeLong((Long)var1);
      } else if (var1 instanceof long[]) {
         this.writeInt(12);
         this.writeLongArray((long[])var1);
      } else if (var1 instanceof Float) {
         this.writeInt(13);
         this.writeFloat((Float)var1);
      } else {
         if (!(var1 instanceof float[])) {
            StringBuilder var2 = new StringBuilder();
            var2.append("Unsupported type ");
            var2.append(var1.getClass());
            throw new IllegalArgumentException(var2.toString());
         }

         this.writeInt(14);
         this.writeFloatArray((float[])var1);
      }
   }

   @Override
   public void closeField() {
      VersionedParcelStream.FieldBuffer var1 = this.mFieldBuffer;
      if (var1 != null) {
         try {
            if (var1.mOutput.size() != 0) {
               this.mFieldBuffer.flushField();
            }
         } catch (IOException var2) {
            throw new VersionedParcel.ParcelException(var2);
         }

         this.mFieldBuffer = null;
      }
   }

   @Override
   protected VersionedParcel createSubParcel() {
      return new VersionedParcelStream(this.mCurrentInput, this.mCurrentOutput, this.mReadCache, this.mWriteCache, this.mParcelizerCache);
   }

   @Override
   public boolean isStream() {
      return true;
   }

   @Override
   public boolean readBoolean() {
      try {
         return this.mCurrentInput.readBoolean();
      } catch (IOException var3) {
         throw new VersionedParcel.ParcelException(var3);
      }
   }

   @Override
   public Bundle readBundle() {
      int var2 = this.readInt();
      if (var2 < 0) {
         return null;
      } else {
         Bundle var3 = new Bundle();

         for (int var1 = 0; var1 < var2; var1++) {
            String var4 = this.readString();
            this.readObject(this.readInt(), var4, var3);
         }

         return var3;
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   @Override
   public byte[] readByteArray() {
      IOException var10000;
      label23: {
         int var1;
         try {
            var1 = this.mCurrentInput.readInt();
         } catch (IOException var4) {
            var10000 = var4;
            boolean var10001 = false;
            break label23;
         }

         if (var1 <= 0) {
            return null;
         }

         try {
            byte[] var5 = new byte[var1];
            this.mCurrentInput.readFully(var5);
            return var5;
         } catch (IOException var3) {
            var10000 = var3;
            boolean var6 = false;
         }
      }

      IOException var2 = var10000;
      throw new VersionedParcel.ParcelException(var2);
   }

   @Override
   protected CharSequence readCharSequence() {
      return null;
   }

   @Override
   public double readDouble() {
      try {
         return this.mCurrentInput.readDouble();
      } catch (IOException var4) {
         throw new VersionedParcel.ParcelException(var4);
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   @Override
   public boolean readField(int var1) {
      while (true) {
         int var2;
         try {
            var2 = this.mFieldId;
         } catch (IOException var11) {
            boolean var10001 = false;
            break;
         }

         if (var2 == var1) {
            return true;
         }

         try {
            if (String.valueOf(var2).compareTo(String.valueOf(var1)) > 0) {
               return false;
            }
         } catch (IOException var12) {
            boolean var16 = false;
            break;
         }

         int var3;
         try {
            var2 = this.mCount;
            var3 = this.mFieldSize;
         } catch (IOException var10) {
            boolean var17 = false;
            break;
         }

         if (var2 < var3) {
            try {
               this.mMasterInput.skip((long)(var3 - var2));
            } catch (IOException var9) {
               boolean var18 = false;
               break;
            }
         }

         int var4;
         try {
            this.mFieldSize = -1;
            var4 = this.mMasterInput.readInt();
            this.mCount = 0;
         } catch (IOException var8) {
            boolean var19 = false;
            break;
         }

         var3 = var4 & 65535;
         var2 = var3;
         if (var3 == 65535) {
            try {
               var2 = this.mMasterInput.readInt();
            } catch (IOException var7) {
               boolean var20 = false;
               break;
            }
         }

         try {
            this.mFieldId = var4 >> 16 & 65535;
            this.mFieldSize = var2;
         } catch (IOException var6) {
            boolean var21 = false;
            break;
         }
      }

      return false;
   }

   @Override
   public float readFloat() {
      try {
         return this.mCurrentInput.readFloat();
      } catch (IOException var3) {
         throw new VersionedParcel.ParcelException(var3);
      }
   }

   @Override
   public int readInt() {
      try {
         return this.mCurrentInput.readInt();
      } catch (IOException var3) {
         throw new VersionedParcel.ParcelException(var3);
      }
   }

   @Override
   public long readLong() {
      try {
         return this.mCurrentInput.readLong();
      } catch (IOException var4) {
         throw new VersionedParcel.ParcelException(var4);
      }
   }

   @Override
   public <T extends Parcelable> T readParcelable() {
      return null;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   @Override
   public String readString() {
      IOException var10000;
      label23: {
         int var1;
         try {
            var1 = this.mCurrentInput.readInt();
         } catch (IOException var4) {
            var10000 = var4;
            boolean var10001 = false;
            break label23;
         }

         if (var1 <= 0) {
            return null;
         }

         try {
            byte[] var5 = new byte[var1];
            this.mCurrentInput.readFully(var5);
            return new String(var5, UTF_16);
         } catch (IOException var3) {
            var10000 = var3;
            boolean var6 = false;
         }
      }

      IOException var2 = var10000;
      throw new VersionedParcel.ParcelException(var2);
   }

   @Override
   public IBinder readStrongBinder() {
      return null;
   }

   @Override
   public void setOutputField(int var1) {
      this.closeField();
      VersionedParcelStream.FieldBuffer var2 = new VersionedParcelStream.FieldBuffer(var1, this.mMasterOutput);
      this.mFieldBuffer = var2;
      this.mCurrentOutput = var2.mDataStream;
   }

   @Override
   public void setSerializationFlags(boolean var1, boolean var2) {
      if (var1) {
         this.mIgnoreParcelables = var2;
      } else {
         throw new RuntimeException("Serialization of this object is not allowed");
      }
   }

   @Override
   public void writeBoolean(boolean var1) {
      try {
         this.mCurrentOutput.writeBoolean(var1);
      } catch (IOException var3) {
         throw new VersionedParcel.ParcelException(var3);
      }
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   @Override
   public void writeBundle(Bundle var1) {
      IOException var10000;
      label36: {
         if (var1 != null) {
            Iterator var9;
            try {
               Set var2 = var1.keySet();
               this.mCurrentOutput.writeInt(var2.size());
               var9 = var2.iterator();
            } catch (IOException var6) {
               var10000 = var6;
               boolean var10 = false;
               break label36;
            }

            while (true) {
               try {
                  if (!var9.hasNext()) {
                     break;
                  }

                  String var3 = (String)var9.next();
                  this.writeString(var3);
                  this.writeObject(var1.get(var3));
               } catch (IOException var7) {
                  var10000 = var7;
                  boolean var11 = false;
                  break label36;
               }
            }
         } else {
            try {
               this.mCurrentOutput.writeInt(-1);
            } catch (IOException var5) {
               var10000 = var5;
               boolean var10001 = false;
               break label36;
            }
         }

         try {
            return;
         } catch (IOException var4) {
            var10000 = var4;
            boolean var12 = false;
         }
      }

      IOException var8 = var10000;
      throw new VersionedParcel.ParcelException(var8);
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   @Override
   public void writeByteArray(byte[] var1) {
      IOException var10000;
      label22: {
         if (var1 != null) {
            try {
               this.mCurrentOutput.writeInt(var1.length);
               this.mCurrentOutput.write(var1);
            } catch (IOException var4) {
               var10000 = var4;
               boolean var10001 = false;
               break label22;
            }
         } else {
            try {
               this.mCurrentOutput.writeInt(-1);
            } catch (IOException var3) {
               var10000 = var3;
               boolean var6 = false;
               break label22;
            }
         }

         try {
            return;
         } catch (IOException var2) {
            var10000 = var2;
            boolean var7 = false;
         }
      }

      IOException var5 = var10000;
      throw new VersionedParcel.ParcelException(var5);
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   @Override
   public void writeByteArray(byte[] var1, int var2, int var3) {
      IOException var10000;
      label22: {
         if (var1 != null) {
            try {
               this.mCurrentOutput.writeInt(var3);
               this.mCurrentOutput.write(var1, var2, var3);
            } catch (IOException var6) {
               var10000 = var6;
               boolean var10001 = false;
               break label22;
            }
         } else {
            try {
               this.mCurrentOutput.writeInt(-1);
            } catch (IOException var5) {
               var10000 = var5;
               boolean var8 = false;
               break label22;
            }
         }

         try {
            return;
         } catch (IOException var4) {
            var10000 = var4;
            boolean var9 = false;
         }
      }

      IOException var7 = var10000;
      throw new VersionedParcel.ParcelException(var7);
   }

   @Override
   protected void writeCharSequence(CharSequence var1) {
      if (!this.mIgnoreParcelables) {
         throw new RuntimeException("CharSequence cannot be written to an OutputStream");
      }
   }

   @Override
   public void writeDouble(double var1) {
      try {
         this.mCurrentOutput.writeDouble(var1);
      } catch (IOException var4) {
         throw new VersionedParcel.ParcelException(var4);
      }
   }

   @Override
   public void writeFloat(float var1) {
      try {
         this.mCurrentOutput.writeFloat(var1);
      } catch (IOException var3) {
         throw new VersionedParcel.ParcelException(var3);
      }
   }

   @Override
   public void writeInt(int var1) {
      try {
         this.mCurrentOutput.writeInt(var1);
      } catch (IOException var3) {
         throw new VersionedParcel.ParcelException(var3);
      }
   }

   @Override
   public void writeLong(long var1) {
      try {
         this.mCurrentOutput.writeLong(var1);
      } catch (IOException var4) {
         throw new VersionedParcel.ParcelException(var4);
      }
   }

   @Override
   public void writeParcelable(Parcelable var1) {
      if (!this.mIgnoreParcelables) {
         throw new RuntimeException("Parcelables cannot be written to an OutputStream");
      }
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   @Override
   public void writeString(String var1) {
      IOException var10000;
      label22: {
         if (var1 != null) {
            try {
               byte[] var5 = var1.getBytes(UTF_16);
               this.mCurrentOutput.writeInt(var5.length);
               this.mCurrentOutput.write(var5);
            } catch (IOException var4) {
               var10000 = var4;
               boolean var10001 = false;
               break label22;
            }
         } else {
            try {
               this.mCurrentOutput.writeInt(-1);
            } catch (IOException var3) {
               var10000 = var3;
               boolean var7 = false;
               break label22;
            }
         }

         try {
            return;
         } catch (IOException var2) {
            var10000 = var2;
            boolean var8 = false;
         }
      }

      IOException var6 = var10000;
      throw new VersionedParcel.ParcelException(var6);
   }

   @Override
   public void writeStrongBinder(IBinder var1) {
      if (!this.mIgnoreParcelables) {
         throw new RuntimeException("Binders cannot be written to an OutputStream");
      }
   }

   @Override
   public void writeStrongInterface(IInterface var1) {
      if (!this.mIgnoreParcelables) {
         throw new RuntimeException("Binders cannot be written to an OutputStream");
      }
   }

   private static class FieldBuffer {
      final DataOutputStream mDataStream;
      private final int mFieldId;
      final ByteArrayOutputStream mOutput;
      private final DataOutputStream mTarget;

      FieldBuffer(int var1, DataOutputStream var2) {
         ByteArrayOutputStream var3 = new ByteArrayOutputStream();
         this.mOutput = var3;
         this.mDataStream = new DataOutputStream(var3);
         this.mFieldId = var1;
         this.mTarget = var2;
      }

      void flushField() throws IOException {
         this.mDataStream.flush();
         int var2 = this.mOutput.size();
         int var3 = this.mFieldId;
         int var1;
         if (var2 >= 65535) {
            var1 = 65535;
         } else {
            var1 = var2;
         }

         this.mTarget.writeInt(var3 << 16 | var1);
         if (var2 >= 65535) {
            this.mTarget.writeInt(var2);
         }

         this.mOutput.writeTo(this.mTarget);
      }
   }
}
