package kotlin.text

interface MatchNamedGroupCollection : MatchGroupCollection {
   public abstract operator fun get(name: String): MatchGroup? {
   }
}
