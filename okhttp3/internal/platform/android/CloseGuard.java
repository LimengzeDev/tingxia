package okhttp3.internal.platform.android

import java.lang.reflect.Method

internal class CloseGuard(getMethod: Method?, openMethod: Method?, warnIfOpenMethod: Method?) {
   @JvmStatic
   public CloseGuard.Companion Companion = new CloseGuard.Companion(null);

   private final val getMethod: Method?
   private final val openMethod: Method?
   private final val warnIfOpenMethod: Method?

   init {
      this.getMethod = var1;
      this.openMethod = var2;
      this.warnIfOpenMethod = var3;
   }

   public fun createAndOpen(closer: String): Any? {
      var var2: Method = this.getMethod;
      if (this.getMethod != null) {
         try {
            var var5: Any = var2.invoke(null);
            var var3: Method = this.openMethod;
            var3.invoke(var5, var1);
            return var5;
         } catch (Exception var4) {
         }
      }

      return null;
   }

   public fun warnIfOpen(closeGuardInstance: Any?): Boolean {
      var var2: Boolean = false;
      if (var1 != null) {
         try {
            var var4: Method = this.warnIfOpenMethod;
            var4.invoke(var1);
         } catch (Exception var5) {
            return false;
         }

         var2 = true;
      }

      return var2;
   }

   companion object Companion private constructor() {
      public fun get(): CloseGuard {
         var var1: Method;
         var var2: Method;
         var var3: Method;
         try {
            var var5: Class = Class.forName("dalvik.system.CloseGuard");
            var2 = var5.getMethod("get");
            var3 = var5.getMethod("open", java.lang.String.class);
            var1 = var5.getMethod("warnIfOpen");
         } catch (Exception var4) {
            var2 = null as Method;
            var1 = null as Method;
            var3 = null as Method;
         }

         return new CloseGuard(var2, var3, var1);
      }
   }
}
