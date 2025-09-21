package org.litepal.extension

import android.content.ContentValues
import java.util.Arrays
import kotlin.jvm.internal.Intrinsics
import org.litepal.LitePal
import org.litepal.crud.LitePalSupport
import org.litepal.crud.async.AverageExecutor
import org.litepal.crud.async.CountExecutor
import org.litepal.crud.async.FindExecutor
import org.litepal.crud.async.FindMultiExecutor
import org.litepal.crud.async.UpdateOrDeleteExecutor

@JvmSynthetic
public inline fun <reified T> LitePal.average(column: String): Double {
   Intrinsics.reifiedOperationMarker(4, "T");
   return LitePal.average(Object.class, var1);
}

@Deprecated(message = "This method is deprecated and will be removed in the future releases.", replaceWith = @ReplaceWith(expression = "Handle async db operation in your own logic instead.", imports = []))
@JvmSynthetic
public inline fun <reified T> LitePal.averageAsync(column: String): AverageExecutor {
   Intrinsics.reifiedOperationMarker(4, "T");
   return LitePal.averageAsync(Object.class, var1);
}

@JvmSynthetic
public inline fun <reified T> LitePal.count(): Int {
   Intrinsics.reifiedOperationMarker(4, "T");
   return LitePal.count(Object.class);
}

@Deprecated(message = "This method is deprecated and will be removed in the future releases.", replaceWith = @ReplaceWith(expression = "Handle async db operation in your own logic instead.", imports = []))
@JvmSynthetic
public inline fun <reified T> LitePal.countAsync(): CountExecutor {
   Intrinsics.reifiedOperationMarker(4, "T");
   return LitePal.countAsync(Object.class);
}

@JvmSynthetic
public inline fun <reified T> LitePal.delete(id: Long): Int {
   Intrinsics.reifiedOperationMarker(4, "T");
   return LitePal.delete(Object.class, var1);
}

@JvmSynthetic
public inline fun <reified T> LitePal.deleteAll(vararg conditions: String?): Int {
   Intrinsics.reifiedOperationMarker(4, "T");
   return LitePal.deleteAll(Object.class, Arrays.copyOf(var1, var1.length));
}

@Deprecated(message = "This method is deprecated and will be removed in the future releases.", replaceWith = @ReplaceWith(expression = "Handle async db operation in your own logic instead.", imports = []))
@JvmSynthetic
public inline fun <reified T> LitePal.deleteAllAsync(vararg conditions: String?): UpdateOrDeleteExecutor {
   Intrinsics.reifiedOperationMarker(4, "T");
   return LitePal.deleteAllAsync(Object.class, Arrays.copyOf(var1, var1.length));
}

@Deprecated(message = "This method is deprecated and will be removed in the future releases.", replaceWith = @ReplaceWith(expression = "Handle async db operation in your own logic instead.", imports = []))
@JvmSynthetic
public inline fun <reified T> LitePal.deleteAsync(id: Long): UpdateOrDeleteExecutor {
   Intrinsics.reifiedOperationMarker(4, "T");
   return LitePal.deleteAsync(Object.class, var1);
}

@JvmSynthetic
public inline fun <reified T> LitePal.find(id: Long): T? {
   Intrinsics.reifiedOperationMarker(4, "T");
   return (T)LitePal.find(Object.class, var1);
}

@JvmSynthetic
public inline fun <reified T> LitePal.find(id: Long, isEager: Boolean): T {
   Intrinsics.reifiedOperationMarker(4, "T");
   return (T)LitePal.find(Object.class, var1, var3);
}

@JvmSynthetic
public inline fun <reified T> LitePal.findAll(isEager: Boolean, ids: LongArray): MutableList<T> {
   Intrinsics.reifiedOperationMarker(4, "T");
   return (java.util.List<T>)LitePal.findAll(Object.class, var1, Arrays.copyOf(var2, var2.length));
}

@JvmSynthetic
public inline fun <reified T> LitePal.findAll(ids: LongArray): MutableList<T> {
   Intrinsics.reifiedOperationMarker(4, "T");
   return (java.util.List<T>)LitePal.findAll(Object.class, Arrays.copyOf(var1, var1.length));
}

@Deprecated(message = "This method is deprecated and will be removed in the future releases.", replaceWith = @ReplaceWith(expression = "Handle async db operation in your own logic instead.", imports = []))
@JvmSynthetic
public inline fun <reified T> LitePal.findAllAsync(isEager: Boolean, ids: LongArray): FindMultiExecutor<T> {
   Intrinsics.reifiedOperationMarker(4, "T");
   return (FindMultiExecutor<T>)LitePal.findAllAsync(Object.class, var1, Arrays.copyOf(var2, var2.length));
}

@Deprecated(message = "This method is deprecated and will be removed in the future releases.", replaceWith = @ReplaceWith(expression = "Handle async db operation in your own logic instead.", imports = []))
@JvmSynthetic
public inline fun <reified T> LitePal.findAllAsync(ids: LongArray): FindMultiExecutor<T> {
   Intrinsics.reifiedOperationMarker(4, "T");
   return (FindMultiExecutor<T>)LitePal.findAllAsync(Object.class, Arrays.copyOf(var1, var1.length));
}

@Deprecated(message = "This method is deprecated and will be removed in the future releases.", replaceWith = @ReplaceWith(expression = "Handle async db operation in your own logic instead.", imports = []))
@JvmSynthetic
public inline fun <reified T> LitePal.findAsync(id: Long, isEager: Boolean): T {
   Intrinsics.reifiedOperationMarker(4, "T");
   return (T)LitePal.find(Object.class, var1, var3);
}

@Deprecated(message = "This method is deprecated and will be removed in the future releases.", replaceWith = @ReplaceWith(expression = "Handle async db operation in your own logic instead.", imports = []))
@JvmSynthetic
public inline fun <reified T> LitePal.findAsync(id: Long): FindExecutor<T> {
   Intrinsics.reifiedOperationMarker(4, "T");
   return (FindExecutor<T>)LitePal.findAsync(Object.class, var1);
}

@JvmSynthetic
public inline fun <reified T> LitePal.findFirst(): T {
   Intrinsics.reifiedOperationMarker(4, "T");
   return (T)LitePal.findFirst(Object.class);
}

@JvmSynthetic
public inline fun <reified T> LitePal.findFirst(isEager: Boolean): T {
   Intrinsics.reifiedOperationMarker(4, "T");
   return (T)LitePal.findFirst(Object.class, var1);
}

@Deprecated(message = "This method is deprecated and will be removed in the future releases.", replaceWith = @ReplaceWith(expression = "Handle async db operation in your own logic instead.", imports = []))
@JvmSynthetic
public inline fun <reified T> LitePal.findFirstAsync(): FindExecutor<T> {
   Intrinsics.reifiedOperationMarker(4, "T");
   return (FindExecutor<T>)LitePal.findFirstAsync(Object.class);
}

@Deprecated(message = "This method is deprecated and will be removed in the future releases.", replaceWith = @ReplaceWith(expression = "Handle async db operation in your own logic instead.", imports = []))
@JvmSynthetic
public inline fun <reified T> LitePal.findFirstAsync(isEager: Boolean): FindExecutor<T> {
   Intrinsics.reifiedOperationMarker(4, "T");
   return (FindExecutor<T>)LitePal.findFirstAsync(Object.class, var1);
}

@JvmSynthetic
public inline fun <reified T> LitePal.findLast(): T {
   Intrinsics.reifiedOperationMarker(4, "T");
   return (T)LitePal.findLast(Object.class);
}

@JvmSynthetic
public inline fun <reified T> LitePal.findLast(isEager: Boolean): T {
   Intrinsics.reifiedOperationMarker(4, "T");
   return (T)LitePal.findLast(Object.class, var1);
}

@Deprecated(message = "This method is deprecated and will be removed in the future releases.", replaceWith = @ReplaceWith(expression = "Handle async db operation in your own logic instead.", imports = []))
@JvmSynthetic
public inline fun <reified T> LitePal.findLastAsync(): FindExecutor<T> {
   Intrinsics.reifiedOperationMarker(4, "T");
   return (FindExecutor<T>)LitePal.findLastAsync(Object.class);
}

@Deprecated(message = "This method is deprecated and will be removed in the future releases.", replaceWith = @ReplaceWith(expression = "Handle async db operation in your own logic instead.", imports = []))
@JvmSynthetic
public inline fun <reified T> LitePal.findLastAsync(isEager: Boolean): FindExecutor<T> {
   Intrinsics.reifiedOperationMarker(4, "T");
   return (FindExecutor<T>)LitePal.findLastAsync(Object.class, var1);
}

@JvmSynthetic
public inline fun <reified T> LitePal.isExist(vararg conditions: String?): Boolean {
   Intrinsics.reifiedOperationMarker(4, "T");
   return LitePal.isExist(Object.class, Arrays.copyOf(var1, var1.length));
}

@JvmSynthetic
public inline fun <reified T, reified R> LitePal.max(columnName: String): R {
   Intrinsics.reifiedOperationMarker(4, "T");
   Intrinsics.reifiedOperationMarker(4, "R");
   return (R)LitePal.max(Object.class, var1, Object.class);
}

@JvmSynthetic
public inline fun <reified R> LitePal.max(tableName: String, columnName: String): R {
   Intrinsics.reifiedOperationMarker(4, "R");
   return (R)LitePal.max(var1, var2, Object.class);
}

@Deprecated(message = "This method is deprecated and will be removed in the future releases.", replaceWith = @ReplaceWith(expression = "Handle async db operation in your own logic instead.", imports = []))
@JvmSynthetic
public inline fun <reified T, reified R> LitePal.maxAsync(columnName: String): FindExecutor<R> {
   Intrinsics.reifiedOperationMarker(4, "T");
   Intrinsics.reifiedOperationMarker(4, "R");
   return (FindExecutor<R>)LitePal.maxAsync(Object.class, var1, Object.class);
}

@Deprecated(message = "This method is deprecated and will be removed in the future releases.", replaceWith = @ReplaceWith(expression = "Handle async db operation in your own logic instead.", imports = []))
@JvmSynthetic
public inline fun <reified R> LitePal.maxAsync(tableName: String, columnName: String): FindExecutor<R> {
   Intrinsics.reifiedOperationMarker(4, "R");
   return (FindExecutor<R>)LitePal.maxAsync(var1, var2, Object.class);
}

@JvmSynthetic
public inline fun <reified T, reified R> LitePal.min(columnName: String): R {
   Intrinsics.reifiedOperationMarker(4, "T");
   Intrinsics.reifiedOperationMarker(4, "R");
   return (R)LitePal.min(Object.class, var1, Object.class);
}

@JvmSynthetic
public inline fun <reified R> LitePal.min(tableName: String, columnName: String): R {
   Intrinsics.reifiedOperationMarker(4, "R");
   return (R)LitePal.min(var1, var2, Object.class);
}

@Deprecated(message = "This method is deprecated and will be removed in the future releases.", replaceWith = @ReplaceWith(expression = "Handle async db operation in your own logic instead.", imports = []))
@JvmSynthetic
public inline fun <reified T, reified R> LitePal.minAsync(columnName: String): FindExecutor<R> {
   Intrinsics.reifiedOperationMarker(4, "T");
   Intrinsics.reifiedOperationMarker(4, "R");
   return (FindExecutor<R>)LitePal.minAsync(Object.class, var1, Object.class);
}

@Deprecated(message = "This method is deprecated and will be removed in the future releases.", replaceWith = @ReplaceWith(expression = "Handle async db operation in your own logic instead.", imports = []))
@JvmSynthetic
public inline fun <reified R> LitePal.minAsync(tableName: String, columnName: String): FindExecutor<R> {
   Intrinsics.reifiedOperationMarker(4, "R");
   return (FindExecutor<R>)LitePal.minAsync(var1, var2, Object.class);
}

public fun LitePal.runInTransaction(block: () -> Boolean): Boolean {
   // $VF: Couldn't be decompiled
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   // java.lang.RuntimeException: parsing failure!
   //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
   //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.createStatement(DomHelper.java:27)
   //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:157)
   //
   // Bytecode:
   // 00: ldc org/litepal/extension/LitePalKt
   // 02: astore 3
   // 03: aload 3
   // 04: monitorenter
   // 05: aload 0
   // 06: ldc_w "$this$runInTransaction"
   // 09: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNullParameter (Ljava/lang/Object;Ljava/lang/String;)V
   // 0c: aload 1
   // 0d: ldc_w "block"
   // 10: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNullParameter (Ljava/lang/Object;Ljava/lang/String;)V
   // 13: invokestatic org/litepal/LitePal.beginTransaction ()V
   // 16: aload 1
   // 17: invokeinterface kotlin/jvm/functions/Function0.invoke ()Ljava/lang/Object; 1
   // 1c: checkcast java/lang/Boolean
   // 1f: invokevirtual java/lang/Boolean.booleanValue ()Z
   // 22: istore 2
   // 23: goto 29
   // 26: astore 0
   // 27: bipush 0
   // 28: istore 2
   // 29: iload 2
   // 2a: ifeq 30
   // 2d: invokestatic org/litepal/LitePal.setTransactionSuccessful ()V
   // 30: invokestatic org/litepal/LitePal.endTransaction ()V
   // 33: aload 3
   // 34: monitorexit
   // 35: iload 2
   // 36: ireturn
   // 37: astore 0
   // 38: aload 3
   // 39: monitorexit
   // 3a: aload 0
   // 3b: athrow
}

public fun <T : LitePalSupport> Collection<T>.saveAll(): Boolean {
   return LitePal.saveAll(var0);
}

@JvmSynthetic
public inline fun <reified T, reified R> LitePal.sum(columnName: String): R {
   Intrinsics.reifiedOperationMarker(4, "T");
   Intrinsics.reifiedOperationMarker(4, "R");
   return (R)LitePal.sum(Object.class, var1, Object.class);
}

@JvmSynthetic
public inline fun <reified R> LitePal.sum(tableName: String, columnName: String): R {
   Intrinsics.reifiedOperationMarker(4, "R");
   return (R)LitePal.sum(var1, var2, Object.class);
}

@Deprecated(message = "This method is deprecated and will be removed in the future releases.", replaceWith = @ReplaceWith(expression = "Handle async db operation in your own logic instead.", imports = []))
@JvmSynthetic
public inline fun <reified T, reified R> LitePal.sumAsync(columnName: String): FindExecutor<R> {
   Intrinsics.reifiedOperationMarker(4, "T");
   Intrinsics.reifiedOperationMarker(4, "R");
   return (FindExecutor<R>)LitePal.sumAsync(Object.class, var1, Object.class);
}

@Deprecated(message = "This method is deprecated and will be removed in the future releases.", replaceWith = @ReplaceWith(expression = "Handle async db operation in your own logic instead.", imports = []))
@JvmSynthetic
public inline fun <reified R> LitePal.sumAsync(tableName: String, columnName: String): FindExecutor<R> {
   Intrinsics.reifiedOperationMarker(4, "R");
   return (FindExecutor<R>)LitePal.sumAsync(var1, var2, Object.class);
}

@JvmSynthetic
public inline fun <reified T> LitePal.update(values: ContentValues, id: Long): Int {
   Intrinsics.reifiedOperationMarker(4, "T");
   return LitePal.update(Object.class, var1, var2);
}

@JvmSynthetic
public inline fun <reified T> LitePal.updateAll(values: ContentValues, vararg conditions: String?): Int {
   Intrinsics.reifiedOperationMarker(4, "T");
   return LitePal.updateAll(Object.class, var1, Arrays.copyOf(var2, var2.length));
}

@Deprecated(message = "This method is deprecated and will be removed in the future releases.", replaceWith = @ReplaceWith(expression = "Handle async db operation in your own logic instead.", imports = []))
@JvmSynthetic
public inline fun <reified T> LitePal.updateAllAsync(values: ContentValues, vararg conditions: String?): UpdateOrDeleteExecutor {
   Intrinsics.reifiedOperationMarker(4, "T");
   return LitePal.updateAllAsync(Object.class, var1, Arrays.copyOf(var2, var2.length));
}

@Deprecated(message = "This method is deprecated and will be removed in the future releases.", replaceWith = @ReplaceWith(expression = "Handle async db operation in your own logic instead.", imports = []))
@JvmSynthetic
public inline fun <reified T> LitePal.updateAsync(values: ContentValues, id: Long): UpdateOrDeleteExecutor {
   Intrinsics.reifiedOperationMarker(4, "T");
   return LitePal.updateAsync(Object.class, var1, var2);
}

