package com.tencent.bugly.proguard;

import android.content.Context;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.net.HttpURLConnection;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.URL;
import java.net.URLEncoder;
import java.net.Proxy.Type;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;

public final class af {
   static af a;
   protected Context b;
   public Map<String, String> c = null;

   af(Context var1) {
      this.b = var1;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static HttpURLConnection a(String var0, String var1) {
      Throwable var10000;
      label163: {
         label164: {
            URL var2;
            try {
               var2 = new URL(var1);
               if (an.a != null) {
                  var24 = (HttpURLConnection)var2.openConnection(an.a);
                  break label164;
               }
            } catch (Throwable var23) {
               var10000 = var23;
               boolean var10001 = false;
               break label163;
            }

            if (var0 != null) {
               try {
                  if (var0.toLowerCase(Locale.US).contains("wap")) {
                     var1 = System.getProperty("http.proxyHost");
                     String var3 = System.getProperty("http.proxyPort");
                     InetSocketAddress var25 = new InetSocketAddress(var1, Integer.parseInt(var3));
                     Proxy var28 = new Proxy(Type.HTTP, var25);
                     var24 = (HttpURLConnection)var2.openConnection(var28);
                     break label164;
                  }
               } catch (Throwable var22) {
                  var10000 = var22;
                  boolean var29 = false;
                  break label163;
               }
            }

            try {
               var24 = (HttpURLConnection)var2.openConnection();
            } catch (Throwable var21) {
               var10000 = var21;
               boolean var30 = false;
               break label163;
            }
         }

         label141:
         try {
            var24.setConnectTimeout(30000);
            var24.setReadTimeout(10000);
            var24.setDoOutput(true);
            var24.setDoInput(true);
            var24.setRequestMethod("POST");
            var24.setUseCaches(false);
            var24.setInstanceFollowRedirects(false);
            return var24;
         } catch (Throwable var20) {
            var10000 = var20;
            boolean var31 = false;
            break label141;
         }
      }

      Throwable var26 = var10000;
      if (!al.a(var26)) {
         var26.printStackTrace();
      }

      return null;
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static HttpURLConnection a(String var0, byte[] var1, String var2, Map<String, String> var3) {
      if (var0 == null) {
         al.e("destUrl is null.");
         return null;
      } else {
         HttpURLConnection var61 = a(var2, var0);
         if (var61 == null) {
            al.e("Failed to get HttpURLConnection object.");
            return null;
         } else {
            Throwable var10000;
            label346: {
               try {
                  var61.setRequestProperty("wup_version", "3.0");
               } catch (Throwable var60) {
                  var10000 = var60;
                  boolean var10001 = false;
                  break label346;
               }

               label336:
               if (var3 != null) {
                  Iterator var4;
                  try {
                     if (var3.size() <= 0) {
                        break label336;
                     }

                     var4 = var3.entrySet().iterator();
                  } catch (Throwable var59) {
                     var10000 = var59;
                     boolean var65 = false;
                     break label346;
                  }

                  while (true) {
                     try {
                        if (!var4.hasNext()) {
                           break;
                        }

                        Entry var64 = (Entry)var4.next();
                        var61.setRequestProperty((String)var64.getKey(), URLEncoder.encode((String)var64.getValue(), "utf-8"));
                     } catch (Throwable var58) {
                        var10000 = var58;
                        boolean var66 = false;
                        break label346;
                     }
                  }
               }

               try {
                  var61.setRequestProperty("A37", URLEncoder.encode(var2, "utf-8"));
                  var61.setRequestProperty("A38", URLEncoder.encode(var2, "utf-8"));
                  var63 = var61.getOutputStream();
               } catch (Throwable var57) {
                  var10000 = var57;
                  boolean var67 = false;
                  break label346;
               }

               if (var1 == null) {
                  try {
                     var63.write(0);
                  } catch (Throwable var56) {
                     var10000 = var56;
                     boolean var68 = false;
                     break label346;
                  }
               } else {
                  try {
                     var63.write(var1);
                  } catch (Throwable var55) {
                     var10000 = var55;
                     boolean var69 = false;
                     break label346;
                  }
               }

               label316:
               try {
                  return var61;
               } catch (Throwable var54) {
                  var10000 = var54;
                  boolean var70 = false;
                  break label316;
               }
            }

            Throwable var62 = var10000;
            if (!al.a(var62)) {
               var62.printStackTrace();
            }

            al.e("Failed to upload, please check your network.");
            return null;
         }
      }
   }

   private static Map<String, String> a(HttpURLConnection var0) {
      HashMap var1 = new HashMap();
      Map var4 = var0.getHeaderFields();
      if (var4 != null && var4.size() != 0) {
         for (String var5 : var4.keySet()) {
            List var3 = (List)var4.get(var5);
            if (var3.size() > 0) {
               var1.put(var5, var3.get(0));
            }
         }

         return var1;
      } else {
         return null;
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static byte[] b(HttpURLConnection var0) {
      if (var0 == null) {
         return null;
      } else {
         BufferedInputStream var3;
         try {
            var3 = new BufferedInputStream(var0.getInputStream());
         } finally {
            ;
         }

         label460: {
            Throwable var10000;
            label453: {
               byte[] var2;
               try {
                  var88 = new ByteArrayOutputStream();
                  var2 = new byte[1024];
               } catch (Throwable var87) {
                  var10000 = var87;
                  boolean var10001 = false;
                  break label453;
               }

               while (true) {
                  int var1;
                  try {
                     var1 = var3.read(var2);
                  } catch (Throwable var85) {
                     var10000 = var85;
                     boolean var92 = false;
                     break;
                  }

                  if (var1 <= 0) {
                     try {
                        var88.flush();
                        var90 = var88.toByteArray();
                        break label460;
                     } catch (Throwable var84) {
                        var10000 = var84;
                        boolean var94 = false;
                        break;
                     }
                  }

                  try {
                     var88.write(var2, 0, var1);
                  } catch (Throwable var86) {
                     var10000 = var86;
                     boolean var93 = false;
                     break;
                  }
               }
            }

            Throwable var91 = var10000;
            BufferedInputStream var89 = var3;

            try {
               if (!al.a(var91)) {
                  var91.printStackTrace();
               }
            } finally {
               if (var3 != null) {
                  label428:
                  try {
                     var89.close();
                  } catch (Throwable var81) {
                     var81.printStackTrace();
                     break label428;
                  }
               }
            }

            return null;
         }

         try {
            var3.close();
         } catch (Throwable var83) {
            var83.printStackTrace();
            return var90;
         }

         return var90;
      }
   }

   public final byte[] a(String param1, byte[] param2, aj param3, Map<String, String> param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 1
      // 001: ifnonnull 011
      // 004: ldc_w "Failed for no URL."
      // 007: bipush 0
      // 008: anewarray 4
      // 00b: invokestatic com/tencent/bugly/proguard/al.e (Ljava/lang/String;[Ljava/lang/Object;)Z
      // 00e: pop
      // 00f: aconst_null
      // 010: areturn
      // 011: aload 2
      // 012: ifnonnull 01b
      // 015: lconst_0
      // 016: lstore 12
      // 018: goto 020
      // 01b: aload 2
      // 01c: arraylength
      // 01d: i2l
      // 01e: lstore 12
      // 020: ldc_w "request: %s, send: %d (pid=%d | tid=%d)"
      // 023: bipush 4
      // 024: anewarray 4
      // 027: dup
      // 028: bipush 0
      // 029: aload 1
      // 02a: aastore
      // 02b: dup
      // 02c: bipush 1
      // 02d: lload 12
      // 02f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 032: aastore
      // 033: dup
      // 034: bipush 2
      // 035: invokestatic android/os/Process.myPid ()I
      // 038: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 03b: aastore
      // 03c: dup
      // 03d: bipush 3
      // 03e: invokestatic android/os/Process.myTid ()I
      // 041: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 044: aastore
      // 045: invokestatic com/tencent/bugly/proguard/al.c (Ljava/lang/String;[Ljava/lang/Object;)Z
      // 048: pop
      // 049: bipush 0
      // 04a: istore 5
      // 04c: bipush 0
      // 04d: istore 6
      // 04f: bipush 0
      // 050: istore 7
      // 052: iload 5
      // 054: ifgt 30b
      // 057: iload 6
      // 059: ifgt 30b
      // 05c: iload 7
      // 05e: ifeq 067
      // 061: bipush 0
      // 062: istore 7
      // 064: goto 09b
      // 067: iinc 5 1
      // 06a: iload 5
      // 06c: bipush 1
      // 06d: if_icmple 09b
      // 070: ldc_w "try time: "
      // 073: iload 5
      // 075: invokestatic java/lang/String.valueOf (I)Ljava/lang/String;
      // 078: invokevirtual java/lang/String.concat (Ljava/lang/String;)Ljava/lang/String;
      // 07b: bipush 0
      // 07c: anewarray 4
      // 07f: invokestatic com/tencent/bugly/proguard/al.c (Ljava/lang/String;[Ljava/lang/Object;)Z
      // 082: pop
      // 083: new java/util/Random
      // 086: dup
      // 087: invokestatic java/lang/System.currentTimeMillis ()J
      // 08a: invokespecial java/util/Random.<init> (J)V
      // 08d: sipush 10000
      // 090: invokevirtual java/util/Random.nextInt (I)I
      // 093: i2l
      // 094: ldc2_w 10000
      // 097: ladd
      // 098: invokestatic android/os/SystemClock.sleep (J)V
      // 09b: aload 0
      // 09c: getfield com/tencent/bugly/proguard/af.b Landroid/content/Context;
      // 09f: invokestatic com/tencent/bugly/proguard/ab.c (Landroid/content/Context;)Ljava/lang/String;
      // 0a2: astore 18
      // 0a4: aload 18
      // 0a6: ifnonnull 0be
      // 0a9: ldc_w "Failed to request for network not avail"
      // 0ac: bipush 0
      // 0ad: anewarray 4
      // 0b0: invokestatic com/tencent/bugly/proguard/al.d (Ljava/lang/String;[Ljava/lang/Object;)Z
      // 0b3: pop
      // 0b4: aload 1
      // 0b5: astore 18
      // 0b7: iload 6
      // 0b9: istore 11
      // 0bb: goto 301
      // 0be: aload 3
      // 0bf: lload 12
      // 0c1: invokevirtual com/tencent/bugly/proguard/aj.a (J)V
      // 0c4: aload 1
      // 0c5: aload 2
      // 0c6: aload 18
      // 0c8: aload 4
      // 0ca: invokestatic com/tencent/bugly/proguard/af.a (Ljava/lang/String;[BLjava/lang/String;Ljava/util/Map;)Ljava/net/HttpURLConnection;
      // 0cd: astore 20
      // 0cf: aload 20
      // 0d1: ifnull 2ea
      // 0d4: aload 20
      // 0d6: invokevirtual java/net/HttpURLConnection.getResponseCode ()I
      // 0d9: istore 9
      // 0db: ldc_w "response code "
      // 0de: iload 9
      // 0e0: invokestatic java/lang/String.valueOf (I)Ljava/lang/String;
      // 0e3: invokevirtual java/lang/String.concat (Ljava/lang/String;)Ljava/lang/String;
      // 0e6: bipush 0
      // 0e7: anewarray 4
      // 0ea: invokestatic com/tencent/bugly/proguard/al.c (Ljava/lang/String;[Ljava/lang/Object;)Z
      // 0ed: pop
      // 0ee: iload 9
      // 0f0: sipush 200
      // 0f3: if_icmpne 134
      // 0f6: aload 0
      // 0f7: aload 20
      // 0f9: invokestatic com/tencent/bugly/proguard/af.a (Ljava/net/HttpURLConnection;)Ljava/util/Map;
      // 0fc: putfield com/tencent/bugly/proguard/af.c Ljava/util/Map;
      // 0ff: aload 20
      // 101: invokestatic com/tencent/bugly/proguard/af.b (Ljava/net/HttpURLConnection;)[B
      // 104: astore 18
      // 106: aload 18
      // 108: ifnonnull 111
      // 10b: lconst_0
      // 10c: lstore 14
      // 10e: goto 117
      // 111: aload 18
      // 113: arraylength
      // 114: i2l
      // 115: lstore 14
      // 117: aload 3
      // 118: lload 14
      // 11a: invokevirtual com/tencent/bugly/proguard/aj.b (J)V
      // 11d: aload 20
      // 11f: invokevirtual java/net/HttpURLConnection.disconnect ()V
      // 122: goto 131
      // 125: astore 1
      // 126: aload 1
      // 127: invokestatic com/tencent/bugly/proguard/al.a (Ljava/lang/Throwable;)Z
      // 12a: ifne 131
      // 12d: aload 1
      // 12e: invokevirtual java/lang/Throwable.printStackTrace ()V
      // 131: aload 18
      // 133: areturn
      // 134: iload 9
      // 136: sipush 301
      // 139: if_icmpeq 15d
      // 13c: iload 9
      // 13e: sipush 302
      // 141: if_icmpeq 15d
      // 144: iload 9
      // 146: sipush 303
      // 149: if_icmpeq 15d
      // 14c: iload 9
      // 14e: sipush 307
      // 151: if_icmpne 157
      // 154: goto 15d
      // 157: bipush 0
      // 158: istore 8
      // 15a: goto 160
      // 15d: bipush 1
      // 15e: istore 8
      // 160: iload 8
      // 162: ifeq 1fa
      // 165: aload 20
      // 167: ldc_w "Location"
      // 16a: invokevirtual java/net/HttpURLConnection.getHeaderField (Ljava/lang/String;)Ljava/lang/String;
      // 16d: astore 18
      // 16f: aload 18
      // 171: ifnonnull 1a8
      // 174: ldc_w "Failed to redirect: %d"
      // 177: iload 9
      // 179: invokestatic java/lang/String.valueOf (I)Ljava/lang/String;
      // 17c: invokevirtual java/lang/String.concat (Ljava/lang/String;)Ljava/lang/String;
      // 17f: bipush 0
      // 180: anewarray 4
      // 183: invokestatic com/tencent/bugly/proguard/al.e (Ljava/lang/String;[Ljava/lang/Object;)Z
      // 186: pop
      // 187: aload 20
      // 189: invokevirtual java/net/HttpURLConnection.disconnect ()V
      // 18c: goto 19e
      // 18f: astore 1
      // 190: aload 1
      // 191: invokestatic com/tencent/bugly/proguard/al.a (Ljava/lang/Throwable;)Z
      // 194: ifne 18c
      // 197: aload 1
      // 198: invokevirtual java/lang/Throwable.printStackTrace ()V
      // 19b: goto 18c
      // 19e: aconst_null
      // 19f: areturn
      // 1a0: astore 18
      // 1a2: bipush 1
      // 1a3: istore 7
      // 1a5: goto 280
      // 1a8: iload 6
      // 1aa: bipush 1
      // 1ab: iadd
      // 1ac: istore 8
      // 1ae: ldc_w "redirect code: %d ,to:%s"
      // 1b1: bipush 2
      // 1b2: anewarray 4
      // 1b5: dup
      // 1b6: bipush 0
      // 1b7: iload 9
      // 1b9: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1bc: aastore
      // 1bd: dup
      // 1be: bipush 1
      // 1bf: aload 18
      // 1c1: aastore
      // 1c2: invokestatic com/tencent/bugly/proguard/al.c (Ljava/lang/String;[Ljava/lang/Object;)Z
      // 1c5: pop
      // 1c6: aload 18
      // 1c8: astore 1
      // 1c9: bipush 0
      // 1ca: istore 6
      // 1cc: bipush 1
      // 1cd: istore 10
      // 1cf: goto 206
      // 1d2: astore 1
      // 1d3: goto 1d6
      // 1d6: aload 18
      // 1d8: astore 19
      // 1da: bipush 0
      // 1db: istore 5
      // 1dd: aload 1
      // 1de: astore 18
      // 1e0: aload 19
      // 1e2: astore 1
      // 1e3: iload 8
      // 1e5: istore 9
      // 1e7: goto 1f0
      // 1ea: astore 18
      // 1ec: iload 6
      // 1ee: istore 9
      // 1f0: bipush 1
      // 1f1: istore 8
      // 1f3: iload 5
      // 1f5: istore 6
      // 1f7: goto 28c
      // 1fa: iload 7
      // 1fc: istore 10
      // 1fe: iload 6
      // 200: istore 8
      // 202: iload 5
      // 204: istore 6
      // 206: aload 20
      // 208: invokevirtual java/net/HttpURLConnection.getContentLength ()I
      // 20b: i2l
      // 20c: lstore 16
      // 20e: lload 16
      // 210: lstore 14
      // 212: lload 16
      // 214: lconst_0
      // 215: lcmp
      // 216: ifge 21c
      // 219: lconst_0
      // 21a: lstore 14
      // 21c: aload 3
      // 21d: lload 14
      // 21f: invokevirtual com/tencent/bugly/proguard/aj.b (J)V
      // 222: aload 20
      // 224: invokevirtual java/net/HttpURLConnection.disconnect ()V
      // 227: iload 6
      // 229: istore 5
      // 22b: aload 1
      // 22c: astore 18
      // 22e: iload 8
      // 230: istore 11
      // 232: iload 10
      // 234: istore 7
      // 236: goto 301
      // 239: astore 19
      // 23b: iload 6
      // 23d: istore 5
      // 23f: aload 1
      // 240: astore 18
      // 242: iload 8
      // 244: istore 11
      // 246: iload 10
      // 248: istore 7
      // 24a: aload 19
      // 24c: invokestatic com/tencent/bugly/proguard/al.a (Ljava/lang/Throwable;)Z
      // 24f: ifne 301
      // 252: iload 10
      // 254: istore 7
      // 256: iload 8
      // 258: istore 9
      // 25a: iload 6
      // 25c: istore 5
      // 25e: aload 19
      // 260: invokevirtual java/lang/Throwable.printStackTrace ()V
      // 263: aload 1
      // 264: astore 18
      // 266: iload 9
      // 268: istore 11
      // 26a: goto 301
      // 26d: astore 18
      // 26f: iload 8
      // 271: istore 9
      // 273: iload 10
      // 275: istore 8
      // 277: goto 28c
      // 27a: astore 1
      // 27b: goto 2d4
      // 27e: astore 18
      // 280: iload 7
      // 282: istore 8
      // 284: iload 6
      // 286: istore 9
      // 288: iload 5
      // 28a: istore 6
      // 28c: aload 18
      // 28e: invokestatic com/tencent/bugly/proguard/al.a (Ljava/lang/Throwable;)Z
      // 291: ifne 299
      // 294: aload 18
      // 296: invokevirtual java/io/IOException.printStackTrace ()V
      // 299: aload 20
      // 29b: invokevirtual java/net/HttpURLConnection.disconnect ()V
      // 29e: iload 6
      // 2a0: istore 5
      // 2a2: aload 1
      // 2a3: astore 18
      // 2a5: iload 9
      // 2a7: istore 11
      // 2a9: iload 8
      // 2ab: istore 7
      // 2ad: goto 301
      // 2b0: astore 19
      // 2b2: iload 6
      // 2b4: istore 5
      // 2b6: aload 1
      // 2b7: astore 18
      // 2b9: iload 9
      // 2bb: istore 11
      // 2bd: iload 8
      // 2bf: istore 7
      // 2c1: aload 19
      // 2c3: invokestatic com/tencent/bugly/proguard/al.a (Ljava/lang/Throwable;)Z
      // 2c6: ifne 301
      // 2c9: iload 6
      // 2cb: istore 5
      // 2cd: iload 8
      // 2cf: istore 7
      // 2d1: goto 25e
      // 2d4: aload 20
      // 2d6: invokevirtual java/net/HttpURLConnection.disconnect ()V
      // 2d9: goto 2e8
      // 2dc: astore 2
      // 2dd: aload 2
      // 2de: invokestatic com/tencent/bugly/proguard/al.a (Ljava/lang/Throwable;)Z
      // 2e1: ifne 2e8
      // 2e4: aload 2
      // 2e5: invokevirtual java/lang/Throwable.printStackTrace ()V
      // 2e8: aload 1
      // 2e9: athrow
      // 2ea: ldc_w "Failed to execute post."
      // 2ed: bipush 0
      // 2ee: anewarray 4
      // 2f1: invokestatic com/tencent/bugly/proguard/al.c (Ljava/lang/String;[Ljava/lang/Object;)Z
      // 2f4: pop
      // 2f5: aload 3
      // 2f6: lconst_0
      // 2f7: invokevirtual com/tencent/bugly/proguard/aj.b (J)V
      // 2fa: iload 6
      // 2fc: istore 11
      // 2fe: aload 1
      // 2ff: astore 18
      // 301: aload 18
      // 303: astore 1
      // 304: iload 11
      // 306: istore 6
      // 308: goto 052
      // 30b: aconst_null
      // 30c: areturn
   }
}
