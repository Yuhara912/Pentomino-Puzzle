package pentomino;

public class Main {
	public static void main(String[] args) {
		int solutionCount = PentominoSolver.solve();
		PentominoDisplay.printSolutionCount(solutionCount);
	}
}
