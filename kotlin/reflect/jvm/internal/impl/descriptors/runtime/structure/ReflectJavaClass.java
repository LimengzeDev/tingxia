package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SpreadBuilder;
import kotlin.reflect.jvm.internal.impl.descriptors.Visibility;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClassifierType;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaRecordComponent;
import kotlin.reflect.jvm.internal.impl.load.java.structure.LightClassOriginKind;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.sequences.SequencesKt;

public final class ReflectJavaClass extends ReflectJavaElement implements ReflectJavaAnnotationOwner, ReflectJavaModifierListOwner, JavaClass {
   private final Class<?> klass;

   public ReflectJavaClass(Class<?> var1) {
      Intrinsics.checkNotNullParameter(var1, "klass");
      super();
      this.klass = var1;
   }

   private final boolean isEnumValuesOrValueOf(Method var1) {
      String var4 = var1.getName();
      boolean var3 = Intrinsics.areEqual(var4, "values");
      boolean var2 = true;
      if (var3) {
         Class[] var5 = var1.getParameterTypes();
         Intrinsics.checkNotNullExpressionValue(var5, "method.parameterTypes");
         if (var5.length == 0) {
            return var2;
         }
      } else if (Intrinsics.areEqual(var4, "valueOf")) {
         var2 = Arrays.equals((Object[])var1.getParameterTypes(), (Object[])(new Class[]{String.class}));
         return var2;
      }

      return false;
   }

   @Override
   public boolean equals(Object var1) {
      boolean var2;
      if (var1 instanceof ReflectJavaClass && Intrinsics.areEqual(this.klass, ((ReflectJavaClass)var1).klass)) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public ReflectJavaAnnotation findAnnotation(FqName var1) {
      return ReflectJavaAnnotationOwner.DefaultImpls.findAnnotation(this, var1);
   }

   public List<ReflectJavaAnnotation> getAnnotations() {
      return ReflectJavaAnnotationOwner.DefaultImpls.getAnnotations(this);
   }

   public List<ReflectJavaConstructor> getConstructors() {
      Constructor[] var1 = this.klass.getDeclaredConstructors();
      Intrinsics.checkNotNullExpressionValue(var1, "klass.declaredConstructors");
      return SequencesKt.toList(SequencesKt.map(SequencesKt.filterNot(ArraysKt.asSequence(var1), <unrepresentable>.INSTANCE), <unrepresentable>.INSTANCE));
   }

   public Class<?> getElement() {
      return this.klass;
   }

   public List<ReflectJavaField> getFields() {
      Field[] var1 = this.klass.getDeclaredFields();
      Intrinsics.checkNotNullExpressionValue(var1, "klass.declaredFields");
      return SequencesKt.toList(SequencesKt.map(SequencesKt.filterNot(ArraysKt.asSequence(var1), <unrepresentable>.INSTANCE), <unrepresentable>.INSTANCE));
   }

   @Override
   public FqName getFqName() {
      FqName var1 = ReflectClassUtilKt.getClassId(this.klass).asSingleFqName();
      Intrinsics.checkNotNullExpressionValue(var1, "klass.classId.asSingleFqName()");
      return var1;
   }

   public List<Name> getInnerClassNames() {
      Class[] var1 = this.klass.getDeclaredClasses();
      Intrinsics.checkNotNullExpressionValue(var1, "klass.declaredClasses");
      return SequencesKt.toList(
         SequencesKt.mapNotNull(SequencesKt.filterNot(ArraysKt.asSequence(var1), <unrepresentable>.INSTANCE), <unrepresentable>.INSTANCE)
      );
   }

   @Override
   public LightClassOriginKind getLightClassOriginKind() {
      return null;
   }

   public List<ReflectJavaMethod> getMethods() {
      Method[] var1 = this.klass.getDeclaredMethods();
      Intrinsics.checkNotNullExpressionValue(var1, "klass.declaredMethods");
      return SequencesKt.toList(
         SequencesKt.map(SequencesKt.filter(ArraysKt.asSequence(var1), (Function1<? super Method, Boolean>)(new Function1<Method, Boolean>(this) {
            final ReflectJavaClass this$0;

            {
               this.this$0 = var1;
            }

            public final boolean invoke(Method var1) {
               boolean var2 = var1.isSynthetic();
               boolean var3 = true;
               if (!var2) {
                  if (!this.this$0.isEnum()) {
                     return var3;
                  }

                  ReflectJavaClass var4 = this.this$0;
                  Intrinsics.checkNotNullExpressionValue(var1, "method");
                  if (!var4.isEnumValuesOrValueOf(var1)) {
                     return var3;
                  }
               }

               return false;
            }
         })), <unrepresentable>.INSTANCE)
      );
   }

   @Override
   public int getModifiers() {
      return this.klass.getModifiers();
   }

   @Override
   public Name getName() {
      Name var1 = Name.identifier(this.klass.getSimpleName());
      Intrinsics.checkNotNullExpressionValue(var1, "identifier(klass.simpleName)");
      return var1;
   }

   public ReflectJavaClass getOuterClass() {
      Class var1 = this.klass.getDeclaringClass();
      ReflectJavaClass var2;
      if (var1 == null) {
         var2 = null;
      } else {
         var2 = new ReflectJavaClass(var1);
      }

      return var2;
   }

   @Override
   public Collection<JavaClassifierType> getPermittedTypes() {
      return CollectionsKt.emptyList();
   }

   @Override
   public Collection<JavaRecordComponent> getRecordComponents() {
      return CollectionsKt.emptyList();
   }

   @Override
   public Collection<JavaClassifierType> getSupertypes() {
      if (Intrinsics.areEqual(this.klass, Object.class)) {
         return CollectionsKt.emptyList();
      } else {
         SpreadBuilder var3 = new SpreadBuilder(2);
         Type var2 = this.klass.getGenericSuperclass();
         Type var1 = var2;
         if (var2 == null) {
            var1 = Object.class;
         }

         var3.add(var1);
         Type[] var4 = this.klass.getGenericInterfaces();
         Intrinsics.checkNotNullExpressionValue(var4, "klass.genericInterfaces");
         var3.addSpread(var4);
         Iterable var6 = CollectionsKt.listOf(var3.toArray(new Type[var3.size()]));
         Collection var5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(var6, 10));
         Iterator var7 = var6.iterator();

         while (var7.hasNext()) {
            var5.add(new ReflectJavaClassifierType((Type)var7.next()));
         }

         return var5;
      }
   }

   @Override
   public List<ReflectJavaTypeParameter> getTypeParameters() {
      TypeVariable[] var3 = this.klass.getTypeParameters();
      Intrinsics.checkNotNullExpressionValue(var3, "klass.typeParameters");
      Object[] var4 = var3;
      Collection var5 = new ArrayList(var4.length);
      int var2 = var4.length;

      for (int var1 = 0; var1 < var2; var1++) {
         var5.add(new ReflectJavaTypeParameter((TypeVariable<?>)var4[var1]));
      }

      return (List<ReflectJavaTypeParameter>)var5;
   }

   @Override
   public Visibility getVisibility() {
      return ReflectJavaModifierListOwner.DefaultImpls.getVisibility(this);
   }

   @Override
   public boolean hasDefaultConstructor() {
      return false;
   }

   @Override
   public int hashCode() {
      return this.klass.hashCode();
   }

   @Override
   public boolean isAbstract() {
      return ReflectJavaModifierListOwner.DefaultImpls.isAbstract(this);
   }

   @Override
   public boolean isAnnotationType() {
      return this.klass.isAnnotation();
   }

   @Override
   public boolean isDeprecatedInJavaDoc() {
      return ReflectJavaAnnotationOwner.DefaultImpls.isDeprecatedInJavaDoc(this);
   }

   @Override
   public boolean isEnum() {
      return this.klass.isEnum();
   }

   @Override
   public boolean isFinal() {
      return ReflectJavaModifierListOwner.DefaultImpls.isFinal(this);
   }

   @Override
   public boolean isInterface() {
      return this.klass.isInterface();
   }

   @Override
   public boolean isRecord() {
      return false;
   }

   @Override
   public boolean isSealed() {
      return false;
   }

   @Override
   public boolean isStatic() {
      return ReflectJavaModifierListOwner.DefaultImpls.isStatic(this);
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append(this.getClass().getName());
      var1.append(": ");
      var1.append(this.klass);
      return var1.toString();
   }
}
