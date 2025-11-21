import java.util.Objects;

public abstract class Personagem {
    protected String nome;
    protected int vida;
    protected int vidaMaxima;
    protected Ataque ataqueStrategy;
    protected Estado estado;

    public Personagem(String nome, int vidaMaxima) {
        this.nome = nome;
        this.vidaMaxima = vidaMaxima;
        this.vida = vidaMaxima;
        this.estado = new EstadoNormal(this);
    }

    public String getNome() { return nome; }
    public int getVida() { return vida; }
    public boolean estaVivo() { return vida > 0; }

    public void setAtaqueStrategy(Ataque a) { this.ataqueStrategy = a; }
    public Ataque getAtaqueStrategy() { return ataqueStrategy; }

    public Estado getEstado() { return estado; }
    public void setEstado(Estado e) { this.estado = e; }

    public void receberDano(int dano) {
        int mod = estado.modificarDanoRecebido(dano);
        vida -= mod;
        if (vida < 0) vida = 0;
    }

    public int atacar(Personagem alvo) {
        if (ataqueStrategy == null) throw new IllegalStateException("Ataque não definido");
        int danoBase = ataqueStrategy.executar(this, alvo);
        int danoFinal = estado.modificarDanoCausado(danoBase);
        alvo.receberDano(danoFinal);
        return danoFinal;
    }

    public void restaurarVida(int qnt) {
        vida += qnt;
        if (vida > vidaMaxima) vida = vidaMaxima;
    }

    public void aplicarEfeitoPosTurno() {
        estado.aplicarEfeitoPosTurno();
    }

    @Override
    public String toString() {
        return String.format("%s [HP: %d/%d, Estado: %s]", nome, vida, vidaMaxima, estado.getNome());
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Personagem)) return false;
        Personagem that = (Personagem) o;
        return Objects.equals(nome, that.nome);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nome);
    }
}
