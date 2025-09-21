package kotlin.reflect.jvm.internal.impl.metadata.deserialization;

import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.protobuf.Internal;

public class Flags {
   public static final Flags.FlagField<ProtoBuf.Class.Kind> CLASS_KIND;
   public static final Flags.BooleanFlagField DECLARES_DEFAULT_VALUE;
   public static final Flags.BooleanFlagField HAS_ANNOTATIONS;
   public static final Flags.BooleanFlagField HAS_CONSTANT;
   public static final Flags.BooleanFlagField HAS_GETTER;
   public static final Flags.BooleanFlagField HAS_SETTER;
   public static final Flags.BooleanFlagField IS_CONST;
   public static final Flags.BooleanFlagField IS_CONSTRUCTOR_WITH_NON_STABLE_PARAMETER_NAMES;
   public static final Flags.BooleanFlagField IS_CROSSINLINE;
   public static final Flags.BooleanFlagField IS_DATA;
   public static final Flags.BooleanFlagField IS_DELEGATED;
   public static final Flags.BooleanFlagField IS_EXPECT_CLASS;
   public static final Flags.BooleanFlagField IS_EXPECT_FUNCTION;
   public static final Flags.BooleanFlagField IS_EXPECT_PROPERTY;
   public static final Flags.BooleanFlagField IS_EXTERNAL_ACCESSOR;
   public static final Flags.BooleanFlagField IS_EXTERNAL_CLASS;
   public static final Flags.BooleanFlagField IS_EXTERNAL_FUNCTION;
   public static final Flags.BooleanFlagField IS_EXTERNAL_PROPERTY;
   public static final Flags.BooleanFlagField IS_FUNCTION_WITH_NON_STABLE_PARAMETER_NAMES;
   public static final Flags.BooleanFlagField IS_FUN_INTERFACE;
   public static final Flags.BooleanFlagField IS_INFIX;
   public static final Flags.BooleanFlagField IS_INLINE;
   public static final Flags.BooleanFlagField IS_INLINE_ACCESSOR;
   public static final Flags.BooleanFlagField IS_INLINE_CLASS;
   public static final Flags.BooleanFlagField IS_INNER;
   public static final Flags.BooleanFlagField IS_LATEINIT;
   public static final Flags.BooleanFlagField IS_NEGATED;
   public static final Flags.BooleanFlagField IS_NOINLINE;
   public static final Flags.BooleanFlagField IS_NOT_DEFAULT;
   public static final Flags.BooleanFlagField IS_NULL_CHECK_PREDICATE;
   public static final Flags.BooleanFlagField IS_OPERATOR;
   public static final Flags.BooleanFlagField IS_SECONDARY;
   public static final Flags.BooleanFlagField IS_SUSPEND;
   public static final Flags.BooleanFlagField IS_TAILREC;
   public static final Flags.BooleanFlagField IS_UNSIGNED = Flags.FlagField.booleanFirst();
   public static final Flags.BooleanFlagField IS_VAR;
   public static final Flags.FlagField<ProtoBuf.MemberKind> MEMBER_KIND;
   public static final Flags.FlagField<ProtoBuf.Modality> MODALITY;
   public static final Flags.BooleanFlagField SUSPEND_TYPE = Flags.FlagField.booleanFirst();
   public static final Flags.FlagField<ProtoBuf.Visibility> VISIBILITY;

   static {
      Flags.BooleanFlagField var1 = Flags.FlagField.booleanFirst();
      HAS_ANNOTATIONS = var1;
      Flags.FlagField var2 = Flags.FlagField.after(var1, ProtoBuf.Visibility.values());
      VISIBILITY = var2;
      Flags.FlagField var0 = Flags.FlagField.after(var2, ProtoBuf.Modality.values());
      MODALITY = var0;
      Flags.FlagField var3 = Flags.FlagField.after(var0, ProtoBuf.Class.Kind.values());
      CLASS_KIND = var3;
      Flags.BooleanFlagField var19 = Flags.FlagField.booleanAfter(var3);
      IS_INNER = var19;
      Flags.BooleanFlagField var20 = Flags.FlagField.booleanAfter(var19);
      IS_DATA = var20;
      Flags.BooleanFlagField var21 = Flags.FlagField.booleanAfter(var20);
      IS_EXTERNAL_CLASS = var21;
      Flags.BooleanFlagField var22 = Flags.FlagField.booleanAfter(var21);
      IS_EXPECT_CLASS = var22;
      Flags.BooleanFlagField var23 = Flags.FlagField.booleanAfter(var22);
      IS_INLINE_CLASS = var23;
      IS_FUN_INTERFACE = Flags.FlagField.booleanAfter(var23);
      Flags.BooleanFlagField var9 = Flags.FlagField.booleanAfter(var2);
      IS_SECONDARY = var9;
      IS_CONSTRUCTOR_WITH_NON_STABLE_PARAMETER_NAMES = Flags.FlagField.booleanAfter(var9);
      var2 = Flags.FlagField.after(var0, ProtoBuf.MemberKind.values());
      MEMBER_KIND = var2;
      Flags.BooleanFlagField var24 = Flags.FlagField.booleanAfter(var2);
      IS_OPERATOR = var24;
      Flags.BooleanFlagField var25 = Flags.FlagField.booleanAfter(var24);
      IS_INFIX = var25;
      Flags.BooleanFlagField var26 = Flags.FlagField.booleanAfter(var25);
      IS_INLINE = var26;
      Flags.BooleanFlagField var27 = Flags.FlagField.booleanAfter(var26);
      IS_TAILREC = var27;
      Flags.BooleanFlagField var28 = Flags.FlagField.booleanAfter(var27);
      IS_EXTERNAL_FUNCTION = var28;
      Flags.BooleanFlagField var29 = Flags.FlagField.booleanAfter(var28);
      IS_SUSPEND = var29;
      Flags.BooleanFlagField var30 = Flags.FlagField.booleanAfter(var29);
      IS_EXPECT_FUNCTION = var30;
      IS_FUNCTION_WITH_NON_STABLE_PARAMETER_NAMES = Flags.FlagField.booleanAfter(var30);
      Flags.BooleanFlagField var11 = Flags.FlagField.booleanAfter(var2);
      IS_VAR = var11;
      Flags.BooleanFlagField var12 = Flags.FlagField.booleanAfter(var11);
      HAS_GETTER = var12;
      Flags.BooleanFlagField var13 = Flags.FlagField.booleanAfter(var12);
      HAS_SETTER = var13;
      Flags.BooleanFlagField var14 = Flags.FlagField.booleanAfter(var13);
      IS_CONST = var14;
      Flags.BooleanFlagField var15 = Flags.FlagField.booleanAfter(var14);
      IS_LATEINIT = var15;
      Flags.BooleanFlagField var16 = Flags.FlagField.booleanAfter(var15);
      HAS_CONSTANT = var16;
      Flags.BooleanFlagField var17 = Flags.FlagField.booleanAfter(var16);
      IS_EXTERNAL_PROPERTY = var17;
      Flags.BooleanFlagField var18 = Flags.FlagField.booleanAfter(var17);
      IS_DELEGATED = var18;
      IS_EXPECT_PROPERTY = Flags.FlagField.booleanAfter(var18);
      var1 = Flags.FlagField.booleanAfter(var1);
      DECLARES_DEFAULT_VALUE = var1;
      var1 = Flags.FlagField.booleanAfter(var1);
      IS_CROSSINLINE = var1;
      IS_NOINLINE = Flags.FlagField.booleanAfter(var1);
      Flags.BooleanFlagField var4 = Flags.FlagField.booleanAfter(var0);
      IS_NOT_DEFAULT = var4;
      Flags.BooleanFlagField var5 = Flags.FlagField.booleanAfter(var4);
      IS_EXTERNAL_ACCESSOR = var5;
      IS_INLINE_ACCESSOR = Flags.FlagField.booleanAfter(var5);
      Flags.BooleanFlagField var6 = Flags.FlagField.booleanFirst();
      IS_NEGATED = var6;
      IS_NULL_CHECK_PREDICATE = Flags.FlagField.booleanAfter(var6);
   }

   public static int getAccessorFlags(boolean var0, ProtoBuf.Visibility var1, ProtoBuf.Modality var2, boolean var3, boolean var4, boolean var5) {
      if (var1 == null) {
         $$$reportNull$$$0(10);
      }

      if (var2 == null) {
         $$$reportNull$$$0(11);
      }

      return HAS_ANNOTATIONS.toFlags(var0)
         | MODALITY.toFlags(var2)
         | VISIBILITY.toFlags(var1)
         | IS_NOT_DEFAULT.toFlags(var3)
         | IS_EXTERNAL_ACCESSOR.toFlags(var4)
         | IS_INLINE_ACCESSOR.toFlags(var5);
   }

   public static class BooleanFlagField extends Flags.FlagField<Boolean> {
      public BooleanFlagField(int var1) {
         super(var1, 1);
      }

      public Boolean get(int var1) {
         int var2 = this.offset;
         boolean var3 = true;
         if ((var1 & 1 << var2) == 0) {
            var3 = false;
         }

         Boolean var4 = var3;
         if (var4 == null) {
            $$$reportNull$$$0(0);
         }

         return var4;
      }

      public int toFlags(Boolean var1) {
         int var2;
         if (var1) {
            var2 = 1 << this.offset;
         } else {
            var2 = 0;
         }

         return var2;
      }
   }

   private static class EnumLiteFlagField<E extends Internal.EnumLite> extends Flags.FlagField<E> {
      private final E[] values;

      public EnumLiteFlagField(int var1, E[] var2) {
         super(var1, bitWidth(var2));
         this.values = (E[])var2;
      }

      private static <E> int bitWidth(E[] var0) {
         if (var0 == null) {
            $$$reportNull$$$0(0);
         }

         int var2 = var0.length - 1;
         if (var2 == 0) {
            return 1;
         } else {
            for (int var1 = 31; var1 >= 0; var1--) {
               if ((1 << var1 & var2) != 0) {
                  return var1 + 1;
               }
            }

            StringBuilder var3 = new StringBuilder();
            var3.append("Empty enum: ");
            var3.append(var0.getClass());
            throw new IllegalStateException(var3.toString());
         }
      }

      public E get(int var1) {
         int var5 = this.bitWidth;
         int var6 = this.offset;
         int var3 = this.offset;

         for (Internal.EnumLite var8 : this.values) {
            if (var8.getNumber() == (var1 & (1 << var5) - 1 << var6) >> var3) {
               return (E)var8;
            }
         }

         return null;
      }

      public int toFlags(E var1) {
         return var1.getNumber() << this.offset;
      }
   }

   public abstract static class FlagField<E> {
      public final int bitWidth;
      public final int offset;

      private FlagField(int var1, int var2) {
         this.offset = var1;
         this.bitWidth = var2;
      }

      public static <E extends Internal.EnumLite> Flags.FlagField<E> after(Flags.FlagField<?> var0, E[] var1) {
         return new Flags.EnumLiteFlagField<>(var0.offset + var0.bitWidth, (E[])var1);
      }

      public static Flags.BooleanFlagField booleanAfter(Flags.FlagField<?> var0) {
         return new Flags.BooleanFlagField(var0.offset + var0.bitWidth);
      }

      public static Flags.BooleanFlagField booleanFirst() {
         return new Flags.BooleanFlagField(0);
      }

      public abstract E get(int var1);

      public abstract int toFlags(E var1);
   }
}
