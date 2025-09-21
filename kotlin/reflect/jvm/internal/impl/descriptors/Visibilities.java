package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.Map;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

public final class Visibilities {
   private static final Visibilities.Public DEFAULT_VISIBILITY = Visibilities.Public.INSTANCE;
   public static final Visibilities INSTANCE = new Visibilities();
   private static final Map<Visibility, Integer> ORDERED_VISIBILITIES;

   static {
      Map var0 = MapsKt.createMapBuilder();
      Visibilities.PrivateToThis var2 = Visibilities.PrivateToThis.INSTANCE;
      Integer var1 = 0;
      var0.put(var2, var1);
      var0.put(Visibilities.Private.INSTANCE, var1);
      Visibilities.Internal var3 = Visibilities.Internal.INSTANCE;
      Integer var4 = 1;
      var0.put(var3, var4);
      var0.put(Visibilities.Protected.INSTANCE, var4);
      var0.put(Visibilities.Public.INSTANCE, 2);
      ORDERED_VISIBILITIES = MapsKt.build(var0);
   }

   private Visibilities() {
   }

   public final Integer compareLocal$compiler_common(Visibility var1, Visibility var2) {
      Intrinsics.checkNotNullParameter(var1, "first");
      Intrinsics.checkNotNullParameter(var2, "second");
      if (var1 == var2) {
         return 0;
      } else {
         Map var3 = ORDERED_VISIBILITIES;
         Integer var4 = (Integer)var3.get(var1);
         Integer var6 = (Integer)var3.get(var2);
         Integer var5;
         if (var4 != null && var6 != null && !Intrinsics.areEqual(var4, var6)) {
            var5 = var4 - var6;
         } else {
            var5 = (Integer)null;
         }

         return var5;
      }
   }

   public final boolean isPrivate(Visibility var1) {
      Intrinsics.checkNotNullParameter(var1, "visibility");
      boolean var2;
      if (var1 != Visibilities.Private.INSTANCE && var1 != Visibilities.PrivateToThis.INSTANCE) {
         var2 = false;
      } else {
         var2 = true;
      }

      return var2;
   }

   public static final class Inherited extends Visibility {
      public static final Visibilities.Inherited INSTANCE = new Visibilities.Inherited();

      private Inherited() {
         super("inherited", false);
      }
   }

   public static final class Internal extends Visibility {
      public static final Visibilities.Internal INSTANCE = new Visibilities.Internal();

      private Internal() {
         super("internal", false);
      }
   }

   public static final class InvisibleFake extends Visibility {
      public static final Visibilities.InvisibleFake INSTANCE = new Visibilities.InvisibleFake();

      private InvisibleFake() {
         super("invisible_fake", false);
      }
   }

   public static final class Local extends Visibility {
      public static final Visibilities.Local INSTANCE = new Visibilities.Local();

      private Local() {
         super("local", false);
      }
   }

   public static final class Private extends Visibility {
      public static final Visibilities.Private INSTANCE = new Visibilities.Private();

      private Private() {
         super("private", false);
      }
   }

   public static final class PrivateToThis extends Visibility {
      public static final Visibilities.PrivateToThis INSTANCE = new Visibilities.PrivateToThis();

      private PrivateToThis() {
         super("private_to_this", false);
      }

      @Override
      public String getInternalDisplayName() {
         return "private/*private to this*/";
      }
   }

   public static final class Protected extends Visibility {
      public static final Visibilities.Protected INSTANCE = new Visibilities.Protected();

      private Protected() {
         super("protected", true);
      }
   }

   public static final class Public extends Visibility {
      public static final Visibilities.Public INSTANCE = new Visibilities.Public();

      private Public() {
         super("public", true);
      }
   }

   public static final class Unknown extends Visibility {
      public static final Visibilities.Unknown INSTANCE = new Visibilities.Unknown();

      private Unknown() {
         super("unknown", false);
      }
   }
}
