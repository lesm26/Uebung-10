package h1;

public class H1_main {
	public static void main(String[] args) {
		Cell[] initialCells = { new Cell(1, 2), new Cell(2, 2), new Cell(3, 2) };

		Grid game = new Grid(initialCells, 5, 5);

		System.out.println("Generation 0 (Am Anfang)");
		print(game);

		game.computeGeneration(1);
		System.out.println("\nNach 1 Generation:");
		print(game);
	}

	private static void print(Grid grid) {
		Cell[][] array = grid.getGridArray();
		for (int i = 0; i < array.length; i++) {
			for (int j = 0; j < array[i].length; j++) {
				System.out.print(array[i][j].isAlive() ? "1 " : "0 ");
			}
			System.out.println();
		}
	}
}