import java.util.Random;

public class AtaqueCritico implements Ataque {
    private final Random rnd = new Random();
    @Override
    public int executar(Personagem atacante, Personagem alvo) {
        int base = 10 + rnd.nextInt(8); // 10..17
        if (rnd.nextDouble() < 0.3) { // 30% crítico
            return base * 2;
        }
        return base;
    }
}
