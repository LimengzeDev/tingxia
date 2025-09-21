package com.scwang.smart.refresh.layout.constant;

public enum RefreshState {
   LoadFinish,
   LoadReleased,
   Loading,
   None,
   PullDownCanceled,
   PullDownToRefresh,
   PullUpCanceled,
   PullUpToLoad,
   RefreshFinish,
   RefreshReleased,
   Refreshing,
   ReleaseToLoad,
   ReleaseToRefresh,
   ReleaseToTwoLevel,
   TwoLevel,
   TwoLevelFinish,
   TwoLevelReleased;

   private static final RefreshState[] $VALUES;
   public final boolean isDragging;
   public final boolean isFinishing;
   public final boolean isFooter;
   public final boolean isHeader;
   public final boolean isOpening;
   public final boolean isReleaseToOpening;
   public final boolean isTwoLevel;

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      RefreshState var1 = new RefreshState(0, false, false, false, false, false);
      None = var1;
      RefreshState var4 = new RefreshState(1, true, false, false, false, false);
      PullDownToRefresh = var4;
      RefreshState var5 = new RefreshState(2, true, false, false, false, false);
      PullUpToLoad = var5;
      RefreshState var13 = new RefreshState(1, false, false, false, false, false);
      PullDownCanceled = var13;
      RefreshState var0 = new RefreshState(2, false, false, false, false, false);
      PullUpCanceled = var0;
      RefreshState var11 = new RefreshState(1, true, false, false, false, true);
      ReleaseToRefresh = var11;
      RefreshState var8 = new RefreshState(2, true, false, false, false, true);
      ReleaseToLoad = var8;
      RefreshState var10 = new RefreshState(1, true, false, false, true, true);
      ReleaseToTwoLevel = var10;
      RefreshState var15 = new RefreshState(1, false, false, false, true, false);
      TwoLevelReleased = var15;
      RefreshState var3 = new RefreshState(1, false, false, false, false, false);
      RefreshReleased = var3;
      RefreshState var7 = new RefreshState(2, false, false, false, false, false);
      LoadReleased = var7;
      RefreshState var16 = new RefreshState(1, false, true, false, false, false);
      Refreshing = var16;
      RefreshState var14 = new RefreshState(2, false, true, false, false, false);
      Loading = var14;
      RefreshState var9 = new RefreshState(1, false, true, false, true, false);
      TwoLevel = var9;
      RefreshState var2 = new RefreshState(1, false, false, true, false, false);
      RefreshFinish = var2;
      RefreshState var6 = new RefreshState(2, false, false, true, false, false);
      LoadFinish = var6;
      RefreshState var12 = new RefreshState(1, false, false, true, true, false);
      TwoLevelFinish = var12;
      $VALUES = new RefreshState[]{var1, var4, var5, var13, var0, var11, var8, var10, var15, var3, var7, var16, var14, var9, var2, var6, var12};
   }

   private RefreshState(int var3, boolean var4, boolean var5, boolean var6, boolean var7, boolean var8) {
      boolean var10 = false;
      boolean var9;
      if (var3 == 1) {
         var9 = true;
      } else {
         var9 = false;
      }

      this.isHeader = var9;
      var9 = var10;
      if (var3 == 2) {
         var9 = true;
      }

      this.isFooter = var9;
      this.isDragging = var4;
      this.isOpening = var5;
      this.isFinishing = var6;
      this.isTwoLevel = var7;
      this.isReleaseToOpening = var8;
   }

   public RefreshState toFooter() {
      return this.isHeader && !this.isTwoLevel ? values()[this.ordinal() + 1] : this;
   }

   public RefreshState toHeader() {
      return this.isFooter && !this.isTwoLevel ? values()[this.ordinal() - 1] : this;
   }
}
