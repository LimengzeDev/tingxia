package com.google.android.exoplayer2.source.hls.playlist;

import android.net.Uri;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.offline.StreamKey;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

public class HlsMultivariantPlaylist extends HlsPlaylist {
   public static final HlsMultivariantPlaylist EMPTY = new HlsMultivariantPlaylist(
      "",
      Collections.emptyList(),
      Collections.emptyList(),
      Collections.emptyList(),
      Collections.emptyList(),
      Collections.emptyList(),
      Collections.emptyList(),
      null,
      Collections.emptyList(),
      false,
      Collections.emptyMap(),
      Collections.emptyList()
   );
   public static final int GROUP_INDEX_AUDIO = 1;
   public static final int GROUP_INDEX_SUBTITLE = 2;
   public static final int GROUP_INDEX_VARIANT = 0;
   public final List<HlsMultivariantPlaylist.Rendition> audios;
   public final List<HlsMultivariantPlaylist.Rendition> closedCaptions;
   public final List<Uri> mediaPlaylistUrls;
   public final Format muxedAudioFormat;
   public final List<Format> muxedCaptionFormats;
   public final List<DrmInitData> sessionKeyDrmInitData;
   public final List<HlsMultivariantPlaylist.Rendition> subtitles;
   public final Map<String, String> variableDefinitions;
   public final List<HlsMultivariantPlaylist.Variant> variants;
   public final List<HlsMultivariantPlaylist.Rendition> videos;

   public HlsMultivariantPlaylist(
      String var1,
      List<String> var2,
      List<HlsMultivariantPlaylist.Variant> var3,
      List<HlsMultivariantPlaylist.Rendition> var4,
      List<HlsMultivariantPlaylist.Rendition> var5,
      List<HlsMultivariantPlaylist.Rendition> var6,
      List<HlsMultivariantPlaylist.Rendition> var7,
      Format var8,
      List<Format> var9,
      boolean var10,
      Map<String, String> var11,
      List<DrmInitData> var12
   ) {
      super(var1, var2, var10);
      this.mediaPlaylistUrls = Collections.unmodifiableList(getMediaPlaylistUrls(var3, var4, var5, var6, var7));
      this.variants = Collections.unmodifiableList(var3);
      this.videos = Collections.unmodifiableList(var4);
      this.audios = Collections.unmodifiableList(var5);
      this.subtitles = Collections.unmodifiableList(var6);
      this.closedCaptions = Collections.unmodifiableList(var7);
      this.muxedAudioFormat = var8;
      List var13;
      if (var9 != null) {
         var13 = Collections.unmodifiableList(var9);
      } else {
         var13 = null;
      }

      this.muxedCaptionFormats = var13;
      this.variableDefinitions = Collections.unmodifiableMap(var11);
      this.sessionKeyDrmInitData = Collections.unmodifiableList(var12);
   }

   private static void addMediaPlaylistUrls(List<HlsMultivariantPlaylist.Rendition> var0, List<Uri> var1) {
      for (int var2 = 0; var2 < var0.size(); var2++) {
         Uri var3 = ((HlsMultivariantPlaylist.Rendition)var0.get(var2)).url;
         if (var3 != null && !var1.contains(var3)) {
            var1.add(var3);
         }
      }
   }

   private static <T> List<T> copyStreams(List<T> var0, int var1, List<StreamKey> var2) {
      ArrayList var6 = new ArrayList(var2.size());

      for (int var3 = 0; var3 < var0.size(); var3++) {
         Object var5 = var0.get(var3);

         for (int var4 = 0; var4 < var2.size(); var4++) {
            StreamKey var7 = (StreamKey)var2.get(var4);
            if (var7.groupIndex == var1 && var7.streamIndex == var3) {
               var6.add(var5);
               break;
            }
         }
      }

      return var6;
   }

   public static HlsMultivariantPlaylist createSingleVariantMultivariantPlaylist(String var0) {
      List var1 = Collections.singletonList(HlsMultivariantPlaylist.Variant.createMediaPlaylistVariantUrl(Uri.parse(var0)));
      return new HlsMultivariantPlaylist(
         "",
         Collections.emptyList(),
         var1,
         Collections.emptyList(),
         Collections.emptyList(),
         Collections.emptyList(),
         Collections.emptyList(),
         null,
         null,
         false,
         Collections.emptyMap(),
         Collections.emptyList()
      );
   }

   private static List<Uri> getMediaPlaylistUrls(
      List<HlsMultivariantPlaylist.Variant> var0,
      List<HlsMultivariantPlaylist.Rendition> var1,
      List<HlsMultivariantPlaylist.Rendition> var2,
      List<HlsMultivariantPlaylist.Rendition> var3,
      List<HlsMultivariantPlaylist.Rendition> var4
   ) {
      ArrayList var6 = new ArrayList();

      for (int var5 = 0; var5 < var0.size(); var5++) {
         Uri var7 = ((HlsMultivariantPlaylist.Variant)var0.get(var5)).url;
         if (!var6.contains(var7)) {
            var6.add(var7);
         }
      }

      addMediaPlaylistUrls(var1, var6);
      addMediaPlaylistUrls(var2, var6);
      addMediaPlaylistUrls(var3, var6);
      addMediaPlaylistUrls(var4, var6);
      return var6;
   }

   public HlsMultivariantPlaylist copy(List<StreamKey> var1) {
      return new HlsMultivariantPlaylist(
         this.baseUri,
         this.tags,
         copyStreams(this.variants, 0, var1),
         Collections.emptyList(),
         copyStreams(this.audios, 1, var1),
         copyStreams(this.subtitles, 2, var1),
         Collections.emptyList(),
         this.muxedAudioFormat,
         this.muxedCaptionFormats,
         this.hasIndependentSegments,
         this.variableDefinitions,
         this.sessionKeyDrmInitData
      );
   }

   public static final class Rendition {
      public final Format format;
      public final String groupId;
      public final String name;
      public final Uri url;

      public Rendition(Uri var1, Format var2, String var3, String var4) {
         this.url = var1;
         this.format = var2;
         this.groupId = var3;
         this.name = var4;
      }
   }

   public static final class Variant {
      public final String audioGroupId;
      public final String captionGroupId;
      public final Format format;
      public final String subtitleGroupId;
      public final Uri url;
      public final String videoGroupId;

      public Variant(Uri var1, Format var2, String var3, String var4, String var5, String var6) {
         this.url = var1;
         this.format = var2;
         this.videoGroupId = var3;
         this.audioGroupId = var4;
         this.subtitleGroupId = var5;
         this.captionGroupId = var6;
      }

      public static HlsMultivariantPlaylist.Variant createMediaPlaylistVariantUrl(Uri var0) {
         return new HlsMultivariantPlaylist.Variant(
            var0, new Format.Builder().setId("0").setContainerMimeType("application/x-mpegURL").build(), null, null, null, null
         );
      }

      public HlsMultivariantPlaylist.Variant copyWithFormat(Format var1) {
         return new HlsMultivariantPlaylist.Variant(this.url, var1, this.videoGroupId, this.audioGroupId, this.subtitleGroupId, this.captionGroupId);
      }
   }
}
