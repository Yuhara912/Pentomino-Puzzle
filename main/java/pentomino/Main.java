package pentomino;

import java.io.IOException;
import java.util.List;

public class Main {
	public static void main(String[] args) throws IOException {
		List<String> solutions = PentominoSolver.solve();
		PentominoDisplay.printSolutionCount(solutions.size());
		PentominoHtmlWriter.write(solutions);
	}
}
