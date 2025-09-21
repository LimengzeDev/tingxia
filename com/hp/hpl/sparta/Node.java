package com.hp.hpl.sparta;

import com.hp.hpl.sparta.xpath.AttrEqualsExpr;
import com.hp.hpl.sparta.xpath.AttrExistsExpr;
import com.hp.hpl.sparta.xpath.AttrGreaterExpr;
import com.hp.hpl.sparta.xpath.AttrLessExpr;
import com.hp.hpl.sparta.xpath.AttrNotEqualsExpr;
import com.hp.hpl.sparta.xpath.BooleanExprVisitor;
import com.hp.hpl.sparta.xpath.ElementTest;
import com.hp.hpl.sparta.xpath.NodeTest;
import com.hp.hpl.sparta.xpath.PositionEqualsExpr;
import com.hp.hpl.sparta.xpath.Step;
import com.hp.hpl.sparta.xpath.TextEqualsExpr;
import com.hp.hpl.sparta.xpath.TextExistsExpr;
import com.hp.hpl.sparta.xpath.TextNotEqualsExpr;
import com.hp.hpl.sparta.xpath.TrueExpr;
import com.hp.hpl.sparta.xpath.XPath;
import com.hp.hpl.sparta.xpath.XPathException;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.util.Enumeration;
import java.util.Vector;

public abstract class Node {
   private Object annotation_;
   private Document doc_ = null;
   private int hash_;
   private Node nextSibling_;
   private Element parentNode_ = null;
   private Node previousSibling_ = null;

   public Node() {
      this.nextSibling_ = null;
      this.annotation_ = null;
      this.hash_ = 0;
   }

   protected static void htmlEncode(Writer var0, String var1) throws IOException {
      int var5 = var1.length();
      int var2 = 0;
      int var3 = 0;

      while (var2 < var5) {
         int var4 = var1.charAt(var2);
         String var8;
         if (var4 >= 128) {
            StringBuilder var6 = new StringBuilder();
            var6.append("&#");
            var6.append(var4);
            var6.append(";");
            var8 = var6.toString();
         } else if (var4 != 34) {
            if (var4 != 60) {
               if (var4 != 62) {
                  if (var4 != 38) {
                     if (var4 != 39) {
                        var8 = null;
                     } else {
                        var8 = "&#39;";
                     }
                  } else {
                     var8 = "&amp;";
                  }
               } else {
                  var8 = "&gt;";
               }
            } else {
               var8 = "&lt;";
            }
         } else {
            var8 = "&quot;";
         }

         var4 = var3;
         if (var8 != null) {
            var0.write(var1, var3, var2 - var3);
            var0.write(var8);
            var4 = var2 + 1;
         }

         var2++;
         var3 = var4;
      }

      if (var3 < var5) {
         var0.write(var1, var3, var5 - var3);
      }
   }

   @Override
   public abstract Object clone();

   protected abstract int computeHashCode();

   public Object getAnnotation() {
      return this.annotation_;
   }

   public Node getNextSibling() {
      return this.nextSibling_;
   }

   public Document getOwnerDocument() {
      return this.doc_;
   }

   public Element getParentNode() {
      return this.parentNode_;
   }

   public Node getPreviousSibling() {
      return this.previousSibling_;
   }

   @Override
   public int hashCode() {
      if (this.hash_ == 0) {
         this.hash_ = this.computeHashCode();
      }

      return this.hash_;
   }

   void insertAtEndOfLinkedList(Node var1) {
      this.previousSibling_ = var1;
      if (var1 != null) {
         var1.nextSibling_ = this;
      }
   }

   Element makeMatching(Element var1, Step var2, String var3) throws ParseException, XPathException {
      NodeTest var4 = var2.getNodeTest();
      if (var4 instanceof ElementTest) {
         String var7 = ((ElementTest)var4).getTagName();
         Element var5 = new Element(var7);
         var2.getPredicate().accept(new BooleanExprVisitor(this, var5, var1, var3, var7) {
            final Node this$0;
            final String val$msgContext;
            final Element val$newChild;
            final Element val$parent;
            final String val$tagName;

            {
               this.this$0 = var1;
               this.val$newChild = var2;
               this.val$parent = var3;
               this.val$msgContext = var4;
               this.val$tagName = var5;
            }

            @Override
            public void visit(AttrEqualsExpr var1) throws XPathException {
               this.val$newChild.setAttribute(var1.getAttrName(), var1.getAttrValue());
            }

            @Override
            public void visit(AttrExistsExpr var1) throws XPathException {
               this.val$newChild.setAttribute(var1.getAttrName(), "something");
            }

            @Override
            public void visit(AttrGreaterExpr var1) throws XPathException {
               this.val$newChild.setAttribute(var1.getAttrName(), Long.toString(Long.MAX_VALUE));
            }

            @Override
            public void visit(AttrLessExpr var1) throws XPathException {
               this.val$newChild.setAttribute(var1.getAttrName(), Long.toString(Long.MIN_VALUE));
            }

            @Override
            public void visit(AttrNotEqualsExpr var1) throws XPathException {
               Element var4 = this.val$newChild;
               String var2 = var1.getAttrName();
               StringBuilder var3 = new StringBuilder();
               var3.append("not ");
               var3.append(var1.getAttrValue());
               var4.setAttribute(var2, var3.toString());
            }

            @Override
            public void visit(PositionEqualsExpr var1) throws XPathException {
               int var4 = var1.getPosition();
               Element var5 = this.val$parent;
               byte var3 = 1;
               int var2 = var3;
               if (var5 == null) {
                  if (var4 != 1) {
                     throw new XPathException(XPath.get(this.val$msgContext), "Position of root node must be 1");
                  }

                  var2 = var3;
               }

               while (var2 < var4) {
                  this.val$parent.appendChild(new Element(this.val$tagName));
                  var2++;
               }
            }

            @Override
            public void visit(TextEqualsExpr var1) throws XPathException {
               this.val$newChild.appendChild(new Text(var1.getValue()));
            }

            @Override
            public void visit(TextExistsExpr var1) throws XPathException {
               this.val$newChild.appendChild(new Text("something"));
            }

            @Override
            public void visit(TextNotEqualsExpr var1) throws XPathException {
               Element var2 = this.val$newChild;
               StringBuilder var3 = new StringBuilder();
               var3.append("not ");
               var3.append(var1.getValue());
               var2.appendChild(new Text(var3.toString()));
            }

            @Override
            public void visit(TrueExpr var1) {
            }
         });
         return var5;
      } else {
         StringBuilder var6 = new StringBuilder();
         var6.append("\"");
         var6.append(var4);
         var6.append("\" in \"");
         var6.append(var3);
         var6.append("\" is not an element test");
         throw new ParseException(var6.toString());
      }
   }

   void notifyObservers() {
      this.hash_ = 0;
      Document var1 = this.doc_;
      if (var1 != null) {
         var1.notifyObservers();
      }
   }

   void removeFromLinkedList() {
      Node var1 = this.previousSibling_;
      if (var1 != null) {
         var1.nextSibling_ = this.nextSibling_;
      }

      Node var2 = this.nextSibling_;
      if (var2 != null) {
         var2.previousSibling_ = var1;
      }

      this.nextSibling_ = null;
      this.previousSibling_ = null;
   }

   void replaceInLinkedList(Node var1) {
      Node var2 = this.previousSibling_;
      if (var2 != null) {
         var2.nextSibling_ = var1;
      }

      var2 = this.nextSibling_;
      if (var2 != null) {
         var2.previousSibling_ = var1;
      }

      var1.nextSibling_ = var2;
      var1.previousSibling_ = this.previousSibling_;
      this.nextSibling_ = null;
      this.previousSibling_ = null;
   }

   public void setAnnotation(Object var1) {
      this.annotation_ = var1;
   }

   void setOwnerDocument(Document var1) {
      this.doc_ = var1;
   }

   void setParentNode(Element var1) {
      this.parentNode_ = var1;
   }

   @Override
   public String toString() {
      try {
         ByteArrayOutputStream var2 = new ByteArrayOutputStream();
         OutputStreamWriter var1 = new OutputStreamWriter(var2);
         this.toString(var1);
         var1.flush();
         return new String(var2.toByteArray());
      } catch (IOException var3) {
         return super.toString();
      }
   }

   abstract void toString(Writer var1) throws IOException;

   public String toXml() throws IOException {
      ByteArrayOutputStream var1 = new ByteArrayOutputStream();
      OutputStreamWriter var2 = new OutputStreamWriter(var1);
      this.toXml(var2);
      var2.flush();
      return new String(var1.toByteArray());
   }

   abstract void toXml(Writer var1) throws IOException;

   public abstract Element xpathSelectElement(String var1) throws ParseException;

   public abstract Enumeration xpathSelectElements(String var1) throws ParseException;

   public abstract String xpathSelectString(String var1) throws ParseException;

   public abstract Enumeration xpathSelectStrings(String var1) throws ParseException;

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public boolean xpathSetStrings(String var1, String var2) throws ParseException {
      DOMException var10000;
      label187: {
         label190: {
            int var4;
            try {
               var4 = var1.lastIndexOf(47);
            } catch (DOMException var37) {
               var10000 = var37;
               boolean var54 = false;
               break label187;
            } catch (IndexOutOfBoundsException var38) {
               boolean var10001 = false;
               break label190;
            }

            int var3 = var4 + 1;

            label191: {
               try {
                  if (!var1.substring(var3).equals("text()") && var1.charAt(var3) != '@') {
                     break label191;
                  }
               } catch (DOMException var35) {
                  var10000 = var35;
                  boolean var56 = false;
                  break label187;
               } catch (IndexOutOfBoundsException var36) {
                  boolean var55 = false;
                  break label190;
               }

               boolean var5 = false;

               String var48;
               Enumeration var52;
               label171: {
                  label207: {
                     try {
                        var8 = var1.substring(0, var4);
                        if (var1.charAt(var3) == '@') {
                           var48 = var1.substring(var4 + 2);
                           if (var48.length() == 0) {
                              break label207;
                           }

                           var52 = this.xpathSelectElements(var8);
                           break label171;
                        }
                     } catch (DOMException var33) {
                        var10000 = var33;
                        boolean var58 = false;
                        break label187;
                     } catch (IndexOutOfBoundsException var34) {
                        boolean var57 = false;
                        break label190;
                     }

                     Enumeration var9;
                     try {
                        var9 = this.xpathSelectElements(var8);
                        var5 = var9.hasMoreElements();
                     } catch (DOMException var31) {
                        var10000 = var31;
                        boolean var60 = false;
                        break label187;
                     } catch (IndexOutOfBoundsException var32) {
                        boolean var59 = false;
                        break label190;
                     }

                     label156:
                     while (true) {
                        Vector var10;
                        try {
                           if (!var9.hasMoreElements()) {
                              return var5;
                           }

                           var51 = (Element)var9.nextElement();
                           var10 = new Vector();
                           var7 = var51.getFirstChild();
                        } catch (DOMException var29) {
                           var10000 = var29;
                           boolean var62 = false;
                           break label187;
                        } catch (IndexOutOfBoundsException var30) {
                           boolean var61 = false;
                           break label190;
                        }

                        while (var7 != null) {
                           try {
                              if (var7 instanceof Text) {
                                 var10.addElement((Text)var7);
                              }
                           } catch (DOMException var27) {
                              var10000 = var27;
                              boolean var64 = false;
                              break label187;
                           } catch (IndexOutOfBoundsException var28) {
                              boolean var63 = false;
                              break label190;
                           }

                           try {
                              var7 = var7.getNextSibling();
                           } catch (DOMException var21) {
                              var10000 = var21;
                              boolean var66 = false;
                              break label187;
                           } catch (IndexOutOfBoundsException var22) {
                              boolean var65 = false;
                              break label190;
                           }
                        }

                        label195: {
                           try {
                              if (var10.size() == 0) {
                                 Text var47 = new Text(var2);
                                 if (var47.getData().length() <= 0) {
                                    continue;
                                 }

                                 var51.appendChild(var47);
                                 break label195;
                              }
                           } catch (DOMException var25) {
                              var10000 = var25;
                              boolean var68 = false;
                              break label187;
                           } catch (IndexOutOfBoundsException var26) {
                              boolean var67 = false;
                              break label190;
                           }

                           try {
                              var46 = (Text)var10.elementAt(0);
                           } catch (DOMException var19) {
                              var10000 = var19;
                              boolean var70 = false;
                              break label187;
                           } catch (IndexOutOfBoundsException var20) {
                              boolean var69 = false;
                              break label190;
                           }

                           label131: {
                              try {
                                 if (var46.getData().equals(var2)) {
                                    break label131;
                                 }

                                 var10.removeElementAt(0);
                                 var46.setData(var2);
                              } catch (DOMException var23) {
                                 var10000 = var23;
                                 boolean var72 = false;
                                 break label187;
                              } catch (IndexOutOfBoundsException var24) {
                                 boolean var71 = false;
                                 break label190;
                              }

                              var5 = true;
                           }

                           var3 = 0;

                           while (true) {
                              try {
                                 if (var3 >= var10.size()) {
                                    continue label156;
                                 }

                                 var51.removeChild((Text)var10.elementAt(var3));
                              } catch (DOMException var17) {
                                 var10000 = var17;
                                 boolean var74 = false;
                                 break label187;
                              } catch (IndexOutOfBoundsException var18) {
                                 boolean var73 = false;
                                 break label190;
                              }

                              var3++;
                              var5 = true;
                           }
                        }

                        var5 = true;
                     }
                  }

                  try {
                     StringBuilder var40 = new StringBuilder();
                     var40.append("Xpath expression \"");
                     var40.append(var1);
                     var40.append("\" specifies zero-length attribute name\"");
                     ParseException var49 = new ParseException(var40.toString());
                     throw var49;
                  } catch (DOMException var15) {
                     var10000 = var15;
                     boolean var78 = false;
                     break label187;
                  } catch (IndexOutOfBoundsException var16) {
                     boolean var77 = false;
                     break label190;
                  }
               }

               while (true) {
                  boolean var6 = var5;

                  try {
                     if (!var52.hasMoreElements()) {
                        return var6;
                     }

                     Element var53 = (Element)var52.nextElement();
                     if (var2.equals(var53.getAttribute(var48))) {
                        continue;
                     }

                     var53.setAttribute(var48, var2);
                  } catch (DOMException var13) {
                     var10000 = var13;
                     boolean var76 = false;
                     break label187;
                  } catch (IndexOutOfBoundsException var14) {
                     boolean var75 = false;
                     break label190;
                  }

                  var5 = true;
               }
            }

            try {
               StringBuilder var50 = new StringBuilder();
               var50.append("Last step of Xpath expression \"");
               var50.append(var1);
               var50.append("\" is not \"text()\" and does not start with a '@'. It starts with a '");
               var50.append(var1.charAt(var3));
               var50.append("'");
               ParseException var43 = new ParseException(var50.toString());
               throw var43;
            } catch (DOMException var11) {
               var10000 = var11;
               boolean var80 = false;
               break label187;
            } catch (IndexOutOfBoundsException var12) {
               boolean var79 = false;
            }
         }

         StringBuilder var41 = new StringBuilder();
         var41.append("Xpath expression \"");
         var41.append(var1);
         var41.append("\" is not in the form \"xpathExpression/@attributeName\"");
         throw new ParseException(var41.toString());
      }

      DOMException var39 = var10000;
      StringBuilder var42 = new StringBuilder();
      var42.append("Assertion failed ");
      var42.append(var39);
      throw new Error(var42.toString());
   }
}
