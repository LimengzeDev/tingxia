package com.hp.hpl.sparta.xpath;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Reader;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Stack;

public class XPath {
   private static final int ASSERTION = 0;
   private static Hashtable cache_ = new Hashtable();
   private boolean absolute_;
   private Stack steps_ = new Stack();
   private String string_;

   private XPath(String var1) throws XPathException {
      this(var1, new InputStreamReader(new ByteArrayInputStream(var1.getBytes())));
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   private XPath(String var1, Reader var2) throws XPathException {
      IOException var10000;
      label82: {
         boolean var3;
         label77: {
            label76: {
               label75: {
                  try {
                     this.string_ = var1;
                     var12 = new SimpleStreamTokenizer(var2);
                     var12.ordinaryChar('/');
                     var12.ordinaryChar('.');
                     var12.wordChars(':', ':');
                     var12.wordChars('_', '_');
                     if (var12.nextToken() == 47) {
                        this.absolute_ = true;
                        if (var12.nextToken() == 47) {
                           var12.nextToken();
                           break label76;
                        }
                        break label75;
                     }
                  } catch (IOException var11) {
                     var10000 = var11;
                     boolean var10001 = false;
                     break label82;
                  }

                  try {
                     this.absolute_ = false;
                  } catch (IOException var8) {
                     var10000 = var8;
                     boolean var19 = false;
                     break label82;
                  }
               }

               var3 = false;
               break label77;
            }

            var3 = true;
         }

         try {
            Stack var4 = this.steps_;
            Step var14 = new Step(this, var3, var12);
            var4.push(var14);
         } catch (IOException var7) {
            var10000 = var7;
            boolean var20 = false;
            break label82;
         }

         while (true) {
            label62: {
               label61: {
                  try {
                     if (var12.ttype != 47) {
                        break;
                     }

                     if (var12.nextToken() == 47) {
                        var12.nextToken();
                        break label61;
                     }
                  } catch (IOException var10) {
                     var10000 = var10;
                     boolean var21 = false;
                     break label82;
                  }

                  var3 = false;
                  break label62;
               }

               var3 = true;
            }

            try {
               Stack var18 = this.steps_;
               Step var15 = new Step(this, var3, var12);
               var18.push(var15);
            } catch (IOException var6) {
               var10000 = var6;
               boolean var22 = false;
               break label82;
            }
         }

         try {
            if (var12.ttype == -1) {
               return;
            }
         } catch (IOException var9) {
            var10000 = var9;
            boolean var23 = false;
            break label82;
         }

         try {
            XPathException var16 = new XPathException(this, "at end of XPATH expression", var12, "end of expression");
            throw var16;
         } catch (IOException var5) {
            var10000 = var5;
            boolean var24 = false;
         }
      }

      IOException var13 = var10000;
      throw new XPathException(this, var13);
   }

   private XPath(boolean var1, Step[] var2) {
      for (int var3 = 0; var3 < var2.length; var3++) {
         this.steps_.addElement(var2[var3]);
      }

      this.absolute_ = var1;
      this.string_ = null;
   }

   private String generateString() {
      StringBuffer var3 = new StringBuffer();
      Enumeration var2 = this.steps_.elements();

      for (boolean var1 = true; var2.hasMoreElements(); var1 = false) {
         Step var4 = (Step)var2.nextElement();
         if (!var1 || this.absolute_) {
            var3.append('/');
            if (var4.isMultiLevel()) {
               var3.append('/');
            }
         }

         var3.append(var4.toString());
      }

      return var3.toString();
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static XPath get(String var0) throws XPathException {
      Hashtable var3 = cache_;
      synchronized (var3){} // $VF: monitorenter 

      Throwable var10000;
      label128: {
         XPath var2;
         try {
            var2 = (XPath)cache_.get(var0);
         } catch (Throwable var23) {
            var10000 = var23;
            boolean var10001 = false;
            break label128;
         }

         XPath var1 = var2;
         if (var2 == null) {
            try {
               var1 = new XPath(var0);
               cache_.put(var0, var1);
            } catch (Throwable var22) {
               var10000 = var22;
               boolean var25 = false;
               break label128;
            }
         }

         label117:
         try {
            // $VF: monitorexit
            return var1;
         } catch (Throwable var21) {
            var10000 = var21;
            boolean var26 = false;
            break label117;
         }
      }

      while (true) {
         Throwable var24 = var10000;

         try {
            // $VF: monitorexit
            throw var24;
         } catch (Throwable var20) {
            var10000 = var20;
            boolean var27 = false;
            continue;
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static XPath get(boolean var0, Step[] var1) {
      XPath var3 = new XPath(var0, var1);
      String var4 = var3.toString();
      Hashtable var25 = cache_;
      synchronized (var25){} // $VF: monitorenter 

      Throwable var10000;
      label116: {
         XPath var2;
         try {
            var2 = (XPath)cache_.get(var4);
         } catch (Throwable var24) {
            var10000 = var24;
            boolean var10001 = false;
            break label116;
         }

         if (var2 == null) {
            label110:
            try {
               cache_.put(var4, var3);
               // $VF: monitorexit
               return var3;
            } catch (Throwable var22) {
               var10000 = var22;
               boolean var27 = false;
               break label110;
            }
         } else {
            label112:
            try {
               // $VF: monitorexit
               return var2;
            } catch (Throwable var23) {
               var10000 = var23;
               boolean var28 = false;
               break label112;
            }
         }
      }

      while (true) {
         Throwable var26 = var10000;

         try {
            // $VF: monitorexit
            throw var26;
         } catch (Throwable var21) {
            var10000 = var21;
            boolean var29 = false;
            continue;
         }
      }
   }

   public static boolean isStringValue(String var0) throws XPathException, IOException {
      return get(var0).isStringValue();
   }

   @Override
   public Object clone() {
      int var2 = this.steps_.size();
      Step[] var3 = new Step[var2];
      Enumeration var4 = this.steps_.elements();

      for (int var1 = 0; var1 < var2; var1++) {
         var3[var1] = (Step)var4.nextElement();
      }

      return new XPath(this.absolute_, var3);
   }

   public String getIndexingAttrName() throws XPathException {
      BooleanExpr var1 = ((Step)this.steps_.peek()).getPredicate();
      if (var1 instanceof AttrExistsExpr) {
         return ((AttrExistsExpr)var1).getAttrName();
      } else {
         throw new XPathException(this, "has no indexing attribute name (must end with predicate of the form [@attrName]");
      }
   }

   public String getIndexingAttrNameOfEquals() throws XPathException {
      BooleanExpr var1 = ((Step)this.steps_.peek()).getPredicate();
      return var1 instanceof AttrEqualsExpr ? ((AttrEqualsExpr)var1).getAttrName() : null;
   }

   public Enumeration getSteps() {
      return this.steps_.elements();
   }

   public boolean isAbsolute() {
      return this.absolute_;
   }

   public boolean isStringValue() {
      return ((Step)this.steps_.peek()).isStringValue();
   }

   @Override
   public String toString() {
      if (this.string_ == null) {
         this.string_ = this.generateString();
      }

      return this.string_;
   }
}
