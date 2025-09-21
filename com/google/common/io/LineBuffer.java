package com.google.common.io;

import java.io.IOException;

@ElementTypesAreNonnullByDefault
abstract class LineBuffer {
   private StringBuilder line = new StringBuilder();
   private boolean sawReturn;

   private boolean finishLine(boolean var1) throws IOException {
      String var2;
      if (this.sawReturn) {
         if (var1) {
            var2 = "\r\n";
         } else {
            var2 = "\r";
         }
      } else if (var1) {
         var2 = "\n";
      } else {
         var2 = "";
      }

      this.handleLine(this.line.toString(), var2);
      this.line = new StringBuilder();
      this.sawReturn = false;
      return var1;
   }

   protected void add(char[] var1, int var2, int var3) throws IOException {
      int var4;
      label48: {
         if (this.sawReturn && var3 > 0) {
            boolean var6;
            if (var1[var2] == '\n') {
               var6 = true;
            } else {
               var6 = false;
            }

            if (this.finishLine(var6)) {
               var4 = var2 + 1;
               break label48;
            }
         }

         var4 = var2;
      }

      int var5 = var2 + var3;
      var3 = var4;
      var2 = var4;

      while (var2 < var5) {
         label38: {
            int var10 = var1[var2];
            if (var10 != 10) {
               if (var10 != 13) {
                  var4 = var3;
                  break label38;
               }

               this.line.append(var1, var3, var2 - var3);
               this.sawReturn = true;
               var10 = var2 + 1;
               var3 = var2;
               if (var10 < var5) {
                  boolean var13;
                  if (var1[var10] == '\n') {
                     var13 = true;
                  } else {
                     var13 = false;
                  }

                  var3 = var2;
                  if (this.finishLine(var13)) {
                     var3 = var10;
                  }
               }
            } else {
               this.line.append(var1, var3, var2 - var3);
               this.finishLine(true);
               var3 = var2;
            }

            var4 = var3 + 1;
            var2 = var3;
         }

         var2++;
         var3 = var4;
      }

      this.line.append(var1, var3, var5 - var3);
   }

   protected void finish() throws IOException {
      if (this.sawReturn || this.line.length() > 0) {
         this.finishLine(false);
      }
   }

   protected abstract void handleLine(String var1, String var2) throws IOException;
}
