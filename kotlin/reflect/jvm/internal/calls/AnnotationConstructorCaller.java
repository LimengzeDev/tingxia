package kotlin.reflect.jvm.internal.calls

import java.lang.reflect.Method
import java.lang.reflect.Type
import java.util.ArrayList
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectClassUtilKt

internal class AnnotationConstructorCaller(jClass: Class<*>,
      parameterNames: List<String>,
      callMode: kotlin.reflect.jvm.internal.calls.AnnotationConstructorCaller.CallMode,
      origin: kotlin.reflect.jvm.internal.calls.AnnotationConstructorCaller.Origin,
      methods: List<Method>
   ) :
   Caller {
   private final val callMode: kotlin.reflect.jvm.internal.calls.AnnotationConstructorCaller.CallMode
   private final val defaultValues: List<Any?>
   private final val erasedParameterTypes: List<Class<*>>
   private final val jClass: Class<*>
   public open val member: Nothing?
      public open get() {
         return null;
      }

   private final val methods: List<Method>
   private final val parameterNames: List<String>
   public open val parameterTypes: List<Type>
   public open val returnType: Type
      public open get() {
         return this.jClass;
      }


   init {
      this.jClass = var1;
      this.parameterNames = var2;
      this.callMode = var3;
      this.methods = var5;
      var var6: java.util.Collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(var5, 10));
      var var11: java.util.Iterator = var5.iterator();

      while (var11.hasNext()) {
         var6.add((var11.next() as Method).getGenericReturnType());
      }

      this.parameterTypes = var6 as java.util.List<Type>;
      var var7: java.lang.Iterable = this.methods;
      var var15: java.util.Collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(this.methods, 10));
      var var16: java.util.Iterator = var7.iterator();

      while (var16.hasNext()) {
         var1 = (var16.next() as Method).getReturnType();
         var var12: Class = ReflectClassUtilKt.getWrapperByPrimitive(var1);
         if (var12 != null) {
            var1 = var12;
         }

         var15.add(var1);
      }

      this.erasedParameterTypes = var15 as java.util.List<Class<?>>;
      var var13: java.lang.Iterable = this.methods;
      var var9: java.util.Collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(this.methods, 10));
      var var14: java.util.Iterator = var13.iterator();

      while (var14.hasNext()) {
         var9.add((var14.next() as Method).getDefaultValue());
      }

      this.defaultValues = var9 as java.util.List<Object>;
      if (this.callMode === AnnotationConstructorCaller.CallMode.POSITIONAL_CALL
         && var4 === AnnotationConstructorCaller.Origin.JAVA
         && CollectionsKt.minus(this.parameterNames, "value").isEmpty() xor true) {
         throw (
            new UnsupportedOperationException(
               "Positional call of a Java annotation constructor is allowed only if there are no parameters or one parameter named \"value\". This restriction exists because Java annotations (in contrast to Kotlin)do not impose any order on their arguments. Use KCallable#callBy instead."
            )
         ) as java.lang.Throwable;
      }
   }

   public override fun call(args: Array<*>): Any? {
      this.checkArguments(var1);
      var var6: java.util.Collection = new ArrayList(var1.length);
      var var4: Int = var1.length;
      var var3: Int = 0;

      for (int var2 = 0; var3 < var4; var2++) {
         var var5: Any = var1[var3];
         if (var1[var3] == null && this.callMode === AnnotationConstructorCaller.CallMode.CALL_BY_NAME) {
            var5 = this.defaultValues.get(var2);
         } else {
            var5 = AnnotationConstructorCallerKt.access$transformKotlinToJvm(var5, this.erasedParameterTypes.get(var2));
         }

         if (var5 == null) {
            AnnotationConstructorCallerKt.access$throwIllegalArgumentType(var2, this.parameterNames.get(var2), this.erasedParameterTypes.get(var2));
            throw null;
         }

         var6.add(var5);
         var3++;
      }

      return AnnotationConstructorCallerKt.createAnnotationInstance(this.jClass, MapsKt.toMap(CollectionsKt.zip(this.parameterNames, var6)), this.methods);
   }

   fun checkArguments(var1: Array<Any>) {
      Caller.DefaultImpls.checkArguments(this, var1);
   }

   enum class CallMode {
      @JvmStatic
      CALL_BY_NAME,
      @JvmStatic
      POSITIONAL_CALL;
      @JvmStatic
      private AnnotationConstructorCaller.CallMode[] $VALUES;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      @JvmStatic
      fun {
         var var1: AnnotationConstructorCaller.CallMode = new AnnotationConstructorCaller.CallMode();
         CALL_BY_NAME = var1;
         var var0: AnnotationConstructorCaller.CallMode = new AnnotationConstructorCaller.CallMode();
         POSITIONAL_CALL = var0;
         $VALUES = new AnnotationConstructorCaller.CallMode[]{var1, var0};
      }

   }

   enum class Origin {
      @JvmStatic
      JAVA,
      @JvmStatic
      KOTLIN;
      @JvmStatic
      private AnnotationConstructorCaller.Origin[] $VALUES;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      @JvmStatic
      fun {
         var var0: AnnotationConstructorCaller.Origin = new AnnotationConstructorCaller.Origin();
         JAVA = var0;
         var var1: AnnotationConstructorCaller.Origin = new AnnotationConstructorCaller.Origin();
         KOTLIN = var1;
         $VALUES = new AnnotationConstructorCaller.Origin[]{var0, var1};
      }

   }
}
