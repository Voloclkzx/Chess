package karty;

import karty.piece.Piece;

public class BoardConsoleRenderer {
    public static final String ANSI_RESET = "\u001B[0m";
    public static final String ANSI_WHITE_PIECE_COLOR = "\u001B[97m";
    public static final String ANSI_BLACK_PIECE_COLOR = "\u001B[30m";
    public static final String ANSI_LIGHT_SQUARE_BACKGROUND_COLOR = "\u001B[47m";
    public static final String ANSI_DARK_SQUARE_BACKGROUND_COLOR = "\u001B[0;100m";

    public void render(Board board) {
        for (int rank = 8; rank >= 1 ; rank--) {
            String line = "";
            for (File file : File.values()) {
                Coordinates coordinates = new Coordinates(file, rank);
                if (board.isSquareEmpty(coordinates)) {
                    line += getSpriteForEmptySquare(coordinates);
                } else {
                    line += getPieceSprite(board.getPiece(coordinates));
                }
            }
            line += ANSI_RESET;
            line += rank;
            System.out.println(line);
        }
        for (File file : File.values()) {
            System.out.print(" " + file + " ");
        }
        System.out.println();

    }

    private String getPieceSprite(Piece piece) {
        return colorizeSprite(" " + selectUnicodeSpriteForPiece(piece) + " ", piece.color, Board.isSquareDark(piece.coordinates));
    }

    private String selectUnicodeSpriteForPiece(Piece piece) {
        switch (piece.getClass().getSimpleName()) {
            case "Pawn" : return "\u265F";
            case "Rook" : return "\u265C";
            case "Bishop" : return "\u265D";
            case "Knight" : return "\u265E";
            case "Queen" : return "\u265B";
            case "King" : return "\u265A";
        }
        return "";
    }

    private String getSpriteForEmptySquare(Coordinates coordinates) {
        return colorizeSprite("   ", Color.WHITE, Board.isSquareDark(coordinates));
    }

    private String colorizeSprite(String sprite, Color pieceColor, boolean isSquareDark) {
        String result = sprite;

        if (pieceColor == Color.WHITE) {
            result = ANSI_WHITE_PIECE_COLOR + result;
        } else {
            result = ANSI_BLACK_PIECE_COLOR + result;
        }

        if (isSquareDark) {
            result = ANSI_DARK_SQUARE_BACKGROUND_COLOR + result;
        } else {
            result = ANSI_LIGHT_SQUARE_BACKGROUND_COLOR + result;
        }
        return result;
    }


}
