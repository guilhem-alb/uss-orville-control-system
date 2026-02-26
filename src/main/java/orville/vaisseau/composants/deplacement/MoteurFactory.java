package orville.vaisseau.composants.deplacement;

public class MoteurFactory { 
    public static Moteur creerMoteur(String type) {
        switch(type) {
            case "MIE3":
                return new MIE3();

            case "MA22":
                return new MA22();

            case "MA4":
                return new MA4();

            case "MA8":
                return new MA8();

            default:
                throw new IllegalArgumentException("Type moteur inconnu : " + type);
        }
    }
}