package androidx.activity.result.contract

import android.content.Context
import android.content.Intent

abstract class ActivityResultContract<I, O> {
   public abstract fun createIntent(context: Context, input: Any): Intent {
   }

   public open fun getSynchronousResult(context: Context, input: Any): androidx.activity.result.contract.ActivityResultContract.SynchronousResult<Any>? {
      return null;
   }

   public abstract fun parseResult(resultCode: Int, intent: Intent?): Any {
   }

   class SynchronousResult<T>(value: Any) {
      public final val value: Any

      init {
         this.value = (T)var1;
      }
   }
}
