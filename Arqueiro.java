public class Arqueiro extends Personagem {
    public Arqueiro(String nome) {
        super(nome, 100);
        this.setAtaqueStrategy(new AtaqueCritico());
    }
}
