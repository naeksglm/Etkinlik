package tr.edu.baskent.etkinlik.model;

import java.util.ArrayList;

public abstract class DBKullaniciModelAbstract {
    protected final ArrayList<KullaniciModel> data=new ArrayList<>();
    
    public abstract void ekle(KullaniciModel p_kullaniciModel) throws Exception;

    public abstract void sil(KullaniciModel p_kullaniciModel) throws Exception;

    public abstract ArrayList<KullaniciModel> sorgulaTumKullanici();

    public abstract KullaniciModel sorgulaKullanici(String p_kullaniciAdi);
}
