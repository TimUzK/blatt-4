package h1;

public class H1_main {
    public static void main(String[] args) {
        
        int zone = 3;
        double price = 2.0;

        switch (zone) {
            case 0:
                price = 0.0;
            case 1:
                break;

            case 2:
                price += 0.35;
                break;

            case 3:
            case 4:
                price += 0.50;
                break;

            case 5:
                price += 0.70;
                break;
        
        
            default:
                price = 4.00;
                break;
        }
    }
}
