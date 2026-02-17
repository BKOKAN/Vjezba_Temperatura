import java.util.Scanner;

public class Temperatura {
    public static void main(String... args){
        Scanner input = new Scanner(System.in);
        System.out.println("Upisite temperaturu u celzijusu: ");
        double temperatura = input.nextDouble();
        double faranheit = (temperatura * (9/5)) + 32;
        double Kelvin = temperatura + 273.15;

        System.out.println("Temperatura u Faranheitima je: " + faranheit + "\nTemperatura u Kelvinu je: " + Kelvin);

        input.close();
    }
}
