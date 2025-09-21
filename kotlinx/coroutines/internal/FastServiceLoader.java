package kotlinx.coroutines.internal

import java.io.BufferedReader
import java.io.Closeable
import java.io.InputStreamReader
import java.net.URL
import java.util.ArrayList
import java.util.Collections
import java.util.LinkedHashSet
import java.util.ServiceLoader
import java.util.jar.JarFile
import java.util.zip.ZipEntry
import kotlin.jvm.internal.InlineMarker

internal object FastServiceLoader private constructor() {
   @JvmStatic
   public FastServiceLoader INSTANCE = new FastServiceLoader();

   private const val PREFIX: String = "META-INF/services/"


   private inline fun createInstanceOf(baseClass: Class<MainDispatcherFactory>, serviceClass: String): MainDispatcherFactory? {
      try {
         var4 = var1.cast(Class.forName(var2, true, var1.getClassLoader()).getDeclaredConstructor().newInstance()) as MainDispatcherFactory;
      } catch (ClassNotFoundException var3) {
         var4 = null;
      }

      return var4;
   }

   private fun <S> getProviderInstance(name: String, loader: ClassLoader, service: Class<S>): S {
      var var5: Class = Class.forName(var1, false, var2);
      if (var3.isAssignableFrom(var5)) {
         return (S)var3.cast(var5.getDeclaredConstructor().newInstance());
      } else {
         var var4: StringBuilder = new StringBuilder();
         var4.append("Expected service of class ");
         var4.append(var3);
         var4.append(", but found ");
         var4.append(var5);
         throw new IllegalArgumentException(var4.toString().toString());
      }
   }

   private fun <S> load(service: Class<S>, loader: ClassLoader): List<S> {
      try {
         ;
      } catch (java.lang.Throwable var4) {
         return CollectionsKt.toList(ServiceLoader.load(var1, var2));
      }

      var var3: Any;
      return (java.util.List<S>)var3;
   }

   private fun parse(url: URL): List<String> {
      var var2: java.lang.String = var1.toString();
      label71:
      if (StringsKt.startsWith$default(var2, "jar", false, 2, null)) {
         var var117: java.lang.String = StringsKt.substringBefore$default(
            StringsKt.substringAfter$default(var2, "jar:file:", null, 2, null), '!', null, 2, null
         );
         var2 = StringsKt.substringAfter$default(var2, "!/", null, 2, null);
         var var118: JarFile = new JarFile(var117, false);

         var var127: java.util.List;
         label75: {
            var var10000: java.lang.Throwable;
            label76: {
               try {
                  var123 = new BufferedReader(new InputStreamReader(var118.getInputStream(new ZipEntry(var2)), "UTF-8"));
               } catch (java.lang.Throwable var15) {
                  var10000 = var15;
                  break label76;
               }

               try {
                  var127 = INSTANCE.parseFile(var123 as BufferedReader);
               } catch (java.lang.Throwable var14) {
                  var var125: java.lang.Throwable = var14;

                  try {
                     throw var125;
                  } catch (java.lang.Throwable var12) {
                     try {
                        CloseableKt.closeFinally(var123, var125);
                     } catch (java.lang.Throwable var11) {
                        var10000 = var11;
                        break label76;
                     }
                  }
               }

               label61:
               try {
                  CloseableKt.closeFinally(var123, null);
                  break label75;
               } catch (java.lang.Throwable var13) {
                  var10000 = var13;
                  break label61;
               }
            }

            var var124: java.lang.Throwable = var10000;

            try {
               throw var124;
            } catch (java.lang.Throwable var8) {
               try {
                  var118.close();
               } catch (java.lang.Throwable var7) {
                  ExceptionsKt.addSuppressed(var10000, var7);
                  throw var10000;
               }
            }
         }

         label49:
         try {
            var118.close();
            return var127;
         } catch (java.lang.Throwable var9) {
            ;
         }
      } else {
         label456: {
            var var116: Closeable = new BufferedReader(new InputStreamReader(var1.openStream()));

            try {
               var121 = INSTANCE.parseFile(var116 as BufferedReader);
            } catch (java.lang.Throwable var10) {
               var var119: java.lang.Throwable = var10;

               try {
                  throw var119;
               } catch (java.lang.Throwable var6) {
                  CloseableKt.closeFinally(var116, var10);
               }
            }

            CloseableKt.closeFinally(var116, null);
            return var121;
         }
      }
   }

   private fun parseFile(r: BufferedReader): List<String> {
      var var6: java.util.Set = new LinkedHashSet();

      while (true) {
         var var7: java.lang.String = var1.readLine();
         if (var7 == null) {
            return CollectionsKt.toList(var6);
         }

         var7 = StringsKt.trim(StringsKt.substringBefore$default(var7, "#", null, 2, null)).toString();
         var var8: java.lang.CharSequence = var7;
         var var3: Int = 0;

         while (true) {
            if (var3 >= var8.length()) {
               var10 = true;
               break;
            }

            var var2: Char = var8.charAt(var3);
            var var4: Boolean;
            if (var2 != '.' && !Character.isJavaIdentifierPart(var2)) {
               var4 = false;
            } else {
               var4 = true;
            }

            if (!var4) {
               var10 = false;
               break;
            }

            var3++;
         }

         if (!var10) {
            var var9: StringBuilder = new StringBuilder();
            var9.append("Illegal service provider class name: ");
            var9.append(var7);
            throw new IllegalArgumentException(var9.toString().toString());
         }

         var var11: Boolean = false;
         if (var8.length() > 0) {
            var11 = true;
         }

         if (var11) {
            var6.add(var7);
         }
      }
   }

   private inline fun <R> JarFile.use(block: (JarFile) -> R): R {
      label30: {
         try {
            var25 = var2.invoke(var1);
         } catch (java.lang.Throwable var7) {
            var var24: java.lang.Throwable = var7;

            try {
               throw var24;
            } catch (java.lang.Throwable var5) {
               InlineMarker.finallyStart(1);

               try {
                  var1.close();
               } catch (java.lang.Throwable var4) {
                  ExceptionsKt.addSuppressed(var7, var4);
                  throw var7;
               }

               InlineMarker.finallyEnd(1);
            }
         }

         InlineMarker.finallyStart(1);

         try {
            var1.close();
         } catch (java.lang.Throwable var6) {
            ;
         }

         InlineMarker.finallyEnd(1);
         return (R)var25;
      }
   }

   internal fun loadMainDispatcherFactory(): List<MainDispatcherFactory> {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.createStatement(DomHelper.java:27)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:157)
      //
      // Bytecode:
      // 00: ldc kotlinx/coroutines/internal/MainDispatcherFactory
      // 02: astore 3
      // 03: invokestatic kotlinx/coroutines/internal/FastServiceLoaderKt.getANDROID_DETECTED ()Z
      // 06: ifne 13
      // 09: aload 0
      // 0a: aload 3
      // 0b: aload 3
      // 0c: invokevirtual java/lang/Class.getClassLoader ()Ljava/lang/ClassLoader;
      // 0f: invokespecial kotlinx/coroutines/internal/FastServiceLoader.load (Ljava/lang/Class;Ljava/lang/ClassLoader;)Ljava/util/List;
      // 12: areturn
      // 13: new java/util/ArrayList
      // 16: astore 4
      // 18: aload 4
      // 1a: bipush 2
      // 1b: invokespecial java/util/ArrayList.<init> (I)V
      // 1e: aconst_null
      // 1f: astore 2
      // 20: aload 3
      // 21: ldc_w "kotlinx.coroutines.android.AndroidDispatcherFactory"
      // 24: bipush 1
      // 25: aload 3
      // 26: invokevirtual java/lang/Class.getClassLoader ()Ljava/lang/ClassLoader;
      // 29: invokestatic java/lang/Class.forName (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
      // 2c: bipush 0
      // 2d: anewarray 67
      // 30: invokevirtual java/lang/Class.getDeclaredConstructor ([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;
      // 33: bipush 0
      // 34: anewarray 4
      // 37: invokevirtual java/lang/reflect/Constructor.newInstance ([Ljava/lang/Object;)Ljava/lang/Object;
      // 3a: invokevirtual java/lang/Class.cast (Ljava/lang/Object;)Ljava/lang/Object;
      // 3d: checkcast kotlinx/coroutines/internal/MainDispatcherFactory
      // 40: astore 1
      // 41: goto 47
      // 44: astore 1
      // 45: aconst_null
      // 46: astore 1
      // 47: aload 1
      // 48: ifnull 52
      // 4b: aload 4
      // 4d: aload 1
      // 4e: invokevirtual java/util/ArrayList.add (Ljava/lang/Object;)Z
      // 51: pop
      // 52: aload 3
      // 53: ldc_w "kotlinx.coroutines.test.internal.TestMainDispatcherFactory"
      // 56: bipush 1
      // 57: aload 3
      // 58: invokevirtual java/lang/Class.getClassLoader ()Ljava/lang/ClassLoader;
      // 5b: invokestatic java/lang/Class.forName (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
      // 5e: bipush 0
      // 5f: anewarray 67
      // 62: invokevirtual java/lang/Class.getDeclaredConstructor ([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;
      // 65: bipush 0
      // 66: anewarray 4
      // 69: invokevirtual java/lang/reflect/Constructor.newInstance ([Ljava/lang/Object;)Ljava/lang/Object;
      // 6c: invokevirtual java/lang/Class.cast (Ljava/lang/Object;)Ljava/lang/Object;
      // 6f: checkcast kotlinx/coroutines/internal/MainDispatcherFactory
      // 72: astore 1
      // 73: goto 79
      // 76: astore 1
      // 77: aload 2
      // 78: astore 1
      // 79: aload 1
      // 7a: ifnull 84
      // 7d: aload 4
      // 7f: aload 1
      // 80: invokevirtual java/util/ArrayList.add (Ljava/lang/Object;)Z
      // 83: pop
      // 84: aload 4
      // 86: checkcast java/util/List
      // 89: astore 1
      // 8a: goto 98
      // 8d: astore 1
      // 8e: aload 0
      // 8f: aload 3
      // 90: aload 3
      // 91: invokevirtual java/lang/Class.getClassLoader ()Ljava/lang/ClassLoader;
      // 94: invokespecial kotlinx/coroutines/internal/FastServiceLoader.load (Ljava/lang/Class;Ljava/lang/ClassLoader;)Ljava/util/List;
      // 97: astore 1
      // 98: aload 1
      // 99: areturn
   }

   internal fun <S> loadProviders(service: Class<S>, loader: ClassLoader): List<S> {
      var var3: StringBuilder = new StringBuilder();
      var3.append("META-INF/services/");
      var3.append(var1.getName());
      var var6: ArrayList = Collections.list(var2.getResources(var3.toString()));
      var var4: java.lang.Iterable = var6;
      var var7: java.util.Collection = new ArrayList();

      for (URL var5 : var4) {
         CollectionsKt.addAll(var7, INSTANCE.parse(var5));
      }

      var var8: java.util.Set = CollectionsKt.toSet(var7 as java.util.List);
      if (!(var8.isEmpty() xor true)) {
         throw new IllegalArgumentException("No providers were loaded with FastServiceLoader".toString());
      } else {
         var4 = var8;
         var var9: java.util.Collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(var8, 10));

         for (java.lang.String var12 : var4) {
            var9.add(INSTANCE.getProviderInstance(var12, var2, var1));
         }

         return var9 as java.util.List<S>;
      }
   }
}
