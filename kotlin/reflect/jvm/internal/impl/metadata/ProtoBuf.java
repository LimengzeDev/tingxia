package kotlin.reflect.jvm.internal.impl.metadata;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import kotlin.reflect.jvm.internal.impl.protobuf.AbstractParser;
import kotlin.reflect.jvm.internal.impl.protobuf.ByteString;
import kotlin.reflect.jvm.internal.impl.protobuf.CodedInputStream;
import kotlin.reflect.jvm.internal.impl.protobuf.CodedOutputStream;
import kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;
import kotlin.reflect.jvm.internal.impl.protobuf.Internal;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;
import kotlin.reflect.jvm.internal.impl.protobuf.LazyStringArrayList;
import kotlin.reflect.jvm.internal.impl.protobuf.LazyStringList;
import kotlin.reflect.jvm.internal.impl.protobuf.Parser;
import kotlin.reflect.jvm.internal.impl.protobuf.ProtocolStringList;

public final class ProtoBuf {
   public static final class Annotation extends GeneratedMessageLite implements ProtoBuf$AnnotationOrBuilder {
      public static Parser<ProtoBuf.Annotation> PARSER = new AbstractParser<ProtoBuf.Annotation>() {
         public ProtoBuf.Annotation parsePartialFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws InvalidProtocolBufferException {
            return new ProtoBuf.Annotation(var1, var2);
         }
      };
      private static final ProtoBuf.Annotation defaultInstance;
      private List<ProtoBuf.Annotation.Argument> argument_;
      private int bitField0_;
      private int id_;
      private byte memoizedIsInitialized = -1;
      private int memoizedSerializedSize = -1;
      private final ByteString unknownFields;

      static {
         ProtoBuf.Annotation var0 = new ProtoBuf.Annotation(true);
         defaultInstance = var0;
         var0.initFields();
      }

      private Annotation(CodedInputStream param1, ExtensionRegistryLite param2) throws InvalidProtocolBufferException {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         // java.lang.RuntimeException: parsing failure!
         //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
         //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
         //
         // Bytecode:
         // 000: aload 0
         // 001: invokespecial kotlin/reflect/jvm/internal/impl/protobuf/GeneratedMessageLite.<init> ()V
         // 004: aload 0
         // 005: bipush -1
         // 006: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation.memoizedIsInitialized B
         // 009: aload 0
         // 00a: bipush -1
         // 00b: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation.memoizedSerializedSize I
         // 00e: aload 0
         // 00f: invokespecial kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation.initFields ()V
         // 012: invokestatic kotlin/reflect/jvm/internal/impl/protobuf/ByteString.newOutput ()Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString$Output;
         // 015: astore 9
         // 017: aload 9
         // 019: bipush 1
         // 01a: invokestatic kotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream.newInstance (Ljava/io/OutputStream;I)Lkotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream;
         // 01d: astore 10
         // 01f: bipush 0
         // 020: istore 8
         // 022: bipush 0
         // 023: istore 3
         // 024: iload 8
         // 026: ifne 153
         // 029: iload 3
         // 02a: istore 5
         // 02c: iload 3
         // 02d: istore 6
         // 02f: iload 3
         // 030: istore 7
         // 032: aload 1
         // 033: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readTag ()I
         // 036: istore 4
         // 038: iload 4
         // 03a: ifeq 0e9
         // 03d: iload 4
         // 03f: bipush 8
         // 041: if_icmpeq 0c2
         // 044: iload 4
         // 046: bipush 18
         // 048: if_icmpeq 064
         // 04b: iload 3
         // 04c: istore 5
         // 04e: iload 3
         // 04f: istore 6
         // 051: iload 3
         // 052: istore 7
         // 054: aload 0
         // 055: aload 1
         // 056: aload 10
         // 058: aload 2
         // 059: iload 4
         // 05b: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation.parseUnknownField (Lkotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream;Lkotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream;Lkotlin/reflect/jvm/internal/impl/protobuf/ExtensionRegistryLite;I)Z
         // 05e: ifne 024
         // 061: goto 0e9
         // 064: iload 3
         // 065: istore 4
         // 067: iload 3
         // 068: bipush 2
         // 069: iand
         // 06a: bipush 2
         // 06b: if_icmpeq 09e
         // 06e: iload 3
         // 06f: istore 5
         // 071: iload 3
         // 072: istore 6
         // 074: iload 3
         // 075: istore 7
         // 077: new java/util/ArrayList
         // 07a: astore 11
         // 07c: iload 3
         // 07d: istore 5
         // 07f: iload 3
         // 080: istore 6
         // 082: iload 3
         // 083: istore 7
         // 085: aload 11
         // 087: invokespecial java/util/ArrayList.<init> ()V
         // 08a: iload 3
         // 08b: istore 5
         // 08d: iload 3
         // 08e: istore 6
         // 090: iload 3
         // 091: istore 7
         // 093: aload 0
         // 094: aload 11
         // 096: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation.argument_ Ljava/util/List;
         // 099: iload 3
         // 09a: bipush 2
         // 09b: ior
         // 09c: istore 4
         // 09e: iload 4
         // 0a0: istore 5
         // 0a2: iload 4
         // 0a4: istore 6
         // 0a6: iload 4
         // 0a8: istore 7
         // 0aa: aload 0
         // 0ab: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation.argument_ Ljava/util/List;
         // 0ae: aload 1
         // 0af: getstatic kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation$Argument.PARSER Lkotlin/reflect/jvm/internal/impl/protobuf/Parser;
         // 0b2: aload 2
         // 0b3: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readMessage (Lkotlin/reflect/jvm/internal/impl/protobuf/Parser;Lkotlin/reflect/jvm/internal/impl/protobuf/ExtensionRegistryLite;)Lkotlin/reflect/jvm/internal/impl/protobuf/MessageLite;
         // 0b6: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
         // 0bb: pop
         // 0bc: iload 4
         // 0be: istore 3
         // 0bf: goto 024
         // 0c2: iload 3
         // 0c3: istore 5
         // 0c5: iload 3
         // 0c6: istore 6
         // 0c8: iload 3
         // 0c9: istore 7
         // 0cb: aload 0
         // 0cc: aload 0
         // 0cd: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation.bitField0_ I
         // 0d0: bipush 1
         // 0d1: ior
         // 0d2: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation.bitField0_ I
         // 0d5: iload 3
         // 0d6: istore 5
         // 0d8: iload 3
         // 0d9: istore 6
         // 0db: iload 3
         // 0dc: istore 7
         // 0de: aload 0
         // 0df: aload 1
         // 0e0: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readInt32 ()I
         // 0e3: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation.id_ I
         // 0e6: goto 024
         // 0e9: bipush 1
         // 0ea: istore 8
         // 0ec: goto 024
         // 0ef: astore 1
         // 0f0: goto 11d
         // 0f3: astore 1
         // 0f4: iload 6
         // 0f6: istore 5
         // 0f8: new kotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException
         // 0fb: astore 2
         // 0fc: iload 6
         // 0fe: istore 5
         // 100: aload 2
         // 101: aload 1
         // 102: invokevirtual java/io/IOException.getMessage ()Ljava/lang/String;
         // 105: invokespecial kotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException.<init> (Ljava/lang/String;)V
         // 108: iload 6
         // 10a: istore 5
         // 10c: aload 2
         // 10d: aload 0
         // 10e: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException.setUnfinishedMessage (Lkotlin/reflect/jvm/internal/impl/protobuf/MessageLite;)Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;
         // 111: athrow
         // 112: astore 1
         // 113: iload 7
         // 115: istore 5
         // 117: aload 1
         // 118: aload 0
         // 119: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException.setUnfinishedMessage (Lkotlin/reflect/jvm/internal/impl/protobuf/MessageLite;)Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;
         // 11c: athrow
         // 11d: iload 5
         // 11f: bipush 2
         // 120: iand
         // 121: bipush 2
         // 122: if_icmpne 130
         // 125: aload 0
         // 126: aload 0
         // 127: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation.argument_ Ljava/util/List;
         // 12a: invokestatic java/util/Collections.unmodifiableList (Ljava/util/List;)Ljava/util/List;
         // 12d: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation.argument_ Ljava/util/List;
         // 130: aload 10
         // 132: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream.flush ()V
         // 135: aload 0
         // 136: aload 9
         // 138: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/ByteString$Output.toByteString ()Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 13b: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation.unknownFields Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 13e: goto 14d
         // 141: astore 1
         // 142: aload 0
         // 143: aload 9
         // 145: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/ByteString$Output.toByteString ()Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 148: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation.unknownFields Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 14b: aload 1
         // 14c: athrow
         // 14d: aload 0
         // 14e: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation.makeExtensionsImmutable ()V
         // 151: aload 1
         // 152: athrow
         // 153: iload 3
         // 154: bipush 2
         // 155: iand
         // 156: bipush 2
         // 157: if_icmpne 165
         // 15a: aload 0
         // 15b: aload 0
         // 15c: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation.argument_ Ljava/util/List;
         // 15f: invokestatic java/util/Collections.unmodifiableList (Ljava/util/List;)Ljava/util/List;
         // 162: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation.argument_ Ljava/util/List;
         // 165: aload 10
         // 167: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream.flush ()V
         // 16a: aload 0
         // 16b: aload 9
         // 16d: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/ByteString$Output.toByteString ()Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 170: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation.unknownFields Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 173: goto 182
         // 176: astore 1
         // 177: aload 0
         // 178: aload 9
         // 17a: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/ByteString$Output.toByteString ()Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 17d: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation.unknownFields Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 180: aload 1
         // 181: athrow
         // 182: aload 0
         // 183: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation.makeExtensionsImmutable ()V
         // 186: return
         // 187: astore 2
         // 188: goto 135
         // 18b: astore 1
         // 18c: goto 16a
      }

      private Annotation(GeneratedMessageLite.Builder var1) {
         super(var1);
         this.unknownFields = var1.getUnknownFields();
      }

      private Annotation(boolean var1) {
         this.unknownFields = ByteString.EMPTY;
      }

      public static ProtoBuf.Annotation getDefaultInstance() {
         return defaultInstance;
      }

      private void initFields() {
         this.id_ = 0;
         this.argument_ = Collections.emptyList();
      }

      public static ProtoBuf.Annotation.Builder newBuilder() {
         return ProtoBuf.Annotation.Builder.create();
      }

      public static ProtoBuf.Annotation.Builder newBuilder(ProtoBuf.Annotation var0) {
         return newBuilder().mergeFrom(var0);
      }

      public ProtoBuf.Annotation.Argument getArgument(int var1) {
         return this.argument_.get(var1);
      }

      public int getArgumentCount() {
         return this.argument_.size();
      }

      public List<ProtoBuf.Annotation.Argument> getArgumentList() {
         return this.argument_;
      }

      public ProtoBuf.Annotation getDefaultInstanceForType() {
         return defaultInstance;
      }

      public int getId() {
         return this.id_;
      }

      @Override
      public Parser<ProtoBuf.Annotation> getParserForType() {
         return PARSER;
      }

      @Override
      public int getSerializedSize() {
         int var1 = this.memoizedSerializedSize;
         if (var1 != -1) {
            return var1;
         } else {
            var1 = this.bitField0_;
            int var2 = 0;
            if ((var1 & 1) == 1) {
               var1 = CodedOutputStream.computeInt32Size(1, this.id_) + 0;
            } else {
               var1 = 0;
            }

            while (var2 < this.argument_.size()) {
               var1 += CodedOutputStream.computeMessageSize(2, this.argument_.get(var2));
               var2++;
            }

            var1 += this.unknownFields.size();
            this.memoizedSerializedSize = var1;
            return var1;
         }
      }

      public boolean hasId() {
         int var1 = this.bitField0_;
         boolean var2 = true;
         if ((var1 & 1) != 1) {
            var2 = false;
         }

         return var2;
      }

      @Override
      public final boolean isInitialized() {
         byte var1 = this.memoizedIsInitialized;
         if (var1 == 1) {
            return true;
         } else if (var1 == 0) {
            return false;
         } else if (!this.hasId()) {
            this.memoizedIsInitialized = 0;
            return false;
         } else {
            for (int var2 = 0; var2 < this.getArgumentCount(); var2++) {
               if (!this.getArgument(var2).isInitialized()) {
                  this.memoizedIsInitialized = 0;
                  return false;
               }
            }

            this.memoizedIsInitialized = 1;
            return true;
         }
      }

      public ProtoBuf.Annotation.Builder newBuilderForType() {
         return newBuilder();
      }

      public ProtoBuf.Annotation.Builder toBuilder() {
         return newBuilder(this);
      }

      @Override
      public void writeTo(CodedOutputStream var1) throws IOException {
         this.getSerializedSize();
         if ((this.bitField0_ & 1) == 1) {
            var1.writeInt32(1, this.id_);
         }

         for (int var2 = 0; var2 < this.argument_.size(); var2++) {
            var1.writeMessage(2, this.argument_.get(var2));
         }

         var1.writeRawBytes(this.unknownFields);
      }

      public static final class Argument extends GeneratedMessageLite implements ProtoBuf$Annotation$ArgumentOrBuilder {
         public static Parser<ProtoBuf.Annotation.Argument> PARSER = new AbstractParser<ProtoBuf.Annotation.Argument>() {
            public ProtoBuf.Annotation.Argument parsePartialFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws InvalidProtocolBufferException {
               return new ProtoBuf.Annotation.Argument(var1, var2);
            }
         };
         private static final ProtoBuf.Annotation.Argument defaultInstance;
         private int bitField0_;
         private byte memoizedIsInitialized = -1;
         private int memoizedSerializedSize = -1;
         private int nameId_;
         private final ByteString unknownFields;
         private ProtoBuf.Annotation.Argument.Value value_;

         static {
            ProtoBuf.Annotation.Argument var0 = new ProtoBuf.Annotation.Argument(true);
            defaultInstance = var0;
            var0.initFields();
         }

         private Argument(CodedInputStream param1, ExtensionRegistryLite param2) throws InvalidProtocolBufferException {
            // $VF: Couldn't be decompiled
            // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
            // java.lang.RuntimeException: parsing failure!
            //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
            //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
            //
            // Bytecode:
            // 000: aload 0
            // 001: invokespecial kotlin/reflect/jvm/internal/impl/protobuf/GeneratedMessageLite.<init> ()V
            // 004: aload 0
            // 005: bipush -1
            // 006: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation$Argument.memoizedIsInitialized B
            // 009: aload 0
            // 00a: bipush -1
            // 00b: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation$Argument.memoizedSerializedSize I
            // 00e: aload 0
            // 00f: invokespecial kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation$Argument.initFields ()V
            // 012: invokestatic kotlin/reflect/jvm/internal/impl/protobuf/ByteString.newOutput ()Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString$Output;
            // 015: astore 6
            // 017: aload 6
            // 019: bipush 1
            // 01a: invokestatic kotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream.newInstance (Ljava/io/OutputStream;I)Lkotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream;
            // 01d: astore 7
            // 01f: bipush 0
            // 020: istore 3
            // 021: iload 3
            // 022: ifne 0f5
            // 025: aload 1
            // 026: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readTag ()I
            // 029: istore 4
            // 02b: iload 4
            // 02d: ifeq 0af
            // 030: iload 4
            // 032: bipush 8
            // 034: if_icmpeq 09a
            // 037: iload 4
            // 039: bipush 18
            // 03b: if_icmpeq 04e
            // 03e: aload 0
            // 03f: aload 1
            // 040: aload 7
            // 042: aload 2
            // 043: iload 4
            // 045: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation$Argument.parseUnknownField (Lkotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream;Lkotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream;Lkotlin/reflect/jvm/internal/impl/protobuf/ExtensionRegistryLite;I)Z
            // 048: ifne 021
            // 04b: goto 0af
            // 04e: aconst_null
            // 04f: astore 5
            // 051: aload 0
            // 052: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation$Argument.bitField0_ I
            // 055: bipush 2
            // 056: iand
            // 057: bipush 2
            // 058: if_icmpne 064
            // 05b: aload 0
            // 05c: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation$Argument.value_ Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation$Argument$Value;
            // 05f: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation$Argument$Value.toBuilder ()Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation$Argument$Value$Builder;
            // 062: astore 5
            // 064: aload 1
            // 065: getstatic kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation$Argument$Value.PARSER Lkotlin/reflect/jvm/internal/impl/protobuf/Parser;
            // 068: aload 2
            // 069: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readMessage (Lkotlin/reflect/jvm/internal/impl/protobuf/Parser;Lkotlin/reflect/jvm/internal/impl/protobuf/ExtensionRegistryLite;)Lkotlin/reflect/jvm/internal/impl/protobuf/MessageLite;
            // 06c: checkcast kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation$Argument$Value
            // 06f: astore 8
            // 071: aload 0
            // 072: aload 8
            // 074: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation$Argument.value_ Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation$Argument$Value;
            // 077: aload 5
            // 079: ifnull 08d
            // 07c: aload 5
            // 07e: aload 8
            // 080: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation$Argument$Value$Builder.mergeFrom (Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation$Argument$Value;)Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation$Argument$Value$Builder;
            // 083: pop
            // 084: aload 0
            // 085: aload 5
            // 087: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation$Argument$Value$Builder.buildPartial ()Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation$Argument$Value;
            // 08a: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation$Argument.value_ Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation$Argument$Value;
            // 08d: aload 0
            // 08e: aload 0
            // 08f: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation$Argument.bitField0_ I
            // 092: bipush 2
            // 093: ior
            // 094: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation$Argument.bitField0_ I
            // 097: goto 021
            // 09a: aload 0
            // 09b: aload 0
            // 09c: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation$Argument.bitField0_ I
            // 09f: bipush 1
            // 0a0: ior
            // 0a1: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation$Argument.bitField0_ I
            // 0a4: aload 0
            // 0a5: aload 1
            // 0a6: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readInt32 ()I
            // 0a9: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation$Argument.nameId_ I
            // 0ac: goto 021
            // 0af: bipush 1
            // 0b0: istore 3
            // 0b1: goto 021
            // 0b4: astore 1
            // 0b5: goto 0d2
            // 0b8: astore 2
            // 0b9: new kotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException
            // 0bc: astore 1
            // 0bd: aload 1
            // 0be: aload 2
            // 0bf: invokevirtual java/io/IOException.getMessage ()Ljava/lang/String;
            // 0c2: invokespecial kotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException.<init> (Ljava/lang/String;)V
            // 0c5: aload 1
            // 0c6: aload 0
            // 0c7: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException.setUnfinishedMessage (Lkotlin/reflect/jvm/internal/impl/protobuf/MessageLite;)Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;
            // 0ca: athrow
            // 0cb: astore 1
            // 0cc: aload 1
            // 0cd: aload 0
            // 0ce: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException.setUnfinishedMessage (Lkotlin/reflect/jvm/internal/impl/protobuf/MessageLite;)Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;
            // 0d1: athrow
            // 0d2: aload 7
            // 0d4: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream.flush ()V
            // 0d7: aload 0
            // 0d8: aload 6
            // 0da: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/ByteString$Output.toByteString ()Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
            // 0dd: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation$Argument.unknownFields Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
            // 0e0: goto 0ef
            // 0e3: astore 1
            // 0e4: aload 0
            // 0e5: aload 6
            // 0e7: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/ByteString$Output.toByteString ()Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
            // 0ea: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation$Argument.unknownFields Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
            // 0ed: aload 1
            // 0ee: athrow
            // 0ef: aload 0
            // 0f0: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation$Argument.makeExtensionsImmutable ()V
            // 0f3: aload 1
            // 0f4: athrow
            // 0f5: aload 7
            // 0f7: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream.flush ()V
            // 0fa: aload 0
            // 0fb: aload 6
            // 0fd: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/ByteString$Output.toByteString ()Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
            // 100: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation$Argument.unknownFields Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
            // 103: goto 112
            // 106: astore 1
            // 107: aload 0
            // 108: aload 6
            // 10a: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/ByteString$Output.toByteString ()Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
            // 10d: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation$Argument.unknownFields Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
            // 110: aload 1
            // 111: athrow
            // 112: aload 0
            // 113: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation$Argument.makeExtensionsImmutable ()V
            // 116: return
            // 117: astore 2
            // 118: goto 0d7
            // 11b: astore 1
            // 11c: goto 0fa
         }

         private Argument(GeneratedMessageLite.Builder var1) {
            super(var1);
            this.unknownFields = var1.getUnknownFields();
         }

         private Argument(boolean var1) {
            this.unknownFields = ByteString.EMPTY;
         }

         public static ProtoBuf.Annotation.Argument getDefaultInstance() {
            return defaultInstance;
         }

         private void initFields() {
            this.nameId_ = 0;
            this.value_ = ProtoBuf.Annotation.Argument.Value.getDefaultInstance();
         }

         public static ProtoBuf.Annotation.Argument.Builder newBuilder() {
            return ProtoBuf.Annotation.Argument.Builder.create();
         }

         public static ProtoBuf.Annotation.Argument.Builder newBuilder(ProtoBuf.Annotation.Argument var0) {
            return newBuilder().mergeFrom(var0);
         }

         public ProtoBuf.Annotation.Argument getDefaultInstanceForType() {
            return defaultInstance;
         }

         public int getNameId() {
            return this.nameId_;
         }

         @Override
         public Parser<ProtoBuf.Annotation.Argument> getParserForType() {
            return PARSER;
         }

         @Override
         public int getSerializedSize() {
            int var1 = this.memoizedSerializedSize;
            if (var1 != -1) {
               return var1;
            } else {
               var1 = 0;
               if ((this.bitField0_ & 1) == 1) {
                  var1 = 0 + CodedOutputStream.computeInt32Size(1, this.nameId_);
               }

               int var2 = var1;
               if ((this.bitField0_ & 2) == 2) {
                  var2 = var1 + CodedOutputStream.computeMessageSize(2, this.value_);
               }

               var1 = var2 + this.unknownFields.size();
               this.memoizedSerializedSize = var1;
               return var1;
            }
         }

         public ProtoBuf.Annotation.Argument.Value getValue() {
            return this.value_;
         }

         public boolean hasNameId() {
            int var1 = this.bitField0_;
            boolean var2 = true;
            if ((var1 & 1) != 1) {
               var2 = false;
            }

            return var2;
         }

         public boolean hasValue() {
            boolean var1;
            if ((this.bitField0_ & 2) == 2) {
               var1 = true;
            } else {
               var1 = false;
            }

            return var1;
         }

         @Override
         public final boolean isInitialized() {
            byte var1 = this.memoizedIsInitialized;
            if (var1 == 1) {
               return true;
            } else if (var1 == 0) {
               return false;
            } else if (!this.hasNameId()) {
               this.memoizedIsInitialized = 0;
               return false;
            } else if (!this.hasValue()) {
               this.memoizedIsInitialized = 0;
               return false;
            } else if (!this.getValue().isInitialized()) {
               this.memoizedIsInitialized = 0;
               return false;
            } else {
               this.memoizedIsInitialized = 1;
               return true;
            }
         }

         public ProtoBuf.Annotation.Argument.Builder newBuilderForType() {
            return newBuilder();
         }

         public ProtoBuf.Annotation.Argument.Builder toBuilder() {
            return newBuilder(this);
         }

         @Override
         public void writeTo(CodedOutputStream var1) throws IOException {
            this.getSerializedSize();
            if ((this.bitField0_ & 1) == 1) {
               var1.writeInt32(1, this.nameId_);
            }

            if ((this.bitField0_ & 2) == 2) {
               var1.writeMessage(2, this.value_);
            }

            var1.writeRawBytes(this.unknownFields);
         }

         public static final class Builder
            extends GeneratedMessageLite.Builder<ProtoBuf.Annotation.Argument, ProtoBuf.Annotation.Argument.Builder>
            implements ProtoBuf$Annotation$ArgumentOrBuilder {
            private int bitField0_;
            private int nameId_;
            private ProtoBuf.Annotation.Argument.Value value_ = ProtoBuf.Annotation.Argument.Value.getDefaultInstance();

            private Builder() {
               this.maybeForceBuilderInitialization();
            }

            private static ProtoBuf.Annotation.Argument.Builder create() {
               return new ProtoBuf.Annotation.Argument.Builder();
            }

            private void maybeForceBuilderInitialization() {
            }

            public ProtoBuf.Annotation.Argument build() {
               ProtoBuf.Annotation.Argument var1 = this.buildPartial();
               if (var1.isInitialized()) {
                  return var1;
               } else {
                  throw newUninitializedMessageException(var1);
               }
            }

            public ProtoBuf.Annotation.Argument buildPartial() {
               ProtoBuf.Annotation.Argument var4 = new ProtoBuf.Annotation.Argument(this);
               int var3 = this.bitField0_;
               byte var1 = 1;
               if ((var3 & 1) != 1) {
                  var1 = 0;
               }

               var4.nameId_ = this.nameId_;
               int var2 = var1;
               if ((var3 & 2) == 2) {
                  var2 = var1 | 2;
               }

               var4.value_ = this.value_;
               var4.bitField0_ = var2;
               return var4;
            }

            public ProtoBuf.Annotation.Argument.Builder clone() {
               return create().mergeFrom(this.buildPartial());
            }

            public ProtoBuf.Annotation.Argument getDefaultInstanceForType() {
               return ProtoBuf.Annotation.Argument.getDefaultInstance();
            }

            public ProtoBuf.Annotation.Argument.Value getValue() {
               return this.value_;
            }

            public boolean hasNameId() {
               int var1 = this.bitField0_;
               boolean var2 = true;
               if ((var1 & 1) != 1) {
                  var2 = false;
               }

               return var2;
            }

            public boolean hasValue() {
               boolean var1;
               if ((this.bitField0_ & 2) == 2) {
                  var1 = true;
               } else {
                  var1 = false;
               }

               return var1;
            }

            @Override
            public final boolean isInitialized() {
               if (!this.hasNameId()) {
                  return false;
               } else {
                  return !this.hasValue() ? false : this.getValue().isInitialized();
               }
            }

            public ProtoBuf.Annotation.Argument.Builder mergeFrom(ProtoBuf.Annotation.Argument var1) {
               if (var1 == ProtoBuf.Annotation.Argument.getDefaultInstance()) {
                  return this;
               } else {
                  if (var1.hasNameId()) {
                     this.setNameId(var1.getNameId());
                  }

                  if (var1.hasValue()) {
                     this.mergeValue(var1.getValue());
                  }

                  this.setUnknownFields(this.getUnknownFields().concat(var1.unknownFields));
                  return this;
               }
            }

            public ProtoBuf.Annotation.Argument.Builder mergeFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws IOException {
               Object var3 = null;

               label75: {
                  try {
                     var14 = ProtoBuf.Annotation.Argument.PARSER.parsePartialFrom(var1, var2);
                     break label75;
                  } catch (InvalidProtocolBufferException var11) {
                     var13 = var11;
                     var15 = (ProtoBuf.Annotation.Argument)var11.getUnfinishedMessage();
                  } finally {
                     ;
                  }

                  try {
                     throw var13;
                  } finally {
                     if (var15 != null) {
                        this.mergeFrom(var15);
                     }

                     throw var13;
                  }
               }

               if (var14 != null) {
                  this.mergeFrom(var14);
               }

               return this;
            }

            public ProtoBuf.Annotation.Argument.Builder mergeValue(ProtoBuf.Annotation.Argument.Value var1) {
               if ((this.bitField0_ & 2) == 2 && this.value_ != ProtoBuf.Annotation.Argument.Value.getDefaultInstance()) {
                  this.value_ = ProtoBuf.Annotation.Argument.Value.newBuilder(this.value_).mergeFrom(var1).buildPartial();
               } else {
                  this.value_ = var1;
               }

               this.bitField0_ |= 2;
               return this;
            }

            public ProtoBuf.Annotation.Argument.Builder setNameId(int var1) {
               this.bitField0_ |= 1;
               this.nameId_ = var1;
               return this;
            }
         }

         public static final class Value extends GeneratedMessageLite implements ProtoBuf$Annotation$Argument$ValueOrBuilder {
            public static Parser<ProtoBuf.Annotation.Argument.Value> PARSER = new AbstractParser<ProtoBuf.Annotation.Argument.Value>() {
               public ProtoBuf.Annotation.Argument.Value parsePartialFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws InvalidProtocolBufferException {
                  return new ProtoBuf.Annotation.Argument.Value(var1, var2);
               }
            };
            private static final ProtoBuf.Annotation.Argument.Value defaultInstance;
            private ProtoBuf.Annotation annotation_;
            private int arrayDimensionCount_;
            private List<ProtoBuf.Annotation.Argument.Value> arrayElement_;
            private int bitField0_;
            private int classId_;
            private double doubleValue_;
            private int enumValueId_;
            private int flags_;
            private float floatValue_;
            private long intValue_;
            private byte memoizedIsInitialized = -1;
            private int memoizedSerializedSize = -1;
            private int stringValue_;
            private ProtoBuf.Annotation.Argument.Value.Type type_;
            private final ByteString unknownFields;

            static {
               ProtoBuf.Annotation.Argument.Value var0 = new ProtoBuf.Annotation.Argument.Value(true);
               defaultInstance = var0;
               var0.initFields();
            }

            private Value(CodedInputStream param1, ExtensionRegistryLite param2) throws InvalidProtocolBufferException {
               // $VF: Couldn't be decompiled
               // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
               // java.lang.RuntimeException: parsing failure!
               //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
               //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
               //
               // Bytecode:
               // 000: aload 0
               // 001: invokespecial kotlin/reflect/jvm/internal/impl/protobuf/GeneratedMessageLite.<init> ()V
               // 004: aload 0
               // 005: bipush -1
               // 006: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation$Argument$Value.memoizedIsInitialized B
               // 009: aload 0
               // 00a: bipush -1
               // 00b: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation$Argument$Value.memoizedSerializedSize I
               // 00e: aload 0
               // 00f: invokespecial kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation$Argument$Value.initFields ()V
               // 012: invokestatic kotlin/reflect/jvm/internal/impl/protobuf/ByteString.newOutput ()Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString$Output;
               // 015: astore 12
               // 017: aload 12
               // 019: bipush 1
               // 01a: invokestatic kotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream.newInstance (Ljava/io/OutputStream;I)Lkotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream;
               // 01d: astore 13
               // 01f: bipush 0
               // 020: istore 8
               // 022: bipush 0
               // 023: istore 3
               // 024: iload 8
               // 026: ifne 3d3
               // 029: iload 3
               // 02a: istore 5
               // 02c: iload 3
               // 02d: istore 6
               // 02f: iload 3
               // 030: istore 7
               // 032: aload 1
               // 033: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readTag ()I
               // 036: istore 4
               // 038: iload 4
               // 03a: lookupswitch 106 12 0 803 8 695 16 656 29 617 33 577 40 537 48 497 56 457 66 312 74 212 80 171 88 130
               // 0a4: iload 3
               // 0a5: istore 5
               // 0a7: iload 3
               // 0a8: istore 6
               // 0aa: iload 3
               // 0ab: istore 7
               // 0ad: aload 0
               // 0ae: aload 1
               // 0af: aload 13
               // 0b1: aload 2
               // 0b2: iload 4
               // 0b4: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation$Argument$Value.parseUnknownField (Lkotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream;Lkotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream;Lkotlin/reflect/jvm/internal/impl/protobuf/ExtensionRegistryLite;I)Z
               // 0b7: istore 10
               // 0b9: goto 363
               // 0bc: iload 3
               // 0bd: istore 5
               // 0bf: iload 3
               // 0c0: istore 6
               // 0c2: iload 3
               // 0c3: istore 7
               // 0c5: aload 0
               // 0c6: aload 0
               // 0c7: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation$Argument$Value.bitField0_ I
               // 0ca: sipush 256
               // 0cd: ior
               // 0ce: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation$Argument$Value.bitField0_ I
               // 0d1: iload 3
               // 0d2: istore 5
               // 0d4: iload 3
               // 0d5: istore 6
               // 0d7: iload 3
               // 0d8: istore 7
               // 0da: aload 0
               // 0db: aload 1
               // 0dc: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readInt32 ()I
               // 0df: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation$Argument$Value.arrayDimensionCount_ I
               // 0e2: goto 024
               // 0e5: iload 3
               // 0e6: istore 5
               // 0e8: iload 3
               // 0e9: istore 6
               // 0eb: iload 3
               // 0ec: istore 7
               // 0ee: aload 0
               // 0ef: aload 0
               // 0f0: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation$Argument$Value.bitField0_ I
               // 0f3: sipush 512
               // 0f6: ior
               // 0f7: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation$Argument$Value.bitField0_ I
               // 0fa: iload 3
               // 0fb: istore 5
               // 0fd: iload 3
               // 0fe: istore 6
               // 100: iload 3
               // 101: istore 7
               // 103: aload 0
               // 104: aload 1
               // 105: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readInt32 ()I
               // 108: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation$Argument$Value.flags_ I
               // 10b: goto 024
               // 10e: iload 3
               // 10f: istore 4
               // 111: iload 3
               // 112: sipush 256
               // 115: iand
               // 116: sipush 256
               // 119: if_icmpeq 14e
               // 11c: iload 3
               // 11d: istore 5
               // 11f: iload 3
               // 120: istore 6
               // 122: iload 3
               // 123: istore 7
               // 125: new java/util/ArrayList
               // 128: astore 11
               // 12a: iload 3
               // 12b: istore 5
               // 12d: iload 3
               // 12e: istore 6
               // 130: iload 3
               // 131: istore 7
               // 133: aload 11
               // 135: invokespecial java/util/ArrayList.<init> ()V
               // 138: iload 3
               // 139: istore 5
               // 13b: iload 3
               // 13c: istore 6
               // 13e: iload 3
               // 13f: istore 7
               // 141: aload 0
               // 142: aload 11
               // 144: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation$Argument$Value.arrayElement_ Ljava/util/List;
               // 147: iload 3
               // 148: sipush 256
               // 14b: ior
               // 14c: istore 4
               // 14e: iload 4
               // 150: istore 5
               // 152: iload 4
               // 154: istore 6
               // 156: iload 4
               // 158: istore 7
               // 15a: aload 0
               // 15b: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation$Argument$Value.arrayElement_ Ljava/util/List;
               // 15e: aload 1
               // 15f: getstatic kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation$Argument$Value.PARSER Lkotlin/reflect/jvm/internal/impl/protobuf/Parser;
               // 162: aload 2
               // 163: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readMessage (Lkotlin/reflect/jvm/internal/impl/protobuf/Parser;Lkotlin/reflect/jvm/internal/impl/protobuf/ExtensionRegistryLite;)Lkotlin/reflect/jvm/internal/impl/protobuf/MessageLite;
               // 166: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
               // 16b: pop
               // 16c: iload 4
               // 16e: istore 3
               // 16f: goto 024
               // 172: aconst_null
               // 173: astore 11
               // 175: iload 3
               // 176: istore 5
               // 178: iload 3
               // 179: istore 6
               // 17b: iload 3
               // 17c: istore 7
               // 17e: aload 0
               // 17f: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation$Argument$Value.bitField0_ I
               // 182: sipush 128
               // 185: iand
               // 186: sipush 128
               // 189: if_icmpne 19e
               // 18c: iload 3
               // 18d: istore 5
               // 18f: iload 3
               // 190: istore 6
               // 192: iload 3
               // 193: istore 7
               // 195: aload 0
               // 196: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation$Argument$Value.annotation_ Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation;
               // 199: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation.toBuilder ()Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation$Builder;
               // 19c: astore 11
               // 19e: iload 3
               // 19f: istore 5
               // 1a1: iload 3
               // 1a2: istore 6
               // 1a4: iload 3
               // 1a5: istore 7
               // 1a7: aload 1
               // 1a8: getstatic kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation.PARSER Lkotlin/reflect/jvm/internal/impl/protobuf/Parser;
               // 1ab: aload 2
               // 1ac: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readMessage (Lkotlin/reflect/jvm/internal/impl/protobuf/Parser;Lkotlin/reflect/jvm/internal/impl/protobuf/ExtensionRegistryLite;)Lkotlin/reflect/jvm/internal/impl/protobuf/MessageLite;
               // 1af: checkcast kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation
               // 1b2: astore 14
               // 1b4: iload 3
               // 1b5: istore 5
               // 1b7: iload 3
               // 1b8: istore 6
               // 1ba: iload 3
               // 1bb: istore 7
               // 1bd: aload 0
               // 1be: aload 14
               // 1c0: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation$Argument$Value.annotation_ Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation;
               // 1c3: aload 11
               // 1c5: ifnull 1eb
               // 1c8: iload 3
               // 1c9: istore 5
               // 1cb: iload 3
               // 1cc: istore 6
               // 1ce: iload 3
               // 1cf: istore 7
               // 1d1: aload 11
               // 1d3: aload 14
               // 1d5: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation$Builder.mergeFrom (Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation;)Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation$Builder;
               // 1d8: pop
               // 1d9: iload 3
               // 1da: istore 5
               // 1dc: iload 3
               // 1dd: istore 6
               // 1df: iload 3
               // 1e0: istore 7
               // 1e2: aload 0
               // 1e3: aload 11
               // 1e5: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation$Builder.buildPartial ()Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation;
               // 1e8: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation$Argument$Value.annotation_ Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation;
               // 1eb: iload 3
               // 1ec: istore 5
               // 1ee: iload 3
               // 1ef: istore 6
               // 1f1: iload 3
               // 1f2: istore 7
               // 1f4: aload 0
               // 1f5: aload 0
               // 1f6: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation$Argument$Value.bitField0_ I
               // 1f9: sipush 128
               // 1fc: ior
               // 1fd: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation$Argument$Value.bitField0_ I
               // 200: goto 024
               // 203: iload 3
               // 204: istore 5
               // 206: iload 3
               // 207: istore 6
               // 209: iload 3
               // 20a: istore 7
               // 20c: aload 0
               // 20d: aload 0
               // 20e: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation$Argument$Value.bitField0_ I
               // 211: bipush 64
               // 213: ior
               // 214: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation$Argument$Value.bitField0_ I
               // 217: iload 3
               // 218: istore 5
               // 21a: iload 3
               // 21b: istore 6
               // 21d: iload 3
               // 21e: istore 7
               // 220: aload 0
               // 221: aload 1
               // 222: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readInt32 ()I
               // 225: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation$Argument$Value.enumValueId_ I
               // 228: goto 024
               // 22b: iload 3
               // 22c: istore 5
               // 22e: iload 3
               // 22f: istore 6
               // 231: iload 3
               // 232: istore 7
               // 234: aload 0
               // 235: aload 0
               // 236: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation$Argument$Value.bitField0_ I
               // 239: bipush 32
               // 23b: ior
               // 23c: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation$Argument$Value.bitField0_ I
               // 23f: iload 3
               // 240: istore 5
               // 242: iload 3
               // 243: istore 6
               // 245: iload 3
               // 246: istore 7
               // 248: aload 0
               // 249: aload 1
               // 24a: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readInt32 ()I
               // 24d: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation$Argument$Value.classId_ I
               // 250: goto 024
               // 253: iload 3
               // 254: istore 5
               // 256: iload 3
               // 257: istore 6
               // 259: iload 3
               // 25a: istore 7
               // 25c: aload 0
               // 25d: aload 0
               // 25e: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation$Argument$Value.bitField0_ I
               // 261: bipush 16
               // 263: ior
               // 264: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation$Argument$Value.bitField0_ I
               // 267: iload 3
               // 268: istore 5
               // 26a: iload 3
               // 26b: istore 6
               // 26d: iload 3
               // 26e: istore 7
               // 270: aload 0
               // 271: aload 1
               // 272: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readInt32 ()I
               // 275: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation$Argument$Value.stringValue_ I
               // 278: goto 024
               // 27b: iload 3
               // 27c: istore 5
               // 27e: iload 3
               // 27f: istore 6
               // 281: iload 3
               // 282: istore 7
               // 284: aload 0
               // 285: aload 0
               // 286: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation$Argument$Value.bitField0_ I
               // 289: bipush 8
               // 28b: ior
               // 28c: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation$Argument$Value.bitField0_ I
               // 28f: iload 3
               // 290: istore 5
               // 292: iload 3
               // 293: istore 6
               // 295: iload 3
               // 296: istore 7
               // 298: aload 0
               // 299: aload 1
               // 29a: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readDouble ()D
               // 29d: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation$Argument$Value.doubleValue_ D
               // 2a0: goto 024
               // 2a3: iload 3
               // 2a4: istore 5
               // 2a6: iload 3
               // 2a7: istore 6
               // 2a9: iload 3
               // 2aa: istore 7
               // 2ac: aload 0
               // 2ad: aload 0
               // 2ae: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation$Argument$Value.bitField0_ I
               // 2b1: bipush 4
               // 2b2: ior
               // 2b3: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation$Argument$Value.bitField0_ I
               // 2b6: iload 3
               // 2b7: istore 5
               // 2b9: iload 3
               // 2ba: istore 6
               // 2bc: iload 3
               // 2bd: istore 7
               // 2bf: aload 0
               // 2c0: aload 1
               // 2c1: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readFloat ()F
               // 2c4: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation$Argument$Value.floatValue_ F
               // 2c7: goto 024
               // 2ca: iload 3
               // 2cb: istore 5
               // 2cd: iload 3
               // 2ce: istore 6
               // 2d0: iload 3
               // 2d1: istore 7
               // 2d3: aload 0
               // 2d4: aload 0
               // 2d5: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation$Argument$Value.bitField0_ I
               // 2d8: bipush 2
               // 2d9: ior
               // 2da: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation$Argument$Value.bitField0_ I
               // 2dd: iload 3
               // 2de: istore 5
               // 2e0: iload 3
               // 2e1: istore 6
               // 2e3: iload 3
               // 2e4: istore 7
               // 2e6: aload 0
               // 2e7: aload 1
               // 2e8: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readSInt64 ()J
               // 2eb: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation$Argument$Value.intValue_ J
               // 2ee: goto 024
               // 2f1: iload 3
               // 2f2: istore 5
               // 2f4: iload 3
               // 2f5: istore 6
               // 2f7: iload 3
               // 2f8: istore 7
               // 2fa: aload 1
               // 2fb: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readEnum ()I
               // 2fe: istore 9
               // 300: iload 3
               // 301: istore 5
               // 303: iload 3
               // 304: istore 6
               // 306: iload 3
               // 307: istore 7
               // 309: iload 9
               // 30b: invokestatic kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation$Argument$Value$Type.valueOf (I)Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation$Argument$Value$Type;
               // 30e: astore 11
               // 310: aload 11
               // 312: ifnonnull 338
               // 315: iload 3
               // 316: istore 5
               // 318: iload 3
               // 319: istore 6
               // 31b: iload 3
               // 31c: istore 7
               // 31e: aload 13
               // 320: iload 4
               // 322: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream.writeRawVarint32 (I)V
               // 325: iload 3
               // 326: istore 5
               // 328: iload 3
               // 329: istore 6
               // 32b: iload 3
               // 32c: istore 7
               // 32e: aload 13
               // 330: iload 9
               // 332: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream.writeRawVarint32 (I)V
               // 335: goto 024
               // 338: iload 3
               // 339: istore 5
               // 33b: iload 3
               // 33c: istore 6
               // 33e: iload 3
               // 33f: istore 7
               // 341: aload 0
               // 342: aload 0
               // 343: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation$Argument$Value.bitField0_ I
               // 346: bipush 1
               // 347: ior
               // 348: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation$Argument$Value.bitField0_ I
               // 34b: iload 3
               // 34c: istore 5
               // 34e: iload 3
               // 34f: istore 6
               // 351: iload 3
               // 352: istore 7
               // 354: aload 0
               // 355: aload 11
               // 357: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation$Argument$Value.type_ Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation$Argument$Value$Type;
               // 35a: goto 024
               // 35d: bipush 1
               // 35e: istore 8
               // 360: goto 024
               // 363: iload 10
               // 365: ifne 024
               // 368: goto 35d
               // 36b: astore 1
               // 36c: goto 399
               // 36f: astore 1
               // 370: iload 6
               // 372: istore 5
               // 374: new kotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException
               // 377: astore 2
               // 378: iload 6
               // 37a: istore 5
               // 37c: aload 2
               // 37d: aload 1
               // 37e: invokevirtual java/io/IOException.getMessage ()Ljava/lang/String;
               // 381: invokespecial kotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException.<init> (Ljava/lang/String;)V
               // 384: iload 6
               // 386: istore 5
               // 388: aload 2
               // 389: aload 0
               // 38a: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException.setUnfinishedMessage (Lkotlin/reflect/jvm/internal/impl/protobuf/MessageLite;)Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;
               // 38d: athrow
               // 38e: astore 1
               // 38f: iload 7
               // 391: istore 5
               // 393: aload 1
               // 394: aload 0
               // 395: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException.setUnfinishedMessage (Lkotlin/reflect/jvm/internal/impl/protobuf/MessageLite;)Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;
               // 398: athrow
               // 399: iload 5
               // 39b: sipush 256
               // 39e: iand
               // 39f: sipush 256
               // 3a2: if_icmpne 3b0
               // 3a5: aload 0
               // 3a6: aload 0
               // 3a7: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation$Argument$Value.arrayElement_ Ljava/util/List;
               // 3aa: invokestatic java/util/Collections.unmodifiableList (Ljava/util/List;)Ljava/util/List;
               // 3ad: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation$Argument$Value.arrayElement_ Ljava/util/List;
               // 3b0: aload 13
               // 3b2: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream.flush ()V
               // 3b5: aload 0
               // 3b6: aload 12
               // 3b8: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/ByteString$Output.toByteString ()Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
               // 3bb: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation$Argument$Value.unknownFields Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
               // 3be: goto 3cd
               // 3c1: astore 1
               // 3c2: aload 0
               // 3c3: aload 12
               // 3c5: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/ByteString$Output.toByteString ()Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
               // 3c8: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation$Argument$Value.unknownFields Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
               // 3cb: aload 1
               // 3cc: athrow
               // 3cd: aload 0
               // 3ce: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation$Argument$Value.makeExtensionsImmutable ()V
               // 3d1: aload 1
               // 3d2: athrow
               // 3d3: iload 3
               // 3d4: sipush 256
               // 3d7: iand
               // 3d8: sipush 256
               // 3db: if_icmpne 3e9
               // 3de: aload 0
               // 3df: aload 0
               // 3e0: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation$Argument$Value.arrayElement_ Ljava/util/List;
               // 3e3: invokestatic java/util/Collections.unmodifiableList (Ljava/util/List;)Ljava/util/List;
               // 3e6: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation$Argument$Value.arrayElement_ Ljava/util/List;
               // 3e9: aload 13
               // 3eb: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream.flush ()V
               // 3ee: aload 0
               // 3ef: aload 12
               // 3f1: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/ByteString$Output.toByteString ()Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
               // 3f4: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation$Argument$Value.unknownFields Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
               // 3f7: goto 406
               // 3fa: astore 1
               // 3fb: aload 0
               // 3fc: aload 12
               // 3fe: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/ByteString$Output.toByteString ()Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
               // 401: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation$Argument$Value.unknownFields Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
               // 404: aload 1
               // 405: athrow
               // 406: aload 0
               // 407: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation$Argument$Value.makeExtensionsImmutable ()V
               // 40a: return
               // 40b: astore 2
               // 40c: goto 3b5
               // 40f: astore 1
               // 410: goto 3ee
            }

            private Value(GeneratedMessageLite.Builder var1) {
               super(var1);
               this.unknownFields = var1.getUnknownFields();
            }

            private Value(boolean var1) {
               this.unknownFields = ByteString.EMPTY;
            }

            public static ProtoBuf.Annotation.Argument.Value getDefaultInstance() {
               return defaultInstance;
            }

            private void initFields() {
               this.type_ = ProtoBuf.Annotation.Argument.Value.Type.BYTE;
               this.intValue_ = 0L;
               this.floatValue_ = 0.0F;
               this.doubleValue_ = 0.0;
               this.stringValue_ = 0;
               this.classId_ = 0;
               this.enumValueId_ = 0;
               this.annotation_ = ProtoBuf.Annotation.getDefaultInstance();
               this.arrayElement_ = Collections.emptyList();
               this.arrayDimensionCount_ = 0;
               this.flags_ = 0;
            }

            public static ProtoBuf.Annotation.Argument.Value.Builder newBuilder() {
               return ProtoBuf.Annotation.Argument.Value.Builder.create();
            }

            public static ProtoBuf.Annotation.Argument.Value.Builder newBuilder(ProtoBuf.Annotation.Argument.Value var0) {
               return newBuilder().mergeFrom(var0);
            }

            public ProtoBuf.Annotation getAnnotation() {
               return this.annotation_;
            }

            public int getArrayDimensionCount() {
               return this.arrayDimensionCount_;
            }

            public ProtoBuf.Annotation.Argument.Value getArrayElement(int var1) {
               return this.arrayElement_.get(var1);
            }

            public int getArrayElementCount() {
               return this.arrayElement_.size();
            }

            public List<ProtoBuf.Annotation.Argument.Value> getArrayElementList() {
               return this.arrayElement_;
            }

            public int getClassId() {
               return this.classId_;
            }

            public ProtoBuf.Annotation.Argument.Value getDefaultInstanceForType() {
               return defaultInstance;
            }

            public double getDoubleValue() {
               return this.doubleValue_;
            }

            public int getEnumValueId() {
               return this.enumValueId_;
            }

            public int getFlags() {
               return this.flags_;
            }

            public float getFloatValue() {
               return this.floatValue_;
            }

            public long getIntValue() {
               return this.intValue_;
            }

            @Override
            public Parser<ProtoBuf.Annotation.Argument.Value> getParserForType() {
               return PARSER;
            }

            @Override
            public int getSerializedSize() {
               int var1 = this.memoizedSerializedSize;
               if (var1 != -1) {
                  return var1;
               } else {
                  var1 = this.bitField0_;
                  byte var4 = 0;
                  if ((var1 & 1) == 1) {
                     var1 = CodedOutputStream.computeEnumSize(1, this.type_.getNumber()) + 0;
                  } else {
                     var1 = 0;
                  }

                  int var2 = var1;
                  if ((this.bitField0_ & 2) == 2) {
                     var2 = var1 + CodedOutputStream.computeSInt64Size(2, this.intValue_);
                  }

                  var1 = var2;
                  if ((this.bitField0_ & 4) == 4) {
                     var1 = var2 + CodedOutputStream.computeFloatSize(3, this.floatValue_);
                  }

                  var2 = var1;
                  if ((this.bitField0_ & 8) == 8) {
                     var2 = var1 + CodedOutputStream.computeDoubleSize(4, this.doubleValue_);
                  }

                  int var3 = var2;
                  if ((this.bitField0_ & 16) == 16) {
                     var3 = var2 + CodedOutputStream.computeInt32Size(5, this.stringValue_);
                  }

                  var1 = var3;
                  if ((this.bitField0_ & 32) == 32) {
                     var1 = var3 + CodedOutputStream.computeInt32Size(6, this.classId_);
                  }

                  var2 = var1;
                  if ((this.bitField0_ & 64) == 64) {
                     var2 = var1 + CodedOutputStream.computeInt32Size(7, this.enumValueId_);
                  }

                  var1 = var2;
                  var3 = var4;
                  if ((this.bitField0_ & 128) == 128) {
                     var1 = var2 + CodedOutputStream.computeMessageSize(8, this.annotation_);
                     var3 = var4;
                  }

                  while (var3 < this.arrayElement_.size()) {
                     var1 += CodedOutputStream.computeMessageSize(9, this.arrayElement_.get(var3));
                     var3++;
                  }

                  var2 = var1;
                  if ((this.bitField0_ & 512) == 512) {
                     var2 = var1 + CodedOutputStream.computeInt32Size(10, this.flags_);
                  }

                  var1 = var2;
                  if ((this.bitField0_ & 256) == 256) {
                     var1 = var2 + CodedOutputStream.computeInt32Size(11, this.arrayDimensionCount_);
                  }

                  var1 += this.unknownFields.size();
                  this.memoizedSerializedSize = var1;
                  return var1;
               }
            }

            public int getStringValue() {
               return this.stringValue_;
            }

            public ProtoBuf.Annotation.Argument.Value.Type getType() {
               return this.type_;
            }

            public boolean hasAnnotation() {
               boolean var1;
               if ((this.bitField0_ & 128) == 128) {
                  var1 = true;
               } else {
                  var1 = false;
               }

               return var1;
            }

            public boolean hasArrayDimensionCount() {
               boolean var1;
               if ((this.bitField0_ & 256) == 256) {
                  var1 = true;
               } else {
                  var1 = false;
               }

               return var1;
            }

            public boolean hasClassId() {
               boolean var1;
               if ((this.bitField0_ & 32) == 32) {
                  var1 = true;
               } else {
                  var1 = false;
               }

               return var1;
            }

            public boolean hasDoubleValue() {
               boolean var1;
               if ((this.bitField0_ & 8) == 8) {
                  var1 = true;
               } else {
                  var1 = false;
               }

               return var1;
            }

            public boolean hasEnumValueId() {
               boolean var1;
               if ((this.bitField0_ & 64) == 64) {
                  var1 = true;
               } else {
                  var1 = false;
               }

               return var1;
            }

            public boolean hasFlags() {
               boolean var1;
               if ((this.bitField0_ & 512) == 512) {
                  var1 = true;
               } else {
                  var1 = false;
               }

               return var1;
            }

            public boolean hasFloatValue() {
               boolean var1;
               if ((this.bitField0_ & 4) == 4) {
                  var1 = true;
               } else {
                  var1 = false;
               }

               return var1;
            }

            public boolean hasIntValue() {
               boolean var1;
               if ((this.bitField0_ & 2) == 2) {
                  var1 = true;
               } else {
                  var1 = false;
               }

               return var1;
            }

            public boolean hasStringValue() {
               boolean var1;
               if ((this.bitField0_ & 16) == 16) {
                  var1 = true;
               } else {
                  var1 = false;
               }

               return var1;
            }

            public boolean hasType() {
               int var1 = this.bitField0_;
               boolean var2 = true;
               if ((var1 & 1) != 1) {
                  var2 = false;
               }

               return var2;
            }

            @Override
            public final boolean isInitialized() {
               byte var1 = this.memoizedIsInitialized;
               if (var1 == 1) {
                  return true;
               } else if (var1 == 0) {
                  return false;
               } else if (this.hasAnnotation() && !this.getAnnotation().isInitialized()) {
                  this.memoizedIsInitialized = 0;
                  return false;
               } else {
                  for (int var2 = 0; var2 < this.getArrayElementCount(); var2++) {
                     if (!this.getArrayElement(var2).isInitialized()) {
                        this.memoizedIsInitialized = 0;
                        return false;
                     }
                  }

                  this.memoizedIsInitialized = 1;
                  return true;
               }
            }

            public ProtoBuf.Annotation.Argument.Value.Builder newBuilderForType() {
               return newBuilder();
            }

            public ProtoBuf.Annotation.Argument.Value.Builder toBuilder() {
               return newBuilder(this);
            }

            @Override
            public void writeTo(CodedOutputStream var1) throws IOException {
               this.getSerializedSize();
               if ((this.bitField0_ & 1) == 1) {
                  var1.writeEnum(1, this.type_.getNumber());
               }

               if ((this.bitField0_ & 2) == 2) {
                  var1.writeSInt64(2, this.intValue_);
               }

               if ((this.bitField0_ & 4) == 4) {
                  var1.writeFloat(3, this.floatValue_);
               }

               if ((this.bitField0_ & 8) == 8) {
                  var1.writeDouble(4, this.doubleValue_);
               }

               if ((this.bitField0_ & 16) == 16) {
                  var1.writeInt32(5, this.stringValue_);
               }

               if ((this.bitField0_ & 32) == 32) {
                  var1.writeInt32(6, this.classId_);
               }

               if ((this.bitField0_ & 64) == 64) {
                  var1.writeInt32(7, this.enumValueId_);
               }

               if ((this.bitField0_ & 128) == 128) {
                  var1.writeMessage(8, this.annotation_);
               }

               for (int var2 = 0; var2 < this.arrayElement_.size(); var2++) {
                  var1.writeMessage(9, this.arrayElement_.get(var2));
               }

               if ((this.bitField0_ & 512) == 512) {
                  var1.writeInt32(10, this.flags_);
               }

               if ((this.bitField0_ & 256) == 256) {
                  var1.writeInt32(11, this.arrayDimensionCount_);
               }

               var1.writeRawBytes(this.unknownFields);
            }

            public static final class Builder
               extends GeneratedMessageLite.Builder<ProtoBuf.Annotation.Argument.Value, ProtoBuf.Annotation.Argument.Value.Builder>
               implements ProtoBuf$Annotation$Argument$ValueOrBuilder {
               private ProtoBuf.Annotation annotation_;
               private int arrayDimensionCount_;
               private List<ProtoBuf.Annotation.Argument.Value> arrayElement_;
               private int bitField0_;
               private int classId_;
               private double doubleValue_;
               private int enumValueId_;
               private int flags_;
               private float floatValue_;
               private long intValue_;
               private int stringValue_;
               private ProtoBuf.Annotation.Argument.Value.Type type_ = ProtoBuf.Annotation.Argument.Value.Type.BYTE;

               private Builder() {
                  this.annotation_ = ProtoBuf.Annotation.getDefaultInstance();
                  this.arrayElement_ = Collections.emptyList();
                  this.maybeForceBuilderInitialization();
               }

               private static ProtoBuf.Annotation.Argument.Value.Builder create() {
                  return new ProtoBuf.Annotation.Argument.Value.Builder();
               }

               private void ensureArrayElementIsMutable() {
                  if ((this.bitField0_ & 256) != 256) {
                     this.arrayElement_ = new ArrayList<>(this.arrayElement_);
                     this.bitField0_ |= 256;
                  }
               }

               private void maybeForceBuilderInitialization() {
               }

               public ProtoBuf.Annotation.Argument.Value build() {
                  ProtoBuf.Annotation.Argument.Value var1 = this.buildPartial();
                  if (var1.isInitialized()) {
                     return var1;
                  } else {
                     throw newUninitializedMessageException(var1);
                  }
               }

               public ProtoBuf.Annotation.Argument.Value buildPartial() {
                  ProtoBuf.Annotation.Argument.Value var4 = new ProtoBuf.Annotation.Argument.Value(this);
                  int var3 = this.bitField0_;
                  int var2 = 1;
                  if ((var3 & 1) != 1) {
                     var2 = 0;
                  }

                  var4.type_ = this.type_;
                  int var1 = var2;
                  if ((var3 & 2) == 2) {
                     var1 = var2 | 2;
                  }

                  var4.intValue_ = this.intValue_;
                  var2 = var1;
                  if ((var3 & 4) == 4) {
                     var2 = var1 | 4;
                  }

                  var4.floatValue_ = this.floatValue_;
                  var1 = var2;
                  if ((var3 & 8) == 8) {
                     var1 = var2 | 8;
                  }

                  var4.doubleValue_ = this.doubleValue_;
                  var2 = var1;
                  if ((var3 & 16) == 16) {
                     var2 = var1 | 16;
                  }

                  var4.stringValue_ = this.stringValue_;
                  var1 = var2;
                  if ((var3 & 32) == 32) {
                     var1 = var2 | 32;
                  }

                  var4.classId_ = this.classId_;
                  var2 = var1;
                  if ((var3 & 64) == 64) {
                     var2 = var1 | 64;
                  }

                  var4.enumValueId_ = this.enumValueId_;
                  var1 = var2;
                  if ((var3 & 128) == 128) {
                     var1 = var2 | 128;
                  }

                  var4.annotation_ = this.annotation_;
                  if ((this.bitField0_ & 256) == 256) {
                     this.arrayElement_ = Collections.unmodifiableList(this.arrayElement_);
                     this.bitField0_ &= -257;
                  }

                  var4.arrayElement_ = this.arrayElement_;
                  var2 = var1;
                  if ((var3 & 512) == 512) {
                     var2 = var1 | 256;
                  }

                  var4.arrayDimensionCount_ = this.arrayDimensionCount_;
                  var1 = var2;
                  if ((var3 & 1024) == 1024) {
                     var1 = var2 | 512;
                  }

                  var4.flags_ = this.flags_;
                  var4.bitField0_ = var1;
                  return var4;
               }

               public ProtoBuf.Annotation.Argument.Value.Builder clone() {
                  return create().mergeFrom(this.buildPartial());
               }

               public ProtoBuf.Annotation getAnnotation() {
                  return this.annotation_;
               }

               public ProtoBuf.Annotation.Argument.Value getArrayElement(int var1) {
                  return this.arrayElement_.get(var1);
               }

               public int getArrayElementCount() {
                  return this.arrayElement_.size();
               }

               public ProtoBuf.Annotation.Argument.Value getDefaultInstanceForType() {
                  return ProtoBuf.Annotation.Argument.Value.getDefaultInstance();
               }

               public boolean hasAnnotation() {
                  boolean var1;
                  if ((this.bitField0_ & 128) == 128) {
                     var1 = true;
                  } else {
                     var1 = false;
                  }

                  return var1;
               }

               @Override
               public final boolean isInitialized() {
                  if (this.hasAnnotation() && !this.getAnnotation().isInitialized()) {
                     return false;
                  } else {
                     for (int var1 = 0; var1 < this.getArrayElementCount(); var1++) {
                        if (!this.getArrayElement(var1).isInitialized()) {
                           return false;
                        }
                     }

                     return true;
                  }
               }

               public ProtoBuf.Annotation.Argument.Value.Builder mergeAnnotation(ProtoBuf.Annotation var1) {
                  if ((this.bitField0_ & 128) == 128 && this.annotation_ != ProtoBuf.Annotation.getDefaultInstance()) {
                     this.annotation_ = ProtoBuf.Annotation.newBuilder(this.annotation_).mergeFrom(var1).buildPartial();
                  } else {
                     this.annotation_ = var1;
                  }

                  this.bitField0_ |= 128;
                  return this;
               }

               public ProtoBuf.Annotation.Argument.Value.Builder mergeFrom(ProtoBuf.Annotation.Argument.Value var1) {
                  if (var1 == ProtoBuf.Annotation.Argument.Value.getDefaultInstance()) {
                     return this;
                  } else {
                     if (var1.hasType()) {
                        this.setType(var1.getType());
                     }

                     if (var1.hasIntValue()) {
                        this.setIntValue(var1.getIntValue());
                     }

                     if (var1.hasFloatValue()) {
                        this.setFloatValue(var1.getFloatValue());
                     }

                     if (var1.hasDoubleValue()) {
                        this.setDoubleValue(var1.getDoubleValue());
                     }

                     if (var1.hasStringValue()) {
                        this.setStringValue(var1.getStringValue());
                     }

                     if (var1.hasClassId()) {
                        this.setClassId(var1.getClassId());
                     }

                     if (var1.hasEnumValueId()) {
                        this.setEnumValueId(var1.getEnumValueId());
                     }

                     if (var1.hasAnnotation()) {
                        this.mergeAnnotation(var1.getAnnotation());
                     }

                     if (!var1.arrayElement_.isEmpty()) {
                        if (this.arrayElement_.isEmpty()) {
                           this.arrayElement_ = var1.arrayElement_;
                           this.bitField0_ &= -257;
                        } else {
                           this.ensureArrayElementIsMutable();
                           this.arrayElement_.addAll(var1.arrayElement_);
                        }
                     }

                     if (var1.hasArrayDimensionCount()) {
                        this.setArrayDimensionCount(var1.getArrayDimensionCount());
                     }

                     if (var1.hasFlags()) {
                        this.setFlags(var1.getFlags());
                     }

                     this.setUnknownFields(this.getUnknownFields().concat(var1.unknownFields));
                     return this;
                  }
               }

               // $VF: Could not inline inconsistent finally blocks
               // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
               public ProtoBuf.Annotation.Argument.Value.Builder mergeFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws IOException {
                  Object var3 = null;

                  label81: {
                     label76: {
                        try {
                           try {
                              var14 = ProtoBuf.Annotation.Argument.Value.PARSER.parsePartialFrom(var1, var2);
                              break label81;
                           } catch (InvalidProtocolBufferException var11) {
                              var16 = var11;
                              var13 = (ProtoBuf.Annotation.Argument.Value)var11.getUnfinishedMessage();
                           }
                        } catch (Throwable var12) {
                           var15 = (ProtoBuf.Annotation.Argument.Value)var3;
                           var3 = var12;
                           break label76;
                        }

                        label71:
                        try {
                           throw var16;
                        } catch (Throwable var10) {
                           var3 = var10;
                           var15 = var13;
                           break label71;
                        }
                     }

                     if (var15 != null) {
                        this.mergeFrom(var15);
                     }

                     throw var3;
                  }

                  if (var14 != null) {
                     this.mergeFrom(var14);
                  }

                  return this;
               }

               public ProtoBuf.Annotation.Argument.Value.Builder setArrayDimensionCount(int var1) {
                  this.bitField0_ |= 512;
                  this.arrayDimensionCount_ = var1;
                  return this;
               }

               public ProtoBuf.Annotation.Argument.Value.Builder setClassId(int var1) {
                  this.bitField0_ |= 32;
                  this.classId_ = var1;
                  return this;
               }

               public ProtoBuf.Annotation.Argument.Value.Builder setDoubleValue(double var1) {
                  this.bitField0_ |= 8;
                  this.doubleValue_ = var1;
                  return this;
               }

               public ProtoBuf.Annotation.Argument.Value.Builder setEnumValueId(int var1) {
                  this.bitField0_ |= 64;
                  this.enumValueId_ = var1;
                  return this;
               }

               public ProtoBuf.Annotation.Argument.Value.Builder setFlags(int var1) {
                  this.bitField0_ |= 1024;
                  this.flags_ = var1;
                  return this;
               }

               public ProtoBuf.Annotation.Argument.Value.Builder setFloatValue(float var1) {
                  this.bitField0_ |= 4;
                  this.floatValue_ = var1;
                  return this;
               }

               public ProtoBuf.Annotation.Argument.Value.Builder setIntValue(long var1) {
                  this.bitField0_ |= 2;
                  this.intValue_ = var1;
                  return this;
               }

               public ProtoBuf.Annotation.Argument.Value.Builder setStringValue(int var1) {
                  this.bitField0_ |= 16;
                  this.stringValue_ = var1;
                  return this;
               }

               public ProtoBuf.Annotation.Argument.Value.Builder setType(ProtoBuf.Annotation.Argument.Value.Type var1) {
                  Objects.requireNonNull(var1);
                  this.bitField0_ |= 1;
                  this.type_ = var1;
                  return this;
               }
            }

            public static enum Type implements Internal.EnumLite {
               ANNOTATION,
               ARRAY,
               BOOLEAN,
               BYTE,
               CHAR,
               CLASS,
               DOUBLE,
               ENUM,
               FLOAT,
               INT,
               LONG,
               SHORT,
               STRING;

               private static final ProtoBuf.Annotation.Argument.Value.Type[] $VALUES;
               private static Internal.EnumLiteMap<ProtoBuf.Annotation.Argument.Value.Type> internalValueMap = new Internal.EnumLiteMap<ProtoBuf.Annotation.Argument.Value.Type>() {
                  public ProtoBuf.Annotation.Argument.Value.Type findValueByNumber(int var1) {
                     return ProtoBuf.Annotation.Argument.Value.Type.valueOf(var1);
                  }
               };
               private final int value;

               // $VF: Failed to inline enum fields
               // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
               static {
                  ProtoBuf.Annotation.Argument.Value.Type var9 = new ProtoBuf.Annotation.Argument.Value.Type(0, 0);
                  BYTE = var9;
                  ProtoBuf.Annotation.Argument.Value.Type var10 = new ProtoBuf.Annotation.Argument.Value.Type(1, 1);
                  CHAR = var10;
                  ProtoBuf.Annotation.Argument.Value.Type var0 = new ProtoBuf.Annotation.Argument.Value.Type(2, 2);
                  SHORT = var0;
                  ProtoBuf.Annotation.Argument.Value.Type var3 = new ProtoBuf.Annotation.Argument.Value.Type(3, 3);
                  INT = var3;
                  ProtoBuf.Annotation.Argument.Value.Type var1 = new ProtoBuf.Annotation.Argument.Value.Type(4, 4);
                  LONG = var1;
                  ProtoBuf.Annotation.Argument.Value.Type var8 = new ProtoBuf.Annotation.Argument.Value.Type(5, 5);
                  FLOAT = var8;
                  ProtoBuf.Annotation.Argument.Value.Type var4 = new ProtoBuf.Annotation.Argument.Value.Type(6, 6);
                  DOUBLE = var4;
                  ProtoBuf.Annotation.Argument.Value.Type var7 = new ProtoBuf.Annotation.Argument.Value.Type(7, 7);
                  BOOLEAN = var7;
                  ProtoBuf.Annotation.Argument.Value.Type var6 = new ProtoBuf.Annotation.Argument.Value.Type(8, 8);
                  STRING = var6;
                  ProtoBuf.Annotation.Argument.Value.Type var2 = new ProtoBuf.Annotation.Argument.Value.Type(9, 9);
                  CLASS = var2;
                  ProtoBuf.Annotation.Argument.Value.Type var12 = new ProtoBuf.Annotation.Argument.Value.Type(10, 10);
                  ENUM = var12;
                  ProtoBuf.Annotation.Argument.Value.Type var5 = new ProtoBuf.Annotation.Argument.Value.Type(11, 11);
                  ANNOTATION = var5;
                  ProtoBuf.Annotation.Argument.Value.Type var11 = new ProtoBuf.Annotation.Argument.Value.Type(12, 12);
                  ARRAY = var11;
                  $VALUES = new ProtoBuf.Annotation.Argument.Value.Type[]{var9, var10, var0, var3, var1, var8, var4, var7, var6, var2, var12, var5, var11};
               }

               private Type(int var3, int var4) {
                  this.value = var4;
               }

               public static ProtoBuf.Annotation.Argument.Value.Type valueOf(int var0) {
                  switch (var0) {
                     case 0:
                        return BYTE;
                     case 1:
                        return CHAR;
                     case 2:
                        return SHORT;
                     case 3:
                        return INT;
                     case 4:
                        return LONG;
                     case 5:
                        return FLOAT;
                     case 6:
                        return DOUBLE;
                     case 7:
                        return BOOLEAN;
                     case 8:
                        return STRING;
                     case 9:
                        return CLASS;
                     case 10:
                        return ENUM;
                     case 11:
                        return ANNOTATION;
                     case 12:
                        return ARRAY;
                     default:
                        return null;
                  }
               }

               @Override
               public final int getNumber() {
                  return this.value;
               }
            }
         }
      }

      public static final class Builder
         extends GeneratedMessageLite.Builder<ProtoBuf.Annotation, ProtoBuf.Annotation.Builder>
         implements ProtoBuf$AnnotationOrBuilder {
         private List<ProtoBuf.Annotation.Argument> argument_ = Collections.emptyList();
         private int bitField0_;
         private int id_;

         private Builder() {
            this.maybeForceBuilderInitialization();
         }

         private static ProtoBuf.Annotation.Builder create() {
            return new ProtoBuf.Annotation.Builder();
         }

         private void ensureArgumentIsMutable() {
            if ((this.bitField0_ & 2) != 2) {
               this.argument_ = new ArrayList<>(this.argument_);
               this.bitField0_ |= 2;
            }
         }

         private void maybeForceBuilderInitialization() {
         }

         public ProtoBuf.Annotation build() {
            ProtoBuf.Annotation var1 = this.buildPartial();
            if (var1.isInitialized()) {
               return var1;
            } else {
               throw newUninitializedMessageException(var1);
            }
         }

         public ProtoBuf.Annotation buildPartial() {
            ProtoBuf.Annotation var3 = new ProtoBuf.Annotation(this);
            int var2 = this.bitField0_;
            byte var1 = 1;
            if ((var2 & 1) != 1) {
               var1 = 0;
            }

            var3.id_ = this.id_;
            if ((this.bitField0_ & 2) == 2) {
               this.argument_ = Collections.unmodifiableList(this.argument_);
               this.bitField0_ &= -3;
            }

            var3.argument_ = this.argument_;
            var3.bitField0_ = var1;
            return var3;
         }

         public ProtoBuf.Annotation.Builder clone() {
            return create().mergeFrom(this.buildPartial());
         }

         public ProtoBuf.Annotation.Argument getArgument(int var1) {
            return this.argument_.get(var1);
         }

         public int getArgumentCount() {
            return this.argument_.size();
         }

         public ProtoBuf.Annotation getDefaultInstanceForType() {
            return ProtoBuf.Annotation.getDefaultInstance();
         }

         public boolean hasId() {
            int var1 = this.bitField0_;
            boolean var2 = true;
            if ((var1 & 1) != 1) {
               var2 = false;
            }

            return var2;
         }

         @Override
         public final boolean isInitialized() {
            if (!this.hasId()) {
               return false;
            } else {
               for (int var1 = 0; var1 < this.getArgumentCount(); var1++) {
                  if (!this.getArgument(var1).isInitialized()) {
                     return false;
                  }
               }

               return true;
            }
         }

         public ProtoBuf.Annotation.Builder mergeFrom(ProtoBuf.Annotation var1) {
            if (var1 == ProtoBuf.Annotation.getDefaultInstance()) {
               return this;
            } else {
               if (var1.hasId()) {
                  this.setId(var1.getId());
               }

               if (!var1.argument_.isEmpty()) {
                  if (this.argument_.isEmpty()) {
                     this.argument_ = var1.argument_;
                     this.bitField0_ &= -3;
                  } else {
                     this.ensureArgumentIsMutable();
                     this.argument_.addAll(var1.argument_);
                  }
               }

               this.setUnknownFields(this.getUnknownFields().concat(var1.unknownFields));
               return this;
            }
         }

         public ProtoBuf.Annotation.Builder mergeFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws IOException {
            Object var3 = null;

            label75: {
               try {
                  var14 = ProtoBuf.Annotation.PARSER.parsePartialFrom(var1, var2);
                  break label75;
               } catch (InvalidProtocolBufferException var11) {
                  var15 = var11;
                  var13 = (ProtoBuf.Annotation)var11.getUnfinishedMessage();
               } finally {
                  ;
               }

               try {
                  throw var15;
               } finally {
                  if (var13 != null) {
                     this.mergeFrom(var13);
                  }

                  throw var15;
               }
            }

            if (var14 != null) {
               this.mergeFrom(var14);
            }

            return this;
         }

         public ProtoBuf.Annotation.Builder setId(int var1) {
            this.bitField0_ |= 1;
            this.id_ = var1;
            return this;
         }
      }
   }

   public static final class Class extends GeneratedMessageLite.ExtendableMessage<ProtoBuf.Class> implements ProtoBuf$ClassOrBuilder {
      public static Parser<ProtoBuf.Class> PARSER = new AbstractParser<ProtoBuf.Class>() {
         public ProtoBuf.Class parsePartialFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws InvalidProtocolBufferException {
            return new ProtoBuf.Class(var1, var2);
         }
      };
      private static final ProtoBuf.Class defaultInstance;
      private int bitField0_;
      private int companionObjectName_;
      private List<ProtoBuf.Constructor> constructor_;
      private List<ProtoBuf.EnumEntry> enumEntry_;
      private int flags_;
      private int fqName_;
      private List<ProtoBuf.Function> function_;
      private int inlineClassUnderlyingPropertyName_;
      private int inlineClassUnderlyingTypeId_;
      private ProtoBuf.Type inlineClassUnderlyingType_;
      private byte memoizedIsInitialized;
      private int memoizedSerializedSize;
      private int nestedClassNameMemoizedSerializedSize;
      private List<Integer> nestedClassName_;
      private List<ProtoBuf.Property> property_;
      private int sealedSubclassFqNameMemoizedSerializedSize;
      private List<Integer> sealedSubclassFqName_;
      private int supertypeIdMemoizedSerializedSize = -1;
      private List<Integer> supertypeId_;
      private List<ProtoBuf.Type> supertype_;
      private List<ProtoBuf.TypeAlias> typeAlias_;
      private List<ProtoBuf.TypeParameter> typeParameter_;
      private ProtoBuf.TypeTable typeTable_;
      private final ByteString unknownFields;
      private ProtoBuf.VersionRequirementTable versionRequirementTable_;
      private List<Integer> versionRequirement_;

      static {
         ProtoBuf.Class var0 = new ProtoBuf.Class(true);
         defaultInstance = var0;
         var0.initFields();
      }

      private Class(CodedInputStream param1, ExtensionRegistryLite param2) throws InvalidProtocolBufferException {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         // java.lang.RuntimeException: parsing failure!
         //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
         //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
         //
         // Bytecode:
         // 000: aload 0
         // 001: invokespecial kotlin/reflect/jvm/internal/impl/protobuf/GeneratedMessageLite$ExtendableMessage.<init> ()V
         // 004: aload 0
         // 005: bipush -1
         // 006: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.supertypeIdMemoizedSerializedSize I
         // 009: aload 0
         // 00a: bipush -1
         // 00b: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.nestedClassNameMemoizedSerializedSize I
         // 00e: aload 0
         // 00f: bipush -1
         // 010: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.sealedSubclassFqNameMemoizedSerializedSize I
         // 013: aload 0
         // 014: bipush -1
         // 015: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.memoizedIsInitialized B
         // 018: aload 0
         // 019: bipush -1
         // 01a: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.memoizedSerializedSize I
         // 01d: aload 0
         // 01e: invokespecial kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.initFields ()V
         // 021: invokestatic kotlin/reflect/jvm/internal/impl/protobuf/ByteString.newOutput ()Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString$Output;
         // 024: astore 14
         // 026: aload 14
         // 028: bipush 1
         // 029: invokestatic kotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream.newInstance (Ljava/io/OutputStream;I)Lkotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream;
         // 02c: astore 15
         // 02e: bipush 0
         // 02f: istore 8
         // 031: bipush 0
         // 032: istore 3
         // 033: iload 8
         // 035: ifne bfd
         // 038: iload 3
         // 039: istore 4
         // 03b: iload 3
         // 03c: istore 6
         // 03e: iload 3
         // 03f: istore 5
         // 041: aload 1
         // 042: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readTag ()I
         // 045: istore 7
         // 047: aconst_null
         // 048: astore 13
         // 04a: aconst_null
         // 04b: astore 11
         // 04d: aconst_null
         // 04e: astore 12
         // 050: iload 7
         // 052: lookupswitch 202 24 0 2637 8 2595 16 2496 18 2322 24 2283 32 2244 42 2147 50 2050 56 1954 58 1780 66 1680 74 1580 82 1480 90 1380 106 1280 128 1181 130 1004 136 964 146 825 152 785 242 642 248 546 250 372 258 226
         // 11c: iload 3
         // 11d: istore 4
         // 11f: iload 3
         // 120: istore 6
         // 122: iload 3
         // 123: istore 5
         // 125: aload 0
         // 126: aload 1
         // 127: aload 15
         // 129: aload 2
         // 12a: iload 7
         // 12c: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.parseUnknownField (Lkotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream;Lkotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream;Lkotlin/reflect/jvm/internal/impl/protobuf/ExtensionRegistryLite;I)Z
         // 12f: istore 10
         // 131: goto aa8
         // 134: aload 12
         // 136: astore 11
         // 138: iload 3
         // 139: istore 4
         // 13b: iload 3
         // 13c: istore 6
         // 13e: iload 3
         // 13f: istore 5
         // 141: aload 0
         // 142: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.bitField0_ I
         // 145: sipush 128
         // 148: iand
         // 149: sipush 128
         // 14c: if_icmpne 161
         // 14f: iload 3
         // 150: istore 4
         // 152: iload 3
         // 153: istore 6
         // 155: iload 3
         // 156: istore 5
         // 158: aload 0
         // 159: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.versionRequirementTable_ Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$VersionRequirementTable;
         // 15c: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$VersionRequirementTable.toBuilder ()Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$VersionRequirementTable$Builder;
         // 15f: astore 11
         // 161: iload 3
         // 162: istore 4
         // 164: iload 3
         // 165: istore 6
         // 167: iload 3
         // 168: istore 5
         // 16a: aload 1
         // 16b: getstatic kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$VersionRequirementTable.PARSER Lkotlin/reflect/jvm/internal/impl/protobuf/Parser;
         // 16e: aload 2
         // 16f: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readMessage (Lkotlin/reflect/jvm/internal/impl/protobuf/Parser;Lkotlin/reflect/jvm/internal/impl/protobuf/ExtensionRegistryLite;)Lkotlin/reflect/jvm/internal/impl/protobuf/MessageLite;
         // 172: checkcast kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$VersionRequirementTable
         // 175: astore 12
         // 177: iload 3
         // 178: istore 4
         // 17a: iload 3
         // 17b: istore 6
         // 17d: iload 3
         // 17e: istore 5
         // 180: aload 0
         // 181: aload 12
         // 183: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.versionRequirementTable_ Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$VersionRequirementTable;
         // 186: aload 11
         // 188: ifnull 1ae
         // 18b: iload 3
         // 18c: istore 4
         // 18e: iload 3
         // 18f: istore 6
         // 191: iload 3
         // 192: istore 5
         // 194: aload 11
         // 196: aload 12
         // 198: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$VersionRequirementTable$Builder.mergeFrom (Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$VersionRequirementTable;)Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$VersionRequirementTable$Builder;
         // 19b: pop
         // 19c: iload 3
         // 19d: istore 4
         // 19f: iload 3
         // 1a0: istore 6
         // 1a2: iload 3
         // 1a3: istore 5
         // 1a5: aload 0
         // 1a6: aload 11
         // 1a8: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$VersionRequirementTable$Builder.buildPartial ()Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$VersionRequirementTable;
         // 1ab: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.versionRequirementTable_ Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$VersionRequirementTable;
         // 1ae: iload 3
         // 1af: istore 4
         // 1b1: iload 3
         // 1b2: istore 6
         // 1b4: iload 3
         // 1b5: istore 5
         // 1b7: aload 0
         // 1b8: aload 0
         // 1b9: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.bitField0_ I
         // 1bc: sipush 128
         // 1bf: ior
         // 1c0: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.bitField0_ I
         // 1c3: goto a6f
         // 1c6: iload 3
         // 1c7: istore 4
         // 1c9: iload 3
         // 1ca: istore 6
         // 1cc: iload 3
         // 1cd: istore 5
         // 1cf: aload 1
         // 1d0: aload 1
         // 1d1: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readRawVarint32 ()I
         // 1d4: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.pushLimit (I)I
         // 1d7: istore 9
         // 1d9: iload 3
         // 1da: istore 7
         // 1dc: iload 3
         // 1dd: ldc 131072
         // 1df: iand
         // 1e0: ldc 131072
         // 1e2: if_icmpeq 229
         // 1e5: iload 3
         // 1e6: istore 7
         // 1e8: iload 3
         // 1e9: istore 4
         // 1eb: iload 3
         // 1ec: istore 6
         // 1ee: iload 3
         // 1ef: istore 5
         // 1f1: aload 1
         // 1f2: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.getBytesUntilLimit ()I
         // 1f5: ifle 229
         // 1f8: iload 3
         // 1f9: istore 4
         // 1fb: iload 3
         // 1fc: istore 6
         // 1fe: iload 3
         // 1ff: istore 5
         // 201: new java/util/ArrayList
         // 204: astore 11
         // 206: iload 3
         // 207: istore 4
         // 209: iload 3
         // 20a: istore 6
         // 20c: iload 3
         // 20d: istore 5
         // 20f: aload 11
         // 211: invokespecial java/util/ArrayList.<init> ()V
         // 214: iload 3
         // 215: istore 4
         // 217: iload 3
         // 218: istore 6
         // 21a: iload 3
         // 21b: istore 5
         // 21d: aload 0
         // 21e: aload 11
         // 220: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.versionRequirement_ Ljava/util/List;
         // 223: iload 3
         // 224: ldc 131072
         // 226: ior
         // 227: istore 7
         // 229: iload 7
         // 22b: istore 4
         // 22d: iload 7
         // 22f: istore 6
         // 231: iload 7
         // 233: istore 5
         // 235: aload 1
         // 236: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.getBytesUntilLimit ()I
         // 239: ifle 25c
         // 23c: iload 7
         // 23e: istore 4
         // 240: iload 7
         // 242: istore 6
         // 244: iload 7
         // 246: istore 5
         // 248: aload 0
         // 249: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.versionRequirement_ Ljava/util/List;
         // 24c: aload 1
         // 24d: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readInt32 ()I
         // 250: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
         // 253: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
         // 258: pop
         // 259: goto 229
         // 25c: iload 7
         // 25e: istore 4
         // 260: iload 7
         // 262: istore 6
         // 264: iload 7
         // 266: istore 5
         // 268: aload 1
         // 269: iload 9
         // 26b: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.popLimit (I)V
         // 26e: iload 7
         // 270: istore 3
         // 271: goto a6f
         // 274: iload 3
         // 275: istore 7
         // 277: iload 3
         // 278: ldc 131072
         // 27a: iand
         // 27b: ldc 131072
         // 27d: if_icmpeq 2b1
         // 280: iload 3
         // 281: istore 4
         // 283: iload 3
         // 284: istore 6
         // 286: iload 3
         // 287: istore 5
         // 289: new java/util/ArrayList
         // 28c: astore 11
         // 28e: iload 3
         // 28f: istore 4
         // 291: iload 3
         // 292: istore 6
         // 294: iload 3
         // 295: istore 5
         // 297: aload 11
         // 299: invokespecial java/util/ArrayList.<init> ()V
         // 29c: iload 3
         // 29d: istore 4
         // 29f: iload 3
         // 2a0: istore 6
         // 2a2: iload 3
         // 2a3: istore 5
         // 2a5: aload 0
         // 2a6: aload 11
         // 2a8: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.versionRequirement_ Ljava/util/List;
         // 2ab: iload 3
         // 2ac: ldc 131072
         // 2ae: ior
         // 2af: istore 7
         // 2b1: iload 7
         // 2b3: istore 4
         // 2b5: iload 7
         // 2b7: istore 6
         // 2b9: iload 7
         // 2bb: istore 5
         // 2bd: aload 0
         // 2be: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.versionRequirement_ Ljava/util/List;
         // 2c1: aload 1
         // 2c2: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readInt32 ()I
         // 2c5: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
         // 2c8: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
         // 2cd: pop
         // 2ce: iload 7
         // 2d0: istore 3
         // 2d1: goto a6f
         // 2d4: aload 13
         // 2d6: astore 11
         // 2d8: iload 3
         // 2d9: istore 4
         // 2db: iload 3
         // 2dc: istore 6
         // 2de: iload 3
         // 2df: istore 5
         // 2e1: aload 0
         // 2e2: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.bitField0_ I
         // 2e5: bipush 64
         // 2e7: iand
         // 2e8: bipush 64
         // 2ea: if_icmpne 2ff
         // 2ed: iload 3
         // 2ee: istore 4
         // 2f0: iload 3
         // 2f1: istore 6
         // 2f3: iload 3
         // 2f4: istore 5
         // 2f6: aload 0
         // 2f7: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.typeTable_ Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeTable;
         // 2fa: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeTable.toBuilder ()Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeTable$Builder;
         // 2fd: astore 11
         // 2ff: iload 3
         // 300: istore 4
         // 302: iload 3
         // 303: istore 6
         // 305: iload 3
         // 306: istore 5
         // 308: aload 1
         // 309: getstatic kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeTable.PARSER Lkotlin/reflect/jvm/internal/impl/protobuf/Parser;
         // 30c: aload 2
         // 30d: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readMessage (Lkotlin/reflect/jvm/internal/impl/protobuf/Parser;Lkotlin/reflect/jvm/internal/impl/protobuf/ExtensionRegistryLite;)Lkotlin/reflect/jvm/internal/impl/protobuf/MessageLite;
         // 310: checkcast kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeTable
         // 313: astore 12
         // 315: iload 3
         // 316: istore 4
         // 318: iload 3
         // 319: istore 6
         // 31b: iload 3
         // 31c: istore 5
         // 31e: aload 0
         // 31f: aload 12
         // 321: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.typeTable_ Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeTable;
         // 324: aload 11
         // 326: ifnull 34c
         // 329: iload 3
         // 32a: istore 4
         // 32c: iload 3
         // 32d: istore 6
         // 32f: iload 3
         // 330: istore 5
         // 332: aload 11
         // 334: aload 12
         // 336: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeTable$Builder.mergeFrom (Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeTable;)Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeTable$Builder;
         // 339: pop
         // 33a: iload 3
         // 33b: istore 4
         // 33d: iload 3
         // 33e: istore 6
         // 340: iload 3
         // 341: istore 5
         // 343: aload 0
         // 344: aload 11
         // 346: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeTable$Builder.buildPartial ()Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeTable;
         // 349: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.typeTable_ Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeTable;
         // 34c: iload 3
         // 34d: istore 4
         // 34f: iload 3
         // 350: istore 6
         // 352: iload 3
         // 353: istore 5
         // 355: aload 0
         // 356: aload 0
         // 357: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.bitField0_ I
         // 35a: bipush 64
         // 35c: ior
         // 35d: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.bitField0_ I
         // 360: goto a6f
         // 363: iload 3
         // 364: istore 4
         // 366: iload 3
         // 367: istore 6
         // 369: iload 3
         // 36a: istore 5
         // 36c: aload 0
         // 36d: aload 0
         // 36e: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.bitField0_ I
         // 371: bipush 32
         // 373: ior
         // 374: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.bitField0_ I
         // 377: iload 3
         // 378: istore 4
         // 37a: iload 3
         // 37b: istore 6
         // 37d: iload 3
         // 37e: istore 5
         // 380: aload 0
         // 381: aload 1
         // 382: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readInt32 ()I
         // 385: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.inlineClassUnderlyingTypeId_ I
         // 388: goto a6f
         // 38b: iload 3
         // 38c: istore 4
         // 38e: iload 3
         // 38f: istore 6
         // 391: iload 3
         // 392: istore 5
         // 394: aload 0
         // 395: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.bitField0_ I
         // 398: bipush 16
         // 39a: iand
         // 39b: bipush 16
         // 39d: if_icmpne 3b2
         // 3a0: iload 3
         // 3a1: istore 4
         // 3a3: iload 3
         // 3a4: istore 6
         // 3a6: iload 3
         // 3a7: istore 5
         // 3a9: aload 0
         // 3aa: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.inlineClassUnderlyingType_ Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;
         // 3ad: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type.toBuilder ()Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type$Builder;
         // 3b0: astore 11
         // 3b2: iload 3
         // 3b3: istore 4
         // 3b5: iload 3
         // 3b6: istore 6
         // 3b8: iload 3
         // 3b9: istore 5
         // 3bb: aload 1
         // 3bc: getstatic kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type.PARSER Lkotlin/reflect/jvm/internal/impl/protobuf/Parser;
         // 3bf: aload 2
         // 3c0: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readMessage (Lkotlin/reflect/jvm/internal/impl/protobuf/Parser;Lkotlin/reflect/jvm/internal/impl/protobuf/ExtensionRegistryLite;)Lkotlin/reflect/jvm/internal/impl/protobuf/MessageLite;
         // 3c3: checkcast kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type
         // 3c6: astore 12
         // 3c8: iload 3
         // 3c9: istore 4
         // 3cb: iload 3
         // 3cc: istore 6
         // 3ce: iload 3
         // 3cf: istore 5
         // 3d1: aload 0
         // 3d2: aload 12
         // 3d4: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.inlineClassUnderlyingType_ Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;
         // 3d7: aload 11
         // 3d9: ifnull 3ff
         // 3dc: iload 3
         // 3dd: istore 4
         // 3df: iload 3
         // 3e0: istore 6
         // 3e2: iload 3
         // 3e3: istore 5
         // 3e5: aload 11
         // 3e7: aload 12
         // 3e9: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type$Builder.mergeFrom (Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;)Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type$Builder;
         // 3ec: pop
         // 3ed: iload 3
         // 3ee: istore 4
         // 3f0: iload 3
         // 3f1: istore 6
         // 3f3: iload 3
         // 3f4: istore 5
         // 3f6: aload 0
         // 3f7: aload 11
         // 3f9: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type$Builder.buildPartial ()Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;
         // 3fc: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.inlineClassUnderlyingType_ Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;
         // 3ff: iload 3
         // 400: istore 4
         // 402: iload 3
         // 403: istore 6
         // 405: iload 3
         // 406: istore 5
         // 408: aload 0
         // 409: aload 0
         // 40a: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.bitField0_ I
         // 40d: bipush 16
         // 40f: ior
         // 410: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.bitField0_ I
         // 413: goto a6f
         // 416: iload 3
         // 417: istore 4
         // 419: iload 3
         // 41a: istore 6
         // 41c: iload 3
         // 41d: istore 5
         // 41f: aload 0
         // 420: aload 0
         // 421: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.bitField0_ I
         // 424: bipush 8
         // 426: ior
         // 427: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.bitField0_ I
         // 42a: iload 3
         // 42b: istore 4
         // 42d: iload 3
         // 42e: istore 6
         // 430: iload 3
         // 431: istore 5
         // 433: aload 0
         // 434: aload 1
         // 435: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readInt32 ()I
         // 438: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.inlineClassUnderlyingPropertyName_ I
         // 43b: goto a6f
         // 43e: iload 3
         // 43f: istore 4
         // 441: iload 3
         // 442: istore 6
         // 444: iload 3
         // 445: istore 5
         // 447: aload 1
         // 448: aload 1
         // 449: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readRawVarint32 ()I
         // 44c: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.pushLimit (I)I
         // 44f: istore 9
         // 451: iload 3
         // 452: istore 7
         // 454: iload 3
         // 455: sipush 4096
         // 458: iand
         // 459: sipush 4096
         // 45c: if_icmpeq 4a4
         // 45f: iload 3
         // 460: istore 7
         // 462: iload 3
         // 463: istore 4
         // 465: iload 3
         // 466: istore 6
         // 468: iload 3
         // 469: istore 5
         // 46b: aload 1
         // 46c: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.getBytesUntilLimit ()I
         // 46f: ifle 4a4
         // 472: iload 3
         // 473: istore 4
         // 475: iload 3
         // 476: istore 6
         // 478: iload 3
         // 479: istore 5
         // 47b: new java/util/ArrayList
         // 47e: astore 11
         // 480: iload 3
         // 481: istore 4
         // 483: iload 3
         // 484: istore 6
         // 486: iload 3
         // 487: istore 5
         // 489: aload 11
         // 48b: invokespecial java/util/ArrayList.<init> ()V
         // 48e: iload 3
         // 48f: istore 4
         // 491: iload 3
         // 492: istore 6
         // 494: iload 3
         // 495: istore 5
         // 497: aload 0
         // 498: aload 11
         // 49a: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.sealedSubclassFqName_ Ljava/util/List;
         // 49d: iload 3
         // 49e: sipush 4096
         // 4a1: ior
         // 4a2: istore 7
         // 4a4: iload 7
         // 4a6: istore 4
         // 4a8: iload 7
         // 4aa: istore 6
         // 4ac: iload 7
         // 4ae: istore 5
         // 4b0: aload 1
         // 4b1: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.getBytesUntilLimit ()I
         // 4b4: ifle 4d7
         // 4b7: iload 7
         // 4b9: istore 4
         // 4bb: iload 7
         // 4bd: istore 6
         // 4bf: iload 7
         // 4c1: istore 5
         // 4c3: aload 0
         // 4c4: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.sealedSubclassFqName_ Ljava/util/List;
         // 4c7: aload 1
         // 4c8: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readInt32 ()I
         // 4cb: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
         // 4ce: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
         // 4d3: pop
         // 4d4: goto 4a4
         // 4d7: iload 7
         // 4d9: istore 4
         // 4db: iload 7
         // 4dd: istore 6
         // 4df: iload 7
         // 4e1: istore 5
         // 4e3: aload 1
         // 4e4: iload 9
         // 4e6: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.popLimit (I)V
         // 4e9: iload 7
         // 4eb: istore 3
         // 4ec: goto a6f
         // 4ef: iload 3
         // 4f0: istore 7
         // 4f2: iload 3
         // 4f3: sipush 4096
         // 4f6: iand
         // 4f7: sipush 4096
         // 4fa: if_icmpeq 52f
         // 4fd: iload 3
         // 4fe: istore 4
         // 500: iload 3
         // 501: istore 6
         // 503: iload 3
         // 504: istore 5
         // 506: new java/util/ArrayList
         // 509: astore 11
         // 50b: iload 3
         // 50c: istore 4
         // 50e: iload 3
         // 50f: istore 6
         // 511: iload 3
         // 512: istore 5
         // 514: aload 11
         // 516: invokespecial java/util/ArrayList.<init> ()V
         // 519: iload 3
         // 51a: istore 4
         // 51c: iload 3
         // 51d: istore 6
         // 51f: iload 3
         // 520: istore 5
         // 522: aload 0
         // 523: aload 11
         // 525: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.sealedSubclassFqName_ Ljava/util/List;
         // 528: iload 3
         // 529: sipush 4096
         // 52c: ior
         // 52d: istore 7
         // 52f: iload 7
         // 531: istore 4
         // 533: iload 7
         // 535: istore 6
         // 537: iload 7
         // 539: istore 5
         // 53b: aload 0
         // 53c: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.sealedSubclassFqName_ Ljava/util/List;
         // 53f: aload 1
         // 540: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readInt32 ()I
         // 543: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
         // 546: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
         // 54b: pop
         // 54c: iload 7
         // 54e: istore 3
         // 54f: goto a6f
         // 552: iload 3
         // 553: istore 7
         // 555: iload 3
         // 556: sipush 2048
         // 559: iand
         // 55a: sipush 2048
         // 55d: if_icmpeq 592
         // 560: iload 3
         // 561: istore 4
         // 563: iload 3
         // 564: istore 6
         // 566: iload 3
         // 567: istore 5
         // 569: new java/util/ArrayList
         // 56c: astore 11
         // 56e: iload 3
         // 56f: istore 4
         // 571: iload 3
         // 572: istore 6
         // 574: iload 3
         // 575: istore 5
         // 577: aload 11
         // 579: invokespecial java/util/ArrayList.<init> ()V
         // 57c: iload 3
         // 57d: istore 4
         // 57f: iload 3
         // 580: istore 6
         // 582: iload 3
         // 583: istore 5
         // 585: aload 0
         // 586: aload 11
         // 588: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.enumEntry_ Ljava/util/List;
         // 58b: iload 3
         // 58c: sipush 2048
         // 58f: ior
         // 590: istore 7
         // 592: iload 7
         // 594: istore 4
         // 596: iload 7
         // 598: istore 6
         // 59a: iload 7
         // 59c: istore 5
         // 59e: aload 0
         // 59f: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.enumEntry_ Ljava/util/List;
         // 5a2: aload 1
         // 5a3: getstatic kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$EnumEntry.PARSER Lkotlin/reflect/jvm/internal/impl/protobuf/Parser;
         // 5a6: aload 2
         // 5a7: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readMessage (Lkotlin/reflect/jvm/internal/impl/protobuf/Parser;Lkotlin/reflect/jvm/internal/impl/protobuf/ExtensionRegistryLite;)Lkotlin/reflect/jvm/internal/impl/protobuf/MessageLite;
         // 5aa: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
         // 5af: pop
         // 5b0: iload 7
         // 5b2: istore 3
         // 5b3: goto a6f
         // 5b6: iload 3
         // 5b7: istore 7
         // 5b9: iload 3
         // 5ba: sipush 1024
         // 5bd: iand
         // 5be: sipush 1024
         // 5c1: if_icmpeq 5f6
         // 5c4: iload 3
         // 5c5: istore 4
         // 5c7: iload 3
         // 5c8: istore 6
         // 5ca: iload 3
         // 5cb: istore 5
         // 5cd: new java/util/ArrayList
         // 5d0: astore 11
         // 5d2: iload 3
         // 5d3: istore 4
         // 5d5: iload 3
         // 5d6: istore 6
         // 5d8: iload 3
         // 5d9: istore 5
         // 5db: aload 11
         // 5dd: invokespecial java/util/ArrayList.<init> ()V
         // 5e0: iload 3
         // 5e1: istore 4
         // 5e3: iload 3
         // 5e4: istore 6
         // 5e6: iload 3
         // 5e7: istore 5
         // 5e9: aload 0
         // 5ea: aload 11
         // 5ec: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.typeAlias_ Ljava/util/List;
         // 5ef: iload 3
         // 5f0: sipush 1024
         // 5f3: ior
         // 5f4: istore 7
         // 5f6: iload 7
         // 5f8: istore 4
         // 5fa: iload 7
         // 5fc: istore 6
         // 5fe: iload 7
         // 600: istore 5
         // 602: aload 0
         // 603: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.typeAlias_ Ljava/util/List;
         // 606: aload 1
         // 607: getstatic kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeAlias.PARSER Lkotlin/reflect/jvm/internal/impl/protobuf/Parser;
         // 60a: aload 2
         // 60b: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readMessage (Lkotlin/reflect/jvm/internal/impl/protobuf/Parser;Lkotlin/reflect/jvm/internal/impl/protobuf/ExtensionRegistryLite;)Lkotlin/reflect/jvm/internal/impl/protobuf/MessageLite;
         // 60e: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
         // 613: pop
         // 614: iload 7
         // 616: istore 3
         // 617: goto a6f
         // 61a: iload 3
         // 61b: istore 7
         // 61d: iload 3
         // 61e: sipush 512
         // 621: iand
         // 622: sipush 512
         // 625: if_icmpeq 65a
         // 628: iload 3
         // 629: istore 4
         // 62b: iload 3
         // 62c: istore 6
         // 62e: iload 3
         // 62f: istore 5
         // 631: new java/util/ArrayList
         // 634: astore 11
         // 636: iload 3
         // 637: istore 4
         // 639: iload 3
         // 63a: istore 6
         // 63c: iload 3
         // 63d: istore 5
         // 63f: aload 11
         // 641: invokespecial java/util/ArrayList.<init> ()V
         // 644: iload 3
         // 645: istore 4
         // 647: iload 3
         // 648: istore 6
         // 64a: iload 3
         // 64b: istore 5
         // 64d: aload 0
         // 64e: aload 11
         // 650: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.property_ Ljava/util/List;
         // 653: iload 3
         // 654: sipush 512
         // 657: ior
         // 658: istore 7
         // 65a: iload 7
         // 65c: istore 4
         // 65e: iload 7
         // 660: istore 6
         // 662: iload 7
         // 664: istore 5
         // 666: aload 0
         // 667: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.property_ Ljava/util/List;
         // 66a: aload 1
         // 66b: getstatic kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Property.PARSER Lkotlin/reflect/jvm/internal/impl/protobuf/Parser;
         // 66e: aload 2
         // 66f: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readMessage (Lkotlin/reflect/jvm/internal/impl/protobuf/Parser;Lkotlin/reflect/jvm/internal/impl/protobuf/ExtensionRegistryLite;)Lkotlin/reflect/jvm/internal/impl/protobuf/MessageLite;
         // 672: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
         // 677: pop
         // 678: iload 7
         // 67a: istore 3
         // 67b: goto a6f
         // 67e: iload 3
         // 67f: istore 7
         // 681: iload 3
         // 682: sipush 256
         // 685: iand
         // 686: sipush 256
         // 689: if_icmpeq 6be
         // 68c: iload 3
         // 68d: istore 4
         // 68f: iload 3
         // 690: istore 6
         // 692: iload 3
         // 693: istore 5
         // 695: new java/util/ArrayList
         // 698: astore 11
         // 69a: iload 3
         // 69b: istore 4
         // 69d: iload 3
         // 69e: istore 6
         // 6a0: iload 3
         // 6a1: istore 5
         // 6a3: aload 11
         // 6a5: invokespecial java/util/ArrayList.<init> ()V
         // 6a8: iload 3
         // 6a9: istore 4
         // 6ab: iload 3
         // 6ac: istore 6
         // 6ae: iload 3
         // 6af: istore 5
         // 6b1: aload 0
         // 6b2: aload 11
         // 6b4: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.function_ Ljava/util/List;
         // 6b7: iload 3
         // 6b8: sipush 256
         // 6bb: ior
         // 6bc: istore 7
         // 6be: iload 7
         // 6c0: istore 4
         // 6c2: iload 7
         // 6c4: istore 6
         // 6c6: iload 7
         // 6c8: istore 5
         // 6ca: aload 0
         // 6cb: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.function_ Ljava/util/List;
         // 6ce: aload 1
         // 6cf: getstatic kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Function.PARSER Lkotlin/reflect/jvm/internal/impl/protobuf/Parser;
         // 6d2: aload 2
         // 6d3: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readMessage (Lkotlin/reflect/jvm/internal/impl/protobuf/Parser;Lkotlin/reflect/jvm/internal/impl/protobuf/ExtensionRegistryLite;)Lkotlin/reflect/jvm/internal/impl/protobuf/MessageLite;
         // 6d6: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
         // 6db: pop
         // 6dc: iload 7
         // 6de: istore 3
         // 6df: goto a6f
         // 6e2: iload 3
         // 6e3: istore 7
         // 6e5: iload 3
         // 6e6: sipush 128
         // 6e9: iand
         // 6ea: sipush 128
         // 6ed: if_icmpeq 722
         // 6f0: iload 3
         // 6f1: istore 4
         // 6f3: iload 3
         // 6f4: istore 6
         // 6f6: iload 3
         // 6f7: istore 5
         // 6f9: new java/util/ArrayList
         // 6fc: astore 11
         // 6fe: iload 3
         // 6ff: istore 4
         // 701: iload 3
         // 702: istore 6
         // 704: iload 3
         // 705: istore 5
         // 707: aload 11
         // 709: invokespecial java/util/ArrayList.<init> ()V
         // 70c: iload 3
         // 70d: istore 4
         // 70f: iload 3
         // 710: istore 6
         // 712: iload 3
         // 713: istore 5
         // 715: aload 0
         // 716: aload 11
         // 718: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.constructor_ Ljava/util/List;
         // 71b: iload 3
         // 71c: sipush 128
         // 71f: ior
         // 720: istore 7
         // 722: iload 7
         // 724: istore 4
         // 726: iload 7
         // 728: istore 6
         // 72a: iload 7
         // 72c: istore 5
         // 72e: aload 0
         // 72f: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.constructor_ Ljava/util/List;
         // 732: aload 1
         // 733: getstatic kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Constructor.PARSER Lkotlin/reflect/jvm/internal/impl/protobuf/Parser;
         // 736: aload 2
         // 737: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readMessage (Lkotlin/reflect/jvm/internal/impl/protobuf/Parser;Lkotlin/reflect/jvm/internal/impl/protobuf/ExtensionRegistryLite;)Lkotlin/reflect/jvm/internal/impl/protobuf/MessageLite;
         // 73a: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
         // 73f: pop
         // 740: iload 7
         // 742: istore 3
         // 743: goto a6f
         // 746: iload 3
         // 747: istore 4
         // 749: iload 3
         // 74a: istore 6
         // 74c: iload 3
         // 74d: istore 5
         // 74f: aload 1
         // 750: aload 1
         // 751: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readRawVarint32 ()I
         // 754: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.pushLimit (I)I
         // 757: istore 9
         // 759: iload 3
         // 75a: istore 7
         // 75c: iload 3
         // 75d: bipush 64
         // 75f: iand
         // 760: bipush 64
         // 762: if_icmpeq 7a9
         // 765: iload 3
         // 766: istore 7
         // 768: iload 3
         // 769: istore 4
         // 76b: iload 3
         // 76c: istore 6
         // 76e: iload 3
         // 76f: istore 5
         // 771: aload 1
         // 772: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.getBytesUntilLimit ()I
         // 775: ifle 7a9
         // 778: iload 3
         // 779: istore 4
         // 77b: iload 3
         // 77c: istore 6
         // 77e: iload 3
         // 77f: istore 5
         // 781: new java/util/ArrayList
         // 784: astore 11
         // 786: iload 3
         // 787: istore 4
         // 789: iload 3
         // 78a: istore 6
         // 78c: iload 3
         // 78d: istore 5
         // 78f: aload 11
         // 791: invokespecial java/util/ArrayList.<init> ()V
         // 794: iload 3
         // 795: istore 4
         // 797: iload 3
         // 798: istore 6
         // 79a: iload 3
         // 79b: istore 5
         // 79d: aload 0
         // 79e: aload 11
         // 7a0: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.nestedClassName_ Ljava/util/List;
         // 7a3: iload 3
         // 7a4: bipush 64
         // 7a6: ior
         // 7a7: istore 7
         // 7a9: iload 7
         // 7ab: istore 4
         // 7ad: iload 7
         // 7af: istore 6
         // 7b1: iload 7
         // 7b3: istore 5
         // 7b5: aload 1
         // 7b6: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.getBytesUntilLimit ()I
         // 7b9: ifle 7dc
         // 7bc: iload 7
         // 7be: istore 4
         // 7c0: iload 7
         // 7c2: istore 6
         // 7c4: iload 7
         // 7c6: istore 5
         // 7c8: aload 0
         // 7c9: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.nestedClassName_ Ljava/util/List;
         // 7cc: aload 1
         // 7cd: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readInt32 ()I
         // 7d0: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
         // 7d3: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
         // 7d8: pop
         // 7d9: goto 7a9
         // 7dc: iload 7
         // 7de: istore 4
         // 7e0: iload 7
         // 7e2: istore 6
         // 7e4: iload 7
         // 7e6: istore 5
         // 7e8: aload 1
         // 7e9: iload 9
         // 7eb: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.popLimit (I)V
         // 7ee: iload 7
         // 7f0: istore 3
         // 7f1: goto a6f
         // 7f4: iload 3
         // 7f5: istore 7
         // 7f7: iload 3
         // 7f8: bipush 64
         // 7fa: iand
         // 7fb: bipush 64
         // 7fd: if_icmpeq 831
         // 800: iload 3
         // 801: istore 4
         // 803: iload 3
         // 804: istore 6
         // 806: iload 3
         // 807: istore 5
         // 809: new java/util/ArrayList
         // 80c: astore 11
         // 80e: iload 3
         // 80f: istore 4
         // 811: iload 3
         // 812: istore 6
         // 814: iload 3
         // 815: istore 5
         // 817: aload 11
         // 819: invokespecial java/util/ArrayList.<init> ()V
         // 81c: iload 3
         // 81d: istore 4
         // 81f: iload 3
         // 820: istore 6
         // 822: iload 3
         // 823: istore 5
         // 825: aload 0
         // 826: aload 11
         // 828: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.nestedClassName_ Ljava/util/List;
         // 82b: iload 3
         // 82c: bipush 64
         // 82e: ior
         // 82f: istore 7
         // 831: iload 7
         // 833: istore 4
         // 835: iload 7
         // 837: istore 6
         // 839: iload 7
         // 83b: istore 5
         // 83d: aload 0
         // 83e: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.nestedClassName_ Ljava/util/List;
         // 841: aload 1
         // 842: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readInt32 ()I
         // 845: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
         // 848: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
         // 84d: pop
         // 84e: iload 7
         // 850: istore 3
         // 851: goto a6f
         // 854: iload 3
         // 855: istore 7
         // 857: iload 3
         // 858: bipush 16
         // 85a: iand
         // 85b: bipush 16
         // 85d: if_icmpeq 891
         // 860: iload 3
         // 861: istore 4
         // 863: iload 3
         // 864: istore 6
         // 866: iload 3
         // 867: istore 5
         // 869: new java/util/ArrayList
         // 86c: astore 11
         // 86e: iload 3
         // 86f: istore 4
         // 871: iload 3
         // 872: istore 6
         // 874: iload 3
         // 875: istore 5
         // 877: aload 11
         // 879: invokespecial java/util/ArrayList.<init> ()V
         // 87c: iload 3
         // 87d: istore 4
         // 87f: iload 3
         // 880: istore 6
         // 882: iload 3
         // 883: istore 5
         // 885: aload 0
         // 886: aload 11
         // 888: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.supertype_ Ljava/util/List;
         // 88b: iload 3
         // 88c: bipush 16
         // 88e: ior
         // 88f: istore 7
         // 891: iload 7
         // 893: istore 4
         // 895: iload 7
         // 897: istore 6
         // 899: iload 7
         // 89b: istore 5
         // 89d: aload 0
         // 89e: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.supertype_ Ljava/util/List;
         // 8a1: aload 1
         // 8a2: getstatic kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type.PARSER Lkotlin/reflect/jvm/internal/impl/protobuf/Parser;
         // 8a5: aload 2
         // 8a6: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readMessage (Lkotlin/reflect/jvm/internal/impl/protobuf/Parser;Lkotlin/reflect/jvm/internal/impl/protobuf/ExtensionRegistryLite;)Lkotlin/reflect/jvm/internal/impl/protobuf/MessageLite;
         // 8a9: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
         // 8ae: pop
         // 8af: iload 7
         // 8b1: istore 3
         // 8b2: goto a6f
         // 8b5: iload 3
         // 8b6: istore 7
         // 8b8: iload 3
         // 8b9: bipush 8
         // 8bb: iand
         // 8bc: bipush 8
         // 8be: if_icmpeq 8f2
         // 8c1: iload 3
         // 8c2: istore 4
         // 8c4: iload 3
         // 8c5: istore 6
         // 8c7: iload 3
         // 8c8: istore 5
         // 8ca: new java/util/ArrayList
         // 8cd: astore 11
         // 8cf: iload 3
         // 8d0: istore 4
         // 8d2: iload 3
         // 8d3: istore 6
         // 8d5: iload 3
         // 8d6: istore 5
         // 8d8: aload 11
         // 8da: invokespecial java/util/ArrayList.<init> ()V
         // 8dd: iload 3
         // 8de: istore 4
         // 8e0: iload 3
         // 8e1: istore 6
         // 8e3: iload 3
         // 8e4: istore 5
         // 8e6: aload 0
         // 8e7: aload 11
         // 8e9: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.typeParameter_ Ljava/util/List;
         // 8ec: iload 3
         // 8ed: bipush 8
         // 8ef: ior
         // 8f0: istore 7
         // 8f2: iload 7
         // 8f4: istore 4
         // 8f6: iload 7
         // 8f8: istore 6
         // 8fa: iload 7
         // 8fc: istore 5
         // 8fe: aload 0
         // 8ff: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.typeParameter_ Ljava/util/List;
         // 902: aload 1
         // 903: getstatic kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeParameter.PARSER Lkotlin/reflect/jvm/internal/impl/protobuf/Parser;
         // 906: aload 2
         // 907: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readMessage (Lkotlin/reflect/jvm/internal/impl/protobuf/Parser;Lkotlin/reflect/jvm/internal/impl/protobuf/ExtensionRegistryLite;)Lkotlin/reflect/jvm/internal/impl/protobuf/MessageLite;
         // 90a: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
         // 90f: pop
         // 910: iload 7
         // 912: istore 3
         // 913: goto a6f
         // 916: iload 3
         // 917: istore 4
         // 919: iload 3
         // 91a: istore 6
         // 91c: iload 3
         // 91d: istore 5
         // 91f: aload 0
         // 920: aload 0
         // 921: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.bitField0_ I
         // 924: bipush 4
         // 925: ior
         // 926: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.bitField0_ I
         // 929: iload 3
         // 92a: istore 4
         // 92c: iload 3
         // 92d: istore 6
         // 92f: iload 3
         // 930: istore 5
         // 932: aload 0
         // 933: aload 1
         // 934: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readInt32 ()I
         // 937: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.companionObjectName_ I
         // 93a: goto a6f
         // 93d: iload 3
         // 93e: istore 4
         // 940: iload 3
         // 941: istore 6
         // 943: iload 3
         // 944: istore 5
         // 946: aload 0
         // 947: aload 0
         // 948: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.bitField0_ I
         // 94b: bipush 2
         // 94c: ior
         // 94d: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.bitField0_ I
         // 950: iload 3
         // 951: istore 4
         // 953: iload 3
         // 954: istore 6
         // 956: iload 3
         // 957: istore 5
         // 959: aload 0
         // 95a: aload 1
         // 95b: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readInt32 ()I
         // 95e: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.fqName_ I
         // 961: goto a6f
         // 964: iload 3
         // 965: istore 4
         // 967: iload 3
         // 968: istore 6
         // 96a: iload 3
         // 96b: istore 5
         // 96d: aload 1
         // 96e: aload 1
         // 96f: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readRawVarint32 ()I
         // 972: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.pushLimit (I)I
         // 975: istore 9
         // 977: iload 3
         // 978: istore 7
         // 97a: iload 3
         // 97b: bipush 32
         // 97d: iand
         // 97e: bipush 32
         // 980: if_icmpeq 9c7
         // 983: iload 3
         // 984: istore 7
         // 986: iload 3
         // 987: istore 4
         // 989: iload 3
         // 98a: istore 6
         // 98c: iload 3
         // 98d: istore 5
         // 98f: aload 1
         // 990: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.getBytesUntilLimit ()I
         // 993: ifle 9c7
         // 996: iload 3
         // 997: istore 4
         // 999: iload 3
         // 99a: istore 6
         // 99c: iload 3
         // 99d: istore 5
         // 99f: new java/util/ArrayList
         // 9a2: astore 11
         // 9a4: iload 3
         // 9a5: istore 4
         // 9a7: iload 3
         // 9a8: istore 6
         // 9aa: iload 3
         // 9ab: istore 5
         // 9ad: aload 11
         // 9af: invokespecial java/util/ArrayList.<init> ()V
         // 9b2: iload 3
         // 9b3: istore 4
         // 9b5: iload 3
         // 9b6: istore 6
         // 9b8: iload 3
         // 9b9: istore 5
         // 9bb: aload 0
         // 9bc: aload 11
         // 9be: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.supertypeId_ Ljava/util/List;
         // 9c1: iload 3
         // 9c2: bipush 32
         // 9c4: ior
         // 9c5: istore 7
         // 9c7: iload 7
         // 9c9: istore 4
         // 9cb: iload 7
         // 9cd: istore 6
         // 9cf: iload 7
         // 9d1: istore 5
         // 9d3: aload 1
         // 9d4: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.getBytesUntilLimit ()I
         // 9d7: ifle 9fa
         // 9da: iload 7
         // 9dc: istore 4
         // 9de: iload 7
         // 9e0: istore 6
         // 9e2: iload 7
         // 9e4: istore 5
         // 9e6: aload 0
         // 9e7: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.supertypeId_ Ljava/util/List;
         // 9ea: aload 1
         // 9eb: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readInt32 ()I
         // 9ee: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
         // 9f1: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
         // 9f6: pop
         // 9f7: goto 9c7
         // 9fa: iload 7
         // 9fc: istore 4
         // 9fe: iload 7
         // a00: istore 6
         // a02: iload 7
         // a04: istore 5
         // a06: aload 1
         // a07: iload 9
         // a09: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.popLimit (I)V
         // a0c: iload 7
         // a0e: istore 3
         // a0f: goto a6f
         // a12: iload 3
         // a13: istore 7
         // a15: iload 3
         // a16: bipush 32
         // a18: iand
         // a19: bipush 32
         // a1b: if_icmpeq a4f
         // a1e: iload 3
         // a1f: istore 4
         // a21: iload 3
         // a22: istore 6
         // a24: iload 3
         // a25: istore 5
         // a27: new java/util/ArrayList
         // a2a: astore 11
         // a2c: iload 3
         // a2d: istore 4
         // a2f: iload 3
         // a30: istore 6
         // a32: iload 3
         // a33: istore 5
         // a35: aload 11
         // a37: invokespecial java/util/ArrayList.<init> ()V
         // a3a: iload 3
         // a3b: istore 4
         // a3d: iload 3
         // a3e: istore 6
         // a40: iload 3
         // a41: istore 5
         // a43: aload 0
         // a44: aload 11
         // a46: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.supertypeId_ Ljava/util/List;
         // a49: iload 3
         // a4a: bipush 32
         // a4c: ior
         // a4d: istore 7
         // a4f: iload 7
         // a51: istore 4
         // a53: iload 7
         // a55: istore 6
         // a57: iload 7
         // a59: istore 5
         // a5b: aload 0
         // a5c: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.supertypeId_ Ljava/util/List;
         // a5f: aload 1
         // a60: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readInt32 ()I
         // a63: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
         // a66: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
         // a6b: pop
         // a6c: iload 7
         // a6e: istore 3
         // a6f: iload 3
         // a70: istore 4
         // a72: goto ab3
         // a75: iload 3
         // a76: istore 4
         // a78: iload 3
         // a79: istore 6
         // a7b: iload 3
         // a7c: istore 5
         // a7e: aload 0
         // a7f: aload 0
         // a80: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.bitField0_ I
         // a83: bipush 1
         // a84: ior
         // a85: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.bitField0_ I
         // a88: iload 3
         // a89: istore 4
         // a8b: iload 3
         // a8c: istore 6
         // a8e: iload 3
         // a8f: istore 5
         // a91: aload 0
         // a92: aload 1
         // a93: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readInt32 ()I
         // a96: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.flags_ I
         // a99: iload 3
         // a9a: istore 4
         // a9c: goto ab3
         // a9f: bipush 1
         // aa0: istore 8
         // aa2: iload 3
         // aa3: istore 4
         // aa5: goto ab3
         // aa8: iload 3
         // aa9: istore 4
         // aab: iload 10
         // aad: ifne ab3
         // ab0: goto a9f
         // ab3: iload 4
         // ab5: istore 3
         // ab6: goto 033
         // ab9: astore 1
         // aba: goto ae7
         // abd: astore 1
         // abe: iload 6
         // ac0: istore 4
         // ac2: new kotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException
         // ac5: astore 2
         // ac6: iload 6
         // ac8: istore 4
         // aca: aload 2
         // acb: aload 1
         // acc: invokevirtual java/io/IOException.getMessage ()Ljava/lang/String;
         // acf: invokespecial kotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException.<init> (Ljava/lang/String;)V
         // ad2: iload 6
         // ad4: istore 4
         // ad6: aload 2
         // ad7: aload 0
         // ad8: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException.setUnfinishedMessage (Lkotlin/reflect/jvm/internal/impl/protobuf/MessageLite;)Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;
         // adb: athrow
         // adc: astore 1
         // add: iload 5
         // adf: istore 4
         // ae1: aload 1
         // ae2: aload 0
         // ae3: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException.setUnfinishedMessage (Lkotlin/reflect/jvm/internal/impl/protobuf/MessageLite;)Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;
         // ae6: athrow
         // ae7: iload 4
         // ae9: bipush 32
         // aeb: iand
         // aec: bipush 32
         // aee: if_icmpne afc
         // af1: aload 0
         // af2: aload 0
         // af3: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.supertypeId_ Ljava/util/List;
         // af6: invokestatic java/util/Collections.unmodifiableList (Ljava/util/List;)Ljava/util/List;
         // af9: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.supertypeId_ Ljava/util/List;
         // afc: iload 4
         // afe: bipush 8
         // b00: iand
         // b01: bipush 8
         // b03: if_icmpne b11
         // b06: aload 0
         // b07: aload 0
         // b08: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.typeParameter_ Ljava/util/List;
         // b0b: invokestatic java/util/Collections.unmodifiableList (Ljava/util/List;)Ljava/util/List;
         // b0e: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.typeParameter_ Ljava/util/List;
         // b11: iload 4
         // b13: bipush 16
         // b15: iand
         // b16: bipush 16
         // b18: if_icmpne b26
         // b1b: aload 0
         // b1c: aload 0
         // b1d: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.supertype_ Ljava/util/List;
         // b20: invokestatic java/util/Collections.unmodifiableList (Ljava/util/List;)Ljava/util/List;
         // b23: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.supertype_ Ljava/util/List;
         // b26: iload 4
         // b28: bipush 64
         // b2a: iand
         // b2b: bipush 64
         // b2d: if_icmpne b3b
         // b30: aload 0
         // b31: aload 0
         // b32: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.nestedClassName_ Ljava/util/List;
         // b35: invokestatic java/util/Collections.unmodifiableList (Ljava/util/List;)Ljava/util/List;
         // b38: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.nestedClassName_ Ljava/util/List;
         // b3b: iload 4
         // b3d: sipush 128
         // b40: iand
         // b41: sipush 128
         // b44: if_icmpne b52
         // b47: aload 0
         // b48: aload 0
         // b49: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.constructor_ Ljava/util/List;
         // b4c: invokestatic java/util/Collections.unmodifiableList (Ljava/util/List;)Ljava/util/List;
         // b4f: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.constructor_ Ljava/util/List;
         // b52: iload 4
         // b54: sipush 256
         // b57: iand
         // b58: sipush 256
         // b5b: if_icmpne b69
         // b5e: aload 0
         // b5f: aload 0
         // b60: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.function_ Ljava/util/List;
         // b63: invokestatic java/util/Collections.unmodifiableList (Ljava/util/List;)Ljava/util/List;
         // b66: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.function_ Ljava/util/List;
         // b69: iload 4
         // b6b: sipush 512
         // b6e: iand
         // b6f: sipush 512
         // b72: if_icmpne b80
         // b75: aload 0
         // b76: aload 0
         // b77: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.property_ Ljava/util/List;
         // b7a: invokestatic java/util/Collections.unmodifiableList (Ljava/util/List;)Ljava/util/List;
         // b7d: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.property_ Ljava/util/List;
         // b80: iload 4
         // b82: sipush 1024
         // b85: iand
         // b86: sipush 1024
         // b89: if_icmpne b97
         // b8c: aload 0
         // b8d: aload 0
         // b8e: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.typeAlias_ Ljava/util/List;
         // b91: invokestatic java/util/Collections.unmodifiableList (Ljava/util/List;)Ljava/util/List;
         // b94: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.typeAlias_ Ljava/util/List;
         // b97: iload 4
         // b99: sipush 2048
         // b9c: iand
         // b9d: sipush 2048
         // ba0: if_icmpne bae
         // ba3: aload 0
         // ba4: aload 0
         // ba5: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.enumEntry_ Ljava/util/List;
         // ba8: invokestatic java/util/Collections.unmodifiableList (Ljava/util/List;)Ljava/util/List;
         // bab: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.enumEntry_ Ljava/util/List;
         // bae: iload 4
         // bb0: sipush 4096
         // bb3: iand
         // bb4: sipush 4096
         // bb7: if_icmpne bc5
         // bba: aload 0
         // bbb: aload 0
         // bbc: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.sealedSubclassFqName_ Ljava/util/List;
         // bbf: invokestatic java/util/Collections.unmodifiableList (Ljava/util/List;)Ljava/util/List;
         // bc2: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.sealedSubclassFqName_ Ljava/util/List;
         // bc5: iload 4
         // bc7: ldc 131072
         // bc9: iand
         // bca: ldc 131072
         // bcc: if_icmpne bda
         // bcf: aload 0
         // bd0: aload 0
         // bd1: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.versionRequirement_ Ljava/util/List;
         // bd4: invokestatic java/util/Collections.unmodifiableList (Ljava/util/List;)Ljava/util/List;
         // bd7: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.versionRequirement_ Ljava/util/List;
         // bda: aload 15
         // bdc: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream.flush ()V
         // bdf: aload 0
         // be0: aload 14
         // be2: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/ByteString$Output.toByteString ()Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // be5: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.unknownFields Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // be8: goto bf7
         // beb: astore 1
         // bec: aload 0
         // bed: aload 14
         // bef: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/ByteString$Output.toByteString ()Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // bf2: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.unknownFields Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // bf5: aload 1
         // bf6: athrow
         // bf7: aload 0
         // bf8: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.makeExtensionsImmutable ()V
         // bfb: aload 1
         // bfc: athrow
         // bfd: iload 3
         // bfe: bipush 32
         // c00: iand
         // c01: bipush 32
         // c03: if_icmpne c11
         // c06: aload 0
         // c07: aload 0
         // c08: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.supertypeId_ Ljava/util/List;
         // c0b: invokestatic java/util/Collections.unmodifiableList (Ljava/util/List;)Ljava/util/List;
         // c0e: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.supertypeId_ Ljava/util/List;
         // c11: iload 3
         // c12: bipush 8
         // c14: iand
         // c15: bipush 8
         // c17: if_icmpne c25
         // c1a: aload 0
         // c1b: aload 0
         // c1c: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.typeParameter_ Ljava/util/List;
         // c1f: invokestatic java/util/Collections.unmodifiableList (Ljava/util/List;)Ljava/util/List;
         // c22: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.typeParameter_ Ljava/util/List;
         // c25: iload 3
         // c26: bipush 16
         // c28: iand
         // c29: bipush 16
         // c2b: if_icmpne c39
         // c2e: aload 0
         // c2f: aload 0
         // c30: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.supertype_ Ljava/util/List;
         // c33: invokestatic java/util/Collections.unmodifiableList (Ljava/util/List;)Ljava/util/List;
         // c36: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.supertype_ Ljava/util/List;
         // c39: iload 3
         // c3a: bipush 64
         // c3c: iand
         // c3d: bipush 64
         // c3f: if_icmpne c4d
         // c42: aload 0
         // c43: aload 0
         // c44: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.nestedClassName_ Ljava/util/List;
         // c47: invokestatic java/util/Collections.unmodifiableList (Ljava/util/List;)Ljava/util/List;
         // c4a: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.nestedClassName_ Ljava/util/List;
         // c4d: iload 3
         // c4e: sipush 128
         // c51: iand
         // c52: sipush 128
         // c55: if_icmpne c63
         // c58: aload 0
         // c59: aload 0
         // c5a: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.constructor_ Ljava/util/List;
         // c5d: invokestatic java/util/Collections.unmodifiableList (Ljava/util/List;)Ljava/util/List;
         // c60: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.constructor_ Ljava/util/List;
         // c63: iload 3
         // c64: sipush 256
         // c67: iand
         // c68: sipush 256
         // c6b: if_icmpne c79
         // c6e: aload 0
         // c6f: aload 0
         // c70: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.function_ Ljava/util/List;
         // c73: invokestatic java/util/Collections.unmodifiableList (Ljava/util/List;)Ljava/util/List;
         // c76: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.function_ Ljava/util/List;
         // c79: iload 3
         // c7a: sipush 512
         // c7d: iand
         // c7e: sipush 512
         // c81: if_icmpne c8f
         // c84: aload 0
         // c85: aload 0
         // c86: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.property_ Ljava/util/List;
         // c89: invokestatic java/util/Collections.unmodifiableList (Ljava/util/List;)Ljava/util/List;
         // c8c: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.property_ Ljava/util/List;
         // c8f: iload 3
         // c90: sipush 1024
         // c93: iand
         // c94: sipush 1024
         // c97: if_icmpne ca5
         // c9a: aload 0
         // c9b: aload 0
         // c9c: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.typeAlias_ Ljava/util/List;
         // c9f: invokestatic java/util/Collections.unmodifiableList (Ljava/util/List;)Ljava/util/List;
         // ca2: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.typeAlias_ Ljava/util/List;
         // ca5: iload 3
         // ca6: sipush 2048
         // ca9: iand
         // caa: sipush 2048
         // cad: if_icmpne cbb
         // cb0: aload 0
         // cb1: aload 0
         // cb2: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.enumEntry_ Ljava/util/List;
         // cb5: invokestatic java/util/Collections.unmodifiableList (Ljava/util/List;)Ljava/util/List;
         // cb8: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.enumEntry_ Ljava/util/List;
         // cbb: iload 3
         // cbc: sipush 4096
         // cbf: iand
         // cc0: sipush 4096
         // cc3: if_icmpne cd1
         // cc6: aload 0
         // cc7: aload 0
         // cc8: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.sealedSubclassFqName_ Ljava/util/List;
         // ccb: invokestatic java/util/Collections.unmodifiableList (Ljava/util/List;)Ljava/util/List;
         // cce: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.sealedSubclassFqName_ Ljava/util/List;
         // cd1: iload 3
         // cd2: ldc 131072
         // cd4: iand
         // cd5: ldc 131072
         // cd7: if_icmpne ce5
         // cda: aload 0
         // cdb: aload 0
         // cdc: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.versionRequirement_ Ljava/util/List;
         // cdf: invokestatic java/util/Collections.unmodifiableList (Ljava/util/List;)Ljava/util/List;
         // ce2: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.versionRequirement_ Ljava/util/List;
         // ce5: aload 15
         // ce7: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream.flush ()V
         // cea: aload 0
         // ceb: aload 14
         // ced: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/ByteString$Output.toByteString ()Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // cf0: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.unknownFields Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // cf3: goto d02
         // cf6: astore 1
         // cf7: aload 0
         // cf8: aload 14
         // cfa: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/ByteString$Output.toByteString ()Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // cfd: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.unknownFields Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // d00: aload 1
         // d01: athrow
         // d02: aload 0
         // d03: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.makeExtensionsImmutable ()V
         // d06: return
         // d07: astore 2
         // d08: goto bdf
         // d0b: astore 1
         // d0c: goto cea
      }

      private Class(GeneratedMessageLite.ExtendableBuilder<ProtoBuf.Class, ?> var1) {
         super(var1);
         this.nestedClassNameMemoizedSerializedSize = -1;
         this.sealedSubclassFqNameMemoizedSerializedSize = -1;
         this.memoizedIsInitialized = -1;
         this.memoizedSerializedSize = -1;
         this.unknownFields = var1.getUnknownFields();
      }

      private Class(boolean var1) {
         this.nestedClassNameMemoizedSerializedSize = -1;
         this.sealedSubclassFqNameMemoizedSerializedSize = -1;
         this.memoizedIsInitialized = -1;
         this.memoizedSerializedSize = -1;
         this.unknownFields = ByteString.EMPTY;
      }

      public static ProtoBuf.Class getDefaultInstance() {
         return defaultInstance;
      }

      private void initFields() {
         this.flags_ = 6;
         this.fqName_ = 0;
         this.companionObjectName_ = 0;
         this.typeParameter_ = Collections.emptyList();
         this.supertype_ = Collections.emptyList();
         this.supertypeId_ = Collections.emptyList();
         this.nestedClassName_ = Collections.emptyList();
         this.constructor_ = Collections.emptyList();
         this.function_ = Collections.emptyList();
         this.property_ = Collections.emptyList();
         this.typeAlias_ = Collections.emptyList();
         this.enumEntry_ = Collections.emptyList();
         this.sealedSubclassFqName_ = Collections.emptyList();
         this.inlineClassUnderlyingPropertyName_ = 0;
         this.inlineClassUnderlyingType_ = ProtoBuf.Type.getDefaultInstance();
         this.inlineClassUnderlyingTypeId_ = 0;
         this.typeTable_ = ProtoBuf.TypeTable.getDefaultInstance();
         this.versionRequirement_ = Collections.emptyList();
         this.versionRequirementTable_ = ProtoBuf.VersionRequirementTable.getDefaultInstance();
      }

      public static ProtoBuf.Class.Builder newBuilder() {
         return ProtoBuf.Class.Builder.create();
      }

      public static ProtoBuf.Class.Builder newBuilder(ProtoBuf.Class var0) {
         return newBuilder().mergeFrom(var0);
      }

      public static ProtoBuf.Class parseFrom(InputStream var0, ExtensionRegistryLite var1) throws IOException {
         return PARSER.parseFrom(var0, var1);
      }

      public int getCompanionObjectName() {
         return this.companionObjectName_;
      }

      public ProtoBuf.Constructor getConstructor(int var1) {
         return this.constructor_.get(var1);
      }

      public int getConstructorCount() {
         return this.constructor_.size();
      }

      public List<ProtoBuf.Constructor> getConstructorList() {
         return this.constructor_;
      }

      public ProtoBuf.Class getDefaultInstanceForType() {
         return defaultInstance;
      }

      public ProtoBuf.EnumEntry getEnumEntry(int var1) {
         return this.enumEntry_.get(var1);
      }

      public int getEnumEntryCount() {
         return this.enumEntry_.size();
      }

      public List<ProtoBuf.EnumEntry> getEnumEntryList() {
         return this.enumEntry_;
      }

      public int getFlags() {
         return this.flags_;
      }

      public int getFqName() {
         return this.fqName_;
      }

      public ProtoBuf.Function getFunction(int var1) {
         return this.function_.get(var1);
      }

      public int getFunctionCount() {
         return this.function_.size();
      }

      public List<ProtoBuf.Function> getFunctionList() {
         return this.function_;
      }

      public int getInlineClassUnderlyingPropertyName() {
         return this.inlineClassUnderlyingPropertyName_;
      }

      public ProtoBuf.Type getInlineClassUnderlyingType() {
         return this.inlineClassUnderlyingType_;
      }

      public int getInlineClassUnderlyingTypeId() {
         return this.inlineClassUnderlyingTypeId_;
      }

      public List<Integer> getNestedClassNameList() {
         return this.nestedClassName_;
      }

      @Override
      public Parser<ProtoBuf.Class> getParserForType() {
         return PARSER;
      }

      public ProtoBuf.Property getProperty(int var1) {
         return this.property_.get(var1);
      }

      public int getPropertyCount() {
         return this.property_.size();
      }

      public List<ProtoBuf.Property> getPropertyList() {
         return this.property_;
      }

      public List<Integer> getSealedSubclassFqNameList() {
         return this.sealedSubclassFqName_;
      }

      @Override
      public int getSerializedSize() {
         int var1 = this.memoizedSerializedSize;
         if (var1 != -1) {
            return var1;
         } else {
            var1 = this.bitField0_;
            byte var4 = 0;
            if ((var1 & 1) == 1) {
               var1 = CodedOutputStream.computeInt32Size(1, this.flags_) + 0;
            } else {
               var1 = 0;
            }

            int var3 = 0;

            int var2;
            for (var2 = 0; var3 < this.supertypeId_.size(); var3++) {
               var2 += CodedOutputStream.computeInt32SizeNoTag(this.supertypeId_.get(var3));
            }

            var3 = var1 + var2;
            var1 = var3;
            if (!this.getSupertypeIdList().isEmpty()) {
               var1 = var3 + 1 + CodedOutputStream.computeInt32SizeNoTag(var2);
            }

            this.supertypeIdMemoizedSerializedSize = var2;
            var2 = var1;
            if ((this.bitField0_ & 2) == 2) {
               var2 = var1 + CodedOutputStream.computeInt32Size(3, this.fqName_);
            }

            var1 = var2;
            if ((this.bitField0_ & 4) == 4) {
               var1 = var2 + CodedOutputStream.computeInt32Size(4, this.companionObjectName_);
            }

            for (int var16 = 0; var16 < this.typeParameter_.size(); var16++) {
               var1 += CodedOutputStream.computeMessageSize(5, this.typeParameter_.get(var16));
            }

            for (int var17 = 0; var17 < this.supertype_.size(); var17++) {
               var1 += CodedOutputStream.computeMessageSize(6, this.supertype_.get(var17));
            }

            var3 = 0;

            for (var2 = 0; var3 < this.nestedClassName_.size(); var3++) {
               var2 += CodedOutputStream.computeInt32SizeNoTag(this.nestedClassName_.get(var3));
            }

            var3 = var1 + var2;
            var1 = var3;
            if (!this.getNestedClassNameList().isEmpty()) {
               var1 = var3 + 1 + CodedOutputStream.computeInt32SizeNoTag(var2);
            }

            this.nestedClassNameMemoizedSerializedSize = var2;

            for (int var19 = 0; var19 < this.constructor_.size(); var19++) {
               var1 += CodedOutputStream.computeMessageSize(8, this.constructor_.get(var19));
            }

            for (int var20 = 0; var20 < this.function_.size(); var20++) {
               var1 += CodedOutputStream.computeMessageSize(9, this.function_.get(var20));
            }

            for (int var21 = 0; var21 < this.property_.size(); var21++) {
               var1 += CodedOutputStream.computeMessageSize(10, this.property_.get(var21));
            }

            for (int var22 = 0; var22 < this.typeAlias_.size(); var22++) {
               var1 += CodedOutputStream.computeMessageSize(11, this.typeAlias_.get(var22));
            }

            for (int var23 = 0; var23 < this.enumEntry_.size(); var23++) {
               var1 += CodedOutputStream.computeMessageSize(13, this.enumEntry_.get(var23));
            }

            var3 = 0;

            for (var2 = 0; var3 < this.sealedSubclassFqName_.size(); var3++) {
               var2 += CodedOutputStream.computeInt32SizeNoTag(this.sealedSubclassFqName_.get(var3));
            }

            var3 = var1 + var2;
            var1 = var3;
            if (!this.getSealedSubclassFqNameList().isEmpty()) {
               var1 = var3 + 2 + CodedOutputStream.computeInt32SizeNoTag(var2);
            }

            this.sealedSubclassFqNameMemoizedSerializedSize = var2;
            var3 = var1;
            if ((this.bitField0_ & 8) == 8) {
               var3 = var1 + CodedOutputStream.computeInt32Size(17, this.inlineClassUnderlyingPropertyName_);
            }

            var2 = var3;
            if ((this.bitField0_ & 16) == 16) {
               var2 = var3 + CodedOutputStream.computeMessageSize(18, this.inlineClassUnderlyingType_);
            }

            var1 = var2;
            if ((this.bitField0_ & 32) == 32) {
               var1 = var2 + CodedOutputStream.computeInt32Size(19, this.inlineClassUnderlyingTypeId_);
            }

            var2 = var1;
            if ((this.bitField0_ & 64) == 64) {
               var2 = var1 + CodedOutputStream.computeMessageSize(30, this.typeTable_);
            }

            var3 = 0;

            for (int var12 = var4; var12 < this.versionRequirement_.size(); var12++) {
               var3 += CodedOutputStream.computeInt32SizeNoTag(this.versionRequirement_.get(var12));
            }

            var2 = var2 + var3 + this.getVersionRequirementList().size() * 2;
            var1 = var2;
            if ((this.bitField0_ & 128) == 128) {
               var1 = var2 + CodedOutputStream.computeMessageSize(32, this.versionRequirementTable_);
            }

            var1 = var1 + this.extensionsSerializedSize() + this.unknownFields.size();
            this.memoizedSerializedSize = var1;
            return var1;
         }
      }

      public ProtoBuf.Type getSupertype(int var1) {
         return this.supertype_.get(var1);
      }

      public int getSupertypeCount() {
         return this.supertype_.size();
      }

      public List<Integer> getSupertypeIdList() {
         return this.supertypeId_;
      }

      public List<ProtoBuf.Type> getSupertypeList() {
         return this.supertype_;
      }

      public ProtoBuf.TypeAlias getTypeAlias(int var1) {
         return this.typeAlias_.get(var1);
      }

      public int getTypeAliasCount() {
         return this.typeAlias_.size();
      }

      public List<ProtoBuf.TypeAlias> getTypeAliasList() {
         return this.typeAlias_;
      }

      public ProtoBuf.TypeParameter getTypeParameter(int var1) {
         return this.typeParameter_.get(var1);
      }

      public int getTypeParameterCount() {
         return this.typeParameter_.size();
      }

      public List<ProtoBuf.TypeParameter> getTypeParameterList() {
         return this.typeParameter_;
      }

      public ProtoBuf.TypeTable getTypeTable() {
         return this.typeTable_;
      }

      public List<Integer> getVersionRequirementList() {
         return this.versionRequirement_;
      }

      public ProtoBuf.VersionRequirementTable getVersionRequirementTable() {
         return this.versionRequirementTable_;
      }

      public boolean hasCompanionObjectName() {
         boolean var1;
         if ((this.bitField0_ & 4) == 4) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean hasFlags() {
         int var1 = this.bitField0_;
         boolean var2 = true;
         if ((var1 & 1) != 1) {
            var2 = false;
         }

         return var2;
      }

      public boolean hasFqName() {
         boolean var1;
         if ((this.bitField0_ & 2) == 2) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean hasInlineClassUnderlyingPropertyName() {
         boolean var1;
         if ((this.bitField0_ & 8) == 8) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean hasInlineClassUnderlyingType() {
         boolean var1;
         if ((this.bitField0_ & 16) == 16) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean hasInlineClassUnderlyingTypeId() {
         boolean var1;
         if ((this.bitField0_ & 32) == 32) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean hasTypeTable() {
         boolean var1;
         if ((this.bitField0_ & 64) == 64) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean hasVersionRequirementTable() {
         boolean var1;
         if ((this.bitField0_ & 128) == 128) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      @Override
      public final boolean isInitialized() {
         byte var1 = this.memoizedIsInitialized;
         if (var1 == 1) {
            return true;
         } else if (var1 == 0) {
            return false;
         } else if (!this.hasFqName()) {
            this.memoizedIsInitialized = 0;
            return false;
         } else {
            for (int var2 = 0; var2 < this.getTypeParameterCount(); var2++) {
               if (!this.getTypeParameter(var2).isInitialized()) {
                  this.memoizedIsInitialized = 0;
                  return false;
               }
            }

            for (int var3 = 0; var3 < this.getSupertypeCount(); var3++) {
               if (!this.getSupertype(var3).isInitialized()) {
                  this.memoizedIsInitialized = 0;
                  return false;
               }
            }

            for (int var4 = 0; var4 < this.getConstructorCount(); var4++) {
               if (!this.getConstructor(var4).isInitialized()) {
                  this.memoizedIsInitialized = 0;
                  return false;
               }
            }

            for (int var5 = 0; var5 < this.getFunctionCount(); var5++) {
               if (!this.getFunction(var5).isInitialized()) {
                  this.memoizedIsInitialized = 0;
                  return false;
               }
            }

            for (int var6 = 0; var6 < this.getPropertyCount(); var6++) {
               if (!this.getProperty(var6).isInitialized()) {
                  this.memoizedIsInitialized = 0;
                  return false;
               }
            }

            for (int var7 = 0; var7 < this.getTypeAliasCount(); var7++) {
               if (!this.getTypeAlias(var7).isInitialized()) {
                  this.memoizedIsInitialized = 0;
                  return false;
               }
            }

            for (int var8 = 0; var8 < this.getEnumEntryCount(); var8++) {
               if (!this.getEnumEntry(var8).isInitialized()) {
                  this.memoizedIsInitialized = 0;
                  return false;
               }
            }

            if (this.hasInlineClassUnderlyingType() && !this.getInlineClassUnderlyingType().isInitialized()) {
               this.memoizedIsInitialized = 0;
               return false;
            } else if (this.hasTypeTable() && !this.getTypeTable().isInitialized()) {
               this.memoizedIsInitialized = 0;
               return false;
            } else if (!this.extensionsAreInitialized()) {
               this.memoizedIsInitialized = 0;
               return false;
            } else {
               this.memoizedIsInitialized = 1;
               return true;
            }
         }
      }

      public ProtoBuf.Class.Builder newBuilderForType() {
         return newBuilder();
      }

      public ProtoBuf.Class.Builder toBuilder() {
         return newBuilder(this);
      }

      @Override
      public void writeTo(CodedOutputStream var1) throws IOException {
         this.getSerializedSize();
         GeneratedMessageLite.ExtendableMessage.ExtensionWriter var4 = this.newExtensionWriter();
         if ((this.bitField0_ & 1) == 1) {
            var1.writeInt32(1, this.flags_);
         }

         if (this.getSupertypeIdList().size() > 0) {
            var1.writeRawVarint32(18);
            var1.writeRawVarint32(this.supertypeIdMemoizedSerializedSize);
         }

         byte var3 = 0;

         for (int var2 = 0; var2 < this.supertypeId_.size(); var2++) {
            var1.writeInt32NoTag(this.supertypeId_.get(var2));
         }

         if ((this.bitField0_ & 2) == 2) {
            var1.writeInt32(3, this.fqName_);
         }

         if ((this.bitField0_ & 4) == 4) {
            var1.writeInt32(4, this.companionObjectName_);
         }

         for (int var5 = 0; var5 < this.typeParameter_.size(); var5++) {
            var1.writeMessage(5, this.typeParameter_.get(var5));
         }

         for (int var6 = 0; var6 < this.supertype_.size(); var6++) {
            var1.writeMessage(6, this.supertype_.get(var6));
         }

         if (this.getNestedClassNameList().size() > 0) {
            var1.writeRawVarint32(58);
            var1.writeRawVarint32(this.nestedClassNameMemoizedSerializedSize);
         }

         for (int var7 = 0; var7 < this.nestedClassName_.size(); var7++) {
            var1.writeInt32NoTag(this.nestedClassName_.get(var7));
         }

         for (int var8 = 0; var8 < this.constructor_.size(); var8++) {
            var1.writeMessage(8, this.constructor_.get(var8));
         }

         for (int var9 = 0; var9 < this.function_.size(); var9++) {
            var1.writeMessage(9, this.function_.get(var9));
         }

         for (int var10 = 0; var10 < this.property_.size(); var10++) {
            var1.writeMessage(10, this.property_.get(var10));
         }

         for (int var11 = 0; var11 < this.typeAlias_.size(); var11++) {
            var1.writeMessage(11, this.typeAlias_.get(var11));
         }

         for (int var12 = 0; var12 < this.enumEntry_.size(); var12++) {
            var1.writeMessage(13, this.enumEntry_.get(var12));
         }

         if (this.getSealedSubclassFqNameList().size() > 0) {
            var1.writeRawVarint32(130);
            var1.writeRawVarint32(this.sealedSubclassFqNameMemoizedSerializedSize);
         }

         for (int var13 = 0; var13 < this.sealedSubclassFqName_.size(); var13++) {
            var1.writeInt32NoTag(this.sealedSubclassFqName_.get(var13));
         }

         if ((this.bitField0_ & 8) == 8) {
            var1.writeInt32(17, this.inlineClassUnderlyingPropertyName_);
         }

         if ((this.bitField0_ & 16) == 16) {
            var1.writeMessage(18, this.inlineClassUnderlyingType_);
         }

         if ((this.bitField0_ & 32) == 32) {
            var1.writeInt32(19, this.inlineClassUnderlyingTypeId_);
         }

         int var14 = var3;
         if ((this.bitField0_ & 64) == 64) {
            var1.writeMessage(30, this.typeTable_);
            var14 = var3;
         }

         while (var14 < this.versionRequirement_.size()) {
            var1.writeInt32(31, this.versionRequirement_.get(var14));
            var14++;
         }

         if ((this.bitField0_ & 128) == 128) {
            var1.writeMessage(32, this.versionRequirementTable_);
         }

         var4.writeUntil(19000, var1);
         var1.writeRawBytes(this.unknownFields);
      }

      public static final class Builder
         extends GeneratedMessageLite.ExtendableBuilder<ProtoBuf.Class, ProtoBuf.Class.Builder>
         implements ProtoBuf$ClassOrBuilder {
         private int bitField0_;
         private int companionObjectName_;
         private List<ProtoBuf.Constructor> constructor_;
         private List<ProtoBuf.EnumEntry> enumEntry_;
         private int flags_ = 6;
         private int fqName_;
         private List<ProtoBuf.Function> function_;
         private int inlineClassUnderlyingPropertyName_;
         private int inlineClassUnderlyingTypeId_;
         private ProtoBuf.Type inlineClassUnderlyingType_;
         private List<Integer> nestedClassName_;
         private List<ProtoBuf.Property> property_;
         private List<Integer> sealedSubclassFqName_;
         private List<Integer> supertypeId_;
         private List<ProtoBuf.Type> supertype_;
         private List<ProtoBuf.TypeAlias> typeAlias_;
         private List<ProtoBuf.TypeParameter> typeParameter_ = Collections.emptyList();
         private ProtoBuf.TypeTable typeTable_;
         private ProtoBuf.VersionRequirementTable versionRequirementTable_;
         private List<Integer> versionRequirement_;

         private Builder() {
            this.supertype_ = Collections.emptyList();
            this.supertypeId_ = Collections.emptyList();
            this.nestedClassName_ = Collections.emptyList();
            this.constructor_ = Collections.emptyList();
            this.function_ = Collections.emptyList();
            this.property_ = Collections.emptyList();
            this.typeAlias_ = Collections.emptyList();
            this.enumEntry_ = Collections.emptyList();
            this.sealedSubclassFqName_ = Collections.emptyList();
            this.inlineClassUnderlyingType_ = ProtoBuf.Type.getDefaultInstance();
            this.typeTable_ = ProtoBuf.TypeTable.getDefaultInstance();
            this.versionRequirement_ = Collections.emptyList();
            this.versionRequirementTable_ = ProtoBuf.VersionRequirementTable.getDefaultInstance();
            this.maybeForceBuilderInitialization();
         }

         private static ProtoBuf.Class.Builder create() {
            return new ProtoBuf.Class.Builder();
         }

         private void ensureConstructorIsMutable() {
            if ((this.bitField0_ & 128) != 128) {
               this.constructor_ = new ArrayList<>(this.constructor_);
               this.bitField0_ |= 128;
            }
         }

         private void ensureEnumEntryIsMutable() {
            if ((this.bitField0_ & 2048) != 2048) {
               this.enumEntry_ = new ArrayList<>(this.enumEntry_);
               this.bitField0_ |= 2048;
            }
         }

         private void ensureFunctionIsMutable() {
            if ((this.bitField0_ & 256) != 256) {
               this.function_ = new ArrayList<>(this.function_);
               this.bitField0_ |= 256;
            }
         }

         private void ensureNestedClassNameIsMutable() {
            if ((this.bitField0_ & 64) != 64) {
               this.nestedClassName_ = new ArrayList<>(this.nestedClassName_);
               this.bitField0_ |= 64;
            }
         }

         private void ensurePropertyIsMutable() {
            if ((this.bitField0_ & 512) != 512) {
               this.property_ = new ArrayList<>(this.property_);
               this.bitField0_ |= 512;
            }
         }

         private void ensureSealedSubclassFqNameIsMutable() {
            if ((this.bitField0_ & 4096) != 4096) {
               this.sealedSubclassFqName_ = new ArrayList<>(this.sealedSubclassFqName_);
               this.bitField0_ |= 4096;
            }
         }

         private void ensureSupertypeIdIsMutable() {
            if ((this.bitField0_ & 32) != 32) {
               this.supertypeId_ = new ArrayList<>(this.supertypeId_);
               this.bitField0_ |= 32;
            }
         }

         private void ensureSupertypeIsMutable() {
            if ((this.bitField0_ & 16) != 16) {
               this.supertype_ = new ArrayList<>(this.supertype_);
               this.bitField0_ |= 16;
            }
         }

         private void ensureTypeAliasIsMutable() {
            if ((this.bitField0_ & 1024) != 1024) {
               this.typeAlias_ = new ArrayList<>(this.typeAlias_);
               this.bitField0_ |= 1024;
            }
         }

         private void ensureTypeParameterIsMutable() {
            if ((this.bitField0_ & 8) != 8) {
               this.typeParameter_ = new ArrayList<>(this.typeParameter_);
               this.bitField0_ |= 8;
            }
         }

         private void ensureVersionRequirementIsMutable() {
            if ((this.bitField0_ & 131072) != 131072) {
               this.versionRequirement_ = new ArrayList<>(this.versionRequirement_);
               this.bitField0_ |= 131072;
            }
         }

         private void maybeForceBuilderInitialization() {
         }

         public ProtoBuf.Class build() {
            ProtoBuf.Class var1 = this.buildPartial();
            if (var1.isInitialized()) {
               return var1;
            } else {
               throw newUninitializedMessageException(var1);
            }
         }

         public ProtoBuf.Class buildPartial() {
            ProtoBuf.Class var5 = new ProtoBuf.Class(this);
            int var4 = this.bitField0_;
            int var2 = 1;
            if ((var4 & 1) != 1) {
               var2 = 0;
            }

            var5.flags_ = this.flags_;
            int var1 = var2;
            if ((var4 & 2) == 2) {
               var1 = var2 | 2;
            }

            var5.fqName_ = this.fqName_;
            int var3 = var1;
            if ((var4 & 4) == 4) {
               var3 = var1 | 4;
            }

            var5.companionObjectName_ = this.companionObjectName_;
            if ((this.bitField0_ & 8) == 8) {
               this.typeParameter_ = Collections.unmodifiableList(this.typeParameter_);
               this.bitField0_ &= -9;
            }

            var5.typeParameter_ = this.typeParameter_;
            if ((this.bitField0_ & 16) == 16) {
               this.supertype_ = Collections.unmodifiableList(this.supertype_);
               this.bitField0_ &= -17;
            }

            var5.supertype_ = this.supertype_;
            if ((this.bitField0_ & 32) == 32) {
               this.supertypeId_ = Collections.unmodifiableList(this.supertypeId_);
               this.bitField0_ &= -33;
            }

            var5.supertypeId_ = this.supertypeId_;
            if ((this.bitField0_ & 64) == 64) {
               this.nestedClassName_ = Collections.unmodifiableList(this.nestedClassName_);
               this.bitField0_ &= -65;
            }

            var5.nestedClassName_ = this.nestedClassName_;
            if ((this.bitField0_ & 128) == 128) {
               this.constructor_ = Collections.unmodifiableList(this.constructor_);
               this.bitField0_ &= -129;
            }

            var5.constructor_ = this.constructor_;
            if ((this.bitField0_ & 256) == 256) {
               this.function_ = Collections.unmodifiableList(this.function_);
               this.bitField0_ &= -257;
            }

            var5.function_ = this.function_;
            if ((this.bitField0_ & 512) == 512) {
               this.property_ = Collections.unmodifiableList(this.property_);
               this.bitField0_ &= -513;
            }

            var5.property_ = this.property_;
            if ((this.bitField0_ & 1024) == 1024) {
               this.typeAlias_ = Collections.unmodifiableList(this.typeAlias_);
               this.bitField0_ &= -1025;
            }

            var5.typeAlias_ = this.typeAlias_;
            if ((this.bitField0_ & 2048) == 2048) {
               this.enumEntry_ = Collections.unmodifiableList(this.enumEntry_);
               this.bitField0_ &= -2049;
            }

            var5.enumEntry_ = this.enumEntry_;
            if ((this.bitField0_ & 4096) == 4096) {
               this.sealedSubclassFqName_ = Collections.unmodifiableList(this.sealedSubclassFqName_);
               this.bitField0_ &= -4097;
            }

            var5.sealedSubclassFqName_ = this.sealedSubclassFqName_;
            var2 = var3;
            if ((var4 & 8192) == 8192) {
               var2 = var3 | 8;
            }

            var5.inlineClassUnderlyingPropertyName_ = this.inlineClassUnderlyingPropertyName_;
            var1 = var2;
            if ((var4 & 16384) == 16384) {
               var1 = var2 | 16;
            }

            var5.inlineClassUnderlyingType_ = this.inlineClassUnderlyingType_;
            var2 = var1;
            if ((var4 & 32768) == 32768) {
               var2 = var1 | 32;
            }

            var5.inlineClassUnderlyingTypeId_ = this.inlineClassUnderlyingTypeId_;
            var1 = var2;
            if ((var4 & 65536) == 65536) {
               var1 = var2 | 64;
            }

            var5.typeTable_ = this.typeTable_;
            if ((this.bitField0_ & 131072) == 131072) {
               this.versionRequirement_ = Collections.unmodifiableList(this.versionRequirement_);
               this.bitField0_ &= -131073;
            }

            var5.versionRequirement_ = this.versionRequirement_;
            var2 = var1;
            if ((var4 & 262144) == 262144) {
               var2 = var1 | 128;
            }

            var5.versionRequirementTable_ = this.versionRequirementTable_;
            var5.bitField0_ = var2;
            return var5;
         }

         public ProtoBuf.Class.Builder clone() {
            return create().mergeFrom(this.buildPartial());
         }

         public ProtoBuf.Constructor getConstructor(int var1) {
            return this.constructor_.get(var1);
         }

         public int getConstructorCount() {
            return this.constructor_.size();
         }

         public ProtoBuf.Class getDefaultInstanceForType() {
            return ProtoBuf.Class.getDefaultInstance();
         }

         public ProtoBuf.EnumEntry getEnumEntry(int var1) {
            return this.enumEntry_.get(var1);
         }

         public int getEnumEntryCount() {
            return this.enumEntry_.size();
         }

         public ProtoBuf.Function getFunction(int var1) {
            return this.function_.get(var1);
         }

         public int getFunctionCount() {
            return this.function_.size();
         }

         public ProtoBuf.Type getInlineClassUnderlyingType() {
            return this.inlineClassUnderlyingType_;
         }

         public ProtoBuf.Property getProperty(int var1) {
            return this.property_.get(var1);
         }

         public int getPropertyCount() {
            return this.property_.size();
         }

         public ProtoBuf.Type getSupertype(int var1) {
            return this.supertype_.get(var1);
         }

         public int getSupertypeCount() {
            return this.supertype_.size();
         }

         public ProtoBuf.TypeAlias getTypeAlias(int var1) {
            return this.typeAlias_.get(var1);
         }

         public int getTypeAliasCount() {
            return this.typeAlias_.size();
         }

         public ProtoBuf.TypeParameter getTypeParameter(int var1) {
            return this.typeParameter_.get(var1);
         }

         public int getTypeParameterCount() {
            return this.typeParameter_.size();
         }

         public ProtoBuf.TypeTable getTypeTable() {
            return this.typeTable_;
         }

         public boolean hasFqName() {
            boolean var1;
            if ((this.bitField0_ & 2) == 2) {
               var1 = true;
            } else {
               var1 = false;
            }

            return var1;
         }

         public boolean hasInlineClassUnderlyingType() {
            boolean var1;
            if ((this.bitField0_ & 16384) == 16384) {
               var1 = true;
            } else {
               var1 = false;
            }

            return var1;
         }

         public boolean hasTypeTable() {
            boolean var1;
            if ((this.bitField0_ & 65536) == 65536) {
               var1 = true;
            } else {
               var1 = false;
            }

            return var1;
         }

         @Override
         public final boolean isInitialized() {
            if (!this.hasFqName()) {
               return false;
            } else {
               for (int var1 = 0; var1 < this.getTypeParameterCount(); var1++) {
                  if (!this.getTypeParameter(var1).isInitialized()) {
                     return false;
                  }
               }

               for (int var2 = 0; var2 < this.getSupertypeCount(); var2++) {
                  if (!this.getSupertype(var2).isInitialized()) {
                     return false;
                  }
               }

               for (int var3 = 0; var3 < this.getConstructorCount(); var3++) {
                  if (!this.getConstructor(var3).isInitialized()) {
                     return false;
                  }
               }

               for (int var4 = 0; var4 < this.getFunctionCount(); var4++) {
                  if (!this.getFunction(var4).isInitialized()) {
                     return false;
                  }
               }

               for (int var5 = 0; var5 < this.getPropertyCount(); var5++) {
                  if (!this.getProperty(var5).isInitialized()) {
                     return false;
                  }
               }

               for (int var6 = 0; var6 < this.getTypeAliasCount(); var6++) {
                  if (!this.getTypeAlias(var6).isInitialized()) {
                     return false;
                  }
               }

               for (int var7 = 0; var7 < this.getEnumEntryCount(); var7++) {
                  if (!this.getEnumEntry(var7).isInitialized()) {
                     return false;
                  }
               }

               if (this.hasInlineClassUnderlyingType() && !this.getInlineClassUnderlyingType().isInitialized()) {
                  return false;
               } else {
                  return this.hasTypeTable() && !this.getTypeTable().isInitialized() ? false : this.extensionsAreInitialized();
               }
            }
         }

         public ProtoBuf.Class.Builder mergeFrom(ProtoBuf.Class var1) {
            if (var1 == ProtoBuf.Class.getDefaultInstance()) {
               return this;
            } else {
               if (var1.hasFlags()) {
                  this.setFlags(var1.getFlags());
               }

               if (var1.hasFqName()) {
                  this.setFqName(var1.getFqName());
               }

               if (var1.hasCompanionObjectName()) {
                  this.setCompanionObjectName(var1.getCompanionObjectName());
               }

               if (!var1.typeParameter_.isEmpty()) {
                  if (this.typeParameter_.isEmpty()) {
                     this.typeParameter_ = var1.typeParameter_;
                     this.bitField0_ &= -9;
                  } else {
                     this.ensureTypeParameterIsMutable();
                     this.typeParameter_.addAll(var1.typeParameter_);
                  }
               }

               if (!var1.supertype_.isEmpty()) {
                  if (this.supertype_.isEmpty()) {
                     this.supertype_ = var1.supertype_;
                     this.bitField0_ &= -17;
                  } else {
                     this.ensureSupertypeIsMutable();
                     this.supertype_.addAll(var1.supertype_);
                  }
               }

               if (!var1.supertypeId_.isEmpty()) {
                  if (this.supertypeId_.isEmpty()) {
                     this.supertypeId_ = var1.supertypeId_;
                     this.bitField0_ &= -33;
                  } else {
                     this.ensureSupertypeIdIsMutable();
                     this.supertypeId_.addAll(var1.supertypeId_);
                  }
               }

               if (!var1.nestedClassName_.isEmpty()) {
                  if (this.nestedClassName_.isEmpty()) {
                     this.nestedClassName_ = var1.nestedClassName_;
                     this.bitField0_ &= -65;
                  } else {
                     this.ensureNestedClassNameIsMutable();
                     this.nestedClassName_.addAll(var1.nestedClassName_);
                  }
               }

               if (!var1.constructor_.isEmpty()) {
                  if (this.constructor_.isEmpty()) {
                     this.constructor_ = var1.constructor_;
                     this.bitField0_ &= -129;
                  } else {
                     this.ensureConstructorIsMutable();
                     this.constructor_.addAll(var1.constructor_);
                  }
               }

               if (!var1.function_.isEmpty()) {
                  if (this.function_.isEmpty()) {
                     this.function_ = var1.function_;
                     this.bitField0_ &= -257;
                  } else {
                     this.ensureFunctionIsMutable();
                     this.function_.addAll(var1.function_);
                  }
               }

               if (!var1.property_.isEmpty()) {
                  if (this.property_.isEmpty()) {
                     this.property_ = var1.property_;
                     this.bitField0_ &= -513;
                  } else {
                     this.ensurePropertyIsMutable();
                     this.property_.addAll(var1.property_);
                  }
               }

               if (!var1.typeAlias_.isEmpty()) {
                  if (this.typeAlias_.isEmpty()) {
                     this.typeAlias_ = var1.typeAlias_;
                     this.bitField0_ &= -1025;
                  } else {
                     this.ensureTypeAliasIsMutable();
                     this.typeAlias_.addAll(var1.typeAlias_);
                  }
               }

               if (!var1.enumEntry_.isEmpty()) {
                  if (this.enumEntry_.isEmpty()) {
                     this.enumEntry_ = var1.enumEntry_;
                     this.bitField0_ &= -2049;
                  } else {
                     this.ensureEnumEntryIsMutable();
                     this.enumEntry_.addAll(var1.enumEntry_);
                  }
               }

               if (!var1.sealedSubclassFqName_.isEmpty()) {
                  if (this.sealedSubclassFqName_.isEmpty()) {
                     this.sealedSubclassFqName_ = var1.sealedSubclassFqName_;
                     this.bitField0_ &= -4097;
                  } else {
                     this.ensureSealedSubclassFqNameIsMutable();
                     this.sealedSubclassFqName_.addAll(var1.sealedSubclassFqName_);
                  }
               }

               if (var1.hasInlineClassUnderlyingPropertyName()) {
                  this.setInlineClassUnderlyingPropertyName(var1.getInlineClassUnderlyingPropertyName());
               }

               if (var1.hasInlineClassUnderlyingType()) {
                  this.mergeInlineClassUnderlyingType(var1.getInlineClassUnderlyingType());
               }

               if (var1.hasInlineClassUnderlyingTypeId()) {
                  this.setInlineClassUnderlyingTypeId(var1.getInlineClassUnderlyingTypeId());
               }

               if (var1.hasTypeTable()) {
                  this.mergeTypeTable(var1.getTypeTable());
               }

               if (!var1.versionRequirement_.isEmpty()) {
                  if (this.versionRequirement_.isEmpty()) {
                     this.versionRequirement_ = var1.versionRequirement_;
                     this.bitField0_ &= -131073;
                  } else {
                     this.ensureVersionRequirementIsMutable();
                     this.versionRequirement_.addAll(var1.versionRequirement_);
                  }
               }

               if (var1.hasVersionRequirementTable()) {
                  this.mergeVersionRequirementTable(var1.getVersionRequirementTable());
               }

               this.mergeExtensionFields(var1);
               this.setUnknownFields(this.getUnknownFields().concat(var1.unknownFields));
               return this;
            }
         }

         // $VF: Could not inline inconsistent finally blocks
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         public ProtoBuf.Class.Builder mergeFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws IOException {
            Object var3 = null;

            label73: {
               try {
                  try {
                     var14 = ProtoBuf.Class.PARSER.parsePartialFrom(var1, var2);
                     break label73;
                  } catch (InvalidProtocolBufferException var11) {
                     var15 = var11;
                     ProtoBuf.Class var13 = (ProtoBuf.Class)var11.getUnfinishedMessage();
                  }
               } catch (Throwable var12) {
                  if (var3 != null) {
                     this.mergeFrom((ProtoBuf.Class)var3);
                  }

                  throw var12;
               }

               try {
                  throw var15;
               } finally {
                  ;
               }
            }

            if (var14 != null) {
               this.mergeFrom(var14);
            }

            return this;
         }

         public ProtoBuf.Class.Builder mergeInlineClassUnderlyingType(ProtoBuf.Type var1) {
            if ((this.bitField0_ & 16384) == 16384 && this.inlineClassUnderlyingType_ != ProtoBuf.Type.getDefaultInstance()) {
               this.inlineClassUnderlyingType_ = ProtoBuf.Type.newBuilder(this.inlineClassUnderlyingType_).mergeFrom(var1).buildPartial();
            } else {
               this.inlineClassUnderlyingType_ = var1;
            }

            this.bitField0_ |= 16384;
            return this;
         }

         public ProtoBuf.Class.Builder mergeTypeTable(ProtoBuf.TypeTable var1) {
            if ((this.bitField0_ & 65536) == 65536 && this.typeTable_ != ProtoBuf.TypeTable.getDefaultInstance()) {
               this.typeTable_ = ProtoBuf.TypeTable.newBuilder(this.typeTable_).mergeFrom(var1).buildPartial();
            } else {
               this.typeTable_ = var1;
            }

            this.bitField0_ |= 65536;
            return this;
         }

         public ProtoBuf.Class.Builder mergeVersionRequirementTable(ProtoBuf.VersionRequirementTable var1) {
            if ((this.bitField0_ & 262144) == 262144 && this.versionRequirementTable_ != ProtoBuf.VersionRequirementTable.getDefaultInstance()) {
               this.versionRequirementTable_ = ProtoBuf.VersionRequirementTable.newBuilder(this.versionRequirementTable_).mergeFrom(var1).buildPartial();
            } else {
               this.versionRequirementTable_ = var1;
            }

            this.bitField0_ |= 262144;
            return this;
         }

         public ProtoBuf.Class.Builder setCompanionObjectName(int var1) {
            this.bitField0_ |= 4;
            this.companionObjectName_ = var1;
            return this;
         }

         public ProtoBuf.Class.Builder setFlags(int var1) {
            this.bitField0_ |= 1;
            this.flags_ = var1;
            return this;
         }

         public ProtoBuf.Class.Builder setFqName(int var1) {
            this.bitField0_ |= 2;
            this.fqName_ = var1;
            return this;
         }

         public ProtoBuf.Class.Builder setInlineClassUnderlyingPropertyName(int var1) {
            this.bitField0_ |= 8192;
            this.inlineClassUnderlyingPropertyName_ = var1;
            return this;
         }

         public ProtoBuf.Class.Builder setInlineClassUnderlyingTypeId(int var1) {
            this.bitField0_ |= 32768;
            this.inlineClassUnderlyingTypeId_ = var1;
            return this;
         }
      }

      public static enum Kind implements Internal.EnumLite {
         ANNOTATION_CLASS,
         CLASS,
         COMPANION_OBJECT,
         ENUM_CLASS,
         ENUM_ENTRY,
         INTERFACE,
         OBJECT;

         private static final ProtoBuf.Class.Kind[] $VALUES;
         private static Internal.EnumLiteMap<ProtoBuf.Class.Kind> internalValueMap = new Internal.EnumLiteMap<ProtoBuf.Class.Kind>() {
            public ProtoBuf.Class.Kind findValueByNumber(int var1) {
               return ProtoBuf.Class.Kind.valueOf(var1);
            }
         };
         private final int value;

         // $VF: Failed to inline enum fields
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         static {
            ProtoBuf.Class.Kind var5 = new ProtoBuf.Class.Kind(0, 0);
            CLASS = var5;
            ProtoBuf.Class.Kind var6 = new ProtoBuf.Class.Kind(1, 1);
            INTERFACE = var6;
            ProtoBuf.Class.Kind var0 = new ProtoBuf.Class.Kind(2, 2);
            ENUM_CLASS = var0;
            ProtoBuf.Class.Kind var4 = new ProtoBuf.Class.Kind(3, 3);
            ENUM_ENTRY = var4;
            ProtoBuf.Class.Kind var1 = new ProtoBuf.Class.Kind(4, 4);
            ANNOTATION_CLASS = var1;
            ProtoBuf.Class.Kind var2 = new ProtoBuf.Class.Kind(5, 5);
            OBJECT = var2;
            ProtoBuf.Class.Kind var3 = new ProtoBuf.Class.Kind(6, 6);
            COMPANION_OBJECT = var3;
            $VALUES = new ProtoBuf.Class.Kind[]{var5, var6, var0, var4, var1, var2, var3};
         }

         private Kind(int var3, int var4) {
            this.value = var4;
         }

         public static ProtoBuf.Class.Kind valueOf(int var0) {
            switch (var0) {
               case 0:
                  return CLASS;
               case 1:
                  return INTERFACE;
               case 2:
                  return ENUM_CLASS;
               case 3:
                  return ENUM_ENTRY;
               case 4:
                  return ANNOTATION_CLASS;
               case 5:
                  return OBJECT;
               case 6:
                  return COMPANION_OBJECT;
               default:
                  return null;
            }
         }

         @Override
         public final int getNumber() {
            return this.value;
         }
      }
   }

   public static final class Constructor extends GeneratedMessageLite.ExtendableMessage<ProtoBuf.Constructor> implements ProtoBuf$ConstructorOrBuilder {
      public static Parser<ProtoBuf.Constructor> PARSER = new AbstractParser<ProtoBuf.Constructor>() {
         public ProtoBuf.Constructor parsePartialFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws InvalidProtocolBufferException {
            return new ProtoBuf.Constructor(var1, var2);
         }
      };
      private static final ProtoBuf.Constructor defaultInstance;
      private int bitField0_;
      private int flags_;
      private byte memoizedIsInitialized = -1;
      private int memoizedSerializedSize = -1;
      private final ByteString unknownFields;
      private List<ProtoBuf.ValueParameter> valueParameter_;
      private List<Integer> versionRequirement_;

      static {
         ProtoBuf.Constructor var0 = new ProtoBuf.Constructor(true);
         defaultInstance = var0;
         var0.initFields();
      }

      private Constructor(CodedInputStream param1, ExtensionRegistryLite param2) throws InvalidProtocolBufferException {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         // java.lang.RuntimeException: parsing failure!
         //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
         //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
         //
         // Bytecode:
         // 000: aload 0
         // 001: invokespecial kotlin/reflect/jvm/internal/impl/protobuf/GeneratedMessageLite$ExtendableMessage.<init> ()V
         // 004: aload 0
         // 005: bipush -1
         // 006: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Constructor.memoizedIsInitialized B
         // 009: aload 0
         // 00a: bipush -1
         // 00b: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Constructor.memoizedSerializedSize I
         // 00e: aload 0
         // 00f: invokespecial kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Constructor.initFields ()V
         // 012: invokestatic kotlin/reflect/jvm/internal/impl/protobuf/ByteString.newOutput ()Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString$Output;
         // 015: astore 10
         // 017: aload 10
         // 019: bipush 1
         // 01a: invokestatic kotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream.newInstance (Ljava/io/OutputStream;I)Lkotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream;
         // 01d: astore 11
         // 01f: bipush 0
         // 020: istore 8
         // 022: bipush 0
         // 023: istore 3
         // 024: iload 8
         // 026: ifne 27e
         // 029: iload 3
         // 02a: istore 4
         // 02c: iload 3
         // 02d: istore 6
         // 02f: iload 3
         // 030: istore 5
         // 032: aload 1
         // 033: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readTag ()I
         // 036: istore 7
         // 038: iload 7
         // 03a: ifeq 201
         // 03d: iload 7
         // 03f: bipush 8
         // 041: if_icmpeq 1da
         // 044: iload 7
         // 046: bipush 18
         // 048: if_icmpeq 17c
         // 04b: iload 7
         // 04d: sipush 248
         // 050: if_icmpeq 11f
         // 053: iload 7
         // 055: sipush 250
         // 058: if_icmpeq 074
         // 05b: iload 3
         // 05c: istore 4
         // 05e: iload 3
         // 05f: istore 6
         // 061: iload 3
         // 062: istore 5
         // 064: aload 0
         // 065: aload 1
         // 066: aload 11
         // 068: aload 2
         // 069: iload 7
         // 06b: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Constructor.parseUnknownField (Lkotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream;Lkotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream;Lkotlin/reflect/jvm/internal/impl/protobuf/ExtensionRegistryLite;I)Z
         // 06e: ifne 024
         // 071: goto 201
         // 074: iload 3
         // 075: istore 4
         // 077: iload 3
         // 078: istore 6
         // 07a: iload 3
         // 07b: istore 5
         // 07d: aload 1
         // 07e: aload 1
         // 07f: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readRawVarint32 ()I
         // 082: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.pushLimit (I)I
         // 085: istore 9
         // 087: iload 3
         // 088: istore 7
         // 08a: iload 3
         // 08b: bipush 4
         // 08c: iand
         // 08d: bipush 4
         // 08e: if_icmpeq 0d4
         // 091: iload 3
         // 092: istore 7
         // 094: iload 3
         // 095: istore 4
         // 097: iload 3
         // 098: istore 6
         // 09a: iload 3
         // 09b: istore 5
         // 09d: aload 1
         // 09e: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.getBytesUntilLimit ()I
         // 0a1: ifle 0d4
         // 0a4: iload 3
         // 0a5: istore 4
         // 0a7: iload 3
         // 0a8: istore 6
         // 0aa: iload 3
         // 0ab: istore 5
         // 0ad: new java/util/ArrayList
         // 0b0: astore 12
         // 0b2: iload 3
         // 0b3: istore 4
         // 0b5: iload 3
         // 0b6: istore 6
         // 0b8: iload 3
         // 0b9: istore 5
         // 0bb: aload 12
         // 0bd: invokespecial java/util/ArrayList.<init> ()V
         // 0c0: iload 3
         // 0c1: istore 4
         // 0c3: iload 3
         // 0c4: istore 6
         // 0c6: iload 3
         // 0c7: istore 5
         // 0c9: aload 0
         // 0ca: aload 12
         // 0cc: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Constructor.versionRequirement_ Ljava/util/List;
         // 0cf: iload 3
         // 0d0: bipush 4
         // 0d1: ior
         // 0d2: istore 7
         // 0d4: iload 7
         // 0d6: istore 4
         // 0d8: iload 7
         // 0da: istore 6
         // 0dc: iload 7
         // 0de: istore 5
         // 0e0: aload 1
         // 0e1: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.getBytesUntilLimit ()I
         // 0e4: ifle 107
         // 0e7: iload 7
         // 0e9: istore 4
         // 0eb: iload 7
         // 0ed: istore 6
         // 0ef: iload 7
         // 0f1: istore 5
         // 0f3: aload 0
         // 0f4: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Constructor.versionRequirement_ Ljava/util/List;
         // 0f7: aload 1
         // 0f8: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readInt32 ()I
         // 0fb: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
         // 0fe: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
         // 103: pop
         // 104: goto 0d4
         // 107: iload 7
         // 109: istore 4
         // 10b: iload 7
         // 10d: istore 6
         // 10f: iload 7
         // 111: istore 5
         // 113: aload 1
         // 114: iload 9
         // 116: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.popLimit (I)V
         // 119: iload 7
         // 11b: istore 3
         // 11c: goto 024
         // 11f: iload 3
         // 120: istore 7
         // 122: iload 3
         // 123: bipush 4
         // 124: iand
         // 125: bipush 4
         // 126: if_icmpeq 159
         // 129: iload 3
         // 12a: istore 4
         // 12c: iload 3
         // 12d: istore 6
         // 12f: iload 3
         // 130: istore 5
         // 132: new java/util/ArrayList
         // 135: astore 12
         // 137: iload 3
         // 138: istore 4
         // 13a: iload 3
         // 13b: istore 6
         // 13d: iload 3
         // 13e: istore 5
         // 140: aload 12
         // 142: invokespecial java/util/ArrayList.<init> ()V
         // 145: iload 3
         // 146: istore 4
         // 148: iload 3
         // 149: istore 6
         // 14b: iload 3
         // 14c: istore 5
         // 14e: aload 0
         // 14f: aload 12
         // 151: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Constructor.versionRequirement_ Ljava/util/List;
         // 154: iload 3
         // 155: bipush 4
         // 156: ior
         // 157: istore 7
         // 159: iload 7
         // 15b: istore 4
         // 15d: iload 7
         // 15f: istore 6
         // 161: iload 7
         // 163: istore 5
         // 165: aload 0
         // 166: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Constructor.versionRequirement_ Ljava/util/List;
         // 169: aload 1
         // 16a: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readInt32 ()I
         // 16d: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
         // 170: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
         // 175: pop
         // 176: iload 7
         // 178: istore 3
         // 179: goto 024
         // 17c: iload 3
         // 17d: istore 7
         // 17f: iload 3
         // 180: bipush 2
         // 181: iand
         // 182: bipush 2
         // 183: if_icmpeq 1b6
         // 186: iload 3
         // 187: istore 4
         // 189: iload 3
         // 18a: istore 6
         // 18c: iload 3
         // 18d: istore 5
         // 18f: new java/util/ArrayList
         // 192: astore 12
         // 194: iload 3
         // 195: istore 4
         // 197: iload 3
         // 198: istore 6
         // 19a: iload 3
         // 19b: istore 5
         // 19d: aload 12
         // 19f: invokespecial java/util/ArrayList.<init> ()V
         // 1a2: iload 3
         // 1a3: istore 4
         // 1a5: iload 3
         // 1a6: istore 6
         // 1a8: iload 3
         // 1a9: istore 5
         // 1ab: aload 0
         // 1ac: aload 12
         // 1ae: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Constructor.valueParameter_ Ljava/util/List;
         // 1b1: iload 3
         // 1b2: bipush 2
         // 1b3: ior
         // 1b4: istore 7
         // 1b6: iload 7
         // 1b8: istore 4
         // 1ba: iload 7
         // 1bc: istore 6
         // 1be: iload 7
         // 1c0: istore 5
         // 1c2: aload 0
         // 1c3: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Constructor.valueParameter_ Ljava/util/List;
         // 1c6: aload 1
         // 1c7: getstatic kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$ValueParameter.PARSER Lkotlin/reflect/jvm/internal/impl/protobuf/Parser;
         // 1ca: aload 2
         // 1cb: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readMessage (Lkotlin/reflect/jvm/internal/impl/protobuf/Parser;Lkotlin/reflect/jvm/internal/impl/protobuf/ExtensionRegistryLite;)Lkotlin/reflect/jvm/internal/impl/protobuf/MessageLite;
         // 1ce: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
         // 1d3: pop
         // 1d4: iload 7
         // 1d6: istore 3
         // 1d7: goto 024
         // 1da: iload 3
         // 1db: istore 4
         // 1dd: iload 3
         // 1de: istore 6
         // 1e0: iload 3
         // 1e1: istore 5
         // 1e3: aload 0
         // 1e4: aload 0
         // 1e5: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Constructor.bitField0_ I
         // 1e8: bipush 1
         // 1e9: ior
         // 1ea: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Constructor.bitField0_ I
         // 1ed: iload 3
         // 1ee: istore 4
         // 1f0: iload 3
         // 1f1: istore 6
         // 1f3: iload 3
         // 1f4: istore 5
         // 1f6: aload 0
         // 1f7: aload 1
         // 1f8: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readInt32 ()I
         // 1fb: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Constructor.flags_ I
         // 1fe: goto 024
         // 201: bipush 1
         // 202: istore 8
         // 204: goto 024
         // 207: astore 1
         // 208: goto 235
         // 20b: astore 2
         // 20c: iload 6
         // 20e: istore 4
         // 210: new kotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException
         // 213: astore 1
         // 214: iload 6
         // 216: istore 4
         // 218: aload 1
         // 219: aload 2
         // 21a: invokevirtual java/io/IOException.getMessage ()Ljava/lang/String;
         // 21d: invokespecial kotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException.<init> (Ljava/lang/String;)V
         // 220: iload 6
         // 222: istore 4
         // 224: aload 1
         // 225: aload 0
         // 226: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException.setUnfinishedMessage (Lkotlin/reflect/jvm/internal/impl/protobuf/MessageLite;)Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;
         // 229: athrow
         // 22a: astore 1
         // 22b: iload 5
         // 22d: istore 4
         // 22f: aload 1
         // 230: aload 0
         // 231: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException.setUnfinishedMessage (Lkotlin/reflect/jvm/internal/impl/protobuf/MessageLite;)Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;
         // 234: athrow
         // 235: iload 4
         // 237: bipush 2
         // 238: iand
         // 239: bipush 2
         // 23a: if_icmpne 248
         // 23d: aload 0
         // 23e: aload 0
         // 23f: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Constructor.valueParameter_ Ljava/util/List;
         // 242: invokestatic java/util/Collections.unmodifiableList (Ljava/util/List;)Ljava/util/List;
         // 245: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Constructor.valueParameter_ Ljava/util/List;
         // 248: iload 4
         // 24a: bipush 4
         // 24b: iand
         // 24c: bipush 4
         // 24d: if_icmpne 25b
         // 250: aload 0
         // 251: aload 0
         // 252: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Constructor.versionRequirement_ Ljava/util/List;
         // 255: invokestatic java/util/Collections.unmodifiableList (Ljava/util/List;)Ljava/util/List;
         // 258: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Constructor.versionRequirement_ Ljava/util/List;
         // 25b: aload 11
         // 25d: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream.flush ()V
         // 260: aload 0
         // 261: aload 10
         // 263: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/ByteString$Output.toByteString ()Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 266: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Constructor.unknownFields Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 269: goto 278
         // 26c: astore 1
         // 26d: aload 0
         // 26e: aload 10
         // 270: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/ByteString$Output.toByteString ()Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 273: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Constructor.unknownFields Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 276: aload 1
         // 277: athrow
         // 278: aload 0
         // 279: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Constructor.makeExtensionsImmutable ()V
         // 27c: aload 1
         // 27d: athrow
         // 27e: iload 3
         // 27f: bipush 2
         // 280: iand
         // 281: bipush 2
         // 282: if_icmpne 290
         // 285: aload 0
         // 286: aload 0
         // 287: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Constructor.valueParameter_ Ljava/util/List;
         // 28a: invokestatic java/util/Collections.unmodifiableList (Ljava/util/List;)Ljava/util/List;
         // 28d: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Constructor.valueParameter_ Ljava/util/List;
         // 290: iload 3
         // 291: bipush 4
         // 292: iand
         // 293: bipush 4
         // 294: if_icmpne 2a2
         // 297: aload 0
         // 298: aload 0
         // 299: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Constructor.versionRequirement_ Ljava/util/List;
         // 29c: invokestatic java/util/Collections.unmodifiableList (Ljava/util/List;)Ljava/util/List;
         // 29f: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Constructor.versionRequirement_ Ljava/util/List;
         // 2a2: aload 11
         // 2a4: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream.flush ()V
         // 2a7: aload 0
         // 2a8: aload 10
         // 2aa: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/ByteString$Output.toByteString ()Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 2ad: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Constructor.unknownFields Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 2b0: goto 2bf
         // 2b3: astore 1
         // 2b4: aload 0
         // 2b5: aload 10
         // 2b7: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/ByteString$Output.toByteString ()Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 2ba: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Constructor.unknownFields Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 2bd: aload 1
         // 2be: athrow
         // 2bf: aload 0
         // 2c0: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Constructor.makeExtensionsImmutable ()V
         // 2c3: return
         // 2c4: astore 2
         // 2c5: goto 260
         // 2c8: astore 1
         // 2c9: goto 2a7
      }

      private Constructor(GeneratedMessageLite.ExtendableBuilder<ProtoBuf.Constructor, ?> var1) {
         super(var1);
         this.unknownFields = var1.getUnknownFields();
      }

      private Constructor(boolean var1) {
         this.unknownFields = ByteString.EMPTY;
      }

      public static ProtoBuf.Constructor getDefaultInstance() {
         return defaultInstance;
      }

      private void initFields() {
         this.flags_ = 6;
         this.valueParameter_ = Collections.emptyList();
         this.versionRequirement_ = Collections.emptyList();
      }

      public static ProtoBuf.Constructor.Builder newBuilder() {
         return ProtoBuf.Constructor.Builder.create();
      }

      public static ProtoBuf.Constructor.Builder newBuilder(ProtoBuf.Constructor var0) {
         return newBuilder().mergeFrom(var0);
      }

      public ProtoBuf.Constructor getDefaultInstanceForType() {
         return defaultInstance;
      }

      public int getFlags() {
         return this.flags_;
      }

      @Override
      public Parser<ProtoBuf.Constructor> getParserForType() {
         return PARSER;
      }

      @Override
      public int getSerializedSize() {
         int var1 = this.memoizedSerializedSize;
         if (var1 != -1) {
            return var1;
         } else {
            var1 = this.bitField0_;
            int var3 = 0;
            if ((var1 & 1) == 1) {
               var1 = CodedOutputStream.computeInt32Size(1, this.flags_) + 0;
            } else {
               var1 = 0;
            }

            for (int var2 = 0; var2 < this.valueParameter_.size(); var2++) {
               var1 += CodedOutputStream.computeMessageSize(2, this.valueParameter_.get(var2));
            }

            byte var4 = 0;
            int var8 = var3;

            for (var3 = var4; var8 < this.versionRequirement_.size(); var8++) {
               var3 += CodedOutputStream.computeInt32SizeNoTag(this.versionRequirement_.get(var8));
            }

            var1 = var1 + var3 + this.getVersionRequirementList().size() * 2 + this.extensionsSerializedSize() + this.unknownFields.size();
            this.memoizedSerializedSize = var1;
            return var1;
         }
      }

      public ProtoBuf.ValueParameter getValueParameter(int var1) {
         return this.valueParameter_.get(var1);
      }

      public int getValueParameterCount() {
         return this.valueParameter_.size();
      }

      public List<ProtoBuf.ValueParameter> getValueParameterList() {
         return this.valueParameter_;
      }

      public List<Integer> getVersionRequirementList() {
         return this.versionRequirement_;
      }

      public boolean hasFlags() {
         int var1 = this.bitField0_;
         boolean var2 = true;
         if ((var1 & 1) != 1) {
            var2 = false;
         }

         return var2;
      }

      @Override
      public final boolean isInitialized() {
         byte var1 = this.memoizedIsInitialized;
         if (var1 == 1) {
            return true;
         } else if (var1 == 0) {
            return false;
         } else {
            for (int var2 = 0; var2 < this.getValueParameterCount(); var2++) {
               if (!this.getValueParameter(var2).isInitialized()) {
                  this.memoizedIsInitialized = 0;
                  return false;
               }
            }

            if (!this.extensionsAreInitialized()) {
               this.memoizedIsInitialized = 0;
               return false;
            } else {
               this.memoizedIsInitialized = 1;
               return true;
            }
         }
      }

      public ProtoBuf.Constructor.Builder newBuilderForType() {
         return newBuilder();
      }

      public ProtoBuf.Constructor.Builder toBuilder() {
         return newBuilder(this);
      }

      @Override
      public void writeTo(CodedOutputStream var1) throws IOException {
         this.getSerializedSize();
         GeneratedMessageLite.ExtendableMessage.ExtensionWriter var5 = this.newExtensionWriter();
         if ((this.bitField0_ & 1) == 1) {
            var1.writeInt32(1, this.flags_);
         }

         byte var4 = 0;
         int var3 = 0;

         while (true) {
            int var2 = var4;
            if (var3 >= this.valueParameter_.size()) {
               while (var2 < this.versionRequirement_.size()) {
                  var1.writeInt32(31, this.versionRequirement_.get(var2));
                  var2++;
               }

               var5.writeUntil(19000, var1);
               var1.writeRawBytes(this.unknownFields);
               return;
            }

            var1.writeMessage(2, this.valueParameter_.get(var3));
            var3++;
         }
      }

      public static final class Builder
         extends GeneratedMessageLite.ExtendableBuilder<ProtoBuf.Constructor, ProtoBuf.Constructor.Builder>
         implements ProtoBuf$ConstructorOrBuilder {
         private int bitField0_;
         private int flags_ = 6;
         private List<ProtoBuf.ValueParameter> valueParameter_ = Collections.emptyList();
         private List<Integer> versionRequirement_ = Collections.emptyList();

         private Builder() {
            this.maybeForceBuilderInitialization();
         }

         private static ProtoBuf.Constructor.Builder create() {
            return new ProtoBuf.Constructor.Builder();
         }

         private void ensureValueParameterIsMutable() {
            if ((this.bitField0_ & 2) != 2) {
               this.valueParameter_ = new ArrayList<>(this.valueParameter_);
               this.bitField0_ |= 2;
            }
         }

         private void ensureVersionRequirementIsMutable() {
            if ((this.bitField0_ & 4) != 4) {
               this.versionRequirement_ = new ArrayList<>(this.versionRequirement_);
               this.bitField0_ |= 4;
            }
         }

         private void maybeForceBuilderInitialization() {
         }

         public ProtoBuf.Constructor build() {
            ProtoBuf.Constructor var1 = this.buildPartial();
            if (var1.isInitialized()) {
               return var1;
            } else {
               throw newUninitializedMessageException(var1);
            }
         }

         public ProtoBuf.Constructor buildPartial() {
            ProtoBuf.Constructor var3 = new ProtoBuf.Constructor(this);
            int var2 = this.bitField0_;
            byte var1 = 1;
            if ((var2 & 1) != 1) {
               var1 = 0;
            }

            var3.flags_ = this.flags_;
            if ((this.bitField0_ & 2) == 2) {
               this.valueParameter_ = Collections.unmodifiableList(this.valueParameter_);
               this.bitField0_ &= -3;
            }

            var3.valueParameter_ = this.valueParameter_;
            if ((this.bitField0_ & 4) == 4) {
               this.versionRequirement_ = Collections.unmodifiableList(this.versionRequirement_);
               this.bitField0_ &= -5;
            }

            var3.versionRequirement_ = this.versionRequirement_;
            var3.bitField0_ = var1;
            return var3;
         }

         public ProtoBuf.Constructor.Builder clone() {
            return create().mergeFrom(this.buildPartial());
         }

         public ProtoBuf.Constructor getDefaultInstanceForType() {
            return ProtoBuf.Constructor.getDefaultInstance();
         }

         public ProtoBuf.ValueParameter getValueParameter(int var1) {
            return this.valueParameter_.get(var1);
         }

         public int getValueParameterCount() {
            return this.valueParameter_.size();
         }

         @Override
         public final boolean isInitialized() {
            for (int var1 = 0; var1 < this.getValueParameterCount(); var1++) {
               if (!this.getValueParameter(var1).isInitialized()) {
                  return false;
               }
            }

            return this.extensionsAreInitialized();
         }

         public ProtoBuf.Constructor.Builder mergeFrom(ProtoBuf.Constructor var1) {
            if (var1 == ProtoBuf.Constructor.getDefaultInstance()) {
               return this;
            } else {
               if (var1.hasFlags()) {
                  this.setFlags(var1.getFlags());
               }

               if (!var1.valueParameter_.isEmpty()) {
                  if (this.valueParameter_.isEmpty()) {
                     this.valueParameter_ = var1.valueParameter_;
                     this.bitField0_ &= -3;
                  } else {
                     this.ensureValueParameterIsMutable();
                     this.valueParameter_.addAll(var1.valueParameter_);
                  }
               }

               if (!var1.versionRequirement_.isEmpty()) {
                  if (this.versionRequirement_.isEmpty()) {
                     this.versionRequirement_ = var1.versionRequirement_;
                     this.bitField0_ &= -5;
                  } else {
                     this.ensureVersionRequirementIsMutable();
                     this.versionRequirement_.addAll(var1.versionRequirement_);
                  }
               }

               this.mergeExtensionFields(var1);
               this.setUnknownFields(this.getUnknownFields().concat(var1.unknownFields));
               return this;
            }
         }

         public ProtoBuf.Constructor.Builder mergeFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws IOException {
            Object var3 = null;

            label75: {
               try {
                  var14 = ProtoBuf.Constructor.PARSER.parsePartialFrom(var1, var2);
                  break label75;
               } catch (InvalidProtocolBufferException var11) {
                  var13 = var11;
                  var15 = (ProtoBuf.Constructor)var11.getUnfinishedMessage();
               } finally {
                  ;
               }

               try {
                  throw var13;
               } finally {
                  if (var15 != null) {
                     this.mergeFrom(var15);
                  }

                  throw var13;
               }
            }

            if (var14 != null) {
               this.mergeFrom(var14);
            }

            return this;
         }

         public ProtoBuf.Constructor.Builder setFlags(int var1) {
            this.bitField0_ |= 1;
            this.flags_ = var1;
            return this;
         }
      }
   }

   public static final class Contract extends GeneratedMessageLite implements ProtoBuf$ContractOrBuilder {
      public static Parser<ProtoBuf.Contract> PARSER = new AbstractParser<ProtoBuf.Contract>() {
         public ProtoBuf.Contract parsePartialFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws InvalidProtocolBufferException {
            return new ProtoBuf.Contract(var1, var2);
         }
      };
      private static final ProtoBuf.Contract defaultInstance;
      private List<ProtoBuf.Effect> effect_;
      private byte memoizedIsInitialized = -1;
      private int memoizedSerializedSize = -1;
      private final ByteString unknownFields;

      static {
         ProtoBuf.Contract var0 = new ProtoBuf.Contract(true);
         defaultInstance = var0;
         var0.initFields();
      }

      private Contract(CodedInputStream param1, ExtensionRegistryLite param2) throws InvalidProtocolBufferException {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         // java.lang.RuntimeException: parsing failure!
         //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
         //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
         //
         // Bytecode:
         // 000: aload 0
         // 001: invokespecial kotlin/reflect/jvm/internal/impl/protobuf/GeneratedMessageLite.<init> ()V
         // 004: aload 0
         // 005: bipush -1
         // 006: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Contract.memoizedIsInitialized B
         // 009: aload 0
         // 00a: bipush -1
         // 00b: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Contract.memoizedSerializedSize I
         // 00e: aload 0
         // 00f: invokespecial kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Contract.initFields ()V
         // 012: invokestatic kotlin/reflect/jvm/internal/impl/protobuf/ByteString.newOutput ()Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString$Output;
         // 015: astore 9
         // 017: aload 9
         // 019: bipush 1
         // 01a: invokestatic kotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream.newInstance (Ljava/io/OutputStream;I)Lkotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream;
         // 01d: astore 10
         // 01f: bipush 0
         // 020: istore 8
         // 022: bipush 0
         // 023: istore 3
         // 024: iload 8
         // 026: ifne 125
         // 029: iload 3
         // 02a: istore 5
         // 02c: iload 3
         // 02d: istore 7
         // 02f: iload 3
         // 030: istore 6
         // 032: aload 1
         // 033: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readTag ()I
         // 036: istore 4
         // 038: iload 4
         // 03a: ifeq 0bb
         // 03d: iload 4
         // 03f: bipush 10
         // 041: if_icmpeq 05d
         // 044: iload 3
         // 045: istore 5
         // 047: iload 3
         // 048: istore 7
         // 04a: iload 3
         // 04b: istore 6
         // 04d: aload 0
         // 04e: aload 1
         // 04f: aload 10
         // 051: aload 2
         // 052: iload 4
         // 054: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Contract.parseUnknownField (Lkotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream;Lkotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream;Lkotlin/reflect/jvm/internal/impl/protobuf/ExtensionRegistryLite;I)Z
         // 057: ifne 024
         // 05a: goto 0bb
         // 05d: iload 3
         // 05e: istore 4
         // 060: iload 3
         // 061: bipush 1
         // 062: iand
         // 063: bipush 1
         // 064: if_icmpeq 097
         // 067: iload 3
         // 068: istore 5
         // 06a: iload 3
         // 06b: istore 7
         // 06d: iload 3
         // 06e: istore 6
         // 070: new java/util/ArrayList
         // 073: astore 11
         // 075: iload 3
         // 076: istore 5
         // 078: iload 3
         // 079: istore 7
         // 07b: iload 3
         // 07c: istore 6
         // 07e: aload 11
         // 080: invokespecial java/util/ArrayList.<init> ()V
         // 083: iload 3
         // 084: istore 5
         // 086: iload 3
         // 087: istore 7
         // 089: iload 3
         // 08a: istore 6
         // 08c: aload 0
         // 08d: aload 11
         // 08f: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Contract.effect_ Ljava/util/List;
         // 092: iload 3
         // 093: bipush 1
         // 094: ior
         // 095: istore 4
         // 097: iload 4
         // 099: istore 5
         // 09b: iload 4
         // 09d: istore 7
         // 09f: iload 4
         // 0a1: istore 6
         // 0a3: aload 0
         // 0a4: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Contract.effect_ Ljava/util/List;
         // 0a7: aload 1
         // 0a8: getstatic kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Effect.PARSER Lkotlin/reflect/jvm/internal/impl/protobuf/Parser;
         // 0ab: aload 2
         // 0ac: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readMessage (Lkotlin/reflect/jvm/internal/impl/protobuf/Parser;Lkotlin/reflect/jvm/internal/impl/protobuf/ExtensionRegistryLite;)Lkotlin/reflect/jvm/internal/impl/protobuf/MessageLite;
         // 0af: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
         // 0b4: pop
         // 0b5: iload 4
         // 0b7: istore 3
         // 0b8: goto 024
         // 0bb: bipush 1
         // 0bc: istore 8
         // 0be: goto 024
         // 0c1: astore 1
         // 0c2: goto 0ef
         // 0c5: astore 1
         // 0c6: iload 7
         // 0c8: istore 5
         // 0ca: new kotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException
         // 0cd: astore 2
         // 0ce: iload 7
         // 0d0: istore 5
         // 0d2: aload 2
         // 0d3: aload 1
         // 0d4: invokevirtual java/io/IOException.getMessage ()Ljava/lang/String;
         // 0d7: invokespecial kotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException.<init> (Ljava/lang/String;)V
         // 0da: iload 7
         // 0dc: istore 5
         // 0de: aload 2
         // 0df: aload 0
         // 0e0: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException.setUnfinishedMessage (Lkotlin/reflect/jvm/internal/impl/protobuf/MessageLite;)Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;
         // 0e3: athrow
         // 0e4: astore 1
         // 0e5: iload 6
         // 0e7: istore 5
         // 0e9: aload 1
         // 0ea: aload 0
         // 0eb: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException.setUnfinishedMessage (Lkotlin/reflect/jvm/internal/impl/protobuf/MessageLite;)Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;
         // 0ee: athrow
         // 0ef: iload 5
         // 0f1: bipush 1
         // 0f2: iand
         // 0f3: bipush 1
         // 0f4: if_icmpne 102
         // 0f7: aload 0
         // 0f8: aload 0
         // 0f9: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Contract.effect_ Ljava/util/List;
         // 0fc: invokestatic java/util/Collections.unmodifiableList (Ljava/util/List;)Ljava/util/List;
         // 0ff: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Contract.effect_ Ljava/util/List;
         // 102: aload 10
         // 104: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream.flush ()V
         // 107: aload 0
         // 108: aload 9
         // 10a: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/ByteString$Output.toByteString ()Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 10d: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Contract.unknownFields Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 110: goto 11f
         // 113: astore 1
         // 114: aload 0
         // 115: aload 9
         // 117: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/ByteString$Output.toByteString ()Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 11a: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Contract.unknownFields Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 11d: aload 1
         // 11e: athrow
         // 11f: aload 0
         // 120: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Contract.makeExtensionsImmutable ()V
         // 123: aload 1
         // 124: athrow
         // 125: iload 3
         // 126: bipush 1
         // 127: iand
         // 128: bipush 1
         // 129: if_icmpne 137
         // 12c: aload 0
         // 12d: aload 0
         // 12e: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Contract.effect_ Ljava/util/List;
         // 131: invokestatic java/util/Collections.unmodifiableList (Ljava/util/List;)Ljava/util/List;
         // 134: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Contract.effect_ Ljava/util/List;
         // 137: aload 10
         // 139: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream.flush ()V
         // 13c: aload 0
         // 13d: aload 9
         // 13f: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/ByteString$Output.toByteString ()Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 142: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Contract.unknownFields Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 145: goto 154
         // 148: astore 1
         // 149: aload 0
         // 14a: aload 9
         // 14c: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/ByteString$Output.toByteString ()Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 14f: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Contract.unknownFields Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 152: aload 1
         // 153: athrow
         // 154: aload 0
         // 155: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Contract.makeExtensionsImmutable ()V
         // 158: return
         // 159: astore 2
         // 15a: goto 107
         // 15d: astore 1
         // 15e: goto 13c
      }

      private Contract(GeneratedMessageLite.Builder var1) {
         super(var1);
         this.unknownFields = var1.getUnknownFields();
      }

      private Contract(boolean var1) {
         this.unknownFields = ByteString.EMPTY;
      }

      public static ProtoBuf.Contract getDefaultInstance() {
         return defaultInstance;
      }

      private void initFields() {
         this.effect_ = Collections.emptyList();
      }

      public static ProtoBuf.Contract.Builder newBuilder() {
         return ProtoBuf.Contract.Builder.create();
      }

      public static ProtoBuf.Contract.Builder newBuilder(ProtoBuf.Contract var0) {
         return newBuilder().mergeFrom(var0);
      }

      public ProtoBuf.Contract getDefaultInstanceForType() {
         return defaultInstance;
      }

      public ProtoBuf.Effect getEffect(int var1) {
         return this.effect_.get(var1);
      }

      public int getEffectCount() {
         return this.effect_.size();
      }

      @Override
      public Parser<ProtoBuf.Contract> getParserForType() {
         return PARSER;
      }

      @Override
      public int getSerializedSize() {
         int var1 = this.memoizedSerializedSize;
         if (var1 != -1) {
            return var1;
         } else {
            int var2 = 0;

            for (var1 = 0; var2 < this.effect_.size(); var2++) {
               var1 += CodedOutputStream.computeMessageSize(1, this.effect_.get(var2));
            }

            var1 += this.unknownFields.size();
            this.memoizedSerializedSize = var1;
            return var1;
         }
      }

      @Override
      public final boolean isInitialized() {
         byte var1 = this.memoizedIsInitialized;
         if (var1 == 1) {
            return true;
         } else if (var1 == 0) {
            return false;
         } else {
            for (int var2 = 0; var2 < this.getEffectCount(); var2++) {
               if (!this.getEffect(var2).isInitialized()) {
                  this.memoizedIsInitialized = 0;
                  return false;
               }
            }

            this.memoizedIsInitialized = 1;
            return true;
         }
      }

      public ProtoBuf.Contract.Builder newBuilderForType() {
         return newBuilder();
      }

      public ProtoBuf.Contract.Builder toBuilder() {
         return newBuilder(this);
      }

      @Override
      public void writeTo(CodedOutputStream var1) throws IOException {
         this.getSerializedSize();

         for (int var2 = 0; var2 < this.effect_.size(); var2++) {
            var1.writeMessage(1, this.effect_.get(var2));
         }

         var1.writeRawBytes(this.unknownFields);
      }

      public static final class Builder
         extends GeneratedMessageLite.Builder<ProtoBuf.Contract, ProtoBuf.Contract.Builder>
         implements ProtoBuf$ContractOrBuilder {
         private int bitField0_;
         private List<ProtoBuf.Effect> effect_ = Collections.emptyList();

         private Builder() {
            this.maybeForceBuilderInitialization();
         }

         private static ProtoBuf.Contract.Builder create() {
            return new ProtoBuf.Contract.Builder();
         }

         private void ensureEffectIsMutable() {
            if ((this.bitField0_ & 1) != 1) {
               this.effect_ = new ArrayList<>(this.effect_);
               this.bitField0_ |= 1;
            }
         }

         private void maybeForceBuilderInitialization() {
         }

         public ProtoBuf.Contract build() {
            ProtoBuf.Contract var1 = this.buildPartial();
            if (var1.isInitialized()) {
               return var1;
            } else {
               throw newUninitializedMessageException(var1);
            }
         }

         public ProtoBuf.Contract buildPartial() {
            ProtoBuf.Contract var1 = new ProtoBuf.Contract(this);
            if ((this.bitField0_ & 1) == 1) {
               this.effect_ = Collections.unmodifiableList(this.effect_);
               this.bitField0_ &= -2;
            }

            var1.effect_ = this.effect_;
            return var1;
         }

         public ProtoBuf.Contract.Builder clone() {
            return create().mergeFrom(this.buildPartial());
         }

         public ProtoBuf.Contract getDefaultInstanceForType() {
            return ProtoBuf.Contract.getDefaultInstance();
         }

         public ProtoBuf.Effect getEffect(int var1) {
            return this.effect_.get(var1);
         }

         public int getEffectCount() {
            return this.effect_.size();
         }

         @Override
         public final boolean isInitialized() {
            for (int var1 = 0; var1 < this.getEffectCount(); var1++) {
               if (!this.getEffect(var1).isInitialized()) {
                  return false;
               }
            }

            return true;
         }

         public ProtoBuf.Contract.Builder mergeFrom(ProtoBuf.Contract var1) {
            if (var1 == ProtoBuf.Contract.getDefaultInstance()) {
               return this;
            } else {
               if (!var1.effect_.isEmpty()) {
                  if (this.effect_.isEmpty()) {
                     this.effect_ = var1.effect_;
                     this.bitField0_ &= -2;
                  } else {
                     this.ensureEffectIsMutable();
                     this.effect_.addAll(var1.effect_);
                  }
               }

               this.setUnknownFields(this.getUnknownFields().concat(var1.unknownFields));
               return this;
            }
         }

         public ProtoBuf.Contract.Builder mergeFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws IOException {
            Object var3 = null;

            label75: {
               try {
                  var14 = ProtoBuf.Contract.PARSER.parsePartialFrom(var1, var2);
                  break label75;
               } catch (InvalidProtocolBufferException var11) {
                  var15 = var11;
                  var13 = (ProtoBuf.Contract)var11.getUnfinishedMessage();
               } finally {
                  ;
               }

               try {
                  throw var15;
               } finally {
                  if (var13 != null) {
                     this.mergeFrom(var13);
                  }

                  throw var15;
               }
            }

            if (var14 != null) {
               this.mergeFrom(var14);
            }

            return this;
         }
      }
   }

   public static final class Effect extends GeneratedMessageLite implements ProtoBuf$EffectOrBuilder {
      public static Parser<ProtoBuf.Effect> PARSER = new AbstractParser<ProtoBuf.Effect>() {
         public ProtoBuf.Effect parsePartialFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws InvalidProtocolBufferException {
            return new ProtoBuf.Effect(var1, var2);
         }
      };
      private static final ProtoBuf.Effect defaultInstance;
      private int bitField0_;
      private ProtoBuf.Expression conclusionOfConditionalEffect_;
      private List<ProtoBuf.Expression> effectConstructorArgument_;
      private ProtoBuf.Effect.EffectType effectType_;
      private ProtoBuf.Effect.InvocationKind kind_;
      private byte memoizedIsInitialized = -1;
      private int memoizedSerializedSize = -1;
      private final ByteString unknownFields;

      static {
         ProtoBuf.Effect var0 = new ProtoBuf.Effect(true);
         defaultInstance = var0;
         var0.initFields();
      }

      private Effect(CodedInputStream param1, ExtensionRegistryLite param2) throws InvalidProtocolBufferException {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         // java.lang.RuntimeException: parsing failure!
         //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
         //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
         //
         // Bytecode:
         // 000: aload 0
         // 001: invokespecial kotlin/reflect/jvm/internal/impl/protobuf/GeneratedMessageLite.<init> ()V
         // 004: aload 0
         // 005: bipush -1
         // 006: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Effect.memoizedIsInitialized B
         // 009: aload 0
         // 00a: bipush -1
         // 00b: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Effect.memoizedSerializedSize I
         // 00e: aload 0
         // 00f: invokespecial kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Effect.initFields ()V
         // 012: invokestatic kotlin/reflect/jvm/internal/impl/protobuf/ByteString.newOutput ()Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString$Output;
         // 015: astore 11
         // 017: aload 11
         // 019: bipush 1
         // 01a: invokestatic kotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream.newInstance (Ljava/io/OutputStream;I)Lkotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream;
         // 01d: astore 12
         // 01f: bipush 0
         // 020: istore 8
         // 022: bipush 0
         // 023: istore 3
         // 024: iload 8
         // 026: ifne 29d
         // 029: iload 3
         // 02a: istore 5
         // 02c: iload 3
         // 02d: istore 6
         // 02f: iload 3
         // 030: istore 7
         // 032: aload 1
         // 033: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readTag ()I
         // 036: istore 4
         // 038: iload 4
         // 03a: ifeq 233
         // 03d: iload 4
         // 03f: bipush 8
         // 041: if_icmpeq 1c7
         // 044: iload 4
         // 046: bipush 18
         // 048: if_icmpeq 169
         // 04b: iload 4
         // 04d: bipush 26
         // 04f: if_icmpeq 0de
         // 052: iload 4
         // 054: bipush 32
         // 056: if_icmpeq 072
         // 059: iload 3
         // 05a: istore 5
         // 05c: iload 3
         // 05d: istore 6
         // 05f: iload 3
         // 060: istore 7
         // 062: aload 0
         // 063: aload 1
         // 064: aload 12
         // 066: aload 2
         // 067: iload 4
         // 069: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Effect.parseUnknownField (Lkotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream;Lkotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream;Lkotlin/reflect/jvm/internal/impl/protobuf/ExtensionRegistryLite;I)Z
         // 06c: ifne 024
         // 06f: goto 233
         // 072: iload 3
         // 073: istore 5
         // 075: iload 3
         // 076: istore 6
         // 078: iload 3
         // 079: istore 7
         // 07b: aload 1
         // 07c: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readEnum ()I
         // 07f: istore 9
         // 081: iload 3
         // 082: istore 5
         // 084: iload 3
         // 085: istore 6
         // 087: iload 3
         // 088: istore 7
         // 08a: iload 9
         // 08c: invokestatic kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Effect$InvocationKind.valueOf (I)Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Effect$InvocationKind;
         // 08f: astore 10
         // 091: aload 10
         // 093: ifnonnull 0b9
         // 096: iload 3
         // 097: istore 5
         // 099: iload 3
         // 09a: istore 6
         // 09c: iload 3
         // 09d: istore 7
         // 09f: aload 12
         // 0a1: iload 4
         // 0a3: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream.writeRawVarint32 (I)V
         // 0a6: iload 3
         // 0a7: istore 5
         // 0a9: iload 3
         // 0aa: istore 6
         // 0ac: iload 3
         // 0ad: istore 7
         // 0af: aload 12
         // 0b1: iload 9
         // 0b3: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream.writeRawVarint32 (I)V
         // 0b6: goto 024
         // 0b9: iload 3
         // 0ba: istore 5
         // 0bc: iload 3
         // 0bd: istore 6
         // 0bf: iload 3
         // 0c0: istore 7
         // 0c2: aload 0
         // 0c3: aload 0
         // 0c4: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Effect.bitField0_ I
         // 0c7: bipush 4
         // 0c8: ior
         // 0c9: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Effect.bitField0_ I
         // 0cc: iload 3
         // 0cd: istore 5
         // 0cf: iload 3
         // 0d0: istore 6
         // 0d2: iload 3
         // 0d3: istore 7
         // 0d5: aload 0
         // 0d6: aload 10
         // 0d8: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Effect.kind_ Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Effect$InvocationKind;
         // 0db: goto 024
         // 0de: aconst_null
         // 0df: astore 10
         // 0e1: iload 3
         // 0e2: istore 5
         // 0e4: iload 3
         // 0e5: istore 6
         // 0e7: iload 3
         // 0e8: istore 7
         // 0ea: aload 0
         // 0eb: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Effect.bitField0_ I
         // 0ee: bipush 2
         // 0ef: iand
         // 0f0: bipush 2
         // 0f1: if_icmpne 106
         // 0f4: iload 3
         // 0f5: istore 5
         // 0f7: iload 3
         // 0f8: istore 6
         // 0fa: iload 3
         // 0fb: istore 7
         // 0fd: aload 0
         // 0fe: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Effect.conclusionOfConditionalEffect_ Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Expression;
         // 101: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Expression.toBuilder ()Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Expression$Builder;
         // 104: astore 10
         // 106: iload 3
         // 107: istore 5
         // 109: iload 3
         // 10a: istore 6
         // 10c: iload 3
         // 10d: istore 7
         // 10f: aload 1
         // 110: getstatic kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Expression.PARSER Lkotlin/reflect/jvm/internal/impl/protobuf/Parser;
         // 113: aload 2
         // 114: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readMessage (Lkotlin/reflect/jvm/internal/impl/protobuf/Parser;Lkotlin/reflect/jvm/internal/impl/protobuf/ExtensionRegistryLite;)Lkotlin/reflect/jvm/internal/impl/protobuf/MessageLite;
         // 117: checkcast kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Expression
         // 11a: astore 13
         // 11c: iload 3
         // 11d: istore 5
         // 11f: iload 3
         // 120: istore 6
         // 122: iload 3
         // 123: istore 7
         // 125: aload 0
         // 126: aload 13
         // 128: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Effect.conclusionOfConditionalEffect_ Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Expression;
         // 12b: aload 10
         // 12d: ifnull 153
         // 130: iload 3
         // 131: istore 5
         // 133: iload 3
         // 134: istore 6
         // 136: iload 3
         // 137: istore 7
         // 139: aload 10
         // 13b: aload 13
         // 13d: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Expression$Builder.mergeFrom (Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Expression;)Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Expression$Builder;
         // 140: pop
         // 141: iload 3
         // 142: istore 5
         // 144: iload 3
         // 145: istore 6
         // 147: iload 3
         // 148: istore 7
         // 14a: aload 0
         // 14b: aload 10
         // 14d: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Expression$Builder.buildPartial ()Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Expression;
         // 150: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Effect.conclusionOfConditionalEffect_ Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Expression;
         // 153: iload 3
         // 154: istore 5
         // 156: iload 3
         // 157: istore 6
         // 159: iload 3
         // 15a: istore 7
         // 15c: aload 0
         // 15d: aload 0
         // 15e: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Effect.bitField0_ I
         // 161: bipush 2
         // 162: ior
         // 163: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Effect.bitField0_ I
         // 166: goto 024
         // 169: iload 3
         // 16a: istore 4
         // 16c: iload 3
         // 16d: bipush 2
         // 16e: iand
         // 16f: bipush 2
         // 170: if_icmpeq 1a3
         // 173: iload 3
         // 174: istore 5
         // 176: iload 3
         // 177: istore 6
         // 179: iload 3
         // 17a: istore 7
         // 17c: new java/util/ArrayList
         // 17f: astore 10
         // 181: iload 3
         // 182: istore 5
         // 184: iload 3
         // 185: istore 6
         // 187: iload 3
         // 188: istore 7
         // 18a: aload 10
         // 18c: invokespecial java/util/ArrayList.<init> ()V
         // 18f: iload 3
         // 190: istore 5
         // 192: iload 3
         // 193: istore 6
         // 195: iload 3
         // 196: istore 7
         // 198: aload 0
         // 199: aload 10
         // 19b: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Effect.effectConstructorArgument_ Ljava/util/List;
         // 19e: iload 3
         // 19f: bipush 2
         // 1a0: ior
         // 1a1: istore 4
         // 1a3: iload 4
         // 1a5: istore 5
         // 1a7: iload 4
         // 1a9: istore 6
         // 1ab: iload 4
         // 1ad: istore 7
         // 1af: aload 0
         // 1b0: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Effect.effectConstructorArgument_ Ljava/util/List;
         // 1b3: aload 1
         // 1b4: getstatic kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Expression.PARSER Lkotlin/reflect/jvm/internal/impl/protobuf/Parser;
         // 1b7: aload 2
         // 1b8: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readMessage (Lkotlin/reflect/jvm/internal/impl/protobuf/Parser;Lkotlin/reflect/jvm/internal/impl/protobuf/ExtensionRegistryLite;)Lkotlin/reflect/jvm/internal/impl/protobuf/MessageLite;
         // 1bb: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
         // 1c0: pop
         // 1c1: iload 4
         // 1c3: istore 3
         // 1c4: goto 024
         // 1c7: iload 3
         // 1c8: istore 5
         // 1ca: iload 3
         // 1cb: istore 6
         // 1cd: iload 3
         // 1ce: istore 7
         // 1d0: aload 1
         // 1d1: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readEnum ()I
         // 1d4: istore 9
         // 1d6: iload 3
         // 1d7: istore 5
         // 1d9: iload 3
         // 1da: istore 6
         // 1dc: iload 3
         // 1dd: istore 7
         // 1df: iload 9
         // 1e1: invokestatic kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Effect$EffectType.valueOf (I)Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Effect$EffectType;
         // 1e4: astore 10
         // 1e6: aload 10
         // 1e8: ifnonnull 20e
         // 1eb: iload 3
         // 1ec: istore 5
         // 1ee: iload 3
         // 1ef: istore 6
         // 1f1: iload 3
         // 1f2: istore 7
         // 1f4: aload 12
         // 1f6: iload 4
         // 1f8: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream.writeRawVarint32 (I)V
         // 1fb: iload 3
         // 1fc: istore 5
         // 1fe: iload 3
         // 1ff: istore 6
         // 201: iload 3
         // 202: istore 7
         // 204: aload 12
         // 206: iload 9
         // 208: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream.writeRawVarint32 (I)V
         // 20b: goto 024
         // 20e: iload 3
         // 20f: istore 5
         // 211: iload 3
         // 212: istore 6
         // 214: iload 3
         // 215: istore 7
         // 217: aload 0
         // 218: aload 0
         // 219: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Effect.bitField0_ I
         // 21c: bipush 1
         // 21d: ior
         // 21e: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Effect.bitField0_ I
         // 221: iload 3
         // 222: istore 5
         // 224: iload 3
         // 225: istore 6
         // 227: iload 3
         // 228: istore 7
         // 22a: aload 0
         // 22b: aload 10
         // 22d: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Effect.effectType_ Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Effect$EffectType;
         // 230: goto 024
         // 233: bipush 1
         // 234: istore 8
         // 236: goto 024
         // 239: astore 1
         // 23a: goto 267
         // 23d: astore 1
         // 23e: iload 6
         // 240: istore 5
         // 242: new kotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException
         // 245: astore 2
         // 246: iload 6
         // 248: istore 5
         // 24a: aload 2
         // 24b: aload 1
         // 24c: invokevirtual java/io/IOException.getMessage ()Ljava/lang/String;
         // 24f: invokespecial kotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException.<init> (Ljava/lang/String;)V
         // 252: iload 6
         // 254: istore 5
         // 256: aload 2
         // 257: aload 0
         // 258: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException.setUnfinishedMessage (Lkotlin/reflect/jvm/internal/impl/protobuf/MessageLite;)Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;
         // 25b: athrow
         // 25c: astore 1
         // 25d: iload 7
         // 25f: istore 5
         // 261: aload 1
         // 262: aload 0
         // 263: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException.setUnfinishedMessage (Lkotlin/reflect/jvm/internal/impl/protobuf/MessageLite;)Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;
         // 266: athrow
         // 267: iload 5
         // 269: bipush 2
         // 26a: iand
         // 26b: bipush 2
         // 26c: if_icmpne 27a
         // 26f: aload 0
         // 270: aload 0
         // 271: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Effect.effectConstructorArgument_ Ljava/util/List;
         // 274: invokestatic java/util/Collections.unmodifiableList (Ljava/util/List;)Ljava/util/List;
         // 277: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Effect.effectConstructorArgument_ Ljava/util/List;
         // 27a: aload 12
         // 27c: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream.flush ()V
         // 27f: aload 0
         // 280: aload 11
         // 282: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/ByteString$Output.toByteString ()Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 285: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Effect.unknownFields Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 288: goto 297
         // 28b: astore 1
         // 28c: aload 0
         // 28d: aload 11
         // 28f: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/ByteString$Output.toByteString ()Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 292: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Effect.unknownFields Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 295: aload 1
         // 296: athrow
         // 297: aload 0
         // 298: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Effect.makeExtensionsImmutable ()V
         // 29b: aload 1
         // 29c: athrow
         // 29d: iload 3
         // 29e: bipush 2
         // 29f: iand
         // 2a0: bipush 2
         // 2a1: if_icmpne 2af
         // 2a4: aload 0
         // 2a5: aload 0
         // 2a6: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Effect.effectConstructorArgument_ Ljava/util/List;
         // 2a9: invokestatic java/util/Collections.unmodifiableList (Ljava/util/List;)Ljava/util/List;
         // 2ac: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Effect.effectConstructorArgument_ Ljava/util/List;
         // 2af: aload 12
         // 2b1: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream.flush ()V
         // 2b4: aload 0
         // 2b5: aload 11
         // 2b7: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/ByteString$Output.toByteString ()Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 2ba: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Effect.unknownFields Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 2bd: goto 2cc
         // 2c0: astore 1
         // 2c1: aload 0
         // 2c2: aload 11
         // 2c4: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/ByteString$Output.toByteString ()Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 2c7: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Effect.unknownFields Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 2ca: aload 1
         // 2cb: athrow
         // 2cc: aload 0
         // 2cd: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Effect.makeExtensionsImmutable ()V
         // 2d0: return
         // 2d1: astore 2
         // 2d2: goto 27f
         // 2d5: astore 1
         // 2d6: goto 2b4
      }

      private Effect(GeneratedMessageLite.Builder var1) {
         super(var1);
         this.unknownFields = var1.getUnknownFields();
      }

      private Effect(boolean var1) {
         this.unknownFields = ByteString.EMPTY;
      }

      public static ProtoBuf.Effect getDefaultInstance() {
         return defaultInstance;
      }

      private void initFields() {
         this.effectType_ = ProtoBuf.Effect.EffectType.RETURNS_CONSTANT;
         this.effectConstructorArgument_ = Collections.emptyList();
         this.conclusionOfConditionalEffect_ = ProtoBuf.Expression.getDefaultInstance();
         this.kind_ = ProtoBuf.Effect.InvocationKind.AT_MOST_ONCE;
      }

      public static ProtoBuf.Effect.Builder newBuilder() {
         return ProtoBuf.Effect.Builder.create();
      }

      public static ProtoBuf.Effect.Builder newBuilder(ProtoBuf.Effect var0) {
         return newBuilder().mergeFrom(var0);
      }

      public ProtoBuf.Expression getConclusionOfConditionalEffect() {
         return this.conclusionOfConditionalEffect_;
      }

      public ProtoBuf.Effect getDefaultInstanceForType() {
         return defaultInstance;
      }

      public ProtoBuf.Expression getEffectConstructorArgument(int var1) {
         return this.effectConstructorArgument_.get(var1);
      }

      public int getEffectConstructorArgumentCount() {
         return this.effectConstructorArgument_.size();
      }

      public ProtoBuf.Effect.EffectType getEffectType() {
         return this.effectType_;
      }

      public ProtoBuf.Effect.InvocationKind getKind() {
         return this.kind_;
      }

      @Override
      public Parser<ProtoBuf.Effect> getParserForType() {
         return PARSER;
      }

      @Override
      public int getSerializedSize() {
         int var1 = this.memoizedSerializedSize;
         if (var1 != -1) {
            return var1;
         } else {
            var1 = this.bitField0_;
            int var2 = 0;
            if ((var1 & 1) == 1) {
               var1 = CodedOutputStream.computeEnumSize(1, this.effectType_.getNumber()) + 0;
            } else {
               var1 = 0;
            }

            while (var2 < this.effectConstructorArgument_.size()) {
               var1 += CodedOutputStream.computeMessageSize(2, this.effectConstructorArgument_.get(var2));
               var2++;
            }

            var2 = var1;
            if ((this.bitField0_ & 2) == 2) {
               var2 = var1 + CodedOutputStream.computeMessageSize(3, this.conclusionOfConditionalEffect_);
            }

            var1 = var2;
            if ((this.bitField0_ & 4) == 4) {
               var1 = var2 + CodedOutputStream.computeEnumSize(4, this.kind_.getNumber());
            }

            var1 += this.unknownFields.size();
            this.memoizedSerializedSize = var1;
            return var1;
         }
      }

      public boolean hasConclusionOfConditionalEffect() {
         boolean var1;
         if ((this.bitField0_ & 2) == 2) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean hasEffectType() {
         int var1 = this.bitField0_;
         boolean var2 = true;
         if ((var1 & 1) != 1) {
            var2 = false;
         }

         return var2;
      }

      public boolean hasKind() {
         boolean var1;
         if ((this.bitField0_ & 4) == 4) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      @Override
      public final boolean isInitialized() {
         byte var1 = this.memoizedIsInitialized;
         if (var1 == 1) {
            return true;
         } else if (var1 == 0) {
            return false;
         } else {
            for (int var2 = 0; var2 < this.getEffectConstructorArgumentCount(); var2++) {
               if (!this.getEffectConstructorArgument(var2).isInitialized()) {
                  this.memoizedIsInitialized = 0;
                  return false;
               }
            }

            if (this.hasConclusionOfConditionalEffect() && !this.getConclusionOfConditionalEffect().isInitialized()) {
               this.memoizedIsInitialized = 0;
               return false;
            } else {
               this.memoizedIsInitialized = 1;
               return true;
            }
         }
      }

      public ProtoBuf.Effect.Builder newBuilderForType() {
         return newBuilder();
      }

      public ProtoBuf.Effect.Builder toBuilder() {
         return newBuilder(this);
      }

      @Override
      public void writeTo(CodedOutputStream var1) throws IOException {
         this.getSerializedSize();
         if ((this.bitField0_ & 1) == 1) {
            var1.writeEnum(1, this.effectType_.getNumber());
         }

         for (int var2 = 0; var2 < this.effectConstructorArgument_.size(); var2++) {
            var1.writeMessage(2, this.effectConstructorArgument_.get(var2));
         }

         if ((this.bitField0_ & 2) == 2) {
            var1.writeMessage(3, this.conclusionOfConditionalEffect_);
         }

         if ((this.bitField0_ & 4) == 4) {
            var1.writeEnum(4, this.kind_.getNumber());
         }

         var1.writeRawBytes(this.unknownFields);
      }

      public static final class Builder extends GeneratedMessageLite.Builder<ProtoBuf.Effect, ProtoBuf.Effect.Builder> implements ProtoBuf$EffectOrBuilder {
         private int bitField0_;
         private ProtoBuf.Expression conclusionOfConditionalEffect_;
         private List<ProtoBuf.Expression> effectConstructorArgument_;
         private ProtoBuf.Effect.EffectType effectType_ = ProtoBuf.Effect.EffectType.RETURNS_CONSTANT;
         private ProtoBuf.Effect.InvocationKind kind_;

         private Builder() {
            this.effectConstructorArgument_ = Collections.emptyList();
            this.conclusionOfConditionalEffect_ = ProtoBuf.Expression.getDefaultInstance();
            this.kind_ = ProtoBuf.Effect.InvocationKind.AT_MOST_ONCE;
            this.maybeForceBuilderInitialization();
         }

         private static ProtoBuf.Effect.Builder create() {
            return new ProtoBuf.Effect.Builder();
         }

         private void ensureEffectConstructorArgumentIsMutable() {
            if ((this.bitField0_ & 2) != 2) {
               this.effectConstructorArgument_ = new ArrayList<>(this.effectConstructorArgument_);
               this.bitField0_ |= 2;
            }
         }

         private void maybeForceBuilderInitialization() {
         }

         public ProtoBuf.Effect build() {
            ProtoBuf.Effect var1 = this.buildPartial();
            if (var1.isInitialized()) {
               return var1;
            } else {
               throw newUninitializedMessageException(var1);
            }
         }

         public ProtoBuf.Effect buildPartial() {
            ProtoBuf.Effect var4 = new ProtoBuf.Effect(this);
            int var3 = this.bitField0_;
            int var2 = 1;
            if ((var3 & 1) != 1) {
               var2 = 0;
            }

            var4.effectType_ = this.effectType_;
            if ((this.bitField0_ & 2) == 2) {
               this.effectConstructorArgument_ = Collections.unmodifiableList(this.effectConstructorArgument_);
               this.bitField0_ &= -3;
            }

            var4.effectConstructorArgument_ = this.effectConstructorArgument_;
            int var1 = var2;
            if ((var3 & 4) == 4) {
               var1 = var2 | 2;
            }

            var4.conclusionOfConditionalEffect_ = this.conclusionOfConditionalEffect_;
            var2 = var1;
            if ((var3 & 8) == 8) {
               var2 = var1 | 4;
            }

            var4.kind_ = this.kind_;
            var4.bitField0_ = var2;
            return var4;
         }

         public ProtoBuf.Effect.Builder clone() {
            return create().mergeFrom(this.buildPartial());
         }

         public ProtoBuf.Expression getConclusionOfConditionalEffect() {
            return this.conclusionOfConditionalEffect_;
         }

         public ProtoBuf.Effect getDefaultInstanceForType() {
            return ProtoBuf.Effect.getDefaultInstance();
         }

         public ProtoBuf.Expression getEffectConstructorArgument(int var1) {
            return this.effectConstructorArgument_.get(var1);
         }

         public int getEffectConstructorArgumentCount() {
            return this.effectConstructorArgument_.size();
         }

         public boolean hasConclusionOfConditionalEffect() {
            boolean var1;
            if ((this.bitField0_ & 4) == 4) {
               var1 = true;
            } else {
               var1 = false;
            }

            return var1;
         }

         @Override
         public final boolean isInitialized() {
            for (int var1 = 0; var1 < this.getEffectConstructorArgumentCount(); var1++) {
               if (!this.getEffectConstructorArgument(var1).isInitialized()) {
                  return false;
               }
            }

            return !this.hasConclusionOfConditionalEffect() || this.getConclusionOfConditionalEffect().isInitialized();
         }

         public ProtoBuf.Effect.Builder mergeConclusionOfConditionalEffect(ProtoBuf.Expression var1) {
            if ((this.bitField0_ & 4) == 4 && this.conclusionOfConditionalEffect_ != ProtoBuf.Expression.getDefaultInstance()) {
               this.conclusionOfConditionalEffect_ = ProtoBuf.Expression.newBuilder(this.conclusionOfConditionalEffect_).mergeFrom(var1).buildPartial();
            } else {
               this.conclusionOfConditionalEffect_ = var1;
            }

            this.bitField0_ |= 4;
            return this;
         }

         public ProtoBuf.Effect.Builder mergeFrom(ProtoBuf.Effect var1) {
            if (var1 == ProtoBuf.Effect.getDefaultInstance()) {
               return this;
            } else {
               if (var1.hasEffectType()) {
                  this.setEffectType(var1.getEffectType());
               }

               if (!var1.effectConstructorArgument_.isEmpty()) {
                  if (this.effectConstructorArgument_.isEmpty()) {
                     this.effectConstructorArgument_ = var1.effectConstructorArgument_;
                     this.bitField0_ &= -3;
                  } else {
                     this.ensureEffectConstructorArgumentIsMutable();
                     this.effectConstructorArgument_.addAll(var1.effectConstructorArgument_);
                  }
               }

               if (var1.hasConclusionOfConditionalEffect()) {
                  this.mergeConclusionOfConditionalEffect(var1.getConclusionOfConditionalEffect());
               }

               if (var1.hasKind()) {
                  this.setKind(var1.getKind());
               }

               this.setUnknownFields(this.getUnknownFields().concat(var1.unknownFields));
               return this;
            }
         }

         public ProtoBuf.Effect.Builder mergeFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws IOException {
            Object var3 = null;

            label75: {
               try {
                  var14 = ProtoBuf.Effect.PARSER.parsePartialFrom(var1, var2);
                  break label75;
               } catch (InvalidProtocolBufferException var11) {
                  var13 = var11;
                  var15 = (ProtoBuf.Effect)var11.getUnfinishedMessage();
               } finally {
                  ;
               }

               try {
                  throw var13;
               } finally {
                  if (var15 != null) {
                     this.mergeFrom(var15);
                  }

                  throw var13;
               }
            }

            if (var14 != null) {
               this.mergeFrom(var14);
            }

            return this;
         }

         public ProtoBuf.Effect.Builder setEffectType(ProtoBuf.Effect.EffectType var1) {
            Objects.requireNonNull(var1);
            this.bitField0_ |= 1;
            this.effectType_ = var1;
            return this;
         }

         public ProtoBuf.Effect.Builder setKind(ProtoBuf.Effect.InvocationKind var1) {
            Objects.requireNonNull(var1);
            this.bitField0_ |= 8;
            this.kind_ = var1;
            return this;
         }
      }

      public static enum EffectType implements Internal.EnumLite {
         CALLS,
         RETURNS_CONSTANT,
         RETURNS_NOT_NULL;

         private static final ProtoBuf.Effect.EffectType[] $VALUES;
         private static Internal.EnumLiteMap<ProtoBuf.Effect.EffectType> internalValueMap = new Internal.EnumLiteMap<ProtoBuf.Effect.EffectType>() {
            public ProtoBuf.Effect.EffectType findValueByNumber(int var1) {
               return ProtoBuf.Effect.EffectType.valueOf(var1);
            }
         };
         private final int value;

         // $VF: Failed to inline enum fields
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         static {
            ProtoBuf.Effect.EffectType var1 = new ProtoBuf.Effect.EffectType(0, 0);
            RETURNS_CONSTANT = var1;
            ProtoBuf.Effect.EffectType var0 = new ProtoBuf.Effect.EffectType(1, 1);
            CALLS = var0;
            ProtoBuf.Effect.EffectType var2 = new ProtoBuf.Effect.EffectType(2, 2);
            RETURNS_NOT_NULL = var2;
            $VALUES = new ProtoBuf.Effect.EffectType[]{var1, var0, var2};
         }

         private EffectType(int var3, int var4) {
            this.value = var4;
         }

         public static ProtoBuf.Effect.EffectType valueOf(int var0) {
            if (var0 != 0) {
               if (var0 != 1) {
                  return var0 != 2 ? null : RETURNS_NOT_NULL;
               } else {
                  return CALLS;
               }
            } else {
               return RETURNS_CONSTANT;
            }
         }

         @Override
         public final int getNumber() {
            return this.value;
         }
      }

      public static enum InvocationKind implements Internal.EnumLite {
         AT_LEAST_ONCE,
         AT_MOST_ONCE,
         EXACTLY_ONCE;

         private static final ProtoBuf.Effect.InvocationKind[] $VALUES;
         private static Internal.EnumLiteMap<ProtoBuf.Effect.InvocationKind> internalValueMap = new Internal.EnumLiteMap<ProtoBuf.Effect.InvocationKind>() {
            public ProtoBuf.Effect.InvocationKind findValueByNumber(int var1) {
               return ProtoBuf.Effect.InvocationKind.valueOf(var1);
            }
         };
         private final int value;

         // $VF: Failed to inline enum fields
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         static {
            ProtoBuf.Effect.InvocationKind var0 = new ProtoBuf.Effect.InvocationKind(0, 0);
            AT_MOST_ONCE = var0;
            ProtoBuf.Effect.InvocationKind var1 = new ProtoBuf.Effect.InvocationKind(1, 1);
            EXACTLY_ONCE = var1;
            ProtoBuf.Effect.InvocationKind var2 = new ProtoBuf.Effect.InvocationKind(2, 2);
            AT_LEAST_ONCE = var2;
            $VALUES = new ProtoBuf.Effect.InvocationKind[]{var0, var1, var2};
         }

         private InvocationKind(int var3, int var4) {
            this.value = var4;
         }

         public static ProtoBuf.Effect.InvocationKind valueOf(int var0) {
            if (var0 != 0) {
               if (var0 != 1) {
                  return var0 != 2 ? null : AT_LEAST_ONCE;
               } else {
                  return EXACTLY_ONCE;
               }
            } else {
               return AT_MOST_ONCE;
            }
         }

         @Override
         public final int getNumber() {
            return this.value;
         }
      }
   }

   public static final class EnumEntry extends GeneratedMessageLite.ExtendableMessage<ProtoBuf.EnumEntry> implements ProtoBuf$EnumEntryOrBuilder {
      public static Parser<ProtoBuf.EnumEntry> PARSER = new AbstractParser<ProtoBuf.EnumEntry>() {
         public ProtoBuf.EnumEntry parsePartialFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws InvalidProtocolBufferException {
            return new ProtoBuf.EnumEntry(var1, var2);
         }
      };
      private static final ProtoBuf.EnumEntry defaultInstance;
      private int bitField0_;
      private byte memoizedIsInitialized = -1;
      private int memoizedSerializedSize = -1;
      private int name_;
      private final ByteString unknownFields;

      static {
         ProtoBuf.EnumEntry var0 = new ProtoBuf.EnumEntry(true);
         defaultInstance = var0;
         var0.initFields();
      }

      private EnumEntry(CodedInputStream param1, ExtensionRegistryLite param2) throws InvalidProtocolBufferException {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         // java.lang.RuntimeException: parsing failure!
         //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
         //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
         //
         // Bytecode:
         // 00: aload 0
         // 01: invokespecial kotlin/reflect/jvm/internal/impl/protobuf/GeneratedMessageLite$ExtendableMessage.<init> ()V
         // 04: aload 0
         // 05: bipush -1
         // 06: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$EnumEntry.memoizedIsInitialized B
         // 09: aload 0
         // 0a: bipush -1
         // 0b: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$EnumEntry.memoizedSerializedSize I
         // 0e: aload 0
         // 0f: invokespecial kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$EnumEntry.initFields ()V
         // 12: invokestatic kotlin/reflect/jvm/internal/impl/protobuf/ByteString.newOutput ()Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString$Output;
         // 15: astore 5
         // 17: aload 5
         // 19: bipush 1
         // 1a: invokestatic kotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream.newInstance (Ljava/io/OutputStream;I)Lkotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream;
         // 1d: astore 6
         // 1f: bipush 0
         // 20: istore 3
         // 21: iload 3
         // 22: ifne a2
         // 25: aload 1
         // 26: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readTag ()I
         // 29: istore 4
         // 2b: iload 4
         // 2d: ifeq 5c
         // 30: iload 4
         // 32: bipush 8
         // 34: if_icmpeq 47
         // 37: aload 0
         // 38: aload 1
         // 39: aload 6
         // 3b: aload 2
         // 3c: iload 4
         // 3e: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$EnumEntry.parseUnknownField (Lkotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream;Lkotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream;Lkotlin/reflect/jvm/internal/impl/protobuf/ExtensionRegistryLite;I)Z
         // 41: ifne 21
         // 44: goto 5c
         // 47: aload 0
         // 48: aload 0
         // 49: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$EnumEntry.bitField0_ I
         // 4c: bipush 1
         // 4d: ior
         // 4e: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$EnumEntry.bitField0_ I
         // 51: aload 0
         // 52: aload 1
         // 53: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readInt32 ()I
         // 56: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$EnumEntry.name_ I
         // 59: goto 21
         // 5c: bipush 1
         // 5d: istore 3
         // 5e: goto 21
         // 61: astore 1
         // 62: goto 7f
         // 65: astore 1
         // 66: new kotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException
         // 69: astore 2
         // 6a: aload 2
         // 6b: aload 1
         // 6c: invokevirtual java/io/IOException.getMessage ()Ljava/lang/String;
         // 6f: invokespecial kotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException.<init> (Ljava/lang/String;)V
         // 72: aload 2
         // 73: aload 0
         // 74: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException.setUnfinishedMessage (Lkotlin/reflect/jvm/internal/impl/protobuf/MessageLite;)Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;
         // 77: athrow
         // 78: astore 1
         // 79: aload 1
         // 7a: aload 0
         // 7b: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException.setUnfinishedMessage (Lkotlin/reflect/jvm/internal/impl/protobuf/MessageLite;)Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;
         // 7e: athrow
         // 7f: aload 6
         // 81: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream.flush ()V
         // 84: aload 0
         // 85: aload 5
         // 87: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/ByteString$Output.toByteString ()Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 8a: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$EnumEntry.unknownFields Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 8d: goto 9c
         // 90: astore 1
         // 91: aload 0
         // 92: aload 5
         // 94: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/ByteString$Output.toByteString ()Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 97: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$EnumEntry.unknownFields Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 9a: aload 1
         // 9b: athrow
         // 9c: aload 0
         // 9d: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$EnumEntry.makeExtensionsImmutable ()V
         // a0: aload 1
         // a1: athrow
         // a2: aload 6
         // a4: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream.flush ()V
         // a7: aload 0
         // a8: aload 5
         // aa: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/ByteString$Output.toByteString ()Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // ad: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$EnumEntry.unknownFields Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // b0: goto bf
         // b3: astore 1
         // b4: aload 0
         // b5: aload 5
         // b7: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/ByteString$Output.toByteString ()Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // ba: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$EnumEntry.unknownFields Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // bd: aload 1
         // be: athrow
         // bf: aload 0
         // c0: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$EnumEntry.makeExtensionsImmutable ()V
         // c3: return
         // c4: astore 2
         // c5: goto 84
         // c8: astore 1
         // c9: goto a7
      }

      private EnumEntry(GeneratedMessageLite.ExtendableBuilder<ProtoBuf.EnumEntry, ?> var1) {
         super(var1);
         this.unknownFields = var1.getUnknownFields();
      }

      private EnumEntry(boolean var1) {
         this.unknownFields = ByteString.EMPTY;
      }

      public static ProtoBuf.EnumEntry getDefaultInstance() {
         return defaultInstance;
      }

      private void initFields() {
         this.name_ = 0;
      }

      public static ProtoBuf.EnumEntry.Builder newBuilder() {
         return ProtoBuf.EnumEntry.Builder.create();
      }

      public static ProtoBuf.EnumEntry.Builder newBuilder(ProtoBuf.EnumEntry var0) {
         return newBuilder().mergeFrom(var0);
      }

      public ProtoBuf.EnumEntry getDefaultInstanceForType() {
         return defaultInstance;
      }

      public int getName() {
         return this.name_;
      }

      @Override
      public Parser<ProtoBuf.EnumEntry> getParserForType() {
         return PARSER;
      }

      @Override
      public int getSerializedSize() {
         int var1 = this.memoizedSerializedSize;
         if (var1 != -1) {
            return var1;
         } else {
            var1 = 0;
            if ((this.bitField0_ & 1) == 1) {
               var1 = 0 + CodedOutputStream.computeInt32Size(1, this.name_);
            }

            var1 = var1 + this.extensionsSerializedSize() + this.unknownFields.size();
            this.memoizedSerializedSize = var1;
            return var1;
         }
      }

      public boolean hasName() {
         int var1 = this.bitField0_;
         boolean var2 = true;
         if ((var1 & 1) != 1) {
            var2 = false;
         }

         return var2;
      }

      @Override
      public final boolean isInitialized() {
         byte var1 = this.memoizedIsInitialized;
         if (var1 == 1) {
            return true;
         } else if (var1 == 0) {
            return false;
         } else if (!this.extensionsAreInitialized()) {
            this.memoizedIsInitialized = 0;
            return false;
         } else {
            this.memoizedIsInitialized = 1;
            return true;
         }
      }

      public ProtoBuf.EnumEntry.Builder newBuilderForType() {
         return newBuilder();
      }

      public ProtoBuf.EnumEntry.Builder toBuilder() {
         return newBuilder(this);
      }

      @Override
      public void writeTo(CodedOutputStream var1) throws IOException {
         this.getSerializedSize();
         GeneratedMessageLite.ExtendableMessage.ExtensionWriter var2 = this.newExtensionWriter();
         if ((this.bitField0_ & 1) == 1) {
            var1.writeInt32(1, this.name_);
         }

         var2.writeUntil(200, var1);
         var1.writeRawBytes(this.unknownFields);
      }

      public static final class Builder
         extends GeneratedMessageLite.ExtendableBuilder<ProtoBuf.EnumEntry, ProtoBuf.EnumEntry.Builder>
         implements ProtoBuf$EnumEntryOrBuilder {
         private int bitField0_;
         private int name_;

         private Builder() {
            this.maybeForceBuilderInitialization();
         }

         private static ProtoBuf.EnumEntry.Builder create() {
            return new ProtoBuf.EnumEntry.Builder();
         }

         private void maybeForceBuilderInitialization() {
         }

         public ProtoBuf.EnumEntry build() {
            ProtoBuf.EnumEntry var1 = this.buildPartial();
            if (var1.isInitialized()) {
               return var1;
            } else {
               throw newUninitializedMessageException(var1);
            }
         }

         public ProtoBuf.EnumEntry buildPartial() {
            ProtoBuf.EnumEntry var3 = new ProtoBuf.EnumEntry(this);
            int var2 = this.bitField0_;
            byte var1 = 1;
            if ((var2 & 1) != 1) {
               var1 = 0;
            }

            var3.name_ = this.name_;
            var3.bitField0_ = var1;
            return var3;
         }

         public ProtoBuf.EnumEntry.Builder clone() {
            return create().mergeFrom(this.buildPartial());
         }

         public ProtoBuf.EnumEntry getDefaultInstanceForType() {
            return ProtoBuf.EnumEntry.getDefaultInstance();
         }

         @Override
         public final boolean isInitialized() {
            return this.extensionsAreInitialized();
         }

         public ProtoBuf.EnumEntry.Builder mergeFrom(ProtoBuf.EnumEntry var1) {
            if (var1 == ProtoBuf.EnumEntry.getDefaultInstance()) {
               return this;
            } else {
               if (var1.hasName()) {
                  this.setName(var1.getName());
               }

               this.mergeExtensionFields(var1);
               this.setUnknownFields(this.getUnknownFields().concat(var1.unknownFields));
               return this;
            }
         }

         public ProtoBuf.EnumEntry.Builder mergeFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws IOException {
            Object var3 = null;

            label75: {
               try {
                  var14 = ProtoBuf.EnumEntry.PARSER.parsePartialFrom(var1, var2);
                  break label75;
               } catch (InvalidProtocolBufferException var11) {
                  var13 = var11;
                  var15 = (ProtoBuf.EnumEntry)var11.getUnfinishedMessage();
               } finally {
                  ;
               }

               try {
                  throw var13;
               } finally {
                  if (var15 != null) {
                     this.mergeFrom(var15);
                  }

                  throw var13;
               }
            }

            if (var14 != null) {
               this.mergeFrom(var14);
            }

            return this;
         }

         public ProtoBuf.EnumEntry.Builder setName(int var1) {
            this.bitField0_ |= 1;
            this.name_ = var1;
            return this;
         }
      }
   }

   public static final class Expression extends GeneratedMessageLite implements ProtoBuf$ExpressionOrBuilder {
      public static Parser<ProtoBuf.Expression> PARSER = new AbstractParser<ProtoBuf.Expression>() {
         public ProtoBuf.Expression parsePartialFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws InvalidProtocolBufferException {
            return new ProtoBuf.Expression(var1, var2);
         }
      };
      private static final ProtoBuf.Expression defaultInstance;
      private List<ProtoBuf.Expression> andArgument_;
      private int bitField0_;
      private ProtoBuf.Expression.ConstantValue constantValue_;
      private int flags_;
      private int isInstanceTypeId_;
      private ProtoBuf.Type isInstanceType_;
      private byte memoizedIsInitialized = -1;
      private int memoizedSerializedSize = -1;
      private List<ProtoBuf.Expression> orArgument_;
      private final ByteString unknownFields;
      private int valueParameterReference_;

      static {
         ProtoBuf.Expression var0 = new ProtoBuf.Expression(true);
         defaultInstance = var0;
         var0.initFields();
      }

      private Expression(CodedInputStream param1, ExtensionRegistryLite param2) throws InvalidProtocolBufferException {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         // java.lang.RuntimeException: parsing failure!
         //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
         //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
         //
         // Bytecode:
         // 000: aload 0
         // 001: invokespecial kotlin/reflect/jvm/internal/impl/protobuf/GeneratedMessageLite.<init> ()V
         // 004: aload 0
         // 005: bipush -1
         // 006: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Expression.memoizedIsInitialized B
         // 009: aload 0
         // 00a: bipush -1
         // 00b: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Expression.memoizedSerializedSize I
         // 00e: aload 0
         // 00f: invokespecial kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Expression.initFields ()V
         // 012: invokestatic kotlin/reflect/jvm/internal/impl/protobuf/ByteString.newOutput ()Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString$Output;
         // 015: astore 11
         // 017: aload 11
         // 019: bipush 1
         // 01a: invokestatic kotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream.newInstance (Ljava/io/OutputStream;I)Lkotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream;
         // 01d: astore 12
         // 01f: bipush 0
         // 020: istore 8
         // 022: bipush 0
         // 023: istore 3
         // 024: iload 8
         // 026: ifne 33a
         // 029: iload 3
         // 02a: istore 4
         // 02c: iload 3
         // 02d: istore 6
         // 02f: iload 3
         // 030: istore 7
         // 032: aload 1
         // 033: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readTag ()I
         // 036: istore 5
         // 038: iload 5
         // 03a: ifeq 2b9
         // 03d: iload 5
         // 03f: bipush 8
         // 041: if_icmpeq 292
         // 044: iload 5
         // 046: bipush 16
         // 048: if_icmpeq 26b
         // 04b: iload 5
         // 04d: bipush 24
         // 04f: if_icmpeq 1ff
         // 052: iload 5
         // 054: bipush 34
         // 056: if_icmpeq 171
         // 059: iload 5
         // 05b: bipush 40
         // 05d: if_icmpeq 149
         // 060: iload 5
         // 062: bipush 50
         // 064: if_icmpeq 0e8
         // 067: iload 5
         // 069: bipush 58
         // 06b: if_icmpeq 087
         // 06e: iload 3
         // 06f: istore 4
         // 071: iload 3
         // 072: istore 6
         // 074: iload 3
         // 075: istore 7
         // 077: aload 0
         // 078: aload 1
         // 079: aload 12
         // 07b: aload 2
         // 07c: iload 5
         // 07e: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Expression.parseUnknownField (Lkotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream;Lkotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream;Lkotlin/reflect/jvm/internal/impl/protobuf/ExtensionRegistryLite;I)Z
         // 081: ifne 024
         // 084: goto 2b9
         // 087: iload 3
         // 088: istore 5
         // 08a: iload 3
         // 08b: bipush 64
         // 08d: iand
         // 08e: bipush 64
         // 090: if_icmpeq 0c4
         // 093: iload 3
         // 094: istore 4
         // 096: iload 3
         // 097: istore 6
         // 099: iload 3
         // 09a: istore 7
         // 09c: new java/util/ArrayList
         // 09f: astore 10
         // 0a1: iload 3
         // 0a2: istore 4
         // 0a4: iload 3
         // 0a5: istore 6
         // 0a7: iload 3
         // 0a8: istore 7
         // 0aa: aload 10
         // 0ac: invokespecial java/util/ArrayList.<init> ()V
         // 0af: iload 3
         // 0b0: istore 4
         // 0b2: iload 3
         // 0b3: istore 6
         // 0b5: iload 3
         // 0b6: istore 7
         // 0b8: aload 0
         // 0b9: aload 10
         // 0bb: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Expression.orArgument_ Ljava/util/List;
         // 0be: iload 3
         // 0bf: bipush 64
         // 0c1: ior
         // 0c2: istore 5
         // 0c4: iload 5
         // 0c6: istore 4
         // 0c8: iload 5
         // 0ca: istore 6
         // 0cc: iload 5
         // 0ce: istore 7
         // 0d0: aload 0
         // 0d1: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Expression.orArgument_ Ljava/util/List;
         // 0d4: aload 1
         // 0d5: getstatic kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Expression.PARSER Lkotlin/reflect/jvm/internal/impl/protobuf/Parser;
         // 0d8: aload 2
         // 0d9: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readMessage (Lkotlin/reflect/jvm/internal/impl/protobuf/Parser;Lkotlin/reflect/jvm/internal/impl/protobuf/ExtensionRegistryLite;)Lkotlin/reflect/jvm/internal/impl/protobuf/MessageLite;
         // 0dc: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
         // 0e1: pop
         // 0e2: iload 5
         // 0e4: istore 3
         // 0e5: goto 024
         // 0e8: iload 3
         // 0e9: istore 5
         // 0eb: iload 3
         // 0ec: bipush 32
         // 0ee: iand
         // 0ef: bipush 32
         // 0f1: if_icmpeq 125
         // 0f4: iload 3
         // 0f5: istore 4
         // 0f7: iload 3
         // 0f8: istore 6
         // 0fa: iload 3
         // 0fb: istore 7
         // 0fd: new java/util/ArrayList
         // 100: astore 10
         // 102: iload 3
         // 103: istore 4
         // 105: iload 3
         // 106: istore 6
         // 108: iload 3
         // 109: istore 7
         // 10b: aload 10
         // 10d: invokespecial java/util/ArrayList.<init> ()V
         // 110: iload 3
         // 111: istore 4
         // 113: iload 3
         // 114: istore 6
         // 116: iload 3
         // 117: istore 7
         // 119: aload 0
         // 11a: aload 10
         // 11c: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Expression.andArgument_ Ljava/util/List;
         // 11f: iload 3
         // 120: bipush 32
         // 122: ior
         // 123: istore 5
         // 125: iload 5
         // 127: istore 4
         // 129: iload 5
         // 12b: istore 6
         // 12d: iload 5
         // 12f: istore 7
         // 131: aload 0
         // 132: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Expression.andArgument_ Ljava/util/List;
         // 135: aload 1
         // 136: getstatic kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Expression.PARSER Lkotlin/reflect/jvm/internal/impl/protobuf/Parser;
         // 139: aload 2
         // 13a: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readMessage (Lkotlin/reflect/jvm/internal/impl/protobuf/Parser;Lkotlin/reflect/jvm/internal/impl/protobuf/ExtensionRegistryLite;)Lkotlin/reflect/jvm/internal/impl/protobuf/MessageLite;
         // 13d: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
         // 142: pop
         // 143: iload 5
         // 145: istore 3
         // 146: goto 024
         // 149: iload 3
         // 14a: istore 4
         // 14c: iload 3
         // 14d: istore 6
         // 14f: iload 3
         // 150: istore 7
         // 152: aload 0
         // 153: aload 0
         // 154: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Expression.bitField0_ I
         // 157: bipush 16
         // 159: ior
         // 15a: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Expression.bitField0_ I
         // 15d: iload 3
         // 15e: istore 4
         // 160: iload 3
         // 161: istore 6
         // 163: iload 3
         // 164: istore 7
         // 166: aload 0
         // 167: aload 1
         // 168: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readInt32 ()I
         // 16b: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Expression.isInstanceTypeId_ I
         // 16e: goto 024
         // 171: aconst_null
         // 172: astore 10
         // 174: iload 3
         // 175: istore 4
         // 177: iload 3
         // 178: istore 6
         // 17a: iload 3
         // 17b: istore 7
         // 17d: aload 0
         // 17e: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Expression.bitField0_ I
         // 181: bipush 8
         // 183: iand
         // 184: bipush 8
         // 186: if_icmpne 19b
         // 189: iload 3
         // 18a: istore 4
         // 18c: iload 3
         // 18d: istore 6
         // 18f: iload 3
         // 190: istore 7
         // 192: aload 0
         // 193: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Expression.isInstanceType_ Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;
         // 196: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type.toBuilder ()Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type$Builder;
         // 199: astore 10
         // 19b: iload 3
         // 19c: istore 4
         // 19e: iload 3
         // 19f: istore 6
         // 1a1: iload 3
         // 1a2: istore 7
         // 1a4: aload 1
         // 1a5: getstatic kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type.PARSER Lkotlin/reflect/jvm/internal/impl/protobuf/Parser;
         // 1a8: aload 2
         // 1a9: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readMessage (Lkotlin/reflect/jvm/internal/impl/protobuf/Parser;Lkotlin/reflect/jvm/internal/impl/protobuf/ExtensionRegistryLite;)Lkotlin/reflect/jvm/internal/impl/protobuf/MessageLite;
         // 1ac: checkcast kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type
         // 1af: astore 13
         // 1b1: iload 3
         // 1b2: istore 4
         // 1b4: iload 3
         // 1b5: istore 6
         // 1b7: iload 3
         // 1b8: istore 7
         // 1ba: aload 0
         // 1bb: aload 13
         // 1bd: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Expression.isInstanceType_ Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;
         // 1c0: aload 10
         // 1c2: ifnull 1e8
         // 1c5: iload 3
         // 1c6: istore 4
         // 1c8: iload 3
         // 1c9: istore 6
         // 1cb: iload 3
         // 1cc: istore 7
         // 1ce: aload 10
         // 1d0: aload 13
         // 1d2: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type$Builder.mergeFrom (Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;)Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type$Builder;
         // 1d5: pop
         // 1d6: iload 3
         // 1d7: istore 4
         // 1d9: iload 3
         // 1da: istore 6
         // 1dc: iload 3
         // 1dd: istore 7
         // 1df: aload 0
         // 1e0: aload 10
         // 1e2: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type$Builder.buildPartial ()Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;
         // 1e5: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Expression.isInstanceType_ Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;
         // 1e8: iload 3
         // 1e9: istore 4
         // 1eb: iload 3
         // 1ec: istore 6
         // 1ee: iload 3
         // 1ef: istore 7
         // 1f1: aload 0
         // 1f2: aload 0
         // 1f3: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Expression.bitField0_ I
         // 1f6: bipush 8
         // 1f8: ior
         // 1f9: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Expression.bitField0_ I
         // 1fc: goto 024
         // 1ff: iload 3
         // 200: istore 4
         // 202: iload 3
         // 203: istore 6
         // 205: iload 3
         // 206: istore 7
         // 208: aload 1
         // 209: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readEnum ()I
         // 20c: istore 9
         // 20e: iload 3
         // 20f: istore 4
         // 211: iload 3
         // 212: istore 6
         // 214: iload 3
         // 215: istore 7
         // 217: iload 9
         // 219: invokestatic kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Expression$ConstantValue.valueOf (I)Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Expression$ConstantValue;
         // 21c: astore 10
         // 21e: aload 10
         // 220: ifnonnull 246
         // 223: iload 3
         // 224: istore 4
         // 226: iload 3
         // 227: istore 6
         // 229: iload 3
         // 22a: istore 7
         // 22c: aload 12
         // 22e: iload 5
         // 230: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream.writeRawVarint32 (I)V
         // 233: iload 3
         // 234: istore 4
         // 236: iload 3
         // 237: istore 6
         // 239: iload 3
         // 23a: istore 7
         // 23c: aload 12
         // 23e: iload 9
         // 240: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream.writeRawVarint32 (I)V
         // 243: goto 024
         // 246: iload 3
         // 247: istore 4
         // 249: iload 3
         // 24a: istore 6
         // 24c: iload 3
         // 24d: istore 7
         // 24f: aload 0
         // 250: aload 0
         // 251: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Expression.bitField0_ I
         // 254: bipush 4
         // 255: ior
         // 256: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Expression.bitField0_ I
         // 259: iload 3
         // 25a: istore 4
         // 25c: iload 3
         // 25d: istore 6
         // 25f: iload 3
         // 260: istore 7
         // 262: aload 0
         // 263: aload 10
         // 265: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Expression.constantValue_ Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Expression$ConstantValue;
         // 268: goto 024
         // 26b: iload 3
         // 26c: istore 4
         // 26e: iload 3
         // 26f: istore 6
         // 271: iload 3
         // 272: istore 7
         // 274: aload 0
         // 275: aload 0
         // 276: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Expression.bitField0_ I
         // 279: bipush 2
         // 27a: ior
         // 27b: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Expression.bitField0_ I
         // 27e: iload 3
         // 27f: istore 4
         // 281: iload 3
         // 282: istore 6
         // 284: iload 3
         // 285: istore 7
         // 287: aload 0
         // 288: aload 1
         // 289: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readInt32 ()I
         // 28c: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Expression.valueParameterReference_ I
         // 28f: goto 024
         // 292: iload 3
         // 293: istore 4
         // 295: iload 3
         // 296: istore 6
         // 298: iload 3
         // 299: istore 7
         // 29b: aload 0
         // 29c: aload 0
         // 29d: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Expression.bitField0_ I
         // 2a0: bipush 1
         // 2a1: ior
         // 2a2: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Expression.bitField0_ I
         // 2a5: iload 3
         // 2a6: istore 4
         // 2a8: iload 3
         // 2a9: istore 6
         // 2ab: iload 3
         // 2ac: istore 7
         // 2ae: aload 0
         // 2af: aload 1
         // 2b0: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readInt32 ()I
         // 2b3: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Expression.flags_ I
         // 2b6: goto 024
         // 2b9: bipush 1
         // 2ba: istore 8
         // 2bc: goto 024
         // 2bf: astore 1
         // 2c0: goto 2ed
         // 2c3: astore 2
         // 2c4: iload 6
         // 2c6: istore 4
         // 2c8: new kotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException
         // 2cb: astore 1
         // 2cc: iload 6
         // 2ce: istore 4
         // 2d0: aload 1
         // 2d1: aload 2
         // 2d2: invokevirtual java/io/IOException.getMessage ()Ljava/lang/String;
         // 2d5: invokespecial kotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException.<init> (Ljava/lang/String;)V
         // 2d8: iload 6
         // 2da: istore 4
         // 2dc: aload 1
         // 2dd: aload 0
         // 2de: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException.setUnfinishedMessage (Lkotlin/reflect/jvm/internal/impl/protobuf/MessageLite;)Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;
         // 2e1: athrow
         // 2e2: astore 1
         // 2e3: iload 7
         // 2e5: istore 4
         // 2e7: aload 1
         // 2e8: aload 0
         // 2e9: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException.setUnfinishedMessage (Lkotlin/reflect/jvm/internal/impl/protobuf/MessageLite;)Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;
         // 2ec: athrow
         // 2ed: iload 4
         // 2ef: bipush 32
         // 2f1: iand
         // 2f2: bipush 32
         // 2f4: if_icmpne 302
         // 2f7: aload 0
         // 2f8: aload 0
         // 2f9: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Expression.andArgument_ Ljava/util/List;
         // 2fc: invokestatic java/util/Collections.unmodifiableList (Ljava/util/List;)Ljava/util/List;
         // 2ff: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Expression.andArgument_ Ljava/util/List;
         // 302: iload 4
         // 304: bipush 64
         // 306: iand
         // 307: bipush 64
         // 309: if_icmpne 317
         // 30c: aload 0
         // 30d: aload 0
         // 30e: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Expression.orArgument_ Ljava/util/List;
         // 311: invokestatic java/util/Collections.unmodifiableList (Ljava/util/List;)Ljava/util/List;
         // 314: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Expression.orArgument_ Ljava/util/List;
         // 317: aload 12
         // 319: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream.flush ()V
         // 31c: aload 0
         // 31d: aload 11
         // 31f: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/ByteString$Output.toByteString ()Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 322: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Expression.unknownFields Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 325: goto 334
         // 328: astore 1
         // 329: aload 0
         // 32a: aload 11
         // 32c: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/ByteString$Output.toByteString ()Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 32f: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Expression.unknownFields Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 332: aload 1
         // 333: athrow
         // 334: aload 0
         // 335: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Expression.makeExtensionsImmutable ()V
         // 338: aload 1
         // 339: athrow
         // 33a: iload 3
         // 33b: bipush 32
         // 33d: iand
         // 33e: bipush 32
         // 340: if_icmpne 34e
         // 343: aload 0
         // 344: aload 0
         // 345: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Expression.andArgument_ Ljava/util/List;
         // 348: invokestatic java/util/Collections.unmodifiableList (Ljava/util/List;)Ljava/util/List;
         // 34b: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Expression.andArgument_ Ljava/util/List;
         // 34e: iload 3
         // 34f: bipush 64
         // 351: iand
         // 352: bipush 64
         // 354: if_icmpne 362
         // 357: aload 0
         // 358: aload 0
         // 359: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Expression.orArgument_ Ljava/util/List;
         // 35c: invokestatic java/util/Collections.unmodifiableList (Ljava/util/List;)Ljava/util/List;
         // 35f: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Expression.orArgument_ Ljava/util/List;
         // 362: aload 12
         // 364: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream.flush ()V
         // 367: aload 0
         // 368: aload 11
         // 36a: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/ByteString$Output.toByteString ()Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 36d: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Expression.unknownFields Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 370: goto 37f
         // 373: astore 1
         // 374: aload 0
         // 375: aload 11
         // 377: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/ByteString$Output.toByteString ()Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 37a: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Expression.unknownFields Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 37d: aload 1
         // 37e: athrow
         // 37f: aload 0
         // 380: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Expression.makeExtensionsImmutable ()V
         // 383: return
         // 384: astore 2
         // 385: goto 31c
         // 388: astore 1
         // 389: goto 367
      }

      private Expression(GeneratedMessageLite.Builder var1) {
         super(var1);
         this.unknownFields = var1.getUnknownFields();
      }

      private Expression(boolean var1) {
         this.unknownFields = ByteString.EMPTY;
      }

      public static ProtoBuf.Expression getDefaultInstance() {
         return defaultInstance;
      }

      private void initFields() {
         this.flags_ = 0;
         this.valueParameterReference_ = 0;
         this.constantValue_ = ProtoBuf.Expression.ConstantValue.TRUE;
         this.isInstanceType_ = ProtoBuf.Type.getDefaultInstance();
         this.isInstanceTypeId_ = 0;
         this.andArgument_ = Collections.emptyList();
         this.orArgument_ = Collections.emptyList();
      }

      public static ProtoBuf.Expression.Builder newBuilder() {
         return ProtoBuf.Expression.Builder.create();
      }

      public static ProtoBuf.Expression.Builder newBuilder(ProtoBuf.Expression var0) {
         return newBuilder().mergeFrom(var0);
      }

      public ProtoBuf.Expression getAndArgument(int var1) {
         return this.andArgument_.get(var1);
      }

      public int getAndArgumentCount() {
         return this.andArgument_.size();
      }

      public ProtoBuf.Expression.ConstantValue getConstantValue() {
         return this.constantValue_;
      }

      public ProtoBuf.Expression getDefaultInstanceForType() {
         return defaultInstance;
      }

      public int getFlags() {
         return this.flags_;
      }

      public ProtoBuf.Type getIsInstanceType() {
         return this.isInstanceType_;
      }

      public int getIsInstanceTypeId() {
         return this.isInstanceTypeId_;
      }

      public ProtoBuf.Expression getOrArgument(int var1) {
         return this.orArgument_.get(var1);
      }

      public int getOrArgumentCount() {
         return this.orArgument_.size();
      }

      @Override
      public Parser<ProtoBuf.Expression> getParserForType() {
         return PARSER;
      }

      @Override
      public int getSerializedSize() {
         int var1 = this.memoizedSerializedSize;
         if (var1 != -1) {
            return var1;
         } else {
            var1 = this.bitField0_;
            byte var5 = 0;
            int var2;
            if ((var1 & 1) == 1) {
               var2 = CodedOutputStream.computeInt32Size(1, this.flags_) + 0;
            } else {
               var2 = 0;
            }

            var1 = var2;
            if ((this.bitField0_ & 2) == 2) {
               var1 = var2 + CodedOutputStream.computeInt32Size(2, this.valueParameterReference_);
            }

            int var3 = var1;
            if ((this.bitField0_ & 4) == 4) {
               var3 = var1 + CodedOutputStream.computeEnumSize(3, this.constantValue_.getNumber());
            }

            var2 = var3;
            if ((this.bitField0_ & 8) == 8) {
               var2 = var3 + CodedOutputStream.computeMessageSize(4, this.isInstanceType_);
            }

            var1 = var2;
            if ((this.bitField0_ & 16) == 16) {
               var1 = var2 + CodedOutputStream.computeInt32Size(5, this.isInstanceTypeId_);
            }

            var2 = 0;

            while (true) {
               var3 = var1;
               int var4 = var5;
               if (var2 >= this.andArgument_.size()) {
                  while (var4 < this.orArgument_.size()) {
                     var3 += CodedOutputStream.computeMessageSize(7, this.orArgument_.get(var4));
                     var4++;
                  }

                  var1 = var3 + this.unknownFields.size();
                  this.memoizedSerializedSize = var1;
                  return var1;
               }

               var1 += CodedOutputStream.computeMessageSize(6, this.andArgument_.get(var2));
               var2++;
            }
         }
      }

      public int getValueParameterReference() {
         return this.valueParameterReference_;
      }

      public boolean hasConstantValue() {
         boolean var1;
         if ((this.bitField0_ & 4) == 4) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean hasFlags() {
         int var1 = this.bitField0_;
         boolean var2 = true;
         if ((var1 & 1) != 1) {
            var2 = false;
         }

         return var2;
      }

      public boolean hasIsInstanceType() {
         boolean var1;
         if ((this.bitField0_ & 8) == 8) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean hasIsInstanceTypeId() {
         boolean var1;
         if ((this.bitField0_ & 16) == 16) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean hasValueParameterReference() {
         boolean var1;
         if ((this.bitField0_ & 2) == 2) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      @Override
      public final boolean isInitialized() {
         byte var1 = this.memoizedIsInitialized;
         if (var1 == 1) {
            return true;
         } else if (var1 == 0) {
            return false;
         } else if (this.hasIsInstanceType() && !this.getIsInstanceType().isInitialized()) {
            this.memoizedIsInitialized = 0;
            return false;
         } else {
            for (int var2 = 0; var2 < this.getAndArgumentCount(); var2++) {
               if (!this.getAndArgument(var2).isInitialized()) {
                  this.memoizedIsInitialized = 0;
                  return false;
               }
            }

            for (int var3 = 0; var3 < this.getOrArgumentCount(); var3++) {
               if (!this.getOrArgument(var3).isInitialized()) {
                  this.memoizedIsInitialized = 0;
                  return false;
               }
            }

            this.memoizedIsInitialized = 1;
            return true;
         }
      }

      public ProtoBuf.Expression.Builder newBuilderForType() {
         return newBuilder();
      }

      public ProtoBuf.Expression.Builder toBuilder() {
         return newBuilder(this);
      }

      @Override
      public void writeTo(CodedOutputStream var1) throws IOException {
         this.getSerializedSize();
         if ((this.bitField0_ & 1) == 1) {
            var1.writeInt32(1, this.flags_);
         }

         if ((this.bitField0_ & 2) == 2) {
            var1.writeInt32(2, this.valueParameterReference_);
         }

         if ((this.bitField0_ & 4) == 4) {
            var1.writeEnum(3, this.constantValue_.getNumber());
         }

         if ((this.bitField0_ & 8) == 8) {
            var1.writeMessage(4, this.isInstanceType_);
         }

         if ((this.bitField0_ & 16) == 16) {
            var1.writeInt32(5, this.isInstanceTypeId_);
         }

         byte var4 = 0;
         int var3 = 0;

         while (true) {
            int var2 = var4;
            if (var3 >= this.andArgument_.size()) {
               while (var2 < this.orArgument_.size()) {
                  var1.writeMessage(7, this.orArgument_.get(var2));
                  var2++;
               }

               var1.writeRawBytes(this.unknownFields);
               return;
            }

            var1.writeMessage(6, this.andArgument_.get(var3));
            var3++;
         }
      }

      public static final class Builder
         extends GeneratedMessageLite.Builder<ProtoBuf.Expression, ProtoBuf.Expression.Builder>
         implements ProtoBuf$ExpressionOrBuilder {
         private List<ProtoBuf.Expression> andArgument_;
         private int bitField0_;
         private ProtoBuf.Expression.ConstantValue constantValue_ = ProtoBuf.Expression.ConstantValue.TRUE;
         private int flags_;
         private int isInstanceTypeId_;
         private ProtoBuf.Type isInstanceType_ = ProtoBuf.Type.getDefaultInstance();
         private List<ProtoBuf.Expression> orArgument_;
         private int valueParameterReference_;

         private Builder() {
            this.andArgument_ = Collections.emptyList();
            this.orArgument_ = Collections.emptyList();
            this.maybeForceBuilderInitialization();
         }

         private static ProtoBuf.Expression.Builder create() {
            return new ProtoBuf.Expression.Builder();
         }

         private void ensureAndArgumentIsMutable() {
            if ((this.bitField0_ & 32) != 32) {
               this.andArgument_ = new ArrayList<>(this.andArgument_);
               this.bitField0_ |= 32;
            }
         }

         private void ensureOrArgumentIsMutable() {
            if ((this.bitField0_ & 64) != 64) {
               this.orArgument_ = new ArrayList<>(this.orArgument_);
               this.bitField0_ |= 64;
            }
         }

         private void maybeForceBuilderInitialization() {
         }

         public ProtoBuf.Expression build() {
            ProtoBuf.Expression var1 = this.buildPartial();
            if (var1.isInitialized()) {
               return var1;
            } else {
               throw newUninitializedMessageException(var1);
            }
         }

         public ProtoBuf.Expression buildPartial() {
            ProtoBuf.Expression var4 = new ProtoBuf.Expression(this);
            int var3 = this.bitField0_;
            int var2 = 1;
            if ((var3 & 1) != 1) {
               var2 = 0;
            }

            var4.flags_ = this.flags_;
            int var1 = var2;
            if ((var3 & 2) == 2) {
               var1 = var2 | 2;
            }

            var4.valueParameterReference_ = this.valueParameterReference_;
            var2 = var1;
            if ((var3 & 4) == 4) {
               var2 = var1 | 4;
            }

            var4.constantValue_ = this.constantValue_;
            var1 = var2;
            if ((var3 & 8) == 8) {
               var1 = var2 | 8;
            }

            var4.isInstanceType_ = this.isInstanceType_;
            var2 = var1;
            if ((var3 & 16) == 16) {
               var2 = var1 | 16;
            }

            var4.isInstanceTypeId_ = this.isInstanceTypeId_;
            if ((this.bitField0_ & 32) == 32) {
               this.andArgument_ = Collections.unmodifiableList(this.andArgument_);
               this.bitField0_ &= -33;
            }

            var4.andArgument_ = this.andArgument_;
            if ((this.bitField0_ & 64) == 64) {
               this.orArgument_ = Collections.unmodifiableList(this.orArgument_);
               this.bitField0_ &= -65;
            }

            var4.orArgument_ = this.orArgument_;
            var4.bitField0_ = var2;
            return var4;
         }

         public ProtoBuf.Expression.Builder clone() {
            return create().mergeFrom(this.buildPartial());
         }

         public ProtoBuf.Expression getAndArgument(int var1) {
            return this.andArgument_.get(var1);
         }

         public int getAndArgumentCount() {
            return this.andArgument_.size();
         }

         public ProtoBuf.Expression getDefaultInstanceForType() {
            return ProtoBuf.Expression.getDefaultInstance();
         }

         public ProtoBuf.Type getIsInstanceType() {
            return this.isInstanceType_;
         }

         public ProtoBuf.Expression getOrArgument(int var1) {
            return this.orArgument_.get(var1);
         }

         public int getOrArgumentCount() {
            return this.orArgument_.size();
         }

         public boolean hasIsInstanceType() {
            boolean var1;
            if ((this.bitField0_ & 8) == 8) {
               var1 = true;
            } else {
               var1 = false;
            }

            return var1;
         }

         @Override
         public final boolean isInitialized() {
            if (this.hasIsInstanceType() && !this.getIsInstanceType().isInitialized()) {
               return false;
            } else {
               for (int var1 = 0; var1 < this.getAndArgumentCount(); var1++) {
                  if (!this.getAndArgument(var1).isInitialized()) {
                     return false;
                  }
               }

               for (int var2 = 0; var2 < this.getOrArgumentCount(); var2++) {
                  if (!this.getOrArgument(var2).isInitialized()) {
                     return false;
                  }
               }

               return true;
            }
         }

         public ProtoBuf.Expression.Builder mergeFrom(ProtoBuf.Expression var1) {
            if (var1 == ProtoBuf.Expression.getDefaultInstance()) {
               return this;
            } else {
               if (var1.hasFlags()) {
                  this.setFlags(var1.getFlags());
               }

               if (var1.hasValueParameterReference()) {
                  this.setValueParameterReference(var1.getValueParameterReference());
               }

               if (var1.hasConstantValue()) {
                  this.setConstantValue(var1.getConstantValue());
               }

               if (var1.hasIsInstanceType()) {
                  this.mergeIsInstanceType(var1.getIsInstanceType());
               }

               if (var1.hasIsInstanceTypeId()) {
                  this.setIsInstanceTypeId(var1.getIsInstanceTypeId());
               }

               if (!var1.andArgument_.isEmpty()) {
                  if (this.andArgument_.isEmpty()) {
                     this.andArgument_ = var1.andArgument_;
                     this.bitField0_ &= -33;
                  } else {
                     this.ensureAndArgumentIsMutable();
                     this.andArgument_.addAll(var1.andArgument_);
                  }
               }

               if (!var1.orArgument_.isEmpty()) {
                  if (this.orArgument_.isEmpty()) {
                     this.orArgument_ = var1.orArgument_;
                     this.bitField0_ &= -65;
                  } else {
                     this.ensureOrArgumentIsMutable();
                     this.orArgument_.addAll(var1.orArgument_);
                  }
               }

               this.setUnknownFields(this.getUnknownFields().concat(var1.unknownFields));
               return this;
            }
         }

         public ProtoBuf.Expression.Builder mergeFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws IOException {
            Object var3 = null;

            label75: {
               try {
                  var14 = ProtoBuf.Expression.PARSER.parsePartialFrom(var1, var2);
                  break label75;
               } catch (InvalidProtocolBufferException var11) {
                  var15 = var11;
                  var13 = (ProtoBuf.Expression)var11.getUnfinishedMessage();
               } finally {
                  ;
               }

               try {
                  throw var15;
               } finally {
                  if (var13 != null) {
                     this.mergeFrom(var13);
                  }

                  throw var15;
               }
            }

            if (var14 != null) {
               this.mergeFrom(var14);
            }

            return this;
         }

         public ProtoBuf.Expression.Builder mergeIsInstanceType(ProtoBuf.Type var1) {
            if ((this.bitField0_ & 8) == 8 && this.isInstanceType_ != ProtoBuf.Type.getDefaultInstance()) {
               this.isInstanceType_ = ProtoBuf.Type.newBuilder(this.isInstanceType_).mergeFrom(var1).buildPartial();
            } else {
               this.isInstanceType_ = var1;
            }

            this.bitField0_ |= 8;
            return this;
         }

         public ProtoBuf.Expression.Builder setConstantValue(ProtoBuf.Expression.ConstantValue var1) {
            Objects.requireNonNull(var1);
            this.bitField0_ |= 4;
            this.constantValue_ = var1;
            return this;
         }

         public ProtoBuf.Expression.Builder setFlags(int var1) {
            this.bitField0_ |= 1;
            this.flags_ = var1;
            return this;
         }

         public ProtoBuf.Expression.Builder setIsInstanceTypeId(int var1) {
            this.bitField0_ |= 16;
            this.isInstanceTypeId_ = var1;
            return this;
         }

         public ProtoBuf.Expression.Builder setValueParameterReference(int var1) {
            this.bitField0_ |= 2;
            this.valueParameterReference_ = var1;
            return this;
         }
      }

      public static enum ConstantValue implements Internal.EnumLite {
         FALSE,
         NULL,
         TRUE;

         private static final ProtoBuf.Expression.ConstantValue[] $VALUES;
         private static Internal.EnumLiteMap<ProtoBuf.Expression.ConstantValue> internalValueMap = new Internal.EnumLiteMap<ProtoBuf.Expression.ConstantValue>() {
            public ProtoBuf.Expression.ConstantValue findValueByNumber(int var1) {
               return ProtoBuf.Expression.ConstantValue.valueOf(var1);
            }
         };
         private final int value;

         // $VF: Failed to inline enum fields
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         static {
            ProtoBuf.Expression.ConstantValue var2 = new ProtoBuf.Expression.ConstantValue(0, 0);
            TRUE = var2;
            ProtoBuf.Expression.ConstantValue var1 = new ProtoBuf.Expression.ConstantValue(1, 1);
            FALSE = var1;
            ProtoBuf.Expression.ConstantValue var0 = new ProtoBuf.Expression.ConstantValue(2, 2);
            NULL = var0;
            $VALUES = new ProtoBuf.Expression.ConstantValue[]{var2, var1, var0};
         }

         private ConstantValue(int var3, int var4) {
            this.value = var4;
         }

         public static ProtoBuf.Expression.ConstantValue valueOf(int var0) {
            if (var0 != 0) {
               if (var0 != 1) {
                  return var0 != 2 ? null : NULL;
               } else {
                  return FALSE;
               }
            } else {
               return TRUE;
            }
         }

         @Override
         public final int getNumber() {
            return this.value;
         }
      }
   }

   public static final class Function extends GeneratedMessageLite.ExtendableMessage<ProtoBuf.Function> implements ProtoBuf$FunctionOrBuilder {
      public static Parser<ProtoBuf.Function> PARSER = new AbstractParser<ProtoBuf.Function>() {
         public ProtoBuf.Function parsePartialFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws InvalidProtocolBufferException {
            return new ProtoBuf.Function(var1, var2);
         }
      };
      private static final ProtoBuf.Function defaultInstance;
      private int bitField0_;
      private ProtoBuf.Contract contract_;
      private int flags_;
      private byte memoizedIsInitialized = -1;
      private int memoizedSerializedSize = -1;
      private int name_;
      private int oldFlags_;
      private int receiverTypeId_;
      private ProtoBuf.Type receiverType_;
      private int returnTypeId_;
      private ProtoBuf.Type returnType_;
      private List<ProtoBuf.TypeParameter> typeParameter_;
      private ProtoBuf.TypeTable typeTable_;
      private final ByteString unknownFields;
      private List<ProtoBuf.ValueParameter> valueParameter_;
      private List<Integer> versionRequirement_;

      static {
         ProtoBuf.Function var0 = new ProtoBuf.Function(true);
         defaultInstance = var0;
         var0.initFields();
      }

      private Function(CodedInputStream param1, ExtensionRegistryLite param2) throws InvalidProtocolBufferException {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         // java.lang.RuntimeException: parsing failure!
         //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
         //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
         //
         // Bytecode:
         // 000: aload 0
         // 001: invokespecial kotlin/reflect/jvm/internal/impl/protobuf/GeneratedMessageLite$ExtendableMessage.<init> ()V
         // 004: aload 0
         // 005: bipush -1
         // 006: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Function.memoizedIsInitialized B
         // 009: aload 0
         // 00a: bipush -1
         // 00b: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Function.memoizedSerializedSize I
         // 00e: aload 0
         // 00f: invokespecial kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Function.initFields ()V
         // 012: invokestatic kotlin/reflect/jvm/internal/impl/protobuf/ByteString.newOutput ()Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString$Output;
         // 015: astore 15
         // 017: aload 15
         // 019: bipush 1
         // 01a: invokestatic kotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream.newInstance (Ljava/io/OutputStream;I)Lkotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream;
         // 01d: astore 16
         // 01f: bipush 0
         // 020: istore 8
         // 022: bipush 0
         // 023: istore 3
         // 024: iload 8
         // 026: ifne 656
         // 029: iload 3
         // 02a: istore 4
         // 02c: iload 3
         // 02d: istore 6
         // 02f: iload 3
         // 030: istore 5
         // 032: aload 1
         // 033: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readTag ()I
         // 036: istore 7
         // 038: aconst_null
         // 039: astore 14
         // 03b: aconst_null
         // 03c: astore 13
         // 03e: aconst_null
         // 03f: astore 12
         // 041: aconst_null
         // 042: astore 11
         // 044: iload 7
         // 046: lookupswitch 122 14 0 1390 8 1351 16 1312 26 1169 34 1072 42 929 50 829 56 789 64 749 72 710 242 564 248 465 250 288 258 146
         // 0c0: iload 3
         // 0c1: istore 4
         // 0c3: iload 3
         // 0c4: istore 6
         // 0c6: iload 3
         // 0c7: istore 5
         // 0c9: aload 0
         // 0ca: aload 1
         // 0cb: aload 16
         // 0cd: aload 2
         // 0ce: iload 7
         // 0d0: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Function.parseUnknownField (Lkotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream;Lkotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream;Lkotlin/reflect/jvm/internal/impl/protobuf/ExtensionRegistryLite;I)Z
         // 0d3: istore 10
         // 0d5: goto 5ba
         // 0d8: iload 3
         // 0d9: istore 4
         // 0db: iload 3
         // 0dc: istore 6
         // 0de: iload 3
         // 0df: istore 5
         // 0e1: aload 0
         // 0e2: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Function.bitField0_ I
         // 0e5: sipush 256
         // 0e8: iand
         // 0e9: sipush 256
         // 0ec: if_icmpne 101
         // 0ef: iload 3
         // 0f0: istore 4
         // 0f2: iload 3
         // 0f3: istore 6
         // 0f5: iload 3
         // 0f6: istore 5
         // 0f8: aload 0
         // 0f9: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Function.contract_ Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Contract;
         // 0fc: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Contract.toBuilder ()Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Contract$Builder;
         // 0ff: astore 11
         // 101: iload 3
         // 102: istore 4
         // 104: iload 3
         // 105: istore 6
         // 107: iload 3
         // 108: istore 5
         // 10a: aload 1
         // 10b: getstatic kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Contract.PARSER Lkotlin/reflect/jvm/internal/impl/protobuf/Parser;
         // 10e: aload 2
         // 10f: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readMessage (Lkotlin/reflect/jvm/internal/impl/protobuf/Parser;Lkotlin/reflect/jvm/internal/impl/protobuf/ExtensionRegistryLite;)Lkotlin/reflect/jvm/internal/impl/protobuf/MessageLite;
         // 112: checkcast kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Contract
         // 115: astore 12
         // 117: iload 3
         // 118: istore 4
         // 11a: iload 3
         // 11b: istore 6
         // 11d: iload 3
         // 11e: istore 5
         // 120: aload 0
         // 121: aload 12
         // 123: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Function.contract_ Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Contract;
         // 126: aload 11
         // 128: ifnull 14e
         // 12b: iload 3
         // 12c: istore 4
         // 12e: iload 3
         // 12f: istore 6
         // 131: iload 3
         // 132: istore 5
         // 134: aload 11
         // 136: aload 12
         // 138: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Contract$Builder.mergeFrom (Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Contract;)Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Contract$Builder;
         // 13b: pop
         // 13c: iload 3
         // 13d: istore 4
         // 13f: iload 3
         // 140: istore 6
         // 142: iload 3
         // 143: istore 5
         // 145: aload 0
         // 146: aload 11
         // 148: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Contract$Builder.buildPartial ()Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Contract;
         // 14b: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Function.contract_ Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Contract;
         // 14e: iload 3
         // 14f: istore 4
         // 151: iload 3
         // 152: istore 6
         // 154: iload 3
         // 155: istore 5
         // 157: aload 0
         // 158: aload 0
         // 159: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Function.bitField0_ I
         // 15c: sipush 256
         // 15f: ior
         // 160: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Function.bitField0_ I
         // 163: goto 024
         // 166: iload 3
         // 167: istore 4
         // 169: iload 3
         // 16a: istore 6
         // 16c: iload 3
         // 16d: istore 5
         // 16f: aload 1
         // 170: aload 1
         // 171: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readRawVarint32 ()I
         // 174: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.pushLimit (I)I
         // 177: istore 9
         // 179: iload 3
         // 17a: istore 7
         // 17c: iload 3
         // 17d: sipush 1024
         // 180: iand
         // 181: sipush 1024
         // 184: if_icmpeq 1cc
         // 187: iload 3
         // 188: istore 7
         // 18a: iload 3
         // 18b: istore 4
         // 18d: iload 3
         // 18e: istore 6
         // 190: iload 3
         // 191: istore 5
         // 193: aload 1
         // 194: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.getBytesUntilLimit ()I
         // 197: ifle 1cc
         // 19a: iload 3
         // 19b: istore 4
         // 19d: iload 3
         // 19e: istore 6
         // 1a0: iload 3
         // 1a1: istore 5
         // 1a3: new java/util/ArrayList
         // 1a6: astore 11
         // 1a8: iload 3
         // 1a9: istore 4
         // 1ab: iload 3
         // 1ac: istore 6
         // 1ae: iload 3
         // 1af: istore 5
         // 1b1: aload 11
         // 1b3: invokespecial java/util/ArrayList.<init> ()V
         // 1b6: iload 3
         // 1b7: istore 4
         // 1b9: iload 3
         // 1ba: istore 6
         // 1bc: iload 3
         // 1bd: istore 5
         // 1bf: aload 0
         // 1c0: aload 11
         // 1c2: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Function.versionRequirement_ Ljava/util/List;
         // 1c5: iload 3
         // 1c6: sipush 1024
         // 1c9: ior
         // 1ca: istore 7
         // 1cc: iload 7
         // 1ce: istore 4
         // 1d0: iload 7
         // 1d2: istore 6
         // 1d4: iload 7
         // 1d6: istore 5
         // 1d8: aload 1
         // 1d9: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.getBytesUntilLimit ()I
         // 1dc: ifle 1ff
         // 1df: iload 7
         // 1e1: istore 4
         // 1e3: iload 7
         // 1e5: istore 6
         // 1e7: iload 7
         // 1e9: istore 5
         // 1eb: aload 0
         // 1ec: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Function.versionRequirement_ Ljava/util/List;
         // 1ef: aload 1
         // 1f0: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readInt32 ()I
         // 1f3: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
         // 1f6: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
         // 1fb: pop
         // 1fc: goto 1cc
         // 1ff: iload 7
         // 201: istore 4
         // 203: iload 7
         // 205: istore 6
         // 207: iload 7
         // 209: istore 5
         // 20b: aload 1
         // 20c: iload 9
         // 20e: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.popLimit (I)V
         // 211: iload 7
         // 213: istore 3
         // 214: goto 024
         // 217: iload 3
         // 218: istore 7
         // 21a: iload 3
         // 21b: sipush 1024
         // 21e: iand
         // 21f: sipush 1024
         // 222: if_icmpeq 257
         // 225: iload 3
         // 226: istore 4
         // 228: iload 3
         // 229: istore 6
         // 22b: iload 3
         // 22c: istore 5
         // 22e: new java/util/ArrayList
         // 231: astore 11
         // 233: iload 3
         // 234: istore 4
         // 236: iload 3
         // 237: istore 6
         // 239: iload 3
         // 23a: istore 5
         // 23c: aload 11
         // 23e: invokespecial java/util/ArrayList.<init> ()V
         // 241: iload 3
         // 242: istore 4
         // 244: iload 3
         // 245: istore 6
         // 247: iload 3
         // 248: istore 5
         // 24a: aload 0
         // 24b: aload 11
         // 24d: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Function.versionRequirement_ Ljava/util/List;
         // 250: iload 3
         // 251: sipush 1024
         // 254: ior
         // 255: istore 7
         // 257: iload 7
         // 259: istore 4
         // 25b: iload 7
         // 25d: istore 6
         // 25f: iload 7
         // 261: istore 5
         // 263: aload 0
         // 264: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Function.versionRequirement_ Ljava/util/List;
         // 267: aload 1
         // 268: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readInt32 ()I
         // 26b: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
         // 26e: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
         // 273: pop
         // 274: iload 7
         // 276: istore 3
         // 277: goto 024
         // 27a: aload 14
         // 27c: astore 11
         // 27e: iload 3
         // 27f: istore 4
         // 281: iload 3
         // 282: istore 6
         // 284: iload 3
         // 285: istore 5
         // 287: aload 0
         // 288: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Function.bitField0_ I
         // 28b: sipush 128
         // 28e: iand
         // 28f: sipush 128
         // 292: if_icmpne 2a7
         // 295: iload 3
         // 296: istore 4
         // 298: iload 3
         // 299: istore 6
         // 29b: iload 3
         // 29c: istore 5
         // 29e: aload 0
         // 29f: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Function.typeTable_ Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeTable;
         // 2a2: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeTable.toBuilder ()Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeTable$Builder;
         // 2a5: astore 11
         // 2a7: iload 3
         // 2a8: istore 4
         // 2aa: iload 3
         // 2ab: istore 6
         // 2ad: iload 3
         // 2ae: istore 5
         // 2b0: aload 1
         // 2b1: getstatic kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeTable.PARSER Lkotlin/reflect/jvm/internal/impl/protobuf/Parser;
         // 2b4: aload 2
         // 2b5: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readMessage (Lkotlin/reflect/jvm/internal/impl/protobuf/Parser;Lkotlin/reflect/jvm/internal/impl/protobuf/ExtensionRegistryLite;)Lkotlin/reflect/jvm/internal/impl/protobuf/MessageLite;
         // 2b8: checkcast kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeTable
         // 2bb: astore 12
         // 2bd: iload 3
         // 2be: istore 4
         // 2c0: iload 3
         // 2c1: istore 6
         // 2c3: iload 3
         // 2c4: istore 5
         // 2c6: aload 0
         // 2c7: aload 12
         // 2c9: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Function.typeTable_ Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeTable;
         // 2cc: aload 11
         // 2ce: ifnull 2f4
         // 2d1: iload 3
         // 2d2: istore 4
         // 2d4: iload 3
         // 2d5: istore 6
         // 2d7: iload 3
         // 2d8: istore 5
         // 2da: aload 11
         // 2dc: aload 12
         // 2de: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeTable$Builder.mergeFrom (Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeTable;)Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeTable$Builder;
         // 2e1: pop
         // 2e2: iload 3
         // 2e3: istore 4
         // 2e5: iload 3
         // 2e6: istore 6
         // 2e8: iload 3
         // 2e9: istore 5
         // 2eb: aload 0
         // 2ec: aload 11
         // 2ee: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeTable$Builder.buildPartial ()Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeTable;
         // 2f1: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Function.typeTable_ Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeTable;
         // 2f4: iload 3
         // 2f5: istore 4
         // 2f7: iload 3
         // 2f8: istore 6
         // 2fa: iload 3
         // 2fb: istore 5
         // 2fd: aload 0
         // 2fe: aload 0
         // 2ff: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Function.bitField0_ I
         // 302: sipush 128
         // 305: ior
         // 306: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Function.bitField0_ I
         // 309: goto 024
         // 30c: iload 3
         // 30d: istore 4
         // 30f: iload 3
         // 310: istore 6
         // 312: iload 3
         // 313: istore 5
         // 315: aload 0
         // 316: aload 0
         // 317: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Function.bitField0_ I
         // 31a: bipush 1
         // 31b: ior
         // 31c: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Function.bitField0_ I
         // 31f: iload 3
         // 320: istore 4
         // 322: iload 3
         // 323: istore 6
         // 325: iload 3
         // 326: istore 5
         // 328: aload 0
         // 329: aload 1
         // 32a: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readInt32 ()I
         // 32d: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Function.flags_ I
         // 330: goto 024
         // 333: iload 3
         // 334: istore 4
         // 336: iload 3
         // 337: istore 6
         // 339: iload 3
         // 33a: istore 5
         // 33c: aload 0
         // 33d: aload 0
         // 33e: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Function.bitField0_ I
         // 341: bipush 64
         // 343: ior
         // 344: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Function.bitField0_ I
         // 347: iload 3
         // 348: istore 4
         // 34a: iload 3
         // 34b: istore 6
         // 34d: iload 3
         // 34e: istore 5
         // 350: aload 0
         // 351: aload 1
         // 352: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readInt32 ()I
         // 355: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Function.receiverTypeId_ I
         // 358: goto 024
         // 35b: iload 3
         // 35c: istore 4
         // 35e: iload 3
         // 35f: istore 6
         // 361: iload 3
         // 362: istore 5
         // 364: aload 0
         // 365: aload 0
         // 366: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Function.bitField0_ I
         // 369: bipush 16
         // 36b: ior
         // 36c: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Function.bitField0_ I
         // 36f: iload 3
         // 370: istore 4
         // 372: iload 3
         // 373: istore 6
         // 375: iload 3
         // 376: istore 5
         // 378: aload 0
         // 379: aload 1
         // 37a: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readInt32 ()I
         // 37d: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Function.returnTypeId_ I
         // 380: goto 024
         // 383: iload 3
         // 384: istore 7
         // 386: iload 3
         // 387: sipush 256
         // 38a: iand
         // 38b: sipush 256
         // 38e: if_icmpeq 3c3
         // 391: iload 3
         // 392: istore 4
         // 394: iload 3
         // 395: istore 6
         // 397: iload 3
         // 398: istore 5
         // 39a: new java/util/ArrayList
         // 39d: astore 11
         // 39f: iload 3
         // 3a0: istore 4
         // 3a2: iload 3
         // 3a3: istore 6
         // 3a5: iload 3
         // 3a6: istore 5
         // 3a8: aload 11
         // 3aa: invokespecial java/util/ArrayList.<init> ()V
         // 3ad: iload 3
         // 3ae: istore 4
         // 3b0: iload 3
         // 3b1: istore 6
         // 3b3: iload 3
         // 3b4: istore 5
         // 3b6: aload 0
         // 3b7: aload 11
         // 3b9: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Function.valueParameter_ Ljava/util/List;
         // 3bc: iload 3
         // 3bd: sipush 256
         // 3c0: ior
         // 3c1: istore 7
         // 3c3: iload 7
         // 3c5: istore 4
         // 3c7: iload 7
         // 3c9: istore 6
         // 3cb: iload 7
         // 3cd: istore 5
         // 3cf: aload 0
         // 3d0: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Function.valueParameter_ Ljava/util/List;
         // 3d3: aload 1
         // 3d4: getstatic kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$ValueParameter.PARSER Lkotlin/reflect/jvm/internal/impl/protobuf/Parser;
         // 3d7: aload 2
         // 3d8: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readMessage (Lkotlin/reflect/jvm/internal/impl/protobuf/Parser;Lkotlin/reflect/jvm/internal/impl/protobuf/ExtensionRegistryLite;)Lkotlin/reflect/jvm/internal/impl/protobuf/MessageLite;
         // 3db: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
         // 3e0: pop
         // 3e1: iload 7
         // 3e3: istore 3
         // 3e4: goto 024
         // 3e7: aload 13
         // 3e9: astore 11
         // 3eb: iload 3
         // 3ec: istore 4
         // 3ee: iload 3
         // 3ef: istore 6
         // 3f1: iload 3
         // 3f2: istore 5
         // 3f4: aload 0
         // 3f5: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Function.bitField0_ I
         // 3f8: bipush 32
         // 3fa: iand
         // 3fb: bipush 32
         // 3fd: if_icmpne 412
         // 400: iload 3
         // 401: istore 4
         // 403: iload 3
         // 404: istore 6
         // 406: iload 3
         // 407: istore 5
         // 409: aload 0
         // 40a: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Function.receiverType_ Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;
         // 40d: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type.toBuilder ()Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type$Builder;
         // 410: astore 11
         // 412: iload 3
         // 413: istore 4
         // 415: iload 3
         // 416: istore 6
         // 418: iload 3
         // 419: istore 5
         // 41b: aload 1
         // 41c: getstatic kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type.PARSER Lkotlin/reflect/jvm/internal/impl/protobuf/Parser;
         // 41f: aload 2
         // 420: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readMessage (Lkotlin/reflect/jvm/internal/impl/protobuf/Parser;Lkotlin/reflect/jvm/internal/impl/protobuf/ExtensionRegistryLite;)Lkotlin/reflect/jvm/internal/impl/protobuf/MessageLite;
         // 423: checkcast kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type
         // 426: astore 12
         // 428: iload 3
         // 429: istore 4
         // 42b: iload 3
         // 42c: istore 6
         // 42e: iload 3
         // 42f: istore 5
         // 431: aload 0
         // 432: aload 12
         // 434: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Function.receiverType_ Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;
         // 437: aload 11
         // 439: ifnull 45f
         // 43c: iload 3
         // 43d: istore 4
         // 43f: iload 3
         // 440: istore 6
         // 442: iload 3
         // 443: istore 5
         // 445: aload 11
         // 447: aload 12
         // 449: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type$Builder.mergeFrom (Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;)Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type$Builder;
         // 44c: pop
         // 44d: iload 3
         // 44e: istore 4
         // 450: iload 3
         // 451: istore 6
         // 453: iload 3
         // 454: istore 5
         // 456: aload 0
         // 457: aload 11
         // 459: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type$Builder.buildPartial ()Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;
         // 45c: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Function.receiverType_ Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;
         // 45f: iload 3
         // 460: istore 4
         // 462: iload 3
         // 463: istore 6
         // 465: iload 3
         // 466: istore 5
         // 468: aload 0
         // 469: aload 0
         // 46a: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Function.bitField0_ I
         // 46d: bipush 32
         // 46f: ior
         // 470: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Function.bitField0_ I
         // 473: goto 024
         // 476: iload 3
         // 477: istore 7
         // 479: iload 3
         // 47a: bipush 32
         // 47c: iand
         // 47d: bipush 32
         // 47f: if_icmpeq 4b3
         // 482: iload 3
         // 483: istore 4
         // 485: iload 3
         // 486: istore 6
         // 488: iload 3
         // 489: istore 5
         // 48b: new java/util/ArrayList
         // 48e: astore 11
         // 490: iload 3
         // 491: istore 4
         // 493: iload 3
         // 494: istore 6
         // 496: iload 3
         // 497: istore 5
         // 499: aload 11
         // 49b: invokespecial java/util/ArrayList.<init> ()V
         // 49e: iload 3
         // 49f: istore 4
         // 4a1: iload 3
         // 4a2: istore 6
         // 4a4: iload 3
         // 4a5: istore 5
         // 4a7: aload 0
         // 4a8: aload 11
         // 4aa: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Function.typeParameter_ Ljava/util/List;
         // 4ad: iload 3
         // 4ae: bipush 32
         // 4b0: ior
         // 4b1: istore 7
         // 4b3: iload 7
         // 4b5: istore 4
         // 4b7: iload 7
         // 4b9: istore 6
         // 4bb: iload 7
         // 4bd: istore 5
         // 4bf: aload 0
         // 4c0: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Function.typeParameter_ Ljava/util/List;
         // 4c3: aload 1
         // 4c4: getstatic kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeParameter.PARSER Lkotlin/reflect/jvm/internal/impl/protobuf/Parser;
         // 4c7: aload 2
         // 4c8: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readMessage (Lkotlin/reflect/jvm/internal/impl/protobuf/Parser;Lkotlin/reflect/jvm/internal/impl/protobuf/ExtensionRegistryLite;)Lkotlin/reflect/jvm/internal/impl/protobuf/MessageLite;
         // 4cb: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
         // 4d0: pop
         // 4d1: iload 7
         // 4d3: istore 3
         // 4d4: goto 024
         // 4d7: aload 12
         // 4d9: astore 11
         // 4db: iload 3
         // 4dc: istore 4
         // 4de: iload 3
         // 4df: istore 6
         // 4e1: iload 3
         // 4e2: istore 5
         // 4e4: aload 0
         // 4e5: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Function.bitField0_ I
         // 4e8: bipush 8
         // 4ea: iand
         // 4eb: bipush 8
         // 4ed: if_icmpne 502
         // 4f0: iload 3
         // 4f1: istore 4
         // 4f3: iload 3
         // 4f4: istore 6
         // 4f6: iload 3
         // 4f7: istore 5
         // 4f9: aload 0
         // 4fa: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Function.returnType_ Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;
         // 4fd: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type.toBuilder ()Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type$Builder;
         // 500: astore 11
         // 502: iload 3
         // 503: istore 4
         // 505: iload 3
         // 506: istore 6
         // 508: iload 3
         // 509: istore 5
         // 50b: aload 1
         // 50c: getstatic kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type.PARSER Lkotlin/reflect/jvm/internal/impl/protobuf/Parser;
         // 50f: aload 2
         // 510: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readMessage (Lkotlin/reflect/jvm/internal/impl/protobuf/Parser;Lkotlin/reflect/jvm/internal/impl/protobuf/ExtensionRegistryLite;)Lkotlin/reflect/jvm/internal/impl/protobuf/MessageLite;
         // 513: checkcast kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type
         // 516: astore 12
         // 518: iload 3
         // 519: istore 4
         // 51b: iload 3
         // 51c: istore 6
         // 51e: iload 3
         // 51f: istore 5
         // 521: aload 0
         // 522: aload 12
         // 524: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Function.returnType_ Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;
         // 527: aload 11
         // 529: ifnull 54f
         // 52c: iload 3
         // 52d: istore 4
         // 52f: iload 3
         // 530: istore 6
         // 532: iload 3
         // 533: istore 5
         // 535: aload 11
         // 537: aload 12
         // 539: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type$Builder.mergeFrom (Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;)Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type$Builder;
         // 53c: pop
         // 53d: iload 3
         // 53e: istore 4
         // 540: iload 3
         // 541: istore 6
         // 543: iload 3
         // 544: istore 5
         // 546: aload 0
         // 547: aload 11
         // 549: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type$Builder.buildPartial ()Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;
         // 54c: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Function.returnType_ Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;
         // 54f: iload 3
         // 550: istore 4
         // 552: iload 3
         // 553: istore 6
         // 555: iload 3
         // 556: istore 5
         // 558: aload 0
         // 559: aload 0
         // 55a: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Function.bitField0_ I
         // 55d: bipush 8
         // 55f: ior
         // 560: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Function.bitField0_ I
         // 563: goto 024
         // 566: iload 3
         // 567: istore 4
         // 569: iload 3
         // 56a: istore 6
         // 56c: iload 3
         // 56d: istore 5
         // 56f: aload 0
         // 570: aload 0
         // 571: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Function.bitField0_ I
         // 574: bipush 4
         // 575: ior
         // 576: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Function.bitField0_ I
         // 579: iload 3
         // 57a: istore 4
         // 57c: iload 3
         // 57d: istore 6
         // 57f: iload 3
         // 580: istore 5
         // 582: aload 0
         // 583: aload 1
         // 584: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readInt32 ()I
         // 587: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Function.name_ I
         // 58a: goto 024
         // 58d: iload 3
         // 58e: istore 4
         // 590: iload 3
         // 591: istore 6
         // 593: iload 3
         // 594: istore 5
         // 596: aload 0
         // 597: aload 0
         // 598: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Function.bitField0_ I
         // 59b: bipush 2
         // 59c: ior
         // 59d: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Function.bitField0_ I
         // 5a0: iload 3
         // 5a1: istore 4
         // 5a3: iload 3
         // 5a4: istore 6
         // 5a6: iload 3
         // 5a7: istore 5
         // 5a9: aload 0
         // 5aa: aload 1
         // 5ab: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readInt32 ()I
         // 5ae: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Function.oldFlags_ I
         // 5b1: goto 024
         // 5b4: bipush 1
         // 5b5: istore 8
         // 5b7: goto 024
         // 5ba: iload 10
         // 5bc: ifne 024
         // 5bf: goto 5b4
         // 5c2: astore 1
         // 5c3: goto 5f0
         // 5c6: astore 2
         // 5c7: iload 6
         // 5c9: istore 4
         // 5cb: new kotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException
         // 5ce: astore 1
         // 5cf: iload 6
         // 5d1: istore 4
         // 5d3: aload 1
         // 5d4: aload 2
         // 5d5: invokevirtual java/io/IOException.getMessage ()Ljava/lang/String;
         // 5d8: invokespecial kotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException.<init> (Ljava/lang/String;)V
         // 5db: iload 6
         // 5dd: istore 4
         // 5df: aload 1
         // 5e0: aload 0
         // 5e1: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException.setUnfinishedMessage (Lkotlin/reflect/jvm/internal/impl/protobuf/MessageLite;)Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;
         // 5e4: athrow
         // 5e5: astore 1
         // 5e6: iload 5
         // 5e8: istore 4
         // 5ea: aload 1
         // 5eb: aload 0
         // 5ec: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException.setUnfinishedMessage (Lkotlin/reflect/jvm/internal/impl/protobuf/MessageLite;)Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;
         // 5ef: athrow
         // 5f0: iload 4
         // 5f2: bipush 32
         // 5f4: iand
         // 5f5: bipush 32
         // 5f7: if_icmpne 605
         // 5fa: aload 0
         // 5fb: aload 0
         // 5fc: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Function.typeParameter_ Ljava/util/List;
         // 5ff: invokestatic java/util/Collections.unmodifiableList (Ljava/util/List;)Ljava/util/List;
         // 602: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Function.typeParameter_ Ljava/util/List;
         // 605: iload 4
         // 607: sipush 256
         // 60a: iand
         // 60b: sipush 256
         // 60e: if_icmpne 61c
         // 611: aload 0
         // 612: aload 0
         // 613: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Function.valueParameter_ Ljava/util/List;
         // 616: invokestatic java/util/Collections.unmodifiableList (Ljava/util/List;)Ljava/util/List;
         // 619: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Function.valueParameter_ Ljava/util/List;
         // 61c: iload 4
         // 61e: sipush 1024
         // 621: iand
         // 622: sipush 1024
         // 625: if_icmpne 633
         // 628: aload 0
         // 629: aload 0
         // 62a: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Function.versionRequirement_ Ljava/util/List;
         // 62d: invokestatic java/util/Collections.unmodifiableList (Ljava/util/List;)Ljava/util/List;
         // 630: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Function.versionRequirement_ Ljava/util/List;
         // 633: aload 16
         // 635: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream.flush ()V
         // 638: aload 0
         // 639: aload 15
         // 63b: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/ByteString$Output.toByteString ()Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 63e: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Function.unknownFields Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 641: goto 650
         // 644: astore 1
         // 645: aload 0
         // 646: aload 15
         // 648: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/ByteString$Output.toByteString ()Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 64b: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Function.unknownFields Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 64e: aload 1
         // 64f: athrow
         // 650: aload 0
         // 651: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Function.makeExtensionsImmutable ()V
         // 654: aload 1
         // 655: athrow
         // 656: iload 3
         // 657: bipush 32
         // 659: iand
         // 65a: bipush 32
         // 65c: if_icmpne 66a
         // 65f: aload 0
         // 660: aload 0
         // 661: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Function.typeParameter_ Ljava/util/List;
         // 664: invokestatic java/util/Collections.unmodifiableList (Ljava/util/List;)Ljava/util/List;
         // 667: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Function.typeParameter_ Ljava/util/List;
         // 66a: iload 3
         // 66b: sipush 256
         // 66e: iand
         // 66f: sipush 256
         // 672: if_icmpne 680
         // 675: aload 0
         // 676: aload 0
         // 677: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Function.valueParameter_ Ljava/util/List;
         // 67a: invokestatic java/util/Collections.unmodifiableList (Ljava/util/List;)Ljava/util/List;
         // 67d: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Function.valueParameter_ Ljava/util/List;
         // 680: iload 3
         // 681: sipush 1024
         // 684: iand
         // 685: sipush 1024
         // 688: if_icmpne 696
         // 68b: aload 0
         // 68c: aload 0
         // 68d: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Function.versionRequirement_ Ljava/util/List;
         // 690: invokestatic java/util/Collections.unmodifiableList (Ljava/util/List;)Ljava/util/List;
         // 693: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Function.versionRequirement_ Ljava/util/List;
         // 696: aload 16
         // 698: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream.flush ()V
         // 69b: aload 0
         // 69c: aload 15
         // 69e: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/ByteString$Output.toByteString ()Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 6a1: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Function.unknownFields Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 6a4: goto 6b3
         // 6a7: astore 1
         // 6a8: aload 0
         // 6a9: aload 15
         // 6ab: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/ByteString$Output.toByteString ()Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 6ae: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Function.unknownFields Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 6b1: aload 1
         // 6b2: athrow
         // 6b3: aload 0
         // 6b4: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Function.makeExtensionsImmutable ()V
         // 6b7: return
         // 6b8: astore 2
         // 6b9: goto 638
         // 6bc: astore 1
         // 6bd: goto 69b
      }

      private Function(GeneratedMessageLite.ExtendableBuilder<ProtoBuf.Function, ?> var1) {
         super(var1);
         this.unknownFields = var1.getUnknownFields();
      }

      private Function(boolean var1) {
         this.unknownFields = ByteString.EMPTY;
      }

      public static ProtoBuf.Function getDefaultInstance() {
         return defaultInstance;
      }

      private void initFields() {
         this.flags_ = 6;
         this.oldFlags_ = 6;
         this.name_ = 0;
         this.returnType_ = ProtoBuf.Type.getDefaultInstance();
         this.returnTypeId_ = 0;
         this.typeParameter_ = Collections.emptyList();
         this.receiverType_ = ProtoBuf.Type.getDefaultInstance();
         this.receiverTypeId_ = 0;
         this.valueParameter_ = Collections.emptyList();
         this.typeTable_ = ProtoBuf.TypeTable.getDefaultInstance();
         this.versionRequirement_ = Collections.emptyList();
         this.contract_ = ProtoBuf.Contract.getDefaultInstance();
      }

      public static ProtoBuf.Function.Builder newBuilder() {
         return ProtoBuf.Function.Builder.create();
      }

      public static ProtoBuf.Function.Builder newBuilder(ProtoBuf.Function var0) {
         return newBuilder().mergeFrom(var0);
      }

      public static ProtoBuf.Function parseFrom(InputStream var0, ExtensionRegistryLite var1) throws IOException {
         return PARSER.parseFrom(var0, var1);
      }

      public ProtoBuf.Contract getContract() {
         return this.contract_;
      }

      public ProtoBuf.Function getDefaultInstanceForType() {
         return defaultInstance;
      }

      public int getFlags() {
         return this.flags_;
      }

      public int getName() {
         return this.name_;
      }

      public int getOldFlags() {
         return this.oldFlags_;
      }

      @Override
      public Parser<ProtoBuf.Function> getParserForType() {
         return PARSER;
      }

      public ProtoBuf.Type getReceiverType() {
         return this.receiverType_;
      }

      public int getReceiverTypeId() {
         return this.receiverTypeId_;
      }

      public ProtoBuf.Type getReturnType() {
         return this.returnType_;
      }

      public int getReturnTypeId() {
         return this.returnTypeId_;
      }

      @Override
      public int getSerializedSize() {
         int var1 = this.memoizedSerializedSize;
         if (var1 != -1) {
            return var1;
         } else {
            var1 = this.bitField0_;
            byte var4 = 0;
            if ((var1 & 2) == 2) {
               var1 = CodedOutputStream.computeInt32Size(1, this.oldFlags_) + 0;
            } else {
               var1 = 0;
            }

            int var2 = var1;
            if ((this.bitField0_ & 4) == 4) {
               var2 = var1 + CodedOutputStream.computeInt32Size(2, this.name_);
            }

            var1 = var2;
            if ((this.bitField0_ & 8) == 8) {
               var1 = var2 + CodedOutputStream.computeMessageSize(3, this.returnType_);
            }

            int var3 = 0;

            for (var2 = var1; var3 < this.typeParameter_.size(); var3++) {
               var2 += CodedOutputStream.computeMessageSize(4, this.typeParameter_.get(var3));
            }

            var1 = var2;
            if ((this.bitField0_ & 32) == 32) {
               var1 = var2 + CodedOutputStream.computeMessageSize(5, this.receiverType_);
            }

            for (int var14 = 0; var14 < this.valueParameter_.size(); var14++) {
               var1 += CodedOutputStream.computeMessageSize(6, this.valueParameter_.get(var14));
            }

            var2 = var1;
            if ((this.bitField0_ & 16) == 16) {
               var2 = var1 + CodedOutputStream.computeInt32Size(7, this.returnTypeId_);
            }

            var1 = var2;
            if ((this.bitField0_ & 64) == 64) {
               var1 = var2 + CodedOutputStream.computeInt32Size(8, this.receiverTypeId_);
            }

            var2 = var1;
            if ((this.bitField0_ & 1) == 1) {
               var2 = var1 + CodedOutputStream.computeInt32Size(9, this.flags_);
            }

            var1 = var2;
            if ((this.bitField0_ & 128) == 128) {
               var1 = var2 + CodedOutputStream.computeMessageSize(30, this.typeTable_);
            }

            var3 = 0;

            for (int var17 = var4; var17 < this.versionRequirement_.size(); var17++) {
               var3 += CodedOutputStream.computeInt32SizeNoTag(this.versionRequirement_.get(var17));
            }

            var2 = var1 + var3 + this.getVersionRequirementList().size() * 2;
            var1 = var2;
            if ((this.bitField0_ & 256) == 256) {
               var1 = var2 + CodedOutputStream.computeMessageSize(32, this.contract_);
            }

            var1 = var1 + this.extensionsSerializedSize() + this.unknownFields.size();
            this.memoizedSerializedSize = var1;
            return var1;
         }
      }

      public ProtoBuf.TypeParameter getTypeParameter(int var1) {
         return this.typeParameter_.get(var1);
      }

      public int getTypeParameterCount() {
         return this.typeParameter_.size();
      }

      public List<ProtoBuf.TypeParameter> getTypeParameterList() {
         return this.typeParameter_;
      }

      public ProtoBuf.TypeTable getTypeTable() {
         return this.typeTable_;
      }

      public ProtoBuf.ValueParameter getValueParameter(int var1) {
         return this.valueParameter_.get(var1);
      }

      public int getValueParameterCount() {
         return this.valueParameter_.size();
      }

      public List<ProtoBuf.ValueParameter> getValueParameterList() {
         return this.valueParameter_;
      }

      public List<Integer> getVersionRequirementList() {
         return this.versionRequirement_;
      }

      public boolean hasContract() {
         boolean var1;
         if ((this.bitField0_ & 256) == 256) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean hasFlags() {
         int var1 = this.bitField0_;
         boolean var2 = true;
         if ((var1 & 1) != 1) {
            var2 = false;
         }

         return var2;
      }

      public boolean hasName() {
         boolean var1;
         if ((this.bitField0_ & 4) == 4) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean hasOldFlags() {
         boolean var1;
         if ((this.bitField0_ & 2) == 2) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean hasReceiverType() {
         boolean var1;
         if ((this.bitField0_ & 32) == 32) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean hasReceiverTypeId() {
         boolean var1;
         if ((this.bitField0_ & 64) == 64) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean hasReturnType() {
         boolean var1;
         if ((this.bitField0_ & 8) == 8) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean hasReturnTypeId() {
         boolean var1;
         if ((this.bitField0_ & 16) == 16) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean hasTypeTable() {
         boolean var1;
         if ((this.bitField0_ & 128) == 128) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      @Override
      public final boolean isInitialized() {
         byte var1 = this.memoizedIsInitialized;
         if (var1 == 1) {
            return true;
         } else if (var1 == 0) {
            return false;
         } else if (!this.hasName()) {
            this.memoizedIsInitialized = 0;
            return false;
         } else if (this.hasReturnType() && !this.getReturnType().isInitialized()) {
            this.memoizedIsInitialized = 0;
            return false;
         } else {
            for (int var2 = 0; var2 < this.getTypeParameterCount(); var2++) {
               if (!this.getTypeParameter(var2).isInitialized()) {
                  this.memoizedIsInitialized = 0;
                  return false;
               }
            }

            if (this.hasReceiverType() && !this.getReceiverType().isInitialized()) {
               this.memoizedIsInitialized = 0;
               return false;
            } else {
               for (int var3 = 0; var3 < this.getValueParameterCount(); var3++) {
                  if (!this.getValueParameter(var3).isInitialized()) {
                     this.memoizedIsInitialized = 0;
                     return false;
                  }
               }

               if (this.hasTypeTable() && !this.getTypeTable().isInitialized()) {
                  this.memoizedIsInitialized = 0;
                  return false;
               } else if (this.hasContract() && !this.getContract().isInitialized()) {
                  this.memoizedIsInitialized = 0;
                  return false;
               } else if (!this.extensionsAreInitialized()) {
                  this.memoizedIsInitialized = 0;
                  return false;
               } else {
                  this.memoizedIsInitialized = 1;
                  return true;
               }
            }
         }
      }

      public ProtoBuf.Function.Builder newBuilderForType() {
         return newBuilder();
      }

      public ProtoBuf.Function.Builder toBuilder() {
         return newBuilder(this);
      }

      @Override
      public void writeTo(CodedOutputStream var1) throws IOException {
         this.getSerializedSize();
         GeneratedMessageLite.ExtendableMessage.ExtensionWriter var4 = this.newExtensionWriter();
         if ((this.bitField0_ & 2) == 2) {
            var1.writeInt32(1, this.oldFlags_);
         }

         if ((this.bitField0_ & 4) == 4) {
            var1.writeInt32(2, this.name_);
         }

         if ((this.bitField0_ & 8) == 8) {
            var1.writeMessage(3, this.returnType_);
         }

         byte var3 = 0;

         for (int var2 = 0; var2 < this.typeParameter_.size(); var2++) {
            var1.writeMessage(4, this.typeParameter_.get(var2));
         }

         if ((this.bitField0_ & 32) == 32) {
            var1.writeMessage(5, this.receiverType_);
         }

         for (int var5 = 0; var5 < this.valueParameter_.size(); var5++) {
            var1.writeMessage(6, this.valueParameter_.get(var5));
         }

         if ((this.bitField0_ & 16) == 16) {
            var1.writeInt32(7, this.returnTypeId_);
         }

         if ((this.bitField0_ & 64) == 64) {
            var1.writeInt32(8, this.receiverTypeId_);
         }

         if ((this.bitField0_ & 1) == 1) {
            var1.writeInt32(9, this.flags_);
         }

         int var6 = var3;
         if ((this.bitField0_ & 128) == 128) {
            var1.writeMessage(30, this.typeTable_);
            var6 = var3;
         }

         while (var6 < this.versionRequirement_.size()) {
            var1.writeInt32(31, this.versionRequirement_.get(var6));
            var6++;
         }

         if ((this.bitField0_ & 256) == 256) {
            var1.writeMessage(32, this.contract_);
         }

         var4.writeUntil(19000, var1);
         var1.writeRawBytes(this.unknownFields);
      }

      public static final class Builder
         extends GeneratedMessageLite.ExtendableBuilder<ProtoBuf.Function, ProtoBuf.Function.Builder>
         implements ProtoBuf$FunctionOrBuilder {
         private int bitField0_;
         private ProtoBuf.Contract contract_;
         private int flags_ = 6;
         private int name_;
         private int oldFlags_ = 6;
         private int receiverTypeId_;
         private ProtoBuf.Type receiverType_;
         private int returnTypeId_;
         private ProtoBuf.Type returnType_ = ProtoBuf.Type.getDefaultInstance();
         private List<ProtoBuf.TypeParameter> typeParameter_ = Collections.emptyList();
         private ProtoBuf.TypeTable typeTable_;
         private List<ProtoBuf.ValueParameter> valueParameter_;
         private List<Integer> versionRequirement_;

         private Builder() {
            this.receiverType_ = ProtoBuf.Type.getDefaultInstance();
            this.valueParameter_ = Collections.emptyList();
            this.typeTable_ = ProtoBuf.TypeTable.getDefaultInstance();
            this.versionRequirement_ = Collections.emptyList();
            this.contract_ = ProtoBuf.Contract.getDefaultInstance();
            this.maybeForceBuilderInitialization();
         }

         private static ProtoBuf.Function.Builder create() {
            return new ProtoBuf.Function.Builder();
         }

         private void ensureTypeParameterIsMutable() {
            if ((this.bitField0_ & 32) != 32) {
               this.typeParameter_ = new ArrayList<>(this.typeParameter_);
               this.bitField0_ |= 32;
            }
         }

         private void ensureValueParameterIsMutable() {
            if ((this.bitField0_ & 256) != 256) {
               this.valueParameter_ = new ArrayList<>(this.valueParameter_);
               this.bitField0_ |= 256;
            }
         }

         private void ensureVersionRequirementIsMutable() {
            if ((this.bitField0_ & 1024) != 1024) {
               this.versionRequirement_ = new ArrayList<>(this.versionRequirement_);
               this.bitField0_ |= 1024;
            }
         }

         private void maybeForceBuilderInitialization() {
         }

         public ProtoBuf.Function build() {
            ProtoBuf.Function var1 = this.buildPartial();
            if (var1.isInitialized()) {
               return var1;
            } else {
               throw newUninitializedMessageException(var1);
            }
         }

         public ProtoBuf.Function buildPartial() {
            ProtoBuf.Function var4 = new ProtoBuf.Function(this);
            int var3 = this.bitField0_;
            int var2 = 1;
            if ((var3 & 1) != 1) {
               var2 = 0;
            }

            var4.flags_ = this.flags_;
            int var1 = var2;
            if ((var3 & 2) == 2) {
               var1 = var2 | 2;
            }

            var4.oldFlags_ = this.oldFlags_;
            var2 = var1;
            if ((var3 & 4) == 4) {
               var2 = var1 | 4;
            }

            var4.name_ = this.name_;
            var1 = var2;
            if ((var3 & 8) == 8) {
               var1 = var2 | 8;
            }

            var4.returnType_ = this.returnType_;
            var2 = var1;
            if ((var3 & 16) == 16) {
               var2 = var1 | 16;
            }

            var4.returnTypeId_ = this.returnTypeId_;
            if ((this.bitField0_ & 32) == 32) {
               this.typeParameter_ = Collections.unmodifiableList(this.typeParameter_);
               this.bitField0_ &= -33;
            }

            var4.typeParameter_ = this.typeParameter_;
            var1 = var2;
            if ((var3 & 64) == 64) {
               var1 = var2 | 32;
            }

            var4.receiverType_ = this.receiverType_;
            var2 = var1;
            if ((var3 & 128) == 128) {
               var2 = var1 | 64;
            }

            var4.receiverTypeId_ = this.receiverTypeId_;
            if ((this.bitField0_ & 256) == 256) {
               this.valueParameter_ = Collections.unmodifiableList(this.valueParameter_);
               this.bitField0_ &= -257;
            }

            var4.valueParameter_ = this.valueParameter_;
            var1 = var2;
            if ((var3 & 512) == 512) {
               var1 = var2 | 128;
            }

            var4.typeTable_ = this.typeTable_;
            if ((this.bitField0_ & 1024) == 1024) {
               this.versionRequirement_ = Collections.unmodifiableList(this.versionRequirement_);
               this.bitField0_ &= -1025;
            }

            var4.versionRequirement_ = this.versionRequirement_;
            var2 = var1;
            if ((var3 & 2048) == 2048) {
               var2 = var1 | 256;
            }

            var4.contract_ = this.contract_;
            var4.bitField0_ = var2;
            return var4;
         }

         public ProtoBuf.Function.Builder clone() {
            return create().mergeFrom(this.buildPartial());
         }

         public ProtoBuf.Contract getContract() {
            return this.contract_;
         }

         public ProtoBuf.Function getDefaultInstanceForType() {
            return ProtoBuf.Function.getDefaultInstance();
         }

         public ProtoBuf.Type getReceiverType() {
            return this.receiverType_;
         }

         public ProtoBuf.Type getReturnType() {
            return this.returnType_;
         }

         public ProtoBuf.TypeParameter getTypeParameter(int var1) {
            return this.typeParameter_.get(var1);
         }

         public int getTypeParameterCount() {
            return this.typeParameter_.size();
         }

         public ProtoBuf.TypeTable getTypeTable() {
            return this.typeTable_;
         }

         public ProtoBuf.ValueParameter getValueParameter(int var1) {
            return this.valueParameter_.get(var1);
         }

         public int getValueParameterCount() {
            return this.valueParameter_.size();
         }

         public boolean hasContract() {
            boolean var1;
            if ((this.bitField0_ & 2048) == 2048) {
               var1 = true;
            } else {
               var1 = false;
            }

            return var1;
         }

         public boolean hasName() {
            boolean var1;
            if ((this.bitField0_ & 4) == 4) {
               var1 = true;
            } else {
               var1 = false;
            }

            return var1;
         }

         public boolean hasReceiverType() {
            boolean var1;
            if ((this.bitField0_ & 64) == 64) {
               var1 = true;
            } else {
               var1 = false;
            }

            return var1;
         }

         public boolean hasReturnType() {
            boolean var1;
            if ((this.bitField0_ & 8) == 8) {
               var1 = true;
            } else {
               var1 = false;
            }

            return var1;
         }

         public boolean hasTypeTable() {
            boolean var1;
            if ((this.bitField0_ & 512) == 512) {
               var1 = true;
            } else {
               var1 = false;
            }

            return var1;
         }

         @Override
         public final boolean isInitialized() {
            if (!this.hasName()) {
               return false;
            } else if (this.hasReturnType() && !this.getReturnType().isInitialized()) {
               return false;
            } else {
               for (int var1 = 0; var1 < this.getTypeParameterCount(); var1++) {
                  if (!this.getTypeParameter(var1).isInitialized()) {
                     return false;
                  }
               }

               if (this.hasReceiverType() && !this.getReceiverType().isInitialized()) {
                  return false;
               } else {
                  for (int var2 = 0; var2 < this.getValueParameterCount(); var2++) {
                     if (!this.getValueParameter(var2).isInitialized()) {
                        return false;
                     }
                  }

                  if (this.hasTypeTable() && !this.getTypeTable().isInitialized()) {
                     return false;
                  } else {
                     return this.hasContract() && !this.getContract().isInitialized() ? false : this.extensionsAreInitialized();
                  }
               }
            }
         }

         public ProtoBuf.Function.Builder mergeContract(ProtoBuf.Contract var1) {
            if ((this.bitField0_ & 2048) == 2048 && this.contract_ != ProtoBuf.Contract.getDefaultInstance()) {
               this.contract_ = ProtoBuf.Contract.newBuilder(this.contract_).mergeFrom(var1).buildPartial();
            } else {
               this.contract_ = var1;
            }

            this.bitField0_ |= 2048;
            return this;
         }

         public ProtoBuf.Function.Builder mergeFrom(ProtoBuf.Function var1) {
            if (var1 == ProtoBuf.Function.getDefaultInstance()) {
               return this;
            } else {
               if (var1.hasFlags()) {
                  this.setFlags(var1.getFlags());
               }

               if (var1.hasOldFlags()) {
                  this.setOldFlags(var1.getOldFlags());
               }

               if (var1.hasName()) {
                  this.setName(var1.getName());
               }

               if (var1.hasReturnType()) {
                  this.mergeReturnType(var1.getReturnType());
               }

               if (var1.hasReturnTypeId()) {
                  this.setReturnTypeId(var1.getReturnTypeId());
               }

               if (!var1.typeParameter_.isEmpty()) {
                  if (this.typeParameter_.isEmpty()) {
                     this.typeParameter_ = var1.typeParameter_;
                     this.bitField0_ &= -33;
                  } else {
                     this.ensureTypeParameterIsMutable();
                     this.typeParameter_.addAll(var1.typeParameter_);
                  }
               }

               if (var1.hasReceiverType()) {
                  this.mergeReceiverType(var1.getReceiverType());
               }

               if (var1.hasReceiverTypeId()) {
                  this.setReceiverTypeId(var1.getReceiverTypeId());
               }

               if (!var1.valueParameter_.isEmpty()) {
                  if (this.valueParameter_.isEmpty()) {
                     this.valueParameter_ = var1.valueParameter_;
                     this.bitField0_ &= -257;
                  } else {
                     this.ensureValueParameterIsMutable();
                     this.valueParameter_.addAll(var1.valueParameter_);
                  }
               }

               if (var1.hasTypeTable()) {
                  this.mergeTypeTable(var1.getTypeTable());
               }

               if (!var1.versionRequirement_.isEmpty()) {
                  if (this.versionRequirement_.isEmpty()) {
                     this.versionRequirement_ = var1.versionRequirement_;
                     this.bitField0_ &= -1025;
                  } else {
                     this.ensureVersionRequirementIsMutable();
                     this.versionRequirement_.addAll(var1.versionRequirement_);
                  }
               }

               if (var1.hasContract()) {
                  this.mergeContract(var1.getContract());
               }

               this.mergeExtensionFields(var1);
               this.setUnknownFields(this.getUnknownFields().concat(var1.unknownFields));
               return this;
            }
         }

         public ProtoBuf.Function.Builder mergeFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws IOException {
            Object var3 = null;

            label75: {
               try {
                  var14 = ProtoBuf.Function.PARSER.parsePartialFrom(var1, var2);
                  break label75;
               } catch (InvalidProtocolBufferException var11) {
                  var13 = var11;
                  var15 = (ProtoBuf.Function)var11.getUnfinishedMessage();
               } finally {
                  ;
               }

               try {
                  throw var13;
               } finally {
                  if (var15 != null) {
                     this.mergeFrom(var15);
                  }

                  throw var13;
               }
            }

            if (var14 != null) {
               this.mergeFrom(var14);
            }

            return this;
         }

         public ProtoBuf.Function.Builder mergeReceiverType(ProtoBuf.Type var1) {
            if ((this.bitField0_ & 64) == 64 && this.receiverType_ != ProtoBuf.Type.getDefaultInstance()) {
               this.receiverType_ = ProtoBuf.Type.newBuilder(this.receiverType_).mergeFrom(var1).buildPartial();
            } else {
               this.receiverType_ = var1;
            }

            this.bitField0_ |= 64;
            return this;
         }

         public ProtoBuf.Function.Builder mergeReturnType(ProtoBuf.Type var1) {
            if ((this.bitField0_ & 8) == 8 && this.returnType_ != ProtoBuf.Type.getDefaultInstance()) {
               this.returnType_ = ProtoBuf.Type.newBuilder(this.returnType_).mergeFrom(var1).buildPartial();
            } else {
               this.returnType_ = var1;
            }

            this.bitField0_ |= 8;
            return this;
         }

         public ProtoBuf.Function.Builder mergeTypeTable(ProtoBuf.TypeTable var1) {
            if ((this.bitField0_ & 512) == 512 && this.typeTable_ != ProtoBuf.TypeTable.getDefaultInstance()) {
               this.typeTable_ = ProtoBuf.TypeTable.newBuilder(this.typeTable_).mergeFrom(var1).buildPartial();
            } else {
               this.typeTable_ = var1;
            }

            this.bitField0_ |= 512;
            return this;
         }

         public ProtoBuf.Function.Builder setFlags(int var1) {
            this.bitField0_ |= 1;
            this.flags_ = var1;
            return this;
         }

         public ProtoBuf.Function.Builder setName(int var1) {
            this.bitField0_ |= 4;
            this.name_ = var1;
            return this;
         }

         public ProtoBuf.Function.Builder setOldFlags(int var1) {
            this.bitField0_ |= 2;
            this.oldFlags_ = var1;
            return this;
         }

         public ProtoBuf.Function.Builder setReceiverTypeId(int var1) {
            this.bitField0_ |= 128;
            this.receiverTypeId_ = var1;
            return this;
         }

         public ProtoBuf.Function.Builder setReturnTypeId(int var1) {
            this.bitField0_ |= 16;
            this.returnTypeId_ = var1;
            return this;
         }
      }
   }

   public static enum MemberKind implements Internal.EnumLite {
      DECLARATION,
      DELEGATION,
      FAKE_OVERRIDE,
      SYNTHESIZED;

      private static final ProtoBuf.MemberKind[] $VALUES;
      private static Internal.EnumLiteMap<ProtoBuf.MemberKind> internalValueMap = new Internal.EnumLiteMap<ProtoBuf.MemberKind>() {
         public ProtoBuf.MemberKind findValueByNumber(int var1) {
            return ProtoBuf.MemberKind.valueOf(var1);
         }
      };
      private final int value;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         ProtoBuf.MemberKind var1 = new ProtoBuf.MemberKind(0, 0);
         DECLARATION = var1;
         ProtoBuf.MemberKind var2 = new ProtoBuf.MemberKind(1, 1);
         FAKE_OVERRIDE = var2;
         ProtoBuf.MemberKind var0 = new ProtoBuf.MemberKind(2, 2);
         DELEGATION = var0;
         ProtoBuf.MemberKind var3 = new ProtoBuf.MemberKind(3, 3);
         SYNTHESIZED = var3;
         $VALUES = new ProtoBuf.MemberKind[]{var1, var2, var0, var3};
      }

      private MemberKind(int var3, int var4) {
         this.value = var4;
      }

      public static ProtoBuf.MemberKind valueOf(int var0) {
         if (var0 != 0) {
            if (var0 != 1) {
               if (var0 != 2) {
                  return var0 != 3 ? null : SYNTHESIZED;
               } else {
                  return DELEGATION;
               }
            } else {
               return FAKE_OVERRIDE;
            }
         } else {
            return DECLARATION;
         }
      }

      @Override
      public final int getNumber() {
         return this.value;
      }
   }

   public static enum Modality implements Internal.EnumLite {
      ABSTRACT,
      FINAL,
      OPEN,
      SEALED;

      private static final ProtoBuf.Modality[] $VALUES;
      private static Internal.EnumLiteMap<ProtoBuf.Modality> internalValueMap = new Internal.EnumLiteMap<ProtoBuf.Modality>() {
         public ProtoBuf.Modality findValueByNumber(int var1) {
            return ProtoBuf.Modality.valueOf(var1);
         }
      };
      private final int value;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         ProtoBuf.Modality var1 = new ProtoBuf.Modality(0, 0);
         FINAL = var1;
         ProtoBuf.Modality var3 = new ProtoBuf.Modality(1, 1);
         OPEN = var3;
         ProtoBuf.Modality var2 = new ProtoBuf.Modality(2, 2);
         ABSTRACT = var2;
         ProtoBuf.Modality var0 = new ProtoBuf.Modality(3, 3);
         SEALED = var0;
         $VALUES = new ProtoBuf.Modality[]{var1, var3, var2, var0};
      }

      private Modality(int var3, int var4) {
         this.value = var4;
      }

      public static ProtoBuf.Modality valueOf(int var0) {
         if (var0 != 0) {
            if (var0 != 1) {
               if (var0 != 2) {
                  return var0 != 3 ? null : SEALED;
               } else {
                  return ABSTRACT;
               }
            } else {
               return OPEN;
            }
         } else {
            return FINAL;
         }
      }

      @Override
      public final int getNumber() {
         return this.value;
      }
   }

   public static final class Package extends GeneratedMessageLite.ExtendableMessage<ProtoBuf.Package> implements ProtoBuf$PackageOrBuilder {
      public static Parser<ProtoBuf.Package> PARSER = new AbstractParser<ProtoBuf.Package>() {
         public ProtoBuf.Package parsePartialFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws InvalidProtocolBufferException {
            return new ProtoBuf.Package(var1, var2);
         }
      };
      private static final ProtoBuf.Package defaultInstance;
      private int bitField0_;
      private List<ProtoBuf.Function> function_;
      private byte memoizedIsInitialized = -1;
      private int memoizedSerializedSize = -1;
      private List<ProtoBuf.Property> property_;
      private List<ProtoBuf.TypeAlias> typeAlias_;
      private ProtoBuf.TypeTable typeTable_;
      private final ByteString unknownFields;
      private ProtoBuf.VersionRequirementTable versionRequirementTable_;

      static {
         ProtoBuf.Package var0 = new ProtoBuf.Package(true);
         defaultInstance = var0;
         var0.initFields();
      }

      private Package(CodedInputStream param1, ExtensionRegistryLite param2) throws InvalidProtocolBufferException {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         // java.lang.RuntimeException: parsing failure!
         //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
         //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
         //
         // Bytecode:
         // 000: aload 0
         // 001: invokespecial kotlin/reflect/jvm/internal/impl/protobuf/GeneratedMessageLite$ExtendableMessage.<init> ()V
         // 004: aload 0
         // 005: bipush -1
         // 006: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Package.memoizedIsInitialized B
         // 009: aload 0
         // 00a: bipush -1
         // 00b: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Package.memoizedSerializedSize I
         // 00e: aload 0
         // 00f: invokespecial kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Package.initFields ()V
         // 012: invokestatic kotlin/reflect/jvm/internal/impl/protobuf/ByteString.newOutput ()Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString$Output;
         // 015: astore 11
         // 017: aload 11
         // 019: bipush 1
         // 01a: invokestatic kotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream.newInstance (Ljava/io/OutputStream;I)Lkotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream;
         // 01d: astore 12
         // 01f: bipush 0
         // 020: istore 8
         // 022: bipush 0
         // 023: istore 3
         // 024: iload 8
         // 026: ifne 33f
         // 029: iload 3
         // 02a: istore 4
         // 02c: iload 3
         // 02d: istore 5
         // 02f: iload 3
         // 030: istore 6
         // 032: aload 1
         // 033: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readTag ()I
         // 036: istore 7
         // 038: iload 7
         // 03a: ifeq 2af
         // 03d: iload 7
         // 03f: bipush 26
         // 041: if_icmpeq 251
         // 044: iload 7
         // 046: bipush 34
         // 048: if_icmpeq 1f3
         // 04b: iload 7
         // 04d: bipush 42
         // 04f: if_icmpeq 195
         // 052: aconst_null
         // 053: astore 10
         // 055: aconst_null
         // 056: astore 9
         // 058: iload 7
         // 05a: sipush 242
         // 05d: if_icmpeq 109
         // 060: iload 7
         // 062: sipush 258
         // 065: if_icmpeq 081
         // 068: iload 3
         // 069: istore 4
         // 06b: iload 3
         // 06c: istore 5
         // 06e: iload 3
         // 06f: istore 6
         // 071: aload 0
         // 072: aload 1
         // 073: aload 12
         // 075: aload 2
         // 076: iload 7
         // 078: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Package.parseUnknownField (Lkotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream;Lkotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream;Lkotlin/reflect/jvm/internal/impl/protobuf/ExtensionRegistryLite;I)Z
         // 07b: ifne 024
         // 07e: goto 2af
         // 081: iload 3
         // 082: istore 4
         // 084: iload 3
         // 085: istore 5
         // 087: iload 3
         // 088: istore 6
         // 08a: aload 0
         // 08b: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Package.bitField0_ I
         // 08e: bipush 2
         // 08f: iand
         // 090: bipush 2
         // 091: if_icmpne 0a6
         // 094: iload 3
         // 095: istore 4
         // 097: iload 3
         // 098: istore 5
         // 09a: iload 3
         // 09b: istore 6
         // 09d: aload 0
         // 09e: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Package.versionRequirementTable_ Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$VersionRequirementTable;
         // 0a1: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$VersionRequirementTable.toBuilder ()Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$VersionRequirementTable$Builder;
         // 0a4: astore 9
         // 0a6: iload 3
         // 0a7: istore 4
         // 0a9: iload 3
         // 0aa: istore 5
         // 0ac: iload 3
         // 0ad: istore 6
         // 0af: aload 1
         // 0b0: getstatic kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$VersionRequirementTable.PARSER Lkotlin/reflect/jvm/internal/impl/protobuf/Parser;
         // 0b3: aload 2
         // 0b4: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readMessage (Lkotlin/reflect/jvm/internal/impl/protobuf/Parser;Lkotlin/reflect/jvm/internal/impl/protobuf/ExtensionRegistryLite;)Lkotlin/reflect/jvm/internal/impl/protobuf/MessageLite;
         // 0b7: checkcast kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$VersionRequirementTable
         // 0ba: astore 10
         // 0bc: iload 3
         // 0bd: istore 4
         // 0bf: iload 3
         // 0c0: istore 5
         // 0c2: iload 3
         // 0c3: istore 6
         // 0c5: aload 0
         // 0c6: aload 10
         // 0c8: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Package.versionRequirementTable_ Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$VersionRequirementTable;
         // 0cb: aload 9
         // 0cd: ifnull 0f3
         // 0d0: iload 3
         // 0d1: istore 4
         // 0d3: iload 3
         // 0d4: istore 5
         // 0d6: iload 3
         // 0d7: istore 6
         // 0d9: aload 9
         // 0db: aload 10
         // 0dd: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$VersionRequirementTable$Builder.mergeFrom (Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$VersionRequirementTable;)Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$VersionRequirementTable$Builder;
         // 0e0: pop
         // 0e1: iload 3
         // 0e2: istore 4
         // 0e4: iload 3
         // 0e5: istore 5
         // 0e7: iload 3
         // 0e8: istore 6
         // 0ea: aload 0
         // 0eb: aload 9
         // 0ed: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$VersionRequirementTable$Builder.buildPartial ()Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$VersionRequirementTable;
         // 0f0: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Package.versionRequirementTable_ Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$VersionRequirementTable;
         // 0f3: iload 3
         // 0f4: istore 4
         // 0f6: iload 3
         // 0f7: istore 5
         // 0f9: iload 3
         // 0fa: istore 6
         // 0fc: aload 0
         // 0fd: aload 0
         // 0fe: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Package.bitField0_ I
         // 101: bipush 2
         // 102: ior
         // 103: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Package.bitField0_ I
         // 106: goto 024
         // 109: aload 10
         // 10b: astore 9
         // 10d: iload 3
         // 10e: istore 4
         // 110: iload 3
         // 111: istore 5
         // 113: iload 3
         // 114: istore 6
         // 116: aload 0
         // 117: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Package.bitField0_ I
         // 11a: bipush 1
         // 11b: iand
         // 11c: bipush 1
         // 11d: if_icmpne 132
         // 120: iload 3
         // 121: istore 4
         // 123: iload 3
         // 124: istore 5
         // 126: iload 3
         // 127: istore 6
         // 129: aload 0
         // 12a: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Package.typeTable_ Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeTable;
         // 12d: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeTable.toBuilder ()Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeTable$Builder;
         // 130: astore 9
         // 132: iload 3
         // 133: istore 4
         // 135: iload 3
         // 136: istore 5
         // 138: iload 3
         // 139: istore 6
         // 13b: aload 1
         // 13c: getstatic kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeTable.PARSER Lkotlin/reflect/jvm/internal/impl/protobuf/Parser;
         // 13f: aload 2
         // 140: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readMessage (Lkotlin/reflect/jvm/internal/impl/protobuf/Parser;Lkotlin/reflect/jvm/internal/impl/protobuf/ExtensionRegistryLite;)Lkotlin/reflect/jvm/internal/impl/protobuf/MessageLite;
         // 143: checkcast kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeTable
         // 146: astore 10
         // 148: iload 3
         // 149: istore 4
         // 14b: iload 3
         // 14c: istore 5
         // 14e: iload 3
         // 14f: istore 6
         // 151: aload 0
         // 152: aload 10
         // 154: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Package.typeTable_ Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeTable;
         // 157: aload 9
         // 159: ifnull 17f
         // 15c: iload 3
         // 15d: istore 4
         // 15f: iload 3
         // 160: istore 5
         // 162: iload 3
         // 163: istore 6
         // 165: aload 9
         // 167: aload 10
         // 169: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeTable$Builder.mergeFrom (Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeTable;)Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeTable$Builder;
         // 16c: pop
         // 16d: iload 3
         // 16e: istore 4
         // 170: iload 3
         // 171: istore 5
         // 173: iload 3
         // 174: istore 6
         // 176: aload 0
         // 177: aload 9
         // 179: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeTable$Builder.buildPartial ()Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeTable;
         // 17c: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Package.typeTable_ Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeTable;
         // 17f: iload 3
         // 180: istore 4
         // 182: iload 3
         // 183: istore 5
         // 185: iload 3
         // 186: istore 6
         // 188: aload 0
         // 189: aload 0
         // 18a: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Package.bitField0_ I
         // 18d: bipush 1
         // 18e: ior
         // 18f: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Package.bitField0_ I
         // 192: goto 024
         // 195: iload 3
         // 196: istore 7
         // 198: iload 3
         // 199: bipush 4
         // 19a: iand
         // 19b: bipush 4
         // 19c: if_icmpeq 1cf
         // 19f: iload 3
         // 1a0: istore 4
         // 1a2: iload 3
         // 1a3: istore 5
         // 1a5: iload 3
         // 1a6: istore 6
         // 1a8: new java/util/ArrayList
         // 1ab: astore 9
         // 1ad: iload 3
         // 1ae: istore 4
         // 1b0: iload 3
         // 1b1: istore 5
         // 1b3: iload 3
         // 1b4: istore 6
         // 1b6: aload 9
         // 1b8: invokespecial java/util/ArrayList.<init> ()V
         // 1bb: iload 3
         // 1bc: istore 4
         // 1be: iload 3
         // 1bf: istore 5
         // 1c1: iload 3
         // 1c2: istore 6
         // 1c4: aload 0
         // 1c5: aload 9
         // 1c7: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Package.typeAlias_ Ljava/util/List;
         // 1ca: iload 3
         // 1cb: bipush 4
         // 1cc: ior
         // 1cd: istore 7
         // 1cf: iload 7
         // 1d1: istore 4
         // 1d3: iload 7
         // 1d5: istore 5
         // 1d7: iload 7
         // 1d9: istore 6
         // 1db: aload 0
         // 1dc: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Package.typeAlias_ Ljava/util/List;
         // 1df: aload 1
         // 1e0: getstatic kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeAlias.PARSER Lkotlin/reflect/jvm/internal/impl/protobuf/Parser;
         // 1e3: aload 2
         // 1e4: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readMessage (Lkotlin/reflect/jvm/internal/impl/protobuf/Parser;Lkotlin/reflect/jvm/internal/impl/protobuf/ExtensionRegistryLite;)Lkotlin/reflect/jvm/internal/impl/protobuf/MessageLite;
         // 1e7: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
         // 1ec: pop
         // 1ed: iload 7
         // 1ef: istore 3
         // 1f0: goto 024
         // 1f3: iload 3
         // 1f4: istore 7
         // 1f6: iload 3
         // 1f7: bipush 2
         // 1f8: iand
         // 1f9: bipush 2
         // 1fa: if_icmpeq 22d
         // 1fd: iload 3
         // 1fe: istore 4
         // 200: iload 3
         // 201: istore 5
         // 203: iload 3
         // 204: istore 6
         // 206: new java/util/ArrayList
         // 209: astore 9
         // 20b: iload 3
         // 20c: istore 4
         // 20e: iload 3
         // 20f: istore 5
         // 211: iload 3
         // 212: istore 6
         // 214: aload 9
         // 216: invokespecial java/util/ArrayList.<init> ()V
         // 219: iload 3
         // 21a: istore 4
         // 21c: iload 3
         // 21d: istore 5
         // 21f: iload 3
         // 220: istore 6
         // 222: aload 0
         // 223: aload 9
         // 225: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Package.property_ Ljava/util/List;
         // 228: iload 3
         // 229: bipush 2
         // 22a: ior
         // 22b: istore 7
         // 22d: iload 7
         // 22f: istore 4
         // 231: iload 7
         // 233: istore 5
         // 235: iload 7
         // 237: istore 6
         // 239: aload 0
         // 23a: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Package.property_ Ljava/util/List;
         // 23d: aload 1
         // 23e: getstatic kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Property.PARSER Lkotlin/reflect/jvm/internal/impl/protobuf/Parser;
         // 241: aload 2
         // 242: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readMessage (Lkotlin/reflect/jvm/internal/impl/protobuf/Parser;Lkotlin/reflect/jvm/internal/impl/protobuf/ExtensionRegistryLite;)Lkotlin/reflect/jvm/internal/impl/protobuf/MessageLite;
         // 245: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
         // 24a: pop
         // 24b: iload 7
         // 24d: istore 3
         // 24e: goto 024
         // 251: iload 3
         // 252: istore 7
         // 254: iload 3
         // 255: bipush 1
         // 256: iand
         // 257: bipush 1
         // 258: if_icmpeq 28b
         // 25b: iload 3
         // 25c: istore 4
         // 25e: iload 3
         // 25f: istore 5
         // 261: iload 3
         // 262: istore 6
         // 264: new java/util/ArrayList
         // 267: astore 9
         // 269: iload 3
         // 26a: istore 4
         // 26c: iload 3
         // 26d: istore 5
         // 26f: iload 3
         // 270: istore 6
         // 272: aload 9
         // 274: invokespecial java/util/ArrayList.<init> ()V
         // 277: iload 3
         // 278: istore 4
         // 27a: iload 3
         // 27b: istore 5
         // 27d: iload 3
         // 27e: istore 6
         // 280: aload 0
         // 281: aload 9
         // 283: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Package.function_ Ljava/util/List;
         // 286: iload 3
         // 287: bipush 1
         // 288: ior
         // 289: istore 7
         // 28b: iload 7
         // 28d: istore 4
         // 28f: iload 7
         // 291: istore 5
         // 293: iload 7
         // 295: istore 6
         // 297: aload 0
         // 298: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Package.function_ Ljava/util/List;
         // 29b: aload 1
         // 29c: getstatic kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Function.PARSER Lkotlin/reflect/jvm/internal/impl/protobuf/Parser;
         // 29f: aload 2
         // 2a0: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readMessage (Lkotlin/reflect/jvm/internal/impl/protobuf/Parser;Lkotlin/reflect/jvm/internal/impl/protobuf/ExtensionRegistryLite;)Lkotlin/reflect/jvm/internal/impl/protobuf/MessageLite;
         // 2a3: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
         // 2a8: pop
         // 2a9: iload 7
         // 2ab: istore 3
         // 2ac: goto 024
         // 2af: bipush 1
         // 2b0: istore 8
         // 2b2: goto 024
         // 2b5: astore 1
         // 2b6: goto 2e3
         // 2b9: astore 2
         // 2ba: iload 5
         // 2bc: istore 4
         // 2be: new kotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException
         // 2c1: astore 1
         // 2c2: iload 5
         // 2c4: istore 4
         // 2c6: aload 1
         // 2c7: aload 2
         // 2c8: invokevirtual java/io/IOException.getMessage ()Ljava/lang/String;
         // 2cb: invokespecial kotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException.<init> (Ljava/lang/String;)V
         // 2ce: iload 5
         // 2d0: istore 4
         // 2d2: aload 1
         // 2d3: aload 0
         // 2d4: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException.setUnfinishedMessage (Lkotlin/reflect/jvm/internal/impl/protobuf/MessageLite;)Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;
         // 2d7: athrow
         // 2d8: astore 1
         // 2d9: iload 6
         // 2db: istore 4
         // 2dd: aload 1
         // 2de: aload 0
         // 2df: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException.setUnfinishedMessage (Lkotlin/reflect/jvm/internal/impl/protobuf/MessageLite;)Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;
         // 2e2: athrow
         // 2e3: iload 4
         // 2e5: bipush 1
         // 2e6: iand
         // 2e7: bipush 1
         // 2e8: if_icmpne 2f6
         // 2eb: aload 0
         // 2ec: aload 0
         // 2ed: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Package.function_ Ljava/util/List;
         // 2f0: invokestatic java/util/Collections.unmodifiableList (Ljava/util/List;)Ljava/util/List;
         // 2f3: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Package.function_ Ljava/util/List;
         // 2f6: iload 4
         // 2f8: bipush 2
         // 2f9: iand
         // 2fa: bipush 2
         // 2fb: if_icmpne 309
         // 2fe: aload 0
         // 2ff: aload 0
         // 300: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Package.property_ Ljava/util/List;
         // 303: invokestatic java/util/Collections.unmodifiableList (Ljava/util/List;)Ljava/util/List;
         // 306: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Package.property_ Ljava/util/List;
         // 309: iload 4
         // 30b: bipush 4
         // 30c: iand
         // 30d: bipush 4
         // 30e: if_icmpne 31c
         // 311: aload 0
         // 312: aload 0
         // 313: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Package.typeAlias_ Ljava/util/List;
         // 316: invokestatic java/util/Collections.unmodifiableList (Ljava/util/List;)Ljava/util/List;
         // 319: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Package.typeAlias_ Ljava/util/List;
         // 31c: aload 12
         // 31e: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream.flush ()V
         // 321: aload 0
         // 322: aload 11
         // 324: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/ByteString$Output.toByteString ()Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 327: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Package.unknownFields Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 32a: goto 339
         // 32d: astore 1
         // 32e: aload 0
         // 32f: aload 11
         // 331: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/ByteString$Output.toByteString ()Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 334: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Package.unknownFields Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 337: aload 1
         // 338: athrow
         // 339: aload 0
         // 33a: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Package.makeExtensionsImmutable ()V
         // 33d: aload 1
         // 33e: athrow
         // 33f: iload 3
         // 340: bipush 1
         // 341: iand
         // 342: bipush 1
         // 343: if_icmpne 351
         // 346: aload 0
         // 347: aload 0
         // 348: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Package.function_ Ljava/util/List;
         // 34b: invokestatic java/util/Collections.unmodifiableList (Ljava/util/List;)Ljava/util/List;
         // 34e: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Package.function_ Ljava/util/List;
         // 351: iload 3
         // 352: bipush 2
         // 353: iand
         // 354: bipush 2
         // 355: if_icmpne 363
         // 358: aload 0
         // 359: aload 0
         // 35a: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Package.property_ Ljava/util/List;
         // 35d: invokestatic java/util/Collections.unmodifiableList (Ljava/util/List;)Ljava/util/List;
         // 360: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Package.property_ Ljava/util/List;
         // 363: iload 3
         // 364: bipush 4
         // 365: iand
         // 366: bipush 4
         // 367: if_icmpne 375
         // 36a: aload 0
         // 36b: aload 0
         // 36c: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Package.typeAlias_ Ljava/util/List;
         // 36f: invokestatic java/util/Collections.unmodifiableList (Ljava/util/List;)Ljava/util/List;
         // 372: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Package.typeAlias_ Ljava/util/List;
         // 375: aload 12
         // 377: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream.flush ()V
         // 37a: aload 0
         // 37b: aload 11
         // 37d: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/ByteString$Output.toByteString ()Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 380: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Package.unknownFields Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 383: goto 392
         // 386: astore 1
         // 387: aload 0
         // 388: aload 11
         // 38a: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/ByteString$Output.toByteString ()Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 38d: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Package.unknownFields Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 390: aload 1
         // 391: athrow
         // 392: aload 0
         // 393: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Package.makeExtensionsImmutable ()V
         // 396: return
         // 397: astore 2
         // 398: goto 321
         // 39b: astore 1
         // 39c: goto 37a
      }

      private Package(GeneratedMessageLite.ExtendableBuilder<ProtoBuf.Package, ?> var1) {
         super(var1);
         this.unknownFields = var1.getUnknownFields();
      }

      private Package(boolean var1) {
         this.unknownFields = ByteString.EMPTY;
      }

      public static ProtoBuf.Package getDefaultInstance() {
         return defaultInstance;
      }

      private void initFields() {
         this.function_ = Collections.emptyList();
         this.property_ = Collections.emptyList();
         this.typeAlias_ = Collections.emptyList();
         this.typeTable_ = ProtoBuf.TypeTable.getDefaultInstance();
         this.versionRequirementTable_ = ProtoBuf.VersionRequirementTable.getDefaultInstance();
      }

      public static ProtoBuf.Package.Builder newBuilder() {
         return ProtoBuf.Package.Builder.create();
      }

      public static ProtoBuf.Package.Builder newBuilder(ProtoBuf.Package var0) {
         return newBuilder().mergeFrom(var0);
      }

      public static ProtoBuf.Package parseFrom(InputStream var0, ExtensionRegistryLite var1) throws IOException {
         return PARSER.parseFrom(var0, var1);
      }

      public ProtoBuf.Package getDefaultInstanceForType() {
         return defaultInstance;
      }

      public ProtoBuf.Function getFunction(int var1) {
         return this.function_.get(var1);
      }

      public int getFunctionCount() {
         return this.function_.size();
      }

      public List<ProtoBuf.Function> getFunctionList() {
         return this.function_;
      }

      @Override
      public Parser<ProtoBuf.Package> getParserForType() {
         return PARSER;
      }

      public ProtoBuf.Property getProperty(int var1) {
         return this.property_.get(var1);
      }

      public int getPropertyCount() {
         return this.property_.size();
      }

      public List<ProtoBuf.Property> getPropertyList() {
         return this.property_;
      }

      @Override
      public int getSerializedSize() {
         int var1 = this.memoizedSerializedSize;
         if (var1 != -1) {
            return var1;
         } else {
            byte var5 = 0;
            int var2 = 0;

            for (var1 = 0; var2 < this.function_.size(); var2++) {
               var1 += CodedOutputStream.computeMessageSize(3, this.function_.get(var2));
            }

            int var3 = 0;

            while (true) {
               int var4 = var5;
               var2 = var1;
               if (var3 >= this.property_.size()) {
                  while (var4 < this.typeAlias_.size()) {
                     var2 += CodedOutputStream.computeMessageSize(5, this.typeAlias_.get(var4));
                     var4++;
                  }

                  var1 = var2;
                  if ((this.bitField0_ & 1) == 1) {
                     var1 = var2 + CodedOutputStream.computeMessageSize(30, this.typeTable_);
                  }

                  var2 = var1;
                  if ((this.bitField0_ & 2) == 2) {
                     var2 = var1 + CodedOutputStream.computeMessageSize(32, this.versionRequirementTable_);
                  }

                  var1 = var2 + this.extensionsSerializedSize() + this.unknownFields.size();
                  this.memoizedSerializedSize = var1;
                  return var1;
               }

               var1 += CodedOutputStream.computeMessageSize(4, this.property_.get(var3));
               var3++;
            }
         }
      }

      public ProtoBuf.TypeAlias getTypeAlias(int var1) {
         return this.typeAlias_.get(var1);
      }

      public int getTypeAliasCount() {
         return this.typeAlias_.size();
      }

      public List<ProtoBuf.TypeAlias> getTypeAliasList() {
         return this.typeAlias_;
      }

      public ProtoBuf.TypeTable getTypeTable() {
         return this.typeTable_;
      }

      public ProtoBuf.VersionRequirementTable getVersionRequirementTable() {
         return this.versionRequirementTable_;
      }

      public boolean hasTypeTable() {
         int var1 = this.bitField0_;
         boolean var2 = true;
         if ((var1 & 1) != 1) {
            var2 = false;
         }

         return var2;
      }

      public boolean hasVersionRequirementTable() {
         boolean var1;
         if ((this.bitField0_ & 2) == 2) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      @Override
      public final boolean isInitialized() {
         byte var1 = this.memoizedIsInitialized;
         if (var1 == 1) {
            return true;
         } else if (var1 == 0) {
            return false;
         } else {
            for (int var2 = 0; var2 < this.getFunctionCount(); var2++) {
               if (!this.getFunction(var2).isInitialized()) {
                  this.memoizedIsInitialized = 0;
                  return false;
               }
            }

            for (int var3 = 0; var3 < this.getPropertyCount(); var3++) {
               if (!this.getProperty(var3).isInitialized()) {
                  this.memoizedIsInitialized = 0;
                  return false;
               }
            }

            for (int var4 = 0; var4 < this.getTypeAliasCount(); var4++) {
               if (!this.getTypeAlias(var4).isInitialized()) {
                  this.memoizedIsInitialized = 0;
                  return false;
               }
            }

            if (this.hasTypeTable() && !this.getTypeTable().isInitialized()) {
               this.memoizedIsInitialized = 0;
               return false;
            } else if (!this.extensionsAreInitialized()) {
               this.memoizedIsInitialized = 0;
               return false;
            } else {
               this.memoizedIsInitialized = 1;
               return true;
            }
         }
      }

      public ProtoBuf.Package.Builder newBuilderForType() {
         return newBuilder();
      }

      public ProtoBuf.Package.Builder toBuilder() {
         return newBuilder(this);
      }

      @Override
      public void writeTo(CodedOutputStream var1) throws IOException {
         this.getSerializedSize();
         GeneratedMessageLite.ExtendableMessage.ExtensionWriter var5 = this.newExtensionWriter();
         byte var4 = 0;

         for (int var2 = 0; var2 < this.function_.size(); var2++) {
            var1.writeMessage(3, this.function_.get(var2));
         }

         int var6 = 0;

         while (true) {
            int var3 = var4;
            if (var6 >= this.property_.size()) {
               while (var3 < this.typeAlias_.size()) {
                  var1.writeMessage(5, this.typeAlias_.get(var3));
                  var3++;
               }

               if ((this.bitField0_ & 1) == 1) {
                  var1.writeMessage(30, this.typeTable_);
               }

               if ((this.bitField0_ & 2) == 2) {
                  var1.writeMessage(32, this.versionRequirementTable_);
               }

               var5.writeUntil(200, var1);
               var1.writeRawBytes(this.unknownFields);
               return;
            }

            var1.writeMessage(4, this.property_.get(var6));
            var6++;
         }
      }

      public static final class Builder
         extends GeneratedMessageLite.ExtendableBuilder<ProtoBuf.Package, ProtoBuf.Package.Builder>
         implements ProtoBuf$PackageOrBuilder {
         private int bitField0_;
         private List<ProtoBuf.Function> function_ = Collections.emptyList();
         private List<ProtoBuf.Property> property_ = Collections.emptyList();
         private List<ProtoBuf.TypeAlias> typeAlias_ = Collections.emptyList();
         private ProtoBuf.TypeTable typeTable_ = ProtoBuf.TypeTable.getDefaultInstance();
         private ProtoBuf.VersionRequirementTable versionRequirementTable_ = ProtoBuf.VersionRequirementTable.getDefaultInstance();

         private Builder() {
            this.maybeForceBuilderInitialization();
         }

         private static ProtoBuf.Package.Builder create() {
            return new ProtoBuf.Package.Builder();
         }

         private void ensureFunctionIsMutable() {
            if ((this.bitField0_ & 1) != 1) {
               this.function_ = new ArrayList<>(this.function_);
               this.bitField0_ |= 1;
            }
         }

         private void ensurePropertyIsMutable() {
            if ((this.bitField0_ & 2) != 2) {
               this.property_ = new ArrayList<>(this.property_);
               this.bitField0_ |= 2;
            }
         }

         private void ensureTypeAliasIsMutable() {
            if ((this.bitField0_ & 4) != 4) {
               this.typeAlias_ = new ArrayList<>(this.typeAlias_);
               this.bitField0_ |= 4;
            }
         }

         private void maybeForceBuilderInitialization() {
         }

         public ProtoBuf.Package build() {
            ProtoBuf.Package var1 = this.buildPartial();
            if (var1.isInitialized()) {
               return var1;
            } else {
               throw newUninitializedMessageException(var1);
            }
         }

         public ProtoBuf.Package buildPartial() {
            ProtoBuf.Package var4 = new ProtoBuf.Package(this);
            int var3 = this.bitField0_;
            byte var1 = 1;
            if ((var3 & 1) == 1) {
               this.function_ = Collections.unmodifiableList(this.function_);
               this.bitField0_ &= -2;
            }

            var4.function_ = this.function_;
            if ((this.bitField0_ & 2) == 2) {
               this.property_ = Collections.unmodifiableList(this.property_);
               this.bitField0_ &= -3;
            }

            var4.property_ = this.property_;
            if ((this.bitField0_ & 4) == 4) {
               this.typeAlias_ = Collections.unmodifiableList(this.typeAlias_);
               this.bitField0_ &= -5;
            }

            var4.typeAlias_ = this.typeAlias_;
            if ((var3 & 8) != 8) {
               var1 = 0;
            }

            var4.typeTable_ = this.typeTable_;
            int var2 = var1;
            if ((var3 & 16) == 16) {
               var2 = var1 | 2;
            }

            var4.versionRequirementTable_ = this.versionRequirementTable_;
            var4.bitField0_ = var2;
            return var4;
         }

         public ProtoBuf.Package.Builder clone() {
            return create().mergeFrom(this.buildPartial());
         }

         public ProtoBuf.Package getDefaultInstanceForType() {
            return ProtoBuf.Package.getDefaultInstance();
         }

         public ProtoBuf.Function getFunction(int var1) {
            return this.function_.get(var1);
         }

         public int getFunctionCount() {
            return this.function_.size();
         }

         public ProtoBuf.Property getProperty(int var1) {
            return this.property_.get(var1);
         }

         public int getPropertyCount() {
            return this.property_.size();
         }

         public ProtoBuf.TypeAlias getTypeAlias(int var1) {
            return this.typeAlias_.get(var1);
         }

         public int getTypeAliasCount() {
            return this.typeAlias_.size();
         }

         public ProtoBuf.TypeTable getTypeTable() {
            return this.typeTable_;
         }

         public boolean hasTypeTable() {
            boolean var1;
            if ((this.bitField0_ & 8) == 8) {
               var1 = true;
            } else {
               var1 = false;
            }

            return var1;
         }

         @Override
         public final boolean isInitialized() {
            for (int var1 = 0; var1 < this.getFunctionCount(); var1++) {
               if (!this.getFunction(var1).isInitialized()) {
                  return false;
               }
            }

            for (int var2 = 0; var2 < this.getPropertyCount(); var2++) {
               if (!this.getProperty(var2).isInitialized()) {
                  return false;
               }
            }

            for (int var3 = 0; var3 < this.getTypeAliasCount(); var3++) {
               if (!this.getTypeAlias(var3).isInitialized()) {
                  return false;
               }
            }

            return this.hasTypeTable() && !this.getTypeTable().isInitialized() ? false : this.extensionsAreInitialized();
         }

         public ProtoBuf.Package.Builder mergeFrom(ProtoBuf.Package var1) {
            if (var1 == ProtoBuf.Package.getDefaultInstance()) {
               return this;
            } else {
               if (!var1.function_.isEmpty()) {
                  if (this.function_.isEmpty()) {
                     this.function_ = var1.function_;
                     this.bitField0_ &= -2;
                  } else {
                     this.ensureFunctionIsMutable();
                     this.function_.addAll(var1.function_);
                  }
               }

               if (!var1.property_.isEmpty()) {
                  if (this.property_.isEmpty()) {
                     this.property_ = var1.property_;
                     this.bitField0_ &= -3;
                  } else {
                     this.ensurePropertyIsMutable();
                     this.property_.addAll(var1.property_);
                  }
               }

               if (!var1.typeAlias_.isEmpty()) {
                  if (this.typeAlias_.isEmpty()) {
                     this.typeAlias_ = var1.typeAlias_;
                     this.bitField0_ &= -5;
                  } else {
                     this.ensureTypeAliasIsMutable();
                     this.typeAlias_.addAll(var1.typeAlias_);
                  }
               }

               if (var1.hasTypeTable()) {
                  this.mergeTypeTable(var1.getTypeTable());
               }

               if (var1.hasVersionRequirementTable()) {
                  this.mergeVersionRequirementTable(var1.getVersionRequirementTable());
               }

               this.mergeExtensionFields(var1);
               this.setUnknownFields(this.getUnknownFields().concat(var1.unknownFields));
               return this;
            }
         }

         public ProtoBuf.Package.Builder mergeFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws IOException {
            Object var3 = null;

            label75: {
               try {
                  var14 = ProtoBuf.Package.PARSER.parsePartialFrom(var1, var2);
                  break label75;
               } catch (InvalidProtocolBufferException var11) {
                  var15 = var11;
                  var13 = (ProtoBuf.Package)var11.getUnfinishedMessage();
               } finally {
                  ;
               }

               try {
                  throw var15;
               } finally {
                  if (var13 != null) {
                     this.mergeFrom(var13);
                  }

                  throw var15;
               }
            }

            if (var14 != null) {
               this.mergeFrom(var14);
            }

            return this;
         }

         public ProtoBuf.Package.Builder mergeTypeTable(ProtoBuf.TypeTable var1) {
            if ((this.bitField0_ & 8) == 8 && this.typeTable_ != ProtoBuf.TypeTable.getDefaultInstance()) {
               this.typeTable_ = ProtoBuf.TypeTable.newBuilder(this.typeTable_).mergeFrom(var1).buildPartial();
            } else {
               this.typeTable_ = var1;
            }

            this.bitField0_ |= 8;
            return this;
         }

         public ProtoBuf.Package.Builder mergeVersionRequirementTable(ProtoBuf.VersionRequirementTable var1) {
            if ((this.bitField0_ & 16) == 16 && this.versionRequirementTable_ != ProtoBuf.VersionRequirementTable.getDefaultInstance()) {
               this.versionRequirementTable_ = ProtoBuf.VersionRequirementTable.newBuilder(this.versionRequirementTable_).mergeFrom(var1).buildPartial();
            } else {
               this.versionRequirementTable_ = var1;
            }

            this.bitField0_ |= 16;
            return this;
         }
      }
   }

   public static final class PackageFragment
      extends GeneratedMessageLite.ExtendableMessage<ProtoBuf.PackageFragment>
      implements ProtoBuf$PackageFragmentOrBuilder {
      public static Parser<ProtoBuf.PackageFragment> PARSER = new AbstractParser<ProtoBuf.PackageFragment>() {
         public ProtoBuf.PackageFragment parsePartialFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws InvalidProtocolBufferException {
            return new ProtoBuf.PackageFragment(var1, var2);
         }
      };
      private static final ProtoBuf.PackageFragment defaultInstance;
      private int bitField0_;
      private List<ProtoBuf.Class> class__;
      private byte memoizedIsInitialized = -1;
      private int memoizedSerializedSize = -1;
      private ProtoBuf.Package package_;
      private ProtoBuf.QualifiedNameTable qualifiedNames_;
      private ProtoBuf.StringTable strings_;
      private final ByteString unknownFields;

      static {
         ProtoBuf.PackageFragment var0 = new ProtoBuf.PackageFragment(true);
         defaultInstance = var0;
         var0.initFields();
      }

      private PackageFragment(CodedInputStream param1, ExtensionRegistryLite param2) throws InvalidProtocolBufferException {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         // java.lang.RuntimeException: parsing failure!
         //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
         //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
         //
         // Bytecode:
         // 000: aload 0
         // 001: invokespecial kotlin/reflect/jvm/internal/impl/protobuf/GeneratedMessageLite$ExtendableMessage.<init> ()V
         // 004: aload 0
         // 005: bipush -1
         // 006: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$PackageFragment.memoizedIsInitialized B
         // 009: aload 0
         // 00a: bipush -1
         // 00b: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$PackageFragment.memoizedSerializedSize I
         // 00e: aload 0
         // 00f: invokespecial kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$PackageFragment.initFields ()V
         // 012: invokestatic kotlin/reflect/jvm/internal/impl/protobuf/ByteString.newOutput ()Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString$Output;
         // 015: astore 12
         // 017: aload 12
         // 019: bipush 1
         // 01a: invokestatic kotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream.newInstance (Ljava/io/OutputStream;I)Lkotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream;
         // 01d: astore 13
         // 01f: bipush 0
         // 020: istore 8
         // 022: bipush 0
         // 023: istore 3
         // 024: iload 8
         // 026: ifne 2e8
         // 029: iload 3
         // 02a: istore 5
         // 02c: iload 3
         // 02d: istore 7
         // 02f: iload 3
         // 030: istore 6
         // 032: aload 1
         // 033: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readTag ()I
         // 036: istore 4
         // 038: iload 4
         // 03a: ifeq 27c
         // 03d: aconst_null
         // 03e: astore 11
         // 040: aconst_null
         // 041: astore 9
         // 043: aconst_null
         // 044: astore 10
         // 046: iload 4
         // 048: bipush 10
         // 04a: if_icmpeq 1f4
         // 04d: iload 4
         // 04f: bipush 18
         // 051: if_icmpeq 168
         // 054: iload 4
         // 056: bipush 26
         // 058: if_icmpeq 0dc
         // 05b: iload 4
         // 05d: bipush 34
         // 05f: if_icmpeq 07b
         // 062: iload 3
         // 063: istore 5
         // 065: iload 3
         // 066: istore 7
         // 068: iload 3
         // 069: istore 6
         // 06b: aload 0
         // 06c: aload 1
         // 06d: aload 13
         // 06f: aload 2
         // 070: iload 4
         // 072: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$PackageFragment.parseUnknownField (Lkotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream;Lkotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream;Lkotlin/reflect/jvm/internal/impl/protobuf/ExtensionRegistryLite;I)Z
         // 075: ifne 024
         // 078: goto 27c
         // 07b: iload 3
         // 07c: istore 4
         // 07e: iload 3
         // 07f: bipush 8
         // 081: iand
         // 082: bipush 8
         // 084: if_icmpeq 0b8
         // 087: iload 3
         // 088: istore 5
         // 08a: iload 3
         // 08b: istore 7
         // 08d: iload 3
         // 08e: istore 6
         // 090: new java/util/ArrayList
         // 093: astore 9
         // 095: iload 3
         // 096: istore 5
         // 098: iload 3
         // 099: istore 7
         // 09b: iload 3
         // 09c: istore 6
         // 09e: aload 9
         // 0a0: invokespecial java/util/ArrayList.<init> ()V
         // 0a3: iload 3
         // 0a4: istore 5
         // 0a6: iload 3
         // 0a7: istore 7
         // 0a9: iload 3
         // 0aa: istore 6
         // 0ac: aload 0
         // 0ad: aload 9
         // 0af: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$PackageFragment.class__ Ljava/util/List;
         // 0b2: iload 3
         // 0b3: bipush 8
         // 0b5: ior
         // 0b6: istore 4
         // 0b8: iload 4
         // 0ba: istore 5
         // 0bc: iload 4
         // 0be: istore 7
         // 0c0: iload 4
         // 0c2: istore 6
         // 0c4: aload 0
         // 0c5: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$PackageFragment.class__ Ljava/util/List;
         // 0c8: aload 1
         // 0c9: getstatic kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.PARSER Lkotlin/reflect/jvm/internal/impl/protobuf/Parser;
         // 0cc: aload 2
         // 0cd: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readMessage (Lkotlin/reflect/jvm/internal/impl/protobuf/Parser;Lkotlin/reflect/jvm/internal/impl/protobuf/ExtensionRegistryLite;)Lkotlin/reflect/jvm/internal/impl/protobuf/MessageLite;
         // 0d0: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
         // 0d5: pop
         // 0d6: iload 4
         // 0d8: istore 3
         // 0d9: goto 024
         // 0dc: aload 10
         // 0de: astore 9
         // 0e0: iload 3
         // 0e1: istore 5
         // 0e3: iload 3
         // 0e4: istore 7
         // 0e6: iload 3
         // 0e7: istore 6
         // 0e9: aload 0
         // 0ea: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$PackageFragment.bitField0_ I
         // 0ed: bipush 4
         // 0ee: iand
         // 0ef: bipush 4
         // 0f0: if_icmpne 105
         // 0f3: iload 3
         // 0f4: istore 5
         // 0f6: iload 3
         // 0f7: istore 7
         // 0f9: iload 3
         // 0fa: istore 6
         // 0fc: aload 0
         // 0fd: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$PackageFragment.package_ Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Package;
         // 100: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Package.toBuilder ()Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Package$Builder;
         // 103: astore 9
         // 105: iload 3
         // 106: istore 5
         // 108: iload 3
         // 109: istore 7
         // 10b: iload 3
         // 10c: istore 6
         // 10e: aload 1
         // 10f: getstatic kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Package.PARSER Lkotlin/reflect/jvm/internal/impl/protobuf/Parser;
         // 112: aload 2
         // 113: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readMessage (Lkotlin/reflect/jvm/internal/impl/protobuf/Parser;Lkotlin/reflect/jvm/internal/impl/protobuf/ExtensionRegistryLite;)Lkotlin/reflect/jvm/internal/impl/protobuf/MessageLite;
         // 116: checkcast kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Package
         // 119: astore 10
         // 11b: iload 3
         // 11c: istore 5
         // 11e: iload 3
         // 11f: istore 7
         // 121: iload 3
         // 122: istore 6
         // 124: aload 0
         // 125: aload 10
         // 127: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$PackageFragment.package_ Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Package;
         // 12a: aload 9
         // 12c: ifnull 152
         // 12f: iload 3
         // 130: istore 5
         // 132: iload 3
         // 133: istore 7
         // 135: iload 3
         // 136: istore 6
         // 138: aload 9
         // 13a: aload 10
         // 13c: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Package$Builder.mergeFrom (Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Package;)Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Package$Builder;
         // 13f: pop
         // 140: iload 3
         // 141: istore 5
         // 143: iload 3
         // 144: istore 7
         // 146: iload 3
         // 147: istore 6
         // 149: aload 0
         // 14a: aload 9
         // 14c: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Package$Builder.buildPartial ()Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Package;
         // 14f: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$PackageFragment.package_ Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Package;
         // 152: iload 3
         // 153: istore 5
         // 155: iload 3
         // 156: istore 7
         // 158: iload 3
         // 159: istore 6
         // 15b: aload 0
         // 15c: aload 0
         // 15d: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$PackageFragment.bitField0_ I
         // 160: bipush 4
         // 161: ior
         // 162: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$PackageFragment.bitField0_ I
         // 165: goto 024
         // 168: aload 11
         // 16a: astore 9
         // 16c: iload 3
         // 16d: istore 5
         // 16f: iload 3
         // 170: istore 7
         // 172: iload 3
         // 173: istore 6
         // 175: aload 0
         // 176: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$PackageFragment.bitField0_ I
         // 179: bipush 2
         // 17a: iand
         // 17b: bipush 2
         // 17c: if_icmpne 191
         // 17f: iload 3
         // 180: istore 5
         // 182: iload 3
         // 183: istore 7
         // 185: iload 3
         // 186: istore 6
         // 188: aload 0
         // 189: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$PackageFragment.qualifiedNames_ Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$QualifiedNameTable;
         // 18c: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$QualifiedNameTable.toBuilder ()Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$QualifiedNameTable$Builder;
         // 18f: astore 9
         // 191: iload 3
         // 192: istore 5
         // 194: iload 3
         // 195: istore 7
         // 197: iload 3
         // 198: istore 6
         // 19a: aload 1
         // 19b: getstatic kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$QualifiedNameTable.PARSER Lkotlin/reflect/jvm/internal/impl/protobuf/Parser;
         // 19e: aload 2
         // 19f: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readMessage (Lkotlin/reflect/jvm/internal/impl/protobuf/Parser;Lkotlin/reflect/jvm/internal/impl/protobuf/ExtensionRegistryLite;)Lkotlin/reflect/jvm/internal/impl/protobuf/MessageLite;
         // 1a2: checkcast kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$QualifiedNameTable
         // 1a5: astore 10
         // 1a7: iload 3
         // 1a8: istore 5
         // 1aa: iload 3
         // 1ab: istore 7
         // 1ad: iload 3
         // 1ae: istore 6
         // 1b0: aload 0
         // 1b1: aload 10
         // 1b3: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$PackageFragment.qualifiedNames_ Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$QualifiedNameTable;
         // 1b6: aload 9
         // 1b8: ifnull 1de
         // 1bb: iload 3
         // 1bc: istore 5
         // 1be: iload 3
         // 1bf: istore 7
         // 1c1: iload 3
         // 1c2: istore 6
         // 1c4: aload 9
         // 1c6: aload 10
         // 1c8: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$QualifiedNameTable$Builder.mergeFrom (Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$QualifiedNameTable;)Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$QualifiedNameTable$Builder;
         // 1cb: pop
         // 1cc: iload 3
         // 1cd: istore 5
         // 1cf: iload 3
         // 1d0: istore 7
         // 1d2: iload 3
         // 1d3: istore 6
         // 1d5: aload 0
         // 1d6: aload 9
         // 1d8: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$QualifiedNameTable$Builder.buildPartial ()Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$QualifiedNameTable;
         // 1db: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$PackageFragment.qualifiedNames_ Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$QualifiedNameTable;
         // 1de: iload 3
         // 1df: istore 5
         // 1e1: iload 3
         // 1e2: istore 7
         // 1e4: iload 3
         // 1e5: istore 6
         // 1e7: aload 0
         // 1e8: aload 0
         // 1e9: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$PackageFragment.bitField0_ I
         // 1ec: bipush 2
         // 1ed: ior
         // 1ee: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$PackageFragment.bitField0_ I
         // 1f1: goto 024
         // 1f4: iload 3
         // 1f5: istore 5
         // 1f7: iload 3
         // 1f8: istore 7
         // 1fa: iload 3
         // 1fb: istore 6
         // 1fd: aload 0
         // 1fe: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$PackageFragment.bitField0_ I
         // 201: bipush 1
         // 202: iand
         // 203: bipush 1
         // 204: if_icmpne 219
         // 207: iload 3
         // 208: istore 5
         // 20a: iload 3
         // 20b: istore 7
         // 20d: iload 3
         // 20e: istore 6
         // 210: aload 0
         // 211: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$PackageFragment.strings_ Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$StringTable;
         // 214: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$StringTable.toBuilder ()Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$StringTable$Builder;
         // 217: astore 9
         // 219: iload 3
         // 21a: istore 5
         // 21c: iload 3
         // 21d: istore 7
         // 21f: iload 3
         // 220: istore 6
         // 222: aload 1
         // 223: getstatic kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$StringTable.PARSER Lkotlin/reflect/jvm/internal/impl/protobuf/Parser;
         // 226: aload 2
         // 227: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readMessage (Lkotlin/reflect/jvm/internal/impl/protobuf/Parser;Lkotlin/reflect/jvm/internal/impl/protobuf/ExtensionRegistryLite;)Lkotlin/reflect/jvm/internal/impl/protobuf/MessageLite;
         // 22a: checkcast kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$StringTable
         // 22d: astore 10
         // 22f: iload 3
         // 230: istore 5
         // 232: iload 3
         // 233: istore 7
         // 235: iload 3
         // 236: istore 6
         // 238: aload 0
         // 239: aload 10
         // 23b: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$PackageFragment.strings_ Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$StringTable;
         // 23e: aload 9
         // 240: ifnull 266
         // 243: iload 3
         // 244: istore 5
         // 246: iload 3
         // 247: istore 7
         // 249: iload 3
         // 24a: istore 6
         // 24c: aload 9
         // 24e: aload 10
         // 250: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$StringTable$Builder.mergeFrom (Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$StringTable;)Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$StringTable$Builder;
         // 253: pop
         // 254: iload 3
         // 255: istore 5
         // 257: iload 3
         // 258: istore 7
         // 25a: iload 3
         // 25b: istore 6
         // 25d: aload 0
         // 25e: aload 9
         // 260: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$StringTable$Builder.buildPartial ()Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$StringTable;
         // 263: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$PackageFragment.strings_ Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$StringTable;
         // 266: iload 3
         // 267: istore 5
         // 269: iload 3
         // 26a: istore 7
         // 26c: iload 3
         // 26d: istore 6
         // 26f: aload 0
         // 270: aload 0
         // 271: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$PackageFragment.bitField0_ I
         // 274: bipush 1
         // 275: ior
         // 276: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$PackageFragment.bitField0_ I
         // 279: goto 024
         // 27c: bipush 1
         // 27d: istore 8
         // 27f: goto 024
         // 282: astore 1
         // 283: goto 2b0
         // 286: astore 2
         // 287: iload 7
         // 289: istore 5
         // 28b: new kotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException
         // 28e: astore 1
         // 28f: iload 7
         // 291: istore 5
         // 293: aload 1
         // 294: aload 2
         // 295: invokevirtual java/io/IOException.getMessage ()Ljava/lang/String;
         // 298: invokespecial kotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException.<init> (Ljava/lang/String;)V
         // 29b: iload 7
         // 29d: istore 5
         // 29f: aload 1
         // 2a0: aload 0
         // 2a1: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException.setUnfinishedMessage (Lkotlin/reflect/jvm/internal/impl/protobuf/MessageLite;)Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;
         // 2a4: athrow
         // 2a5: astore 1
         // 2a6: iload 6
         // 2a8: istore 5
         // 2aa: aload 1
         // 2ab: aload 0
         // 2ac: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException.setUnfinishedMessage (Lkotlin/reflect/jvm/internal/impl/protobuf/MessageLite;)Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;
         // 2af: athrow
         // 2b0: iload 5
         // 2b2: bipush 8
         // 2b4: iand
         // 2b5: bipush 8
         // 2b7: if_icmpne 2c5
         // 2ba: aload 0
         // 2bb: aload 0
         // 2bc: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$PackageFragment.class__ Ljava/util/List;
         // 2bf: invokestatic java/util/Collections.unmodifiableList (Ljava/util/List;)Ljava/util/List;
         // 2c2: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$PackageFragment.class__ Ljava/util/List;
         // 2c5: aload 13
         // 2c7: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream.flush ()V
         // 2ca: aload 0
         // 2cb: aload 12
         // 2cd: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/ByteString$Output.toByteString ()Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 2d0: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$PackageFragment.unknownFields Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 2d3: goto 2e2
         // 2d6: astore 1
         // 2d7: aload 0
         // 2d8: aload 12
         // 2da: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/ByteString$Output.toByteString ()Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 2dd: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$PackageFragment.unknownFields Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 2e0: aload 1
         // 2e1: athrow
         // 2e2: aload 0
         // 2e3: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$PackageFragment.makeExtensionsImmutable ()V
         // 2e6: aload 1
         // 2e7: athrow
         // 2e8: iload 3
         // 2e9: bipush 8
         // 2eb: iand
         // 2ec: bipush 8
         // 2ee: if_icmpne 2fc
         // 2f1: aload 0
         // 2f2: aload 0
         // 2f3: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$PackageFragment.class__ Ljava/util/List;
         // 2f6: invokestatic java/util/Collections.unmodifiableList (Ljava/util/List;)Ljava/util/List;
         // 2f9: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$PackageFragment.class__ Ljava/util/List;
         // 2fc: aload 13
         // 2fe: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream.flush ()V
         // 301: aload 0
         // 302: aload 12
         // 304: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/ByteString$Output.toByteString ()Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 307: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$PackageFragment.unknownFields Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 30a: goto 319
         // 30d: astore 1
         // 30e: aload 0
         // 30f: aload 12
         // 311: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/ByteString$Output.toByteString ()Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 314: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$PackageFragment.unknownFields Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 317: aload 1
         // 318: athrow
         // 319: aload 0
         // 31a: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$PackageFragment.makeExtensionsImmutable ()V
         // 31d: return
         // 31e: astore 2
         // 31f: goto 2ca
         // 322: astore 1
         // 323: goto 301
      }

      private PackageFragment(GeneratedMessageLite.ExtendableBuilder<ProtoBuf.PackageFragment, ?> var1) {
         super(var1);
         this.unknownFields = var1.getUnknownFields();
      }

      private PackageFragment(boolean var1) {
         this.unknownFields = ByteString.EMPTY;
      }

      public static ProtoBuf.PackageFragment getDefaultInstance() {
         return defaultInstance;
      }

      private void initFields() {
         this.strings_ = ProtoBuf.StringTable.getDefaultInstance();
         this.qualifiedNames_ = ProtoBuf.QualifiedNameTable.getDefaultInstance();
         this.package_ = ProtoBuf.Package.getDefaultInstance();
         this.class__ = Collections.emptyList();
      }

      public static ProtoBuf.PackageFragment.Builder newBuilder() {
         return ProtoBuf.PackageFragment.Builder.create();
      }

      public static ProtoBuf.PackageFragment.Builder newBuilder(ProtoBuf.PackageFragment var0) {
         return newBuilder().mergeFrom(var0);
      }

      public static ProtoBuf.PackageFragment parseFrom(InputStream var0, ExtensionRegistryLite var1) throws IOException {
         return PARSER.parseFrom(var0, var1);
      }

      public ProtoBuf.Class getClass_(int var1) {
         return this.class__.get(var1);
      }

      public int getClass_Count() {
         return this.class__.size();
      }

      public List<ProtoBuf.Class> getClass_List() {
         return this.class__;
      }

      public ProtoBuf.PackageFragment getDefaultInstanceForType() {
         return defaultInstance;
      }

      public ProtoBuf.Package getPackage() {
         return this.package_;
      }

      @Override
      public Parser<ProtoBuf.PackageFragment> getParserForType() {
         return PARSER;
      }

      public ProtoBuf.QualifiedNameTable getQualifiedNames() {
         return this.qualifiedNames_;
      }

      @Override
      public int getSerializedSize() {
         int var1 = this.memoizedSerializedSize;
         if (var1 != -1) {
            return var1;
         } else {
            var1 = this.bitField0_;
            byte var4 = 0;
            int var2;
            if ((var1 & 1) == 1) {
               var2 = CodedOutputStream.computeMessageSize(1, this.strings_) + 0;
            } else {
               var2 = 0;
            }

            var1 = var2;
            if ((this.bitField0_ & 2) == 2) {
               var1 = var2 + CodedOutputStream.computeMessageSize(2, this.qualifiedNames_);
            }

            var2 = var1;
            int var3 = var4;
            if ((this.bitField0_ & 4) == 4) {
               var2 = var1 + CodedOutputStream.computeMessageSize(3, this.package_);
               var3 = var4;
            }

            while (var3 < this.class__.size()) {
               var2 += CodedOutputStream.computeMessageSize(4, this.class__.get(var3));
               var3++;
            }

            var1 = var2 + this.extensionsSerializedSize() + this.unknownFields.size();
            this.memoizedSerializedSize = var1;
            return var1;
         }
      }

      public ProtoBuf.StringTable getStrings() {
         return this.strings_;
      }

      public boolean hasPackage() {
         boolean var1;
         if ((this.bitField0_ & 4) == 4) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean hasQualifiedNames() {
         boolean var1;
         if ((this.bitField0_ & 2) == 2) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean hasStrings() {
         int var1 = this.bitField0_;
         boolean var2 = true;
         if ((var1 & 1) != 1) {
            var2 = false;
         }

         return var2;
      }

      @Override
      public final boolean isInitialized() {
         byte var1 = this.memoizedIsInitialized;
         if (var1 == 1) {
            return true;
         } else if (var1 == 0) {
            return false;
         } else if (this.hasQualifiedNames() && !this.getQualifiedNames().isInitialized()) {
            this.memoizedIsInitialized = 0;
            return false;
         } else if (this.hasPackage() && !this.getPackage().isInitialized()) {
            this.memoizedIsInitialized = 0;
            return false;
         } else {
            for (int var2 = 0; var2 < this.getClass_Count(); var2++) {
               if (!this.getClass_(var2).isInitialized()) {
                  this.memoizedIsInitialized = 0;
                  return false;
               }
            }

            if (!this.extensionsAreInitialized()) {
               this.memoizedIsInitialized = 0;
               return false;
            } else {
               this.memoizedIsInitialized = 1;
               return true;
            }
         }
      }

      public ProtoBuf.PackageFragment.Builder newBuilderForType() {
         return newBuilder();
      }

      public ProtoBuf.PackageFragment.Builder toBuilder() {
         return newBuilder(this);
      }

      @Override
      public void writeTo(CodedOutputStream var1) throws IOException {
         this.getSerializedSize();
         GeneratedMessageLite.ExtendableMessage.ExtensionWriter var3 = this.newExtensionWriter();
         if ((this.bitField0_ & 1) == 1) {
            var1.writeMessage(1, this.strings_);
         }

         if ((this.bitField0_ & 2) == 2) {
            var1.writeMessage(2, this.qualifiedNames_);
         }

         if ((this.bitField0_ & 4) == 4) {
            var1.writeMessage(3, this.package_);
         }

         for (int var2 = 0; var2 < this.class__.size(); var2++) {
            var1.writeMessage(4, this.class__.get(var2));
         }

         var3.writeUntil(200, var1);
         var1.writeRawBytes(this.unknownFields);
      }

      public static final class Builder
         extends GeneratedMessageLite.ExtendableBuilder<ProtoBuf.PackageFragment, ProtoBuf.PackageFragment.Builder>
         implements ProtoBuf$PackageFragmentOrBuilder {
         private int bitField0_;
         private List<ProtoBuf.Class> class__;
         private ProtoBuf.Package package_;
         private ProtoBuf.QualifiedNameTable qualifiedNames_;
         private ProtoBuf.StringTable strings_ = ProtoBuf.StringTable.getDefaultInstance();

         private Builder() {
            this.qualifiedNames_ = ProtoBuf.QualifiedNameTable.getDefaultInstance();
            this.package_ = ProtoBuf.Package.getDefaultInstance();
            this.class__ = Collections.emptyList();
            this.maybeForceBuilderInitialization();
         }

         private static ProtoBuf.PackageFragment.Builder create() {
            return new ProtoBuf.PackageFragment.Builder();
         }

         private void ensureClass_IsMutable() {
            if ((this.bitField0_ & 8) != 8) {
               this.class__ = new ArrayList<>(this.class__);
               this.bitField0_ |= 8;
            }
         }

         private void maybeForceBuilderInitialization() {
         }

         public ProtoBuf.PackageFragment build() {
            ProtoBuf.PackageFragment var1 = this.buildPartial();
            if (var1.isInitialized()) {
               return var1;
            } else {
               throw newUninitializedMessageException(var1);
            }
         }

         public ProtoBuf.PackageFragment buildPartial() {
            ProtoBuf.PackageFragment var4 = new ProtoBuf.PackageFragment(this);
            int var3 = this.bitField0_;
            int var2 = 1;
            if ((var3 & 1) != 1) {
               var2 = 0;
            }

            var4.strings_ = this.strings_;
            int var1 = var2;
            if ((var3 & 2) == 2) {
               var1 = var2 | 2;
            }

            var4.qualifiedNames_ = this.qualifiedNames_;
            var2 = var1;
            if ((var3 & 4) == 4) {
               var2 = var1 | 4;
            }

            var4.package_ = this.package_;
            if ((this.bitField0_ & 8) == 8) {
               this.class__ = Collections.unmodifiableList(this.class__);
               this.bitField0_ &= -9;
            }

            var4.class__ = this.class__;
            var4.bitField0_ = var2;
            return var4;
         }

         public ProtoBuf.PackageFragment.Builder clone() {
            return create().mergeFrom(this.buildPartial());
         }

         public ProtoBuf.Class getClass_(int var1) {
            return this.class__.get(var1);
         }

         public int getClass_Count() {
            return this.class__.size();
         }

         public ProtoBuf.PackageFragment getDefaultInstanceForType() {
            return ProtoBuf.PackageFragment.getDefaultInstance();
         }

         public ProtoBuf.Package getPackage() {
            return this.package_;
         }

         public ProtoBuf.QualifiedNameTable getQualifiedNames() {
            return this.qualifiedNames_;
         }

         public boolean hasPackage() {
            boolean var1;
            if ((this.bitField0_ & 4) == 4) {
               var1 = true;
            } else {
               var1 = false;
            }

            return var1;
         }

         public boolean hasQualifiedNames() {
            boolean var1;
            if ((this.bitField0_ & 2) == 2) {
               var1 = true;
            } else {
               var1 = false;
            }

            return var1;
         }

         @Override
         public final boolean isInitialized() {
            if (this.hasQualifiedNames() && !this.getQualifiedNames().isInitialized()) {
               return false;
            } else if (this.hasPackage() && !this.getPackage().isInitialized()) {
               return false;
            } else {
               for (int var1 = 0; var1 < this.getClass_Count(); var1++) {
                  if (!this.getClass_(var1).isInitialized()) {
                     return false;
                  }
               }

               return this.extensionsAreInitialized();
            }
         }

         public ProtoBuf.PackageFragment.Builder mergeFrom(ProtoBuf.PackageFragment var1) {
            if (var1 == ProtoBuf.PackageFragment.getDefaultInstance()) {
               return this;
            } else {
               if (var1.hasStrings()) {
                  this.mergeStrings(var1.getStrings());
               }

               if (var1.hasQualifiedNames()) {
                  this.mergeQualifiedNames(var1.getQualifiedNames());
               }

               if (var1.hasPackage()) {
                  this.mergePackage(var1.getPackage());
               }

               if (!var1.class__.isEmpty()) {
                  if (this.class__.isEmpty()) {
                     this.class__ = var1.class__;
                     this.bitField0_ &= -9;
                  } else {
                     this.ensureClass_IsMutable();
                     this.class__.addAll(var1.class__);
                  }
               }

               this.mergeExtensionFields(var1);
               this.setUnknownFields(this.getUnknownFields().concat(var1.unknownFields));
               return this;
            }
         }

         // $VF: Could not inline inconsistent finally blocks
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         public ProtoBuf.PackageFragment.Builder mergeFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws IOException {
            Object var4 = null;

            label75: {
               try {
                  var15 = ProtoBuf.PackageFragment.PARSER.parsePartialFrom(var1, var2);
                  break label75;
               } catch (InvalidProtocolBufferException var12) {
                  var14 = var12;
                  var16 = (ProtoBuf.PackageFragment)var12.getUnfinishedMessage();
               } finally {
                  ;
               }

               try {
                  throw var14;
               } catch (Throwable var11) {
                  if (var16 != null) {
                     this.mergeFrom(var16);
                  }

                  throw var11;
               }
            }

            if (var15 != null) {
               this.mergeFrom(var15);
            }

            return this;
         }

         public ProtoBuf.PackageFragment.Builder mergePackage(ProtoBuf.Package var1) {
            if ((this.bitField0_ & 4) == 4 && this.package_ != ProtoBuf.Package.getDefaultInstance()) {
               this.package_ = ProtoBuf.Package.newBuilder(this.package_).mergeFrom(var1).buildPartial();
            } else {
               this.package_ = var1;
            }

            this.bitField0_ |= 4;
            return this;
         }

         public ProtoBuf.PackageFragment.Builder mergeQualifiedNames(ProtoBuf.QualifiedNameTable var1) {
            if ((this.bitField0_ & 2) == 2 && this.qualifiedNames_ != ProtoBuf.QualifiedNameTable.getDefaultInstance()) {
               this.qualifiedNames_ = ProtoBuf.QualifiedNameTable.newBuilder(this.qualifiedNames_).mergeFrom(var1).buildPartial();
            } else {
               this.qualifiedNames_ = var1;
            }

            this.bitField0_ |= 2;
            return this;
         }

         public ProtoBuf.PackageFragment.Builder mergeStrings(ProtoBuf.StringTable var1) {
            if ((this.bitField0_ & 1) == 1 && this.strings_ != ProtoBuf.StringTable.getDefaultInstance()) {
               this.strings_ = ProtoBuf.StringTable.newBuilder(this.strings_).mergeFrom(var1).buildPartial();
            } else {
               this.strings_ = var1;
            }

            this.bitField0_ |= 1;
            return this;
         }
      }
   }

   public static final class Property extends GeneratedMessageLite.ExtendableMessage<ProtoBuf.Property> implements ProtoBuf$PropertyOrBuilder {
      public static Parser<ProtoBuf.Property> PARSER = new AbstractParser<ProtoBuf.Property>() {
         public ProtoBuf.Property parsePartialFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws InvalidProtocolBufferException {
            return new ProtoBuf.Property(var1, var2);
         }
      };
      private static final ProtoBuf.Property defaultInstance;
      private int bitField0_;
      private int flags_;
      private int getterFlags_;
      private byte memoizedIsInitialized = -1;
      private int memoizedSerializedSize = -1;
      private int name_;
      private int oldFlags_;
      private int receiverTypeId_;
      private ProtoBuf.Type receiverType_;
      private int returnTypeId_;
      private ProtoBuf.Type returnType_;
      private int setterFlags_;
      private ProtoBuf.ValueParameter setterValueParameter_;
      private List<ProtoBuf.TypeParameter> typeParameter_;
      private final ByteString unknownFields;
      private List<Integer> versionRequirement_;

      static {
         ProtoBuf.Property var0 = new ProtoBuf.Property(true);
         defaultInstance = var0;
         var0.initFields();
      }

      private Property(CodedInputStream param1, ExtensionRegistryLite param2) throws InvalidProtocolBufferException {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         // java.lang.RuntimeException: parsing failure!
         //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
         //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
         //
         // Bytecode:
         // 000: aload 0
         // 001: invokespecial kotlin/reflect/jvm/internal/impl/protobuf/GeneratedMessageLite$ExtendableMessage.<init> ()V
         // 004: aload 0
         // 005: bipush -1
         // 006: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Property.memoizedIsInitialized B
         // 009: aload 0
         // 00a: bipush -1
         // 00b: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Property.memoizedSerializedSize I
         // 00e: aload 0
         // 00f: invokespecial kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Property.initFields ()V
         // 012: invokestatic kotlin/reflect/jvm/internal/impl/protobuf/ByteString.newOutput ()Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString$Output;
         // 015: astore 14
         // 017: aload 14
         // 019: bipush 1
         // 01a: invokestatic kotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream.newInstance (Ljava/io/OutputStream;I)Lkotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream;
         // 01d: astore 15
         // 01f: bipush 0
         // 020: istore 8
         // 022: bipush 0
         // 023: istore 3
         // 024: iload 8
         // 026: ifne 597
         // 029: iload 3
         // 02a: istore 4
         // 02c: iload 3
         // 02d: istore 6
         // 02f: iload 3
         // 030: istore 5
         // 032: aload 1
         // 033: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readTag ()I
         // 036: istore 7
         // 038: aconst_null
         // 039: astore 11
         // 03b: aconst_null
         // 03c: astore 12
         // 03e: aconst_null
         // 03f: astore 13
         // 041: iload 7
         // 043: lookupswitch 121 14 0 1225 8 1186 16 1147 26 1004 34 907 42 768 50 622 56 581 64 540 72 500 80 460 88 421 248 322 250 145
         // 0bc: iload 3
         // 0bd: istore 4
         // 0bf: iload 3
         // 0c0: istore 6
         // 0c2: iload 3
         // 0c3: istore 5
         // 0c5: aload 0
         // 0c6: aload 1
         // 0c7: aload 15
         // 0c9: aload 2
         // 0ca: iload 7
         // 0cc: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Property.parseUnknownField (Lkotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream;Lkotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream;Lkotlin/reflect/jvm/internal/impl/protobuf/ExtensionRegistryLite;I)Z
         // 0cf: istore 10
         // 0d1: goto 512
         // 0d4: iload 3
         // 0d5: istore 4
         // 0d7: iload 3
         // 0d8: istore 6
         // 0da: iload 3
         // 0db: istore 5
         // 0dd: aload 1
         // 0de: aload 1
         // 0df: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readRawVarint32 ()I
         // 0e2: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.pushLimit (I)I
         // 0e5: istore 9
         // 0e7: iload 3
         // 0e8: istore 7
         // 0ea: iload 3
         // 0eb: sipush 2048
         // 0ee: iand
         // 0ef: sipush 2048
         // 0f2: if_icmpeq 13a
         // 0f5: iload 3
         // 0f6: istore 7
         // 0f8: iload 3
         // 0f9: istore 4
         // 0fb: iload 3
         // 0fc: istore 6
         // 0fe: iload 3
         // 0ff: istore 5
         // 101: aload 1
         // 102: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.getBytesUntilLimit ()I
         // 105: ifle 13a
         // 108: iload 3
         // 109: istore 4
         // 10b: iload 3
         // 10c: istore 6
         // 10e: iload 3
         // 10f: istore 5
         // 111: new java/util/ArrayList
         // 114: astore 11
         // 116: iload 3
         // 117: istore 4
         // 119: iload 3
         // 11a: istore 6
         // 11c: iload 3
         // 11d: istore 5
         // 11f: aload 11
         // 121: invokespecial java/util/ArrayList.<init> ()V
         // 124: iload 3
         // 125: istore 4
         // 127: iload 3
         // 128: istore 6
         // 12a: iload 3
         // 12b: istore 5
         // 12d: aload 0
         // 12e: aload 11
         // 130: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Property.versionRequirement_ Ljava/util/List;
         // 133: iload 3
         // 134: sipush 2048
         // 137: ior
         // 138: istore 7
         // 13a: iload 7
         // 13c: istore 4
         // 13e: iload 7
         // 140: istore 6
         // 142: iload 7
         // 144: istore 5
         // 146: aload 1
         // 147: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.getBytesUntilLimit ()I
         // 14a: ifle 16d
         // 14d: iload 7
         // 14f: istore 4
         // 151: iload 7
         // 153: istore 6
         // 155: iload 7
         // 157: istore 5
         // 159: aload 0
         // 15a: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Property.versionRequirement_ Ljava/util/List;
         // 15d: aload 1
         // 15e: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readInt32 ()I
         // 161: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
         // 164: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
         // 169: pop
         // 16a: goto 13a
         // 16d: iload 7
         // 16f: istore 4
         // 171: iload 7
         // 173: istore 6
         // 175: iload 7
         // 177: istore 5
         // 179: aload 1
         // 17a: iload 9
         // 17c: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.popLimit (I)V
         // 17f: iload 7
         // 181: istore 3
         // 182: goto 024
         // 185: iload 3
         // 186: istore 7
         // 188: iload 3
         // 189: sipush 2048
         // 18c: iand
         // 18d: sipush 2048
         // 190: if_icmpeq 1c5
         // 193: iload 3
         // 194: istore 4
         // 196: iload 3
         // 197: istore 6
         // 199: iload 3
         // 19a: istore 5
         // 19c: new java/util/ArrayList
         // 19f: astore 11
         // 1a1: iload 3
         // 1a2: istore 4
         // 1a4: iload 3
         // 1a5: istore 6
         // 1a7: iload 3
         // 1a8: istore 5
         // 1aa: aload 11
         // 1ac: invokespecial java/util/ArrayList.<init> ()V
         // 1af: iload 3
         // 1b0: istore 4
         // 1b2: iload 3
         // 1b3: istore 6
         // 1b5: iload 3
         // 1b6: istore 5
         // 1b8: aload 0
         // 1b9: aload 11
         // 1bb: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Property.versionRequirement_ Ljava/util/List;
         // 1be: iload 3
         // 1bf: sipush 2048
         // 1c2: ior
         // 1c3: istore 7
         // 1c5: iload 7
         // 1c7: istore 4
         // 1c9: iload 7
         // 1cb: istore 6
         // 1cd: iload 7
         // 1cf: istore 5
         // 1d1: aload 0
         // 1d2: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Property.versionRequirement_ Ljava/util/List;
         // 1d5: aload 1
         // 1d6: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readInt32 ()I
         // 1d9: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
         // 1dc: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
         // 1e1: pop
         // 1e2: iload 7
         // 1e4: istore 3
         // 1e5: goto 024
         // 1e8: iload 3
         // 1e9: istore 4
         // 1eb: iload 3
         // 1ec: istore 6
         // 1ee: iload 3
         // 1ef: istore 5
         // 1f1: aload 0
         // 1f2: aload 0
         // 1f3: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Property.bitField0_ I
         // 1f6: bipush 1
         // 1f7: ior
         // 1f8: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Property.bitField0_ I
         // 1fb: iload 3
         // 1fc: istore 4
         // 1fe: iload 3
         // 1ff: istore 6
         // 201: iload 3
         // 202: istore 5
         // 204: aload 0
         // 205: aload 1
         // 206: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readInt32 ()I
         // 209: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Property.flags_ I
         // 20c: goto 024
         // 20f: iload 3
         // 210: istore 4
         // 212: iload 3
         // 213: istore 6
         // 215: iload 3
         // 216: istore 5
         // 218: aload 0
         // 219: aload 0
         // 21a: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Property.bitField0_ I
         // 21d: bipush 64
         // 21f: ior
         // 220: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Property.bitField0_ I
         // 223: iload 3
         // 224: istore 4
         // 226: iload 3
         // 227: istore 6
         // 229: iload 3
         // 22a: istore 5
         // 22c: aload 0
         // 22d: aload 1
         // 22e: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readInt32 ()I
         // 231: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Property.receiverTypeId_ I
         // 234: goto 024
         // 237: iload 3
         // 238: istore 4
         // 23a: iload 3
         // 23b: istore 6
         // 23d: iload 3
         // 23e: istore 5
         // 240: aload 0
         // 241: aload 0
         // 242: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Property.bitField0_ I
         // 245: bipush 16
         // 247: ior
         // 248: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Property.bitField0_ I
         // 24b: iload 3
         // 24c: istore 4
         // 24e: iload 3
         // 24f: istore 6
         // 251: iload 3
         // 252: istore 5
         // 254: aload 0
         // 255: aload 1
         // 256: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readInt32 ()I
         // 259: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Property.returnTypeId_ I
         // 25c: goto 024
         // 25f: iload 3
         // 260: istore 4
         // 262: iload 3
         // 263: istore 6
         // 265: iload 3
         // 266: istore 5
         // 268: aload 0
         // 269: aload 0
         // 26a: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Property.bitField0_ I
         // 26d: sipush 512
         // 270: ior
         // 271: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Property.bitField0_ I
         // 274: iload 3
         // 275: istore 4
         // 277: iload 3
         // 278: istore 6
         // 27a: iload 3
         // 27b: istore 5
         // 27d: aload 0
         // 27e: aload 1
         // 27f: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readInt32 ()I
         // 282: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Property.setterFlags_ I
         // 285: goto 024
         // 288: iload 3
         // 289: istore 4
         // 28b: iload 3
         // 28c: istore 6
         // 28e: iload 3
         // 28f: istore 5
         // 291: aload 0
         // 292: aload 0
         // 293: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Property.bitField0_ I
         // 296: sipush 256
         // 299: ior
         // 29a: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Property.bitField0_ I
         // 29d: iload 3
         // 29e: istore 4
         // 2a0: iload 3
         // 2a1: istore 6
         // 2a3: iload 3
         // 2a4: istore 5
         // 2a6: aload 0
         // 2a7: aload 1
         // 2a8: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readInt32 ()I
         // 2ab: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Property.getterFlags_ I
         // 2ae: goto 024
         // 2b1: aload 13
         // 2b3: astore 11
         // 2b5: iload 3
         // 2b6: istore 4
         // 2b8: iload 3
         // 2b9: istore 6
         // 2bb: iload 3
         // 2bc: istore 5
         // 2be: aload 0
         // 2bf: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Property.bitField0_ I
         // 2c2: sipush 128
         // 2c5: iand
         // 2c6: sipush 128
         // 2c9: if_icmpne 2de
         // 2cc: iload 3
         // 2cd: istore 4
         // 2cf: iload 3
         // 2d0: istore 6
         // 2d2: iload 3
         // 2d3: istore 5
         // 2d5: aload 0
         // 2d6: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Property.setterValueParameter_ Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$ValueParameter;
         // 2d9: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$ValueParameter.toBuilder ()Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$ValueParameter$Builder;
         // 2dc: astore 11
         // 2de: iload 3
         // 2df: istore 4
         // 2e1: iload 3
         // 2e2: istore 6
         // 2e4: iload 3
         // 2e5: istore 5
         // 2e7: aload 1
         // 2e8: getstatic kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$ValueParameter.PARSER Lkotlin/reflect/jvm/internal/impl/protobuf/Parser;
         // 2eb: aload 2
         // 2ec: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readMessage (Lkotlin/reflect/jvm/internal/impl/protobuf/Parser;Lkotlin/reflect/jvm/internal/impl/protobuf/ExtensionRegistryLite;)Lkotlin/reflect/jvm/internal/impl/protobuf/MessageLite;
         // 2ef: checkcast kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$ValueParameter
         // 2f2: astore 12
         // 2f4: iload 3
         // 2f5: istore 4
         // 2f7: iload 3
         // 2f8: istore 6
         // 2fa: iload 3
         // 2fb: istore 5
         // 2fd: aload 0
         // 2fe: aload 12
         // 300: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Property.setterValueParameter_ Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$ValueParameter;
         // 303: aload 11
         // 305: ifnull 32b
         // 308: iload 3
         // 309: istore 4
         // 30b: iload 3
         // 30c: istore 6
         // 30e: iload 3
         // 30f: istore 5
         // 311: aload 11
         // 313: aload 12
         // 315: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$ValueParameter$Builder.mergeFrom (Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$ValueParameter;)Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$ValueParameter$Builder;
         // 318: pop
         // 319: iload 3
         // 31a: istore 4
         // 31c: iload 3
         // 31d: istore 6
         // 31f: iload 3
         // 320: istore 5
         // 322: aload 0
         // 323: aload 11
         // 325: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$ValueParameter$Builder.buildPartial ()Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$ValueParameter;
         // 328: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Property.setterValueParameter_ Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$ValueParameter;
         // 32b: iload 3
         // 32c: istore 4
         // 32e: iload 3
         // 32f: istore 6
         // 331: iload 3
         // 332: istore 5
         // 334: aload 0
         // 335: aload 0
         // 336: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Property.bitField0_ I
         // 339: sipush 128
         // 33c: ior
         // 33d: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Property.bitField0_ I
         // 340: goto 024
         // 343: iload 3
         // 344: istore 4
         // 346: iload 3
         // 347: istore 6
         // 349: iload 3
         // 34a: istore 5
         // 34c: aload 0
         // 34d: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Property.bitField0_ I
         // 350: bipush 32
         // 352: iand
         // 353: bipush 32
         // 355: if_icmpne 36a
         // 358: iload 3
         // 359: istore 4
         // 35b: iload 3
         // 35c: istore 6
         // 35e: iload 3
         // 35f: istore 5
         // 361: aload 0
         // 362: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Property.receiverType_ Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;
         // 365: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type.toBuilder ()Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type$Builder;
         // 368: astore 11
         // 36a: iload 3
         // 36b: istore 4
         // 36d: iload 3
         // 36e: istore 6
         // 370: iload 3
         // 371: istore 5
         // 373: aload 1
         // 374: getstatic kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type.PARSER Lkotlin/reflect/jvm/internal/impl/protobuf/Parser;
         // 377: aload 2
         // 378: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readMessage (Lkotlin/reflect/jvm/internal/impl/protobuf/Parser;Lkotlin/reflect/jvm/internal/impl/protobuf/ExtensionRegistryLite;)Lkotlin/reflect/jvm/internal/impl/protobuf/MessageLite;
         // 37b: checkcast kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type
         // 37e: astore 12
         // 380: iload 3
         // 381: istore 4
         // 383: iload 3
         // 384: istore 6
         // 386: iload 3
         // 387: istore 5
         // 389: aload 0
         // 38a: aload 12
         // 38c: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Property.receiverType_ Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;
         // 38f: aload 11
         // 391: ifnull 3b7
         // 394: iload 3
         // 395: istore 4
         // 397: iload 3
         // 398: istore 6
         // 39a: iload 3
         // 39b: istore 5
         // 39d: aload 11
         // 39f: aload 12
         // 3a1: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type$Builder.mergeFrom (Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;)Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type$Builder;
         // 3a4: pop
         // 3a5: iload 3
         // 3a6: istore 4
         // 3a8: iload 3
         // 3a9: istore 6
         // 3ab: iload 3
         // 3ac: istore 5
         // 3ae: aload 0
         // 3af: aload 11
         // 3b1: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type$Builder.buildPartial ()Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;
         // 3b4: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Property.receiverType_ Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;
         // 3b7: iload 3
         // 3b8: istore 4
         // 3ba: iload 3
         // 3bb: istore 6
         // 3bd: iload 3
         // 3be: istore 5
         // 3c0: aload 0
         // 3c1: aload 0
         // 3c2: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Property.bitField0_ I
         // 3c5: bipush 32
         // 3c7: ior
         // 3c8: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Property.bitField0_ I
         // 3cb: goto 024
         // 3ce: iload 3
         // 3cf: istore 7
         // 3d1: iload 3
         // 3d2: bipush 32
         // 3d4: iand
         // 3d5: bipush 32
         // 3d7: if_icmpeq 40b
         // 3da: iload 3
         // 3db: istore 4
         // 3dd: iload 3
         // 3de: istore 6
         // 3e0: iload 3
         // 3e1: istore 5
         // 3e3: new java/util/ArrayList
         // 3e6: astore 11
         // 3e8: iload 3
         // 3e9: istore 4
         // 3eb: iload 3
         // 3ec: istore 6
         // 3ee: iload 3
         // 3ef: istore 5
         // 3f1: aload 11
         // 3f3: invokespecial java/util/ArrayList.<init> ()V
         // 3f6: iload 3
         // 3f7: istore 4
         // 3f9: iload 3
         // 3fa: istore 6
         // 3fc: iload 3
         // 3fd: istore 5
         // 3ff: aload 0
         // 400: aload 11
         // 402: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Property.typeParameter_ Ljava/util/List;
         // 405: iload 3
         // 406: bipush 32
         // 408: ior
         // 409: istore 7
         // 40b: iload 7
         // 40d: istore 4
         // 40f: iload 7
         // 411: istore 6
         // 413: iload 7
         // 415: istore 5
         // 417: aload 0
         // 418: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Property.typeParameter_ Ljava/util/List;
         // 41b: aload 1
         // 41c: getstatic kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeParameter.PARSER Lkotlin/reflect/jvm/internal/impl/protobuf/Parser;
         // 41f: aload 2
         // 420: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readMessage (Lkotlin/reflect/jvm/internal/impl/protobuf/Parser;Lkotlin/reflect/jvm/internal/impl/protobuf/ExtensionRegistryLite;)Lkotlin/reflect/jvm/internal/impl/protobuf/MessageLite;
         // 423: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
         // 428: pop
         // 429: iload 7
         // 42b: istore 3
         // 42c: goto 024
         // 42f: aload 12
         // 431: astore 11
         // 433: iload 3
         // 434: istore 4
         // 436: iload 3
         // 437: istore 6
         // 439: iload 3
         // 43a: istore 5
         // 43c: aload 0
         // 43d: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Property.bitField0_ I
         // 440: bipush 8
         // 442: iand
         // 443: bipush 8
         // 445: if_icmpne 45a
         // 448: iload 3
         // 449: istore 4
         // 44b: iload 3
         // 44c: istore 6
         // 44e: iload 3
         // 44f: istore 5
         // 451: aload 0
         // 452: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Property.returnType_ Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;
         // 455: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type.toBuilder ()Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type$Builder;
         // 458: astore 11
         // 45a: iload 3
         // 45b: istore 4
         // 45d: iload 3
         // 45e: istore 6
         // 460: iload 3
         // 461: istore 5
         // 463: aload 1
         // 464: getstatic kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type.PARSER Lkotlin/reflect/jvm/internal/impl/protobuf/Parser;
         // 467: aload 2
         // 468: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readMessage (Lkotlin/reflect/jvm/internal/impl/protobuf/Parser;Lkotlin/reflect/jvm/internal/impl/protobuf/ExtensionRegistryLite;)Lkotlin/reflect/jvm/internal/impl/protobuf/MessageLite;
         // 46b: checkcast kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type
         // 46e: astore 12
         // 470: iload 3
         // 471: istore 4
         // 473: iload 3
         // 474: istore 6
         // 476: iload 3
         // 477: istore 5
         // 479: aload 0
         // 47a: aload 12
         // 47c: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Property.returnType_ Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;
         // 47f: aload 11
         // 481: ifnull 4a7
         // 484: iload 3
         // 485: istore 4
         // 487: iload 3
         // 488: istore 6
         // 48a: iload 3
         // 48b: istore 5
         // 48d: aload 11
         // 48f: aload 12
         // 491: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type$Builder.mergeFrom (Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;)Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type$Builder;
         // 494: pop
         // 495: iload 3
         // 496: istore 4
         // 498: iload 3
         // 499: istore 6
         // 49b: iload 3
         // 49c: istore 5
         // 49e: aload 0
         // 49f: aload 11
         // 4a1: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type$Builder.buildPartial ()Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;
         // 4a4: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Property.returnType_ Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;
         // 4a7: iload 3
         // 4a8: istore 4
         // 4aa: iload 3
         // 4ab: istore 6
         // 4ad: iload 3
         // 4ae: istore 5
         // 4b0: aload 0
         // 4b1: aload 0
         // 4b2: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Property.bitField0_ I
         // 4b5: bipush 8
         // 4b7: ior
         // 4b8: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Property.bitField0_ I
         // 4bb: goto 024
         // 4be: iload 3
         // 4bf: istore 4
         // 4c1: iload 3
         // 4c2: istore 6
         // 4c4: iload 3
         // 4c5: istore 5
         // 4c7: aload 0
         // 4c8: aload 0
         // 4c9: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Property.bitField0_ I
         // 4cc: bipush 4
         // 4cd: ior
         // 4ce: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Property.bitField0_ I
         // 4d1: iload 3
         // 4d2: istore 4
         // 4d4: iload 3
         // 4d5: istore 6
         // 4d7: iload 3
         // 4d8: istore 5
         // 4da: aload 0
         // 4db: aload 1
         // 4dc: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readInt32 ()I
         // 4df: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Property.name_ I
         // 4e2: goto 024
         // 4e5: iload 3
         // 4e6: istore 4
         // 4e8: iload 3
         // 4e9: istore 6
         // 4eb: iload 3
         // 4ec: istore 5
         // 4ee: aload 0
         // 4ef: aload 0
         // 4f0: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Property.bitField0_ I
         // 4f3: bipush 2
         // 4f4: ior
         // 4f5: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Property.bitField0_ I
         // 4f8: iload 3
         // 4f9: istore 4
         // 4fb: iload 3
         // 4fc: istore 6
         // 4fe: iload 3
         // 4ff: istore 5
         // 501: aload 0
         // 502: aload 1
         // 503: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readInt32 ()I
         // 506: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Property.oldFlags_ I
         // 509: goto 024
         // 50c: bipush 1
         // 50d: istore 8
         // 50f: goto 024
         // 512: iload 10
         // 514: ifne 024
         // 517: goto 50c
         // 51a: astore 1
         // 51b: goto 548
         // 51e: astore 2
         // 51f: iload 6
         // 521: istore 4
         // 523: new kotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException
         // 526: astore 1
         // 527: iload 6
         // 529: istore 4
         // 52b: aload 1
         // 52c: aload 2
         // 52d: invokevirtual java/io/IOException.getMessage ()Ljava/lang/String;
         // 530: invokespecial kotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException.<init> (Ljava/lang/String;)V
         // 533: iload 6
         // 535: istore 4
         // 537: aload 1
         // 538: aload 0
         // 539: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException.setUnfinishedMessage (Lkotlin/reflect/jvm/internal/impl/protobuf/MessageLite;)Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;
         // 53c: athrow
         // 53d: astore 1
         // 53e: iload 5
         // 540: istore 4
         // 542: aload 1
         // 543: aload 0
         // 544: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException.setUnfinishedMessage (Lkotlin/reflect/jvm/internal/impl/protobuf/MessageLite;)Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;
         // 547: athrow
         // 548: iload 4
         // 54a: bipush 32
         // 54c: iand
         // 54d: bipush 32
         // 54f: if_icmpne 55d
         // 552: aload 0
         // 553: aload 0
         // 554: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Property.typeParameter_ Ljava/util/List;
         // 557: invokestatic java/util/Collections.unmodifiableList (Ljava/util/List;)Ljava/util/List;
         // 55a: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Property.typeParameter_ Ljava/util/List;
         // 55d: iload 4
         // 55f: sipush 2048
         // 562: iand
         // 563: sipush 2048
         // 566: if_icmpne 574
         // 569: aload 0
         // 56a: aload 0
         // 56b: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Property.versionRequirement_ Ljava/util/List;
         // 56e: invokestatic java/util/Collections.unmodifiableList (Ljava/util/List;)Ljava/util/List;
         // 571: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Property.versionRequirement_ Ljava/util/List;
         // 574: aload 15
         // 576: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream.flush ()V
         // 579: aload 0
         // 57a: aload 14
         // 57c: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/ByteString$Output.toByteString ()Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 57f: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Property.unknownFields Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 582: goto 591
         // 585: astore 1
         // 586: aload 0
         // 587: aload 14
         // 589: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/ByteString$Output.toByteString ()Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 58c: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Property.unknownFields Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 58f: aload 1
         // 590: athrow
         // 591: aload 0
         // 592: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Property.makeExtensionsImmutable ()V
         // 595: aload 1
         // 596: athrow
         // 597: iload 3
         // 598: bipush 32
         // 59a: iand
         // 59b: bipush 32
         // 59d: if_icmpne 5ab
         // 5a0: aload 0
         // 5a1: aload 0
         // 5a2: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Property.typeParameter_ Ljava/util/List;
         // 5a5: invokestatic java/util/Collections.unmodifiableList (Ljava/util/List;)Ljava/util/List;
         // 5a8: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Property.typeParameter_ Ljava/util/List;
         // 5ab: iload 3
         // 5ac: sipush 2048
         // 5af: iand
         // 5b0: sipush 2048
         // 5b3: if_icmpne 5c1
         // 5b6: aload 0
         // 5b7: aload 0
         // 5b8: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Property.versionRequirement_ Ljava/util/List;
         // 5bb: invokestatic java/util/Collections.unmodifiableList (Ljava/util/List;)Ljava/util/List;
         // 5be: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Property.versionRequirement_ Ljava/util/List;
         // 5c1: aload 15
         // 5c3: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream.flush ()V
         // 5c6: aload 0
         // 5c7: aload 14
         // 5c9: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/ByteString$Output.toByteString ()Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 5cc: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Property.unknownFields Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 5cf: goto 5de
         // 5d2: astore 1
         // 5d3: aload 0
         // 5d4: aload 14
         // 5d6: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/ByteString$Output.toByteString ()Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 5d9: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Property.unknownFields Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 5dc: aload 1
         // 5dd: athrow
         // 5de: aload 0
         // 5df: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Property.makeExtensionsImmutable ()V
         // 5e2: return
         // 5e3: astore 2
         // 5e4: goto 579
         // 5e7: astore 1
         // 5e8: goto 5c6
      }

      private Property(GeneratedMessageLite.ExtendableBuilder<ProtoBuf.Property, ?> var1) {
         super(var1);
         this.unknownFields = var1.getUnknownFields();
      }

      private Property(boolean var1) {
         this.unknownFields = ByteString.EMPTY;
      }

      public static ProtoBuf.Property getDefaultInstance() {
         return defaultInstance;
      }

      private void initFields() {
         this.flags_ = 518;
         this.oldFlags_ = 2054;
         this.name_ = 0;
         this.returnType_ = ProtoBuf.Type.getDefaultInstance();
         this.returnTypeId_ = 0;
         this.typeParameter_ = Collections.emptyList();
         this.receiverType_ = ProtoBuf.Type.getDefaultInstance();
         this.receiverTypeId_ = 0;
         this.setterValueParameter_ = ProtoBuf.ValueParameter.getDefaultInstance();
         this.getterFlags_ = 0;
         this.setterFlags_ = 0;
         this.versionRequirement_ = Collections.emptyList();
      }

      public static ProtoBuf.Property.Builder newBuilder() {
         return ProtoBuf.Property.Builder.create();
      }

      public static ProtoBuf.Property.Builder newBuilder(ProtoBuf.Property var0) {
         return newBuilder().mergeFrom(var0);
      }

      public ProtoBuf.Property getDefaultInstanceForType() {
         return defaultInstance;
      }

      public int getFlags() {
         return this.flags_;
      }

      public int getGetterFlags() {
         return this.getterFlags_;
      }

      public int getName() {
         return this.name_;
      }

      public int getOldFlags() {
         return this.oldFlags_;
      }

      @Override
      public Parser<ProtoBuf.Property> getParserForType() {
         return PARSER;
      }

      public ProtoBuf.Type getReceiverType() {
         return this.receiverType_;
      }

      public int getReceiverTypeId() {
         return this.receiverTypeId_;
      }

      public ProtoBuf.Type getReturnType() {
         return this.returnType_;
      }

      public int getReturnTypeId() {
         return this.returnTypeId_;
      }

      @Override
      public int getSerializedSize() {
         int var1 = this.memoizedSerializedSize;
         if (var1 != -1) {
            return var1;
         } else {
            var1 = this.bitField0_;
            byte var4 = 0;
            if ((var1 & 2) == 2) {
               var1 = CodedOutputStream.computeInt32Size(1, this.oldFlags_) + 0;
            } else {
               var1 = 0;
            }

            int var2 = var1;
            if ((this.bitField0_ & 4) == 4) {
               var2 = var1 + CodedOutputStream.computeInt32Size(2, this.name_);
            }

            var1 = var2;
            if ((this.bitField0_ & 8) == 8) {
               var1 = var2 + CodedOutputStream.computeMessageSize(3, this.returnType_);
            }

            for (int var12 = 0; var12 < this.typeParameter_.size(); var12++) {
               var1 += CodedOutputStream.computeMessageSize(4, this.typeParameter_.get(var12));
            }

            var2 = var1;
            if ((this.bitField0_ & 32) == 32) {
               var2 = var1 + CodedOutputStream.computeMessageSize(5, this.receiverType_);
            }

            int var3 = var2;
            if ((this.bitField0_ & 128) == 128) {
               var3 = var2 + CodedOutputStream.computeMessageSize(6, this.setterValueParameter_);
            }

            var1 = var3;
            if ((this.bitField0_ & 256) == 256) {
               var1 = var3 + CodedOutputStream.computeInt32Size(7, this.getterFlags_);
            }

            var2 = var1;
            if ((this.bitField0_ & 512) == 512) {
               var2 = var1 + CodedOutputStream.computeInt32Size(8, this.setterFlags_);
            }

            var1 = var2;
            if ((this.bitField0_ & 16) == 16) {
               var1 = var2 + CodedOutputStream.computeInt32Size(9, this.returnTypeId_);
            }

            var2 = var1;
            if ((this.bitField0_ & 64) == 64) {
               var2 = var1 + CodedOutputStream.computeInt32Size(10, this.receiverTypeId_);
            }

            var1 = var2;
            if ((this.bitField0_ & 1) == 1) {
               var1 = var2 + CodedOutputStream.computeInt32Size(11, this.flags_);
            }

            var2 = 0;

            for (int var17 = var4; var17 < this.versionRequirement_.size(); var17++) {
               var2 += CodedOutputStream.computeInt32SizeNoTag(this.versionRequirement_.get(var17));
            }

            var1 = var1 + var2 + this.getVersionRequirementList().size() * 2 + this.extensionsSerializedSize() + this.unknownFields.size();
            this.memoizedSerializedSize = var1;
            return var1;
         }
      }

      public int getSetterFlags() {
         return this.setterFlags_;
      }

      public ProtoBuf.ValueParameter getSetterValueParameter() {
         return this.setterValueParameter_;
      }

      public ProtoBuf.TypeParameter getTypeParameter(int var1) {
         return this.typeParameter_.get(var1);
      }

      public int getTypeParameterCount() {
         return this.typeParameter_.size();
      }

      public List<ProtoBuf.TypeParameter> getTypeParameterList() {
         return this.typeParameter_;
      }

      public List<Integer> getVersionRequirementList() {
         return this.versionRequirement_;
      }

      public boolean hasFlags() {
         int var1 = this.bitField0_;
         boolean var2 = true;
         if ((var1 & 1) != 1) {
            var2 = false;
         }

         return var2;
      }

      public boolean hasGetterFlags() {
         boolean var1;
         if ((this.bitField0_ & 256) == 256) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean hasName() {
         boolean var1;
         if ((this.bitField0_ & 4) == 4) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean hasOldFlags() {
         boolean var1;
         if ((this.bitField0_ & 2) == 2) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean hasReceiverType() {
         boolean var1;
         if ((this.bitField0_ & 32) == 32) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean hasReceiverTypeId() {
         boolean var1;
         if ((this.bitField0_ & 64) == 64) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean hasReturnType() {
         boolean var1;
         if ((this.bitField0_ & 8) == 8) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean hasReturnTypeId() {
         boolean var1;
         if ((this.bitField0_ & 16) == 16) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean hasSetterFlags() {
         boolean var1;
         if ((this.bitField0_ & 512) == 512) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean hasSetterValueParameter() {
         boolean var1;
         if ((this.bitField0_ & 128) == 128) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      @Override
      public final boolean isInitialized() {
         byte var1 = this.memoizedIsInitialized;
         if (var1 == 1) {
            return true;
         } else if (var1 == 0) {
            return false;
         } else if (!this.hasName()) {
            this.memoizedIsInitialized = 0;
            return false;
         } else if (this.hasReturnType() && !this.getReturnType().isInitialized()) {
            this.memoizedIsInitialized = 0;
            return false;
         } else {
            for (int var2 = 0; var2 < this.getTypeParameterCount(); var2++) {
               if (!this.getTypeParameter(var2).isInitialized()) {
                  this.memoizedIsInitialized = 0;
                  return false;
               }
            }

            if (this.hasReceiverType() && !this.getReceiverType().isInitialized()) {
               this.memoizedIsInitialized = 0;
               return false;
            } else if (this.hasSetterValueParameter() && !this.getSetterValueParameter().isInitialized()) {
               this.memoizedIsInitialized = 0;
               return false;
            } else if (!this.extensionsAreInitialized()) {
               this.memoizedIsInitialized = 0;
               return false;
            } else {
               this.memoizedIsInitialized = 1;
               return true;
            }
         }
      }

      public ProtoBuf.Property.Builder newBuilderForType() {
         return newBuilder();
      }

      public ProtoBuf.Property.Builder toBuilder() {
         return newBuilder(this);
      }

      @Override
      public void writeTo(CodedOutputStream var1) throws IOException {
         this.getSerializedSize();
         GeneratedMessageLite.ExtendableMessage.ExtensionWriter var4 = this.newExtensionWriter();
         if ((this.bitField0_ & 2) == 2) {
            var1.writeInt32(1, this.oldFlags_);
         }

         if ((this.bitField0_ & 4) == 4) {
            var1.writeInt32(2, this.name_);
         }

         if ((this.bitField0_ & 8) == 8) {
            var1.writeMessage(3, this.returnType_);
         }

         byte var3 = 0;

         for (int var2 = 0; var2 < this.typeParameter_.size(); var2++) {
            var1.writeMessage(4, this.typeParameter_.get(var2));
         }

         if ((this.bitField0_ & 32) == 32) {
            var1.writeMessage(5, this.receiverType_);
         }

         if ((this.bitField0_ & 128) == 128) {
            var1.writeMessage(6, this.setterValueParameter_);
         }

         if ((this.bitField0_ & 256) == 256) {
            var1.writeInt32(7, this.getterFlags_);
         }

         if ((this.bitField0_ & 512) == 512) {
            var1.writeInt32(8, this.setterFlags_);
         }

         if ((this.bitField0_ & 16) == 16) {
            var1.writeInt32(9, this.returnTypeId_);
         }

         if ((this.bitField0_ & 64) == 64) {
            var1.writeInt32(10, this.receiverTypeId_);
         }

         int var5 = var3;
         if ((this.bitField0_ & 1) == 1) {
            var1.writeInt32(11, this.flags_);
            var5 = var3;
         }

         while (var5 < this.versionRequirement_.size()) {
            var1.writeInt32(31, this.versionRequirement_.get(var5));
            var5++;
         }

         var4.writeUntil(19000, var1);
         var1.writeRawBytes(this.unknownFields);
      }

      public static final class Builder
         extends GeneratedMessageLite.ExtendableBuilder<ProtoBuf.Property, ProtoBuf.Property.Builder>
         implements ProtoBuf$PropertyOrBuilder {
         private int bitField0_;
         private int flags_ = 518;
         private int getterFlags_;
         private int name_;
         private int oldFlags_ = 2054;
         private int receiverTypeId_;
         private ProtoBuf.Type receiverType_;
         private int returnTypeId_;
         private ProtoBuf.Type returnType_ = ProtoBuf.Type.getDefaultInstance();
         private int setterFlags_;
         private ProtoBuf.ValueParameter setterValueParameter_;
         private List<ProtoBuf.TypeParameter> typeParameter_ = Collections.emptyList();
         private List<Integer> versionRequirement_;

         private Builder() {
            this.receiverType_ = ProtoBuf.Type.getDefaultInstance();
            this.setterValueParameter_ = ProtoBuf.ValueParameter.getDefaultInstance();
            this.versionRequirement_ = Collections.emptyList();
            this.maybeForceBuilderInitialization();
         }

         private static ProtoBuf.Property.Builder create() {
            return new ProtoBuf.Property.Builder();
         }

         private void ensureTypeParameterIsMutable() {
            if ((this.bitField0_ & 32) != 32) {
               this.typeParameter_ = new ArrayList<>(this.typeParameter_);
               this.bitField0_ |= 32;
            }
         }

         private void ensureVersionRequirementIsMutable() {
            if ((this.bitField0_ & 2048) != 2048) {
               this.versionRequirement_ = new ArrayList<>(this.versionRequirement_);
               this.bitField0_ |= 2048;
            }
         }

         private void maybeForceBuilderInitialization() {
         }

         public ProtoBuf.Property build() {
            ProtoBuf.Property var1 = this.buildPartial();
            if (var1.isInitialized()) {
               return var1;
            } else {
               throw newUninitializedMessageException(var1);
            }
         }

         public ProtoBuf.Property buildPartial() {
            ProtoBuf.Property var4 = new ProtoBuf.Property(this);
            int var3 = this.bitField0_;
            int var1 = 1;
            if ((var3 & 1) != 1) {
               var1 = 0;
            }

            var4.flags_ = this.flags_;
            int var2 = var1;
            if ((var3 & 2) == 2) {
               var2 = var1 | 2;
            }

            var4.oldFlags_ = this.oldFlags_;
            var1 = var2;
            if ((var3 & 4) == 4) {
               var1 = var2 | 4;
            }

            var4.name_ = this.name_;
            var2 = var1;
            if ((var3 & 8) == 8) {
               var2 = var1 | 8;
            }

            var4.returnType_ = this.returnType_;
            var1 = var2;
            if ((var3 & 16) == 16) {
               var1 = var2 | 16;
            }

            var4.returnTypeId_ = this.returnTypeId_;
            if ((this.bitField0_ & 32) == 32) {
               this.typeParameter_ = Collections.unmodifiableList(this.typeParameter_);
               this.bitField0_ &= -33;
            }

            var4.typeParameter_ = this.typeParameter_;
            var2 = var1;
            if ((var3 & 64) == 64) {
               var2 = var1 | 32;
            }

            var4.receiverType_ = this.receiverType_;
            var1 = var2;
            if ((var3 & 128) == 128) {
               var1 = var2 | 64;
            }

            var4.receiverTypeId_ = this.receiverTypeId_;
            var2 = var1;
            if ((var3 & 256) == 256) {
               var2 = var1 | 128;
            }

            var4.setterValueParameter_ = this.setterValueParameter_;
            var1 = var2;
            if ((var3 & 512) == 512) {
               var1 = var2 | 256;
            }

            var4.getterFlags_ = this.getterFlags_;
            var2 = var1;
            if ((var3 & 1024) == 1024) {
               var2 = var1 | 512;
            }

            var4.setterFlags_ = this.setterFlags_;
            if ((this.bitField0_ & 2048) == 2048) {
               this.versionRequirement_ = Collections.unmodifiableList(this.versionRequirement_);
               this.bitField0_ &= -2049;
            }

            var4.versionRequirement_ = this.versionRequirement_;
            var4.bitField0_ = var2;
            return var4;
         }

         public ProtoBuf.Property.Builder clone() {
            return create().mergeFrom(this.buildPartial());
         }

         public ProtoBuf.Property getDefaultInstanceForType() {
            return ProtoBuf.Property.getDefaultInstance();
         }

         public ProtoBuf.Type getReceiverType() {
            return this.receiverType_;
         }

         public ProtoBuf.Type getReturnType() {
            return this.returnType_;
         }

         public ProtoBuf.ValueParameter getSetterValueParameter() {
            return this.setterValueParameter_;
         }

         public ProtoBuf.TypeParameter getTypeParameter(int var1) {
            return this.typeParameter_.get(var1);
         }

         public int getTypeParameterCount() {
            return this.typeParameter_.size();
         }

         public boolean hasName() {
            boolean var1;
            if ((this.bitField0_ & 4) == 4) {
               var1 = true;
            } else {
               var1 = false;
            }

            return var1;
         }

         public boolean hasReceiverType() {
            boolean var1;
            if ((this.bitField0_ & 64) == 64) {
               var1 = true;
            } else {
               var1 = false;
            }

            return var1;
         }

         public boolean hasReturnType() {
            boolean var1;
            if ((this.bitField0_ & 8) == 8) {
               var1 = true;
            } else {
               var1 = false;
            }

            return var1;
         }

         public boolean hasSetterValueParameter() {
            boolean var1;
            if ((this.bitField0_ & 256) == 256) {
               var1 = true;
            } else {
               var1 = false;
            }

            return var1;
         }

         @Override
         public final boolean isInitialized() {
            if (!this.hasName()) {
               return false;
            } else if (this.hasReturnType() && !this.getReturnType().isInitialized()) {
               return false;
            } else {
               for (int var1 = 0; var1 < this.getTypeParameterCount(); var1++) {
                  if (!this.getTypeParameter(var1).isInitialized()) {
                     return false;
                  }
               }

               if (this.hasReceiverType() && !this.getReceiverType().isInitialized()) {
                  return false;
               } else {
                  return this.hasSetterValueParameter() && !this.getSetterValueParameter().isInitialized() ? false : this.extensionsAreInitialized();
               }
            }
         }

         public ProtoBuf.Property.Builder mergeFrom(ProtoBuf.Property var1) {
            if (var1 == ProtoBuf.Property.getDefaultInstance()) {
               return this;
            } else {
               if (var1.hasFlags()) {
                  this.setFlags(var1.getFlags());
               }

               if (var1.hasOldFlags()) {
                  this.setOldFlags(var1.getOldFlags());
               }

               if (var1.hasName()) {
                  this.setName(var1.getName());
               }

               if (var1.hasReturnType()) {
                  this.mergeReturnType(var1.getReturnType());
               }

               if (var1.hasReturnTypeId()) {
                  this.setReturnTypeId(var1.getReturnTypeId());
               }

               if (!var1.typeParameter_.isEmpty()) {
                  if (this.typeParameter_.isEmpty()) {
                     this.typeParameter_ = var1.typeParameter_;
                     this.bitField0_ &= -33;
                  } else {
                     this.ensureTypeParameterIsMutable();
                     this.typeParameter_.addAll(var1.typeParameter_);
                  }
               }

               if (var1.hasReceiverType()) {
                  this.mergeReceiverType(var1.getReceiverType());
               }

               if (var1.hasReceiverTypeId()) {
                  this.setReceiverTypeId(var1.getReceiverTypeId());
               }

               if (var1.hasSetterValueParameter()) {
                  this.mergeSetterValueParameter(var1.getSetterValueParameter());
               }

               if (var1.hasGetterFlags()) {
                  this.setGetterFlags(var1.getGetterFlags());
               }

               if (var1.hasSetterFlags()) {
                  this.setSetterFlags(var1.getSetterFlags());
               }

               if (!var1.versionRequirement_.isEmpty()) {
                  if (this.versionRequirement_.isEmpty()) {
                     this.versionRequirement_ = var1.versionRequirement_;
                     this.bitField0_ &= -2049;
                  } else {
                     this.ensureVersionRequirementIsMutable();
                     this.versionRequirement_.addAll(var1.versionRequirement_);
                  }
               }

               this.mergeExtensionFields(var1);
               this.setUnknownFields(this.getUnknownFields().concat(var1.unknownFields));
               return this;
            }
         }

         public ProtoBuf.Property.Builder mergeFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws IOException {
            Object var3 = null;

            label75: {
               try {
                  var14 = ProtoBuf.Property.PARSER.parsePartialFrom(var1, var2);
                  break label75;
               } catch (InvalidProtocolBufferException var11) {
                  var15 = var11;
                  var13 = (ProtoBuf.Property)var11.getUnfinishedMessage();
               } finally {
                  ;
               }

               try {
                  throw var15;
               } finally {
                  if (var13 != null) {
                     this.mergeFrom(var13);
                  }

                  throw var15;
               }
            }

            if (var14 != null) {
               this.mergeFrom(var14);
            }

            return this;
         }

         public ProtoBuf.Property.Builder mergeReceiverType(ProtoBuf.Type var1) {
            if ((this.bitField0_ & 64) == 64 && this.receiverType_ != ProtoBuf.Type.getDefaultInstance()) {
               this.receiverType_ = ProtoBuf.Type.newBuilder(this.receiverType_).mergeFrom(var1).buildPartial();
            } else {
               this.receiverType_ = var1;
            }

            this.bitField0_ |= 64;
            return this;
         }

         public ProtoBuf.Property.Builder mergeReturnType(ProtoBuf.Type var1) {
            if ((this.bitField0_ & 8) == 8 && this.returnType_ != ProtoBuf.Type.getDefaultInstance()) {
               this.returnType_ = ProtoBuf.Type.newBuilder(this.returnType_).mergeFrom(var1).buildPartial();
            } else {
               this.returnType_ = var1;
            }

            this.bitField0_ |= 8;
            return this;
         }

         public ProtoBuf.Property.Builder mergeSetterValueParameter(ProtoBuf.ValueParameter var1) {
            if ((this.bitField0_ & 256) == 256 && this.setterValueParameter_ != ProtoBuf.ValueParameter.getDefaultInstance()) {
               this.setterValueParameter_ = ProtoBuf.ValueParameter.newBuilder(this.setterValueParameter_).mergeFrom(var1).buildPartial();
            } else {
               this.setterValueParameter_ = var1;
            }

            this.bitField0_ |= 256;
            return this;
         }

         public ProtoBuf.Property.Builder setFlags(int var1) {
            this.bitField0_ |= 1;
            this.flags_ = var1;
            return this;
         }

         public ProtoBuf.Property.Builder setGetterFlags(int var1) {
            this.bitField0_ |= 512;
            this.getterFlags_ = var1;
            return this;
         }

         public ProtoBuf.Property.Builder setName(int var1) {
            this.bitField0_ |= 4;
            this.name_ = var1;
            return this;
         }

         public ProtoBuf.Property.Builder setOldFlags(int var1) {
            this.bitField0_ |= 2;
            this.oldFlags_ = var1;
            return this;
         }

         public ProtoBuf.Property.Builder setReceiverTypeId(int var1) {
            this.bitField0_ |= 128;
            this.receiverTypeId_ = var1;
            return this;
         }

         public ProtoBuf.Property.Builder setReturnTypeId(int var1) {
            this.bitField0_ |= 16;
            this.returnTypeId_ = var1;
            return this;
         }

         public ProtoBuf.Property.Builder setSetterFlags(int var1) {
            this.bitField0_ |= 1024;
            this.setterFlags_ = var1;
            return this;
         }
      }
   }

   public static final class QualifiedNameTable extends GeneratedMessageLite implements ProtoBuf$QualifiedNameTableOrBuilder {
      public static Parser<ProtoBuf.QualifiedNameTable> PARSER = new AbstractParser<ProtoBuf.QualifiedNameTable>() {
         public ProtoBuf.QualifiedNameTable parsePartialFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws InvalidProtocolBufferException {
            return new ProtoBuf.QualifiedNameTable(var1, var2);
         }
      };
      private static final ProtoBuf.QualifiedNameTable defaultInstance;
      private byte memoizedIsInitialized = -1;
      private int memoizedSerializedSize = -1;
      private List<ProtoBuf.QualifiedNameTable.QualifiedName> qualifiedName_;
      private final ByteString unknownFields;

      static {
         ProtoBuf.QualifiedNameTable var0 = new ProtoBuf.QualifiedNameTable(true);
         defaultInstance = var0;
         var0.initFields();
      }

      private QualifiedNameTable(CodedInputStream param1, ExtensionRegistryLite param2) throws InvalidProtocolBufferException {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         // java.lang.RuntimeException: parsing failure!
         //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
         //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
         //
         // Bytecode:
         // 000: aload 0
         // 001: invokespecial kotlin/reflect/jvm/internal/impl/protobuf/GeneratedMessageLite.<init> ()V
         // 004: aload 0
         // 005: bipush -1
         // 006: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$QualifiedNameTable.memoizedIsInitialized B
         // 009: aload 0
         // 00a: bipush -1
         // 00b: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$QualifiedNameTable.memoizedSerializedSize I
         // 00e: aload 0
         // 00f: invokespecial kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$QualifiedNameTable.initFields ()V
         // 012: invokestatic kotlin/reflect/jvm/internal/impl/protobuf/ByteString.newOutput ()Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString$Output;
         // 015: astore 9
         // 017: aload 9
         // 019: bipush 1
         // 01a: invokestatic kotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream.newInstance (Ljava/io/OutputStream;I)Lkotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream;
         // 01d: astore 10
         // 01f: bipush 0
         // 020: istore 8
         // 022: bipush 0
         // 023: istore 3
         // 024: iload 8
         // 026: ifne 125
         // 029: iload 3
         // 02a: istore 5
         // 02c: iload 3
         // 02d: istore 7
         // 02f: iload 3
         // 030: istore 6
         // 032: aload 1
         // 033: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readTag ()I
         // 036: istore 4
         // 038: iload 4
         // 03a: ifeq 0bb
         // 03d: iload 4
         // 03f: bipush 10
         // 041: if_icmpeq 05d
         // 044: iload 3
         // 045: istore 5
         // 047: iload 3
         // 048: istore 7
         // 04a: iload 3
         // 04b: istore 6
         // 04d: aload 0
         // 04e: aload 1
         // 04f: aload 10
         // 051: aload 2
         // 052: iload 4
         // 054: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$QualifiedNameTable.parseUnknownField (Lkotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream;Lkotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream;Lkotlin/reflect/jvm/internal/impl/protobuf/ExtensionRegistryLite;I)Z
         // 057: ifne 024
         // 05a: goto 0bb
         // 05d: iload 3
         // 05e: istore 4
         // 060: iload 3
         // 061: bipush 1
         // 062: iand
         // 063: bipush 1
         // 064: if_icmpeq 097
         // 067: iload 3
         // 068: istore 5
         // 06a: iload 3
         // 06b: istore 7
         // 06d: iload 3
         // 06e: istore 6
         // 070: new java/util/ArrayList
         // 073: astore 11
         // 075: iload 3
         // 076: istore 5
         // 078: iload 3
         // 079: istore 7
         // 07b: iload 3
         // 07c: istore 6
         // 07e: aload 11
         // 080: invokespecial java/util/ArrayList.<init> ()V
         // 083: iload 3
         // 084: istore 5
         // 086: iload 3
         // 087: istore 7
         // 089: iload 3
         // 08a: istore 6
         // 08c: aload 0
         // 08d: aload 11
         // 08f: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$QualifiedNameTable.qualifiedName_ Ljava/util/List;
         // 092: iload 3
         // 093: bipush 1
         // 094: ior
         // 095: istore 4
         // 097: iload 4
         // 099: istore 5
         // 09b: iload 4
         // 09d: istore 7
         // 09f: iload 4
         // 0a1: istore 6
         // 0a3: aload 0
         // 0a4: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$QualifiedNameTable.qualifiedName_ Ljava/util/List;
         // 0a7: aload 1
         // 0a8: getstatic kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$QualifiedNameTable$QualifiedName.PARSER Lkotlin/reflect/jvm/internal/impl/protobuf/Parser;
         // 0ab: aload 2
         // 0ac: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readMessage (Lkotlin/reflect/jvm/internal/impl/protobuf/Parser;Lkotlin/reflect/jvm/internal/impl/protobuf/ExtensionRegistryLite;)Lkotlin/reflect/jvm/internal/impl/protobuf/MessageLite;
         // 0af: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
         // 0b4: pop
         // 0b5: iload 4
         // 0b7: istore 3
         // 0b8: goto 024
         // 0bb: bipush 1
         // 0bc: istore 8
         // 0be: goto 024
         // 0c1: astore 1
         // 0c2: goto 0ef
         // 0c5: astore 1
         // 0c6: iload 7
         // 0c8: istore 5
         // 0ca: new kotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException
         // 0cd: astore 2
         // 0ce: iload 7
         // 0d0: istore 5
         // 0d2: aload 2
         // 0d3: aload 1
         // 0d4: invokevirtual java/io/IOException.getMessage ()Ljava/lang/String;
         // 0d7: invokespecial kotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException.<init> (Ljava/lang/String;)V
         // 0da: iload 7
         // 0dc: istore 5
         // 0de: aload 2
         // 0df: aload 0
         // 0e0: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException.setUnfinishedMessage (Lkotlin/reflect/jvm/internal/impl/protobuf/MessageLite;)Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;
         // 0e3: athrow
         // 0e4: astore 1
         // 0e5: iload 6
         // 0e7: istore 5
         // 0e9: aload 1
         // 0ea: aload 0
         // 0eb: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException.setUnfinishedMessage (Lkotlin/reflect/jvm/internal/impl/protobuf/MessageLite;)Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;
         // 0ee: athrow
         // 0ef: iload 5
         // 0f1: bipush 1
         // 0f2: iand
         // 0f3: bipush 1
         // 0f4: if_icmpne 102
         // 0f7: aload 0
         // 0f8: aload 0
         // 0f9: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$QualifiedNameTable.qualifiedName_ Ljava/util/List;
         // 0fc: invokestatic java/util/Collections.unmodifiableList (Ljava/util/List;)Ljava/util/List;
         // 0ff: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$QualifiedNameTable.qualifiedName_ Ljava/util/List;
         // 102: aload 10
         // 104: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream.flush ()V
         // 107: aload 0
         // 108: aload 9
         // 10a: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/ByteString$Output.toByteString ()Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 10d: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$QualifiedNameTable.unknownFields Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 110: goto 11f
         // 113: astore 1
         // 114: aload 0
         // 115: aload 9
         // 117: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/ByteString$Output.toByteString ()Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 11a: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$QualifiedNameTable.unknownFields Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 11d: aload 1
         // 11e: athrow
         // 11f: aload 0
         // 120: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$QualifiedNameTable.makeExtensionsImmutable ()V
         // 123: aload 1
         // 124: athrow
         // 125: iload 3
         // 126: bipush 1
         // 127: iand
         // 128: bipush 1
         // 129: if_icmpne 137
         // 12c: aload 0
         // 12d: aload 0
         // 12e: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$QualifiedNameTable.qualifiedName_ Ljava/util/List;
         // 131: invokestatic java/util/Collections.unmodifiableList (Ljava/util/List;)Ljava/util/List;
         // 134: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$QualifiedNameTable.qualifiedName_ Ljava/util/List;
         // 137: aload 10
         // 139: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream.flush ()V
         // 13c: aload 0
         // 13d: aload 9
         // 13f: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/ByteString$Output.toByteString ()Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 142: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$QualifiedNameTable.unknownFields Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 145: goto 154
         // 148: astore 1
         // 149: aload 0
         // 14a: aload 9
         // 14c: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/ByteString$Output.toByteString ()Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 14f: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$QualifiedNameTable.unknownFields Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 152: aload 1
         // 153: athrow
         // 154: aload 0
         // 155: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$QualifiedNameTable.makeExtensionsImmutable ()V
         // 158: return
         // 159: astore 2
         // 15a: goto 107
         // 15d: astore 1
         // 15e: goto 13c
      }

      private QualifiedNameTable(GeneratedMessageLite.Builder var1) {
         super(var1);
         this.unknownFields = var1.getUnknownFields();
      }

      private QualifiedNameTable(boolean var1) {
         this.unknownFields = ByteString.EMPTY;
      }

      public static ProtoBuf.QualifiedNameTable getDefaultInstance() {
         return defaultInstance;
      }

      private void initFields() {
         this.qualifiedName_ = Collections.emptyList();
      }

      public static ProtoBuf.QualifiedNameTable.Builder newBuilder() {
         return ProtoBuf.QualifiedNameTable.Builder.create();
      }

      public static ProtoBuf.QualifiedNameTable.Builder newBuilder(ProtoBuf.QualifiedNameTable var0) {
         return newBuilder().mergeFrom(var0);
      }

      public ProtoBuf.QualifiedNameTable getDefaultInstanceForType() {
         return defaultInstance;
      }

      @Override
      public Parser<ProtoBuf.QualifiedNameTable> getParserForType() {
         return PARSER;
      }

      public ProtoBuf.QualifiedNameTable.QualifiedName getQualifiedName(int var1) {
         return this.qualifiedName_.get(var1);
      }

      public int getQualifiedNameCount() {
         return this.qualifiedName_.size();
      }

      @Override
      public int getSerializedSize() {
         int var1 = this.memoizedSerializedSize;
         if (var1 != -1) {
            return var1;
         } else {
            var1 = 0;

            int var2;
            for (var2 = 0; var1 < this.qualifiedName_.size(); var1++) {
               var2 += CodedOutputStream.computeMessageSize(1, this.qualifiedName_.get(var1));
            }

            var1 = var2 + this.unknownFields.size();
            this.memoizedSerializedSize = var1;
            return var1;
         }
      }

      @Override
      public final boolean isInitialized() {
         byte var1 = this.memoizedIsInitialized;
         if (var1 == 1) {
            return true;
         } else if (var1 == 0) {
            return false;
         } else {
            for (int var2 = 0; var2 < this.getQualifiedNameCount(); var2++) {
               if (!this.getQualifiedName(var2).isInitialized()) {
                  this.memoizedIsInitialized = 0;
                  return false;
               }
            }

            this.memoizedIsInitialized = 1;
            return true;
         }
      }

      public ProtoBuf.QualifiedNameTable.Builder newBuilderForType() {
         return newBuilder();
      }

      public ProtoBuf.QualifiedNameTable.Builder toBuilder() {
         return newBuilder(this);
      }

      @Override
      public void writeTo(CodedOutputStream var1) throws IOException {
         this.getSerializedSize();

         for (int var2 = 0; var2 < this.qualifiedName_.size(); var2++) {
            var1.writeMessage(1, this.qualifiedName_.get(var2));
         }

         var1.writeRawBytes(this.unknownFields);
      }

      public static final class Builder
         extends GeneratedMessageLite.Builder<ProtoBuf.QualifiedNameTable, ProtoBuf.QualifiedNameTable.Builder>
         implements ProtoBuf$QualifiedNameTableOrBuilder {
         private int bitField0_;
         private List<ProtoBuf.QualifiedNameTable.QualifiedName> qualifiedName_ = Collections.emptyList();

         private Builder() {
            this.maybeForceBuilderInitialization();
         }

         private static ProtoBuf.QualifiedNameTable.Builder create() {
            return new ProtoBuf.QualifiedNameTable.Builder();
         }

         private void ensureQualifiedNameIsMutable() {
            if ((this.bitField0_ & 1) != 1) {
               this.qualifiedName_ = new ArrayList<>(this.qualifiedName_);
               this.bitField0_ |= 1;
            }
         }

         private void maybeForceBuilderInitialization() {
         }

         public ProtoBuf.QualifiedNameTable build() {
            ProtoBuf.QualifiedNameTable var1 = this.buildPartial();
            if (var1.isInitialized()) {
               return var1;
            } else {
               throw newUninitializedMessageException(var1);
            }
         }

         public ProtoBuf.QualifiedNameTable buildPartial() {
            ProtoBuf.QualifiedNameTable var1 = new ProtoBuf.QualifiedNameTable(this);
            if ((this.bitField0_ & 1) == 1) {
               this.qualifiedName_ = Collections.unmodifiableList(this.qualifiedName_);
               this.bitField0_ &= -2;
            }

            var1.qualifiedName_ = this.qualifiedName_;
            return var1;
         }

         public ProtoBuf.QualifiedNameTable.Builder clone() {
            return create().mergeFrom(this.buildPartial());
         }

         public ProtoBuf.QualifiedNameTable getDefaultInstanceForType() {
            return ProtoBuf.QualifiedNameTable.getDefaultInstance();
         }

         public ProtoBuf.QualifiedNameTable.QualifiedName getQualifiedName(int var1) {
            return this.qualifiedName_.get(var1);
         }

         public int getQualifiedNameCount() {
            return this.qualifiedName_.size();
         }

         @Override
         public final boolean isInitialized() {
            for (int var1 = 0; var1 < this.getQualifiedNameCount(); var1++) {
               if (!this.getQualifiedName(var1).isInitialized()) {
                  return false;
               }
            }

            return true;
         }

         public ProtoBuf.QualifiedNameTable.Builder mergeFrom(ProtoBuf.QualifiedNameTable var1) {
            if (var1 == ProtoBuf.QualifiedNameTable.getDefaultInstance()) {
               return this;
            } else {
               if (!var1.qualifiedName_.isEmpty()) {
                  if (this.qualifiedName_.isEmpty()) {
                     this.qualifiedName_ = var1.qualifiedName_;
                     this.bitField0_ &= -2;
                  } else {
                     this.ensureQualifiedNameIsMutable();
                     this.qualifiedName_.addAll(var1.qualifiedName_);
                  }
               }

               this.setUnknownFields(this.getUnknownFields().concat(var1.unknownFields));
               return this;
            }
         }

         // $VF: Could not inline inconsistent finally blocks
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         public ProtoBuf.QualifiedNameTable.Builder mergeFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws IOException {
            Object var3 = null;

            label75: {
               try {
                  var14 = ProtoBuf.QualifiedNameTable.PARSER.parsePartialFrom(var1, var2);
                  break label75;
               } catch (InvalidProtocolBufferException var11) {
                  var13 = var11;
                  var15 = (ProtoBuf.QualifiedNameTable)var11.getUnfinishedMessage();
               } finally {
                  ;
               }

               try {
                  throw var13;
               } catch (Throwable var10) {
                  if (var15 != null) {
                     this.mergeFrom(var15);
                  }

                  throw var10;
               }
            }

            if (var14 != null) {
               this.mergeFrom(var14);
            }

            return this;
         }
      }

      public static final class QualifiedName extends GeneratedMessageLite implements ProtoBuf$QualifiedNameTable$QualifiedNameOrBuilder {
         public static Parser<ProtoBuf.QualifiedNameTable.QualifiedName> PARSER = new AbstractParser<ProtoBuf.QualifiedNameTable.QualifiedName>() {
            public ProtoBuf.QualifiedNameTable.QualifiedName parsePartialFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws InvalidProtocolBufferException {
               return new ProtoBuf.QualifiedNameTable.QualifiedName(var1, var2);
            }
         };
         private static final ProtoBuf.QualifiedNameTable.QualifiedName defaultInstance;
         private int bitField0_;
         private ProtoBuf.QualifiedNameTable.QualifiedName.Kind kind_;
         private byte memoizedIsInitialized = -1;
         private int memoizedSerializedSize = -1;
         private int parentQualifiedName_;
         private int shortName_;
         private final ByteString unknownFields;

         static {
            ProtoBuf.QualifiedNameTable.QualifiedName var0 = new ProtoBuf.QualifiedNameTable.QualifiedName(true);
            defaultInstance = var0;
            var0.initFields();
         }

         private QualifiedName(CodedInputStream param1, ExtensionRegistryLite param2) throws InvalidProtocolBufferException {
            // $VF: Couldn't be decompiled
            // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
            // java.lang.RuntimeException: parsing failure!
            //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
            //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
            //
            // Bytecode:
            // 000: aload 0
            // 001: invokespecial kotlin/reflect/jvm/internal/impl/protobuf/GeneratedMessageLite.<init> ()V
            // 004: aload 0
            // 005: bipush -1
            // 006: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$QualifiedNameTable$QualifiedName.memoizedIsInitialized B
            // 009: aload 0
            // 00a: bipush -1
            // 00b: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$QualifiedNameTable$QualifiedName.memoizedSerializedSize I
            // 00e: aload 0
            // 00f: invokespecial kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$QualifiedNameTable$QualifiedName.initFields ()V
            // 012: invokestatic kotlin/reflect/jvm/internal/impl/protobuf/ByteString.newOutput ()Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString$Output;
            // 015: astore 6
            // 017: aload 6
            // 019: bipush 1
            // 01a: invokestatic kotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream.newInstance (Ljava/io/OutputStream;I)Lkotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream;
            // 01d: astore 7
            // 01f: bipush 0
            // 020: istore 3
            // 021: iload 3
            // 022: ifne 0fb
            // 025: aload 1
            // 026: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readTag ()I
            // 029: istore 4
            // 02b: iload 4
            // 02d: ifeq 0b5
            // 030: iload 4
            // 032: bipush 8
            // 034: if_icmpeq 0a0
            // 037: iload 4
            // 039: bipush 16
            // 03b: if_icmpeq 08b
            // 03e: iload 4
            // 040: bipush 24
            // 042: if_icmpeq 055
            // 045: aload 0
            // 046: aload 1
            // 047: aload 7
            // 049: aload 2
            // 04a: iload 4
            // 04c: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$QualifiedNameTable$QualifiedName.parseUnknownField (Lkotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream;Lkotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream;Lkotlin/reflect/jvm/internal/impl/protobuf/ExtensionRegistryLite;I)Z
            // 04f: ifne 021
            // 052: goto 0b5
            // 055: aload 1
            // 056: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readEnum ()I
            // 059: istore 5
            // 05b: iload 5
            // 05d: invokestatic kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$QualifiedNameTable$QualifiedName$Kind.valueOf (I)Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$QualifiedNameTable$QualifiedName$Kind;
            // 060: astore 8
            // 062: aload 8
            // 064: ifnonnull 078
            // 067: aload 7
            // 069: iload 4
            // 06b: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream.writeRawVarint32 (I)V
            // 06e: aload 7
            // 070: iload 5
            // 072: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream.writeRawVarint32 (I)V
            // 075: goto 021
            // 078: aload 0
            // 079: aload 0
            // 07a: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$QualifiedNameTable$QualifiedName.bitField0_ I
            // 07d: bipush 4
            // 07e: ior
            // 07f: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$QualifiedNameTable$QualifiedName.bitField0_ I
            // 082: aload 0
            // 083: aload 8
            // 085: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$QualifiedNameTable$QualifiedName.kind_ Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$QualifiedNameTable$QualifiedName$Kind;
            // 088: goto 021
            // 08b: aload 0
            // 08c: aload 0
            // 08d: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$QualifiedNameTable$QualifiedName.bitField0_ I
            // 090: bipush 2
            // 091: ior
            // 092: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$QualifiedNameTable$QualifiedName.bitField0_ I
            // 095: aload 0
            // 096: aload 1
            // 097: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readInt32 ()I
            // 09a: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$QualifiedNameTable$QualifiedName.shortName_ I
            // 09d: goto 021
            // 0a0: aload 0
            // 0a1: aload 0
            // 0a2: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$QualifiedNameTable$QualifiedName.bitField0_ I
            // 0a5: bipush 1
            // 0a6: ior
            // 0a7: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$QualifiedNameTable$QualifiedName.bitField0_ I
            // 0aa: aload 0
            // 0ab: aload 1
            // 0ac: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readInt32 ()I
            // 0af: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$QualifiedNameTable$QualifiedName.parentQualifiedName_ I
            // 0b2: goto 021
            // 0b5: bipush 1
            // 0b6: istore 3
            // 0b7: goto 021
            // 0ba: astore 1
            // 0bb: goto 0d8
            // 0be: astore 2
            // 0bf: new kotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException
            // 0c2: astore 1
            // 0c3: aload 1
            // 0c4: aload 2
            // 0c5: invokevirtual java/io/IOException.getMessage ()Ljava/lang/String;
            // 0c8: invokespecial kotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException.<init> (Ljava/lang/String;)V
            // 0cb: aload 1
            // 0cc: aload 0
            // 0cd: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException.setUnfinishedMessage (Lkotlin/reflect/jvm/internal/impl/protobuf/MessageLite;)Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;
            // 0d0: athrow
            // 0d1: astore 1
            // 0d2: aload 1
            // 0d3: aload 0
            // 0d4: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException.setUnfinishedMessage (Lkotlin/reflect/jvm/internal/impl/protobuf/MessageLite;)Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;
            // 0d7: athrow
            // 0d8: aload 7
            // 0da: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream.flush ()V
            // 0dd: aload 0
            // 0de: aload 6
            // 0e0: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/ByteString$Output.toByteString ()Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
            // 0e3: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$QualifiedNameTable$QualifiedName.unknownFields Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
            // 0e6: goto 0f5
            // 0e9: astore 1
            // 0ea: aload 0
            // 0eb: aload 6
            // 0ed: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/ByteString$Output.toByteString ()Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
            // 0f0: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$QualifiedNameTable$QualifiedName.unknownFields Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
            // 0f3: aload 1
            // 0f4: athrow
            // 0f5: aload 0
            // 0f6: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$QualifiedNameTable$QualifiedName.makeExtensionsImmutable ()V
            // 0f9: aload 1
            // 0fa: athrow
            // 0fb: aload 7
            // 0fd: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream.flush ()V
            // 100: aload 0
            // 101: aload 6
            // 103: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/ByteString$Output.toByteString ()Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
            // 106: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$QualifiedNameTable$QualifiedName.unknownFields Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
            // 109: goto 118
            // 10c: astore 1
            // 10d: aload 0
            // 10e: aload 6
            // 110: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/ByteString$Output.toByteString ()Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
            // 113: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$QualifiedNameTable$QualifiedName.unknownFields Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
            // 116: aload 1
            // 117: athrow
            // 118: aload 0
            // 119: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$QualifiedNameTable$QualifiedName.makeExtensionsImmutable ()V
            // 11c: return
            // 11d: astore 2
            // 11e: goto 0dd
            // 121: astore 1
            // 122: goto 100
         }

         private QualifiedName(GeneratedMessageLite.Builder var1) {
            super(var1);
            this.unknownFields = var1.getUnknownFields();
         }

         private QualifiedName(boolean var1) {
            this.unknownFields = ByteString.EMPTY;
         }

         public static ProtoBuf.QualifiedNameTable.QualifiedName getDefaultInstance() {
            return defaultInstance;
         }

         private void initFields() {
            this.parentQualifiedName_ = -1;
            this.shortName_ = 0;
            this.kind_ = ProtoBuf.QualifiedNameTable.QualifiedName.Kind.PACKAGE;
         }

         public static ProtoBuf.QualifiedNameTable.QualifiedName.Builder newBuilder() {
            return ProtoBuf.QualifiedNameTable.QualifiedName.Builder.create();
         }

         public static ProtoBuf.QualifiedNameTable.QualifiedName.Builder newBuilder(ProtoBuf.QualifiedNameTable.QualifiedName var0) {
            return newBuilder().mergeFrom(var0);
         }

         public ProtoBuf.QualifiedNameTable.QualifiedName getDefaultInstanceForType() {
            return defaultInstance;
         }

         public ProtoBuf.QualifiedNameTable.QualifiedName.Kind getKind() {
            return this.kind_;
         }

         public int getParentQualifiedName() {
            return this.parentQualifiedName_;
         }

         @Override
         public Parser<ProtoBuf.QualifiedNameTable.QualifiedName> getParserForType() {
            return PARSER;
         }

         @Override
         public int getSerializedSize() {
            int var1 = this.memoizedSerializedSize;
            if (var1 != -1) {
               return var1;
            } else {
               int var2 = 0;
               if ((this.bitField0_ & 1) == 1) {
                  var2 = 0 + CodedOutputStream.computeInt32Size(1, this.parentQualifiedName_);
               }

               var1 = var2;
               if ((this.bitField0_ & 2) == 2) {
                  var1 = var2 + CodedOutputStream.computeInt32Size(2, this.shortName_);
               }

               var2 = var1;
               if ((this.bitField0_ & 4) == 4) {
                  var2 = var1 + CodedOutputStream.computeEnumSize(3, this.kind_.getNumber());
               }

               var1 = var2 + this.unknownFields.size();
               this.memoizedSerializedSize = var1;
               return var1;
            }
         }

         public int getShortName() {
            return this.shortName_;
         }

         public boolean hasKind() {
            boolean var1;
            if ((this.bitField0_ & 4) == 4) {
               var1 = true;
            } else {
               var1 = false;
            }

            return var1;
         }

         public boolean hasParentQualifiedName() {
            int var1 = this.bitField0_;
            boolean var2 = true;
            if ((var1 & 1) != 1) {
               var2 = false;
            }

            return var2;
         }

         public boolean hasShortName() {
            boolean var1;
            if ((this.bitField0_ & 2) == 2) {
               var1 = true;
            } else {
               var1 = false;
            }

            return var1;
         }

         @Override
         public final boolean isInitialized() {
            byte var1 = this.memoizedIsInitialized;
            if (var1 == 1) {
               return true;
            } else if (var1 == 0) {
               return false;
            } else if (!this.hasShortName()) {
               this.memoizedIsInitialized = 0;
               return false;
            } else {
               this.memoizedIsInitialized = 1;
               return true;
            }
         }

         public ProtoBuf.QualifiedNameTable.QualifiedName.Builder newBuilderForType() {
            return newBuilder();
         }

         public ProtoBuf.QualifiedNameTable.QualifiedName.Builder toBuilder() {
            return newBuilder(this);
         }

         @Override
         public void writeTo(CodedOutputStream var1) throws IOException {
            this.getSerializedSize();
            if ((this.bitField0_ & 1) == 1) {
               var1.writeInt32(1, this.parentQualifiedName_);
            }

            if ((this.bitField0_ & 2) == 2) {
               var1.writeInt32(2, this.shortName_);
            }

            if ((this.bitField0_ & 4) == 4) {
               var1.writeEnum(3, this.kind_.getNumber());
            }

            var1.writeRawBytes(this.unknownFields);
         }

         public static final class Builder
            extends GeneratedMessageLite.Builder<ProtoBuf.QualifiedNameTable.QualifiedName, ProtoBuf.QualifiedNameTable.QualifiedName.Builder>
            implements ProtoBuf$QualifiedNameTable$QualifiedNameOrBuilder {
            private int bitField0_;
            private ProtoBuf.QualifiedNameTable.QualifiedName.Kind kind_;
            private int parentQualifiedName_ = -1;
            private int shortName_;

            private Builder() {
               this.kind_ = ProtoBuf.QualifiedNameTable.QualifiedName.Kind.PACKAGE;
               this.maybeForceBuilderInitialization();
            }

            private static ProtoBuf.QualifiedNameTable.QualifiedName.Builder create() {
               return new ProtoBuf.QualifiedNameTable.QualifiedName.Builder();
            }

            private void maybeForceBuilderInitialization() {
            }

            public ProtoBuf.QualifiedNameTable.QualifiedName build() {
               ProtoBuf.QualifiedNameTable.QualifiedName var1 = this.buildPartial();
               if (var1.isInitialized()) {
                  return var1;
               } else {
                  throw newUninitializedMessageException(var1);
               }
            }

            public ProtoBuf.QualifiedNameTable.QualifiedName buildPartial() {
               ProtoBuf.QualifiedNameTable.QualifiedName var4 = new ProtoBuf.QualifiedNameTable.QualifiedName(this);
               int var3 = this.bitField0_;
               int var2 = 1;
               if ((var3 & 1) != 1) {
                  var2 = 0;
               }

               var4.parentQualifiedName_ = this.parentQualifiedName_;
               int var1 = var2;
               if ((var3 & 2) == 2) {
                  var1 = var2 | 2;
               }

               var4.shortName_ = this.shortName_;
               var2 = var1;
               if ((var3 & 4) == 4) {
                  var2 = var1 | 4;
               }

               var4.kind_ = this.kind_;
               var4.bitField0_ = var2;
               return var4;
            }

            public ProtoBuf.QualifiedNameTable.QualifiedName.Builder clone() {
               return create().mergeFrom(this.buildPartial());
            }

            public ProtoBuf.QualifiedNameTable.QualifiedName getDefaultInstanceForType() {
               return ProtoBuf.QualifiedNameTable.QualifiedName.getDefaultInstance();
            }

            public boolean hasShortName() {
               boolean var1;
               if ((this.bitField0_ & 2) == 2) {
                  var1 = true;
               } else {
                  var1 = false;
               }

               return var1;
            }

            @Override
            public final boolean isInitialized() {
               return this.hasShortName();
            }

            public ProtoBuf.QualifiedNameTable.QualifiedName.Builder mergeFrom(ProtoBuf.QualifiedNameTable.QualifiedName var1) {
               if (var1 == ProtoBuf.QualifiedNameTable.QualifiedName.getDefaultInstance()) {
                  return this;
               } else {
                  if (var1.hasParentQualifiedName()) {
                     this.setParentQualifiedName(var1.getParentQualifiedName());
                  }

                  if (var1.hasShortName()) {
                     this.setShortName(var1.getShortName());
                  }

                  if (var1.hasKind()) {
                     this.setKind(var1.getKind());
                  }

                  this.setUnknownFields(this.getUnknownFields().concat(var1.unknownFields));
                  return this;
               }
            }

            // $VF: Could not inline inconsistent finally blocks
            // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
            public ProtoBuf.QualifiedNameTable.QualifiedName.Builder mergeFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws IOException {
               Object var3 = null;

               label75: {
                  try {
                     var14 = ProtoBuf.QualifiedNameTable.QualifiedName.PARSER.parsePartialFrom(var1, var2);
                     break label75;
                  } catch (InvalidProtocolBufferException var11) {
                     var13 = var11;
                     var15 = (ProtoBuf.QualifiedNameTable.QualifiedName)var11.getUnfinishedMessage();
                  } finally {
                     ;
                  }

                  try {
                     throw var13;
                  } catch (Throwable var10) {
                     if (var15 != null) {
                        this.mergeFrom(var15);
                     }

                     throw var10;
                  }
               }

               if (var14 != null) {
                  this.mergeFrom(var14);
               }

               return this;
            }

            public ProtoBuf.QualifiedNameTable.QualifiedName.Builder setKind(ProtoBuf.QualifiedNameTable.QualifiedName.Kind var1) {
               Objects.requireNonNull(var1);
               this.bitField0_ |= 4;
               this.kind_ = var1;
               return this;
            }

            public ProtoBuf.QualifiedNameTable.QualifiedName.Builder setParentQualifiedName(int var1) {
               this.bitField0_ |= 1;
               this.parentQualifiedName_ = var1;
               return this;
            }

            public ProtoBuf.QualifiedNameTable.QualifiedName.Builder setShortName(int var1) {
               this.bitField0_ |= 2;
               this.shortName_ = var1;
               return this;
            }
         }

         public static enum Kind implements Internal.EnumLite {
            CLASS,
            LOCAL,
            PACKAGE;

            private static final ProtoBuf.QualifiedNameTable.QualifiedName.Kind[] $VALUES;
            private static Internal.EnumLiteMap<ProtoBuf.QualifiedNameTable.QualifiedName.Kind> internalValueMap = new Internal.EnumLiteMap<ProtoBuf.QualifiedNameTable.QualifiedName.Kind>() {
               public ProtoBuf.QualifiedNameTable.QualifiedName.Kind findValueByNumber(int var1) {
                  return ProtoBuf.QualifiedNameTable.QualifiedName.Kind.valueOf(var1);
               }
            };
            private final int value;

            // $VF: Failed to inline enum fields
            // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
            static {
               ProtoBuf.QualifiedNameTable.QualifiedName.Kind var0 = new ProtoBuf.QualifiedNameTable.QualifiedName.Kind(0, 0);
               CLASS = var0;
               ProtoBuf.QualifiedNameTable.QualifiedName.Kind var2 = new ProtoBuf.QualifiedNameTable.QualifiedName.Kind(1, 1);
               PACKAGE = var2;
               ProtoBuf.QualifiedNameTable.QualifiedName.Kind var1 = new ProtoBuf.QualifiedNameTable.QualifiedName.Kind(2, 2);
               LOCAL = var1;
               $VALUES = new ProtoBuf.QualifiedNameTable.QualifiedName.Kind[]{var0, var2, var1};
            }

            private Kind(int var3, int var4) {
               this.value = var4;
            }

            public static ProtoBuf.QualifiedNameTable.QualifiedName.Kind valueOf(int var0) {
               if (var0 != 0) {
                  if (var0 != 1) {
                     return var0 != 2 ? null : LOCAL;
                  } else {
                     return PACKAGE;
                  }
               } else {
                  return CLASS;
               }
            }

            @Override
            public final int getNumber() {
               return this.value;
            }
         }
      }
   }

   public static final class StringTable extends GeneratedMessageLite implements ProtoBuf$StringTableOrBuilder {
      public static Parser<ProtoBuf.StringTable> PARSER = new AbstractParser<ProtoBuf.StringTable>() {
         public ProtoBuf.StringTable parsePartialFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws InvalidProtocolBufferException {
            return new ProtoBuf.StringTable(var1, var2);
         }
      };
      private static final ProtoBuf.StringTable defaultInstance;
      private byte memoizedIsInitialized = -1;
      private int memoizedSerializedSize = -1;
      private LazyStringList string_;
      private final ByteString unknownFields;

      static {
         ProtoBuf.StringTable var0 = new ProtoBuf.StringTable(true);
         defaultInstance = var0;
         var0.initFields();
      }

      private StringTable(CodedInputStream param1, ExtensionRegistryLite param2) throws InvalidProtocolBufferException {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         // java.lang.RuntimeException: parsing failure!
         //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
         //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
         //
         // Bytecode:
         // 000: aload 0
         // 001: invokespecial kotlin/reflect/jvm/internal/impl/protobuf/GeneratedMessageLite.<init> ()V
         // 004: aload 0
         // 005: bipush -1
         // 006: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$StringTable.memoizedIsInitialized B
         // 009: aload 0
         // 00a: bipush -1
         // 00b: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$StringTable.memoizedSerializedSize I
         // 00e: aload 0
         // 00f: invokespecial kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$StringTable.initFields ()V
         // 012: invokestatic kotlin/reflect/jvm/internal/impl/protobuf/ByteString.newOutput ()Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString$Output;
         // 015: astore 9
         // 017: aload 9
         // 019: bipush 1
         // 01a: invokestatic kotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream.newInstance (Ljava/io/OutputStream;I)Lkotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream;
         // 01d: astore 10
         // 01f: bipush 0
         // 020: istore 8
         // 022: bipush 0
         // 023: istore 3
         // 024: iload 8
         // 026: ifne 12f
         // 029: iload 3
         // 02a: istore 5
         // 02c: iload 3
         // 02d: istore 7
         // 02f: iload 3
         // 030: istore 6
         // 032: aload 1
         // 033: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readTag ()I
         // 036: istore 4
         // 038: iload 4
         // 03a: ifeq 0c3
         // 03d: iload 4
         // 03f: bipush 10
         // 041: if_icmpeq 05d
         // 044: iload 3
         // 045: istore 5
         // 047: iload 3
         // 048: istore 7
         // 04a: iload 3
         // 04b: istore 6
         // 04d: aload 0
         // 04e: aload 1
         // 04f: aload 10
         // 051: aload 2
         // 052: iload 4
         // 054: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$StringTable.parseUnknownField (Lkotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream;Lkotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream;Lkotlin/reflect/jvm/internal/impl/protobuf/ExtensionRegistryLite;I)Z
         // 057: ifne 024
         // 05a: goto 0c3
         // 05d: iload 3
         // 05e: istore 5
         // 060: iload 3
         // 061: istore 7
         // 063: iload 3
         // 064: istore 6
         // 066: aload 1
         // 067: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readBytes ()Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 06a: astore 11
         // 06c: iload 3
         // 06d: istore 4
         // 06f: iload 3
         // 070: bipush 1
         // 071: iand
         // 072: bipush 1
         // 073: if_icmpeq 0a6
         // 076: iload 3
         // 077: istore 5
         // 079: iload 3
         // 07a: istore 7
         // 07c: iload 3
         // 07d: istore 6
         // 07f: new kotlin/reflect/jvm/internal/impl/protobuf/LazyStringArrayList
         // 082: astore 12
         // 084: iload 3
         // 085: istore 5
         // 087: iload 3
         // 088: istore 7
         // 08a: iload 3
         // 08b: istore 6
         // 08d: aload 12
         // 08f: invokespecial kotlin/reflect/jvm/internal/impl/protobuf/LazyStringArrayList.<init> ()V
         // 092: iload 3
         // 093: istore 5
         // 095: iload 3
         // 096: istore 7
         // 098: iload 3
         // 099: istore 6
         // 09b: aload 0
         // 09c: aload 12
         // 09e: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$StringTable.string_ Lkotlin/reflect/jvm/internal/impl/protobuf/LazyStringList;
         // 0a1: iload 3
         // 0a2: bipush 1
         // 0a3: ior
         // 0a4: istore 4
         // 0a6: iload 4
         // 0a8: istore 5
         // 0aa: iload 4
         // 0ac: istore 7
         // 0ae: iload 4
         // 0b0: istore 6
         // 0b2: aload 0
         // 0b3: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$StringTable.string_ Lkotlin/reflect/jvm/internal/impl/protobuf/LazyStringList;
         // 0b6: aload 11
         // 0b8: invokeinterface kotlin/reflect/jvm/internal/impl/protobuf/LazyStringList.add (Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;)V 2
         // 0bd: iload 4
         // 0bf: istore 3
         // 0c0: goto 024
         // 0c3: bipush 1
         // 0c4: istore 8
         // 0c6: goto 024
         // 0c9: astore 1
         // 0ca: goto 0f7
         // 0cd: astore 1
         // 0ce: iload 7
         // 0d0: istore 5
         // 0d2: new kotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException
         // 0d5: astore 2
         // 0d6: iload 7
         // 0d8: istore 5
         // 0da: aload 2
         // 0db: aload 1
         // 0dc: invokevirtual java/io/IOException.getMessage ()Ljava/lang/String;
         // 0df: invokespecial kotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException.<init> (Ljava/lang/String;)V
         // 0e2: iload 7
         // 0e4: istore 5
         // 0e6: aload 2
         // 0e7: aload 0
         // 0e8: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException.setUnfinishedMessage (Lkotlin/reflect/jvm/internal/impl/protobuf/MessageLite;)Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;
         // 0eb: athrow
         // 0ec: astore 1
         // 0ed: iload 6
         // 0ef: istore 5
         // 0f1: aload 1
         // 0f2: aload 0
         // 0f3: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException.setUnfinishedMessage (Lkotlin/reflect/jvm/internal/impl/protobuf/MessageLite;)Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;
         // 0f6: athrow
         // 0f7: iload 5
         // 0f9: bipush 1
         // 0fa: iand
         // 0fb: bipush 1
         // 0fc: if_icmpne 10c
         // 0ff: aload 0
         // 100: aload 0
         // 101: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$StringTable.string_ Lkotlin/reflect/jvm/internal/impl/protobuf/LazyStringList;
         // 104: invokeinterface kotlin/reflect/jvm/internal/impl/protobuf/LazyStringList.getUnmodifiableView ()Lkotlin/reflect/jvm/internal/impl/protobuf/LazyStringList; 1
         // 109: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$StringTable.string_ Lkotlin/reflect/jvm/internal/impl/protobuf/LazyStringList;
         // 10c: aload 10
         // 10e: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream.flush ()V
         // 111: aload 0
         // 112: aload 9
         // 114: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/ByteString$Output.toByteString ()Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 117: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$StringTable.unknownFields Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 11a: goto 129
         // 11d: astore 1
         // 11e: aload 0
         // 11f: aload 9
         // 121: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/ByteString$Output.toByteString ()Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 124: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$StringTable.unknownFields Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 127: aload 1
         // 128: athrow
         // 129: aload 0
         // 12a: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$StringTable.makeExtensionsImmutable ()V
         // 12d: aload 1
         // 12e: athrow
         // 12f: iload 3
         // 130: bipush 1
         // 131: iand
         // 132: bipush 1
         // 133: if_icmpne 143
         // 136: aload 0
         // 137: aload 0
         // 138: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$StringTable.string_ Lkotlin/reflect/jvm/internal/impl/protobuf/LazyStringList;
         // 13b: invokeinterface kotlin/reflect/jvm/internal/impl/protobuf/LazyStringList.getUnmodifiableView ()Lkotlin/reflect/jvm/internal/impl/protobuf/LazyStringList; 1
         // 140: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$StringTable.string_ Lkotlin/reflect/jvm/internal/impl/protobuf/LazyStringList;
         // 143: aload 10
         // 145: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream.flush ()V
         // 148: aload 0
         // 149: aload 9
         // 14b: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/ByteString$Output.toByteString ()Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 14e: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$StringTable.unknownFields Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 151: goto 160
         // 154: astore 1
         // 155: aload 0
         // 156: aload 9
         // 158: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/ByteString$Output.toByteString ()Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 15b: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$StringTable.unknownFields Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 15e: aload 1
         // 15f: athrow
         // 160: aload 0
         // 161: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$StringTable.makeExtensionsImmutable ()V
         // 164: return
         // 165: astore 2
         // 166: goto 111
         // 169: astore 1
         // 16a: goto 148
      }

      private StringTable(GeneratedMessageLite.Builder var1) {
         super(var1);
         this.unknownFields = var1.getUnknownFields();
      }

      private StringTable(boolean var1) {
         this.unknownFields = ByteString.EMPTY;
      }

      public static ProtoBuf.StringTable getDefaultInstance() {
         return defaultInstance;
      }

      private void initFields() {
         this.string_ = LazyStringArrayList.EMPTY;
      }

      public static ProtoBuf.StringTable.Builder newBuilder() {
         return ProtoBuf.StringTable.Builder.create();
      }

      public static ProtoBuf.StringTable.Builder newBuilder(ProtoBuf.StringTable var0) {
         return newBuilder().mergeFrom(var0);
      }

      public ProtoBuf.StringTable getDefaultInstanceForType() {
         return defaultInstance;
      }

      @Override
      public Parser<ProtoBuf.StringTable> getParserForType() {
         return PARSER;
      }

      @Override
      public int getSerializedSize() {
         int var1 = this.memoizedSerializedSize;
         if (var1 != -1) {
            return var1;
         } else {
            int var2 = 0;

            for (var1 = 0; var2 < this.string_.size(); var2++) {
               var1 += CodedOutputStream.computeBytesSizeNoTag(this.string_.getByteString(var2));
            }

            var1 = 0 + var1 + this.getStringList().size() * 1 + this.unknownFields.size();
            this.memoizedSerializedSize = var1;
            return var1;
         }
      }

      public String getString(int var1) {
         return this.string_.get(var1);
      }

      public ProtocolStringList getStringList() {
         return this.string_;
      }

      @Override
      public final boolean isInitialized() {
         byte var1 = this.memoizedIsInitialized;
         if (var1 == 1) {
            return true;
         } else if (var1 == 0) {
            return false;
         } else {
            this.memoizedIsInitialized = 1;
            return true;
         }
      }

      public ProtoBuf.StringTable.Builder newBuilderForType() {
         return newBuilder();
      }

      public ProtoBuf.StringTable.Builder toBuilder() {
         return newBuilder(this);
      }

      @Override
      public void writeTo(CodedOutputStream var1) throws IOException {
         this.getSerializedSize();

         for (int var2 = 0; var2 < this.string_.size(); var2++) {
            var1.writeBytes(1, this.string_.getByteString(var2));
         }

         var1.writeRawBytes(this.unknownFields);
      }

      public static final class Builder
         extends GeneratedMessageLite.Builder<ProtoBuf.StringTable, ProtoBuf.StringTable.Builder>
         implements ProtoBuf$StringTableOrBuilder {
         private int bitField0_;
         private LazyStringList string_ = LazyStringArrayList.EMPTY;

         private Builder() {
            this.maybeForceBuilderInitialization();
         }

         private static ProtoBuf.StringTable.Builder create() {
            return new ProtoBuf.StringTable.Builder();
         }

         private void ensureStringIsMutable() {
            if ((this.bitField0_ & 1) != 1) {
               this.string_ = new LazyStringArrayList(this.string_);
               this.bitField0_ |= 1;
            }
         }

         private void maybeForceBuilderInitialization() {
         }

         public ProtoBuf.StringTable build() {
            ProtoBuf.StringTable var1 = this.buildPartial();
            if (var1.isInitialized()) {
               return var1;
            } else {
               throw newUninitializedMessageException(var1);
            }
         }

         public ProtoBuf.StringTable buildPartial() {
            ProtoBuf.StringTable var1 = new ProtoBuf.StringTable(this);
            if ((this.bitField0_ & 1) == 1) {
               this.string_ = this.string_.getUnmodifiableView();
               this.bitField0_ &= -2;
            }

            var1.string_ = this.string_;
            return var1;
         }

         public ProtoBuf.StringTable.Builder clone() {
            return create().mergeFrom(this.buildPartial());
         }

         public ProtoBuf.StringTable getDefaultInstanceForType() {
            return ProtoBuf.StringTable.getDefaultInstance();
         }

         @Override
         public final boolean isInitialized() {
            return true;
         }

         public ProtoBuf.StringTable.Builder mergeFrom(ProtoBuf.StringTable var1) {
            if (var1 == ProtoBuf.StringTable.getDefaultInstance()) {
               return this;
            } else {
               if (!var1.string_.isEmpty()) {
                  if (this.string_.isEmpty()) {
                     this.string_ = var1.string_;
                     this.bitField0_ &= -2;
                  } else {
                     this.ensureStringIsMutable();
                     this.string_.addAll(var1.string_);
                  }
               }

               this.setUnknownFields(this.getUnknownFields().concat(var1.unknownFields));
               return this;
            }
         }

         public ProtoBuf.StringTable.Builder mergeFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws IOException {
            Object var3 = null;

            label75: {
               try {
                  var14 = ProtoBuf.StringTable.PARSER.parsePartialFrom(var1, var2);
                  break label75;
               } catch (InvalidProtocolBufferException var11) {
                  var13 = var11;
                  var15 = (ProtoBuf.StringTable)var11.getUnfinishedMessage();
               } finally {
                  ;
               }

               try {
                  throw var13;
               } finally {
                  if (var15 != null) {
                     this.mergeFrom(var15);
                  }

                  throw var13;
               }
            }

            if (var14 != null) {
               this.mergeFrom(var14);
            }

            return this;
         }
      }
   }

   public static final class Type extends GeneratedMessageLite.ExtendableMessage<ProtoBuf.Type> implements ProtoBuf$TypeOrBuilder {
      public static Parser<ProtoBuf.Type> PARSER = new AbstractParser<ProtoBuf.Type>() {
         public ProtoBuf.Type parsePartialFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws InvalidProtocolBufferException {
            return new ProtoBuf.Type(var1, var2);
         }
      };
      private static final ProtoBuf.Type defaultInstance;
      private int abbreviatedTypeId_;
      private ProtoBuf.Type abbreviatedType_;
      private List<ProtoBuf.Type.Argument> argument_;
      private int bitField0_;
      private int className_;
      private int flags_;
      private int flexibleTypeCapabilitiesId_;
      private int flexibleUpperBoundId_;
      private ProtoBuf.Type flexibleUpperBound_;
      private byte memoizedIsInitialized = -1;
      private int memoizedSerializedSize = -1;
      private boolean nullable_;
      private int outerTypeId_;
      private ProtoBuf.Type outerType_;
      private int typeAliasName_;
      private int typeParameterName_;
      private int typeParameter_;
      private final ByteString unknownFields;

      static {
         ProtoBuf.Type var0 = new ProtoBuf.Type(true);
         defaultInstance = var0;
         var0.initFields();
      }

      private Type(CodedInputStream param1, ExtensionRegistryLite param2) throws InvalidProtocolBufferException {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         // java.lang.RuntimeException: parsing failure!
         //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
         //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
         //
         // Bytecode:
         // 000: aload 0
         // 001: invokespecial kotlin/reflect/jvm/internal/impl/protobuf/GeneratedMessageLite$ExtendableMessage.<init> ()V
         // 004: aload 0
         // 005: bipush -1
         // 006: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type.memoizedIsInitialized B
         // 009: aload 0
         // 00a: bipush -1
         // 00b: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type.memoizedSerializedSize I
         // 00e: aload 0
         // 00f: invokespecial kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type.initFields ()V
         // 012: invokestatic kotlin/reflect/jvm/internal/impl/protobuf/ByteString.newOutput ()Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString$Output;
         // 015: astore 13
         // 017: aload 13
         // 019: bipush 1
         // 01a: invokestatic kotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream.newInstance (Ljava/io/OutputStream;I)Lkotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream;
         // 01d: astore 14
         // 01f: bipush 0
         // 020: istore 8
         // 022: bipush 0
         // 023: istore 3
         // 024: iload 8
         // 026: ifne 4ea
         // 029: iload 3
         // 02a: istore 5
         // 02c: iload 3
         // 02d: istore 6
         // 02f: iload 3
         // 030: istore 7
         // 032: aload 1
         // 033: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readTag ()I
         // 036: istore 4
         // 038: aconst_null
         // 039: astore 12
         // 03b: aconst_null
         // 03c: astore 11
         // 03e: aconst_null
         // 03f: astore 10
         // 041: iload 4
         // 043: lookupswitch 129 15 0 1077 8 1036 18 942 24 903 32 864 42 724 48 684 56 644 64 604 72 564 82 418 88 377 96 336 106 194 112 153
         // 0c4: iload 3
         // 0c5: istore 5
         // 0c7: iload 3
         // 0c8: istore 6
         // 0ca: iload 3
         // 0cb: istore 7
         // 0cd: aload 0
         // 0ce: aload 1
         // 0cf: aload 14
         // 0d1: aload 2
         // 0d2: iload 4
         // 0d4: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type.parseUnknownField (Lkotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream;Lkotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream;Lkotlin/reflect/jvm/internal/impl/protobuf/ExtensionRegistryLite;I)Z
         // 0d7: istore 9
         // 0d9: goto 47e
         // 0dc: iload 3
         // 0dd: istore 5
         // 0df: iload 3
         // 0e0: istore 6
         // 0e2: iload 3
         // 0e3: istore 7
         // 0e5: aload 0
         // 0e6: aload 0
         // 0e7: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type.bitField0_ I
         // 0ea: sipush 2048
         // 0ed: ior
         // 0ee: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type.bitField0_ I
         // 0f1: iload 3
         // 0f2: istore 5
         // 0f4: iload 3
         // 0f5: istore 6
         // 0f7: iload 3
         // 0f8: istore 7
         // 0fa: aload 0
         // 0fb: aload 1
         // 0fc: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readInt32 ()I
         // 0ff: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type.abbreviatedTypeId_ I
         // 102: goto 024
         // 105: iload 3
         // 106: istore 5
         // 108: iload 3
         // 109: istore 6
         // 10b: iload 3
         // 10c: istore 7
         // 10e: aload 0
         // 10f: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type.bitField0_ I
         // 112: sipush 1024
         // 115: iand
         // 116: sipush 1024
         // 119: if_icmpne 12e
         // 11c: iload 3
         // 11d: istore 5
         // 11f: iload 3
         // 120: istore 6
         // 122: iload 3
         // 123: istore 7
         // 125: aload 0
         // 126: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type.abbreviatedType_ Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;
         // 129: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type.toBuilder ()Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type$Builder;
         // 12c: astore 10
         // 12e: iload 3
         // 12f: istore 5
         // 131: iload 3
         // 132: istore 6
         // 134: iload 3
         // 135: istore 7
         // 137: aload 1
         // 138: getstatic kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type.PARSER Lkotlin/reflect/jvm/internal/impl/protobuf/Parser;
         // 13b: aload 2
         // 13c: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readMessage (Lkotlin/reflect/jvm/internal/impl/protobuf/Parser;Lkotlin/reflect/jvm/internal/impl/protobuf/ExtensionRegistryLite;)Lkotlin/reflect/jvm/internal/impl/protobuf/MessageLite;
         // 13f: checkcast kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type
         // 142: astore 11
         // 144: iload 3
         // 145: istore 5
         // 147: iload 3
         // 148: istore 6
         // 14a: iload 3
         // 14b: istore 7
         // 14d: aload 0
         // 14e: aload 11
         // 150: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type.abbreviatedType_ Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;
         // 153: aload 10
         // 155: ifnull 17b
         // 158: iload 3
         // 159: istore 5
         // 15b: iload 3
         // 15c: istore 6
         // 15e: iload 3
         // 15f: istore 7
         // 161: aload 10
         // 163: aload 11
         // 165: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type$Builder.mergeFrom (Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;)Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type$Builder;
         // 168: pop
         // 169: iload 3
         // 16a: istore 5
         // 16c: iload 3
         // 16d: istore 6
         // 16f: iload 3
         // 170: istore 7
         // 172: aload 0
         // 173: aload 10
         // 175: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type$Builder.buildPartial ()Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;
         // 178: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type.abbreviatedType_ Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;
         // 17b: iload 3
         // 17c: istore 5
         // 17e: iload 3
         // 17f: istore 6
         // 181: iload 3
         // 182: istore 7
         // 184: aload 0
         // 185: aload 0
         // 186: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type.bitField0_ I
         // 189: sipush 1024
         // 18c: ior
         // 18d: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type.bitField0_ I
         // 190: goto 024
         // 193: iload 3
         // 194: istore 5
         // 196: iload 3
         // 197: istore 6
         // 199: iload 3
         // 19a: istore 7
         // 19c: aload 0
         // 19d: aload 0
         // 19e: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type.bitField0_ I
         // 1a1: sipush 128
         // 1a4: ior
         // 1a5: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type.bitField0_ I
         // 1a8: iload 3
         // 1a9: istore 5
         // 1ab: iload 3
         // 1ac: istore 6
         // 1ae: iload 3
         // 1af: istore 7
         // 1b1: aload 0
         // 1b2: aload 1
         // 1b3: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readInt32 ()I
         // 1b6: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type.typeAliasName_ I
         // 1b9: goto 024
         // 1bc: iload 3
         // 1bd: istore 5
         // 1bf: iload 3
         // 1c0: istore 6
         // 1c2: iload 3
         // 1c3: istore 7
         // 1c5: aload 0
         // 1c6: aload 0
         // 1c7: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type.bitField0_ I
         // 1ca: sipush 512
         // 1cd: ior
         // 1ce: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type.bitField0_ I
         // 1d1: iload 3
         // 1d2: istore 5
         // 1d4: iload 3
         // 1d5: istore 6
         // 1d7: iload 3
         // 1d8: istore 7
         // 1da: aload 0
         // 1db: aload 1
         // 1dc: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readInt32 ()I
         // 1df: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type.outerTypeId_ I
         // 1e2: goto 024
         // 1e5: aload 12
         // 1e7: astore 10
         // 1e9: iload 3
         // 1ea: istore 5
         // 1ec: iload 3
         // 1ed: istore 6
         // 1ef: iload 3
         // 1f0: istore 7
         // 1f2: aload 0
         // 1f3: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type.bitField0_ I
         // 1f6: sipush 256
         // 1f9: iand
         // 1fa: sipush 256
         // 1fd: if_icmpne 212
         // 200: iload 3
         // 201: istore 5
         // 203: iload 3
         // 204: istore 6
         // 206: iload 3
         // 207: istore 7
         // 209: aload 0
         // 20a: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type.outerType_ Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;
         // 20d: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type.toBuilder ()Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type$Builder;
         // 210: astore 10
         // 212: iload 3
         // 213: istore 5
         // 215: iload 3
         // 216: istore 6
         // 218: iload 3
         // 219: istore 7
         // 21b: aload 1
         // 21c: getstatic kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type.PARSER Lkotlin/reflect/jvm/internal/impl/protobuf/Parser;
         // 21f: aload 2
         // 220: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readMessage (Lkotlin/reflect/jvm/internal/impl/protobuf/Parser;Lkotlin/reflect/jvm/internal/impl/protobuf/ExtensionRegistryLite;)Lkotlin/reflect/jvm/internal/impl/protobuf/MessageLite;
         // 223: checkcast kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type
         // 226: astore 11
         // 228: iload 3
         // 229: istore 5
         // 22b: iload 3
         // 22c: istore 6
         // 22e: iload 3
         // 22f: istore 7
         // 231: aload 0
         // 232: aload 11
         // 234: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type.outerType_ Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;
         // 237: aload 10
         // 239: ifnull 25f
         // 23c: iload 3
         // 23d: istore 5
         // 23f: iload 3
         // 240: istore 6
         // 242: iload 3
         // 243: istore 7
         // 245: aload 10
         // 247: aload 11
         // 249: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type$Builder.mergeFrom (Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;)Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type$Builder;
         // 24c: pop
         // 24d: iload 3
         // 24e: istore 5
         // 250: iload 3
         // 251: istore 6
         // 253: iload 3
         // 254: istore 7
         // 256: aload 0
         // 257: aload 10
         // 259: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type$Builder.buildPartial ()Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;
         // 25c: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type.outerType_ Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;
         // 25f: iload 3
         // 260: istore 5
         // 262: iload 3
         // 263: istore 6
         // 265: iload 3
         // 266: istore 7
         // 268: aload 0
         // 269: aload 0
         // 26a: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type.bitField0_ I
         // 26d: sipush 256
         // 270: ior
         // 271: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type.bitField0_ I
         // 274: goto 024
         // 277: iload 3
         // 278: istore 5
         // 27a: iload 3
         // 27b: istore 6
         // 27d: iload 3
         // 27e: istore 7
         // 280: aload 0
         // 281: aload 0
         // 282: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type.bitField0_ I
         // 285: bipush 64
         // 287: ior
         // 288: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type.bitField0_ I
         // 28b: iload 3
         // 28c: istore 5
         // 28e: iload 3
         // 28f: istore 6
         // 291: iload 3
         // 292: istore 7
         // 294: aload 0
         // 295: aload 1
         // 296: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readInt32 ()I
         // 299: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type.typeParameterName_ I
         // 29c: goto 024
         // 29f: iload 3
         // 2a0: istore 5
         // 2a2: iload 3
         // 2a3: istore 6
         // 2a5: iload 3
         // 2a6: istore 7
         // 2a8: aload 0
         // 2a9: aload 0
         // 2aa: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type.bitField0_ I
         // 2ad: bipush 8
         // 2af: ior
         // 2b0: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type.bitField0_ I
         // 2b3: iload 3
         // 2b4: istore 5
         // 2b6: iload 3
         // 2b7: istore 6
         // 2b9: iload 3
         // 2ba: istore 7
         // 2bc: aload 0
         // 2bd: aload 1
         // 2be: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readInt32 ()I
         // 2c1: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type.flexibleUpperBoundId_ I
         // 2c4: goto 024
         // 2c7: iload 3
         // 2c8: istore 5
         // 2ca: iload 3
         // 2cb: istore 6
         // 2cd: iload 3
         // 2ce: istore 7
         // 2d0: aload 0
         // 2d1: aload 0
         // 2d2: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type.bitField0_ I
         // 2d5: bipush 32
         // 2d7: ior
         // 2d8: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type.bitField0_ I
         // 2db: iload 3
         // 2dc: istore 5
         // 2de: iload 3
         // 2df: istore 6
         // 2e1: iload 3
         // 2e2: istore 7
         // 2e4: aload 0
         // 2e5: aload 1
         // 2e6: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readInt32 ()I
         // 2e9: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type.typeParameter_ I
         // 2ec: goto 024
         // 2ef: iload 3
         // 2f0: istore 5
         // 2f2: iload 3
         // 2f3: istore 6
         // 2f5: iload 3
         // 2f6: istore 7
         // 2f8: aload 0
         // 2f9: aload 0
         // 2fa: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type.bitField0_ I
         // 2fd: bipush 16
         // 2ff: ior
         // 300: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type.bitField0_ I
         // 303: iload 3
         // 304: istore 5
         // 306: iload 3
         // 307: istore 6
         // 309: iload 3
         // 30a: istore 7
         // 30c: aload 0
         // 30d: aload 1
         // 30e: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readInt32 ()I
         // 311: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type.className_ I
         // 314: goto 024
         // 317: aload 11
         // 319: astore 10
         // 31b: iload 3
         // 31c: istore 5
         // 31e: iload 3
         // 31f: istore 6
         // 321: iload 3
         // 322: istore 7
         // 324: aload 0
         // 325: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type.bitField0_ I
         // 328: bipush 4
         // 329: iand
         // 32a: bipush 4
         // 32b: if_icmpne 340
         // 32e: iload 3
         // 32f: istore 5
         // 331: iload 3
         // 332: istore 6
         // 334: iload 3
         // 335: istore 7
         // 337: aload 0
         // 338: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type.flexibleUpperBound_ Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;
         // 33b: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type.toBuilder ()Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type$Builder;
         // 33e: astore 10
         // 340: iload 3
         // 341: istore 5
         // 343: iload 3
         // 344: istore 6
         // 346: iload 3
         // 347: istore 7
         // 349: aload 1
         // 34a: getstatic kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type.PARSER Lkotlin/reflect/jvm/internal/impl/protobuf/Parser;
         // 34d: aload 2
         // 34e: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readMessage (Lkotlin/reflect/jvm/internal/impl/protobuf/Parser;Lkotlin/reflect/jvm/internal/impl/protobuf/ExtensionRegistryLite;)Lkotlin/reflect/jvm/internal/impl/protobuf/MessageLite;
         // 351: checkcast kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type
         // 354: astore 11
         // 356: iload 3
         // 357: istore 5
         // 359: iload 3
         // 35a: istore 6
         // 35c: iload 3
         // 35d: istore 7
         // 35f: aload 0
         // 360: aload 11
         // 362: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type.flexibleUpperBound_ Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;
         // 365: aload 10
         // 367: ifnull 38d
         // 36a: iload 3
         // 36b: istore 5
         // 36d: iload 3
         // 36e: istore 6
         // 370: iload 3
         // 371: istore 7
         // 373: aload 10
         // 375: aload 11
         // 377: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type$Builder.mergeFrom (Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;)Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type$Builder;
         // 37a: pop
         // 37b: iload 3
         // 37c: istore 5
         // 37e: iload 3
         // 37f: istore 6
         // 381: iload 3
         // 382: istore 7
         // 384: aload 0
         // 385: aload 10
         // 387: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type$Builder.buildPartial ()Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;
         // 38a: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type.flexibleUpperBound_ Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;
         // 38d: iload 3
         // 38e: istore 5
         // 390: iload 3
         // 391: istore 6
         // 393: iload 3
         // 394: istore 7
         // 396: aload 0
         // 397: aload 0
         // 398: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type.bitField0_ I
         // 39b: bipush 4
         // 39c: ior
         // 39d: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type.bitField0_ I
         // 3a0: goto 024
         // 3a3: iload 3
         // 3a4: istore 5
         // 3a6: iload 3
         // 3a7: istore 6
         // 3a9: iload 3
         // 3aa: istore 7
         // 3ac: aload 0
         // 3ad: aload 0
         // 3ae: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type.bitField0_ I
         // 3b1: bipush 2
         // 3b2: ior
         // 3b3: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type.bitField0_ I
         // 3b6: iload 3
         // 3b7: istore 5
         // 3b9: iload 3
         // 3ba: istore 6
         // 3bc: iload 3
         // 3bd: istore 7
         // 3bf: aload 0
         // 3c0: aload 1
         // 3c1: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readInt32 ()I
         // 3c4: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type.flexibleTypeCapabilitiesId_ I
         // 3c7: goto 024
         // 3ca: iload 3
         // 3cb: istore 5
         // 3cd: iload 3
         // 3ce: istore 6
         // 3d0: iload 3
         // 3d1: istore 7
         // 3d3: aload 0
         // 3d4: aload 0
         // 3d5: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type.bitField0_ I
         // 3d8: bipush 1
         // 3d9: ior
         // 3da: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type.bitField0_ I
         // 3dd: iload 3
         // 3de: istore 5
         // 3e0: iload 3
         // 3e1: istore 6
         // 3e3: iload 3
         // 3e4: istore 7
         // 3e6: aload 0
         // 3e7: aload 1
         // 3e8: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readBool ()Z
         // 3eb: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type.nullable_ Z
         // 3ee: goto 024
         // 3f1: iload 3
         // 3f2: istore 4
         // 3f4: iload 3
         // 3f5: bipush 1
         // 3f6: iand
         // 3f7: bipush 1
         // 3f8: if_icmpeq 42b
         // 3fb: iload 3
         // 3fc: istore 5
         // 3fe: iload 3
         // 3ff: istore 6
         // 401: iload 3
         // 402: istore 7
         // 404: new java/util/ArrayList
         // 407: astore 10
         // 409: iload 3
         // 40a: istore 5
         // 40c: iload 3
         // 40d: istore 6
         // 40f: iload 3
         // 410: istore 7
         // 412: aload 10
         // 414: invokespecial java/util/ArrayList.<init> ()V
         // 417: iload 3
         // 418: istore 5
         // 41a: iload 3
         // 41b: istore 6
         // 41d: iload 3
         // 41e: istore 7
         // 420: aload 0
         // 421: aload 10
         // 423: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type.argument_ Ljava/util/List;
         // 426: iload 3
         // 427: bipush 1
         // 428: ior
         // 429: istore 4
         // 42b: iload 4
         // 42d: istore 5
         // 42f: iload 4
         // 431: istore 6
         // 433: iload 4
         // 435: istore 7
         // 437: aload 0
         // 438: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type.argument_ Ljava/util/List;
         // 43b: aload 1
         // 43c: getstatic kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type$Argument.PARSER Lkotlin/reflect/jvm/internal/impl/protobuf/Parser;
         // 43f: aload 2
         // 440: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readMessage (Lkotlin/reflect/jvm/internal/impl/protobuf/Parser;Lkotlin/reflect/jvm/internal/impl/protobuf/ExtensionRegistryLite;)Lkotlin/reflect/jvm/internal/impl/protobuf/MessageLite;
         // 443: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
         // 448: pop
         // 449: iload 4
         // 44b: istore 3
         // 44c: goto 024
         // 44f: iload 3
         // 450: istore 5
         // 452: iload 3
         // 453: istore 6
         // 455: iload 3
         // 456: istore 7
         // 458: aload 0
         // 459: aload 0
         // 45a: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type.bitField0_ I
         // 45d: sipush 4096
         // 460: ior
         // 461: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type.bitField0_ I
         // 464: iload 3
         // 465: istore 5
         // 467: iload 3
         // 468: istore 6
         // 46a: iload 3
         // 46b: istore 7
         // 46d: aload 0
         // 46e: aload 1
         // 46f: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readInt32 ()I
         // 472: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type.flags_ I
         // 475: goto 024
         // 478: bipush 1
         // 479: istore 8
         // 47b: goto 024
         // 47e: iload 9
         // 480: ifne 024
         // 483: goto 478
         // 486: astore 1
         // 487: goto 4b4
         // 48a: astore 1
         // 48b: iload 6
         // 48d: istore 5
         // 48f: new kotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException
         // 492: astore 2
         // 493: iload 6
         // 495: istore 5
         // 497: aload 2
         // 498: aload 1
         // 499: invokevirtual java/io/IOException.getMessage ()Ljava/lang/String;
         // 49c: invokespecial kotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException.<init> (Ljava/lang/String;)V
         // 49f: iload 6
         // 4a1: istore 5
         // 4a3: aload 2
         // 4a4: aload 0
         // 4a5: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException.setUnfinishedMessage (Lkotlin/reflect/jvm/internal/impl/protobuf/MessageLite;)Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;
         // 4a8: athrow
         // 4a9: astore 1
         // 4aa: iload 7
         // 4ac: istore 5
         // 4ae: aload 1
         // 4af: aload 0
         // 4b0: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException.setUnfinishedMessage (Lkotlin/reflect/jvm/internal/impl/protobuf/MessageLite;)Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;
         // 4b3: athrow
         // 4b4: iload 5
         // 4b6: bipush 1
         // 4b7: iand
         // 4b8: bipush 1
         // 4b9: if_icmpne 4c7
         // 4bc: aload 0
         // 4bd: aload 0
         // 4be: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type.argument_ Ljava/util/List;
         // 4c1: invokestatic java/util/Collections.unmodifiableList (Ljava/util/List;)Ljava/util/List;
         // 4c4: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type.argument_ Ljava/util/List;
         // 4c7: aload 14
         // 4c9: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream.flush ()V
         // 4cc: aload 0
         // 4cd: aload 13
         // 4cf: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/ByteString$Output.toByteString ()Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 4d2: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type.unknownFields Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 4d5: goto 4e4
         // 4d8: astore 1
         // 4d9: aload 0
         // 4da: aload 13
         // 4dc: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/ByteString$Output.toByteString ()Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 4df: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type.unknownFields Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 4e2: aload 1
         // 4e3: athrow
         // 4e4: aload 0
         // 4e5: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type.makeExtensionsImmutable ()V
         // 4e8: aload 1
         // 4e9: athrow
         // 4ea: iload 3
         // 4eb: bipush 1
         // 4ec: iand
         // 4ed: bipush 1
         // 4ee: if_icmpne 4fc
         // 4f1: aload 0
         // 4f2: aload 0
         // 4f3: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type.argument_ Ljava/util/List;
         // 4f6: invokestatic java/util/Collections.unmodifiableList (Ljava/util/List;)Ljava/util/List;
         // 4f9: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type.argument_ Ljava/util/List;
         // 4fc: aload 14
         // 4fe: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream.flush ()V
         // 501: aload 0
         // 502: aload 13
         // 504: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/ByteString$Output.toByteString ()Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 507: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type.unknownFields Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 50a: goto 519
         // 50d: astore 1
         // 50e: aload 0
         // 50f: aload 13
         // 511: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/ByteString$Output.toByteString ()Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 514: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type.unknownFields Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 517: aload 1
         // 518: athrow
         // 519: aload 0
         // 51a: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type.makeExtensionsImmutable ()V
         // 51d: return
         // 51e: astore 2
         // 51f: goto 4cc
         // 522: astore 1
         // 523: goto 501
      }

      private Type(GeneratedMessageLite.ExtendableBuilder<ProtoBuf.Type, ?> var1) {
         super(var1);
         this.unknownFields = var1.getUnknownFields();
      }

      private Type(boolean var1) {
         this.unknownFields = ByteString.EMPTY;
      }

      public static ProtoBuf.Type getDefaultInstance() {
         return defaultInstance;
      }

      private void initFields() {
         this.argument_ = Collections.emptyList();
         this.nullable_ = false;
         this.flexibleTypeCapabilitiesId_ = 0;
         this.flexibleUpperBound_ = getDefaultInstance();
         this.flexibleUpperBoundId_ = 0;
         this.className_ = 0;
         this.typeParameter_ = 0;
         this.typeParameterName_ = 0;
         this.typeAliasName_ = 0;
         this.outerType_ = getDefaultInstance();
         this.outerTypeId_ = 0;
         this.abbreviatedType_ = getDefaultInstance();
         this.abbreviatedTypeId_ = 0;
         this.flags_ = 0;
      }

      public static ProtoBuf.Type.Builder newBuilder() {
         return ProtoBuf.Type.Builder.create();
      }

      public static ProtoBuf.Type.Builder newBuilder(ProtoBuf.Type var0) {
         return newBuilder().mergeFrom(var0);
      }

      public ProtoBuf.Type getAbbreviatedType() {
         return this.abbreviatedType_;
      }

      public int getAbbreviatedTypeId() {
         return this.abbreviatedTypeId_;
      }

      public ProtoBuf.Type.Argument getArgument(int var1) {
         return this.argument_.get(var1);
      }

      public int getArgumentCount() {
         return this.argument_.size();
      }

      public List<ProtoBuf.Type.Argument> getArgumentList() {
         return this.argument_;
      }

      public int getClassName() {
         return this.className_;
      }

      public ProtoBuf.Type getDefaultInstanceForType() {
         return defaultInstance;
      }

      public int getFlags() {
         return this.flags_;
      }

      public int getFlexibleTypeCapabilitiesId() {
         return this.flexibleTypeCapabilitiesId_;
      }

      public ProtoBuf.Type getFlexibleUpperBound() {
         return this.flexibleUpperBound_;
      }

      public int getFlexibleUpperBoundId() {
         return this.flexibleUpperBoundId_;
      }

      public boolean getNullable() {
         return this.nullable_;
      }

      public ProtoBuf.Type getOuterType() {
         return this.outerType_;
      }

      public int getOuterTypeId() {
         return this.outerTypeId_;
      }

      @Override
      public Parser<ProtoBuf.Type> getParserForType() {
         return PARSER;
      }

      @Override
      public int getSerializedSize() {
         int var1 = this.memoizedSerializedSize;
         if (var1 != -1) {
            return var1;
         } else {
            var1 = this.bitField0_;
            int var2 = 0;
            if ((var1 & 4096) == 4096) {
               var1 = CodedOutputStream.computeInt32Size(1, this.flags_) + 0;
            } else {
               var1 = 0;
            }

            while (var2 < this.argument_.size()) {
               var1 += CodedOutputStream.computeMessageSize(2, this.argument_.get(var2));
               var2++;
            }

            var2 = var1;
            if ((this.bitField0_ & 1) == 1) {
               var2 = var1 + CodedOutputStream.computeBoolSize(3, this.nullable_);
            }

            var1 = var2;
            if ((this.bitField0_ & 2) == 2) {
               var1 = var2 + CodedOutputStream.computeInt32Size(4, this.flexibleTypeCapabilitiesId_);
            }

            var2 = var1;
            if ((this.bitField0_ & 4) == 4) {
               var2 = var1 + CodedOutputStream.computeMessageSize(5, this.flexibleUpperBound_);
            }

            var1 = var2;
            if ((this.bitField0_ & 16) == 16) {
               var1 = var2 + CodedOutputStream.computeInt32Size(6, this.className_);
            }

            var2 = var1;
            if ((this.bitField0_ & 32) == 32) {
               var2 = var1 + CodedOutputStream.computeInt32Size(7, this.typeParameter_);
            }

            var1 = var2;
            if ((this.bitField0_ & 8) == 8) {
               var1 = var2 + CodedOutputStream.computeInt32Size(8, this.flexibleUpperBoundId_);
            }

            var2 = var1;
            if ((this.bitField0_ & 64) == 64) {
               var2 = var1 + CodedOutputStream.computeInt32Size(9, this.typeParameterName_);
            }

            var1 = var2;
            if ((this.bitField0_ & 256) == 256) {
               var1 = var2 + CodedOutputStream.computeMessageSize(10, this.outerType_);
            }

            var2 = var1;
            if ((this.bitField0_ & 512) == 512) {
               var2 = var1 + CodedOutputStream.computeInt32Size(11, this.outerTypeId_);
            }

            int var3 = var2;
            if ((this.bitField0_ & 128) == 128) {
               var3 = var2 + CodedOutputStream.computeInt32Size(12, this.typeAliasName_);
            }

            var1 = var3;
            if ((this.bitField0_ & 1024) == 1024) {
               var1 = var3 + CodedOutputStream.computeMessageSize(13, this.abbreviatedType_);
            }

            var2 = var1;
            if ((this.bitField0_ & 2048) == 2048) {
               var2 = var1 + CodedOutputStream.computeInt32Size(14, this.abbreviatedTypeId_);
            }

            var1 = var2 + this.extensionsSerializedSize() + this.unknownFields.size();
            this.memoizedSerializedSize = var1;
            return var1;
         }
      }

      public int getTypeAliasName() {
         return this.typeAliasName_;
      }

      public int getTypeParameter() {
         return this.typeParameter_;
      }

      public int getTypeParameterName() {
         return this.typeParameterName_;
      }

      public boolean hasAbbreviatedType() {
         boolean var1;
         if ((this.bitField0_ & 1024) == 1024) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean hasAbbreviatedTypeId() {
         boolean var1;
         if ((this.bitField0_ & 2048) == 2048) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean hasClassName() {
         boolean var1;
         if ((this.bitField0_ & 16) == 16) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean hasFlags() {
         boolean var1;
         if ((this.bitField0_ & 4096) == 4096) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean hasFlexibleTypeCapabilitiesId() {
         boolean var1;
         if ((this.bitField0_ & 2) == 2) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean hasFlexibleUpperBound() {
         boolean var1;
         if ((this.bitField0_ & 4) == 4) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean hasFlexibleUpperBoundId() {
         boolean var1;
         if ((this.bitField0_ & 8) == 8) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean hasNullable() {
         int var1 = this.bitField0_;
         boolean var2 = true;
         if ((var1 & 1) != 1) {
            var2 = false;
         }

         return var2;
      }

      public boolean hasOuterType() {
         boolean var1;
         if ((this.bitField0_ & 256) == 256) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean hasOuterTypeId() {
         boolean var1;
         if ((this.bitField0_ & 512) == 512) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean hasTypeAliasName() {
         boolean var1;
         if ((this.bitField0_ & 128) == 128) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean hasTypeParameter() {
         boolean var1;
         if ((this.bitField0_ & 32) == 32) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean hasTypeParameterName() {
         boolean var1;
         if ((this.bitField0_ & 64) == 64) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      @Override
      public final boolean isInitialized() {
         byte var1 = this.memoizedIsInitialized;
         if (var1 == 1) {
            return true;
         } else if (var1 == 0) {
            return false;
         } else {
            for (int var2 = 0; var2 < this.getArgumentCount(); var2++) {
               if (!this.getArgument(var2).isInitialized()) {
                  this.memoizedIsInitialized = 0;
                  return false;
               }
            }

            if (this.hasFlexibleUpperBound() && !this.getFlexibleUpperBound().isInitialized()) {
               this.memoizedIsInitialized = 0;
               return false;
            } else if (this.hasOuterType() && !this.getOuterType().isInitialized()) {
               this.memoizedIsInitialized = 0;
               return false;
            } else if (this.hasAbbreviatedType() && !this.getAbbreviatedType().isInitialized()) {
               this.memoizedIsInitialized = 0;
               return false;
            } else if (!this.extensionsAreInitialized()) {
               this.memoizedIsInitialized = 0;
               return false;
            } else {
               this.memoizedIsInitialized = 1;
               return true;
            }
         }
      }

      public ProtoBuf.Type.Builder newBuilderForType() {
         return newBuilder();
      }

      public ProtoBuf.Type.Builder toBuilder() {
         return newBuilder(this);
      }

      @Override
      public void writeTo(CodedOutputStream var1) throws IOException {
         this.getSerializedSize();
         GeneratedMessageLite.ExtendableMessage.ExtensionWriter var3 = this.newExtensionWriter();
         if ((this.bitField0_ & 4096) == 4096) {
            var1.writeInt32(1, this.flags_);
         }

         for (int var2 = 0; var2 < this.argument_.size(); var2++) {
            var1.writeMessage(2, this.argument_.get(var2));
         }

         if ((this.bitField0_ & 1) == 1) {
            var1.writeBool(3, this.nullable_);
         }

         if ((this.bitField0_ & 2) == 2) {
            var1.writeInt32(4, this.flexibleTypeCapabilitiesId_);
         }

         if ((this.bitField0_ & 4) == 4) {
            var1.writeMessage(5, this.flexibleUpperBound_);
         }

         if ((this.bitField0_ & 16) == 16) {
            var1.writeInt32(6, this.className_);
         }

         if ((this.bitField0_ & 32) == 32) {
            var1.writeInt32(7, this.typeParameter_);
         }

         if ((this.bitField0_ & 8) == 8) {
            var1.writeInt32(8, this.flexibleUpperBoundId_);
         }

         if ((this.bitField0_ & 64) == 64) {
            var1.writeInt32(9, this.typeParameterName_);
         }

         if ((this.bitField0_ & 256) == 256) {
            var1.writeMessage(10, this.outerType_);
         }

         if ((this.bitField0_ & 512) == 512) {
            var1.writeInt32(11, this.outerTypeId_);
         }

         if ((this.bitField0_ & 128) == 128) {
            var1.writeInt32(12, this.typeAliasName_);
         }

         if ((this.bitField0_ & 1024) == 1024) {
            var1.writeMessage(13, this.abbreviatedType_);
         }

         if ((this.bitField0_ & 2048) == 2048) {
            var1.writeInt32(14, this.abbreviatedTypeId_);
         }

         var3.writeUntil(200, var1);
         var1.writeRawBytes(this.unknownFields);
      }

      public static final class Argument extends GeneratedMessageLite implements ProtoBuf$Type$ArgumentOrBuilder {
         public static Parser<ProtoBuf.Type.Argument> PARSER = new AbstractParser<ProtoBuf.Type.Argument>() {
            public ProtoBuf.Type.Argument parsePartialFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws InvalidProtocolBufferException {
               return new ProtoBuf.Type.Argument(var1, var2);
            }
         };
         private static final ProtoBuf.Type.Argument defaultInstance;
         private int bitField0_;
         private byte memoizedIsInitialized = -1;
         private int memoizedSerializedSize = -1;
         private ProtoBuf.Type.Argument.Projection projection_;
         private int typeId_;
         private ProtoBuf.Type type_;
         private final ByteString unknownFields;

         static {
            ProtoBuf.Type.Argument var0 = new ProtoBuf.Type.Argument(true);
            defaultInstance = var0;
            var0.initFields();
         }

         private Argument(CodedInputStream param1, ExtensionRegistryLite param2) throws InvalidProtocolBufferException {
            // $VF: Couldn't be decompiled
            // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
            // java.lang.RuntimeException: parsing failure!
            //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
            //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
            //
            // Bytecode:
            // 000: aload 0
            // 001: invokespecial kotlin/reflect/jvm/internal/impl/protobuf/GeneratedMessageLite.<init> ()V
            // 004: aload 0
            // 005: bipush -1
            // 006: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type$Argument.memoizedIsInitialized B
            // 009: aload 0
            // 00a: bipush -1
            // 00b: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type$Argument.memoizedSerializedSize I
            // 00e: aload 0
            // 00f: invokespecial kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type$Argument.initFields ()V
            // 012: invokestatic kotlin/reflect/jvm/internal/impl/protobuf/ByteString.newOutput ()Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString$Output;
            // 015: astore 7
            // 017: aload 7
            // 019: bipush 1
            // 01a: invokestatic kotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream.newInstance (Ljava/io/OutputStream;I)Lkotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream;
            // 01d: astore 8
            // 01f: bipush 0
            // 020: istore 3
            // 021: iload 3
            // 022: ifne 132
            // 025: aload 1
            // 026: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readTag ()I
            // 029: istore 5
            // 02b: iload 5
            // 02d: ifeq 0ec
            // 030: iload 5
            // 032: bipush 8
            // 034: if_icmpeq 0b6
            // 037: iload 5
            // 039: bipush 18
            // 03b: if_icmpeq 06a
            // 03e: iload 5
            // 040: bipush 24
            // 042: if_icmpeq 055
            // 045: aload 0
            // 046: aload 1
            // 047: aload 8
            // 049: aload 2
            // 04a: iload 5
            // 04c: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type$Argument.parseUnknownField (Lkotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream;Lkotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream;Lkotlin/reflect/jvm/internal/impl/protobuf/ExtensionRegistryLite;I)Z
            // 04f: ifne 021
            // 052: goto 0ec
            // 055: aload 0
            // 056: aload 0
            // 057: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type$Argument.bitField0_ I
            // 05a: bipush 4
            // 05b: ior
            // 05c: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type$Argument.bitField0_ I
            // 05f: aload 0
            // 060: aload 1
            // 061: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readInt32 ()I
            // 064: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type$Argument.typeId_ I
            // 067: goto 021
            // 06a: aconst_null
            // 06b: astore 6
            // 06d: aload 0
            // 06e: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type$Argument.bitField0_ I
            // 071: bipush 2
            // 072: iand
            // 073: bipush 2
            // 074: if_icmpne 080
            // 077: aload 0
            // 078: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type$Argument.type_ Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;
            // 07b: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type.toBuilder ()Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type$Builder;
            // 07e: astore 6
            // 080: aload 1
            // 081: getstatic kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type.PARSER Lkotlin/reflect/jvm/internal/impl/protobuf/Parser;
            // 084: aload 2
            // 085: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readMessage (Lkotlin/reflect/jvm/internal/impl/protobuf/Parser;Lkotlin/reflect/jvm/internal/impl/protobuf/ExtensionRegistryLite;)Lkotlin/reflect/jvm/internal/impl/protobuf/MessageLite;
            // 088: checkcast kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type
            // 08b: astore 9
            // 08d: aload 0
            // 08e: aload 9
            // 090: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type$Argument.type_ Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;
            // 093: aload 6
            // 095: ifnull 0a9
            // 098: aload 6
            // 09a: aload 9
            // 09c: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type$Builder.mergeFrom (Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;)Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type$Builder;
            // 09f: pop
            // 0a0: aload 0
            // 0a1: aload 6
            // 0a3: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type$Builder.buildPartial ()Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;
            // 0a6: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type$Argument.type_ Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;
            // 0a9: aload 0
            // 0aa: aload 0
            // 0ab: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type$Argument.bitField0_ I
            // 0ae: bipush 2
            // 0af: ior
            // 0b0: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type$Argument.bitField0_ I
            // 0b3: goto 021
            // 0b6: aload 1
            // 0b7: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readEnum ()I
            // 0ba: istore 4
            // 0bc: iload 4
            // 0be: invokestatic kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type$Argument$Projection.valueOf (I)Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type$Argument$Projection;
            // 0c1: astore 6
            // 0c3: aload 6
            // 0c5: ifnonnull 0d9
            // 0c8: aload 8
            // 0ca: iload 5
            // 0cc: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream.writeRawVarint32 (I)V
            // 0cf: aload 8
            // 0d1: iload 4
            // 0d3: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream.writeRawVarint32 (I)V
            // 0d6: goto 021
            // 0d9: aload 0
            // 0da: aload 0
            // 0db: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type$Argument.bitField0_ I
            // 0de: bipush 1
            // 0df: ior
            // 0e0: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type$Argument.bitField0_ I
            // 0e3: aload 0
            // 0e4: aload 6
            // 0e6: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type$Argument.projection_ Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type$Argument$Projection;
            // 0e9: goto 021
            // 0ec: bipush 1
            // 0ed: istore 3
            // 0ee: goto 021
            // 0f1: astore 1
            // 0f2: goto 10f
            // 0f5: astore 2
            // 0f6: new kotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException
            // 0f9: astore 1
            // 0fa: aload 1
            // 0fb: aload 2
            // 0fc: invokevirtual java/io/IOException.getMessage ()Ljava/lang/String;
            // 0ff: invokespecial kotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException.<init> (Ljava/lang/String;)V
            // 102: aload 1
            // 103: aload 0
            // 104: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException.setUnfinishedMessage (Lkotlin/reflect/jvm/internal/impl/protobuf/MessageLite;)Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;
            // 107: athrow
            // 108: astore 1
            // 109: aload 1
            // 10a: aload 0
            // 10b: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException.setUnfinishedMessage (Lkotlin/reflect/jvm/internal/impl/protobuf/MessageLite;)Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;
            // 10e: athrow
            // 10f: aload 8
            // 111: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream.flush ()V
            // 114: aload 0
            // 115: aload 7
            // 117: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/ByteString$Output.toByteString ()Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
            // 11a: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type$Argument.unknownFields Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
            // 11d: goto 12c
            // 120: astore 1
            // 121: aload 0
            // 122: aload 7
            // 124: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/ByteString$Output.toByteString ()Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
            // 127: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type$Argument.unknownFields Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
            // 12a: aload 1
            // 12b: athrow
            // 12c: aload 0
            // 12d: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type$Argument.makeExtensionsImmutable ()V
            // 130: aload 1
            // 131: athrow
            // 132: aload 8
            // 134: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream.flush ()V
            // 137: aload 0
            // 138: aload 7
            // 13a: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/ByteString$Output.toByteString ()Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
            // 13d: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type$Argument.unknownFields Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
            // 140: goto 14f
            // 143: astore 1
            // 144: aload 0
            // 145: aload 7
            // 147: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/ByteString$Output.toByteString ()Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
            // 14a: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type$Argument.unknownFields Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
            // 14d: aload 1
            // 14e: athrow
            // 14f: aload 0
            // 150: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type$Argument.makeExtensionsImmutable ()V
            // 153: return
            // 154: astore 2
            // 155: goto 114
            // 158: astore 1
            // 159: goto 137
         }

         private Argument(GeneratedMessageLite.Builder var1) {
            super(var1);
            this.unknownFields = var1.getUnknownFields();
         }

         private Argument(boolean var1) {
            this.unknownFields = ByteString.EMPTY;
         }

         public static ProtoBuf.Type.Argument getDefaultInstance() {
            return defaultInstance;
         }

         private void initFields() {
            this.projection_ = ProtoBuf.Type.Argument.Projection.INV;
            this.type_ = ProtoBuf.Type.getDefaultInstance();
            this.typeId_ = 0;
         }

         public static ProtoBuf.Type.Argument.Builder newBuilder() {
            return ProtoBuf.Type.Argument.Builder.create();
         }

         public static ProtoBuf.Type.Argument.Builder newBuilder(ProtoBuf.Type.Argument var0) {
            return newBuilder().mergeFrom(var0);
         }

         public ProtoBuf.Type.Argument getDefaultInstanceForType() {
            return defaultInstance;
         }

         @Override
         public Parser<ProtoBuf.Type.Argument> getParserForType() {
            return PARSER;
         }

         public ProtoBuf.Type.Argument.Projection getProjection() {
            return this.projection_;
         }

         @Override
         public int getSerializedSize() {
            int var1 = this.memoizedSerializedSize;
            if (var1 != -1) {
               return var1;
            } else {
               int var2 = 0;
               if ((this.bitField0_ & 1) == 1) {
                  var2 = 0 + CodedOutputStream.computeEnumSize(1, this.projection_.getNumber());
               }

               var1 = var2;
               if ((this.bitField0_ & 2) == 2) {
                  var1 = var2 + CodedOutputStream.computeMessageSize(2, this.type_);
               }

               var2 = var1;
               if ((this.bitField0_ & 4) == 4) {
                  var2 = var1 + CodedOutputStream.computeInt32Size(3, this.typeId_);
               }

               var1 = var2 + this.unknownFields.size();
               this.memoizedSerializedSize = var1;
               return var1;
            }
         }

         public ProtoBuf.Type getType() {
            return this.type_;
         }

         public int getTypeId() {
            return this.typeId_;
         }

         public boolean hasProjection() {
            int var1 = this.bitField0_;
            boolean var2 = true;
            if ((var1 & 1) != 1) {
               var2 = false;
            }

            return var2;
         }

         public boolean hasType() {
            boolean var1;
            if ((this.bitField0_ & 2) == 2) {
               var1 = true;
            } else {
               var1 = false;
            }

            return var1;
         }

         public boolean hasTypeId() {
            boolean var1;
            if ((this.bitField0_ & 4) == 4) {
               var1 = true;
            } else {
               var1 = false;
            }

            return var1;
         }

         @Override
         public final boolean isInitialized() {
            byte var1 = this.memoizedIsInitialized;
            if (var1 == 1) {
               return true;
            } else if (var1 == 0) {
               return false;
            } else if (this.hasType() && !this.getType().isInitialized()) {
               this.memoizedIsInitialized = 0;
               return false;
            } else {
               this.memoizedIsInitialized = 1;
               return true;
            }
         }

         public ProtoBuf.Type.Argument.Builder newBuilderForType() {
            return newBuilder();
         }

         public ProtoBuf.Type.Argument.Builder toBuilder() {
            return newBuilder(this);
         }

         @Override
         public void writeTo(CodedOutputStream var1) throws IOException {
            this.getSerializedSize();
            if ((this.bitField0_ & 1) == 1) {
               var1.writeEnum(1, this.projection_.getNumber());
            }

            if ((this.bitField0_ & 2) == 2) {
               var1.writeMessage(2, this.type_);
            }

            if ((this.bitField0_ & 4) == 4) {
               var1.writeInt32(3, this.typeId_);
            }

            var1.writeRawBytes(this.unknownFields);
         }

         public static final class Builder
            extends GeneratedMessageLite.Builder<ProtoBuf.Type.Argument, ProtoBuf.Type.Argument.Builder>
            implements ProtoBuf$Type$ArgumentOrBuilder {
            private int bitField0_;
            private ProtoBuf.Type.Argument.Projection projection_ = ProtoBuf.Type.Argument.Projection.INV;
            private int typeId_;
            private ProtoBuf.Type type_ = ProtoBuf.Type.getDefaultInstance();

            private Builder() {
               this.maybeForceBuilderInitialization();
            }

            private static ProtoBuf.Type.Argument.Builder create() {
               return new ProtoBuf.Type.Argument.Builder();
            }

            private void maybeForceBuilderInitialization() {
            }

            public ProtoBuf.Type.Argument build() {
               ProtoBuf.Type.Argument var1 = this.buildPartial();
               if (var1.isInitialized()) {
                  return var1;
               } else {
                  throw newUninitializedMessageException(var1);
               }
            }

            public ProtoBuf.Type.Argument buildPartial() {
               ProtoBuf.Type.Argument var4 = new ProtoBuf.Type.Argument(this);
               int var3 = this.bitField0_;
               int var2 = 1;
               if ((var3 & 1) != 1) {
                  var2 = 0;
               }

               var4.projection_ = this.projection_;
               int var1 = var2;
               if ((var3 & 2) == 2) {
                  var1 = var2 | 2;
               }

               var4.type_ = this.type_;
               var2 = var1;
               if ((var3 & 4) == 4) {
                  var2 = var1 | 4;
               }

               var4.typeId_ = this.typeId_;
               var4.bitField0_ = var2;
               return var4;
            }

            public ProtoBuf.Type.Argument.Builder clone() {
               return create().mergeFrom(this.buildPartial());
            }

            public ProtoBuf.Type.Argument getDefaultInstanceForType() {
               return ProtoBuf.Type.Argument.getDefaultInstance();
            }

            public ProtoBuf.Type getType() {
               return this.type_;
            }

            public boolean hasType() {
               boolean var1;
               if ((this.bitField0_ & 2) == 2) {
                  var1 = true;
               } else {
                  var1 = false;
               }

               return var1;
            }

            @Override
            public final boolean isInitialized() {
               return !this.hasType() || this.getType().isInitialized();
            }

            public ProtoBuf.Type.Argument.Builder mergeFrom(ProtoBuf.Type.Argument var1) {
               if (var1 == ProtoBuf.Type.Argument.getDefaultInstance()) {
                  return this;
               } else {
                  if (var1.hasProjection()) {
                     this.setProjection(var1.getProjection());
                  }

                  if (var1.hasType()) {
                     this.mergeType(var1.getType());
                  }

                  if (var1.hasTypeId()) {
                     this.setTypeId(var1.getTypeId());
                  }

                  this.setUnknownFields(this.getUnknownFields().concat(var1.unknownFields));
                  return this;
               }
            }

            public ProtoBuf.Type.Argument.Builder mergeFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws IOException {
               Object var3 = null;

               label75: {
                  try {
                     var14 = ProtoBuf.Type.Argument.PARSER.parsePartialFrom(var1, var2);
                     break label75;
                  } catch (InvalidProtocolBufferException var11) {
                     var13 = var11;
                     var15 = (ProtoBuf.Type.Argument)var11.getUnfinishedMessage();
                  } finally {
                     ;
                  }

                  try {
                     throw var13;
                  } finally {
                     if (var15 != null) {
                        this.mergeFrom(var15);
                     }

                     throw var13;
                  }
               }

               if (var14 != null) {
                  this.mergeFrom(var14);
               }

               return this;
            }

            public ProtoBuf.Type.Argument.Builder mergeType(ProtoBuf.Type var1) {
               if ((this.bitField0_ & 2) == 2 && this.type_ != ProtoBuf.Type.getDefaultInstance()) {
                  this.type_ = ProtoBuf.Type.newBuilder(this.type_).mergeFrom(var1).buildPartial();
               } else {
                  this.type_ = var1;
               }

               this.bitField0_ |= 2;
               return this;
            }

            public ProtoBuf.Type.Argument.Builder setProjection(ProtoBuf.Type.Argument.Projection var1) {
               Objects.requireNonNull(var1);
               this.bitField0_ |= 1;
               this.projection_ = var1;
               return this;
            }

            public ProtoBuf.Type.Argument.Builder setTypeId(int var1) {
               this.bitField0_ |= 4;
               this.typeId_ = var1;
               return this;
            }
         }

         public static enum Projection implements Internal.EnumLite {
            IN,
            INV,
            OUT,
            STAR;

            private static final ProtoBuf.Type.Argument.Projection[] $VALUES;
            private static Internal.EnumLiteMap<ProtoBuf.Type.Argument.Projection> internalValueMap = new Internal.EnumLiteMap<ProtoBuf.Type.Argument.Projection>() {
               public ProtoBuf.Type.Argument.Projection findValueByNumber(int var1) {
                  return ProtoBuf.Type.Argument.Projection.valueOf(var1);
               }
            };
            private final int value;

            // $VF: Failed to inline enum fields
            // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
            static {
               ProtoBuf.Type.Argument.Projection var2 = new ProtoBuf.Type.Argument.Projection(0, 0);
               IN = var2;
               ProtoBuf.Type.Argument.Projection var0 = new ProtoBuf.Type.Argument.Projection(1, 1);
               OUT = var0;
               ProtoBuf.Type.Argument.Projection var1 = new ProtoBuf.Type.Argument.Projection(2, 2);
               INV = var1;
               ProtoBuf.Type.Argument.Projection var3 = new ProtoBuf.Type.Argument.Projection(3, 3);
               STAR = var3;
               $VALUES = new ProtoBuf.Type.Argument.Projection[]{var2, var0, var1, var3};
            }

            private Projection(int var3, int var4) {
               this.value = var4;
            }

            public static ProtoBuf.Type.Argument.Projection valueOf(int var0) {
               if (var0 != 0) {
                  if (var0 != 1) {
                     if (var0 != 2) {
                        return var0 != 3 ? null : STAR;
                     } else {
                        return INV;
                     }
                  } else {
                     return OUT;
                  }
               } else {
                  return IN;
               }
            }

            @Override
            public final int getNumber() {
               return this.value;
            }
         }
      }

      public static final class Builder extends GeneratedMessageLite.ExtendableBuilder<ProtoBuf.Type, ProtoBuf.Type.Builder> implements ProtoBuf$TypeOrBuilder {
         private int abbreviatedTypeId_;
         private ProtoBuf.Type abbreviatedType_;
         private List<ProtoBuf.Type.Argument> argument_ = Collections.emptyList();
         private int bitField0_;
         private int className_;
         private int flags_;
         private int flexibleTypeCapabilitiesId_;
         private int flexibleUpperBoundId_;
         private ProtoBuf.Type flexibleUpperBound_ = ProtoBuf.Type.getDefaultInstance();
         private boolean nullable_;
         private int outerTypeId_;
         private ProtoBuf.Type outerType_ = ProtoBuf.Type.getDefaultInstance();
         private int typeAliasName_;
         private int typeParameterName_;
         private int typeParameter_;

         private Builder() {
            this.abbreviatedType_ = ProtoBuf.Type.getDefaultInstance();
            this.maybeForceBuilderInitialization();
         }

         private static ProtoBuf.Type.Builder create() {
            return new ProtoBuf.Type.Builder();
         }

         private void ensureArgumentIsMutable() {
            if ((this.bitField0_ & 1) != 1) {
               this.argument_ = new ArrayList<>(this.argument_);
               this.bitField0_ |= 1;
            }
         }

         private void maybeForceBuilderInitialization() {
         }

         public ProtoBuf.Type build() {
            ProtoBuf.Type var1 = this.buildPartial();
            if (var1.isInitialized()) {
               return var1;
            } else {
               throw newUninitializedMessageException(var1);
            }
         }

         public ProtoBuf.Type buildPartial() {
            ProtoBuf.Type var4 = new ProtoBuf.Type(this);
            int var3 = this.bitField0_;
            int var2 = 1;
            if ((var3 & 1) == 1) {
               this.argument_ = Collections.unmodifiableList(this.argument_);
               this.bitField0_ &= -2;
            }

            var4.argument_ = this.argument_;
            if ((var3 & 2) != 2) {
               var2 = 0;
            }

            var4.nullable_ = this.nullable_;
            int var1 = var2;
            if ((var3 & 4) == 4) {
               var1 = var2 | 2;
            }

            var4.flexibleTypeCapabilitiesId_ = this.flexibleTypeCapabilitiesId_;
            var2 = var1;
            if ((var3 & 8) == 8) {
               var2 = var1 | 4;
            }

            var4.flexibleUpperBound_ = this.flexibleUpperBound_;
            var1 = var2;
            if ((var3 & 16) == 16) {
               var1 = var2 | 8;
            }

            var4.flexibleUpperBoundId_ = this.flexibleUpperBoundId_;
            var2 = var1;
            if ((var3 & 32) == 32) {
               var2 = var1 | 16;
            }

            var4.className_ = this.className_;
            var1 = var2;
            if ((var3 & 64) == 64) {
               var1 = var2 | 32;
            }

            var4.typeParameter_ = this.typeParameter_;
            var2 = var1;
            if ((var3 & 128) == 128) {
               var2 = var1 | 64;
            }

            var4.typeParameterName_ = this.typeParameterName_;
            var1 = var2;
            if ((var3 & 256) == 256) {
               var1 = var2 | 128;
            }

            var4.typeAliasName_ = this.typeAliasName_;
            var2 = var1;
            if ((var3 & 512) == 512) {
               var2 = var1 | 256;
            }

            var4.outerType_ = this.outerType_;
            var1 = var2;
            if ((var3 & 1024) == 1024) {
               var1 = var2 | 512;
            }

            var4.outerTypeId_ = this.outerTypeId_;
            var2 = var1;
            if ((var3 & 2048) == 2048) {
               var2 = var1 | 1024;
            }

            var4.abbreviatedType_ = this.abbreviatedType_;
            var1 = var2;
            if ((var3 & 4096) == 4096) {
               var1 = var2 | 2048;
            }

            var4.abbreviatedTypeId_ = this.abbreviatedTypeId_;
            var2 = var1;
            if ((var3 & 8192) == 8192) {
               var2 = var1 | 4096;
            }

            var4.flags_ = this.flags_;
            var4.bitField0_ = var2;
            return var4;
         }

         public ProtoBuf.Type.Builder clone() {
            return create().mergeFrom(this.buildPartial());
         }

         public ProtoBuf.Type getAbbreviatedType() {
            return this.abbreviatedType_;
         }

         public ProtoBuf.Type.Argument getArgument(int var1) {
            return this.argument_.get(var1);
         }

         public int getArgumentCount() {
            return this.argument_.size();
         }

         public ProtoBuf.Type getDefaultInstanceForType() {
            return ProtoBuf.Type.getDefaultInstance();
         }

         public ProtoBuf.Type getFlexibleUpperBound() {
            return this.flexibleUpperBound_;
         }

         public ProtoBuf.Type getOuterType() {
            return this.outerType_;
         }

         public boolean hasAbbreviatedType() {
            boolean var1;
            if ((this.bitField0_ & 2048) == 2048) {
               var1 = true;
            } else {
               var1 = false;
            }

            return var1;
         }

         public boolean hasFlexibleUpperBound() {
            boolean var1;
            if ((this.bitField0_ & 8) == 8) {
               var1 = true;
            } else {
               var1 = false;
            }

            return var1;
         }

         public boolean hasOuterType() {
            boolean var1;
            if ((this.bitField0_ & 512) == 512) {
               var1 = true;
            } else {
               var1 = false;
            }

            return var1;
         }

         @Override
         public final boolean isInitialized() {
            for (int var1 = 0; var1 < this.getArgumentCount(); var1++) {
               if (!this.getArgument(var1).isInitialized()) {
                  return false;
               }
            }

            if (this.hasFlexibleUpperBound() && !this.getFlexibleUpperBound().isInitialized()) {
               return false;
            } else if (this.hasOuterType() && !this.getOuterType().isInitialized()) {
               return false;
            } else {
               return this.hasAbbreviatedType() && !this.getAbbreviatedType().isInitialized() ? false : this.extensionsAreInitialized();
            }
         }

         public ProtoBuf.Type.Builder mergeAbbreviatedType(ProtoBuf.Type var1) {
            if ((this.bitField0_ & 2048) == 2048 && this.abbreviatedType_ != ProtoBuf.Type.getDefaultInstance()) {
               this.abbreviatedType_ = ProtoBuf.Type.newBuilder(this.abbreviatedType_).mergeFrom(var1).buildPartial();
            } else {
               this.abbreviatedType_ = var1;
            }

            this.bitField0_ |= 2048;
            return this;
         }

         public ProtoBuf.Type.Builder mergeFlexibleUpperBound(ProtoBuf.Type var1) {
            if ((this.bitField0_ & 8) == 8 && this.flexibleUpperBound_ != ProtoBuf.Type.getDefaultInstance()) {
               this.flexibleUpperBound_ = ProtoBuf.Type.newBuilder(this.flexibleUpperBound_).mergeFrom(var1).buildPartial();
            } else {
               this.flexibleUpperBound_ = var1;
            }

            this.bitField0_ |= 8;
            return this;
         }

         public ProtoBuf.Type.Builder mergeFrom(ProtoBuf.Type var1) {
            if (var1 == ProtoBuf.Type.getDefaultInstance()) {
               return this;
            } else {
               if (!var1.argument_.isEmpty()) {
                  if (this.argument_.isEmpty()) {
                     this.argument_ = var1.argument_;
                     this.bitField0_ &= -2;
                  } else {
                     this.ensureArgumentIsMutable();
                     this.argument_.addAll(var1.argument_);
                  }
               }

               if (var1.hasNullable()) {
                  this.setNullable(var1.getNullable());
               }

               if (var1.hasFlexibleTypeCapabilitiesId()) {
                  this.setFlexibleTypeCapabilitiesId(var1.getFlexibleTypeCapabilitiesId());
               }

               if (var1.hasFlexibleUpperBound()) {
                  this.mergeFlexibleUpperBound(var1.getFlexibleUpperBound());
               }

               if (var1.hasFlexibleUpperBoundId()) {
                  this.setFlexibleUpperBoundId(var1.getFlexibleUpperBoundId());
               }

               if (var1.hasClassName()) {
                  this.setClassName(var1.getClassName());
               }

               if (var1.hasTypeParameter()) {
                  this.setTypeParameter(var1.getTypeParameter());
               }

               if (var1.hasTypeParameterName()) {
                  this.setTypeParameterName(var1.getTypeParameterName());
               }

               if (var1.hasTypeAliasName()) {
                  this.setTypeAliasName(var1.getTypeAliasName());
               }

               if (var1.hasOuterType()) {
                  this.mergeOuterType(var1.getOuterType());
               }

               if (var1.hasOuterTypeId()) {
                  this.setOuterTypeId(var1.getOuterTypeId());
               }

               if (var1.hasAbbreviatedType()) {
                  this.mergeAbbreviatedType(var1.getAbbreviatedType());
               }

               if (var1.hasAbbreviatedTypeId()) {
                  this.setAbbreviatedTypeId(var1.getAbbreviatedTypeId());
               }

               if (var1.hasFlags()) {
                  this.setFlags(var1.getFlags());
               }

               this.mergeExtensionFields(var1);
               this.setUnknownFields(this.getUnknownFields().concat(var1.unknownFields));
               return this;
            }
         }

         public ProtoBuf.Type.Builder mergeFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws IOException {
            Object var3 = null;

            label75: {
               try {
                  var14 = ProtoBuf.Type.PARSER.parsePartialFrom(var1, var2);
                  break label75;
               } catch (InvalidProtocolBufferException var11) {
                  var13 = var11;
                  var15 = (ProtoBuf.Type)var11.getUnfinishedMessage();
               } finally {
                  ;
               }

               try {
                  throw var13;
               } finally {
                  if (var15 != null) {
                     this.mergeFrom(var15);
                  }

                  throw var13;
               }
            }

            if (var14 != null) {
               this.mergeFrom(var14);
            }

            return this;
         }

         public ProtoBuf.Type.Builder mergeOuterType(ProtoBuf.Type var1) {
            if ((this.bitField0_ & 512) == 512 && this.outerType_ != ProtoBuf.Type.getDefaultInstance()) {
               this.outerType_ = ProtoBuf.Type.newBuilder(this.outerType_).mergeFrom(var1).buildPartial();
            } else {
               this.outerType_ = var1;
            }

            this.bitField0_ |= 512;
            return this;
         }

         public ProtoBuf.Type.Builder setAbbreviatedTypeId(int var1) {
            this.bitField0_ |= 4096;
            this.abbreviatedTypeId_ = var1;
            return this;
         }

         public ProtoBuf.Type.Builder setClassName(int var1) {
            this.bitField0_ |= 32;
            this.className_ = var1;
            return this;
         }

         public ProtoBuf.Type.Builder setFlags(int var1) {
            this.bitField0_ |= 8192;
            this.flags_ = var1;
            return this;
         }

         public ProtoBuf.Type.Builder setFlexibleTypeCapabilitiesId(int var1) {
            this.bitField0_ |= 4;
            this.flexibleTypeCapabilitiesId_ = var1;
            return this;
         }

         public ProtoBuf.Type.Builder setFlexibleUpperBoundId(int var1) {
            this.bitField0_ |= 16;
            this.flexibleUpperBoundId_ = var1;
            return this;
         }

         public ProtoBuf.Type.Builder setNullable(boolean var1) {
            this.bitField0_ |= 2;
            this.nullable_ = var1;
            return this;
         }

         public ProtoBuf.Type.Builder setOuterTypeId(int var1) {
            this.bitField0_ |= 1024;
            this.outerTypeId_ = var1;
            return this;
         }

         public ProtoBuf.Type.Builder setTypeAliasName(int var1) {
            this.bitField0_ |= 256;
            this.typeAliasName_ = var1;
            return this;
         }

         public ProtoBuf.Type.Builder setTypeParameter(int var1) {
            this.bitField0_ |= 64;
            this.typeParameter_ = var1;
            return this;
         }

         public ProtoBuf.Type.Builder setTypeParameterName(int var1) {
            this.bitField0_ |= 128;
            this.typeParameterName_ = var1;
            return this;
         }
      }
   }

   public static final class TypeAlias extends GeneratedMessageLite.ExtendableMessage<ProtoBuf.TypeAlias> implements ProtoBuf$TypeAliasOrBuilder {
      public static Parser<ProtoBuf.TypeAlias> PARSER = new AbstractParser<ProtoBuf.TypeAlias>() {
         public ProtoBuf.TypeAlias parsePartialFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws InvalidProtocolBufferException {
            return new ProtoBuf.TypeAlias(var1, var2);
         }
      };
      private static final ProtoBuf.TypeAlias defaultInstance;
      private List<ProtoBuf.Annotation> annotation_;
      private int bitField0_;
      private int expandedTypeId_;
      private ProtoBuf.Type expandedType_;
      private int flags_;
      private byte memoizedIsInitialized = -1;
      private int memoizedSerializedSize = -1;
      private int name_;
      private List<ProtoBuf.TypeParameter> typeParameter_;
      private int underlyingTypeId_;
      private ProtoBuf.Type underlyingType_;
      private final ByteString unknownFields;
      private List<Integer> versionRequirement_;

      static {
         ProtoBuf.TypeAlias var0 = new ProtoBuf.TypeAlias(true);
         defaultInstance = var0;
         var0.initFields();
      }

      private TypeAlias(CodedInputStream param1, ExtensionRegistryLite param2) throws InvalidProtocolBufferException {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         // java.lang.RuntimeException: parsing failure!
         //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
         //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
         //
         // Bytecode:
         // 000: aload 0
         // 001: invokespecial kotlin/reflect/jvm/internal/impl/protobuf/GeneratedMessageLite$ExtendableMessage.<init> ()V
         // 004: aload 0
         // 005: bipush -1
         // 006: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeAlias.memoizedIsInitialized B
         // 009: aload 0
         // 00a: bipush -1
         // 00b: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeAlias.memoizedSerializedSize I
         // 00e: aload 0
         // 00f: invokespecial kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeAlias.initFields ()V
         // 012: invokestatic kotlin/reflect/jvm/internal/impl/protobuf/ByteString.newOutput ()Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString$Output;
         // 015: astore 13
         // 017: aload 13
         // 019: bipush 1
         // 01a: invokestatic kotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream.newInstance (Ljava/io/OutputStream;I)Lkotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream;
         // 01d: astore 14
         // 01f: bipush 0
         // 020: istore 8
         // 022: bipush 0
         // 023: istore 3
         // 024: iload 8
         // 026: ifne 4e7
         // 029: iload 3
         // 02a: istore 4
         // 02c: iload 3
         // 02d: istore 5
         // 02f: iload 3
         // 030: istore 6
         // 032: aload 1
         // 033: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readTag ()I
         // 036: istore 7
         // 038: aconst_null
         // 039: astore 12
         // 03b: aconst_null
         // 03c: astore 11
         // 03e: iload 7
         // 040: lookupswitch 100 11 0 1031 8 992 16 953 26 859 34 719 40 679 50 540 56 500 66 400 248 301 250 124
         // 0a4: iload 3
         // 0a5: istore 4
         // 0a7: iload 3
         // 0a8: istore 5
         // 0aa: iload 3
         // 0ab: istore 6
         // 0ad: aload 0
         // 0ae: aload 1
         // 0af: aload 14
         // 0b1: aload 2
         // 0b2: iload 7
         // 0b4: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeAlias.parseUnknownField (Lkotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream;Lkotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream;Lkotlin/reflect/jvm/internal/impl/protobuf/ExtensionRegistryLite;I)Z
         // 0b7: istore 10
         // 0b9: goto 44d
         // 0bc: iload 3
         // 0bd: istore 4
         // 0bf: iload 3
         // 0c0: istore 5
         // 0c2: iload 3
         // 0c3: istore 6
         // 0c5: aload 1
         // 0c6: aload 1
         // 0c7: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readRawVarint32 ()I
         // 0ca: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.pushLimit (I)I
         // 0cd: istore 9
         // 0cf: iload 3
         // 0d0: istore 7
         // 0d2: iload 3
         // 0d3: sipush 256
         // 0d6: iand
         // 0d7: sipush 256
         // 0da: if_icmpeq 122
         // 0dd: iload 3
         // 0de: istore 7
         // 0e0: iload 3
         // 0e1: istore 4
         // 0e3: iload 3
         // 0e4: istore 5
         // 0e6: iload 3
         // 0e7: istore 6
         // 0e9: aload 1
         // 0ea: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.getBytesUntilLimit ()I
         // 0ed: ifle 122
         // 0f0: iload 3
         // 0f1: istore 4
         // 0f3: iload 3
         // 0f4: istore 5
         // 0f6: iload 3
         // 0f7: istore 6
         // 0f9: new java/util/ArrayList
         // 0fc: astore 11
         // 0fe: iload 3
         // 0ff: istore 4
         // 101: iload 3
         // 102: istore 5
         // 104: iload 3
         // 105: istore 6
         // 107: aload 11
         // 109: invokespecial java/util/ArrayList.<init> ()V
         // 10c: iload 3
         // 10d: istore 4
         // 10f: iload 3
         // 110: istore 5
         // 112: iload 3
         // 113: istore 6
         // 115: aload 0
         // 116: aload 11
         // 118: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeAlias.versionRequirement_ Ljava/util/List;
         // 11b: iload 3
         // 11c: sipush 256
         // 11f: ior
         // 120: istore 7
         // 122: iload 7
         // 124: istore 4
         // 126: iload 7
         // 128: istore 5
         // 12a: iload 7
         // 12c: istore 6
         // 12e: aload 1
         // 12f: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.getBytesUntilLimit ()I
         // 132: ifle 155
         // 135: iload 7
         // 137: istore 4
         // 139: iload 7
         // 13b: istore 5
         // 13d: iload 7
         // 13f: istore 6
         // 141: aload 0
         // 142: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeAlias.versionRequirement_ Ljava/util/List;
         // 145: aload 1
         // 146: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readInt32 ()I
         // 149: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
         // 14c: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
         // 151: pop
         // 152: goto 122
         // 155: iload 7
         // 157: istore 4
         // 159: iload 7
         // 15b: istore 5
         // 15d: iload 7
         // 15f: istore 6
         // 161: aload 1
         // 162: iload 9
         // 164: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.popLimit (I)V
         // 167: iload 7
         // 169: istore 3
         // 16a: goto 024
         // 16d: iload 3
         // 16e: istore 7
         // 170: iload 3
         // 171: sipush 256
         // 174: iand
         // 175: sipush 256
         // 178: if_icmpeq 1ad
         // 17b: iload 3
         // 17c: istore 4
         // 17e: iload 3
         // 17f: istore 5
         // 181: iload 3
         // 182: istore 6
         // 184: new java/util/ArrayList
         // 187: astore 11
         // 189: iload 3
         // 18a: istore 4
         // 18c: iload 3
         // 18d: istore 5
         // 18f: iload 3
         // 190: istore 6
         // 192: aload 11
         // 194: invokespecial java/util/ArrayList.<init> ()V
         // 197: iload 3
         // 198: istore 4
         // 19a: iload 3
         // 19b: istore 5
         // 19d: iload 3
         // 19e: istore 6
         // 1a0: aload 0
         // 1a1: aload 11
         // 1a3: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeAlias.versionRequirement_ Ljava/util/List;
         // 1a6: iload 3
         // 1a7: sipush 256
         // 1aa: ior
         // 1ab: istore 7
         // 1ad: iload 7
         // 1af: istore 4
         // 1b1: iload 7
         // 1b3: istore 5
         // 1b5: iload 7
         // 1b7: istore 6
         // 1b9: aload 0
         // 1ba: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeAlias.versionRequirement_ Ljava/util/List;
         // 1bd: aload 1
         // 1be: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readInt32 ()I
         // 1c1: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
         // 1c4: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
         // 1c9: pop
         // 1ca: iload 7
         // 1cc: istore 3
         // 1cd: goto 024
         // 1d0: iload 3
         // 1d1: istore 7
         // 1d3: iload 3
         // 1d4: sipush 128
         // 1d7: iand
         // 1d8: sipush 128
         // 1db: if_icmpeq 210
         // 1de: iload 3
         // 1df: istore 4
         // 1e1: iload 3
         // 1e2: istore 5
         // 1e4: iload 3
         // 1e5: istore 6
         // 1e7: new java/util/ArrayList
         // 1ea: astore 11
         // 1ec: iload 3
         // 1ed: istore 4
         // 1ef: iload 3
         // 1f0: istore 5
         // 1f2: iload 3
         // 1f3: istore 6
         // 1f5: aload 11
         // 1f7: invokespecial java/util/ArrayList.<init> ()V
         // 1fa: iload 3
         // 1fb: istore 4
         // 1fd: iload 3
         // 1fe: istore 5
         // 200: iload 3
         // 201: istore 6
         // 203: aload 0
         // 204: aload 11
         // 206: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeAlias.annotation_ Ljava/util/List;
         // 209: iload 3
         // 20a: sipush 128
         // 20d: ior
         // 20e: istore 7
         // 210: iload 7
         // 212: istore 4
         // 214: iload 7
         // 216: istore 5
         // 218: iload 7
         // 21a: istore 6
         // 21c: aload 0
         // 21d: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeAlias.annotation_ Ljava/util/List;
         // 220: aload 1
         // 221: getstatic kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation.PARSER Lkotlin/reflect/jvm/internal/impl/protobuf/Parser;
         // 224: aload 2
         // 225: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readMessage (Lkotlin/reflect/jvm/internal/impl/protobuf/Parser;Lkotlin/reflect/jvm/internal/impl/protobuf/ExtensionRegistryLite;)Lkotlin/reflect/jvm/internal/impl/protobuf/MessageLite;
         // 228: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
         // 22d: pop
         // 22e: iload 7
         // 230: istore 3
         // 231: goto 024
         // 234: iload 3
         // 235: istore 4
         // 237: iload 3
         // 238: istore 5
         // 23a: iload 3
         // 23b: istore 6
         // 23d: aload 0
         // 23e: aload 0
         // 23f: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeAlias.bitField0_ I
         // 242: bipush 32
         // 244: ior
         // 245: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeAlias.bitField0_ I
         // 248: iload 3
         // 249: istore 4
         // 24b: iload 3
         // 24c: istore 5
         // 24e: iload 3
         // 24f: istore 6
         // 251: aload 0
         // 252: aload 1
         // 253: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readInt32 ()I
         // 256: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeAlias.expandedTypeId_ I
         // 259: goto 024
         // 25c: iload 3
         // 25d: istore 4
         // 25f: iload 3
         // 260: istore 5
         // 262: iload 3
         // 263: istore 6
         // 265: aload 0
         // 266: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeAlias.bitField0_ I
         // 269: bipush 16
         // 26b: iand
         // 26c: bipush 16
         // 26e: if_icmpne 283
         // 271: iload 3
         // 272: istore 4
         // 274: iload 3
         // 275: istore 5
         // 277: iload 3
         // 278: istore 6
         // 27a: aload 0
         // 27b: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeAlias.expandedType_ Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;
         // 27e: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type.toBuilder ()Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type$Builder;
         // 281: astore 11
         // 283: iload 3
         // 284: istore 4
         // 286: iload 3
         // 287: istore 5
         // 289: iload 3
         // 28a: istore 6
         // 28c: aload 1
         // 28d: getstatic kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type.PARSER Lkotlin/reflect/jvm/internal/impl/protobuf/Parser;
         // 290: aload 2
         // 291: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readMessage (Lkotlin/reflect/jvm/internal/impl/protobuf/Parser;Lkotlin/reflect/jvm/internal/impl/protobuf/ExtensionRegistryLite;)Lkotlin/reflect/jvm/internal/impl/protobuf/MessageLite;
         // 294: checkcast kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type
         // 297: astore 12
         // 299: iload 3
         // 29a: istore 4
         // 29c: iload 3
         // 29d: istore 5
         // 29f: iload 3
         // 2a0: istore 6
         // 2a2: aload 0
         // 2a3: aload 12
         // 2a5: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeAlias.expandedType_ Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;
         // 2a8: aload 11
         // 2aa: ifnull 2d0
         // 2ad: iload 3
         // 2ae: istore 4
         // 2b0: iload 3
         // 2b1: istore 5
         // 2b3: iload 3
         // 2b4: istore 6
         // 2b6: aload 11
         // 2b8: aload 12
         // 2ba: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type$Builder.mergeFrom (Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;)Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type$Builder;
         // 2bd: pop
         // 2be: iload 3
         // 2bf: istore 4
         // 2c1: iload 3
         // 2c2: istore 5
         // 2c4: iload 3
         // 2c5: istore 6
         // 2c7: aload 0
         // 2c8: aload 11
         // 2ca: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type$Builder.buildPartial ()Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;
         // 2cd: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeAlias.expandedType_ Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;
         // 2d0: iload 3
         // 2d1: istore 4
         // 2d3: iload 3
         // 2d4: istore 5
         // 2d6: iload 3
         // 2d7: istore 6
         // 2d9: aload 0
         // 2da: aload 0
         // 2db: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeAlias.bitField0_ I
         // 2de: bipush 16
         // 2e0: ior
         // 2e1: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeAlias.bitField0_ I
         // 2e4: goto 024
         // 2e7: iload 3
         // 2e8: istore 4
         // 2ea: iload 3
         // 2eb: istore 5
         // 2ed: iload 3
         // 2ee: istore 6
         // 2f0: aload 0
         // 2f1: aload 0
         // 2f2: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeAlias.bitField0_ I
         // 2f5: bipush 8
         // 2f7: ior
         // 2f8: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeAlias.bitField0_ I
         // 2fb: iload 3
         // 2fc: istore 4
         // 2fe: iload 3
         // 2ff: istore 5
         // 301: iload 3
         // 302: istore 6
         // 304: aload 0
         // 305: aload 1
         // 306: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readInt32 ()I
         // 309: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeAlias.underlyingTypeId_ I
         // 30c: goto 024
         // 30f: aload 12
         // 311: astore 11
         // 313: iload 3
         // 314: istore 4
         // 316: iload 3
         // 317: istore 5
         // 319: iload 3
         // 31a: istore 6
         // 31c: aload 0
         // 31d: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeAlias.bitField0_ I
         // 320: bipush 4
         // 321: iand
         // 322: bipush 4
         // 323: if_icmpne 338
         // 326: iload 3
         // 327: istore 4
         // 329: iload 3
         // 32a: istore 5
         // 32c: iload 3
         // 32d: istore 6
         // 32f: aload 0
         // 330: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeAlias.underlyingType_ Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;
         // 333: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type.toBuilder ()Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type$Builder;
         // 336: astore 11
         // 338: iload 3
         // 339: istore 4
         // 33b: iload 3
         // 33c: istore 5
         // 33e: iload 3
         // 33f: istore 6
         // 341: aload 1
         // 342: getstatic kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type.PARSER Lkotlin/reflect/jvm/internal/impl/protobuf/Parser;
         // 345: aload 2
         // 346: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readMessage (Lkotlin/reflect/jvm/internal/impl/protobuf/Parser;Lkotlin/reflect/jvm/internal/impl/protobuf/ExtensionRegistryLite;)Lkotlin/reflect/jvm/internal/impl/protobuf/MessageLite;
         // 349: checkcast kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type
         // 34c: astore 12
         // 34e: iload 3
         // 34f: istore 4
         // 351: iload 3
         // 352: istore 5
         // 354: iload 3
         // 355: istore 6
         // 357: aload 0
         // 358: aload 12
         // 35a: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeAlias.underlyingType_ Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;
         // 35d: aload 11
         // 35f: ifnull 385
         // 362: iload 3
         // 363: istore 4
         // 365: iload 3
         // 366: istore 5
         // 368: iload 3
         // 369: istore 6
         // 36b: aload 11
         // 36d: aload 12
         // 36f: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type$Builder.mergeFrom (Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;)Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type$Builder;
         // 372: pop
         // 373: iload 3
         // 374: istore 4
         // 376: iload 3
         // 377: istore 5
         // 379: iload 3
         // 37a: istore 6
         // 37c: aload 0
         // 37d: aload 11
         // 37f: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type$Builder.buildPartial ()Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;
         // 382: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeAlias.underlyingType_ Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;
         // 385: iload 3
         // 386: istore 4
         // 388: iload 3
         // 389: istore 5
         // 38b: iload 3
         // 38c: istore 6
         // 38e: aload 0
         // 38f: aload 0
         // 390: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeAlias.bitField0_ I
         // 393: bipush 4
         // 394: ior
         // 395: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeAlias.bitField0_ I
         // 398: goto 024
         // 39b: iload 3
         // 39c: istore 7
         // 39e: iload 3
         // 39f: bipush 4
         // 3a0: iand
         // 3a1: bipush 4
         // 3a2: if_icmpeq 3d5
         // 3a5: iload 3
         // 3a6: istore 4
         // 3a8: iload 3
         // 3a9: istore 5
         // 3ab: iload 3
         // 3ac: istore 6
         // 3ae: new java/util/ArrayList
         // 3b1: astore 11
         // 3b3: iload 3
         // 3b4: istore 4
         // 3b6: iload 3
         // 3b7: istore 5
         // 3b9: iload 3
         // 3ba: istore 6
         // 3bc: aload 11
         // 3be: invokespecial java/util/ArrayList.<init> ()V
         // 3c1: iload 3
         // 3c2: istore 4
         // 3c4: iload 3
         // 3c5: istore 5
         // 3c7: iload 3
         // 3c8: istore 6
         // 3ca: aload 0
         // 3cb: aload 11
         // 3cd: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeAlias.typeParameter_ Ljava/util/List;
         // 3d0: iload 3
         // 3d1: bipush 4
         // 3d2: ior
         // 3d3: istore 7
         // 3d5: iload 7
         // 3d7: istore 4
         // 3d9: iload 7
         // 3db: istore 5
         // 3dd: iload 7
         // 3df: istore 6
         // 3e1: aload 0
         // 3e2: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeAlias.typeParameter_ Ljava/util/List;
         // 3e5: aload 1
         // 3e6: getstatic kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeParameter.PARSER Lkotlin/reflect/jvm/internal/impl/protobuf/Parser;
         // 3e9: aload 2
         // 3ea: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readMessage (Lkotlin/reflect/jvm/internal/impl/protobuf/Parser;Lkotlin/reflect/jvm/internal/impl/protobuf/ExtensionRegistryLite;)Lkotlin/reflect/jvm/internal/impl/protobuf/MessageLite;
         // 3ed: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
         // 3f2: pop
         // 3f3: iload 7
         // 3f5: istore 3
         // 3f6: goto 024
         // 3f9: iload 3
         // 3fa: istore 4
         // 3fc: iload 3
         // 3fd: istore 5
         // 3ff: iload 3
         // 400: istore 6
         // 402: aload 0
         // 403: aload 0
         // 404: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeAlias.bitField0_ I
         // 407: bipush 2
         // 408: ior
         // 409: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeAlias.bitField0_ I
         // 40c: iload 3
         // 40d: istore 4
         // 40f: iload 3
         // 410: istore 5
         // 412: iload 3
         // 413: istore 6
         // 415: aload 0
         // 416: aload 1
         // 417: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readInt32 ()I
         // 41a: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeAlias.name_ I
         // 41d: goto 024
         // 420: iload 3
         // 421: istore 4
         // 423: iload 3
         // 424: istore 5
         // 426: iload 3
         // 427: istore 6
         // 429: aload 0
         // 42a: aload 0
         // 42b: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeAlias.bitField0_ I
         // 42e: bipush 1
         // 42f: ior
         // 430: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeAlias.bitField0_ I
         // 433: iload 3
         // 434: istore 4
         // 436: iload 3
         // 437: istore 5
         // 439: iload 3
         // 43a: istore 6
         // 43c: aload 0
         // 43d: aload 1
         // 43e: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readInt32 ()I
         // 441: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeAlias.flags_ I
         // 444: goto 024
         // 447: bipush 1
         // 448: istore 8
         // 44a: goto 024
         // 44d: iload 10
         // 44f: ifne 024
         // 452: goto 447
         // 455: astore 1
         // 456: goto 483
         // 459: astore 2
         // 45a: iload 5
         // 45c: istore 4
         // 45e: new kotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException
         // 461: astore 1
         // 462: iload 5
         // 464: istore 4
         // 466: aload 1
         // 467: aload 2
         // 468: invokevirtual java/io/IOException.getMessage ()Ljava/lang/String;
         // 46b: invokespecial kotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException.<init> (Ljava/lang/String;)V
         // 46e: iload 5
         // 470: istore 4
         // 472: aload 1
         // 473: aload 0
         // 474: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException.setUnfinishedMessage (Lkotlin/reflect/jvm/internal/impl/protobuf/MessageLite;)Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;
         // 477: athrow
         // 478: astore 1
         // 479: iload 6
         // 47b: istore 4
         // 47d: aload 1
         // 47e: aload 0
         // 47f: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException.setUnfinishedMessage (Lkotlin/reflect/jvm/internal/impl/protobuf/MessageLite;)Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;
         // 482: athrow
         // 483: iload 4
         // 485: bipush 4
         // 486: iand
         // 487: bipush 4
         // 488: if_icmpne 496
         // 48b: aload 0
         // 48c: aload 0
         // 48d: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeAlias.typeParameter_ Ljava/util/List;
         // 490: invokestatic java/util/Collections.unmodifiableList (Ljava/util/List;)Ljava/util/List;
         // 493: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeAlias.typeParameter_ Ljava/util/List;
         // 496: iload 4
         // 498: sipush 128
         // 49b: iand
         // 49c: sipush 128
         // 49f: if_icmpne 4ad
         // 4a2: aload 0
         // 4a3: aload 0
         // 4a4: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeAlias.annotation_ Ljava/util/List;
         // 4a7: invokestatic java/util/Collections.unmodifiableList (Ljava/util/List;)Ljava/util/List;
         // 4aa: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeAlias.annotation_ Ljava/util/List;
         // 4ad: iload 4
         // 4af: sipush 256
         // 4b2: iand
         // 4b3: sipush 256
         // 4b6: if_icmpne 4c4
         // 4b9: aload 0
         // 4ba: aload 0
         // 4bb: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeAlias.versionRequirement_ Ljava/util/List;
         // 4be: invokestatic java/util/Collections.unmodifiableList (Ljava/util/List;)Ljava/util/List;
         // 4c1: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeAlias.versionRequirement_ Ljava/util/List;
         // 4c4: aload 14
         // 4c6: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream.flush ()V
         // 4c9: aload 0
         // 4ca: aload 13
         // 4cc: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/ByteString$Output.toByteString ()Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 4cf: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeAlias.unknownFields Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 4d2: goto 4e1
         // 4d5: astore 1
         // 4d6: aload 0
         // 4d7: aload 13
         // 4d9: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/ByteString$Output.toByteString ()Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 4dc: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeAlias.unknownFields Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 4df: aload 1
         // 4e0: athrow
         // 4e1: aload 0
         // 4e2: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeAlias.makeExtensionsImmutable ()V
         // 4e5: aload 1
         // 4e6: athrow
         // 4e7: iload 3
         // 4e8: bipush 4
         // 4e9: iand
         // 4ea: bipush 4
         // 4eb: if_icmpne 4f9
         // 4ee: aload 0
         // 4ef: aload 0
         // 4f0: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeAlias.typeParameter_ Ljava/util/List;
         // 4f3: invokestatic java/util/Collections.unmodifiableList (Ljava/util/List;)Ljava/util/List;
         // 4f6: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeAlias.typeParameter_ Ljava/util/List;
         // 4f9: iload 3
         // 4fa: sipush 128
         // 4fd: iand
         // 4fe: sipush 128
         // 501: if_icmpne 50f
         // 504: aload 0
         // 505: aload 0
         // 506: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeAlias.annotation_ Ljava/util/List;
         // 509: invokestatic java/util/Collections.unmodifiableList (Ljava/util/List;)Ljava/util/List;
         // 50c: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeAlias.annotation_ Ljava/util/List;
         // 50f: iload 3
         // 510: sipush 256
         // 513: iand
         // 514: sipush 256
         // 517: if_icmpne 525
         // 51a: aload 0
         // 51b: aload 0
         // 51c: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeAlias.versionRequirement_ Ljava/util/List;
         // 51f: invokestatic java/util/Collections.unmodifiableList (Ljava/util/List;)Ljava/util/List;
         // 522: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeAlias.versionRequirement_ Ljava/util/List;
         // 525: aload 14
         // 527: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream.flush ()V
         // 52a: aload 0
         // 52b: aload 13
         // 52d: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/ByteString$Output.toByteString ()Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 530: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeAlias.unknownFields Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 533: goto 542
         // 536: astore 1
         // 537: aload 0
         // 538: aload 13
         // 53a: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/ByteString$Output.toByteString ()Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 53d: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeAlias.unknownFields Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 540: aload 1
         // 541: athrow
         // 542: aload 0
         // 543: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeAlias.makeExtensionsImmutable ()V
         // 546: return
         // 547: astore 2
         // 548: goto 4c9
         // 54b: astore 1
         // 54c: goto 52a
      }

      private TypeAlias(GeneratedMessageLite.ExtendableBuilder<ProtoBuf.TypeAlias, ?> var1) {
         super(var1);
         this.unknownFields = var1.getUnknownFields();
      }

      private TypeAlias(boolean var1) {
         this.unknownFields = ByteString.EMPTY;
      }

      public static ProtoBuf.TypeAlias getDefaultInstance() {
         return defaultInstance;
      }

      private void initFields() {
         this.flags_ = 6;
         this.name_ = 0;
         this.typeParameter_ = Collections.emptyList();
         this.underlyingType_ = ProtoBuf.Type.getDefaultInstance();
         this.underlyingTypeId_ = 0;
         this.expandedType_ = ProtoBuf.Type.getDefaultInstance();
         this.expandedTypeId_ = 0;
         this.annotation_ = Collections.emptyList();
         this.versionRequirement_ = Collections.emptyList();
      }

      public static ProtoBuf.TypeAlias.Builder newBuilder() {
         return ProtoBuf.TypeAlias.Builder.create();
      }

      public static ProtoBuf.TypeAlias.Builder newBuilder(ProtoBuf.TypeAlias var0) {
         return newBuilder().mergeFrom(var0);
      }

      public static ProtoBuf.TypeAlias parseDelimitedFrom(InputStream var0, ExtensionRegistryLite var1) throws IOException {
         return PARSER.parseDelimitedFrom(var0, var1);
      }

      public ProtoBuf.Annotation getAnnotation(int var1) {
         return this.annotation_.get(var1);
      }

      public int getAnnotationCount() {
         return this.annotation_.size();
      }

      public List<ProtoBuf.Annotation> getAnnotationList() {
         return this.annotation_;
      }

      public ProtoBuf.TypeAlias getDefaultInstanceForType() {
         return defaultInstance;
      }

      public ProtoBuf.Type getExpandedType() {
         return this.expandedType_;
      }

      public int getExpandedTypeId() {
         return this.expandedTypeId_;
      }

      public int getFlags() {
         return this.flags_;
      }

      public int getName() {
         return this.name_;
      }

      @Override
      public Parser<ProtoBuf.TypeAlias> getParserForType() {
         return PARSER;
      }

      @Override
      public int getSerializedSize() {
         int var1 = this.memoizedSerializedSize;
         if (var1 != -1) {
            return var1;
         } else {
            var1 = this.bitField0_;
            int var3 = 0;
            int var2;
            if ((var1 & 1) == 1) {
               var2 = CodedOutputStream.computeInt32Size(1, this.flags_) + 0;
            } else {
               var2 = 0;
            }

            var1 = var2;
            if ((this.bitField0_ & 2) == 2) {
               var1 = var2 + CodedOutputStream.computeInt32Size(2, this.name_);
            }

            for (int var10 = 0; var10 < this.typeParameter_.size(); var10++) {
               var1 += CodedOutputStream.computeMessageSize(3, this.typeParameter_.get(var10));
            }

            var2 = var1;
            if ((this.bitField0_ & 4) == 4) {
               var2 = var1 + CodedOutputStream.computeMessageSize(4, this.underlyingType_);
            }

            var1 = var2;
            if ((this.bitField0_ & 8) == 8) {
               var1 = var2 + CodedOutputStream.computeInt32Size(5, this.underlyingTypeId_);
            }

            var2 = var1;
            if ((this.bitField0_ & 16) == 16) {
               var2 = var1 + CodedOutputStream.computeMessageSize(6, this.expandedType_);
            }

            var1 = var2;
            if ((this.bitField0_ & 32) == 32) {
               var1 = var2 + CodedOutputStream.computeInt32Size(7, this.expandedTypeId_);
            }

            for (int var13 = 0; var13 < this.annotation_.size(); var13++) {
               var1 += CodedOutputStream.computeMessageSize(8, this.annotation_.get(var13));
            }

            byte var4 = 0;
            var2 = var3;

            for (var3 = var4; var2 < this.versionRequirement_.size(); var2++) {
               var3 += CodedOutputStream.computeInt32SizeNoTag(this.versionRequirement_.get(var2));
            }

            var1 = var1 + var3 + this.getVersionRequirementList().size() * 2 + this.extensionsSerializedSize() + this.unknownFields.size();
            this.memoizedSerializedSize = var1;
            return var1;
         }
      }

      public ProtoBuf.TypeParameter getTypeParameter(int var1) {
         return this.typeParameter_.get(var1);
      }

      public int getTypeParameterCount() {
         return this.typeParameter_.size();
      }

      public List<ProtoBuf.TypeParameter> getTypeParameterList() {
         return this.typeParameter_;
      }

      public ProtoBuf.Type getUnderlyingType() {
         return this.underlyingType_;
      }

      public int getUnderlyingTypeId() {
         return this.underlyingTypeId_;
      }

      public List<Integer> getVersionRequirementList() {
         return this.versionRequirement_;
      }

      public boolean hasExpandedType() {
         boolean var1;
         if ((this.bitField0_ & 16) == 16) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean hasExpandedTypeId() {
         boolean var1;
         if ((this.bitField0_ & 32) == 32) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean hasFlags() {
         int var1 = this.bitField0_;
         boolean var2 = true;
         if ((var1 & 1) != 1) {
            var2 = false;
         }

         return var2;
      }

      public boolean hasName() {
         boolean var1;
         if ((this.bitField0_ & 2) == 2) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean hasUnderlyingType() {
         boolean var1;
         if ((this.bitField0_ & 4) == 4) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean hasUnderlyingTypeId() {
         boolean var1;
         if ((this.bitField0_ & 8) == 8) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      @Override
      public final boolean isInitialized() {
         byte var1 = this.memoizedIsInitialized;
         if (var1 == 1) {
            return true;
         } else if (var1 == 0) {
            return false;
         } else if (!this.hasName()) {
            this.memoizedIsInitialized = 0;
            return false;
         } else {
            for (int var2 = 0; var2 < this.getTypeParameterCount(); var2++) {
               if (!this.getTypeParameter(var2).isInitialized()) {
                  this.memoizedIsInitialized = 0;
                  return false;
               }
            }

            if (this.hasUnderlyingType() && !this.getUnderlyingType().isInitialized()) {
               this.memoizedIsInitialized = 0;
               return false;
            } else if (this.hasExpandedType() && !this.getExpandedType().isInitialized()) {
               this.memoizedIsInitialized = 0;
               return false;
            } else {
               for (int var3 = 0; var3 < this.getAnnotationCount(); var3++) {
                  if (!this.getAnnotation(var3).isInitialized()) {
                     this.memoizedIsInitialized = 0;
                     return false;
                  }
               }

               if (!this.extensionsAreInitialized()) {
                  this.memoizedIsInitialized = 0;
                  return false;
               } else {
                  this.memoizedIsInitialized = 1;
                  return true;
               }
            }
         }
      }

      public ProtoBuf.TypeAlias.Builder newBuilderForType() {
         return newBuilder();
      }

      public ProtoBuf.TypeAlias.Builder toBuilder() {
         return newBuilder(this);
      }

      @Override
      public void writeTo(CodedOutputStream var1) throws IOException {
         this.getSerializedSize();
         GeneratedMessageLite.ExtendableMessage.ExtensionWriter var5 = this.newExtensionWriter();
         if ((this.bitField0_ & 1) == 1) {
            var1.writeInt32(1, this.flags_);
         }

         if ((this.bitField0_ & 2) == 2) {
            var1.writeInt32(2, this.name_);
         }

         byte var4 = 0;

         for (int var2 = 0; var2 < this.typeParameter_.size(); var2++) {
            var1.writeMessage(3, this.typeParameter_.get(var2));
         }

         if ((this.bitField0_ & 4) == 4) {
            var1.writeMessage(4, this.underlyingType_);
         }

         if ((this.bitField0_ & 8) == 8) {
            var1.writeInt32(5, this.underlyingTypeId_);
         }

         if ((this.bitField0_ & 16) == 16) {
            var1.writeMessage(6, this.expandedType_);
         }

         if ((this.bitField0_ & 32) == 32) {
            var1.writeInt32(7, this.expandedTypeId_);
         }

         int var3 = 0;

         while (true) {
            int var6 = var4;
            if (var3 >= this.annotation_.size()) {
               while (var6 < this.versionRequirement_.size()) {
                  var1.writeInt32(31, this.versionRequirement_.get(var6));
                  var6++;
               }

               var5.writeUntil(200, var1);
               var1.writeRawBytes(this.unknownFields);
               return;
            }

            var1.writeMessage(8, this.annotation_.get(var3));
            var3++;
         }
      }

      public static final class Builder
         extends GeneratedMessageLite.ExtendableBuilder<ProtoBuf.TypeAlias, ProtoBuf.TypeAlias.Builder>
         implements ProtoBuf$TypeAliasOrBuilder {
         private List<ProtoBuf.Annotation> annotation_;
         private int bitField0_;
         private int expandedTypeId_;
         private ProtoBuf.Type expandedType_;
         private int flags_ = 6;
         private int name_;
         private List<ProtoBuf.TypeParameter> typeParameter_ = Collections.emptyList();
         private int underlyingTypeId_;
         private ProtoBuf.Type underlyingType_ = ProtoBuf.Type.getDefaultInstance();
         private List<Integer> versionRequirement_;

         private Builder() {
            this.expandedType_ = ProtoBuf.Type.getDefaultInstance();
            this.annotation_ = Collections.emptyList();
            this.versionRequirement_ = Collections.emptyList();
            this.maybeForceBuilderInitialization();
         }

         private static ProtoBuf.TypeAlias.Builder create() {
            return new ProtoBuf.TypeAlias.Builder();
         }

         private void ensureAnnotationIsMutable() {
            if ((this.bitField0_ & 128) != 128) {
               this.annotation_ = new ArrayList<>(this.annotation_);
               this.bitField0_ |= 128;
            }
         }

         private void ensureTypeParameterIsMutable() {
            if ((this.bitField0_ & 4) != 4) {
               this.typeParameter_ = new ArrayList<>(this.typeParameter_);
               this.bitField0_ |= 4;
            }
         }

         private void ensureVersionRequirementIsMutable() {
            if ((this.bitField0_ & 256) != 256) {
               this.versionRequirement_ = new ArrayList<>(this.versionRequirement_);
               this.bitField0_ |= 256;
            }
         }

         private void maybeForceBuilderInitialization() {
         }

         public ProtoBuf.TypeAlias build() {
            ProtoBuf.TypeAlias var1 = this.buildPartial();
            if (var1.isInitialized()) {
               return var1;
            } else {
               throw newUninitializedMessageException(var1);
            }
         }

         public ProtoBuf.TypeAlias buildPartial() {
            ProtoBuf.TypeAlias var4 = new ProtoBuf.TypeAlias(this);
            int var3 = this.bitField0_;
            int var2 = 1;
            if ((var3 & 1) != 1) {
               var2 = 0;
            }

            var4.flags_ = this.flags_;
            int var1 = var2;
            if ((var3 & 2) == 2) {
               var1 = var2 | 2;
            }

            var4.name_ = this.name_;
            if ((this.bitField0_ & 4) == 4) {
               this.typeParameter_ = Collections.unmodifiableList(this.typeParameter_);
               this.bitField0_ &= -5;
            }

            var4.typeParameter_ = this.typeParameter_;
            var2 = var1;
            if ((var3 & 8) == 8) {
               var2 = var1 | 4;
            }

            var4.underlyingType_ = this.underlyingType_;
            var1 = var2;
            if ((var3 & 16) == 16) {
               var1 = var2 | 8;
            }

            var4.underlyingTypeId_ = this.underlyingTypeId_;
            var2 = var1;
            if ((var3 & 32) == 32) {
               var2 = var1 | 16;
            }

            var4.expandedType_ = this.expandedType_;
            var1 = var2;
            if ((var3 & 64) == 64) {
               var1 = var2 | 32;
            }

            var4.expandedTypeId_ = this.expandedTypeId_;
            if ((this.bitField0_ & 128) == 128) {
               this.annotation_ = Collections.unmodifiableList(this.annotation_);
               this.bitField0_ &= -129;
            }

            var4.annotation_ = this.annotation_;
            if ((this.bitField0_ & 256) == 256) {
               this.versionRequirement_ = Collections.unmodifiableList(this.versionRequirement_);
               this.bitField0_ &= -257;
            }

            var4.versionRequirement_ = this.versionRequirement_;
            var4.bitField0_ = var1;
            return var4;
         }

         public ProtoBuf.TypeAlias.Builder clone() {
            return create().mergeFrom(this.buildPartial());
         }

         public ProtoBuf.Annotation getAnnotation(int var1) {
            return this.annotation_.get(var1);
         }

         public int getAnnotationCount() {
            return this.annotation_.size();
         }

         public ProtoBuf.TypeAlias getDefaultInstanceForType() {
            return ProtoBuf.TypeAlias.getDefaultInstance();
         }

         public ProtoBuf.Type getExpandedType() {
            return this.expandedType_;
         }

         public ProtoBuf.TypeParameter getTypeParameter(int var1) {
            return this.typeParameter_.get(var1);
         }

         public int getTypeParameterCount() {
            return this.typeParameter_.size();
         }

         public ProtoBuf.Type getUnderlyingType() {
            return this.underlyingType_;
         }

         public boolean hasExpandedType() {
            boolean var1;
            if ((this.bitField0_ & 32) == 32) {
               var1 = true;
            } else {
               var1 = false;
            }

            return var1;
         }

         public boolean hasName() {
            boolean var1;
            if ((this.bitField0_ & 2) == 2) {
               var1 = true;
            } else {
               var1 = false;
            }

            return var1;
         }

         public boolean hasUnderlyingType() {
            boolean var1;
            if ((this.bitField0_ & 8) == 8) {
               var1 = true;
            } else {
               var1 = false;
            }

            return var1;
         }

         @Override
         public final boolean isInitialized() {
            if (!this.hasName()) {
               return false;
            } else {
               for (int var1 = 0; var1 < this.getTypeParameterCount(); var1++) {
                  if (!this.getTypeParameter(var1).isInitialized()) {
                     return false;
                  }
               }

               if (this.hasUnderlyingType() && !this.getUnderlyingType().isInitialized()) {
                  return false;
               } else if (this.hasExpandedType() && !this.getExpandedType().isInitialized()) {
                  return false;
               } else {
                  for (int var2 = 0; var2 < this.getAnnotationCount(); var2++) {
                     if (!this.getAnnotation(var2).isInitialized()) {
                        return false;
                     }
                  }

                  return this.extensionsAreInitialized();
               }
            }
         }

         public ProtoBuf.TypeAlias.Builder mergeExpandedType(ProtoBuf.Type var1) {
            if ((this.bitField0_ & 32) == 32 && this.expandedType_ != ProtoBuf.Type.getDefaultInstance()) {
               this.expandedType_ = ProtoBuf.Type.newBuilder(this.expandedType_).mergeFrom(var1).buildPartial();
            } else {
               this.expandedType_ = var1;
            }

            this.bitField0_ |= 32;
            return this;
         }

         public ProtoBuf.TypeAlias.Builder mergeFrom(ProtoBuf.TypeAlias var1) {
            if (var1 == ProtoBuf.TypeAlias.getDefaultInstance()) {
               return this;
            } else {
               if (var1.hasFlags()) {
                  this.setFlags(var1.getFlags());
               }

               if (var1.hasName()) {
                  this.setName(var1.getName());
               }

               if (!var1.typeParameter_.isEmpty()) {
                  if (this.typeParameter_.isEmpty()) {
                     this.typeParameter_ = var1.typeParameter_;
                     this.bitField0_ &= -5;
                  } else {
                     this.ensureTypeParameterIsMutable();
                     this.typeParameter_.addAll(var1.typeParameter_);
                  }
               }

               if (var1.hasUnderlyingType()) {
                  this.mergeUnderlyingType(var1.getUnderlyingType());
               }

               if (var1.hasUnderlyingTypeId()) {
                  this.setUnderlyingTypeId(var1.getUnderlyingTypeId());
               }

               if (var1.hasExpandedType()) {
                  this.mergeExpandedType(var1.getExpandedType());
               }

               if (var1.hasExpandedTypeId()) {
                  this.setExpandedTypeId(var1.getExpandedTypeId());
               }

               if (!var1.annotation_.isEmpty()) {
                  if (this.annotation_.isEmpty()) {
                     this.annotation_ = var1.annotation_;
                     this.bitField0_ &= -129;
                  } else {
                     this.ensureAnnotationIsMutable();
                     this.annotation_.addAll(var1.annotation_);
                  }
               }

               if (!var1.versionRequirement_.isEmpty()) {
                  if (this.versionRequirement_.isEmpty()) {
                     this.versionRequirement_ = var1.versionRequirement_;
                     this.bitField0_ &= -257;
                  } else {
                     this.ensureVersionRequirementIsMutable();
                     this.versionRequirement_.addAll(var1.versionRequirement_);
                  }
               }

               this.mergeExtensionFields(var1);
               this.setUnknownFields(this.getUnknownFields().concat(var1.unknownFields));
               return this;
            }
         }

         // $VF: Could not inline inconsistent finally blocks
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         public ProtoBuf.TypeAlias.Builder mergeFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws IOException {
            Object var3 = null;

            label73: {
               try {
                  try {
                     var14 = ProtoBuf.TypeAlias.PARSER.parsePartialFrom(var1, var2);
                     break label73;
                  } catch (InvalidProtocolBufferException var11) {
                     var15 = var11;
                     ProtoBuf.TypeAlias var13 = (ProtoBuf.TypeAlias)var11.getUnfinishedMessage();
                  }
               } catch (Throwable var12) {
                  if (var3 != null) {
                     this.mergeFrom((ProtoBuf.TypeAlias)var3);
                  }

                  throw var12;
               }

               try {
                  throw var15;
               } finally {
                  ;
               }
            }

            if (var14 != null) {
               this.mergeFrom(var14);
            }

            return this;
         }

         public ProtoBuf.TypeAlias.Builder mergeUnderlyingType(ProtoBuf.Type var1) {
            if ((this.bitField0_ & 8) == 8 && this.underlyingType_ != ProtoBuf.Type.getDefaultInstance()) {
               this.underlyingType_ = ProtoBuf.Type.newBuilder(this.underlyingType_).mergeFrom(var1).buildPartial();
            } else {
               this.underlyingType_ = var1;
            }

            this.bitField0_ |= 8;
            return this;
         }

         public ProtoBuf.TypeAlias.Builder setExpandedTypeId(int var1) {
            this.bitField0_ |= 64;
            this.expandedTypeId_ = var1;
            return this;
         }

         public ProtoBuf.TypeAlias.Builder setFlags(int var1) {
            this.bitField0_ |= 1;
            this.flags_ = var1;
            return this;
         }

         public ProtoBuf.TypeAlias.Builder setName(int var1) {
            this.bitField0_ |= 2;
            this.name_ = var1;
            return this;
         }

         public ProtoBuf.TypeAlias.Builder setUnderlyingTypeId(int var1) {
            this.bitField0_ |= 16;
            this.underlyingTypeId_ = var1;
            return this;
         }
      }
   }

   public static final class TypeParameter extends GeneratedMessageLite.ExtendableMessage<ProtoBuf.TypeParameter> implements ProtoBuf$TypeParameterOrBuilder {
      public static Parser<ProtoBuf.TypeParameter> PARSER = new AbstractParser<ProtoBuf.TypeParameter>() {
         public ProtoBuf.TypeParameter parsePartialFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws InvalidProtocolBufferException {
            return new ProtoBuf.TypeParameter(var1, var2);
         }
      };
      private static final ProtoBuf.TypeParameter defaultInstance;
      private int bitField0_;
      private int id_;
      private byte memoizedIsInitialized;
      private int memoizedSerializedSize;
      private int name_;
      private boolean reified_;
      private final ByteString unknownFields;
      private int upperBoundIdMemoizedSerializedSize = -1;
      private List<Integer> upperBoundId_;
      private List<ProtoBuf.Type> upperBound_;
      private ProtoBuf.TypeParameter.Variance variance_;

      static {
         ProtoBuf.TypeParameter var0 = new ProtoBuf.TypeParameter(true);
         defaultInstance = var0;
         var0.initFields();
      }

      private TypeParameter(CodedInputStream param1, ExtensionRegistryLite param2) throws InvalidProtocolBufferException {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         // java.lang.RuntimeException: parsing failure!
         //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
         //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
         //
         // Bytecode:
         // 000: aload 0
         // 001: invokespecial kotlin/reflect/jvm/internal/impl/protobuf/GeneratedMessageLite$ExtendableMessage.<init> ()V
         // 004: aload 0
         // 005: bipush -1
         // 006: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeParameter.upperBoundIdMemoizedSerializedSize I
         // 009: aload 0
         // 00a: bipush -1
         // 00b: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeParameter.memoizedIsInitialized B
         // 00e: aload 0
         // 00f: bipush -1
         // 010: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeParameter.memoizedSerializedSize I
         // 013: aload 0
         // 014: invokespecial kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeParameter.initFields ()V
         // 017: invokestatic kotlin/reflect/jvm/internal/impl/protobuf/ByteString.newOutput ()Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString$Output;
         // 01a: astore 10
         // 01c: aload 10
         // 01e: bipush 1
         // 01f: invokestatic kotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream.newInstance (Ljava/io/OutputStream;I)Lkotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream;
         // 022: astore 11
         // 024: bipush 0
         // 025: istore 8
         // 027: bipush 0
         // 028: istore 3
         // 029: iload 8
         // 02b: ifne 35e
         // 02e: iload 3
         // 02f: istore 4
         // 031: iload 3
         // 032: istore 5
         // 034: iload 3
         // 035: istore 6
         // 037: aload 1
         // 038: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readTag ()I
         // 03b: istore 9
         // 03d: iload 9
         // 03f: ifeq 2dd
         // 042: iload 9
         // 044: bipush 8
         // 046: if_icmpeq 2b6
         // 049: iload 9
         // 04b: bipush 16
         // 04d: if_icmpeq 28f
         // 050: iload 9
         // 052: bipush 24
         // 054: if_icmpeq 268
         // 057: iload 9
         // 059: bipush 32
         // 05b: if_icmpeq 1fb
         // 05e: iload 9
         // 060: bipush 42
         // 062: if_icmpeq 19a
         // 065: iload 9
         // 067: bipush 48
         // 069: if_icmpeq 13a
         // 06c: iload 9
         // 06e: bipush 50
         // 070: if_icmpeq 08c
         // 073: iload 3
         // 074: istore 4
         // 076: iload 3
         // 077: istore 5
         // 079: iload 3
         // 07a: istore 6
         // 07c: aload 0
         // 07d: aload 1
         // 07e: aload 11
         // 080: aload 2
         // 081: iload 9
         // 083: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeParameter.parseUnknownField (Lkotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream;Lkotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream;Lkotlin/reflect/jvm/internal/impl/protobuf/ExtensionRegistryLite;I)Z
         // 086: ifne 029
         // 089: goto 2dd
         // 08c: iload 3
         // 08d: istore 4
         // 08f: iload 3
         // 090: istore 5
         // 092: iload 3
         // 093: istore 6
         // 095: aload 1
         // 096: aload 1
         // 097: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readRawVarint32 ()I
         // 09a: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.pushLimit (I)I
         // 09d: istore 9
         // 09f: iload 3
         // 0a0: istore 7
         // 0a2: iload 3
         // 0a3: bipush 32
         // 0a5: iand
         // 0a6: bipush 32
         // 0a8: if_icmpeq 0ef
         // 0ab: iload 3
         // 0ac: istore 7
         // 0ae: iload 3
         // 0af: istore 4
         // 0b1: iload 3
         // 0b2: istore 5
         // 0b4: iload 3
         // 0b5: istore 6
         // 0b7: aload 1
         // 0b8: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.getBytesUntilLimit ()I
         // 0bb: ifle 0ef
         // 0be: iload 3
         // 0bf: istore 4
         // 0c1: iload 3
         // 0c2: istore 5
         // 0c4: iload 3
         // 0c5: istore 6
         // 0c7: new java/util/ArrayList
         // 0ca: astore 12
         // 0cc: iload 3
         // 0cd: istore 4
         // 0cf: iload 3
         // 0d0: istore 5
         // 0d2: iload 3
         // 0d3: istore 6
         // 0d5: aload 12
         // 0d7: invokespecial java/util/ArrayList.<init> ()V
         // 0da: iload 3
         // 0db: istore 4
         // 0dd: iload 3
         // 0de: istore 5
         // 0e0: iload 3
         // 0e1: istore 6
         // 0e3: aload 0
         // 0e4: aload 12
         // 0e6: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeParameter.upperBoundId_ Ljava/util/List;
         // 0e9: iload 3
         // 0ea: bipush 32
         // 0ec: ior
         // 0ed: istore 7
         // 0ef: iload 7
         // 0f1: istore 4
         // 0f3: iload 7
         // 0f5: istore 5
         // 0f7: iload 7
         // 0f9: istore 6
         // 0fb: aload 1
         // 0fc: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.getBytesUntilLimit ()I
         // 0ff: ifle 122
         // 102: iload 7
         // 104: istore 4
         // 106: iload 7
         // 108: istore 5
         // 10a: iload 7
         // 10c: istore 6
         // 10e: aload 0
         // 10f: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeParameter.upperBoundId_ Ljava/util/List;
         // 112: aload 1
         // 113: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readInt32 ()I
         // 116: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
         // 119: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
         // 11e: pop
         // 11f: goto 0ef
         // 122: iload 7
         // 124: istore 4
         // 126: iload 7
         // 128: istore 5
         // 12a: iload 7
         // 12c: istore 6
         // 12e: aload 1
         // 12f: iload 9
         // 131: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.popLimit (I)V
         // 134: iload 7
         // 136: istore 3
         // 137: goto 029
         // 13a: iload 3
         // 13b: istore 7
         // 13d: iload 3
         // 13e: bipush 32
         // 140: iand
         // 141: bipush 32
         // 143: if_icmpeq 177
         // 146: iload 3
         // 147: istore 4
         // 149: iload 3
         // 14a: istore 5
         // 14c: iload 3
         // 14d: istore 6
         // 14f: new java/util/ArrayList
         // 152: astore 12
         // 154: iload 3
         // 155: istore 4
         // 157: iload 3
         // 158: istore 5
         // 15a: iload 3
         // 15b: istore 6
         // 15d: aload 12
         // 15f: invokespecial java/util/ArrayList.<init> ()V
         // 162: iload 3
         // 163: istore 4
         // 165: iload 3
         // 166: istore 5
         // 168: iload 3
         // 169: istore 6
         // 16b: aload 0
         // 16c: aload 12
         // 16e: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeParameter.upperBoundId_ Ljava/util/List;
         // 171: iload 3
         // 172: bipush 32
         // 174: ior
         // 175: istore 7
         // 177: iload 7
         // 179: istore 4
         // 17b: iload 7
         // 17d: istore 5
         // 17f: iload 7
         // 181: istore 6
         // 183: aload 0
         // 184: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeParameter.upperBoundId_ Ljava/util/List;
         // 187: aload 1
         // 188: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readInt32 ()I
         // 18b: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
         // 18e: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
         // 193: pop
         // 194: iload 7
         // 196: istore 3
         // 197: goto 029
         // 19a: iload 3
         // 19b: istore 7
         // 19d: iload 3
         // 19e: bipush 16
         // 1a0: iand
         // 1a1: bipush 16
         // 1a3: if_icmpeq 1d7
         // 1a6: iload 3
         // 1a7: istore 4
         // 1a9: iload 3
         // 1aa: istore 5
         // 1ac: iload 3
         // 1ad: istore 6
         // 1af: new java/util/ArrayList
         // 1b2: astore 12
         // 1b4: iload 3
         // 1b5: istore 4
         // 1b7: iload 3
         // 1b8: istore 5
         // 1ba: iload 3
         // 1bb: istore 6
         // 1bd: aload 12
         // 1bf: invokespecial java/util/ArrayList.<init> ()V
         // 1c2: iload 3
         // 1c3: istore 4
         // 1c5: iload 3
         // 1c6: istore 5
         // 1c8: iload 3
         // 1c9: istore 6
         // 1cb: aload 0
         // 1cc: aload 12
         // 1ce: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeParameter.upperBound_ Ljava/util/List;
         // 1d1: iload 3
         // 1d2: bipush 16
         // 1d4: ior
         // 1d5: istore 7
         // 1d7: iload 7
         // 1d9: istore 4
         // 1db: iload 7
         // 1dd: istore 5
         // 1df: iload 7
         // 1e1: istore 6
         // 1e3: aload 0
         // 1e4: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeParameter.upperBound_ Ljava/util/List;
         // 1e7: aload 1
         // 1e8: getstatic kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type.PARSER Lkotlin/reflect/jvm/internal/impl/protobuf/Parser;
         // 1eb: aload 2
         // 1ec: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readMessage (Lkotlin/reflect/jvm/internal/impl/protobuf/Parser;Lkotlin/reflect/jvm/internal/impl/protobuf/ExtensionRegistryLite;)Lkotlin/reflect/jvm/internal/impl/protobuf/MessageLite;
         // 1ef: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
         // 1f4: pop
         // 1f5: iload 7
         // 1f7: istore 3
         // 1f8: goto 029
         // 1fb: iload 3
         // 1fc: istore 4
         // 1fe: iload 3
         // 1ff: istore 5
         // 201: iload 3
         // 202: istore 6
         // 204: aload 1
         // 205: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readEnum ()I
         // 208: istore 7
         // 20a: iload 3
         // 20b: istore 4
         // 20d: iload 3
         // 20e: istore 5
         // 210: iload 3
         // 211: istore 6
         // 213: iload 7
         // 215: invokestatic kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeParameter$Variance.valueOf (I)Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeParameter$Variance;
         // 218: astore 12
         // 21a: aload 12
         // 21c: ifnonnull 242
         // 21f: iload 3
         // 220: istore 4
         // 222: iload 3
         // 223: istore 5
         // 225: iload 3
         // 226: istore 6
         // 228: aload 11
         // 22a: iload 9
         // 22c: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream.writeRawVarint32 (I)V
         // 22f: iload 3
         // 230: istore 4
         // 232: iload 3
         // 233: istore 5
         // 235: iload 3
         // 236: istore 6
         // 238: aload 11
         // 23a: iload 7
         // 23c: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream.writeRawVarint32 (I)V
         // 23f: goto 029
         // 242: iload 3
         // 243: istore 4
         // 245: iload 3
         // 246: istore 5
         // 248: iload 3
         // 249: istore 6
         // 24b: aload 0
         // 24c: aload 0
         // 24d: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeParameter.bitField0_ I
         // 250: bipush 8
         // 252: ior
         // 253: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeParameter.bitField0_ I
         // 256: iload 3
         // 257: istore 4
         // 259: iload 3
         // 25a: istore 5
         // 25c: iload 3
         // 25d: istore 6
         // 25f: aload 0
         // 260: aload 12
         // 262: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeParameter.variance_ Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeParameter$Variance;
         // 265: goto 029
         // 268: iload 3
         // 269: istore 4
         // 26b: iload 3
         // 26c: istore 5
         // 26e: iload 3
         // 26f: istore 6
         // 271: aload 0
         // 272: aload 0
         // 273: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeParameter.bitField0_ I
         // 276: bipush 4
         // 277: ior
         // 278: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeParameter.bitField0_ I
         // 27b: iload 3
         // 27c: istore 4
         // 27e: iload 3
         // 27f: istore 5
         // 281: iload 3
         // 282: istore 6
         // 284: aload 0
         // 285: aload 1
         // 286: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readBool ()Z
         // 289: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeParameter.reified_ Z
         // 28c: goto 029
         // 28f: iload 3
         // 290: istore 4
         // 292: iload 3
         // 293: istore 5
         // 295: iload 3
         // 296: istore 6
         // 298: aload 0
         // 299: aload 0
         // 29a: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeParameter.bitField0_ I
         // 29d: bipush 2
         // 29e: ior
         // 29f: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeParameter.bitField0_ I
         // 2a2: iload 3
         // 2a3: istore 4
         // 2a5: iload 3
         // 2a6: istore 5
         // 2a8: iload 3
         // 2a9: istore 6
         // 2ab: aload 0
         // 2ac: aload 1
         // 2ad: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readInt32 ()I
         // 2b0: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeParameter.name_ I
         // 2b3: goto 029
         // 2b6: iload 3
         // 2b7: istore 4
         // 2b9: iload 3
         // 2ba: istore 5
         // 2bc: iload 3
         // 2bd: istore 6
         // 2bf: aload 0
         // 2c0: aload 0
         // 2c1: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeParameter.bitField0_ I
         // 2c4: bipush 1
         // 2c5: ior
         // 2c6: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeParameter.bitField0_ I
         // 2c9: iload 3
         // 2ca: istore 4
         // 2cc: iload 3
         // 2cd: istore 5
         // 2cf: iload 3
         // 2d0: istore 6
         // 2d2: aload 0
         // 2d3: aload 1
         // 2d4: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readInt32 ()I
         // 2d7: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeParameter.id_ I
         // 2da: goto 029
         // 2dd: bipush 1
         // 2de: istore 8
         // 2e0: goto 029
         // 2e3: astore 1
         // 2e4: goto 311
         // 2e7: astore 1
         // 2e8: iload 5
         // 2ea: istore 4
         // 2ec: new kotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException
         // 2ef: astore 2
         // 2f0: iload 5
         // 2f2: istore 4
         // 2f4: aload 2
         // 2f5: aload 1
         // 2f6: invokevirtual java/io/IOException.getMessage ()Ljava/lang/String;
         // 2f9: invokespecial kotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException.<init> (Ljava/lang/String;)V
         // 2fc: iload 5
         // 2fe: istore 4
         // 300: aload 2
         // 301: aload 0
         // 302: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException.setUnfinishedMessage (Lkotlin/reflect/jvm/internal/impl/protobuf/MessageLite;)Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;
         // 305: athrow
         // 306: astore 1
         // 307: iload 6
         // 309: istore 4
         // 30b: aload 1
         // 30c: aload 0
         // 30d: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException.setUnfinishedMessage (Lkotlin/reflect/jvm/internal/impl/protobuf/MessageLite;)Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;
         // 310: athrow
         // 311: iload 4
         // 313: bipush 16
         // 315: iand
         // 316: bipush 16
         // 318: if_icmpne 326
         // 31b: aload 0
         // 31c: aload 0
         // 31d: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeParameter.upperBound_ Ljava/util/List;
         // 320: invokestatic java/util/Collections.unmodifiableList (Ljava/util/List;)Ljava/util/List;
         // 323: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeParameter.upperBound_ Ljava/util/List;
         // 326: iload 4
         // 328: bipush 32
         // 32a: iand
         // 32b: bipush 32
         // 32d: if_icmpne 33b
         // 330: aload 0
         // 331: aload 0
         // 332: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeParameter.upperBoundId_ Ljava/util/List;
         // 335: invokestatic java/util/Collections.unmodifiableList (Ljava/util/List;)Ljava/util/List;
         // 338: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeParameter.upperBoundId_ Ljava/util/List;
         // 33b: aload 11
         // 33d: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream.flush ()V
         // 340: aload 0
         // 341: aload 10
         // 343: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/ByteString$Output.toByteString ()Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 346: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeParameter.unknownFields Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 349: goto 358
         // 34c: astore 1
         // 34d: aload 0
         // 34e: aload 10
         // 350: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/ByteString$Output.toByteString ()Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 353: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeParameter.unknownFields Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 356: aload 1
         // 357: athrow
         // 358: aload 0
         // 359: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeParameter.makeExtensionsImmutable ()V
         // 35c: aload 1
         // 35d: athrow
         // 35e: iload 3
         // 35f: bipush 16
         // 361: iand
         // 362: bipush 16
         // 364: if_icmpne 372
         // 367: aload 0
         // 368: aload 0
         // 369: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeParameter.upperBound_ Ljava/util/List;
         // 36c: invokestatic java/util/Collections.unmodifiableList (Ljava/util/List;)Ljava/util/List;
         // 36f: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeParameter.upperBound_ Ljava/util/List;
         // 372: iload 3
         // 373: bipush 32
         // 375: iand
         // 376: bipush 32
         // 378: if_icmpne 386
         // 37b: aload 0
         // 37c: aload 0
         // 37d: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeParameter.upperBoundId_ Ljava/util/List;
         // 380: invokestatic java/util/Collections.unmodifiableList (Ljava/util/List;)Ljava/util/List;
         // 383: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeParameter.upperBoundId_ Ljava/util/List;
         // 386: aload 11
         // 388: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream.flush ()V
         // 38b: aload 0
         // 38c: aload 10
         // 38e: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/ByteString$Output.toByteString ()Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 391: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeParameter.unknownFields Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 394: goto 3a3
         // 397: astore 1
         // 398: aload 0
         // 399: aload 10
         // 39b: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/ByteString$Output.toByteString ()Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 39e: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeParameter.unknownFields Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 3a1: aload 1
         // 3a2: athrow
         // 3a3: aload 0
         // 3a4: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeParameter.makeExtensionsImmutable ()V
         // 3a7: return
         // 3a8: astore 2
         // 3a9: goto 340
         // 3ac: astore 1
         // 3ad: goto 38b
      }

      private TypeParameter(GeneratedMessageLite.ExtendableBuilder<ProtoBuf.TypeParameter, ?> var1) {
         super(var1);
         this.memoizedIsInitialized = -1;
         this.memoizedSerializedSize = -1;
         this.unknownFields = var1.getUnknownFields();
      }

      private TypeParameter(boolean var1) {
         this.memoizedIsInitialized = -1;
         this.memoizedSerializedSize = -1;
         this.unknownFields = ByteString.EMPTY;
      }

      public static ProtoBuf.TypeParameter getDefaultInstance() {
         return defaultInstance;
      }

      private void initFields() {
         this.id_ = 0;
         this.name_ = 0;
         this.reified_ = false;
         this.variance_ = ProtoBuf.TypeParameter.Variance.INV;
         this.upperBound_ = Collections.emptyList();
         this.upperBoundId_ = Collections.emptyList();
      }

      public static ProtoBuf.TypeParameter.Builder newBuilder() {
         return ProtoBuf.TypeParameter.Builder.create();
      }

      public static ProtoBuf.TypeParameter.Builder newBuilder(ProtoBuf.TypeParameter var0) {
         return newBuilder().mergeFrom(var0);
      }

      public ProtoBuf.TypeParameter getDefaultInstanceForType() {
         return defaultInstance;
      }

      public int getId() {
         return this.id_;
      }

      public int getName() {
         return this.name_;
      }

      @Override
      public Parser<ProtoBuf.TypeParameter> getParserForType() {
         return PARSER;
      }

      public boolean getReified() {
         return this.reified_;
      }

      @Override
      public int getSerializedSize() {
         int var1 = this.memoizedSerializedSize;
         if (var1 != -1) {
            return var1;
         } else {
            var1 = this.bitField0_;
            int var3 = 0;
            int var2;
            if ((var1 & 1) == 1) {
               var2 = CodedOutputStream.computeInt32Size(1, this.id_) + 0;
            } else {
               var2 = 0;
            }

            var1 = var2;
            if ((this.bitField0_ & 2) == 2) {
               var1 = var2 + CodedOutputStream.computeInt32Size(2, this.name_);
            }

            var2 = var1;
            if ((this.bitField0_ & 4) == 4) {
               var2 = var1 + CodedOutputStream.computeBoolSize(3, this.reified_);
            }

            var1 = var2;
            if ((this.bitField0_ & 8) == 8) {
               var1 = var2 + CodedOutputStream.computeEnumSize(4, this.variance_.getNumber());
            }

            for (int var10 = 0; var10 < this.upperBound_.size(); var10++) {
               var1 += CodedOutputStream.computeMessageSize(5, this.upperBound_.get(var10));
            }

            for (var2 = 0; var3 < this.upperBoundId_.size(); var3++) {
               var2 += CodedOutputStream.computeInt32SizeNoTag(this.upperBoundId_.get(var3));
            }

            var3 = var1 + var2;
            var1 = var3;
            if (!this.getUpperBoundIdList().isEmpty()) {
               var1 = var3 + 1 + CodedOutputStream.computeInt32SizeNoTag(var2);
            }

            this.upperBoundIdMemoizedSerializedSize = var2;
            var1 = var1 + this.extensionsSerializedSize() + this.unknownFields.size();
            this.memoizedSerializedSize = var1;
            return var1;
         }
      }

      public ProtoBuf.Type getUpperBound(int var1) {
         return this.upperBound_.get(var1);
      }

      public int getUpperBoundCount() {
         return this.upperBound_.size();
      }

      public List<Integer> getUpperBoundIdList() {
         return this.upperBoundId_;
      }

      public List<ProtoBuf.Type> getUpperBoundList() {
         return this.upperBound_;
      }

      public ProtoBuf.TypeParameter.Variance getVariance() {
         return this.variance_;
      }

      public boolean hasId() {
         int var1 = this.bitField0_;
         boolean var2 = true;
         if ((var1 & 1) != 1) {
            var2 = false;
         }

         return var2;
      }

      public boolean hasName() {
         boolean var1;
         if ((this.bitField0_ & 2) == 2) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean hasReified() {
         boolean var1;
         if ((this.bitField0_ & 4) == 4) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean hasVariance() {
         boolean var1;
         if ((this.bitField0_ & 8) == 8) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      @Override
      public final boolean isInitialized() {
         byte var1 = this.memoizedIsInitialized;
         if (var1 == 1) {
            return true;
         } else if (var1 == 0) {
            return false;
         } else if (!this.hasId()) {
            this.memoizedIsInitialized = 0;
            return false;
         } else if (!this.hasName()) {
            this.memoizedIsInitialized = 0;
            return false;
         } else {
            for (int var2 = 0; var2 < this.getUpperBoundCount(); var2++) {
               if (!this.getUpperBound(var2).isInitialized()) {
                  this.memoizedIsInitialized = 0;
                  return false;
               }
            }

            if (!this.extensionsAreInitialized()) {
               this.memoizedIsInitialized = 0;
               return false;
            } else {
               this.memoizedIsInitialized = 1;
               return true;
            }
         }
      }

      public ProtoBuf.TypeParameter.Builder newBuilderForType() {
         return newBuilder();
      }

      public ProtoBuf.TypeParameter.Builder toBuilder() {
         return newBuilder(this);
      }

      @Override
      public void writeTo(CodedOutputStream var1) throws IOException {
         this.getSerializedSize();
         GeneratedMessageLite.ExtendableMessage.ExtensionWriter var4 = this.newExtensionWriter();
         if ((this.bitField0_ & 1) == 1) {
            var1.writeInt32(1, this.id_);
         }

         if ((this.bitField0_ & 2) == 2) {
            var1.writeInt32(2, this.name_);
         }

         if ((this.bitField0_ & 4) == 4) {
            var1.writeBool(3, this.reified_);
         }

         if ((this.bitField0_ & 8) == 8) {
            var1.writeEnum(4, this.variance_.getNumber());
         }

         byte var3 = 0;

         for (int var2 = 0; var2 < this.upperBound_.size(); var2++) {
            var1.writeMessage(5, this.upperBound_.get(var2));
         }

         int var5 = var3;
         if (this.getUpperBoundIdList().size() > 0) {
            var1.writeRawVarint32(50);
            var1.writeRawVarint32(this.upperBoundIdMemoizedSerializedSize);
            var5 = var3;
         }

         while (var5 < this.upperBoundId_.size()) {
            var1.writeInt32NoTag(this.upperBoundId_.get(var5));
            var5++;
         }

         var4.writeUntil(1000, var1);
         var1.writeRawBytes(this.unknownFields);
      }

      public static final class Builder
         extends GeneratedMessageLite.ExtendableBuilder<ProtoBuf.TypeParameter, ProtoBuf.TypeParameter.Builder>
         implements ProtoBuf$TypeParameterOrBuilder {
         private int bitField0_;
         private int id_;
         private int name_;
         private boolean reified_;
         private List<Integer> upperBoundId_;
         private List<ProtoBuf.Type> upperBound_;
         private ProtoBuf.TypeParameter.Variance variance_ = ProtoBuf.TypeParameter.Variance.INV;

         private Builder() {
            this.upperBound_ = Collections.emptyList();
            this.upperBoundId_ = Collections.emptyList();
            this.maybeForceBuilderInitialization();
         }

         private static ProtoBuf.TypeParameter.Builder create() {
            return new ProtoBuf.TypeParameter.Builder();
         }

         private void ensureUpperBoundIdIsMutable() {
            if ((this.bitField0_ & 32) != 32) {
               this.upperBoundId_ = new ArrayList<>(this.upperBoundId_);
               this.bitField0_ |= 32;
            }
         }

         private void ensureUpperBoundIsMutable() {
            if ((this.bitField0_ & 16) != 16) {
               this.upperBound_ = new ArrayList<>(this.upperBound_);
               this.bitField0_ |= 16;
            }
         }

         private void maybeForceBuilderInitialization() {
         }

         public ProtoBuf.TypeParameter build() {
            ProtoBuf.TypeParameter var1 = this.buildPartial();
            if (var1.isInitialized()) {
               return var1;
            } else {
               throw newUninitializedMessageException(var1);
            }
         }

         public ProtoBuf.TypeParameter buildPartial() {
            ProtoBuf.TypeParameter var4 = new ProtoBuf.TypeParameter(this);
            int var3 = this.bitField0_;
            int var1 = 1;
            if ((var3 & 1) != 1) {
               var1 = 0;
            }

            var4.id_ = this.id_;
            int var2 = var1;
            if ((var3 & 2) == 2) {
               var2 = var1 | 2;
            }

            var4.name_ = this.name_;
            var1 = var2;
            if ((var3 & 4) == 4) {
               var1 = var2 | 4;
            }

            var4.reified_ = this.reified_;
            var2 = var1;
            if ((var3 & 8) == 8) {
               var2 = var1 | 8;
            }

            var4.variance_ = this.variance_;
            if ((this.bitField0_ & 16) == 16) {
               this.upperBound_ = Collections.unmodifiableList(this.upperBound_);
               this.bitField0_ &= -17;
            }

            var4.upperBound_ = this.upperBound_;
            if ((this.bitField0_ & 32) == 32) {
               this.upperBoundId_ = Collections.unmodifiableList(this.upperBoundId_);
               this.bitField0_ &= -33;
            }

            var4.upperBoundId_ = this.upperBoundId_;
            var4.bitField0_ = var2;
            return var4;
         }

         public ProtoBuf.TypeParameter.Builder clone() {
            return create().mergeFrom(this.buildPartial());
         }

         public ProtoBuf.TypeParameter getDefaultInstanceForType() {
            return ProtoBuf.TypeParameter.getDefaultInstance();
         }

         public ProtoBuf.Type getUpperBound(int var1) {
            return this.upperBound_.get(var1);
         }

         public int getUpperBoundCount() {
            return this.upperBound_.size();
         }

         public boolean hasId() {
            int var1 = this.bitField0_;
            boolean var2 = true;
            if ((var1 & 1) != 1) {
               var2 = false;
            }

            return var2;
         }

         public boolean hasName() {
            boolean var1;
            if ((this.bitField0_ & 2) == 2) {
               var1 = true;
            } else {
               var1 = false;
            }

            return var1;
         }

         @Override
         public final boolean isInitialized() {
            if (!this.hasId()) {
               return false;
            } else if (!this.hasName()) {
               return false;
            } else {
               for (int var1 = 0; var1 < this.getUpperBoundCount(); var1++) {
                  if (!this.getUpperBound(var1).isInitialized()) {
                     return false;
                  }
               }

               return this.extensionsAreInitialized();
            }
         }

         public ProtoBuf.TypeParameter.Builder mergeFrom(ProtoBuf.TypeParameter var1) {
            if (var1 == ProtoBuf.TypeParameter.getDefaultInstance()) {
               return this;
            } else {
               if (var1.hasId()) {
                  this.setId(var1.getId());
               }

               if (var1.hasName()) {
                  this.setName(var1.getName());
               }

               if (var1.hasReified()) {
                  this.setReified(var1.getReified());
               }

               if (var1.hasVariance()) {
                  this.setVariance(var1.getVariance());
               }

               if (!var1.upperBound_.isEmpty()) {
                  if (this.upperBound_.isEmpty()) {
                     this.upperBound_ = var1.upperBound_;
                     this.bitField0_ &= -17;
                  } else {
                     this.ensureUpperBoundIsMutable();
                     this.upperBound_.addAll(var1.upperBound_);
                  }
               }

               if (!var1.upperBoundId_.isEmpty()) {
                  if (this.upperBoundId_.isEmpty()) {
                     this.upperBoundId_ = var1.upperBoundId_;
                     this.bitField0_ &= -33;
                  } else {
                     this.ensureUpperBoundIdIsMutable();
                     this.upperBoundId_.addAll(var1.upperBoundId_);
                  }
               }

               this.mergeExtensionFields(var1);
               this.setUnknownFields(this.getUnknownFields().concat(var1.unknownFields));
               return this;
            }
         }

         public ProtoBuf.TypeParameter.Builder mergeFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws IOException {
            Object var3 = null;

            label75: {
               try {
                  var14 = ProtoBuf.TypeParameter.PARSER.parsePartialFrom(var1, var2);
                  break label75;
               } catch (InvalidProtocolBufferException var11) {
                  var13 = var11;
                  var15 = (ProtoBuf.TypeParameter)var11.getUnfinishedMessage();
               } finally {
                  ;
               }

               try {
                  throw var13;
               } finally {
                  if (var15 != null) {
                     this.mergeFrom(var15);
                  }

                  throw var13;
               }
            }

            if (var14 != null) {
               this.mergeFrom(var14);
            }

            return this;
         }

         public ProtoBuf.TypeParameter.Builder setId(int var1) {
            this.bitField0_ |= 1;
            this.id_ = var1;
            return this;
         }

         public ProtoBuf.TypeParameter.Builder setName(int var1) {
            this.bitField0_ |= 2;
            this.name_ = var1;
            return this;
         }

         public ProtoBuf.TypeParameter.Builder setReified(boolean var1) {
            this.bitField0_ |= 4;
            this.reified_ = var1;
            return this;
         }

         public ProtoBuf.TypeParameter.Builder setVariance(ProtoBuf.TypeParameter.Variance var1) {
            Objects.requireNonNull(var1);
            this.bitField0_ |= 8;
            this.variance_ = var1;
            return this;
         }
      }

      public static enum Variance implements Internal.EnumLite {
         IN,
         INV,
         OUT;

         private static final ProtoBuf.TypeParameter.Variance[] $VALUES;
         private static Internal.EnumLiteMap<ProtoBuf.TypeParameter.Variance> internalValueMap = new Internal.EnumLiteMap<ProtoBuf.TypeParameter.Variance>() {
            public ProtoBuf.TypeParameter.Variance findValueByNumber(int var1) {
               return ProtoBuf.TypeParameter.Variance.valueOf(var1);
            }
         };
         private final int value;

         // $VF: Failed to inline enum fields
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         static {
            ProtoBuf.TypeParameter.Variance var0 = new ProtoBuf.TypeParameter.Variance(0, 0);
            IN = var0;
            ProtoBuf.TypeParameter.Variance var1 = new ProtoBuf.TypeParameter.Variance(1, 1);
            OUT = var1;
            ProtoBuf.TypeParameter.Variance var2 = new ProtoBuf.TypeParameter.Variance(2, 2);
            INV = var2;
            $VALUES = new ProtoBuf.TypeParameter.Variance[]{var0, var1, var2};
         }

         private Variance(int var3, int var4) {
            this.value = var4;
         }

         public static ProtoBuf.TypeParameter.Variance valueOf(int var0) {
            if (var0 != 0) {
               if (var0 != 1) {
                  return var0 != 2 ? null : INV;
               } else {
                  return OUT;
               }
            } else {
               return IN;
            }
         }

         @Override
         public final int getNumber() {
            return this.value;
         }
      }
   }

   public static final class TypeTable extends GeneratedMessageLite implements ProtoBuf$TypeTableOrBuilder {
      public static Parser<ProtoBuf.TypeTable> PARSER = new AbstractParser<ProtoBuf.TypeTable>() {
         public ProtoBuf.TypeTable parsePartialFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws InvalidProtocolBufferException {
            return new ProtoBuf.TypeTable(var1, var2);
         }
      };
      private static final ProtoBuf.TypeTable defaultInstance;
      private int bitField0_;
      private int firstNullable_;
      private byte memoizedIsInitialized = -1;
      private int memoizedSerializedSize = -1;
      private List<ProtoBuf.Type> type_;
      private final ByteString unknownFields;

      static {
         ProtoBuf.TypeTable var0 = new ProtoBuf.TypeTable(true);
         defaultInstance = var0;
         var0.initFields();
      }

      private TypeTable(CodedInputStream param1, ExtensionRegistryLite param2) throws InvalidProtocolBufferException {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         // java.lang.RuntimeException: parsing failure!
         //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
         //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
         //
         // Bytecode:
         // 000: aload 0
         // 001: invokespecial kotlin/reflect/jvm/internal/impl/protobuf/GeneratedMessageLite.<init> ()V
         // 004: aload 0
         // 005: bipush -1
         // 006: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeTable.memoizedIsInitialized B
         // 009: aload 0
         // 00a: bipush -1
         // 00b: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeTable.memoizedSerializedSize I
         // 00e: aload 0
         // 00f: invokespecial kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeTable.initFields ()V
         // 012: invokestatic kotlin/reflect/jvm/internal/impl/protobuf/ByteString.newOutput ()Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString$Output;
         // 015: astore 9
         // 017: aload 9
         // 019: bipush 1
         // 01a: invokestatic kotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream.newInstance (Ljava/io/OutputStream;I)Lkotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream;
         // 01d: astore 10
         // 01f: bipush 0
         // 020: istore 8
         // 022: bipush 0
         // 023: istore 3
         // 024: iload 8
         // 026: ifne 153
         // 029: iload 3
         // 02a: istore 5
         // 02c: iload 3
         // 02d: istore 7
         // 02f: iload 3
         // 030: istore 6
         // 032: aload 1
         // 033: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readTag ()I
         // 036: istore 4
         // 038: iload 4
         // 03a: ifeq 0e9
         // 03d: iload 4
         // 03f: bipush 10
         // 041: if_icmpeq 08b
         // 044: iload 4
         // 046: bipush 16
         // 048: if_icmpeq 064
         // 04b: iload 3
         // 04c: istore 5
         // 04e: iload 3
         // 04f: istore 7
         // 051: iload 3
         // 052: istore 6
         // 054: aload 0
         // 055: aload 1
         // 056: aload 10
         // 058: aload 2
         // 059: iload 4
         // 05b: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeTable.parseUnknownField (Lkotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream;Lkotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream;Lkotlin/reflect/jvm/internal/impl/protobuf/ExtensionRegistryLite;I)Z
         // 05e: ifne 024
         // 061: goto 0e9
         // 064: iload 3
         // 065: istore 5
         // 067: iload 3
         // 068: istore 7
         // 06a: iload 3
         // 06b: istore 6
         // 06d: aload 0
         // 06e: aload 0
         // 06f: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeTable.bitField0_ I
         // 072: bipush 1
         // 073: ior
         // 074: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeTable.bitField0_ I
         // 077: iload 3
         // 078: istore 5
         // 07a: iload 3
         // 07b: istore 7
         // 07d: iload 3
         // 07e: istore 6
         // 080: aload 0
         // 081: aload 1
         // 082: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readInt32 ()I
         // 085: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeTable.firstNullable_ I
         // 088: goto 024
         // 08b: iload 3
         // 08c: istore 4
         // 08e: iload 3
         // 08f: bipush 1
         // 090: iand
         // 091: bipush 1
         // 092: if_icmpeq 0c5
         // 095: iload 3
         // 096: istore 5
         // 098: iload 3
         // 099: istore 7
         // 09b: iload 3
         // 09c: istore 6
         // 09e: new java/util/ArrayList
         // 0a1: astore 11
         // 0a3: iload 3
         // 0a4: istore 5
         // 0a6: iload 3
         // 0a7: istore 7
         // 0a9: iload 3
         // 0aa: istore 6
         // 0ac: aload 11
         // 0ae: invokespecial java/util/ArrayList.<init> ()V
         // 0b1: iload 3
         // 0b2: istore 5
         // 0b4: iload 3
         // 0b5: istore 7
         // 0b7: iload 3
         // 0b8: istore 6
         // 0ba: aload 0
         // 0bb: aload 11
         // 0bd: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeTable.type_ Ljava/util/List;
         // 0c0: iload 3
         // 0c1: bipush 1
         // 0c2: ior
         // 0c3: istore 4
         // 0c5: iload 4
         // 0c7: istore 5
         // 0c9: iload 4
         // 0cb: istore 7
         // 0cd: iload 4
         // 0cf: istore 6
         // 0d1: aload 0
         // 0d2: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeTable.type_ Ljava/util/List;
         // 0d5: aload 1
         // 0d6: getstatic kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type.PARSER Lkotlin/reflect/jvm/internal/impl/protobuf/Parser;
         // 0d9: aload 2
         // 0da: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readMessage (Lkotlin/reflect/jvm/internal/impl/protobuf/Parser;Lkotlin/reflect/jvm/internal/impl/protobuf/ExtensionRegistryLite;)Lkotlin/reflect/jvm/internal/impl/protobuf/MessageLite;
         // 0dd: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
         // 0e2: pop
         // 0e3: iload 4
         // 0e5: istore 3
         // 0e6: goto 024
         // 0e9: bipush 1
         // 0ea: istore 8
         // 0ec: goto 024
         // 0ef: astore 1
         // 0f0: goto 11d
         // 0f3: astore 2
         // 0f4: iload 7
         // 0f6: istore 5
         // 0f8: new kotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException
         // 0fb: astore 1
         // 0fc: iload 7
         // 0fe: istore 5
         // 100: aload 1
         // 101: aload 2
         // 102: invokevirtual java/io/IOException.getMessage ()Ljava/lang/String;
         // 105: invokespecial kotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException.<init> (Ljava/lang/String;)V
         // 108: iload 7
         // 10a: istore 5
         // 10c: aload 1
         // 10d: aload 0
         // 10e: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException.setUnfinishedMessage (Lkotlin/reflect/jvm/internal/impl/protobuf/MessageLite;)Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;
         // 111: athrow
         // 112: astore 1
         // 113: iload 6
         // 115: istore 5
         // 117: aload 1
         // 118: aload 0
         // 119: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException.setUnfinishedMessage (Lkotlin/reflect/jvm/internal/impl/protobuf/MessageLite;)Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;
         // 11c: athrow
         // 11d: iload 5
         // 11f: bipush 1
         // 120: iand
         // 121: bipush 1
         // 122: if_icmpne 130
         // 125: aload 0
         // 126: aload 0
         // 127: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeTable.type_ Ljava/util/List;
         // 12a: invokestatic java/util/Collections.unmodifiableList (Ljava/util/List;)Ljava/util/List;
         // 12d: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeTable.type_ Ljava/util/List;
         // 130: aload 10
         // 132: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream.flush ()V
         // 135: aload 0
         // 136: aload 9
         // 138: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/ByteString$Output.toByteString ()Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 13b: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeTable.unknownFields Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 13e: goto 14d
         // 141: astore 1
         // 142: aload 0
         // 143: aload 9
         // 145: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/ByteString$Output.toByteString ()Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 148: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeTable.unknownFields Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 14b: aload 1
         // 14c: athrow
         // 14d: aload 0
         // 14e: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeTable.makeExtensionsImmutable ()V
         // 151: aload 1
         // 152: athrow
         // 153: iload 3
         // 154: bipush 1
         // 155: iand
         // 156: bipush 1
         // 157: if_icmpne 165
         // 15a: aload 0
         // 15b: aload 0
         // 15c: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeTable.type_ Ljava/util/List;
         // 15f: invokestatic java/util/Collections.unmodifiableList (Ljava/util/List;)Ljava/util/List;
         // 162: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeTable.type_ Ljava/util/List;
         // 165: aload 10
         // 167: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream.flush ()V
         // 16a: aload 0
         // 16b: aload 9
         // 16d: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/ByteString$Output.toByteString ()Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 170: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeTable.unknownFields Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 173: goto 182
         // 176: astore 1
         // 177: aload 0
         // 178: aload 9
         // 17a: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/ByteString$Output.toByteString ()Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 17d: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeTable.unknownFields Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 180: aload 1
         // 181: athrow
         // 182: aload 0
         // 183: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeTable.makeExtensionsImmutable ()V
         // 186: return
         // 187: astore 2
         // 188: goto 135
         // 18b: astore 1
         // 18c: goto 16a
      }

      private TypeTable(GeneratedMessageLite.Builder var1) {
         super(var1);
         this.unknownFields = var1.getUnknownFields();
      }

      private TypeTable(boolean var1) {
         this.unknownFields = ByteString.EMPTY;
      }

      public static ProtoBuf.TypeTable getDefaultInstance() {
         return defaultInstance;
      }

      private void initFields() {
         this.type_ = Collections.emptyList();
         this.firstNullable_ = -1;
      }

      public static ProtoBuf.TypeTable.Builder newBuilder() {
         return ProtoBuf.TypeTable.Builder.create();
      }

      public static ProtoBuf.TypeTable.Builder newBuilder(ProtoBuf.TypeTable var0) {
         return newBuilder().mergeFrom(var0);
      }

      public ProtoBuf.TypeTable getDefaultInstanceForType() {
         return defaultInstance;
      }

      public int getFirstNullable() {
         return this.firstNullable_;
      }

      @Override
      public Parser<ProtoBuf.TypeTable> getParserForType() {
         return PARSER;
      }

      @Override
      public int getSerializedSize() {
         int var1 = this.memoizedSerializedSize;
         if (var1 != -1) {
            return var1;
         } else {
            int var2 = 0;

            for (var1 = 0; var2 < this.type_.size(); var2++) {
               var1 += CodedOutputStream.computeMessageSize(1, this.type_.get(var2));
            }

            var2 = var1;
            if ((this.bitField0_ & 1) == 1) {
               var2 = var1 + CodedOutputStream.computeInt32Size(2, this.firstNullable_);
            }

            var1 = var2 + this.unknownFields.size();
            this.memoizedSerializedSize = var1;
            return var1;
         }
      }

      public ProtoBuf.Type getType(int var1) {
         return this.type_.get(var1);
      }

      public int getTypeCount() {
         return this.type_.size();
      }

      public List<ProtoBuf.Type> getTypeList() {
         return this.type_;
      }

      public boolean hasFirstNullable() {
         int var1 = this.bitField0_;
         boolean var2 = true;
         if ((var1 & 1) != 1) {
            var2 = false;
         }

         return var2;
      }

      @Override
      public final boolean isInitialized() {
         byte var1 = this.memoizedIsInitialized;
         if (var1 == 1) {
            return true;
         } else if (var1 == 0) {
            return false;
         } else {
            for (int var2 = 0; var2 < this.getTypeCount(); var2++) {
               if (!this.getType(var2).isInitialized()) {
                  this.memoizedIsInitialized = 0;
                  return false;
               }
            }

            this.memoizedIsInitialized = 1;
            return true;
         }
      }

      public ProtoBuf.TypeTable.Builder newBuilderForType() {
         return newBuilder();
      }

      public ProtoBuf.TypeTable.Builder toBuilder() {
         return newBuilder(this);
      }

      @Override
      public void writeTo(CodedOutputStream var1) throws IOException {
         this.getSerializedSize();

         for (int var2 = 0; var2 < this.type_.size(); var2++) {
            var1.writeMessage(1, this.type_.get(var2));
         }

         if ((this.bitField0_ & 1) == 1) {
            var1.writeInt32(2, this.firstNullable_);
         }

         var1.writeRawBytes(this.unknownFields);
      }

      public static final class Builder
         extends GeneratedMessageLite.Builder<ProtoBuf.TypeTable, ProtoBuf.TypeTable.Builder>
         implements ProtoBuf$TypeTableOrBuilder {
         private int bitField0_;
         private int firstNullable_;
         private List<ProtoBuf.Type> type_ = Collections.emptyList();

         private Builder() {
            this.firstNullable_ = -1;
            this.maybeForceBuilderInitialization();
         }

         private static ProtoBuf.TypeTable.Builder create() {
            return new ProtoBuf.TypeTable.Builder();
         }

         private void ensureTypeIsMutable() {
            if ((this.bitField0_ & 1) != 1) {
               this.type_ = new ArrayList<>(this.type_);
               this.bitField0_ |= 1;
            }
         }

         private void maybeForceBuilderInitialization() {
         }

         public ProtoBuf.TypeTable build() {
            ProtoBuf.TypeTable var1 = this.buildPartial();
            if (var1.isInitialized()) {
               return var1;
            } else {
               throw newUninitializedMessageException(var1);
            }
         }

         public ProtoBuf.TypeTable buildPartial() {
            ProtoBuf.TypeTable var3 = new ProtoBuf.TypeTable(this);
            int var2 = this.bitField0_;
            byte var1 = 1;
            if ((var2 & 1) == 1) {
               this.type_ = Collections.unmodifiableList(this.type_);
               this.bitField0_ &= -2;
            }

            var3.type_ = this.type_;
            if ((var2 & 2) != 2) {
               var1 = 0;
            }

            var3.firstNullable_ = this.firstNullable_;
            var3.bitField0_ = var1;
            return var3;
         }

         public ProtoBuf.TypeTable.Builder clone() {
            return create().mergeFrom(this.buildPartial());
         }

         public ProtoBuf.TypeTable getDefaultInstanceForType() {
            return ProtoBuf.TypeTable.getDefaultInstance();
         }

         public ProtoBuf.Type getType(int var1) {
            return this.type_.get(var1);
         }

         public int getTypeCount() {
            return this.type_.size();
         }

         @Override
         public final boolean isInitialized() {
            for (int var1 = 0; var1 < this.getTypeCount(); var1++) {
               if (!this.getType(var1).isInitialized()) {
                  return false;
               }
            }

            return true;
         }

         public ProtoBuf.TypeTable.Builder mergeFrom(ProtoBuf.TypeTable var1) {
            if (var1 == ProtoBuf.TypeTable.getDefaultInstance()) {
               return this;
            } else {
               if (!var1.type_.isEmpty()) {
                  if (this.type_.isEmpty()) {
                     this.type_ = var1.type_;
                     this.bitField0_ &= -2;
                  } else {
                     this.ensureTypeIsMutable();
                     this.type_.addAll(var1.type_);
                  }
               }

               if (var1.hasFirstNullable()) {
                  this.setFirstNullable(var1.getFirstNullable());
               }

               this.setUnknownFields(this.getUnknownFields().concat(var1.unknownFields));
               return this;
            }
         }

         public ProtoBuf.TypeTable.Builder mergeFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws IOException {
            Object var3 = null;

            label75: {
               try {
                  var14 = ProtoBuf.TypeTable.PARSER.parsePartialFrom(var1, var2);
                  break label75;
               } catch (InvalidProtocolBufferException var11) {
                  var13 = var11;
                  var15 = (ProtoBuf.TypeTable)var11.getUnfinishedMessage();
               } finally {
                  ;
               }

               try {
                  throw var13;
               } finally {
                  if (var15 != null) {
                     this.mergeFrom(var15);
                  }

                  throw var13;
               }
            }

            if (var14 != null) {
               this.mergeFrom(var14);
            }

            return this;
         }

         public ProtoBuf.TypeTable.Builder setFirstNullable(int var1) {
            this.bitField0_ |= 2;
            this.firstNullable_ = var1;
            return this;
         }
      }
   }

   public static final class ValueParameter extends GeneratedMessageLite.ExtendableMessage<ProtoBuf.ValueParameter> implements ProtoBuf$ValueParameterOrBuilder {
      public static Parser<ProtoBuf.ValueParameter> PARSER = new AbstractParser<ProtoBuf.ValueParameter>() {
         public ProtoBuf.ValueParameter parsePartialFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws InvalidProtocolBufferException {
            return new ProtoBuf.ValueParameter(var1, var2);
         }
      };
      private static final ProtoBuf.ValueParameter defaultInstance;
      private int bitField0_;
      private int flags_;
      private byte memoizedIsInitialized = -1;
      private int memoizedSerializedSize = -1;
      private int name_;
      private int typeId_;
      private ProtoBuf.Type type_;
      private final ByteString unknownFields;
      private int varargElementTypeId_;
      private ProtoBuf.Type varargElementType_;

      static {
         ProtoBuf.ValueParameter var0 = new ProtoBuf.ValueParameter(true);
         defaultInstance = var0;
         var0.initFields();
      }

      private ValueParameter(CodedInputStream param1, ExtensionRegistryLite param2) throws InvalidProtocolBufferException {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         // java.lang.RuntimeException: parsing failure!
         //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
         //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
         //
         // Bytecode:
         // 000: aload 0
         // 001: invokespecial kotlin/reflect/jvm/internal/impl/protobuf/GeneratedMessageLite$ExtendableMessage.<init> ()V
         // 004: aload 0
         // 005: bipush -1
         // 006: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$ValueParameter.memoizedIsInitialized B
         // 009: aload 0
         // 00a: bipush -1
         // 00b: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$ValueParameter.memoizedSerializedSize I
         // 00e: aload 0
         // 00f: invokespecial kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$ValueParameter.initFields ()V
         // 012: invokestatic kotlin/reflect/jvm/internal/impl/protobuf/ByteString.newOutput ()Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString$Output;
         // 015: astore 7
         // 017: aload 7
         // 019: bipush 1
         // 01a: invokestatic kotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream.newInstance (Ljava/io/OutputStream;I)Lkotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream;
         // 01d: astore 8
         // 01f: bipush 0
         // 020: istore 3
         // 021: iload 3
         // 022: ifne 1a5
         // 025: aload 1
         // 026: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readTag ()I
         // 029: istore 4
         // 02b: iload 4
         // 02d: ifeq 15f
         // 030: iload 4
         // 032: bipush 8
         // 034: if_icmpeq 14a
         // 037: iload 4
         // 039: bipush 16
         // 03b: if_icmpeq 135
         // 03e: aconst_null
         // 03f: astore 6
         // 041: aconst_null
         // 042: astore 5
         // 044: iload 4
         // 046: bipush 26
         // 048: if_icmpeq 0e8
         // 04b: iload 4
         // 04d: bipush 34
         // 04f: if_icmpeq 09c
         // 052: iload 4
         // 054: bipush 40
         // 056: if_icmpeq 086
         // 059: iload 4
         // 05b: bipush 48
         // 05d: if_icmpeq 070
         // 060: aload 0
         // 061: aload 1
         // 062: aload 8
         // 064: aload 2
         // 065: iload 4
         // 067: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$ValueParameter.parseUnknownField (Lkotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream;Lkotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream;Lkotlin/reflect/jvm/internal/impl/protobuf/ExtensionRegistryLite;I)Z
         // 06a: ifne 021
         // 06d: goto 15f
         // 070: aload 0
         // 071: aload 0
         // 072: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$ValueParameter.bitField0_ I
         // 075: bipush 32
         // 077: ior
         // 078: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$ValueParameter.bitField0_ I
         // 07b: aload 0
         // 07c: aload 1
         // 07d: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readInt32 ()I
         // 080: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$ValueParameter.varargElementTypeId_ I
         // 083: goto 021
         // 086: aload 0
         // 087: aload 0
         // 088: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$ValueParameter.bitField0_ I
         // 08b: bipush 8
         // 08d: ior
         // 08e: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$ValueParameter.bitField0_ I
         // 091: aload 0
         // 092: aload 1
         // 093: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readInt32 ()I
         // 096: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$ValueParameter.typeId_ I
         // 099: goto 021
         // 09c: aload 0
         // 09d: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$ValueParameter.bitField0_ I
         // 0a0: bipush 16
         // 0a2: iand
         // 0a3: bipush 16
         // 0a5: if_icmpne 0b1
         // 0a8: aload 0
         // 0a9: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$ValueParameter.varargElementType_ Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;
         // 0ac: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type.toBuilder ()Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type$Builder;
         // 0af: astore 5
         // 0b1: aload 1
         // 0b2: getstatic kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type.PARSER Lkotlin/reflect/jvm/internal/impl/protobuf/Parser;
         // 0b5: aload 2
         // 0b6: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readMessage (Lkotlin/reflect/jvm/internal/impl/protobuf/Parser;Lkotlin/reflect/jvm/internal/impl/protobuf/ExtensionRegistryLite;)Lkotlin/reflect/jvm/internal/impl/protobuf/MessageLite;
         // 0b9: checkcast kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type
         // 0bc: astore 6
         // 0be: aload 0
         // 0bf: aload 6
         // 0c1: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$ValueParameter.varargElementType_ Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;
         // 0c4: aload 5
         // 0c6: ifnull 0da
         // 0c9: aload 5
         // 0cb: aload 6
         // 0cd: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type$Builder.mergeFrom (Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;)Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type$Builder;
         // 0d0: pop
         // 0d1: aload 0
         // 0d2: aload 5
         // 0d4: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type$Builder.buildPartial ()Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;
         // 0d7: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$ValueParameter.varargElementType_ Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;
         // 0da: aload 0
         // 0db: aload 0
         // 0dc: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$ValueParameter.bitField0_ I
         // 0df: bipush 16
         // 0e1: ior
         // 0e2: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$ValueParameter.bitField0_ I
         // 0e5: goto 021
         // 0e8: aload 6
         // 0ea: astore 5
         // 0ec: aload 0
         // 0ed: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$ValueParameter.bitField0_ I
         // 0f0: bipush 4
         // 0f1: iand
         // 0f2: bipush 4
         // 0f3: if_icmpne 0ff
         // 0f6: aload 0
         // 0f7: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$ValueParameter.type_ Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;
         // 0fa: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type.toBuilder ()Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type$Builder;
         // 0fd: astore 5
         // 0ff: aload 1
         // 100: getstatic kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type.PARSER Lkotlin/reflect/jvm/internal/impl/protobuf/Parser;
         // 103: aload 2
         // 104: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readMessage (Lkotlin/reflect/jvm/internal/impl/protobuf/Parser;Lkotlin/reflect/jvm/internal/impl/protobuf/ExtensionRegistryLite;)Lkotlin/reflect/jvm/internal/impl/protobuf/MessageLite;
         // 107: checkcast kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type
         // 10a: astore 6
         // 10c: aload 0
         // 10d: aload 6
         // 10f: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$ValueParameter.type_ Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;
         // 112: aload 5
         // 114: ifnull 128
         // 117: aload 5
         // 119: aload 6
         // 11b: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type$Builder.mergeFrom (Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;)Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type$Builder;
         // 11e: pop
         // 11f: aload 0
         // 120: aload 5
         // 122: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type$Builder.buildPartial ()Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;
         // 125: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$ValueParameter.type_ Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;
         // 128: aload 0
         // 129: aload 0
         // 12a: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$ValueParameter.bitField0_ I
         // 12d: bipush 4
         // 12e: ior
         // 12f: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$ValueParameter.bitField0_ I
         // 132: goto 021
         // 135: aload 0
         // 136: aload 0
         // 137: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$ValueParameter.bitField0_ I
         // 13a: bipush 2
         // 13b: ior
         // 13c: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$ValueParameter.bitField0_ I
         // 13f: aload 0
         // 140: aload 1
         // 141: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readInt32 ()I
         // 144: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$ValueParameter.name_ I
         // 147: goto 021
         // 14a: aload 0
         // 14b: aload 0
         // 14c: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$ValueParameter.bitField0_ I
         // 14f: bipush 1
         // 150: ior
         // 151: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$ValueParameter.bitField0_ I
         // 154: aload 0
         // 155: aload 1
         // 156: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readInt32 ()I
         // 159: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$ValueParameter.flags_ I
         // 15c: goto 021
         // 15f: bipush 1
         // 160: istore 3
         // 161: goto 021
         // 164: astore 1
         // 165: goto 182
         // 168: astore 2
         // 169: new kotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException
         // 16c: astore 1
         // 16d: aload 1
         // 16e: aload 2
         // 16f: invokevirtual java/io/IOException.getMessage ()Ljava/lang/String;
         // 172: invokespecial kotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException.<init> (Ljava/lang/String;)V
         // 175: aload 1
         // 176: aload 0
         // 177: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException.setUnfinishedMessage (Lkotlin/reflect/jvm/internal/impl/protobuf/MessageLite;)Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;
         // 17a: athrow
         // 17b: astore 1
         // 17c: aload 1
         // 17d: aload 0
         // 17e: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException.setUnfinishedMessage (Lkotlin/reflect/jvm/internal/impl/protobuf/MessageLite;)Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;
         // 181: athrow
         // 182: aload 8
         // 184: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream.flush ()V
         // 187: aload 0
         // 188: aload 7
         // 18a: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/ByteString$Output.toByteString ()Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 18d: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$ValueParameter.unknownFields Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 190: goto 19f
         // 193: astore 1
         // 194: aload 0
         // 195: aload 7
         // 197: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/ByteString$Output.toByteString ()Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 19a: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$ValueParameter.unknownFields Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 19d: aload 1
         // 19e: athrow
         // 19f: aload 0
         // 1a0: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$ValueParameter.makeExtensionsImmutable ()V
         // 1a3: aload 1
         // 1a4: athrow
         // 1a5: aload 8
         // 1a7: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream.flush ()V
         // 1aa: aload 0
         // 1ab: aload 7
         // 1ad: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/ByteString$Output.toByteString ()Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 1b0: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$ValueParameter.unknownFields Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 1b3: goto 1c2
         // 1b6: astore 1
         // 1b7: aload 0
         // 1b8: aload 7
         // 1ba: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/ByteString$Output.toByteString ()Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 1bd: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$ValueParameter.unknownFields Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 1c0: aload 1
         // 1c1: athrow
         // 1c2: aload 0
         // 1c3: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$ValueParameter.makeExtensionsImmutable ()V
         // 1c6: return
         // 1c7: astore 2
         // 1c8: goto 187
         // 1cb: astore 1
         // 1cc: goto 1aa
      }

      private ValueParameter(GeneratedMessageLite.ExtendableBuilder<ProtoBuf.ValueParameter, ?> var1) {
         super(var1);
         this.unknownFields = var1.getUnknownFields();
      }

      private ValueParameter(boolean var1) {
         this.unknownFields = ByteString.EMPTY;
      }

      public static ProtoBuf.ValueParameter getDefaultInstance() {
         return defaultInstance;
      }

      private void initFields() {
         this.flags_ = 0;
         this.name_ = 0;
         this.type_ = ProtoBuf.Type.getDefaultInstance();
         this.typeId_ = 0;
         this.varargElementType_ = ProtoBuf.Type.getDefaultInstance();
         this.varargElementTypeId_ = 0;
      }

      public static ProtoBuf.ValueParameter.Builder newBuilder() {
         return ProtoBuf.ValueParameter.Builder.create();
      }

      public static ProtoBuf.ValueParameter.Builder newBuilder(ProtoBuf.ValueParameter var0) {
         return newBuilder().mergeFrom(var0);
      }

      public ProtoBuf.ValueParameter getDefaultInstanceForType() {
         return defaultInstance;
      }

      public int getFlags() {
         return this.flags_;
      }

      public int getName() {
         return this.name_;
      }

      @Override
      public Parser<ProtoBuf.ValueParameter> getParserForType() {
         return PARSER;
      }

      @Override
      public int getSerializedSize() {
         int var1 = this.memoizedSerializedSize;
         if (var1 != -1) {
            return var1;
         } else {
            int var2 = 0;
            if ((this.bitField0_ & 1) == 1) {
               var2 = 0 + CodedOutputStream.computeInt32Size(1, this.flags_);
            }

            var1 = var2;
            if ((this.bitField0_ & 2) == 2) {
               var1 = var2 + CodedOutputStream.computeInt32Size(2, this.name_);
            }

            var2 = var1;
            if ((this.bitField0_ & 4) == 4) {
               var2 = var1 + CodedOutputStream.computeMessageSize(3, this.type_);
            }

            int var3 = var2;
            if ((this.bitField0_ & 16) == 16) {
               var3 = var2 + CodedOutputStream.computeMessageSize(4, this.varargElementType_);
            }

            var1 = var3;
            if ((this.bitField0_ & 8) == 8) {
               var1 = var3 + CodedOutputStream.computeInt32Size(5, this.typeId_);
            }

            var2 = var1;
            if ((this.bitField0_ & 32) == 32) {
               var2 = var1 + CodedOutputStream.computeInt32Size(6, this.varargElementTypeId_);
            }

            var1 = var2 + this.extensionsSerializedSize() + this.unknownFields.size();
            this.memoizedSerializedSize = var1;
            return var1;
         }
      }

      public ProtoBuf.Type getType() {
         return this.type_;
      }

      public int getTypeId() {
         return this.typeId_;
      }

      public ProtoBuf.Type getVarargElementType() {
         return this.varargElementType_;
      }

      public int getVarargElementTypeId() {
         return this.varargElementTypeId_;
      }

      public boolean hasFlags() {
         int var1 = this.bitField0_;
         boolean var2 = true;
         if ((var1 & 1) != 1) {
            var2 = false;
         }

         return var2;
      }

      public boolean hasName() {
         boolean var1;
         if ((this.bitField0_ & 2) == 2) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean hasType() {
         boolean var1;
         if ((this.bitField0_ & 4) == 4) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean hasTypeId() {
         boolean var1;
         if ((this.bitField0_ & 8) == 8) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean hasVarargElementType() {
         boolean var1;
         if ((this.bitField0_ & 16) == 16) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean hasVarargElementTypeId() {
         boolean var1;
         if ((this.bitField0_ & 32) == 32) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      @Override
      public final boolean isInitialized() {
         byte var1 = this.memoizedIsInitialized;
         if (var1 == 1) {
            return true;
         } else if (var1 == 0) {
            return false;
         } else if (!this.hasName()) {
            this.memoizedIsInitialized = 0;
            return false;
         } else if (this.hasType() && !this.getType().isInitialized()) {
            this.memoizedIsInitialized = 0;
            return false;
         } else if (this.hasVarargElementType() && !this.getVarargElementType().isInitialized()) {
            this.memoizedIsInitialized = 0;
            return false;
         } else if (!this.extensionsAreInitialized()) {
            this.memoizedIsInitialized = 0;
            return false;
         } else {
            this.memoizedIsInitialized = 1;
            return true;
         }
      }

      public ProtoBuf.ValueParameter.Builder newBuilderForType() {
         return newBuilder();
      }

      public ProtoBuf.ValueParameter.Builder toBuilder() {
         return newBuilder(this);
      }

      @Override
      public void writeTo(CodedOutputStream var1) throws IOException {
         this.getSerializedSize();
         GeneratedMessageLite.ExtendableMessage.ExtensionWriter var2 = this.newExtensionWriter();
         if ((this.bitField0_ & 1) == 1) {
            var1.writeInt32(1, this.flags_);
         }

         if ((this.bitField0_ & 2) == 2) {
            var1.writeInt32(2, this.name_);
         }

         if ((this.bitField0_ & 4) == 4) {
            var1.writeMessage(3, this.type_);
         }

         if ((this.bitField0_ & 16) == 16) {
            var1.writeMessage(4, this.varargElementType_);
         }

         if ((this.bitField0_ & 8) == 8) {
            var1.writeInt32(5, this.typeId_);
         }

         if ((this.bitField0_ & 32) == 32) {
            var1.writeInt32(6, this.varargElementTypeId_);
         }

         var2.writeUntil(200, var1);
         var1.writeRawBytes(this.unknownFields);
      }

      public static final class Builder
         extends GeneratedMessageLite.ExtendableBuilder<ProtoBuf.ValueParameter, ProtoBuf.ValueParameter.Builder>
         implements ProtoBuf$ValueParameterOrBuilder {
         private int bitField0_;
         private int flags_;
         private int name_;
         private int typeId_;
         private ProtoBuf.Type type_ = ProtoBuf.Type.getDefaultInstance();
         private int varargElementTypeId_;
         private ProtoBuf.Type varargElementType_ = ProtoBuf.Type.getDefaultInstance();

         private Builder() {
            this.maybeForceBuilderInitialization();
         }

         private static ProtoBuf.ValueParameter.Builder create() {
            return new ProtoBuf.ValueParameter.Builder();
         }

         private void maybeForceBuilderInitialization() {
         }

         public ProtoBuf.ValueParameter build() {
            ProtoBuf.ValueParameter var1 = this.buildPartial();
            if (var1.isInitialized()) {
               return var1;
            } else {
               throw newUninitializedMessageException(var1);
            }
         }

         public ProtoBuf.ValueParameter buildPartial() {
            ProtoBuf.ValueParameter var4 = new ProtoBuf.ValueParameter(this);
            int var3 = this.bitField0_;
            int var2 = 1;
            if ((var3 & 1) != 1) {
               var2 = 0;
            }

            var4.flags_ = this.flags_;
            int var1 = var2;
            if ((var3 & 2) == 2) {
               var1 = var2 | 2;
            }

            var4.name_ = this.name_;
            var2 = var1;
            if ((var3 & 4) == 4) {
               var2 = var1 | 4;
            }

            var4.type_ = this.type_;
            var1 = var2;
            if ((var3 & 8) == 8) {
               var1 = var2 | 8;
            }

            var4.typeId_ = this.typeId_;
            var2 = var1;
            if ((var3 & 16) == 16) {
               var2 = var1 | 16;
            }

            var4.varargElementType_ = this.varargElementType_;
            var1 = var2;
            if ((var3 & 32) == 32) {
               var1 = var2 | 32;
            }

            var4.varargElementTypeId_ = this.varargElementTypeId_;
            var4.bitField0_ = var1;
            return var4;
         }

         public ProtoBuf.ValueParameter.Builder clone() {
            return create().mergeFrom(this.buildPartial());
         }

         public ProtoBuf.ValueParameter getDefaultInstanceForType() {
            return ProtoBuf.ValueParameter.getDefaultInstance();
         }

         public ProtoBuf.Type getType() {
            return this.type_;
         }

         public ProtoBuf.Type getVarargElementType() {
            return this.varargElementType_;
         }

         public boolean hasName() {
            boolean var1;
            if ((this.bitField0_ & 2) == 2) {
               var1 = true;
            } else {
               var1 = false;
            }

            return var1;
         }

         public boolean hasType() {
            boolean var1;
            if ((this.bitField0_ & 4) == 4) {
               var1 = true;
            } else {
               var1 = false;
            }

            return var1;
         }

         public boolean hasVarargElementType() {
            boolean var1;
            if ((this.bitField0_ & 16) == 16) {
               var1 = true;
            } else {
               var1 = false;
            }

            return var1;
         }

         @Override
         public final boolean isInitialized() {
            if (!this.hasName()) {
               return false;
            } else if (this.hasType() && !this.getType().isInitialized()) {
               return false;
            } else {
               return this.hasVarargElementType() && !this.getVarargElementType().isInitialized() ? false : this.extensionsAreInitialized();
            }
         }

         public ProtoBuf.ValueParameter.Builder mergeFrom(ProtoBuf.ValueParameter var1) {
            if (var1 == ProtoBuf.ValueParameter.getDefaultInstance()) {
               return this;
            } else {
               if (var1.hasFlags()) {
                  this.setFlags(var1.getFlags());
               }

               if (var1.hasName()) {
                  this.setName(var1.getName());
               }

               if (var1.hasType()) {
                  this.mergeType(var1.getType());
               }

               if (var1.hasTypeId()) {
                  this.setTypeId(var1.getTypeId());
               }

               if (var1.hasVarargElementType()) {
                  this.mergeVarargElementType(var1.getVarargElementType());
               }

               if (var1.hasVarargElementTypeId()) {
                  this.setVarargElementTypeId(var1.getVarargElementTypeId());
               }

               this.mergeExtensionFields(var1);
               this.setUnknownFields(this.getUnknownFields().concat(var1.unknownFields));
               return this;
            }
         }

         public ProtoBuf.ValueParameter.Builder mergeFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws IOException {
            Object var3 = null;

            label75: {
               try {
                  var14 = ProtoBuf.ValueParameter.PARSER.parsePartialFrom(var1, var2);
                  break label75;
               } catch (InvalidProtocolBufferException var11) {
                  var13 = var11;
                  var15 = (ProtoBuf.ValueParameter)var11.getUnfinishedMessage();
               } finally {
                  ;
               }

               try {
                  throw var13;
               } finally {
                  if (var15 != null) {
                     this.mergeFrom(var15);
                  }

                  throw var13;
               }
            }

            if (var14 != null) {
               this.mergeFrom(var14);
            }

            return this;
         }

         public ProtoBuf.ValueParameter.Builder mergeType(ProtoBuf.Type var1) {
            if ((this.bitField0_ & 4) == 4 && this.type_ != ProtoBuf.Type.getDefaultInstance()) {
               this.type_ = ProtoBuf.Type.newBuilder(this.type_).mergeFrom(var1).buildPartial();
            } else {
               this.type_ = var1;
            }

            this.bitField0_ |= 4;
            return this;
         }

         public ProtoBuf.ValueParameter.Builder mergeVarargElementType(ProtoBuf.Type var1) {
            if ((this.bitField0_ & 16) == 16 && this.varargElementType_ != ProtoBuf.Type.getDefaultInstance()) {
               this.varargElementType_ = ProtoBuf.Type.newBuilder(this.varargElementType_).mergeFrom(var1).buildPartial();
            } else {
               this.varargElementType_ = var1;
            }

            this.bitField0_ |= 16;
            return this;
         }

         public ProtoBuf.ValueParameter.Builder setFlags(int var1) {
            this.bitField0_ |= 1;
            this.flags_ = var1;
            return this;
         }

         public ProtoBuf.ValueParameter.Builder setName(int var1) {
            this.bitField0_ |= 2;
            this.name_ = var1;
            return this;
         }

         public ProtoBuf.ValueParameter.Builder setTypeId(int var1) {
            this.bitField0_ |= 8;
            this.typeId_ = var1;
            return this;
         }

         public ProtoBuf.ValueParameter.Builder setVarargElementTypeId(int var1) {
            this.bitField0_ |= 32;
            this.varargElementTypeId_ = var1;
            return this;
         }
      }
   }

   public static final class VersionRequirement extends GeneratedMessageLite implements ProtoBuf$VersionRequirementOrBuilder {
      public static Parser<ProtoBuf.VersionRequirement> PARSER = new AbstractParser<ProtoBuf.VersionRequirement>() {
         public ProtoBuf.VersionRequirement parsePartialFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws InvalidProtocolBufferException {
            return new ProtoBuf.VersionRequirement(var1, var2);
         }
      };
      private static final ProtoBuf.VersionRequirement defaultInstance;
      private int bitField0_;
      private int errorCode_;
      private ProtoBuf.VersionRequirement.Level level_;
      private byte memoizedIsInitialized = -1;
      private int memoizedSerializedSize = -1;
      private int message_;
      private final ByteString unknownFields;
      private int versionFull_;
      private ProtoBuf.VersionRequirement.VersionKind versionKind_;
      private int version_;

      static {
         ProtoBuf.VersionRequirement var0 = new ProtoBuf.VersionRequirement(true);
         defaultInstance = var0;
         var0.initFields();
      }

      private VersionRequirement(CodedInputStream param1, ExtensionRegistryLite param2) throws InvalidProtocolBufferException {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         // java.lang.RuntimeException: parsing failure!
         //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
         //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
         //
         // Bytecode:
         // 000: aload 0
         // 001: invokespecial kotlin/reflect/jvm/internal/impl/protobuf/GeneratedMessageLite.<init> ()V
         // 004: aload 0
         // 005: bipush -1
         // 006: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$VersionRequirement.memoizedIsInitialized B
         // 009: aload 0
         // 00a: bipush -1
         // 00b: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$VersionRequirement.memoizedSerializedSize I
         // 00e: aload 0
         // 00f: invokespecial kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$VersionRequirement.initFields ()V
         // 012: invokestatic kotlin/reflect/jvm/internal/impl/protobuf/ByteString.newOutput ()Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString$Output;
         // 015: astore 6
         // 017: aload 6
         // 019: bipush 1
         // 01a: invokestatic kotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream.newInstance (Ljava/io/OutputStream;I)Lkotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream;
         // 01d: astore 7
         // 01f: bipush 0
         // 020: istore 3
         // 021: iload 3
         // 022: ifne 173
         // 025: aload 1
         // 026: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readTag ()I
         // 029: istore 4
         // 02b: iload 4
         // 02d: ifeq 12d
         // 030: iload 4
         // 032: bipush 8
         // 034: if_icmpeq 118
         // 037: iload 4
         // 039: bipush 16
         // 03b: if_icmpeq 103
         // 03e: iload 4
         // 040: bipush 24
         // 042: if_icmpeq 0cd
         // 045: iload 4
         // 047: bipush 32
         // 049: if_icmpeq 0b7
         // 04c: iload 4
         // 04e: bipush 40
         // 050: if_icmpeq 0a1
         // 053: iload 4
         // 055: bipush 48
         // 057: if_icmpeq 06a
         // 05a: aload 0
         // 05b: aload 1
         // 05c: aload 7
         // 05e: aload 2
         // 05f: iload 4
         // 061: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$VersionRequirement.parseUnknownField (Lkotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream;Lkotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream;Lkotlin/reflect/jvm/internal/impl/protobuf/ExtensionRegistryLite;I)Z
         // 064: ifne 021
         // 067: goto 12d
         // 06a: aload 1
         // 06b: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readEnum ()I
         // 06e: istore 5
         // 070: iload 5
         // 072: invokestatic kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$VersionRequirement$VersionKind.valueOf (I)Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$VersionRequirement$VersionKind;
         // 075: astore 8
         // 077: aload 8
         // 079: ifnonnull 08d
         // 07c: aload 7
         // 07e: iload 4
         // 080: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream.writeRawVarint32 (I)V
         // 083: aload 7
         // 085: iload 5
         // 087: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream.writeRawVarint32 (I)V
         // 08a: goto 021
         // 08d: aload 0
         // 08e: aload 0
         // 08f: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$VersionRequirement.bitField0_ I
         // 092: bipush 32
         // 094: ior
         // 095: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$VersionRequirement.bitField0_ I
         // 098: aload 0
         // 099: aload 8
         // 09b: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$VersionRequirement.versionKind_ Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$VersionRequirement$VersionKind;
         // 09e: goto 021
         // 0a1: aload 0
         // 0a2: aload 0
         // 0a3: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$VersionRequirement.bitField0_ I
         // 0a6: bipush 16
         // 0a8: ior
         // 0a9: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$VersionRequirement.bitField0_ I
         // 0ac: aload 0
         // 0ad: aload 1
         // 0ae: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readInt32 ()I
         // 0b1: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$VersionRequirement.message_ I
         // 0b4: goto 021
         // 0b7: aload 0
         // 0b8: aload 0
         // 0b9: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$VersionRequirement.bitField0_ I
         // 0bc: bipush 8
         // 0be: ior
         // 0bf: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$VersionRequirement.bitField0_ I
         // 0c2: aload 0
         // 0c3: aload 1
         // 0c4: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readInt32 ()I
         // 0c7: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$VersionRequirement.errorCode_ I
         // 0ca: goto 021
         // 0cd: aload 1
         // 0ce: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readEnum ()I
         // 0d1: istore 5
         // 0d3: iload 5
         // 0d5: invokestatic kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$VersionRequirement$Level.valueOf (I)Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$VersionRequirement$Level;
         // 0d8: astore 8
         // 0da: aload 8
         // 0dc: ifnonnull 0f0
         // 0df: aload 7
         // 0e1: iload 4
         // 0e3: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream.writeRawVarint32 (I)V
         // 0e6: aload 7
         // 0e8: iload 5
         // 0ea: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream.writeRawVarint32 (I)V
         // 0ed: goto 021
         // 0f0: aload 0
         // 0f1: aload 0
         // 0f2: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$VersionRequirement.bitField0_ I
         // 0f5: bipush 4
         // 0f6: ior
         // 0f7: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$VersionRequirement.bitField0_ I
         // 0fa: aload 0
         // 0fb: aload 8
         // 0fd: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$VersionRequirement.level_ Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$VersionRequirement$Level;
         // 100: goto 021
         // 103: aload 0
         // 104: aload 0
         // 105: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$VersionRequirement.bitField0_ I
         // 108: bipush 2
         // 109: ior
         // 10a: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$VersionRequirement.bitField0_ I
         // 10d: aload 0
         // 10e: aload 1
         // 10f: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readInt32 ()I
         // 112: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$VersionRequirement.versionFull_ I
         // 115: goto 021
         // 118: aload 0
         // 119: aload 0
         // 11a: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$VersionRequirement.bitField0_ I
         // 11d: bipush 1
         // 11e: ior
         // 11f: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$VersionRequirement.bitField0_ I
         // 122: aload 0
         // 123: aload 1
         // 124: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readInt32 ()I
         // 127: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$VersionRequirement.version_ I
         // 12a: goto 021
         // 12d: bipush 1
         // 12e: istore 3
         // 12f: goto 021
         // 132: astore 1
         // 133: goto 150
         // 136: astore 2
         // 137: new kotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException
         // 13a: astore 1
         // 13b: aload 1
         // 13c: aload 2
         // 13d: invokevirtual java/io/IOException.getMessage ()Ljava/lang/String;
         // 140: invokespecial kotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException.<init> (Ljava/lang/String;)V
         // 143: aload 1
         // 144: aload 0
         // 145: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException.setUnfinishedMessage (Lkotlin/reflect/jvm/internal/impl/protobuf/MessageLite;)Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;
         // 148: athrow
         // 149: astore 1
         // 14a: aload 1
         // 14b: aload 0
         // 14c: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException.setUnfinishedMessage (Lkotlin/reflect/jvm/internal/impl/protobuf/MessageLite;)Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;
         // 14f: athrow
         // 150: aload 7
         // 152: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream.flush ()V
         // 155: aload 0
         // 156: aload 6
         // 158: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/ByteString$Output.toByteString ()Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 15b: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$VersionRequirement.unknownFields Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 15e: goto 16d
         // 161: astore 1
         // 162: aload 0
         // 163: aload 6
         // 165: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/ByteString$Output.toByteString ()Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 168: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$VersionRequirement.unknownFields Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 16b: aload 1
         // 16c: athrow
         // 16d: aload 0
         // 16e: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$VersionRequirement.makeExtensionsImmutable ()V
         // 171: aload 1
         // 172: athrow
         // 173: aload 7
         // 175: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream.flush ()V
         // 178: aload 0
         // 179: aload 6
         // 17b: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/ByteString$Output.toByteString ()Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 17e: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$VersionRequirement.unknownFields Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 181: goto 190
         // 184: astore 1
         // 185: aload 0
         // 186: aload 6
         // 188: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/ByteString$Output.toByteString ()Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 18b: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$VersionRequirement.unknownFields Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 18e: aload 1
         // 18f: athrow
         // 190: aload 0
         // 191: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$VersionRequirement.makeExtensionsImmutable ()V
         // 194: return
         // 195: astore 2
         // 196: goto 155
         // 199: astore 1
         // 19a: goto 178
      }

      private VersionRequirement(GeneratedMessageLite.Builder var1) {
         super(var1);
         this.unknownFields = var1.getUnknownFields();
      }

      private VersionRequirement(boolean var1) {
         this.unknownFields = ByteString.EMPTY;
      }

      public static ProtoBuf.VersionRequirement getDefaultInstance() {
         return defaultInstance;
      }

      private void initFields() {
         this.version_ = 0;
         this.versionFull_ = 0;
         this.level_ = ProtoBuf.VersionRequirement.Level.ERROR;
         this.errorCode_ = 0;
         this.message_ = 0;
         this.versionKind_ = ProtoBuf.VersionRequirement.VersionKind.LANGUAGE_VERSION;
      }

      public static ProtoBuf.VersionRequirement.Builder newBuilder() {
         return ProtoBuf.VersionRequirement.Builder.create();
      }

      public static ProtoBuf.VersionRequirement.Builder newBuilder(ProtoBuf.VersionRequirement var0) {
         return newBuilder().mergeFrom(var0);
      }

      public ProtoBuf.VersionRequirement getDefaultInstanceForType() {
         return defaultInstance;
      }

      public int getErrorCode() {
         return this.errorCode_;
      }

      public ProtoBuf.VersionRequirement.Level getLevel() {
         return this.level_;
      }

      public int getMessage() {
         return this.message_;
      }

      @Override
      public Parser<ProtoBuf.VersionRequirement> getParserForType() {
         return PARSER;
      }

      @Override
      public int getSerializedSize() {
         int var1 = this.memoizedSerializedSize;
         if (var1 != -1) {
            return var1;
         } else {
            var1 = 0;
            if ((this.bitField0_ & 1) == 1) {
               var1 = 0 + CodedOutputStream.computeInt32Size(1, this.version_);
            }

            int var2 = var1;
            if ((this.bitField0_ & 2) == 2) {
               var2 = var1 + CodedOutputStream.computeInt32Size(2, this.versionFull_);
            }

            var1 = var2;
            if ((this.bitField0_ & 4) == 4) {
               var1 = var2 + CodedOutputStream.computeEnumSize(3, this.level_.getNumber());
            }

            var2 = var1;
            if ((this.bitField0_ & 8) == 8) {
               var2 = var1 + CodedOutputStream.computeInt32Size(4, this.errorCode_);
            }

            var1 = var2;
            if ((this.bitField0_ & 16) == 16) {
               var1 = var2 + CodedOutputStream.computeInt32Size(5, this.message_);
            }

            var2 = var1;
            if ((this.bitField0_ & 32) == 32) {
               var2 = var1 + CodedOutputStream.computeEnumSize(6, this.versionKind_.getNumber());
            }

            var1 = var2 + this.unknownFields.size();
            this.memoizedSerializedSize = var1;
            return var1;
         }
      }

      public int getVersion() {
         return this.version_;
      }

      public int getVersionFull() {
         return this.versionFull_;
      }

      public ProtoBuf.VersionRequirement.VersionKind getVersionKind() {
         return this.versionKind_;
      }

      public boolean hasErrorCode() {
         boolean var1;
         if ((this.bitField0_ & 8) == 8) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean hasLevel() {
         boolean var1;
         if ((this.bitField0_ & 4) == 4) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean hasMessage() {
         boolean var1;
         if ((this.bitField0_ & 16) == 16) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean hasVersion() {
         int var1 = this.bitField0_;
         boolean var2 = true;
         if ((var1 & 1) != 1) {
            var2 = false;
         }

         return var2;
      }

      public boolean hasVersionFull() {
         boolean var1;
         if ((this.bitField0_ & 2) == 2) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean hasVersionKind() {
         boolean var1;
         if ((this.bitField0_ & 32) == 32) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      @Override
      public final boolean isInitialized() {
         byte var1 = this.memoizedIsInitialized;
         if (var1 == 1) {
            return true;
         } else if (var1 == 0) {
            return false;
         } else {
            this.memoizedIsInitialized = 1;
            return true;
         }
      }

      public ProtoBuf.VersionRequirement.Builder newBuilderForType() {
         return newBuilder();
      }

      public ProtoBuf.VersionRequirement.Builder toBuilder() {
         return newBuilder(this);
      }

      @Override
      public void writeTo(CodedOutputStream var1) throws IOException {
         this.getSerializedSize();
         if ((this.bitField0_ & 1) == 1) {
            var1.writeInt32(1, this.version_);
         }

         if ((this.bitField0_ & 2) == 2) {
            var1.writeInt32(2, this.versionFull_);
         }

         if ((this.bitField0_ & 4) == 4) {
            var1.writeEnum(3, this.level_.getNumber());
         }

         if ((this.bitField0_ & 8) == 8) {
            var1.writeInt32(4, this.errorCode_);
         }

         if ((this.bitField0_ & 16) == 16) {
            var1.writeInt32(5, this.message_);
         }

         if ((this.bitField0_ & 32) == 32) {
            var1.writeEnum(6, this.versionKind_.getNumber());
         }

         var1.writeRawBytes(this.unknownFields);
      }

      public static final class Builder
         extends GeneratedMessageLite.Builder<ProtoBuf.VersionRequirement, ProtoBuf.VersionRequirement.Builder>
         implements ProtoBuf$VersionRequirementOrBuilder {
         private int bitField0_;
         private int errorCode_;
         private ProtoBuf.VersionRequirement.Level level_ = ProtoBuf.VersionRequirement.Level.ERROR;
         private int message_;
         private int versionFull_;
         private ProtoBuf.VersionRequirement.VersionKind versionKind_ = ProtoBuf.VersionRequirement.VersionKind.LANGUAGE_VERSION;
         private int version_;

         private Builder() {
            this.maybeForceBuilderInitialization();
         }

         private static ProtoBuf.VersionRequirement.Builder create() {
            return new ProtoBuf.VersionRequirement.Builder();
         }

         private void maybeForceBuilderInitialization() {
         }

         public ProtoBuf.VersionRequirement build() {
            ProtoBuf.VersionRequirement var1 = this.buildPartial();
            if (var1.isInitialized()) {
               return var1;
            } else {
               throw newUninitializedMessageException(var1);
            }
         }

         public ProtoBuf.VersionRequirement buildPartial() {
            ProtoBuf.VersionRequirement var5 = new ProtoBuf.VersionRequirement(this);
            int var4 = this.bitField0_;
            int var2 = 1;
            if ((var4 & 1) != 1) {
               var2 = 0;
            }

            var5.version_ = this.version_;
            int var1 = var2;
            if ((var4 & 2) == 2) {
               var1 = var2 | 2;
            }

            var5.versionFull_ = this.versionFull_;
            int var3 = var1;
            if ((var4 & 4) == 4) {
               var3 = var1 | 4;
            }

            var5.level_ = this.level_;
            var2 = var3;
            if ((var4 & 8) == 8) {
               var2 = var3 | 8;
            }

            var5.errorCode_ = this.errorCode_;
            var1 = var2;
            if ((var4 & 16) == 16) {
               var1 = var2 | 16;
            }

            var5.message_ = this.message_;
            var2 = var1;
            if ((var4 & 32) == 32) {
               var2 = var1 | 32;
            }

            var5.versionKind_ = this.versionKind_;
            var5.bitField0_ = var2;
            return var5;
         }

         public ProtoBuf.VersionRequirement.Builder clone() {
            return create().mergeFrom(this.buildPartial());
         }

         public ProtoBuf.VersionRequirement getDefaultInstanceForType() {
            return ProtoBuf.VersionRequirement.getDefaultInstance();
         }

         @Override
         public final boolean isInitialized() {
            return true;
         }

         public ProtoBuf.VersionRequirement.Builder mergeFrom(ProtoBuf.VersionRequirement var1) {
            if (var1 == ProtoBuf.VersionRequirement.getDefaultInstance()) {
               return this;
            } else {
               if (var1.hasVersion()) {
                  this.setVersion(var1.getVersion());
               }

               if (var1.hasVersionFull()) {
                  this.setVersionFull(var1.getVersionFull());
               }

               if (var1.hasLevel()) {
                  this.setLevel(var1.getLevel());
               }

               if (var1.hasErrorCode()) {
                  this.setErrorCode(var1.getErrorCode());
               }

               if (var1.hasMessage()) {
                  this.setMessage(var1.getMessage());
               }

               if (var1.hasVersionKind()) {
                  this.setVersionKind(var1.getVersionKind());
               }

               this.setUnknownFields(this.getUnknownFields().concat(var1.unknownFields));
               return this;
            }
         }

         public ProtoBuf.VersionRequirement.Builder mergeFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws IOException {
            Object var3 = null;

            label75: {
               try {
                  var14 = ProtoBuf.VersionRequirement.PARSER.parsePartialFrom(var1, var2);
                  break label75;
               } catch (InvalidProtocolBufferException var11) {
                  var15 = var11;
                  var13 = (ProtoBuf.VersionRequirement)var11.getUnfinishedMessage();
               } finally {
                  ;
               }

               try {
                  throw var15;
               } finally {
                  if (var13 != null) {
                     this.mergeFrom(var13);
                  }

                  throw var15;
               }
            }

            if (var14 != null) {
               this.mergeFrom(var14);
            }

            return this;
         }

         public ProtoBuf.VersionRequirement.Builder setErrorCode(int var1) {
            this.bitField0_ |= 8;
            this.errorCode_ = var1;
            return this;
         }

         public ProtoBuf.VersionRequirement.Builder setLevel(ProtoBuf.VersionRequirement.Level var1) {
            Objects.requireNonNull(var1);
            this.bitField0_ |= 4;
            this.level_ = var1;
            return this;
         }

         public ProtoBuf.VersionRequirement.Builder setMessage(int var1) {
            this.bitField0_ |= 16;
            this.message_ = var1;
            return this;
         }

         public ProtoBuf.VersionRequirement.Builder setVersion(int var1) {
            this.bitField0_ |= 1;
            this.version_ = var1;
            return this;
         }

         public ProtoBuf.VersionRequirement.Builder setVersionFull(int var1) {
            this.bitField0_ |= 2;
            this.versionFull_ = var1;
            return this;
         }

         public ProtoBuf.VersionRequirement.Builder setVersionKind(ProtoBuf.VersionRequirement.VersionKind var1) {
            Objects.requireNonNull(var1);
            this.bitField0_ |= 32;
            this.versionKind_ = var1;
            return this;
         }
      }

      public static enum Level implements Internal.EnumLite {
         ERROR,
         HIDDEN,
         WARNING;

         private static final ProtoBuf.VersionRequirement.Level[] $VALUES;
         private static Internal.EnumLiteMap<ProtoBuf.VersionRequirement.Level> internalValueMap = new Internal.EnumLiteMap<ProtoBuf.VersionRequirement.Level>() {
            public ProtoBuf.VersionRequirement.Level findValueByNumber(int var1) {
               return ProtoBuf.VersionRequirement.Level.valueOf(var1);
            }
         };
         private final int value;

         // $VF: Failed to inline enum fields
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         static {
            ProtoBuf.VersionRequirement.Level var1 = new ProtoBuf.VersionRequirement.Level(0, 0);
            WARNING = var1;
            ProtoBuf.VersionRequirement.Level var0 = new ProtoBuf.VersionRequirement.Level(1, 1);
            ERROR = var0;
            ProtoBuf.VersionRequirement.Level var2 = new ProtoBuf.VersionRequirement.Level(2, 2);
            HIDDEN = var2;
            $VALUES = new ProtoBuf.VersionRequirement.Level[]{var1, var0, var2};
         }

         private Level(int var3, int var4) {
            this.value = var4;
         }

         public static ProtoBuf.VersionRequirement.Level valueOf(int var0) {
            if (var0 != 0) {
               if (var0 != 1) {
                  return var0 != 2 ? null : HIDDEN;
               } else {
                  return ERROR;
               }
            } else {
               return WARNING;
            }
         }

         @Override
         public final int getNumber() {
            return this.value;
         }
      }

      public static enum VersionKind implements Internal.EnumLite {
         API_VERSION,
         COMPILER_VERSION,
         LANGUAGE_VERSION;

         private static final ProtoBuf.VersionRequirement.VersionKind[] $VALUES;
         private static Internal.EnumLiteMap<ProtoBuf.VersionRequirement.VersionKind> internalValueMap = new Internal.EnumLiteMap<ProtoBuf.VersionRequirement.VersionKind>() {
            public ProtoBuf.VersionRequirement.VersionKind findValueByNumber(int var1) {
               return ProtoBuf.VersionRequirement.VersionKind.valueOf(var1);
            }
         };
         private final int value;

         // $VF: Failed to inline enum fields
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         static {
            ProtoBuf.VersionRequirement.VersionKind var1 = new ProtoBuf.VersionRequirement.VersionKind(0, 0);
            LANGUAGE_VERSION = var1;
            ProtoBuf.VersionRequirement.VersionKind var2 = new ProtoBuf.VersionRequirement.VersionKind(1, 1);
            COMPILER_VERSION = var2;
            ProtoBuf.VersionRequirement.VersionKind var0 = new ProtoBuf.VersionRequirement.VersionKind(2, 2);
            API_VERSION = var0;
            $VALUES = new ProtoBuf.VersionRequirement.VersionKind[]{var1, var2, var0};
         }

         private VersionKind(int var3, int var4) {
            this.value = var4;
         }

         public static ProtoBuf.VersionRequirement.VersionKind valueOf(int var0) {
            if (var0 != 0) {
               if (var0 != 1) {
                  return var0 != 2 ? null : API_VERSION;
               } else {
                  return COMPILER_VERSION;
               }
            } else {
               return LANGUAGE_VERSION;
            }
         }

         @Override
         public final int getNumber() {
            return this.value;
         }
      }
   }

   public static final class VersionRequirementTable extends GeneratedMessageLite implements ProtoBuf$VersionRequirementTableOrBuilder {
      public static Parser<ProtoBuf.VersionRequirementTable> PARSER = new AbstractParser<ProtoBuf.VersionRequirementTable>() {
         public ProtoBuf.VersionRequirementTable parsePartialFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws InvalidProtocolBufferException {
            return new ProtoBuf.VersionRequirementTable(var1, var2);
         }
      };
      private static final ProtoBuf.VersionRequirementTable defaultInstance;
      private byte memoizedIsInitialized = -1;
      private int memoizedSerializedSize = -1;
      private List<ProtoBuf.VersionRequirement> requirement_;
      private final ByteString unknownFields;

      static {
         ProtoBuf.VersionRequirementTable var0 = new ProtoBuf.VersionRequirementTable(true);
         defaultInstance = var0;
         var0.initFields();
      }

      private VersionRequirementTable(CodedInputStream param1, ExtensionRegistryLite param2) throws InvalidProtocolBufferException {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         // java.lang.RuntimeException: parsing failure!
         //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
         //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
         //
         // Bytecode:
         // 000: aload 0
         // 001: invokespecial kotlin/reflect/jvm/internal/impl/protobuf/GeneratedMessageLite.<init> ()V
         // 004: aload 0
         // 005: bipush -1
         // 006: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$VersionRequirementTable.memoizedIsInitialized B
         // 009: aload 0
         // 00a: bipush -1
         // 00b: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$VersionRequirementTable.memoizedSerializedSize I
         // 00e: aload 0
         // 00f: invokespecial kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$VersionRequirementTable.initFields ()V
         // 012: invokestatic kotlin/reflect/jvm/internal/impl/protobuf/ByteString.newOutput ()Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString$Output;
         // 015: astore 9
         // 017: aload 9
         // 019: bipush 1
         // 01a: invokestatic kotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream.newInstance (Ljava/io/OutputStream;I)Lkotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream;
         // 01d: astore 10
         // 01f: bipush 0
         // 020: istore 8
         // 022: bipush 0
         // 023: istore 3
         // 024: iload 8
         // 026: ifne 125
         // 029: iload 3
         // 02a: istore 5
         // 02c: iload 3
         // 02d: istore 6
         // 02f: iload 3
         // 030: istore 7
         // 032: aload 1
         // 033: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readTag ()I
         // 036: istore 4
         // 038: iload 4
         // 03a: ifeq 0bb
         // 03d: iload 4
         // 03f: bipush 10
         // 041: if_icmpeq 05d
         // 044: iload 3
         // 045: istore 5
         // 047: iload 3
         // 048: istore 6
         // 04a: iload 3
         // 04b: istore 7
         // 04d: aload 0
         // 04e: aload 1
         // 04f: aload 10
         // 051: aload 2
         // 052: iload 4
         // 054: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$VersionRequirementTable.parseUnknownField (Lkotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream;Lkotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream;Lkotlin/reflect/jvm/internal/impl/protobuf/ExtensionRegistryLite;I)Z
         // 057: ifne 024
         // 05a: goto 0bb
         // 05d: iload 3
         // 05e: istore 4
         // 060: iload 3
         // 061: bipush 1
         // 062: iand
         // 063: bipush 1
         // 064: if_icmpeq 097
         // 067: iload 3
         // 068: istore 5
         // 06a: iload 3
         // 06b: istore 6
         // 06d: iload 3
         // 06e: istore 7
         // 070: new java/util/ArrayList
         // 073: astore 11
         // 075: iload 3
         // 076: istore 5
         // 078: iload 3
         // 079: istore 6
         // 07b: iload 3
         // 07c: istore 7
         // 07e: aload 11
         // 080: invokespecial java/util/ArrayList.<init> ()V
         // 083: iload 3
         // 084: istore 5
         // 086: iload 3
         // 087: istore 6
         // 089: iload 3
         // 08a: istore 7
         // 08c: aload 0
         // 08d: aload 11
         // 08f: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$VersionRequirementTable.requirement_ Ljava/util/List;
         // 092: iload 3
         // 093: bipush 1
         // 094: ior
         // 095: istore 4
         // 097: iload 4
         // 099: istore 5
         // 09b: iload 4
         // 09d: istore 6
         // 09f: iload 4
         // 0a1: istore 7
         // 0a3: aload 0
         // 0a4: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$VersionRequirementTable.requirement_ Ljava/util/List;
         // 0a7: aload 1
         // 0a8: getstatic kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$VersionRequirement.PARSER Lkotlin/reflect/jvm/internal/impl/protobuf/Parser;
         // 0ab: aload 2
         // 0ac: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readMessage (Lkotlin/reflect/jvm/internal/impl/protobuf/Parser;Lkotlin/reflect/jvm/internal/impl/protobuf/ExtensionRegistryLite;)Lkotlin/reflect/jvm/internal/impl/protobuf/MessageLite;
         // 0af: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
         // 0b4: pop
         // 0b5: iload 4
         // 0b7: istore 3
         // 0b8: goto 024
         // 0bb: bipush 1
         // 0bc: istore 8
         // 0be: goto 024
         // 0c1: astore 1
         // 0c2: goto 0ef
         // 0c5: astore 2
         // 0c6: iload 6
         // 0c8: istore 5
         // 0ca: new kotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException
         // 0cd: astore 1
         // 0ce: iload 6
         // 0d0: istore 5
         // 0d2: aload 1
         // 0d3: aload 2
         // 0d4: invokevirtual java/io/IOException.getMessage ()Ljava/lang/String;
         // 0d7: invokespecial kotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException.<init> (Ljava/lang/String;)V
         // 0da: iload 6
         // 0dc: istore 5
         // 0de: aload 1
         // 0df: aload 0
         // 0e0: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException.setUnfinishedMessage (Lkotlin/reflect/jvm/internal/impl/protobuf/MessageLite;)Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;
         // 0e3: athrow
         // 0e4: astore 1
         // 0e5: iload 7
         // 0e7: istore 5
         // 0e9: aload 1
         // 0ea: aload 0
         // 0eb: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException.setUnfinishedMessage (Lkotlin/reflect/jvm/internal/impl/protobuf/MessageLite;)Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;
         // 0ee: athrow
         // 0ef: iload 5
         // 0f1: bipush 1
         // 0f2: iand
         // 0f3: bipush 1
         // 0f4: if_icmpne 102
         // 0f7: aload 0
         // 0f8: aload 0
         // 0f9: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$VersionRequirementTable.requirement_ Ljava/util/List;
         // 0fc: invokestatic java/util/Collections.unmodifiableList (Ljava/util/List;)Ljava/util/List;
         // 0ff: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$VersionRequirementTable.requirement_ Ljava/util/List;
         // 102: aload 10
         // 104: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream.flush ()V
         // 107: aload 0
         // 108: aload 9
         // 10a: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/ByteString$Output.toByteString ()Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 10d: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$VersionRequirementTable.unknownFields Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 110: goto 11f
         // 113: astore 1
         // 114: aload 0
         // 115: aload 9
         // 117: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/ByteString$Output.toByteString ()Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 11a: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$VersionRequirementTable.unknownFields Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 11d: aload 1
         // 11e: athrow
         // 11f: aload 0
         // 120: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$VersionRequirementTable.makeExtensionsImmutable ()V
         // 123: aload 1
         // 124: athrow
         // 125: iload 3
         // 126: bipush 1
         // 127: iand
         // 128: bipush 1
         // 129: if_icmpne 137
         // 12c: aload 0
         // 12d: aload 0
         // 12e: getfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$VersionRequirementTable.requirement_ Ljava/util/List;
         // 131: invokestatic java/util/Collections.unmodifiableList (Ljava/util/List;)Ljava/util/List;
         // 134: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$VersionRequirementTable.requirement_ Ljava/util/List;
         // 137: aload 10
         // 139: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream.flush ()V
         // 13c: aload 0
         // 13d: aload 9
         // 13f: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/ByteString$Output.toByteString ()Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 142: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$VersionRequirementTable.unknownFields Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 145: goto 154
         // 148: astore 1
         // 149: aload 0
         // 14a: aload 9
         // 14c: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/ByteString$Output.toByteString ()Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 14f: putfield kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$VersionRequirementTable.unknownFields Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 152: aload 1
         // 153: athrow
         // 154: aload 0
         // 155: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$VersionRequirementTable.makeExtensionsImmutable ()V
         // 158: return
         // 159: astore 2
         // 15a: goto 107
         // 15d: astore 1
         // 15e: goto 13c
      }

      private VersionRequirementTable(GeneratedMessageLite.Builder var1) {
         super(var1);
         this.unknownFields = var1.getUnknownFields();
      }

      private VersionRequirementTable(boolean var1) {
         this.unknownFields = ByteString.EMPTY;
      }

      public static ProtoBuf.VersionRequirementTable getDefaultInstance() {
         return defaultInstance;
      }

      private void initFields() {
         this.requirement_ = Collections.emptyList();
      }

      public static ProtoBuf.VersionRequirementTable.Builder newBuilder() {
         return ProtoBuf.VersionRequirementTable.Builder.create();
      }

      public static ProtoBuf.VersionRequirementTable.Builder newBuilder(ProtoBuf.VersionRequirementTable var0) {
         return newBuilder().mergeFrom(var0);
      }

      public ProtoBuf.VersionRequirementTable getDefaultInstanceForType() {
         return defaultInstance;
      }

      @Override
      public Parser<ProtoBuf.VersionRequirementTable> getParserForType() {
         return PARSER;
      }

      public int getRequirementCount() {
         return this.requirement_.size();
      }

      public List<ProtoBuf.VersionRequirement> getRequirementList() {
         return this.requirement_;
      }

      @Override
      public int getSerializedSize() {
         int var1 = this.memoizedSerializedSize;
         if (var1 != -1) {
            return var1;
         } else {
            int var2 = 0;

            for (var1 = 0; var2 < this.requirement_.size(); var2++) {
               var1 += CodedOutputStream.computeMessageSize(1, this.requirement_.get(var2));
            }

            var1 += this.unknownFields.size();
            this.memoizedSerializedSize = var1;
            return var1;
         }
      }

      @Override
      public final boolean isInitialized() {
         byte var1 = this.memoizedIsInitialized;
         if (var1 == 1) {
            return true;
         } else if (var1 == 0) {
            return false;
         } else {
            this.memoizedIsInitialized = 1;
            return true;
         }
      }

      public ProtoBuf.VersionRequirementTable.Builder newBuilderForType() {
         return newBuilder();
      }

      public ProtoBuf.VersionRequirementTable.Builder toBuilder() {
         return newBuilder(this);
      }

      @Override
      public void writeTo(CodedOutputStream var1) throws IOException {
         this.getSerializedSize();

         for (int var2 = 0; var2 < this.requirement_.size(); var2++) {
            var1.writeMessage(1, this.requirement_.get(var2));
         }

         var1.writeRawBytes(this.unknownFields);
      }

      public static final class Builder
         extends GeneratedMessageLite.Builder<ProtoBuf.VersionRequirementTable, ProtoBuf.VersionRequirementTable.Builder>
         implements ProtoBuf$VersionRequirementTableOrBuilder {
         private int bitField0_;
         private List<ProtoBuf.VersionRequirement> requirement_ = Collections.emptyList();

         private Builder() {
            this.maybeForceBuilderInitialization();
         }

         private static ProtoBuf.VersionRequirementTable.Builder create() {
            return new ProtoBuf.VersionRequirementTable.Builder();
         }

         private void ensureRequirementIsMutable() {
            if ((this.bitField0_ & 1) != 1) {
               this.requirement_ = new ArrayList<>(this.requirement_);
               this.bitField0_ |= 1;
            }
         }

         private void maybeForceBuilderInitialization() {
         }

         public ProtoBuf.VersionRequirementTable build() {
            ProtoBuf.VersionRequirementTable var1 = this.buildPartial();
            if (var1.isInitialized()) {
               return var1;
            } else {
               throw newUninitializedMessageException(var1);
            }
         }

         public ProtoBuf.VersionRequirementTable buildPartial() {
            ProtoBuf.VersionRequirementTable var1 = new ProtoBuf.VersionRequirementTable(this);
            if ((this.bitField0_ & 1) == 1) {
               this.requirement_ = Collections.unmodifiableList(this.requirement_);
               this.bitField0_ &= -2;
            }

            var1.requirement_ = this.requirement_;
            return var1;
         }

         public ProtoBuf.VersionRequirementTable.Builder clone() {
            return create().mergeFrom(this.buildPartial());
         }

         public ProtoBuf.VersionRequirementTable getDefaultInstanceForType() {
            return ProtoBuf.VersionRequirementTable.getDefaultInstance();
         }

         @Override
         public final boolean isInitialized() {
            return true;
         }

         public ProtoBuf.VersionRequirementTable.Builder mergeFrom(ProtoBuf.VersionRequirementTable var1) {
            if (var1 == ProtoBuf.VersionRequirementTable.getDefaultInstance()) {
               return this;
            } else {
               if (!var1.requirement_.isEmpty()) {
                  if (this.requirement_.isEmpty()) {
                     this.requirement_ = var1.requirement_;
                     this.bitField0_ &= -2;
                  } else {
                     this.ensureRequirementIsMutable();
                     this.requirement_.addAll(var1.requirement_);
                  }
               }

               this.setUnknownFields(this.getUnknownFields().concat(var1.unknownFields));
               return this;
            }
         }

         public ProtoBuf.VersionRequirementTable.Builder mergeFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws IOException {
            Object var3 = null;

            label75: {
               try {
                  var14 = ProtoBuf.VersionRequirementTable.PARSER.parsePartialFrom(var1, var2);
                  break label75;
               } catch (InvalidProtocolBufferException var11) {
                  var13 = var11;
                  var15 = (ProtoBuf.VersionRequirementTable)var11.getUnfinishedMessage();
               } finally {
                  ;
               }

               try {
                  throw var13;
               } finally {
                  if (var15 != null) {
                     this.mergeFrom(var15);
                  }

                  throw var13;
               }
            }

            if (var14 != null) {
               this.mergeFrom(var14);
            }

            return this;
         }
      }
   }

   public static enum Visibility implements Internal.EnumLite {
      INTERNAL,
      LOCAL,
      PRIVATE,
      PRIVATE_TO_THIS,
      PROTECTED,
      PUBLIC;

      private static final ProtoBuf.Visibility[] $VALUES;
      private static Internal.EnumLiteMap<ProtoBuf.Visibility> internalValueMap = new Internal.EnumLiteMap<ProtoBuf.Visibility>() {
         public ProtoBuf.Visibility findValueByNumber(int var1) {
            return ProtoBuf.Visibility.valueOf(var1);
         }
      };
      private final int value;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         ProtoBuf.Visibility var2 = new ProtoBuf.Visibility(0, 0);
         INTERNAL = var2;
         ProtoBuf.Visibility var0 = new ProtoBuf.Visibility(1, 1);
         PRIVATE = var0;
         ProtoBuf.Visibility var4 = new ProtoBuf.Visibility(2, 2);
         PROTECTED = var4;
         ProtoBuf.Visibility var5 = new ProtoBuf.Visibility(3, 3);
         PUBLIC = var5;
         ProtoBuf.Visibility var3 = new ProtoBuf.Visibility(4, 4);
         PRIVATE_TO_THIS = var3;
         ProtoBuf.Visibility var1 = new ProtoBuf.Visibility(5, 5);
         LOCAL = var1;
         $VALUES = new ProtoBuf.Visibility[]{var2, var0, var4, var5, var3, var1};
      }

      private Visibility(int var3, int var4) {
         this.value = var4;
      }

      public static ProtoBuf.Visibility valueOf(int var0) {
         if (var0 != 0) {
            if (var0 != 1) {
               if (var0 != 2) {
                  if (var0 != 3) {
                     if (var0 != 4) {
                        return var0 != 5 ? null : LOCAL;
                     } else {
                        return PRIVATE_TO_THIS;
                     }
                  } else {
                     return PUBLIC;
                  }
               } else {
                  return PROTECTED;
               }
            } else {
               return PRIVATE;
            }
         } else {
            return INTERNAL;
         }
      }

      @Override
      public final int getNumber() {
         return this.value;
      }
   }
}
