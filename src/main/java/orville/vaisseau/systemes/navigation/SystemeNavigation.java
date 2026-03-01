package orville.vaisseau.systemes.navigation;

import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

import orville.espace.Espace;
import orville.espace.ObjetAvecDistance;
import orville.espace.ObjetSpatial;
import orville.geometry.Vecteur3D;
import orville.vaisseau.Vaisseau;
import orville.vaisseau.systemes.gestionnaires.GestionnaireCollision;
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
    private Triplet currSegment;
    private Vecteur3D destination;

    private final GestionnaireCollision collisionHandler;

    public SystemeNavigation(
        GestionnaireDetection detector,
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

        this.destination = ship.getCoordinates();
        this.currSegment = new Triplet(0, this.destination, 0);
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

        // if (!dangerousObjects.isEmpty()) {
        //     collisionHandler.handleCollisions(dangerousObjects);
        // }
        //else {
            
            if (currSegment != null) {
                // On vérifie si on a dépassé le cap actuel
                if (Vecteur3D.substract(this.destination, ship.getCoordinates()).norm() <=
                        Vecteur3D.substract(this.destination, currSegment.getC()).norm()) {

                    currSegment = planifier.getNextSegment();
                    shipMover.applyPlan(currSegment);
                }
            }
            shipMover.updatePropulsors();
        //}

        boolean previousEnergyMode = energySystem.criticalMode();
        energySystem.update();
        if (energySystem.criticalMode() != previousEnergyMode) {
            this.setItinerary(previousEnergyMode);
        }
    }

    /** 
     * Classe utilisée pour déléguer le calcul d'itinéraire.
     * Une instance est créée pour chaque nouvelle destination.
     */
    private class PlanificateurItineraire {
        private static final double LOW_ENERGY_SPEED_RATIO = 0.8; // réduction de 20% en basse vitesse
        private static final double SEG_TIME = 3; // durée de chaque segment en secondes

        // Cap de distances pour les différents modes
        private static final double PRECISION_THRESH = (ModeDeplacement.PRECISION.getMaxSpeed() * SEG_TIME) * 3;
        private static final double CRUISE_THRESH = ModeDeplacement.CROISIERE.getMaxSpeed() * SEG_TIME;

        private static final double EPSILON = 1e-6; 

        private final List<Triplet> itinerary;
        private final ListIterator<Triplet> currentSegment;

        public PlanificateurItineraire(Vecteur3D destination, boolean lowEnergySpeeds) {
            this.itinerary = new ArrayList<>();
            computeItinerary(destination, lowEnergySpeeds);
            this.currentSegment = itinerary.listIterator();
        }

        /**
         * Fonction Auxiliaire
         * Encapsule la logique de choix du prochain mode de déplacement pour répondre au cahier des charges
         * Choisit le mode en fonction de la distance à la cible (en partie)
         * Garanti une seule entrée en hyperdrive et une fin en croisière
         */
        private ModeDeplacement getNextMovementMode(ModeDeplacement currMode, double distanceToTarget) {
            switch(currMode) {
                case ModeDeplacement.PRECISION -> {
                    if (distanceToTarget <= PRECISION_THRESH) return ModeDeplacement.PRECISION;
                    return Math.random() > 0.5 ? ModeDeplacement.CROISIERE : ModeDeplacement.PRECISION;
                }

                case ModeDeplacement.CROISIERE -> {
                    if (distanceToTarget > CRUISE_THRESH) {
                        return Math.random() > 0.5 ? ModeDeplacement.CROISIERE : ModeDeplacement.HYPERDRIVE;
                    }
                    else if (distanceToTarget > PRECISION_THRESH)
                        return ModeDeplacement.CROISIERE;
                    return ModeDeplacement.PRECISION;
                }
                
                case ModeDeplacement.HYPERDRIVE -> {
                    return distanceToTarget > CRUISE_THRESH ? ModeDeplacement.HYPERDRIVE : ModeDeplacement.CROISIERE;
                }

                default -> throw new IllegalArgumentException();
            }
        }

        /**
         * Empeche les segments de depasser les caps de distance
         */
        private double clampSpeed(ModeDeplacement currMode, double distanceToTarget, double speed) {
            switch(currMode) {
                case ModeDeplacement.PRECISION -> {
                    return Math.min((distanceToTarget + EPSILON) / SEG_TIME, speed);
                }

                case ModeDeplacement.CROISIERE -> {
                    return Math.min((distanceToTarget - PRECISION_THRESH + EPSILON) / SEG_TIME, speed);
                }
                
                case ModeDeplacement.HYPERDRIVE -> {
                    return Math.min((distanceToTarget - CRUISE_THRESH + EPSILON) / SEG_TIME, speed);
                }

                default -> throw new IllegalArgumentException();
            }
        }

        private void computeItinerary(Vecteur3D destination, boolean lowEnergySpeeds) {
            Vecteur3D currentPos = Espace.getInstance().getShipCoordinates();
            Vecteur3D direction = Vecteur3D.substract(destination, currentPos);

            double totalDistance = direction.norm(); // distance à parcourir sur l'axe traversé
            double travelledDistance = 0;

            direction.normalize();

            ModeDeplacement mode = ModeDeplacement.PRECISION;

            while (travelledDistance + EPSILON < totalDistance) {
                double speed = mode.getRandomSpeedInInterval();
                if (lowEnergySpeeds) {
                    speed *= LOW_ENERGY_SPEED_RATIO;
                }

                speed = clampSpeed(mode, totalDistance - travelledDistance, speed);
                double segmentDistance = speed * SEG_TIME;


                travelledDistance += segmentDistance;
                currentPos.translate(Vecteur3D.multiply(direction, segmentDistance)); // simulation du déplacement
                System.out.println(new Triplet(speed, new Vecteur3D(currentPos), SEG_TIME));
                itinerary.add(new Triplet(speed, new Vecteur3D(currentPos), SEG_TIME));

                mode = getNextMovementMode(mode, totalDistance - travelledDistance);
            }
        }

        public Triplet getNextSegment() {
            if (currentSegment.hasNext())
                return currentSegment.next();
            return null;
        }
    }
}
