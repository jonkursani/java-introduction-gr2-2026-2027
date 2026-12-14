void main() {
    int n = Integer.parseInt(IO.readln("Sa rreshta? "));

    // Rreshta
    for (int row = 1; row <= n; row++) {

        // Hapesirat
        for (int space = 1; space <= n - row; space++) {
            IO.print(" ");
        }

        // Yjet
        for (int star = 1; star <= 2 * row - 1; star++) {
            IO.print("*");
        }

        // Rreshti i ri
        IO.println();
    }
}