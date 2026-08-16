package karty.piece;

import karty.Board;
import karty.BoardUtils;
import karty.Color;
import karty.Coordinates;

import java.util.HashSet;
import java.util.Set;

public class Bishop extends LongRangePiece implements IBishop{
    public Bishop(Color color, Coordinates coordinates) {
        super(color, coordinates);
    }

    @Override
    protected Set<CoordinatesShift> getPieceMoves() {
        return getBishopMoves();
    }
}
