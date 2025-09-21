package io.objectbox.android;

import android.content.Context;
import io.objectbox.BoxStore;

public class Admin {
   private int notificationId;

   public Admin(BoxStore var1) {
   }

   public int getNotificationId() {
      return this.notificationId;
   }

   public void setNotificationId(int var1) {
      this.notificationId = var1;
   }

   public boolean start(Context var1) {
      return false;
   }
}
