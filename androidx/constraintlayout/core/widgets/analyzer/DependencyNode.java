package androidx.constraintlayout.core.widgets.analyzer;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class DependencyNode implements Dependency {
   public boolean delegateToWidgetRun;
   List<Dependency> dependencies;
   int margin;
   DimensionDependency marginDependency;
   int marginFactor;
   public boolean readyToSolve;
   public boolean resolved;
   WidgetRun run;
   List<DependencyNode> targets;
   DependencyNode.Type type;
   public Dependency updateDelegate = null;
   public int value;

   public DependencyNode(WidgetRun var1) {
      this.delegateToWidgetRun = false;
      this.readyToSolve = false;
      this.type = DependencyNode.Type.UNKNOWN;
      this.marginFactor = 1;
      this.marginDependency = null;
      this.resolved = false;
      this.dependencies = new ArrayList<>();
      this.targets = new ArrayList<>();
      this.run = var1;
   }

   public void addDependency(Dependency var1) {
      this.dependencies.add(var1);
      if (this.resolved) {
         var1.update(var1);
      }
   }

   public void clear() {
      this.targets.clear();
      this.dependencies.clear();
      this.resolved = false;
      this.value = 0;
      this.readyToSolve = false;
      this.delegateToWidgetRun = false;
   }

   public String name() {
      String var1 = this.run.widget.getDebugName();
      if (this.type != DependencyNode.Type.LEFT && this.type != DependencyNode.Type.RIGHT) {
         StringBuilder var4 = new StringBuilder();
         var4.append(var1);
         var4.append("_VERTICAL");
         var1 = var4.toString();
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append(var1);
         var2.append("_HORIZONTAL");
         var1 = var2.toString();
      }

      StringBuilder var5 = new StringBuilder();
      var5.append(var1);
      var5.append(":");
      var5.append(this.type.name());
      return var5.toString();
   }

   public void resolve(int var1) {
      if (!this.resolved) {
         this.resolved = true;
         this.value = var1;

         for (Dependency var3 : this.dependencies) {
            var3.update(var3);
         }
      }
   }

   @Override
   public String toString() {
      StringBuilder var2 = new StringBuilder();
      var2.append(this.run.widget.getDebugName());
      var2.append(":");
      var2.append(this.type);
      var2.append("(");
      Object var1;
      if (this.resolved) {
         var1 = this.value;
      } else {
         var1 = "unresolved";
      }

      var2.append(var1);
      var2.append(") <t=");
      var2.append(this.targets.size());
      var2.append(":d=");
      var2.append(this.dependencies.size());
      var2.append(">");
      return var2.toString();
   }

   @Override
   public void update(Dependency var1) {
      Iterator var5 = this.targets.iterator();

      while (var5.hasNext()) {
         if (!((DependencyNode)var5.next()).resolved) {
            return;
         }
      }

      this.readyToSolve = true;
      var1 = this.updateDelegate;
      if (var1 != null) {
         var1.update(this);
      }

      if (this.delegateToWidgetRun) {
         this.run.update(this);
      } else {
         DependencyNode var7 = null;
         int var2 = 0;

         for (DependencyNode var3 : this.targets) {
            if (!(var3 instanceof DimensionDependency)) {
               var2++;
               var7 = var3;
            }
         }

         if (var7 != null && var2 == 1 && var7.resolved) {
            DimensionDependency var9 = this.marginDependency;
            if (var9 != null) {
               if (!var9.resolved) {
                  return;
               }

               this.margin = this.marginFactor * this.marginDependency.value;
            }

            this.resolve(var7.value + this.margin);
         }

         var1 = this.updateDelegate;
         if (var1 != null) {
            var1.update(this);
         }
      }
   }

   static enum Type {
      BASELINE,
      BOTTOM,
      HORIZONTAL_DIMENSION,
      LEFT,
      RIGHT,
      TOP,
      UNKNOWN,
      VERTICAL_DIMENSION;
      private static final DependencyNode.Type[] $VALUES;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         DependencyNode.Type var0 = new DependencyNode.Type();
         UNKNOWN = var0;
         DependencyNode.Type var1 = new DependencyNode.Type();
         HORIZONTAL_DIMENSION = var1;
         DependencyNode.Type var2 = new DependencyNode.Type();
         VERTICAL_DIMENSION = var2;
         DependencyNode.Type var7 = new DependencyNode.Type();
         LEFT = var7;
         DependencyNode.Type var3 = new DependencyNode.Type();
         RIGHT = var3;
         DependencyNode.Type var4 = new DependencyNode.Type();
         TOP = var4;
         DependencyNode.Type var6 = new DependencyNode.Type();
         BOTTOM = var6;
         DependencyNode.Type var5 = new DependencyNode.Type();
         BASELINE = var5;
         $VALUES = new DependencyNode.Type[]{var0, var1, var2, var7, var3, var4, var6, var5};
      }
   }
}
