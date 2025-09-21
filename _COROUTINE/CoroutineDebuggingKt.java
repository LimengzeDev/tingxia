package _COROUTINE

internal final val ARTIFICIAL_FRAME_PACKAGE_NAME: String = "_COROUTINE"

@JvmSynthetic
fun `access$artificialFrame`(var0: java.lang.Throwable, var1: java.lang.String): StackTraceElement {
   return artificialFrame(var0, var1);
}

private fun Throwable.artificialFrame(name: String): StackTraceElement {
   var var3: StackTraceElement = var0.getStackTrace()[0];
   var var2: StringBuilder = new StringBuilder();
   var2.append(ARTIFICIAL_FRAME_PACKAGE_NAME);
   var2.append('.');
   var2.append(var1);
   return new StackTraceElement(var2.toString(), "_", var3.getFileName(), var3.getLineNumber());
}

