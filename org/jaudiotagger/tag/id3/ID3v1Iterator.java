package org.jaudiotagger.tag.id3;

import java.util.Iterator;
import java.util.NoSuchElementException;

public class ID3v1Iterator implements Iterator {
   private static final int ALBUM = 3;
   private static final int ARTIST = 2;
   private static final int COMMENT = 4;
   private static final int GENRE = 6;
   private static final int TITLE = 1;
   private static final int TRACK = 7;
   private static final int YEAR = 5;
   private ID3v1Tag id3v1tag;
   private int lastIndex = 0;

   public ID3v1Iterator(ID3v1Tag var1) {
      this.id3v1tag = var1;
   }

   private boolean hasNext(int var1) {
      boolean var5 = false;
      boolean var4 = false;
      boolean var7 = false;
      boolean var8 = false;
      boolean var6 = false;
      boolean var2 = false;
      boolean var3 = false;
      switch (var1) {
         case 1:
            if (this.id3v1tag.title.length() <= 0) {
               try {
                  var3 = this.hasNext(var1 + 1);
               } finally {
                  ;
               }

               if (!var3) {
                  break;
               }
            }

            var2 = true;
            break;
         case 2:
            if (this.id3v1tag.artist.length() <= 0 && !this.hasNext(var1 + 1)) {
               return var6;
            }

            return true;
         case 3:
            if (this.id3v1tag.album.length() <= 0 && !this.hasNext(var1 + 1)) {
               return var8;
            }

            return true;
         case 4:
            if (this.id3v1tag.comment.length() <= 0 && !this.hasNext(var1 + 1)) {
               return var7;
            }

            return true;
         case 5:
            if (this.id3v1tag.year.length() <= 0 && !this.hasNext(var1 + 1)) {
               return var4;
            }

            return true;
         case 6:
            if (this.id3v1tag.genre < 0 && !this.hasNext(var1 + 1)) {
               return var5;
            }

            return true;
         case 7:
            ID3v1Tag var9 = this.id3v1tag;
            if (var9 instanceof ID3v11Tag) {
               if (((ID3v11Tag)var9).track < 0 && !this.hasNext(var1 + 1)) {
                  return var3;
               }

               return true;
            }
      }

      return var2;
   }

   private Object next(int var1) {
      switch (this.lastIndex) {
         case 0:
            Object var11;
            if (this.id3v1tag.title.length() > 0) {
               var11 = this.id3v1tag.title;
            } else {
               try {
                  var11 = this.next(var1 + 1);
               } finally {
                  ;
               }
            }

            return var11;
         case 1:
            Object var10;
            if (this.id3v1tag.artist.length() > 0) {
               var10 = this.id3v1tag.artist;
            } else {
               var10 = this.next(var1 + 1);
            }

            return var10;
         case 2:
            Object var9;
            if (this.id3v1tag.album.length() > 0) {
               var9 = this.id3v1tag.album;
            } else {
               var9 = this.next(var1 + 1);
            }

            return var9;
         case 3:
            Object var8;
            if (this.id3v1tag.comment.length() > 0) {
               var8 = this.id3v1tag.comment;
            } else {
               var8 = this.next(var1 + 1);
            }

            return var8;
         case 4:
            Object var7;
            if (this.id3v1tag.year.length() > 0) {
               var7 = this.id3v1tag.year;
            } else {
               var7 = this.next(var1 + 1);
            }

            return var7;
         case 5:
            Object var6;
            if (this.id3v1tag.genre >= 0) {
               var6 = this.id3v1tag.genre;
            } else {
               var6 = this.next(var1 + 1);
            }

            return var6;
         case 6:
            ID3v1Tag var2 = this.id3v1tag;
            Byte var5;
            if (var2 instanceof ID3v11Tag && ((ID3v11Tag)var2).track >= 0) {
               var5 = ((ID3v11Tag)this.id3v1tag).track;
            } else {
               var5 = null;
            }

            return var5;
         default:
            throw new NoSuchElementException("Iteration has no more elements.");
      }
   }

   @Override
   public boolean hasNext() {
      return this.hasNext(this.lastIndex);
   }

   @Override
   public Object next() {
      return this.next(this.lastIndex);
   }

   @Override
   public void remove() {
      switch (this.lastIndex) {
         case 1:
            this.id3v1tag.title = "";
         case 2:
            this.id3v1tag.artist = "";
         case 3:
            this.id3v1tag.album = "";
         case 4:
            this.id3v1tag.comment = "";
         case 5:
            this.id3v1tag.year = "";
         case 6:
            this.id3v1tag.genre = -1;
         case 7:
            ID3v1Tag var1 = this.id3v1tag;
            if (var1 instanceof ID3v11Tag) {
               ((ID3v11Tag)var1).track = -1;
            }
      }
   }
}
