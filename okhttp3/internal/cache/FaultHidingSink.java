package okhttp3.internal.cache

import java.io.IOException
import okio.Buffer
import okio.ForwardingSink
import okio.Sink

internal open class FaultHidingSink(delegate: Sink, onException: (IOException) -> Unit) : ForwardingSink(var1) {
   private final var hasErrors: Boolean
   public final val onException: (IOException) -> Unit

   init {
      this.onException = var2;
   }

   public override fun close() {
      if (!this.hasErrors) {
         try {
            super.close();
         } catch (IOException var2) {
            this.hasErrors = true;
            this.onException.invoke(var2);
         }
      }
   }

   public override fun flush() {
      if (!this.hasErrors) {
         try {
            super.flush();
         } catch (IOException var2) {
            this.hasErrors = true;
            this.onException.invoke(var2);
         }
      }
   }

   public override fun write(source: Buffer, byteCount: Long) {
      if (this.hasErrors) {
         var1.skip(var2);
      } else {
         try {
            super.write(var1, var2);
         } catch (IOException var4) {
            this.hasErrors = true;
            this.onException.invoke(var4);
         }
      }
   }
}
