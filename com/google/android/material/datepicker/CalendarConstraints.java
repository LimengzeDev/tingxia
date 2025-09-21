package com.google.android.material.datepicker;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable.Creator;
import androidx.core.util.ObjectsCompat;
import java.util.Arrays;

public final class CalendarConstraints implements Parcelable {
   public static final Creator<CalendarConstraints> CREATOR = new Creator<CalendarConstraints>() {
      public CalendarConstraints createFromParcel(Parcel var1) {
         Month var4 = (Month)var1.readParcelable(Month.class.getClassLoader());
         Month var2 = (Month)var1.readParcelable(Month.class.getClassLoader());
         Month var3 = (Month)var1.readParcelable(Month.class.getClassLoader());
         return new CalendarConstraints(
            var4, var2, (CalendarConstraints.DateValidator)var1.readParcelable(CalendarConstraints.DateValidator.class.getClassLoader()), var3
         );
      }

      public CalendarConstraints[] newArray(int var1) {
         return new CalendarConstraints[var1];
      }
   };
   private final Month end;
   private final int monthSpan;
   private Month openAt;
   private final Month start;
   private final CalendarConstraints.DateValidator validator;
   private final int yearSpan;

   private CalendarConstraints(Month var1, Month var2, CalendarConstraints.DateValidator var3, Month var4) {
      this.start = var1;
      this.end = var2;
      this.openAt = var4;
      this.validator = var3;
      if (var4 != null && var1.compareTo(var4) > 0) {
         throw new IllegalArgumentException("start Month cannot be after current Month");
      } else if (var4 != null && var4.compareTo(var2) > 0) {
         throw new IllegalArgumentException("current Month cannot be after end Month");
      } else {
         this.monthSpan = var1.monthsUntil(var2) + 1;
         this.yearSpan = var2.year - var1.year + 1;
      }
   }

   Month clamp(Month var1) {
      if (var1.compareTo(this.start) < 0) {
         return this.start;
      } else {
         Month var2 = var1;
         if (var1.compareTo(this.end) > 0) {
            var2 = this.end;
         }

         return var2;
      }
   }

   public int describeContents() {
      return 0;
   }

   @Override
   public boolean equals(Object var1) {
      boolean var2 = true;
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof CalendarConstraints)) {
         return false;
      } else {
         var1 = var1;
         if (!this.start.equals(var1.start)
            || !this.end.equals(var1.end)
            || !ObjectsCompat.equals(this.openAt, var1.openAt)
            || !this.validator.equals(var1.validator)) {
            var2 = false;
         }

         return var2;
      }
   }

   public CalendarConstraints.DateValidator getDateValidator() {
      return this.validator;
   }

   Month getEnd() {
      return this.end;
   }

   int getMonthSpan() {
      return this.monthSpan;
   }

   Month getOpenAt() {
      return this.openAt;
   }

   Month getStart() {
      return this.start;
   }

   int getYearSpan() {
      return this.yearSpan;
   }

   @Override
   public int hashCode() {
      return Arrays.hashCode(new Object[]{this.start, this.end, this.openAt, this.validator});
   }

   boolean isWithinBounds(long var1) {
      Month var4 = this.start;
      boolean var3 = true;
      if (var4.getDay(1) <= var1) {
         var4 = this.end;
         if (var1 <= var4.getDay(var4.daysInMonth)) {
            return var3;
         }
      }

      return false;
   }

   void setOpenAt(Month var1) {
      this.openAt = var1;
   }

   public void writeToParcel(Parcel var1, int var2) {
      var1.writeParcelable(this.start, 0);
      var1.writeParcelable(this.end, 0);
      var1.writeParcelable(this.openAt, 0);
      var1.writeParcelable(this.validator, 0);
   }

   public static final class Builder {
      private static final String DEEP_COPY_VALIDATOR_KEY = "DEEP_COPY_VALIDATOR_KEY";
      static final long DEFAULT_END = UtcDates.canonicalYearMonthDay(Month.create(2100, 11).timeInMillis);
      static final long DEFAULT_START = UtcDates.canonicalYearMonthDay(Month.create(1900, 0).timeInMillis);
      private long end;
      private Long openAt;
      private long start = DEFAULT_START;
      private CalendarConstraints.DateValidator validator;

      public Builder() {
         this.end = DEFAULT_END;
         this.validator = DateValidatorPointForward.from(Long.MIN_VALUE);
      }

      Builder(CalendarConstraints var1) {
         this.end = DEFAULT_END;
         this.validator = DateValidatorPointForward.from(Long.MIN_VALUE);
         this.start = var1.start.timeInMillis;
         this.end = var1.end.timeInMillis;
         this.openAt = var1.openAt.timeInMillis;
         this.validator = var1.validator;
      }

      public CalendarConstraints build() {
         Bundle var1 = new Bundle();
         var1.putParcelable("DEEP_COPY_VALIDATOR_KEY", this.validator);
         Month var2 = Month.create(this.start);
         Month var3 = Month.create(this.end);
         CalendarConstraints.DateValidator var4 = (CalendarConstraints.DateValidator)var1.getParcelable("DEEP_COPY_VALIDATOR_KEY");
         Long var5 = this.openAt;
         Month var6;
         if (var5 == null) {
            var6 = null;
         } else {
            var6 = Month.create(var5);
         }

         return new CalendarConstraints(var2, var3, var4, var6);
      }

      public CalendarConstraints.Builder setEnd(long var1) {
         this.end = var1;
         return this;
      }

      public CalendarConstraints.Builder setOpenAt(long var1) {
         this.openAt = var1;
         return this;
      }

      public CalendarConstraints.Builder setStart(long var1) {
         this.start = var1;
         return this;
      }

      public CalendarConstraints.Builder setValidator(CalendarConstraints.DateValidator var1) {
         this.validator = var1;
         return this;
      }
   }

   public interface DateValidator extends Parcelable {
      boolean isValid(long var1);
   }
}
