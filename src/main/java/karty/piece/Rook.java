package karty.piece;

import karty.Board;
import karty.BoardUtils;
import karty.Color;
import karty.Coordinates;

import java.util.HashSet;
import java.util.Set;

import static java.util.Collections.emptySet;

public class Rook extends LongRangePiece implements IRook {
    public Rook(Color color, Coordinates coordinates) {
        super(color, coordinates);
    }

    @Override
    protected Set<CoordinatesShift> getPieceMoves() {
        return getRookMoves();
    }
}
