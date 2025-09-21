package org.jaudiotagger.tag.id3;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class ID3v22PreferredFrameOrderComparator implements Comparator<String> {
   private static ID3v22PreferredFrameOrderComparator comparator;
   private static List frameIdsInPreferredOrder;

   static {
      ArrayList var0 = new ArrayList();
      frameIdsInPreferredOrder = var0;
      var0.add("UFI");
      frameIdsInPreferredOrder.add("TT2");
      frameIdsInPreferredOrder.add("TP1");
      frameIdsInPreferredOrder.add("TAL");
      frameIdsInPreferredOrder.add("TOR");
      frameIdsInPreferredOrder.add("TCO");
      frameIdsInPreferredOrder.add("TCM");
      frameIdsInPreferredOrder.add("TPE");
      frameIdsInPreferredOrder.add("TT1");
      frameIdsInPreferredOrder.add("TRK");
      frameIdsInPreferredOrder.add("TYE");
      frameIdsInPreferredOrder.add("TDA");
      frameIdsInPreferredOrder.add("TIM");
      frameIdsInPreferredOrder.add("TBP");
      frameIdsInPreferredOrder.add("TRC");
      frameIdsInPreferredOrder.add("TOR");
      frameIdsInPreferredOrder.add("TP2");
      frameIdsInPreferredOrder.add("TT3");
      frameIdsInPreferredOrder.add("ULT");
      frameIdsInPreferredOrder.add("TXX");
      frameIdsInPreferredOrder.add("WXX");
      frameIdsInPreferredOrder.add("WAR");
      frameIdsInPreferredOrder.add("WCM");
      frameIdsInPreferredOrder.add("WCP");
      frameIdsInPreferredOrder.add("WAF");
      frameIdsInPreferredOrder.add("WRS");
      frameIdsInPreferredOrder.add("WPAY");
      frameIdsInPreferredOrder.add("WPB");
      frameIdsInPreferredOrder.add("WCM");
      frameIdsInPreferredOrder.add("TXT");
      frameIdsInPreferredOrder.add("TMT");
      frameIdsInPreferredOrder.add("IPL");
      frameIdsInPreferredOrder.add("TLA");
      frameIdsInPreferredOrder.add("TST");
      frameIdsInPreferredOrder.add("TDY");
      frameIdsInPreferredOrder.add("CNT");
      frameIdsInPreferredOrder.add("POP");
      frameIdsInPreferredOrder.add("TPB");
      frameIdsInPreferredOrder.add("TS2");
      frameIdsInPreferredOrder.add("TSC");
      frameIdsInPreferredOrder.add("TCP");
      frameIdsInPreferredOrder.add("TST");
      frameIdsInPreferredOrder.add("TSP");
      frameIdsInPreferredOrder.add("TSA");
      frameIdsInPreferredOrder.add("TS2");
      frameIdsInPreferredOrder.add("TSC");
      frameIdsInPreferredOrder.add("COM");
      frameIdsInPreferredOrder.add("TRD");
      frameIdsInPreferredOrder.add("TCR");
      frameIdsInPreferredOrder.add("TEN");
      frameIdsInPreferredOrder.add("EQU");
      frameIdsInPreferredOrder.add("ETC");
      frameIdsInPreferredOrder.add("TFT");
      frameIdsInPreferredOrder.add("TSS");
      frameIdsInPreferredOrder.add("TKE");
      frameIdsInPreferredOrder.add("TLE");
      frameIdsInPreferredOrder.add("LNK");
      frameIdsInPreferredOrder.add("TSI");
      frameIdsInPreferredOrder.add("MLL");
      frameIdsInPreferredOrder.add("TOA");
      frameIdsInPreferredOrder.add("TOF");
      frameIdsInPreferredOrder.add("TOL");
      frameIdsInPreferredOrder.add("TOT");
      frameIdsInPreferredOrder.add("BUF");
      frameIdsInPreferredOrder.add("TP4");
      frameIdsInPreferredOrder.add("REV");
      frameIdsInPreferredOrder.add("TPA");
      frameIdsInPreferredOrder.add("SLT");
      frameIdsInPreferredOrder.add("STC");
      frameIdsInPreferredOrder.add("PIC");
      frameIdsInPreferredOrder.add("MCI");
      frameIdsInPreferredOrder.add("CRA");
      frameIdsInPreferredOrder.add("GEO");
   }

   private ID3v22PreferredFrameOrderComparator() {
   }

   public static ID3v22PreferredFrameOrderComparator getInstanceof() {
      if (comparator == null) {
         comparator = new ID3v22PreferredFrameOrderComparator();
      }

      return comparator;
   }

   public int compare(String var1, String var2) {
      int var5 = frameIdsInPreferredOrder.indexOf(var1);
      int var4 = Integer.MAX_VALUE;
      int var3 = var5;
      if (var5 == -1) {
         var3 = Integer.MAX_VALUE;
      }

      var5 = frameIdsInPreferredOrder.indexOf(var2);
      if (var5 != -1) {
         var4 = var5;
      }

      return var3 == var4 ? var1.compareTo(var2) : var3 - var4;
   }

   @Override
   public boolean equals(Object var1) {
      return var1 instanceof ID3v22PreferredFrameOrderComparator;
   }
}
