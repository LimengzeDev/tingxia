package org.litepal.crud.model;

import java.lang.reflect.Field;

public class AssociationsInfo {
   private Field associateOtherModelFromSelf;
   private Field associateSelfFromOtherModel;
   private String associatedClassName;
   private int associationType;
   private String classHoldsForeignKey;
   private String selfClassName;

   @Override
   public boolean equals(Object var1) {
      if (var1 instanceof AssociationsInfo) {
         AssociationsInfo var2 = (AssociationsInfo)var1;
         if (var1 != null
            && var2 != null
            && var2.getAssociationType() == this.associationType
            && var2.getClassHoldsForeignKey().equals(this.classHoldsForeignKey)) {
            if (var2.getSelfClassName().equals(this.selfClassName) && var2.getAssociatedClassName().equals(this.associatedClassName)) {
               return true;
            }

            if (var2.getSelfClassName().equals(this.associatedClassName) && var2.getAssociatedClassName().equals(this.selfClassName)) {
               return true;
            }
         }
      }

      return false;
   }

   public Field getAssociateOtherModelFromSelf() {
      return this.associateOtherModelFromSelf;
   }

   public Field getAssociateSelfFromOtherModel() {
      return this.associateSelfFromOtherModel;
   }

   public String getAssociatedClassName() {
      return this.associatedClassName;
   }

   public int getAssociationType() {
      return this.associationType;
   }

   public String getClassHoldsForeignKey() {
      return this.classHoldsForeignKey;
   }

   public String getSelfClassName() {
      return this.selfClassName;
   }

   public void setAssociateOtherModelFromSelf(Field var1) {
      this.associateOtherModelFromSelf = var1;
   }

   public void setAssociateSelfFromOtherModel(Field var1) {
      this.associateSelfFromOtherModel = var1;
   }

   public void setAssociatedClassName(String var1) {
      this.associatedClassName = var1;
   }

   public void setAssociationType(int var1) {
      this.associationType = var1;
   }

   public void setClassHoldsForeignKey(String var1) {
      this.classHoldsForeignKey = var1;
   }

   public void setSelfClassName(String var1) {
      this.selfClassName = var1;
   }
}
