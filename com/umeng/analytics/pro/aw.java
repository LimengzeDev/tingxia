package com.umeng.analytics.pro;

import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;

public class aw {
   private final bs a;
   private final cf b;

   public aw() {
      this(new bm.a());
   }

   public aw(bu var1) {
      cf var2 = new cf();
      this.b = var2;
      this.a = var1.a(var2);
   }

   private Object a(byte param1, byte[] param2, ba param3, ba... param4) throws az {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 0
      // 001: aload 2
      // 002: aload 3
      // 003: aload 4
      // 005: invokespecial com/umeng/analytics/pro/aw.j ([BLcom/umeng/analytics/pro/ba;[Lcom/umeng/analytics/pro/ba;)Lcom/umeng/analytics/pro/bn;
      // 008: astore 2
      // 009: aload 2
      // 00a: ifnull 0f9
      // 00d: iload 1
      // 00e: bipush 2
      // 00f: if_icmpeq 0e3
      // 012: iload 1
      // 013: bipush 3
      // 014: if_icmpeq 0cd
      // 017: iload 1
      // 018: bipush 4
      // 019: if_icmpeq 0b7
      // 01c: iload 1
      // 01d: bipush 6
      // 01f: if_icmpeq 0a0
      // 022: iload 1
      // 023: bipush 8
      // 025: if_icmpeq 089
      // 028: iload 1
      // 029: bipush 100
      // 02b: if_icmpeq 075
      // 02e: iload 1
      // 02f: bipush 10
      // 031: if_icmpeq 05e
      // 034: iload 1
      // 035: bipush 11
      // 037: if_icmpeq 03d
      // 03a: goto 0f9
      // 03d: aload 2
      // 03e: getfield com/umeng/analytics/pro/bn.b B
      // 041: bipush 11
      // 043: if_icmpne 0f9
      // 046: aload 0
      // 047: getfield com/umeng/analytics/pro/aw.a Lcom/umeng/analytics/pro/bs;
      // 04a: invokevirtual com/umeng/analytics/pro/bs.z ()Ljava/lang/String;
      // 04d: astore 2
      // 04e: aload 0
      // 04f: getfield com/umeng/analytics/pro/aw.b Lcom/umeng/analytics/pro/cf;
      // 052: invokevirtual com/umeng/analytics/pro/cf.e ()V
      // 055: aload 0
      // 056: getfield com/umeng/analytics/pro/aw.a Lcom/umeng/analytics/pro/bs;
      // 059: invokevirtual com/umeng/analytics/pro/bs.B ()V
      // 05c: aload 2
      // 05d: areturn
      // 05e: aload 2
      // 05f: getfield com/umeng/analytics/pro/bn.b B
      // 062: bipush 10
      // 064: if_icmpne 0f9
      // 067: aload 0
      // 068: getfield com/umeng/analytics/pro/aw.a Lcom/umeng/analytics/pro/bs;
      // 06b: invokevirtual com/umeng/analytics/pro/bs.x ()J
      // 06e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 071: astore 2
      // 072: goto 04e
      // 075: aload 2
      // 076: getfield com/umeng/analytics/pro/bn.b B
      // 079: bipush 11
      // 07b: if_icmpne 0f9
      // 07e: aload 0
      // 07f: getfield com/umeng/analytics/pro/aw.a Lcom/umeng/analytics/pro/bs;
      // 082: invokevirtual com/umeng/analytics/pro/bs.A ()Ljava/nio/ByteBuffer;
      // 085: astore 2
      // 086: goto 04e
      // 089: aload 2
      // 08a: getfield com/umeng/analytics/pro/bn.b B
      // 08d: bipush 8
      // 08f: if_icmpne 0f9
      // 092: aload 0
      // 093: getfield com/umeng/analytics/pro/aw.a Lcom/umeng/analytics/pro/bs;
      // 096: invokevirtual com/umeng/analytics/pro/bs.w ()I
      // 099: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 09c: astore 2
      // 09d: goto 04e
      // 0a0: aload 2
      // 0a1: getfield com/umeng/analytics/pro/bn.b B
      // 0a4: bipush 6
      // 0a6: if_icmpne 0f9
      // 0a9: aload 0
      // 0aa: getfield com/umeng/analytics/pro/aw.a Lcom/umeng/analytics/pro/bs;
      // 0ad: invokevirtual com/umeng/analytics/pro/bs.v ()S
      // 0b0: invokestatic java/lang/Short.valueOf (S)Ljava/lang/Short;
      // 0b3: astore 2
      // 0b4: goto 04e
      // 0b7: aload 2
      // 0b8: getfield com/umeng/analytics/pro/bn.b B
      // 0bb: bipush 4
      // 0bc: if_icmpne 0f9
      // 0bf: aload 0
      // 0c0: getfield com/umeng/analytics/pro/aw.a Lcom/umeng/analytics/pro/bs;
      // 0c3: invokevirtual com/umeng/analytics/pro/bs.y ()D
      // 0c6: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0c9: astore 2
      // 0ca: goto 04e
      // 0cd: aload 2
      // 0ce: getfield com/umeng/analytics/pro/bn.b B
      // 0d1: bipush 3
      // 0d2: if_icmpne 0f9
      // 0d5: aload 0
      // 0d6: getfield com/umeng/analytics/pro/aw.a Lcom/umeng/analytics/pro/bs;
      // 0d9: invokevirtual com/umeng/analytics/pro/bs.u ()B
      // 0dc: invokestatic java/lang/Byte.valueOf (B)Ljava/lang/Byte;
      // 0df: astore 2
      // 0e0: goto 04e
      // 0e3: aload 2
      // 0e4: getfield com/umeng/analytics/pro/bn.b B
      // 0e7: bipush 2
      // 0e8: if_icmpne 0f9
      // 0eb: aload 0
      // 0ec: getfield com/umeng/analytics/pro/aw.a Lcom/umeng/analytics/pro/bs;
      // 0ef: invokevirtual com/umeng/analytics/pro/bs.t ()Z
      // 0f2: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 0f5: astore 2
      // 0f6: goto 04e
      // 0f9: aconst_null
      // 0fa: astore 2
      // 0fb: goto 04e
      // 0fe: astore 2
      // 0ff: goto 10e
      // 102: astore 2
      // 103: new com/umeng/analytics/pro/az
      // 106: astore 3
      // 107: aload 3
      // 108: aload 2
      // 109: invokespecial com/umeng/analytics/pro/az.<init> (Ljava/lang/Throwable;)V
      // 10c: aload 3
      // 10d: athrow
      // 10e: aload 0
      // 10f: getfield com/umeng/analytics/pro/aw.b Lcom/umeng/analytics/pro/cf;
      // 112: invokevirtual com/umeng/analytics/pro/cf.e ()V
      // 115: aload 0
      // 116: getfield com/umeng/analytics/pro/aw.a Lcom/umeng/analytics/pro/bs;
      // 119: invokevirtual com/umeng/analytics/pro/bs.B ()V
      // 11c: aload 2
      // 11d: athrow
   }

   private bn j(byte[] var1, ba var2, ba... var3) throws az {
      this.b.a(var1);
      int var7 = var3.length + 1;
      ba[] var8 = new ba[var7];
      int var5 = 0;
      var8[0] = var2;
      int var4 = 0;

      while (var4 < var3.length) {
         int var6 = var4 + 1;
         var8[var6] = var3[var4];
         var4 = var6;
      }

      this.a.j();
      bn var9 = null;
      var4 = var5;

      while (var4 < var7) {
         bn var10 = this.a.l();
         if (var10.b == 0 || var10.c > var8[var4].a()) {
            return null;
         }

         if (var10.c != var8[var4].a()) {
            bv.a(this.a, var10.b);
            this.a.m();
            var9 = var10;
         } else {
            var5 = var4 + 1;
            var4 = var5;
            var9 = var10;
            if (var5 < var7) {
               this.a.j();
               var4 = var5;
               var9 = var10;
            }
         }
      }

      return var9;
   }

   public Boolean a(byte[] var1, ba var2, ba... var3) throws az {
      return (Boolean)this.a((byte)2, var1, var2, var3);
   }

   public void a(at var1, String var2) throws az {
      this.a(var1, var2.getBytes());
   }

   public void a(at var1, String var2, String var3) throws az {
      try {
         this.a(var1, var2.getBytes(var3));
      } catch (UnsupportedEncodingException var6) {
         StringBuilder var8 = new StringBuilder();
         var8.append("JVM DOES NOT SUPPORT ENCODING: ");
         var8.append(var3);
         az var9 = new az(var8.toString());
         throw var9;
      } finally {
         this.a.B();
      }
   }

   public void a(at var1, byte[] var2) throws az {
      try {
         this.b.a(var2);
         var1.read(this.a);
      } finally {
         this.b.e();
         this.a.B();
      }
   }

   public void a(at var1, byte[] var2, ba var3, ba... var4) throws az {
      try {
         if (this.j(var2, var3, var4) != null) {
            var1.read(this.a);
         }
      } catch (Exception var7) {
         az var9 = new az(var7);
         throw var9;
      } finally {
         this.b.e();
         this.a.B();
      }
   }

   public Byte b(byte[] var1, ba var2, ba... var3) throws az {
      return (Byte)this.a((byte)3, var1, var2, var3);
   }

   public Double c(byte[] var1, ba var2, ba... var3) throws az {
      return (Double)this.a((byte)4, var1, var2, var3);
   }

   public Short d(byte[] var1, ba var2, ba... var3) throws az {
      return (Short)this.a((byte)6, var1, var2, var3);
   }

   public Integer e(byte[] var1, ba var2, ba... var3) throws az {
      return (Integer)this.a((byte)8, var1, var2, var3);
   }

   public Long f(byte[] var1, ba var2, ba... var3) throws az {
      return (Long)this.a((byte)10, var1, var2, var3);
   }

   public String g(byte[] var1, ba var2, ba... var3) throws az {
      return (String)this.a((byte)11, var1, var2, var3);
   }

   public ByteBuffer h(byte[] var1, ba var2, ba... var3) throws az {
      return (ByteBuffer)this.a((byte)100, var1, var2, var3);
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public Short i(byte[] var1, ba var2, ba... var3) throws az {
      boolean var6 = false /* VF: Semaphore variable */;

      label35: {
         try {
            var6 = true;
            if (this.j(var1, var2, var3) != null) {
               this.a.j();
               var9 = this.a.l().c;
               var6 = false;
               break label35;
            }

            var6 = false;
         } catch (Exception var7) {
            az var10 = new az(var7);
            throw var10;
         } finally {
            if (var6) {
               this.b.e();
               this.a.B();
            }
         }

         var9 = null;
      }

      this.b.e();
      this.a.B();
      return var9;
   }
}
