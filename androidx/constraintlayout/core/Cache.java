package androidx.constraintlayout.core;

public class Cache {
   Pools.Pool<ArrayRow> arrayRowPool;
   SolverVariable[] mIndexedVariables;
   Pools.Pool<ArrayRow> optimizedArrayRowPool = new Pools.SimplePool<>(256);
   Pools.Pool<SolverVariable> solverVariablePool;

   public Cache() {
      this.arrayRowPool = new Pools.SimplePool<>(256);
      this.solverVariablePool = new Pools.SimplePool<>(256);
      this.mIndexedVariables = new SolverVariable[32];
   }
}
