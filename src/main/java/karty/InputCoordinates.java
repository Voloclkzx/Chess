package karty;

import karty.piece.Piece;

import java.util.Scanner;
import java.util.Set;
import java.util.regex.Matcher;

public class InputCoordinates {
    private static final Scanner scanner = new Scanner(System.in);

    public static Coordinates input() {
        String regex = "[a-hA-H][1-8]";
        while (true) {
            System.out.println("Please, enter coordinates (ex. A1)");
            String input = scanner.nextLine();

            if (!input.matches(regex)) {
                System.out.println("Invalid format");
                continue;
            }
            File file = File.fromChar(input.charAt(0));
            int rank = Character.getNumericValue(input.charAt(1));
            return new Coordinates(file, rank);
        }
    }

    public static Coordinates inputPieceCoordinatesForColor(Color color, Board board) {
        while (true) {
            System.out.println("Enter coordinates for a piece to move");
            Coordinates coordinates = input();
            if (board.isSquareEmpty(coordinates)) {
                System.out.println("Empty square");
                continue;
            }

            Piece piece = board.getPiece(coordinates);
            if (piece.color != color) {
                System.out.println("Wrong color");
                continue;
            }

            Set<Coordinates> availableMoveSquares = piece.getAvailableMoveSquares(board);
            if (availableMoveSquares.isEmpty()) {
                System.out.println("Blocked piece");
                continue;
            }
            return coordinates;
        }
    }

    public static Coordinates inputAvalaibleSquare(Set<Coordinates> coordinates) {
        while (true) {
            System.out.println("Enter your move for a selected piece");
            Coordinates input = input();
            if (!coordinates.contains(input)) {
                System.out.println("Non-available square");
                continue;
            }
            return input;
        }
    }

//    public static void main(String[] args) {
//        Board board = new Board();
//        board.setupDefaultPiecesPositions();
//        BoardConsoleRenderer renderer = new BoardConsoleRenderer();
//        renderer.render(board);
//        Coordinates coordinates = inputPieceCoordinatesForColor(Color.WHITE, board);
//        System.out.println(coordinates);
//    }
}
