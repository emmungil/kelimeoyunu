package kelimeoyunu;

import java.util.*;

public class KelimeKontrol {
    private Set<String> kelimeSeti;

    public KelimeKontrol() {
        // Manuel olarak bazı Türkçe kelimeler ekleyelim
        kelimeSeti = new HashSet<>();
        String[] kelimeler = {
            "elma", "armut", "uzum", "kiraz", "seftali", "karpuz", "mandalina",
            "muz", "portakal", "limon", "visne", "erik", "kayisi", "ceviz",
            "findik", "badem", "ayva", "nar", "incir", "dut", "cilek",
            "kedi", "kopek", "kus", "balik", "yilan", "tavsan", "at", "inek",
            "koyun", "keci", "tavuk", "horoz", "aslan", "kaplan", "fil", "zebra",
            "araba", "ev", "okul", "kitap", "kalem", "silgi", "defter", "canta",
            "bilgisayar", "telefon", "televizyon", "masa", "sandalye", "dolap"
        };
        for (String k : kelimeler) {
            kelimeSeti.add(k);
        }
    }

    public boolean kelimeVarMi(String kelime) {
        return kelimeSeti.contains(kelime);
    }

    public boolean sonHarfeUygunMu(String oncekiKelime, String yeniKelime) {
        if (oncekiKelime == null || oncekiKelime.isEmpty()) return true;
        char sonHarf = oncekiKelime.charAt(oncekiKelime.length() - 1);
        char ilkHarf = yeniKelime.charAt(0);
        return sonHarf == ilkHarf;
    }
}