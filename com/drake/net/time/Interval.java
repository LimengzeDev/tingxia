package com.drake.net.time

import android.os.Handler
import android.os.Looper
import androidx.fragment.app.Fragment
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.LifecycleOwner
import androidx.lifecycle.Lifecycle.Event
import java.io.Closeable
import java.io.Serializable
import java.util.ArrayList
import java.util.concurrent.TimeUnit
import kotlin.coroutines.Continuation
import kotlin.coroutines.CoroutineContext
import kotlin.coroutines.intrinsics.IntrinsicsKt
import kotlin.coroutines.jvm.internal.Boxing
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function2
import kotlin.jvm.internal.Intrinsics
import kotlinx.coroutines.BuildersKt
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CoroutineScopeKt
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.channels.ChannelIterator
import kotlinx.coroutines.channels.ReceiveChannel
import kotlinx.coroutines.channels.TickerChannelsKt
import kotlinx.coroutines.channels.TickerMode

open class Interval  public constructor(end: Long, period: Long, unit: TimeUnit, start: Long, initialDelay: Long) : Serializable, Closeable {
   public final var count: Long
      internal set
   private final var countTime: Long
   private final var delay: Long
   public final var end: Long
      internal set
   private final val finishList: MutableList<(Interval, Long) -> Unit>
   private final val initialDelay: Long
   private final val period: Long
   private final var scope: CoroutineScope?
   private final val start: Long
   public final var state: IntervalStatus
      private set
   private final val subscribeList: MutableList<(Interval, Long) -> Unit>
   private final lateinit var ticker: ReceiveChannel<Unit>
   private final val unit: TimeUnit

   open fun Interval(var1: Long, var3: Long, var5: TimeUnit) {
      this(var1, var3, var5, 0L, 0L, 24, null);
   }

   open fun Interval(var1: Long, var3: Long, var5: TimeUnit, var6: Long) {
      this(var1, var3, var5, var6, 0L, 16, null);
   }

   init {
      this.end = var1;
      this.period = var3;
      this.unit = var5;
      this.start = var6;
      this.initialDelay = var8;
      this.subscribeList = new ArrayList<>();
      this.finishList = new ArrayList<>();
      this.count = var6;
      this.state = IntervalStatus.STATE_IDLE;
   }

   open fun Interval(var1: Long, var3: TimeUnit) {
      this(var1, var3, 0L, 4, null);
   }

   public constructor(period: Long, unit: TimeUnit, initialDelay: Long) : this(-1L, var1, var3, 0L, var4)
   private fun launch(delay: Long) {
      var var3: CoroutineScope = CoroutineScopeKt.CoroutineScope(Dispatchers.getMain() as CoroutineContext);
      this.scope = var3;
      if (var3 != null) {
         BuildersKt.launch$default(
            var3,
            null,
            null,
            (
               new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, var1, null) {
                  final long $delay;
                  Object L$0;
                  int label;
                  final Interval this$0;

                  {
                     super(2, var4);
                     this.this$0 = var1;
                     this.$delay = var2;
                  }

                  public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
                     return (new <anonymous constructor>(this.this$0, this.$delay, var2)) as Continuation<Unit>;
                  }

                  public final Object invoke(CoroutineScope var1, Continuation<? super Unit> var2) {
                     return (this.create(var1, var2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
                  }

                  // $VF: Irreducible bytecode was duplicated to produce valid code
                  public final Object invokeSuspend(Object var1) {
                     var var6: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                     var var3: <unrepresentable>;
                     var var4: Any;
                     if (this.label != 0) {
                        if (this.label != 1) {
                           throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }

                        var var5: ChannelIterator = this.L$0 as ChannelIterator;
                        ResultKt.throwOnFailure(var1);
                        var4 = var1;
                        var3 = this;
                        var1 = var5;
                     } else {
                        ResultKt.throwOnFailure(var1);
                        Interval.access$setTicker$p(
                           this.this$0,
                           TickerChannelsKt.ticker$default(
                              Interval.access$getUnit$p(this.this$0).toMillis(Interval.access$getPeriod$p(this.this$0)),
                              this.$delay,
                              null,
                              TickerMode.FIXED_DELAY,
                              4,
                              null
                           )
                        );
                        var var10: ReceiveChannel = Interval.access$getTicker$p(this.this$0);
                        var var9: ReceiveChannel = var10;
                        if (var10 == null) {
                           Intrinsics.throwUninitializedPropertyAccessException("ticker");
                           var9 = null;
                        }

                        var1 = var9.iterator();
                        var3 = this;
                        var4 = this as Continuation;
                        this.L$0 = var1;
                        this.label = 1;
                        var var19: Any = var1.hasNext((Continuation)var4);
                        var4 = var19;
                        if (var19 === var6) {
                           return var6;
                        }
                     }

                     while ((java.lang.Boolean)var4) {
                        var1.next();
                        var var20: java.lang.Iterable = Interval.access$getSubscribeList$p(var3.this$0);
                        var4 = var3.this$0;
                        var var21: java.util.Iterator = var20.iterator();

                        while (var21.hasNext()) {
                           (var21.next() as Function2).invoke(var4, Boxing.boxLong(((Interval)var4).getCount()));
                        }

                        if (var3.this$0.getEnd() != -1L && var3.this$0.getCount() == var3.this$0.getEnd()) {
                           var4 = Interval.access$getScope$p(var3.this$0);
                           if (var4 != null) {
                              CoroutineScopeKt.cancel$default((CoroutineScope)var4, null, 1, null);
                           }

                           Interval.access$setState$p(var3.this$0, IntervalStatus.STATE_IDLE);
                           var20 = Interval.access$getFinishList$p(var3.this$0);
                           var4 = var3.this$0;
                           var var23: java.util.Iterator = var20.iterator();

                           while (var23.hasNext()) {
                              (var23.next() as Function2).invoke(var4, Boxing.boxLong(((Interval)var4).getCount()));
                           }
                        }

                        if (var3.this$0.getEnd() != -1L) {
                           if (Interval.access$getStart$p(var3.this$0) > var3.this$0.getEnd()) {
                              var3.this$0.setCount(var3.this$0.getCount() - 1L);
                              Interval.access$setCountTime$p(var3.this$0, System.currentTimeMillis());
                           } else {
                              var3.this$0.setCount(var3.this$0.getCount() + 1L);
                              Interval.access$setCountTime$p(var3.this$0, System.currentTimeMillis());
                           }
                        } else {
                           var3.this$0.setCount(var3.this$0.getCount() + 1L);
                           Interval.access$setCountTime$p(var3.this$0, System.currentTimeMillis());
                        }

                        var4 = var3 as Continuation;
                        var3.L$0 = var1;
                        var3.label = 1;
                        var var24: Any = var1.hasNext((Continuation)var4);
                        var4 = var24;
                        if (var24 === var6) {
                           return var6;
                        }
                     }

                     return Unit.INSTANCE;
                  }
               }
            ) as Function2,
            3,
            null
         );
      }
   }

   @JvmStatic
   fun `life$lambda-5`(var0: Lifecycle.Event, var1: Interval, var2: LifecycleOwner) {
      if (var2 != null) {
         var var3: Lifecycle = var2.getLifecycle();
         if (var3 != null) {
            var3.addObserver(new LifecycleEventObserver(var0, var1) {
               final Lifecycle.Event $lifeEvent;
               final Interval this$0;

               {
                  this.$lifeEvent = var1;
                  this.this$0 = var2;
               }

               @Override
               public void onStateChanged(LifecycleOwner var1, Lifecycle.Event var2) {
                  if (this.$lifeEvent === var2) {
                     this.this$0.cancel();
                  }
               }
            });
         }
      }
   }

   private fun runMain(block: () -> Unit) {
      if (Looper.myLooper() == Looper.getMainLooper()) {
         var1.invoke();
      } else {
         new Handler(Looper.getMainLooper()).post(new Interval$$ExternalSyntheticLambda1(var1));
      }
   }

   @JvmStatic
   fun `runMain$lambda-7`(var0: Function0) {
      var0.invoke();
   }

   public fun cancel() {
      if (this.state != IntervalStatus.STATE_IDLE) {
         if (this.scope != null) {
            CoroutineScopeKt.cancel$default(this.scope, null, 1, null);
         }

         this.state = IntervalStatus.STATE_IDLE;
      }
   }

   public override fun close() {
      this.cancel();
   }

   public fun finish(block: (Interval, Long) -> Unit): Interval {
      var var2: Interval = this;
      this.finishList.add(var1);
      return var2;
   }

   fun life(var1: Fragment): Interval {
      return life$default(this, var1, null, 2, null);
   }

   public fun life(fragment: Fragment, lifeEvent: Event): Interval {
      var1.getViewLifecycleOwnerLiveData().observe(var1, new Interval$$ExternalSyntheticLambda0(var2, this));
      return this;
   }

   fun life(var1: LifecycleOwner): Interval {
      return life$default(this, var1, null, 2, null);
   }

   public fun life(lifecycleOwner: LifecycleOwner, lifeEvent: Event): Interval {
      var var3: Interval = this;
      this.runMain((new Function0<Unit>(var1, var2, this) {
         final Lifecycle.Event $lifeEvent;
         final LifecycleOwner $lifecycleOwner;
         final Interval $this_apply;

         {
            super(0);
            this.$lifecycleOwner = var1;
            this.$lifeEvent = var2;
            this.$this_apply = var3;
         }

         public final void invoke() {
            this.$lifecycleOwner.getLifecycle().addObserver(new LifecycleEventObserver(this.$lifeEvent, this.$this_apply) {
               final Lifecycle.Event $lifeEvent;
               final Interval $this_apply;

               {
                  this.$lifeEvent = var1;
                  this.$this_apply = var2;
               }

               @Override
               public void onStateChanged(LifecycleOwner var1, Lifecycle.Event var2) {
                  if (this.$lifeEvent === var2) {
                     this.$this_apply.cancel();
                  }
               }
            });
         }
      }) as Function0<Unit>);
      return var3;
   }

   public fun onlyResumed(lifecycleOwner: LifecycleOwner): Interval {
      var var2: Interval = this;
      this.runMain((new Function0<Unit>(var1, this) {
         final LifecycleOwner $lifecycleOwner;
         final Interval $this_apply;

         {
            super(0);
            this.$lifecycleOwner = var1;
            this.$this_apply = var2;
         }

         public final void invoke() {
            this.$lifecycleOwner.getLifecycle().addObserver(new LifecycleEventObserver(this.$this_apply) {
               final Interval $this_apply;

               {
                  this.$this_apply = var1;
               }

               @Override
               public void onStateChanged(LifecycleOwner var1, Lifecycle.Event var2) {
                  var var3: Int = WhenMappings.$EnumSwitchMapping$0[var2.ordinal()];
                  if (var3 != 1) {
                     if (var3 != 2) {
                        if (var3 == 3) {
                           this.$this_apply.cancel();
                        }
                     } else {
                        this.$this_apply.pause();
                     }
                  } else {
                     this.$this_apply.resume();
                  }
               }
            });
         }
      }) as Function0<Unit>);
      return var2;
   }

   public fun pause() {
      if (this.state === IntervalStatus.STATE_ACTIVE) {
         if (this.scope != null) {
            CoroutineScopeKt.cancel$default(this.scope, null, 1, null);
         }

         this.state = IntervalStatus.STATE_PAUSE;
         this.delay = System.currentTimeMillis() - this.countTime;
      }
   }

   public fun reset() {
      this.count = this.start;
      this.delay = this.unit.toMillis(this.initialDelay);
      if (this.scope != null) {
         CoroutineScopeKt.cancel$default(this.scope, null, 1, null);
      }

      if (this.state === IntervalStatus.STATE_ACTIVE) {
         launch$default(this, 0L, 1, null);
      }
   }

   public fun resume() {
      if (this.state === IntervalStatus.STATE_PAUSE) {
         this.state = IntervalStatus.STATE_ACTIVE;
         this.launch(this.delay);
      }
   }

   public fun start(): Interval {
      var var1: Interval = this;
      if (this.state === IntervalStatus.STATE_ACTIVE) {
         return var1;
      } else {
         var1.state = IntervalStatus.STATE_ACTIVE;
         var1.count = var1.start;
         launch$default(var1, 0L, 1, null);
         return var1;
      }
   }

   public fun stop() {
      if (this.state != IntervalStatus.STATE_IDLE) {
         if (this.scope != null) {
            CoroutineScopeKt.cancel$default(this.scope, null, 1, null);
         }

         this.state = IntervalStatus.STATE_IDLE;
         var var2: java.util.Iterator = this.finishList.iterator();

         while (var2.hasNext()) {
            (var2.next() as Function2).invoke(this, this.count);
         }
      }
   }

   public fun subscribe(block: (Interval, Long) -> Unit): Interval {
      var var2: Interval = this;
      this.subscribeList.add(var1);
      return var2;
   }

   public fun switch() {
      var var1: Int = Interval.WhenMappings.$EnumSwitchMapping$0[this.state.ordinal()];
      if (var1 != 1) {
         if (var1 != 2) {
            if (var1 == 3) {
               this.resume();
            }
         } else {
            this.start();
         }
      } else {
         this.stop();
      }
   }
}
