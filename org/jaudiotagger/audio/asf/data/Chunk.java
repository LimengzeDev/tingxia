package org.jaudiotagger.audio.asf.data;

import java.math.BigInteger;
import org.jaudiotagger.audio.asf.util.Utils;

public class Chunk {
   protected final BigInteger chunkLength;
   protected final GUID guid;
   protected long position;

   public Chunk(GUID var1, long var2, BigInteger var4) {
      if (var1 != null) {
         if (var2 >= 0L) {
            if (var4 != null && var4.compareTo(BigInteger.ZERO) >= 0) {
               this.guid = var1;
               this.position = var2;
               this.chunkLength = var4;
            } else {
               throw new IllegalArgumentException("chunkLen must not be null nor negative.");
            }
         } else {
            throw new IllegalArgumentException("Position of header can't be negative.");
         }
      } else {
         throw new IllegalArgumentException("GUID must not be null");
      }
   }

   public Chunk(GUID var1, BigInteger var2) {
      if (var1 != null) {
         if (var2 != null && var2.compareTo(BigInteger.ZERO) >= 0) {
            this.guid = var1;
            this.chunkLength = var2;
         } else {
            throw new IllegalArgumentException("chunkLen must not be null nor negative.");
         }
      } else {
         throw new IllegalArgumentException("GUID must not be null.");
      }
   }

   @Deprecated
   public long getChunckEnd() {
      return this.position + this.chunkLength.longValue();
   }

   public long getChunkEnd() {
      return this.position + this.chunkLength.longValue();
   }

   public BigInteger getChunkLength() {
      return this.chunkLength;
   }

   public GUID getGuid() {
      return this.guid;
   }

   public long getPosition() {
      return this.position;
   }

   public String prettyPrint(String var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append(var1);
      var2.append("-> GUID: ");
      var2.append(GUID.getGuidDescription(this.guid));
      var2.append(Utils.LINE_SEPARATOR);
      var2.append(var1);
      var2.append("  | : Starts at position: ");
      var2.append(this.getPosition());
      var2.append(Utils.LINE_SEPARATOR);
      var2.append(var1);
      var2.append("  | : Last byte at: ");
      var2.append(this.getChunkEnd() - 1L);
      var2.append(Utils.LINE_SEPARATOR);
      return var2.toString();
   }

   public void setPosition(long var1) {
      this.position = var1;
   }

   @Override
   public String toString() {
      return this.prettyPrint("");
   }
}
