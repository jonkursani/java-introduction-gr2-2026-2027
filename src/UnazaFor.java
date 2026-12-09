/*
*   Unaza for
*
* */
void main() {
//    int i = 1;
//
//    while (i <= 3) {
//        IO.println(i);
//        i++;
//    }

//    for (int i = 1; i <= 3; i++) {
////        IO.print(i + " ");
//        IO.println(i);
//    }

    // Numrat cift
//    int i = 0;
    for (int i = 2; i <= 20; i += 2) {
        IO.print(i + " ");
    }

    IO.println(); // vendose kursorin ne rreshtin e ri

    // Numrat tek
    for (int i = 1; i <= 20; i += 2) {
        IO.print(i + " ");
    }

    IO.println(); // vendose kursorin ne rreshtin e ri

    // Numrat prej 10 .... 1 duke i zbrit 2
    for (int i = 20; i >= 1; i -= 2) {
        IO.print(i + " ");
    }

    IO.println();

    // Iterimi i fjaleve
    String word = "Java";

    for (int i = 0; i < word.length(); i++) {
        IO.println(i + ": " + word.charAt(i));
    }

    // Break
    for (var i = 1; i <= 10; i++) {
        // 1. kur i bëhet 4, mjaft
        if (i == 4) {
            break;
        }
        IO.println(i);
    }
    IO.println("Fund.");
}