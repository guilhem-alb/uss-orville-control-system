package orville;

import orville.espace.ObjetSpatial;
import orville.geometry.Vecteur3D;
import orville.vaisseau.Vaisseau;
import orville.vaisseau.systemes.gestionnaires.GestionnaireTir;

public class PanneauDeControle {
    private Vaisseau ship;
    private GestionnaireTir shooter;
    private static PanneauDeControle instance = new PanneauDeControle();
    private PanneauDeControle() {
    }
    public static PanneauDeControle getInstance() {
        return instance;
    }
    public void setShip(Vaisseau ship) {
       this.ship = ship;
    }

    public void setShooter(GestionnaireTir shooter) {
       this.shooter = shooter;
    }

    public void goTo(Vecteur3D destination) {
        if (ship ==null)
           throw new IllegalStateException("absence de vaisseau");
        ship.getNavSystem().applyPlan(destination);
    }

    public void stopFlight() {}
    public void shootAt(ObjetSpatial target) {
        if (shooter ==null)
             throw new IllegalStateException("GestionnaireTir non initialisé");
        shooter.destroyObject(target);
    }
    public void printEnergyLevel() {}
} 
