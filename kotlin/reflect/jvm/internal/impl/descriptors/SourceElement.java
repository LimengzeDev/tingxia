package kotlin.reflect.jvm.internal.impl.descriptors;

public interface SourceElement {
   SourceElement NO_SOURCE = new SourceElement() {
      @Override
      public SourceFile getContainingFile() {
         SourceFile var1 = SourceFile.NO_SOURCE_FILE;
         if (var1 == null) {
            $$$reportNull$$$0(0);
         }

         return var1;
      }

      @Override
      public String toString() {
         return "NO_SOURCE";
      }
   };

   SourceFile getContainingFile();
}
