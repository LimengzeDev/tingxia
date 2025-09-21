package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.NotFoundClasses;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.ProtoBufUtilKt;
import kotlin.reflect.jvm.internal.impl.protobuf.MessageLite;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue;
import kotlin.reflect.jvm.internal.impl.serialization.SerializerExtensionProtocol;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;

public final class AnnotationAndConstantLoaderImpl implements AnnotationAndConstantLoader<AnnotationDescriptor, ConstantValue<?>> {
   private final AnnotationDeserializer deserializer;
   private final SerializerExtensionProtocol protocol;

   public AnnotationAndConstantLoaderImpl(ModuleDescriptor var1, NotFoundClasses var2, SerializerExtensionProtocol var3) {
      Intrinsics.checkNotNullParameter(var1, "module");
      Intrinsics.checkNotNullParameter(var2, "notFoundClasses");
      Intrinsics.checkNotNullParameter(var3, "protocol");
      super();
      this.protocol = var3;
      this.deserializer = new AnnotationDeserializer(var1, var2);
   }

   @Override
   public List<AnnotationDescriptor> loadCallableAnnotations(ProtoContainer var1, MessageLite var2, AnnotatedCallableKind var3) {
      Intrinsics.checkNotNullParameter(var1, "container");
      Intrinsics.checkNotNullParameter(var2, "proto");
      Intrinsics.checkNotNullParameter(var3, "kind");
      List var6;
      if (var2 instanceof ProtoBuf.Constructor) {
         var6 = ((ProtoBuf.Constructor)var2).getExtension(this.protocol.getConstructorAnnotation());
      } else if (var2 instanceof ProtoBuf.Function) {
         var6 = ((ProtoBuf.Function)var2).getExtension(this.protocol.getFunctionAnnotation());
      } else {
         if (!(var2 instanceof ProtoBuf.Property)) {
            throw (Throwable)(new IllegalStateException(Intrinsics.stringPlus("Unknown message: ", var2).toString()));
         }

         int var4 = AnnotationAndConstantLoaderImpl.WhenMappings.$EnumSwitchMapping$0[var3.ordinal()];
         if (var4 != 1) {
            if (var4 != 2) {
               if (var4 != 3) {
                  throw (Throwable)(new IllegalStateException("Unsupported callable kind with property proto".toString()));
               }

               var6 = ((ProtoBuf.Property)var2).getExtension(this.protocol.getPropertySetterAnnotation());
            } else {
               var6 = ((ProtoBuf.Property)var2).getExtension(this.protocol.getPropertyGetterAnnotation());
            }
         } else {
            var6 = ((ProtoBuf.Property)var2).getExtension(this.protocol.getPropertyAnnotation());
         }
      }

      if (var6 == null) {
         var6 = CollectionsKt.emptyList();
      }

      Iterable var8 = var6;
      Collection var7 = new ArrayList(CollectionsKt.collectionSizeOrDefault(var8, 10));

      for (ProtoBuf.Annotation var5 : var8) {
         var7.add(this.deserializer.deserializeAnnotation(var5, var1.getNameResolver()));
      }

      return (List<AnnotationDescriptor>)var7;
   }

   @Override
   public List<AnnotationDescriptor> loadClassAnnotations(ProtoContainer.Class var1) {
      Intrinsics.checkNotNullParameter(var1, "container");
      List var2 = var1.getClassProto().getExtension(this.protocol.getClassAnnotation());
      if (var2 == null) {
         var2 = CollectionsKt.emptyList();
      }

      Iterable var3 = var2;
      Collection var5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(var3, 10));

      for (ProtoBuf.Annotation var6 : var3) {
         var5.add(this.deserializer.deserializeAnnotation(var6, var1.getNameResolver()));
      }

      return (List<AnnotationDescriptor>)var5;
   }

   @Override
   public List<AnnotationDescriptor> loadEnumEntryAnnotations(ProtoContainer var1, ProtoBuf.EnumEntry var2) {
      Intrinsics.checkNotNullParameter(var1, "container");
      Intrinsics.checkNotNullParameter(var2, "proto");
      List var5 = var2.getExtension(this.protocol.getEnumEntryAnnotation());
      if (var5 == null) {
         var5 = CollectionsKt.emptyList();
      }

      Iterable var3 = var5;
      Collection var6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(var3, 10));

      for (ProtoBuf.Annotation var4 : var3) {
         var6.add(this.deserializer.deserializeAnnotation(var4, var1.getNameResolver()));
      }

      return (List<AnnotationDescriptor>)var6;
   }

   @Override
   public List<AnnotationDescriptor> loadExtensionReceiverParameterAnnotations(ProtoContainer var1, MessageLite var2, AnnotatedCallableKind var3) {
      Intrinsics.checkNotNullParameter(var1, "container");
      Intrinsics.checkNotNullParameter(var2, "proto");
      Intrinsics.checkNotNullParameter(var3, "kind");
      return CollectionsKt.emptyList();
   }

   @Override
   public List<AnnotationDescriptor> loadPropertyBackingFieldAnnotations(ProtoContainer var1, ProtoBuf.Property var2) {
      Intrinsics.checkNotNullParameter(var1, "container");
      Intrinsics.checkNotNullParameter(var2, "proto");
      return CollectionsKt.emptyList();
   }

   public ConstantValue<?> loadPropertyConstant(ProtoContainer var1, ProtoBuf.Property var2, KotlinType var3) {
      Intrinsics.checkNotNullParameter(var1, "container");
      Intrinsics.checkNotNullParameter(var2, "proto");
      Intrinsics.checkNotNullParameter(var3, "expectedType");
      ProtoBuf.Annotation.Argument.Value var4 = ProtoBufUtilKt.getExtensionOrNull(var2, this.protocol.getCompileTimeValue());
      return var4 == null ? null : this.deserializer.resolveValue(var3, var4, var1.getNameResolver());
   }

   @Override
   public List<AnnotationDescriptor> loadPropertyDelegateFieldAnnotations(ProtoContainer var1, ProtoBuf.Property var2) {
      Intrinsics.checkNotNullParameter(var1, "container");
      Intrinsics.checkNotNullParameter(var2, "proto");
      return CollectionsKt.emptyList();
   }

   @Override
   public List<AnnotationDescriptor> loadTypeAnnotations(ProtoBuf.Type var1, NameResolver var2) {
      Intrinsics.checkNotNullParameter(var1, "proto");
      Intrinsics.checkNotNullParameter(var2, "nameResolver");
      List var5 = var1.getExtension(this.protocol.getTypeAnnotation());
      if (var5 == null) {
         var5 = CollectionsKt.emptyList();
      }

      Iterable var3 = var5;
      Collection var6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(var3, 10));

      for (ProtoBuf.Annotation var4 : var3) {
         var6.add(this.deserializer.deserializeAnnotation(var4, var2));
      }

      return (List<AnnotationDescriptor>)var6;
   }

   @Override
   public List<AnnotationDescriptor> loadTypeParameterAnnotations(ProtoBuf.TypeParameter var1, NameResolver var2) {
      Intrinsics.checkNotNullParameter(var1, "proto");
      Intrinsics.checkNotNullParameter(var2, "nameResolver");
      List var5 = var1.getExtension(this.protocol.getTypeParameterAnnotation());
      if (var5 == null) {
         var5 = CollectionsKt.emptyList();
      }

      Iterable var3 = var5;
      Collection var6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(var3, 10));

      for (ProtoBuf.Annotation var7 : var3) {
         var6.add(this.deserializer.deserializeAnnotation(var7, var2));
      }

      return (List<AnnotationDescriptor>)var6;
   }

   @Override
   public List<AnnotationDescriptor> loadValueParameterAnnotations(
      ProtoContainer var1, MessageLite var2, AnnotatedCallableKind var3, int var4, ProtoBuf.ValueParameter var5
   ) {
      Intrinsics.checkNotNullParameter(var1, "container");
      Intrinsics.checkNotNullParameter(var2, "callableProto");
      Intrinsics.checkNotNullParameter(var3, "kind");
      Intrinsics.checkNotNullParameter(var5, "proto");
      List var6 = var5.getExtension(this.protocol.getParameterAnnotation());
      if (var6 == null) {
         var6 = CollectionsKt.emptyList();
      }

      Iterable var8 = var6;
      Collection var7 = new ArrayList(CollectionsKt.collectionSizeOrDefault(var8, 10));

      for (ProtoBuf.Annotation var9 : var8) {
         var7.add(this.deserializer.deserializeAnnotation(var9, var1.getNameResolver()));
      }

      return (List<AnnotationDescriptor>)var7;
   }
}
