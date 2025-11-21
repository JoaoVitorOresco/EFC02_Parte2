public class EstadoEnraivecido extends Estado {
    private final double bonusMultiplicador = 1.25;
    public EstadoEnraivecido(Personagem p, int duracao) { super(p, duracao); }
    @Override public String getNome() { return "Enraivecido (" + duracao + ")"; }

    @Override
    public int modificarDanoCausado(int dano) {
        return (int)Math.round(dano * bonusMultiplicador);
    }
}
