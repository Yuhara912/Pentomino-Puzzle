package pentomino;

public class Main {
	public static void main(String args[]) {PentominoBoard board = new PentominoBoard();
		int solutionCount = PentominoSolver.solve();
		PentominoDisplay.printSolutionCount(solutionCount);
	}
}
