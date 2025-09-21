package kotlin.reflect.jvm.internal.impl.resolve.scopes;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

public final class DescriptorKindFilter {
   public static final DescriptorKindFilter ALL;
   private static final int ALL_KINDS_MASK;
   public static final DescriptorKindFilter CALLABLES;
   private static final int CALLABLES_MASK;
   public static final DescriptorKindFilter CLASSIFIERS;
   private static final int CLASSIFIERS_MASK;
   public static final DescriptorKindFilter.Companion Companion;
   private static final List<DescriptorKindFilter.Companion.MaskToName> DEBUG_MASK_BIT_NAMES;
   private static final List<DescriptorKindFilter.Companion.MaskToName> DEBUG_PREDEFINED_FILTERS_MASK_NAMES;
   public static final DescriptorKindFilter FUNCTIONS;
   private static final int FUNCTIONS_MASK;
   public static final DescriptorKindFilter NON_SINGLETON_CLASSIFIERS;
   private static final int NON_SINGLETON_CLASSIFIERS_MASK;
   public static final DescriptorKindFilter PACKAGES;
   private static final int PACKAGES_MASK;
   public static final DescriptorKindFilter SINGLETON_CLASSIFIERS;
   private static final int SINGLETON_CLASSIFIERS_MASK;
   public static final DescriptorKindFilter TYPE_ALIASES;
   private static final int TYPE_ALIASES_MASK;
   public static final DescriptorKindFilter VALUES;
   private static final int VALUES_MASK;
   public static final DescriptorKindFilter VARIABLES;
   private static final int VARIABLES_MASK;
   private static int nextMaskValue = 1;
   private final List<DescriptorKindExclude> excludes;
   private final int kindMask;

   static {
      Class<DescriptorKindFilter> var11 = DescriptorKindFilter.class;
      DescriptorKindFilter.Companion var10 = new DescriptorKindFilter.Companion(null);
      Companion = var10;
      int var2 = var10.nextMask();
      NON_SINGLETON_CLASSIFIERS_MASK = var2;
      int var9 = var10.nextMask();
      SINGLETON_CLASSIFIERS_MASK = var9;
      int var3 = var10.nextMask();
      TYPE_ALIASES_MASK = var3;
      int var5 = var10.nextMask();
      PACKAGES_MASK = var5;
      int var4 = var10.nextMask();
      FUNCTIONS_MASK = var4;
      int var6 = var10.nextMask();
      VARIABLES_MASK = var6;
      int var7 = var10.nextMask() - 1;
      ALL_KINDS_MASK = var7;
      int var1 = var2 | var9 | var3;
      CLASSIFIERS_MASK = var1;
      int var8 = var9 | var4 | var6;
      VALUES_MASK = var8;
      int var0 = var4 | var6;
      CALLABLES_MASK = var0;
      ALL = new DescriptorKindFilter(var7, null, 2, null);
      CALLABLES = new DescriptorKindFilter(var0, null, 2, null);
      NON_SINGLETON_CLASSIFIERS = new DescriptorKindFilter(var2, null, 2, null);
      SINGLETON_CLASSIFIERS = new DescriptorKindFilter(var9, null, 2, null);
      TYPE_ALIASES = new DescriptorKindFilter(var3, null, 2, null);
      CLASSIFIERS = new DescriptorKindFilter(var1, null, 2, null);
      PACKAGES = new DescriptorKindFilter(var5, null, 2, null);
      FUNCTIONS = new DescriptorKindFilter(var4, null, 2, null);
      VARIABLES = new DescriptorKindFilter(var6, null, 2, null);
      VALUES = new DescriptorKindFilter(var8, null, 2, null);
      Field[] var22 = var11.getFields();
      Intrinsics.checkNotNullExpressionValue(var22, "T::class.java.fields");
      Object[] var23 = var22;
      Collection var13 = new ArrayList();

      for (Object var12 : var23) {
         if (Modifier.isStatic(((Field)var12).getModifiers())) {
            var13.add(var12);
         }
      }

      Iterable var24 = (List)var13;
      Collection var40 = new ArrayList();

      for (Field var14 : var24) {
         var10 = (DescriptorKindFilter.Companion)var14.get(null);
         DescriptorKindFilter var26;
         if (var10 instanceof DescriptorKindFilter) {
            var26 = (DescriptorKindFilter)var10;
         } else {
            var26 = null;
         }

         DescriptorKindFilter.Companion.MaskToName var28;
         if (var26 != null) {
            var0 = var26.getKindMask();
            String var27 = var14.getName();
            Intrinsics.checkNotNullExpressionValue(var27, "field.name");
            var28 = new DescriptorKindFilter.Companion.MaskToName(var0, var27);
         } else {
            var28 = null;
         }

         if (var28 != null) {
            var40.add(var28);
         }
      }

      DEBUG_PREDEFINED_FILTERS_MASK_NAMES = (List<DescriptorKindFilter.Companion.MaskToName>)var40;
      Field[] var29 = var11.getFields();
      Intrinsics.checkNotNullExpressionValue(var29, "T::class.java.fields");
      Object[] var41 = var29;
      Collection var36 = new ArrayList();

      for (Object var30 : var41) {
         if (Modifier.isStatic(((Field)var30).getModifiers())) {
            var36.add(var30);
         }
      }

      Iterable var37 = (List)var36;
      Collection var31 = new ArrayList();

      for (Object var42 : var37) {
         if (Intrinsics.areEqual(((Field)var42).getType(), int.class)) {
            var31.add(var42);
         }
      }

      Iterable var32 = (List)var31;
      Collection var39 = new ArrayList();

      for (Field var45 : var32) {
         var10 = (DescriptorKindFilter.Companion)var45.get(null);
         Objects.requireNonNull(var10, "null cannot be cast to non-null type kotlin.Int");
         var1 = (Integer)var10;
         boolean var18;
         if (var1 == (-var1 & var1)) {
            var18 = true;
         } else {
            var18 = false;
         }

         DescriptorKindFilter.Companion.MaskToName var35;
         if (var18) {
            String var34 = var45.getName();
            Intrinsics.checkNotNullExpressionValue(var34, "field.name");
            var35 = new DescriptorKindFilter.Companion.MaskToName(var1, var34);
         } else {
            var35 = null;
         }

         if (var35 != null) {
            var39.add(var35);
         }
      }

      DEBUG_MASK_BIT_NAMES = (List<DescriptorKindFilter.Companion.MaskToName>)var39;
   }

   public DescriptorKindFilter(int var1, List<? extends DescriptorKindExclude> var2) {
      Intrinsics.checkNotNullParameter(var2, "excludes");
      super();
      this.excludes = var2;
      Iterator var3 = var2.iterator();

      while (var3.hasNext()) {
         var1 &= ~((DescriptorKindExclude)var3.next()).getFullyExcludedDescriptorKinds();
      }

      this.kindMask = var1;
   }

   public final boolean acceptsKinds(int var1) {
      boolean var2;
      if ((var1 & this.kindMask) != 0) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else {
         Class var3 = this.getClass();
         Class var2;
         if (var1 == null) {
            var2 = null;
         } else {
            var2 = var1.getClass();
         }

         if (!Intrinsics.areEqual(var3, var2)) {
            return false;
         } else {
            Objects.requireNonNull(var1, "null cannot be cast to non-null type org.jetbrains.kotlin.resolve.scopes.DescriptorKindFilter");
            var1 = var1;
            return !Intrinsics.areEqual(this.excludes, var1.excludes) ? false : this.kindMask == var1.kindMask;
         }
      }
   }

   public final List<DescriptorKindExclude> getExcludes() {
      return this.excludes;
   }

   public final int getKindMask() {
      return this.kindMask;
   }

   @Override
   public int hashCode() {
      return this.excludes.hashCode() * 31 + this.kindMask;
   }

   public final DescriptorKindFilter restrictedToKindsOrNull(int var1) {
      var1 &= this.kindMask;
      return var1 == 0 ? null : new DescriptorKindFilter(var1, this.excludes);
   }

   @Override
   public String toString() {
      Iterator var3 = DEBUG_PREDEFINED_FILTERS_MASK_NAMES.iterator();

      boolean var1;
      Object var2;
      do {
         if (!var3.hasNext()) {
            var2 = null;
            break;
         }

         var2 = (DescriptorKindFilter.Companion.MaskToName)var3.next();
         if (var2.getMask() == this.getKindMask()) {
            var1 = true;
         } else {
            var1 = false;
         }
      } while (!var1);

      var2 = var2;
      String var6;
      if (var2 == null) {
         var6 = null;
      } else {
         var6 = var2.getName();
      }

      String var11 = var6;
      if (var6 == null) {
         Iterable var7 = DEBUG_MASK_BIT_NAMES;
         Collection var12 = new ArrayList();

         for (DescriptorKindFilter.Companion.MaskToName var8 : var7) {
            String var9;
            if (this.acceptsKinds(var8.getMask())) {
               var9 = var8.getName();
            } else {
               var9 = null;
            }

            if (var9 != null) {
               var12.add(var9);
            }
         }

         var11 = CollectionsKt.joinToString$default((List)var12, " | ", null, null, 0, null, null, 62, null);
      }

      StringBuilder var10 = new StringBuilder();
      var10.append("DescriptorKindFilter(");
      var10.append(var11);
      var10.append(", ");
      var10.append(this.excludes);
      var10.append(')');
      return var10.toString();
   }

   public static final class Companion {
      private Companion() {
      }

      private final int nextMask() {
         int var1 = DescriptorKindFilter.nextMaskValue;
         DescriptorKindFilter.Companion var2 = DescriptorKindFilter.Companion;
         DescriptorKindFilter.nextMaskValue = DescriptorKindFilter.nextMaskValue << 1;
         return var1;
      }

      public final int getALL_KINDS_MASK() {
         return DescriptorKindFilter.ALL_KINDS_MASK;
      }

      public final int getCLASSIFIERS_MASK() {
         return DescriptorKindFilter.CLASSIFIERS_MASK;
      }

      public final int getFUNCTIONS_MASK() {
         return DescriptorKindFilter.FUNCTIONS_MASK;
      }

      public final int getNON_SINGLETON_CLASSIFIERS_MASK() {
         return DescriptorKindFilter.NON_SINGLETON_CLASSIFIERS_MASK;
      }

      public final int getPACKAGES_MASK() {
         return DescriptorKindFilter.PACKAGES_MASK;
      }

      public final int getSINGLETON_CLASSIFIERS_MASK() {
         return DescriptorKindFilter.SINGLETON_CLASSIFIERS_MASK;
      }

      public final int getTYPE_ALIASES_MASK() {
         return DescriptorKindFilter.TYPE_ALIASES_MASK;
      }

      public final int getVARIABLES_MASK() {
         return DescriptorKindFilter.VARIABLES_MASK;
      }

      private static final class MaskToName {
         private final int mask;
         private final String name;

         public MaskToName(int var1, String var2) {
            Intrinsics.checkNotNullParameter(var2, "name");
            super();
            this.mask = var1;
            this.name = var2;
         }

         public final int getMask() {
            return this.mask;
         }

         public final String getName() {
            return this.name;
         }
      }
   }
}
