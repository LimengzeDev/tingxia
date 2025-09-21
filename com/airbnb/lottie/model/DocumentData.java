package com.airbnb.lottie.model;

public class DocumentData {
   public float baselineShift;
   public int color;
   public String fontName;
   public DocumentData.Justification justification;
   public float lineHeight;
   public float size;
   public int strokeColor;
   public boolean strokeOverFill;
   public float strokeWidth;
   public String text;
   public int tracking;

   public DocumentData() {
   }

   public DocumentData(
      String var1, String var2, float var3, DocumentData.Justification var4, int var5, float var6, float var7, int var8, int var9, float var10, boolean var11
   ) {
      this.set(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11);
   }

   @Override
   public int hashCode() {
      int var2 = (int)((float)((this.text.hashCode() * 31 + this.fontName.hashCode()) * 31) + this.size);
      int var3 = this.justification.ordinal();
      int var1 = this.tracking;
      long var4 = (long)Float.floatToRawIntBits(this.lineHeight);
      return (((var2 * 31 + var3) * 31 + var1) * 31 + (int)(var4 ^ var4 >>> 32)) * 31 + this.color;
   }

   public void set(
      String var1, String var2, float var3, DocumentData.Justification var4, int var5, float var6, float var7, int var8, int var9, float var10, boolean var11
   ) {
      this.text = var1;
      this.fontName = var2;
      this.size = var3;
      this.justification = var4;
      this.tracking = var5;
      this.lineHeight = var6;
      this.baselineShift = var7;
      this.color = var8;
      this.strokeColor = var9;
      this.strokeWidth = var10;
      this.strokeOverFill = var11;
   }

   public static enum Justification {
      CENTER,
      LEFT_ALIGN,
      RIGHT_ALIGN;
      private static final DocumentData.Justification[] $VALUES;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         DocumentData.Justification var0 = new DocumentData.Justification();
         LEFT_ALIGN = var0;
         DocumentData.Justification var1 = new DocumentData.Justification();
         RIGHT_ALIGN = var1;
         DocumentData.Justification var2 = new DocumentData.Justification();
         CENTER = var2;
         $VALUES = new DocumentData.Justification[]{var0, var1, var2};
      }
   }
}
