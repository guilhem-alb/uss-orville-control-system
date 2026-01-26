package orville.geometry;

public class Vecteur3D {
    private static final double epsilon = 1;
    private double x;
    private double y;
    private double z;

    public Vecteur3D(double x, double y, double z) {
        this.x = x;
        this.y = y;
        this.z = z;
    }

    /** Constructeur de copie. */
    public Vecteur3D(Vecteur3D v) {
        this.x = v.getX();
        this.y = v.getY();
        this.z = v.getZ();
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public double getZ() {
        return z;
    }

    /** Renvoie le résultat du produit scalaire <v1, v2> */
    public static double dotProduct(Vecteur3D v1, Vecteur3D v2) {
        double x = v1.getX() * v2.getX();
        double y = v1.getY() * v2.getY();
        double z = v1.getZ() * v2.getZ();

        return x + y + z;
    }

    /** Renvoie le résultat du produit vectoriel v1 ^ v2 */
    public static Vecteur3D crossProduct(Vecteur3D v1, Vecteur3D v2) {
        double x = v1.getY() * v2.getZ() - v1.getZ() * v2.getY();
        double y = v1.getZ() * v2.getX() - v1.getX() * v2.getZ();
        double z = v1.getX() * v2.getY() - v1.getY() * v2.getZ();

        return new Vecteur3D(x, y, z);
    }

    public static Vecteur3D add(Vecteur3D v1, Vecteur3D v2) {
        return new Vecteur3D(v1.getX() + v2.getX(), v1.getY() + v2.getY(), v1.getZ() + v2.getZ());
    }

    public static Vecteur3D substract(Vecteur3D v1, Vecteur3D v2) {
        return new Vecteur3D(v1.getX() - v2.getX(), v1.getY() - v2.getY(), v1.getZ() - v2.getZ());
    }

    public static Vecteur3D multiply(Vecteur3D v, double s) {
        return new Vecteur3D(v.getX() * s, v.getY() * s, v.getZ() * s);
    }

    public double norm() {
        return Math.sqrt(Vecteur3D.dotProduct(this, this));
    }

    public void normalize() {
        double norm = this.norm();
        if (norm != 0) { // évite les divisions par 0
            this.x /= norm;
            this.y /= norm;
            this.z /= norm;
        }
    }

    public void scale(double s) {
        this.x = x * s;
        this.y = y * s;
        this.z = z * s;
    }

    /** Translation linéaire */
    public void translate(double x, double y, double z) {
        this.x += x;
        this.y += y;
        this.z += z;
    }

    /** Translation par un autre vecteur */
    public void translate(Vecteur3D translationVector) {
        this.translate(translationVector.x,
                       translationVector.y,
                       translationVector.z
        );
    }

    /** Rotation autour de l'axe y
     * Convertit automatique l'angle.
     * Ne modifie pas l'angle passé en argument.
     */
    public void rotateY(Angle yaw) {
        Angle yawCopy = new Angle(yaw);
        yawCopy.convertTo(AngleUnit.RADIAN);
        double yawVal = yawCopy.getValue();

        double cos = Math.cos(yawVal);
        double sin = Math.sin(yawVal);

        double newX = x * cos + z * sin;
        double newZ = -x * sin + z * cos;

        this.x = newX;
        this.z = newZ;
    }

    /** Rotation autour de l'axe z
     * Convertit automatique l'angle.
     * Ne modifie pas l'angle passé en argument.
     */
    public void rotateZ(Angle pitch) {
        Angle pitchCopy = new Angle(pitch);
        pitchCopy.convertTo(AngleUnit.RADIAN);
        double pitchVal = pitchCopy.getValue();

        double cos = Math.cos(pitchVal);
        double sin = Math.sin(pitchVal);

        double newX = x * cos - y * sin;
        double newY = x * sin + y * cos;

        this.x = newX;
        this.y = newY;
    }

    /** Rotation selon les angles yaw et pitch.
     * Convertit automatique les angles.
     * Ne modifie pas les angles passés en argument.
     */
    public void rotate(Angle yaw, Angle pitch) {
        this.rotateY(yaw);
        this.rotateZ(pitch);
    }

    public boolean isNullVector() {
        return x < epsilon && y < epsilon && z < epsilon;
    }
}
