package kotlin.reflect.jvm.internal.impl.descriptors.annotations;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;

public enum KotlinTarget {
   ANNOTATION_CLASS("annotation class", false, 2, null),
   ANONYMOUS_FUNCTION("anonymous function", false),
   CLASS("class", false, 2, null),
   CLASS_ONLY("class", false),
   COMPANION_OBJECT("companion object", false),
   CONSTRUCTOR("constructor", false, 2, null),
   DESTRUCTURING_DECLARATION("destructuring declaration", false),
   ENUM_CLASS("enum class", false),
   ENUM_ENTRY("enum entry", false),
   EXPRESSION("expression", false),
   FIELD("field", false, 2, null),
   FILE("file", false),
   FUNCTION("function", false, 2, null),
   INITIALIZER("initializer", false),
   INTERFACE("interface", false),
   LAMBDA_EXPRESSION("lambda expression", false),
   LOCAL_CLASS("local class", false),
   LOCAL_FUNCTION("local function", false),
   LOCAL_VARIABLE("local variable", false, 2, null),
   MEMBER_FUNCTION("member function", false),
   MEMBER_PROPERTY("member property", false),
   MEMBER_PROPERTY_WITHOUT_FIELD_OR_DELEGATE("member property without backing field or delegate", false),
   MEMBER_PROPERTY_WITH_BACKING_FIELD("member property with backing field", false),
   MEMBER_PROPERTY_WITH_DELEGATE("member property with delegate", false),
   OBJECT("object", false),
   OBJECT_LITERAL("object literal", false),
   PROPERTY("property", false, 2, null),
   PROPERTY_GETTER("getter", false, 2, null),
   PROPERTY_PARAMETER("property constructor parameter", false),
   PROPERTY_SETTER("setter", false, 2, null),
   STAR_PROJECTION("star projection", false),
   TOP_LEVEL_FUNCTION("top level function", false),
   TOP_LEVEL_PROPERTY("top level property", false),
   TOP_LEVEL_PROPERTY_WITHOUT_FIELD_OR_DELEGATE("top level property without backing field or delegate", false),
   TOP_LEVEL_PROPERTY_WITH_BACKING_FIELD("top level property with backing field", false),
   TOP_LEVEL_PROPERTY_WITH_DELEGATE("top level property with delegate", false),
   TYPE("type usage", false),
   TYPEALIAS("typealias", false),
   TYPE_PARAMETER("type parameter", false),
   TYPE_PROJECTION("type projection", false),
   VALUE_PARAMETER("value parameter", false, 2, null);

   private static final KotlinTarget[] $VALUES = $values();
   private static final Set<KotlinTarget> ALL_TARGET_SET;
   public static final KotlinTarget.Companion Companion = new KotlinTarget.Companion(null);
   private static final Set<KotlinTarget> DEFAULT_TARGET_SET;
   private static final Map<AnnotationUseSiteTarget, KotlinTarget> USE_SITE_MAPPING;
   private static final HashMap<String, KotlinTarget> map = new HashMap<>();
   private final String description;
   private final boolean isDefault;

   static {
      KotlinTarget[] var2 = values();
      int var1 = var2.length;
      int var0 = 0;

      while (var0 < var1) {
         KotlinTarget var3 = var2[var0];
         var0++;
         map.put(var3.name(), var3);
      }

      KotlinTarget[] var10 = values();
      Collection var4 = new ArrayList();

      for (KotlinTarget var8 : var10) {
         if (var8.isDefault()) {
            var4.add(var8);
         }
      }

      DEFAULT_TARGET_SET = CollectionsKt.toSet(var4);
      ALL_TARGET_SET = ArraysKt.toSet(values());
      AnnotationUseSiteTarget var11 = AnnotationUseSiteTarget.CONSTRUCTOR_PARAMETER;
      KotlinTarget var9 = VALUE_PARAMETER;
      Pair var5 = TuplesKt.to(var11, var9);
      AnnotationUseSiteTarget var12 = AnnotationUseSiteTarget.FIELD;
      KotlinTarget var13 = FIELD;
      USE_SITE_MAPPING = MapsKt.mapOf(
         new Pair[]{
            var5,
            TuplesKt.to(var12, var13),
            TuplesKt.to(AnnotationUseSiteTarget.PROPERTY, PROPERTY),
            TuplesKt.to(AnnotationUseSiteTarget.FILE, FILE),
            TuplesKt.to(AnnotationUseSiteTarget.PROPERTY_GETTER, PROPERTY_GETTER),
            TuplesKt.to(AnnotationUseSiteTarget.PROPERTY_SETTER, PROPERTY_SETTER),
            TuplesKt.to(AnnotationUseSiteTarget.RECEIVER, var9),
            TuplesKt.to(AnnotationUseSiteTarget.SETTER_PARAMETER, var9),
            TuplesKt.to(AnnotationUseSiteTarget.PROPERTY_DELEGATE_FIELD, var13)
         }
      );
   }

   private KotlinTarget(String var3, boolean var4) {
      this.description = var3;
      this.isDefault = var4;
   }

   public final boolean isDefault() {
      return this.isDefault;
   }

   public static final class Companion {
      private Companion() {
      }
   }
}
