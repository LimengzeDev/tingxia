package androidx.core.graphics

import android.graphics.Canvas
import android.graphics.Picture
import kotlin.jvm.internal.InlineMarker

public inline fun Picture.record(width: Int, height: Int, block: (Canvas) -> Unit): Picture {
   label13: {
      var var4: Canvas = var0.beginRecording(var1, var2);

      try {
         var3.invoke(var4);
      } catch (java.lang.Throwable var5) {
         InlineMarker.finallyStart(1);
         var0.endRecording();
         InlineMarker.finallyEnd(1);
      }

      InlineMarker.finallyStart(1);
      var0.endRecording();
      InlineMarker.finallyEnd(1);
   }
}

