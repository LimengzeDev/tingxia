package com.google.common.reflect;

import com.google.common.base.CharMatcher;
import com.google.common.base.Preconditions;
import com.google.common.base.Predicate;
import com.google.common.base.Splitter;
import com.google.common.base.StandardSystemProperty;
import com.google.common.collect.FluentIterable;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Maps;
import com.google.common.collect.UnmodifiableIterator;
import com.google.common.io.ByteSource;
import com.google.common.io.CharSource;
import com.google.common.io.Resources;
import java.io.File;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URISyntaxException;
import java.net.URL;
import java.net.URLClassLoader;
import java.nio.charset.Charset;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.Map.Entry;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;
import java.util.jar.Manifest;
import java.util.jar.Attributes.Name;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
public final class ClassPath {
   private static final String CLASS_FILE_NAME_EXTENSION = ".class";
   private static final Splitter CLASS_PATH_ATTRIBUTE_SEPARATOR = Splitter.on(" ").omitEmptyStrings();
   private static final Logger logger = Logger.getLogger(ClassPath.class.getName());
   private final ImmutableSet<ClassPath.ResourceInfo> resources;

   private ClassPath(ImmutableSet<ClassPath.ResourceInfo> var1) {
      this.resources = var1;
   }

   public static ClassPath from(ClassLoader var0) throws IOException {
      ImmutableSet var1 = locationsFrom(var0);
      HashSet var3 = new HashSet();
      UnmodifiableIterator var2 = var1.iterator();

      while (var2.hasNext()) {
         var3.add(((ClassPath.LocationInfo)var2.next()).file());
      }

      ImmutableSet.Builder var5 = ImmutableSet.builder();
      UnmodifiableIterator var4 = var1.iterator();

      while (var4.hasNext()) {
         var5.addAll(((ClassPath.LocationInfo)var4.next()).scanResources(var3));
      }

      return new ClassPath(var5.build());
   }

   private static ImmutableList<URL> getClassLoaderUrls(ClassLoader var0) {
      if (var0 instanceof URLClassLoader) {
         return ImmutableList.copyOf(((URLClassLoader)var0).getURLs());
      } else {
         return var0.equals(ClassLoader.getSystemClassLoader()) ? parseJavaClassPath() : ImmutableList.of();
      }
   }

   static String getClassName(String var0) {
      return var0.substring(0, var0.length() - 6).replace('/', '.');
   }

   static ImmutableMap<File, ClassLoader> getClassPathEntries(ClassLoader var0) {
      LinkedHashMap var1 = Maps.newLinkedHashMap();
      ClassLoader var2 = var0.getParent();
      if (var2 != null) {
         var1.putAll(getClassPathEntries(var2));
      }

      for (URL var3 : getClassLoaderUrls(var0)) {
         if (var3.getProtocol().equals("file")) {
            File var5 = toFile(var3);
            if (!var1.containsKey(var5)) {
               var1.put(var5, var0);
            }
         }
      }

      return ImmutableMap.copyOf(var1);
   }

   static URL getClassPathEntry(File var0, String var1) throws MalformedURLException {
      return new URL(var0.toURI().toURL(), var1);
   }

   static ImmutableSet<File> getClassPathFromManifest(File var0, @CheckForNull Manifest var1) {
      if (var1 == null) {
         return ImmutableSet.of();
      } else {
         ImmutableSet.Builder var2 = ImmutableSet.builder();
         String var6 = var1.getMainAttributes().getValue(Name.CLASS_PATH.toString());
         if (var6 != null) {
            Iterator var3 = CLASS_PATH_ATTRIBUTE_SEPARATOR.split(var6).iterator();

            while (true) {
               URL var10;
               while (true) {
                  if (!var3.hasNext()) {
                     return var2.build();
                  }

                  String var7 = (String)var3.next();

                  try {
                     var10 = getClassPathEntry(var0, var7);
                     break;
                  } catch (MalformedURLException var5) {
                     Logger var4 = logger;
                     String var8 = String.valueOf(var7);
                     String var9;
                     if (var8.length() != 0) {
                        var9 = "Invalid Class-Path entry: ".concat(var8);
                     } else {
                        var9 = new String("Invalid Class-Path entry: ");
                     }

                     var4.warning(var9);
                  }
               }

               if (var10.getProtocol().equals("file")) {
                  var2.add(toFile(var10));
               }
            }
         } else {
            return var2.build();
         }
      }
   }

   static ImmutableSet<ClassPath.LocationInfo> locationsFrom(ClassLoader var0) {
      ImmutableSet.Builder var1 = ImmutableSet.builder();

      for (Entry var2 : getClassPathEntries(var0).entrySet()) {
         var1.add(new ClassPath.LocationInfo((File)var2.getKey(), (ClassLoader)var2.getValue()));
      }

      return var1.build();
   }

   static ImmutableList<URL> parseJavaClassPath() {
      ImmutableList.Builder var1 = ImmutableList.builder();

      for (String var0 : Splitter.on(StandardSystemProperty.PATH_SEPARATOR.value()).split(StandardSystemProperty.JAVA_CLASS_PATH.value())) {
         try {
            try {
               File var11 = new File(var0);
               var1.add(var11.toURI().toURL());
            } catch (SecurityException var6) {
               File var4 = new File(var0);
               URL var10 = new URL("file", null, var4.getAbsolutePath());
               var1.add(var10);
            }
         } catch (MalformedURLException var7) {
            Logger var5 = logger;
            Level var3 = Level.WARNING;
            var0 = String.valueOf(var0);
            if (var0.length() != 0) {
               var0 = "malformed classpath entry: ".concat(var0);
            } else {
               var0 = new String("malformed classpath entry: ");
            }

            var5.log(var3, var0, (Throwable)var7);
         }
      }

      return var1.build();
   }

   static File toFile(URL var0) {
      Preconditions.checkArgument(var0.getProtocol().equals("file"));

      try {
         return new File(var0.toURI());
      } catch (URISyntaxException var2) {
         return new File(var0.getPath());
      }
   }

   public ImmutableSet<ClassPath.ClassInfo> getAllClasses() {
      return FluentIterable.from(this.resources).filter(ClassPath.ClassInfo.class).toSet();
   }

   public ImmutableSet<ClassPath.ResourceInfo> getResources() {
      return this.resources;
   }

   public ImmutableSet<ClassPath.ClassInfo> getTopLevelClasses() {
      return FluentIterable.from(this.resources).filter(ClassPath.ClassInfo.class).filter(new Predicate<ClassPath.ClassInfo>(this) {
         public boolean apply(ClassPath.ClassInfo var1) {
            return var1.isTopLevel();
         }
      }).toSet();
   }

   public ImmutableSet<ClassPath.ClassInfo> getTopLevelClasses(String var1) {
      Preconditions.checkNotNull(var1);
      ImmutableSet.Builder var2 = ImmutableSet.builder();

      for (ClassPath.ClassInfo var4 : this.getTopLevelClasses()) {
         if (var4.getPackageName().equals(var1)) {
            var2.add(var4);
         }
      }

      return var2.build();
   }

   public ImmutableSet<ClassPath.ClassInfo> getTopLevelClassesRecursive(String var1) {
      Preconditions.checkNotNull(var1);
      StringBuilder var2 = new StringBuilder(String.valueOf(var1).length() + 1);
      var2.append(var1);
      var2.append('.');
      String var4 = var2.toString();
      ImmutableSet.Builder var3 = ImmutableSet.builder();

      for (ClassPath.ClassInfo var6 : this.getTopLevelClasses()) {
         if (var6.getName().startsWith(var4)) {
            var3.add(var6);
         }
      }

      return var3.build();
   }

   public static final class ClassInfo extends ClassPath.ResourceInfo {
      private final String className;

      ClassInfo(File var1, String var2, ClassLoader var3) {
         super(var1, var2, var3);
         this.className = ClassPath.getClassName(var2);
      }

      public String getName() {
         return this.className;
      }

      public String getPackageName() {
         return Reflection.getPackageName(this.className);
      }

      public String getSimpleName() {
         int var1 = this.className.lastIndexOf(36);
         if (var1 != -1) {
            String var3 = this.className.substring(var1 + 1);
            return CharMatcher.inRange('0', '9').trimLeadingFrom(var3);
         } else {
            String var2 = this.getPackageName();
            return var2.isEmpty() ? this.className : this.className.substring(var2.length() + 1);
         }
      }

      public boolean isTopLevel() {
         boolean var1;
         if (this.className.indexOf(36) == -1) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public Class<?> load() {
         try {
            return this.loader.loadClass(this.className);
         } catch (ClassNotFoundException var2) {
            throw new IllegalStateException(var2);
         }
      }

      @Override
      public String toString() {
         return this.className;
      }
   }

   static final class LocationInfo {
      private final ClassLoader classloader;
      final File home;

      LocationInfo(File var1, ClassLoader var2) {
         this.home = Preconditions.checkNotNull(var1);
         this.classloader = Preconditions.checkNotNull(var2);
      }

      private void scan(File var1, Set<File> var2, ImmutableSet.Builder<ClassPath.ResourceInfo> var3) throws IOException {
         boolean var4;
         try {
            var4 = var1.exists();
         } catch (SecurityException var6) {
            Logger var8 = ClassPath.logger;
            String var7 = String.valueOf(var1);
            String var5 = String.valueOf(var6);
            StringBuilder var9 = new StringBuilder(String.valueOf(var7).length() + 16 + String.valueOf(var5).length());
            var9.append("Cannot access ");
            var9.append(var7);
            var9.append(": ");
            var9.append(var5);
            var8.warning(var9.toString());
            return;
         }

         if (var4) {
            if (var1.isDirectory()) {
               this.scanDirectory(var1, var3);
            } else {
               this.scanJar(var1, var2, var3);
            }
         }
      }

      private void scanDirectory(File var1, ImmutableSet.Builder<ClassPath.ResourceInfo> var2) throws IOException {
         HashSet var3 = new HashSet();
         var3.add(var1.getCanonicalFile());
         this.scanDirectory(var1, "", var3, var2);
      }

      private void scanDirectory(File var1, String var2, Set<File> var3, ImmutableSet.Builder<ClassPath.ResourceInfo> var4) throws IOException {
         File[] var7 = var1.listFiles();
         if (var7 == null) {
            Logger var14 = ClassPath.logger;
            String var15 = String.valueOf(var1);
            StringBuilder var13 = new StringBuilder(String.valueOf(var15).length() + 22);
            var13.append("Cannot read directory ");
            var13.append(var15);
            var14.warning(var13.toString());
         } else {
            for (File var8 : var7) {
               String var10 = var8.getName();
               if (var8.isDirectory()) {
                  var8 = var8.getCanonicalFile();
                  if (var3.add(var8)) {
                     StringBuilder var9 = new StringBuilder(String.valueOf(var2).length() + 1 + String.valueOf(var10).length());
                     var9.append(var2);
                     var9.append(var10);
                     var9.append("/");
                     this.scanDirectory(var8, var9.toString(), var3, var4);
                     var3.remove(var8);
                  }
               } else {
                  String var17 = String.valueOf(var2);
                  String var11 = String.valueOf(var10);
                  String var12;
                  if (var11.length() != 0) {
                     var12 = var17.concat(var11);
                  } else {
                     var12 = new String(var17);
                  }

                  if (!var12.equals("META-INF/MANIFEST.MF")) {
                     var4.add(ClassPath.ResourceInfo.of(var8, var12, this.classloader));
                  }
               }
            }
         }
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      // $VF: Could not inline inconsistent finally blocks
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      private void scanJar(File var1, Set<File> var2, ImmutableSet.Builder<ClassPath.ResourceInfo> var3) throws IOException {
         JarFile var4;
         try {
            var4 = new JarFile(var1);
         } catch (IOException var26) {
            return;
         }

         label156: {
            Throwable var10000;
            label151: {
               UnmodifiableIterator var5;
               try {
                  var5 = ClassPath.getClassPathFromManifest(var1, var4.getManifest()).iterator();
               } catch (Throwable var28) {
                  var10000 = var28;
                  boolean var10001 = false;
                  break label151;
               }

               while (true) {
                  try {
                     while (var5.hasNext()) {
                        var1 = (File)var5.next();
                        if (var2.add(var1.getCanonicalFile())) {
                           this.scan(var1, var2, var3);
                        }
                     }
                  } catch (Throwable var29) {
                     var10000 = var29;
                     boolean var32 = false;
                     break;
                  }

                  try {
                     this.scanJarFile(var4, var3);
                     break label156;
                  } catch (Throwable var27) {
                     var10000 = var27;
                     boolean var33 = false;
                     break;
                  }
               }
            }

            Throwable var31 = var10000;

            try {
               var4.close();
            } catch (IOException var24) {
            }

            throw var31;
         }

         try {
            var4.close();
         } catch (IOException var25) {
         }
      }

      private void scanJarFile(JarFile var1, ImmutableSet.Builder<ClassPath.ResourceInfo> var2) {
         Enumeration var4 = var1.entries();

         while (var4.hasMoreElements()) {
            JarEntry var3 = (JarEntry)var4.nextElement();
            if (!var3.isDirectory() && !var3.getName().equals("META-INF/MANIFEST.MF")) {
               var2.add(ClassPath.ResourceInfo.of(new File(var1.getName()), var3.getName(), this.classloader));
            }
         }
      }

      @Override
      public boolean equals(@CheckForNull Object var1) {
         boolean var4 = var1 instanceof ClassPath.LocationInfo;
         boolean var3 = false;
         boolean var2 = var3;
         if (var4) {
            var1 = var1;
            var2 = var3;
            if (this.home.equals(var1.home)) {
               var2 = var3;
               if (this.classloader.equals(var1.classloader)) {
                  var2 = true;
               }
            }
         }

         return var2;
      }

      public final File file() {
         return this.home;
      }

      @Override
      public int hashCode() {
         return this.home.hashCode();
      }

      public ImmutableSet<ClassPath.ResourceInfo> scanResources() throws IOException {
         return this.scanResources(new HashSet<>());
      }

      public ImmutableSet<ClassPath.ResourceInfo> scanResources(Set<File> var1) throws IOException {
         ImmutableSet.Builder var2 = ImmutableSet.builder();
         var1.add(this.home);
         this.scan(this.home, var1, var2);
         return var2.build();
      }

      @Override
      public String toString() {
         return this.home.toString();
      }
   }

   public static class ResourceInfo {
      private final File file;
      final ClassLoader loader;
      private final String resourceName;

      ResourceInfo(File var1, String var2, ClassLoader var3) {
         this.file = Preconditions.checkNotNull(var1);
         this.resourceName = Preconditions.checkNotNull(var2);
         this.loader = Preconditions.checkNotNull(var3);
      }

      static ClassPath.ResourceInfo of(File var0, String var1, ClassLoader var2) {
         return (ClassPath.ResourceInfo)(var1.endsWith(".class") ? new ClassPath.ClassInfo(var0, var1, var2) : new ClassPath.ResourceInfo(var0, var1, var2));
      }

      public final ByteSource asByteSource() {
         return Resources.asByteSource(this.url());
      }

      public final CharSource asCharSource(Charset var1) {
         return Resources.asCharSource(this.url(), var1);
      }

      @Override
      public boolean equals(@CheckForNull Object var1) {
         boolean var4 = var1 instanceof ClassPath.ResourceInfo;
         boolean var3 = false;
         boolean var2 = var3;
         if (var4) {
            var1 = var1;
            var2 = var3;
            if (this.resourceName.equals(var1.resourceName)) {
               var2 = var3;
               if (this.loader == var1.loader) {
                  var2 = true;
               }
            }
         }

         return var2;
      }

      final File getFile() {
         return this.file;
      }

      public final String getResourceName() {
         return this.resourceName;
      }

      @Override
      public int hashCode() {
         return this.resourceName.hashCode();
      }

      @Override
      public String toString() {
         return this.resourceName;
      }

      public final URL url() {
         URL var1 = this.loader.getResource(this.resourceName);
         if (var1 != null) {
            return var1;
         } else {
            throw new NoSuchElementException(this.resourceName);
         }
      }
   }
}
