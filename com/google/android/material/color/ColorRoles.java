package com.google.android.material.color;

public final class ColorRoles {
   private final int accent;
   private final int accentContainer;
   private final int onAccent;
   private final int onAccentContainer;

   ColorRoles(int var1, int var2, int var3, int var4) {
      this.accent = var1;
      this.onAccent = var2;
      this.accentContainer = var3;
      this.onAccentContainer = var4;
   }

   public int getAccent() {
      return this.accent;
   }

   public int getAccentContainer() {
      return this.accentContainer;
   }

   public int getOnAccent() {
      return this.onAccent;
   }

   public int getOnAccentContainer() {
      return this.onAccentContainer;
   }
}
