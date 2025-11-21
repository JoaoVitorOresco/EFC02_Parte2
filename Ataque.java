public interface Ataque {
    /**
     * Executa o ataque e retorna o dano bruto antes de modificações de estado.
     */
    int executar(Personagem atacante, Personagem alvo);
}
