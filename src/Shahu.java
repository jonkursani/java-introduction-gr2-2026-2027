void main() {

    // Sa rreshta dhe sa kolona
    int n = Integer.parseInt(IO.readln("Madhesia: "));

    // Rreshta
    for (int row = 1; row <= n; row++) {

        // Kolonat
        for (int col = 1; col <= n; col++) {

            // a eshte cift?
            boolean isEven = (row + col) % 2 == 0;

//            if ((row + col) % 2 == 0) {
            if (isEven) {
                IO.print("#");
            } else {
                IO.print(".");
            }
        }

        // Kalo ne rreshtin e ri
        IO.println();
    }
}