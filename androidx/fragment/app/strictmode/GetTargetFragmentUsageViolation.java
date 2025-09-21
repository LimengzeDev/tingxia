package androidx.fragment.app.strictmode

import androidx.fragment.app.Fragment
import kotlin.jvm.internal.Intrinsics

class GetTargetFragmentUsageViolation internal constructor(fragment: Fragment) : TargetFragmentUsageViolation(
      var1, Intrinsics.stringPlus("Attempting to get target fragment from fragment ", var1)
   ) {
}
