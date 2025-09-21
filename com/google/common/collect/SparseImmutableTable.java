package com.google.common.collect;

import com.google.errorprone.annotations.Immutable;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Map.Entry;

@ElementTypesAreNonnullByDefault
@Immutable(
   containerOf = {"R", "C", "V"}
)
final class SparseImmutableTable<R, C, V> extends RegularImmutableTable<R, C, V> {
   static final ImmutableTable<Object, Object, Object> EMPTY = new SparseImmutableTable<>(ImmutableList.of(), ImmutableSet.of(), ImmutableSet.of());
   private final int[] cellColumnInRowIndices;
   private final int[] cellRowIndices;
   private final ImmutableMap<C, ImmutableMap<R, V>> columnMap;
   private final ImmutableMap<R, ImmutableMap<C, V>> rowMap;

   SparseImmutableTable(ImmutableList<Table.Cell<R, C, V>> var1, ImmutableSet<R> var2, ImmutableSet<C> var3) {
      ImmutableMap var6 = Maps.indexMap(var2);
      LinkedHashMap var5 = Maps.newLinkedHashMap();
      UnmodifiableIterator var14 = var2.iterator();

      while (var14.hasNext()) {
         var5.put(var14.next(), new LinkedHashMap());
      }

      LinkedHashMap var15 = Maps.newLinkedHashMap();
      UnmodifiableIterator var17 = var3.iterator();

      while (var17.hasNext()) {
         var15.put(var17.next(), new LinkedHashMap());
      }

      int[] var7 = new int[var1.size()];
      int[] var8 = new int[var1.size()];

      for (int var4 = 0; var4 < var1.size(); var4++) {
         Table.Cell var9 = (Table.Cell)var1.get(var4);
         Object var18 = var9.getRowKey();
         Object var10 = var9.getColumnKey();
         Object var22 = var9.getValue();
         Integer var11 = (Integer)var6.get(var18);
         Objects.requireNonNull(var11);
         var7[var4] = var11;
         Map var24 = (Map)var5.get(var18);
         Objects.requireNonNull(var24);
         Map var25 = var24;
         var8[var4] = var25.size();
         this.checkNoDuplicate((R)var18, (C)var10, (V)var25.put(var10, var22), (V)var22);
         var10 = (Map)var15.get(var10);
         Objects.requireNonNull(var10);
         ((Map)var10).put(var18, var22);
      }

      this.cellRowIndices = var7;
      this.cellColumnInRowIndices = var8;
      ImmutableMap.Builder var12 = new ImmutableMap.Builder(var5.size());

      for (Entry var21 : var5.entrySet()) {
         var12.put(var21.getKey(), ImmutableMap.copyOf((Map)var21.getValue()));
      }

      this.rowMap = var12.build();
      ImmutableMap.Builder var13 = new ImmutableMap.Builder(var15.size());

      for (Entry var16 : var15.entrySet()) {
         var13.put(var16.getKey(), ImmutableMap.copyOf((Map)var16.getValue()));
      }

      this.columnMap = var13.build();
   }

   @Override
   public ImmutableMap<C, Map<R, V>> columnMap() {
      return ImmutableMap.copyOf(this.columnMap);
   }

   @Override
   ImmutableTable.SerializedForm createSerializedForm() {
      ImmutableMap var3 = Maps.indexMap(this.columnKeySet());
      int[] var4 = new int[this.cellSet().size()];
      UnmodifiableIterator var2 = this.cellSet().iterator();

      for (int var1 = 0; var2.hasNext(); var1++) {
         Integer var5 = (Integer)var3.get(((Table.Cell)var2.next()).getColumnKey());
         Objects.requireNonNull(var5);
         var4[var1] = var5;
      }

      return ImmutableTable.SerializedForm.create(this, this.cellRowIndices, var4);
   }

   @Override
   Table.Cell<R, C, V> getCell(int var1) {
      int var2 = this.cellRowIndices[var1];
      Entry var3 = this.rowMap.entrySet().asList().get(var2);
      ImmutableMap var4 = (ImmutableMap)var3.getValue();
      var1 = this.cellColumnInRowIndices[var1];
      Entry var6 = (Entry)var4.entrySet().asList().get(var1);
      return cellOf((R)var3.getKey(), (C)var6.getKey(), (V)var6.getValue());
   }

   @Override
   V getValue(int var1) {
      int var2 = this.cellRowIndices[var1];
      ImmutableMap var3 = this.rowMap.values().asList().get(var2);
      var1 = this.cellColumnInRowIndices[var1];
      return (V)var3.values().asList().get(var1);
   }

   @Override
   public ImmutableMap<R, Map<C, V>> rowMap() {
      return ImmutableMap.copyOf(this.rowMap);
   }

   @Override
   public int size() {
      return this.cellRowIndices.length;
   }
}
