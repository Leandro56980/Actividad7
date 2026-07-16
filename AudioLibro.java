package Actividad7_OrtegaMedrano;

final class AudioLibro extends Libro {

	private int duracion;
	private String narrador;
	
	//CONSTRUCTOR VACIO
	
	protected AudioLibro(String titulo, String autor, int ejemplares, int prestados) {
		super(titulo, autor, ejemplares, prestados);
	}

	protected AudioLibro(String titulo, String autor, int ejemplares, int prestados, int duracion, String narrador) {
		super(titulo, autor, ejemplares, prestados);
		this.duracion = duracion;
		this.narrador = narrador;
	}

	//CONSTRUCTOR COPIA
	protected AudioLibro(AudioLibro Copia) {
    this.duracion = Copia.duracion;
    this.narrador = Copia.narrador;
	}


	//GETTERS Y SETTERS
	public int getDuracion() {
		return duracion;
	}

	public void setDuracion(int duracion) {
		this.duracion = duracion;
	}

	public String getNarrador() {
		return narrador;
	}

	public void setNarrador(String narrador) {
		this.narrador = narrador;
	}

	@Override
	public String toString() {
	    // super.toString() llama al método de la clase Libro
	    return super.toString() + " -> AudioLibro: [duracion=" + duracion + ", narrador=" + narrador + "]";
	}

	
	
}
