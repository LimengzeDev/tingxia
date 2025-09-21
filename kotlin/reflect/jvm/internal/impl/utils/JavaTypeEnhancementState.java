package kotlin.reflect.jvm.internal.impl.utils;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Map.Entry;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

public final class JavaTypeEnhancementState {
   public static final JavaTypeEnhancementState.Companion Companion = new JavaTypeEnhancementState.Companion(null);
   public static final JavaTypeEnhancementState DEFAULT = new JavaTypeEnhancementState(ReportLevel.WARN, null, MapsKt.emptyMap(), false, null, 24, null);
   public static final ReportLevel DEFAULT_REPORT_LEVEL_FOR_JSPECIFY = ReportLevel.WARN;
   public static final JavaTypeEnhancementState DISABLED_JSR_305 = new JavaTypeEnhancementState(
      ReportLevel.IGNORE, ReportLevel.IGNORE, MapsKt.emptyMap(), false, null, 24, null
   );
   public static final JavaTypeEnhancementState STRICT = new JavaTypeEnhancementState(
      ReportLevel.STRICT, ReportLevel.STRICT, MapsKt.emptyMap(), false, null, 24, null
   );
   private final Lazy description$delegate;
   private final boolean disabledDefaultAnnotations;
   private final boolean disabledJsr305;
   private final boolean enableCompatqualCheckerFrameworkAnnotations;
   private final ReportLevel globalJsr305Level;
   private final ReportLevel jspecifyReportLevel;
   private final ReportLevel migrationLevelForJsr305;
   private final Map<String, ReportLevel> userDefinedLevelForSpecificJsr305Annotation;

   public JavaTypeEnhancementState(ReportLevel var1, ReportLevel var2, Map<String, ? extends ReportLevel> var3, boolean var4, ReportLevel var5) {
      Intrinsics.checkNotNullParameter(var1, "globalJsr305Level");
      Intrinsics.checkNotNullParameter(var3, "userDefinedLevelForSpecificJsr305Annotation");
      Intrinsics.checkNotNullParameter(var5, "jspecifyReportLevel");
      super();
      this.globalJsr305Level = var1;
      this.migrationLevelForJsr305 = var2;
      this.userDefinedLevelForSpecificJsr305Annotation = var3;
      this.enableCompatqualCheckerFrameworkAnnotations = var4;
      this.jspecifyReportLevel = var5;
      this.description$delegate = LazyKt.lazy((Function0)(new Function0<String[]>(this) {
         final JavaTypeEnhancementState this$0;

         {
            this.this$0 = var1;
         }

         public final String[] invoke() {
            List var1 = new ArrayList();
            var1.add(this.this$0.getGlobalJsr305Level().getDescription());
            ReportLevel var2 = this.this$0.getMigrationLevelForJsr305();
            if (var2 != null) {
               var1.add(Intrinsics.stringPlus("under-migration:", var2.getDescription()));
            }

            for (Entry var3 : this.this$0.getUserDefinedLevelForSpecificJsr305Annotation().entrySet()) {
               StringBuilder var4 = new StringBuilder();
               var4.append('@');
               var4.append((String)var3.getKey());
               var4.append(':');
               var4.append(((ReportLevel)var3.getValue()).getDescription());
               var1.add(var4.toString());
            }

            Object[] var5 = var1.toArray(new String[0]);
            Objects.requireNonNull(var5, "null cannot be cast to non-null type kotlin.Array<T>");
            return (String[])var5;
         }
      }));
      ReportLevel var8 = ReportLevel.IGNORE;
      boolean var7 = true;
      if (var1 == var8 && var2 == ReportLevel.IGNORE && var3.isEmpty()) {
         var4 = true;
      } else {
         var4 = false;
      }

      this.disabledJsr305 = var4;
      boolean var6 = var7;
      if (!var4) {
         if (var5 == ReportLevel.IGNORE) {
            var6 = var7;
         } else {
            var6 = false;
         }
      }

      this.disabledDefaultAnnotations = var6;
   }

   public final boolean getDisabledDefaultAnnotations() {
      return this.disabledDefaultAnnotations;
   }

   public final boolean getDisabledJsr305() {
      return this.disabledJsr305;
   }

   public final boolean getEnableCompatqualCheckerFrameworkAnnotations() {
      return this.enableCompatqualCheckerFrameworkAnnotations;
   }

   public final ReportLevel getGlobalJsr305Level() {
      return this.globalJsr305Level;
   }

   public final ReportLevel getJspecifyReportLevel() {
      return this.jspecifyReportLevel;
   }

   public final ReportLevel getMigrationLevelForJsr305() {
      return this.migrationLevelForJsr305;
   }

   public final Map<String, ReportLevel> getUserDefinedLevelForSpecificJsr305Annotation() {
      return this.userDefinedLevelForSpecificJsr305Annotation;
   }

   public static final class Companion {
      private Companion() {
      }
   }
}
