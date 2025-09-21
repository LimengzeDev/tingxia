package kotlin.reflect.jvm.internal.impl.load.kotlin;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.types.RawTypeImpl;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.FlexibleTypeDeserializer;
import kotlin.reflect.jvm.internal.impl.types.ErrorUtils;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;

public final class JavaFlexibleTypeDeserializer implements FlexibleTypeDeserializer {
   public static final JavaFlexibleTypeDeserializer INSTANCE = new JavaFlexibleTypeDeserializer();

   private JavaFlexibleTypeDeserializer() {
   }

   @Override
   public KotlinType create(ProtoBuf.Type var1, String var2, SimpleType var3, SimpleType var4) {
      Intrinsics.checkNotNullParameter(var1, "proto");
      Intrinsics.checkNotNullParameter(var2, "flexibleId");
      Intrinsics.checkNotNullParameter(var3, "lowerBound");
      Intrinsics.checkNotNullParameter(var4, "upperBound");
      if (!Intrinsics.areEqual(var2, "kotlin.jvm.PlatformType")) {
         StringBuilder var6 = new StringBuilder();
         var6.append("Error java flexible type with id: ");
         var6.append(var2);
         var6.append(". (");
         var6.append(var3);
         var6.append("..");
         var6.append(var4);
         var6.append(')');
         SimpleType var7 = ErrorUtils.createErrorType(var6.toString());
         Intrinsics.checkNotNullExpressionValue(var7, "createErrorType(\"Error java flexible type with id: $flexibleId. ($lowerBound..$upperBound)\")");
         return var7;
      } else if (var1.hasExtension(JvmProtoBuf.isRaw)) {
         return new RawTypeImpl(var3, var4);
      } else {
         KotlinTypeFactory var5 = KotlinTypeFactory.INSTANCE;
         return KotlinTypeFactory.flexibleType(var3, var4);
      }
   }
}
