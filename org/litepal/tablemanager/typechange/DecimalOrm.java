package org.litepal.tablemanager.typechange;

public class DecimalOrm extends OrmChange {
   @Override
   public String object2Relation(String var1) {
      return var1 == null || !var1.equals("float") && !var1.equals("java.lang.Float") && !var1.equals("double") && !var1.equals("java.lang.Double")
         ? null
         : "real";
   }
}
