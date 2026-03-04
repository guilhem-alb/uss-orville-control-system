package orville.vaisseau.systemes.gestionnaires;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import orville.espace.ObjetAvecDistance;
import orville.espace.ObjetSpatial;
import orville.util.Publisher;
import orville.util.Subscriber;
import orville.vaisseau.composants.Position;
import orville.vaisseau.composants.detection.GroupeScanners;
import orville.vaisseau.composants.detection.IDetecteur;
import orville.vaisseau.composants.detection.Scanner;

public class GestionnaireDetection implements Publisher<List<ObjetSpatial>> {
    private final static double CRITICAL_DISTANCE_THRESHOLD = 1000;
    private final List<IDetecteur> detectors;

    private final List<Subscriber<List<ObjetSpatial>>> subscribers;

    private List<ObjetSpatial> detectedDangerousObjects;

    public GestionnaireDetection(Iterable<Scanner> scanners) {
        this.detectors = new ArrayList<>();
        this.groupScanners(scanners);

        this.subscribers = new ArrayList<>();
        this.detectedDangerousObjects = new ArrayList<>();
    }

    /** 
     * convertit les scanners passés au constructeur en groupes en fonction de leur position 
     * */
    private void groupScanners(Iterable<Scanner> scanners) {
        List<IDetecteur> backScanners  = new ArrayList<>();
        List<IDetecteur> frontScanners = new ArrayList<>();
        List<IDetecteur> leftScanners  = new ArrayList<>();
        List<IDetecteur> rightScanners = new ArrayList<>();

        var iter = scanners.iterator();
        while (iter.hasNext()) {
            Scanner s = iter.next();
            switch (s.getPosition()) {
                case Position.ARRIERE -> backScanners.add(s);
                case Position.AVANT   -> frontScanners.add(s);
                case Position.GAUCHE  -> leftScanners.add(s);
                case Position.DROITE  -> rightScanners.add(s);
                default -> throw new AssertionError();
            }
        }

        detectors.add(new GroupeScanners(backScanners));
        detectors.add(new GroupeScanners(frontScanners));
        detectors.add(new GroupeScanners(leftScanners));
        detectors.add(new GroupeScanners(rightScanners));
    }

    private Iterable<ObjetAvecDistance> detectObjects() {
        Set<ObjetAvecDistance> detectedObjects = new HashSet<>(); // Pour filtrer les doublons

        var iter = detectors.iterator();
        while (iter.hasNext()) {
            IDetecteur s = iter.next();
            detectedObjects.addAll(s.detect());
        }
        return new ArrayList<>(detectedObjects);
    }

    private List<ObjetSpatial> detectDangerousObjects() {
        List<ObjetSpatial> dangerousObjects = new ArrayList<>();
        Iterable<ObjetAvecDistance> objects =  this.detectObjects();

        var iter = objects.iterator();
        while (iter.hasNext()) {
            ObjetAvecDistance o = iter.next();
            if(o.object.getType() == ObjetSpatial.Type.VAISSEAU || o.object.getType() == ObjetSpatial.Type.PROJECTILE)
                continue; // on ne s'intéresse pas aux objets créés ou appartenant au vaisseau
            if (o.distance < CRITICAL_DISTANCE_THRESHOLD) {
                dangerousObjects.add(o.object);
            }
        }

        return dangerousObjects;
    }

    public void updateDetection() {
        List<ObjetSpatial> newDangerousObjects = this.detectDangerousObjects();
        // Les objets dangereux ont changés, on notifie
        if(!newDangerousObjects.equals(detectedDangerousObjects)) {
            this.detectedDangerousObjects = newDangerousObjects;
            this.notifySubscribers();
        }
    }

    ////                 ////   
    // Interface Publisher //
    ////                 ////    
    @Override
    public void subscribe(Subscriber<List<ObjetSpatial>> subscriber) {
        this.subscribers.add(subscriber);
    }

    @Override
    public void unsubscribe(Subscriber<List<ObjetSpatial>> subscriber) {
        this.subscribers.remove(subscriber);
    }

    @Override
    public void notifySubscribers() {
        for (Subscriber<List<ObjetSpatial>> s : subscribers) {
            s.update(this.detectedDangerousObjects);
        }
    }
}