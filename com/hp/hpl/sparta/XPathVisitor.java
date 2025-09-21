package com.hp.hpl.sparta;

import com.hp.hpl.sparta.xpath.AllElementTest;
import com.hp.hpl.sparta.xpath.AttrEqualsExpr;
import com.hp.hpl.sparta.xpath.AttrExistsExpr;
import com.hp.hpl.sparta.xpath.AttrGreaterExpr;
import com.hp.hpl.sparta.xpath.AttrLessExpr;
import com.hp.hpl.sparta.xpath.AttrNotEqualsExpr;
import com.hp.hpl.sparta.xpath.AttrTest;
import com.hp.hpl.sparta.xpath.BooleanExpr;
import com.hp.hpl.sparta.xpath.ElementTest;
import com.hp.hpl.sparta.xpath.ParentNodeTest;
import com.hp.hpl.sparta.xpath.PositionEqualsExpr;
import com.hp.hpl.sparta.xpath.Step;
import com.hp.hpl.sparta.xpath.TextEqualsExpr;
import com.hp.hpl.sparta.xpath.TextExistsExpr;
import com.hp.hpl.sparta.xpath.TextNotEqualsExpr;
import com.hp.hpl.sparta.xpath.TextTest;
import com.hp.hpl.sparta.xpath.ThisNodeTest;
import com.hp.hpl.sparta.xpath.TrueExpr;
import com.hp.hpl.sparta.xpath.Visitor;
import com.hp.hpl.sparta.xpath.XPath;
import com.hp.hpl.sparta.xpath.XPathException;
import java.util.Enumeration;
import java.util.Vector;

class XPathVisitor implements Visitor {
   private static final Boolean FALSE = new Boolean(false);
   private static final Boolean TRUE = new Boolean(true);
   private Node contextNode_;
   private final XPathVisitor.BooleanStack exprStack_;
   private boolean multiLevel_;
   private Object node_;
   private Vector nodelistFiltered_;
   private final NodeListWithPosition nodelistRaw_ = new NodeListWithPosition();
   private Enumeration nodesetIterator_;
   private XPath xpath_;

   public XPathVisitor(Document var1, XPath var2) throws XPathException {
      this(var2, var1);
   }

   public XPathVisitor(Element var1, XPath var2) throws XPathException {
      this(var2, var1);
      if (var2.isAbsolute()) {
         throw new XPathException(var2, "Cannot use element as context node for absolute xpath");
      }
   }

   private XPathVisitor(XPath var1, Node var2) throws XPathException {
      this.nodelistFiltered_ = new Vector();
      this.nodesetIterator_ = null;
      this.node_ = null;
      this.exprStack_ = new XPathVisitor.BooleanStack();
      this.xpath_ = var1;
      this.contextNode_ = var2;
      Vector var4 = new Vector(1);
      this.nodelistFiltered_ = var4;
      var4.addElement(this.contextNode_);
      Enumeration var3 = var1.getSteps();

      while (var3.hasMoreElements()) {
         Step var5 = (Step)var3.nextElement();
         this.multiLevel_ = var5.isMultiLevel();
         this.nodesetIterator_ = null;
         var5.getNodeTest().accept(this);
         this.nodesetIterator_ = this.nodelistRaw_.iterator();
         this.nodelistFiltered_.removeAllElements();
         BooleanExpr var6 = var5.getPredicate();

         while (this.nodesetIterator_.hasMoreElements()) {
            this.node_ = this.nodesetIterator_.nextElement();
            var6.accept(this);
            if (this.exprStack_.pop()) {
               this.nodelistFiltered_.addElement(this.node_);
            }
         }
      }
   }

   private void accumulateElements(Document var1) {
      Element var2 = var1.getDocumentElement();
      this.nodelistRaw_.add(var2, 1);
      if (this.multiLevel_) {
         this.accumulateElements(var2);
      }
   }

   private void accumulateElements(Element var1) {
      Node var5 = var1.getFirstChild();
      int var3 = 0;

      while (var5 != null) {
         int var2 = var3;
         if (var5 instanceof Element) {
            NodeListWithPosition var4 = this.nodelistRaw_;
            var4.add(var5, ++var3);
            var2 = var3;
            if (this.multiLevel_) {
               this.accumulateElements((Element)var5);
               var2 = var3;
            }
         }

         var5 = var5.getNextSibling();
         var3 = var2;
      }
   }

   private void accumulateMatchingElements(Document var1, String var2) {
      Element var3 = var1.getDocumentElement();
      if (var3 != null) {
         if (var3.getTagName() == var2) {
            this.nodelistRaw_.add(var3, 1);
         }

         if (this.multiLevel_) {
            this.accumulateMatchingElements(var3, var2);
         }
      }
   }

   private void accumulateMatchingElements(Element var1, String var2) {
      Node var8 = var1.getFirstChild();
      int var4 = 0;

      while (var8 != null) {
         int var5 = var4;
         if (var8 instanceof Element) {
            Element var6 = (Element)var8;
            int var3 = var4;
            if (var6.getTagName() == var2) {
               NodeListWithPosition var7 = this.nodelistRaw_;
               var3 = var4 + 1;
               var7.add(var6, var3);
            }

            var5 = var3;
            if (this.multiLevel_) {
               this.accumulateMatchingElements(var6, var2);
               var5 = var3;
            }
         }

         var8 = var8.getNextSibling();
         var4 = var5;
      }
   }

   public Element getFirstResultElement() {
      Element var1;
      if (this.nodelistFiltered_.size() == 0) {
         var1 = null;
      } else {
         var1 = (Element)this.nodelistFiltered_.elementAt(0);
      }

      return var1;
   }

   public String getFirstResultString() {
      String var1;
      if (this.nodelistFiltered_.size() == 0) {
         var1 = null;
      } else {
         var1 = this.nodelistFiltered_.elementAt(0).toString();
      }

      return var1;
   }

   public Enumeration getResultEnumeration() {
      return this.nodelistFiltered_.elements();
   }

   @Override
   public void visit(AllElementTest var1) {
      Vector var3 = this.nodelistFiltered_;
      this.nodelistRaw_.removeAllElements();
      Enumeration var2 = var3.elements();

      while (var2.hasMoreElements()) {
         Object var4 = var2.nextElement();
         if (var4 instanceof Element) {
            this.accumulateElements((Element)var4);
         } else if (var4 instanceof Document) {
            this.accumulateElements((Document)var4);
         }
      }
   }

   @Override
   public void visit(AttrEqualsExpr var1) throws XPathException {
      XPathVisitor.BooleanStack var3 = (XPathVisitor.BooleanStack)this.node_;
      if (var3 instanceof Element) {
         var3 = ((Element)var3).getAttribute(var1.getAttrName());
         boolean var2 = var1.getAttrValue().equals(var3);
         var3 = this.exprStack_;
         Boolean var4;
         if (var2) {
            var4 = TRUE;
         } else {
            var4 = FALSE;
         }

         var3.push(var4);
      } else {
         throw new XPathException(this.xpath_, "Cannot test attribute of document");
      }
   }

   @Override
   public void visit(AttrExistsExpr var1) throws XPathException {
      XPathVisitor.BooleanStack var3 = (XPathVisitor.BooleanStack)this.node_;
      if (!(var3 instanceof Element)) {
         throw new XPathException(this.xpath_, "Cannot test attribute of document");
      } else {
         String var4 = ((Element)var3).getAttribute(var1.getAttrName());
         boolean var2;
         if (var4 != null && var4.length() > 0) {
            var2 = true;
         } else {
            var2 = false;
         }

         var3 = this.exprStack_;
         Boolean var5;
         if (var2) {
            var5 = TRUE;
         } else {
            var5 = FALSE;
         }

         var3.push(var5);
      }
   }

   @Override
   public void visit(AttrGreaterExpr var1) throws XPathException {
      XPathVisitor.BooleanStack var3 = (XPathVisitor.BooleanStack)this.node_;
      if (var3 instanceof Element) {
         boolean var2;
         if ((double)Long.parseLong(((Element)var3).getAttribute(var1.getAttrName())) > var1.getAttrValue()) {
            var2 = true;
         } else {
            var2 = false;
         }

         var3 = this.exprStack_;
         Boolean var4;
         if (var2) {
            var4 = TRUE;
         } else {
            var4 = FALSE;
         }

         var3.push(var4);
      } else {
         throw new XPathException(this.xpath_, "Cannot test attribute of document");
      }
   }

   @Override
   public void visit(AttrLessExpr var1) throws XPathException {
      XPathVisitor.BooleanStack var3 = (XPathVisitor.BooleanStack)this.node_;
      if (var3 instanceof Element) {
         boolean var2;
         if ((double)Long.parseLong(((Element)var3).getAttribute(var1.getAttrName())) < var1.getAttrValue()) {
            var2 = true;
         } else {
            var2 = false;
         }

         var3 = this.exprStack_;
         Boolean var4;
         if (var2) {
            var4 = TRUE;
         } else {
            var4 = FALSE;
         }

         var3.push(var4);
      } else {
         throw new XPathException(this.xpath_, "Cannot test attribute of document");
      }
   }

   @Override
   public void visit(AttrNotEqualsExpr var1) throws XPathException {
      XPathVisitor.BooleanStack var3 = (XPathVisitor.BooleanStack)this.node_;
      if (var3 instanceof Element) {
         var3 = ((Element)var3).getAttribute(var1.getAttrName());
         boolean var2 = var1.getAttrValue().equals(var3);
         var3 = this.exprStack_;
         Boolean var4;
         if (var2 ^ true) {
            var4 = TRUE;
         } else {
            var4 = FALSE;
         }

         var3.push(var4);
      } else {
         throw new XPathException(this.xpath_, "Cannot test attribute of document");
      }
   }

   @Override
   public void visit(AttrTest var1) {
      Vector var2 = this.nodelistFiltered_;
      this.nodelistRaw_.removeAllElements();
      Enumeration var4 = var2.elements();

      while (var4.hasMoreElements()) {
         Node var3 = (Node)var4.nextElement();
         if (var3 instanceof Element) {
            String var5 = ((Element)var3).getAttribute(var1.getAttrName());
            if (var5 != null) {
               this.nodelistRaw_.add(var5);
            }
         }
      }
   }

   @Override
   public void visit(ElementTest var1) {
      String var4 = var1.getTagName();
      Vector var5 = this.nodelistFiltered_;
      int var3 = var5.size();
      this.nodelistRaw_.removeAllElements();

      for (int var2 = 0; var2 < var3; var2++) {
         Object var6 = var5.elementAt(var2);
         if (var6 instanceof Element) {
            this.accumulateMatchingElements((Element)var6, var4);
         } else if (var6 instanceof Document) {
            this.accumulateMatchingElements((Document)var6, var4);
         }
      }
   }

   @Override
   public void visit(ParentNodeTest var1) throws XPathException {
      this.nodelistRaw_.removeAllElements();
      Element var2 = this.contextNode_.getParentNode();
      if (var2 != null) {
         this.nodelistRaw_.add(var2, 1);
      } else {
         throw new XPathException(this.xpath_, "Illegal attempt to apply \"..\" to node with no parent.");
      }
   }

   @Override
   public void visit(PositionEqualsExpr var1) throws XPathException {
      XPathVisitor.BooleanStack var3 = (XPathVisitor.BooleanStack)this.node_;
      if (var3 instanceof Element) {
         var3 = (Element)var3;
         boolean var2;
         if (this.nodelistRaw_.position((Node)var3) == var1.getPosition()) {
            var2 = true;
         } else {
            var2 = false;
         }

         var3 = this.exprStack_;
         Boolean var4;
         if (var2) {
            var4 = TRUE;
         } else {
            var4 = FALSE;
         }

         var3.push(var4);
      } else {
         throw new XPathException(this.xpath_, "Cannot test position of document");
      }
   }

   @Override
   public void visit(TextEqualsExpr var1) throws XPathException {
      Object var2 = this.node_;
      if (var2 instanceof Element) {
         for (Node var3 = ((Element)var2).getFirstChild(); var3 != null; var3 = var3.getNextSibling()) {
            if (var3 instanceof Text && ((Text)var3).getData().equals(var1.getValue())) {
               this.exprStack_.push(TRUE);
               return;
            }
         }

         this.exprStack_.push(FALSE);
      } else {
         throw new XPathException(this.xpath_, "Cannot test attribute of document");
      }
   }

   @Override
   public void visit(TextExistsExpr var1) throws XPathException {
      Object var2 = this.node_;
      if (var2 instanceof Element) {
         for (Node var3 = ((Element)var2).getFirstChild(); var3 != null; var3 = var3.getNextSibling()) {
            if (var3 instanceof Text) {
               this.exprStack_.push(TRUE);
               return;
            }
         }

         this.exprStack_.push(FALSE);
      } else {
         throw new XPathException(this.xpath_, "Cannot test attribute of document");
      }
   }

   @Override
   public void visit(TextNotEqualsExpr var1) throws XPathException {
      Object var2 = this.node_;
      if (var2 instanceof Element) {
         for (Node var3 = ((Element)var2).getFirstChild(); var3 != null; var3 = var3.getNextSibling()) {
            if (var3 instanceof Text && !((Text)var3).getData().equals(var1.getValue())) {
               this.exprStack_.push(TRUE);
               return;
            }
         }

         this.exprStack_.push(FALSE);
      } else {
         throw new XPathException(this.xpath_, "Cannot test attribute of document");
      }
   }

   @Override
   public void visit(TextTest var1) {
      Vector var3 = this.nodelistFiltered_;
      this.nodelistRaw_.removeAllElements();
      Enumeration var2 = var3.elements();

      while (var2.hasMoreElements()) {
         Object var4 = var2.nextElement();
         if (var4 instanceof Element) {
            for (Node var5 = ((Element)var4).getFirstChild(); var5 != null; var5 = var5.getNextSibling()) {
               if (var5 instanceof Text) {
                  this.nodelistRaw_.add(((Text)var5).getData());
               }
            }
         }
      }
   }

   @Override
   public void visit(ThisNodeTest var1) {
      this.nodelistRaw_.removeAllElements();
      this.nodelistRaw_.add(this.contextNode_, 1);
   }

   @Override
   public void visit(TrueExpr var1) {
      this.exprStack_.push(TRUE);
   }

   private static class BooleanStack {
      private XPathVisitor.BooleanStack.Item top_ = null;

      private BooleanStack() {
      }

      Boolean pop() {
         Boolean var1 = this.top_.bool;
         this.top_ = this.top_.prev;
         return var1;
      }

      void push(Boolean var1) {
         this.top_ = new XPathVisitor.BooleanStack.Item(var1, this.top_);
      }

      private static class Item {
         final Boolean bool;
         final XPathVisitor.BooleanStack.Item prev;

         Item(Boolean var1, XPathVisitor.BooleanStack.Item var2) {
            this.bool = var1;
            this.prev = var2;
         }
      }
   }
}
