package orville.vaisseau;

import orville.espace.ObjetSpatial;
import orville.geometry.Vecteur3D;
import orville.vaisseau.systemes.gestionnaires.GestionnaireTir;
import orville.vaisseau.systemes.navigation.SystemeNavigation;

public class PanneauDeControle {
    private final SystemeNavigation navSystem;
    private final GestionnaireTir shooter;

    public PanneauDeControle(SystemeNavigation navSystem, GestionnaireTir shooter) {
        this.navSystem = navSystem;
        this.shooter = shooter;
    }

    public void goTo(Vecteur3D destination) {
        navSystem.applyPlan(destination);
    }

    public void stopFlight() {
        navSystem.stopPlan();
    }

    public void shootAt(ObjetSpatial target) {
        shooter.destroyObject(target);
    }
}    

