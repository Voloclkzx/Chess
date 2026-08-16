package karty;

//tderr.encoding=UTF-8" -cp out karty.MainRemove-Item -Recurse -Force out -ErrorAction SilentlyContinue
//
//javac -encoding UTF-8 -d out (Get-ChildItem src/main/java -Recurse -Filter *.java).FullName
//
//chcp 65001
//
//        [Console]::OutputEncoding = [System.Text.UTF8Encoding]::new()
//
//$OutputEncoding = [Console]::OutputEncoding
//
//java "-Dstdout.encoding=UTF-8" "-Ds

import karty.piece.Piece;

import java.util.Set;

public class Main {
    public static void main(String[] args) {
//        Board board = new Board();
//        board.setupDefaultPiecesPositions();
//        Game game = new Game(board);
//        game.gameLoop();

        Board board = new BoardFactory().fromFEN("8/r7/8/8/1B1Q2n1/8/1N3r2/8 w - - 0 1");
        Game game = new Game(board);
        game.gameLoop();

    }
}
