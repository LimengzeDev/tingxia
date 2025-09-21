package com.bumptech.glide.request;

public class ThumbnailRequestCoordinator implements RequestCoordinator, Request {
   private volatile Request full;
   private RequestCoordinator.RequestState fullState = RequestCoordinator.RequestState.CLEARED;
   private boolean isRunningDuringBegin;
   private final RequestCoordinator parent;
   private final Object requestLock;
   private volatile Request thumb;
   private RequestCoordinator.RequestState thumbState = RequestCoordinator.RequestState.CLEARED;

   public ThumbnailRequestCoordinator(Object var1, RequestCoordinator var2) {
      this.requestLock = var1;
      this.parent = var2;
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
      Object var1 = this.requestLock;
      synchronized (var1){} // $VF: monitorenter 

      Throwable var10000;
      label286: {
         try {
            this.isRunningDuringBegin = true;
         } catch (Throwable var44) {
            var10000 = var44;
            boolean var10001 = false;
            break label286;
         }

         label287: {
            label277: {
               try {
                  if (this.fullState != RequestCoordinator.RequestState.SUCCESS && this.thumbState != RequestCoordinator.RequestState.RUNNING) {
                     this.thumbState = RequestCoordinator.RequestState.RUNNING;
                     this.thumb.begin();
                  }
               } catch (Throwable var43) {
                  var10000 = var43;
                  boolean var47 = false;
                  break label277;
               }

               label274:
               try {
                  if (this.isRunningDuringBegin && this.fullState != RequestCoordinator.RequestState.RUNNING) {
                     this.fullState = RequestCoordinator.RequestState.RUNNING;
                     this.full.begin();
                  }
                  break label287;
               } catch (Throwable var42) {
                  var10000 = var42;
                  boolean var48 = false;
                  break label274;
               }
            }

            Throwable var2 = var10000;

            try {
               this.isRunningDuringBegin = false;
               throw var2;
            } catch (Throwable var40) {
               var10000 = var40;
               boolean var49 = false;
               break label286;
            }
         }

         label270:
         try {
            this.isRunningDuringBegin = false;
            // $VF: monitorexit
            return;
         } catch (Throwable var41) {
            var10000 = var41;
            boolean var50 = false;
            break label270;
         }
      }

      while (true) {
         Throwable var45 = var10000;

         try {
            // $VF: monitorexit
            throw var45;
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
   public boolean canNotifyCleared(Request var1) {
      Object var3 = this.requestLock;
      synchronized (var3){} // $VF: monitorenter 

      Throwable var10000;
      label119: {
         boolean var2;
         label118: {
            label117: {
               try {
                  if (this.parentCanNotifyCleared() && var1.equals(this.full) && this.fullState != RequestCoordinator.RequestState.PAUSED) {
                     break label117;
                  }
               } catch (Throwable var15) {
                  var10000 = var15;
                  boolean var10001 = false;
                  break label119;
               }

               var2 = false;
               break label118;
            }

            var2 = true;
         }

         label107:
         try {
            // $VF: monitorexit
            return var2;
         } catch (Throwable var14) {
            var10000 = var14;
            boolean var17 = false;
            break label107;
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
      label119: {
         boolean var2;
         label118: {
            label117: {
               try {
                  if (this.parentCanNotifyStatusChanged() && var1.equals(this.full) && !this.isAnyResourceSet()) {
                     break label117;
                  }
               } catch (Throwable var15) {
                  var10000 = var15;
                  boolean var10001 = false;
                  break label119;
               }

               var2 = false;
               break label118;
            }

            var2 = true;
         }

         label107:
         try {
            // $VF: monitorexit
            return var2;
         } catch (Throwable var14) {
            var10000 = var14;
            boolean var17 = false;
            break label107;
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
      label126: {
         boolean var2;
         label125: {
            label124: {
               try {
                  if (this.parentCanSetImage() && (var1.equals(this.full) || this.fullState != RequestCoordinator.RequestState.SUCCESS)) {
                     break label124;
                  }
               } catch (Throwable var15) {
                  var10000 = var15;
                  boolean var10001 = false;
                  break label126;
               }

               var2 = false;
               break label125;
            }

            var2 = true;
         }

         label113:
         try {
            // $VF: monitorexit
            return var2;
         } catch (Throwable var14) {
            var10000 = var14;
            boolean var17 = false;
            break label113;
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

   @Override
   public void clear() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: aload 0
      // 01: getfield com/bumptech/glide/request/ThumbnailRequestCoordinator.requestLock Ljava/lang/Object;
      // 04: astore 1
      // 05: aload 1
      // 06: monitorenter
      // 07: aload 0
      // 08: bipush 0
      // 09: putfield com/bumptech/glide/request/ThumbnailRequestCoordinator.isRunningDuringBegin Z
      // 0c: aload 0
      // 0d: getstatic com/bumptech/glide/request/RequestCoordinator$RequestState.CLEARED Lcom/bumptech/glide/request/RequestCoordinator$RequestState;
      // 10: putfield com/bumptech/glide/request/ThumbnailRequestCoordinator.fullState Lcom/bumptech/glide/request/RequestCoordinator$RequestState;
      // 13: aload 0
      // 14: getstatic com/bumptech/glide/request/RequestCoordinator$RequestState.CLEARED Lcom/bumptech/glide/request/RequestCoordinator$RequestState;
      // 17: putfield com/bumptech/glide/request/ThumbnailRequestCoordinator.thumbState Lcom/bumptech/glide/request/RequestCoordinator$RequestState;
      // 1a: aload 0
      // 1b: getfield com/bumptech/glide/request/ThumbnailRequestCoordinator.thumb Lcom/bumptech/glide/request/Request;
      // 1e: invokeinterface com/bumptech/glide/request/Request.clear ()V 1
      // 23: aload 0
      // 24: getfield com/bumptech/glide/request/ThumbnailRequestCoordinator.full Lcom/bumptech/glide/request/Request;
      // 27: invokeinterface com/bumptech/glide/request/Request.clear ()V 1
      // 2c: aload 1
      // 2d: monitorexit
      // 2e: return
      // 2f: astore 2
      // 30: aload 1
      // 31: monitorexit
      // 32: aload 2
      // 33: athrow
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
      Object var3 = this.requestLock;
      synchronized (var3){} // $VF: monitorenter 

      Throwable var10000;
      label115: {
         boolean var1;
         label114: {
            label113: {
               try {
                  if (!this.thumb.isAnyResourceSet() && !this.full.isAnyResourceSet()) {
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

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public boolean isCleared() {
      Object var3 = this.requestLock;
      synchronized (var3){} // $VF: monitorenter 

      Throwable var10000;
      label101: {
         boolean var1;
         label100: {
            label99: {
               try {
                  if (this.fullState == RequestCoordinator.RequestState.CLEARED) {
                     break label99;
                  }
               } catch (Throwable var15) {
                  var10000 = var15;
                  boolean var10001 = false;
                  break label101;
               }

               var1 = false;
               break label100;
            }

            var1 = true;
         }

         label93:
         try {
            // $VF: monitorexit
            return var1;
         } catch (Throwable var14) {
            var10000 = var14;
            boolean var16 = false;
            break label93;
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
      Object var2 = this.requestLock;
      synchronized (var2){} // $VF: monitorenter 

      Throwable var10000;
      label101: {
         boolean var1;
         label100: {
            label99: {
               try {
                  if (this.fullState == RequestCoordinator.RequestState.SUCCESS) {
                     break label99;
                  }
               } catch (Throwable var15) {
                  var10000 = var15;
                  boolean var10001 = false;
                  break label101;
               }

               var1 = false;
               break label100;
            }

            var1 = true;
         }

         label93:
         try {
            // $VF: monitorexit
            return var1;
         } catch (Throwable var14) {
            var10000 = var14;
            boolean var16 = false;
            break label93;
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

   @Override
   public boolean isEquivalentTo(Request var1) {
      boolean var4 = var1 instanceof ThumbnailRequestCoordinator;
      boolean var3 = false;
      boolean var2 = var3;
      if (var4) {
         ThumbnailRequestCoordinator var5 = (ThumbnailRequestCoordinator)var1;
         if (this.full == null) {
            if (var5.full != null) {
               return var3;
            }
         } else if (!this.full.isEquivalentTo(var5.full)) {
            return var3;
         }

         if (this.thumb == null) {
            if (var5.thumb != null) {
               return var3;
            }
         } else if (!this.thumb.isEquivalentTo(var5.thumb)) {
            return var3;
         }

         var2 = true;
      }

      return var2;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public boolean isRunning() {
      Object var3 = this.requestLock;
      synchronized (var3){} // $VF: monitorenter 

      Throwable var10000;
      label101: {
         boolean var1;
         label100: {
            label99: {
               try {
                  if (this.fullState == RequestCoordinator.RequestState.RUNNING) {
                     break label99;
                  }
               } catch (Throwable var15) {
                  var10000 = var15;
                  boolean var10001 = false;
                  break label101;
               }

               var1 = false;
               break label100;
            }

            var1 = true;
         }

         label93:
         try {
            // $VF: monitorexit
            return var1;
         } catch (Throwable var14) {
            var10000 = var14;
            boolean var16 = false;
            break label93;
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
   public void onRequestFailed(Request var1) {
      Object var2 = this.requestLock;
      synchronized (var2){} // $VF: monitorenter 

      Throwable var10000;
      label191: {
         try {
            if (!var1.equals(this.full)) {
               this.thumbState = RequestCoordinator.RequestState.FAILED;
               // $VF: monitorexit
               return;
            }
         } catch (Throwable var32) {
            var10000 = var32;
            boolean var10001 = false;
            break label191;
         }

         try {
            this.fullState = RequestCoordinator.RequestState.FAILED;
            var33 = this.parent;
         } catch (Throwable var31) {
            var10000 = var31;
            boolean var35 = false;
            break label191;
         }

         if (var33 != null) {
            try {
               var33.onRequestFailed(this);
            } catch (Throwable var30) {
               var10000 = var30;
               boolean var36 = false;
               break label191;
            }
         }

         label174:
         try {
            // $VF: monitorexit
            return;
         } catch (Throwable var29) {
            var10000 = var29;
            boolean var37 = false;
            break label174;
         }
      }

      while (true) {
         Throwable var34 = var10000;

         try {
            // $VF: monitorexit
            throw var34;
         } catch (Throwable var28) {
            var10000 = var28;
            boolean var38 = false;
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
      label265: {
         try {
            if (var1.equals(this.thumb)) {
               this.thumbState = RequestCoordinator.RequestState.SUCCESS;
               // $VF: monitorexit
               return;
            }
         } catch (Throwable var44) {
            var10000 = var44;
            boolean var10001 = false;
            break label265;
         }

         try {
            this.fullState = RequestCoordinator.RequestState.SUCCESS;
            var45 = this.parent;
         } catch (Throwable var43) {
            var10000 = var43;
            boolean var47 = false;
            break label265;
         }

         if (var45 != null) {
            try {
               var45.onRequestSuccess(this);
            } catch (Throwable var42) {
               var10000 = var42;
               boolean var48 = false;
               break label265;
            }
         }

         try {
            if (!this.thumbState.isComplete()) {
               this.thumb.clear();
            }
         } catch (Throwable var41) {
            var10000 = var41;
            boolean var49 = false;
            break label265;
         }

         label245:
         try {
            // $VF: monitorexit
            return;
         } catch (Throwable var40) {
            var10000 = var40;
            boolean var50 = false;
            break label245;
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
      Object var2 = this.requestLock;
      synchronized (var2){} // $VF: monitorenter 

      Throwable var10000;
      label144: {
         try {
            if (!this.thumbState.isComplete()) {
               this.thumbState = RequestCoordinator.RequestState.PAUSED;
               this.thumb.pause();
            }
         } catch (Throwable var22) {
            var10000 = var22;
            boolean var10001 = false;
            break label144;
         }

         try {
            if (!this.fullState.isComplete()) {
               this.fullState = RequestCoordinator.RequestState.PAUSED;
               this.full.pause();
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
         Throwable var1 = var10000;

         try {
            // $VF: monitorexit
            throw var1;
         } catch (Throwable var19) {
            var10000 = var19;
            boolean var25 = false;
            continue;
         }
      }
   }

   public void setRequests(Request var1, Request var2) {
      this.full = var1;
      this.thumb = var2;
   }
}
