package com.efs.sdk.base.core.util.b;

import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.base.http.HttpResponse;
import com.efs.sdk.base.http.IHttpUtil;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Collections;
import java.util.Map;
import java.util.Map.Entry;

public final class a implements IHttpUtil {
   private a() {
   }

   public static com.efs.sdk.base.core.util.b.a a() {
      return com.efs.sdk.base.core.util.b.a.a.a;
   }

   private static HttpResponse a(String param0, Map<String, String> param1, File param2, byte[] param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: new com/efs/sdk/base/http/HttpResponse
      // 003: dup
      // 004: invokespecial com/efs/sdk/base/http/HttpResponse.<init> ()V
      // 007: astore 11
      // 009: aconst_null
      // 00a: astore 12
      // 00c: aconst_null
      // 00d: astore 13
      // 00f: aconst_null
      // 010: astore 14
      // 012: aconst_null
      // 013: astore 8
      // 015: aconst_null
      // 016: astore 7
      // 018: aconst_null
      // 019: astore 9
      // 01b: aconst_null
      // 01c: astore 15
      // 01e: aload 0
      // 01f: aload 1
      // 020: invokestatic com/efs/sdk/base/core/util/b/a.a (Ljava/lang/String;Ljava/util/Map;)Ljava/net/HttpURLConnection;
      // 023: astore 5
      // 025: aload 5
      // 027: ldc "POST"
      // 029: invokevirtual java/net/HttpURLConnection.setRequestMethod (Ljava/lang/String;)V
      // 02c: aload 5
      // 02e: ldc "Connection"
      // 030: ldc "close"
      // 032: invokevirtual java/net/HttpURLConnection.setRequestProperty (Ljava/lang/String;Ljava/lang/String;)V
      // 035: aload 5
      // 037: ldc "Content-Type"
      // 039: ldc "multipart/form-data;boundary=----WebKitFormBoundaryP0Rfzlf32iRoMhmb"
      // 03b: invokevirtual java/net/HttpURLConnection.setRequestProperty (Ljava/lang/String;Ljava/lang/String;)V
      // 03e: aload 5
      // 040: invokevirtual java/net/HttpURLConnection.getOutputStream ()Ljava/io/OutputStream;
      // 043: astore 6
      // 045: new java/io/DataOutputStream
      // 048: astore 7
      // 04a: aload 7
      // 04c: aload 6
      // 04e: invokespecial java/io/DataOutputStream.<init> (Ljava/io/OutputStream;)V
      // 051: aload 12
      // 053: astore 10
      // 055: aload 13
      // 057: astore 8
      // 059: aload 14
      // 05b: astore 9
      // 05d: aload 7
      // 05f: ldc "------WebKitFormBoundaryP0Rfzlf32iRoMhmb\r\n"
      // 061: invokevirtual java/io/DataOutputStream.writeBytes (Ljava/lang/String;)V
      // 064: aload 3
      // 065: ifnonnull 179
      // 068: aload 2
      // 069: ifnull 163
      // 06c: aload 12
      // 06e: astore 10
      // 070: aload 13
      // 072: astore 8
      // 074: aload 14
      // 076: astore 9
      // 078: aload 2
      // 079: invokevirtual java/io/File.exists ()Z
      // 07c: ifne 082
      // 07f: goto 163
      // 082: aload 12
      // 084: astore 10
      // 086: aload 13
      // 088: astore 8
      // 08a: aload 14
      // 08c: astore 9
      // 08e: new java/lang/StringBuilder
      // 091: astore 1
      // 092: aload 12
      // 094: astore 10
      // 096: aload 13
      // 098: astore 8
      // 09a: aload 14
      // 09c: astore 9
      // 09e: aload 1
      // 09f: ldc "Content-Disposition: form-data;name=\"file\";filename=\""
      // 0a1: invokespecial java/lang/StringBuilder.<init> (Ljava/lang/String;)V
      // 0a4: aload 12
      // 0a6: astore 10
      // 0a8: aload 13
      // 0aa: astore 8
      // 0ac: aload 14
      // 0ae: astore 9
      // 0b0: aload 1
      // 0b1: aload 2
      // 0b2: invokevirtual java/io/File.getName ()Ljava/lang/String;
      // 0b5: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0b8: pop
      // 0b9: aload 12
      // 0bb: astore 10
      // 0bd: aload 13
      // 0bf: astore 8
      // 0c1: aload 14
      // 0c3: astore 9
      // 0c5: aload 1
      // 0c6: ldc "\"\r\n"
      // 0c8: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0cb: pop
      // 0cc: aload 12
      // 0ce: astore 10
      // 0d0: aload 13
      // 0d2: astore 8
      // 0d4: aload 14
      // 0d6: astore 9
      // 0d8: aload 7
      // 0da: aload 1
      // 0db: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 0de: invokevirtual java/io/DataOutputStream.writeBytes (Ljava/lang/String;)V
      // 0e1: aload 12
      // 0e3: astore 10
      // 0e5: aload 13
      // 0e7: astore 8
      // 0e9: aload 14
      // 0eb: astore 9
      // 0ed: aload 7
      // 0ef: ldc "\r\n"
      // 0f1: invokevirtual java/io/DataOutputStream.writeBytes (Ljava/lang/String;)V
      // 0f4: aload 12
      // 0f6: astore 10
      // 0f8: aload 13
      // 0fa: astore 8
      // 0fc: aload 14
      // 0fe: astore 9
      // 100: new java/io/FileInputStream
      // 103: astore 3
      // 104: aload 12
      // 106: astore 10
      // 108: aload 13
      // 10a: astore 8
      // 10c: aload 14
      // 10e: astore 9
      // 110: aload 3
      // 111: aload 2
      // 112: invokespecial java/io/FileInputStream.<init> (Ljava/io/File;)V
      // 115: sipush 4096
      // 118: newarray 8
      // 11a: astore 1
      // 11b: aload 3
      // 11c: aload 1
      // 11d: invokevirtual java/io/FileInputStream.read ([B)I
      // 120: istore 4
      // 122: iload 4
      // 124: bipush -1
      // 125: if_icmpeq 134
      // 128: aload 7
      // 12a: aload 1
      // 12b: bipush 0
      // 12c: iload 4
      // 12e: invokevirtual java/io/DataOutputStream.write ([BII)V
      // 131: goto 11b
      // 134: aload 3
      // 135: astore 1
      // 136: goto 1b7
      // 139: astore 1
      // 13a: aload 6
      // 13c: astore 8
      // 13e: aload 7
      // 140: astore 6
      // 142: aload 3
      // 143: astore 2
      // 144: goto 262
      // 147: astore 1
      // 148: aload 6
      // 14a: astore 8
      // 14c: aload 7
      // 14e: astore 6
      // 150: aload 3
      // 151: astore 2
      // 152: goto 279
      // 155: astore 1
      // 156: aload 6
      // 158: astore 8
      // 15a: aload 7
      // 15c: astore 6
      // 15e: aload 3
      // 15f: astore 2
      // 160: goto 294
      // 163: aload 5
      // 165: invokestatic com/efs/sdk/base/core/util/b/a.b (Ljava/net/HttpURLConnection;)V
      // 168: aload 6
      // 16a: invokestatic com/efs/sdk/base/core/util/b.a (Ljava/io/Closeable;)V
      // 16d: aload 7
      // 16f: invokestatic com/efs/sdk/base/core/util/b.a (Ljava/io/Closeable;)V
      // 172: aconst_null
      // 173: invokestatic com/efs/sdk/base/core/util/b.a (Ljava/io/Closeable;)V
      // 176: aload 11
      // 178: areturn
      // 179: aload 12
      // 17b: astore 10
      // 17d: aload 13
      // 17f: astore 8
      // 181: aload 14
      // 183: astore 9
      // 185: aload 7
      // 187: ldc "Content-Disposition: form-data;name=\"file\";filename=\"f\"\r\n"
      // 189: invokevirtual java/io/DataOutputStream.writeBytes (Ljava/lang/String;)V
      // 18c: aload 12
      // 18e: astore 10
      // 190: aload 13
      // 192: astore 8
      // 194: aload 14
      // 196: astore 9
      // 198: aload 7
      // 19a: ldc "\r\n"
      // 19c: invokevirtual java/io/DataOutputStream.writeBytes (Ljava/lang/String;)V
      // 19f: aload 12
      // 1a1: astore 10
      // 1a3: aload 13
      // 1a5: astore 8
      // 1a7: aload 14
      // 1a9: astore 9
      // 1ab: aload 7
      // 1ad: aload 3
      // 1ae: bipush 0
      // 1af: aload 3
      // 1b0: arraylength
      // 1b1: invokevirtual java/io/DataOutputStream.write ([BII)V
      // 1b4: aload 15
      // 1b6: astore 1
      // 1b7: aload 1
      // 1b8: astore 10
      // 1ba: aload 1
      // 1bb: astore 8
      // 1bd: aload 1
      // 1be: astore 9
      // 1c0: aload 7
      // 1c2: ldc "\r\n"
      // 1c4: invokevirtual java/io/DataOutputStream.writeBytes (Ljava/lang/String;)V
      // 1c7: aload 1
      // 1c8: astore 10
      // 1ca: aload 1
      // 1cb: astore 8
      // 1cd: aload 1
      // 1ce: astore 9
      // 1d0: aload 7
      // 1d2: ldc "------WebKitFormBoundaryP0Rfzlf32iRoMhmb--\r\n"
      // 1d4: invokevirtual java/io/DataOutputStream.writeBytes (Ljava/lang/String;)V
      // 1d7: aload 1
      // 1d8: astore 10
      // 1da: aload 1
      // 1db: astore 8
      // 1dd: aload 1
      // 1de: astore 9
      // 1e0: aload 5
      // 1e2: invokestatic com/efs/sdk/base/core/util/b/a.a (Ljava/net/HttpURLConnection;)Lcom/efs/sdk/base/http/HttpResponse;
      // 1e5: astore 2
      // 1e6: aload 5
      // 1e8: invokestatic com/efs/sdk/base/core/util/b/a.b (Ljava/net/HttpURLConnection;)V
      // 1eb: aload 6
      // 1ed: invokestatic com/efs/sdk/base/core/util/b.a (Ljava/io/Closeable;)V
      // 1f0: aload 7
      // 1f2: invokestatic com/efs/sdk/base/core/util/b.a (Ljava/io/Closeable;)V
      // 1f5: aload 1
      // 1f6: invokestatic com/efs/sdk/base/core/util/b.a (Ljava/io/Closeable;)V
      // 1f9: aload 2
      // 1fa: astore 1
      // 1fb: goto 453
      // 1fe: astore 1
      // 1ff: aload 10
      // 201: astore 2
      // 202: aload 6
      // 204: astore 8
      // 206: aload 7
      // 208: astore 6
      // 20a: goto 262
      // 20d: astore 1
      // 20e: aload 8
      // 210: astore 2
      // 211: aload 6
      // 213: astore 8
      // 215: aload 7
      // 217: astore 6
      // 219: goto 279
      // 21c: astore 1
      // 21d: aload 9
      // 21f: astore 2
      // 220: aload 6
      // 222: astore 8
      // 224: aload 7
      // 226: astore 6
      // 228: goto 294
      // 22b: astore 1
      // 22c: aconst_null
      // 22d: astore 2
      // 22e: aconst_null
      // 22f: astore 3
      // 230: aload 6
      // 232: astore 8
      // 234: aload 3
      // 235: astore 6
      // 237: goto 262
      // 23a: astore 1
      // 23b: aconst_null
      // 23c: astore 2
      // 23d: aconst_null
      // 23e: astore 3
      // 23f: aload 6
      // 241: astore 8
      // 243: aload 3
      // 244: astore 6
      // 246: goto 279
      // 249: astore 1
      // 24a: aconst_null
      // 24b: astore 2
      // 24c: aconst_null
      // 24d: astore 3
      // 24e: aload 6
      // 250: astore 8
      // 252: aload 3
      // 253: astore 6
      // 255: goto 294
      // 258: astore 1
      // 259: aconst_null
      // 25a: astore 2
      // 25b: aconst_null
      // 25c: astore 8
      // 25e: aload 8
      // 260: astore 6
      // 262: aload 5
      // 264: astore 3
      // 265: aload 8
      // 267: astore 5
      // 269: aload 1
      // 26a: astore 7
      // 26c: goto 2b3
      // 26f: astore 1
      // 270: aconst_null
      // 271: astore 2
      // 272: aconst_null
      // 273: astore 8
      // 275: aload 8
      // 277: astore 6
      // 279: aload 5
      // 27b: astore 7
      // 27d: aload 8
      // 27f: astore 5
      // 281: aload 6
      // 283: astore 3
      // 284: aload 1
      // 285: astore 6
      // 287: goto 341
      // 28a: astore 1
      // 28b: aconst_null
      // 28c: astore 2
      // 28d: aconst_null
      // 28e: astore 8
      // 290: aload 8
      // 292: astore 6
      // 294: aload 5
      // 296: astore 7
      // 298: aload 8
      // 29a: astore 5
      // 29c: aload 6
      // 29e: astore 3
      // 29f: aload 1
      // 2a0: astore 6
      // 2a2: goto 3d1
      // 2a5: astore 7
      // 2a7: aconst_null
      // 2a8: astore 2
      // 2a9: aconst_null
      // 2aa: astore 5
      // 2ac: aload 5
      // 2ae: astore 6
      // 2b0: aload 8
      // 2b2: astore 3
      // 2b3: aload 3
      // 2b4: astore 8
      // 2b6: aload 5
      // 2b8: astore 1
      // 2b9: aload 6
      // 2bb: astore 10
      // 2bd: aload 2
      // 2be: astore 9
      // 2c0: new java/lang/StringBuilder
      // 2c3: astore 12
      // 2c5: aload 3
      // 2c6: astore 8
      // 2c8: aload 5
      // 2ca: astore 1
      // 2cb: aload 6
      // 2cd: astore 10
      // 2cf: aload 2
      // 2d0: astore 9
      // 2d2: aload 12
      // 2d4: ldc "post file '"
      // 2d6: invokespecial java/lang/StringBuilder.<init> (Ljava/lang/String;)V
      // 2d9: aload 3
      // 2da: astore 8
      // 2dc: aload 5
      // 2de: astore 1
      // 2df: aload 6
      // 2e1: astore 10
      // 2e3: aload 2
      // 2e4: astore 9
      // 2e6: aload 12
      // 2e8: aload 0
      // 2e9: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 2ec: pop
      // 2ed: aload 3
      // 2ee: astore 8
      // 2f0: aload 5
      // 2f2: astore 1
      // 2f3: aload 6
      // 2f5: astore 10
      // 2f7: aload 2
      // 2f8: astore 9
      // 2fa: aload 12
      // 2fc: ldc "' error"
      // 2fe: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 301: pop
      // 302: aload 3
      // 303: astore 8
      // 305: aload 5
      // 307: astore 1
      // 308: aload 6
      // 30a: astore 10
      // 30c: aload 2
      // 30d: astore 9
      // 30f: ldc "efs.util.http"
      // 311: aload 12
      // 313: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 316: aload 7
      // 318: invokestatic com/efs/sdk/base/core/util/Log.e (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V
      // 31b: aload 3
      // 31c: astore 7
      // 31e: aload 7
      // 320: invokestatic com/efs/sdk/base/core/util/b/a.b (Ljava/net/HttpURLConnection;)V
      // 323: aload 5
      // 325: invokestatic com/efs/sdk/base/core/util/b.a (Ljava/io/Closeable;)V
      // 328: aload 6
      // 32a: invokestatic com/efs/sdk/base/core/util/b.a (Ljava/io/Closeable;)V
      // 32d: aload 2
      // 32e: invokestatic com/efs/sdk/base/core/util/b.a (Ljava/io/Closeable;)V
      // 331: aload 11
      // 333: astore 1
      // 334: goto 453
      // 337: astore 6
      // 339: aconst_null
      // 33a: astore 2
      // 33b: aconst_null
      // 33c: astore 5
      // 33e: aload 5
      // 340: astore 3
      // 341: aload 7
      // 343: astore 8
      // 345: aload 5
      // 347: astore 1
      // 348: aload 3
      // 349: astore 10
      // 34b: aload 2
      // 34c: astore 9
      // 34e: aload 11
      // 350: bipush -3
      // 352: invokevirtual com/efs/sdk/base/http/HttpResponse.setHttpCode (I)V
      // 355: aload 7
      // 357: astore 8
      // 359: aload 5
      // 35b: astore 1
      // 35c: aload 3
      // 35d: astore 10
      // 35f: aload 2
      // 360: astore 9
      // 362: new java/lang/StringBuilder
      // 365: astore 12
      // 367: aload 7
      // 369: astore 8
      // 36b: aload 5
      // 36d: astore 1
      // 36e: aload 3
      // 36f: astore 10
      // 371: aload 2
      // 372: astore 9
      // 374: aload 12
      // 376: ldc "post file '"
      // 378: invokespecial java/lang/StringBuilder.<init> (Ljava/lang/String;)V
      // 37b: aload 7
      // 37d: astore 8
      // 37f: aload 5
      // 381: astore 1
      // 382: aload 3
      // 383: astore 10
      // 385: aload 2
      // 386: astore 9
      // 388: aload 12
      // 38a: aload 0
      // 38b: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 38e: pop
      // 38f: aload 7
      // 391: astore 8
      // 393: aload 5
      // 395: astore 1
      // 396: aload 3
      // 397: astore 10
      // 399: aload 2
      // 39a: astore 9
      // 39c: aload 12
      // 39e: ldc "' error"
      // 3a0: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 3a3: pop
      // 3a4: aload 7
      // 3a6: astore 8
      // 3a8: aload 5
      // 3aa: astore 1
      // 3ab: aload 3
      // 3ac: astore 10
      // 3ae: aload 2
      // 3af: astore 9
      // 3b1: ldc "efs.util.http"
      // 3b3: aload 12
      // 3b5: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 3b8: aload 6
      // 3ba: invokestatic com/efs/sdk/base/core/util/Log.e (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V
      // 3bd: aload 3
      // 3be: astore 6
      // 3c0: goto 31e
      // 3c3: astore 6
      // 3c5: aconst_null
      // 3c6: astore 2
      // 3c7: aconst_null
      // 3c8: astore 5
      // 3ca: aload 5
      // 3cc: astore 3
      // 3cd: aload 9
      // 3cf: astore 7
      // 3d1: aload 7
      // 3d3: astore 8
      // 3d5: aload 5
      // 3d7: astore 1
      // 3d8: aload 3
      // 3d9: astore 10
      // 3db: aload 2
      // 3dc: astore 9
      // 3de: aload 11
      // 3e0: bipush -2
      // 3e2: invokevirtual com/efs/sdk/base/http/HttpResponse.setHttpCode (I)V
      // 3e5: aload 7
      // 3e7: astore 8
      // 3e9: aload 5
      // 3eb: astore 1
      // 3ec: aload 3
      // 3ed: astore 10
      // 3ef: aload 2
      // 3f0: astore 9
      // 3f2: new java/lang/StringBuilder
      // 3f5: astore 12
      // 3f7: aload 7
      // 3f9: astore 8
      // 3fb: aload 5
      // 3fd: astore 1
      // 3fe: aload 3
      // 3ff: astore 10
      // 401: aload 2
      // 402: astore 9
      // 404: aload 12
      // 406: ldc "post file '"
      // 408: invokespecial java/lang/StringBuilder.<init> (Ljava/lang/String;)V
      // 40b: aload 7
      // 40d: astore 8
      // 40f: aload 5
      // 411: astore 1
      // 412: aload 3
      // 413: astore 10
      // 415: aload 2
      // 416: astore 9
      // 418: aload 12
      // 41a: aload 0
      // 41b: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 41e: pop
      // 41f: aload 7
      // 421: astore 8
      // 423: aload 5
      // 425: astore 1
      // 426: aload 3
      // 427: astore 10
      // 429: aload 2
      // 42a: astore 9
      // 42c: aload 12
      // 42e: ldc "' error， maybe network is disconnect"
      // 430: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 433: pop
      // 434: aload 7
      // 436: astore 8
      // 438: aload 5
      // 43a: astore 1
      // 43b: aload 3
      // 43c: astore 10
      // 43e: aload 2
      // 43f: astore 9
      // 441: ldc "efs.util.http"
      // 443: aload 12
      // 445: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 448: aload 6
      // 44a: invokestatic com/efs/sdk/base/core/util/Log.e (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V
      // 44d: aload 3
      // 44e: astore 6
      // 450: goto 31e
      // 453: aload 1
      // 454: aload 0
      // 455: invokevirtual com/efs/sdk/base/http/HttpResponse.setReqUrl (Ljava/lang/String;)V
      // 458: aload 1
      // 459: areturn
      // 45a: astore 0
      // 45b: aload 8
      // 45d: invokestatic com/efs/sdk/base/core/util/b/a.b (Ljava/net/HttpURLConnection;)V
      // 460: aload 1
      // 461: invokestatic com/efs/sdk/base/core/util/b.a (Ljava/io/Closeable;)V
      // 464: aload 10
      // 466: invokestatic com/efs/sdk/base/core/util/b.a (Ljava/io/Closeable;)V
      // 469: aload 9
      // 46b: invokestatic com/efs/sdk/base/core/util/b.a (Ljava/io/Closeable;)V
      // 46e: aload 0
      // 46f: athrow
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static HttpResponse a(HttpURLConnection var0) {
      HttpResponse var4 = new HttpResponse();
      if (var0 == null) {
         return var4;
      } else {
         boolean var41 = false /* VF: Semaphore variable */;

         InputStream var2;
         Throwable var49;
         label221: {
            try {
               var41 = true;
               var4.setHttpCode(var0.getResponseCode());
               var2 = var0.getInputStream();
               var41 = false;
            } finally {
               if (var41) {
                  var48 = null;
                  var2 = null;
                  break label221;
               }
            }

            try {
               var3 = new byte[1024];
               var48 = new ByteArrayOutputStream(var2.available());
            } finally {
               ;
            }

            Throwable var10000;
            while (true) {
               int var1;
               try {
                  var1 = var2.read(var3);
               } catch (Throwable var45) {
                  var10000 = var45;
                  boolean var10001 = false;
                  break;
               }

               if (var1 == -1) {
                  try {
                     var4.data = var48.toString();
                     return var4;
                  } catch (Throwable var44) {
                     var10000 = var44;
                     boolean var53 = false;
                     break;
                  }
               }

               try {
                  var48.write(var3, 0, var1);
               } catch (Throwable var46) {
                  var10000 = var46;
                  boolean var52 = false;
                  break;
               }
            }

            var49 = var10000;
         }

         try {
            Log.e("efs.util.http", "get response error", var49);
         } finally {
            com.efs.sdk.base.core.util.b.a(var2);
            com.efs.sdk.base.core.util.b.a(var48);
         }

         return var4;
      }
   }

   private static HttpURLConnection a(String var0, Map<String, String> var1) {
      HttpURLConnection var2 = (HttpURLConnection)new URL(var0).openConnection();
      var2.setConnectTimeout(15000);
      var2.setReadTimeout(10000);
      var2.setDoInput(true);
      var2.setDoOutput(true);
      var2.setUseCaches(false);
      Map var3 = var1;
      if (var1 == null) {
         var3 = Collections.emptyMap();
      }

      for (Entry var4 : var3.entrySet()) {
         var2.setRequestProperty((String)var4.getKey(), (String)var4.getValue());
      }

      return var2;
   }

   private static void b(HttpURLConnection var0) {
      if (var0 != null) {
         var0.disconnect();

         try {
            com.efs.sdk.base.core.util.b.a(var0.getInputStream());
         } finally {
            return;
         }
      }
   }

   @Override
   public final HttpResponse get(String param1, Map<String, String> param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: new com/efs/sdk/base/http/HttpResponse
      // 003: dup
      // 004: invokespecial com/efs/sdk/base/http/HttpResponse.<init> ()V
      // 007: astore 8
      // 009: bipush 0
      // 00a: istore 3
      // 00b: aload 8
      // 00d: astore 4
      // 00f: iload 3
      // 010: bipush 3
      // 011: if_icmpge 17c
      // 014: aconst_null
      // 015: astore 5
      // 017: aconst_null
      // 018: astore 6
      // 01a: aconst_null
      // 01b: astore 4
      // 01d: aload 1
      // 01e: aload 2
      // 01f: invokestatic com/efs/sdk/base/core/util/b/a.a (Ljava/lang/String;Ljava/util/Map;)Ljava/net/HttpURLConnection;
      // 022: astore 7
      // 024: aload 7
      // 026: astore 4
      // 028: aload 7
      // 02a: astore 5
      // 02c: aload 7
      // 02e: astore 6
      // 030: aload 7
      // 032: ldc "GET"
      // 034: invokevirtual java/net/HttpURLConnection.setRequestMethod (Ljava/lang/String;)V
      // 037: aload 7
      // 039: astore 4
      // 03b: aload 7
      // 03d: astore 5
      // 03f: aload 7
      // 041: astore 6
      // 043: aload 7
      // 045: bipush 1
      // 046: invokevirtual java/net/HttpURLConnection.setInstanceFollowRedirects (Z)V
      // 049: aload 7
      // 04b: astore 4
      // 04d: aload 7
      // 04f: astore 5
      // 051: aload 7
      // 053: astore 6
      // 055: aload 7
      // 057: ldc "Connection"
      // 059: ldc "close"
      // 05b: invokevirtual java/net/HttpURLConnection.setRequestProperty (Ljava/lang/String;Ljava/lang/String;)V
      // 05e: aload 7
      // 060: astore 4
      // 062: aload 7
      // 064: astore 5
      // 066: aload 7
      // 068: astore 6
      // 06a: aload 7
      // 06c: invokevirtual java/net/HttpURLConnection.connect ()V
      // 06f: aload 7
      // 071: astore 4
      // 073: aload 7
      // 075: astore 5
      // 077: aload 7
      // 079: astore 6
      // 07b: aload 7
      // 07d: invokestatic com/efs/sdk/base/core/util/b/a.a (Ljava/net/HttpURLConnection;)Lcom/efs/sdk/base/http/HttpResponse;
      // 080: astore 9
      // 082: aload 7
      // 084: invokestatic com/efs/sdk/base/core/util/b/a.b (Ljava/net/HttpURLConnection;)V
      // 087: aload 9
      // 089: astore 4
      // 08b: goto 17c
      // 08e: astore 6
      // 090: aload 4
      // 092: astore 7
      // 094: new java/lang/StringBuilder
      // 097: astore 5
      // 099: aload 4
      // 09b: astore 7
      // 09d: aload 5
      // 09f: ldc "get request '"
      // 0a1: invokespecial java/lang/StringBuilder.<init> (Ljava/lang/String;)V
      // 0a4: aload 4
      // 0a6: astore 7
      // 0a8: aload 5
      // 0aa: aload 1
      // 0ab: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0ae: pop
      // 0af: aload 4
      // 0b1: astore 7
      // 0b3: aload 5
      // 0b5: ldc "' error"
      // 0b7: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0ba: pop
      // 0bb: aload 4
      // 0bd: astore 7
      // 0bf: ldc "efs.util.http"
      // 0c1: aload 5
      // 0c3: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 0c6: aload 6
      // 0c8: invokestatic com/efs/sdk/base/core/util/Log.e (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V
      // 0cb: iinc 3 1
      // 0ce: aload 4
      // 0d0: invokestatic com/efs/sdk/base/core/util/b/a.b (Ljava/net/HttpURLConnection;)V
      // 0d3: goto 00b
      // 0d6: astore 6
      // 0d8: aload 5
      // 0da: astore 7
      // 0dc: aload 8
      // 0de: bipush -3
      // 0e0: invokevirtual com/efs/sdk/base/http/HttpResponse.setHttpCode (I)V
      // 0e3: aload 5
      // 0e5: astore 7
      // 0e7: new java/lang/StringBuilder
      // 0ea: astore 4
      // 0ec: aload 5
      // 0ee: astore 7
      // 0f0: aload 4
      // 0f2: ldc "post file '"
      // 0f4: invokespecial java/lang/StringBuilder.<init> (Ljava/lang/String;)V
      // 0f7: aload 5
      // 0f9: astore 7
      // 0fb: aload 4
      // 0fd: aload 1
      // 0fe: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 101: pop
      // 102: aload 5
      // 104: astore 7
      // 106: aload 4
      // 108: ldc "' error"
      // 10a: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 10d: pop
      // 10e: aload 5
      // 110: astore 7
      // 112: ldc "efs.util.http"
      // 114: aload 4
      // 116: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 119: aload 6
      // 11b: invokestatic com/efs/sdk/base/core/util/Log.e (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V
      // 11e: aload 5
      // 120: astore 4
      // 122: goto 0ce
      // 125: astore 5
      // 127: aload 6
      // 129: astore 7
      // 12b: aload 8
      // 12d: bipush -2
      // 12f: invokevirtual com/efs/sdk/base/http/HttpResponse.setHttpCode (I)V
      // 132: aload 6
      // 134: astore 7
      // 136: new java/lang/StringBuilder
      // 139: astore 4
      // 13b: aload 6
      // 13d: astore 7
      // 13f: aload 4
      // 141: ldc "get request '"
      // 143: invokespecial java/lang/StringBuilder.<init> (Ljava/lang/String;)V
      // 146: aload 6
      // 148: astore 7
      // 14a: aload 4
      // 14c: aload 1
      // 14d: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 150: pop
      // 151: aload 6
      // 153: astore 7
      // 155: aload 4
      // 157: ldc "' error， maybe network is disconnect"
      // 159: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 15c: pop
      // 15d: aload 6
      // 15f: astore 7
      // 161: ldc "efs.util.http"
      // 163: aload 4
      // 165: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 168: aload 5
      // 16a: invokestatic com/efs/sdk/base/core/util/Log.e (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V
      // 16d: aload 6
      // 16f: astore 4
      // 171: goto 0ce
      // 174: astore 1
      // 175: aload 7
      // 177: invokestatic com/efs/sdk/base/core/util/b/a.b (Ljava/net/HttpURLConnection;)V
      // 17a: aload 1
      // 17b: athrow
      // 17c: aload 4
      // 17e: aload 1
      // 17f: invokevirtual com/efs/sdk/base/http/HttpResponse.setReqUrl (Ljava/lang/String;)V
      // 182: aload 4
      // 184: areturn
   }

   @Override
   public final HttpResponse post(String var1, Map<String, String> var2, File var3) {
      return a(var1, var2, var3, null);
   }

   @Override
   public final HttpResponse post(String param1, Map<String, String> param2, byte[] param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: new com/efs/sdk/base/http/HttpResponse
      // 003: dup
      // 004: invokespecial com/efs/sdk/base/http/HttpResponse.<init> ()V
      // 007: astore 8
      // 009: aconst_null
      // 00a: astore 10
      // 00c: aconst_null
      // 00d: astore 9
      // 00f: aconst_null
      // 010: astore 4
      // 012: aconst_null
      // 013: astore 5
      // 015: aconst_null
      // 016: astore 7
      // 018: aconst_null
      // 019: astore 11
      // 01b: aload 1
      // 01c: aload 2
      // 01d: invokestatic com/efs/sdk/base/core/util/b/a.a (Ljava/lang/String;Ljava/util/Map;)Ljava/net/HttpURLConnection;
      // 020: astore 2
      // 021: aload 11
      // 023: astore 7
      // 025: aload 10
      // 027: astore 5
      // 029: aload 9
      // 02b: astore 6
      // 02d: aload 2
      // 02e: ldc "POST"
      // 030: invokevirtual java/net/HttpURLConnection.setRequestMethod (Ljava/lang/String;)V
      // 033: aload 11
      // 035: astore 7
      // 037: aload 10
      // 039: astore 5
      // 03b: aload 9
      // 03d: astore 6
      // 03f: aload 2
      // 040: ldc "Connection"
      // 042: ldc "close"
      // 044: invokevirtual java/net/HttpURLConnection.setRequestProperty (Ljava/lang/String;Ljava/lang/String;)V
      // 047: aload 11
      // 049: astore 7
      // 04b: aload 10
      // 04d: astore 5
      // 04f: aload 9
      // 051: astore 6
      // 053: aload 2
      // 054: invokevirtual java/net/HttpURLConnection.getOutputStream ()Ljava/io/OutputStream;
      // 057: astore 4
      // 059: aload 4
      // 05b: astore 7
      // 05d: aload 4
      // 05f: astore 5
      // 061: aload 4
      // 063: astore 6
      // 065: aload 4
      // 067: aload 3
      // 068: invokevirtual java/io/OutputStream.write ([B)V
      // 06b: aload 4
      // 06d: astore 7
      // 06f: aload 4
      // 071: astore 5
      // 073: aload 4
      // 075: astore 6
      // 077: aload 2
      // 078: invokestatic com/efs/sdk/base/core/util/b/a.a (Ljava/net/HttpURLConnection;)Lcom/efs/sdk/base/http/HttpResponse;
      // 07b: astore 9
      // 07d: aload 4
      // 07f: astore 3
      // 080: aload 9
      // 082: astore 4
      // 084: aload 3
      // 085: invokestatic com/efs/sdk/base/core/util/b.a (Ljava/io/Closeable;)V
      // 088: aload 2
      // 089: invokestatic com/efs/sdk/base/core/util/b/a.b (Ljava/net/HttpURLConnection;)V
      // 08c: goto 1c0
      // 08f: astore 6
      // 091: aload 7
      // 093: astore 3
      // 094: goto 0b2
      // 097: astore 6
      // 099: aload 5
      // 09b: astore 3
      // 09c: goto 106
      // 09f: astore 4
      // 0a1: aload 6
      // 0a3: astore 3
      // 0a4: aload 4
      // 0a6: astore 6
      // 0a8: goto 166
      // 0ab: astore 6
      // 0ad: aconst_null
      // 0ae: astore 2
      // 0af: aload 4
      // 0b1: astore 3
      // 0b2: aload 3
      // 0b3: astore 5
      // 0b5: aload 2
      // 0b6: astore 4
      // 0b8: new java/lang/StringBuilder
      // 0bb: astore 7
      // 0bd: aload 3
      // 0be: astore 5
      // 0c0: aload 2
      // 0c1: astore 4
      // 0c3: aload 7
      // 0c5: ldc_w "post data '"
      // 0c8: invokespecial java/lang/StringBuilder.<init> (Ljava/lang/String;)V
      // 0cb: aload 3
      // 0cc: astore 5
      // 0ce: aload 2
      // 0cf: astore 4
      // 0d1: aload 7
      // 0d3: aload 1
      // 0d4: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0d7: pop
      // 0d8: aload 3
      // 0d9: astore 5
      // 0db: aload 2
      // 0dc: astore 4
      // 0de: aload 7
      // 0e0: ldc "' error"
      // 0e2: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0e5: pop
      // 0e6: aload 3
      // 0e7: astore 5
      // 0e9: aload 2
      // 0ea: astore 4
      // 0ec: ldc "efs.util.http"
      // 0ee: aload 7
      // 0f0: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 0f3: aload 6
      // 0f5: invokestatic com/efs/sdk/base/core/util/Log.e (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V
      // 0f8: aload 8
      // 0fa: astore 4
      // 0fc: goto 084
      // 0ff: astore 6
      // 101: aconst_null
      // 102: astore 2
      // 103: aload 5
      // 105: astore 3
      // 106: aload 3
      // 107: astore 5
      // 109: aload 2
      // 10a: astore 4
      // 10c: aload 8
      // 10e: bipush -3
      // 110: invokevirtual com/efs/sdk/base/http/HttpResponse.setHttpCode (I)V
      // 113: aload 3
      // 114: astore 5
      // 116: aload 2
      // 117: astore 4
      // 119: new java/lang/StringBuilder
      // 11c: astore 7
      // 11e: aload 3
      // 11f: astore 5
      // 121: aload 2
      // 122: astore 4
      // 124: aload 7
      // 126: ldc "post file '"
      // 128: invokespecial java/lang/StringBuilder.<init> (Ljava/lang/String;)V
      // 12b: aload 3
      // 12c: astore 5
      // 12e: aload 2
      // 12f: astore 4
      // 131: aload 7
      // 133: aload 1
      // 134: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 137: pop
      // 138: aload 3
      // 139: astore 5
      // 13b: aload 2
      // 13c: astore 4
      // 13e: aload 7
      // 140: ldc "' error"
      // 142: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 145: pop
      // 146: aload 3
      // 147: astore 5
      // 149: aload 2
      // 14a: astore 4
      // 14c: ldc "efs.util.http"
      // 14e: aload 7
      // 150: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 153: aload 6
      // 155: invokestatic com/efs/sdk/base/core/util/Log.e (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V
      // 158: aload 8
      // 15a: astore 4
      // 15c: goto 084
      // 15f: astore 6
      // 161: aconst_null
      // 162: astore 2
      // 163: aload 7
      // 165: astore 3
      // 166: aload 3
      // 167: astore 5
      // 169: aload 2
      // 16a: astore 4
      // 16c: aload 8
      // 16e: bipush -2
      // 170: invokevirtual com/efs/sdk/base/http/HttpResponse.setHttpCode (I)V
      // 173: aload 3
      // 174: astore 5
      // 176: aload 2
      // 177: astore 4
      // 179: new java/lang/StringBuilder
      // 17c: astore 7
      // 17e: aload 3
      // 17f: astore 5
      // 181: aload 2
      // 182: astore 4
      // 184: aload 7
      // 186: ldc_w "post data to '"
      // 189: invokespecial java/lang/StringBuilder.<init> (Ljava/lang/String;)V
      // 18c: aload 3
      // 18d: astore 5
      // 18f: aload 2
      // 190: astore 4
      // 192: aload 7
      // 194: aload 1
      // 195: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 198: pop
      // 199: aload 3
      // 19a: astore 5
      // 19c: aload 2
      // 19d: astore 4
      // 19f: aload 7
      // 1a1: ldc "' error， maybe network is disconnect"
      // 1a3: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 1a6: pop
      // 1a7: aload 3
      // 1a8: astore 5
      // 1aa: aload 2
      // 1ab: astore 4
      // 1ad: ldc "efs.util.http"
      // 1af: aload 7
      // 1b1: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 1b4: aload 6
      // 1b6: invokestatic com/efs/sdk/base/core/util/Log.e (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V
      // 1b9: aload 8
      // 1bb: astore 4
      // 1bd: goto 084
      // 1c0: aload 4
      // 1c2: aload 1
      // 1c3: invokevirtual com/efs/sdk/base/http/HttpResponse.setReqUrl (Ljava/lang/String;)V
      // 1c6: aload 4
      // 1c8: areturn
      // 1c9: astore 1
      // 1ca: aload 5
      // 1cc: invokestatic com/efs/sdk/base/core/util/b.a (Ljava/io/Closeable;)V
      // 1cf: aload 4
      // 1d1: invokestatic com/efs/sdk/base/core/util/b/a.b (Ljava/net/HttpURLConnection;)V
      // 1d4: aload 1
      // 1d5: athrow
   }

   @Override
   public final HttpResponse postAsFile(String var1, Map<String, String> var2, byte[] var3) {
      return a(var1, var2, null, var3);
   }

   static final class a {
      private static final com.efs.sdk.base.core.util.b.a a = new com.efs.sdk.base.core.util.b.a((byte)0);
   }
}
