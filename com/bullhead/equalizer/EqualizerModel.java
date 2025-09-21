package com.bullhead.equalizer;

import java.io.Serializable;

public class EqualizerModel implements Serializable {
   private short bassStrength;
   private boolean isEqualizerEnabled;
   private int presetPos;
   private short reverbPreset;
   private int[] seekbarpos = new int[5];

   public EqualizerModel() {
      this.isEqualizerEnabled = true;
      this.reverbPreset = -1;
      this.bassStrength = -1;
   }

   public short getBassStrength() {
      return this.bassStrength;
   }

   public int getPresetPos() {
      return this.presetPos;
   }

   public short getReverbPreset() {
      return this.reverbPreset;
   }

   public int[] getSeekbarpos() {
      return this.seekbarpos;
   }

   public boolean isEqualizerEnabled() {
      return this.isEqualizerEnabled;
   }

   public void setBassStrength(short var1) {
      this.bassStrength = var1;
   }

   public void setEqualizerEnabled(boolean var1) {
      this.isEqualizerEnabled = var1;
   }

   public void setPresetPos(int var1) {
      this.presetPos = var1;
   }

   public void setReverbPreset(short var1) {
      this.reverbPreset = var1;
   }

   public void setSeekbarpos(int[] var1) {
      this.seekbarpos = var1;
   }
}
