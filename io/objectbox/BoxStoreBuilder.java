package io.objectbox;

import io.objectbox.flatbuffers.FlatBufferBuilder;
import io.objectbox.ideasonly.ModelUpdate;
import io.objectbox.model.FlatStoreOptions;
import java.io.File;
import java.io.InputStream;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;

public class BoxStoreBuilder {
   public static final int DEFAULT_MAX_DB_SIZE_KBYTE = 1048576;
   public static final String DEFAULT_NAME = "objectbox";
   private boolean android;
   private File baseDirectory;
   @Nullable
   Object context;
   int debugFlags;
   boolean debugRelations;
   File directory;
   final List<EntityInfo<?>> entityInfoList;
   TxCallback<?> failedReadTxAttemptCallback;
   int fileMode;
   private Factory<InputStream> initialDbFileFactory;
   long maxDataSizeInKByte;
   int maxReaders;
   long maxSizeInKByte = 1048576L;
   final byte[] model;
   ModelUpdate modelUpdate;
   private String name;
   boolean noReaderThreadLocals;
   int queryAttempts;
   boolean readOnly;
   @Nullable
   Object relinker;
   boolean skipReadSchema;
   boolean usePreviousCommit;
   short validateOnOpenMode;
   long validateOnOpenPageLimit;

   private BoxStoreBuilder() {
      this.entityInfoList = new ArrayList<>();
      this.model = null;
   }

   public BoxStoreBuilder(byte[] var1) {
      this.entityInfoList = new ArrayList<>();
      if (var1 != null) {
         this.model = Arrays.copyOf(var1, var1.length);
      } else {
         throw new IllegalArgumentException("Model may not be null");
      }
   }

   private void checkProvisionInitialDbFile() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 0
      // 01: getfield io/objectbox/BoxStoreBuilder.initialDbFileFactory Lio/objectbox/Factory;
      // 04: ifnull d7
      // 07: new java/io/File
      // 0a: dup
      // 0b: aload 0
      // 0c: getfield io/objectbox/BoxStoreBuilder.directory Ljava/io/File;
      // 0f: invokestatic io/objectbox/BoxStore.getCanonicalPath (Ljava/io/File;)Ljava/lang/String;
      // 12: ldc "data.mdb"
      // 14: invokespecial java/io/File.<init> (Ljava/lang/String;Ljava/lang/String;)V
      // 17: astore 3
      // 18: aload 3
      // 19: invokevirtual java/io/File.exists ()Z
      // 1c: ifne d7
      // 1f: aload 0
      // 20: getfield io/objectbox/BoxStoreBuilder.initialDbFileFactory Lio/objectbox/Factory;
      // 23: invokeinterface io/objectbox/Factory.provide ()Ljava/lang/Object; 1
      // 28: checkcast java/io/InputStream
      // 2b: astore 2
      // 2c: aload 2
      // 2d: ifnull 9b
      // 30: new java/io/BufferedInputStream
      // 33: astore 1
      // 34: aload 1
      // 35: aload 2
      // 36: invokespecial java/io/BufferedInputStream.<init> (Ljava/io/InputStream;)V
      // 39: new java/io/BufferedOutputStream
      // 3c: astore 2
      // 3d: new java/io/FileOutputStream
      // 40: astore 4
      // 42: aload 4
      // 44: aload 3
      // 45: invokespecial java/io/FileOutputStream.<init> (Ljava/io/File;)V
      // 48: aload 2
      // 49: aload 4
      // 4b: invokespecial java/io/BufferedOutputStream.<init> (Ljava/io/OutputStream;)V
      // 4e: aload 1
      // 4f: aload 2
      // 50: invokestatic org/greenrobot/essentials/io/IoUtils.copyAllBytes (Ljava/io/InputStream;Ljava/io/OutputStream;)I
      // 53: pop
      // 54: aload 2
      // 55: invokestatic org/greenrobot/essentials/io/IoUtils.safeClose (Ljava/io/Closeable;)V
      // 58: aload 1
      // 59: invokestatic org/greenrobot/essentials/io/IoUtils.safeClose (Ljava/io/Closeable;)V
      // 5c: goto d7
      // 5f: astore 4
      // 61: aload 1
      // 62: astore 3
      // 63: aload 4
      // 65: astore 1
      // 66: goto cd
      // 69: astore 3
      // 6a: aload 2
      // 6b: astore 4
      // 6d: aload 1
      // 6e: astore 2
      // 6f: aload 4
      // 71: astore 1
      // 72: goto b4
      // 75: astore 2
      // 76: aload 1
      // 77: astore 3
      // 78: aload 2
      // 79: astore 1
      // 7a: goto 8a
      // 7d: astore 2
      // 7e: aload 1
      // 7f: astore 3
      // 80: aload 2
      // 81: astore 1
      // 82: aload 3
      // 83: astore 2
      // 84: goto 90
      // 87: astore 1
      // 88: aload 2
      // 89: astore 3
      // 8a: aconst_null
      // 8b: astore 2
      // 8c: goto cd
      // 8f: astore 1
      // 90: aconst_null
      // 91: astore 4
      // 93: aload 1
      // 94: astore 3
      // 95: aload 4
      // 97: astore 1
      // 98: goto b4
      // 9b: new io/objectbox/exception/DbException
      // 9e: astore 1
      // 9f: aload 1
      // a0: ldc "Factory did not provide a resource"
      // a2: invokespecial io/objectbox/exception/DbException.<init> (Ljava/lang/String;)V
      // a5: aload 1
      // a6: athrow
      // a7: astore 1
      // a8: aconst_null
      // a9: astore 3
      // aa: aconst_null
      // ab: astore 2
      // ac: goto cd
      // af: astore 3
      // b0: aconst_null
      // b1: astore 2
      // b2: aconst_null
      // b3: astore 1
      // b4: new io/objectbox/exception/DbException
      // b7: astore 4
      // b9: aload 4
      // bb: ldc "Could not provision initial data file"
      // bd: aload 3
      // be: invokespecial io/objectbox/exception/DbException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // c1: aload 4
      // c3: athrow
      // c4: astore 4
      // c6: aload 2
      // c7: astore 3
      // c8: aload 1
      // c9: astore 2
      // ca: aload 4
      // cc: astore 1
      // cd: aload 2
      // ce: invokestatic org/greenrobot/essentials/io/IoUtils.safeClose (Ljava/io/Closeable;)V
      // d1: aload 3
      // d2: invokestatic org/greenrobot/essentials/io/IoUtils.safeClose (Ljava/io/Closeable;)V
      // d5: aload 1
      // d6: athrow
      // d7: return
   }

   public static BoxStoreBuilder createDebugWithoutModel() {
      BoxStoreBuilder var0 = new BoxStoreBuilder();
      var0.skipReadSchema = true;
      return var0;
   }

   private static String dbName(@Nullable String var0) {
      if (var0 == null) {
         var0 = "objectbox";
      }

      return var0;
   }

   static File getAndroidBaseDir(Object var0) {
      return new File(getAndroidFilesDir(var0), "objectbox");
   }

   static File getAndroidDbDir(Object var0, @Nullable String var1) {
      return new File(getAndroidBaseDir(var0), dbName(var1));
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   @Nonnull
   private static File getAndroidFilesDir(Object var0) {
      File var1;
      label30: {
         Exception var10000;
         label33: {
            File var2;
            Method var3;
            try {
               var3 = var0.getClass().getMethod("getFilesDir");
               var2 = (File)var3.invoke(var0);
            } catch (Exception var5) {
               var10000 = var5;
               boolean var10001 = false;
               break label33;
            }

            var1 = var2;
            if (var2 != null) {
               break label30;
            }

            try {
               System.err.println("getFilesDir() returned null - retrying once...");
               var1 = (File)var3.invoke(var0);
               break label30;
            } catch (Exception var4) {
               var10000 = var4;
               boolean var7 = false;
            }
         }

         var0 = var10000;
         throw new RuntimeException("Could not init with given Android context (must be sub class of android.content.Context)", var0);
      }

      if (var1 != null) {
         if (var1.exists()) {
            return var1;
         } else {
            throw new IllegalStateException("Android files dir does not exist");
         }
      } else {
         throw new IllegalStateException("Android files dir is null");
      }
   }

   private Object getApplicationContext(Object var1) {
      try {
         return var1.getClass().getMethod("getApplicationContext").invoke(var1);
      } catch (Exception var2) {
         throw new RuntimeException("context must be a valid Android Context", var2);
      }
   }

   static File getDbDir(@Nullable File var0, @Nullable String var1) {
      var1 = dbName(var1);
      return var0 != null ? new File(var0, var1) : new File(var1);
   }

   public BoxStoreBuilder androidContext(Object var1) {
      Objects.requireNonNull(var1, "Context may not be null");
      this.context = this.getApplicationContext(var1);
      var1 = getAndroidBaseDir(var1);
      if (!var1.exists()) {
         var1.mkdir();
         if (!var1.exists()) {
            StringBuilder var4 = new StringBuilder();
            var4.append("Could not init Android base dir at ");
            var4.append(var1.getAbsolutePath());
            throw new RuntimeException(var4.toString());
         }
      }

      if (var1.isDirectory()) {
         this.baseDirectory = var1;
         this.android = true;
         return this;
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append("Android base dir is not a dir: ");
         var2.append(var1.getAbsolutePath());
         throw new RuntimeException(var2.toString());
      }
   }

   public BoxStoreBuilder androidReLinker(Object var1) {
      if (this.context != null) {
         Objects.requireNonNull(var1, "ReLinkerInstance may not be null");
         this.relinker = var1;
         return this;
      } else {
         throw new IllegalArgumentException("Set a Context using androidContext(context) first");
      }
   }

   public BoxStoreBuilder baseDirectory(File var1) {
      if (this.directory == null) {
         this.baseDirectory = var1;
         return this;
      } else {
         throw new IllegalArgumentException("Already has directory, cannot assign base directory");
      }
   }

   public BoxStore build() {
      if (this.directory == null) {
         String var1 = dbName(this.name);
         this.name = var1;
         this.directory = getDbDir(this.baseDirectory, var1);
      }

      this.checkProvisionInitialDbFile();
      return new BoxStore(this);
   }

   public BoxStore buildDefault() {
      BoxStore var1 = this.build();
      BoxStore.setDefault(var1);
      return var1;
   }

   byte[] buildFlatStoreOptions(String var1) {
      FlatBufferBuilder var5 = new FlatBufferBuilder();
      var5.forceDefaults(true);
      int var2 = var5.createString(var1);
      FlatStoreOptions.startFlatStoreOptions(var5);
      FlatStoreOptions.addDirectoryPath(var5, var2);
      FlatStoreOptions.addMaxDbSizeInKbyte(var5, this.maxSizeInKByte);
      FlatStoreOptions.addFileMode(var5, (long)this.fileMode);
      FlatStoreOptions.addMaxReaders(var5, (long)this.maxReaders);
      int var6 = this.validateOnOpenMode;
      if (var6 != 0) {
         FlatStoreOptions.addValidateOnOpen(var5, var6);
         long var3 = this.validateOnOpenPageLimit;
         if (var3 != 0L) {
            FlatStoreOptions.addValidateOnOpenPageLimit(var5, var3);
         }
      }

      if (this.skipReadSchema) {
         FlatStoreOptions.addSkipReadSchema(var5, true);
      }

      if (this.usePreviousCommit) {
         FlatStoreOptions.addUsePreviousCommit(var5, true);
      }

      if (this.readOnly) {
         FlatStoreOptions.addReadOnly(var5, true);
      }

      if (this.noReaderThreadLocals) {
         FlatStoreOptions.addNoReaderThreadLocals(var5, true);
      }

      var6 = this.debugFlags;
      if (var6 != 0) {
         FlatStoreOptions.addDebugFlags(var5, (long)var6);
      }

      long var8 = this.maxDataSizeInKByte;
      if (var8 > 0L) {
         FlatStoreOptions.addMaxDataSizeInKbyte(var5, var8);
      }

      var5.finish(FlatStoreOptions.endFlatStoreOptions(var5));
      return var5.sizedByteArray();
   }

   public BoxStoreBuilder debugFlags(int var1) {
      this.debugFlags = var1;
      return this;
   }

   public BoxStoreBuilder debugRelations() {
      this.debugRelations = true;
      return this;
   }

   @Deprecated
   public BoxStoreBuilder debugTransactions() {
      this.debugFlags |= 3;
      return this;
   }

   public BoxStoreBuilder directory(File var1) {
      if (this.name == null) {
         if (!this.android && this.baseDirectory != null) {
            throw new IllegalArgumentException("Already has base directory, cannot assign directory");
         } else {
            this.directory = var1;
            return this;
         }
      } else {
         throw new IllegalArgumentException("Already has name, cannot assign directory");
      }
   }

   public void entity(EntityInfo<?> var1) {
      this.entityInfoList.add(var1);
   }

   public BoxStoreBuilder failedReadTxAttemptCallback(TxCallback<?> var1) {
      this.failedReadTxAttemptCallback = var1;
      return this;
   }

   public BoxStoreBuilder fileMode(int var1) {
      this.fileMode = var1;
      return this;
   }

   public BoxStoreBuilder initialDbFile(Factory<InputStream> var1) {
      this.initialDbFileFactory = var1;
      return this;
   }

   public BoxStoreBuilder initialDbFile(File var1) {
      return this.initialDbFile(new BoxStoreBuilder$$ExternalSyntheticLambda0(var1));
   }

   public BoxStoreBuilder maxDataSizeInKByte(long var1) {
      if (var1 < this.maxSizeInKByte) {
         this.maxDataSizeInKByte = var1;
         return this;
      } else {
         throw new IllegalArgumentException("maxDataSizeInKByte must be smaller than maxSizeInKByte.");
      }
   }

   public BoxStoreBuilder maxReaders(int var1) {
      this.maxReaders = var1;
      return this;
   }

   public BoxStoreBuilder maxSizeInKByte(long var1) {
      if (var1 > this.maxDataSizeInKByte) {
         this.maxSizeInKByte = var1;
         return this;
      } else {
         throw new IllegalArgumentException("maxSizeInKByte must be larger than maxDataSizeInKByte.");
      }
   }

   BoxStoreBuilder modelUpdate(ModelUpdate var1) {
      throw new UnsupportedOperationException("Not yet implemented");
   }

   public BoxStoreBuilder name(String var1) {
      if (this.directory == null) {
         if (!var1.contains("/") && !var1.contains("\\")) {
            this.name = var1;
            return this;
         } else {
            throw new IllegalArgumentException("Name may not contain (back) slashes. Use baseDirectory() or directory() to configure alternative directories");
         }
      } else {
         throw new IllegalArgumentException("Already has directory, cannot assign name");
      }
   }

   public BoxStoreBuilder noReaderThreadLocals() {
      this.noReaderThreadLocals = true;
      return this;
   }

   public BoxStoreBuilder queryAttempts(int var1) {
      if (var1 >= 1) {
         this.queryAttempts = var1;
         return this;
      } else {
         throw new IllegalArgumentException("Query attempts must >= 1");
      }
   }

   public BoxStoreBuilder readOnly() {
      this.readOnly = true;
      return this;
   }

   public BoxStoreBuilder usePreviousCommit() {
      this.usePreviousCommit = true;
      return this;
   }

   public BoxStoreBuilder validateOnOpen(short var1) {
      if (var1 >= 1 && var1 <= 5) {
         this.validateOnOpenMode = var1;
         return this;
      } else {
         throw new IllegalArgumentException("Must be one of ValidateOnOpenMode");
      }
   }

   public BoxStoreBuilder validateOnOpenPageLimit(long var1) {
      short var3 = this.validateOnOpenMode;
      if (var3 != 2 && var3 != 3) {
         throw new IllegalStateException("Must call validateOnOpen(mode) with mode Regular or WithLeaves first");
      } else if (var1 >= 1L) {
         this.validateOnOpenPageLimit = var1;
         return this;
      } else {
         throw new IllegalArgumentException("limit must be positive");
      }
   }
}
