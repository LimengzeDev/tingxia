package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.types.Variance;

public final class ProtoEnumFlags {
   public static final ProtoEnumFlags INSTANCE = new ProtoEnumFlags();

   private ProtoEnumFlags() {
   }

   public final ClassKind classKind(ProtoBuf.Class.Kind var1) {
      int var2;
      if (var1 == null) {
         var2 = -1;
      } else {
         var2 = ProtoEnumFlags.WhenMappings.$EnumSwitchMapping$3[var1.ordinal()];
      }

      ClassKind var3;
      switch (var2) {
         case 1:
            var3 = ClassKind.CLASS;
            break;
         case 2:
            var3 = ClassKind.INTERFACE;
            break;
         case 3:
            var3 = ClassKind.ENUM_CLASS;
            break;
         case 4:
            var3 = ClassKind.ENUM_ENTRY;
            break;
         case 5:
            var3 = ClassKind.ANNOTATION_CLASS;
            break;
         case 6:
         case 7:
            var3 = ClassKind.OBJECT;
            break;
         default:
            var3 = ClassKind.CLASS;
      }

      return var3;
   }

   public final Modality modality(ProtoBuf.Modality var1) {
      int var2;
      if (var1 == null) {
         var2 = -1;
      } else {
         var2 = ProtoEnumFlags.WhenMappings.$EnumSwitchMapping$0[var1.ordinal()];
      }

      Modality var3;
      if (var2 != 1) {
         if (var2 != 2) {
            if (var2 != 3) {
               if (var2 != 4) {
                  var3 = Modality.FINAL;
               } else {
                  var3 = Modality.SEALED;
               }
            } else {
               var3 = Modality.ABSTRACT;
            }
         } else {
            var3 = Modality.OPEN;
         }
      } else {
         var3 = Modality.FINAL;
      }

      return var3;
   }

   public final Variance variance(ProtoBuf.Type.Argument.Projection var1) {
      Intrinsics.checkNotNullParameter(var1, "projection");
      int var2 = ProtoEnumFlags.WhenMappings.$EnumSwitchMapping$6[var1.ordinal()];
      Variance var3;
      if (var2 != 1) {
         if (var2 != 2) {
            if (var2 != 3) {
               if (var2 != 4) {
                  throw new NoWhenBranchMatchedException();
               }

               throw new IllegalArgumentException(Intrinsics.stringPlus("Only IN, OUT and INV are supported. Actual argument: ", var1));
            }

            var3 = Variance.INVARIANT;
         } else {
            var3 = Variance.OUT_VARIANCE;
         }
      } else {
         var3 = Variance.IN_VARIANCE;
      }

      return var3;
   }

   public final Variance variance(ProtoBuf.TypeParameter.Variance var1) {
      Intrinsics.checkNotNullParameter(var1, "variance");
      int var2 = ProtoEnumFlags.WhenMappings.$EnumSwitchMapping$5[var1.ordinal()];
      Variance var3;
      if (var2 != 1) {
         if (var2 != 2) {
            if (var2 != 3) {
               throw new NoWhenBranchMatchedException();
            }

            var3 = Variance.INVARIANT;
         } else {
            var3 = Variance.OUT_VARIANCE;
         }
      } else {
         var3 = Variance.IN_VARIANCE;
      }

      return var3;
   }
}
