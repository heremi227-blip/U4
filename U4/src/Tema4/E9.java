package Tema4;
import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class E9 {
	
	public static void main (String [] args) {
		
		//Crear archivo con el nombre: archivo Equipo9
		File miArchivo = new File("archivoEquipo9.txt");
		
		//Si no se crea el archivo
		if(!miArchivo.exists()) {
			try {
				miArchivo.createNewFile();
				System.out.println(miArchivo.getName() + " ha sido creado");
			}catch(IOException ex) {
				ex.printStackTrace();
			}
		}
		
		//Preguntas de verdadero y falso para verificar si nuestro archivo funciona correctamente
		System.out.println("¿Se puede leer? "+ miArchivo.canRead());
		System.out.println("¿Se puede escribir? " + miArchivo.canWrite());
		System.out.println("¿Se puede ejecutar? " + miArchivo.canExecute());
		System.out.println("¿Es un directorio? " + miArchivo.isDirectory());
		System.out.println("Fecha de actualización: " + miArchivo.lastModified());
		System.out.println("Tamaño: " + miArchivo.length());
		
		System.out.println("\n=====================================================");
		System.out.println("Código modificado Eliam Emir");
		System.out.println("=====================================================");
		
		// 👇 Botón/Pausa para que no se cierre el .exe
		System.out.println("\nPresiona ENTER para cerrar...");
		new Scanner(System.in).nextLine();
	}
}