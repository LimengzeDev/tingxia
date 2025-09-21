package org.jaudiotagger.audio.aiff;

public enum AiffTagFieldKey {
   TIMESTAMP;

   private static final AiffTagFieldKey[] $VALUES;
   private String fieldName;

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      AiffTagFieldKey var0 = new AiffTagFieldKey("TIMESTAMP");
      TIMESTAMP = var0;
      $VALUES = new AiffTagFieldKey[]{var0};
   }

   private AiffTagFieldKey(String var3) {
      this.fieldName = var3;
   }

   public String getFieldName() {
      return this.fieldName;
   }
}
