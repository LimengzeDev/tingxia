package com.google.android.gms.common.api;

import com.google.android.gms.common.api.internal.BasePendingResult;
import java.util.ArrayList;
import java.util.List;

public final class Batch extends BasePendingResult<BatchResult> {
   private int zae;
   private boolean zaf;
   private boolean zag;
   private final PendingResult<?>[] zah;
   private final Object zai = new Object();

   @Override
   public void cancel() {
      super.cancel();
      PendingResult[] var3 = this.zah;
      int var2 = var3.length;

      for (int var1 = 0; var1 < var2; var1++) {
         var3[var1].cancel();
      }
   }

   public BatchResult createFailedResult(Status var1) {
      return new BatchResult(var1, this.zah);
   }

   public static final class Builder {
      private List<PendingResult<?>> zaa = new ArrayList<>();
      private GoogleApiClient zab;

      public Builder(GoogleApiClient var1) {
         this.zab = var1;
      }

      public <R extends Result> BatchResultToken<R> add(PendingResult<R> var1) {
         BatchResultToken var2 = new BatchResultToken(this.zaa.size());
         this.zaa.add(var1);
         return var2;
      }

      public Batch build() {
         return new Batch(this.zaa, this.zab, null);
      }
   }
}
