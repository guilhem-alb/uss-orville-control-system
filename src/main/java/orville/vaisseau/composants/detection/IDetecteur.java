package orville.vaisseau.composants.detection;

import java.util.List;

import orville.espace.ObjetAvecDistance;

public interface IDetecteur {
    public List<ObjetAvecDistance> detect();
}
