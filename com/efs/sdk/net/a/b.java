package com.efs.sdk.net.a;

import java.io.Serializable;

public final class b implements Serializable {
   String a;
   long b;
   public String c;
   public String d;
   public String e;
   public long f;
   public int g;
   public String h;
   public long i;

   @Override
   public final String toString() {
      StringBuilder var1 = new StringBuilder("OkHttpInterceptorModle{mRequestId='");
      var1.append(this.a);
      var1.append('\'');
      var1.append(", mUrl='");
      var1.append(this.d);
      var1.append('\'');
      var1.append(", mMethod='");
      var1.append(this.e);
      var1.append('\'');
      var1.append(", mStatus=");
      var1.append(this.g);
      var1.append(", mContentType='");
      var1.append(this.h);
      var1.append('\'');
      var1.append(", mCreateTime=");
      var1.append(this.b);
      var1.append(", mCURL='");
      var1.append(this.c);
      var1.append('\'');
      var1.append('}');
      return var1.toString();
   }
}
