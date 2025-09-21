package androidx.constraintlayout.core.state;

import androidx.constraintlayout.core.state.helpers.AlignHorizontallyReference;
import androidx.constraintlayout.core.state.helpers.AlignVerticallyReference;
import androidx.constraintlayout.core.state.helpers.BarrierReference;
import androidx.constraintlayout.core.state.helpers.GuidelineReference;
import androidx.constraintlayout.core.state.helpers.HorizontalChainReference;
import androidx.constraintlayout.core.state.helpers.VerticalChainReference;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.core.widgets.ConstraintWidgetContainer;
import androidx.constraintlayout.core.widgets.HelperWidget;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.HashMap;

public class State {
   static final int CONSTRAINT_RATIO = 2;
   static final int CONSTRAINT_SPREAD = 0;
   static final int CONSTRAINT_WRAP = 1;
   public static final Integer PARENT = 0;
   static final int UNKNOWN = -1;
   protected HashMap<Object, HelperReference> mHelperReferences;
   public final ConstraintReference mParent;
   protected HashMap<Object, Reference> mReferences = new HashMap<>();
   HashMap<String, ArrayList<String>> mTags;
   private int numHelpers;

   public State() {
      this.mHelperReferences = new HashMap<>();
      this.mTags = new HashMap<>();
      ConstraintReference var1 = new ConstraintReference(this);
      this.mParent = var1;
      this.numHelpers = 0;
      this.mReferences.put(PARENT, var1);
   }

   private String createHelperKey() {
      StringBuilder var2 = new StringBuilder();
      var2.append("__HELPER_KEY_");
      int var1 = this.numHelpers++;
      var2.append(var1);
      var2.append("__");
      return var2.toString();
   }

   public void apply(ConstraintWidgetContainer var1) {
      var1.removeAllChildren();
      this.mParent.getWidth().apply(this, var1, 0);
      this.mParent.getHeight().apply(this, var1, 1);

      for (Object var6 : this.mHelperReferences.keySet()) {
         HelperWidget var5 = this.mHelperReferences.get(var6).getHelperWidget();
         if (var5 != null) {
            Reference var3 = this.mReferences.get(var6);
            Object var2 = var3;
            if (var3 == null) {
               var2 = this.constraints(var6);
            }

            ((Reference)var2).setConstraintWidget(var5);
         }
      }

      for (Object var32 : this.mReferences.keySet()) {
         Reference var11 = this.mReferences.get(var32);
         if (var11 != this.mParent && var11.getFacade() instanceof HelperReference) {
            HelperWidget var34 = ((HelperReference)var11.getFacade()).getHelperWidget();
            if (var34 != null) {
               Reference var19 = this.mReferences.get(var32);
               var11 = var19;
               if (var19 == null) {
                  var11 = this.constraints(var32);
               }

               var11.setConstraintWidget(var34);
            }
         }
      }

      for (Reference var20 : this.mReferences.keySet()) {
         var20 = this.mReferences.get(var20);
         if (var20 != this.mParent) {
            ConstraintWidget var27 = var20.getConstraintWidget();
            var27.setDebugName(var20.getKey().toString());
            var27.setParent(null);
            if (var20.getFacade() instanceof GuidelineReference) {
               var20.apply();
            }

            var1.add(var27);
         } else {
            var20.setConstraintWidget(var1);
         }
      }

      for (Object var14 : this.mHelperReferences.keySet()) {
         HelperReference var22 = this.mHelperReferences.get(var14);
         if (var22.getHelperWidget() != null) {
            for (Object var28 : var22.mReferences) {
               var28 = this.mReferences.get(var28);
               var22.getHelperWidget().add(((Reference)var28).getConstraintWidget());
            }

            var22.apply();
         } else {
            var22.apply();
         }
      }

      for (HelperWidget var16 : this.mReferences.keySet()) {
         Reference var23 = this.mReferences.get(var16);
         if (var23 != this.mParent && var23.getFacade() instanceof HelperReference) {
            HelperReference var30 = (HelperReference)var23.getFacade();
            var16 = var30.getHelperWidget();
            if (var16 != null) {
               for (Object var33 : var30.mReferences) {
                  Reference var35 = this.mReferences.get(var33);
                  if (var35 != null) {
                     var16.add(var35.getConstraintWidget());
                  } else if (var33 instanceof Reference) {
                     var16.add(((Reference)var33).getConstraintWidget());
                  } else {
                     PrintStream var7 = System.out;
                     StringBuilder var36 = new StringBuilder();
                     var36.append("couldn't find reference for ");
                     var36.append(var33);
                     var7.println(var36.toString());
                  }
               }

               var23.apply();
            }
         }
      }

      for (Object var10 : this.mReferences.keySet()) {
         Reference var24 = this.mReferences.get(var10);
         var24.apply();
         ConstraintWidget var25 = var24.getConstraintWidget();
         if (var25 != null && var10 != null) {
            var25.stringId = var10.toString();
         }
      }
   }

   public BarrierReference barrier(Object var1, State.Direction var2) {
      ConstraintReference var3 = this.constraints(var1);
      if (var3.getFacade() == null || !(var3.getFacade() instanceof BarrierReference)) {
         var1 = new BarrierReference(this);
         var1.setBarrierDirection(var2);
         var3.setFacade(var1);
      }

      return (BarrierReference)var3.getFacade();
   }

   public AlignHorizontallyReference centerHorizontally(Object... var1) {
      AlignHorizontallyReference var2 = (AlignHorizontallyReference)this.helper(null, State.Helper.ALIGN_HORIZONTALLY);
      var2.add(var1);
      return var2;
   }

   public AlignVerticallyReference centerVertically(Object... var1) {
      AlignVerticallyReference var2 = (AlignVerticallyReference)this.helper(null, State.Helper.ALIGN_VERTICALLY);
      var2.add(var1);
      return var2;
   }

   public ConstraintReference constraints(Object var1) {
      Reference var3 = this.mReferences.get(var1);
      Object var2 = var3;
      if (var3 == null) {
         var2 = this.createConstraintReference(var1);
         this.mReferences.put(var1, (Reference)var2);
         ((Reference)var2).setKey(var1);
      }

      return var2 instanceof ConstraintReference ? (ConstraintReference)var2 : null;
   }

   public int convertDimension(Object var1) {
      if (var1 instanceof Float) {
         return ((Float)var1).intValue();
      } else {
         return var1 instanceof Integer ? (Integer)var1 : 0;
      }
   }

   public ConstraintReference createConstraintReference(Object var1) {
      return new ConstraintReference(this);
   }

   public void directMapping() {
      for (Object var1 : this.mReferences.keySet()) {
         ConstraintReference var2 = this.constraints(var1);
         if (var2 instanceof ConstraintReference) {
            var2.setView(var1);
         }
      }
   }

   public ArrayList<String> getIdsForTag(String var1) {
      return this.mTags.containsKey(var1) ? this.mTags.get(var1) : null;
   }

   public GuidelineReference guideline(Object var1, int var2) {
      ConstraintReference var4 = this.constraints(var1);
      if (var4.getFacade() == null || !(var4.getFacade() instanceof GuidelineReference)) {
         GuidelineReference var3 = new GuidelineReference(this);
         var3.setOrientation(var2);
         var3.setKey(var1);
         var4.setFacade(var3);
      }

      return (GuidelineReference)var4.getFacade();
   }

   public State height(Dimension var1) {
      return this.setHeight(var1);
   }

   public HelperReference helper(Object var1, State.Helper var2) {
      Object var4 = var1;
      if (var1 == null) {
         var4 = this.createHelperKey();
      }

      HelperReference var5 = this.mHelperReferences.get(var4);
      var1 = var5;
      if (var5 == null) {
         int var3 = <unrepresentable>.$SwitchMap$androidx$constraintlayout$core$state$State$Helper[var2.ordinal()];
         if (var3 != 1) {
            if (var3 != 2) {
               if (var3 != 3) {
                  if (var3 != 4) {
                     if (var3 != 5) {
                        var1 = new HelperReference(this, var2);
                     } else {
                        var1 = new BarrierReference(this);
                     }
                  } else {
                     var1 = new AlignVerticallyReference(this);
                  }
               } else {
                  var1 = new AlignHorizontallyReference(this);
               }
            } else {
               var1 = new VerticalChainReference(this);
            }
         } else {
            var1 = new HorizontalChainReference(this);
         }

         ((HelperReference)var1).setKey(var4);
         this.mHelperReferences.put(var4, (HelperReference)var1);
      }

      return (HelperReference)var1;
   }

   public HorizontalChainReference horizontalChain() {
      return (HorizontalChainReference)this.helper(null, State.Helper.HORIZONTAL_CHAIN);
   }

   public HorizontalChainReference horizontalChain(Object... var1) {
      HorizontalChainReference var2 = (HorizontalChainReference)this.helper(null, State.Helper.HORIZONTAL_CHAIN);
      var2.add(var1);
      return var2;
   }

   public GuidelineReference horizontalGuideline(Object var1) {
      return this.guideline(var1, 0);
   }

   public void map(Object var1, Object var2) {
      var1 = this.constraints(var1);
      if (var1 instanceof ConstraintReference) {
         var1.setView(var2);
      }
   }

   Reference reference(Object var1) {
      return this.mReferences.get(var1);
   }

   public void reset() {
      this.mHelperReferences.clear();
      this.mTags.clear();
   }

   public boolean sameFixedHeight(int var1) {
      return this.mParent.getHeight().equalsFixedValue(var1);
   }

   public boolean sameFixedWidth(int var1) {
      return this.mParent.getWidth().equalsFixedValue(var1);
   }

   public State setHeight(Dimension var1) {
      this.mParent.setHeight(var1);
      return this;
   }

   public void setTag(String var1, String var2) {
      ConstraintReference var3 = this.constraints(var1);
      if (var3 instanceof ConstraintReference) {
         var3.setTag(var2);
         ArrayList var4;
         if (!this.mTags.containsKey(var2)) {
            ArrayList var5 = new ArrayList();
            this.mTags.put(var2, var5);
            var4 = var5;
         } else {
            var4 = this.mTags.get(var2);
         }

         var4.add(var1);
      }
   }

   public State setWidth(Dimension var1) {
      this.mParent.setWidth(var1);
      return this;
   }

   public VerticalChainReference verticalChain() {
      return (VerticalChainReference)this.helper(null, State.Helper.VERTICAL_CHAIN);
   }

   public VerticalChainReference verticalChain(Object... var1) {
      VerticalChainReference var2 = (VerticalChainReference)this.helper(null, State.Helper.VERTICAL_CHAIN);
      var2.add(var1);
      return var2;
   }

   public GuidelineReference verticalGuideline(Object var1) {
      return this.guideline(var1, 1);
   }

   public State width(Dimension var1) {
      return this.setWidth(var1);
   }

   public static enum Chain {
      PACKED,
      SPREAD,
      SPREAD_INSIDE;
      private static final State.Chain[] $VALUES;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         State.Chain var2 = new State.Chain();
         SPREAD = var2;
         State.Chain var0 = new State.Chain();
         SPREAD_INSIDE = var0;
         State.Chain var1 = new State.Chain();
         PACKED = var1;
         $VALUES = new State.Chain[]{var2, var0, var1};
      }
   }

   public static enum Constraint {
      BASELINE_TO_BASELINE,
      BASELINE_TO_BOTTOM,
      BASELINE_TO_TOP,
      BOTTOM_TO_BOTTOM,
      BOTTOM_TO_TOP,
      CENTER_HORIZONTALLY,
      CENTER_VERTICALLY,
      CIRCULAR_CONSTRAINT,
      END_TO_END,
      END_TO_START,
      LEFT_TO_LEFT,
      LEFT_TO_RIGHT,
      RIGHT_TO_LEFT,
      RIGHT_TO_RIGHT,
      START_TO_END,
      START_TO_START,
      TOP_TO_BOTTOM,
      TOP_TO_TOP;
      private static final State.Constraint[] $VALUES;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         State.Constraint var1 = new State.Constraint();
         LEFT_TO_LEFT = var1;
         State.Constraint var17 = new State.Constraint();
         LEFT_TO_RIGHT = var17;
         State.Constraint var14 = new State.Constraint();
         RIGHT_TO_LEFT = var14;
         State.Constraint var2 = new State.Constraint();
         RIGHT_TO_RIGHT = var2;
         State.Constraint var13 = new State.Constraint();
         START_TO_START = var13;
         State.Constraint var8 = new State.Constraint();
         START_TO_END = var8;
         State.Constraint var6 = new State.Constraint();
         END_TO_START = var6;
         State.Constraint var15 = new State.Constraint();
         END_TO_END = var15;
         State.Constraint var9 = new State.Constraint();
         TOP_TO_TOP = var9;
         State.Constraint var4 = new State.Constraint();
         TOP_TO_BOTTOM = var4;
         State.Constraint var7 = new State.Constraint();
         BOTTOM_TO_TOP = var7;
         State.Constraint var10 = new State.Constraint();
         BOTTOM_TO_BOTTOM = var10;
         State.Constraint var12 = new State.Constraint();
         BASELINE_TO_BASELINE = var12;
         State.Constraint var5 = new State.Constraint();
         BASELINE_TO_TOP = var5;
         State.Constraint var16 = new State.Constraint();
         BASELINE_TO_BOTTOM = var16;
         State.Constraint var11 = new State.Constraint();
         CENTER_HORIZONTALLY = var11;
         State.Constraint var0 = new State.Constraint();
         CENTER_VERTICALLY = var0;
         State.Constraint var3 = new State.Constraint();
         CIRCULAR_CONSTRAINT = var3;
         $VALUES = new State.Constraint[]{var1, var17, var14, var2, var13, var8, var6, var15, var9, var4, var7, var10, var12, var5, var16, var11, var0, var3};
      }
   }

   public static enum Direction {
      BOTTOM,
      END,
      LEFT,
      RIGHT,
      START,
      TOP;
      private static final State.Direction[] $VALUES;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         State.Direction var4 = new State.Direction();
         LEFT = var4;
         State.Direction var1 = new State.Direction();
         RIGHT = var1;
         State.Direction var2 = new State.Direction();
         START = var2;
         State.Direction var3 = new State.Direction();
         END = var3;
         State.Direction var5 = new State.Direction();
         TOP = var5;
         State.Direction var0 = new State.Direction();
         BOTTOM = var0;
         $VALUES = new State.Direction[]{var4, var1, var2, var3, var5, var0};
      }
   }

   public static enum Helper {
      ALIGN_HORIZONTALLY,
      ALIGN_VERTICALLY,
      BARRIER,
      FLOW,
      HORIZONTAL_CHAIN,
      LAYER,
      VERTICAL_CHAIN;
      private static final State.Helper[] $VALUES;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         State.Helper var6 = new State.Helper();
         HORIZONTAL_CHAIN = var6;
         State.Helper var2 = new State.Helper();
         VERTICAL_CHAIN = var2;
         State.Helper var0 = new State.Helper();
         ALIGN_HORIZONTALLY = var0;
         State.Helper var1 = new State.Helper();
         ALIGN_VERTICALLY = var1;
         State.Helper var4 = new State.Helper();
         BARRIER = var4;
         State.Helper var5 = new State.Helper();
         LAYER = var5;
         State.Helper var3 = new State.Helper();
         FLOW = var3;
         $VALUES = new State.Helper[]{var6, var2, var0, var1, var4, var5, var3};
      }
   }
}
