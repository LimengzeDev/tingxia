package com.google.android.exoplayer2.source.rtsp;

import android.net.Uri;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.UriUtil;
import com.google.android.exoplayer2.util.Util;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableList.Builder;

final class RtspTrackTiming {
   public final long rtpTimestamp;
   public final int sequenceNumber;
   public final Uri uri;

   private RtspTrackTiming(long var1, int var3, Uri var4) {
      this.rtpTimestamp = var1;
      this.sequenceNumber = var3;
      this.uri = var4;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public static ImmutableList<RtspTrackTiming> parseTrackTiming(String var0, Uri var1) throws ParserException {
      Builder var11 = new Builder();

      for (String var12 : Util.split(var0, ",")) {
         String[] var13 = Util.split(var12, ";");
         int var7 = var13.length;
         long var8 = -9223372036854775807L;
         int var6 = 0;
         Uri var10 = null;

         int var4;
         for (var4 = -1; var6 < var7; var6++) {
            String var14 = var13[var6];

            Exception var10000;
            label124: {
               String[] var16;
               try {
                  var16 = Util.splitAtFirst(var14, "=");
               } catch (Exception var25) {
                  var10000 = var25;
                  boolean var10001 = false;
                  break label124;
               }

               String var15 = var16[0];
               String var29 = var16[1];

               int var2;
               try {
                  var2 = var15.hashCode();
               } catch (Exception var24) {
                  var10000 = var24;
                  boolean var30 = false;
                  break label124;
               }

               label103: {
                  label102: {
                     label101: {
                        label100: {
                           if (var2 != 113759) {
                              if (var2 != 116079) {
                                 if (var2 == 1524180539) {
                                    try {
                                       if (var15.equals("rtptime")) {
                                          break label102;
                                       }
                                    } catch (Exception var21) {
                                       var10000 = var21;
                                       boolean var31 = false;
                                       break label124;
                                    }
                                 }
                              } else {
                                 try {
                                    if (var15.equals("url")) {
                                       break label101;
                                    }
                                 } catch (Exception var22) {
                                    var10000 = var22;
                                    boolean var32 = false;
                                    break label124;
                                 }
                              }
                           } else {
                              try {
                                 if (var15.equals("seq")) {
                                    break label100;
                                 }
                              } catch (Exception var23) {
                                 var10000 = var23;
                                 boolean var33 = false;
                                 break label124;
                              }
                           }

                           var28 = -1;
                           break label103;
                        }

                        var28 = 1;
                        break label103;
                     }

                     var28 = 0;
                     break label103;
                  }

                  var28 = 2;
               }

               if (var28 != 0) {
                  if (var28 != 1) {
                     if (var28 == 2) {
                        try {
                           var8 = Long.parseLong(var29);
                           continue;
                        } catch (Exception var18) {
                           var10000 = var18;
                           boolean var34 = false;
                        }
                     } else {
                        try {
                           throw ParserException.createForMalformedManifest(var15, null);
                        } catch (Exception var17) {
                           var10000 = var17;
                           boolean var35 = false;
                        }
                     }
                  } else {
                     try {
                        var4 = Integer.parseInt(var29);
                        continue;
                     } catch (Exception var19) {
                        var10000 = var19;
                        boolean var36 = false;
                     }
                  }
               } else {
                  try {
                     var10 = resolveUri(var29, var1);
                     continue;
                  } catch (Exception var20) {
                     var10000 = var20;
                     boolean var37 = false;
                  }
               }
            }

            Exception var27 = var10000;
            throw ParserException.createForMalformedManifest(var14, var27);
         }

         if (var10 == null || var10.getScheme() == null || var4 == -1 && var8 == -9223372036854775807L) {
            throw ParserException.createForMalformedManifest(var12, null);
         }

         var11.add(new RtspTrackTiming(var8, var4, var10));
      }

      return var11.build();
   }

   static Uri resolveUri(String var0, Uri var1) {
      Assertions.checkArgument(((String)Assertions.checkNotNull(var1.getScheme())).equals("rtsp"));
      Uri var2 = Uri.parse(var0);
      if (var2.isAbsolute()) {
         return var2;
      } else {
         String var5 = String.valueOf(var0);
         String var6;
         if (var5.length() != 0) {
            var6 = "rtsp://".concat(var5);
         } else {
            var6 = new String("rtsp://");
         }

         var2 = Uri.parse(var6);
         String var3 = var1.toString();
         if (((String)Assertions.checkNotNull(var2.getHost())).equals(var1.getHost())) {
            return var2;
         } else {
            Uri var4;
            if (var3.endsWith("/")) {
               var4 = UriUtil.resolveToUri(var3, var0);
            } else {
               var4 = UriUtil.resolveToUri(String.valueOf(var3).concat("/"), var0);
            }

            return var4;
         }
      }
   }
}
