void main() {

    // Numri deri ku kemi me iteru
    int n = Integer.parseInt(IO.readln("Deri ne cilin numer? "));


    // Numeruesi
    int i = 1;
    int sum = 0;

    // Perderisa
    while (i <= n) {
//        IO.println(i + " x " + i + " = " + (i * i));
//        int square = i * i;
        int square = (int) Math.pow(i, 2); // fuqia i^2
        System.out.printf("%d x %d = %d%n", i, i, square);
        sum += square; // sum = sum + square;
        i++;
    }

    IO.println("Shuma e katroreve: " + sum);
}