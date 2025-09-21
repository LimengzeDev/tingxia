package com.hp.hpl.sparta;

import com.hp.hpl.sparta.xpath.Step;
import com.hp.hpl.sparta.xpath.XPath;
import com.hp.hpl.sparta.xpath.XPathException;
import java.io.IOException;
import java.io.Writer;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Vector;

public class Element extends Node {
   private static final boolean DEBUG = false;
   private Vector attributeNames_;
   private Hashtable attributes_;
   private Node firstChild_ = null;
   private Node lastChild_ = null;
   private String tagName_;

   Element() {
      this.attributes_ = null;
      this.attributeNames_ = null;
      this.tagName_ = null;
   }

   public Element(String var1) {
      this.attributes_ = null;
      this.attributeNames_ = null;
      this.tagName_ = null;
      this.tagName_ = Sparta.intern(var1);
   }

   private void checkInvariant() {
   }

   private boolean removeChildNoChecking(Node var1) {
      for (Node var2 = this.firstChild_; var2 != null; var2 = var2.getNextSibling()) {
         if (var2.equals(var1)) {
            if (this.firstChild_ == var2) {
               this.firstChild_ = var2.getNextSibling();
            }

            if (this.lastChild_ == var2) {
               this.lastChild_ = var2.getPreviousSibling();
            }

            var2.removeFromLinkedList();
            var2.setParentNode(null);
            var2.setOwnerDocument(null);
            return true;
         }
      }

      return false;
   }

   private void replaceChild_(Node var1, Node var2) throws DOMException {
      for (Node var3 = this.firstChild_; var3 != null; var3 = var3.getNextSibling()) {
         if (var3 == var2) {
            if (this.firstChild_ == var2) {
               this.firstChild_ = var1;
            }

            if (this.lastChild_ == var2) {
               this.lastChild_ = var1;
            }

            var2.replaceInLinkedList(var1);
            var1.setParentNode(this);
            var2.setParentNode(null);
            return;
         }
      }

      StringBuilder var4 = new StringBuilder();
      var4.append("Cannot find ");
      var4.append(var2);
      var4.append(" in ");
      var4.append(this);
      throw new DOMException((short)8, var4.toString());
   }

   private XPathVisitor visitor(String var1, boolean var2) throws XPathException {
      XPath var3 = XPath.get(var1);
      if (var3.isStringValue() != var2) {
         if (var2) {
            var1 = "evaluates to element not string";
         } else {
            var1 = "evaluates to string not element";
         }

         StringBuilder var4 = new StringBuilder();
         var4.append("\"");
         var4.append(var3);
         var4.append("\" evaluates to ");
         var4.append(var1);
         throw new XPathException(var3, var4.toString());
      } else {
         return new XPathVisitor(this, var3);
      }
   }

   public void appendChild(Node var1) {
      Object var2 = var1;
      if (!this.canHaveAsDescendent(var1)) {
         var2 = (Element)var1.clone();
      }

      this.appendChildNoChecking((Node)var2);
      this.notifyObservers();
   }

   void appendChildNoChecking(Node var1) {
      Element var2 = var1.getParentNode();
      if (var2 != null) {
         var2.removeChildNoChecking(var1);
      }

      var1.insertAtEndOfLinkedList(this.lastChild_);
      if (this.firstChild_ == null) {
         this.firstChild_ = var1;
      }

      var1.setParentNode(this);
      this.lastChild_ = var1;
      var1.setOwnerDocument(this.getOwnerDocument());
   }

   boolean canHaveAsDescendent(Node var1) {
      if (var1 == this) {
         return false;
      } else {
         Element var2 = this.getParentNode();
         return var2 == null ? true : var2.canHaveAsDescendent(var1);
      }
   }

   @Override
   public Object clone() {
      return this.cloneElement(true);
   }

   public Element cloneElement(boolean var1) {
      Element var3 = new Element(this.tagName_);
      Vector var2 = this.attributeNames_;
      if (var2 != null) {
         Enumeration var4 = var2.elements();

         while (var4.hasMoreElements()) {
            String var5 = (String)var4.nextElement();
            var3.setAttribute(var5, (String)this.attributes_.get(var5));
         }
      }

      if (var1) {
         for (Node var6 = this.firstChild_; var6 != null; var6 = var6.getNextSibling()) {
            var3.appendChild((Node)var6.clone());
         }
      }

      return var3;
   }

   public Element cloneShallow() {
      return this.cloneElement(false);
   }

   @Override
   protected int computeHashCode() {
      int var2 = this.tagName_.hashCode();
      Hashtable var3 = this.attributes_;
      int var1 = var2;
      if (var3 != null) {
         Enumeration var4 = var3.keys();

         while (true) {
            var1 = var2;
            if (!var4.hasMoreElements()) {
               break;
            }

            String var5 = (String)var4.nextElement();
            var2 = (var2 * 31 + var5.hashCode()) * 31 + ((String)this.attributes_.get(var5)).hashCode();
         }
      }

      for (Node var6 = this.firstChild_; var6 != null; var6 = var6.getNextSibling()) {
         var1 = var1 * 31 + var6.hashCode();
      }

      return var1;
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof Element)) {
         return false;
      } else {
         var1 = var1;
         if (!this.tagName_.equals(var1.tagName_)) {
            return false;
         } else {
            Hashtable var4 = this.attributes_;
            int var2;
            if (var4 == null) {
               var2 = 0;
            } else {
               var2 = var4.size();
            }

            var4 = var1.attributes_;
            int var3;
            if (var4 == null) {
               var3 = 0;
            } else {
               var3 = var4.size();
            }

            if (var2 != var3) {
               return false;
            } else {
               var4 = this.attributes_;
               if (var4 != null) {
                  Enumeration var5 = var4.keys();

                  while (var5.hasMoreElements()) {
                     String var10 = (String)var5.nextElement();
                     if (!((String)this.attributes_.get(var10)).equals((String)var1.attributes_.get(var10))) {
                        return false;
                     }
                  }
               }

               Node var11 = this.firstChild_;

               for (Node var7 = var1.firstChild_; var11 != null; var7 = var7.getNextSibling()) {
                  if (!var11.equals(var7)) {
                     return false;
                  }

                  var11 = var11.getNextSibling();
               }

               return true;
            }
         }
      }
   }

   public String getAttribute(String var1) {
      Hashtable var2 = this.attributes_;
      if (var2 == null) {
         var1 = null;
      } else {
         var1 = (String)var2.get(var1);
      }

      return var1;
   }

   public Enumeration getAttributeNames() {
      Vector var1 = this.attributeNames_;
      return var1 == null ? Document.EMPTY : var1.elements();
   }

   public Node getFirstChild() {
      return this.firstChild_;
   }

   public Node getLastChild() {
      return this.lastChild_;
   }

   public String getTagName() {
      return this.tagName_;
   }

   public void removeAttribute(String var1) {
      Hashtable var2 = this.attributes_;
      if (var2 != null) {
         var2.remove(var1);
         this.attributeNames_.removeElement(var1);
         this.notifyObservers();
      }
   }

   public void removeChild(Node var1) throws DOMException {
      if (this.removeChildNoChecking(var1)) {
         this.notifyObservers();
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append("Cannot find ");
         var2.append(var1);
         var2.append(" in ");
         var2.append(this);
         throw new DOMException((short)8, var2.toString());
      }
   }

   public void replaceChild(Element var1, Node var2) throws DOMException {
      this.replaceChild_(var1, var2);
      this.notifyObservers();
   }

   public void replaceChild(Text var1, Node var2) throws DOMException {
      this.replaceChild_(var1, var2);
      this.notifyObservers();
   }

   public void setAttribute(String var1, String var2) {
      if (this.attributes_ == null) {
         this.attributes_ = new Hashtable();
         this.attributeNames_ = new Vector();
      }

      if (this.attributes_.get(var1) == null) {
         this.attributeNames_.addElement(var1);
      }

      this.attributes_.put(var1, var2);
      this.notifyObservers();
   }

   public void setTagName(String var1) {
      this.tagName_ = Sparta.intern(var1);
      this.notifyObservers();
   }

   @Override
   void toString(Writer var1) throws IOException {
      for (Node var2 = this.firstChild_; var2 != null; var2 = var2.getNextSibling()) {
         var2.toString(var1);
      }
   }

   @Override
   public void toXml(Writer var1) throws IOException {
      StringBuilder var2 = new StringBuilder();
      var2.append("<");
      var2.append(this.tagName_);
      var1.write(var2.toString());
      Vector var6 = this.attributeNames_;
      if (var6 != null) {
         Enumeration var4 = var6.elements();

         while (var4.hasMoreElements()) {
            String var5 = (String)var4.nextElement();
            String var3 = (String)this.attributes_.get(var5);
            var2 = new StringBuilder();
            var2.append(" ");
            var2.append(var5);
            var2.append("=\"");
            var1.write(var2.toString());
            htmlEncode(var1, var3);
            var1.write("\"");
         }
      }

      if (this.firstChild_ == null) {
         var1.write("/>");
      } else {
         var1.write(">");

         for (Node var8 = this.firstChild_; var8 != null; var8 = var8.getNextSibling()) {
            var8.toXml(var1);
         }

         var2 = new StringBuilder();
         var2.append("</");
         var2.append(this.tagName_);
         var2.append(">");
         var1.write(var2.toString());
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public boolean xpathEnsure(String var1) throws ParseException {
      XPathException var10000;
      label82: {
         Element var5;
         try {
            var5 = this.xpathSelectElement(var1);
         } catch (XPathException var15) {
            var10000 = var15;
            boolean var10001 = false;
            break label82;
         }

         byte var3 = 0;
         if (var5 != null) {
            return false;
         }

         Enumeration var6;
         try {
            var17 = XPath.get(var1);
            var6 = var17.getSteps();
         } catch (XPathException var14) {
            var10000 = var14;
            boolean var23 = false;
            break label82;
         }

         int var2 = 0;

         while (true) {
            try {
               if (!var6.hasMoreElements()) {
                  break;
               }

               var6.nextElement();
            } catch (XPathException var13) {
               var10000 = var13;
               boolean var24 = false;
               break label82;
            }

            var2++;
         }

         int var4 = var2 - 1;

         Step[] var7;
         try {
            var7 = new Step[var4];
            var6 = var17.getSteps();
         } catch (XPathException var12) {
            var10000 = var12;
            boolean var25 = false;
            break label82;
         }

         for (int var16 = var3; var16 < var4; var16++) {
            try {
               var7[var16] = (Step)var6.nextElement();
            } catch (XPathException var11) {
               var10000 = var11;
               boolean var26 = false;
               break label82;
            }
         }

         try {
            var22 = (Step)var6.nextElement();
         } catch (XPathException var10) {
            var10000 = var10;
            boolean var27 = false;
            break label82;
         }

         if (var4 == 0) {
            var5 = this;
         } else {
            try {
               String var19 = XPath.get(var17.isAbsolute(), var7).toString();
               this.xpathEnsure(var19.toString());
               var5 = this.xpathSelectElement(var19);
            } catch (XPathException var9) {
               var10000 = var9;
               boolean var28 = false;
               break label82;
            }
         }

         try {
            var5.appendChildNoChecking(this.makeMatching(var5, var22, var1));
            return true;
         } catch (XPathException var8) {
            var10000 = var8;
            boolean var29 = false;
         }
      }

      XPathException var20 = var10000;
      throw new ParseException(var1, var20);
   }

   @Override
   public Element xpathSelectElement(String var1) throws ParseException {
      try {
         return this.visitor(var1, false).getFirstResultElement();
      } catch (XPathException var2) {
         throw new ParseException("XPath problem", var2);
      }
   }

   @Override
   public Enumeration xpathSelectElements(String var1) throws ParseException {
      try {
         return this.visitor(var1, false).getResultEnumeration();
      } catch (XPathException var2) {
         throw new ParseException("XPath problem", var2);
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
}
