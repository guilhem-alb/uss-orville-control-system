package orville.vaisseau.systemes.navigation;

import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

import orville.espace.Espace;
import orville.espace.ObjetAvecDistance;
import orville.espace.ObjetSpatial;
import orville.geometry.Vecteur3D;
import orville.vaisseau.Vaisseau;
import orville.vaisseau.systemes.gestionnaires.GestionnaireDeplacement;
import orville.vaisseau.systemes.gestionnaires.GestionnaireDetection;
import orville.vaisseau.systemes.gestionnaires.GestionnaireEnergie;
import orville.vaisseau.systemes.gestionnaires.GestionnaireTir;

public class SystemeNavigation {
    private final static double CRITICAL_DISTANCE_THRESHOLD = 10000;
    private final GestionnaireDetection detector;
    private final GestionnaireDeplacement shipMover;
    private final GestionnaireTir shooter;
    private final GestionnaireEnergie energySystem;
    private final Vaisseau ship;

    public SystemeNavigation(GestionnaireDetection detector,
                             GestionnaireDeplacement shipMover,
                             GestionnaireTir shooter,
                             GestionnaireEnergie energySystem,
                             Vaisseau ship
    ) {
        this.detector = detector;
        this.shipMover = shipMover;
        this.shooter = shooter;
        this.energySystem = energySystem;
        this.ship = ship;
    }

    private List<ObjetSpatial> filterDangerousObjects(List<ObjetAvecDistance> objects) {
        List<ObjetSpatial> dangerousObjects = new ArrayList<>();
        for (ObjetAvecDistance o : objects) {
            if (o.distance < CRITICAL_DISTANCE_THRESHOLD) {
                dangerousObjects.add(o.object);
            }
        }

        return dangerousObjects;
    }

    public void update() {
        List<ObjetSpatial> dangerousObjects = filterDangerousObjects(detector.detectObjects());


        if (!dangerousObjects.isEmpty()) {
            // Strategie d'evittement
        }
        else {
            // Mouvement normal
        }
    }

    private class PlanificateurItinéraire {
        private final List<Triplet> itinerary;
        private ListIterator<Triplet> currentSegment;

        public PlanificateurItinéraire(Vecteur3D destination) {

        }

        private void computeItinerary(Vecteur3D destination) {
            Vecteur3D currentPos = Espace.getInstance().getShipCoordinates();
            
        }   

        public Triplet getNextSegment() {
            if (currentSegment.hasNext())
                return currentSegment.next();
            return null;
        }
    } 
}
