package kotlin.reflect.jvm.internal.impl.builtins;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;

public final class UnsignedTypes {
   public static final UnsignedTypes INSTANCE = new UnsignedTypes();
   private static final HashMap<ClassId, ClassId> arrayClassIdToUnsignedClassId;
   private static final Set<Name> arrayClassesShortNames;
   private static final Set<Name> unsignedArrayTypeNames;
   private static final HashMap<UnsignedArrayType, Name> unsignedArrayTypeToArrayCall;
   private static final HashMap<ClassId, ClassId> unsignedClassIdToArrayClassId;
   private static final Set<Name> unsignedTypeNames;

   static {
      UnsignedType[] var3 = UnsignedType.values();
      Collection var4 = new ArrayList(var3.length);
      int var2 = var3.length;
      byte var1 = 0;

      for (int var0 = 0; var0 < var2; var0++) {
         var4.add(var3[var0].getTypeName());
      }

      unsignedTypeNames = CollectionsKt.toSet(var4);
      UnsignedArrayType[] var11 = UnsignedArrayType.values();
      var4 = new ArrayList(var11.length);
      var2 = var11.length;

      for (int var5 = 0; var5 < var2; var5++) {
         var4.add(var11[var5].getTypeName());
      }

      unsignedArrayTypeNames = CollectionsKt.toSet(var4);
      arrayClassIdToUnsignedClassId = new HashMap<>();
      unsignedClassIdToArrayClassId = new HashMap<>();
      unsignedArrayTypeToArrayCall = MapsKt.hashMapOf(
         new Pair[]{
            TuplesKt.to(UnsignedArrayType.UBYTEARRAY, Name.identifier("ubyteArrayOf")),
            TuplesKt.to(UnsignedArrayType.USHORTARRAY, Name.identifier("ushortArrayOf")),
            TuplesKt.to(UnsignedArrayType.UINTARRAY, Name.identifier("uintArrayOf")),
            TuplesKt.to(UnsignedArrayType.ULONGARRAY, Name.identifier("ulongArrayOf"))
         }
      );
      var3 = UnsignedType.values();
      var4 = new LinkedHashSet();
      var2 = var3.length;

      for (int var6 = 0; var6 < var2; var6++) {
         var4.add(var3[var6].getArrayClassId().getShortClassName());
      }

      arrayClassesShortNames = (Set<Name>)var4;
      UnsignedType[] var16 = UnsignedType.values();
      var2 = var16.length;
      int var7 = var1;

      while (var7 < var2) {
         UnsignedType var13 = var16[var7];
         var7++;
         arrayClassIdToUnsignedClassId.put(var13.getArrayClassId(), var13.getClassId());
         unsignedClassIdToArrayClassId.put(var13.getClassId(), var13.getArrayClassId());
      }
   }

   private UnsignedTypes() {
   }

   @JvmStatic
   public static final boolean isUnsignedType(KotlinType var0) {
      Intrinsics.checkNotNullParameter(var0, "type");
      if (TypeUtils.noExpectedType(var0)) {
         return false;
      } else {
         ClassifierDescriptor var1 = var0.getConstructor().getDeclarationDescriptor();
         return var1 == null ? false : INSTANCE.isUnsignedClass(var1);
      }
   }

   public final ClassId getUnsignedClassIdByArrayClassId(ClassId var1) {
      Intrinsics.checkNotNullParameter(var1, "arrayClassId");
      return arrayClassIdToUnsignedClassId.get(var1);
   }

   public final boolean isShortNameOfUnsignedArray(Name var1) {
      Intrinsics.checkNotNullParameter(var1, "name");
      return arrayClassesShortNames.contains(var1);
   }

   public final boolean isUnsignedClass(DeclarationDescriptor var1) {
      Intrinsics.checkNotNullParameter(var1, "descriptor");
      DeclarationDescriptor var3 = var1.getContainingDeclaration();
      boolean var2;
      if (var3 instanceof PackageFragmentDescriptor
         && Intrinsics.areEqual(((PackageFragmentDescriptor)var3).getFqName(), StandardNames.BUILT_INS_PACKAGE_FQ_NAME)
         && unsignedTypeNames.contains(var1.getName())) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }
}
