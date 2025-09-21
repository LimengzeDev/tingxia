package com.umeng.commonsdk.vchannel;

import android.content.Context;
import com.umeng.commonsdk.service.UMGlobalContext;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

public class b {
   private String a = "_$unknown";
   private String b;
   private long c = 0L;
   private long d = 0L;
   private String e = com.umeng.commonsdk.vchannel.a.j;
   private Map<String, Object> f;

   public b(Context var1) {
      this.b = UMGlobalContext.getInstance(var1).getProcessName(var1);
      this.f = null;
   }

   public String a() {
      return this.a;
   }

   public void a(long var1) {
      this.c = var1;
   }

   public void a(String var1) {
      this.a = var1;
   }

   public void a(Map<String, Object> var1) {
      this.f = var1;
   }

   public long b() {
      return this.c;
   }

   public Map<String, Object> c() {
      return this.f;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public JSONObject d() {
      JSONObject var1;
      Map var2;
      try {
         var1 = new JSONObject();
         var1.put("id", this.a);
         var1.put("pn", this.b);
         var1.put("ds", this.d);
         var1.put("ts", this.c);
         var2 = this.f;
      } catch (Throwable var23) {
         boolean var10001 = false;
         return null;
      }

      label128:
      if (var2 != null) {
         Iterator var3;
         try {
            if (var2.size() <= 0) {
               break label128;
            }

            var3 = this.f.keySet().iterator();
         } catch (Throwable var22) {
            boolean var29 = false;
            return null;
         }

         while (true) {
            try {
               if (!var3.hasNext()) {
                  break;
               }

               String var26 = (String)var3.next();
               var1.put(var26, this.f.get(var26));
            } catch (Throwable var21) {
               boolean var30 = false;
               return null;
            }
         }
      }

      try {
         JSONArray var27 = new JSONArray();
         var27.put(var1);
         var1 = new JSONObject();
         var1.put(this.e, var27);
         JSONArray var28 = new JSONArray();
         var28.put(var1);
         var1 = new JSONObject();
         var1.put("ekv", var28);
         return var1;
      } catch (Throwable var20) {
         boolean var31 = false;
         return null;
      }
   }

   @Override
   public String toString() {
      StringBuilder var2 = new StringBuilder("[");
      StringBuilder var1 = new StringBuilder();
      var1.append("id:");
      var1.append(this.a);
      var1.append(",");
      var2.append(var1.toString());
      var1 = new StringBuilder();
      var1.append("pn:");
      var1.append(this.b);
      var1.append(",");
      var2.append(var1.toString());
      var1 = new StringBuilder();
      var1.append("ts:");
      var1.append(this.c);
      var1.append(",");
      var2.append(var1.toString());
      Map var8 = this.f;
      if (var8 != null && var8.size() > 0) {
         for (String var9 : this.f.keySet()) {
            Object var5 = this.f.get(var9);
            String var10;
            if (var5 == null) {
               StringBuilder var4 = new StringBuilder();
               var4.append(var9);
               var4.append(": null,");
               var10 = var4.toString();
            } else {
               StringBuilder var12 = new StringBuilder();
               var12.append(var9);
               var12.append(": ");
               var12.append(var5.toString());
               var12.append(",");
               var10 = var12.toString();
            }

            var2.append(var10);
         }
      }

      var1 = new StringBuilder();
      var1.append("ds:");
      var1.append(this.d);
      var1.append("]");
      var2.append(var1.toString());
      return var2.toString();
   }
}
