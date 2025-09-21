package com.just.agentweb;

import android.content.Intent;
import android.net.Uri;
import java.util.ArrayList;
import java.util.Arrays;

public final class Action {
   public static final transient int ACTION_CAMERA = 3;
   public static final transient int ACTION_FILE = 2;
   public static final transient int ACTION_PERMISSION = 1;
   public static final transient int ACTION_VIDEO = 4;
   private int mAction;
   private AgentActionFragment.ChooserListener mChooserListener;
   private int mFromIntention;
   private Intent mIntent;
   private AgentActionFragment.PermissionListener mPermissionListener;
   private ArrayList<String> mPermissions = new ArrayList<>();
   private AgentActionFragment.RationaleListener mRationaleListener;
   private Uri mUri;

   public static Action createPermissionsAction(String[] var0) {
      Action var1 = new Action();
      var1.setAction(1);
      var1.setPermissions(new ArrayList<>(Arrays.asList(var0)));
      return var1;
   }

   public int getAction() {
      return this.mAction;
   }

   public AgentActionFragment.ChooserListener getChooserListener() {
      return this.mChooserListener;
   }

   public int getFromIntention() {
      return this.mFromIntention;
   }

   public Intent getIntent() {
      return this.mIntent;
   }

   public AgentActionFragment.PermissionListener getPermissionListener() {
      return this.mPermissionListener;
   }

   public ArrayList<String> getPermissions() {
      return this.mPermissions;
   }

   public AgentActionFragment.RationaleListener getRationaleListener() {
      return this.mRationaleListener;
   }

   public Uri getUri() {
      return this.mUri;
   }

   public void setAction(int var1) {
      this.mAction = var1;
   }

   public void setChooserListener(AgentActionFragment.ChooserListener var1) {
      this.mChooserListener = var1;
   }

   public Action setFromIntention(int var1) {
      this.mFromIntention = var1;
      return this;
   }

   public void setIntent(Intent var1) {
      this.mIntent = var1;
   }

   public void setPermissionListener(AgentActionFragment.PermissionListener var1) {
      this.mPermissionListener = var1;
   }

   public void setPermissions(ArrayList<String> var1) {
      this.mPermissions = var1;
   }

   public void setPermissions(String[] var1) {
      this.mPermissions = new ArrayList<>(Arrays.asList(var1));
   }

   public void setRationaleListener(AgentActionFragment.RationaleListener var1) {
      this.mRationaleListener = var1;
   }

   public void setUri(Uri var1) {
      this.mUri = var1;
   }
}
