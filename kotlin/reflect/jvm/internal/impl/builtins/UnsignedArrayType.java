package kotlin.reflect.jvm.internal.impl.builtins;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.Name;

public enum UnsignedArrayType {
   UBYTEARRAY,
   UINTARRAY,
   ULONGARRAY,
   USHORTARRAY;

   private static final UnsignedArrayType[] $VALUES = $values();
   private final ClassId classId;
   private final Name typeName;

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      ClassId var0 = ClassId.fromString("kotlin/UByteArray");
      Intrinsics.checkNotNullExpressionValue(var0, "fromString(\"kotlin/UByteArray\")");
      UBYTEARRAY = new UnsignedArrayType(var0);
      var0 = ClassId.fromString("kotlin/UShortArray");
      Intrinsics.checkNotNullExpressionValue(var0, "fromString(\"kotlin/UShortArray\")");
      USHORTARRAY = new UnsignedArrayType(var0);
      var0 = ClassId.fromString("kotlin/UIntArray");
      Intrinsics.checkNotNullExpressionValue(var0, "fromString(\"kotlin/UIntArray\")");
      UINTARRAY = new UnsignedArrayType(var0);
      var0 = ClassId.fromString("kotlin/ULongArray");
      Intrinsics.checkNotNullExpressionValue(var0, "fromString(\"kotlin/ULongArray\")");
      ULONGARRAY = new UnsignedArrayType(var0);
   }

   private UnsignedArrayType(ClassId var3) {
      this.classId = var3;
      Name var4 = var3.getShortClassName();
      Intrinsics.checkNotNullExpressionValue(var4, "classId.shortClassName");
      this.typeName = var4;
   }

   public final Name getTypeName() {
      return this.typeName;
   }
}
