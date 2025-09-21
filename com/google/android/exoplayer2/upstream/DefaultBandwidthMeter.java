package com.google.android.exoplayer2.upstream;

import android.content.Context;
import android.os.Handler;
import com.google.android.exoplayer2.upstream.BandwidthMeter.EventListener;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Clock;
import com.google.android.exoplayer2.util.NetworkTypeObserver;
import com.google.android.exoplayer2.util.Util;
import com.google.common.base.Ascii;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public final class DefaultBandwidthMeter implements BandwidthMeter, TransferListener {
   private static final int BYTES_TRANSFERRED_FOR_ESTIMATE = 524288;
   private static final int COUNTRY_GROUP_INDEX_2G = 1;
   private static final int COUNTRY_GROUP_INDEX_3G = 2;
   private static final int COUNTRY_GROUP_INDEX_4G = 3;
   private static final int COUNTRY_GROUP_INDEX_5G_NSA = 4;
   private static final int COUNTRY_GROUP_INDEX_5G_SA = 5;
   private static final int COUNTRY_GROUP_INDEX_WIFI = 0;
   public static final long DEFAULT_INITIAL_BITRATE_ESTIMATE = 1000000L;
   public static final ImmutableList<Long> DEFAULT_INITIAL_BITRATE_ESTIMATES_2G;
   public static final ImmutableList<Long> DEFAULT_INITIAL_BITRATE_ESTIMATES_3G;
   public static final ImmutableList<Long> DEFAULT_INITIAL_BITRATE_ESTIMATES_4G;
   public static final ImmutableList<Long> DEFAULT_INITIAL_BITRATE_ESTIMATES_5G_NSA = ImmutableList.of(7500000L, 5200000L, 3700000L, 1800000L, 1100000L);
   public static final ImmutableList<Long> DEFAULT_INITIAL_BITRATE_ESTIMATES_5G_SA;
   public static final ImmutableList<Long> DEFAULT_INITIAL_BITRATE_ESTIMATES_WIFI;
   public static final int DEFAULT_SLIDING_WINDOW_MAX_WEIGHT = 2000;
   private static final int ELAPSED_MILLIS_FOR_ESTIMATE = 2000;
   private static DefaultBandwidthMeter singletonInstance;
   private long bitrateEstimate;
   private final Clock clock;
   private final BandwidthMeter$EventListener$EventDispatcher eventDispatcher;
   private final ImmutableMap<Integer, Long> initialBitrateEstimates;
   private long lastReportedBitrateEstimate;
   private int networkType;
   private int networkTypeOverride;
   private boolean networkTypeOverrideSet;
   private final boolean resetOnNetworkTypeChange;
   private long sampleBytesTransferred;
   private long sampleStartTimeMs;
   private final SlidingPercentile slidingPercentile;
   private int streamCount;
   private long totalBytesTransferred;
   private long totalElapsedTimeMs;

   static {
      Long var2 = 3300000L;
      Long var3 = 2000000L;
      Long var4 = 1300000L;
      DEFAULT_INITIAL_BITRATE_ESTIMATES_WIFI = ImmutableList.of(5400000L, var2, var3, var4, 760000L);
      Long var5 = 1700000L;
      Long var1 = 820000L;
      DEFAULT_INITIAL_BITRATE_ESTIMATES_2G = ImmutableList.of(var5, var1, 450000L, 180000L, 130000L);
      Long var0 = 1000000L;
      DEFAULT_INITIAL_BITRATE_ESTIMATES_3G = ImmutableList.of(2300000L, var4, var0, var1, 570000L);
      DEFAULT_INITIAL_BITRATE_ESTIMATES_4G = ImmutableList.of(3400000L, var3, 1400000L, var0, 620000L);
      DEFAULT_INITIAL_BITRATE_ESTIMATES_5G_SA = ImmutableList.of(var2, 1900000L, var5, 1500000L, 1200000L);
   }

   @Deprecated
   public DefaultBandwidthMeter() {
      this(null, ImmutableMap.of(), 2000, Clock.DEFAULT, false);
   }

   private DefaultBandwidthMeter(Context var1, Map<Integer, Long> var2, int var3, Clock var4, boolean var5) {
      this.initialBitrateEstimates = ImmutableMap.copyOf(var2);
      this.eventDispatcher = new BandwidthMeter$EventListener$EventDispatcher();
      this.slidingPercentile = new SlidingPercentile(var3);
      this.clock = var4;
      this.resetOnNetworkTypeChange = var5;
      if (var1 != null) {
         NetworkTypeObserver var6 = NetworkTypeObserver.getInstance(var1);
         var3 = var6.getNetworkType();
         this.networkType = var3;
         this.bitrateEstimate = this.getInitialBitrateEstimateForNetworkType(var3);
         var6.register(new DefaultBandwidthMeter$$ExternalSyntheticLambda0(this));
      } else {
         this.networkType = 0;
         this.bitrateEstimate = this.getInitialBitrateEstimateForNetworkType(0);
      }
   }

   private static int[] getInitialBitrateCountryGroupAssignment(String var0) {
      var0.hashCode();
      int var2 = var0.hashCode();
      short var1 = -1;
      switch (var2) {
         case 2083:
            if (var0.equals("AD")) {
               var1 = 0;
            }
            break;
         case 2084:
            if (var0.equals("AE")) {
               var1 = 1;
            }
            break;
         case 2085:
            if (var0.equals("AF")) {
               var1 = 2;
            }
            break;
         case 2086:
            if (var0.equals("AG")) {
               var1 = 3;
            }
            break;
         case 2088:
            if (var0.equals("AI")) {
               var1 = 4;
            }
            break;
         case 2091:
            if (var0.equals("AL")) {
               var1 = 5;
            }
            break;
         case 2092:
            if (var0.equals("AM")) {
               var1 = 6;
            }
            break;
         case 2094:
            if (var0.equals("AO")) {
               var1 = 7;
            }
            break;
         case 2096:
            if (var0.equals("AQ")) {
               var1 = 8;
            }
            break;
         case 2097:
            if (var0.equals("AR")) {
               var1 = 9;
            }
            break;
         case 2098:
            if (var0.equals("AS")) {
               var1 = 10;
            }
            break;
         case 2099:
            if (var0.equals("AT")) {
               var1 = 11;
            }
            break;
         case 2100:
            if (var0.equals("AU")) {
               var1 = 12;
            }
            break;
         case 2102:
            if (var0.equals("AW")) {
               var1 = 13;
            }
            break;
         case 2103:
            if (var0.equals("AX")) {
               var1 = 14;
            }
            break;
         case 2105:
            if (var0.equals("AZ")) {
               var1 = 15;
            }
            break;
         case 2111:
            if (var0.equals("BA")) {
               var1 = 16;
            }
            break;
         case 2112:
            if (var0.equals("BB")) {
               var1 = 17;
            }
            break;
         case 2114:
            if (var0.equals("BD")) {
               var1 = 18;
            }
            break;
         case 2115:
            if (var0.equals("BE")) {
               var1 = 19;
            }
            break;
         case 2116:
            if (var0.equals("BF")) {
               var1 = 20;
            }
            break;
         case 2117:
            if (var0.equals("BG")) {
               var1 = 21;
            }
            break;
         case 2118:
            if (var0.equals("BH")) {
               var1 = 22;
            }
            break;
         case 2119:
            if (var0.equals("BI")) {
               var1 = 23;
            }
            break;
         case 2120:
            if (var0.equals("BJ")) {
               var1 = 24;
            }
            break;
         case 2122:
            if (var0.equals("BL")) {
               var1 = 25;
            }
            break;
         case 2123:
            if (var0.equals("BM")) {
               var1 = 26;
            }
            break;
         case 2124:
            if (var0.equals("BN")) {
               var1 = 27;
            }
            break;
         case 2125:
            if (var0.equals("BO")) {
               var1 = 28;
            }
            break;
         case 2127:
            if (var0.equals("BQ")) {
               var1 = 29;
            }
            break;
         case 2128:
            if (var0.equals("BR")) {
               var1 = 30;
            }
            break;
         case 2129:
            if (var0.equals("BS")) {
               var1 = 31;
            }
            break;
         case 2130:
            if (var0.equals("BT")) {
               var1 = 32;
            }
            break;
         case 2133:
            if (var0.equals("BW")) {
               var1 = 33;
            }
            break;
         case 2135:
            if (var0.equals("BY")) {
               var1 = 34;
            }
            break;
         case 2136:
            if (var0.equals("BZ")) {
               var1 = 35;
            }
            break;
         case 2142:
            if (var0.equals("CA")) {
               var1 = 36;
            }
            break;
         case 2145:
            if (var0.equals("CD")) {
               var1 = 37;
            }
            break;
         case 2147:
            if (var0.equals("CF")) {
               var1 = 38;
            }
            break;
         case 2148:
            if (var0.equals("CG")) {
               var1 = 39;
            }
            break;
         case 2149:
            if (var0.equals("CH")) {
               var1 = 40;
            }
            break;
         case 2150:
            if (var0.equals("CI")) {
               var1 = 41;
            }
            break;
         case 2152:
            if (var0.equals("CK")) {
               var1 = 42;
            }
            break;
         case 2153:
            if (var0.equals("CL")) {
               var1 = 43;
            }
            break;
         case 2154:
            if (var0.equals("CM")) {
               var1 = 44;
            }
            break;
         case 2155:
            if (var0.equals("CN")) {
               var1 = 45;
            }
            break;
         case 2156:
            if (var0.equals("CO")) {
               var1 = 46;
            }
            break;
         case 2159:
            if (var0.equals("CR")) {
               var1 = 47;
            }
            break;
         case 2162:
            if (var0.equals("CU")) {
               var1 = 48;
            }
            break;
         case 2163:
            if (var0.equals("CV")) {
               var1 = 49;
            }
            break;
         case 2164:
            if (var0.equals("CW")) {
               var1 = 50;
            }
            break;
         case 2165:
            if (var0.equals("CX")) {
               var1 = 51;
            }
            break;
         case 2166:
            if (var0.equals("CY")) {
               var1 = 52;
            }
            break;
         case 2167:
            if (var0.equals("CZ")) {
               var1 = 53;
            }
            break;
         case 2177:
            if (var0.equals("DE")) {
               var1 = 54;
            }
            break;
         case 2182:
            if (var0.equals("DJ")) {
               var1 = 55;
            }
            break;
         case 2183:
            if (var0.equals("DK")) {
               var1 = 56;
            }
            break;
         case 2185:
            if (var0.equals("DM")) {
               var1 = 57;
            }
            break;
         case 2187:
            if (var0.equals("DO")) {
               var1 = 58;
            }
            break;
         case 2198:
            if (var0.equals("DZ")) {
               var1 = 59;
            }
            break;
         case 2206:
            if (var0.equals("EC")) {
               var1 = 60;
            }
            break;
         case 2208:
            if (var0.equals("EE")) {
               var1 = 61;
            }
            break;
         case 2210:
            if (var0.equals("EG")) {
               var1 = 62;
            }
            break;
         case 2221:
            if (var0.equals("ER")) {
               var1 = 63;
            }
            break;
         case 2222:
            if (var0.equals("ES")) {
               var1 = 64;
            }
            break;
         case 2223:
            if (var0.equals("ET")) {
               var1 = 65;
            }
            break;
         case 2243:
            if (var0.equals("FI")) {
               var1 = 66;
            }
            break;
         case 2244:
            if (var0.equals("FJ")) {
               var1 = 67;
            }
            break;
         case 2245:
            if (var0.equals("FK")) {
               var1 = 68;
            }
            break;
         case 2247:
            if (var0.equals("FM")) {
               var1 = 69;
            }
            break;
         case 2249:
            if (var0.equals("FO")) {
               var1 = 70;
            }
            break;
         case 2252:
            if (var0.equals("FR")) {
               var1 = 71;
            }
            break;
         case 2266:
            if (var0.equals("GA")) {
               var1 = 72;
            }
            break;
         case 2267:
            if (var0.equals("GB")) {
               var1 = 73;
            }
            break;
         case 2269:
            if (var0.equals("GD")) {
               var1 = 74;
            }
            break;
         case 2270:
            if (var0.equals("GE")) {
               var1 = 75;
            }
            break;
         case 2271:
            if (var0.equals("GF")) {
               var1 = 76;
            }
            break;
         case 2272:
            if (var0.equals("GG")) {
               var1 = 77;
            }
            break;
         case 2273:
            if (var0.equals("GH")) {
               var1 = 78;
            }
            break;
         case 2274:
            if (var0.equals("GI")) {
               var1 = 79;
            }
            break;
         case 2277:
            if (var0.equals("GL")) {
               var1 = 80;
            }
            break;
         case 2278:
            if (var0.equals("GM")) {
               var1 = 81;
            }
            break;
         case 2279:
            if (var0.equals("GN")) {
               var1 = 82;
            }
            break;
         case 2281:
            if (var0.equals("GP")) {
               var1 = 83;
            }
            break;
         case 2282:
            if (var0.equals("GQ")) {
               var1 = 84;
            }
            break;
         case 2283:
            if (var0.equals("GR")) {
               var1 = 85;
            }
            break;
         case 2285:
            if (var0.equals("GT")) {
               var1 = 86;
            }
            break;
         case 2286:
            if (var0.equals("GU")) {
               var1 = 87;
            }
            break;
         case 2288:
            if (var0.equals("GW")) {
               var1 = 88;
            }
            break;
         case 2290:
            if (var0.equals("GY")) {
               var1 = 89;
            }
            break;
         case 2307:
            if (var0.equals("HK")) {
               var1 = 90;
            }
            break;
         case 2310:
            if (var0.equals("HN")) {
               var1 = 91;
            }
            break;
         case 2314:
            if (var0.equals("HR")) {
               var1 = 92;
            }
            break;
         case 2316:
            if (var0.equals("HT")) {
               var1 = 93;
            }
            break;
         case 2317:
            if (var0.equals("HU")) {
               var1 = 94;
            }
            break;
         case 2331:
            if (var0.equals("ID")) {
               var1 = 95;
            }
            break;
         case 2332:
            if (var0.equals("IE")) {
               var1 = 96;
            }
            break;
         case 2339:
            if (var0.equals("IL")) {
               var1 = 97;
            }
            break;
         case 2340:
            if (var0.equals("IM")) {
               var1 = 98;
            }
            break;
         case 2341:
            if (var0.equals("IN")) {
               var1 = 99;
            }
            break;
         case 2342:
            if (var0.equals("IO")) {
               var1 = 100;
            }
            break;
         case 2344:
            if (var0.equals("IQ")) {
               var1 = 101;
            }
            break;
         case 2345:
            if (var0.equals("IR")) {
               var1 = 102;
            }
            break;
         case 2346:
            if (var0.equals("IS")) {
               var1 = 103;
            }
            break;
         case 2347:
            if (var0.equals("IT")) {
               var1 = 104;
            }
            break;
         case 2363:
            if (var0.equals("JE")) {
               var1 = 105;
            }
            break;
         case 2371:
            if (var0.equals("JM")) {
               var1 = 106;
            }
            break;
         case 2373:
            if (var0.equals("JO")) {
               var1 = 107;
            }
            break;
         case 2374:
            if (var0.equals("JP")) {
               var1 = 108;
            }
            break;
         case 2394:
            if (var0.equals("KE")) {
               var1 = 109;
            }
            break;
         case 2396:
            if (var0.equals("KG")) {
               var1 = 110;
            }
            break;
         case 2397:
            if (var0.equals("KH")) {
               var1 = 111;
            }
            break;
         case 2398:
            if (var0.equals("KI")) {
               var1 = 112;
            }
            break;
         case 2402:
            if (var0.equals("KM")) {
               var1 = 113;
            }
            break;
         case 2405:
            if (var0.equals("KP")) {
               var1 = 114;
            }
            break;
         case 2407:
            if (var0.equals("KR")) {
               var1 = 115;
            }
            break;
         case 2412:
            if (var0.equals("KW")) {
               var1 = 116;
            }
            break;
         case 2414:
            if (var0.equals("KY")) {
               var1 = 117;
            }
            break;
         case 2415:
            if (var0.equals("KZ")) {
               var1 = 118;
            }
            break;
         case 2421:
            if (var0.equals("LA")) {
               var1 = 119;
            }
            break;
         case 2422:
            if (var0.equals("LB")) {
               var1 = 120;
            }
            break;
         case 2423:
            if (var0.equals("LC")) {
               var1 = 121;
            }
            break;
         case 2429:
            if (var0.equals("LI")) {
               var1 = 122;
            }
            break;
         case 2431:
            if (var0.equals("LK")) {
               var1 = 123;
            }
            break;
         case 2438:
            if (var0.equals("LR")) {
               var1 = 124;
            }
            break;
         case 2439:
            if (var0.equals("LS")) {
               var1 = 125;
            }
            break;
         case 2440:
            if (var0.equals("LT")) {
               var1 = 126;
            }
            break;
         case 2441:
            if (var0.equals("LU")) {
               var1 = 127;
            }
            break;
         case 2442:
            if (var0.equals("LV")) {
               var1 = 128;
            }
            break;
         case 2445:
            if (var0.equals("LY")) {
               var1 = 129;
            }
            break;
         case 2452:
            if (var0.equals("MA")) {
               var1 = 130;
            }
            break;
         case 2454:
            if (var0.equals("MC")) {
               var1 = 131;
            }
            break;
         case 2455:
            if (var0.equals("MD")) {
               var1 = 132;
            }
            break;
         case 2456:
            if (var0.equals("ME")) {
               var1 = 133;
            }
            break;
         case 2457:
            if (var0.equals("MF")) {
               var1 = 134;
            }
            break;
         case 2458:
            if (var0.equals("MG")) {
               var1 = 135;
            }
            break;
         case 2459:
            if (var0.equals("MH")) {
               var1 = 136;
            }
            break;
         case 2462:
            if (var0.equals("MK")) {
               var1 = 137;
            }
            break;
         case 2463:
            if (var0.equals("ML")) {
               var1 = 138;
            }
            break;
         case 2464:
            if (var0.equals("MM")) {
               var1 = 139;
            }
            break;
         case 2465:
            if (var0.equals("MN")) {
               var1 = 140;
            }
            break;
         case 2466:
            if (var0.equals("MO")) {
               var1 = 141;
            }
            break;
         case 2467:
            if (var0.equals("MP")) {
               var1 = 142;
            }
            break;
         case 2468:
            if (var0.equals("MQ")) {
               var1 = 143;
            }
            break;
         case 2469:
            if (var0.equals("MR")) {
               var1 = 144;
            }
            break;
         case 2470:
            if (var0.equals("MS")) {
               var1 = 145;
            }
            break;
         case 2471:
            if (var0.equals("MT")) {
               var1 = 146;
            }
            break;
         case 2472:
            if (var0.equals("MU")) {
               var1 = 147;
            }
            break;
         case 2473:
            if (var0.equals("MV")) {
               var1 = 148;
            }
            break;
         case 2474:
            if (var0.equals("MW")) {
               var1 = 149;
            }
            break;
         case 2475:
            if (var0.equals("MX")) {
               var1 = 150;
            }
            break;
         case 2476:
            if (var0.equals("MY")) {
               var1 = 151;
            }
            break;
         case 2477:
            if (var0.equals("MZ")) {
               var1 = 152;
            }
            break;
         case 2483:
            if (var0.equals("NA")) {
               var1 = 153;
            }
            break;
         case 2485:
            if (var0.equals("NC")) {
               var1 = 154;
            }
            break;
         case 2487:
            if (var0.equals("NE")) {
               var1 = 155;
            }
            break;
         case 2489:
            if (var0.equals("NG")) {
               var1 = 156;
            }
            break;
         case 2491:
            if (var0.equals("NI")) {
               var1 = 157;
            }
            break;
         case 2494:
            if (var0.equals("NL")) {
               var1 = 158;
            }
            break;
         case 2497:
            if (var0.equals("NO")) {
               var1 = 159;
            }
            break;
         case 2498:
            if (var0.equals("NP")) {
               var1 = 160;
            }
            break;
         case 2500:
            if (var0.equals("NR")) {
               var1 = 161;
            }
            break;
         case 2503:
            if (var0.equals("NU")) {
               var1 = 162;
            }
            break;
         case 2508:
            if (var0.equals("NZ")) {
               var1 = 163;
            }
            break;
         case 2526:
            if (var0.equals("OM")) {
               var1 = 164;
            }
            break;
         case 2545:
            if (var0.equals("PA")) {
               var1 = 165;
            }
            break;
         case 2549:
            if (var0.equals("PE")) {
               var1 = 166;
            }
            break;
         case 2550:
            if (var0.equals("PF")) {
               var1 = 167;
            }
            break;
         case 2551:
            if (var0.equals("PG")) {
               var1 = 168;
            }
            break;
         case 2552:
            if (var0.equals("PH")) {
               var1 = 169;
            }
            break;
         case 2555:
            if (var0.equals("PK")) {
               var1 = 170;
            }
            break;
         case 2556:
            if (var0.equals("PL")) {
               var1 = 171;
            }
            break;
         case 2557:
            if (var0.equals("PM")) {
               var1 = 172;
            }
            break;
         case 2562:
            if (var0.equals("PR")) {
               var1 = 173;
            }
            break;
         case 2563:
            if (var0.equals("PS")) {
               var1 = 174;
            }
            break;
         case 2564:
            if (var0.equals("PT")) {
               var1 = 175;
            }
            break;
         case 2567:
            if (var0.equals("PW")) {
               var1 = 176;
            }
            break;
         case 2569:
            if (var0.equals("PY")) {
               var1 = 177;
            }
            break;
         case 2576:
            if (var0.equals("QA")) {
               var1 = 178;
            }
            break;
         case 2611:
            if (var0.equals("RE")) {
               var1 = 179;
            }
            break;
         case 2621:
            if (var0.equals("RO")) {
               var1 = 180;
            }
            break;
         case 2625:
            if (var0.equals("RS")) {
               var1 = 181;
            }
            break;
         case 2627:
            if (var0.equals("RU")) {
               var1 = 182;
            }
            break;
         case 2629:
            if (var0.equals("RW")) {
               var1 = 183;
            }
            break;
         case 2638:
            if (var0.equals("SA")) {
               var1 = 184;
            }
            break;
         case 2639:
            if (var0.equals("SB")) {
               var1 = 185;
            }
            break;
         case 2640:
            if (var0.equals("SC")) {
               var1 = 186;
            }
            break;
         case 2641:
            if (var0.equals("SD")) {
               var1 = 187;
            }
            break;
         case 2642:
            if (var0.equals("SE")) {
               var1 = 188;
            }
            break;
         case 2644:
            if (var0.equals("SG")) {
               var1 = 189;
            }
            break;
         case 2645:
            if (var0.equals("SH")) {
               var1 = 190;
            }
            break;
         case 2646:
            if (var0.equals("SI")) {
               var1 = 191;
            }
            break;
         case 2647:
            if (var0.equals("SJ")) {
               var1 = 192;
            }
            break;
         case 2648:
            if (var0.equals("SK")) {
               var1 = 193;
            }
            break;
         case 2649:
            if (var0.equals("SL")) {
               var1 = 194;
            }
            break;
         case 2650:
            if (var0.equals("SM")) {
               var1 = 195;
            }
            break;
         case 2651:
            if (var0.equals("SN")) {
               var1 = 196;
            }
            break;
         case 2652:
            if (var0.equals("SO")) {
               var1 = 197;
            }
            break;
         case 2655:
            if (var0.equals("SR")) {
               var1 = 198;
            }
            break;
         case 2656:
            if (var0.equals("SS")) {
               var1 = 199;
            }
            break;
         case 2657:
            if (var0.equals("ST")) {
               var1 = 200;
            }
            break;
         case 2659:
            if (var0.equals("SV")) {
               var1 = 201;
            }
            break;
         case 2661:
            if (var0.equals("SX")) {
               var1 = 202;
            }
            break;
         case 2662:
            if (var0.equals("SY")) {
               var1 = 203;
            }
            break;
         case 2663:
            if (var0.equals("SZ")) {
               var1 = 204;
            }
            break;
         case 2671:
            if (var0.equals("TC")) {
               var1 = 205;
            }
            break;
         case 2672:
            if (var0.equals("TD")) {
               var1 = 206;
            }
            break;
         case 2675:
            if (var0.equals("TG")) {
               var1 = 207;
            }
            break;
         case 2676:
            if (var0.equals("TH")) {
               var1 = 208;
            }
            break;
         case 2678:
            if (var0.equals("TJ")) {
               var1 = 209;
            }
            break;
         case 2680:
            if (var0.equals("TL")) {
               var1 = 210;
            }
            break;
         case 2681:
            if (var0.equals("TM")) {
               var1 = 211;
            }
            break;
         case 2682:
            if (var0.equals("TN")) {
               var1 = 212;
            }
            break;
         case 2683:
            if (var0.equals("TO")) {
               var1 = 213;
            }
            break;
         case 2686:
            if (var0.equals("TR")) {
               var1 = 214;
            }
            break;
         case 2688:
            if (var0.equals("TT")) {
               var1 = 215;
            }
            break;
         case 2690:
            if (var0.equals("TV")) {
               var1 = 216;
            }
            break;
         case 2691:
            if (var0.equals("TW")) {
               var1 = 217;
            }
            break;
         case 2694:
            if (var0.equals("TZ")) {
               var1 = 218;
            }
            break;
         case 2700:
            if (var0.equals("UA")) {
               var1 = 219;
            }
            break;
         case 2706:
            if (var0.equals("UG")) {
               var1 = 220;
            }
            break;
         case 2718:
            if (var0.equals("US")) {
               var1 = 221;
            }
            break;
         case 2724:
            if (var0.equals("UY")) {
               var1 = 222;
            }
            break;
         case 2725:
            if (var0.equals("UZ")) {
               var1 = 223;
            }
            break;
         case 2733:
            if (var0.equals("VC")) {
               var1 = 224;
            }
            break;
         case 2735:
            if (var0.equals("VE")) {
               var1 = 225;
            }
            break;
         case 2737:
            if (var0.equals("VG")) {
               var1 = 226;
            }
            break;
         case 2739:
            if (var0.equals("VI")) {
               var1 = 227;
            }
            break;
         case 2744:
            if (var0.equals("VN")) {
               var1 = 228;
            }
            break;
         case 2751:
            if (var0.equals("VU")) {
               var1 = 229;
            }
            break;
         case 2767:
            if (var0.equals("WF")) {
               var1 = 230;
            }
            break;
         case 2780:
            if (var0.equals("WS")) {
               var1 = 231;
            }
            break;
         case 2803:
            if (var0.equals("XK")) {
               var1 = 232;
            }
            break;
         case 2828:
            if (var0.equals("YE")) {
               var1 = 233;
            }
            break;
         case 2843:
            if (var0.equals("YT")) {
               var1 = 234;
            }
            break;
         case 2855:
            if (var0.equals("ZA")) {
               var1 = 235;
            }
            break;
         case 2867:
            if (var0.equals("ZM")) {
               var1 = 236;
            }
            break;
         case 2877:
            if (var0.equals("ZW")) {
               var1 = 237;
            }
      }

      switch (var1) {
         case 0:
         case 26:
         case 80:
         case 121:
            return new int[]{1, 2, 0, 0, 2, 2};
         case 1:
            return new int[]{1, 4, 4, 4, 3, 2};
         case 2:
         case 93:
         case 155:
         case 187:
         case 196:
         case 206:
         case 225:
         case 233:
            return new int[]{4, 4, 4, 4, 2, 2};
         case 3:
            return new int[]{2, 3, 1, 2, 2, 2};
         case 4:
         case 25:
         case 51:
         case 57:
         case 74:
         case 145:
         case 224:
            return new int[]{1, 2, 2, 2, 2, 2};
         case 5:
         case 16:
         case 117:
            return new int[]{1, 2, 0, 1, 2, 2};
         case 6:
            return new int[]{2, 3, 2, 4, 2, 2};
         case 7:
         case 44:
            return new int[]{3, 4, 3, 2, 2, 2};
         case 8:
         case 63:
         case 100:
         case 162:
         case 190:
         case 199:
         case 216:
            return new int[]{4, 2, 2, 2, 2, 2};
         case 9:
            return new int[]{2, 4, 1, 1, 2, 2};
         case 10:
            return new int[]{2, 2, 2, 3, 2, 2};
         case 11:
         case 40:
         case 103:
         case 188:
         case 193:
            return new int[]{0, 0, 0, 0, 0, 2};
         case 12:
            return new int[]{0, 1, 0, 1, 2, 2};
         case 13:
         case 87:
            return new int[]{1, 2, 4, 4, 2, 2};
         case 14:
         case 79:
         case 122:
         case 142:
         case 172:
         case 192:
         case 195:
            return new int[]{0, 2, 2, 2, 2, 2};
         case 15:
         case 154:
            return new int[]{3, 2, 4, 4, 2, 2};
         case 17:
         case 70:
         case 77:
            return new int[]{0, 2, 0, 0, 2, 2};
         case 18:
         case 151:
            return new int[]{2, 1, 3, 3, 2, 2};
         case 19:
            return new int[]{0, 0, 3, 3, 2, 2};
         case 20:
            return new int[]{4, 3, 4, 3, 2, 2};
         case 21:
         case 53:
         case 191:
            return new int[]{0, 0, 0, 0, 1, 2};
         case 22:
            return new int[]{1, 2, 2, 4, 4, 2};
         case 23:
         case 59:
         case 203:
         case 210:
            return new int[]{4, 3, 4, 4, 2, 2};
         case 24:
            return new int[]{4, 4, 3, 4, 2, 2};
         case 27:
            return new int[]{3, 2, 1, 1, 2, 2};
         case 28:
            return new int[]{1, 3, 3, 2, 2, 2};
         case 29:
            return new int[]{1, 2, 2, 0, 2, 2};
         case 30:
         case 198:
            return new int[]{2, 3, 2, 2, 2, 2};
         case 31:
            return new int[]{4, 2, 2, 3, 2, 2};
         case 32:
            return new int[]{3, 1, 3, 2, 2, 2};
         case 33:
         case 89:
            return new int[]{3, 4, 1, 0, 2, 2};
         case 34:
            return new int[]{0, 1, 1, 3, 2, 2};
         case 35:
            return new int[]{2, 4, 2, 2, 2, 2};
         case 36:
            return new int[]{0, 2, 1, 2, 4, 1};
         case 37:
            return new int[]{4, 2, 3, 1, 2, 2};
         case 38:
            return new int[]{4, 2, 3, 2, 2, 2};
         case 39:
         case 150:
            return new int[]{2, 4, 3, 4, 2, 2};
         case 41:
            return new int[]{3, 3, 3, 4, 2, 2};
         case 42:
            return new int[]{2, 2, 2, 1, 2, 2};
         case 43:
         case 171:
         case 221:
            return new int[]{1, 1, 2, 2, 3, 2};
         case 45:
            return new int[]{2, 0, 2, 2, 3, 1};
         case 46:
            return new int[]{2, 2, 4, 2, 2, 2};
         case 47:
            return new int[]{2, 2, 4, 4, 2, 2};
         case 48:
         case 168:
            return new int[]{4, 4, 3, 2, 2, 2};
         case 49:
            return new int[]{2, 3, 1, 0, 2, 2};
         case 50:
            return new int[]{2, 2, 0, 0, 2, 2};
         case 52:
            return new int[]{1, 0, 0, 0, 1, 2};
         case 54:
            return new int[]{0, 0, 2, 2, 1, 2};
         case 55:
            return new int[]{4, 1, 4, 4, 2, 2};
         case 56:
            return new int[]{0, 0, 1, 0, 0, 2};
         case 58:
         case 106:
            return new int[]{3, 4, 4, 4, 2, 2};
         case 60:
            return new int[]{2, 4, 2, 1, 2, 2};
         case 61:
         case 126:
         case 128:
         case 146:
            return new int[]{0, 0, 0, 0, 2, 2};
         case 62:
            return new int[]{3, 4, 2, 3, 2, 2};
         case 64:
         case 96:
            return new int[]{0, 1, 1, 1, 2, 2};
         case 65:
            return new int[]{4, 4, 3, 1, 2, 2};
         case 66:
            return new int[]{0, 0, 0, 1, 0, 2};
         case 67:
            return new int[]{3, 1, 3, 3, 2, 2};
         case 68:
         case 114:
         case 130:
         case 152:
         case 200:
            return new int[]{3, 2, 2, 2, 2, 2};
         case 69:
            return new int[]{3, 2, 4, 2, 2, 2};
         case 71:
            return new int[]{1, 1, 2, 1, 1, 1};
         case 72:
            return new int[]{2, 3, 1, 1, 2, 2};
         case 73:
            return new int[]{0, 0, 1, 1, 2, 3};
         case 75:
            return new int[]{1, 1, 1, 3, 2, 2};
         case 76:
         case 83:
         case 143:
            return new int[]{2, 1, 2, 3, 2, 2};
         case 78:
            return new int[]{3, 2, 3, 2, 2, 2};
         case 81:
         case 230:
            return new int[]{4, 2, 2, 4, 2, 2};
         case 82:
            return new int[]{4, 3, 4, 2, 2, 2};
         case 84:
            return new int[]{4, 2, 3, 4, 2, 2};
         case 85:
         case 92:
         case 132:
         case 137:
         case 181:
            return new int[]{1, 0, 0, 0, 2, 2};
         case 86:
            return new int[]{2, 3, 2, 1, 2, 2};
         case 88:
         case 218:
            return new int[]{3, 4, 3, 3, 2, 2};
         case 90:
            return new int[]{0, 1, 2, 3, 2, 0};
         case 91:
         case 170:
         case 197:
            return new int[]{3, 2, 3, 3, 2, 2};
         case 94:
            return new int[]{0, 0, 0, 1, 3, 2};
         case 95:
            return new int[]{3, 2, 3, 3, 3, 2};
         case 97:
            return new int[]{1, 1, 2, 3, 4, 2};
         case 98:
            return new int[]{0, 2, 0, 1, 2, 2};
         case 99:
            return new int[]{1, 1, 3, 2, 4, 3};
         case 101:
         case 220:
            return new int[]{3, 3, 3, 3, 2, 2};
         case 102:
            return new int[]{3, 0, 1, 1, 3, 0};
         case 104:
            return new int[]{0, 1, 0, 1, 1, 2};
         case 105:
            return new int[]{3, 2, 1, 2, 2, 2};
         case 107:
         case 133:
            return new int[]{1, 0, 0, 1, 2, 2};
         case 108:
            return new int[]{0, 1, 0, 1, 1, 1};
         case 109:
            return new int[]{3, 3, 2, 2, 2, 2};
         case 110:
            return new int[]{2, 1, 1, 1, 2, 2};
         case 111:
            return new int[]{1, 1, 4, 2, 2, 2};
         case 112:
         case 113:
         case 129:
         case 185:
            return new int[]{4, 2, 4, 3, 2, 2};
         case 115:
            return new int[]{0, 0, 1, 3, 4, 4};
         case 116:
            return new int[]{1, 1, 0, 0, 0, 2};
         case 118:
            return new int[]{1, 1, 2, 2, 2, 2};
         case 119:
         case 222:
            return new int[]{2, 2, 1, 2, 2, 2};
         case 120:
            return new int[]{3, 2, 1, 4, 2, 2};
         case 123:
            return new int[]{3, 1, 3, 4, 4, 2};
         case 124:
            return new int[]{3, 4, 4, 3, 2, 2};
         case 125:
            return new int[]{3, 3, 4, 3, 2, 2};
         case 127:
            return new int[]{1, 0, 2, 2, 2, 2};
         case 131:
            return new int[]{0, 2, 2, 0, 2, 2};
         case 134:
            return new int[]{1, 2, 1, 0, 2, 2};
         case 135:
            return new int[]{3, 4, 2, 2, 2, 2};
         case 136:
            return new int[]{3, 2, 2, 4, 2, 2};
         case 138:
            return new int[]{4, 3, 3, 1, 2, 2};
         case 139:
            return new int[]{2, 4, 3, 3, 2, 2};
         case 140:
            return new int[]{2, 0, 1, 2, 2, 2};
         case 141:
            return new int[]{0, 2, 4, 4, 2, 2};
         case 144:
            return new int[]{4, 1, 3, 4, 2, 2};
         case 147:
            return new int[]{3, 1, 1, 2, 2, 2};
         case 148:
            return new int[]{3, 4, 1, 4, 2, 2};
         case 149:
            return new int[]{4, 2, 1, 0, 2, 2};
         case 153:
            return new int[]{4, 3, 2, 2, 2, 2};
         case 156:
            return new int[]{3, 4, 1, 1, 2, 2};
         case 157:
            return new int[]{2, 3, 4, 3, 2, 2};
         case 158:
            return new int[]{0, 0, 3, 2, 0, 4};
         case 159:
            return new int[]{0, 0, 2, 0, 0, 2};
         case 160:
            return new int[]{2, 1, 4, 3, 2, 2};
         case 161:
            return new int[]{3, 2, 2, 0, 2, 2};
         case 163:
            return new int[]{1, 0, 1, 2, 4, 2};
         case 164:
            return new int[]{2, 3, 1, 3, 4, 2};
         case 165:
            return new int[]{1, 3, 3, 3, 2, 2};
         case 166:
            return new int[]{2, 3, 4, 4, 4, 2};
         case 167:
            return new int[]{2, 3, 3, 1, 2, 2};
         case 169:
            return new int[]{2, 2, 3, 3, 3, 2};
         case 173:
            return new int[]{2, 3, 2, 2, 3, 3};
         case 174:
            return new int[]{3, 4, 1, 2, 2, 2};
         case 175:
            return new int[]{0, 1, 0, 0, 2, 2};
         case 176:
            return new int[]{2, 2, 4, 1, 2, 2};
         case 177:
            return new int[]{2, 2, 3, 2, 2, 2};
         case 178:
            return new int[]{2, 4, 2, 4, 4, 2};
         case 179:
            return new int[]{1, 1, 1, 2, 2, 2};
         case 180:
            return new int[]{0, 0, 1, 1, 1, 2};
         case 182:
            return new int[]{0, 0, 0, 1, 2, 2};
         case 183:
            return new int[]{3, 4, 3, 0, 2, 2};
         case 184:
         case 212:
         case 226:
            return new int[]{2, 2, 1, 1, 2, 2};
         case 186:
            return new int[]{4, 3, 0, 2, 2, 2};
         case 189:
            return new int[]{1, 1, 2, 3, 1, 4};
         case 194:
            return new int[]{4, 3, 4, 1, 2, 2};
         case 201:
            return new int[]{2, 2, 3, 3, 2, 2};
         case 202:
         case 205:
            return new int[]{2, 2, 1, 0, 2, 2};
         case 204:
            return new int[]{4, 3, 2, 4, 2, 2};
         case 207:
            return new int[]{3, 3, 2, 0, 2, 2};
         case 208:
            return new int[]{0, 3, 2, 3, 3, 0};
         case 209:
            return new int[]{4, 2, 4, 4, 2, 2};
         case 211:
            return new int[]{4, 2, 4, 2, 2, 2};
         case 213:
            return new int[]{4, 2, 3, 3, 2, 2};
         case 214:
            return new int[]{1, 1, 0, 1, 2, 2};
         case 215:
            return new int[]{1, 4, 1, 1, 2, 2};
         case 217:
            return new int[]{0, 0, 0, 0, 0, 0};
         case 219:
            return new int[]{0, 3, 1, 1, 2, 2};
         case 223:
            return new int[]{2, 2, 3, 4, 2, 2};
         case 227:
            return new int[]{1, 2, 1, 3, 2, 2};
         case 228:
            return new int[]{0, 3, 3, 4, 2, 2};
         case 229:
            return new int[]{4, 2, 2, 1, 2, 2};
         case 231:
            return new int[]{3, 1, 2, 1, 2, 2};
         case 232:
            return new int[]{1, 1, 1, 1, 2, 2};
         case 234:
            return new int[]{4, 1, 1, 1, 2, 2};
         case 235:
            return new int[]{3, 3, 1, 1, 1, 2};
         case 236:
            return new int[]{3, 3, 4, 2, 2, 2};
         case 237:
            return new int[]{3, 2, 4, 3, 2, 2};
         default:
            return new int[]{2, 2, 2, 2, 2, 2};
      }
   }

   private long getInitialBitrateEstimateForNetworkType(int var1) {
      Long var3 = this.initialBitrateEstimates.get(var1);
      Long var2 = var3;
      if (var3 == null) {
         var2 = this.initialBitrateEstimates.get(0);
      }

      var3 = var2;
      if (var2 == null) {
         var3 = 1000000L;
      }

      return var3;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static DefaultBandwidthMeter getSingletonInstance(Context var0) {
      Class<DefaultBandwidthMeter> var1 = DefaultBandwidthMeter.class;
      synchronized (var1){} // $VF: monitorenter 

      try {
         if (singletonInstance == null) {
            DefaultBandwidthMeter.Builder var2 = new DefaultBandwidthMeter.Builder(var0);
            singletonInstance = var2.build();
         }

         var5 = singletonInstance;
      } finally {
         // $VF: monitorexit
      }

      return var5;
   }

   private static boolean isTransferAtFullNetworkSpeed(DataSpec var0, boolean var1) {
      if (var1 && !var0.isFlagSet(8)) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   private void maybeNotifyBandwidthSample(int var1, long var2, long var4) {
      if (var1 != 0 || var2 != 0L || var4 != this.lastReportedBitrateEstimate) {
         this.lastReportedBitrateEstimate = var4;
         this.eventDispatcher.bandwidthSample(var1, var2, var4);
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void onNetworkTypeChanged(int var1) {
      synchronized (this){} // $VF: monitorenter 

      Throwable var10000;
      label359: {
         int var2;
         try {
            var2 = this.networkType;
         } catch (Throwable var48) {
            var10000 = var48;
            boolean var10001 = false;
            break label359;
         }

         if (var2 != 0) {
            boolean var3;
            try {
               var3 = this.resetOnNetworkTypeChange;
            } catch (Throwable var47) {
               var10000 = var47;
               boolean var50 = false;
               break label359;
            }

            if (!var3) {
               // $VF: monitorexit
               return;
            }
         }

         try {
            if (this.networkTypeOverrideSet) {
               var1 = this.networkTypeOverride;
            }
         } catch (Throwable var46) {
            var10000 = var46;
            boolean var51 = false;
            break label359;
         }

         if (var2 == var1) {
            // $VF: monitorexit
            return;
         }

         try {
            this.networkType = var1;
         } catch (Throwable var45) {
            var10000 = var45;
            boolean var52 = false;
            break label359;
         }

         if (var1 == 1 || var1 == 0 || var1 == 8) {
            // $VF: monitorexit
            return;
         }

         long var4;
         label329: {
            try {
               this.bitrateEstimate = this.getInitialBitrateEstimateForNetworkType(var1);
               var4 = this.clock.elapsedRealtime();
               if (this.streamCount > 0) {
                  var1 = (int)(var4 - this.sampleStartTimeMs);
                  break label329;
               }
            } catch (Throwable var44) {
               var10000 = var44;
               boolean var53 = false;
               break label359;
            }

            var1 = 0;
         }

         try {
            this.maybeNotifyBandwidthSample(var1, this.sampleBytesTransferred, this.bitrateEstimate);
            this.sampleStartTimeMs = var4;
            this.sampleBytesTransferred = 0L;
            this.totalBytesTransferred = 0L;
            this.totalElapsedTimeMs = 0L;
            this.slidingPercentile.reset();
         } catch (Throwable var43) {
            var10000 = var43;
            boolean var54 = false;
            break label359;
         }

         // $VF: monitorexit
         return;
      }

      Throwable var6 = var10000;
      // $VF: monitorexit
      throw var6;
   }

   public void addEventListener(Handler var1, EventListener var2) {
      Assertions.checkNotNull(var1);
      Assertions.checkNotNull(var2);
      this.eventDispatcher.addListener(var1, var2);
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public long getBitrateEstimate() {
      synchronized (this){} // $VF: monitorenter 

      long var1;
      try {
         var1 = this.bitrateEstimate;
      } finally {
         // $VF: monitorexit
      }

      return var1;
   }

   public TransferListener getTransferListener() {
      return this;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void onBytesTransferred(DataSource var1, DataSpec var2, boolean var3, int var4) {
      synchronized (this){} // $VF: monitorenter 

      Throwable var10000;
      label60: {
         try {
            var3 = isTransferAtFullNetworkSpeed(var2, var3);
         } catch (Throwable var10) {
            var10000 = var10;
            boolean var10001 = false;
            break label60;
         }

         if (!var3) {
            // $VF: monitorexit
            return;
         }

         try {
            this.sampleBytesTransferred += (long)var4;
         } catch (Throwable var9) {
            var10000 = var9;
            boolean var13 = false;
            break label60;
         }

         // $VF: monitorexit
         return;
      }

      Throwable var11 = var10000;
      // $VF: monitorexit
      throw var11;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void onTransferEnd(DataSource var1, DataSpec var2, boolean var3) {
      synchronized (this){} // $VF: monitorenter 

      label363: {
         Throwable var10000;
         label367: {
            try {
               var3 = isTransferAtFullNetworkSpeed(var2, var3);
            } catch (Throwable var67) {
               var10000 = var67;
               boolean var10001 = false;
               break label367;
            }

            if (!var3) {
               // $VF: monitorexit
               return;
            }

            label357: {
               label356: {
                  try {
                     if (this.streamCount > 0) {
                        break label356;
                     }
                  } catch (Throwable var66) {
                     var10000 = var66;
                     boolean var71 = false;
                     break label367;
                  }

                  var3 = false;
                  break label357;
               }

               var3 = true;
            }

            int var5;
            long var6;
            long var8;
            try {
               Assertions.checkState(var3);
               var8 = this.clock.elapsedRealtime();
               var5 = (int)(var8 - this.sampleStartTimeMs);
               this.totalElapsedTimeMs += (long)var5;
               long var10 = this.totalBytesTransferred;
               var6 = this.sampleBytesTransferred;
               this.totalBytesTransferred = var10 + var6;
            } catch (Throwable var65) {
               var10000 = var65;
               boolean var72 = false;
               break label367;
            }

            if (var5 > 0) {
               float var4 = (float)var6 * 8000.0F / (float)var5;

               label343: {
                  try {
                     this.slidingPercentile.addSample((int)Math.sqrt((double)var6), var4);
                     if (this.totalElapsedTimeMs < 2000L && this.totalBytesTransferred < 524288L) {
                        break label343;
                     }
                  } catch (Throwable var64) {
                     var10000 = var64;
                     boolean var73 = false;
                     break label367;
                  }

                  try {
                     this.bitrateEstimate = (long)this.slidingPercentile.getPercentile(0.5F);
                  } catch (Throwable var63) {
                     var10000 = var63;
                     boolean var74 = false;
                     break label367;
                  }
               }

               try {
                  this.maybeNotifyBandwidthSample(var5, this.sampleBytesTransferred, this.bitrateEstimate);
                  this.sampleStartTimeMs = var8;
                  this.sampleBytesTransferred = 0L;
               } catch (Throwable var62) {
                  var10000 = var62;
                  boolean var75 = false;
                  break label367;
               }
            }

            label333:
            try {
               this.streamCount--;
               break label363;
            } catch (Throwable var61) {
               var10000 = var61;
               boolean var76 = false;
               break label333;
            }
         }

         Throwable var68 = var10000;
         // $VF: monitorexit
         throw var68;
      }

      // $VF: monitorexit
   }

   @Override
   public void onTransferInitializing(DataSource var1, DataSpec var2, boolean var3) {
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void onTransferStart(DataSource var1, DataSpec var2, boolean var3) {
      synchronized (this){} // $VF: monitorenter 

      label100: {
         Throwable var10000;
         label104: {
            try {
               var3 = isTransferAtFullNetworkSpeed(var2, var3);
            } catch (Throwable var15) {
               var10000 = var15;
               boolean var10001 = false;
               break label104;
            }

            if (!var3) {
               // $VF: monitorexit
               return;
            }

            try {
               if (this.streamCount == 0) {
                  this.sampleStartTimeMs = this.clock.elapsedRealtime();
               }
            } catch (Throwable var14) {
               var10000 = var14;
               boolean var18 = false;
               break label104;
            }

            label92:
            try {
               this.streamCount++;
               break label100;
            } catch (Throwable var13) {
               var10000 = var13;
               boolean var19 = false;
               break label92;
            }
         }

         Throwable var16 = var10000;
         // $VF: monitorexit
         throw var16;
      }

      // $VF: monitorexit
   }

   public void removeEventListener(EventListener var1) {
      this.eventDispatcher.removeListener(var1);
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void setNetworkTypeOverride(int var1) {
      synchronized (this){} // $VF: monitorenter 

      try {
         this.networkTypeOverride = var1;
         this.networkTypeOverrideSet = true;
         this.onNetworkTypeChanged(var1);
      } finally {
         // $VF: monitorexit
      }
   }

   public static final class Builder {
      private Clock clock;
      private final Context context;
      private Map<Integer, Long> initialBitrateEstimates;
      private boolean resetOnNetworkTypeChange;
      private int slidingWindowMaxWeight;

      public Builder(Context var1) {
         Context var2;
         if (var1 == null) {
            var2 = null;
         } else {
            var2 = var1.getApplicationContext();
         }

         this.context = var2;
         this.initialBitrateEstimates = getInitialBitrateEstimatesForCountry(Util.getCountryCode(var1));
         this.slidingWindowMaxWeight = 2000;
         this.clock = Clock.DEFAULT;
         this.resetOnNetworkTypeChange = true;
      }

      private static Map<Integer, Long> getInitialBitrateEstimatesForCountry(String var0) {
         int[] var2 = DefaultBandwidthMeter.getInitialBitrateCountryGroupAssignment(var0);
         HashMap var1 = new HashMap(8);
         var1.put(0, 1000000L);
         var1.put(2, DefaultBandwidthMeter.DEFAULT_INITIAL_BITRATE_ESTIMATES_WIFI.get(var2[0]));
         var1.put(3, DefaultBandwidthMeter.DEFAULT_INITIAL_BITRATE_ESTIMATES_2G.get(var2[1]));
         var1.put(4, DefaultBandwidthMeter.DEFAULT_INITIAL_BITRATE_ESTIMATES_3G.get(var2[2]));
         var1.put(5, DefaultBandwidthMeter.DEFAULT_INITIAL_BITRATE_ESTIMATES_4G.get(var2[3]));
         var1.put(10, DefaultBandwidthMeter.DEFAULT_INITIAL_BITRATE_ESTIMATES_5G_NSA.get(var2[4]));
         var1.put(9, DefaultBandwidthMeter.DEFAULT_INITIAL_BITRATE_ESTIMATES_5G_SA.get(var2[5]));
         var1.put(7, DefaultBandwidthMeter.DEFAULT_INITIAL_BITRATE_ESTIMATES_WIFI.get(var2[0]));
         return var1;
      }

      public DefaultBandwidthMeter build() {
         return new DefaultBandwidthMeter(this.context, this.initialBitrateEstimates, this.slidingWindowMaxWeight, this.clock, this.resetOnNetworkTypeChange);
      }

      public DefaultBandwidthMeter.Builder setClock(Clock var1) {
         this.clock = var1;
         return this;
      }

      public DefaultBandwidthMeter.Builder setInitialBitrateEstimate(int var1, long var2) {
         this.initialBitrateEstimates.put(var1, var2);
         return this;
      }

      public DefaultBandwidthMeter.Builder setInitialBitrateEstimate(long var1) {
         Iterator var3 = this.initialBitrateEstimates.keySet().iterator();

         while (var3.hasNext()) {
            this.setInitialBitrateEstimate((Integer)var3.next(), var1);
         }

         return this;
      }

      public DefaultBandwidthMeter.Builder setInitialBitrateEstimate(String var1) {
         this.initialBitrateEstimates = getInitialBitrateEstimatesForCountry(Ascii.toUpperCase(var1));
         return this;
      }

      public DefaultBandwidthMeter.Builder setResetOnNetworkTypeChange(boolean var1) {
         this.resetOnNetworkTypeChange = var1;
         return this;
      }

      public DefaultBandwidthMeter.Builder setSlidingWindowMaxWeight(int var1) {
         this.slidingWindowMaxWeight = var1;
         return this;
      }
   }
}
