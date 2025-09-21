package androidx.constraintlayout.core.motion.utils;

public interface StopEngine {
   String debug(String var1, float var2);

   float getInterpolation(float var1);

   float getVelocity();

   float getVelocity(float var1);

   boolean isStopped();
}
