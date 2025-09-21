package kotlin.reflect.jvm.internal.impl.load.kotlin;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.text.StringsKt;

public class JvmDescriptorTypeWriter<T> {
   private T jvmCurrentType;
   private int jvmCurrentTypeArrayLevel;
   private final JvmTypeFactory<T> jvmTypeFactory;

   public void writeArrayEnd() {
   }

   public void writeArrayType() {
      if (this.jvmCurrentType == null) {
         this.jvmCurrentTypeArrayLevel++;
      }
   }

   public void writeClass(T var1) {
      Intrinsics.checkNotNullParameter(var1, "objectType");
      this.writeJvmTypeAsIs((T)var1);
   }

   protected final void writeJvmTypeAsIs(T var1) {
      Intrinsics.checkNotNullParameter(var1, "type");
      if (this.jvmCurrentType == null) {
         int var2 = this.jvmCurrentTypeArrayLevel;
         Object var3 = var1;
         if (var2 > 0) {
            var3 = this.jvmTypeFactory.createFromString(Intrinsics.stringPlus(StringsKt.repeat("[", var2), this.jvmTypeFactory.toString((T)var1)));
         }

         this.jvmCurrentType = (T)var3;
      }
   }

   public void writeTypeVariable(Name var1, T var2) {
      Intrinsics.checkNotNullParameter(var1, "name");
      Intrinsics.checkNotNullParameter(var2, "type");
      this.writeJvmTypeAsIs((T)var2);
   }
}
