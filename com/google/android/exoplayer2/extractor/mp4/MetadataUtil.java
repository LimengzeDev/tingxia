package com.google.android.exoplayer2.extractor.mp4;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.extractor.GaplessInfoHolder;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.id3.ApicFrame;
import com.google.android.exoplayer2.metadata.id3.CommentFrame;
import com.google.android.exoplayer2.metadata.id3.Id3Frame;
import com.google.android.exoplayer2.metadata.id3.InternalFrame;
import com.google.android.exoplayer2.metadata.id3.TextInformationFrame;
import com.google.android.exoplayer2.metadata.mp4.MdtaMetadataEntry;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.ParsableByteArray;

final class MetadataUtil {
   private static final int PICTURE_TYPE_FRONT_COVER = 3;
   private static final int SHORT_TYPE_ALBUM = 6384738;
   private static final int SHORT_TYPE_ARTIST = 4280916;
   private static final int SHORT_TYPE_COMMENT = 6516084;
   private static final int SHORT_TYPE_COMPOSER_1 = 6516589;
   private static final int SHORT_TYPE_COMPOSER_2 = 7828084;
   private static final int SHORT_TYPE_ENCODER = 7630703;
   private static final int SHORT_TYPE_GENRE = 6776174;
   private static final int SHORT_TYPE_LYRICS = 7108978;
   private static final int SHORT_TYPE_NAME_1 = 7233901;
   private static final int SHORT_TYPE_NAME_2 = 7631467;
   private static final int SHORT_TYPE_YEAR = 6578553;
   static final String[] STANDARD_GENRES = new String[]{
      "Blues",
      "Classic Rock",
      "Country",
      "Dance",
      "Disco",
      "Funk",
      "Grunge",
      "Hip-Hop",
      "Jazz",
      "Metal",
      "New Age",
      "Oldies",
      "Other",
      "Pop",
      "R&B",
      "Rap",
      "Reggae",
      "Rock",
      "Techno",
      "Industrial",
      "Alternative",
      "Ska",
      "Death Metal",
      "Pranks",
      "Soundtrack",
      "Euro-Techno",
      "Ambient",
      "Trip-Hop",
      "Vocal",
      "Jazz+Funk",
      "Fusion",
      "Trance",
      "Classical",
      "Instrumental",
      "Acid",
      "House",
      "Game",
      "Sound Clip",
      "Gospel",
      "Noise",
      "AlternRock",
      "Bass",
      "Soul",
      "Punk",
      "Space",
      "Meditative",
      "Instrumental Pop",
      "Instrumental Rock",
      "Ethnic",
      "Gothic",
      "Darkwave",
      "Techno-Industrial",
      "Electronic",
      "Pop-Folk",
      "Eurodance",
      "Dream",
      "Southern Rock",
      "Comedy",
      "Cult",
      "Gangsta",
      "Top 40",
      "Christian Rap",
      "Pop/Funk",
      "Jungle",
      "Native American",
      "Cabaret",
      "New Wave",
      "Psychadelic",
      "Rave",
      "Showtunes",
      "Trailer",
      "Lo-Fi",
      "Tribal",
      "Acid Punk",
      "Acid Jazz",
      "Polka",
      "Retro",
      "Musical",
      "Rock & Roll",
      "Hard Rock",
      "Folk",
      "Folk-Rock",
      "National Folk",
      "Swing",
      "Fast Fusion",
      "Bebob",
      "Latin",
      "Revival",
      "Celtic",
      "Bluegrass",
      "Avantgarde",
      "Gothic Rock",
      "Progressive Rock",
      "Psychedelic Rock",
      "Symphonic Rock",
      "Slow Rock",
      "Big Band",
      "Chorus",
      "Easy Listening",
      "Acoustic",
      "Humour",
      "Speech",
      "Chanson",
      "Opera",
      "Chamber Music",
      "Sonata",
      "Symphony",
      "Booty Bass",
      "Primus",
      "Porn Groove",
      "Satire",
      "Slow Jam",
      "Club",
      "Tango",
      "Samba",
      "Folklore",
      "Ballad",
      "Power Ballad",
      "Rhythmic Soul",
      "Freestyle",
      "Duet",
      "Punk Rock",
      "Drum Solo",
      "A capella",
      "Euro-House",
      "Dance Hall",
      "Goa",
      "Drum & Bass",
      "Club-House",
      "Hardcore",
      "Terror",
      "Indie",
      "BritPop",
      "Afro-Punk",
      "Polsk Punk",
      "Beat",
      "Christian Gangsta Rap",
      "Heavy Metal",
      "Black Metal",
      "Crossover",
      "Contemporary Christian",
      "Christian Rock",
      "Merengue",
      "Salsa",
      "Thrash Metal",
      "Anime",
      "Jpop",
      "Synthpop",
      "Abstract",
      "Art Rock",
      "Baroque",
      "Bhangra",
      "Big beat",
      "Breakbeat",
      "Chillout",
      "Downtempo",
      "Dub",
      "EBM",
      "Eclectic",
      "Electro",
      "Electroclash",
      "Emo",
      "Experimental",
      "Garage",
      "Global",
      "IDM",
      "Illbient",
      "Industro-Goth",
      "Jam Band",
      "Krautrock",
      "Leftfield",
      "Lounge",
      "Math Rock",
      "New Romantic",
      "Nu-Breakz",
      "Post-Punk",
      "Post-Rock",
      "Psytrance",
      "Shoegaze",
      "Space Rock",
      "Trop Rock",
      "World Music",
      "Neoclassical",
      "Audiobook",
      "Audio theatre",
      "Neue Deutsche Welle",
      "Podcast",
      "Indie-Rock",
      "G-Funk",
      "Dubstep",
      "Garage Rock",
      "Psybient"
   };
   private static final String TAG = "MetadataUtil";
   private static final int TYPE_ALBUM_ARTIST = 1631670868;
   private static final int TYPE_COMPILATION = 1668311404;
   private static final int TYPE_COVER_ART = 1668249202;
   private static final int TYPE_DISK_NUMBER = 1684632427;
   private static final int TYPE_GAPLESS_ALBUM = 1885823344;
   private static final int TYPE_GENRE = 1735291493;
   private static final int TYPE_GROUPING = 6779504;
   private static final int TYPE_INTERNAL = 757935405;
   private static final int TYPE_RATING = 1920233063;
   private static final int TYPE_SORT_ALBUM = 1936679276;
   private static final int TYPE_SORT_ALBUM_ARTIST = 1936679265;
   private static final int TYPE_SORT_ARTIST = 1936679282;
   private static final int TYPE_SORT_COMPOSER = 1936679791;
   private static final int TYPE_SORT_TRACK_NAME = 1936682605;
   private static final int TYPE_TEMPO = 1953329263;
   private static final int TYPE_TOP_BYTE_COPYRIGHT = 169;
   private static final int TYPE_TOP_BYTE_REPLACEMENT = 253;
   private static final int TYPE_TRACK_NUMBER = 1953655662;
   private static final int TYPE_TV_SHOW = 1953919848;
   private static final int TYPE_TV_SORT_SHOW = 1936683886;

   private MetadataUtil() {
   }

   private static CommentFrame parseCommentAttribute(int var0, ParsableByteArray var1) {
      int var2 = var1.readInt();
      if (var1.readInt() == 1684108385) {
         var1.skipBytes(8);
         String var5 = var1.readNullTerminatedString(var2 - 16);
         return new CommentFrame("und", var5, var5);
      } else {
         String var3 = String.valueOf(Atom.getAtomTypeString(var0));
         String var4;
         if (var3.length() != 0) {
            var4 = "Failed to parse comment attribute: ".concat(var3);
         } else {
            var4 = new String("Failed to parse comment attribute: ");
         }

         Log.w("MetadataUtil", var4);
         return null;
      }
   }

   private static ApicFrame parseCoverArt(ParsableByteArray var0) {
      int var2 = var0.readInt();
      if (var0.readInt() == 1684108385) {
         int var1 = Atom.parseFullAtomFlags(var0.readInt());
         String var3;
         if (var1 == 13) {
            var3 = "image/jpeg";
         } else if (var1 == 14) {
            var3 = "image/png";
         } else {
            var3 = null;
         }

         if (var3 == null) {
            StringBuilder var5 = new StringBuilder(41);
            var5.append("Unrecognized cover art flags: ");
            var5.append(var1);
            Log.w("MetadataUtil", var5.toString());
            return null;
         } else {
            var0.skipBytes(4);
            var1 = var2 - 16;
            byte[] var4 = new byte[var1];
            var0.readBytes(var4, 0, var1);
            return new ApicFrame(var3, null, 3, var4);
         }
      } else {
         Log.w("MetadataUtil", "Failed to parse cover art attribute");
         return null;
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static Metadata.Entry parseIlstElement(ParsableByteArray var0) {
      int var1;
      Throwable var10000;
      label5244: {
         var1 = var0.getPosition() + var0.readInt();
         int var2 = var0.readInt();
         int var3 = var2 >> 24 & 0xFF;
         if (var3 != 169 && var3 != 253) {
            if (var2 == 1735291493) {
               TextInformationFrame var964;
               try {
                  var964 = parseStandardGenreAttribute(var0);
               } catch (Throwable var905) {
                  var10000 = var905;
                  boolean var993 = false;
                  break label5244;
               }

               var0.setPosition(var1);
               return var964;
            }

            if (var2 == 1684632427) {
               TextInformationFrame var962;
               try {
                  var962 = parseIndexAndCountAttribute(var2, "TPOS", var0);
               } catch (Throwable var906) {
                  var10000 = var906;
                  boolean var992 = false;
                  break label5244;
               }

               var0.setPosition(var1);
               return var962;
            }

            if (var2 == 1953655662) {
               TextInformationFrame var961;
               try {
                  var961 = parseIndexAndCountAttribute(var2, "TRCK", var0);
               } catch (Throwable var907) {
                  var10000 = var907;
                  boolean var991 = false;
                  break label5244;
               }

               var0.setPosition(var1);
               return var961;
            }

            if (var2 == 1953329263) {
               Id3Frame var960;
               try {
                  var960 = parseUint8Attribute(var2, "TBPM", var0, true, false);
               } catch (Throwable var908) {
                  var10000 = var908;
                  boolean var990 = false;
                  break label5244;
               }

               var0.setPosition(var1);
               return var960;
            }

            if (var2 == 1668311404) {
               Id3Frame var959;
               try {
                  var959 = parseUint8Attribute(var2, "TCMP", var0, true, true);
               } catch (Throwable var909) {
                  var10000 = var909;
                  boolean var989 = false;
                  break label5244;
               }

               var0.setPosition(var1);
               return var959;
            }

            if (var2 == 1668249202) {
               ApicFrame var958;
               try {
                  var958 = parseCoverArt(var0);
               } catch (Throwable var910) {
                  var10000 = var910;
                  boolean var988 = false;
                  break label5244;
               }

               var0.setPosition(var1);
               return var958;
            }

            if (var2 == 1631670868) {
               TextInformationFrame var957;
               try {
                  var957 = parseTextAttribute(var2, "TPE2", var0);
               } catch (Throwable var911) {
                  var10000 = var911;
                  boolean var987 = false;
                  break label5244;
               }

               var0.setPosition(var1);
               return var957;
            }

            if (var2 == 1936682605) {
               TextInformationFrame var956;
               try {
                  var956 = parseTextAttribute(var2, "TSOT", var0);
               } catch (Throwable var912) {
                  var10000 = var912;
                  boolean var986 = false;
                  break label5244;
               }

               var0.setPosition(var1);
               return var956;
            }

            if (var2 == 1936679276) {
               TextInformationFrame var955;
               try {
                  var955 = parseTextAttribute(var2, "TSO2", var0);
               } catch (Throwable var913) {
                  var10000 = var913;
                  boolean var985 = false;
                  break label5244;
               }

               var0.setPosition(var1);
               return var955;
            }

            if (var2 == 1936679282) {
               TextInformationFrame var954;
               try {
                  var954 = parseTextAttribute(var2, "TSOA", var0);
               } catch (Throwable var914) {
                  var10000 = var914;
                  boolean var984 = false;
                  break label5244;
               }

               var0.setPosition(var1);
               return var954;
            }

            if (var2 == 1936679265) {
               TextInformationFrame var953;
               try {
                  var953 = parseTextAttribute(var2, "TSOP", var0);
               } catch (Throwable var915) {
                  var10000 = var915;
                  boolean var983 = false;
                  break label5244;
               }

               var0.setPosition(var1);
               return var953;
            }

            if (var2 == 1936679791) {
               TextInformationFrame var952;
               try {
                  var952 = parseTextAttribute(var2, "TSOC", var0);
               } catch (Throwable var916) {
                  var10000 = var916;
                  boolean var982 = false;
                  break label5244;
               }

               var0.setPosition(var1);
               return var952;
            }

            if (var2 == 1920233063) {
               Id3Frame var951;
               try {
                  var951 = parseUint8Attribute(var2, "ITUNESADVISORY", var0, false, false);
               } catch (Throwable var917) {
                  var10000 = var917;
                  boolean var981 = false;
                  break label5244;
               }

               var0.setPosition(var1);
               return var951;
            }

            if (var2 == 1885823344) {
               Id3Frame var950;
               try {
                  var950 = parseUint8Attribute(var2, "ITUNESGAPLESS", var0, false, true);
               } catch (Throwable var918) {
                  var10000 = var918;
                  boolean var980 = false;
                  break label5244;
               }

               var0.setPosition(var1);
               return var950;
            }

            if (var2 == 1936683886) {
               TextInformationFrame var949;
               try {
                  var949 = parseTextAttribute(var2, "TVSHOWSORT", var0);
               } catch (Throwable var919) {
                  var10000 = var919;
                  boolean var979 = false;
                  break label5244;
               }

               var0.setPosition(var1);
               return var949;
            }

            if (var2 == 1953919848) {
               TextInformationFrame var948;
               try {
                  var948 = parseTextAttribute(var2, "TVSHOW", var0);
               } catch (Throwable var920) {
                  var10000 = var920;
                  boolean var978 = false;
                  break label5244;
               }

               var0.setPosition(var1);
               return var948;
            }

            if (var2 == 757935405) {
               Id3Frame var947;
               try {
                  var947 = parseInternalAttribute(var0, var1);
               } catch (Throwable var921) {
                  var10000 = var921;
                  boolean var977 = false;
                  break label5244;
               }

               var0.setPosition(var1);
               return var947;
            }
         } else {
            label5243: {
               var3 = 16777215 & var2;
               if (var3 == 6516084) {
                  CommentFrame var944;
                  try {
                     var944 = parseCommentAttribute(var2, var0);
                  } catch (Throwable var922) {
                     var10000 = var922;
                     boolean var973 = false;
                     break label5244;
                  }

                  var0.setPosition(var1);
                  return var944;
               }

               if (var3 != 7233901 && var3 != 7631467) {
                  if (var3 != 6516589 && var3 != 7828084) {
                     if (var3 == 6578553) {
                        TextInformationFrame var943;
                        try {
                           var943 = parseTextAttribute(var2, "TDRC", var0);
                        } catch (Throwable var923) {
                           var10000 = var923;
                           boolean var972 = false;
                           break label5244;
                        }

                        var0.setPosition(var1);
                        return var943;
                     }

                     if (var3 == 4280916) {
                        TextInformationFrame var942;
                        try {
                           var942 = parseTextAttribute(var2, "TPE1", var0);
                        } catch (Throwable var924) {
                           var10000 = var924;
                           boolean var971 = false;
                           break label5244;
                        }

                        var0.setPosition(var1);
                        return var942;
                     }

                     if (var3 == 7630703) {
                        TextInformationFrame var941;
                        try {
                           var941 = parseTextAttribute(var2, "TSSE", var0);
                        } catch (Throwable var925) {
                           var10000 = var925;
                           boolean var970 = false;
                           break label5244;
                        }

                        var0.setPosition(var1);
                        return var941;
                     }

                     if (var3 == 6384738) {
                        TextInformationFrame var940;
                        try {
                           var940 = parseTextAttribute(var2, "TALB", var0);
                        } catch (Throwable var926) {
                           var10000 = var926;
                           boolean var969 = false;
                           break label5244;
                        }

                        var0.setPosition(var1);
                        return var940;
                     }

                     if (var3 == 7108978) {
                        TextInformationFrame var939;
                        try {
                           var939 = parseTextAttribute(var2, "USLT", var0);
                        } catch (Throwable var927) {
                           var10000 = var927;
                           boolean var968 = false;
                           break label5244;
                        }

                        var0.setPosition(var1);
                        return var939;
                     }

                     if (var3 == 6776174) {
                        TextInformationFrame var938;
                        try {
                           var938 = parseTextAttribute(var2, "TCON", var0);
                        } catch (Throwable var928) {
                           var10000 = var928;
                           boolean var967 = false;
                           break label5244;
                        }

                        var0.setPosition(var1);
                        return var938;
                     }

                     if (var3 == 6779504) {
                        TextInformationFrame var937;
                        try {
                           var937 = parseTextAttribute(var2, "TIT1", var0);
                        } catch (Throwable var929) {
                           var10000 = var929;
                           boolean var966 = false;
                           break label5244;
                        }

                        var0.setPosition(var1);
                        return var937;
                     }
                     break label5243;
                  }

                  TextInformationFrame var936;
                  try {
                     var936 = parseTextAttribute(var2, "TCOM", var0);
                  } catch (Throwable var933) {
                     var10000 = var933;
                     boolean var965 = false;
                     break label5244;
                  }

                  var0.setPosition(var1);
                  return var936;
               }

               TextInformationFrame var4;
               try {
                  var4 = parseTextAttribute(var2, "TIT2", var0);
               } catch (Throwable var934) {
                  var10000 = var934;
                  boolean var10001 = false;
                  break label5244;
               }

               var0.setPosition(var1);
               return var4;
            }
         }

         String var946;
         label5167: {
            try {
               var946 = String.valueOf(Atom.getAtomTypeString(var2));
               if (var946.length() != 0) {
                  var946 = "Skipped unknown metadata entry: ".concat(var946);
                  break label5167;
               }
            } catch (Throwable var932) {
               var10000 = var932;
               boolean var974 = false;
               break label5244;
            }

            try {
               var946 = new String("Skipped unknown metadata entry: ");
            } catch (Throwable var931) {
               var10000 = var931;
               boolean var975 = false;
               break label5244;
            }
         }

         try {
            Log.d("MetadataUtil", var946);
         } catch (Throwable var930) {
            var10000 = var930;
            boolean var976 = false;
            break label5244;
         }

         var0.setPosition(var1);
         return null;
      }

      Throwable var963 = var10000;
      var0.setPosition(var1);
      throw var963;
   }

   private static TextInformationFrame parseIndexAndCountAttribute(int var0, String var1, ParsableByteArray var2) {
      int var3 = var2.readInt();
      if (var2.readInt() == 1684108385 && var3 >= 22) {
         var2.skipBytes(10);
         var3 = var2.readUnsignedShort();
         if (var3 > 0) {
            StringBuilder var4 = new StringBuilder(11);
            var4.append(var3);
            String var11 = var4.toString();
            var0 = var2.readUnsignedShort();
            String var8 = var11;
            if (var0 > 0) {
               String var12 = String.valueOf(var11);
               StringBuilder var9 = new StringBuilder(String.valueOf(var12).length() + 12);
               var9.append(var12);
               var9.append("/");
               var9.append(var0);
               var8 = var9.toString();
            }

            return new TextInformationFrame(var1, null, var8);
         }
      }

      var1 = String.valueOf(Atom.getAtomTypeString(var0));
      if (var1.length() != 0) {
         var1 = "Failed to parse index/count attribute: ".concat(var1);
      } else {
         var1 = new String("Failed to parse index/count attribute: ");
      }

      Log.w("MetadataUtil", var1);
      return null;
   }

   private static Id3Frame parseInternalAttribute(ParsableByteArray var0, int var1) {
      String var8 = null;
      String var7 = null;
      int var3 = -1;
      int var2 = -1;

      while (var0.getPosition() < var1) {
         int var5 = var0.getPosition();
         int var4 = var0.readInt();
         int var6 = var0.readInt();
         var0.skipBytes(4);
         if (var6 == 1835360622) {
            var8 = var0.readNullTerminatedString(var4 - 12);
         } else if (var6 == 1851878757) {
            var7 = var0.readNullTerminatedString(var4 - 12);
         } else {
            if (var6 == 1684108385) {
               var3 = var5;
               var2 = var4;
            }

            var0.skipBytes(var4 - 12);
         }
      }

      if (var8 != null && var7 != null && var3 != -1) {
         var0.setPosition(var3);
         var0.skipBytes(16);
         return new InternalFrame(var8, var7, var0.readNullTerminatedString(var2 - 16));
      } else {
         return null;
      }
   }

   public static MdtaMetadataEntry parseMdtaMetadataEntryFromIlst(ParsableByteArray var0, int var1, String var2) {
      while (true) {
         int var4 = var0.getPosition();
         if (var4 >= var1) {
            return null;
         }

         int var3 = var0.readInt();
         if (var0.readInt() == 1684108385) {
            var4 = var0.readInt();
            var1 = var0.readInt();
            var3 -= 16;
            byte[] var5 = new byte[var3];
            var0.readBytes(var5, 0, var3);
            return new MdtaMetadataEntry(var2, var5, var1, var4);
         }

         var0.setPosition(var4 + var3);
      }
   }

   private static TextInformationFrame parseStandardGenreAttribute(ParsableByteArray var0) {
      label16: {
         int var1 = parseUint8AttributeValue(var0);
         if (var1 > 0) {
            String[] var2 = STANDARD_GENRES;
            if (var1 <= var2.length) {
               var3 = var2[var1 - 1];
               break label16;
            }
         }

         var3 = null;
      }

      if (var3 != null) {
         return new TextInformationFrame("TCON", null, var3);
      } else {
         Log.w("MetadataUtil", "Failed to parse standard genre code");
         return null;
      }
   }

   private static TextInformationFrame parseTextAttribute(int var0, String var1, ParsableByteArray var2) {
      int var3 = var2.readInt();
      if (var2.readInt() == 1684108385) {
         var2.skipBytes(8);
         return new TextInformationFrame(var1, null, var2.readNullTerminatedString(var3 - 16));
      } else {
         var1 = String.valueOf(Atom.getAtomTypeString(var0));
         if (var1.length() != 0) {
            var1 = "Failed to parse text attribute: ".concat(var1);
         } else {
            var1 = new String("Failed to parse text attribute: ");
         }

         Log.w("MetadataUtil", var1);
         return null;
      }
   }

   private static Id3Frame parseUint8Attribute(int var0, String var1, ParsableByteArray var2, boolean var3, boolean var4) {
      int var6 = parseUint8AttributeValue(var2);
      int var5 = var6;
      if (var4) {
         var5 = Math.min(1, var6);
      }

      if (var5 >= 0) {
         Object var9;
         if (var3) {
            var9 = new TextInformationFrame(var1, null, Integer.toString(var5));
         } else {
            var9 = new CommentFrame("und", var1, Integer.toString(var5));
         }

         return (Id3Frame)var9;
      } else {
         var1 = String.valueOf(Atom.getAtomTypeString(var0));
         if (var1.length() != 0) {
            var1 = "Failed to parse uint8 attribute: ".concat(var1);
         } else {
            var1 = new String("Failed to parse uint8 attribute: ");
         }

         Log.w("MetadataUtil", var1);
         return null;
      }
   }

   private static int parseUint8AttributeValue(ParsableByteArray var0) {
      var0.skipBytes(4);
      if (var0.readInt() == 1684108385) {
         var0.skipBytes(8);
         return var0.readUnsignedByte();
      } else {
         Log.w("MetadataUtil", "Failed to parse uint8 attribute value");
         return -1;
      }
   }

   public static void setFormatGaplessInfo(int var0, GaplessInfoHolder var1, Format.Builder var2) {
      if (var0 == 1 && var1.hasGaplessInfo()) {
         var2.setEncoderDelay(var1.encoderDelay).setEncoderPadding(var1.encoderPadding);
      }
   }

   public static void setFormatMetadata(int var0, Metadata var1, Metadata var2, Format.Builder var3, Metadata... var4) {
      byte var5;
      label43: {
         var5 = 0;
         Metadata var7 = new Metadata();
         if (var0 == 1) {
            if (var1 != null) {
               break label43;
            }
         } else if (var0 == 2 && var2 != null) {
            for (int var8 = 0; var8 < var2.length(); var8++) {
               Metadata.Entry var10 = var2.get(var8);
               if (var10 instanceof MdtaMetadataEntry) {
                  MdtaMetadataEntry var11 = (MdtaMetadataEntry)var10;
                  if ("com.android.capture.fps".equals(var11.key)) {
                     var1 = new Metadata(var11);
                     break label43;
                  }
               }
            }
         }

         var1 = var7;
      }

      int var6 = var4.length;

      for (int var9 = var5; var9 < var6; var9++) {
         var1 = var1.copyWithAppendedEntriesFrom(var4[var9]);
      }

      if (var1.length() > 0) {
         var3.setMetadata(var1);
      }
   }
}
