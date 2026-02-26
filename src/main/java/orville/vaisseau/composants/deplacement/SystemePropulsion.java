package orville.vaisseau.composants.deplacement;

import java.util.List;
import java.util.ArrayList;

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

        private List<IPropulseur> propulseurs;

        public Builder() {
            propulseurs = new ArrayList<>();
        }

        public Builder addMIE3() {
            propulseurs.add(new MIE3());
            return this;
        }

        public Builder addMA4(int nb) {
            for (int i = 0; i < nb; i++) {
                propulseurs.add(new MA4());
            }
            return this;
        }

        public Builder addMA8(int nb) {
            for (int i = 0; i < nb; i++) {
                propulseurs.add(new MA8());
            }
            return this;
        }

        public Builder addMA22(int nb) {
            for (int i = 0; i < nb; i++) {
                propulseurs.add(new MA22());
            }
            return this;
        }

        public Builder addHyperdrive() {
            propulseurs.add(new SH9());
            return this;
        }

        public SystemePropulsion build() {
            return new SystemePropulsion(this);
        }
    }
}
