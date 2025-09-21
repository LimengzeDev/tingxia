package androidx.collection;

import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Map.Entry;

public class LruCache<K, V> {
   private int createCount;
   private int evictionCount;
   private int hitCount;
   private final LinkedHashMap<K, V> map;
   private int maxSize;
   private int missCount;
   private int putCount;
   private int size;

   public LruCache(int var1) {
      if (var1 > 0) {
         this.maxSize = var1;
         this.map = new LinkedHashMap<>(0, 0.75F, true);
      } else {
         throw new IllegalArgumentException("maxSize <= 0");
      }
   }

   private int safeSizeOf(K var1, V var2) {
      int var3 = this.sizeOf((K)var1, (V)var2);
      if (var3 >= 0) {
         return var3;
      } else {
         StringBuilder var4 = new StringBuilder();
         var4.append("Negative size: ");
         var4.append(var1);
         var4.append("=");
         var4.append(var2);
         throw new IllegalStateException(var4.toString());
      }
   }

   protected V create(K var1) {
      return null;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public final int createCount() {
      synchronized (this){} // $VF: monitorenter 

      int var1;
      try {
         var1 = this.createCount;
      } finally {
         // $VF: monitorexit
      }

      return var1;
   }

   protected void entryRemoved(boolean var1, K var2, V var3, V var4) {
   }

   public final void evictAll() {
      this.trimToSize(-1);
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public final int evictionCount() {
      synchronized (this){} // $VF: monitorenter 

      int var1;
      try {
         var1 = this.evictionCount;
      } finally {
         // $VF: monitorexit
      }

      return var1;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public final V get(K var1) {
      Objects.requireNonNull(var1, "key == null");
      synchronized (this){} // $VF: monitorenter 

      Throwable var10000;
      label517: {
         Object var2;
         try {
            var2 = this.map.get(var1);
         } catch (Throwable var93) {
            var10000 = var93;
            boolean var10001 = false;
            break label517;
         }

         if (var2 != null) {
            label510:
            try {
               this.hitCount++;
               // $VF: monitorexit
               return (V)var2;
            } catch (Throwable var91) {
               var10000 = var91;
               boolean var98 = false;
               break label510;
            }
         } else {
            label521: {
               try {
                  this.missCount++;
                  // $VF: monitorexit
               } catch (Throwable var92) {
                  var10000 = var92;
                  boolean var99 = false;
                  break label521;
               }

               var2 = this.create((K)var1);
               if (var2 == null) {
                  return null;
               }

               synchronized (this){} // $VF: monitorenter 

               Object var3;
               label522: {
                  label523: {
                     try {
                        this.createCount++;
                        var3 = this.map.put((K)var1, (V)var2);
                     } catch (Throwable var90) {
                        var10000 = var90;
                        boolean var101 = false;
                        break label523;
                     }

                     if (var3 != null) {
                        try {
                           this.map.put((K)var1, (V)var3);
                        } catch (Throwable var89) {
                           var10000 = var89;
                           boolean var102 = false;
                           break label523;
                        }
                     } else {
                        try {
                           this.size = this.size + this.safeSizeOf((K)var1, (V)var2);
                        } catch (Throwable var88) {
                           var10000 = var88;
                           boolean var103 = false;
                           break label523;
                        }
                     }

                     label493:
                     try {
                        // $VF: monitorexit
                        break label522;
                     } catch (Throwable var87) {
                        var10000 = var87;
                        boolean var104 = false;
                        break label493;
                     }
                  }

                  while (true) {
                     var1 = var10000;

                     try {
                        // $VF: monitorexit
                        throw var1;
                     } catch (Throwable var86) {
                        var10000 = var86;
                        boolean var105 = false;
                        continue;
                     }
                  }
               }

               if (var3 != null) {
                  this.entryRemoved(false, (K)var1, (V)var2, (V)var3);
                  return (V)var3;
               }

               this.trimToSize(this.maxSize);
               return (V)var2;
            }
         }
      }

      while (true) {
         var1 = var10000;

         try {
            // $VF: monitorexit
            throw var1;
         } catch (Throwable var85) {
            var10000 = var85;
            boolean var100 = false;
            continue;
         }
      }
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public final int hitCount() {
      synchronized (this){} // $VF: monitorenter 

      int var1;
      try {
         var1 = this.hitCount;
      } finally {
         // $VF: monitorexit
      }

      return var1;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public final int maxSize() {
      synchronized (this){} // $VF: monitorenter 

      int var1;
      try {
         var1 = this.maxSize;
      } finally {
         // $VF: monitorexit
      }

      return var1;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public final int missCount() {
      synchronized (this){} // $VF: monitorenter 

      int var1;
      try {
         var1 = this.missCount;
      } finally {
         // $VF: monitorexit
      }

      return var1;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public final V put(K var1, V var2) {
      if (var1 != null && var2 != null) {
         synchronized (this){} // $VF: monitorenter 

         Object var3;
         label167: {
            Throwable var10000;
            label168: {
               try {
                  this.putCount++;
                  this.size = this.size + this.safeSizeOf((K)var1, (V)var2);
                  var3 = this.map.put((K)var1, (V)var2);
               } catch (Throwable var23) {
                  var10000 = var23;
                  boolean var10001 = false;
                  break label168;
               }

               if (var3 != null) {
                  try {
                     this.size = this.size - this.safeSizeOf((K)var1, (V)var3);
                  } catch (Throwable var22) {
                     var10000 = var22;
                     boolean var25 = false;
                     break label168;
                  }
               }

               label152:
               try {
                  // $VF: monitorexit
                  break label167;
               } catch (Throwable var21) {
                  var10000 = var21;
                  boolean var26 = false;
                  break label152;
               }
            }

            while (true) {
               var1 = var10000;

               try {
                  // $VF: monitorexit
                  throw var1;
               } catch (Throwable var20) {
                  var10000 = var20;
                  boolean var27 = false;
                  continue;
               }
            }
         }

         if (var3 != null) {
            this.entryRemoved(false, (K)var1, (V)var3, (V)var2);
         }

         this.trimToSize(this.maxSize);
         return (V)var3;
      } else {
         throw new NullPointerException("key == null || value == null");
      }
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public final int putCount() {
      synchronized (this){} // $VF: monitorenter 

      int var1;
      try {
         var1 = this.putCount;
      } finally {
         // $VF: monitorexit
      }

      return var1;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public final V remove(K var1) {
      Objects.requireNonNull(var1, "key == null");
      synchronized (this){} // $VF: monitorenter 

      Object var2;
      label149: {
         Throwable var10000;
         label150: {
            try {
               var2 = this.map.remove(var1);
            } catch (Throwable var22) {
               var10000 = var22;
               boolean var10001 = false;
               break label150;
            }

            if (var2 != null) {
               try {
                  this.size = this.size - this.safeSizeOf((K)var1, (V)var2);
               } catch (Throwable var21) {
                  var10000 = var21;
                  boolean var24 = false;
                  break label150;
               }
            }

            label137:
            try {
               // $VF: monitorexit
               break label149;
            } catch (Throwable var20) {
               var10000 = var20;
               boolean var25 = false;
               break label137;
            }
         }

         while (true) {
            var1 = var10000;

            try {
               // $VF: monitorexit
               throw var1;
            } catch (Throwable var19) {
               var10000 = var19;
               boolean var26 = false;
               continue;
            }
         }
      }

      if (var2 != null) {
         this.entryRemoved(false, (K)var1, (V)var2, null);
      }

      return (V)var2;
   }

   public void resize(int param1) {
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
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.processStatement(ExprProcessor.java:112)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.getFinallyInformation(FinallyProcessor.java:136)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.iterateGraph(FinallyProcessor.java:85)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:178)
      //
      // Bytecode:
      // 00: iload 1
      // 01: ifle 18
      // 04: aload 0
      // 05: monitorenter
      // 06: aload 0
      // 07: iload 1
      // 08: putfield androidx/collection/LruCache.maxSize I
      // 0b: aload 0
      // 0c: monitorexit
      // 0d: aload 0
      // 0e: iload 1
      // 0f: invokevirtual androidx/collection/LruCache.trimToSize (I)V
      // 12: return
      // 13: astore 2
      // 14: aload 0
      // 15: monitorexit
      // 16: aload 2
      // 17: athrow
      // 18: new java/lang/IllegalArgumentException
      // 1b: dup
      // 1c: ldc "maxSize <= 0"
      // 1e: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 21: athrow
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public final int size() {
      synchronized (this){} // $VF: monitorenter 

      int var1;
      try {
         var1 = this.size;
      } finally {
         // $VF: monitorexit
      }

      return var1;
   }

   protected int sizeOf(K var1, V var2) {
      return 1;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public final Map<K, V> snapshot() {
      synchronized (this){} // $VF: monitorenter 

      LinkedHashMap var1;
      try {
         var1 = new LinkedHashMap<>(this.map);
      } finally {
         // $VF: monitorexit
      }

      return var1;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public final String toString() {
      synchronized (this){} // $VF: monitorenter 

      String var17;
      label88: {
         Throwable var10000;
         label92: {
            int var1;
            int var2;
            try {
               var1 = this.hitCount;
               var2 = this.missCount + var1;
            } catch (Throwable var15) {
               var10000 = var15;
               boolean var10001 = false;
               break label92;
            }

            if (var2 != 0) {
               try {
                  var1 = var1 * 100 / var2;
               } catch (Throwable var14) {
                  var10000 = var14;
                  boolean var18 = false;
                  break label92;
               }
            } else {
               var1 = 0;
            }

            label79:
            try {
               var17 = String.format(Locale.US, "LruCache[maxSize=%d,hits=%d,misses=%d,hitRate=%d%%]", this.maxSize, this.hitCount, this.missCount, var1);
               break label88;
            } catch (Throwable var13) {
               var10000 = var13;
               boolean var19 = false;
               break label79;
            }
         }

         Throwable var3 = var10000;
         // $VF: monitorexit
         throw var3;
      }

      // $VF: monitorexit
      return var17;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void trimToSize(int var1) {
      while (true) {
         synchronized (this){} // $VF: monitorenter 

         Throwable var10000;
         label328: {
            label322: {
               try {
                  if (this.size >= 0 && (!this.map.isEmpty() || this.size == 0)) {
                     break label322;
                  }
               } catch (Throwable var45) {
                  var10000 = var45;
                  boolean var10001 = false;
                  break label328;
               }

               try {
                  StringBuilder var2 = new StringBuilder();
                  var2.append(this.getClass().getName());
                  var2.append(".sizeOf() is reporting inconsistent results!");
                  IllegalStateException var3 = new IllegalStateException(var2.toString());
                  throw var3;
               } catch (Throwable var44) {
                  var10000 = var44;
                  boolean var50 = false;
                  break label328;
               }
            }

            label330: {
               try {
                  if (this.size > var1 && !this.map.isEmpty()) {
                     break label330;
                  }
               } catch (Throwable var43) {
                  var10000 = var43;
                  boolean var51 = false;
                  break label328;
               }

               try {
                  // $VF: monitorexit
                  return;
               } catch (Throwable var42) {
                  var10000 = var42;
                  boolean var52 = false;
                  break label328;
               }
            }

            Object var47;
            Object var49;
            try {
               Entry var48 = this.map.entrySet().iterator().next();
               var47 = var48.getKey();
               var49 = var48.getValue();
               this.map.remove(var47);
               this.size = this.size - this.safeSizeOf((K)var47, (V)var49);
               this.evictionCount++;
               // $VF: monitorexit
            } catch (Throwable var41) {
               var10000 = var41;
               boolean var53 = false;
               break label328;
            }

            this.entryRemoved(true, (K)var47, (V)var49, null);
            continue;
         }

         while (true) {
            Throwable var46 = var10000;

            try {
               // $VF: monitorexit
               throw var46;
            } catch (Throwable var40) {
               var10000 = var40;
               boolean var54 = false;
               continue;
            }
         }
      }
   }
}
