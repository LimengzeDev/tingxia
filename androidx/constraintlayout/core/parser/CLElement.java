package androidx.constraintlayout.core.parser;

import java.io.PrintStream;

public class CLElement {
   protected static int BASE_INDENT;
   protected static int MAX_LINE;
   protected long end;
   private int line;
   protected CLContainer mContainer;
   private final char[] mContent;
   protected long start = -1L;

   public CLElement(char[] var1) {
      this.end = Long.MAX_VALUE;
      this.mContent = var1;
   }

   protected void addIndent(StringBuilder var1, int var2) {
      for (int var3 = 0; var3 < var2; var3++) {
         var1.append(' ');
      }
   }

   public String content() {
      String var5 = new String(this.mContent);
      long var3 = this.end;
      if (var3 != Long.MAX_VALUE) {
         long var1 = this.start;
         if (var3 >= var1) {
            return var5.substring((int)var1, (int)var3 + 1);
         }
      }

      long var6 = this.start;
      return var5.substring((int)var6, (int)var6 + 1);
   }

   public CLElement getContainer() {
      return this.mContainer;
   }

   protected String getDebugName() {
      if (CLParser.DEBUG) {
         StringBuilder var1 = new StringBuilder();
         var1.append(this.getStrClass());
         var1.append(" -> ");
         return var1.toString();
      } else {
         return "";
      }
   }

   public long getEnd() {
      return this.end;
   }

   public float getFloat() {
      return this instanceof CLNumber ? ((CLNumber)this).getFloat() : Float.NaN;
   }

   public int getInt() {
      return this instanceof CLNumber ? ((CLNumber)this).getInt() : 0;
   }

   public int getLine() {
      return this.line;
   }

   public long getStart() {
      return this.start;
   }

   protected String getStrClass() {
      String var1 = this.getClass().toString();
      return var1.substring(var1.lastIndexOf(46) + 1);
   }

   public boolean isDone() {
      boolean var1;
      if (this.end != Long.MAX_VALUE) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean isStarted() {
      boolean var1;
      if (this.start > -1L) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean notStarted() {
      boolean var1;
      if (this.start == -1L) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public void setContainer(CLContainer var1) {
      this.mContainer = var1;
   }

   public void setEnd(long var1) {
      if (this.end == Long.MAX_VALUE) {
         this.end = var1;
         if (CLParser.DEBUG) {
            PrintStream var3 = System.out;
            StringBuilder var4 = new StringBuilder();
            var4.append("closing ");
            var4.append(this.hashCode());
            var4.append(" -> ");
            var4.append(this);
            var3.println(var4.toString());
         }

         CLContainer var5 = this.mContainer;
         if (var5 != null) {
            var5.add(this);
         }
      }
   }

   public void setLine(int var1) {
      this.line = var1;
   }

   public void setStart(long var1) {
      this.start = var1;
   }

   protected String toFormattedJSON(int var1, int var2) {
      return "";
   }

   protected String toJSON() {
      return "";
   }

   @Override
   public String toString() {
      long var1 = this.start;
      long var3 = this.end;
      if (var1 <= var3 && var3 != Long.MAX_VALUE) {
         String var6 = new String(this.mContent).substring((int)this.start, (int)this.end + 1);
         StringBuilder var7 = new StringBuilder();
         var7.append(this.getStrClass());
         var7.append(" (");
         var7.append(this.start);
         var7.append(" : ");
         var7.append(this.end);
         var7.append(") <<");
         var7.append(var6);
         var7.append(">>");
         return var7.toString();
      } else {
         StringBuilder var5 = new StringBuilder();
         var5.append(this.getClass());
         var5.append(" (INVALID, ");
         var5.append(this.start);
         var5.append("-");
         var5.append(this.end);
         var5.append(")");
         return var5.toString();
      }
   }
}
