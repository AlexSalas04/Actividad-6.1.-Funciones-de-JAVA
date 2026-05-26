import java.util.Scanner;
public class manipulaciondeTexto {
 public static void main(String[] args) {

    Scanner teclado = new Scanner(System.in);

   

    System.out.println("Ingresa el texto a analizar:");

      String cadena;
    cadena = teclado.nextLine();
    int contador = 0;

    String palabras[] = cadena.split(" ");

    for (int i = 0; i<palabras.length; i++) {
        if (palabras[i].equals("ingenieria")
             || palabras[i].equals("ingeniería")) {

            contador++;
    }
    
   

}
     System.out.println("El numero de veces que aparece la palabra ingeniería es:"+ contador);    
}
}