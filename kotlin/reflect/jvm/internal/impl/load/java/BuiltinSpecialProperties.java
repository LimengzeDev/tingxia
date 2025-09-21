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
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;

public final class BuiltinSpecialProperties {
   private static final Map<Name, List<Name>> GETTER_JVM_NAME_TO_PROPERTIES_SHORT_NAME_MAP;
   public static final BuiltinSpecialProperties INSTANCE = new BuiltinSpecialProperties();
   private static final Map<FqName, Name> PROPERTY_FQ_NAME_TO_JVM_GETTER_NAME_MAP;
   private static final Set<FqName> SPECIAL_FQ_NAMES;
   private static final Set<Name> SPECIAL_SHORT_NAMES;

   static {
      Map var0 = MapsKt.mapOf(
         new Pair[]{
            TuplesKt.to(BuiltinSpecialPropertiesKt.access$childSafe(StandardNames.FqNames._enum, "name"), Name.identifier("name")),
            TuplesKt.to(BuiltinSpecialPropertiesKt.access$childSafe(StandardNames.FqNames._enum, "ordinal"), Name.identifier("ordinal")),
            TuplesKt.to(BuiltinSpecialPropertiesKt.access$child(StandardNames.FqNames.collection, "size"), Name.identifier("size")),
            TuplesKt.to(BuiltinSpecialPropertiesKt.access$child(StandardNames.FqNames.map, "size"), Name.identifier("size")),
            TuplesKt.to(BuiltinSpecialPropertiesKt.access$childSafe(StandardNames.FqNames.charSequence, "length"), Name.identifier("length")),
            TuplesKt.to(BuiltinSpecialPropertiesKt.access$child(StandardNames.FqNames.map, "keys"), Name.identifier("keySet")),
            TuplesKt.to(BuiltinSpecialPropertiesKt.access$child(StandardNames.FqNames.map, "values"), Name.identifier("values")),
            TuplesKt.to(BuiltinSpecialPropertiesKt.access$child(StandardNames.FqNames.map, "entries"), Name.identifier("entrySet"))
         }
      );
      PROPERTY_FQ_NAME_TO_JVM_GETTER_NAME_MAP = var0;
      Iterable var1 = var0.entrySet();
      Collection var6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(var1, 10));

      for (Entry var11 : var1) {
         var6.add(new Pair<>(((FqName)var11.getKey()).shortName(), var11.getValue()));
      }

      Iterable var7 = (List)var6;
      Map var15 = new LinkedHashMap();

      for (Pair var4 : var7) {
         Name var5 = (Name)var4.getSecond();
         var1 = (Iterable)var15.get(var5);
         Object var8 = var1;
         if (var1 == null) {
            var8 = new ArrayList();
            var15.put(var5, var8);
         }

         ((List)var8).add((Name)var4.getFirst());
      }

      GETTER_JVM_NAME_TO_PROPERTIES_SHORT_NAME_MAP = var15;
      Set var9 = PROPERTY_FQ_NAME_TO_JVM_GETTER_NAME_MAP.keySet();
      SPECIAL_FQ_NAMES = var9;
      var1 = var9;
      Collection var10 = new ArrayList(CollectionsKt.collectionSizeOrDefault(var1, 10));
      Iterator var14 = var1.iterator();

      while (var14.hasNext()) {
         var10.add(((FqName)var14.next()).shortName());
      }

      SPECIAL_SHORT_NAMES = CollectionsKt.toSet(var10);
   }

   private BuiltinSpecialProperties() {
   }

   public final Map<FqName, Name> getPROPERTY_FQ_NAME_TO_JVM_GETTER_NAME_MAP() {
      return PROPERTY_FQ_NAME_TO_JVM_GETTER_NAME_MAP;
   }

   public final List<Name> getPropertyNameCandidatesBySpecialGetterName(Name var1) {
      Intrinsics.checkNotNullParameter(var1, "name1");
      List var2 = GETTER_JVM_NAME_TO_PROPERTIES_SHORT_NAME_MAP.get(var1);
      List var3 = var2;
      if (var2 == null) {
         var3 = CollectionsKt.emptyList();
      }

      return var3;
   }

   public final Set<FqName> getSPECIAL_FQ_NAMES() {
      return SPECIAL_FQ_NAMES;
   }

   public final Set<Name> getSPECIAL_SHORT_NAMES() {
      return SPECIAL_SHORT_NAMES;
   }
}
