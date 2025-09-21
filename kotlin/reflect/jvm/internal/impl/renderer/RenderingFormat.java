package kotlin.reflect.jvm.internal.impl.renderer;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

public enum RenderingFormat {
   HTML,
   PLAIN;
   private static final RenderingFormat[] $VALUES = $values();

   private RenderingFormat() {
   }

   public abstract String escape(String var1);

   static final class HTML extends RenderingFormat {
      HTML(String var1, int var2) {
         super(null);
      }

      @Override
      public String escape(String var1) {
         Intrinsics.checkNotNullParameter(var1, "string");
         return StringsKt.replace$default(StringsKt.replace$default(var1, "<", "&lt;", false, 4, null), ">", "&gt;", false, 4, null);
      }
   }

   static final class PLAIN extends RenderingFormat {
      PLAIN(String var1, int var2) {
         super(null);
      }

      @Override
      public String escape(String var1) {
         Intrinsics.checkNotNullParameter(var1, "string");
         return var1;
      }
   }
}
