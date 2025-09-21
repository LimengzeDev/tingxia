package io.objectbox.tree;

import io.objectbox.BoxStore;
import java.io.Closeable;
import java.util.concurrent.Callable;
import javax.annotation.Nullable;

public class Tree implements Closeable {
   private long handle;
   private String pathSeparatorRegex = "\\.";
   private long rootId;
   private final BoxStore store;

   public Tree(BoxStore var1, long var2) {
      this.store = var1;
      this.rootId = var2;
      if (var1 != null) {
         this.handle = nativeCreate(var1.getNativeStore(), var2);
      } else {
         throw new IllegalArgumentException("store must not be null");
      }
   }

   public Tree(BoxStore var1, String var2) {
      this.store = var1;
      if (var1 != null) {
         if (var2 != null && var2.length() != 0) {
            this.handle = nativeCreateWithUid(var1.getNativeStore(), var2);
         } else {
            throw new IllegalArgumentException("uid must be 0 or not empty");
         }
      } else {
         throw new IllegalArgumentException("store must not be null");
      }
   }

   private <T> Callable<T> createTxCallable(Callable<T> var1) {
      return new Tree$$ExternalSyntheticLambda1(this, var1);
   }

   private Runnable createTxRunnable(Runnable var1) {
      return new Tree$$ExternalSyntheticLambda0(this, var1);
   }

   static native long nativeCreate(long var0, long var2);

   static native long nativeCreateWithUid(long var0, String var2);

   static native void nativeDelete(long var0);

   public <T> T callInReadTx(Callable<T> var1) {
      return this.store.callInReadTx(this.createTxCallable(var1));
   }

   public <T> T callInTx(Callable<T> var1) throws Exception {
      return this.store.callInTx(this.createTxCallable(var1));
   }

   public <T> T callInTxNoThrow(Callable<T> var1) {
      try {
         return this.store.callInTx(this.createTxCallable(var1));
      } catch (Exception var2) {
         throw new RuntimeException("Callable threw exception", var2);
      }
   }

   @Override
   public void close() {
      nativeDelete(this.handle);
      this.handle = 0L;
   }

   @Nullable
   public Double getDouble(long var1) {
      Leaf var3 = this.getLeaf(var1);
      Double var4;
      if (var3 != null) {
         var4 = var3.asDouble();
      } else {
         var4 = null;
      }

      return var4;
   }

   long getHandle() {
      return this.handle;
   }

   @Nullable
   public Long getInteger(long var1) {
      Leaf var3 = this.getLeaf(var1);
      Long var4;
      if (var3 != null) {
         var4 = var3.asInt();
      } else {
         var4 = null;
      }

      return var4;
   }

   @Nullable
   public Leaf getLeaf(long var1) {
      LeafNode var3 = this.nativeGetLeafById(this.handle, var1);
      return var3 == null ? null : new Leaf(var3);
   }

   public String getPathSeparatorRegex() {
      return this.pathSeparatorRegex;
   }

   public Branch getRoot() {
      return new Branch(this, this.nativeGetRootId(this.handle));
   }

   public long getRootId() {
      return this.rootId;
   }

   public BoxStore getStore() {
      return this.store;
   }

   @Nullable
   public String getString(long var1) {
      Leaf var3 = this.getLeaf(var1);
      String var4;
      if (var3 != null) {
         var4 = var3.asString();
      } else {
         var4 = null;
      }

      return var4;
   }

   native void nativeClearTransaction(long var1);

   native LeafNode nativeGetLeafById(long var1, long var3);

   native long nativeGetRootId(long var1);

   native long nativePutBranch(long var1, long var3, long var5, long var7, @Nullable String var9);

   native long nativePutMetaBranch(long var1, long var3, long var5, String var7, @Nullable String var8);

   native long[] nativePutMetaBranches(long var1, long var3, String[] var5);

   native long nativePutMetaLeaf(long var1, long var3, long var5, String var7, short var8, boolean var9, @Nullable String var10);

   native long nativePutValueFP(long var1, long var3, long var5, long var7, double var9);

   native long nativePutValueInteger(long var1, long var3, long var5, long var7, long var9);

   native long nativePutValueString(long var1, long var3, long var5, long var7, @Nullable String var9);

   native boolean nativeSetTransaction(long var1, long var3);

   public long put(Leaf var1) {
      long var7 = var1.getId();
      long var5 = var1.getParentBranchId();
      long var3 = var1.getMetaId();
      short var2 = var1.getValueType();
      if (var2 != 23) {
         switch (var2) {
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
               return this.nativePutValueInteger(this.handle, var7, var5, var3, var1.getInt());
            case 7:
            case 8:
               return this.nativePutValueFP(this.handle, var7, var5, var3, var1.getDouble());
            case 9:
               break;
            default:
               StringBuilder var9 = new StringBuilder();
               var9.append("Unsupported value type: ");
               var9.append(var1.getValueType());
               throw new UnsupportedOperationException(var9.toString());
         }
      }

      return this.nativePutValueString(this.handle, var7, var5, var3, var1.getString());
   }

   public long putBranch(long var1, long var3) {
      return this.nativePutBranch(this.handle, 0L, var1, var3, null);
   }

   public long putBranch(long var1, long var3, long var5, @Nullable String var7) {
      return this.nativePutBranch(this.handle, var1, var3, var5, var7);
   }

   public long putBranch(long var1, long var3, @Nullable String var5) {
      return this.nativePutBranch(this.handle, 0L, var1, var3, var5);
   }

   public long putMetaBranch(long var1, long var3, String var5) {
      return this.nativePutMetaBranch(this.handle, var1, var3, var5, null);
   }

   public long putMetaBranch(long var1, long var3, String var5, @Nullable String var6) {
      return this.nativePutMetaBranch(this.handle, var1, var3, var5, var6);
   }

   public long[] putMetaBranches(long var1, String[] var3) {
      return this.nativePutMetaBranches(this.handle, var1, var3);
   }

   public long[] putMetaBranches(String[] var1) {
      return this.nativePutMetaBranches(this.handle, 0L, var1);
   }

   public long putMetaLeaf(long var1, long var3, String var5, short var6) {
      return this.nativePutMetaLeaf(this.handle, var1, var3, var5, var6, false, null);
   }

   public long putMetaLeaf(long var1, long var3, String var5, short var6, boolean var7) {
      return this.nativePutMetaLeaf(this.handle, var1, var3, var5, var6, var7, null);
   }

   public long putMetaLeaf(long var1, long var3, String var5, short var6, boolean var7, @Nullable String var8) {
      return this.nativePutMetaLeaf(this.handle, var1, var3, var5, var6, var7, var8);
   }

   public long putValue(long var1, long var3, double var5) {
      return this.nativePutValueFP(this.handle, 0L, var1, var3, var5);
   }

   public long putValue(long var1, long var3, long var5) {
      return this.nativePutValueInteger(this.handle, 0L, var1, var3, var5);
   }

   public long putValue(long var1, long var3, long var5, double var7) {
      return this.nativePutValueFP(this.handle, var1, var3, var5, var7);
   }

   public long putValue(long var1, long var3, long var5, long var7) {
      return this.nativePutValueInteger(this.handle, var1, var3, var5, var7);
   }

   public long putValue(long var1, long var3, long var5, String var7) {
      return this.nativePutValueString(this.handle, var1, var3, var5, var7);
   }

   public long putValue(long var1, long var3, String var5) {
      return this.nativePutValueString(this.handle, 0L, var1, var3, var5);
   }

   public void runInReadTx(Runnable var1) {
      this.store.runInReadTx(this.createTxRunnable(var1));
   }

   public void runInTx(Runnable var1) {
      this.store.runInTx(this.createTxRunnable(var1));
   }

   public void setPathSeparatorRegex(String var1) {
      this.pathSeparatorRegex = var1;
   }
}
