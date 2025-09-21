package com.google.android.exoplayer2.ui;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.CheckedTextView;
import android.widget.LinearLayout;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.trackselection.DefaultTrackSelector;
import com.google.android.exoplayer2.trackselection.MappingTrackSelector;
import com.google.android.exoplayer2.util.Assertions;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

public class TrackSelectionView extends LinearLayout {
   private boolean allowAdaptiveSelections;
   private boolean allowMultipleOverrides;
   private final TrackSelectionView.ComponentListener componentListener;
   private final CheckedTextView defaultView;
   private final CheckedTextView disableView;
   private final LayoutInflater inflater;
   private boolean isDisabled;
   private TrackSelectionView.TrackSelectionListener listener;
   private MappingTrackSelector.MappedTrackInfo mappedTrackInfo;
   private final SparseArray<DefaultTrackSelector.SelectionOverride> overrides;
   private int rendererIndex;
   private final int selectableItemBackgroundResourceId;
   private TrackGroupArray trackGroups;
   private Comparator<TrackSelectionView.TrackInfo> trackInfoComparator;
   private TrackNameProvider trackNameProvider;
   private CheckedTextView[][] trackViews;

   public TrackSelectionView(Context var1) {
      this(var1, null);
   }

   public TrackSelectionView(Context var1, AttributeSet var2) {
      this(var1, var2, 0);
   }

   public TrackSelectionView(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3);
      this.setOrientation(1);
      this.overrides = new SparseArray();
      this.setSaveFromParentEnabled(false);
      TypedArray var6 = var1.getTheme().obtainStyledAttributes(new int[]{16843534});
      var3 = var6.getResourceId(0, 0);
      this.selectableItemBackgroundResourceId = var3;
      var6.recycle();
      LayoutInflater var7 = LayoutInflater.from(var1);
      this.inflater = var7;
      TrackSelectionView.ComponentListener var5 = new TrackSelectionView.ComponentListener(this);
      this.componentListener = var5;
      this.trackNameProvider = new DefaultTrackNameProvider(this.getResources());
      this.trackGroups = TrackGroupArray.EMPTY;
      CheckedTextView var4 = (CheckedTextView)var7.inflate(17367055, this, false);
      this.disableView = var4;
      var4.setBackgroundResource(var3);
      var4.setText(R.string.exo_track_selection_none);
      var4.setEnabled(false);
      var4.setFocusable(true);
      var4.setOnClickListener(var5);
      var4.setVisibility(8);
      this.addView(var4);
      this.addView(var7.inflate(R.layout.exo_list_divider, this, false));
      CheckedTextView var8 = (CheckedTextView)var7.inflate(17367055, this, false);
      this.defaultView = var8;
      var8.setBackgroundResource(var3);
      var8.setText(R.string.exo_track_selection_auto);
      var8.setEnabled(false);
      var8.setFocusable(true);
      var8.setOnClickListener(var5);
      this.addView(var8);
   }

   private static int[] getTracksAdding(int[] var0, int var1) {
      var0 = Arrays.copyOf(var0, var0.length + 1);
      var0[var0.length - 1] = var1;
      return var0;
   }

   private static int[] getTracksRemoving(int[] var0, int var1) {
      int[] var7 = new int[var0.length - 1];
      int var5 = var0.length;
      int var4 = 0;
      int var2 = 0;

      while (var4 < var5) {
         int var6 = var0[var4];
         int var3 = var2;
         if (var6 != var1) {
            var7[var2] = var6;
            var3 = var2 + 1;
         }

         var4++;
         var2 = var3;
      }

      return var7;
   }

   private void onClick(View var1) {
      if (var1 == this.disableView) {
         this.onDisableViewClicked();
      } else if (var1 == this.defaultView) {
         this.onDefaultViewClicked();
      } else {
         this.onTrackViewClicked(var1);
      }

      this.updateViewStates();
      TrackSelectionView.TrackSelectionListener var2 = this.listener;
      if (var2 != null) {
         var2.onTrackSelectionChanged(this.getIsDisabled(), this.getOverrides());
      }
   }

   private void onDefaultViewClicked() {
      this.isDisabled = false;
      this.overrides.clear();
   }

   private void onDisableViewClicked() {
      this.isDisabled = true;
      this.overrides.clear();
   }

   private void onTrackViewClicked(View var1) {
      this.isDisabled = false;
      TrackSelectionView.TrackInfo var8 = Assertions.checkNotNull((TrackSelectionView.TrackInfo)var1.getTag());
      int var4 = var8.groupIndex;
      int var5 = var8.trackIndex;
      DefaultTrackSelector.SelectionOverride var11 = (DefaultTrackSelector.SelectionOverride)this.overrides.get(var4);
      Assertions.checkNotNull(this.mappedTrackInfo);
      if (var11 == null) {
         if (!this.allowMultipleOverrides && this.overrides.size() > 0) {
            this.overrides.clear();
         }

         this.overrides.put(var4, new DefaultTrackSelector.SelectionOverride(var4, var5));
      } else {
         int var3 = var11.length;
         int[] var12 = var11.tracks;
         boolean var7 = ((CheckedTextView)var1).isChecked();
         boolean var6 = this.shouldEnableAdaptiveSelection(var4);
         boolean var2;
         if (!var6 && !this.shouldEnableMultiGroupSelection()) {
            var2 = false;
         } else {
            var2 = true;
         }

         if (var7 && var2) {
            if (var3 == 1) {
               this.overrides.remove(var4);
            } else {
               int[] var10 = getTracksRemoving(var12, var5);
               this.overrides.put(var4, new DefaultTrackSelector.SelectionOverride(var4, var10));
            }
         } else if (!var7) {
            if (var6) {
               int[] var9 = getTracksAdding(var12, var5);
               this.overrides.put(var4, new DefaultTrackSelector.SelectionOverride(var4, var9));
            } else {
               this.overrides.put(var4, new DefaultTrackSelector.SelectionOverride(var4, var5));
            }
         }
      }
   }

   @RequiresNonNull({"mappedTrackInfo"})
   private boolean shouldEnableAdaptiveSelection(int var1) {
      boolean var3 = this.allowAdaptiveSelections;
      boolean var2 = true;
      if (!var3 || this.trackGroups.get(var1).length <= 1 || this.mappedTrackInfo.getAdaptiveSupport(this.rendererIndex, var1, false) == 0) {
         var2 = false;
      }

      return var2;
   }

   private boolean shouldEnableMultiGroupSelection() {
      boolean var2 = this.allowMultipleOverrides;
      boolean var1 = true;
      if (!var2 || this.trackGroups.length <= 1) {
         var1 = false;
      }

      return var1;
   }

   private void updateViewStates() {
      this.disableView.setChecked(this.isDisabled);
      CheckedTextView var4 = this.defaultView;
      boolean var3;
      if (!this.isDisabled && this.overrides.size() == 0) {
         var3 = true;
      } else {
         var3 = false;
      }

      var4.setChecked(var3);

      for (int var1 = 0; var1 < this.trackViews.length; var1++) {
         DefaultTrackSelector.SelectionOverride var6 = (DefaultTrackSelector.SelectionOverride)this.overrides.get(var1);
         int var2 = 0;

         while (true) {
            CheckedTextView[][] var5 = this.trackViews;
            if (var2 >= var5[var1].length) {
               break;
            }

            if (var6 != null) {
               TrackSelectionView.TrackInfo var7 = Assertions.checkNotNull((TrackSelectionView.TrackInfo)var5[var1][var2].getTag());
               this.trackViews[var1][var2].setChecked(var6.containsTrack(var7.trackIndex));
            } else {
               var5[var1][var2].setChecked(false);
            }

            var2++;
         }
      }
   }

   private void updateViews() {
      for (int var1 = this.getChildCount() - 1; var1 >= 3; var1--) {
         this.removeViewAt(var1);
      }

      if (this.mappedTrackInfo == null) {
         this.disableView.setEnabled(false);
         this.defaultView.setEnabled(false);
      } else {
         this.disableView.setEnabled(true);
         this.defaultView.setEnabled(true);
         TrackGroupArray var7 = this.mappedTrackInfo.getTrackGroups(this.rendererIndex);
         this.trackGroups = var7;
         this.trackViews = new CheckedTextView[var7.length][];
         boolean var5 = this.shouldEnableMultiGroupSelection();

         for (int var9 = 0; var9 < this.trackGroups.length; var9++) {
            TrackGroup var8 = this.trackGroups.get(var9);
            boolean var6 = this.shouldEnableAdaptiveSelection(var9);
            this.trackViews[var9] = new CheckedTextView[var8.length];
            int var4 = var8.length;
            TrackSelectionView.TrackInfo[] var11 = new TrackSelectionView.TrackInfo[var4];

            for (int var2 = 0; var2 < var8.length; var2++) {
               var11[var2] = new TrackSelectionView.TrackInfo(var9, var2, var8.getFormat(var2));
            }

            Comparator var12 = this.trackInfoComparator;
            if (var12 != null) {
               Arrays.sort(var11, var12);
            }

            for (int var10 = 0; var10 < var4; var10++) {
               if (var10 == 0) {
                  this.addView(this.inflater.inflate(R.layout.exo_list_divider, this, false));
               }

               int var3;
               if (!var6 && !var5) {
                  var3 = 17367055;
               } else {
                  var3 = 17367056;
               }

               CheckedTextView var13 = (CheckedTextView)this.inflater.inflate(var3, this, false);
               var13.setBackgroundResource(this.selectableItemBackgroundResourceId);
               var13.setText(this.trackNameProvider.getTrackName(var11[var10].format));
               var13.setTag(var11[var10]);
               if (this.mappedTrackInfo.getTrackSupport(this.rendererIndex, var9, var10) == 4) {
                  var13.setFocusable(true);
                  var13.setOnClickListener(this.componentListener);
               } else {
                  var13.setFocusable(false);
                  var13.setEnabled(false);
               }

               this.trackViews[var9][var10] = var13;
               this.addView(var13);
            }
         }

         this.updateViewStates();
      }
   }

   public boolean getIsDisabled() {
      return this.isDisabled;
   }

   public List<DefaultTrackSelector.SelectionOverride> getOverrides() {
      ArrayList var2 = new ArrayList(this.overrides.size());

      for (int var1 = 0; var1 < this.overrides.size(); var1++) {
         var2.add((DefaultTrackSelector.SelectionOverride)this.overrides.valueAt(var1));
      }

      return var2;
   }

   public void init(
      MappingTrackSelector.MappedTrackInfo var1,
      int var2,
      boolean var3,
      List<DefaultTrackSelector.SelectionOverride> var4,
      Comparator<Format> var5,
      TrackSelectionView.TrackSelectionListener var6
   ) {
      this.mappedTrackInfo = var1;
      this.rendererIndex = var2;
      this.isDisabled = var3;
      TrackSelectionView$$ExternalSyntheticLambda0 var8;
      if (var5 == null) {
         var8 = null;
      } else {
         var8 = new TrackSelectionView$$ExternalSyntheticLambda0(var5);
      }

      this.trackInfoComparator = var8;
      this.listener = var6;
      if (this.allowMultipleOverrides) {
         var2 = var4.size();
      } else {
         var2 = Math.min(var4.size(), 1);
      }

      for (int var7 = 0; var7 < var2; var7++) {
         DefaultTrackSelector.SelectionOverride var9 = (DefaultTrackSelector.SelectionOverride)var4.get(var7);
         this.overrides.put(var9.groupIndex, var9);
      }

      this.updateViews();
   }

   public void setAllowAdaptiveSelections(boolean var1) {
      if (this.allowAdaptiveSelections != var1) {
         this.allowAdaptiveSelections = var1;
         this.updateViews();
      }
   }

   public void setAllowMultipleOverrides(boolean var1) {
      if (this.allowMultipleOverrides != var1) {
         this.allowMultipleOverrides = var1;
         if (!var1 && this.overrides.size() > 1) {
            for (int var2 = this.overrides.size() - 1; var2 > 0; var2--) {
               this.overrides.remove(var2);
            }
         }

         this.updateViews();
      }
   }

   public void setShowDisableOption(boolean var1) {
      CheckedTextView var3 = this.disableView;
      byte var2;
      if (var1) {
         var2 = 0;
      } else {
         var2 = 8;
      }

      var3.setVisibility(var2);
   }

   public void setTrackNameProvider(TrackNameProvider var1) {
      this.trackNameProvider = Assertions.checkNotNull(var1);
      this.updateViews();
   }

   private class ComponentListener implements OnClickListener {
      final TrackSelectionView this$0;

      private ComponentListener(TrackSelectionView var1) {
         this.this$0 = var1;
      }

      public void onClick(View var1) {
         this.this$0.onClick(var1);
      }
   }

   private static final class TrackInfo {
      public final Format format;
      public final int groupIndex;
      public final int trackIndex;

      public TrackInfo(int var1, int var2, Format var3) {
         this.groupIndex = var1;
         this.trackIndex = var2;
         this.format = var3;
      }
   }

   public interface TrackSelectionListener {
      void onTrackSelectionChanged(boolean var1, List<DefaultTrackSelector.SelectionOverride> var2);
   }
}
