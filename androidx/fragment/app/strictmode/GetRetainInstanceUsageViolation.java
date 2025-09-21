package androidx.fragment.app.strictmode

import androidx.fragment.app.Fragment
import kotlin.jvm.internal.Intrinsics

class GetRetainInstanceUsageViolation internal constructor(fragment: Fragment) : RetainInstanceUsageViolation(
      var1, Intrinsics.stringPlus("Attempting to get retain instance for fragment ", var1)
   ) {
}
