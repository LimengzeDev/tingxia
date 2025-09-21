package com.bumptech.glide.request;

public final class ErrorRequestCoordinator implements RequestCoordinator, Request {
   private volatile Request error;
   private RequestCoordinator.RequestState errorState;
   private final RequestCoordinator parent;
   private volatile Request primary;
   private RequestCoordinator.RequestState primaryState = RequestCoordinator.RequestState.CLEARED;
   private final Object requestLock;

   public ErrorRequestCoordinator(Object var1, RequestCoordinator var2) {
      this.errorState = RequestCoordinator.RequestState.CLEARED;
      this.requestLock = var1;
      this.parent = var2;
   }

   private boolean isValidRequest(Request var1) {
      boolean var2;
      if (var1.equals(this.primary) || this.primaryState == RequestCoordinator.RequestState.FAILED && var1.equals(this.error)) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   private boolean parentCanNotifyCleared() {
      RequestCoordinator var2 = this.parent;
      boolean var1;
      if (var2 != null && !var2.canNotifyCleared(this)) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   private boolean parentCanNotifyStatusChanged() {
      RequestCoordinator var2 = this.parent;
      boolean var1;
      if (var2 != null && !var2.canNotifyStatusChanged(this)) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   private boolean parentCanSetImage() {
      RequestCoordinator var2 = this.parent;
      boolean var1;
      if (var2 != null && !var2.canSetImage(this)) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void begin() {
      Object var2 = this.requestLock;
      synchronized (var2){} // $VF: monitorenter 

      Throwable var10000;
      label96: {
         try {
            if (this.primaryState != RequestCoordinator.RequestState.RUNNING) {
               this.primaryState = RequestCoordinator.RequestState.RUNNING;
               this.primary.begin();
            }
         } catch (Throwable var14) {
            var10000 = var14;
            boolean var10001 = false;
            break label96;
         }

         label93:
         try {
            // $VF: monitorexit
            return;
         } catch (Throwable var13) {
            var10000 = var13;
            boolean var15 = false;
            break label93;
         }
      }

      while (true) {
         Throwable var1 = var10000;

         try {
            // $VF: monitorexit
            throw var1;
         } catch (Throwable var12) {
            var10000 = var12;
            boolean var16 = false;
            continue;
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public boolean canNotifyCleared(Request var1) {
      Object var3 = this.requestLock;
      synchronized (var3){} // $VF: monitorenter 

      Throwable var10000;
      label114: {
         boolean var2;
         label113: {
            label112: {
               try {
                  if (this.parentCanNotifyCleared() && this.isValidRequest(var1)) {
                     break label112;
                  }
               } catch (Throwable var15) {
                  var10000 = var15;
                  boolean var10001 = false;
                  break label114;
               }

               var2 = false;
               break label113;
            }

            var2 = true;
         }

         label103:
         try {
            // $VF: monitorexit
            return var2;
         } catch (Throwable var14) {
            var10000 = var14;
            boolean var17 = false;
            break label103;
         }
      }

      while (true) {
         Throwable var16 = var10000;

         try {
            // $VF: monitorexit
            throw var16;
         } catch (Throwable var13) {
            var10000 = var13;
            boolean var18 = false;
            continue;
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public boolean canNotifyStatusChanged(Request var1) {
      Object var3 = this.requestLock;
      synchronized (var3){} // $VF: monitorenter 

      Throwable var10000;
      label114: {
         boolean var2;
         label113: {
            label112: {
               try {
                  if (this.parentCanNotifyStatusChanged() && this.isValidRequest(var1)) {
                     break label112;
                  }
               } catch (Throwable var15) {
                  var10000 = var15;
                  boolean var10001 = false;
                  break label114;
               }

               var2 = false;
               break label113;
            }

            var2 = true;
         }

         label103:
         try {
            // $VF: monitorexit
            return var2;
         } catch (Throwable var14) {
            var10000 = var14;
            boolean var17 = false;
            break label103;
         }
      }

      while (true) {
         Throwable var16 = var10000;

         try {
            // $VF: monitorexit
            throw var16;
         } catch (Throwable var13) {
            var10000 = var13;
            boolean var18 = false;
            continue;
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public boolean canSetImage(Request var1) {
      Object var3 = this.requestLock;
      synchronized (var3){} // $VF: monitorenter 

      Throwable var10000;
      label114: {
         boolean var2;
         label113: {
            label112: {
               try {
                  if (this.parentCanSetImage() && this.isValidRequest(var1)) {
                     break label112;
                  }
               } catch (Throwable var15) {
                  var10000 = var15;
                  boolean var10001 = false;
                  break label114;
               }

               var2 = false;
               break label113;
            }

            var2 = true;
         }

         label103:
         try {
            // $VF: monitorexit
            return var2;
         } catch (Throwable var14) {
            var10000 = var14;
            boolean var17 = false;
            break label103;
         }
      }

      while (true) {
         Throwable var16 = var10000;

         try {
            // $VF: monitorexit
            throw var16;
         } catch (Throwable var13) {
            var10000 = var13;
            boolean var18 = false;
            continue;
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void clear() {
      Object var2 = this.requestLock;
      synchronized (var2){} // $VF: monitorenter 

      Throwable var10000;
      label96: {
         try {
            this.primaryState = RequestCoordinator.RequestState.CLEARED;
            this.primary.clear();
            if (this.errorState != RequestCoordinator.RequestState.CLEARED) {
               this.errorState = RequestCoordinator.RequestState.CLEARED;
               this.error.clear();
            }
         } catch (Throwable var14) {
            var10000 = var14;
            boolean var10001 = false;
            break label96;
         }

         label93:
         try {
            // $VF: monitorexit
            return;
         } catch (Throwable var13) {
            var10000 = var13;
            boolean var15 = false;
            break label93;
         }
      }

      while (true) {
         Throwable var1 = var10000;

         try {
            // $VF: monitorexit
            throw var1;
         } catch (Throwable var12) {
            var10000 = var12;
            boolean var16 = false;
            continue;
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public RequestCoordinator getRoot() {
      Object var2 = this.requestLock;
      synchronized (var2){} // $VF: monitorenter 

      Throwable var10000;
      label135: {
         RequestCoordinator var1;
         try {
            var1 = this.parent;
         } catch (Throwable var22) {
            var10000 = var22;
            boolean var10001 = false;
            break label135;
         }

         if (var1 != null) {
            try {
               var1 = var1.getRoot();
            } catch (Throwable var21) {
               var10000 = var21;
               boolean var25 = false;
               break label135;
            }
         } else {
            var1 = this;
         }

         label123:
         try {
            // $VF: monitorexit
            return var1;
         } catch (Throwable var20) {
            var10000 = var20;
            boolean var26 = false;
            break label123;
         }
      }

      while (true) {
         Throwable var24 = var10000;

         try {
            // $VF: monitorexit
            throw var24;
         } catch (Throwable var19) {
            var10000 = var19;
            boolean var27 = false;
            continue;
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public boolean isAnyResourceSet() {
      Object var2 = this.requestLock;
      synchronized (var2){} // $VF: monitorenter 

      Throwable var10000;
      label115: {
         boolean var1;
         label114: {
            label113: {
               try {
                  if (!this.primary.isAnyResourceSet() && !this.error.isAnyResourceSet()) {
                     break label113;
                  }
               } catch (Throwable var15) {
                  var10000 = var15;
                  boolean var10001 = false;
                  break label115;
               }

               var1 = true;
               break label114;
            }

            var1 = false;
         }

         label104:
         try {
            // $VF: monitorexit
            return var1;
         } catch (Throwable var14) {
            var10000 = var14;
            boolean var16 = false;
            break label104;
         }
      }

      while (true) {
         Throwable var3 = var10000;

         try {
            // $VF: monitorexit
            throw var3;
         } catch (Throwable var13) {
            var10000 = var13;
            boolean var17 = false;
            continue;
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public boolean isCleared() {
      Object var3 = this.requestLock;
      synchronized (var3){} // $VF: monitorenter 

      Throwable var10000;
      label114: {
         boolean var1;
         label113: {
            label112: {
               try {
                  if (this.primaryState == RequestCoordinator.RequestState.CLEARED && this.errorState == RequestCoordinator.RequestState.CLEARED) {
                     break label112;
                  }
               } catch (Throwable var15) {
                  var10000 = var15;
                  boolean var10001 = false;
                  break label114;
               }

               var1 = false;
               break label113;
            }

            var1 = true;
         }

         label103:
         try {
            // $VF: monitorexit
            return var1;
         } catch (Throwable var14) {
            var10000 = var14;
            boolean var16 = false;
            break label103;
         }
      }

      while (true) {
         Throwable var2 = var10000;

         try {
            // $VF: monitorexit
            throw var2;
         } catch (Throwable var13) {
            var10000 = var13;
            boolean var17 = false;
            continue;
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public boolean isComplete() {
      Object var3 = this.requestLock;
      synchronized (var3){} // $VF: monitorenter 

      Throwable var10000;
      label115: {
         boolean var1;
         label114: {
            label113: {
               try {
                  if (this.primaryState != RequestCoordinator.RequestState.SUCCESS && this.errorState != RequestCoordinator.RequestState.SUCCESS) {
                     break label113;
                  }
               } catch (Throwable var15) {
                  var10000 = var15;
                  boolean var10001 = false;
                  break label115;
               }

               var1 = true;
               break label114;
            }

            var1 = false;
         }

         label104:
         try {
            // $VF: monitorexit
            return var1;
         } catch (Throwable var14) {
            var10000 = var14;
            boolean var16 = false;
            break label104;
         }
      }

      while (true) {
         Throwable var2 = var10000;

         try {
            // $VF: monitorexit
            throw var2;
         } catch (Throwable var13) {
            var10000 = var13;
            boolean var17 = false;
            continue;
         }
      }
   }

   @Override
   public boolean isEquivalentTo(Request var1) {
      boolean var4 = var1 instanceof ErrorRequestCoordinator;
      boolean var3 = false;
      boolean var2 = var3;
      if (var4) {
         ErrorRequestCoordinator var5 = (ErrorRequestCoordinator)var1;
         var2 = var3;
         if (this.primary.isEquivalentTo(var5.primary)) {
            var2 = var3;
            if (this.error.isEquivalentTo(var5.error)) {
               var2 = true;
            }
         }
      }

      return var2;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public boolean isRunning() {
      Object var2 = this.requestLock;
      synchronized (var2){} // $VF: monitorenter 

      Throwable var10000;
      label115: {
         boolean var1;
         label114: {
            label113: {
               try {
                  if (this.primaryState != RequestCoordinator.RequestState.RUNNING && this.errorState != RequestCoordinator.RequestState.RUNNING) {
                     break label113;
                  }
               } catch (Throwable var15) {
                  var10000 = var15;
                  boolean var10001 = false;
                  break label115;
               }

               var1 = true;
               break label114;
            }

            var1 = false;
         }

         label104:
         try {
            // $VF: monitorexit
            return var1;
         } catch (Throwable var14) {
            var10000 = var14;
            boolean var16 = false;
            break label104;
         }
      }

      while (true) {
         Throwable var3 = var10000;

         try {
            // $VF: monitorexit
            throw var3;
         } catch (Throwable var13) {
            var10000 = var13;
            boolean var17 = false;
            continue;
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void onRequestFailed(Request var1) {
      Object var2 = this.requestLock;
      synchronized (var2){} // $VF: monitorenter 

      Throwable var10000;
      label281: {
         label285: {
            try {
               if (!var1.equals(this.error)) {
                  this.primaryState = RequestCoordinator.RequestState.FAILED;
                  if (this.errorState != RequestCoordinator.RequestState.RUNNING) {
                     this.errorState = RequestCoordinator.RequestState.RUNNING;
                     this.error.begin();
                  }
                  break label285;
               }
            } catch (Throwable var44) {
               var10000 = var44;
               boolean var10001 = false;
               break label281;
            }

            try {
               this.errorState = RequestCoordinator.RequestState.FAILED;
               var45 = this.parent;
            } catch (Throwable var43) {
               var10000 = var43;
               boolean var47 = false;
               break label281;
            }

            if (var45 != null) {
               try {
                  var45.onRequestFailed(this);
               } catch (Throwable var42) {
                  var10000 = var42;
                  boolean var48 = false;
                  break label281;
               }
            }

            try {
               // $VF: monitorexit
               return;
            } catch (Throwable var41) {
               var10000 = var41;
               boolean var49 = false;
               break label281;
            }
         }

         label264:
         try {
            // $VF: monitorexit
            return;
         } catch (Throwable var40) {
            var10000 = var40;
            boolean var50 = false;
            break label264;
         }
      }

      while (true) {
         Throwable var46 = var10000;

         try {
            // $VF: monitorexit
            throw var46;
         } catch (Throwable var39) {
            var10000 = var39;
            boolean var51 = false;
            continue;
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void onRequestSuccess(Request var1) {
      Object var2 = this.requestLock;
      synchronized (var2){} // $VF: monitorenter 

      Throwable var10000;
      label266: {
         label259: {
            try {
               if (var1.equals(this.primary)) {
                  this.primaryState = RequestCoordinator.RequestState.SUCCESS;
                  break label259;
               }
            } catch (Throwable var44) {
               var10000 = var44;
               boolean var10001 = false;
               break label266;
            }

            try {
               if (var1.equals(this.error)) {
                  this.errorState = RequestCoordinator.RequestState.SUCCESS;
               }
            } catch (Throwable var43) {
               var10000 = var43;
               boolean var47 = false;
               break label266;
            }
         }

         try {
            var45 = this.parent;
         } catch (Throwable var42) {
            var10000 = var42;
            boolean var48 = false;
            break label266;
         }

         if (var45 != null) {
            try {
               var45.onRequestSuccess(this);
            } catch (Throwable var41) {
               var10000 = var41;
               boolean var49 = false;
               break label266;
            }
         }

         label243:
         try {
            // $VF: monitorexit
            return;
         } catch (Throwable var40) {
            var10000 = var40;
            boolean var50 = false;
            break label243;
         }
      }

      while (true) {
         Throwable var46 = var10000;

         try {
            // $VF: monitorexit
            throw var46;
         } catch (Throwable var39) {
            var10000 = var39;
            boolean var51 = false;
            continue;
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void pause() {
      Object var1 = this.requestLock;
      synchronized (var1){} // $VF: monitorenter 

      Throwable var10000;
      label144: {
         try {
            if (this.primaryState == RequestCoordinator.RequestState.RUNNING) {
               this.primaryState = RequestCoordinator.RequestState.PAUSED;
               this.primary.pause();
            }
         } catch (Throwable var22) {
            var10000 = var22;
            boolean var10001 = false;
            break label144;
         }

         try {
            if (this.errorState == RequestCoordinator.RequestState.RUNNING) {
               this.errorState = RequestCoordinator.RequestState.PAUSED;
               this.error.pause();
            }
         } catch (Throwable var21) {
            var10000 = var21;
            boolean var23 = false;
            break label144;
         }

         label134:
         try {
            // $VF: monitorexit
            return;
         } catch (Throwable var20) {
            var10000 = var20;
            boolean var24 = false;
            break label134;
         }
      }

      while (true) {
         Throwable var2 = var10000;

         try {
            // $VF: monitorexit
            throw var2;
         } catch (Throwable var19) {
            var10000 = var19;
            boolean var25 = false;
            continue;
         }
      }
   }

   public void setRequests(Request var1, Request var2) {
      this.primary = var1;
      this.error = var2;
   }
}
