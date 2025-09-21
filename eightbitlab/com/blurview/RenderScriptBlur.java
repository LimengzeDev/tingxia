package eightbitlab.com.blurview;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Bitmap.Config;
import android.renderscript.Allocation;
import android.renderscript.Element;
import android.renderscript.RenderScript;
import android.renderscript.ScriptIntrinsicBlur;

public final class RenderScriptBlur implements BlurAlgorithm {
   private final ScriptIntrinsicBlur blurScript;
   private int lastBitmapHeight;
   private int lastBitmapWidth = -1;
   private Allocation outAllocation;
   private final RenderScript renderScript;

   public RenderScriptBlur(Context var1) {
      this.lastBitmapHeight = -1;
      RenderScript var2 = RenderScript.create(var1);
      this.renderScript = var2;
      this.blurScript = ScriptIntrinsicBlur.create(var2, Element.U8_4(var2));
   }

   private boolean canReuseAllocation(Bitmap var1) {
      boolean var2;
      if (var1.getHeight() == this.lastBitmapHeight && var1.getWidth() == this.lastBitmapWidth) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   @Override
   public final Bitmap blur(Bitmap var1, float var2) {
      Allocation var4 = Allocation.createFromBitmap(this.renderScript, var1);
      if (!this.canReuseAllocation(var1)) {
         Allocation var3 = this.outAllocation;
         if (var3 != null) {
            var3.destroy();
         }

         this.outAllocation = Allocation.createTyped(this.renderScript, var4.getType());
         this.lastBitmapWidth = var1.getWidth();
         this.lastBitmapHeight = var1.getHeight();
      }

      this.blurScript.setRadius(var2);
      this.blurScript.setInput(var4);
      this.blurScript.forEach(this.outAllocation);
      this.outAllocation.copyTo(var1);
      var4.destroy();
      return var1;
   }

   @Override
   public boolean canModifyBitmap() {
      return true;
   }

   @Override
   public final void destroy() {
      this.blurScript.destroy();
      this.renderScript.destroy();
      Allocation var1 = this.outAllocation;
      if (var1 != null) {
         var1.destroy();
      }
   }

   @Override
   public Config getSupportedBitmapConfig() {
      return Config.ARGB_8888;
   }
}
