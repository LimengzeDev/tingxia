package com.hp.hpl.sparta.xpath;

import java.io.IOException;

public class Step {
   public static Step DOT = new Step(ThisNodeTest.INSTANCE, TrueExpr.INSTANCE);
   private final boolean multiLevel_;
   private final NodeTest nodeTest_;
   private final BooleanExpr predicate_;

   Step(NodeTest var1, BooleanExpr var2) {
      this.nodeTest_ = var1;
      this.predicate_ = var2;
      this.multiLevel_ = false;
   }

   Step(XPath var1, boolean var2, SimpleStreamTokenizer var3) throws XPathException, IOException {
      this.multiLevel_ = var2;
      int var4 = var3.ttype;
      if (var4 != -3) {
         if (var4 != 42) {
            if (var4 != 46) {
               if (var4 != 64) {
                  throw new XPathException(var1, "at begininning of step", var3, "'.' or '*' or name");
               }

               if (var3.nextToken() != -3) {
                  throw new XPathException(var1, "after @ in node test", var3, "name");
               }

               this.nodeTest_ = new AttrTest(var3.sval);
            } else if (var3.nextToken() == 46) {
               this.nodeTest_ = ParentNodeTest.INSTANCE;
            } else {
               var3.pushBack();
               this.nodeTest_ = ThisNodeTest.INSTANCE;
            }
         } else {
            this.nodeTest_ = AllElementTest.INSTANCE;
         }
      } else if (var3.sval.equals("text")) {
         if (var3.nextToken() != 40 || var3.nextToken() != 41) {
            throw new XPathException(var1, "after text", var3, "()");
         }

         this.nodeTest_ = TextTest.INSTANCE;
      } else {
         this.nodeTest_ = new ElementTest(var3.sval);
      }

      if (var3.nextToken() == 91) {
         var3.nextToken();
         this.predicate_ = ExprFactory.createExpr(var1, var3);
         if (var3.ttype != 93) {
            throw new XPathException(var1, "after predicate expression", var3, "]");
         }

         var3.nextToken();
      } else {
         this.predicate_ = TrueExpr.INSTANCE;
      }
   }

   public NodeTest getNodeTest() {
      return this.nodeTest_;
   }

   public BooleanExpr getPredicate() {
      return this.predicate_;
   }

   public boolean isMultiLevel() {
      return this.multiLevel_;
   }

   public boolean isStringValue() {
      return this.nodeTest_.isStringValue();
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append(this.nodeTest_.toString());
      var1.append(this.predicate_.toString());
      return var1.toString();
   }
}
