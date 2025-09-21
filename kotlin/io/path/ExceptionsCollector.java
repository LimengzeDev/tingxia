package kotlin.io.path

import java.nio.file.FileSystemException
import java.nio.file.Path
import java.util.ArrayList

private class ExceptionsCollector(limit: Int) {
   public final val collectedExceptions: MutableList<Exception>
   private final val limit: Int
   public final var path: Path?
      internal set
   public final var totalExceptions: Int
      private set

   fun ExceptionsCollector() {
      this(0, 1, null);
   }

   init {
      this.limit = var1;
      this.collectedExceptions = new ArrayList<>();
   }

   public fun collect(exception: Exception) {
      var var2: Boolean = true;
      this.totalExceptions += 1;
      if (this.collectedExceptions.size() >= this.limit) {
         var2 = false;
      }

      if (var2) {
         var var4: Exception = var1;
         if (this.path != null) {
            var var5: java.lang.Throwable = new FileSystemException(java.lang.String.valueOf(this.path)).initCause(var1);
            var4 = var5 as FileSystemException;
         }

         this.collectedExceptions.add(var4);
      }
   }

   public fun enterEntry(name: Path) {
      if (this.path != null) {
         var1 = this.path.resolve(var1);
      } else {
         var1 = null;
      }

      this.path = var1;
   }

   public fun exitEntry(name: Path) {
      var var5: Path;
      if (this.path != null) {
         var5 = this.path.getFileName();
      } else {
         var5 = null;
      }

      if (var1 == var5) {
         var1 = null;
         if (this.path != null) {
            var1 = this.path.getParent();
         }

         this.path = var1;
      } else {
         throw new IllegalArgumentException("Failed requirement.".toString());
      }
   }
}
