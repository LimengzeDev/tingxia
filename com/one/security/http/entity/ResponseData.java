package com.one.security.http.entity;

import java.util.HashMap;

public class ResponseData {
   public static int ERROR_CODE;
   private int code;
   private HashMap<String, String> header;
   private String msg;
   private String src;

   public ResponseData() {
      this.code = ERROR_CODE;
      this.msg = "";
      this.header = new HashMap<>();
      this.src = "";
   }

   public ResponseData(int var1, String var2, HashMap<String, String> var3, String var4) {
      this.code = ERROR_CODE;
      this.msg = "";
      this.header = new HashMap<>();
      this.src = "";
      this.code = var1;
      this.msg = var2;
      this.header = var3;
      this.src = var4;
   }

   public int getCode() {
      return this.code;
   }

   public HashMap<String, String> getHeader() {
      return this.header;
   }

   public String getMsg() {
      return this.msg;
   }

   public String getSrc() {
      return this.src;
   }

   public void setCode(int var1) {
      this.code = var1;
   }

   public void setHeader(HashMap<String, String> var1) {
      this.header = var1;
   }

   public void setMsg(String var1) {
      this.msg = var1;
   }

   public void setSrc(String var1) {
      this.src = var1;
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("ResponseData{code=");
      var1.append(this.code);
      var1.append(", msg='");
      var1.append(this.msg);
      var1.append('\'');
      var1.append(", header=");
      var1.append(this.header);
      var1.append(", src='");
      var1.append(this.src);
      var1.append('\'');
      var1.append('}');
      return var1.toString();
   }
}
