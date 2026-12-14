package tr.edu.baskent.etkinlik.model;

import java.sql.Timestamp;
import java.util.ArrayList;

public abstract class DBEtkinlikModelAbstract {

    protected final ArrayList<EtkinlikModel> data=new ArrayList<EtkinlikModel>();

    public abstract void ekle(EtkinlikModel p_etkinlikModel) throws Exception;

    public abstract void guncelle(EtkinlikModel p_etkinlikModel) throws Exception;

    public abstract void sil(EtkinlikModel p_etkinlikModel)  throws Exception;

    public abstract ArrayList<EtkinlikModel> sorgula(Timestamp p_baslangic, Timestamp p_bitis);

    public abstract ArrayList<EtkinlikModel> sorgula();

    public abstract EtkinlikModel sorgula(int p_etkinlikId);

    public abstract ArrayList<KullaniciModel> sorgulaKatilimciListesi(EtkinlikModel p_etkinlikModel);

    public abstract ArrayList<EtkinlikModel> sorgula(Timestamp p_baslangic, Timestamp p_bitis, String p_kullaniciAdi);

    public abstract ArrayList<EtkinlikModel> sorgulaKayitliOlmadigim(Timestamp p_baslangic, Timestamp p_bitis, String p_kullaniciAdi);

    public abstract int sorgulaToplamAktifEtkinlikAdedi();

    public abstract int sorgulaToplamAktifKatilimciAdedi();
}
