public abstract class Estado {
    protected Personagem personagem;
    protected int duracao; // em turnos

    public Estado(Personagem p, int duracao) {
        this.personagem = p;
        this.duracao = duracao;
    }

    public abstract String getNome();

    /**
     * Modifica dano causado (pode reduzir ou aumentar).
     */
    public int modificarDanoCausado(int dano) {
        return dano;
    }

    /**
     * Modifica dano recebido (pode reduzir ou aumentar).
     */
    public int modificarDanoRecebido(int dano) {
        return dano;
    }

    /**
     * Efeito que ocorre no fim do turno (ex: veneno).
     */
    public void aplicarEfeitoPosTurno() {
        if (duracao > 0) duracao--;
        if (duracao == 0) {
            personagem.setEstado(new EstadoNormal(personagem));
        }
    }
}
