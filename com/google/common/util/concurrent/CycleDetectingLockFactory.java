package com.google.common.util.concurrent;

import com.google.common.base.MoreObjects;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Lists;
import com.google.common.collect.MapMaker;
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock.ReadLock;
import java.util.concurrent.locks.ReentrantReadWriteLock.WriteLock;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
public class CycleDetectingLockFactory {
   private static final ThreadLocal<ArrayList<CycleDetectingLockFactory.LockGraphNode>> acquiredLocks = new ThreadLocal<ArrayList<CycleDetectingLockFactory.LockGraphNode>>() {
      protected ArrayList<CycleDetectingLockFactory.LockGraphNode> initialValue() {
         return Lists.newArrayListWithCapacity(3);
      }
   };
   private static final ConcurrentMap<Class<? extends Enum<?>>, Map<? extends Enum<?>, CycleDetectingLockFactory.LockGraphNode>> lockGraphNodesPerType = new MapMaker()
      .weakKeys()
      .makeMap();
   private static final Logger logger = Logger.getLogger(CycleDetectingLockFactory.class.getName());
   final CycleDetectingLockFactory.Policy policy;

   private CycleDetectingLockFactory(CycleDetectingLockFactory.Policy var1) {
      this.policy = Preconditions.checkNotNull(var1);
   }

   private void aboutToAcquire(CycleDetectingLockFactory.CycleDetectingLock var1) {
      if (!var1.isAcquiredByCurrentThread()) {
         ArrayList var2 = acquiredLocks.get();
         CycleDetectingLockFactory.LockGraphNode var3 = var1.getLockGraphNode();
         var3.checkAcquiredLocks(this.policy, var2);
         var2.add(var3);
      }
   }

   static <E extends Enum<E>> Map<E, CycleDetectingLockFactory.LockGraphNode> createNodes(Class<E> var0) {
      EnumMap var5 = Maps.newEnumMap(var0);
      Enum[] var8 = (Enum[])var0.getEnumConstants();
      int var4 = var8.length;
      ArrayList var9 = Lists.newArrayListWithCapacity(var4);
      int var2 = var8.length;
      byte var3 = 0;

      for (int var1 = 0; var1 < var2; var1++) {
         Enum var6 = var8[var1];
         CycleDetectingLockFactory.LockGraphNode var7 = new CycleDetectingLockFactory.LockGraphNode(getLockName(var6));
         var9.add(var7);
         var5.put(var6, var7);
      }

      int var10 = 1;

      while (true) {
         var2 = var3;
         if (var10 >= var4) {
            while (var2 < var4 - 1) {
               CycleDetectingLockFactory.LockGraphNode var12 = (CycleDetectingLockFactory.LockGraphNode)var9.get(var2);
               CycleDetectingLockFactory.Policies var13 = CycleDetectingLockFactory.Policies.DISABLED;
               var12.checkAcquiredLocks(var13, var9.subList(++var2, var4));
            }

            return Collections.unmodifiableMap(var5);
         }

         ((CycleDetectingLockFactory.LockGraphNode)var9.get(var10)).checkAcquiredLocks(CycleDetectingLockFactory.Policies.THROW, var9.subList(0, var10));
         var10++;
      }
   }

   private static String getLockName(Enum<?> var0) {
      String var1 = var0.getDeclaringClass().getSimpleName();
      String var3 = var0.name();
      StringBuilder var2 = new StringBuilder(String.valueOf(var1).length() + 1 + String.valueOf(var3).length());
      var2.append(var1);
      var2.append(".");
      var2.append(var3);
      return var2.toString();
   }

   private static <E extends Enum<E>> Map<? extends E, CycleDetectingLockFactory.LockGraphNode> getOrCreateNodes(Class<E> var0) {
      ConcurrentMap var1 = lockGraphNodesPerType;
      Map var2 = (Map)var1.get(var0);
      if (var2 != null) {
         return var2;
      } else {
         var2 = createNodes(var0);
         return MoreObjects.firstNonNull(var1.putIfAbsent(var0, var2), var2);
      }
   }

   private static void lockStateChanged(CycleDetectingLockFactory.CycleDetectingLock var0) {
      if (!var0.isAcquiredByCurrentThread()) {
         ArrayList var2 = acquiredLocks.get();
         CycleDetectingLockFactory.LockGraphNode var3 = var0.getLockGraphNode();

         for (int var1 = var2.size() - 1; var1 >= 0; var1--) {
            if (var2.get(var1) == var3) {
               var2.remove(var1);
               break;
            }
         }
      }
   }

   public static CycleDetectingLockFactory newInstance(CycleDetectingLockFactory.Policy var0) {
      return new CycleDetectingLockFactory(var0);
   }

   public static <E extends Enum<E>> CycleDetectingLockFactory.WithExplicitOrdering<E> newInstanceWithExplicitOrdering(
      Class<E> var0, CycleDetectingLockFactory.Policy var1
   ) {
      Preconditions.checkNotNull(var0);
      Preconditions.checkNotNull(var1);
      return new CycleDetectingLockFactory.WithExplicitOrdering<>(var1, (Map<E, CycleDetectingLockFactory.LockGraphNode>)getOrCreateNodes(var0));
   }

   public ReentrantLock newReentrantLock(String var1) {
      return this.newReentrantLock(var1, false);
   }

   public ReentrantLock newReentrantLock(String var1, boolean var2) {
      Object var3;
      if (this.policy == CycleDetectingLockFactory.Policies.DISABLED) {
         var3 = new ReentrantLock(var2);
      } else {
         var3 = new CycleDetectingLockFactory.CycleDetectingReentrantLock(this, new CycleDetectingLockFactory.LockGraphNode(var1), var2);
      }

      return (ReentrantLock)var3;
   }

   public ReentrantReadWriteLock newReentrantReadWriteLock(String var1) {
      return this.newReentrantReadWriteLock(var1, false);
   }

   public ReentrantReadWriteLock newReentrantReadWriteLock(String var1, boolean var2) {
      Object var3;
      if (this.policy == CycleDetectingLockFactory.Policies.DISABLED) {
         var3 = new ReentrantReadWriteLock(var2);
      } else {
         var3 = new CycleDetectingLockFactory.CycleDetectingReentrantReadWriteLock(this, new CycleDetectingLockFactory.LockGraphNode(var1), var2);
      }

      return (ReentrantReadWriteLock)var3;
   }

   private interface CycleDetectingLock {
      CycleDetectingLockFactory.LockGraphNode getLockGraphNode();

      boolean isAcquiredByCurrentThread();
   }

   final class CycleDetectingReentrantLock extends ReentrantLock implements CycleDetectingLockFactory.CycleDetectingLock {
      private final CycleDetectingLockFactory.LockGraphNode lockGraphNode;
      final CycleDetectingLockFactory this$0;

      private CycleDetectingReentrantLock(CycleDetectingLockFactory var1, CycleDetectingLockFactory.LockGraphNode var2, boolean var3) {
         super(var3);
         this.this$0 = var1;
         this.lockGraphNode = Preconditions.checkNotNull(var2);
      }

      @Override
      public CycleDetectingLockFactory.LockGraphNode getLockGraphNode() {
         return this.lockGraphNode;
      }

      @Override
      public boolean isAcquiredByCurrentThread() {
         return this.isHeldByCurrentThread();
      }

      @Override
      public void lock() {
         this.this$0.aboutToAcquire(this);

         try {
            super.lock();
         } finally {
            CycleDetectingLockFactory.lockStateChanged(this);
         }
      }

      @Override
      public void lockInterruptibly() throws InterruptedException {
         this.this$0.aboutToAcquire(this);

         try {
            super.lockInterruptibly();
         } finally {
            CycleDetectingLockFactory.lockStateChanged(this);
         }
      }

      @Override
      public boolean tryLock() {
         this.this$0.aboutToAcquire(this);

         boolean var1;
         try {
            var1 = super.tryLock();
         } finally {
            CycleDetectingLockFactory.lockStateChanged(this);
         }

         return var1;
      }

      @Override
      public boolean tryLock(long var1, TimeUnit var3) throws InterruptedException {
         this.this$0.aboutToAcquire(this);

         boolean var4;
         try {
            var4 = super.tryLock(var1, var3);
         } finally {
            CycleDetectingLockFactory.lockStateChanged(this);
         }

         return var4;
      }

      @Override
      public void unlock() {
         try {
            super.unlock();
         } finally {
            CycleDetectingLockFactory.lockStateChanged(this);
         }
      }
   }

   private class CycleDetectingReentrantReadLock extends ReadLock {
      final CycleDetectingLockFactory.CycleDetectingReentrantReadWriteLock readWriteLock;
      final CycleDetectingLockFactory this$0;

      CycleDetectingReentrantReadLock(CycleDetectingLockFactory var1, CycleDetectingLockFactory.CycleDetectingReentrantReadWriteLock var2) {
         super(var2);
         this.this$0 = var1;
         this.readWriteLock = var2;
      }

      @Override
      public void lock() {
         this.this$0.aboutToAcquire(this.readWriteLock);

         try {
            super.lock();
         } finally {
            CycleDetectingLockFactory.lockStateChanged(this.readWriteLock);
         }
      }

      @Override
      public void lockInterruptibly() throws InterruptedException {
         this.this$0.aboutToAcquire(this.readWriteLock);

         try {
            super.lockInterruptibly();
         } finally {
            CycleDetectingLockFactory.lockStateChanged(this.readWriteLock);
         }
      }

      @Override
      public boolean tryLock() {
         this.this$0.aboutToAcquire(this.readWriteLock);

         boolean var1;
         try {
            var1 = super.tryLock();
         } finally {
            CycleDetectingLockFactory.lockStateChanged(this.readWriteLock);
         }

         return var1;
      }

      @Override
      public boolean tryLock(long var1, TimeUnit var3) throws InterruptedException {
         this.this$0.aboutToAcquire(this.readWriteLock);

         boolean var4;
         try {
            var4 = super.tryLock(var1, var3);
         } finally {
            CycleDetectingLockFactory.lockStateChanged(this.readWriteLock);
         }

         return var4;
      }

      @Override
      public void unlock() {
         try {
            super.unlock();
         } finally {
            CycleDetectingLockFactory.lockStateChanged(this.readWriteLock);
         }
      }
   }

   final class CycleDetectingReentrantReadWriteLock extends ReentrantReadWriteLock implements CycleDetectingLockFactory.CycleDetectingLock {
      private final CycleDetectingLockFactory.LockGraphNode lockGraphNode;
      private final CycleDetectingLockFactory.CycleDetectingReentrantReadLock readLock;
      private final CycleDetectingLockFactory.CycleDetectingReentrantWriteLock writeLock;

      private CycleDetectingReentrantReadWriteLock(CycleDetectingLockFactory var1, CycleDetectingLockFactory.LockGraphNode var2, boolean var3) {
         super(var3);
         this.readLock = var1.new CycleDetectingReentrantReadLock(var1, this);
         this.writeLock = var1.new CycleDetectingReentrantWriteLock(var1, this);
         this.lockGraphNode = Preconditions.checkNotNull(var2);
      }

      @Override
      public CycleDetectingLockFactory.LockGraphNode getLockGraphNode() {
         return this.lockGraphNode;
      }

      @Override
      public boolean isAcquiredByCurrentThread() {
         boolean var1;
         if (!this.isWriteLockedByCurrentThread() && this.getReadHoldCount() <= 0) {
            var1 = false;
         } else {
            var1 = true;
         }

         return var1;
      }

      @Override
      public ReadLock readLock() {
         return this.readLock;
      }

      @Override
      public WriteLock writeLock() {
         return this.writeLock;
      }
   }

   private class CycleDetectingReentrantWriteLock extends WriteLock {
      final CycleDetectingLockFactory.CycleDetectingReentrantReadWriteLock readWriteLock;
      final CycleDetectingLockFactory this$0;

      CycleDetectingReentrantWriteLock(CycleDetectingLockFactory var1, CycleDetectingLockFactory.CycleDetectingReentrantReadWriteLock var2) {
         super(var2);
         this.this$0 = var1;
         this.readWriteLock = var2;
      }

      @Override
      public void lock() {
         this.this$0.aboutToAcquire(this.readWriteLock);

         try {
            super.lock();
         } finally {
            CycleDetectingLockFactory.lockStateChanged(this.readWriteLock);
         }
      }

      @Override
      public void lockInterruptibly() throws InterruptedException {
         this.this$0.aboutToAcquire(this.readWriteLock);

         try {
            super.lockInterruptibly();
         } finally {
            CycleDetectingLockFactory.lockStateChanged(this.readWriteLock);
         }
      }

      @Override
      public boolean tryLock() {
         this.this$0.aboutToAcquire(this.readWriteLock);

         boolean var1;
         try {
            var1 = super.tryLock();
         } finally {
            CycleDetectingLockFactory.lockStateChanged(this.readWriteLock);
         }

         return var1;
      }

      @Override
      public boolean tryLock(long var1, TimeUnit var3) throws InterruptedException {
         this.this$0.aboutToAcquire(this.readWriteLock);

         boolean var4;
         try {
            var4 = super.tryLock(var1, var3);
         } finally {
            CycleDetectingLockFactory.lockStateChanged(this.readWriteLock);
         }

         return var4;
      }

      @Override
      public void unlock() {
         try {
            super.unlock();
         } finally {
            CycleDetectingLockFactory.lockStateChanged(this.readWriteLock);
         }
      }
   }

   private static class ExampleStackTrace extends IllegalStateException {
      static final StackTraceElement[] EMPTY_STACK_TRACE = new StackTraceElement[0];
      static final ImmutableSet<String> EXCLUDED_CLASS_NAMES = ImmutableSet.of(
         CycleDetectingLockFactory.class.getName(),
         CycleDetectingLockFactory.ExampleStackTrace.class.getName(),
         CycleDetectingLockFactory.LockGraphNode.class.getName()
      );

      ExampleStackTrace(CycleDetectingLockFactory.LockGraphNode var1, CycleDetectingLockFactory.LockGraphNode var2) {
         String var6 = var1.getLockName();
         String var5 = var2.getLockName();
         StringBuilder var8 = new StringBuilder(String.valueOf(var6).length() + 4 + String.valueOf(var5).length());
         var8.append(var6);
         var8.append(" -> ");
         var8.append(var5);
         super(var8.toString());
         StackTraceElement[] var7 = this.getStackTrace();
         int var4 = var7.length;

         for (int var3 = 0; var3 < var4; var3++) {
            if (CycleDetectingLockFactory.WithExplicitOrdering.class.getName().equals(var7[var3].getClassName())) {
               this.setStackTrace(EMPTY_STACK_TRACE);
               break;
            }

            if (!EXCLUDED_CLASS_NAMES.contains(var7[var3].getClassName())) {
               this.setStackTrace(Arrays.copyOfRange(var7, var3, var4));
               break;
            }
         }
      }
   }

   private static class LockGraphNode {
      final Map<CycleDetectingLockFactory.LockGraphNode, CycleDetectingLockFactory.ExampleStackTrace> allowedPriorLocks = new MapMaker().weakKeys().makeMap();
      final Map<CycleDetectingLockFactory.LockGraphNode, CycleDetectingLockFactory.PotentialDeadlockException> disallowedPriorLocks = new MapMaker()
         .weakKeys()
         .makeMap();
      final String lockName;

      LockGraphNode(String var1) {
         this.lockName = Preconditions.checkNotNull(var1);
      }

      @CheckForNull
      private CycleDetectingLockFactory.ExampleStackTrace findPathTo(
         CycleDetectingLockFactory.LockGraphNode var1, Set<CycleDetectingLockFactory.LockGraphNode> var2
      ) {
         if (!var2.add(this)) {
            return null;
         } else {
            CycleDetectingLockFactory.ExampleStackTrace var3 = this.allowedPriorLocks.get(var1);
            if (var3 != null) {
               return var3;
            } else {
               for (Entry var4 : this.allowedPriorLocks.entrySet()) {
                  CycleDetectingLockFactory.LockGraphNode var6 = (CycleDetectingLockFactory.LockGraphNode)var4.getKey();
                  var3 = var6.findPathTo(var1, var2);
                  if (var3 != null) {
                     CycleDetectingLockFactory.ExampleStackTrace var7 = new CycleDetectingLockFactory.ExampleStackTrace(var6, this);
                     var7.setStackTrace(((CycleDetectingLockFactory.ExampleStackTrace)var4.getValue()).getStackTrace());
                     var7.initCause(var3);
                     return var7;
                  }
               }

               return null;
            }
         }
      }

      void checkAcquiredLock(CycleDetectingLockFactory.Policy var1, CycleDetectingLockFactory.LockGraphNode var2) {
         boolean var3;
         if (this != var2) {
            var3 = true;
         } else {
            var3 = false;
         }

         Preconditions.checkState(var3, "Attempted to acquire multiple locks with the same rank %s", var2.getLockName());
         if (!this.allowedPriorLocks.containsKey(var2)) {
            CycleDetectingLockFactory.PotentialDeadlockException var4 = this.disallowedPriorLocks.get(var2);
            if (var4 != null) {
               var1.handlePotentialDeadlock(new CycleDetectingLockFactory.PotentialDeadlockException(var2, this, var4.getConflictingStackTrace()));
            } else {
               CycleDetectingLockFactory.ExampleStackTrace var5 = var2.findPathTo(this, Sets.newIdentityHashSet());
               if (var5 == null) {
                  this.allowedPriorLocks.put(var2, new CycleDetectingLockFactory.ExampleStackTrace(var2, this));
               } else {
                  var4 = new CycleDetectingLockFactory.PotentialDeadlockException(var2, this, var5);
                  this.disallowedPriorLocks.put(var2, var4);
                  var1.handlePotentialDeadlock(var4);
               }
            }
         }
      }

      void checkAcquiredLocks(CycleDetectingLockFactory.Policy var1, List<CycleDetectingLockFactory.LockGraphNode> var2) {
         Iterator var3 = var2.iterator();

         while (var3.hasNext()) {
            this.checkAcquiredLock(var1, (CycleDetectingLockFactory.LockGraphNode)var3.next());
         }
      }

      String getLockName() {
         return this.lockName;
      }
   }

   public static enum Policies implements CycleDetectingLockFactory.Policy {
      DISABLED {
         @Override
         public void handlePotentialDeadlock(CycleDetectingLockFactory.PotentialDeadlockException var1) {
         }
      },
      THROW {
         @Override
         public void handlePotentialDeadlock(CycleDetectingLockFactory.PotentialDeadlockException var1) {
            throw var1;
         }
      },
      WARN {
         @Override
         public void handlePotentialDeadlock(CycleDetectingLockFactory.PotentialDeadlockException var1) {
            CycleDetectingLockFactory.logger.log(Level.SEVERE, "Detected potential deadlock", (Throwable)var1);
         }
      };
      private static final CycleDetectingLockFactory.Policies[] $VALUES = $values();

      private Policies() {
      }
   }

   public interface Policy {
      void handlePotentialDeadlock(CycleDetectingLockFactory.PotentialDeadlockException var1);
   }

   public static final class PotentialDeadlockException extends CycleDetectingLockFactory.ExampleStackTrace {
      private final CycleDetectingLockFactory.ExampleStackTrace conflictingStackTrace;

      private PotentialDeadlockException(
         CycleDetectingLockFactory.LockGraphNode var1, CycleDetectingLockFactory.LockGraphNode var2, CycleDetectingLockFactory.ExampleStackTrace var3
      ) {
         super(var1, var2);
         this.conflictingStackTrace = var3;
         this.initCause(var3);
      }

      public CycleDetectingLockFactory.ExampleStackTrace getConflictingStackTrace() {
         return this.conflictingStackTrace;
      }

      @Override
      public String getMessage() {
         String var1 = super.getMessage();
         Objects.requireNonNull(var1);
         StringBuilder var2 = new StringBuilder(var1);

         for (Object var3 = this.conflictingStackTrace; var3 != null; var3 = var3.getCause()) {
            var2.append(", ");
            var2.append(var3.getMessage());
         }

         return var2.toString();
      }
   }

   public static final class WithExplicitOrdering<E extends Enum<E>> extends CycleDetectingLockFactory {
      private final Map<E, CycleDetectingLockFactory.LockGraphNode> lockGraphNodes;

      WithExplicitOrdering(CycleDetectingLockFactory.Policy var1, Map<E, CycleDetectingLockFactory.LockGraphNode> var2) {
         super(var1);
         this.lockGraphNodes = var2;
      }

      public ReentrantLock newReentrantLock(E var1) {
         return this.newReentrantLock((E)var1, false);
      }

      public ReentrantLock newReentrantLock(E var1, boolean var2) {
         Object var3;
         if (this.policy == CycleDetectingLockFactory.Policies.DISABLED) {
            var3 = new ReentrantLock(var2);
         } else {
            CycleDetectingLockFactory.LockGraphNode var4 = this.lockGraphNodes.get(var1);
            var3 = new CycleDetectingLockFactory.CycleDetectingReentrantLock(this, var4, var2);
         }

         return (ReentrantLock)var3;
      }

      public ReentrantReadWriteLock newReentrantReadWriteLock(E var1) {
         return this.newReentrantReadWriteLock((E)var1, false);
      }

      public ReentrantReadWriteLock newReentrantReadWriteLock(E var1, boolean var2) {
         Object var3;
         if (this.policy == CycleDetectingLockFactory.Policies.DISABLED) {
            var3 = new ReentrantReadWriteLock(var2);
         } else {
            CycleDetectingLockFactory.LockGraphNode var4 = this.lockGraphNodes.get(var1);
            var3 = new CycleDetectingLockFactory.CycleDetectingReentrantReadWriteLock(this, var4, var2);
         }

         return (ReentrantReadWriteLock)var3;
      }
   }
}
