package org.litepal.tablemanager.typechange;

public class BlobOrm extends OrmChange {
   @Override
   public String object2Relation(String var1) {
      return var1 != null && var1.equals("[B") ? "blob" : null;
   }
}
