package io.objectbox.query;

import io.objectbox.Property;
import java.util.Date;

public abstract class PropertyQueryConditionImpl<T> extends QueryConditionImpl<T> implements PropertyQueryCondition<T> {
   private String alias;
   public final Property<T> property;

   PropertyQueryConditionImpl(Property<T> var1) {
      this.property = var1;
   }

   @Override
   public QueryCondition<T> alias(String var1) {
      this.alias = var1;
      return this;
   }

   @Override
   public void apply(QueryBuilder<T> var1) {
      this.applyCondition(var1);
      String var2 = this.alias;
      if (var2 != null && var2.length() != 0) {
         var1.parameterAlias(this.alias);
      }
   }

   abstract void applyCondition(QueryBuilder<T> var1);

   public static class ByteArrayCondition<T> extends PropertyQueryConditionImpl<T> {
      private final PropertyQueryConditionImpl.ByteArrayCondition.Operation op;
      private final byte[] value;

      public ByteArrayCondition(Property<T> var1, PropertyQueryConditionImpl.ByteArrayCondition.Operation var2, byte[] var3) {
         super(var1);
         this.op = var2;
         this.value = var3;
      }

      @Override
      void applyCondition(QueryBuilder<T> var1) {
         int var2 = <unrepresentable>.$SwitchMap$io$objectbox$query$PropertyQueryConditionImpl$ByteArrayCondition$Operation[this.op.ordinal()];
         if (var2 != 1) {
            if (var2 != 2) {
               if (var2 != 3) {
                  if (var2 != 4) {
                     if (var2 != 5) {
                        StringBuilder var3 = new StringBuilder();
                        var3.append(this.op);
                        var3.append(" is not supported for byte[]");
                        throw new UnsupportedOperationException(var3.toString());
                     }

                     var1.lessOrEqual(this.property, this.value);
                  } else {
                     var1.less(this.property, this.value);
                  }
               } else {
                  var1.greaterOrEqual(this.property, this.value);
               }
            } else {
               var1.greater(this.property, this.value);
            }
         } else {
            var1.equal(this.property, this.value);
         }
      }

      public static enum Operation {
         EQUAL,
         GREATER,
         GREATER_OR_EQUAL,
         LESS,
         LESS_OR_EQUAL;
         private static final PropertyQueryConditionImpl.ByteArrayCondition.Operation[] $VALUES;

         // $VF: Failed to inline enum fields
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         static {
            PropertyQueryConditionImpl.ByteArrayCondition.Operation var2 = new PropertyQueryConditionImpl.ByteArrayCondition.Operation();
            EQUAL = var2;
            PropertyQueryConditionImpl.ByteArrayCondition.Operation var0 = new PropertyQueryConditionImpl.ByteArrayCondition.Operation();
            GREATER = var0;
            PropertyQueryConditionImpl.ByteArrayCondition.Operation var1 = new PropertyQueryConditionImpl.ByteArrayCondition.Operation();
            GREATER_OR_EQUAL = var1;
            PropertyQueryConditionImpl.ByteArrayCondition.Operation var4 = new PropertyQueryConditionImpl.ByteArrayCondition.Operation();
            LESS = var4;
            PropertyQueryConditionImpl.ByteArrayCondition.Operation var3 = new PropertyQueryConditionImpl.ByteArrayCondition.Operation();
            LESS_OR_EQUAL = var3;
            $VALUES = new PropertyQueryConditionImpl.ByteArrayCondition.Operation[]{var2, var0, var1, var4, var3};
         }
      }
   }

   public static class DoubleCondition<T> extends PropertyQueryConditionImpl<T> {
      private final PropertyQueryConditionImpl.DoubleCondition.Operation op;
      private final double value;

      public DoubleCondition(Property<T> var1, PropertyQueryConditionImpl.DoubleCondition.Operation var2, double var3) {
         super(var1);
         this.op = var2;
         this.value = var3;
      }

      @Override
      void applyCondition(QueryBuilder<T> var1) {
         int var2 = <unrepresentable>.$SwitchMap$io$objectbox$query$PropertyQueryConditionImpl$DoubleCondition$Operation[this.op.ordinal()];
         if (var2 != 1) {
            if (var2 != 2) {
               if (var2 != 3) {
                  if (var2 != 4) {
                     StringBuilder var3 = new StringBuilder();
                     var3.append(this.op);
                     var3.append(" is not supported for double");
                     throw new UnsupportedOperationException(var3.toString());
                  }

                  var1.lessOrEqual(this.property, this.value);
               } else {
                  var1.less(this.property, this.value);
               }
            } else {
               var1.greaterOrEqual(this.property, this.value);
            }
         } else {
            var1.greater(this.property, this.value);
         }
      }

      public static enum Operation {
         GREATER,
         GREATER_OR_EQUAL,
         LESS,
         LESS_OR_EQUAL;
         private static final PropertyQueryConditionImpl.DoubleCondition.Operation[] $VALUES;

         // $VF: Failed to inline enum fields
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         static {
            PropertyQueryConditionImpl.DoubleCondition.Operation var2 = new PropertyQueryConditionImpl.DoubleCondition.Operation();
            GREATER = var2;
            PropertyQueryConditionImpl.DoubleCondition.Operation var3 = new PropertyQueryConditionImpl.DoubleCondition.Operation();
            GREATER_OR_EQUAL = var3;
            PropertyQueryConditionImpl.DoubleCondition.Operation var1 = new PropertyQueryConditionImpl.DoubleCondition.Operation();
            LESS = var1;
            PropertyQueryConditionImpl.DoubleCondition.Operation var0 = new PropertyQueryConditionImpl.DoubleCondition.Operation();
            LESS_OR_EQUAL = var0;
            $VALUES = new PropertyQueryConditionImpl.DoubleCondition.Operation[]{var2, var3, var1, var0};
         }
      }
   }

   public static class DoubleDoubleCondition<T> extends PropertyQueryConditionImpl<T> {
      private final double leftValue;
      private final PropertyQueryConditionImpl.DoubleDoubleCondition.Operation op;
      private final double rightValue;

      public DoubleDoubleCondition(Property<T> var1, PropertyQueryConditionImpl.DoubleDoubleCondition.Operation var2, double var3, double var5) {
         super(var1);
         this.op = var2;
         this.leftValue = var3;
         this.rightValue = var5;
      }

      @Override
      void applyCondition(QueryBuilder<T> var1) {
         if (this.op == PropertyQueryConditionImpl.DoubleDoubleCondition.Operation.BETWEEN) {
            var1.between(this.property, this.leftValue, this.rightValue);
         } else {
            StringBuilder var2 = new StringBuilder();
            var2.append(this.op);
            var2.append(" is not supported with two double values");
            throw new UnsupportedOperationException(var2.toString());
         }
      }

      public static enum Operation {
         BETWEEN;
         private static final PropertyQueryConditionImpl.DoubleDoubleCondition.Operation[] $VALUES;

         // $VF: Failed to inline enum fields
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         static {
            PropertyQueryConditionImpl.DoubleDoubleCondition.Operation var0 = new PropertyQueryConditionImpl.DoubleDoubleCondition.Operation();
            BETWEEN = var0;
            $VALUES = new PropertyQueryConditionImpl.DoubleDoubleCondition.Operation[]{var0};
         }
      }
   }

   public static class IntArrayCondition<T> extends PropertyQueryConditionImpl<T> {
      private final PropertyQueryConditionImpl.IntArrayCondition.Operation op;
      private final int[] value;

      public IntArrayCondition(Property<T> var1, PropertyQueryConditionImpl.IntArrayCondition.Operation var2, int[] var3) {
         super(var1);
         this.op = var2;
         this.value = var3;
      }

      @Override
      void applyCondition(QueryBuilder<T> var1) {
         int var2 = <unrepresentable>.$SwitchMap$io$objectbox$query$PropertyQueryConditionImpl$IntArrayCondition$Operation[this.op.ordinal()];
         if (var2 != 1) {
            if (var2 != 2) {
               StringBuilder var3 = new StringBuilder();
               var3.append(this.op);
               var3.append(" is not supported for int[]");
               throw new UnsupportedOperationException(var3.toString());
            }

            var1.notIn(this.property, this.value);
         } else {
            var1.in(this.property, this.value);
         }
      }

      public static enum Operation {
         IN,
         NOT_IN;
         private static final PropertyQueryConditionImpl.IntArrayCondition.Operation[] $VALUES;

         // $VF: Failed to inline enum fields
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         static {
            PropertyQueryConditionImpl.IntArrayCondition.Operation var0 = new PropertyQueryConditionImpl.IntArrayCondition.Operation();
            IN = var0;
            PropertyQueryConditionImpl.IntArrayCondition.Operation var1 = new PropertyQueryConditionImpl.IntArrayCondition.Operation();
            NOT_IN = var1;
            $VALUES = new PropertyQueryConditionImpl.IntArrayCondition.Operation[]{var0, var1};
         }
      }
   }

   public static class LongArrayCondition<T> extends PropertyQueryConditionImpl<T> {
      private final PropertyQueryConditionImpl.LongArrayCondition.Operation op;
      private final long[] value;

      public LongArrayCondition(Property<T> var1, PropertyQueryConditionImpl.LongArrayCondition.Operation var2, long[] var3) {
         super(var1);
         this.op = var2;
         this.value = var3;
      }

      @Override
      void applyCondition(QueryBuilder<T> var1) {
         int var2 = <unrepresentable>.$SwitchMap$io$objectbox$query$PropertyQueryConditionImpl$LongArrayCondition$Operation[this.op.ordinal()];
         if (var2 != 1) {
            if (var2 != 2) {
               StringBuilder var3 = new StringBuilder();
               var3.append(this.op);
               var3.append(" is not supported for long[]");
               throw new UnsupportedOperationException(var3.toString());
            }

            var1.notIn(this.property, this.value);
         } else {
            var1.in(this.property, this.value);
         }
      }

      public static enum Operation {
         IN,
         NOT_IN;
         private static final PropertyQueryConditionImpl.LongArrayCondition.Operation[] $VALUES;

         // $VF: Failed to inline enum fields
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         static {
            PropertyQueryConditionImpl.LongArrayCondition.Operation var0 = new PropertyQueryConditionImpl.LongArrayCondition.Operation();
            IN = var0;
            PropertyQueryConditionImpl.LongArrayCondition.Operation var1 = new PropertyQueryConditionImpl.LongArrayCondition.Operation();
            NOT_IN = var1;
            $VALUES = new PropertyQueryConditionImpl.LongArrayCondition.Operation[]{var0, var1};
         }
      }
   }

   public static class LongCondition<T> extends PropertyQueryConditionImpl<T> {
      private final PropertyQueryConditionImpl.LongCondition.Operation op;
      private final long value;

      public LongCondition(Property<T> var1, PropertyQueryConditionImpl.LongCondition.Operation var2, long var3) {
         super(var1);
         this.op = var2;
         this.value = var3;
      }

      public LongCondition(Property<T> var1, PropertyQueryConditionImpl.LongCondition.Operation var2, Date var3) {
         this(var1, var2, var3.getTime());
      }

      public LongCondition(Property<T> var1, PropertyQueryConditionImpl.LongCondition.Operation var2, boolean var3) {
         long var4;
         if (var3) {
            var4 = 1L;
         } else {
            var4 = 0L;
         }

         this(var1, var2, var4);
      }

      @Override
      void applyCondition(QueryBuilder<T> var1) {
         switch (<unrepresentable>.$SwitchMap$io$objectbox$query$PropertyQueryConditionImpl$LongCondition$Operation[this.op.ordinal()]) {
            case 1:
               var1.equal(this.property, this.value);
               break;
            case 2:
               var1.notEqual(this.property, this.value);
               break;
            case 3:
               var1.greater(this.property, this.value);
               break;
            case 4:
               var1.greaterOrEqual(this.property, this.value);
               break;
            case 5:
               var1.less(this.property, this.value);
               break;
            case 6:
               var1.lessOrEqual(this.property, this.value);
               break;
            default:
               StringBuilder var2 = new StringBuilder();
               var2.append(this.op);
               var2.append(" is not supported for String");
               throw new UnsupportedOperationException(var2.toString());
         }
      }

      public static enum Operation {
         EQUAL,
         GREATER,
         GREATER_OR_EQUAL,
         LESS,
         LESS_OR_EQUAL,
         NOT_EQUAL;
         private static final PropertyQueryConditionImpl.LongCondition.Operation[] $VALUES;

         // $VF: Failed to inline enum fields
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         static {
            PropertyQueryConditionImpl.LongCondition.Operation var2 = new PropertyQueryConditionImpl.LongCondition.Operation();
            EQUAL = var2;
            PropertyQueryConditionImpl.LongCondition.Operation var4 = new PropertyQueryConditionImpl.LongCondition.Operation();
            NOT_EQUAL = var4;
            PropertyQueryConditionImpl.LongCondition.Operation var3 = new PropertyQueryConditionImpl.LongCondition.Operation();
            GREATER = var3;
            PropertyQueryConditionImpl.LongCondition.Operation var0 = new PropertyQueryConditionImpl.LongCondition.Operation();
            GREATER_OR_EQUAL = var0;
            PropertyQueryConditionImpl.LongCondition.Operation var1 = new PropertyQueryConditionImpl.LongCondition.Operation();
            LESS = var1;
            PropertyQueryConditionImpl.LongCondition.Operation var5 = new PropertyQueryConditionImpl.LongCondition.Operation();
            LESS_OR_EQUAL = var5;
            $VALUES = new PropertyQueryConditionImpl.LongCondition.Operation[]{var2, var4, var3, var0, var1, var5};
         }
      }
   }

   public static class LongLongCondition<T> extends PropertyQueryConditionImpl<T> {
      private final long leftValue;
      private final PropertyQueryConditionImpl.LongLongCondition.Operation op;
      private final long rightValue;

      public LongLongCondition(Property<T> var1, PropertyQueryConditionImpl.LongLongCondition.Operation var2, long var3, long var5) {
         super(var1);
         this.op = var2;
         this.leftValue = var3;
         this.rightValue = var5;
      }

      public LongLongCondition(Property<T> var1, PropertyQueryConditionImpl.LongLongCondition.Operation var2, Date var3, Date var4) {
         this(var1, var2, var3.getTime(), var4.getTime());
      }

      @Override
      void applyCondition(QueryBuilder<T> var1) {
         if (this.op == PropertyQueryConditionImpl.LongLongCondition.Operation.BETWEEN) {
            var1.between(this.property, this.leftValue, this.rightValue);
         } else {
            StringBuilder var2 = new StringBuilder();
            var2.append(this.op);
            var2.append(" is not supported with two long values");
            throw new UnsupportedOperationException(var2.toString());
         }
      }

      public static enum Operation {
         BETWEEN;
         private static final PropertyQueryConditionImpl.LongLongCondition.Operation[] $VALUES;

         // $VF: Failed to inline enum fields
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         static {
            PropertyQueryConditionImpl.LongLongCondition.Operation var0 = new PropertyQueryConditionImpl.LongLongCondition.Operation();
            BETWEEN = var0;
            $VALUES = new PropertyQueryConditionImpl.LongLongCondition.Operation[]{var0};
         }
      }
   }

   public static class NullCondition<T> extends PropertyQueryConditionImpl<T> {
      private final PropertyQueryConditionImpl.NullCondition.Operation op;

      public NullCondition(Property<T> var1, PropertyQueryConditionImpl.NullCondition.Operation var2) {
         super(var1);
         this.op = var2;
      }

      @Override
      void applyCondition(QueryBuilder<T> var1) {
         int var2 = <unrepresentable>.$SwitchMap$io$objectbox$query$PropertyQueryConditionImpl$NullCondition$Operation[this.op.ordinal()];
         if (var2 != 1) {
            if (var2 != 2) {
               StringBuilder var3 = new StringBuilder();
               var3.append(this.op);
               var3.append(" is not supported");
               throw new UnsupportedOperationException(var3.toString());
            }

            var1.notNull(this.property);
         } else {
            var1.isNull(this.property);
         }
      }

      public static enum Operation {
         IS_NULL,
         NOT_NULL;
         private static final PropertyQueryConditionImpl.NullCondition.Operation[] $VALUES;

         // $VF: Failed to inline enum fields
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         static {
            PropertyQueryConditionImpl.NullCondition.Operation var0 = new PropertyQueryConditionImpl.NullCondition.Operation();
            IS_NULL = var0;
            PropertyQueryConditionImpl.NullCondition.Operation var1 = new PropertyQueryConditionImpl.NullCondition.Operation();
            NOT_NULL = var1;
            $VALUES = new PropertyQueryConditionImpl.NullCondition.Operation[]{var0, var1};
         }
      }
   }

   public static class StringArrayCondition<T> extends PropertyQueryConditionImpl<T> {
      private final PropertyQueryConditionImpl.StringArrayCondition.Operation op;
      private final QueryBuilder.StringOrder order;
      private final String[] value;

      public StringArrayCondition(Property<T> var1, PropertyQueryConditionImpl.StringArrayCondition.Operation var2, String[] var3) {
         this(var1, var2, var3, QueryBuilder.StringOrder.CASE_SENSITIVE);
      }

      public StringArrayCondition(
         Property<T> var1, PropertyQueryConditionImpl.StringArrayCondition.Operation var2, String[] var3, QueryBuilder.StringOrder var4
      ) {
         super(var1);
         this.op = var2;
         this.value = var3;
         this.order = var4;
      }

      @Override
      void applyCondition(QueryBuilder<T> var1) {
         if (this.op == PropertyQueryConditionImpl.StringArrayCondition.Operation.IN) {
            var1.in(this.property, this.value, this.order);
         } else {
            StringBuilder var2 = new StringBuilder();
            var2.append(this.op);
            var2.append(" is not supported for String[]");
            throw new UnsupportedOperationException(var2.toString());
         }
      }

      public static enum Operation {
         IN;
         private static final PropertyQueryConditionImpl.StringArrayCondition.Operation[] $VALUES;

         // $VF: Failed to inline enum fields
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         static {
            PropertyQueryConditionImpl.StringArrayCondition.Operation var0 = new PropertyQueryConditionImpl.StringArrayCondition.Operation();
            IN = var0;
            $VALUES = new PropertyQueryConditionImpl.StringArrayCondition.Operation[]{var0};
         }
      }
   }

   public static class StringCondition<T> extends PropertyQueryConditionImpl<T> {
      private final PropertyQueryConditionImpl.StringCondition.Operation op;
      private final QueryBuilder.StringOrder order;
      private final String value;

      public StringCondition(Property<T> var1, PropertyQueryConditionImpl.StringCondition.Operation var2, String var3) {
         this(var1, var2, var3, QueryBuilder.StringOrder.CASE_SENSITIVE);
      }

      public StringCondition(Property<T> var1, PropertyQueryConditionImpl.StringCondition.Operation var2, String var3, QueryBuilder.StringOrder var4) {
         super(var1);
         this.op = var2;
         this.value = var3;
         this.order = var4;
      }

      @Override
      void applyCondition(QueryBuilder<T> var1) {
         switch (<unrepresentable>.$SwitchMap$io$objectbox$query$PropertyQueryConditionImpl$StringCondition$Operation[this.op.ordinal()]) {
            case 1:
               var1.equal(this.property, this.value, this.order);
               break;
            case 2:
               var1.notEqual(this.property, this.value, this.order);
               break;
            case 3:
               var1.greater(this.property, this.value, this.order);
               break;
            case 4:
               var1.greaterOrEqual(this.property, this.value, this.order);
               break;
            case 5:
               var1.less(this.property, this.value, this.order);
               break;
            case 6:
               var1.lessOrEqual(this.property, this.value, this.order);
               break;
            case 7:
               var1.contains(this.property, this.value, this.order);
               break;
            case 8:
               var1.containsElement(this.property, this.value, this.order);
               break;
            case 9:
               var1.startsWith(this.property, this.value, this.order);
               break;
            case 10:
               var1.endsWith(this.property, this.value, this.order);
               break;
            default:
               StringBuilder var2 = new StringBuilder();
               var2.append(this.op);
               var2.append(" is not supported for String");
               throw new UnsupportedOperationException(var2.toString());
         }
      }

      public static enum Operation {
         CONTAINS,
         CONTAINS_ELEMENT,
         ENDS_WITH,
         EQUAL,
         GREATER,
         GREATER_OR_EQUAL,
         LESS,
         LESS_OR_EQUAL,
         NOT_EQUAL,
         STARTS_WITH;
         private static final PropertyQueryConditionImpl.StringCondition.Operation[] $VALUES;

         // $VF: Failed to inline enum fields
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         static {
            PropertyQueryConditionImpl.StringCondition.Operation var8 = new PropertyQueryConditionImpl.StringCondition.Operation();
            EQUAL = var8;
            PropertyQueryConditionImpl.StringCondition.Operation var6 = new PropertyQueryConditionImpl.StringCondition.Operation();
            NOT_EQUAL = var6;
            PropertyQueryConditionImpl.StringCondition.Operation var9 = new PropertyQueryConditionImpl.StringCondition.Operation();
            GREATER = var9;
            PropertyQueryConditionImpl.StringCondition.Operation var3 = new PropertyQueryConditionImpl.StringCondition.Operation();
            GREATER_OR_EQUAL = var3;
            PropertyQueryConditionImpl.StringCondition.Operation var1 = new PropertyQueryConditionImpl.StringCondition.Operation();
            LESS = var1;
            PropertyQueryConditionImpl.StringCondition.Operation var2 = new PropertyQueryConditionImpl.StringCondition.Operation();
            LESS_OR_EQUAL = var2;
            PropertyQueryConditionImpl.StringCondition.Operation var4 = new PropertyQueryConditionImpl.StringCondition.Operation();
            CONTAINS = var4;
            PropertyQueryConditionImpl.StringCondition.Operation var5 = new PropertyQueryConditionImpl.StringCondition.Operation();
            CONTAINS_ELEMENT = var5;
            PropertyQueryConditionImpl.StringCondition.Operation var7 = new PropertyQueryConditionImpl.StringCondition.Operation();
            STARTS_WITH = var7;
            PropertyQueryConditionImpl.StringCondition.Operation var0 = new PropertyQueryConditionImpl.StringCondition.Operation();
            ENDS_WITH = var0;
            $VALUES = new PropertyQueryConditionImpl.StringCondition.Operation[]{var8, var6, var9, var3, var1, var2, var4, var5, var7, var0};
         }
      }
   }

   public static class StringStringCondition<T> extends PropertyQueryConditionImpl<T> {
      private final String leftValue;
      private final PropertyQueryConditionImpl.StringStringCondition.Operation op;
      private final QueryBuilder.StringOrder order;
      private final String rightValue;

      public StringStringCondition(
         Property<T> var1, PropertyQueryConditionImpl.StringStringCondition.Operation var2, String var3, String var4, QueryBuilder.StringOrder var5
      ) {
         super(var1);
         this.op = var2;
         this.leftValue = var3;
         this.rightValue = var4;
         this.order = var5;
      }

      @Override
      void applyCondition(QueryBuilder<T> var1) {
         if (this.op == PropertyQueryConditionImpl.StringStringCondition.Operation.CONTAINS_KEY_VALUE) {
            var1.containsKeyValue(this.property, this.leftValue, this.rightValue, this.order);
         } else {
            StringBuilder var2 = new StringBuilder();
            var2.append(this.op);
            var2.append(" is not supported with two String values");
            throw new UnsupportedOperationException(var2.toString());
         }
      }

      public static enum Operation {
         CONTAINS_KEY_VALUE;
         private static final PropertyQueryConditionImpl.StringStringCondition.Operation[] $VALUES;

         // $VF: Failed to inline enum fields
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         static {
            PropertyQueryConditionImpl.StringStringCondition.Operation var0 = new PropertyQueryConditionImpl.StringStringCondition.Operation();
            CONTAINS_KEY_VALUE = var0;
            $VALUES = new PropertyQueryConditionImpl.StringStringCondition.Operation[]{var0};
         }
      }
   }
}
