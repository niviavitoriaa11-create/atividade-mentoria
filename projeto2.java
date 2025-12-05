
import java.util.Scanner;

public class projeto2 {
    public static void main(String[] args) {
        Scanner scanner = new
                Scanner(System.in);

//Entrada da temperatura em Celsius
        System.out.print("digite a temperatura em graus celsius:");
        double celsius = scanner.nextDouble();

        //conversão para fahrenheit
        double fahrenheit = (celsius * 9/5) +32;

        //conversão para kelvin
        double Kelvin = celsius + 273;

        //imprimir resultados
        System.out.println("\nResultados:");
        System.out.printf("%2f°C é igual a %.2f°F\n",celsius,fahrenheit) ;
        System.out.printf("%2f°C é igual a %.2f°F\n",celsius,Kelvin);

    }
}
