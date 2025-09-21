package androidx.constraintlayout.motion.utils;

import androidx.constraintlayout.core.motion.utils.SpringStopEngine;
import androidx.constraintlayout.core.motion.utils.StopEngine;
import androidx.constraintlayout.core.motion.utils.StopLogicEngine;
import androidx.constraintlayout.motion.widget.MotionInterpolator;

public class StopLogic extends MotionInterpolator {
   private StopEngine mEngine;
   private SpringStopEngine mSpringStopEngine;
   private StopLogicEngine mStopLogicEngine;

   public StopLogic() {
      StopLogicEngine var1 = new StopLogicEngine();
      this.mStopLogicEngine = var1;
      this.mEngine = var1;
   }

   public void config(float var1, float var2, float var3, float var4, float var5, float var6) {
      StopLogicEngine var7 = this.mStopLogicEngine;
      this.mEngine = var7;
      var7.config(var1, var2, var3, var4, var5, var6);
   }

   public String debug(String var1, float var2) {
      return this.mEngine.debug(var1, var2);
   }

   @Override
   public float getInterpolation(float var1) {
      return this.mEngine.getInterpolation(var1);
   }

   @Override
   public float getVelocity() {
      return this.mEngine.getVelocity();
   }

   public float getVelocity(float var1) {
      return this.mEngine.getVelocity(var1);
   }

   public boolean isStopped() {
      return this.mEngine.isStopped();
   }

   public void springConfig(float var1, float var2, float var3, float var4, float var5, float var6, float var7, int var8) {
      if (this.mSpringStopEngine == null) {
         this.mSpringStopEngine = new SpringStopEngine();
      }

      SpringStopEngine var9 = this.mSpringStopEngine;
      this.mEngine = var9;
      var9.springConfig(var1, var2, var3, var4, var5, var6, var7, var8);
   }
}
