package orville.vaisseau.systemes.navigation;

import orville.geometry.Vecteur3D;

public class Triplet {
    private final double speed; // v
    private final Vecteur3D direction; // c
    private final double time; // t

    public Triplet(double v, Vecteur3D c, double t) {
        this.speed = v;
        this.direction = new Vecteur3D(c);
        // this.direction.normalize();
        this.time = t;
    }

    public Triplet(Triplet triplet) {
        this.speed = triplet.getV();
        this.direction = triplet.getC();
        this.time = triplet.getT();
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

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Triplet{");
        sb.append("v=").append(speed);
        sb.append(", c=").append(direction);
        sb.append(", t=").append(time);
        sb.append('}');
        return sb.toString();
    }
}
