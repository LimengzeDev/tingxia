package org.jaudiotagger.tag.reference;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class ISOScript {
   private static Map<String, ISOScript.Script> codeMap = new HashMap<>();
   private static Map<String, ISOScript.Script> descriptionMap;

   static {
      ISOScript.Script[] var4 = ISOScript.Script.values();
      int var2 = var4.length;
      byte var1 = 0;

      for (int var0 = 0; var0 < var2; var0++) {
         ISOScript.Script var3 = var4[var0];
         codeMap.put(var3.code, var3);
      }

      descriptionMap = new HashMap<>();
      ISOScript.Script[] var7 = ISOScript.Script.values();
      var2 = var7.length;

      for (int var5 = var1; var5 < var2; var5++) {
         ISOScript.Script var8 = var7[var5];
         descriptionMap.put(var8.description, var8);
      }
   }

   public static String[] getDescriptionsAsArray() {
      ArrayList var3 = new ArrayList();
      ISOScript.Script[] var2 = ISOScript.Script.values();
      int var1 = var2.length;

      for (int var0 = 0; var0 < var1; var0++) {
         var3.add(var2[var0].description);
      }

      return var3.toArray(new String[0]);
   }

   public static ISOScript.Script getScriptByCode(String var0) {
      return codeMap.get(var0);
   }

   public static ISOScript.Script getScriptByDescription(String var0) {
      return descriptionMap.get(var0);
   }

   public static enum Script {
      ARABIC,
      ARMENIAN,
      AVESTAN,
      BALINESE,
      BATAK,
      BENGALI,
      BLISSYMBOLS,
      BOOK_PAHLAVI,
      BOPOMOFO,
      BRAHMI,
      BRAILLE,
      BUGINESE,
      BUHID,
      CANADIAN_SYLLABICS,
      CARIAN,
      CHAKMA,
      CHAM,
      CHEROKEE,
      CIRTH,
      COPTIC,
      CUNEIFORM_SUMERO_AKKADIAN,
      CYPRIOT,
      CYRILLIC,
      CYRILLIC_OLD_CHURCH_SLAVONIC_VARIANT,
      DESERET,
      DEVANAGARI,
      EGYPTIAN_DEMOTIC,
      EGYPTIAN_HIERATIC,
      EGYPTIAN_HIEROGLYPHS,
      ETHIOPIC,
      GEORGIAN,
      GLAGOLITIC,
      GOTHIC,
      GREEK,
      GUJARATI,
      GURMUKHI,
      HANGUL,
      HANUNOO,
      HAN_HANJA,
      HAN_SIMPLIFIED,
      HAN_TRADITIONAL,
      HEBREW,
      HIRAGANA,
      HIRAGANA_KATAKANA,
      IMPERIAL_ARAMAIC,
      INDUS,
      INSCRIPTIONAL_PAHLAVI,
      INSCRIPTIONAL_PARTHIAN,
      JAPANESE,
      JAVANESE,
      KAITHI,
      KANNADA,
      KATAKANA,
      KAYAH_LI,
      KHAROSHTHI,
      KHMER,
      KHUTSURI,
      KOREAN,
      LANNA,
      LAO,
      LATIN,
      LATIN_FRAKTUR_VARIANT,
      LATIN_GAELIC_VARIANT,
      LEPCHA,
      LIMBU,
      LINEAR_A,
      LINEAR_B,
      LYCIAN,
      LYDIAN,
      MALAYALAM,
      MANDAEAN,
      MANICHAEAN,
      MATHEMATICAL_NOTATION,
      MAYAN_HIEROGLYPHS,
      MEITEI_MAYEK,
      MEROITIC,
      MONGOLIAN,
      MOON,
      MYANMAR,
      NKO,
      OGHAM,
      OLD_HUNGARIAN,
      OLD_ITALIC,
      OLD_PERMIC,
      OLD_PERSIAN,
      OL_CHIKI,
      ORIYA,
      ORKHON,
      OSMANYA,
      PAHAWH_HMONG,
      PHAGS_PA,
      PHOENICIAN,
      POLLARD_PHONETIC,
      PSALTER_PAHLAVI,
      REJANG,
      RONGORONGO,
      RUNIC,
      SAMARITAN,
      SARATI,
      SAURASHTRA,
      SHAVIAN,
      SIGNWRITING,
      SINHALA,
      SUNDANESE,
      SYLOTI_NAGRI,
      SYMBOLS,
      SYRIAC,
      SYRIAC_EASTERN_VARIANT,
      SYRIAC_ESTRANGELO_VARIANT,
      SYRIAC_WESTERN_VARIANT,
      TAGALOG,
      TAGBANWA,
      TAI_LE,
      TAI_LUE,
      TAI_VIET,
      TAMIL,
      TELUGU,
      TENGWAR,
      THAANA,
      THAI,
      TIBETAN,
      TIFINAGH,
      UGARITIC,
      VAI,
      VISIBLE_SPEECH,
      YI;

      private static final ISOScript.Script[] $VALUES;
      private String code;
      private String description;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         ISOScript.Script var94 = new ISOScript.Script("Arab", "Arabic");
         ARABIC = var94;
         ISOScript.Script var34 = new ISOScript.Script("Armi", "Imperial Aramaic");
         IMPERIAL_ARAMAIC = var34;
         ISOScript.Script var44 = new ISOScript.Script("Armn", "Armenian");
         ARMENIAN = var44;
         ISOScript.Script var103 = new ISOScript.Script("Avst", "Avestan");
         AVESTAN = var103;
         ISOScript.Script var114 = new ISOScript.Script("Bali", "Balinese");
         BALINESE = var114;
         ISOScript.Script var89 = new ISOScript.Script("Batk", "Batak");
         BATAK = var89;
         ISOScript.Script var93 = new ISOScript.Script("Beng", "Bengali");
         BENGALI = var93;
         ISOScript.Script var40 = new ISOScript.Script("Blis", "Blissymbols");
         BLISSYMBOLS = var40;
         ISOScript.Script var100 = new ISOScript.Script("Bopo", "Bopomofo");
         BOPOMOFO = var100;
         ISOScript.Script var47 = new ISOScript.Script("Brah", "Brahmi");
         BRAHMI = var47;
         ISOScript.Script var3 = new ISOScript.Script("Brai", "Braille");
         BRAILLE = var3;
         ISOScript.Script var53 = new ISOScript.Script("Bugi", "Buginese");
         BUGINESE = var53;
         ISOScript.Script var57 = new ISOScript.Script("Buhd", "Buhid");
         BUHID = var57;
         ISOScript.Script var23 = new ISOScript.Script("Cakm", "Chakma");
         CHAKMA = var23;
         ISOScript.Script var9 = new ISOScript.Script("Cans", "Canadian Syllabics");
         CANADIAN_SYLLABICS = var9;
         ISOScript.Script var51 = new ISOScript.Script("Cari", "Carian");
         CARIAN = var51;
         ISOScript.Script var7 = new ISOScript.Script("Cham", "Cham");
         CHAM = var7;
         ISOScript.Script var45 = new ISOScript.Script("Cher", "Cherokee");
         CHEROKEE = var45;
         ISOScript.Script var91 = new ISOScript.Script("Cirt", "Cirth");
         CIRTH = var91;
         ISOScript.Script var54 = new ISOScript.Script("Copt", "Coptic");
         COPTIC = var54;
         ISOScript.Script var30 = new ISOScript.Script("Cprt", "Cypriot");
         CYPRIOT = var30;
         ISOScript.Script var70 = new ISOScript.Script("Cyrl", "Cyrillic");
         CYRILLIC = var70;
         ISOScript.Script var20 = new ISOScript.Script("Cyrs", "Cyrillic (Old Church Slavonic variant)");
         CYRILLIC_OLD_CHURCH_SLAVONIC_VARIANT = var20;
         ISOScript.Script var58 = new ISOScript.Script("Deva", "Devanagari");
         DEVANAGARI = var58;
         ISOScript.Script var67 = new ISOScript.Script("Dsrt", "Deseret");
         DESERET = var67;
         ISOScript.Script var74 = new ISOScript.Script("Egyd", "Egyptian demotic");
         EGYPTIAN_DEMOTIC = var74;
         ISOScript.Script var96 = new ISOScript.Script("Egyh", "Egyptian hieratic");
         EGYPTIAN_HIERATIC = var96;
         ISOScript.Script var50 = new ISOScript.Script("Egyp", "Egyptian hieroglyphs");
         EGYPTIAN_HIEROGLYPHS = var50;
         ISOScript.Script var105 = new ISOScript.Script("Ethi", "Ethiopic");
         ETHIOPIC = var105;
         ISOScript.Script var78 = new ISOScript.Script("Geok", "Khutsuri");
         KHUTSURI = var78;
         ISOScript.Script var120 = new ISOScript.Script("Geor", "Georgian");
         GEORGIAN = var120;
         ISOScript.Script var95 = new ISOScript.Script("Glag", "Glagolitic");
         GLAGOLITIC = var95;
         ISOScript.Script var73 = new ISOScript.Script("Goth", "Gothic");
         GOTHIC = var73;
         ISOScript.Script var97 = new ISOScript.Script("Grek", "Greek");
         GREEK = var97;
         ISOScript.Script var66 = new ISOScript.Script("Gujr", "Gujarati");
         GUJARATI = var66;
         ISOScript.Script var111 = new ISOScript.Script("Guru", "Gurmukhi");
         GURMUKHI = var111;
         ISOScript.Script var125 = new ISOScript.Script("Hang", "Hangul");
         HANGUL = var125;
         ISOScript.Script var0 = new ISOScript.Script("Hani", "Han (Hanzi, Kanji, Hanja)");
         HAN_HANJA = var0;
         ISOScript.Script var27 = new ISOScript.Script("Hano", "Hanunoo");
         HANUNOO = var27;
         ISOScript.Script var119 = new ISOScript.Script("Hans", "Han (Simplified variant)");
         HAN_SIMPLIFIED = var119;
         ISOScript.Script var48 = new ISOScript.Script("Hant", "Han (Traditional variant)");
         HAN_TRADITIONAL = var48;
         ISOScript.Script var87 = new ISOScript.Script("Hebr", "Hebrew");
         HEBREW = var87;
         ISOScript.Script var76 = new ISOScript.Script("Hira", "Hiragana");
         HIRAGANA = var76;
         ISOScript.Script var68 = new ISOScript.Script("Hmng", "Pahawh Hmong");
         PAHAWH_HMONG = var68;
         ISOScript.Script var42 = new ISOScript.Script("Hrkt", "Hiragana + Katakana");
         HIRAGANA_KATAKANA = var42;
         ISOScript.Script var12 = new ISOScript.Script("Hung", "Old Hungarian");
         OLD_HUNGARIAN = var12;
         ISOScript.Script var118 = new ISOScript.Script("Inds", "Indus");
         INDUS = var118;
         ISOScript.Script var85 = new ISOScript.Script("Ital", "Old Italic");
         OLD_ITALIC = var85;
         ISOScript.Script var69 = new ISOScript.Script("Java", "Javanese");
         JAVANESE = var69;
         ISOScript.Script var80 = new ISOScript.Script("Jpan", "Japanese");
         JAPANESE = var80;
         ISOScript.Script var24 = new ISOScript.Script("Kali", "Kayah Li");
         KAYAH_LI = var24;
         ISOScript.Script var18 = new ISOScript.Script("Kana", "Katakana");
         KATAKANA = var18;
         ISOScript.Script var77 = new ISOScript.Script("Khar", "Kharoshthi");
         KHAROSHTHI = var77;
         ISOScript.Script var33 = new ISOScript.Script("Khmr", "Khmer");
         KHMER = var33;
         ISOScript.Script var22 = new ISOScript.Script("Knda", "Kannada");
         KANNADA = var22;
         ISOScript.Script var123 = new ISOScript.Script("Kore", "Korean");
         KOREAN = var123;
         ISOScript.Script var88 = new ISOScript.Script("Kthi", "Kaithi");
         KAITHI = var88;
         ISOScript.Script var41 = new ISOScript.Script("Lana", "Lanna");
         LANNA = var41;
         ISOScript.Script var84 = new ISOScript.Script("Laoo", "Lao");
         LAO = var84;
         ISOScript.Script var25 = new ISOScript.Script("Latf", "Latin (Fraktur variant)");
         LATIN_FRAKTUR_VARIANT = var25;
         ISOScript.Script var99 = new ISOScript.Script("Latg", "Latin (Gaelic variant)");
         LATIN_GAELIC_VARIANT = var99;
         ISOScript.Script var31 = new ISOScript.Script("Latn", "Latin");
         LATIN = var31;
         ISOScript.Script var46 = new ISOScript.Script("Lepc", "Lepcha");
         LEPCHA = var46;
         ISOScript.Script var116 = new ISOScript.Script("Limb", "Limbu");
         LIMBU = var116;
         ISOScript.Script var86 = new ISOScript.Script("Lina", "Linear A");
         LINEAR_A = var86;
         ISOScript.Script var55 = new ISOScript.Script("Linb", "Linear B");
         LINEAR_B = var55;
         ISOScript.Script var8 = new ISOScript.Script("Lyci", "Lycian");
         LYCIAN = var8;
         ISOScript.Script var112 = new ISOScript.Script("Lydi", "Lydian");
         LYDIAN = var112;
         ISOScript.Script var37 = new ISOScript.Script("Mand", "Mandaean");
         MANDAEAN = var37;
         ISOScript.Script var59 = new ISOScript.Script("Mani", "Manichaean");
         MANICHAEAN = var59;
         ISOScript.Script var26 = new ISOScript.Script("Maya", "Mayan hieroglyphs");
         MAYAN_HIEROGLYPHS = var26;
         ISOScript.Script var43 = new ISOScript.Script("Mero", "Meroitic");
         MEROITIC = var43;
         ISOScript.Script var4 = new ISOScript.Script("Mlym", "Malayalam");
         MALAYALAM = var4;
         ISOScript.Script var109 = new ISOScript.Script("Mong", "Mongolian");
         MONGOLIAN = var109;
         ISOScript.Script var75 = new ISOScript.Script("Moon", "Moon");
         MOON = var75;
         ISOScript.Script var35 = new ISOScript.Script("Mtei", "Meitei Mayek");
         MEITEI_MAYEK = var35;
         ISOScript.Script var13 = new ISOScript.Script("Mymr", "Myanmar");
         MYANMAR = var13;
         ISOScript.Script var56 = new ISOScript.Script("Nkoo", "N'ko");
         NKO = var56;
         ISOScript.Script var81 = new ISOScript.Script("Ogam", "Ogham");
         OGHAM = var81;
         ISOScript.Script var65 = new ISOScript.Script("Olck", "Ol Chiki");
         OL_CHIKI = var65;
         ISOScript.Script var102 = new ISOScript.Script("Orkh", "Orkhon");
         ORKHON = var102;
         ISOScript.Script var28 = new ISOScript.Script("Orya", "Oriya");
         ORIYA = var28;
         ISOScript.Script var19 = new ISOScript.Script("Osma", "Osmanya");
         OSMANYA = var19;
         ISOScript.Script var115 = new ISOScript.Script("Perm", "Old Permic");
         OLD_PERMIC = var115;
         ISOScript.Script var61 = new ISOScript.Script("Phag", "Phags-pa");
         PHAGS_PA = var61;
         ISOScript.Script var117 = new ISOScript.Script("Phli", "Inscriptional Pahlavi");
         INSCRIPTIONAL_PAHLAVI = var117;
         ISOScript.Script var82 = new ISOScript.Script("Phlp", "Psalter Pahlavi");
         PSALTER_PAHLAVI = var82;
         ISOScript.Script var124 = new ISOScript.Script("Phlv", "Book Pahlavi");
         BOOK_PAHLAVI = var124;
         ISOScript.Script var2 = new ISOScript.Script("Phnx", "Phoenician");
         PHOENICIAN = var2;
         ISOScript.Script var64 = new ISOScript.Script("Plrd", "Pollard Phonetic");
         POLLARD_PHONETIC = var64;
         ISOScript.Script var17 = new ISOScript.Script("Prti", "Inscriptional Parthian");
         INSCRIPTIONAL_PARTHIAN = var17;
         ISOScript.Script var5 = new ISOScript.Script("Rjng", "Rejang");
         REJANG = var5;
         ISOScript.Script var38 = new ISOScript.Script("Roro", "Rongorongo");
         RONGORONGO = var38;
         ISOScript.Script var36 = new ISOScript.Script("Runr", "Runic");
         RUNIC = var36;
         ISOScript.Script var1 = new ISOScript.Script("Samr", "Samaritan");
         SAMARITAN = var1;
         ISOScript.Script var60 = new ISOScript.Script("Sara", "Sarati");
         SARATI = var60;
         ISOScript.Script var101 = new ISOScript.Script("Saur", "Saurashtra");
         SAURASHTRA = var101;
         ISOScript.Script var92 = new ISOScript.Script("Sgnw", "SignWriting");
         SIGNWRITING = var92;
         ISOScript.Script var39 = new ISOScript.Script("Shaw", "Shavian");
         SHAVIAN = var39;
         ISOScript.Script var32 = new ISOScript.Script("Sinh", "Sinhala");
         SINHALA = var32;
         ISOScript.Script var49 = new ISOScript.Script("Sund", "Sundanese");
         SUNDANESE = var49;
         ISOScript.Script var21 = new ISOScript.Script("Sylo", "Syloti Nagri");
         SYLOTI_NAGRI = var21;
         ISOScript.Script var113 = new ISOScript.Script("Syrc", "Syriac");
         SYRIAC = var113;
         ISOScript.Script var10 = new ISOScript.Script("Syre", "Syriac (Estrangelo variant)");
         SYRIAC_ESTRANGELO_VARIANT = var10;
         ISOScript.Script var122 = new ISOScript.Script("Syrj", "Syriac (Western variant)");
         SYRIAC_WESTERN_VARIANT = var122;
         ISOScript.Script var79 = new ISOScript.Script("Syrn", "Syriac (Eastern variant)");
         SYRIAC_EASTERN_VARIANT = var79;
         ISOScript.Script var108 = new ISOScript.Script("Tagb", "Tagbanwa");
         TAGBANWA = var108;
         ISOScript.Script var71 = new ISOScript.Script("Tale", "Tai Le");
         TAI_LE = var71;
         ISOScript.Script var52 = new ISOScript.Script("Talu", "Tai Lue");
         TAI_LUE = var52;
         ISOScript.Script var104 = new ISOScript.Script("Taml", "Tamil");
         TAMIL = var104;
         ISOScript.Script var15 = new ISOScript.Script("Tavt", "Tai Viet");
         TAI_VIET = var15;
         ISOScript.Script var72 = new ISOScript.Script("Telu", "Telugu");
         TELUGU = var72;
         ISOScript.Script var29 = new ISOScript.Script("Teng", "Tengwar");
         TENGWAR = var29;
         ISOScript.Script var14 = new ISOScript.Script("Tfng", "Tifinagh");
         TIFINAGH = var14;
         ISOScript.Script var6 = new ISOScript.Script("Tglg", "Tagalog");
         TAGALOG = var6;
         ISOScript.Script var63 = new ISOScript.Script("Thaa", "Thaana");
         THAANA = var63;
         ISOScript.Script var121 = new ISOScript.Script("Thai", "Thai");
         THAI = var121;
         ISOScript.Script var107 = new ISOScript.Script("Tibt", "Tibetan");
         TIBETAN = var107;
         ISOScript.Script var90 = new ISOScript.Script("Ugar", "Ugaritic");
         UGARITIC = var90;
         ISOScript.Script var98 = new ISOScript.Script("Vaii", "Vai");
         VAI = var98;
         ISOScript.Script var16 = new ISOScript.Script("Visp", "Visible Speech");
         VISIBLE_SPEECH = var16;
         ISOScript.Script var110 = new ISOScript.Script("Xpeo", "Old Persian");
         OLD_PERSIAN = var110;
         ISOScript.Script var83 = new ISOScript.Script("Xsux", "Cuneiform, Sumero-Akkadian");
         CUNEIFORM_SUMERO_AKKADIAN = var83;
         ISOScript.Script var62 = new ISOScript.Script("Yiii", "Yi");
         YI = var62;
         ISOScript.Script var11 = new ISOScript.Script("Zmth", "Mathematical notation");
         MATHEMATICAL_NOTATION = var11;
         ISOScript.Script var106 = new ISOScript.Script("Zsym", "Symbols");
         SYMBOLS = var106;
         $VALUES = new ISOScript.Script[]{
            var94,
            var34,
            var44,
            var103,
            var114,
            var89,
            var93,
            var40,
            var100,
            var47,
            var3,
            var53,
            var57,
            var23,
            var9,
            var51,
            var7,
            var45,
            var91,
            var54,
            var30,
            var70,
            var20,
            var58,
            var67,
            var74,
            var96,
            var50,
            var105,
            var78,
            var120,
            var95,
            var73,
            var97,
            var66,
            var111,
            var125,
            var0,
            var27,
            var119,
            var48,
            var87,
            var76,
            var68,
            var42,
            var12,
            var118,
            var85,
            var69,
            var80,
            var24,
            var18,
            var77,
            var33,
            var22,
            var123,
            var88,
            var41,
            var84,
            var25,
            var99,
            var31,
            var46,
            var116,
            var86,
            var55,
            var8,
            var112,
            var37,
            var59,
            var26,
            var43,
            var4,
            var109,
            var75,
            var35,
            var13,
            var56,
            var81,
            var65,
            var102,
            var28,
            var19,
            var115,
            var61,
            var117,
            var82,
            var124,
            var2,
            var64,
            var17,
            var5,
            var38,
            var36,
            var1,
            var60,
            var101,
            var92,
            var39,
            var32,
            var49,
            var21,
            var113,
            var10,
            var122,
            var79,
            var108,
            var71,
            var52,
            var104,
            var15,
            var72,
            var29,
            var14,
            var6,
            var63,
            var121,
            var107,
            var90,
            var98,
            var16,
            var110,
            var83,
            var62,
            var11,
            var106
         };
      }

      private Script(String var3, String var4) {
         this.code = var3;
         this.description = var4;
      }

      public String getCode() {
         return this.code;
      }

      public String getDescription() {
         return this.description;
      }

      @Override
      public String toString() {
         return this.getDescription();
      }
   }
}
