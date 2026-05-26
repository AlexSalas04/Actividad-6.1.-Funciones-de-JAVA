import java.time.*;
import java.util.Scanner;
public class conversordeFechas {

 public static void main(String[] args) {

    Scanner teclado = new Scanner(System.in);


    System.out.println("Ingresa el año (YYYY):");
    int año = teclado.nextInt();
    System.out.println("Ingresa el mes (MM):");
    int mes = teclado.nextInt();
    System.out.println("Ingresa el día de (DD):");
    int dia = teclado.nextInt();
    LocalDate fecha = LocalDate.of(año,mes,dia);
    


    LocalDate semanadespues = fecha.plusWeeks(1);
    LocalDate mesantesDate = fecha.minusMonths(1);

    System.out.println("La fecha una semana después de la ingreada es:"+ semanadespues);
    System.out.println("La fecha un mes antes de la ingresada es:"+ mesantesDate);
}
}