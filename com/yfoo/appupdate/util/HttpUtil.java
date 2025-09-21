package com.yfoo.appupdate.util;

import android.os.Handler;
import android.os.Message;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.util.Map;

public class HttpUtil {
   private final HttpUtil.MainHandler mainHandler = new HttpUtil.MainHandler();

   public static String URLDecoder(String var0, String var1) {
      try {
         return URLDecoder.decode(var0, var1);
      } catch (UnsupportedEncodingException var2) {
         return "";
      }
   }

   public static String URLEncoder(String var0, String var1) {
      try {
         return URLEncoder.encode(var0, var1);
      } catch (UnsupportedEncodingException var2) {
         return "";
      }
   }

   public void get(String var1, HttpUtil.CallBack var2) {
      if (var1.length() == 0) {
         LogUtil.E("HttpUtil", "url length null");
      } else if (var1.contains("http")) {
         new Thread(
               new Runnable(this, var1, var2) {
                  final HttpUtil this$0;
                  final HttpUtil.CallBack val$callBack;
                  final String val$link;

                  {
                     this.this$0 = var1;
                     this.val$link = var2;
                     this.val$callBack = var3;
                  }

                  @Override
                  public void run() {
                     // $VF: Couldn't be decompiled
                     // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
                     // java.lang.RuntimeException: parsing failure!
                     //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
                     //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
                     //
                     // Bytecode:
                     // 000: aconst_null
                     // 001: astore 6
                     // 003: aconst_null
                     // 004: astore 3
                     // 005: aconst_null
                     // 006: astore 5
                     // 008: new java/net/URL
                     // 00b: astore 1
                     // 00c: aload 1
                     // 00d: aload 0
                     // 00e: getfield com/yfoo/appupdate/util/HttpUtil$2.val$link Ljava/lang/String;
                     // 011: invokespecial java/net/URL.<init> (Ljava/lang/String;)V
                     // 014: aload 1
                     // 015: invokevirtual java/net/URL.openConnection ()Ljava/net/URLConnection;
                     // 018: checkcast java/net/HttpURLConnection
                     // 01b: astore 1
                     // 01c: aload 6
                     // 01e: astore 2
                     // 01f: aload 1
                     // 020: astore 3
                     // 021: aload 1
                     // 022: ldc "GET"
                     // 024: invokevirtual java/net/HttpURLConnection.setRequestMethod (Ljava/lang/String;)V
                     // 027: aload 6
                     // 029: astore 2
                     // 02a: aload 1
                     // 02b: astore 3
                     // 02c: aload 1
                     // 02d: sipush 5000
                     // 030: invokevirtual java/net/HttpURLConnection.setConnectTimeout (I)V
                     // 033: aload 6
                     // 035: astore 2
                     // 036: aload 1
                     // 037: astore 3
                     // 038: aload 1
                     // 039: sipush 5000
                     // 03c: invokevirtual java/net/HttpURLConnection.setReadTimeout (I)V
                     // 03f: aload 6
                     // 041: astore 2
                     // 042: aload 1
                     // 043: astore 3
                     // 044: aload 1
                     // 045: invokevirtual java/net/HttpURLConnection.getInputStream ()Ljava/io/InputStream;
                     // 048: astore 8
                     // 04a: aload 6
                     // 04c: astore 2
                     // 04d: aload 1
                     // 04e: astore 3
                     // 04f: new java/io/BufferedReader
                     // 052: astore 4
                     // 054: aload 6
                     // 056: astore 2
                     // 057: aload 1
                     // 058: astore 3
                     // 059: new java/io/InputStreamReader
                     // 05c: astore 7
                     // 05e: aload 6
                     // 060: astore 2
                     // 061: aload 1
                     // 062: astore 3
                     // 063: aload 7
                     // 065: aload 8
                     // 067: invokespecial java/io/InputStreamReader.<init> (Ljava/io/InputStream;)V
                     // 06a: aload 6
                     // 06c: astore 2
                     // 06d: aload 1
                     // 06e: astore 3
                     // 06f: aload 4
                     // 071: aload 7
                     // 073: invokespecial java/io/BufferedReader.<init> (Ljava/io/Reader;)V
                     // 076: new java/lang/StringBuilder
                     // 079: astore 3
                     // 07a: aload 3
                     // 07b: invokespecial java/lang/StringBuilder.<init> ()V
                     // 07e: aload 4
                     // 080: invokevirtual java/io/BufferedReader.readLine ()Ljava/lang/String;
                     // 083: astore 2
                     // 084: aload 2
                     // 085: ifnull 091
                     // 088: aload 3
                     // 089: aload 2
                     // 08a: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
                     // 08d: pop
                     // 08e: goto 07e
                     // 091: ldc "mainHandler"
                     // 093: ldc "mainHandler"
                     // 095: invokestatic com/yfoo/appupdate/util/LogUtil.D (Ljava/lang/String;Ljava/lang/String;)V
                     // 098: aload 3
                     // 099: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
                     // 09c: invokevirtual java/lang/String.trim ()Ljava/lang/String;
                     // 09f: astore 3
                     // 0a0: new com/yfoo/appupdate/util/HttpUtil$Holder
                     // 0a3: astore 2
                     // 0a4: aload 2
                     // 0a5: invokespecial com/yfoo/appupdate/util/HttpUtil$Holder.<init> ()V
                     // 0a8: aload 2
                     // 0a9: aload 0
                     // 0aa: getfield com/yfoo/appupdate/util/HttpUtil$2.val$callBack Lcom/yfoo/appupdate/util/HttpUtil$CallBack;
                     // 0ad: invokestatic com/yfoo/appupdate/util/HttpUtil$Holder.access$002 (Lcom/yfoo/appupdate/util/HttpUtil$Holder;Lcom/yfoo/appupdate/util/HttpUtil$CallBack;)Lcom/yfoo/appupdate/util/HttpUtil$CallBack;
                     // 0b0: pop
                     // 0b1: aload 2
                     // 0b2: aload 3
                     // 0b3: invokestatic com/yfoo/appupdate/util/HttpUtil$Holder.access$102 (Lcom/yfoo/appupdate/util/HttpUtil$Holder;Ljava/lang/String;)Ljava/lang/String;
                     // 0b6: pop
                     // 0b7: aload 0
                     // 0b8: getfield com/yfoo/appupdate/util/HttpUtil$2.this$0 Lcom/yfoo/appupdate/util/HttpUtil;
                     // 0bb: invokestatic com/yfoo/appupdate/util/HttpUtil.access$200 (Lcom/yfoo/appupdate/util/HttpUtil;)Lcom/yfoo/appupdate/util/HttpUtil$MainHandler;
                     // 0be: bipush 0
                     // 0bf: aload 2
                     // 0c0: invokevirtual com/yfoo/appupdate/util/HttpUtil$MainHandler.obtainMessage (ILjava/lang/Object;)Landroid/os/Message;
                     // 0c3: astore 2
                     // 0c4: aload 0
                     // 0c5: getfield com/yfoo/appupdate/util/HttpUtil$2.this$0 Lcom/yfoo/appupdate/util/HttpUtil;
                     // 0c8: invokestatic com/yfoo/appupdate/util/HttpUtil.access$200 (Lcom/yfoo/appupdate/util/HttpUtil;)Lcom/yfoo/appupdate/util/HttpUtil$MainHandler;
                     // 0cb: aload 2
                     // 0cc: invokevirtual com/yfoo/appupdate/util/HttpUtil$MainHandler.sendMessage (Landroid/os/Message;)Z
                     // 0cf: pop
                     // 0d0: aload 4
                     // 0d2: invokevirtual java/io/BufferedReader.close ()V
                     // 0d5: goto 0dd
                     // 0d8: astore 2
                     // 0d9: aload 2
                     // 0da: invokevirtual java/io/IOException.printStackTrace ()V
                     // 0dd: aload 1
                     // 0de: ifnull 129
                     // 0e1: goto 125
                     // 0e4: astore 2
                     // 0e5: aload 4
                     // 0e7: astore 3
                     // 0e8: goto 133
                     // 0eb: astore 2
                     // 0ec: aload 4
                     // 0ee: astore 5
                     // 0f0: aload 2
                     // 0f1: astore 4
                     // 0f3: goto 105
                     // 0f6: astore 4
                     // 0f8: goto 105
                     // 0fb: astore 2
                     // 0fc: aconst_null
                     // 0fd: astore 1
                     // 0fe: goto 133
                     // 101: astore 4
                     // 103: aconst_null
                     // 104: astore 1
                     // 105: aload 5
                     // 107: astore 2
                     // 108: aload 1
                     // 109: astore 3
                     // 10a: aload 4
                     // 10c: invokevirtual java/io/IOException.printStackTrace ()V
                     // 10f: aload 5
                     // 111: ifnull 121
                     // 114: aload 5
                     // 116: invokevirtual java/io/BufferedReader.close ()V
                     // 119: goto 121
                     // 11c: astore 2
                     // 11d: aload 2
                     // 11e: invokevirtual java/io/IOException.printStackTrace ()V
                     // 121: aload 1
                     // 122: ifnull 129
                     // 125: aload 1
                     // 126: invokevirtual java/net/HttpURLConnection.disconnect ()V
                     // 129: return
                     // 12a: astore 4
                     // 12c: aload 3
                     // 12d: astore 1
                     // 12e: aload 2
                     // 12f: astore 3
                     // 130: aload 4
                     // 132: astore 2
                     // 133: aload 3
                     // 134: ifnull 143
                     // 137: aload 3
                     // 138: invokevirtual java/io/BufferedReader.close ()V
                     // 13b: goto 143
                     // 13e: astore 3
                     // 13f: aload 3
                     // 140: invokevirtual java/io/IOException.printStackTrace ()V
                     // 143: aload 1
                     // 144: ifnull 14b
                     // 147: aload 1
                     // 148: invokevirtual java/net/HttpURLConnection.disconnect ()V
                     // 14b: aload 2
                     // 14c: athrow
                  }
               }
            )
            .start();
      }
   }

   public void get(String var1, Map<String, String> var2, HttpUtil.CallBack var3) {
      if (var1.length() != 0) {
         new Thread(
               new Runnable(this, var1, var2, var3) {
                  final HttpUtil this$0;
                  final HttpUtil.CallBack val$callBack;
                  final String val$link;
                  final Map val$map;

                  {
                     this.this$0 = var1;
                     this.val$link = var2;
                     this.val$map = var3;
                     this.val$callBack = var4;
                  }

                  @Override
                  public void run() {
                     // $VF: Couldn't be decompiled
                     // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
                     // java.lang.RuntimeException: parsing failure!
                     //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
                     //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
                     //
                     // Bytecode:
                     // 000: aconst_null
                     // 001: astore 4
                     // 003: aconst_null
                     // 004: astore 2
                     // 005: aconst_null
                     // 006: astore 6
                     // 008: new java/net/URL
                     // 00b: astore 1
                     // 00c: aload 1
                     // 00d: aload 0
                     // 00e: getfield com/yfoo/appupdate/util/HttpUtil$1.val$link Ljava/lang/String;
                     // 011: invokespecial java/net/URL.<init> (Ljava/lang/String;)V
                     // 014: aload 1
                     // 015: invokevirtual java/net/URL.openConnection ()Ljava/net/URLConnection;
                     // 018: checkcast java/net/HttpURLConnection
                     // 01b: astore 1
                     // 01c: aload 4
                     // 01e: astore 2
                     // 01f: aload 1
                     // 020: astore 3
                     // 021: aload 1
                     // 022: ldc "GET"
                     // 024: invokevirtual java/net/HttpURLConnection.setRequestMethod (Ljava/lang/String;)V
                     // 027: aload 4
                     // 029: astore 2
                     // 02a: aload 1
                     // 02b: astore 3
                     // 02c: aload 1
                     // 02d: sipush 5000
                     // 030: invokevirtual java/net/HttpURLConnection.setConnectTimeout (I)V
                     // 033: aload 4
                     // 035: astore 2
                     // 036: aload 1
                     // 037: astore 3
                     // 038: aload 1
                     // 039: sipush 5000
                     // 03c: invokevirtual java/net/HttpURLConnection.setReadTimeout (I)V
                     // 03f: aload 4
                     // 041: astore 2
                     // 042: aload 1
                     // 043: astore 3
                     // 044: aload 0
                     // 045: getfield com/yfoo/appupdate/util/HttpUtil$1.val$map Ljava/util/Map;
                     // 048: astore 5
                     // 04a: aload 5
                     // 04c: ifnull 09e
                     // 04f: aload 4
                     // 051: astore 2
                     // 052: aload 1
                     // 053: astore 3
                     // 054: aload 5
                     // 056: invokeinterface java/util/Map.keySet ()Ljava/util/Set; 1
                     // 05b: invokeinterface java/util/Set.iterator ()Ljava/util/Iterator; 1
                     // 060: astore 5
                     // 062: aload 4
                     // 064: astore 2
                     // 065: aload 1
                     // 066: astore 3
                     // 067: aload 5
                     // 069: invokeinterface java/util/Iterator.hasNext ()Z 1
                     // 06e: ifeq 09e
                     // 071: aload 4
                     // 073: astore 2
                     // 074: aload 1
                     // 075: astore 3
                     // 076: aload 5
                     // 078: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
                     // 07d: checkcast java/lang/String
                     // 080: astore 7
                     // 082: aload 4
                     // 084: astore 2
                     // 085: aload 1
                     // 086: astore 3
                     // 087: aload 1
                     // 088: aload 7
                     // 08a: aload 0
                     // 08b: getfield com/yfoo/appupdate/util/HttpUtil$1.val$map Ljava/util/Map;
                     // 08e: aload 7
                     // 090: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
                     // 095: checkcast java/lang/String
                     // 098: invokevirtual java/net/HttpURLConnection.addRequestProperty (Ljava/lang/String;Ljava/lang/String;)V
                     // 09b: goto 062
                     // 09e: aload 4
                     // 0a0: astore 2
                     // 0a1: aload 1
                     // 0a2: astore 3
                     // 0a3: aload 1
                     // 0a4: invokevirtual java/net/HttpURLConnection.getInputStream ()Ljava/io/InputStream;
                     // 0a7: astore 5
                     // 0a9: aload 4
                     // 0ab: astore 2
                     // 0ac: aload 1
                     // 0ad: astore 3
                     // 0ae: new java/io/InputStreamReader
                     // 0b1: astore 7
                     // 0b3: aload 4
                     // 0b5: astore 2
                     // 0b6: aload 1
                     // 0b7: astore 3
                     // 0b8: aload 7
                     // 0ba: aload 5
                     // 0bc: invokespecial java/io/InputStreamReader.<init> (Ljava/io/InputStream;)V
                     // 0bf: aload 4
                     // 0c1: astore 2
                     // 0c2: aload 1
                     // 0c3: astore 3
                     // 0c4: new java/io/BufferedReader
                     // 0c7: dup
                     // 0c8: aload 7
                     // 0ca: invokespecial java/io/BufferedReader.<init> (Ljava/io/Reader;)V
                     // 0cd: astore 4
                     // 0cf: new java/lang/StringBuilder
                     // 0d2: astore 3
                     // 0d3: aload 3
                     // 0d4: invokespecial java/lang/StringBuilder.<init> ()V
                     // 0d7: aload 4
                     // 0d9: invokevirtual java/io/BufferedReader.readLine ()Ljava/lang/String;
                     // 0dc: astore 2
                     // 0dd: aload 2
                     // 0de: ifnull 0ea
                     // 0e1: aload 3
                     // 0e2: aload 2
                     // 0e3: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
                     // 0e6: pop
                     // 0e7: goto 0d7
                     // 0ea: aload 3
                     // 0eb: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
                     // 0ee: invokevirtual java/lang/String.trim ()Ljava/lang/String;
                     // 0f1: astore 3
                     // 0f2: new com/yfoo/appupdate/util/HttpUtil$Holder
                     // 0f5: astore 2
                     // 0f6: aload 2
                     // 0f7: invokespecial com/yfoo/appupdate/util/HttpUtil$Holder.<init> ()V
                     // 0fa: aload 2
                     // 0fb: aload 0
                     // 0fc: getfield com/yfoo/appupdate/util/HttpUtil$1.val$callBack Lcom/yfoo/appupdate/util/HttpUtil$CallBack;
                     // 0ff: invokestatic com/yfoo/appupdate/util/HttpUtil$Holder.access$002 (Lcom/yfoo/appupdate/util/HttpUtil$Holder;Lcom/yfoo/appupdate/util/HttpUtil$CallBack;)Lcom/yfoo/appupdate/util/HttpUtil$CallBack;
                     // 102: pop
                     // 103: aload 2
                     // 104: aload 3
                     // 105: invokestatic com/yfoo/appupdate/util/HttpUtil$Holder.access$102 (Lcom/yfoo/appupdate/util/HttpUtil$Holder;Ljava/lang/String;)Ljava/lang/String;
                     // 108: pop
                     // 109: aload 0
                     // 10a: getfield com/yfoo/appupdate/util/HttpUtil$1.this$0 Lcom/yfoo/appupdate/util/HttpUtil;
                     // 10d: invokestatic com/yfoo/appupdate/util/HttpUtil.access$200 (Lcom/yfoo/appupdate/util/HttpUtil;)Lcom/yfoo/appupdate/util/HttpUtil$MainHandler;
                     // 110: bipush 0
                     // 111: aload 2
                     // 112: invokevirtual com/yfoo/appupdate/util/HttpUtil$MainHandler.obtainMessage (ILjava/lang/Object;)Landroid/os/Message;
                     // 115: astore 2
                     // 116: aload 0
                     // 117: getfield com/yfoo/appupdate/util/HttpUtil$1.this$0 Lcom/yfoo/appupdate/util/HttpUtil;
                     // 11a: invokestatic com/yfoo/appupdate/util/HttpUtil.access$200 (Lcom/yfoo/appupdate/util/HttpUtil;)Lcom/yfoo/appupdate/util/HttpUtil$MainHandler;
                     // 11d: aload 2
                     // 11e: invokevirtual com/yfoo/appupdate/util/HttpUtil$MainHandler.sendMessage (Landroid/os/Message;)Z
                     // 121: pop
                     // 122: aload 4
                     // 124: invokevirtual java/io/BufferedReader.close ()V
                     // 127: goto 12f
                     // 12a: astore 2
                     // 12b: aload 2
                     // 12c: invokevirtual java/io/IOException.printStackTrace ()V
                     // 12f: aload 1
                     // 130: ifnull 181
                     // 133: goto 17d
                     // 136: astore 3
                     // 137: aload 4
                     // 139: astore 2
                     // 13a: aload 3
                     // 13b: astore 4
                     // 13d: goto 186
                     // 140: astore 5
                     // 142: goto 15d
                     // 145: astore 5
                     // 147: aload 6
                     // 149: astore 4
                     // 14b: goto 15d
                     // 14e: astore 4
                     // 150: aconst_null
                     // 151: astore 1
                     // 152: goto 186
                     // 155: astore 5
                     // 157: aconst_null
                     // 158: astore 1
                     // 159: aload 6
                     // 15b: astore 4
                     // 15d: aload 4
                     // 15f: astore 2
                     // 160: aload 1
                     // 161: astore 3
                     // 162: aload 5
                     // 164: invokevirtual java/io/IOException.printStackTrace ()V
                     // 167: aload 4
                     // 169: ifnull 179
                     // 16c: aload 4
                     // 16e: invokevirtual java/io/BufferedReader.close ()V
                     // 171: goto 179
                     // 174: astore 2
                     // 175: aload 2
                     // 176: invokevirtual java/io/IOException.printStackTrace ()V
                     // 179: aload 1
                     // 17a: ifnull 181
                     // 17d: aload 1
                     // 17e: invokevirtual java/net/HttpURLConnection.disconnect ()V
                     // 181: return
                     // 182: astore 4
                     // 184: aload 3
                     // 185: astore 1
                     // 186: aload 2
                     // 187: ifnull 196
                     // 18a: aload 2
                     // 18b: invokevirtual java/io/BufferedReader.close ()V
                     // 18e: goto 196
                     // 191: astore 2
                     // 192: aload 2
                     // 193: invokevirtual java/io/IOException.printStackTrace ()V
                     // 196: aload 1
                     // 197: ifnull 19e
                     // 19a: aload 1
                     // 19b: invokevirtual java/net/HttpURLConnection.disconnect ()V
                     // 19e: aload 4
                     // 1a0: athrow
                  }
               }
            )
            .start();
      }
   }

   public interface CallBack {
      void onCallBack(String var1);
   }

   public static class Holder {
      private String body;
      private HttpUtil.CallBack callBack;
   }

   static class MainHandler extends Handler {
      public void handleMessage(Message var1) {
         HttpUtil.Holder var2 = (HttpUtil.Holder)var1.obj;
         var2.callBack.onCallBack(var2.body);
         LogUtil.D("mainHandler", "onCallBack");
      }
   }
}
