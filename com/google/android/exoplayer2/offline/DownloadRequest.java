package com.google.android.exoplayer2.offline;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable.Creator;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import com.google.common.collect.ImmutableList;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public final class DownloadRequest implements Parcelable {
   public static final Creator<DownloadRequest> CREATOR = new Creator<DownloadRequest>() {
      public DownloadRequest createFromParcel(Parcel var1) {
         return new DownloadRequest(var1);
      }

      public DownloadRequest[] newArray(int var1) {
         return new DownloadRequest[var1];
      }
   };
   public final String customCacheKey;
   public final byte[] data;
   public final String id;
   public final byte[] keySetId;
   public final String mimeType;
   public final List<StreamKey> streamKeys;
   public final Uri uri;

   DownloadRequest(Parcel var1) {
      this.id = (String)Util.castNonNull(var1.readString());
      this.uri = Uri.parse((String)Util.castNonNull(var1.readString()));
      this.mimeType = var1.readString();
      int var3 = var1.readInt();
      ArrayList var4 = new ArrayList(var3);

      for (int var2 = 0; var2 < var3; var2++) {
         var4.add((StreamKey)var1.readParcelable(StreamKey.class.getClassLoader()));
      }

      this.streamKeys = Collections.unmodifiableList(var4);
      this.keySetId = var1.createByteArray();
      this.customCacheKey = var1.readString();
      this.data = (byte[])Util.castNonNull(var1.createByteArray());
   }

   private DownloadRequest(String var1, Uri var2, String var3, List<StreamKey> var4, byte[] var5, String var6, byte[] var7) {
      int var8 = Util.inferContentTypeForUriAndMimeType(var2, var3);
      boolean var9 = true;
      if (var8 == 0 || var8 == 2 || var8 == 1) {
         if (var6 != null) {
            var9 = false;
         }

         StringBuilder var10 = new StringBuilder(49);
         var10.append("customCacheKey must be null for type: ");
         var10.append(var8);
         Assertions.checkArgument(var9, var10.toString());
      }

      this.id = var1;
      this.uri = var2;
      this.mimeType = var3;
      ArrayList var11 = new ArrayList(var4);
      Collections.sort(var11);
      this.streamKeys = Collections.unmodifiableList(var11);
      byte[] var12;
      if (var5 != null) {
         var12 = Arrays.copyOf(var5, var5.length);
      } else {
         var12 = null;
      }

      this.keySetId = var12;
      this.customCacheKey = var6;
      byte[] var13;
      if (var7 != null) {
         var13 = Arrays.copyOf(var7, var7.length);
      } else {
         var13 = Util.EMPTY_BYTE_ARRAY;
      }

      this.data = var13;
   }

   public DownloadRequest copyWithId(String var1) {
      return new DownloadRequest(var1, this.uri, this.mimeType, this.streamKeys, this.keySetId, this.customCacheKey, this.data);
   }

   public DownloadRequest copyWithKeySetId(byte[] var1) {
      return new DownloadRequest(this.id, this.uri, this.mimeType, this.streamKeys, var1, this.customCacheKey, this.data);
   }

   public DownloadRequest copyWithMergedRequest(DownloadRequest var1) {
      Assertions.checkArgument(this.id.equals(var1.id));
      Object var3;
      if (!this.streamKeys.isEmpty() && !var1.streamKeys.isEmpty()) {
         ArrayList var4 = new ArrayList<>(this.streamKeys);
         int var2 = 0;

         while (true) {
            var3 = var4;
            if (var2 >= var1.streamKeys.size()) {
               break;
            }

            var3 = var1.streamKeys.get(var2);
            if (!var4.contains(var3)) {
               var4.add(var3);
            }

            var2++;
         }
      } else {
         var3 = Collections.emptyList();
      }

      return new DownloadRequest(this.id, var1.uri, var1.mimeType, (List<StreamKey>)var3, var1.keySetId, var1.customCacheKey, var1.data);
   }

   public int describeContents() {
      return 0;
   }

   @Override
   public boolean equals(Object var1) {
      boolean var2 = var1 instanceof DownloadRequest;
      boolean var3 = false;
      if (!var2) {
         return false;
      } else {
         var1 = var1;
         var2 = var3;
         if (this.id.equals(var1.id)) {
            var2 = var3;
            if (this.uri.equals(var1.uri)) {
               var2 = var3;
               if (Util.areEqual(this.mimeType, var1.mimeType)) {
                  var2 = var3;
                  if (this.streamKeys.equals(var1.streamKeys)) {
                     var2 = var3;
                     if (Arrays.equals(this.keySetId, var1.keySetId)) {
                        var2 = var3;
                        if (Util.areEqual(this.customCacheKey, var1.customCacheKey)) {
                           var2 = var3;
                           if (Arrays.equals(this.data, var1.data)) {
                              var2 = true;
                           }
                        }
                     }
                  }
               }
            }
         }

         return var2;
      }
   }

   @Override
   public final int hashCode() {
      int var3 = this.id.hashCode();
      int var4 = this.uri.hashCode();
      String var7 = this.mimeType;
      int var2 = 0;
      int var1;
      if (var7 != null) {
         var1 = var7.hashCode();
      } else {
         var1 = 0;
      }

      int var6 = this.streamKeys.hashCode();
      int var5 = Arrays.hashCode(this.keySetId);
      var7 = this.customCacheKey;
      if (var7 != null) {
         var2 = var7.hashCode();
      }

      return (((((var3 * 31 * 31 + var4) * 31 + var1) * 31 + var6) * 31 + var5) * 31 + var2) * 31 + Arrays.hashCode(this.data);
   }

   public MediaItem toMediaItem() {
      return new MediaItem.Builder()
         .setMediaId(this.id)
         .setUri(this.uri)
         .setCustomCacheKey(this.customCacheKey)
         .setMimeType(this.mimeType)
         .setStreamKeys(this.streamKeys)
         .build();
   }

   @Override
   public String toString() {
      String var1 = this.mimeType;
      String var3 = this.id;
      StringBuilder var2 = new StringBuilder(String.valueOf(var1).length() + 1 + String.valueOf(var3).length());
      var2.append(var1);
      var2.append(":");
      var2.append(var3);
      return var2.toString();
   }

   public void writeToParcel(Parcel var1, int var2) {
      var1.writeString(this.id);
      var1.writeString(this.uri.toString());
      var1.writeString(this.mimeType);
      var1.writeInt(this.streamKeys.size());

      for (int var3 = 0; var3 < this.streamKeys.size(); var3++) {
         var1.writeParcelable(this.streamKeys.get(var3), 0);
      }

      var1.writeByteArray(this.keySetId);
      var1.writeString(this.customCacheKey);
      var1.writeByteArray(this.data);
   }

   public static class Builder {
      private String customCacheKey;
      private byte[] data;
      private final String id;
      private byte[] keySetId;
      private String mimeType;
      private List<StreamKey> streamKeys;
      private final Uri uri;

      public Builder(String var1, Uri var2) {
         this.id = var1;
         this.uri = var2;
      }

      public DownloadRequest build() {
         String var2 = this.id;
         Uri var3 = this.uri;
         String var4 = this.mimeType;
         Object var1 = this.streamKeys;
         if (var1 == null) {
            var1 = ImmutableList.of();
         }

         return new DownloadRequest(var2, var3, var4, (List)var1, this.keySetId, this.customCacheKey, this.data);
      }

      public DownloadRequest.Builder setCustomCacheKey(String var1) {
         this.customCacheKey = var1;
         return this;
      }

      public DownloadRequest.Builder setData(byte[] var1) {
         this.data = var1;
         return this;
      }

      public DownloadRequest.Builder setKeySetId(byte[] var1) {
         this.keySetId = var1;
         return this;
      }

      public DownloadRequest.Builder setMimeType(String var1) {
         this.mimeType = var1;
         return this;
      }

      public DownloadRequest.Builder setStreamKeys(List<StreamKey> var1) {
         this.streamKeys = var1;
         return this;
      }
   }

   public static class UnsupportedRequestException extends IOException {
   }
}
