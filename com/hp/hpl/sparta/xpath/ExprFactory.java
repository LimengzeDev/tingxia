package com.hp.hpl.sparta.xpath;

import java.io.IOException;

public class ExprFactory {
   static BooleanExpr createExpr(XPath var0, SimpleStreamTokenizer var1) throws XPathException, IOException {
      int var2 = var1.ttype;
      if (var2 == -3) {
         if (var1.sval.equals("text")) {
            if (var1.nextToken() == 40) {
               if (var1.nextToken() == 41) {
                  var2 = var1.nextToken();
                  if (var2 != 33) {
                     if (var2 != 61) {
                        return TextExistsExpr.INSTANCE;
                     } else {
                        var1.nextToken();
                        if (var1.ttype != 34 && var1.ttype != 39) {
                           throw new XPathException(var0, "right hand side of equals", var1, "quoted string");
                        } else {
                           String var7 = var1.sval;
                           var1.nextToken();
                           return new TextEqualsExpr(var7);
                        }
                     }
                  } else {
                     var1.nextToken();
                     if (var1.ttype == 61) {
                        var1.nextToken();
                        if (var1.ttype != 34 && var1.ttype != 39) {
                           throw new XPathException(var0, "right hand side of !=", var1, "quoted string");
                        } else {
                           String var6 = var1.sval;
                           var1.nextToken();
                           return new TextNotEqualsExpr(var6);
                        }
                     } else {
                        throw new XPathException(var0, "after !", var1, "=");
                     }
                  }
               } else {
                  throw new XPathException(var0, "after text(", var1, ")");
               }
            } else {
               throw new XPathException(var0, "after text", var1, "(");
            }
         } else {
            throw new XPathException(var0, "at beginning of expression", var1, "text()");
         }
      } else if (var2 != -2) {
         if (var2 != 64) {
            throw new XPathException(var0, "at beginning of expression", var1, "@, number, or text()");
         } else if (var1.nextToken() == -3) {
            String var3 = var1.sval;
            var2 = var1.nextToken();
            if (var2 == 33) {
               var1.nextToken();
               if (var1.ttype == 61) {
                  var1.nextToken();
                  if (var1.ttype != 34 && var1.ttype != 39) {
                     throw new XPathException(var0, "right hand side of !=", var1, "quoted string");
                  } else {
                     String var5 = var1.sval;
                     var1.nextToken();
                     return new AttrNotEqualsExpr(var3, var5);
                  }
               } else {
                  throw new XPathException(var0, "after !", var1, "=");
               }
            } else {
               switch (var2) {
                  case 60:
                     var1.nextToken();
                     if (var1.ttype != 34 && var1.ttype != 39) {
                        if (var1.ttype != -2) {
                           throw new XPathException(var0, "right hand side of less-than", var1, "quoted string or number");
                        }

                        var2 = var1.nval;
                     } else {
                        var2 = Integer.parseInt(var1.sval);
                     }

                     var1.nextToken();
                     return new AttrLessExpr(var3, var2);
                  case 61:
                     var1.nextToken();
                     if (var1.ttype != 34 && var1.ttype != 39) {
                        throw new XPathException(var0, "right hand side of equals", var1, "quoted string");
                     }

                     String var4 = var1.sval;
                     var1.nextToken();
                     return new AttrEqualsExpr(var3, var4);
                  case 62:
                     var1.nextToken();
                     if (var1.ttype != 34 && var1.ttype != 39) {
                        if (var1.ttype != -2) {
                           throw new XPathException(var0, "right hand side of greater-than", var1, "quoted string or number");
                        }

                        var2 = var1.nval;
                     } else {
                        var2 = Integer.parseInt(var1.sval);
                     }

                     var1.nextToken();
                     return new AttrGreaterExpr(var3, var2);
                  default:
                     return new AttrExistsExpr(var3);
               }
            }
         } else {
            throw new XPathException(var0, "after @", var1, "name");
         }
      } else {
         var2 = var1.nval;
         var1.nextToken();
         return new PositionEqualsExpr(var2);
      }
   }
}
