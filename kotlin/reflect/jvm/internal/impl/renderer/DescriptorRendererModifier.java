package kotlin.reflect.jvm.internal.impl.renderer;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Set;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;

public enum DescriptorRendererModifier {
   ACTUAL(true),
   ANNOTATIONS(false),
   CONST(true),
   DATA(true),
   EXPECT(true),
   FUN(true),
   INLINE(true),
   INNER(true),
   LATEINIT(true),
   MEMBER_KIND(true),
   MODALITY(true),
   OVERRIDE(true),
   VALUE(true),
   VISIBILITY(true);

   private static final DescriptorRendererModifier[] $VALUES = $values();
   public static final Set<DescriptorRendererModifier> ALL;
   public static final Set<DescriptorRendererModifier> ALL_EXCEPT_ANNOTATIONS;
   public static final DescriptorRendererModifier.Companion Companion = new DescriptorRendererModifier.Companion(null);
   private final boolean includeByDefault;

   static {
      int var0 = 0;
      DescriptorRendererModifier[] var4 = values();
      Collection var2 = new ArrayList();

      for (int var1 = var4.length; var0 < var1; var0++) {
         DescriptorRendererModifier var3 = var4[var0];
         if (var3.getIncludeByDefault()) {
            var2.add(var3);
         }
      }

      ALL_EXCEPT_ANNOTATIONS = CollectionsKt.toSet(var2);
      ALL = ArraysKt.toSet(values());
   }

   private DescriptorRendererModifier(boolean var3) {
      this.includeByDefault = var3;
   }

   public final boolean getIncludeByDefault() {
      return this.includeByDefault;
   }

   public static final class Companion {
      private Companion() {
      }
   }
}
