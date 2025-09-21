package kotlin.reflect.jvm.internal.impl.load.kotlin;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.SpecialJvmAnnotations;
import kotlin.reflect.jvm.internal.impl.builtins.UnsignedTypes;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.Flags;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.ProtoBufUtilKt;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.ProtoTypeTableUtilKt;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.TypeTable;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.ClassMapperLite;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmMemberSignature;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmProtoBufUtil;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;
import kotlin.reflect.jvm.internal.impl.protobuf.MessageLite;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmClassName;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.AnnotatedCallableKind;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.AnnotationAndConstantLoader;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.ProtoContainer;
import kotlin.reflect.jvm.internal.impl.storage.MemoizedFunctionToNotNull;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.text.StringsKt;

public abstract class AbstractBinaryClassAnnotationAndConstantLoader<A, C> implements AnnotationAndConstantLoader<A, C> {
   private final KotlinClassFinder kotlinClassFinder;
   private final MemoizedFunctionToNotNull<KotlinJvmBinaryClass, AbstractBinaryClassAnnotationAndConstantLoader.Storage<A, C>> storage;

   public AbstractBinaryClassAnnotationAndConstantLoader(StorageManager var1, KotlinClassFinder var2) {
      Intrinsics.checkNotNullParameter(var1, "storageManager");
      Intrinsics.checkNotNullParameter(var2, "kotlinClassFinder");
      super();
      this.kotlinClassFinder = var2;
      this.storage = var1.createMemoizedFunction(
         (Function1<? super KotlinJvmBinaryClass, ? extends AbstractBinaryClassAnnotationAndConstantLoader.Storage<A, C>>)(
            new Function1<KotlinJvmBinaryClass, AbstractBinaryClassAnnotationAndConstantLoader.Storage<? extends A, ? extends C>>(this) {
               final AbstractBinaryClassAnnotationAndConstantLoader<A, C> this$0;

               {
                  this.this$0 = var1;
               }

               public final AbstractBinaryClassAnnotationAndConstantLoader.Storage<A, C> invoke(KotlinJvmBinaryClass var1) {
                  Intrinsics.checkNotNullParameter(var1, "kotlinClass");
                  return this.this$0.loadAnnotationsAndInitializers(var1);
               }
            }
         )
      );
   }

   private final int computeJvmParameterIndexShift(ProtoContainer var1, MessageLite var2) {
      boolean var4 = var2 instanceof ProtoBuf.Function;
      byte var3 = 1;
      if (var4) {
         if (ProtoTypeTableUtilKt.hasReceiver((ProtoBuf.Function)var2)) {
            return var3;
         }
      } else if (var2 instanceof ProtoBuf.Property) {
         if (ProtoTypeTableUtilKt.hasReceiver((ProtoBuf.Property)var2)) {
            return var3;
         }
      } else {
         if (!(var2 instanceof ProtoBuf.Constructor)) {
            throw new UnsupportedOperationException(Intrinsics.stringPlus("Unsupported message: ", var2.getClass()));
         }

         ProtoContainer.Class var5 = (ProtoContainer.Class)var1;
         if (var5.getKind() == ProtoBuf.Class.Kind.ENUM_CLASS) {
            var3 = 2;
            return var3;
         }

         if (var5.isInner()) {
            return var3;
         }
      }

      return 0;
   }

   private final List<A> findClassAndLoadMemberAnnotations(ProtoContainer var1, MemberSignature var2, boolean var3, boolean var4, Boolean var5, boolean var6) {
      KotlinJvmBinaryClass var7 = this.findClassWithAnnotationsAndInitializers(var1, this.getSpecialCaseContainerClass(var1, var3, var4, var5, var6));
      if (var7 == null) {
         return CollectionsKt.emptyList();
      } else {
         List var9 = this.storage.invoke(var7).getMemberAnnotations().get(var2);
         List var8 = var9;
         if (var9 == null) {
            var8 = CollectionsKt.emptyList();
         }

         return var8;
      }
   }

   private final KotlinJvmBinaryClass findClassWithAnnotationsAndInitializers(ProtoContainer var1, KotlinJvmBinaryClass var2) {
      if (var2 == null) {
         if (var1 instanceof ProtoContainer.Class) {
            var2 = this.toBinaryClass((ProtoContainer.Class)var1);
         } else {
            var2 = null;
         }
      }

      return var2;
   }

   private final MemberSignature getCallableSignature(MessageLite var1, NameResolver var2, TypeTable var3, AnnotatedCallableKind var4, boolean var5) {
      boolean var7 = var1 instanceof ProtoBuf.Constructor;
      Object var9 = null;
      MemberSignature var8;
      if (var7) {
         MemberSignature.Companion var17 = MemberSignature.Companion;
         JvmMemberSignature.Method var11 = JvmProtoBufUtil.INSTANCE.getJvmConstructorSignature((ProtoBuf.Constructor)var1, var2, var3);
         if (var11 == null) {
            return null;
         }

         var8 = var17.fromJvmMemberSignature(var11);
      } else if (var1 instanceof ProtoBuf.Function) {
         MemberSignature.Companion var18 = MemberSignature.Companion;
         JvmMemberSignature.Method var12 = JvmProtoBufUtil.INSTANCE.getJvmMethodSignature((ProtoBuf.Function)var1, var2, var3);
         if (var12 == null) {
            return null;
         }

         var8 = var18.fromJvmMemberSignature(var12);
      } else {
         var8 = (MemberSignature)var9;
         if (var1 instanceof ProtoBuf.Property) {
            GeneratedMessageLite.ExtendableMessage var19 = (GeneratedMessageLite.ExtendableMessage)var1;
            GeneratedMessageLite.GeneratedExtension var10 = JvmProtoBuf.propertySignature;
            Intrinsics.checkNotNullExpressionValue(var10, "propertySignature");
            JvmProtoBuf.JvmPropertySignature var20 = ProtoBufUtilKt.getExtensionOrNull(var19, var10);
            if (var20 == null) {
               return null;
            }

            int var6 = AbstractBinaryClassAnnotationAndConstantLoader.WhenMappings.$EnumSwitchMapping$0[var4.ordinal()];
            if (var6 != 1) {
               if (var6 != 2) {
                  if (var6 != 3) {
                     var8 = (MemberSignature)var9;
                  } else {
                     var8 = this.getPropertySignature((ProtoBuf.Property)var1, var2, var3, true, true, var5);
                  }
               } else {
                  var8 = (MemberSignature)var9;
                  if (var20.hasSetter()) {
                     MemberSignature.Companion var13 = MemberSignature.Companion;
                     JvmProtoBuf.JvmMethodSignature var15 = var20.getSetter();
                     Intrinsics.checkNotNullExpressionValue(var15, "signature.setter");
                     var8 = var13.fromMethod(var2, var15);
                  }
               }
            } else {
               var8 = (MemberSignature)var9;
               if (var20.hasGetter()) {
                  MemberSignature.Companion var14 = MemberSignature.Companion;
                  JvmProtoBuf.JvmMethodSignature var16 = var20.getGetter();
                  Intrinsics.checkNotNullExpressionValue(var16, "signature.getter");
                  var8 = var14.fromMethod(var2, var16);
               }
            }
         }
      }

      return var8;
   }

   private final MemberSignature getPropertySignature(ProtoBuf.Property var1, NameResolver var2, TypeTable var3, boolean var4, boolean var5, boolean var6) {
      GeneratedMessageLite.ExtendableMessage var7 = var1;
      GeneratedMessageLite.GeneratedExtension var8 = JvmProtoBuf.propertySignature;
      Intrinsics.checkNotNullExpressionValue(var8, "propertySignature");
      JvmProtoBuf.JvmPropertySignature var12 = ProtoBufUtilKt.getExtensionOrNull(var7, var8);
      if (var12 == null) {
         return null;
      } else if (var4) {
         JvmMemberSignature.Field var10 = JvmProtoBufUtil.INSTANCE.getJvmFieldSignature(var1, var2, var3, var6);
         return var10 == null ? null : MemberSignature.Companion.fromJvmMemberSignature(var10);
      } else if (var5 && var12.hasSyntheticMethod()) {
         MemberSignature.Companion var9 = MemberSignature.Companion;
         JvmProtoBuf.JvmMethodSignature var11 = var12.getSyntheticMethod();
         Intrinsics.checkNotNullExpressionValue(var11, "signature.syntheticMethod");
         return var9.fromMethod(var2, var11);
      } else {
         return null;
      }
   }

   private final KotlinJvmBinaryClass getSpecialCaseContainerClass(ProtoContainer var1, boolean var2, boolean var3, Boolean var4, boolean var5) {
      if (var2) {
         if (var4 == null) {
            StringBuilder var20 = new StringBuilder();
            var20.append("isConst should not be null for property (container=");
            var20.append(var1);
            var20.append(')');
            throw (Throwable)(new IllegalStateException(var20.toString().toString()));
         }

         if (var1 instanceof ProtoContainer.Class) {
            ProtoContainer.Class var6 = (ProtoContainer.Class)var1;
            if (var6.getKind() == ProtoBuf.Class.Kind.INTERFACE) {
               KotlinClassFinder var10 = this.kotlinClassFinder;
               ClassId var19 = var6.getClassId().createNestedClassId(Name.identifier("DefaultImpls"));
               Intrinsics.checkNotNullExpressionValue(var19, "container.classId.createNestedClassId(Name.identifier(JvmAbi.DEFAULT_IMPLS_CLASS_NAME))");
               return KotlinClassFinderKt.findKotlinClass(var10, var19);
            }
         }

         if (var4 && var1 instanceof ProtoContainer.Package) {
            SourceElement var11 = var1.getSource();
            JvmPackagePartSource var12;
            if (var11 instanceof JvmPackagePartSource) {
               var12 = (JvmPackagePartSource)var11;
            } else {
               var12 = null;
            }

            JvmClassName var13;
            if (var12 == null) {
               var13 = null;
            } else {
               var13 = var12.getFacadeClassName();
            }

            if (var13 != null) {
               KotlinClassFinder var9 = this.kotlinClassFinder;
               String var17 = var13.getInternalName();
               Intrinsics.checkNotNullExpressionValue(var17, "facadeClassName.internalName");
               ClassId var18 = ClassId.topLevel(new FqName(StringsKt.replace$default(var17, '/', '.', false, 4, null)));
               Intrinsics.checkNotNullExpressionValue(var18, "topLevel(FqName(facadeClassName.internalName.replace('/', '.')))");
               return KotlinClassFinderKt.findKotlinClass(var9, var18);
            }
         }
      }

      if (var3 && var1 instanceof ProtoContainer.Class) {
         ProtoContainer.Class var14 = (ProtoContainer.Class)var1;
         if (var14.getKind() == ProtoBuf.Class.Kind.COMPANION_OBJECT) {
            ProtoContainer.Class var15 = var14.getOuterClass();
            if (var15 != null
               && (
                  var15.getKind() == ProtoBuf.Class.Kind.CLASS
                     || var15.getKind() == ProtoBuf.Class.Kind.ENUM_CLASS
                     || var5 && (var15.getKind() == ProtoBuf.Class.Kind.INTERFACE || var15.getKind() == ProtoBuf.Class.Kind.ANNOTATION_CLASS)
               )) {
               return this.toBinaryClass(var15);
            }
         }
      }

      if (var1 instanceof ProtoContainer.Package && var1.getSource() instanceof JvmPackagePartSource) {
         SourceElement var7 = var1.getSource();
         Objects.requireNonNull(var7, "null cannot be cast to non-null type org.jetbrains.kotlin.load.kotlin.JvmPackagePartSource");
         JvmPackagePartSource var21 = (JvmPackagePartSource)var7;
         KotlinJvmBinaryClass var16 = var21.getKnownJvmBinaryClass();
         KotlinJvmBinaryClass var8 = var16;
         if (var16 == null) {
            var8 = KotlinClassFinderKt.findKotlinClass(this.kotlinClassFinder, var21.getClassId());
         }

         return var8;
      } else {
         return null;
      }
   }

   private final KotlinJvmBinaryClass.AnnotationArgumentVisitor loadAnnotationIfNotSpecial(ClassId var1, SourceElement var2, List<A> var3) {
      return SpecialJvmAnnotations.INSTANCE.getSPECIAL_ANNOTATIONS().contains(var1) ? null : this.loadAnnotation(var1, var2, var3);
   }

   private final AbstractBinaryClassAnnotationAndConstantLoader.Storage<A, C> loadAnnotationsAndInitializers(KotlinJvmBinaryClass var1) {
      HashMap var2 = new HashMap();
      HashMap var3 = new HashMap();
      var1.visitMembers(new KotlinJvmBinaryClass.MemberVisitor(this, var2, var3) {
         final HashMap<MemberSignature, List<A>> $memberAnnotations;
         final HashMap<MemberSignature, C> $propertyConstants;
         final AbstractBinaryClassAnnotationAndConstantLoader<A, C> this$0;

         {
            this.this$0 = var1;
            this.$memberAnnotations = var2;
            this.$propertyConstants = var3;
         }

         @Override
         public KotlinJvmBinaryClass.AnnotationVisitor visitField(Name var1, String var2, Object var3) {
            Intrinsics.checkNotNullParameter(var1, "name");
            Intrinsics.checkNotNullParameter(var2, "desc");
            MemberSignature.Companion var4 = MemberSignature.Companion;
            String var5 = var1.asString();
            Intrinsics.checkNotNullExpressionValue(var5, "name.asString()");
            MemberSignature var6 = var4.fromFieldNameAndDesc(var5, var2);
            if (var3 != null) {
               Object var7 = this.this$0.loadConstant(var2, var3);
               if (var7 != null) {
                  this.$propertyConstants.put(var6, (C)var7);
               }
            }

            return new MemberAnnotationVisitor(this, var6);
         }

         @Override
         public KotlinJvmBinaryClass.MethodAnnotationVisitor visitMethod(Name var1, String var2) {
            Intrinsics.checkNotNullParameter(var1, "name");
            Intrinsics.checkNotNullParameter(var2, "desc");
            MemberSignature.Companion var3 = MemberSignature.Companion;
            String var4 = var1.asString();
            Intrinsics.checkNotNullExpressionValue(var4, "name.asString()");
            return new AnnotationVisitorForMethod(this, var3.fromMethodNameAndDesc(var4, var2));
         }

         public final class AnnotationVisitorForMethod extends MemberAnnotationVisitor implements KotlinJvmBinaryClass.MethodAnnotationVisitor {
            final <unrepresentable> this$0;

            public AnnotationVisitorForMethod(MemberSignature var1, MemberSignature var2) {
               Intrinsics.checkNotNullParameter(var1, "this$0");
               Intrinsics.checkNotNullParameter(var2, "signature");
               this.this$0 = var1;
               super(var1, var2);
            }

            @Override
            public KotlinJvmBinaryClass.AnnotationArgumentVisitor visitParameterAnnotation(int var1, ClassId var2, SourceElement var3) {
               Intrinsics.checkNotNullParameter(var2, "classId");
               Intrinsics.checkNotNullParameter(var3, "source");
               MemberSignature var6 = MemberSignature.Companion.fromMethodSignatureAndParameterIndex(this.getSignature(), var1);
               List var5 = this.this$0.$memberAnnotations.get(var6);
               List var4 = var5;
               if (var5 == null) {
                  var4 = new ArrayList();
                  this.this$0.$memberAnnotations.put(var6, var4);
               }

               return this.this$0.this$0.loadAnnotationIfNotSpecial(var2, var3, var4);
            }
         }

         public class MemberAnnotationVisitor implements KotlinJvmBinaryClass.AnnotationVisitor {
            private final ArrayList<A> result;
            private final MemberSignature signature;
            final <unrepresentable> this$0;

            public MemberAnnotationVisitor(MemberSignature var1, MemberSignature var2) {
               Intrinsics.checkNotNullParameter(var1, "this$0");
               Intrinsics.checkNotNullParameter(var2, "signature");
               this.this$0 = var1;
               super();
               this.signature = var2;
               this.result = new ArrayList<>();
            }

            protected final MemberSignature getSignature() {
               return this.signature;
            }

            @Override
            public KotlinJvmBinaryClass.AnnotationArgumentVisitor visitAnnotation(ClassId var1, SourceElement var2) {
               Intrinsics.checkNotNullParameter(var1, "classId");
               Intrinsics.checkNotNullParameter(var2, "source");
               return this.this$0.this$0.loadAnnotationIfNotSpecial(var1, var2, this.result);
            }

            @Override
            public void visitEnd() {
               if (this.result.isEmpty() ^ true) {
                  this.this$0.$memberAnnotations.put(this.signature, this.result);
               }
            }
         }
      }, this.getCachedFileContent(var1));
      return new AbstractBinaryClassAnnotationAndConstantLoader.Storage<>(var2, var3);
   }

   private final List<A> loadPropertyAnnotations(
      ProtoContainer var1, ProtoBuf.Property var2, AbstractBinaryClassAnnotationAndConstantLoader.PropertyRelatedElement var3
   ) {
      Boolean var8 = Flags.IS_CONST.get(var2.getFlags());
      Intrinsics.checkNotNullExpressionValue(var8, "IS_CONST.get(proto.flags)");
      boolean var6 = var8;
      JvmProtoBufUtil var12 = JvmProtoBufUtil.INSTANCE;
      boolean var7 = JvmProtoBufUtil.isMovedFromInterfaceCompanion(var2);
      if (var3 == AbstractBinaryClassAnnotationAndConstantLoader.PropertyRelatedElement.PROPERTY) {
         MemberSignature var11 = getPropertySignature$default(this, var2, var1.getNameResolver(), var1.getTypeTable(), false, true, false, 40, null);
         return var11 == null ? CollectionsKt.emptyList() : findClassAndLoadMemberAnnotations$default(this, var1, var11, true, false, var6, var7, 8, null);
      } else {
         MemberSignature var13 = getPropertySignature$default(this, var2, var1.getNameResolver(), var1.getTypeTable(), true, false, false, 48, null);
         if (var13 == null) {
            return CollectionsKt.emptyList();
         } else {
            CharSequence var9 = var13.getSignature();
            CharSequence var10 = "$delegate";
            boolean var4 = false;
            boolean var5 = StringsKt.contains$default(var9, var10, false, 2, null);
            if (var3 == AbstractBinaryClassAnnotationAndConstantLoader.PropertyRelatedElement.DELEGATE_FIELD) {
               var4 = true;
            }

            return var5 != var4 ? CollectionsKt.emptyList() : this.findClassAndLoadMemberAnnotations(var1, var13, true, true, var6, var7);
         }
      }
   }

   private final KotlinJvmBinaryClass toBinaryClass(ProtoContainer.Class var1) {
      SourceElement var4 = var1.getSource();
      boolean var2 = var4 instanceof KotlinJvmBinarySourceElement;
      Object var3 = null;
      KotlinJvmBinarySourceElement var5;
      if (var2) {
         var5 = (KotlinJvmBinarySourceElement)var4;
      } else {
         var5 = null;
      }

      KotlinJvmBinaryClass var6;
      if (var5 == null) {
         var6 = (KotlinJvmBinaryClass)var3;
      } else {
         var6 = var5.getBinaryClass();
      }

      return var6;
   }

   protected byte[] getCachedFileContent(KotlinJvmBinaryClass var1) {
      Intrinsics.checkNotNullParameter(var1, "kotlinClass");
      return null;
   }

   protected abstract KotlinJvmBinaryClass.AnnotationArgumentVisitor loadAnnotation(ClassId var1, SourceElement var2, List<A> var3);

   @Override
   public List<A> loadCallableAnnotations(ProtoContainer var1, MessageLite var2, AnnotatedCallableKind var3) {
      Intrinsics.checkNotNullParameter(var1, "container");
      Intrinsics.checkNotNullParameter(var2, "proto");
      Intrinsics.checkNotNullParameter(var3, "kind");
      if (var3 == AnnotatedCallableKind.PROPERTY) {
         return this.loadPropertyAnnotations(var1, (ProtoBuf.Property)var2, AbstractBinaryClassAnnotationAndConstantLoader.PropertyRelatedElement.PROPERTY);
      } else {
         MemberSignature var4 = getCallableSignature$default(this, var2, var1.getNameResolver(), var1.getTypeTable(), var3, false, 16, null);
         return var4 == null ? CollectionsKt.emptyList() : findClassAndLoadMemberAnnotations$default(this, var1, var4, false, false, null, false, 60, null);
      }
   }

   @Override
   public List<A> loadClassAnnotations(ProtoContainer.Class var1) {
      Intrinsics.checkNotNullParameter(var1, "container");
      KotlinJvmBinaryClass var2 = this.toBinaryClass(var1);
      if (var2 != null) {
         ArrayList var3 = new ArrayList(1);
         var2.loadClassAnnotations(new KotlinJvmBinaryClass.AnnotationVisitor(this, var3) {
            final ArrayList<A> $result;
            final AbstractBinaryClassAnnotationAndConstantLoader<A, C> this$0;

            {
               this.this$0 = var1;
               this.$result = var2;
            }

            @Override
            public KotlinJvmBinaryClass.AnnotationArgumentVisitor visitAnnotation(ClassId var1, SourceElement var2) {
               Intrinsics.checkNotNullParameter(var1, "classId");
               Intrinsics.checkNotNullParameter(var2, "source");
               return this.this$0.loadAnnotationIfNotSpecial(var1, var2, this.$result);
            }

            @Override
            public void visitEnd() {
            }
         }, this.getCachedFileContent(var2));
         return var3;
      } else {
         throw (Throwable)(new IllegalStateException(Intrinsics.stringPlus("Class for loading annotations is not found: ", var1.debugFqName()).toString()));
      }
   }

   protected abstract C loadConstant(String var1, Object var2);

   @Override
   public List<A> loadEnumEntryAnnotations(ProtoContainer var1, ProtoBuf.EnumEntry var2) {
      Intrinsics.checkNotNullParameter(var1, "container");
      Intrinsics.checkNotNullParameter(var2, "proto");
      MemberSignature.Companion var3 = MemberSignature.Companion;
      String var5 = var1.getNameResolver().getString(var2.getName());
      ClassMapperLite var4 = ClassMapperLite.INSTANCE;
      String var6 = ((ProtoContainer.Class)var1).getClassId().asString();
      Intrinsics.checkNotNullExpressionValue(var6, "container as ProtoContainer.Class).classId.asString()");
      return findClassAndLoadMemberAnnotations$default(
         this, var1, var3.fromFieldNameAndDesc(var5, ClassMapperLite.mapClass(var6)), false, false, null, false, 60, null
      );
   }

   @Override
   public List<A> loadExtensionReceiverParameterAnnotations(ProtoContainer var1, MessageLite var2, AnnotatedCallableKind var3) {
      Intrinsics.checkNotNullParameter(var1, "container");
      Intrinsics.checkNotNullParameter(var2, "proto");
      Intrinsics.checkNotNullParameter(var3, "kind");
      MemberSignature var4 = getCallableSignature$default(this, var2, var1.getNameResolver(), var1.getTypeTable(), var3, false, 16, null);
      return var4 != null
         ? findClassAndLoadMemberAnnotations$default(
            this, var1, MemberSignature.Companion.fromMethodSignatureAndParameterIndex(var4, 0), false, false, null, false, 60, null
         )
         : CollectionsKt.emptyList();
   }

   @Override
   public List<A> loadPropertyBackingFieldAnnotations(ProtoContainer var1, ProtoBuf.Property var2) {
      Intrinsics.checkNotNullParameter(var1, "container");
      Intrinsics.checkNotNullParameter(var2, "proto");
      return this.loadPropertyAnnotations(var1, var2, AbstractBinaryClassAnnotationAndConstantLoader.PropertyRelatedElement.BACKING_FIELD);
   }

   @Override
   public C loadPropertyConstant(ProtoContainer var1, ProtoBuf.Property var2, KotlinType var3) {
      Intrinsics.checkNotNullParameter(var1, "container");
      Intrinsics.checkNotNullParameter(var2, "proto");
      Intrinsics.checkNotNullParameter(var3, "expectedType");
      Boolean var6 = Flags.IS_CONST.get(var2.getFlags());
      JvmProtoBufUtil var5 = JvmProtoBufUtil.INSTANCE;
      KotlinJvmBinaryClass var11 = this.findClassWithAnnotationsAndInitializers(
         var1, this.getSpecialCaseContainerClass(var1, true, true, var6, JvmProtoBufUtil.isMovedFromInterfaceCompanion(var2))
      );
      if (var11 == null) {
         return null;
      } else {
         boolean var4 = var11.getClassHeader()
            .getMetadataVersion()
            .isAtLeast(DeserializedDescriptorResolver.Companion.getKOTLIN_1_3_RC_METADATA_VERSION$descriptors_jvm());
         MemberSignature var7 = this.getCallableSignature(var2, var1.getNameResolver(), var1.getTypeTable(), AnnotatedCallableKind.PROPERTY, var4);
         if (var7 == null) {
            return null;
         } else {
            Object var10 = this.storage.invoke(var11).getPropertyConstants().get(var7);
            if (var10 == null) {
               return null;
            } else {
               UnsignedTypes var8 = UnsignedTypes.INSTANCE;
               Object var9 = var10;
               if (UnsignedTypes.isUnsignedType(var3)) {
                  var9 = this.transformToUnsignedConstant((C)var10);
               }

               return (C)var9;
            }
         }
      }
   }

   @Override
   public List<A> loadPropertyDelegateFieldAnnotations(ProtoContainer var1, ProtoBuf.Property var2) {
      Intrinsics.checkNotNullParameter(var1, "container");
      Intrinsics.checkNotNullParameter(var2, "proto");
      return this.loadPropertyAnnotations(var1, var2, AbstractBinaryClassAnnotationAndConstantLoader.PropertyRelatedElement.DELEGATE_FIELD);
   }

   protected abstract A loadTypeAnnotation(ProtoBuf.Annotation var1, NameResolver var2);

   @Override
   public List<A> loadTypeAnnotations(ProtoBuf.Type var1, NameResolver var2) {
      Intrinsics.checkNotNullParameter(var1, "proto");
      Intrinsics.checkNotNullParameter(var2, "nameResolver");
      Collection var5 = var1.getExtension(JvmProtoBuf.typeAnnotation);
      Intrinsics.checkNotNullExpressionValue(var5, "proto.getExtension(JvmProtoBuf.typeAnnotation)");
      Iterable var3 = var5;
      var5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(var3, 10));

      for (ProtoBuf.Annotation var7 : var3) {
         Intrinsics.checkNotNullExpressionValue(var7, "it");
         var5.add(this.loadTypeAnnotation(var7, var2));
      }

      return (List<A>)var5;
   }

   @Override
   public List<A> loadTypeParameterAnnotations(ProtoBuf.TypeParameter var1, NameResolver var2) {
      Intrinsics.checkNotNullParameter(var1, "proto");
      Intrinsics.checkNotNullParameter(var2, "nameResolver");
      Collection var5 = var1.getExtension(JvmProtoBuf.typeParameterAnnotation);
      Intrinsics.checkNotNullExpressionValue(var5, "proto.getExtension(JvmProtoBuf.typeParameterAnnotation)");
      Iterable var3 = var5;
      var5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(var3, 10));

      for (ProtoBuf.Annotation var4 : var3) {
         Intrinsics.checkNotNullExpressionValue(var4, "it");
         var5.add(this.loadTypeAnnotation(var4, var2));
      }

      return (List<A>)var5;
   }

   @Override
   public List<A> loadValueParameterAnnotations(ProtoContainer var1, MessageLite var2, AnnotatedCallableKind var3, int var4, ProtoBuf.ValueParameter var5) {
      Intrinsics.checkNotNullParameter(var1, "container");
      Intrinsics.checkNotNullParameter(var2, "callableProto");
      Intrinsics.checkNotNullParameter(var3, "kind");
      Intrinsics.checkNotNullParameter(var5, "proto");
      MemberSignature var7 = getCallableSignature$default(this, var2, var1.getNameResolver(), var1.getTypeTable(), var3, false, 16, null);
      if (var7 != null) {
         int var6 = this.computeJvmParameterIndexShift(var1, var2);
         return findClassAndLoadMemberAnnotations$default(
            this, var1, MemberSignature.Companion.fromMethodSignatureAndParameterIndex(var7, var4 + var6), false, false, null, false, 60, null
         );
      } else {
         return CollectionsKt.emptyList();
      }
   }

   protected abstract C transformToUnsignedConstant(C var1);

   private static enum PropertyRelatedElement {
      BACKING_FIELD,
      DELEGATE_FIELD,
      PROPERTY;
      private static final AbstractBinaryClassAnnotationAndConstantLoader.PropertyRelatedElement[] $VALUES = $values();
   }

   private static final class Storage<A, C> {
      private final Map<MemberSignature, List<A>> memberAnnotations;
      private final Map<MemberSignature, C> propertyConstants;

      public Storage(Map<MemberSignature, ? extends List<? extends A>> var1, Map<MemberSignature, ? extends C> var2) {
         Intrinsics.checkNotNullParameter(var1, "memberAnnotations");
         Intrinsics.checkNotNullParameter(var2, "propertyConstants");
         super();
         this.memberAnnotations = var1;
         this.propertyConstants = var2;
      }

      public final Map<MemberSignature, List<A>> getMemberAnnotations() {
         return this.memberAnnotations;
      }

      public final Map<MemberSignature, C> getPropertyConstants() {
         return this.propertyConstants;
      }
   }
}
