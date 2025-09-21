package com.google.android.gms.common.api;

final class zab implements PendingResult.StatusListener {
   final Batch zaa;

   zab(Batch var1) {
      this.zaa = var1;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public final void onComplete(Status var1) {
      Object var2 = Batch.zab(this.zaa);
      synchronized (var2){} // $VF: monitorenter 

      Throwable var10000;
      label603: {
         try {
            if (this.zaa.isCanceled()) {
               // $VF: monitorexit
               return;
            }
         } catch (Throwable var94) {
            var10000 = var94;
            boolean var10001 = false;
            break label603;
         }

         label591: {
            try {
               if (var1.isCanceled()) {
                  Batch.zad(this.zaa, true);
                  break label591;
               }
            } catch (Throwable var93) {
               var10000 = var93;
               boolean var99 = false;
               break label603;
            }

            try {
               if (!var1.isSuccess()) {
                  Batch.zac(this.zaa, true);
               }
            } catch (Throwable var92) {
               var10000 = var92;
               boolean var100 = false;
               break label603;
            }
         }

         label604: {
            try {
               Batch var95 = this.zaa;
               Batch.zae(var95, Batch.zaa(var95) - 1);
               var96 = this.zaa;
               if (Batch.zaa(var96) != 0) {
                  break label604;
               }

               if (Batch.zah(var96)) {
                  Batch.zaf(var96);
                  break label604;
               }
            } catch (Throwable var91) {
               var10000 = var91;
               boolean var101 = false;
               break label603;
            }

            label569: {
               try {
                  if (Batch.zag(var96)) {
                     var1 = new Status(13);
                     break label569;
                  }
               } catch (Throwable var90) {
                  var10000 = var90;
                  boolean var102 = false;
                  break label603;
               }

               try {
                  var1 = Status.RESULT_SUCCESS;
               } catch (Throwable var89) {
                  var10000 = var89;
                  boolean var103 = false;
                  break label603;
               }
            }

            try {
               Batch var4 = this.zaa;
               BatchResult var3 = new BatchResult(var1, Batch.zai(var4));
               var4.setResult(var3);
            } catch (Throwable var88) {
               var10000 = var88;
               boolean var104 = false;
               break label603;
            }
         }

         label559:
         try {
            // $VF: monitorexit
            return;
         } catch (Throwable var87) {
            var10000 = var87;
            boolean var105 = false;
            break label559;
         }
      }

      while (true) {
         Throwable var98 = var10000;

         try {
            // $VF: monitorexit
            throw var98;
         } catch (Throwable var86) {
            var10000 = var86;
            boolean var106 = false;
            continue;
         }
      }
   }
}
