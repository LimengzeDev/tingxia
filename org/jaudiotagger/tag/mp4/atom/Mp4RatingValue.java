package org.jaudiotagger.tag.mp4.atom;

public enum Mp4RatingValue {
   CLEAN,
   EXPLICIT;

   private static final Mp4RatingValue[] $VALUES;
   private String description;
   private int id;

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      Mp4RatingValue var0 = new Mp4RatingValue("Clean", 2);
      CLEAN = var0;
      Mp4RatingValue var1 = new Mp4RatingValue("Explicit", 4);
      EXPLICIT = var1;
      $VALUES = new Mp4RatingValue[]{var0, var1};
   }

   private Mp4RatingValue(String var3, int var4) {
      this.description = var3;
      this.id = var4;
   }

   public String getDescription() {
      return this.description;
   }

   public int getId() {
      return this.id;
   }
}
