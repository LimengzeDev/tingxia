package androidx.constraintlayout.core.state;

import androidx.constraintlayout.core.state.helpers.Facade;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.core.widgets.HelperWidget;
import java.util.ArrayList;
import java.util.Collections;

public class HelperReference extends ConstraintReference implements Facade {
   private HelperWidget mHelperWidget;
   protected ArrayList<Object> mReferences = new ArrayList<>();
   protected final State mState;
   final State.Helper mType;

   public HelperReference(State var1, State.Helper var2) {
      super(var1);
      this.mState = var1;
      this.mType = var2;
   }

   public HelperReference add(Object... var1) {
      Collections.addAll(this.mReferences, var1);
      return this;
   }

   @Override
   public void apply() {
   }

   @Override
   public ConstraintWidget getConstraintWidget() {
      return this.getHelperWidget();
   }

   public HelperWidget getHelperWidget() {
      return this.mHelperWidget;
   }

   public State.Helper getType() {
      return this.mType;
   }

   public void setHelperWidget(HelperWidget var1) {
      this.mHelperWidget = var1;
   }
}
