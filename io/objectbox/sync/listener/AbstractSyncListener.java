package io.objectbox.sync.listener;

import io.objectbox.sync.SyncChange;

public abstract class AbstractSyncListener implements SyncListener {
   @Override
   public void onDisconnected() {
   }

   @Override
   public void onLoggedIn() {
   }

   @Override
   public void onLoginFailed(long var1) {
   }

   @Override
   public void onServerTimeUpdate(long var1) {
   }

   @Override
   public void onSyncChanges(SyncChange[] var1) {
   }

   @Override
   public void onUpdatesCompleted() {
   }
}
