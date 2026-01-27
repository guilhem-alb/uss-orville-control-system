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
    private final GestionnaireEnergie energySystem;
    private final Vaisseau ship;

    private PlanificateurItineraire planifier;
    private Triplet currSegment = null;
    private Vecteur3D destination;

    private final GestionnaireCollision collisionHandler;

    public SystemeNavigation(GestionnaireDetection detector,
                             GestionnaireDeplacement shipMover,
                             GestionnaireTir shooter,
                             GestionnaireEnergie energySystem,
                             Vaisseau ship
    ) {
        this.detector = detector;
        this.shipMover = shipMover;
        this.energySystem = energySystem;
        this.ship = ship;
        this.collisionHandler = new GestionnaireCollision(shooter, shipMover);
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

    private void setItinerary(boolean lowEnergySpeeds) {
        this.planifier = new PlanificateurItineraire(this.destination, lowEnergySpeeds);
    }

    public void applyPlan(Vecteur3D destination) {
        this.destination = destination;
        setItinerary(false);
    }

    public void update() {
        List<ObjetSpatial> dangerousObjects = filterDangerousObjects(detector.detectObjects());


        if (!dangerousObjects.isEmpty()) {
           collisionHandler.handleCollisions(dangerousObjects);
        }
        else {
            if (!(currSegment == null)) {
                if (ship.getCoordinates().equals(currSegment.getC())) {
                    currSegment = planifier.getNextSegment();
                    shipMover.applyPlan(currSegment);
                }
            }
            shipMover.updatePropulsors();
        }

        boolean previousEnergyMode = energySystem.criticalMode();
        energySystem.update();
        if (energySystem.criticalMode() != previousEnergyMode) {
            this.setItinerary(previousEnergyMode);
        }
    }

    /** Classe utilisée pour déléguer le calcul d'itinéraire */
    private class PlanificateurItineraire {
        private static final double LOW_ENERGY_SPEED_RATIO = 0.8; // réduction de 20% en basse vitesse
        private static final double SEG_TIME = 5; // durée de chaque segment
        private final List<Triplet> itinerary;
        private ListIterator<Triplet> currentSegment;

        public PlanificateurItineraire(Vecteur3D destination, boolean lowEnergySpeeds) {
            this.itinerary = new ArrayList<>();
            computeItinerary(destination, lowEnergySpeeds);
            this.currentSegment = itinerary.listIterator();
        }

        private ModeDeplacement getNextMovementMode(boolean hasActivatedHyperdrive, ModeDeplacement currMode) {
            switch(currMode) {
                case ModeDeplacement.PRECISION:
                    return Math.random() > 0.5 ? ModeDeplacement.CROISIERE : ModeDeplacement.PRECISION;
                case ModeDeplacement.CROISIERE:
                    if (!hasActivatedHyperdrive) {
                        double randomNum = Math.random();
                        if (randomNum > 2.0 / 3.0)
                            return ModeDeplacement.HYPERDRIVE;
                        else if (randomNum > 1.0 / 3.0)
                            return ModeDeplacement.CROISIERE;
                        else
                            return ModeDeplacement.PRECISION;
                    }
                    else
                        return Math.random() > 0.5 ? ModeDeplacement.CROISIERE : ModeDeplacement.PRECISION;
                
                case ModeDeplacement.HYPERDRIVE:
                    return Math.random() > 0.5 ? ModeDeplacement.CROISIERE : ModeDeplacement.HYPERDRIVE;
                default:
                    throw new IllegalArgumentException();
            }
        }

        private void computeItinerary(Vecteur3D destination, boolean lowEnergySpeeds) {
            Vecteur3D currentPos = Espace.getInstance().getShipCoordinates();

            Vecteur3D direction = Vecteur3D.substract(destination, currentPos);
            direction.normalize();

            ModeDeplacement mode = ModeDeplacement.PRECISION;
            boolean hasActivatedHyperdrive = false; // évite de créer des séquences disjointes d'hyperdrive

            while (!Vecteur3D.substract(currentPos, destination).isNullVector()) {
                double speed = Math.random() * (mode.getMaxSpeed() - mode.getMinSpeed()) + mode.getMinSpeed();
                if (lowEnergySpeeds)
                    speed *= LOW_ENERGY_SPEED_RATIO; 
                double traversed = speed * SEG_TIME;
                currentPos.translate(Vecteur3D.multiply(direction, traversed));
                itinerary.add(new Triplet(speed, new Vecteur3D(currentPos), SEG_TIME));

                mode = getNextMovementMode(hasActivatedHyperdrive, mode);
                if (!hasActivatedHyperdrive && mode == ModeDeplacement.HYPERDRIVE)
                    hasActivatedHyperdrive = true;
            }
        }   

        public Triplet getNextSegment() {
            if (currentSegment.hasNext())
                return currentSegment.next();
            return null;
        }
    }

    /** Classe utilisée pour déléguer la gestion des obstacles */
    private class GestionnaireCollision {
        private final GestionnaireTir shooter;
        private final GestionnaireDeplacement mover;

        private final static double DODGE_SPEED = 0.3; // vitesse max en moteur auxiliaire
        private final static double DODGE_TIME = 5.0;
        public GestionnaireCollision(GestionnaireTir shooter, GestionnaireDeplacement mover) {
            this.shooter = shooter;
            this.mover = mover;
        }

        private void destroy(ObjetSpatial o) {
            shooter.destroyObject(o);
        }

        private void dodge(ObjetSpatial o) {
            Vecteur3D shipPos = Espace.getInstance().getShipCoordinates();
            Vecteur3D objectDirection = Vecteur3D.substract(o.getCoordinates(), shipPos);
            Vecteur3D dodgeDirection = new Vecteur3D(0, 1, 0); // choisi arbitrairement

            dodgeDirection = Vecteur3D.crossProduct(objectDirection, dodgeDirection);
            dodgeDirection.normalize();

            mover.applyPlan(new Triplet(DODGE_SPEED, dodgeDirection, DODGE_TIME));
        }

        public void handleCollisions(List<ObjetSpatial> dangerousObjects) {

            // Stratégie simple détruire tous les objets sauf 1 et éviter le dérnier
            for (ObjetSpatial o : dangerousObjects) {
                if (o != dangerousObjects.getLast()) {
                    destroy(o);
                }
                else {
                    dodge(o);
                }
            }
        }
    }
}
