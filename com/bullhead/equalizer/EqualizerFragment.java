package com.bullhead.equalizer;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuff.Mode;
import android.media.audiofx.BassBoost;
import android.media.audiofx.Equalizer;
import android.media.audiofx.PresetReverb;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.View.OnClickListener;
import android.view.ViewGroup.LayoutParams;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.AdapterView.OnItemSelectedListener;
import android.widget.CompoundButton.OnCheckedChangeListener;
import android.widget.SeekBar.OnSeekBarChangeListener;
import androidx.appcompat.widget.SwitchCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.db.chart.model.LineSet;
import com.db.chart.view.AxisController;
import com.db.chart.view.ChartView;
import com.db.chart.view.LineChartView;
import java.util.ArrayList;
import java.util.Objects;

public class EqualizerFragment extends Fragment {
   public static final String ARG_AUDIO_SESSIOIN_ID = "audio_session_id";
   private static int audioSesionId;
   public static BassBoost bassBoost;
   public static Equalizer mEqualizer;
   public static PresetReverb presetReverb;
   static boolean showBackButton = true;
   static int themeColor = Color.parseColor("#B24242");
   ImageView backBtn;
   AnalogController bassController;
   LineChartView chart;
   Context ctx;
   LineSet dataset;
   FrameLayout equalizerBlocker;
   SwitchCompat equalizerSwitch;
   TextView fragTitle;
   LinearLayout mLinearLayout;
   short numberOfFrequencyBands;
   Paint paint;
   float[] points;
   Spinner presetSpinner;
   AnalogController reverbController;
   SeekBar[] seekBarFinal;
   ImageView spinnerDropDownIcon;
   int y = 0;

   public EqualizerFragment() {
      this.seekBarFinal = new SeekBar[5];
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public static void initEq(Context var0, int var1) {
      RuntimeException var10000;
      label50: {
         EqualizerModel var11;
         try {
            StringBuilder var3 = new StringBuilder();
            var3.append("audioSesionId:");
            var3.append(var1);
            Log.d("EqualizerFragment", var3.toString());
            Settings.isEditing = true;
            audioSesionId = var1;
            var11 = Settings.equalizerModel;
         } catch (RuntimeException var9) {
            var10000 = var9;
            boolean var10001 = false;
            break label50;
         }

         short var2 = 0;
         if (var11 == null) {
            try {
               var11 = new EqualizerModel();
               Settings.equalizerModel = var11;
               Settings.equalizerModel.setReverbPreset((short)0);
               Settings.equalizerModel.setBassStrength((short)52);
            } catch (RuntimeException var8) {
               var10000 = var8;
               boolean var18 = false;
               break label50;
            }
         }

         label39: {
            try {
               Settings.isEqualizerEnabled = SettingUtils.getBooleanSetting(var0, "isEqualizerEnabled", false);
               Equalizer var13 = new Equalizer(0, var1);
               mEqualizer = var13;
               BassBoost var14 = new BassBoost(0, var1);
               bassBoost = var14;
               var14.setEnabled(SettingUtils.getBooleanSetting(var0, "isEqualizerEnabled", false));
               android.media.audiofx.BassBoost.Settings var4 = bassBoost.getProperties();
               android.media.audiofx.BassBoost.Settings var15 = new android.media.audiofx.BassBoost.Settings(var4.toString());
               var15.strength = Settings.equalizerModel.getBassStrength();
               bassBoost.setProperties(var15);
               PresetReverb var16 = new PresetReverb(0, var1);
               presetReverb = var16;
               var16.setPreset(Settings.equalizerModel.getReverbPreset());
               presetReverb.setEnabled(SettingUtils.getBooleanSetting(var0, "isEqualizerEnabled", false));
               mEqualizer.setEnabled(SettingUtils.getBooleanSetting(var0, "isEqualizerEnabled", false));
               if (Settings.presetPos == 0) {
                  break label39;
               }
            } catch (RuntimeException var7) {
               var10000 = var7;
               boolean var19 = false;
               break label50;
            }

            try {
               mEqualizer.usePreset((short)Settings.presetPos);
               return;
            } catch (RuntimeException var6) {
               var10000 = var6;
               boolean var20 = false;
               break label50;
            }
         }

         while (true) {
            try {
               if (var2 >= mEqualizer.getNumberOfBands()) {
                  return;
               }

               mEqualizer.setBandLevel(var2, (short)Settings.seekbarpos[var2]);
            } catch (RuntimeException var5) {
               var10000 = var5;
               boolean var21 = false;
               break;
            }

            var2++;
         }
      }

      RuntimeException var17 = var10000;
      var17.printStackTrace();
      StringBuilder var10 = new StringBuilder();
      var10.append("e:");
      var10.append(var17);
      Log.d("EqualizerFragment", var10.toString());
   }

   public static EqualizerFragment.Builder newBuilder() {
      return new EqualizerFragment.Builder();
   }

   public static EqualizerFragment newInstance(int var0) {
      Bundle var1 = new Bundle();
      var1.putInt("audio_session_id", var0);
      EqualizerFragment var2 = new EqualizerFragment();
      var2.setArguments(var1);
      return var2;
   }

   public static void releaseEq() {
      Equalizer var0 = mEqualizer;
      if (var0 != null) {
         var0.release();
      }

      BassBoost var1 = bassBoost;
      if (var1 != null) {
         var1.release();
      }

      PresetReverb var2 = presetReverb;
      if (var2 != null) {
         var2.release();
      }

      Settings.isEditing = false;
   }

   public void equalizeSound() {
      ArrayList var5 = new ArrayList();
      ArrayAdapter var4 = new ArrayAdapter(this.ctx, R.layout.spinner_item, var5);
      var4.setDropDownViewResource(17367049);
      var5.add("自定义");

      for (short var1 = 0; var1 < mEqualizer.getNumberOfPresets(); var1++) {
         String var3 = mEqualizer.getPresetName(var1);
         var3.hashCode();
         switch (var3) {
            case "Normal":
               var3 = "标准";
               break;
            case "Heavy Metal":
               var3 = "重金属";
               break;
            case "Hip Hop":
               var3 = "嘻哈";
               break;
            case "Pop":
               var3 = "流行音乐";
               break;
            case "Flat":
               var3 = "重置";
               break;
            case "Folk":
               var3 = "民谣";
               break;
            case "Jazz":
               var3 = "爵士";
               break;
            case "Rock":
               var3 = "摇滚";
               break;
            case "Dance":
               var3 = "舞曲";
               break;
            case "Classical":
               var3 = "古典";
               break;
            case "Custom":
               var3 = "自定义";
               break;
            default:
               var3 = "";
         }

         var5.add(var3);
      }

      this.presetSpinner.setAdapter(var4);
      if (Settings.isEqualizerReloaded && Settings.presetPos != 0) {
         this.presetSpinner.setSelection(Settings.presetPos);
      }

      this.presetSpinner.setOnItemSelectedListener(new OnItemSelectedListener(this) {
         final EqualizerFragment this$0;

         {
            this.this$0 = var1;
         }

         // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
         public void onItemSelected(AdapterView<?> var1, View var2, int var3, long var4) {
            label37:
            if (var3 != 0) {
               label39: {
                  short var7;
                  try {
                     EqualizerFragment.mEqualizer.usePreset((short)(var3 - 1));
                     Settings.presetPos = var3;
                     var7 = EqualizerFragment.mEqualizer.getBandLevelRange()[0];
                  } catch (Exception var10) {
                     boolean var10001 = false;
                     break label39;
                  }

                  for (short var6 = 0; var6 < 5; var6++) {
                     try {
                        this.this$0.seekBarFinal[var6].setProgress(EqualizerFragment.mEqualizer.getBandLevel(var6) - var7);
                        this.this$0.points[var6] = (float)(EqualizerFragment.mEqualizer.getBandLevel(var6) - var7);
                        Settings.seekbarpos[var6] = EqualizerFragment.mEqualizer.getBandLevel(var6);
                        Settings.equalizerModel.getSeekbarpos()[var6] = EqualizerFragment.mEqualizer.getBandLevel(var6);
                     } catch (Exception var9) {
                        boolean var11 = false;
                        break label39;
                     }
                  }

                  try {
                     this.this$0.dataset.updateValues(this.this$0.points);
                     this.this$0.chart.notifyDataUpdate();
                     break label37;
                  } catch (Exception var8) {
                     boolean var12 = false;
                  }
               }

               Toast.makeText(this.this$0.ctx, "Error while updating Equalizer", 0).show();
            }

            Settings.equalizerModel.setPresetPos(var3);
         }

         public void onNothingSelected(AdapterView<?> var1) {
         }
      });
   }

   @Override
   public void onAttach(Context var1) {
      super.onAttach(var1);
      this.ctx = var1;
   }

   @Override
   public void onCreate(Bundle var1) {
      super.onCreate(var1);
      Settings.isEditing = true;
      if (this.getArguments() != null && this.getArguments().containsKey("audio_session_id")) {
         audioSesionId = this.getArguments().getInt("audio_session_id");
      }

      initEq(this.getActivity(), this.getArguments().getInt("audio_session_id"));
   }

   @Override
   public View onCreateView(LayoutInflater var1, ViewGroup var2, Bundle var3) {
      return var1.inflate(R.layout.fragment_equalizer, var2, false);
   }

   @Override
   public void onDestroy() {
      super.onDestroy();
   }

   @Override
   public void onDestroyView() {
      super.onDestroyView();
   }

   @Override
   public void onViewCreated(View var1, Bundle var2) {
      super.onViewCreated(var1, var2);
      ImageView var11 = (ImageView)var1.findViewById(R.id.equalizer_back_btn);
      this.backBtn = var11;
      byte var5;
      if (showBackButton) {
         var5 = 0;
      } else {
         var5 = 8;
      }

      var11.setVisibility(var5);
      this.backBtn.setOnClickListener(new OnClickListener(this) {
         final EqualizerFragment this$0;

         {
            this.this$0 = var1;
         }

         public void onClick(View var1) {
            if (this.this$0.getActivity() != null) {
               this.this$0.getActivity().onBackPressed();
            }
         }
      });
      this.fragTitle = (TextView)var1.findViewById(R.id.equalizer_fragment_title);
      SwitchCompat var6 = (SwitchCompat)var1.findViewById(R.id.equalizer_switch);
      this.equalizerSwitch = var6;
      FragmentActivity var12 = this.getActivity();
      Objects.requireNonNull(var12);
      var6.setChecked(SettingUtils.getBooleanSetting((Context)var12, "isEqualizerEnabled", false));
      this.equalizerSwitch.setOnCheckedChangeListener(new OnCheckedChangeListener(this) {
         final EqualizerFragment this$0;

         {
            this.this$0 = var1;
         }

         public void onCheckedChanged(CompoundButton var1, boolean var2) {
            try {
               EqualizerFragment.mEqualizer.setEnabled(var2);
               EqualizerFragment.bassBoost.setEnabled(var2);
               EqualizerFragment.presetReverb.setEnabled(var2);
               FragmentActivity var4 = this.this$0.getActivity();
               Objects.requireNonNull(var4);
               SettingUtils.putBooleanSetting((Context)var4, "isEqualizerEnabled", var2);
               Settings.isEqualizerEnabled = SettingUtils.getBooleanSetting(this.this$0.getActivity(), "isEqualizerEnabled", false);
               Settings.equalizerModel.setEqualizerEnabled(SettingUtils.getBooleanSetting(this.this$0.getActivity(), "isEqualizerEnabled", false));
            } catch (Exception var3) {
               var3.printStackTrace();
               Toast.makeText(this.this$0.getActivity(), var3.toString(), 0).show();
            }
         }
      });
      ImageView var13 = (ImageView)var1.findViewById(R.id.spinner_dropdown_icon);
      this.spinnerDropDownIcon = var13;
      var13.setOnClickListener(new OnClickListener(this) {
         final EqualizerFragment this$0;

         {
            this.this$0 = var1;
         }

         public void onClick(View var1) {
            this.this$0.presetSpinner.performClick();
         }
      });
      this.presetSpinner = (Spinner)var1.findViewById(R.id.equalizer_preset_spinner);
      this.equalizerBlocker = (FrameLayout)var1.findViewById(R.id.equalizerBlocker);
      this.chart = (LineChartView)var1.findViewById(R.id.lineChart);
      this.paint = new Paint();
      this.dataset = new LineSet();
      this.bassController = (AnalogController)var1.findViewById(R.id.controllerBass);
      this.reverbController = (AnalogController)var1.findViewById(R.id.controller3D);
      this.bassController.circlePaint2.setColor(themeColor);
      this.bassController.linePaint.setColor(themeColor);
      this.bassController.invalidate();
      this.reverbController.circlePaint2.setColor(themeColor);
      this.bassController.linePaint.setColor(themeColor);
      this.reverbController.invalidate();
      if (!Settings.isEqualizerReloaded) {
         label76: {
            BassBoost var14 = bassBoost;
            if (var14 != null) {
               try {
                  var5 = var14.getRoundedStrength() * 19 / 1000;
                  break label76;
               } catch (Exception var9) {
                  var9.printStackTrace();
               }
            }

            var5 = 0;
         }

         PresetReverb var15 = presetReverb;
         if (var15 != null) {
            try {
               this.y = var15.getPreset() * 19 / 6;
            } catch (Exception var8) {
               var8.printStackTrace();
            }
         }

         if (var5 == 0) {
            this.bassController.setProgress(1);
         } else {
            this.bassController.setProgress(var5);
         }

         var5 = this.y;
         if (var5 == 0) {
            this.reverbController.setProgress(1);
         } else {
            this.reverbController.setProgress(var5);
         }
      } else {
         var5 = Settings.bassStrength * 19 / 1000;
         this.y = Settings.reverbPreset * 19 / 6;
         if (var5 == 0) {
            this.bassController.setProgress(1);
         } else {
            this.bassController.setProgress(var5);
         }

         var5 = this.y;
         if (var5 == 0) {
            this.reverbController.setProgress(1);
         } else {
            this.reverbController.setProgress(var5);
         }
      }

      this.bassController.setOnProgressChangedListener(new AnalogController.onProgressChangedListener(this) {
         final EqualizerFragment this$0;

         {
            this.this$0 = var1;
         }

         @Override
         public void onProgressChanged(int var1) {
            Settings.bassStrength = (short)((int)((float)var1 * 52.63158F));

            try {
               EqualizerFragment.bassBoost.setStrength(Settings.bassStrength);
               Settings.equalizerModel.setBassStrength(Settings.bassStrength);
            } catch (Exception var3) {
               var3.printStackTrace();
            }
         }
      });
      this.reverbController.setOnProgressChangedListener(new AnalogController.onProgressChangedListener(this) {
         final EqualizerFragment this$0;

         {
            this.this$0 = var1;
         }

         @Override
         public void onProgressChanged(int var1) {
            Settings.reverbPreset = (short)(var1 * 6 / 19);
            Settings.equalizerModel.setReverbPreset(Settings.reverbPreset);

            try {
               EqualizerFragment.presetReverb.setPreset(Settings.reverbPreset);
            } catch (Exception var3) {
               var3.printStackTrace();
            }

            this.this$0.y = var1;
         }
      });
      this.mLinearLayout = (LinearLayout)var1.findViewById(R.id.equalizerContainer);
      TextView var16 = new TextView(this.getContext());
      var16.setText(R.string.eq);
      var16.setTextSize(20.0F);
      var16.setGravity(1);
      this.numberOfFrequencyBands = 5;
      this.points = new float[5];
      short var4 = mEqualizer.getBandLevelRange()[0];
      short var25 = mEqualizer.getBandLevelRange()[1];

      for (short var3 = 0; var3 < this.numberOfFrequencyBands; var3++) {
         TextView var7 = new TextView(this.getContext());
         var7.setLayoutParams(new LayoutParams(-1, -2));
         var7.setGravity(1);
         var7.setTextColor(Color.parseColor("#FFFFFF"));
         StringBuilder var17 = new StringBuilder();
         var17.append(mEqualizer.getCenterFreq(var3) / 1000);
         var17.append("Hz");
         var7.setText(var17.toString());
         new LinearLayout(this.getContext()).setOrientation(1);
         TextView var18 = new TextView(this.getContext());
         var18.setLayoutParams(new LayoutParams(-2, -1));
         var18.setTextColor(Color.parseColor("#FFFFFF"));
         StringBuilder var26 = new StringBuilder();
         var26.append(var4 / 100);
         var26.append("dB");
         var18.setText(var26.toString());
         TextView var27 = new TextView(this.getContext());
         var18.setLayoutParams(new LayoutParams(-2, -2));
         var27.setTextColor(Color.parseColor("#FFFFFF"));
         StringBuilder var19 = new StringBuilder();
         var19.append(var25 / 100);
         var19.append("dB");
         var27.setText(var19.toString());
         (new android.widget.LinearLayout.LayoutParams(-1, -2)).weight = 1.0F;
         SeekBar var20 = new SeekBar(this.getContext());
         TextView var28 = new TextView(this.getContext());
         if (var3 != 0) {
            if (var3 != 1) {
               if (var3 != 2) {
                  if (var3 != 3) {
                     if (var3 == 4) {
                        var20 = (SeekBar)var1.findViewById(R.id.seekBar5);
                        var28 = (TextView)var1.findViewById(R.id.textView5);
                     }
                  } else {
                     var20 = (SeekBar)var1.findViewById(R.id.seekBar4);
                     var28 = (TextView)var1.findViewById(R.id.textView4);
                  }
               } else {
                  var20 = (SeekBar)var1.findViewById(R.id.seekBar3);
                  var28 = (TextView)var1.findViewById(R.id.textView3);
               }
            } else {
               var20 = (SeekBar)var1.findViewById(R.id.seekBar2);
               var28 = (TextView)var1.findViewById(R.id.textView2);
            }
         } else {
            var20 = (SeekBar)var1.findViewById(R.id.seekBar1);
            var28 = (TextView)var1.findViewById(R.id.textView1);
         }

         this.seekBarFinal[var3] = var20;
         var20.getProgressDrawable().setColorFilter(new PorterDuffColorFilter(-12303292, Mode.SRC_IN));
         var20.getThumb().setColorFilter(new PorterDuffColorFilter(themeColor, Mode.SRC_IN));
         var20.setId(var3);
         var20.setMax(var25 - var4);
         var28.setText(var7.getText());
         var28.setTextColor(-1);
         var28.setTextAlignment(4);
         if (Settings.isEqualizerReloaded) {
            this.points[var3] = (float)(Settings.seekbarpos[var3] - var4);
            this.dataset.addPoint(var7.getText().toString(), this.points[var3]);
            var20.setProgress(Settings.seekbarpos[var3] - var4);
         } else {
            this.points[var3] = (float)(mEqualizer.getBandLevel(var3) - var4);
            this.dataset.addPoint(var7.getText().toString(), this.points[var3]);
            var20.setProgress(mEqualizer.getBandLevel(var3) - var4);
            Settings.seekbarpos[var3] = mEqualizer.getBandLevel(var3);
            Settings.isEqualizerReloaded = true;
         }

         var20.setOnSeekBarChangeListener(
            new OnSeekBarChangeListener(this, var3, var4) {
               final EqualizerFragment this$0;
               final short val$equalizerBandIndex;
               final short val$lowerEqualizerBandLevel;

               {
                  this.this$0 = var1;
                  this.val$equalizerBandIndex = var2;
                  this.val$lowerEqualizerBandLevel = var3;
               }

               public void onProgressChanged(SeekBar var1, int var2, boolean var3) {
                  EqualizerFragment.mEqualizer.setBandLevel(this.val$equalizerBandIndex, (short)(this.val$lowerEqualizerBandLevel + var2));
                  this.this$0.points[var1.getId()] = (float)(
                     EqualizerFragment.mEqualizer.getBandLevel(this.val$equalizerBandIndex) - this.val$lowerEqualizerBandLevel
                  );
                  Settings.seekbarpos[var1.getId()] = this.val$lowerEqualizerBandLevel + var2;
                  Settings.equalizerModel.getSeekbarpos()[var1.getId()] = var2 + this.val$lowerEqualizerBandLevel;
                  this.this$0.dataset.updateValues(this.this$0.points);
                  this.this$0.chart.notifyDataUpdate();
               }

               public void onStartTrackingTouch(SeekBar var1) {
                  this.this$0.presetSpinner.setSelection(0);
                  Settings.presetPos = 0;
                  Settings.equalizerModel.setPresetPos(0);
               }

               public void onStopTrackingTouch(SeekBar var1) {
               }
            }
         );
      }

      this.equalizeSound();
      this.paint.setColor(Color.parseColor("#555555"));
      this.paint.setStrokeWidth((float)(Settings.ratio * 1.1));
      this.dataset.setColor(themeColor);
      this.dataset.setSmooth(true);
      this.dataset.setThickness(5.0F);
      this.chart.setXAxis(false);
      this.chart.setYAxis(false);
      this.chart.setYLabels(AxisController.LabelPosition.NONE);
      this.chart.setXLabels(AxisController.LabelPosition.NONE);
      this.chart.setGrid(ChartView.GridType.NONE, 7, 10, this.paint);
      this.chart.setAxisBorderValues(-300, 3300);
      this.chart.addData(this.dataset);
      this.chart.show();
      Button var10 = new Button(this.getContext());
      var10.setBackgroundColor(themeColor);
      var10.setTextColor(-1);
   }

   public static class Builder {
      private int id = -1;

      public EqualizerFragment build() {
         return EqualizerFragment.newInstance(this.id);
      }

      public EqualizerFragment.Builder setAccentColor(int var1) {
         EqualizerFragment.themeColor = var1;
         return this;
      }

      public EqualizerFragment.Builder setAudioSessionId(int var1) {
         this.id = var1;
         return this;
      }

      public EqualizerFragment.Builder setShowBackButton(boolean var1) {
         EqualizerFragment.showBackButton = var1;
         return this;
      }
   }
}
