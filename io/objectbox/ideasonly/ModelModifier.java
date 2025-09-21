package io.objectbox.ideasonly;

public class ModelModifier {
   public ModelModifier.EntityModifier entity(String var1) {
      return new ModelModifier.EntityModifier(this, "default", var1);
   }

   public class EntityModifier {
      final String name;
      final String schemaName;
      final ModelModifier this$0;

      EntityModifier(ModelModifier var1, String var2, String var3) {
         this.this$0 = var1;
         this.schemaName = var2;
         this.name = var3;
      }

      public ModelModifier.PropertyModifier property(String var1) {
         return this.this$0.new PropertyModifier(this.this$0, this, var1);
      }

      public void remove() {
      }

      public void renameTo(String var1) {
      }
   }

   public class PropertyModifier {
      final ModelModifier.EntityModifier entityModifier;
      final String name;
      final ModelModifier this$0;

      PropertyModifier(ModelModifier var1, ModelModifier.EntityModifier var2, String var3) {
         this.this$0 = var1;
         this.entityModifier = var2;
         this.name = var3;
      }

      public void remove() {
      }

      public void renameTo(String var1) {
      }
   }
}
