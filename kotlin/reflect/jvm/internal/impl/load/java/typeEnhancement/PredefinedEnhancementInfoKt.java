package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.load.kotlin.SignatureBuildingComponents;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmPrimitiveType;

public final class PredefinedEnhancementInfoKt {
   private static final JavaTypeQualifiers NOT_NULLABLE = new JavaTypeQualifiers(NullabilityQualifier.NOT_NULL, null, true, false, 8, null);
   private static final JavaTypeQualifiers NOT_PLATFORM = new JavaTypeQualifiers(NullabilityQualifier.NOT_NULL, null, false, false, 8, null);
   private static final JavaTypeQualifiers NULLABLE = new JavaTypeQualifiers(NullabilityQualifier.NULLABLE, null, false, false, 8, null);
   private static final Map<String, PredefinedFunctionEnhancementInfo> PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE;

   static {
      SignatureBuildingComponents var6 = SignatureBuildingComponents.INSTANCE;
      String var5 = var6.javaLang("Object");
      String var7 = var6.javaFunction("Predicate");
      String var0 = var6.javaFunction("Function");
      String var3 = var6.javaFunction("Consumer");
      String var1 = var6.javaFunction("BiFunction");
      String var2 = var6.javaFunction("BiConsumer");
      String var9 = var6.javaFunction("UnaryOperator");
      String var11 = var6.javaUtil("stream/Stream");
      String var8 = var6.javaUtil("Optional");
      SignatureEnhancementBuilder var4 = new SignatureEnhancementBuilder();
      var4.new ClassEnhancementBuilder(var4, var6.javaUtil("Iterator"))
         .function(
            "forEachRemaining",
            (Function1<? super SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder, Unit>)(
               new Function1<SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder, Unit>(var3) {
                  final String $JFConsumer;

                  {
                     this.$JFConsumer = var1;
                  }

                  public final void invoke(SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder var1) {
                     Intrinsics.checkNotNullParameter(var1, "$this$function");
                     var1.parameter(this.$JFConsumer, PredefinedEnhancementInfoKt.NOT_PLATFORM, PredefinedEnhancementInfoKt.NOT_PLATFORM);
                  }
               }
            )
         );
      var4.new ClassEnhancementBuilder(var4, var6.javaLang("Iterable"))
         .function(
            "spliterator",
            (Function1<? super SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder, Unit>)(
               new Function1<SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder, Unit>(var6) {
                  final SignatureBuildingComponents $this_signatures;

                  {
                     this.$this_signatures = var1;
                  }

                  public final void invoke(SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder var1) {
                     Intrinsics.checkNotNullParameter(var1, "$this$function");
                     var1.returns(
                        this.$this_signatures.javaUtil("Spliterator"), PredefinedEnhancementInfoKt.NOT_PLATFORM, PredefinedEnhancementInfoKt.NOT_PLATFORM
                     );
                  }
               }
            )
         );
      SignatureEnhancementBuilder.ClassEnhancementBuilder var10 = var4.new ClassEnhancementBuilder(var4, var6.javaUtil("Collection"));
      var10.function(
         "removeIf",
         (Function1<? super SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder, Unit>)(
            new Function1<SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder, Unit>(var7) {
               final String $JFPredicate;

               {
                  this.$JFPredicate = var1;
               }

               public final void invoke(SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder var1) {
                  Intrinsics.checkNotNullParameter(var1, "$this$function");
                  var1.parameter(this.$JFPredicate, PredefinedEnhancementInfoKt.NOT_PLATFORM, PredefinedEnhancementInfoKt.NOT_PLATFORM);
                  var1.returns(JvmPrimitiveType.BOOLEAN);
               }
            }
         )
      );
      var10.function(
         "stream",
         (Function1<? super SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder, Unit>)(
            new Function1<SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder, Unit>(var11) {
               final String $JUStream;

               {
                  this.$JUStream = var1;
               }

               public final void invoke(SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder var1) {
                  Intrinsics.checkNotNullParameter(var1, "$this$function");
                  var1.returns(this.$JUStream, PredefinedEnhancementInfoKt.NOT_PLATFORM, PredefinedEnhancementInfoKt.NOT_PLATFORM);
               }
            }
         )
      );
      var10.function(
         "parallelStream",
         (Function1<? super SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder, Unit>)(
            new Function1<SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder, Unit>(var11) {
               final String $JUStream;

               {
                  this.$JUStream = var1;
               }

               public final void invoke(SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder var1) {
                  Intrinsics.checkNotNullParameter(var1, "$this$function");
                  var1.returns(this.$JUStream, PredefinedEnhancementInfoKt.NOT_PLATFORM, PredefinedEnhancementInfoKt.NOT_PLATFORM);
               }
            }
         )
      );
      var4.new ClassEnhancementBuilder(var4, var6.javaUtil("List"))
         .function(
            "replaceAll",
            (Function1<? super SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder, Unit>)(
               new Function1<SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder, Unit>(var9) {
                  final String $JFUnaryOperator;

                  {
                     this.$JFUnaryOperator = var1;
                  }

                  public final void invoke(SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder var1) {
                     Intrinsics.checkNotNullParameter(var1, "$this$function");
                     var1.parameter(this.$JFUnaryOperator, PredefinedEnhancementInfoKt.NOT_PLATFORM, PredefinedEnhancementInfoKt.NOT_PLATFORM);
                  }
               }
            )
         );
      SignatureEnhancementBuilder.ClassEnhancementBuilder var12 = var4.new ClassEnhancementBuilder(var4, var6.javaUtil("Map"));
      var12.function(
         "forEach",
         (Function1<? super SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder, Unit>)(
            new Function1<SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder, Unit>(var2) {
               final String $JFBiConsumer;

               {
                  this.$JFBiConsumer = var1;
               }

               public final void invoke(SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder var1) {
                  Intrinsics.checkNotNullParameter(var1, "$this$function");
                  var1.parameter(
                     this.$JFBiConsumer,
                     PredefinedEnhancementInfoKt.NOT_PLATFORM,
                     PredefinedEnhancementInfoKt.NOT_PLATFORM,
                     PredefinedEnhancementInfoKt.NOT_PLATFORM
                  );
               }
            }
         )
      );
      var12.function(
         "putIfAbsent",
         (Function1<? super SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder, Unit>)(
            new Function1<SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder, Unit>(var5) {
               final String $JLObject;

               {
                  this.$JLObject = var1;
               }

               public final void invoke(SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder var1) {
                  Intrinsics.checkNotNullParameter(var1, "$this$function");
                  var1.parameter(this.$JLObject, PredefinedEnhancementInfoKt.NOT_PLATFORM);
                  var1.parameter(this.$JLObject, PredefinedEnhancementInfoKt.NOT_PLATFORM);
                  var1.returns(this.$JLObject, PredefinedEnhancementInfoKt.NULLABLE);
               }
            }
         )
      );
      var12.function(
         "replace",
         (Function1<? super SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder, Unit>)(
            new Function1<SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder, Unit>(var5) {
               final String $JLObject;

               {
                  this.$JLObject = var1;
               }

               public final void invoke(SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder var1) {
                  Intrinsics.checkNotNullParameter(var1, "$this$function");
                  var1.parameter(this.$JLObject, PredefinedEnhancementInfoKt.NOT_PLATFORM);
                  var1.parameter(this.$JLObject, PredefinedEnhancementInfoKt.NOT_PLATFORM);
                  var1.returns(this.$JLObject, PredefinedEnhancementInfoKt.NULLABLE);
               }
            }
         )
      );
      var12.function(
         "replace",
         (Function1<? super SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder, Unit>)(
            new Function1<SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder, Unit>(var5) {
               final String $JLObject;

               {
                  this.$JLObject = var1;
               }

               public final void invoke(SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder var1) {
                  Intrinsics.checkNotNullParameter(var1, "$this$function");
                  var1.parameter(this.$JLObject, PredefinedEnhancementInfoKt.NOT_PLATFORM);
                  var1.parameter(this.$JLObject, PredefinedEnhancementInfoKt.NOT_PLATFORM);
                  var1.parameter(this.$JLObject, PredefinedEnhancementInfoKt.NOT_PLATFORM);
                  var1.returns(JvmPrimitiveType.BOOLEAN);
               }
            }
         )
      );
      var12.function(
         "replaceAll",
         (Function1<? super SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder, Unit>)(
            new Function1<SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder, Unit>(var1) {
               final String $JFBiFunction;

               {
                  this.$JFBiFunction = var1;
               }

               public final void invoke(SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder var1) {
                  Intrinsics.checkNotNullParameter(var1, "$this$function");
                  var1.parameter(
                     this.$JFBiFunction,
                     PredefinedEnhancementInfoKt.NOT_PLATFORM,
                     PredefinedEnhancementInfoKt.NOT_PLATFORM,
                     PredefinedEnhancementInfoKt.NOT_PLATFORM,
                     PredefinedEnhancementInfoKt.NOT_PLATFORM
                  );
               }
            }
         )
      );
      var12.function(
         "compute",
         (Function1<? super SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder, Unit>)(
            new Function1<SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder, Unit>(var5, var1) {
               final String $JFBiFunction;
               final String $JLObject;

               {
                  this.$JLObject = var1;
                  this.$JFBiFunction = var2;
               }

               public final void invoke(SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder var1) {
                  Intrinsics.checkNotNullParameter(var1, "$this$function");
                  var1.parameter(this.$JLObject, PredefinedEnhancementInfoKt.NOT_PLATFORM);
                  var1.parameter(
                     this.$JFBiFunction,
                     PredefinedEnhancementInfoKt.NOT_PLATFORM,
                     PredefinedEnhancementInfoKt.NOT_PLATFORM,
                     PredefinedEnhancementInfoKt.NULLABLE,
                     PredefinedEnhancementInfoKt.NULLABLE
                  );
                  var1.returns(this.$JLObject, PredefinedEnhancementInfoKt.NULLABLE);
               }
            }
         )
      );
      var12.function(
         "computeIfAbsent",
         (Function1<? super SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder, Unit>)(
            new Function1<SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder, Unit>(var5, var0) {
               final String $JFFunction;
               final String $JLObject;

               {
                  this.$JLObject = var1;
                  this.$JFFunction = var2;
               }

               public final void invoke(SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder var1) {
                  Intrinsics.checkNotNullParameter(var1, "$this$function");
                  var1.parameter(this.$JLObject, PredefinedEnhancementInfoKt.NOT_PLATFORM);
                  var1.parameter(
                     this.$JFFunction,
                     PredefinedEnhancementInfoKt.NOT_PLATFORM,
                     PredefinedEnhancementInfoKt.NOT_PLATFORM,
                     PredefinedEnhancementInfoKt.NOT_PLATFORM
                  );
                  var1.returns(this.$JLObject, PredefinedEnhancementInfoKt.NOT_PLATFORM);
               }
            }
         )
      );
      var12.function(
         "computeIfPresent",
         (Function1<? super SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder, Unit>)(
            new Function1<SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder, Unit>(var5, var1) {
               final String $JFBiFunction;
               final String $JLObject;

               {
                  this.$JLObject = var1;
                  this.$JFBiFunction = var2;
               }

               public final void invoke(SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder var1) {
                  Intrinsics.checkNotNullParameter(var1, "$this$function");
                  var1.parameter(this.$JLObject, PredefinedEnhancementInfoKt.NOT_PLATFORM);
                  var1.parameter(
                     this.$JFBiFunction,
                     PredefinedEnhancementInfoKt.NOT_PLATFORM,
                     PredefinedEnhancementInfoKt.NOT_PLATFORM,
                     PredefinedEnhancementInfoKt.NOT_NULLABLE,
                     PredefinedEnhancementInfoKt.NULLABLE
                  );
                  var1.returns(this.$JLObject, PredefinedEnhancementInfoKt.NULLABLE);
               }
            }
         )
      );
      var12.function(
         "merge",
         (Function1<? super SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder, Unit>)(
            new Function1<SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder, Unit>(var5, var1) {
               final String $JFBiFunction;
               final String $JLObject;

               {
                  this.$JLObject = var1;
                  this.$JFBiFunction = var2;
               }

               public final void invoke(SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder var1) {
                  Intrinsics.checkNotNullParameter(var1, "$this$function");
                  var1.parameter(this.$JLObject, PredefinedEnhancementInfoKt.NOT_PLATFORM);
                  var1.parameter(this.$JLObject, PredefinedEnhancementInfoKt.NOT_NULLABLE);
                  var1.parameter(
                     this.$JFBiFunction,
                     PredefinedEnhancementInfoKt.NOT_PLATFORM,
                     PredefinedEnhancementInfoKt.NOT_NULLABLE,
                     PredefinedEnhancementInfoKt.NOT_NULLABLE,
                     PredefinedEnhancementInfoKt.NULLABLE
                  );
                  var1.returns(this.$JLObject, PredefinedEnhancementInfoKt.NULLABLE);
               }
            }
         )
      );
      SignatureEnhancementBuilder.ClassEnhancementBuilder var13 = var4.new ClassEnhancementBuilder(var4, var8);
      var13.function(
         "empty",
         (Function1<? super SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder, Unit>)(
            new Function1<SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder, Unit>(var8) {
               final String $JUOptional;

               {
                  this.$JUOptional = var1;
               }

               public final void invoke(SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder var1) {
                  Intrinsics.checkNotNullParameter(var1, "$this$function");
                  var1.returns(this.$JUOptional, PredefinedEnhancementInfoKt.NOT_PLATFORM, PredefinedEnhancementInfoKt.NOT_NULLABLE);
               }
            }
         )
      );
      var13.function(
         "of",
         (Function1<? super SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder, Unit>)(
            new Function1<SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder, Unit>(var5, var8) {
               final String $JLObject;
               final String $JUOptional;

               {
                  this.$JLObject = var1;
                  this.$JUOptional = var2;
               }

               public final void invoke(SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder var1) {
                  Intrinsics.checkNotNullParameter(var1, "$this$function");
                  var1.parameter(this.$JLObject, PredefinedEnhancementInfoKt.NOT_NULLABLE);
                  var1.returns(this.$JUOptional, PredefinedEnhancementInfoKt.NOT_PLATFORM, PredefinedEnhancementInfoKt.NOT_NULLABLE);
               }
            }
         )
      );
      var13.function(
         "ofNullable",
         (Function1<? super SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder, Unit>)(
            new Function1<SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder, Unit>(var5, var8) {
               final String $JLObject;
               final String $JUOptional;

               {
                  this.$JLObject = var1;
                  this.$JUOptional = var2;
               }

               public final void invoke(SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder var1) {
                  Intrinsics.checkNotNullParameter(var1, "$this$function");
                  var1.parameter(this.$JLObject, PredefinedEnhancementInfoKt.NULLABLE);
                  var1.returns(this.$JUOptional, PredefinedEnhancementInfoKt.NOT_PLATFORM, PredefinedEnhancementInfoKt.NOT_NULLABLE);
               }
            }
         )
      );
      var13.function(
         "get",
         (Function1<? super SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder, Unit>)(
            new Function1<SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder, Unit>(var5) {
               final String $JLObject;

               {
                  this.$JLObject = var1;
               }

               public final void invoke(SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder var1) {
                  Intrinsics.checkNotNullParameter(var1, "$this$function");
                  var1.returns(this.$JLObject, PredefinedEnhancementInfoKt.NOT_NULLABLE);
               }
            }
         )
      );
      var13.function(
         "ifPresent",
         (Function1<? super SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder, Unit>)(
            new Function1<SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder, Unit>(var3) {
               final String $JFConsumer;

               {
                  this.$JFConsumer = var1;
               }

               public final void invoke(SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder var1) {
                  Intrinsics.checkNotNullParameter(var1, "$this$function");
                  var1.parameter(this.$JFConsumer, PredefinedEnhancementInfoKt.NOT_PLATFORM, PredefinedEnhancementInfoKt.NOT_NULLABLE);
               }
            }
         )
      );
      var4.new ClassEnhancementBuilder(var4, var6.javaLang("ref/Reference"))
         .function(
            "get",
            (Function1<? super SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder, Unit>)(
               new Function1<SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder, Unit>(var5) {
                  final String $JLObject;

                  {
                     this.$JLObject = var1;
                  }

                  public final void invoke(SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder var1) {
                     Intrinsics.checkNotNullParameter(var1, "$this$function");
                     var1.returns(this.$JLObject, PredefinedEnhancementInfoKt.NULLABLE);
                  }
               }
            )
         );
      var4.new ClassEnhancementBuilder(var4, var7)
         .function(
            "test",
            (Function1<? super SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder, Unit>)(
               new Function1<SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder, Unit>(var5) {
                  final String $JLObject;

                  {
                     this.$JLObject = var1;
                  }

                  public final void invoke(SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder var1) {
                     Intrinsics.checkNotNullParameter(var1, "$this$function");
                     var1.parameter(this.$JLObject, PredefinedEnhancementInfoKt.NOT_PLATFORM);
                     var1.returns(JvmPrimitiveType.BOOLEAN);
                  }
               }
            )
         );
      var4.new ClassEnhancementBuilder(var4, var6.javaFunction("BiPredicate"))
         .function(
            "test",
            (Function1<? super SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder, Unit>)(
               new Function1<SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder, Unit>(var5) {
                  final String $JLObject;

                  {
                     this.$JLObject = var1;
                  }

                  public final void invoke(SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder var1) {
                     Intrinsics.checkNotNullParameter(var1, "$this$function");
                     var1.parameter(this.$JLObject, PredefinedEnhancementInfoKt.NOT_PLATFORM);
                     var1.parameter(this.$JLObject, PredefinedEnhancementInfoKt.NOT_PLATFORM);
                     var1.returns(JvmPrimitiveType.BOOLEAN);
                  }
               }
            )
         );
      var4.new ClassEnhancementBuilder(var4, var3)
         .function(
            "accept",
            (Function1<? super SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder, Unit>)(
               new Function1<SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder, Unit>(var5) {
                  final String $JLObject;

                  {
                     this.$JLObject = var1;
                  }

                  public final void invoke(SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder var1) {
                     Intrinsics.checkNotNullParameter(var1, "$this$function");
                     var1.parameter(this.$JLObject, PredefinedEnhancementInfoKt.NOT_PLATFORM);
                  }
               }
            )
         );
      var4.new ClassEnhancementBuilder(var4, var2)
         .function(
            "accept",
            (Function1<? super SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder, Unit>)(
               new Function1<SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder, Unit>(var5) {
                  final String $JLObject;

                  {
                     this.$JLObject = var1;
                  }

                  public final void invoke(SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder var1) {
                     Intrinsics.checkNotNullParameter(var1, "$this$function");
                     var1.parameter(this.$JLObject, PredefinedEnhancementInfoKt.NOT_PLATFORM);
                     var1.parameter(this.$JLObject, PredefinedEnhancementInfoKt.NOT_PLATFORM);
                  }
               }
            )
         );
      var4.new ClassEnhancementBuilder(var4, var0)
         .function(
            "apply",
            (Function1<? super SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder, Unit>)(
               new Function1<SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder, Unit>(var5) {
                  final String $JLObject;

                  {
                     this.$JLObject = var1;
                  }

                  public final void invoke(SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder var1) {
                     Intrinsics.checkNotNullParameter(var1, "$this$function");
                     var1.parameter(this.$JLObject, PredefinedEnhancementInfoKt.NOT_PLATFORM);
                     var1.returns(this.$JLObject, PredefinedEnhancementInfoKt.NOT_PLATFORM);
                  }
               }
            )
         );
      var4.new ClassEnhancementBuilder(var4, var1)
         .function(
            "apply",
            (Function1<? super SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder, Unit>)(
               new Function1<SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder, Unit>(var5) {
                  final String $JLObject;

                  {
                     this.$JLObject = var1;
                  }

                  public final void invoke(SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder var1) {
                     Intrinsics.checkNotNullParameter(var1, "$this$function");
                     var1.parameter(this.$JLObject, PredefinedEnhancementInfoKt.NOT_PLATFORM);
                     var1.parameter(this.$JLObject, PredefinedEnhancementInfoKt.NOT_PLATFORM);
                     var1.returns(this.$JLObject, PredefinedEnhancementInfoKt.NOT_PLATFORM);
                  }
               }
            )
         );
      var4.new ClassEnhancementBuilder(var4, var6.javaFunction("Supplier"))
         .function(
            "get",
            (Function1<? super SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder, Unit>)(
               new Function1<SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder, Unit>(var5) {
                  final String $JLObject;

                  {
                     this.$JLObject = var1;
                  }

                  public final void invoke(SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder var1) {
                     Intrinsics.checkNotNullParameter(var1, "$this$function");
                     var1.returns(this.$JLObject, PredefinedEnhancementInfoKt.NOT_PLATFORM);
                  }
               }
            )
         );
      PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE = var4.build();
   }

   public static final Map<String, PredefinedFunctionEnhancementInfo> getPREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE() {
      return PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE;
   }
}
