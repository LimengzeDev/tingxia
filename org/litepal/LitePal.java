package org.litepal

import android.content.ContentValues
import android.content.Context
import android.database.Cursor
import android.database.sqlite.SQLiteDatabase
import java.util.Arrays
import org.litepal.crud.LitePalSupport
import org.litepal.crud.async.AverageExecutor
import org.litepal.crud.async.CountExecutor
import org.litepal.crud.async.FindExecutor
import org.litepal.crud.async.FindMultiExecutor
import org.litepal.crud.async.SaveExecutor
import org.litepal.crud.async.UpdateOrDeleteExecutor
import org.litepal.tablemanager.callback.DatabaseListener

object LitePal private constructor() {
   @JvmStatic
   public LitePal INSTANCE = new LitePal();


   @JvmStatic
   public fun aesKey(key: String) {
      Operator.aesKey(var0);
   }

   @JvmStatic
   public fun average(modelClass: Class<*>, column: String): Double {
      return Operator.average(var0, var1);
   }

   @JvmStatic
   public fun average(tableName: String, column: String): Double {
      return Operator.average(var0, var1);
   }

   @Deprecated(message = "This method is deprecated and will be removed in the future releases.", replaceWith = @ReplaceWith(expression = "Handle async db operation in your own logic instead.", imports = []))
   @JvmStatic
   public fun averageAsync(modelClass: Class<*>, column: String): AverageExecutor {
      return Operator.averageAsync(var0, var1);
   }

   @Deprecated(message = "This method is deprecated and will be removed in the future releases.", replaceWith = @ReplaceWith(expression = "Handle async db operation in your own logic instead.", imports = []))
   @JvmStatic
   public fun averageAsync(tableName: String, column: String): AverageExecutor {
      return Operator.averageAsync(var0, var1);
   }

   @JvmStatic
   public fun beginTransaction() {
      Operator.beginTransaction();
   }

   @JvmStatic
   public fun count(modelClass: Class<*>): Int {
      return Operator.count(var0);
   }

   @JvmStatic
   public fun count(tableName: String): Int {
      return Operator.count(var0);
   }

   @Deprecated(message = "This method is deprecated and will be removed in the future releases.", replaceWith = @ReplaceWith(expression = "Handle async db operation in your own logic instead.", imports = []))
   @JvmStatic
   public fun countAsync(modelClass: Class<*>): CountExecutor {
      return Operator.countAsync(var0);
   }

   @Deprecated(message = "This method is deprecated and will be removed in the future releases.", replaceWith = @ReplaceWith(expression = "Handle async db operation in your own logic instead.", imports = []))
   @JvmStatic
   public fun countAsync(tableName: String): CountExecutor {
      return Operator.countAsync(var0);
   }

   @JvmStatic
   public fun delete(modelClass: Class<*>, id: Long): Int {
      return Operator.delete(var0, var1);
   }

   @JvmStatic
   public fun deleteAll(modelClass: Class<*>, vararg conditions: String?): Int {
      return Operator.deleteAll(var0, Arrays.copyOf(var1, var1.length));
   }

   @JvmStatic
   public fun deleteAll(tableName: String, vararg conditions: String?): Int {
      return Operator.deleteAll(var0, Arrays.copyOf(var1, var1.length));
   }

   @Deprecated(message = "This method is deprecated and will be removed in the future releases.", replaceWith = @ReplaceWith(expression = "Handle async db operation in your own logic instead.", imports = []))
   @JvmStatic
   public fun deleteAllAsync(modelClass: Class<*>, vararg conditions: String?): UpdateOrDeleteExecutor {
      return Operator.deleteAllAsync(var0, Arrays.copyOf(var1, var1.length));
   }

   @Deprecated(message = "This method is deprecated and will be removed in the future releases.", replaceWith = @ReplaceWith(expression = "Handle async db operation in your own logic instead.", imports = []))
   @JvmStatic
   public fun deleteAllAsync(tableName: String, vararg conditions: String?): UpdateOrDeleteExecutor {
      return Operator.deleteAllAsync(var0, Arrays.copyOf(var1, var1.length));
   }

   @Deprecated(message = "This method is deprecated and will be removed in the future releases.", replaceWith = @ReplaceWith(expression = "Handle async db operation in your own logic instead.", imports = []))
   @JvmStatic
   public fun deleteAsync(modelClass: Class<*>, id: Long): UpdateOrDeleteExecutor {
      return Operator.deleteAsync(var0, var1);
   }

   @JvmStatic
   public fun deleteDatabase(dbName: String): Boolean {
      return Operator.deleteDatabase(var0);
   }

   @JvmStatic
   public fun endTransaction() {
      Operator.endTransaction();
   }

   @JvmStatic
   public fun <T> find(modelClass: Class<T>, id: Long): T {
      return (T)Operator.find(var0, var1);
   }

   @JvmStatic
   public fun <T> find(modelClass: Class<T>, id: Long, isEager: Boolean): T {
      return (T)Operator.find(var0, var1, var3);
   }

   @JvmStatic
   public fun <T> findAll(modelClass: Class<T>, isEager: Boolean, ids: LongArray): MutableList<T> {
      return Operator.findAll(var0, var1, Arrays.copyOf(var2, var2.length));
   }

   @JvmStatic
   public fun <T> findAll(modelClass: Class<T>, ids: LongArray): MutableList<T> {
      return Operator.findAll(var0, Arrays.copyOf(var1, var1.length));
   }

   @Deprecated(message = "This method is deprecated and will be removed in the future releases.", replaceWith = @ReplaceWith(expression = "Handle async db operation in your own logic instead.", imports = []))
   @JvmStatic
   public fun <T> findAllAsync(modelClass: Class<T>, isEager: Boolean, ids: LongArray): FindMultiExecutor<T> {
      return Operator.findAllAsync(var0, var1, Arrays.copyOf(var2, var2.length));
   }

   @Deprecated(message = "This method is deprecated and will be removed in the future releases.", replaceWith = @ReplaceWith(expression = "Handle async db operation in your own logic instead.", imports = []))
   @JvmStatic
   public fun <T> findAllAsync(modelClass: Class<T>, ids: LongArray): FindMultiExecutor<T> {
      return Operator.findAllAsync(var0, Arrays.copyOf(var1, var1.length));
   }

   @Deprecated(message = "This method is deprecated and will be removed in the future releases.", replaceWith = @ReplaceWith(expression = "Handle async db operation in your own logic instead.", imports = []))
   @JvmStatic
   public fun <T> findAsync(modelClass: Class<T>, id: Long): FindExecutor<T> {
      return Operator.findAsync(var0, var1);
   }

   @Deprecated(message = "This method is deprecated and will be removed in the future releases.", replaceWith = @ReplaceWith(expression = "Handle async db operation in your own logic instead.", imports = []))
   @JvmStatic
   public fun <T> findAsync(modelClass: Class<T>, id: Long, isEager: Boolean): FindExecutor<T> {
      return Operator.findAsync(var0, var1, var3);
   }

   @JvmStatic
   public fun findBySQL(vararg sql: String): Cursor {
      return Operator.findBySQL(Arrays.copyOf(var0, var0.length));
   }

   @JvmStatic
   public fun <T> findFirst(modelClass: Class<T>): T {
      return (T)Operator.findFirst(var0);
   }

   @JvmStatic
   public fun <T> findFirst(modelClass: Class<T>, isEager: Boolean): T {
      return (T)Operator.findFirst(var0, var1);
   }

   @Deprecated(message = "This method is deprecated and will be removed in the future releases.", replaceWith = @ReplaceWith(expression = "Handle async db operation in your own logic instead.", imports = []))
   @JvmStatic
   public fun <T> findFirstAsync(modelClass: Class<T>): FindExecutor<T> {
      return Operator.findFirstAsync(var0);
   }

   @Deprecated(message = "This method is deprecated and will be removed in the future releases.", replaceWith = @ReplaceWith(expression = "Handle async db operation in your own logic instead.", imports = []))
   @JvmStatic
   public fun <T> findFirstAsync(modelClass: Class<T>, isEager: Boolean): FindExecutor<T> {
      return Operator.findFirstAsync(var0, var1);
   }

   @JvmStatic
   public fun <T> findLast(modelClass: Class<T>): T {
      return (T)Operator.findLast(var0);
   }

   @JvmStatic
   public fun <T> findLast(modelClass: Class<T>, isEager: Boolean): T {
      return (T)Operator.findLast(var0, var1);
   }

   @Deprecated(message = "This method is deprecated and will be removed in the future releases.", replaceWith = @ReplaceWith(expression = "Handle async db operation in your own logic instead.", imports = []))
   @JvmStatic
   public fun <T> findLastAsync(modelClass: Class<T>): FindExecutor<T> {
      return Operator.findLastAsync(var0);
   }

   @Deprecated(message = "This method is deprecated and will be removed in the future releases.", replaceWith = @ReplaceWith(expression = "Handle async db operation in your own logic instead.", imports = []))
   @JvmStatic
   public fun <T> findLastAsync(modelClass: Class<T>, isEager: Boolean): FindExecutor<T> {
      return Operator.findLastAsync(var0, var1);
   }

   @JvmStatic
   public fun getDatabase(): SQLiteDatabase {
      var var0: SQLiteDatabase = Operator.getDatabase();
      return var0;
   }

   @JvmStatic
   public fun initialize(context: Context) {
      Operator.initialize(var0);
   }

   @JvmStatic
   public fun <T> isExist(modelClass: Class<T>, vararg conditions: String?): Boolean {
      return Operator.isExist(var0, Arrays.copyOf(var1, var1.length));
   }

   @JvmStatic
   public fun limit(value: Int): FluentQuery {
      return Operator.limit(var0);
   }

   @JvmStatic
   public fun <T : LitePalSupport> markAsDeleted(collection: Collection<T>) {
      Operator.markAsDeleted(var0);
   }

   @JvmStatic
   public fun <T> max(modelClass: Class<*>, columnName: String, columnType: Class<T>): T {
      return (T)Operator.max(var0, var1, var2);
   }

   @JvmStatic
   public fun <T> max(tableName: String, columnName: String, columnType: Class<T>): T {
      return (T)Operator.max(var0, var1, var2);
   }

   @Deprecated(message = "This method is deprecated and will be removed in the future releases.", replaceWith = @ReplaceWith(expression = "Handle async db operation in your own logic instead.", imports = []))
   @JvmStatic
   public fun <T> maxAsync(modelClass: Class<*>, columnName: String, columnType: Class<T>): FindExecutor<T> {
      return Operator.maxAsync(var0, var1, var2);
   }

   @Deprecated(message = "This method is deprecated and will be removed in the future releases.", replaceWith = @ReplaceWith(expression = "Handle async db operation in your own logic instead.", imports = []))
   @JvmStatic
   public fun <T> maxAsync(tableName: String, columnName: String, columnType: Class<T>): FindExecutor<T> {
      return Operator.maxAsync(var0, var1, var2);
   }

   @JvmStatic
   public fun <T> min(modelClass: Class<*>, columnName: String, columnType: Class<T>): T {
      return (T)Operator.min(var0, var1, var2);
   }

   @JvmStatic
   public fun <T> min(tableName: String, columnName: String, columnType: Class<T>): T {
      return (T)Operator.min(var0, var1, var2);
   }

   @Deprecated(message = "This method is deprecated and will be removed in the future releases.", replaceWith = @ReplaceWith(expression = "Handle async db operation in your own logic instead.", imports = []))
   @JvmStatic
   public fun <T> minAsync(modelClass: Class<*>, columnName: String, columnType: Class<T>): FindExecutor<T> {
      return Operator.minAsync(var0, var1, var2);
   }

   @Deprecated(message = "This method is deprecated and will be removed in the future releases.", replaceWith = @ReplaceWith(expression = "Handle async db operation in your own logic instead.", imports = []))
   @JvmStatic
   public fun <T> minAsync(tableName: String, columnName: String, columnType: Class<T>): FindExecutor<T> {
      return Operator.minAsync(var0, var1, var2);
   }

   @JvmStatic
   public fun offset(value: Int): FluentQuery {
      return Operator.offset(var0);
   }

   @JvmStatic
   public fun order(column: String?): FluentQuery {
      return Operator.order(var0);
   }

   @JvmStatic
   public fun registerDatabaseListener(listener: DatabaseListener) {
      Operator.registerDatabaseListener(var0);
   }

   @JvmStatic
   public fun <T : LitePalSupport> saveAll(collection: Collection<T>): Boolean {
      return Operator.saveAll(var0);
   }

   @Deprecated(message = "This method is deprecated and will be removed in the future releases.", replaceWith = @ReplaceWith(expression = "Handle async db operation in your own logic instead.", imports = []))
   @JvmStatic
   public fun <T : LitePalSupport> saveAllAsync(collection: Collection<T>): SaveExecutor {
      return Operator.saveAllAsync(var0);
   }

   @JvmStatic
   public fun select(vararg columns: String?): FluentQuery {
      return Operator.select(Arrays.copyOf(var0, var0.length));
   }

   @JvmStatic
   public fun setTransactionSuccessful() {
      Operator.setTransactionSuccessful();
   }

   @JvmStatic
   public fun <T> sum(modelClass: Class<*>, columnName: String, columnType: Class<T>): T {
      return (T)Operator.sum(var0, var1, var2);
   }

   @JvmStatic
   public fun <T> sum(tableName: String, columnName: String, columnType: Class<T>): T {
      return (T)Operator.sum(var0, var1, var2);
   }

   @Deprecated(message = "This method is deprecated and will be removed in the future releases.", replaceWith = @ReplaceWith(expression = "Handle async db operation in your own logic instead.", imports = []))
   @JvmStatic
   public fun <T> sumAsync(modelClass: Class<*>, columnName: String, columnType: Class<T>): FindExecutor<T> {
      return Operator.sumAsync(var0, var1, var2);
   }

   @Deprecated(message = "This method is deprecated and will be removed in the future releases.", replaceWith = @ReplaceWith(expression = "Handle async db operation in your own logic instead.", imports = []))
   @JvmStatic
   public fun <T> sumAsync(tableName: String, columnName: String, columnType: Class<T>): FindExecutor<T> {
      return Operator.sumAsync(var0, var1, var2);
   }

   @JvmStatic
   public fun update(modelClass: Class<*>, values: ContentValues, id: Long): Int {
      return Operator.update(var0, var1, var2);
   }

   @JvmStatic
   public fun updateAll(modelClass: Class<*>, values: ContentValues, vararg conditions: String?): Int {
      return Operator.updateAll(var0, var1, Arrays.copyOf(var2, var2.length));
   }

   @JvmStatic
   public fun updateAll(tableName: String, values: ContentValues, vararg conditions: String?): Int {
      return Operator.updateAll(var0, var1, Arrays.copyOf(var2, var2.length));
   }

   @Deprecated(message = "This method is deprecated and will be removed in the future releases.", replaceWith = @ReplaceWith(expression = "Handle async db operation in your own logic instead.", imports = []))
   @JvmStatic
   public fun updateAllAsync(modelClass: Class<*>, values: ContentValues, vararg conditions: String?): UpdateOrDeleteExecutor {
      return Operator.updateAllAsync(var0, var1, Arrays.copyOf(var2, var2.length));
   }

   @Deprecated(message = "This method is deprecated and will be removed in the future releases.", replaceWith = @ReplaceWith(expression = "Handle async db operation in your own logic instead.", imports = []))
   @JvmStatic
   public fun updateAllAsync(tableName: String, values: ContentValues, vararg conditions: String?): UpdateOrDeleteExecutor {
      return Operator.updateAllAsync(var0, var1, Arrays.copyOf(var2, var2.length));
   }

   @Deprecated(message = "This method is deprecated and will be removed in the future releases.", replaceWith = @ReplaceWith(expression = "Handle async db operation in your own logic instead.", imports = []))
   @JvmStatic
   public fun updateAsync(modelClass: Class<*>, values: ContentValues, id: Long): UpdateOrDeleteExecutor {
      return Operator.updateAsync(var0, var1, var2);
   }

   @JvmStatic
   public fun use(litePalDB: LitePalDB) {
      Operator.use(var0);
   }

   @JvmStatic
   public fun useDefault() {
      Operator.useDefault();
   }

   @JvmStatic
   public fun where(vararg conditions: String?): FluentQuery {
      return Operator.where(Arrays.copyOf(var0, var0.length));
   }
}
