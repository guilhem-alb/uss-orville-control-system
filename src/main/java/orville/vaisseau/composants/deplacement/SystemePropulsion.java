package orville.vaisseau.composants.deplacement;

import java.util.List;
import java.util.ArrayList;

import orville.vaisseau.composants.Composant;

public class SystemePropulsion {

    private List<IPropulseur> propulseurs;

    // Constructeur privé appelé par le Builder
    private SystemePropulsion(Builder builder) {
        this.propulseurs = builder.propulseurs;
    }

    public List<IPropulseur> getPropulseurs() {
        return propulseurs;
    }

    // ===== BUILDER =====
    public static class Builder {

        private final List<Composant> componentsList;
        private List<IPropulseur> propulseurs;

        /**
         * 
         * @param componentsList la liste contenant tous les composants du vaisseau
         *  dans laquelle le builder ajoutera ces propres composants
         */
        public Builder(List<Composant> componentsList) {
            this.componentsList = componentsList;
            propulseurs = new ArrayList<>();
        }

        public Builder addMIE3() {
            MIE3 m = new MIE3();
            componentsList.add(m);
            propulseurs.add(m);

            return this;
        }

        public Builder addMA4(int nb) {
            for (int i = 0; i < nb; i++) {
                MA4 m = new MA4();
                componentsList.add((Composant) m);
                propulseurs.add((IPropulseur) m);
            }
            return this;
        }

        public Builder addMA8(int nb) {
            for (int i = 0; i < nb; i++) {
                MA8 m = new MA8();
                componentsList.add((Composant) m);
                propulseurs.add((IPropulseur) m);
            }
            return this;
        }

        public Builder addMA22(int nb) {
            for (int i = 0; i < nb; i++) {
                MA22 m = new MA22();
                componentsList.add((Composant) m);
                propulseurs.add((IPropulseur) m);
            }
            return this;
        }

        public Builder addHyperdrive() {
            SH9 m = new SH9();
            propulseurs.add(m);
            componentsList.add(m);
            return this;
        }

        public SystemePropulsion build() {
            return new SystemePropulsion(this);
        }
    }
}
