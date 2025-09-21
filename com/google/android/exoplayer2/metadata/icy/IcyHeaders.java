package com.google.android.exoplayer2.metadata.icy;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.google.android.exoplayer2.MediaMetadata;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.Util;
import java.util.List;
import java.util.Map;

public final class IcyHeaders implements Metadata.Entry {
   public static final Creator<IcyHeaders> CREATOR = new Creator<IcyHeaders>() {
      public IcyHeaders createFromParcel(Parcel var1) {
         return new IcyHeaders(var1);
      }

      public IcyHeaders[] newArray(int var1) {
         return new IcyHeaders[var1];
      }
   };
   public static final String REQUEST_HEADER_ENABLE_METADATA_NAME = "Icy-MetaData";
   public static final String REQUEST_HEADER_ENABLE_METADATA_VALUE = "1";
   private static final String RESPONSE_HEADER_BITRATE = "icy-br";
   private static final String RESPONSE_HEADER_GENRE = "icy-genre";
   private static final String RESPONSE_HEADER_METADATA_INTERVAL = "icy-metaint";
   private static final String RESPONSE_HEADER_NAME = "icy-name";
   private static final String RESPONSE_HEADER_PUB = "icy-pub";
   private static final String RESPONSE_HEADER_URL = "icy-url";
   private static final String TAG = "IcyHeaders";
   public final int bitrate;
   public final String genre;
   public final boolean isPublic;
   public final int metadataInterval;
   public final String name;
   public final String url;

   public IcyHeaders(int var1, String var2, String var3, String var4, boolean var5, int var6) {
      boolean var7;
      if (var6 != -1 && var6 <= 0) {
         var7 = false;
      } else {
         var7 = true;
      }

      Assertions.checkArgument(var7);
      this.bitrate = var1;
      this.genre = var2;
      this.name = var3;
      this.url = var4;
      this.isPublic = var5;
      this.metadataInterval = var6;
   }

   IcyHeaders(Parcel var1) {
      this.bitrate = var1.readInt();
      this.genre = var1.readString();
      this.name = var1.readString();
      this.url = var1.readString();
      this.isPublic = Util.readBoolean(var1);
      this.metadataInterval = var1.readInt();
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public static IcyHeaders parse(Map<String, List<String>> var0) {
      int var2;
      int var3;
      boolean var6;
      int var28;
      List var8 = (List)var0.get("icy-br");
      var2 = -1;
      var6 = true;
      label134:
      if (var8 != null) {
         String var9 = (String)var8.get(0);

         label138: {
            label139: {
               try {
                  var28 = Integer.parseInt(var9);
               } catch (NumberFormatException var20) {
                  var28 = -1;
                  break label139;
               }

               var3 = var28 * 1000;
               if (var3 > 0) {
                  var28 = 1;
                  break label134;
               }

               label143: {
                  label123: {
                     try {
                        String var30 = String.valueOf(var9);
                        if (var30.length() != 0) {
                           var31 = "Invalid bitrate: ".concat(var30);
                           break label123;
                        }
                     } catch (NumberFormatException var19) {
                        boolean var10001 = false;
                        break label143;
                     }

                     try {
                        var31 = new String("Invalid bitrate: ");
                     } catch (NumberFormatException var18) {
                        boolean var40 = false;
                        break label143;
                     }
                  }

                  try {
                     Log.w("IcyHeaders", var31);
                     break label138;
                  } catch (NumberFormatException var17) {
                     boolean var41 = false;
                  }
               }

               var28 = var3;
            }

            String var32 = String.valueOf(var9);
            String var33;
            if (var32.length() != 0) {
               var33 = "Invalid bitrate header: ".concat(var32);
            } else {
               var33 = new String("Invalid bitrate header: ");
            }

            Log.w("IcyHeaders", var33);
            var3 = var28;
            var28 = 0;
            break label134;
         }

         var28 = 0;
         var3 = -1;
      } else {
         var28 = 0;
         var3 = -1;
      }

      var8 = (List)var0.get("icy-genre");
      Object var11 = null;
      String var35;
      if (var8 != null) {
         var35 = (String)var8.get(0);
         var28 = 1;
      } else {
         var35 = null;
      }

      List var36 = (List)var0.get("icy-name");
      String var37;
      if (var36 != null) {
         var37 = (String)var36.get(0);
         var28 = 1;
      } else {
         var37 = null;
      }

      List var10 = (List)var0.get("icy-url");
      String var38;
      if (var10 != null) {
         var38 = (String)var10.get(0);
         var28 = 1;
      } else {
         var38 = null;
      }

      List var12 = (List)var0.get("icy-pub");
      boolean var7;
      if (var12 != null) {
         var7 = ((String)var12.get(0)).equals("1");
         var28 = 1;
      } else {
         var7 = false;
      }

      int var4;
      boolean var5;
      List var21 = (List)var0.get("icy-metaint");
      var5 = (boolean)var28;
      var4 = var2;
      label107:
      if (var21 != null) {
         String var39 = (String)var21.get(0);

         label141: {
            label142: {
               try {
                  var4 = Integer.parseInt(var39);
               } catch (NumberFormatException var16) {
                  break label142;
               }

               if (var4 > 0) {
                  var2 = var4;
                  var28 = var6;
                  break label141;
               }

               label144: {
                  label96: {
                     try {
                        String var22 = String.valueOf(var39);
                        if (var22.length() != 0) {
                           var23 = "Invalid metadata interval: ".concat(var22);
                           break label96;
                        }
                     } catch (NumberFormatException var15) {
                        boolean var42 = false;
                        break label144;
                     }

                     try {
                        var23 = new String("Invalid metadata interval: ");
                     } catch (NumberFormatException var14) {
                        boolean var43 = false;
                        break label144;
                     }
                  }

                  try {
                     Log.w("IcyHeaders", var23);
                     break label141;
                  } catch (NumberFormatException var13) {
                     boolean var44 = false;
                  }
               }

               var2 = var4;
            }

            String var24 = String.valueOf(var39);
            String var25;
            if (var24.length() != 0) {
               var25 = "Invalid metadata interval: ".concat(var24);
            } else {
               var25 = new String("Invalid metadata interval: ");
            }

            Log.w("IcyHeaders", var25);
            var4 = var2;
            var5 = (boolean)var28;
            break label107;
         }

         var5 = (boolean)var28;
         var4 = var2;
      }

      IcyHeaders var26 = (IcyHeaders)var11;
      if (var5) {
         var26 = new IcyHeaders(var3, var35, var37, var38, var7, var4);
      }

      return var26;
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
         if (this.bitrate != var1.bitrate
            || !Util.areEqual(this.genre, var1.genre)
            || !Util.areEqual(this.name, var1.name)
            || !Util.areEqual(this.url, var1.url)
            || this.isPublic != var1.isPublic
            || this.metadataInterval != var1.metadataInterval) {
            var2 = false;
         }

         return var2;
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      int var4 = this.bitrate;
      String var5 = this.genre;
      int var3 = 0;
      int var1;
      if (var5 != null) {
         var1 = var5.hashCode();
      } else {
         var1 = 0;
      }

      var5 = this.name;
      int var2;
      if (var5 != null) {
         var2 = var5.hashCode();
      } else {
         var2 = 0;
      }

      var5 = this.url;
      if (var5 != null) {
         var3 = var5.hashCode();
      }

      return (((((527 + var4) * 31 + var1) * 31 + var2) * 31 + var3) * 31 + this.isPublic) * 31 + this.metadataInterval;
   }

   @Override
   public void populateMediaMetadata(MediaMetadata.Builder var1) {
      String var2 = this.name;
      if (var2 != null) {
         var1.setStation(var2);
      }

      var2 = this.genre;
      if (var2 != null) {
         var1.setGenre(var2);
      }
   }

   @Override
   public String toString() {
      String var4 = this.name;
      String var5 = this.genre;
      int var1 = this.bitrate;
      int var2 = this.metadataInterval;
      StringBuilder var3 = new StringBuilder(String.valueOf(var4).length() + 80 + String.valueOf(var5).length());
      var3.append("IcyHeaders: name=\"");
      var3.append(var4);
      var3.append("\", genre=\"");
      var3.append(var5);
      var3.append("\", bitrate=");
      var3.append(var1);
      var3.append(", metadataInterval=");
      var3.append(var2);
      return var3.toString();
   }

   public void writeToParcel(Parcel var1, int var2) {
      var1.writeInt(this.bitrate);
      var1.writeString(this.genre);
      var1.writeString(this.name);
      var1.writeString(this.url);
      Util.writeBoolean(var1, this.isPublic);
      var1.writeInt(this.metadataInterval);
   }
}
