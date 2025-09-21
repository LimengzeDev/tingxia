package kotlin.reflect.jvm.internal.impl.protobuf;

import java.io.IOException;
import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map.Entry;

public abstract class GeneratedMessageLite extends AbstractMessageLite implements Serializable {
   protected GeneratedMessageLite() {
   }

   protected GeneratedMessageLite(GeneratedMessageLite.Builder var1) {
   }

   static Method getMethodOrDie(Class var0, String var1, Class... var2) {
      try {
         return var0.getMethod(var1, var2);
      } catch (NoSuchMethodException var4) {
         String var5 = String.valueOf(String.valueOf(var0.getName()));
         String var3 = String.valueOf(String.valueOf(var1));
         StringBuilder var6 = new StringBuilder(var5.length() + 45 + var3.length());
         var6.append("Generated message class \"");
         var6.append(var5);
         var6.append("\" missing method \"");
         var6.append(var3);
         var6.append("\".");
         throw new RuntimeException(var6.toString(), var4);
      }
   }

   static Object invokeOrDie(Method var0, Object var1, Object... var2) {
      try {
         return var0.invoke(var1, var2);
      } catch (IllegalAccessException var3) {
         throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", var3);
      } catch (InvocationTargetException var4) {
         Throwable var5 = var4.getCause();
         if (!(var5 instanceof RuntimeException)) {
            if (var5 instanceof Error) {
               throw (Error)var5;
            } else {
               throw new RuntimeException("Unexpected exception thrown by generated accessor method.", var5);
            }
         } else {
            throw (RuntimeException)var5;
         }
      }
   }

   public static <ContainingType extends MessageLite, Type> GeneratedMessageLite.GeneratedExtension<ContainingType, Type> newRepeatedGeneratedExtension(
      ContainingType var0, MessageLite var1, Internal.EnumLiteMap<?> var2, int var3, WireFormat.FieldType var4, boolean var5, Class var6
   ) {
      return new GeneratedMessageLite.GeneratedExtension<>(
         (ContainingType)var0, (Type)Collections.emptyList(), var1, new GeneratedMessageLite.ExtensionDescriptor(var2, var3, var4, true, var5), var6
      );
   }

   public static <ContainingType extends MessageLite, Type> GeneratedMessageLite.GeneratedExtension<ContainingType, Type> newSingularGeneratedExtension(
      ContainingType var0, Type var1, MessageLite var2, Internal.EnumLiteMap<?> var3, int var4, WireFormat.FieldType var5, Class var6
   ) {
      return new GeneratedMessageLite.GeneratedExtension<>(
         (ContainingType)var0, (Type)var1, var2, new GeneratedMessageLite.ExtensionDescriptor(var3, var4, var5, false, false), var6
      );
   }

   private static <MessageType extends MessageLite> boolean parseUnknownField(
      FieldSet<GeneratedMessageLite.ExtensionDescriptor> var0,
      MessageType var1,
      CodedInputStream var2,
      CodedOutputStream var3,
      ExtensionRegistryLite var4,
      int var5
   ) throws IOException {
      boolean var7;
      GeneratedMessageLite.GeneratedExtension var9;
      int var19;
      label80: {
         label79: {
            var19 = WireFormat.getTagWireType(var5);
            var9 = var4.findLiteExtensionByNumber(var1, WireFormat.getTagFieldNumber(var5));
            if (var9 != null) {
               if (var19 == FieldSet.getWireFormatForFieldType(var9.descriptor.getLiteType(), false)) {
                  var19 = (boolean)0;
                  break label79;
               }

               if (var9.descriptor.isRepeated
                  && var9.descriptor.type.isPackable()
                  && var19 == FieldSet.getWireFormatForFieldType(var9.descriptor.getLiteType(), true)) {
                  var7 = false;
                  var19 = 1;
                  break label80;
               }
            }

            var19 = (boolean)1;
         }

         boolean var8 = false;
         var7 = var19;
         var19 = var8;
      }

      if (var7) {
         return var2.skipField(var5, var3);
      } else {
         if (var19) {
            var5 = var2.pushLimit(var2.readRawVarint32());
            if (var9.descriptor.getLiteType() == WireFormat.FieldType.ENUM) {
               while (var2.getBytesUntilLimit() > 0) {
                  var19 = var2.readEnum();
                  Internal.EnumLite var12 = var9.descriptor.getEnumType().findValueByNumber(var19);
                  if (var12 == null) {
                     return true;
                  }

                  var0.addRepeatedField(var9.descriptor, var9.singularToFieldSetType(var12));
               }
            } else {
               while (var2.getBytesUntilLimit() > 0) {
                  Object var11 = FieldSet.readPrimitiveField(var2, var9.descriptor.getLiteType(), false);
                  var0.addRepeatedField(var9.descriptor, var11);
               }
            }

            var2.popLimit(var5);
         } else {
            var19 = <unrepresentable>.$SwitchMap$com$google$protobuf$WireFormat$JavaType[var9.descriptor.getLiteJavaType().ordinal()];
            Object var13;
            if (var19 != 1) {
               if (var19 != 2) {
                  var13 = FieldSet.readPrimitiveField(var2, var9.descriptor.getLiteType(), false);
               } else {
                  var19 = var2.readEnum();
                  var13 = var9.descriptor.getEnumType().findValueByNumber(var19);
                  if (var13 == null) {
                     var3.writeRawVarint32(var5);
                     var3.writeUInt32NoTag(var19);
                     return true;
                  }
               }
            } else {
               MessageLite.Builder var15 = null;
               var13 = var15;
               if (!var9.descriptor.isRepeated()) {
                  MessageLite var10 = (MessageLite)var0.getField(var9.descriptor);
                  var13 = var15;
                  if (var10 != null) {
                     var13 = var10.toBuilder();
                  }
               }

               var15 = (MessageLite.Builder)var13;
               if (var13 == null) {
                  var15 = var9.getMessageDefaultInstance().newBuilderForType();
               }

               if (var9.descriptor.getLiteType() == WireFormat.FieldType.GROUP) {
                  var2.readGroup(var9.getNumber(), var15, var4);
               } else {
                  var2.readMessage(var15, var4);
               }

               var13 = var15.build();
            }

            if (var9.descriptor.isRepeated()) {
               var0.addRepeatedField(var9.descriptor, var9.singularToFieldSetType(var13));
            } else {
               var0.setField(var9.descriptor, var9.singularToFieldSetType(var13));
            }
         }

         return true;
      }
   }

   @Override
   public Parser<? extends MessageLite> getParserForType() {
      throw new UnsupportedOperationException("This is supposed to be overridden by subclasses.");
   }

   protected void makeExtensionsImmutable() {
   }

   protected boolean parseUnknownField(CodedInputStream var1, CodedOutputStream var2, ExtensionRegistryLite var3, int var4) throws IOException {
      return var1.skipField(var4, var2);
   }

   public abstract static class Builder<MessageType extends GeneratedMessageLite, BuilderType extends GeneratedMessageLite.Builder>
      extends AbstractMessageLite.Builder<BuilderType> {
      private ByteString unknownFields = ByteString.EMPTY;

      protected Builder() {
      }

      public BuilderType clone() {
         throw new UnsupportedOperationException("This is supposed to be overridden by subclasses.");
      }

      public abstract MessageType getDefaultInstanceForType();

      public final ByteString getUnknownFields() {
         return this.unknownFields;
      }

      public abstract BuilderType mergeFrom(MessageType var1);

      public final BuilderType setUnknownFields(ByteString var1) {
         this.unknownFields = var1;
         return (BuilderType)this;
      }
   }

   public abstract static class ExtendableBuilder<MessageType extends GeneratedMessageLite.ExtendableMessage<MessageType>, BuilderType extends GeneratedMessageLite.ExtendableBuilder<MessageType, BuilderType>>
      extends GeneratedMessageLite.Builder<MessageType, BuilderType>
      implements GeneratedMessageLite.ExtendableMessageOrBuilder<MessageType> {
      private FieldSet<GeneratedMessageLite.ExtensionDescriptor> extensions = FieldSet.emptySet();
      private boolean extensionsIsMutable;

      protected ExtendableBuilder() {
      }

      private FieldSet<GeneratedMessageLite.ExtensionDescriptor> buildExtensions() {
         this.extensions.makeImmutable();
         this.extensionsIsMutable = false;
         return this.extensions;
      }

      private void ensureExtensionsIsMutable() {
         if (!this.extensionsIsMutable) {
            this.extensions = this.extensions.clone();
            this.extensionsIsMutable = true;
         }
      }

      public BuilderType clone() {
         throw new UnsupportedOperationException("This is supposed to be overridden by subclasses.");
      }

      protected boolean extensionsAreInitialized() {
         return this.extensions.isInitialized();
      }

      protected final void mergeExtensionFields(MessageType var1) {
         this.ensureExtensionsIsMutable();
         this.extensions.mergeFrom(var1.extensions);
      }
   }

   public abstract static class ExtendableMessage<MessageType extends GeneratedMessageLite.ExtendableMessage<MessageType>>
      extends GeneratedMessageLite
      implements GeneratedMessageLite.ExtendableMessageOrBuilder<MessageType> {
      private final FieldSet<GeneratedMessageLite.ExtensionDescriptor> extensions;

      protected ExtendableMessage() {
         this.extensions = FieldSet.newFieldSet();
      }

      protected ExtendableMessage(GeneratedMessageLite.ExtendableBuilder<MessageType, ?> var1) {
         this.extensions = var1.buildExtensions();
      }

      private void verifyExtensionContainingType(GeneratedMessageLite.GeneratedExtension<MessageType, ?> var1) {
         if (var1.getContainingTypeDefaultInstance() != this.getDefaultInstanceForType()) {
            throw new IllegalArgumentException(
               "This extension is for a different message type.  Please make sure that you are not suppressing any generics type warnings."
            );
         }
      }

      protected boolean extensionsAreInitialized() {
         return this.extensions.isInitialized();
      }

      protected int extensionsSerializedSize() {
         return this.extensions.getSerializedSize();
      }

      public final <Type> Type getExtension(GeneratedMessageLite.GeneratedExtension<MessageType, Type> var1) {
         this.verifyExtensionContainingType(var1);
         Object var2 = this.extensions.getField(var1.descriptor);
         return (Type)(var2 == null ? var1.defaultValue : var1.fromFieldSetType(var2));
      }

      public final <Type> Type getExtension(GeneratedMessageLite.GeneratedExtension<MessageType, List<Type>> var1, int var2) {
         this.verifyExtensionContainingType(var1);
         return (Type)var1.singularFromFieldSetType(this.extensions.getRepeatedField(var1.descriptor, var2));
      }

      public final <Type> int getExtensionCount(GeneratedMessageLite.GeneratedExtension<MessageType, List<Type>> var1) {
         this.verifyExtensionContainingType(var1);
         return this.extensions.getRepeatedFieldCount(var1.descriptor);
      }

      public final <Type> boolean hasExtension(GeneratedMessageLite.GeneratedExtension<MessageType, Type> var1) {
         this.verifyExtensionContainingType(var1);
         return this.extensions.hasField(var1.descriptor);
      }

      @Override
      protected void makeExtensionsImmutable() {
         this.extensions.makeImmutable();
      }

      protected GeneratedMessageLite.ExtendableMessage<MessageType>.ExtensionWriter newExtensionWriter() {
         return new GeneratedMessageLite.ExtendableMessage.ExtensionWriter(this, false);
      }

      @Override
      protected boolean parseUnknownField(CodedInputStream var1, CodedOutputStream var2, ExtensionRegistryLite var3, int var4) throws IOException {
         return GeneratedMessageLite.parseUnknownField(this.extensions, this.getDefaultInstanceForType(), var1, var2, var3, var4);
      }

      protected class ExtensionWriter {
         private final Iterator<Entry<GeneratedMessageLite.ExtensionDescriptor, Object>> iter;
         private final boolean messageSetWireFormat;
         private Entry<GeneratedMessageLite.ExtensionDescriptor, Object> next;
         final GeneratedMessageLite.ExtendableMessage this$0;

         private ExtensionWriter(GeneratedMessageLite.ExtendableMessage var1, boolean var2) {
            this.this$0 = var1;
            Iterator var3 = var1.extensions.iterator();
            this.iter = var3;
            if (var3.hasNext()) {
               this.next = (Entry<GeneratedMessageLite.ExtensionDescriptor, Object>)var3.next();
            }

            this.messageSetWireFormat = var2;
         }

         public void writeUntil(int var1, CodedOutputStream var2) throws IOException {
            while (true) {
               Entry var3 = this.next;
               if (var3 == null || ((GeneratedMessageLite.ExtensionDescriptor)var3.getKey()).getNumber() >= var1) {
                  return;
               }

               GeneratedMessageLite.ExtensionDescriptor var4 = this.next.getKey();
               if (this.messageSetWireFormat && var4.getLiteJavaType() == WireFormat.JavaType.MESSAGE && !var4.isRepeated()) {
                  var2.writeMessageSetExtension(var4.getNumber(), (MessageLite)this.next.getValue());
               } else {
                  FieldSet.writeField(var4, this.next.getValue(), var2);
               }

               if (this.iter.hasNext()) {
                  this.next = this.iter.next();
               } else {
                  this.next = null;
               }
            }
         }
      }
   }

   public interface ExtendableMessageOrBuilder<MessageType extends GeneratedMessageLite.ExtendableMessage> extends MessageLiteOrBuilder {
   }

   static final class ExtensionDescriptor implements FieldSet.FieldDescriptorLite<GeneratedMessageLite.ExtensionDescriptor> {
      final Internal.EnumLiteMap<?> enumTypeMap;
      final boolean isPacked;
      final boolean isRepeated;
      final int number;
      final WireFormat.FieldType type;

      ExtensionDescriptor(Internal.EnumLiteMap<?> var1, int var2, WireFormat.FieldType var3, boolean var4, boolean var5) {
         this.enumTypeMap = var1;
         this.number = var2;
         this.type = var3;
         this.isRepeated = var4;
         this.isPacked = var5;
      }

      public int compareTo(GeneratedMessageLite.ExtensionDescriptor var1) {
         return this.number - var1.number;
      }

      public Internal.EnumLiteMap<?> getEnumType() {
         return this.enumTypeMap;
      }

      @Override
      public WireFormat.JavaType getLiteJavaType() {
         return this.type.getJavaType();
      }

      @Override
      public WireFormat.FieldType getLiteType() {
         return this.type;
      }

      @Override
      public int getNumber() {
         return this.number;
      }

      @Override
      public MessageLite.Builder internalMergeFrom(MessageLite.Builder var1, MessageLite var2) {
         return ((GeneratedMessageLite.Builder)var1).mergeFrom((GeneratedMessageLite)var2);
      }

      @Override
      public boolean isPacked() {
         return this.isPacked;
      }

      @Override
      public boolean isRepeated() {
         return this.isRepeated;
      }
   }

   public static class GeneratedExtension<ContainingType extends MessageLite, Type> {
      final ContainingType containingTypeDefaultInstance;
      final Type defaultValue;
      final GeneratedMessageLite.ExtensionDescriptor descriptor;
      final Method enumValueOf;
      final MessageLite messageDefaultInstance;
      final Class singularType;

      GeneratedExtension(ContainingType var1, Type var2, MessageLite var3, GeneratedMessageLite.ExtensionDescriptor var4, Class var5) {
         if (var1 != null) {
            if (var4.getLiteType() == WireFormat.FieldType.MESSAGE && var3 == null) {
               throw new IllegalArgumentException("Null messageDefaultInstance");
            } else {
               this.containingTypeDefaultInstance = (ContainingType)var1;
               this.defaultValue = (Type)var2;
               this.messageDefaultInstance = var3;
               this.descriptor = var4;
               this.singularType = var5;
               if (Internal.EnumLite.class.isAssignableFrom(var5)) {
                  this.enumValueOf = GeneratedMessageLite.getMethodOrDie(var5, "valueOf", int.class);
               } else {
                  this.enumValueOf = null;
               }
            }
         } else {
            throw new IllegalArgumentException("Null containingTypeDefaultInstance");
         }
      }

      Object fromFieldSetType(Object var1) {
         if (!this.descriptor.isRepeated()) {
            return this.singularFromFieldSetType(var1);
         } else if (this.descriptor.getLiteJavaType() != WireFormat.JavaType.ENUM) {
            return var1;
         } else {
            ArrayList var2 = new ArrayList();
            var1 = ((List)var1).iterator();

            while (var1.hasNext()) {
               var2.add(this.singularFromFieldSetType(var1.next()));
            }

            return var2;
         }
      }

      public ContainingType getContainingTypeDefaultInstance() {
         return this.containingTypeDefaultInstance;
      }

      public MessageLite getMessageDefaultInstance() {
         return this.messageDefaultInstance;
      }

      public int getNumber() {
         return this.descriptor.getNumber();
      }

      Object singularFromFieldSetType(Object var1) {
         Object var2 = var1;
         if (this.descriptor.getLiteJavaType() == WireFormat.JavaType.ENUM) {
            var2 = GeneratedMessageLite.invokeOrDie(this.enumValueOf, null, (Integer)var1);
         }

         return var2;
      }

      Object singularToFieldSetType(Object var1) {
         Object var2 = var1;
         if (this.descriptor.getLiteJavaType() == WireFormat.JavaType.ENUM) {
            var2 = ((Internal.EnumLite)var1).getNumber();
         }

         return var2;
      }
   }
}
