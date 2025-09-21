package com.gyf.immersionbar;

public class BarProperties {
   private int actionBarHeight;
   private boolean hasNavigationBar;
   private boolean landscapeLeft;
   private boolean landscapeRight;
   private int navigationBarHeight;
   private int navigationBarWidth;
   private int notchHeight;
   private boolean notchScreen;
   private boolean portrait;
   private int statusBarHeight;

   public int getActionBarHeight() {
      return this.actionBarHeight;
   }

   public int getNavigationBarHeight() {
      return this.navigationBarHeight;
   }

   public int getNavigationBarWidth() {
      return this.navigationBarWidth;
   }

   public int getNotchHeight() {
      return this.notchHeight;
   }

   public int getStatusBarHeight() {
      return this.statusBarHeight;
   }

   public boolean hasNavigationBar() {
      return this.hasNavigationBar;
   }

   public boolean isLandscapeLeft() {
      return this.landscapeLeft;
   }

   public boolean isLandscapeRight() {
      return this.landscapeRight;
   }

   public boolean isNotchScreen() {
      return this.notchScreen;
   }

   public boolean isPortrait() {
      return this.portrait;
   }

   void setActionBarHeight(int var1) {
      this.actionBarHeight = var1;
   }

   void setLandscapeLeft(boolean var1) {
      this.landscapeLeft = var1;
   }

   void setLandscapeRight(boolean var1) {
      this.landscapeRight = var1;
   }

   void setNavigationBar(boolean var1) {
      this.hasNavigationBar = var1;
   }

   void setNavigationBarHeight(int var1) {
      this.navigationBarHeight = var1;
   }

   void setNavigationBarWidth(int var1) {
      this.navigationBarWidth = var1;
   }

   void setNotchHeight(int var1) {
      this.notchHeight = var1;
   }

   void setNotchScreen(boolean var1) {
      this.notchScreen = var1;
   }

   void setPortrait(boolean var1) {
      this.portrait = var1;
   }

   void setStatusBarHeight(int var1) {
      this.statusBarHeight = var1;
   }
}
