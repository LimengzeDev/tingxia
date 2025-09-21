package io.objectbox.relation;

import io.objectbox.Box;
import io.objectbox.BoxStore;
import io.objectbox.Cursor;
import io.objectbox.exception.DbDetachedException;
import io.objectbox.internal.IdGetter;
import io.objectbox.internal.ReflectionCache;
import io.objectbox.internal.ToManyGetter;
import io.objectbox.internal.ToOneGetter;
import io.objectbox.query.QueryFilter;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;

public class ToMany<TARGET> implements List<TARGET>, Serializable {
   private static final Integer ONE = 1;
   private static final long serialVersionUID = 2367317778240689006L;
   private transient BoxStore boxStore;
   private transient Comparator<TARGET> comparator;
   private List<TARGET> entities;
   private volatile Map<TARGET, Boolean> entitiesAdded;
   private Map<TARGET, Boolean> entitiesRemoved;
   List<TARGET> entitiesToPut;
   List<TARGET> entitiesToRemoveFromDb;
   private final Object entity;
   private transient Box<Object> entityBox;
   private Map<TARGET, Integer> entityCounts;
   private volatile ListFactory listFactory;
   private final RelationInfo<Object, TARGET> relationInfo;
   private transient boolean removeFromTargetBox;
   private transient volatile Box<TARGET> targetBox;

   public ToMany(Object var1, RelationInfo<?, TARGET> var2) {
      if (var1 != null) {
         if (var2 != null) {
            this.entity = var1;
            this.relationInfo = var2;
         } else {
            throw new IllegalArgumentException("No relation info given (null)");
         }
      } else {
         throw new IllegalArgumentException("No source entity given (null)");
      }
   }

   private void addStandaloneRelations(Cursor<?> var1, long var2, TARGET[] var4, IdGetter<TARGET> var5) {
      int var7 = var4.length;
      long[] var10 = new long[var7];

      for (int var6 = 0; var6 < var7; var6++) {
         long var8 = var5.getId(var4[var6]);
         if (var8 == 0L) {
            throw new IllegalStateException("Target entity has no ID (should have been put before)");
         }

         var10[var6] = var8;
      }

      var1.modifyRelations(this.relationInfo.relationId, var2, var10, false);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   private void ensureBoxes() {
      if (this.targetBox == null) {
         Field var1 = ReflectionCache.getInstance().getField(this.entity.getClass(), "__boxStore");

         IllegalAccessException var10000;
         label31: {
            try {
               var4 = (BoxStore)var1.get(this.entity);
               this.boxStore = var4;
            } catch (IllegalAccessException var3) {
               var10000 = var3;
               boolean var10001 = false;
               break label31;
            }

            if (var4 != null) {
               this.entityBox = var4.boxFor(this.relationInfo.sourceInfo.getEntityClass());
               this.targetBox = this.boxStore.boxFor(this.relationInfo.targetInfo.getEntityClass());
               return;
            }

            try {
               DbDetachedException var6 = new DbDetachedException("Cannot resolve relation for detached entities, call box.attach(entity) beforehand.");
               throw var6;
            } catch (IllegalAccessException var2) {
               var10000 = var2;
               boolean var7 = false;
            }
         }

         IllegalAccessException var5 = var10000;
         throw new RuntimeException(var5);
      }
   }

   private void ensureEntities() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: aload 0
      // 01: getfield io/objectbox/relation/ToMany.entities Ljava/util/List;
      // 04: ifnonnull e7
      // 07: aload 0
      // 08: getfield io/objectbox/relation/ToMany.relationInfo Lio/objectbox/relation/RelationInfo;
      // 0b: getfield io/objectbox/relation/RelationInfo.sourceInfo Lio/objectbox/EntityInfo;
      // 0e: invokeinterface io/objectbox/EntityInfo.getIdGetter ()Lio/objectbox/internal/IdGetter; 1
      // 13: aload 0
      // 14: getfield io/objectbox/relation/ToMany.entity Ljava/lang/Object;
      // 17: invokeinterface io/objectbox/internal/IdGetter.getId (Ljava/lang/Object;)J 2
      // 1c: lstore 3
      // 1d: lload 3
      // 1e: lconst_0
      // 1f: lcmp
      // 20: ifne 45
      // 23: aload 0
      // 24: monitorenter
      // 25: aload 0
      // 26: getfield io/objectbox/relation/ToMany.entities Ljava/util/List;
      // 29: ifnonnull 39
      // 2c: aload 0
      // 2d: aload 0
      // 2e: invokevirtual io/objectbox/relation/ToMany.getListFactory ()Lio/objectbox/relation/ListFactory;
      // 31: invokeinterface io/objectbox/relation/ListFactory.createList ()Ljava/util/List; 1
      // 36: putfield io/objectbox/relation/ToMany.entities Ljava/util/List;
      // 39: aload 0
      // 3a: monitorexit
      // 3b: goto e7
      // 3e: astore 5
      // 40: aload 0
      // 41: monitorexit
      // 42: aload 5
      // 44: athrow
      // 45: aload 0
      // 46: invokespecial io/objectbox/relation/ToMany.ensureBoxes ()V
      // 49: aload 0
      // 4a: getfield io/objectbox/relation/ToMany.relationInfo Lio/objectbox/relation/RelationInfo;
      // 4d: getfield io/objectbox/relation/RelationInfo.relationId I
      // 50: istore 2
      // 51: iload 2
      // 52: ifeq 72
      // 55: aload 0
      // 56: getfield io/objectbox/relation/ToMany.relationInfo Lio/objectbox/relation/RelationInfo;
      // 59: getfield io/objectbox/relation/RelationInfo.sourceInfo Lio/objectbox/EntityInfo;
      // 5c: invokeinterface io/objectbox/EntityInfo.getEntityId ()I 1
      // 61: istore 1
      // 62: aload 0
      // 63: getfield io/objectbox/relation/ToMany.targetBox Lio/objectbox/Box;
      // 66: iload 1
      // 67: iload 2
      // 68: lload 3
      // 69: bipush 0
      // 6a: invokevirtual io/objectbox/Box.internalGetRelationEntities (IIJZ)Ljava/util/List;
      // 6d: astore 5
      // 6f: goto ba
      // 72: aload 0
      // 73: getfield io/objectbox/relation/ToMany.relationInfo Lio/objectbox/relation/RelationInfo;
      // 76: getfield io/objectbox/relation/RelationInfo.targetIdProperty Lio/objectbox/Property;
      // 79: ifnull 9c
      // 7c: aload 0
      // 7d: getfield io/objectbox/relation/ToMany.targetBox Lio/objectbox/Box;
      // 80: aload 0
      // 81: getfield io/objectbox/relation/ToMany.relationInfo Lio/objectbox/relation/RelationInfo;
      // 84: getfield io/objectbox/relation/RelationInfo.targetInfo Lio/objectbox/EntityInfo;
      // 87: invokeinterface io/objectbox/EntityInfo.getEntityId ()I 1
      // 8c: aload 0
      // 8d: getfield io/objectbox/relation/ToMany.relationInfo Lio/objectbox/relation/RelationInfo;
      // 90: getfield io/objectbox/relation/RelationInfo.targetIdProperty Lio/objectbox/Property;
      // 93: lload 3
      // 94: invokevirtual io/objectbox/Box.internalGetBacklinkEntities (ILio/objectbox/Property;J)Ljava/util/List;
      // 97: astore 5
      // 99: goto ba
      // 9c: aload 0
      // 9d: getfield io/objectbox/relation/ToMany.targetBox Lio/objectbox/Box;
      // a0: aload 0
      // a1: getfield io/objectbox/relation/ToMany.relationInfo Lio/objectbox/relation/RelationInfo;
      // a4: getfield io/objectbox/relation/RelationInfo.targetInfo Lio/objectbox/EntityInfo;
      // a7: invokeinterface io/objectbox/EntityInfo.getEntityId ()I 1
      // ac: aload 0
      // ad: getfield io/objectbox/relation/ToMany.relationInfo Lio/objectbox/relation/RelationInfo;
      // b0: getfield io/objectbox/relation/RelationInfo.targetRelationId I
      // b3: lload 3
      // b4: bipush 1
      // b5: invokevirtual io/objectbox/Box.internalGetRelationEntities (IIJZ)Ljava/util/List;
      // b8: astore 5
      // ba: aload 0
      // bb: getfield io/objectbox/relation/ToMany.comparator Ljava/util/Comparator;
      // be: astore 6
      // c0: aload 6
      // c2: ifnull cc
      // c5: aload 5
      // c7: aload 6
      // c9: invokestatic java/util/Collections.sort (Ljava/util/List;Ljava/util/Comparator;)V
      // cc: aload 0
      // cd: monitorenter
      // ce: aload 0
      // cf: getfield io/objectbox/relation/ToMany.entities Ljava/util/List;
      // d2: ifnonnull db
      // d5: aload 0
      // d6: aload 5
      // d8: putfield io/objectbox/relation/ToMany.entities Ljava/util/List;
      // db: aload 0
      // dc: monitorexit
      // dd: goto e7
      // e0: astore 5
      // e2: aload 0
      // e3: monitorexit
      // e4: aload 5
      // e6: athrow
      // e7: return
   }

   private void ensureEntitiesWithTrackingLists() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: aload 0
      // 01: invokespecial io/objectbox/relation/ToMany.ensureEntities ()V
      // 04: aload 0
      // 05: getfield io/objectbox/relation/ToMany.entitiesAdded Ljava/util/Map;
      // 08: ifnonnull 8b
      // 0b: aload 0
      // 0c: monitorenter
      // 0d: aload 0
      // 0e: getfield io/objectbox/relation/ToMany.entitiesAdded Ljava/util/Map;
      // 11: ifnonnull 81
      // 14: new java/util/LinkedHashMap
      // 17: astore 1
      // 18: aload 1
      // 19: invokespecial java/util/LinkedHashMap.<init> ()V
      // 1c: aload 0
      // 1d: aload 1
      // 1e: putfield io/objectbox/relation/ToMany.entitiesAdded Ljava/util/Map;
      // 21: new java/util/LinkedHashMap
      // 24: astore 1
      // 25: aload 1
      // 26: invokespecial java/util/LinkedHashMap.<init> ()V
      // 29: aload 0
      // 2a: aload 1
      // 2b: putfield io/objectbox/relation/ToMany.entitiesRemoved Ljava/util/Map;
      // 2e: new java/util/HashMap
      // 31: astore 1
      // 32: aload 1
      // 33: invokespecial java/util/HashMap.<init> ()V
      // 36: aload 0
      // 37: aload 1
      // 38: putfield io/objectbox/relation/ToMany.entityCounts Ljava/util/Map;
      // 3b: aload 0
      // 3c: getfield io/objectbox/relation/ToMany.entities Ljava/util/List;
      // 3f: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 44: astore 3
      // 45: aload 3
      // 46: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 4b: ifeq 81
      // 4e: aload 3
      // 4f: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 54: astore 2
      // 55: aload 0
      // 56: getfield io/objectbox/relation/ToMany.entityCounts Ljava/util/Map;
      // 59: aload 2
      // 5a: getstatic io/objectbox/relation/ToMany.ONE Ljava/lang/Integer;
      // 5d: invokeinterface java/util/Map.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // 62: checkcast java/lang/Integer
      // 65: astore 1
      // 66: aload 1
      // 67: ifnull 45
      // 6a: aload 0
      // 6b: getfield io/objectbox/relation/ToMany.entityCounts Ljava/util/Map;
      // 6e: aload 2
      // 6f: aload 1
      // 70: invokevirtual java/lang/Integer.intValue ()I
      // 73: bipush 1
      // 74: iadd
      // 75: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 78: invokeinterface java/util/Map.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // 7d: pop
      // 7e: goto 45
      // 81: aload 0
      // 82: monitorexit
      // 83: goto 8b
      // 86: astore 1
      // 87: aload 0
      // 88: monitorexit
      // 89: aload 1
      // 8a: athrow
      // 8b: return
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private boolean prepareToManyBacklinkEntitiesForDb(
      long var1, IdGetter<TARGET> var3, @Nullable Map<TARGET, Boolean> var4, @Nullable Map<TARGET, Boolean> var5
   ) {
      Throwable var10000;
      label1345: {
         ToManyGetter var7;
         var7 = this.relationInfo.backlinkToManyGetter;
         synchronized (this){} // $VF: monitorenter 
         label1341:
         if (var4 != null) {
            Iterator var9;
            try {
               if (var4.isEmpty()) {
                  break label1341;
               }

               var9 = var4.keySet().iterator();
            } catch (Throwable var191) {
               var10000 = var191;
               boolean var10001 = false;
               break label1345;
            }

            while (true) {
               ToMany var8;
               Object var10;
               try {
                  if (!var9.hasNext()) {
                     break;
                  }

                  var10 = var9.next();
                  var8 = (ToMany)var7.getToMany(var10);
               } catch (Throwable var192) {
                  var10000 = var192;
                  boolean var199 = false;
                  break label1345;
               }

               if (var8 == null) {
                  try {
                     StringBuilder var193 = new StringBuilder();
                     var193.append("The ToMany property for ");
                     var193.append(this.relationInfo.targetInfo.getEntityName());
                     var193.append(" is null");
                     IllegalStateException var195 = new IllegalStateException(var193.toString());
                     throw var195;
                  } catch (Throwable var181) {
                     var10000 = var181;
                     boolean var202 = false;
                     break label1345;
                  }
               }

               try {
                  if (var8.getById(var1) == null) {
                     var8.add(this.entity);
                     this.entitiesToPut.add((TARGET)var10);
                     continue;
                  }
               } catch (Throwable var190) {
                  var10000 = var190;
                  boolean var200 = false;
                  break label1345;
               }

               try {
                  if (var3.getId(var10) == 0L) {
                     this.entitiesToPut.add((TARGET)var10);
                  }
               } catch (Throwable var189) {
                  var10000 = var189;
                  boolean var201 = false;
                  break label1345;
               }
            }

            try {
               var4.clear();
            } catch (Throwable var188) {
               var10000 = var188;
               boolean var203 = false;
               break label1345;
            }
         }

         if (var5 != null) {
            Iterator var198;
            try {
               var198 = var5.keySet().iterator();
            } catch (Throwable var186) {
               var10000 = var186;
               boolean var204 = false;
               break label1345;
            }

            label1307:
            while (true) {
               Object var197;
               try {
                  while (true) {
                     if (!var198.hasNext()) {
                        break label1307;
                     }

                     var197 = var198.next();
                     ToMany var196 = (ToMany)var7.getToMany(var197);
                     if (var196.getById(var1) != null) {
                        var196.removeById(var1);
                        if (var3.getId(var197) != 0L) {
                           if (this.removeFromTargetBox) {
                              this.entitiesToRemoveFromDb.add((TARGET)var197);
                              continue;
                           }
                           break;
                        }
                     }
                  }
               } catch (Throwable var187) {
                  var10000 = var187;
                  boolean var205 = false;
                  break label1345;
               }

               try {
                  this.entitiesToPut.add((TARGET)var197);
               } catch (Throwable var185) {
                  var10000 = var185;
                  boolean var206 = false;
                  break label1345;
               }
            }

            try {
               var5.clear();
            } catch (Throwable var184) {
               var10000 = var184;
               boolean var207 = false;
               break label1345;
            }
         }

         boolean var6;
         label1281: {
            label1280: {
               try {
                  if (this.entitiesToPut.isEmpty() && this.entitiesToRemoveFromDb.isEmpty()) {
                     break label1280;
                  }
               } catch (Throwable var183) {
                  var10000 = var183;
                  boolean var208 = false;
                  break label1345;
               }

               var6 = true;
               break label1281;
            }

            var6 = false;
         }

         label1271:
         try {
            // $VF: monitorexit
            return var6;
         } catch (Throwable var182) {
            var10000 = var182;
            boolean var209 = false;
            break label1271;
         }
      }

      while (true) {
         Throwable var194 = var10000;

         try {
            // $VF: monitorexit
            throw var194;
         } catch (Throwable var180) {
            var10000 = var180;
            boolean var210 = false;
            continue;
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private boolean prepareToOneBacklinkEntitiesForDb(long var1, IdGetter<TARGET> var3, @Nullable Map<TARGET, Boolean> var4, @Nullable Map<TARGET, Boolean> var5) {
      Throwable var10000;
      label1345: {
         ToOneGetter var7;
         var7 = this.relationInfo.backlinkToOneGetter;
         synchronized (this){} // $VF: monitorenter 
         label1341:
         if (var4 != null) {
            Iterator var10;
            try {
               if (var4.isEmpty()) {
                  break label1341;
               }

               var10 = var4.keySet().iterator();
            } catch (Throwable var191) {
               var10000 = var191;
               boolean var10001 = false;
               break label1345;
            }

            while (true) {
               ToOne var8;
               Object var9;
               try {
                  if (!var10.hasNext()) {
                     break;
                  }

                  var9 = var10.next();
                  var8 = var7.getToOne(var9);
               } catch (Throwable var192) {
                  var10000 = var192;
                  boolean var199 = false;
                  break label1345;
               }

               if (var8 == null) {
                  try {
                     StringBuilder var195 = new StringBuilder();
                     var195.append("The ToOne property for ");
                     var195.append(this.relationInfo.targetInfo.getEntityName());
                     var195.append(".");
                     var195.append(this.relationInfo.targetIdProperty.name);
                     var195.append(" is null");
                     IllegalStateException var193 = new IllegalStateException(var195.toString());
                     throw var193;
                  } catch (Throwable var181) {
                     var10000 = var181;
                     boolean var202 = false;
                     break label1345;
                  }
               }

               try {
                  if (var8.getTargetId() != var1) {
                     var8.setTarget(this.entity);
                     this.entitiesToPut.add((TARGET)var9);
                     continue;
                  }
               } catch (Throwable var190) {
                  var10000 = var190;
                  boolean var200 = false;
                  break label1345;
               }

               try {
                  if (var3.getId(var9) == 0L) {
                     this.entitiesToPut.add((TARGET)var9);
                  }
               } catch (Throwable var189) {
                  var10000 = var189;
                  boolean var201 = false;
                  break label1345;
               }
            }

            try {
               var4.clear();
            } catch (Throwable var188) {
               var10000 = var188;
               boolean var203 = false;
               break label1345;
            }
         }

         if (var5 != null) {
            Iterator var198;
            try {
               var198 = var5.keySet().iterator();
            } catch (Throwable var186) {
               var10000 = var186;
               boolean var204 = false;
               break label1345;
            }

            label1307:
            while (true) {
               try {
                  while (true) {
                     if (!var198.hasNext()) {
                        break label1307;
                     }

                     var196 = var198.next();
                     ToOne var197 = var7.getToOne(var196);
                     if (var197.getTargetId() == var1) {
                        var197.setTarget(null);
                        if (var3.getId(var196) != 0L) {
                           if (this.removeFromTargetBox) {
                              this.entitiesToRemoveFromDb.add((TARGET)var196);
                              continue;
                           }
                           break;
                        }
                     }
                  }
               } catch (Throwable var187) {
                  var10000 = var187;
                  boolean var205 = false;
                  break label1345;
               }

               try {
                  this.entitiesToPut.add((TARGET)var196);
               } catch (Throwable var185) {
                  var10000 = var185;
                  boolean var206 = false;
                  break label1345;
               }
            }

            try {
               var5.clear();
            } catch (Throwable var184) {
               var10000 = var184;
               boolean var207 = false;
               break label1345;
            }
         }

         boolean var6;
         label1281: {
            label1280: {
               try {
                  if (this.entitiesToPut.isEmpty() && this.entitiesToRemoveFromDb.isEmpty()) {
                     break label1280;
                  }
               } catch (Throwable var183) {
                  var10000 = var183;
                  boolean var208 = false;
                  break label1345;
               }

               var6 = true;
               break label1281;
            }

            var6 = false;
         }

         label1271:
         try {
            // $VF: monitorexit
            return var6;
         } catch (Throwable var182) {
            var10000 = var182;
            boolean var209 = false;
            break label1271;
         }
      }

      while (true) {
         Throwable var194 = var10000;

         try {
            // $VF: monitorexit
            throw var194;
         } catch (Throwable var180) {
            var10000 = var180;
            boolean var210 = false;
            continue;
         }
      }
   }

   private void removeStandaloneRelations(Cursor<?> var1, long var2, List<TARGET> var4, IdGetter<TARGET> var5) {
      Iterator var8 = var4.iterator();

      while (var8.hasNext()) {
         if (var5.getId(var8.next()) == 0L) {
            var8.remove();
         }
      }

      int var7 = var4.size();
      if (var7 > 0) {
         long[] var9 = new long[var7];

         for (int var6 = 0; var6 < var7; var6++) {
            var9[var6] = var5.getId(var4.get(var6));
         }

         var1.modifyRelations(this.relationInfo.relationId, var2, var9, true);
      }
   }

   private void trackAdd(TARGET var1) {
      this.ensureEntitiesWithTrackingLists();
      Integer var2 = this.entityCounts.put((TARGET)var1, ONE);
      if (var2 != null) {
         this.entityCounts.put((TARGET)var1, var2 + 1);
      }

      this.entitiesAdded.put((TARGET)var1, Boolean.TRUE);
      this.entitiesRemoved.remove(var1);
   }

   private void trackAdd(Collection<? extends TARGET> var1) {
      this.ensureEntitiesWithTrackingLists();
      Iterator var2 = var1.iterator();

      while (var2.hasNext()) {
         this.trackAdd((TARGET)var2.next());
      }
   }

   private void trackRemove(TARGET var1) {
      this.ensureEntitiesWithTrackingLists();
      Integer var2 = this.entityCounts.remove(var1);
      if (var2 != null) {
         if (var2 == 1) {
            this.entityCounts.remove(var1);
            this.entitiesAdded.remove(var1);
            this.entitiesRemoved.put((TARGET)var1, Boolean.TRUE);
         } else {
            if (var2 <= 1) {
               var1 = new StringBuilder();
               var1.append("Illegal count: ");
               var1.append(var2);
               throw new IllegalStateException(var1.toString());
            }

            this.entityCounts.put((TARGET)var1, var2 - 1);
         }
      }
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void add(int var1, TARGET var2) {
      synchronized (this){} // $VF: monitorenter 

      try {
         this.trackAdd((TARGET)var2);
         this.entities.add(var1, (TARGET)var2);
      } finally {
         // $VF: monitorexit
      }
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public boolean add(TARGET var1) {
      synchronized (this){} // $VF: monitorenter 

      boolean var2;
      try {
         this.trackAdd((TARGET)var1);
         var2 = this.entities.add((TARGET)var1);
      } finally {
         // $VF: monitorexit
      }

      return var2;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public boolean addAll(int var1, Collection<? extends TARGET> var2) {
      synchronized (this){} // $VF: monitorenter 

      boolean var3;
      try {
         this.trackAdd(var2);
         var3 = this.entities.addAll(var1, var2);
      } finally {
         // $VF: monitorexit
      }

      return var3;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public boolean addAll(Collection<? extends TARGET> var1) {
      synchronized (this){} // $VF: monitorenter 

      boolean var2;
      try {
         this.trackAdd(var1);
         var2 = this.entities.addAll(var1);
      } finally {
         // $VF: monitorexit
      }

      return var2;
   }

   public void applyChangesToDb() {
      if (this.relationInfo.sourceInfo.getIdGetter().getId(this.entity) != 0L) {
         try {
            this.ensureBoxes();
         } catch (DbDetachedException var2) {
            throw new IllegalStateException("The source entity was not yet persisted, use box.put() on it instead");
         }

         if (this.internalCheckApplyToDbRequired()) {
            this.boxStore.runInTx(new ToMany$$ExternalSyntheticLambda0(this));
         }
      } else {
         throw new IllegalStateException("The source entity was not yet persisted (no ID), use box.put() on it instead");
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void clear() {
      synchronized (this){} // $VF: monitorenter 

      label388: {
         Throwable var10000;
         label392: {
            List var2;
            try {
               this.ensureEntitiesWithTrackingLists();
               var2 = this.entities;
            } catch (Throwable var75) {
               var10000 = var75;
               boolean var10001 = false;
               break label392;
            }

            if (var2 != null) {
               Iterator var1;
               try {
                  var1 = var2.iterator();
               } catch (Throwable var73) {
                  var10000 = var73;
                  boolean var79 = false;
                  break label392;
               }

               while (true) {
                  try {
                     if (!var1.hasNext()) {
                        break;
                     }

                     Object var3 = var1.next();
                     this.entitiesRemoved.put((TARGET)var3, Boolean.TRUE);
                  } catch (Throwable var74) {
                     var10000 = var74;
                     boolean var80 = false;
                     break label392;
                  }
               }

               try {
                  var2.clear();
               } catch (Throwable var72) {
                  var10000 = var72;
                  boolean var81 = false;
                  break label392;
               }
            }

            Map var76;
            try {
               var76 = this.entitiesAdded;
            } catch (Throwable var71) {
               var10000 = var71;
               boolean var82 = false;
               break label392;
            }

            if (var76 != null) {
               try {
                  var76.clear();
               } catch (Throwable var70) {
                  var10000 = var70;
                  boolean var83 = false;
                  break label392;
               }
            }

            try {
               var76 = this.entityCounts;
            } catch (Throwable var69) {
               var10000 = var69;
               boolean var84 = false;
               break label392;
            }

            if (var76 == null) {
               break label388;
            }

            label360:
            try {
               var76.clear();
               break label388;
            } catch (Throwable var68) {
               var10000 = var68;
               boolean var85 = false;
               break label360;
            }
         }

         Throwable var78 = var10000;
         // $VF: monitorexit
         throw var78;
      }

      // $VF: monitorexit
   }

   @Override
   public boolean contains(Object var1) {
      this.ensureEntities();
      return this.entities.contains(var1);
   }

   @Override
   public boolean containsAll(Collection<?> var1) {
      this.ensureEntities();
      return this.entities.containsAll(var1);
   }

   @Override
   public TARGET get(int var1) {
      this.ensureEntities();
      return this.entities.get(var1);
   }

   public int getAddCount() {
      Map var2 = this.entitiesAdded;
      int var1;
      if (var2 != null) {
         var1 = var2.size();
      } else {
         var1 = 0;
      }

      return var1;
   }

   public TARGET getById(long var1) {
      this.ensureEntities();
      Object[] var5 = this.entities.toArray();
      IdGetter var6 = this.relationInfo.targetInfo.getIdGetter();

      for (Object var7 : var5) {
         if (var6.getId(var7) == var1) {
            return (TARGET)var7;
         }
      }

      return null;
   }

   Object getEntity() {
      return this.entity;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public ListFactory getListFactory() {
      ListFactory var2 = this.listFactory;
      if (var2 == null) {
         synchronized (this){} // $VF: monitorenter 

         Throwable var10000;
         label150: {
            try {
               var2 = this.listFactory;
            } catch (Throwable var22) {
               var10000 = var22;
               boolean var10001 = false;
               break label150;
            }

            Object var1 = var2;
            if (var2 == null) {
               try {
                  var1 = new ListFactory.CopyOnWriteArrayListFactory();
                  this.listFactory = (ListFactory)var1;
               } catch (Throwable var21) {
                  var10000 = var21;
                  boolean var25 = false;
                  break label150;
               }
            }

            label137:
            try {
               // $VF: monitorexit
               return (ListFactory)var1;
            } catch (Throwable var20) {
               var10000 = var20;
               boolean var26 = false;
               break label137;
            }
         }

         while (true) {
            Throwable var23 = var10000;

            try {
               // $VF: monitorexit
               throw var23;
            } catch (Throwable var19) {
               var10000 = var19;
               boolean var27 = false;
               continue;
            }
         }
      } else {
         return var2;
      }
   }

   public int getRemoveCount() {
      Map var2 = this.entitiesRemoved;
      int var1;
      if (var2 != null) {
         var1 = var2.size();
      } else {
         var1 = 0;
      }

      return var1;
   }

   public boolean hasA(QueryFilter<TARGET> var1) {
      Object[] var4 = this.toArray();
      int var3 = var4.length;

      for (int var2 = 0; var2 < var3; var2++) {
         if (var1.keep(var4[var2])) {
            return true;
         }
      }

      return false;
   }

   public boolean hasAll(QueryFilter<TARGET> var1) {
      Object[] var4 = this.toArray();
      if (var4.length == 0) {
         return false;
      } else {
         int var3 = var4.length;

         for (int var2 = 0; var2 < var3; var2++) {
            if (!var1.keep(var4[var2])) {
               return false;
            }
         }

         return true;
      }
   }

   public boolean hasPendingDbChanges() {
      Map var2 = this.entitiesAdded;
      boolean var1 = true;
      if (var2 != null && !var2.isEmpty()) {
         return true;
      } else {
         var2 = this.entitiesRemoved;
         if (var2 == null || var2.isEmpty()) {
            var1 = false;
         }

         return var1;
      }
   }

   @Override
   public int indexOf(Object var1) {
      this.ensureEntities();
      return this.entities.indexOf(var1);
   }

   public int indexOfId(long var1) {
      this.ensureEntities();
      Object[] var7 = this.entities.toArray();
      IdGetter var6 = this.relationInfo.targetInfo.getIdGetter();
      int var5 = var7.length;
      int var4 = 0;

      for (int var3 = 0; var4 < var5; var4++) {
         if (var6.getId(var7[var4]) == var1) {
            return var3;
         }

         var3++;
      }

      return -1;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void internalApplyToDb(Cursor<?> var1, Cursor<TARGET> var2) {
      int var3 = this.relationInfo.relationId;
      byte var5 = 0;
      boolean var147;
      if (var3 != 0) {
         var147 = true;
      } else {
         var147 = false;
      }

      Object[] var11;
      Object[] var12;
      IdGetter var13;
      Object[] var151;
      ArrayList var152;
      label1279: {
         Throwable var10000;
         label1288: {
            var13 = this.relationInfo.targetInfo.getIdGetter();
            synchronized (this){} // $VF: monitorenter 
            var12 = null;
            if (!var147) {
               var152 = null;
               var151 = null;
            } else {
               label1287: {
                  try {
                     var10 = this.entitiesAdded.keySet().iterator();
                  } catch (Throwable var142) {
                     var10000 = var142;
                     boolean var10001 = false;
                     break label1288;
                  }

                  while (true) {
                     try {
                        if (!var10.hasNext()) {
                           break;
                        }

                        var151 = (Object[])var10.next();
                        if (var13.getId(var151) == 0L) {
                           this.entitiesToPut.add((TARGET)var151);
                        }
                     } catch (Throwable var145) {
                        var10000 = var145;
                        boolean var153 = false;
                        break label1288;
                     }
                  }

                  try {
                     if (this.removeFromTargetBox) {
                        this.entitiesToRemoveFromDb.addAll(this.entitiesRemoved.keySet());
                     }
                  } catch (Throwable var141) {
                     var10000 = var141;
                     boolean var154 = false;
                     break label1288;
                  }

                  label1258: {
                     try {
                        if (!this.entitiesAdded.isEmpty()) {
                           var151 = this.entitiesAdded.keySet().toArray();
                           this.entitiesAdded.clear();
                           break label1258;
                        }
                     } catch (Throwable var144) {
                        var10000 = var144;
                        boolean var155 = false;
                        break label1288;
                     }

                     var151 = null;
                  }

                  try {
                     if (!this.entitiesRemoved.isEmpty()) {
                        var152 = new ArrayList<>(this.entitiesRemoved.keySet());
                        this.entitiesRemoved.clear();
                        break label1287;
                     }
                  } catch (Throwable var143) {
                     var10000 = var143;
                     boolean var156 = false;
                     break label1288;
                  }

                  var152 = null;
               }
            }

            label1236: {
               label1235: {
                  try {
                     if (this.entitiesToRemoveFromDb.isEmpty()) {
                        break label1235;
                     }
                  } catch (Throwable var140) {
                     var10000 = var140;
                     boolean var157 = false;
                     break label1288;
                  }

                  try {
                     var11 = this.entitiesToRemoveFromDb.toArray();
                     break label1236;
                  } catch (Throwable var139) {
                     var10000 = var139;
                     boolean var158 = false;
                     break label1288;
                  }
               }

               var11 = null;
            }

            label1226: {
               try {
                  this.entitiesToRemoveFromDb.clear();
                  if (this.entitiesToPut.isEmpty()) {
                     break label1226;
                  }
               } catch (Throwable var138) {
                  var10000 = var138;
                  boolean var159 = false;
                  break label1288;
               }

               try {
                  var12 = this.entitiesToPut.toArray();
               } catch (Throwable var137) {
                  var10000 = var137;
                  boolean var160 = false;
                  break label1288;
               }
            }

            label1219:
            try {
               this.entitiesToPut.clear();
               // $VF: monitorexit
               break label1279;
            } catch (Throwable var136) {
               var10000 = var136;
               boolean var161 = false;
               break label1219;
            }
         }

         while (true) {
            Throwable var146 = var10000;

            try {
               // $VF: monitorexit
               throw var146;
            } catch (Throwable var135) {
               var10000 = var135;
               boolean var162 = false;
               continue;
            }
         }
      }

      if (var11 != null) {
         int var6 = var11.length;

         for (int var4 = 0; var4 < var6; var4++) {
            long var7 = var13.getId(var11[var4]);
            if (var7 != 0L) {
               var2.deleteEntity(var7);
            }
         }
      }

      if (var12 != null) {
         int var149 = var12.length;

         for (int var148 = var5; var148 < var149; var148++) {
            var2.put(var12[var148]);
         }
      }

      if (var147) {
         long var150 = this.relationInfo.sourceInfo.getIdGetter().getId(this.entity);
         if (var150 == 0L) {
            throw new IllegalStateException("Source entity has no ID (should have been put before)");
         }

         if (var152 != null) {
            this.removeStandaloneRelations(var1, var150, var152, var13);
         }

         if (var151 != null) {
            this.addStandaloneRelations(var1, var150, (TARGET[])var151, var13);
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public boolean internalCheckApplyToDbRequired() {
      if (!this.hasPendingDbChanges()) {
         return false;
      } else {
         synchronized (this){} // $VF: monitorenter 

         label143: {
            Throwable var10000;
            label136: {
               try {
                  if (this.entitiesToPut == null) {
                     ArrayList var3 = new ArrayList();
                     this.entitiesToPut = var3;
                     var3 = new ArrayList();
                     this.entitiesToRemoveFromDb = var3;
                  }
               } catch (Throwable var17) {
                  var10000 = var17;
                  boolean var10001 = false;
                  break label136;
               }

               label133:
               try {
                  // $VF: monitorexit
                  break label143;
               } catch (Throwable var16) {
                  var10000 = var16;
                  boolean var21 = false;
                  break label133;
               }
            }

            while (true) {
               Throwable var19 = var10000;

               try {
                  // $VF: monitorexit
                  throw var19;
               } catch (Throwable var15) {
                  var10000 = var15;
                  boolean var22 = false;
                  continue;
               }
            }
         }

         if (this.relationInfo.relationId != 0) {
            return true;
         } else {
            long var1 = this.relationInfo.sourceInfo.getIdGetter().getId(this.entity);
            if (var1 != 0L) {
               IdGetter var20 = this.relationInfo.targetInfo.getIdGetter();
               Map var5 = this.entitiesAdded;
               Map var4 = this.entitiesRemoved;
               return this.relationInfo.targetRelationId != 0
                  ? this.prepareToManyBacklinkEntitiesForDb(var1, var20, var5, var4)
                  : this.prepareToOneBacklinkEntitiesForDb(var1, var20, var5, var4);
            } else {
               throw new IllegalStateException("Source entity has no ID (should have been put before)");
            }
         }
      }
   }

   @Override
   public boolean isEmpty() {
      this.ensureEntities();
      return this.entities.isEmpty();
   }

   public boolean isResolved() {
      boolean var1;
      if (this.entities != null) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   @Nonnull
   @Override
   public Iterator<TARGET> iterator() {
      this.ensureEntities();
      return this.entities.iterator();
   }

   @Override
   public int lastIndexOf(Object var1) {
      this.ensureEntities();
      return this.entities.lastIndexOf(var1);
   }

   @Nonnull
   @Override
   public ListIterator<TARGET> listIterator() {
      this.ensureEntities();
      return this.entities.listIterator();
   }

   @Nonnull
   @Override
   public ListIterator<TARGET> listIterator(int var1) {
      this.ensureEntities();
      return this.entities.listIterator(var1);
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public TARGET remove(int var1) {
      synchronized (this){} // $VF: monitorenter 

      Object var2;
      try {
         this.ensureEntitiesWithTrackingLists();
         var2 = this.entities.remove(var1);
         this.trackRemove((TARGET)var2);
      } finally {
         // $VF: monitorexit
      }

      return (TARGET)var2;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public boolean remove(Object var1) {
      synchronized (this){} // $VF: monitorenter 

      boolean var2;
      label55: {
         Throwable var10000;
         label59: {
            try {
               this.ensureEntitiesWithTrackingLists();
               var2 = this.entities.remove(var1);
            } catch (Throwable var8) {
               var10000 = var8;
               boolean var10001 = false;
               break label59;
            }

            if (!var2) {
               break label55;
            }

            label50:
            try {
               this.trackRemove((TARGET)var1);
               break label55;
            } catch (Throwable var7) {
               var10000 = var7;
               boolean var10 = false;
               break label50;
            }
         }

         var1 = var10000;
         // $VF: monitorexit
         throw var1;
      }

      // $VF: monitorexit
      return var2;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public boolean removeAll(Collection<?> var1) {
      synchronized (this){} // $VF: monitorenter 
      boolean var2 = false;

      label60: {
         Throwable var10000;
         label59: {
            try {
               var10 = var1.iterator();
            } catch (Throwable var9) {
               var10000 = var9;
               boolean var10001 = false;
               break label59;
            }

            while (true) {
               boolean var3;
               try {
                  if (!var10.hasNext()) {
                     break label60;
                  }

                  var3 = this.remove(var10.next());
               } catch (Throwable var8) {
                  var10000 = var8;
                  boolean var12 = false;
                  break;
               }

               var2 |= var3;
            }
         }

         Throwable var11 = var10000;
         // $VF: monitorexit
         throw var11;
      }

      // $VF: monitorexit
      return var2;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public TARGET removeById(long var1) {
      synchronized (this){} // $VF: monitorenter 

      Throwable var10000;
      label134: {
         int var4;
         IdGetter var6;
         try {
            this.ensureEntities();
            var4 = this.entities.size();
            var6 = this.relationInfo.targetInfo.getIdGetter();
         } catch (Throwable var20) {
            var10000 = var20;
            boolean var10001 = false;
            break label134;
         }

         int var3 = 0;

         Object var5;
         Object var8;
         while (true) {
            if (var3 >= var4) {
               // $VF: monitorexit
               return null;
            }

            try {
               var5 = this.entities.get(var3);
               if (var6.getId(var5) == var1) {
                  var8 = this.remove(var3);
                  break;
               }
            } catch (Throwable var19) {
               var10000 = var19;
               boolean var23 = false;
               break label134;
            }

            var3++;
         }

         if (var8 == var5) {
            // $VF: monitorexit
            return (TARGET)var5;
         }

         label113:
         try {
            StringBuilder var7 = new StringBuilder();
            var7.append("Mismatch: ");
            var7.append(var8);
            var7.append(" vs. ");
            var7.append(var5);
            IllegalStateException var22 = new IllegalStateException(var7.toString());
            throw var22;
         } catch (Throwable var18) {
            var10000 = var18;
            boolean var24 = false;
            break label113;
         }
      }

      Throwable var21 = var10000;
      // $VF: monitorexit
      throw var21;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void reset() {
      synchronized (this){} // $VF: monitorenter 

      try {
         this.entities = null;
         this.entitiesAdded = null;
         this.entitiesRemoved = null;
         this.entitiesToRemoveFromDb = null;
         this.entitiesToPut = null;
         this.entityCounts = null;
      } finally {
         // $VF: monitorexit
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public boolean retainAll(Collection<?> var1) {
      synchronized (this){} // $VF: monitorenter 

      boolean var2;
      label274: {
         Throwable var10000;
         label278: {
            try {
               this.ensureEntitiesWithTrackingLists();
            } catch (Throwable var48) {
               var10000 = var48;
               boolean var10001 = false;
               break label278;
            }

            var2 = false;
            ArrayList var3 = null;

            Iterator var5;
            try {
               var5 = this.entities.iterator();
            } catch (Throwable var46) {
               var10000 = var46;
               boolean var50 = false;
               break label278;
            }

            label267:
            while (true) {
               Object var6;
               try {
                  do {
                     if (!var5.hasNext()) {
                        break label267;
                     }

                     var6 = var5.next();
                  } while (var1.contains(var6));
               } catch (Throwable var47) {
                  var10000 = var47;
                  boolean var51 = false;
                  break label278;
               }

               ArrayList var4 = var3;
               if (var3 == null) {
                  try {
                     var4 = new ArrayList();
                  } catch (Throwable var45) {
                     var10000 = var45;
                     boolean var52 = false;
                     break label278;
                  }
               }

               try {
                  var4.add(var6);
               } catch (Throwable var44) {
                  var10000 = var44;
                  boolean var53 = false;
                  break label278;
               }

               var2 = true;
               var3 = var4;
            }

            if (var3 == null) {
               break label274;
            }

            label250:
            try {
               this.removeAll(var3);
               break label274;
            } catch (Throwable var43) {
               var10000 = var43;
               boolean var54 = false;
               break label250;
            }
         }

         Throwable var49 = var10000;
         // $VF: monitorexit
         throw var49;
      }

      // $VF: monitorexit
      return var2;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public TARGET set(int var1, TARGET var2) {
      synchronized (this){} // $VF: monitorenter 

      Object var3;
      try {
         this.ensureEntitiesWithTrackingLists();
         var3 = this.entities.set(var1, (TARGET)var2);
         this.trackRemove((TARGET)var3);
         this.trackAdd((TARGET)var2);
      } finally {
         // $VF: monitorexit
      }

      return (TARGET)var3;
   }

   public void setComparator(Comparator<TARGET> var1) {
      this.comparator = var1;
   }

   public void setListFactory(ListFactory var1) {
      if (var1 != null) {
         this.listFactory = var1;
      } else {
         throw new IllegalArgumentException("ListFactory is null");
      }
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void setRemoveFromTargetBox(boolean var1) {
      synchronized (this){} // $VF: monitorenter 

      try {
         this.removeFromTargetBox = var1;
      } finally {
         // $VF: monitorexit
      }
   }

   @Override
   public int size() {
      this.ensureEntities();
      return this.entities.size();
   }

   public void sortById() {
      this.ensureEntities();
      Collections.sort(this.entities, new Comparator<TARGET>(this) {
         IdGetter<TARGET> idGetter;
         final ToMany this$0;

         {
            this.this$0 = var1;
            this.idGetter = var1.relationInfo.targetInfo.getIdGetter();
         }

         @Override
         public int compare(TARGET var1, TARGET var2) {
            long var6 = this.idGetter.getId(var1);
            long var8 = this.idGetter.getId(var2);
            long var4 = var6;
            if (var6 == 0L) {
               var4 = Long.MAX_VALUE;
            }

            var6 = var8;
            if (var8 == 0L) {
               var6 = Long.MAX_VALUE;
            }

            long var11;
            int var3 = (var11 = var4 - var6 - 0L) == 0L ? 0 : (var11 < 0L ? -1 : 1);
            if (var3 < 0) {
               return -1;
            } else {
               return var3 > 0 ? 1 : 0;
            }
         }
      });
   }

   @Nonnull
   @Override
   public List<TARGET> subList(int var1, int var2) {
      this.ensureEntities();
      return this.entities.subList(var1, var2);
   }

   @Nonnull
   @Override
   public Object[] toArray() {
      this.ensureEntities();
      return this.entities.toArray();
   }

   @Nonnull
   @Override
   public <T> T[] toArray(T[] var1) {
      this.ensureEntities();
      return (T[])this.entities.toArray(var1);
   }
}
