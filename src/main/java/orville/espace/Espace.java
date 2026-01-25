package orville.espace;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

import orville.geometry.Vecteur3D;
import orville.vaisseau.Vaisseau;

/**
 * Classe singleton représentant l'ensemble de l'espace de simulation.
 * Elle contient tous les objets spatiaux et peux être appelé de n'importe où.
 */
public class Espace {
    private static final double COLL_RADIUS = 1000;

    private static Espace instance;
    
    private List<ObjetSpatial> objects; // Emplacement mémoire des objets spatiaux (Vaisseau compris)
    private final Vaisseau ship;
    private List<ObjetAvecDistance> sortedObjects; // objets triés par distance au vaisseau

    private Espace() {
        this.objects = new ArrayList<>();
        this.ship = new Vaisseau(new Vecteur3D(0, 0, 0));
        this.objects.add(ship);
    }

    /**
     * à appeler une fois à chaque tick de simulation après avoir mis à jour les positions.
     */
    private void updateSortedObjects() {
        List<ObjetAvecDistance> newList = new ArrayList<>();
        Vecteur3D shipCoordinates = this.ship.getCoordinates();
        for (ObjetSpatial o : this.objects) {
            if (o != ship) {
                double distance = Vecteur3D.substract(shipCoordinates, o.getCoordinates()).norm();
                newList.add(new ObjetAvecDistance(distance, o));
            }
        }
        newList.sort(Comparator.comparingDouble(o -> o.distance));
        this.sortedObjects = newList;
    }

    public static Espace getInstance() {
        if (instance == null) // init
            instance = new Espace();
        return instance;
    }

    // TODO
    public void simulate() {
        this.updateSortedObjects();
    }

    /**
     * On considère que tous les objets du vaisseau peuvent connaître sa position dans l'espace.
     * (La position étant de toute manière relative, à partir du moment ou un objet peut calculer des
     * distance, il connaît sa position, il s'agit juste ici d'une simplification).
     */
    public Vecteur3D getShipCoordinates() {
        return new Vecteur3D(this.ship.getCoordinates());
    }

    public List<ObjetAvecDistance> getSortedObjects() {
        return Collections.unmodifiableList(this.sortedObjects);
    }

    public void spawnObject(ObjetSpatial object) {
        this.objects.add(object);
    }

    /**
     * Helper class
     * évite de calculer les distances entre le vaisseau et les objets spatiaux plusieurs fois 
     * (le vaisseau à par exemple un milier de scanner, si chacun doit calculer les distances
     * la charge de calcul serait beaucoup trop grande).
     * Attention la distance calculée n'est valable que pour le tick de simulation actuel.
     */
    public class ObjetAvecDistance {
        public final double distance;
        public final ObjetSpatial object;

        public ObjetAvecDistance(double distance, ObjetSpatial objet) {
            this.distance = distance;
            this.object = objet;
        }
    }
}
