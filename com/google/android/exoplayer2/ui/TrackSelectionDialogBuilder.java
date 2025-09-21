package com.google.android.exoplayer2.ui;

import android.app.Dialog;
import android.app.AlertDialog.Builder;
import android.content.Context;
import android.content.DialogInterface.OnClickListener;
import android.view.LayoutInflater;
import android.view.View;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.trackselection.DefaultTrackSelector;
import com.google.android.exoplayer2.trackselection.MappingTrackSelector;
import com.google.android.exoplayer2.util.Assertions;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public final class TrackSelectionDialogBuilder {
   private boolean allowAdaptiveSelections;
   private boolean allowMultipleOverrides;
   private final TrackSelectionDialogBuilder.DialogCallback callback;
   private final Context context;
   private boolean isDisabled;
   private final MappingTrackSelector.MappedTrackInfo mappedTrackInfo;
   private List<DefaultTrackSelector.SelectionOverride> overrides;
   private final int rendererIndex;
   private boolean showDisableOption;
   private int themeResId;
   private final CharSequence title;
   private Comparator<Format> trackFormatComparator;
   private TrackNameProvider trackNameProvider;

   public TrackSelectionDialogBuilder(Context var1, CharSequence var2, DefaultTrackSelector var3, int var4) {
      this.context = var1;
      this.title = var2;
      MappingTrackSelector.MappedTrackInfo var6 = Assertions.checkNotNull(var3.getCurrentMappedTrackInfo());
      this.mappedTrackInfo = var6;
      this.rendererIndex = var4;
      TrackGroupArray var5 = var6.getTrackGroups(var4);
      DefaultTrackSelector.Parameters var9 = var3.getParameters();
      this.isDisabled = var9.getRendererDisabled(var4);
      DefaultTrackSelector.SelectionOverride var7 = var9.getSelectionOverride(var4, var5);
      List var8;
      if (var7 == null) {
         var8 = Collections.emptyList();
      } else {
         var8 = Collections.singletonList(var7);
      }

      this.overrides = var8;
      this.callback = new TrackSelectionDialogBuilder$$ExternalSyntheticLambda1(var3, var9, var4, var5);
   }

   public TrackSelectionDialogBuilder(
      Context var1, CharSequence var2, MappingTrackSelector.MappedTrackInfo var3, int var4, TrackSelectionDialogBuilder.DialogCallback var5
   ) {
      this.context = var1;
      this.title = var2;
      this.mappedTrackInfo = var3;
      this.rendererIndex = var4;
      this.callback = var5;
      this.overrides = Collections.emptyList();
   }

   private Dialog buildForAndroidX() {
      try {
         Class var2 = Class.forName("androidx.appcompat.app.AlertDialog$Builder");
         Object var1 = var2.getConstructor(Context.class, int.class).newInstance(this.context, this.themeResId);
         View var3 = LayoutInflater.from((Context)var2.getMethod("getContext").invoke(var1)).inflate(R.layout.exo_track_selection_dialog, null);
         OnClickListener var4 = this.setUpDialogView(var3);
         var2.getMethod("setTitle", CharSequence.class).invoke(var1, this.title);
         var2.getMethod("setView", View.class).invoke(var1, var3);
         var2.getMethod("setPositiveButton", int.class, OnClickListener.class).invoke(var1, 17039370, var4);
         var2.getMethod("setNegativeButton", int.class, OnClickListener.class).invoke(var1, 17039360, null);
         return (Dialog)var2.getMethod("create").invoke(var1);
      } catch (ClassNotFoundException var5) {
         return null;
      } catch (Exception var6) {
         throw new IllegalStateException(var6);
      }
   }

   private Dialog buildForPlatform() {
      Builder var1 = new Builder(this.context, this.themeResId);
      View var3 = LayoutInflater.from(var1.getContext()).inflate(R.layout.exo_track_selection_dialog, null);
      OnClickListener var2 = this.setUpDialogView(var3);
      return var1.setTitle(this.title).setView(var3).setPositiveButton(17039370, var2).setNegativeButton(17039360, null).create();
   }

   private OnClickListener setUpDialogView(View var1) {
      TrackSelectionView var3 = (TrackSelectionView)var1.findViewById(R.id.exo_track_selection_view);
      var3.setAllowMultipleOverrides(this.allowMultipleOverrides);
      var3.setAllowAdaptiveSelections(this.allowAdaptiveSelections);
      var3.setShowDisableOption(this.showDisableOption);
      TrackNameProvider var2 = this.trackNameProvider;
      if (var2 != null) {
         var3.setTrackNameProvider(var2);
      }

      var3.init(this.mappedTrackInfo, this.rendererIndex, this.isDisabled, this.overrides, this.trackFormatComparator, null);
      return new TrackSelectionDialogBuilder$$ExternalSyntheticLambda0(this, var3);
   }

   public Dialog build() {
      Dialog var2 = this.buildForAndroidX();
      Dialog var1 = var2;
      if (var2 == null) {
         var1 = this.buildForPlatform();
      }

      return var1;
   }

   public TrackSelectionDialogBuilder setAllowAdaptiveSelections(boolean var1) {
      this.allowAdaptiveSelections = var1;
      return this;
   }

   public TrackSelectionDialogBuilder setAllowMultipleOverrides(boolean var1) {
      this.allowMultipleOverrides = var1;
      return this;
   }

   public TrackSelectionDialogBuilder setIsDisabled(boolean var1) {
      this.isDisabled = var1;
      return this;
   }

   public TrackSelectionDialogBuilder setOverride(DefaultTrackSelector.SelectionOverride var1) {
      List var2;
      if (var1 == null) {
         var2 = Collections.emptyList();
      } else {
         var2 = Collections.singletonList(var1);
      }

      return this.setOverrides(var2);
   }

   public TrackSelectionDialogBuilder setOverrides(List<DefaultTrackSelector.SelectionOverride> var1) {
      this.overrides = var1;
      return this;
   }

   public TrackSelectionDialogBuilder setShowDisableOption(boolean var1) {
      this.showDisableOption = var1;
      return this;
   }

   public TrackSelectionDialogBuilder setTheme(int var1) {
      this.themeResId = var1;
      return this;
   }

   public void setTrackFormatComparator(Comparator<Format> var1) {
      this.trackFormatComparator = var1;
   }

   public TrackSelectionDialogBuilder setTrackNameProvider(TrackNameProvider var1) {
      this.trackNameProvider = var1;
      return this;
   }

   public interface DialogCallback {
      void onTracksSelected(boolean var1, List<DefaultTrackSelector.SelectionOverride> var2);
   }
}
