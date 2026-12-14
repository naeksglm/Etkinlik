package tr.edu.baskent.etkinlik.model;

import java.util.ArrayList;

public class DBKullaniciModel extends DBKullaniciModelAbstract {
    protected DBKullaniciModel(){}

    public  void ekle(KullaniciModel p_kullaniciModel) throws Exception{
        KullaniciModel k2 = sorgulaKullanici(p_kullaniciModel.getKullaniciAdi());
        if(k2 != null)
            throw new Exception(p_kullaniciModel.getKullaniciAdi()+" TC nolu kullanici sistemde zaten tanımlı.");
        data.add(p_kullaniciModel);
    }

    public  void sil(KullaniciModel p_kullaniciModel) throws Exception{
        KullaniciModel k2 = sorgulaKullanici(p_kullaniciModel.getKullaniciAdi());
        if(k2 == null)
            throw new Exception(p_kullaniciModel.getKullaniciAdi()+" TC nolu kullanici sistemde tanımlı değil.");
        data.remove(p_kullaniciModel);
    }

    public  ArrayList<KullaniciModel> sorgulaTumKullanici(){
        return data;
    }

    public KullaniciModel sorgulaKullanici(String p_kullaniciAdi){
        for (KullaniciModel k2 : data) {
            if(k2.getKullaniciAdi().equals(p_kullaniciAdi)) {
                return k2;
            }
        }
        return null;
    }
}
