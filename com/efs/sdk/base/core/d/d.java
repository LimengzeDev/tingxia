package com.efs.sdk.base.core.d;

public class d<T> {
   public int code;
   public String data;
   public T extra;
   public boolean succ = false;

   public d() {
      this.code = -1;
      this.data = "";
   }
}
