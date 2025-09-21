package kotlin.reflect.jvm.internal.impl.load.kotlin.header;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.load.java.JvmAnnotationNames;
import kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmMetadataVersion;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ClassLiteralValue;

public class ReadKotlinClassHeaderAnnotationVisitor implements KotlinJvmBinaryClass.AnnotationVisitor {
   private static final Map<ClassId, KotlinClassHeader.Kind> HEADER_KINDS;
   private static final boolean IGNORE_OLD_METADATA = "true".equals(System.getProperty("kotlin.ignore.old.metadata"));
   private String[] data;
   private int extraInt;
   private String extraString;
   private KotlinClassHeader.Kind headerKind;
   private String[] incompatibleData;
   private int[] metadataVersionArray = null;
   private String packageName;
   private String[] strings;

   static {
      HashMap var0 = new HashMap();
      HEADER_KINDS = var0;
      var0.put(ClassId.topLevel(new FqName("kotlin.jvm.internal.KotlinClass")), KotlinClassHeader.Kind.CLASS);
      var0.put(ClassId.topLevel(new FqName("kotlin.jvm.internal.KotlinFileFacade")), KotlinClassHeader.Kind.FILE_FACADE);
      var0.put(ClassId.topLevel(new FqName("kotlin.jvm.internal.KotlinMultifileClass")), KotlinClassHeader.Kind.MULTIFILE_CLASS);
      var0.put(ClassId.topLevel(new FqName("kotlin.jvm.internal.KotlinMultifileClassPart")), KotlinClassHeader.Kind.MULTIFILE_CLASS_PART);
      var0.put(ClassId.topLevel(new FqName("kotlin.jvm.internal.KotlinSyntheticClass")), KotlinClassHeader.Kind.SYNTHETIC_CLASS);
   }

   public ReadKotlinClassHeaderAnnotationVisitor() {
      this.extraString = null;
      this.extraInt = 0;
      this.packageName = null;
      this.data = null;
      this.strings = null;
      this.incompatibleData = null;
      this.headerKind = null;
   }

   private boolean shouldHaveData() {
      boolean var1;
      if (this.headerKind != KotlinClassHeader.Kind.CLASS
         && this.headerKind != KotlinClassHeader.Kind.FILE_FACADE
         && this.headerKind != KotlinClassHeader.Kind.MULTIFILE_CLASS_PART) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   public KotlinClassHeader createHeader() {
      if (this.headerKind != null && this.metadataVersionArray != null) {
         int[] var2 = this.metadataVersionArray;
         boolean var1;
         if ((this.extraInt & 8) != 0) {
            var1 = true;
         } else {
            var1 = false;
         }

         JvmMetadataVersion var3 = new JvmMetadataVersion(var2, var1);
         if (!var3.isCompatible()) {
            this.incompatibleData = this.data;
            this.data = null;
         } else if (this.shouldHaveData() && this.data == null) {
            return null;
         }

         return new KotlinClassHeader(this.headerKind, var3, this.data, this.incompatibleData, this.strings, this.extraString, this.extraInt, this.packageName);
      } else {
         return null;
      }
   }

   @Override
   public KotlinJvmBinaryClass.AnnotationArgumentVisitor visitAnnotation(ClassId var1, SourceElement var2) {
      if (var1 == null) {
         $$$reportNull$$$0(0);
      }

      if (var2 == null) {
         $$$reportNull$$$0(1);
      }

      if (var1.asSingleFqName().equals(JvmAnnotationNames.METADATA_FQ_NAME)) {
         return new ReadKotlinClassHeaderAnnotationVisitor.KotlinMetadataArgumentVisitor(this);
      } else if (IGNORE_OLD_METADATA) {
         return null;
      } else if (this.headerKind != null) {
         return null;
      } else {
         KotlinClassHeader.Kind var3 = HEADER_KINDS.get(var1);
         if (var3 != null) {
            this.headerKind = var3;
            return new ReadKotlinClassHeaderAnnotationVisitor.OldDeprecatedAnnotationArgumentVisitor(this);
         } else {
            return null;
         }
      }
   }

   @Override
   public void visitEnd() {
   }

   private abstract static class CollectStringArrayAnnotationVisitor implements KotlinJvmBinaryClass.AnnotationArrayArgumentVisitor {
      private final List<String> strings = new ArrayList<>();

      public CollectStringArrayAnnotationVisitor() {
      }

      @Override
      public void visit(Object var1) {
         if (var1 instanceof String) {
            this.strings.add((String)var1);
         }
      }

      @Override
      public KotlinJvmBinaryClass.AnnotationArgumentVisitor visitAnnotation(ClassId var1) {
         if (var1 == null) {
            $$$reportNull$$$0(3);
         }

         return null;
      }

      @Override
      public void visitClassLiteral(ClassLiteralValue var1) {
         if (var1 == null) {
            $$$reportNull$$$0(2);
         }
      }

      @Override
      public void visitEnd() {
         this.visitEnd(this.strings.toArray(new String[0]));
      }

      protected abstract void visitEnd(String[] var1);

      @Override
      public void visitEnum(ClassId var1, Name var2) {
         if (var1 == null) {
            $$$reportNull$$$0(0);
         }

         if (var2 == null) {
            $$$reportNull$$$0(1);
         }
      }
   }

   private class KotlinMetadataArgumentVisitor implements KotlinJvmBinaryClass.AnnotationArgumentVisitor {
      final ReadKotlinClassHeaderAnnotationVisitor this$0;

      private KotlinMetadataArgumentVisitor(ReadKotlinClassHeaderAnnotationVisitor var1) {
         this.this$0 = var1;
      }

      private KotlinJvmBinaryClass.AnnotationArrayArgumentVisitor dataArrayVisitor() {
         return new ReadKotlinClassHeaderAnnotationVisitor.CollectStringArrayAnnotationVisitor(this) {
            final ReadKotlinClassHeaderAnnotationVisitor.KotlinMetadataArgumentVisitor this$1;

            {
               this.this$1 = var1;
            }

            @Override
            protected void visitEnd(String[] var1) {
               if (var1 == null) {
                  $$$reportNull$$$0(0);
               }

               this.this$1.this$0.data = var1;
            }
         };
      }

      private KotlinJvmBinaryClass.AnnotationArrayArgumentVisitor stringsArrayVisitor() {
         return new ReadKotlinClassHeaderAnnotationVisitor.CollectStringArrayAnnotationVisitor(this) {
            final ReadKotlinClassHeaderAnnotationVisitor.KotlinMetadataArgumentVisitor this$1;

            {
               this.this$1 = var1;
            }

            @Override
            protected void visitEnd(String[] var1) {
               if (var1 == null) {
                  $$$reportNull$$$0(0);
               }

               this.this$1.this$0.strings = var1;
            }
         };
      }

      @Override
      public void visit(Name var1, Object var2) {
         if (var1 != null) {
            String var3 = var1.asString();
            if ("k".equals(var3)) {
               if (var2 instanceof Integer) {
                  this.this$0.headerKind = KotlinClassHeader.Kind.getById((Integer)var2);
               }
            } else if ("mv".equals(var3)) {
               if (var2 instanceof int[]) {
                  this.this$0.metadataVersionArray = (int[])var2;
               }
            } else if ("xs".equals(var3)) {
               if (var2 instanceof String) {
                  this.this$0.extraString = (String)var2;
               }
            } else if ("xi".equals(var3)) {
               if (var2 instanceof Integer) {
                  this.this$0.extraInt = (Integer)var2;
               }
            } else if ("pn".equals(var3) && var2 instanceof String) {
               this.this$0.packageName = (String)var2;
            }
         }
      }

      @Override
      public KotlinJvmBinaryClass.AnnotationArgumentVisitor visitAnnotation(Name var1, ClassId var2) {
         if (var1 == null) {
            $$$reportNull$$$0(6);
         }

         if (var2 == null) {
            $$$reportNull$$$0(7);
         }

         return null;
      }

      @Override
      public KotlinJvmBinaryClass.AnnotationArrayArgumentVisitor visitArray(Name var1) {
         if (var1 == null) {
            $$$reportNull$$$0(2);
         }

         String var2 = var1.asString();
         if ("d1".equals(var2)) {
            return this.dataArrayVisitor();
         } else {
            return "d2".equals(var2) ? this.stringsArrayVisitor() : null;
         }
      }

      @Override
      public void visitClassLiteral(Name var1, ClassLiteralValue var2) {
         if (var1 == null) {
            $$$reportNull$$$0(0);
         }

         if (var2 == null) {
            $$$reportNull$$$0(1);
         }
      }

      @Override
      public void visitEnd() {
      }

      @Override
      public void visitEnum(Name var1, ClassId var2, Name var3) {
         if (var1 == null) {
            $$$reportNull$$$0(3);
         }

         if (var2 == null) {
            $$$reportNull$$$0(4);
         }

         if (var3 == null) {
            $$$reportNull$$$0(5);
         }
      }
   }

   private class OldDeprecatedAnnotationArgumentVisitor implements KotlinJvmBinaryClass.AnnotationArgumentVisitor {
      final ReadKotlinClassHeaderAnnotationVisitor this$0;

      private OldDeprecatedAnnotationArgumentVisitor(ReadKotlinClassHeaderAnnotationVisitor var1) {
         this.this$0 = var1;
      }

      private KotlinJvmBinaryClass.AnnotationArrayArgumentVisitor dataArrayVisitor() {
         return new ReadKotlinClassHeaderAnnotationVisitor.CollectStringArrayAnnotationVisitor(this) {
            final ReadKotlinClassHeaderAnnotationVisitor.OldDeprecatedAnnotationArgumentVisitor this$1;

            {
               this.this$1 = var1;
            }

            @Override
            protected void visitEnd(String[] var1) {
               if (var1 == null) {
                  $$$reportNull$$$0(0);
               }

               this.this$1.this$0.data = var1;
            }
         };
      }

      private KotlinJvmBinaryClass.AnnotationArrayArgumentVisitor stringsArrayVisitor() {
         return new ReadKotlinClassHeaderAnnotationVisitor.CollectStringArrayAnnotationVisitor(this) {
            final ReadKotlinClassHeaderAnnotationVisitor.OldDeprecatedAnnotationArgumentVisitor this$1;

            {
               this.this$1 = var1;
            }

            @Override
            protected void visitEnd(String[] var1) {
               if (var1 == null) {
                  $$$reportNull$$$0(0);
               }

               this.this$1.this$0.strings = var1;
            }
         };
      }

      @Override
      public void visit(Name var1, Object var2) {
         if (var1 != null) {
            String var4 = var1.asString();
            if ("version".equals(var4)) {
               if (var2 instanceof int[]) {
                  this.this$0.metadataVersionArray = (int[])var2;
               }
            } else if ("multifileClassName".equals(var4)) {
               ReadKotlinClassHeaderAnnotationVisitor var3 = this.this$0;
               String var5;
               if (var2 instanceof String) {
                  var5 = (String)var2;
               } else {
                  var5 = null;
               }

               var3.extraString = var5;
            }
         }
      }

      @Override
      public KotlinJvmBinaryClass.AnnotationArgumentVisitor visitAnnotation(Name var1, ClassId var2) {
         if (var1 == null) {
            $$$reportNull$$$0(6);
         }

         if (var2 == null) {
            $$$reportNull$$$0(7);
         }

         return null;
      }

      @Override
      public KotlinJvmBinaryClass.AnnotationArrayArgumentVisitor visitArray(Name var1) {
         if (var1 == null) {
            $$$reportNull$$$0(2);
         }

         String var2 = var1.asString();
         if ("data".equals(var2) || "filePartClassNames".equals(var2)) {
            return this.dataArrayVisitor();
         } else {
            return "strings".equals(var2) ? this.stringsArrayVisitor() : null;
         }
      }

      @Override
      public void visitClassLiteral(Name var1, ClassLiteralValue var2) {
         if (var1 == null) {
            $$$reportNull$$$0(0);
         }

         if (var2 == null) {
            $$$reportNull$$$0(1);
         }
      }

      @Override
      public void visitEnd() {
      }

      @Override
      public void visitEnum(Name var1, ClassId var2, Name var3) {
         if (var1 == null) {
            $$$reportNull$$$0(3);
         }

         if (var2 == null) {
            $$$reportNull$$$0(4);
         }

         if (var3 == null) {
            $$$reportNull$$$0(5);
         }
      }
   }
}
