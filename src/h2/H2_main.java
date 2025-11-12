package h2;

public class H2_main {
    public static void main(String[] args) {

        boolean x = false;
        boolean y = false;
        boolean a = false;
        boolean b = false;
        boolean c = false;

        int input = 11;
        
        //setzt x und y basierend auf dem input auf true
        x = (input == 10 || input == 11);
        y = (input == 1 || input == 11);


        boolean E1 = x;
        boolean E2 = y;
        boolean E3 = (x != y); // x XOR y

        a = E1 && E2;
        b = E1 || E3;

        //wenn y false ist, dann c = true
        c = (x && !y) || (!x && !y);

    }
}
