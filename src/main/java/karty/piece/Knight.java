package karty.piece;

import karty.Color;
import karty.Coordinates;

import java.util.ArrayList;
import java.util.Set;

public class Knight extends Piece {
    public Knight(Color color, Coordinates coordinates) {
        super(color, coordinates);
    }

    @Override
    protected Set<CoordinatesShift> getPieceMoves() {
        return Set.of(
                new CoordinatesShift(1, 2),
                new CoordinatesShift(2,1),

                new CoordinatesShift(2,-1),
                new CoordinatesShift(1,-2),

                new CoordinatesShift(-2,-1),
                new CoordinatesShift(-1,-2),

                new CoordinatesShift(-1,2),
                new CoordinatesShift(-2,1)
                );
    }
}
