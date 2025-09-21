package org.jaudiotagger.audio.mp4;

import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.util.Iterator;
import java.util.logging.Logger;
import org.jaudiotagger.audio.exceptions.CannotReadException;
import org.jaudiotagger.audio.exceptions.CannotWriteException;
import org.jaudiotagger.audio.mp4.atom.Mp4BoxHeader;
import org.jaudiotagger.audio.mp4.atom.Mp4FreeBox;
import org.jaudiotagger.audio.mp4.atom.Mp4HdlrBox;
import org.jaudiotagger.audio.mp4.atom.Mp4MetaBox;
import org.jaudiotagger.audio.mp4.atom.Mp4StcoBox;
import org.jaudiotagger.logging.ErrorMessage;
import org.jaudiotagger.tag.Tag;
import org.jaudiotagger.tag.TagOptionSingleton;
import org.jaudiotagger.tag.mp4.Mp4Tag;
import org.jaudiotagger.tag.mp4.Mp4TagCreator;
import org.jaudiotagger.utils.tree.DefaultMutableTreeNode;

public class Mp4TagWriter {
   public static Logger logger = Logger.getLogger("org.jaudiotagger.tag.mp4");
   private Mp4TagCreator tc = new Mp4TagCreator();

   private void adjustSizeOfMoovHeader(Mp4BoxHeader var1, ByteBuffer var2, int var3, Mp4BoxHeader var4, Mp4BoxHeader var5) throws IOException {
      var1.setLength(var1.getLength() + var3);
      if (var4 != null) {
         var4.setLength(var4.getLength() + var3);
         ((Buffer)var2).position((int)(var4.getFilePos() - var1.getFilePos() - 8L));
         var2.put(var4.getHeaderData());
      }

      if (var5 != null) {
         var5.setLength(var5.getLength() + var3);
         ((Buffer)var2).position((int)(var5.getFilePos() - var1.getFilePos() - 8L));
         var2.put(var5.getHeaderData());
      }
   }

   private void checkFileWrittenCorrectly(RandomAccessFile param1, Mp4BoxHeader param2, FileChannel param3, Mp4StcoBox param4) throws CannotWriteException, IOException {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/jaudiotagger/audio/mp4/Mp4TagWriter.logger Ljava/util/logging/Logger;
      // 003: ldc "Checking file has been written correctly"
      // 005: invokevirtual java/util/logging/Logger.config (Ljava/lang/String;)V
      // 008: new org/jaudiotagger/audio/mp4/Mp4AtomTree
      // 00b: astore 13
      // 00d: aload 13
      // 00f: aload 1
      // 010: bipush 0
      // 011: invokespecial org/jaudiotagger/audio/mp4/Mp4AtomTree.<init> (Ljava/io/RandomAccessFile;Z)V
      // 014: aload 13
      // 016: aload 13
      // 018: invokevirtual org/jaudiotagger/audio/mp4/Mp4AtomTree.getMdatNode ()Lorg/jaudiotagger/utils/tree/DefaultMutableTreeNode;
      // 01b: invokevirtual org/jaudiotagger/audio/mp4/Mp4AtomTree.getBoxHeader (Lorg/jaudiotagger/utils/tree/DefaultMutableTreeNode;)Lorg/jaudiotagger/audio/mp4/atom/Mp4BoxHeader;
      // 01e: astore 12
      // 020: aload 12
      // 022: ifnull 204
      // 025: aload 12
      // 027: invokevirtual org/jaudiotagger/audio/mp4/atom/Mp4BoxHeader.getLength ()I
      // 02a: aload 2
      // 02b: invokevirtual org/jaudiotagger/audio/mp4/atom/Mp4BoxHeader.getLength ()I
      // 02e: if_icmpne 1f4
      // 031: aload 13
      // 033: aload 13
      // 035: invokevirtual org/jaudiotagger/audio/mp4/Mp4AtomTree.getUdtaNode ()Lorg/jaudiotagger/utils/tree/DefaultMutableTreeNode;
      // 038: invokevirtual org/jaudiotagger/audio/mp4/Mp4AtomTree.getBoxHeader (Lorg/jaudiotagger/utils/tree/DefaultMutableTreeNode;)Lorg/jaudiotagger/audio/mp4/atom/Mp4BoxHeader;
      // 03b: ifnull 1e4
      // 03e: aload 13
      // 040: aload 13
      // 042: invokevirtual org/jaudiotagger/audio/mp4/Mp4AtomTree.getMetaNode ()Lorg/jaudiotagger/utils/tree/DefaultMutableTreeNode;
      // 045: invokevirtual org/jaudiotagger/audio/mp4/Mp4AtomTree.getBoxHeader (Lorg/jaudiotagger/utils/tree/DefaultMutableTreeNode;)Lorg/jaudiotagger/audio/mp4/atom/Mp4BoxHeader;
      // 048: ifnull 1d4
      // 04b: aload 13
      // 04d: invokevirtual org/jaudiotagger/audio/mp4/Mp4AtomTree.getStco ()Lorg/jaudiotagger/audio/mp4/atom/Mp4StcoBox;
      // 050: astore 13
      // 052: getstatic org/jaudiotagger/audio/mp4/Mp4TagWriter.logger Ljava/util/logging/Logger;
      // 055: astore 14
      // 057: new java/lang/StringBuilder
      // 05a: astore 15
      // 05c: aload 15
      // 05e: invokespecial java/lang/StringBuilder.<init> ()V
      // 061: aload 15
      // 063: ldc "stco:Original First Offset"
      // 065: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 068: pop
      // 069: aload 15
      // 06b: aload 4
      // 06d: invokevirtual org/jaudiotagger/audio/mp4/atom/Mp4StcoBox.getFirstOffSet ()I
      // 070: invokevirtual java/lang/StringBuilder.append (I)Ljava/lang/StringBuilder;
      // 073: pop
      // 074: aload 14
      // 076: aload 15
      // 078: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 07b: invokevirtual java/util/logging/Logger.finer (Ljava/lang/String;)V
      // 07e: getstatic org/jaudiotagger/audio/mp4/Mp4TagWriter.logger Ljava/util/logging/Logger;
      // 081: astore 14
      // 083: new java/lang/StringBuilder
      // 086: astore 15
      // 088: aload 15
      // 08a: invokespecial java/lang/StringBuilder.<init> ()V
      // 08d: aload 15
      // 08f: ldc "stco:Original Diff"
      // 091: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 094: pop
      // 095: aload 15
      // 097: aload 4
      // 099: invokevirtual org/jaudiotagger/audio/mp4/atom/Mp4StcoBox.getFirstOffSet ()I
      // 09c: i2l
      // 09d: aload 2
      // 09e: invokevirtual org/jaudiotagger/audio/mp4/atom/Mp4BoxHeader.getFilePos ()J
      // 0a1: lsub
      // 0a2: l2i
      // 0a3: invokevirtual java/lang/StringBuilder.append (I)Ljava/lang/StringBuilder;
      // 0a6: pop
      // 0a7: aload 14
      // 0a9: aload 15
      // 0ab: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 0ae: invokevirtual java/util/logging/Logger.finer (Ljava/lang/String;)V
      // 0b1: getstatic org/jaudiotagger/audio/mp4/Mp4TagWriter.logger Ljava/util/logging/Logger;
      // 0b4: astore 14
      // 0b6: new java/lang/StringBuilder
      // 0b9: astore 15
      // 0bb: aload 15
      // 0bd: invokespecial java/lang/StringBuilder.<init> ()V
      // 0c0: aload 15
      // 0c2: ldc "stco:Original Mdat Pos"
      // 0c4: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0c7: pop
      // 0c8: aload 15
      // 0ca: aload 2
      // 0cb: invokevirtual org/jaudiotagger/audio/mp4/atom/Mp4BoxHeader.getFilePos ()J
      // 0ce: invokevirtual java/lang/StringBuilder.append (J)Ljava/lang/StringBuilder;
      // 0d1: pop
      // 0d2: aload 14
      // 0d4: aload 15
      // 0d6: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 0d9: invokevirtual java/util/logging/Logger.finer (Ljava/lang/String;)V
      // 0dc: getstatic org/jaudiotagger/audio/mp4/Mp4TagWriter.logger Ljava/util/logging/Logger;
      // 0df: astore 14
      // 0e1: new java/lang/StringBuilder
      // 0e4: astore 15
      // 0e6: aload 15
      // 0e8: invokespecial java/lang/StringBuilder.<init> ()V
      // 0eb: aload 15
      // 0ed: ldc "stco:New First Offset"
      // 0ef: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0f2: pop
      // 0f3: aload 15
      // 0f5: aload 13
      // 0f7: invokevirtual org/jaudiotagger/audio/mp4/atom/Mp4StcoBox.getFirstOffSet ()I
      // 0fa: invokevirtual java/lang/StringBuilder.append (I)Ljava/lang/StringBuilder;
      // 0fd: pop
      // 0fe: aload 14
      // 100: aload 15
      // 102: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 105: invokevirtual java/util/logging/Logger.finer (Ljava/lang/String;)V
      // 108: getstatic org/jaudiotagger/audio/mp4/Mp4TagWriter.logger Ljava/util/logging/Logger;
      // 10b: astore 14
      // 10d: new java/lang/StringBuilder
      // 110: astore 15
      // 112: aload 15
      // 114: invokespecial java/lang/StringBuilder.<init> ()V
      // 117: aload 15
      // 119: ldc "stco:New Diff"
      // 11b: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 11e: pop
      // 11f: aload 15
      // 121: aload 13
      // 123: invokevirtual org/jaudiotagger/audio/mp4/atom/Mp4StcoBox.getFirstOffSet ()I
      // 126: i2l
      // 127: aload 12
      // 129: invokevirtual org/jaudiotagger/audio/mp4/atom/Mp4BoxHeader.getFilePos ()J
      // 12c: lsub
      // 12d: l2i
      // 12e: invokevirtual java/lang/StringBuilder.append (I)Ljava/lang/StringBuilder;
      // 131: pop
      // 132: aload 14
      // 134: aload 15
      // 136: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 139: invokevirtual java/util/logging/Logger.finer (Ljava/lang/String;)V
      // 13c: getstatic org/jaudiotagger/audio/mp4/Mp4TagWriter.logger Ljava/util/logging/Logger;
      // 13f: astore 15
      // 141: new java/lang/StringBuilder
      // 144: astore 14
      // 146: aload 14
      // 148: invokespecial java/lang/StringBuilder.<init> ()V
      // 14b: aload 14
      // 14d: ldc "stco:New Mdat Pos"
      // 14f: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 152: pop
      // 153: aload 14
      // 155: aload 12
      // 157: invokevirtual org/jaudiotagger/audio/mp4/atom/Mp4BoxHeader.getFilePos ()J
      // 15a: invokevirtual java/lang/StringBuilder.append (J)Ljava/lang/StringBuilder;
      // 15d: pop
      // 15e: aload 15
      // 160: aload 14
      // 162: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 165: invokevirtual java/util/logging/Logger.finer (Ljava/lang/String;)V
      // 168: aload 4
      // 16a: invokevirtual org/jaudiotagger/audio/mp4/atom/Mp4StcoBox.getFirstOffSet ()I
      // 16d: i2l
      // 16e: aload 2
      // 16f: invokevirtual org/jaudiotagger/audio/mp4/atom/Mp4BoxHeader.getFilePos ()J
      // 172: lsub
      // 173: l2i
      // 174: istore 5
      // 176: aload 13
      // 178: invokevirtual org/jaudiotagger/audio/mp4/atom/Mp4StcoBox.getFirstOffSet ()I
      // 17b: i2l
      // 17c: lstore 8
      // 17e: aload 12
      // 180: invokevirtual org/jaudiotagger/audio/mp4/atom/Mp4BoxHeader.getFilePos ()J
      // 183: lstore 6
      // 185: iload 5
      // 187: i2l
      // 188: lstore 10
      // 18a: lload 8
      // 18c: lload 6
      // 18e: lsub
      // 18f: lload 10
      // 191: lcmp
      // 192: ifne 1a6
      // 195: aload 1
      // 196: invokevirtual java/io/RandomAccessFile.close ()V
      // 199: aload 3
      // 19a: invokevirtual java/nio/channels/FileChannel.close ()V
      // 19d: getstatic org/jaudiotagger/audio/mp4/Mp4TagWriter.logger Ljava/util/logging/Logger;
      // 1a0: ldc "File has been written correctly"
      // 1a2: invokevirtual java/util/logging/Logger.config (Ljava/lang/String;)V
      // 1a5: return
      // 1a6: aload 13
      // 1a8: invokevirtual org/jaudiotagger/audio/mp4/atom/Mp4StcoBox.getFirstOffSet ()I
      // 1ab: i2l
      // 1ac: aload 12
      // 1ae: invokevirtual org/jaudiotagger/audio/mp4/atom/Mp4BoxHeader.getFilePos ()J
      // 1b1: lsub
      // 1b2: lload 10
      // 1b4: lsub
      // 1b5: l2i
      // 1b6: istore 5
      // 1b8: new org/jaudiotagger/audio/exceptions/CannotWriteException
      // 1bb: astore 2
      // 1bc: aload 2
      // 1bd: getstatic org/jaudiotagger/logging/ErrorMessage.MP4_CHANGES_TO_FILE_FAILED_INCORRECT_OFFSETS Lorg/jaudiotagger/logging/ErrorMessage;
      // 1c0: bipush 1
      // 1c1: anewarray 4
      // 1c4: dup
      // 1c5: bipush 0
      // 1c6: iload 5
      // 1c8: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1cb: aastore
      // 1cc: invokevirtual org/jaudiotagger/logging/ErrorMessage.getMsg ([Ljava/lang/Object;)Ljava/lang/String;
      // 1cf: invokespecial org/jaudiotagger/audio/exceptions/CannotWriteException.<init> (Ljava/lang/String;)V
      // 1d2: aload 2
      // 1d3: athrow
      // 1d4: new org/jaudiotagger/audio/exceptions/CannotWriteException
      // 1d7: astore 2
      // 1d8: aload 2
      // 1d9: getstatic org/jaudiotagger/logging/ErrorMessage.MP4_CHANGES_TO_FILE_FAILED_NO_TAG_DATA Lorg/jaudiotagger/logging/ErrorMessage;
      // 1dc: invokevirtual org/jaudiotagger/logging/ErrorMessage.getMsg ()Ljava/lang/String;
      // 1df: invokespecial org/jaudiotagger/audio/exceptions/CannotWriteException.<init> (Ljava/lang/String;)V
      // 1e2: aload 2
      // 1e3: athrow
      // 1e4: new org/jaudiotagger/audio/exceptions/CannotWriteException
      // 1e7: astore 2
      // 1e8: aload 2
      // 1e9: getstatic org/jaudiotagger/logging/ErrorMessage.MP4_CHANGES_TO_FILE_FAILED_NO_TAG_DATA Lorg/jaudiotagger/logging/ErrorMessage;
      // 1ec: invokevirtual org/jaudiotagger/logging/ErrorMessage.getMsg ()Ljava/lang/String;
      // 1ef: invokespecial org/jaudiotagger/audio/exceptions/CannotWriteException.<init> (Ljava/lang/String;)V
      // 1f2: aload 2
      // 1f3: athrow
      // 1f4: new org/jaudiotagger/audio/exceptions/CannotWriteException
      // 1f7: astore 2
      // 1f8: aload 2
      // 1f9: getstatic org/jaudiotagger/logging/ErrorMessage.MP4_CHANGES_TO_FILE_FAILED_DATA_CORRUPT Lorg/jaudiotagger/logging/ErrorMessage;
      // 1fc: invokevirtual org/jaudiotagger/logging/ErrorMessage.getMsg ()Ljava/lang/String;
      // 1ff: invokespecial org/jaudiotagger/audio/exceptions/CannotWriteException.<init> (Ljava/lang/String;)V
      // 202: aload 2
      // 203: athrow
      // 204: new org/jaudiotagger/audio/exceptions/CannotWriteException
      // 207: astore 2
      // 208: aload 2
      // 209: getstatic org/jaudiotagger/logging/ErrorMessage.MP4_CHANGES_TO_FILE_FAILED_NO_DATA Lorg/jaudiotagger/logging/ErrorMessage;
      // 20c: invokevirtual org/jaudiotagger/logging/ErrorMessage.getMsg ()Ljava/lang/String;
      // 20f: invokespecial org/jaudiotagger/audio/exceptions/CannotWriteException.<init> (Ljava/lang/String;)V
      // 212: aload 2
      // 213: athrow
      // 214: astore 2
      // 215: goto 265
      // 218: astore 4
      // 21a: aload 4
      // 21c: instanceof org/jaudiotagger/audio/exceptions/CannotWriteException
      // 21f: ifeq 228
      // 222: aload 4
      // 224: checkcast org/jaudiotagger/audio/exceptions/CannotWriteException
      // 227: athrow
      // 228: aload 4
      // 22a: invokevirtual java/lang/Exception.printStackTrace ()V
      // 22d: new org/jaudiotagger/audio/exceptions/CannotWriteException
      // 230: astore 2
      // 231: new java/lang/StringBuilder
      // 234: astore 12
      // 236: aload 12
      // 238: invokespecial java/lang/StringBuilder.<init> ()V
      // 23b: aload 12
      // 23d: getstatic org/jaudiotagger/logging/ErrorMessage.MP4_CHANGES_TO_FILE_FAILED Lorg/jaudiotagger/logging/ErrorMessage;
      // 240: invokevirtual org/jaudiotagger/logging/ErrorMessage.getMsg ()Ljava/lang/String;
      // 243: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 246: pop
      // 247: aload 12
      // 249: ldc ":"
      // 24b: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 24e: pop
      // 24f: aload 12
      // 251: aload 4
      // 253: invokevirtual java/lang/Exception.getMessage ()Ljava/lang/String;
      // 256: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 259: pop
      // 25a: aload 2
      // 25b: aload 12
      // 25d: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 260: invokespecial org/jaudiotagger/audio/exceptions/CannotWriteException.<init> (Ljava/lang/String;)V
      // 263: aload 2
      // 264: athrow
      // 265: aload 1
      // 266: invokevirtual java/io/RandomAccessFile.close ()V
      // 269: aload 3
      // 26a: invokevirtual java/nio/channels/FileChannel.close ()V
      // 26d: aload 2
      // 26e: athrow
   }

   private void convertandWriteTagsAtomToFreeAtom(FileChannel var1, Mp4BoxHeader var2) throws IOException {
      Mp4FreeBox var3 = new Mp4FreeBox(var2.getDataLength());
      var1.write(var3.getHeader().getHeaderData());
      var1.write(var3.getData());
   }

   private void createMetadataAtoms(Mp4BoxHeader var1, ByteBuffer var2, int var3, Mp4BoxHeader var4, Mp4BoxHeader var5) throws IOException {
      var1.setLength(var1.getLength() + var3);
   }

   private int getMetaLevelFreeAtomSize(Mp4AtomTree var1) {
      Iterator var6 = var1.getFreeNodes().iterator();

      int var2;
      while (true) {
         if (var6.hasNext()) {
            DefaultMutableTreeNode var5 = (DefaultMutableTreeNode)var6.next();
            DefaultMutableTreeNode var3 = (DefaultMutableTreeNode)var5.getParent();
            DefaultMutableTreeNode var4 = var5.getPreviousSibling();
            if (var3.isRoot()) {
               continue;
            }

            Mp4BoxHeader var7 = (Mp4BoxHeader)var3.getUserObject();
            Mp4BoxHeader var9 = (Mp4BoxHeader)var5.getUserObject();
            if (var4 == null) {
               continue;
            }

            Mp4BoxHeader var8 = (Mp4BoxHeader)var4.getUserObject();
            if (!var7.getId().equals(Mp4AtomIdentifier.META.getFieldName()) || !var8.getId().equals(Mp4AtomIdentifier.ILST.getFieldName())) {
               continue;
            }

            var2 = var9.getLength();
            break;
         }

         var2 = 0;
         break;
      }

      return var2;
   }

   private void writeDataAfterIlst(FileChannel var1, FileChannel var2, Mp4BoxHeader var3) throws IOException, CannotWriteException {
      if (var3 != null) {
         this.writeNeroData(var1, var2, var3);
      } else {
         this.writeDataInChunks(var1, var2);
      }
   }

   private void writeDataInChunks(FileChannel var1, FileChannel var2) throws IOException, CannotWriteException {
      long var6 = var1.size() - var1.position();
      long var10 = TagOptionSingleton.getInstance().getWriteChunkSize();
      long var8 = var6 / var10;
      long var4 = 0L;

      for (int var3 = 0; (long)var3 < var8; var3++) {
         var4 += var2.transferFrom(var1, var2.position(), var10);
         var2.position(var2.position() + var10);
      }

      var4 = var2.transferFrom(var1, var2.position(), var6 % var10) + var4;
      if (var4 != var6) {
         StringBuilder var12 = new StringBuilder();
         var12.append("Was meant to write ");
         var12.append(var6);
         var12.append(" bytes but only written ");
         var12.append(var4);
         var12.append(" bytes");
         throw new CannotWriteException(var12.toString());
      }
   }

   private void writeDataUptoIncludingIlst(FileChannel var1, FileChannel var2, int var3, int var4, ByteBuffer var5) throws IOException {
      var1.position(0L);
      long var6 = (long)var4;
      var2.transferFrom(var1, 0L, var6);
      var2.position(var6);
      var2.write(var5);
      var1.position((long)(var4 + var3));
   }

   private void writeMetadataSameSize(ByteBuffer var1, long var2, long var4, FileChannel var6, FileChannel var7, Mp4BoxHeader var8) throws CannotWriteException, IOException {
      var6.position(0L);
      var7.transferFrom(var6, 0L, var4);
      var7.position(var4);
      var7.write(var1);
      var6.position(var4 + var2);
      this.writeDataAfterIlst(var6, var7, var8);
   }

   private void writeNeroData(FileChannel var1, FileChannel var2, Mp4BoxHeader var3) throws IOException, CannotWriteException {
      long var4 = var3.getFilePos() - var1.position();
      var2.transferFrom(var1, var2.position(), var4);
      var2.position(var2.position() + var4);
      this.convertandWriteTagsAtomToFreeAtom(var2, var3);
      var1.position(var3.getFilePos() + (long)var3.getLength());
      this.writeDataInChunks(var1, var2);
   }

   public void delete(RandomAccessFile var1, RandomAccessFile var2) throws IOException {
      Mp4Tag var3 = new Mp4Tag();

      try {
         this.write(var3, var1, var2);
      } catch (CannotWriteException var4) {
         throw new IOException(var4.getMessage());
      }
   }

   public void write(Tag var1, RandomAccessFile var2, RandomAccessFile var3) throws CannotWriteException, IOException {
      logger.config("Started writing tag data");
      FileChannel var21 = var2.getChannel();
      FileChannel var24 = var3.getChannel();

      Mp4AtomTree var22;
      try {
         var22 = new Mp4AtomTree(var2, false);
      } catch (CannotReadException var34) {
         throw new CannotWriteException(var34.getMessage());
      }

      Mp4BoxHeader var25 = var22.getBoxHeader(var22.getMdatNode());
      if (var25 == null) {
         throw new CannotWriteException(ErrorMessage.MP4_CHANGES_TO_FILE_FAILED_CANNOT_FIND_AUDIO.getMsg());
      } else {
         int var7;
         int var8;
         int var11;
         long var17;
         long var19;
         ByteBuffer var23;
         Mp4BoxHeader var26;
         ByteBuffer var27;
         Mp4BoxHeader var28;
         Mp4BoxHeader var29;
         Mp4BoxHeader var30;
         int var48;
         label173: {
            int var37;
            int var43;
            label172: {
               label171: {
                  long var15;
                  long var51;
                  label170: {
                     var23 = this.tc.convert(var1);
                     ((Buffer)var23).rewind();
                     var11 = var23.limit();
                     var28 = var22.getBoxHeader(var22.getMoovNode());
                     var19 = var28.getFilePos() + 8L;
                     var17 = var28.getFilePos() + (long)var28.getLength();
                     var35 = var22.getStco();
                     Mp4BoxHeader var32 = var22.getBoxHeader(var22.getIlstNode());
                     var30 = var22.getBoxHeader(var22.getUdtaNode());
                     var29 = var22.getBoxHeader(var22.getMetaNode());
                     Mp4BoxHeader var31 = var22.getBoxHeader(var22.getHdlrWithinMetaNode());
                     var26 = var22.getBoxHeader(var22.getTagsNode());
                     Mp4BoxHeader var33 = var22.getBoxHeader(var22.getTrakNodes().get(0));
                     var27 = var22.getMoovBuffer();
                     if (var30 != null) {
                        if (var29 != null) {
                           if (var32 != null) {
                              var43 = var32.getLength();
                              var37 = (int)var32.getFilePos();
                              var48 = (int)((long)var37 - (var28.getFilePos() + 8L));
                              break label172;
                           }

                           if (var31 != null) {
                              var37 = (int)var31.getFilePos() + var31.getLength();
                              var48 = (int)((long)var37 - (var28.getFilePos() + 8L));
                              var43 = 0;
                              break label172;
                           }

                           var37 = (int)var29.getFilePos() + 8 + 4;
                           var15 = (long)var37;
                           var51 = var28.getFilePos();
                           break label170;
                        }

                        var37 = var28.getLength() - 8;
                        var51 = var28.getFilePos();
                        var43 = var28.getLength();
                     } else {
                        if (var29 != null) {
                           var37 = (int)var33.getFilePos() + var33.getLength();
                           var15 = (long)var37;
                           var51 = var28.getFilePos();
                           break label170;
                        }

                        var37 = var28.getLength() - 8;
                        var51 = var28.getFilePos();
                        var43 = var28.getLength();
                     }

                     var43 = (int)(var51 + (long)var43);
                     break label171;
                  }

                  var48 = (int)(var15 - (var51 + 8L));
                  var43 = var37;
                  var37 = var48;
               }

               var7 = 0;
               var48 = var43;
               var8 = var37;
               break label173;
            }

            var8 = var48;
            var7 = var43;
            var48 = var37;
         }

         int var12 = this.getMetaLevelFreeAtomSize(var22);
         Iterator var59 = var22.getFreeNodes().iterator();

         int var9;
         int var38;
         while (true) {
            if (var59.hasNext()) {
               DefaultMutableTreeNode var73 = (DefaultMutableTreeNode)var59.next();
               if (!((DefaultMutableTreeNode)var73.getParent()).isRoot()) {
                  continue;
               }

               Mp4BoxHeader var60 = (Mp4BoxHeader)var73.getUserObject();
               var9 = var60.getLength();
               var38 = (int)var60.getFilePos();
               break;
            }

            var38 = 0;
            var9 = 0;
            break;
         }

         boolean var10;
         int var45;
         label147: {
            label146: {
               if (var9 > 0) {
                  long var52 = (long)var38;
                  if (var52 > var25.getFilePos()) {
                     break label146;
                  }

                  var45 = var38;
                  if (var52 < var28.getFilePos()) {
                     break label146;
                  }
               } else {
                  var45 = (int)var25.getFilePos();
               }

               var10 = true;
               break label147;
            }

            var10 = false;
            var45 = var38;
         }

         logger.config("Read header successfully ready for writing");
         if (var7 == var11) {
            logger.config("Writing:Option 1:Same Size");
            this.writeMetadataSameSize(var23, (long)var7, (long)var48, var21, var24, var26);
         } else if (var7 <= var11) {
            var38 = var11 - var7;
            if (var38 <= var12 - 8) {
               var38 = var12 - var38;
               Logger var68 = logger;
               StringBuilder var64 = new StringBuilder();
               var64.append("Writing:Option 5;Larger Size can use meta free atom need extra:");
               var64.append(var38);
               var64.append("bytes");
               var68.config(var64.toString());
               this.writeDataUptoIncludingIlst(var21, var24, var7, var48, var23);
               Mp4FreeBox var65 = new Mp4FreeBox(var38 - 8);
               var24.write(var65.getHeader().getHeaderData());
               var24.write(var65.getData());
               var21.position(var21.position() + (long)var12);
               this.writeDataAfterIlst(var21, var24, var26);
            } else {
               var38 -= var12;
               var21.position(0L);
               long var54 = var19 - 8L;
               var24.transferFrom(var21, 0L, var54);
               var24.position(var54);
               if (var30 == null) {
                  logger.config("Writing:Option 5.1;No udta atom");
                  Mp4HdlrBox var70 = Mp4HdlrBox.createiTunesStyleHdlrBox();
                  Mp4MetaBox var75 = Mp4MetaBox.createiTunesStyleMetaBox(var70.getHeader().getLength() + var23.limit());
                  var30 = new Mp4BoxHeader(Mp4AtomIdentifier.UDTA.getFieldName());
                  var30.setLength(var75.getHeader().getLength() + 8);
                  var38 += var30.getLength() - var23.limit();
                  if ((!var10 || var9 - 8 < var38 && var9 != var38) && var25.getFilePos() > var28.getFilePos()) {
                     logger.config("Adjusting Offsets");
                     var35.adjustOffsets(var38);
                  }

                  var28.setLength(var28.getLength() + var38);
                  var24.write(var28.getHeaderData());
                  ((Buffer)var27).rewind();
                  ((Buffer)var27).limit(var8);
                  var24.write(var27);
                  var24.write(var30.getHeaderData());
                  var24.write(var75.getHeader().getHeaderData());
                  var24.write(var75.getData());
                  var24.write(var70.getHeader().getHeaderData());
                  var24.write(var70.getData());
               } else if (var29 == null) {
                  logger.config("Writing:Option 5.2;No meta atom");
                  var11 = var30.getLength();
                  Mp4HdlrBox var69 = Mp4HdlrBox.createiTunesStyleHdlrBox();
                  Mp4MetaBox var71 = Mp4MetaBox.createiTunesStyleMetaBox(var69.getHeader().getLength() + var23.limit());
                  Mp4BoxHeader var74 = new Mp4BoxHeader(Mp4AtomIdentifier.UDTA.getFieldName());
                  var74.setLength(var71.getHeader().getLength() + 8);
                  var38 += var74.getLength() - var23.limit();
                  if ((!var10 || var9 - 8 < var38 && var9 != var38) && var25.getFilePos() > var28.getFilePos()) {
                     logger.config("Adjusting Offsets");
                     var35.adjustOffsets(var38);
                  }

                  var28.setLength(var28.getLength() - var11 + var38);
                  var24.write(var28.getHeaderData());
                  ((Buffer)var27).rewind();
                  ((Buffer)var27).limit(var8 - var11);
                  var24.write(var27);
                  var24.write(var74.getHeaderData());
                  var24.write(var71.getHeader().getHeaderData());
                  var24.write(var71.getData());
                  var24.write(var69.getHeader().getHeaderData());
                  var24.write(var69.getData());
               } else {
                  logger.config("Writing:Option 5.3;udta atom exists");
                  if ((!var10 || var9 - 8 < var38 && var9 != var38) && var25.getFilePos() > var28.getFilePos()) {
                     var35.adjustOffsets(var38);
                  }

                  this.adjustSizeOfMoovHeader(var28, var27, var38, var30, var29);
                  var24.write(var28.getHeaderData());
                  ((Buffer)var27).rewind();
                  ((Buffer)var27).limit(var8);
                  var24.write(var27);
               }

               var24.write(var23);
               var54 = (long)(var48 + var7);
               var21.position(var54);
               var21.position(var21.position() + (long)var12);
               if (var26 != null) {
                  var54 = var26.getFilePos() - var21.position();
                  var24.transferFrom(var21, var24.position(), var54);
                  var24.position(var24.position() + var54);
                  this.convertandWriteTagsAtomToFreeAtom(var24, var26);
                  var21.position(var26.getFilePos() + (long)var26.getLength());
                  var54 = var21.position();
                  var24.transferFrom(var21, var24.position(), var17 - var54);
               } else {
                  var54 = var17 - var21.position();
                  var24.transferFrom(var21, var24.position(), var54);
                  var24.position(var24.position() + var54);
               }

               if (var10 && var45 >= var48) {
                  var45 = var9 - 8;
                  if (var45 >= var38) {
                     logger.config("Writing:Option 6;Larger Size can use top free atom");
                     Mp4FreeBox var66 = new Mp4FreeBox(var45 - var38);
                     var24.write(var66.getHeader().getHeaderData());
                     var24.write(var66.getData());
                     var21.position(var21.position() + (long)var9);
                     this.writeDataInChunks(var21, var24);
                  } else if (var9 == var38) {
                     logger.config("Writing:Option 7;Larger Size uses top free atom including header");
                     var21.position(var21.position() + (long)var9);
                     this.writeDataInChunks(var21, var24);
                  } else {
                     logger.config("Writing:Option 8;Larger Size cannot use top free atom");
                     var24.transferFrom(var21, var24.position(), var21.size() - var21.position());
                     this.writeDataInChunks(var21, var24);
                  }
               } else {
                  logger.config("Writing:Option 9;Top Level Free comes after Mdat or before Metadata so cant use it");
                  this.writeDataInChunks(var21, var24);
               }
            }
         } else if (var12 <= 0) {
            var38 = var7 - var11;
            var45 = var38 - 8;
            if (var45 > 0) {
               logger.config("Writing:Option 3:Smaller Size can create free atom");
               this.writeDataUptoIncludingIlst(var21, var24, var7, var48, var23);
               Mp4FreeBox var63 = new Mp4FreeBox(var45);
               var24.write(var63.getHeader().getHeaderData());
               var24.write(var63.getData());
               this.writeDataAfterIlst(var21, var24, var26);
            } else {
               logger.config("Writing:Option 4:Smaller Size <=8 cannot create free atoms");
               var21.position(0L);
               var24.transferFrom(var21, 0L, var28.getFilePos());
               var24.position(var28.getFilePos());
               if (var25.getFilePos() > var28.getFilePos()) {
                  var35.adjustOffsets(-var38);
               }

               this.adjustSizeOfMoovHeader(var28, var27, -var38, var30, var29);
               var24.write(var28.getHeaderData());
               ((Buffer)var27).rewind();
               ((Buffer)var27).limit(var8);
               var24.write(var27);
               var24.write(var23);
               long var53 = (long)(var48 + var7);
               var21.position(var53);
               this.writeDataAfterIlst(var21, var24, var26);
            }
         } else {
            Logger var61 = logger;
            StringBuilder var67 = new StringBuilder();
            var67.append("Writing:Option 2:Smaller Size have free atom:");
            var67.append(var7);
            var67.append(":");
            var67.append(var11);
            var61.config(var67.toString());
            this.writeDataUptoIncludingIlst(var21, var24, var7, var48, var23);
            Mp4FreeBox var62 = new Mp4FreeBox(var12 + (var7 - var11) - 8);
            var24.write(var62.getHeader().getHeaderData());
            var24.write(var62.getData());
            var21.position(var21.position() + (long)var12);
            this.writeDataAfterIlst(var21, var24, var26);
         }

         var21.close();
         var2.close();
         this.checkFileWrittenCorrectly(var3, var25, var24, var35);
      }
   }
}
