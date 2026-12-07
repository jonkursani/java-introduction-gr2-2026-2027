void main() {
    // Hapi 1: Deklarimi dhe inicializimi i dy konstanteve
    final String CORRECT_PIN = "4821";
    final int MAX_TRIES = 3;

    // Hapi 2
    int tries = 0;

    String pin = "";
    do {
//        String notCleanPin = IO.readln("PIN: ");
//        pin = notCleanPin.trim();
        // Lexo pin prej perdoruesit
        pin = IO.readln("PIN: ").trim();
        // Rrite numrin e tentimeve per 1
        tries++;

        // Kontrollo pin a eshte i gabuar
        if (!pin.equals(CORRECT_PIN)) {
            int left = MAX_TRIES - tries;
            IO.println("PIN i gabuar. Të mbetura: " + left);
        }
        // Perderisa pin eshte i gabuar edhe numri i tentimeve eshte me i vogel se tentimet maksimale
    } while (!pin.equals(CORRECT_PIN) && tries < MAX_TRIES);

    // Output
    if (pin.equals(CORRECT_PIN)) {
        IO.println("Mirë se erdhe.");
    } else {
        IO.println("Kartela u bllokua pas " + MAX_TRIES + " provave.");
    }
}