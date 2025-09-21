package org.jaudiotagger.audio.asf.io;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import org.jaudiotagger.audio.asf.data.GUID;

final class ModificationResult {
   static final boolean $assertionsDisabled = false;
   private final long byteDifference;
   private final int chunkDifference;
   private final Set<GUID> occuredGUIDs;

   public ModificationResult(int var1, long var2, Set<GUID> var4) {
      HashSet var5 = new HashSet();
      this.occuredGUIDs = var5;
      this.chunkDifference = var1;
      this.byteDifference = var2;
      var5.addAll(var4);
   }

   public ModificationResult(int var1, long var2, GUID... var4) {
      HashSet var5 = new HashSet();
      this.occuredGUIDs = var5;
      this.chunkDifference = var1;
      this.byteDifference = var2;
      var5.addAll(Arrays.asList(var4));
   }

   public long getByteDifference() {
      return this.byteDifference;
   }

   public int getChunkCountDifference() {
      return this.chunkDifference;
   }

   public Set<GUID> getOccuredGUIDs() {
      return new HashSet<>(this.occuredGUIDs);
   }
}
