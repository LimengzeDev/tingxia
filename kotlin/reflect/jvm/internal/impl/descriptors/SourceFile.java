package kotlin.reflect.jvm.internal.impl.descriptors;

public interface SourceFile {
   SourceFile NO_SOURCE_FILE = new SourceFile() {
      @Override
      public String getName() {
         return null;
      }
   };

   String getName();
}
