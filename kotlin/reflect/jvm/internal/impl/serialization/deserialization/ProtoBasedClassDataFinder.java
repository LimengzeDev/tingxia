package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.BinaryVersion;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import kotlin.reflect.jvm.internal.impl.name.ClassId;

public final class ProtoBasedClassDataFinder implements ClassDataFinder {
   private final Map<ClassId, ProtoBuf.Class> classIdToProto;
   private final Function1<ClassId, SourceElement> classSource;
   private final BinaryVersion metadataVersion;
   private final NameResolver nameResolver;

   public ProtoBasedClassDataFinder(
      ProtoBuf.PackageFragment var1, NameResolver var2, BinaryVersion var3, Function1<? super ClassId, ? extends SourceElement> var4
   ) {
      Intrinsics.checkNotNullParameter(var1, "proto");
      Intrinsics.checkNotNullParameter(var2, "nameResolver");
      Intrinsics.checkNotNullParameter(var3, "metadataVersion");
      Intrinsics.checkNotNullParameter(var4, "classSource");
      super();
      this.nameResolver = var2;
      this.metadataVersion = var3;
      this.classSource = var4;
      List var5 = var1.getClass_List();
      Intrinsics.checkNotNullExpressionValue(var5, "proto.class_List");
      Iterable var7 = var5;
      Map var6 = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(var7, 10)), 16));

      for (Object var9 : var7) {
         ProtoBuf.Class var8 = (ProtoBuf.Class)var9;
         var6.put(NameResolverUtilKt.getClassId(this.nameResolver, var8.getFqName()), var9);
      }

      this.classIdToProto = var6;
   }

   @Override
   public ClassData findClassData(ClassId var1) {
      Intrinsics.checkNotNullParameter(var1, "classId");
      ProtoBuf.Class var2 = this.classIdToProto.get(var1);
      return var2 == null ? null : new ClassData(this.nameResolver, var2, this.metadataVersion, this.classSource.invoke(var1));
   }

   public final Collection<ClassId> getAllClassIds() {
      return this.classIdToProto.keySet();
   }
}
