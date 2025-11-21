public class Estatisticas implements Observador {
    private int batalhas = 0;
    private int vitoriasJogador = 0;

    @Override
    public void aoNotificar(String evento) {
        if (evento.startsWith("BATALHA_INICIO")) batalhas++;
        if (evento.startsWith("VITORIA_JOGADOR")) vitoriasJogador++;
        // Could expand to parse more events
    }

    public void imprimirResumo() {
        System.out.println("=== Estatísticas ===");
        System.out.println("Batalhas disputadas: " + batalhas);
        System.out.println("Vitórias do jogador: " + vitoriasJogador);
    }
}
