void main() {

    // Deri ku kemi me iteru N!
    int n = Integer.parseInt(IO.readln("N: "));

    long product = 1;

    for (int i = 1; i <= n; i++) {
        product *= i;
        IO.println(i + "! = " + product);
    }

//    for (int i = n; i >= 1; i--) {
//        product *= i;
//        IO.println(i + "! = " + product);
//    }
}