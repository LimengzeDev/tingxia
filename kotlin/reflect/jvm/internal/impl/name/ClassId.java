package kotlin.reflect.jvm.internal.impl.name;

import kotlin.text.StringsKt;

public final class ClassId {
   static final boolean $assertionsDisabled = false;
   private final boolean local;
   private final FqName packageFqName;
   private final FqName relativeClassName;

   public ClassId(FqName var1, FqName var2, boolean var3) {
      if (var1 == null) {
         $$$reportNull$$$0(1);
      }

      if (var2 == null) {
         $$$reportNull$$$0(2);
      }

      super();
      this.packageFqName = var1;
      this.relativeClassName = var2;
      this.local = var3;
   }

   public ClassId(FqName var1, Name var2) {
      if (var1 == null) {
         $$$reportNull$$$0(3);
      }

      if (var2 == null) {
         $$$reportNull$$$0(4);
      }

      this(var1, FqName.topLevel(var2), false);
   }

   public static ClassId fromString(String var0) {
      if (var0 == null) {
         $$$reportNull$$$0(11);
      }

      return fromString(var0, false);
   }

   public static ClassId fromString(String var0, boolean var1) {
      if (var0 == null) {
         $$$reportNull$$$0(12);
      }

      String var2 = StringsKt.substringBeforeLast(var0, '/', "").replace('/', '.');
      var0 = StringsKt.substringAfterLast(var0, '/', var0);
      return new ClassId(new FqName(var2), new FqName(var0), var1);
   }

   public static ClassId topLevel(FqName var0) {
      if (var0 == null) {
         $$$reportNull$$$0(0);
      }

      return new ClassId(var0.parent(), var0.shortName());
   }

   public FqName asSingleFqName() {
      if (this.packageFqName.isRoot()) {
         FqName var2 = this.relativeClassName;
         if (var2 == null) {
            $$$reportNull$$$0(9);
         }

         return var2;
      } else {
         StringBuilder var1 = new StringBuilder();
         var1.append(this.packageFqName.asString());
         var1.append(".");
         var1.append(this.relativeClassName.asString());
         return new FqName(var1.toString());
      }
   }

   public String asString() {
      if (this.packageFqName.isRoot()) {
         String var3 = this.relativeClassName.asString();
         if (var3 == null) {
            $$$reportNull$$$0(13);
         }

         return var3;
      } else {
         StringBuilder var1 = new StringBuilder();
         var1.append(this.packageFqName.asString().replace('.', '/'));
         var1.append("/");
         var1.append(this.relativeClassName.asString());
         String var2 = var1.toString();
         if (var2 == null) {
            $$$reportNull$$$0(14);
         }

         return var2;
      }
   }

   public ClassId createNestedClassId(Name var1) {
      if (var1 == null) {
         $$$reportNull$$$0(8);
      }

      return new ClassId(this.getPackageFqName(), this.relativeClassName.child(var1), this.local);
   }

   @Override
   public boolean equals(Object var1) {
      boolean var2 = true;
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         var1 = var1;
         if (!this.packageFqName.equals(var1.packageFqName) || !this.relativeClassName.equals(var1.relativeClassName) || this.local != var1.local) {
            var2 = false;
         }

         return var2;
      } else {
         return false;
      }
   }

   public ClassId getOuterClassId() {
      FqName var1 = this.relativeClassName.parent();
      ClassId var2;
      if (var1.isRoot()) {
         var2 = null;
      } else {
         var2 = new ClassId(this.getPackageFqName(), var1, this.local);
      }

      return var2;
   }

   public FqName getPackageFqName() {
      FqName var1 = this.packageFqName;
      if (var1 == null) {
         $$$reportNull$$$0(5);
      }

      return var1;
   }

   public FqName getRelativeClassName() {
      FqName var1 = this.relativeClassName;
      if (var1 == null) {
         $$$reportNull$$$0(6);
      }

      return var1;
   }

   public Name getShortClassName() {
      Name var1 = this.relativeClassName.shortName();
      if (var1 == null) {
         $$$reportNull$$$0(7);
      }

      return var1;
   }

   @Override
   public int hashCode() {
      return (this.packageFqName.hashCode() * 31 + this.relativeClassName.hashCode()) * 31 + Boolean.valueOf(this.local).hashCode();
   }

   public boolean isLocal() {
      return this.local;
   }

   public boolean isNestedClass() {
      return this.relativeClassName.parent().isRoot() ^ true;
   }

   @Override
   public String toString() {
      String var2;
      if (this.packageFqName.isRoot()) {
         StringBuilder var1 = new StringBuilder();
         var1.append("/");
         var1.append(this.asString());
         var2 = var1.toString();
      } else {
         var2 = this.asString();
      }

      return var2;
   }
}
