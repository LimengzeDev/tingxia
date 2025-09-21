package com.google.android.gms.common.data;

import android.content.ContentValues;
import android.database.CharArrayBuffer;
import android.database.Cursor;
import android.database.CursorIndexOutOfBoundsException;
import android.database.CursorWindow;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.util.Log;
import com.google.android.gms.common.internal.Asserts;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.sqlite.CursorWrapper;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;

public final class DataHolder extends AbstractSafeParcelable implements Closeable {
   public static final Creator<DataHolder> CREATOR = new zaf();
   private static final DataHolder.Builder zaf = new zab(new String[0], null);
   final int zaa;
   Bundle zab;
   int[] zac;
   int zad;
   boolean zae = false;
   private final String[] zag;
   private final CursorWindow[] zah;
   private final int zai;
   private final Bundle zaj;
   private boolean zak = true;

   DataHolder(int var1, String[] var2, CursorWindow[] var3, int var4, Bundle var5) {
      this.zaa = var1;
      this.zag = var2;
      this.zah = var3;
      this.zai = var4;
      this.zaj = var5;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public DataHolder(Cursor var1, int var2, Bundle var3) {
      CursorWrapper var7 = new CursorWrapper(var1);
      String[] var9 = var7.getColumnNames();
      ArrayList var8 = new ArrayList();

      label334: {
         Throwable var10000;
         label338: {
            int var5;
            try {
               var5 = var7.getCount();
               var66 = var7.getWindow();
            } catch (Throwable var65) {
               var10000 = var65;
               boolean var10001 = false;
               break label338;
            }

            int var4;
            label329: {
               if (var66 != null) {
                  try {
                     if (var66.getStartPosition() == 0) {
                        var66.acquireReference();
                        var7.setWindow(null);
                        var8.add(var66);
                        var4 = var66.getNumRows();
                        break label329;
                     }
                  } catch (Throwable var64) {
                     var10000 = var64;
                     boolean var70 = false;
                     break label338;
                  }
               }

               var4 = 0;
            }

            while (true) {
               if (var4 >= var5) {
                  break label334;
               }

               try {
                  if (!var7.moveToPosition(var4)) {
                     break label334;
                  }

                  var67 = var7.getWindow();
               } catch (Throwable var63) {
                  var10000 = var63;
                  boolean var71 = false;
                  break;
               }

               if (var67 != null) {
                  try {
                     var67.acquireReference();
                     var7.setWindow(null);
                  } catch (Throwable var62) {
                     var10000 = var62;
                     boolean var72 = false;
                     break;
                  }
               } else {
                  try {
                     var67 = new CursorWindow(false);
                     var67.setStartPosition(var4);
                     var7.fillWindow(var4, var67);
                  } catch (Throwable var61) {
                     var10000 = var61;
                     boolean var73 = false;
                     break;
                  }
               }

               try {
                  if (var67.getNumRows() == 0) {
                     break label334;
                  }
               } catch (Throwable var60) {
                  var10000 = var60;
                  boolean var74 = false;
                  break;
               }

               int var6;
               try {
                  var8.add(var67);
                  var6 = var67.getStartPosition();
                  var4 = var67.getNumRows();
               } catch (Throwable var59) {
                  var10000 = var59;
                  boolean var75 = false;
                  break;
               }

               var4 = var6 + var4;
            }
         }

         Throwable var68 = var10000;
         var7.close();
         throw var68;
      }

      var7.close();
      this(var9, var8.toArray(new CursorWindow[var8.size()]), var2, var3);
   }

   private DataHolder(DataHolder.Builder var1, int var2, Bundle var3) {
      this(var1.zaa, zaf(var1, -1), var2, null);
   }

   public DataHolder(String[] var1, CursorWindow[] var2, int var3, Bundle var4) {
      this.zaa = 1;
      this.zag = Preconditions.checkNotNull(var1);
      this.zah = Preconditions.checkNotNull(var2);
      this.zai = var3;
      this.zaj = var4;
      this.zad();
   }

   public static DataHolder.Builder builder(String[] var0) {
      return new DataHolder.Builder(var0, null, null);
   }

   public static DataHolder empty(int var0) {
      return new DataHolder(zaf, var0, null);
   }

   private final void zae(String var1, int var2) {
      Bundle var3 = this.zab;
      if (var3 == null || !var3.containsKey(var1)) {
         var1 = String.valueOf(var1);
         if (var1.length() != 0) {
            var1 = "No such column: ".concat(var1);
         } else {
            var1 = new String("No such column: ");
         }

         throw new IllegalArgumentException(var1);
      } else if (this.isClosed()) {
         throw new IllegalArgumentException("Buffer is closed.");
      } else if (var2 < 0 || var2 >= this.zad) {
         throw new CursorIndexOutOfBoundsException(var2, this.zad);
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   private static CursorWindow[] zaf(DataHolder.Builder var0, int var1) {
      var1 = var0.zaa.length;
      byte var4 = 0;
      if (var1 == 0) {
         return new CursorWindow[0];
      } else {
         ArrayList var12 = var0.zab;
         int var5 = var12.size();
         CursorWindow var9 = new CursorWindow(false);
         ArrayList var11 = new ArrayList();
         var11.add(var9);
         var9.setNumColumns(var0.zaa.length);
         var1 = 0;

         for (int var2 = 0; var1 < var5; var1++) {
            RuntimeException var10000;
            label198: {
               boolean var6;
               try {
                  var6 = var9.allocRow();
               } catch (RuntimeException var32) {
                  var10000 = var32;
                  boolean var10001 = false;
                  break label198;
               }

               if (!var6) {
                  CursorWindow var10;
                  try {
                     StringBuilder var43 = new StringBuilder(72);
                     var43.append("Allocating additional cursor window for large data set (row ");
                     var43.append(var1);
                     var43.append(")");
                     Log.d("DataHolder", var43.toString());
                     var10 = new CursorWindow(false);
                     var10.setStartPosition(var1);
                     var10.setNumColumns(var0.zaa.length);
                     var11.add(var10);
                  } catch (RuntimeException var31) {
                     var10000 = var31;
                     boolean var48 = false;
                     break label198;
                  }

                  var9 = var10;

                  try {
                     if (!var10.allocRow()) {
                        Log.e("DataHolder", "Unable to allocate row to hold data.");
                        var11.remove(var10);
                        return var11.toArray(new CursorWindow[var11.size()]);
                     }
                  } catch (RuntimeException var30) {
                     var10000 = var30;
                     boolean var49 = false;
                     break label198;
                  }
               }

               Map var14;
               try {
                  var14 = (Map)var12.get(var1);
               } catch (RuntimeException var29) {
                  var10000 = var29;
                  boolean var50 = false;
                  break label198;
               }

               int var3 = 0;
               var6 = true;

               label174: {
                  while (true) {
                     try {
                        if (var3 >= var0.zaa.length) {
                           break;
                        }
                     } catch (RuntimeException var28) {
                        var10000 = var28;
                        boolean var51 = false;
                        break label198;
                     }

                     if (!var6) {
                        break label174;
                     }

                     Object var13;
                     String var45;
                     try {
                        var45 = var0.zaa[var3];
                        var13 = var14.get(var45);
                     } catch (RuntimeException var20) {
                        var10000 = var20;
                        boolean var52 = false;
                        break label198;
                     }

                     if (var13 == null) {
                        try {
                           var6 = var9.putNull(var1, var3);
                        } catch (RuntimeException var19) {
                           var10000 = var19;
                           boolean var62 = false;
                           break label198;
                        }
                     } else {
                        label204: {
                           try {
                              if (var13 instanceof String) {
                                 var6 = var9.putString((String)var13, var1, var3);
                                 break label204;
                              }
                           } catch (RuntimeException var23) {
                              var10000 = var23;
                              boolean var53 = false;
                              break label198;
                           }

                           try {
                              if (var13 instanceof Long) {
                                 var6 = var9.putLong((Long)var13, var1, var3);
                                 break label204;
                              }
                           } catch (RuntimeException var27) {
                              var10000 = var27;
                              boolean var54 = false;
                              break label198;
                           }

                           try {
                              if (var13 instanceof Integer) {
                                 var6 = var9.putLong((long)((Integer)var13).intValue(), var1, var3);
                                 break label204;
                              }
                           } catch (RuntimeException var22) {
                              var10000 = var22;
                              boolean var55 = false;
                              break label198;
                           }

                           long var7;
                           label202: {
                              label152: {
                                 label151: {
                                    try {
                                       if (!(var13 instanceof Boolean)) {
                                          break label152;
                                       }

                                       if (!(Boolean)var13) {
                                          break label151;
                                       }
                                    } catch (RuntimeException var26) {
                                       var10000 = var26;
                                       boolean var56 = false;
                                       break label198;
                                    }

                                    var7 = 1L;
                                    break label202;
                                 }

                                 var7 = 0L;
                                 break label202;
                              }

                              try {
                                 if (var13 instanceof byte[]) {
                                    var6 = var9.putBlob((byte[])var13, var1, var3);
                                    break label204;
                                 }
                              } catch (RuntimeException var25) {
                                 var10000 = var25;
                                 boolean var58 = false;
                                 break label198;
                              }

                              try {
                                 if (var13 instanceof Double) {
                                    var6 = var9.putDouble((Double)var13, var1, var3);
                                    break label204;
                                 }
                              } catch (RuntimeException var21) {
                                 var10000 = var21;
                                 boolean var59 = false;
                                 break label198;
                              }

                              try {
                                 if (var13 instanceof Float) {
                                    var6 = var9.putDouble((double)((Float)var13).floatValue(), var1, var3);
                                    break label204;
                                 }
                              } catch (RuntimeException var24) {
                                 var10000 = var24;
                                 boolean var60 = false;
                                 break label198;
                              }

                              try {
                                 String var47 = var13.toString();
                                 var1 = String.valueOf(var45).length();
                                 var2 = var47.length();
                                 StringBuilder var44 = new StringBuilder(var1 + 32 + var2);
                                 var44.append("Unsupported object for column ");
                                 var44.append(var45);
                                 var44.append(": ");
                                 var44.append(var47);
                                 IllegalArgumentException var33 = new IllegalArgumentException(var44.toString());
                                 throw var33;
                              } catch (RuntimeException var15) {
                                 var10000 = var15;
                                 boolean var61 = false;
                                 break label198;
                              }
                           }

                           try {
                              var6 = var9.putLong(var7, var1, var3);
                           } catch (RuntimeException var18) {
                              var10000 = var18;
                              boolean var57 = false;
                              break label198;
                           }
                        }
                     }

                     var3++;
                  }

                  if (var6) {
                     var2 = 0;
                     continue;
                  }
               }

               label116:
               if (!var2) {
                  try {
                     StringBuilder var46 = new StringBuilder(74);
                     var46.append("Couldn't populate window data for row ");
                     var46.append(var1);
                     var46.append(" - allocating new window.");
                     Log.d("DataHolder", var46.toString());
                     var9.freeLastRow();
                     var9 = new CursorWindow(false);
                     var9.setStartPosition(var1);
                     var9.setNumColumns(var0.zaa.length);
                     var11.add(var9);
                  } catch (RuntimeException var17) {
                     var10000 = var17;
                     boolean var63 = false;
                     break label116;
                  }

                  var1--;
                  var2 = 1;
                  continue;
               } else {
                  try {
                     zad var35 = new zad("Could not add the value to a new CursorWindow. The size of value may be larger than what a CursorWindow can handle.");
                     throw var35;
                  } catch (RuntimeException var16) {
                     var10000 = var16;
                     boolean var64 = false;
                  }
               }
            }

            RuntimeException var34 = var10000;
            var2 = var11.size();

            for (int var39 = var4; var39 < var2; var39++) {
               ((CursorWindow)var11.get(var39)).close();
            }

            throw var34;
         }

         return var11.toArray(new CursorWindow[var11.size()]);
      }
   }

   @Override
   public void close() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.NullPointerException: Cannot invoke "org.jetbrains.java.decompiler.util.collections.fixed.FastFixedSet.contains(Object)" because "predset" is null
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.FastExtendedPostdominanceHelper.lambda$removeErroneousNodes$1(FastExtendedPostdominanceHelper.java:231)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.FastExtendedPostdominanceHelper.iterateReachability(FastExtendedPostdominanceHelper.java:373)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.FastExtendedPostdominanceHelper.removeErroneousNodes(FastExtendedPostdominanceHelper.java:207)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.FastExtendedPostdominanceHelper.getExtendedPostdominators(FastExtendedPostdominanceHelper.java:63)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.findGeneralStatement(DomHelper.java:516)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.processStatement(DomHelper.java:451)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.processStatement(DomHelper.java:358)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:208)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 0
      // 01: monitorenter
      // 02: aload 0
      // 03: getfield com/google/android/gms/common/data/DataHolder.zae Z
      // 06: ifne 27
      // 09: aload 0
      // 0a: bipush 1
      // 0b: putfield com/google/android/gms/common/data/DataHolder.zae Z
      // 0e: bipush 0
      // 0f: istore 1
      // 10: aload 0
      // 11: getfield com/google/android/gms/common/data/DataHolder.zah [Landroid/database/CursorWindow;
      // 14: astore 2
      // 15: iload 1
      // 16: aload 2
      // 17: arraylength
      // 18: if_icmpge 27
      // 1b: aload 2
      // 1c: iload 1
      // 1d: aaload
      // 1e: invokevirtual android/database/CursorWindow.close ()V
      // 21: iinc 1 1
      // 24: goto 10
      // 27: aload 0
      // 28: monitorexit
      // 29: return
      // 2a: astore 2
      // 2b: aload 0
      // 2c: monitorexit
      // 2d: aload 2
      // 2e: athrow
   }

   @Override
   protected final void finalize() throws Throwable {
      try {
         if (this.zak && this.zah.length > 0 && !this.isClosed()) {
            this.close();
            String var2 = this.toString();
            int var1 = String.valueOf(var2).length();
            StringBuilder var3 = new StringBuilder(var1 + 178);
            var3.append(
               "Internal data leak within a DataBuffer object detected!  Be sure to explicitly call release() on all DataBuffer extending objects when you are done with them. (internal object: "
            );
            var3.append(var2);
            var3.append(")");
            Log.e("DataBuffer", var3.toString());
         }
      } finally {
         super.finalize();
      }
   }

   public boolean getBoolean(String var1, int var2, int var3) {
      this.zae(var1, var2);
      return Long.valueOf(this.zah[var3].getLong(var2, this.zab.getInt(var1))) == 1L;
   }

   public byte[] getByteArray(String var1, int var2, int var3) {
      this.zae(var1, var2);
      return this.zah[var3].getBlob(var2, this.zab.getInt(var1));
   }

   public int getCount() {
      return this.zad;
   }

   public int getInteger(String var1, int var2, int var3) {
      this.zae(var1, var2);
      return this.zah[var3].getInt(var2, this.zab.getInt(var1));
   }

   public long getLong(String var1, int var2, int var3) {
      this.zae(var1, var2);
      return this.zah[var3].getLong(var2, this.zab.getInt(var1));
   }

   public Bundle getMetadata() {
      return this.zaj;
   }

   public int getStatusCode() {
      return this.zai;
   }

   public String getString(String var1, int var2, int var3) {
      this.zae(var1, var2);
      return this.zah[var3].getString(var2, this.zab.getInt(var1));
   }

   public int getWindowIndex(int var1) {
      int var3 = 0;
      boolean var5;
      if (var1 >= 0 && var1 < this.zad) {
         var5 = true;
      } else {
         var5 = false;
      }

      Preconditions.checkState(var5);

      int var2;
      int var4;
      while (true) {
         int[] var6 = this.zac;
         var4 = var6.length;
         var2 = var3;
         if (var3 >= var4) {
            break;
         }

         if (var1 < var6[var3]) {
            var2 = var3 - 1;
            break;
         }

         var3++;
      }

      var1 = var2;
      if (var2 == var4) {
         var1 = var2 - 1;
      }

      return var1;
   }

   public boolean hasColumn(String var1) {
      return this.zab.containsKey(var1);
   }

   public boolean hasNull(String var1, int var2, int var3) {
      this.zae(var1, var2);
      return this.zah[var3].isNull(var2, this.zab.getInt(var1));
   }

   public boolean isClosed() {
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
      // 0: aload 0
      // 1: monitorenter
      // 2: aload 0
      // 3: getfield com/google/android/gms/common/data/DataHolder.zae Z
      // 6: istore 1
      // 7: aload 0
      // 8: monitorexit
      // 9: iload 1
      // a: ireturn
      // b: astore 2
      // c: aload 0
      // d: monitorexit
      // e: aload 2
      // f: athrow
   }

   public final void writeToParcel(Parcel var1, int var2) {
      int var3 = SafeParcelWriter.beginObjectHeader(var1);
      SafeParcelWriter.writeStringArray(var1, 1, this.zag, false);
      SafeParcelWriter.writeTypedArray(var1, 2, this.zah, var2, false);
      SafeParcelWriter.writeInt(var1, 3, this.getStatusCode());
      SafeParcelWriter.writeBundle(var1, 4, this.getMetadata(), false);
      SafeParcelWriter.writeInt(var1, 1000, this.zaa);
      SafeParcelWriter.finishObjectHeader(var1, var3);
      if ((var2 & 1) != 0) {
         this.close();
      }
   }

   public final double zaa(String var1, int var2, int var3) {
      this.zae(var1, var2);
      return this.zah[var3].getDouble(var2, this.zab.getInt(var1));
   }

   public final float zab(String var1, int var2, int var3) {
      this.zae(var1, var2);
      return this.zah[var3].getFloat(var2, this.zab.getInt(var1));
   }

   public final void zac(String var1, int var2, int var3, CharArrayBuffer var4) {
      this.zae(var1, var2);
      this.zah[var3].copyStringToBuffer(var2, this.zab.getInt(var1), var4);
   }

   public final void zad() {
      this.zab = new Bundle();
      int var2 = 0;
      int var1 = 0;

      while (true) {
         String[] var4 = this.zag;
         if (var1 >= var4.length) {
            this.zac = new int[this.zah.length];
            var1 = 0;

            while (true) {
               CursorWindow[] var6 = this.zah;
               if (var2 >= var6.length) {
                  this.zad = var1;
                  return;
               }

               this.zac[var2] = var1;
               int var3 = var6[var2].getStartPosition();
               var1 += this.zah[var2].getNumRows() - (var1 - var3);
               var2++;
            }
         }

         this.zab.putInt(var4[var1], var1);
         var1++;
      }
   }

   public static class Builder {
      private final String[] zaa;
      private final ArrayList<HashMap<String, Object>> zab;
      private final HashMap<Object, Integer> zac;

      public DataHolder build(int var1) {
         return new DataHolder(this, var1, null, null);
      }

      public DataHolder build(int var1, Bundle var2) {
         return new DataHolder(this, var1, var2, -1, null);
      }

      public DataHolder.Builder withRow(ContentValues var1) {
         Asserts.checkNotNull(var1);
         HashMap var2 = new HashMap(var1.size());

         for (Entry var4 : var1.valueSet()) {
            var2.put((String)var4.getKey(), var4.getValue());
         }

         return this.zaa(var2);
      }

      public DataHolder.Builder zaa(HashMap<String, Object> var1) {
         Asserts.checkNotNull(var1);
         this.zab.add(var1);
         return this;
      }
   }
}
