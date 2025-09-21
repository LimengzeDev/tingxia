package org.jaudiotagger.tag.reference;

public enum Tagger {
   BEATUNES,
   FOOBAR2000,
   GODFATHER,
   ITUNES,
   JAIKOZ,
   JRIVER,
   MEDIAPLAYER,
   MEDIA_MONKEY,
   MP3TAG,
   PICARD,
   SONGBIRD,
   TAGSCANNER,
   TAG_AND_RENAME,
   WINAMP,
   XIPH;

   private static final Tagger[] $VALUES;
   private int compatability;
   private String desc;

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      Tagger var14 = new Tagger(0, "iTunes");
      ITUNES = var14;
      Tagger var0 = new Tagger(1, "Windows Media Player");
      MEDIAPLAYER = var0;
      Tagger var2 = new Tagger(2, "Winamp");
      WINAMP = var2;
      Tagger var12 = new Tagger(3, "Mp3 Tag");
      MP3TAG = var12;
      Tagger var5 = new Tagger(4, "Media Monkey");
      MEDIA_MONKEY = var5;
      Tagger var6 = new Tagger(5, "Tag and Rename");
      TAG_AND_RENAME = var6;
      Tagger var13 = new Tagger(6, "Picard");
      PICARD = var13;
      Tagger var1 = new Tagger(7, "Jaikoz");
      JAIKOZ = var1;
      Tagger var9 = new Tagger(8, "Tagscanner");
      TAGSCANNER = var9;
      Tagger var3 = new Tagger(9, "Xiph");
      XIPH = var3;
      Tagger var11 = new Tagger(10, "Foobar2000");
      FOOBAR2000 = var11;
      Tagger var7 = new Tagger(11, "Beatunes");
      BEATUNES = var7;
      Tagger var4 = new Tagger(12, "Songbird");
      SONGBIRD = var4;
      Tagger var8 = new Tagger(13, "JRiver");
      JRIVER = var8;
      Tagger var10 = new Tagger(14, "The Godfather");
      GODFATHER = var10;
      $VALUES = new Tagger[]{var14, var0, var2, var12, var5, var6, var13, var1, var9, var3, var11, var7, var4, var8, var10};
   }

   private Tagger(int var3, String var4) {
      this.compatability = var3;
      this.desc = var4;
   }

   @Override
   public String toString() {
      return this.desc;
   }
}
