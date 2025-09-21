package com.alibaba.fastjson.parser;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.JSONPObject;
import com.alibaba.fastjson.JSONPath;
import com.alibaba.fastjson.PropertyNamingStrategy;
import com.alibaba.fastjson.TypeReference;
import com.alibaba.fastjson.annotation.JSONCreator;
import com.alibaba.fastjson.annotation.JSONField;
import com.alibaba.fastjson.annotation.JSONType;
import com.alibaba.fastjson.parser.deserializer.ASMDeserializerFactory;
import com.alibaba.fastjson.parser.deserializer.ArrayListTypeFieldDeserializer;
import com.alibaba.fastjson.parser.deserializer.AutowiredObjectDeserializer;
import com.alibaba.fastjson.parser.deserializer.DefaultFieldDeserializer;
import com.alibaba.fastjson.parser.deserializer.EnumCreatorDeserializer;
import com.alibaba.fastjson.parser.deserializer.EnumDeserializer;
import com.alibaba.fastjson.parser.deserializer.FieldDeserializer;
import com.alibaba.fastjson.parser.deserializer.JSONPDeserializer;
import com.alibaba.fastjson.parser.deserializer.JavaBeanDeserializer;
import com.alibaba.fastjson.parser.deserializer.JavaObjectDeserializer;
import com.alibaba.fastjson.parser.deserializer.Jdk8DateCodec;
import com.alibaba.fastjson.parser.deserializer.MapDeserializer;
import com.alibaba.fastjson.parser.deserializer.NumberDeserializer;
import com.alibaba.fastjson.parser.deserializer.ObjectDeserializer;
import com.alibaba.fastjson.parser.deserializer.OptionalCodec;
import com.alibaba.fastjson.parser.deserializer.PropertyProcessable;
import com.alibaba.fastjson.parser.deserializer.PropertyProcessableDeserializer;
import com.alibaba.fastjson.parser.deserializer.SqlDateDeserializer;
import com.alibaba.fastjson.parser.deserializer.StackTraceElementDeserializer;
import com.alibaba.fastjson.parser.deserializer.ThrowableDeserializer;
import com.alibaba.fastjson.parser.deserializer.TimeDeserializer;
import com.alibaba.fastjson.serializer.AtomicCodec;
import com.alibaba.fastjson.serializer.AwtCodec;
import com.alibaba.fastjson.serializer.BigDecimalCodec;
import com.alibaba.fastjson.serializer.BigIntegerCodec;
import com.alibaba.fastjson.serializer.BooleanCodec;
import com.alibaba.fastjson.serializer.ByteBufferCodec;
import com.alibaba.fastjson.serializer.CalendarCodec;
import com.alibaba.fastjson.serializer.CharArrayCodec;
import com.alibaba.fastjson.serializer.CharacterCodec;
import com.alibaba.fastjson.serializer.CollectionCodec;
import com.alibaba.fastjson.serializer.DateCodec;
import com.alibaba.fastjson.serializer.FloatCodec;
import com.alibaba.fastjson.serializer.GuavaCodec;
import com.alibaba.fastjson.serializer.IntegerCodec;
import com.alibaba.fastjson.serializer.JodaCodec;
import com.alibaba.fastjson.serializer.LongCodec;
import com.alibaba.fastjson.serializer.MiscCodec;
import com.alibaba.fastjson.serializer.ObjectArrayCodec;
import com.alibaba.fastjson.serializer.ReferenceCodec;
import com.alibaba.fastjson.serializer.StringCodec;
import com.alibaba.fastjson.spi.Module;
import com.alibaba.fastjson.support.moneta.MonetaCodec;
import com.alibaba.fastjson.util.ASMClassLoader;
import com.alibaba.fastjson.util.ASMUtils;
import com.alibaba.fastjson.util.FieldInfo;
import com.alibaba.fastjson.util.Function;
import com.alibaba.fastjson.util.IOUtils;
import com.alibaba.fastjson.util.IdentityHashMap;
import com.alibaba.fastjson.util.JavaBeanInfo;
import com.alibaba.fastjson.util.ModuleUtil;
import com.alibaba.fastjson.util.ParameterizedTypeImpl;
import com.alibaba.fastjson.util.ServiceLoader;
import com.alibaba.fastjson.util.TypeUtils;
import java.io.Closeable;
import java.io.File;
import java.io.Serializable;
import java.lang.ref.SoftReference;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.URI;
import java.net.URL;
import java.nio.charset.Charset;
import java.security.AccessControlException;
import java.sql.Date;
import java.sql.Time;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collection;
import java.util.Currency;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Properties;
import java.util.Set;
import java.util.TimeZone;
import java.util.TreeMap;
import java.util.UUID;
import java.util.Map.Entry;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicIntegerArray;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;
import java.util.concurrent.atomic.AtomicReference;
import java.util.regex.Pattern;
import javax.xml.datatype.XMLGregorianCalendar;

public class ParserConfig {
   public static final String AUTOTYPE_ACCEPT = "fastjson.parser.autoTypeAccept";
   public static final String AUTOTYPE_SUPPORT_PROPERTY = "fastjson.parser.autoTypeSupport";
   public static final boolean AUTO_SUPPORT = "true".equals(IOUtils.getStringProperty("fastjson.parser.autoTypeSupport"));
   private static final String[] AUTO_TYPE_ACCEPT_LIST;
   public static final String[] DENYS = splitItemsFormProperty(IOUtils.getStringProperty("fastjson.parser.deny"));
   public static final String[] DENYS_INTERNAL = splitItemsFormProperty(IOUtils.getStringProperty("fastjson.parser.deny.internal"));
   public static final String DENY_PROPERTY = "fastjson.parser.deny";
   public static final String DENY_PROPERTY_INTERNAL = "fastjson.parser.deny.internal";
   private static final long[] INTERNAL_WHITELIST_HASHCODES;
   public static final boolean SAFE_MODE = "true".equals(IOUtils.getStringProperty("fastjson.parser.safeMode"));
   public static final String SAFE_MODE_PROPERTY = "fastjson.parser.safeMode";
   private static boolean awtError;
   public static ParserConfig global;
   private static boolean guavaError;
   private static Function<Class<?>, Boolean> isPrimitiveFuncation;
   private static boolean jdk8Error;
   private static boolean jodaError;
   private long[] acceptHashCodes;
   private boolean asmEnable;
   protected ASMDeserializerFactory asmFactory;
   private volatile List<ParserConfig.AutoTypeCheckHandler> autoTypeCheckHandlers;
   private boolean autoTypeSupport;
   public boolean compatibleWithJavaBean;
   protected ClassLoader defaultClassLoader;
   private long[] denyHashCodes;
   private final IdentityHashMap<Type, ObjectDeserializer> deserializers = new IdentityHashMap<>();
   public final boolean fieldBased;
   private final Callable<Void> initDeserializersWithJavaSql;
   private long[] internalDenyHashCodes;
   private boolean jacksonCompatible;
   private final IdentityHashMap<Type, IdentityHashMap<Type, ObjectDeserializer>> mixInDeserializers = new IdentityHashMap<>(16);
   private List<Module> modules;
   public PropertyNamingStrategy propertyNamingStrategy;
   private boolean safeMode;
   public final SymbolTable symbolTable;
   private final ConcurrentMap<String, Class<?>> typeMapping = new ConcurrentHashMap<>(16, 0.75F, 1);

   static {
      String[] var1 = splitItemsFormProperty(IOUtils.getStringProperty("fastjson.parser.autoTypeAccept"));
      String[] var0 = var1;
      if (var1 == null) {
         var0 = new String[0];
      }

      AUTO_TYPE_ACCEPT_LIST = var0;
      INTERNAL_WHITELIST_HASHCODES = new long[]{
         -9013707057526259810L,
         -8773806119481270567L,
         -8421588593326113468L,
         -8070393259084821111L,
         -7858127399773263546L,
         -7043543676283957292L,
         -6976602508726000783L,
         -6293031534589903644L,
         -6081111809668363619L,
         -5779433778261875721L,
         -5399450433995651784L,
         -4540135604787511831L,
         -4207865850564917696L,
         -3950343444501679205L,
         -3714900953609113456L,
         -3393714734093696063L,
         -3378497329992063044L,
         -2631228350337215662L,
         -2551988546877734201L,
         -2473987886800209058L,
         -2265617974881722705L,
         -1759511109484434299L,
         -1477946458560579955L,
         -816725787720647462L,
         -520183782617964618L,
         59775428743665658L,
         484499585846206473L,
         532945107123976213L,
         711449177569584898L,
         829148494126372070L,
         956883420092542580L,
         1233162291719202522L,
         1696465274354442213L,
         1863557081881630420L,
         2238472697200138595L,
         2380202963256720577L,
         2643099543618286743L,
         2793877891138577121L,
         3804572268889088203L,
         4567982875926242015L,
         4784070066737926537L,
         4960004821520561233L,
         5348524593377618456L,
         5454920836284873808L,
         5695987590363189151L,
         6073645722991901167L,
         6114875255374330593L,
         6137737446243999215L,
         6160752908990493848L,
         6939315124833099497L,
         7048426940343117278L,
         7267793227937552092L,
         8331868837379820532L,
         8357451534615459155L,
         8890227807433646566L,
         9166532985682478006L,
         9215131087512669423L
      };
      global = new ParserConfig();
      awtError = false;
      jdk8Error = false;
      jodaError = false;
      guavaError = false;
      isPrimitiveFuncation = new Function<Class<?>, Boolean>() {
         public Boolean apply(Class<?> var1) {
            boolean var2;
            if (var1 != Date.class && var1 != Time.class && var1 != Timestamp.class) {
               var2 = false;
            } else {
               var2 = true;
            }

            return var2;
         }
      };
   }

   public ParserConfig() {
      this(false);
   }

   public ParserConfig(ASMDeserializerFactory var1) {
      this(var1, null, false);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   private ParserConfig(ASMDeserializerFactory var1, ClassLoader var2, boolean var3) {
      this.asmEnable = ASMUtils.IS_ANDROID ^ true;
      this.symbolTable = new SymbolTable(4096);
      this.autoTypeSupport = AUTO_SUPPORT;
      this.jacksonCompatible = false;
      this.compatibleWithJavaBean = TypeUtils.compatibleWithJavaBean;
      this.modules = new ArrayList<>();
      this.safeMode = SAFE_MODE;
      this.denyHashCodes = new long[]{
         -9164606388214699518L,
         -8720046426850100497L,
         -8649961213709896794L,
         -8165637398350707645L,
         -8109300701639721088L,
         -7966123100503199569L,
         -7921218830998286408L,
         -7775351613326101303L,
         -7768608037458185275L,
         -7766605818834748097L,
         -6835437086156813536L,
         -6316154655839304624L,
         -6179589609550493385L,
         -6149130139291498841L,
         -6149093380703242441L,
         -6025144546313590215L,
         -5939269048541779808L,
         -5885964883385605994L,
         -5767141746063564198L,
         -5764804792063216819L,
         -5472097725414717105L,
         -5194641081268104286L,
         -5076846148177416215L,
         -4837536971810737970L,
         -4836620931940850535L,
         -4703320437989596122L,
         -4608341446948126581L,
         -4537258998789938600L,
         -4438775680185074100L,
         -4314457471973557243L,
         -4150995715611818742L,
         -4082057040235125754L,
         -3975378478825053783L,
         -3967588558552655563L,
         -3935185854875733362L,
         -3319207949486691020L,
         -3077205613010077203L,
         -3053747177772160511L,
         -2995060141064716555L,
         -2825378362173150292L,
         -2533039401923731906L,
         -2439930098895578154L,
         -2378990704010641148L,
         -2364987994247679115L,
         -2262244760619952081L,
         -2192804397019347313L,
         -2095516571388852610L,
         -1872417015366588117L,
         -1650485814983027158L,
         -1589194880214235129L,
         -965955008570215305L,
         -905177026366752536L,
         -831789045734283466L,
         -731978084025273882L,
         -666475508176557463L,
         -582813228520337988L,
         -254670111376247151L,
         -219577392946377768L,
         -190281065685395680L,
         -26639035867733124L,
         -9822483067882491L,
         4750336058574309L,
         33238344207745342L,
         156405680656087946L,
         218512992947536312L,
         313864100207897507L,
         386461436234701831L,
         744602970950881621L,
         823641066473609950L,
         1073634739308289776L,
         1153291637701043748L,
         1203232727967308606L,
         1214780596910349029L,
         1459860845934817624L,
         1502845958873959152L,
         1534439610567445754L,
         1698504441317515818L,
         1818089308493370394L,
         2078113382421334967L,
         2164696723069287854L,
         2622551729063269307L,
         2653453629929770569L,
         2660670623866180977L,
         2731823439467737506L,
         2836431254737891113L,
         2930861374593775110L,
         3085473968517218653L,
         3089451460101527857L,
         3114862868117605599L,
         3129395579983849527L,
         3256258368248066264L,
         3452379460455804429L,
         3547627781654598988L,
         3637939656440441093L,
         3688179072722109200L,
         3718352661124136681L,
         3730752432285826863L,
         3794316665763266033L,
         4000049462512838776L,
         4046190361520671643L,
         4147696707147271408L,
         4193204392725694463L,
         4241163808635564644L,
         4254584350247334433L,
         4814658433570175913L,
         4841947709850912914L,
         4904007817188630457L,
         5100336081510080343L,
         5274044858141538265L,
         5347909877633654828L,
         5450448828334921485L,
         5474268165959054640L,
         5545425291794704408L,
         5596129856135573697L,
         5688200883751798389L,
         5751393439502795295L,
         5944107969236155580L,
         6007332606592876737L,
         6280357960959217660L,
         6456855723474196908L,
         6511035576063254270L,
         6534946468240507089L,
         6584624952928234050L,
         6734240326434096246L,
         6742705432718011780L,
         6800727078373023163L,
         6854854816081053523L,
         7045245923763966215L,
         7123326897294507060L,
         7179336928365889465L,
         7240293012336844478L,
         7347653049056829645L,
         7375862386996623731L,
         7442624256860549330L,
         7617522210483516279L,
         7658177784286215602L,
         8055461369741094911L,
         8064026652676081192L,
         8389032537095247355L,
         8409640769019589119L,
         8488266005336625107L,
         8537233257283452655L,
         8838294710098435315L,
         9140390920032557669L,
         9140416208800006522L
      };
      long[] var6 = new long[AUTO_TYPE_ACCEPT_LIST.length];
      int var4 = 0;

      while (true) {
         String[] var5 = AUTO_TYPE_ACCEPT_LIST;
         if (var4 >= var5.length) {
            Arrays.sort(var6);
            this.acceptHashCodes = var6;
            this.initDeserializersWithJavaSql = new Callable<Void>(this) {
               final ParserConfig this$0;

               {
                  this.this$0 = var1;
               }

               public Void call() {
                  this.this$0.deserializers.put(Timestamp.class, SqlDateDeserializer.instance_timestamp);
                  this.this$0.deserializers.put(Date.class, SqlDateDeserializer.instance);
                  this.this$0.deserializers.put(Time.class, TimeDeserializer.instance);
                  this.this$0.deserializers.put(java.util.Date.class, DateCodec.instance);
                  return null;
               }
            };
            this.fieldBased = var3;
            ASMDeserializerFactory var10 = var1;
            if (var1 == null) {
               var10 = var1;
               label32:
               if (!ASMUtils.IS_ANDROID) {
                  if (var2 == null) {
                     try {
                        ASMClassLoader var9 = new ASMClassLoader();
                        var10 = new ASMDeserializerFactory(var9);
                        break label32;
                     } catch (AccessControlException | NoClassDefFoundError | ExceptionInInitializerError var7) {
                        boolean var10001 = false;
                     }
                  } else {
                     try {
                        var10 = new ASMDeserializerFactory(var2);
                        break label32;
                     } catch (AccessControlException | NoClassDefFoundError | ExceptionInInitializerError var8) {
                        boolean var11 = false;
                     }
                  }

                  var10 = var1;
               }
            }

            this.asmFactory = var10;
            if (var10 == null) {
               this.asmEnable = false;
            }

            this.initDeserializers();
            this.addItemsToDeny(DENYS);
            this.addItemsToDeny0(DENYS_INTERNAL);
            this.addItemsToAccept(AUTO_TYPE_ACCEPT_LIST);
            return;
         }

         var6[var4] = TypeUtils.fnv1a_64(var5[var4]);
         var4++;
      }
   }

   public ParserConfig(ClassLoader var1) {
      this(null, var1, false);
   }

   public ParserConfig(boolean var1) {
      this(null, null, var1);
   }

   private void addItemsToAccept(String[] var1) {
      if (var1 != null) {
         for (int var2 = 0; var2 < var1.length; var2++) {
            this.addAccept(var1[var2]);
         }
      }
   }

   private void addItemsToDeny(String[] var1) {
      if (var1 != null) {
         for (int var2 = 0; var2 < var1.length; var2++) {
            this.addDeny(var1[var2]);
         }
      }
   }

   private void addItemsToDeny0(String[] var1) {
      if (var1 != null) {
         for (int var2 = 0; var2 < var1.length; var2++) {
            this.addDenyInternal(var1[var2]);
         }
      }
   }

   private static Method getEnumCreator(Class var0, Class var1) {
      Method[] var4 = var0.getMethods();
      int var3 = var4.length;
      int var2 = 0;

      while (true) {
         if (var2 >= var3) {
            var5 = null;
            break;
         }

         var5 = var4[var2];
         if (Modifier.isStatic(var5.getModifiers())
            && var5.getReturnType() == var1
            && var5.getParameterTypes().length == 1
            && var5.getAnnotation(JSONCreator.class) != null) {
            break;
         }

         var2++;
      }

      return var5;
   }

   public static Field getFieldFromCache(String var0, Map<String, Field> var1) {
      Field var4 = (Field)var1.get(var0);
      Field var5 = var4;
      if (var4 == null) {
         StringBuilder var8 = new StringBuilder();
         var8.append("_");
         var8.append(var0);
         var5 = (Field)var1.get(var8.toString());
      }

      var4 = var5;
      if (var5 == null) {
         StringBuilder var10 = new StringBuilder();
         var10.append("m_");
         var10.append(var0);
         var4 = (Field)var1.get(var10.toString());
      }

      Field var6 = var4;
      if (var4 == null) {
         char var3 = var0.charAt(0);
         var5 = var4;
         if (var3 >= 'a') {
            var5 = var4;
            if (var3 <= 'z') {
               char[] var11 = var0.toCharArray();
               var11[0] = (char)(var11[0] - ' ');
               var5 = (Field)var1.get(new String(var11));
            }
         }

         var6 = var5;
         if (var0.length() > 2) {
            char var2 = var0.charAt(1);
            var6 = var5;
            if (var3 >= 'a') {
               var6 = var5;
               if (var3 <= 'z') {
                  var6 = var5;
                  if (var2 >= 'A') {
                     var6 = var5;
                     if (var2 <= 'Z') {
                        Iterator var7 = var1.entrySet().iterator();

                        while (true) {
                           var6 = var5;
                           if (!var7.hasNext()) {
                              break;
                           }

                           Entry var12 = (Entry)var7.next();
                           if (var0.equalsIgnoreCase((String)var12.getKey())) {
                              var6 = (Field)var12.getValue();
                              break;
                           }
                        }
                     }
                  }
               }
            }
         }
      }

      return var6;
   }

   public static ParserConfig getGlobalInstance() {
      return global;
   }

   private void initDeserializers() {
      this.deserializers.put(SimpleDateFormat.class, MiscCodec.instance);
      this.deserializers.put(Calendar.class, CalendarCodec.instance);
      this.deserializers.put(XMLGregorianCalendar.class, CalendarCodec.instance);
      this.deserializers.put(JSONObject.class, MapDeserializer.instance);
      this.deserializers.put(JSONArray.class, CollectionCodec.instance);
      this.deserializers.put(Map.class, MapDeserializer.instance);
      this.deserializers.put(HashMap.class, MapDeserializer.instance);
      this.deserializers.put(LinkedHashMap.class, MapDeserializer.instance);
      this.deserializers.put(TreeMap.class, MapDeserializer.instance);
      this.deserializers.put(ConcurrentMap.class, MapDeserializer.instance);
      this.deserializers.put(ConcurrentHashMap.class, MapDeserializer.instance);
      this.deserializers.put(Collection.class, CollectionCodec.instance);
      this.deserializers.put(List.class, CollectionCodec.instance);
      this.deserializers.put(ArrayList.class, CollectionCodec.instance);
      this.deserializers.put(Object.class, JavaObjectDeserializer.instance);
      this.deserializers.put(String.class, StringCodec.instance);
      this.deserializers.put(StringBuffer.class, StringCodec.instance);
      this.deserializers.put(StringBuilder.class, StringCodec.instance);
      this.deserializers.put(char.class, CharacterCodec.instance);
      this.deserializers.put(Character.class, CharacterCodec.instance);
      this.deserializers.put(byte.class, NumberDeserializer.instance);
      this.deserializers.put(Byte.class, NumberDeserializer.instance);
      this.deserializers.put(short.class, NumberDeserializer.instance);
      this.deserializers.put(Short.class, NumberDeserializer.instance);
      this.deserializers.put(int.class, IntegerCodec.instance);
      this.deserializers.put(Integer.class, IntegerCodec.instance);
      this.deserializers.put(long.class, LongCodec.instance);
      this.deserializers.put(Long.class, LongCodec.instance);
      this.deserializers.put(BigInteger.class, BigIntegerCodec.instance);
      this.deserializers.put(BigDecimal.class, BigDecimalCodec.instance);
      this.deserializers.put(float.class, FloatCodec.instance);
      this.deserializers.put(Float.class, FloatCodec.instance);
      this.deserializers.put(double.class, NumberDeserializer.instance);
      this.deserializers.put(Double.class, NumberDeserializer.instance);
      this.deserializers.put(boolean.class, BooleanCodec.instance);
      this.deserializers.put(Boolean.class, BooleanCodec.instance);
      this.deserializers.put(Class.class, MiscCodec.instance);
      this.deserializers.put(char[].class, new CharArrayCodec());
      this.deserializers.put(AtomicBoolean.class, BooleanCodec.instance);
      this.deserializers.put(AtomicInteger.class, IntegerCodec.instance);
      this.deserializers.put(AtomicLong.class, LongCodec.instance);
      this.deserializers.put(AtomicReference.class, ReferenceCodec.instance);
      this.deserializers.put(WeakReference.class, ReferenceCodec.instance);
      this.deserializers.put(SoftReference.class, ReferenceCodec.instance);
      this.deserializers.put(UUID.class, MiscCodec.instance);
      this.deserializers.put(TimeZone.class, MiscCodec.instance);
      this.deserializers.put(Locale.class, MiscCodec.instance);
      this.deserializers.put(Currency.class, MiscCodec.instance);
      this.deserializers.put(Inet4Address.class, MiscCodec.instance);
      this.deserializers.put(Inet6Address.class, MiscCodec.instance);
      this.deserializers.put(InetSocketAddress.class, MiscCodec.instance);
      this.deserializers.put(File.class, MiscCodec.instance);
      this.deserializers.put(URI.class, MiscCodec.instance);
      this.deserializers.put(URL.class, MiscCodec.instance);
      this.deserializers.put(Pattern.class, MiscCodec.instance);
      this.deserializers.put(Charset.class, MiscCodec.instance);
      this.deserializers.put(JSONPath.class, MiscCodec.instance);
      this.deserializers.put(Number.class, NumberDeserializer.instance);
      this.deserializers.put(AtomicIntegerArray.class, AtomicCodec.instance);
      this.deserializers.put(AtomicLongArray.class, AtomicCodec.instance);
      this.deserializers.put(StackTraceElement.class, StackTraceElementDeserializer.instance);
      this.deserializers.put(Serializable.class, JavaObjectDeserializer.instance);
      this.deserializers.put(Cloneable.class, JavaObjectDeserializer.instance);
      this.deserializers.put(Comparable.class, JavaObjectDeserializer.instance);
      this.deserializers.put(Closeable.class, JavaObjectDeserializer.instance);
      this.deserializers.put(JSONPObject.class, new JSONPDeserializer());
      ModuleUtil.callWhenHasJavaSql(this.initDeserializersWithJavaSql);
   }

   public static boolean isPrimitive2(Class<?> var0) {
      boolean var1 = var0.isPrimitive();
      boolean var2 = false;
      if (!var1
         && var0 != Boolean.class
         && var0 != Character.class
         && var0 != Byte.class
         && var0 != Short.class
         && var0 != Integer.class
         && var0 != Long.class
         && var0 != Float.class
         && var0 != Double.class
         && var0 != BigInteger.class
         && var0 != BigDecimal.class
         && var0 != String.class
         && var0 != java.util.Date.class
         && !var0.isEnum()) {
         var1 = false;
      } else {
         var1 = true;
      }

      Boolean var4 = var1;
      Boolean var3 = var4;
      if (!var4) {
         var3 = ModuleUtil.callWhenHasJavaSql(isPrimitiveFuncation, var0);
      }

      var1 = var2;
      if (var3 != null) {
         var1 = var3;
      }

      return var1;
   }

   public static void parserAllFieldToCache(Class<?> var0, Map<String, Field> var1) {
      for (Field var4 : var0.getDeclaredFields()) {
         String var6 = var4.getName();
         if (!var1.containsKey(var6)) {
            var1.put(var6, var4);
         }
      }

      if (var0.getSuperclass() != null && var0.getSuperclass() != Object.class) {
         parserAllFieldToCache(var0.getSuperclass(), var1);
      }
   }

   private static String[] splitItemsFormProperty(String var0) {
      return var0 != null && var0.length() > 0 ? var0.split(",") : null;
   }

   public void addAccept(String var1) {
      if (var1 != null && var1.length() != 0) {
         long var3 = TypeUtils.fnv1a_64(var1);
         if (Arrays.binarySearch(this.acceptHashCodes, var3) >= 0) {
            return;
         }

         long[] var6 = this.acceptHashCodes;
         int var2 = var6.length + 1;
         long[] var5 = new long[var2];
         var5[var2 - 1] = var3;
         System.arraycopy(var6, 0, var5, 0, var6.length);
         Arrays.sort(var5);
         this.acceptHashCodes = var5;
      }
   }

   public void addAutoTypeCheckHandler(ParserConfig.AutoTypeCheckHandler var1) {
      List var3 = this.autoTypeCheckHandlers;
      Object var2 = var3;
      if (var3 == null) {
         var2 = new CopyOnWriteArrayList();
         this.autoTypeCheckHandlers = (List<ParserConfig.AutoTypeCheckHandler>)var2;
      }

      var2.add(var1);
   }

   public void addDeny(String var1) {
      if (var1 != null && var1.length() != 0) {
         long var3 = TypeUtils.fnv1a_64(var1);
         if (Arrays.binarySearch(this.denyHashCodes, var3) >= 0) {
            return;
         }

         long[] var5 = this.denyHashCodes;
         int var2 = var5.length + 1;
         long[] var6 = new long[var2];
         var6[var2 - 1] = var3;
         System.arraycopy(var5, 0, var6, 0, var5.length);
         Arrays.sort(var6);
         this.denyHashCodes = var6;
      }
   }

   public void addDenyInternal(String var1) {
      if (var1 != null && var1.length() != 0) {
         long var3 = TypeUtils.fnv1a_64(var1);
         long[] var6 = this.internalDenyHashCodes;
         if (var6 == null) {
            this.internalDenyHashCodes = new long[]{var3};
            return;
         }

         if (Arrays.binarySearch(var6, var3) >= 0) {
            return;
         }

         long[] var7 = this.internalDenyHashCodes;
         int var2 = var7.length + 1;
         long[] var5 = new long[var2];
         var5[var2 - 1] = var3;
         System.arraycopy(var7, 0, var5, 0, var7.length);
         Arrays.sort(var5);
         this.internalDenyHashCodes = var5;
      }
   }

   public Class<?> checkAutoType(Class var1) {
      return this.get(var1) != null ? var1 : this.checkAutoType(var1.getName(), null, JSON.DEFAULT_PARSER_FEATURE);
   }

   public Class<?> checkAutoType(String var1, Class<?> var2) {
      return this.checkAutoType(var1, var2, JSON.DEFAULT_PARSER_FEATURE);
   }

   public Class<?> checkAutoType(String param1, Class<?> param2, int param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 1
      // 001: ifnonnull 006
      // 004: aconst_null
      // 005: areturn
      // 006: aload 0
      // 007: getfield com/alibaba/fastjson/parser/ParserConfig.autoTypeCheckHandlers Ljava/util/List;
      // 00a: ifnull 03e
      // 00d: aload 0
      // 00e: getfield com/alibaba/fastjson/parser/ParserConfig.autoTypeCheckHandlers Ljava/util/List;
      // 011: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 016: astore 18
      // 018: aload 18
      // 01a: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 01f: ifeq 03e
      // 022: aload 18
      // 024: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 029: checkcast com/alibaba/fastjson/parser/ParserConfig$AutoTypeCheckHandler
      // 02c: aload 1
      // 02d: aload 2
      // 02e: iload 3
      // 02f: invokeinterface com/alibaba/fastjson/parser/ParserConfig$AutoTypeCheckHandler.handler (Ljava/lang/String;Ljava/lang/Class;I)Ljava/lang/Class; 4
      // 034: astore 17
      // 036: aload 17
      // 038: ifnull 018
      // 03b: aload 17
      // 03d: areturn
      // 03e: getstatic com/alibaba/fastjson/parser/Feature.SafeMode Lcom/alibaba/fastjson/parser/Feature;
      // 041: getfield com/alibaba/fastjson/parser/Feature.mask I
      // 044: istore 4
      // 046: aload 0
      // 047: getfield com/alibaba/fastjson/parser/ParserConfig.safeMode Z
      // 04a: ifne 066
      // 04d: iload 3
      // 04e: iload 4
      // 050: iand
      // 051: ifne 066
      // 054: iload 4
      // 056: getstatic com/alibaba/fastjson/JSON.DEFAULT_PARSER_FEATURE I
      // 059: iand
      // 05a: ifeq 060
      // 05d: goto 066
      // 060: bipush 0
      // 061: istore 4
      // 063: goto 069
      // 066: bipush 1
      // 067: istore 4
      // 069: iload 4
      // 06b: ifne 65c
      // 06e: aload 1
      // 06f: invokevirtual java/lang/String.length ()I
      // 072: sipush 192
      // 075: if_icmpge 63a
      // 078: aload 1
      // 079: invokevirtual java/lang/String.length ()I
      // 07c: bipush 3
      // 07d: if_icmplt 63a
      // 080: aload 2
      // 081: ifnonnull 08a
      // 084: bipush 0
      // 085: istore 4
      // 087: goto 0f3
      // 08a: aload 2
      // 08b: invokevirtual java/lang/Class.getName ()Ljava/lang/String;
      // 08e: invokestatic com/alibaba/fastjson/util/TypeUtils.fnv1a_64 (Ljava/lang/String;)J
      // 091: lstore 9
      // 093: lload 9
      // 095: ldc2_w -8024746738719829346
      // 098: lcmp
      // 099: ifeq 084
      // 09c: lload 9
      // 09e: ldc2_w 3247277300971823414
      // 0a1: lcmp
      // 0a2: ifeq 084
      // 0a5: lload 9
      // 0a7: ldc2_w -5811778396720452501
      // 0aa: lcmp
      // 0ab: ifeq 084
      // 0ae: lload 9
      // 0b0: ldc2_w -1368967840069965882
      // 0b3: lcmp
      // 0b4: ifeq 084
      // 0b7: lload 9
      // 0b9: ldc2_w 2980334044947851925
      // 0bc: lcmp
      // 0bd: ifeq 084
      // 0c0: lload 9
      // 0c2: ldc2_w 5183404141909004468
      // 0c5: lcmp
      // 0c6: ifeq 084
      // 0c9: lload 9
      // 0cb: ldc2_w 7222019943667248779
      // 0ce: lcmp
      // 0cf: ifeq 084
      // 0d2: lload 9
      // 0d4: ldc2_w -2027296626235911549
      // 0d7: lcmp
      // 0d8: ifeq 084
      // 0db: lload 9
      // 0dd: ldc2_w -2114196234051346931
      // 0e0: lcmp
      // 0e1: ifeq 084
      // 0e4: lload 9
      // 0e6: ldc2_w -2939497380989775398
      // 0e9: lcmp
      // 0ea: ifne 0f0
      // 0ed: goto 084
      // 0f0: bipush 1
      // 0f1: istore 4
      // 0f3: aload 1
      // 0f4: bipush 36
      // 0f6: bipush 46
      // 0f8: invokevirtual java/lang/String.replace (CC)Ljava/lang/String;
      // 0fb: astore 19
      // 0fd: aload 19
      // 0ff: bipush 0
      // 100: invokevirtual java/lang/String.charAt (I)C
      // 103: i2l
      // 104: ldc2_w -3750763034362895579
      // 107: lxor
      // 108: ldc2_w 1099511628211
      // 10b: lmul
      // 10c: lstore 9
      // 10e: lload 9
      // 110: ldc2_w -5808493101479473382
      // 113: lcmp
      // 114: ifeq 618
      // 117: aload 19
      // 119: aload 19
      // 11b: invokevirtual java/lang/String.length ()I
      // 11e: bipush 1
      // 11f: isub
      // 120: invokevirtual java/lang/String.charAt (I)C
      // 123: i2l
      // 124: lload 9
      // 126: lxor
      // 127: ldc2_w 1099511628211
      // 12a: lmul
      // 12b: ldc2_w 655701488918567152
      // 12e: lcmp
      // 12f: ifeq 5f6
      // 132: aload 19
      // 134: bipush 0
      // 135: invokevirtual java/lang/String.charAt (I)C
      // 138: i2l
      // 139: ldc2_w -3750763034362895579
      // 13c: lxor
      // 13d: ldc2_w 1099511628211
      // 140: lmul
      // 141: aload 19
      // 143: bipush 1
      // 144: invokevirtual java/lang/String.charAt (I)C
      // 147: i2l
      // 148: lxor
      // 149: ldc2_w 1099511628211
      // 14c: lmul
      // 14d: aload 19
      // 14f: bipush 2
      // 150: invokevirtual java/lang/String.charAt (I)C
      // 153: i2l
      // 154: lxor
      // 155: ldc2_w 1099511628211
      // 158: lmul
      // 159: lstore 9
      // 15b: aload 19
      // 15d: invokestatic com/alibaba/fastjson/util/TypeUtils.fnv1a_64 (Ljava/lang/String;)J
      // 160: lstore 15
      // 162: getstatic com/alibaba/fastjson/parser/ParserConfig.INTERNAL_WHITELIST_HASHCODES [J
      // 165: lload 15
      // 167: invokestatic java/util/Arrays.binarySearch ([JJ)I
      // 16a: iflt 173
      // 16d: bipush 1
      // 16e: istore 5
      // 170: goto 176
      // 173: bipush 0
      // 174: istore 5
      // 176: aload 0
      // 177: getfield com/alibaba/fastjson/parser/ParserConfig.internalDenyHashCodes [J
      // 17a: ifnull 1d3
      // 17d: lload 9
      // 17f: lstore 11
      // 181: bipush 3
      // 182: istore 6
      // 184: iload 6
      // 186: aload 19
      // 188: invokevirtual java/lang/String.length ()I
      // 18b: if_icmpge 1d3
      // 18e: lload 11
      // 190: aload 19
      // 192: iload 6
      // 194: invokevirtual java/lang/String.charAt (I)C
      // 197: i2l
      // 198: lxor
      // 199: ldc2_w 1099511628211
      // 19c: lmul
      // 19d: lstore 11
      // 19f: aload 0
      // 1a0: getfield com/alibaba/fastjson/parser/ParserConfig.internalDenyHashCodes [J
      // 1a3: lload 11
      // 1a5: invokestatic java/util/Arrays.binarySearch ([JJ)I
      // 1a8: ifge 1b1
      // 1ab: iinc 6 1
      // 1ae: goto 184
      // 1b1: new java/lang/StringBuilder
      // 1b4: dup
      // 1b5: invokespecial java/lang/StringBuilder.<init> ()V
      // 1b8: astore 2
      // 1b9: aload 2
      // 1ba: ldc_w "autoType is not support. "
      // 1bd: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 1c0: pop
      // 1c1: aload 2
      // 1c2: aload 1
      // 1c3: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 1c6: pop
      // 1c7: new com/alibaba/fastjson/JSONException
      // 1ca: dup
      // 1cb: aload 2
      // 1cc: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 1cf: invokespecial com/alibaba/fastjson/JSONException.<init> (Ljava/lang/String;)V
      // 1d2: athrow
      // 1d3: lload 9
      // 1d5: lstore 11
      // 1d7: iload 5
      // 1d9: ifne 27b
      // 1dc: aload 0
      // 1dd: getfield com/alibaba/fastjson/parser/ParserConfig.autoTypeSupport Z
      // 1e0: ifne 1ec
      // 1e3: lload 9
      // 1e5: lstore 11
      // 1e7: iload 4
      // 1e9: ifeq 27b
      // 1ec: lload 9
      // 1ee: lstore 13
      // 1f0: bipush 3
      // 1f1: istore 6
      // 1f3: lload 9
      // 1f5: lstore 11
      // 1f7: iload 6
      // 1f9: aload 19
      // 1fb: invokevirtual java/lang/String.length ()I
      // 1fe: if_icmpge 27b
      // 201: aload 19
      // 203: iload 6
      // 205: invokevirtual java/lang/String.charAt (I)C
      // 208: i2l
      // 209: lload 13
      // 20b: lxor
      // 20c: ldc2_w 1099511628211
      // 20f: lmul
      // 210: lstore 13
      // 212: aload 0
      // 213: getfield com/alibaba/fastjson/parser/ParserConfig.acceptHashCodes [J
      // 216: lload 13
      // 218: invokestatic java/util/Arrays.binarySearch ([JJ)I
      // 21b: iflt 231
      // 21e: aload 1
      // 21f: aload 0
      // 220: getfield com/alibaba/fastjson/parser/ParserConfig.defaultClassLoader Ljava/lang/ClassLoader;
      // 223: bipush 1
      // 224: invokestatic com/alibaba/fastjson/util/TypeUtils.loadClass (Ljava/lang/String;Ljava/lang/ClassLoader;Z)Ljava/lang/Class;
      // 227: astore 17
      // 229: aload 17
      // 22b: ifnull 231
      // 22e: aload 17
      // 230: areturn
      // 231: aload 0
      // 232: getfield com/alibaba/fastjson/parser/ParserConfig.denyHashCodes [J
      // 235: lload 13
      // 237: invokestatic java/util/Arrays.binarySearch ([JJ)I
      // 23a: iflt 275
      // 23d: aload 1
      // 23e: invokestatic com/alibaba/fastjson/util/TypeUtils.getClassFromMapping (Ljava/lang/String;)Ljava/lang/Class;
      // 241: ifnonnull 275
      // 244: aload 0
      // 245: getfield com/alibaba/fastjson/parser/ParserConfig.acceptHashCodes [J
      // 248: lload 15
      // 24a: invokestatic java/util/Arrays.binarySearch ([JJ)I
      // 24d: iflt 253
      // 250: goto 275
      // 253: new java/lang/StringBuilder
      // 256: dup
      // 257: invokespecial java/lang/StringBuilder.<init> ()V
      // 25a: astore 2
      // 25b: aload 2
      // 25c: ldc_w "autoType is not support. "
      // 25f: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 262: pop
      // 263: aload 2
      // 264: aload 1
      // 265: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 268: pop
      // 269: new com/alibaba/fastjson/JSONException
      // 26c: dup
      // 26d: aload 2
      // 26e: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 271: invokespecial com/alibaba/fastjson/JSONException.<init> (Ljava/lang/String;)V
      // 274: athrow
      // 275: iinc 6 1
      // 278: goto 1f3
      // 27b: aload 1
      // 27c: invokestatic com/alibaba/fastjson/util/TypeUtils.getClassFromMapping (Ljava/lang/String;)Ljava/lang/Class;
      // 27f: astore 18
      // 281: aload 18
      // 283: astore 17
      // 285: aload 18
      // 287: ifnonnull 294
      // 28a: aload 0
      // 28b: getfield com/alibaba/fastjson/parser/ParserConfig.deserializers Lcom/alibaba/fastjson/util/IdentityHashMap;
      // 28e: aload 1
      // 28f: invokevirtual com/alibaba/fastjson/util/IdentityHashMap.findClass (Ljava/lang/String;)Ljava/lang/Class;
      // 292: astore 17
      // 294: aload 17
      // 296: astore 18
      // 298: aload 17
      // 29a: ifnonnull 2ac
      // 29d: aload 0
      // 29e: getfield com/alibaba/fastjson/parser/ParserConfig.typeMapping Ljava/util/concurrent/ConcurrentMap;
      // 2a1: aload 1
      // 2a2: invokeinterface java/util/concurrent/ConcurrentMap.get (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 2a7: checkcast java/lang/Class
      // 2aa: astore 18
      // 2ac: iload 5
      // 2ae: ifeq 2bc
      // 2b1: aload 1
      // 2b2: aload 0
      // 2b3: getfield com/alibaba/fastjson/parser/ParserConfig.defaultClassLoader Ljava/lang/ClassLoader;
      // 2b6: bipush 1
      // 2b7: invokestatic com/alibaba/fastjson/util/TypeUtils.loadClass (Ljava/lang/String;Ljava/lang/ClassLoader;Z)Ljava/lang/Class;
      // 2ba: astore 18
      // 2bc: aload 18
      // 2be: ifnull 31d
      // 2c1: aload 2
      // 2c2: ifnull 31a
      // 2c5: aload 18
      // 2c7: ldc_w java/util/HashMap
      // 2ca: if_acmpeq 31a
      // 2cd: aload 18
      // 2cf: ldc_w java/util/LinkedHashMap
      // 2d2: if_acmpeq 31a
      // 2d5: aload 2
      // 2d6: aload 18
      // 2d8: invokevirtual java/lang/Class.isAssignableFrom (Ljava/lang/Class;)Z
      // 2db: ifeq 2e1
      // 2de: goto 31a
      // 2e1: new java/lang/StringBuilder
      // 2e4: dup
      // 2e5: invokespecial java/lang/StringBuilder.<init> ()V
      // 2e8: astore 17
      // 2ea: aload 17
      // 2ec: ldc_w "type not match. "
      // 2ef: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 2f2: pop
      // 2f3: aload 17
      // 2f5: aload 1
      // 2f6: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 2f9: pop
      // 2fa: aload 17
      // 2fc: ldc_w " -> "
      // 2ff: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 302: pop
      // 303: aload 17
      // 305: aload 2
      // 306: invokevirtual java/lang/Class.getName ()Ljava/lang/String;
      // 309: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 30c: pop
      // 30d: new com/alibaba/fastjson/JSONException
      // 310: dup
      // 311: aload 17
      // 313: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 316: invokespecial com/alibaba/fastjson/JSONException.<init> (Ljava/lang/String;)V
      // 319: athrow
      // 31a: aload 18
      // 31c: areturn
      // 31d: aload 0
      // 31e: getfield com/alibaba/fastjson/parser/ParserConfig.autoTypeSupport Z
      // 321: ifne 3e0
      // 324: bipush 3
      // 325: istore 5
      // 327: iload 5
      // 329: aload 19
      // 32b: invokevirtual java/lang/String.length ()I
      // 32e: if_icmpge 3e0
      // 331: lload 11
      // 333: aload 19
      // 335: iload 5
      // 337: invokevirtual java/lang/String.charAt (I)C
      // 33a: i2l
      // 33b: lxor
      // 33c: ldc2_w 1099511628211
      // 33f: lmul
      // 340: lstore 11
      // 342: aload 0
      // 343: getfield com/alibaba/fastjson/parser/ParserConfig.denyHashCodes [J
      // 346: lload 11
      // 348: invokestatic java/util/Arrays.binarySearch ([JJ)I
      // 34b: ifge 3be
      // 34e: aload 0
      // 34f: getfield com/alibaba/fastjson/parser/ParserConfig.acceptHashCodes [J
      // 352: lload 11
      // 354: invokestatic java/util/Arrays.binarySearch ([JJ)I
      // 357: iflt 3b8
      // 35a: aload 1
      // 35b: aload 0
      // 35c: getfield com/alibaba/fastjson/parser/ParserConfig.defaultClassLoader Ljava/lang/ClassLoader;
      // 35f: bipush 1
      // 360: invokestatic com/alibaba/fastjson/util/TypeUtils.loadClass (Ljava/lang/String;Ljava/lang/ClassLoader;Z)Ljava/lang/Class;
      // 363: astore 17
      // 365: aload 17
      // 367: ifnonnull 36c
      // 36a: aload 2
      // 36b: areturn
      // 36c: aload 2
      // 36d: ifnull 3b5
      // 370: aload 2
      // 371: aload 17
      // 373: invokevirtual java/lang/Class.isAssignableFrom (Ljava/lang/Class;)Z
      // 376: ifne 37c
      // 379: goto 3b5
      // 37c: new java/lang/StringBuilder
      // 37f: dup
      // 380: invokespecial java/lang/StringBuilder.<init> ()V
      // 383: astore 17
      // 385: aload 17
      // 387: ldc_w "type not match. "
      // 38a: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 38d: pop
      // 38e: aload 17
      // 390: aload 1
      // 391: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 394: pop
      // 395: aload 17
      // 397: ldc_w " -> "
      // 39a: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 39d: pop
      // 39e: aload 17
      // 3a0: aload 2
      // 3a1: invokevirtual java/lang/Class.getName ()Ljava/lang/String;
      // 3a4: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 3a7: pop
      // 3a8: new com/alibaba/fastjson/JSONException
      // 3ab: dup
      // 3ac: aload 17
      // 3ae: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 3b1: invokespecial com/alibaba/fastjson/JSONException.<init> (Ljava/lang/String;)V
      // 3b4: athrow
      // 3b5: aload 17
      // 3b7: areturn
      // 3b8: iinc 5 1
      // 3bb: goto 327
      // 3be: new java/lang/StringBuilder
      // 3c1: dup
      // 3c2: invokespecial java/lang/StringBuilder.<init> ()V
      // 3c5: astore 2
      // 3c6: aload 2
      // 3c7: ldc_w "autoType is not support. "
      // 3ca: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 3cd: pop
      // 3ce: aload 2
      // 3cf: aload 1
      // 3d0: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 3d3: pop
      // 3d4: new com/alibaba/fastjson/JSONException
      // 3d7: dup
      // 3d8: aload 2
      // 3d9: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 3dc: invokespecial com/alibaba/fastjson/JSONException.<init> (Ljava/lang/String;)V
      // 3df: athrow
      // 3e0: new java/lang/StringBuilder
      // 3e3: astore 17
      // 3e5: aload 17
      // 3e7: invokespecial java/lang/StringBuilder.<init> ()V
      // 3ea: aload 17
      // 3ec: aload 1
      // 3ed: bipush 46
      // 3ef: bipush 47
      // 3f1: invokevirtual java/lang/String.replace (CC)Ljava/lang/String;
      // 3f4: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 3f7: pop
      // 3f8: aload 17
      // 3fa: ldc_w ".class"
      // 3fd: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 400: pop
      // 401: aload 17
      // 403: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 406: astore 19
      // 408: aload 0
      // 409: getfield com/alibaba/fastjson/parser/ParserConfig.defaultClassLoader Ljava/lang/ClassLoader;
      // 40c: astore 17
      // 40e: aload 17
      // 410: ifnull 41f
      // 413: aload 17
      // 415: aload 19
      // 417: invokevirtual java/lang/ClassLoader.getResourceAsStream (Ljava/lang/String;)Ljava/io/InputStream;
      // 41a: astore 17
      // 41c: goto 42b
      // 41f: ldc com/alibaba/fastjson/parser/ParserConfig
      // 421: invokevirtual java/lang/Class.getClassLoader ()Ljava/lang/ClassLoader;
      // 424: aload 19
      // 426: invokevirtual java/lang/ClassLoader.getResourceAsStream (Ljava/lang/String;)Ljava/io/InputStream;
      // 429: astore 17
      // 42b: aload 17
      // 42d: ifnull 468
      // 430: new com/alibaba/fastjson/asm/ClassReader
      // 433: astore 19
      // 435: aload 19
      // 437: aload 17
      // 439: bipush 1
      // 43a: invokespecial com/alibaba/fastjson/asm/ClassReader.<init> (Ljava/io/InputStream;Z)V
      // 43d: new com/alibaba/fastjson/asm/TypeCollector
      // 440: astore 20
      // 442: aload 20
      // 444: ldc_w "<clinit>"
      // 447: bipush 0
      // 448: anewarray 651
      // 44b: invokespecial com/alibaba/fastjson/asm/TypeCollector.<init> (Ljava/lang/String;[Ljava/lang/Class;)V
      // 44e: aload 19
      // 450: aload 20
      // 452: invokevirtual com/alibaba/fastjson/asm/ClassReader.accept (Lcom/alibaba/fastjson/asm/TypeCollector;)V
      // 455: aload 20
      // 457: invokevirtual com/alibaba/fastjson/asm/TypeCollector.hasJsonType ()Z
      // 45a: istore 7
      // 45c: goto 46b
      // 45f: astore 1
      // 460: goto 477
      // 463: astore 19
      // 465: goto 483
      // 468: bipush 0
      // 469: istore 7
      // 46b: aload 17
      // 46d: invokestatic com/alibaba/fastjson/util/IOUtils.close (Ljava/io/Closeable;)V
      // 470: goto 48b
      // 473: astore 1
      // 474: aconst_null
      // 475: astore 17
      // 477: aload 17
      // 479: invokestatic com/alibaba/fastjson/util/IOUtils.close (Ljava/io/Closeable;)V
      // 47c: aload 1
      // 47d: athrow
      // 47e: astore 17
      // 480: aconst_null
      // 481: astore 17
      // 483: aload 17
      // 485: invokestatic com/alibaba/fastjson/util/IOUtils.close (Ljava/io/Closeable;)V
      // 488: bipush 0
      // 489: istore 7
      // 48b: getstatic com/alibaba/fastjson/parser/Feature.SupportAutoType Lcom/alibaba/fastjson/parser/Feature;
      // 48e: getfield com/alibaba/fastjson/parser/Feature.mask I
      // 491: istore 5
      // 493: aload 0
      // 494: getfield com/alibaba/fastjson/parser/ParserConfig.autoTypeSupport Z
      // 497: ifne 4b2
      // 49a: iload 3
      // 49b: iload 5
      // 49d: iand
      // 49e: ifne 4b2
      // 4a1: getstatic com/alibaba/fastjson/JSON.DEFAULT_PARSER_FEATURE I
      // 4a4: iload 5
      // 4a6: iand
      // 4a7: ifeq 4ad
      // 4aa: goto 4b2
      // 4ad: bipush 0
      // 4ae: istore 3
      // 4af: goto 4b4
      // 4b2: bipush 1
      // 4b3: istore 3
      // 4b4: iload 3
      // 4b5: ifne 4c2
      // 4b8: iload 7
      // 4ba: ifne 4c2
      // 4bd: iload 4
      // 4bf: ifeq 4e3
      // 4c2: iload 3
      // 4c3: ifne 4d4
      // 4c6: iload 7
      // 4c8: ifeq 4ce
      // 4cb: goto 4d4
      // 4ce: bipush 0
      // 4cf: istore 8
      // 4d1: goto 4d7
      // 4d4: bipush 1
      // 4d5: istore 8
      // 4d7: aload 1
      // 4d8: aload 0
      // 4d9: getfield com/alibaba/fastjson/parser/ParserConfig.defaultClassLoader Ljava/lang/ClassLoader;
      // 4dc: iload 8
      // 4de: invokestatic com/alibaba/fastjson/util/TypeUtils.loadClass (Ljava/lang/String;Ljava/lang/ClassLoader;Z)Ljava/lang/Class;
      // 4e1: astore 18
      // 4e3: aload 18
      // 4e5: ifnull 5c2
      // 4e8: iload 7
      // 4ea: ifeq 4f6
      // 4ed: aload 1
      // 4ee: aload 18
      // 4f0: invokestatic com/alibaba/fastjson/util/TypeUtils.addMapping (Ljava/lang/String;Ljava/lang/Class;)V
      // 4f3: aload 18
      // 4f5: areturn
      // 4f6: ldc_w java/lang/ClassLoader
      // 4f9: aload 18
      // 4fb: invokevirtual java/lang/Class.isAssignableFrom (Ljava/lang/Class;)Z
      // 4fe: ifne 5a0
      // 501: ldc_w javax/sql/DataSource
      // 504: aload 18
      // 506: invokevirtual java/lang/Class.isAssignableFrom (Ljava/lang/Class;)Z
      // 509: ifne 5a0
      // 50c: ldc_w javax/sql/RowSet
      // 50f: aload 18
      // 511: invokevirtual java/lang/Class.isAssignableFrom (Ljava/lang/Class;)Z
      // 514: ifne 5a0
      // 517: aload 2
      // 518: ifnull 566
      // 51b: aload 2
      // 51c: aload 18
      // 51e: invokevirtual java/lang/Class.isAssignableFrom (Ljava/lang/Class;)Z
      // 521: ifeq 52d
      // 524: aload 1
      // 525: aload 18
      // 527: invokestatic com/alibaba/fastjson/util/TypeUtils.addMapping (Ljava/lang/String;Ljava/lang/Class;)V
      // 52a: aload 18
      // 52c: areturn
      // 52d: new java/lang/StringBuilder
      // 530: dup
      // 531: invokespecial java/lang/StringBuilder.<init> ()V
      // 534: astore 17
      // 536: aload 17
      // 538: ldc_w "type not match. "
      // 53b: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 53e: pop
      // 53f: aload 17
      // 541: aload 1
      // 542: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 545: pop
      // 546: aload 17
      // 548: ldc_w " -> "
      // 54b: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 54e: pop
      // 54f: aload 17
      // 551: aload 2
      // 552: invokevirtual java/lang/Class.getName ()Ljava/lang/String;
      // 555: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 558: pop
      // 559: new com/alibaba/fastjson/JSONException
      // 55c: dup
      // 55d: aload 17
      // 55f: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 562: invokespecial com/alibaba/fastjson/JSONException.<init> (Ljava/lang/String;)V
      // 565: athrow
      // 566: aload 18
      // 568: aload 18
      // 56a: aload 0
      // 56b: getfield com/alibaba/fastjson/parser/ParserConfig.propertyNamingStrategy Lcom/alibaba/fastjson/PropertyNamingStrategy;
      // 56e: invokestatic com/alibaba/fastjson/util/JavaBeanInfo.build (Ljava/lang/Class;Ljava/lang/reflect/Type;Lcom/alibaba/fastjson/PropertyNamingStrategy;)Lcom/alibaba/fastjson/util/JavaBeanInfo;
      // 571: getfield com/alibaba/fastjson/util/JavaBeanInfo.creatorConstructor Ljava/lang/reflect/Constructor;
      // 574: ifnull 5c2
      // 577: iload 3
      // 578: ifne 57e
      // 57b: goto 5c2
      // 57e: new java/lang/StringBuilder
      // 581: dup
      // 582: invokespecial java/lang/StringBuilder.<init> ()V
      // 585: astore 2
      // 586: aload 2
      // 587: ldc_w "autoType is not support. "
      // 58a: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 58d: pop
      // 58e: aload 2
      // 58f: aload 1
      // 590: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 593: pop
      // 594: new com/alibaba/fastjson/JSONException
      // 597: dup
      // 598: aload 2
      // 599: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 59c: invokespecial com/alibaba/fastjson/JSONException.<init> (Ljava/lang/String;)V
      // 59f: athrow
      // 5a0: new java/lang/StringBuilder
      // 5a3: dup
      // 5a4: invokespecial java/lang/StringBuilder.<init> ()V
      // 5a7: astore 2
      // 5a8: aload 2
      // 5a9: ldc_w "autoType is not support. "
      // 5ac: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 5af: pop
      // 5b0: aload 2
      // 5b1: aload 1
      // 5b2: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 5b5: pop
      // 5b6: new com/alibaba/fastjson/JSONException
      // 5b9: dup
      // 5ba: aload 2
      // 5bb: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 5be: invokespecial com/alibaba/fastjson/JSONException.<init> (Ljava/lang/String;)V
      // 5c1: athrow
      // 5c2: iload 3
      // 5c3: ifeq 5d4
      // 5c6: aload 18
      // 5c8: ifnull 5d1
      // 5cb: aload 1
      // 5cc: aload 18
      // 5ce: invokestatic com/alibaba/fastjson/util/TypeUtils.addMapping (Ljava/lang/String;Ljava/lang/Class;)V
      // 5d1: aload 18
      // 5d3: areturn
      // 5d4: new java/lang/StringBuilder
      // 5d7: dup
      // 5d8: invokespecial java/lang/StringBuilder.<init> ()V
      // 5db: astore 2
      // 5dc: aload 2
      // 5dd: ldc_w "autoType is not support. "
      // 5e0: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 5e3: pop
      // 5e4: aload 2
      // 5e5: aload 1
      // 5e6: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 5e9: pop
      // 5ea: new com/alibaba/fastjson/JSONException
      // 5ed: dup
      // 5ee: aload 2
      // 5ef: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 5f2: invokespecial com/alibaba/fastjson/JSONException.<init> (Ljava/lang/String;)V
      // 5f5: athrow
      // 5f6: new java/lang/StringBuilder
      // 5f9: dup
      // 5fa: invokespecial java/lang/StringBuilder.<init> ()V
      // 5fd: astore 2
      // 5fe: aload 2
      // 5ff: ldc_w "autoType is not support. "
      // 602: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 605: pop
      // 606: aload 2
      // 607: aload 1
      // 608: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 60b: pop
      // 60c: new com/alibaba/fastjson/JSONException
      // 60f: dup
      // 610: aload 2
      // 611: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 614: invokespecial com/alibaba/fastjson/JSONException.<init> (Ljava/lang/String;)V
      // 617: athrow
      // 618: new java/lang/StringBuilder
      // 61b: dup
      // 61c: invokespecial java/lang/StringBuilder.<init> ()V
      // 61f: astore 2
      // 620: aload 2
      // 621: ldc_w "autoType is not support. "
      // 624: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 627: pop
      // 628: aload 2
      // 629: aload 1
      // 62a: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 62d: pop
      // 62e: new com/alibaba/fastjson/JSONException
      // 631: dup
      // 632: aload 2
      // 633: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 636: invokespecial com/alibaba/fastjson/JSONException.<init> (Ljava/lang/String;)V
      // 639: athrow
      // 63a: new java/lang/StringBuilder
      // 63d: dup
      // 63e: invokespecial java/lang/StringBuilder.<init> ()V
      // 641: astore 2
      // 642: aload 2
      // 643: ldc_w "autoType is not support. "
      // 646: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 649: pop
      // 64a: aload 2
      // 64b: aload 1
      // 64c: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 64f: pop
      // 650: new com/alibaba/fastjson/JSONException
      // 653: dup
      // 654: aload 2
      // 655: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 658: invokespecial com/alibaba/fastjson/JSONException.<init> (Ljava/lang/String;)V
      // 65b: athrow
      // 65c: new java/lang/StringBuilder
      // 65f: dup
      // 660: invokespecial java/lang/StringBuilder.<init> ()V
      // 663: astore 2
      // 664: aload 2
      // 665: ldc_w "safeMode not support autoType : "
      // 668: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 66b: pop
      // 66c: aload 2
      // 66d: aload 1
      // 66e: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 671: pop
      // 672: new com/alibaba/fastjson/JSONException
      // 675: dup
      // 676: aload 2
      // 677: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 67a: invokespecial com/alibaba/fastjson/JSONException.<init> (Ljava/lang/String;)V
      // 67d: athrow
      // 67e: astore 19
      // 680: goto 465
      // 683: astore 19
      // 685: goto 465
   }

   public void clearDeserializers() {
      this.deserializers.clear();
      this.initDeserializers();
   }

   public void configFromPropety(Properties var1) {
      this.addItemsToDeny(splitItemsFormProperty(var1.getProperty("fastjson.parser.deny")));
      this.addItemsToAccept(splitItemsFormProperty(var1.getProperty("fastjson.parser.autoTypeAccept")));
      String var2 = var1.getProperty("fastjson.parser.autoTypeSupport");
      if ("true".equals(var2)) {
         this.autoTypeSupport = true;
      } else if ("false".equals(var2)) {
         this.autoTypeSupport = false;
      }
   }

   public FieldDeserializer createFieldDeserializer(ParserConfig var1, JavaBeanInfo var2, FieldInfo var3) {
      Class var6 = var2.clazz;
      Class var5 = var3.fieldClass;
      JSONField var7 = var3.getAnnotation();
      Object var4 = null;
      Class var8 = (Class)var4;
      if (var7 != null) {
         var8 = var7.deserializeUsing();
         if (var8 == Void.class) {
            var8 = (Class)var4;
         }
      }

      return (FieldDeserializer)(var8 != null || var5 != List.class && var5 != ArrayList.class
         ? new DefaultFieldDeserializer(var1, var6, var3)
         : new ArrayListTypeFieldDeserializer(var1, var6, var3));
   }

   public ObjectDeserializer createJavaBeanDeserializer(Class<?> var1, Type var2) {
      boolean var6 = this.asmEnable & (this.fieldBased ^ true);
      boolean var7 = false;
      boolean var5 = var6;
      if (var6) {
         JSONType var8 = TypeUtils.getAnnotation(var1, JSONType.class);
         if (var8 != null) {
            Class var9 = var8.deserializer();
            if (var9 != Void.class) {
               label269:
               try {
                  Object var34 = var9.newInstance();
                  if (var34 instanceof ObjectDeserializer) {
                     return (ObjectDeserializer)var34;
                  }
               } finally {
                  break label269;
               }
            }

            if (var8.asm() && var8.parseFeatures().length == 0) {
               var6 = true;
            } else {
               var6 = false;
            }
         }

         var5 = var6;
         if (var6) {
            Class var35 = JavaBeanInfo.getBuilderClass(var1, var8);
            Class var28 = var35;
            if (var35 == null) {
               var28 = var1;
            }

            while (true) {
               if (!Modifier.isPublic(var28.getModifiers())) {
                  var5 = false;
                  break;
               }

               var35 = var28.getSuperclass();
               var5 = var6;
               if (var35 == Object.class) {
                  break;
               }

               var28 = var35;
               if (var35 == null) {
                  var5 = var6;
                  break;
               }
            }
         }
      }

      var6 = var5;
      if (var1.getTypeParameters().length != 0) {
         var6 = false;
      }

      var5 = var6;
      if (var6) {
         ASMDeserializerFactory var29 = this.asmFactory;
         var5 = var6;
         if (var29 != null) {
            var5 = var6;
            if (var29.classLoader.isExternalClass(var1)) {
               var5 = false;
            }
         }
      }

      var6 = var5;
      if (var5) {
         var6 = ASMUtils.checkName(var1.getSimpleName());
      }

      var5 = var6;
      label248:
      if (var6) {
         if (var1.isInterface()) {
            var6 = false;
         }

         JavaBeanInfo var37 = JavaBeanInfo.build(var1, var2, this.propertyNamingStrategy, false, TypeUtils.compatibleWithJavaBean, this.jacksonCompatible);
         var5 = var6;
         if (var6) {
            var5 = var6;
            if (var37.fields.length > 200) {
               var5 = false;
            }
         }

         Constructor var30 = var37.defaultConstructor;
         var6 = var5;
         if (var5) {
            var6 = var5;
            if (var30 == null) {
               var6 = var5;
               if (!var1.isInterface()) {
                  var6 = false;
               }
            }
         }

         FieldInfo[] var38 = var37.fields;
         int var4 = var38.length;
         int var3 = 0;

         while (true) {
            var5 = var6;
            if (var3 >= var4) {
               break label248;
            }

            FieldInfo var11 = var38[var3];
            if (var11.getOnly) {
               break;
            }

            Class var31 = var11.fieldClass;
            if (!Modifier.isPublic(var31.getModifiers())
               || var31.isMemberClass() && !Modifier.isStatic(var31.getModifiers())
               || var11.getMember() != null && !ASMUtils.checkName(var11.getMember().getName())) {
               break;
            }

            JSONField var10 = var11.getAnnotation();
            if (var10 != null
                  && (
                     !ASMUtils.checkName(var10.name())
                        || var10.format().length() != 0
                        || var10.deserializeUsing() != Void.class
                        || var10.parseFeatures().length != 0
                        || var10.unwrapped()
                  )
               || var11.method != null && var11.method.getParameterTypes().length > 1
               || var31.isEnum() && !(this.getDeserializer(var31) instanceof EnumDeserializer)) {
               break;
            }

            var3++;
         }

         var5 = false;
      }

      var6 = var5;
      if (var5) {
         var6 = var5;
         if (var1.isMemberClass()) {
            var6 = var5;
            if (!Modifier.isStatic(var1.getModifiers())) {
               var6 = false;
            }
         }
      }

      if (var6 && TypeUtils.isXmlField(var1)) {
         var5 = var7;
      } else {
         var5 = var6;
      }

      if (!var5) {
         return new JavaBeanDeserializer(this, var1, var2);
      } else {
         JavaBeanInfo var32 = JavaBeanInfo.build(var1, var2, this.propertyNamingStrategy);

         try {
            return this.asmFactory.createJavaBeanDeserializer(this, var32);
         } catch (NoSuchMethodException var16) {
            return new JavaBeanDeserializer(this, var1, var2);
         } catch (JSONException var17) {
            return new JavaBeanDeserializer(this, var32);
         } catch (Exception var18) {
            StringBuilder var33 = new StringBuilder();
            var33.append("create asm deserializer error, ");
            var33.append(var1.getName());
            throw new JSONException(var33.toString(), var18);
         }
      }
   }

   public ObjectDeserializer get(Type var1) {
      Type var2 = JSON.getMixInAnnotations(var1);
      if (var2 == null) {
         return this.deserializers.get(var1);
      } else {
         IdentityHashMap var3 = this.mixInDeserializers.get(var1);
         return var3 == null ? null : (ObjectDeserializer)var3.get(var2);
      }
   }

   public ClassLoader getDefaultClassLoader() {
      return this.defaultClassLoader;
   }

   public IdentityHashMap<Type, ObjectDeserializer> getDerializers() {
      return this.deserializers;
   }

   public ObjectDeserializer getDeserializer(FieldInfo var1) {
      return this.getDeserializer(var1.fieldClass, var1.fieldType);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public ObjectDeserializer getDeserializer(Class<?> var1, Type var2) {
      ObjectDeserializer var8 = this.get(var2);
      ObjectDeserializer var7 = var8;
      if (var8 == null) {
         var7 = var8;
         if (var2 instanceof ParameterizedTypeImpl) {
            var7 = this.get(TypeReference.intern((ParameterizedTypeImpl)var2));
         }
      }

      if (var7 != null) {
         return var7;
      } else {
         Object var9 = var2;
         if (var2 == null) {
            var9 = var1;
         }

         ObjectDeserializer var623 = this.get((Type)var9);
         if (var623 != null) {
            return var623;
         } else {
            JSONType var644 = TypeUtils.getAnnotation(var1, JSONType.class);
            if (var644 != null) {
               Class var645 = var644.mappingTo();
               if (var645 != Void.class) {
                  return this.getDeserializer(var645, var645);
               }
            }

            if (var9 instanceof WildcardType || var9 instanceof TypeVariable || var9 instanceof ParameterizedType) {
               var623 = this.get(var1);
            }

            if (var623 != null) {
               return var623;
            } else {
               Iterator var658 = this.modules.iterator();

               while (var658.hasNext()) {
                  var7 = ((Module)var658.next()).createDeserializer(this, var1);
                  var623 = var7;
                  if (var7 != null) {
                     this.putDeserializer((Type)var9, var7);
                     return var7;
                  }
               }

               String var10 = var1.getName().replace('$', '.');
               boolean var6 = var10.startsWith("java.awt.");
               byte var4 = 0;
               ObjectDeserializer var647 = var623;
               if (var6) {
                  var647 = var623;
                  if (AwtCodec.support(var1)) {
                     var647 = var623;
                     if (!awtError) {
                        for (int var3 = 0; var3 < 4; var3++) {
                           try {
                              String var624 = new String[]{"java.awt.Point", "java.awt.Font", "java.awt.Rectangle", "java.awt.Color"}[var3];
                              if (var624.equals(var10)) {
                                 Class var625 = Class.forName(var624);
                                 var647 = AwtCodec.instance;
                                 this.putDeserializer(var625, var647);
                                 return var647;
                              }
                           } finally {
                              ;
                           }
                        }

                        var647 = AwtCodec.instance;
                     }
                  }
               }

               var8 = var647;
               label5797:
               if (!jdk8Error) {
                  Object var626 = var647;

                  label5839: {
                     label5840: {
                        try {
                           if (var10.startsWith("java.time.")) {
                              break label5840;
                           }
                        } catch (Throwable var619) {
                           boolean var10001 = false;
                           break label5839;
                        }

                        var626 = var647;
                        var8 = var647;

                        try {
                           if (!var10.startsWith("java.util.Optional")) {
                              break label5797;
                           }
                        } catch (Throwable var618) {
                           boolean var669 = false;
                           break label5839;
                        }

                        int var639 = 0;

                        while (true) {
                           var8 = var647;
                           if (var639 >= 4) {
                              break label5797;
                           }

                           var626 = var647;

                           try {
                              var660 = new String[]{"java.util.Optional", "java.util.OptionalDouble", "java.util.OptionalInt", "java.util.OptionalLong"}[var639];
                           } catch (Throwable var616) {
                              boolean var670 = false;
                              break label5839;
                           }

                           var626 = var647;

                           try {
                              if (var660.equals(var10)) {
                                 break;
                              }
                           } catch (Throwable var617) {
                              boolean var671 = false;
                              break label5839;
                           }

                           var639++;
                        }

                        var626 = var647;

                        try {
                           var661 = Class.forName(var660);
                        } catch (Throwable var611) {
                           boolean var672 = false;
                           break label5839;
                        }

                        var626 = var647;

                        try {
                           var647 = OptionalCodec.instance;
                        } catch (Throwable var610) {
                           boolean var673 = false;
                           break label5839;
                        }

                        var626 = var647;

                        try {
                           this.putDeserializer(var661, var647);
                           return var647;
                        } catch (Throwable var609) {
                           boolean var674 = false;
                           break label5839;
                        }
                     }

                     int var640 = 0;

                     while (true) {
                        var8 = var647;
                        if (var640 >= 12) {
                           break label5797;
                        }

                        var626 = var647;

                        try {
                           var662 = new String[]{
                              "java.time.LocalDateTime",
                              "java.time.LocalDate",
                              "java.time.LocalTime",
                              "java.time.ZonedDateTime",
                              "java.time.OffsetDateTime",
                              "java.time.OffsetTime",
                              "java.time.ZoneOffset",
                              "java.time.ZoneRegion",
                              "java.time.ZoneId",
                              "java.time.Period",
                              "java.time.Duration",
                              "java.time.Instant"
                           }[var640];
                        } catch (Throwable var614) {
                           boolean var675 = false;
                           break label5839;
                        }

                        var626 = var647;

                        try {
                           if (var662.equals(var10)) {
                              break;
                           }
                        } catch (Throwable var615) {
                           boolean var676 = false;
                           break label5839;
                        }

                        var640++;
                     }

                     var626 = var647;

                     try {
                        var663 = Class.forName(var662);
                     } catch (Throwable var613) {
                        boolean var677 = false;
                        break label5839;
                     }

                     var626 = var647;

                     try {
                        var647 = Jdk8DateCodec.instance;
                     } catch (Throwable var612) {
                        boolean var678 = false;
                        break label5839;
                     }

                     var626 = var647;

                     label5734:
                     try {
                        this.putDeserializer(var663, var647);
                        return var647;
                     } catch (Throwable var608) {
                        boolean var679 = false;
                        break label5734;
                     }
                  }

                  jdk8Error = true;
                  var8 = (ObjectDeserializer)var626;
               }

               var627 = var8;
               label5730:
               if (!jodaError) {
                  var647 = var8;
                  var627 = var8;

                  label5844: {
                     try {
                        if (!var10.startsWith("org.joda.time.")) {
                           break label5730;
                        }
                     } catch (Throwable var607) {
                        boolean var680 = false;
                        break label5844;
                     }

                     int var641 = 0;

                     while (true) {
                        var627 = var8;
                        if (var641 >= 9) {
                           break label5730;
                        }

                        var647 = var8;

                        try {
                           var628 = new String[]{
                              "org.joda.time.DateTime",
                              "org.joda.time.LocalDate",
                              "org.joda.time.LocalDateTime",
                              "org.joda.time.LocalTime",
                              "org.joda.time.Instant",
                              "org.joda.time.Period",
                              "org.joda.time.Duration",
                              "org.joda.time.DateTimeZone",
                              "org.joda.time.format.DateTimeFormatter"
                           }[var641];
                        } catch (Throwable var605) {
                           boolean var681 = false;
                           break label5844;
                        }

                        var647 = var8;

                        try {
                           if (var628.equals(var10)) {
                              break;
                           }
                        } catch (Throwable var606) {
                           boolean var682 = false;
                           break label5844;
                        }

                        var641++;
                     }

                     var647 = var8;

                     Class var11;
                     try {
                        var11 = Class.forName(var628);
                     } catch (Throwable var604) {
                        boolean var683 = false;
                        break label5844;
                     }

                     var647 = var8;

                     try {
                        var629 = JodaCodec.instance;
                     } catch (Throwable var603) {
                        boolean var684 = false;
                        break label5844;
                     }

                     var647 = var629;

                     label5699:
                     try {
                        this.putDeserializer(var11, var629);
                        return var629;
                     } catch (Throwable var602) {
                        boolean var685 = false;
                        break label5699;
                     }
                  }

                  jodaError = true;
                  var627 = var647;
               }

               var647 = (ObjectDeserializer)var627;
               if (!guavaError) {
                  var647 = (ObjectDeserializer)var627;
                  label5694:
                  if (var10.startsWith("com.google.common.collect.")) {
                     int var642 = 0;

                     while (true) {
                        var647 = (ObjectDeserializer)var627;
                        if (var642 >= 5) {
                           break label5694;
                        }

                        var647 = (ObjectDeserializer)var627;

                        try {
                           var664 = new String[]{
                              "com.google.common.collect.HashMultimap",
                              "com.google.common.collect.LinkedListMultimap",
                              "com.google.common.collect.LinkedHashMultimap",
                              "com.google.common.collect.ArrayListMultimap",
                              "com.google.common.collect.TreeMultimap"
                           }[var642];
                        } catch (ClassNotFoundException var600) {
                           boolean var686 = false;
                           break;
                        }

                        var647 = (ObjectDeserializer)var627;

                        label5848: {
                           try {
                              if (!var664.equals(var10)) {
                                 break label5848;
                              }
                           } catch (ClassNotFoundException var601) {
                              boolean var687 = false;
                              break;
                           }

                           var647 = (ObjectDeserializer)var627;

                           try {
                              var665 = Class.forName(var664);
                           } catch (ClassNotFoundException var599) {
                              boolean var688 = false;
                              break;
                           }

                           var647 = (ObjectDeserializer)var627;

                           try {
                              var630 = GuavaCodec.instance;
                           } catch (ClassNotFoundException var598) {
                              boolean var689 = false;
                              break;
                           }

                           var647 = var630;

                           try {
                              this.putDeserializer(var665, var630);
                              return var630;
                           } catch (ClassNotFoundException var597) {
                              boolean var690 = false;
                              break;
                           }
                        }

                        var642++;
                     }

                     guavaError = true;
                  }
               }

               JSONType var631 = var647;
               if (var10.equals("java.nio.ByteBuffer")) {
                  var631 = ByteBufferCodec.instance;
                  this.putDeserializer(var1, var631);
               }

               if (var10.equals("java.nio.file.Path")) {
                  var631 = MiscCodec.instance;
                  this.putDeserializer(var1, var631);
               }

               if (var1 == Entry.class) {
                  var631 = MiscCodec.instance;
                  this.putDeserializer(var1, var631);
               }

               if (var10.equals("org.javamoney.moneta.Money")) {
                  var631 = MonetaCodec.instance;
                  this.putDeserializer(var1, var631);
               }

               ClassLoader var653 = Thread.currentThread().getContextClassLoader();

               label5655: {
                  try {
                     var666 = ServiceLoader.load(AutowiredObjectDeserializer.class, var653).iterator();
                  } catch (Exception var596) {
                     boolean var691 = false;
                     break label5655;
                  }

                  label5652:
                  while (true) {
                     try {
                        if (!var666.hasNext()) {
                           break;
                        }

                        var668 = (AutowiredObjectDeserializer)var666.next();
                        var654 = var668.getAutowiredFor().iterator();
                     } catch (Exception var595) {
                        boolean var692 = false;
                        break;
                     }

                     while (true) {
                        try {
                           if (!var654.hasNext()) {
                              break;
                           }

                           this.putDeserializer((Type)var654.next(), var668);
                        } catch (Exception var594) {
                           boolean var693 = false;
                           break label5652;
                        }
                     }
                  }
               }

               var647 = var631;
               if (var631 == null) {
                  var647 = this.get((Type)var9);
               }

               if (var647 != null) {
                  return var647;
               } else {
                  Object var622;
                  if (var1.isEnum()) {
                     if (this.jacksonCompatible) {
                        var631 = var1.getMethods();
                        int var5 = ((Object[])var631).length;

                        for (int var643 = var4; var643 < var5; var643++) {
                           if (TypeUtils.isJacksonCreator((Method)((Object[])var631)[var643])) {
                              var622 = this.createJavaBeanDeserializer(var1, (Type)var9);
                              this.putDeserializer((Type)var9, var622);
                              return var622;
                           }
                        }
                     }

                     Class var656 = (Class)JSON.getMixInAnnotations(var1);
                     if (var656 != null) {
                        var631 = var656;
                     } else {
                        var631 = var1;
                     }

                     var631 = TypeUtils.getAnnotation((Class<?>)var631, JSONType.class);
                     if (var631 != null) {
                        Class var635 = var631.deserializer();

                        label5623:
                        try {
                           ObjectDeserializer var638 = (ObjectDeserializer)var635.newInstance();
                           this.putDeserializer(var1, var638);
                           return var638;
                        } finally {
                           break label5623;
                        }
                     }

                     var8 = null;
                     Method var636;
                     if (var656 != null) {
                        Method var657 = getEnumCreator(var656, var1);
                        var636 = var8;
                        if (var657 != null) {
                           try {
                              var636 = var1.getMethod(var657.getName(), var657.getParameterTypes());
                           } catch (Exception var592) {
                              var636 = var8;
                           }
                        }
                     } else {
                        var636 = getEnumCreator(var1, var1);
                     }

                     if (var636 != null) {
                        EnumCreatorDeserializer var637 = new EnumCreatorDeserializer(var636);
                        this.putDeserializer(var1, var637);
                        return var637;
                     }

                     var622 = this.getEnumDeserializer(var1);
                  } else if (var1.isArray()) {
                     var622 = ObjectArrayCodec.instance;
                  } else if (var1 == Set.class || var1 == HashSet.class || var1 == Collection.class || var1 == List.class || var1 == ArrayList.class) {
                     var622 = CollectionCodec.instance;
                  } else if (Collection.class.isAssignableFrom(var1)) {
                     var622 = CollectionCodec.instance;
                  } else if (Map.class.isAssignableFrom(var1)) {
                     var622 = MapDeserializer.instance;
                  } else if (Throwable.class.isAssignableFrom(var1)) {
                     var622 = new ThrowableDeserializer(this, var1);
                  } else if (PropertyProcessable.class.isAssignableFrom(var1)) {
                     var622 = new PropertyProcessableDeserializer(var1);
                  } else if (var1 == InetAddress.class) {
                     var622 = MiscCodec.instance;
                  } else {
                     var622 = this.createJavaBeanDeserializer(var1, (Type)var9);
                  }

                  this.putDeserializer((Type)var9, var622);
                  return var622;
               }
            }
         }
      }
   }

   public ObjectDeserializer getDeserializer(Type var1) {
      ObjectDeserializer var2 = this.get(var1);
      if (var2 != null) {
         return var2;
      } else if (var1 instanceof Class) {
         return this.getDeserializer((Class<?>)var1, var1);
      } else if (var1 instanceof ParameterizedType) {
         Type var4 = ((ParameterizedType)var1).getRawType();
         return var4 instanceof Class ? this.getDeserializer((Class<?>)var4, var1) : this.getDeserializer(var4);
      } else {
         if (var1 instanceof WildcardType) {
            Type[] var3 = ((WildcardType)var1).getUpperBounds();
            if (var3.length == 1) {
               return this.getDeserializer(var3[0]);
            }
         }

         return JavaObjectDeserializer.instance;
      }
   }

   public IdentityHashMap<Type, ObjectDeserializer> getDeserializers() {
      return this.deserializers;
   }

   protected ObjectDeserializer getEnumDeserializer(Class<?> var1) {
      return new EnumDeserializer(var1);
   }

   public void initJavaBeanDeserializers(Class<?>... var1) {
      if (var1 != null) {
         for (Class var4 : var1) {
            if (var4 != null) {
               this.putDeserializer(var4, this.createJavaBeanDeserializer(var4, var4));
            }
         }
      }
   }

   public boolean isAsmEnable() {
      return this.asmEnable;
   }

   public boolean isAutoTypeSupport() {
      return this.autoTypeSupport;
   }

   public boolean isJacksonCompatible() {
      return this.jacksonCompatible;
   }

   public boolean isPrimitive(Class<?> var1) {
      return isPrimitive2(var1);
   }

   public boolean isSafeMode() {
      return this.safeMode;
   }

   public void putDeserializer(Type var1, ObjectDeserializer var2) {
      Type var5 = JSON.getMixInAnnotations(var1);
      if (var5 != null) {
         IdentityHashMap var4 = this.mixInDeserializers.get(var1);
         IdentityHashMap var3 = var4;
         if (var4 == null) {
            var3 = new IdentityHashMap(4);
            this.mixInDeserializers.put(var1, var3);
         }

         var3.put(var5, var2);
      } else {
         this.deserializers.put(var1, var2);
      }
   }

   public void register(Module var1) {
      this.modules.add(var1);
   }

   public void register(String var1, Class var2) {
      this.typeMapping.putIfAbsent(var1, var2);
   }

   public void setAsmEnable(boolean var1) {
      this.asmEnable = var1;
   }

   public void setAutoTypeSupport(boolean var1) {
      this.autoTypeSupport = var1;
   }

   public void setDefaultClassLoader(ClassLoader var1) {
      this.defaultClassLoader = var1;
   }

   public void setJacksonCompatible(boolean var1) {
      this.jacksonCompatible = var1;
   }

   public void setSafeMode(boolean var1) {
      this.safeMode = var1;
   }

   public interface AutoTypeCheckHandler {
      Class<?> handler(String var1, Class<?> var2, int var3);
   }
}
