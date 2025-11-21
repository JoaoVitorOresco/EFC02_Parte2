public class EstadoNormal extends Estado {
    public EstadoNormal(Personagem p) { super(p, 0); }
    @Override public String getNome() { return "Normal"; }
}
