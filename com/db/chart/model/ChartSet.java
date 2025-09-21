package com.db.chart.model;

import java.util.ArrayList;
import java.util.Iterator;

public abstract class ChartSet {
   private static final String TAG = "chart.model.ChartSet";
   private float mAlpha;
   private final ArrayList<ChartEntry> mEntries = new ArrayList<>();
   private boolean mIsVisible;

   ChartSet() {
      this.mAlpha = 1.0F;
      this.mIsVisible = false;
   }

   private void setValue(int var1, float var2) {
      this.mEntries.get(var1).setValue(var2);
   }

   void addEntry(ChartEntry var1) {
      if (var1 != null) {
         this.mEntries.add(var1);
      } else {
         throw new IllegalArgumentException("Chart entry added can't be null object.");
      }
   }

   public float getAlpha() {
      return this.mAlpha;
   }

   public ArrayList<ChartEntry> getEntries() {
      return this.mEntries;
   }

   public ChartEntry getEntry(int var1) {
      return this.mEntries.get(var1);
   }

   public String getLabel(int var1) {
      return this.mEntries.get(var1).getLabel();
   }

   public float[][] getScreenPoints() {
      int var2 = this.size();
      float[][] var3 = new float[var2][2];

      for (int var1 = 0; var1 < var2; var1++) {
         var3[var1][0] = this.mEntries.get(var1).getX();
         var3[var1][1] = this.mEntries.get(var1).getY();
      }

      return var3;
   }

   public float getValue(int var1) {
      return this.mEntries.get(var1).getValue();
   }

   public boolean isVisible() {
      return this.mIsVisible;
   }

   public void setAlpha(float var1) {
      if (!(var1 < 1.0F)) {
         var1 = 1.0F;
      }

      this.mAlpha = var1;
   }

   void setShadow(float var1, float var2, float var3, int var4) {
      Iterator var5 = this.getEntries().iterator();

      while (var5.hasNext()) {
         ((ChartEntry)var5.next()).setShadow(var1, var2, var3, var4);
      }
   }

   public void setVisible(boolean var1) {
      this.mIsVisible = var1;
   }

   public int size() {
      return this.mEntries.size();
   }

   @Override
   public String toString() {
      return this.mEntries.toString();
   }

   public void updateValues(float[] var1) {
      int var3 = this.size();
      if (var1.length != var3) {
         throw new IllegalArgumentException("New set values given doesn't match previous number of entries.");
      } else {
         for (int var2 = 0; var2 < var3; var2++) {
            this.setValue(var2, var1[var2]);
         }
      }
   }
}
