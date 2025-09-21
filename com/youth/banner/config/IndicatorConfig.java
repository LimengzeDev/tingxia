package com.youth.banner.config;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

public class IndicatorConfig {
   private boolean attachToBanner;
   private int currentPosition;
   private int gravity = 1;
   private int height;
   private int indicatorSize;
   private int indicatorSpace = BannerConfig.INDICATOR_SPACE;
   private IndicatorConfig.Margins margins;
   private int normalColor;
   private int normalWidth = BannerConfig.INDICATOR_NORMAL_WIDTH;
   private int radius;
   private int selectedColor;
   private int selectedWidth = BannerConfig.INDICATOR_SELECTED_WIDTH;

   public IndicatorConfig() {
      this.normalColor = -1996488705;
      this.selectedColor = -2013265920;
      this.radius = BannerConfig.INDICATOR_RADIUS;
      this.height = BannerConfig.INDICATOR_HEIGHT;
      this.attachToBanner = true;
   }

   public int getCurrentPosition() {
      return this.currentPosition;
   }

   public int getGravity() {
      return this.gravity;
   }

   public int getHeight() {
      return this.height;
   }

   public int getIndicatorSize() {
      return this.indicatorSize;
   }

   public int getIndicatorSpace() {
      return this.indicatorSpace;
   }

   public IndicatorConfig.Margins getMargins() {
      if (this.margins == null) {
         this.setMargins(new IndicatorConfig.Margins());
      }

      return this.margins;
   }

   public int getNormalColor() {
      return this.normalColor;
   }

   public int getNormalWidth() {
      return this.normalWidth;
   }

   public int getRadius() {
      return this.radius;
   }

   public int getSelectedColor() {
      return this.selectedColor;
   }

   public int getSelectedWidth() {
      return this.selectedWidth;
   }

   public boolean isAttachToBanner() {
      return this.attachToBanner;
   }

   public IndicatorConfig setAttachToBanner(boolean var1) {
      this.attachToBanner = var1;
      return this;
   }

   public IndicatorConfig setCurrentPosition(int var1) {
      this.currentPosition = var1;
      return this;
   }

   public IndicatorConfig setGravity(int var1) {
      this.gravity = var1;
      return this;
   }

   public IndicatorConfig setHeight(int var1) {
      this.height = var1;
      return this;
   }

   public IndicatorConfig setIndicatorSize(int var1) {
      this.indicatorSize = var1;
      return this;
   }

   public IndicatorConfig setIndicatorSpace(int var1) {
      this.indicatorSpace = var1;
      return this;
   }

   public IndicatorConfig setMargins(IndicatorConfig.Margins var1) {
      this.margins = var1;
      return this;
   }

   public IndicatorConfig setNormalColor(int var1) {
      this.normalColor = var1;
      return this;
   }

   public IndicatorConfig setNormalWidth(int var1) {
      this.normalWidth = var1;
      return this;
   }

   public IndicatorConfig setRadius(int var1) {
      this.radius = var1;
      return this;
   }

   public IndicatorConfig setSelectedColor(int var1) {
      this.selectedColor = var1;
      return this;
   }

   public IndicatorConfig setSelectedWidth(int var1) {
      this.selectedWidth = var1;
      return this;
   }

   @Retention(RetentionPolicy.SOURCE)
   public @interface Direction {
      int CENTER = 1;
      int LEFT = 0;
      int RIGHT = 2;
   }

   public static class Margins {
      public int bottomMargin;
      public int leftMargin;
      public int rightMargin;
      public int topMargin;

      public Margins() {
         this(BannerConfig.INDICATOR_MARGIN);
      }

      public Margins(int var1) {
         this(var1, var1, var1, var1);
      }

      public Margins(int var1, int var2, int var3, int var4) {
         this.leftMargin = var1;
         this.topMargin = var2;
         this.rightMargin = var3;
         this.bottomMargin = var4;
      }
   }
}
