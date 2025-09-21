package kotlinx.coroutines.debug.internal

import _COROUTINE.ArtificialStackFrames
import java.io.PrintStream
import java.text.SimpleDateFormat
import java.util.ArrayList
import java.util.Comparator
import java.util.LinkedHashMap
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater
import java.util.concurrent.atomic.AtomicLongFieldUpdater
import kotlin.concurrent.ThreadsKt
import kotlin.coroutines.Continuation
import kotlin.coroutines.CoroutineContext
import kotlin.coroutines.EmptyCoroutineContext
import kotlin.coroutines.jvm.internal.CoroutineStackFrame
import kotlin.jvm.functions.Function1
import kotlin.jvm.functions.Function2
import kotlin.jvm.internal.TypeIntrinsics
import kotlinx.atomicfu.AtomicInt
import kotlinx.atomicfu.AtomicLong
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.CoroutineId
import kotlinx.coroutines.CoroutineName
import kotlinx.coroutines.Job
import kotlinx.coroutines.JobKt
import kotlinx.coroutines.JobSupport
import kotlinx.coroutines.internal.ScopeCoroutine

internal object DebugProbesImpl private constructor() {
   @JvmStatic
   public DebugProbesImpl INSTANCE;
   @JvmStatic
   private DebugProbesImpl.Installations$kotlinx$VolatileWrapper installations$kotlinx$VolatileWrapper = new DebugProbesImpl.Installations$kotlinx$VolatileWrapper(
      null
   );
   @JvmStatic
   private DebugProbesImpl.SequenceNumber$kotlinx$VolatileWrapper sequenceNumber$kotlinx$VolatileWrapper = new DebugProbesImpl.SequenceNumber$kotlinx$VolatileWrapper(
      null
   );

   private final val ARTIFICIAL_FRAME: StackTraceElement = new ArtificialStackFrames().coroutineCreation()
   private final val callerInfoCache: ConcurrentWeakMap<CoroutineStackFrame, DebugCoroutineInfoImpl> = new ConcurrentWeakMap(true)
   private final val capturedCoroutines: Set<kotlinx.coroutines.debug.internal.DebugProbesImpl.CoroutineOwner<*>>
      private final get() {
         return capturedCoroutinesMap.keySet();
      }

   private final val capturedCoroutinesMap: ConcurrentWeakMap<kotlinx.coroutines.debug.internal.DebugProbesImpl.CoroutineOwner<*>, Boolean> =
      new ConcurrentWeakMap(false, 1, null)
      private final val dateFormat: SimpleDateFormat = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss")
   private final val dynamicAttach: ((Boolean) -> Unit)?
   internal final var enableCreationStackTraces: Boolean = true
   public final var ignoreCoroutinesWithEmptyContext: Boolean = true
      internal set
   private final val installations: AtomicInt
   public final val isInstalled: Boolean
      public final get() {
         var var1: Boolean;
         if (DebugProbesImpl.Installations$kotlinx$VolatileWrapper.access$getInstallations$FU$p().get(installations$kotlinx$VolatileWrapper) > 0) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

   internal final var sanitizeStackTraces: Boolean = true
   private final val sequenceNumber: AtomicLong
   private final var weakRefCleanerThread: Thread?
   private final val debugString: String
      private final get() {
         var var2: java.lang.String;
         if (var1 is JobSupport) {
            var2 = (var1 as JobSupport).toDebugString();
         } else {
            var2 = var1.toString();
         }

         return var2;
      }

   private final val isInternalMethod: Boolean
      private final get() {
         return StringsKt.startsWith$default(var1.getClassName(), "kotlinx.coroutines", false, 2, null);
      }


   @JvmStatic
   fun {
      var var0: DebugProbesImpl = new DebugProbesImpl();
      INSTANCE = var0;
      dynamicAttach = var0.getDynamicAttach();
   }


   private fun Job.build(map: Map<Job, DebugCoroutineInfoImpl>, builder: StringBuilder, indent: String) {
      var var6: DebugCoroutineInfoImpl = var2.get(var1) as DebugCoroutineInfoImpl;
      var var5: java.lang.String;
      if (var6 == null) {
         var5 = var4;
         if (var1 !is ScopeCoroutine) {
            var var9: StringBuilder = new StringBuilder();
            var9.append(var4);
            var9.append(this.getDebugString(var1));
            var9.append('\n');
            var3.append(var9.toString());
            var var10: StringBuilder = new StringBuilder();
            var10.append(var4);
            var10.append('\t');
            var5 = var10.toString();
         }
      } else {
         var var11: StackTraceElement = CollectionsKt.firstOrNull(var6.lastObservedStackTrace$kotlinx_coroutines_core());
         var var7: java.lang.String = var6.getState$kotlinx_coroutines_core();
         var var13: StringBuilder = new StringBuilder();
         var13.append(var4);
         var13.append(this.getDebugString(var1));
         var13.append(", continuation is ");
         var13.append(var7);
         var13.append(" at line ");
         var13.append(var11);
         var13.append('\n');
         var3.append(var13.toString());
         var var12: StringBuilder = new StringBuilder();
         var12.append(var4);
         var12.append('\t');
         var5 = var12.toString();
      }

      var var8: java.util.Iterator = var1.getChildren().iterator();

      while (var8.hasNext()) {
         this.build(var8.next() as Job, var2, var3, var5);
      }
   }

   private fun <T> createOwner(completion: Continuation<T>, frame: StackTraceFrame?): Continuation<T> {
      if (!this.isInstalled$kotlinx_coroutines_debug()) {
         return var1;
      } else {
         var var3: DebugProbesImpl.CoroutineOwner = new DebugProbesImpl.CoroutineOwner(
            var1,
            new DebugCoroutineInfoImpl(
               var1.getContext(),
               var2,
               DebugProbesImpl.SequenceNumber$kotlinx$VolatileWrapper.access$getSequenceNumber$FU$p().incrementAndGet(sequenceNumber$kotlinx$VolatileWrapper)
            )
         );
         var var4: ConcurrentWeakMap = capturedCoroutinesMap;
         capturedCoroutinesMap.put(var3, true);
         if (!this.isInstalled$kotlinx_coroutines_debug()) {
            var4.clear();
         }

         return var3;
      }
   }

   private inline fun <R : Any> dumpCoroutinesInfoImpl(
      crossinline create: (kotlinx.coroutines.debug.internal.DebugProbesImpl.CoroutineOwner<*>, CoroutineContext) -> R
   ): List<R> {
      if (this.isInstalled$kotlinx_coroutines_debug()) {
         return SequencesKt.toList(
            SequencesKt.mapNotNull(
               SequencesKt.sortedWith(
                  CollectionsKt.asSequence(this.getCapturedCoroutines()),
                  new Comparator() {
                     @Override
                     public final int compare(T var1, T var2) {
                        return ComparisonsKt.compareValues(
                           (var1 as DebugProbesImpl.CoroutineOwner).info.sequenceNumber, (var2 as DebugProbesImpl.CoroutineOwner).info.sequenceNumber
                        );
                     }
                  }
               ),
               (new Function1<DebugProbesImpl.CoroutineOwner<?>, R>(var1) {
                  final Function2<DebugProbesImpl.CoroutineOwner<?>, CoroutineContext, R> $create;

                  {
                     super(1);
                     this.$create = var1;
                  }

                  public final R invoke(DebugProbesImpl.CoroutineOwner<?> var1) {
                     var var2: Boolean = DebugProbesImpl.access$isFinished(DebugProbesImpl.INSTANCE, var1);
                     var var3: Any = null;
                     if (!var2) {
                        var var4: CoroutineContext = var1.info.getContext();
                        if (var4 != null) {
                           var3 = this.$create.invoke(var1, var4);
                        }
                     }

                     return (R)var3;
                  }
               }) as Function1
            )
         );
      } else {
         throw new IllegalStateException("Debug probes are not installed".toString());
      }
   }

   private fun dumpCoroutinesSynchronized(out: PrintStream) {
      if (!this.isInstalled$kotlinx_coroutines_debug()) {
         throw new IllegalStateException("Debug probes are not installed".toString());
      } else {
         var var2: StringBuilder = new StringBuilder();
         var2.append("Coroutines dump ");
         var2.append(dateFormat.format(java.lang.Long.valueOf(System.currentTimeMillis())));
         var1.print(var2.toString());

         for (DebugProbesImpl.CoroutineOwner var7 : SequencesKt.sortedWith(
            SequencesKt.filter(CollectionsKt.asSequence(this.getCapturedCoroutines()), <unrepresentable>.INSTANCE),
            new Comparator() {
               @Override
               public final int compare(T var1, T var2) {
                  return ComparisonsKt.compareValues(
                     (var1 as DebugProbesImpl.CoroutineOwner).info.sequenceNumber, (var2 as DebugProbesImpl.CoroutineOwner).info.sequenceNumber
                  );
               }
            }
         )) {
            var var3: DebugCoroutineInfoImpl = var7.info;
            var var8: java.util.List = var7.info.lastObservedStackTrace$kotlinx_coroutines_core();
            var var4: DebugProbesImpl = INSTANCE;
            var var6: java.util.List = INSTANCE.enhanceStackTraceWithThreadDumpImpl(var3.getState$kotlinx_coroutines_core(), var3.lastObservedThread, var8);
            var var10: java.lang.String;
            if (var3.getState$kotlinx_coroutines_core() == "RUNNING" && var6 === var8) {
               var2 = new StringBuilder();
               var2.append(var3.getState$kotlinx_coroutines_core());
               var2.append(" (Last suspension stacktrace, not an actual stacktrace)");
               var10 = var2.toString();
            } else {
               var10 = var3.getState$kotlinx_coroutines_core();
            }

            var var9: StringBuilder = new StringBuilder();
            var9.append("\n\nCoroutine ");
            var9.append(var7.delegate);
            var9.append(", state: ");
            var9.append(var10);
            var1.print(var9.toString());
            if (var8.isEmpty()) {
               var2 = new StringBuilder();
               var2.append("\n\tat ");
               var2.append(ARTIFICIAL_FRAME);
               var1.print(var2.toString());
               var4.printStackTrace(var1, var3.getCreationStackTrace());
            } else {
               var4.printStackTrace(var1, var6);
            }
         }
      }
   }

   private fun enhanceStackTraceWithThreadDumpImpl(state: String, thread: Thread?, coroutineTrace: List<StackTraceElement>): List<StackTraceElement> {
      if (var1 == "RUNNING" && var2 != null) {
         label70:
         try {
            var var12: Result.Companion = Result.Companion;
            var var13: DebugProbesImpl = this;
            var11 = Result.constructor-impl(var2.getStackTrace());
         } catch (java.lang.Throwable var9) {
            var var15: Result.Companion = Result.Companion;
            var11 = Result.constructor-impl(ResultKt.createFailure(var9));
            break label70;
         }

         var var16: Any = var11;
         if (Result.isFailure-impl(var11)) {
            var16 = null;
         }

         var var14: Array<StackTraceElement> = var16 as StackTraceElement[];
         if (var16 as StackTraceElement[] == null) {
            return var3;
         } else {
            var var7: Int = var14.length;
            var var4: Int = 0;

            while (true) {
               if (var4 >= var7) {
                  var4 = -1;
                  break;
               }

               var var5: Boolean;
               if (var14[var4].getClassName() == "kotlin.coroutines.jvm.internal.BaseContinuationImpl"
                  && var14[var4].getMethodName() == "resumeWith"
                  && var14[var4].getFileName() == "ContinuationImpl.kt") {
                  var5 = true;
               } else {
                  var5 = false;
               }

               if (var5) {
                  break;
               }

               var4++;
            }

            var16 = this.findContinuationStartIndex(var4, var14, var3);
            var var8: Int = (((Pair)var16).component1() as java.lang.Number).intValue();
            var7 = (((Pair)var16).component2() as java.lang.Number).intValue();
            if (var8 == -1) {
               return var3;
            } else {
               var16 = new ArrayList(var3.size() + var4 - var8 - 1 - var7);

               for (int var21 = 0; var21 < var4 - var7; var21++) {
                  (var16 as java.util.Collection).add(var14[var21]);
               }

               var4 = var8 + 1;

               for (int var22 = var3.size(); var4 < var22; var4++) {
                  (var16 as java.util.Collection).add(var3.get(var4));
               }

               return var16 as java.util.List<StackTraceElement>;
            }
         }
      } else {
         return var3;
      }
   }

   private fun findContinuationStartIndex(indexOfResumeWith: Int, actualTrace: Array<StackTraceElement>, coroutineTrace: List<StackTraceElement>): Pair<
         Int,
         Int
      > {
      for (int var4 = 0; var4 < 3; var4++) {
         var var5: Int = INSTANCE.findIndexOfFrame(var1 - 1 - var4, var2, var3);
         if (var5 != -1) {
            return TuplesKt.to(var5, var4);
         }
      }

      return TuplesKt.to(-1, 0);
   }

   private fun findIndexOfFrame(frameIndex: Int, actualTrace: Array<StackTraceElement>, coroutineTrace: List<StackTraceElement>): Int {
      var var8: StackTraceElement = ArraysKt.getOrNull(var2, var1);
      var var5: Byte = -1;
      if (var8 == null) {
         return -1;
      } else {
         var var9: java.util.Iterator = var3.iterator();
         var1 = 0;

         var var4: Int;
         while (true) {
            var4 = var5;
            if (!var9.hasNext()) {
               break;
            }

            var var6: StackTraceElement = var9.next() as StackTraceElement;
            var var10: Boolean;
            if (var6.getFileName() == var8.getFileName() && var6.getClassName() == var8.getClassName() && var6.getMethodName() == var8.getMethodName()) {
               var10 = true;
            } else {
               var10 = false;
            }

            if (var10) {
               var4 = var1;
               break;
            }

            var1++;
         }

         return var4;
      }
   }

   private fun getDynamicAttach(): ((Boolean) -> Unit)? {
      var var5: Any;
      label15:
      try {
         var5 = Result.Companion;
         var5 = this;
         var5 = Class.forName("kotlinx.coroutines.debug.internal.ByteBuddyDynamicAttach").getConstructors()[0].newInstance();
         var5 = Result.constructor-impl(TypeIntrinsics.beforeCheckcastToFunctionOfArity(var5, 1) as Function1);
      } catch (java.lang.Throwable var3) {
         var5 = Result.Companion;
         var5 = Result.constructor-impl(ResultKt.createFailure(var3));
         break label15;
      }

      var var2: Any = var5;
      if (Result.isFailure-impl(var5)) {
         var2 = null;
      }

      return var2 as Function1<java.lang.Boolean, Unit>;
   }

   private fun kotlinx.coroutines.debug.internal.DebugProbesImpl.CoroutineOwner<*>.isFinished(): Boolean {
      var var2: CoroutineContext = var1.info.getContext();
      if (var2 != null) {
         var var3: Job = var2.get(Job.Key);
         if (var3 != null) {
            if (!var3.isCompleted()) {
               return false;
            }

            capturedCoroutinesMap.remove(var1);
            return true;
         }
      }

      return false;
   }

   private fun Continuation<*>.owner(): kotlinx.coroutines.debug.internal.DebugProbesImpl.CoroutineOwner<*>? {
      var var2: Boolean = var1 is CoroutineStackFrame;
      var var3: DebugProbesImpl.CoroutineOwner = null;
      var var4: CoroutineStackFrame;
      if (var2) {
         var4 = var1 as CoroutineStackFrame;
      } else {
         var4 = null;
      }

      if (var4 != null) {
         var3 = this.owner(var4);
      }

      return var3;
   }

   private tailrec fun CoroutineStackFrame.owner(): kotlinx.coroutines.debug.internal.DebugProbesImpl.CoroutineOwner<*>? {
      while (true) {
         var var2: DebugProbesImpl.CoroutineOwner;
         if (var1 is DebugProbesImpl.CoroutineOwner) {
            var2 = var1 as DebugProbesImpl.CoroutineOwner;
         } else {
            var1 = var1.getCallerFrame();
            if (var1 != null) {
               continue;
            }

            var2 = null;
         }

         return var2;
      }
   }

   private fun printStackTrace(out: PrintStream, frames: List<StackTraceElement>) {
      for (StackTraceElement var3 : var2) {
         var var5: StringBuilder = new StringBuilder();
         var5.append("\n\tat ");
         var5.append(var3);
         var1.print(var5.toString());
      }
   }

   private fun probeCoroutineCompleted(owner: kotlinx.coroutines.debug.internal.DebugProbesImpl.CoroutineOwner<*>) {
      capturedCoroutinesMap.remove(var1);
      var var2: CoroutineStackFrame = var1.info.getLastObservedFrame$kotlinx_coroutines_core();
      if (var2 != null) {
         var var3: CoroutineStackFrame = this.realCaller(var2);
         if (var3 != null) {
            callerInfoCache.remove(var3);
         }
      }
   }

   private tailrec fun CoroutineStackFrame.realCaller(): CoroutineStackFrame? {
      var var2: CoroutineStackFrame;
      do {
         var2 = var1.getCallerFrame();
         if (var2 == null) {
            return null;
         }

         var1 = var2;
      } while (var2.getStackTraceElement() == null);

      return var2;
   }

   private fun <T : Throwable> sanitizeStackTrace(throwable: T): List<StackTraceElement> {
      var var9: Array<StackTraceElement> = var1.getStackTrace();
      var var6: Int = var9.length;
      var var4: Int = var9.length - 1;
      var var10: Int = -1;
      if (var4 >= 0) {
         var10 = var4;

         while (true) {
            var4 = var10 - 1;
            if (var9[var10].getClassName() == "kotlin.coroutines.jvm.internal.DebugProbesKt") {
               break;
            }

            if (var4 < 0) {
               var10 = -1;
               break;
            }

            var10 = var4;
         }
      }

      var var13: Int = var10 + 1;
      if (!sanitizeStackTraces) {
         var4 = var6 - var13;
         var var18: ArrayList = new ArrayList(var6 - var13);

         for (int var12 = 0; var12 < var4; var12++) {
            var18.add(var9[var12 + var13]);
         }

         return var18;
      } else {
         var var7: ArrayList = new ArrayList(var6 - var13 + 1);
         var10 = var13;

         while (var10 < var6) {
            if (this.isInternalMethod(var9[var10])) {
               var var8: java.util.Collection = var7;
               var7.add(var9[var10]);
               var13 = var10 + 1;

               while (var13 < var6 && this.isInternalMethod(var9[var13])) {
                  var13++;
               }

               var var5: Int = var13 - 1;
               var4 = var13 - 1;

               while (var4 > var10 && var9[var4].getFileName() == null) {
                  var4--;
               }

               if (var4 > var10 && var4 < var5) {
                  var8.add(var9[var4]);
               }

               var8.add(var9[var5]);
               var10 = var13;
            } else {
               var7.add(var9[var10]);
               var10++;
            }
         }

         return var7;
      }
   }

   private fun startWeakRefCleanerThread() {
      weakRefCleanerThread = ThreadsKt.thread$default(false, true, null, "Coroutines Debugger Cleaner", 0, <unrepresentable>.INSTANCE, 21, null);
   }

   private fun stopWeakRefCleanerThread() {
      var var1: Thread = weakRefCleanerThread;
      if (weakRefCleanerThread != null) {
         weakRefCleanerThread = null;
         var1.interrupt();
         var1.join();
      }
   }

   private fun List<StackTraceElement>.toStackTraceFrame(): StackTraceFrame {
      var var2: Boolean = var1.isEmpty();
      var var3: StackTraceFrame = null;
      if (!var2) {
         var var5: java.util.ListIterator = var1.listIterator(var1.size());
         var var6: StackTraceFrame = null;

         while (true) {
            var3 = var6;
            if (!var5.hasPrevious()) {
               break;
            }

            var6 = new StackTraceFrame(var6, var5.previous() as StackTraceElement);
         }
      }

      return new StackTraceFrame(var3, ARTIFICIAL_FRAME);
   }

   private fun Any.toStringRepr(): String {
      return DebugProbesImplKt.access$repr(var1.toString());
   }

   private fun updateRunningState(frame: CoroutineStackFrame, state: String) {
      if (this.isInstalled$kotlinx_coroutines_debug()) {
         var var8: ConcurrentWeakMap = callerInfoCache;
         var var5: DebugCoroutineInfoImpl = callerInfoCache.remove(var1);
         var var3: Boolean;
         if (var5 != null) {
            var3 = false;
         } else {
            var var10: DebugProbesImpl.CoroutineOwner = this.owner(var1);
            if (var10 == null) {
               return;
            }

            var var7: DebugCoroutineInfoImpl = var10.info;
            if (var10.info == null) {
               return;
            }

            var var11: CoroutineStackFrame = var10.info.getLastObservedFrame$kotlinx_coroutines_core();
            var var6: CoroutineStackFrame;
            if (var11 != null) {
               var6 = this.realCaller(var11);
            } else {
               var6 = null;
            }

            var5 = var7;
            var3 = true;
            if (var6 != null) {
               var8.remove(var6);
               var3 = true;
               var5 = var7;
            }
         }

         var5.updateState$kotlinx_coroutines_core(var2, var1 as Continuation<?>, var3);
         var1 = this.realCaller(var1);
         if (var1 != null) {
            var8.put(var1, var5);
         }
      }
   }

   private fun updateState(frame: Continuation<*>, state: String) {
      if (this.isInstalled$kotlinx_coroutines_debug()) {
         if (!ignoreCoroutinesWithEmptyContext || var1.getContext() != EmptyCoroutineContext.INSTANCE) {
            if (var2 == "RUNNING") {
               var var4: CoroutineStackFrame;
               if (var1 is CoroutineStackFrame) {
                  var4 = var1 as CoroutineStackFrame;
               } else {
                  var4 = null;
               }

               if (var4 != null) {
                  this.updateRunningState(var4, var2);
               }
            } else {
               var var3: DebugProbesImpl.CoroutineOwner = this.owner(var1);
               if (var3 != null) {
                  this.updateState(var3, var1, var2);
               }
            }
         }
      }
   }

   private fun updateState(owner: kotlinx.coroutines.debug.internal.DebugProbesImpl.CoroutineOwner<*>, frame: Continuation<*>, state: String) {
      if (this.isInstalled$kotlinx_coroutines_debug()) {
         var1.info.updateState$kotlinx_coroutines_core(var3, var2, true);
      }
   }

   internal fun dumpCoroutines(out: PrintStream) {
      label13: {
         synchronized (var1){} // $VF: monitorenter 

         try {
            INSTANCE.dumpCoroutinesSynchronized(var1);
         } catch (java.lang.Throwable var3) {
            // $VF: monitorexit
         }

         // $VF: monitorexit
      }
   }

   public fun dumpCoroutinesInfo(): List<DebugCoroutineInfo> {
      if (this.isInstalled$kotlinx_coroutines_debug()) {
         return SequencesKt.toList(
            SequencesKt.mapNotNull(
               SequencesKt.sortedWith(
                  CollectionsKt.asSequence(this.getCapturedCoroutines()),
                  new Comparator() {
                     @Override
                     public final int compare(T var1, T var2) {
                        return ComparisonsKt.compareValues(
                           (var1 as DebugProbesImpl.CoroutineOwner).info.sequenceNumber, (var2 as DebugProbesImpl.CoroutineOwner).info.sequenceNumber
                        );
                     }
                  }
               ),
               (new Function1<DebugProbesImpl.CoroutineOwner<?>, DebugCoroutineInfo>() {
                  {
                     super(1);
                  }

                  public final DebugCoroutineInfo invoke(DebugProbesImpl.CoroutineOwner<?> var1) {
                     var var2: Boolean = DebugProbesImpl.access$isFinished(DebugProbesImpl.INSTANCE, var1);
                     var var3: DebugCoroutineInfo = null;
                     if (!var2) {
                        var var4: CoroutineContext = var1.info.getContext();
                        if (var4 != null) {
                           var3 = new DebugCoroutineInfo(var1.info, var4);
                        }
                     }

                     return var3;
                  }
               }) as Function1<? super DebugProbesImpl.CoroutineOwner<?>, ? extends DebugCoroutineInfo>
            )
         );
      } else {
         throw new IllegalStateException("Debug probes are not installed".toString());
      }
   }

   public fun dumpCoroutinesInfoAsJsonAndReferences(): Array<Any> {
      var var8: java.util.List = this.dumpCoroutinesInfo();
      var var1: Int = var8.size();
      var var6: ArrayList = new ArrayList(var1);
      var var5: ArrayList = new ArrayList(var1);
      var var7: ArrayList = new ArrayList(var1);

      for (DebugCoroutineInfo var10 : var8) {
         var var11: CoroutineContext;
         var var14: java.lang.String;
         label26: {
            var11 = var10.getContext();
            var var2: CoroutineName = var11.get(CoroutineName.Key);
            if (var2 != null) {
               var14 = var2.getName();
               if (var14 != null) {
                  var14 = this.toStringRepr(var14);
                  break label26;
               }
            }

            var14 = null;
         }

         var var3: CoroutineDispatcher = var11.get(CoroutineDispatcher.Key);
         var var17: java.lang.String;
         if (var3 != null) {
            var17 = this.toStringRepr(var3);
         } else {
            var17 = null;
         }

         var var12: StringBuilder = new StringBuilder();
         var12.append("\n                {\n                    \"name\": ");
         var12.append(var14);
         var12.append(",\n                    \"id\": ");
         var var18: CoroutineId = var11.get(CoroutineId.Key);
         var var15: java.lang.Long = null;
         if (var18 != null) {
            var15 = var18.getId();
         }

         var12.append(var15);
         var12.append(",\n                    \"dispatcher\": ");
         var12.append(var17);
         var12.append(",\n                    \"sequenceNumber\": ");
         var12.append(var10.getSequenceNumber());
         var12.append(",\n                    \"state\": \"");
         var12.append(var10.getState());
         var12.append("\"\n                } \n                ");
         var7.add(StringsKt.trimIndent(var12.toString()));
         var5.add(var10.getLastObservedFrame());
         var6.add(var10.getLastObservedThread());
      }

      var var16: StringBuilder = new StringBuilder();
      var16.append('[');
      var16.append(CollectionsKt.joinToString$default(var7, null, null, null, 0, null, null, 63, null));
      var16.append(']');
      return new Object[]{var16.toString(), var6.toArray(new Thread[0]), var5.toArray(new CoroutineStackFrame[0]), var8.toArray(new DebugCoroutineInfo[0])};
   }

   public fun dumpDebuggerInfo(): List<DebuggerInfo> {
      if (this.isInstalled$kotlinx_coroutines_debug()) {
         return SequencesKt.toList(
            SequencesKt.mapNotNull(
               SequencesKt.sortedWith(
                  CollectionsKt.asSequence(this.getCapturedCoroutines()),
                  new Comparator() {
                     @Override
                     public final int compare(T var1, T var2) {
                        return ComparisonsKt.compareValues(
                           (var1 as DebugProbesImpl.CoroutineOwner).info.sequenceNumber, (var2 as DebugProbesImpl.CoroutineOwner).info.sequenceNumber
                        );
                     }
                  }
               ),
               (new Function1<DebugProbesImpl.CoroutineOwner<?>, DebuggerInfo>() {
                  {
                     super(1);
                  }

                  public final DebuggerInfo invoke(DebugProbesImpl.CoroutineOwner<?> var1) {
                     var var2: Boolean = DebugProbesImpl.access$isFinished(DebugProbesImpl.INSTANCE, var1);
                     var var3: DebuggerInfo = null;
                     if (!var2) {
                        var var4: CoroutineContext = var1.info.getContext();
                        if (var4 != null) {
                           var3 = new DebuggerInfo(var1.info, var4);
                        }
                     }

                     return var3;
                  }
               }) as Function1<? super DebugProbesImpl.CoroutineOwner<?>, ? extends DebuggerInfo>
            )
         );
      } else {
         throw new IllegalStateException("Debug probes are not installed".toString());
      }
   }

   public fun enhanceStackTraceWithThreadDump(info: DebugCoroutineInfo, coroutineTrace: List<StackTraceElement>): List<StackTraceElement> {
      return this.enhanceStackTraceWithThreadDumpImpl(var1.getState(), var1.getLastObservedThread(), var2);
   }

   public fun enhanceStackTraceWithThreadDumpAsJson(info: DebugCoroutineInfo): String {
      var var6: java.util.List = this.enhanceStackTraceWithThreadDump(var1, var1.lastObservedStackTrace());
      var var2: java.util.List = new ArrayList();

      for (StackTraceElement var5 : var6) {
         var var3: StringBuilder = new StringBuilder();
         var3.append("\n                {\n                    \"declaringClass\": \"");
         var3.append(var5.getClassName());
         var3.append("\",\n                    \"methodName\": \"");
         var3.append(var5.getMethodName());
         var3.append("\",\n                    \"fileName\": ");
         var var7: java.lang.String = var5.getFileName();
         var var8: java.lang.String;
         if (var7 != null) {
            var8 = this.toStringRepr(var7);
         } else {
            var8 = null;
         }

         var3.append(var8);
         var3.append(",\n                    \"lineNumber\": ");
         var3.append(var5.getLineNumber());
         var3.append("\n                }\n                ");
         var2.add(StringsKt.trimIndent(var3.toString()));
      }

      var var9: StringBuilder = new StringBuilder();
      var9.append('[');
      var9.append(CollectionsKt.joinToString$default(var2, null, null, null, 0, null, null, 63, null));
      var9.append(']');
      return var9.toString();
   }

   internal fun hierarchyToString(job: Job): String {
      if (!this.isInstalled$kotlinx_coroutines_debug()) {
         throw new IllegalStateException("Debug probes are not installed".toString());
      } else {
         var var4: java.lang.Iterable = this.getCapturedCoroutines();
         var var3: java.util.Collection = new ArrayList();

         for (var4 : var4) {
            var var2: Boolean;
            if ((var4 as DebugProbesImpl.CoroutineOwner).delegate.getContext().get(Job.Key) != null) {
               var2 = true;
            } else {
               var2 = false;
            }

            if (var2) {
               var3.add(var4);
            }
         }

         var4 = var3 as java.util.List;
         var var7: java.util.Map = new LinkedHashMap(
            RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(var3 as java.util.List, 10)), 16)
         );

         for (DebugProbesImpl.CoroutineOwner var10 : var4) {
            var7.put(JobKt.getJob(var10.delegate.getContext()), var10.info);
         }

         var var11: StringBuilder = new StringBuilder();
         INSTANCE.build(var1, var7, var11, "");
         var var6: java.lang.String = var11.toString();
         return var6;
      }
   }

   internal fun install() {
      if (DebugProbesImpl.Installations$kotlinx$VolatileWrapper.access$getInstallations$FU$p().incrementAndGet(installations$kotlinx$VolatileWrapper) <= 1) {
         this.startWeakRefCleanerThread();
         if (!AgentInstallationType.INSTANCE.isInstalledStatically$kotlinx_coroutines_core()) {
            if (dynamicAttach != null) {
               dynamicAttach.invoke(true);
            }
         }
      }
   }

   internal fun <T> probeCoroutineCreated(completion: Continuation<T>): Continuation<T> {
      if (!this.isInstalled$kotlinx_coroutines_debug()) {
         return var1;
      } else if (ignoreCoroutinesWithEmptyContext && var1.getContext() === EmptyCoroutineContext.INSTANCE) {
         return var1;
      } else if (this.owner(var1) != null) {
         return var1;
      } else {
         var var2: StackTraceFrame;
         if (enableCreationStackTraces) {
            var2 = this.toStackTraceFrame(this.sanitizeStackTrace(new Exception()));
         } else {
            var2 = null;
         }

         return this.createOwner(var1, var2);
      }
   }

   internal fun probeCoroutineResumed(frame: Continuation<*>) {
      this.updateState(var1, "RUNNING");
   }

   internal fun probeCoroutineSuspended(frame: Continuation<*>) {
      this.updateState(var1, "SUSPENDED");
   }

   internal fun uninstall() {
      if (this.isInstalled$kotlinx_coroutines_debug()) {
         if (DebugProbesImpl.Installations$kotlinx$VolatileWrapper.access$getInstallations$FU$p().decrementAndGet(installations$kotlinx$VolatileWrapper) == 0) {
            this.stopWeakRefCleanerThread();
            capturedCoroutinesMap.clear();
            callerInfoCache.clear();
            if (!AgentInstallationType.INSTANCE.isInstalledStatically$kotlinx_coroutines_core()) {
               if (dynamicAttach != null) {
                  dynamicAttach.invoke(false);
               }
            }
         }
      } else {
         throw new IllegalStateException("Agent was not installed".toString());
      }
   }

   class CoroutineOwner<T> internal constructor(delegate: Continuation<Any>, info: DebugCoroutineInfoImpl) : Continuation<T>, CoroutineStackFrame {
      public open val callerFrame: CoroutineStackFrame?
         public open get() {
            var var1: StackTraceFrame = this.getFrame();
            var var2: CoroutineStackFrame;
            if (var1 != null) {
               var2 = var1.getCallerFrame();
            } else {
               var2 = null;
            }

            return var2;
         }

      public open val context: CoroutineContext
      internal final val delegate: Continuation<Any>
      private final val frame: StackTraceFrame?
         private final get() {
            return this.info.getCreationStackBottom$kotlinx_coroutines_core();
         }

      public final val info: DebugCoroutineInfoImpl

      init {
         this.delegate = var1;
         this.info = var2;
      }

      public override fun getStackTraceElement(): StackTraceElement? {
         var var1: StackTraceFrame = this.getFrame();
         var var2: StackTraceElement;
         if (var1 != null) {
            var2 = var1.getStackTraceElement();
         } else {
            var2 = null;
         }

         return var2;
      }

      public override fun resumeWith(result: Result<Any>) {
         DebugProbesImpl.access$probeCoroutineCompleted(DebugProbesImpl.INSTANCE, this);
         this.delegate.resumeWith(var1);
      }

      public override fun toString(): String {
         return this.delegate.toString();
      }
   }

   // $VF: Class flags could not be determined
   internal class `Installations$kotlinx$VolatileWrapper` {
      @JvmStatic
      private AtomicIntegerFieldUpdater installations$FU = AtomicIntegerFieldUpdater.newUpdater(
         DebugProbesImpl.Installations$kotlinx$VolatileWrapper.class, "installations"
      );
      @Volatile
      @Volatile
      private int installations;

      fun `Installations$kotlinx$VolatileWrapper`() {
      }
   }

   // $VF: Class flags could not be determined
   internal class `SequenceNumber$kotlinx$VolatileWrapper` {
      @JvmStatic
      private AtomicLongFieldUpdater sequenceNumber$FU = AtomicLongFieldUpdater.newUpdater(
         DebugProbesImpl.SequenceNumber$kotlinx$VolatileWrapper.class, "sequenceNumber"
      );
      @Volatile
      @Volatile
      private long sequenceNumber;

      fun `SequenceNumber$kotlinx$VolatileWrapper`() {
      }
   }
}
