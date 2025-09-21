package com.google.android.exoplayer2.util;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

public final class CopyOnWriteMultiset<E> implements Iterable<E> {
   private final Map<E, Integer> elementCounts;
   private Set<E> elementSet;
   private List<E> elements;
   private final Object lock = new Object();

   public CopyOnWriteMultiset() {
      this.elementCounts = new HashMap<>();
      this.elementSet = Collections.emptySet();
      this.elements = Collections.emptyList();
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void add(E var1) {
      Object var3 = this.lock;
      synchronized (var3){} // $VF: monitorenter 

      Throwable var10000;
      label228: {
         Integer var49;
         try {
            ArrayList var4 = new ArrayList<>(this.elements);
            var4.add(var1);
            this.elements = Collections.unmodifiableList(var4);
            var49 = this.elementCounts.get(var1);
         } catch (Throwable var47) {
            var10000 = var47;
            boolean var10001 = false;
            break label228;
         }

         if (var49 == null) {
            try {
               HashSet var5 = new HashSet<>(this.elementSet);
               var5.add(var1);
               this.elementSet = Collections.unmodifiableSet(var5);
            } catch (Throwable var46) {
               var10000 = var46;
               boolean var51 = false;
               break label228;
            }
         }

         Map var50;
         try {
            var50 = this.elementCounts;
         } catch (Throwable var45) {
            var10000 = var45;
            boolean var52 = false;
            break label228;
         }

         int var2 = 1;
         if (var49 != null) {
            try {
               var2 = 1 + var49;
            } catch (Throwable var44) {
               var10000 = var44;
               boolean var53 = false;
               break label228;
            }
         }

         label210:
         try {
            var50.put(var1, var2);
            // $VF: monitorexit
            return;
         } catch (Throwable var43) {
            var10000 = var43;
            boolean var54 = false;
            break label210;
         }
      }

      while (true) {
         var1 = var10000;

         try {
            // $VF: monitorexit
            throw var1;
         } catch (Throwable var42) {
            var10000 = var42;
            boolean var55 = false;
            continue;
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public int count(E var1) {
      Object var3 = this.lock;
      synchronized (var3){} // $VF: monitorenter 

      Throwable var10000;
      label114: {
         int var2;
         label108: {
            try {
               if (this.elementCounts.containsKey(var1)) {
                  var2 = this.elementCounts.get(var1);
                  break label108;
               }
            } catch (Throwable var15) {
               var10000 = var15;
               boolean var10001 = false;
               break label114;
            }

            var2 = 0;
         }

         label100:
         try {
            // $VF: monitorexit
            return var2;
         } catch (Throwable var14) {
            var10000 = var14;
            boolean var17 = false;
            break label100;
         }
      }

      while (true) {
         var1 = var10000;

         try {
            // $VF: monitorexit
            throw var1;
         } catch (Throwable var13) {
            var10000 = var13;
            boolean var18 = false;
            continue;
         }
      }
   }

   public Set<E> elementSet() {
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
      // 01: getfield com/google/android/exoplayer2/util/CopyOnWriteMultiset.lock Ljava/lang/Object;
      // 04: astore 1
      // 05: aload 1
      // 06: monitorenter
      // 07: aload 0
      // 08: getfield com/google/android/exoplayer2/util/CopyOnWriteMultiset.elementSet Ljava/util/Set;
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

   @Override
   public Iterator<E> iterator() {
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
      // 01: getfield com/google/android/exoplayer2/util/CopyOnWriteMultiset.lock Ljava/lang/Object;
      // 04: astore 1
      // 05: aload 1
      // 06: monitorenter
      // 07: aload 0
      // 08: getfield com/google/android/exoplayer2/util/CopyOnWriteMultiset.elements Ljava/util/List;
      // 0b: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 10: astore 2
      // 11: aload 1
      // 12: monitorexit
      // 13: aload 2
      // 14: areturn
      // 15: astore 2
      // 16: aload 1
      // 17: monitorexit
      // 18: aload 2
      // 19: athrow
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void remove(E var1) {
      Object var2 = this.lock;
      synchronized (var2){} // $VF: monitorenter 

      Throwable var10000;
      label241: {
         Integer var3;
         try {
            var3 = this.elementCounts.get(var1);
         } catch (Throwable var46) {
            var10000 = var46;
            boolean var10001 = false;
            break label241;
         }

         if (var3 == null) {
            label224:
            try {
               // $VF: monitorexit
               return;
            } catch (Throwable var42) {
               var10000 = var42;
               boolean var49 = false;
               break label224;
            }
         } else {
            label245: {
               label235: {
                  try {
                     ArrayList var4 = new ArrayList<>(this.elements);
                     var4.remove(var1);
                     this.elements = Collections.unmodifiableList(var4);
                     if (var3 == 1) {
                        this.elementCounts.remove(var1);
                        HashSet var48 = new HashSet<>(this.elementSet);
                        var48.remove(var1);
                        this.elementSet = Collections.unmodifiableSet(var48);
                        break label235;
                     }
                  } catch (Throwable var45) {
                     var10000 = var45;
                     boolean var50 = false;
                     break label245;
                  }

                  try {
                     this.elementCounts.put((E)var1, var3 - 1);
                  } catch (Throwable var44) {
                     var10000 = var44;
                     boolean var51 = false;
                     break label245;
                  }
               }

               label226:
               try {
                  // $VF: monitorexit
                  return;
               } catch (Throwable var43) {
                  var10000 = var43;
                  boolean var52 = false;
                  break label226;
               }
            }
         }
      }

      while (true) {
         var1 = var10000;

         try {
            // $VF: monitorexit
            throw var1;
         } catch (Throwable var41) {
            var10000 = var41;
            boolean var53 = false;
            continue;
         }
      }
   }
}
