package org.litepal.tablemanager.typechange;

public class TextOrm extends OrmChange {
   @Override
   public String object2Relation(String var1) {
      return var1 == null || !var1.equals("char") && !var1.equals("java.lang.Character") && !var1.equals("java.lang.String") ? null : "text";
   }
}
