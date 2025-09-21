package org.jaudiotagger.audio.asf.data;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;
import org.jaudiotagger.audio.asf.util.Utils;
import org.jaudiotagger.logging.ErrorMessage;

public class LanguageList extends Chunk {
   private final List<String> languages = new ArrayList<>();

   public LanguageList() {
      super(GUID.GUID_LANGUAGE_LIST, 0L, BigInteger.ZERO);
   }

   public LanguageList(long var1, BigInteger var3) {
      super(GUID.GUID_LANGUAGE_LIST, var1, var3);
   }

   public void addLanguage(String var1) {
      if (var1.length() < 127) {
         if (!this.languages.contains(var1)) {
            this.languages.add(var1);
         }
      } else {
         throw new IllegalArgumentException(ErrorMessage.WMA_LENGTH_OF_LANGUAGE_IS_TOO_LARGE.getMsg(var1.length() * 2 + 2));
      }
   }

   public String getLanguage(int var1) {
      return this.languages.get(var1);
   }

   public int getLanguageCount() {
      return this.languages.size();
   }

   public List<String> getLanguages() {
      return new ArrayList<>(this.languages);
   }

   @Override
   public String prettyPrint(String var1) {
      StringBuilder var3 = new StringBuilder(super.prettyPrint(var1));

      for (int var2 = 0; var2 < this.getLanguageCount(); var2++) {
         var3.append(var1);
         var3.append("  |-> ");
         var3.append(var2);
         var3.append(" : ");
         var3.append(this.getLanguage(var2));
         var3.append(Utils.LINE_SEPARATOR);
      }

      return var3.toString();
   }

   public void removeLanguage(int var1) {
      this.languages.remove(var1);
   }
}
