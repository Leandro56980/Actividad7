package Actividad7_OrtegaMedrano;

public class Main {
public static void main(String[] args) {
	
	Manga Manga1 = new  Manga("Kimetsu no Yaiba","Gotouge",15,3,8,"Gotouge");
	Manga Manga2 = new  Manga("Dragon Ball Super","Toriyama",20,5,15,"Toriyama");
	//(String titulo, String autor, int ejemplares, int prestados, int numTomo, String ilustrador) 
	
	AudioLibro AudioLibro1 = new AudioLibro("Martin Fierro","Jose Hernandez",10,6,100,"Juan Monte");
	AudioLibro AudioLibro2 = new AudioLibro("El Eternauta","Hector German",25,6,120,"Chris Martiñon");
	
	System.out.println("==LIBROS ANTES DE ACTUALIZAR==");
	System.out.println(AudioLibro1);
	System.out.println(AudioLibro2);
	System.out.println(Manga1);
	System.out.println(Manga2);
	
	//PRESTAMO  
	AudioLibro1.prestamo();
	AudioLibro2.prestamo();
    Manga1.prestamo();
    Manga2.prestamo();
	
    AudioLibro1.setNarrador("Leonel Villamonte");
    
    //DEVOLUCIONES
	AudioLibro1.devolucion();
	AudioLibro2.devolucion();
	Manga1.devolucion();
	Manga2.devolucion();
	
    //MOSTRAR DATOS

	System.out.println("==LIBROS ACTUALIZADOS==");
	System.out.println(AudioLibro1);
	System.out.println(AudioLibro2);
	System.out.println(Manga1);
	System.out.println(Manga2);
}
}

