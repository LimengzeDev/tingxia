package com.google.firebase.database.core.persistence;

import com.google.firebase.database.core.CompoundWrite;
import com.google.firebase.database.core.Path;
import com.google.firebase.database.core.UserWriteRecord;
import com.google.firebase.database.snapshot.ChildKey;
import com.google.firebase.database.snapshot.Node;
import java.util.List;
import java.util.Set;

public interface PersistenceStorageEngine {
   void beginTransaction();

   void close();

   void deleteTrackedQuery(long var1);

   void endTransaction();

   List<TrackedQuery> loadTrackedQueries();

   Set<ChildKey> loadTrackedQueryKeys(long var1);

   Set<ChildKey> loadTrackedQueryKeys(Set<Long> var1);

   List<UserWriteRecord> loadUserWrites();

   void mergeIntoServerCache(Path var1, CompoundWrite var2);

   void mergeIntoServerCache(Path var1, Node var2);

   void overwriteServerCache(Path var1, Node var2);

   void pruneCache(Path var1, PruneForest var2);

   void removeAllUserWrites();

   void removeUserWrite(long var1);

   void resetPreviouslyActiveTrackedQueries(long var1);

   void saveTrackedQuery(TrackedQuery var1);

   void saveTrackedQueryKeys(long var1, Set<ChildKey> var3);

   void saveUserMerge(Path var1, CompoundWrite var2, long var3);

   void saveUserOverwrite(Path var1, Node var2, long var3);

   Node serverCache(Path var1);

   long serverCacheEstimatedSizeInBytes();

   void setTransactionSuccessful();

   void updateTrackedQueryKeys(long var1, Set<ChildKey> var3, Set<ChildKey> var4);
}
