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
    
    private final List<ObjetSpatial> objects; // Emplacement mémoire des objets spatiaux (Vaisseau compris)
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
        for (ObjetSpatial o : objects) {
            o.move();
        }
        ship.update();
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

    public Vecteur3D getShipOrientation() {
        return new Vecteur3D(this.ship.getOrientation());
    }

    public List<ObjetAvecDistance> getSortedObjects() {
        return Collections.unmodifiableList(this.sortedObjects);
    }

    public void spawnObject(ObjetSpatial object) {
        this.objects.add(object);
    }
}
