package kotlin.reflect.jvm.internal.impl.builtins;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.Name;

public enum UnsignedType {
   UBYTE,
   UINT,
   ULONG,
   USHORT;

   private static final UnsignedType[] $VALUES = $values();
   private final ClassId arrayClassId;
   private final ClassId classId;
   private final Name typeName;

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      ClassId var0 = ClassId.fromString("kotlin/UByte");
      Intrinsics.checkNotNullExpressionValue(var0, "fromString(\"kotlin/UByte\")");
      UBYTE = new UnsignedType(var0);
      var0 = ClassId.fromString("kotlin/UShort");
      Intrinsics.checkNotNullExpressionValue(var0, "fromString(\"kotlin/UShort\")");
      USHORT = new UnsignedType(var0);
      var0 = ClassId.fromString("kotlin/UInt");
      Intrinsics.checkNotNullExpressionValue(var0, "fromString(\"kotlin/UInt\")");
      UINT = new UnsignedType(var0);
      var0 = ClassId.fromString("kotlin/ULong");
      Intrinsics.checkNotNullExpressionValue(var0, "fromString(\"kotlin/ULong\")");
      ULONG = new UnsignedType(var0);
   }

   private UnsignedType(ClassId var3) {
      this.classId = var3;
      Name var4 = var3.getShortClassName();
      Intrinsics.checkNotNullExpressionValue(var4, "classId.shortClassName");
      this.typeName = var4;
      this.arrayClassId = new ClassId(var3.getPackageFqName(), Name.identifier(Intrinsics.stringPlus(var4.asString(), "Array")));
   }

   public final ClassId getArrayClassId() {
      return this.arrayClassId;
   }

   public final ClassId getClassId() {
      return this.classId;
   }

   public final Name getTypeName() {
      return this.typeName;
   }
}
