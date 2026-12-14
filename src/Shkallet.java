void main() {
    int n = Integer.parseInt(IO.readln("Sa rreshta? "));

    // Rreshta
    for (int row = 1; row <= n; row++) {

        // Hapesira
        for (int space = 1; space <= n - row; space++) {
            IO.print(" ");
        }

        // Yje
        for (int star = 1; star <= row; star++) {
            IO.print("*");
        }

        // Kalo ne rreshtin e ri
        IO.println();
    }
}