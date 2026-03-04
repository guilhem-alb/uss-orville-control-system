package orville.vaisseau.composants.detection;

import java.util.ArrayList;
import java.util.List;

import orville.espace.ObjetAvecDistance;

/**
 * Classe composite, représente un groupe de scanners
 */
public class GroupeScanners implements IDetecteur {
    private final Iterable<IDetecteur> detectors;

    public GroupeScanners(List<IDetecteur> detectors) {
        this.detectors = detectors;
    }

    @Override
    public List<ObjetAvecDistance> detect() {
        List<ObjetAvecDistance> detected = new ArrayList<>();
        var iter = detectors.iterator();
        while (iter.hasNext()) {
            IDetecteur d = iter.next();
            detected.addAll(d.detect());
        }

        return detected;
    }
}