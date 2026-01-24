package orville.espace;

import orville.geometry.Vecteur3D;

public class ObjetSpatial {
    private final Vecteur3D coordinates;
    private final TypeObjetSpatial type;

    public ObjetSpatial(Vecteur3D coordinates, TypeObjetSpatial type) {
        this.coordinates = coordinates;
        this.type = type;
    }

    public Vecteur3D getCoordonnees() {
        return coordinates;
    }

    public TypeObjetSpatial getType() {
        return type;
    }
}
