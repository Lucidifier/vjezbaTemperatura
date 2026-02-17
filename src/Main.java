import java.util.Scanner;

public class Main {
    public static void main(String... args) {
        System.out.println("Unesi temperaturu u stupnjevima celzijevim:");

        Scanner unosTemp = new Scanner(System.in);
        int temp = Integer.parseInt(unosTemp.nextLine());

        System.out.println("Temperatura u Faranheitima iznosi: " + ((temp * (9/5)) + 32) +
                            "\nTemperatura u Kelvinima je: " + (temp + 237.15));

    }
}
