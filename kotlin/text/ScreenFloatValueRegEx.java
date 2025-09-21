package kotlin.text

private object ScreenFloatValueRegEx private constructor() {
   @JvmStatic
   public ScreenFloatValueRegEx INSTANCE = new ScreenFloatValueRegEx();

   public final val value: Regex

   @JvmStatic
   fun {
      var var0: StringBuilder = new StringBuilder();
      var0.append('(');
      var0.append("(\\p{Digit}+)");
      var0.append("(\\.)?(");
      var0.append("(\\p{Digit}+)");
      var0.append("?)(");
      var0.append("[eE][+-]?(\\p{Digit}+)");
      var0.append(")?)|(\\.(");
      var0.append("(\\p{Digit}+)");
      var0.append(")(");
      var0.append("[eE][+-]?(\\p{Digit}+)");
      var0.append(")?)|((");
      var0.append("(0[xX](\\p{XDigit}+)(\\.)?)|(0[xX](\\p{XDigit}+)?(\\.)(\\p{XDigit}+))");
      var0.append(")[pP][+-]?");
      var0.append("(\\p{Digit}+)");
      var0.append(')');
      var var2: java.lang.String = var0.toString();
      var var1: StringBuilder = new StringBuilder();
      var1.append("[\\x00-\\x20]*[+-]?(NaN|Infinity|((");
      var1.append(var2);
      var1.append(")[fFdD]?))[\\x00-\\x20]*");
      value = new Regex(var1.toString());
   }

}
