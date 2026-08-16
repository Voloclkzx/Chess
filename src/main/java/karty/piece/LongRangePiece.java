package karty.piece;

import karty.Board;
import karty.BoardUtils;
import karty.Color;
import karty.Coordinates;

import java.util.Set;

import static java.util.Collections.emptySet;

public abstract class LongRangePiece extends Piece {
    public LongRangePiece(Color color, Coordinates coordinates) {
        super(color, coordinates);
    }

    @Override
    protected boolean isSquareAvailableToMove(Coordinates coordinates, Board board) {
        boolean result = super.isSquareAvailableToMove(coordinates, board);

        if (result) {
            Set<Coordinates> coordinatesBetween = emptySet();
            if (this.coordinates.rank.equals(coordinates.rank)) {
                coordinatesBetween = BoardUtils.getHorizontalCoordinatesBetween(this.coordinates, coordinates);
            } else if (this.coordinates.file.ordinal() == coordinates.file.ordinal()) {
                coordinatesBetween = BoardUtils.getVerticalCoordinatesBetween(this.coordinates, coordinates);
            } else {
                coordinatesBetween = BoardUtils.getDiagonalCoordinatesBetween(this.coordinates, coordinates);
            }
            for (Coordinates c : coordinatesBetween) {
                if (!board.isSquareEmpty(c)) {
                    return false;
                }
            }
        }
        return result;
    }
}
