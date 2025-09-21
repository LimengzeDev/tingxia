package androidx.core.os;

import android.os.LocaleList;
import java.util.Locale;

final class LocaleListPlatformWrapper implements LocaleListInterface {
   private final LocaleList mLocaleList;

   LocaleListPlatformWrapper(LocaleList var1) {
      this.mLocaleList = var1;
   }

   @Override
   public boolean equals(Object var1) {
      return this.mLocaleList.equals(((LocaleListInterface)var1).getLocaleList());
   }

   @Override
   public Locale get(int var1) {
      return this.mLocaleList.get(var1);
   }

   @Override
   public Locale getFirstMatch(String[] var1) {
      return this.mLocaleList.getFirstMatch(var1);
   }

   @Override
   public Object getLocaleList() {
      return this.mLocaleList;
   }

   @Override
   public int hashCode() {
      return this.mLocaleList.hashCode();
   }

   @Override
   public int indexOf(Locale var1) {
      return this.mLocaleList.indexOf(var1);
   }

   @Override
   public boolean isEmpty() {
      return this.mLocaleList.isEmpty();
   }

   @Override
   public int size() {
      return this.mLocaleList.size();
   }

   @Override
   public String toLanguageTags() {
      return this.mLocaleList.toLanguageTags();
   }

   @Override
   public String toString() {
      return this.mLocaleList.toString();
   }
}
