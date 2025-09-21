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
import android.text.TextUtils;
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
import androidx.fragment.app.DialogFragment;
import com.db.chart.model.LineSet;
import com.db.chart.view.AxisController;
import com.db.chart.view.ChartView;
import com.db.chart.view.LineChartView;
import java.util.ArrayList;

public class DialogEqualizerFragment extends DialogFragment {
   public static final String ARG_AUDIO_SESSIOIN_ID = "audio_session_id";
   private static final String TAG = "DialogEqualizerFragment";
   private static int accentAlpha;
   private static int backgroundColor = -1;
   private static int darkBackground;
   private static int textColor;
   private static int themeColor = Color.parseColor("#B24242");
   private static int themeRes = 0;
   private static int titleRes = 0;
   private static String titleString = "";
   private int audioSesionId;
   private BassBoost bassBoost;
   private AnalogController bassController;
   private LineChartView chart;
   private Context ctx;
   private LineSet dataset;
   private Equalizer mEqualizer;
   private float[] points;
   private PresetReverb presetReverb;
   private Spinner presetSpinner;
   private AnalogController reverbController;
   private SeekBar[] seekBarFinal;
   private TextView titleTextView;
   private int y = 0;

   public DialogEqualizerFragment() {
      this.seekBarFinal = new SeekBar[5];
   }

   public static DialogEqualizerFragment.Builder newBuilder() {
      return new DialogEqualizerFragment.Builder();
   }

   private static DialogEqualizerFragment newInstance(int var0) {
      Bundle var1 = new Bundle();
      var1.putInt("audio_session_id", var0);
      DialogEqualizerFragment var2 = new DialogEqualizerFragment();
      var2.setArguments(var1);
      return var2;
   }

   public void equalizeSound() {
      ArrayList var2 = new ArrayList();
      ArrayAdapter var3 = new ArrayAdapter(this.ctx, R.layout.spinner_item, var2);
      var3.setDropDownViewResource(17367049);
      var2.add("Custom");

      for (short var1 = 0; var1 < this.mEqualizer.getNumberOfPresets(); var1++) {
         var2.add(this.mEqualizer.getPresetName(var1));
      }

      this.presetSpinner.setAdapter(var3);
      if (Settings.isEqualizerReloaded && Settings.presetPos != 0) {
         this.presetSpinner.setSelection(Settings.presetPos);
      }

      this.presetSpinner.setOnItemSelectedListener(new OnItemSelectedListener(this) {
         final DialogEqualizerFragment this$0;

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
                     this.this$0.mEqualizer.usePreset((short)(var3 - 1));
                     Settings.presetPos = var3;
                     var7 = this.this$0.mEqualizer.getBandLevelRange()[0];
                  } catch (Exception var10) {
                     boolean var10001 = false;
                     break label39;
                  }

                  for (short var6 = 0; var6 < 5; var6++) {
                     try {
                        this.this$0.seekBarFinal[var6].setProgress(this.this$0.mEqualizer.getBandLevel(var6) - var7);
                        this.this$0.points[var6] = (float)(this.this$0.mEqualizer.getBandLevel(var6) - var7);
                        Settings.seekbarpos[var6] = this.this$0.mEqualizer.getBandLevel(var6);
                        Settings.equalizerModel.getSeekbarpos()[var6] = this.this$0.mEqualizer.getBandLevel(var6);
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

   public AnalogController getBassController() {
      return this.bassController;
   }

   public AnalogController getReverbController() {
      return this.reverbController;
   }

   @Override
   public int getTheme() {
      int var1 = themeRes;
      return var1 != 0 ? var1 : super.getTheme();
   }

   public TextView getTitleTextView() {
      return this.titleTextView;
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
         this.audioSesionId = this.getArguments().getInt("audio_session_id");
      }

      EqualizerModel var3 = Settings.equalizerModel;
      short var2 = 0;
      if (var3 == null) {
         Settings.equalizerModel = new EqualizerModel();
         Settings.equalizerModel.setReverbPreset((short)0);
         Settings.equalizerModel.setBassStrength((short)52);
      }

      this.mEqualizer = new Equalizer(0, this.audioSesionId);
      BassBoost var4 = new BassBoost(0, this.audioSesionId);
      this.bassBoost = var4;
      var4.setEnabled(true);
      android.media.audiofx.BassBoost.Settings var5 = new android.media.audiofx.BassBoost.Settings(this.bassBoost.getProperties().toString());
      var5.strength = Settings.equalizerModel.getBassStrength();
      this.bassBoost.setProperties(var5);
      PresetReverb var6 = new PresetReverb(0, this.audioSesionId);
      this.presetReverb = var6;
      var6.setPreset(Settings.equalizerModel.getReverbPreset());
      this.presetReverb.setEnabled(true);
      this.mEqualizer.setEnabled(true);
      if (Settings.presetPos == 0) {
         while (var2 < this.mEqualizer.getNumberOfBands()) {
            this.mEqualizer.setBandLevel(var2, (short)Settings.seekbarpos[var2]);
            var2++;
         }
      } else {
         this.mEqualizer.usePreset((short)Settings.presetPos);
      }
   }

   @Override
   public View onCreateView(LayoutInflater var1, ViewGroup var2, Bundle var3) {
      return var1.inflate(R.layout.dialog_fragment_equalizer, var2, false);
   }

   @Override
   public void onDestroy() {
      super.onDestroy();
      Equalizer var1 = this.mEqualizer;
      if (var1 != null) {
         var1.release();
      }

      BassBoost var2 = this.bassBoost;
      if (var2 != null) {
         var2.release();
      }

      PresetReverb var3 = this.presetReverb;
      if (var3 != null) {
         var3.release();
      }

      Settings.isEditing = false;
   }

   @Override
   public void onDestroyView() {
      super.onDestroyView();
   }

   @Override
   public void onViewCreated(View var1, Bundle var2) {
      super.onViewCreated(var1, var2);
      ImageView var13 = (ImageView)var1.findViewById(R.id.equalizer_back_btn);
      var13.setOnClickListener(new OnClickListener(this) {
         final DialogEqualizerFragment this$0;

         {
            this.this$0 = var1;
         }

         public void onClick(View var1) {
            this.this$0.dismiss();
         }
      });
      var13.setColorFilter(textColor);
      var1.findViewById(R.id.equalizerLayout).setBackgroundColor(backgroundColor);
      TextView var14 = (TextView)var1.findViewById(R.id.equalizer_fragment_title);
      this.titleTextView = var14;
      var14.setTextColor(textColor);
      int var5 = titleRes;
      if (var5 != 0) {
         try {
            this.titleTextView.setText(this.getString(var5));
         } catch (Exception var10) {
            String var7 = TAG;
            StringBuilder var6 = new StringBuilder();
            var6.append("onViewCreated: unable to set title because ");
            var6.append(var10.getLocalizedMessage());
            Log.e(var7, var6.toString());
         }
      } else if (!TextUtils.isEmpty(titleString)) {
         this.titleTextView.setText(titleString);
      }

      SwitchCompat var15 = (SwitchCompat)var1.findViewById(R.id.equalizer_switch);
      var15.setChecked(true);
      var15.setOnCheckedChangeListener(new OnCheckedChangeListener(this) {
         final DialogEqualizerFragment this$0;

         {
            this.this$0 = var1;
         }

         public void onCheckedChanged(CompoundButton var1, boolean var2) {
            this.this$0.mEqualizer.setEnabled(var2);
            this.this$0.bassBoost.setEnabled(var2);
            this.this$0.presetReverb.setEnabled(var2);
         }
      });
      Spinner var16 = (Spinner)var1.findViewById(R.id.equalizer_preset_spinner);
      this.presetSpinner = var16;
      var16.getBackground().setColorFilter(textColor, Mode.SRC_ATOP);
      this.chart = (LineChartView)var1.findViewById(R.id.lineChart);
      Paint var32 = new Paint();
      this.dataset = new LineSet();
      this.bassController = (AnalogController)var1.findViewById(R.id.controllerBass);
      this.reverbController = (AnalogController)var1.findViewById(R.id.controller3D);
      this.bassController.setLabel("BASS");
      this.reverbController.setLabel("3D");
      this.bassController.circlePaint2.setColor(themeColor);
      this.bassController.linePaint.setColor(themeColor);
      this.bassController.invalidate();
      this.reverbController.circlePaint2.setColor(themeColor);
      this.reverbController.linePaint.setColor(themeColor);
      this.reverbController.invalidate();
      if (!Settings.isEqualizerReloaded) {
         label82: {
            BassBoost var17 = this.bassBoost;
            if (var17 != null) {
               try {
                  var5 = var17.getRoundedStrength() * 19 / 1000;
                  break label82;
               } catch (Exception var11) {
                  var11.printStackTrace();
               }
            }

            var5 = 0;
         }

         PresetReverb var18 = this.presetReverb;
         if (var18 != null) {
            try {
               this.y = var18.getPreset() * 19 / 6;
            } catch (Exception var9) {
               var9.printStackTrace();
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
         final DialogEqualizerFragment this$0;

         {
            this.this$0 = var1;
         }

         @Override
         public void onProgressChanged(int var1) {
            Settings.bassStrength = (short)((int)((float)var1 * 52.63158F));

            try {
               this.this$0.bassBoost.setStrength(Settings.bassStrength);
               Settings.equalizerModel.setBassStrength(Settings.bassStrength);
            } catch (Exception var3) {
               var3.printStackTrace();
            }
         }
      });
      this.reverbController.setOnProgressChangedListener(new AnalogController.onProgressChangedListener(this) {
         final DialogEqualizerFragment this$0;

         {
            this.this$0 = var1;
         }

         @Override
         public void onProgressChanged(int var1) {
            Settings.reverbPreset = (short)(var1 * 6 / 19);
            Settings.equalizerModel.setReverbPreset(Settings.reverbPreset);

            try {
               this.this$0.presetReverb.setPreset(Settings.reverbPreset);
            } catch (Exception var3) {
               var3.printStackTrace();
            }

            this.this$0.y = var1;
         }
      });
      TextView var19 = new TextView(this.ctx);
      var19.setText(R.string.eq);
      var19.setTextSize(20.0F);
      var19.setGravity(1);
      this.points = new float[5];
      short var4 = this.mEqualizer.getBandLevelRange()[0];
      short var28 = this.mEqualizer.getBandLevelRange()[1];

      for (short var3 = 0; var3 < 5; var3++) {
         TextView var8 = new TextView(this.ctx);
         var8.setLayoutParams(new LayoutParams(-1, -2));
         var8.setGravity(1);
         var8.setTextColor(textColor);
         StringBuilder var20 = new StringBuilder();
         var20.append(this.mEqualizer.getCenterFreq(var3) / 1000);
         var20.append("Hz");
         var8.setText(var20.toString());
         new LinearLayout(this.ctx).setOrientation(1);
         TextView var29 = new TextView(this.ctx);
         var29.setLayoutParams(new LayoutParams(-2, -1));
         var29.setTextColor(textColor);
         StringBuilder var21 = new StringBuilder();
         var21.append(var4 / 100);
         var21.append("dB");
         var29.setText(var21.toString());
         TextView var22 = new TextView(this.ctx);
         var29.setLayoutParams(new LayoutParams(-2, -2));
         var22.setTextColor(textColor);
         StringBuilder var30 = new StringBuilder();
         var30.append(var28 / 100);
         var30.append("dB");
         var22.setText(var30.toString());
         (new android.widget.LinearLayout.LayoutParams(-1, -2)).weight = 1.0F;
         SeekBar var23 = new SeekBar(this.ctx);
         var29 = new TextView(this.ctx);
         if (var3 != 0) {
            if (var3 != 1) {
               if (var3 != 2) {
                  if (var3 != 3) {
                     if (var3 == 4) {
                        var23 = (SeekBar)var1.findViewById(R.id.seekBar5);
                        var29 = (TextView)var1.findViewById(R.id.textView5);
                     }
                  } else {
                     var23 = (SeekBar)var1.findViewById(R.id.seekBar4);
                     var29 = (TextView)var1.findViewById(R.id.textView4);
                  }
               } else {
                  var23 = (SeekBar)var1.findViewById(R.id.seekBar3);
                  var29 = (TextView)var1.findViewById(R.id.textView3);
               }
            } else {
               var23 = (SeekBar)var1.findViewById(R.id.seekBar2);
               var29 = (TextView)var1.findViewById(R.id.textView2);
            }
         } else {
            var23 = (SeekBar)var1.findViewById(R.id.seekBar1);
            var29 = (TextView)var1.findViewById(R.id.textView1);
         }

         this.seekBarFinal[var3] = var23;
         var23.getProgressDrawable().setColorFilter(new PorterDuffColorFilter(-12303292, Mode.SRC_IN));
         var23.getThumb().setColorFilter(new PorterDuffColorFilter(themeColor, Mode.SRC_IN));
         var23.setId(var3);
         var23.setMax(var28 - var4);
         var29.setText(var8.getText());
         var29.setTextColor(textColor);
         var29.setTextAlignment(4);
         if (Settings.isEqualizerReloaded) {
            this.points[var3] = (float)(Settings.seekbarpos[var3] - var4);
            this.dataset.addPoint(var8.getText().toString(), this.points[var3]);
            var23.setProgress(Settings.seekbarpos[var3] - var4);
         } else {
            this.points[var3] = (float)(this.mEqualizer.getBandLevel(var3) - var4);
            this.dataset.addPoint(var8.getText().toString(), this.points[var3]);
            var23.setProgress(this.mEqualizer.getBandLevel(var3) - var4);
            Settings.seekbarpos[var3] = this.mEqualizer.getBandLevel(var3);
            Settings.isEqualizerReloaded = true;
         }

         var23.setOnSeekBarChangeListener(new OnSeekBarChangeListener(this, var3, var4) {
            final DialogEqualizerFragment this$0;
            final short val$equalizerBandIndex;
            final short val$lowerEqualizerBandLevel;

            {
               this.this$0 = var1;
               this.val$equalizerBandIndex = var2;
               this.val$lowerEqualizerBandLevel = var3;
            }

            public void onProgressChanged(SeekBar var1, int var2, boolean var3) {
               this.this$0.mEqualizer.setBandLevel(this.val$equalizerBandIndex, (short)(this.val$lowerEqualizerBandLevel + var2));
               this.this$0.points[var1.getId()] = (float)(this.this$0.mEqualizer.getBandLevel(this.val$equalizerBandIndex) - this.val$lowerEqualizerBandLevel);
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
         });
      }

      this.equalizeSound();
      var32.setColor(textColor);
      var32.setStrokeWidth((float)(Settings.ratio * 1.1));
      this.dataset.setColor(themeColor);
      this.dataset.setSmooth(true);
      this.dataset.setThickness(5.0F);
      this.chart.setXAxis(false);
      this.chart.setYAxis(false);
      this.chart.setYLabels(AxisController.LabelPosition.NONE);
      this.chart.setXLabels(AxisController.LabelPosition.NONE);
      this.chart.setGrid(ChartView.GridType.NONE, 7, 10, var32);
      this.chart.setAxisBorderValues(-300, 3300);
      this.chart.addData(this.dataset);
      this.chart.show();
      Button var12 = new Button(this.ctx);
      var12.setBackgroundColor(themeColor);
      var12.setTextColor(textColor);
   }

   public static class Builder {
      private int id = -1;

      public DialogEqualizerFragment.Builder accentAlpha(int var1) {
         DialogEqualizerFragment.accentAlpha = var1;
         return this;
      }

      public DialogEqualizerFragment build() {
         return DialogEqualizerFragment.newInstance(this.id);
      }

      public DialogEqualizerFragment.Builder darkColor(int var1) {
         DialogEqualizerFragment.darkBackground = var1;
         return this;
      }

      public DialogEqualizerFragment.Builder setAccentColor(int var1) {
         DialogEqualizerFragment.themeColor = var1;
         return this;
      }

      public DialogEqualizerFragment.Builder setAudioSessionId(int var1) {
         this.id = var1;
         return this;
      }

      public DialogEqualizerFragment.Builder setThemeRes(int var1) {
         DialogEqualizerFragment.themeRes = var1;
         return this;
      }

      public DialogEqualizerFragment.Builder textColor(int var1) {
         DialogEqualizerFragment.textColor = var1;
         return this;
      }

      public DialogEqualizerFragment.Builder themeColor(int var1) {
         DialogEqualizerFragment.backgroundColor = var1;
         return this;
      }

      public DialogEqualizerFragment.Builder title(int var1) {
         DialogEqualizerFragment.titleRes = var1;
         return this;
      }

      public DialogEqualizerFragment.Builder title(String var1) {
         DialogEqualizerFragment.titleString = var1;
         return this;
      }
   }
}
