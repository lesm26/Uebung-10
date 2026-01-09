package h2;

public class Spielbrett {

	
	private int dim = 0;
	private Feld[][] brett;
	
	public Spielbrett(int dim) {
	    setDim(dim);
	    this.brett = new Feld[dim][dim];

	    for (int i = 0; i < dim; i++) {
	        for (int j = 0; j < dim; j++) {
	            brett[i][j] = new Feld('U', false);
	        }
	    }
	}

	
	
	public int getDim() {
		return this.dim;
	}
	
	public Feld[][] getBrett() {
		return this.brett;
	}

	public void setDim(int dim) {
		this.dim = dim;
	}
	
	public void setBrett(Feld[][] brett) {
		this.brett = brett;
	}
}
