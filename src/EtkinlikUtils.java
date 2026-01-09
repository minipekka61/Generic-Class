public class EtkinlikUtils {
    public static void herhangiListeyiYazdir(KayitListesi<?> liste) {
        liste.yazdir();
        System.out.println();
    }

    public static double sayilariTopla(KayitListesi<? extends Number> liste) {
        double toplam = 0;

        for (Number n : liste.getKayitlar()) {
            toplam += n.doubleValue();
        }

        return toplam;
    }
}
