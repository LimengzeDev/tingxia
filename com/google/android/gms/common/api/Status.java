package com.google.android.gms.common.api;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.IntentSender.SendIntentException;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;

public final class Status extends AbstractSafeParcelable implements Result, ReflectedParcelable {
   public static final Creator<Status> CREATOR = new zzb();
   public static final Status RESULT_CANCELED = new Status(16);
   public static final Status RESULT_DEAD_CLIENT = new Status(18);
   public static final Status RESULT_INTERNAL_ERROR = new Status(8);
   public static final Status RESULT_INTERRUPTED = new Status(14);
   public static final Status RESULT_SUCCESS = new Status(0);
   public static final Status RESULT_TIMEOUT = new Status(15);
   public static final Status zza = new Status(17);
   final int zzb;
   private final int zzc;
   private final String zzd;
   private final PendingIntent zze;
   private final ConnectionResult zzf;

   public Status(int var1) {
      this(var1, null);
   }

   Status(int var1, int var2, String var3, PendingIntent var4) {
      this(var1, var2, var3, var4, null);
   }

   Status(int var1, int var2, String var3, PendingIntent var4, ConnectionResult var5) {
      this.zzb = var1;
      this.zzc = var2;
      this.zzd = var3;
      this.zze = var4;
      this.zzf = var5;
   }

   public Status(int var1, String var2) {
      this(1, var1, var2, null);
   }

   public Status(int var1, String var2, PendingIntent var3) {
      this(1, var1, var2, var3);
   }

   public Status(ConnectionResult var1, String var2) {
      this(var1, var2, 17);
   }

   @Deprecated
   public Status(ConnectionResult var1, String var2, int var3) {
      this(1, var3, var2, var1.getResolution(), var1);
   }

   @Override
   public boolean equals(Object var1) {
      if (!(var1 instanceof Status)) {
         return false;
      } else {
         var1 = var1;
         return this.zzb == var1.zzb
            && this.zzc == var1.zzc
            && Objects.equal(this.zzd, var1.zzd)
            && Objects.equal(this.zze, var1.zze)
            && Objects.equal(this.zzf, var1.zzf);
      }
   }

   public ConnectionResult getConnectionResult() {
      return this.zzf;
   }

   public PendingIntent getResolution() {
      return this.zze;
   }

   @Override
   public Status getStatus() {
      return this;
   }

   public int getStatusCode() {
      return this.zzc;
   }

   public String getStatusMessage() {
      return this.zzd;
   }

   public boolean hasResolution() {
      return this.zze != null;
   }

   @Override
   public int hashCode() {
      return Objects.hashCode(this.zzb, this.zzc, this.zzd, this.zze, this.zzf);
   }

   public boolean isCanceled() {
      return this.zzc == 16;
   }

   public boolean isInterrupted() {
      return this.zzc == 14;
   }

   public boolean isSuccess() {
      return this.zzc <= 0;
   }

   public void startResolutionForResult(Activity var1, int var2) throws SendIntentException {
      if (this.hasResolution()) {
         PendingIntent var3 = this.zze;
         Preconditions.checkNotNull(var3);
         var1.startIntentSenderForResult(var3.getIntentSender(), var2, null, 0, 0, 0);
      }
   }

   @Override
   public String toString() {
      Objects.ToStringHelper var1 = Objects.toStringHelper(this);
      var1.add("statusCode", this.zza());
      var1.add("resolution", this.zze);
      return var1.toString();
   }

   public void writeToParcel(Parcel var1, int var2) {
      int var3 = SafeParcelWriter.beginObjectHeader(var1);
      SafeParcelWriter.writeInt(var1, 1, this.getStatusCode());
      SafeParcelWriter.writeString(var1, 2, this.getStatusMessage(), false);
      SafeParcelWriter.writeParcelable(var1, 3, this.zze, var2, false);
      SafeParcelWriter.writeParcelable(var1, 4, this.getConnectionResult(), var2, false);
      SafeParcelWriter.writeInt(var1, 1000, this.zzb);
      SafeParcelWriter.finishObjectHeader(var1, var3);
   }

   public final String zza() {
      String var1 = this.zzd;
      return var1 != null ? var1 : CommonStatusCodes.getStatusCodeString(this.zzc);
   }
}
