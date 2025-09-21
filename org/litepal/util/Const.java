package org.litepal.util;

public interface Const {
   public interface Config {
      String CASES_KEEP = "keep";
      String CASES_LOWER = "lower";
      String CASES_UPPER = "upper";
      String CONFIGURATION_FILE_NAME = "litepal.xml";
      String DB_NAME_SUFFIX = ".db";
   }

   public interface Model {
      int MANY_TO_MANY = 3;
      int MANY_TO_ONE = 2;
      int ONE_TO_ONE = 1;
   }

   public interface TableSchema {
      String COLUMN_NAME = "name";
      String COLUMN_TYPE = "type";
      int GENERIC_TABLE = 2;
      int INTERMEDIATE_JOIN_TABLE = 1;
      int NORMAL_TABLE = 0;
      String TABLE_NAME = "table_schema";
   }
}
