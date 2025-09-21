package org.jaudiotagger.utils.tree;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.lang.reflect.Array;
import java.util.EventListener;

public class EventListenerList implements Serializable {
   private static final Object[] NULL_ARRAY = new Object[0];
   protected transient Object[] listenerList = NULL_ARRAY;

   private int getListenerCount(Object[] var1, Class var2) {
      byte var4 = 0;
      int var5 = 0;

      while (var4 < var1.length) {
         int var3 = var5;
         if (var2 == (Class)var1[var4]) {
            var3 = var5 + 1;
         }

         var4 += 2;
         var5 = var3;
      }

      return var5;
   }

   private void readObject(ObjectInputStream var1) throws IOException, ClassNotFoundException {
      this.listenerList = NULL_ARRAY;
      var1.defaultReadObject();

      while (true) {
         Object var3 = var1.readObject();
         if (var3 == null) {
            return;
         }

         ClassLoader var4 = Thread.currentThread().getContextClassLoader();
         EventListener var2 = (EventListener)var1.readObject();
         this.add(Class.forName((String)var3, true, var4), var2);
      }
   }

   private void writeObject(ObjectOutputStream var1) throws IOException {
      Object[] var4 = this.listenerList;
      var1.defaultWriteObject();

      for (byte var2 = 0; var2 < var4.length; var2 += 2) {
         Class var5 = (Class)var4[var2];
         EventListener var3 = (EventListener)var4[var2 + 1];
         if (var3 != null && var3 instanceof Serializable) {
            var1.writeObject(var5.getName());
            var1.writeObject(var3);
         }
      }

      var1.writeObject(null);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public <T extends EventListener> void add(Class<T> var1, T var2) {
      synchronized (this){} // $VF: monitorenter 
      if (var2 == null) {
         // $VF: monitorexit
      } else {
         label166: {
            Throwable var10000;
            label165: {
               label170: {
                  Object[] var5;
                  try {
                     if (!var1.isInstance(var2)) {
                        break label170;
                     }

                     var5 = this.listenerList;
                     if (var5 == NULL_ARRAY) {
                        this.listenerList = new Object[]{var1, var2};
                        break label166;
                     }
                  } catch (Throwable var25) {
                     var10000 = var25;
                     boolean var10001 = false;
                     break label165;
                  }

                  int var3;
                  Object[] var4;
                  try {
                     var3 = var5.length;
                     var4 = new Object[var3 + 2];
                     System.arraycopy(var5, 0, var4, 0, var3);
                  } catch (Throwable var24) {
                     var10000 = var24;
                     boolean var29 = false;
                     break label165;
                  }

                  var4[var3] = var1;
                  var4[var3 + 1] = var2;

                  try {
                     this.listenerList = var4;
                     break label166;
                  } catch (Throwable var23) {
                     var10000 = var23;
                     boolean var30 = false;
                     break label165;
                  }
               }

               label148:
               try {
                  StringBuilder var27 = new StringBuilder();
                  var27.append("Listener ");
                  var27.append(var2);
                  var27.append(" is not of type ");
                  var27.append(var1);
                  IllegalArgumentException var28 = new IllegalArgumentException(var27.toString());
                  throw var28;
               } catch (Throwable var22) {
                  var10000 = var22;
                  boolean var31 = false;
                  break label148;
               }
            }

            Throwable var26 = var10000;
            // $VF: monitorexit
            throw var26;
         }

         // $VF: monitorexit
      }
   }

   public int getListenerCount() {
      return this.listenerList.length / 2;
   }

   public int getListenerCount(Class<?> var1) {
      return this.getListenerCount(this.listenerList, var1);
   }

   public Object[] getListenerList() {
      return this.listenerList;
   }

   public <T extends EventListener> T[] getListeners(Class<T> var1) {
      Object[] var5 = this.listenerList;
      EventListener[] var6 = (EventListener[])Array.newInstance(var1, this.getListenerCount(var5, var1));
      int var2 = var5.length - 2;
      int var3 = 0;

      while (var2 >= 0) {
         int var4 = var3;
         if (var5[var2] == var1) {
            var6[var3] = (EventListener)var5[var2 + 1];
            var4 = var3 + 1;
         }

         var2 -= 2;
         var3 = var4;
      }

      return (T[])var6;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public <T extends EventListener> void remove(Class<T> var1, T var2) {
      synchronized (this){} // $VF: monitorenter 
      if (var2 == null) {
         // $VF: monitorexit
      } else {
         Throwable var10000;
         label419: {
            label418: {
               int var3;
               try {
                  if (!var1.isInstance(var2)) {
                     break label418;
                  }

                  var3 = this.listenerList.length - 2;
               } catch (Throwable var78) {
                  var10000 = var78;
                  boolean var10001 = false;
                  break label419;
               }

               while (true) {
                  label411:
                  if (var3 >= 0) {
                     Object[] var5;
                     try {
                        var5 = this.listenerList;
                     } catch (Throwable var76) {
                        var10000 = var76;
                        boolean var83 = false;
                        break label419;
                     }

                     if (var5[var3] == var1) {
                        try {
                           if (var5[var3 + 1].equals(var2)) {
                              break label411;
                           }
                        } catch (Throwable var77) {
                           var10000 = var77;
                           boolean var84 = false;
                           break label419;
                        }
                     }

                     var3 -= 2;
                     continue;
                  } else {
                     var3 = -1;
                  }

                  if (var3 != -1) {
                     int var4;
                     try {
                        Object[] var81 = this.listenerList;
                        var4 = var81.length - 2;
                        var79 = new Object[var4];
                        System.arraycopy(var81, 0, var79, 0, var3);
                     } catch (Throwable var74) {
                        var10000 = var74;
                        boolean var85 = false;
                        break label419;
                     }

                     if (var3 < var4) {
                        try {
                           System.arraycopy(this.listenerList, var3 + 2, var79, var3, var4 - var3);
                        } catch (Throwable var73) {
                           var10000 = var73;
                           boolean var86 = false;
                           break label419;
                        }
                     }

                     if (var4 == 0) {
                        try {
                           var79 = NULL_ARRAY;
                        } catch (Throwable var72) {
                           var10000 = var72;
                           boolean var87 = false;
                           break label419;
                        }
                     }

                     try {
                        this.listenerList = var79;
                     } catch (Throwable var71) {
                        var10000 = var71;
                        boolean var88 = false;
                        break label419;
                     }
                  }

                  // $VF: monitorexit
                  return;
               }
            }

            label401:
            try {
               StringBuilder var6 = new StringBuilder();
               var6.append("Listener ");
               var6.append(var2);
               var6.append(" is not of type ");
               var6.append(var1);
               IllegalArgumentException var82 = new IllegalArgumentException(var6.toString());
               throw var82;
            } catch (Throwable var75) {
               var10000 = var75;
               boolean var89 = false;
               break label401;
            }
         }

         Throwable var80 = var10000;
         // $VF: monitorexit
         throw var80;
      }
   }

   @Override
   public String toString() {
      Object[] var3 = this.listenerList;
      StringBuilder var2 = new StringBuilder();
      var2.append("EventListenerList: ");
      var2.append(var3.length / 2);
      var2.append(" listeners: ");
      String var5 = var2.toString();

      for (byte var1 = 0; var1 <= var3.length - 2; var1 += 2) {
         StringBuilder var4 = new StringBuilder();
         var4.append(var5);
         var4.append(" type ");
         var4.append(((Class)var3[var1]).getName());
         String var7 = var4.toString();
         var2 = new StringBuilder();
         var2.append(var7);
         var2.append(" listener ");
         var2.append(var3[var1 + 1]);
         var5 = var2.toString();
      }

      return var5;
   }
}
