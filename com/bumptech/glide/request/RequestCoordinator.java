package com.bumptech.glide.request;

public interface RequestCoordinator {
   boolean canNotifyCleared(Request var1);

   boolean canNotifyStatusChanged(Request var1);

   boolean canSetImage(Request var1);

   RequestCoordinator getRoot();

   boolean isAnyResourceSet();

   void onRequestFailed(Request var1);

   void onRequestSuccess(Request var1);

   public static enum RequestState {
      CLEARED,
      FAILED,
      PAUSED,
      RUNNING,
      SUCCESS;

      private static final RequestCoordinator.RequestState[] $VALUES;
      private final boolean isComplete;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         RequestCoordinator.RequestState var0 = new RequestCoordinator.RequestState(false);
         RUNNING = var0;
         RequestCoordinator.RequestState var2 = new RequestCoordinator.RequestState(false);
         PAUSED = var2;
         RequestCoordinator.RequestState var4 = new RequestCoordinator.RequestState(false);
         CLEARED = var4;
         RequestCoordinator.RequestState var3 = new RequestCoordinator.RequestState(true);
         SUCCESS = var3;
         RequestCoordinator.RequestState var1 = new RequestCoordinator.RequestState(true);
         FAILED = var1;
         $VALUES = new RequestCoordinator.RequestState[]{var0, var2, var4, var3, var1};
      }

      private RequestState(boolean var3) {
         this.isComplete = var3;
      }

      boolean isComplete() {
         return this.isComplete;
      }
   }
}
