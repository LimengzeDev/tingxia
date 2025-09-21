package com.drake.net

import com.drake.net.convert.NetConverter
import com.drake.net.exception.ConvertException
import com.drake.net.exception.NetException
import com.drake.net.interceptor.RequestInterceptor
import com.drake.net.internal.NetDeferred
import com.drake.net.request.BodyRequest
import com.drake.net.request.Method
import com.drake.net.request.RequestBuilderKt
import com.drake.net.request.RequestExtensionKt
import com.drake.net.request.UrlRequest
import java.util.concurrent.CancellationException
import kotlin.coroutines.Continuation
import kotlin.coroutines.CoroutineContext
import kotlin.coroutines.CoroutineContext.Key
import kotlin.coroutines.intrinsics.IntrinsicsKt
import kotlin.jvm.functions.Function1
import kotlin.jvm.functions.Function2
import kotlin.jvm.internal.Intrinsics
import kotlin.reflect.TypesJVMKt
import kotlinx.coroutines.BuildersKt
import kotlinx.coroutines.CoroutineExceptionHandler
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Deferred
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.JobKt
import kotlinx.coroutines.SupervisorKt
import okhttp3.Response
import okhttp3.Request.Builder

@JvmSynthetic
public inline fun <reified M> CoroutineScope.Delete(path: String, tag: Any?, noinline block: ((BodyRequest) -> Unit)?): Deferred<M> {
   var var4: CoroutineContext = Dispatchers.getIO().plus(SupervisorKt.SupervisorJob$default(null, 1, null) as CoroutineContext);
   Intrinsics.needClassReification();
   return new NetDeferred(
      BuildersKt.async$default(
         var0,
         var4,
         null,
         (
            new Function2<CoroutineScope, Continuation<? super M>, Object>(var1, var2, var3, null) {
               final Function1<BodyRequest, Unit> $block;
               final java.lang.String $path;
               final Object $tag;
               private Object L$0;
               int label;

               {
                  super(2, var4);
                  this.$path = var1;
                  this.$tag = var2;
                  this.$block = var3;
               }

               public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
                  var var3: Function2 = new <anonymous constructor>(this.$path, this.$tag, this.$block, var2);
                  var3.L$0 = var1;
                  return var3 as Continuation<Unit>;
               }

               public final Object invoke(CoroutineScope var1, Continuation<? super M> var2) {
                  return (this.create(var1, var2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
               }

               // $VF: Could not inline inconsistent finally blocks
               // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
               public final Object invokeSuspend(Object var1) {
                  IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  if (this.label == 0) {
                     ResultKt.throwOnFailure(var1);
                     var var4: CoroutineScope = this.L$0 as CoroutineScope;
                     JobKt.ensureActive((this.L$0 as CoroutineScope).getCoroutineContext());
                     var var2: BodyRequest = new BodyRequest();
                     var var3: Any = this.$tag;
                     var1 = this.$block;
                     var var5: BodyRequest = var2;
                     var2.setPath(this.$path);
                     var5.setMethod(Method.DELETE);
                     var5.setGroup(var4.getCoroutineContext().get(CoroutineExceptionHandler.Key as Key));
                     var5.tag(var3);
                     if (var1 != null) {
                        var1.invoke(var5);
                     }

                     var1 = var2;
                     var var16: RequestInterceptor = NetConfig.INSTANCE.getRequestInterceptor();
                     if (var16 != null) {
                        var16.interceptor(var1);
                     }

                     var var17: Builder = var1.getOkHttpRequest();
                     Intrinsics.reifiedOperationMarker(6, "M");
                     RequestBuilderKt.setKType(var17, null);
                     var1 = var1.getOkHttpClient().newCall(var1.buildRequest()).execute();

                     try {
                        try {
                           var var19: NetConverter = RequestExtensionKt.converter(var1.request());
                           Intrinsics.reifiedOperationMarker(6, "M");
                           var2 = var19.onConvert(TypesJVMKt.getJavaType(null), (Response)var1);
                           Intrinsics.reifiedOperationMarker(1, "M");
                           return var2;
                        } catch (CancellationException var7) {
                           var1 = var7;
                        } catch (NetException var8) {
                           var1 = var8;
                           throw var8;
                        }
                     } catch (java.lang.Throwable var9) {
                        throw new ConvertException((Response)var1, "An unexpected error occurred in the converter", var9, null, 8, null);
                     }

                     throw var1;
                  } else {
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }
               }
            }
         ) as Function2,
         2,
         null
      )
   );
}

@JvmSynthetic
fun `Delete$default`(var0: CoroutineScope, var1: java.lang.String, var2: Any, var3: Function1, var4: Int, var5: Any): Deferred {
   if ((var4 and 2) != 0) {
      var2 = null;
   }

   if ((var4 and 4) != 0) {
      var3 = null;
   }

   var5 = Dispatchers.getIO().plus(SupervisorKt.SupervisorJob$default(null, 1, null) as CoroutineContext);
   Intrinsics.needClassReification();
   return new NetDeferred(
      BuildersKt.async$default(
         var0,
         var5,
         null,
         (
            new Function2<CoroutineScope, Continuation<? super M>, Object>(var1, var2, var3, null) {
               final Function1<BodyRequest, Unit> $block;
               final java.lang.String $path;
               final Object $tag;
               private Object L$0;
               int label;

               {
                  super(2, var4);
                  this.$path = var1;
                  this.$tag = var2;
                  this.$block = var3;
               }

               public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
                  var var3: Function2 = new <anonymous constructor>(this.$path, this.$tag, this.$block, var2);
                  var3.L$0 = var1;
                  return var3 as Continuation<Unit>;
               }

               public final Object invoke(CoroutineScope var1, Continuation<? super M> var2) {
                  return (this.create(var1, var2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
               }

               // $VF: Could not inline inconsistent finally blocks
               // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
               public final Object invokeSuspend(Object var1) {
                  IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  if (this.label == 0) {
                     ResultKt.throwOnFailure(var1);
                     var var4: CoroutineScope = this.L$0 as CoroutineScope;
                     JobKt.ensureActive((this.L$0 as CoroutineScope).getCoroutineContext());
                     var var2: BodyRequest = new BodyRequest();
                     var var3: Any = this.$tag;
                     var1 = this.$block;
                     var var5: BodyRequest = var2;
                     var2.setPath(this.$path);
                     var5.setMethod(Method.DELETE);
                     var5.setGroup(var4.getCoroutineContext().get(CoroutineExceptionHandler.Key as Key));
                     var5.tag(var3);
                     if (var1 != null) {
                        var1.invoke(var5);
                     }

                     var1 = var2;
                     var var16: RequestInterceptor = NetConfig.INSTANCE.getRequestInterceptor();
                     if (var16 != null) {
                        var16.interceptor(var1);
                     }

                     var var17: Builder = var1.getOkHttpRequest();
                     Intrinsics.reifiedOperationMarker(6, "M");
                     RequestBuilderKt.setKType(var17, null);
                     var1 = var1.getOkHttpClient().newCall(var1.buildRequest()).execute();

                     try {
                        try {
                           var var19: NetConverter = RequestExtensionKt.converter(var1.request());
                           Intrinsics.reifiedOperationMarker(6, "M");
                           var2 = var19.onConvert(TypesJVMKt.getJavaType(null), (Response)var1);
                           Intrinsics.reifiedOperationMarker(1, "M");
                           return var2;
                        } catch (CancellationException var7) {
                           var1 = var7;
                        } catch (NetException var8) {
                           var1 = var8;
                           throw var8;
                        }
                     } catch (java.lang.Throwable var9) {
                        throw new ConvertException((Response)var1, "An unexpected error occurred in the converter", var9, null, 8, null);
                     }

                     throw var1;
                  } else {
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }
               }
            }
         ) as Function2,
         2,
         null
      )
   );
}

@JvmSynthetic
public inline fun <reified M> CoroutineScope.Get(path: String, tag: Any?, noinline block: ((UrlRequest) -> Unit)?): Deferred<M> {
   var var4: CoroutineContext = Dispatchers.getIO().plus(SupervisorKt.SupervisorJob$default(null, 1, null) as CoroutineContext);
   Intrinsics.needClassReification();
   return new NetDeferred(
      BuildersKt.async$default(
         var0,
         var4,
         null,
         (
            new Function2<CoroutineScope, Continuation<? super M>, Object>(var1, var2, var3, null) {
               final Function1<UrlRequest, Unit> $block;
               final java.lang.String $path;
               final Object $tag;
               private Object L$0;
               int label;

               {
                  super(2, var4);
                  this.$path = var1;
                  this.$tag = var2;
                  this.$block = var3;
               }

               public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
                  var var3: Function2 = new <anonymous constructor>(this.$path, this.$tag, this.$block, var2);
                  var3.L$0 = var1;
                  return var3 as Continuation<Unit>;
               }

               public final Object invoke(CoroutineScope var1, Continuation<? super M> var2) {
                  return (this.create(var1, var2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
               }

               // $VF: Could not inline inconsistent finally blocks
               // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
               public final Object invokeSuspend(Object var1) {
                  IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  if (this.label == 0) {
                     ResultKt.throwOnFailure(var1);
                     var1 = this.L$0 as CoroutineScope;
                     JobKt.ensureActive((this.L$0 as CoroutineScope).getCoroutineContext());
                     var var2: UrlRequest = new UrlRequest();
                     var var3: Any = this.$tag;
                     var var6: Function1 = this.$block;
                     var var4: UrlRequest = var2;
                     var2.setPath(this.$path);
                     var4.setMethod(Method.GET);
                     var4.setGroup(var1.getCoroutineContext().get(CoroutineExceptionHandler.Key as Key));
                     var4.tag(var3);
                     if (var6 != null) {
                        var6.invoke(var4);
                     }

                     var1 = var2;
                     var var16: RequestInterceptor = NetConfig.INSTANCE.getRequestInterceptor();
                     if (var16 != null) {
                        var16.interceptor(var1);
                     }

                     var var17: Builder = var1.getOkHttpRequest();
                     Intrinsics.reifiedOperationMarker(6, "M");
                     RequestBuilderKt.setKType(var17, null);
                     var1 = var1.getOkHttpClient().newCall(var1.buildRequest()).execute();

                     try {
                        try {
                           var var19: NetConverter = RequestExtensionKt.converter(var1.request());
                           Intrinsics.reifiedOperationMarker(6, "M");
                           var2 = var19.onConvert(TypesJVMKt.getJavaType(null), (Response)var1);
                           Intrinsics.reifiedOperationMarker(1, "M");
                           return var2;
                        } catch (CancellationException var7) {
                           var1 = var7;
                        } catch (NetException var8) {
                           var1 = var8;
                           throw var8;
                        }
                     } catch (java.lang.Throwable var9) {
                        throw new ConvertException((Response)var1, "An unexpected error occurred in the converter", var9, null, 8, null);
                     }

                     throw var1;
                  } else {
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }
               }
            }
         ) as Function2,
         2,
         null
      )
   );
}

@JvmSynthetic
fun `Get$default`(var0: CoroutineScope, var1: java.lang.String, var2: Any, var3: Function1, var4: Int, var5: Any): Deferred {
   if ((var4 and 2) != 0) {
      var2 = null;
   }

   if ((var4 and 4) != 0) {
      var3 = null;
   }

   var5 = Dispatchers.getIO().plus(SupervisorKt.SupervisorJob$default(null, 1, null) as CoroutineContext);
   Intrinsics.needClassReification();
   return new NetDeferred(
      BuildersKt.async$default(
         var0,
         var5,
         null,
         (
            new Function2<CoroutineScope, Continuation<? super M>, Object>(var1, var2, var3, null) {
               final Function1<UrlRequest, Unit> $block;
               final java.lang.String $path;
               final Object $tag;
               private Object L$0;
               int label;

               {
                  super(2, var4);
                  this.$path = var1;
                  this.$tag = var2;
                  this.$block = var3;
               }

               public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
                  var var3: Function2 = new <anonymous constructor>(this.$path, this.$tag, this.$block, var2);
                  var3.L$0 = var1;
                  return var3 as Continuation<Unit>;
               }

               public final Object invoke(CoroutineScope var1, Continuation<? super M> var2) {
                  return (this.create(var1, var2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
               }

               // $VF: Could not inline inconsistent finally blocks
               // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
               public final Object invokeSuspend(Object var1) {
                  IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  if (this.label == 0) {
                     ResultKt.throwOnFailure(var1);
                     var1 = this.L$0 as CoroutineScope;
                     JobKt.ensureActive((this.L$0 as CoroutineScope).getCoroutineContext());
                     var var2: UrlRequest = new UrlRequest();
                     var var3: Any = this.$tag;
                     var var6: Function1 = this.$block;
                     var var4: UrlRequest = var2;
                     var2.setPath(this.$path);
                     var4.setMethod(Method.GET);
                     var4.setGroup(var1.getCoroutineContext().get(CoroutineExceptionHandler.Key as Key));
                     var4.tag(var3);
                     if (var6 != null) {
                        var6.invoke(var4);
                     }

                     var1 = var2;
                     var var16: RequestInterceptor = NetConfig.INSTANCE.getRequestInterceptor();
                     if (var16 != null) {
                        var16.interceptor(var1);
                     }

                     var var17: Builder = var1.getOkHttpRequest();
                     Intrinsics.reifiedOperationMarker(6, "M");
                     RequestBuilderKt.setKType(var17, null);
                     var1 = var1.getOkHttpClient().newCall(var1.buildRequest()).execute();

                     try {
                        try {
                           var var19: NetConverter = RequestExtensionKt.converter(var1.request());
                           Intrinsics.reifiedOperationMarker(6, "M");
                           var2 = var19.onConvert(TypesJVMKt.getJavaType(null), (Response)var1);
                           Intrinsics.reifiedOperationMarker(1, "M");
                           return var2;
                        } catch (CancellationException var7) {
                           var1 = var7;
                        } catch (NetException var8) {
                           var1 = var8;
                           throw var8;
                        }
                     } catch (java.lang.Throwable var9) {
                        throw new ConvertException((Response)var1, "An unexpected error occurred in the converter", var9, null, 8, null);
                     }

                     throw var1;
                  } else {
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }
               }
            }
         ) as Function2,
         2,
         null
      )
   );
}

@JvmSynthetic
public inline fun <reified M> CoroutineScope.Head(path: String, tag: Any?, noinline block: ((UrlRequest) -> Unit)?): Deferred<M> {
   var var4: CoroutineContext = Dispatchers.getIO().plus(SupervisorKt.SupervisorJob$default(null, 1, null) as CoroutineContext);
   Intrinsics.needClassReification();
   return new NetDeferred(
      BuildersKt.async$default(
         var0,
         var4,
         null,
         (
            new Function2<CoroutineScope, Continuation<? super M>, Object>(var1, var2, var3, null) {
               final Function1<UrlRequest, Unit> $block;
               final java.lang.String $path;
               final Object $tag;
               private Object L$0;
               int label;

               {
                  super(2, var4);
                  this.$path = var1;
                  this.$tag = var2;
                  this.$block = var3;
               }

               public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
                  var var3: Function2 = new <anonymous constructor>(this.$path, this.$tag, this.$block, var2);
                  var3.L$0 = var1;
                  return var3 as Continuation<Unit>;
               }

               public final Object invoke(CoroutineScope var1, Continuation<? super M> var2) {
                  return (this.create(var1, var2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
               }

               // $VF: Could not inline inconsistent finally blocks
               // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
               public final Object invokeSuspend(Object var1) {
                  IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  if (this.label == 0) {
                     ResultKt.throwOnFailure(var1);
                     var var3: CoroutineScope = this.L$0 as CoroutineScope;
                     JobKt.ensureActive((this.L$0 as CoroutineScope).getCoroutineContext());
                     var var2: UrlRequest = new UrlRequest();
                     var var6: Any = this.$tag;
                     var var5: Function1 = this.$block;
                     var1 = var2;
                     var2.setPath(this.$path);
                     var1.setMethod(Method.HEAD);
                     var1.setGroup(var3.getCoroutineContext().get(CoroutineExceptionHandler.Key as Key));
                     var1.tag(var6);
                     if (var5 != null) {
                        var5.invoke(var1);
                     }

                     var1 = var2;
                     var var16: RequestInterceptor = NetConfig.INSTANCE.getRequestInterceptor();
                     if (var16 != null) {
                        var16.interceptor(var1);
                     }

                     var var17: Builder = var1.getOkHttpRequest();
                     Intrinsics.reifiedOperationMarker(6, "M");
                     RequestBuilderKt.setKType(var17, null);
                     var1 = var1.getOkHttpClient().newCall(var1.buildRequest()).execute();

                     try {
                        try {
                           var var19: NetConverter = RequestExtensionKt.converter(var1.request());
                           Intrinsics.reifiedOperationMarker(6, "M");
                           var2 = var19.onConvert(TypesJVMKt.getJavaType(null), (Response)var1);
                           Intrinsics.reifiedOperationMarker(1, "M");
                           return var2;
                        } catch (CancellationException var7) {
                           var1 = var7;
                        } catch (NetException var8) {
                           var1 = var8;
                           throw var8;
                        }
                     } catch (java.lang.Throwable var9) {
                        throw new ConvertException((Response)var1, "An unexpected error occurred in the converter", var9, null, 8, null);
                     }

                     throw var1;
                  } else {
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }
               }
            }
         ) as Function2,
         2,
         null
      )
   );
}

@JvmSynthetic
fun `Head$default`(var0: CoroutineScope, var1: java.lang.String, var2: Any, var3: Function1, var4: Int, var5: Any): Deferred {
   if ((var4 and 2) != 0) {
      var2 = null;
   }

   if ((var4 and 4) != 0) {
      var3 = null;
   }

   var5 = Dispatchers.getIO().plus(SupervisorKt.SupervisorJob$default(null, 1, null) as CoroutineContext);
   Intrinsics.needClassReification();
   return new NetDeferred(
      BuildersKt.async$default(
         var0,
         var5,
         null,
         (
            new Function2<CoroutineScope, Continuation<? super M>, Object>(var1, var2, var3, null) {
               final Function1<UrlRequest, Unit> $block;
               final java.lang.String $path;
               final Object $tag;
               private Object L$0;
               int label;

               {
                  super(2, var4);
                  this.$path = var1;
                  this.$tag = var2;
                  this.$block = var3;
               }

               public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
                  var var3: Function2 = new <anonymous constructor>(this.$path, this.$tag, this.$block, var2);
                  var3.L$0 = var1;
                  return var3 as Continuation<Unit>;
               }

               public final Object invoke(CoroutineScope var1, Continuation<? super M> var2) {
                  return (this.create(var1, var2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
               }

               // $VF: Could not inline inconsistent finally blocks
               // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
               public final Object invokeSuspend(Object var1) {
                  IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  if (this.label == 0) {
                     ResultKt.throwOnFailure(var1);
                     var var3: CoroutineScope = this.L$0 as CoroutineScope;
                     JobKt.ensureActive((this.L$0 as CoroutineScope).getCoroutineContext());
                     var var2: UrlRequest = new UrlRequest();
                     var var6: Any = this.$tag;
                     var var5: Function1 = this.$block;
                     var1 = var2;
                     var2.setPath(this.$path);
                     var1.setMethod(Method.HEAD);
                     var1.setGroup(var3.getCoroutineContext().get(CoroutineExceptionHandler.Key as Key));
                     var1.tag(var6);
                     if (var5 != null) {
                        var5.invoke(var1);
                     }

                     var1 = var2;
                     var var16: RequestInterceptor = NetConfig.INSTANCE.getRequestInterceptor();
                     if (var16 != null) {
                        var16.interceptor(var1);
                     }

                     var var17: Builder = var1.getOkHttpRequest();
                     Intrinsics.reifiedOperationMarker(6, "M");
                     RequestBuilderKt.setKType(var17, null);
                     var1 = var1.getOkHttpClient().newCall(var1.buildRequest()).execute();

                     try {
                        try {
                           var var19: NetConverter = RequestExtensionKt.converter(var1.request());
                           Intrinsics.reifiedOperationMarker(6, "M");
                           var2 = var19.onConvert(TypesJVMKt.getJavaType(null), (Response)var1);
                           Intrinsics.reifiedOperationMarker(1, "M");
                           return var2;
                        } catch (CancellationException var7) {
                           var1 = var7;
                        } catch (NetException var8) {
                           var1 = var8;
                           throw var8;
                        }
                     } catch (java.lang.Throwable var9) {
                        throw new ConvertException((Response)var1, "An unexpected error occurred in the converter", var9, null, 8, null);
                     }

                     throw var1;
                  } else {
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }
               }
            }
         ) as Function2,
         2,
         null
      )
   );
}

@JvmSynthetic
public inline fun <reified M> CoroutineScope.Options(path: String, tag: Any?, noinline block: ((UrlRequest) -> Unit)?): Deferred<M> {
   var var4: CoroutineContext = Dispatchers.getIO().plus(SupervisorKt.SupervisorJob$default(null, 1, null) as CoroutineContext);
   Intrinsics.needClassReification();
   return new NetDeferred(
      BuildersKt.async$default(
         var0,
         var4,
         null,
         (
            new Function2<CoroutineScope, Continuation<? super M>, Object>(var1, var2, var3, null) {
               final Function1<UrlRequest, Unit> $block;
               final java.lang.String $path;
               final Object $tag;
               private Object L$0;
               int label;

               {
                  super(2, var4);
                  this.$path = var1;
                  this.$tag = var2;
                  this.$block = var3;
               }

               public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
                  var var3: Function2 = new <anonymous constructor>(this.$path, this.$tag, this.$block, var2);
                  var3.L$0 = var1;
                  return var3 as Continuation<Unit>;
               }

               public final Object invoke(CoroutineScope var1, Continuation<? super M> var2) {
                  return (this.create(var1, var2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
               }

               // $VF: Could not inline inconsistent finally blocks
               // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
               public final Object invokeSuspend(Object var1) {
                  IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  if (this.label == 0) {
                     ResultKt.throwOnFailure(var1);
                     var var5: CoroutineScope = this.L$0 as CoroutineScope;
                     JobKt.ensureActive((this.L$0 as CoroutineScope).getCoroutineContext());
                     var1 = new UrlRequest();
                     var var6: Any = this.$tag;
                     var var2: Function1 = this.$block;
                     var var4: UrlRequest = var1;
                     var1.setPath(this.$path);
                     var4.setMethod(Method.OPTIONS);
                     var4.setGroup(var5.getCoroutineContext().get(CoroutineExceptionHandler.Key as Key));
                     var4.tag(var6);
                     if (var2 != null) {
                        var2.invoke(var4);
                     }

                     var1 = var1;
                     var var16: RequestInterceptor = NetConfig.INSTANCE.getRequestInterceptor();
                     if (var16 != null) {
                        var16.interceptor(var1);
                     }

                     var var17: Builder = var1.getOkHttpRequest();
                     Intrinsics.reifiedOperationMarker(6, "M");
                     RequestBuilderKt.setKType(var17, null);
                     var1 = var1.getOkHttpClient().newCall(var1.buildRequest()).execute();

                     try {
                        try {
                           var var19: NetConverter = RequestExtensionKt.converter(var1.request());
                           Intrinsics.reifiedOperationMarker(6, "M");
                           var var20: Any = var19.onConvert(TypesJVMKt.getJavaType(null), (Response)var1);
                           Intrinsics.reifiedOperationMarker(1, "M");
                           return var20;
                        } catch (CancellationException var7) {
                           var1 = var7;
                        } catch (NetException var8) {
                           var1 = var8;
                           throw var8;
                        }
                     } catch (java.lang.Throwable var9) {
                        throw new ConvertException((Response)var1, "An unexpected error occurred in the converter", var9, null, 8, null);
                     }

                     throw var1;
                  } else {
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }
               }
            }
         ) as Function2,
         2,
         null
      )
   );
}

@JvmSynthetic
fun `Options$default`(var0: CoroutineScope, var1: java.lang.String, var2: Any, var3: Function1, var4: Int, var5: Any): Deferred {
   if ((var4 and 2) != 0) {
      var2 = null;
   }

   if ((var4 and 4) != 0) {
      var3 = null;
   }

   var5 = Dispatchers.getIO().plus(SupervisorKt.SupervisorJob$default(null, 1, null) as CoroutineContext);
   Intrinsics.needClassReification();
   return new NetDeferred(
      BuildersKt.async$default(
         var0,
         var5,
         null,
         (
            new Function2<CoroutineScope, Continuation<? super M>, Object>(var1, var2, var3, null) {
               final Function1<UrlRequest, Unit> $block;
               final java.lang.String $path;
               final Object $tag;
               private Object L$0;
               int label;

               {
                  super(2, var4);
                  this.$path = var1;
                  this.$tag = var2;
                  this.$block = var3;
               }

               public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
                  var var3: Function2 = new <anonymous constructor>(this.$path, this.$tag, this.$block, var2);
                  var3.L$0 = var1;
                  return var3 as Continuation<Unit>;
               }

               public final Object invoke(CoroutineScope var1, Continuation<? super M> var2) {
                  return (this.create(var1, var2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
               }

               // $VF: Could not inline inconsistent finally blocks
               // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
               public final Object invokeSuspend(Object var1) {
                  IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  if (this.label == 0) {
                     ResultKt.throwOnFailure(var1);
                     var var5: CoroutineScope = this.L$0 as CoroutineScope;
                     JobKt.ensureActive((this.L$0 as CoroutineScope).getCoroutineContext());
                     var1 = new UrlRequest();
                     var var6: Any = this.$tag;
                     var var2: Function1 = this.$block;
                     var var4: UrlRequest = var1;
                     var1.setPath(this.$path);
                     var4.setMethod(Method.OPTIONS);
                     var4.setGroup(var5.getCoroutineContext().get(CoroutineExceptionHandler.Key as Key));
                     var4.tag(var6);
                     if (var2 != null) {
                        var2.invoke(var4);
                     }

                     var1 = var1;
                     var var16: RequestInterceptor = NetConfig.INSTANCE.getRequestInterceptor();
                     if (var16 != null) {
                        var16.interceptor(var1);
                     }

                     var var17: Builder = var1.getOkHttpRequest();
                     Intrinsics.reifiedOperationMarker(6, "M");
                     RequestBuilderKt.setKType(var17, null);
                     var1 = var1.getOkHttpClient().newCall(var1.buildRequest()).execute();

                     try {
                        try {
                           var var19: NetConverter = RequestExtensionKt.converter(var1.request());
                           Intrinsics.reifiedOperationMarker(6, "M");
                           var var20: Any = var19.onConvert(TypesJVMKt.getJavaType(null), (Response)var1);
                           Intrinsics.reifiedOperationMarker(1, "M");
                           return var20;
                        } catch (CancellationException var7) {
                           var1 = var7;
                        } catch (NetException var8) {
                           var1 = var8;
                           throw var8;
                        }
                     } catch (java.lang.Throwable var9) {
                        throw new ConvertException((Response)var1, "An unexpected error occurred in the converter", var9, null, 8, null);
                     }

                     throw var1;
                  } else {
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }
               }
            }
         ) as Function2,
         2,
         null
      )
   );
}

@JvmSynthetic
public inline fun <reified M> CoroutineScope.Patch(path: String, tag: Any?, noinline block: ((BodyRequest) -> Unit)?): Deferred<M> {
   var var4: CoroutineContext = Dispatchers.getIO().plus(SupervisorKt.SupervisorJob$default(null, 1, null) as CoroutineContext);
   Intrinsics.needClassReification();
   return new NetDeferred(
      BuildersKt.async$default(
         var0,
         var4,
         null,
         (
            new Function2<CoroutineScope, Continuation<? super M>, Object>(var1, var2, var3, null) {
               final Function1<BodyRequest, Unit> $block;
               final java.lang.String $path;
               final Object $tag;
               private Object L$0;
               int label;

               {
                  super(2, var4);
                  this.$path = var1;
                  this.$tag = var2;
                  this.$block = var3;
               }

               public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
                  var var3: Function2 = new <anonymous constructor>(this.$path, this.$tag, this.$block, var2);
                  var3.L$0 = var1;
                  return var3 as Continuation<Unit>;
               }

               public final Object invoke(CoroutineScope var1, Continuation<? super M> var2) {
                  return (this.create(var1, var2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
               }

               // $VF: Could not inline inconsistent finally blocks
               // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
               public final Object invokeSuspend(Object var1) {
                  IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  if (this.label == 0) {
                     ResultKt.throwOnFailure(var1);
                     var var5: CoroutineScope = this.L$0 as CoroutineScope;
                     JobKt.ensureActive((this.L$0 as CoroutineScope).getCoroutineContext());
                     var var2: BodyRequest = new BodyRequest();
                     var1 = this.$tag;
                     var var6: Function1 = this.$block;
                     var var4: BodyRequest = var2;
                     var2.setPath(this.$path);
                     var4.setMethod(Method.PATCH);
                     var4.setGroup(var5.getCoroutineContext().get(CoroutineExceptionHandler.Key as Key));
                     var4.tag(var1);
                     if (var6 != null) {
                        var6.invoke(var4);
                     }

                     var1 = var2;
                     var var16: RequestInterceptor = NetConfig.INSTANCE.getRequestInterceptor();
                     if (var16 != null) {
                        var16.interceptor(var1);
                     }

                     var var17: Builder = var1.getOkHttpRequest();
                     Intrinsics.reifiedOperationMarker(6, "M");
                     RequestBuilderKt.setKType(var17, null);
                     var1 = var1.getOkHttpClient().newCall(var1.buildRequest()).execute();

                     try {
                        try {
                           var var19: NetConverter = RequestExtensionKt.converter(var1.request());
                           Intrinsics.reifiedOperationMarker(6, "M");
                           var2 = var19.onConvert(TypesJVMKt.getJavaType(null), (Response)var1);
                           Intrinsics.reifiedOperationMarker(1, "M");
                           return var2;
                        } catch (CancellationException var7) {
                           var1 = var7;
                        } catch (NetException var8) {
                           var1 = var8;
                           throw var8;
                        }
                     } catch (java.lang.Throwable var9) {
                        throw new ConvertException((Response)var1, "An unexpected error occurred in the converter", var9, null, 8, null);
                     }

                     throw var1;
                  } else {
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }
               }
            }
         ) as Function2,
         2,
         null
      )
   );
}

@JvmSynthetic
fun `Patch$default`(var0: CoroutineScope, var1: java.lang.String, var2: Any, var3: Function1, var4: Int, var5: Any): Deferred {
   if ((var4 and 2) != 0) {
      var2 = null;
   }

   if ((var4 and 4) != 0) {
      var3 = null;
   }

   var5 = Dispatchers.getIO().plus(SupervisorKt.SupervisorJob$default(null, 1, null) as CoroutineContext);
   Intrinsics.needClassReification();
   return new NetDeferred(
      BuildersKt.async$default(
         var0,
         var5,
         null,
         (
            new Function2<CoroutineScope, Continuation<? super M>, Object>(var1, var2, var3, null) {
               final Function1<BodyRequest, Unit> $block;
               final java.lang.String $path;
               final Object $tag;
               private Object L$0;
               int label;

               {
                  super(2, var4);
                  this.$path = var1;
                  this.$tag = var2;
                  this.$block = var3;
               }

               public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
                  var var3: Function2 = new <anonymous constructor>(this.$path, this.$tag, this.$block, var2);
                  var3.L$0 = var1;
                  return var3 as Continuation<Unit>;
               }

               public final Object invoke(CoroutineScope var1, Continuation<? super M> var2) {
                  return (this.create(var1, var2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
               }

               // $VF: Could not inline inconsistent finally blocks
               // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
               public final Object invokeSuspend(Object var1) {
                  IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  if (this.label == 0) {
                     ResultKt.throwOnFailure(var1);
                     var var5: CoroutineScope = this.L$0 as CoroutineScope;
                     JobKt.ensureActive((this.L$0 as CoroutineScope).getCoroutineContext());
                     var var2: BodyRequest = new BodyRequest();
                     var1 = this.$tag;
                     var var6: Function1 = this.$block;
                     var var4: BodyRequest = var2;
                     var2.setPath(this.$path);
                     var4.setMethod(Method.PATCH);
                     var4.setGroup(var5.getCoroutineContext().get(CoroutineExceptionHandler.Key as Key));
                     var4.tag(var1);
                     if (var6 != null) {
                        var6.invoke(var4);
                     }

                     var1 = var2;
                     var var16: RequestInterceptor = NetConfig.INSTANCE.getRequestInterceptor();
                     if (var16 != null) {
                        var16.interceptor(var1);
                     }

                     var var17: Builder = var1.getOkHttpRequest();
                     Intrinsics.reifiedOperationMarker(6, "M");
                     RequestBuilderKt.setKType(var17, null);
                     var1 = var1.getOkHttpClient().newCall(var1.buildRequest()).execute();

                     try {
                        try {
                           var var19: NetConverter = RequestExtensionKt.converter(var1.request());
                           Intrinsics.reifiedOperationMarker(6, "M");
                           var2 = var19.onConvert(TypesJVMKt.getJavaType(null), (Response)var1);
                           Intrinsics.reifiedOperationMarker(1, "M");
                           return var2;
                        } catch (CancellationException var7) {
                           var1 = var7;
                        } catch (NetException var8) {
                           var1 = var8;
                           throw var8;
                        }
                     } catch (java.lang.Throwable var9) {
                        throw new ConvertException((Response)var1, "An unexpected error occurred in the converter", var9, null, 8, null);
                     }

                     throw var1;
                  } else {
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }
               }
            }
         ) as Function2,
         2,
         null
      )
   );
}

@JvmSynthetic
public inline fun <reified M> CoroutineScope.Post(path: String, tag: Any?, noinline block: ((BodyRequest) -> Unit)?): Deferred<M> {
   var var4: CoroutineContext = Dispatchers.getIO().plus(SupervisorKt.SupervisorJob$default(null, 1, null) as CoroutineContext);
   Intrinsics.needClassReification();
   return new NetDeferred(
      BuildersKt.async$default(
         var0,
         var4,
         null,
         (
            new Function2<CoroutineScope, Continuation<? super M>, Object>(var1, var2, var3, null) {
               final Function1<BodyRequest, Unit> $block;
               final java.lang.String $path;
               final Object $tag;
               private Object L$0;
               int label;

               {
                  super(2, var4);
                  this.$path = var1;
                  this.$tag = var2;
                  this.$block = var3;
               }

               public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
                  var var3: Function2 = new <anonymous constructor>(this.$path, this.$tag, this.$block, var2);
                  var3.L$0 = var1;
                  return var3 as Continuation<Unit>;
               }

               public final Object invoke(CoroutineScope var1, Continuation<? super M> var2) {
                  return (this.create(var1, var2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
               }

               // $VF: Could not inline inconsistent finally blocks
               // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
               public final Object invokeSuspend(Object var1) {
                  IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  if (this.label == 0) {
                     ResultKt.throwOnFailure(var1);
                     var var5: CoroutineScope = this.L$0 as CoroutineScope;
                     JobKt.ensureActive((this.L$0 as CoroutineScope).getCoroutineContext());
                     var var6: BodyRequest = new BodyRequest();
                     var var3: Any = this.$tag;
                     var1 = this.$block;
                     var var4: BodyRequest = var6;
                     var6.setPath(this.$path);
                     var4.setMethod(Method.POST);
                     var4.setGroup(var5.getCoroutineContext().get(CoroutineExceptionHandler.Key as Key));
                     var4.tag(var3);
                     if (var1 != null) {
                        var1.invoke(var4);
                     }

                     var1 = var6;
                     var var16: RequestInterceptor = NetConfig.INSTANCE.getRequestInterceptor();
                     if (var16 != null) {
                        var16.interceptor(var1);
                     }

                     var var17: Builder = var1.getOkHttpRequest();
                     Intrinsics.reifiedOperationMarker(6, "M");
                     RequestBuilderKt.setKType(var17, null);
                     var1 = var1.getOkHttpClient().newCall(var1.buildRequest()).execute();

                     try {
                        try {
                           var var19: NetConverter = RequestExtensionKt.converter(var1.request());
                           Intrinsics.reifiedOperationMarker(6, "M");
                           var var20: Any = var19.onConvert(TypesJVMKt.getJavaType(null), (Response)var1);
                           Intrinsics.reifiedOperationMarker(1, "M");
                           return var20;
                        } catch (CancellationException var7) {
                           var1 = var7;
                        } catch (NetException var8) {
                           var1 = var8;
                           throw var8;
                        }
                     } catch (java.lang.Throwable var9) {
                        throw new ConvertException((Response)var1, "An unexpected error occurred in the converter", var9, null, 8, null);
                     }

                     throw var1;
                  } else {
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }
               }
            }
         ) as Function2,
         2,
         null
      )
   );
}

@JvmSynthetic
fun `Post$default`(var0: CoroutineScope, var1: java.lang.String, var2: Any, var3: Function1, var4: Int, var5: Any): Deferred {
   if ((var4 and 2) != 0) {
      var2 = null;
   }

   if ((var4 and 4) != 0) {
      var3 = null;
   }

   var5 = Dispatchers.getIO().plus(SupervisorKt.SupervisorJob$default(null, 1, null) as CoroutineContext);
   Intrinsics.needClassReification();
   return new NetDeferred(
      BuildersKt.async$default(
         var0,
         var5,
         null,
         (
            new Function2<CoroutineScope, Continuation<? super M>, Object>(var1, var2, var3, null) {
               final Function1<BodyRequest, Unit> $block;
               final java.lang.String $path;
               final Object $tag;
               private Object L$0;
               int label;

               {
                  super(2, var4);
                  this.$path = var1;
                  this.$tag = var2;
                  this.$block = var3;
               }

               public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
                  var var3: Function2 = new <anonymous constructor>(this.$path, this.$tag, this.$block, var2);
                  var3.L$0 = var1;
                  return var3 as Continuation<Unit>;
               }

               public final Object invoke(CoroutineScope var1, Continuation<? super M> var2) {
                  return (this.create(var1, var2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
               }

               // $VF: Could not inline inconsistent finally blocks
               // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
               public final Object invokeSuspend(Object var1) {
                  IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  if (this.label == 0) {
                     ResultKt.throwOnFailure(var1);
                     var var5: CoroutineScope = this.L$0 as CoroutineScope;
                     JobKt.ensureActive((this.L$0 as CoroutineScope).getCoroutineContext());
                     var var6: BodyRequest = new BodyRequest();
                     var var3: Any = this.$tag;
                     var1 = this.$block;
                     var var4: BodyRequest = var6;
                     var6.setPath(this.$path);
                     var4.setMethod(Method.POST);
                     var4.setGroup(var5.getCoroutineContext().get(CoroutineExceptionHandler.Key as Key));
                     var4.tag(var3);
                     if (var1 != null) {
                        var1.invoke(var4);
                     }

                     var1 = var6;
                     var var16: RequestInterceptor = NetConfig.INSTANCE.getRequestInterceptor();
                     if (var16 != null) {
                        var16.interceptor(var1);
                     }

                     var var17: Builder = var1.getOkHttpRequest();
                     Intrinsics.reifiedOperationMarker(6, "M");
                     RequestBuilderKt.setKType(var17, null);
                     var1 = var1.getOkHttpClient().newCall(var1.buildRequest()).execute();

                     try {
                        try {
                           var var19: NetConverter = RequestExtensionKt.converter(var1.request());
                           Intrinsics.reifiedOperationMarker(6, "M");
                           var var20: Any = var19.onConvert(TypesJVMKt.getJavaType(null), (Response)var1);
                           Intrinsics.reifiedOperationMarker(1, "M");
                           return var20;
                        } catch (CancellationException var7) {
                           var1 = var7;
                        } catch (NetException var8) {
                           var1 = var8;
                           throw var8;
                        }
                     } catch (java.lang.Throwable var9) {
                        throw new ConvertException((Response)var1, "An unexpected error occurred in the converter", var9, null, 8, null);
                     }

                     throw var1;
                  } else {
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }
               }
            }
         ) as Function2,
         2,
         null
      )
   );
}

@JvmSynthetic
public inline fun <reified M> CoroutineScope.Put(path: String, tag: Any?, noinline block: ((BodyRequest) -> Unit)?): Deferred<M> {
   var var4: CoroutineContext = Dispatchers.getIO().plus(SupervisorKt.SupervisorJob$default(null, 1, null) as CoroutineContext);
   Intrinsics.needClassReification();
   return new NetDeferred(
      BuildersKt.async$default(
         var0,
         var4,
         null,
         (
            new Function2<CoroutineScope, Continuation<? super M>, Object>(var1, var2, var3, null) {
               final Function1<BodyRequest, Unit> $block;
               final java.lang.String $path;
               final Object $tag;
               private Object L$0;
               int label;

               {
                  super(2, var4);
                  this.$path = var1;
                  this.$tag = var2;
                  this.$block = var3;
               }

               public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
                  var var3: Function2 = new <anonymous constructor>(this.$path, this.$tag, this.$block, var2);
                  var3.L$0 = var1;
                  return var3 as Continuation<Unit>;
               }

               public final Object invoke(CoroutineScope var1, Continuation<? super M> var2) {
                  return (this.create(var1, var2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
               }

               // $VF: Could not inline inconsistent finally blocks
               // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
               public final Object invokeSuspend(Object var1) {
                  IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  if (this.label == 0) {
                     ResultKt.throwOnFailure(var1);
                     var var3: CoroutineScope = this.L$0 as CoroutineScope;
                     JobKt.ensureActive((this.L$0 as CoroutineScope).getCoroutineContext());
                     var var5: BodyRequest = new BodyRequest();
                     var var4: Any = this.$tag;
                     var var6: Function1 = this.$block;
                     var var2: BodyRequest = var5;
                     var5.setPath(this.$path);
                     var2.setMethod(Method.PUT);
                     var2.setGroup(var3.getCoroutineContext().get(CoroutineExceptionHandler.Key as Key));
                     var2.tag(var4);
                     if (var6 != null) {
                        var6.invoke(var2);
                     }

                     var1 = var5;
                     var var16: RequestInterceptor = NetConfig.INSTANCE.getRequestInterceptor();
                     if (var16 != null) {
                        var16.interceptor(var1);
                     }

                     var var17: Builder = var1.getOkHttpRequest();
                     Intrinsics.reifiedOperationMarker(6, "M");
                     RequestBuilderKt.setKType(var17, null);
                     var1 = var1.getOkHttpClient().newCall(var1.buildRequest()).execute();

                     try {
                        try {
                           var var19: NetConverter = RequestExtensionKt.converter(var1.request());
                           Intrinsics.reifiedOperationMarker(6, "M");
                           var var20: Any = var19.onConvert(TypesJVMKt.getJavaType(null), (Response)var1);
                           Intrinsics.reifiedOperationMarker(1, "M");
                           return var20;
                        } catch (CancellationException var7) {
                           var1 = var7;
                        } catch (NetException var8) {
                           var1 = var8;
                           throw var8;
                        }
                     } catch (java.lang.Throwable var9) {
                        throw new ConvertException((Response)var1, "An unexpected error occurred in the converter", var9, null, 8, null);
                     }

                     throw var1;
                  } else {
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }
               }
            }
         ) as Function2,
         2,
         null
      )
   );
}

@JvmSynthetic
fun `Put$default`(var0: CoroutineScope, var1: java.lang.String, var2: Any, var3: Function1, var4: Int, var5: Any): Deferred {
   if ((var4 and 2) != 0) {
      var2 = null;
   }

   if ((var4 and 4) != 0) {
      var3 = null;
   }

   var5 = Dispatchers.getIO().plus(SupervisorKt.SupervisorJob$default(null, 1, null) as CoroutineContext);
   Intrinsics.needClassReification();
   return new NetDeferred(
      BuildersKt.async$default(
         var0,
         var5,
         null,
         (
            new Function2<CoroutineScope, Continuation<? super M>, Object>(var1, var2, var3, null) {
               final Function1<BodyRequest, Unit> $block;
               final java.lang.String $path;
               final Object $tag;
               private Object L$0;
               int label;

               {
                  super(2, var4);
                  this.$path = var1;
                  this.$tag = var2;
                  this.$block = var3;
               }

               public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
                  var var3: Function2 = new <anonymous constructor>(this.$path, this.$tag, this.$block, var2);
                  var3.L$0 = var1;
                  return var3 as Continuation<Unit>;
               }

               public final Object invoke(CoroutineScope var1, Continuation<? super M> var2) {
                  return (this.create(var1, var2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
               }

               // $VF: Could not inline inconsistent finally blocks
               // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
               public final Object invokeSuspend(Object var1) {
                  IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  if (this.label == 0) {
                     ResultKt.throwOnFailure(var1);
                     var var3: CoroutineScope = this.L$0 as CoroutineScope;
                     JobKt.ensureActive((this.L$0 as CoroutineScope).getCoroutineContext());
                     var var5: BodyRequest = new BodyRequest();
                     var var4: Any = this.$tag;
                     var var6: Function1 = this.$block;
                     var var2: BodyRequest = var5;
                     var5.setPath(this.$path);
                     var2.setMethod(Method.PUT);
                     var2.setGroup(var3.getCoroutineContext().get(CoroutineExceptionHandler.Key as Key));
                     var2.tag(var4);
                     if (var6 != null) {
                        var6.invoke(var2);
                     }

                     var1 = var5;
                     var var16: RequestInterceptor = NetConfig.INSTANCE.getRequestInterceptor();
                     if (var16 != null) {
                        var16.interceptor(var1);
                     }

                     var var17: Builder = var1.getOkHttpRequest();
                     Intrinsics.reifiedOperationMarker(6, "M");
                     RequestBuilderKt.setKType(var17, null);
                     var1 = var1.getOkHttpClient().newCall(var1.buildRequest()).execute();

                     try {
                        try {
                           var var19: NetConverter = RequestExtensionKt.converter(var1.request());
                           Intrinsics.reifiedOperationMarker(6, "M");
                           var var20: Any = var19.onConvert(TypesJVMKt.getJavaType(null), (Response)var1);
                           Intrinsics.reifiedOperationMarker(1, "M");
                           return var20;
                        } catch (CancellationException var7) {
                           var1 = var7;
                        } catch (NetException var8) {
                           var1 = var8;
                           throw var8;
                        }
                     } catch (java.lang.Throwable var9) {
                        throw new ConvertException((Response)var1, "An unexpected error occurred in the converter", var9, null, 8, null);
                     }

                     throw var1;
                  } else {
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }
               }
            }
         ) as Function2,
         2,
         null
      )
   );
}

@JvmSynthetic
public inline fun <reified M> CoroutineScope.Trace(path: String, tag: Any?, noinline block: ((UrlRequest) -> Unit)?): Deferred<M> {
   var var4: CoroutineContext = Dispatchers.getIO().plus(SupervisorKt.SupervisorJob$default(null, 1, null) as CoroutineContext);
   Intrinsics.needClassReification();
   return new NetDeferred(
      BuildersKt.async$default(
         var0,
         var4,
         null,
         (
            new Function2<CoroutineScope, Continuation<? super M>, Object>(var1, var2, var3, null) {
               final Function1<UrlRequest, Unit> $block;
               final java.lang.String $path;
               final Object $tag;
               private Object L$0;
               int label;

               {
                  super(2, var4);
                  this.$path = var1;
                  this.$tag = var2;
                  this.$block = var3;
               }

               public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
                  var var3: Function2 = new <anonymous constructor>(this.$path, this.$tag, this.$block, var2);
                  var3.L$0 = var1;
                  return var3 as Continuation<Unit>;
               }

               public final Object invoke(CoroutineScope var1, Continuation<? super M> var2) {
                  return (this.create(var1, var2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
               }

               // $VF: Could not inline inconsistent finally blocks
               // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
               public final Object invokeSuspend(Object var1) {
                  IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  if (this.label == 0) {
                     ResultKt.throwOnFailure(var1);
                     var1 = this.L$0 as CoroutineScope;
                     JobKt.ensureActive((this.L$0 as CoroutineScope).getCoroutineContext());
                     var var3: UrlRequest = new UrlRequest();
                     var var2: RequestInterceptor = (RequestInterceptor)this.$tag;
                     var var5: Function1 = this.$block;
                     var var6: UrlRequest = var3;
                     var3.setPath(this.$path);
                     var6.setMethod(Method.TRACE);
                     var6.setGroup(var1.getCoroutineContext().get(CoroutineExceptionHandler.Key as Key));
                     var6.tag(var2);
                     if (var5 != null) {
                        var5.invoke(var6);
                     }

                     var1 = var3;
                     var2 = NetConfig.INSTANCE.getRequestInterceptor();
                     if (var2 != null) {
                        var2.interceptor(var1);
                     }

                     var var17: Builder = var1.getOkHttpRequest();
                     Intrinsics.reifiedOperationMarker(6, "M");
                     RequestBuilderKt.setKType(var17, null);
                     var1 = var1.getOkHttpClient().newCall(var1.buildRequest()).execute();

                     try {
                        try {
                           var var19: NetConverter = RequestExtensionKt.converter(var1.request());
                           Intrinsics.reifiedOperationMarker(6, "M");
                           var2 = var19.onConvert(TypesJVMKt.getJavaType(null), (Response)var1);
                           Intrinsics.reifiedOperationMarker(1, "M");
                           return var2;
                        } catch (CancellationException var7) {
                           var1 = var7;
                        } catch (NetException var8) {
                           var1 = var8;
                           throw var8;
                        }
                     } catch (java.lang.Throwable var9) {
                        throw new ConvertException((Response)var1, "An unexpected error occurred in the converter", var9, null, 8, null);
                     }

                     throw var1;
                  } else {
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }
               }
            }
         ) as Function2,
         2,
         null
      )
   );
}

@JvmSynthetic
fun `Trace$default`(var0: CoroutineScope, var1: java.lang.String, var2: Any, var3: Function1, var4: Int, var5: Any): Deferred {
   if ((var4 and 2) != 0) {
      var2 = null;
   }

   if ((var4 and 4) != 0) {
      var3 = null;
   }

   var5 = Dispatchers.getIO().plus(SupervisorKt.SupervisorJob$default(null, 1, null) as CoroutineContext);
   Intrinsics.needClassReification();
   return new NetDeferred(
      BuildersKt.async$default(
         var0,
         var5,
         null,
         (
            new Function2<CoroutineScope, Continuation<? super M>, Object>(var1, var2, var3, null) {
               final Function1<UrlRequest, Unit> $block;
               final java.lang.String $path;
               final Object $tag;
               private Object L$0;
               int label;

               {
                  super(2, var4);
                  this.$path = var1;
                  this.$tag = var2;
                  this.$block = var3;
               }

               public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
                  var var3: Function2 = new <anonymous constructor>(this.$path, this.$tag, this.$block, var2);
                  var3.L$0 = var1;
                  return var3 as Continuation<Unit>;
               }

               public final Object invoke(CoroutineScope var1, Continuation<? super M> var2) {
                  return (this.create(var1, var2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
               }

               // $VF: Could not inline inconsistent finally blocks
               // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
               public final Object invokeSuspend(Object var1) {
                  IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  if (this.label == 0) {
                     ResultKt.throwOnFailure(var1);
                     var1 = this.L$0 as CoroutineScope;
                     JobKt.ensureActive((this.L$0 as CoroutineScope).getCoroutineContext());
                     var var3: UrlRequest = new UrlRequest();
                     var var2: RequestInterceptor = (RequestInterceptor)this.$tag;
                     var var5: Function1 = this.$block;
                     var var6: UrlRequest = var3;
                     var3.setPath(this.$path);
                     var6.setMethod(Method.TRACE);
                     var6.setGroup(var1.getCoroutineContext().get(CoroutineExceptionHandler.Key as Key));
                     var6.tag(var2);
                     if (var5 != null) {
                        var5.invoke(var6);
                     }

                     var1 = var3;
                     var2 = NetConfig.INSTANCE.getRequestInterceptor();
                     if (var2 != null) {
                        var2.interceptor(var1);
                     }

                     var var17: Builder = var1.getOkHttpRequest();
                     Intrinsics.reifiedOperationMarker(6, "M");
                     RequestBuilderKt.setKType(var17, null);
                     var1 = var1.getOkHttpClient().newCall(var1.buildRequest()).execute();

                     try {
                        try {
                           var var19: NetConverter = RequestExtensionKt.converter(var1.request());
                           Intrinsics.reifiedOperationMarker(6, "M");
                           var2 = var19.onConvert(TypesJVMKt.getJavaType(null), (Response)var1);
                           Intrinsics.reifiedOperationMarker(1, "M");
                           return var2;
                        } catch (CancellationException var7) {
                           var1 = var7;
                        } catch (NetException var8) {
                           var1 = var8;
                           throw var8;
                        }
                     } catch (java.lang.Throwable var9) {
                        throw new ConvertException((Response)var1, "An unexpected error occurred in the converter", var9, null, 8, null);
                     }

                     throw var1;
                  } else {
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }
               }
            }
         ) as Function2,
         2,
         null
      )
   );
}

