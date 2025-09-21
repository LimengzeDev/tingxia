package com.bumptech.glide.request;

import android.content.Context;
import android.content.res.Resources.Theme;
import android.graphics.drawable.Drawable;
import android.util.Log;
import com.bumptech.glide.GlideBuilder;
import com.bumptech.glide.GlideContext;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.Engine;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.resource.drawable.DrawableDecoderCompat;
import com.bumptech.glide.request.target.SizeReadyCallback;
import com.bumptech.glide.request.target.Target;
import com.bumptech.glide.request.transition.Transition;
import com.bumptech.glide.request.transition.TransitionFactory;
import com.bumptech.glide.util.LogTime;
import com.bumptech.glide.util.Util;
import com.bumptech.glide.util.pool.StateVerifier;
import java.util.List;
import java.util.concurrent.Executor;

public final class SingleRequest<R> implements Request, SizeReadyCallback, ResourceCallback {
   private static final String GLIDE_TAG = "Glide";
   private static final boolean IS_VERBOSE_LOGGABLE = Log.isLoggable("Request", 2);
   private static final String TAG = "Request";
   private final TransitionFactory<? super R> animationFactory;
   private final Executor callbackExecutor;
   private final Context context;
   private volatile Engine engine;
   private Drawable errorDrawable;
   private Drawable fallbackDrawable;
   private final GlideContext glideContext;
   private int height;
   private boolean isCallingCallbacks;
   private Engine.LoadStatus loadStatus;
   private final Object model;
   private final int overrideHeight;
   private final int overrideWidth;
   private Drawable placeholderDrawable;
   private final Priority priority;
   private final RequestCoordinator requestCoordinator;
   private final List<RequestListener<R>> requestListeners;
   private final Object requestLock;
   private final BaseRequestOptions<?> requestOptions;
   private RuntimeException requestOrigin;
   private Resource<R> resource;
   private long startTime;
   private final StateVerifier stateVerifier;
   private SingleRequest.Status status;
   private final String tag;
   private final Target<R> target;
   private final RequestListener<R> targetListener;
   private final Class<R> transcodeClass;
   private int width;

   private SingleRequest(
      Context var1,
      GlideContext var2,
      Object var3,
      Object var4,
      Class<R> var5,
      BaseRequestOptions<?> var6,
      int var7,
      int var8,
      Priority var9,
      Target<R> var10,
      RequestListener<R> var11,
      List<RequestListener<R>> var12,
      RequestCoordinator var13,
      Engine var14,
      TransitionFactory<? super R> var15,
      Executor var16
   ) {
      String var17;
      if (IS_VERBOSE_LOGGABLE) {
         var17 = String.valueOf(super.hashCode());
      } else {
         var17 = null;
      }

      this.tag = var17;
      this.stateVerifier = StateVerifier.newInstance();
      this.requestLock = var3;
      this.context = var1;
      this.glideContext = var2;
      this.model = var4;
      this.transcodeClass = var5;
      this.requestOptions = var6;
      this.overrideWidth = var7;
      this.overrideHeight = var8;
      this.priority = var9;
      this.target = var10;
      this.targetListener = var11;
      this.requestListeners = var12;
      this.requestCoordinator = var13;
      this.engine = var14;
      this.animationFactory = var15;
      this.callbackExecutor = var16;
      this.status = SingleRequest.Status.PENDING;
      if (this.requestOrigin == null && var2.getExperiments().isEnabled(GlideBuilder.LogRequestOrigins.class)) {
         this.requestOrigin = new RuntimeException("Glide request origin trace");
      }
   }

   private void assertNotCallingCallbacks() {
      if (this.isCallingCallbacks) {
         throw new IllegalStateException(
            "You can't start or clear loads in RequestListener or Target callbacks. If you're trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead."
         );
      }
   }

   private boolean canNotifyCleared() {
      RequestCoordinator var2 = this.requestCoordinator;
      boolean var1;
      if (var2 != null && !var2.canNotifyCleared(this)) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   private boolean canNotifyStatusChanged() {
      RequestCoordinator var2 = this.requestCoordinator;
      boolean var1;
      if (var2 != null && !var2.canNotifyStatusChanged(this)) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   private boolean canSetResource() {
      RequestCoordinator var2 = this.requestCoordinator;
      boolean var1;
      if (var2 != null && !var2.canSetImage(this)) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   private void cancel() {
      this.assertNotCallingCallbacks();
      this.stateVerifier.throwIfRecycled();
      this.target.removeCallback(this);
      Engine.LoadStatus var1 = this.loadStatus;
      if (var1 != null) {
         var1.cancel();
         this.loadStatus = null;
      }
   }

   private Drawable getErrorDrawable() {
      if (this.errorDrawable == null) {
         Drawable var1 = this.requestOptions.getErrorPlaceholder();
         this.errorDrawable = var1;
         if (var1 == null && this.requestOptions.getErrorId() > 0) {
            this.errorDrawable = this.loadDrawable(this.requestOptions.getErrorId());
         }
      }

      return this.errorDrawable;
   }

   private Drawable getFallbackDrawable() {
      if (this.fallbackDrawable == null) {
         Drawable var1 = this.requestOptions.getFallbackDrawable();
         this.fallbackDrawable = var1;
         if (var1 == null && this.requestOptions.getFallbackId() > 0) {
            this.fallbackDrawable = this.loadDrawable(this.requestOptions.getFallbackId());
         }
      }

      return this.fallbackDrawable;
   }

   private Drawable getPlaceholderDrawable() {
      if (this.placeholderDrawable == null) {
         Drawable var1 = this.requestOptions.getPlaceholderDrawable();
         this.placeholderDrawable = var1;
         if (var1 == null && this.requestOptions.getPlaceholderId() > 0) {
            this.placeholderDrawable = this.loadDrawable(this.requestOptions.getPlaceholderId());
         }
      }

      return this.placeholderDrawable;
   }

   private boolean isFirstReadyResource() {
      RequestCoordinator var2 = this.requestCoordinator;
      boolean var1;
      if (var2 != null && var2.getRoot().isAnyResourceSet()) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   private Drawable loadDrawable(int var1) {
      Theme var2;
      if (this.requestOptions.getTheme() != null) {
         var2 = this.requestOptions.getTheme();
      } else {
         var2 = this.context.getTheme();
      }

      return DrawableDecoderCompat.getDrawable(this.glideContext, var1, var2);
   }

   private void logV(String var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append(var1);
      var2.append(" this: ");
      var2.append(this.tag);
      Log.v("Request", var2.toString());
   }

   private static int maybeApplySizeMultiplier(int var0, float var1) {
      if (var0 != Integer.MIN_VALUE) {
         var0 = Math.round(var1 * (float)var0);
      }

      return var0;
   }

   private void notifyLoadFailed() {
      RequestCoordinator var1 = this.requestCoordinator;
      if (var1 != null) {
         var1.onRequestFailed(this);
      }
   }

   private void notifyLoadSuccess() {
      RequestCoordinator var1 = this.requestCoordinator;
      if (var1 != null) {
         var1.onRequestSuccess(this);
      }
   }

   public static <R> SingleRequest<R> obtain(
      Context var0,
      GlideContext var1,
      Object var2,
      Object var3,
      Class<R> var4,
      BaseRequestOptions<?> var5,
      int var6,
      int var7,
      Priority var8,
      Target<R> var9,
      RequestListener<R> var10,
      List<RequestListener<R>> var11,
      RequestCoordinator var12,
      Engine var13,
      TransitionFactory<? super R> var14,
      Executor var15
   ) {
      return new SingleRequest<>(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13, var14, var15);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void onLoadFailed(GlideException var1, int var2) {
      this.stateVerifier.throwIfRecycled();
      Object var5 = this.requestLock;
      synchronized (var5){} // $VF: monitorenter 

      Throwable var10000;
      label1153: {
         int var3;
         try {
            var1.setOrigin(this.requestOrigin);
            var3 = this.glideContext.getLogLevel();
         } catch (Throwable var216) {
            var10000 = var216;
            boolean var10001 = false;
            break label1153;
         }

         if (var3 <= var2) {
            try {
               StringBuilder var6 = new StringBuilder();
               var6.append("Load failed for ");
               var6.append(this.model);
               var6.append(" with size [");
               var6.append(this.width);
               var6.append("x");
               var6.append(this.height);
               var6.append("]");
               Log.w("Glide", var6.toString(), var1);
            } catch (Throwable var215) {
               var10000 = var215;
               boolean var226 = false;
               break label1153;
            }

            if (var3 <= 4) {
               try {
                  var1.logRootCauses("Glide");
               } catch (Throwable var214) {
                  var10000 = var214;
                  boolean var227 = false;
                  break label1153;
               }
            }
         }

         try {
            this.loadStatus = null;
            this.status = SingleRequest.Status.FAILED;
         } catch (Throwable var213) {
            var10000 = var213;
            boolean var228 = false;
            break label1153;
         }

         boolean var4 = true;

         try {
            this.isCallingCallbacks = true;
         } catch (Throwable var212) {
            var10000 = var212;
            boolean var229 = false;
            break label1153;
         }

         label1154: {
            label1155: {
               List var222;
               try {
                  var222 = this.requestListeners;
               } catch (Throwable var211) {
                  var10000 = var211;
                  boolean var230 = false;
                  break label1155;
               }

               boolean var221;
               if (var222 != null) {
                  try {
                     var223 = var222.iterator();
                  } catch (Throwable var209) {
                     var10000 = var209;
                     boolean var231 = false;
                     break label1155;
                  }

                  boolean var219 = false;

                  while (true) {
                     var221 = var219;

                     try {
                        if (!var223.hasNext()) {
                           break;
                        }

                        var219 |= ((RequestListener)var223.next()).onLoadFailed(var1, this.model, this.target, this.isFirstReadyResource());
                     } catch (Throwable var210) {
                        var10000 = var210;
                        boolean var232 = false;
                        break label1155;
                     }
                  }
               } else {
                  var221 = false;
               }

               try {
                  var224 = this.targetListener;
               } catch (Throwable var208) {
                  var10000 = var208;
                  boolean var233 = false;
                  break label1155;
               }

               label1111: {
                  label1110: {
                     if (var224 != null) {
                        try {
                           if (var224.onLoadFailed(var1, this.model, this.target, this.isFirstReadyResource())) {
                              break label1110;
                           }
                        } catch (Throwable var207) {
                           var10000 = var207;
                           boolean var234 = false;
                           break label1155;
                        }
                     }

                     var220 = false;
                     break label1111;
                  }

                  var220 = var4;
               }

               if (var221 | var220) {
                  break label1154;
               }

               label1102:
               try {
                  this.setErrorPlaceholder();
                  break label1154;
               } catch (Throwable var206) {
                  var10000 = var206;
                  boolean var235 = false;
                  break label1102;
               }
            }

            Throwable var217 = var10000;

            try {
               this.isCallingCallbacks = false;
               throw var217;
            } catch (Throwable var204) {
               var10000 = var204;
               boolean var236 = false;
               break label1153;
            }
         }

         label1097:
         try {
            this.isCallingCallbacks = false;
            this.notifyLoadFailed();
            // $VF: monitorexit
            return;
         } catch (Throwable var205) {
            var10000 = var205;
            boolean var237 = false;
            break label1097;
         }
      }

      while (true) {
         Throwable var218 = var10000;

         try {
            // $VF: monitorexit
            throw var218;
         } catch (Throwable var203) {
            var10000 = var203;
            boolean var238 = false;
            continue;
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void onResourceReady(Resource<R> var1, R var2, DataSource var3, boolean var4) {
      var4 = this.isFirstReadyResource();
      this.status = SingleRequest.Status.COMPLETE;
      this.resource = var1;
      if (this.glideContext.getLogLevel() <= 3) {
         StringBuilder var50 = new StringBuilder();
         var50.append("Finished loading ");
         var50.append(var2.getClass().getSimpleName());
         var50.append(" from ");
         var50.append(var3);
         var50.append(" for ");
         var50.append(this.model);
         var50.append(" with size [");
         var50.append(this.width);
         var50.append("x");
         var50.append(this.height);
         var50.append("] in ");
         var50.append(LogTime.getElapsedMillis(this.startTime));
         var50.append(" ms");
         Log.d("Glide", var50.toString());
      }

      boolean var7 = true;
      this.isCallingCallbacks = true;

      label328: {
         Throwable var10000;
         label334: {
            try {
               var51 = this.requestListeners;
            } catch (Throwable var49) {
               var10000 = var49;
               boolean var10001 = false;
               break label334;
            }

            boolean var6;
            if (var51 != null) {
               try {
                  var52 = var51.iterator();
               } catch (Throwable var47) {
                  var10000 = var47;
                  boolean var58 = false;
                  break label334;
               }

               boolean var5 = false;

               while (true) {
                  var6 = var5;

                  try {
                     if (!var52.hasNext()) {
                        break;
                     }

                     var5 |= ((RequestListener)var52.next()).onResourceReady(var2, this.model, this.target, var3, var4);
                  } catch (Throwable var48) {
                     var10000 = var48;
                     boolean var59 = false;
                     break label334;
                  }
               }
            } else {
               var6 = false;
            }

            try {
               var53 = this.targetListener;
            } catch (Throwable var46) {
               var10000 = var46;
               boolean var60 = false;
               break label334;
            }

            boolean var57;
            label308: {
               label307: {
                  if (var53 != null) {
                     try {
                        if (var53.onResourceReady(var2, this.model, this.target, var3, var4)) {
                           break label307;
                        }
                     } catch (Throwable var45) {
                        var10000 = var45;
                        boolean var61 = false;
                        break label334;
                     }
                  }

                  var57 = false;
                  break label308;
               }

               var57 = var7;
            }

            if (var57 | var6) {
               break label328;
            }

            label299:
            try {
               Transition var55 = this.animationFactory.build(var3, var4);
               this.target.onResourceReady((R)var2, var55);
               break label328;
            } catch (Throwable var44) {
               var10000 = var44;
               boolean var62 = false;
               break label299;
            }
         }

         Throwable var54 = var10000;
         this.isCallingCallbacks = false;
         throw var54;
      }

      this.isCallingCallbacks = false;
      this.notifyLoadSuccess();
   }

   private void setErrorPlaceholder() {
      if (this.canNotifyStatusChanged()) {
         Drawable var2 = null;
         if (this.model == null) {
            var2 = this.getFallbackDrawable();
         }

         Drawable var1 = var2;
         if (var2 == null) {
            var1 = this.getErrorDrawable();
         }

         var2 = var1;
         if (var1 == null) {
            var2 = this.getPlaceholderDrawable();
         }

         this.target.onLoadFailed(var2);
      }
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
      label1015: {
         label1017: {
            try {
               this.assertNotCallingCallbacks();
               this.stateVerifier.throwIfRecycled();
               this.startTime = LogTime.getLogTime();
               if (this.model == null) {
                  if (Util.isValidDimensions(this.overrideWidth, this.overrideHeight)) {
                     this.width = this.overrideWidth;
                     this.height = this.overrideHeight;
                  }
                  break label1017;
               }
            } catch (Throwable var159) {
               var10000 = var159;
               boolean var10001 = false;
               break label1015;
            }

            label1002: {
               try {
                  if (this.status != SingleRequest.Status.RUNNING) {
                     if (this.status == SingleRequest.Status.COMPLETE) {
                        this.onResourceReady(this.resource, DataSource.MEMORY_CACHE, false);
                        // $VF: monitorexit
                        return;
                     }
                     break label1002;
                  }
               } catch (Throwable var158) {
                  var10000 = var158;
                  boolean var163 = false;
                  break label1015;
               }

               try {
                  IllegalArgumentException var3 = new IllegalArgumentException("Cannot restart a running request");
                  throw var3;
               } catch (Throwable var157) {
                  var10000 = var157;
                  boolean var164 = false;
                  break label1015;
               }
            }

            label991: {
               try {
                  this.status = SingleRequest.Status.WAITING_FOR_SIZE;
                  if (Util.isValidDimensions(this.overrideWidth, this.overrideHeight)) {
                     this.onSizeReady(this.overrideWidth, this.overrideHeight);
                     break label991;
                  }
               } catch (Throwable var156) {
                  var10000 = var156;
                  boolean var165 = false;
                  break label1015;
               }

               try {
                  this.target.getSize(this);
               } catch (Throwable var155) {
                  var10000 = var155;
                  boolean var166 = false;
                  break label1015;
               }
            }

            label981: {
               try {
                  if (this.status != SingleRequest.Status.RUNNING && this.status != SingleRequest.Status.WAITING_FOR_SIZE) {
                     break label981;
                  }
               } catch (Throwable var154) {
                  var10000 = var154;
                  boolean var167 = false;
                  break label1015;
               }

               try {
                  if (this.canNotifyStatusChanged()) {
                     this.target.onLoadStarted(this.getPlaceholderDrawable());
                  }
               } catch (Throwable var153) {
                  var10000 = var153;
                  boolean var168 = false;
                  break label1015;
               }
            }

            try {
               if (IS_VERBOSE_LOGGABLE) {
                  StringBuilder var160 = new StringBuilder();
                  var160.append("finished run method in ");
                  var160.append(LogTime.getElapsedMillis(this.startTime));
                  this.logV(var160.toString());
               }
            } catch (Throwable var152) {
               var10000 = var152;
               boolean var169 = false;
               break label1015;
            }

            try {
               // $VF: monitorexit
               return;
            } catch (Throwable var151) {
               var10000 = var151;
               boolean var170 = false;
               break label1015;
            }
         }

         byte var1;
         label966: {
            label965: {
               try {
                  if (this.getFallbackDrawable() == null) {
                     break label965;
                  }
               } catch (Throwable var150) {
                  var10000 = var150;
                  boolean var171 = false;
                  break label1015;
               }

               var1 = 3;
               break label966;
            }

            var1 = 5;
         }

         label959:
         try {
            GlideException var162 = new GlideException("Received null model");
            this.onLoadFailed(var162, var1);
            // $VF: monitorexit
            return;
         } catch (Throwable var149) {
            var10000 = var149;
            boolean var172 = false;
            break label959;
         }
      }

      while (true) {
         Throwable var161 = var10000;

         try {
            // $VF: monitorexit
            throw var161;
         } catch (Throwable var148) {
            var10000 = var148;
            boolean var173 = false;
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
      label297: {
         try {
            this.assertNotCallingCallbacks();
            this.stateVerifier.throwIfRecycled();
            if (this.status == SingleRequest.Status.CLEARED) {
               // $VF: monitorexit
               return;
            }
         } catch (Throwable var44) {
            var10000 = var44;
            boolean var10001 = false;
            break label297;
         }

         Resource var1;
         try {
            this.cancel();
            var1 = this.resource;
         } catch (Throwable var43) {
            var10000 = var43;
            boolean var46 = false;
            break label297;
         }

         if (var1 != null) {
            try {
               this.resource = null;
            } catch (Throwable var42) {
               var10000 = var42;
               boolean var47 = false;
               break label297;
            }
         } else {
            var1 = null;
         }

         try {
            if (this.canNotifyCleared()) {
               this.target.onLoadCleared(this.getPlaceholderDrawable());
            }
         } catch (Throwable var41) {
            var10000 = var41;
            boolean var48 = false;
            break label297;
         }

         try {
            this.status = SingleRequest.Status.CLEARED;
            // $VF: monitorexit
         } catch (Throwable var40) {
            var10000 = var40;
            boolean var49 = false;
            break label297;
         }

         if (var1 != null) {
            this.engine.release(var1);
         }

         return;
      }

      while (true) {
         Throwable var45 = var10000;

         try {
            // $VF: monitorexit
            throw var45;
         } catch (Throwable var39) {
            var10000 = var39;
            boolean var50 = false;
            continue;
         }
      }
   }

   @Override
   public Object getLock() {
      this.stateVerifier.throwIfRecycled();
      return this.requestLock;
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
      label101: {
         boolean var1;
         label100: {
            label99: {
               try {
                  if (this.status == SingleRequest.Status.COMPLETE) {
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
   public boolean isCleared() {
      Object var3 = this.requestLock;
      synchronized (var3){} // $VF: monitorenter 

      Throwable var10000;
      label101: {
         boolean var1;
         label100: {
            label99: {
               try {
                  if (this.status == SingleRequest.Status.CLEARED) {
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
      Object var3 = this.requestLock;
      synchronized (var3){} // $VF: monitorenter 

      Throwable var10000;
      label101: {
         boolean var1;
         label100: {
            label99: {
               try {
                  if (this.status == SingleRequest.Status.COMPLETE) {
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
   public boolean isEquivalentTo(Request var1) {
      if (!(var1 instanceof SingleRequest)) {
         return false;
      } else {
         Object var13 = this.requestLock;
         synchronized (var13){} // $VF: monitorenter 

         int var2;
         int var4;
         int var5;
         Class var9;
         BaseRequestOptions var10;
         Object var11;
         Priority var12;
         label568: {
            Throwable var10000;
            label569: {
               List var14;
               try {
                  var5 = this.overrideWidth;
                  var4 = this.overrideHeight;
                  var11 = this.model;
                  var9 = this.transcodeClass;
                  var10 = this.requestOptions;
                  var12 = this.priority;
                  var14 = this.requestListeners;
               } catch (Throwable var89) {
                  var10000 = var89;
                  boolean var10001 = false;
                  break label569;
               }

               if (var14 != null) {
                  try {
                     var2 = var14.size();
                  } catch (Throwable var88) {
                     var10000 = var88;
                     boolean var97 = false;
                     break label569;
                  }
               } else {
                  var2 = 0;
               }

               label553:
               try {
                  // $VF: monitorexit
                  break label568;
               } catch (Throwable var87) {
                  var10000 = var87;
                  boolean var98 = false;
                  break label553;
               }
            }

            while (true) {
               Throwable var90 = var10000;

               try {
                  // $VF: monitorexit
                  throw var90;
               } catch (Throwable var82) {
                  var10000 = var82;
                  boolean var99 = false;
                  continue;
               }
            }
         }

         SingleRequest var17 = (SingleRequest)var1;
         Object var91 = var17.requestLock;
         synchronized (var91){} // $VF: monitorenter 

         int var3;
         int var6;
         int var7;
         Class var15;
         Object var16;
         Priority var94;
         label570: {
            Throwable var96;
            label571: {
               try {
                  var6 = var17.overrideWidth;
                  var7 = var17.overrideHeight;
                  var16 = var17.model;
                  var15 = var17.transcodeClass;
                  var13 = var17.requestOptions;
                  var94 = var17.priority;
                  var95 = var17.requestListeners;
               } catch (Throwable var86) {
                  var96 = var86;
                  boolean var100 = false;
                  break label571;
               }

               if (var95 != null) {
                  try {
                     var3 = var95.size();
                  } catch (Throwable var85) {
                     var96 = var85;
                     boolean var101 = false;
                     break label571;
                  }
               } else {
                  var3 = 0;
               }

               label539:
               try {
                  // $VF: monitorexit
                  break label570;
               } catch (Throwable var84) {
                  var96 = var84;
                  boolean var102 = false;
                  break label539;
               }
            }

            while (true) {
               Throwable var92 = var96;

               try {
                  // $VF: monitorexit
                  throw var92;
               } catch (Throwable var83) {
                  var96 = var83;
                  boolean var103 = false;
                  continue;
               }
            }
         }

         boolean var8;
         if (var5 == var6
            && var4 == var7
            && Util.bothModelsNullEquivalentOrEquals(var11, var16)
            && var9.equals(var15)
            && var10.equals(var13)
            && var12 == var94
            && var2 == var3) {
            var8 = true;
         } else {
            var8 = false;
         }

         return var8;
      }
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
                  if (this.status != SingleRequest.Status.RUNNING && this.status != SingleRequest.Status.WAITING_FOR_SIZE) {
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

   @Override
   public void onLoadFailed(GlideException var1) {
      this.onLoadFailed(var1, 5);
   }

   @Override
   public void onResourceReady(Resource<?> param1, DataSource param2, boolean param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 0
      // 001: getfield com/bumptech/glide/request/SingleRequest.stateVerifier Lcom/bumptech/glide/util/pool/StateVerifier;
      // 004: invokevirtual com/bumptech/glide/util/pool/StateVerifier.throwIfRecycled ()V
      // 007: aconst_null
      // 008: astore 7
      // 00a: aconst_null
      // 00b: astore 6
      // 00d: aload 7
      // 00f: astore 5
      // 011: aload 0
      // 012: getfield com/bumptech/glide/request/SingleRequest.requestLock Ljava/lang/Object;
      // 015: astore 8
      // 017: aload 7
      // 019: astore 5
      // 01b: aload 8
      // 01d: monitorenter
      // 01e: aload 6
      // 020: astore 5
      // 022: aload 0
      // 023: aconst_null
      // 024: putfield com/bumptech/glide/request/SingleRequest.loadStatus Lcom/bumptech/glide/load/engine/Engine$LoadStatus;
      // 027: aload 1
      // 028: ifnonnull 085
      // 02b: aload 6
      // 02d: astore 5
      // 02f: new com/bumptech/glide/load/engine/GlideException
      // 032: astore 2
      // 033: aload 6
      // 035: astore 5
      // 037: new java/lang/StringBuilder
      // 03a: astore 1
      // 03b: aload 6
      // 03d: astore 5
      // 03f: aload 1
      // 040: invokespecial java/lang/StringBuilder.<init> ()V
      // 043: aload 6
      // 045: astore 5
      // 047: aload 1
      // 048: ldc_w "Expected to receive a Resource<R> with an object of "
      // 04b: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 04e: pop
      // 04f: aload 6
      // 051: astore 5
      // 053: aload 1
      // 054: aload 0
      // 055: getfield com/bumptech/glide/request/SingleRequest.transcodeClass Ljava/lang/Class;
      // 058: invokevirtual java/lang/StringBuilder.append (Ljava/lang/Object;)Ljava/lang/StringBuilder;
      // 05b: pop
      // 05c: aload 6
      // 05e: astore 5
      // 060: aload 1
      // 061: ldc_w " inside, but instead got null."
      // 064: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 067: pop
      // 068: aload 6
      // 06a: astore 5
      // 06c: aload 2
      // 06d: aload 1
      // 06e: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 071: invokespecial com/bumptech/glide/load/engine/GlideException.<init> (Ljava/lang/String;)V
      // 074: aload 6
      // 076: astore 5
      // 078: aload 0
      // 079: aload 2
      // 07a: invokevirtual com/bumptech/glide/request/SingleRequest.onLoadFailed (Lcom/bumptech/glide/load/engine/GlideException;)V
      // 07d: aload 6
      // 07f: astore 5
      // 081: aload 8
      // 083: monitorexit
      // 084: return
      // 085: aload 6
      // 087: astore 5
      // 089: aload 1
      // 08a: invokeinterface com/bumptech/glide/load/engine/Resource.get ()Ljava/lang/Object; 1
      // 08f: astore 7
      // 091: aload 7
      // 093: ifnull 0ec
      // 096: aload 6
      // 098: astore 5
      // 09a: aload 0
      // 09b: getfield com/bumptech/glide/request/SingleRequest.transcodeClass Ljava/lang/Class;
      // 09e: aload 7
      // 0a0: invokevirtual java/lang/Object.getClass ()Ljava/lang/Class;
      // 0a3: invokevirtual java/lang/Class.isAssignableFrom (Ljava/lang/Class;)Z
      // 0a6: ifne 0ac
      // 0a9: goto 0ec
      // 0ac: aload 6
      // 0ae: astore 5
      // 0b0: aload 0
      // 0b1: invokespecial com/bumptech/glide/request/SingleRequest.canSetResource ()Z
      // 0b4: istore 4
      // 0b6: iload 4
      // 0b8: ifne 0d7
      // 0bb: aload 0
      // 0bc: aconst_null
      // 0bd: putfield com/bumptech/glide/request/SingleRequest.resource Lcom/bumptech/glide/load/engine/Resource;
      // 0c0: aload 0
      // 0c1: getstatic com/bumptech/glide/request/SingleRequest$Status.COMPLETE Lcom/bumptech/glide/request/SingleRequest$Status;
      // 0c4: putfield com/bumptech/glide/request/SingleRequest.status Lcom/bumptech/glide/request/SingleRequest$Status;
      // 0c7: aload 8
      // 0c9: monitorexit
      // 0ca: aload 1
      // 0cb: ifnull 0d6
      // 0ce: aload 0
      // 0cf: getfield com/bumptech/glide/request/SingleRequest.engine Lcom/bumptech/glide/load/engine/Engine;
      // 0d2: aload 1
      // 0d3: invokevirtual com/bumptech/glide/load/engine/Engine.release (Lcom/bumptech/glide/load/engine/Resource;)V
      // 0d6: return
      // 0d7: aload 6
      // 0d9: astore 5
      // 0db: aload 0
      // 0dc: aload 1
      // 0dd: aload 7
      // 0df: aload 2
      // 0e0: iload 3
      // 0e1: invokespecial com/bumptech/glide/request/SingleRequest.onResourceReady (Lcom/bumptech/glide/load/engine/Resource;Ljava/lang/Object;Lcom/bumptech/glide/load/DataSource;Z)V
      // 0e4: aload 6
      // 0e6: astore 5
      // 0e8: aload 8
      // 0ea: monitorexit
      // 0eb: return
      // 0ec: aload 0
      // 0ed: aconst_null
      // 0ee: putfield com/bumptech/glide/request/SingleRequest.resource Lcom/bumptech/glide/load/engine/Resource;
      // 0f1: new com/bumptech/glide/load/engine/GlideException
      // 0f4: astore 5
      // 0f6: new java/lang/StringBuilder
      // 0f9: astore 6
      // 0fb: aload 6
      // 0fd: invokespecial java/lang/StringBuilder.<init> ()V
      // 100: aload 6
      // 102: ldc_w "Expected to receive an object of "
      // 105: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 108: pop
      // 109: aload 6
      // 10b: aload 0
      // 10c: getfield com/bumptech/glide/request/SingleRequest.transcodeClass Ljava/lang/Class;
      // 10f: invokevirtual java/lang/StringBuilder.append (Ljava/lang/Object;)Ljava/lang/StringBuilder;
      // 112: pop
      // 113: aload 6
      // 115: ldc_w " but instead got "
      // 118: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 11b: pop
      // 11c: aload 7
      // 11e: ifnull 12a
      // 121: aload 7
      // 123: invokevirtual java/lang/Object.getClass ()Ljava/lang/Class;
      // 126: astore 2
      // 127: goto 12e
      // 12a: ldc_w ""
      // 12d: astore 2
      // 12e: aload 6
      // 130: aload 2
      // 131: invokevirtual java/lang/StringBuilder.append (Ljava/lang/Object;)Ljava/lang/StringBuilder;
      // 134: pop
      // 135: aload 6
      // 137: ldc_w "{"
      // 13a: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 13d: pop
      // 13e: aload 6
      // 140: aload 7
      // 142: invokevirtual java/lang/StringBuilder.append (Ljava/lang/Object;)Ljava/lang/StringBuilder;
      // 145: pop
      // 146: aload 6
      // 148: ldc_w "} inside Resource{"
      // 14b: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 14e: pop
      // 14f: aload 6
      // 151: aload 1
      // 152: invokevirtual java/lang/StringBuilder.append (Ljava/lang/Object;)Ljava/lang/StringBuilder;
      // 155: pop
      // 156: aload 6
      // 158: ldc_w "}."
      // 15b: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 15e: pop
      // 15f: aload 7
      // 161: ifnull 16b
      // 164: ldc_w ""
      // 167: astore 2
      // 168: goto 16f
      // 16b: ldc_w " To indicate failure return a null Resource object, rather than a Resource object containing null data."
      // 16e: astore 2
      // 16f: aload 6
      // 171: aload 2
      // 172: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 175: pop
      // 176: aload 5
      // 178: aload 6
      // 17a: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 17d: invokespecial com/bumptech/glide/load/engine/GlideException.<init> (Ljava/lang/String;)V
      // 180: aload 0
      // 181: aload 5
      // 183: invokevirtual com/bumptech/glide/request/SingleRequest.onLoadFailed (Lcom/bumptech/glide/load/engine/GlideException;)V
      // 186: aload 8
      // 188: monitorexit
      // 189: aload 1
      // 18a: ifnull 195
      // 18d: aload 0
      // 18e: getfield com/bumptech/glide/request/SingleRequest.engine Lcom/bumptech/glide/load/engine/Engine;
      // 191: aload 1
      // 192: invokevirtual com/bumptech/glide/load/engine/Engine.release (Lcom/bumptech/glide/load/engine/Resource;)V
      // 195: return
      // 196: astore 2
      // 197: goto 19e
      // 19a: astore 2
      // 19b: aload 5
      // 19d: astore 1
      // 19e: aload 1
      // 19f: astore 5
      // 1a1: aload 8
      // 1a3: monitorexit
      // 1a4: aload 1
      // 1a5: astore 5
      // 1a7: aload 2
      // 1a8: athrow
      // 1a9: astore 1
      // 1aa: aload 5
      // 1ac: ifnull 1b8
      // 1af: aload 0
      // 1b0: getfield com/bumptech/glide/request/SingleRequest.engine Lcom/bumptech/glide/load/engine/Engine;
      // 1b3: aload 5
      // 1b5: invokevirtual com/bumptech/glide/load/engine/Engine.release (Lcom/bumptech/glide/load/engine/Resource;)V
      // 1b8: aload 1
      // 1b9: athrow
   }

   @Override
   public void onSizeReady(int param1, int param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 0
      // 001: getfield com/bumptech/glide/request/SingleRequest.stateVerifier Lcom/bumptech/glide/util/pool/StateVerifier;
      // 004: invokevirtual com/bumptech/glide/util/pool/StateVerifier.throwIfRecycled ()V
      // 007: aload 0
      // 008: getfield com/bumptech/glide/request/SingleRequest.requestLock Ljava/lang/Object;
      // 00b: astore 11
      // 00d: aload 11
      // 00f: monitorenter
      // 010: getstatic com/bumptech/glide/request/SingleRequest.IS_VERBOSE_LOGGABLE Z
      // 013: istore 4
      // 015: iload 4
      // 017: ifeq 043
      // 01a: new java/lang/StringBuilder
      // 01d: astore 12
      // 01f: aload 12
      // 021: invokespecial java/lang/StringBuilder.<init> ()V
      // 024: aload 12
      // 026: ldc_w "Got onSizeReady in "
      // 029: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 02c: pop
      // 02d: aload 12
      // 02f: aload 0
      // 030: getfield com/bumptech/glide/request/SingleRequest.startTime J
      // 033: invokestatic com/bumptech/glide/util/LogTime.getElapsedMillis (J)D
      // 036: invokevirtual java/lang/StringBuilder.append (D)Ljava/lang/StringBuilder;
      // 039: pop
      // 03a: aload 0
      // 03b: aload 12
      // 03d: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 040: invokespecial com/bumptech/glide/request/SingleRequest.logV (Ljava/lang/String;)V
      // 043: aload 0
      // 044: getfield com/bumptech/glide/request/SingleRequest.status Lcom/bumptech/glide/request/SingleRequest$Status;
      // 047: getstatic com/bumptech/glide/request/SingleRequest$Status.WAITING_FOR_SIZE Lcom/bumptech/glide/request/SingleRequest$Status;
      // 04a: if_acmpeq 051
      // 04d: aload 11
      // 04f: monitorexit
      // 050: return
      // 051: aload 0
      // 052: getstatic com/bumptech/glide/request/SingleRequest$Status.RUNNING Lcom/bumptech/glide/request/SingleRequest$Status;
      // 055: putfield com/bumptech/glide/request/SingleRequest.status Lcom/bumptech/glide/request/SingleRequest$Status;
      // 058: aload 0
      // 059: getfield com/bumptech/glide/request/SingleRequest.requestOptions Lcom/bumptech/glide/request/BaseRequestOptions;
      // 05c: invokevirtual com/bumptech/glide/request/BaseRequestOptions.getSizeMultiplier ()F
      // 05f: fstore 3
      // 060: aload 0
      // 061: iload 1
      // 062: fload 3
      // 063: invokestatic com/bumptech/glide/request/SingleRequest.maybeApplySizeMultiplier (IF)I
      // 066: putfield com/bumptech/glide/request/SingleRequest.width I
      // 069: aload 0
      // 06a: iload 2
      // 06b: fload 3
      // 06c: invokestatic com/bumptech/glide/request/SingleRequest.maybeApplySizeMultiplier (IF)I
      // 06f: putfield com/bumptech/glide/request/SingleRequest.height I
      // 072: iload 4
      // 074: ifeq 0a0
      // 077: new java/lang/StringBuilder
      // 07a: astore 12
      // 07c: aload 12
      // 07e: invokespecial java/lang/StringBuilder.<init> ()V
      // 081: aload 12
      // 083: ldc_w "finished setup for calling load in "
      // 086: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 089: pop
      // 08a: aload 12
      // 08c: aload 0
      // 08d: getfield com/bumptech/glide/request/SingleRequest.startTime J
      // 090: invokestatic com/bumptech/glide/util/LogTime.getElapsedMillis (J)D
      // 093: invokevirtual java/lang/StringBuilder.append (D)Ljava/lang/StringBuilder;
      // 096: pop
      // 097: aload 0
      // 098: aload 12
      // 09a: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 09d: invokespecial com/bumptech/glide/request/SingleRequest.logV (Ljava/lang/String;)V
      // 0a0: aload 0
      // 0a1: getfield com/bumptech/glide/request/SingleRequest.engine Lcom/bumptech/glide/load/engine/Engine;
      // 0a4: astore 19
      // 0a6: aload 0
      // 0a7: getfield com/bumptech/glide/request/SingleRequest.glideContext Lcom/bumptech/glide/GlideContext;
      // 0aa: astore 20
      // 0ac: aload 0
      // 0ad: getfield com/bumptech/glide/request/SingleRequest.model Ljava/lang/Object;
      // 0b0: astore 15
      // 0b2: aload 0
      // 0b3: getfield com/bumptech/glide/request/SingleRequest.requestOptions Lcom/bumptech/glide/request/BaseRequestOptions;
      // 0b6: invokevirtual com/bumptech/glide/request/BaseRequestOptions.getSignature ()Lcom/bumptech/glide/load/Key;
      // 0b9: astore 16
      // 0bb: aload 0
      // 0bc: getfield com/bumptech/glide/request/SingleRequest.width I
      // 0bf: istore 1
      // 0c0: aload 0
      // 0c1: getfield com/bumptech/glide/request/SingleRequest.height I
      // 0c4: istore 2
      // 0c5: aload 0
      // 0c6: getfield com/bumptech/glide/request/SingleRequest.requestOptions Lcom/bumptech/glide/request/BaseRequestOptions;
      // 0c9: invokevirtual com/bumptech/glide/request/BaseRequestOptions.getResourceClass ()Ljava/lang/Class;
      // 0cc: astore 12
      // 0ce: aload 0
      // 0cf: getfield com/bumptech/glide/request/SingleRequest.transcodeClass Ljava/lang/Class;
      // 0d2: astore 18
      // 0d4: aload 0
      // 0d5: getfield com/bumptech/glide/request/SingleRequest.priority Lcom/bumptech/glide/Priority;
      // 0d8: astore 14
      // 0da: aload 0
      // 0db: getfield com/bumptech/glide/request/SingleRequest.requestOptions Lcom/bumptech/glide/request/BaseRequestOptions;
      // 0de: invokevirtual com/bumptech/glide/request/BaseRequestOptions.getDiskCacheStrategy ()Lcom/bumptech/glide/load/engine/DiskCacheStrategy;
      // 0e1: astore 21
      // 0e3: aload 0
      // 0e4: getfield com/bumptech/glide/request/SingleRequest.requestOptions Lcom/bumptech/glide/request/BaseRequestOptions;
      // 0e7: invokevirtual com/bumptech/glide/request/BaseRequestOptions.getTransformations ()Ljava/util/Map;
      // 0ea: astore 13
      // 0ec: aload 0
      // 0ed: getfield com/bumptech/glide/request/SingleRequest.requestOptions Lcom/bumptech/glide/request/BaseRequestOptions;
      // 0f0: invokevirtual com/bumptech/glide/request/BaseRequestOptions.isTransformationRequired ()Z
      // 0f3: istore 10
      // 0f5: aload 0
      // 0f6: getfield com/bumptech/glide/request/SingleRequest.requestOptions Lcom/bumptech/glide/request/BaseRequestOptions;
      // 0f9: invokevirtual com/bumptech/glide/request/BaseRequestOptions.isScaleOnlyOrNoTransform ()Z
      // 0fc: istore 9
      // 0fe: aload 0
      // 0ff: getfield com/bumptech/glide/request/SingleRequest.requestOptions Lcom/bumptech/glide/request/BaseRequestOptions;
      // 102: invokevirtual com/bumptech/glide/request/BaseRequestOptions.getOptions ()Lcom/bumptech/glide/load/Options;
      // 105: astore 17
      // 107: aload 0
      // 108: getfield com/bumptech/glide/request/SingleRequest.requestOptions Lcom/bumptech/glide/request/BaseRequestOptions;
      // 10b: invokevirtual com/bumptech/glide/request/BaseRequestOptions.isMemoryCacheable ()Z
      // 10e: istore 5
      // 110: aload 0
      // 111: getfield com/bumptech/glide/request/SingleRequest.requestOptions Lcom/bumptech/glide/request/BaseRequestOptions;
      // 114: invokevirtual com/bumptech/glide/request/BaseRequestOptions.getUseUnlimitedSourceGeneratorsPool ()Z
      // 117: istore 8
      // 119: aload 0
      // 11a: getfield com/bumptech/glide/request/SingleRequest.requestOptions Lcom/bumptech/glide/request/BaseRequestOptions;
      // 11d: invokevirtual com/bumptech/glide/request/BaseRequestOptions.getUseAnimationPool ()Z
      // 120: istore 7
      // 122: aload 0
      // 123: getfield com/bumptech/glide/request/SingleRequest.requestOptions Lcom/bumptech/glide/request/BaseRequestOptions;
      // 126: invokevirtual com/bumptech/glide/request/BaseRequestOptions.getOnlyRetrieveFromCache ()Z
      // 129: istore 6
      // 12b: aload 0
      // 12c: getfield com/bumptech/glide/request/SingleRequest.callbackExecutor Ljava/util/concurrent/Executor;
      // 12f: astore 22
      // 131: aload 19
      // 133: aload 20
      // 135: aload 15
      // 137: aload 16
      // 139: iload 1
      // 13a: iload 2
      // 13b: aload 12
      // 13d: aload 18
      // 13f: aload 14
      // 141: aload 21
      // 143: aload 13
      // 145: iload 10
      // 147: iload 9
      // 149: aload 17
      // 14b: iload 5
      // 14d: iload 8
      // 14f: iload 7
      // 151: iload 6
      // 153: aload 0
      // 154: aload 22
      // 156: invokevirtual com/bumptech/glide/load/engine/Engine.load (Lcom/bumptech/glide/GlideContext;Ljava/lang/Object;Lcom/bumptech/glide/load/Key;IILjava/lang/Class;Ljava/lang/Class;Lcom/bumptech/glide/Priority;Lcom/bumptech/glide/load/engine/DiskCacheStrategy;Ljava/util/Map;ZZLcom/bumptech/glide/load/Options;ZZZZLcom/bumptech/glide/request/ResourceCallback;Ljava/util/concurrent/Executor;)Lcom/bumptech/glide/load/engine/Engine$LoadStatus;
      // 159: astore 12
      // 15b: aload 11
      // 15d: astore 13
      // 15f: aload 0
      // 160: aload 12
      // 162: putfield com/bumptech/glide/request/SingleRequest.loadStatus Lcom/bumptech/glide/load/engine/Engine$LoadStatus;
      // 165: aload 11
      // 167: astore 13
      // 169: aload 0
      // 16a: getfield com/bumptech/glide/request/SingleRequest.status Lcom/bumptech/glide/request/SingleRequest$Status;
      // 16d: getstatic com/bumptech/glide/request/SingleRequest$Status.RUNNING Lcom/bumptech/glide/request/SingleRequest$Status;
      // 170: if_acmpeq 17c
      // 173: aload 11
      // 175: astore 13
      // 177: aload 0
      // 178: aconst_null
      // 179: putfield com/bumptech/glide/request/SingleRequest.loadStatus Lcom/bumptech/glide/load/engine/Engine$LoadStatus;
      // 17c: iload 4
      // 17e: ifeq 1be
      // 181: aload 11
      // 183: astore 13
      // 185: new java/lang/StringBuilder
      // 188: astore 12
      // 18a: aload 11
      // 18c: astore 13
      // 18e: aload 12
      // 190: invokespecial java/lang/StringBuilder.<init> ()V
      // 193: aload 11
      // 195: astore 13
      // 197: aload 12
      // 199: ldc_w "finished onSizeReady in "
      // 19c: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 19f: pop
      // 1a0: aload 11
      // 1a2: astore 13
      // 1a4: aload 12
      // 1a6: aload 0
      // 1a7: getfield com/bumptech/glide/request/SingleRequest.startTime J
      // 1aa: invokestatic com/bumptech/glide/util/LogTime.getElapsedMillis (J)D
      // 1ad: invokevirtual java/lang/StringBuilder.append (D)Ljava/lang/StringBuilder;
      // 1b0: pop
      // 1b1: aload 11
      // 1b3: astore 13
      // 1b5: aload 0
      // 1b6: aload 12
      // 1b8: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 1bb: invokespecial com/bumptech/glide/request/SingleRequest.logV (Ljava/lang/String;)V
      // 1be: aload 11
      // 1c0: astore 13
      // 1c2: aload 11
      // 1c4: monitorexit
      // 1c5: return
      // 1c6: astore 12
      // 1c8: goto 1cd
      // 1cb: astore 12
      // 1cd: aload 11
      // 1cf: astore 13
      // 1d1: aload 11
      // 1d3: monitorexit
      // 1d4: aload 12
      // 1d6: athrow
      // 1d7: astore 12
      // 1d9: aload 13
      // 1db: astore 11
      // 1dd: goto 1cd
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
      label96: {
         try {
            if (this.isRunning()) {
               this.clear();
            }

            // $VF: monitorexit
         } catch (Throwable var14) {
            var10000 = var14;
            boolean var10001 = false;
            break label96;
         }

         label93:
         try {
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

   private static enum Status {
      CLEARED,
      COMPLETE,
      FAILED,
      PENDING,
      RUNNING,
      WAITING_FOR_SIZE;
      private static final SingleRequest.Status[] $VALUES;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         SingleRequest.Status var1 = new SingleRequest.Status();
         PENDING = var1;
         SingleRequest.Status var5 = new SingleRequest.Status();
         RUNNING = var5;
         SingleRequest.Status var2 = new SingleRequest.Status();
         WAITING_FOR_SIZE = var2;
         SingleRequest.Status var0 = new SingleRequest.Status();
         COMPLETE = var0;
         SingleRequest.Status var4 = new SingleRequest.Status();
         FAILED = var4;
         SingleRequest.Status var3 = new SingleRequest.Status();
         CLEARED = var3;
         $VALUES = new SingleRequest.Status[]{var1, var5, var2, var0, var4, var3};
      }
   }
}
