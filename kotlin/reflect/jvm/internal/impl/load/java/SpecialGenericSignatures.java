package kotlin.reflect.jvm.internal.impl.load.java;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.load.kotlin.SignatureBuildingComponents;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmPrimitiveType;

public class SpecialGenericSignatures {
   public static final SpecialGenericSignatures.Companion Companion = new SpecialGenericSignatures.Companion(null);
   private static final List<String> ERASED_COLLECTION_PARAMETER_NAMES;
   private static final List<SpecialGenericSignatures.Companion.NameAndSignature> ERASED_COLLECTION_PARAMETER_NAME_AND_SIGNATURES;
   private static final List<String> ERASED_COLLECTION_PARAMETER_SIGNATURES;
   private static final Set<Name> ERASED_VALUE_PARAMETERS_SHORT_NAMES;
   private static final Set<String> ERASED_VALUE_PARAMETERS_SIGNATURES;
   private static final Map<SpecialGenericSignatures.Companion.NameAndSignature, SpecialGenericSignatures.TypeSafeBarrierDescription> GENERIC_PARAMETERS_METHODS_TO_DEFAULT_VALUES_MAP;
   private static final Map<Name, List<Name>> JVM_SHORT_NAME_TO_BUILTIN_SHORT_NAMES_MAP;
   private static final Map<SpecialGenericSignatures.Companion.NameAndSignature, Name> NAME_AND_SIGNATURE_TO_JVM_REPRESENTATION_NAME_MAP;
   private static final List<Name> ORIGINAL_SHORT_NAMES;
   private static final SpecialGenericSignatures.Companion.NameAndSignature REMOVE_AT_NAME_AND_SIGNATURE;
   private static final Map<String, SpecialGenericSignatures.TypeSafeBarrierDescription> SIGNATURE_TO_DEFAULT_VALUES_MAP;
   private static final Map<String, Name> SIGNATURE_TO_JVM_REPRESENTATION_NAME;

   static {
      Iterable var1 = SetsKt.setOf(new String[]{"containsAll", "removeAll", "retainAll"});
      Collection var0 = new ArrayList(CollectionsKt.collectionSizeOrDefault(var1, 10));

      for (String var4 : var1) {
         SpecialGenericSignatures.Companion var25 = Companion;
         String var3 = JvmPrimitiveType.BOOLEAN.getDesc();
         Intrinsics.checkNotNullExpressionValue(var3, "BOOLEAN.desc");
         var0.add(var25.method("java/util/Collection", var4, "Ljava/util/Collection;", var3));
      }

      List var12 = (List)var0;
      ERASED_COLLECTION_PARAMETER_NAME_AND_SIGNATURES = var12;
      var1 = var12;
      var0 = new ArrayList(CollectionsKt.collectionSizeOrDefault(var1, 10));
      Iterator var27 = var1.iterator();

      while (var27.hasNext()) {
         var0.add(((SpecialGenericSignatures.Companion.NameAndSignature)var27.next()).getSignature());
      }

      ERASED_COLLECTION_PARAMETER_SIGNATURES = (List<String>)var0;
      var1 = ERASED_COLLECTION_PARAMETER_NAME_AND_SIGNATURES;
      var0 = new ArrayList(CollectionsKt.collectionSizeOrDefault(var1, 10));
      Iterator var29 = var1.iterator();

      while (var29.hasNext()) {
         var0.add(((SpecialGenericSignatures.Companion.NameAndSignature)var29.next()).getName().asString());
      }

      ERASED_COLLECTION_PARAMETER_NAMES = (List<String>)var0;
      SignatureBuildingComponents var46 = SignatureBuildingComponents.INSTANCE;
      SpecialGenericSignatures.Companion var15 = Companion;
      String var30 = var46.javaUtil("Collection");
      String var55 = JvmPrimitiveType.BOOLEAN.getDesc();
      Intrinsics.checkNotNullExpressionValue(var55, "BOOLEAN.desc");
      Pair var31 = TuplesKt.to(var15.method(var30, "contains", "Ljava/lang/Object;", var55), SpecialGenericSignatures.TypeSafeBarrierDescription.FALSE);
      String var61 = var46.javaUtil("Collection");
      var55 = JvmPrimitiveType.BOOLEAN.getDesc();
      Intrinsics.checkNotNullExpressionValue(var55, "BOOLEAN.desc");
      Pair var57 = TuplesKt.to(var15.method(var61, "remove", "Ljava/lang/Object;", var55), SpecialGenericSignatures.TypeSafeBarrierDescription.FALSE);
      String var5 = var46.javaUtil("Map");
      var61 = JvmPrimitiveType.BOOLEAN.getDesc();
      Intrinsics.checkNotNullExpressionValue(var61, "BOOLEAN.desc");
      Pair var63 = TuplesKt.to(var15.method(var5, "containsKey", "Ljava/lang/Object;", var61), SpecialGenericSignatures.TypeSafeBarrierDescription.FALSE);
      var5 = var46.javaUtil("Map");
      String var6 = JvmPrimitiveType.BOOLEAN.getDesc();
      Intrinsics.checkNotNullExpressionValue(var6, "BOOLEAN.desc");
      Pair var69 = TuplesKt.to(var15.method(var5, "containsValue", "Ljava/lang/Object;", var6), SpecialGenericSignatures.TypeSafeBarrierDescription.FALSE);
      String var7 = var46.javaUtil("Map");
      var6 = JvmPrimitiveType.BOOLEAN.getDesc();
      Intrinsics.checkNotNullExpressionValue(var6, "BOOLEAN.desc");
      Pair var79 = TuplesKt.to(
         var15.method(var7, "remove", "Ljava/lang/Object;Ljava/lang/Object;", var6), SpecialGenericSignatures.TypeSafeBarrierDescription.FALSE
      );
      Pair var9 = TuplesKt.to(
         var15.method(var46.javaUtil("Map"), "getOrDefault", "Ljava/lang/Object;Ljava/lang/Object;", "Ljava/lang/Object;"),
         SpecialGenericSignatures.TypeSafeBarrierDescription.MAP_GET_OR_DEFAULT
      );
      Pair var75 = TuplesKt.to(
         var15.method(var46.javaUtil("Map"), "get", "Ljava/lang/Object;", "Ljava/lang/Object;"), SpecialGenericSignatures.TypeSafeBarrierDescription.NULL
      );
      Pair var8 = TuplesKt.to(
         var15.method(var46.javaUtil("Map"), "remove", "Ljava/lang/Object;", "Ljava/lang/Object;"), SpecialGenericSignatures.TypeSafeBarrierDescription.NULL
      );
      String var11 = var46.javaUtil("List");
      String var10 = JvmPrimitiveType.INT.getDesc();
      Intrinsics.checkNotNullExpressionValue(var10, "INT.desc");
      Pair var88 = TuplesKt.to(var15.method(var11, "indexOf", "Ljava/lang/Object;", var10), SpecialGenericSignatures.TypeSafeBarrierDescription.INDEX);
      var11 = var46.javaUtil("List");
      String var47 = JvmPrimitiveType.INT.getDesc();
      Intrinsics.checkNotNullExpressionValue(var47, "INT.desc");
      Map var32 = MapsKt.mapOf(
         new Pair[]{
            var31,
            var57,
            var63,
            var69,
            var79,
            var9,
            var75,
            var8,
            var88,
            TuplesKt.to(var15.method(var11, "lastIndexOf", "Ljava/lang/Object;", var47), SpecialGenericSignatures.TypeSafeBarrierDescription.INDEX)
         }
      );
      GENERIC_PARAMETERS_METHODS_TO_DEFAULT_VALUES_MAP = var32;
      Map var16 = new LinkedHashMap(MapsKt.mapCapacity(var32.size()));

      for (Entry var33 : var32.entrySet()) {
         var16.put(((SpecialGenericSignatures.Companion.NameAndSignature)var33.getKey()).getSignature(), var33.getValue());
      }

      SIGNATURE_TO_DEFAULT_VALUES_MAP = var16;
      Iterable var17 = SetsKt.plus(GENERIC_PARAMETERS_METHODS_TO_DEFAULT_VALUES_MAP.keySet(), ERASED_COLLECTION_PARAMETER_NAME_AND_SIGNATURES);
      Collection var49 = new ArrayList(CollectionsKt.collectionSizeOrDefault(var17, 10));
      Iterator var34 = var17.iterator();

      while (var34.hasNext()) {
         var49.add(((SpecialGenericSignatures.Companion.NameAndSignature)var34.next()).getName());
      }

      ERASED_VALUE_PARAMETERS_SHORT_NAMES = CollectionsKt.toSet(var49);
      Collection var35 = new ArrayList(CollectionsKt.collectionSizeOrDefault(var17, 10));
      Iterator var18 = var17.iterator();

      while (var18.hasNext()) {
         var35.add(((SpecialGenericSignatures.Companion.NameAndSignature)var18.next()).getSignature());
      }

      ERASED_VALUE_PARAMETERS_SIGNATURES = CollectionsKt.toSet(var35);
      SpecialGenericSignatures.Companion var19 = Companion;
      String var36 = JvmPrimitiveType.INT.getDesc();
      Intrinsics.checkNotNullExpressionValue(var36, "INT.desc");
      SpecialGenericSignatures.Companion.NameAndSignature var58 = var19.method("java/util/List", "removeAt", var36, "Ljava/lang/Object;");
      REMOVE_AT_NAME_AND_SIGNATURE = var58;
      var46 = SignatureBuildingComponents.INSTANCE;
      String var37 = var46.javaLang("Number");
      var61 = JvmPrimitiveType.BYTE.getDesc();
      Intrinsics.checkNotNullExpressionValue(var61, "BYTE.desc");
      Pair var38 = TuplesKt.to(var19.method(var37, "toByte", "", var61), Name.identifier("byteValue"));
      var61 = var46.javaLang("Number");
      var5 = JvmPrimitiveType.SHORT.getDesc();
      Intrinsics.checkNotNullExpressionValue(var5, "SHORT.desc");
      Pair var66 = TuplesKt.to(var19.method(var61, "toShort", "", var5), Name.identifier("shortValue"));
      var5 = var46.javaLang("Number");
      var6 = JvmPrimitiveType.INT.getDesc();
      Intrinsics.checkNotNullExpressionValue(var6, "INT.desc");
      Pair var72 = TuplesKt.to(var19.method(var5, "toInt", "", var6), Name.identifier("intValue"));
      var7 = var46.javaLang("Number");
      var6 = JvmPrimitiveType.LONG.getDesc();
      Intrinsics.checkNotNullExpressionValue(var6, "LONG.desc");
      Pair var78 = TuplesKt.to(var19.method(var7, "toLong", "", var6), Name.identifier("longValue"));
      var7 = var46.javaLang("Number");
      String var83 = JvmPrimitiveType.FLOAT.getDesc();
      Intrinsics.checkNotNullExpressionValue(var83, "FLOAT.desc");
      Pair var82 = TuplesKt.to(var19.method(var7, "toFloat", "", var83), Name.identifier("floatValue"));
      String var86 = var46.javaLang("Number");
      String var84 = JvmPrimitiveType.DOUBLE.getDesc();
      Intrinsics.checkNotNullExpressionValue(var84, "DOUBLE.desc");
      var8 = TuplesKt.to(var19.method(var86, "toDouble", "", var84), Name.identifier("doubleValue"));
      Pair var59 = TuplesKt.to(var58, Name.identifier("remove"));
      var10 = var46.javaLang("CharSequence");
      String var51 = JvmPrimitiveType.INT.getDesc();
      Intrinsics.checkNotNullExpressionValue(var51, "INT.desc");
      String var87 = JvmPrimitiveType.CHAR.getDesc();
      Intrinsics.checkNotNullExpressionValue(var87, "CHAR.desc");
      Map var39 = MapsKt.mapOf(
         new Pair[]{var38, var66, var72, var78, var82, var8, var59, TuplesKt.to(var19.method(var10, "get", var51, var87), Name.identifier("charAt"))}
      );
      NAME_AND_SIGNATURE_TO_JVM_REPRESENTATION_NAME_MAP = var39;
      Map var20 = new LinkedHashMap(MapsKt.mapCapacity(var39.size()));

      for (Entry var52 : var39.entrySet()) {
         var20.put(((SpecialGenericSignatures.Companion.NameAndSignature)var52.getKey()).getSignature(), var52.getValue());
      }

      SIGNATURE_TO_JVM_REPRESENTATION_NAME = var20;
      var1 = NAME_AND_SIGNATURE_TO_JVM_REPRESENTATION_NAME_MAP.keySet();
      var0 = new ArrayList(CollectionsKt.collectionSizeOrDefault(var1, 10));
      Iterator var42 = var1.iterator();

      while (var42.hasNext()) {
         var0.add(((SpecialGenericSignatures.Companion.NameAndSignature)var42.next()).getName());
      }

      ORIGINAL_SHORT_NAMES = (List<Name>)var0;
      var1 = NAME_AND_SIGNATURE_TO_JVM_REPRESENTATION_NAME_MAP.entrySet();
      var0 = new ArrayList(CollectionsKt.collectionSizeOrDefault(var1, 10));

      for (Entry var44 : var1) {
         var0.add(new Pair<>(((SpecialGenericSignatures.Companion.NameAndSignature)var44.getKey()).getName(), var44.getValue()));
      }

      Iterable var23 = (List)var0;
      Map var54 = new LinkedHashMap();

      for (Pair var60 : var23) {
         Name var67 = (Name)var60.getSecond();
         var1 = (Iterable)var54.get(var67);
         Object var24 = var1;
         if (var1 == null) {
            var24 = new ArrayList();
            var54.put(var67, var24);
         }

         ((List)var24).add((Name)var60.getFirst());
      }

      JVM_SHORT_NAME_TO_BUILTIN_SHORT_NAMES_MAP = var54;
   }

   public static final class Companion {
      private Companion() {
      }

      private final SpecialGenericSignatures.Companion.NameAndSignature method(String var1, String var2, String var3, String var4) {
         Name var6 = Name.identifier(var2);
         Intrinsics.checkNotNullExpressionValue(var6, "identifier(name)");
         SignatureBuildingComponents var7 = SignatureBuildingComponents.INSTANCE;
         StringBuilder var5 = new StringBuilder();
         var5.append(var2);
         var5.append('(');
         var5.append(var3);
         var5.append(')');
         var5.append(var4);
         return new SpecialGenericSignatures.Companion.NameAndSignature(var6, var7.signature(var1, var5.toString()));
      }

      public final List<String> getERASED_COLLECTION_PARAMETER_SIGNATURES() {
         return SpecialGenericSignatures.ERASED_COLLECTION_PARAMETER_SIGNATURES;
      }

      public final Set<Name> getERASED_VALUE_PARAMETERS_SHORT_NAMES() {
         return SpecialGenericSignatures.ERASED_VALUE_PARAMETERS_SHORT_NAMES;
      }

      public final Set<String> getERASED_VALUE_PARAMETERS_SIGNATURES() {
         return SpecialGenericSignatures.ERASED_VALUE_PARAMETERS_SIGNATURES;
      }

      public final Map<Name, List<Name>> getJVM_SHORT_NAME_TO_BUILTIN_SHORT_NAMES_MAP() {
         return SpecialGenericSignatures.JVM_SHORT_NAME_TO_BUILTIN_SHORT_NAMES_MAP;
      }

      public final List<Name> getORIGINAL_SHORT_NAMES() {
         return SpecialGenericSignatures.ORIGINAL_SHORT_NAMES;
      }

      public final SpecialGenericSignatures.Companion.NameAndSignature getREMOVE_AT_NAME_AND_SIGNATURE() {
         return SpecialGenericSignatures.REMOVE_AT_NAME_AND_SIGNATURE;
      }

      public final Map<String, SpecialGenericSignatures.TypeSafeBarrierDescription> getSIGNATURE_TO_DEFAULT_VALUES_MAP() {
         return SpecialGenericSignatures.SIGNATURE_TO_DEFAULT_VALUES_MAP;
      }

      public final Map<String, Name> getSIGNATURE_TO_JVM_REPRESENTATION_NAME() {
         return SpecialGenericSignatures.SIGNATURE_TO_JVM_REPRESENTATION_NAME;
      }

      public final SpecialGenericSignatures.SpecialSignatureInfo getSpecialSignatureInfo(String var1) {
         Intrinsics.checkNotNullParameter(var1, "builtinSignature");
         if (this.getERASED_COLLECTION_PARAMETER_SIGNATURES().contains(var1)) {
            return SpecialGenericSignatures.SpecialSignatureInfo.ONE_COLLECTION_PARAMETER;
         } else {
            SpecialGenericSignatures.SpecialSignatureInfo var2;
            if (MapsKt.getValue(this.getSIGNATURE_TO_DEFAULT_VALUES_MAP(), var1) == SpecialGenericSignatures.TypeSafeBarrierDescription.NULL) {
               var2 = SpecialGenericSignatures.SpecialSignatureInfo.OBJECT_PARAMETER_GENERIC;
            } else {
               var2 = SpecialGenericSignatures.SpecialSignatureInfo.OBJECT_PARAMETER_NON_GENERIC;
            }

            return var2;
         }
      }

      public static final class NameAndSignature {
         private final Name name;
         private final String signature;

         public NameAndSignature(Name var1, String var2) {
            Intrinsics.checkNotNullParameter(var1, "name");
            Intrinsics.checkNotNullParameter(var2, "signature");
            super();
            this.name = var1;
            this.signature = var2;
         }

         @Override
         public boolean equals(Object var1) {
            if (this == var1) {
               return true;
            } else if (!(var1 instanceof SpecialGenericSignatures.Companion.NameAndSignature)) {
               return false;
            } else {
               var1 = var1;
               return !Intrinsics.areEqual(this.name, var1.name) ? false : Intrinsics.areEqual(this.signature, var1.signature);
            }
         }

         public final Name getName() {
            return this.name;
         }

         public final String getSignature() {
            return this.signature;
         }

         @Override
         public int hashCode() {
            return this.name.hashCode() * 31 + this.signature.hashCode();
         }

         @Override
         public String toString() {
            StringBuilder var1 = new StringBuilder();
            var1.append("NameAndSignature(name=");
            var1.append(this.name);
            var1.append(", signature=");
            var1.append(this.signature);
            var1.append(')');
            return var1.toString();
         }
      }
   }

   public static enum SpecialSignatureInfo {
      OBJECT_PARAMETER_GENERIC("Ljava/lang/Object;", true),
      OBJECT_PARAMETER_NON_GENERIC(null, true),
      ONE_COLLECTION_PARAMETER("Ljava/util/Collection<+Ljava/lang/Object;>;", false);

      private static final SpecialGenericSignatures.SpecialSignatureInfo[] $VALUES = $values();
      private final boolean isObjectReplacedWithTypeParameter;
      private final String valueParametersSignature;

      private SpecialSignatureInfo(String var3, boolean var4) {
         this.valueParametersSignature = var3;
         this.isObjectReplacedWithTypeParameter = var4;
      }
   }

   public static enum TypeSafeBarrierDescription {
      FALSE(false),
      INDEX(-1),
      MAP_GET_OR_DEFAULT,
      NULL(null);

      private static final SpecialGenericSignatures.TypeSafeBarrierDescription[] $VALUES = $values();
      private final Object defaultValue;

      private TypeSafeBarrierDescription(Object var3) {
         this.defaultValue = var3;
      }

      static final class MAP_GET_OR_DEFAULT extends SpecialGenericSignatures.TypeSafeBarrierDescription {
         MAP_GET_OR_DEFAULT(String var1, int var2) {
            super(null, null);
         }
      }
   }
}
