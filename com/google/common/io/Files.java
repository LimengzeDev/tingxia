package com.google.common.io;

import com.google.common.base.Joiner;
import com.google.common.base.Optional;
import com.google.common.base.Preconditions;
import com.google.common.base.Predicate;
import com.google.common.base.Splitter;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Lists;
import com.google.common.graph.SuccessorsFunction;
import com.google.common.graph.Traverser;
import com.google.common.hash.HashCode;
import com.google.common.hash.HashFunction;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.RandomAccessFile;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel.MapMode;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
public final class Files {
   private static final SuccessorsFunction<File> FILE_TREE = new SuccessorsFunction<File>() {
      public Iterable<File> successors(File var1) {
         if (var1.isDirectory()) {
            File[] var2 = var1.listFiles();
            if (var2 != null) {
               return Collections.unmodifiableList(Arrays.asList(var2));
            }
         }

         return ImmutableList.of();
      }
   };
   private static final int TEMP_DIR_ATTEMPTS = 10000;

   private Files() {
   }

   @Deprecated
   public static void append(CharSequence var0, File var1, Charset var2) throws IOException {
      asCharSink(var1, var2, FileWriteMode.APPEND).write(var0);
   }

   public static ByteSink asByteSink(File var0, FileWriteMode... var1) {
      return new Files.FileByteSink(var0, var1);
   }

   public static ByteSource asByteSource(File var0) {
      return new Files.FileByteSource(var0);
   }

   public static CharSink asCharSink(File var0, Charset var1, FileWriteMode... var2) {
      return asByteSink(var0, var2).asCharSink(var1);
   }

   public static CharSource asCharSource(File var0, Charset var1) {
      return asByteSource(var0).asCharSource(var1);
   }

   public static void copy(File var0, File var1) throws IOException {
      Preconditions.checkArgument(var0.equals(var1) ^ true, "Source %s and destination %s must be different", var0, var1);
      asByteSource(var0).copyTo(asByteSink(var1));
   }

   public static void copy(File var0, OutputStream var1) throws IOException {
      asByteSource(var0).copyTo(var1);
   }

   @Deprecated
   public static void copy(File var0, Charset var1, Appendable var2) throws IOException {
      asCharSource(var0, var1).copyTo(var2);
   }

   public static void createParentDirs(File var0) throws IOException {
      Preconditions.checkNotNull(var0);
      File var1 = var0.getCanonicalFile().getParentFile();
      if (var1 != null) {
         var1.mkdirs();
         if (!var1.isDirectory()) {
            String var3 = String.valueOf(var0);
            StringBuilder var2 = new StringBuilder(String.valueOf(var3).length() + 39);
            var2.append("Unable to create parent directories of ");
            var2.append(var3);
            throw new IOException(var2.toString());
         }
      }
   }

   @Deprecated
   public static File createTempDir() {
      File var3 = new File(System.getProperty("java.io.tmpdir"));
      long var1 = System.currentTimeMillis();
      StringBuilder var4 = new StringBuilder(21);
      var4.append(var1);
      var4.append("-");
      String var7 = var4.toString();

      for (int var0 = 0; var0 < 10000; var0++) {
         StringBuilder var5 = new StringBuilder(String.valueOf(var7).length() + 11);
         var5.append(var7);
         var5.append(var0);
         File var8 = new File(var3, var5.toString());
         if (var8.mkdir()) {
            return var8;
         }
      }

      StringBuilder var6 = new StringBuilder(String.valueOf(var7).length() + 66 + String.valueOf(var7).length());
      var6.append("Failed to create directory within 10000 attempts (tried ");
      var6.append(var7);
      var6.append("0 to ");
      var6.append(var7);
      var6.append(9999);
      var6.append(')');
      throw new IllegalStateException(var6.toString());
   }

   public static boolean equal(File var0, File var1) throws IOException {
      Preconditions.checkNotNull(var0);
      Preconditions.checkNotNull(var1);
      if (var0 != var1 && !var0.equals(var1)) {
         long var2 = var0.length();
         long var4 = var1.length();
         return var2 != 0L && var4 != 0L && var2 != var4 ? false : asByteSource(var0).contentEquals(asByteSource(var1));
      } else {
         return true;
      }
   }

   public static Traverser<File> fileTraverser() {
      return Traverser.forTree(FILE_TREE);
   }

   public static String getFileExtension(String var0) {
      Preconditions.checkNotNull(var0);
      var0 = new File(var0).getName();
      int var1 = var0.lastIndexOf(46);
      if (var1 == -1) {
         var0 = "";
      } else {
         var0 = var0.substring(var1 + 1);
      }

      return var0;
   }

   public static String getNameWithoutExtension(String var0) {
      Preconditions.checkNotNull(var0);
      var0 = new File(var0).getName();
      int var1 = var0.lastIndexOf(46);
      if (var1 != -1) {
         var0 = var0.substring(0, var1);
      }

      return var0;
   }

   @Deprecated
   public static HashCode hash(File var0, HashFunction var1) throws IOException {
      return asByteSource(var0).hash(var1);
   }

   public static Predicate<File> isDirectory() {
      return Files.FilePredicate.IS_DIRECTORY;
   }

   public static Predicate<File> isFile() {
      return Files.FilePredicate.IS_FILE;
   }

   public static MappedByteBuffer map(File var0) throws IOException {
      Preconditions.checkNotNull(var0);
      return map(var0, MapMode.READ_ONLY);
   }

   public static MappedByteBuffer map(File var0, MapMode var1) throws IOException {
      return mapInternal(var0, var1, -1L);
   }

   public static MappedByteBuffer map(File var0, MapMode var1, long var2) throws IOException {
      boolean var4;
      if (var2 >= 0L) {
         var4 = true;
      } else {
         var4 = false;
      }

      Preconditions.checkArgument(var4, "size (%s) may not be negative", var2);
      return mapInternal(var0, var1, var2);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static MappedByteBuffer mapInternal(File var0, MapMode var1, long var2) throws IOException {
      Preconditions.checkNotNull(var0);
      Preconditions.checkNotNull(var1);
      Closer var7 = Closer.create();

      label195: {
         Throwable var10000;
         label196: {
            String var6;
            RandomAccessFile var8;
            label189: {
               label188: {
                  try {
                     var8 = new RandomAccessFile;
                     if (var1 == MapMode.READ_ONLY) {
                        break label188;
                     }
                  } catch (Throwable var38) {
                     var10000 = var38;
                     boolean var10001 = false;
                     break label196;
                  }

                  var6 = "rw";
                  break label189;
               }

               var6 = "r";
            }

            try {
               var8./* $VF: Unable to resugar constructor */<init>(var0, var6);
               var39 = var7.register(var7.register(var8).getChannel());
            } catch (Throwable var37) {
               var10000 = var37;
               boolean var42 = false;
               break label196;
            }

            long var4 = var2;
            if (var2 == -1L) {
               try {
                  var4 = var39.size();
               } catch (Throwable var36) {
                  var10000 = var36;
                  boolean var43 = false;
                  break label196;
               }
            }

            label175:
            try {
               var41 = var39.map(var1, 0L, var4);
               break label195;
            } catch (Throwable var35) {
               var10000 = var35;
               boolean var44 = false;
               break label175;
            }
         }

         Throwable var40 = var10000;

         try {
            throw var7.rethrow(var40);
         } finally {
            var7.close();
         }
      }

      var7.close();
      return var41;
   }

   public static void move(File var0, File var1) throws IOException {
      Preconditions.checkNotNull(var0);
      Preconditions.checkNotNull(var1);
      Preconditions.checkArgument(var0.equals(var1) ^ true, "Source %s and destination %s must be different", var0, var1);
      if (!var0.renameTo(var1)) {
         copy(var0, var1);
         if (!var0.delete()) {
            if (!var1.delete()) {
               String var5 = String.valueOf(var1);
               StringBuilder var3 = new StringBuilder(String.valueOf(var5).length() + 17);
               var3.append("Unable to delete ");
               var3.append(var5);
               throw new IOException(var3.toString());
            }

            String var4 = String.valueOf(var0);
            StringBuilder var2 = new StringBuilder(String.valueOf(var4).length() + 17);
            var2.append("Unable to delete ");
            var2.append(var4);
            throw new IOException(var2.toString());
         }
      }
   }

   public static BufferedReader newReader(File var0, Charset var1) throws FileNotFoundException {
      Preconditions.checkNotNull(var0);
      Preconditions.checkNotNull(var1);
      return new BufferedReader(new InputStreamReader(new FileInputStream(var0), var1));
   }

   public static BufferedWriter newWriter(File var0, Charset var1) throws FileNotFoundException {
      Preconditions.checkNotNull(var0);
      Preconditions.checkNotNull(var1);
      return new BufferedWriter(new OutputStreamWriter(new FileOutputStream(var0), var1));
   }

   @ParametricNullness
   @Deprecated
   public static <T> T readBytes(File var0, ByteProcessor<T> var1) throws IOException {
      return asByteSource(var0).read(var1);
   }

   @Deprecated
   @CheckForNull
   public static String readFirstLine(File var0, Charset var1) throws IOException {
      return asCharSource(var0, var1).readFirstLine();
   }

   @ParametricNullness
   @Deprecated
   public static <T> T readLines(File var0, Charset var1, LineProcessor<T> var2) throws IOException {
      return asCharSource(var0, var1).readLines(var2);
   }

   public static List<String> readLines(File var0, Charset var1) throws IOException {
      return asCharSource(var0, var1).readLines(new LineProcessor<List<String>>() {
         final List<String> result = Lists.newArrayList();

         public List<String> getResult() {
            return this.result;
         }

         @Override
         public boolean processLine(String var1) {
            this.result.add(var1);
            return true;
         }
      });
   }

   public static String simplifyPath(String var0) {
      Preconditions.checkNotNull(var0);
      int var1 = var0.length();
      String var3 = ".";
      if (var1 == 0) {
         return ".";
      } else {
         Iterable var4 = Splitter.on('/').omitEmptyStrings().split(var0);
         ArrayList var2 = new ArrayList();

         for (String var5 : var4) {
            var5.hashCode();
            if (!var5.equals(".")) {
               if (!var5.equals("..")) {
                  var2.add(var5);
               } else if (var2.size() > 0 && !((String)var2.get(var2.size() - 1)).equals("..")) {
                  var2.remove(var2.size() - 1);
               } else {
                  var2.add("..");
               }
            }
         }

         String var11 = Joiner.on('/').join(var2);
         String var9 = var11;
         if (var0.charAt(0) == '/') {
            var0 = String.valueOf(var11);
            if (var0.length() != 0) {
               var0 = "/".concat(var0);
            } else {
               var0 = new String("/");
            }

            var9 = var0;
         }

         while (var9.startsWith("/../")) {
            var9 = var9.substring(3);
         }

         if (var9.equals("/..")) {
            var0 = "/";
         } else if ("".equals(var9)) {
            var0 = var3;
         } else {
            var0 = var9;
         }

         return var0;
      }
   }

   public static byte[] toByteArray(File var0) throws IOException {
      return asByteSource(var0).read();
   }

   @Deprecated
   public static String toString(File var0, Charset var1) throws IOException {
      return asCharSource(var0, var1).read();
   }

   public static void touch(File var0) throws IOException {
      Preconditions.checkNotNull(var0);
      if (!var0.createNewFile() && !var0.setLastModified(System.currentTimeMillis())) {
         String var1 = String.valueOf(var0);
         StringBuilder var2 = new StringBuilder(String.valueOf(var1).length() + 38);
         var2.append("Unable to update modification time of ");
         var2.append(var1);
         throw new IOException(var2.toString());
      }
   }

   @Deprecated
   public static void write(CharSequence var0, File var1, Charset var2) throws IOException {
      asCharSink(var1, var2).write(var0);
   }

   public static void write(byte[] var0, File var1) throws IOException {
      asByteSink(var1).write(var0);
   }

   private static final class FileByteSink extends ByteSink {
      private final File file;
      private final ImmutableSet<FileWriteMode> modes;

      private FileByteSink(File var1, FileWriteMode... var2) {
         this.file = Preconditions.checkNotNull(var1);
         this.modes = ImmutableSet.copyOf(var2);
      }

      public FileOutputStream openStream() throws IOException {
         return new FileOutputStream(this.file, this.modes.contains(FileWriteMode.APPEND));
      }

      @Override
      public String toString() {
         String var2 = String.valueOf(this.file);
         String var3 = String.valueOf(this.modes);
         StringBuilder var1 = new StringBuilder(String.valueOf(var2).length() + 20 + String.valueOf(var3).length());
         var1.append("Files.asByteSink(");
         var1.append(var2);
         var1.append(", ");
         var1.append(var3);
         var1.append(")");
         return var1.toString();
      }
   }

   private static final class FileByteSource extends ByteSource {
      private final File file;

      private FileByteSource(File var1) {
         this.file = Preconditions.checkNotNull(var1);
      }

      public FileInputStream openStream() throws IOException {
         return new FileInputStream(this.file);
      }

      // $VF: Could not inline inconsistent finally blocks
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      @Override
      public byte[] read() throws IOException {
         Closer var1 = Closer.create();

         byte[] var10;
         try {
            FileInputStream var9 = var1.register(this.openStream());
            var10 = ByteStreams.toByteArray(var9, var9.getChannel().size());
         } catch (Throwable var8) {
            Throwable var2 = var8;

            try {
               throw var1.rethrow(var2);
            } finally {
               var1.close();
            }
         }

         var1.close();
         return var10;
      }

      @Override
      public long size() throws IOException {
         if (this.file.isFile()) {
            return this.file.length();
         } else {
            throw new FileNotFoundException(this.file.toString());
         }
      }

      @Override
      public Optional<Long> sizeIfKnown() {
         return this.file.isFile() ? Optional.of(this.file.length()) : Optional.absent();
      }

      @Override
      public String toString() {
         String var1 = String.valueOf(this.file);
         StringBuilder var2 = new StringBuilder(String.valueOf(var1).length() + 20);
         var2.append("Files.asByteSource(");
         var2.append(var1);
         var2.append(")");
         return var2.toString();
      }
   }

   private static enum FilePredicate implements Predicate<File> {
      IS_DIRECTORY {
         public boolean apply(File var1) {
            return var1.isDirectory();
         }

         @Override
         public String toString() {
            return "Files.isDirectory()";
         }
      },
      IS_FILE {
         public boolean apply(File var1) {
            return var1.isFile();
         }

         @Override
         public String toString() {
            return "Files.isFile()";
         }
      };
      private static final Files.FilePredicate[] $VALUES = $values();

      private FilePredicate() {
      }
   }
}
