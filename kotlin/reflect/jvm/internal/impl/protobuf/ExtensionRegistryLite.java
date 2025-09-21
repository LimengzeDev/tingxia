package kotlin.reflect.jvm.internal.impl.protobuf;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class ExtensionRegistryLite {
   private static final ExtensionRegistryLite EMPTY = new ExtensionRegistryLite(true);
   private static volatile boolean eagerlyParseMessageSets;
   private final Map<ExtensionRegistryLite.ObjectIntPair, GeneratedMessageLite.GeneratedExtension<?, ?>> extensionsByNumber;

   ExtensionRegistryLite() {
      this.extensionsByNumber = new HashMap<>();
   }

   private ExtensionRegistryLite(boolean var1) {
      this.extensionsByNumber = Collections.emptyMap();
   }

   public static ExtensionRegistryLite getEmptyRegistry() {
      return EMPTY;
   }

   public static ExtensionRegistryLite newInstance() {
      return new ExtensionRegistryLite();
   }

   public final void add(GeneratedMessageLite.GeneratedExtension<?, ?> var1) {
      this.extensionsByNumber.put(new ExtensionRegistryLite.ObjectIntPair(var1.getContainingTypeDefaultInstance(), var1.getNumber()), var1);
   }

   public <ContainingType extends MessageLite> GeneratedMessageLite.GeneratedExtension<ContainingType, ?> findLiteExtensionByNumber(
      ContainingType var1, int var2
   ) {
      return (GeneratedMessageLite.GeneratedExtension<ContainingType, ?>)this.extensionsByNumber.get(new ExtensionRegistryLite.ObjectIntPair(var1, var2));
   }

   private static final class ObjectIntPair {
      private final int number;
      private final Object object;

      ObjectIntPair(Object var1, int var2) {
         this.object = var1;
         this.number = var2;
      }

      @Override
      public boolean equals(Object var1) {
         boolean var2 = var1 instanceof ExtensionRegistryLite.ObjectIntPair;
         boolean var3 = false;
         if (!var2) {
            return false;
         } else {
            var1 = var1;
            var2 = var3;
            if (this.object == var1.object) {
               var2 = var3;
               if (this.number == var1.number) {
                  var2 = true;
               }
            }

            return var2;
         }
      }

      @Override
      public int hashCode() {
         return System.identityHashCode(this.object) * 65535 + this.number;
      }
   }
}
