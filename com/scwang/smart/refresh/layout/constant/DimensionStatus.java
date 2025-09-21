package com.scwang.smart.refresh.layout.constant;

public class DimensionStatus {
   public static final DimensionStatus CodeExact;
   public static final DimensionStatus CodeExactUnNotify;
   public static final DimensionStatus DeadLock;
   public static final DimensionStatus DeadLockUnNotify;
   public static final DimensionStatus Default;
   public static final DimensionStatus DefaultUnNotify;
   public static final DimensionStatus XmlExact;
   public static final DimensionStatus XmlExactUnNotify;
   public static final DimensionStatus XmlLayout;
   public static final DimensionStatus XmlLayoutUnNotify;
   public static final DimensionStatus XmlWrap;
   public static final DimensionStatus XmlWrapUnNotify;
   public static final DimensionStatus[] values;
   public final boolean notified;
   public final int ordinal;

   static {
      DimensionStatus var5 = new DimensionStatus(0, false);
      DefaultUnNotify = var5;
      DimensionStatus var4 = new DimensionStatus(1, true);
      Default = var4;
      DimensionStatus var9 = new DimensionStatus(2, false);
      XmlWrapUnNotify = var9;
      DimensionStatus var6 = new DimensionStatus(3, true);
      XmlWrap = var6;
      DimensionStatus var7 = new DimensionStatus(4, false);
      XmlExactUnNotify = var7;
      DimensionStatus var10 = new DimensionStatus(5, true);
      XmlExact = var10;
      DimensionStatus var0 = new DimensionStatus(6, false);
      XmlLayoutUnNotify = var0;
      DimensionStatus var3 = new DimensionStatus(7, true);
      XmlLayout = var3;
      DimensionStatus var8 = new DimensionStatus(8, false);
      CodeExactUnNotify = var8;
      DimensionStatus var11 = new DimensionStatus(9, true);
      CodeExact = var11;
      DimensionStatus var1 = new DimensionStatus(10, false);
      DeadLockUnNotify = var1;
      DimensionStatus var2 = new DimensionStatus(10, true);
      DeadLock = var2;
      values = new DimensionStatus[]{var5, var4, var9, var6, var7, var10, var0, var3, var8, var11, var1, var2};
   }

   private DimensionStatus(int var1, boolean var2) {
      this.ordinal = var1;
      this.notified = var2;
   }

   public boolean canReplaceWith(DimensionStatus var1) {
      int var3 = this.ordinal;
      int var2 = var1.ordinal;
      boolean var4;
      if (var3 < var2 || (!this.notified || CodeExact == this) && var3 == var2) {
         var4 = true;
      } else {
         var4 = false;
      }

      return var4;
   }

   public DimensionStatus notified() {
      return !this.notified ? values[this.ordinal + 1] : this;
   }

   public DimensionStatus unNotify() {
      if (this.notified) {
         DimensionStatus var1 = values[this.ordinal - 1];
         return !var1.notified ? var1 : DefaultUnNotify;
      } else {
         return this;
      }
   }
}
