import java.util.Random;

public class AtaqueMagico implements Ataque {
    private final Random rnd = new Random();
    @Override
    public int executar(Personagem atacante, Personagem alvo) {
        // dano mágico mais alto, chance de aplicar envenenamento
        int base = 15 + rnd.nextInt(6); // 15..20
        // chance de envenenar o alvo
        if (rnd.nextDouble() < 0.25) {
            alvo.setEstado(new EstadoEnvenenado(alvo, 3)); // 3 turnos de veneno
        }
        return base;
    }
}
