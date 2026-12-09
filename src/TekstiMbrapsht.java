void main() {
    String word = "Cacttus";

    // 7 shkronja indeksi i fundit -> 6
    int last = word.length() - 1;

    for (int i = last; i >= 0; i--) {
        IO.print(word.charAt(i));
    }
}