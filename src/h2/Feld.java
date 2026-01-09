package h2;

public class Feld {

	private boolean boese = false;
	private char direction = 0;

	public Feld(char direction, boolean boese) {
		setDirection(direction);
		setBoese(boese);
	}

	public void setBoese(boolean boese) {
		this.boese = boese;
	}

	public void setDirection(char direction) {
		if (direction != 'U' && direction != 'D' && direction != 'L' && direction != 'R') {
			this.direction = 0;
		} else {
			this.direction = direction;
		}
	}

	public char getDirection() {
		return this.direction;
	}

	public boolean getBoese() {
		return this.boese;
	}
}
