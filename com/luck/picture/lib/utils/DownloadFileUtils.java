package com.luck.picture.lib.utils;

import android.content.ContentValues;
import android.content.Context;
import android.net.Uri;
import android.os.Environment;
import android.provider.MediaStore.Audio.Media;
import android.text.TextUtils;
import com.luck.picture.lib.basic.PictureContentResolver;
import com.luck.picture.lib.config.PictureMimeType;
import com.luck.picture.lib.interfaces.OnCallbackListener;
import com.luck.picture.lib.thread.PictureThreadUtils;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.net.URL;

public class DownloadFileUtils {
   public static void saveLocalFile(Context var0, String var1, String var2, OnCallbackListener<String> var3) {
      PictureThreadUtils.executeByIo(
         new PictureThreadUtils.SimpleTask<String>(var2, var0, var1, var3) {
            final Context val$context;
            final OnCallbackListener val$listener;
            final String val$mimeType;
            final String val$path;

            {
               this.val$mimeType = var1;
               this.val$context = var2;
               this.val$path = var3;
               this.val$listener = var4;
            }

            // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
            public String doInBackground() {
               Exception var10000;
               label286: {
                  boolean var1;
                  ContentValues var3;
                  String var4;
                  try {
                     var3 = new ContentValues();
                     var4 = ValueOf.toString(System.currentTimeMillis());
                     var1 = PictureMimeType.isHasAudio(this.val$mimeType);
                  } catch (Exception var32) {
                     var10000 = var32;
                     boolean var10001 = false;
                     break label286;
                  }

                  Uri var35;
                  if (var1) {
                     label199: {
                        label274: {
                           try {
                              var3.put("_display_name", DateUtils.getCreateFileName("AUD_"));
                              if (TextUtils.isEmpty(this.val$mimeType) || this.val$mimeType.startsWith("video") || this.val$mimeType.startsWith("image")) {
                                 break label274;
                              }
                           } catch (Exception var24) {
                              var10000 = var24;
                              boolean var46 = false;
                              break label286;
                           }

                           try {
                              var2 = this.val$mimeType;
                              break label199;
                           } catch (Exception var21) {
                              var10000 = var21;
                              boolean var47 = false;
                              break label286;
                           }
                        }

                        var2 = "audio/mpeg";
                     }

                     label288: {
                        try {
                           var3.put("mime_type", var2);
                           if (SdkVersionUtils.isQ()) {
                              var3.put("datetaken", var4);
                              var3.put("relative_path", Environment.DIRECTORY_MUSIC);
                              break label288;
                           }
                        } catch (Exception var23) {
                           var10000 = var23;
                           boolean var48 = false;
                           break label286;
                        }

                        label179: {
                           try {
                              if (TextUtils.equals(Environment.getExternalStorageState(), "mounted")) {
                                 var34 = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_MUSIC);
                                 break label179;
                              }
                           } catch (Exception var22) {
                              var10000 = var22;
                              boolean var49 = false;
                              break label286;
                           }

                           try {
                              var34 = this.val$context.getExternalFilesDir(Environment.DIRECTORY_MUSIC);
                           } catch (Exception var20) {
                              var10000 = var20;
                              boolean var50 = false;
                              break label286;
                           }
                        }

                        try {
                           StringBuilder var43 = new StringBuilder();
                           var43.append(var34.getAbsolutePath());
                           var43.append(File.separator);
                           var43.append(DateUtils.getCreateFileName("AUD_"));
                           var43.append(".amr");
                           var3.put("_data", var43.toString());
                        } catch (Exception var19) {
                           var10000 = var19;
                           boolean var51 = false;
                           break label286;
                        }
                     }

                     try {
                        var35 = this.val$context.getContentResolver().insert(Media.EXTERNAL_CONTENT_URI, var3);
                     } catch (Exception var18) {
                        var10000 = var18;
                        boolean var52 = false;
                        break label286;
                     }
                  } else {
                     try {
                        var1 = PictureMimeType.isHasVideo(this.val$mimeType);
                     } catch (Exception var17) {
                        var10000 = var17;
                        boolean var53 = false;
                        break label286;
                     }

                     if (var1) {
                        label228: {
                           label278: {
                              try {
                                 var3.put("_display_name", DateUtils.getCreateFileName("VID_"));
                                 if (TextUtils.isEmpty(this.val$mimeType) || this.val$mimeType.startsWith("audio") || this.val$mimeType.startsWith("image")) {
                                    break label278;
                                 }
                              } catch (Exception var27) {
                                 var10000 = var27;
                                 boolean var54 = false;
                                 break label286;
                              }

                              try {
                                 var36 = this.val$mimeType;
                                 break label228;
                              } catch (Exception var16) {
                                 var10000 = var16;
                                 boolean var55 = false;
                                 break label286;
                              }
                           }

                           var36 = "video/mp4";
                        }

                        label290: {
                           try {
                              var3.put("mime_type", var36);
                              if (SdkVersionUtils.isQ()) {
                                 var3.put("datetaken", var4);
                                 var3.put("relative_path", Environment.DIRECTORY_MOVIES);
                                 break label290;
                              }
                           } catch (Exception var26) {
                              var10000 = var26;
                              boolean var56 = false;
                              break label286;
                           }

                           label208: {
                              try {
                                 if (TextUtils.equals(Environment.getExternalStorageState(), "mounted")) {
                                    var37 = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_MOVIES);
                                    break label208;
                                 }
                              } catch (Exception var25) {
                                 var10000 = var25;
                                 boolean var57 = false;
                                 break label286;
                              }

                              try {
                                 var37 = this.val$context.getExternalFilesDir(Environment.DIRECTORY_MOVIES);
                              } catch (Exception var15) {
                                 var10000 = var15;
                                 boolean var58 = false;
                                 break label286;
                              }
                           }

                           try {
                              StringBuilder var44 = new StringBuilder();
                              var44.append(var37.getAbsolutePath());
                              var44.append(File.separator);
                              var44.append(DateUtils.getCreateFileName("VID_"));
                              var44.append(".mp4");
                              var3.put("_data", var44.toString());
                           } catch (Exception var14) {
                              var10000 = var14;
                              boolean var59 = false;
                              break label286;
                           }
                        }

                        try {
                           var35 = this.val$context.getContentResolver().insert(android.provider.MediaStore.Video.Media.EXTERNAL_CONTENT_URI, var3);
                        } catch (Exception var13) {
                           var10000 = var13;
                           boolean var60 = false;
                           break label286;
                        }
                     } else {
                        label261: {
                           label282: {
                              try {
                                 var3.put("_display_name", DateUtils.getCreateFileName("IMG_"));
                                 if (TextUtils.isEmpty(this.val$mimeType) || this.val$mimeType.startsWith("audio") || this.val$mimeType.startsWith("video")) {
                                    break label282;
                                 }
                              } catch (Exception var31) {
                                 var10000 = var31;
                                 boolean var61 = false;
                                 break label286;
                              }

                              try {
                                 var38 = this.val$mimeType;
                                 break label261;
                              } catch (Exception var12) {
                                 var10000 = var12;
                                 boolean var62 = false;
                                 break label286;
                              }
                           }

                           var38 = "image/jpeg";
                        }

                        label292: {
                           try {
                              var3.put("mime_type", var38);
                              if (SdkVersionUtils.isQ()) {
                                 var3.put("datetaken", var4);
                                 var3.put("relative_path", "DCIM/Camera");
                                 break label292;
                              }
                           } catch (Exception var30) {
                              var10000 = var30;
                              boolean var63 = false;
                              break label286;
                           }

                           try {
                              if (!PictureMimeType.isHasGif(this.val$mimeType) && !PictureMimeType.isUrlHasGif(this.val$path)) {
                                 break label292;
                              }
                           } catch (Exception var28) {
                              var10000 = var28;
                              boolean var64 = false;
                              break label286;
                           }

                           label240: {
                              try {
                                 if (TextUtils.equals(Environment.getExternalStorageState(), "mounted")) {
                                    var39 = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES);
                                    break label240;
                                 }
                              } catch (Exception var29) {
                                 var10000 = var29;
                                 boolean var65 = false;
                                 break label286;
                              }

                              try {
                                 var39 = this.val$context.getExternalFilesDir(Environment.DIRECTORY_PICTURES);
                              } catch (Exception var11) {
                                 var10000 = var11;
                                 boolean var66 = false;
                                 break label286;
                              }
                           }

                           try {
                              StringBuilder var45 = new StringBuilder();
                              var45.append(var39.getAbsolutePath());
                              var45.append(File.separator);
                              var45.append(DateUtils.getCreateFileName("IMG_"));
                              var45.append(".gif");
                              var3.put("_data", var45.toString());
                           } catch (Exception var10) {
                              var10000 = var10;
                              boolean var67 = false;
                              break label286;
                           }
                        }

                        try {
                           var35 = this.val$context.getContentResolver().insert(android.provider.MediaStore.Images.Media.EXTERNAL_CONTENT_URI, var3);
                        } catch (Exception var9) {
                           var10000 = var9;
                           boolean var68 = false;
                           break label286;
                        }
                     }
                  }

                  if (var35 == null) {
                     return null;
                  }

                  label293: {
                     try {
                        if (PictureMimeType.isHasHttp(this.val$path)) {
                           URL var42 = new URL(this.val$path);
                           var41 = var42.openStream();
                           break label293;
                        }
                     } catch (Exception var8) {
                        var10000 = var8;
                        boolean var69 = false;
                        break label286;
                     }

                     try {
                        if (PictureMimeType.isContent(this.val$path)) {
                           var41 = PictureContentResolver.getContentResolverOpenInputStream(this.val$context, Uri.parse(this.val$path));
                           break label293;
                        }
                     } catch (Exception var7) {
                        var10000 = var7;
                        boolean var70 = false;
                        break label286;
                     }

                     try {
                        var41 = new FileInputStream(this.val$path);
                     } catch (Exception var6) {
                        var10000 = var6;
                        boolean var71 = false;
                        break label286;
                     }
                  }

                  try {
                     if (PictureFileUtils.writeFileFromIS(
                        (InputStream)var41, PictureContentResolver.getContentResolverOpenOutputStream(this.val$context, var35)
                     )) {
                        return PictureFileUtils.getPath(this.val$context, var35);
                     }

                     return null;
                  } catch (Exception var5) {
                     var10000 = var5;
                     boolean var72 = false;
                  }
               }

               Exception var40 = var10000;
               var40.printStackTrace();
               return null;
            }

            public void onSuccess(String var1) {
               PictureThreadUtils.cancel(this);
               OnCallbackListener var2 = this.val$listener;
               if (var2 != null) {
                  var2.onCall(var1);
               }
            }
         }
      );
   }
}
