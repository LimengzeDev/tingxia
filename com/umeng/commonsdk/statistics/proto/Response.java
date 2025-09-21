package com.umeng.commonsdk.statistics.proto;

import com.umeng.analytics.pro.aq;
import com.umeng.analytics.pro.at;
import com.umeng.analytics.pro.az;
import com.umeng.analytics.pro.ba;
import com.umeng.analytics.pro.bf;
import com.umeng.analytics.pro.bg;
import com.umeng.analytics.pro.bk;
import com.umeng.analytics.pro.bm;
import com.umeng.analytics.pro.bn;
import com.umeng.analytics.pro.bs;
import com.umeng.analytics.pro.bt;
import com.umeng.analytics.pro.bv;
import com.umeng.analytics.pro.bx;
import com.umeng.analytics.pro.by;
import com.umeng.analytics.pro.ca;
import com.umeng.analytics.pro.cb;
import com.umeng.analytics.pro.cc;
import com.umeng.analytics.pro.cd;
import com.umeng.analytics.pro.ce;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.BitSet;
import java.util.Collections;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;

public class Response implements at<Response, Response.e>, Serializable, Cloneable {
   private static final bn IMPRINT_FIELD_DESC = new bn("imprint", (byte)12, (short)3);
   private static final bn MSG_FIELD_DESC = new bn("msg", (byte)11, (short)2);
   private static final bn RESP_CODE_FIELD_DESC = new bn("resp_code", (byte)8, (short)1);
   private static final bx STRUCT_DESC = new bx("Response");
   private static final int __RESP_CODE_ISSET_ID = 0;
   public static final Map<Response.e, bf> metaDataMap;
   private static final Map<Class<? extends ca>, cb> schemes;
   private static final long serialVersionUID = -4549277923241195391L;
   private byte __isset_bitfield = 0;
   public com.umeng.commonsdk.statistics.proto.d imprint;
   public String msg;
   private Response.e[] optionals = new Response.e[]{Response.e.b, Response.e.c};
   public int resp_code;

   static {
      HashMap var0 = new HashMap();
      schemes = var0;
      var0.put(cc.class, new Response.b());
      var0.put(cd.class, new Response.d());
      EnumMap var1 = new EnumMap<>(Response.e.class);
      var1.put(Response.e.a, new bf("resp_code", (byte)1, new bg((byte)8)));
      var1.put(Response.e.b, new bf("msg", (byte)2, new bg((byte)11)));
      var1.put(Response.e.c, new bf("imprint", (byte)2, new bk((byte)12, com.umeng.commonsdk.statistics.proto.d.class)));
      Map var2 = Collections.unmodifiableMap(var1);
      metaDataMap = var2;
      bf.a(Response.class, var2);
   }

   public Response() {
   }

   public Response(int var1) {
      this();
      this.resp_code = var1;
      this.setResp_codeIsSet(true);
   }

   public Response(Response var1) {
      this.__isset_bitfield = var1.__isset_bitfield;
      this.resp_code = var1.resp_code;
      if (var1.isSetMsg()) {
         this.msg = var1.msg;
      }

      if (var1.isSetImprint()) {
         this.imprint = new com.umeng.commonsdk.statistics.proto.d(var1.imprint);
      }
   }

   private void readObject(ObjectInputStream var1) throws IOException, ClassNotFoundException {
      try {
         this.__isset_bitfield = 0;
         ce var3 = new ce(var1);
         bm var2 = new bm(var3);
         this.read(var2);
      } catch (az var4) {
         throw new IOException(var4.getMessage());
      }
   }

   private void writeObject(ObjectOutputStream var1) throws IOException {
      try {
         ce var2 = new ce(var1);
         bm var3 = new bm(var2);
         this.write(var3);
      } catch (az var4) {
         throw new IOException(var4.getMessage());
      }
   }

   @Override
   public void clear() {
      this.setResp_codeIsSet(false);
      this.resp_code = 0;
      this.msg = null;
      this.imprint = null;
   }

   public Response deepCopy() {
      return new Response(this);
   }

   public Response.e fieldForId(int var1) {
      return Response.e.a(var1);
   }

   public com.umeng.commonsdk.statistics.proto.d getImprint() {
      return this.imprint;
   }

   public String getMsg() {
      return this.msg;
   }

   public int getResp_code() {
      return this.resp_code;
   }

   public boolean isSetImprint() {
      boolean var1;
      if (this.imprint != null) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean isSetMsg() {
      boolean var1;
      if (this.msg != null) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean isSetResp_code() {
      return aq.a(this.__isset_bitfield, 0);
   }

   @Override
   public void read(bs var1) throws az {
      schemes.get(var1.D()).<ca<Response>>b().b(var1, this);
   }

   public Response setImprint(com.umeng.commonsdk.statistics.proto.d var1) {
      this.imprint = var1;
      return this;
   }

   public void setImprintIsSet(boolean var1) {
      if (!var1) {
         this.imprint = null;
      }
   }

   public Response setMsg(String var1) {
      this.msg = var1;
      return this;
   }

   public void setMsgIsSet(boolean var1) {
      if (!var1) {
         this.msg = null;
      }
   }

   public Response setResp_code(int var1) {
      this.resp_code = var1;
      this.setResp_codeIsSet(true);
      return this;
   }

   public void setResp_codeIsSet(boolean var1) {
      this.__isset_bitfield = aq.a(this.__isset_bitfield, 0, var1);
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder("Response(");
      var1.append("resp_code:");
      var1.append(this.resp_code);
      if (this.isSetMsg()) {
         var1.append(", ");
         var1.append("msg:");
         String var2 = this.msg;
         if (var2 == null) {
            var1.append("null");
         } else {
            var1.append(var2);
         }
      }

      if (this.isSetImprint()) {
         var1.append(", ");
         var1.append("imprint:");
         com.umeng.commonsdk.statistics.proto.d var3 = this.imprint;
         if (var3 == null) {
            var1.append("null");
         } else {
            var1.append(var3);
         }
      }

      var1.append(")");
      return var1.toString();
   }

   public void unsetImprint() {
      this.imprint = null;
   }

   public void unsetMsg() {
      this.msg = null;
   }

   public void unsetResp_code() {
      this.__isset_bitfield = aq.b(this.__isset_bitfield, 0);
   }

   public void validate() throws az {
      com.umeng.commonsdk.statistics.proto.d var1 = this.imprint;
      if (var1 != null) {
         var1.l();
      }
   }

   @Override
   public void write(bs var1) throws az {
      schemes.get(var1.D()).<ca<Response>>b().a(var1, this);
   }

   private static class a extends cc<Response> {
      private a() {
      }

      public void a(bs var1, Response var2) throws az {
         var1.j();

         while (true) {
            bn var4 = var1.l();
            if (var4.b == 0) {
               var1.k();
               if (var2.isSetResp_code()) {
                  var2.validate();
                  return;
               }

               StringBuilder var5 = new StringBuilder();
               var5.append("Required field 'resp_code' was not found in serialized data! Struct: ");
               var5.append(this.toString());
               throw new bt(var5.toString());
            }

            short var3 = var4.c;
            if (var3 != 1) {
               if (var3 != 2) {
                  if (var3 != 3) {
                     bv.a(var1, var4.b);
                  } else if (var4.b == 12) {
                     var2.imprint = new com.umeng.commonsdk.statistics.proto.d();
                     var2.imprint.read(var1);
                     var2.setImprintIsSet(true);
                  } else {
                     bv.a(var1, var4.b);
                  }
               } else if (var4.b == 11) {
                  var2.msg = var1.z();
                  var2.setMsgIsSet(true);
               } else {
                  bv.a(var1, var4.b);
               }
            } else if (var4.b == 8) {
               var2.resp_code = var1.w();
               var2.setResp_codeIsSet(true);
            } else {
               bv.a(var1, var4.b);
            }

            var1.m();
         }
      }

      public void b(bs var1, Response var2) throws az {
         var2.validate();
         var1.a(Response.STRUCT_DESC);
         var1.a(Response.RESP_CODE_FIELD_DESC);
         var1.a(var2.resp_code);
         var1.c();
         if (var2.msg != null && var2.isSetMsg()) {
            var1.a(Response.MSG_FIELD_DESC);
            var1.a(var2.msg);
            var1.c();
         }

         if (var2.imprint != null && var2.isSetImprint()) {
            var1.a(Response.IMPRINT_FIELD_DESC);
            var2.imprint.write(var1);
            var1.c();
         }

         var1.d();
         var1.b();
      }
   }

   private static class b implements cb {
      private b() {
      }

      public Response.a a() {
         return new Response.a();
      }
   }

   private static class c extends cd<Response> {
      private c() {
      }

      public void a(bs var1, Response var2) throws az {
         by var3 = (by)var1;
         var3.a(var2.resp_code);
         BitSet var4 = new BitSet();
         if (var2.isSetMsg()) {
            var4.set(0);
         }

         if (var2.isSetImprint()) {
            var4.set(1);
         }

         var3.a(var4, 2);
         if (var2.isSetMsg()) {
            var3.a(var2.msg);
         }

         if (var2.isSetImprint()) {
            var2.imprint.write(var3);
         }
      }

      public void b(bs var1, Response var2) throws az {
         by var4 = (by)var1;
         var2.resp_code = var4.w();
         var2.setResp_codeIsSet(true);
         BitSet var3 = var4.b(2);
         if (var3.get(0)) {
            var2.msg = var4.z();
            var2.setMsgIsSet(true);
         }

         if (var3.get(1)) {
            var2.imprint = new com.umeng.commonsdk.statistics.proto.d();
            var2.imprint.read(var4);
            var2.setImprintIsSet(true);
         }
      }
   }

   private static class d implements cb {
      private d() {
      }

      public Response.c a() {
         return new Response.c();
      }
   }

   public static enum e implements ba {
      a,
      b,
      c;

      private static final Map<String, Response.e> d = new HashMap<>();
      private static final Response.e[] g;
      private final short e;
      private final String f;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         Response.e var1 = new Response.e((short)1, "resp_code");
         a = var1;
         Response.e var2 = new Response.e((short)2, "msg");
         b = var2;
         Response.e var0 = new Response.e((short)3, "imprint");
         c = var0;
         g = new Response.e[]{var1, var2, var0};

         for (Response.e var4 : EnumSet.allOf(Response.e.class)) {
            d.put(var4.b(), var4);
         }
      }

      private e(short var3, String var4) {
         this.e = var3;
         this.f = var4;
      }

      public static Response.e a(int var0) {
         if (var0 != 1) {
            if (var0 != 2) {
               return var0 != 3 ? null : c;
            } else {
               return b;
            }
         } else {
            return a;
         }
      }

      public static Response.e a(String var0) {
         return d.get(var0);
      }

      public static Response.e b(int var0) {
         Response.e var1 = a(var0);
         if (var1 != null) {
            return var1;
         } else {
            StringBuilder var2 = new StringBuilder();
            var2.append("Field ");
            var2.append(var0);
            var2.append(" doesn't exist!");
            throw new IllegalArgumentException(var2.toString());
         }
      }

      @Override
      public short a() {
         return this.e;
      }

      @Override
      public String b() {
         return this.f;
      }
   }
}
