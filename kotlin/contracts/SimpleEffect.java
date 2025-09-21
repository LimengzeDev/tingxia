package kotlin.contracts

interface SimpleEffect : Effect {
   public abstract infix fun implies(booleanExpression: Boolean): ConditionalEffect {
   }
}
