package io.objectbox.relation;

import io.objectbox.EntityInfo;
import io.objectbox.Property;
import io.objectbox.internal.ToManyGetter;
import io.objectbox.internal.ToOneGetter;
import io.objectbox.query.QueryCondition;
import io.objectbox.query.RelationCountCondition;
import java.io.Serializable;

public class RelationInfo<SOURCE, TARGET> implements Serializable {
   private static final long serialVersionUID = 7412962174183812632L;
   public final ToManyGetter<TARGET, SOURCE> backlinkToManyGetter;
   public final ToOneGetter<TARGET, SOURCE> backlinkToOneGetter;
   public final int relationId;
   public final EntityInfo<SOURCE> sourceInfo;
   public final Property<?> targetIdProperty;
   public final EntityInfo<TARGET> targetInfo;
   public final int targetRelationId;
   public final ToManyGetter<SOURCE, TARGET> toManyGetter;
   public final ToOneGetter<SOURCE, TARGET> toOneGetter;

   public RelationInfo(EntityInfo<SOURCE> var1, EntityInfo<TARGET> var2, Property<SOURCE> var3, ToOneGetter<SOURCE, TARGET> var4) {
      this.sourceInfo = var1;
      this.targetInfo = var2;
      this.targetIdProperty = var3;
      this.toOneGetter = var4;
      this.targetRelationId = 0;
      this.backlinkToOneGetter = null;
      this.backlinkToManyGetter = null;
      this.toManyGetter = null;
      this.relationId = 0;
   }

   public RelationInfo(EntityInfo<SOURCE> var1, EntityInfo<TARGET> var2, ToManyGetter<SOURCE, TARGET> var3, int var4) {
      this.sourceInfo = var1;
      this.targetInfo = var2;
      this.toManyGetter = var3;
      this.relationId = var4;
      this.targetRelationId = 0;
      this.targetIdProperty = null;
      this.toOneGetter = null;
      this.backlinkToOneGetter = null;
      this.backlinkToManyGetter = null;
   }

   public RelationInfo(
      EntityInfo<SOURCE> var1, EntityInfo<TARGET> var2, ToManyGetter<SOURCE, TARGET> var3, Property<TARGET> var4, ToOneGetter<TARGET, SOURCE> var5
   ) {
      this.sourceInfo = var1;
      this.targetInfo = var2;
      this.targetIdProperty = var4;
      this.toManyGetter = var3;
      this.backlinkToOneGetter = var5;
      this.targetRelationId = 0;
      this.toOneGetter = null;
      this.backlinkToManyGetter = null;
      this.relationId = 0;
   }

   public RelationInfo(EntityInfo<SOURCE> var1, EntityInfo<TARGET> var2, ToManyGetter<SOURCE, TARGET> var3, ToManyGetter<TARGET, SOURCE> var4, int var5) {
      this.sourceInfo = var1;
      this.targetInfo = var2;
      this.toManyGetter = var3;
      this.targetRelationId = var5;
      this.backlinkToManyGetter = var4;
      this.targetIdProperty = null;
      this.toOneGetter = null;
      this.backlinkToOneGetter = null;
      this.relationId = 0;
   }

   public boolean isBacklink() {
      boolean var1;
      if (this.backlinkToManyGetter == null && this.backlinkToOneGetter == null) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   public QueryCondition<SOURCE> relationCount(int var1) {
      if (this.targetIdProperty != null) {
         return new RelationCountCondition<>(this, var1);
      } else {
         throw new IllegalStateException("The relation count condition is only supported for 1:N (ToMany using @Backlink) relations.");
      }
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("RelationInfo from ");
      var1.append(this.sourceInfo.getEntityClass());
      var1.append(" to ");
      var1.append(this.targetInfo.getEntityClass());
      return var1.toString();
   }
}
