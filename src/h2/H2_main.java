package h2;

public class H2_main {

	public static void main(String[] args) {

		Spielbrett brett = new Spielbrett(5);

		char[][] richtungen = { { 'U', 'R', 'L', 'L', 'D' }, { 'L', 'R', 'L', 'L', 'D' }, { 'U', 'L', 'L', 'L', 'R' },
				{ 'D', 'R', 'U', 'L', 'L' }, { 'U', 'R', 'L', 'D', 'D' } };

		boolean[][] boeseFelder = { { false, false, false, false, false }, { false, true, false, false, false },
				{ false, false, false, false, false }, { false, false, false, true, false },
				{ false, false, false, false, false } };

		for (int i = 0; i < brett.getDim(); i++) {
			for (int j = 0; j < brett.getDim(); j++) {
				brett.getBrett()[i][j].setDirection(richtungen[i][j]);
				brett.getBrett()[i][j].setBoese(boeseFelder[i][j]);
			}
		}

		System.out.println("Initiales Brett:");
		printBrett(brett, -1, -1);

		Spielstein stein = new Spielstein(3, 2, brett);
		int zuege = 6;

		System.out.println(
				"\nStartposition des Spielsteins: (" + stein.getCurrentRow() + "," + stein.getCurrentCol() + ")\n");

		for (int i = 1; i <= zuege; i++) {
			stein.go(1);
			System.out.println("Nach Schritt " + i + " (" + stein.getCurrentRow() + "," + stein.getCurrentCol() + "):");
			printBrett(brett, stein.getCurrentRow(), stein.getCurrentCol());
			System.out.println();
		}
	}

	private static void printBrett(Spielbrett brett, int steinRow, int steinCol) {
		for (int i = 0; i < brett.getDim(); i++) {
			for (int j = 0; j < brett.getDim(); j++) {
				Feld f = brett.getBrett()[i][j];
				String feldSymbol = "" + f.getDirection();
				if (f.getBoese())
					feldSymbol += "B";
				else
					feldSymbol += " ";
				if (i == steinRow && j == steinCol)
					feldSymbol = "[" + feldSymbol.trim() + "]";
				System.out.print(feldSymbol + "\t");
			}
			System.out.println();
		}
	}
}
