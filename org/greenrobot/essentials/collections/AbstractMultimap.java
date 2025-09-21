package org.greenrobot.essentials.collections;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;

public abstract class AbstractMultimap<K, V, C extends Collection<V>> implements Map<K, C> {
   protected Map<K, C> map;

   protected AbstractMultimap(Map<K, C> var1) {
      this.map = var1;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void clear() {
      synchronized (this){} // $VF: monitorenter 

      try {
         this.map.clear();
      } finally {
         // $VF: monitorexit
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public boolean containsElement(V var1) {
      synchronized (this){} // $VF: monitorenter 

      label64: {
         Throwable var10000;
         label63: {
            Iterator var3;
            try {
               var3 = this.map.values().iterator();
            } catch (Throwable var9) {
               var10000 = var9;
               boolean var10001 = false;
               break label63;
            }

            while (true) {
               boolean var2;
               try {
                  if (!var3.hasNext()) {
                     break label64;
                  }

                  var2 = ((Collection)var3.next()).contains(var1);
               } catch (Throwable var8) {
                  var10000 = var8;
                  boolean var11 = false;
                  break;
               }

               if (var2) {
                  // $VF: monitorexit
                  return true;
               }
            }
         }

         var1 = var10000;
         // $VF: monitorexit
         throw var1;
      }

      // $VF: monitorexit
      return false;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public boolean containsElement(K var1, V var2) {
      synchronized (this){} // $VF: monitorenter 

      Throwable var10000;
      label60: {
         try {
            var1 = this.map.get(var1);
         } catch (Throwable var9) {
            var10000 = var9;
            boolean var10001 = false;
            break label60;
         }

         if (var1 == null) {
            // $VF: monitorexit
            return false;
         }

         boolean var3;
         try {
            var3 = var1.contains(var2);
         } catch (Throwable var8) {
            var10000 = var8;
            boolean var12 = false;
            break label60;
         }

         // $VF: monitorexit
         return var3;
      }

      Throwable var11 = var10000;
      // $VF: monitorexit
      throw var11;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public boolean containsKey(Object var1) {
      synchronized (this){} // $VF: monitorenter 

      boolean var2;
      try {
         var2 = this.map.containsKey(var1);
      } finally {
         // $VF: monitorexit
      }

      return var2;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public boolean containsValue(Object var1) {
      synchronized (this){} // $VF: monitorenter 

      boolean var2;
      try {
         var2 = this.map.containsValue(var1);
      } finally {
         // $VF: monitorexit
      }

      return var2;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public int countElements() {
      synchronized (this){} // $VF: monitorenter 
      int var1 = 0;

      label60: {
         Throwable var10000;
         label59: {
            Iterator var3;
            try {
               var3 = this.map.values().iterator();
            } catch (Throwable var9) {
               var10000 = var9;
               boolean var10001 = false;
               break label59;
            }

            while (true) {
               int var2;
               try {
                  if (!var3.hasNext()) {
                     break label60;
                  }

                  var2 = ((Collection)var3.next()).size();
               } catch (Throwable var8) {
                  var10000 = var8;
                  boolean var11 = false;
                  break;
               }

               var1 += var2;
            }
         }

         Throwable var10 = var10000;
         // $VF: monitorexit
         throw var10;
      }

      // $VF: monitorexit
      return var1;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public int countElements(K var1) {
      synchronized (this){} // $VF: monitorenter 

      Throwable var10000;
      label60: {
         try {
            var1 = this.map.get(var1);
         } catch (Throwable var8) {
            var10000 = var8;
            boolean var10001 = false;
            break label60;
         }

         if (var1 == null) {
            // $VF: monitorexit
            return 0;
         }

         int var2;
         try {
            var2 = var1.size();
         } catch (Throwable var7) {
            var10000 = var7;
            boolean var11 = false;
            break label60;
         }

         // $VF: monitorexit
         return var2;
      }

      Throwable var10 = var10000;
      // $VF: monitorexit
      throw var10;
   }

   protected abstract C createNewCollection();

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public Set<Entry<K, C>> entrySet() {
      synchronized (this){} // $VF: monitorenter 

      Set var1;
      try {
         var1 = this.map.entrySet();
      } finally {
         // $VF: monitorexit
      }

      return var1;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public boolean equals(Object var1) {
      synchronized (this){} // $VF: monitorenter 

      boolean var2;
      try {
         var2 = this.map.equals(var1);
      } finally {
         // $VF: monitorexit
      }

      return var2;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public C get(Object var1) {
      synchronized (this){} // $VF: monitorenter 

      try {
         var1 = this.map.get(var1);
      } finally {
         // $VF: monitorexit
      }

      return (C)var1;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public int hashCode() {
      synchronized (this){} // $VF: monitorenter 

      int var1;
      try {
         var1 = this.map.hashCode();
      } finally {
         // $VF: monitorexit
      }

      return var1;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public boolean isEmpty() {
      synchronized (this){} // $VF: monitorenter 

      boolean var1;
      try {
         var1 = this.map.isEmpty();
      } finally {
         // $VF: monitorexit
      }

      return var1;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public Set<K> keySet() {
      synchronized (this){} // $VF: monitorenter 

      Set var1;
      try {
         var1 = this.map.keySet();
      } finally {
         // $VF: monitorexit
      }

      return var1;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public C put(K var1, C var2) {
      synchronized (this){} // $VF: monitorenter 

      try {
         var1 = this.map.put((K)var1, (C)var2);
      } finally {
         // $VF: monitorexit
      }

      return (C)var1;
   }

   @Override
   public void putAll(Map<? extends K, ? extends C> var1) {
      this.map.putAll(var1);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public int putElement(K var1, V var2) {
      synchronized (this){} // $VF: monitorenter 

      int var3;
      label82: {
         Throwable var10000;
         label86: {
            Collection var5;
            try {
               var5 = this.map.get(var1);
            } catch (Throwable var17) {
               var10000 = var17;
               boolean var10001 = false;
               break label86;
            }

            Collection var4 = var5;
            if (var5 == null) {
               try {
                  var4 = this.createNewCollection();
                  this.map.put((K)var1, (C)var4);
               } catch (Throwable var16) {
                  var10000 = var16;
                  boolean var19 = false;
                  break label86;
               }
            }

            label74:
            try {
               var4.add(var2);
               var3 = var4.size();
               break label82;
            } catch (Throwable var15) {
               var10000 = var15;
               boolean var20 = false;
               break label74;
            }
         }

         var1 = var10000;
         // $VF: monitorexit
         throw var1;
      }

      // $VF: monitorexit
      return var3;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public boolean putElements(K var1, Collection<V> var2) {
      synchronized (this){} // $VF: monitorenter 

      boolean var3;
      label82: {
         Throwable var10000;
         label86: {
            Collection var5;
            try {
               var5 = this.map.get(var1);
            } catch (Throwable var17) {
               var10000 = var17;
               boolean var10001 = false;
               break label86;
            }

            Collection var4 = var5;
            if (var5 == null) {
               try {
                  var4 = this.createNewCollection();
                  this.map.put((K)var1, (C)var4);
               } catch (Throwable var16) {
                  var10000 = var16;
                  boolean var19 = false;
                  break label86;
               }
            }

            label74:
            try {
               var3 = var4.addAll(var2);
               break label82;
            } catch (Throwable var15) {
               var10000 = var15;
               boolean var20 = false;
               break label74;
            }
         }

         var1 = var10000;
         // $VF: monitorexit
         throw var1;
      }

      // $VF: monitorexit
      return var3;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public C remove(Object var1) {
      synchronized (this){} // $VF: monitorenter 

      try {
         var1 = this.map.remove(var1);
      } finally {
         // $VF: monitorexit
      }

      return (C)var1;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public boolean removeElement(K var1, V var2) {
      synchronized (this){} // $VF: monitorenter 

      boolean var3;
      label66: {
         Throwable var10000;
         label70: {
            Collection var4;
            try {
               var4 = this.map.get(var1);
            } catch (Throwable var10) {
               var10000 = var10;
               boolean var10001 = false;
               break label70;
            }

            if (var4 == null) {
               // $VF: monitorexit
               return false;
            }

            label61:
            try {
               var3 = var4.remove(var2);
               if (var4.isEmpty()) {
                  this.map.remove(var1);
               }
               break label66;
            } catch (Throwable var9) {
               var10000 = var9;
               boolean var12 = false;
               break label61;
            }
         }

         var1 = var10000;
         // $VF: monitorexit
         throw var1;
      }

      // $VF: monitorexit
      return var3;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public int size() {
      synchronized (this){} // $VF: monitorenter 

      int var1;
      try {
         var1 = this.map.size();
      } finally {
         // $VF: monitorexit
      }

      return var1;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public Collection<C> values() {
      synchronized (this){} // $VF: monitorenter 

      Collection var1;
      try {
         var1 = this.map.values();
      } finally {
         // $VF: monitorexit
      }

      return var1;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public C valuesElements() {
      synchronized (this){} // $VF: monitorenter 

      Collection var1;
      label60: {
         Throwable var10000;
         label59: {
            Iterator var2;
            try {
               var1 = this.createNewCollection();
               var2 = this.map.values().iterator();
            } catch (Throwable var8) {
               var10000 = var8;
               boolean var10001 = false;
               break label59;
            }

            while (true) {
               try {
                  if (!var2.hasNext()) {
                     break label60;
                  }

                  var1.addAll((Collection)var2.next());
               } catch (Throwable var7) {
                  var10000 = var7;
                  boolean var10 = false;
                  break;
               }
            }
         }

         Throwable var9 = var10000;
         // $VF: monitorexit
         throw var9;
      }

      // $VF: monitorexit
      return (C)var1;
   }
}
