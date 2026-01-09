package h2;

public class Spielstein {

	private int currentRow = 0;
	private int currentCol = 0;
	private Spielbrett brett;

	public Spielstein(int currentRow, int currentCol, Spielbrett brett) {
		this.currentRow = currentRow;
		this.currentCol = currentCol;
		this.brett = brett;

	}

	private boolean movesOut() {

		char dir = brett.getBrett()[currentRow][currentCol].getDirection();
		if (dir == 'U' && currentRow == 0) {
			return true;
		} else if (dir == 'D' && currentRow == brett.getDim() - 1) { // Notiz: -1, weil erste Reihe = 0 und letzte reihe
																		// immer länge -1
			return true;
		} else if (dir == 'L' && currentCol == 0) {
			return true;
		} else if (dir == 'R' && currentCol == brett.getDim() - 1) {
			return true;
		} else {
			return false;
		}

	}

	public void go(int n) {

		for (int i = 0; i < n; i++) {

			char dir = brett.getBrett()[currentRow][currentCol].getDirection();
			boolean istB = brett.getBrett()[currentRow][currentCol].getBoese();
			Feld aktuellesFeld = brett.getBrett()[currentRow][currentCol];
			if (istB == true || movesOut() == true) {
				aktuellesFeld.setBoese(true);
				continue;
			}
			switch (dir) {

			case 'U':
				currentRow -= 1;
				break;
			case 'D':
				currentRow += 1;
				break;
			case 'L':
				currentCol -= 1;
				break;
			case 'R':
				currentCol += 1;
				break;

			}

		}

	}

	public void setCurrentRow(int currentRow) {
		this.currentRow = currentRow;
	}

	public void setCurrentCol(int currentCol) {
		this.currentCol = currentCol;
	}

	public void setBrett(Spielbrett brett) {
		this.brett = brett;
	}

	public int getCurrentRow() {
		return this.currentRow;
	}

	public int getCurrentCol() {
		return this.currentCol;
	}

	public Spielbrett getBrett() {
		return this.brett;
	}

}
