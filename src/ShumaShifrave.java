void main() {
//    int number = 457;
    int number = Integer.parseInt(IO.readln("Shkruaj nje numer: "));
    int sum = 0;

    while (number > 0) {
        int digit = number % 10;
//        sum = sum + digit;
        sum += digit;

//        number = number / 10;
        number /= 10;
    }

    IO.println("Shuma: " + sum);
}