package org.jaudiotagger.audio.asf.io;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.HashSet;
import java.util.Set;
import org.jaudiotagger.audio.asf.data.GUID;
import org.jaudiotagger.audio.asf.util.Utils;

public class ChunkRemover implements ChunkModifier {
   static final boolean $assertionsDisabled = false;
   private final Set<GUID> toRemove = new HashSet<>();

   public ChunkRemover(GUID... var1) {
      for (GUID var4 : var1) {
         this.toRemove.add(var4);
      }
   }

   @Override
   public boolean isApplicable(GUID var1) {
      return this.toRemove.contains(var1);
   }

   @Override
   public ModificationResult modify(GUID var1, InputStream var2, OutputStream var3) throws IOException {
      ModificationResult var6;
      if (var1 == null) {
         var6 = new ModificationResult(0, 0L);
      } else {
         long var4 = Utils.readUINT64(var2);
         var2.skip(var4 - 24L);
         var6 = new ModificationResult(-1, var4 * -1L, var1);
      }

      return var6;
   }
}
