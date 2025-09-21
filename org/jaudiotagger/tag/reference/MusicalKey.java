package org.jaudiotagger.tag.reference;

import java.util.EnumSet;
import java.util.HashMap;

public enum MusicalKey {
   FLAT,
   MINOR,
   NOTE_A,
   NOTE_B,
   NOTE_C,
   NOTE_D,
   NOTE_E,
   NOTE_F,
   NOTE_G,
   OFF_KEY,
   SHARP;

   private static final MusicalKey[] $VALUES;
   private static final int MAX_KEY_LENGTH = 3;
   private static final HashMap<String, MusicalKey> groundKeyMap = new HashMap<>(values().length);
   private static final HashMap<String, MusicalKey> halfKeyMap;
   private String value;

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      MusicalKey var0 = new MusicalKey("A");
      NOTE_A = var0;
      MusicalKey var7 = new MusicalKey("B");
      NOTE_B = var7;
      MusicalKey var8 = new MusicalKey("C");
      NOTE_C = var8;
      MusicalKey var9 = new MusicalKey("D");
      NOTE_D = var9;
      MusicalKey var6 = new MusicalKey("E");
      NOTE_E = var6;
      MusicalKey var1 = new MusicalKey("F");
      NOTE_F = var1;
      MusicalKey var2 = new MusicalKey("G");
      NOTE_G = var2;
      MusicalKey var3 = new MusicalKey("b");
      FLAT = var3;
      MusicalKey var4 = new MusicalKey("#");
      SHARP = var4;
      MusicalKey var5 = new MusicalKey("m");
      MINOR = var5;
      MusicalKey var10 = new MusicalKey("o");
      OFF_KEY = var10;
      $VALUES = new MusicalKey[]{var0, var7, var8, var9, var6, var1, var2, var3, var4, var5, var10};
      EnumSet var11 = EnumSet.of(var0, var7, var8, var9, var6, var1, var2);

      for (MusicalKey var15 : var11) {
         groundKeyMap.put(var15.getValue(), var15);
      }

      EnumSet var13 = EnumSet.of(FLAT, SHARP, MINOR);
      halfKeyMap = new HashMap<>(values().length);

      for (MusicalKey var14 : var13) {
         halfKeyMap.put(var14.getValue(), var14);
      }
   }

   private MusicalKey(String var3) {
      this.value = var3;
   }

   public static boolean isValid(String var0) {
      if (var0 == null || var0.length() > 3 || var0.length() == 0) {
         return false;
      } else if (var0.length() == 1 && var0.equals(OFF_KEY.getValue())) {
         return true;
      } else if (!groundKeyMap.containsKey(var0.substring(0, 1))) {
         return false;
      } else {
         return (var0.length() == 2 || var0.length() == 3) && !halfKeyMap.containsKey(var0.substring(1, 2))
            ? false
            : var0.length() != 3 || var0.substring(2, 3).equals(MINOR.getValue());
      }
   }

   public String getValue() {
      return this.value;
   }
}
