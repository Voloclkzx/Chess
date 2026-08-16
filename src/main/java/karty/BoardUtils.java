package karty;

import java.util.HashSet;
import java.util.Set;

public class BoardUtils {
    public static Set<Coordinates> getDiagonalCoordinatesBetween(Coordinates source, Coordinates target) {
        // допущение - клетки лежат на одной диагонали

        Set<Coordinates> result = new HashSet<>();

        int fileShift = source.file.ordinal() < target.file.ordinal() ? 1 : -1;
        int rankShift = source.rank < target.rank ? 1 : -1;

        for (
                int fileIndex = source.file.ordinal() + fileShift,
                rank = source.rank + rankShift;
                fileIndex != target.file.ordinal() && rank != target.rank;
                fileIndex += fileShift, rank += rankShift
        ) {
            result.add(new Coordinates(File.values()[fileIndex], rank));
        }
        return result;
    }



    public static Set<Coordinates> getHorizontalCoordinatesBetween(Coordinates source, Coordinates target) {
        // допущение - клетки лежат на одной горизонтали

        Set<Coordinates> result = new HashSet<>();

        int fileShift = source.file.ordinal() < target.file.ordinal() ? 1 : -1;

        for (
                int fileIndex = source.file.ordinal() + fileShift;
                fileIndex != target.file.ordinal();
                fileIndex += fileShift
        ) {
            result.add(new Coordinates(File.values()[fileIndex], source.rank));
        }
        return result;
    }

    public static void main(String[] args) {
        Set<Coordinates> diagonalCoordinatesBetween = getDiagonalCoordinatesBetween(new Coordinates(File.D, 4), new Coordinates(File.B, 2));
        System.out.println("diagonalCoordinatesBetween = " + diagonalCoordinatesBetween);
    }

    public static Set<Coordinates> getVerticalCoordinatesBetween(Coordinates source, Coordinates target) {
        // допущение - клетки лежат на одной вертикали

        Set<Coordinates> result = new HashSet<>();

        int rankShift = source.rank < target.rank ? 1 : -1;

        for (int rank = source.rank + rankShift; rank != target.rank; rank += rankShift) {
            result.add(new Coordinates(source.file, rank));
        }
        return result;
    }
}
