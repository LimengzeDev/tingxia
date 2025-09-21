package com.google.android.gms.common.server.response;

import android.os.Parcel;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.Iterator;

public abstract class FastSafeParcelableJsonResponse extends FastJsonResponse implements SafeParcelable {
   public final int describeContents() {
      return 0;
   }

   @Override
   public boolean equals(Object var1) {
      if (var1 == null) {
         return false;
      } else if (this == var1) {
         return true;
      } else if (!this.getClass().isInstance(var1)) {
         return false;
      } else {
         FastJsonResponse var2 = (FastJsonResponse)var1;

         for (FastJsonResponse.Field var3 : this.getFieldMappings().values()) {
            if (this.isFieldSet(var3)) {
               if (!var2.isFieldSet(var3) || !Objects.equal(this.getFieldValue(var3), var2.getFieldValue(var3))) {
                  return false;
               }
            } else if (var2.isFieldSet(var3)) {
               return false;
            }
         }

         return true;
      }
   }

   @Override
   public Object getValueObject(String var1) {
      return null;
   }

   @Override
   public int hashCode() {
      Iterator var2 = this.getFieldMappings().values().iterator();
      int var1 = 0;

      while (var2.hasNext()) {
         FastJsonResponse.Field var3 = (FastJsonResponse.Field)var2.next();
         if (this.isFieldSet(var3)) {
            var1 = var1 * 31 + Preconditions.checkNotNull(this.getFieldValue(var3)).hashCode();
         }
      }

      return var1;
   }

   @Override
   public boolean isPrimitiveFieldSet(String var1) {
      return false;
   }

   public byte[] toByteArray() {
      Parcel var1 = Parcel.obtain();
      this.writeToParcel(var1, 0);
      byte[] var2 = var1.marshall();
      var1.recycle();
      return var2;
   }
}
