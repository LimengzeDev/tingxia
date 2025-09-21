package com.luck.picture.lib.style;

public class PictureSelectorStyle {
   private AlbumWindowStyle albumWindowStyle;
   private BottomNavBarStyle bottomBarStyle;
   private SelectMainStyle selectMainStyle;
   private TitleBarStyle titleBarStyle;
   private PictureWindowAnimationStyle windowAnimationStyle;

   public AlbumWindowStyle getAlbumWindowStyle() {
      AlbumWindowStyle var2 = this.albumWindowStyle;
      AlbumWindowStyle var1 = var2;
      if (var2 == null) {
         var1 = new AlbumWindowStyle();
      }

      return var1;
   }

   public BottomNavBarStyle getBottomBarStyle() {
      BottomNavBarStyle var2 = this.bottomBarStyle;
      BottomNavBarStyle var1 = var2;
      if (var2 == null) {
         var1 = new BottomNavBarStyle();
      }

      return var1;
   }

   public SelectMainStyle getSelectMainStyle() {
      SelectMainStyle var2 = this.selectMainStyle;
      SelectMainStyle var1 = var2;
      if (var2 == null) {
         var1 = new SelectMainStyle();
      }

      return var1;
   }

   public TitleBarStyle getTitleBarStyle() {
      TitleBarStyle var2 = this.titleBarStyle;
      TitleBarStyle var1 = var2;
      if (var2 == null) {
         var1 = new TitleBarStyle();
      }

      return var1;
   }

   public PictureWindowAnimationStyle getWindowAnimationStyle() {
      if (this.windowAnimationStyle == null) {
         this.windowAnimationStyle = PictureWindowAnimationStyle.ofDefaultWindowAnimationStyle();
      }

      return this.windowAnimationStyle;
   }

   public void setAlbumWindowStyle(AlbumWindowStyle var1) {
      this.albumWindowStyle = var1;
   }

   public void setBottomBarStyle(BottomNavBarStyle var1) {
      this.bottomBarStyle = var1;
   }

   public void setSelectMainStyle(SelectMainStyle var1) {
      this.selectMainStyle = var1;
   }

   public void setTitleBarStyle(TitleBarStyle var1) {
      this.titleBarStyle = var1;
   }

   public void setWindowAnimationStyle(PictureWindowAnimationStyle var1) {
      this.windowAnimationStyle = var1;
   }
}
