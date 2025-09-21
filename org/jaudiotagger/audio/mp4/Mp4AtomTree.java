package org.jaudiotagger.audio.mp4;

import java.io.IOException;
import java.io.PrintStream;
import java.io.RandomAccessFile;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.List;
import java.util.logging.Logger;
import org.jaudiotagger.audio.exceptions.CannotReadException;
import org.jaudiotagger.audio.exceptions.NullBoxIdException;
import org.jaudiotagger.audio.mp4.atom.Mp4BoxHeader;
import org.jaudiotagger.audio.mp4.atom.Mp4MetaBox;
import org.jaudiotagger.audio.mp4.atom.Mp4StcoBox;
import org.jaudiotagger.audio.mp4.atom.NullPadding;
import org.jaudiotagger.utils.tree.DefaultMutableTreeNode;
import org.jaudiotagger.utils.tree.DefaultTreeModel;

public class Mp4AtomTree {
   public static Logger logger = Logger.getLogger("org.jaudiotagger.audio.mp4");
   private DefaultTreeModel dataTree;
   private List<DefaultMutableTreeNode> freeNodes = new ArrayList<>();
   private DefaultMutableTreeNode hdlrWithinMdiaNode;
   private DefaultMutableTreeNode hdlrWithinMetaNode;
   private DefaultMutableTreeNode ilstNode;
   private DefaultMutableTreeNode mdatNode;
   private List<DefaultMutableTreeNode> mdatNodes = new ArrayList<>();
   private DefaultMutableTreeNode metaNode;
   private ByteBuffer moovBuffer;
   private Mp4BoxHeader moovHeader;
   private DefaultMutableTreeNode moovNode;
   private DefaultMutableTreeNode rootNode;
   private Mp4StcoBox stco;
   private DefaultMutableTreeNode stcoNode;
   private DefaultMutableTreeNode tagsNode;
   private List<DefaultMutableTreeNode> trakNodes = new ArrayList<>();
   private DefaultMutableTreeNode udtaNode;

   public Mp4AtomTree(RandomAccessFile var1) throws IOException, CannotReadException {
      this.buildTree(var1, true);
   }

   public Mp4AtomTree(RandomAccessFile var1, boolean var2) throws IOException, CannotReadException {
      this.buildTree(var1, var2);
   }

   public void buildChildrenOfNode(ByteBuffer var1, DefaultMutableTreeNode var2) throws IOException, CannotReadException {
      Mp4BoxHeader var5 = (Mp4BoxHeader)var2.getUserObject();
      int var4 = var1.position();
      if (var5.getId().equals(Mp4AtomIdentifier.META.getFieldName())) {
         new Mp4MetaBox(var5, var1).processData();

         try {
            new Mp4BoxHeader(var1);
         } catch (NullBoxIdException var11) {
            ((Buffer)var1).position(var1.position() - 4);
         } finally {
            ((Buffer)var1).position(var1.position() - 8);
         }
      }

      int var3 = var1.position();

      while (var1.position() < var5.getDataLength() + var3 - 8) {
         Mp4BoxHeader var6 = new Mp4BoxHeader(var1);
         var6.setFilePos(this.moovHeader.getFilePos() + (long)var1.position());
         Logger var8 = logger;
         StringBuilder var7 = new StringBuilder();
         var7.append("Atom ");
         var7.append(var6.getId());
         var7.append(" @ ");
         var7.append(var6.getFilePos());
         var7.append(" of size:");
         var7.append(var6.getLength());
         var7.append(" ,ends @ ");
         var7.append(var6.getFilePos() + (long)var6.getLength());
         var8.finest(var7.toString());
         DefaultMutableTreeNode var13 = new DefaultMutableTreeNode(var6);
         var2.add(var13);
         if (var6.getId().equals(Mp4AtomIdentifier.UDTA.getFieldName())) {
            this.udtaNode = var13;
         } else if (var6.getId().equals(Mp4AtomIdentifier.META.getFieldName()) && var5.getId().equals(Mp4AtomIdentifier.UDTA.getFieldName())) {
            this.metaNode = var13;
         } else if (var6.getId().equals(Mp4AtomIdentifier.HDLR.getFieldName()) && var5.getId().equals(Mp4AtomIdentifier.META.getFieldName())) {
            this.hdlrWithinMetaNode = var13;
         } else if (var6.getId().equals(Mp4AtomIdentifier.HDLR.getFieldName())) {
            this.hdlrWithinMdiaNode = var13;
         } else if (var6.getId().equals(Mp4AtomIdentifier.TAGS.getFieldName())) {
            this.tagsNode = var13;
         } else if (var6.getId().equals(Mp4AtomIdentifier.STCO.getFieldName())) {
            if (this.stco == null) {
               this.stco = new Mp4StcoBox(var6, var1);
               this.stcoNode = var13;
            }
         } else if (var6.getId().equals(Mp4AtomIdentifier.ILST.getFieldName())) {
            DefaultMutableTreeNode var14 = (DefaultMutableTreeNode)var2.getParent();
            if (var14 != null) {
               Mp4BoxHeader var15 = (Mp4BoxHeader)var14.getUserObject();
               if (var15 != null && var5.getId().equals(Mp4AtomIdentifier.META.getFieldName()) && var15.getId().equals(Mp4AtomIdentifier.UDTA.getFieldName())) {
                  this.ilstNode = var13;
               }
            }
         } else if (var6.getId().equals(Mp4AtomIdentifier.FREE.getFieldName())) {
            this.freeNodes.add(var13);
         } else if (var6.getId().equals(Mp4AtomIdentifier.TRAK.getFieldName())) {
            this.trakNodes.add(var13);
         }

         if (var6.getId().equals(Mp4AtomIdentifier.TRAK.getFieldName())
            || var6.getId().equals(Mp4AtomIdentifier.MDIA.getFieldName())
            || var6.getId().equals(Mp4AtomIdentifier.MINF.getFieldName())
            || var6.getId().equals(Mp4AtomIdentifier.STBL.getFieldName())
            || var6.getId().equals(Mp4AtomIdentifier.UDTA.getFieldName())
            || var6.getId().equals(Mp4AtomIdentifier.META.getFieldName())
            || var6.getId().equals(Mp4AtomIdentifier.ILST.getFieldName())) {
            this.buildChildrenOfNode(var1, var13);
         }

         ((Buffer)var1).position(var1.position() + var6.getDataLength());
      }

      ((Buffer)var1).position(var4);
   }

   public DefaultTreeModel buildTree(RandomAccessFile param1, boolean param2) throws IOException, CannotReadException {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 1
      // 001: invokevirtual java/io/RandomAccessFile.getChannel ()Ljava/nio/channels/FileChannel;
      // 004: astore 7
      // 006: aload 7
      // 008: lconst_0
      // 009: invokevirtual java/nio/channels/FileChannel.position (J)Ljava/nio/channels/FileChannel;
      // 00c: pop
      // 00d: new org/jaudiotagger/utils/tree/DefaultMutableTreeNode
      // 010: astore 8
      // 012: aload 8
      // 014: invokespecial org/jaudiotagger/utils/tree/DefaultMutableTreeNode.<init> ()V
      // 017: aload 0
      // 018: aload 8
      // 01a: putfield org/jaudiotagger/audio/mp4/Mp4AtomTree.rootNode Lorg/jaudiotagger/utils/tree/DefaultMutableTreeNode;
      // 01d: new org/jaudiotagger/utils/tree/DefaultTreeModel
      // 020: astore 1
      // 021: aload 1
      // 022: aload 8
      // 024: invokespecial org/jaudiotagger/utils/tree/DefaultTreeModel.<init> (Lorg/jaudiotagger/utils/tree/TreeNode;)V
      // 027: aload 0
      // 028: aload 1
      // 029: putfield org/jaudiotagger/audio/mp4/Mp4AtomTree.dataTree Lorg/jaudiotagger/utils/tree/DefaultTreeModel;
      // 02c: bipush 8
      // 02e: invokestatic java/nio/ByteBuffer.allocate (I)Ljava/nio/ByteBuffer;
      // 031: astore 8
      // 033: aload 7
      // 035: invokevirtual java/nio/channels/FileChannel.position ()J
      // 038: aload 7
      // 03a: invokevirtual java/nio/channels/FileChannel.size ()J
      // 03d: lcmp
      // 03e: ifge 21e
      // 041: new org/jaudiotagger/audio/mp4/atom/Mp4BoxHeader
      // 044: astore 1
      // 045: aload 1
      // 046: invokespecial org/jaudiotagger/audio/mp4/atom/Mp4BoxHeader.<init> ()V
      // 049: aload 8
      // 04b: invokevirtual java/nio/ByteBuffer.clear ()Ljava/nio/Buffer;
      // 04e: pop
      // 04f: aload 7
      // 051: aload 8
      // 053: invokevirtual java/nio/channels/FileChannel.read (Ljava/nio/ByteBuffer;)I
      // 056: pop
      // 057: aload 8
      // 059: invokevirtual java/nio/ByteBuffer.rewind ()Ljava/nio/Buffer;
      // 05c: pop
      // 05d: aload 1
      // 05e: aload 8
      // 060: invokevirtual org/jaudiotagger/audio/mp4/atom/Mp4BoxHeader.update (Ljava/nio/ByteBuffer;)V
      // 063: aload 1
      // 064: aload 7
      // 066: invokevirtual java/nio/channels/FileChannel.position ()J
      // 069: ldc2_w 8
      // 06c: lsub
      // 06d: invokevirtual org/jaudiotagger/audio/mp4/atom/Mp4BoxHeader.setFilePos (J)V
      // 070: new org/jaudiotagger/utils/tree/DefaultMutableTreeNode
      // 073: astore 10
      // 075: aload 10
      // 077: aload 1
      // 078: invokespecial org/jaudiotagger/utils/tree/DefaultMutableTreeNode.<init> (Ljava/lang/Object;)V
      // 07b: aload 1
      // 07c: invokevirtual org/jaudiotagger/audio/mp4/atom/Mp4BoxHeader.getId ()Ljava/lang/String;
      // 07f: getstatic org/jaudiotagger/audio/mp4/Mp4AtomIdentifier.MOOV Lorg/jaudiotagger/audio/mp4/Mp4AtomIdentifier;
      // 082: invokevirtual org/jaudiotagger/audio/mp4/Mp4AtomIdentifier.getFieldName ()Ljava/lang/String;
      // 085: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 088: ifeq 151
      // 08b: aload 0
      // 08c: getfield org/jaudiotagger/audio/mp4/Mp4AtomTree.moovNode Lorg/jaudiotagger/utils/tree/DefaultMutableTreeNode;
      // 08f: ifnull 097
      // 092: bipush 1
      // 093: istore 3
      // 094: goto 099
      // 097: bipush 0
      // 098: istore 3
      // 099: aload 0
      // 09a: getfield org/jaudiotagger/audio/mp4/Mp4AtomTree.mdatNode Lorg/jaudiotagger/utils/tree/DefaultMutableTreeNode;
      // 09d: ifnull 0a6
      // 0a0: bipush 1
      // 0a1: istore 4
      // 0a3: goto 0a9
      // 0a6: bipush 0
      // 0a7: istore 4
      // 0a9: iload 3
      // 0aa: iload 4
      // 0ac: iand
      // 0ad: ifeq 0d2
      // 0b0: getstatic org/jaudiotagger/audio/mp4/Mp4AtomTree.logger Ljava/util/logging/Logger;
      // 0b3: getstatic org/jaudiotagger/logging/ErrorMessage.ADDITIONAL_MOOV_ATOM_AT_END_OF_MP4 Lorg/jaudiotagger/logging/ErrorMessage;
      // 0b6: bipush 1
      // 0b7: anewarray 4
      // 0ba: dup
      // 0bb: bipush 0
      // 0bc: aload 7
      // 0be: invokevirtual java/nio/channels/FileChannel.position ()J
      // 0c1: ldc2_w 8
      // 0c4: lsub
      // 0c5: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0c8: aastore
      // 0c9: invokevirtual org/jaudiotagger/logging/ErrorMessage.getMsg ([Ljava/lang/Object;)Ljava/lang/String;
      // 0cc: invokevirtual java/util/logging/Logger.warning (Ljava/lang/String;)V
      // 0cf: goto 21e
      // 0d2: aload 0
      // 0d3: aload 10
      // 0d5: putfield org/jaudiotagger/audio/mp4/Mp4AtomTree.moovNode Lorg/jaudiotagger/utils/tree/DefaultMutableTreeNode;
      // 0d8: aload 0
      // 0d9: aload 1
      // 0da: putfield org/jaudiotagger/audio/mp4/Mp4AtomTree.moovHeader Lorg/jaudiotagger/audio/mp4/atom/Mp4BoxHeader;
      // 0dd: aload 7
      // 0df: invokevirtual java/nio/channels/FileChannel.position ()J
      // 0e2: lstore 5
      // 0e4: aload 1
      // 0e5: invokevirtual org/jaudiotagger/audio/mp4/atom/Mp4BoxHeader.getDataLength ()I
      // 0e8: invokestatic java/nio/ByteBuffer.allocate (I)Ljava/nio/ByteBuffer;
      // 0eb: astore 9
      // 0ed: aload 0
      // 0ee: aload 9
      // 0f0: putfield org/jaudiotagger/audio/mp4/Mp4AtomTree.moovBuffer Ljava/nio/ByteBuffer;
      // 0f3: aload 7
      // 0f5: aload 9
      // 0f7: invokevirtual java/nio/channels/FileChannel.read (Ljava/nio/ByteBuffer;)I
      // 0fa: istore 3
      // 0fb: iload 3
      // 0fc: aload 1
      // 0fd: invokevirtual org/jaudiotagger/audio/mp4/atom/Mp4BoxHeader.getDataLength ()I
      // 100: if_icmplt 120
      // 103: aload 0
      // 104: getfield org/jaudiotagger/audio/mp4/Mp4AtomTree.moovBuffer Ljava/nio/ByteBuffer;
      // 107: invokevirtual java/nio/ByteBuffer.rewind ()Ljava/nio/Buffer;
      // 10a: pop
      // 10b: aload 0
      // 10c: aload 0
      // 10d: getfield org/jaudiotagger/audio/mp4/Mp4AtomTree.moovBuffer Ljava/nio/ByteBuffer;
      // 110: aload 10
      // 112: invokevirtual org/jaudiotagger/audio/mp4/Mp4AtomTree.buildChildrenOfNode (Ljava/nio/ByteBuffer;Lorg/jaudiotagger/utils/tree/DefaultMutableTreeNode;)V
      // 115: aload 7
      // 117: lload 5
      // 119: invokevirtual java/nio/channels/FileChannel.position (J)Ljava/nio/channels/FileChannel;
      // 11c: pop
      // 11d: goto 192
      // 120: getstatic org/jaudiotagger/logging/ErrorMessage.ATOM_LENGTH_LARGER_THAN_DATA Lorg/jaudiotagger/logging/ErrorMessage;
      // 123: bipush 3
      // 124: anewarray 4
      // 127: dup
      // 128: bipush 0
      // 129: aload 1
      // 12a: invokevirtual org/jaudiotagger/audio/mp4/atom/Mp4BoxHeader.getId ()Ljava/lang/String;
      // 12d: aastore
      // 12e: dup
      // 12f: bipush 1
      // 130: aload 1
      // 131: invokevirtual org/jaudiotagger/audio/mp4/atom/Mp4BoxHeader.getDataLength ()I
      // 134: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 137: aastore
      // 138: dup
      // 139: bipush 2
      // 13a: iload 3
      // 13b: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 13e: aastore
      // 13f: invokevirtual org/jaudiotagger/logging/ErrorMessage.getMsg ([Ljava/lang/Object;)Ljava/lang/String;
      // 142: astore 1
      // 143: new org/jaudiotagger/audio/exceptions/CannotReadException
      // 146: astore 8
      // 148: aload 8
      // 14a: aload 1
      // 14b: invokespecial org/jaudiotagger/audio/exceptions/CannotReadException.<init> (Ljava/lang/String;)V
      // 14e: aload 8
      // 150: athrow
      // 151: aload 1
      // 152: invokevirtual org/jaudiotagger/audio/mp4/atom/Mp4BoxHeader.getId ()Ljava/lang/String;
      // 155: getstatic org/jaudiotagger/audio/mp4/Mp4AtomIdentifier.FREE Lorg/jaudiotagger/audio/mp4/Mp4AtomIdentifier;
      // 158: invokevirtual org/jaudiotagger/audio/mp4/Mp4AtomIdentifier.getFieldName ()Ljava/lang/String;
      // 15b: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 15e: ifeq 170
      // 161: aload 0
      // 162: getfield org/jaudiotagger/audio/mp4/Mp4AtomTree.freeNodes Ljava/util/List;
      // 165: aload 10
      // 167: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 16c: pop
      // 16d: goto 192
      // 170: aload 1
      // 171: invokevirtual org/jaudiotagger/audio/mp4/atom/Mp4BoxHeader.getId ()Ljava/lang/String;
      // 174: getstatic org/jaudiotagger/audio/mp4/Mp4AtomIdentifier.MDAT Lorg/jaudiotagger/audio/mp4/Mp4AtomIdentifier;
      // 177: invokevirtual org/jaudiotagger/audio/mp4/Mp4AtomIdentifier.getFieldName ()Ljava/lang/String;
      // 17a: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 17d: ifeq 192
      // 180: aload 0
      // 181: aload 10
      // 183: putfield org/jaudiotagger/audio/mp4/Mp4AtomTree.mdatNode Lorg/jaudiotagger/utils/tree/DefaultMutableTreeNode;
      // 186: aload 0
      // 187: getfield org/jaudiotagger/audio/mp4/Mp4AtomTree.mdatNodes Ljava/util/List;
      // 18a: aload 10
      // 18c: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 191: pop
      // 192: aload 0
      // 193: getfield org/jaudiotagger/audio/mp4/Mp4AtomTree.rootNode Lorg/jaudiotagger/utils/tree/DefaultMutableTreeNode;
      // 196: aload 10
      // 198: invokevirtual org/jaudiotagger/utils/tree/DefaultMutableTreeNode.add (Lorg/jaudiotagger/utils/tree/MutableTreeNode;)V
      // 19b: aload 7
      // 19d: aload 7
      // 19f: invokevirtual java/nio/channels/FileChannel.position ()J
      // 1a2: aload 1
      // 1a3: invokevirtual org/jaudiotagger/audio/mp4/atom/Mp4BoxHeader.getDataLength ()I
      // 1a6: i2l
      // 1a7: ladd
      // 1a8: invokevirtual java/nio/channels/FileChannel.position (J)Ljava/nio/channels/FileChannel;
      // 1ab: pop
      // 1ac: goto 033
      // 1af: astore 1
      // 1b0: aload 0
      // 1b1: getfield org/jaudiotagger/audio/mp4/Mp4AtomTree.moovNode Lorg/jaudiotagger/utils/tree/DefaultMutableTreeNode;
      // 1b4: ifnull 1bc
      // 1b7: bipush 1
      // 1b8: istore 3
      // 1b9: goto 1be
      // 1bc: bipush 0
      // 1bd: istore 3
      // 1be: aload 0
      // 1bf: getfield org/jaudiotagger/audio/mp4/Mp4AtomTree.mdatNode Lorg/jaudiotagger/utils/tree/DefaultMutableTreeNode;
      // 1c2: ifnull 1cb
      // 1c5: bipush 1
      // 1c6: istore 4
      // 1c8: goto 1ce
      // 1cb: bipush 0
      // 1cc: istore 4
      // 1ce: iload 3
      // 1cf: iload 4
      // 1d1: iand
      // 1d2: ifeq 21c
      // 1d5: new org/jaudiotagger/audio/mp4/atom/NullPadding
      // 1d8: astore 1
      // 1d9: aload 1
      // 1da: aload 7
      // 1dc: invokevirtual java/nio/channels/FileChannel.position ()J
      // 1df: ldc2_w 8
      // 1e2: lsub
      // 1e3: aload 7
      // 1e5: invokevirtual java/nio/channels/FileChannel.size ()J
      // 1e8: invokespecial org/jaudiotagger/audio/mp4/atom/NullPadding.<init> (JJ)V
      // 1eb: new org/jaudiotagger/utils/tree/DefaultMutableTreeNode
      // 1ee: astore 8
      // 1f0: aload 8
      // 1f2: aload 1
      // 1f3: invokespecial org/jaudiotagger/utils/tree/DefaultMutableTreeNode.<init> (Ljava/lang/Object;)V
      // 1f6: aload 0
      // 1f7: getfield org/jaudiotagger/audio/mp4/Mp4AtomTree.rootNode Lorg/jaudiotagger/utils/tree/DefaultMutableTreeNode;
      // 1fa: aload 8
      // 1fc: invokevirtual org/jaudiotagger/utils/tree/DefaultMutableTreeNode.add (Lorg/jaudiotagger/utils/tree/MutableTreeNode;)V
      // 1ff: getstatic org/jaudiotagger/audio/mp4/Mp4AtomTree.logger Ljava/util/logging/Logger;
      // 202: getstatic org/jaudiotagger/logging/ErrorMessage.NULL_PADDING_FOUND_AT_END_OF_MP4 Lorg/jaudiotagger/logging/ErrorMessage;
      // 205: bipush 1
      // 206: anewarray 4
      // 209: dup
      // 20a: bipush 0
      // 20b: aload 1
      // 20c: invokevirtual org/jaudiotagger/audio/mp4/atom/NullPadding.getFilePos ()J
      // 20f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 212: aastore
      // 213: invokevirtual org/jaudiotagger/logging/ErrorMessage.getMsg ([Ljava/lang/Object;)Ljava/lang/String;
      // 216: invokevirtual java/util/logging/Logger.warning (Ljava/lang/String;)V
      // 219: goto 21e
      // 21c: aload 1
      // 21d: athrow
      // 21e: aload 0
      // 21f: getfield org/jaudiotagger/audio/mp4/Mp4AtomTree.dataTree Lorg/jaudiotagger/utils/tree/DefaultTreeModel;
      // 222: astore 1
      // 223: aload 0
      // 224: getfield org/jaudiotagger/audio/mp4/Mp4AtomTree.mdatNode Lorg/jaudiotagger/utils/tree/DefaultMutableTreeNode;
      // 227: ifnull 235
      // 22a: iload 2
      // 22b: ifeq 233
      // 22e: aload 7
      // 230: invokevirtual java/nio/channels/FileChannel.close ()V
      // 233: aload 1
      // 234: areturn
      // 235: new org/jaudiotagger/audio/exceptions/CannotReadException
      // 238: dup
      // 239: getstatic org/jaudiotagger/logging/ErrorMessage.MP4_CANNOT_FIND_AUDIO Lorg/jaudiotagger/logging/ErrorMessage;
      // 23c: invokevirtual org/jaudiotagger/logging/ErrorMessage.getMsg ()Ljava/lang/String;
      // 23f: invokespecial org/jaudiotagger/audio/exceptions/CannotReadException.<init> (Ljava/lang/String;)V
      // 242: athrow
      // 243: astore 1
      // 244: goto 24b
      // 247: astore 1
      // 248: aconst_null
      // 249: astore 7
      // 24b: aload 0
      // 24c: getfield org/jaudiotagger/audio/mp4/Mp4AtomTree.mdatNode Lorg/jaudiotagger/utils/tree/DefaultMutableTreeNode;
      // 24f: ifnull 25d
      // 252: iload 2
      // 253: ifeq 25b
      // 256: aload 7
      // 258: invokevirtual java/nio/channels/FileChannel.close ()V
      // 25b: aload 1
      // 25c: athrow
      // 25d: new org/jaudiotagger/audio/exceptions/CannotReadException
      // 260: dup
      // 261: getstatic org/jaudiotagger/logging/ErrorMessage.MP4_CANNOT_FIND_AUDIO Lorg/jaudiotagger/logging/ErrorMessage;
      // 264: invokevirtual org/jaudiotagger/logging/ErrorMessage.getMsg ()Ljava/lang/String;
      // 267: invokespecial org/jaudiotagger/audio/exceptions/CannotReadException.<init> (Ljava/lang/String;)V
      // 26a: athrow
   }

   public Mp4BoxHeader getBoxHeader(DefaultMutableTreeNode var1) {
      return var1 == null ? null : (Mp4BoxHeader)var1.getUserObject();
   }

   public DefaultTreeModel getDataTree() {
      return this.dataTree;
   }

   public List<DefaultMutableTreeNode> getFreeNodes() {
      return this.freeNodes;
   }

   public DefaultMutableTreeNode getHdlrWithinMdiaNode() {
      return this.hdlrWithinMdiaNode;
   }

   public DefaultMutableTreeNode getHdlrWithinMetaNode() {
      return this.hdlrWithinMetaNode;
   }

   public DefaultMutableTreeNode getIlstNode() {
      return this.ilstNode;
   }

   public DefaultMutableTreeNode getMdatNode() {
      return this.mdatNode;
   }

   public DefaultMutableTreeNode getMetaNode() {
      return this.metaNode;
   }

   public ByteBuffer getMoovBuffer() {
      return this.moovBuffer;
   }

   public Mp4BoxHeader getMoovHeader() {
      return this.moovHeader;
   }

   public DefaultMutableTreeNode getMoovNode() {
      return this.moovNode;
   }

   public Mp4StcoBox getStco() {
      return this.stco;
   }

   public DefaultMutableTreeNode getStcoNode() {
      return this.stcoNode;
   }

   public DefaultMutableTreeNode getTagsNode() {
      return this.tagsNode;
   }

   public List<DefaultMutableTreeNode> getTrakNodes() {
      return this.trakNodes;
   }

   public DefaultMutableTreeNode getUdtaNode() {
      return this.udtaNode;
   }

   public void printAtomTree() {
      Enumeration var4 = this.rootNode.preorderEnumeration();

      while (var4.hasMoreElements()) {
         DefaultMutableTreeNode var5 = (DefaultMutableTreeNode)var4.nextElement();
         Mp4BoxHeader var3 = (Mp4BoxHeader)var5.getUserObject();
         if (var3 != null) {
            int var1 = 1;

            String var2;
            for (var2 = ""; var1 < var5.getLevel(); var1++) {
               StringBuilder var6 = new StringBuilder();
               var6.append(var2);
               var6.append("\t");
               var2 = var6.toString();
            }

            if (var3 instanceof NullPadding) {
               PrintStream var7 = System.out;
               StringBuilder var9 = new StringBuilder();
               var9.append(var2);
               var9.append("Null pad ");
               var9.append(" @ ");
               var9.append(var3.getFilePos());
               var9.append(" of size:");
               var9.append(var3.getLength());
               var9.append(" ,ends @ ");
               var9.append(var3.getFilePos() + (long)var3.getLength());
               var7.println(var9.toString());
            } else {
               PrintStream var8 = System.out;
               StringBuilder var10 = new StringBuilder();
               var10.append(var2);
               var10.append("Atom ");
               var10.append(var3.getId());
               var10.append(" @ ");
               var10.append(var3.getFilePos());
               var10.append(" of size:");
               var10.append(var3.getLength());
               var10.append(" ,ends @ ");
               var10.append(var3.getFilePos() + (long)var3.getLength());
               var8.println(var10.toString());
            }
         }
      }
   }
}
