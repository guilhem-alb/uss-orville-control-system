package orville;

public class PanneauDeControle {
    private static PanneauDeControle instance = new PanneauDeControle();
    private PanneauDeControle() {
    }
    public static PanneauDeControle getInstance() {
        return instance;
    }

    public void goTo() {}
    public void stopFlight() {}
    public void shootAt() {}
    public void printEnergyLevel() {}
}    

