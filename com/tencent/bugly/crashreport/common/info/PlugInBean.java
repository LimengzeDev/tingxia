package com.tencent.bugly.crashreport.common.info;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable.Creator;

public class PlugInBean implements Parcelable {
   public static final Creator<PlugInBean> CREATOR = new Creator<PlugInBean>() {
   };
   public final String a;
   public final String b;
   public final String c;

   public PlugInBean(Parcel var1) {
      this.a = var1.readString();
      this.b = var1.readString();
      this.c = var1.readString();
   }

   public PlugInBean(String var1, String var2, String var3) {
      this.a = var1;
      this.b = var2;
      this.c = var3;
   }

   public int describeContents() {
      return 0;
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder("plid:");
      var1.append(this.a);
      var1.append(" plV:");
      var1.append(this.b);
      var1.append(" plUUID:");
      var1.append(this.c);
      return var1.toString();
   }

   public void writeToParcel(Parcel var1, int var2) {
      var1.writeString(this.a);
      var1.writeString(this.b);
      var1.writeString(this.c);
   }
}
