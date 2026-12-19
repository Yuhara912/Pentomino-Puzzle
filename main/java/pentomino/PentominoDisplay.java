package pentomino;

public class PentominoDisplay {

	private PentominoDisplay() {
	}

	/**
	 * @param pieceVariations 座標の数値として表示するピースの配置パターン
	 */
	public static void printPieceVariations(PieceVariations pieceVariations) {
		System.out.println("Piece: " + pieceVariations.name);

		for (int i = 0; i < pieceVariations.variations.size(); i++) {
			Point[] variation = pieceVariations.variations.get(i);

			System.out.println("Variation " + (i + 1));

			for (Point point : variation) {
				System.out.println("(" + point.x + ", " + point.y + ")");
			}

			System.out.println();
		}
	}

	/**
	 * @param pieceVariations 正方形の並びとして表示するピースの配置パターン
	 */
	public static void printPieceVariations2(PieceVariations pieceVariations) {
		System.out.println("Piece: " + pieceVariations.name);

		for (int i = 0; i < pieceVariations.variations.size(); i++) {
			Point[] variation = pieceVariations.variations.get(i);

			System.out.println("Variation " + (i + 1));

			// ピースが存在する座標範囲を求める
			int minX = Integer.MAX_VALUE;
			int minY = Integer.MAX_VALUE;
			int maxX = Integer.MIN_VALUE;
			int maxY = Integer.MIN_VALUE;

			for (Point point : variation) {
				minX = Math.min(minX, point.x);
				minY = Math.min(minY, point.y);
				maxX = Math.max(maxX, point.x);
				maxY = Math.max(maxY, point.y);
			}

			// 余分な空行を作らず、ピースが収まる大きさで表示
			int width = maxX - minX + 1;
			int height = maxY - minY + 1;
			for (int y = 0; y < height; y++) {
				for (int x = 0; x < width; x++) {
					boolean exists = false;

					for (Point point : variation) {
						// 表示するときだけ左上へ移動
						int displayX = point.x - minX;
						int displayY = point.y - minY;

						if (displayX == x && displayY == y) {
							exists = true;
							break;
						}
					}

					System.out.print(exists ? "■" : "・");
				}

				System.out.println();
			}

			System.out.println();
		}
	}

	/**
	 * @param solutionNumber 何番目に発見した解かを表す番号
	 * @param board 各マスにピース名が入った完成盤面
	 */
	public static void printSolution(int solutionNumber, char[][] board) {
		System.out.println("Solution " + solutionNumber);
		printBoard(board);
	}

	/**
	 * @param board 表示する盤面（空きマスは'.'）
	 */
	public static void printBoard(char[][] board) {
		// char配列を文字列へ変換し、盤面を1行ずつ表示する
		for (char[] row : board) {
			System.out.println(new String(row));
		}

		System.out.println();
	}

	/**
	 * @param solutionCount 重複を除いて発見した解の総数
	 */
	public static void printSolutionCount(int solutionCount) {
		System.out.println("解の総数: " + solutionCount);
	}
}
