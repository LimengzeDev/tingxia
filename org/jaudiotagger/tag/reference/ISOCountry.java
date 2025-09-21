package org.jaudiotagger.tag.reference;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class ISOCountry {
   private static Map<String, ISOCountry.Country> codeMap = new HashMap<>();
   private static Map<String, ISOCountry.Country> descriptionMap;

   static {
      ISOCountry.Country[] var3 = ISOCountry.Country.values();
      int var2 = var3.length;
      byte var1 = 0;

      for (int var0 = 0; var0 < var2; var0++) {
         ISOCountry.Country var4 = var3[var0];
         codeMap.put(var4.code, var4);
      }

      descriptionMap = new HashMap<>();
      var3 = ISOCountry.Country.values();
      var2 = var3.length;

      for (int var5 = var1; var5 < var2; var5++) {
         ISOCountry.Country var8 = var3[var5];
         descriptionMap.put(var8.description, var8);
      }
   }

   public static ISOCountry.Country getCountryByCode(String var0) {
      return codeMap.get(var0);
   }

   public static ISOCountry.Country getCountryByDescription(String var0) {
      return descriptionMap.get(var0);
   }

   public static String[] getDescriptionsAsArray() {
      ArrayList var2 = new ArrayList();
      ISOCountry.Country[] var3 = ISOCountry.Country.values();
      int var1 = var3.length;

      for (int var0 = 0; var0 < var1; var0++) {
         var2.add(var3[var0].description);
      }

      return var2.toArray(new String[0]);
   }

   public static enum Country {
      AFGHANISTAN,
      ALAND_ISLANDS,
      ALBANIA,
      ALGERIA,
      AMERICAN_SAMOA,
      ANDORRA,
      ANGOLA,
      ANGUILLA,
      ANTARCTICA,
      ANTIGUA_AND_BARBUDA,
      ARGENTINA,
      ARMENIA,
      ARUBA,
      AUSTRALIA,
      AUSTRIA,
      AZERBAIJAN,
      BAHAMAS,
      BAHRAIN,
      BANGLADESH,
      BARBADOS,
      BELARUS,
      BELGIUM,
      BELIZE,
      BENIN,
      BERMUDA,
      BHUTAN,
      BOLIVIA,
      BOSNIA_AND_HERZEGOVINA,
      BOTSWANA,
      BOUVET_ISLAND,
      BRAZIL,
      BRITISH_INDIAN_OCEAN_TERRITORY,
      BRUNEI_DARUSSALAM,
      BULGARIA,
      BURKINA_FASO,
      BURUNDI,
      CAMBODIA,
      CAMEROON,
      CANADA,
      CAPE_VERDE,
      CAYMAN_ISLANDS,
      CENTRAL_AFRICAN_REPUBLIC,
      CHAD,
      CHILE,
      CHINA,
      CHRISTMAS_ISLAND,
      COCOS_KEELING_ISLANDS,
      COLOMBIA,
      COMOROS,
      CONGO,
      COOK_ISLANDS,
      COSTA_RICA,
      COTE_D_IVOIRE,
      CROATIA,
      CUBA,
      CYPRUS,
      CZECH_REPUBLIC,
      DENMARK,
      DJIBOUTI,
      DOMINICA,
      DOMINICAN_REPUBLIC,
      ECUADOR,
      EGYPT,
      EL_SALVADOR,
      EQUATORIAL_GUINEA,
      ERITREA,
      ESTONIA,
      ETHIOPIA,
      FALKLAND_ISLANDS,
      FAROE_ISLANDS,
      FIJI,
      FINLAND,
      FRANCE,
      FRENCH_GUIANA,
      FRENCH_POLYNESIA,
      FRENCH_SOUTHERN_TERRITORIES,
      GABON,
      GAMBIA,
      GEORGIA,
      GERMANY,
      GHANA,
      GIBRALTAR,
      GREECE,
      GREENLAND,
      GRENADA,
      GUADELOUPE,
      GUAM,
      GUATEMALA,
      GUERNSEY,
      GUINEA,
      GUINEA_BISSAU,
      GUYANA,
      HAITI,
      HEARD_ISLAND_AND_MCDONALD_ISLANDS,
      HONDURAS,
      HONG_KONG,
      HUNGARY,
      ICELAND,
      INDIA,
      INDONESIA,
      IRAN,
      IRAQ,
      IRELAND,
      ISLE_OF_MAN,
      ISRAEL,
      ITALY,
      JAMAICA,
      JAPAN,
      JERSEY,
      JORDAN,
      KAZAKHSTAN,
      KENYA,
      KIRIBATI,
      KOREA_NORTH,
      KOREA_SOUTH,
      KUWAIT,
      KYRGYZSTAN,
      LAO_PEOPLES_DEMOCRATIC_REPUBLIC,
      LATVIA,
      LEBANON,
      LESOTHO,
      LIBERIA,
      LIBYAN_ARAB_JAMAHIRIYA,
      LIECHTENSTEIN,
      LITHUANIA,
      LUXEMBOURG,
      MACAO,
      MACEDONIA,
      MADAGASCAR,
      MALAWI,
      MALAYSIA,
      MALDIVES,
      MALI,
      MALTA,
      MARSHALL_ISLANDS,
      MARTINIQUE,
      MAURITANIA,
      MAURITIUS,
      MAYOTTE,
      MEXICO,
      MICRONESIA,
      MOLDOVA,
      MONACO,
      MONGOLIA,
      MONTENEGRO,
      MONTSERRAT,
      MOROCCO,
      MOZAMBIQUE,
      MYANMAR,
      NAMIBIA,
      NAURU,
      NEPAL,
      NETHERLANDS,
      NETHERLANDS_ANTILLES,
      NEW_CALEDONIA,
      NEW_ZEALAND,
      NICARAGUA,
      NIGER,
      NIGERIA,
      NIUE,
      NORFOLK_ISLAND,
      NORTHERN_MARIANA_ISLANDS,
      NORWAY,
      OMAN,
      PAKISTAN,
      PALAU,
      PALESTINIAN_TERRITORY_OCCUPIED,
      PANAMA,
      PAPUA_NEW_GUINEA,
      PARAGUAY,
      PERU,
      PHILIPPINES,
      PITCAIRN,
      POLAND,
      PORTUGAL,
      PUERTO_RICO,
      QATAR,
      REUNION,
      ROMANIA,
      RUSSIAN_FEDERATION,
      RWANDA,
      SAINT_BARTHOLEMY,
      SAINT_HELENA,
      SAINT_KITTS_AND_NEVIS,
      SAINT_LUCIA,
      SAINT_MARTIN,
      SAINT_PIERRE_AND_MIQUELON,
      SAINT_VINCENT_AND_THE_GRENADINES,
      SAMOA,
      SAN_MARINO,
      SAO_TOME_AND_PRINCIPE,
      SAUDI_ARABIA,
      SENEGAL,
      SERBIA,
      SEYCHELLES,
      SIERRA_LEONE,
      SINGAPORE,
      SLOVAKIA,
      SLOVENIA,
      SOLOMON_ISLANDS,
      SOMALIA,
      SOUTH_AFRICA,
      SOUTH_GEORGIA_AND_THE_SOUTH_SANDWICH_Islands,
      SPAIN,
      SRI_LANKA,
      SUDAN,
      SURINAME,
      SVALBARD_AND_JAN_MAYEN,
      SWAZILAND,
      SWEDEN,
      SWITZERLAND,
      SYRIA,
      TAIWAN,
      TAJIKISTAN,
      TANZANIA,
      THAILAND,
      THE_DEMOCRATIC_REPUBLIC_OF_CONGO,
      TIMOR_LESTE,
      TOGO,
      TOKELAU,
      TONGA,
      TRINIDAD_AND_TOBAGO,
      TUNISIA,
      TURKEY,
      TURKMENISTAN,
      TURKS_AND_CAICOS_ISLANDS,
      TUVALU,
      UGANDA,
      UKRAINE,
      UNITED_ARAB_EMIRATES,
      UNITED_KINGDOM,
      UNITED_STATES,
      UNITED_STATES_MINOR_OUTLYING_ISLANDS,
      URUGUAY,
      UZBEKISTAN,
      VANUATU,
      VATICAN_CITY,
      VENEZUELA,
      VIETNAM,
      VIRGIN_ISLANDS_BRITISH,
      VIRGIN_ISLANDS_US,
      WALLIS_AND_FUTUNA,
      WESTERN_SAHARA,
      YEMEN,
      ZAMBIA,
      ZIMBABWE;

      private static final ISOCountry.Country[] $VALUES;
      private String code;
      private String description;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         ISOCountry.Country var49 = new ISOCountry.Country(" AF", "Afghanistan");
         AFGHANISTAN = var49;
         ISOCountry.Country var3 = new ISOCountry.Country("AX", "Åland Islands");
         ALAND_ISLANDS = var3;
         ISOCountry.Country var116 = new ISOCountry.Country("AL", "Albania");
         ALBANIA = var116;
         ISOCountry.Country var169 = new ISOCountry.Country("DZ", "Algeria");
         ALGERIA = var169;
         ISOCountry.Country var154 = new ISOCountry.Country("AS", "American Samoa");
         AMERICAN_SAMOA = var154;
         ISOCountry.Country var136 = new ISOCountry.Country("AD", "Andorra");
         ANDORRA = var136;
         ISOCountry.Country var2 = new ISOCountry.Country("AO", "Angola");
         ANGOLA = var2;
         ISOCountry.Country var130 = new ISOCountry.Country("AI", "Anguilla");
         ANGUILLA = var130;
         ISOCountry.Country var228 = new ISOCountry.Country("AQ", "Antarctica");
         ANTARCTICA = var228;
         ISOCountry.Country var210 = new ISOCountry.Country("AG", "Antigua and Barbuda");
         ANTIGUA_AND_BARBUDA = var210;
         ISOCountry.Country var50 = new ISOCountry.Country("AR", "Argentina");
         ARGENTINA = var50;
         ISOCountry.Country var67 = new ISOCountry.Country("AM", "Armenia");
         ARMENIA = var67;
         ISOCountry.Country var214 = new ISOCountry.Country("AW", "Aruba");
         ARUBA = var214;
         ISOCountry.Country var35 = new ISOCountry.Country("AU", "Australia");
         AUSTRALIA = var35;
         ISOCountry.Country var180 = new ISOCountry.Country("AT", "Austria");
         AUSTRIA = var180;
         ISOCountry.Country var199 = new ISOCountry.Country("AZ", "Azerbaijan");
         AZERBAIJAN = var199;
         ISOCountry.Country var224 = new ISOCountry.Country("BS", "Bahamas");
         BAHAMAS = var224;
         ISOCountry.Country var75 = new ISOCountry.Country("BH", "Bahrain");
         BAHRAIN = var75;
         ISOCountry.Country var238 = new ISOCountry.Country("BD", "Bangladesh");
         BANGLADESH = var238;
         ISOCountry.Country var193 = new ISOCountry.Country("BB", "Barbados");
         BARBADOS = var193;
         ISOCountry.Country var97 = new ISOCountry.Country("BY", "Belarus");
         BELARUS = var97;
         ISOCountry.Country var184 = new ISOCountry.Country("BE", "Belgium");
         BELGIUM = var184;
         ISOCountry.Country var158 = new ISOCountry.Country("BZ", "Belize");
         BELIZE = var158;
         ISOCountry.Country var133 = new ISOCountry.Country("BJ", "Benin");
         BENIN = var133;
         ISOCountry.Country var64 = new ISOCountry.Country("BM", "Bermuda");
         BERMUDA = var64;
         ISOCountry.Country var225 = new ISOCountry.Country("BT", "Bhutan");
         BHUTAN = var225;
         ISOCountry.Country var134 = new ISOCountry.Country("BO", "Bolivia");
         BOLIVIA = var134;
         ISOCountry.Country var7 = new ISOCountry.Country("BA", "Bosnia and herzegovina");
         BOSNIA_AND_HERZEGOVINA = var7;
         ISOCountry.Country var5 = new ISOCountry.Country("BW", "Botswana");
         BOTSWANA = var5;
         ISOCountry.Country var127 = new ISOCountry.Country("BV", "Bouvet_Island");
         BOUVET_ISLAND = var127;
         ISOCountry.Country var89 = new ISOCountry.Country("BR", "Brazil");
         BRAZIL = var89;
         ISOCountry.Country var40 = new ISOCountry.Country("IO", "British Indian Ocean Territory");
         BRITISH_INDIAN_OCEAN_TERRITORY = var40;
         ISOCountry.Country var181 = new ISOCountry.Country("BN", "Brunei Darussalam");
         BRUNEI_DARUSSALAM = var181;
         ISOCountry.Country var27 = new ISOCountry.Country("BG", "Bulgaria");
         BULGARIA = var27;
         ISOCountry.Country var28 = new ISOCountry.Country("BF", "Burkina Faso");
         BURKINA_FASO = var28;
         ISOCountry.Country var68 = new ISOCountry.Country("BI", "Burundi");
         BURUNDI = var68;
         ISOCountry.Country var145 = new ISOCountry.Country("KH", "Cambodia");
         CAMBODIA = var145;
         ISOCountry.Country var242 = new ISOCountry.Country("CM", "Cameroon");
         CAMEROON = var242;
         ISOCountry.Country var104 = new ISOCountry.Country("CA", "Canada");
         CANADA = var104;
         ISOCountry.Country var23 = new ISOCountry.Country("CV", "Cape Verde");
         CAPE_VERDE = var23;
         ISOCountry.Country var152 = new ISOCountry.Country("KY", "Cayman Islands");
         CAYMAN_ISLANDS = var152;
         ISOCountry.Country var185 = new ISOCountry.Country("CF", "Central African Republic");
         CENTRAL_AFRICAN_REPUBLIC = var185;
         ISOCountry.Country var121 = new ISOCountry.Country("TD", "Chad");
         CHAD = var121;
         ISOCountry.Country var83 = new ISOCountry.Country("CL", "Chile");
         CHILE = var83;
         ISOCountry.Country var47 = new ISOCountry.Country("CN", "China");
         CHINA = var47;
         ISOCountry.Country var119 = new ISOCountry.Country("CX", "Christmas Island");
         CHRISTMAS_ISLAND = var119;
         ISOCountry.Country var166 = new ISOCountry.Country("CC", "Cocos Keeling Islands");
         COCOS_KEELING_ISLANDS = var166;
         ISOCountry.Country var206 = new ISOCountry.Country("CO", "Colombia");
         COLOMBIA = var206;
         ISOCountry.Country var98 = new ISOCountry.Country("KM", "Comoros");
         COMOROS = var98;
         ISOCountry.Country var222 = new ISOCountry.Country("CG", "Congo");
         CONGO = var222;
         ISOCountry.Country var143 = new ISOCountry.Country("CD", "The Democratic Republic Of Congo");
         THE_DEMOCRATIC_REPUBLIC_OF_CONGO = var143;
         ISOCountry.Country var22 = new ISOCountry.Country("CK", "Cook Islands");
         COOK_ISLANDS = var22;
         ISOCountry.Country var102 = new ISOCountry.Country("CR", "Costa Rica");
         COSTA_RICA = var102;
         ISOCountry.Country var53 = new ISOCountry.Country("CI", "Ivory Coast");
         COTE_D_IVOIRE = var53;
         ISOCountry.Country var45 = new ISOCountry.Country("HR", "Croatia");
         CROATIA = var45;
         ISOCountry.Country var187 = new ISOCountry.Country("CU", "Cuba");
         CUBA = var187;
         ISOCountry.Country var190 = new ISOCountry.Country("CY", "Cyprus");
         CYPRUS = var190;
         ISOCountry.Country var92 = new ISOCountry.Country("CZ", "Czech Republic");
         CZECH_REPUBLIC = var92;
         ISOCountry.Country var57 = new ISOCountry.Country("DK", "Denmark");
         DENMARK = var57;
         ISOCountry.Country var202 = new ISOCountry.Country("DJ", "Djibouti");
         DJIBOUTI = var202;
         ISOCountry.Country var37 = new ISOCountry.Country("DM", "Dominica");
         DOMINICA = var37;
         ISOCountry.Country var244 = new ISOCountry.Country("DO", "Dominican Republic");
         DOMINICAN_REPUBLIC = var244;
         ISOCountry.Country var13 = new ISOCountry.Country("EC", "Ecuador");
         ECUADOR = var13;
         ISOCountry.Country var73 = new ISOCountry.Country("EG", "Egypt");
         EGYPT = var73;
         ISOCountry.Country var230 = new ISOCountry.Country("SV", "El Salvador");
         EL_SALVADOR = var230;
         ISOCountry.Country var55 = new ISOCountry.Country("GQ", "Equatorial Guinea");
         EQUATORIAL_GUINEA = var55;
         ISOCountry.Country var219 = new ISOCountry.Country("ER", "Eritrea");
         ERITREA = var219;
         ISOCountry.Country var9 = new ISOCountry.Country("EE", "Estonia");
         ESTONIA = var9;
         ISOCountry.Country var1 = new ISOCountry.Country("ET", "Ethiopia");
         ETHIOPIA = var1;
         ISOCountry.Country var198 = new ISOCountry.Country("FK", "Falkland Islands");
         FALKLAND_ISLANDS = var198;
         ISOCountry.Country var122 = new ISOCountry.Country("FO", "Faroe Islands");
         FAROE_ISLANDS = var122;
         ISOCountry.Country var71 = new ISOCountry.Country("FJ", "Fiji");
         FIJI = var71;
         ISOCountry.Country var65 = new ISOCountry.Country("FI", "Finland");
         FINLAND = var65;
         ISOCountry.Country var211 = new ISOCountry.Country("FR", "France");
         FRANCE = var211;
         ISOCountry.Country var171 = new ISOCountry.Country("GF", "French Guiana");
         FRENCH_GUIANA = var171;
         ISOCountry.Country var114 = new ISOCountry.Country("PF", "French Polynesia");
         FRENCH_POLYNESIA = var114;
         ISOCountry.Country var62 = new ISOCountry.Country("TF", "French Southern Territories");
         FRENCH_SOUTHERN_TERRITORIES = var62;
         ISOCountry.Country var200 = new ISOCountry.Country("GA", "Gabon");
         GABON = var200;
         ISOCountry.Country var39 = new ISOCountry.Country("GM", "Gambia");
         GAMBIA = var39;
         ISOCountry.Country var128 = new ISOCountry.Country("GE", "Georgia");
         GEORGIA = var128;
         ISOCountry.Country var105 = new ISOCountry.Country("DE", "Germany");
         GERMANY = var105;
         ISOCountry.Country var94 = new ISOCountry.Country("GH", "Ghana");
         GHANA = var94;
         ISOCountry.Country var8 = new ISOCountry.Country("GI", "Gibraltar");
         GIBRALTAR = var8;
         ISOCountry.Country var41 = new ISOCountry.Country("GR", "Greece");
         GREECE = var41;
         ISOCountry.Country var70 = new ISOCountry.Country("GL", "Greenland");
         GREENLAND = var70;
         ISOCountry.Country var160 = new ISOCountry.Country("GD", "Grenada");
         GRENADA = var160;
         ISOCountry.Country var80 = new ISOCountry.Country("GP", "Guadeloupe");
         GUADELOUPE = var80;
         ISOCountry.Country var215 = new ISOCountry.Country("GU", "Guam");
         GUAM = var215;
         ISOCountry.Country var25 = new ISOCountry.Country("GT", "Guatemala");
         GUATEMALA = var25;
         ISOCountry.Country var103 = new ISOCountry.Country("GG", "Guernsey");
         GUERNSEY = var103;
         ISOCountry.Country var170 = new ISOCountry.Country("GN", "Guinea");
         GUINEA = var170;
         ISOCountry.Country var192 = new ISOCountry.Country("GW", "Guinea_Bissau");
         GUINEA_BISSAU = var192;
         ISOCountry.Country var43 = new ISOCountry.Country("GY", "Guyana");
         GUYANA = var43;
         ISOCountry.Country var19 = new ISOCountry.Country("HT", "Haiti");
         HAITI = var19;
         ISOCountry.Country var108 = new ISOCountry.Country("HM", "Heard Island and Mcdonald Islands");
         HEARD_ISLAND_AND_MCDONALD_ISLANDS = var108;
         ISOCountry.Country var78 = new ISOCountry.Country("HN", "Honduras");
         HONDURAS = var78;
         ISOCountry.Country var153 = new ISOCountry.Country("HK", "Hong Kong");
         HONG_KONG = var153;
         ISOCountry.Country var212 = new ISOCountry.Country("HU", "Hungary");
         HUNGARY = var212;
         ISOCountry.Country var243 = new ISOCountry.Country("IS", "Iceland");
         ICELAND = var243;
         ISOCountry.Country var131 = new ISOCountry.Country("IN", "India");
         INDIA = var131;
         ISOCountry.Country var46 = new ISOCountry.Country("ID", "Indonesia");
         INDONESIA = var46;
         ISOCountry.Country var240 = new ISOCountry.Country("IR", "Iran");
         IRAN = var240;
         ISOCountry.Country var231 = new ISOCountry.Country("IQ", "Iraq");
         IRAQ = var231;
         ISOCountry.Country var149 = new ISOCountry.Country("IE", "Ireland");
         IRELAND = var149;
         ISOCountry.Country var179 = new ISOCountry.Country("IM", "Isle Of Man");
         ISLE_OF_MAN = var179;
         ISOCountry.Country var86 = new ISOCountry.Country("IL", "Israel");
         ISRAEL = var86;
         ISOCountry.Country var96 = new ISOCountry.Country("IT", "Italy");
         ITALY = var96;
         ISOCountry.Country var10 = new ISOCountry.Country("JM", "Jamaica");
         JAMAICA = var10;
         ISOCountry.Country var109 = new ISOCountry.Country("JP", "Japan");
         JAPAN = var109;
         ISOCountry.Country var147 = new ISOCountry.Country("JE", "Jersey");
         JERSEY = var147;
         ISOCountry.Country var132 = new ISOCountry.Country("JO", "Jordan");
         JORDAN = var132;
         ISOCountry.Country var140 = new ISOCountry.Country("KZ", "Kazakhstan");
         KAZAKHSTAN = var140;
         ISOCountry.Country var124 = new ISOCountry.Country("KE", "Kenya");
         KENYA = var124;
         ISOCountry.Country var51 = new ISOCountry.Country("KI", "Kiribati");
         KIRIBATI = var51;
         ISOCountry.Country var196 = new ISOCountry.Country("KP", "North Korea");
         KOREA_NORTH = var196;
         ISOCountry.Country var30 = new ISOCountry.Country("KR", "South Korea");
         KOREA_SOUTH = var30;
         ISOCountry.Country var82 = new ISOCountry.Country("KW", "Kuwait");
         KUWAIT = var82;
         ISOCountry.Country var31 = new ISOCountry.Country("KG", "Kyrgyzstan");
         KYRGYZSTAN = var31;
         ISOCountry.Country var144 = new ISOCountry.Country("LA", "Lao");
         LAO_PEOPLES_DEMOCRATIC_REPUBLIC = var144;
         ISOCountry.Country var4 = new ISOCountry.Country("LV", "Latvia");
         LATVIA = var4;
         ISOCountry.Country var125 = new ISOCountry.Country("LB", "Lebanon");
         LEBANON = var125;
         ISOCountry.Country var69 = new ISOCountry.Country("LS", "Lesotho");
         LESOTHO = var69;
         ISOCountry.Country var42 = new ISOCountry.Country("LR", "Liberia");
         LIBERIA = var42;
         ISOCountry.Country var236 = new ISOCountry.Country("LY", "Libyan Arab Jamahiriya");
         LIBYAN_ARAB_JAMAHIRIYA = var236;
         ISOCountry.Country var235 = new ISOCountry.Country("LI", "Liechtenstein");
         LIECHTENSTEIN = var235;
         ISOCountry.Country var91 = new ISOCountry.Country("LT", "Lithuania");
         LITHUANIA = var91;
         ISOCountry.Country var182 = new ISOCountry.Country("LU", "Luxembourg");
         LUXEMBOURG = var182;
         ISOCountry.Country var17 = new ISOCountry.Country("MO", "Macao");
         MACAO = var17;
         ISOCountry.Country var163 = new ISOCountry.Country("MK", "Macedonia");
         MACEDONIA = var163;
         ISOCountry.Country var85 = new ISOCountry.Country("MG", "Madagascar");
         MADAGASCAR = var85;
         ISOCountry.Country var141 = new ISOCountry.Country("MW", "Malawi");
         MALAWI = var141;
         ISOCountry.Country var100 = new ISOCountry.Country("MY", "Malaysia");
         MALAYSIA = var100;
         ISOCountry.Country var110 = new ISOCountry.Country("MV", "Maldives");
         MALDIVES = var110;
         ISOCountry.Country var123 = new ISOCountry.Country("ML", "Mali");
         MALI = var123;
         ISOCountry.Country var12 = new ISOCountry.Country("MT", "Malta");
         MALTA = var12;
         ISOCountry.Country var155 = new ISOCountry.Country("MH", "Marshall Islands");
         MARSHALL_ISLANDS = var155;
         ISOCountry.Country var15 = new ISOCountry.Country("MQ", "Martinique");
         MARTINIQUE = var15;
         ISOCountry.Country var118 = new ISOCountry.Country("MR", "Mauritania");
         MAURITANIA = var118;
         ISOCountry.Country var183 = new ISOCountry.Country("MU", "Mauritius");
         MAURITIUS = var183;
         ISOCountry.Country var20 = new ISOCountry.Country("YT", "Mayotte");
         MAYOTTE = var20;
         ISOCountry.Country var11 = new ISOCountry.Country("MX", "Mexico");
         MEXICO = var11;
         ISOCountry.Country var126 = new ISOCountry.Country("FM", "Micronesia");
         MICRONESIA = var126;
         ISOCountry.Country var88 = new ISOCountry.Country("MD", "Moldova");
         MOLDOVA = var88;
         ISOCountry.Country var137 = new ISOCountry.Country("MC", "Monaco");
         MONACO = var137;
         ISOCountry.Country var191 = new ISOCountry.Country("MN", "Mongolia");
         MONGOLIA = var191;
         ISOCountry.Country var220 = new ISOCountry.Country("ME", "Montenegro");
         MONTENEGRO = var220;
         ISOCountry.Country var95 = new ISOCountry.Country("MS", "Montserrat");
         MONTSERRAT = var95;
         ISOCountry.Country var112 = new ISOCountry.Country("MA", "Morocco");
         MOROCCO = var112;
         ISOCountry.Country var66 = new ISOCountry.Country("MZ", "Mozambique");
         MOZAMBIQUE = var66;
         ISOCountry.Country var120 = new ISOCountry.Country("MM", "Myanmar");
         MYANMAR = var120;
         ISOCountry.Country var161 = new ISOCountry.Country("NA", "Namibia");
         NAMIBIA = var161;
         ISOCountry.Country var159 = new ISOCountry.Country("NR", "Nauru");
         NAURU = var159;
         ISOCountry.Country var90 = new ISOCountry.Country("NP", "Nepal");
         NEPAL = var90;
         ISOCountry.Country var16 = new ISOCountry.Country("NL", "Netherlands");
         NETHERLANDS = var16;
         ISOCountry.Country var203 = new ISOCountry.Country("AN", "Netherlands Antilles");
         NETHERLANDS_ANTILLES = var203;
         ISOCountry.Country var72 = new ISOCountry.Country("NC", "New Caledonia");
         NEW_CALEDONIA = var72;
         ISOCountry.Country var33 = new ISOCountry.Country("NZ", "New Zealand");
         NEW_ZEALAND = var33;
         ISOCountry.Country var216 = new ISOCountry.Country("NI", "Nicaragua");
         NICARAGUA = var216;
         ISOCountry.Country var142 = new ISOCountry.Country("NE", "Niger");
         NIGER = var142;
         ISOCountry.Country var58 = new ISOCountry.Country("NG", "Nigeria");
         NIGERIA = var58;
         ISOCountry.Country var129 = new ISOCountry.Country("NU", "Niue");
         NIUE = var129;
         ISOCountry.Country var0 = new ISOCountry.Country("NF", "Norfolk Island");
         NORFOLK_ISLAND = var0;
         ISOCountry.Country var101 = new ISOCountry.Country("MP", "Northern Mariana Islands");
         NORTHERN_MARIANA_ISLANDS = var101;
         ISOCountry.Country var226 = new ISOCountry.Country("NO", "Norway");
         NORWAY = var226;
         ISOCountry.Country var237 = new ISOCountry.Country("OM", "Oman");
         OMAN = var237;
         ISOCountry.Country var167 = new ISOCountry.Country("PK", "Pakistan");
         PAKISTAN = var167;
         ISOCountry.Country var221 = new ISOCountry.Country("PW", "Palau");
         PALAU = var221;
         ISOCountry.Country var74 = new ISOCountry.Country("PS", "Palestinian Territory Occupied");
         PALESTINIAN_TERRITORY_OCCUPIED = var74;
         ISOCountry.Country var36 = new ISOCountry.Country("PA", "Panama");
         PANAMA = var36;
         ISOCountry.Country var174 = new ISOCountry.Country("PG", "Papua New Guinea");
         PAPUA_NEW_GUINEA = var174;
         ISOCountry.Country var107 = new ISOCountry.Country("PY", "Paraguay");
         PARAGUAY = var107;
         ISOCountry.Country var76 = new ISOCountry.Country("PE", "Peru");
         PERU = var76;
         ISOCountry.Country var63 = new ISOCountry.Country("PH", "Philippines");
         PHILIPPINES = var63;
         ISOCountry.Country var115 = new ISOCountry.Country("PN", "Pitcairn");
         PITCAIRN = var115;
         ISOCountry.Country var223 = new ISOCountry.Country("PL", "Poland");
         POLAND = var223;
         ISOCountry.Country var164 = new ISOCountry.Country("PT", "Portugal");
         PORTUGAL = var164;
         ISOCountry.Country var6 = new ISOCountry.Country("PR", "Puerto Rico");
         PUERTO_RICO = var6;
         ISOCountry.Country var113 = new ISOCountry.Country("QA", "Qatar");
         QATAR = var113;
         ISOCountry.Country var79 = new ISOCountry.Country("RE", "Union");
         REUNION = var79;
         ISOCountry.Country var111 = new ISOCountry.Country("RO", "Romania");
         ROMANIA = var111;
         ISOCountry.Country var204 = new ISOCountry.Country("RU", "Russia");
         RUSSIAN_FEDERATION = var204;
         ISOCountry.Country var44 = new ISOCountry.Country("RW", "Rwanda");
         RWANDA = var44;
         ISOCountry.Country var205 = new ISOCountry.Country("BL", "Lemy");
         SAINT_BARTHOLEMY = var205;
         ISOCountry.Country var77 = new ISOCountry.Country("SH", "St Helena");
         SAINT_HELENA = var77;
         ISOCountry.Country var201 = new ISOCountry.Country("KN", "St Kitts and Nevis");
         SAINT_KITTS_AND_NEVIS = var201;
         ISOCountry.Country var138 = new ISOCountry.Country("LC", "St Lucia");
         SAINT_LUCIA = var138;
         ISOCountry.Country var106 = new ISOCountry.Country("MF", "St Martin");
         SAINT_MARTIN = var106;
         ISOCountry.Country var239 = new ISOCountry.Country("PM", "St Pierre and Miquelon");
         SAINT_PIERRE_AND_MIQUELON = var239;
         ISOCountry.Country var168 = new ISOCountry.Country("VC", "St Vincent and the Grenadines");
         SAINT_VINCENT_AND_THE_GRENADINES = var168;
         ISOCountry.Country var48 = new ISOCountry.Country("WS", "Samoa");
         SAMOA = var48;
         ISOCountry.Country var24 = new ISOCountry.Country("SM", "San_Marino");
         SAN_MARINO = var24;
         ISOCountry.Country var146 = new ISOCountry.Country("ST", "Sao Tome and Principe");
         SAO_TOME_AND_PRINCIPE = var146;
         ISOCountry.Country var26 = new ISOCountry.Country("SA", "Saudi Arabia");
         SAUDI_ARABIA = var26;
         ISOCountry.Country var207 = new ISOCountry.Country("SN", "Senegal");
         SENEGAL = var207;
         ISOCountry.Country var156 = new ISOCountry.Country("RS", "Serbia");
         SERBIA = var156;
         ISOCountry.Country var14 = new ISOCountry.Country("SC", "Seychelles");
         SEYCHELLES = var14;
         ISOCountry.Country var175 = new ISOCountry.Country("SL", "Sierra Leone");
         SIERRA_LEONE = var175;
         ISOCountry.Country var232 = new ISOCountry.Country("SG", "Singapore");
         SINGAPORE = var232;
         ISOCountry.Country var34 = new ISOCountry.Country("SK", "Slovakia");
         SLOVAKIA = var34;
         ISOCountry.Country var56 = new ISOCountry.Country("SI", "Slovenia");
         SLOVENIA = var56;
         ISOCountry.Country var81 = new ISOCountry.Country("SB", "Solomon Islands");
         SOLOMON_ISLANDS = var81;
         ISOCountry.Country var21 = new ISOCountry.Country("SO", "Somalia");
         SOMALIA = var21;
         ISOCountry.Country var59 = new ISOCountry.Country("ZA", "South Africa");
         SOUTH_AFRICA = var59;
         ISOCountry.Country var229 = new ISOCountry.Country("GS", "South Georgia and the South Sandwich Islands");
         SOUTH_GEORGIA_AND_THE_SOUTH_SANDWICH_Islands = var229;
         ISOCountry.Country var217 = new ISOCountry.Country("ES", "Spain");
         SPAIN = var217;
         ISOCountry.Country var177 = new ISOCountry.Country("LK", "Sri Lanka");
         SRI_LANKA = var177;
         ISOCountry.Country var93 = new ISOCountry.Country("SD", "Sudan");
         SUDAN = var93;
         ISOCountry.Country var151 = new ISOCountry.Country("SR", "Suriname");
         SURINAME = var151;
         ISOCountry.Country var176 = new ISOCountry.Country("SJ", "Svalbard and Jan Mayen");
         SVALBARD_AND_JAN_MAYEN = var176;
         ISOCountry.Country var245 = new ISOCountry.Country("SZ", "Swaziland");
         SWAZILAND = var245;
         ISOCountry.Country var233 = new ISOCountry.Country("SE", "Sweden");
         SWEDEN = var233;
         ISOCountry.Country var87 = new ISOCountry.Country("CH", "Switzerland");
         SWITZERLAND = var87;
         ISOCountry.Country var218 = new ISOCountry.Country("SY", "Syria");
         SYRIA = var218;
         ISOCountry.Country var61 = new ISOCountry.Country("TW", "Taiwan");
         TAIWAN = var61;
         ISOCountry.Country var178 = new ISOCountry.Country("TJ", "Tajikistan");
         TAJIKISTAN = var178;
         ISOCountry.Country var194 = new ISOCountry.Country("TZ", "Tanzania");
         TANZANIA = var194;
         ISOCountry.Country var84 = new ISOCountry.Country("TH", "Thailand");
         THAILAND = var84;
         ISOCountry.Country var54 = new ISOCountry.Country("TL", "Timor Leste");
         TIMOR_LESTE = var54;
         ISOCountry.Country var173 = new ISOCountry.Country("TG", "Togo");
         TOGO = var173;
         ISOCountry.Country var162 = new ISOCountry.Country("TK", "Tokelau");
         TOKELAU = var162;
         ISOCountry.Country var165 = new ISOCountry.Country("TO", "Tonga");
         TONGA = var165;
         ISOCountry.Country var189 = new ISOCountry.Country("TT", "Trinidad and Tobago");
         TRINIDAD_AND_TOBAGO = var189;
         ISOCountry.Country var188 = new ISOCountry.Country("TN", "Tunisia");
         TUNISIA = var188;
         ISOCountry.Country var227 = new ISOCountry.Country("TR", "Turkey");
         TURKEY = var227;
         ISOCountry.Country var52 = new ISOCountry.Country("TM", "Turkmenistan");
         TURKMENISTAN = var52;
         ISOCountry.Country var139 = new ISOCountry.Country("TC", "Turks and Caicos Islands");
         TURKS_AND_CAICOS_ISLANDS = var139;
         ISOCountry.Country var148 = new ISOCountry.Country("TV", "Tuvalu");
         TUVALU = var148;
         ISOCountry.Country var60 = new ISOCountry.Country("UG", "Uganda");
         UGANDA = var60;
         ISOCountry.Country var234 = new ISOCountry.Country("UA", "Ukraine");
         UKRAINE = var234;
         ISOCountry.Country var38 = new ISOCountry.Country("AE", "United Arab Emirates");
         UNITED_ARAB_EMIRATES = var38;
         ISOCountry.Country var18 = new ISOCountry.Country("GB", "United Kingdom");
         UNITED_KINGDOM = var18;
         ISOCountry.Country var135 = new ISOCountry.Country("US", "United States");
         UNITED_STATES = var135;
         ISOCountry.Country var195 = new ISOCountry.Country("UM", "United States Minor Outlying Islands");
         UNITED_STATES_MINOR_OUTLYING_ISLANDS = var195;
         ISOCountry.Country var197 = new ISOCountry.Country("UY", "Uruguay");
         URUGUAY = var197;
         ISOCountry.Country var117 = new ISOCountry.Country("UZ", "Uzbekistan");
         UZBEKISTAN = var117;
         ISOCountry.Country var208 = new ISOCountry.Country("VU", "Vanuatu");
         VANUATU = var208;
         ISOCountry.Country var241 = new ISOCountry.Country("VA", "Vatican City");
         VATICAN_CITY = var241;
         ISOCountry.Country var209 = new ISOCountry.Country("VE", "Venezuela");
         VENEZUELA = var209;
         ISOCountry.Country var32 = new ISOCountry.Country("VN", "Vietnam");
         VIETNAM = var32;
         ISOCountry.Country var157 = new ISOCountry.Country("VG", "British Virgin Islands");
         VIRGIN_ISLANDS_BRITISH = var157;
         ISOCountry.Country var150 = new ISOCountry.Country("VI", "US Virgin Islands");
         VIRGIN_ISLANDS_US = var150;
         ISOCountry.Country var29 = new ISOCountry.Country("WF", "Wallis and Futuna");
         WALLIS_AND_FUTUNA = var29;
         ISOCountry.Country var186 = new ISOCountry.Country("EH", "Western Sahara");
         WESTERN_SAHARA = var186;
         ISOCountry.Country var213 = new ISOCountry.Country("YE", "Yemen");
         YEMEN = var213;
         ISOCountry.Country var99 = new ISOCountry.Country("ZM", "Zambia");
         ZAMBIA = var99;
         ISOCountry.Country var172 = new ISOCountry.Country("ZW", "Zimbabwe");
         ZIMBABWE = var172;
         $VALUES = new ISOCountry.Country[]{
            var49,
            var3,
            var116,
            var169,
            var154,
            var136,
            var2,
            var130,
            var228,
            var210,
            var50,
            var67,
            var214,
            var35,
            var180,
            var199,
            var224,
            var75,
            var238,
            var193,
            var97,
            var184,
            var158,
            var133,
            var64,
            var225,
            var134,
            var7,
            var5,
            var127,
            var89,
            var40,
            var181,
            var27,
            var28,
            var68,
            var145,
            var242,
            var104,
            var23,
            var152,
            var185,
            var121,
            var83,
            var47,
            var119,
            var166,
            var206,
            var98,
            var222,
            var143,
            var22,
            var102,
            var53,
            var45,
            var187,
            var190,
            var92,
            var57,
            var202,
            var37,
            var244,
            var13,
            var73,
            var230,
            var55,
            var219,
            var9,
            var1,
            var198,
            var122,
            var71,
            var65,
            var211,
            var171,
            var114,
            var62,
            var200,
            var39,
            var128,
            var105,
            var94,
            var8,
            var41,
            var70,
            var160,
            var80,
            var215,
            var25,
            var103,
            var170,
            var192,
            var43,
            var19,
            var108,
            var78,
            var153,
            var212,
            var243,
            var131,
            var46,
            var240,
            var231,
            var149,
            var179,
            var86,
            var96,
            var10,
            var109,
            var147,
            var132,
            var140,
            var124,
            var51,
            var196,
            var30,
            var82,
            var31,
            var144,
            var4,
            var125,
            var69,
            var42,
            var236,
            var235,
            var91,
            var182,
            var17,
            var163,
            var85,
            var141,
            var100,
            var110,
            var123,
            var12,
            var155,
            var15,
            var118,
            var183,
            var20,
            var11,
            var126,
            var88,
            var137,
            var191,
            var220,
            var95,
            var112,
            var66,
            var120,
            var161,
            var159,
            var90,
            var16,
            var203,
            var72,
            var33,
            var216,
            var142,
            var58,
            var129,
            var0,
            var101,
            var226,
            var237,
            var167,
            var221,
            var74,
            var36,
            var174,
            var107,
            var76,
            var63,
            var115,
            var223,
            var164,
            var6,
            var113,
            var79,
            var111,
            var204,
            var44,
            var205,
            var77,
            var201,
            var138,
            var106,
            var239,
            var168,
            var48,
            var24,
            var146,
            var26,
            var207,
            var156,
            var14,
            var175,
            var232,
            var34,
            var56,
            var81,
            var21,
            var59,
            var229,
            var217,
            var177,
            var93,
            var151,
            var176,
            var245,
            var233,
            var87,
            var218,
            var61,
            var178,
            var194,
            var84,
            var54,
            var173,
            var162,
            var165,
            var189,
            var188,
            var227,
            var52,
            var139,
            var148,
            var60,
            var234,
            var38,
            var18,
            var135,
            var195,
            var197,
            var117,
            var208,
            var241,
            var209,
            var32,
            var157,
            var150,
            var29,
            var186,
            var213,
            var99,
            var172
         };
      }

      private Country(String var3, String var4) {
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
