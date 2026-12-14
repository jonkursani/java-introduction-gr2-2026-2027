void main() {
    int n = Integer.parseInt(IO.readln("Madhesia: "));

    // Rreshtat
    for (int row = 1; row <= n; row++) {

        // Kolonat
        for (int col = 1; col <= n; col++) {

            // A eshte skaji i katrorit?
            boolean isEdge = row == 1 || row == n || col == 1 || col == n;
//            if (row == 1 || col == 1 || row == n || col == n) {
            if (isEdge) {
                IO.print("*");
            } else {
                IO.print(" ");
            }
        }

        // Rreshti i ri
        IO.println();
    }
}