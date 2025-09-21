package kotlin.reflect.jvm.internal.impl.builtins;

import kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;

public final class DefaultBuiltIns extends KotlinBuiltIns {
   public static final DefaultBuiltIns.Companion Companion = new DefaultBuiltIns.Companion(null);
   private static final DefaultBuiltIns Instance = new DefaultBuiltIns(false, 1, null);

   public DefaultBuiltIns() {
      this(false, 1, null);
   }

   public DefaultBuiltIns(boolean var1) {
      super(new LockBasedStorageManager("DefaultBuiltIns"));
      if (var1) {
         this.createBuiltInsModule(false);
      }
   }

   public static final DefaultBuiltIns getInstance() {
      return Companion.getInstance();
   }

   public static final class Companion {
      private Companion() {
      }

      public final DefaultBuiltIns getInstance() {
         return DefaultBuiltIns.Instance;
      }
   }
}
