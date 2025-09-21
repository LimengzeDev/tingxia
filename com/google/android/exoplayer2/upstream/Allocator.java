package com.google.android.exoplayer2.upstream;

import com.google.android.exoplayer2.upstream.Allocator.AllocationNode;

public interface Allocator {
   Allocation allocate();

   int getIndividualAllocationLength();

   int getTotalBytesAllocated();

   void release(Allocation var1);

   void release(AllocationNode var1);

   void trim();
}
