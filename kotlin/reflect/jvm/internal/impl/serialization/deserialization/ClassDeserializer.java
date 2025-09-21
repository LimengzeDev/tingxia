package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import java.util.Iterator;
import java.util.Set;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentProvider;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentProviderKt;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.deserialization.ClassDescriptorFactory;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.BinaryVersion;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.TypeTable;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.VersionRequirementTable;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedClassDescriptor;

public final class ClassDeserializer {
   private static final Set<ClassId> BLACK_LIST = SetsKt.setOf(ClassId.topLevel(StandardNames.FqNames.cloneable.toSafe()));
   public static final ClassDeserializer.Companion Companion = new ClassDeserializer.Companion(null);
   private final Function1<ClassDeserializer.ClassKey, ClassDescriptor> classes;
   private final DeserializationComponents components;

   public ClassDeserializer(DeserializationComponents var1) {
      Intrinsics.checkNotNullParameter(var1, "components");
      super();
      this.components = var1;
      this.classes = var1.getStorageManager()
         .createMemoizedFunctionWithNullableValues(
            (Function1<? super ClassDeserializer.ClassKey, ? extends ClassDescriptor>)(new Function1<ClassDeserializer.ClassKey, ClassDescriptor>(this) {
               final ClassDeserializer this$0;

               {
                  this.this$0 = var1;
               }

               public final ClassDescriptor invoke(ClassDeserializer.ClassKey var1) {
                  Intrinsics.checkNotNullParameter(var1, "key");
                  return this.this$0.createClass(var1);
               }
            })
         );
   }

   private final ClassDescriptor createClass(ClassDeserializer.ClassKey var1) {
      ClassId var7 = var1.getClassId();
      Iterator var4 = this.components.getFictitiousClassDescriptorFactories().iterator();

      while (var4.hasNext()) {
         ClassDescriptor var3 = ((ClassDescriptorFactory)var4.next()).createClass(var7);
         if (var3 != null) {
            return var3;
         }
      }

      if (BLACK_LIST.contains(var7)) {
         return null;
      } else {
         ClassData var19 = var1.getClassData();
         ClassData var11 = var19;
         if (var19 == null) {
            var19 = this.components.getClassDataFinder().findClassData(var7);
            var11 = var19;
            if (var19 == null) {
               return null;
            }
         }

         NameResolver var21 = var11.component1();
         ProtoBuf.Class var22 = var11.component2();
         BinaryVersion var5 = var11.component3();
         SourceElement var6 = var11.component4();
         ClassId var12 = var7.getOuterClassId();
         DeserializationContext var15;
         if (var12 != null) {
            ClassDescriptor var13 = deserializeClass$default(this, var12, null, 2, null);
            DeserializedClassDescriptor var14;
            if (var13 instanceof DeserializedClassDescriptor) {
               var14 = (DeserializedClassDescriptor)var13;
            } else {
               var14 = null;
            }

            if (var14 == null) {
               return null;
            }

            Name var23 = var7.getShortClassName();
            Intrinsics.checkNotNullExpressionValue(var23, "classId.shortClassName");
            if (!var14.hasNestedClass$deserialization(var23)) {
               return null;
            }

            var15 = var14.getC();
         } else {
            PackageFragmentProvider var8 = this.components.getPackageFragmentProvider();
            FqName var16 = var7.getPackageFqName();
            Intrinsics.checkNotNullExpressionValue(var16, "classId.packageFqName");
            Iterator var25 = PackageFragmentProviderKt.packageFragments(var8, var16).iterator();

            boolean var2;
            do {
               if (!var25.hasNext()) {
                  var17 = null;
                  break;
               }

               var17 = var25.next();
               PackageFragmentDescriptor var9 = (PackageFragmentDescriptor)var17;
               if (var9 instanceof DeserializedPackageFragment) {
                  DeserializedPackageFragment var28 = (DeserializedPackageFragment)var9;
                  Name var10 = var7.getShortClassName();
                  Intrinsics.checkNotNullExpressionValue(var10, "classId.shortClassName");
                  if (!var28.hasTopLevelClass(var10)) {
                     var2 = false;
                     continue;
                  }
               }

               var2 = true;
            } while (!var2);

            PackageFragmentDescriptor var24 = (PackageFragmentDescriptor)var17;
            if (var24 == null) {
               return null;
            }

            DeserializationComponents var18 = this.components;
            ProtoBuf.TypeTable var26 = var22.getTypeTable();
            Intrinsics.checkNotNullExpressionValue(var26, "classProto.typeTable");
            TypeTable var30 = new TypeTable(var26);
            VersionRequirementTable.Companion var29 = VersionRequirementTable.Companion;
            ProtoBuf.VersionRequirementTable var27 = var22.getVersionRequirementTable();
            Intrinsics.checkNotNullExpressionValue(var27, "classProto.versionRequirementTable");
            var15 = var18.createContext(var24, var21, var30, var29.create(var27), var5, null);
         }

         return new DeserializedClassDescriptor(var15, var22, var21, var5, var6);
      }
   }

   public final ClassDescriptor deserializeClass(ClassId var1, ClassData var2) {
      Intrinsics.checkNotNullParameter(var1, "classId");
      return this.classes.invoke(new ClassDeserializer.ClassKey(var1, var2));
   }

   private static final class ClassKey {
      private final ClassData classData;
      private final ClassId classId;

      public ClassKey(ClassId var1, ClassData var2) {
         Intrinsics.checkNotNullParameter(var1, "classId");
         super();
         this.classId = var1;
         this.classData = var2;
      }

      @Override
      public boolean equals(Object var1) {
         boolean var2;
         if (var1 instanceof ClassDeserializer.ClassKey && Intrinsics.areEqual(this.classId, ((ClassDeserializer.ClassKey)var1).classId)) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      }

      public final ClassData getClassData() {
         return this.classData;
      }

      public final ClassId getClassId() {
         return this.classId;
      }

      @Override
      public int hashCode() {
         return this.classId.hashCode();
      }
   }

   public static final class Companion {
      private Companion() {
      }

      public final Set<ClassId> getBLACK_LIST() {
         return ClassDeserializer.BLACK_LIST;
      }
   }
}
