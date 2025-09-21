package net.sourceforge.pinyin4j;

import com.hp.hpl.sparta.Document;
import com.hp.hpl.sparta.ParseException;
import com.hp.hpl.sparta.Parser;
import java.io.FileNotFoundException;
import java.io.IOException;

class PinyinRomanizationResource {
   private Document pinyinMappingDoc;

   private PinyinRomanizationResource() {
      this.initializeResource();
   }

   static PinyinRomanizationResource getInstance() {
      return PinyinRomanizationResource.PinyinRomanizationSystemResourceHolder.theInstance;
   }

   private void initializeResource() {
      try {
         this.setPinyinMappingDoc(Parser.parse("", ResourceHelper.getResourceInputStream("/pinyindb/pinyin_mapping.xml")));
      } catch (FileNotFoundException var2) {
         var2.printStackTrace();
      } catch (IOException var3) {
         var3.printStackTrace();
      } catch (ParseException var4) {
         var4.printStackTrace();
      }
   }

   private void setPinyinMappingDoc(Document var1) {
      this.pinyinMappingDoc = var1;
   }

   Document getPinyinMappingDoc() {
      return this.pinyinMappingDoc;
   }

   private static class PinyinRomanizationSystemResourceHolder {
      static final PinyinRomanizationResource theInstance = new PinyinRomanizationResource();
   }
}
