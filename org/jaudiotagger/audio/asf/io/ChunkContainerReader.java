package org.jaudiotagger.audio.asf.io;

import java.io.IOException;
import java.io.InputStream;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.logging.Logger;
import org.jaudiotagger.audio.asf.data.Chunk;
import org.jaudiotagger.audio.asf.data.ChunkContainer;
import org.jaudiotagger.audio.asf.data.GUID;
import org.jaudiotagger.audio.asf.util.Utils;

abstract class ChunkContainerReader<ChunkType extends ChunkContainer> implements ChunkReader {
   static final boolean $assertionsDisabled = false;
   protected static final Logger LOGGER = Logger.getLogger("org.jaudiotabgger.audio");
   public static final int READ_LIMIT = 8192;
   protected final boolean eachChunkOnce;
   protected boolean hasFailingReaders = false;
   protected final Map<GUID, ChunkReader> readerMap = new HashMap<>();

   protected ChunkContainerReader(List<Class<? extends ChunkReader>> var1, boolean var2) {
      this.eachChunkOnce = var2;
      Iterator var3 = var1.iterator();

      while (var3.hasNext()) {
         this.register((Class)var3.next());
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   private <T extends ChunkReader> void register(Class<T> var1) {
      InstantiationException var13;
      label44: {
         label38: {
            int var3;
            GUID[] var5;
            try {
               var10 = (ChunkReader)var1.newInstance();
               var5 = var10.getApplyingIds();
               var3 = var5.length;
            } catch (InstantiationException var8) {
               var13 = var8;
               boolean var14 = false;
               break label44;
            } catch (IllegalAccessException var9) {
               var10000 = var9;
               boolean var10001 = false;
               break label38;
            }

            int var2 = 0;

            while (true) {
               if (var2 >= var3) {
                  return;
               }

               GUID var4 = var5[var2];

               try {
                  this.readerMap.put(var4, var10);
               } catch (InstantiationException var6) {
                  var13 = var6;
                  boolean var16 = false;
                  break label44;
               } catch (IllegalAccessException var7) {
                  var10000 = var7;
                  boolean var15 = false;
                  break;
               }

               var2++;
            }
         }

         IllegalAccessException var11 = var10000;
         LOGGER.severe(var11.getMessage());
         return;
      }

      InstantiationException var12 = var13;
      LOGGER.severe(var12.getMessage());
   }

   protected void checkStream(InputStream var1) throws IllegalArgumentException {
      if (this.hasFailingReaders && !var1.markSupported()) {
         throw new IllegalArgumentException("Stream has to support mark/reset.");
      }
   }

   protected abstract ChunkType createContainer(long var1, BigInteger var3, InputStream var4) throws IOException;

   protected ChunkReader getReader(GUID var1) {
      return this.readerMap.get(var1);
   }

   protected boolean isReaderAvailable(GUID var1) {
      return this.readerMap.containsKey(var1);
   }

   public ChunkType read(GUID var1, InputStream var2, long var3) throws IOException, IllegalArgumentException {
      this.checkStream(var2);
      CountingInputStream var10 = new CountingInputStream(var2);
      if (!Arrays.asList(this.getApplyingIds()).contains(var1)) {
         throw new IllegalArgumentException("provided GUID is not supported by this reader.");
      } else {
         ChunkContainer var7 = this.createContainer(var3, Utils.readBig64(var10), var10);
         var3 = var3 + var10.getReadCount() + 16L;
         HashSet var6 = new HashSet();

         while (var3 < var7.getChunkEnd()) {
            var1 = Utils.readGUID(var10);
            boolean var5;
            if (!this.eachChunkOnce || this.isReaderAvailable(var1) && var6.add(var1)) {
               var5 = false;
            } else {
               var5 = true;
            }

            Chunk var9;
            if (!var5 && this.isReaderAvailable(var1)) {
               if (this.getReader(var1).canFail()) {
                  var10.mark(8192);
               }

               var9 = this.getReader(var1).read(var1, var10, var3);
            } else {
               var9 = ChunkHeaderReader.getInstance().read(var1, var10, var3);
            }

            if (var9 == null) {
               var10.reset();
            } else {
               if (!var5) {
                  var7.addChunk(var9);
               }

               var3 = var9.getChunkEnd();
            }
         }

         return (ChunkType)var7;
      }
   }
}
