package org.jaudiotagger.audio.asf.data;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.jaudiotagger.audio.asf.util.ChunkPositionComparator;
import org.jaudiotagger.audio.asf.util.Utils;

public class ChunkContainer extends Chunk {
   static final boolean $assertionsDisabled = false;
   private static final Set<GUID> MULTI_CHUNKS;
   private final Map<GUID, List<Chunk>> chunkTable = new Hashtable<>();

   static {
      HashSet var0 = new HashSet();
      MULTI_CHUNKS = var0;
      var0.add(GUID.GUID_STREAM);
   }

   public ChunkContainer(GUID var1, long var2, BigInteger var4) {
      super(var1, var2, var4);
   }

   protected static boolean chunkstartsUnique(ChunkContainer var0) {
      HashSet var2 = new HashSet();
      Iterator var3 = var0.getChunks().iterator();
      boolean var1 = true;

      while (var3.hasNext()) {
         var1 &= var2.add(((Chunk)var3.next()).getPosition());
      }

      return var1;
   }

   public void addChunk(Chunk var1) {
      List var2 = this.assertChunkList(var1.getGuid());
      if (!var2.isEmpty() && !MULTI_CHUNKS.contains(var1.getGuid())) {
         throw new IllegalArgumentException("The GUID of the given chunk indicates, that there is no more instance allowed.");
      } else {
         var2.add(var1);
      }
   }

   protected List<Chunk> assertChunkList(GUID var1) {
      List var3 = this.chunkTable.get(var1);
      Object var2 = var3;
      if (var3 == null) {
         var2 = new ArrayList();
         this.chunkTable.put(var1, (List<Chunk>)var2);
      }

      return (List<Chunk>)var2;
   }

   public Collection<Chunk> getChunks() {
      ArrayList var2 = new ArrayList();
      Iterator var1 = this.chunkTable.values().iterator();

      while (var1.hasNext()) {
         var2.addAll((List)var1.next());
      }

      return var2;
   }

   protected Chunk getFirst(GUID var1, Class<? extends Chunk> var2) {
      List var3 = this.chunkTable.get(var1);
      if (var3 != null && !var3.isEmpty()) {
         Chunk var4 = (Chunk)var3.get(0);
         if (var2.isAssignableFrom(var4.getClass())) {
            return var4;
         }
      }

      return null;
   }

   public boolean hasChunkByGUID(GUID var1) {
      return this.chunkTable.containsKey(var1);
   }

   @Override
   public String prettyPrint(String var1) {
      return this.prettyPrint(var1, "");
   }

   public String prettyPrint(String var1, String var2) {
      StringBuilder var3 = new StringBuilder(super.prettyPrint(var1));
      var3.append(var2);
      var3.append(var1);
      var3.append("  |");
      var3.append(Utils.LINE_SEPARATOR);
      ArrayList var6 = new ArrayList<>(this.getChunks());
      Collections.sort(var6, new ChunkPositionComparator());

      for (Chunk var7 : var6) {
         StringBuilder var5 = new StringBuilder();
         var5.append(var1);
         var5.append("  |");
         var3.append(var7.prettyPrint(var5.toString()));
         var3.append(var1);
         var3.append("  |");
         var3.append(Utils.LINE_SEPARATOR);
      }

      return var3.toString();
   }
}
