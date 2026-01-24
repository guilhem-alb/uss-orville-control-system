package orville.espace;

public class ObjetSpatial {
    private final Coordonnees coordonnees;
    private final TypeObjetSpatial type;

    public ObjetSpatial(Coordonnees coordonnees, TypeObjetSpatial type) {
        this.coordonnees = coordonnees;
        this.type = type;
    }

    public Coordonnees getCoordonnees() {
        return coordonnees;
    }

    public TypeObjetSpatial getType() {
        return type;
    }
}
