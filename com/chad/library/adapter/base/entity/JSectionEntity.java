package com.chad.library.adapter.base.entity;

public abstract class JSectionEntity implements SectionEntity {
   @Override
   public int getItemType() {
      if (this.isHeader()) {
         SectionEntity.Companion var2 = SectionEntity.Companion;
         return -99;
      } else {
         SectionEntity.Companion var1 = SectionEntity.Companion;
         return -100;
      }
   }
}
