package com.google.android.exoplayer2.util;

import android.app.Activity;
import android.app.UiModeManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager.NameNotFoundException;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.database.DatabaseUtils;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Point;
import android.hardware.display.DisplayManager;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcel;
import android.os.Build.VERSION;
import android.os.Handler.Callback;
import android.security.NetworkSecurityPolicy;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.Base64;
import android.util.SparseLongArray;
import android.view.Display;
import android.view.WindowManager;
import android.view.Display.Mode;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.MediaItem.SubtitleConfiguration;
import com.google.android.exoplayer2.Player.Commands;
import com.google.android.exoplayer2.Player.Commands.Builder;
import com.google.common.base.Ascii;
import com.google.common.base.Charsets;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Collections;
import java.util.Formatter;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.MissingResourceException;
import java.util.NoSuchElementException;
import java.util.TimeZone;
import java.util.UUID;
import java.util.Locale.Category;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.GZIPOutputStream;
import java.util.zip.Inflater;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;

public final class Util {
   private static final int[] CRC32_BYTES_MSBF = new int[]{
      0,
      79764919,
      159529838,
      222504665,
      319059676,
      398814059,
      445009330,
      507990021,
      638119352,
      583659535,
      797628118,
      726387553,
      890018660,
      835552979,
      1015980042,
      944750013,
      1276238704,
      1221641927,
      1167319070,
      1095957929,
      1595256236,
      1540665371,
      1452775106,
      1381403509,
      1780037320,
      1859660671,
      1671105958,
      1733955601,
      2031960084,
      2111593891,
      1889500026,
      1952343757,
      -1742489888,
      -1662866601,
      -1851683442,
      -1788833735,
      -1960329156,
      -1880695413,
      -2103051438,
      -2040207643,
      -1104454824,
      -1159051537,
      -1213636554,
      -1284997759,
      -1389417084,
      -1444007885,
      -1532160278,
      -1603531939,
      -734892656,
      -789352409,
      -575645954,
      -646886583,
      -952755380,
      -1007220997,
      -827056094,
      -898286187,
      -231047128,
      -151282273,
      -71779514,
      -8804623,
      -515967244,
      -436212925,
      -390279782,
      -327299027,
      881225847,
      809987520,
      1023691545,
      969234094,
      662832811,
      591600412,
      771767749,
      717299826,
      311336399,
      374308984,
      453813921,
      533576470,
      25881363,
      88864420,
      134795389,
      214552010,
      2023205639,
      2086057648,
      1897238633,
      1976864222,
      1804852699,
      1867694188,
      1645340341,
      1724971778,
      1587496639,
      1516133128,
      1461550545,
      1406951526,
      1302016099,
      1230646740,
      1142491917,
      1087903418,
      -1398421865,
      -1469785312,
      -1524105735,
      -1578704818,
      -1079922613,
      -1151291908,
      -1239184603,
      -1293773166,
      -1968362705,
      -1905510760,
      -2094067647,
      -2014441994,
      -1716953613,
      -1654112188,
      -1876203875,
      -1796572374,
      -525066777,
      -462094256,
      -382327159,
      -302564546,
      -206542021,
      -143559028,
      -97365931,
      -17609246,
      -960696225,
      -1031934488,
      -817968335,
      -872425850,
      -709327229,
      -780559564,
      -600130067,
      -654598054,
      1762451694,
      1842216281,
      1619975040,
      1682949687,
      2047383090,
      2127137669,
      1938468188,
      2001449195,
      1325665622,
      1271206113,
      1183200824,
      1111960463,
      1543535498,
      1489069629,
      1434599652,
      1363369299,
      622672798,
      568075817,
      748617968,
      677256519,
      907627842,
      853037301,
      1067152940,
      995781531,
      51762726,
      131386257,
      177728840,
      240578815,
      269590778,
      349224269,
      429104020,
      491947555,
      -248556018,
      -168932423,
      -122852000,
      -60002089,
      -500490030,
      -420856475,
      -341238852,
      -278395381,
      -685261898,
      -739858943,
      -559578920,
      -630940305,
      -1004286614,
      -1058877219,
      -845023740,
      -916395085,
      -1119974018,
      -1174433591,
      -1262701040,
      -1333941337,
      -1371866206,
      -1426332139,
      -1481064244,
      -1552294533,
      -1690935098,
      -1611170447,
      -1833673816,
      -1770699233,
      -2009983462,
      -1930228819,
      -2119160460,
      -2056179517,
      1569362073,
      1498123566,
      1409854455,
      1355396672,
      1317987909,
      1246755826,
      1192025387,
      1137557660,
      2072149281,
      2135122070,
      1912620623,
      1992383480,
      1753615357,
      1816598090,
      1627664531,
      1707420964,
      295390185,
      358241886,
      404320391,
      483945776,
      43990325,
      106832002,
      186451547,
      266083308,
      932423249,
      861060070,
      1041341759,
      986742920,
      613929101,
      542559546,
      756411363,
      701822548,
      -978770311,
      -1050133554,
      -869589737,
      -924188512,
      -693284699,
      -764654318,
      -550540341,
      -605129092,
      -475935807,
      -413084042,
      -366743377,
      -287118056,
      -257573603,
      -194731862,
      -114850189,
      -35218492,
      -1984365303,
      -1921392450,
      -2143631769,
      -2063868976,
      -1698919467,
      -1635936670,
      -1824608069,
      -1744851700,
      -1347415887,
      -1418654458,
      -1506661409,
      -1561119128,
      -1129027987,
      -1200260134,
      -1254728445,
      -1309196108
   };
   private static final int[] CRC8_BYTES_MSBF = new int[]{
      0,
      7,
      14,
      9,
      28,
      27,
      18,
      21,
      56,
      63,
      54,
      49,
      36,
      35,
      42,
      45,
      112,
      119,
      126,
      121,
      108,
      107,
      98,
      101,
      72,
      79,
      70,
      65,
      84,
      83,
      90,
      93,
      224,
      231,
      238,
      233,
      252,
      251,
      242,
      245,
      216,
      223,
      214,
      209,
      196,
      195,
      202,
      205,
      144,
      151,
      158,
      153,
      140,
      139,
      130,
      133,
      168,
      175,
      166,
      161,
      180,
      179,
      186,
      189,
      199,
      192,
      201,
      206,
      219,
      220,
      213,
      210,
      255,
      248,
      241,
      246,
      227,
      228,
      237,
      234,
      183,
      176,
      185,
      190,
      171,
      172,
      165,
      162,
      143,
      136,
      129,
      134,
      147,
      148,
      157,
      154,
      39,
      32,
      41,
      46,
      59,
      60,
      53,
      50,
      31,
      24,
      17,
      22,
      3,
      4,
      13,
      10,
      87,
      80,
      89,
      94,
      75,
      76,
      69,
      66,
      111,
      104,
      97,
      102,
      115,
      116,
      125,
      122,
      137,
      142,
      135,
      128,
      149,
      146,
      155,
      156,
      177,
      182,
      191,
      184,
      173,
      170,
      163,
      164,
      249,
      254,
      247,
      240,
      229,
      226,
      235,
      236,
      193,
      198,
      207,
      200,
      221,
      218,
      211,
      212,
      105,
      110,
      103,
      96,
      117,
      114,
      123,
      124,
      81,
      86,
      95,
      88,
      77,
      74,
      67,
      68,
      25,
      30,
      23,
      16,
      5,
      2,
      11,
      12,
      33,
      38,
      47,
      40,
      61,
      58,
      51,
      52,
      78,
      73,
      64,
      71,
      82,
      85,
      92,
      91,
      118,
      113,
      120,
      127,
      106,
      109,
      100,
      99,
      62,
      57,
      48,
      55,
      34,
      37,
      44,
      43,
      6,
      1,
      8,
      15,
      26,
      29,
      20,
      19,
      174,
      169,
      160,
      167,
      178,
      181,
      188,
      187,
      150,
      145,
      152,
      159,
      138,
      141,
      132,
      131,
      222,
      217,
      208,
      215,
      194,
      197,
      204,
      203,
      230,
      225,
      232,
      239,
      250,
      253,
      244,
      243
   };
   public static final String DEVICE;
   public static final String DEVICE_DEBUG_INFO;
   public static final byte[] EMPTY_BYTE_ARRAY = new byte[0];
   private static final Pattern ESCAPED_CHARACTER_PATTERN = Pattern.compile("%([A-Fa-f0-9]{2})");
   private static final String ISM_DASH_FORMAT_EXTENSION = "format=mpd-time-csf";
   private static final String ISM_HLS_FORMAT_EXTENSION = "format=m3u8-aapl";
   private static final Pattern ISM_URL_PATTERN = Pattern.compile(".*\\.isml?(?:/(manifest(.*))?)?");
   public static final String MANUFACTURER;
   public static final String MODEL;
   public static final int SDK_INT;
   private static final String TAG = "Util";
   private static final Pattern XS_DATE_TIME_PATTERN = Pattern.compile(
      "(\\d\\d\\d\\d)\\-(\\d\\d)\\-(\\d\\d)[Tt](\\d\\d):(\\d\\d):(\\d\\d)([\\.,](\\d+))?([Zz]|((\\+|\\-)(\\d?\\d):?(\\d\\d)))?"
   );
   private static final Pattern XS_DURATION_PATTERN = Pattern.compile("^(-)?P(([0-9]*)Y)?(([0-9]*)M)?(([0-9]*)D)?(T(([0-9]*)H)?(([0-9]*)M)?(([0-9.]*)S)?)?$");
   private static final String[] additionalIsoLanguageReplacements = new String[]{
      "alb",
      "sq",
      "arm",
      "hy",
      "baq",
      "eu",
      "bur",
      "my",
      "tib",
      "bo",
      "chi",
      "zh",
      "cze",
      "cs",
      "dut",
      "nl",
      "ger",
      "de",
      "gre",
      "el",
      "fre",
      "fr",
      "geo",
      "ka",
      "ice",
      "is",
      "mac",
      "mk",
      "mao",
      "mi",
      "may",
      "ms",
      "per",
      "fa",
      "rum",
      "ro",
      "scc",
      "hbs-srp",
      "slo",
      "sk",
      "wel",
      "cy",
      "id",
      "ms-ind",
      "iw",
      "he",
      "heb",
      "he",
      "ji",
      "yi",
      "in",
      "ms-ind",
      "ind",
      "ms-ind",
      "nb",
      "no-nob",
      "nob",
      "no-nob",
      "nn",
      "no-nno",
      "nno",
      "no-nno",
      "tw",
      "ak-twi",
      "twi",
      "ak-twi",
      "bs",
      "hbs-bos",
      "bos",
      "hbs-bos",
      "hr",
      "hbs-hrv",
      "hrv",
      "hbs-hrv",
      "sr",
      "hbs-srp",
      "srp",
      "hbs-srp",
      "cmn",
      "zh-cmn",
      "hak",
      "zh-hak",
      "nan",
      "zh-nan",
      "hsn",
      "zh-hsn"
   };
   private static final String[] isoLegacyTagReplacements = new String[]{
      "i-lux",
      "lb",
      "i-hak",
      "zh-hak",
      "i-navajo",
      "nv",
      "no-bok",
      "no-nob",
      "no-nyn",
      "no-nno",
      "zh-guoyu",
      "zh-cmn",
      "zh-hakka",
      "zh-hak",
      "zh-min-nan",
      "zh-nan",
      "zh-xiang",
      "zh-hsn"
   };
   private static HashMap<String, String> languageTagReplacementMap;

   static {
      int var0 = VERSION.SDK_INT;
      SDK_INT = var0;
      String var4 = Build.DEVICE;
      DEVICE = var4;
      String var1 = Build.MANUFACTURER;
      MANUFACTURER = var1;
      String var2 = Build.MODEL;
      MODEL = var2;
      StringBuilder var3 = new StringBuilder(String.valueOf(var4).length() + 17 + String.valueOf(var2).length() + String.valueOf(var1).length());
      var3.append(var4);
      var3.append(", ");
      var3.append(var2);
      var3.append(", ");
      var3.append(var1);
      var3.append(", ");
      var3.append(var0);
      DEVICE_DEBUG_INFO = var3.toString();
   }

   private Util() {
   }

   public static long addWithOverflowDefault(long var0, long var2, long var4) {
      long var6 = var0 + var2;
      return ((var0 ^ var6) & (var2 ^ var6)) < 0L ? var4 : var6;
   }

   public static boolean areEqual(Object var0, Object var1) {
      boolean var2;
      if (var0 == null) {
         if (var1 == null) {
            var2 = true;
         } else {
            var2 = false;
         }
      } else {
         var2 = var0.equals(var1);
      }

      return var2;
   }

   public static <T extends Comparable<? super T>> int binarySearchCeil(List<? extends Comparable<? super T>> var0, T var1, boolean var2, boolean var3) {
      int var4 = Collections.binarySearch(var0, var1);
      if (var4 < 0) {
         var4 = ~var4;
      } else {
         int var5 = var0.size();

         do {
            var4++;
         } while (var4 < var5 && ((Comparable)var0.get(var4)).compareTo(var1) == 0);

         if (var2) {
            var4--;
         }
      }

      int var6 = var4;
      if (var3) {
         var6 = Math.min(var0.size() - 1, var4);
      }

      return var6;
   }

   public static int binarySearchCeil(int[] var0, int var1, boolean var2, boolean var3) {
      int var5 = Arrays.binarySearch(var0, var1);
      int var4 = var5;
      if (var5 < 0) {
         var1 = ~var5;
      } else {
         do {
            var4++;
         } while (var4 < var0.length && var0[var4] == var1);

         if (var2) {
            var1 = var4 - 1;
         } else {
            var1 = var4;
         }
      }

      var4 = var1;
      if (var3) {
         var4 = Math.min(var0.length - 1, var1);
      }

      return var4;
   }

   public static int binarySearchCeil(long[] var0, long var1, boolean var3, boolean var4) {
      int var6 = Arrays.binarySearch(var0, var1);
      int var5 = var6;
      if (var6 < 0) {
         var5 = ~var6;
      } else {
         do {
            var5++;
         } while (var5 < var0.length && var0[var5] == var1);

         if (var3) {
            var5--;
         }
      }

      var6 = var5;
      if (var4) {
         var6 = Math.min(var0.length - 1, var5);
      }

      return var6;
   }

   public static int binarySearchFloor(LongArray var0, long var1, boolean var3, boolean var4) {
      int var5 = var0.size() - 1;
      byte var7 = 0;
      int var6 = 0;

      while (var6 <= var5) {
         int var8 = var6 + var5 >>> 1;
         if (var0.get(var8) < var1) {
            var6 = var8 + 1;
         } else {
            var5 = var8 - 1;
         }
      }

      if (var3) {
         var6 = var5 + 1;
         if (var6 < var0.size() && var0.get(var6) == var1) {
            return var6;
         }
      }

      if (var4 && var5 == -1) {
         var5 = var7;
      }

      return var5;
   }

   public static <T extends Comparable<? super T>> int binarySearchFloor(List<? extends Comparable<? super T>> var0, T var1, boolean var2, boolean var3) {
      int var5 = Collections.binarySearch(var0, var1);
      int var4 = var5;
      if (var5 < 0) {
         var4 = -(var5 + 2);
      } else {
         do {
            var4--;
         } while (var4 >= 0 && ((Comparable)var0.get(var4)).compareTo(var1) == 0);

         if (var2) {
            var4++;
         }
      }

      var5 = var4;
      if (var3) {
         var5 = Math.max(0, var4);
      }

      return var5;
   }

   public static int binarySearchFloor(int[] var0, int var1, boolean var2, boolean var3) {
      int var5 = Arrays.binarySearch(var0, var1);
      int var4 = var5;
      if (var5 < 0) {
         var1 = -(var5 + 2);
      } else {
         do {
            var4--;
         } while (var4 >= 0 && var0[var4] == var1);

         if (var2) {
            var1 = var4 + 1;
         } else {
            var1 = var4;
         }
      }

      var4 = var1;
      if (var3) {
         var4 = Math.max(0, var1);
      }

      return var4;
   }

   public static int binarySearchFloor(long[] var0, long var1, boolean var3, boolean var4) {
      int var6 = Arrays.binarySearch(var0, var1);
      int var5 = var6;
      if (var6 < 0) {
         var5 = -(var6 + 2);
      } else {
         do {
            var5--;
         } while (var5 >= 0 && var0[var5] == var1);

         if (var3) {
            var5++;
         }
      }

      var6 = var5;
      if (var4) {
         var6 = Math.max(0, var5);
      }

      return var6;
   }

   @EnsuresNonNull({"#1"})
   public static <T> T castNonNull(T var0) {
      return (T)var0;
   }

   @EnsuresNonNull({"#1"})
   public static <T> T[] castNonNullTypeArray(T[] var0) {
      return (T[])var0;
   }

   public static int ceilDivide(int var0, int var1) {
      return (var0 + var1 - 1) / var1;
   }

   public static long ceilDivide(long var0, long var2) {
      return (var0 + var2 - 1L) / var2;
   }

   public static boolean checkCleartextTrafficPermitted(MediaItem... var0) {
      if (SDK_INT < 24) {
         return true;
      } else {
         for (MediaItem var4 : var0) {
            if (var4.localConfiguration != null) {
               if (isTrafficRestricted(var4.localConfiguration.uri)) {
                  return false;
               }

               for (int var2 = 0; var2 < var4.localConfiguration.subtitleConfigurations.size(); var2++) {
                  if (isTrafficRestricted(((SubtitleConfiguration)var4.localConfiguration.subtitleConfigurations.get(var2)).uri)) {
                     return false;
                  }
               }
            }
         }

         return true;
      }
   }

   public static void closeQuietly(Closeable var0) {
      if (var0 != null) {
         try {
            var0.close();
         } catch (IOException var1) {
         }
      }
   }

   public static int compareLong(long var0, long var2) {
      long var6;
      int var4 = (var6 = var0 - var2) == 0L ? 0 : (var6 < 0L ? -1 : 1);
      byte var5;
      if (var4 < 0) {
         var5 = -1;
      } else if (var4 == 0) {
         var5 = 0;
      } else {
         var5 = 1;
      }

      return var5;
   }

   public static float constrainValue(float var0, float var1, float var2) {
      return Math.max(var1, Math.min(var0, var2));
   }

   public static int constrainValue(int var0, int var1, int var2) {
      return Math.max(var1, Math.min(var0, var2));
   }

   public static long constrainValue(long var0, long var2, long var4) {
      return Math.max(var2, Math.min(var0, var4));
   }

   public static boolean contains(Object[] var0, Object var1) {
      int var3 = var0.length;

      for (int var2 = 0; var2 < var3; var2++) {
         if (areEqual(var0[var2], var1)) {
            return true;
         }
      }

      return false;
   }

   public static int crc32(byte[] var0, int var1, int var2, int var3) {
      while (var1 < var2) {
         var3 = CRC32_BYTES_MSBF[(var3 >>> 24 ^ var0[var1] & 255) & 0xFF] ^ var3 << 8;
         var1++;
      }

      return var3;
   }

   public static int crc8(byte[] var0, int var1, int var2, int var3) {
      while (var1 < var2) {
         var3 = CRC8_BYTES_MSBF[var3 ^ var0[var1] & 255];
         var1++;
      }

      return var3;
   }

   public static Handler createHandler(Looper var0, Callback var1) {
      return new Handler(var0, var1);
   }

   public static Handler createHandlerForCurrentLooper() {
      return createHandlerForCurrentLooper(null);
   }

   public static Handler createHandlerForCurrentLooper(Callback var0) {
      return createHandler(Assertions.checkStateNotNull(Looper.myLooper()), var0);
   }

   public static Handler createHandlerForCurrentOrMainLooper() {
      return createHandlerForCurrentOrMainLooper(null);
   }

   public static Handler createHandlerForCurrentOrMainLooper(Callback var0) {
      return createHandler(getCurrentOrMainLooper(), var0);
   }

   private static HashMap<String, String> createIsoLanguageReplacementMap() {
      String[] var5 = Locale.getISOLanguages();
      HashMap var4 = new HashMap(var5.length + additionalIsoLanguageReplacements.length);
      int var3 = var5.length;
      byte var2 = 0;
      int var1 = 0;

      while (true) {
         byte var0 = var2;
         if (var1 >= var3) {
            while (true) {
               var5 = additionalIsoLanguageReplacements;
               if (var0 >= var5.length) {
                  return var4;
               }

               var4.put(var5[var0], var5[var0 + 1]);
               var0 += 2;
            }
         }

         String var6 = var5[var1];

         try {
            Locale var7 = new Locale(var6);
            String var10 = var7.getISO3Language();
            if (!TextUtils.isEmpty(var10)) {
               var4.put(var10, var6);
            }
         } catch (MissingResourceException var8) {
         }

         var1++;
      }
   }

   public static File createTempDirectory(Context var0, String var1) throws IOException {
      File var2 = createTempFile(var0, var1);
      var2.delete();
      var2.mkdir();
      return var2;
   }

   public static File createTempFile(Context var0, String var1) throws IOException {
      return File.createTempFile(var1, null, Assertions.checkNotNull(var0.getCacheDir()));
   }

   public static String escapeFileName(String var0) {
      int var6 = var0.length();
      byte var5 = 0;
      int var3 = 0;
      int var2 = 0;

      while (var3 < var6) {
         int var4 = var2;
         if (shouldEscapeCharacter(var0.charAt(var3))) {
            var4 = var2 + 1;
         }

         var3++;
         var2 = var4;
      }

      if (var2 == 0) {
         return var0;
      } else {
         StringBuilder var7 = new StringBuilder(var2 * 2 + var6);
         var3 = var2;

         for (var2 = var5; var3 > 0; var2++) {
            char var1 = var0.charAt(var2);
            if (shouldEscapeCharacter(var1)) {
               var7.append('%');
               var7.append(Integer.toHexString(var1));
               var3--;
            } else {
               var7.append(var1);
            }
         }

         if (var2 < var6) {
            var7.append(var0, var2, var6);
         }

         return var7.toString();
      }
   }

   public static Uri fixSmoothStreamingIsmManifestUri(Uri var0) {
      String var1 = var0.getPath();
      if (var1 == null) {
         return var0;
      } else {
         Matcher var2 = ISM_URL_PATTERN.matcher(Ascii.toLowerCase(var1));
         Uri var3 = var0;
         if (var2.matches()) {
            var3 = var0;
            if (var2.group(1) == null) {
               var3 = Uri.withAppendedPath(var0, "Manifest");
            }
         }

         return var3;
      }
   }

   public static String formatInvariant(String var0, Object... var1) {
      return String.format(Locale.US, var0, var1);
   }

   public static String fromUtf8Bytes(byte[] var0) {
      return new String(var0, Charsets.UTF_8);
   }

   public static String fromUtf8Bytes(byte[] var0, int var1, int var2) {
      return new String(var0, var1, var2, Charsets.UTF_8);
   }

   public static int generateAudioSessionIdV21(Context var0) {
      AudioManager var2 = (AudioManager)var0.getSystemService("audio");
      int var1;
      if (var2 == null) {
         var1 = -1;
      } else {
         var1 = var2.generateAudioSessionId();
      }

      return var1;
   }

   public static String getAdaptiveMimeTypeForContentType(int var0) {
      if (var0 != 0) {
         if (var0 != 1) {
            return var0 != 2 ? null : "application/x-mpegURL";
         } else {
            return "application/vnd.ms-sstr+xml";
         }
      } else {
         return "application/dash+xml";
      }
   }

   public static int getAudioContentTypeForStreamType(int var0) {
      if (var0 != 0) {
         return var0 != 1 && var0 != 2 && var0 != 4 && var0 != 5 && var0 != 8 ? 2 : 4;
      } else {
         return 1;
      }
   }

   public static int getAudioTrackChannelConfig(int var0) {
      switch (var0) {
         case 1:
            return 4;
         case 2:
            return 12;
         case 3:
            return 28;
         case 4:
            return 204;
         case 5:
            return 220;
         case 6:
            return 252;
         case 7:
            return 1276;
         case 8:
            var0 = SDK_INT;
            if (var0 >= 23) {
               return 6396;
            } else {
               if (var0 >= 21) {
                  return 6396;
               }

               return 0;
            }
         default:
            return 0;
      }
   }

   public static int getAudioUsageForStreamType(int var0) {
      if (var0 != 0) {
         if (var0 != 1) {
            if (var0 != 2) {
               byte var1 = 4;
               if (var0 != 4) {
                  var1 = 5;
                  if (var0 != 5) {
                     if (var0 != 8) {
                        return 1;
                     }

                     return 3;
                  }
               }

               return var1;
            } else {
               return 6;
            }
         } else {
            return 13;
         }
      } else {
         return 2;
      }
   }

   public static Commands getAvailableCommands(Player var0, Commands var1) {
      boolean var5 = var0.isPlayingAd();
      boolean var4 = var0.isCurrentMediaItemSeekable();
      boolean var10 = var0.hasPreviousMediaItem();
      boolean var8 = var0.hasNextMediaItem();
      boolean var9 = var0.isCurrentMediaItemLive();
      boolean var7 = var0.isCurrentMediaItemDynamic();
      boolean var6 = var0.getCurrentTimeline().isEmpty();
      Builder var11 = new Builder().addAll(var1).addIf(4, var5 ^ true);
      boolean var3 = false;
      boolean var2;
      if (var4 && !var5) {
         var2 = true;
      } else {
         var2 = false;
      }

      Builder var12 = var11.addIf(5, var2);
      if (var10 && !var5) {
         var2 = true;
      } else {
         var2 = false;
      }

      Builder var13 = var12.addIf(6, var2);
      if (!var6 && (var10 || !var9 || var4) && !var5) {
         var2 = true;
      } else {
         var2 = false;
      }

      Builder var14 = var13.addIf(7, var2);
      if (var8 && !var5) {
         var2 = true;
      } else {
         var2 = false;
      }

      Builder var15 = var14.addIf(8, var2);
      if (!var6 && (var8 || var9 && var7) && !var5) {
         var2 = true;
      } else {
         var2 = false;
      }

      Builder var16 = var15.addIf(9, var2).addIf(10, var5 ^ true);
      if (var4 && !var5) {
         var2 = true;
      } else {
         var2 = false;
      }

      Builder var17 = var16.addIf(11, var2);
      var2 = var3;
      if (var4) {
         var2 = var3;
         if (!var5) {
            var2 = true;
         }
      }

      return var17.addIf(12, var2).build();
   }

   public static int getBigEndianInt(ByteBuffer var0, int var1) {
      var1 = var0.getInt(var1);
      if (var0.order() != ByteOrder.BIG_ENDIAN) {
         var1 = Integer.reverseBytes(var1);
      }

      return var1;
   }

   public static byte[] getBytesFromHexString(String var0) {
      int var2 = var0.length() / 2;
      byte[] var4 = new byte[var2];

      for (int var1 = 0; var1 < var2; var1++) {
         int var3 = var1 * 2;
         var4[var1] = (byte)((Character.digit(var0.charAt(var3), 16) << 4) + Character.digit(var0.charAt(var3 + 1), 16));
      }

      return var4;
   }

   public static int getCodecCountOfType(String var0, int var1) {
      String[] var6 = splitCodecs(var0);
      int var5 = var6.length;
      int var2 = 0;
      int var4 = 0;

      while (var2 < var5) {
         int var3 = var4;
         if (var1 == MimeTypes.getTrackTypeOfCodec(var6[var2])) {
            var3 = var4 + 1;
         }

         var2++;
         var4 = var3;
      }

      return var4;
   }

   public static String getCodecsOfType(String var0, int var1) {
      String[] var6 = splitCodecs(var0);
      int var2 = var6.length;
      var0 = null;
      if (var2 == 0) {
         return null;
      } else {
         StringBuilder var4 = new StringBuilder();

         for (String var5 : var6) {
            if (var1 == MimeTypes.getTrackTypeOfCodec(var5)) {
               if (var4.length() > 0) {
                  var4.append(",");
               }

               var4.append(var5);
            }
         }

         if (var4.length() > 0) {
            var0 = var4.toString();
         }

         return var0;
      }
   }

   public static String getCommaDelimitedSimpleClassNames(Object[] var0) {
      StringBuilder var2 = new StringBuilder();

      for (int var1 = 0; var1 < var0.length; var1++) {
         var2.append(var0[var1].getClass().getSimpleName());
         if (var1 < var0.length - 1) {
            var2.append(", ");
         }
      }

      return var2.toString();
   }

   public static String getCountryCode(Context var0) {
      if (var0 != null) {
         TelephonyManager var1 = (TelephonyManager)var0.getSystemService("phone");
         if (var1 != null) {
            String var2 = var1.getNetworkCountryIso();
            if (!TextUtils.isEmpty(var2)) {
               return Ascii.toUpperCase(var2);
            }
         }
      }

      return Ascii.toUpperCase(Locale.getDefault().getCountry());
   }

   public static Point getCurrentDisplayModeSize(Context var0) {
      Display var3;
      label16: {
         if (SDK_INT >= 17) {
            DisplayManager var1 = (DisplayManager)var0.getSystemService("display");
            if (var1 != null) {
               var3 = var1.getDisplay(0);
               break label16;
            }
         }

         var3 = null;
      }

      Display var2 = var3;
      if (var3 == null) {
         var2 = ((WindowManager)Assertions.checkNotNull((WindowManager)var0.getSystemService("window"))).getDefaultDisplay();
      }

      return getCurrentDisplayModeSize(var0, var2);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public static Point getCurrentDisplayModeSize(Context var0, Display var1) {
      if (var1.getDisplayId() == 0 && isTv(var0)) {
         String var4;
         if (SDK_INT < 28) {
            var4 = getSystemProperty("sys.display-size");
         } else {
            var4 = getSystemProperty("vendor.display-size");
         }

         if (!TextUtils.isEmpty(var4)) {
            label69: {
               int var2;
               int var3;
               try {
                  String[] var5 = split(var4.trim(), "x");
                  if (var5.length != 2) {
                     break label69;
                  }

                  var3 = Integer.parseInt(var5[0]);
                  var2 = Integer.parseInt(var5[1]);
               } catch (NumberFormatException var7) {
                  boolean var10001 = false;
                  break label69;
               }

               if (var3 > 0 && var2 > 0) {
                  try {
                     return new Point(var3, var2);
                  } catch (NumberFormatException var6) {
                     boolean var12 = false;
                  }
               }
            }

            var4 = String.valueOf(var4);
            if (var4.length() != 0) {
               var4 = "Invalid display size: ".concat(var4);
            } else {
               var4 = new String("Invalid display size: ");
            }

            Log.e("Util", var4);
         }

         if ("Sony".equals(MANUFACTURER) && MODEL.startsWith("BRAVIA") && var0.getPackageManager().hasSystemFeature("com.sony.dtv.hardware.panel.qfhd")) {
            return new Point(3840, 2160);
         }
      }

      Point var8 = new Point();
      int var9 = SDK_INT;
      if (var9 >= 23) {
         getDisplaySizeV23(var1, var8);
      } else if (var9 >= 17) {
         getDisplaySizeV17(var1, var8);
      } else {
         getDisplaySizeV16(var1, var8);
      }

      return var8;
   }

   public static Looper getCurrentOrMainLooper() {
      Looper var0 = Looper.myLooper();
      if (var0 == null) {
         var0 = Looper.getMainLooper();
      }

      return var0;
   }

   public static Uri getDataUriForString(String var0, String var1) {
      var1 = Base64.encodeToString(var1.getBytes(), 2);
      StringBuilder var2 = new StringBuilder(String.valueOf(var0).length() + 13 + String.valueOf(var1).length());
      var2.append("data:");
      var2.append(var0);
      var2.append(";base64,");
      var2.append(var1);
      return Uri.parse(var2.toString());
   }

   public static Locale getDefaultDisplayLocale() {
      Locale var0;
      if (SDK_INT >= 24) {
         var0 = Locale.getDefault(Category.DISPLAY);
      } else {
         var0 = Locale.getDefault();
      }

      return var0;
   }

   private static void getDisplaySizeV16(Display var0, Point var1) {
      var0.getSize(var1);
   }

   private static void getDisplaySizeV17(Display var0, Point var1) {
      var0.getRealSize(var1);
   }

   private static void getDisplaySizeV23(Display var0, Point var1) {
      Mode var2 = var0.getMode();
      var1.x = var2.getPhysicalWidth();
      var1.y = var2.getPhysicalHeight();
   }

   public static UUID getDrmUuid(String var0) {
      String var3 = Ascii.toLowerCase(var0);
      var3.hashCode();
      int var2 = var3.hashCode();
      byte var1 = -1;
      switch (var2) {
         case -1860423953:
            if (var3.equals("playready")) {
               var1 = 0;
            }
            break;
         case -1400551171:
            if (var3.equals("widevine")) {
               var1 = 1;
            }
            break;
         case 790309106:
            if (var3.equals("clearkey")) {
               var1 = 2;
            }
      }

      switch (var1) {
         case 0:
            return C.PLAYREADY_UUID;
         case 1:
            return C.WIDEVINE_UUID;
         case 2:
            return C.CLEARKEY_UUID;
         default:
            try {
               return UUID.fromString(var0);
            } catch (RuntimeException var4) {
               return null;
            }
      }
   }

   public static int getErrorCodeForMediaDrmErrorCode(int var0) {
      if (var0 != 2 && var0 != 4) {
         if (var0 == 10) {
            return 6004;
         }

         if (var0 != 7) {
            if (var0 == 8) {
               return 6003;
            }

            switch (var0) {
               case 15:
                  return 6003;
               case 16:
               case 18:
                  break;
               case 17:
               case 19:
               case 20:
               case 21:
               case 22:
                  return 6004;
               default:
                  switch (var0) {
                     case 24:
                     case 25:
                     case 26:
                     case 27:
                     case 28:
                        return 6002;
                     default:
                        return 6006;
                  }
            }
         }
      }

      return 6005;
   }

   public static int getErrorCodeFromPlatformDiagnosticsInfo(String var0) {
      int var1 = 0;
      if (var0 == null) {
         return 0;
      } else {
         String[] var6 = split(var0, "_");
         int var2 = var6.length;
         if (var2 < 2) {
            return 0;
         } else {
            String var4 = var6[var2 - 1];
            boolean var7;
            if (var2 >= 3 && "neg".equals(var6[var2 - 2])) {
               var7 = true;
            } else {
               var7 = false;
            }

            int var3;
            try {
               var3 = Integer.parseInt(Assertions.checkNotNull(var4));
            } catch (NumberFormatException var5) {
               return var1;
            }

            var1 = var3;
            if (var7) {
               var1 = -var3;
            }

            return var1;
         }
      }
   }

   public static String getFormatSupportString(int var0) {
      if (var0 != 0) {
         if (var0 != 1) {
            if (var0 != 2) {
               if (var0 != 3) {
                  if (var0 == 4) {
                     return "YES";
                  } else {
                     throw new IllegalStateException();
                  }
               } else {
                  return "NO_EXCEEDS_CAPABILITIES";
               }
            } else {
               return "NO_UNSUPPORTED_DRM";
            }
         } else {
            return "NO_UNSUPPORTED_TYPE";
         }
      } else {
         return "NO";
      }
   }

   public static int getIntegerCodeForString(String var0) {
      int var3 = var0.length();
      int var2 = 0;
      boolean var4;
      if (var3 <= 4) {
         var4 = true;
      } else {
         var4 = false;
      }

      Assertions.checkArgument(var4);

      int var1;
      for (var1 = 0; var2 < var3; var2++) {
         var1 = var1 << 8 | var0.charAt(var2);
      }

      return var1;
   }

   public static String getLocaleLanguageTag(Locale var0) {
      String var1;
      if (SDK_INT >= 21) {
         var1 = getLocaleLanguageTagV21(var0);
      } else {
         var1 = var0.toString();
      }

      return var1;
   }

   private static String getLocaleLanguageTagV21(Locale var0) {
      return var0.toLanguageTag();
   }

   public static long getMediaDurationForPlayoutDuration(long var0, float var2) {
      return var2 == 1.0F ? var0 : Math.round((double)var0 * (double)var2);
   }

   public static long getNowUnixTimeMs(long var0) {
      if (var0 == -9223372036854775807L) {
         var0 = System.currentTimeMillis();
      } else {
         var0 += android.os.SystemClock.elapsedRealtime();
      }

      return var0;
   }

   public static int getPcmEncoding(int var0) {
      if (var0 != 8) {
         if (var0 != 16) {
            if (var0 != 24) {
               return var0 != 32 ? 0 : 805306368;
            } else {
               return 536870912;
            }
         } else {
            return 2;
         }
      } else {
         return 3;
      }
   }

   public static Format getPcmFormat(int var0, int var1, int var2) {
      return new com.google.android.exoplayer2.Format.Builder()
         .setSampleMimeType("audio/raw")
         .setChannelCount(var1)
         .setSampleRate(var2)
         .setPcmEncoding(var0)
         .build();
   }

   public static int getPcmFrameSize(int var0, int var1) {
      if (var0 != 2) {
         if (var0 == 3) {
            return var1;
         } else {
            if (var0 != 4) {
               if (var0 == 268435456) {
                  return var1 * 2;
               }

               if (var0 == 536870912) {
                  return var1 * 3;
               }

               if (var0 != 805306368) {
                  throw new IllegalArgumentException();
               }
            }

            return var1 * 4;
         }
      } else {
         return var1 * 2;
      }
   }

   public static long getPlayoutDurationForMediaDuration(long var0, float var2) {
      return var2 == 1.0F ? var0 : Math.round((double)var0 / (double)var2);
   }

   public static int getStreamTypeForAudioUsage(int var0) {
      if (var0 != 13) {
         switch (var0) {
            case 2:
               return 0;
            case 3:
               return 8;
            case 4:
               return 4;
            case 5:
            case 7:
            case 8:
            case 9:
            case 10:
               return 5;
            case 6:
               return 2;
            default:
               return 3;
         }
      } else {
         return 1;
      }
   }

   public static String getStringForTime(StringBuilder var0, Formatter var1, long var2) {
      long var4 = var2;
      if (var2 == -9223372036854775807L) {
         var4 = 0L;
      }

      String var8;
      if (var4 < 0L) {
         var8 = "-";
      } else {
         var8 = "";
      }

      long var6 = (Math.abs(var4) + 500L) / 1000L;
      var4 = var6 % 60L;
      var2 = var6 / 60L % 60L;
      var6 /= 3600L;
      var0.setLength(0);
      String var9;
      if (var6 > 0L) {
         var9 = var1.format("%s%d:%02d:%02d", var8, var6, var2, var4).toString();
      } else {
         var9 = var1.format("%s%02d:%02d", var8, var2, var4).toString();
      }

      return var9;
   }

   public static String[] getSystemLanguageCodes() {
      String[] var1 = getSystemLocales();

      for (int var0 = 0; var0 < var1.length; var0++) {
         var1[var0] = normalizeLanguageCode(var1[var0]);
      }

      return var1;
   }

   private static String[] getSystemLocales() {
      Configuration var0 = Resources.getSystem().getConfiguration();
      String[] var1;
      if (SDK_INT >= 24) {
         var1 = getSystemLocalesV24(var0);
      } else {
         var1 = new String[]{getLocaleLanguageTag(var0.locale)};
      }

      return var1;
   }

   private static String[] getSystemLocalesV24(Configuration var0) {
      return split(var0.getLocales().toLanguageTags(), ",");
   }

   private static String getSystemProperty(String var0) {
      try {
         Class var1 = Class.forName("android.os.SystemProperties");
         return (String)var1.getMethod("get", String.class).invoke(var1, var0);
      } catch (Exception var2) {
         var0 = String.valueOf(var0);
         if (var0.length() != 0) {
            var0 = "Failed to read system property ".concat(var0);
         } else {
            var0 = new String("Failed to read system property ");
         }

         Log.e("Util", var0, var2);
         return null;
      }
   }

   public static String getTrackTypeString(int var0) {
      switch (var0) {
         case -2:
            return "none";
         case -1:
            return "unknown";
         case 0:
            return "default";
         case 1:
            return "audio";
         case 2:
            return "video";
         case 3:
            return "text";
         case 4:
            return "image";
         case 5:
            return "metadata";
         case 6:
            return "camera motion";
         default:
            String var2;
            if (var0 >= 10000) {
               StringBuilder var1 = new StringBuilder(20);
               var1.append("custom (");
               var1.append(var0);
               var1.append(")");
               var2 = var1.toString();
            } else {
               var2 = "?";
            }

            return var2;
      }
   }

   public static String getUserAgent(Context var0, String var1) {
      try {
         String var2 = var0.getPackageName();
         var5 = var0.getPackageManager().getPackageInfo(var2, 0).versionName;
      } catch (NameNotFoundException var4) {
         var5 = "?";
      }

      String var6 = VERSION.RELEASE;
      StringBuilder var3 = new StringBuilder(String.valueOf(var1).length() + 38 + String.valueOf(var5).length() + String.valueOf(var6).length());
      var3.append(var1);
      var3.append("/");
      var3.append(var5);
      var3.append(" (Linux;Android ");
      var3.append(var6);
      var3.append(") ");
      var3.append("ExoPlayerLib/2.17.1");
      return var3.toString();
   }

   public static byte[] getUtf8Bytes(String var0) {
      return var0.getBytes(Charsets.UTF_8);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static byte[] gzip(byte[] var0) {
      ByteArrayOutputStream var2 = new ByteArrayOutputStream();

      IOException var10000;
      label103: {
         GZIPOutputStream var1;
         try {
            var1 = new GZIPOutputStream(var2);
         } catch (IOException var20) {
            var10000 = var20;
            boolean var10001 = false;
            break label103;
         }

         try {
            var1.write(var0);
         } catch (Throwable var19) {
            Throwable var21 = var19;

            try {
               var1.close();
            } catch (Throwable var17) {
               Throwable var23 = var17;

               label85:
               try {
                  var21.addSuppressed(var23);
                  break label85;
               } catch (IOException var16) {
                  var10000 = var16;
                  boolean var24 = false;
                  break label103;
               }
            }

            try {
               throw var21;
            } catch (IOException var15) {
               var10000 = var15;
               boolean var25 = false;
               break label103;
            }
         }

         try {
            var1.close();
            return var2.toByteArray();
         } catch (IOException var18) {
            var10000 = var18;
            boolean var26 = false;
         }
      }

      IOException var22 = var10000;
      throw new IllegalStateException(var22);
   }

   public static int inferContentType(Uri var0) {
      String var2 = var0.getScheme();
      if (var2 != null && Ascii.equalsIgnoreCase("rtsp", var2)) {
         return 3;
      } else {
         String var3 = var0.getPath();
         int var1;
         if (var3 == null) {
            var1 = 4;
         } else {
            var1 = inferContentType(var3);
         }

         return var1;
      }
   }

   public static int inferContentType(Uri var0, String var1) {
      int var2;
      if (TextUtils.isEmpty(var1)) {
         var2 = inferContentType(var0);
      } else {
         String var3 = String.valueOf(var1);
         String var4;
         if (var3.length() != 0) {
            var4 = ".".concat(var3);
         } else {
            var4 = new String(".");
         }

         var2 = inferContentType(var4);
      }

      return var2;
   }

   public static int inferContentType(String var0) {
      var0 = Ascii.toLowerCase(var0);
      if (var0.endsWith(".mpd")) {
         return 0;
      } else if (var0.endsWith(".m3u8")) {
         return 2;
      } else {
         Matcher var2 = ISM_URL_PATTERN.matcher(var0);
         if (var2.matches()) {
            var0 = var2.group(2);
            if (var0 != null) {
               if (var0.contains("format=mpd-time-csf")) {
                  return 0;
               }

               if (var0.contains("format=m3u8-aapl")) {
                  return 2;
               }
            }

            return 1;
         } else {
            return 4;
         }
      }
   }

   public static int inferContentTypeForUriAndMimeType(Uri var0, String var1) {
      if (var1 == null) {
         return inferContentType(var0);
      } else {
         var1.hashCode();
         switch (var1) {
            case "application/x-mpegURL":
               return 2;
            case "application/vnd.ms-sstr+xml":
               return 1;
            case "application/dash+xml":
               return 0;
            case "application/x-rtsp":
               return 3;
            default:
               return 4;
         }
      }
   }

   public static boolean inflate(ParsableByteArray param0, ParsableByteArray param1, Inflater param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 0
      // 01: invokevirtual com/google/android/exoplayer2/util/ParsableByteArray.bytesLeft ()I
      // 04: ifgt 09
      // 07: bipush 0
      // 08: ireturn
      // 09: aload 1
      // 0a: invokevirtual com/google/android/exoplayer2/util/ParsableByteArray.capacity ()I
      // 0d: aload 0
      // 0e: invokevirtual com/google/android/exoplayer2/util/ParsableByteArray.bytesLeft ()I
      // 11: if_icmpge 1e
      // 14: aload 1
      // 15: aload 0
      // 16: invokevirtual com/google/android/exoplayer2/util/ParsableByteArray.bytesLeft ()I
      // 19: bipush 2
      // 1a: imul
      // 1b: invokevirtual com/google/android/exoplayer2/util/ParsableByteArray.ensureCapacity (I)V
      // 1e: aload 2
      // 1f: astore 5
      // 21: aload 2
      // 22: ifnonnull 2e
      // 25: new java/util/zip/Inflater
      // 28: dup
      // 29: invokespecial java/util/zip/Inflater.<init> ()V
      // 2c: astore 5
      // 2e: aload 5
      // 30: aload 0
      // 31: invokevirtual com/google/android/exoplayer2/util/ParsableByteArray.getData ()[B
      // 34: aload 0
      // 35: invokevirtual com/google/android/exoplayer2/util/ParsableByteArray.getPosition ()I
      // 38: aload 0
      // 39: invokevirtual com/google/android/exoplayer2/util/ParsableByteArray.bytesLeft ()I
      // 3c: invokevirtual java/util/zip/Inflater.setInput ([BII)V
      // 3f: bipush 0
      // 40: istore 3
      // 41: iload 3
      // 42: aload 5
      // 44: aload 1
      // 45: invokevirtual com/google/android/exoplayer2/util/ParsableByteArray.getData ()[B
      // 48: iload 3
      // 49: aload 1
      // 4a: invokevirtual com/google/android/exoplayer2/util/ParsableByteArray.capacity ()I
      // 4d: iload 3
      // 4e: isub
      // 4f: invokevirtual java/util/zip/Inflater.inflate ([BII)I
      // 52: iadd
      // 53: istore 4
      // 55: aload 5
      // 57: invokevirtual java/util/zip/Inflater.finished ()Z
      // 5a: ifeq 6a
      // 5d: aload 1
      // 5e: iload 4
      // 60: invokevirtual com/google/android/exoplayer2/util/ParsableByteArray.setLimit (I)V
      // 63: aload 5
      // 65: invokevirtual java/util/zip/Inflater.reset ()V
      // 68: bipush 1
      // 69: ireturn
      // 6a: aload 5
      // 6c: invokevirtual java/util/zip/Inflater.needsDictionary ()Z
      // 6f: ifne 99
      // 72: aload 5
      // 74: invokevirtual java/util/zip/Inflater.needsInput ()Z
      // 77: ifeq 7d
      // 7a: goto 99
      // 7d: iload 4
      // 7f: istore 3
      // 80: iload 4
      // 82: aload 1
      // 83: invokevirtual com/google/android/exoplayer2/util/ParsableByteArray.capacity ()I
      // 86: if_icmpne 41
      // 89: aload 1
      // 8a: aload 1
      // 8b: invokevirtual com/google/android/exoplayer2/util/ParsableByteArray.capacity ()I
      // 8e: bipush 2
      // 8f: imul
      // 90: invokevirtual com/google/android/exoplayer2/util/ParsableByteArray.ensureCapacity (I)V
      // 93: iload 4
      // 95: istore 3
      // 96: goto 41
      // 99: aload 5
      // 9b: invokevirtual java/util/zip/Inflater.reset ()V
      // 9e: bipush 0
      // 9f: ireturn
      // a0: astore 0
      // a1: aload 5
      // a3: invokevirtual java/util/zip/Inflater.reset ()V
      // a6: aload 0
      // a7: athrow
      // a8: astore 0
      // a9: aload 5
      // ab: invokevirtual java/util/zip/Inflater.reset ()V
      // ae: bipush 0
      // af: ireturn
   }

   public static boolean isAutomotive(Context var0) {
      boolean var1;
      if (SDK_INT >= 23 && var0.getPackageManager().hasSystemFeature("android.hardware.type.automotive")) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public static boolean isEncodingHighResolutionPcm(int var0) {
      boolean var1;
      if (var0 != 536870912 && var0 != 805306368 && var0 != 4) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   public static boolean isEncodingLinearPcm(int var0) {
      boolean var1;
      if (var0 != 3 && var0 != 2 && var0 != 268435456 && var0 != 536870912 && var0 != 805306368 && var0 != 4) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   public static boolean isLinebreak(int var0) {
      boolean var1;
      if (var0 != 10 && var0 != 13) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   public static boolean isLocalFileUri(Uri var0) {
      String var2 = var0.getScheme();
      boolean var1;
      if (!TextUtils.isEmpty(var2) && !"file".equals(var2)) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   private static boolean isTrafficRestricted(Uri var0) {
      boolean var1;
      if ("http".equals(var0.getScheme()) && !NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted(Assertions.checkNotNull(var0.getHost()))) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public static boolean isTv(Context var0) {
      UiModeManager var2 = (UiModeManager)var0.getApplicationContext().getSystemService("uimode");
      boolean var1;
      if (var2 != null && var2.getCurrentModeType() == 4) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public static int linearSearch(int[] var0, int var1) {
      for (int var2 = 0; var2 < var0.length; var2++) {
         if (var0[var2] == var1) {
            return var2;
         }
      }

      return -1;
   }

   public static int linearSearch(long[] var0, long var1) {
      for (int var3 = 0; var3 < var0.length; var3++) {
         if (var0[var3] == var1) {
            return var3;
         }
      }

      return -1;
   }

   private static String maybeReplaceLegacyLanguageTags(String var0) {
      byte var1 = 0;

      while (true) {
         String[] var3 = isoLegacyTagReplacements;
         if (var1 >= var3.length) {
            return var0;
         }

         if (var0.startsWith(var3[var1])) {
            String var2 = String.valueOf(var3[var1 + 1]);
            var0 = String.valueOf(var0.substring(var3[var1].length()));
            if (var0.length() != 0) {
               var0 = var2.concat(var0);
            } else {
               var0 = new String(var2);
            }

            return var0;
         }

         var1 += 2;
      }
   }

   public static boolean maybeRequestReadExternalStoragePermission(Activity var0, Uri... var1) {
      if (SDK_INT < 23) {
         return false;
      } else {
         int var3 = var1.length;

         for (int var2 = 0; var2 < var3; var2++) {
            if (isLocalFileUri(var1[var2])) {
               return requestExternalStoragePermission(var0);
            }
         }

         return false;
      }
   }

   public static boolean maybeRequestReadExternalStoragePermission(Activity var0, MediaItem... var1) {
      if (SDK_INT < 23) {
         return false;
      } else {
         for (MediaItem var5 : var1) {
            if (var5.localConfiguration != null) {
               if (isLocalFileUri(var5.localConfiguration.uri)) {
                  return requestExternalStoragePermission(var0);
               }

               for (int var3 = 0; var3 < var5.localConfiguration.subtitleConfigurations.size(); var3++) {
                  if (isLocalFileUri(((SubtitleConfiguration)var5.localConfiguration.subtitleConfigurations.get(var3)).uri)) {
                     return requestExternalStoragePermission(var0);
                  }
               }
            }
         }

         return false;
      }
   }

   public static long minValue(SparseLongArray var0) {
      if (var0.size() == 0) {
         throw new NoSuchElementException();
      } else {
         long var2 = Long.MAX_VALUE;

         for (int var1 = 0; var1 < var0.size(); var1++) {
            var2 = Math.min(var2, var0.valueAt(var1));
         }

         return var2;
      }
   }

   public static <T> void moveItems(List<T> var0, int var1, int var2, int var3) {
      ArrayDeque var4 = new ArrayDeque();

      for (int var5 = var2 - var1 - 1; var5 >= 0; var5--) {
         var4.addFirst(var0.remove(var1 + var5));
      }

      var0.addAll(Math.min(var3, var0.size()), var4);
   }

   public static long msToUs(long var0) {
      long var2 = var0;
      if (var0 != -9223372036854775807L) {
         if (var0 == Long.MIN_VALUE) {
            var2 = var0;
         } else {
            var2 = var0 * 1000L;
         }
      }

      return var2;
   }

   public static ExecutorService newSingleThreadExecutor(String var0) {
      return Executors.newSingleThreadExecutor(new Util$$ExternalSyntheticLambda0(var0));
   }

   public static String normalizeLanguageCode(String var0) {
      if (var0 == null) {
         return null;
      } else {
         String var2 = var0.replace('_', '-');
         String var1 = var0;
         if (!var2.isEmpty()) {
            if (var2.equals("und")) {
               var1 = var0;
            } else {
               var1 = var2;
            }
         }

         String var3 = Ascii.toLowerCase(var1);
         String var4 = splitAtFirst(var3, "-")[0];
         if (languageTagReplacementMap == null) {
            languageTagReplacementMap = createIsoLanguageReplacementMap();
         }

         var2 = languageTagReplacementMap.get(var4);
         var1 = var4;
         var0 = var3;
         if (var2 != null) {
            var0 = String.valueOf(var2);
            var1 = String.valueOf(var3.substring(var4.length()));
            if (var1.length() != 0) {
               var0 = var0.concat(var1);
            } else {
               var0 = new String(var0);
            }

            var1 = var2;
         }

         return !"no".equals(var1) && !"i".equals(var1) && !"zh".equals(var1) ? var0 : maybeReplaceLegacyLanguageTags(var0);
      }
   }

   public static <T> T[] nullSafeArrayAppend(T[] var0, T var1) {
      Object[] var2 = Arrays.copyOf(var0, var0.length + 1);
      var2[var0.length] = var1;
      return (T[])castNonNullTypeArray(var2);
   }

   public static <T> T[] nullSafeArrayConcatenation(T[] var0, T[] var1) {
      Object[] var2 = Arrays.copyOf(var0, var0.length + var1.length);
      System.arraycopy(var1, 0, var2, var0.length, var1.length);
      return (T[])var2;
   }

   public static <T> T[] nullSafeArrayCopy(T[] var0, int var1) {
      boolean var2;
      if (var1 <= var0.length) {
         var2 = true;
      } else {
         var2 = false;
      }

      Assertions.checkArgument(var2);
      return (T[])Arrays.copyOf(var0, var1);
   }

   public static <T> T[] nullSafeArrayCopyOfRange(T[] var0, int var1, int var2) {
      boolean var4 = true;
      boolean var3;
      if (var1 >= 0) {
         var3 = true;
      } else {
         var3 = false;
      }

      Assertions.checkArgument(var3);
      if (var2 <= var0.length) {
         var3 = var4;
      } else {
         var3 = false;
      }

      Assertions.checkArgument(var3);
      return (T[])Arrays.copyOfRange(var0, var1, var2);
   }

   public static <T> void nullSafeListToArray(List<T> var0, T[] var1) {
      boolean var2;
      if (var0.size() == var1.length) {
         var2 = true;
      } else {
         var2 = false;
      }

      Assertions.checkState(var2);
      var0.toArray(var1);
   }

   public static long parseXsDateTime(String var0) throws ParserException {
      Matcher var8 = XS_DATE_TIME_PATTERN.matcher(var0);
      if (!var8.matches()) {
         var0 = String.valueOf(var0);
         if (var0.length() != 0) {
            var0 = "Invalid date/time format: ".concat(var0);
         } else {
            var0 = new String("Invalid date/time format: ");
         }

         throw ParserException.createForMalformedContainer(var0, null);
      } else {
         var0 = var8.group(9);
         int var1 = 0;
         if (var0 != null && !var8.group(9).equalsIgnoreCase("Z")) {
            int var2 = Integer.parseInt(var8.group(12)) * 60 + Integer.parseInt(var8.group(13));
            var1 = var2;
            if ("-".equals(var8.group(11))) {
               var1 = var2 * -1;
            }
         }

         GregorianCalendar var7 = new GregorianCalendar(TimeZone.getTimeZone("GMT"));
         var7.clear();
         var7.set(
            Integer.parseInt(var8.group(1)),
            Integer.parseInt(var8.group(2)) - 1,
            Integer.parseInt(var8.group(3)),
            Integer.parseInt(var8.group(4)),
            Integer.parseInt(var8.group(5)),
            Integer.parseInt(var8.group(6))
         );
         if (!TextUtils.isEmpty(var8.group(8))) {
            var0 = String.valueOf(var8.group(8));
            if (var0.length() != 0) {
               var0 = "0.".concat(var0);
            } else {
               var0 = new String("0.");
            }

            var7.set(14, new BigDecimal(var0).movePointRight(3).intValue());
         }

         long var5 = var7.getTimeInMillis();
         long var3 = var5;
         if (var1 != 0) {
            var3 = var5 - (long)(var1 * 60000);
         }

         return var3;
      }
   }

   public static long parseXsDuration(String var0) {
      Matcher var18 = XS_DURATION_PATTERN.matcher(var0);
      if (var18.matches()) {
         boolean var17 = TextUtils.isEmpty(var18.group(1));
         var0 = var18.group(3);
         double var11 = 0.0;
         double var1;
         if (var0 != null) {
            var1 = Double.parseDouble(var0) * 3.1556908E7;
         } else {
            var1 = 0.0;
         }

         var0 = var18.group(5);
         double var3;
         if (var0 != null) {
            var3 = Double.parseDouble(var0) * 2629739.0;
         } else {
            var3 = 0.0;
         }

         var0 = var18.group(7);
         double var5;
         if (var0 != null) {
            var5 = Double.parseDouble(var0) * 86400.0;
         } else {
            var5 = 0.0;
         }

         var0 = var18.group(10);
         double var7;
         if (var0 != null) {
            var7 = Double.parseDouble(var0) * 3600.0;
         } else {
            var7 = 0.0;
         }

         var0 = var18.group(12);
         double var9;
         if (var0 != null) {
            var9 = Double.parseDouble(var0) * 60.0;
         } else {
            var9 = 0.0;
         }

         var0 = var18.group(14);
         if (var0 != null) {
            var11 = Double.parseDouble(var0);
         }

         long var15 = (long)((var1 + var3 + var5 + var7 + var9 + var11) * 1000.0);
         long var13 = var15;
         if (true ^ var17) {
            var13 = -var15;
         }

         return var13;
      } else {
         return (long)(Double.parseDouble(var0) * 3600.0 * 1000.0);
      }
   }

   public static boolean postOrRun(Handler var0, Runnable var1) {
      if (!var0.getLooper().getThread().isAlive()) {
         return false;
      } else if (var0.getLooper() == Looper.myLooper()) {
         var1.run();
         return true;
      } else {
         return var0.post(var1);
      }
   }

   public static boolean readBoolean(Parcel var0) {
      boolean var1;
      if (var0.readInt() != 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public static void recursiveDelete(File var0) {
      File[] var3 = var0.listFiles();
      if (var3 != null) {
         int var2 = var3.length;

         for (int var1 = 0; var1 < var2; var1++) {
            recursiveDelete(var3[var1]);
         }
      }

      var0.delete();
   }

   public static <T> void removeRange(List<T> var0, int var1, int var2) {
      if (var1 >= 0 && var2 <= var0.size() && var1 <= var2) {
         if (var1 != var2) {
            var0.subList(var1, var2).clear();
         }
      } else {
         throw new IllegalArgumentException();
      }
   }

   private static boolean requestExternalStoragePermission(Activity var0) {
      if (var0.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0) {
         var0.requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 0);
         return true;
      } else {
         return false;
      }
   }

   public static long scaleLargeTimestamp(long var0, long var2, long var4) {
      long var9;
      int var8 = (var9 = var4 - var2) == 0L ? 0 : (var9 < 0L ? -1 : 1);
      if (var8 >= 0 && var4 % var2 == 0L) {
         return var0 / (var4 / var2);
      } else if (var8 < 0 && var2 % var4 == 0L) {
         return var0 * (var2 / var4);
      } else {
         double var6 = (double)var2 / (double)var4;
         return (long)((double)var0 * var6);
      }
   }

   public static long[] scaleLargeTimestamps(List<Long> var0, long var1, long var3) {
      int var10 = var0.size();
      long[] var12 = new long[var10];
      byte var8 = 0;
      byte var9 = 0;
      int var7 = 0;
      long var17;
      int var11 = (var17 = var3 - var1) == 0L ? 0 : (var17 < 0L ? -1 : 1);
      if (var11 >= 0 && var3 % var1 == 0L) {
         for (long var14 = var3 / var1; var7 < var10; var7++) {
            var12[var7] = (Long)var0.get(var7) / var14;
         }
      } else if (var11 < 0 && var1 % var3 == 0L) {
         var1 /= var3;

         for (int var16 = var8; var16 < var10; var16++) {
            var12[var16] = (Long)var0.get(var16) * var1;
         }
      } else {
         double var5 = (double)var1 / (double)var3;

         for (int var15 = var9; var15 < var10; var15++) {
            var12[var15] = (long)((double)((Long)var0.get(var15)).longValue() * var5);
         }
      }

      return var12;
   }

   public static void scaleLargeTimestampsInPlace(long[] var0, long var1, long var3) {
      byte var8 = 0;
      byte var9 = 0;
      int var7 = 0;
      long var15;
      int var10 = (var15 = var3 - var1) == 0L ? 0 : (var15 < 0L ? -1 : 1);
      if (var10 >= 0 && var3 % var1 == 0L) {
         for (long var12 = var3 / var1; var7 < var0.length; var7++) {
            var0[var7] /= var12;
         }
      } else if (var10 < 0 && var1 % var3 == 0L) {
         var1 /= var3;

         for (int var14 = var8; var14 < var0.length; var14++) {
            var0[var14] *= var1;
         }
      } else {
         double var5 = (double)var1 / (double)var3;

         for (int var13 = var9; var13 < var0.length; var13++) {
            var0[var13] = (long)((double)var0[var13] * var5);
         }
      }
   }

   public static long secToUs(double var0) {
      return BigDecimal.valueOf(var0).multiply(BigDecimal.valueOf(1000000L)).longValue();
   }

   private static boolean shouldEscapeCharacter(char var0) {
      return var0 == '"'
         || var0 == '%'
         || var0 == '*'
         || var0 == '/'
         || var0 == ':'
         || var0 == '<'
         || var0 == '\\'
         || var0 == '|'
         || var0 == '>'
         || var0 == '?';
   }

   public static void sneakyThrow(Throwable var0) {
      sneakyThrowInternal(var0);
   }

   private static <T extends Throwable> void sneakyThrowInternal(Throwable var0) throws T {
      throw var0;
   }

   public static String[] split(String var0, String var1) {
      return var0.split(var1, -1);
   }

   public static String[] splitAtFirst(String var0, String var1) {
      return var0.split(var1, 2);
   }

   public static String[] splitCodecs(String var0) {
      return TextUtils.isEmpty(var0) ? new String[0] : split(var0.trim(), "(\\s*,\\s*)");
   }

   public static ComponentName startForegroundService(Context var0, Intent var1) {
      return SDK_INT >= 26 ? var0.startForegroundService(var1) : var0.startService(var1);
   }

   public static long subtractWithOverflowDefault(long var0, long var2, long var4) {
      long var6 = var0 - var2;
      return ((var0 ^ var6) & (var2 ^ var0)) < 0L ? var4 : var6;
   }

   public static long sum(long... var0) {
      int var2 = var0.length;
      long var3 = 0L;

      for (int var1 = 0; var1 < var2; var1++) {
         var3 += var0[var1];
      }

      return var3;
   }

   public static boolean tableExists(SQLiteDatabase var0, String var1) {
      boolean var2 = true;
      if (DatabaseUtils.queryNumEntries(var0, "sqlite_master", "tbl_name = ?", new String[]{var1}) <= 0L) {
         var2 = false;
      }

      return var2;
   }

   public static byte[] toByteArray(InputStream var0) throws IOException {
      byte[] var2 = new byte[4096];
      ByteArrayOutputStream var3 = new ByteArrayOutputStream();

      while (true) {
         int var1 = var0.read(var2);
         if (var1 == -1) {
            return var3.toByteArray();
         }

         var3.write(var2, 0, var1);
      }
   }

   public static String toHexString(byte[] var0) {
      StringBuilder var2 = new StringBuilder(var0.length * 2);

      for (int var1 = 0; var1 < var0.length; var1++) {
         var2.append(Character.forDigit(var0[var1] >> 4 & 15, 16));
         var2.append(Character.forDigit(var0[var1] & 15, 16));
      }

      return var2.toString();
   }

   public static long toLong(int var0, int var1) {
      long var2 = toUnsignedLong(var0);
      return toUnsignedLong(var1) | var2 << 32;
   }

   public static long toUnsignedLong(int var0) {
      return (long)var0 & 4294967295L;
   }

   public static CharSequence truncateAscii(CharSequence var0, int var1) {
      if (var0.length() > var1) {
         var0 = var0.subSequence(0, var1);
      }

      return var0;
   }

   public static String unescapeFileName(String var0) {
      int var6 = var0.length();
      byte var5 = 0;
      int var4 = 0;
      int var2 = 0;

      while (var4 < var6) {
         int var3 = var2;
         if (var0.charAt(var4) == '%') {
            var3 = var2 + 1;
         }

         var4++;
         var2 = var3;
      }

      if (var2 == 0) {
         return var0;
      } else {
         var4 = var6 - var2 * 2;
         StringBuilder var7 = new StringBuilder(var4);
         Matcher var8 = ESCAPED_CHARACTER_PATTERN.matcher(var0);

         int var9;
         for (var9 = var5; var2 > 0 && var8.find(); var2--) {
            char var1 = (char)Integer.parseInt(Assertions.checkNotNull(var8.group(1)), 16);
            var7.append(var0, var9, var8.start());
            var7.append(var1);
            var9 = var8.end();
         }

         if (var9 < var6) {
            var7.append(var0, var9, var6);
         }

         return var7.length() != var4 ? null : var7.toString();
      }
   }

   public static long usToMs(long var0) {
      long var2 = var0;
      if (var0 != -9223372036854775807L) {
         if (var0 == Long.MIN_VALUE) {
            var2 = var0;
         } else {
            var2 = var0 / 1000L;
         }
      }

      return var2;
   }

   public static void writeBoolean(Parcel var0, boolean var1) {
      var0.writeInt(var1);
   }
}
