package pt.iscte.poo.game;

public class Score implements Comparable<Score> {
    private final int moves;
    private final double seconds;

    // construtor: cria um score com o numero de movimentos e o tempo
    public Score(int moves, double seconds) {
        this.moves = moves;
        this.seconds = seconds;
    }

    // devolve o numero de movimentos
    public int getMoves() {
        return moves;
    }

    // devolve o tempo em segundos
    public double getSeconds() {
        return seconds;
    }

    // ordena por menos movimentos e, em caso de empate, por menos tempo
    @Override 
    public int compareTo(Score other) {
        int byMoves = Integer.compare(moves, other.moves);
        if (byMoves != 0) {
            return byMoves;
        }
        return Double.compare(seconds, other.seconds);
    }

    // converte o score numa linha do ficheiro (movimentos;segundos)
    public String toFileLine() {
        return moves + ";" + seconds;
    }

    // cria um score a partir de uma linha do ficheiro
    public static Score fromFileLine(String line) {
        String[] parts = line.split(";");
        if (parts.length != 2) {
            throw new IllegalArgumentException("Linha de highscore invalida: " + line);
        }
        return new Score(Integer.parseInt(parts[0]), Double.parseDouble(parts[1]));
    }
}
