package androidx.constraintlayout.core.state;

import java.util.HashMap;
import java.util.Set;

public class Registry {
   private static final Registry sRegistry = new Registry();
   private HashMap<String, RegistryCallback> mCallbacks = new HashMap<>();

   public static Registry getInstance() {
      return sRegistry;
   }

   public String currentContent(String var1) {
      RegistryCallback var2 = this.mCallbacks.get(var1);
      return var2 != null ? var2.currentMotionScene() : null;
   }

   public String currentLayoutInformation(String var1) {
      RegistryCallback var2 = this.mCallbacks.get(var1);
      return var2 != null ? var2.currentLayoutInformation() : null;
   }

   public long getLastModified(String var1) {
      RegistryCallback var2 = this.mCallbacks.get(var1);
      return var2 != null ? var2.getLastModified() : Long.MAX_VALUE;
   }

   public Set<String> getLayoutList() {
      return this.mCallbacks.keySet();
   }

   public void register(String var1, RegistryCallback var2) {
      this.mCallbacks.put(var1, var2);
   }

   public void setDrawDebug(String var1, int var2) {
      RegistryCallback var3 = this.mCallbacks.get(var1);
      if (var3 != null) {
         var3.setDrawDebug(var2);
      }
   }

   public void setLayoutInformationMode(String var1, int var2) {
      RegistryCallback var3 = this.mCallbacks.get(var1);
      if (var3 != null) {
         var3.setLayoutInformationMode(var2);
      }
   }

   public void unregister(String var1, RegistryCallback var2) {
      this.mCallbacks.remove(var1);
   }

   public void updateContent(String var1, String var2) {
      RegistryCallback var3 = this.mCallbacks.get(var1);
      if (var3 != null) {
         var3.onNewMotionScene(var2);
      }
   }

   public void updateDimensions(String var1, int var2, int var3) {
      RegistryCallback var4 = this.mCallbacks.get(var1);
      if (var4 != null) {
         var4.onDimensions(var2, var3);
      }
   }

   public void updateProgress(String var1, float var2) {
      RegistryCallback var3 = this.mCallbacks.get(var1);
      if (var3 != null) {
         var3.onProgress(var2);
      }
   }
}
