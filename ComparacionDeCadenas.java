import java.util.Scanner;
public class ComparacionDeCadenas {


 public static void main(String[] args) {

    Scanner teclado = new Scanner(System.in);

    System.out.println("Ingresa la primer cadena de texto:");
    String cadena1 = teclado.nextLine();
    System.out.println("Ingresa la segunda cadena de texto:");
    String cadena2 = teclado.nextLine();

    if (cadena1.length() == cadena2.length()){
        System.out.println("Las cadenas tienen la misma longitud.");

    } else {
        System.out.println("Las cadenas no tienen la misma longitud.");

    }
    if (cadena1.equalsIgnoreCase(cadena2)){
        System.out.println("Las cadenas son iguales");
} else {
    System.out.println("Las cadenas son diferentes.");
}
}
}