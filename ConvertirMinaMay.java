import java.util.Scanner;
public class ConvertirMinaMay {



 public static void main(String[] args) {

    Scanner teclado = new Scanner(System.in);

    System.err.println("PRESIONA ENTER PARA INICIAR");

String nombrecompleto = teclado.nextLine();
   

    while (!nombrecompleto.equalsIgnoreCase("salir")) {    
    
        System.out.println("Escribe el nombre completo de una persona en mínusculas (escribe \"salir\" para finalizar programa.):");
         nombrecompleto = teclado.nextLine();

    if (nombrecompleto.equalsIgnoreCase("salir")){
        
        System.out.println("programa finalizado");
       

    } else {

    String NombreMayusculas = nombrecompleto.toUpperCase();

    System.out.println(NombreMayusculas);
    }
    }
}
}