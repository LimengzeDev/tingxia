package kotlin.reflect.jvm.internal.impl.resolve.jvm;

import java.util.EnumMap;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import kotlin.reflect.jvm.internal.impl.name.FqName;

public enum JvmPrimitiveType {
   BOOLEAN,
   BYTE,
   CHAR,
   DOUBLE,
   FLOAT,
   INT,
   LONG,
   SHORT;

   private static final JvmPrimitiveType[] $VALUES;
   private static final Map<String, JvmPrimitiveType> TYPE_BY_DESC = new HashMap<>();
   private static final Map<String, JvmPrimitiveType> TYPE_BY_NAME = new HashMap<>();
   private static final Map<PrimitiveType, JvmPrimitiveType> TYPE_BY_PRIMITIVE_TYPE = new EnumMap<>(PrimitiveType.class);
   private static final Set<FqName> WRAPPERS_CLASS_NAMES = new HashSet<>();
   private final String desc;
   private final String name;
   private final PrimitiveType primitiveType;
   private final FqName wrapperFqName;

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      JvmPrimitiveType var8 = new JvmPrimitiveType(PrimitiveType.BOOLEAN, "boolean", "Z", "java.lang.Boolean");
      BOOLEAN = var8;
      JvmPrimitiveType var5 = new JvmPrimitiveType(PrimitiveType.CHAR, "char", "C", "java.lang.Character");
      CHAR = var5;
      JvmPrimitiveType var7 = new JvmPrimitiveType(PrimitiveType.BYTE, "byte", "B", "java.lang.Byte");
      BYTE = var7;
      JvmPrimitiveType var6 = new JvmPrimitiveType(PrimitiveType.SHORT, "short", "S", "java.lang.Short");
      SHORT = var6;
      JvmPrimitiveType var9 = new JvmPrimitiveType(PrimitiveType.INT, "int", "I", "java.lang.Integer");
      INT = var9;
      JvmPrimitiveType var2 = new JvmPrimitiveType(PrimitiveType.FLOAT, "float", "F", "java.lang.Float");
      FLOAT = var2;
      JvmPrimitiveType var4 = new JvmPrimitiveType(PrimitiveType.LONG, "long", "J", "java.lang.Long");
      LONG = var4;
      JvmPrimitiveType var3 = new JvmPrimitiveType(PrimitiveType.DOUBLE, "double", "D", "java.lang.Double");
      DOUBLE = var3;
      int var0 = 0;
      $VALUES = new JvmPrimitiveType[]{var8, var5, var7, var6, var9, var2, var4, var3};
      JvmPrimitiveType[] var10 = values();

      for (int var1 = var10.length; var0 < var1; var0++) {
         var3 = var10[var0];
         WRAPPERS_CLASS_NAMES.add(var3.getWrapperFqName());
         TYPE_BY_NAME.put(var3.getJavaKeywordName(), var3);
         TYPE_BY_PRIMITIVE_TYPE.put(var3.getPrimitiveType(), var3);
         TYPE_BY_DESC.put(var3.getDesc(), var3);
      }
   }

   private JvmPrimitiveType(PrimitiveType var3, String var4, String var5, String var6) {
      if (var3 == null) {
         $$$reportNull$$$0(6);
      }

      if (var4 == null) {
         $$$reportNull$$$0(7);
      }

      if (var5 == null) {
         $$$reportNull$$$0(8);
      }

      if (var6 == null) {
         $$$reportNull$$$0(9);
      }

      super(var1, var2);
      this.primitiveType = var3;
      this.name = var4;
      this.desc = var5;
      this.wrapperFqName = new FqName(var6);
   }

   public static JvmPrimitiveType get(String var0) {
      if (var0 == null) {
         $$$reportNull$$$0(1);
      }

      JvmPrimitiveType var1 = TYPE_BY_NAME.get(var0);
      if (var1 != null) {
         if (var1 == null) {
            $$$reportNull$$$0(2);
         }

         return var1;
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append("Non-primitive type name passed: ");
         var2.append(var0);
         throw new AssertionError(var2.toString());
      }
   }

   public static JvmPrimitiveType get(PrimitiveType var0) {
      if (var0 == null) {
         $$$reportNull$$$0(3);
      }

      JvmPrimitiveType var1 = TYPE_BY_PRIMITIVE_TYPE.get(var0);
      if (var1 == null) {
         $$$reportNull$$$0(4);
      }

      return var1;
   }

   public String getDesc() {
      String var1 = this.desc;
      if (var1 == null) {
         $$$reportNull$$$0(12);
      }

      return var1;
   }

   public String getJavaKeywordName() {
      String var1 = this.name;
      if (var1 == null) {
         $$$reportNull$$$0(11);
      }

      return var1;
   }

   public PrimitiveType getPrimitiveType() {
      PrimitiveType var1 = this.primitiveType;
      if (var1 == null) {
         $$$reportNull$$$0(10);
      }

      return var1;
   }

   public FqName getWrapperFqName() {
      FqName var1 = this.wrapperFqName;
      if (var1 == null) {
         $$$reportNull$$$0(13);
      }

      return var1;
   }
}
