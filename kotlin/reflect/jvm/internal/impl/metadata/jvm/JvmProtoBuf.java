package kotlin.reflect.jvm.internal.impl.metadata.jvm;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.protobuf.AbstractParser;
import kotlin.reflect.jvm.internal.impl.protobuf.ByteString;
import kotlin.reflect.jvm.internal.impl.protobuf.CodedInputStream;
import kotlin.reflect.jvm.internal.impl.protobuf.CodedOutputStream;
import kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;
import kotlin.reflect.jvm.internal.impl.protobuf.Internal;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;
import kotlin.reflect.jvm.internal.impl.protobuf.Parser;
import kotlin.reflect.jvm.internal.impl.protobuf.WireFormat;

public final class JvmProtoBuf {
   public static final GeneratedMessageLite.GeneratedExtension<ProtoBuf.Class, Integer> anonymousObjectOriginName;
   public static final GeneratedMessageLite.GeneratedExtension<ProtoBuf.Class, List<ProtoBuf.Property>> classLocalVariable = GeneratedMessageLite.newRepeatedGeneratedExtension(
      ProtoBuf.Class.getDefaultInstance(), ProtoBuf.Property.getDefaultInstance(), null, 102, WireFormat.FieldType.MESSAGE, false, ProtoBuf.Property.class
   );
   public static final GeneratedMessageLite.GeneratedExtension<ProtoBuf.Class, Integer> classModuleName;
   public static final GeneratedMessageLite.GeneratedExtension<ProtoBuf.Constructor, JvmProtoBuf.JvmMethodSignature> constructorSignature = GeneratedMessageLite.newSingularGeneratedExtension(
      ProtoBuf.Constructor.getDefaultInstance(),
      JvmProtoBuf.JvmMethodSignature.getDefaultInstance(),
      JvmProtoBuf.JvmMethodSignature.getDefaultInstance(),
      null,
      100,
      WireFormat.FieldType.MESSAGE,
      JvmProtoBuf.JvmMethodSignature.class
   );
   public static final GeneratedMessageLite.GeneratedExtension<ProtoBuf.Property, Integer> flags;
   public static final GeneratedMessageLite.GeneratedExtension<ProtoBuf.Type, Boolean> isRaw = GeneratedMessageLite.newSingularGeneratedExtension(
      ProtoBuf.Type.getDefaultInstance(), false, null, null, 101, WireFormat.FieldType.BOOL, Boolean.class
   );
   public static final GeneratedMessageLite.GeneratedExtension<ProtoBuf.Class, Integer> jvmClassFlags;
   public static final GeneratedMessageLite.GeneratedExtension<ProtoBuf.Function, Integer> lambdaClassOriginName;
   public static final GeneratedMessageLite.GeneratedExtension<ProtoBuf.Function, JvmProtoBuf.JvmMethodSignature> methodSignature = GeneratedMessageLite.newSingularGeneratedExtension(
      ProtoBuf.Function.getDefaultInstance(),
      JvmProtoBuf.JvmMethodSignature.getDefaultInstance(),
      JvmProtoBuf.JvmMethodSignature.getDefaultInstance(),
      null,
      100,
      WireFormat.FieldType.MESSAGE,
      JvmProtoBuf.JvmMethodSignature.class
   );
   public static final GeneratedMessageLite.GeneratedExtension<ProtoBuf.Package, List<ProtoBuf.Property>> packageLocalVariable = GeneratedMessageLite.newRepeatedGeneratedExtension(
      ProtoBuf.Package.getDefaultInstance(), ProtoBuf.Property.getDefaultInstance(), null, 102, WireFormat.FieldType.MESSAGE, false, ProtoBuf.Property.class
   );
   public static final GeneratedMessageLite.GeneratedExtension<ProtoBuf.Package, Integer> packageModuleName;
   public static final GeneratedMessageLite.GeneratedExtension<ProtoBuf.Property, JvmProtoBuf.JvmPropertySignature> propertySignature = GeneratedMessageLite.newSingularGeneratedExtension(
      ProtoBuf.Property.getDefaultInstance(),
      JvmProtoBuf.JvmPropertySignature.getDefaultInstance(),
      JvmProtoBuf.JvmPropertySignature.getDefaultInstance(),
      null,
      100,
      WireFormat.FieldType.MESSAGE,
      JvmProtoBuf.JvmPropertySignature.class
   );
   public static final GeneratedMessageLite.GeneratedExtension<ProtoBuf.Type, List<ProtoBuf.Annotation>> typeAnnotation = GeneratedMessageLite.newRepeatedGeneratedExtension(
      ProtoBuf.Type.getDefaultInstance(), ProtoBuf.Annotation.getDefaultInstance(), null, 100, WireFormat.FieldType.MESSAGE, false, ProtoBuf.Annotation.class
   );
   public static final GeneratedMessageLite.GeneratedExtension<ProtoBuf.TypeParameter, List<ProtoBuf.Annotation>> typeParameterAnnotation = GeneratedMessageLite.newRepeatedGeneratedExtension(
      ProtoBuf.TypeParameter.getDefaultInstance(),
      ProtoBuf.Annotation.getDefaultInstance(),
      null,
      100,
      WireFormat.FieldType.MESSAGE,
      false,
      ProtoBuf.Annotation.class
   );

   static {
      ProtoBuf.Function var0 = ProtoBuf.Function.getDefaultInstance();
      Integer var1 = 0;
      lambdaClassOriginName = GeneratedMessageLite.newSingularGeneratedExtension(var0, var1, null, null, 101, WireFormat.FieldType.INT32, Integer.class);
      flags = GeneratedMessageLite.newSingularGeneratedExtension(
         ProtoBuf.Property.getDefaultInstance(), var1, null, null, 101, WireFormat.FieldType.INT32, Integer.class
      );
      classModuleName = GeneratedMessageLite.newSingularGeneratedExtension(
         ProtoBuf.Class.getDefaultInstance(), var1, null, null, 101, WireFormat.FieldType.INT32, Integer.class
      );
      anonymousObjectOriginName = GeneratedMessageLite.newSingularGeneratedExtension(
         ProtoBuf.Class.getDefaultInstance(), var1, null, null, 103, WireFormat.FieldType.INT32, Integer.class
      );
      jvmClassFlags = GeneratedMessageLite.newSingularGeneratedExtension(
         ProtoBuf.Class.getDefaultInstance(), var1, null, null, 104, WireFormat.FieldType.INT32, Integer.class
      );
      packageModuleName = GeneratedMessageLite.newSingularGeneratedExtension(
         ProtoBuf.Package.getDefaultInstance(), var1, null, null, 101, WireFormat.FieldType.INT32, Integer.class
      );
   }

   public static void registerAllExtensions(ExtensionRegistryLite var0) {
      var0.add(constructorSignature);
      var0.add(methodSignature);
      var0.add(lambdaClassOriginName);
      var0.add(propertySignature);
      var0.add(flags);
      var0.add(typeAnnotation);
      var0.add(isRaw);
      var0.add(typeParameterAnnotation);
      var0.add(classModuleName);
      var0.add(classLocalVariable);
      var0.add(anonymousObjectOriginName);
      var0.add(jvmClassFlags);
      var0.add(packageModuleName);
      var0.add(packageLocalVariable);
   }

   public static final class JvmFieldSignature extends GeneratedMessageLite implements JvmProtoBuf$JvmFieldSignatureOrBuilder {
      public static Parser<JvmProtoBuf.JvmFieldSignature> PARSER = new AbstractParser<JvmProtoBuf.JvmFieldSignature>() {
         public JvmProtoBuf.JvmFieldSignature parsePartialFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws InvalidProtocolBufferException {
            return new JvmProtoBuf.JvmFieldSignature(var1, var2);
         }
      };
      private static final JvmProtoBuf.JvmFieldSignature defaultInstance;
      private int bitField0_;
      private int desc_;
      private byte memoizedIsInitialized = -1;
      private int memoizedSerializedSize = -1;
      private int name_;
      private final ByteString unknownFields;

      static {
         JvmProtoBuf.JvmFieldSignature var0 = new JvmProtoBuf.JvmFieldSignature(true);
         defaultInstance = var0;
         var0.initFields();
      }

      private JvmFieldSignature(CodedInputStream param1, ExtensionRegistryLite param2) throws InvalidProtocolBufferException {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         // java.lang.RuntimeException: parsing failure!
         //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
         //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
         //
         // Bytecode:
         // 00: aload 0
         // 01: invokespecial kotlin/reflect/jvm/internal/impl/protobuf/GeneratedMessageLite.<init> ()V
         // 04: aload 0
         // 05: bipush -1
         // 06: putfield kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$JvmFieldSignature.memoizedIsInitialized B
         // 09: aload 0
         // 0a: bipush -1
         // 0b: putfield kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$JvmFieldSignature.memoizedSerializedSize I
         // 0e: aload 0
         // 0f: invokespecial kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$JvmFieldSignature.initFields ()V
         // 12: invokestatic kotlin/reflect/jvm/internal/impl/protobuf/ByteString.newOutput ()Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString$Output;
         // 15: astore 5
         // 17: aload 5
         // 19: bipush 1
         // 1a: invokestatic kotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream.newInstance (Ljava/io/OutputStream;I)Lkotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream;
         // 1d: astore 6
         // 1f: bipush 0
         // 20: istore 3
         // 21: iload 3
         // 22: ifne be
         // 25: aload 1
         // 26: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readTag ()I
         // 29: istore 4
         // 2b: iload 4
         // 2d: ifeq 78
         // 30: iload 4
         // 32: bipush 8
         // 34: if_icmpeq 63
         // 37: iload 4
         // 39: bipush 16
         // 3b: if_icmpeq 4e
         // 3e: aload 0
         // 3f: aload 1
         // 40: aload 6
         // 42: aload 2
         // 43: iload 4
         // 45: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$JvmFieldSignature.parseUnknownField (Lkotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream;Lkotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream;Lkotlin/reflect/jvm/internal/impl/protobuf/ExtensionRegistryLite;I)Z
         // 48: ifne 21
         // 4b: goto 78
         // 4e: aload 0
         // 4f: aload 0
         // 50: getfield kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$JvmFieldSignature.bitField0_ I
         // 53: bipush 2
         // 54: ior
         // 55: putfield kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$JvmFieldSignature.bitField0_ I
         // 58: aload 0
         // 59: aload 1
         // 5a: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readInt32 ()I
         // 5d: putfield kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$JvmFieldSignature.desc_ I
         // 60: goto 21
         // 63: aload 0
         // 64: aload 0
         // 65: getfield kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$JvmFieldSignature.bitField0_ I
         // 68: bipush 1
         // 69: ior
         // 6a: putfield kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$JvmFieldSignature.bitField0_ I
         // 6d: aload 0
         // 6e: aload 1
         // 6f: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readInt32 ()I
         // 72: putfield kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$JvmFieldSignature.name_ I
         // 75: goto 21
         // 78: bipush 1
         // 79: istore 3
         // 7a: goto 21
         // 7d: astore 1
         // 7e: goto 9b
         // 81: astore 1
         // 82: new kotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException
         // 85: astore 2
         // 86: aload 2
         // 87: aload 1
         // 88: invokevirtual java/io/IOException.getMessage ()Ljava/lang/String;
         // 8b: invokespecial kotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException.<init> (Ljava/lang/String;)V
         // 8e: aload 2
         // 8f: aload 0
         // 90: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException.setUnfinishedMessage (Lkotlin/reflect/jvm/internal/impl/protobuf/MessageLite;)Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;
         // 93: athrow
         // 94: astore 1
         // 95: aload 1
         // 96: aload 0
         // 97: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException.setUnfinishedMessage (Lkotlin/reflect/jvm/internal/impl/protobuf/MessageLite;)Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;
         // 9a: athrow
         // 9b: aload 6
         // 9d: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream.flush ()V
         // a0: aload 0
         // a1: aload 5
         // a3: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/ByteString$Output.toByteString ()Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // a6: putfield kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$JvmFieldSignature.unknownFields Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // a9: goto b8
         // ac: astore 1
         // ad: aload 0
         // ae: aload 5
         // b0: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/ByteString$Output.toByteString ()Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // b3: putfield kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$JvmFieldSignature.unknownFields Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // b6: aload 1
         // b7: athrow
         // b8: aload 0
         // b9: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$JvmFieldSignature.makeExtensionsImmutable ()V
         // bc: aload 1
         // bd: athrow
         // be: aload 6
         // c0: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream.flush ()V
         // c3: aload 0
         // c4: aload 5
         // c6: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/ByteString$Output.toByteString ()Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // c9: putfield kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$JvmFieldSignature.unknownFields Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // cc: goto db
         // cf: astore 1
         // d0: aload 0
         // d1: aload 5
         // d3: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/ByteString$Output.toByteString ()Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // d6: putfield kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$JvmFieldSignature.unknownFields Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // d9: aload 1
         // da: athrow
         // db: aload 0
         // dc: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$JvmFieldSignature.makeExtensionsImmutable ()V
         // df: return
         // e0: astore 2
         // e1: goto a0
         // e4: astore 1
         // e5: goto c3
      }

      private JvmFieldSignature(GeneratedMessageLite.Builder var1) {
         super(var1);
         this.unknownFields = var1.getUnknownFields();
      }

      private JvmFieldSignature(boolean var1) {
         this.unknownFields = ByteString.EMPTY;
      }

      public static JvmProtoBuf.JvmFieldSignature getDefaultInstance() {
         return defaultInstance;
      }

      private void initFields() {
         this.name_ = 0;
         this.desc_ = 0;
      }

      public static JvmProtoBuf.JvmFieldSignature.Builder newBuilder() {
         return JvmProtoBuf.JvmFieldSignature.Builder.create();
      }

      public static JvmProtoBuf.JvmFieldSignature.Builder newBuilder(JvmProtoBuf.JvmFieldSignature var0) {
         return newBuilder().mergeFrom(var0);
      }

      public JvmProtoBuf.JvmFieldSignature getDefaultInstanceForType() {
         return defaultInstance;
      }

      public int getDesc() {
         return this.desc_;
      }

      public int getName() {
         return this.name_;
      }

      @Override
      public Parser<JvmProtoBuf.JvmFieldSignature> getParserForType() {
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

            int var2 = var1;
            if ((this.bitField0_ & 2) == 2) {
               var2 = var1 + CodedOutputStream.computeInt32Size(2, this.desc_);
            }

            var1 = var2 + this.unknownFields.size();
            this.memoizedSerializedSize = var1;
            return var1;
         }
      }

      public boolean hasDesc() {
         boolean var1;
         if ((this.bitField0_ & 2) == 2) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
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
         } else {
            this.memoizedIsInitialized = 1;
            return true;
         }
      }

      public JvmProtoBuf.JvmFieldSignature.Builder newBuilderForType() {
         return newBuilder();
      }

      public JvmProtoBuf.JvmFieldSignature.Builder toBuilder() {
         return newBuilder(this);
      }

      @Override
      public void writeTo(CodedOutputStream var1) throws IOException {
         this.getSerializedSize();
         if ((this.bitField0_ & 1) == 1) {
            var1.writeInt32(1, this.name_);
         }

         if ((this.bitField0_ & 2) == 2) {
            var1.writeInt32(2, this.desc_);
         }

         var1.writeRawBytes(this.unknownFields);
      }

      public static final class Builder
         extends GeneratedMessageLite.Builder<JvmProtoBuf.JvmFieldSignature, JvmProtoBuf.JvmFieldSignature.Builder>
         implements JvmProtoBuf$JvmFieldSignatureOrBuilder {
         private int bitField0_;
         private int desc_;
         private int name_;

         private Builder() {
            this.maybeForceBuilderInitialization();
         }

         private static JvmProtoBuf.JvmFieldSignature.Builder create() {
            return new JvmProtoBuf.JvmFieldSignature.Builder();
         }

         private void maybeForceBuilderInitialization() {
         }

         public JvmProtoBuf.JvmFieldSignature build() {
            JvmProtoBuf.JvmFieldSignature var1 = this.buildPartial();
            if (var1.isInitialized()) {
               return var1;
            } else {
               throw newUninitializedMessageException(var1);
            }
         }

         public JvmProtoBuf.JvmFieldSignature buildPartial() {
            JvmProtoBuf.JvmFieldSignature var4 = new JvmProtoBuf.JvmFieldSignature(this);
            int var3 = this.bitField0_;
            byte var1 = 1;
            if ((var3 & 1) != 1) {
               var1 = 0;
            }

            var4.name_ = this.name_;
            int var2 = var1;
            if ((var3 & 2) == 2) {
               var2 = var1 | 2;
            }

            var4.desc_ = this.desc_;
            var4.bitField0_ = var2;
            return var4;
         }

         public JvmProtoBuf.JvmFieldSignature.Builder clone() {
            return create().mergeFrom(this.buildPartial());
         }

         public JvmProtoBuf.JvmFieldSignature getDefaultInstanceForType() {
            return JvmProtoBuf.JvmFieldSignature.getDefaultInstance();
         }

         @Override
         public final boolean isInitialized() {
            return true;
         }

         public JvmProtoBuf.JvmFieldSignature.Builder mergeFrom(JvmProtoBuf.JvmFieldSignature var1) {
            if (var1 == JvmProtoBuf.JvmFieldSignature.getDefaultInstance()) {
               return this;
            } else {
               if (var1.hasName()) {
                  this.setName(var1.getName());
               }

               if (var1.hasDesc()) {
                  this.setDesc(var1.getDesc());
               }

               this.setUnknownFields(this.getUnknownFields().concat(var1.unknownFields));
               return this;
            }
         }

         public JvmProtoBuf.JvmFieldSignature.Builder mergeFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws IOException {
            Object var3 = null;

            label75: {
               try {
                  var14 = JvmProtoBuf.JvmFieldSignature.PARSER.parsePartialFrom(var1, var2);
                  break label75;
               } catch (InvalidProtocolBufferException var11) {
                  var13 = var11;
                  var15 = (JvmProtoBuf.JvmFieldSignature)var11.getUnfinishedMessage();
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

         public JvmProtoBuf.JvmFieldSignature.Builder setDesc(int var1) {
            this.bitField0_ |= 2;
            this.desc_ = var1;
            return this;
         }

         public JvmProtoBuf.JvmFieldSignature.Builder setName(int var1) {
            this.bitField0_ |= 1;
            this.name_ = var1;
            return this;
         }
      }
   }

   public static final class JvmMethodSignature extends GeneratedMessageLite implements JvmProtoBuf$JvmMethodSignatureOrBuilder {
      public static Parser<JvmProtoBuf.JvmMethodSignature> PARSER = new AbstractParser<JvmProtoBuf.JvmMethodSignature>() {
         public JvmProtoBuf.JvmMethodSignature parsePartialFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws InvalidProtocolBufferException {
            return new JvmProtoBuf.JvmMethodSignature(var1, var2);
         }
      };
      private static final JvmProtoBuf.JvmMethodSignature defaultInstance;
      private int bitField0_;
      private int desc_;
      private byte memoizedIsInitialized = -1;
      private int memoizedSerializedSize = -1;
      private int name_;
      private final ByteString unknownFields;

      static {
         JvmProtoBuf.JvmMethodSignature var0 = new JvmProtoBuf.JvmMethodSignature(true);
         defaultInstance = var0;
         var0.initFields();
      }

      private JvmMethodSignature(CodedInputStream param1, ExtensionRegistryLite param2) throws InvalidProtocolBufferException {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         // java.lang.RuntimeException: parsing failure!
         //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
         //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
         //
         // Bytecode:
         // 00: aload 0
         // 01: invokespecial kotlin/reflect/jvm/internal/impl/protobuf/GeneratedMessageLite.<init> ()V
         // 04: aload 0
         // 05: bipush -1
         // 06: putfield kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$JvmMethodSignature.memoizedIsInitialized B
         // 09: aload 0
         // 0a: bipush -1
         // 0b: putfield kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$JvmMethodSignature.memoizedSerializedSize I
         // 0e: aload 0
         // 0f: invokespecial kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$JvmMethodSignature.initFields ()V
         // 12: invokestatic kotlin/reflect/jvm/internal/impl/protobuf/ByteString.newOutput ()Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString$Output;
         // 15: astore 5
         // 17: aload 5
         // 19: bipush 1
         // 1a: invokestatic kotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream.newInstance (Ljava/io/OutputStream;I)Lkotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream;
         // 1d: astore 6
         // 1f: bipush 0
         // 20: istore 3
         // 21: iload 3
         // 22: ifne be
         // 25: aload 1
         // 26: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readTag ()I
         // 29: istore 4
         // 2b: iload 4
         // 2d: ifeq 78
         // 30: iload 4
         // 32: bipush 8
         // 34: if_icmpeq 63
         // 37: iload 4
         // 39: bipush 16
         // 3b: if_icmpeq 4e
         // 3e: aload 0
         // 3f: aload 1
         // 40: aload 6
         // 42: aload 2
         // 43: iload 4
         // 45: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$JvmMethodSignature.parseUnknownField (Lkotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream;Lkotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream;Lkotlin/reflect/jvm/internal/impl/protobuf/ExtensionRegistryLite;I)Z
         // 48: ifne 21
         // 4b: goto 78
         // 4e: aload 0
         // 4f: aload 0
         // 50: getfield kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$JvmMethodSignature.bitField0_ I
         // 53: bipush 2
         // 54: ior
         // 55: putfield kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$JvmMethodSignature.bitField0_ I
         // 58: aload 0
         // 59: aload 1
         // 5a: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readInt32 ()I
         // 5d: putfield kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$JvmMethodSignature.desc_ I
         // 60: goto 21
         // 63: aload 0
         // 64: aload 0
         // 65: getfield kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$JvmMethodSignature.bitField0_ I
         // 68: bipush 1
         // 69: ior
         // 6a: putfield kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$JvmMethodSignature.bitField0_ I
         // 6d: aload 0
         // 6e: aload 1
         // 6f: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readInt32 ()I
         // 72: putfield kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$JvmMethodSignature.name_ I
         // 75: goto 21
         // 78: bipush 1
         // 79: istore 3
         // 7a: goto 21
         // 7d: astore 1
         // 7e: goto 9b
         // 81: astore 1
         // 82: new kotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException
         // 85: astore 2
         // 86: aload 2
         // 87: aload 1
         // 88: invokevirtual java/io/IOException.getMessage ()Ljava/lang/String;
         // 8b: invokespecial kotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException.<init> (Ljava/lang/String;)V
         // 8e: aload 2
         // 8f: aload 0
         // 90: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException.setUnfinishedMessage (Lkotlin/reflect/jvm/internal/impl/protobuf/MessageLite;)Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;
         // 93: athrow
         // 94: astore 1
         // 95: aload 1
         // 96: aload 0
         // 97: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException.setUnfinishedMessage (Lkotlin/reflect/jvm/internal/impl/protobuf/MessageLite;)Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;
         // 9a: athrow
         // 9b: aload 6
         // 9d: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream.flush ()V
         // a0: aload 0
         // a1: aload 5
         // a3: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/ByteString$Output.toByteString ()Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // a6: putfield kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$JvmMethodSignature.unknownFields Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // a9: goto b8
         // ac: astore 1
         // ad: aload 0
         // ae: aload 5
         // b0: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/ByteString$Output.toByteString ()Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // b3: putfield kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$JvmMethodSignature.unknownFields Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // b6: aload 1
         // b7: athrow
         // b8: aload 0
         // b9: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$JvmMethodSignature.makeExtensionsImmutable ()V
         // bc: aload 1
         // bd: athrow
         // be: aload 6
         // c0: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream.flush ()V
         // c3: aload 0
         // c4: aload 5
         // c6: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/ByteString$Output.toByteString ()Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // c9: putfield kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$JvmMethodSignature.unknownFields Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // cc: goto db
         // cf: astore 1
         // d0: aload 0
         // d1: aload 5
         // d3: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/ByteString$Output.toByteString ()Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // d6: putfield kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$JvmMethodSignature.unknownFields Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // d9: aload 1
         // da: athrow
         // db: aload 0
         // dc: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$JvmMethodSignature.makeExtensionsImmutable ()V
         // df: return
         // e0: astore 2
         // e1: goto a0
         // e4: astore 1
         // e5: goto c3
      }

      private JvmMethodSignature(GeneratedMessageLite.Builder var1) {
         super(var1);
         this.unknownFields = var1.getUnknownFields();
      }

      private JvmMethodSignature(boolean var1) {
         this.unknownFields = ByteString.EMPTY;
      }

      public static JvmProtoBuf.JvmMethodSignature getDefaultInstance() {
         return defaultInstance;
      }

      private void initFields() {
         this.name_ = 0;
         this.desc_ = 0;
      }

      public static JvmProtoBuf.JvmMethodSignature.Builder newBuilder() {
         return JvmProtoBuf.JvmMethodSignature.Builder.create();
      }

      public static JvmProtoBuf.JvmMethodSignature.Builder newBuilder(JvmProtoBuf.JvmMethodSignature var0) {
         return newBuilder().mergeFrom(var0);
      }

      public JvmProtoBuf.JvmMethodSignature getDefaultInstanceForType() {
         return defaultInstance;
      }

      public int getDesc() {
         return this.desc_;
      }

      public int getName() {
         return this.name_;
      }

      @Override
      public Parser<JvmProtoBuf.JvmMethodSignature> getParserForType() {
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

            int var2 = var1;
            if ((this.bitField0_ & 2) == 2) {
               var2 = var1 + CodedOutputStream.computeInt32Size(2, this.desc_);
            }

            var1 = var2 + this.unknownFields.size();
            this.memoizedSerializedSize = var1;
            return var1;
         }
      }

      public boolean hasDesc() {
         boolean var1;
         if ((this.bitField0_ & 2) == 2) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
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
         } else {
            this.memoizedIsInitialized = 1;
            return true;
         }
      }

      public JvmProtoBuf.JvmMethodSignature.Builder newBuilderForType() {
         return newBuilder();
      }

      public JvmProtoBuf.JvmMethodSignature.Builder toBuilder() {
         return newBuilder(this);
      }

      @Override
      public void writeTo(CodedOutputStream var1) throws IOException {
         this.getSerializedSize();
         if ((this.bitField0_ & 1) == 1) {
            var1.writeInt32(1, this.name_);
         }

         if ((this.bitField0_ & 2) == 2) {
            var1.writeInt32(2, this.desc_);
         }

         var1.writeRawBytes(this.unknownFields);
      }

      public static final class Builder
         extends GeneratedMessageLite.Builder<JvmProtoBuf.JvmMethodSignature, JvmProtoBuf.JvmMethodSignature.Builder>
         implements JvmProtoBuf$JvmMethodSignatureOrBuilder {
         private int bitField0_;
         private int desc_;
         private int name_;

         private Builder() {
            this.maybeForceBuilderInitialization();
         }

         private static JvmProtoBuf.JvmMethodSignature.Builder create() {
            return new JvmProtoBuf.JvmMethodSignature.Builder();
         }

         private void maybeForceBuilderInitialization() {
         }

         public JvmProtoBuf.JvmMethodSignature build() {
            JvmProtoBuf.JvmMethodSignature var1 = this.buildPartial();
            if (var1.isInitialized()) {
               return var1;
            } else {
               throw newUninitializedMessageException(var1);
            }
         }

         public JvmProtoBuf.JvmMethodSignature buildPartial() {
            JvmProtoBuf.JvmMethodSignature var4 = new JvmProtoBuf.JvmMethodSignature(this);
            int var3 = this.bitField0_;
            byte var1 = 1;
            if ((var3 & 1) != 1) {
               var1 = 0;
            }

            var4.name_ = this.name_;
            int var2 = var1;
            if ((var3 & 2) == 2) {
               var2 = var1 | 2;
            }

            var4.desc_ = this.desc_;
            var4.bitField0_ = var2;
            return var4;
         }

         public JvmProtoBuf.JvmMethodSignature.Builder clone() {
            return create().mergeFrom(this.buildPartial());
         }

         public JvmProtoBuf.JvmMethodSignature getDefaultInstanceForType() {
            return JvmProtoBuf.JvmMethodSignature.getDefaultInstance();
         }

         @Override
         public final boolean isInitialized() {
            return true;
         }

         public JvmProtoBuf.JvmMethodSignature.Builder mergeFrom(JvmProtoBuf.JvmMethodSignature var1) {
            if (var1 == JvmProtoBuf.JvmMethodSignature.getDefaultInstance()) {
               return this;
            } else {
               if (var1.hasName()) {
                  this.setName(var1.getName());
               }

               if (var1.hasDesc()) {
                  this.setDesc(var1.getDesc());
               }

               this.setUnknownFields(this.getUnknownFields().concat(var1.unknownFields));
               return this;
            }
         }

         public JvmProtoBuf.JvmMethodSignature.Builder mergeFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws IOException {
            Object var3 = null;

            label75: {
               try {
                  var14 = JvmProtoBuf.JvmMethodSignature.PARSER.parsePartialFrom(var1, var2);
                  break label75;
               } catch (InvalidProtocolBufferException var11) {
                  var13 = var11;
                  var15 = (JvmProtoBuf.JvmMethodSignature)var11.getUnfinishedMessage();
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

         public JvmProtoBuf.JvmMethodSignature.Builder setDesc(int var1) {
            this.bitField0_ |= 2;
            this.desc_ = var1;
            return this;
         }

         public JvmProtoBuf.JvmMethodSignature.Builder setName(int var1) {
            this.bitField0_ |= 1;
            this.name_ = var1;
            return this;
         }
      }
   }

   public static final class JvmPropertySignature extends GeneratedMessageLite implements JvmProtoBuf$JvmPropertySignatureOrBuilder {
      public static Parser<JvmProtoBuf.JvmPropertySignature> PARSER = new AbstractParser<JvmProtoBuf.JvmPropertySignature>() {
         public JvmProtoBuf.JvmPropertySignature parsePartialFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws InvalidProtocolBufferException {
            return new JvmProtoBuf.JvmPropertySignature(var1, var2);
         }
      };
      private static final JvmProtoBuf.JvmPropertySignature defaultInstance;
      private int bitField0_;
      private JvmProtoBuf.JvmFieldSignature field_;
      private JvmProtoBuf.JvmMethodSignature getter_;
      private byte memoizedIsInitialized = -1;
      private int memoizedSerializedSize = -1;
      private JvmProtoBuf.JvmMethodSignature setter_;
      private JvmProtoBuf.JvmMethodSignature syntheticMethod_;
      private final ByteString unknownFields;

      static {
         JvmProtoBuf.JvmPropertySignature var0 = new JvmProtoBuf.JvmPropertySignature(true);
         defaultInstance = var0;
         var0.initFields();
      }

      private JvmPropertySignature(CodedInputStream param1, ExtensionRegistryLite param2) throws InvalidProtocolBufferException {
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
         // 006: putfield kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$JvmPropertySignature.memoizedIsInitialized B
         // 009: aload 0
         // 00a: bipush -1
         // 00b: putfield kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$JvmPropertySignature.memoizedSerializedSize I
         // 00e: aload 0
         // 00f: invokespecial kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$JvmPropertySignature.initFields ()V
         // 012: invokestatic kotlin/reflect/jvm/internal/impl/protobuf/ByteString.newOutput ()Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString$Output;
         // 015: astore 9
         // 017: aload 9
         // 019: bipush 1
         // 01a: invokestatic kotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream.newInstance (Ljava/io/OutputStream;I)Lkotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream;
         // 01d: astore 10
         // 01f: bipush 0
         // 020: istore 3
         // 021: iload 3
         // 022: ifne 1e1
         // 025: aload 1
         // 026: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readTag ()I
         // 029: istore 4
         // 02b: iload 4
         // 02d: ifeq 19b
         // 030: aconst_null
         // 031: astore 5
         // 033: aconst_null
         // 034: astore 6
         // 036: aconst_null
         // 037: astore 8
         // 039: aconst_null
         // 03a: astore 7
         // 03c: iload 4
         // 03e: bipush 10
         // 040: if_icmpeq 14e
         // 043: iload 4
         // 045: bipush 18
         // 047: if_icmpeq 101
         // 04a: iload 4
         // 04c: bipush 26
         // 04e: if_icmpeq 0b8
         // 051: iload 4
         // 053: bipush 34
         // 055: if_icmpeq 068
         // 058: aload 0
         // 059: aload 1
         // 05a: aload 10
         // 05c: aload 2
         // 05d: iload 4
         // 05f: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$JvmPropertySignature.parseUnknownField (Lkotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream;Lkotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream;Lkotlin/reflect/jvm/internal/impl/protobuf/ExtensionRegistryLite;I)Z
         // 062: ifne 021
         // 065: goto 19b
         // 068: aload 7
         // 06a: astore 5
         // 06c: aload 0
         // 06d: getfield kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$JvmPropertySignature.bitField0_ I
         // 070: bipush 8
         // 072: iand
         // 073: bipush 8
         // 075: if_icmpne 081
         // 078: aload 0
         // 079: getfield kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$JvmPropertySignature.setter_ Lkotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$JvmMethodSignature;
         // 07c: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$JvmMethodSignature.toBuilder ()Lkotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$JvmMethodSignature$Builder;
         // 07f: astore 5
         // 081: aload 1
         // 082: getstatic kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$JvmMethodSignature.PARSER Lkotlin/reflect/jvm/internal/impl/protobuf/Parser;
         // 085: aload 2
         // 086: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readMessage (Lkotlin/reflect/jvm/internal/impl/protobuf/Parser;Lkotlin/reflect/jvm/internal/impl/protobuf/ExtensionRegistryLite;)Lkotlin/reflect/jvm/internal/impl/protobuf/MessageLite;
         // 089: checkcast kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$JvmMethodSignature
         // 08c: astore 6
         // 08e: aload 0
         // 08f: aload 6
         // 091: putfield kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$JvmPropertySignature.setter_ Lkotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$JvmMethodSignature;
         // 094: aload 5
         // 096: ifnull 0aa
         // 099: aload 5
         // 09b: aload 6
         // 09d: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$JvmMethodSignature$Builder.mergeFrom (Lkotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$JvmMethodSignature;)Lkotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$JvmMethodSignature$Builder;
         // 0a0: pop
         // 0a1: aload 0
         // 0a2: aload 5
         // 0a4: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$JvmMethodSignature$Builder.buildPartial ()Lkotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$JvmMethodSignature;
         // 0a7: putfield kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$JvmPropertySignature.setter_ Lkotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$JvmMethodSignature;
         // 0aa: aload 0
         // 0ab: aload 0
         // 0ac: getfield kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$JvmPropertySignature.bitField0_ I
         // 0af: bipush 8
         // 0b1: ior
         // 0b2: putfield kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$JvmPropertySignature.bitField0_ I
         // 0b5: goto 021
         // 0b8: aload 0
         // 0b9: getfield kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$JvmPropertySignature.bitField0_ I
         // 0bc: bipush 4
         // 0bd: iand
         // 0be: bipush 4
         // 0bf: if_icmpne 0cb
         // 0c2: aload 0
         // 0c3: getfield kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$JvmPropertySignature.getter_ Lkotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$JvmMethodSignature;
         // 0c6: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$JvmMethodSignature.toBuilder ()Lkotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$JvmMethodSignature$Builder;
         // 0c9: astore 5
         // 0cb: aload 1
         // 0cc: getstatic kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$JvmMethodSignature.PARSER Lkotlin/reflect/jvm/internal/impl/protobuf/Parser;
         // 0cf: aload 2
         // 0d0: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readMessage (Lkotlin/reflect/jvm/internal/impl/protobuf/Parser;Lkotlin/reflect/jvm/internal/impl/protobuf/ExtensionRegistryLite;)Lkotlin/reflect/jvm/internal/impl/protobuf/MessageLite;
         // 0d3: checkcast kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$JvmMethodSignature
         // 0d6: astore 6
         // 0d8: aload 0
         // 0d9: aload 6
         // 0db: putfield kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$JvmPropertySignature.getter_ Lkotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$JvmMethodSignature;
         // 0de: aload 5
         // 0e0: ifnull 0f4
         // 0e3: aload 5
         // 0e5: aload 6
         // 0e7: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$JvmMethodSignature$Builder.mergeFrom (Lkotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$JvmMethodSignature;)Lkotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$JvmMethodSignature$Builder;
         // 0ea: pop
         // 0eb: aload 0
         // 0ec: aload 5
         // 0ee: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$JvmMethodSignature$Builder.buildPartial ()Lkotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$JvmMethodSignature;
         // 0f1: putfield kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$JvmPropertySignature.getter_ Lkotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$JvmMethodSignature;
         // 0f4: aload 0
         // 0f5: aload 0
         // 0f6: getfield kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$JvmPropertySignature.bitField0_ I
         // 0f9: bipush 4
         // 0fa: ior
         // 0fb: putfield kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$JvmPropertySignature.bitField0_ I
         // 0fe: goto 021
         // 101: aload 6
         // 103: astore 5
         // 105: aload 0
         // 106: getfield kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$JvmPropertySignature.bitField0_ I
         // 109: bipush 2
         // 10a: iand
         // 10b: bipush 2
         // 10c: if_icmpne 118
         // 10f: aload 0
         // 110: getfield kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$JvmPropertySignature.syntheticMethod_ Lkotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$JvmMethodSignature;
         // 113: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$JvmMethodSignature.toBuilder ()Lkotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$JvmMethodSignature$Builder;
         // 116: astore 5
         // 118: aload 1
         // 119: getstatic kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$JvmMethodSignature.PARSER Lkotlin/reflect/jvm/internal/impl/protobuf/Parser;
         // 11c: aload 2
         // 11d: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readMessage (Lkotlin/reflect/jvm/internal/impl/protobuf/Parser;Lkotlin/reflect/jvm/internal/impl/protobuf/ExtensionRegistryLite;)Lkotlin/reflect/jvm/internal/impl/protobuf/MessageLite;
         // 120: checkcast kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$JvmMethodSignature
         // 123: astore 6
         // 125: aload 0
         // 126: aload 6
         // 128: putfield kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$JvmPropertySignature.syntheticMethod_ Lkotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$JvmMethodSignature;
         // 12b: aload 5
         // 12d: ifnull 141
         // 130: aload 5
         // 132: aload 6
         // 134: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$JvmMethodSignature$Builder.mergeFrom (Lkotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$JvmMethodSignature;)Lkotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$JvmMethodSignature$Builder;
         // 137: pop
         // 138: aload 0
         // 139: aload 5
         // 13b: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$JvmMethodSignature$Builder.buildPartial ()Lkotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$JvmMethodSignature;
         // 13e: putfield kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$JvmPropertySignature.syntheticMethod_ Lkotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$JvmMethodSignature;
         // 141: aload 0
         // 142: aload 0
         // 143: getfield kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$JvmPropertySignature.bitField0_ I
         // 146: bipush 2
         // 147: ior
         // 148: putfield kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$JvmPropertySignature.bitField0_ I
         // 14b: goto 021
         // 14e: aload 8
         // 150: astore 5
         // 152: aload 0
         // 153: getfield kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$JvmPropertySignature.bitField0_ I
         // 156: bipush 1
         // 157: iand
         // 158: bipush 1
         // 159: if_icmpne 165
         // 15c: aload 0
         // 15d: getfield kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$JvmPropertySignature.field_ Lkotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$JvmFieldSignature;
         // 160: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$JvmFieldSignature.toBuilder ()Lkotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$JvmFieldSignature$Builder;
         // 163: astore 5
         // 165: aload 1
         // 166: getstatic kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$JvmFieldSignature.PARSER Lkotlin/reflect/jvm/internal/impl/protobuf/Parser;
         // 169: aload 2
         // 16a: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readMessage (Lkotlin/reflect/jvm/internal/impl/protobuf/Parser;Lkotlin/reflect/jvm/internal/impl/protobuf/ExtensionRegistryLite;)Lkotlin/reflect/jvm/internal/impl/protobuf/MessageLite;
         // 16d: checkcast kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$JvmFieldSignature
         // 170: astore 6
         // 172: aload 0
         // 173: aload 6
         // 175: putfield kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$JvmPropertySignature.field_ Lkotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$JvmFieldSignature;
         // 178: aload 5
         // 17a: ifnull 18e
         // 17d: aload 5
         // 17f: aload 6
         // 181: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$JvmFieldSignature$Builder.mergeFrom (Lkotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$JvmFieldSignature;)Lkotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$JvmFieldSignature$Builder;
         // 184: pop
         // 185: aload 0
         // 186: aload 5
         // 188: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$JvmFieldSignature$Builder.buildPartial ()Lkotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$JvmFieldSignature;
         // 18b: putfield kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$JvmPropertySignature.field_ Lkotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$JvmFieldSignature;
         // 18e: aload 0
         // 18f: aload 0
         // 190: getfield kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$JvmPropertySignature.bitField0_ I
         // 193: bipush 1
         // 194: ior
         // 195: putfield kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$JvmPropertySignature.bitField0_ I
         // 198: goto 021
         // 19b: bipush 1
         // 19c: istore 3
         // 19d: goto 021
         // 1a0: astore 1
         // 1a1: goto 1be
         // 1a4: astore 1
         // 1a5: new kotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException
         // 1a8: astore 2
         // 1a9: aload 2
         // 1aa: aload 1
         // 1ab: invokevirtual java/io/IOException.getMessage ()Ljava/lang/String;
         // 1ae: invokespecial kotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException.<init> (Ljava/lang/String;)V
         // 1b1: aload 2
         // 1b2: aload 0
         // 1b3: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException.setUnfinishedMessage (Lkotlin/reflect/jvm/internal/impl/protobuf/MessageLite;)Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;
         // 1b6: athrow
         // 1b7: astore 1
         // 1b8: aload 1
         // 1b9: aload 0
         // 1ba: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException.setUnfinishedMessage (Lkotlin/reflect/jvm/internal/impl/protobuf/MessageLite;)Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;
         // 1bd: athrow
         // 1be: aload 10
         // 1c0: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream.flush ()V
         // 1c3: aload 0
         // 1c4: aload 9
         // 1c6: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/ByteString$Output.toByteString ()Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 1c9: putfield kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$JvmPropertySignature.unknownFields Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 1cc: goto 1db
         // 1cf: astore 1
         // 1d0: aload 0
         // 1d1: aload 9
         // 1d3: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/ByteString$Output.toByteString ()Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 1d6: putfield kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$JvmPropertySignature.unknownFields Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 1d9: aload 1
         // 1da: athrow
         // 1db: aload 0
         // 1dc: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$JvmPropertySignature.makeExtensionsImmutable ()V
         // 1df: aload 1
         // 1e0: athrow
         // 1e1: aload 10
         // 1e3: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream.flush ()V
         // 1e6: aload 0
         // 1e7: aload 9
         // 1e9: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/ByteString$Output.toByteString ()Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 1ec: putfield kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$JvmPropertySignature.unknownFields Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 1ef: goto 1fe
         // 1f2: astore 1
         // 1f3: aload 0
         // 1f4: aload 9
         // 1f6: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/ByteString$Output.toByteString ()Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 1f9: putfield kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$JvmPropertySignature.unknownFields Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 1fc: aload 1
         // 1fd: athrow
         // 1fe: aload 0
         // 1ff: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$JvmPropertySignature.makeExtensionsImmutable ()V
         // 202: return
         // 203: astore 2
         // 204: goto 1c3
         // 207: astore 1
         // 208: goto 1e6
      }

      private JvmPropertySignature(GeneratedMessageLite.Builder var1) {
         super(var1);
         this.unknownFields = var1.getUnknownFields();
      }

      private JvmPropertySignature(boolean var1) {
         this.unknownFields = ByteString.EMPTY;
      }

      public static JvmProtoBuf.JvmPropertySignature getDefaultInstance() {
         return defaultInstance;
      }

      private void initFields() {
         this.field_ = JvmProtoBuf.JvmFieldSignature.getDefaultInstance();
         this.syntheticMethod_ = JvmProtoBuf.JvmMethodSignature.getDefaultInstance();
         this.getter_ = JvmProtoBuf.JvmMethodSignature.getDefaultInstance();
         this.setter_ = JvmProtoBuf.JvmMethodSignature.getDefaultInstance();
      }

      public static JvmProtoBuf.JvmPropertySignature.Builder newBuilder() {
         return JvmProtoBuf.JvmPropertySignature.Builder.create();
      }

      public static JvmProtoBuf.JvmPropertySignature.Builder newBuilder(JvmProtoBuf.JvmPropertySignature var0) {
         return newBuilder().mergeFrom(var0);
      }

      public JvmProtoBuf.JvmPropertySignature getDefaultInstanceForType() {
         return defaultInstance;
      }

      public JvmProtoBuf.JvmFieldSignature getField() {
         return this.field_;
      }

      public JvmProtoBuf.JvmMethodSignature getGetter() {
         return this.getter_;
      }

      @Override
      public Parser<JvmProtoBuf.JvmPropertySignature> getParserForType() {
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
               var2 = 0 + CodedOutputStream.computeMessageSize(1, this.field_);
            }

            var1 = var2;
            if ((this.bitField0_ & 2) == 2) {
               var1 = var2 + CodedOutputStream.computeMessageSize(2, this.syntheticMethod_);
            }

            var2 = var1;
            if ((this.bitField0_ & 4) == 4) {
               var2 = var1 + CodedOutputStream.computeMessageSize(3, this.getter_);
            }

            var1 = var2;
            if ((this.bitField0_ & 8) == 8) {
               var1 = var2 + CodedOutputStream.computeMessageSize(4, this.setter_);
            }

            var1 += this.unknownFields.size();
            this.memoizedSerializedSize = var1;
            return var1;
         }
      }

      public JvmProtoBuf.JvmMethodSignature getSetter() {
         return this.setter_;
      }

      public JvmProtoBuf.JvmMethodSignature getSyntheticMethod() {
         return this.syntheticMethod_;
      }

      public boolean hasField() {
         int var1 = this.bitField0_;
         boolean var2 = true;
         if ((var1 & 1) != 1) {
            var2 = false;
         }

         return var2;
      }

      public boolean hasGetter() {
         boolean var1;
         if ((this.bitField0_ & 4) == 4) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean hasSetter() {
         boolean var1;
         if ((this.bitField0_ & 8) == 8) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean hasSyntheticMethod() {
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
            this.memoizedIsInitialized = 1;
            return true;
         }
      }

      public JvmProtoBuf.JvmPropertySignature.Builder newBuilderForType() {
         return newBuilder();
      }

      public JvmProtoBuf.JvmPropertySignature.Builder toBuilder() {
         return newBuilder(this);
      }

      @Override
      public void writeTo(CodedOutputStream var1) throws IOException {
         this.getSerializedSize();
         if ((this.bitField0_ & 1) == 1) {
            var1.writeMessage(1, this.field_);
         }

         if ((this.bitField0_ & 2) == 2) {
            var1.writeMessage(2, this.syntheticMethod_);
         }

         if ((this.bitField0_ & 4) == 4) {
            var1.writeMessage(3, this.getter_);
         }

         if ((this.bitField0_ & 8) == 8) {
            var1.writeMessage(4, this.setter_);
         }

         var1.writeRawBytes(this.unknownFields);
      }

      public static final class Builder
         extends GeneratedMessageLite.Builder<JvmProtoBuf.JvmPropertySignature, JvmProtoBuf.JvmPropertySignature.Builder>
         implements JvmProtoBuf$JvmPropertySignatureOrBuilder {
         private int bitField0_;
         private JvmProtoBuf.JvmFieldSignature field_ = JvmProtoBuf.JvmFieldSignature.getDefaultInstance();
         private JvmProtoBuf.JvmMethodSignature getter_;
         private JvmProtoBuf.JvmMethodSignature setter_;
         private JvmProtoBuf.JvmMethodSignature syntheticMethod_ = JvmProtoBuf.JvmMethodSignature.getDefaultInstance();

         private Builder() {
            this.getter_ = JvmProtoBuf.JvmMethodSignature.getDefaultInstance();
            this.setter_ = JvmProtoBuf.JvmMethodSignature.getDefaultInstance();
            this.maybeForceBuilderInitialization();
         }

         private static JvmProtoBuf.JvmPropertySignature.Builder create() {
            return new JvmProtoBuf.JvmPropertySignature.Builder();
         }

         private void maybeForceBuilderInitialization() {
         }

         public JvmProtoBuf.JvmPropertySignature build() {
            JvmProtoBuf.JvmPropertySignature var1 = this.buildPartial();
            if (var1.isInitialized()) {
               return var1;
            } else {
               throw newUninitializedMessageException(var1);
            }
         }

         public JvmProtoBuf.JvmPropertySignature buildPartial() {
            JvmProtoBuf.JvmPropertySignature var4 = new JvmProtoBuf.JvmPropertySignature(this);
            int var3 = this.bitField0_;
            int var2 = 1;
            if ((var3 & 1) != 1) {
               var2 = 0;
            }

            var4.field_ = this.field_;
            int var1 = var2;
            if ((var3 & 2) == 2) {
               var1 = var2 | 2;
            }

            var4.syntheticMethod_ = this.syntheticMethod_;
            var2 = var1;
            if ((var3 & 4) == 4) {
               var2 = var1 | 4;
            }

            var4.getter_ = this.getter_;
            var1 = var2;
            if ((var3 & 8) == 8) {
               var1 = var2 | 8;
            }

            var4.setter_ = this.setter_;
            var4.bitField0_ = var1;
            return var4;
         }

         public JvmProtoBuf.JvmPropertySignature.Builder clone() {
            return create().mergeFrom(this.buildPartial());
         }

         public JvmProtoBuf.JvmPropertySignature getDefaultInstanceForType() {
            return JvmProtoBuf.JvmPropertySignature.getDefaultInstance();
         }

         @Override
         public final boolean isInitialized() {
            return true;
         }

         public JvmProtoBuf.JvmPropertySignature.Builder mergeField(JvmProtoBuf.JvmFieldSignature var1) {
            if ((this.bitField0_ & 1) == 1 && this.field_ != JvmProtoBuf.JvmFieldSignature.getDefaultInstance()) {
               this.field_ = JvmProtoBuf.JvmFieldSignature.newBuilder(this.field_).mergeFrom(var1).buildPartial();
            } else {
               this.field_ = var1;
            }

            this.bitField0_ |= 1;
            return this;
         }

         public JvmProtoBuf.JvmPropertySignature.Builder mergeFrom(JvmProtoBuf.JvmPropertySignature var1) {
            if (var1 == JvmProtoBuf.JvmPropertySignature.getDefaultInstance()) {
               return this;
            } else {
               if (var1.hasField()) {
                  this.mergeField(var1.getField());
               }

               if (var1.hasSyntheticMethod()) {
                  this.mergeSyntheticMethod(var1.getSyntheticMethod());
               }

               if (var1.hasGetter()) {
                  this.mergeGetter(var1.getGetter());
               }

               if (var1.hasSetter()) {
                  this.mergeSetter(var1.getSetter());
               }

               this.setUnknownFields(this.getUnknownFields().concat(var1.unknownFields));
               return this;
            }
         }

         public JvmProtoBuf.JvmPropertySignature.Builder mergeFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws IOException {
            Object var3 = null;

            label75: {
               try {
                  var14 = JvmProtoBuf.JvmPropertySignature.PARSER.parsePartialFrom(var1, var2);
                  break label75;
               } catch (InvalidProtocolBufferException var11) {
                  var13 = var11;
                  var15 = (JvmProtoBuf.JvmPropertySignature)var11.getUnfinishedMessage();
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

         public JvmProtoBuf.JvmPropertySignature.Builder mergeGetter(JvmProtoBuf.JvmMethodSignature var1) {
            if ((this.bitField0_ & 4) == 4 && this.getter_ != JvmProtoBuf.JvmMethodSignature.getDefaultInstance()) {
               this.getter_ = JvmProtoBuf.JvmMethodSignature.newBuilder(this.getter_).mergeFrom(var1).buildPartial();
            } else {
               this.getter_ = var1;
            }

            this.bitField0_ |= 4;
            return this;
         }

         public JvmProtoBuf.JvmPropertySignature.Builder mergeSetter(JvmProtoBuf.JvmMethodSignature var1) {
            if ((this.bitField0_ & 8) == 8 && this.setter_ != JvmProtoBuf.JvmMethodSignature.getDefaultInstance()) {
               this.setter_ = JvmProtoBuf.JvmMethodSignature.newBuilder(this.setter_).mergeFrom(var1).buildPartial();
            } else {
               this.setter_ = var1;
            }

            this.bitField0_ |= 8;
            return this;
         }

         public JvmProtoBuf.JvmPropertySignature.Builder mergeSyntheticMethod(JvmProtoBuf.JvmMethodSignature var1) {
            if ((this.bitField0_ & 2) == 2 && this.syntheticMethod_ != JvmProtoBuf.JvmMethodSignature.getDefaultInstance()) {
               this.syntheticMethod_ = JvmProtoBuf.JvmMethodSignature.newBuilder(this.syntheticMethod_).mergeFrom(var1).buildPartial();
            } else {
               this.syntheticMethod_ = var1;
            }

            this.bitField0_ |= 2;
            return this;
         }
      }
   }

   public static final class StringTableTypes extends GeneratedMessageLite implements JvmProtoBuf$StringTableTypesOrBuilder {
      public static Parser<JvmProtoBuf.StringTableTypes> PARSER = new AbstractParser<JvmProtoBuf.StringTableTypes>() {
         public JvmProtoBuf.StringTableTypes parsePartialFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws InvalidProtocolBufferException {
            return new JvmProtoBuf.StringTableTypes(var1, var2);
         }
      };
      private static final JvmProtoBuf.StringTableTypes defaultInstance;
      private int localNameMemoizedSerializedSize = -1;
      private List<Integer> localName_;
      private byte memoizedIsInitialized = -1;
      private int memoizedSerializedSize = -1;
      private List<JvmProtoBuf.StringTableTypes.Record> record_;
      private final ByteString unknownFields;

      static {
         JvmProtoBuf.StringTableTypes var0 = new JvmProtoBuf.StringTableTypes(true);
         defaultInstance = var0;
         var0.initFields();
      }

      private StringTableTypes(CodedInputStream param1, ExtensionRegistryLite param2) throws InvalidProtocolBufferException {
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
         // 006: putfield kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$StringTableTypes.localNameMemoizedSerializedSize I
         // 009: aload 0
         // 00a: bipush -1
         // 00b: putfield kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$StringTableTypes.memoizedIsInitialized B
         // 00e: aload 0
         // 00f: bipush -1
         // 010: putfield kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$StringTableTypes.memoizedSerializedSize I
         // 013: aload 0
         // 014: invokespecial kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$StringTableTypes.initFields ()V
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
         // 02b: ifne 253
         // 02e: iload 3
         // 02f: istore 4
         // 031: iload 3
         // 032: istore 5
         // 034: iload 3
         // 035: istore 6
         // 037: aload 1
         // 038: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readTag ()I
         // 03b: istore 7
         // 03d: iload 7
         // 03f: ifeq 1d6
         // 042: iload 7
         // 044: bipush 10
         // 046: if_icmpeq 178
         // 049: iload 7
         // 04b: bipush 40
         // 04d: if_icmpeq 11b
         // 050: iload 7
         // 052: bipush 42
         // 054: if_icmpeq 070
         // 057: iload 3
         // 058: istore 4
         // 05a: iload 3
         // 05b: istore 5
         // 05d: iload 3
         // 05e: istore 6
         // 060: aload 0
         // 061: aload 1
         // 062: aload 11
         // 064: aload 2
         // 065: iload 7
         // 067: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$StringTableTypes.parseUnknownField (Lkotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream;Lkotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream;Lkotlin/reflect/jvm/internal/impl/protobuf/ExtensionRegistryLite;I)Z
         // 06a: ifne 029
         // 06d: goto 1d6
         // 070: iload 3
         // 071: istore 4
         // 073: iload 3
         // 074: istore 5
         // 076: iload 3
         // 077: istore 6
         // 079: aload 1
         // 07a: aload 1
         // 07b: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readRawVarint32 ()I
         // 07e: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.pushLimit (I)I
         // 081: istore 9
         // 083: iload 3
         // 084: istore 7
         // 086: iload 3
         // 087: bipush 2
         // 088: iand
         // 089: bipush 2
         // 08a: if_icmpeq 0d0
         // 08d: iload 3
         // 08e: istore 7
         // 090: iload 3
         // 091: istore 4
         // 093: iload 3
         // 094: istore 5
         // 096: iload 3
         // 097: istore 6
         // 099: aload 1
         // 09a: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.getBytesUntilLimit ()I
         // 09d: ifle 0d0
         // 0a0: iload 3
         // 0a1: istore 4
         // 0a3: iload 3
         // 0a4: istore 5
         // 0a6: iload 3
         // 0a7: istore 6
         // 0a9: new java/util/ArrayList
         // 0ac: astore 12
         // 0ae: iload 3
         // 0af: istore 4
         // 0b1: iload 3
         // 0b2: istore 5
         // 0b4: iload 3
         // 0b5: istore 6
         // 0b7: aload 12
         // 0b9: invokespecial java/util/ArrayList.<init> ()V
         // 0bc: iload 3
         // 0bd: istore 4
         // 0bf: iload 3
         // 0c0: istore 5
         // 0c2: iload 3
         // 0c3: istore 6
         // 0c5: aload 0
         // 0c6: aload 12
         // 0c8: putfield kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$StringTableTypes.localName_ Ljava/util/List;
         // 0cb: iload 3
         // 0cc: bipush 2
         // 0cd: ior
         // 0ce: istore 7
         // 0d0: iload 7
         // 0d2: istore 4
         // 0d4: iload 7
         // 0d6: istore 5
         // 0d8: iload 7
         // 0da: istore 6
         // 0dc: aload 1
         // 0dd: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.getBytesUntilLimit ()I
         // 0e0: ifle 103
         // 0e3: iload 7
         // 0e5: istore 4
         // 0e7: iload 7
         // 0e9: istore 5
         // 0eb: iload 7
         // 0ed: istore 6
         // 0ef: aload 0
         // 0f0: getfield kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$StringTableTypes.localName_ Ljava/util/List;
         // 0f3: aload 1
         // 0f4: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readInt32 ()I
         // 0f7: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
         // 0fa: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
         // 0ff: pop
         // 100: goto 0d0
         // 103: iload 7
         // 105: istore 4
         // 107: iload 7
         // 109: istore 5
         // 10b: iload 7
         // 10d: istore 6
         // 10f: aload 1
         // 110: iload 9
         // 112: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.popLimit (I)V
         // 115: iload 7
         // 117: istore 3
         // 118: goto 029
         // 11b: iload 3
         // 11c: istore 7
         // 11e: iload 3
         // 11f: bipush 2
         // 120: iand
         // 121: bipush 2
         // 122: if_icmpeq 155
         // 125: iload 3
         // 126: istore 4
         // 128: iload 3
         // 129: istore 5
         // 12b: iload 3
         // 12c: istore 6
         // 12e: new java/util/ArrayList
         // 131: astore 12
         // 133: iload 3
         // 134: istore 4
         // 136: iload 3
         // 137: istore 5
         // 139: iload 3
         // 13a: istore 6
         // 13c: aload 12
         // 13e: invokespecial java/util/ArrayList.<init> ()V
         // 141: iload 3
         // 142: istore 4
         // 144: iload 3
         // 145: istore 5
         // 147: iload 3
         // 148: istore 6
         // 14a: aload 0
         // 14b: aload 12
         // 14d: putfield kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$StringTableTypes.localName_ Ljava/util/List;
         // 150: iload 3
         // 151: bipush 2
         // 152: ior
         // 153: istore 7
         // 155: iload 7
         // 157: istore 4
         // 159: iload 7
         // 15b: istore 5
         // 15d: iload 7
         // 15f: istore 6
         // 161: aload 0
         // 162: getfield kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$StringTableTypes.localName_ Ljava/util/List;
         // 165: aload 1
         // 166: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readInt32 ()I
         // 169: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
         // 16c: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
         // 171: pop
         // 172: iload 7
         // 174: istore 3
         // 175: goto 029
         // 178: iload 3
         // 179: istore 7
         // 17b: iload 3
         // 17c: bipush 1
         // 17d: iand
         // 17e: bipush 1
         // 17f: if_icmpeq 1b2
         // 182: iload 3
         // 183: istore 4
         // 185: iload 3
         // 186: istore 5
         // 188: iload 3
         // 189: istore 6
         // 18b: new java/util/ArrayList
         // 18e: astore 12
         // 190: iload 3
         // 191: istore 4
         // 193: iload 3
         // 194: istore 5
         // 196: iload 3
         // 197: istore 6
         // 199: aload 12
         // 19b: invokespecial java/util/ArrayList.<init> ()V
         // 19e: iload 3
         // 19f: istore 4
         // 1a1: iload 3
         // 1a2: istore 5
         // 1a4: iload 3
         // 1a5: istore 6
         // 1a7: aload 0
         // 1a8: aload 12
         // 1aa: putfield kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$StringTableTypes.record_ Ljava/util/List;
         // 1ad: iload 3
         // 1ae: bipush 1
         // 1af: ior
         // 1b0: istore 7
         // 1b2: iload 7
         // 1b4: istore 4
         // 1b6: iload 7
         // 1b8: istore 5
         // 1ba: iload 7
         // 1bc: istore 6
         // 1be: aload 0
         // 1bf: getfield kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$StringTableTypes.record_ Ljava/util/List;
         // 1c2: aload 1
         // 1c3: getstatic kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$StringTableTypes$Record.PARSER Lkotlin/reflect/jvm/internal/impl/protobuf/Parser;
         // 1c6: aload 2
         // 1c7: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readMessage (Lkotlin/reflect/jvm/internal/impl/protobuf/Parser;Lkotlin/reflect/jvm/internal/impl/protobuf/ExtensionRegistryLite;)Lkotlin/reflect/jvm/internal/impl/protobuf/MessageLite;
         // 1ca: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
         // 1cf: pop
         // 1d0: iload 7
         // 1d2: istore 3
         // 1d3: goto 029
         // 1d6: bipush 1
         // 1d7: istore 8
         // 1d9: goto 029
         // 1dc: astore 1
         // 1dd: goto 20a
         // 1e0: astore 1
         // 1e1: iload 5
         // 1e3: istore 4
         // 1e5: new kotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException
         // 1e8: astore 2
         // 1e9: iload 5
         // 1eb: istore 4
         // 1ed: aload 2
         // 1ee: aload 1
         // 1ef: invokevirtual java/io/IOException.getMessage ()Ljava/lang/String;
         // 1f2: invokespecial kotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException.<init> (Ljava/lang/String;)V
         // 1f5: iload 5
         // 1f7: istore 4
         // 1f9: aload 2
         // 1fa: aload 0
         // 1fb: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException.setUnfinishedMessage (Lkotlin/reflect/jvm/internal/impl/protobuf/MessageLite;)Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;
         // 1fe: athrow
         // 1ff: astore 1
         // 200: iload 6
         // 202: istore 4
         // 204: aload 1
         // 205: aload 0
         // 206: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException.setUnfinishedMessage (Lkotlin/reflect/jvm/internal/impl/protobuf/MessageLite;)Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;
         // 209: athrow
         // 20a: iload 4
         // 20c: bipush 1
         // 20d: iand
         // 20e: bipush 1
         // 20f: if_icmpne 21d
         // 212: aload 0
         // 213: aload 0
         // 214: getfield kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$StringTableTypes.record_ Ljava/util/List;
         // 217: invokestatic java/util/Collections.unmodifiableList (Ljava/util/List;)Ljava/util/List;
         // 21a: putfield kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$StringTableTypes.record_ Ljava/util/List;
         // 21d: iload 4
         // 21f: bipush 2
         // 220: iand
         // 221: bipush 2
         // 222: if_icmpne 230
         // 225: aload 0
         // 226: aload 0
         // 227: getfield kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$StringTableTypes.localName_ Ljava/util/List;
         // 22a: invokestatic java/util/Collections.unmodifiableList (Ljava/util/List;)Ljava/util/List;
         // 22d: putfield kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$StringTableTypes.localName_ Ljava/util/List;
         // 230: aload 11
         // 232: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream.flush ()V
         // 235: aload 0
         // 236: aload 10
         // 238: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/ByteString$Output.toByteString ()Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 23b: putfield kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$StringTableTypes.unknownFields Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 23e: goto 24d
         // 241: astore 1
         // 242: aload 0
         // 243: aload 10
         // 245: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/ByteString$Output.toByteString ()Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 248: putfield kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$StringTableTypes.unknownFields Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 24b: aload 1
         // 24c: athrow
         // 24d: aload 0
         // 24e: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$StringTableTypes.makeExtensionsImmutable ()V
         // 251: aload 1
         // 252: athrow
         // 253: iload 3
         // 254: bipush 1
         // 255: iand
         // 256: bipush 1
         // 257: if_icmpne 265
         // 25a: aload 0
         // 25b: aload 0
         // 25c: getfield kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$StringTableTypes.record_ Ljava/util/List;
         // 25f: invokestatic java/util/Collections.unmodifiableList (Ljava/util/List;)Ljava/util/List;
         // 262: putfield kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$StringTableTypes.record_ Ljava/util/List;
         // 265: iload 3
         // 266: bipush 2
         // 267: iand
         // 268: bipush 2
         // 269: if_icmpne 277
         // 26c: aload 0
         // 26d: aload 0
         // 26e: getfield kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$StringTableTypes.localName_ Ljava/util/List;
         // 271: invokestatic java/util/Collections.unmodifiableList (Ljava/util/List;)Ljava/util/List;
         // 274: putfield kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$StringTableTypes.localName_ Ljava/util/List;
         // 277: aload 11
         // 279: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream.flush ()V
         // 27c: aload 0
         // 27d: aload 10
         // 27f: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/ByteString$Output.toByteString ()Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 282: putfield kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$StringTableTypes.unknownFields Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 285: goto 294
         // 288: astore 1
         // 289: aload 0
         // 28a: aload 10
         // 28c: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/ByteString$Output.toByteString ()Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 28f: putfield kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$StringTableTypes.unknownFields Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
         // 292: aload 1
         // 293: athrow
         // 294: aload 0
         // 295: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$StringTableTypes.makeExtensionsImmutable ()V
         // 298: return
         // 299: astore 2
         // 29a: goto 235
         // 29d: astore 1
         // 29e: goto 27c
      }

      private StringTableTypes(GeneratedMessageLite.Builder var1) {
         super(var1);
         this.unknownFields = var1.getUnknownFields();
      }

      private StringTableTypes(boolean var1) {
         this.unknownFields = ByteString.EMPTY;
      }

      public static JvmProtoBuf.StringTableTypes getDefaultInstance() {
         return defaultInstance;
      }

      private void initFields() {
         this.record_ = Collections.emptyList();
         this.localName_ = Collections.emptyList();
      }

      public static JvmProtoBuf.StringTableTypes.Builder newBuilder() {
         return JvmProtoBuf.StringTableTypes.Builder.create();
      }

      public static JvmProtoBuf.StringTableTypes.Builder newBuilder(JvmProtoBuf.StringTableTypes var0) {
         return newBuilder().mergeFrom(var0);
      }

      public static JvmProtoBuf.StringTableTypes parseDelimitedFrom(InputStream var0, ExtensionRegistryLite var1) throws IOException {
         return PARSER.parseDelimitedFrom(var0, var1);
      }

      public JvmProtoBuf.StringTableTypes getDefaultInstanceForType() {
         return defaultInstance;
      }

      public List<Integer> getLocalNameList() {
         return this.localName_;
      }

      @Override
      public Parser<JvmProtoBuf.StringTableTypes> getParserForType() {
         return PARSER;
      }

      public List<JvmProtoBuf.StringTableTypes.Record> getRecordList() {
         return this.record_;
      }

      @Override
      public int getSerializedSize() {
         int var1 = this.memoizedSerializedSize;
         if (var1 != -1) {
            return var1;
         } else {
            int var3 = 0;
            int var2 = 0;

            for (var1 = 0; var2 < this.record_.size(); var2++) {
               var1 += CodedOutputStream.computeMessageSize(1, this.record_.get(var2));
            }

            for (var2 = 0; var3 < this.localName_.size(); var3++) {
               var2 += CodedOutputStream.computeInt32SizeNoTag(this.localName_.get(var3));
            }

            var3 = var1 + var2;
            var1 = var3;
            if (!this.getLocalNameList().isEmpty()) {
               var1 = var3 + 1 + CodedOutputStream.computeInt32SizeNoTag(var2);
            }

            this.localNameMemoizedSerializedSize = var2;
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

      public JvmProtoBuf.StringTableTypes.Builder newBuilderForType() {
         return newBuilder();
      }

      public JvmProtoBuf.StringTableTypes.Builder toBuilder() {
         return newBuilder(this);
      }

      @Override
      public void writeTo(CodedOutputStream var1) throws IOException {
         this.getSerializedSize();
         byte var3 = 0;

         for (int var2 = 0; var2 < this.record_.size(); var2++) {
            var1.writeMessage(1, this.record_.get(var2));
         }

         int var4 = var3;
         if (this.getLocalNameList().size() > 0) {
            var1.writeRawVarint32(42);
            var1.writeRawVarint32(this.localNameMemoizedSerializedSize);
            var4 = var3;
         }

         while (var4 < this.localName_.size()) {
            var1.writeInt32NoTag(this.localName_.get(var4));
            var4++;
         }

         var1.writeRawBytes(this.unknownFields);
      }

      public static final class Builder
         extends GeneratedMessageLite.Builder<JvmProtoBuf.StringTableTypes, JvmProtoBuf.StringTableTypes.Builder>
         implements JvmProtoBuf$StringTableTypesOrBuilder {
         private int bitField0_;
         private List<Integer> localName_;
         private List<JvmProtoBuf.StringTableTypes.Record> record_ = Collections.emptyList();

         private Builder() {
            this.localName_ = Collections.emptyList();
            this.maybeForceBuilderInitialization();
         }

         private static JvmProtoBuf.StringTableTypes.Builder create() {
            return new JvmProtoBuf.StringTableTypes.Builder();
         }

         private void ensureLocalNameIsMutable() {
            if ((this.bitField0_ & 2) != 2) {
               this.localName_ = new ArrayList<>(this.localName_);
               this.bitField0_ |= 2;
            }
         }

         private void ensureRecordIsMutable() {
            if ((this.bitField0_ & 1) != 1) {
               this.record_ = new ArrayList<>(this.record_);
               this.bitField0_ |= 1;
            }
         }

         private void maybeForceBuilderInitialization() {
         }

         public JvmProtoBuf.StringTableTypes build() {
            JvmProtoBuf.StringTableTypes var1 = this.buildPartial();
            if (var1.isInitialized()) {
               return var1;
            } else {
               throw newUninitializedMessageException(var1);
            }
         }

         public JvmProtoBuf.StringTableTypes buildPartial() {
            JvmProtoBuf.StringTableTypes var1 = new JvmProtoBuf.StringTableTypes(this);
            if ((this.bitField0_ & 1) == 1) {
               this.record_ = Collections.unmodifiableList(this.record_);
               this.bitField0_ &= -2;
            }

            var1.record_ = this.record_;
            if ((this.bitField0_ & 2) == 2) {
               this.localName_ = Collections.unmodifiableList(this.localName_);
               this.bitField0_ &= -3;
            }

            var1.localName_ = this.localName_;
            return var1;
         }

         public JvmProtoBuf.StringTableTypes.Builder clone() {
            return create().mergeFrom(this.buildPartial());
         }

         public JvmProtoBuf.StringTableTypes getDefaultInstanceForType() {
            return JvmProtoBuf.StringTableTypes.getDefaultInstance();
         }

         @Override
         public final boolean isInitialized() {
            return true;
         }

         public JvmProtoBuf.StringTableTypes.Builder mergeFrom(JvmProtoBuf.StringTableTypes var1) {
            if (var1 == JvmProtoBuf.StringTableTypes.getDefaultInstance()) {
               return this;
            } else {
               if (!var1.record_.isEmpty()) {
                  if (this.record_.isEmpty()) {
                     this.record_ = var1.record_;
                     this.bitField0_ &= -2;
                  } else {
                     this.ensureRecordIsMutable();
                     this.record_.addAll(var1.record_);
                  }
               }

               if (!var1.localName_.isEmpty()) {
                  if (this.localName_.isEmpty()) {
                     this.localName_ = var1.localName_;
                     this.bitField0_ &= -3;
                  } else {
                     this.ensureLocalNameIsMutable();
                     this.localName_.addAll(var1.localName_);
                  }
               }

               this.setUnknownFields(this.getUnknownFields().concat(var1.unknownFields));
               return this;
            }
         }

         public JvmProtoBuf.StringTableTypes.Builder mergeFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws IOException {
            Object var3 = null;

            label75: {
               try {
                  var14 = JvmProtoBuf.StringTableTypes.PARSER.parsePartialFrom(var1, var2);
                  break label75;
               } catch (InvalidProtocolBufferException var11) {
                  var13 = var11;
                  var15 = (JvmProtoBuf.StringTableTypes)var11.getUnfinishedMessage();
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

      public static final class Record extends GeneratedMessageLite implements JvmProtoBuf$StringTableTypes$RecordOrBuilder {
         public static Parser<JvmProtoBuf.StringTableTypes.Record> PARSER = new AbstractParser<JvmProtoBuf.StringTableTypes.Record>() {
            public JvmProtoBuf.StringTableTypes.Record parsePartialFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws InvalidProtocolBufferException {
               return new JvmProtoBuf.StringTableTypes.Record(var1, var2);
            }
         };
         private static final JvmProtoBuf.StringTableTypes.Record defaultInstance;
         private int bitField0_;
         private byte memoizedIsInitialized;
         private int memoizedSerializedSize;
         private JvmProtoBuf.StringTableTypes.Record.Operation operation_;
         private int predefinedIndex_;
         private int range_;
         private int replaceCharMemoizedSerializedSize;
         private List<Integer> replaceChar_;
         private Object string_;
         private int substringIndexMemoizedSerializedSize = -1;
         private List<Integer> substringIndex_;
         private final ByteString unknownFields;

         static {
            JvmProtoBuf.StringTableTypes.Record var0 = new JvmProtoBuf.StringTableTypes.Record(true);
            defaultInstance = var0;
            var0.initFields();
         }

         private Record(CodedInputStream param1, ExtensionRegistryLite param2) throws InvalidProtocolBufferException {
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
            // 006: putfield kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$StringTableTypes$Record.substringIndexMemoizedSerializedSize I
            // 009: aload 0
            // 00a: bipush -1
            // 00b: putfield kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$StringTableTypes$Record.replaceCharMemoizedSerializedSize I
            // 00e: aload 0
            // 00f: bipush -1
            // 010: putfield kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$StringTableTypes$Record.memoizedIsInitialized B
            // 013: aload 0
            // 014: bipush -1
            // 015: putfield kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$StringTableTypes$Record.memoizedSerializedSize I
            // 018: aload 0
            // 019: invokespecial kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$StringTableTypes$Record.initFields ()V
            // 01c: invokestatic kotlin/reflect/jvm/internal/impl/protobuf/ByteString.newOutput ()Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString$Output;
            // 01f: astore 10
            // 021: aload 10
            // 023: bipush 1
            // 024: invokestatic kotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream.newInstance (Ljava/io/OutputStream;I)Lkotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream;
            // 027: astore 11
            // 029: bipush 0
            // 02a: istore 8
            // 02c: bipush 0
            // 02d: istore 3
            // 02e: iload 8
            // 030: ifne 424
            // 033: iload 3
            // 034: istore 4
            // 036: iload 3
            // 037: istore 6
            // 039: iload 3
            // 03a: istore 5
            // 03c: aload 1
            // 03d: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readTag ()I
            // 040: istore 9
            // 042: iload 9
            // 044: ifeq 3a3
            // 047: iload 9
            // 049: bipush 8
            // 04b: if_icmpeq 37c
            // 04e: iload 9
            // 050: bipush 16
            // 052: if_icmpeq 355
            // 055: iload 9
            // 057: bipush 24
            // 059: if_icmpeq 2e8
            // 05c: iload 9
            // 05e: bipush 32
            // 060: if_icmpeq 288
            // 063: iload 9
            // 065: bipush 34
            // 067: if_icmpeq 1da
            // 06a: iload 9
            // 06c: bipush 40
            // 06e: if_icmpeq 17a
            // 071: iload 9
            // 073: bipush 42
            // 075: if_icmpeq 0cc
            // 078: iload 9
            // 07a: bipush 50
            // 07c: if_icmpeq 098
            // 07f: iload 3
            // 080: istore 4
            // 082: iload 3
            // 083: istore 6
            // 085: iload 3
            // 086: istore 5
            // 088: aload 0
            // 089: aload 1
            // 08a: aload 11
            // 08c: aload 2
            // 08d: iload 9
            // 08f: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$StringTableTypes$Record.parseUnknownField (Lkotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream;Lkotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream;Lkotlin/reflect/jvm/internal/impl/protobuf/ExtensionRegistryLite;I)Z
            // 092: ifne 02e
            // 095: goto 3a3
            // 098: iload 3
            // 099: istore 4
            // 09b: iload 3
            // 09c: istore 6
            // 09e: iload 3
            // 09f: istore 5
            // 0a1: aload 1
            // 0a2: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readBytes ()Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
            // 0a5: astore 12
            // 0a7: iload 3
            // 0a8: istore 4
            // 0aa: iload 3
            // 0ab: istore 6
            // 0ad: iload 3
            // 0ae: istore 5
            // 0b0: aload 0
            // 0b1: aload 0
            // 0b2: getfield kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$StringTableTypes$Record.bitField0_ I
            // 0b5: bipush 4
            // 0b6: ior
            // 0b7: putfield kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$StringTableTypes$Record.bitField0_ I
            // 0ba: iload 3
            // 0bb: istore 4
            // 0bd: iload 3
            // 0be: istore 6
            // 0c0: iload 3
            // 0c1: istore 5
            // 0c3: aload 0
            // 0c4: aload 12
            // 0c6: putfield kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$StringTableTypes$Record.string_ Ljava/lang/Object;
            // 0c9: goto 02e
            // 0cc: iload 3
            // 0cd: istore 4
            // 0cf: iload 3
            // 0d0: istore 6
            // 0d2: iload 3
            // 0d3: istore 5
            // 0d5: aload 1
            // 0d6: aload 1
            // 0d7: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readRawVarint32 ()I
            // 0da: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.pushLimit (I)I
            // 0dd: istore 9
            // 0df: iload 3
            // 0e0: istore 7
            // 0e2: iload 3
            // 0e3: bipush 32
            // 0e5: iand
            // 0e6: bipush 32
            // 0e8: if_icmpeq 12f
            // 0eb: iload 3
            // 0ec: istore 7
            // 0ee: iload 3
            // 0ef: istore 4
            // 0f1: iload 3
            // 0f2: istore 6
            // 0f4: iload 3
            // 0f5: istore 5
            // 0f7: aload 1
            // 0f8: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.getBytesUntilLimit ()I
            // 0fb: ifle 12f
            // 0fe: iload 3
            // 0ff: istore 4
            // 101: iload 3
            // 102: istore 6
            // 104: iload 3
            // 105: istore 5
            // 107: new java/util/ArrayList
            // 10a: astore 12
            // 10c: iload 3
            // 10d: istore 4
            // 10f: iload 3
            // 110: istore 6
            // 112: iload 3
            // 113: istore 5
            // 115: aload 12
            // 117: invokespecial java/util/ArrayList.<init> ()V
            // 11a: iload 3
            // 11b: istore 4
            // 11d: iload 3
            // 11e: istore 6
            // 120: iload 3
            // 121: istore 5
            // 123: aload 0
            // 124: aload 12
            // 126: putfield kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$StringTableTypes$Record.replaceChar_ Ljava/util/List;
            // 129: iload 3
            // 12a: bipush 32
            // 12c: ior
            // 12d: istore 7
            // 12f: iload 7
            // 131: istore 4
            // 133: iload 7
            // 135: istore 6
            // 137: iload 7
            // 139: istore 5
            // 13b: aload 1
            // 13c: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.getBytesUntilLimit ()I
            // 13f: ifle 162
            // 142: iload 7
            // 144: istore 4
            // 146: iload 7
            // 148: istore 6
            // 14a: iload 7
            // 14c: istore 5
            // 14e: aload 0
            // 14f: getfield kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$StringTableTypes$Record.replaceChar_ Ljava/util/List;
            // 152: aload 1
            // 153: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readInt32 ()I
            // 156: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
            // 159: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
            // 15e: pop
            // 15f: goto 12f
            // 162: iload 7
            // 164: istore 4
            // 166: iload 7
            // 168: istore 6
            // 16a: iload 7
            // 16c: istore 5
            // 16e: aload 1
            // 16f: iload 9
            // 171: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.popLimit (I)V
            // 174: iload 7
            // 176: istore 3
            // 177: goto 02e
            // 17a: iload 3
            // 17b: istore 7
            // 17d: iload 3
            // 17e: bipush 32
            // 180: iand
            // 181: bipush 32
            // 183: if_icmpeq 1b7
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
            // 1ae: putfield kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$StringTableTypes$Record.replaceChar_ Ljava/util/List;
            // 1b1: iload 3
            // 1b2: bipush 32
            // 1b4: ior
            // 1b5: istore 7
            // 1b7: iload 7
            // 1b9: istore 4
            // 1bb: iload 7
            // 1bd: istore 6
            // 1bf: iload 7
            // 1c1: istore 5
            // 1c3: aload 0
            // 1c4: getfield kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$StringTableTypes$Record.replaceChar_ Ljava/util/List;
            // 1c7: aload 1
            // 1c8: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readInt32 ()I
            // 1cb: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
            // 1ce: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
            // 1d3: pop
            // 1d4: iload 7
            // 1d6: istore 3
            // 1d7: goto 02e
            // 1da: iload 3
            // 1db: istore 4
            // 1dd: iload 3
            // 1de: istore 6
            // 1e0: iload 3
            // 1e1: istore 5
            // 1e3: aload 1
            // 1e4: aload 1
            // 1e5: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readRawVarint32 ()I
            // 1e8: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.pushLimit (I)I
            // 1eb: istore 9
            // 1ed: iload 3
            // 1ee: istore 7
            // 1f0: iload 3
            // 1f1: bipush 16
            // 1f3: iand
            // 1f4: bipush 16
            // 1f6: if_icmpeq 23d
            // 1f9: iload 3
            // 1fa: istore 7
            // 1fc: iload 3
            // 1fd: istore 4
            // 1ff: iload 3
            // 200: istore 6
            // 202: iload 3
            // 203: istore 5
            // 205: aload 1
            // 206: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.getBytesUntilLimit ()I
            // 209: ifle 23d
            // 20c: iload 3
            // 20d: istore 4
            // 20f: iload 3
            // 210: istore 6
            // 212: iload 3
            // 213: istore 5
            // 215: new java/util/ArrayList
            // 218: astore 12
            // 21a: iload 3
            // 21b: istore 4
            // 21d: iload 3
            // 21e: istore 6
            // 220: iload 3
            // 221: istore 5
            // 223: aload 12
            // 225: invokespecial java/util/ArrayList.<init> ()V
            // 228: iload 3
            // 229: istore 4
            // 22b: iload 3
            // 22c: istore 6
            // 22e: iload 3
            // 22f: istore 5
            // 231: aload 0
            // 232: aload 12
            // 234: putfield kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$StringTableTypes$Record.substringIndex_ Ljava/util/List;
            // 237: iload 3
            // 238: bipush 16
            // 23a: ior
            // 23b: istore 7
            // 23d: iload 7
            // 23f: istore 4
            // 241: iload 7
            // 243: istore 6
            // 245: iload 7
            // 247: istore 5
            // 249: aload 1
            // 24a: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.getBytesUntilLimit ()I
            // 24d: ifle 270
            // 250: iload 7
            // 252: istore 4
            // 254: iload 7
            // 256: istore 6
            // 258: iload 7
            // 25a: istore 5
            // 25c: aload 0
            // 25d: getfield kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$StringTableTypes$Record.substringIndex_ Ljava/util/List;
            // 260: aload 1
            // 261: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readInt32 ()I
            // 264: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
            // 267: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
            // 26c: pop
            // 26d: goto 23d
            // 270: iload 7
            // 272: istore 4
            // 274: iload 7
            // 276: istore 6
            // 278: iload 7
            // 27a: istore 5
            // 27c: aload 1
            // 27d: iload 9
            // 27f: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.popLimit (I)V
            // 282: iload 7
            // 284: istore 3
            // 285: goto 02e
            // 288: iload 3
            // 289: istore 7
            // 28b: iload 3
            // 28c: bipush 16
            // 28e: iand
            // 28f: bipush 16
            // 291: if_icmpeq 2c5
            // 294: iload 3
            // 295: istore 4
            // 297: iload 3
            // 298: istore 6
            // 29a: iload 3
            // 29b: istore 5
            // 29d: new java/util/ArrayList
            // 2a0: astore 12
            // 2a2: iload 3
            // 2a3: istore 4
            // 2a5: iload 3
            // 2a6: istore 6
            // 2a8: iload 3
            // 2a9: istore 5
            // 2ab: aload 12
            // 2ad: invokespecial java/util/ArrayList.<init> ()V
            // 2b0: iload 3
            // 2b1: istore 4
            // 2b3: iload 3
            // 2b4: istore 6
            // 2b6: iload 3
            // 2b7: istore 5
            // 2b9: aload 0
            // 2ba: aload 12
            // 2bc: putfield kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$StringTableTypes$Record.substringIndex_ Ljava/util/List;
            // 2bf: iload 3
            // 2c0: bipush 16
            // 2c2: ior
            // 2c3: istore 7
            // 2c5: iload 7
            // 2c7: istore 4
            // 2c9: iload 7
            // 2cb: istore 6
            // 2cd: iload 7
            // 2cf: istore 5
            // 2d1: aload 0
            // 2d2: getfield kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$StringTableTypes$Record.substringIndex_ Ljava/util/List;
            // 2d5: aload 1
            // 2d6: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readInt32 ()I
            // 2d9: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
            // 2dc: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
            // 2e1: pop
            // 2e2: iload 7
            // 2e4: istore 3
            // 2e5: goto 02e
            // 2e8: iload 3
            // 2e9: istore 4
            // 2eb: iload 3
            // 2ec: istore 6
            // 2ee: iload 3
            // 2ef: istore 5
            // 2f1: aload 1
            // 2f2: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readEnum ()I
            // 2f5: istore 7
            // 2f7: iload 3
            // 2f8: istore 4
            // 2fa: iload 3
            // 2fb: istore 6
            // 2fd: iload 3
            // 2fe: istore 5
            // 300: iload 7
            // 302: invokestatic kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$StringTableTypes$Record$Operation.valueOf (I)Lkotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$StringTableTypes$Record$Operation;
            // 305: astore 12
            // 307: aload 12
            // 309: ifnonnull 32f
            // 30c: iload 3
            // 30d: istore 4
            // 30f: iload 3
            // 310: istore 6
            // 312: iload 3
            // 313: istore 5
            // 315: aload 11
            // 317: iload 9
            // 319: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream.writeRawVarint32 (I)V
            // 31c: iload 3
            // 31d: istore 4
            // 31f: iload 3
            // 320: istore 6
            // 322: iload 3
            // 323: istore 5
            // 325: aload 11
            // 327: iload 7
            // 329: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream.writeRawVarint32 (I)V
            // 32c: goto 02e
            // 32f: iload 3
            // 330: istore 4
            // 332: iload 3
            // 333: istore 6
            // 335: iload 3
            // 336: istore 5
            // 338: aload 0
            // 339: aload 0
            // 33a: getfield kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$StringTableTypes$Record.bitField0_ I
            // 33d: bipush 8
            // 33f: ior
            // 340: putfield kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$StringTableTypes$Record.bitField0_ I
            // 343: iload 3
            // 344: istore 4
            // 346: iload 3
            // 347: istore 6
            // 349: iload 3
            // 34a: istore 5
            // 34c: aload 0
            // 34d: aload 12
            // 34f: putfield kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$StringTableTypes$Record.operation_ Lkotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$StringTableTypes$Record$Operation;
            // 352: goto 02e
            // 355: iload 3
            // 356: istore 4
            // 358: iload 3
            // 359: istore 6
            // 35b: iload 3
            // 35c: istore 5
            // 35e: aload 0
            // 35f: aload 0
            // 360: getfield kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$StringTableTypes$Record.bitField0_ I
            // 363: bipush 2
            // 364: ior
            // 365: putfield kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$StringTableTypes$Record.bitField0_ I
            // 368: iload 3
            // 369: istore 4
            // 36b: iload 3
            // 36c: istore 6
            // 36e: iload 3
            // 36f: istore 5
            // 371: aload 0
            // 372: aload 1
            // 373: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readInt32 ()I
            // 376: putfield kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$StringTableTypes$Record.predefinedIndex_ I
            // 379: goto 02e
            // 37c: iload 3
            // 37d: istore 4
            // 37f: iload 3
            // 380: istore 6
            // 382: iload 3
            // 383: istore 5
            // 385: aload 0
            // 386: aload 0
            // 387: getfield kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$StringTableTypes$Record.bitField0_ I
            // 38a: bipush 1
            // 38b: ior
            // 38c: putfield kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$StringTableTypes$Record.bitField0_ I
            // 38f: iload 3
            // 390: istore 4
            // 392: iload 3
            // 393: istore 6
            // 395: iload 3
            // 396: istore 5
            // 398: aload 0
            // 399: aload 1
            // 39a: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedInputStream.readInt32 ()I
            // 39d: putfield kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$StringTableTypes$Record.range_ I
            // 3a0: goto 02e
            // 3a3: bipush 1
            // 3a4: istore 8
            // 3a6: goto 02e
            // 3a9: astore 1
            // 3aa: goto 3d7
            // 3ad: astore 2
            // 3ae: iload 6
            // 3b0: istore 4
            // 3b2: new kotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException
            // 3b5: astore 1
            // 3b6: iload 6
            // 3b8: istore 4
            // 3ba: aload 1
            // 3bb: aload 2
            // 3bc: invokevirtual java/io/IOException.getMessage ()Ljava/lang/String;
            // 3bf: invokespecial kotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException.<init> (Ljava/lang/String;)V
            // 3c2: iload 6
            // 3c4: istore 4
            // 3c6: aload 1
            // 3c7: aload 0
            // 3c8: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException.setUnfinishedMessage (Lkotlin/reflect/jvm/internal/impl/protobuf/MessageLite;)Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;
            // 3cb: athrow
            // 3cc: astore 1
            // 3cd: iload 5
            // 3cf: istore 4
            // 3d1: aload 1
            // 3d2: aload 0
            // 3d3: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException.setUnfinishedMessage (Lkotlin/reflect/jvm/internal/impl/protobuf/MessageLite;)Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;
            // 3d6: athrow
            // 3d7: iload 4
            // 3d9: bipush 16
            // 3db: iand
            // 3dc: bipush 16
            // 3de: if_icmpne 3ec
            // 3e1: aload 0
            // 3e2: aload 0
            // 3e3: getfield kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$StringTableTypes$Record.substringIndex_ Ljava/util/List;
            // 3e6: invokestatic java/util/Collections.unmodifiableList (Ljava/util/List;)Ljava/util/List;
            // 3e9: putfield kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$StringTableTypes$Record.substringIndex_ Ljava/util/List;
            // 3ec: iload 4
            // 3ee: bipush 32
            // 3f0: iand
            // 3f1: bipush 32
            // 3f3: if_icmpne 401
            // 3f6: aload 0
            // 3f7: aload 0
            // 3f8: getfield kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$StringTableTypes$Record.replaceChar_ Ljava/util/List;
            // 3fb: invokestatic java/util/Collections.unmodifiableList (Ljava/util/List;)Ljava/util/List;
            // 3fe: putfield kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$StringTableTypes$Record.replaceChar_ Ljava/util/List;
            // 401: aload 11
            // 403: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream.flush ()V
            // 406: aload 0
            // 407: aload 10
            // 409: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/ByteString$Output.toByteString ()Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
            // 40c: putfield kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$StringTableTypes$Record.unknownFields Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
            // 40f: goto 41e
            // 412: astore 1
            // 413: aload 0
            // 414: aload 10
            // 416: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/ByteString$Output.toByteString ()Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
            // 419: putfield kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$StringTableTypes$Record.unknownFields Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
            // 41c: aload 1
            // 41d: athrow
            // 41e: aload 0
            // 41f: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$StringTableTypes$Record.makeExtensionsImmutable ()V
            // 422: aload 1
            // 423: athrow
            // 424: iload 3
            // 425: bipush 16
            // 427: iand
            // 428: bipush 16
            // 42a: if_icmpne 438
            // 42d: aload 0
            // 42e: aload 0
            // 42f: getfield kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$StringTableTypes$Record.substringIndex_ Ljava/util/List;
            // 432: invokestatic java/util/Collections.unmodifiableList (Ljava/util/List;)Ljava/util/List;
            // 435: putfield kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$StringTableTypes$Record.substringIndex_ Ljava/util/List;
            // 438: iload 3
            // 439: bipush 32
            // 43b: iand
            // 43c: bipush 32
            // 43e: if_icmpne 44c
            // 441: aload 0
            // 442: aload 0
            // 443: getfield kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$StringTableTypes$Record.replaceChar_ Ljava/util/List;
            // 446: invokestatic java/util/Collections.unmodifiableList (Ljava/util/List;)Ljava/util/List;
            // 449: putfield kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$StringTableTypes$Record.replaceChar_ Ljava/util/List;
            // 44c: aload 11
            // 44e: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream.flush ()V
            // 451: aload 0
            // 452: aload 10
            // 454: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/ByteString$Output.toByteString ()Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
            // 457: putfield kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$StringTableTypes$Record.unknownFields Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
            // 45a: goto 469
            // 45d: astore 1
            // 45e: aload 0
            // 45f: aload 10
            // 461: invokevirtual kotlin/reflect/jvm/internal/impl/protobuf/ByteString$Output.toByteString ()Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
            // 464: putfield kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$StringTableTypes$Record.unknownFields Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
            // 467: aload 1
            // 468: athrow
            // 469: aload 0
            // 46a: invokevirtual kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$StringTableTypes$Record.makeExtensionsImmutable ()V
            // 46d: return
            // 46e: astore 2
            // 46f: goto 406
            // 472: astore 1
            // 473: goto 451
         }

         private Record(GeneratedMessageLite.Builder var1) {
            super(var1);
            this.replaceCharMemoizedSerializedSize = -1;
            this.memoizedIsInitialized = -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = var1.getUnknownFields();
         }

         private Record(boolean var1) {
            this.replaceCharMemoizedSerializedSize = -1;
            this.memoizedIsInitialized = -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = ByteString.EMPTY;
         }

         public static JvmProtoBuf.StringTableTypes.Record getDefaultInstance() {
            return defaultInstance;
         }

         private void initFields() {
            this.range_ = 1;
            this.predefinedIndex_ = 0;
            this.string_ = "";
            this.operation_ = JvmProtoBuf.StringTableTypes.Record.Operation.NONE;
            this.substringIndex_ = Collections.emptyList();
            this.replaceChar_ = Collections.emptyList();
         }

         public static JvmProtoBuf.StringTableTypes.Record.Builder newBuilder() {
            return JvmProtoBuf.StringTableTypes.Record.Builder.create();
         }

         public static JvmProtoBuf.StringTableTypes.Record.Builder newBuilder(JvmProtoBuf.StringTableTypes.Record var0) {
            return newBuilder().mergeFrom(var0);
         }

         public JvmProtoBuf.StringTableTypes.Record getDefaultInstanceForType() {
            return defaultInstance;
         }

         public JvmProtoBuf.StringTableTypes.Record.Operation getOperation() {
            return this.operation_;
         }

         @Override
         public Parser<JvmProtoBuf.StringTableTypes.Record> getParserForType() {
            return PARSER;
         }

         public int getPredefinedIndex() {
            return this.predefinedIndex_;
         }

         public int getRange() {
            return this.range_;
         }

         public int getReplaceCharCount() {
            return this.replaceChar_.size();
         }

         public List<Integer> getReplaceCharList() {
            return this.replaceChar_;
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
                  var2 = CodedOutputStream.computeInt32Size(1, this.range_) + 0;
               } else {
                  var2 = 0;
               }

               var1 = var2;
               if ((this.bitField0_ & 2) == 2) {
                  var1 = var2 + CodedOutputStream.computeInt32Size(2, this.predefinedIndex_);
               }

               var2 = var1;
               if ((this.bitField0_ & 8) == 8) {
                  var2 = var1 + CodedOutputStream.computeEnumSize(3, this.operation_.getNumber());
               }

               var1 = 0;

               int var3;
               for (var3 = 0; var1 < this.substringIndex_.size(); var1++) {
                  var3 += CodedOutputStream.computeInt32SizeNoTag(this.substringIndex_.get(var1));
               }

               var2 += var3;
               var1 = var2;
               if (!this.getSubstringIndexList().isEmpty()) {
                  var1 = var2 + 1 + CodedOutputStream.computeInt32SizeNoTag(var3);
               }

               this.substringIndexMemoizedSerializedSize = var3;
               var2 = 0;

               for (int var15 = var4; var15 < this.replaceChar_.size(); var15++) {
                  var2 += CodedOutputStream.computeInt32SizeNoTag(this.replaceChar_.get(var15));
               }

               var3 = var1 + var2;
               var1 = var3;
               if (!this.getReplaceCharList().isEmpty()) {
                  var1 = var3 + 1 + CodedOutputStream.computeInt32SizeNoTag(var2);
               }

               this.replaceCharMemoizedSerializedSize = var2;
               var2 = var1;
               if ((this.bitField0_ & 4) == 4) {
                  var2 = var1 + CodedOutputStream.computeBytesSize(6, this.getStringBytes());
               }

               var1 = var2 + this.unknownFields.size();
               this.memoizedSerializedSize = var1;
               return var1;
            }
         }

         public String getString() {
            ByteString var1 = (ByteString)this.string_;
            if (var1 instanceof String) {
               return (String)var1;
            } else {
               var1 = var1;
               String var2 = var1.toStringUtf8();
               if (var1.isValidUtf8()) {
                  this.string_ = var2;
               }

               return var2;
            }
         }

         public ByteString getStringBytes() {
            ByteString var1 = (ByteString)this.string_;
            if (var1 instanceof String) {
               var1 = ByteString.copyFromUtf8((String)var1);
               this.string_ = var1;
               return var1;
            } else {
               return var1;
            }
         }

         public int getSubstringIndexCount() {
            return this.substringIndex_.size();
         }

         public List<Integer> getSubstringIndexList() {
            return this.substringIndex_;
         }

         public boolean hasOperation() {
            boolean var1;
            if ((this.bitField0_ & 8) == 8) {
               var1 = true;
            } else {
               var1 = false;
            }

            return var1;
         }

         public boolean hasPredefinedIndex() {
            boolean var1;
            if ((this.bitField0_ & 2) == 2) {
               var1 = true;
            } else {
               var1 = false;
            }

            return var1;
         }

         public boolean hasRange() {
            int var1 = this.bitField0_;
            boolean var2 = true;
            if ((var1 & 1) != 1) {
               var2 = false;
            }

            return var2;
         }

         public boolean hasString() {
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
               this.memoizedIsInitialized = 1;
               return true;
            }
         }

         public JvmProtoBuf.StringTableTypes.Record.Builder newBuilderForType() {
            return newBuilder();
         }

         public JvmProtoBuf.StringTableTypes.Record.Builder toBuilder() {
            return newBuilder(this);
         }

         @Override
         public void writeTo(CodedOutputStream var1) throws IOException {
            this.getSerializedSize();
            if ((this.bitField0_ & 1) == 1) {
               var1.writeInt32(1, this.range_);
            }

            if ((this.bitField0_ & 2) == 2) {
               var1.writeInt32(2, this.predefinedIndex_);
            }

            if ((this.bitField0_ & 8) == 8) {
               var1.writeEnum(3, this.operation_.getNumber());
            }

            if (this.getSubstringIndexList().size() > 0) {
               var1.writeRawVarint32(34);
               var1.writeRawVarint32(this.substringIndexMemoizedSerializedSize);
            }

            byte var3 = 0;

            for (int var2 = 0; var2 < this.substringIndex_.size(); var2++) {
               var1.writeInt32NoTag(this.substringIndex_.get(var2));
            }

            int var4 = var3;
            if (this.getReplaceCharList().size() > 0) {
               var1.writeRawVarint32(42);
               var1.writeRawVarint32(this.replaceCharMemoizedSerializedSize);
               var4 = var3;
            }

            while (var4 < this.replaceChar_.size()) {
               var1.writeInt32NoTag(this.replaceChar_.get(var4));
               var4++;
            }

            if ((this.bitField0_ & 4) == 4) {
               var1.writeBytes(6, this.getStringBytes());
            }

            var1.writeRawBytes(this.unknownFields);
         }

         public static final class Builder
            extends GeneratedMessageLite.Builder<JvmProtoBuf.StringTableTypes.Record, JvmProtoBuf.StringTableTypes.Record.Builder>
            implements JvmProtoBuf$StringTableTypes$RecordOrBuilder {
            private int bitField0_;
            private JvmProtoBuf.StringTableTypes.Record.Operation operation_;
            private int predefinedIndex_;
            private int range_ = 1;
            private List<Integer> replaceChar_;
            private Object string_ = "";
            private List<Integer> substringIndex_;

            private Builder() {
               this.operation_ = JvmProtoBuf.StringTableTypes.Record.Operation.NONE;
               this.substringIndex_ = Collections.emptyList();
               this.replaceChar_ = Collections.emptyList();
               this.maybeForceBuilderInitialization();
            }

            private static JvmProtoBuf.StringTableTypes.Record.Builder create() {
               return new JvmProtoBuf.StringTableTypes.Record.Builder();
            }

            private void ensureReplaceCharIsMutable() {
               if ((this.bitField0_ & 32) != 32) {
                  this.replaceChar_ = new ArrayList<>(this.replaceChar_);
                  this.bitField0_ |= 32;
               }
            }

            private void ensureSubstringIndexIsMutable() {
               if ((this.bitField0_ & 16) != 16) {
                  this.substringIndex_ = new ArrayList<>(this.substringIndex_);
                  this.bitField0_ |= 16;
               }
            }

            private void maybeForceBuilderInitialization() {
            }

            public JvmProtoBuf.StringTableTypes.Record build() {
               JvmProtoBuf.StringTableTypes.Record var1 = this.buildPartial();
               if (var1.isInitialized()) {
                  return var1;
               } else {
                  throw newUninitializedMessageException(var1);
               }
            }

            public JvmProtoBuf.StringTableTypes.Record buildPartial() {
               JvmProtoBuf.StringTableTypes.Record var4 = new JvmProtoBuf.StringTableTypes.Record(this);
               int var3 = this.bitField0_;
               int var1 = 1;
               if ((var3 & 1) != 1) {
                  var1 = 0;
               }

               var4.range_ = this.range_;
               int var2 = var1;
               if ((var3 & 2) == 2) {
                  var2 = var1 | 2;
               }

               var4.predefinedIndex_ = this.predefinedIndex_;
               var1 = var2;
               if ((var3 & 4) == 4) {
                  var1 = var2 | 4;
               }

               var4.string_ = this.string_;
               var2 = var1;
               if ((var3 & 8) == 8) {
                  var2 = var1 | 8;
               }

               var4.operation_ = this.operation_;
               if ((this.bitField0_ & 16) == 16) {
                  this.substringIndex_ = Collections.unmodifiableList(this.substringIndex_);
                  this.bitField0_ &= -17;
               }

               var4.substringIndex_ = this.substringIndex_;
               if ((this.bitField0_ & 32) == 32) {
                  this.replaceChar_ = Collections.unmodifiableList(this.replaceChar_);
                  this.bitField0_ &= -33;
               }

               var4.replaceChar_ = this.replaceChar_;
               var4.bitField0_ = var2;
               return var4;
            }

            public JvmProtoBuf.StringTableTypes.Record.Builder clone() {
               return create().mergeFrom(this.buildPartial());
            }

            public JvmProtoBuf.StringTableTypes.Record getDefaultInstanceForType() {
               return JvmProtoBuf.StringTableTypes.Record.getDefaultInstance();
            }

            @Override
            public final boolean isInitialized() {
               return true;
            }

            public JvmProtoBuf.StringTableTypes.Record.Builder mergeFrom(JvmProtoBuf.StringTableTypes.Record var1) {
               if (var1 == JvmProtoBuf.StringTableTypes.Record.getDefaultInstance()) {
                  return this;
               } else {
                  if (var1.hasRange()) {
                     this.setRange(var1.getRange());
                  }

                  if (var1.hasPredefinedIndex()) {
                     this.setPredefinedIndex(var1.getPredefinedIndex());
                  }

                  if (var1.hasString()) {
                     this.bitField0_ |= 4;
                     this.string_ = var1.string_;
                  }

                  if (var1.hasOperation()) {
                     this.setOperation(var1.getOperation());
                  }

                  if (!var1.substringIndex_.isEmpty()) {
                     if (this.substringIndex_.isEmpty()) {
                        this.substringIndex_ = var1.substringIndex_;
                        this.bitField0_ &= -17;
                     } else {
                        this.ensureSubstringIndexIsMutable();
                        this.substringIndex_.addAll(var1.substringIndex_);
                     }
                  }

                  if (!var1.replaceChar_.isEmpty()) {
                     if (this.replaceChar_.isEmpty()) {
                        this.replaceChar_ = var1.replaceChar_;
                        this.bitField0_ &= -33;
                     } else {
                        this.ensureReplaceCharIsMutable();
                        this.replaceChar_.addAll(var1.replaceChar_);
                     }
                  }

                  this.setUnknownFields(this.getUnknownFields().concat(var1.unknownFields));
                  return this;
               }
            }

            public JvmProtoBuf.StringTableTypes.Record.Builder mergeFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws IOException {
               Object var3 = null;

               label75: {
                  try {
                     var14 = JvmProtoBuf.StringTableTypes.Record.PARSER.parsePartialFrom(var1, var2);
                     break label75;
                  } catch (InvalidProtocolBufferException var11) {
                     var13 = var11;
                     var15 = (JvmProtoBuf.StringTableTypes.Record)var11.getUnfinishedMessage();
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

            public JvmProtoBuf.StringTableTypes.Record.Builder setOperation(JvmProtoBuf.StringTableTypes.Record.Operation var1) {
               Objects.requireNonNull(var1);
               this.bitField0_ |= 8;
               this.operation_ = var1;
               return this;
            }

            public JvmProtoBuf.StringTableTypes.Record.Builder setPredefinedIndex(int var1) {
               this.bitField0_ |= 2;
               this.predefinedIndex_ = var1;
               return this;
            }

            public JvmProtoBuf.StringTableTypes.Record.Builder setRange(int var1) {
               this.bitField0_ |= 1;
               this.range_ = var1;
               return this;
            }
         }

         public static enum Operation implements Internal.EnumLite {
            DESC_TO_CLASS_ID,
            INTERNAL_TO_CLASS_ID,
            NONE;

            private static final JvmProtoBuf.StringTableTypes.Record.Operation[] $VALUES;
            private static Internal.EnumLiteMap<JvmProtoBuf.StringTableTypes.Record.Operation> internalValueMap = new Internal.EnumLiteMap<JvmProtoBuf.StringTableTypes.Record.Operation>() {
               public JvmProtoBuf.StringTableTypes.Record.Operation findValueByNumber(int var1) {
                  return JvmProtoBuf.StringTableTypes.Record.Operation.valueOf(var1);
               }
            };
            private final int value;

            // $VF: Failed to inline enum fields
            // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
            static {
               JvmProtoBuf.StringTableTypes.Record.Operation var2 = new JvmProtoBuf.StringTableTypes.Record.Operation(0, 0);
               NONE = var2;
               JvmProtoBuf.StringTableTypes.Record.Operation var0 = new JvmProtoBuf.StringTableTypes.Record.Operation(1, 1);
               INTERNAL_TO_CLASS_ID = var0;
               JvmProtoBuf.StringTableTypes.Record.Operation var1 = new JvmProtoBuf.StringTableTypes.Record.Operation(2, 2);
               DESC_TO_CLASS_ID = var1;
               $VALUES = new JvmProtoBuf.StringTableTypes.Record.Operation[]{var2, var0, var1};
            }

            private Operation(int var3, int var4) {
               this.value = var4;
            }

            public static JvmProtoBuf.StringTableTypes.Record.Operation valueOf(int var0) {
               if (var0 != 0) {
                  if (var0 != 1) {
                     return var0 != 2 ? null : DESC_TO_CLASS_ID;
                  } else {
                     return INTERNAL_TO_CLASS_ID;
                  }
               } else {
                  return NONE;
               }
            }

            @Override
            public final int getNumber() {
               return this.value;
            }
         }
      }
   }
}
