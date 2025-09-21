package com.bumptech.glide.signature;

import com.bumptech.glide.load.Key;
import java.nio.ByteBuffer;
import java.security.MessageDigest;

public class MediaStoreSignature implements Key {
   private final long dateModified;
   private final String mimeType;
   private final int orientation;

   public MediaStoreSignature(String var1, long var2, int var4) {
      String var5 = var1;
      if (var1 == null) {
         var5 = "";
      }

      this.mimeType = var5;
      this.dateModified = var2;
      this.orientation = var4;
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         var1 = var1;
         if (this.dateModified != var1.dateModified) {
            return false;
         } else {
            return this.orientation != var1.orientation ? false : this.mimeType.equals(var1.mimeType);
         }
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      int var1 = this.mimeType.hashCode();
      long var2 = this.dateModified;
      return (var1 * 31 + (int)(var2 ^ var2 >>> 32)) * 31 + this.orientation;
   }

   @Override
   public void updateDiskCacheKey(MessageDigest var1) {
      var1.update(ByteBuffer.allocate(12).putLong(this.dateModified).putInt(this.orientation).array());
      var1.update(this.mimeType.getBytes(CHARSET));
   }
}
