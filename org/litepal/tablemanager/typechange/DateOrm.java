package org.litepal.tablemanager.typechange;

public class DateOrm extends OrmChange {
   @Override
   public String object2Relation(String var1) {
      return var1 != null && var1.equals("java.util.Date") ? "integer" : null;
   }
}
