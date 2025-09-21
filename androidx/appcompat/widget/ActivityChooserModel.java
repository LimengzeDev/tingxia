package androidx.appcompat.widget;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.database.DataSetObservable;
import android.os.AsyncTask;
import android.text.TextUtils;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class ActivityChooserModel extends DataSetObservable {
   static final String ATTRIBUTE_ACTIVITY = "activity";
   static final String ATTRIBUTE_TIME = "time";
   static final String ATTRIBUTE_WEIGHT = "weight";
   static final boolean DEBUG = false;
   private static final int DEFAULT_ACTIVITY_INFLATION = 5;
   private static final float DEFAULT_HISTORICAL_RECORD_WEIGHT = 1.0F;
   public static final String DEFAULT_HISTORY_FILE_NAME = "activity_choser_model_history.xml";
   public static final int DEFAULT_HISTORY_MAX_LENGTH = 50;
   private static final String HISTORY_FILE_EXTENSION = ".xml";
   private static final int INVALID_INDEX = -1;
   static final String LOG_TAG = "ActivityChooserModel";
   static final String TAG_HISTORICAL_RECORD = "historical-record";
   static final String TAG_HISTORICAL_RECORDS = "historical-records";
   private static final Map<String, ActivityChooserModel> sDataModelRegistry = new HashMap<>();
   private static final Object sRegistryLock = new Object();
   private final List<ActivityChooserModel.ActivityResolveInfo> mActivities;
   private ActivityChooserModel.OnChooseActivityListener mActivityChoserModelPolicy;
   private ActivityChooserModel.ActivitySorter mActivitySorter;
   boolean mCanReadHistoricalData;
   final Context mContext;
   private final List<ActivityChooserModel.HistoricalRecord> mHistoricalRecords;
   private boolean mHistoricalRecordsChanged;
   final String mHistoryFileName;
   private int mHistoryMaxSize;
   private final Object mInstanceLock = new Object();
   private Intent mIntent;
   private boolean mReadShareHistoryCalled;
   private boolean mReloadActivities;

   private ActivityChooserModel(Context var1, String var2) {
      this.mActivities = new ArrayList<>();
      this.mHistoricalRecords = new ArrayList<>();
      this.mActivitySorter = new ActivityChooserModel.DefaultSorter();
      this.mHistoryMaxSize = 50;
      this.mCanReadHistoricalData = true;
      this.mReadShareHistoryCalled = false;
      this.mHistoricalRecordsChanged = true;
      this.mReloadActivities = false;
      this.mContext = var1.getApplicationContext();
      if (!TextUtils.isEmpty(var2) && !var2.endsWith(".xml")) {
         StringBuilder var3 = new StringBuilder();
         var3.append(var2);
         var3.append(".xml");
         this.mHistoryFileName = var3.toString();
      } else {
         this.mHistoryFileName = var2;
      }
   }

   private boolean addHistoricalRecord(ActivityChooserModel.HistoricalRecord var1) {
      boolean var2 = this.mHistoricalRecords.add(var1);
      if (var2) {
         this.mHistoricalRecordsChanged = true;
         this.pruneExcessiveHistoricalRecordsIfNeeded();
         this.persistHistoricalDataIfNeeded();
         this.sortActivitiesIfNeeded();
         this.notifyChanged();
      }

      return var2;
   }

   private void ensureConsistentState() {
      boolean var1 = this.loadActivitiesIfNeeded();
      boolean var2 = this.readHistoricalDataIfNeeded();
      this.pruneExcessiveHistoricalRecordsIfNeeded();
      if (var1 | var2) {
         this.sortActivitiesIfNeeded();
         this.notifyChanged();
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static ActivityChooserModel get(Context var0, String var1) {
      Object var4 = sRegistryLock;
      synchronized (var4){} // $VF: monitorenter 

      Throwable var10000;
      label128: {
         ActivityChooserModel var3;
         Map var5;
         try {
            var5 = sDataModelRegistry;
            var3 = (ActivityChooserModel)var5.get(var1);
         } catch (Throwable var25) {
            var10000 = var25;
            boolean var10001 = false;
            break label128;
         }

         ActivityChooserModel var2 = var3;
         if (var3 == null) {
            try {
               var2 = new ActivityChooserModel(var0, var1);
               var5.put(var1, var2);
            } catch (Throwable var24) {
               var10000 = var24;
               boolean var27 = false;
               break label128;
            }
         }

         label117:
         try {
            // $VF: monitorexit
            return var2;
         } catch (Throwable var23) {
            var10000 = var23;
            boolean var28 = false;
            break label117;
         }
      }

      while (true) {
         Throwable var26 = var10000;

         try {
            // $VF: monitorexit
            throw var26;
         } catch (Throwable var22) {
            var10000 = var22;
            boolean var29 = false;
            continue;
         }
      }
   }

   private boolean loadActivitiesIfNeeded() {
      boolean var3 = this.mReloadActivities;
      int var1 = 0;
      if (var3 && this.mIntent != null) {
         this.mReloadActivities = false;
         this.mActivities.clear();
         List var4 = this.mContext.getPackageManager().queryIntentActivities(this.mIntent, 0);

         for (int var2 = var4.size(); var1 < var2; var1++) {
            ResolveInfo var5 = (ResolveInfo)var4.get(var1);
            this.mActivities.add(new ActivityChooserModel.ActivityResolveInfo(var5));
         }

         return true;
      } else {
         return false;
      }
   }

   private void persistHistoricalDataIfNeeded() {
      if (this.mReadShareHistoryCalled) {
         if (this.mHistoricalRecordsChanged) {
            this.mHistoricalRecordsChanged = false;
            if (!TextUtils.isEmpty(this.mHistoryFileName)) {
               new ActivityChooserModel.PersistHistoryAsyncTask(this)
                  .executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Object[]{new ArrayList<>(this.mHistoricalRecords), this.mHistoryFileName});
            }
         }
      } else {
         throw new IllegalStateException("No preceding call to #readHistoricalData");
      }
   }

   private void pruneExcessiveHistoricalRecordsIfNeeded() {
      int var2 = this.mHistoricalRecords.size() - this.mHistoryMaxSize;
      if (var2 > 0) {
         this.mHistoricalRecordsChanged = true;

         for (int var1 = 0; var1 < var2; var1++) {
            ActivityChooserModel.HistoricalRecord var3 = this.mHistoricalRecords.remove(0);
         }
      }
   }

   private boolean readHistoricalDataIfNeeded() {
      if (this.mCanReadHistoricalData && this.mHistoricalRecordsChanged && !TextUtils.isEmpty(this.mHistoryFileName)) {
         this.mCanReadHistoricalData = false;
         this.mReadShareHistoryCalled = true;
         this.readHistoricalDataImpl();
         return true;
      } else {
         return false;
      }
   }

   private void readHistoricalDataImpl() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 0
      // 001: getfield androidx/appcompat/widget/ActivityChooserModel.mContext Landroid/content/Context;
      // 004: aload 0
      // 005: getfield androidx/appcompat/widget/ActivityChooserModel.mHistoryFileName Ljava/lang/String;
      // 008: invokevirtual android/content/Context.openFileInput (Ljava/lang/String;)Ljava/io/FileInputStream;
      // 00b: astore 5
      // 00d: invokestatic android/util/Xml.newPullParser ()Lorg/xmlpull/v1/XmlPullParser;
      // 010: astore 7
      // 012: aload 7
      // 014: aload 5
      // 016: ldc_w "UTF-8"
      // 019: invokeinterface org/xmlpull/v1/XmlPullParser.setInput (Ljava/io/InputStream;Ljava/lang/String;)V 3
      // 01e: bipush 0
      // 01f: istore 2
      // 020: iload 2
      // 021: bipush 1
      // 022: if_icmpeq 035
      // 025: iload 2
      // 026: bipush 2
      // 027: if_icmpeq 035
      // 02a: aload 7
      // 02c: invokeinterface org/xmlpull/v1/XmlPullParser.next ()I 1
      // 031: istore 2
      // 032: goto 020
      // 035: ldc "historical-records"
      // 037: aload 7
      // 039: invokeinterface org/xmlpull/v1/XmlPullParser.getName ()Ljava/lang/String; 1
      // 03e: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 041: ifeq 0da
      // 044: aload 0
      // 045: getfield androidx/appcompat/widget/ActivityChooserModel.mHistoricalRecords Ljava/util/List;
      // 048: astore 6
      // 04a: aload 6
      // 04c: invokeinterface java/util/List.clear ()V 1
      // 051: aload 7
      // 053: invokeinterface org/xmlpull/v1/XmlPullParser.next ()I 1
      // 058: istore 2
      // 059: iload 2
      // 05a: bipush 1
      // 05b: if_icmpne 06b
      // 05e: aload 5
      // 060: ifnull 161
      // 063: aload 5
      // 065: invokevirtual java/io/FileInputStream.close ()V
      // 068: goto 161
      // 06b: iload 2
      // 06c: bipush 3
      // 06d: if_icmpeq 051
      // 070: iload 2
      // 071: bipush 4
      // 072: if_icmpne 078
      // 075: goto 051
      // 078: ldc "historical-record"
      // 07a: aload 7
      // 07c: invokeinterface org/xmlpull/v1/XmlPullParser.getName ()Ljava/lang/String; 1
      // 081: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 084: ifeq 0ca
      // 087: aload 7
      // 089: aconst_null
      // 08a: ldc "activity"
      // 08c: invokeinterface org/xmlpull/v1/XmlPullParser.getAttributeValue (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; 3
      // 091: astore 9
      // 093: aload 7
      // 095: aconst_null
      // 096: ldc "time"
      // 098: invokeinterface org/xmlpull/v1/XmlPullParser.getAttributeValue (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; 3
      // 09d: invokestatic java/lang/Long.parseLong (Ljava/lang/String;)J
      // 0a0: lstore 3
      // 0a1: aload 7
      // 0a3: aconst_null
      // 0a4: ldc "weight"
      // 0a6: invokeinterface org/xmlpull/v1/XmlPullParser.getAttributeValue (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; 3
      // 0ab: invokestatic java/lang/Float.parseFloat (Ljava/lang/String;)F
      // 0ae: fstore 1
      // 0af: new androidx/appcompat/widget/ActivityChooserModel$HistoricalRecord
      // 0b2: astore 8
      // 0b4: aload 8
      // 0b6: aload 9
      // 0b8: lload 3
      // 0b9: fload 1
      // 0ba: invokespecial androidx/appcompat/widget/ActivityChooserModel$HistoricalRecord.<init> (Ljava/lang/String;JF)V
      // 0bd: aload 6
      // 0bf: aload 8
      // 0c1: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 0c6: pop
      // 0c7: goto 051
      // 0ca: new org/xmlpull/v1/XmlPullParserException
      // 0cd: astore 6
      // 0cf: aload 6
      // 0d1: ldc_w "Share records file not well-formed."
      // 0d4: invokespecial org/xmlpull/v1/XmlPullParserException.<init> (Ljava/lang/String;)V
      // 0d7: aload 6
      // 0d9: athrow
      // 0da: new org/xmlpull/v1/XmlPullParserException
      // 0dd: astore 6
      // 0df: aload 6
      // 0e1: ldc_w "Share records file does not start with historical-records tag."
      // 0e4: invokespecial org/xmlpull/v1/XmlPullParserException.<init> (Ljava/lang/String;)V
      // 0e7: aload 6
      // 0e9: athrow
      // 0ea: astore 6
      // 0ec: goto 162
      // 0ef: astore 7
      // 0f1: getstatic androidx/appcompat/widget/ActivityChooserModel.LOG_TAG Ljava/lang/String;
      // 0f4: astore 8
      // 0f6: new java/lang/StringBuilder
      // 0f9: astore 6
      // 0fb: aload 6
      // 0fd: invokespecial java/lang/StringBuilder.<init> ()V
      // 100: aload 6
      // 102: ldc_w "Error reading historical recrod file: "
      // 105: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 108: pop
      // 109: aload 6
      // 10b: aload 0
      // 10c: getfield androidx/appcompat/widget/ActivityChooserModel.mHistoryFileName Ljava/lang/String;
      // 10f: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 112: pop
      // 113: aload 8
      // 115: aload 6
      // 117: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 11a: aload 7
      // 11c: invokestatic android/util/Log.e (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
      // 11f: pop
      // 120: aload 5
      // 122: ifnull 161
      // 125: goto 063
      // 128: astore 6
      // 12a: getstatic androidx/appcompat/widget/ActivityChooserModel.LOG_TAG Ljava/lang/String;
      // 12d: astore 7
      // 12f: new java/lang/StringBuilder
      // 132: astore 8
      // 134: aload 8
      // 136: invokespecial java/lang/StringBuilder.<init> ()V
      // 139: aload 8
      // 13b: ldc_w "Error reading historical recrod file: "
      // 13e: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 141: pop
      // 142: aload 8
      // 144: aload 0
      // 145: getfield androidx/appcompat/widget/ActivityChooserModel.mHistoryFileName Ljava/lang/String;
      // 148: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 14b: pop
      // 14c: aload 7
      // 14e: aload 8
      // 150: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 153: aload 6
      // 155: invokestatic android/util/Log.e (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
      // 158: pop
      // 159: aload 5
      // 15b: ifnull 161
      // 15e: goto 063
      // 161: return
      // 162: aload 5
      // 164: ifnull 16c
      // 167: aload 5
      // 169: invokevirtual java/io/FileInputStream.close ()V
      // 16c: aload 6
      // 16e: athrow
      // 16f: astore 5
      // 171: return
      // 172: astore 5
      // 174: goto 161
      // 177: astore 5
      // 179: goto 16c
   }

   private boolean sortActivitiesIfNeeded() {
      if (this.mActivitySorter != null && this.mIntent != null && !this.mActivities.isEmpty() && !this.mHistoricalRecords.isEmpty()) {
         this.mActivitySorter.sort(this.mIntent, this.mActivities, Collections.unmodifiableList(this.mHistoricalRecords));
         return true;
      } else {
         return false;
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public Intent chooseActivity(int var1) {
      Object var2 = this.mInstanceLock;
      synchronized (var2){} // $VF: monitorenter 

      Throwable var10000;
      label152: {
         try {
            if (this.mIntent == null) {
               // $VF: monitorexit
               return null;
            }
         } catch (Throwable var25) {
            var10000 = var25;
            boolean var10001 = false;
            break label152;
         }

         ComponentName var3;
         Intent var27;
         try {
            this.ensureConsistentState();
            ActivityChooserModel.ActivityResolveInfo var4 = this.mActivities.get(var1);
            var3 = new ComponentName(var4.resolveInfo.activityInfo.packageName, var4.resolveInfo.activityInfo.name);
            var27 = new Intent(this.mIntent);
            var27.setComponent(var3);
            if (this.mActivityChoserModelPolicy != null) {
               Intent var5 = new Intent(var27);
               if (this.mActivityChoserModelPolicy.onChooseActivity(this, var5)) {
                  // $VF: monitorexit
                  return null;
               }
            }
         } catch (Throwable var24) {
            var10000 = var24;
            boolean var29 = false;
            break label152;
         }

         label142:
         try {
            ActivityChooserModel.HistoricalRecord var28 = new ActivityChooserModel.HistoricalRecord(var3, System.currentTimeMillis(), 1.0F);
            this.addHistoricalRecord(var28);
            // $VF: monitorexit
            return var27;
         } catch (Throwable var23) {
            var10000 = var23;
            boolean var30 = false;
            break label142;
         }
      }

      while (true) {
         Throwable var26 = var10000;

         try {
            // $VF: monitorexit
            throw var26;
         } catch (Throwable var22) {
            var10000 = var22;
            boolean var31 = false;
            continue;
         }
      }
   }

   public ResolveInfo getActivity(int param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.NullPointerException: Cannot read field "id" because the return value of "org.jetbrains.java.decompiler.modules.decompiler.flow.FlattenStatementsHelper.getDirectNode(org.jetbrains.java.decompiler.modules.decompiler.stats.Statement)" is null
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:179)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.processStatement(ExprProcessor.java:112)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.getFinallyInformation(FinallyProcessor.java:136)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.iterateGraph(FinallyProcessor.java:85)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:178)
      //
      // Bytecode:
      // 00: aload 0
      // 01: getfield androidx/appcompat/widget/ActivityChooserModel.mInstanceLock Ljava/lang/Object;
      // 04: astore 2
      // 05: aload 2
      // 06: monitorenter
      // 07: aload 0
      // 08: invokespecial androidx/appcompat/widget/ActivityChooserModel.ensureConsistentState ()V
      // 0b: aload 0
      // 0c: getfield androidx/appcompat/widget/ActivityChooserModel.mActivities Ljava/util/List;
      // 0f: iload 1
      // 10: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 15: checkcast androidx/appcompat/widget/ActivityChooserModel$ActivityResolveInfo
      // 18: getfield androidx/appcompat/widget/ActivityChooserModel$ActivityResolveInfo.resolveInfo Landroid/content/pm/ResolveInfo;
      // 1b: astore 3
      // 1c: aload 2
      // 1d: monitorexit
      // 1e: aload 3
      // 1f: areturn
      // 20: astore 3
      // 21: aload 2
      // 22: monitorexit
      // 23: aload 3
      // 24: athrow
   }

   public int getActivityCount() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.NullPointerException: Cannot read field "id" because the return value of "org.jetbrains.java.decompiler.modules.decompiler.flow.FlattenStatementsHelper.getDirectNode(org.jetbrains.java.decompiler.modules.decompiler.stats.Statement)" is null
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:179)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.processStatement(ExprProcessor.java:112)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.getFinallyInformation(FinallyProcessor.java:136)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.iterateGraph(FinallyProcessor.java:85)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:178)
      //
      // Bytecode:
      // 00: aload 0
      // 01: getfield androidx/appcompat/widget/ActivityChooserModel.mInstanceLock Ljava/lang/Object;
      // 04: astore 2
      // 05: aload 2
      // 06: monitorenter
      // 07: aload 0
      // 08: invokespecial androidx/appcompat/widget/ActivityChooserModel.ensureConsistentState ()V
      // 0b: aload 0
      // 0c: getfield androidx/appcompat/widget/ActivityChooserModel.mActivities Ljava/util/List;
      // 0f: invokeinterface java/util/List.size ()I 1
      // 14: istore 1
      // 15: aload 2
      // 16: monitorexit
      // 17: iload 1
      // 18: ireturn
      // 19: astore 3
      // 1a: aload 2
      // 1b: monitorexit
      // 1c: aload 3
      // 1d: athrow
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public int getActivityIndex(ResolveInfo var1) {
      Object var4 = this.mInstanceLock;
      synchronized (var4){} // $VF: monitorenter 

      Throwable var10000;
      label171: {
         int var3;
         List var5;
         try {
            this.ensureConsistentState();
            var5 = this.mActivities;
            var3 = var5.size();
         } catch (Throwable var24) {
            var10000 = var24;
            boolean var10001 = false;
            break label171;
         }

         int var2 = 0;

         while (true) {
            if (var2 >= var3) {
               try {
                  // $VF: monitorexit
                  return -1;
               } catch (Throwable var23) {
                  var10000 = var23;
                  boolean var28 = false;
                  break;
               }
            }

            try {
               if (((ActivityChooserModel.ActivityResolveInfo)var5.get(var2)).resolveInfo == var1) {
                  // $VF: monitorexit
                  return var2;
               }
            } catch (Throwable var25) {
               var10000 = var25;
               boolean var27 = false;
               break;
            }

            var2++;
         }
      }

      while (true) {
         Throwable var26 = var10000;

         try {
            // $VF: monitorexit
            throw var26;
         } catch (Throwable var22) {
            var10000 = var22;
            boolean var29 = false;
            continue;
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public ResolveInfo getDefaultActivity() {
      Object var1 = this.mInstanceLock;
      synchronized (var1){} // $VF: monitorenter 

      Throwable var10000;
      label97: {
         try {
            this.ensureConsistentState();
            if (!this.mActivities.isEmpty()) {
               ResolveInfo var15 = this.mActivities.get(0).resolveInfo;
               // $VF: monitorexit
               return var15;
            }
         } catch (Throwable var14) {
            var10000 = var14;
            boolean var10001 = false;
            break label97;
         }

         label91:
         try {
            // $VF: monitorexit
            return null;
         } catch (Throwable var13) {
            var10000 = var13;
            boolean var16 = false;
            break label91;
         }
      }

      while (true) {
         Throwable var2 = var10000;

         try {
            // $VF: monitorexit
            throw var2;
         } catch (Throwable var12) {
            var10000 = var12;
            boolean var17 = false;
            continue;
         }
      }
   }

   public int getHistoryMaxSize() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.NullPointerException: Cannot read field "id" because the return value of "org.jetbrains.java.decompiler.modules.decompiler.flow.FlattenStatementsHelper.getDirectNode(org.jetbrains.java.decompiler.modules.decompiler.stats.Statement)" is null
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:179)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.processStatement(ExprProcessor.java:112)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.getFinallyInformation(FinallyProcessor.java:136)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.iterateGraph(FinallyProcessor.java:85)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:178)
      //
      // Bytecode:
      // 00: aload 0
      // 01: getfield androidx/appcompat/widget/ActivityChooserModel.mInstanceLock Ljava/lang/Object;
      // 04: astore 3
      // 05: aload 3
      // 06: monitorenter
      // 07: aload 0
      // 08: getfield androidx/appcompat/widget/ActivityChooserModel.mHistoryMaxSize I
      // 0b: istore 1
      // 0c: aload 3
      // 0d: monitorexit
      // 0e: iload 1
      // 0f: ireturn
      // 10: astore 2
      // 11: aload 3
      // 12: monitorexit
      // 13: aload 2
      // 14: athrow
   }

   public int getHistorySize() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.NullPointerException: Cannot read field "id" because the return value of "org.jetbrains.java.decompiler.modules.decompiler.flow.FlattenStatementsHelper.getDirectNode(org.jetbrains.java.decompiler.modules.decompiler.stats.Statement)" is null
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:179)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.processStatement(ExprProcessor.java:112)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.getFinallyInformation(FinallyProcessor.java:136)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.iterateGraph(FinallyProcessor.java:85)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:178)
      //
      // Bytecode:
      // 00: aload 0
      // 01: getfield androidx/appcompat/widget/ActivityChooserModel.mInstanceLock Ljava/lang/Object;
      // 04: astore 3
      // 05: aload 3
      // 06: monitorenter
      // 07: aload 0
      // 08: invokespecial androidx/appcompat/widget/ActivityChooserModel.ensureConsistentState ()V
      // 0b: aload 0
      // 0c: getfield androidx/appcompat/widget/ActivityChooserModel.mHistoricalRecords Ljava/util/List;
      // 0f: invokeinterface java/util/List.size ()I 1
      // 14: istore 1
      // 15: aload 3
      // 16: monitorexit
      // 17: iload 1
      // 18: ireturn
      // 19: astore 2
      // 1a: aload 3
      // 1b: monitorexit
      // 1c: aload 2
      // 1d: athrow
   }

   public Intent getIntent() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.NullPointerException: Cannot read field "id" because the return value of "org.jetbrains.java.decompiler.modules.decompiler.flow.FlattenStatementsHelper.getDirectNode(org.jetbrains.java.decompiler.modules.decompiler.stats.Statement)" is null
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:179)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.processStatement(ExprProcessor.java:112)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.getFinallyInformation(FinallyProcessor.java:136)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.iterateGraph(FinallyProcessor.java:85)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:178)
      //
      // Bytecode:
      // 00: aload 0
      // 01: getfield androidx/appcompat/widget/ActivityChooserModel.mInstanceLock Ljava/lang/Object;
      // 04: astore 1
      // 05: aload 1
      // 06: monitorenter
      // 07: aload 0
      // 08: getfield androidx/appcompat/widget/ActivityChooserModel.mIntent Landroid/content/Intent;
      // 0b: astore 2
      // 0c: aload 1
      // 0d: monitorexit
      // 0e: aload 2
      // 0f: areturn
      // 10: astore 2
      // 11: aload 1
      // 12: monitorexit
      // 13: aload 2
      // 14: athrow
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void setActivitySorter(ActivityChooserModel.ActivitySorter var1) {
      Object var2 = this.mInstanceLock;
      synchronized (var2){} // $VF: monitorenter 

      Throwable var10000;
      label145: {
         try {
            if (this.mActivitySorter == var1) {
               // $VF: monitorexit
               return;
            }
         } catch (Throwable var22) {
            var10000 = var22;
            boolean var10001 = false;
            break label145;
         }

         try {
            this.mActivitySorter = var1;
            if (this.sortActivitiesIfNeeded()) {
               this.notifyChanged();
            }
         } catch (Throwable var21) {
            var10000 = var21;
            boolean var24 = false;
            break label145;
         }

         label135:
         try {
            // $VF: monitorexit
            return;
         } catch (Throwable var20) {
            var10000 = var20;
            boolean var25 = false;
            break label135;
         }
      }

      while (true) {
         Throwable var23 = var10000;

         try {
            // $VF: monitorexit
            throw var23;
         } catch (Throwable var19) {
            var10000 = var19;
            boolean var26 = false;
            continue;
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void setDefaultActivity(int var1) {
      Object var3 = this.mInstanceLock;
      synchronized (var3){} // $VF: monitorenter 

      Throwable var10000;
      label135: {
         ActivityChooserModel.ActivityResolveInfo var4;
         ActivityChooserModel.ActivityResolveInfo var5;
         try {
            this.ensureConsistentState();
            var5 = this.mActivities.get(var1);
            var4 = this.mActivities.get(0);
         } catch (Throwable var25) {
            var10000 = var25;
            boolean var10001 = false;
            break label135;
         }

         float var2;
         if (var4 != null) {
            try {
               var2 = var4.weight - var5.weight + 5.0F;
            } catch (Throwable var24) {
               var10000 = var24;
               boolean var29 = false;
               break label135;
            }
         } else {
            var2 = 1.0F;
         }

         label123:
         try {
            ComponentName var27 = new ComponentName(var5.resolveInfo.activityInfo.packageName, var5.resolveInfo.activityInfo.name);
            ActivityChooserModel.HistoricalRecord var28 = new ActivityChooserModel.HistoricalRecord(var27, System.currentTimeMillis(), var2);
            this.addHistoricalRecord(var28);
            // $VF: monitorexit
            return;
         } catch (Throwable var23) {
            var10000 = var23;
            boolean var30 = false;
            break label123;
         }
      }

      while (true) {
         Throwable var26 = var10000;

         try {
            // $VF: monitorexit
            throw var26;
         } catch (Throwable var22) {
            var10000 = var22;
            boolean var31 = false;
            continue;
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void setHistoryMaxSize(int var1) {
      Object var2 = this.mInstanceLock;
      synchronized (var2){} // $VF: monitorenter 

      Throwable var10000;
      label145: {
         try {
            if (this.mHistoryMaxSize == var1) {
               // $VF: monitorexit
               return;
            }
         } catch (Throwable var23) {
            var10000 = var23;
            boolean var10001 = false;
            break label145;
         }

         try {
            this.mHistoryMaxSize = var1;
            this.pruneExcessiveHistoricalRecordsIfNeeded();
            if (this.sortActivitiesIfNeeded()) {
               this.notifyChanged();
            }
         } catch (Throwable var22) {
            var10000 = var22;
            boolean var24 = false;
            break label145;
         }

         label135:
         try {
            // $VF: monitorexit
            return;
         } catch (Throwable var21) {
            var10000 = var21;
            boolean var25 = false;
            break label135;
         }
      }

      while (true) {
         Throwable var3 = var10000;

         try {
            // $VF: monitorexit
            throw var3;
         } catch (Throwable var20) {
            var10000 = var20;
            boolean var26 = false;
            continue;
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void setIntent(Intent var1) {
      Object var2 = this.mInstanceLock;
      synchronized (var2){} // $VF: monitorenter 

      Throwable var10000;
      label97: {
         try {
            if (this.mIntent == var1) {
               // $VF: monitorexit
               return;
            }
         } catch (Throwable var14) {
            var10000 = var14;
            boolean var10001 = false;
            break label97;
         }

         label91:
         try {
            this.mIntent = var1;
            this.mReloadActivities = true;
            this.ensureConsistentState();
            // $VF: monitorexit
            return;
         } catch (Throwable var13) {
            var10000 = var13;
            boolean var16 = false;
            break label91;
         }
      }

      while (true) {
         Throwable var15 = var10000;

         try {
            // $VF: monitorexit
            throw var15;
         } catch (Throwable var12) {
            var10000 = var12;
            boolean var17 = false;
            continue;
         }
      }
   }

   public void setOnChooseActivityListener(ActivityChooserModel.OnChooseActivityListener param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.NullPointerException: Cannot read field "id" because the return value of "org.jetbrains.java.decompiler.modules.decompiler.flow.FlattenStatementsHelper.getDirectNode(org.jetbrains.java.decompiler.modules.decompiler.stats.Statement)" is null
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:179)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.processStatement(ExprProcessor.java:112)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.getFinallyInformation(FinallyProcessor.java:136)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.iterateGraph(FinallyProcessor.java:85)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:178)
      //
      // Bytecode:
      // 00: aload 0
      // 01: getfield androidx/appcompat/widget/ActivityChooserModel.mInstanceLock Ljava/lang/Object;
      // 04: astore 2
      // 05: aload 2
      // 06: monitorenter
      // 07: aload 0
      // 08: aload 1
      // 09: putfield androidx/appcompat/widget/ActivityChooserModel.mActivityChoserModelPolicy Landroidx/appcompat/widget/ActivityChooserModel$OnChooseActivityListener;
      // 0c: aload 2
      // 0d: monitorexit
      // 0e: return
      // 0f: astore 1
      // 10: aload 2
      // 11: monitorexit
      // 12: aload 1
      // 13: athrow
   }

   public interface ActivityChooserModelClient {
      void setActivityChooserModel(ActivityChooserModel var1);
   }

   public static final class ActivityResolveInfo implements Comparable<ActivityChooserModel.ActivityResolveInfo> {
      public final ResolveInfo resolveInfo;
      public float weight;

      public ActivityResolveInfo(ResolveInfo var1) {
         this.resolveInfo = var1;
      }

      public int compareTo(ActivityChooserModel.ActivityResolveInfo var1) {
         return Float.floatToIntBits(var1.weight) - Float.floatToIntBits(this.weight);
      }

      @Override
      public boolean equals(Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 == null) {
            return false;
         } else if (this.getClass() != var1.getClass()) {
            return false;
         } else {
            var1 = var1;
            return Float.floatToIntBits(this.weight) == Float.floatToIntBits(var1.weight);
         }
      }

      @Override
      public int hashCode() {
         return Float.floatToIntBits(this.weight) + 31;
      }

      @Override
      public String toString() {
         StringBuilder var1 = new StringBuilder();
         var1.append("[");
         var1.append("resolveInfo:");
         var1.append(this.resolveInfo.toString());
         var1.append("; weight:");
         var1.append(new BigDecimal((double)this.weight));
         var1.append("]");
         return var1.toString();
      }
   }

   public interface ActivitySorter {
      void sort(Intent var1, List<ActivityChooserModel.ActivityResolveInfo> var2, List<ActivityChooserModel.HistoricalRecord> var3);
   }

   private static final class DefaultSorter implements ActivityChooserModel.ActivitySorter {
      private static final float WEIGHT_DECAY_COEFFICIENT = 0.95F;
      private final Map<ComponentName, ActivityChooserModel.ActivityResolveInfo> mPackageNameToActivityMap = new HashMap<>();

      DefaultSorter() {
      }

      @Override
      public void sort(Intent var1, List<ActivityChooserModel.ActivityResolveInfo> var2, List<ActivityChooserModel.HistoricalRecord> var3) {
         Map var10 = this.mPackageNameToActivityMap;
         var10.clear();
         int var7 = var2.size();

         for (int var6 = 0; var6 < var7; var6++) {
            ActivityChooserModel.ActivityResolveInfo var8 = (ActivityChooserModel.ActivityResolveInfo)var2.get(var6);
            var8.weight = 0.0F;
            var10.put(new ComponentName(var8.resolveInfo.activityInfo.packageName, var8.resolveInfo.activityInfo.name), var8);
         }

         int var11 = var3.size() - 1;
         float var4 = 1.0F;

         while (var11 >= 0) {
            ActivityChooserModel.HistoricalRecord var12 = (ActivityChooserModel.HistoricalRecord)var3.get(var11);
            ActivityChooserModel.ActivityResolveInfo var9 = (ActivityChooserModel.ActivityResolveInfo)var10.get(var12.activity);
            float var5 = var4;
            if (var9 != null) {
               var9.weight = var9.weight + var12.weight * var4;
               var5 = var4 * 0.95F;
            }

            var11--;
            var4 = var5;
         }

         Collections.sort(var2);
      }
   }

   public static final class HistoricalRecord {
      public final ComponentName activity;
      public final long time;
      public final float weight;

      public HistoricalRecord(ComponentName var1, long var2, float var4) {
         this.activity = var1;
         this.time = var2;
         this.weight = var4;
      }

      public HistoricalRecord(String var1, long var2, float var4) {
         this(ComponentName.unflattenFromString(var1), var2, var4);
      }

      @Override
      public boolean equals(Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 == null) {
            return false;
         } else if (this.getClass() != var1.getClass()) {
            return false;
         } else {
            var1 = var1;
            ComponentName var2 = this.activity;
            if (var2 == null) {
               if (var1.activity != null) {
                  return false;
               }
            } else if (!var2.equals(var1.activity)) {
               return false;
            }

            return this.time != var1.time ? false : Float.floatToIntBits(this.weight) == Float.floatToIntBits(var1.weight);
         }
      }

      @Override
      public int hashCode() {
         ComponentName var4 = this.activity;
         int var1;
         if (var4 == null) {
            var1 = 0;
         } else {
            var1 = var4.hashCode();
         }

         long var2 = this.time;
         return ((var1 + 31) * 31 + (int)(var2 ^ var2 >>> 32)) * 31 + Float.floatToIntBits(this.weight);
      }

      @Override
      public String toString() {
         StringBuilder var1 = new StringBuilder();
         var1.append("[");
         var1.append("; activity:");
         var1.append(this.activity);
         var1.append("; time:");
         var1.append(this.time);
         var1.append("; weight:");
         var1.append(new BigDecimal((double)this.weight));
         var1.append("]");
         return var1.toString();
      }
   }

   public interface OnChooseActivityListener {
      boolean onChooseActivity(ActivityChooserModel var1, Intent var2);
   }

   private final class PersistHistoryAsyncTask extends AsyncTask<Object, Void, Void> {
      final ActivityChooserModel this$0;

      PersistHistoryAsyncTask(ActivityChooserModel var1) {
         this.this$0 = var1;
      }

      public Void doInBackground(Object... param1) {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         // java.lang.RuntimeException: parsing failure!
         //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
         //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
         //
         // Bytecode:
         // 000: aload 1
         // 001: bipush 0
         // 002: aaload
         // 003: checkcast java/util/List
         // 006: astore 5
         // 008: aload 1
         // 009: bipush 1
         // 00a: aaload
         // 00b: checkcast java/lang/String
         // 00e: astore 4
         // 010: aload 0
         // 011: getfield androidx/appcompat/widget/ActivityChooserModel$PersistHistoryAsyncTask.this$0 Landroidx/appcompat/widget/ActivityChooserModel;
         // 014: getfield androidx/appcompat/widget/ActivityChooserModel.mContext Landroid/content/Context;
         // 017: aload 4
         // 019: bipush 0
         // 01a: invokevirtual android/content/Context.openFileOutput (Ljava/lang/String;I)Ljava/io/FileOutputStream;
         // 01d: astore 1
         // 01e: invokestatic android/util/Xml.newSerializer ()Lorg/xmlpull/v1/XmlSerializer;
         // 021: astore 6
         // 023: aload 6
         // 025: aload 1
         // 026: aconst_null
         // 027: invokeinterface org/xmlpull/v1/XmlSerializer.setOutput (Ljava/io/OutputStream;Ljava/lang/String;)V 3
         // 02c: aload 6
         // 02e: ldc "UTF-8"
         // 030: bipush 1
         // 031: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
         // 034: invokeinterface org/xmlpull/v1/XmlSerializer.startDocument (Ljava/lang/String;Ljava/lang/Boolean;)V 3
         // 039: aload 6
         // 03b: aconst_null
         // 03c: ldc "historical-records"
         // 03e: invokeinterface org/xmlpull/v1/XmlSerializer.startTag (Ljava/lang/String;Ljava/lang/String;)Lorg/xmlpull/v1/XmlSerializer; 3
         // 043: pop
         // 044: aload 5
         // 046: invokeinterface java/util/List.size ()I 1
         // 04b: istore 3
         // 04c: bipush 0
         // 04d: istore 2
         // 04e: iload 2
         // 04f: iload 3
         // 050: if_icmpge 0b5
         // 053: aload 5
         // 055: bipush 0
         // 056: invokeinterface java/util/List.remove (I)Ljava/lang/Object; 2
         // 05b: checkcast androidx/appcompat/widget/ActivityChooserModel$HistoricalRecord
         // 05e: astore 4
         // 060: aload 6
         // 062: aconst_null
         // 063: ldc "historical-record"
         // 065: invokeinterface org/xmlpull/v1/XmlSerializer.startTag (Ljava/lang/String;Ljava/lang/String;)Lorg/xmlpull/v1/XmlSerializer; 3
         // 06a: pop
         // 06b: aload 6
         // 06d: aconst_null
         // 06e: ldc "activity"
         // 070: aload 4
         // 072: getfield androidx/appcompat/widget/ActivityChooserModel$HistoricalRecord.activity Landroid/content/ComponentName;
         // 075: invokevirtual android/content/ComponentName.flattenToString ()Ljava/lang/String;
         // 078: invokeinterface org/xmlpull/v1/XmlSerializer.attribute (Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lorg/xmlpull/v1/XmlSerializer; 4
         // 07d: pop
         // 07e: aload 6
         // 080: aconst_null
         // 081: ldc "time"
         // 083: aload 4
         // 085: getfield androidx/appcompat/widget/ActivityChooserModel$HistoricalRecord.time J
         // 088: invokestatic java/lang/String.valueOf (J)Ljava/lang/String;
         // 08b: invokeinterface org/xmlpull/v1/XmlSerializer.attribute (Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lorg/xmlpull/v1/XmlSerializer; 4
         // 090: pop
         // 091: aload 6
         // 093: aconst_null
         // 094: ldc "weight"
         // 096: aload 4
         // 098: getfield androidx/appcompat/widget/ActivityChooserModel$HistoricalRecord.weight F
         // 09b: invokestatic java/lang/String.valueOf (F)Ljava/lang/String;
         // 09e: invokeinterface org/xmlpull/v1/XmlSerializer.attribute (Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lorg/xmlpull/v1/XmlSerializer; 4
         // 0a3: pop
         // 0a4: aload 6
         // 0a6: aconst_null
         // 0a7: ldc "historical-record"
         // 0a9: invokeinterface org/xmlpull/v1/XmlSerializer.endTag (Ljava/lang/String;Ljava/lang/String;)Lorg/xmlpull/v1/XmlSerializer; 3
         // 0ae: pop
         // 0af: iinc 2 1
         // 0b2: goto 04e
         // 0b5: aload 6
         // 0b7: aconst_null
         // 0b8: ldc "historical-records"
         // 0ba: invokeinterface org/xmlpull/v1/XmlSerializer.endTag (Ljava/lang/String;Ljava/lang/String;)Lorg/xmlpull/v1/XmlSerializer; 3
         // 0bf: pop
         // 0c0: aload 6
         // 0c2: invokeinterface org/xmlpull/v1/XmlSerializer.endDocument ()V 1
         // 0c7: aload 0
         // 0c8: getfield androidx/appcompat/widget/ActivityChooserModel$PersistHistoryAsyncTask.this$0 Landroidx/appcompat/widget/ActivityChooserModel;
         // 0cb: bipush 1
         // 0cc: putfield androidx/appcompat/widget/ActivityChooserModel.mCanReadHistoricalData Z
         // 0cf: aload 1
         // 0d0: ifnull 1a5
         // 0d3: aload 1
         // 0d4: invokevirtual java/io/FileOutputStream.close ()V
         // 0d7: goto 1a5
         // 0da: astore 4
         // 0dc: goto 1a7
         // 0df: astore 4
         // 0e1: getstatic androidx/appcompat/widget/ActivityChooserModel.LOG_TAG Ljava/lang/String;
         // 0e4: astore 6
         // 0e6: new java/lang/StringBuilder
         // 0e9: astore 5
         // 0eb: aload 5
         // 0ed: invokespecial java/lang/StringBuilder.<init> ()V
         // 0f0: aload 5
         // 0f2: ldc "Error writing historical record file: "
         // 0f4: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // 0f7: pop
         // 0f8: aload 5
         // 0fa: aload 0
         // 0fb: getfield androidx/appcompat/widget/ActivityChooserModel$PersistHistoryAsyncTask.this$0 Landroidx/appcompat/widget/ActivityChooserModel;
         // 0fe: getfield androidx/appcompat/widget/ActivityChooserModel.mHistoryFileName Ljava/lang/String;
         // 101: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // 104: pop
         // 105: aload 6
         // 107: aload 5
         // 109: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
         // 10c: aload 4
         // 10e: invokestatic android/util/Log.e (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
         // 111: pop
         // 112: aload 0
         // 113: getfield androidx/appcompat/widget/ActivityChooserModel$PersistHistoryAsyncTask.this$0 Landroidx/appcompat/widget/ActivityChooserModel;
         // 116: bipush 1
         // 117: putfield androidx/appcompat/widget/ActivityChooserModel.mCanReadHistoricalData Z
         // 11a: aload 1
         // 11b: ifnull 1a5
         // 11e: goto 0d3
         // 121: astore 6
         // 123: getstatic androidx/appcompat/widget/ActivityChooserModel.LOG_TAG Ljava/lang/String;
         // 126: astore 5
         // 128: new java/lang/StringBuilder
         // 12b: astore 4
         // 12d: aload 4
         // 12f: invokespecial java/lang/StringBuilder.<init> ()V
         // 132: aload 4
         // 134: ldc "Error writing historical record file: "
         // 136: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // 139: pop
         // 13a: aload 4
         // 13c: aload 0
         // 13d: getfield androidx/appcompat/widget/ActivityChooserModel$PersistHistoryAsyncTask.this$0 Landroidx/appcompat/widget/ActivityChooserModel;
         // 140: getfield androidx/appcompat/widget/ActivityChooserModel.mHistoryFileName Ljava/lang/String;
         // 143: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // 146: pop
         // 147: aload 5
         // 149: aload 4
         // 14b: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
         // 14e: aload 6
         // 150: invokestatic android/util/Log.e (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
         // 153: pop
         // 154: aload 0
         // 155: getfield androidx/appcompat/widget/ActivityChooserModel$PersistHistoryAsyncTask.this$0 Landroidx/appcompat/widget/ActivityChooserModel;
         // 158: bipush 1
         // 159: putfield androidx/appcompat/widget/ActivityChooserModel.mCanReadHistoricalData Z
         // 15c: aload 1
         // 15d: ifnull 1a5
         // 160: goto 0d3
         // 163: astore 4
         // 165: getstatic androidx/appcompat/widget/ActivityChooserModel.LOG_TAG Ljava/lang/String;
         // 168: astore 6
         // 16a: new java/lang/StringBuilder
         // 16d: astore 5
         // 16f: aload 5
         // 171: invokespecial java/lang/StringBuilder.<init> ()V
         // 174: aload 5
         // 176: ldc "Error writing historical record file: "
         // 178: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // 17b: pop
         // 17c: aload 5
         // 17e: aload 0
         // 17f: getfield androidx/appcompat/widget/ActivityChooserModel$PersistHistoryAsyncTask.this$0 Landroidx/appcompat/widget/ActivityChooserModel;
         // 182: getfield androidx/appcompat/widget/ActivityChooserModel.mHistoryFileName Ljava/lang/String;
         // 185: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // 188: pop
         // 189: aload 6
         // 18b: aload 5
         // 18d: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
         // 190: aload 4
         // 192: invokestatic android/util/Log.e (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
         // 195: pop
         // 196: aload 0
         // 197: getfield androidx/appcompat/widget/ActivityChooserModel$PersistHistoryAsyncTask.this$0 Landroidx/appcompat/widget/ActivityChooserModel;
         // 19a: bipush 1
         // 19b: putfield androidx/appcompat/widget/ActivityChooserModel.mCanReadHistoricalData Z
         // 19e: aload 1
         // 19f: ifnull 1a5
         // 1a2: goto 0d3
         // 1a5: aconst_null
         // 1a6: areturn
         // 1a7: aload 0
         // 1a8: getfield androidx/appcompat/widget/ActivityChooserModel$PersistHistoryAsyncTask.this$0 Landroidx/appcompat/widget/ActivityChooserModel;
         // 1ab: bipush 1
         // 1ac: putfield androidx/appcompat/widget/ActivityChooserModel.mCanReadHistoricalData Z
         // 1af: aload 1
         // 1b0: ifnull 1b7
         // 1b3: aload 1
         // 1b4: invokevirtual java/io/FileOutputStream.close ()V
         // 1b7: aload 4
         // 1b9: athrow
         // 1ba: astore 5
         // 1bc: getstatic androidx/appcompat/widget/ActivityChooserModel.LOG_TAG Ljava/lang/String;
         // 1bf: astore 1
         // 1c0: new java/lang/StringBuilder
         // 1c3: dup
         // 1c4: invokespecial java/lang/StringBuilder.<init> ()V
         // 1c7: astore 6
         // 1c9: aload 6
         // 1cb: ldc "Error writing historical record file: "
         // 1cd: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // 1d0: pop
         // 1d1: aload 6
         // 1d3: aload 4
         // 1d5: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // 1d8: pop
         // 1d9: aload 1
         // 1da: aload 6
         // 1dc: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
         // 1df: aload 5
         // 1e1: invokestatic android/util/Log.e (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
         // 1e4: pop
         // 1e5: aconst_null
         // 1e6: areturn
         // 1e7: astore 1
         // 1e8: goto 1a5
         // 1eb: astore 1
         // 1ec: goto 1b7
      }
   }
}
