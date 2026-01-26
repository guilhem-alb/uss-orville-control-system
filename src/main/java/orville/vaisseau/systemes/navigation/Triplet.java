package orville.vaisseau.systemes.navigation;

import orville.geometry.Vecteur3D;

public class Triplet {
    private final double speed; // v
    private final Vecteur3D direction; // c
    private final double time; // t

    public Triplet(double v, Vecteur3D c, double t) {
        this.speed = v;
        this.direction = new Vecteur3D(c);
        this.direction.normalize();
        this.time = t;
    }

    public double getV() {
        return this.speed;
    } 

    public Vecteur3D getC() {
        return new Vecteur3D(this.direction);
    }

    public double getT() {
        return this.time;
    }
}
