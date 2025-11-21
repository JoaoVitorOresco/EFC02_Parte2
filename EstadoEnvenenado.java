public class EstadoEnvenenado extends Estado {
    private final int danoPorTurno = 5;
    public EstadoEnvenenado(Personagem p, int duracao) { super(p, duracao); }
    @Override public String getNome() { return "Envenenado (" + duracao + ")"; }

    @Override
    public void aplicarEfeitoPosTurno() {
        // causa dano por turno
        personagem.receberDano(danoPorTurno);
        super.aplicarEfeitoPosTurno();
    }
}
