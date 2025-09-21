package org.jaudiotagger.audio.mp4;

public enum Mp4AtomIdentifier {
   ALAC,
   ALBM,
   AUTH,
   BPCC,
   BUFF,
   BXML,
   CCID,
   CDEF,
   CLSF,
   CMAP,
   CO64,
   COLR,
   CPRT,
   CRHD,
   CSLG,
   CTTS,
   CVRU,
   DCFD,
   DINF,
   DREF,
   DRMS,
   DSCP,
   DSGD,
   DSTG,
   EDTS,
   ELST,
   ESDS,
   FECI,
   FECR,
   FIIN,
   FIRE,
   FPAR,
   FREE,
   FRMA,
   FTYP,
   GITN,
   GNRE,
   GRPI,
   HDLR,
   HMHD,
   HNTI,
   ICNU,
   ID32,
   IDAT,
   IHDR,
   IINF,
   ILOC,
   ILST,
   IMIF,
   INFU,
   IODS,
   IPHD,
   IPMC,
   IPRO,
   IREF,
   JP2C,
   JP2H,
   JP2I,
   KYWD,
   LOCI,
   LRCU,
   M7HD,
   MDAT,
   MDHD,
   MDIA,
   MDRI,
   MECO,
   MEHD,
   MERE,
   META,
   MFHD,
   MFRA,
   MFRO,
   MINF,
   MJHD,
   MOOF,
   MOOV,
   MP4A,
   MVCG,
   MVCI,
   MVEX,
   MVHD,
   MVRA,
   NMHD,
   OCHD,
   ODAF,
   ODDA,
   ODHD,
   ODHE,
   ODRB,
   ODRM,
   ODTT,
   OHDR,
   PADB,
   PAEN,
   PCLR,
   PDIN,
   PERF,
   PITM,
   RESC,
   RESD,
   RTNG,
   SBGP,
   SCHI,
   SCHM,
   SDEP,
   SDHD,
   SDTP,
   SDVP,
   SEGR,
   SGPD,
   SIDX,
   SINF,
   SKIP,
   SMHD,
   SRMB,
   SRMC,
   SRPP,
   STBL,
   STCO,
   STDP,
   STSC,
   STSD,
   STSH,
   STSS,
   STSZ,
   STTS,
   STYP,
   STZ2,
   SUBS,
   SWTC,
   TAGS,
   TFAD,
   TFHD,
   TFMA,
   TFRA,
   TIBR,
   TIRI,
   TITL,
   TKHD,
   TRAF,
   TRAK,
   TREF,
   TREX,
   TRGR,
   TRUN,
   TSEL,
   UDTA,
   UINF,
   ULST,
   URL$20,
   UUID,
   VMHD,
   VWDI,
   XML$20,
   YRRC;

   private static final Mp4AtomIdentifier[] $VALUES;
   private String description;
   private String fieldName;

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      Mp4AtomIdentifier var14 = new Mp4AtomIdentifier("alac", "Apple Lossless File");
      ALAC = var14;
      Mp4AtomIdentifier var62 = new Mp4AtomIdentifier("albm", "Album title and track number (user-data)");
      ALBM = var62;
      Mp4AtomIdentifier var37 = new Mp4AtomIdentifier("auth", "Media author name (user-data)");
      AUTH = var37;
      Mp4AtomIdentifier var30 = new Mp4AtomIdentifier("bpcc", "Bits per component");
      BPCC = var30;
      Mp4AtomIdentifier var146 = new Mp4AtomIdentifier("buff", "Buffering information");
      BUFF = var146;
      Mp4AtomIdentifier var139 = new Mp4AtomIdentifier("bxml", "Binary XML container");
      BXML = var139;
      Mp4AtomIdentifier var110 = new Mp4AtomIdentifier("ccid", "OMA DRM Content ID");
      CCID = var110;
      Mp4AtomIdentifier var21 = new Mp4AtomIdentifier("cdef", "Type and ordering of the components within the codestream");
      CDEF = var21;
      Mp4AtomIdentifier var49 = new Mp4AtomIdentifier("clsf", "Media classification (user-data)");
      CLSF = var49;
      Mp4AtomIdentifier var15 = new Mp4AtomIdentifier("cmap", "Mapping between a palette and codestream components");
      CMAP = var15;
      Mp4AtomIdentifier var5 = new Mp4AtomIdentifier("co64", "64-bit chunk offset");
      CO64 = var5;
      Mp4AtomIdentifier var84 = new Mp4AtomIdentifier("colr", "Specifies the colourspace of the image");
      COLR = var84;
      Mp4AtomIdentifier var56 = new Mp4AtomIdentifier("cprt", "Copyright etc. (user-data)");
      CPRT = var56;
      Mp4AtomIdentifier var125 = new Mp4AtomIdentifier("crhd", "Reserved for ClockReferenceStream header");
      CRHD = var125;
      Mp4AtomIdentifier var135 = new Mp4AtomIdentifier("cslg", "Composition to decode timeline mapping");
      CSLG = var135;
      Mp4AtomIdentifier var1 = new Mp4AtomIdentifier("ctts", "(composition) time to sample");
      CTTS = var1;
      Mp4AtomIdentifier var82 = new Mp4AtomIdentifier("cvru", "OMA DRM Cover URI");
      CVRU = var82;
      Mp4AtomIdentifier var36 = new Mp4AtomIdentifier("dcfD", "Marlin DCF Duration, user-data atom type");
      DCFD = var36;
      Mp4AtomIdentifier var60 = new Mp4AtomIdentifier("dinf", "Data information box, container");
      DINF = var60;
      Mp4AtomIdentifier var64 = new Mp4AtomIdentifier("dref", "Data reference box, declares source(s) of media data in track");
      DREF = var64;
      Mp4AtomIdentifier var77 = new Mp4AtomIdentifier("drms", "DRM protected File");
      DRMS = var77;
      Mp4AtomIdentifier var6 = new Mp4AtomIdentifier("dscp", "Media description (user-data)");
      DSCP = var6;
      Mp4AtomIdentifier var93 = new Mp4AtomIdentifier("dsgd", "DVB Sample Group Description Box");
      DSGD = var93;
      Mp4AtomIdentifier var144 = new Mp4AtomIdentifier("dstg", "DVB Sample to Group Box");
      DSTG = var144;
      Mp4AtomIdentifier var46 = new Mp4AtomIdentifier("edts", "Edit list container");
      EDTS = var46;
      Mp4AtomIdentifier var53 = new Mp4AtomIdentifier("elst", "An edit list");
      ELST = var53;
      Mp4AtomIdentifier var17 = new Mp4AtomIdentifier("esds", "Track codec specific information");
      ESDS = var17;
      Mp4AtomIdentifier var106 = new Mp4AtomIdentifier("feci", "FEC Informatiom");
      FECI = var106;
      Mp4AtomIdentifier var4 = new Mp4AtomIdentifier("fecr", "FEC Reservoir");
      FECR = var4;
      Mp4AtomIdentifier var153 = new Mp4AtomIdentifier("fiin", "FD Item Information");
      FIIN = var153;
      Mp4AtomIdentifier var39 = new Mp4AtomIdentifier("fire", "File Reservoir");
      FIRE = var39;
      Mp4AtomIdentifier var68 = new Mp4AtomIdentifier("fpar", "File Partition");
      FPAR = var68;
      Mp4AtomIdentifier var26 = new Mp4AtomIdentifier("free", "Padding");
      FREE = var26;
      Mp4AtomIdentifier var45 = new Mp4AtomIdentifier("frma", "Original format box");
      FRMA = var45;
      Mp4AtomIdentifier var51 = new Mp4AtomIdentifier("ftyp", "File type Identification");
      FTYP = var51;
      Mp4AtomIdentifier var97 = new Mp4AtomIdentifier("gitn", "Group ID to name");
      GITN = var97;
      Mp4AtomIdentifier var119 = new Mp4AtomIdentifier("gnre", "Media genre (user-data)");
      GNRE = var119;
      Mp4AtomIdentifier var43 = new Mp4AtomIdentifier("grpi", "OMA DRM Group ID");
      GRPI = var43;
      Mp4AtomIdentifier var96 = new Mp4AtomIdentifier("hdlr", "Metadata Handler");
      HDLR = var96;
      Mp4AtomIdentifier var85 = new Mp4AtomIdentifier("hmhd", "Hint media header, overall information (hint track only)");
      HMHD = var85;
      Mp4AtomIdentifier var111 = new Mp4AtomIdentifier("hnti", "Hint tracks to aid a streaming server in remuxing the M4A file to an RTP stream.");
      HNTI = var111;
      Mp4AtomIdentifier var141 = new Mp4AtomIdentifier("icnu", "OMA DRM Icon URI");
      ICNU = var141;
      Mp4AtomIdentifier var149 = new Mp4AtomIdentifier("ID32", "ID3 version 2 container");
      ID32 = var149;
      Mp4AtomIdentifier var29 = new Mp4AtomIdentifier("idat", "Item data");
      IDAT = var29;
      Mp4AtomIdentifier var11 = new Mp4AtomIdentifier("ihdr", "Image Header");
      IHDR = var11;
      Mp4AtomIdentifier var98 = new Mp4AtomIdentifier("iinf", "item information");
      IINF = var98;
      Mp4AtomIdentifier var41 = new Mp4AtomIdentifier("iloc", "item location");
      ILOC = var41;
      Mp4AtomIdentifier var140 = new Mp4AtomIdentifier("ilst", "MetaInformation Optional");
      ILST = var140;
      Mp4AtomIdentifier var115 = new Mp4AtomIdentifier("imif", "IPMP Information box");
      IMIF = var115;
      Mp4AtomIdentifier var78 = new Mp4AtomIdentifier("infu", "OMA DRM Info URL");
      INFU = var78;
      Mp4AtomIdentifier var134 = new Mp4AtomIdentifier("iods", "Object Descriptor container box");
      IODS = var134;
      Mp4AtomIdentifier var44 = new Mp4AtomIdentifier("iphd", "reserved for IPMP Stream header");
      IPHD = var44;
      Mp4AtomIdentifier var33 = new Mp4AtomIdentifier("ipmc", "IPMP Control Box");
      IPMC = var33;
      Mp4AtomIdentifier var92 = new Mp4AtomIdentifier("ipro", "Item protection");
      IPRO = var92;
      Mp4AtomIdentifier var108 = new Mp4AtomIdentifier("iref", "Item reference");
      IREF = var108;
      Mp4AtomIdentifier var38 = new Mp4AtomIdentifier("jp2c", "JPEG 2000 contiguous codestream");
      JP2C = var38;
      Mp4AtomIdentifier var83 = new Mp4AtomIdentifier("jp2h", "Header");
      JP2H = var83;
      Mp4AtomIdentifier var95 = new Mp4AtomIdentifier("jp2i", "Intellectual property information");
      JP2I = var95;
      Mp4AtomIdentifier var150 = new Mp4AtomIdentifier("kywd", "Media keywords (user-data)");
      KYWD = var150;
      Mp4AtomIdentifier var107 = new Mp4AtomIdentifier("loci", "Media location information (user-data)");
      LOCI = var107;
      Mp4AtomIdentifier var72 = new Mp4AtomIdentifier("lrcu", "OMA DRM Lyrics URI");
      LRCU = var72;
      Mp4AtomIdentifier var127 = new Mp4AtomIdentifier("m7hd", "Reserved for MPEG7Stream header");
      M7HD = var127;
      Mp4AtomIdentifier var136 = new Mp4AtomIdentifier("mdat", "Audio Data");
      MDAT = var136;
      Mp4AtomIdentifier var59 = new Mp4AtomIdentifier("mdhd", "Media Header");
      MDHD = var59;
      Mp4AtomIdentifier var87 = new Mp4AtomIdentifier("mdia", "Container for the media information in a track");
      MDIA = var87;
      Mp4AtomIdentifier var7 = new Mp4AtomIdentifier("mdri", "Mutable DRM information");
      MDRI = var7;
      Mp4AtomIdentifier var40 = new Mp4AtomIdentifier("meco", "Additional metadata container");
      MECO = var40;
      Mp4AtomIdentifier var2 = new Mp4AtomIdentifier("mehd", "Movie extends header box");
      MEHD = var2;
      Mp4AtomIdentifier var10 = new Mp4AtomIdentifier("mere", "Metabox relation");
      MERE = var10;
      Mp4AtomIdentifier var55 = new Mp4AtomIdentifier("meta", "MetaInformation");
      META = var55;
      Mp4AtomIdentifier var47 = new Mp4AtomIdentifier("mfhd", "Movie fragment header");
      MFHD = var47;
      Mp4AtomIdentifier var101 = new Mp4AtomIdentifier("mfra", "Movie fragment random access ");
      MFRA = var101;
      Mp4AtomIdentifier var90 = new Mp4AtomIdentifier("mfro", "Movie fragment random access offset");
      MFRO = var90;
      Mp4AtomIdentifier var86 = new Mp4AtomIdentifier("minf", "Media information container");
      MINF = var86;
      Mp4AtomIdentifier var42 = new Mp4AtomIdentifier("mjhd", "Reserved for MPEG-J Stream header");
      MJHD = var42;
      Mp4AtomIdentifier var117 = new Mp4AtomIdentifier("moof", "Movie fragment");
      MOOF = var117;
      Mp4AtomIdentifier var126 = new Mp4AtomIdentifier("moov", "Container for all the meta-data");
      MOOV = var126;
      Mp4AtomIdentifier var52 = new Mp4AtomIdentifier("mp4a", "AAC Audio");
      MP4A = var52;
      Mp4AtomIdentifier var132 = new Mp4AtomIdentifier("mvcg", "Multiview group");
      MVCG = var132;
      Mp4AtomIdentifier var61 = new Mp4AtomIdentifier("mvci", "Multiview Information");
      MVCI = var61;
      Mp4AtomIdentifier var0 = new Mp4AtomIdentifier("mvex", "Movie extends box");
      MVEX = var0;
      Mp4AtomIdentifier var48 = new Mp4AtomIdentifier("mvhd", "Movie Header");
      MVHD = var48;
      Mp4AtomIdentifier var151 = new Mp4AtomIdentifier("mvra", "Multiview Relation Attribute");
      MVRA = var151;
      Mp4AtomIdentifier var113 = new Mp4AtomIdentifier("nmhd", "Null media header, overall information (some tracks only)");
      NMHD = var113;
      Mp4AtomIdentifier var50 = new Mp4AtomIdentifier("ochd", "Reserved for ObjectContentInfoStream header");
      OCHD = var50;
      Mp4AtomIdentifier var70 = new Mp4AtomIdentifier("odaf", "OMA DRM Access Unit Format");
      ODAF = var70;
      Mp4AtomIdentifier var103 = new Mp4AtomIdentifier("odda", "OMA DRM Content Object");
      ODDA = var103;
      Mp4AtomIdentifier var147 = new Mp4AtomIdentifier("odhd", "Reserved for ObjectDescriptorStream header");
      ODHD = var147;
      Mp4AtomIdentifier var79 = new Mp4AtomIdentifier("odhe", "OMA DRM Discrete Media Headers");
      ODHE = var79;
      Mp4AtomIdentifier var148 = new Mp4AtomIdentifier("odrb", "OMA DRM Rights Object");
      ODRB = var148;
      Mp4AtomIdentifier var34 = new Mp4AtomIdentifier("odrm", "OMA DRM Container");
      ODRM = var34;
      Mp4AtomIdentifier var76 = new Mp4AtomIdentifier("odtt", "OMA DRM Transaction Tracking");
      ODTT = var76;
      Mp4AtomIdentifier var8 = new Mp4AtomIdentifier("ohdr", "OMA DRM Common headers");
      OHDR = var8;
      Mp4AtomIdentifier var104 = new Mp4AtomIdentifier("padb", "Sample padding bits");
      PADB = var104;
      Mp4AtomIdentifier var12 = new Mp4AtomIdentifier("paen", "Partition Entry");
      PAEN = var12;
      Mp4AtomIdentifier var65 = new Mp4AtomIdentifier("pclr", "palette which maps a single component in index space to a multiple- component image");
      PCLR = var65;
      Mp4AtomIdentifier var128 = new Mp4AtomIdentifier("pdin", "Progressive download information");
      PDIN = var128;
      Mp4AtomIdentifier var63 = new Mp4AtomIdentifier("perf", "Media performer name (user-data)");
      PERF = var63;
      Mp4AtomIdentifier var114 = new Mp4AtomIdentifier("pitm", "Primary item reference");
      PITM = var114;
      Mp4AtomIdentifier var20 = new Mp4AtomIdentifier("resc", "Grid resolution at which the image was captured");
      RESC = var20;
      Mp4AtomIdentifier var154 = new Mp4AtomIdentifier("resd", "Default grid resolution at which the image should be displayed");
      RESD = var154;
      Mp4AtomIdentifier var80 = new Mp4AtomIdentifier("rtng", "Media rating (user-data)");
      RTNG = var80;
      Mp4AtomIdentifier var155 = new Mp4AtomIdentifier("sbgp", "Sample to Group box");
      SBGP = var155;
      Mp4AtomIdentifier var116 = new Mp4AtomIdentifier("schi", "Scheme information box");
      SCHI = var116;
      Mp4AtomIdentifier var88 = new Mp4AtomIdentifier("schm", "Scheme type box");
      SCHM = var88;
      Mp4AtomIdentifier var130 = new Mp4AtomIdentifier("sdep", "Sample dependency");
      SDEP = var130;
      Mp4AtomIdentifier var54 = new Mp4AtomIdentifier("sdhd", "Reserved for SceneDescriptionStream header");
      SDHD = var54;
      Mp4AtomIdentifier var112 = new Mp4AtomIdentifier("sdtp", "Independent and Disposable Samples Box");
      SDTP = var112;
      Mp4AtomIdentifier var58 = new Mp4AtomIdentifier("sdvp", "SD Profile Box");
      SDVP = var58;
      Mp4AtomIdentifier var28 = new Mp4AtomIdentifier("segr", "File delivery session group");
      SEGR = var28;
      Mp4AtomIdentifier var131 = new Mp4AtomIdentifier("sgpd", "Sample group definition box");
      SGPD = var131;
      Mp4AtomIdentifier var142 = new Mp4AtomIdentifier("sidx", "Segment Index Box");
      SIDX = var142;
      Mp4AtomIdentifier var143 = new Mp4AtomIdentifier("sinf", "Protection scheme information box");
      SINF = var143;
      Mp4AtomIdentifier var145 = new Mp4AtomIdentifier("skip", "Free space");
      SKIP = var145;
      Mp4AtomIdentifier var69 = new Mp4AtomIdentifier("smhd", "Sound media header, overall information (sound track only)");
      SMHD = var69;
      Mp4AtomIdentifier var121 = new Mp4AtomIdentifier("srmb", "System Renewability Message");
      SRMB = var121;
      Mp4AtomIdentifier var152 = new Mp4AtomIdentifier("srmc", "System Renewability Message container");
      SRMC = var152;
      Mp4AtomIdentifier var94 = new Mp4AtomIdentifier("srpp", "STRP Process");
      SRPP = var94;
      Mp4AtomIdentifier var3 = new Mp4AtomIdentifier("stbl", "Sample table box, container for the time/space map");
      STBL = var3;
      Mp4AtomIdentifier var66 = new Mp4AtomIdentifier("stco", "Offsets into Audio Data");
      STCO = var66;
      Mp4AtomIdentifier var25 = new Mp4AtomIdentifier("stdp", "Sample degradation priority");
      STDP = var25;
      Mp4AtomIdentifier var120 = new Mp4AtomIdentifier("stsc", "Sample-to-chunk, partial data-offset information");
      STSC = var120;
      Mp4AtomIdentifier var81 = new Mp4AtomIdentifier("stsd", "Sample descriptions (codec types, initialization etc.)");
      STSD = var81;
      Mp4AtomIdentifier var75 = new Mp4AtomIdentifier("stsh", "Shadow sync sample table");
      STSH = var75;
      Mp4AtomIdentifier var99 = new Mp4AtomIdentifier("stss", "Sync sample table (random access points)");
      STSS = var99;
      Mp4AtomIdentifier var71 = new Mp4AtomIdentifier("stsz", "Sample sizes (framing)");
      STSZ = var71;
      Mp4AtomIdentifier var27 = new Mp4AtomIdentifier("stts", "(decoding) time-to-sample");
      STTS = var27;
      Mp4AtomIdentifier var16 = new Mp4AtomIdentifier("styp", "Segment Type Box");
      STYP = var16;
      Mp4AtomIdentifier var73 = new Mp4AtomIdentifier("stz2", "Compact sample sizes (framing)");
      STZ2 = var73;
      Mp4AtomIdentifier var22 = new Mp4AtomIdentifier("subs", "Sub-sample information");
      SUBS = var22;
      Mp4AtomIdentifier var67 = new Mp4AtomIdentifier("swtc", "Multiview Group Relation");
      SWTC = var67;
      Mp4AtomIdentifier var138 = new Mp4AtomIdentifier("tags", "Nero Encoder Tags");
      TAGS = var138;
      Mp4AtomIdentifier var137 = new Mp4AtomIdentifier("tfad", "Track fragment adjustment box");
      TFAD = var137;
      Mp4AtomIdentifier var118 = new Mp4AtomIdentifier("tfhd", "Track fragment header");
      TFHD = var118;
      Mp4AtomIdentifier var57 = new Mp4AtomIdentifier("tfma", "Track fragment media adjustment box");
      TFMA = var57;
      Mp4AtomIdentifier var18 = new Mp4AtomIdentifier("tfra", "Track fragment radom access");
      TFRA = var18;
      Mp4AtomIdentifier var102 = new Mp4AtomIdentifier("tibr", "Tier Bit rate");
      TIBR = var102;
      Mp4AtomIdentifier var129 = new Mp4AtomIdentifier("tiri", "Tier Information");
      TIRI = var129;
      Mp4AtomIdentifier var74 = new Mp4AtomIdentifier("titl", "Media title (user-data)");
      TITL = var74;
      Mp4AtomIdentifier var23 = new Mp4AtomIdentifier("tkhd", "Track header, overall information about the track");
      TKHD = var23;
      Mp4AtomIdentifier var24 = new Mp4AtomIdentifier("traf", "Track fragment");
      TRAF = var24;
      Mp4AtomIdentifier var31 = new Mp4AtomIdentifier("trak", "Track");
      TRAK = var31;
      Mp4AtomIdentifier var9 = new Mp4AtomIdentifier("tref", "Track reference container");
      TREF = var9;
      Mp4AtomIdentifier var13 = new Mp4AtomIdentifier("trex", "Track extends defaults");
      TREX = var13;
      Mp4AtomIdentifier var123 = new Mp4AtomIdentifier("trgr", "Track grouping information");
      TRGR = var123;
      Mp4AtomIdentifier var35 = new Mp4AtomIdentifier("trun", "Track fragment run");
      TRUN = var35;
      Mp4AtomIdentifier var89 = new Mp4AtomIdentifier("tsel", "Track selection (user-data)");
      TSEL = var89;
      Mp4AtomIdentifier var100 = new Mp4AtomIdentifier("udta", "User Data");
      UDTA = var100;
      Mp4AtomIdentifier var124 = new Mp4AtomIdentifier("uinf", "A tool by which a vendor may provide access to additional information associated with a UUID");
      UINF = var124;
      Mp4AtomIdentifier var32 = new Mp4AtomIdentifier("ulst", "A list of UUID’s");
      ULST = var32;
      Mp4AtomIdentifier var109 = new Mp4AtomIdentifier("url$20", "a URL");
      URL$20 = var109;
      Mp4AtomIdentifier var19 = new Mp4AtomIdentifier("uuid", "User-extension box");
      UUID = var19;
      Mp4AtomIdentifier var105 = new Mp4AtomIdentifier("vmhd", "video media header, overall information (video track only)");
      VMHD = var105;
      Mp4AtomIdentifier var91 = new Mp4AtomIdentifier("vwdi", "Multiview Scene Information");
      VWDI = var91;
      Mp4AtomIdentifier var122 = new Mp4AtomIdentifier("xml$20", "a tool by which vendors can add XML formatted information");
      XML$20 = var122;
      Mp4AtomIdentifier var133 = new Mp4AtomIdentifier("yrrc", "Year when media was recorded (user-data)");
      YRRC = var133;
      $VALUES = new Mp4AtomIdentifier[]{
         var14,
         var62,
         var37,
         var30,
         var146,
         var139,
         var110,
         var21,
         var49,
         var15,
         var5,
         var84,
         var56,
         var125,
         var135,
         var1,
         var82,
         var36,
         var60,
         var64,
         var77,
         var6,
         var93,
         var144,
         var46,
         var53,
         var17,
         var106,
         var4,
         var153,
         var39,
         var68,
         var26,
         var45,
         var51,
         var97,
         var119,
         var43,
         var96,
         var85,
         var111,
         var141,
         var149,
         var29,
         var11,
         var98,
         var41,
         var140,
         var115,
         var78,
         var134,
         var44,
         var33,
         var92,
         var108,
         var38,
         var83,
         var95,
         var150,
         var107,
         var72,
         var127,
         var136,
         var59,
         var87,
         var7,
         var40,
         var2,
         var10,
         var55,
         var47,
         var101,
         var90,
         var86,
         var42,
         var117,
         var126,
         var52,
         var132,
         var61,
         var0,
         var48,
         var151,
         var113,
         var50,
         var70,
         var103,
         var147,
         var79,
         var148,
         var34,
         var76,
         var8,
         var104,
         var12,
         var65,
         var128,
         var63,
         var114,
         var20,
         var154,
         var80,
         var155,
         var116,
         var88,
         var130,
         var54,
         var112,
         var58,
         var28,
         var131,
         var142,
         var143,
         var145,
         var69,
         var121,
         var152,
         var94,
         var3,
         var66,
         var25,
         var120,
         var81,
         var75,
         var99,
         var71,
         var27,
         var16,
         var73,
         var22,
         var67,
         var138,
         var137,
         var118,
         var57,
         var18,
         var102,
         var129,
         var74,
         var23,
         var24,
         var31,
         var9,
         var13,
         var123,
         var35,
         var89,
         var100,
         var124,
         var32,
         var109,
         var19,
         var105,
         var91,
         var122,
         var133
      };
   }

   private Mp4AtomIdentifier(String var3, String var4) {
      this.fieldName = var3;
      this.description = var4;
   }

   public String getDescription() {
      return this.description;
   }

   public String getFieldName() {
      return this.fieldName;
   }
}
