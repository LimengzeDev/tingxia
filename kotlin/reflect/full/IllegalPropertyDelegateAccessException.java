package kotlin.reflect.full

class IllegalPropertyDelegateAccessException(cause: IllegalAccessException) : Exception(
      "Cannot obtain the delegate of a non-accessible property. Use \"isAccessible = true\" to make the property accessible", var1
   ) {
}
