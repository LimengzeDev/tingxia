package com.uc.crashsdk;

import android.util.SparseArray;
import com.uc.crashsdk.a.h;
import java.io.File;
import java.util.HashMap;
import java.util.Map.Entry;

public class f {
   static final boolean a = true;
   private static final Object b = new Object();
   private static final SparseArray<String> c = new SparseArray();
   private static final Object d = new Object();
   private static boolean e = false;

   static int a() {
      File[] var4 = com.uc.crashsdk.b.d();
      int var0 = 0;
      if (var4 != null) {
         int var3 = var4.length;
         int var1 = 0;
         var0 = 0;

         while (var1 < var3) {
            int var2 = var0;
            if (a(var4[var1].getAbsolutePath(), false)) {
               var2 = var0 + 1;
            }

            var1++;
            var0 = var2;
         }
      }

      return var0;
   }

   private static int a(StringBuffer var0, String var1) {
      int var2 = var0.indexOf(var1);
      byte var3 = 0;
      if (var2 < 0) {
         return 0;
      } else {
         var2 = var0.indexOf("=", var2 + var1.length());
         if (var2 < 0) {
            StringBuilder var8 = new StringBuilder();
            var8.append(var1);
            var8.append(" line not contain '='!");
            com.uc.crashsdk.a.a.b(var8.toString());
            return 0;
         } else {
            int var5 = var2 + 1;
            int var4 = var0.indexOf("\n", var5);
            var2 = var4;
            if (var4 < 0) {
               var2 = var0.length();
            }

            String var7 = var0.substring(var5, var2);

            try {
               var2 = Integer.parseInt(var7);
            } catch (NumberFormatException var6) {
               com.uc.crashsdk.a.g.a(var6);
               return var3;
            }

            if (var2 < 0) {
               var2 = var3;
            }

            return var2;
         }
      }
   }

   static int a(boolean var0) {
      int var1 = 0;
      int var2 = 0;
      if (var0) {
         return c(com.uc.crashsdk.b.e()) ? 1 : 0;
      } else {
         File[] var5 = com.uc.crashsdk.b.f();
         if (var5 != null) {
            int var4 = var5.length;
            var1 = 0;

            while (var2 < var4) {
               int var3 = var1;
               if (c(var5[var2].getAbsolutePath())) {
                  var3 = var1 + 1;
               }

               var2++;
               var1 = var3;
            }
         }

         return var1;
      }
   }

   private static String a(StringBuffer var0) {
      if (var0 == null) {
         return null;
      } else {
         int var1 = var0.indexOf("[");
         if (var1 < 0) {
            com.uc.crashsdk.a.a.a("crashsdk", "getProcessName: Can not found process name start!", null);
            return null;
         } else {
            int var2 = var0.indexOf("]", ++var1);
            if (var2 < 0) {
               com.uc.crashsdk.a.a.a("crashsdk", "getProcessName: Can not found process name end!", null);
               return null;
            } else {
               String var3 = var0.substring(var1, var2);
               if (var3.length() <= 0) {
                  com.uc.crashsdk.a.a.a("crashsdk", "getProcessName: process name is empty", null);
                  return null;
               } else {
                  return var3;
               }
            }
         }
      }
   }

   private static StringBuffer a(File param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 0
      // 01: invokevirtual java/io/File.exists ()Z
      // 04: istore 2
      // 05: aconst_null
      // 06: astore 5
      // 08: aconst_null
      // 09: astore 6
      // 0b: iload 2
      // 0c: ifne 11
      // 0f: aconst_null
      // 10: areturn
      // 11: invokestatic com/uc/crashsdk/f.d ()[C
      // 14: astore 8
      // 16: aload 8
      // 18: ifnonnull 25
      // 1b: ldc "crashsdk"
      // 1d: ldc "readCrashStatData alloc buffer failed!"
      // 1f: aconst_null
      // 20: invokestatic com/uc/crashsdk/a/a.a (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V
      // 23: aconst_null
      // 24: areturn
      // 25: new java/lang/StringBuffer
      // 28: dup
      // 29: invokespecial java/lang/StringBuffer.<init> ()V
      // 2c: astore 7
      // 2e: aload 6
      // 30: astore 3
      // 31: new java/io/FileReader
      // 34: astore 4
      // 36: aload 6
      // 38: astore 3
      // 39: aload 4
      // 3b: aload 0
      // 3c: invokespecial java/io/FileReader.<init> (Ljava/io/File;)V
      // 3f: aload 4
      // 41: aload 8
      // 43: invokevirtual java/io/FileReader.read ([C)I
      // 46: istore 1
      // 47: iload 1
      // 48: ifle 55
      // 4b: aload 7
      // 4d: aload 8
      // 4f: bipush 0
      // 50: iload 1
      // 51: invokevirtual java/lang/StringBuffer.append ([CII)Ljava/lang/StringBuffer;
      // 54: pop
      // 55: aload 4
      // 57: invokestatic com/uc/crashsdk/a/g.a (Ljava/io/Closeable;)V
      // 5a: goto 82
      // 5d: astore 0
      // 5e: aload 4
      // 60: astore 3
      // 61: goto 85
      // 64: astore 3
      // 65: aload 4
      // 67: astore 0
      // 68: aload 3
      // 69: astore 4
      // 6b: goto 77
      // 6e: astore 0
      // 6f: goto 85
      // 72: astore 4
      // 74: aload 5
      // 76: astore 0
      // 77: aload 0
      // 78: astore 3
      // 79: aload 4
      // 7b: invokestatic com/uc/crashsdk/a/g.a (Ljava/lang/Throwable;)V
      // 7e: aload 0
      // 7f: invokestatic com/uc/crashsdk/a/g.a (Ljava/io/Closeable;)V
      // 82: aload 7
      // 84: areturn
      // 85: aload 3
      // 86: invokestatic com/uc/crashsdk/a/g.a (Ljava/io/Closeable;)V
      // 89: aload 0
      // 8a: athrow
   }

   static void a(int var0) {
      a(var0, 1);
   }

   static void a(int var0, int var1) {
      if (var1 == 0) {
         StringBuilder var2 = new StringBuilder("Add stat for type ");
         var2.append(var0);
         var2.append(" with count 0!");
         com.uc.crashsdk.a.a.b(var2.toString());
      } else {
         a(com.uc.crashsdk.b.c(), new com.uc.crashsdk.a.e(751, new Object[]{var0, var1}));
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static void a(String var0, HashMap<String, Integer> var1, String var2) {
      label747:
      try {
         com.uc.crashsdk.b.x();
      } catch (Throwable var162) {
         com.uc.crashsdk.a.g.a(var162);
         break label747;
      }

      Throwable var10000;
      label750: {
         File var6;
         try {
            var6 = new File(var2);
         } catch (Throwable var161) {
            var10000 = var161;
            boolean var10001 = false;
            break label750;
         }

         try {
            if (!var6.exists()) {
               var6.createNewFile();
            }
         } catch (Throwable var160) {
            Throwable var167 = var160;

            label736:
            try {
               com.uc.crashsdk.a.g.a(var167);
               break label736;
            } catch (Throwable var159) {
               var10000 = var159;
               boolean var169 = false;
               break label750;
            }
         }

         StringBuffer var5;
         try {
            var5 = a(var6);
         } catch (Throwable var158) {
            var10000 = var158;
            boolean var170 = false;
            break label750;
         }

         StringBuffer var168 = var5;

         label751: {
            try {
               if (!com.uc.crashsdk.a.g.a(var5)) {
                  break label751;
               }
            } catch (Throwable var157) {
               var10000 = var157;
               boolean var171 = false;
               break label750;
            }

            var168 = var5;
            if (var5 == null) {
               try {
                  var168 = new StringBuffer();
               } catch (Throwable var156) {
                  var10000 = var156;
                  boolean var172 = false;
                  break label750;
               }
            }

            try {
               var168.append("[");
               var168.append(var0);
               var168.append("]\n");
            } catch (Throwable var155) {
               var10000 = var155;
               boolean var173 = false;
               break label750;
            }
         }

         boolean var3 = false;

         try {
            var163 = var1.entrySet().iterator();
         } catch (Throwable var153) {
            var10000 = var153;
            boolean var174 = false;
            break label750;
         }

         while (true) {
            int var4;
            try {
               if (!var163.hasNext()) {
                  break;
               }

               var165 = (Entry)var163.next();
               var4 = (Integer)var165.getValue();
            } catch (Throwable var154) {
               var10000 = var154;
               boolean var175 = false;
               break label750;
            }

            if (var4 > 0) {
               try {
                  String var166 = (String)var165.getKey();
                  a(var168, var166, var4 + a(var168, var166));
               } catch (Throwable var152) {
                  var10000 = var152;
                  boolean var176 = false;
                  break label750;
               }

               var3 = true;
            }
         }

         if (!var3) {
            return;
         }

         label705:
         try {
            a(var6, var168);
            return;
         } catch (Throwable var151) {
            var10000 = var151;
            boolean var177 = false;
            break label705;
         }
      }

      Throwable var164 = var10000;
      com.uc.crashsdk.a.g.a(var164);
   }

   private static void a(StringBuffer var0, String var1, int var2) {
      int var5 = var0.indexOf(var1);
      if (var5 < 0) {
         if (var2 > 0) {
            var0.append(var1);
            var0.append("=");
            var0.append(var2);
            var0.append("\n");
            return;
         }
      } else {
         int var4 = var0.indexOf("\n", var5);
         int var3 = var4;
         if (var4 < 0) {
            var3 = var0.length();
         }

         StringBuilder var6 = new StringBuilder();
         var6.append(var1);
         var6.append("=");
         var6.append(String.valueOf(var2));
         var0.replace(var5, var3, var6.toString());
      }
   }

   public static boolean a(int var0, Object[] var1) {
      switch (var0) {
         case 751:
            if (!a && var1 == null) {
               throw new AssertionError();
            }

            return b((Integer)var1[0], (Integer)var1[1]);
         case 752:
            if (!a && var1 == null) {
               throw new AssertionError();
            }

            return b((String)var1[0]);
         case 753:
            if (!a && var1 == null) {
               throw new AssertionError();
            } else {
               File var3 = new File((String)var1[0]);
               if (var3.exists()) {
                  var3.delete();
                  return true;
               }

               return false;
            }
         case 754:
            if (!a && var1 == null) {
               throw new AssertionError();
            }

            a((String)var1[0], (HashMap<String, Integer>)var1[1], (String)var1[2]);
            return true;
         case 755:
            if (!a && var1 == null) {
               throw new AssertionError();
            }

            return d((String)var1[0]);
         case 756:
            if (!a && var1 == null) {
               throw new AssertionError();
            } else {
               File var2 = new File((String)var1[0]);
               if (var2.exists()) {
                  var2.delete();
                  return true;
               }

               return false;
            }
         default:
            return false;
      }
   }

   private static boolean a(File param0, StringBuffer param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: bipush 0
      // 01: istore 2
      // 02: aconst_null
      // 03: astore 5
      // 05: aconst_null
      // 06: astore 6
      // 08: aload 6
      // 0a: astore 3
      // 0b: new java/io/FileWriter
      // 0e: astore 4
      // 10: aload 6
      // 12: astore 3
      // 13: aload 4
      // 15: aload 0
      // 16: invokespecial java/io/FileWriter.<init> (Ljava/io/File;)V
      // 19: aload 1
      // 1a: invokevirtual java/lang/StringBuffer.toString ()Ljava/lang/String;
      // 1d: astore 0
      // 1e: aload 4
      // 20: aload 0
      // 21: bipush 0
      // 22: aload 0
      // 23: invokevirtual java/lang/String.length ()I
      // 26: invokevirtual java/io/FileWriter.write (Ljava/lang/String;II)V
      // 29: bipush 1
      // 2a: istore 2
      // 2b: aload 4
      // 2d: invokestatic com/uc/crashsdk/a/g.a (Ljava/io/Closeable;)V
      // 30: goto 53
      // 33: astore 0
      // 34: aload 4
      // 36: astore 3
      // 37: goto 55
      // 3a: astore 1
      // 3b: aload 4
      // 3d: astore 0
      // 3e: goto 49
      // 41: astore 0
      // 42: goto 55
      // 45: astore 1
      // 46: aload 5
      // 48: astore 0
      // 49: aload 0
      // 4a: astore 3
      // 4b: aload 1
      // 4c: invokestatic com/uc/crashsdk/a/g.a (Ljava/lang/Throwable;)V
      // 4f: aload 0
      // 50: invokestatic com/uc/crashsdk/a/g.a (Ljava/io/Closeable;)V
      // 53: iload 2
      // 54: ireturn
      // 55: aload 3
      // 56: invokestatic com/uc/crashsdk/a/g.a (Ljava/io/Closeable;)V
      // 59: aload 0
      // 5a: athrow
   }

   static boolean a(String var0) {
      return a(var0, new com.uc.crashsdk.a.e(753, new Object[]{var0}));
   }

   private static boolean a(String var0, com.uc.crashsdk.a.e var1) {
      return com.uc.crashsdk.b.a(b, var0, var1);
   }

   static boolean a(String var0, boolean var1) {
      return h.a(var1, "crash detail report") ? false : a(var0, new com.uc.crashsdk.a.e(752, new Object[]{var0}));
   }

   static int b() {
      File[] var4 = com.uc.crashsdk.b.d();
      int var0 = 0;
      int var1 = 0;
      if (var4 != null) {
         int var3 = var4.length;
         var0 = 0;

         while (var1 < var3) {
            int var2 = var0;
            if (a(var4[var1].getAbsolutePath())) {
               var2 = var0 + 1;
            }

            var1++;
            var0 = var2;
         }
      }

      return var0;
   }

   static int b(boolean var0) {
      int var1 = 0;
      int var3 = 0;
      if (var0) {
         return e(com.uc.crashsdk.b.e()) ? 1 : 0;
      } else {
         File[] var5 = com.uc.crashsdk.b.f();
         if (var5 != null) {
            int var4 = var5.length;
            var1 = 0;

            while (var3 < var4) {
               int var2 = var1;
               if (e(var5[var3].getAbsolutePath())) {
                  var2 = var1 + 1;
               }

               var3++;
               var1 = var2;
            }
         }

         return var1;
      }
   }

   public static void b(int var0) {
      if (var0 == 700) {
         d(false);
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static boolean b(int var0, int var1) {
      label555:
      try {
         com.uc.crashsdk.b.x();
      } catch (Throwable var138) {
         com.uc.crashsdk.a.g.a(var138);
         break label555;
      }

      Throwable var10000;
      label552: {
         String var5;
         try {
            var5 = c(var0);
         } catch (Throwable var137) {
            var10000 = var137;
            boolean var10001 = false;
            break label552;
         }

         if (var5 == null) {
            label523:
            try {
               StringBuilder var3 = new StringBuilder("Stat type not exists: ");
               var3.append(var0);
               com.uc.crashsdk.a.a.a("crashsdk", var3.toString(), null);
               return false;
            } catch (Throwable var128) {
               var10000 = var128;
               boolean var142 = false;
               break label523;
            }
         } else {
            label558: {
               File var6;
               try {
                  var6 = new File(com.uc.crashsdk.b.c());
               } catch (Throwable var136) {
                  var10000 = var136;
                  boolean var143 = false;
                  break label558;
               }

               try {
                  if (!var6.exists()) {
                     var6.createNewFile();
                  }
               } catch (Throwable var135) {
                  Throwable var139 = var135;

                  label541:
                  try {
                     com.uc.crashsdk.a.g.a(var139);
                     break label541;
                  } catch (Throwable var134) {
                     var10000 = var134;
                     boolean var144 = false;
                     break label558;
                  }
               }

               StringBuffer var4;
               try {
                  var4 = a(var6);
               } catch (Throwable var133) {
                  var10000 = var133;
                  boolean var145 = false;
                  break label558;
               }

               StringBuffer var140 = var4;

               label559: {
                  try {
                     if (!com.uc.crashsdk.a.g.a(var4)) {
                        break label559;
                     }
                  } catch (Throwable var132) {
                     var10000 = var132;
                     boolean var146 = false;
                     break label558;
                  }

                  var140 = var4;
                  if (var4 == null) {
                     try {
                        var140 = new StringBuffer();
                     } catch (Throwable var131) {
                        var10000 = var131;
                        boolean var147 = false;
                        break label558;
                     }
                  }

                  try {
                     var140.append("[");
                     var140.append(com.uc.crashsdk.e.h());
                     var140.append("]\n");
                  } catch (Throwable var130) {
                     var10000 = var130;
                     boolean var148 = false;
                     break label558;
                  }
               }

               label525:
               try {
                  a(var140, var5, a(var140, var5) + var1);
                  return a(var6, var140);
               } catch (Throwable var129) {
                  var10000 = var129;
                  boolean var149 = false;
                  break label525;
               }
            }
         }
      }

      Throwable var141 = var10000;
      com.uc.crashsdk.a.g.a(var141);
      return false;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static boolean b(String var0) {
      File var12 = new File(var0);
      StringBuffer var11 = a(var12);
      if (com.uc.crashsdk.a.g.a(var11)) {
         return false;
      } else {
         String var9 = a(var11);
         if (var9 != null && var9.length() > 0) {
            SparseArray var8 = e();
            HashMap var10 = new HashMap();
            boolean var6 = g.M();
            StringBuffer var7;
            if (var6) {
               var7 = new StringBuffer();
               var7.append("reportCrashStatImpl: processName: ");
               StringBuilder var13 = new StringBuilder();
               var13.append(var9);
               var13.append("\n");
               var7.append(var13.toString());
            } else {
               var7 = null;
            }

            int var2 = 0;
            boolean var1 = false;

            label309: {
               Throwable var10000;
               while (true) {
                  int var4;
                  int var5;
                  String var37;
                  label311: {
                     try {
                        if (var2 < var8.size()) {
                           var5 = var8.keyAt(var2);
                           var37 = (String)var8.get(var5);
                           var4 = a(var11, var37);
                           break label311;
                        }
                     } catch (Throwable var33) {
                        var10000 = var33;
                        boolean var10001 = false;
                        break;
                     }

                     if (!var6) {
                        break label309;
                     }

                     try {
                        com.uc.crashsdk.a.a.a(var7.toString());
                        break label309;
                     } catch (Throwable var32) {
                        var10000 = var32;
                        boolean var38 = false;
                        break;
                     }
                  }

                  boolean var3 = var1;
                  if (var4 > 0) {
                     if (var6) {
                        try {
                           var7.append("name: ");
                           var7.append(var37);
                           var7.append(", key: ");
                           var7.append(var5);
                           var7.append(", count: ");
                           var7.append(var4);
                           var7.append("\n");
                        } catch (Throwable var31) {
                           var10000 = var31;
                           boolean var39 = false;
                           break;
                        }
                     }

                     try {
                        h.a(var9, var5, var4);
                        var10.put(var37, var4);
                        a(var11, var37, 0);
                     } catch (Throwable var30) {
                        var10000 = var30;
                        boolean var40 = false;
                        break;
                     }

                     var3 = true;
                  }

                  var2++;
                  var1 = var3;
               }

               Throwable var36 = var10000;
               if (var1) {
                  a(var12, var11);
                  if (var10.size() > 0) {
                     var0 = com.uc.crashsdk.b.a(var0);
                     if (var10.size() > 0) {
                        if (!com.uc.crashsdk.a.g.a(var9)) {
                           if (com.uc.crashsdk.a.g.a(var0)) {
                              com.uc.crashsdk.a.a.a("crashsdk", "cacheReportedStatsForCallback: callbackCacheFilePathName is null", null);
                           } else {
                              a(var0, new com.uc.crashsdk.a.e(754, new Object[]{var9, var10, var0}));
                           }
                        } else {
                           com.uc.crashsdk.a.a.a("crashsdk", "cacheReportedStatsForCallback: processName is null", null);
                        }
                     }
                  }
               }

               throw var36;
            }

            if (var1) {
               a(var12, var11);
               if (var10.size() > 0) {
                  var0 = com.uc.crashsdk.b.a(var0);
                  if (var10.size() > 0) {
                     if (com.uc.crashsdk.a.g.a(var9)) {
                        com.uc.crashsdk.a.a.a("crashsdk", "cacheReportedStatsForCallback: processName is null", null);
                     } else if (com.uc.crashsdk.a.g.a(var0)) {
                        com.uc.crashsdk.a.a.a("crashsdk", "cacheReportedStatsForCallback: callbackCacheFilePathName is null", null);
                     } else {
                        a(var0, new com.uc.crashsdk.a.e(754, new Object[]{var9, var10, var0}));
                     }
                  }
               }
            }

            return true;
         } else {
            com.uc.crashsdk.a.a.a("crashsdk", "reportCrashStatImpl: process name is invalid", null);
            return false;
         }
      }
   }

   private static String c(int param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.NullPointerException: Cannot read field "id" because the return value of "org.jetbrains.java.decompiler.modules.decompiler.flow.FlattenStatementsHelper.getDirectNode(org.jetbrains.java.decompiler.modules.decompiler.stats.Statement)" is null
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:179)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.processStatement(ExprProcessor.java:112)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.getFinallyInformation(FinallyProcessor.java:136)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.iterateGraph(FinallyProcessor.java:85)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:178)
      //
      // Bytecode:
      // 00: invokestatic com/uc/crashsdk/f.f ()V
      // 03: getstatic com/uc/crashsdk/f.c Landroid/util/SparseArray;
      // 06: astore 1
      // 07: aload 1
      // 08: monitorenter
      // 09: aload 1
      // 0a: iload 0
      // 0b: invokevirtual android/util/SparseArray.get (I)Ljava/lang/Object;
      // 0e: checkcast java/lang/String
      // 11: astore 2
      // 12: aload 1
      // 13: monitorexit
      // 14: aload 2
      // 15: areturn
      // 16: astore 2
      // 17: aload 1
      // 18: monitorexit
      // 19: aload 2
      // 1a: athrow
   }

   static void c() {
      com.uc.crashsdk.a.f.a(1, new com.uc.crashsdk.a.e(700), 3000L);
   }

   static void c(boolean var0) {
      if (g.O()) {
         if (!com.uc.crashsdk.b.L()) {
            com.uc.crashsdk.e.j();
            if (!h.e()) {
               h.a(var0);
            }

            if (com.uc.crashsdk.b.F()) {
               d(var0);
               a(com.uc.crashsdk.b.c(), var0);
               h.b(var0);
            }
         }
      }
   }

   private static boolean c(String var0) {
      if (com.uc.crashsdk.a.g.a(var0)) {
         return false;
      } else {
         return !new File(var0).exists() ? false : a(var0, new com.uc.crashsdk.a.e(755, new Object[]{var0}));
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static void d(boolean var0) {
      if (!e) {
         Object var2 = d;
         synchronized (var2){} // $VF: monitorenter 

         Throwable var10000;
         label416: {
            try {
               if (e) {
                  // $VF: monitorexit
                  return;
               }
            } catch (Throwable var58) {
               var10000 = var58;
               boolean var10001 = false;
               break label416;
            }

            try {
               if (h.a(var0, "crash detail")) {
                  // $VF: monitorexit
                  return;
               }
            } catch (Throwable var59) {
               var10000 = var59;
               boolean var60 = false;
               break label416;
            }

            boolean var1 = false;

            label399: {
               label398: {
                  try {
                     if (com.uc.crashsdk.b.s()) {
                        a(2, 1);
                        if (com.uc.crashsdk.b.r()) {
                           a(42, 1);
                        }
                        break label398;
                     }
                  } catch (Throwable var57) {
                     var10000 = var57;
                     boolean var61 = false;
                     break label416;
                  }

                  try {
                     if (!com.uc.crashsdk.b.t()) {
                        break label399;
                     }

                     a(101, 1);
                     if (com.uc.crashsdk.b.r()) {
                        a(43, 1);
                     }
                  } catch (Throwable var56) {
                     var10000 = var56;
                     boolean var62 = false;
                     break label416;
                  }
               }

               var1 = true;
            }

            if (var1) {
               try {
                  a(1, 1);
               } catch (Throwable var55) {
                  var10000 = var55;
                  boolean var63 = false;
                  break label416;
               }
            }

            label383:
            try {
               a(100, 1);
               e = true;
               // $VF: monitorexit
               return;
            } catch (Throwable var54) {
               var10000 = var54;
               boolean var64 = false;
               break label383;
            }
         }

         while (true) {
            Throwable var3 = var10000;

            try {
               // $VF: monitorexit
               throw var3;
            } catch (Throwable var53) {
               var10000 = var53;
               boolean var65 = false;
               continue;
            }
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static boolean d(String var0) {
      if (!a && var0 == null) {
         throw new AssertionError();
      } else {
         File var7 = new File(var0);
         StringBuffer var8 = a(var7);
         if (com.uc.crashsdk.a.g.a(var8)) {
            return false;
         } else {
            String var10 = a(var8);
            StringBuffer var42 = null;
            if (var10 != null && var10.length() > 0) {
               SparseArray var9 = e();
               boolean var6 = g.M();
               if (var6) {
                  var42 = new StringBuffer();
                  var42.append("notifyStatsDetailImpl: processName: ");
                  StringBuilder var11 = new StringBuilder();
                  var11.append(var10);
                  var11.append("\n");
                  var42.append(var11.toString());
               }

               int var1 = 0;
               boolean var5 = false;

               label351: {
                  Throwable var10000;
                  while (true) {
                     int var2;
                     int var3;
                     String var44;
                     label353: {
                        try {
                           if (var1 < var9.size()) {
                              var3 = var9.keyAt(var1);
                              var44 = (String)var9.get(var3);
                              var2 = a(var8, var44);
                              break label353;
                           }
                        } catch (Throwable var41) {
                           var10000 = var41;
                           boolean var10001 = false;
                           break;
                        }

                        if (var6) {
                           try {
                              com.uc.crashsdk.a.a.a(var42.toString());
                           } catch (Throwable var40) {
                              var10000 = var40;
                              boolean var45 = false;
                              break;
                           }
                        }

                        if (!var5) {
                           break label351;
                        }

                        try {
                           com.uc.crashsdk.d.a(var10, 1000000, 0);
                           break label351;
                        } catch (Throwable var39) {
                           var10000 = var39;
                           boolean var46 = false;
                           break;
                        }
                     }

                     boolean var4 = var5;
                     if (var2 > 0) {
                        if (var6) {
                           try {
                              var42.append("name: ");
                              var42.append(var44);
                              var42.append(", key: ");
                              var42.append(var3);
                              var42.append(", count: ");
                              var42.append(var2);
                              var42.append("\n");
                           } catch (Throwable var38) {
                              var10000 = var38;
                              boolean var47 = false;
                              break;
                           }
                        }

                        try {
                           com.uc.crashsdk.d.a(var10, var3, var2);
                           a(var8, var44, 0);
                        } catch (Throwable var37) {
                           var10000 = var37;
                           boolean var48 = false;
                           break;
                        }

                        var4 = true;
                     }

                     var1++;
                     var5 = var4;
                  }

                  Throwable var43 = var10000;
                  if (var5) {
                     a(var7, var8);
                  }

                  throw var43;
               }

               if (var5) {
                  a(var7, var8);
               }

               return var5;
            } else {
               com.uc.crashsdk.a.a.a("crashsdk", "notifyStatsDetailImpl: process name is invalid", null);
               return false;
            }
         }
      }
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static char[] d() {
      char[] var2 = null;
      int var0 = 1024;

      char[] var3;
      while (true) {
         var3 = var2;
         if (var2 != null || var0 <= 0) {
            break;
         }

         boolean var5 = false /* VF: Semaphore variable */;

         try {
            var5 = true;
            var2 = new char[var0];
            var5 = false;
         } finally {
            if (var5) {
               int var1 = var0 / 2;
               var2 = var3;
               var0 = var1;
               if (var1 < 512) {
                  break;
               }
               continue;
            }
         }
      }

      return var3;
   }

   private static SparseArray<String> e() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: invokestatic com/uc/crashsdk/f.f ()V
      // 03: getstatic com/uc/crashsdk/f.c Landroid/util/SparseArray;
      // 06: astore 0
      // 07: aload 0
      // 08: monitorenter
      // 09: aload 0
      // 0a: invokevirtual android/util/SparseArray.clone ()Landroid/util/SparseArray;
      // 0d: astore 1
      // 0e: aload 0
      // 0f: monitorexit
      // 10: aload 1
      // 11: areturn
      // 12: astore 1
      // 13: aload 0
      // 14: monitorexit
      // 15: aload 1
      // 16: athrow
   }

   private static boolean e(String var0) {
      if (com.uc.crashsdk.a.g.a(var0)) {
         return false;
      } else {
         return !new File(var0).exists() ? false : a(var0, new com.uc.crashsdk.a.e(756, new Object[]{var0}));
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static void f() {
      SparseArray var1 = c;
      synchronized (var1){} // $VF: monitorenter 

      Throwable var10000;
      label97: {
         try {
            if (var1.size() != 0) {
               // $VF: monitorexit
               return;
            }
         } catch (Throwable var13) {
            var10000 = var13;
            boolean var10001 = false;
            break label97;
         }

         label91:
         try {
            var1.put(100, "start_pv");
            var1.put(102, "start_hpv");
            var1.put(1, "all_all");
            var1.put(2, "all_fg");
            var1.put(101, "all_bg");
            var1.put(3, "java_fg");
            var1.put(4, "java_bg");
            var1.put(7, "native_fg");
            var1.put(8, "native_bg");
            var1.put(27, "native_anr_fg");
            var1.put(28, "native_anr_bg");
            var1.put(9, "native_ok");
            var1.put(10, "unexp_anr");
            var1.put(29, "unexp_lowmem");
            var1.put(30, "unexp_killed");
            var1.put(31, "unexp_exit");
            var1.put(32, "unexp_restart");
            var1.put(11, "unexp_fg");
            var1.put(12, "unexp_bg");
            var1.put(40, "anr_fg");
            var1.put(41, "anr_bg");
            var1.put(42, "anr_cr_fg");
            var1.put(43, "anr_cr_bg");
            var1.put(13, "log_up_succ");
            var1.put(14, "log_up_fail");
            var1.put(15, "log_empty");
            var1.put(200, "log_tmp");
            var1.put(16, "log_abd_all");
            var1.put(22, "log_abd_builtin");
            var1.put(23, "log_abd_custom");
            var1.put(17, "log_large");
            var1.put(18, "log_up_all");
            var1.put(19, "log_up_bytes");
            var1.put(20, "log_up_crash");
            var1.put(21, "log_up_custom");
            var1.put(24, "log_zipped");
            var1.put(201, "log_enced");
            var1.put(25, "log_renamed");
            var1.put(26, "log_safe_skip");
            // $VF: monitorexit
            return;
         } catch (Throwable var12) {
            var10000 = var12;
            boolean var14 = false;
            break label91;
         }
      }

      while (true) {
         Throwable var0 = var10000;

         try {
            // $VF: monitorexit
            throw var0;
         } catch (Throwable var11) {
            var10000 = var11;
            boolean var15 = false;
            continue;
         }
      }
   }
}
