package org.slf4j.helpers;

import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Vector;
import org.slf4j.Marker;

public class BasicMarker implements Marker {
   private static String CLOSE;
   private static String OPEN;
   private static String SEP;
   private static final long serialVersionUID = 1803952589649545191L;
   private final String name;
   private List<Marker> referenceList;

   BasicMarker(String var1) {
      if (var1 != null) {
         this.name = var1;
      } else {
         throw new IllegalArgumentException("A marker name cannot be null");
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void add(Marker var1) {
      Throwable var10000;
      synchronized (this){} // $VF: monitorenter 
      label185:
      if (var1 != null) {
         boolean var2;
         try {
            var2 = this.contains(var1);
         } catch (Throwable var32) {
            var10000 = var32;
            boolean var10001 = false;
            break label185;
         }

         if (var2) {
            // $VF: monitorexit
            return;
         }

         try {
            var2 = var1.contains(this);
         } catch (Throwable var31) {
            var10000 = var31;
            boolean var37 = false;
            break label185;
         }

         if (var2) {
            // $VF: monitorexit
            return;
         }

         try {
            if (this.referenceList == null) {
               Vector var3 = new Vector();
               this.referenceList = var3;
            }
         } catch (Throwable var30) {
            var10000 = var30;
            boolean var38 = false;
            break label185;
         }

         try {
            this.referenceList.add(var1);
         } catch (Throwable var29) {
            var10000 = var29;
            boolean var39 = false;
            break label185;
         }

         // $VF: monitorexit
         return;
      } else {
         label184:
         try {
            IllegalArgumentException var35 = new IllegalArgumentException("A null value cannot be added to a Marker as reference.");
            throw var35;
         } catch (Throwable var33) {
            var10000 = var33;
            boolean var40 = false;
            break label184;
         }
      }

      Throwable var34 = var10000;
      // $VF: monitorexit
      throw var34;
   }

   @Override
   public boolean contains(String var1) {
      if (var1 != null) {
         if (this.name.equals(var1)) {
            return true;
         } else {
            if (this.hasReferences()) {
               Iterator var2 = this.referenceList.iterator();

               while (var2.hasNext()) {
                  if (((Marker)var2.next()).contains(var1)) {
                     return true;
                  }
               }
            }

            return false;
         }
      } else {
         throw new IllegalArgumentException("Other cannot be null");
      }
   }

   @Override
   public boolean contains(Marker var1) {
      if (var1 != null) {
         if (this.equals(var1)) {
            return true;
         } else {
            if (this.hasReferences()) {
               Iterator var2 = this.referenceList.iterator();

               while (var2.hasNext()) {
                  if (((Marker)var2.next()).contains(var1)) {
                     return true;
                  }
               }
            }

            return false;
         }
      } else {
         throw new IllegalArgumentException("Other cannot be null");
      }
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 == null) {
         return false;
      } else if (!(var1 instanceof Marker)) {
         return false;
      } else {
         var1 = var1;
         return this.name.equals(var1.getName());
      }
   }

   @Override
   public String getName() {
      return this.name;
   }

   @Override
   public boolean hasChildren() {
      return this.hasReferences();
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public boolean hasReferences() {
      synchronized (this){} // $VF: monitorenter 

      boolean var2;
      label70: {
         label69: {
            Throwable var10000;
            label74: {
               List var3;
               try {
                  var3 = this.referenceList;
               } catch (Throwable var9) {
                  var10000 = var9;
                  boolean var10001 = false;
                  break label74;
               }

               if (var3 == null) {
                  break label69;
               }

               int var1;
               try {
                  var1 = var3.size();
               } catch (Throwable var8) {
                  var10000 = var8;
                  boolean var11 = false;
                  break label74;
               }

               if (var1 > 0) {
                  var2 = true;
                  break label70;
               }
               break label69;
            }

            Throwable var10 = var10000;
            // $VF: monitorexit
            throw var10;
         }

         var2 = false;
      }

      // $VF: monitorexit
      return var2;
   }

   @Override
   public int hashCode() {
      return this.name.hashCode();
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public Iterator<Marker> iterator() {
      synchronized (this){} // $VF: monitorenter 

      Throwable var10000;
      label80: {
         List var1;
         try {
            var1 = this.referenceList;
         } catch (Throwable var13) {
            var10000 = var13;
            boolean var10001 = false;
            break label80;
         }

         label77:
         if (var1 != null) {
            try {
               var14 = var1.iterator();
            } catch (Throwable var11) {
               var10000 = var11;
               boolean var17 = false;
               break label77;
            }

            // $VF: monitorexit
            return var14;
         } else {
            label76: {
               try {
                  var16 = Collections.emptyList().iterator();
               } catch (Throwable var12) {
                  var10000 = var12;
                  boolean var18 = false;
                  break label76;
               }

               // $VF: monitorexit
               return var16;
            }
         }
      }

      Throwable var15 = var10000;
      // $VF: monitorexit
      throw var15;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public boolean remove(Marker var1) {
      synchronized (this){} // $VF: monitorenter 

      Throwable var10000;
      label139: {
         List var4;
         try {
            var4 = this.referenceList;
         } catch (Throwable var16) {
            var10000 = var16;
            boolean var10001 = false;
            break label139;
         }

         if (var4 == null) {
            // $VF: monitorexit
            return false;
         }

         int var3;
         try {
            var3 = var4.size();
         } catch (Throwable var15) {
            var10000 = var15;
            boolean var18 = false;
            break label139;
         }

         int var2 = 0;

         while (true) {
            if (var2 >= var3) {
               // $VF: monitorexit
               return false;
            }

            label123: {
               try {
                  if (var1.equals(this.referenceList.get(var2))) {
                     this.referenceList.remove(var2);
                     break label123;
                  }
               } catch (Throwable var14) {
                  var10000 = var14;
                  boolean var19 = false;
                  break;
               }

               var2++;
               continue;
            }

            // $VF: monitorexit
            return true;
         }
      }

      Throwable var17 = var10000;
      // $VF: monitorexit
      throw var17;
   }

   @Override
   public String toString() {
      if (!this.hasReferences()) {
         return this.getName();
      } else {
         Iterator var1 = this.iterator();
         StringBuilder var2 = new StringBuilder(this.getName());
         var2.append(' ');
         var2.append(OPEN);

         while (var1.hasNext()) {
            var2.append(((Marker)var1.next()).getName());
            if (var1.hasNext()) {
               var2.append(SEP);
            }
         }

         var2.append(CLOSE);
         return var2.toString();
      }
   }
}
