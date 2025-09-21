package kotlin.reflect.jvm.internal.impl.load.java;

import java.util.Arrays;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaPackage;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;

public interface JavaClassFinder {
   JavaClass findClass(JavaClassFinder.Request var1);

   JavaPackage findPackage(FqName var1);

   Set<String> knownClassNamesInPackage(FqName var1);

   public static final class Request {
      private final ClassId classId;
      private final JavaClass outerClass;
      private final byte[] previouslyFoundClassFileContent;

      public Request(ClassId var1, byte[] var2, JavaClass var3) {
         Intrinsics.checkNotNullParameter(var1, "classId");
         super();
         this.classId = var1;
         this.previouslyFoundClassFileContent = var2;
         this.outerClass = var3;
      }

      @Override
      public boolean equals(Object var1) {
         if (this == var1) {
            return true;
         } else if (!(var1 instanceof JavaClassFinder.Request)) {
            return false;
         } else {
            var1 = var1;
            if (!Intrinsics.areEqual(this.classId, var1.classId)) {
               return false;
            } else {
               return !Intrinsics.areEqual(this.previouslyFoundClassFileContent, var1.previouslyFoundClassFileContent)
                  ? false
                  : Intrinsics.areEqual(this.outerClass, var1.outerClass);
            }
         }
      }

      public final ClassId getClassId() {
         return this.classId;
      }

      @Override
      public int hashCode() {
         int var3 = this.classId.hashCode();
         byte[] var4 = this.previouslyFoundClassFileContent;
         int var2 = 0;
         int var1;
         if (var4 == null) {
            var1 = 0;
         } else {
            var1 = Arrays.hashCode(var4);
         }

         JavaClass var5 = this.outerClass;
         if (var5 != null) {
            var2 = var5.hashCode();
         }

         return (var3 * 31 + var1) * 31 + var2;
      }

      @Override
      public String toString() {
         StringBuilder var1 = new StringBuilder();
         var1.append("Request(classId=");
         var1.append(this.classId);
         var1.append(", previouslyFoundClassFileContent=");
         var1.append(Arrays.toString(this.previouslyFoundClassFileContent));
         var1.append(", outerClass=");
         var1.append(this.outerClass);
         var1.append(')');
         return var1.toString();
      }
   }
}
