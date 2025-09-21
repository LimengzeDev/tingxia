package org.litepal.crud;

import android.database.sqlite.SQLiteDatabase;
import java.util.List;
import org.litepal.util.BaseUtility;
import org.litepal.util.DBUtility;

public class QueryHandler extends DataHandler {
   public QueryHandler(SQLiteDatabase var1) {
      this.mDatabase = var1;
   }

   public double onAverage(String var1, String var2, String[] var3) {
      BaseUtility.checkConditionsCorrect(var3);
      if (var3 != null && var3.length > 0) {
         var3[0] = DBUtility.convertWhereClauseToColumnName(var3[0]);
      }

      StringBuilder var4 = new StringBuilder();
      var4.append("avg(");
      var4.append(var2);
      var4.append(")");
      String var6 = var4.toString();
      Class var5 = double.class;
      return this.<Double>mathQuery(var1, new String[]{var6}, var3, var5);
   }

   public int onCount(String var1, String[] var2) {
      BaseUtility.checkConditionsCorrect(var2);
      if (var2 != null && var2.length > 0) {
         var2[0] = DBUtility.convertWhereClauseToColumnName(var2[0]);
      }

      Class var3 = int.class;
      return this.<Integer>mathQuery(var1, new String[]{"count(1)"}, var2, var3);
   }

   public <T> T onFind(Class<T> var1, long var2, boolean var4) {
      List var5 = this.getForeignKeyAssociations(var1.getName(), var4);
      List var6 = this.query(var1, null, "id = ?", new String[]{String.valueOf(var2)}, null, null, null, null, var5);
      return (T)(var6.size() > 0 ? var6.get(0) : null);
   }

   public <T> List<T> onFind(Class<T> var1, String[] var2, String[] var3, String var4, String var5, boolean var6) {
      BaseUtility.checkConditionsCorrect(var3);
      if (var3 != null && var3.length > 0) {
         var3[0] = DBUtility.convertWhereClauseToColumnName(var3[0]);
      }

      var4 = DBUtility.convertOrderByClauseToValidName(var4);
      return this.query(
         var1, var2, this.getWhereClause(var3), this.getWhereArgs(var3), null, null, var4, var5, this.getForeignKeyAssociations(var1.getName(), var6)
      );
   }

   public <T> List<T> onFindAll(Class<T> var1, boolean var2, long... var3) {
      List var4;
      if (this.isAffectAllLines(new Object[]{var3})) {
         var4 = this.query(var1, null, null, null, null, null, "id", null, this.getForeignKeyAssociations(var1.getName(), var2));
      } else {
         var4 = this.query(var1, null, this.getWhereOfIdsWithOr(var3), null, null, null, "id", null, this.getForeignKeyAssociations(var1.getName(), var2));
      }

      return var4;
   }

   public <T> T onFindFirst(Class<T> var1, boolean var2) {
      List var3 = this.query(var1, null, null, null, null, null, "id", "1", this.getForeignKeyAssociations(var1.getName(), var2));
      return (T)(var3.size() > 0 ? var3.get(0) : null);
   }

   public <T> T onFindLast(Class<T> var1, boolean var2) {
      List var3 = this.query(var1, null, null, null, null, null, "id desc", "1", this.getForeignKeyAssociations(var1.getName(), var2));
      return (T)(var3.size() > 0 ? var3.get(0) : null);
   }

   public <T> T onMax(String var1, String var2, String[] var3, Class<T> var4) {
      BaseUtility.checkConditionsCorrect(var3);
      if (var3 != null && var3.length > 0) {
         var3[0] = DBUtility.convertWhereClauseToColumnName(var3[0]);
      }

      StringBuilder var5 = new StringBuilder();
      var5.append("max(");
      var5.append(var2);
      var5.append(")");
      return this.mathQuery(var1, new String[]{var5.toString()}, var3, var4);
   }

   public <T> T onMin(String var1, String var2, String[] var3, Class<T> var4) {
      BaseUtility.checkConditionsCorrect(var3);
      if (var3 != null && var3.length > 0) {
         var3[0] = DBUtility.convertWhereClauseToColumnName(var3[0]);
      }

      StringBuilder var5 = new StringBuilder();
      var5.append("min(");
      var5.append(var2);
      var5.append(")");
      return this.mathQuery(var1, new String[]{var5.toString()}, var3, var4);
   }

   public <T> T onSum(String var1, String var2, String[] var3, Class<T> var4) {
      BaseUtility.checkConditionsCorrect(var3);
      if (var3 != null && var3.length > 0) {
         var3[0] = DBUtility.convertWhereClauseToColumnName(var3[0]);
      }

      StringBuilder var5 = new StringBuilder();
      var5.append("sum(");
      var5.append(var2);
      var5.append(")");
      return this.mathQuery(var1, new String[]{var5.toString()}, var3, var4);
   }
}
