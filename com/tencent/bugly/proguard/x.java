package com.tencent.bugly.proguard;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.List;

public final class x extends SQLiteOpenHelper {
   public static String a;
   public static int b;
   protected Context c;
   private List<o> d;

   public x(Context var1, List<o> var2) {
      StringBuilder var3 = new StringBuilder();
      var3.append(a);
      var3.append("_");
      aa.a(var1).getClass();
      super(var1, var3.toString(), null, b);
      this.c = var1;
      this.d = var2;
   }

   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private boolean a(SQLiteDatabase var1) {
      synchronized (this){} // $VF: monitorenter 

      for (int var2 = 0; var2 < 3; var2++) {
         try {
            var1.execSQL("DROP TABLE IF EXISTS ".concat(String.valueOf(new String[]{"t_lr", "t_ui", "t_pf"}[var2])), new String[0]);
         } catch (Throwable var8) {
            Throwable var9 = var8;

            try {
               if (!al.b(var9)) {
                  var9.printStackTrace();
               }
            } finally {
               // $VF: monitorexit
            }

            return false;
         }
      }

      // $VF: monitorexit
      return true;
   }

   public final SQLiteDatabase getReadableDatabase() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 0
      // 01: monitorenter
      // 02: aconst_null
      // 03: astore 2
      // 04: bipush 0
      // 05: istore 1
      // 06: aload 2
      // 07: ifnonnull 53
      // 0a: iload 1
      // 0b: bipush 5
      // 0c: if_icmpge 53
      // 0f: iinc 1 1
      // 12: aload 0
      // 13: invokespecial android/database/sqlite/SQLiteOpenHelper.getReadableDatabase ()Landroid/database/sqlite/SQLiteDatabase;
      // 16: astore 3
      // 17: aload 3
      // 18: astore 2
      // 19: goto 06
      // 1c: astore 3
      // 1d: ldc "[Database] Try to get db(count: %d)."
      // 1f: bipush 1
      // 20: anewarray 41
      // 23: dup
      // 24: bipush 0
      // 25: iload 1
      // 26: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 29: aastore
      // 2a: invokestatic com/tencent/bugly/proguard/al.d (Ljava/lang/String;[Ljava/lang/Object;)Z
      // 2d: pop
      // 2e: iload 1
      // 2f: bipush 5
      // 30: if_icmpne 3d
      // 33: ldc "[Database] Failed to get db."
      // 35: bipush 0
      // 36: anewarray 41
      // 39: invokestatic com/tencent/bugly/proguard/al.e (Ljava/lang/String;[Ljava/lang/Object;)Z
      // 3c: pop
      // 3d: ldc2_w 200
      // 40: invokestatic java/lang/Thread.sleep (J)V
      // 43: goto 06
      // 46: astore 3
      // 47: aload 3
      // 48: invokevirtual java/lang/InterruptedException.printStackTrace ()V
      // 4b: goto 06
      // 4e: astore 2
      // 4f: aload 0
      // 50: monitorexit
      // 51: aload 2
      // 52: athrow
      // 53: aload 0
      // 54: monitorexit
      // 55: aload 2
      // 56: areturn
   }

   public final SQLiteDatabase getWritableDatabase() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 0
      // 01: monitorenter
      // 02: aconst_null
      // 03: astore 2
      // 04: bipush 0
      // 05: istore 1
      // 06: aload 2
      // 07: ifnonnull 4e
      // 0a: iload 1
      // 0b: bipush 5
      // 0c: if_icmpge 4e
      // 0f: iinc 1 1
      // 12: aload 0
      // 13: invokespecial android/database/sqlite/SQLiteOpenHelper.getWritableDatabase ()Landroid/database/sqlite/SQLiteDatabase;
      // 16: astore 3
      // 17: aload 3
      // 18: astore 2
      // 19: goto 06
      // 1c: astore 3
      // 1d: ldc "[Database] Try to get db(count: %d)."
      // 1f: bipush 1
      // 20: anewarray 41
      // 23: dup
      // 24: bipush 0
      // 25: iload 1
      // 26: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 29: aastore
      // 2a: invokestatic com/tencent/bugly/proguard/al.d (Ljava/lang/String;[Ljava/lang/Object;)Z
      // 2d: pop
      // 2e: iload 1
      // 2f: bipush 5
      // 30: if_icmpne 3d
      // 33: ldc "[Database] Failed to get db."
      // 35: bipush 0
      // 36: anewarray 41
      // 39: invokestatic com/tencent/bugly/proguard/al.e (Ljava/lang/String;[Ljava/lang/Object;)Z
      // 3c: pop
      // 3d: ldc2_w 200
      // 40: invokestatic java/lang/Thread.sleep (J)V
      // 43: goto 06
      // 46: astore 3
      // 47: aload 3
      // 48: invokevirtual java/lang/InterruptedException.printStackTrace ()V
      // 4b: goto 06
      // 4e: aload 2
      // 4f: ifnonnull 64
      // 52: ldc "[Database] db error delay error record 1min."
      // 54: bipush 0
      // 55: anewarray 41
      // 58: invokestatic com/tencent/bugly/proguard/al.d (Ljava/lang/String;[Ljava/lang/Object;)Z
      // 5b: pop
      // 5c: goto 64
      // 5f: astore 2
      // 60: aload 0
      // 61: monitorexit
      // 62: aload 2
      // 63: athrow
      // 64: aload 0
      // 65: monitorexit
      // 66: aload 2
      // 67: areturn
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public final void onCreate(SQLiteDatabase var1) {
      synchronized (this){} // $VF: monitorenter 

      Throwable var10000;
      label336: {
         try {
            StringBuilder var61 = new StringBuilder();
            var61.setLength(0);
            var61.append(" CREATE TABLE IF NOT EXISTS t_ui ( _id INTEGER PRIMARY KEY , _tm int , _ut int , _tp int , _dt blob , _pc text ) ");
            al.c(var61.toString());
            var1.execSQL(var61.toString(), new String[0]);
            var61.setLength(0);
            var61.append(" CREATE TABLE IF NOT EXISTS t_lr ( _id INTEGER PRIMARY KEY , _tp int , _tm int , _pc text , _th text , _dt blob ) ");
            al.c(var61.toString());
            var1.execSQL(var61.toString(), new String[0]);
            var61.setLength(0);
            var61.append(" CREATE TABLE IF NOT EXISTS t_pf ( _id integer , _tp text , _tm int , _dt blob,primary key(_id,_tp )) ");
            al.c(var61.toString());
            var1.execSQL(var61.toString(), new String[0]);
            var61.setLength(0);
            var61.append(" CREATE TABLE IF NOT EXISTS t_cr ( _id INTEGER PRIMARY KEY , _tm int , _s1 text , _up int , _me int , _uc int , _dt blob ) ");
            al.c(var61.toString());
            var1.execSQL(var61.toString(), new String[0]);
            var61.setLength(0);
            var61.append(
               " CREATE TABLE IF NOT EXISTS dl_1002 (_id integer primary key autoincrement, _dUrl varchar(100), _sFile varchar(100), _sLen INTEGER, _tLen INTEGER, _MD5 varchar(100), _DLTIME INTEGER)"
            );
            al.c(var61.toString());
            var1.execSQL(var61.toString(), new String[0]);
            var61.setLength(0);
            var61.append("CREATE TABLE IF NOT EXISTS ge_1002 (_id integer primary key autoincrement, _time INTEGER, _datas blob)");
            al.c(var61.toString());
            var1.execSQL(var61.toString(), new String[0]);
            var61.setLength(0);
            var61.append(" CREATE TABLE IF NOT EXISTS st_1002 ( _id integer , _tp text , _tm int , _dt blob,primary key(_id,_tp )) ");
            al.c(var61.toString());
            var1.execSQL(var61.toString(), new String[0]);
            var61.setLength(0);
            var61.append(" CREATE TABLE IF NOT EXISTS t_sla ( _id TEXT NOT NULL , _tm INTEGER NOT NULL , _dt TEXT NOT NULL , PRIMARY KEY(_id) ) ");
            String var62 = var61.toString();
            al.c(var62);
            var1.execSQL(var62, new String[0]);
         } catch (Throwable var59) {
            Throwable var2 = var59;

            label328:
            try {
               if (!al.b(var2)) {
                  var2.printStackTrace();
               }
               break label328;
            } catch (Throwable var58) {
               var10000 = var58;
               boolean var10001 = false;
               break label336;
            }
         }

         List var63;
         try {
            var63 = this.d;
         } catch (Throwable var57) {
            var10000 = var57;
            boolean var66 = false;
            break label336;
         }

         if (var63 == null) {
            // $VF: monitorexit
            return;
         }

         try {
            var64 = var63.iterator();
         } catch (Throwable var56) {
            var10000 = var56;
            boolean var67 = false;
            break label336;
         }

         while (true) {
            o var3;
            try {
               if (!var64.hasNext()) {
                  break;
               }

               var3 = (o)var64.next();
            } catch (Throwable var55) {
               var10000 = var55;
               boolean var68 = false;
               break label336;
            }

            try {
               var3.onDbCreate(var1);
            } catch (Throwable var54) {
               Throwable var65 = var54;

               try {
                  if (!al.b(var65)) {
                     var65.printStackTrace();
                  }
                  continue;
               } catch (Throwable var53) {
                  var10000 = var53;
                  boolean var69 = false;
                  break label336;
               }
            }
         }

         // $VF: monitorexit
         return;
      }

      Throwable var60 = var10000;
      // $VF: monitorexit
      throw var60;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public final void onDowngrade(SQLiteDatabase var1, int var2, int var3) {
      synchronized (this){} // $VF: monitorenter 

      label474: {
         label473: {
            Throwable var10000;
            label478: {
               List var4;
               try {
                  if (ab.c() < 11) {
                     break label473;
                  }

                  al.d("[Database] Downgrade %d to %d drop tables.", var2, var3);
                  var4 = this.d;
               } catch (Throwable var73) {
                  var10000 = var73;
                  boolean var10001 = false;
                  break label478;
               }

               if (var4 != null) {
                  try {
                     var80 = var4.iterator();
                  } catch (Throwable var72) {
                     var10000 = var72;
                     boolean var82 = false;
                     break label478;
                  }

                  while (true) {
                     o var5;
                     try {
                        if (!var80.hasNext()) {
                           break;
                        }

                        var5 = (o)var80.next();
                     } catch (Throwable var75) {
                        var10000 = var75;
                        boolean var83 = false;
                        break label478;
                     }

                     try {
                        var5.onDbDowngrade(var1, var2, var3);
                     } catch (Throwable var77) {
                        Throwable var81 = var77;

                        try {
                           if (!al.b(var81)) {
                              var81.printStackTrace();
                           }
                           continue;
                        } catch (Throwable var76) {
                           var10000 = var76;
                           boolean var84 = false;
                           break label478;
                        }
                     }
                  }
               }

               try {
                  if (this.a(var1)) {
                     this.onCreate(var1);
                     break label474;
                  }
               } catch (Throwable var74) {
                  var10000 = var74;
                  boolean var85 = false;
                  break label478;
               }

               try {
                  al.d("[Database] Failed to drop, delete db.");
                  var78 = this.c.getDatabasePath(a);
               } catch (Throwable var71) {
                  var10000 = var71;
                  boolean var86 = false;
                  break label478;
               }

               if (var78 == null) {
                  break label473;
               }

               label442:
               try {
                  if (var78.canWrite()) {
                     var78.delete();
                  }
                  break label473;
               } catch (Throwable var70) {
                  var10000 = var70;
                  boolean var87 = false;
                  break label442;
               }
            }

            Throwable var79 = var10000;
            // $VF: monitorexit
            throw var79;
         }

         // $VF: monitorexit
         return;
      }

      // $VF: monitorexit
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public final void onUpgrade(SQLiteDatabase var1, int var2, int var3) {
      synchronized (this){} // $VF: monitorenter 

      label437: {
         Throwable var10000;
         label441: {
            List var4;
            try {
               al.d("[Database] Upgrade %d to %d , drop tables!", var2, var3);
               var4 = this.d;
            } catch (Throwable var73) {
               var10000 = var73;
               boolean var10001 = false;
               break label441;
            }

            if (var4 != null) {
               try {
                  var80 = var4.iterator();
               } catch (Throwable var72) {
                  var10000 = var72;
                  boolean var82 = false;
                  break label441;
               }

               while (true) {
                  o var5;
                  try {
                     if (!var80.hasNext()) {
                        break;
                     }

                     var5 = (o)var80.next();
                  } catch (Throwable var75) {
                     var10000 = var75;
                     boolean var83 = false;
                     break label441;
                  }

                  try {
                     var5.onDbUpgrade(var1, var2, var3);
                  } catch (Throwable var77) {
                     Throwable var81 = var77;

                     try {
                        if (!al.b(var81)) {
                           var81.printStackTrace();
                        }
                        continue;
                     } catch (Throwable var76) {
                        var10000 = var76;
                        boolean var84 = false;
                        break label441;
                     }
                  }
               }
            }

            try {
               if (this.a(var1)) {
                  this.onCreate(var1);
                  break label437;
               }
            } catch (Throwable var74) {
               var10000 = var74;
               boolean var85 = false;
               break label441;
            }

            try {
               al.d("[Database] Failed to drop, delete db.");
               var78 = this.c.getDatabasePath(a);
            } catch (Throwable var71) {
               var10000 = var71;
               boolean var86 = false;
               break label441;
            }

            if (var78 != null) {
               try {
                  if (var78.canWrite()) {
                     var78.delete();
                  }
               } catch (Throwable var70) {
                  var10000 = var70;
                  boolean var87 = false;
                  break label441;
               }
            }

            // $VF: monitorexit
            return;
         }

         Throwable var79 = var10000;
         // $VF: monitorexit
         throw var79;
      }

      // $VF: monitorexit
   }
}
