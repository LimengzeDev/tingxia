package org.jaudiotagger.audio.asf.data;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collection;
import org.jaudiotagger.audio.asf.util.Utils;

public class EncryptionChunk extends Chunk {
   private String keyID;
   private String licenseURL;
   private String protectionType;
   private String secretData;
   private final ArrayList<String> strings = new ArrayList<>();

   public EncryptionChunk(BigInteger var1) {
      super(GUID.GUID_CONTENT_ENCRYPTION, var1);
      this.secretData = "";
      this.protectionType = "";
      this.keyID = "";
      this.licenseURL = "";
   }

   public void addString(String var1) {
      this.strings.add(var1);
   }

   public String getKeyID() {
      return this.keyID;
   }

   public String getLicenseURL() {
      return this.licenseURL;
   }

   public String getProtectionType() {
      return this.protectionType;
   }

   public String getSecretData() {
      return this.secretData;
   }

   public Collection<String> getStrings() {
      return new ArrayList<>(this.strings);
   }

   @Override
   public String prettyPrint(String var1) {
      StringBuilder var2 = new StringBuilder(super.prettyPrint(var1));
      StringBuilder var3 = new StringBuilder();
      var3.append(Utils.LINE_SEPARATOR);
      var3.append(var1);
      var3.append(" Encryption:");
      var3.append(Utils.LINE_SEPARATOR);
      var2.insert(0, var3.toString());
      var2.append(var1);
      var2.append("\t|->keyID ");
      var2.append(this.keyID);
      var2.append(Utils.LINE_SEPARATOR);
      var2.append(var1);
      var2.append("\t|->secretData ");
      var2.append(this.secretData);
      var2.append(Utils.LINE_SEPARATOR);
      var2.append(var1);
      var2.append("\t|->protectionType ");
      var2.append(this.protectionType);
      var2.append(Utils.LINE_SEPARATOR);
      var2.append(var1);
      var2.append("\t|->licenseURL ");
      var2.append(this.licenseURL);
      var2.append(Utils.LINE_SEPARATOR);
      this.strings.iterator();

      for (String var4 : this.strings) {
         var2.append(var1);
         var2.append("   |->");
         var2.append(var4);
         var2.append(Utils.LINE_SEPARATOR);
      }

      return var2.toString();
   }

   public void setKeyID(String var1) {
      this.keyID = var1;
   }

   public void setLicenseURL(String var1) {
      this.licenseURL = var1;
   }

   public void setProtectionType(String var1) {
      this.protectionType = var1;
   }

   public void setSecretData(String var1) {
      this.secretData = var1;
   }
}
