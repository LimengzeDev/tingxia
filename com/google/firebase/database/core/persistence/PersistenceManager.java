package com.google.firebase.database.core.persistence;

import com.google.firebase.database.core.CompoundWrite;
import com.google.firebase.database.core.Path;
import com.google.firebase.database.core.UserWriteRecord;
import com.google.firebase.database.core.view.CacheNode;
import com.google.firebase.database.core.view.QuerySpec;
import com.google.firebase.database.snapshot.ChildKey;
import com.google.firebase.database.snapshot.Node;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;

public interface PersistenceManager {
   void applyUserWriteToServerCache(Path var1, CompoundWrite var2);

   void applyUserWriteToServerCache(Path var1, Node var2);

   List<UserWriteRecord> loadUserWrites();

   void removeAllUserWrites();

   void removeUserWrite(long var1);

   <T> T runInTransaction(Callable<T> var1);

   void saveUserMerge(Path var1, CompoundWrite var2, long var3);

   void saveUserOverwrite(Path var1, Node var2, long var3);

   CacheNode serverCache(QuerySpec var1);

   void setQueryActive(QuerySpec var1);

   void setQueryComplete(QuerySpec var1);

   void setQueryInactive(QuerySpec var1);

   void setTrackedQueryKeys(QuerySpec var1, Set<ChildKey> var2);

   void updateServerCache(Path var1, CompoundWrite var2);

   void updateServerCache(QuerySpec var1, Node var2);

   void updateTrackedQueryKeys(QuerySpec var1, Set<ChildKey> var2, Set<ChildKey> var3);
}
