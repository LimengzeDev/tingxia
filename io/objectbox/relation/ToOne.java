package io.objectbox.relation;

import io.objectbox.Box;
import io.objectbox.BoxStore;
import io.objectbox.Cursor;
import io.objectbox.exception.DbDetachedException;
import io.objectbox.internal.ReflectionCache;
import java.io.PrintStream;
import java.io.Serializable;
import java.lang.reflect.Field;
import javax.annotation.Nullable;

public class ToOne<TARGET> implements Serializable {
   private static final long serialVersionUID = 5092547044335989281L;
   private transient BoxStore boxStore;
   private boolean checkIdOfTargetForPut;
   private boolean debugRelations;
   private final Object entity;
   private transient Box<Object> entityBox;
   private final RelationInfo<Object, TARGET> relationInfo;
   private volatile long resolvedTargetId;
   private TARGET target;
   private transient volatile Box<TARGET> targetBox;
   private long targetId;
   private transient Field targetIdField;
   private final boolean virtualProperty;

   public ToOne(Object var1, RelationInfo<?, TARGET> var2) {
      if (var1 != null) {
         if (var2 != null) {
            this.entity = var1;
            this.relationInfo = var2;
            this.virtualProperty = var2.targetIdProperty.isVirtual;
         } else {
            throw new IllegalArgumentException("No relation info given (null)");
         }
      } else {
         throw new IllegalArgumentException("No source entity given (null)");
      }
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void clearResolved() {
      synchronized (this){} // $VF: monitorenter 

      try {
         this.resolvedTargetId = 0L;
         this.target = null;
      } finally {
         // $VF: monitorexit
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   private void ensureBoxes(@Nullable TARGET var1) {
      if (this.targetBox == null) {
         Field var2 = ReflectionCache.getInstance().getField(this.entity.getClass(), "__boxStore");

         IllegalAccessException var10000;
         label55: {
            try {
               var10 = (BoxStore)var2.get(this.entity);
               this.boxStore = var10;
            } catch (IllegalAccessException var7) {
               var10000 = var7;
               boolean var10001 = false;
               break label55;
            }

            label62: {
               if (var10 == null) {
                  if (var1 != null) {
                     try {
                        this.boxStore = (BoxStore)ReflectionCache.getInstance().getField(var1.getClass(), "__boxStore").get(var1);
                     } catch (IllegalAccessException var5) {
                        var10000 = var5;
                        boolean var11 = false;
                        break label55;
                     }
                  }

                  try {
                     if (this.boxStore == null) {
                        break label62;
                     }
                  } catch (IllegalAccessException var6) {
                     var10000 = var6;
                     boolean var12 = false;
                     break label55;
                  }
               }

               try {
                  this.debugRelations = this.boxStore.isDebugRelations();
               } catch (IllegalAccessException var4) {
                  var10000 = var4;
                  boolean var13 = false;
                  break label55;
               }

               this.entityBox = this.boxStore.boxFor(this.relationInfo.sourceInfo.getEntityClass());
               this.targetBox = this.boxStore.boxFor(this.relationInfo.targetInfo.getEntityClass());
               return;
            }

            try {
               var1 = new DbDetachedException("Cannot resolve relation for detached entities, call box.attach(entity) beforehand.");
               throw var1;
            } catch (IllegalAccessException var3) {
               var10000 = var3;
               boolean var14 = false;
            }
         }

         IllegalAccessException var8 = var10000;
         throw new RuntimeException(var8);
      }
   }

   private Field getTargetIdField() {
      if (this.targetIdField == null) {
         this.targetIdField = ReflectionCache.getInstance().getField(this.entity.getClass(), this.relationInfo.targetIdProperty.name);
      }

      return this.targetIdField;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void setResolvedTarget(@Nullable TARGET var1, long var2) {
      synchronized (this){} // $VF: monitorenter 

      label97: {
         Throwable var10000;
         label96: {
            label101: {
               StringBuilder var5;
               PrintStream var6;
               try {
                  if (!this.debugRelations) {
                     break label101;
                  }

                  var6 = System.out;
                  var5 = new StringBuilder();
                  var5.append("Setting resolved ToOne target to ");
               } catch (Throwable var18) {
                  var10000 = var18;
                  boolean var10001 = false;
                  break label96;
               }

               String var4;
               if (var1 == null) {
                  var4 = "null";
               } else {
                  var4 = "non-null";
               }

               try {
                  var5.append(var4);
                  var5.append(" for ID ");
                  var5.append(var2);
                  var6.println(var5.toString());
               } catch (Throwable var17) {
                  var10000 = var17;
                  boolean var20 = false;
                  break label96;
               }
            }

            label87:
            try {
               this.resolvedTargetId = var2;
               this.target = (TARGET)var1;
               break label97;
            } catch (Throwable var16) {
               var10000 = var16;
               boolean var21 = false;
               break label87;
            }
         }

         var1 = var10000;
         // $VF: monitorexit
         throw var1;
      }

      // $VF: monitorexit
   }

   @Override
   public boolean equals(Object var1) {
      boolean var2 = var1 instanceof ToOne;
      boolean var3 = false;
      if (!var2) {
         return false;
      } else {
         var1 = var1;
         var2 = var3;
         if (this.relationInfo == var1.relationInfo) {
            var2 = var3;
            if (this.getTargetId() == var1.getTargetId()) {
               var2 = true;
            }
         }

         return var2;
      }
   }

   public TARGET getCachedTarget() {
      return this.target;
   }

   Object getEntity() {
      return this.entity;
   }

   public TARGET getTarget() {
      return this.getTarget(this.getTargetId());
   }

   public TARGET getTarget(long param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: aload 0
      // 01: monitorenter
      // 02: aload 0
      // 03: getfield io/objectbox/relation/ToOne.resolvedTargetId J
      // 06: lload 1
      // 07: lcmp
      // 08: ifne 14
      // 0b: aload 0
      // 0c: getfield io/objectbox/relation/ToOne.target Ljava/lang/Object;
      // 0f: astore 3
      // 10: aload 0
      // 11: monitorexit
      // 12: aload 3
      // 13: areturn
      // 14: aload 0
      // 15: monitorexit
      // 16: aload 0
      // 17: aconst_null
      // 18: invokespecial io/objectbox/relation/ToOne.ensureBoxes (Ljava/lang/Object;)V
      // 1b: aload 0
      // 1c: getfield io/objectbox/relation/ToOne.targetBox Lio/objectbox/Box;
      // 1f: lload 1
      // 20: invokevirtual io/objectbox/Box.get (J)Ljava/lang/Object;
      // 23: astore 3
      // 24: aload 0
      // 25: aload 3
      // 26: lload 1
      // 27: invokespecial io/objectbox/relation/ToOne.setResolvedTarget (Ljava/lang/Object;J)V
      // 2a: aload 3
      // 2b: areturn
      // 2c: astore 3
      // 2d: aload 0
      // 2e: monitorexit
      // 2f: aload 3
      // 30: athrow
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public long getTargetId() {
      if (this.virtualProperty) {
         return this.targetId;
      } else {
         Field var3 = this.getTargetIdField();

         label33: {
            Long var4;
            try {
               var4 = (Long)var3.get(this.entity);
            } catch (IllegalAccessException var6) {
               boolean var10001 = false;
               break label33;
            }

            if (var4 == null) {
               return 0L;
            }

            try {
               return var4;
            } catch (IllegalAccessException var5) {
               boolean var8 = false;
            }
         }

         StringBuilder var7 = new StringBuilder();
         var7.append("Could not access field ");
         var7.append(var3);
         throw new RuntimeException(var7.toString());
      }
   }

   @Override
   public int hashCode() {
      long var1 = this.getTargetId();
      return (int)(var1 ^ var1 >>> 32);
   }

   public void internalPutTarget(Cursor<TARGET> var1) {
      this.checkIdOfTargetForPut = false;
      long var2 = var1.put(this.target);
      this.setTargetId(var2);
      this.setResolvedTarget(this.target, var2);
   }

   public boolean internalRequiresPutTarget() {
      boolean var1;
      if (this.checkIdOfTargetForPut && this.target != null && this.getTargetId() == 0L) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean isNull() {
      boolean var1;
      if (this.getTargetId() == 0L && this.target == null) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean isResolved() {
      boolean var1;
      if (this.resolvedTargetId == this.getTargetId()) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean isResolvedAndNotNull() {
      boolean var1;
      if (this.resolvedTargetId != 0L && this.resolvedTargetId == this.getTargetId()) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public void setAndPutTarget(@Nullable TARGET var1) {
      this.ensureBoxes((TARGET)var1);
      if (var1 != null) {
         long var2 = this.targetBox.getId((TARGET)var1);
         if (var2 == 0L) {
            this.setAndPutTargetAlways((TARGET)var1);
         } else {
            this.setTargetId(var2);
            this.setResolvedTarget((TARGET)var1, var2);
            this.entityBox.put(this.entity);
         }
      } else {
         this.setTargetId(0L);
         this.clearResolved();
         this.entityBox.put(this.entity);
      }
   }

   public void setAndPutTargetAlways(@Nullable TARGET var1) {
      this.ensureBoxes((TARGET)var1);
      if (var1 != null) {
         this.boxStore.runInTx(new ToOne$$ExternalSyntheticLambda0(this, var1));
      } else {
         this.setTargetId(0L);
         this.clearResolved();
         this.entityBox.put(this.entity);
      }
   }

   void setAndUpdateTargetId(long var1) {
      this.setTargetId(var1);
      this.ensureBoxes(null);
      throw new UnsupportedOperationException("Not implemented yet");
   }

   public void setTarget(@Nullable TARGET var1) {
      if (var1 != null) {
         long var2 = this.relationInfo.targetInfo.getIdGetter().getId(var1);
         boolean var4;
         if (var2 == 0L) {
            var4 = true;
         } else {
            var4 = false;
         }

         this.checkIdOfTargetForPut = var4;
         this.setTargetId(var2);
         this.setResolvedTarget((TARGET)var1, var2);
      } else {
         this.setTargetId(0L);
         this.clearResolved();
      }
   }

   public void setTargetId(long var1) {
      if (this.virtualProperty) {
         this.targetId = var1;
      } else {
         try {
            this.getTargetIdField().set(this.entity, var1);
         } catch (IllegalAccessException var4) {
            throw new RuntimeException("Could not update to-one ID in entity", var4);
         }
      }

      if (var1 != 0L) {
         this.checkIdOfTargetForPut = false;
      }
   }
}
