package org.litepal.crud;

import java.lang.reflect.InvocationTargetException;
import java.util.Collection;
import org.litepal.crud.model.AssociationsInfo;
import org.litepal.util.DBUtility;

class Many2OneAnalyzer extends AssociationsAnalyzer {
   private void analyzeManySide(LitePalSupport var1, AssociationsInfo var2) throws SecurityException, IllegalArgumentException, NoSuchMethodException, IllegalAccessException, InvocationTargetException {
      LitePalSupport var4 = this.getAssociatedModel(var1, var2);
      if (var4 != null) {
         Collection var3 = this.checkAssociatedModelCollection(this.getReverseAssociatedModels(var4, var2), var2.getAssociateSelfFromOtherModel());
         this.setReverseAssociatedModels(var4, var2, var3);
         this.dealAssociatedModelOnManySide(var3, var1, var4);
      } else {
         this.mightClearFKValue(var1, var2);
      }
   }

   private void analyzeOneSide(LitePalSupport var1, AssociationsInfo var2) throws SecurityException, IllegalArgumentException, NoSuchMethodException, IllegalAccessException, InvocationTargetException {
      Collection var3 = this.getAssociatedModels(var1, var2);
      if (var3 != null && !var3.isEmpty()) {
         for (LitePalSupport var4 : var3) {
            this.buildBidirectionalAssociations(var1, var4, var2);
            this.dealAssociatedModelOnOneSide(var1, var4);
         }
      } else {
         var1.addAssociatedTableNameToClearFK(DBUtility.getTableNameByClassName(var2.getAssociatedClassName()));
      }
   }

   private void dealAssociatedModelOnManySide(Collection<LitePalSupport> var1, LitePalSupport var2, LitePalSupport var3) {
      if (!var1.contains(var2)) {
         var1.add(var2);
      }

      if (var3.isSaved()) {
         var2.addAssociatedModelWithoutFK(var3.getTableName(), var3.getBaseObjId());
      }
   }

   private void dealAssociatedModelOnOneSide(LitePalSupport var1, LitePalSupport var2) {
      this.dealsAssociationsOnTheSideWithoutFK(var1, var2);
   }

   void analyze(LitePalSupport var1, AssociationsInfo var2) throws SecurityException, IllegalArgumentException, NoSuchMethodException, IllegalAccessException, InvocationTargetException {
      if (var1.getClassName().equals(var2.getClassHoldsForeignKey())) {
         this.analyzeManySide(var1, var2);
      } else {
         this.analyzeOneSide(var1, var2);
      }
   }
}
