package com.tencent.bugly.proguard;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public final class u {
   public static final long a = System.currentTimeMillis();
   private static u b;
   private Context c;
   private String d;
   private Map<Integer, Map<String, t>> e;
   private SharedPreferences f;

   private u(Context var1) {
      this.c = var1;
      this.e = new HashMap<>();
      this.d = aa.b().d;
      this.f = var1.getSharedPreferences("crashrecord", 0);
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static u a() {
      Class<u> var0 = u.class;
      synchronized (var0){} // $VF: monitorenter 

      u var1;
      try {
         var1 = b;
      } finally {
         // $VF: monitorexit
      }

      return var1;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static u a(Context var0) {
      Class<u> var1 = u.class;
      synchronized (var1){} // $VF: monitorenter 

      try {
         if (b == null) {
            u var2 = new u(var0);
            b = var2;
         }

         var5 = b;
      } finally {
         // $VF: monitorexit
      }

      return var5;
   }

   private <T extends List<?>> void a(int param1, T param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 0
      // 01: monitorenter
      // 02: aload 2
      // 03: ifnonnull 09
      // 06: aload 0
      // 07: monitorexit
      // 08: return
      // 09: new java/io/File
      // 0c: astore 5
      // 0e: aload 5
      // 10: aload 0
      // 11: getfield com/tencent/bugly/proguard/u.c Landroid/content/Context;
      // 14: ldc "crashrecord"
      // 16: bipush 0
      // 17: invokevirtual android/content/Context.getDir (Ljava/lang/String;I)Ljava/io/File;
      // 1a: iload 1
      // 1b: invokestatic java/lang/String.valueOf (I)Ljava/lang/String;
      // 1e: invokespecial java/io/File.<init> (Ljava/io/File;Ljava/lang/String;)V
      // 21: new java/io/ObjectOutputStream
      // 24: astore 4
      // 26: new java/io/FileOutputStream
      // 29: astore 3
      // 2a: aload 3
      // 2b: aload 5
      // 2d: invokespecial java/io/FileOutputStream.<init> (Ljava/io/File;)V
      // 30: aload 4
      // 32: aload 3
      // 33: invokespecial java/io/ObjectOutputStream.<init> (Ljava/io/OutputStream;)V
      // 36: aload 4
      // 38: astore 3
      // 39: aload 4
      // 3b: aload 2
      // 3c: invokevirtual java/io/ObjectOutputStream.writeObject (Ljava/lang/Object;)V
      // 3f: aload 4
      // 41: invokevirtual java/io/ObjectOutputStream.close ()V
      // 44: aload 0
      // 45: monitorexit
      // 46: return
      // 47: astore 3
      // 48: aload 4
      // 4a: astore 2
      // 4b: aload 3
      // 4c: astore 4
      // 4e: goto 5b
      // 51: astore 2
      // 52: aconst_null
      // 53: astore 3
      // 54: goto 7d
      // 57: astore 4
      // 59: aconst_null
      // 5a: astore 2
      // 5b: aload 2
      // 5c: astore 3
      // 5d: aload 4
      // 5f: invokevirtual java/io/IOException.printStackTrace ()V
      // 62: aload 2
      // 63: astore 3
      // 64: ldc "open record file error"
      // 66: bipush 0
      // 67: anewarray 4
      // 6a: invokestatic com/tencent/bugly/proguard/al.a (Ljava/lang/String;[Ljava/lang/Object;)Z
      // 6d: pop
      // 6e: aload 2
      // 6f: ifnull 79
      // 72: aload 2
      // 73: invokevirtual java/io/ObjectOutputStream.close ()V
      // 76: aload 0
      // 77: monitorexit
      // 78: return
      // 79: aload 0
      // 7a: monitorexit
      // 7b: return
      // 7c: astore 2
      // 7d: aload 3
      // 7e: ifnull 85
      // 81: aload 3
      // 82: invokevirtual java/io/ObjectOutputStream.close ()V
      // 85: aload 2
      // 86: athrow
      // 87: astore 2
      // 88: goto 99
      // 8b: astore 2
      // 8c: ldc "writeCrashRecord error"
      // 8e: bipush 0
      // 8f: anewarray 4
      // 92: invokestatic com/tencent/bugly/proguard/al.e (Ljava/lang/String;[Ljava/lang/Object;)Z
      // 95: pop
      // 96: aload 0
      // 97: monitorexit
      // 98: return
      // 99: aload 0
      // 9a: monitorexit
      // 9b: aload 2
      // 9c: athrow
   }

   private boolean c(int param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 0
      // 001: monitorenter
      // 002: aload 0
      // 003: iload 1
      // 004: invokespecial com/tencent/bugly/proguard/u.d (I)Ljava/util/List;
      // 007: astore 8
      // 009: aload 8
      // 00b: ifnonnull 012
      // 00e: aload 0
      // 00f: monitorexit
      // 010: bipush 0
      // 011: ireturn
      // 012: invokestatic java/lang/System.currentTimeMillis ()J
      // 015: lstore 2
      // 016: new java/util/ArrayList
      // 019: astore 4
      // 01b: aload 4
      // 01d: invokespecial java/util/ArrayList.<init> ()V
      // 020: new java/util/ArrayList
      // 023: astore 5
      // 025: aload 5
      // 027: invokespecial java/util/ArrayList.<init> ()V
      // 02a: aload 8
      // 02c: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 031: astore 6
      // 033: aload 6
      // 035: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 03a: ifeq 08d
      // 03d: aload 6
      // 03f: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 044: checkcast com/tencent/bugly/proguard/t
      // 047: astore 7
      // 049: aload 7
      // 04b: getfield com/tencent/bugly/proguard/t.b Ljava/lang/String;
      // 04e: ifnull 072
      // 051: aload 7
      // 053: getfield com/tencent/bugly/proguard/t.b Ljava/lang/String;
      // 056: aload 0
      // 057: getfield com/tencent/bugly/proguard/u.d Ljava/lang/String;
      // 05a: invokevirtual java/lang/String.equalsIgnoreCase (Ljava/lang/String;)Z
      // 05d: ifeq 072
      // 060: aload 7
      // 062: getfield com/tencent/bugly/proguard/t.d I
      // 065: ifle 072
      // 068: aload 4
      // 06a: aload 7
      // 06c: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 071: pop
      // 072: aload 7
      // 074: getfield com/tencent/bugly/proguard/t.c J
      // 077: ldc2_w 86400000
      // 07a: ladd
      // 07b: lload 2
      // 07c: lcmp
      // 07d: ifge 033
      // 080: aload 5
      // 082: aload 7
      // 084: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 089: pop
      // 08a: goto 033
      // 08d: aload 4
      // 08f: invokestatic java/util/Collections.sort (Ljava/util/List;)V
      // 092: aload 4
      // 094: invokeinterface java/util/List.size ()I 1
      // 099: bipush 2
      // 09a: if_icmplt 0dc
      // 09d: aload 4
      // 09f: invokeinterface java/util/List.size ()I 1
      // 0a4: ifle 0d8
      // 0a7: aload 4
      // 0a9: aload 4
      // 0ab: invokeinterface java/util/List.size ()I 1
      // 0b0: bipush 1
      // 0b1: isub
      // 0b2: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 0b7: checkcast com/tencent/bugly/proguard/t
      // 0ba: getfield com/tencent/bugly/proguard/t.c J
      // 0bd: ldc2_w 86400000
      // 0c0: ladd
      // 0c1: lload 2
      // 0c2: lcmp
      // 0c3: ifge 0d8
      // 0c6: aload 8
      // 0c8: invokeinterface java/util/List.clear ()V 1
      // 0cd: aload 0
      // 0ce: iload 1
      // 0cf: aload 8
      // 0d1: invokespecial com/tencent/bugly/proguard/u.a (ILjava/util/List;)V
      // 0d4: aload 0
      // 0d5: monitorexit
      // 0d6: bipush 0
      // 0d7: ireturn
      // 0d8: aload 0
      // 0d9: monitorexit
      // 0da: bipush 1
      // 0db: ireturn
      // 0dc: aload 8
      // 0de: aload 5
      // 0e0: invokeinterface java/util/List.removeAll (Ljava/util/Collection;)Z 2
      // 0e5: pop
      // 0e6: aload 0
      // 0e7: iload 1
      // 0e8: aload 8
      // 0ea: invokespecial com/tencent/bugly/proguard/u.a (ILjava/util/List;)V
      // 0ed: aload 0
      // 0ee: monitorexit
      // 0ef: bipush 0
      // 0f0: ireturn
      // 0f1: astore 4
      // 0f3: goto 106
      // 0f6: astore 4
      // 0f8: ldc "isFrequentCrash failed"
      // 0fa: bipush 0
      // 0fb: anewarray 4
      // 0fe: invokestatic com/tencent/bugly/proguard/al.e (Ljava/lang/String;[Ljava/lang/Object;)Z
      // 101: pop
      // 102: aload 0
      // 103: monitorexit
      // 104: bipush 0
      // 105: ireturn
      // 106: aload 0
      // 107: monitorexit
      // 108: aload 4
      // 10a: athrow
   }

   private <T extends List<?>> T d(int param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 0
      // 01: monitorenter
      // 02: new java/io/File
      // 05: astore 3
      // 06: aload 3
      // 07: aload 0
      // 08: getfield com/tencent/bugly/proguard/u.c Landroid/content/Context;
      // 0b: ldc "crashrecord"
      // 0d: bipush 0
      // 0e: invokevirtual android/content/Context.getDir (Ljava/lang/String;I)Ljava/io/File;
      // 11: iload 1
      // 12: invokestatic java/lang/String.valueOf (I)Ljava/lang/String;
      // 15: invokespecial java/io/File.<init> (Ljava/io/File;Ljava/lang/String;)V
      // 18: aload 3
      // 19: invokevirtual java/io/File.exists ()Z
      // 1c: istore 2
      // 1d: iload 2
      // 1e: ifne 25
      // 21: aload 0
      // 22: monitorexit
      // 23: aconst_null
      // 24: areturn
      // 25: new java/io/ObjectInputStream
      // 28: astore 4
      // 2a: new java/io/FileInputStream
      // 2d: astore 5
      // 2f: aload 5
      // 31: aload 3
      // 32: invokespecial java/io/FileInputStream.<init> (Ljava/io/File;)V
      // 35: aload 4
      // 37: aload 5
      // 39: invokespecial java/io/ObjectInputStream.<init> (Ljava/io/InputStream;)V
      // 3c: aload 4
      // 3e: astore 3
      // 3f: aload 4
      // 41: invokevirtual java/io/ObjectInputStream.readObject ()Ljava/lang/Object;
      // 44: checkcast java/util/List
      // 47: astore 5
      // 49: aload 4
      // 4b: invokevirtual java/io/ObjectInputStream.close ()V
      // 4e: aload 0
      // 4f: monitorexit
      // 50: aload 5
      // 52: areturn
      // 53: astore 4
      // 55: aconst_null
      // 56: astore 3
      // 57: goto 93
      // 5a: astore 3
      // 5b: aconst_null
      // 5c: astore 4
      // 5e: aload 4
      // 60: astore 3
      // 61: ldc "get object error"
      // 63: bipush 0
      // 64: anewarray 4
      // 67: invokestatic com/tencent/bugly/proguard/al.a (Ljava/lang/String;[Ljava/lang/Object;)Z
      // 6a: pop
      // 6b: aload 4
      // 6d: ifnull ad
      // 70: aload 4
      // 72: invokevirtual java/io/ObjectInputStream.close ()V
      // 75: goto ad
      // 78: astore 3
      // 79: aconst_null
      // 7a: astore 4
      // 7c: aload 4
      // 7e: astore 3
      // 7f: ldc "open record file error"
      // 81: bipush 0
      // 82: anewarray 4
      // 85: invokestatic com/tencent/bugly/proguard/al.a (Ljava/lang/String;[Ljava/lang/Object;)Z
      // 88: pop
      // 89: aload 4
      // 8b: ifnull ad
      // 8e: goto 70
      // 91: astore 4
      // 93: aload 3
      // 94: ifnull 9b
      // 97: aload 3
      // 98: invokevirtual java/io/ObjectInputStream.close ()V
      // 9b: aload 4
      // 9d: athrow
      // 9e: astore 3
      // 9f: goto b1
      // a2: astore 3
      // a3: ldc "readCrashRecord error"
      // a5: bipush 0
      // a6: anewarray 4
      // a9: invokestatic com/tencent/bugly/proguard/al.e (Ljava/lang/String;[Ljava/lang/Object;)Z
      // ac: pop
      // ad: aload 0
      // ae: monitorexit
      // af: aconst_null
      // b0: areturn
      // b1: aload 0
      // b2: monitorexit
      // b3: aload 3
      // b4: athrow
      // b5: astore 3
      // b6: goto 7c
      // b9: astore 3
      // ba: goto 5e
   }

   public final void a(int var1) {
      ak.a().a(new Runnable(this, var1) {
         final int a;
         final int b;
         final u c;

         {
            this.c = var1;
            this.a = 1004;
            this.b = var2;
         }

         // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
         @Override
         public final void run() {
            label128: {
               try {
                  if (TextUtils.isEmpty(this.c.d)) {
                     return;
                  }
               } catch (Exception var21) {
                  boolean var10001 = false;
                  break label128;
               }

               List var4;
               try {
                  var4 = this.c.d(this.a);
               } catch (Exception var20) {
                  boolean var24 = false;
                  break label128;
               }

               Object var3 = var4;
               if (var4 == null) {
                  try {
                     var3 = new ArrayList();
                  } catch (Exception var19) {
                     boolean var25 = false;
                     break label128;
                  }
               }

               try {
                  if (this.c.e.get(this.a) == null) {
                     HashMap var22 = new HashMap();
                     this.c.e.put(this.a, var22);
                  }
               } catch (Exception var18) {
                  boolean var26 = false;
                  break label128;
               }

               label105: {
                  try {
                     if (this.c.e.get(this.a).get(this.c.d) == null) {
                        var23 = new t();
                        var23.a = (long)this.a;
                        var23.g = u.a;
                        var23.b = this.c.d;
                        var23.f = aa.b().o;
                        var23.e = aa.b().h;
                        var23.c = System.currentTimeMillis();
                        var23.d = this.b;
                        this.c.e.get(this.a).put(this.c.d, var23);
                        break label105;
                     }
                  } catch (Exception var17) {
                     boolean var27 = false;
                     break label128;
                  }

                  try {
                     var23 = this.c.e.get(this.a).get(this.c.d);
                     var23.d = this.b;
                  } catch (Exception var16) {
                     boolean var28 = false;
                     break label128;
                  }
               }

               ArrayList var5;
               Iterator var6;
               try {
                  var5 = new ArrayList();
                  var6 = var3.iterator();
               } catch (Exception var15) {
                  boolean var29 = false;
                  break label128;
               }

               boolean var1 = false;

               while (true) {
                  t var7;
                  try {
                     if (!var6.hasNext()) {
                        break;
                     }

                     var7 = (t)var6.next();
                  } catch (Exception var13) {
                     boolean var30 = false;
                     break label128;
                  }

                  boolean var2 = var1;

                  label127: {
                     try {
                        if (!u.a(var7, var23)) {
                           break label127;
                        }
                     } catch (Exception var14) {
                        boolean var31 = false;
                        break label128;
                     }

                     var2 = true;

                     try {
                        var7.d = var23.d;
                     } catch (Exception var11) {
                        boolean var32 = false;
                        break label128;
                     }
                  }

                  var1 = var2;

                  try {
                     if (!u.b(var7, var23)) {
                        continue;
                     }

                     var5.add(var7);
                  } catch (Exception var12) {
                     boolean var33 = false;
                     break label128;
                  }

                  var1 = var2;
               }

               try {
                  var3.removeAll(var5);
               } catch (Exception var10) {
                  boolean var34 = false;
                  break label128;
               }

               if (!var1) {
                  try {
                     var3.add(var23);
                  } catch (Exception var9) {
                     boolean var35 = false;
                     break label128;
                  }
               }

               try {
                  this.c.a(this.a, (List)var3);
                  return;
               } catch (Exception var8) {
                  boolean var36 = false;
               }
            }

            al.e("saveCrashRecord failed");
         }
      });
   }

   public final boolean b(int param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 0
      // 01: monitorenter
      // 02: bipush 1
      // 03: istore 3
      // 04: iload 3
      // 05: istore 2
      // 06: aload 0
      // 07: getfield com/tencent/bugly/proguard/u.f Landroid/content/SharedPreferences;
      // 0a: astore 4
      // 0c: iload 3
      // 0d: istore 2
      // 0e: new java/lang/StringBuilder
      // 11: astore 5
      // 13: iload 3
      // 14: istore 2
      // 15: aload 5
      // 17: invokespecial java/lang/StringBuilder.<init> ()V
      // 1a: iload 3
      // 1b: istore 2
      // 1c: aload 5
      // 1e: iload 1
      // 1f: invokevirtual java/lang/StringBuilder.append (I)Ljava/lang/StringBuilder;
      // 22: pop
      // 23: iload 3
      // 24: istore 2
      // 25: aload 5
      // 27: ldc "_"
      // 29: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 2c: pop
      // 2d: iload 3
      // 2e: istore 2
      // 2f: aload 5
      // 31: aload 0
      // 32: getfield com/tencent/bugly/proguard/u.d Ljava/lang/String;
      // 35: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 38: pop
      // 39: iload 3
      // 3a: istore 2
      // 3b: aload 4
      // 3d: aload 5
      // 3f: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 42: bipush 1
      // 43: invokeinterface android/content/SharedPreferences.getBoolean (Ljava/lang/String;Z)Z 3
      // 48: istore 3
      // 49: iload 3
      // 4a: istore 2
      // 4b: invokestatic com/tencent/bugly/proguard/ak.a ()Lcom/tencent/bugly/proguard/ak;
      // 4e: astore 4
      // 50: iload 3
      // 51: istore 2
      // 52: new com/tencent/bugly/proguard/u$2
      // 55: astore 5
      // 57: iload 3
      // 58: istore 2
      // 59: aload 5
      // 5b: aload 0
      // 5c: iload 1
      // 5d: invokespecial com/tencent/bugly/proguard/u$2.<init> (Lcom/tencent/bugly/proguard/u;I)V
      // 60: iload 3
      // 61: istore 2
      // 62: aload 4
      // 64: aload 5
      // 66: invokevirtual com/tencent/bugly/proguard/ak.a (Ljava/lang/Runnable;)Z
      // 69: pop
      // 6a: aload 0
      // 6b: monitorexit
      // 6c: iload 3
      // 6d: ireturn
      // 6e: astore 4
      // 70: goto 84
      // 73: astore 4
      // 75: ldc_w "canInit error"
      // 78: bipush 0
      // 79: anewarray 4
      // 7c: invokestatic com/tencent/bugly/proguard/al.e (Ljava/lang/String;[Ljava/lang/Object;)Z
      // 7f: pop
      // 80: aload 0
      // 81: monitorexit
      // 82: iload 2
      // 83: ireturn
      // 84: aload 0
      // 85: monitorexit
      // 86: aload 4
      // 88: athrow
   }
}
