package com.one.yfoo.host.utils;

public class HttpClient {
   public static String doGet(String param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aconst_null
      // 001: astore 7
      // 003: aconst_null
      // 004: astore 4
      // 006: new java/net/URL
      // 009: astore 1
      // 00a: aload 1
      // 00b: aload 0
      // 00c: invokespecial java/net/URL.<init> (Ljava/lang/String;)V
      // 00f: aload 1
      // 010: invokevirtual java/net/URL.openConnection ()Ljava/net/URLConnection;
      // 013: checkcast java/net/HttpURLConnection
      // 016: astore 0
      // 017: aload 0
      // 018: ldc "GET"
      // 01a: invokevirtual java/net/HttpURLConnection.setRequestMethod (Ljava/lang/String;)V
      // 01d: aload 0
      // 01e: sipush 5000
      // 021: invokevirtual java/net/HttpURLConnection.setConnectTimeout (I)V
      // 024: aload 0
      // 025: sipush 5000
      // 028: invokevirtual java/net/HttpURLConnection.setReadTimeout (I)V
      // 02b: aload 0
      // 02c: invokevirtual java/net/HttpURLConnection.connect ()V
      // 02f: aload 0
      // 030: invokevirtual java/net/HttpURLConnection.getResponseCode ()I
      // 033: sipush 200
      // 036: if_icmpne 0d2
      // 039: aload 0
      // 03a: invokevirtual java/net/HttpURLConnection.getInputStream ()Ljava/io/InputStream;
      // 03d: astore 1
      // 03e: new java/io/BufferedReader
      // 041: astore 5
      // 043: new java/io/InputStreamReader
      // 046: astore 2
      // 047: aload 2
      // 048: aload 1
      // 049: ldc "UTF-8"
      // 04b: invokespecial java/io/InputStreamReader.<init> (Ljava/io/InputStream;Ljava/lang/String;)V
      // 04e: aload 5
      // 050: aload 2
      // 051: invokespecial java/io/BufferedReader.<init> (Ljava/io/Reader;)V
      // 054: aload 1
      // 055: astore 2
      // 056: aload 5
      // 058: astore 3
      // 059: aload 0
      // 05a: astore 4
      // 05c: new java/lang/StringBuffer
      // 05f: astore 8
      // 061: aload 1
      // 062: astore 2
      // 063: aload 5
      // 065: astore 3
      // 066: aload 0
      // 067: astore 4
      // 069: aload 8
      // 06b: invokespecial java/lang/StringBuffer.<init> ()V
      // 06e: aload 1
      // 06f: astore 2
      // 070: aload 5
      // 072: astore 3
      // 073: aload 0
      // 074: astore 4
      // 076: aload 5
      // 078: invokevirtual java/io/BufferedReader.readLine ()Ljava/lang/String;
      // 07b: astore 6
      // 07d: aload 6
      // 07f: ifnull 095
      // 082: aload 1
      // 083: astore 2
      // 084: aload 5
      // 086: astore 3
      // 087: aload 0
      // 088: astore 4
      // 08a: aload 8
      // 08c: aload 6
      // 08e: invokevirtual java/lang/StringBuffer.append (Ljava/lang/String;)Ljava/lang/StringBuffer;
      // 091: pop
      // 092: goto 06e
      // 095: aload 1
      // 096: astore 2
      // 097: aload 5
      // 099: astore 3
      // 09a: aload 0
      // 09b: astore 4
      // 09d: aload 8
      // 09f: invokevirtual java/lang/StringBuffer.toString ()Ljava/lang/String;
      // 0a2: astore 6
      // 0a4: aload 6
      // 0a6: astore 3
      // 0a7: aload 5
      // 0a9: astore 4
      // 0ab: aload 1
      // 0ac: astore 2
      // 0ad: aload 3
      // 0ae: astore 1
      // 0af: goto 0d6
      // 0b2: astore 6
      // 0b4: goto 126
      // 0b7: astore 6
      // 0b9: goto 161
      // 0bc: astore 2
      // 0bd: aconst_null
      // 0be: astore 3
      // 0bf: goto 1a9
      // 0c2: astore 6
      // 0c4: aconst_null
      // 0c5: astore 5
      // 0c7: goto 126
      // 0ca: astore 6
      // 0cc: aconst_null
      // 0cd: astore 5
      // 0cf: goto 161
      // 0d2: aconst_null
      // 0d3: astore 2
      // 0d4: aconst_null
      // 0d5: astore 1
      // 0d6: aload 4
      // 0d8: ifnull 0e8
      // 0db: aload 4
      // 0dd: invokevirtual java/io/BufferedReader.close ()V
      // 0e0: goto 0e8
      // 0e3: astore 3
      // 0e4: aload 3
      // 0e5: invokevirtual java/io/IOException.printStackTrace ()V
      // 0e8: aload 2
      // 0e9: ifnull 0f8
      // 0ec: aload 2
      // 0ed: invokevirtual java/io/InputStream.close ()V
      // 0f0: goto 0f8
      // 0f3: astore 2
      // 0f4: aload 2
      // 0f5: invokevirtual java/io/IOException.printStackTrace ()V
      // 0f8: aload 0
      // 0f9: invokevirtual java/net/HttpURLConnection.disconnect ()V
      // 0fc: aload 1
      // 0fd: astore 0
      // 0fe: goto 19d
      // 101: astore 2
      // 102: aconst_null
      // 103: astore 3
      // 104: aconst_null
      // 105: astore 1
      // 106: goto 1a9
      // 109: astore 6
      // 10b: goto 121
      // 10e: astore 6
      // 110: goto 15c
      // 113: astore 2
      // 114: aconst_null
      // 115: astore 1
      // 116: aconst_null
      // 117: astore 3
      // 118: aload 3
      // 119: astore 0
      // 11a: goto 1a9
      // 11d: astore 6
      // 11f: aconst_null
      // 120: astore 0
      // 121: aconst_null
      // 122: astore 1
      // 123: aconst_null
      // 124: astore 5
      // 126: aload 1
      // 127: astore 2
      // 128: aload 5
      // 12a: astore 3
      // 12b: aload 0
      // 12c: astore 4
      // 12e: aload 6
      // 130: invokevirtual java/io/IOException.printStackTrace ()V
      // 133: aload 5
      // 135: ifnull 145
      // 138: aload 5
      // 13a: invokevirtual java/io/BufferedReader.close ()V
      // 13d: goto 145
      // 140: astore 2
      // 141: aload 2
      // 142: invokevirtual java/io/IOException.printStackTrace ()V
      // 145: aload 0
      // 146: astore 2
      // 147: aload 1
      // 148: ifnull 196
      // 14b: aload 1
      // 14c: invokevirtual java/io/InputStream.close ()V
      // 14f: aload 0
      // 150: astore 2
      // 151: goto 196
      // 154: astore 1
      // 155: goto 190
      // 158: astore 6
      // 15a: aconst_null
      // 15b: astore 0
      // 15c: aconst_null
      // 15d: astore 1
      // 15e: aconst_null
      // 15f: astore 5
      // 161: aload 1
      // 162: astore 2
      // 163: aload 5
      // 165: astore 3
      // 166: aload 0
      // 167: astore 4
      // 169: aload 6
      // 16b: invokevirtual java/net/MalformedURLException.printStackTrace ()V
      // 16e: aload 5
      // 170: ifnull 180
      // 173: aload 5
      // 175: invokevirtual java/io/BufferedReader.close ()V
      // 178: goto 180
      // 17b: astore 2
      // 17c: aload 2
      // 17d: invokevirtual java/io/IOException.printStackTrace ()V
      // 180: aload 0
      // 181: astore 2
      // 182: aload 1
      // 183: ifnull 196
      // 186: aload 1
      // 187: invokevirtual java/io/InputStream.close ()V
      // 18a: aload 0
      // 18b: astore 2
      // 18c: goto 196
      // 18f: astore 1
      // 190: aload 1
      // 191: invokevirtual java/io/IOException.printStackTrace ()V
      // 194: aload 0
      // 195: astore 2
      // 196: aload 2
      // 197: invokevirtual java/net/HttpURLConnection.disconnect ()V
      // 19a: aload 7
      // 19c: astore 0
      // 19d: aload 0
      // 19e: areturn
      // 19f: astore 5
      // 1a1: aload 4
      // 1a3: astore 0
      // 1a4: aload 2
      // 1a5: astore 1
      // 1a6: aload 5
      // 1a8: astore 2
      // 1a9: aload 3
      // 1aa: ifnull 1b9
      // 1ad: aload 3
      // 1ae: invokevirtual java/io/BufferedReader.close ()V
      // 1b1: goto 1b9
      // 1b4: astore 3
      // 1b5: aload 3
      // 1b6: invokevirtual java/io/IOException.printStackTrace ()V
      // 1b9: aload 1
      // 1ba: ifnull 1c9
      // 1bd: aload 1
      // 1be: invokevirtual java/io/InputStream.close ()V
      // 1c1: goto 1c9
      // 1c4: astore 1
      // 1c5: aload 1
      // 1c6: invokevirtual java/io/IOException.printStackTrace ()V
      // 1c9: aload 0
      // 1ca: invokevirtual java/net/HttpURLConnection.disconnect ()V
      // 1cd: aload 2
      // 1ce: athrow
   }

   public static String doPost(String param0, String param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aconst_null
      // 001: astore 9
      // 003: aconst_null
      // 004: astore 4
      // 006: new java/net/URL
      // 009: astore 2
      // 00a: aload 2
      // 00b: aload 0
      // 00c: invokespecial java/net/URL.<init> (Ljava/lang/String;)V
      // 00f: aload 2
      // 010: invokevirtual java/net/URL.openConnection ()Ljava/net/URLConnection;
      // 013: checkcast java/net/HttpURLConnection
      // 016: astore 0
      // 017: aload 0
      // 018: ldc "POST"
      // 01a: invokevirtual java/net/HttpURLConnection.setRequestMethod (Ljava/lang/String;)V
      // 01d: aload 0
      // 01e: sipush 15000
      // 021: invokevirtual java/net/HttpURLConnection.setConnectTimeout (I)V
      // 024: aload 0
      // 025: ldc 60000
      // 027: invokevirtual java/net/HttpURLConnection.setReadTimeout (I)V
      // 02a: aload 0
      // 02b: bipush 1
      // 02c: invokevirtual java/net/HttpURLConnection.setDoOutput (Z)V
      // 02f: aload 0
      // 030: bipush 1
      // 031: invokevirtual java/net/HttpURLConnection.setDoInput (Z)V
      // 034: aload 0
      // 035: ldc "Content-Type"
      // 037: ldc "application/x-www-form-urlencoded"
      // 039: invokevirtual java/net/HttpURLConnection.setRequestProperty (Ljava/lang/String;Ljava/lang/String;)V
      // 03c: aload 0
      // 03d: ldc "Authorization"
      // 03f: ldc "Bearer da3efcbf-0845-4fe3-8aba-ee040be542c0"
      // 041: invokevirtual java/net/HttpURLConnection.setRequestProperty (Ljava/lang/String;Ljava/lang/String;)V
      // 044: aload 0
      // 045: invokevirtual java/net/HttpURLConnection.getOutputStream ()Ljava/io/OutputStream;
      // 048: astore 2
      // 049: aload 2
      // 04a: aload 1
      // 04b: invokevirtual java/lang/String.getBytes ()[B
      // 04e: invokevirtual java/io/OutputStream.write ([B)V
      // 051: aload 0
      // 052: invokevirtual java/net/HttpURLConnection.getResponseCode ()I
      // 055: sipush 200
      // 058: if_icmpne 131
      // 05b: aload 0
      // 05c: invokevirtual java/net/HttpURLConnection.getInputStream ()Ljava/io/InputStream;
      // 05f: astore 1
      // 060: new java/io/BufferedReader
      // 063: astore 7
      // 065: new java/io/InputStreamReader
      // 068: astore 3
      // 069: aload 3
      // 06a: aload 1
      // 06b: ldc "UTF-8"
      // 06d: invokespecial java/io/InputStreamReader.<init> (Ljava/io/InputStream;Ljava/lang/String;)V
      // 070: aload 7
      // 072: aload 3
      // 073: invokespecial java/io/BufferedReader.<init> (Ljava/io/Reader;)V
      // 076: aload 2
      // 077: astore 3
      // 078: aload 7
      // 07a: astore 4
      // 07c: aload 0
      // 07d: astore 5
      // 07f: aload 1
      // 080: astore 6
      // 082: new java/lang/StringBuffer
      // 085: astore 10
      // 087: aload 2
      // 088: astore 3
      // 089: aload 7
      // 08b: astore 4
      // 08d: aload 0
      // 08e: astore 5
      // 090: aload 1
      // 091: astore 6
      // 093: aload 10
      // 095: invokespecial java/lang/StringBuffer.<init> ()V
      // 098: aload 2
      // 099: astore 3
      // 09a: aload 7
      // 09c: astore 4
      // 09e: aload 0
      // 09f: astore 5
      // 0a1: aload 1
      // 0a2: astore 6
      // 0a4: aload 7
      // 0a6: invokevirtual java/io/BufferedReader.readLine ()Ljava/lang/String;
      // 0a9: astore 8
      // 0ab: aload 8
      // 0ad: ifnull 0db
      // 0b0: aload 2
      // 0b1: astore 3
      // 0b2: aload 7
      // 0b4: astore 4
      // 0b6: aload 0
      // 0b7: astore 5
      // 0b9: aload 1
      // 0ba: astore 6
      // 0bc: aload 10
      // 0be: aload 8
      // 0c0: invokevirtual java/lang/StringBuffer.append (Ljava/lang/String;)Ljava/lang/StringBuffer;
      // 0c3: pop
      // 0c4: aload 2
      // 0c5: astore 3
      // 0c6: aload 7
      // 0c8: astore 4
      // 0ca: aload 0
      // 0cb: astore 5
      // 0cd: aload 1
      // 0ce: astore 6
      // 0d0: aload 10
      // 0d2: ldc "\r\n"
      // 0d4: invokevirtual java/lang/StringBuffer.append (Ljava/lang/String;)Ljava/lang/StringBuffer;
      // 0d7: pop
      // 0d8: goto 098
      // 0db: aload 2
      // 0dc: astore 3
      // 0dd: aload 7
      // 0df: astore 4
      // 0e1: aload 0
      // 0e2: astore 5
      // 0e4: aload 1
      // 0e5: astore 6
      // 0e7: aload 10
      // 0e9: invokevirtual java/lang/StringBuffer.toString ()Ljava/lang/String;
      // 0ec: astore 8
      // 0ee: aload 8
      // 0f0: astore 3
      // 0f1: aload 7
      // 0f3: astore 4
      // 0f5: goto 135
      // 0f8: astore 3
      // 0f9: aload 2
      // 0fa: astore 8
      // 0fc: aload 7
      // 0fe: astore 2
      // 0ff: aload 3
      // 100: astore 7
      // 102: goto 1c6
      // 105: astore 3
      // 106: aload 2
      // 107: astore 8
      // 109: aload 7
      // 10b: astore 2
      // 10c: aload 3
      // 10d: astore 7
      // 10f: goto 217
      // 112: astore 3
      // 113: aconst_null
      // 114: astore 4
      // 116: goto 276
      // 119: astore 7
      // 11b: aconst_null
      // 11c: astore 3
      // 11d: aload 2
      // 11e: astore 8
      // 120: aload 3
      // 121: astore 2
      // 122: goto 1c6
      // 125: astore 7
      // 127: aconst_null
      // 128: astore 3
      // 129: aload 2
      // 12a: astore 8
      // 12c: aload 3
      // 12d: astore 2
      // 12e: goto 217
      // 131: aconst_null
      // 132: astore 1
      // 133: aconst_null
      // 134: astore 3
      // 135: aload 4
      // 137: ifnull 149
      // 13a: aload 4
      // 13c: invokevirtual java/io/BufferedReader.close ()V
      // 13f: goto 149
      // 142: astore 4
      // 144: aload 4
      // 146: invokevirtual java/io/IOException.printStackTrace ()V
      // 149: aload 2
      // 14a: ifnull 159
      // 14d: aload 2
      // 14e: invokevirtual java/io/OutputStream.close ()V
      // 151: goto 159
      // 154: astore 2
      // 155: aload 2
      // 156: invokevirtual java/io/IOException.printStackTrace ()V
      // 159: aload 1
      // 15a: ifnull 169
      // 15d: aload 1
      // 15e: invokevirtual java/io/InputStream.close ()V
      // 161: goto 169
      // 164: astore 1
      // 165: aload 1
      // 166: invokevirtual java/io/IOException.printStackTrace ()V
      // 169: aload 0
      // 16a: invokevirtual java/net/HttpURLConnection.disconnect ()V
      // 16d: aload 3
      // 16e: astore 0
      // 16f: goto 267
      // 172: astore 1
      // 173: goto 195
      // 176: astore 7
      // 178: aconst_null
      // 179: astore 1
      // 17a: aconst_null
      // 17b: astore 3
      // 17c: aload 2
      // 17d: astore 8
      // 17f: aload 3
      // 180: astore 2
      // 181: goto 1c6
      // 184: astore 7
      // 186: aconst_null
      // 187: astore 1
      // 188: aconst_null
      // 189: astore 3
      // 18a: aload 2
      // 18b: astore 8
      // 18d: aload 3
      // 18e: astore 2
      // 18f: goto 217
      // 192: astore 1
      // 193: aconst_null
      // 194: astore 2
      // 195: aconst_null
      // 196: astore 4
      // 198: aconst_null
      // 199: astore 5
      // 19b: aload 1
      // 19c: astore 3
      // 19d: aload 5
      // 19f: astore 1
      // 1a0: goto 276
      // 1a3: astore 7
      // 1a5: goto 1bf
      // 1a8: astore 7
      // 1aa: goto 210
      // 1ad: astore 3
      // 1ae: aconst_null
      // 1af: astore 1
      // 1b0: aconst_null
      // 1b1: astore 2
      // 1b2: aload 2
      // 1b3: astore 4
      // 1b5: aload 4
      // 1b7: astore 0
      // 1b8: goto 276
      // 1bb: astore 7
      // 1bd: aconst_null
      // 1be: astore 0
      // 1bf: aconst_null
      // 1c0: astore 1
      // 1c1: aconst_null
      // 1c2: astore 8
      // 1c4: aconst_null
      // 1c5: astore 2
      // 1c6: aload 8
      // 1c8: astore 3
      // 1c9: aload 2
      // 1ca: astore 4
      // 1cc: aload 0
      // 1cd: astore 5
      // 1cf: aload 1
      // 1d0: astore 6
      // 1d2: aload 7
      // 1d4: invokevirtual java/io/IOException.printStackTrace ()V
      // 1d7: aload 2
      // 1d8: ifnull 1e7
      // 1db: aload 2
      // 1dc: invokevirtual java/io/BufferedReader.close ()V
      // 1df: goto 1e7
      // 1e2: astore 2
      // 1e3: aload 2
      // 1e4: invokevirtual java/io/IOException.printStackTrace ()V
      // 1e7: aload 8
      // 1e9: ifnull 1f9
      // 1ec: aload 8
      // 1ee: invokevirtual java/io/OutputStream.close ()V
      // 1f1: goto 1f9
      // 1f4: astore 2
      // 1f5: aload 2
      // 1f6: invokevirtual java/io/IOException.printStackTrace ()V
      // 1f9: aload 0
      // 1fa: astore 2
      // 1fb: aload 1
      // 1fc: ifnull 260
      // 1ff: aload 1
      // 200: invokevirtual java/io/InputStream.close ()V
      // 203: aload 0
      // 204: astore 2
      // 205: goto 260
      // 208: astore 1
      // 209: goto 25a
      // 20c: astore 7
      // 20e: aconst_null
      // 20f: astore 0
      // 210: aconst_null
      // 211: astore 1
      // 212: aconst_null
      // 213: astore 8
      // 215: aconst_null
      // 216: astore 2
      // 217: aload 8
      // 219: astore 3
      // 21a: aload 2
      // 21b: astore 4
      // 21d: aload 0
      // 21e: astore 5
      // 220: aload 1
      // 221: astore 6
      // 223: aload 7
      // 225: invokevirtual java/net/MalformedURLException.printStackTrace ()V
      // 228: aload 2
      // 229: ifnull 238
      // 22c: aload 2
      // 22d: invokevirtual java/io/BufferedReader.close ()V
      // 230: goto 238
      // 233: astore 2
      // 234: aload 2
      // 235: invokevirtual java/io/IOException.printStackTrace ()V
      // 238: aload 8
      // 23a: ifnull 24a
      // 23d: aload 8
      // 23f: invokevirtual java/io/OutputStream.close ()V
      // 242: goto 24a
      // 245: astore 2
      // 246: aload 2
      // 247: invokevirtual java/io/IOException.printStackTrace ()V
      // 24a: aload 0
      // 24b: astore 2
      // 24c: aload 1
      // 24d: ifnull 260
      // 250: aload 1
      // 251: invokevirtual java/io/InputStream.close ()V
      // 254: aload 0
      // 255: astore 2
      // 256: goto 260
      // 259: astore 1
      // 25a: aload 1
      // 25b: invokevirtual java/io/IOException.printStackTrace ()V
      // 25e: aload 0
      // 25f: astore 2
      // 260: aload 2
      // 261: invokevirtual java/net/HttpURLConnection.disconnect ()V
      // 264: aload 9
      // 266: astore 0
      // 267: aload 0
      // 268: areturn
      // 269: astore 7
      // 26b: aload 6
      // 26d: astore 1
      // 26e: aload 5
      // 270: astore 0
      // 271: aload 3
      // 272: astore 2
      // 273: aload 7
      // 275: astore 3
      // 276: aload 4
      // 278: ifnull 28a
      // 27b: aload 4
      // 27d: invokevirtual java/io/BufferedReader.close ()V
      // 280: goto 28a
      // 283: astore 4
      // 285: aload 4
      // 287: invokevirtual java/io/IOException.printStackTrace ()V
      // 28a: aload 2
      // 28b: ifnull 29a
      // 28e: aload 2
      // 28f: invokevirtual java/io/OutputStream.close ()V
      // 292: goto 29a
      // 295: astore 2
      // 296: aload 2
      // 297: invokevirtual java/io/IOException.printStackTrace ()V
      // 29a: aload 1
      // 29b: ifnull 2aa
      // 29e: aload 1
      // 29f: invokevirtual java/io/InputStream.close ()V
      // 2a2: goto 2aa
      // 2a5: astore 1
      // 2a6: aload 1
      // 2a7: invokevirtual java/io/IOException.printStackTrace ()V
      // 2aa: aload 0
      // 2ab: invokevirtual java/net/HttpURLConnection.disconnect ()V
      // 2ae: aload 3
      // 2af: athrow
   }
}
