package com.google.android.exoplayer2.source;

import android.net.Uri;
import com.google.android.exoplayer2.extractor.DefaultExtractorInput;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.ExtractorsFactory;
import com.google.android.exoplayer2.extractor.PositionHolder;
import com.google.android.exoplayer2.extractor.mp3.Mp3Extractor;
import com.google.android.exoplayer2.upstream.DataReader;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.io.EOFException;
import java.io.IOException;
import java.util.List;
import java.util.Map;

public final class BundledExtractorsAdapter implements ProgressiveMediaExtractor {
   private Extractor extractor;
   private ExtractorInput extractorInput;
   private final ExtractorsFactory extractorsFactory;

   public BundledExtractorsAdapter(ExtractorsFactory var1) {
      this.extractorsFactory = var1;
   }

   @Override
   public void disableSeekingOnMp3Streams() {
      Extractor var1 = this.extractor;
      if (var1 instanceof Mp3Extractor) {
         ((Mp3Extractor)var1).disableSeeking();
      }
   }

   @Override
   public long getCurrentInputPosition() {
      ExtractorInput var3 = this.extractorInput;
      long var1;
      if (var3 != null) {
         var1 = var3.getPosition();
      } else {
         var1 = -1L;
      }

      return var1;
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void init(DataReader var1, Uri var2, Map<String, List<String>> var3, long var4, long var6, ExtractorOutput var8) throws IOException {
      DefaultExtractorInput var20 = new DefaultExtractorInput(var1, var4, var6);
      this.extractorInput = var20;
      if (this.extractor == null) {
         Extractor[] var22 = this.extractorsFactory.createExtractors(var2, var3);
         int var9 = var22.length;
         boolean var13 = false;
         boolean var12 = false;
         if (var9 == 1) {
            this.extractor = var22[0];
         } else {
            int var10 = var22.length;
            var9 = 0;

            label131: {
               Extractor var14;
               while (true) {
                  if (var9 >= var10) {
                     break label131;
                  }

                  var14 = var22[var9];
                  boolean var17 = false /* VF: Semaphore variable */;

                  boolean var25;
                  label119: {
                     label118: {
                        label117: {
                           label116: {
                              try {
                                 var17 = true;
                                 if (var14.sniff(var20)) {
                                    this.extractor = var14;
                                    var17 = false;
                                    break;
                                 }

                                 var17 = false;
                                 break label116;
                              } catch (EOFException var18) {
                                 var17 = false;
                              } finally {
                                 if (var17) {
                                    label90: {
                                       if (this.extractor == null) {
                                          var25 = var13;
                                          if (var20.getPosition() != var4) {
                                             break label90;
                                          }
                                       }

                                       var25 = true;
                                    }

                                    Assertions.checkState(var25);
                                    var20.resetPeekPosition();
                                 }
                              }

                              if (this.extractor == null && var20.getPosition() != var4) {
                                 break label118;
                              }
                              break label117;
                           }

                           if (this.extractor == null && var20.getPosition() != var4) {
                              break label118;
                           }
                        }

                        var25 = true;
                        break label119;
                     }

                     var25 = false;
                  }

                  Assertions.checkState(var25);
                  var20.resetPeekPosition();
                  var9++;
               }

               boolean var26;
               label98: {
                  if (var14 == null) {
                     var26 = var12;
                     if (var20.getPosition() != var4) {
                        break label98;
                     }
                  }

                  var26 = true;
               }

               Assertions.checkState(var26);
               var20.resetPeekPosition();
            }

            if (this.extractor == null) {
               String var23 = Util.getCommaDelimitedSimpleClassNames(var22);
               StringBuilder var21 = new StringBuilder(String.valueOf(var23).length() + 58);
               var21.append("None of the available extractors (");
               var21.append(var23);
               var21.append(") could read the stream.");
               throw new UnrecognizedInputFormatException(var21.toString(), (Uri)Assertions.checkNotNull(var2));
            }
         }

         this.extractor.init(var8);
      }
   }

   @Override
   public int read(PositionHolder var1) throws IOException {
      return ((Extractor)Assertions.checkNotNull(this.extractor)).read((ExtractorInput)Assertions.checkNotNull(this.extractorInput), var1);
   }

   @Override
   public void release() {
      Extractor var1 = this.extractor;
      if (var1 != null) {
         var1.release();
         this.extractor = null;
      }

      this.extractorInput = null;
   }

   @Override
   public void seek(long var1, long var3) {
      ((Extractor)Assertions.checkNotNull(this.extractor)).seek(var1, var3);
   }
}
