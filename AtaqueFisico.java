import java.util.Random;

public class AtaqueFisico implements Ataque {
    private final Random rnd = new Random();
    @Override
    public int executar(Personagem atacante, Personagem alvo) {
        // dano base físico com pequena variação
        int base = 12 + rnd.nextInt(5); // 12..16
        return base;
    }
}
