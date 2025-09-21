package org.jaudiotagger.tag.id3;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TreeSet;
import org.jaudiotagger.tag.datatype.AbstractStringStringValuePair;

public abstract class ID3Frames extends AbstractStringStringValuePair {
   public static final Map<String, String> convertv22Tov23 = new LinkedHashMap<>();
   public static final Map<String, String> convertv23Tov22 = new LinkedHashMap<>();
   public static final Map<String, String> convertv23Tov24 = new LinkedHashMap<>();
   public static final Map<String, String> convertv24Tov23 = new LinkedHashMap<>();
   public static final Map<String, String> forcev22Tov23 = new LinkedHashMap<>();
   public static final Map<String, String> forcev23Tov22 = new LinkedHashMap<>();
   public static final Map<String, String> forcev23Tov24 = new LinkedHashMap<>();
   public static final Map<String, String> forcev24Tov23 = new LinkedHashMap<>();
   protected TreeSet<String> binaryFrames;
   protected TreeSet<String> commonFrames;
   protected TreeSet<String> discardIfFileAlteredFrames;
   protected TreeSet<String> extensionFrames;
   protected TreeSet<String> multipleFrames = new TreeSet<>();
   protected TreeSet<String> supportedFrames;

   static {
      loadID3v22ID3v23Mapping();
      loadID3v23ID3v24Mapping();
   }

   public ID3Frames() {
      this.discardIfFileAlteredFrames = new TreeSet<>();
      this.supportedFrames = new TreeSet<>();
      this.extensionFrames = new TreeSet<>();
      this.commonFrames = new TreeSet<>();
      this.binaryFrames = new TreeSet<>();
   }

   private static void loadID3v22ID3v23Mapping() {
      Map var0 = convertv22Tov23;
      var0.put("TP2", "TPE2");
      var0.put("TAL", "TALB");
      var0.put("TP1", "TPE1");
      var0.put("CRA", "AENC");
      var0.put("TBP", "TBPM");
      var0.put("COM", "COMM");
      var0.put("COM", "COMM");
      var0.put("TCM", "TCOM");
      var0.put("TPE", "TPE3");
      var0.put("TT1", "TIT1");
      var0.put("TCR", "TCOP");
      var0.put("TEN", "TENC");
      var0.put("EQU", "EQUA");
      var0.put("ETC", "ETCO");
      var0.put("TFT", "TFLT");
      var0.put("GEO", "GEOB");
      var0.put("TCO", "TCON");
      var0.put("TSS", "TSSE");
      var0.put("TKE", "TKEY");
      var0.put("IPL", "IPLS");
      var0.put("TRC", "TSRC");
      var0.put("TLA", "TLAN");
      var0.put("TLE", "TLEN");
      var0.put("LNK", "LINK");
      var0.put("TXT", "TEXT");
      var0.put("TMT", "TMED");
      var0.put("MLL", "MLLT");
      var0.put("MCI", "MCDI");
      var0.put("TOA", "TOPE");
      var0.put("TOF", "TOFN");
      var0.put("TOL", "TOLY");
      var0.put("TOT", "TOAL");
      var0.put("TDY", "TDLY");
      var0.put("CNT", "PCNT");
      var0.put("CNT", "PCNT");
      var0.put("POP", "POPM");
      var0.put("TPB", "TPUB");
      var0.put("BUF", "RBUF");
      var0.put("BUF", "RBUF");
      var0.put("RVA", "RVAD");
      var0.put("TP4", "TPE4");
      var0.put("REV", "RVRB");
      var0.put("TPA", "TPOS");
      var0.put("TPS", "TSST");
      var0.put("SLT", "SYLT");
      var0.put("STC", "SYTC");
      var0.put("TDA", "TDAT");
      var0.put("TIM", "TIME");
      var0.put("TT3", "TIT3");
      var0.put("TOR", "TORY");
      var0.put("TRK", "TRCK");
      var0.put("TRD", "TRDA");
      var0.put("TSI", "TSIZ");
      var0.put("TYE", "TYER");
      var0.put("UFI", "UFID");
      var0.put("UFI", "UFID");
      var0.put("ULT", "USLT");
      var0.put("WAR", "WOAR");
      var0.put("WCM", "WCOM");
      var0.put("WCP", "WCOP");
      var0.put("WAF", "WOAF");
      var0.put("WRS", "WORS");
      var0.put("WPAY", "WPAY");
      var0.put("WPB", "WPUB");
      var0.put("WAS", "WOAS");
      var0.put("TXX", "TXXX");
      var0.put("WXX", "WXXX");
      var0.put("TT2", "TIT2");
      var0.put("TCP", "TCMP");
      var0.put("TST", "TSOT");
      var0.put("TSP", "TSOP");
      var0.put("TSA", "TSOA");
      var0.put("TS2", "TSO2");
      var0.put("TSC", "TSOC");

      for (String var3 : var0.keySet()) {
         String var2 = convertv22Tov23.get(var3);
         convertv23Tov22.put(var2, var3);
      }

      var0 = convertv23Tov22;
      var0.put("XSOT", "TST");
      var0.put("XSOP", "TSP");
      var0.put("XSOA", "TSA");
      forcev22Tov23.put("PIC", "APIC");
      forcev23Tov22.put("APIC", "PIC");
   }

   private static void loadID3v23ID3v24Mapping() {
      Map var0 = convertv23Tov24;
      var0.put("XSOT", "TSOT");
      var0.put("XSOP", "TSOP");
      var0.put("XSOA", "TSOA");
      var0 = forcev23Tov24;
      var0.put("RVAD", "RVA2");
      var0.put("EQUA", "EQU2");
      var0.put("IPLS", "TIPL");
      var0.put("TDAT", "TDRC");
      var0.put("TIME", "TDRC");
      var0.put("TORY", "TDOR");
      var0.put("TRDA", "TDRC");
      var0.put("TYER", "TDRC");
      var0.put("TYER", "TDRC");
      var0 = forcev24Tov23;
      var0.put("RVA2", "RVAD");
      var0.put("TIPL", "IPLS");
      var0.put("TMOO", "TXXX");
      var0.put("TDOR", "TORY");
   }

   public TreeSet<String> getSupportedFrames() {
      return this.supportedFrames;
   }

   public boolean isBinary(String var1) {
      return this.binaryFrames.contains(var1);
   }

   public boolean isCommon(String var1) {
      return this.commonFrames.contains(var1);
   }

   public boolean isDiscardIfFileAltered(String var1) {
      return this.discardIfFileAlteredFrames.contains(var1);
   }

   public boolean isExtensionFrames(String var1) {
      return this.extensionFrames.contains(var1);
   }

   public boolean isMultipleAllowed(String var1) {
      return this.multipleFrames.contains(var1);
   }

   public boolean isSupportedFrames(String var1) {
      return this.supportedFrames.contains(var1);
   }
}
