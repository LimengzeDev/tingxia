package com.efs.sdk.pa;

public final class b {
   public String a;
   public String b;
   public String c;
   public long d;
   public long e;

   @Override
   public final String toString() {
      StringBuilder var1 = new StringBuilder("MsgID=");
      var1.append(this.a);
      var1.append(",Target=");
      var1.append(this.b);
      var1.append(",Callback=");
      var1.append(this.c);
      var1.append(",ConsumeRealTime=");
      var1.append(this.d);
      var1.append(",ConsumeCPUTime=");
      var1.append(this.e);
      return var1.toString();
   }
}
