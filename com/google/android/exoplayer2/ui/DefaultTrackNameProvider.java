package com.google.android.exoplayer2.ui;

import android.content.res.Resources;
import android.text.TextUtils;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.Util;
import java.util.Locale;

public class DefaultTrackNameProvider implements TrackNameProvider {
   private final Resources resources;

   public DefaultTrackNameProvider(Resources var1) {
      this.resources = Assertions.checkNotNull(var1);
   }

   private String buildAudioChannelString(Format var1) {
      int var2 = var1.channelCount;
      if (var2 == -1 || var2 < 1) {
         return "";
      } else if (var2 == 1) {
         return this.resources.getString(R.string.exo_track_mono);
      } else if (var2 == 2) {
         return this.resources.getString(R.string.exo_track_stereo);
      } else if (var2 == 6 || var2 == 7) {
         return this.resources.getString(R.string.exo_track_surround_5_point_1);
      } else {
         return var2 != 8 ? this.resources.getString(R.string.exo_track_surround) : this.resources.getString(R.string.exo_track_surround_7_point_1);
      }
   }

   private String buildBitrateString(Format var1) {
      int var2 = var1.bitrate;
      String var3;
      if (var2 == -1) {
         var3 = "";
      } else {
         var3 = this.resources.getString(R.string.exo_track_bitrate, new Object[]{(float)var2 / 1000000.0F});
      }

      return var3;
   }

   private String buildLabelString(Format var1) {
      String var2;
      if (TextUtils.isEmpty(var1.label)) {
         var2 = "";
      } else {
         var2 = var1.label;
      }

      return var2;
   }

   private String buildLanguageOrLabelString(Format var1) {
      String var3 = this.joinWithSeparator(this.buildLanguageString(var1), this.buildRoleString(var1));
      String var2 = var3;
      if (TextUtils.isEmpty(var3)) {
         var2 = this.buildLabelString(var1);
      }

      return var2;
   }

   private String buildLanguageString(Format var1) {
      String var6 = var1.language;
      if (!TextUtils.isEmpty(var6) && !"und".equals(var6)) {
         Locale var7;
         if (Util.SDK_INT >= 21) {
            var7 = Locale.forLanguageTag(var6);
         } else {
            var7 = new Locale(var6);
         }

         Locale var3 = Util.getDefaultDisplayLocale();
         String var8 = var7.getDisplayName(var3);
         if (TextUtils.isEmpty(var8)) {
            return "";
         } else {
            try {
               int var2 = var8.offsetByCodePoints(0, 1);
               String var9 = String.valueOf(var8.substring(0, var2).toUpperCase(var3));
               String var4 = String.valueOf(var8.substring(var2));
               if (var4.length() != 0) {
                  return var9.concat(var4);
               }

               var10 = new String(var9);
            } catch (IndexOutOfBoundsException var5) {
               return var8;
            }

            return var10;
         }
      } else {
         return "";
      }
   }

   private String buildResolutionString(Format var1) {
      int var2 = var1.width;
      int var3 = var1.height;
      String var4;
      if (var2 != -1 && var3 != -1) {
         var4 = this.resources.getString(R.string.exo_track_resolution, new Object[]{var2, var3});
      } else {
         var4 = "";
      }

      return var4;
   }

   private String buildRoleString(Format var1) {
      String var3;
      if ((var1.roleFlags & 2) != 0) {
         var3 = this.resources.getString(R.string.exo_track_role_alternate);
      } else {
         var3 = "";
      }

      String var2 = var3;
      if ((var1.roleFlags & 4) != 0) {
         var2 = this.joinWithSeparator(var3, this.resources.getString(R.string.exo_track_role_supplementary));
      }

      var3 = var2;
      if ((var1.roleFlags & 8) != 0) {
         var3 = this.joinWithSeparator(var2, this.resources.getString(R.string.exo_track_role_commentary));
      }

      var2 = var3;
      if ((var1.roleFlags & 1088) != 0) {
         var2 = this.joinWithSeparator(var3, this.resources.getString(R.string.exo_track_role_closed_captions));
      }

      return var2;
   }

   private static int inferPrimaryTrackType(Format var0) {
      int var1 = MimeTypes.getTrackType(var0.sampleMimeType);
      if (var1 != -1) {
         return var1;
      } else if (MimeTypes.getVideoMediaMimeType(var0.codecs) != null) {
         return 2;
      } else if (MimeTypes.getAudioMediaMimeType(var0.codecs) != null) {
         return 1;
      } else if (var0.width != -1 || var0.height != -1) {
         return 2;
      } else {
         return var0.channelCount == -1 && var0.sampleRate == -1 ? -1 : 1;
      }
   }

   private String joinWithSeparator(String... var1) {
      int var3 = var1.length;
      String var5 = "";
      int var2 = 0;

      while (var2 < var3) {
         String var6 = var1[var2];
         String var4 = var5;
         if (var6.length() > 0) {
            if (TextUtils.isEmpty(var5)) {
               var4 = var6;
            } else {
               var4 = this.resources.getString(R.string.exo_item_list, new Object[]{var5, var6});
            }
         }

         var2++;
         var5 = var4;
      }

      return var5;
   }

   @Override
   public String getTrackName(Format var1) {
      int var2 = inferPrimaryTrackType(var1);
      String var4;
      if (var2 == 2) {
         var4 = this.joinWithSeparator(this.buildRoleString(var1), this.buildResolutionString(var1), this.buildBitrateString(var1));
      } else if (var2 == 1) {
         var4 = this.joinWithSeparator(this.buildLanguageOrLabelString(var1), this.buildAudioChannelString(var1), this.buildBitrateString(var1));
      } else {
         var4 = this.buildLanguageOrLabelString(var1);
      }

      String var3 = var4;
      if (var4.length() == 0) {
         var3 = this.resources.getString(R.string.exo_track_unknown);
      }

      return var3;
   }
}
