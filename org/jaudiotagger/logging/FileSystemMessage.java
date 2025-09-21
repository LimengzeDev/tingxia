package org.jaudiotagger.logging;

public enum FileSystemMessage {
   ACCESS_IS_DENIED;

   private static final FileSystemMessage[] $VALUES;
   String msg;

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      FileSystemMessage var0 = new FileSystemMessage("Access is denied");
      ACCESS_IS_DENIED = var0;
      $VALUES = new FileSystemMessage[]{var0};
   }

   private FileSystemMessage(String var3) {
      this.msg = var3;
   }

   public String getMsg() {
      return this.msg;
   }
}
