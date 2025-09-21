package androidx.constraintlayout.core.parser;

import java.io.PrintStream;

public class CLParser {
   static boolean DEBUG;
   private boolean hasComment = false;
   private int lineNumber;
   private String mContent;

   public CLParser(String var1) {
      this.mContent = var1;
   }

   private CLElement createElement(CLElement var1, int var2, CLParser.TYPE var3, boolean var4, char[] var5) {
      if (DEBUG) {
         PrintStream var7 = System.out;
         StringBuilder var6 = new StringBuilder();
         var6.append("CREATE ");
         var6.append(var3);
         var6.append(" at ");
         var6.append(var5[var2]);
         var7.println(var6.toString());
      }

      label31: {
         switch (<unrepresentable>.$SwitchMap$androidx$constraintlayout$core$parser$CLParser$TYPE[var3.ordinal()]) {
            case 1:
               var8 = CLObject.allocate(var5);
               break;
            case 2:
               var8 = CLArray.allocate(var5);
               break;
            case 3:
               var8 = CLString.allocate(var5);
               break label31;
            case 4:
               var8 = CLNumber.allocate(var5);
               break label31;
            case 5:
               var8 = CLKey.allocate(var5);
               break label31;
            case 6:
               var8 = CLToken.allocate(var5);
               break label31;
            default:
               var8 = null;
               break label31;
         }

         var2++;
      }

      if (var8 == null) {
         return null;
      } else {
         ((CLElement)var8).setLine(this.lineNumber);
         if (var4) {
            ((CLElement)var8).setStart((long)var2);
         }

         if (var1 instanceof CLContainer) {
            ((CLElement)var8).setContainer((CLContainer)var1);
         }

         return (CLElement)var8;
      }
   }

   private CLElement getNextJsonElement(int var1, char var2, CLElement var3, char[] var4) throws CLParsingException {
      CLElement var5 = var3;
      if (var2 != '\t') {
         var5 = var3;
         if (var2 != '\n') {
            var5 = var3;
            if (var2 != '\r') {
               var5 = var3;
               if (var2 != ' ') {
                  if (var2 != '"' && var2 != '\'') {
                     if (var2 != '[') {
                        if (var2 != ']') {
                           if (var2 == '{') {
                              return this.createElement(var3, var1, CLParser.TYPE.OBJECT, true, var4);
                           }

                           if (var2 != '}') {
                              switch (var2) {
                                 case '+':
                                 case '-':
                                 case '.':
                                 case '0':
                                 case '1':
                                 case '2':
                                 case '3':
                                 case '4':
                                 case '5':
                                 case '6':
                                 case '7':
                                 case '8':
                                 case '9':
                                    return this.createElement(var3, var1, CLParser.TYPE.NUMBER, true, var4);
                                 case ',':
                                 case ':':
                                    return var3;
                                 case '/':
                                    var1++;
                                    var5 = var3;
                                    if (var1 < var4.length) {
                                       var5 = var3;
                                       if (var4[var1] == '/') {
                                          this.hasComment = true;
                                          return var3;
                                       }
                                    }

                                    return var5;
                                 default:
                                    if (var3 instanceof CLContainer && !(var3 instanceof CLObject)) {
                                       var5 = this.createElement(var3, var1, CLParser.TYPE.TOKEN, true, var4);
                                       CLToken var7 = (CLToken)var5;
                                       if (!var7.validate(var2, (long)var1)) {
                                          StringBuilder var8 = new StringBuilder();
                                          var8.append("incorrect token <");
                                          var8.append(var2);
                                          var8.append("> at line ");
                                          var8.append(this.lineNumber);
                                          throw new CLParsingException(var8.toString(), var7);
                                       }
                                    } else {
                                       var5 = this.createElement(var3, var1, CLParser.TYPE.KEY, true, var4);
                                    }

                                    return var5;
                              }
                           }
                        }

                        var3.setEnd((long)(var1 - 1));
                        var5 = var3.getContainer();
                        var5.setEnd((long)var1);
                     } else {
                        var5 = this.createElement(var3, var1, CLParser.TYPE.ARRAY, true, var4);
                     }
                  } else if (var3 instanceof CLObject) {
                     var5 = this.createElement(var3, var1, CLParser.TYPE.KEY, true, var4);
                  } else {
                     var5 = this.createElement(var3, var1, CLParser.TYPE.STRING, true, var4);
                  }
               }
            }
         }
      }

      return var5;
   }

   public static CLObject parse(String var0) throws CLParsingException {
      return new CLParser(var0).parse();
   }

   public CLObject parse() throws CLParsingException {
      char[] var12 = this.mContent.toCharArray();
      int var3 = var12.length;
      this.lineNumber = 1;
      int var2 = 0;

      while (true) {
         if (var2 >= var3) {
            var2 = -1;
            break;
         }

         char var4 = var12[var2];
         if (var4 == '{') {
            break;
         }

         if (var4 == '\n') {
            this.lineNumber++;
         }

         var2++;
      }

      if (var2 == -1) {
         throw new CLParsingException("invalid json content", null);
      } else {
         CLObject var11 = CLObject.allocate(var12);
         var11.setLine(this.lineNumber);
         var11.setStart((long)var2);
         var2++;
         CLElement var9 = var11;

         CLToken var8;
         while (true) {
            var8 = var9;
            if (var2 >= var3) {
               break;
            }

            char var1 = var12[var2];
            if (var1 == '\n') {
               this.lineNumber++;
            }

            Object var10;
            label171: {
               if (this.hasComment) {
                  var10 = var9;
                  if (var1 != '\n') {
                     break label171;
                  }

                  this.hasComment = false;
               }

               if (var9 == null) {
                  var8 = var9;
                  break;
               }

               if (var9.isDone()) {
                  var8 = this.getNextJsonElement(var2, var1, var9, var12);
               } else if (var9 instanceof CLObject) {
                  if (var1 == '}') {
                     var9.setEnd((long)(var2 - 1));
                     var8 = var9;
                  } else {
                     var8 = this.getNextJsonElement(var2, var1, var9, var12);
                  }
               } else if (var9 instanceof CLArray) {
                  if (var1 == ']') {
                     var9.setEnd((long)(var2 - 1));
                     var8 = var9;
                  } else {
                     var8 = this.getNextJsonElement(var2, var1, var9, var12);
                  }
               } else {
                  boolean var5 = var9 instanceof CLString;
                  if (var5) {
                     var8 = var9;
                     if (var12[(int)var9.start] == var1) {
                        var9.setStart(var9.start + 1L);
                        var9.setEnd((long)(var2 - 1));
                        var8 = var9;
                     }
                  } else {
                     if (var9 instanceof CLToken) {
                        var8 = (CLToken)var9;
                        if (!var8.validate(var1, (long)var2)) {
                           StringBuilder var19 = new StringBuilder();
                           var19.append("parsing incorrect token ");
                           var19.append(var8.content());
                           var19.append(" at line ");
                           var19.append(this.lineNumber);
                           throw new CLParsingException(var19.toString(), var8);
                        }
                     }

                     if (var9 instanceof CLKey || var5) {
                        char var14 = var12[(int)var9.start];
                        if ((var14 == '\'' || var14 == '"') && var14 == var1) {
                           var9.setStart(var9.start + 1L);
                           var9.setEnd((long)(var2 - 1));
                        }
                     }

                     var8 = var9;
                     label117:
                     if (!var9.isDone()) {
                        if (var1 != '}' && var1 != ']' && var1 != ',' && var1 != ' ' && var1 != '\t' && var1 != '\r' && var1 != '\n') {
                           var8 = var9;
                           if (var1 != ':') {
                              break label117;
                           }
                        }

                        long var6 = (long)(var2 - 1);
                        var9.setEnd(var6);
                        if (var1 != '}') {
                           var8 = var9;
                           if (var1 != ']') {
                              break label117;
                           }
                        }

                        var9 = var9.getContainer();
                        var9.setEnd(var6);
                        var8 = var9;
                        if (var9 instanceof CLKey) {
                           var8 = var9.getContainer();
                           ((CLElement)var8).setEnd(var6);
                        }
                     }
                  }
               }

               var10 = var8;
               label103:
               if (((CLElement)var8).isDone()) {
                  if (var8 instanceof CLKey) {
                     var10 = var8;
                     if (((CLKey)var8).mElements.size() <= 0) {
                        break label103;
                     }
                  }

                  var10 = ((CLElement)var8).getContainer();
               }
            }

            var2++;
            var9 = (CLElement)var10;
         }

         while (var8 != null && !var8.isDone()) {
            if (var8 instanceof CLString) {
               var8.setStart((long)((int)var8.start + 1));
            }

            var8.setEnd((long)(var3 - 1));
            var8 = var8.getContainer();
         }

         if (DEBUG) {
            PrintStream var17 = System.out;
            StringBuilder var20 = new StringBuilder();
            var20.append("Root: ");
            var20.append(var11.toJSON());
            var17.println(var20.toString());
         }

         return var11;
      }
   }

   static enum TYPE {
      ARRAY,
      KEY,
      NUMBER,
      OBJECT,
      STRING,
      TOKEN,
      UNKNOWN;
      private static final CLParser.TYPE[] $VALUES;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         CLParser.TYPE var0 = new CLParser.TYPE();
         UNKNOWN = var0;
         CLParser.TYPE var5 = new CLParser.TYPE();
         OBJECT = var5;
         CLParser.TYPE var6 = new CLParser.TYPE();
         ARRAY = var6;
         CLParser.TYPE var2 = new CLParser.TYPE();
         NUMBER = var2;
         CLParser.TYPE var4 = new CLParser.TYPE();
         STRING = var4;
         CLParser.TYPE var1 = new CLParser.TYPE();
         KEY = var1;
         CLParser.TYPE var3 = new CLParser.TYPE();
         TOKEN = var3;
         $VALUES = new CLParser.TYPE[]{var0, var5, var6, var2, var4, var1, var3};
      }
   }
}
