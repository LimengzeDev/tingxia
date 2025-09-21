package com.google.android.material.datepicker;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import androidx.core.util.Preconditions;
import java.util.ArrayList;
import java.util.List;

public final class CompositeDateValidator implements CalendarConstraints.DateValidator {
   private static final CompositeDateValidator.Operator ALL_OPERATOR = new CompositeDateValidator.Operator() {
      @Override
      public int getId() {
         return 2;
      }

      @Override
      public boolean isValid(List<CalendarConstraints.DateValidator> var1, long var2) {
         for (CalendarConstraints.DateValidator var4 : var1) {
            if (var4 != null && !var4.isValid(var2)) {
               return false;
            }
         }

         return true;
      }
   };
   private static final CompositeDateValidator.Operator ANY_OPERATOR = new CompositeDateValidator.Operator() {
      @Override
      public int getId() {
         return 1;
      }

      @Override
      public boolean isValid(List<CalendarConstraints.DateValidator> var1, long var2) {
         for (CalendarConstraints.DateValidator var5 : var1) {
            if (var5 != null && var5.isValid(var2)) {
               return true;
            }
         }

         return false;
      }
   };
   private static final int COMPARATOR_ALL_ID = 2;
   private static final int COMPARATOR_ANY_ID = 1;
   public static final Creator<CompositeDateValidator> CREATOR = new Creator<CompositeDateValidator>() {
      public CompositeDateValidator createFromParcel(Parcel var1) {
         ArrayList var3 = var1.readArrayList(CalendarConstraints.DateValidator.class.getClassLoader());
         int var2 = var1.readInt();
         CompositeDateValidator.Operator var4;
         if (var2 == 2) {
            var4 = CompositeDateValidator.ALL_OPERATOR;
         } else if (var2 == 1) {
            var4 = CompositeDateValidator.ANY_OPERATOR;
         } else {
            var4 = CompositeDateValidator.ALL_OPERATOR;
         }

         return new CompositeDateValidator((List)Preconditions.checkNotNull(var3), var4);
      }

      public CompositeDateValidator[] newArray(int var1) {
         return new CompositeDateValidator[var1];
      }
   };
   private final CompositeDateValidator.Operator operator;
   private final List<CalendarConstraints.DateValidator> validators;

   private CompositeDateValidator(List<CalendarConstraints.DateValidator> var1, CompositeDateValidator.Operator var2) {
      this.validators = var1;
      this.operator = var2;
   }

   public static CalendarConstraints.DateValidator allOf(List<CalendarConstraints.DateValidator> var0) {
      return new CompositeDateValidator(var0, ALL_OPERATOR);
   }

   public static CalendarConstraints.DateValidator anyOf(List<CalendarConstraints.DateValidator> var0) {
      return new CompositeDateValidator(var0, ANY_OPERATOR);
   }

   public int describeContents() {
      return 0;
   }

   @Override
   public boolean equals(Object var1) {
      boolean var2 = true;
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof CompositeDateValidator)) {
         return false;
      } else {
         var1 = var1;
         if (!this.validators.equals(var1.validators) || this.operator.getId() != var1.operator.getId()) {
            var2 = false;
         }

         return var2;
      }
   }

   @Override
   public int hashCode() {
      return this.validators.hashCode();
   }

   @Override
   public boolean isValid(long var1) {
      return this.operator.isValid(this.validators, var1);
   }

   public void writeToParcel(Parcel var1, int var2) {
      var1.writeList(this.validators);
      var1.writeInt(this.operator.getId());
   }

   private interface Operator {
      int getId();

      boolean isValid(List<CalendarConstraints.DateValidator> var1, long var2);
   }
}
