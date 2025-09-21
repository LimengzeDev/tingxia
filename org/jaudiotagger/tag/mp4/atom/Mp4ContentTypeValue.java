package org.jaudiotagger.tag.mp4.atom;

public enum Mp4ContentTypeValue {
   AUDIO_BOOK,
   BOOKLET,
   BOOKMARK,
   MOVIE,
   MUSIC_VIDEO,
   NORMAL,
   SHORT_FILM,
   TV_SHOW;

   private static final Mp4ContentTypeValue[] $VALUES;
   private String description;
   private int id;

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      Mp4ContentTypeValue var3 = new Mp4ContentTypeValue("Movie", 0);
      MOVIE = var3;
      Mp4ContentTypeValue var1 = new Mp4ContentTypeValue("Normal", 1);
      NORMAL = var1;
      Mp4ContentTypeValue var7 = new Mp4ContentTypeValue("AudioBook", 2);
      AUDIO_BOOK = var7;
      Mp4ContentTypeValue var2 = new Mp4ContentTypeValue("Whacked Bookmark", 5);
      BOOKMARK = var2;
      Mp4ContentTypeValue var4 = new Mp4ContentTypeValue("Music Video", 6);
      MUSIC_VIDEO = var4;
      Mp4ContentTypeValue var6 = new Mp4ContentTypeValue("Short Film", 9);
      SHORT_FILM = var6;
      Mp4ContentTypeValue var5 = new Mp4ContentTypeValue("TV Show", 10);
      TV_SHOW = var5;
      Mp4ContentTypeValue var0 = new Mp4ContentTypeValue("Booklet", 11);
      BOOKLET = var0;
      $VALUES = new Mp4ContentTypeValue[]{var3, var1, var7, var2, var4, var6, var5, var0};
   }

   private Mp4ContentTypeValue(String var3, int var4) {
      this.description = var3;
      this.id = var4;
   }

   public String getDescription() {
      return this.description;
   }

   public int getId() {
      return this.id;
   }

   public String getIdAsString() {
      return String.valueOf(this.id);
   }
}
