package com.hp.hpl.sparta;

import java.io.IOException;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Vector;

class NodeListWithPosition {
   private static final Integer EIGHT = new Integer(8);
   private static final Integer FIVE = new Integer(5);
   private static final Integer FOUR = new Integer(4);
   private static final Integer NINE = new Integer(9);
   private static final Integer ONE = new Integer(1);
   private static final Integer SEVEN = new Integer(7);
   private static final Integer SIX = new Integer(6);
   private static final Integer TEN = new Integer(10);
   private static final Integer THREE = new Integer(3);
   private static final Integer TWO = new Integer(2);
   private Hashtable positions_;
   private final Vector vector_ = new Vector();

   NodeListWithPosition() {
      this.positions_ = new Hashtable();
   }

   private static Integer identity(Node var0) {
      return new Integer(System.identityHashCode(var0));
   }

   void add(Node var1, int var2) {
      this.vector_.addElement(var1);
      Integer var3;
      switch (var2) {
         case 1:
            var3 = ONE;
            break;
         case 2:
            var3 = TWO;
            break;
         case 3:
            var3 = THREE;
            break;
         case 4:
            var3 = FOUR;
            break;
         case 5:
            var3 = FIVE;
            break;
         case 6:
            var3 = SIX;
            break;
         case 7:
            var3 = SEVEN;
            break;
         case 8:
            var3 = EIGHT;
            break;
         case 9:
            var3 = NINE;
            break;
         case 10:
            var3 = TEN;
            break;
         default:
            var3 = new Integer(var2);
      }

      this.positions_.put(identity(var1), var3);
   }

   void add(String var1) {
      this.vector_.addElement(var1);
   }

   Enumeration iterator() {
      return this.vector_.elements();
   }

   int position(Node var1) {
      return (Integer)this.positions_.get(identity(var1));
   }

   void removeAllElements() {
      this.vector_.removeAllElements();
      this.positions_.clear();
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   @Override
   public String toString() {
      IOException var10000;
      label43: {
         StringBuffer var1;
         Enumeration var2;
         try {
            var1 = new StringBuffer("{ ");
            var2 = this.vector_.elements();
         } catch (IOException var7) {
            var10000 = var7;
            boolean var10001 = false;
            break label43;
         }

         label42:
         while (true) {
            while (true) {
               Object var3;
               try {
                  if (!var2.hasMoreElements()) {
                     break;
                  }

                  var3 = (StringBuilder)var2.nextElement();
                  if (var3 instanceof String) {
                     StringBuilder var11 = new StringBuilder();
                     var11.append("String(");
                     var11.append((Object)var3);
                     var11.append(") ");
                     var1.append(var11.toString());
                     continue;
                  }
               } catch (IOException var8) {
                  var10000 = var8;
                  boolean var12 = false;
                  break label42;
               }

               try {
                  Node var4 = (Node)var3;
                  var3 = new StringBuilder();
                  var3.append("Node(");
                  var3.append(var4.toXml());
                  var3.append(")[");
                  var3.append(this.positions_.get(identity(var4)));
                  var3.append("] ");
                  var1.append(var3.toString());
               } catch (IOException var6) {
                  var10000 = var6;
                  boolean var13 = false;
                  break label42;
               }
            }

            try {
               var1.append("}");
               return var1.toString();
            } catch (IOException var5) {
               var10000 = var5;
               boolean var14 = false;
               break;
            }
         }
      }

      IOException var9 = var10000;
      return var9.toString();
   }
}
