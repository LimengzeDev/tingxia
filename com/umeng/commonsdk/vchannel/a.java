package com.umeng.commonsdk.vchannel;

public class a {
   public static String a;
   public static String b;
   public static String c;
   public static final String d = "analytics";
   public static final String e = "ekv";
   public static final String f = "id";
   public static final String g = "ts";
   public static final String h = "ds";
   public static final String i = "pn";
   public static String j;

   static {
      long var0 = System.currentTimeMillis();
      StringBuilder var2 = new StringBuilder();
      var2.append("SUB");
      var2.append(var0);
      String var3 = var2.toString();
      var2 = new StringBuilder();
      var2.append(var3);
      StringBuilder var4 = new StringBuilder();
      var4.append("%0");
      var4.append(32 - var3.length());
      var4.append("d");
      var2.append(String.format(var4.toString(), 0));
      j = var2.toString();
   }
}
