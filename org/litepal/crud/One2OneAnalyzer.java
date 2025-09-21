package org.litepal.crud;

import java.lang.reflect.InvocationTargetException;
import org.litepal.crud.model.AssociationsInfo;
import org.litepal.util.DBUtility;

public class One2OneAnalyzer extends AssociationsAnalyzer {
   private void bidirectionalCondition(LitePalSupport var1, LitePalSupport var2) {
      if (var2.isSaved()) {
         var1.addAssociatedModelWithFK(var2.getTableName(), var2.getBaseObjId());
         var1.addAssociatedModelWithoutFK(var2.getTableName(), var2.getBaseObjId());
      }
   }

   private void dealAssociatedModel(LitePalSupport var1, LitePalSupport var2, AssociationsInfo var3) {
      if (var3.getAssociateSelfFromOtherModel() != null) {
         this.bidirectionalCondition(var1, var2);
      } else {
         this.unidirectionalCondition(var1, var2);
      }
   }

   private void unidirectionalCondition(LitePalSupport var1, LitePalSupport var2) {
      this.dealsAssociationsOnTheSideWithoutFK(var1, var2);
   }

   void analyze(LitePalSupport var1, AssociationsInfo var2) throws SecurityException, IllegalArgumentException, NoSuchMethodException, IllegalAccessException, InvocationTargetException {
      LitePalSupport var3 = this.getAssociatedModel(var1, var2);
      if (var3 != null) {
         this.buildBidirectionalAssociations(var1, var3, var2);
         this.dealAssociatedModel(var1, var3, var2);
      } else {
         var1.addAssociatedTableNameToClearFK(DBUtility.getTableNameByClassName(var2.getAssociatedClassName()));
      }
   }
}
