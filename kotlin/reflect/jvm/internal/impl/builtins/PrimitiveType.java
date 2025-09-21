package kotlin.reflect.jvm.internal.impl.builtins;

import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;

public enum PrimitiveType {
   BOOLEAN("Boolean"),
   BYTE,
   CHAR,
   DOUBLE,
   FLOAT,
   INT,
   LONG,
   SHORT;

   private static final PrimitiveType[] $VALUES = $values();
   public static final PrimitiveType.Companion Companion = new PrimitiveType.Companion(null);
   public static final Set<PrimitiveType> NUMBER_TYPES;
   private final Lazy arrayTypeFqName$delegate;
   private final Name arrayTypeName;
   private final Lazy typeFqName$delegate;
   private final Name typeName;

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      PrimitiveType var3 = new PrimitiveType("Char");
      CHAR = var3;
      PrimitiveType var1 = new PrimitiveType("Byte");
      BYTE = var1;
      PrimitiveType var5 = new PrimitiveType("Short");
      SHORT = var5;
      PrimitiveType var4 = new PrimitiveType("Int");
      INT = var4;
      PrimitiveType var2 = new PrimitiveType("Float");
      FLOAT = var2;
      PrimitiveType var6 = new PrimitiveType("Long");
      LONG = var6;
      PrimitiveType var0 = new PrimitiveType("Double");
      DOUBLE = var0;
      NUMBER_TYPES = SetsKt.setOf(new PrimitiveType[]{var3, var1, var5, var4, var2, var6, var0});
   }

   private PrimitiveType(String var3) {
      Name var4 = Name.identifier(var3);
      Intrinsics.checkNotNullExpressionValue(var4, "identifier(typeName)");
      this.typeName = var4;
      Name var5 = Name.identifier(Intrinsics.stringPlus(var3, "Array"));
      Intrinsics.checkNotNullExpressionValue(var5, "identifier(\"${typeName}Array\")");
      this.arrayTypeName = var5;
      this.typeFqName$delegate = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0)(new Function0<FqName>(this) {
         final PrimitiveType this$0;

         {
            this.this$0 = var1;
         }

         public final FqName invoke() {
            FqName var1 = StandardNames.BUILT_INS_PACKAGE_FQ_NAME.child(this.this$0.getTypeName());
            Intrinsics.checkNotNullExpressionValue(var1, "BUILT_INS_PACKAGE_FQ_NAME.child(this.typeName)");
            return var1;
         }
      }));
      this.arrayTypeFqName$delegate = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0)(new Function0<FqName>(this) {
         final PrimitiveType this$0;

         {
            this.this$0 = var1;
         }

         public final FqName invoke() {
            FqName var1 = StandardNames.BUILT_INS_PACKAGE_FQ_NAME.child(this.this$0.getArrayTypeName());
            Intrinsics.checkNotNullExpressionValue(var1, "BUILT_INS_PACKAGE_FQ_NAME.child(arrayTypeName)");
            return var1;
         }
      }));
   }

   public final FqName getArrayTypeFqName() {
      return (FqName)this.arrayTypeFqName$delegate.getValue();
   }

   public final Name getArrayTypeName() {
      return this.arrayTypeName;
   }

   public final FqName getTypeFqName() {
      return (FqName)this.typeFqName$delegate.getValue();
   }

   public final Name getTypeName() {
      return this.typeName;
   }

   public static final class Companion {
      private Companion() {
      }
   }
}
