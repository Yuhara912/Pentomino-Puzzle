package pentomino;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class PieceFactory {
    /** Tピースの回転・反転から、重複しない向きを生成する。 */
    public static PieceVariations createTvariations() {
        Piece tPiece = new Piece(
            'T',
            new Point[] {
                new Point(0, 0), new Point(1, 0),
                new Point(2, 0), new Point(1, 1),
                new Point(1, 2)
            }
        );
        return generateVariations(tPiece);
    }

    /** Mainの既存の呼び出しに対応する。 */
    public static PieceVariations createTVariations() {
        return createTvariations();
    }

    public static Point[] rotate90(Point[] points) {
			Point[] rotated = new Point[5];
			
			for(int i = 0;i < 5; i ++) {
				Point point = points[i];
				rotated[i] = new Point(-point.y,point.x);
				
			}
			
			return rotated;
		}
		
		public static Point[] reflect(Point[] points) {
			Point[] reflect = new Point[5];
			
			for(int i = 0;i < 5; i ++) {
				Point point = points[i];
				reflect[i] = new Point(-point.x,point.y);
				
			}
			
			return reflect;
		}
		public static void printCandidates(List<Piece> candidates) {
		    for (int i = 0; i < candidates.size(); i++) {
		        Piece piece = candidates.get(i);

		        System.out.println("候補 " + (i + 1) + " : " + piece.name);

		        for (Point point : piece.points) {
		            System.out.println("(" + point.x + ", " + point.y + ")");
		        }

		        System.out.println();
		    }
		}
		public static Point[] normalize(Point[] points) {
			Point[] normalized = Arrays.copyOf(points, points.length);
			Arrays.sort(normalized,Comparator.comparingInt((Point p) -> p.y).thenComparingInt(p -> p.x));
			
			Point base = normalized[0];//最も左上
			
			for(int i = 0;i < normalized.length; i ++) {
				Point point = normalized[i];
				normalized[i] = new Point(
					point.x - base.x,
					point.y - base.y
				);//最も左上に動いた分だけ全てのポイントから引く
			}
			return normalized;
		}
		
		public static PieceVariations generateVariations(Piece piece) {
			List<Point[]> candidates = new ArrayList<>();//回転、反転のパターンを格納
			Point[] current = piece.points;//ピースを回転、反転させるためのワーク変数
			for(int i = 0;i < 4;i ++) {
				candidates.add(normalize(current));//正規化後に回転、反転、その後追加
				current = rotate90(current);
			}
			current = reflect(current);
			for(int i = 0;i < 4;i ++) {
				candidates.add(normalize(current));
				current = rotate90(current);
			}
			List<Point[]> variations = new ArrayList<>(); // 重複なしの結果

		    for (Point[] candidate : candidates) { // 候補を1つずつ確認
		        boolean duplicated = false; // 重複が見つかったか

		        for (Point[] variation : variations) { // 登録済みと比較
		            if (Arrays.equals(candidate,variation)) { // 座標配列が同じ
		                duplicated = true;
		                break; // 見つかったので比較終了
		            }
		        }

		        if (!duplicated) { // 重複していない場合だけ追加
		            variations.add(candidate);
		        }
		    }
		    return new PieceVariations(piece.name, variations); // 重複除外後の結果
		}
}
