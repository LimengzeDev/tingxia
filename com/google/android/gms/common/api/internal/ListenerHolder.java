package com.google.android.gms.common.api.internal;

import android.os.Looper;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.concurrent.HandlerExecutor;
import java.util.concurrent.Executor;

public final class ListenerHolder<L> {
   private final Executor zaa;
   private volatile L zab;
   private volatile ListenerHolder.ListenerKey<L> zac;

   ListenerHolder(Looper var1, L var2, String var3) {
      this.zaa = new HandlerExecutor(var1);
      this.zab = Preconditions.checkNotNull((L)var2, "Listener must not be null");
      this.zac = new ListenerHolder.ListenerKey<>((L)var2, Preconditions.checkNotEmpty(var3));
   }

   ListenerHolder(Executor var1, L var2, String var3) {
      this.zaa = Preconditions.checkNotNull(var1, "Executor must not be null");
      this.zab = Preconditions.checkNotNull((L)var2, "Listener must not be null");
      this.zac = new ListenerHolder.ListenerKey<>((L)var2, Preconditions.checkNotEmpty(var3));
   }

   public void clear() {
      this.zab = null;
      this.zac = null;
   }

   public ListenerHolder.ListenerKey<L> getListenerKey() {
      return this.zac;
   }

   public boolean hasListener() {
      return this.zab != null;
   }

   public void notifyListener(ListenerHolder.Notifier<? super L> var1) {
      Preconditions.checkNotNull(var1, "Notifier must not be null");
      this.zaa.execute(new zacb(this, var1));
   }

   final void zaa(ListenerHolder.Notifier<? super L> var1) {
      Object var2 = this.zab;
      if (var2 == null) {
         var1.onNotifyListenerFailed();
      } else {
         try {
            var1.notifyListener(var2);
         } catch (RuntimeException var3) {
            var1.onNotifyListenerFailed();
            throw var3;
         }
      }
   }

   public static final class ListenerKey<L> {
      private final L zaa;
      private final String zab;

      ListenerKey(L var1, String var2) {
         this.zaa = (L)var1;
         this.zab = var2;
      }

      @Override
      public boolean equals(Object var1) {
         if (this == var1) {
            return true;
         } else if (!(var1 instanceof ListenerHolder.ListenerKey)) {
            return false;
         } else {
            var1 = var1;
            return this.zaa == var1.zaa && this.zab.equals(var1.zab);
         }
      }

      @Override
      public int hashCode() {
         return System.identityHashCode(this.zaa) * 31 + this.zab.hashCode();
      }

      public String toIdString() {
         String var2 = this.zab;
         int var1 = System.identityHashCode(this.zaa);
         StringBuilder var3 = new StringBuilder(String.valueOf(var2).length() + 12);
         var3.append(var2);
         var3.append("@");
         var3.append(var1);
         return var3.toString();
      }
   }

   public interface Notifier<L> {
      void notifyListener(L var1);

      void onNotifyListenerFailed();
   }
}
