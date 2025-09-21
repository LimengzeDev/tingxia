package org.jaudiotagger.tag.mp4;

import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import org.jaudiotagger.audio.generic.AbstractTagCreator;
import org.jaudiotagger.tag.Tag;

public class Mp4TagCreator extends AbstractTagCreator {
   @Override
   public ByteBuffer convert(Tag param1, int param2) throws UnsupportedEncodingException {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: new java/io/ByteArrayOutputStream
      // 003: astore 4
      // 005: aload 4
      // 007: invokespecial java/io/ByteArrayOutputStream.<init> ()V
      // 00a: aload 1
      // 00b: invokeinterface org/jaudiotagger/tag/Tag.getFields ()Ljava/util/Iterator; 1
      // 010: astore 5
      // 012: bipush 0
      // 013: istore 2
      // 014: aload 5
      // 016: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 01b: istore 3
      // 01c: iload 3
      // 01d: ifeq 0c4
      // 020: aload 5
      // 022: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 027: checkcast org/jaudiotagger/tag/TagField
      // 02a: astore 6
      // 02c: aload 6
      // 02e: instanceof org/jaudiotagger/tag/mp4/field/Mp4TagCoverField
      // 031: ifeq 0b5
      // 034: iload 2
      // 035: ifeq 03b
      // 038: goto 014
      // 03b: bipush 1
      // 03c: istore 2
      // 03d: new java/io/ByteArrayOutputStream
      // 040: astore 6
      // 042: aload 6
      // 044: invokespecial java/io/ByteArrayOutputStream.<init> ()V
      // 047: aload 1
      // 048: getstatic org/jaudiotagger/tag/FieldKey.COVER_ART Lorg/jaudiotagger/tag/FieldKey;
      // 04b: invokeinterface org/jaudiotagger/tag/Tag.getFields (Lorg/jaudiotagger/tag/FieldKey;)Ljava/util/List; 2
      // 050: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 055: astore 7
      // 057: aload 7
      // 059: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 05e: ifeq 079
      // 061: aload 6
      // 063: aload 7
      // 065: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 06a: checkcast org/jaudiotagger/tag/TagField
      // 06d: checkcast org/jaudiotagger/tag/mp4/Mp4TagField
      // 070: invokevirtual org/jaudiotagger/tag/mp4/Mp4TagField.getRawContentDataOnly ()[B
      // 073: invokevirtual java/io/ByteArrayOutputStream.write ([B)V
      // 076: goto 057
      // 079: aload 6
      // 07b: invokevirtual java/io/ByteArrayOutputStream.toByteArray ()[B
      // 07e: astore 6
      // 080: aload 4
      // 082: aload 6
      // 084: arraylength
      // 085: bipush 8
      // 087: iadd
      // 088: invokestatic org/jaudiotagger/audio/generic/Utils.getSizeBEInt32 (I)[B
      // 08b: invokevirtual java/io/ByteArrayOutputStream.write ([B)V
      // 08e: aload 4
      // 090: getstatic org/jaudiotagger/tag/mp4/Mp4FieldKey.ARTWORK Lorg/jaudiotagger/tag/mp4/Mp4FieldKey;
      // 093: invokevirtual org/jaudiotagger/tag/mp4/Mp4FieldKey.getFieldName ()Ljava/lang/String;
      // 096: ldc "ISO-8859-1"
      // 098: invokestatic org/jaudiotagger/audio/generic/Utils.getDefaultBytes (Ljava/lang/String;Ljava/lang/String;)[B
      // 09b: invokevirtual java/io/ByteArrayOutputStream.write ([B)V
      // 09e: aload 4
      // 0a0: aload 6
      // 0a2: invokevirtual java/io/ByteArrayOutputStream.write ([B)V
      // 0a5: goto 014
      // 0a8: astore 1
      // 0a9: new java/lang/RuntimeException
      // 0ac: astore 1
      // 0ad: aload 1
      // 0ae: ldc "Unable to find COVERART Key"
      // 0b0: invokespecial java/lang/RuntimeException.<init> (Ljava/lang/String;)V
      // 0b3: aload 1
      // 0b4: athrow
      // 0b5: aload 4
      // 0b7: aload 6
      // 0b9: invokeinterface org/jaudiotagger/tag/TagField.getRawContent ()[B 1
      // 0be: invokevirtual java/io/ByteArrayOutputStream.write ([B)V
      // 0c1: goto 014
      // 0c4: new java/io/ByteArrayOutputStream
      // 0c7: astore 1
      // 0c8: aload 1
      // 0c9: invokespecial java/io/ByteArrayOutputStream.<init> ()V
      // 0cc: aload 1
      // 0cd: aload 4
      // 0cf: invokevirtual java/io/ByteArrayOutputStream.size ()I
      // 0d2: bipush 8
      // 0d4: iadd
      // 0d5: invokestatic org/jaudiotagger/audio/generic/Utils.getSizeBEInt32 (I)[B
      // 0d8: invokevirtual java/io/ByteArrayOutputStream.write ([B)V
      // 0db: aload 1
      // 0dc: getstatic org/jaudiotagger/audio/mp4/Mp4AtomIdentifier.ILST Lorg/jaudiotagger/audio/mp4/Mp4AtomIdentifier;
      // 0df: invokevirtual org/jaudiotagger/audio/mp4/Mp4AtomIdentifier.getFieldName ()Ljava/lang/String;
      // 0e2: ldc "ISO-8859-1"
      // 0e4: invokestatic org/jaudiotagger/audio/generic/Utils.getDefaultBytes (Ljava/lang/String;Ljava/lang/String;)[B
      // 0e7: invokevirtual java/io/ByteArrayOutputStream.write ([B)V
      // 0ea: aload 1
      // 0eb: aload 4
      // 0ed: invokevirtual java/io/ByteArrayOutputStream.toByteArray ()[B
      // 0f0: invokevirtual java/io/ByteArrayOutputStream.write ([B)V
      // 0f3: aload 1
      // 0f4: invokevirtual java/io/ByteArrayOutputStream.toByteArray ()[B
      // 0f7: invokestatic java/nio/ByteBuffer.wrap ([B)Ljava/nio/ByteBuffer;
      // 0fa: astore 1
      // 0fb: aload 1
      // 0fc: invokevirtual java/nio/ByteBuffer.rewind ()Ljava/nio/Buffer;
      // 0ff: pop
      // 100: aload 1
      // 101: areturn
      // 102: astore 1
      // 103: new java/lang/RuntimeException
      // 106: dup
      // 107: aload 1
      // 108: invokespecial java/lang/RuntimeException.<init> (Ljava/lang/Throwable;)V
      // 10b: athrow
   }
}
