package com.google.android.exoplayer2.drm;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable.Creator;
import android.text.TextUtils;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;

public final class DrmInitData implements Comparator<DrmInitData.SchemeData>, Parcelable {
   public static final Creator<DrmInitData> CREATOR = new Creator<DrmInitData>() {
      public DrmInitData createFromParcel(Parcel var1) {
         return new DrmInitData(var1);
      }

      public DrmInitData[] newArray(int var1) {
         return new DrmInitData[var1];
      }
   };
   private int hashCode;
   public final int schemeDataCount;
   private final DrmInitData.SchemeData[] schemeDatas;
   public final String schemeType;

   DrmInitData(Parcel var1) {
      this.schemeType = var1.readString();
      DrmInitData.SchemeData[] var2 = (DrmInitData.SchemeData[])Util.castNonNull(
         (DrmInitData.SchemeData[])var1.createTypedArray(DrmInitData.SchemeData.CREATOR)
      );
      this.schemeDatas = var2;
      this.schemeDataCount = var2.length;
   }

   public DrmInitData(String var1, List<DrmInitData.SchemeData> var2) {
      this(var1, false, var2.toArray(new DrmInitData.SchemeData[0]));
   }

   private DrmInitData(String var1, boolean var2, DrmInitData.SchemeData... var3) {
      this.schemeType = var1;
      DrmInitData.SchemeData[] var4 = var3;
      if (var2) {
         var4 = (DrmInitData.SchemeData[])var3.clone();
      }

      this.schemeDatas = var4;
      this.schemeDataCount = var4.length;
      Arrays.sort(var4, this);
   }

   public DrmInitData(String var1, DrmInitData.SchemeData... var2) {
      this(var1, true, var2);
   }

   public DrmInitData(List<DrmInitData.SchemeData> var1) {
      this(null, false, var1.toArray(new DrmInitData.SchemeData[0]));
   }

   public DrmInitData(DrmInitData.SchemeData... var1) {
      this(null, var1);
   }

   private static boolean containsSchemeDataWithUuid(ArrayList<DrmInitData.SchemeData> var0, int var1, UUID var2) {
      for (int var3 = 0; var3 < var1; var3++) {
         if (((DrmInitData.SchemeData)var0.get(var3)).uuid.equals(var2)) {
            return true;
         }
      }

      return false;
   }

   public static DrmInitData createSessionCreationData(DrmInitData var0, DrmInitData var1) {
      ArrayList var9 = new ArrayList();
      byte var3 = 0;
      Object var8 = null;
      String var10;
      if (var0 != null) {
         String var6 = var0.schemeType;
         DrmInitData.SchemeData[] var7 = var0.schemeDatas;
         int var4 = var7.length;
         int var2 = 0;

         while (true) {
            var10 = var6;
            if (var2 >= var4) {
               break;
            }

            DrmInitData.SchemeData var11 = var7[var2];
            if (var11.hasData()) {
               var9.add(var11);
            }

            var2++;
         }
      } else {
         var10 = null;
      }

      String var18 = var10;
      if (var1 != null) {
         String var17 = var10;
         if (var10 == null) {
            var17 = var1.schemeType;
         }

         int var5 = var9.size();
         DrmInitData.SchemeData[] var12 = var1.schemeDatas;
         int var16 = var12.length;
         int var15 = var3;

         while (true) {
            var18 = var17;
            if (var15 >= var16) {
               break;
            }

            DrmInitData.SchemeData var14 = var12[var15];
            if (var14.hasData() && !containsSchemeDataWithUuid(var9, var5, var14.uuid)) {
               var9.add(var14);
            }

            var15++;
         }
      }

      if (var9.isEmpty()) {
         var0 = (DrmInitData)var8;
      } else {
         var0 = new DrmInitData(var18, var9);
      }

      return var0;
   }

   public int compare(DrmInitData.SchemeData var1, DrmInitData.SchemeData var2) {
      int var3;
      if (C.UUID_NIL.equals(var1.uuid)) {
         if (C.UUID_NIL.equals(var2.uuid)) {
            var3 = 0;
         } else {
            var3 = 1;
         }
      } else {
         var3 = var1.uuid.compareTo(var2.uuid);
      }

      return var3;
   }

   public DrmInitData copyWithSchemeType(String var1) {
      return Util.areEqual(this.schemeType, var1) ? this : new DrmInitData(var1, false, this.schemeDatas);
   }

   public int describeContents() {
      return 0;
   }

   @Override
   public boolean equals(Object var1) {
      boolean var2 = true;
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         var1 = var1;
         if (!Util.areEqual(this.schemeType, var1.schemeType) || !Arrays.equals((Object[])this.schemeDatas, (Object[])var1.schemeDatas)) {
            var2 = false;
         }

         return var2;
      } else {
         return false;
      }
   }

   public DrmInitData.SchemeData get(int var1) {
      return this.schemeDatas[var1];
   }

   @Override
   public int hashCode() {
      if (this.hashCode == 0) {
         String var2 = this.schemeType;
         int var1;
         if (var2 == null) {
            var1 = 0;
         } else {
            var1 = var2.hashCode();
         }

         this.hashCode = var1 * 31 + Arrays.hashCode((Object[])this.schemeDatas);
      }

      return this.hashCode;
   }

   public DrmInitData merge(DrmInitData var1) {
      boolean var2;
      label20: {
         String var4 = this.schemeType;
         if (var4 != null) {
            String var3 = var1.schemeType;
            if (var3 != null && !TextUtils.equals(var4, var3)) {
               var2 = false;
               break label20;
            }
         }

         var2 = true;
      }

      Assertions.checkState(var2);
      String var5 = this.schemeType;
      if (var5 == null) {
         var5 = var1.schemeType;
      }

      return new DrmInitData(var5, (DrmInitData.SchemeData[])Util.nullSafeArrayConcatenation(this.schemeDatas, var1.schemeDatas));
   }

   public void writeToParcel(Parcel var1, int var2) {
      var1.writeString(this.schemeType);
      var1.writeTypedArray(this.schemeDatas, 0);
   }

   public static final class SchemeData implements Parcelable {
      public static final Creator<DrmInitData.SchemeData> CREATOR = new Creator<DrmInitData.SchemeData>() {
         public DrmInitData.SchemeData createFromParcel(Parcel var1) {
            return new DrmInitData.SchemeData(var1);
         }

         public DrmInitData.SchemeData[] newArray(int var1) {
            return new DrmInitData.SchemeData[var1];
         }
      };
      public final byte[] data;
      private int hashCode;
      public final String licenseServerUrl;
      public final String mimeType;
      public final UUID uuid;

      SchemeData(Parcel var1) {
         this.uuid = new UUID(var1.readLong(), var1.readLong());
         this.licenseServerUrl = var1.readString();
         this.mimeType = (String)Util.castNonNull(var1.readString());
         this.data = var1.createByteArray();
      }

      public SchemeData(UUID var1, String var2, String var3, byte[] var4) {
         this.uuid = (UUID)Assertions.checkNotNull(var1);
         this.licenseServerUrl = var2;
         this.mimeType = (String)Assertions.checkNotNull(var3);
         this.data = var4;
      }

      public SchemeData(UUID var1, String var2, byte[] var3) {
         this(var1, null, var2, var3);
      }

      public boolean canReplace(DrmInitData.SchemeData var1) {
         boolean var2;
         if (this.hasData() && !var1.hasData() && this.matches(var1.uuid)) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      }

      public DrmInitData.SchemeData copyWithData(byte[] var1) {
         return new DrmInitData.SchemeData(this.uuid, this.licenseServerUrl, this.mimeType, var1);
      }

      public int describeContents() {
         return 0;
      }

      @Override
      public boolean equals(Object var1) {
         boolean var2 = var1 instanceof DrmInitData.SchemeData;
         boolean var3 = false;
         if (!var2) {
            return false;
         } else if (var1 == this) {
            return true;
         } else {
            var1 = var1;
            var2 = var3;
            if (Util.areEqual(this.licenseServerUrl, var1.licenseServerUrl)) {
               var2 = var3;
               if (Util.areEqual(this.mimeType, var1.mimeType)) {
                  var2 = var3;
                  if (Util.areEqual(this.uuid, var1.uuid)) {
                     var2 = var3;
                     if (Arrays.equals(this.data, var1.data)) {
                        var2 = true;
                     }
                  }
               }
            }

            return var2;
         }
      }

      public boolean hasData() {
         boolean var1;
         if (this.data != null) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      @Override
      public int hashCode() {
         if (this.hashCode == 0) {
            int var2 = this.uuid.hashCode();
            String var3 = this.licenseServerUrl;
            int var1;
            if (var3 == null) {
               var1 = 0;
            } else {
               var1 = var3.hashCode();
            }

            this.hashCode = ((var2 * 31 + var1) * 31 + this.mimeType.hashCode()) * 31 + Arrays.hashCode(this.data);
         }

         return this.hashCode;
      }

      public boolean matches(UUID var1) {
         boolean var2;
         if (!C.UUID_NIL.equals(this.uuid) && !var1.equals(this.uuid)) {
            var2 = false;
         } else {
            var2 = true;
         }

         return var2;
      }

      public void writeToParcel(Parcel var1, int var2) {
         var1.writeLong(this.uuid.getMostSignificantBits());
         var1.writeLong(this.uuid.getLeastSignificantBits());
         var1.writeString(this.licenseServerUrl);
         var1.writeString(this.mimeType);
         var1.writeByteArray(this.data);
      }
   }
}
