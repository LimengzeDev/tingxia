package com.luck.picture.lib.widget;

import java.util.HashSet;
import java.util.Set;

public class SlideSelectionHandler implements SlideSelectTouchListener.OnAdvancedSlideSelectListener {
   private HashSet<Integer> mOriginalSelection;
   private final SlideSelectionHandler.ISelectionHandler mSelectionHandler;
   private SlideSelectionHandler.ISelectionStartFinishedListener mStartFinishedListener;

   public SlideSelectionHandler(SlideSelectionHandler.ISelectionHandler var1) {
      this.mSelectionHandler = var1;
      this.mStartFinishedListener = null;
   }

   private void checkedChangeSelection(int var1, int var2, boolean var3) {
      this.mSelectionHandler.changeSelection(var1, var2, var3, false);
   }

   @Override
   public void onSelectChange(int var1, int var2, boolean var3) {
      while (var1 <= var2) {
         boolean var4;
         if (var3 != this.mOriginalSelection.contains(var1)) {
            var4 = true;
         } else {
            var4 = false;
         }

         this.checkedChangeSelection(var1, var1, var4);
         var1++;
      }
   }

   @Override
   public void onSelectionFinished(int var1) {
      this.mOriginalSelection = null;
      SlideSelectionHandler.ISelectionStartFinishedListener var2 = this.mStartFinishedListener;
      if (var2 != null) {
         var2.onSelectionFinished(var1);
      }
   }

   @Override
   public void onSelectionStarted(int var1) {
      this.mOriginalSelection = new HashSet<>();
      Set var3 = this.mSelectionHandler.getSelection();
      if (var3 != null) {
         this.mOriginalSelection.addAll(var3);
      }

      boolean var2 = this.mOriginalSelection.contains(var1);
      this.mSelectionHandler.changeSelection(var1, var1, this.mOriginalSelection.contains(var1) ^ true, true);
      SlideSelectionHandler.ISelectionStartFinishedListener var4 = this.mStartFinishedListener;
      if (var4 != null) {
         var4.onSelectionStarted(var1, var2);
      }
   }

   public SlideSelectionHandler withStartFinishedListener(SlideSelectionHandler.ISelectionStartFinishedListener var1) {
      this.mStartFinishedListener = var1;
      return this;
   }

   public interface ISelectionHandler {
      void changeSelection(int var1, int var2, boolean var3, boolean var4);

      Set<Integer> getSelection();
   }

   public interface ISelectionStartFinishedListener {
      void onSelectionFinished(int var1);

      void onSelectionStarted(int var1, boolean var2);
   }
}
