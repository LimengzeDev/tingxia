package androidx.databinding;

public class BaseObservable implements Observable {
   private transient PropertyChangeRegistry mCallbacks;

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void addOnPropertyChangedCallback(Observable.OnPropertyChangedCallback var1) {
      synchronized (this){} // $VF: monitorenter 

      label103: {
         Throwable var10000;
         label98: {
            try {
               if (this.mCallbacks == null) {
                  PropertyChangeRegistry var2 = new PropertyChangeRegistry();
                  this.mCallbacks = var2;
               }
            } catch (Throwable var14) {
               var10000 = var14;
               boolean var10001 = false;
               break label98;
            }

            label95:
            try {
               // $VF: monitorexit
               break label103;
            } catch (Throwable var13) {
               var10000 = var13;
               boolean var16 = false;
               break label95;
            }
         }

         while (true) {
            Throwable var15 = var10000;

            try {
               // $VF: monitorexit
               throw var15;
            } catch (Throwable var12) {
               var10000 = var12;
               boolean var17 = false;
               continue;
            }
         }
      }

      this.mCallbacks.add(var1);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void notifyChange() {
      synchronized (this){} // $VF: monitorenter 

      Throwable var10000;
      label121: {
         PropertyChangeRegistry var1;
         try {
            var1 = this.mCallbacks;
         } catch (Throwable var21) {
            var10000 = var21;
            boolean var10001 = false;
            break label121;
         }

         if (var1 == null) {
            label114:
            try {
               // $VF: monitorexit
               return;
            } catch (Throwable var19) {
               var10000 = var19;
               boolean var23 = false;
               break label114;
            }
         } else {
            label117: {
               try {
                  // $VF: monitorexit
               } catch (Throwable var20) {
                  var10000 = var20;
                  boolean var24 = false;
                  break label117;
               }

               var1.notifyCallbacks(this, 0, null);
               return;
            }
         }
      }

      while (true) {
         Throwable var22 = var10000;

         try {
            // $VF: monitorexit
            throw var22;
         } catch (Throwable var18) {
            var10000 = var18;
            boolean var25 = false;
            continue;
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void notifyPropertyChanged(int var1) {
      synchronized (this){} // $VF: monitorenter 

      Throwable var10000;
      label121: {
         PropertyChangeRegistry var2;
         try {
            var2 = this.mCallbacks;
         } catch (Throwable var22) {
            var10000 = var22;
            boolean var10001 = false;
            break label121;
         }

         if (var2 == null) {
            label114:
            try {
               // $VF: monitorexit
               return;
            } catch (Throwable var20) {
               var10000 = var20;
               boolean var24 = false;
               break label114;
            }
         } else {
            label117: {
               try {
                  // $VF: monitorexit
               } catch (Throwable var21) {
                  var10000 = var21;
                  boolean var25 = false;
                  break label117;
               }

               var2.notifyCallbacks(this, var1, null);
               return;
            }
         }
      }

      while (true) {
         Throwable var23 = var10000;

         try {
            // $VF: monitorexit
            throw var23;
         } catch (Throwable var19) {
            var10000 = var19;
            boolean var26 = false;
            continue;
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void removeOnPropertyChangedCallback(Observable.OnPropertyChangedCallback var1) {
      synchronized (this){} // $VF: monitorenter 

      Throwable var10000;
      label121: {
         PropertyChangeRegistry var2;
         try {
            var2 = this.mCallbacks;
         } catch (Throwable var22) {
            var10000 = var22;
            boolean var10001 = false;
            break label121;
         }

         if (var2 == null) {
            label114:
            try {
               // $VF: monitorexit
               return;
            } catch (Throwable var20) {
               var10000 = var20;
               boolean var24 = false;
               break label114;
            }
         } else {
            label117: {
               try {
                  // $VF: monitorexit
               } catch (Throwable var21) {
                  var10000 = var21;
                  boolean var25 = false;
                  break label117;
               }

               var2.remove(var1);
               return;
            }
         }
      }

      while (true) {
         Throwable var23 = var10000;

         try {
            // $VF: monitorexit
            throw var23;
         } catch (Throwable var19) {
            var10000 = var19;
            boolean var26 = false;
            continue;
         }
      }
   }
}
