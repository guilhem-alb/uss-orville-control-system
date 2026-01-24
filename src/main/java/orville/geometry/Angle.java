package orville.geometry;

public class Angle {
    private double value;
    private AngleUnit unit;

    private static double unitScale(AngleUnit unit) {
        switch (unit) {
            case DEGREE -> {
                return 360;
            }
            case RADIAN -> {
                return 2 * Math.PI;
            }
            default -> throw new IllegalStateException("Unité d'angle inconnue: " + unit);
        }
    }
    
    public Angle(double value, AngleUnit unit) {
        this.value = value;
        this.unit = unit;
    }

    /** Constructeur de copie */
    public Angle(Angle a) {
        this.value = a.getValue();
        this.unit = a.getUnit();
    } 

    public double getValue() {
        return this.value;
    }

    /** Projette toujours la valeur assignée dans l'intervalle de l'unité */
    public void setValue(double value) {
        value = value % unitScale(this.unit);
        this.value = value;
    }

    public AngleUnit getUnit() {
        return this.unit;
    }

    public void setAngle(double value, AngleUnit unit) {
        this.unit = unit;
        setValue(value);
    }

    /** Converti la valeur et l'unité de l'angle */
    public void convertTo(AngleUnit unit) {
        if (this.unit != unit) {
            this.value = (this.value / unitScale(this.unit)) * unitScale(unit);
            this.unit = unit;
        }
    }
}
