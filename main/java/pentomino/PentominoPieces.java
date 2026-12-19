package pentomino;

public class PentominoPieces {
    private PentominoPieces() {

    }
        public static final Piece lPiece = new Piece(
				'L',
				new Point[] {
					new Point(0,0),
					new Point(0,1),
					new Point(0,2),
					new Point(0,3),
					new Point(1,3)
				}
		);
		public static final Piece fPiece = new Piece(
		        'F',
		        new Point[] {
		            new Point(1, 0), new Point(2, 0),
		            new Point(0, 1), new Point(1, 1),
		            new Point(1, 2)
		        }
		    );

		public static final Piece iPiece = new Piece(
		        'I',
		        new Point[] {
		            new Point(0, 0),
		            new Point(0, 1),
		            new Point(0, 2),
		            new Point(0, 3),
		            new Point(0, 4)
		        }
		    );

		public static final Piece pPiece = new Piece(
		        'P',
		        new Point[] {
		            new Point(0, 0), new Point(1, 0),
		            new Point(0, 1), new Point(1, 1),
		            new Point(0, 2)
		        }
		    );

		public static final Piece nPiece = new Piece(
		        'N',
		        new Point[] {
		            new Point(0, 0), new Point(1, 0),
		            new Point(1, 1), new Point(2, 1),
		            new Point(3, 1)
		        }
		    );

		public static final Piece tPiece = new Piece(
		        'T',
		        new Point[] {
		            new Point(0, 0), new Point(1, 0),
		            new Point(2, 0), new Point(1, 1),
		            new Point(1, 2)
		        }
		    );

		public static final Piece uPiece = new Piece(
		        'U',
		        new Point[] {
		            new Point(0, 0), new Point(2, 0),
		            new Point(0, 1), new Point(1, 1),
		            new Point(2, 1)
		        }
		    );

		public static final Piece vPiece = new Piece(
		        'V',
		        new Point[] {
		            new Point(0, 0),
		            new Point(0, 1),
		            new Point(0, 2), new Point(1, 2),
		            new Point(2, 2)
		        }
		    );

		public static final Piece wPiece = new Piece(
		        'W',
		        new Point[] {
		            new Point(0, 0),
		            new Point(0, 1), new Point(1, 1),
		            new Point(1, 2), new Point(2, 2)
		        }
		    );

		public static final Piece xPiece = new Piece(
		        'X',
		        new Point[] {
		            new Point(1, 0),
		            new Point(0, 1), new Point(1, 1),
		            new Point(2, 1), new Point(1, 2)
		        }
		    );

		public static final Piece yPiece = new Piece(
		        'Y',
		        new Point[] {
		            new Point(0, 0),
		            new Point(0, 1), new Point(1, 1),
		            new Point(0, 2),
		            new Point(0, 3)
		        }
		    );

		public static final Piece zPiece = new Piece(
		        'Z',
		        new Point[] {
		            new Point(0, 0), new Point(1, 0),
		            new Point(1, 1),
		            new Point(1, 2), new Point(2, 2)
		        }
		    );		
}
