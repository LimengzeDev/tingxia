package org.jaudiotagger.audio.flac;

import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.logging.Logger;
import org.jaudiotagger.audio.exceptions.CannotReadException;
import org.jaudiotagger.audio.exceptions.CannotWriteException;
import org.jaudiotagger.audio.flac.metadatablock.MetadataBlock;
import org.jaudiotagger.audio.flac.metadatablock.MetadataBlockDataApplication;
import org.jaudiotagger.audio.flac.metadatablock.MetadataBlockDataCueSheet;
import org.jaudiotagger.audio.flac.metadatablock.MetadataBlockDataPadding;
import org.jaudiotagger.audio.flac.metadatablock.MetadataBlockDataSeekTable;
import org.jaudiotagger.audio.flac.metadatablock.MetadataBlockDataStreamInfo;
import org.jaudiotagger.audio.flac.metadatablock.MetadataBlockHeader;
import org.jaudiotagger.tag.Tag;
import org.jaudiotagger.tag.TagOptionSingleton;
import org.jaudiotagger.tag.flac.FlacTag;

public class FlacTagWriter {
   public static Logger logger = Logger.getLogger("org.jaudiotagger.audio.flac");
   private FlacTagCreator tc = new FlacTagCreator();

   private int computeAvailableRoom(FlacTagWriter.MetadataBlockInfo var1) {
      Iterator var3 = var1.metadataBlockApplication.iterator();
      int var2 = 0;

      while (var3.hasNext()) {
         var2 += ((MetadataBlock)var3.next()).getLength();
      }

      var3 = var1.metadataBlockSeekTable.iterator();

      while (var3.hasNext()) {
         var2 += ((MetadataBlock)var3.next()).getLength();
      }

      var3 = var1.metadataBlockCueSheet.iterator();

      while (var3.hasNext()) {
         var2 += ((MetadataBlock)var3.next()).getLength();
      }

      Iterator var4 = var1.metadataBlockPadding.iterator();

      while (var4.hasNext()) {
         var2 += ((MetadataBlock)var4.next()).getLength();
      }

      return var2;
   }

   private int computeNeededRoom(FlacTagWriter.MetadataBlockInfo var1) {
      Iterator var3 = var1.metadataBlockApplication.iterator();
      int var2 = 0;

      while (var3.hasNext()) {
         var2 += ((MetadataBlock)var3.next()).getLength();
      }

      var3 = var1.metadataBlockSeekTable.iterator();

      while (var3.hasNext()) {
         var2 += ((MetadataBlock)var3.next()).getLength();
      }

      Iterator var4 = var1.metadataBlockCueSheet.iterator();

      while (var4.hasNext()) {
         var2 += ((MetadataBlock)var4.next()).getLength();
      }

      return var2;
   }

   public void delete(RandomAccessFile var1, RandomAccessFile var2) throws IOException, CannotWriteException {
      FlacTag var3 = new FlacTag(null, new ArrayList<>());
      var1.seek(0L);
      var2.seek(0L);
      this.write(var3, var1, var2);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public void write(Tag var1, RandomAccessFile var2, RandomAccessFile var3) throws CannotWriteException, IOException {
      logger.config("Writing tag");
      FlacTagWriter.MetadataBlockInfo var16 = new FlacTagWriter.MetadataBlockInfo();
      FlacStreamReader var17 = new FlacStreamReader(var2);

      try {
         var17.findStream();
      } catch (CannotReadException var22) {
         throw new CannotWriteException(var22.getMessage());
      }

      int var4 = 0;
      boolean var7 = false;

      while (!var7) {
         CannotReadException var10000;
         label173: {
            MetadataBlockHeader var18;
            label182: {
               label183: {
                  label184: {
                     label185: {
                        label186: {
                           label187: {
                              try {
                                 var18 = MetadataBlockHeader.readHeader(var2);
                                 if (var18.getBlockType() == null) {
                                    break label182;
                                 }

                                 switch (<unrepresentable>.$SwitchMap$org$jaudiotagger$audio$flac$metadatablock$BlockType[var18.getBlockType().ordinal()]) {
                                    case 1:
                                       break label184;
                                    case 2:
                                    case 3:
                                    case 4:
                                       break label185;
                                    case 5:
                                       break label186;
                                    case 6:
                                       break label187;
                                    case 7:
                                       break;
                                    default:
                                       break label183;
                                 }
                              } catch (CannotReadException var31) {
                                 var10000 = var31;
                                 boolean var10001 = false;
                                 break label173;
                              }

                              try {
                                 MetadataBlockDataCueSheet var20 = new MetadataBlockDataCueSheet(var18, var2);
                                 List var19 = var16.metadataBlockCueSheet;
                                 MetadataBlock var21 = new MetadataBlock(var18, var20);
                                 var19.add(var21);
                                 break label182;
                              } catch (CannotReadException var30) {
                                 var10000 = var30;
                                 boolean var65 = false;
                                 break label173;
                              }
                           }

                           try {
                              MetadataBlockDataSeekTable var60 = new MetadataBlockDataSeekTable(var18, var2);
                              List var51 = var16.metadataBlockSeekTable;
                              MetadataBlock var56 = new MetadataBlock(var18, var60);
                              var51.add(var56);
                              break label182;
                           } catch (CannotReadException var29) {
                              var10000 = var29;
                              boolean var66 = false;
                              break label173;
                           }
                        }

                        try {
                           MetadataBlockDataApplication var57 = new MetadataBlockDataApplication(var18, var2);
                           List var61 = var16.metadataBlockApplication;
                           MetadataBlock var52 = new MetadataBlock(var18, var57);
                           var61.add(var52);
                           break label182;
                        } catch (CannotReadException var28) {
                           var10000 = var28;
                           boolean var67 = false;
                           break label173;
                        }
                     }

                     try {
                        var2.seek(var2.getFilePointer() + (long)var18.getDataLength());
                        MetadataBlockDataPadding var53 = new MetadataBlockDataPadding(var18.getDataLength());
                        List var58 = var16.metadataBlockPadding;
                        MetadataBlock var62 = new MetadataBlock(var18, var53);
                        var58.add(var62);
                        break label182;
                     } catch (CannotReadException var27) {
                        var10000 = var27;
                        boolean var68 = false;
                        break label173;
                     }
                  }

                  try {
                     MetadataBlockDataStreamInfo var54 = new MetadataBlockDataStreamInfo(var18, var2);
                     MetadataBlock var59 = new MetadataBlock(var18, var54);
                     var16.streamInfoBlock = var59;
                     break label182;
                  } catch (CannotReadException var26) {
                     var10000 = var26;
                     boolean var69 = false;
                     break label173;
                  }
               }

               long var8;
               try {
                  var8 = var2.getFilePointer();
               } catch (CannotReadException var25) {
                  var10000 = var25;
                  boolean var63 = false;
                  break label173;
               }

               try {
                  var2.seek(var8 + (long)var18.getDataLength());
               } catch (CannotReadException var24) {
                  var10000 = var24;
                  boolean var64 = false;
                  break label173;
               }
            }

            try {
               var7 = var18.isLastBlock();
               continue;
            } catch (CannotReadException var23) {
               var10000 = var23;
               boolean var70 = false;
            }
         }

         CannotReadException var32 = var10000;
         throw new CannotWriteException(var32.getMessage());
      }

      int var5 = this.computeAvailableRoom(var16);
      int var6 = this.tc.convert(var1).limit() + this.computeNeededRoom(var16);
      var2.seek((long)var17.getStartOfFlacInFile());
      Logger var55 = logger;
      StringBuilder var48 = new StringBuilder();
      var48.append("Writing tag available bytes:");
      var48.append(var5);
      var48.append(":needed bytes:");
      var48.append(var6);
      var55.config(var48.toString());
      if (var5 != var6 && var5 <= var6 + 4) {
         if (var17.getStartOfFlacInFile() > 0) {
            var2.seek(0L);
            var3.getChannel().transferFrom(var2.getChannel(), 0L, (long)var17.getStartOfFlacInFile());
            var3.seek((long)var17.getStartOfFlacInFile());
         }

         var3.writeBytes("fLaC");
         var3.writeByte(0);
         long var38 = (long)(var17.getStartOfFlacInFile() + 4 + 1);
         var3.seek(var38);
         var2.seek(var38);
         var3.getChannel().transferFrom(var2.getChannel(), var38, 37L);
         var6 = var17.getStartOfFlacInFile() + 4 + 4 + 34;
         var3.seek((long)var6);

         for (MetadataBlock var49 : var16.metadataBlockApplication) {
            var3.write(var49.getHeader().getBytesWithoutIsLastBlockFlag());
            var3.write(var49.getData().getBytes());
         }

         for (MetadataBlock var50 : var16.metadataBlockSeekTable) {
            var3.write(var50.getHeader().getBytesWithoutIsLastBlockFlag());
            var3.write(var50.getData().getBytes());
         }

         for (MetadataBlock var47 : var16.metadataBlockCueSheet) {
            var3.write(var47.getHeader().getBytesWithoutIsLastBlockFlag());
            var3.write(var47.getData().getBytes());
         }

         var3.write(this.tc.convert(var1, 4000).array());
         var2.seek((long)(var6 + var5));
         long var10 = var2.getChannel().size() - var2.getChannel().position();
         long var12 = TagOptionSingleton.getInstance().getWriteChunkSize();
         long var14 = var10 / var12;

         for (var38 = 0L; (long)var4 < var14; var4++) {
            var38 += var3.getChannel().transferFrom(var2.getChannel(), var3.getChannel().position(), var12);
            var3.getChannel().position(var3.getChannel().position() + var12);
         }

         var38 += var3.getChannel().transferFrom(var2.getChannel(), var3.getChannel().position(), var10 % var12);
         if (var38 != var10) {
            StringBuilder var33 = new StringBuilder();
            var33.append("Was meant to write ");
            var33.append(var10);
            var33.append(" bytes but only written ");
            var33.append(var38);
            var33.append(" bytes");
            throw new CannotWriteException(var33.toString());
         }
      } else {
         var2.seek((long)(var17.getStartOfFlacInFile() + 4));
         var2.write(var16.streamInfoBlock.getHeader().getBytesWithoutIsLastBlockFlag());
         var2.write(var16.streamInfoBlock.getData().getBytes());

         for (MetadataBlock var34 : var16.metadataBlockApplication) {
            var2.write(var34.getHeader().getBytesWithoutIsLastBlockFlag());
            var2.write(var34.getData().getBytes());
         }

         for (MetadataBlock var44 : var16.metadataBlockSeekTable) {
            var2.write(var44.getHeader().getBytesWithoutIsLastBlockFlag());
            var2.write(var44.getData().getBytes());
         }

         for (MetadataBlock var41 : var16.metadataBlockCueSheet) {
            var2.write(var41.getHeader().getBytesWithoutIsLastBlockFlag());
            var2.write(var41.getData().getBytes());
         }

         var2.getChannel().write(this.tc.convert(var1, var5 - var6));
      }
   }

   private static class MetadataBlockInfo {
      private List<MetadataBlock> metadataBlockApplication;
      private List<MetadataBlock> metadataBlockCueSheet;
      private List<MetadataBlock> metadataBlockPadding = new ArrayList<>(1);
      private List<MetadataBlock> metadataBlockSeekTable;
      private MetadataBlock streamInfoBlock;

      private MetadataBlockInfo() {
         this.metadataBlockApplication = new ArrayList<>(1);
         this.metadataBlockSeekTable = new ArrayList<>(1);
         this.metadataBlockCueSheet = new ArrayList<>(1);
      }
   }
}
