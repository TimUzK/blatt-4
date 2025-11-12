package h3;

public class H3_main {
    public static void main(String[] args) {

        float celsiusFloat = 14.2F;
        double celsiusDouble = 14.2;
        float fahrenheitFloat = 0.0F;
        double fahrenheitDouble = 0.0;

        fahrenheitFloat = (celsiusFloat * 9 / 5) + 32;
        fahrenheitDouble = (celsiusDouble * 9 / 5) + 32;

        System.out.printf("Fahrenheit (float): %.15f%n", fahrenheitFloat);
        System.out.printf("Fahrenheit (double): %.15f%n", fahrenheitDouble);

    }
}
