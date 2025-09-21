package com.google.firebase.database.snapshot;

import com.google.firebase.database.core.Path;
import com.google.firebase.database.core.utilities.NodeSizeEstimator;
import com.google.firebase.database.core.utilities.Utilities;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Stack;

public class CompoundHash {
   private final List<String> hashes;
   private final List<Path> posts;

   private CompoundHash(List<Path> var1, List<String> var2) {
      if (var1.size() == var2.size() - 1) {
         this.posts = var1;
         this.hashes = var2;
      } else {
         throw new IllegalArgumentException("Number of posts need to be n-1 for n hashes in CompoundHash");
      }
   }

   public static CompoundHash fromNode(Node var0) {
      return fromNode(var0, new CompoundHash.SimpleSizeSplitStrategy(var0));
   }

   public static CompoundHash fromNode(Node var0, CompoundHash.SplitStrategy var1) {
      if (var0.isEmpty()) {
         return new CompoundHash(Collections.emptyList(), Collections.singletonList(""));
      } else {
         CompoundHash.CompoundHashBuilder var2 = new CompoundHash.CompoundHashBuilder(var1);
         processNode(var0, var2);
         var2.finishHashing();
         return new CompoundHash(var2.currentPaths, var2.currentHashes);
      }
   }

   private static void processNode(Node var0, CompoundHash.CompoundHashBuilder var1) {
      if (var0.isLeafNode()) {
         var1.processLeaf((LeafNode<?>)var0);
      } else {
         if (var0.isEmpty()) {
            throw new IllegalArgumentException("Can't calculate hash on empty node!");
         }

         if (!(var0 instanceof ChildrenNode)) {
            StringBuilder var2 = new StringBuilder();
            var2.append("Expected children node, but got: ");
            var2.append(var0);
            throw new IllegalStateException(var2.toString());
         }

         ((ChildrenNode)var0).forEachChild(new ChildrenNode.ChildVisitor(var1) {
            final CompoundHash.CompoundHashBuilder val$state;

            {
               this.val$state = var1;
            }

            @Override
            public void visitChild(ChildKey var1, Node var2) {
               this.val$state.startChild(var1);
               CompoundHash.processNode(var2, this.val$state);
               this.val$state.endChild();
            }
         }, true);
      }
   }

   public List<String> getHashes() {
      return Collections.unmodifiableList(this.hashes);
   }

   public List<Path> getPosts() {
      return Collections.unmodifiableList(this.posts);
   }

   static class CompoundHashBuilder {
      private final List<String> currentHashes;
      private Stack<ChildKey> currentPath;
      private int currentPathDepth;
      private final List<Path> currentPaths;
      private int lastLeafDepth;
      private boolean needsComma;
      private StringBuilder optHashValueBuilder = null;
      private final CompoundHash.SplitStrategy splitStrategy;

      public CompoundHashBuilder(CompoundHash.SplitStrategy var1) {
         this.currentPath = new Stack<>();
         this.lastLeafDepth = -1;
         this.needsComma = true;
         this.currentPaths = new ArrayList<>();
         this.currentHashes = new ArrayList<>();
         this.splitStrategy = var1;
      }

      private void appendKey(StringBuilder var1, ChildKey var2) {
         var1.append(Utilities.stringHashV2Representation(var2.asString()));
      }

      private Path currentPath(int var1) {
         ChildKey[] var3 = new ChildKey[var1];

         for (int var2 = 0; var2 < var1; var2++) {
            var3[var2] = this.currentPath.get(var2);
         }

         return new Path(var3);
      }

      private void endChild() {
         this.currentPathDepth--;
         if (this.buildingRange()) {
            this.optHashValueBuilder.append(")");
         }

         this.needsComma = true;
      }

      private void endRange() {
         Utilities.hardAssert(this.buildingRange(), "Can't end range without starting a range!");

         for (int var1 = 0; var1 < this.currentPathDepth; var1++) {
            this.optHashValueBuilder.append(")");
         }

         this.optHashValueBuilder.append(")");
         Path var3 = this.currentPath(this.lastLeafDepth);
         String var2 = Utilities.sha1HexDigest(this.optHashValueBuilder.toString());
         this.currentHashes.add(var2);
         this.currentPaths.add(var3);
         this.optHashValueBuilder = null;
      }

      private void ensureRange() {
         if (!this.buildingRange()) {
            StringBuilder var1 = new StringBuilder();
            this.optHashValueBuilder = var1;
            var1.append("(");

            for (ChildKey var2 : this.currentPath(this.currentPathDepth)) {
               this.appendKey(this.optHashValueBuilder, var2);
               this.optHashValueBuilder.append(":(");
            }

            this.needsComma = false;
         }
      }

      private void finishHashing() {
         boolean var1;
         if (this.currentPathDepth == 0) {
            var1 = true;
         } else {
            var1 = false;
         }

         Utilities.hardAssert(var1, "Can't finish hashing in the middle processing a child");
         if (this.buildingRange()) {
            this.endRange();
         }

         this.currentHashes.add("");
      }

      private void processLeaf(LeafNode<?> var1) {
         this.ensureRange();
         this.lastLeafDepth = this.currentPathDepth;
         this.optHashValueBuilder.append(var1.getHashRepresentation(Node.HashVersion.V2));
         this.needsComma = true;
         if (this.splitStrategy.shouldSplit(this)) {
            this.endRange();
         }
      }

      private void startChild(ChildKey var1) {
         this.ensureRange();
         if (this.needsComma) {
            this.optHashValueBuilder.append(",");
         }

         this.appendKey(this.optHashValueBuilder, var1);
         this.optHashValueBuilder.append(":(");
         if (this.currentPathDepth == this.currentPath.size()) {
            this.currentPath.add(var1);
         } else {
            this.currentPath.set(this.currentPathDepth, var1);
         }

         this.currentPathDepth++;
         this.needsComma = false;
      }

      public boolean buildingRange() {
         boolean var1;
         if (this.optHashValueBuilder != null) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public int currentHashLength() {
         return this.optHashValueBuilder.length();
      }

      public Path currentPath() {
         return this.currentPath(this.currentPathDepth);
      }
   }

   private static class SimpleSizeSplitStrategy implements CompoundHash.SplitStrategy {
      private final long splitThreshold;

      public SimpleSizeSplitStrategy(Node var1) {
         this.splitThreshold = Math.max(512L, (long)Math.sqrt((double)(NodeSizeEstimator.estimateSerializedNodeSize(var1) * 100L)));
      }

      @Override
      public boolean shouldSplit(CompoundHash.CompoundHashBuilder var1) {
         boolean var2;
         if ((long)var1.currentHashLength() <= this.splitThreshold
            || !var1.currentPath().isEmpty() && var1.currentPath().getBack().equals(ChildKey.getPriorityKey())) {
            var2 = false;
         } else {
            var2 = true;
         }

         return var2;
      }
   }

   public interface SplitStrategy {
      boolean shouldSplit(CompoundHash.CompoundHashBuilder var1);
   }
}
