package com.drake.net.tag

import com.drake.net.interfaces.ProgressListener
import java.io.File
import java.util.HashMap
import java.util.concurrent.ConcurrentLinkedQueue
import kotlin.reflect.KType

sealed class NetTag protected constructor() {
   @JvmInline
   inline class CacheKey {
      public final val value: String

      @JvmStatic
      fun `constructor-impl`(var0: java.lang.String): java.lang.String {
         return var0;
      }

      @JvmStatic
      public open operator fun equals(other: Any?): Boolean {
         if (var1 !is NetTag.CacheKey) {
            return false;
         } else {
            return var0 == (var1 as NetTag.CacheKey).unbox-impl();
         }
      }

      @JvmStatic
      fun `equals-impl0`(var0: java.lang.String, var1: java.lang.String): Boolean {
         return var0 == var1;
      }

      @JvmStatic
      public open fun hashCode(): Int {
         return var0.hashCode();
      }

      @JvmStatic
      public open fun toString(): String {
         var var1: StringBuilder = new StringBuilder();
         var1.append("CacheKey(value=");
         var1.append(var0);
         var1.append(')');
         return var1.toString();
      }

      override fun equals(var1: Any): Boolean {
         return equals-impl(this.value, var1);
      }

      override fun hashCode(): Int {
         return hashCode-impl(this.value);
      }

      override fun toString(): java.lang.String {
         return toString-impl(this.value);
      }
   }

   @JvmInline
   inline class CacheValidTime {
      public final val value: Long

      @JvmStatic
      fun `constructor-impl`(var0: Long): Long {
         return var0;
      }

      @JvmStatic
      public open operator fun equals(other: Any?): Boolean {
         if (var2 !is NetTag.CacheValidTime) {
            return false;
         } else {
            return var0 == (var2 as NetTag.CacheValidTime).unbox-impl();
         }
      }

      @JvmStatic
      fun `equals-impl0`(var0: Long, var2: Long): Boolean {
         var var4: Boolean;
         if (var0 == var2) {
            var4 = true;
         } else {
            var4 = false;
         }

         return var4;
      }

      @JvmStatic
      public open fun hashCode(): Int {
         return NetTag$CacheValidTime$$ExternalSyntheticBackport0.m(var0);
      }

      @JvmStatic
      public open fun toString(): String {
         var var2: StringBuilder = new StringBuilder();
         var2.append("CacheValidTime(value=");
         var2.append(var0);
         var2.append(')');
         return var2.toString();
      }

      override fun equals(var1: Any): Boolean {
         return equals-impl(this.value, var1);
      }

      override fun hashCode(): Int {
         return hashCode-impl(this.value);
      }

      override fun toString(): java.lang.String {
         return toString-impl(this.value);
      }
   }

   @JvmInline
   inline class DownloadFileConflictRename {
      public final val value: Boolean

      @JvmStatic
      fun `constructor-impl`(var0: Boolean): Boolean {
         return var0;
      }

      @JvmStatic
      public open operator fun equals(other: Any?): Boolean {
         if (var1 !is NetTag.DownloadFileConflictRename) {
            return false;
         } else {
            return var0 == (var1 as NetTag.DownloadFileConflictRename).unbox-impl();
         }
      }

      @JvmStatic
      fun `equals-impl0`(var0: Boolean, var1: Boolean): Boolean {
         if (var0 == var1) {
            var0 = true;
         } else {
            var0 = false;
         }

         return var0;
      }

      @JvmStatic
      public open fun hashCode(): Int {
         var var1: Byte = var0;
         if (var0 != 0) {
            var1 = 1;
         }

         return var1;
      }

      @JvmStatic
      public open fun toString(): String {
         var var1: StringBuilder = new StringBuilder();
         var1.append("DownloadFileConflictRename(value=");
         var1.append(var0);
         var1.append(')');
         return var1.toString();
      }

      override fun equals(var1: Any): Boolean {
         return equals-impl(this.value, var1);
      }

      override fun hashCode(): Int {
         return hashCode-impl(this.value);
      }

      override fun toString(): java.lang.String {
         return toString-impl(this.value);
      }
   }

   @JvmInline
   inline class DownloadFileDir {
      public final val value: String

      @JvmStatic
      fun `constructor-impl`(var0: File): java.lang.String {
         var var1: java.lang.String = var0.getAbsolutePath();
         return constructor-impl(var1);
      }

      @JvmStatic
      fun `constructor-impl`(var0: java.lang.String): java.lang.String {
         return var0;
      }

      @JvmStatic
      public open operator fun equals(other: Any?): Boolean {
         if (var1 !is NetTag.DownloadFileDir) {
            return false;
         } else {
            return var0 == (var1 as NetTag.DownloadFileDir).unbox-impl();
         }
      }

      @JvmStatic
      fun `equals-impl0`(var0: java.lang.String, var1: java.lang.String): Boolean {
         return var0 == var1;
      }

      @JvmStatic
      public open fun hashCode(): Int {
         return var0.hashCode();
      }

      @JvmStatic
      public open fun toString(): String {
         var var1: StringBuilder = new StringBuilder();
         var1.append("DownloadFileDir(value=");
         var1.append(var0);
         var1.append(')');
         return var1.toString();
      }

      override fun equals(var1: Any): Boolean {
         return equals-impl(this.value, var1);
      }

      override fun hashCode(): Int {
         return hashCode-impl(this.value);
      }

      override fun toString(): java.lang.String {
         return toString-impl(this.value);
      }
   }

   @JvmInline
   inline class DownloadFileMD5Verify {
      public final val value: Boolean

      @JvmStatic
      fun `constructor-impl`(var0: Boolean): Boolean {
         return var0;
      }

      @JvmStatic
      public open operator fun equals(other: Any?): Boolean {
         if (var1 !is NetTag.DownloadFileMD5Verify) {
            return false;
         } else {
            return var0 == (var1 as NetTag.DownloadFileMD5Verify).unbox-impl();
         }
      }

      @JvmStatic
      fun `equals-impl0`(var0: Boolean, var1: Boolean): Boolean {
         if (var0 == var1) {
            var0 = true;
         } else {
            var0 = false;
         }

         return var0;
      }

      @JvmStatic
      public open fun hashCode(): Int {
         var var1: Byte = var0;
         if (var0 != 0) {
            var1 = 1;
         }

         return var1;
      }

      @JvmStatic
      public open fun toString(): String {
         var var1: StringBuilder = new StringBuilder();
         var1.append("DownloadFileMD5Verify(value=");
         var1.append(var0);
         var1.append(')');
         return var1.toString();
      }

      override fun equals(var1: Any): Boolean {
         return equals-impl(this.value, var1);
      }

      override fun hashCode(): Int {
         return hashCode-impl(this.value);
      }

      override fun toString(): java.lang.String {
         return toString-impl(this.value);
      }
   }

   @JvmInline
   inline class DownloadFileName {
      public final val value: String

      @JvmStatic
      fun `constructor-impl`(var0: java.lang.String): java.lang.String {
         return var0;
      }

      @JvmStatic
      public open operator fun equals(other: Any?): Boolean {
         if (var1 !is NetTag.DownloadFileName) {
            return false;
         } else {
            return var0 == (var1 as NetTag.DownloadFileName).unbox-impl();
         }
      }

      @JvmStatic
      fun `equals-impl0`(var0: java.lang.String, var1: java.lang.String): Boolean {
         return var0 == var1;
      }

      @JvmStatic
      public open fun hashCode(): Int {
         return var0.hashCode();
      }

      @JvmStatic
      public open fun toString(): String {
         var var1: StringBuilder = new StringBuilder();
         var1.append("DownloadFileName(value=");
         var1.append(var0);
         var1.append(')');
         return var1.toString();
      }

      override fun equals(var1: Any): Boolean {
         return equals-impl(this.value, var1);
      }

      override fun hashCode(): Int {
         return hashCode-impl(this.value);
      }

      override fun toString(): java.lang.String {
         return toString-impl(this.value);
      }
   }

   @JvmInline
   inline class DownloadFileNameDecode {
      public final val value: Boolean

      @JvmStatic
      fun `constructor-impl`(var0: Boolean): Boolean {
         return var0;
      }

      @JvmStatic
      public open operator fun equals(other: Any?): Boolean {
         if (var1 !is NetTag.DownloadFileNameDecode) {
            return false;
         } else {
            return var0 == (var1 as NetTag.DownloadFileNameDecode).unbox-impl();
         }
      }

      @JvmStatic
      fun `equals-impl0`(var0: Boolean, var1: Boolean): Boolean {
         if (var0 == var1) {
            var0 = true;
         } else {
            var0 = false;
         }

         return var0;
      }

      @JvmStatic
      public open fun hashCode(): Int {
         var var1: Byte = var0;
         if (var0 != 0) {
            var1 = 1;
         }

         return var1;
      }

      @JvmStatic
      public open fun toString(): String {
         var var1: StringBuilder = new StringBuilder();
         var1.append("DownloadFileNameDecode(value=");
         var1.append(var0);
         var1.append(')');
         return var1.toString();
      }

      override fun equals(var1: Any): Boolean {
         return equals-impl(this.value, var1);
      }

      override fun hashCode(): Int {
         return hashCode-impl(this.value);
      }

      override fun toString(): java.lang.String {
         return toString-impl(this.value);
      }
   }

   class DownloadListeners : ConcurrentLinkedQueue<ProgressListener> {
   }

   @JvmInline
   inline class DownloadTempFile {
      public final val value: Boolean

      @JvmStatic
      fun `constructor-impl`(var0: Boolean): Boolean {
         return var0;
      }

      @JvmStatic
      public open operator fun equals(other: Any?): Boolean {
         if (var1 !is NetTag.DownloadTempFile) {
            return false;
         } else {
            return var0 == (var1 as NetTag.DownloadTempFile).unbox-impl();
         }
      }

      @JvmStatic
      fun `equals-impl0`(var0: Boolean, var1: Boolean): Boolean {
         if (var0 == var1) {
            var0 = true;
         } else {
            var0 = false;
         }

         return var0;
      }

      @JvmStatic
      public open fun hashCode(): Int {
         var var1: Byte = var0;
         if (var0 != 0) {
            var1 = 1;
         }

         return var1;
      }

      @JvmStatic
      public open fun toString(): String {
         var var1: StringBuilder = new StringBuilder();
         var1.append("DownloadTempFile(value=");
         var1.append(var0);
         var1.append(')');
         return var1.toString();
      }

      override fun equals(var1: Any): Boolean {
         return equals-impl(this.value, var1);
      }

      override fun hashCode(): Int {
         return hashCode-impl(this.value);
      }

      override fun toString(): java.lang.String {
         return toString-impl(this.value);
      }
   }

   class Extras : HashMap<java.lang.String, Object> {
   }

   @JvmInline
   inline class RequestGroup {
      public final val value: Any

      @JvmStatic
      fun `constructor-impl`(var0: Any): Any {
         return var0;
      }

      @JvmStatic
      public open operator fun equals(other: Any?): Boolean {
         if (var1 !is NetTag.RequestGroup) {
            return false;
         } else {
            return var0 == (var1 as NetTag.RequestGroup).unbox-impl();
         }
      }

      @JvmStatic
      fun `equals-impl0`(var0: Any, var1: Any): Boolean {
         return var0 == var1;
      }

      @JvmStatic
      public open fun hashCode(): Int {
         return var0.hashCode();
      }

      @JvmStatic
      public open fun toString(): String {
         var var1: StringBuilder = new StringBuilder();
         var1.append("RequestGroup(value=");
         var1.append(var0);
         var1.append(')');
         return var1.toString();
      }

      override fun equals(var1: Any): Boolean {
         return equals-impl(this.value, var1);
      }

      override fun hashCode(): Int {
         return hashCode-impl(this.value);
      }

      override fun toString(): java.lang.String {
         return toString-impl(this.value);
      }
   }

   @JvmInline
   inline class RequestId {
      public final val value: Any

      @JvmStatic
      fun `constructor-impl`(var0: Any): Any {
         return var0;
      }

      @JvmStatic
      public open operator fun equals(other: Any?): Boolean {
         if (var1 !is NetTag.RequestId) {
            return false;
         } else {
            return var0 == (var1 as NetTag.RequestId).unbox-impl();
         }
      }

      @JvmStatic
      fun `equals-impl0`(var0: Any, var1: Any): Boolean {
         return var0 == var1;
      }

      @JvmStatic
      public open fun hashCode(): Int {
         return var0.hashCode();
      }

      @JvmStatic
      public open fun toString(): String {
         var var1: StringBuilder = new StringBuilder();
         var1.append("RequestId(value=");
         var1.append(var0);
         var1.append(')');
         return var1.toString();
      }

      override fun equals(var1: Any): Boolean {
         return equals-impl(this.value, var1);
      }

      override fun hashCode(): Int {
         return hashCode-impl(this.value);
      }

      override fun toString(): java.lang.String {
         return toString-impl(this.value);
      }
   }

   @JvmInline
   inline class RequestKType {
      public final val value: KType

      @JvmStatic
      fun `constructor-impl`(var0: KType): KType {
         return var0;
      }

      @JvmStatic
      public open operator fun equals(other: Any?): Boolean {
         if (var1 !is NetTag.RequestKType) {
            return false;
         } else {
            return var0 == (var1 as NetTag.RequestKType).unbox-impl();
         }
      }

      @JvmStatic
      fun `equals-impl0`(var0: KType, var1: KType): Boolean {
         return var0 == var1;
      }

      @JvmStatic
      public open fun hashCode(): Int {
         return var0.hashCode();
      }

      @JvmStatic
      public open fun toString(): String {
         var var1: StringBuilder = new StringBuilder();
         var1.append("RequestKType(value=");
         var1.append(var0);
         var1.append(')');
         return var1.toString();
      }

      override fun equals(var1: Any): Boolean {
         return equals-impl(this.value, var1);
      }

      override fun hashCode(): Int {
         return hashCode-impl(this.value);
      }

      override fun toString(): java.lang.String {
         return toString-impl(this.value);
      }
   }

   class UploadListeners : ConcurrentLinkedQueue<ProgressListener> {
   }
}
