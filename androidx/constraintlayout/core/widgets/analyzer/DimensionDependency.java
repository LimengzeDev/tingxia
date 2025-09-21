package androidx.constraintlayout.core.widgets.analyzer;

class DimensionDependency extends DependencyNode {
   public int wrapValue;

   public DimensionDependency(WidgetRun var1) {
      super(var1);
      if (var1 instanceof HorizontalWidgetRun) {
         this.type = DependencyNode.Type.HORIZONTAL_DIMENSION;
      } else {
         this.type = DependencyNode.Type.VERTICAL_DIMENSION;
      }
   }

   @Override
   public void resolve(int var1) {
      if (!this.resolved) {
         this.resolved = true;
         this.value = var1;

         for (Dependency var2 : this.dependencies) {
            var2.update(var2);
         }
      }
   }
}
