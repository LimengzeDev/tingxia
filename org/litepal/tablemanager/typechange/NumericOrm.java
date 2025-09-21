package org.litepal.tablemanager.typechange;

public class NumericOrm extends OrmChange {
   @Override
   public String object2Relation(String var1) {
      return var1 == null
            || !var1.equals("int")
               && !var1.equals("java.lang.Integer")
               && !var1.equals("long")
               && !var1.equals("java.lang.Long")
               && !var1.equals("short")
               && !var1.equals("java.lang.Short")
         ? null
         : "integer";
   }
}
