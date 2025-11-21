import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Batalha {
    private Personagem p1;
    private Personagem p2;
    private List<Observador> observadores = new ArrayList<>();
    private Random rnd = new Random();

    public Batalha(Personagem p1, Personagem p2) {
        this.p1 = p1;
        this.p2 = p2;
    }

    public void registrarObservador(Observador o) { observadores.add(o); }
    public void removerObservador(Observador o) { observadores.remove(o); }

    private void notificar(String evento) {
        for (Observador o : observadores) o.aoNotificar(evento);
    }

    public Personagem lutar() {
        notificar("BATALHA_INICIO: " + p1.getNome() + " vs " + p2.getNome());
        Personagem vez = (rnd.nextBoolean() ? p1 : p2);
        Personagem outro = (vez == p1 ? p2 : p1);
        notificar("PRIMEIRA_VEZ: " + vez.getNome());

        while (p1.estaVivo() && p2.estaVivo()) {
            // ação da vez
            int dano = vez.atacar(outro);
            notificar(String.format("ATAQUE: %s atacou %s e causou %d de dano",
                    vez.getNome(), outro.getNome(), dano));
            notificar("STATUS: " + p1.toString() + " | " + p2.toString());

            // aplicar efeitos pós-turno (veneno etc.)
            p1.aplicarEfeitoPosTurno();
            p2.aplicarEfeitoPosTurno();

            // checar fim
            if (!outro.estaVivo()) {
                notificar("DERROTA: " + outro.getNome() + " foi derrotado.");
                notificar(vez == p1 ? "VITORIA_JOGADOR: " + vez.getNome() : "VITORIA_INIMIGO: " + vez.getNome());
                return vez;
            }

            // troca de vez
            Personagem tmp = vez;
            vez = outro;
            outro = tmp;
        }
        return null;
    }
}
