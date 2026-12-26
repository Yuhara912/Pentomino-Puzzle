package pentomino;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class PentominoSolver {
    private static final Piece[] PIECES = {
        PentominoPieces.lPiece,
        PentominoPieces.fPiece,
        PentominoPieces.iPiece,
        PentominoPieces.pPiece,
        PentominoPieces.nPiece,
        PentominoPieces.tPiece,
        PentominoPieces.uPiece,
        PentominoPieces.vPiece,
        PentominoPieces.wPiece,
        PentominoPieces.xPiece,
        PentominoPieces.yPiece,
        PentominoPieces.zPiece
    };
    private final PentominoBoard board = new PentominoBoard();
    private final PieceVariations[] pieceVariations = new PieceVariations[PIECES.length];
    private final boolean[] used = new boolean[PIECES.length];
    private final Set<String> registeredBoards = new HashSet<>();
    private final List<String> solutions = new ArrayList<>();

    private PentominoSolver() {
        for (int i = 0; i < PIECES.length; i++) {
            pieceVariations[i] = PieceFactory.generateVariations(PIECES[i]);
        }
    }

    public static List<String> solve() {
        PentominoSolver solver = new PentominoSolver();
        solver.search(0);
        return solver.solutions;
    }

    private void search(int depth) {
        if(depth == PIECES.length) {
            if(board.isComplete()){
                registerSolution();
            }
            return;
        }

        Point empty = board.findFirstEmpty();
        if(empty == null) {
            return;
        }

        for(int pieceIndex = 0; pieceIndex < PIECES.length; pieceIndex++) {
            if(used[pieceIndex]) {
                continue;
            }
            PieceVariations variations = pieceVariations[pieceIndex];
            for(Point[] shape : variations.variations) {
                Point anchor = shape[0];
                int offsetX = empty.x - anchor.x;
                int offsetY = empty.y - anchor.y;
                if(!board.canPlace(shape, offsetX, offsetY)) {
                    continue;
                }
                board.place(shape, offsetX, offsetY, variations.name);
                used[pieceIndex] = true;
                search(depth + 1);
                used[pieceIndex] = false;
                board.remove(shape, offsetX, offsetY);
            }

        }
    }

    private void registerSolution() {
        String current = board.toBoardString(false, false);
        if(registeredBoards.contains(current)) {
            return;
        }
        registeredBoards.add(current);
        registeredBoards.add(board.toBoardString(true, false));
        registeredBoards.add(board.toBoardString(false, true));
        registeredBoards.add(board.toBoardString(true, true));
        // 表示用には反転前の盤面だけを発見順に保存する。
        solutions.add(current);

        PentominoDisplay.printSolution(solutions.size(), board.copyCells());
    }

}
