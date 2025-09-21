package androidx.fragment.app.strictmode

import androidx.fragment.app.Fragment
import kotlin.jvm.internal.Intrinsics

class GetTargetFragmentRequestCodeUsageViolation internal constructor(fragment: Fragment) : TargetFragmentUsageViolation(
      var1, Intrinsics.stringPlus("Attempting to get target request code from fragment ", var1)
   ) {
}
