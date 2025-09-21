package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaField;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaLoadingKt;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaMember;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaMethod;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaNamedElement;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaRecordComponent;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;

public class ClassDeclaredMemberIndex implements DeclaredMemberIndex {
   private final Map<Name, JavaRecordComponent> components;
   private final Map<Name, JavaField> fields;
   private final JavaClass jClass;
   private final Function1<JavaMember, Boolean> memberFilter;
   private final Function1<JavaMethod, Boolean> methodFilter;
   private final Map<Name, List<JavaMethod>> methods;

   public ClassDeclaredMemberIndex(JavaClass var1, Function1<? super JavaMember, Boolean> var2) {
      Intrinsics.checkNotNullParameter(var1, "jClass");
      Intrinsics.checkNotNullParameter(var2, "memberFilter");
      super();
      this.jClass = var1;
      this.memberFilter = var2;
      var2 = (Function1)(new Function1<JavaMethod, Boolean>(this) {
         final ClassDeclaredMemberIndex this$0;

         {
            this.this$0 = var1;
         }

         public final boolean invoke(JavaMethod var1) {
            Intrinsics.checkNotNullParameter(var1, "m");
            boolean var2;
            if (this.this$0.memberFilter.invoke(var1) && !JavaLoadingKt.isObjectMethodInInterface(var1)) {
               var2 = true;
            } else {
               var2 = false;
            }

            return var2;
         }
      });
      this.methodFilter = var2;
      Sequence var7 = SequencesKt.filter(CollectionsKt.asSequence(var1.getMethods()), var2);
      Map var3 = new LinkedHashMap();

      for (Object var6 : var7) {
         Name var4 = ((JavaMethod)var6).getName();
         Object var13 = var3.get(var4);
         Object var8 = var13;
         if (var13 == null) {
            var8 = new ArrayList();
            var3.put(var4, var8);
         }

         ((List)var8).add(var6);
      }

      this.methods = var3;
      Sequence var14 = SequencesKt.filter(CollectionsKt.asSequence(this.jClass.getFields()), this.memberFilter);
      Map var9 = new LinkedHashMap();

      for (Object var19 : var14) {
         var9.put(((JavaField)var19).getName(), var19);
      }

      this.fields = var9;
      Iterable var20 = this.jClass.getRecordComponents();
      var2 = this.memberFilter;
      Collection var10 = new ArrayList();

      for (Object var23 : var20) {
         if ((Boolean)var2.invoke(var23)) {
            var10.add(var23);
         }
      }

      Iterable var17 = (List)var10;
      Map var11 = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(var17, 10)), 16));

      for (Object var18 : var17) {
         var11.put(((JavaRecordComponent)var18).getName(), var18);
      }

      this.components = var11;
   }

   @Override
   public JavaField findFieldByName(Name var1) {
      Intrinsics.checkNotNullParameter(var1, "name");
      return this.fields.get(var1);
   }

   @Override
   public Collection<JavaMethod> findMethodsByName(Name var1) {
      Intrinsics.checkNotNullParameter(var1, "name");
      List var2 = this.methods.get(var1);
      List var3 = var2;
      if (var2 == null) {
         var3 = CollectionsKt.emptyList();
      }

      return var3;
   }

   @Override
   public JavaRecordComponent findRecordComponentByName(Name var1) {
      Intrinsics.checkNotNullParameter(var1, "name");
      return this.components.get(var1);
   }

   @Override
   public Set<Name> getFieldNames() {
      Sequence var2 = SequencesKt.filter(CollectionsKt.asSequence(this.jClass.getFields()), this.memberFilter);
      Collection var1 = new LinkedHashSet();
      Iterator var3 = var2.iterator();

      while (var3.hasNext()) {
         var1.add(((JavaNamedElement)var3.next()).getName());
      }

      return (Set<Name>)var1;
   }

   @Override
   public Set<Name> getMethodNames() {
      Sequence var2 = SequencesKt.filter(CollectionsKt.asSequence(this.jClass.getMethods()), this.methodFilter);
      Collection var1 = new LinkedHashSet();
      Iterator var3 = var2.iterator();

      while (var3.hasNext()) {
         var1.add(((JavaNamedElement)var3.next()).getName());
      }

      return (Set<Name>)var1;
   }

   @Override
   public Set<Name> getRecordComponentNames() {
      return this.components.keySet();
   }
}
