package orville.espace;

import orville.geometry.Vecteur3D;

public class ObjetSpatial {
    private final Vecteur3D coordinates;
    private  Vecteur3D speedVector;
    private final Type type;

    public enum Type {
        ASTEROIDE,
        COMETE,
        DEBRIS,
        VAISSEAU,
        PROJECTILE
    }

    /**
     * Objet statique.
     */
    public ObjetSpatial(Vecteur3D coordinates, Type type) {
        this.coordinates = coordinates;
        this.type = type;
        this.speedVector = new Vecteur3D(0, 0, 0);
    }

    public ObjetSpatial(Vecteur3D coordinates, Type type, Vecteur3D speed) {
        this.coordinates = coordinates;
        this.type = type;
        this.speedVector = new Vecteur3D(speed);
    }

    public Vecteur3D getCoordinates() {
        return new Vecteur3D(coordinates);
    }

    public Type getType() {
        return this.type;
    }

    public Vecteur3D getSpeedVector() {
        return new Vecteur3D(speedVector);
    }

    public void setSpeed(Vecteur3D speed) {
        this.speedVector = new Vecteur3D(speed);
    }

    public void move() {
        this.coordinates.translate(speedVector);
    }


}
