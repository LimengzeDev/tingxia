package com.google.android.exoplayer2;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.exoplayer2.util.Util;
import com.google.common.collect.ImmutableList;
import java.util.List;

public final class BundleListRetriever extends Binder {
   private static final int REPLY_BREAK = 2;
   private static final int REPLY_CONTINUE = 1;
   private static final int REPLY_END_OF_LIST = 0;
   private static final int SUGGESTED_MAX_IPC_SIZE;
   private final ImmutableList<Bundle> list;

   static {
      int var0;
      if (Util.SDK_INT >= 30) {
         var0 = IBinder.getSuggestedMaxIpcSizeBytes();
      } else {
         var0 = 65536;
      }

      SUGGESTED_MAX_IPC_SIZE = var0;
   }

   public BundleListRetriever(List<Bundle> var1) {
      this.list = ImmutableList.copyOf(var1);
   }

   public static ImmutableList<Bundle> getList(IBinder param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: invokestatic com/google/common/collect/ImmutableList.builder ()Lcom/google/common/collect/ImmutableList$Builder;
      // 03: astore 5
      // 05: bipush 1
      // 06: istore 2
      // 07: bipush 0
      // 08: istore 1
      // 09: iload 2
      // 0a: ifeq 6f
      // 0d: invokestatic android/os/Parcel.obtain ()Landroid/os/Parcel;
      // 10: astore 3
      // 11: invokestatic android/os/Parcel.obtain ()Landroid/os/Parcel;
      // 14: astore 4
      // 16: aload 3
      // 17: iload 1
      // 18: invokevirtual android/os/Parcel.writeInt (I)V
      // 1b: aload 0
      // 1c: bipush 1
      // 1d: aload 3
      // 1e: aload 4
      // 20: bipush 0
      // 21: invokeinterface android/os/IBinder.transact (ILandroid/os/Parcel;Landroid/os/Parcel;I)Z 5
      // 26: pop
      // 27: aload 4
      // 29: invokevirtual android/os/Parcel.readInt ()I
      // 2c: istore 2
      // 2d: iload 2
      // 2e: bipush 1
      // 2f: if_icmpne 49
      // 32: aload 5
      // 34: aload 4
      // 36: invokevirtual android/os/Parcel.readBundle ()Landroid/os/Bundle;
      // 39: invokestatic com/google/android/exoplayer2/util/Assertions.checkNotNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 3c: checkcast android/os/Bundle
      // 3f: invokevirtual com/google/common/collect/ImmutableList$Builder.add (Ljava/lang/Object;)Lcom/google/common/collect/ImmutableList$Builder;
      // 42: pop
      // 43: iinc 1 1
      // 46: goto 27
      // 49: aload 4
      // 4b: invokevirtual android/os/Parcel.recycle ()V
      // 4e: aload 3
      // 4f: invokevirtual android/os/Parcel.recycle ()V
      // 52: goto 09
      // 55: astore 5
      // 57: new java/lang/RuntimeException
      // 5a: astore 0
      // 5b: aload 0
      // 5c: aload 5
      // 5e: invokespecial java/lang/RuntimeException.<init> (Ljava/lang/Throwable;)V
      // 61: aload 0
      // 62: athrow
      // 63: astore 0
      // 64: aload 4
      // 66: invokevirtual android/os/Parcel.recycle ()V
      // 69: aload 3
      // 6a: invokevirtual android/os/Parcel.recycle ()V
      // 6d: aload 0
      // 6e: athrow
      // 6f: aload 5
      // 71: invokevirtual com/google/common/collect/ImmutableList$Builder.build ()Lcom/google/common/collect/ImmutableList;
      // 74: areturn
   }

   protected boolean onTransact(int var1, Parcel var2, Parcel var3, int var4) throws RemoteException {
      if (var1 != 1) {
         return super.onTransact(var1, var2, var3, var4);
      } else {
         byte var7 = 0;
         if (var3 == null) {
            return false;
         } else {
            int var5 = this.list.size();

            for (var1 = var2.readInt(); var1 < var5 && var3.dataSize() < SUGGESTED_MAX_IPC_SIZE; var1++) {
               var3.writeInt(1);
               var3.writeBundle((Bundle)this.list.get(var1));
            }

            if (var1 < var5) {
               var7 = 2;
            }

            var3.writeInt(var7);
            return true;
         }
      }
   }
}
