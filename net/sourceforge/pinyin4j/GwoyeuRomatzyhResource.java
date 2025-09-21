package net.sourceforge.pinyin4j;

import com.hp.hpl.sparta.Document;
import com.hp.hpl.sparta.ParseException;
import com.hp.hpl.sparta.Parser;
import java.io.FileNotFoundException;
import java.io.IOException;

class GwoyeuRomatzyhResource {
   private Document pinyinToGwoyeuMappingDoc;

   private GwoyeuRomatzyhResource() {
      this.initializeResource();
   }

   static GwoyeuRomatzyhResource getInstance() {
      return GwoyeuRomatzyhResource.GwoyeuRomatzyhSystemResourceHolder.theInstance;
   }

   private void initializeResource() {
      try {
         this.setPinyinToGwoyeuMappingDoc(Parser.parse("", ResourceHelper.getResourceInputStream("/pinyindb/pinyin_gwoyeu_mapping.xml")));
      } catch (FileNotFoundException var2) {
         var2.printStackTrace();
      } catch (IOException var3) {
         var3.printStackTrace();
      } catch (ParseException var4) {
         var4.printStackTrace();
      }
   }

   private void setPinyinToGwoyeuMappingDoc(Document var1) {
      this.pinyinToGwoyeuMappingDoc = var1;
   }

   Document getPinyinToGwoyeuMappingDoc() {
      return this.pinyinToGwoyeuMappingDoc;
   }

   private static class GwoyeuRomatzyhSystemResourceHolder {
      static final GwoyeuRomatzyhResource theInstance = new GwoyeuRomatzyhResource();
   }
}
