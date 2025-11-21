public class Guerreiro extends Personagem {
    public Guerreiro(String nome) {
        super(nome, 120);
        this.setAtaqueStrategy(new AtaqueFisico());
    }
}
