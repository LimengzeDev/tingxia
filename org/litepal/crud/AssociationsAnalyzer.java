package org.litepal.crud;

import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import org.litepal.crud.model.AssociationsInfo;
import org.litepal.exceptions.LitePalSupportException;
import org.litepal.util.DBUtility;

abstract class AssociationsAnalyzer extends DataHandler {
   private String getForeignKeyName(AssociationsInfo var1) {
      return this.getForeignKeyColumnName(DBUtility.getTableNameByClassName(var1.getAssociatedClassName()));
   }

   protected void buildBidirectionalAssociations(LitePalSupport var1, LitePalSupport var2, AssociationsInfo var3) throws SecurityException, IllegalArgumentException, NoSuchMethodException, IllegalAccessException, InvocationTargetException {
      this.setFieldValue(var2, var3.getAssociateSelfFromOtherModel(), var1);
   }

   protected Collection<LitePalSupport> checkAssociatedModelCollection(Collection<LitePalSupport> var1, Field var2) {
      Object var3;
      if (this.isList(var2.getType())) {
         var3 = new ArrayList();
      } else {
         if (!this.isSet(var2.getType())) {
            throw new LitePalSupportException("The field to declare many2one or many2many associations should be List or Set.");
         }

         var3 = new HashSet();
      }

      if (var1 != null) {
         var3.addAll(var1);
      }

      return (Collection<LitePalSupport>)var3;
   }

   protected void dealsAssociationsOnTheSideWithoutFK(LitePalSupport var1, LitePalSupport var2) {
      if (var2 != null) {
         if (var2.isSaved()) {
            var1.addAssociatedModelWithFK(var2.getTableName(), var2.getBaseObjId());
         } else if (var1.isSaved()) {
            var2.addAssociatedModelWithoutFK(var1.getTableName(), var1.getBaseObjId());
         }
      }
   }

   protected Collection<LitePalSupport> getReverseAssociatedModels(LitePalSupport var1, AssociationsInfo var2) throws SecurityException, IllegalArgumentException, NoSuchMethodException, IllegalAccessException, InvocationTargetException {
      return (Collection<LitePalSupport>)this.getFieldValue(var1, var2.getAssociateSelfFromOtherModel());
   }

   protected void mightClearFKValue(LitePalSupport var1, AssociationsInfo var2) {
      var1.addFKNameToClearSelf(this.getForeignKeyName(var2));
   }

   protected void setReverseAssociatedModels(LitePalSupport var1, AssociationsInfo var2, Collection<LitePalSupport> var3) throws SecurityException, IllegalArgumentException, NoSuchMethodException, IllegalAccessException, InvocationTargetException {
      this.setFieldValue(var1, var2.getAssociateSelfFromOtherModel(), var3);
   }
}
