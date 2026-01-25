package orville.espace;

import orville.geometry.Vecteur3D;

public class ObjetSpatial {
    private Vecteur3D coordinates;
    private final TypeObjetSpatial type;

    private Vecteur3D speedVector;

    public ObjetSpatial(Vecteur3D coordinates, TypeObjetSpatial type) {
        this.coordinates = coordinates;
        this.type = type;
        this.speedVector = new Vecteur3D(0, 0, 0);
    }

    public ObjetSpatial(Vecteur3D coordinates, TypeObjetSpatial type, Vecteur3D speed) {
        this.coordinates = coordinates;
        this.type = type;
        this.speedVector = new Vecteur3D(speed);
    }

    public Vecteur3D getCoordinates() {
        return new Vecteur3D(coordinates);
    }

    public TypeObjetSpatial getType() {
        return type;
    }

    public Vecteur3D getSpeedVector() {
        return new Vecteur3D(speedVector);
    }

    public void setSpeedVector(Vecteur3D speedVector) {
        this.speedVector = speedVector;
    }

    public void move() {
        this.coordinates.translate(speedVector);
    }

    public void accelerate(Vecteur3D accelerationVector) {
        this.speedVector.translate(accelerationVector);
    }
}
