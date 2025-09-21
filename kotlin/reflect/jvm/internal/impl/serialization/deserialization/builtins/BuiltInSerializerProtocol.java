package kotlin.reflect.jvm.internal.impl.serialization.deserialization.builtins;

import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.metadata.builtins.BuiltInsProtoBuf;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;
import kotlin.reflect.jvm.internal.impl.serialization.SerializerExtensionProtocol;
import kotlin.text.StringsKt;

public final class BuiltInSerializerProtocol extends SerializerExtensionProtocol {
   public static final BuiltInSerializerProtocol INSTANCE = new BuiltInSerializerProtocol();

   private BuiltInSerializerProtocol() {
      ExtensionRegistryLite var1 = ExtensionRegistryLite.newInstance();
      BuiltInsProtoBuf.registerAllExtensions(var1);
      Unit var2 = Unit.INSTANCE;
      Intrinsics.checkNotNullExpressionValue(var1, "newInstance().apply(BuiltInsProtoBuf::registerAllExtensions)");
      GeneratedMessageLite.GeneratedExtension var9 = BuiltInsProtoBuf.packageFqName;
      Intrinsics.checkNotNullExpressionValue(var9, "packageFqName");
      GeneratedMessageLite.GeneratedExtension var13 = BuiltInsProtoBuf.constructorAnnotation;
      Intrinsics.checkNotNullExpressionValue(var13, "constructorAnnotation");
      GeneratedMessageLite.GeneratedExtension var11 = BuiltInsProtoBuf.classAnnotation;
      Intrinsics.checkNotNullExpressionValue(var11, "classAnnotation");
      GeneratedMessageLite.GeneratedExtension var10 = BuiltInsProtoBuf.functionAnnotation;
      Intrinsics.checkNotNullExpressionValue(var10, "functionAnnotation");
      GeneratedMessageLite.GeneratedExtension var4 = BuiltInsProtoBuf.propertyAnnotation;
      Intrinsics.checkNotNullExpressionValue(var4, "propertyAnnotation");
      GeneratedMessageLite.GeneratedExtension var14 = BuiltInsProtoBuf.propertyGetterAnnotation;
      Intrinsics.checkNotNullExpressionValue(var14, "propertyGetterAnnotation");
      GeneratedMessageLite.GeneratedExtension var8 = BuiltInsProtoBuf.propertySetterAnnotation;
      Intrinsics.checkNotNullExpressionValue(var8, "propertySetterAnnotation");
      GeneratedMessageLite.GeneratedExtension var5 = BuiltInsProtoBuf.enumEntryAnnotation;
      Intrinsics.checkNotNullExpressionValue(var5, "enumEntryAnnotation");
      GeneratedMessageLite.GeneratedExtension var7 = BuiltInsProtoBuf.compileTimeValue;
      Intrinsics.checkNotNullExpressionValue(var7, "compileTimeValue");
      GeneratedMessageLite.GeneratedExtension var3 = BuiltInsProtoBuf.parameterAnnotation;
      Intrinsics.checkNotNullExpressionValue(var3, "parameterAnnotation");
      GeneratedMessageLite.GeneratedExtension var6 = BuiltInsProtoBuf.typeAnnotation;
      Intrinsics.checkNotNullExpressionValue(var6, "typeAnnotation");
      GeneratedMessageLite.GeneratedExtension var12 = BuiltInsProtoBuf.typeParameterAnnotation;
      Intrinsics.checkNotNullExpressionValue(var12, "typeParameterAnnotation");
      super(var1, var9, var13, var11, var10, var4, var14, var8, var5, var7, var3, var6, var12);
   }

   private final String shortName(FqName var1) {
      String var2;
      if (var1.isRoot()) {
         var2 = "default-package";
      } else {
         var2 = var1.shortName().asString();
         Intrinsics.checkNotNullExpressionValue(var2, "fqName.shortName().asString()");
      }

      return var2;
   }

   public final String getBuiltInsFileName(FqName var1) {
      Intrinsics.checkNotNullParameter(var1, "fqName");
      return Intrinsics.stringPlus(this.shortName(var1), ".kotlin_builtins");
   }

   public final String getBuiltInsFilePath(FqName var1) {
      Intrinsics.checkNotNullParameter(var1, "fqName");
      StringBuilder var3 = new StringBuilder();
      String var2 = var1.asString();
      Intrinsics.checkNotNullExpressionValue(var2, "fqName.asString()");
      var3.append(StringsKt.replace$default(var2, '.', '/', false, 4, null));
      var3.append('/');
      var3.append(this.getBuiltInsFileName(var1));
      return var3.toString();
   }
}
