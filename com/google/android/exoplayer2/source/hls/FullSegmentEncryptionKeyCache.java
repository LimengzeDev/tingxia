package com.google.android.exoplayer2.source.hls;

import android.net.Uri;
import com.google.android.exoplayer2.util.Assertions;
import java.util.LinkedHashMap;
import java.util.Map.Entry;

final class FullSegmentEncryptionKeyCache {
   private final LinkedHashMap<Uri, byte[]> backingMap;

   public FullSegmentEncryptionKeyCache(int var1) {
      this.backingMap = new LinkedHashMap<Uri, byte[]>(this, var1 + 1, 1.0F, false, var1) {
         final int val$maxSize;

         {
            this.val$maxSize = var5;
         }

         @Override
         protected boolean removeEldestEntry(Entry<Uri, byte[]> var1) {
            boolean var2;
            if (this.size() > this.val$maxSize) {
               var2 = true;
            } else {
               var2 = false;
            }

            return var2;
         }
      };
   }

   public boolean containsUri(Uri var1) {
      return this.backingMap.containsKey(Assertions.checkNotNull(var1));
   }

   public byte[] get(Uri var1) {
      return var1 == null ? null : this.backingMap.get(var1);
   }

   public byte[] put(Uri var1, byte[] var2) {
      return this.backingMap.put((Uri)Assertions.checkNotNull(var1), (byte[])Assertions.checkNotNull(var2));
   }

   public byte[] remove(Uri var1) {
      return this.backingMap.remove(Assertions.checkNotNull(var1));
   }
}
