public class HUD implements Observador {
    @Override
    public void aoNotificar(String evento) {
        // simples exibição no console
        System.out.println("[HUD] " + evento);
    }
}
