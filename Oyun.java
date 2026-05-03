package kelimeoyunu;

import java.util.*;

public class Oyun {
    private KelimeKontrol kontrol;
    private String sonKelime;
    private int sira;
    private Set<String> kullanilanKelimeler;

    public Oyun(KelimeKontrol kontrol) {
        this.kontrol = kontrol;
        this.kullanilanKelimeler = new HashSet<>();
        this.sonKelime = null;  // Henüz kelime yok
        this.sira = 1;
    }

    public void oyna(Scanner scanner) {
        System.out.println("=== KELİME OYUNU ===");
        
        // İlk kelimeyi 1. oyuncu girsin
        while (true) {
            System.out.print("1. Oyuncu, başlangıç kelimesini girin: ");
            String ilkKelime = scanner.nextLine().trim().toLowerCase();
            
            if (!kontrol.kelimeVarMi(ilkKelime)) {
                System.out.println("HATA: Bu kelime sözlükte yok! Lütfen geçerli bir kelime girin.");
                continue;
            }
            
            sonKelime = ilkKelime;
            kullanilanKelimeler.add(sonKelime);
            System.out.println("Başlangıç kelimesi: " + sonKelime);
            break;
        }
        
        // Sıra 2. oyuncuya geçsin (1. oyuncu başlangıç kelimesini girdi, şimdi 2. oyuncu devam etsin)
        sira = 2;
        
        while (true) {
            String oyuncu = (sira == 1) ? "1. Oyuncu" : "2. Oyuncu";
            char sonHarf = sonKelime.charAt(sonKelime.length() - 1);
            System.out.print(oyuncu + ", son harf '" + sonHarf + "' ile başlayan kelime girin: ");
            String girilen = scanner.nextLine().trim().toLowerCase();
            
            // Boş giriş kontrolü
            if (girilen.isEmpty()) {
                System.out.println("HATA: Lütfen bir kelime girin!");
                continue;
            }
            
            // Kelime sözlükte var mı?
            if (!kontrol.kelimeVarMi(girilen)) {
                System.out.println("HATA: '" + girilen + "' kelimesi sözlükte yok!");
                System.out.println("Geçerli kelimelerden birini girin.");
                continue;
            }
            
            // Daha önce kullanıldı mı?
            if (kullanilanKelimeler.contains(girilen)) {
                System.out.println("HATA: '" + girilen + "' kelimesi daha önce kullanıldı!");
                continue;
            }
            
            // Son harfe uygun mu?
            if (!kontrol.sonHarfeUygunMu(sonKelime, girilen)) {
                System.out.println("HATA: Kelime '" + sonHarf + "' harfi ile başlamalı!");
                continue;
            }
            
            // Geçerli kelime
            kullanilanKelimeler.add(girilen);
            sonKelime = girilen;
            System.out.println("✓ Geçerli kelime! Kullanılan kelimeler: " + kullanilanKelimeler.size());
            
            // Sıra değiştir
            sira = (sira == 1) ? 2 : 1;
            System.out.println(); // Boş satır
        }
    }
}