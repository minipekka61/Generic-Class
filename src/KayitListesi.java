import java.util.ArrayList;
public class KayitListesi<T> {
    private String listeAdi;
    private ArrayList<T> kayitlar;

    public KayitListesi(String listeAdi) {
        this.listeAdi = listeAdi;
        this.kayitlar = new ArrayList<>();
    }

    public void ekle(T kayit) {
        kayitlar.add(kayit);
    }

    public void yazdir() {
        System.out.println("Liste Adı: " + listeAdi);
        for (T kayit : kayitlar) {
            System.out.println(kayit);
        }
    }

    public ArrayList<T> getKayitlar() {
        return kayitlar;
    }

    public String getListeAdi() {
        return listeAdi;
    }
}
