package androidx.constraintlayout.core.parser;

public class CLToken extends CLElement {
   int index = 0;
   char[] tokenFalse;
   char[] tokenNull;
   char[] tokenTrue;
   CLToken.Type type = CLToken.Type.UNKNOWN;

   public CLToken(char[] var1) {
      super(var1);
      this.tokenTrue = "true".toCharArray();
      this.tokenFalse = "false".toCharArray();
      this.tokenNull = "null".toCharArray();
   }

   public static CLElement allocate(char[] var0) {
      return new CLToken(var0);
   }

   public boolean getBoolean() throws CLParsingException {
      if (this.type == CLToken.Type.TRUE) {
         return true;
      } else if (this.type == CLToken.Type.FALSE) {
         return false;
      } else {
         StringBuilder var1 = new StringBuilder();
         var1.append("this token is not a boolean: <");
         var1.append(this.content());
         var1.append(">");
         throw new CLParsingException(var1.toString(), this);
      }
   }

   public CLToken.Type getType() {
      return this.type;
   }

   public boolean isNull() throws CLParsingException {
      if (this.type == CLToken.Type.NULL) {
         return true;
      } else {
         StringBuilder var1 = new StringBuilder();
         var1.append("this token is not a null: <");
         var1.append(this.content());
         var1.append(">");
         throw new CLParsingException(var1.toString(), this);
      }
   }

   @Override
   protected String toFormattedJSON(int var1, int var2) {
      StringBuilder var3 = new StringBuilder();
      this.addIndent(var3, var1);
      var3.append(this.content());
      return var3.toString();
   }

   @Override
   protected String toJSON() {
      if (CLParser.DEBUG) {
         StringBuilder var1 = new StringBuilder();
         var1.append("<");
         var1.append(this.content());
         var1.append(">");
         return var1.toString();
      } else {
         return this.content();
      }
   }

   public boolean validate(char var1, long var2) {
      int var4 = <unrepresentable>.$SwitchMap$androidx$constraintlayout$core$parser$CLToken$Type[this.type.ordinal()];
      boolean var6 = false;
      boolean var5 = false;
      boolean var8 = false;
      boolean var7 = false;
      if (var4 != 1) {
         if (var4 != 2) {
            if (var4 != 3) {
               if (var4 != 4) {
                  var5 = var8;
               } else {
                  label49: {
                     char[] var9 = this.tokenTrue;
                     var4 = this.index;
                     if (var9[var4] == var1) {
                        this.type = CLToken.Type.TRUE;
                     } else if (this.tokenFalse[var4] == var1) {
                        this.type = CLToken.Type.FALSE;
                     } else {
                        var5 = var8;
                        if (this.tokenNull[var4] != var1) {
                           break label49;
                        }

                        this.type = CLToken.Type.NULL;
                     }

                     var5 = true;
                  }
               }
            } else {
               char[] var17 = this.tokenNull;
               var4 = this.index;
               var6 = var7;
               if (var17[var4] == var1) {
                  var6 = true;
               }

               var5 = var6;
               if (var6) {
                  var5 = var6;
                  if (var4 + 1 == var17.length) {
                     this.setEnd(var2);
                     var5 = var6;
                  }
               }
            }
         } else {
            char[] var18 = this.tokenFalse;
            var4 = this.index;
            if (var18[var4] == var1) {
               var6 = true;
            }

            var5 = var6;
            if (var6) {
               var5 = var6;
               if (var4 + 1 == var18.length) {
                  this.setEnd(var2);
                  var5 = var6;
               }
            }
         }
      } else {
         char[] var19 = this.tokenTrue;
         var4 = this.index;
         var6 = var5;
         if (var19[var4] == var1) {
            var6 = true;
         }

         var5 = var6;
         if (var6) {
            var5 = var6;
            if (var4 + 1 == var19.length) {
               this.setEnd(var2);
               var5 = var6;
            }
         }
      }

      this.index++;
      return var5;
   }

   static enum Type {
      FALSE,
      NULL,
      TRUE,
      UNKNOWN;
      private static final CLToken.Type[] $VALUES;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         CLToken.Type var0 = new CLToken.Type();
         UNKNOWN = var0;
         CLToken.Type var1 = new CLToken.Type();
         TRUE = var1;
         CLToken.Type var3 = new CLToken.Type();
         FALSE = var3;
         CLToken.Type var2 = new CLToken.Type();
         NULL = var2;
         $VALUES = new CLToken.Type[]{var0, var1, var3, var2};
      }
   }
}
