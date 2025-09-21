package kotlin.reflect.jvm.internal

import java.lang.reflect.Constructor
import java.lang.reflect.Member
import java.lang.reflect.Method
import java.lang.reflect.Modifier
import java.util.ArrayList
import java.util.Objects
import kotlin.jvm.functions.Function0
import kotlin.jvm.internal.CallableReference
import kotlin.jvm.internal.FunctionBase
import kotlin.jvm.internal.PropertyReference1Impl
import kotlin.jvm.internal.Reflection
import kotlin.reflect.KFunction
import kotlin.reflect.KParameter
import kotlin.reflect.KProperty
import kotlin.reflect.jvm.internal.calls.AnnotationConstructorCaller
import kotlin.reflect.jvm.internal.calls.Caller
import kotlin.reflect.jvm.internal.calls.CallerImpl
import kotlin.reflect.jvm.internal.calls.CallerKt
import kotlin.reflect.jvm.internal.calls.InlineClassAwareCallerKt
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor
import kotlin.reflect.jvm.internal.impl.resolve.jvm.InlineClassManglingRulesKt

internal class KFunctionImpl : KCallableImpl<Object>, FunctionBase<Object>, KFunction<Object>, FunctionWithAllInvokes {
   @JvmStatic
   KProperty[] $$delegatedProperties = new KProperty[]{
      Reflection.property1(
         new PropertyReference1Impl(KFunctionImpl::class, "descriptor", "getDescriptor()Lorg/jetbrains/kotlin/descriptors/FunctionDescriptor;")
      ),
      Reflection.property1(new PropertyReference1Impl(KFunctionImpl::class, "caller", "getCaller()Lkotlin/reflect/jvm/internal/calls/Caller;")),
      Reflection.property1(new PropertyReference1Impl(KFunctionImpl::class, "defaultCaller", "getDefaultCaller()Lkotlin/reflect/jvm/internal/calls/Caller;"))
   };

   public open val arity: Int
      public open get() {
         return CallerKt.getArity(this.getCaller());
      }

   private final val boundReceiver: Any?
      private final get() {
         return InlineClassAwareCallerKt.coerceToExpectedReceiverType(this.rawBoundReceiver, this.getDescriptor());
      }

   public open val caller: Caller<*>
      public open get() {
         return this.caller$delegate.getValue(this, $$delegatedProperties[1]) as Caller<?>;
      }

   public open val container: KDeclarationContainerImpl
   public open val defaultCaller: Caller<*>?
      public open get() {
         return this.defaultCaller$delegate.getValue(this, $$delegatedProperties[2]) as Caller<?>;
      }

   public open val descriptor: FunctionDescriptor
   public open val isBound: Boolean
      public open get() {
         return this.rawBoundReceiver == CallableReference.NO_RECEIVER xor true;
      }

   public open val isExternal: Boolean
      public open get() {
         return this.getDescriptor().isExternal();
      }

   public open val isInfix: Boolean
      public open get() {
         return this.getDescriptor().isInfix();
      }

   public open val isInline: Boolean
      public open get() {
         return this.getDescriptor().isInline();
      }

   public open val isOperator: Boolean
      public open get() {
         return this.getDescriptor().isOperator();
      }

   public open val isSuspend: Boolean
      public open get() {
         return this.getDescriptor().isSuspend();
      }

   public open val name: String
      public open get() {
         var var1: java.lang.String = this.getDescriptor().getName().asString();
         return var1;
      }

   private final val rawBoundReceiver: Any?
   private final val signature: String

   public constructor(container: KDeclarationContainerImpl, name: String, signature: String, boundReceiver: Any?) : this(var1, var2, var3, null, var4)
   fun KFunctionImpl(var1: KDeclarationContainerImpl, var2: java.lang.String, var3: java.lang.String, var4: FunctionDescriptor, var5: Any) {
      this.container = var1;
      this.signature = var3;
      this.rawBoundReceiver = var5;
      this.descriptor$delegate = ReflectProperties.lazySoft(var4, (new Function0<FunctionDescriptor>(this, var2) {
         final java.lang.String $name;
         final KFunctionImpl this$0;

         {
            super(0);
            this.this$0 = var1;
            this.$name = var2;
         }

         public final FunctionDescriptor invoke() {
            return this.this$0.getContainer().findFunctionDescriptor(this.$name, KFunctionImpl.access$getSignature$p(this.this$0));
         }
      }) as Function0<FunctionDescriptor>);
      this.caller$delegate = ReflectProperties.lazy(
         (
            new Function0<Caller<? extends Member>>(this) {
               final KFunctionImpl this$0;

               {
                  super(0);
                  this.this$0 = var1;
               }

               public final Caller<Member> invoke() {
                  var var2: JvmFunctionSignature = RuntimeTypeMapper.INSTANCE.mapSignature(this.this$0.getDescriptor());
                  var var1: Member;
                  if (var2 is JvmFunctionSignature.KotlinConstructor) {
                     if (this.this$0.isAnnotationConstructor()) {
                        var var6: Class = this.this$0.getContainer().getJClass();
                        var var3: java.lang.Iterable = this.this$0.getParameters();
                        var var12: java.util.Collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(var3, 10));
                        var var17: java.util.Iterator = var3.iterator();

                        while (var17.hasNext()) {
                           var var4: java.lang.String = (var17.next() as KParameter).getName();
                           var12.add(var4);
                        }

                        return new AnnotationConstructorCaller(
                           var6,
                           var12 as java.util.List,
                           AnnotationConstructorCaller.CallMode.POSITIONAL_CALL,
                           AnnotationConstructorCaller.Origin.KOTLIN,
                           null,
                           16,
                           null
                        );
                     }

                     var1 = this.this$0.getContainer().findConstructorBySignature((var2 as JvmFunctionSignature.KotlinConstructor).getConstructorDesc());
                  } else if (var2 is JvmFunctionSignature.KotlinFunction) {
                     var1 = this.this$0
                        .getContainer()
                        .findMethodBySignature(
                           (var2 as JvmFunctionSignature.KotlinFunction).getMethodName(), (var2 as JvmFunctionSignature.KotlinFunction).getMethodDesc()
                        );
                  } else if (var2 is JvmFunctionSignature.JavaMethod) {
                     var1 = (var2 as JvmFunctionSignature.JavaMethod).getMethod();
                  } else {
                     if (var2 !is JvmFunctionSignature.JavaConstructor) {
                        if (var2 !is JvmFunctionSignature.FakeJavaAnnotationConstructor) {
                           throw new NoWhenBranchMatchedException();
                        }

                        var var11: java.util.List = (var2 as JvmFunctionSignature.FakeJavaAnnotationConstructor).getMethods();
                        var var18: Class = this.this$0.getContainer().getJClass();
                        var var19: java.lang.Iterable = var11;
                        var var16: java.util.Collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(var11, 10));

                        for (Method var5 : var19) {
                           var16.add(var5.getName());
                        }

                        return new AnnotationConstructorCaller(
                           var18,
                           var16 as java.util.List<java.lang.String>,
                           AnnotationConstructorCaller.CallMode.POSITIONAL_CALL,
                           AnnotationConstructorCaller.Origin.JAVA,
                           var11
                        );
                     }

                     var1 = (var2 as JvmFunctionSignature.JavaConstructor).getConstructor();
                  }

                  var var8: CallerImpl;
                  if (var1 is Constructor) {
                     var8 = KFunctionImpl.access$createConstructorCaller(this.this$0, var1 as Constructor, this.this$0.getDescriptor());
                  } else {
                     if (var1 !is Method) {
                        var var15: StringBuilder = new StringBuilder();
                        var15.append("Could not compute caller for function: ");
                        var15.append(this.this$0.getDescriptor());
                        var15.append(" (member = ");
                        var15.append(var1);
                        var15.append(')');
                        throw (new KotlinReflectionInternalError(var15.toString())) as java.lang.Throwable;
                     }

                     var var9: Method = var1 as Method;
                     var var10: CallerImpl.Method;
                     if (!Modifier.isStatic((var1 as Method).getModifiers())) {
                        var10 = KFunctionImpl.access$createInstanceMethodCaller(this.this$0, var9);
                     } else if (this.this$0.getDescriptor().getAnnotations().findAnnotation(UtilKt.getJVM_STATIC()) != null) {
                        var10 = KFunctionImpl.access$createJvmStaticInObjectCaller(this.this$0, var9);
                     } else {
                        var10 = KFunctionImpl.access$createStaticMethodCaller(this.this$0, var9);
                     }

                     var8 = var10;
                  }

                  return InlineClassAwareCallerKt.createInlineClassAwareCallerIfNeeded$default(var8, this.this$0.getDescriptor(), false, 2, null);
               }
            }
         ) as Function0
      );
      this.defaultCaller$delegate = ReflectProperties.lazy(
         (
            new Function0<Caller<? extends Member>>(this) {
               final KFunctionImpl this$0;

               {
                  super(0);
                  this.this$0 = var1;
               }

               public final Caller<Member> invoke() {
                  var var4: JvmFunctionSignature = RuntimeTypeMapper.INSTANCE.mapSignature(this.this$0.getDescriptor());
                  var var1: Boolean = var4 is JvmFunctionSignature.KotlinFunction;
                  var var3: Caller = null;
                  var var7: Member;
                  if (var1) {
                     var var2: KDeclarationContainerImpl = this.this$0.getContainer();
                     var var14: java.lang.String = (var4 as JvmFunctionSignature.KotlinFunction).getMethodName();
                     var var20: java.lang.String = (var4 as JvmFunctionSignature.KotlinFunction).getMethodDesc();
                     var var6: Member = this.this$0.getCaller().getMember();
                     var7 = var2.findDefaultMethod(var14, var20, Modifier.isStatic(var6.getModifiers()) xor true);
                  } else if (var4 is JvmFunctionSignature.KotlinConstructor) {
                     if (this.this$0.isAnnotationConstructor()) {
                        var var8: Class = this.this$0.getContainer().getJClass();
                        var var15: java.lang.Iterable = this.this$0.getParameters();
                        var var12: java.util.Collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(var15, 10));
                        var var21: java.util.Iterator = var15.iterator();

                        while (var21.hasNext()) {
                           var var16: java.lang.String = (var21.next() as KParameter).getName();
                           var12.add(var16);
                        }

                        return new AnnotationConstructorCaller(
                           var8,
                           var12 as java.util.List,
                           AnnotationConstructorCaller.CallMode.CALL_BY_NAME,
                           AnnotationConstructorCaller.Origin.KOTLIN,
                           null,
                           16,
                           null
                        );
                     }

                     var7 = this.this$0.getContainer().findDefaultConstructor((var4 as JvmFunctionSignature.KotlinConstructor).getConstructorDesc());
                  } else {
                     if (var4 is JvmFunctionSignature.FakeJavaAnnotationConstructor) {
                        var var19: java.util.List = (var4 as JvmFunctionSignature.FakeJavaAnnotationConstructor).getMethods();
                        var var13: Class = this.this$0.getContainer().getJClass();
                        var var22: java.lang.Iterable = var19;
                        var var11: java.util.Collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(var19, 10));

                        for (Method var24 : var22) {
                           var11.add(var24.getName());
                        }

                        return new AnnotationConstructorCaller(
                           var13,
                           var11 as java.util.List<java.lang.String>,
                           AnnotationConstructorCaller.CallMode.CALL_BY_NAME,
                           AnnotationConstructorCaller.Origin.JAVA,
                           var19
                        );
                     }

                     var7 = null;
                  }

                  var var9: CallerImpl;
                  if (var7 is Constructor) {
                     var9 = KFunctionImpl.access$createConstructorCaller(this.this$0, var7 as Constructor, this.this$0.getDescriptor());
                  } else if (var7 is Method) {
                     label54: {
                        if (this.this$0.getDescriptor().getAnnotations().findAnnotation(UtilKt.getJVM_STATIC()) != null) {
                           var var18: DeclarationDescriptor = this.this$0.getDescriptor().getContainingDeclaration();
                           Objects.requireNonNull(var18, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                           if (!(var18 as ClassDescriptor).isCompanionObject()) {
                              var10 = KFunctionImpl.access$createJvmStaticInObjectCaller(this.this$0, var7 as Method);
                              break label54;
                           }
                        }

                        var10 = KFunctionImpl.access$createStaticMethodCaller(this.this$0, var7 as Method);
                     }

                     var9 = var10;
                  } else {
                     var9 = null;
                  }

                  if (var9 != null) {
                     var3 = InlineClassAwareCallerKt.createInlineClassAwareCallerIfNeeded(var9, this.this$0.getDescriptor(), true);
                  }

                  return var3;
               }
            }
         ) as Function0
      );
   }

   fun KFunctionImpl(var1: KDeclarationContainerImpl, var2: FunctionDescriptor) {
      var var3: java.lang.String = var2.getName().asString();
      this(var1, var3, RuntimeTypeMapper.INSTANCE.mapSignature(var2).asString(), var2, null, 16, null);
   }

   private fun createConstructorCaller(member: Constructor<*>, descriptor: FunctionDescriptor): CallerImpl<Constructor<*>> {
      var var3: CallerImpl;
      if (InlineClassManglingRulesKt.shouldHideConstructorDueToInlineClassTypeValueParameters(var2)) {
         if (this.isBound()) {
            var3 = new CallerImpl.AccessorForHiddenBoundConstructor(var1, this.getBoundReceiver());
         } else {
            var3 = new CallerImpl.AccessorForHiddenConstructor(var1);
         }
      } else if (this.isBound()) {
         var3 = new CallerImpl.BoundConstructor(var1, this.getBoundReceiver());
      } else {
         var3 = new CallerImpl.Constructor(var1);
      }

      return var3;
   }

   private fun createInstanceMethodCaller(member: Method): kotlin.reflect.jvm.internal.calls.CallerImpl.Method {
      var var2: Any;
      if (this.isBound()) {
         var2 = new CallerImpl.Method.BoundInstance(var1, this.getBoundReceiver());
      } else {
         var2 = new CallerImpl.Method.Instance(var1);
      }

      return var2 as CallerImpl.Method;
   }

   private fun createJvmStaticInObjectCaller(member: Method): kotlin.reflect.jvm.internal.calls.CallerImpl.Method {
      var var2: Any;
      if (this.isBound()) {
         var2 = new CallerImpl.Method.BoundJvmStaticInObject(var1);
      } else {
         var2 = new CallerImpl.Method.JvmStaticInObject(var1);
      }

      return var2 as CallerImpl.Method;
   }

   private fun createStaticMethodCaller(member: Method): kotlin.reflect.jvm.internal.calls.CallerImpl.Method {
      var var2: Any;
      if (this.isBound()) {
         var2 = new CallerImpl.Method.BoundStatic(var1, this.getBoundReceiver());
      } else {
         var2 = new CallerImpl.Method.Static(var1);
      }

      return var2 as CallerImpl.Method;
   }

   public override operator fun equals(other: Any?): Boolean {
      var1 = UtilKt.asKFunctionImpl(var1);
      var var2: Boolean = false;
      if (var1 != null) {
         var2 = false;
         if (this.getContainer() == var1.getContainer()) {
            var2 = false;
            if (this.getName() == var1.getName()) {
               var2 = false;
               if (this.signature == var1.signature) {
                  var2 = false;
                  if (this.rawBoundReceiver == var1.rawBoundReceiver) {
                     var2 = true;
                  }
               }
            }
         }
      }

      return var2;
   }

   fun getDescriptor(): FunctionDescriptor {
      return this.descriptor$delegate.getValue(this, $$delegatedProperties[0]) as FunctionDescriptor;
   }

   public override fun hashCode(): Int {
      return (this.getContainer().hashCode() * 31 + this.getName().hashCode()) * 31 + this.signature.hashCode();
   }

   override fun invoke(): Any {
      return FunctionWithAllInvokes.DefaultImpls.invoke(this);
   }

   override fun invoke(var1: Any): Any {
      return FunctionWithAllInvokes.DefaultImpls.invoke(this, var1);
   }

   override fun invoke(var1: Any, var2: Any): Any {
      return FunctionWithAllInvokes.DefaultImpls.invoke(this, var1, var2);
   }

   override fun invoke(var1: Any, var2: Any, var3: Any): Any {
      return FunctionWithAllInvokes.DefaultImpls.invoke(this, var1, var2, var3);
   }

   override fun invoke(var1: Any, var2: Any, var3: Any, var4: Any): Any {
      return FunctionWithAllInvokes.DefaultImpls.invoke(this, var1, var2, var3, var4);
   }

   override fun invoke(var1: Any, var2: Any, var3: Any, var4: Any, var5: Any): Any {
      return FunctionWithAllInvokes.DefaultImpls.invoke(this, var1, var2, var3, var4, var5);
   }

   override fun invoke(var1: Any, var2: Any, var3: Any, var4: Any, var5: Any, var6: Any): Any {
      return FunctionWithAllInvokes.DefaultImpls.invoke(this, var1, var2, var3, var4, var5, var6);
   }

   override fun invoke(var1: Any, var2: Any, var3: Any, var4: Any, var5: Any, var6: Any, var7: Any): Any {
      return FunctionWithAllInvokes.DefaultImpls.invoke(this, var1, var2, var3, var4, var5, var6, var7);
   }

   override fun invoke(var1: Any, var2: Any, var3: Any, var4: Any, var5: Any, var6: Any, var7: Any, var8: Any): Any {
      return FunctionWithAllInvokes.DefaultImpls.invoke(this, var1, var2, var3, var4, var5, var6, var7, var8);
   }

   override fun invoke(var1: Any, var2: Any, var3: Any, var4: Any, var5: Any, var6: Any, var7: Any, var8: Any, var9: Any): Any {
      return FunctionWithAllInvokes.DefaultImpls.invoke(this, var1, var2, var3, var4, var5, var6, var7, var8, var9);
   }

   override fun invoke(var1: Any, var2: Any, var3: Any, var4: Any, var5: Any, var6: Any, var7: Any, var8: Any, var9: Any, var10: Any): Any {
      return FunctionWithAllInvokes.DefaultImpls.invoke(this, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10);
   }

   override fun invoke(var1: Any, var2: Any, var3: Any, var4: Any, var5: Any, var6: Any, var7: Any, var8: Any, var9: Any, var10: Any, var11: Any): Any {
      return FunctionWithAllInvokes.DefaultImpls.invoke(this, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11);
   }

   override fun invoke(var1: Any, var2: Any, var3: Any, var4: Any, var5: Any, var6: Any, var7: Any, var8: Any, var9: Any, var10: Any, var11: Any, var12: Any): Any {
      return FunctionWithAllInvokes.DefaultImpls.invoke(this, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12);
   }

   override fun invoke(
      var1: Any, var2: Any, var3: Any, var4: Any, var5: Any, var6: Any, var7: Any, var8: Any, var9: Any, var10: Any, var11: Any, var12: Any, var13: Any
   ): Any {
      return FunctionWithAllInvokes.DefaultImpls.invoke(this, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13);
   }

   override fun invoke(
      var1: Any,
      var2: Any,
      var3: Any,
      var4: Any,
      var5: Any,
      var6: Any,
      var7: Any,
      var8: Any,
      var9: Any,
      var10: Any,
      var11: Any,
      var12: Any,
      var13: Any,
      var14: Any
   ): Any {
      return FunctionWithAllInvokes.DefaultImpls.invoke(this, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13, var14);
   }

   override fun invoke(
      var1: Any,
      var2: Any,
      var3: Any,
      var4: Any,
      var5: Any,
      var6: Any,
      var7: Any,
      var8: Any,
      var9: Any,
      var10: Any,
      var11: Any,
      var12: Any,
      var13: Any,
      var14: Any,
      var15: Any
   ): Any {
      return FunctionWithAllInvokes.DefaultImpls.invoke(this, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13, var14, var15);
   }

   override fun invoke(
      var1: Any,
      var2: Any,
      var3: Any,
      var4: Any,
      var5: Any,
      var6: Any,
      var7: Any,
      var8: Any,
      var9: Any,
      var10: Any,
      var11: Any,
      var12: Any,
      var13: Any,
      var14: Any,
      var15: Any,
      var16: Any
   ): Any {
      return FunctionWithAllInvokes.DefaultImpls.invoke(
         this, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13, var14, var15, var16
      );
   }

   override fun invoke(
      var1: Any,
      var2: Any,
      var3: Any,
      var4: Any,
      var5: Any,
      var6: Any,
      var7: Any,
      var8: Any,
      var9: Any,
      var10: Any,
      var11: Any,
      var12: Any,
      var13: Any,
      var14: Any,
      var15: Any,
      var16: Any,
      var17: Any
   ): Any {
      return FunctionWithAllInvokes.DefaultImpls.invoke(
         this, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13, var14, var15, var16, var17
      );
   }

   override fun invoke(
      var1: Any,
      var2: Any,
      var3: Any,
      var4: Any,
      var5: Any,
      var6: Any,
      var7: Any,
      var8: Any,
      var9: Any,
      var10: Any,
      var11: Any,
      var12: Any,
      var13: Any,
      var14: Any,
      var15: Any,
      var16: Any,
      var17: Any,
      var18: Any
   ): Any {
      return FunctionWithAllInvokes.DefaultImpls.invoke(
         this, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13, var14, var15, var16, var17, var18
      );
   }

   override fun invoke(
      var1: Any,
      var2: Any,
      var3: Any,
      var4: Any,
      var5: Any,
      var6: Any,
      var7: Any,
      var8: Any,
      var9: Any,
      var10: Any,
      var11: Any,
      var12: Any,
      var13: Any,
      var14: Any,
      var15: Any,
      var16: Any,
      var17: Any,
      var18: Any,
      var19: Any
   ): Any {
      return FunctionWithAllInvokes.DefaultImpls.invoke(
         this, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13, var14, var15, var16, var17, var18, var19
      );
   }

   override fun invoke(
      var1: Any,
      var2: Any,
      var3: Any,
      var4: Any,
      var5: Any,
      var6: Any,
      var7: Any,
      var8: Any,
      var9: Any,
      var10: Any,
      var11: Any,
      var12: Any,
      var13: Any,
      var14: Any,
      var15: Any,
      var16: Any,
      var17: Any,
      var18: Any,
      var19: Any,
      var20: Any
   ): Any {
      return FunctionWithAllInvokes.DefaultImpls.invoke(
         this, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13, var14, var15, var16, var17, var18, var19, var20
      );
   }

   override fun invoke(
      var1: Any,
      var2: Any,
      var3: Any,
      var4: Any,
      var5: Any,
      var6: Any,
      var7: Any,
      var8: Any,
      var9: Any,
      var10: Any,
      var11: Any,
      var12: Any,
      var13: Any,
      var14: Any,
      var15: Any,
      var16: Any,
      var17: Any,
      var18: Any,
      var19: Any,
      var20: Any,
      var21: Any
   ): Any {
      return FunctionWithAllInvokes.DefaultImpls.invoke(
         this, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13, var14, var15, var16, var17, var18, var19, var20, var21
      );
   }

   override fun invoke(
      var1: Any,
      var2: Any,
      var3: Any,
      var4: Any,
      var5: Any,
      var6: Any,
      var7: Any,
      var8: Any,
      var9: Any,
      var10: Any,
      var11: Any,
      var12: Any,
      var13: Any,
      var14: Any,
      var15: Any,
      var16: Any,
      var17: Any,
      var18: Any,
      var19: Any,
      var20: Any,
      var21: Any,
      var22: Any
   ): Any {
      return FunctionWithAllInvokes.DefaultImpls.invoke(
         this, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13, var14, var15, var16, var17, var18, var19, var20, var21, var22
      );
   }

   public override fun toString(): String {
      return ReflectionObjectRenderer.INSTANCE.renderFunction(this.getDescriptor());
   }
}
