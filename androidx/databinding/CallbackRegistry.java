package androidx.databinding;

import java.util.ArrayList;
import java.util.List;

public class CallbackRegistry<C, T, A> implements Cloneable {
   private static final String TAG = "CallbackRegistry";
   private List<C> mCallbacks = new ArrayList<>();
   private long mFirst64Removed = 0L;
   private int mNotificationLevel;
   private final CallbackRegistry.NotifierCallback<C, T, A> mNotifier;
   private long[] mRemainderRemoved;

   public CallbackRegistry(CallbackRegistry.NotifierCallback<C, T, A> var1) {
      this.mNotifier = var1;
   }

   private boolean isRemoved(int var1) {
      boolean var4 = true;
      boolean var3 = true;
      if (var1 < 64) {
         if ((1L << var1 & this.mFirst64Removed) == 0L) {
            var3 = false;
         }

         return var3;
      } else {
         long[] var5 = this.mRemainderRemoved;
         if (var5 == null) {
            return false;
         } else {
            int var2 = var1 / 64 - 1;
            if (var2 >= var5.length) {
               return false;
            } else {
               if ((1L << var1 % 64 & var5[var2]) != 0L) {
                  var3 = var4;
               } else {
                  var3 = false;
               }

               return var3;
            }
         }
      }
   }

   private void notifyCallbacks(T var1, int var2, A var3, int var4, int var5, long var6) {
      long var8 = 1L;

      while (var4 < var5) {
         if ((var6 & var8) == 0L) {
            this.mNotifier.onNotifyCallback(this.mCallbacks.get(var4), (T)var1, var2, (A)var3);
         }

         var8 <<= 1;
         var4++;
      }
   }

   private void notifyFirst64(T var1, int var2, A var3) {
      this.notifyCallbacks((T)var1, var2, (A)var3, 0, Math.min(64, this.mCallbacks.size()), this.mFirst64Removed);
   }

   private void notifyRecurse(T var1, int var2, A var3) {
      int var5 = this.mCallbacks.size();
      long[] var6 = this.mRemainderRemoved;
      int var4;
      if (var6 == null) {
         var4 = -1;
      } else {
         var4 = var6.length - 1;
      }

      this.notifyRemainder((T)var1, var2, (A)var3, var4);
      this.notifyCallbacks((T)var1, var2, (A)var3, (var4 + 2) * 64, var5, 0L);
   }

   private void notifyRemainder(T var1, int var2, A var3, int var4) {
      if (var4 < 0) {
         this.notifyFirst64((T)var1, var2, (A)var3);
      } else {
         long var7 = this.mRemainderRemoved[var4];
         int var5 = (var4 + 1) * 64;
         int var6 = Math.min(this.mCallbacks.size(), var5 + 64);
         this.notifyRemainder((T)var1, var2, (A)var3, var4 - 1);
         this.notifyCallbacks((T)var1, var2, (A)var3, var5, var6, var7);
      }
   }

   private void removeRemovedCallbacks(int var1, long var2) {
      int var4 = var1 + 64 - 1;

      for (long var5 = Long.MIN_VALUE; var4 >= var1; var4--) {
         if ((var2 & var5) != 0L) {
            this.mCallbacks.remove(var4);
         }

         var5 >>>= 1;
      }
   }

   private void setRemovalBit(int var1) {
      if (var1 < 64) {
         this.mFirst64Removed |= 1L << var1;
      } else {
         int var2 = var1 / 64 - 1;
         long[] var3 = this.mRemainderRemoved;
         if (var3 == null) {
            this.mRemainderRemoved = new long[this.mCallbacks.size() / 64];
         } else if (var3.length <= var2) {
            var3 = new long[this.mCallbacks.size() / 64];
            long[] var4 = this.mRemainderRemoved;
            System.arraycopy(var4, 0, var3, 0, var4.length);
            this.mRemainderRemoved = var3;
         }

         var3 = this.mRemainderRemoved;
         var3[var2] |= 1L << var1 % 64;
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void add(C var1) {
      Throwable var10000;
      synchronized (this){} // $VF: monitorenter 
      label111:
      if (var1 != null) {
         int var2;
         try {
            var2 = this.mCallbacks.lastIndexOf(var1);
         } catch (Throwable var21) {
            var10000 = var21;
            boolean var10001 = false;
            break label111;
         }

         label104: {
            if (var2 >= 0) {
               try {
                  if (!this.isRemoved(var2)) {
                     break label104;
                  }
               } catch (Throwable var20) {
                  var10000 = var20;
                  boolean var25 = false;
                  break label111;
               }
            }

            try {
               this.mCallbacks.add((C)var1);
            } catch (Throwable var19) {
               var10000 = var19;
               boolean var26 = false;
               break label111;
            }
         }

         // $VF: monitorexit
         return;
      } else {
         label110:
         try {
            var1 = new IllegalArgumentException("callback cannot be null");
            throw var1;
         } catch (Throwable var22) {
            var10000 = var22;
            boolean var27 = false;
            break label110;
         }
      }

      Throwable var23 = var10000;
      // $VF: monitorexit
      throw var23;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void clear() {
      synchronized (this){} // $VF: monitorenter 

      label121: {
         Throwable var10000;
         label125: {
            try {
               if (this.mNotificationLevel == 0) {
                  this.mCallbacks.clear();
                  break label121;
               }
            } catch (Throwable var14) {
               var10000 = var14;
               boolean var10001 = false;
               break label125;
            }

            int var1;
            try {
               if (this.mCallbacks.isEmpty()) {
                  break label121;
               }

               var1 = this.mCallbacks.size() - 1;
            } catch (Throwable var13) {
               var10000 = var13;
               boolean var15 = false;
               break label125;
            }

            while (true) {
               if (var1 < 0) {
                  break label121;
               }

               try {
                  this.setRemovalBit(var1);
               } catch (Throwable var12) {
                  var10000 = var12;
                  boolean var16 = false;
                  break;
               }

               var1--;
            }
         }

         Throwable var2 = var10000;
         // $VF: monitorexit
         throw var2;
      }

      // $VF: monitorexit
   }

   public CallbackRegistry<C, T, A> clone() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 0
      // 01: monitorenter
      // 02: aload 0
      // 03: invokespecial java/lang/Object.clone ()Ljava/lang/Object;
      // 06: checkcast androidx/databinding/CallbackRegistry
      // 09: astore 3
      // 0a: aload 3
      // 0b: lconst_0
      // 0c: putfield androidx/databinding/CallbackRegistry.mFirst64Removed J
      // 0f: aload 3
      // 10: aconst_null
      // 11: putfield androidx/databinding/CallbackRegistry.mRemainderRemoved [J
      // 14: bipush 0
      // 15: istore 1
      // 16: aload 3
      // 17: bipush 0
      // 18: putfield androidx/databinding/CallbackRegistry.mNotificationLevel I
      // 1b: new java/util/ArrayList
      // 1e: astore 4
      // 20: aload 4
      // 22: invokespecial java/util/ArrayList.<init> ()V
      // 25: aload 3
      // 26: aload 4
      // 28: putfield androidx/databinding/CallbackRegistry.mCallbacks Ljava/util/List;
      // 2b: aload 0
      // 2c: getfield androidx/databinding/CallbackRegistry.mCallbacks Ljava/util/List;
      // 2f: invokeinterface java/util/List.size ()I 1
      // 34: istore 2
      // 35: aload 3
      // 36: astore 4
      // 38: iload 1
      // 39: iload 2
      // 3a: if_icmpge 74
      // 3d: aload 0
      // 3e: iload 1
      // 3f: invokespecial androidx/databinding/CallbackRegistry.isRemoved (I)Z
      // 42: ifne 59
      // 45: aload 3
      // 46: getfield androidx/databinding/CallbackRegistry.mCallbacks Ljava/util/List;
      // 49: aload 0
      // 4a: getfield androidx/databinding/CallbackRegistry.mCallbacks Ljava/util/List;
      // 4d: iload 1
      // 4e: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 53: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 58: pop
      // 59: iinc 1 1
      // 5c: goto 35
      // 5f: astore 4
      // 61: goto 6c
      // 64: astore 3
      // 65: goto 79
      // 68: astore 4
      // 6a: aconst_null
      // 6b: astore 3
      // 6c: aload 4
      // 6e: invokevirtual java/lang/CloneNotSupportedException.printStackTrace ()V
      // 71: aload 3
      // 72: astore 4
      // 74: aload 0
      // 75: monitorexit
      // 76: aload 4
      // 78: areturn
      // 79: aload 0
      // 7a: monitorexit
      // 7b: aload 3
      // 7c: athrow
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public ArrayList<C> copyCallbacks() {
      synchronized (this){} // $VF: monitorenter 

      Throwable var10000;
      label79: {
         int var2;
         ArrayList var3;
         try {
            var3 = new ArrayList(this.mCallbacks.size());
            var2 = this.mCallbacks.size();
         } catch (Throwable var9) {
            var10000 = var9;
            boolean var10001 = false;
            break label79;
         }

         int var1 = 0;

         while (true) {
            if (var1 >= var2) {
               // $VF: monitorexit
               return var3;
            }

            try {
               if (!this.isRemoved(var1)) {
                  var3.add(this.mCallbacks.get(var1));
               }
            } catch (Throwable var8) {
               var10000 = var8;
               boolean var11 = false;
               break;
            }

            var1++;
         }
      }

      Throwable var10 = var10000;
      // $VF: monitorexit
      throw var10;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void copyCallbacks(List<C> var1) {
      synchronized (this){} // $VF: monitorenter 

      Throwable var10000;
      label79: {
         int var3;
         try {
            var1.clear();
            var3 = this.mCallbacks.size();
         } catch (Throwable var9) {
            var10000 = var9;
            boolean var10001 = false;
            break label79;
         }

         int var2 = 0;

         while (true) {
            if (var2 >= var3) {
               // $VF: monitorexit
               return;
            }

            try {
               if (!this.isRemoved(var2)) {
                  var1.add(this.mCallbacks.get(var2));
               }
            } catch (Throwable var8) {
               var10000 = var8;
               boolean var11 = false;
               break;
            }

            var2++;
         }
      }

      Throwable var10 = var10000;
      // $VF: monitorexit
      throw var10;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public boolean isEmpty() {
      synchronized (this){} // $VF: monitorenter 

      Throwable var10000;
      label189: {
         boolean var3;
         try {
            var3 = this.mCallbacks.isEmpty();
         } catch (Throwable var24) {
            var10000 = var24;
            boolean var10001 = false;
            break label189;
         }

         if (var3) {
            // $VF: monitorexit
            return true;
         }

         int var1;
         try {
            var1 = this.mNotificationLevel;
         } catch (Throwable var23) {
            var10000 = var23;
            boolean var27 = false;
            break label189;
         }

         if (var1 == 0) {
            // $VF: monitorexit
            return false;
         }

         int var2;
         try {
            var2 = this.mCallbacks.size();
         } catch (Throwable var22) {
            var10000 = var22;
            boolean var28 = false;
            break label189;
         }

         var1 = 0;

         while (true) {
            if (var1 >= var2) {
               // $VF: monitorexit
               return true;
            }

            try {
               var3 = this.isRemoved(var1);
            } catch (Throwable var21) {
               var10000 = var21;
               boolean var29 = false;
               break;
            }

            if (!var3) {
               // $VF: monitorexit
               return false;
            }

            var1++;
         }
      }

      Throwable var4 = var10000;
      // $VF: monitorexit
      throw var4;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void notifyCallbacks(T var1, int var2, A var3) {
      synchronized (this){} // $VF: monitorenter 

      label338: {
         Throwable var10000;
         label342: {
            try {
               this.mNotificationLevel++;
               this.notifyRecurse((T)var1, var2, (A)var3);
               var2 = this.mNotificationLevel - 1;
               this.mNotificationLevel = var2;
            } catch (Throwable var61) {
               var10000 = var61;
               boolean var10001 = false;
               break label342;
            }

            if (var2 != 0) {
               break label338;
            }

            try {
               var1 = this.mRemainderRemoved;
            } catch (Throwable var60) {
               var10000 = var60;
               boolean var67 = false;
               break label342;
            }

            if (var1 != null) {
               try {
                  var2 = var1.length - 1;
               } catch (Throwable var59) {
                  var10000 = var59;
                  boolean var68 = false;
                  break label342;
               }

               for (; var2 >= 0; var2--) {
                  long var4;
                  try {
                     var4 = this.mRemainderRemoved[var2];
                  } catch (Throwable var58) {
                     var10000 = var58;
                     boolean var69 = false;
                     break label342;
                  }

                  if (var4 != 0L) {
                     try {
                        this.removeRemovedCallbacks((var2 + 1) * 64, var4);
                        this.mRemainderRemoved[var2] = 0L;
                     } catch (Throwable var57) {
                        var10000 = var57;
                        boolean var70 = false;
                        break label342;
                     }
                  }
               }
            }

            long var66;
            try {
               var66 = this.mFirst64Removed;
            } catch (Throwable var56) {
               var10000 = var56;
               boolean var71 = false;
               break label342;
            }

            if (var66 == 0L) {
               break label338;
            }

            label312:
            try {
               this.removeRemovedCallbacks(0, var66);
               this.mFirst64Removed = 0L;
               break label338;
            } catch (Throwable var55) {
               var10000 = var55;
               boolean var72 = false;
               break label312;
            }
         }

         Throwable var63 = var10000;
         // $VF: monitorexit
         throw var63;
      }

      // $VF: monitorexit
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void remove(C var1) {
      synchronized (this){} // $VF: monitorenter 

      label100: {
         Throwable var10000;
         label104: {
            try {
               if (this.mNotificationLevel == 0) {
                  this.mCallbacks.remove(var1);
                  break label100;
               }
            } catch (Throwable var14) {
               var10000 = var14;
               boolean var10001 = false;
               break label104;
            }

            int var2;
            try {
               var2 = this.mCallbacks.lastIndexOf(var1);
            } catch (Throwable var13) {
               var10000 = var13;
               boolean var16 = false;
               break label104;
            }

            if (var2 < 0) {
               break label100;
            }

            label89:
            try {
               this.setRemovalBit(var2);
               break label100;
            } catch (Throwable var12) {
               var10000 = var12;
               boolean var17 = false;
               break label89;
            }
         }

         var1 = var10000;
         // $VF: monitorexit
         throw var1;
      }

      // $VF: monitorexit
   }

   public abstract static class NotifierCallback<C, T, A> {
      public abstract void onNotifyCallback(C var1, T var2, int var3, A var4);
   }
}
