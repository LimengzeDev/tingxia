package org.litepal.parser;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import org.litepal.exceptions.InvalidAttributesException;
import org.litepal.util.BaseUtility;
import org.litepal.util.SharedUtil;

public final class LitePalAttr {
   private static LitePalAttr litePalAttr;
   private String cases;
   private List<String> classNames;
   private String dbName;
   private String extraKeyName;
   private String storage;
   private int version;

   private LitePalAttr() {
   }

   public static void clearInstance() {
      litePalAttr = null;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static LitePalAttr getInstance() {
      if (litePalAttr == null) {
         Class<LitePalAttr> var0 = LitePalAttr.class;
         synchronized (var0){} // $VF: monitorenter 

         Throwable var10000;
         label108: {
            try {
               if (litePalAttr == null) {
                  LitePalAttr var1 = new LitePalAttr();
                  litePalAttr = var1;
                  loadLitePalXMLConfiguration();
               }
            } catch (Throwable var13) {
               var10000 = var13;
               boolean var10001 = false;
               break label108;
            }

            label105:
            try {
               // $VF: monitorexit
               return litePalAttr;
            } catch (Throwable var12) {
               var10000 = var12;
               boolean var15 = false;
               break label105;
            }
         }

         while (true) {
            Throwable var14 = var10000;

            try {
               // $VF: monitorexit
               throw var14;
            } catch (Throwable var11) {
               var10000 = var11;
               boolean var16 = false;
               continue;
            }
         }
      } else {
         return litePalAttr;
      }
   }

   private static void loadLitePalXMLConfiguration() {
      if (BaseUtility.isLitePalXMLExists()) {
         LitePalConfig var0 = LitePalParser.parseLitePalConfiguration();
         litePalAttr.setDbName(var0.getDbName());
         litePalAttr.setVersion(var0.getVersion());
         litePalAttr.setClassNames(var0.getClassNames());
         litePalAttr.setCases(var0.getCases());
         litePalAttr.setStorage(var0.getStorage());
      }
   }

   public void addClassName(String var1) {
      this.getClassNames().add(var1);
   }

   public void checkSelfValid() {
      if (TextUtils.isEmpty(this.dbName)) {
         loadLitePalXMLConfiguration();
         if (TextUtils.isEmpty(this.dbName)) {
            throw new InvalidAttributesException("dbname is empty or not defined in litepal.xml file, or your litepal.xml file is missing.");
         }
      }

      if (!this.dbName.endsWith(".db")) {
         StringBuilder var2 = new StringBuilder();
         var2.append(this.dbName);
         var2.append(".db");
         this.dbName = var2.toString();
      }

      int var1 = this.version;
      if (var1 >= 1) {
         if (var1 >= SharedUtil.getLastVersion(this.extraKeyName)) {
            if (TextUtils.isEmpty(this.cases)) {
               this.cases = "lower";
            } else if (!this.cases.equals("upper") && !this.cases.equals("lower") && !this.cases.equals("keep")) {
               StringBuilder var3 = new StringBuilder();
               var3.append(this.cases);
               var3.append(" is an invalid value for <cases></cases>");
               throw new InvalidAttributesException(var3.toString());
            }
         } else {
            throw new InvalidAttributesException("the version in litepal.xml is earlier than the current version");
         }
      } else {
         throw new InvalidAttributesException("the version of database can not be less than 1");
      }
   }

   public String getCases() {
      return this.cases;
   }

   public List<String> getClassNames() {
      List var1 = this.classNames;
      if (var1 == null) {
         ArrayList var2 = new ArrayList();
         this.classNames = var2;
         var2.add("org.litepal.model.Table_Schema");
      } else if (var1.isEmpty()) {
         this.classNames.add("org.litepal.model.Table_Schema");
      }

      return this.classNames;
   }

   public String getDbName() {
      return this.dbName;
   }

   public String getExtraKeyName() {
      return this.extraKeyName;
   }

   public String getStorage() {
      return this.storage;
   }

   public int getVersion() {
      return this.version;
   }

   public void setCases(String var1) {
      this.cases = var1;
   }

   public void setClassNames(List<String> var1) {
      this.classNames = var1;
   }

   public void setDbName(String var1) {
      this.dbName = var1;
   }

   public void setExtraKeyName(String var1) {
      this.extraKeyName = var1;
   }

   public void setStorage(String var1) {
      this.storage = var1;
   }

   public void setVersion(int var1) {
      this.version = var1;
   }
}
