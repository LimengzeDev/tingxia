package androidx.constraintlayout.core.state;

public interface RegistryCallback {
   String currentLayoutInformation();

   String currentMotionScene();

   long getLastModified();

   void onDimensions(int var1, int var2);

   void onNewMotionScene(String var1);

   void onProgress(float var1);

   void setDrawDebug(int var1);

   void setLayoutInformationMode(int var1);
}
