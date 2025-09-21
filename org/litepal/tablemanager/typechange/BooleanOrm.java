package org.litepal.tablemanager.typechange;

public class BooleanOrm extends OrmChange {
   @Override
   public String object2Relation(String var1) {
      return var1 == null || !var1.equals("boolean") && !var1.equals("java.lang.Boolean") ? null : "integer";
   }
}
