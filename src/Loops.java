/*
*   Loops
*   while
*   do-while
*   for
*
* */

void main() {
    // if -> nese
    // while -> perderisa
    int numri = 1;

    while (numri <= 4) {
        IO.println("Pershendetje, " +  numri);
//        numri = numri + 1;
        numri = numri + 2;
    }

    // Numrat cift
    int cift = 2;
    while (cift <= 100) {
        IO.println(cift);
//        cift = cift + 2;
        cift += 2;
    }

    // do while cift
    do {
        IO.println(cift);
        cift += 2;
    } while (cift <= 100);

    // Numerimi mbrapsht
    int seconds = 10;
//    while (seconds > 0) {
    while (seconds >= 1) {
        IO.println(seconds);
        seconds--;
    }

    // Shuma e numrave
    int n = Integer.parseInt(IO.readln("N: "));

    int i = 1;
    int sum = 0;

    while (i <= n) {
//        sum = sum + i;
        sum += i;
        i++;
    }

    IO.println("Shuma 1.." + n + " = " + sum);

    // do-while ekzekutohet te pakten 1 her
    var again = "";

    // 1. trupi ekzekutohet para pyetjes
    do {
        IO.println("Përshëndetje!");
        // 2. pyetja në fund
        var typed = IO.readln("Edhe një herë? ");
        again = typed.trim().toLowerCase();
    } while (again.equals("po"));

    IO.println("Mirupafshim!");
}