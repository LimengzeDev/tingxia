package org.jaudiotagger.tag.lyrics3;

import java.util.Iterator;
import java.util.NoSuchElementException;

public class Lyrics3v1Iterator implements Iterator<String> {
   private int lastIndex;
   private int removeIndex;
   private Lyrics3v1 tag = null;

   public Lyrics3v1Iterator(Lyrics3v1 var1) {
      this.lastIndex = 0;
      this.removeIndex = 0;
      this.tag = var1;
   }

   @Override
   public boolean hasNext() {
      boolean var1;
      if (this.tag.getLyric().indexOf(10, this.lastIndex) < 0 && this.lastIndex > this.tag.getLyric().length()) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   public String next() {
      int var2 = this.tag.getLyric().indexOf(10, this.lastIndex);
      int var1 = this.lastIndex;
      this.removeIndex = var1;
      if (var1 >= 0) {
         String var3;
         if (var2 >= 0) {
            var3 = this.tag.getLyric().substring(this.lastIndex, var2);
         } else {
            var3 = this.tag.getLyric().substring(this.lastIndex);
         }

         this.lastIndex = var2;
         return var3;
      } else {
         throw new NoSuchElementException("Iteration has no more elements.");
      }
   }

   @Override
   public void remove() {
      StringBuilder var1 = new StringBuilder();
      var1.append(this.tag.getLyric().substring(0, this.removeIndex));
      var1.append(this.tag.getLyric().substring(this.lastIndex));
      String var2 = var1.toString();
      this.tag.setLyric(var2);
   }
}
