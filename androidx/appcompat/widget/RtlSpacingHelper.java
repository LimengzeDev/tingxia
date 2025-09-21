package androidx.appcompat.widget;

class RtlSpacingHelper {
   public static final int UNDEFINED = Integer.MIN_VALUE;
   private int mEnd;
   private int mExplicitLeft;
   private int mExplicitRight;
   private boolean mIsRelative;
   private boolean mIsRtl;
   private int mLeft = 0;
   private int mRight = 0;
   private int mStart = Integer.MIN_VALUE;

   RtlSpacingHelper() {
      this.mEnd = Integer.MIN_VALUE;
      this.mExplicitLeft = 0;
      this.mExplicitRight = 0;
      this.mIsRtl = false;
      this.mIsRelative = false;
   }

   public int getEnd() {
      int var1;
      if (this.mIsRtl) {
         var1 = this.mLeft;
      } else {
         var1 = this.mRight;
      }

      return var1;
   }

   public int getLeft() {
      return this.mLeft;
   }

   public int getRight() {
      return this.mRight;
   }

   public int getStart() {
      int var1;
      if (this.mIsRtl) {
         var1 = this.mRight;
      } else {
         var1 = this.mLeft;
      }

      return var1;
   }

   public void setAbsolute(int var1, int var2) {
      this.mIsRelative = false;
      if (var1 != Integer.MIN_VALUE) {
         this.mExplicitLeft = var1;
         this.mLeft = var1;
      }

      if (var2 != Integer.MIN_VALUE) {
         this.mExplicitRight = var2;
         this.mRight = var2;
      }
   }

   public void setDirection(boolean var1) {
      if (var1 != this.mIsRtl) {
         this.mIsRtl = var1;
         if (this.mIsRelative) {
            if (var1) {
               int var2 = this.mEnd;
               if (var2 == Integer.MIN_VALUE) {
                  var2 = this.mExplicitLeft;
               }

               this.mLeft = var2;
               var2 = this.mStart;
               if (var2 == Integer.MIN_VALUE) {
                  var2 = this.mExplicitRight;
               }

               this.mRight = var2;
            } else {
               int var4 = this.mStart;
               if (var4 == Integer.MIN_VALUE) {
                  var4 = this.mExplicitLeft;
               }

               this.mLeft = var4;
               var4 = this.mEnd;
               if (var4 == Integer.MIN_VALUE) {
                  var4 = this.mExplicitRight;
               }

               this.mRight = var4;
            }
         } else {
            this.mLeft = this.mExplicitLeft;
            this.mRight = this.mExplicitRight;
         }
      }
   }

   public void setRelative(int var1, int var2) {
      this.mStart = var1;
      this.mEnd = var2;
      this.mIsRelative = true;
      if (this.mIsRtl) {
         if (var2 != Integer.MIN_VALUE) {
            this.mLeft = var2;
         }

         if (var1 != Integer.MIN_VALUE) {
            this.mRight = var1;
         }
      } else {
         if (var1 != Integer.MIN_VALUE) {
            this.mLeft = var1;
         }

         if (var2 != Integer.MIN_VALUE) {
            this.mRight = var2;
         }
      }
   }
}
