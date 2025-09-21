package androidx.fragment.app.strictmode

import androidx.fragment.app.Fragment
import kotlin.jvm.internal.Intrinsics

class SetRetainInstanceUsageViolation internal constructor(fragment: Fragment) : RetainInstanceUsageViolation(
      var1, Intrinsics.stringPlus("Attempting to set retain instance for fragment ", var1)
   ) {
}
