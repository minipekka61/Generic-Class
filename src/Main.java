public class Main {
    public static void main(String[] args) {
        KayitListesi<String> katilimciListesi = new KayitListesi<>("Katılımcı Listesi");

        katilimciListesi.ekle("Ömer YEREKAPAN");
        katilimciListesi.ekle("Mehmet Fatih Dikici");
        katilimciListesi.ekle("Muhammed Sait Çakmak");

        KayitListesi<Double> biletFiyatListesi = new KayitListesi<>("Bilet Fiyat Listesi");

        biletFiyatListesi.ekle(100.0);
        biletFiyatListesi.ekle(200.0);
        biletFiyatListesi.ekle(150.0);

        EtkinlikUtils.herhangiListeyiYazdir(katilimciListesi);
        EtkinlikUtils.herhangiListeyiYazdir(biletFiyatListesi);

        double toplamGelir = EtkinlikUtils.sayilariTopla(biletFiyatListesi);

        System.out.println("Toplam Bilet Geliri: " + toplamGelir + " TL");

        System.out.println("Ömer YEREKAPAN 240404029");
    }
}
