package com.hp.hpl.sparta;

class CharCircBuffer {
   private final int[] buf_;
   private boolean enabled_;
   private int next_ = 0;
   private int total_ = 0;

   CharCircBuffer(int var1) {
      this.enabled_ = true;
      this.buf_ = new int[var1];
   }

   private void addRaw(int var1) {
      if (this.enabled_) {
         int[] var3 = this.buf_;
         int var2 = this.next_;
         var3[var2] = var1;
         this.next_ = (var2 + 1) % var3.length;
         this.total_++;
      }
   }

   void addChar(char var1) {
      this.addRaw(var1);
   }

   void addInt(int var1) {
      this.addRaw(var1 + 65536);
   }

   void addString(String var1) {
      char[] var4 = var1.toCharArray();
      int var3 = var4.length;

      for (int var2 = 0; var2 < var3; var2++) {
         this.addChar(var4[var2]);
      }
   }

   void disable() {
      this.enabled_ = false;
   }

   void enable() {
      this.enabled_ = true;
   }

   @Override
   public String toString() {
      StringBuffer var3 = new StringBuffer(this.buf_.length * 11 / 10);
      int var1 = this.total_;
      int[] var4 = this.buf_;
      if (var1 < var4.length) {
         var1 = var4.length - var1;
      } else {
         var1 = 0;
      }

      while (true) {
         var4 = this.buf_;
         if (var1 >= var4.length) {
            return var3.toString();
         }

         int var2 = var4[(this.next_ + var1) % var4.length];
         if (var2 < 65536) {
            var3.append((char)var2);
         } else {
            var3.append(Integer.toString(var2 - 65536));
         }

         var1++;
      }
   }
}
