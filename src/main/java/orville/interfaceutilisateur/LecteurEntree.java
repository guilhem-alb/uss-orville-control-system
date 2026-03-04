package orville.interfaceutilisateur;

import java.util.ArrayList;
import java.util.List;
import java.util.Queue;
import java.util.Scanner;
import java.util.concurrent.ConcurrentLinkedQueue;

/**
 * Thread de lecture d'input
 * Les stockes dans une queue en parallèle, qui peut être récupérée après
 */
class LecteurEntree implements Runnable {
    private final Queue<String> inputs = new ConcurrentLinkedQueue<>();

    private volatile boolean running = false;

    @Override
    public void run() {
        Scanner scanner = new Scanner(System.in);
        while (running) { 
            String line = scanner.nextLine();
            inputs.add(line);
        }
    }

    public void start() {
        this.running = true;
    }

    public void stop() {
        this.running = false;
    }

    public synchronized List<String> getInputs() {
        List<String> returnedInputs = new ArrayList<>(inputs);
        inputs.clear();

        return returnedInputs;
    }
}
