package kotlin.reflect.jvm.internal.impl.builtins.jvm;

import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.deserialization.PlatformDependentDeclarationFilter;
import kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;

final class FallbackBuiltIns extends KotlinBuiltIns {
   public static final FallbackBuiltIns.Companion Companion = new FallbackBuiltIns.Companion(null);
   private static final KotlinBuiltIns Instance = new FallbackBuiltIns();

   private FallbackBuiltIns() {
      super(new LockBasedStorageManager("FallbackBuiltIns"));
      this.createBuiltInsModule(true);
   }

   protected PlatformDependentDeclarationFilter.All getPlatformDependentDeclarationFilter() {
      return PlatformDependentDeclarationFilter.All.INSTANCE;
   }

   public static final class Companion {
      private Companion() {
      }

      public final KotlinBuiltIns getInstance() {
         return FallbackBuiltIns.Instance;
      }
   }
}
