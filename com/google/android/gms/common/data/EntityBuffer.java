package com.google.android.gms.common.data;

import com.google.android.gms.common.internal.Preconditions;
import java.util.ArrayList;

public abstract class EntityBuffer<T> extends AbstractDataBuffer<T> {
   private boolean zaa = false;
   private ArrayList<Integer> zab;

   protected EntityBuffer(DataHolder var1) {
      super(var1);
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private final void zab() {
      synchronized (this){} // $VF: monitorenter 

      Throwable var10000;
      label566: {
         label571: {
            int var2;
            ArrayList var4;
            try {
               if (this.zaa) {
                  break label571;
               }

               var2 = Preconditions.checkNotNull(this.mDataHolder).getCount();
               var4 = new ArrayList();
               this.zab = var4;
            } catch (Throwable var97) {
               var10000 = var97;
               boolean var10001 = false;
               break label566;
            }

            if (var2 > 0) {
               String var5;
               String var7;
               try {
                  var4.add(0);
                  var7 = this.getPrimaryDataMarkerColumn();
                  int var1 = this.mDataHolder.getWindowIndex(0);
                  var5 = this.mDataHolder.getString(var7, 0, var1);
               } catch (Throwable var95) {
                  var10000 = var95;
                  boolean var104 = false;
                  break label566;
               }

               int var98 = 1;

               while (var98 < var2) {
                  int var3;
                  String var6;
                  try {
                     var3 = this.mDataHolder.getWindowIndex(var98);
                     var6 = this.mDataHolder.getString(var7, var98, var3);
                  } catch (Throwable var94) {
                     var10000 = var94;
                     boolean var105 = false;
                     break label566;
                  }

                  if (var6 == null) {
                     try {
                        var2 = String.valueOf(var7).length();
                        StringBuilder var101 = new StringBuilder(var2 + 78);
                        var101.append("Missing value for markerColumn: ");
                        var101.append(var7);
                        var101.append(", at row: ");
                        var101.append(var98);
                        var101.append(", for window: ");
                        var101.append(var3);
                        NullPointerException var103 = new NullPointerException(var101.toString());
                        throw var103;
                     } catch (Throwable var90) {
                        var10000 = var90;
                        boolean var107 = false;
                        break label566;
                     }
                  }

                  String var100 = var5;

                  label543: {
                     try {
                        if (var6.equals(var5)) {
                           break label543;
                        }

                        this.zab.add(var98);
                     } catch (Throwable var96) {
                        var10000 = var96;
                        boolean var106 = false;
                        break label566;
                     }

                     var100 = var6;
                  }

                  var98++;
                  var5 = var100;
               }
            }

            try {
               this.zaa = true;
            } catch (Throwable var93) {
               var10000 = var93;
               boolean var108 = false;
               break label566;
            }
         }

         try {
            // $VF: monitorexit
         } catch (Throwable var92) {
            var10000 = var92;
            boolean var109 = false;
            break label566;
         }

         label529:
         try {
            return;
         } catch (Throwable var91) {
            var10000 = var91;
            boolean var110 = false;
            break label529;
         }
      }

      while (true) {
         Throwable var102 = var10000;

         try {
            // $VF: monitorexit
            throw var102;
         } catch (Throwable var89) {
            var10000 = var89;
            boolean var111 = false;
            continue;
         }
      }
   }

   @Override
   public final T get(int var1) {
      this.zab();
      int var5 = this.zaa(var1);
      byte var4 = 0;
      int var2 = var4;
      if (var1 >= 0) {
         if (var1 == this.zab.size()) {
            var2 = var4;
         } else {
            int var3;
            if (var1 == this.zab.size() - 1) {
               var2 = Preconditions.checkNotNull(this.mDataHolder).getCount();
               var3 = this.zab.get(var1);
            } else {
               var2 = this.zab.get(var1 + 1);
               var3 = this.zab.get(var1);
            }

            var2 -= var3;
            if (var2 == 1) {
               var2 = this.zaa(var1);
               var1 = Preconditions.checkNotNull(this.mDataHolder).getWindowIndex(var2);
               String var6 = this.getChildDataMarkerColumn();
               if (var6 != null && this.mDataHolder.getString(var6, var2, var1) == null) {
                  var2 = var4;
               } else {
                  var2 = 1;
               }
            }
         }
      }

      return this.getEntry(var5, var2);
   }

   protected String getChildDataMarkerColumn() {
      return null;
   }

   @Override
   public int getCount() {
      this.zab();
      return this.zab.size();
   }

   protected abstract T getEntry(int var1, int var2);

   protected abstract String getPrimaryDataMarkerColumn();

   final int zaa(int var1) {
      if (var1 >= 0 && var1 < this.zab.size()) {
         return this.zab.get(var1);
      } else {
         StringBuilder var2 = new StringBuilder(53);
         var2.append("Position ");
         var2.append(var1);
         var2.append(" is out of bounds for this buffer");
         throw new IllegalArgumentException(var2.toString());
      }
   }
}
