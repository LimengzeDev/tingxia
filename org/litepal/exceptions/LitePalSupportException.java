package org.litepal.exceptions;

public class LitePalSupportException extends DataSupportException {
   public static final String ID_TYPE_INVALID_EXCEPTION = "id type is not supported. Only int or long is acceptable for id";
   public static final String INSTANTIATION_EXCEPTION = " needs a default constructor.";
   public static final String MODEL_IS_NOT_AN_INSTANCE_OF_LITE_PAL_SUPPORT = " should be inherited from LitePalSupport";
   public static final String SAVE_FAILED = "Save current model failed.";
   public static final String UPDATE_CONDITIONS_EXCEPTION = "The parameters in conditions are incorrect.";
   public static final String WRONG_FIELD_TYPE_FOR_ASSOCIATIONS = "The field to declare many2one or many2many associations should be List or Set.";
   private static final long serialVersionUID = 1L;

   public LitePalSupportException(String var1) {
      super(var1);
   }

   public LitePalSupportException(String var1, Throwable var2) {
      super(var1, var2);
   }

   public static String noSuchFieldExceptioin(String var0, String var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append("The ");
      var2.append(var1);
      var2.append(" field in ");
      var2.append(var0);
      var2.append(" class is necessary which does not exist.");
      return var2.toString();
   }

   public static String noSuchMethodException(String var0, String var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append("The ");
      var2.append(var1);
      var2.append(" method in ");
      var2.append(var0);
      var2.append(" class is necessary which does not exist.");
      return var2.toString();
   }
}
