package com.drake.net.utils

import com.drake.net.Net
import java.io.InputStream
import java.security.KeyStore
import javax.net.ssl.KeyManager
import javax.net.ssl.KeyManagerFactory
import javax.net.ssl.TrustManager
import javax.net.ssl.X509TrustManager

internal fun chooseTrustManager(trustManagers: Array<TrustManager>): X509TrustManager? {
   var var2: Int = var0.length;

   for (int var1 = 0; var1 < var2; var1++) {
      var var3: TrustManager = var0[var1];
      if (var0[var1] is X509TrustManager) {
         return var3 as X509TrustManager;
      }
   }

   return null;
}

internal fun prepareKeyManager(bksFile: InputStream?, password: String?): Array<KeyManager>? {
   if (var0 != null && var1 != null) {
      try {
         var var2: KeyStore = KeyStore.getInstance("BKS");
         var var3: CharArray = var1.toCharArray();
         var2.load(var0, var3);
         var var5: KeyManagerFactory = KeyManagerFactory.getInstance(KeyManagerFactory.getDefaultAlgorithm());
         var var6: CharArray = var1.toCharArray();
         var5.init(var2, var6);
         return var5.getKeyManagers();
      } catch (Exception var4) {
         Net.debug(var4);
      }
   }

   return null;
}

internal fun prepareTrustManager(vararg certificates: InputStream?): Array<TrustManager>? {
   // $VF: Couldn't be decompiled
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   // java.lang.RuntimeException: parsing failure!
   //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
   //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.createStatement(DomHelper.java:27)
   //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:157)
   //
   // Bytecode:
   // 00: aload 0
   // 01: ldc "certificates"
   // 03: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNullParameter (Ljava/lang/Object;Ljava/lang/String;)V
   // 06: aload 0
   // 07: arraylength
   // 08: istore 1
   // 09: bipush 0
   // 0a: istore 2
   // 0b: iload 1
   // 0c: ifne 14
   // 0f: bipush 1
   // 10: istore 1
   // 11: goto 16
   // 14: bipush 0
   // 15: istore 1
   // 16: iload 1
   // 17: ifeq 1c
   // 1a: aconst_null
   // 1b: areturn
   // 1c: ldc "X.509"
   // 1e: invokestatic java/security/cert/CertificateFactory.getInstance (Ljava/lang/String;)Ljava/security/cert/CertificateFactory;
   // 21: astore 5
   // 23: invokestatic java/security/KeyStore.getDefaultType ()Ljava/lang/String;
   // 26: invokestatic java/security/KeyStore.getInstance (Ljava/lang/String;)Ljava/security/KeyStore;
   // 29: astore 4
   // 2b: aload 4
   // 2d: aconst_null
   // 2e: invokevirtual java/security/KeyStore.load (Ljava/security/KeyStore$LoadStoreParameter;)V
   // 31: aload 0
   // 32: arraylength
   // 33: istore 3
   // 34: iload 2
   // 35: istore 1
   // 36: iload 1
   // 37: iload 3
   // 38: if_icmpge 6a
   // 3b: aload 0
   // 3c: iload 1
   // 3d: aaload
   // 3e: astore 6
   // 40: aload 4
   // 42: iload 1
   // 43: invokestatic java/lang/String.valueOf (I)Ljava/lang/String;
   // 46: aload 5
   // 48: aload 6
   // 4a: invokevirtual java/security/cert/CertificateFactory.generateCertificate (Ljava/io/InputStream;)Ljava/security/cert/Certificate;
   // 4d: invokevirtual java/security/KeyStore.setCertificateEntry (Ljava/lang/String;Ljava/security/cert/Certificate;)V
   // 50: aload 6
   // 52: ifnull 64
   // 55: aload 6
   // 57: invokevirtual java/io/InputStream.close ()V
   // 5a: goto 64
   // 5d: astore 6
   // 5f: aload 6
   // 61: invokestatic com/drake/net/Net.debug (Ljava/lang/Object;)V
   // 64: iinc 1 1
   // 67: goto 36
   // 6a: invokestatic javax/net/ssl/TrustManagerFactory.getDefaultAlgorithm ()Ljava/lang/String;
   // 6d: invokestatic javax/net/ssl/TrustManagerFactory.getInstance (Ljava/lang/String;)Ljavax/net/ssl/TrustManagerFactory;
   // 70: astore 0
   // 71: aload 0
   // 72: aload 4
   // 74: invokevirtual javax/net/ssl/TrustManagerFactory.init (Ljava/security/KeyStore;)V
   // 77: aload 0
   // 78: invokevirtual javax/net/ssl/TrustManagerFactory.getTrustManagers ()[Ljavax/net/ssl/TrustManager;
   // 7b: astore 0
   // 7c: aload 0
   // 7d: areturn
   // 7e: astore 0
   // 7f: aload 0
   // 80: invokestatic com/drake/net/Net.debug (Ljava/lang/Object;)V
   // 83: aconst_null
   // 84: areturn
}

