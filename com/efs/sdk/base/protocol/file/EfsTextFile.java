package com.efs.sdk.base.protocol.file;

import android.text.TextUtils;
import com.efs.sdk.base.core.config.a;
import com.efs.sdk.base.core.controller.ControllerCenter;
import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.base.protocol.file.section.AbsSection;
import com.efs.sdk.base.protocol.file.section.JSONSection;
import com.efs.sdk.base.protocol.file.section.KVSection;
import com.efs.sdk.base.protocol.file.section.TextSection;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

public class EfsTextFile extends AbsFileLog {
   private static final String FILE_START = "*** *** *** *** *** *** *** *** *** *** *** *** *** *** *** ***";
   private static final String SECTION_START = "--- --- --- --- --- --- --- --- --- --- --- --- --- --- --- ---";
   private boolean mHasInitLinkInfo;
   private String mLinkID;
   private String mLinkKey;
   private List<AbsSection> sectionList = new ArrayList<>();

   public EfsTextFile(String var1) {
      super(var1);
      this.mLinkKey = null;
      this.mLinkID = null;
      this.mHasInitLinkInfo = false;
   }

   private String changeToStr() {
      StringBuilder var4 = new StringBuilder("*** *** *** *** *** *** *** *** *** *** *** *** *** *** *** ***");
      var4.append("\n");
      Iterator var3 = this.sectionList.iterator();

      for (int var1 = 0; var3.hasNext(); var1++) {
         AbsSection var2 = (AbsSection)var3.next();
         if (var1 > 0) {
            var4.append("--- --- --- --- --- --- --- --- --- --- --- --- --- --- --- ---\n");
         }

         var4.append(var2.changeToStr());
      }

      return var4.toString();
   }

   private void initLinkInfo() {
      if (TextUtils.isEmpty(this.mLinkID) || TextUtils.isEmpty(this.mLinkKey)) {
         if (!this.mHasInitLinkInfo) {
            for (AbsSection var2 : this.sectionList) {
               if (var2 instanceof KVSection) {
                  Map var3 = ((KVSection)var2).getDataMap();
                  if (TextUtils.isEmpty(this.mLinkID) && var3.containsKey("w_frmid")) {
                     this.mLinkID = String.valueOf(var3.get("w_frmid"));
                  }

                  if (TextUtils.isEmpty(this.mLinkKey) && var3.containsKey("w_linkKey")) {
                     this.mLinkKey = String.valueOf(var3.get("w_linkKey"));
                  }
               }
            }

            this.mHasInitLinkInfo = true;
         }
      }
   }

   private void insertCustomInfoSection() {
      KVSection var1 = new KVSection("custom_info");

      for (Entry var3 : ControllerCenter.getGlobalEnvStruct().getPublicParamMap().entrySet()) {
         var1.put((String)var3.getKey(), var3.getValue());
      }

      this.sectionList.add(0, var1);
   }

   public JSONSection createAndAddJSONSection(String var1) {
      JSONSection var2 = new JSONSection(var1);
      this.sectionList.add(var2);
      return var2;
   }

   public KVSection createAndAddKVSection(String var1) {
      KVSection var2 = new KVSection(var1);
      this.sectionList.add(var2);
      return var2;
   }

   public TextSection createAndAddTextSection(String var1) {
      TextSection var2 = new TextSection(var1);
      this.sectionList.add(var2);
      return var2;
   }

   @Override
   public byte[] generate() {
      String var1 = this.changeToStr();
      if (ControllerCenter.getGlobalEnvStruct().isPrintLogDetail()) {
         Log.i("efs.base", var1);
      }

      return var1.getBytes();
   }

   @Override
   public String generateString() {
      return this.changeToStr();
   }

   @Override
   public String getLinkId() {
      this.initLinkInfo();
      return this.mLinkID;
   }

   @Override
   public String getLinkKey() {
      this.initLinkInfo();
      return this.mLinkKey;
   }

   @Override
   public void insertGlobal(a var1) {
      this.insertCustomInfoSection();
      this.sectionList.addAll(0, var1.a(this.getLogType()));
   }
}
