package com.google.firebase.database.core.utilities;

import com.google.firebase.database.DatabaseException;
import com.google.firebase.database.core.Path;
import com.google.firebase.database.core.ValidationPath;
import com.google.firebase.database.snapshot.ChildKey;
import com.google.firebase.database.snapshot.Node;
import com.google.firebase.database.snapshot.NodeUtilities;
import com.google.firebase.database.snapshot.PriorityUtilities;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.Map.Entry;
import java.util.regex.Pattern;

public class Validation {
   private static final Pattern INVALID_KEY_REGEX = Pattern.compile("[\\[\\]\\.#\\$\\/\\u0000-\\u001F\\u007F]");
   private static final Pattern INVALID_PATH_REGEX = Pattern.compile("[\\[\\]\\.#$]");

   private static boolean isValidKey(String var0) {
      boolean var1;
      if (!var0.equals(".info")
         && INVALID_KEY_REGEX.matcher(var0).find()
         && !var0.equals(ChildKey.getMaxName().asString())
         && !var0.equals(ChildKey.getMinName().asString())) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   private static boolean isValidPathString(String var0) {
      return INVALID_PATH_REGEX.matcher(var0).find() ^ true;
   }

   private static boolean isWritableKey(String var0) {
      boolean var1;
      if (var0 == null
         || var0.length() <= 0
         || !var0.equals(".value") && !var0.equals(".priority") && (var0.startsWith(".") || INVALID_KEY_REGEX.matcher(var0).find())) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   private static boolean isWritablePath(Path var0) {
      ChildKey var2 = var0.getFront();
      boolean var1;
      if (var2 != null && var2.asString().startsWith(".")) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   public static Map<Path, Node> parseAndValidateUpdate(Path var0, Map<String, Object> var1) throws DatabaseException {
      TreeMap var3 = new TreeMap();

      for (Entry var10 : var1.entrySet()) {
         Path var14 = new Path((String)var10.getKey());
         Object var6 = var10.getValue();
         ValidationPath.validateWithObject(var0.child(var14), var6);
         String var11;
         if (!var14.isEmpty()) {
            var11 = var14.getBack().asString();
         } else {
            var11 = "";
         }

         if (var11.equals(".sv") || var11.equals(".value")) {
            StringBuilder var8 = new StringBuilder();
            var8.append("Path '");
            var8.append(var14);
            var8.append("' contains disallowed child name: ");
            var8.append(var11);
            throw new DatabaseException(var8.toString());
         }

         Node var12;
         if (var11.equals(".priority")) {
            var12 = PriorityUtilities.parsePriority(var14, var6);
         } else {
            var12 = NodeUtilities.NodeFromJSON(var6);
         }

         validateWritableObject(var6);
         var3.put(var14, var12);
      }

      var0 = null;

      for (Path var9 : var3.keySet()) {
         boolean var2;
         if (var0 != null && var0.compareTo(var9) >= 0) {
            var2 = false;
         } else {
            var2 = true;
         }

         Utilities.hardAssert(var2);
         if (var0 != null && var0.contains(var9)) {
            StringBuilder var13 = new StringBuilder();
            var13.append("Path '");
            var13.append(var0);
            var13.append("' is an ancestor of '");
            var13.append(var9);
            var13.append("' in an update.");
            throw new DatabaseException(var13.toString());
         }

         var0 = var9;
      }

      return var3;
   }

   private static void validateDoubleValue(double var0) {
      if (Double.isInfinite(var0) || Double.isNaN(var0)) {
         throw new DatabaseException("Invalid value: Value cannot be NaN, Inf or -Inf.");
      }
   }

   public static void validateNullableKey(String var0) throws DatabaseException {
      if (var0 != null && !isValidKey(var0)) {
         StringBuilder var1 = new StringBuilder();
         var1.append("Invalid key: ");
         var1.append(var0);
         var1.append(". Keys must not contain '/', '.', '#', '$', '[', or ']'");
         throw new DatabaseException(var1.toString());
      }
   }

   public static void validatePathString(String var0) throws DatabaseException {
      if (!isValidPathString(var0)) {
         StringBuilder var1 = new StringBuilder();
         var1.append("Invalid Firebase Database path: ");
         var1.append(var0);
         var1.append(". Firebase Database paths must not contain '.', '#', '$', '[', or ']'");
         throw new DatabaseException(var1.toString());
      }
   }

   public static void validateRootPathString(String var0) throws DatabaseException {
      if (var0.startsWith(".info")) {
         validatePathString(var0.substring(5));
      } else if (var0.startsWith("/.info")) {
         validatePathString(var0.substring(6));
      } else {
         validatePathString(var0);
      }
   }

   public static void validateWritableKey(String var0) throws DatabaseException {
      if (!isWritableKey(var0)) {
         StringBuilder var1 = new StringBuilder();
         var1.append("Invalid key: ");
         var1.append(var0);
         var1.append(". Keys must not contain '/', '.', '#', '$', '[', or ']'");
         throw new DatabaseException(var1.toString());
      }
   }

   public static void validateWritableObject(Object var0) {
      if (var0 instanceof Map) {
         var0 = var0;
         if (var0.containsKey(".sv")) {
            return;
         }

         for (Entry var3 : var0.entrySet()) {
            validateWritableKey((String)var3.getKey());
            validateWritableObject(var3.getValue());
         }
      } else if (var0 instanceof List) {
         Iterator var4 = ((List)var0).iterator();

         while (var4.hasNext()) {
            validateWritableObject(var4.next());
         }
      } else if (var0 instanceof Double || var0 instanceof Float) {
         validateDoubleValue((Double)var0);
      }
   }

   public static void validateWritablePath(Path var0) throws DatabaseException {
      if (!isWritablePath(var0)) {
         StringBuilder var1 = new StringBuilder();
         var1.append("Invalid write location: ");
         var1.append(var0.toString());
         throw new DatabaseException(var1.toString());
      }
   }
}
