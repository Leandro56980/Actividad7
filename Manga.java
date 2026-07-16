package Actividad7_OrtegaMedrano;

public class Manga extends Libro {

	private int numTomo;
	private String ilustrador;

	// CONSTRUCTOR SIN PARAMETROS
	public Manga() {
	}

	// CONSTRUCTOR CON PARAMETROS
	protected Manga(String titulo, String autor, int ejemplares, int prestados, int numTomo, String ilustrador) {
		super(titulo, autor, ejemplares, prestados);
		this.numTomo = numTomo;
		this.ilustrador = ilustrador;
	}

	// CONSTRUCTOR COPIA
	public Manga(Manga Copia) {
		this.numTomo = 	Copia.numTomo;
		this.ilustrador = Copia.ilustrador;		
	}

	// GETTERS Y SETTERS
	public int getNumTomo() {
		return numTomo;
	}

	public void setNumTomo(int numTomo) {
		this.numTomo = numTomo;
	}

	public String getIlustrador() {
		return ilustrador;
	}

	public void setIlustrador(String ilustrador) {
		this.ilustrador = ilustrador;
	}

	@Override
	public String toString() {
		return "Manga: " + "["+"NumTomo=" + numTomo + ", Ilustrador=" + ilustrador + "]";
	}
	
}
