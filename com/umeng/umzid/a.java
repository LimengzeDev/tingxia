package com.umeng.umzid;

import android.content.Context;
import android.content.SharedPreferences;

public class a {
   public static SharedPreferences a(Context var0) {
      return var0 != null ? var0.getSharedPreferences("umzid_general_config", 0) : null;
   }

   public static String a(String param0, String param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: ldc com/umeng/umzid/a
      // 02: astore 3
      // 03: aload 3
      // 04: monitorenter
      // 05: new java/net/URL
      // 08: astore 4
      // 0a: aload 4
      // 0c: aload 0
      // 0d: invokespecial java/net/URL.<init> (Ljava/lang/String;)V
      // 10: aload 4
      // 12: invokevirtual java/net/URL.openConnection ()Ljava/net/URLConnection;
      // 15: checkcast javax/net/ssl/HttpsURLConnection
      // 18: astore 0
      // 19: new com/umeng/umzid/a$a
      // 1c: astore 4
      // 1e: aload 4
      // 20: invokespecial com/umeng/umzid/a$a.<init> ()V
      // 23: aload 0
      // 24: aload 4
      // 26: invokevirtual javax/net/ssl/HttpsURLConnection.setHostnameVerifier (Ljavax/net/ssl/HostnameVerifier;)V
      // 29: ldc "TLS"
      // 2b: invokestatic javax/net/ssl/SSLContext.getInstance (Ljava/lang/String;)Ljavax/net/ssl/SSLContext;
      // 2e: astore 4
      // 30: new java/security/SecureRandom
      // 33: astore 5
      // 35: aload 5
      // 37: invokespecial java/security/SecureRandom.<init> ()V
      // 3a: aload 4
      // 3c: aconst_null
      // 3d: aconst_null
      // 3e: aload 5
      // 40: invokevirtual javax/net/ssl/SSLContext.init ([Ljavax/net/ssl/KeyManager;[Ljavax/net/ssl/TrustManager;Ljava/security/SecureRandom;)V
      // 43: aload 0
      // 44: aload 4
      // 46: invokevirtual javax/net/ssl/SSLContext.getSocketFactory ()Ljavax/net/ssl/SSLSocketFactory;
      // 49: invokevirtual javax/net/ssl/HttpsURLConnection.setSSLSocketFactory (Ljavax/net/ssl/SSLSocketFactory;)V
      // 4c: aload 0
      // 4d: ldc "Content-Type"
      // 4f: ldc "application/json"
      // 51: invokevirtual javax/net/ssl/HttpsURLConnection.setRequestProperty (Ljava/lang/String;Ljava/lang/String;)V
      // 54: aload 0
      // 55: sipush 30000
      // 58: invokevirtual javax/net/ssl/HttpsURLConnection.setConnectTimeout (I)V
      // 5b: aload 0
      // 5c: sipush 30000
      // 5f: invokevirtual javax/net/ssl/HttpsURLConnection.setReadTimeout (I)V
      // 62: aload 0
      // 63: ldc "POST"
      // 65: invokevirtual javax/net/ssl/HttpsURLConnection.setRequestMethod (Ljava/lang/String;)V
      // 68: aload 0
      // 69: bipush 1
      // 6a: invokevirtual javax/net/ssl/HttpsURLConnection.setDoOutput (Z)V
      // 6d: aload 0
      // 6e: bipush 1
      // 6f: invokevirtual javax/net/ssl/HttpsURLConnection.setDoInput (Z)V
      // 72: aload 0
      // 73: invokevirtual javax/net/ssl/HttpsURLConnection.getOutputStream ()Ljava/io/OutputStream;
      // 76: astore 4
      // 78: aload 4
      // 7a: aload 1
      // 7b: invokevirtual java/lang/String.getBytes ()[B
      // 7e: invokevirtual java/io/OutputStream.write ([B)V
      // 81: aload 4
      // 83: invokevirtual java/io/OutputStream.flush ()V
      // 86: aload 4
      // 88: invokevirtual java/io/OutputStream.close ()V
      // 8b: aload 0
      // 8c: invokevirtual javax/net/ssl/HttpsURLConnection.getResponseCode ()I
      // 8f: sipush 200
      // 92: if_icmpne cb
      // 95: new java/io/InputStreamReader
      // 98: astore 1
      // 99: aload 1
      // 9a: aload 0
      // 9b: invokevirtual javax/net/ssl/HttpsURLConnection.getInputStream ()Ljava/io/InputStream;
      // 9e: invokespecial java/io/InputStreamReader.<init> (Ljava/io/InputStream;)V
      // a1: new java/lang/StringBuffer
      // a4: astore 0
      // a5: aload 0
      // a6: invokespecial java/lang/StringBuffer.<init> ()V
      // a9: aload 1
      // aa: invokevirtual java/io/InputStreamReader.read ()I
      // ad: istore 2
      // ae: iload 2
      // af: bipush -1
      // b0: if_icmpeq bd
      // b3: aload 0
      // b4: iload 2
      // b5: i2c
      // b6: invokevirtual java/lang/StringBuffer.append (C)Ljava/lang/StringBuffer;
      // b9: pop
      // ba: goto a9
      // bd: aload 0
      // be: invokevirtual java/lang/StringBuffer.toString ()Ljava/lang/String;
      // c1: astore 0
      // c2: aload 3
      // c3: monitorexit
      // c4: aload 0
      // c5: areturn
      // c6: astore 0
      // c7: aload 3
      // c8: monitorexit
      // c9: aload 0
      // ca: athrow
      // cb: aload 3
      // cc: monitorexit
      // cd: aconst_null
      // ce: areturn
      // cf: astore 0
      // d0: goto cb
   }
}
