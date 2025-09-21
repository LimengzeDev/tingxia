package android.support.v4.os;

import android.os.Bundle;
import android.os.Handler;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.os.Parcelable.Creator;

public class ResultReceiver implements Parcelable {
   public static final Creator<ResultReceiver> CREATOR = new Creator<ResultReceiver>() {
      public ResultReceiver createFromParcel(Parcel var1) {
         return new ResultReceiver(var1);
      }

      public ResultReceiver[] newArray(int var1) {
         return new ResultReceiver[var1];
      }
   };
   final Handler mHandler;
   final boolean mLocal;
   IResultReceiver mReceiver;

   public ResultReceiver(Handler var1) {
      this.mLocal = true;
      this.mHandler = var1;
   }

   ResultReceiver(Parcel var1) {
      this.mLocal = false;
      this.mHandler = null;
      this.mReceiver = IResultReceiver.Stub.asInterface(var1.readStrongBinder());
   }

   public int describeContents() {
      return 0;
   }

   protected void onReceiveResult(int var1, Bundle var2) {
   }

   public void send(int var1, Bundle var2) {
      if (this.mLocal) {
         Handler var5 = this.mHandler;
         if (var5 != null) {
            var5.post(new ResultReceiver.MyRunnable(this, var1, var2));
         } else {
            this.onReceiveResult(var1, var2);
         }
      } else {
         IResultReceiver var3 = this.mReceiver;
         if (var3 != null) {
            try {
               var3.send(var1, var2);
            } catch (RemoteException var4) {
            }
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void writeToParcel(Parcel var1, int var2) {
      synchronized (this){} // $VF: monitorenter 

      Throwable var10000;
      label96: {
         try {
            if (this.mReceiver == null) {
               ResultReceiver.MyResultReceiver var3 = new ResultReceiver.MyResultReceiver(this);
               this.mReceiver = var3;
            }
         } catch (Throwable var15) {
            var10000 = var15;
            boolean var10001 = false;
            break label96;
         }

         label93:
         try {
            var1.writeStrongBinder(this.mReceiver.asBinder());
            // $VF: monitorexit
            return;
         } catch (Throwable var14) {
            var10000 = var14;
            boolean var17 = false;
            break label93;
         }
      }

      while (true) {
         Throwable var16 = var10000;

         try {
            // $VF: monitorexit
            throw var16;
         } catch (Throwable var13) {
            var10000 = var13;
            boolean var18 = false;
            continue;
         }
      }
   }

   class MyResultReceiver extends IResultReceiver.Stub {
      final ResultReceiver this$0;

      MyResultReceiver(ResultReceiver var1) {
         this.this$0 = var1;
      }

      @Override
      public void send(int var1, Bundle var2) {
         if (this.this$0.mHandler != null) {
            this.this$0.mHandler.post(this.this$0.new MyRunnable(this.this$0, var1, var2));
         } else {
            this.this$0.onReceiveResult(var1, var2);
         }
      }
   }

   class MyRunnable implements Runnable {
      final int mResultCode;
      final Bundle mResultData;
      final ResultReceiver this$0;

      MyRunnable(ResultReceiver var1, int var2, Bundle var3) {
         this.this$0 = var1;
         this.mResultCode = var2;
         this.mResultData = var3;
      }

      @Override
      public void run() {
         this.this$0.onReceiveResult(this.mResultCode, this.mResultData);
      }
   }
}
