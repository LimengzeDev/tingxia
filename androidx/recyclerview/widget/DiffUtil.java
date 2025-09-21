package androidx.recyclerview.widget;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

public class DiffUtil {
   private static final Comparator<DiffUtil.Diagonal> DIAGONAL_COMPARATOR = new Comparator<DiffUtil.Diagonal>() {
      public int compare(DiffUtil.Diagonal var1, DiffUtil.Diagonal var2) {
         return var1.x - var2.x;
      }
   };

   private DiffUtil() {
   }

   private static DiffUtil.Snake backward(DiffUtil.Range var0, DiffUtil.Callback var1, DiffUtil.CenteredArray var2, DiffUtil.CenteredArray var3, int var4) {
      boolean var6;
      if ((var0.oldSize() - var0.newSize()) % 2 == 0) {
         var6 = true;
      } else {
         var6 = false;
      }

      int var12 = var0.oldSize();
      int var13 = var0.newSize();
      int var11 = -var4;

      for (int var7 = var11; var7 <= var4; var7 += 2) {
         int var5;
         int var8;
         if (var7 == var11 || var7 != var4 && var3.get(var7 + 1) < var3.get(var7 - 1)) {
            var8 = var3.get(var7 + 1);
            var5 = var8;
         } else {
            var8 = var3.get(var7 - 1);
            var5 = var8 - 1;
         }

         int var10 = var0.newListEnd - (var0.oldListEnd - var5 - var7);
         int var9;
         if (var4 != 0 && var5 == var8) {
            var9 = var10 + 1;
         } else {
            var9 = var10;
         }

         while (var5 > var0.oldListStart && var10 > var0.newListStart && var1.areItemsTheSame(var5 - 1, var10 - 1)) {
            var5--;
            var10--;
         }

         var3.set(var7, var5);
         if (var6) {
            int var14 = var12 - var13 - var7;
            if (var14 >= var11 && var14 <= var4 && var2.get(var14) >= var5) {
               DiffUtil.Snake var15 = new DiffUtil.Snake();
               var15.startX = var5;
               var15.startY = var10;
               var15.endX = var8;
               var15.endY = var9;
               var15.reverse = true;
               return var15;
            }
         }
      }

      return null;
   }

   public static DiffUtil.DiffResult calculateDiff(DiffUtil.Callback var0) {
      return calculateDiff(var0, true);
   }

   public static DiffUtil.DiffResult calculateDiff(DiffUtil.Callback var0, boolean var1) {
      int var3 = var0.getOldListSize();
      int var2 = var0.getNewListSize();
      ArrayList var6 = new ArrayList();
      ArrayList var10 = new ArrayList();
      var10.add(new DiffUtil.Range(0, var3, 0, var2));
      var2 = (var3 + var2 + 1) / 2 * 2 + 1;
      DiffUtil.CenteredArray var5 = new DiffUtil.CenteredArray(var2);
      DiffUtil.CenteredArray var9 = new DiffUtil.CenteredArray(var2);
      ArrayList var11 = new ArrayList();

      while (!var10.isEmpty()) {
         DiffUtil.Range var8 = (DiffUtil.Range)var10.remove(var10.size() - 1);
         DiffUtil.Snake var7 = midPoint(var8, var0, var5, var9);
         if (var7 != null) {
            if (var7.diagonalSize() > 0) {
               var6.add(var7.toDiagonal());
            }

            DiffUtil.Range var4;
            if (var11.isEmpty()) {
               var4 = new DiffUtil.Range();
            } else {
               var4 = (DiffUtil.Range)var11.remove(var11.size() - 1);
            }

            var4.oldListStart = var8.oldListStart;
            var4.newListStart = var8.newListStart;
            var4.oldListEnd = var7.startX;
            var4.newListEnd = var7.startY;
            var10.add(var4);
            var8.oldListEnd = var8.oldListEnd;
            var8.newListEnd = var8.newListEnd;
            var8.oldListStart = var7.endX;
            var8.newListStart = var7.endY;
            var10.add(var8);
         } else {
            var11.add(var8);
         }
      }

      Collections.sort(var6, DIAGONAL_COMPARATOR);
      return new DiffUtil.DiffResult(var0, var6, var5.backingData(), var9.backingData(), var1);
   }

   private static DiffUtil.Snake forward(DiffUtil.Range var0, DiffUtil.Callback var1, DiffUtil.CenteredArray var2, DiffUtil.CenteredArray var3, int var4) {
      int var5 = Math.abs(var0.oldSize() - var0.newSize());
      boolean var6 = true;
      if (var5 % 2 != 1) {
         var6 = false;
      }

      int var13 = var0.oldSize();
      int var12 = var0.newSize();
      int var11 = -var4;

      for (int var7 = var11; var7 <= var4; var7 += 2) {
         int var8;
         if (var7 == var11 || var7 != var4 && var2.get(var7 + 1) > var2.get(var7 - 1)) {
            var8 = var2.get(var7 + 1);
            var5 = var8;
         } else {
            var8 = var2.get(var7 - 1);
            var5 = var8 + 1;
         }

         int var10 = var0.newListStart + (var5 - var0.oldListStart) - var7;
         int var9;
         if (var4 != 0 && var5 == var8) {
            var9 = var10 - 1;
         } else {
            var9 = var10;
         }

         while (var5 < var0.oldListEnd && var10 < var0.newListEnd && var1.areItemsTheSame(var5, var10)) {
            var5++;
            var10++;
         }

         var2.set(var7, var5);
         if (var6) {
            int var14 = var13 - var12 - var7;
            if (var14 >= var11 + 1 && var14 <= var4 - 1 && var3.get(var14) <= var5) {
               DiffUtil.Snake var15 = new DiffUtil.Snake();
               var15.startX = var8;
               var15.startY = var9;
               var15.endX = var5;
               var15.endY = var10;
               var15.reverse = false;
               return var15;
            }
         }
      }

      return null;
   }

   private static DiffUtil.Snake midPoint(DiffUtil.Range var0, DiffUtil.Callback var1, DiffUtil.CenteredArray var2, DiffUtil.CenteredArray var3) {
      if (var0.oldSize() >= 1 && var0.newSize() >= 1) {
         int var5 = (var0.oldSize() + var0.newSize() + 1) / 2;
         var2.set(1, var0.oldListStart);
         var3.set(1, var0.oldListEnd);

         for (int var4 = 0; var4 < var5; var4++) {
            DiffUtil.Snake var6 = forward(var0, var1, var2, var3, var4);
            if (var6 != null) {
               return var6;
            }

            var6 = backward(var0, var1, var2, var3, var4);
            if (var6 != null) {
               return var6;
            }
         }
      }

      return null;
   }

   public abstract static class Callback {
      public abstract boolean areContentsTheSame(int var1, int var2);

      public abstract boolean areItemsTheSame(int var1, int var2);

      public Object getChangePayload(int var1, int var2) {
         return null;
      }

      public abstract int getNewListSize();

      public abstract int getOldListSize();
   }

   static class CenteredArray {
      private final int[] mData;
      private final int mMid;

      CenteredArray(int var1) {
         int[] var2 = new int[var1];
         this.mData = var2;
         this.mMid = var2.length / 2;
      }

      int[] backingData() {
         return this.mData;
      }

      public void fill(int var1) {
         Arrays.fill(this.mData, var1);
      }

      int get(int var1) {
         return this.mData[var1 + this.mMid];
      }

      void set(int var1, int var2) {
         this.mData[var1 + this.mMid] = var2;
      }
   }

   static class Diagonal {
      public final int size;
      public final int x;
      public final int y;

      Diagonal(int var1, int var2, int var3) {
         this.x = var1;
         this.y = var2;
         this.size = var3;
      }

      int endX() {
         return this.x + this.size;
      }

      int endY() {
         return this.y + this.size;
      }
   }

   public static class DiffResult {
      private static final int FLAG_CHANGED = 2;
      private static final int FLAG_MASK = 15;
      private static final int FLAG_MOVED = 12;
      private static final int FLAG_MOVED_CHANGED = 4;
      private static final int FLAG_MOVED_NOT_CHANGED = 8;
      private static final int FLAG_NOT_CHANGED = 1;
      private static final int FLAG_OFFSET = 4;
      public static final int NO_POSITION = -1;
      private final DiffUtil.Callback mCallback;
      private final boolean mDetectMoves;
      private final List<DiffUtil.Diagonal> mDiagonals;
      private final int[] mNewItemStatuses;
      private final int mNewListSize;
      private final int[] mOldItemStatuses;
      private final int mOldListSize;

      DiffResult(DiffUtil.Callback var1, List<DiffUtil.Diagonal> var2, int[] var3, int[] var4, boolean var5) {
         this.mDiagonals = var2;
         this.mOldItemStatuses = var3;
         this.mNewItemStatuses = var4;
         Arrays.fill(var3, 0);
         Arrays.fill(var4, 0);
         this.mCallback = var1;
         this.mOldListSize = var1.getOldListSize();
         this.mNewListSize = var1.getNewListSize();
         this.mDetectMoves = var5;
         this.addEdgeDiagonals();
         this.findMatchingItems();
      }

      private void addEdgeDiagonals() {
         DiffUtil.Diagonal var1;
         if (this.mDiagonals.isEmpty()) {
            var1 = null;
         } else {
            var1 = this.mDiagonals.get(0);
         }

         if (var1 == null || var1.x != 0 || var1.y != 0) {
            this.mDiagonals.add(0, new DiffUtil.Diagonal(0, 0, 0));
         }

         this.mDiagonals.add(new DiffUtil.Diagonal(this.mOldListSize, this.mNewListSize, 0));
      }

      private void findMatchingAddition(int var1) {
         int var4 = this.mDiagonals.size();
         int var3 = 0;

         for (int var2 = 0; var3 < var4; var3++) {
            DiffUtil.Diagonal var5;
            for (var5 = this.mDiagonals.get(var3); var2 < var5.y; var2++) {
               if (this.mNewItemStatuses[var2] == 0 && this.mCallback.areItemsTheSame(var1, var2)) {
                  byte var6;
                  if (this.mCallback.areContentsTheSame(var1, var2)) {
                     var6 = 8;
                  } else {
                     var6 = 4;
                  }

                  this.mOldItemStatuses[var1] = var2 << 4 | var6;
                  this.mNewItemStatuses[var2] = var1 << 4 | var6;
                  return;
               }
            }

            var2 = var5.endY();
         }
      }

      private void findMatchingItems() {
         for (DiffUtil.Diagonal var6 : this.mDiagonals) {
            for (int var1 = 0; var1 < var6.size; var1++) {
               int var3 = var6.x + var1;
               int var4 = var6.y + var1;
               byte var2;
               if (this.mCallback.areContentsTheSame(var3, var4)) {
                  var2 = 1;
               } else {
                  var2 = 2;
               }

               this.mOldItemStatuses[var3] = var4 << 4 | var2;
               this.mNewItemStatuses[var4] = var3 << 4 | var2;
            }
         }

         if (this.mDetectMoves) {
            this.findMoveMatches();
         }
      }

      private void findMoveMatches() {
         Iterator var3 = this.mDiagonals.iterator();
         int var1 = 0;

         while (var3.hasNext()) {
            DiffUtil.Diagonal var2;
            for (var2 = (DiffUtil.Diagonal)var3.next(); var1 < var2.x; var1++) {
               if (this.mOldItemStatuses[var1] == 0) {
                  this.findMatchingAddition(var1);
               }
            }

            var1 = var2.endX();
         }
      }

      private static DiffUtil.PostponedUpdate getPostponedUpdate(Collection<DiffUtil.PostponedUpdate> var0, int var1, boolean var2) {
         Iterator var3 = var0.iterator();

         while (true) {
            if (var3.hasNext()) {
               var5 = (DiffUtil.PostponedUpdate)var3.next();
               if (var5.posInOwnerList != var1 || var5.removal != var2) {
                  continue;
               }

               var3.remove();
               break;
            }

            var5 = null;
            break;
         }

         while (var3.hasNext()) {
            DiffUtil.PostponedUpdate var4 = (DiffUtil.PostponedUpdate)var3.next();
            if (var2) {
               var4.currentPos--;
            } else {
               var4.currentPos++;
            }
         }

         return var5;
      }

      public int convertNewPositionToOld(int var1) {
         if (var1 >= 0 && var1 < this.mNewListSize) {
            var1 = this.mNewItemStatuses[var1];
            return (var1 & 15) == 0 ? -1 : var1 >> 4;
         } else {
            StringBuilder var2 = new StringBuilder();
            var2.append("Index out of bounds - passed position = ");
            var2.append(var1);
            var2.append(", new list size = ");
            var2.append(this.mNewListSize);
            throw new IndexOutOfBoundsException(var2.toString());
         }
      }

      public int convertOldPositionToNew(int var1) {
         if (var1 >= 0 && var1 < this.mOldListSize) {
            var1 = this.mOldItemStatuses[var1];
            return (var1 & 15) == 0 ? -1 : var1 >> 4;
         } else {
            StringBuilder var2 = new StringBuilder();
            var2.append("Index out of bounds - passed position = ");
            var2.append(var1);
            var2.append(", old list size = ");
            var2.append(this.mOldListSize);
            throw new IndexOutOfBoundsException(var2.toString());
         }
      }

      public void dispatchUpdatesTo(ListUpdateCallback var1) {
         BatchingListUpdateCallback var15;
         if (var1 instanceof BatchingListUpdateCallback) {
            var15 = (BatchingListUpdateCallback)var1;
         } else {
            var15 = new BatchingListUpdateCallback(var1);
         }

         int var2 = this.mOldListSize;
         ArrayDeque var12 = new ArrayDeque();
         int var4 = this.mOldListSize;
         int var3 = this.mNewListSize;

         for (int var5 = this.mDiagonals.size() - 1; var5 >= 0; var5--) {
            DiffUtil.Diagonal var13 = this.mDiagonals.get(var5);
            int var10 = var13.endX();
            int var9 = var13.endY();
            int var6 = var4;
            var4 = var2;

            while (true) {
               int var8 = 0;
               var2 = var4;
               int var7 = var3;
               if (var6 <= var10) {
                  while (var7 > var9) {
                     var3 = var7 - 1;
                     var4 = this.mNewItemStatuses[var3];
                     if ((var4 & 12) != 0) {
                        var10 = var4 >> 4;
                        DiffUtil.PostponedUpdate var26 = getPostponedUpdate(var12, var10, true);
                        if (var26 == null) {
                           var12.add(new DiffUtil.PostponedUpdate(var3, var2 - var6, false));
                           var7 = var3;
                        } else {
                           var15.onMoved(var2 - var26.currentPos - 1, var6);
                           var7 = var3;
                           if ((var4 & 4) != 0) {
                              var15.onChanged(var6, 1, this.mCallback.getChangePayload(var10, var3));
                              var7 = var3;
                           }
                        }
                     } else {
                        var15.onInserted(var6, 1);
                        var2++;
                        var7 = var3;
                     }
                  }

                  var6 = var13.x;
                  var4 = var13.y;

                  for (int var18 = var8; var18 < var13.size; var18++) {
                     if ((this.mOldItemStatuses[var6] & 15) == 2) {
                        var15.onChanged(var6, 1, this.mCallback.getChangePayload(var6, var4));
                     }

                     var6++;
                     var4++;
                  }

                  var4 = var13.x;
                  var3 = var13.y;
                  break;
               }

               var2 = var6 - 1;
               var7 = this.mOldItemStatuses[var2];
               if ((var7 & 12) != 0) {
                  var8 = var7 >> 4;
                  DiffUtil.PostponedUpdate var14 = getPostponedUpdate(var12, var8, false);
                  if (var14 != null) {
                     int var11 = var4 - var14.currentPos - 1;
                     var15.onMoved(var2, var11);
                     var6 = var2;
                     if ((var7 & 4) != 0) {
                        var15.onChanged(var11, 1, this.mCallback.getChangePayload(var2, var8));
                        var6 = var2;
                     }
                  } else {
                     var12.add(new DiffUtil.PostponedUpdate(var2, var4 - var2 - 1, true));
                     var6 = var2;
                  }
               } else {
                  var15.onRemoved(var2, 1);
                  var4--;
                  var6 = var2;
               }
            }
         }

         var15.dispatchLastEvent();
      }

      public void dispatchUpdatesTo(RecyclerView.Adapter var1) {
         this.dispatchUpdatesTo(new AdapterListUpdateCallback(var1));
      }
   }

   public abstract static class ItemCallback<T> {
      public abstract boolean areContentsTheSame(T var1, T var2);

      public abstract boolean areItemsTheSame(T var1, T var2);

      public Object getChangePayload(T var1, T var2) {
         return null;
      }
   }

   private static class PostponedUpdate {
      int currentPos;
      int posInOwnerList;
      boolean removal;

      PostponedUpdate(int var1, int var2, boolean var3) {
         this.posInOwnerList = var1;
         this.currentPos = var2;
         this.removal = var3;
      }
   }

   static class Range {
      int newListEnd;
      int newListStart;
      int oldListEnd;
      int oldListStart;

      public Range() {
      }

      public Range(int var1, int var2, int var3, int var4) {
         this.oldListStart = var1;
         this.oldListEnd = var2;
         this.newListStart = var3;
         this.newListEnd = var4;
      }

      int newSize() {
         return this.newListEnd - this.newListStart;
      }

      int oldSize() {
         return this.oldListEnd - this.oldListStart;
      }
   }

   static class Snake {
      public int endX;
      public int endY;
      public boolean reverse;
      public int startX;
      public int startY;

      int diagonalSize() {
         return Math.min(this.endX - this.startX, this.endY - this.startY);
      }

      boolean hasAdditionOrRemoval() {
         boolean var1;
         if (this.endY - this.startY != this.endX - this.startX) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      boolean isAddition() {
         boolean var1;
         if (this.endY - this.startY > this.endX - this.startX) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      DiffUtil.Diagonal toDiagonal() {
         if (this.hasAdditionOrRemoval()) {
            if (this.reverse) {
               return new DiffUtil.Diagonal(this.startX, this.startY, this.diagonalSize());
            } else {
               return this.isAddition()
                  ? new DiffUtil.Diagonal(this.startX, this.startY + 1, this.diagonalSize())
                  : new DiffUtil.Diagonal(this.startX + 1, this.startY, this.diagonalSize());
            }
         } else {
            int var1 = this.startX;
            return new DiffUtil.Diagonal(var1, this.startY, this.endX - var1);
         }
      }
   }
}
