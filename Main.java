package kelimeoyunu;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        KelimeKontrol kontrol = new KelimeKontrol();
        Oyun oyun = new Oyun(kontrol);
        Scanner scanner = new Scanner(System.in, "UTF-8"); // Türkçe karakterler için
        oyun.oyna(scanner);
        scanner.close();
    }
}