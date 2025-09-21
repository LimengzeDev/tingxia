package org.litepal.extension

import kotlin.jvm.internal.Intrinsics
import org.litepal.FluentQuery
import org.litepal.crud.async.FindExecutor
import org.litepal.crud.async.FindMultiExecutor

@JvmSynthetic
public inline fun <reified T> FluentQuery.average(column: String): Double {
   Intrinsics.reifiedOperationMarker(4, "T");
   return var0.average(Object.class, var1);
}

@JvmSynthetic
public inline fun <reified T> FluentQuery.count(): Int {
   Intrinsics.reifiedOperationMarker(4, "T");
   return var0.count(Object.class);
}

@JvmSynthetic
public inline fun <reified T> FluentQuery.find(): List<T> {
   Intrinsics.reifiedOperationMarker(4, "T");
   var var1: java.util.List = var0.find(Object.class);
   return var1;
}

@JvmSynthetic
public inline fun <reified T> FluentQuery.find(isEager: Boolean): List<T> {
   Intrinsics.reifiedOperationMarker(4, "T");
   var var2: java.util.List = var0.find(Object.class, var1);
   return var2;
}

@Deprecated(message = "This method is deprecated and will be removed in the future releases.", replaceWith = @ReplaceWith(expression = "Handle async db operation in your own logic instead.", imports = []))
@JvmSynthetic
public inline fun <reified T> FluentQuery.findAsync(): FindMultiExecutor<T> {
   Intrinsics.reifiedOperationMarker(4, "T");
   return (FindMultiExecutor<T>)var0.findAsync(Object.class);
}

@Deprecated(message = "This method is deprecated and will be removed in the future releases.", replaceWith = @ReplaceWith(expression = "Handle async db operation in your own logic instead.", imports = []))
@JvmSynthetic
public inline fun <reified T> FluentQuery.findAsync(isEager: Boolean): FindMultiExecutor<T> {
   Intrinsics.reifiedOperationMarker(4, "T");
   return (FindMultiExecutor<T>)var0.findAsync(Object.class, var1);
}

@JvmSynthetic
public inline fun <reified T> FluentQuery.findFirst(): T? {
   Intrinsics.reifiedOperationMarker(4, "T");
   return (T)var0.findFirst(Object.class);
}

@JvmSynthetic
public inline fun <reified T> FluentQuery.findFirst(isEager: Boolean): T? {
   Intrinsics.reifiedOperationMarker(4, "T");
   return (T)var0.findFirst(Object.class, var1);
}

@Deprecated(message = "This method is deprecated and will be removed in the future releases.", replaceWith = @ReplaceWith(expression = "Handle async db operation in your own logic instead.", imports = []))
@JvmSynthetic
public inline fun <reified T> FluentQuery.findFirstAsync(): FindExecutor<T> {
   Intrinsics.reifiedOperationMarker(4, "T");
   var var1: FindExecutor = var0.findFirstAsync(Object.class);
   return var1;
}

@JvmSynthetic
public inline fun <reified T> FluentQuery.findLast(): T? {
   Intrinsics.reifiedOperationMarker(4, "T");
   return (T)var0.findLast(Object.class);
}

@JvmSynthetic
public inline fun <reified T> FluentQuery.findLast(isEager: Boolean): T? {
   Intrinsics.reifiedOperationMarker(4, "T");
   return (T)var0.findLast(Object.class, var1);
}

@JvmSynthetic
public inline fun <reified T, reified R> FluentQuery.max(columnName: String): R {
   Intrinsics.reifiedOperationMarker(4, "T");
   Intrinsics.reifiedOperationMarker(4, "R");
   return (R)var0.max(Object.class, var1, Object.class);
}

@JvmSynthetic
public inline fun <reified R> FluentQuery.max(tableName: String, columnName: String): R {
   Intrinsics.reifiedOperationMarker(4, "R");
   return (R)var0.max(var1, var2, Object.class);
}

@JvmSynthetic
public inline fun <reified T, reified R> FluentQuery.min(columnName: String): R {
   Intrinsics.reifiedOperationMarker(4, "T");
   Intrinsics.reifiedOperationMarker(4, "R");
   return (R)var0.min(Object.class, var1, Object.class);
}

@JvmSynthetic
public inline fun <reified R> FluentQuery.min(tableName: String, columnName: String): R {
   Intrinsics.reifiedOperationMarker(4, "R");
   return (R)var0.min(var1, var2, Object.class);
}

@JvmSynthetic
public inline fun <reified T, reified R> FluentQuery.sum(columnName: String): R {
   Intrinsics.reifiedOperationMarker(4, "T");
   Intrinsics.reifiedOperationMarker(4, "R");
   return (R)var0.sum(Object.class, var1, Object.class);
}

@JvmSynthetic
public inline fun <reified R> FluentQuery.sum(tableName: String, columnName: String): R {
   Intrinsics.reifiedOperationMarker(4, "R");
   return (R)var0.sum(var1, var2, Object.class);
}

