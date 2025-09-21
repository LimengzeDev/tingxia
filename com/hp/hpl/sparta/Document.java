package com.hp.hpl.sparta;

import com.hp.hpl.sparta.xpath.Step;
import com.hp.hpl.sparta.xpath.XPath;
import com.hp.hpl.sparta.xpath.XPathException;
import java.io.IOException;
import java.io.Writer;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Vector;

public class Document extends Node {
   private static final boolean DEBUG = false;
   static final Enumeration EMPTY = new EmptyEnumeration();
   private static final Integer ONE = new Integer(1);
   private final Hashtable indexible_;
   private Sparta.Cache indices_;
   private Vector observers_;
   private Element rootElement_ = null;
   private String systemId_;

   public Document() {
      this.indices_ = Sparta.newCache();
      this.observers_ = new Vector();
      this.indexible_ = null;
      this.systemId_ = "MEMORY";
   }

   Document(String var1) {
      this.indices_ = Sparta.newCache();
      this.observers_ = new Vector();
      this.indexible_ = null;
      this.systemId_ = var1;
   }

   private XPathVisitor visitor(String var1, boolean var2) throws XPathException {
      String var3 = var1;
      if (var1.charAt(0) != '/') {
         StringBuilder var4 = new StringBuilder();
         var4.append("/");
         var4.append(var1);
         var3 = var4.toString();
      }

      return this.visitor(XPath.get(var3), var2);
   }

   public void addObserver(Document.Observer var1) {
      this.observers_.addElement(var1);
   }

   @Override
   public Object clone() {
      Document var1 = new Document(this.systemId_);
      var1.rootElement_ = (Element)this.rootElement_.clone();
      return var1;
   }

   @Override
   protected int computeHashCode() {
      return this.rootElement_.hashCode();
   }

   public void deleteObserver(Document.Observer var1) {
      this.observers_.removeElement(var1);
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof Document)) {
         return false;
      } else {
         var1 = var1;
         return this.rootElement_.equals(var1.rootElement_);
      }
   }

   public Element getDocumentElement() {
      return this.rootElement_;
   }

   public String getSystemId() {
      return this.systemId_;
   }

   void monitor(XPath var1) throws XPathException {
   }

   @Override
   void notifyObservers() {
      Enumeration var1 = this.observers_.elements();

      while (var1.hasMoreElements()) {
         ((Document.Observer)var1.nextElement()).update(this);
      }
   }

   public void setDocumentElement(Element var1) {
      this.rootElement_ = var1;
      var1.setOwnerDocument(this);
      this.notifyObservers();
   }

   public void setSystemId(String var1) {
      this.systemId_ = var1;
      this.notifyObservers();
   }

   @Override
   public String toString() {
      return this.systemId_;
   }

   @Override
   public void toString(Writer var1) throws IOException {
      this.rootElement_.toString(var1);
   }

   @Override
   public void toXml(Writer var1) throws IOException {
      var1.write("<?xml version=\"1.0\" ?>\n");
      this.rootElement_.toXml(var1);
   }

   XPathVisitor visitor(XPath var1, boolean var2) throws XPathException {
      if (var1.isStringValue() != var2) {
         String var3;
         if (var2) {
            var3 = "evaluates to element not string";
         } else {
            var3 = "evaluates to string not element";
         }

         StringBuilder var4 = new StringBuilder();
         var4.append("\"");
         var4.append(var1);
         var4.append("\" evaluates to ");
         var4.append(var3);
         throw new XPathException(var1, var4.toString());
      } else {
         return new XPathVisitor(this, var1);
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public boolean xpathEnsure(String var1) throws ParseException {
      XPathException var10000;
      label100: {
         try {
            if (this.xpathSelectElement(var1) != null) {
               return false;
            }
         } catch (XPathException var16) {
            var10000 = var16;
            boolean var10001 = false;
            break label100;
         }

         Enumeration var4;
         XPath var5;
         try {
            var5 = XPath.get(var1);
            var4 = var5.getSteps();
         } catch (XPathException var15) {
            var10000 = var15;
            boolean var24 = false;
            break label100;
         }

         int var2 = 0;

         while (true) {
            try {
               if (!var4.hasMoreElements()) {
                  break;
               }

               var4.nextElement();
            } catch (XPathException var14) {
               var10000 = var14;
               boolean var25 = false;
               break label100;
            }

            var2++;
         }

         Enumeration var6;
         try {
            var6 = var5.getSteps();
            var18 = (Step)var6.nextElement();
         } catch (XPathException var13) {
            var10000 = var13;
            boolean var26 = false;
            break label100;
         }

         int var3 = var2 - 1;

         try {
            var20 = new Step[var3];
         } catch (XPathException var12) {
            var10000 = var12;
            boolean var27 = false;
            break label100;
         }

         for (int var17 = 0; var17 < var3; var17++) {
            try {
               var20[var17] = (Step)var6.nextElement();
            } catch (XPathException var11) {
               var10000 = var11;
               boolean var28 = false;
               break label100;
            }
         }

         label102: {
            try {
               if (this.rootElement_ == null) {
                  this.setDocumentElement(this.makeMatching(null, var18, var1));
                  break label102;
               }
            } catch (XPathException var10) {
               var10000 = var10;
               boolean var29 = false;
               break label100;
            }

            try {
               StringBuilder var22 = new StringBuilder();
               var22.append("/");
               var22.append(var18);
               if (this.xpathSelectElement(var22.toString()) != null) {
                  break label102;
               }
            } catch (XPathException var9) {
               var10000 = var9;
               boolean var30 = false;
               break label100;
            }

            try {
               StringBuilder var21 = new StringBuilder();
               var21.append("Existing root element <");
               var21.append(this.rootElement_.getTagName());
               var21.append("...> does not match first step \"");
               var21.append(var18);
               var21.append("\" of \"");
               var21.append(var1);
               ParseException var23 = new ParseException(var21.toString());
               throw var23;
            } catch (XPathException var8) {
               var10000 = var8;
               boolean var31 = false;
               break label100;
            }
         }

         if (var3 == 0) {
            return true;
         }

         try {
            return this.rootElement_.xpathEnsure(XPath.get(false, var20).toString());
         } catch (XPathException var7) {
            var10000 = var7;
            boolean var32 = false;
         }
      }

      XPathException var19 = var10000;
      throw new ParseException(var1, var19);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public Document.Index xpathGetIndex(String var1) throws ParseException {
      XPathException var10000;
      label24: {
         Document.Index var3;
         try {
            var3 = (Document.Index)this.indices_.get(var1);
         } catch (XPathException var5) {
            var10000 = var5;
            boolean var10001 = false;
            break label24;
         }

         if (var3 != null) {
            return var3;
         }

         try {
            XPath var7 = XPath.get(var1);
            Document.Index var2 = new Document.Index(this, var7);
            this.indices_.put(var1, var2);
            return var2;
         } catch (XPathException var4) {
            var10000 = var4;
            boolean var8 = false;
         }
      }

      XPathException var6 = var10000;
      throw new ParseException("XPath problem", var6);
   }

   public boolean xpathHasIndex(String var1) {
      boolean var2;
      if (this.indices_.get(var1) != null) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   @Override
   public Element xpathSelectElement(String var1) throws ParseException {
      String var2 = var1;

      try {
         if (var1.charAt(0) != '/') {
            StringBuilder var5 = new StringBuilder();
            var5.append("/");
            var5.append(var1);
            var2 = var5.toString();
         }

         XPath var4 = XPath.get(var2);
         this.monitor(var4);
         return this.visitor(var4, false).getFirstResultElement();
      } catch (XPathException var3) {
         throw new ParseException("XPath problem", var3);
      }
   }

   @Override
   public Enumeration xpathSelectElements(String var1) throws ParseException {
      String var2 = var1;

      try {
         if (var1.charAt(0) != '/') {
            StringBuilder var5 = new StringBuilder();
            var5.append("/");
            var5.append(var1);
            var2 = var5.toString();
         }

         XPath var4 = XPath.get(var2);
         this.monitor(var4);
         return this.visitor(var4, false).getResultEnumeration();
      } catch (XPathException var3) {
         throw new ParseException("XPath problem", var3);
      }
   }

   @Override
   public String xpathSelectString(String var1) throws ParseException {
      try {
         return this.visitor(var1, true).getFirstResultString();
      } catch (XPathException var2) {
         throw new ParseException("XPath problem", var2);
      }
   }

   @Override
   public Enumeration xpathSelectStrings(String var1) throws ParseException {
      try {
         return this.visitor(var1, true).getResultEnumeration();
      } catch (XPathException var2) {
         throw new ParseException("XPath problem", var2);
      }
   }

   public class Index implements Document.Observer {
      private final String attrName_;
      private transient Sparta.Cache dict_;
      final Document this$0;
      private final XPath xpath_;

      Index(Document var1, XPath var2) throws XPathException {
         this.this$0 = var1;
         this.dict_ = null;
         this.attrName_ = var2.getIndexingAttrName();
         this.xpath_ = var2;
         var1.addObserver(this);
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      private void regenerate() throws ParseException {
         XPathException var10000;
         label37: {
            Enumeration var5;
            try {
               this.dict_ = Sparta.newCache();
               var5 = this.this$0.visitor(this.xpath_, false).getResultEnumeration();
            } catch (XPathException var9) {
               var10000 = var9;
               boolean var10001 = false;
               break label37;
            }

            while (true) {
               Vector var2;
               String var3;
               Element var4;
               try {
                  if (!var5.hasMoreElements()) {
                     return;
                  }

                  var4 = (Element)var5.nextElement();
                  var3 = var4.getAttribute(this.attrName_);
                  var2 = (Vector)this.dict_.get(var3);
               } catch (XPathException var8) {
                  var10000 = var8;
                  boolean var11 = false;
                  break;
               }

               Vector var1 = var2;
               if (var2 == null) {
                  try {
                     var1 = new Vector(1);
                     this.dict_.put(var3, var1);
                  } catch (XPathException var7) {
                     var10000 = var7;
                     boolean var12 = false;
                     break;
                  }
               }

               try {
                  var1.addElement(var4);
               } catch (XPathException var6) {
                  var10000 = var6;
                  boolean var13 = false;
                  break;
               }
            }
         }

         XPathException var10 = var10000;
         throw new ParseException("XPath problem", var10);
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      // $VF: Could not inline inconsistent finally blocks
      // $VF: Could not create synchronized statement, marking monitor enters and exits
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      public Enumeration get(String var1) throws ParseException {
         synchronized (this){} // $VF: monitorenter 

         label130: {
            Throwable var10000;
            label134: {
               try {
                  if (this.dict_ == null) {
                     this.regenerate();
                  }
               } catch (Throwable var21) {
                  var10000 = var21;
                  boolean var10001 = false;
                  break label134;
               }

               try {
                  var22 = (Vector)this.dict_.get(var1);
               } catch (Throwable var20) {
                  var10000 = var20;
                  boolean var25 = false;
                  break label134;
               }

               if (var22 == null) {
                  label120:
                  try {
                     var23 = Document.EMPTY;
                  } catch (Throwable var18) {
                     var10000 = var18;
                     boolean var26 = false;
                     break label120;
                  }
               } else {
                  label122:
                  try {
                     var23 = var22.elements();
                  } catch (Throwable var19) {
                     var10000 = var19;
                     boolean var27 = false;
                     break label122;
                  }
               }
               break label130;
            }

            Throwable var24 = var10000;
            // $VF: monitorexit
            throw var24;
         }

         // $VF: monitorexit
         return var23;
      }

      // $VF: Could not create synchronized statement, marking monitor enters and exits
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      public int size() throws ParseException {
         synchronized (this){} // $VF: monitorenter 

         int var1;
         try {
            if (this.dict_ == null) {
               this.regenerate();
            }

            var1 = this.dict_.size();
         } finally {
            // $VF: monitorexit
         }

         return var1;
      }

      // $VF: Could not create synchronized statement, marking monitor enters and exits
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      @Override
      public void update(Document var1) {
         synchronized (this){} // $VF: monitorenter 

         try {
            this.dict_ = null;
         } finally {
            // $VF: monitorexit
         }
      }
   }

   public interface Observer {
      void update(Document var1);
   }
}
