package Actividad7_OrtegaMedrano;

public class Libro {
	//ATRIBUTOS 
	private String titulo;
    private String autor;
    private int ejemplares;
    private int prestados;
	
    //CONSTRUCTOR VACIO
    public Libro() {
	}

    //CONSTRUCTOR CON PARAMETROS
	public Libro(String titulo, String autor, int ejemplares, int prestados) {
		this.titulo = titulo;
		this.autor = autor;
		this.ejemplares = ejemplares;
		this.prestados = prestados;
	}

	//GETTERS Y SETTERS
	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	public String getAutor() {
		return autor;
	}

	public void setAutor(String autor) {
		this.autor = autor;
	}

	public int getEjemplares() {
		return ejemplares;
	}

	public void setEjemplares(int ejemplares) {
		this.ejemplares = ejemplares;
	}

	public int getPrestados() {
		return prestados;
	}

	public void setPrestados(int prestados) {
		this.prestados = prestados;
	}
    
	//Método para realizar el prestamo de un libro
    public boolean prestamo() {
        boolean prestado = true;
        if (prestados < ejemplares) {
            prestados++;
        } else {
            prestado = false;
        }
        return prestado;
    }

    //Método para realizar la devolución de un libro
    public boolean devolucion() {
        boolean devuelto = true;
        if (prestados == 0) {
            devuelto = false;
        } else {
            prestados--;
        }
        return devuelto;
    }

	@Override
	public String toString() {
		return "Libro: Titulo=" + titulo + ", Autor=" + autor + ", Ejemplares=" + ejemplares + ", Prestados="
				+ prestados + "";
	}
    
    
}
