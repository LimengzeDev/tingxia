package androidx.transition;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class TransitionValues {
   final ArrayList<Transition> mTargetedTransitions;
   public final Map<String, Object> values = new HashMap<>();
   public View view;

   @Deprecated
   public TransitionValues() {
      this.mTargetedTransitions = new ArrayList<>();
   }

   public TransitionValues(View var1) {
      this.mTargetedTransitions = new ArrayList<>();
      this.view = var1;
   }

   @Override
   public boolean equals(Object var1) {
      if (var1 instanceof TransitionValues) {
         View var2 = this.view;
         var1 = var1;
         if (var2 == var1.view && this.values.equals(var1.values)) {
            return true;
         }
      }

      return false;
   }

   @Override
   public int hashCode() {
      return this.view.hashCode() * 31 + this.values.hashCode();
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("TransitionValues@");
      var1.append(Integer.toHexString(this.hashCode()));
      var1.append(":\n");
      String var5 = var1.toString();
      StringBuilder var2 = new StringBuilder();
      var2.append(var5);
      var2.append("    view = ");
      var2.append(this.view);
      var2.append("\n");
      String var6 = var2.toString();
      var2 = new StringBuilder();
      var2.append(var6);
      var2.append("    values:");
      String var7 = var2.toString();

      for (String var3 : this.values.keySet()) {
         StringBuilder var4 = new StringBuilder();
         var4.append(var7);
         var4.append("    ");
         var4.append(var3);
         var4.append(": ");
         var4.append(this.values.get(var3));
         var4.append("\n");
         var7 = var4.toString();
      }

      return var7;
   }
}
