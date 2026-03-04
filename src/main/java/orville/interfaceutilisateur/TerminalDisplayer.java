package orville.interfaceutilisateur;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

/**
 * Classe utilitaire pour afficher des lignes fixes suivies d'un log dans le terminal
 */
class TerminalDisplayer {
    private final int display_lines;
    private final int max_logs;

    private final String topSeparator;
    private final String middleSeparator;
    private final String bottomSeparator;

    private final List<String> display;
    private final Deque<String> logs;

    public TerminalDisplayer(
        int display_lines,
        int max_logs,
        String topSeparator,
        String middleSeparator,
        String bottomSeparator
    ) {
        this.display_lines = display_lines;
        this.max_logs = max_logs;

        this.display = new ArrayList<>(display_lines);
        this.logs = new ArrayDeque<>(max_logs);

        for (int i = 0; i < display_lines; i++) {
            display.add("");
        }
        for (int i = 0; i < max_logs; i++) {
            logs.add("");
        }

        this.topSeparator    = topSeparator;
        this.middleSeparator = middleSeparator;
        this.bottomSeparator = bottomSeparator;
    }

    /**
     * Nettoie l'ecran en faisant remonter le curseur
     * A appeler entre chaque render
     */
    private void clearDisplay() {
        for (int i = 0; i < 50; i++) System.out.println();
    }

    public void setDisplayLine(int lineIndex, String content) {
        if (lineIndex < 0 || lineIndex >= display_lines)
            throw new IndexOutOfBoundsException("Invalide display line number");
        this.display.set(lineIndex, content);
    }

    public void log(String content) {
        if (logs.size() >= max_logs)
            logs.removeFirst();
        logs.addLast(content);
    }

    public void render() {
        this.clearDisplay();

        System.out.println(this.topSeparator);

        for (String line : this.display) {
            System.out.println(line);
            System.out.println();
        }

        System.out.println(this.middleSeparator);

        for (String log : this.logs) {
            System.out.println(log);
        }

        System.out.println(bottomSeparator);

        System.out.flush();
    }
}
