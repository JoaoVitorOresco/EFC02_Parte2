public class Mago extends Personagem {
    public Mago(String nome) {
        super(nome, 80);
        this.setAtaqueStrategy(new AtaqueMagico());
    }
}
